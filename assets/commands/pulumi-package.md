# TAGLINE

Work with Pulumi packages

# TLDR

**Add** a package to the project

```pulumi package add [provider]```

Add a package from a local **schema**

```pulumi package add [path/to/schema.json]```

Add a **Terraform provider**

```pulumi package add terraform-provider [hashicorp/random]```

**Generate** an SDK for one language

```pulumi package gen-sdk [path/to/schema.json] --language [python] --out [path/to/directory]```

Print the **schema** of a package

```pulumi package get-schema [provider]```

Show **information** about a package

```pulumi package info [provider]```

**Publish** a package to the private registry

```pulumi package publish [path/to/provider]```

# SYNOPSIS

**pulumi package** _subcommand_ [_options_]

# PARAMETERS

**--language** _language_
> SDK language: **nodejs**, **python**, **go**, **dotnet**, **java**, or for **gen-sdk** also **all**.

**-o**, **--out** _directory_
> With **gen-sdk**, directory for the SDK. Defaults to ./sdk.

**--local**
> With **gen-sdk**, generate an SDK for local use.

**--version** _version_
> With **gen-sdk**, provider version to use.

**--server** _url_
> Address to download the plugin from.

# SUBCOMMANDS

**add** _provider_
> Generate a local SDK and record the package in Pulumi.yaml.

**gen-sdk** _source_
> Generate SDKs from a package or schema.

**get-schema** _source_
> Print the schema.json of a package.

**get-mapping** _key_ _source_
> Print the mapping information for a conversion key.

**info** _source_
> Show information about a package.

**publish** _source_
> Publish a package to the private registry.

**remove**
> Delete a package version from the registry.

# DESCRIPTION

**pulumi package** installs and configures Pulumi packages along with their plugins and SDKs. A source can be a plugin name with an optional version, a path to a provider binary, a schema file in JSON or YAML, or a Git repository.

**add** is what most projects need. It generates an SDK in the language of the project, records the package in **Pulumi.yaml** and prints how to import it.

# CAVEATS

Parameters that start with a dash have to be separated from the provider name with **--**. Adding a package from a path or repository executes its code. Generated SDKs should be committed or generated again on each machine.

# INSTALL

```pacman: sudo pacman -S pulumi```

```apk: sudo apk add pulumi```

```brew: brew install pulumi```

```nix: nix profile install nixpkgs#pulumi```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[pulumi](/man/pulumi)(1), [pulumi-plugin](/man/pulumi-plugin)(1), [pulumi-install](/man/pulumi-install)(1), [pulumi-schema](/man/pulumi-schema)(1)

# RESOURCES

```[Source code](https://github.com/pulumi/pulumi)```

```[Documentation](https://www.pulumi.com/docs/iac/cli/commands/pulumi_package/)```

<!-- verified: 2026-12-22 -->
