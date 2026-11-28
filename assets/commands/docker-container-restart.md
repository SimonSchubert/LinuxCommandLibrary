# TAGLINE

Restart one or more Docker containers

# TLDR

**Restart** a container

```docker container restart mycontainer```

**Restart** several containers

```docker container restart container1 container2```

Wait longer before **SIGKILL**

```docker container restart --timeout 30 mycontainer```

Send a **specific stop signal**

```docker container restart --signal SIGINT mycontainer```

# SYNOPSIS

**docker** **container** **restart** [_options_] _container_ [_container_...]

# DESCRIPTION

**docker container restart** stops each named container and then starts it again. The stop step sends `SIGTERM` (or the signal from **--signal**, or the container's configured stop signal) and waits for the timeout. If the process is still running when the timeout ends, `SIGKILL` is sent. The start step is the same as **docker container start**.

The alias **docker restart** is equivalent. The default timeout is 10 seconds on Linux unless the container was created with a different stop timeout.

# PARAMETERS

**-t**, **--timeout** _seconds_
> Seconds to wait after the stop signal before `SIGKILL`. `-1` waits until the container exits.

**-s**, **--signal** _signal_
> Signal to send when stopping the container, such as `SIGTERM` or `SIGINT`.

# CAVEATS

A container that ignores the stop signal stays up until the timeout, then is killed. Restarting a container that is already stopped only starts it. Anonymous volumes and the container's writable layer are kept.

# INSTALL

```apt: sudo apt install docker-cli```

```dnf: sudo dnf install docker-cli```

```pacman: sudo pacman -S docker```

```apk: sudo apk add docker-cli```

```zypper: sudo zypper install docker```

```brew: brew install docker```

```nix: nix profile install nixpkgs#docker```

<!-- packages: 2026-11-28 -->

# SEE ALSO

[docker-restart](/man/docker-restart)(1), [docker-container-stop](/man/docker-container-stop)(1), [docker-container-start](/man/docker-container-start)(1), [docker-ps](/man/docker-ps)(1)

# RESOURCES

```[Documentation](https://docs.docker.com/reference/cli/docker/container/restart/)```

<!-- verified: 2026-11-28 -->
