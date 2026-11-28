# TAGLINE

Create and manage Podman networks

# TLDR

**List** networks

```podman network ls```

**Create** a network

```podman network create [name]```

Create a network on a **subnet**

```podman network create --subnet 10.89.1.0/24 [name]```

**Inspect** a network

```podman network inspect [name]```

**Connect** a container

```podman network connect [name] [container]```

**Disconnect** a container

```podman network disconnect [name] [container]```

Remove **unused** networks

```podman network prune```

**Remove** networks

```podman network rm [name]```

# SYNOPSIS

**podman network** _subcommand_

# PARAMETERS

**ls**
> List networks. **list** is an alias.

**create** _name_
> Create a network. With no **--subnet**, Podman picks a free network from `10.89.0.0/24` upward. **--driver** selects `bridge`, `macvlan`, or `ipvlan`. **--gateway**, **--ip-range**, **--ipv6**, **--internal**, **--disable-dns**, and **--label** set the usual options.

**inspect** _name_...
> Print the configuration of one or more networks.

**connect** _network_ _container_
> Attach a container. **--alias** adds a DNS name.

**disconnect** _network_ _container_
> Detach a container.

**exists** _name_
> Exit successfully when the network exists.

**rm** _name_...
> Remove networks. **remove** is an alias.

**prune**
> Remove networks that no container is using.

**reload**
> Reload network configuration for containers.

**update** _name_
> Change an existing network, including adding or removing subnets.

# DESCRIPTION

**podman network** manages networks for Podman containers. Podman uses Netavark as the network backend. On a network with DNS enabled, aardvark-dns registers each container under its name and under its short ID.

The default rootful bridge network is named `podman` and uses `10.88.0.0/16`. Rootless containers use pasta by default, which copies addresses from the host and does not use that bridge. Both the default subnet and pasta options can be changed in `containers.conf`.

# CAVEATS

Removing a network that a container still uses fails until the container is disconnected or removed. Changing the default subnet applies when no containers are running. **prune** asks for confirmation unless **--force** is passed.

# INSTALL

```apt: sudo apt install podman```

```dnf: sudo dnf install podman```

```pacman: sudo pacman -S podman```

```apk: sudo apk add podman```

```zypper: sudo zypper install podman```

```brew: brew install podman```

```nix: nix profile install nixpkgs#podman```

<!-- packages: 2026-11-28 -->

# SEE ALSO

[podman](/man/podman)(1), [podman-run](/man/podman-run)(1), [podman-ps](/man/podman-ps)(1)

# RESOURCES

```[Source code](https://github.com/containers/podman)```

```[Documentation](https://docs.podman.io/en/latest/markdown/podman-network.1.html)```

<!-- verified: 2026-11-28 -->
