# TAGLINE

Add a package or project reference to a .NET project

# TLDR

**Show help** for the dispatcher

```dotnet add --help```

Add a **NuGet package** on current SDKs

```dotnet package add [Package.Name]```

Add a **project reference** on current SDKs

```dotnet reference add [path/to/other.csproj]```

Add a package with the **verb-first** form

```dotnet add package [Package.Name]```

Add a project reference with the **verb-first** form

```dotnet add [path/to/app.csproj] reference [path/to/lib.csproj]```

# SYNOPSIS

**dotnet add** [_project_] _package|reference_ [_arguments_]

# DESCRIPTION

**dotnet add** is the verb-first entry point for adding a NuGet package or a project-to-project reference. .NET 10 also accepts the noun-first forms **dotnet package add** and **dotnet reference add**. SDKs before .NET 10 use the verb-first form.

**package** edits a `PackageReference` (and, under Central Package Management, the version in `Directory.Packages.props`). **reference** adds a `ProjectReference`. Both forms run a compatibility check and an implicit restore unless **--no-restore** is passed to the underlying command.

# SUBCOMMANDS

**package**
> Add or update a NuGet package reference. See **dotnet-package-add** and **dotnet-add-package**.

**reference**
> Add a project-to-project reference. See **dotnet-reference-add** and **dotnet-add-reference**.

# CAVEATS

The noun-first forms require the .NET 10 SDK or later. On older SDKs, use **dotnet add package** and **dotnet add reference**.

# INSTALL

```dnf: sudo dnf install dotnet-host```

```pacman: sudo pacman -S dotnet-host```

```apk: sudo apk add dotnet-host```

```brew: brew install dotnet```

<!-- packages: 2026-11-28 -->

# SEE ALSO

[dotnet](/man/dotnet)(1), [dotnet-package-add](/man/dotnet-package-add)(1), [dotnet-reference-add](/man/dotnet-reference-add)(1), [dotnet-add-package](/man/dotnet-add-package)(1), [dotnet-add-reference](/man/dotnet-add-reference)(1), [dotnet-restore](/man/dotnet-restore)(1)

# RESOURCES

```[Source code](https://github.com/dotnet/sdk)```

```[Homepage](https://dotnet.microsoft.com)```

```[Documentation](https://learn.microsoft.com/dotnet/core/tools/dotnet)```

<!-- verified: 2026-11-28 -->
