# TAGLINE

Download package indexes from configured sources.

# TLDR

**Refresh** the package lists

```sudo apt update```

Refresh **quietly**

```sudo apt update -q```

Use a **specific configuration file**

```sudo apt update -c [path/to/apt.conf]```

**Print the index URIs** and do not download them

```apt update --print-uris```

# SYNOPSIS

**apt update** [_options_]

# DESCRIPTION

**apt update** resynchronizes the package index files from the sources in `/etc/apt/sources.list` and `/etc/apt/sources.list.d/`. After it finishes, **apt install** and **apt upgrade** see the current package versions.

The command is a subcommand of **apt**. **apt-get update** does the same work. Updating the index does not install or upgrade packages.

# PARAMETERS

**-q**, **--quiet**
> Produce less output. Repeat for quieter logs.

**--print-uris**
> Print the URIs of the index files. Do not download them.

**-c**, **--config-file** _file_
> Read the named APT configuration file.

**-o**, **--option** _key=value_
> Set a configuration option for this run.

**-h**, **--help**
> Show help and exit.

# CAVEATS

A failed signature check or an unreachable mirror leaves the previous index in place for that source and reports an error. Root is required to write `/var/lib/apt/lists/`.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-11-28 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-get](/man/apt-get)(8), [apt-install](/man/apt-install)(8), [apt-cache](/man/apt-cache)(8)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/apt.8)```

<!-- verified: 2026-11-28 -->
