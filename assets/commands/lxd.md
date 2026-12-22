# TAGLINE

System container and virtual machine daemon

# TLDR

**Initialize** LXD interactively

```sudo lxd init```

Initialize with **default** settings

```sudo lxd init --minimal```

Initialize from a **preseed** file

```sudo lxd init --preseed < [path/to/preseed.yaml]```

Start the daemon for members of a **group**

```sudo lxd --group [lxd]```

**Wait** until the daemon is ready

```sudo lxd waitready```

**Shut down** the daemon and all instances

```sudo lxd shutdown```

# SYNOPSIS

**lxd** [_command_] [_options_]

# PARAMETERS

**--group** _name_
> Group of users that is allowed to talk to LXD.

**--logfile** _file_
> Path to the log file.

**--syslog**
> Log to syslog.

**--trace** _targets_
> Log tracing targets.

**-d**, **--debug**
> Show all debug messages.

**-v**, **--verbose**
> Show all information messages.

**--version**
> Print the version number.

# SUBCOMMANDS

**init**
> Configure the daemon: storage, networking, clustering and remote access.

**waitready**
> Wait for the daemon to be ready to process requests.

**shutdown**
> Tell the daemon to shut down all instances and exit.

**cluster**
> Low-level cluster administration.

**recover**
> Recover missing instances and volumes from existing storage pools.

# DESCRIPTION

**lxd** is the daemon that manages system containers and virtual machines and exposes them through a REST API. It is typically started by the init system and used through the **lxc** client. A few subcommands act directly on the local daemon for tasks that are not available through the API.

Running **lxd init** once after installation sets up a storage pool, a network bridge and the default profile.

# CONFIGURATION

The answers of an existing setup can be printed with **lxd init --dump** and fed to another machine with **--preseed**. Server settings are changed at runtime with **lxc config set**.

# CAVEATS

Members of the **lxd** group effectively have **root** access to the host, so add only trusted users. The upstream distribution format is the snap package, and versions in distribution repositories can be considerably older.

# HISTORY

LXD was started by **Canonical** and announced in **2014** as a management layer on top of LXC. In **2023** Canonical took the project out of the Linux Containers umbrella, and the community fork **Incus** was created. LXD was relicensed to **AGPL-3.0** in December 2023.

# INSTALL

```apt: sudo apt install lxd```

```pacman: sudo pacman -S lxd```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[lxc](/man/lxc)(1), [lxc-init](/man/lxc-init)(1), [lxc-network](/man/lxc-network)(1), [lxc-profile](/man/lxc-profile)(1), [incus](/man/incus)(1)

# RESOURCES

```[Source code](https://github.com/canonical/lxd)```

```[Homepage](https://canonical.com/lxd)```

```[Documentation](https://documentation.ubuntu.com/lxd/latest/)```

<!-- verified: 2026-12-22 -->
