# TAGLINE

List the modules of a Terraform configuration

# TLDR

**List** all declared modules

```terraform modules```

Print them as **JSON**

```terraform modules -json```

Set an input **variable**

```terraform modules -var '[name]=[value]'```

Read variables from a **file**

```terraform modules -var-file=[path/to/file.tfvars]```

# SYNOPSIS

**terraform modules** [_options_]

# PARAMETERS

**-json**
> Display the module declarations in JSON format.

**-var** _name=value_
> Set an input variable of the root module. Can be repeated.

**-var-file=**_file_
> Read input variables from a tfvars file. Can be repeated.

# DESCRIPTION

**terraform modules** shows all modules declared in the configuration of the working directory as a tree. Every entry has its key, its source and, for registry modules, the resolved version along with the version constraint. This helps with auditing which modules a configuration uses and with enforcing policies in CI.

# CAVEATS

Requires Terraform **1.10** or later. Run **terraform init** or **terraform get** first so that the modules are installed. Local modules have no version.

# INSTALL

```pacman: sudo pacman -S terraform```

```nix: nix profile install nixpkgs#terraform```

<!-- packages: 2026-09-27 -->

# SEE ALSO

[terraform](/man/terraform)(1), [terraform-get](/man/terraform-get)(1), [terraform-init](/man/terraform-init)(1), [terraform-providers](/man/terraform-providers)(1), [terraform-graph](/man/terraform-graph)(1)

# RESOURCES

```[Source code](https://github.com/hashicorp/terraform)```

```[Documentation](https://developer.hashicorp.com/terraform/cli/commands/modules)```

<!-- verified: 2026-12-22 -->
