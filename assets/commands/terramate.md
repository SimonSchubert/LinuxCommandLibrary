# TAGLINE

Orchestrate Terraform, OpenTofu and Terragrunt stacks

# TLDR

**Create** a stack

```terramate create [path/to/stack]```

Turn existing **Terraform** directories into stacks

```terramate create --all-terraform```

**List** all stacks

```terramate list```

List stacks with **changes**

```terramate list --changed```

**Generate** code in all stacks

```terramate generate```

**Run** a command in all stacks

```terramate run -- [terraform plan]```

Run in changed stacks in **parallel**

```terramate run --changed --parallel [5] -- [terraform apply]```

Run a **script** defined in the configuration

```terramate script run [terraform deploy]```

**Format** the configuration files

```terramate fmt```

# SYNOPSIS

**terramate** [_options_] _command_ [_args_]

# PARAMETERS

**-C**, **--chdir** _directory_
> Set the working directory.

**-c**, **--changed**
> Select only stacks with changes.

**-B**, **--git-change-base** _ref_
> Git reference to compare with for change detection.

**--tags** _tags_
> Select stacks by tag.

**--no-tags** _tags_
> Exclude stacks by tag.

**-j**, **--parallel** _n_
> With **run**, number of stacks to process at the same time.

**--reverse**
> With **run**, reverse the order, for example to destroy.

**--dry-run**
> With **run**, show the plan without executing the command.

**--continue-on-error**
> With **run**, continue with other stacks after a failure.

**-X**, **--disable-safeguards** _types_
> Disable safety checks.

**--log-level** _level_
> Log level, from **trace** to **fatal** or **disabled**.

**--quiet**
> Disable output.

# DESCRIPTION

**terramate** manages infrastructure code that is split into many **stacks**, directories with a state of their own. It runs commands in the right order across stacks, limits them to stacks that changed in Git, and generates repeated code such as backend and provider blocks. It works with existing Terraform, OpenTofu and Terragrunt projects.

# CONFIGURATION

Projects are configured in **.tm** and **.tm.hcl** files, and a stack is marked by a **stack** block, usually in **stack.tm.hcl**. Defaults for the user are read from **~/.terramaterc**, or from the file named by **TM_CLI_CONFIG_FILE**.

# CAVEATS

Safeguards refuse to run when there are uncommitted or untracked files or when generated code is outdated. Change detection requires a Git repository with enough history, so shallow clones in CI have to be deepened. Options with **--sync** and **--status** need a Terramate Cloud account.

# INSTALL

```aur: yay -S terramate```

```brew: brew install terramate```

```nix: nix profile install nixpkgs#terramate```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[terraform](/man/terraform)(1), [tofu](/man/tofu)(1), [terragrunt](/man/terragrunt)(1), [terraform-plan](/man/terraform-plan)(1)

# RESOURCES

```[Source code](https://github.com/terramate-io/terramate)```

```[Homepage](https://terramate.io)```

```[Documentation](https://terramate.io/docs/cli/reference/cmdline/)```

<!-- verified: 2026-12-22 -->
