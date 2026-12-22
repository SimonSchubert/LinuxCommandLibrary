# TAGLINE

Delete LXD instances and snapshots

# TLDR

Delete a **stopped** instance

```lxc delete [instance]```

Delete **several** instances

```lxc delete [instance1] [instance2]```

**Force** deletion of a running instance

```lxc delete --force [instance]```

Ask for **confirmation** first

```lxc delete --interactive [instance]```

Delete a **snapshot**

```lxc delete [instance]/[snapshot]```

# SYNOPSIS

**lxc delete** [_remote_:]_instance_[/_snapshot_] ... [_options_]

# PARAMETERS

**-f**, **--force**
> Force the removal of running instances.

**-i**, **--interactive**
> Require user confirmation.

**--disk-volumes** _mode_
> Volumes to include when deleting a snapshot: **root** (default) or **all-exclusive**.

**--project** _name_
> Use the given project.

# DESCRIPTION

**lxc delete** removes LXD containers, virtual machines and their snapshots. It is a subcommand of **lxc**, the LXD client. An instance is deleted together with its root disk and all of its snapshots.

# CAVEATS

Deletion is permanent and not confirmed unless **--interactive** is given. Instances with **security.protection.delete** set to true cannot be deleted. This is not the **lxc-destroy** command of the separate LXC tools. The Incus equivalent is **incus delete**.

# INSTALL

```apt: sudo apt install lxd-client```

```pacman: sudo pacman -S lxd```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[lxc](/man/lxc)(1), [lxc-init](/man/lxc-init)(1), [lxc-exec](/man/lxc-exec)(1), [lxc-stop](/man/lxc-stop)(1), [lxc-destroy](/man/lxc-destroy)(1), [incus](/man/incus)(1)

# RESOURCES

```[Source code](https://github.com/canonical/lxd)```

```[Homepage](https://canonical.com/lxd)```

```[Documentation](https://documentation.ubuntu.com/lxd/latest/reference/manpages/lxc/delete/)```

<!-- verified: 2026-12-22 -->
