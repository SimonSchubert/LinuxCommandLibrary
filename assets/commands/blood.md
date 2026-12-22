# TAGLINE

Compiler and toolchain for the Blood language

# TLDR

Create a new **project**

```blood new [hello]```

**Run** the project

```blood run```

Run the **tests**

```blood test```

Run tests whose name **contains** a text

```blood test -k '[name]'```

**Check** the code without building

```blood check```

**Lint** and preview fixes

```blood lint --fix --dry-run```

**Build** a program

```blood build -o [output]```

**Add** a package

```blood pkg add [package]```

Read the built-in **guide**

```blood guide [topic]```

**Update** to the latest release

```blood update```

# SYNOPSIS

**blood** [_options_] _command_ [_args_]

# PARAMETERS

**--json**
> Print machine-readable output.

**--format=**_format_
> Output format: **tty**, **compact** or **json**.

**--no-color**
> Disable colors.

**--all-errors**
> Show all errors.

**--help-all**
> Show the complete help.

# SUBCOMMANDS

**new** [_path_]
> Create a project. **--lib** and **--workspace** select other layouts.

**check**, **lint**
> Check types and ownership, or look for questionable code.

**test**
> Run tests. **--seed**, **--fuzz** and **--replay** control property-based tests.

**build**, **run**
> Build or run a program. **--release** and **--target** select the mode and platform.

**bench**, **profile**
> Measure performance.

**map**, **show**
> Print signatures and definitions.

**pkg**
> Add, remove, update and inspect packages.

**toolchain**
> Install and select compiler versions.

**cache prune**
> Reduce the size of the cache.

**lsp**
> Start the language server.

**guide** [_topic_]
> Print the offline documentation.

# DESCRIPTION

**blood** is the command-line tool of Blood, a systems programming language that compiles to native code and WebAssembly. One program contains the compiler, test runner, linter, package manager and language server. The language checks ownership at compile time without a garbage collector or lifetime parameters.

Checks and tests are incremental: earlier results are reused, and tests whose outcome cannot have changed are skipped. Functions declare the services they use, such as the file system or clock, so tests can replace them.

# CONFIGURATION

**BLOOD_CPU=generic** builds for older processors and **BLOOD_CC** selects the C compiler. Projects can pin a compiler version, which is downloaded when it is missing.

# CAVEATS

Blood is in early **pre-alpha** without backward compatibility before 1.0. The project states that its ownership checker has known gaps, that its cryptography and TLS are unaudited, and that they should not be used in production. On Linux, Clang 16 or newer and glibc 2.27 or newer are required.

# SEE ALSO

[rustc](/man/rustc)(1), [cargo](/man/cargo)(1), [zig](/man/zig)(1), [go](/man/go)(1)

# RESOURCES

```[Source code](https://github.com/anomalyco/blood)```

```[Homepage](https://blood-lang.org)```

```[Documentation](https://github.com/anomalyco/blood/blob/HEAD/docs/guide/README.md)```

<!-- verified: 2026-12-22 -->
