# TAGLINE

Run 64-bit Windows programs with Wine

# TLDR

**Run** a 64-bit Windows program

```wine64 [path/to/program.exe]```

Use a separate **prefix**

```WINEPREFIX=[path/to/prefix] wine64 [path/to/program.exe]```

Show the **version**

```wine64 --version```

# SYNOPSIS

**wine64** _program_ [_arguments_]

# PARAMETERS

**--version**
> Print the version and exit.

**--help**
> Print a short help message and exit.

# DESCRIPTION

**wine64** is the 64-bit loader of Wine, the compatibility layer that runs Windows programs on Linux and other Unix-like systems. In installations with separate loaders, **wine** starts 32-bit programs and **wine64** starts 64-bit ones. Both accept the same arguments and environment variables.

# CAVEATS

Wine **11** removed the separate **wine64** binary in favor of a single **wine** loader that handles both kinds of programs. Some distributions keep the name as a link. Scripts should call **wine**. A prefix created with **WINEARCH=win32** cannot run 64-bit programs.

# INSTALL

```dnf: sudo dnf install wine```

```pacman: sudo pacman -S wine```

```apk: sudo apk add wine```

```zypper: sudo zypper install wine```

```nix: nix profile install nixpkgs#wine```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[wine](/man/wine)(1), [winecfg](/man/winecfg)(1), [wineboot](/man/wineboot)(1), [winetricks](/man/winetricks)(1), [wineserver](/man/wineserver)(1)

# RESOURCES

```[Source code](https://gitlab.winehq.org/wine/wine)```

```[Homepage](https://www.winehq.org)```

<!-- verified: 2026-12-22 -->
