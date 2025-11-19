CREATE SCHEMA IF NOT EXISTS smart_factory;

-- Πίνακας μηχανών
CREATE TABLE smart_factory.machine (
    machine_id      SERIAL PRIMARY KEY,
    code            TEXT NOT NULL UNIQUE,
    name            TEXT NOT NULL,
    line            TEXT NOT NULL,
    status          TEXT NOT NULL CHECK (status IN ('online', 'offline', 'maintenance')),
    installed_at    DATE NOT NULL DEFAULT CURRENT_DATE,
    manufacturer    TEXT,
    model           TEXT
);

-- Πίνακας αισθητήρων
CREATE TABLE smart_factory.sensor (
    sensor_id       SERIAL PRIMARY KEY,
    machine_id      INT NOT NULL REFERENCES smart_factory.machine(machine_id) ON DELETE CASCADE,
    type            TEXT NOT NULL CHECK (type IN ('temp', 'vibration', 'power', 'other')),
    unit            TEXT NOT NULL,
    min_threshold   NUMERIC,
    max_threshold   NUMERIC,
    is_active       BOOLEAN NOT NULL DEFAULT TRUE,
    description     TEXT
);

CREATE INDEX idx_sensor_machine ON smart_factory.sensor(machine_id);

-- Πίνακας μετρήσεων αισθητήρων
CREATE TABLE smart_factory.sensor_reading (
    reading_id      BIGSERIAL PRIMARY KEY,
    sensor_id       INT NOT NULL REFERENCES smart_factory.sensor(sensor_id) ON DELETE CASCADE,
    ts              TIMESTAMP NOT NULL,
    value           NUMERIC NOT NULL CHECK (value >= 0),
    UNIQUE (sensor_id, ts)
);

CREATE INDEX idx_sensor_reading_sensor_ts
    ON smart_factory.sensor_reading(sensor_id, ts);

-- Πίνακας συμβάντων συντήρησης (maintenance)
CREATE TABLE smart_factory.maintenance_event (
    maint_id        SERIAL PRIMARY KEY,
    machine_id      INT NOT NULL REFERENCES smart_factory.machine(machine_id) ON DELETE CASCADE,
    scheduled_at    TIMESTAMP NOT NULL,
    performed_at    TIMESTAMP,
    type            TEXT NOT NULL CHECK (type IN ('preventive', 'corrective')),
    status          TEXT NOT NULL DEFAULT 'scheduled'
                    CHECK (status IN ('scheduled', 'completed', 'cancelled')),
    technician      TEXT,
    notes           TEXT
);

CREATE INDEX idx_maintenance_machine_scheduled
    ON smart_factory.maintenance_event(machine_id, scheduled_at);

-- Πίνακας ελέγχων ποιότητας (QA)
CREATE TABLE smart_factory.quality_inspection (
    inspection_id   SERIAL PRIMARY KEY,
    batch_code      TEXT NOT NULL,
    line            TEXT NOT NULL,
    inspected_at    TIMESTAMP NOT NULL DEFAULT NOW(),
    accepted        INT NOT NULL CHECK (accepted >= 0),
    rejected        INT NOT NULL CHECK (rejected >= 0),
    inspector       TEXT,
    remarks         TEXT
);

CREATE INDEX idx_quality_batch ON smart_factory.quality_inspection(batch_code);

-- Πίνακας κατανάλωσης ενέργειας (aggregated)
CREATE TABLE smart_factory.energy_consumption (
    energy_id       SERIAL PRIMARY KEY,
    machine_id      INT NOT NULL REFERENCES smart_factory.machine(machine_id) ON DELETE CASCADE,
    period_start    TIMESTAMP NOT NULL,
    period_end      TIMESTAMP NOT NULL,
    kwh             NUMERIC NOT NULL CHECK (kwh >= 0),
    cost            NUMERIC CHECK (cost >= 0),
    CHECK (period_end > period_start)
);

CREATE INDEX idx_energy_machine_period
    ON smart_factory.energy_consumption(machine_id, period_start, period_end);

-- Πίνακας alerts / log (για PM, QA, Energy)
CREATE TABLE smart_factory.alert_log (
    alert_id        BIGSERIAL PRIMARY KEY,
    source          TEXT NOT NULL CHECK (source IN ('sensor', 'qa', 'system')),
    ref_id          BIGINT,  -- μπορεί να δείχνει σε reading_id, inspection_id κτλ
    level           TEXT NOT NULL CHECK (level IN ('info', 'warning', 'critical')),
    message         TEXT NOT NULL,
    created_at      TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_alert_created_at ON smart_factory.alert_log(created_at);
CREATE INDEX idx_alert_source_level ON smart_factory.alert_log(source, level);