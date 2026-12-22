# TAGLINE

Inspect and modify the Terraform state

# TLDR

**List** all resources in the state

```terraform state list```

**Show** the attributes of a resource

```terraform state show '[aws_instance.web]'```

**Rename** a resource

```terraform state mv [aws_instance.old] [aws_instance.new]```

**Forget** a resource without destroying it

```terraform state rm [aws_instance.web]```

Preview a removal with a **dry run**

```terraform state rm -dry-run [aws_instance.web]```

**Download** the remote state as a backup

```terraform state pull > [backup.tfstate]```

**Upload** a local state file

```terraform state push [path/to/terraform.tfstate]```

Replace a **provider** in the state

```terraform state replace-provider [hashicorp/aws] [registry.example.com/acme/aws]```

# SYNOPSIS

**terraform state** _subcommand_ [_options_] [_args_]

# PARAMETERS

**-dry-run**
> With **mv** and **rm**, print what would be changed without doing it.

**-backup=**_file_
> Path of the backup file for local state.

**-lock-timeout=**_duration_
> How long to retry acquiring the state lock.

**-id=**_id_
> With **list**, show only the resource with this ID.

# SUBCOMMANDS

**list** [_address_]
> List resources in the state.

**show** _address_
> Show a resource in the state.

**mv** _source_ _destination_
> Move an item to another address.

**rm** _address_ ...
> Remove items from the state.

**pull**
> Print the current state.

**push** _file_
> Overwrite the state with a local file.

**replace-provider** _from_ _to_
> Change the provider of resources.

**identities**
> List resource identities.

# DESCRIPTION

**terraform state** is used for advanced state management. The state maps the resources in the configuration to real infrastructure, and these subcommands change that mapping without editing the file by hand. They work with remote state the same way as with local state.

# CAVEATS

Subcommands that modify the state write **backup files**, which cannot be disabled. Backups and pulled states contain secrets in plain text. After **rm** the real object keeps running, and Terraform will plan to create a new one if the resource is still configured. For changes that should be reviewed and repeated by others, prefer **moved**, **removed** and **import** blocks in the configuration.

# INSTALL

```pacman: sudo pacman -S terraform```

```nix: nix profile install nixpkgs#terraform```

<!-- packages: 2026-09-27 -->

# SEE ALSO

[terraform](/man/terraform)(1), [terraform-show](/man/terraform-show)(1), [terraform-import](/man/terraform-import)(1), [terraform-force-unlock](/man/terraform-force-unlock)(1), [terraform-plan](/man/terraform-plan)(1)

# RESOURCES

```[Source code](https://github.com/hashicorp/terraform)```

```[Documentation](https://developer.hashicorp.com/terraform/cli/commands/state)```

<!-- verified: 2026-12-22 -->
