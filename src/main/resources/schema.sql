CREATE TABLE IF NOT EXISTS SensorReadings (

    id INTEGER PRIMARY KEY AUTOINCREMENT,

    temperature REAL NOT NULL,

    humidity REAL NOT NULL,

    recorded_at DATETIME NOT NULL

);