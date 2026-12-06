package hn.choluteca.juntaagua.service;

import java.sql.SQLException;

public final class SqlExceptionUtil {

    private SqlExceptionUtil() {}

    public static String extraerMensajeTrigger(Throwable ex) {
        Throwable current = ex;
        while (current != null) {
            if (current instanceof SQLException sqlEx) {
                if ("45000".equals(sqlEx.getSQLState())) {
                    return sqlEx.getMessage();
                }
            }
            current = current.getCause();
        }
        return ex.getMessage() != null ? ex.getMessage() : "Error al procesar la operación en la base de datos.";
    }
}
