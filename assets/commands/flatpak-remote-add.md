# TAGLINE

Add a Flatpak remote repository

# TLDR

Add a remote from a **repository URL**

```flatpak remote-add flathub https://dl.flathub.org/repo/flathub.flatpakrepo```

Add it only when the name is **new**

```flatpak remote-add --if-not-exists flathub [location]```

Add a remote for the **current user**

```flatpak remote-add --user [name] [location]```

Add a remote **without GPG checks**

```flatpak remote-add --user --no-gpg-verify [name] [location]```

# SYNOPSIS

**flatpak remote-add** [_OPTION_...] _NAME_ _LOCATION_

# PARAMETERS

**--from**
> Treat _LOCATION_ as a `.flatpakrepo` file. This is the default when the location ends in that extension.

**-u**, **--user**
> Change the per-user installation.

**--system**
> Change the default system-wide installation.

**--installation** _name_
> Change the named system-wide installation from `/etc/flatpak/installations.d/`.

**--if-not-exists**
> Do nothing when a remote with this name is already configured.

**--no-gpg-verify**
> Disable GPG verification for the new remote.

**--gpg-import** _file_
> Import trusted GPG keys from a keyring file. `-` reads the keyring from standard input.

**--prio** _priority_
> Set the remote priority. The default is 1. A higher number is preferred.

**--disable**
> Add the remote in the disabled state.

**--no-enumerate**
> Keep the remote out of application listings.

**--no-use-for-deps**
> Do not use this remote when resolving runtime dependencies.

**--filter** _path_
> Apply a local allow/deny filter file to the refs this remote exposes.

**--subset** _subset_
> Limit refs to the named subset.

**-v**, **--verbose**
> Print debug information.

# DESCRIPTION

**flatpak remote-add** adds a remote repository to the Flatpak configuration. _NAME_ is the local name. _LOCATION_ is a repository URL, a filesystem path, or a `.flatpakrepo` file that describes a repository.

The system-wide installation is changed unless **--user** or **--installation** is set. A `.flatpakrepo` file can carry the GPG key and the repository URL, so a bare repository URL often needs **--gpg-import** or **--no-gpg-verify** as well.

# CAVEATS

**--no-gpg-verify** accepts whatever the remote publishes. **--filter** is local: it hides refs from this client and does not change the server.

# SEE ALSO

[flatpak](/man/flatpak)(1), [flatpak-remotes](/man/flatpak-remotes)(1), [flatpak-remote-modify](/man/flatpak-remote-modify)(1), [flatpak-remote-delete](/man/flatpak-remote-delete)(1), [flatpak-install](/man/flatpak-install)(1)

# RESOURCES

```[Source code](https://github.com/flatpak/flatpak)```

```[Documentation](https://docs.flatpak.org/en/latest/flatpak-command-reference.html#flatpak-remote-add)```

<!-- verified: 2026-11-28 -->
