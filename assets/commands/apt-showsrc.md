# TAGLINE

Display source package records

# TLDR

Show the **source record** of a package

```apt showsrc [package]```

Show the records of **several** packages

```apt showsrc [package1] [package2]```

Match only exact **source package names**

```apt showsrc --only-source [package]```

# SYNOPSIS

**apt showsrc** [_options_] _package_ ...

# PARAMETERS

**--only-source**
> Treat the arguments as source package names only, without mapping binary package names to their source.

**-c**, **--config-file** _file_
> Read an additional configuration file.

# DESCRIPTION

**apt showsrc** displays all source package records that match the given names. Every available version is shown, along with the binary packages it builds, its build dependencies, maintainer, repository location and the files that make up the source.

By default a binary package name is resolved to the source package it is built from. The low-level equivalent is **apt-cache showsrc**.

# CAVEATS

Source records are only available when the configured sources include **deb-src** entries and **apt update** has been run since they were added.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-source](/man/apt-source)(1), [apt-show](/man/apt-show)(1), [apt-cache](/man/apt-cache)(8)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt-cache.8.en.html)```

<!-- verified: 2026-12-22 -->
