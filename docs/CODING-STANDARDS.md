# Java Coding Standards

## Java Access Modifiers

- Use the narrowest access that supports the declaration's intended callers.
- Start with package-private for top-level types and private for members and constructors.
- Widen access when required by callers, inheritance, a language contract, or a framework.
- Before narrowing existing access, check callers, tests, and framework entry points.
- Preserve package boundaries and existing contracts.

## Java Local Variables

- Declare local variables with explicit types.
- Do not use `var` in new or edited Java code.
