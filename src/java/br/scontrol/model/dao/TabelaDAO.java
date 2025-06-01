package br.scontrol.model.dao;

import java.sql.SQLException;

public class TabelaDAO {

    private Database database;

    public TabelaDAO() {
    }

    public Database getDatabase() throws SQLException {
        if (database == null) {
            database = new Database();
        }
        return database;
    }

    public void setDatabase(Database database) {
        this.database = database;
    }
}
