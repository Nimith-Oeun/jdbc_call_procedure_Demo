-- ===== Your original procedure (prints to DBMS_OUTPUT) =====
CREATE OR REPLACE PROCEDURE SYSTEM.TEST_OUTPUT_NAME(
    P_name IN VARCHAR2,
    P_age  IN NUMBER
)
AS
BEGIN
    DBMS_OUTPUT.PUT_LINE('Name: ' || P_name);
    DBMS_OUTPUT.PUT_LINE('Age : ' || P_age);
END;
/
-- Note: DBMS_OUTPUT is not returned to normal JDBC callers.

-- ===== Recommended procedure (returns output to client) =====
CREATE OR REPLACE PROCEDURE SYSTEM.TEST_OUTPUT_NAME_OUT(
    P_name IN  VARCHAR2,
    P_age  IN  NUMBER,
    O_text OUT VARCHAR2
)
AS
BEGIN
    O_text := 'Name: ' || P_name || ', Age: ' || P_age;
END;
/
