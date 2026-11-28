# TAGLINE

Run a command inside the Waydroid container

# TLDR

Open an **interactive** shell

```sudo waydroid shell```

Run one **command**

```sudo waydroid shell -- [command]```

Run as a **user ID**

```sudo waydroid shell --uid [uid]```

Run as a **user and group**

```sudo waydroid shell --uid [uid] --gid [gid]```

# SYNOPSIS

**waydroid shell** [_options_] [_command_...]

# PARAMETERS

**-u**, **--uid** _uid_
> User ID to run as. When **--gid** is omitted, the group ID is set to the same value.

**-g**, **--gid** _gid_
> Group ID to run as.

**-s**, **--context** _context_
> SELinux or AppArmor context to transition into. Ignored when **--nolsm** is set.

**-L**, **--nolsm**
> Skip the mandatory-access-control transition and the container seccomp filter.

**-C**, **--allcaps**
> Do not drop capabilities.

**-G**, **--nocgroup**
> Do not move the process into the container cgroup.

_command_
> Program and arguments to run. With no command, an interactive shell starts.

# DESCRIPTION

**waydroid shell** runs a program inside the Waydroid Android container. It is a subcommand of **waydroid**, not a separate program. The container must already be running. With no command, the shell is interactive. Arguments after the options are the program to execute, which is how `waydroid shell -- getprop` runs one Android command and returns.

# CAVEATS

**--nolsm**, **--allcaps**, and **--nocgroup** weaken the container boundary and can leak privileges to Android. Root on the host is required for the LXC attach that implements this command.

# INSTALL

```dnf: sudo dnf install waydroid```

```pacman: sudo pacman -S waydroid```

```apk: sudo apk add waydroid```

```nix: nix profile install nixpkgs#waydroid```

<!-- packages: 2026-11-28 -->

# SEE ALSO

[waydroid](/man/waydroid)(1), [lxc](/man/lxc)(1), [adb](/man/adb)(1)

# RESOURCES

```[Source code](https://github.com/waydroid/waydroid)```

```[Documentation](https://docs.waydro.id/usage/waydroid-command-line-options)```

<!-- verified: 2026-11-28 -->
