# TAGLINE

Manage the automatic log files of the Pulumi CLI

# TLDR

**List** the log files

```pulumi logs list```

List them as **JSON**

```pulumi logs list --output json```

Show the **latest** log

```pulumi logs decrypt --latest```

Show a **specific** log

```pulumi logs decrypt [path/to/logfile]```

Prepare the latest log for Pulumi **support**

```pulumi logs share --latest```

**Remove** logs older than a day

```pulumi logs remove --before [24h]```

Remove **all** logs

```pulumi logs remove --all```

# SYNOPSIS

**pulumi logs** _subcommand_ [_options_]

# PARAMETERS

**-s**, **--stack** _name_
> Stack to operate on. Defaults to the current stack.

**--latest**
> With **decrypt** and **share**, use the most recent log file without asking.

**--before** _date_
> With **remove**, delete logs created before a date or duration.

**--all**
> With **remove**, delete every log file.

**-y**, **--yes**
> With **remove**, skip the confirmation.

**--include-secrets**
> With **share**, include secret values, which are redacted by default.

# SUBCOMMANDS

**list**
> List the log files with their stack, time, size and path.

**decrypt** [_file_]
> Decrypt and display a log file.

**share** [_file_]
> Create a copy that only Pulumi support can read.

**remove**
> Remove log files.

# DESCRIPTION

**pulumi logs** manages the log files that the Pulumi CLI writes automatically during its operations. The files are encrypted, so they have to be read with **decrypt**. When no file is named, the subcommands show a list to choose from.

# CAVEATS

The meaning of this command has **changed**. In older versions of the CLI, **pulumi logs** displayed the aggregated logs of the cloud resources in a stack, with options such as **--follow**, **--since** and **--resource**. Run **pulumi logs --help** to see which behavior the installed version has.

# INSTALL

```pacman: sudo pacman -S pulumi```

```apk: sudo apk add pulumi```

```brew: brew install pulumi```

```nix: nix profile install nixpkgs#pulumi```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[pulumi](/man/pulumi)(1), [pulumi-stack](/man/pulumi-stack)(1), [pulumi-up](/man/pulumi-up)(1), [pulumi-about](/man/pulumi-about)(1)

# RESOURCES

```[Source code](https://github.com/pulumi/pulumi)```

```[Documentation](https://www.pulumi.com/docs/iac/cli/commands/pulumi_logs/)```

<!-- verified: 2026-12-22 -->
