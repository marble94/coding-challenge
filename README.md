![CI](https://github.com/marble94/coding-challenge/actions/workflows/ci.yml/badge.svg)

# Shopping Basket

A virtual shopping basket with configurable sales deals.

## Run

Requires JDK 25 on `JAVA_HOME`.

```bash
./mvnw verify
./mvnw spring-boot:run
```

The first build activates the Git hooks in `.githooks` (Conventional Commits, auto-formatting).

## Configuration

Inventory and deals live in `application.yml`:

```yaml
shop:
  inventory:
    A0001: 12.99
    A0002: 3.99
  deals:
    - product: A0002
      type: BUY_ONE_GET_ONE_FREE
    - product: A0001
      type: PERCENT_OFF
      percent: 10
```

Invalid configuration (non-positive price, deal for an unknown product, missing percent, two deals
for one product) stops the application at startup.

## Design

Layered and domain-centric: `web -> application -> domain <- config`. The `domain` package is plain
Java with no Spring dependency.

- **`Basket`** owns its contents (`scan`, `total`, `items`, `clear`) and delegates pricing.
- **`PriceCalculator`** owns pricing: sum of (price * quantity) - sum of discounts, per product.
- **`DealType`** implements each deal's discount; a new deal is one enum value plus one test.
- **`Money`** wraps `BigDecimal`: non-negative, two decimals, `HALF_UP`. Discounts are rounded
  per product line.
