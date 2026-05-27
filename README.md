# ⚡ Swift ISO20022 Message Parser & Validator

> MT103 / MT950 Parser + UAE IBAN Validator — Spring Boot  
> Built by [Tajudeen Jalaudin](https://github.com/Tajudeenj)

## Overview

Parses and validates **SWIFT MT103** (Customer Credit Transfer) and **MT950** (Statement) messages, plus UAE **IBAN validation**. Built from real Swift ISO20022 migration experience at ADIB and Ahli United Bank.

## Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/swift/parse/mt103` | Parse MT103 message |
| POST | `/api/v1/swift/parse/mt950` | Parse MT950 statement |
| POST | `/api/v1/swift/validate/iban` | Validate UAE IBAN |

## Sample MT103 Input

```
:20:TXN20240001
:23B:CRED
:32A:240115AED50000,00
:50K:TAJUDEEN JALAUDIN
:57A:ADIBAEAA
:59:BENEFICIARY NAME
:70:INVOICE PAYMENT
:71A:SHA
```

## Quick Start

```bash
git clone https://github.com/Tajudeenj/swift-iso20022-parser.git
cd swift-iso20022-parser
mvn spring-boot:run
```

## Related Skills

`Swift ISO20022` `MT103` `MT950` `UAE FTS` `IBAN STP` `Java` `Spring Boot` `Banking Integration`

---
*Part of the [Tajudeen Jalaudin](https://github.com/Tajudeenj) Banking Tech Portfolio*
