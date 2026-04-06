# FX Pricing Service – Help Guide

---

## Overview

The FX Pricing Service provides real-time currency conversion options for a given base amount.  
It applies dynamic exchange rates along with configurable markup to return multiple currency options to the user.

---

## Use Case

When a user enters an amount (e.g., **100 SGD**), the system:

- Fetches latest exchange rates  
- Applies markup  
- Returns converted values in multiple currencies (INR, USD, etc.)

---

## API

### Convert Currency

```

GET /fx/convert?amount=100&base=SGD

````

---

## Request Parameters

| Parameter | Type   | Description                          |
|----------|--------|--------------------------------------|
| amount   | double | Amount entered by user               |
| base     | string | Base currency (e.g., SGD, USD)       |

---

## Response

```json
{
  "base": "SGD",
  "amount": 100.0,
  "converted": {
    "SGD": 102.00,
    "USD": 95.88,
    "INR": 8241.60
  }
}
````

---

## Flow

### 1. Request Received

```
Client → FX Service (amount, base currency)
```

---

### 2. Fetch Exchange Rates

* Retrieve latest FX rates from:

    * Cache (Redis) OR
    * External provider (fallback)

Example:

```
SGD → INR = 80.8  
SGD → USD = 0.94
```

---

### 3. Apply Markup

* Apply configurable markup (e.g., 2%)

```
final_rate = rate × (1 + markup)
```

---

### 4. Convert Amount

```
converted_amount = input_amount × final_rate
```

---

### 5. Return Response

* Return all supported currency options

---

## Pricing Logic

### Formula

```
converted_amount = amount × rate × (1 + markup)
```

---

### Example

```
Input: 100 SGD  
Rate (SGD → INR): 80.8  
Markup: 2%  

Final INR = 100 × 80.8 × 1.02 = 8241.6
```

---

## System Design

### Components

* API Layer (Spring Boot)
* Pricing Engine (Strategy Pattern)
* Exchange Rate Provider
* Cache (Redis)

---

### Strategy Pattern

Supports multiple pricing strategies:

* Flat markup
* Tier-based markup
* Country-specific pricing

---

## Performance Considerations

* Use Redis for caching exchange rates
* Avoid calling external API for every request
* Pre-warm cache periodically

---

## Error Handling

* Invalid currency → return 400
* Missing rate → fallback or error
* External API failure → use cached rates

---

## Extensibility

* Add new currencies easily
* Plug new pricing strategies
* Support real-time pricing updates

---

## Summary

* Converts base currency into multiple options
* Applies markup dynamically
* Designed for low latency and high scalability
