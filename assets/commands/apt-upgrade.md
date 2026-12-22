# TAGLINE

Install available package upgrades

# TLDR

**Upgrade** all installed packages

```sudo apt upgrade```

**Simulate** the upgrade

```apt upgrade --simulate```

Answer **yes** to all prompts

```sudo apt upgrade --yes```

Only **download** the upgrades

```sudo apt upgrade --download-only```

List what is **upgradable** beforehand

```apt list --upgradable```

# SYNOPSIS

**apt upgrade** [_options_] [_package_ ...]

# PARAMETERS

**-s**, **--simulate**
> Show what would happen without changing the system.

**-y**, **--yes**
> Assume yes for all prompts and run non-interactively.

**-d**, **--download-only**
> Retrieve the package files without unpacking or installing them.

**--without-new-pkgs**
> Do not install additional packages while upgrading.

# DESCRIPTION

**apt upgrade** installs the available upgrades of all installed packages from the configured sources. New packages are installed if they are required to satisfy dependencies, but existing packages are **never removed**. If an upgrade would require a removal, that package is kept at its current version.

When a package is given as an argument, it is installed before the upgrade starts. Use **apt full-upgrade** when packages are held back because something has to be removed.

# CAVEATS

Run **apt update** first, since the command works from the local package lists. Packages can also be held back by **apt-mark hold** or by phased updates on Ubuntu. In contrast to **apt upgrade**, plain **apt-get upgrade** does not install new packages.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-full-upgrade](/man/apt-full-upgrade)(1), [apt-update](/man/apt-update)(1), [apt-list](/man/apt-list)(1), [apt-mark](/man/apt-mark)(1)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt.8.en.html)```

<!-- verified: 2026-12-22 -->
