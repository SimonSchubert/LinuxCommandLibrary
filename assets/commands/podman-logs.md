# TAGLINE

Display the logs of containers

# TLDR

Show the **logs** of a container

```podman logs [container]```

**Follow** the log output

```podman logs --follow [container]```

Show the **last 10 lines**

```podman logs --tail 10 [container]```

Show **timestamps**

```podman logs --timestamps [container]```

Show logs of the last **10 minutes**

```podman logs --since 10m [container]```

Show logs of **several** containers with their names

```podman logs --names [container1] [container2]```

Show logs of the **latest** container

```podman logs --latest```

# SYNOPSIS

**podman logs** [_options_] _container_ ...

# PARAMETERS

**-f**, **--follow**
> Follow the log output.

**--tail=**_lines_
> Number of lines to show from the end of the logs.

**--since=**_timestamp_
> Show logs since a timestamp or relative duration such as **1h30m**.

**--until=**_timestamp_
> Show logs until a timestamp or relative duration.

**-t**, **--timestamps**
> Show timestamps.

**-n**, **--names**
> Print container names instead of IDs in the log.

**--color**
> Print the output of each container in a different color.

**-l**, **--latest**
> Use the most recently created container.

# DESCRIPTION

**podman logs** retrieves whatever logs are present for one or more containers at the time it runs. It shows what the main process of the container wrote to standard output and standard error, and also works for containers that have exited. **podman container logs** is the same command.

# CAVEATS

Nothing is shown for containers started with the **none** or **passthrough** log driver. When a container run with **--rm** exits, its log may be removed before it has been read completely. **--latest** is not available with the remote client, which includes macOS and Windows.

# INSTALL

```apt: sudo apt install podman```

```dnf: sudo dnf install podman```

```pacman: sudo pacman -S podman```

```apk: sudo apk add podman```

```zypper: sudo zypper install podman```

```brew: brew install podman```

```nix: nix profile install nixpkgs#podman```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[podman](/man/podman)(1), [podman-run](/man/podman-run)(1), [podman-ps](/man/podman-ps)(1), [podman-exec](/man/podman-exec)(1), [docker-logs](/man/docker-logs)(1), [journalctl](/man/journalctl)(1)

# RESOURCES

```[Source code](https://github.com/containers/podman)```

```[Documentation](https://docs.podman.io/en/latest/markdown/podman-logs.1.html)```

<!-- verified: 2026-12-22 -->
