# TAGLINE

Download Debian source packages

# TLDR

Download and **unpack** a source package

```apt source [package]```

Download a specific **version**

```apt source [package]=[version]```

Download from a specific **release**

```apt source [package]/[release]```

Download **without unpacking**

```apt source --download-only [package]```

Download and **build** the binary package

```apt source --compile [package]```

Print the **URLs** instead of downloading

```apt source --print-uris [package]```

# SYNOPSIS

**apt source** [_options_] _package_[=_version_ | /_release_] ...

# PARAMETERS

**-d**, **--download-only**
> Fetch the source archives without unpacking them.

**-b**, **--compile**, **--build**
> Compile the source package after downloading it.

**--only-source**
> Do not map the given names through the binary package table.

**--dsc-only**, **--diff-only**, **--tar-only**
> Download only the named part of the source archive.

**--print-uris**
> Print the URIs of the files instead of fetching them.

# DESCRIPTION

**apt source** fetches source packages into the current directory and unpacks them with **dpkg-source**, applying the Debian patches. APT picks the newest available version unless another version or release is given. Binary package names are mapped to the source package they are built from.

Source packages are tracked separately from binary ones, and the command does not install anything. Use **apt build-dep** to install what is needed to compile the result.

# CAVEATS

The configured sources must contain **deb-src** entries, otherwise APT reports that it cannot find any. Unpacking requires the **dpkg-dev** package. Root privileges are not needed and are best avoided, since the unpacked files would belong to root.

# INSTALL

```apt: sudo apt install apt```

```dnf: sudo dnf install apt```

```pacman: sudo pacman -S apt```

```apk: sudo apk add apt```

```brew: brew install apt```

```nix: nix profile install nixpkgs#apt```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[apt](/man/apt)(8), [apt-showsrc](/man/apt-showsrc)(1), [apt-download](/man/apt-download)(1), [dpkg-buildpackage](/man/dpkg-buildpackage)(1), [apt-get](/man/apt-get)(8)

# RESOURCES

```[Source code](https://salsa.debian.org/apt-team/apt)```

```[Documentation](https://manpages.debian.org/unstable/apt/apt-get.8.en.html)```

<!-- verified: 2026-12-22 -->
