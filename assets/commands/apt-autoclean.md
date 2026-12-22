# TAGLINE

Remove outdated package files from the APT cache

# TLDR

Remove package files that can **no longer be downloaded**

```sudo apt autoclean```

**Simulate** the cleanup without deleting anything

```apt autoclean --simulate```

Run **quietly**, for use in logs

```sudo apt autoclean --quiet```

Use a specific **configuration file**

```sudo apt autoclean --config-file [path/to/apt.conf]```

# SYNOPSIS

**apt autoclean** [_options_]

# PARAMETERS

**-s**, **--simulate**
> Print what would be removed without changing anything.

**-q**, **--quiet**
> Produce output suitable for logging, omitting progress indicators.

**-c**, **--config-file** _file_
> Read an additional configuration file.

**-o**, **--option** _name=value_
> Set a configuration option for this run.

# DESCRIPTION

**apt autoclean** clears retrieved package files out of the local repository in **/var/cache/apt/archives**. Unlike **apt clean**, which empties the cache completely, it removes only files that can no longer be downloaded and are therefore largely useless. This lets a cache be kept for a long time without growing out of control.

The command is the same operation as **apt-get autoclean**. It does not touch installed packages.

# CAVEATS

The configuration option **APT::Clean-Installed** controls whether files of installed packages are kept. When it is set to off, those files are not erased. Packages from a repository that is temporarily missing from the sources may be seen as no longer downloadable, so run **apt update** first.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-clean](/man/apt-clean)(1), [apt-autoremove](/man/apt-autoremove)(1), [apt-get](/man/apt-get)(8)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt-get.8.en.html)```

<!-- verified: 2026-12-22 -->
