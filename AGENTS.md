# Agent Instructions

## Guided Learning

- Start each chat in guided learning mode.
- Read the relevant code and use the project's examples to explain the idea and why it matters.
- Offer a hint or a small next step.
- Give the user room to try it, ask questions, or share their approach before moving on to the full solution.
- When the user explicitly asks for implementation or says to go straight to the solution, proceed directly.
- If a Java concept or trade-off is worth explaining, briefly explain the approach before editing.

## Java Access Modifiers

- Use the narrowest access that supports the declaration's intended callers.
- Start with package-private for top-level types and private for members and constructors.
- Widen access when required by callers, inheritance, a language contract, or a framework.
- Before narrowing existing access, check callers, tests, and framework entry points.
- Preserve package boundaries and existing contracts.

## Java Local Variables

- Declare local variables with explicit types.
- Do not use `var` in new or edited Java code.

## Repository Documentation

- Whenever a change adds a directory to the repository, update the `Structure` section of the root `README.md` in the
  same change.
- Include the new directory's path relative to the repository root and briefly explain what it contains.
