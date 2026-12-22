# TAGLINE

Download Debian packages without installing them

# TLDR

**Download** a package into the current directory

```apt download [package]```

Download **several** packages

```apt download [package1] [package2]```

Download a specific **version**

```apt download [package]=[version]```

Download from a specific **release**

```apt download [package]/[release]```

Print the **URLs** instead of downloading

```apt download --print-uris [package]```

# SYNOPSIS

**apt download** [_options_] _package_[=_version_ | /_release_] ...

# PARAMETERS

**--print-uris**
> Print the URI, file name, size and hash of each file instead of fetching it.

**-q**, **--quiet**
> Omit progress indicators.

**-c**, **--config-file** _file_
> Read an additional configuration file.

**-o**, **--option** _name=value_
> Set a configuration option for this run.

# DESCRIPTION

**apt download** fetches the binary **.deb** of each named package into the current directory. Nothing is installed or unpacked, and root privileges are not required. It is handy for inspecting a package with **dpkg-deb** or carrying it to a machine without network access.

# CAVEATS

Only the named packages are downloaded, not their dependencies. To fetch a package together with the dependencies this system is missing, use **apt install --download-only**. When run as root in a directory the **_apt** user cannot write to, APT warns that the download is performed unsandboxed.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-install](/man/apt-install)(1), [apt-source](/man/apt-source)(1), [dpkg-deb](/man/dpkg-deb)(1), [apt-get](/man/apt-get)(8)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt-get.8.en.html)```

<!-- verified: 2026-12-22 -->
