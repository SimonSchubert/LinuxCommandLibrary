# TAGLINE

Change options of a Flatpak remote

# TLDR

Point a remote at a **new URL**

```flatpak remote-modify --url [url] [name]```

**Disable** a remote

```flatpak remote-modify --disable [name]```

**Enable** a remote

```flatpak remote-modify --enable [name]```

Disable a remote in the **per-user** installation

```flatpak remote-modify --user --disable [name]```

Turn **GPG checks** off for an existing remote

```flatpak remote-modify --no-gpg-verify [name]```

# SYNOPSIS

**flatpak remote-modify** [_OPTION_...] _NAME_

# PARAMETERS

**-u**, **--user**
> Change the per-user installation.

**--system**
> Change the default system-wide installation.

**--installation** _name_
> Change the named system-wide installation.

**--url** _url_
> Replace the remote URL.

**--disable**
> Disable the remote. Disabled remotes are not updated automatically.

**--enable**
> Enable the remote.

**--gpg-verify**
> Require GPG verification.

**--no-gpg-verify**
> Disable GPG verification.

**--prio** _priority_
> Set the remote priority. A higher number is preferred.

**--enumerate**
> Use the remote when listing applications.

**--no-enumerate**
> Keep the remote out of application listings and runtime dependency resolution.

**--use-for-deps**
> Allow the remote to satisfy runtime dependencies.

**--no-use-for-deps**
> Do not use the remote for automatic runtime dependencies.

**--filter** _file_
> Set the local filter file. **--no-filter** clears it.

**--update-metadata**
> Refresh extra metadata from the repository summary. Title and default branch are read.

**--collection-id** _id_
> Set the collection ID published by the remote. Set this only to the ID the remote itself provides.

**-v**, **--verbose**
> Print debug information.

# DESCRIPTION

**flatpak remote-modify** changes the configuration of a remote that **flatpak remote-add** already created. _NAME_ is that remote's local name. Options that were available at add time, including title, priority, GPG, and filters, can be changed here.

When **--user**, **--system**, and **--installation** are omitted, Flatpak edits the installation that has the named remote.

# SEE ALSO

[flatpak](/man/flatpak)(1), [flatpak-remote-add](/man/flatpak-remote-add)(1), [flatpak-remote-delete](/man/flatpak-remote-delete)(1), [flatpak-remotes](/man/flatpak-remotes)(1)

# RESOURCES

```[Source code](https://github.com/flatpak/flatpak)```

```[Documentation](https://docs.flatpak.org/en/latest/flatpak-command-reference.html#flatpak-remote-modify)```

<!-- verified: 2026-11-28 -->
