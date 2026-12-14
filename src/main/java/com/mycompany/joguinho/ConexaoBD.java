package com.mycompany.joguinho;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {
    private static final String URL =
            "jdbc:postgresql://localhost:5432/hospital_bichinhos";

    private static final String USUARIO = "postgres";

    private static final String SENHA = "postgresql";

    public static Connection conectar() throws SQLException {

        return DriverManager.getConnection(
                URL,
                USUARIO,
                SENHA
        );
    }
}
