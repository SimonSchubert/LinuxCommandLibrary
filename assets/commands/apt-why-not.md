# TAGLINE

Explain why a package cannot be installed

# TLDR

Show why a package is **not installable**

```apt why-not [package]```

Show the reason **without colors**

```apt why-not --no-color [package]```

# SYNOPSIS

**apt why-not** [_options_] _package_

# PARAMETERS

**--no-color**
> Disable colored output.

**-c**, **--config-file** _file_
> Read an additional configuration file.

# DESCRIPTION

**apt why-not** prints the reasoning path from APT's dependency solver that led it to decide a package is not installable, such as a conflict with an installed package or a dependency that cannot be satisfied. It is similar to **aptitude why-not**, but reports the reason the solver actually used.

# CAVEATS

Takes exactly **one** package name. The command may not always yield a result, even if the package is uninstallable. It requires APT 3.1 or newer.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-why](/man/apt-why)(1), [apt-depends](/man/apt-depends)(1), [apt-policy](/man/apt-policy)(1), [aptitude](/man/aptitude)(1)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt.8.en.html)```

<!-- verified: 2026-12-22 -->
