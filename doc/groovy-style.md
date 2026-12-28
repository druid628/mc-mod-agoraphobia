# Groovy Coding Style

Write Groovy with clarity and intent.

Types, control flow, and side effects should be readily apparent to the reader. Conciseness is valuable where it improves comprehension, but brevity at the expense of clarity serves little purpose.

Apply these conventions to new code and the code directly affected by a change. Avoid introducing unrelated formatting changes into a patch.

## Layout and naming

- Indent using four spaces. Opening braces belong on the same line as their declaration. Use braces for control-flow bodies, including single-line guards.
- Omit optional semicolons and limit each line to a single statement. Aim for a maximum line length of 120 characters, breaking longer calls at natural argument boundaries.
- Use explicit imports, arranged alphabetically, with static imports maintained as a separate group.
- Maintain one top-level type per file, with the filename corresponding to the declared type.
- Use `UpperCamelCase` for types, `lowerCamelCase` for methods and variables, and `UPPER_SNAKE_CASE` for constants.
- Include units in names where they convey meaningful information, such as `intervalTicks`. A reader should not have to infer whether a duration represents ticks, seconds, or milliseconds.
- Use single quotes for ordinary strings and double quotes where interpolation is required.

## Types and behaviour

Groovy affords considerable expressive freedom. Exercise that freedom deliberately rather than at the expense of predictability.

### Type declarations

- Prefer `@CompileStatic` for production logic.
- Declare explicit types for parameters, return values, fields, and framework callbacks.
- Use `def` for local variables where the type is readily apparent from the assignment.
- Specify concrete generic types for collections.
- Declare fields as `final` where reassignment is unnecessary, and favour immutable values for configuration settings and results.

### Language conventions

Use idiomatic Groovy where it improves readability without obscuring behaviour.

- Use Groovy properties for straightforward value access.
- At Java API boundaries, use the methods exposed by the API.
- Give closure parameters meaningful, explicit names where the role of `it` would otherwise be ambiguous.
- Use explicit null and boolean checks where zero, an empty collection, and missing data carry distinct meanings.

Groovy truth and the Elvis operator are useful language features, but neither should be employed where doing so erases a meaningful distinction between values.

### Control flow and side effects

Keep side effects close to the boundary responsible for them.

Favour early guards and direct control flow, particularly within framework callbacks and performance-sensitive execution paths.

Comments should explain what the implementation alone cannot readily convey: invariants, units of measurement, integration constraints, and the reasoning behind consequential decisions.

Consider the following example:

```groovy
import groovy.transform.CompileStatic

@CompileStatic
final class TimingPolicy {
    static int remainingTicks(int elapsedTicks, int intervalTicks) {
        if (elapsedTicks >= intervalTicks) {
            return 0
        }

        return intervalTicks - elapsedTicks
    }
}
```

The types, units, boundary condition, and resulting behaviour are apparent without further explanation.

## Spock specifications

Specifications should describe behaviour rather than merely demonstrate that an implementation executes.

- Name specification files using the `*Spec.groovy` convention.
- Give features descriptive names that communicate the behaviour under examination.
- Use labelled blocks, such as `given:` and `then:`, to establish a clear relationship between context and expectation.
- Use `where:` tables for boundary conditions, repeated scenarios, and variations of the same underlying behaviour.
- Keep specifications deterministic. Supply time through explicit inputs or a test clock rather than relying upon elapsed wall-clock time.
- Assert observable behaviour and favour idiomatic use of the Spock DSL.

## Gradle build scripts

Apply the same indentation, quoting, and general readability conventions to Gradle's Groovy DSL.

Where Gradle introduces its own established idioms, favour those idioms rather than forcing conventional application-code patterns upon the build script.

Project-specific version constraints and dependency policies belong in the repository's build configuration and contributor guide.

## Guiding principle

The objective is not to write the shortest possible Groovy, nor is it to write Java with Groovy syntax.

The objective is to write expressive, predictable, and maintainable Groovy.