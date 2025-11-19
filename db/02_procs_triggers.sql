CREATE EXTENSION IF NOT EXISTS plpgsql;


-- 1. MACHINE CRUD

-- Εισαγωγή μηχανής
CREATE OR REPLACE FUNCTION smart_factory.sp_machine_insert(
    p_code          TEXT,
    p_name          TEXT,
    p_line          TEXT,
    p_status        TEXT,
    p_installed_at  DATE,
    p_manufacturer  TEXT,
    p_model         TEXT
)
RETURNS INT AS
$$
DECLARE
    v_machine_id INT;
BEGIN
    INSERT INTO smart_factory.machine (
        code, name, line, status, installed_at, manufacturer, model
    )
    VALUES (
        p_code,
        p_name,
        p_line,
        p_status,
        COALESCE(p_installed_at, CURRENT_DATE),
        p_manufacturer,
        p_model
    )
    RETURNING machine_id INTO v_machine_id;

    RETURN v_machine_id;
END;
$$ LANGUAGE plpgsql;


-- Ενημέρωση μηχανής
CREATE OR REPLACE FUNCTION smart_factory.sp_machine_update(
    p_machine_id    INT,
    p_code          TEXT,
    p_name          TEXT,
    p_line          TEXT,
    p_status        TEXT,
    p_installed_at  DATE,
    p_manufacturer  TEXT,
    p_model         TEXT
)
RETURNS VOID AS
$$
BEGIN
    UPDATE smart_factory.machine
    SET code         = p_code,
        name         = p_name,
        line         = p_line,
        status       = p_status,
        installed_at = p_installed_at,
        manufacturer = p_manufacturer,
        model        = p_model
    WHERE machine_id = p_machine_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Machine with id % not found', p_machine_id;
    END IF;
END;
$$ LANGUAGE plpgsql;


-- Διαγραφή μηχανής
CREATE OR REPLACE FUNCTION smart_factory.sp_machine_delete(
    p_machine_id INT
)
RETURNS VOID AS
$$
BEGIN
    DELETE FROM smart_factory.machine
    WHERE machine_id = p_machine_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Machine with id % not found', p_machine_id;
    END IF;
END;
$$ LANGUAGE plpgsql;


-- Λίστα μηχανών 
CREATE OR REPLACE FUNCTION smart_factory.sp_machine_list()
RETURNS TABLE (
    machine_id   INT,
    code         TEXT,
    name         TEXT,
    line         TEXT,
    status       TEXT,
    installed_at DATE,
    manufacturer TEXT,
    model        TEXT
) AS
$$
BEGIN
    RETURN QUERY
    SELECT
        m.machine_id,
        m.code,
        m.name,
        m.line,
        m.status,
        m.installed_at,
        m.manufacturer,
        m.model
    FROM smart_factory.machine m
    ORDER BY m.machine_id;
END;
$$ LANGUAGE plpgsql;



-- 2. SENSOR & SENSOR READING (με alerts)
-- Εισαγωγή αισθητήρα
CREATE OR REPLACE FUNCTION smart_factory.sp_sensor_insert(
    p_machine_id    INT,
    p_type          TEXT,
    p_unit          TEXT,
    p_min_threshold NUMERIC,
    p_max_threshold NUMERIC,
    p_is_active     BOOLEAN,
    p_description   TEXT
)
RETURNS INT AS
$$
DECLARE
    v_sensor_id INT;
BEGIN
    INSERT INTO smart_factory.sensor (
        machine_id, type, unit, min_threshold, max_threshold, is_active, description
    )
    VALUES (
        p_machine_id,
        p_type,
        p_unit,
        p_min_threshold,
        p_max_threshold,
        COALESCE(p_is_active, TRUE),
        p_description
    )
    RETURNING sensor_id INTO v_sensor_id;

    RETURN v_sensor_id;
END;
$$ LANGUAGE plpgsql;


-- Εισαγωγή μέτρησης αισθητήρα + alert αν είναι εκτός ορίων
CREATE OR REPLACE FUNCTION smart_factory.sp_sensor_reading_insert(
    p_sensor_id INT,
    p_ts        TIMESTAMP,
    p_value     NUMERIC
)
RETURNS BIGINT AS
$$
DECLARE
    v_reading_id  BIGINT;
    v_min         NUMERIC;
    v_max         NUMERIC;
    v_sensor_type TEXT;
    v_machine_id  INT;
    v_level       TEXT;
    v_message     TEXT;
BEGIN
    -- Φέρνουμε thresholds & info αισθητήρα
    SELECT s.min_threshold, s.max_threshold, s.type, s.machine_id
    INTO   v_min,         v_max,         v_sensor_type, v_machine_id
    FROM smart_factory.sensor s
    WHERE s.sensor_id = p_sensor_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Sensor % not found', p_sensor_id;
    END IF;

    -- Εισαγωγή μέτρησης
    INSERT INTO smart_factory.sensor_reading (sensor_id, ts, value)
    VALUES (p_sensor_id, p_ts, p_value)
    RETURNING reading_id INTO v_reading_id;

    -- Έλεγχος ορίων
    IF (v_min IS NOT NULL AND p_value < v_min)
        OR (v_max IS NOT NULL AND p_value > v_max) THEN

        -- Heuristic για level
        IF v_max IS NOT NULL AND p_value > v_max * 1.2 THEN
            v_level := 'critical';
        ELSE
            v_level := 'warning';
        END IF;

        v_message := format(
            'Sensor %s (id=%s) on machine %s value %s out of range [%s, %s]',
            v_sensor_type, p_sensor_id, v_machine_id, p_value,
            COALESCE(v_min::TEXT, '-∞'),
            COALESCE(v_max::TEXT, '+∞')
        );

        INSERT INTO smart_factory.alert_log (source, ref_id, level, message)
        VALUES ('sensor', v_reading_id, v_level, v_message);
    END IF;

    RETURN v_reading_id;
END;
$$ LANGUAGE plpgsql;



-- 3. MAINTENANCE
-- Εισαγωγή event συντήρησης
CREATE OR REPLACE FUNCTION smart_factory.sp_maintenance_insert(
    p_machine_id   INT,
    p_scheduled_at TIMESTAMP,
    p_type         TEXT,
    p_technician   TEXT,
    p_notes        TEXT
)
RETURNS INT AS
$$
DECLARE
    v_maint_id INT;
BEGIN
    INSERT INTO smart_factory.maintenance_event (
        machine_id, scheduled_at, type, status, technician, notes
    )
    VALUES (
        p_machine_id,
        p_scheduled_at,
        p_type,
        'scheduled',
        p_technician,
        p_notes
    )
    RETURNING maint_id INTO v_maint_id;

    RETURN v_maint_id;
END;
$$ LANGUAGE plpgsql;


-- Ολοκλήρωση συντήρησης
CREATE OR REPLACE FUNCTION smart_factory.sp_maintenance_complete(
    p_maint_id   INT,
    p_performed_at TIMESTAMP,
    p_notes      TEXT
)
RETURNS VOID AS
$$
BEGIN
    UPDATE smart_factory.maintenance_event
    SET performed_at = p_performed_at,
        status       = 'completed',
        notes        = COALESCE(p_notes, notes)
    WHERE maint_id   = p_maint_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Maintenance event % not found', p_maint_id;
    END IF;
END;
$$ LANGUAGE plpgsql;



-- 4. QUALITY INSPECTION + TRIGGER ΓΙΑ ALERTS

-- Εισαγωγή inspection
CREATE OR REPLACE FUNCTION smart_factory.sp_quality_inspection_insert(
    p_batch_code  TEXT,
    p_line        TEXT,
    p_inspected_at TIMESTAMP,
    p_accepted    INT,
    p_rejected    INT,
    p_inspector   TEXT,
    p_remarks     TEXT
)
RETURNS INT AS
$$
DECLARE
    v_inspection_id INT;
BEGIN
    INSERT INTO smart_factory.quality_inspection (
        batch_code, line, inspected_at,
        accepted, rejected,
        inspector, remarks
    )
    VALUES (
        p_batch_code,
        p_line,
        COALESCE(p_inspected_at, NOW()),
        p_accepted,
        p_rejected,
        p_inspector,
        p_remarks
    )
    RETURNING inspection_id INTO v_inspection_id;

    RETURN v_inspection_id;
END;
$$ LANGUAGE plpgsql;


-- Trigger function: αν rejected ποσοστό > 10%, γράφει alert
CREATE OR REPLACE FUNCTION smart_factory.tr_quality_inspection_alert()
RETURNS trigger AS
$$
DECLARE
    v_total   INT;
    v_ratio   NUMERIC;
    v_message TEXT;
BEGIN
    v_total := NEW.accepted + NEW.rejected;

    IF v_total = 0 THEN
        RETURN NEW;
    END IF;

    v_ratio := NEW.rejected::NUMERIC / v_total;

    IF v_ratio >= 0.10 THEN
        v_message := format(
            'High rejection rate in batch %s: %s/%s (%.1f%%) on line %s',
            NEW.batch_code,
            NEW.rejected, v_total,
            v_ratio * 100,
            NEW.line
        );

        INSERT INTO smart_factory.alert_log (source, ref_id, level, message)
        VALUES ('qa', NEW.inspection_id, 'warning', v_message);
    END IF;

    RETURN NEW;
END;
$$ LANGUAGE plpgsql;


-- Δημιουργία trigger πάνω στον πίνακα quality_inspection
CREATE TRIGGER trg_quality_inspection_alert
AFTER INSERT OR UPDATE
ON smart_factory.quality_inspection
FOR EACH ROW
EXECUTE FUNCTION smart_factory.tr_quality_inspection_alert();



-- 5. ENERGY CONSUMPTION
CREATE OR REPLACE FUNCTION smart_factory.sp_energy_consumption_insert(
    p_machine_id  INT,
    p_period_start TIMESTAMP,
    p_period_end   TIMESTAMP,
    p_kwh          NUMERIC,
    p_cost         NUMERIC
)
RETURNS INT AS
$$
DECLARE
    v_energy_id INT;
BEGIN
    INSERT INTO smart_factory.energy_consumption (
        machine_id, period_start, period_end, kwh, cost
    )
    VALUES (
        p_machine_id,
        p_period_start,
        p_period_end,
        p_kwh,
        p_cost
    )
    RETURNING energy_id INTO v_energy_id;

    RETURN v_energy_id;
END;
$$ LANGUAGE plpgsql;




-- 6. ALERT LOG VIEWER
CREATE OR REPLACE FUNCTION smart_factory.sp_alert_log_list(
    p_source TEXT DEFAULT NULL,
    p_level  TEXT DEFAULT NULL
)
RETURNS TABLE (
    alert_id   BIGINT,
    source     TEXT,
    ref_id     BIGINT,
    level      TEXT,
    message    TEXT,
    created_at TIMESTAMP
) AS
$$
BEGIN
    RETURN QUERY
    SELECT
        a.alert_id,
        a.source,
        a.ref_id,
        a.level,
        a.message,
        a.created_at
    FROM smart_factory.alert_log a
    WHERE (p_source IS NULL OR a.source = p_source)
        AND (p_level  IS NULL OR a.level  = p_level)
    ORDER BY a.created_at DESC;
END;
$$ LANGUAGE plpgsql;