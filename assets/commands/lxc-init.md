# TAGLINE

Create LXD instances without starting them

# TLDR

Create a **container**

```lxc init [ubuntu:24.04] [instance]```

Create a container from a **YAML** configuration

```lxc init [ubuntu:24.04] [instance] < [path/to/config.yaml]```

Create a **virtual machine**

```lxc init [ubuntu:24.04] [instance] --vm```

Set **CPU and memory** limits

```lxc init [ubuntu:24.04] [instance] --config limits.cpu=[4] --config limits.memory=[4GiB]```

Set the size of the **root disk**

```lxc init [ubuntu:24.04] [instance] --vm --device root,size=[32GiB]```

Apply specific **profiles**

```lxc init [ubuntu:24.04] [instance] --profile [default] --profile [profile]```

Create an **empty** virtual machine

```lxc init [instance] --empty --vm```

# SYNOPSIS

**lxc init** [_remote_:]_image_ [_remote_:][_name_] [_options_]

# PARAMETERS

**--vm**
> Create a virtual machine instead of a container.

**-c**, **--config** _key=value_
> Configuration to apply to the new instance.

**-d**, **--device** _device,key=value_
> Configuration to apply to a specific device.

**-p**, **--profile** _name_
> Profile to apply. Can be repeated.

**--no-profiles**
> Create the instance without any profiles.

**-e**, **--ephemeral**
> Create an instance that is deleted when it stops.

**--empty**
> Create an empty instance.

**-n**, **--network** _name_
> Network to connect to.

**-s**, **--storage** _pool_
> Storage pool to use.

**-t**, **--type** _type_
> Instance type.

**--target** _member_
> Cluster member to create the instance on.

# DESCRIPTION

**lxc init** creates an LXD container or virtual machine from an image and leaves it stopped. This allows devices and settings to be changed before the first boot. Use **lxc start** to start it, or **lxc launch** to create and start in one step.

If no name is given, LXD generates one. The image is downloaded and cached on first use.

# CAVEATS

Giving **--profile** replaces the default profile, so list **default** as well if its network and disk are needed. The command belongs to the LXD client and is unrelated to the **lxc-init** helper of the LXC project.

# INSTALL

```apt: sudo apt install lxd-client```

```pacman: sudo pacman -S lxd```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[lxc](/man/lxc)(1), [lxc-start](/man/lxc-start)(1), [lxc-exec](/man/lxc-exec)(1), [lxc-profile](/man/lxc-profile)(1), [lxc-delete](/man/lxc-delete)(1), [incus](/man/incus)(1)

# RESOURCES

```[Source code](https://github.com/canonical/lxd)```

```[Homepage](https://canonical.com/lxd)```

```[Documentation](https://documentation.ubuntu.com/lxd/latest/reference/manpages/lxc/init/)```

<!-- verified: 2026-12-22 -->
