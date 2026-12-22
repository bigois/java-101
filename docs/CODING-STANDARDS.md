# Java Coding Standards

## Access Modifiers

- Use the narrowest visibility that supports the intended callers and contracts.
- For new declarations, start with package-private top-level types and private members and constructors.
- Widen visibility when required by callers, inheritance, language contracts, or frameworks.
- Before reducing existing visibility, check callers, tests, and framework entry points.
- Preserve package boundaries and existing contracts.

## Local Variables

- Use explicit types for new or modified local variable declarations.
- Use `var` only in examples that explicitly teach local variable type inference.
