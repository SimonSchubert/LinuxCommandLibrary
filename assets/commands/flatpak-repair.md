# TAGLINE

Repair a Flatpak installation

# TLDR

Repair the **system-wide** installation

```sudo flatpak repair```

Repair the **per-user** installation

```flatpak repair --user```

Only **report** problems

```flatpak repair --dry-run```

**Reinstall** everything

```sudo flatpak repair --reinstall-all```

# SYNOPSIS

**flatpak repair** [_options_]

# PARAMETERS

**-u**, **--user**
> Repair the per-user installation.

**--system**
> Repair the default system-wide installation.

**--installation=**_name_
> Repair a system-wide installation defined in **/etc/flatpak/installations.d/**.

**--dry-run**
> Report inconsistencies without making any changes.

**--reinstall-all**
> Reinstall all refs, whether or not they were removed from the repository.

**-v**, **--verbose**
> Print debug information while the command runs.

# DESCRIPTION

**flatpak repair** fixes an installation by pruning and reinstalling invalid objects. It scans the locally available refs, verifies each commit they point to, removes invalid objects and the refs that used them, prunes everything that is no longer referenced, and finally reinstalls deployed refs that are missing from the repository.

It is the first thing to try when installs or updates fail with checksum or missing object errors.

# CAVEATS

Root privileges are required to change the system installation. Reinstalling needs network access to the remotes, and **--reinstall-all** downloads every application and runtime again. Application data in **~/.var/app** is not part of the repair.

# INSTALL

```apt: sudo apt install flatpak```

```dnf: sudo dnf install flatpak```

```pacman: sudo pacman -S flatpak```

```apk: sudo apk add flatpak```

```zypper: sudo zypper install flatpak```

```nix: nix profile install nixpkgs#flatpak```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[flatpak](/man/flatpak)(1), [flatpak-update](/man/flatpak-update)(1), [flatpak-uninstall](/man/flatpak-uninstall)(1), [ostree](/man/ostree)(1)

# RESOURCES

```[Source code](https://github.com/flatpak/flatpak)```

```[Documentation](https://docs.flatpak.org/en/latest/flatpak-command-reference.html#flatpak-repair)```

<!-- verified: 2026-12-22 -->
