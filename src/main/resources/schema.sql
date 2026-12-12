
CREATE TABLE IF NOT EXISTS readings (

    id INTEGER PRIMARY KEY AUTOINCREMENT,

    temperature REAL NOT NULL,

    humidity REAL NOT NULL,

    timestamp TEXT NOT NULL

);

CREATE INDEX IF NOT EXISTS idx_readings_timestamp
ON readings(timestamp);
