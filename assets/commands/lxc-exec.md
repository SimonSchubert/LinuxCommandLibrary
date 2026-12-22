# TAGLINE

Run commands inside LXD instances

# TLDR

Run a **command** in an instance

```lxc exec [instance] -- [command]```

Open an interactive **shell**

```lxc exec [instance] -- bash```

Use **shell syntax** such as pipes and variables

```lxc exec [instance] -- sh -c "[cd /tmp && pwd]"```

Set an **environment variable**

```lxc exec [instance] --env [NAME]=[value] -- [command]```

Run as a specific **user ID**

```lxc exec [instance] --user [1000] -- [command]```

Run in a specific **directory**

```lxc exec [instance] --cwd [/srv] -- [command]```

# SYNOPSIS

**lxc exec** [_remote_:]_instance_ [_options_] **--** _command_

# PARAMETERS

**--cwd** _dir_
> Directory to run the command in (default /root).

**--env** _name=value_
> Environment variable to set.

**--user** _uid_
> User ID to run the command as (default 0).

**--group** _gid_
> Group ID to run the command as (default 0).

**--mode** _mode_
> Terminal mode: **auto**, **interactive** or **non-interactive**.

**-t**, **--force-interactive**
> Force pseudo-terminal allocation.

**-T**, **--force-noninteractive**
> Disable pseudo-terminal allocation.

**-n**, **--disable-stdin**
> Read standard input from /dev/null.

**--project** _name_
> Use the given project.

# DESCRIPTION

**lxc exec** executes a command in a running LXD container or virtual machine. The command is executed directly without a shell, so variables, redirections and patterns are not interpreted unless a shell is started explicitly.

Interactive mode is selected when both standard input and standard output are terminals. For a login shell, the built-in alias **lxc shell** runs **su -l** in the instance.

# CAVEATS

Put **--** before the command so that its options are not parsed by **lxc**. Virtual machines need the LXD agent running inside the guest. Commands run as **root** by default. This is not part of the separate LXC tools, whose counterpart is **lxc-attach**.

# INSTALL

```apt: sudo apt install lxd-client```

```pacman: sudo pacman -S lxd```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[lxc](/man/lxc)(1), [lxc-console](/man/lxc-console)(1), [lxc-attach](/man/lxc-attach)(1), [lxc-init](/man/lxc-init)(1), [incus](/man/incus)(1)

# RESOURCES

```[Source code](https://github.com/canonical/lxd)```

```[Homepage](https://canonical.com/lxd)```

```[Documentation](https://documentation.ubuntu.com/lxd/latest/reference/manpages/lxc/exec/)```

<!-- verified: 2026-12-22 -->
