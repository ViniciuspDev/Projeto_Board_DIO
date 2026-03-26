package com.viniciusdev;

import com.viniciusdev.persistence.migration.MigrationStrategy;
import com.viniciusdev.ui.MainMenu;

import java.sql.SQLException;

import static com.viniciusdev.persistence.config.ConnectionConfig.getConnection;


public class Main {

    public static void main(String[] args) throws SQLException {
        try(var connection = getConnection()){
            new MigrationStrategy(connection).executeMigration();
        }
        new MainMenu().execute();
    }

}