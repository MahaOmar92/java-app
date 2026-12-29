# Console Calculator

A Java 17 console calculator for adding, subtracting, multiplying, and dividing
numbers.

## Run

With Java 17 and Maven installed:

```sh
mvn package
calc add 5 6
calc add 1 2 4
calc subtract 5 6
calc multiply 5 6
calc multiply 2 3 4
calc divide 12 3
```

The `calc` command is configured in this Mac user's `~/.zshrc`. Run it from the
project root, after building with `mvn package`. Open a new terminal or run
`source ~/.zshrc` to load the alias in an existing terminal. Each command prints
the result directly; supported operation names are `add`, `subtract`, `multiply`,
and `divide`. Addition and multiplication accept either two or three numbers.

Running `calc` without arguments still starts the interactive calculator.

## Test

```sh
mvn test
```
