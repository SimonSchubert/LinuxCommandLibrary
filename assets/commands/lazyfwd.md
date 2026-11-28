# TAGLINE

Forward SSH ports from a terminal UI

# TLDR

Open the **terminal UI**

```lazyfwd```

Hold forwards **without the UI**

```lazyfwd serve```

**Add** forwards and start them

```lazyfwd forward add [host] 4966-4968 --start```

**List** forwards as JSON

```lazyfwd forward list --json```

**List** listening ports on a host

```lazyfwd port list [host]```

# SYNOPSIS

**lazyfwd** [_options_] [_command_]

# SUBCOMMANDS

**serve**
> Own the SSH connections without the terminal UI. Forwards stop when this process exits. Other commands talk to the running UI or to **serve**.

**host list**
> List hosts, including which ones are pinned and where they came from.

**host add** _host_
> Add a host by hand and pin it.

**host remove** _host_
> Remove a host that was added by hand.

**host pin** _host_
> List this host first.

**host unpin** _host_
> List this host with the others, by name.

**host login** _host_
> Complete password or host-key login in this terminal for the running owner.

**forward list** [_host_]
> List saved forwards and whether they are running.

**forward add** _host_ _target_...
> Add local or remote forwards. **--direction local** listens on this machine (`ssh -L`). **--direction remote** listens on the host (`ssh -R`). **--listen** sets the listening port or socket. **--start** brings the new forwards up. **--no-wait** returns while they are still starting.

**forward edit** _id_
> Change a forward's target or listening end. **--target** and **--listen** select which side changes. **--listen auto** lets lazyfwd pick a port.

**forward delete** _id_...
> Stop and delete forwards.

**forward start** _id_...
> Start forwards. Needs a running UI or **serve**.

**forward stop** _id_...
> Stop forwards.

**forward toggle** _id_...
> Start or stop forwards.

**forward open** _id_
> Open a forward's local end in the browser.

**port list** _host_
> List TCP ports listening on a host, with process names when SSH can see them.

# PARAMETERS

**--json**
> Print JSON instead of text. This flag is accepted on every command.

**-v**, **--version**
> Print the version and exit.

# DESCRIPTION

**lazyfwd** manages SSH local and remote port forwards. With no command it opens a keyboard-driven UI: hosts from your SSH config, saved forwards, listening ports, and live tunnels. It runs the system `ssh`, so `~/.ssh/config`, an agent, and ProxyJump apply.

Hosts, pins, and forwards are stored in `workspace.json` under the XDG config directory (on Linux, `~/.config/lazyfwd`). Forwards stop when the UI or **serve** exits and come back stopped the next time.

In the UI, `j` and `k` move, Enter opens a host, Tab or `h` and `l` change panels, Space toggles a forward, and `?` lists keys.

# CAVEATS

Commands that start tunnels need a running UI or **lazyfwd serve**. On Windows, the built-in SSH client opens one connection per forward, and lazyfwd refuses hosts that prompt on every connect, hosts with forward lines already in SSH config, and Unix sockets as the local end.

# CONFIGURATION

**workspace.json**
> Saved hosts, pins, and forwards. Linux path: `~/.config/lazyfwd/workspace.json`.

```LAZYFWD_INSTALL_DIR```
> Directory used by the release install script. The default is `~/.local/bin`.

**LAZYFWD_VERSION**
> Release tag the install script downloads.

# SEE ALSO

[ssh](/man/ssh)(1), [lazygit](/man/lazygit)(1)

# RESOURCES

```[Source code](https://github.com/glattziehen/lazyfwd)```

<!-- verified: 2026-11-28 -->
