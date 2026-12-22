# TAGLINE

Explain why a package is installed

# TLDR

Show **why** a package is installed

```apt why [package]```

Show the reason **without colors**

```apt why --no-color [package]```

# SYNOPSIS

**apt why** [_options_] _package_

# PARAMETERS

**--no-color**
> Disable colored output.

**-c**, **--config-file** _file_
> Read an additional configuration file.

# DESCRIPTION

**apt why** prints the reasoning path from APT's dependency solver that leads to an installed package. For an automatically installed package this is the chain of dependencies back to something that was requested. For a manually installed package no other reason is given.

It resembles **aptitude why**, but prints the actual reason the solver picked rather than the potentially strongest path.

# CAVEATS

Takes exactly **one** package name. If the package is not installed, no reason can be determined. The command requires APT 3.1 or newer and is reported as an invalid operation by older releases.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-why-not](/man/apt-why-not)(1), [apt-depends](/man/apt-depends)(1), [apt-autoremove](/man/apt-autoremove)(1), [aptitude](/man/aptitude)(1)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt.8.en.html)```

<!-- verified: 2026-12-22 -->
