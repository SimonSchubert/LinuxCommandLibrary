# TAGLINE

Restart one or more Docker containers (alias)

# TLDR

**Restart** a container (alias of `docker container restart`)

```docker restart mycontainer```

**Restart** several containers

```docker restart container1 container2```

Wait longer before **SIGKILL**

```docker restart --timeout 30 mycontainer```

Send a **specific stop signal**

```docker restart --signal SIGINT mycontainer```

# SYNOPSIS

**docker** **restart** [_options_] _container_ [_container_...]

# DESCRIPTION

**docker restart** is an alias for **docker container restart**. It stops each named container and starts it again. The stop step sends `SIGTERM` by default (or **--signal**, or the container's configured stop signal) and waits for the timeout before sending `SIGKILL`.

The default timeout is 10 seconds on Linux unless the container was created with a different stop timeout.

# PARAMETERS

**-t**, **--timeout** _seconds_
> Seconds to wait after the stop signal before `SIGKILL`. `-1` waits until the container exits.

**-s**, **--signal** _signal_
> Signal to send when stopping the container, such as `SIGTERM` or `SIGINT`.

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

[docker-container-restart](/man/docker-container-restart)(1), [docker-stop](/man/docker-stop)(1), [docker-start](/man/docker-start)(1), [docker-ps](/man/docker-ps)(1)

# RESOURCES

```[Documentation](https://docs.docker.com/reference/cli/docker/container/restart/)```

<!-- verified: 2026-11-28 -->
