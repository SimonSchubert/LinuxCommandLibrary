# TAGLINE

Upgrade all packages, removing some if necessary

# TLDR

**Upgrade** the whole system

```sudo apt full-upgrade```

**Simulate** the upgrade first

```apt full-upgrade --simulate```

Answer **yes** to all prompts

```sudo apt full-upgrade --yes```

Only **download** the packages

```sudo apt full-upgrade --download-only```

Refresh the lists and **upgrade in one go**

```sudo apt update && sudo apt full-upgrade```

# SYNOPSIS

**apt full-upgrade** [_options_] [_package_ ...]

# PARAMETERS

**-s**, **--simulate**
> Show what would happen without changing the system.

**-y**, **--yes**
> Assume yes for all prompts and run non-interactively.

**-d**, **--download-only**
> Retrieve the package files without unpacking or installing them.

**--autoremove**
> Also remove dependencies that are no longer needed.

# DESCRIPTION

**apt full-upgrade** performs the function of **apt upgrade** but also removes installed packages if that is needed to upgrade the system as a whole. It is the APT front end's name for **apt-get dist-upgrade** and is the usual choice for release upgrades and rolling suites such as Debian testing and unstable.

When a package is given as an argument, it is installed before the upgrade starts.

# CAVEATS

Read the list of packages to be **removed** before confirming, particularly on testing or unstable, where a transition in progress can take a desktop environment with it. Combining the command with **--yes** skips that check. The package lists are not refreshed automatically, so run **apt update** beforehand.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-upgrade](/man/apt-upgrade)(1), [apt-update](/man/apt-update)(1), [apt-get](/man/apt-get)(8)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt.8.en.html)```

<!-- verified: 2026-12-22 -->
