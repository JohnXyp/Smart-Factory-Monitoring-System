Smart Factory Monitoring System (SFMS)

Ένα πλήρες, enterprise-style Smart Factory Monitoring System κατασκευασμένο με:

Java 21 · JavaFX 21 · PostgreSQL · JDBC · Maven · MVC/DAO Architecture

Το SFMS προσφέρει παρακολούθηση και analytics για:
	•	Μηχανές
	•	Αισθητήρες & μετρήσεις
	•	Ποιοτικό Έλεγχο
	•	Ενεργειακή κατανάλωση
	•	Alerts / Events
	•	KPIs σε επαγγελματικό dashboard

Σχεδιάστηκε ως ρεαλιστικό Smart Industry 4.0/5.0 prototype για Predictive Maintenance, Quality Assurance & Energy Efficiency.

⸻

🚀 Key Features

📌 Smart Dashboard

Ζωντανά KPIs με enterprise εμφάνιση:
	•	Total Machines
	•	Active Sensors
	•	Critical Alerts (24h)
	•	Energy (kWh last 24h)

Κάθε πλακίδιο έχει icon, χρώματα και business-style layout.

⸻

🏭 Machines Module
	•	Λίστα όλων των μηχανών (ID, code, name, line, status, manufacturer, model)
	•	Παρακολούθηση κατάστασης (online, offline, maintenance)
	•	Πλήρης διασύνδεση με sensors, energy, quality

⸻

🌡 Sensors & Predictive Maintenance
	•	Κάθε μηχανή έχει πολλαπλούς αισθητήρες
	•	Καταγραφή:
	•	Τύπος (π.χ. temp, pressure)
	•	Μονάδα μέτρησης
	•	Min/Max thresholds
	•	Active flag
	•	Περιγραφή
	•	Μετρήσεις με:
	•	timestamp
	•	value
	•	Αυτόματο Alert όταν η τιμή είναι εκτός ορίων
	•	Θεμέλιο για ML-based Predictive Maintenance pipeline

⸻

🧪 Quality Assurance Module
	•	Εγγραφές επιθεωρήσεων ανά γραμμή & batch
	•	Καταγραφή accepted–rejected τεμαχίων
	•	Αποθήκευση inspector, remarks
	•	Triggers για alerts όταν η απόρριψη είναι υψηλή

⸻

⚡ Energy Consumption Module
	•	Καταγραφή per-machine ενεργειακής κατανάλωσης:
	•	period_start
	•	period_end
	•	kWh
	•	cost
	•	Το Dashboard δείχνει κατανάλωση τελευταίων 24h

⸻

🚨 Alerts Module
	•	Κεντρικό alert console
	•	Χρωματισμός ανά severity (info/warning/critical)
	•	Πλήρης ιστορικότητα
	•	Πηγή alert: sensor / quality / system events

⸻

🏗 Architecture

+------------------------------------------------+
|                 JavaFX UI Layer                |
|    FXML, Controllers, CSS, enterprise styling  |
+--------------------------+---------------------+
                           |
                           v
+------------------------------------------------+
|                 Service Layer                  |
|   Business logic & data orchestration          |
+--------------------------+---------------------+
                           |
                           v
+------------------------------------------------+
|            DAO / Persistence Layer             |
|     JDBC · SQL · Stored Procedures · Views     |
+--------------------------+---------------------+
                           |
                           v
+------------------------------------------------+
|                 PostgreSQL DB                  |
+------------------------------------------------+

⸻

🗄 Database Schema (smart_factory)

machine

machine_id SERIAL PRIMARY KEY,
code TEXT UNIQUE NOT NULL,
name TEXT NOT NULL,
line TEXT NOT NULL,
status TEXT NOT NULL,
installed_at DATE NOT NULL DEFAULT CURRENT_DATE,
manufacturer TEXT,
model TEXT

sensor

sensor_id SERIAL PRIMARY KEY,
machine_id INT REFERENCES smart_factory.machine ON DELETE CASCADE,
type TEXT NOT NULL,
unit TEXT NOT NULL,
min_threshold NUMERIC NOT NULL,
max_threshold NUMERIC NOT NULL,
is_active BOOLEAN DEFAULT TRUE,
description TEXT

sensor_reading

reading_id SERIAL PRIMARY KEY,
sensor_id INT REFERENCES smart_factory.sensor ON DELETE CASCADE,
ts TIMESTAMP NOT NULL,
value NUMERIC NOT NULL

quality_inspection

inspection_id SERIAL PRIMARY KEY,
batch_code TEXT,
line TEXT,
inspected_at TIMESTAMP DEFAULT now(),
accepted INT CHECK (accepted >= 0),
rejected INT CHECK (rejected >= 0),
inspector TEXT,
remarks TEXT

energy_consumption

energy_id SERIAL PRIMARY KEY,
machine_id INT REFERENCES smart_factory.machine ON DELETE CASCADE,
period_start TIMESTAMP NOT NULL,
period_end TIMESTAMP NOT NULL,
kwh NUMERIC CHECK (kwh >= 0),
cost NUMERIC CHECK (cost >= 0),
CHECK (period_end > period_start)

alert_log

alert_id SERIAL PRIMARY KEY,
source TEXT NOT NULL,
ref_id INT,
level TEXT NOT NULL,
message TEXT NOT NULL,
created_at TIMESTAMP DEFAULT now()

⸻

📁 Project Structure

src/main/java/com/sfms/
 ├── config/
 │    └── DatabaseConfig.java
 ├── domain/
 │    ├── Machine.java
 │    ├── Sensor.java
 │    ├── SensorReading.java
 │    ├── QualityInspection.java
 │    ├── EnergyConsumptionRecord.java
 │    └── AlertLog.java
 ├── service/
 │    ├── MachineService.java
 │    ├── SensorService.java
 │    ├── ReadingService.java
 │    ├── QualityService.java
 │    ├── EnergyService.java
 │    ├── AlertService.java
 │    └── DashboardService.java
 ├── ui/
 │    ├── MainApp.java
 │    └── controller/
 │         └── MainViewController.java
 └── test/

⸻

 ⚙️ Configuration

 src/main/resources/app.properties

 db.url=jdbc:postgresql://localhost:5432/sfms
    db.user=YOUR_USER
    db.password=YOUR_PASS

⸻

▶️ How To Run

1. Create DB

    CREATE DATABASE sfms;

2. Apply schema & stored procedures

Τρέξε τα SQL αρχεία:
	•	01_schema.sql
	•	02_procedures_triggers.sql

3. Build

    mvn clean compile

4. Run JavaFX UI

    mvn javafx:run

👤 Author

John Xypteras
Focus: Predictive Maintenance · Quality Assurance · Energy Efficiency