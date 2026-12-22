# TAGLINE

Show package source priorities and candidate versions

# TLDR

Show the priorities of **all sources**

```apt policy```

Show installed, candidate and available versions of a **package**

```apt policy [package]```

Show the policy of **several** packages

```apt policy [package1] [package2]```

# SYNOPSIS

**apt policy** [_options_] [_package_ ...]

# PARAMETERS

**-c**, **--config-file** _file_
> Read an additional configuration file.

**-o**, **--option** _name=value_
> Set a configuration option for this run.

# DESCRIPTION

**apt policy** helps debug issues with APT preferences. Without arguments it prints the priority of each package source. With package names it prints the installed version, the **candidate** that would be installed next, and a version table showing which source offers which version at which priority.

Three asterisks in the version table mark the version that is currently installed. The low-level equivalent is **apt-cache policy**.

# CONFIGURATION

Priorities come from **/etc/apt/preferences** and the files in **/etc/apt/preferences.d/**. By default, versions from ordinary sources have priority 500, the installed version has 100, and versions from the target release have 990. A priority above 1000 allows downgrades, and a negative priority prevents installation.

# CAVEATS

The results depend on the package lists from the last **apt update**.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-cache](/man/apt-cache)(8), [apt-mark](/man/apt-mark)(1), [apt-list](/man/apt-list)(1)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt-cache.8.en.html)```

<!-- verified: 2026-12-22 -->
