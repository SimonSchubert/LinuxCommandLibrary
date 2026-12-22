# TAGLINE

List the dependencies of a package

# TLDR

List all **dependencies** of a package

```apt depends [package]```

List the dependencies of **several packages**

```apt depends [package1] [package2]```

Show only **important** dependencies

```apt depends --important [package]```

Show only dependencies that are **installed**

```apt depends --installed [package]```

Follow dependencies **recursively**

```apt depends --recurse [package]```

# SYNOPSIS

**apt depends** [_options_] _package_ ...

# PARAMETERS

**-i**, **--important**
> Print only important dependencies, that is Depends and Pre-Depends.

**--installed**
> Limit the output to packages that are currently installed.

**--recurse**
> List the dependencies of every dependency as well, printing each package once.

**--no-recommends**, **--no-suggests**
> Omit one dependency type. Similar switches exist for the other types.

# DESCRIPTION

**apt depends** lists every dependency a package declares, along with the packages that can satisfy it. Types such as Depends, Recommends, Suggests, Conflicts and Breaks are labelled. A pipe character in front of an entry marks it as one of several alternatives, and names in angle brackets are virtual packages.

It reads the local package lists, so the package does not have to be installed. The equivalent low-level command is **apt-cache depends**. For the opposite direction, use **apt rdepends**.

# CAVEATS

The output reflects the package lists from the last **apt update**. Recursive listings of large packages can run to thousands of lines.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-cache](/man/apt-cache)(8), [apt-show](/man/apt-show)(1), [apt-why](/man/apt-why)(1)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt-cache.8.en.html)```

<!-- verified: 2026-12-22 -->
