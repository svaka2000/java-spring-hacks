package com.open.spring.mvc.choices;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

class ChoiceTableInitializerTest {

    @Test
    void theFirstStartMakesAndFillsTheTableAndALaterOneKeepsTheVotes(@TempDir Path folder) {
        JdbcTemplate database = new JdbcTemplate(new DriverManagerDataSource("jdbc:sqlite:" + folder.resolve("test.db")));
        ChoiceTableInitializer initializer = new ChoiceTableInitializer(database);

        initializer.run(null);
        assertEquals(5, database.queryForObject("SELECT COUNT(*) FROM choice", Integer.class));

        database.update("UPDATE choice SET up = 3 WHERE id = 1");
        initializer.run(null);
        assertEquals(5, database.queryForObject("SELECT COUNT(*) FROM choice", Integer.class));
        assertEquals(3, database.queryForObject("SELECT up FROM choice WHERE id = 1", Integer.class));
    }
}
