package com.example.demo.controller;

import com.example.demo.service.TestOutputNameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Endpoints:
 * - POST /api/test/call?name=Bro&age=22
 *   Executes your original DBMS_OUTPUT procedure (no output returned).
 *
 * - GET /api/test/fetch?name=Bro&age=22
 *   Calls OUT param procedure and returns the output text to the client.
 */
@RestController
@RequestMapping("/api/test")
public class TestOutputNameController {

    private final TestOutputNameService service;

    public TestOutputNameController(TestOutputNameService service) {
        this.service = service;
    }

    @PostMapping("/call")
    public ResponseEntity<String> call(@RequestParam String name, @RequestParam int age) {
        service.callExecuteOnly(name, age);
        return ResponseEntity.ok("Procedure executed. (DBMS_OUTPUT is not returned to client via JDBC.)");
    }

    @GetMapping("/fetch")
    public ResponseEntity<String> fetch(@RequestParam String name, @RequestParam int age) {
        String result = service.callAndFetch(name, age);
        return ResponseEntity.ok(result);
    }
}
