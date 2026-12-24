# Sealed Types and Pattern Matching

Formats accepted and denied order submissions using two forms of pattern matching.

## Responsibilities

1. **Sealed Interface (`OrderSubmissionResult`):** declares which types can represent an order submission result.
2. **Entry Point (`SealedTypesApp`):** passes both results to an `instanceof` formatter and a `switch` formatter.

## Learning Notes

- The `permits` clause restricts direct implementations to `Accepted` and `Denied`.
- An `instanceof` pattern binds a variable of the matched type inside the branch.
- The Java 21 `switch` expression covers all permitted types and needs no `default` branch.
- Add a `Pending` result to `permits` and implement it as a record.
  The compiler will require a new switch case.
  The `instanceof` formatter still compiles and reaches its fallback if passed a `Pending` result.

## Concept Flow

```mermaid
flowchart LR
    Result["Sealed result"] --> Accepted
    Result --> Denied
```

## Implementation Flow

```mermaid
flowchart LR
    SealedTypesApp --> Instanceof["formatWithInstanceof"]
    SealedTypesApp --> Switch["formatWithSwitch"]
    Instanceof --> Output["Result message"]
    Switch --> Output
```
