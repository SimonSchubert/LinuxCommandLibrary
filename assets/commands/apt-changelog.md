# TAGLINE

Display the changelog of a Debian package

# TLDR

Show the changelog of a **package**

```apt changelog [package]```

Show the changelog of a specific **version**

```apt changelog [package]=[version]```

Show the changelog from a specific **release**

```apt changelog [package]/[release]```

Print the changelog **address** instead of downloading it

```apt changelog --print-uris [package]```

# SYNOPSIS

**apt changelog** [_options_] _package_[=_version_ | /_release_] ...

# PARAMETERS

**--print-uris**
> Print the URI of the changelog without fetching it.

**-d**, **--download-only**
> Save the changelog in the current directory instead of displaying it.

**-c**, **--config-file** _file_
> Read an additional configuration file.

**-o**, **--option** _name=value_
> Set a configuration option for this run.

# DESCRIPTION

**apt changelog** downloads the changelog of a package and shows it in a pager. By default it displays the changelog for the version that is installed. A different version can be selected with **=** or a release with **/**, the same way as for **apt install**.

It is the quickest way to see what a pending upgrade changes, including the security issues it fixes.

# CAVEATS

The changelog is fetched from a server that the repository advertises, so a network connection is normally needed. Third-party repositories often do not publish changelogs, in which case the command fails for their packages.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-show](/man/apt-show)(1), [apt-list](/man/apt-list)(1), [apt-get](/man/apt-get)(8)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt-get.8.en.html)```

<!-- verified: 2026-12-22 -->
