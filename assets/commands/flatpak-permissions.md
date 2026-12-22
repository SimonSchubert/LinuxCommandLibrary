# TAGLINE

List dynamic Flatpak permissions

# TLDR

List **all** permission entries

```flatpak permissions```

List the entries of one **table**

```flatpak permissions [notifications]```

List the entry for one **object** in a table

```flatpak permissions [devices] [camera]```

# SYNOPSIS

**flatpak permissions** [_options_] [_table_] [_id_]

# PARAMETERS

**-v**, **--verbose**
> Print debug information while the command runs.

**--ostree-verbose**
> Print OSTree debug information while the command runs.

**-h**, **--help**
> Show help and exit.

# DESCRIPTION

**flatpak permissions** lists the dynamic permissions kept in the Flatpak permission store. These are the choices made at runtime through portals, for example whether an application may send notifications, take screenshots or run in the background.

Without arguments all entries of all tables are listed. One argument selects a table, and a second one selects an object ID in that table. Each portal generally has its own table, and the format of the entries is specific to that portal.

# CAVEATS

The static permissions an application is built with are not shown here. Use **flatpak info --show-permissions** for those and **flatpak override** to change them. Entries only appear after a portal has stored a decision.

# INSTALL

```apt: sudo apt install flatpak```

```dnf: sudo dnf install flatpak```

```pacman: sudo pacman -S flatpak```

```apk: sudo apk add flatpak```

```zypper: sudo zypper install flatpak```

```nix: nix profile install nixpkgs#flatpak```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[flatpak](/man/flatpak)(1), [flatpak-override](/man/flatpak-override)(1), [flatpak-info](/man/flatpak-info)(1)

# RESOURCES

```[Source code](https://github.com/flatpak/flatpak)```

```[Documentation](https://docs.flatpak.org/en/latest/flatpak-command-reference.html#flatpak-permissions)```

<!-- verified: 2026-12-22 -->
