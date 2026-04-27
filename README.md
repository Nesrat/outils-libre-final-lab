# Pricing Engine Lab

This project is a Gradle-based Java lab for a pricing and discount engine. The goal is to calculate order totals from item prices, quantities, customer type, and discount codes.

## Project structure

- `src/main/java/com/example/pricing` — Java source code
- `src/test/java/com/example/pricing` — JUnit tests
- `src/integration/python` — Python-based integration test

## Build and test

Run unit tests with Gradle:

```powershell
gradle test
```

Run the Python integration test:

```powershell
python src/integration/python/test_pricing_engine.py
```

If you do not have Gradle installed, install it or run `gradle wrapper` from the project root after installing a JDK.

## Notes

- `BadPricingEngine` contains an intentionally poor design to use as a refactoring starting point.
- `PricingEngine` is a cleaner implementation with separate data classes and calculation methods.
