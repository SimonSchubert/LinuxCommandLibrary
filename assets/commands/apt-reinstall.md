# TAGLINE

Reinstall packages that are already present.

# TLDR

**Reinstall** one or more packages

```sudo apt reinstall [package1] [package2]```

**Simulate** the reinstall

```apt reinstall -s [package]```

Answer **yes** to prompts

```sudo apt reinstall -y [package]```

**Download** the packages and stop before unpacking

```sudo apt reinstall -d [package]```

# SYNOPSIS

**apt reinstall** [_options_] _package_...

# DESCRIPTION

**apt reinstall** downloads the candidate version of each named package and installs it again, even when that version is already installed. It is the same operation as **apt install --reinstall**. Use it to restore missing or corrupted files that belong to a package.

The command is a subcommand of **apt**.

# PARAMETERS

**-y**, **--yes**
> Assume "yes" for prompts.

**-s**, **--simulate**
> Show what would be downloaded and unpacked. **--dry-run** is equivalent.

**-d**, **--download-only**
> Download package files into the APT cache. Do not unpack them.

**-c**, **--config-file** _file_
> Read the named APT configuration file.

**-o**, **--option** _key=value_
> Set a configuration option for this run.

**--no-install-recommends**
> Do not install recommended packages that are pulled in while fixing dependencies.

# CAVEATS

Reinstalling replaces files the package owns. Local changes to those conffiles can be overwritten or prompt for a decision. The command does not reset user data stored outside the package.

# SEE ALSO

[apt](/man/apt)(8), [apt-install](/man/apt-install)(8), [apt-get](/man/apt-get)(8), [dpkg](/man/dpkg)(1)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/apt.8)```

<!-- verified: 2026-11-28 -->
