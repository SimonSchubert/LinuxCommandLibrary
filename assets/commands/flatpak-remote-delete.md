# TAGLINE

Remove a Flatpak remote repository

# TLDR

**Remove** a remote

```flatpak remote-delete [name]```

Remove it from the **per-user** installation

```flatpak remote-delete --user [name]```

Remove it from the **system** installation

```flatpak remote-delete --system [name]```

Remove a remote that **installed apps still use**

```flatpak remote-delete --force [name]```

# SYNOPSIS

**flatpak remote-delete** [_OPTION_...] _NAME_

# PARAMETERS

**-u**, **--user**
> Change the per-user installation.

**--system**
> Change the default system-wide installation.

**--installation** _name_
> Change the named system-wide installation.

**--force**
> Remove the remote even when installed applications or runtimes still come from it.

**-v**, **--verbose**
> Print debug information.

**-h**, **--help**
> Show help and exit.

# DESCRIPTION

**flatpak remote-delete** removes a remote from the Flatpak configuration. _NAME_ is the name shown by **flatpak remotes**. When **--user**, **--system**, and **--installation** are all omitted, Flatpak uses the installation that actually has that remote.

Deleting the remote drops the client configuration for it. Installed applications stay on disk. Without **--force**, a remote that installed apps or runtimes still depend on is left in place.

# SEE ALSO

[flatpak](/man/flatpak)(1), [flatpak-remotes](/man/flatpak-remotes)(1), [flatpak-remote-add](/man/flatpak-remote-add)(1), [flatpak-remote-modify](/man/flatpak-remote-modify)(1)

# RESOURCES

```[Source code](https://github.com/flatpak/flatpak)```

```[Documentation](https://docs.flatpak.org/en/latest/flatpak-command-reference.html#flatpak-remote-delete)```

<!-- verified: 2026-11-28 -->
