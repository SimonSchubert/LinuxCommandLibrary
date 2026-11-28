# TAGLINE

List applications and runtimes in a Flatpak remote

# TLDR

List refs from **every** configured remote

```flatpak remote-ls```

List one **remote**

```flatpak remote-ls [remote]```

List only **applications**

```flatpak remote-ls --app [remote]```

List only **runtimes**

```flatpak remote-ls --runtime [remote]```

List refs that have **updates**

```flatpak remote-ls --updates```

Include locale and debug **extensions**

```flatpak remote-ls --all [remote]```

Show arches, branches, and **commits**

```flatpak remote-ls --show-details [remote]```

# SYNOPSIS

**flatpak remote-ls** [_OPTION_...] [_REMOTE_]

# PARAMETERS

**-u**, **--user**
> Use the per-user installation.

**--system**
> Use the default system-wide installation.

**--installation** _name_
> Use the named system-wide installation.

**--app**
> List applications and omit runtimes.

**--runtime**
> List runtimes and omit applications.

**-a**, **--all**
> Include locale extensions, debug extensions, and secondary architectures that are hidden by default.

**--updates**
> List only refs that have an update available.

**-d**, **--show-details**
> Add architecture, branch, and commit columns. Equivalent to **--columns=all**.

**--columns** _fields_
> Choose columns. **help** lists the field names. Names may be shortened to a unique prefix.

**--arch** _arch_
> Limit the list to one architecture. An asterisk shows every architecture.

**--cached**
> Prefer the local cache, which can be out of date.

**--app-runtime** _runtime_
> List applications that use the given runtime.

# DESCRIPTION

**flatpak remote-ls** lists applications and runtimes published by a remote. With no _REMOTE_, every configured remote is listed. _REMOTE_ may also be a `file://` URI of a local OSTree repository.

Configured remote names come from **flatpak remotes**. Locale and debug extensions are hidden unless **--all** is set.

# SEE ALSO

[flatpak](/man/flatpak)(1), [flatpak-remotes](/man/flatpak-remotes)(1), [flatpak-remote-info](/man/flatpak-remote-info)(1), [flatpak-search](/man/flatpak-search)(1)

# RESOURCES

```[Source code](https://github.com/flatpak/flatpak)```

```[Documentation](https://docs.flatpak.org/en/latest/flatpak-command-reference.html#flatpak-remote-ls)```

<!-- verified: 2026-11-28 -->
