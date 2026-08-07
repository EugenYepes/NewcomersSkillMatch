package com.skillmatch.repository.command;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * DAO Command Bean interface.
 * </p>
 * Each database operation is encapsulated as a concrete Command Bean that
 * implements this interface. Repository implementations obtain a connection
 * from the pool, pass it into {@link #execute(Connection)}, and release it
 * via try-with-resources — eliminating connection leaks and centralising all
 * JDBC error handling in one place.
 *
 * @param <T> the return type of the operation (use {@link Void} for DML statements)
 */
public interface DAOCommand<T> {

    /**
     * Executes the encapsulated database operation using the supplied connection.
     *
     * @param connection an active JDBC connection (never null)
     * @return the result of the operation, or {@code null} for void operations
     * @throws SQLException if any JDBC error occurs
     */
    T execute(Connection connection) throws SQLException;
}
