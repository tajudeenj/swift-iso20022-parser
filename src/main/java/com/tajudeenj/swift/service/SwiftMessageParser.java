package com.tajudeenj.swift.service;

import com.tajudeenj.swift.model.SwiftMessage;
import com.tajudeenj.swift.model.ParseResult;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class SwiftMessageParser {

    /**
     * Parse a SWIFT MT103 (Single Customer Credit Transfer) message.
     * Based on real SWIFT ISO20022 migration work at ADIB.
     */
    public ParseResult parseMT103(String rawMessage) {
        ParseResult result = new ParseResult();
        result.setMessageType("MT103");
        Map<String, String> fields = new HashMap<>();

        try {
            String[] lines = rawMessage.split("\n");
            for (String line : lines) {
                line = line.trim();

                if (line.startsWith(":20:")) fields.put("TransactionRef", line.substring(4));
                else if (line.startsWith(":23B:")) fields.put("BankOpCode", line.substring(5));
                else if (line.startsWith(":32A:")) {
                    // :32A:YYMMDDCCCAMOUNT
                    String val = line.substring(5);
                    fields.put("ValueDate", val.substring(0, 6));
                    fields.put("Currency", val.substring(6, 9));
                    fields.put("Amount", val.substring(9));
                }
                else if (line.startsWith(":50K:")) fields.put("Ordering Customer", line.substring(5));
                else if (line.startsWith(":57A:")) fields.put("Account With Institution", line.substring(5));
                else if (line.startsWith(":59:"))  fields.put("Beneficiary", line.substring(4));
                else if (line.startsWith(":70:"))  fields.put("Remittance Info", line.substring(4));
                else if (line.startsWith(":71A:")) fields.put("Charges", line.substring(5));
            }

            result.setFields(fields);
            result.setValid(!fields.isEmpty());
            result.setMessage(fields.isEmpty() ? "No valid MT103 fields found." : "MT103 parsed successfully.");

        } catch (Exception e) {
            result.setValid(false);
            result.setMessage("Parse error: " + e.getMessage());
        }

        return result;
    }

    /**
     * Parse a SWIFT MT950 (Statement Message).
     */
    public ParseResult parseMT950(String rawMessage) {
        ParseResult result = new ParseResult();
        result.setMessageType("MT950");
        Map<String, String> fields = new HashMap<>();

        try {
            String[] lines = rawMessage.split("\n");
            for (String line : lines) {
                line = line.trim();
                if (line.startsWith(":20:"))  fields.put("TransactionRef", line.substring(4));
                else if (line.startsWith(":25:"))  fields.put("AccountId", line.substring(4));
                else if (line.startsWith(":28C:")) fields.put("StatementSeq", line.substring(5));
                else if (line.startsWith(":60F:")) fields.put("OpeningBalance", line.substring(5));
                else if (line.startsWith(":62F:")) fields.put("ClosingBalance", line.substring(5));
            }

            result.setFields(fields);
            result.setValid(!fields.isEmpty());
            result.setMessage(fields.isEmpty() ? "No valid MT950 fields found." : "MT950 parsed successfully.");

        } catch (Exception e) {
            result.setValid(false);
            result.setMessage("Parse error: " + e.getMessage());
        }

        return result;
    }

    /**
     * Validate IBAN format (UAE standard).
     */
    public boolean validateIBAN(String iban) {
        if (iban == null || iban.isEmpty()) return false;
        iban = iban.replace(" ", "").toUpperCase();
        // UAE IBAN: AE + 2 check digits + 3 bank code + 16 account = 23 chars
        if (!iban.startsWith("AE") || iban.length() != 23) return false;
        return iban.matches("AE[0-9]{21}");
    }
}
