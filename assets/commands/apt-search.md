# TAGLINE

Search the available packages

# TLDR

Search names and **descriptions**

```apt search [keyword]```

Require **several** terms to match

```apt search [keyword1] [keyword2]```

Search package **names only**

```apt search --names-only [keyword]```

Match names that **start with** a term

```apt search --names-only '^[keyword]'```

Show the **full description** of each result

```apt search --full [keyword]```

# SYNOPSIS

**apt search** [_options_] _regex_ ...

# PARAMETERS

**-n**, **--names-only**
> Search only the package names, not the long descriptions.

**-f**, **--full**
> Print the full description of every match.

**-c**, **--config-file** _file_
> Read an additional configuration file.

# DESCRIPTION

**apt search** looks for the given regular expressions in the names and descriptions of all available packages and displays the matches. When several expressions are given, a package has to match all of them. Installed packages are marked as such in the output.

The search uses the local package lists and needs neither root privileges nor a network connection.

# CAVEATS

The terms are POSIX regular expressions, so characters such as **+** and **.** have a special meaning and should be escaped. To find the package that contains a particular file, use **apt-file** instead.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-cache](/man/apt-cache)(8), [apt-show](/man/apt-show)(1), [apt-list](/man/apt-list)(1), [apt-file](/man/apt-file)(1)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt-cache.8.en.html)```

<!-- verified: 2026-12-22 -->
