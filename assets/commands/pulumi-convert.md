# TAGLINE

Convert programs to a Pulumi language

# TLDR

Convert a Pulumi **YAML** program

```pulumi convert --language [typescript] --out [path/to/directory]```

Convert a **Terraform** configuration

```pulumi convert --from terraform --language [python] --out [path/to/directory]```

Set the **name** of the new project

```pulumi convert --from [terraform] --language [go] --name [project] --out [path/to/directory]```

Generate the program **without installing** dependencies

```pulumi convert --language [language] --out [path/to/directory] --generate-only```

**Fail** on missing variables and similar errors

```pulumi convert --from [terraform] --language [language] --strict```

# SYNOPSIS

**pulumi convert** [_options_] [_arg_ ...]

# PARAMETERS

**--from** _language_
> Converter for the source program: **yaml** (default), **terraform**, **bicep**, **arm** or **kubernetes**.

**--language** _language_
> Target language: **typescript**, **python**, **csharp**, **go**, **java** or **yaml**.

**--out** _directory_
> Directory for the converted project. Defaults to the current directory.

**--name** _name_
> Name of the converted project. Defaults to the directory of the source project.

**--generate-only**
> Generate the program without installing dependencies.

**--mappings** _files_
> Mapping files to use in the conversion.

**--strict**
> Fail the conversion on errors such as missing variables.

**-C**, **--cwd** _directory_
> Run as if started in another directory.

# DESCRIPTION

**pulumi convert** translates an infrastructure program into another language that Pulumi supports. The source is read from the current directory and can be a Pulumi YAML program or a definition from another tool such as Terraform.

# CAVEATS

Only the **code** is converted. Existing resources stay unknown to Pulumi until their state is brought over with **pulumi import**. Constructs without an equivalent are left as notes in the output, so review the result and check it with **pulumi preview**.

# INSTALL

```pacman: sudo pacman -S pulumi```

```apk: sudo apk add pulumi```

```brew: brew install pulumi```

```nix: nix profile install nixpkgs#pulumi```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[pulumi](/man/pulumi)(1), [pulumi-import](/man/pulumi-import)(1), [pulumi-new](/man/pulumi-new)(1), [pulumi-preview](/man/pulumi-preview)(1), [terraform](/man/terraform)(1)

# RESOURCES

```[Source code](https://github.com/pulumi/pulumi)```

```[Documentation](https://www.pulumi.com/docs/iac/cli/commands/pulumi_convert/)```

<!-- verified: 2026-12-22 -->
