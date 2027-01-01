package com.open.spring.mvc.choices;

import java.util.List;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

/**
 * Makes the choice table when Spring starts, because ddl-auto=none means Hibernate doesn't.
 * A table that is already there is left alone, so a restart never loses votes.
 */
@Component
public class ChoiceTableInitializer implements ApplicationRunner {

    private static final List<String> STARTING_CHOICES =
            List.of("UI Builder", "Video calls", "Messages", "Jarvis", "OCS VR");

    private final JdbcTemplate database;

    public ChoiceTableInitializer(JdbcTemplate database) {
        this.database = database;
    }

    @Override
    public void run(ApplicationArguments args) {
        database.execute("CREATE TABLE IF NOT EXISTS choice ("
                + "id integer PRIMARY KEY AUTOINCREMENT, "
                + "name varchar(255) NOT NULL UNIQUE, "
                + "up integer NOT NULL, "
                + "down integer NOT NULL)");

        Integer rows = database.queryForObject("SELECT COUNT(*) FROM choice", Integer.class);
        if (rows == 0) {
            for (String name : STARTING_CHOICES) {
                database.update("INSERT INTO choice (name, up, down) VALUES (?, 0, 0)", name);
            }
        }
    }
}
