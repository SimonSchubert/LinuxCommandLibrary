# TAGLINE

Freestanding Lisp interpreter for Linux

# TLDR

Run a **program** from a file

```lone < [path/to/program.ln]```

Run a program from a **pipe**

```echo "(import (lone) (linux system-call)) (system-call 'write 1 \"Hello\" 5)" | lone```

Pass **arguments** to a program

```lone [arg1] [arg2] < [path/to/program.ln]```

**Build** the interpreter from source

```make lone```

# SYNOPSIS

**lone** [_arguments_] < _program_

# DESCRIPTION

**lone** is an interpreter for Lone Lisp, a language that runs directly on top of the Linux kernel. It has no dependencies, not even the C standard library, and gives programs full access to Linux **system calls**. The interpreter reads its program from standard input.

The language offers integers, texts, byte buffers, lists, vectors, tables, closures, generators and delimited continuations. Functions come from modules such as **lone**, **math**, **list**, **text** and **linux**, which have to be imported.

The companion tool **lone-embed** stores a program and its modules in an ELF segment of a copy of the interpreter, which results in a self-contained executable.

# CAVEATS

Only **x86_64** and **aarch64** Linux are supported. There is no interactive prompt and no option parsing: all arguments are handed to the program. Floating point numbers are not implemented yet. The interpreter has to be built from source with GNU Make.

# SEE ALSO

[sbcl](/man/sbcl)(1), [guile](/man/guile)(1), [scheme](/man/scheme)(1), [clisp](/man/clisp)(1)

# RESOURCES

```[Source code](https://github.com/lone-lang/lone)```

<!-- verified: 2026-12-22 -->
