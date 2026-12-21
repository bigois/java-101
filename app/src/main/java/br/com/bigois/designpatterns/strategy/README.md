# Strategy Pattern

Both calculators delegate to an interchangeable strategy through an interface. Each strategy implements its own calculation.

| Example | How the strategy is selected | How it is used |
| --- | --- | --- |
| [Simple Strategy](simple) | Pass a `PaymentStrategy` to the `PaymentCalculator` constructor. | `calculate(amount)` uses that strategy for each call. |
| [Strategy with a static registry](staticregistry) | Pass a `FreightType` to `FreightCalculator.calculate(type, weightInKg)`. | The calculator looks up the strategy in the `EnumMap` it populated at construction. |

If the freight lookup returns `null`, the calculator throws `FreightArgumentException`, a subclass of `IllegalArgumentException`.

## Running the examples

Run [StrategyApp](StrategyApp.java) with Java 21. It uses a payment amount of `100.00` and a shipment of `2.5 kg`. The rates are illustrative.

| Strategy | Rule | Result |
| --- | --- | --- |
| Pix | Original amount | `100.00` |
| Credit card | Adds 3% | `103.00` |
| Standard freight | `5.00` per kg | `12.50` |
| Express freight | `8.00` per kg | `20.00` |
