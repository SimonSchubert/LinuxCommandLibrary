# TAGLINE

Release a stuck Terraform state lock

# TLDR

**Unlock** the state

```terraform force-unlock [lock_id]```

Unlock **without confirmation**

```terraform force-unlock -force [lock_id]```

# SYNOPSIS

**terraform force-unlock** [_options_] _lock_id_

# PARAMETERS

**-force**
> Do not ask for confirmation.

# DESCRIPTION

**terraform force-unlock** manually removes the lock on the state of the current configuration. Terraform locks the state while it may be written, and a run that crashes or loses its connection can leave the lock behind. The lock ID is part of the error message that later runs print.

The command does not modify the infrastructure. How the lock behaves depends on the backend.

# CAVEATS

Only unlock when it is certain that **no other run** is active. Two simultaneous writers can corrupt the state. Local state files cannot be unlocked by another process. If a lock is only held briefly, **-lock-timeout** on the original command is the better solution.

# INSTALL

```pacman: sudo pacman -S terraform```

```nix: nix profile install nixpkgs#terraform```

<!-- packages: 2026-09-27 -->

# SEE ALSO

[terraform](/man/terraform)(1), [terraform-state](/man/terraform-state)(1), [terraform-plan](/man/terraform-plan)(1), [terraform-apply](/man/terraform-apply)(1)

# RESOURCES

```[Source code](https://github.com/hashicorp/terraform)```

```[Documentation](https://developer.hashicorp.com/terraform/cli/commands/force-unlock)```

<!-- verified: 2026-12-22 -->
