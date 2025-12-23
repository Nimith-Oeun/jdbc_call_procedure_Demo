package com.example.demo.service;

import org.springframework.jdbc.core.CallableStatementCreator;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.CallableStatement;
import java.sql.Types;

/**
 * Demonstrates calling Oracle stored procedure:
 * 1) Execute-only call for your original DBMS_OUTPUT procedure (no value returned to client).
 * 2) Fetch call using a recommended OUT parameter procedure.
 */
@Service
public class TestOutputNameService {

    private final JdbcTemplate jdbcTemplate;

    public TestOutputNameService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Calls your original procedure:
     *   SYSTEM.TEST_OUTPUT_NAME(P_name IN VARCHAR2, P_age IN NUMBER)
     *
     * NOTE: This prints to DBMS_OUTPUT, which is NOT returned to normal JDBC callers.
     */
    public void callExecuteOnly(String name, long age) {
        jdbcTemplate.execute((CallableStatementCreator) (con) -> {
            CallableStatement cs = con.prepareCall("{ call SYSTEM.TEST_OUTPUT_NAME(?, ?, ?) }");
            cs.setString(1, name);
            cs.setLong(2, age);
            cs.registerOutParameter(3, Types.VARCHAR); // must register OUT
            return cs;
        }, CallableStatement::execute);
    }


    /**
     * Calls the recommended procedure that returns a value:
     *   SYSTEM.TEST_OUTPUT_NAME_OUT(P_name IN VARCHAR2, P_age IN NUMBER, O_text OUT VARCHAR2)
     */
    public String callAndFetch(String name, int age) {
        return jdbcTemplate.execute((CallableStatementCreator) con -> {
            CallableStatement cs = con.prepareCall("{ call SYSTEM.TEST_OUTPUT_NAME(?, ?, ?) }");
            cs.setString(1, name);
            cs.setInt(2, age);
            cs.registerOutParameter(3, Types.VARCHAR);
            return cs;
        }, cs -> {
            cs.execute();
            return cs.getString(3); // ✅ read OUT parameter
        });
    }

}
