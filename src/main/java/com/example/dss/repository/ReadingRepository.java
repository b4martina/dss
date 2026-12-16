package com.example.dss.repository;


import com.example.dss.model.Reading;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class ReadingRepository {
    //we are using jdbc
    private final JdbcTemplate jdbcTemplate;
    public ReadingRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    private final RowMapper<Reading> readingRowMapper =
            new RowMapper<Reading>() {
                @Override
                public Reading mapRow(ResultSet rs, int rowNum) throws SQLException {
                    String recordedAt = rs.getString("recorded_at");

                    return new Reading(
                            rs.getLong("id"),
                            rs.getDouble("temperature"),
                            rs.getDouble("humidity"),
                            LocalDateTime.parse(recordedAt)
                    );
                }

            };

    public Reading save(Reading reading) {

        String sql = """
                INSERT INTO SensorReadings
                (temperature, humidity, recorded_at)
                VALUES (?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                reading.getTemperature(),
                reading.getHumidity(),
                reading.getRecordedAt().toString()
        );

        return jdbcTemplate.queryForObject(
                "SELECT * FROM SensorReadings ORDER BY id DESC LIMIT 1",
                readingRowMapper);
    }
        public List<Reading> findAll() {

            String sql1 = """
                SELECT * FROM SensorReadings
                ORDER BY id ASC
                """;

            return jdbcTemplate.query(sql1, readingRowMapper);
        }

// Retrieve the latest measurement
        public Optional<Reading> findLatest() {

            String sql = """
                SELECT * FROM SensorReadings
                ORDER BY id DESC
                LIMIT 1
                """;

            List<Reading> results =
                    jdbcTemplate.query(sql, readingRowMapper);

            return results.stream().findFirst();
        }
        // Calculate temperature and humidity statistics
        public java.util.Map<String, Object> getStatistics() {

            String sql = """
                SELECT
                    AVG(temperature) AS average_temperature,
                                            MIN(temperature) AS minimum_temperature,
                                            MAX(temperature) AS maximum_temperature,
                                            AVG(humidity) AS average_humidity,
                                            MIN(humidity) AS minimum_humidity,
                                            MAX(humidity) AS maximum_humidity
                                        FROM SensorReadings
                                        """;
                        
                                return jdbcTemplate.queryForMap(sql);
                            }
}
