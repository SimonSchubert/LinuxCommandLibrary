# TAGLINE

Add or update a NuGet package reference

# TLDR

Add a package to the project in the **current directory**

```dotnet package add Microsoft.EntityFrameworkCore```

Add a **specific version**

```dotnet package add [Package.Name] --version 1.0.0```

Add a package to **one project**

```dotnet package add [Package.Name] --project [path/to/project.csproj]```

Allow a **prerelease**

```dotnet package add [Package.Name] --prerelease```

Use a **package source**

```dotnet package add [Package.Name] --source [https://api.nuget.org/v3/index.json]```

Skip the **restore**

```dotnet package add [Package.Name] --no-restore```

# SYNOPSIS

**dotnet package add** _package_ [_options_]

# PARAMETERS

**--project** _project_
> Project file to edit. When omitted, the command searches the current directory.

**-v**, **--version** _version_
> Package version to add.

**-f**, **--framework** _framework_
> Add the reference only for this target framework.

**--prerelease**
> Allow prerelease versions.

**-s**, **--source** _source_
> NuGet source URI used during restore.

**-n**, **--no-restore**
> Skip the restore preview and compatibility check.

**--package-directory** _directory_
> Directory to restore packages into.

**--interactive**
> Allow the command to wait for input, such as an authentication prompt.

**-h**, **--help**
> Show help and exit.

# DESCRIPTION

**dotnet package add** adds or updates a NuGet package reference in a project file. When the package is compatible and not yet referenced, a `PackageReference` element is added. When it is already referenced, the reference moves to the latest compatible version, or to **--version** when that option is set. **dotnet restore** then runs.

On a repository that uses Central Package Management, the version is written to `Directory.Packages.props` and the project file receives a `PackageReference` without a version.

The noun-first form is available in the .NET 10 SDK and later. Earlier SDKs use **dotnet add package**, documented as **dotnet-add-package**.

# CAVEATS

**--no-restore** writes the project file and skips the compatibility check, so an incompatible package can be recorded. A private feed may need **--interactive** or a configured credential before restore succeeds.

# INSTALL

```dnf: sudo dnf install dotnet-host```

```pacman: sudo pacman -S dotnet-host```

```apk: sudo apk add dotnet-host```

```brew: brew install dotnet```

<!-- packages: 2026-11-28 -->

# SEE ALSO

[dotnet](/man/dotnet)(1), [dotnet-add](/man/dotnet-add)(1), [dotnet-add-package](/man/dotnet-add-package)(1), [dotnet-restore](/man/dotnet-restore)(1), [dotnet-build](/man/dotnet-build)(1)

# RESOURCES

```[Source code](https://github.com/dotnet/sdk)```

```[Documentation](https://learn.microsoft.com/dotnet/core/tools/dotnet-package-add)```

<!-- verified: 2026-11-28 -->
