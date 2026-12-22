# TAGLINE

Protect Flatpak runtimes from automatic removal

# TLDR

List the **current pins**

```flatpak pin```

**Pin** a runtime

```flatpak pin [org.freedesktop.Platform//24.08]```

Pin in the **per-user** installation

```flatpak pin --user [org.freedesktop.Platform//24.08]```

Pin every runtime that matches a **pattern**

```flatpak pin "runtime/[org.domain].*"```

**Remove** a pin

```flatpak pin --remove [org.freedesktop.Platform//24.08]```

# SYNOPSIS

**flatpak pin** [_options_] [_pattern_ ...]

# PARAMETERS

**--remove**
> Remove matching patterns instead of adding them.

**-u**, **--user**
> Work on the per-user installation.

**--system**
> Work on the default system-wide installation.

**--installation=**_name_
> Work on a system-wide installation defined in **/etc/flatpak/installations.d/**.

**-v**, **--verbose**
> Print debug information while the command runs.

# DESCRIPTION

**flatpak pin** maintains the list of patterns that define which runtimes are pinned. A pinned runtime is never uninstalled automatically, whereas unused runtimes otherwise are from time to time. This is useful for a runtime that is needed for development but that no installed application depends on.

A pattern is a partial ref in which an asterisk matches anything within one part of the ref. Runtimes that were installed explicitly, rather than as a dependency, are pinned automatically.

# CAVEATS

Only runtimes can be pinned, not applications. To remove a pin, give the pattern as **flatpak pin** lists it. Pinning does not hold a runtime at a version. Use **flatpak mask** to block updates.

# INSTALL

```apt: sudo apt install flatpak```

```dnf: sudo dnf install flatpak```

```pacman: sudo pacman -S flatpak```

```apk: sudo apk add flatpak```

```zypper: sudo zypper install flatpak```

```nix: nix profile install nixpkgs#flatpak```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[flatpak](/man/flatpak)(1), [flatpak-uninstall](/man/flatpak-uninstall)(1), [flatpak-mask](/man/flatpak-mask)(1), [flatpak-list](/man/flatpak-list)(1)

# RESOURCES

```[Source code](https://github.com/flatpak/flatpak)```

```[Documentation](https://docs.flatpak.org/en/latest/flatpak-command-reference.html#flatpak-pin)```

<!-- verified: 2026-12-22 -->
