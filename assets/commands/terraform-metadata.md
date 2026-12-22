# TAGLINE

Print metadata about Terraform functions

# TLDR

Print the signatures of **all functions** as JSON

```terraform metadata functions -json```

List the function **names**

```terraform metadata functions -json | jq '.function_signatures | keys'```

Show the signature of **one function**

```terraform metadata functions -json | jq '.function_signatures.[cidrsubnet]'```

# SYNOPSIS

**terraform metadata functions -json**

# PARAMETERS

**-json**
> Print the signatures in JSON format. Currently required.

# SUBCOMMANDS

**functions**
> Print signatures for the functions available in this Terraform version.

# DESCRIPTION

**terraform metadata** outputs information about Terraform itself in a machine-readable form. Its **functions** subcommand describes each built-in function with its description, return type and parameters. This is mainly of use to editors, linters and documentation generators, but also answers quickly which functions the installed version offers.

# CAVEATS

Requires Terraform **1.4** or later. Functions contributed by providers are not included, since the command does not read a configuration. The output has a **format_version** that consumers should check.

# INSTALL

```pacman: sudo pacman -S terraform```

```nix: nix profile install nixpkgs#terraform```

<!-- packages: 2026-09-27 -->

# SEE ALSO

[terraform](/man/terraform)(1), [terraform-console](/man/terraform-console)(1), [terraform-providers](/man/terraform-providers)(1), [terraform-version](/man/terraform-version)(1), [jq](/man/jq)(1)

# RESOURCES

```[Source code](https://github.com/hashicorp/terraform)```

```[Documentation](https://developer.hashicorp.com/terraform/internals/functions-meta)```

<!-- verified: 2026-12-22 -->
