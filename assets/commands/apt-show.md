# TAGLINE

Show detailed information about packages.

# TLDR

**Show** one package

```apt show [package]```

**Show** several packages

```apt show [package1] [package2]```

Show one **version**

```apt show [package]=[version]```

Show **every available version**

```apt show -a [package]```

# SYNOPSIS

**apt show** [_options_] _package_...

# DESCRIPTION

**apt show** prints the package record for each argument: description, dependencies, size, maintainer, and the repository the candidate comes from. With no version pin, the candidate version is shown.

The command is a subcommand of **apt**. **apt-cache show** prints records in a similar form.

# PARAMETERS

**-a**, **--all-versions**
> Print every available version of each package, including versions that are not the candidate.

_package_=_version_
> Select that version of the package.

**-c**, **--config-file** _file_
> Read the named APT configuration file.

**-o**, **--option** _key=value_
> Set a configuration option for this run.

# CAVEATS

The record describes the package in the index, which can differ from the copy currently installed. Run **apt update** first when the index is stale. A virtual package name may match more than one provider.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-11-28 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-cache](/man/apt-cache)(8), [apt-get](/man/apt-get)(8), [dpkg](/man/dpkg)(1)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/apt.8)```

<!-- verified: 2026-11-28 -->
