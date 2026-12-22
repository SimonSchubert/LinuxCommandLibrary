# TAGLINE

Show the LXD client and server versions

# TLDR

Show the **client and local server** versions

```lxc version```

Show the version of a **remote** server

```lxc version [remote]:```

Show only the **client** version

```lxc --version```

# SYNOPSIS

**lxc version** [_remote_:] [_options_]

# PARAMETERS

**--force-local**
> Force using the local Unix socket.

**--project** _name_
> Use the given project.

**-v**, **--verbose**
> Show all information messages.

# DESCRIPTION

**lxc version** prints the version of the LXD client and of the server it talks to. With a remote name followed by a colon, that server is queried instead of the local one. Comparing the two helps when a client reports missing API extensions.

# CAVEATS

If the server cannot be reached, its version is shown as unreachable. The colon after the remote name is required. For the version of the separate LXC tools, run **lxc-start --version**.

# INSTALL

```apt: sudo apt install lxd-client```

```pacman: sudo pacman -S lxd```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[lxc](/man/lxc)(1), [lxd](/man/lxd)(1), [lxc-info](/man/lxc-info)(1), [incus](/man/incus)(1)

# RESOURCES

```[Source code](https://github.com/canonical/lxd)```

```[Homepage](https://canonical.com/lxd)```

```[Documentation](https://documentation.ubuntu.com/lxd/latest/reference/manpages/lxc/version/)```

<!-- verified: 2026-12-22 -->
