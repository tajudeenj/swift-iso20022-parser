package com.tajudeenj.swift.controller;

import com.tajudeenj.swift.model.ParseResult;
import com.tajudeenj.swift.service.SwiftMessageParser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/swift")
public class SwiftController {

    @Autowired
    private SwiftMessageParser parser;

    @PostMapping("/parse/mt103")
    public ResponseEntity<ParseResult> parseMT103(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(parser.parseMT103(body.get("message")));
    }

    @PostMapping("/parse/mt950")
    public ResponseEntity<ParseResult> parseMT950(@RequestBody Map<String, String> body) {
        return ResponseEntity.ok(parser.parseMT950(body.get("message")));
    }

    @PostMapping("/validate/iban")
    public ResponseEntity<Map<String, Object>> validateIBAN(@RequestBody Map<String, String> body) {
        boolean valid = parser.validateIBAN(body.get("iban"));
        return ResponseEntity.ok(Map.of("iban", body.get("iban"), "valid", valid));
    }
}
