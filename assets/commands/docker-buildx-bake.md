# TAGLINE

Build several images from a definition file

# TLDR

Build the **default** targets

```docker buildx bake```

Build specific **targets**

```docker buildx bake [target1] [target2]```

Use a specific **file**

```docker buildx bake --file [path/to/docker-bake.hcl]```

**Print** the resolved configuration without building

```docker buildx bake --print```

Build and **push** the images

```docker buildx bake --push```

Build and **load** the images into Docker

```docker buildx bake --load```

**Override** a target value

```docker buildx bake --set [target].platform=[linux/arm64]```

Set a **variable**

```docker buildx bake --var [TAG]=[1.0]```

**List** targets or variables

```docker buildx bake --list [targets|variables]```

# SYNOPSIS

**docker buildx bake** [_options_] [_target_ ...]

# PARAMETERS

**-f**, **--file** _file_
> Build definition file. Can be repeated.

**--print**
> Print the options without building.

**--set** _target.key=value_
> Override a target value. The target may be a pattern.

**--var** _name=value_
> Set a variable value.

**--push**
> Shorthand for pushing the results to a registry.

**--load**
> Shorthand for loading the results into the local image store.

**--no-cache**
> Do not use the cache.

**--pull**
> Always attempt to pull referenced images.

**--check**
> Run the build checks without building.

**--allow** _entitlement_
> Allow the build to access specified resources.

**--builder** _name_
> Builder instance to use.

**--progress** _type_
> Progress output: **auto**, **plain**, **tty**, **quiet**, **rawjson** or **none**.

**--metadata-file** _file_
> Write result metadata to a file.

# DESCRIPTION

**docker buildx bake** is a high-level build command. The options that would otherwise be passed to **docker buildx build** are described as **targets** in a file, and all requested targets are built in parallel. Targets can inherit from each other and be collected in groups.

Definitions are written in HCL, JSON or as a Compose file. Without target names, the group or target called **default** is built.

# CONFIGURATION

By default bake looks for Compose files, **docker-bake.json** and **docker-bake.hcl**, plus their **override** variants, in the current directory, and merges what it finds. HCL variables can also be set through environment variables of the same name.

# CAVEATS

Bake asks for permission when a definition reads or writes files outside the current directory, which has to be granted with **--allow** in non-interactive use. With the container driver, results stay in the build cache unless **--load** or **--push** is given.

# INSTALL

```apt: sudo apt install docker-cli```

```dnf: sudo dnf install docker-cli```

```pacman: sudo pacman -S docker```

```apk: sudo apk add docker-cli```

```zypper: sudo zypper install docker```

```brew: brew install docker```

```nix: nix profile install nixpkgs#docker```

<!-- packages: 2026-09-15 -->

# SEE ALSO

[docker-buildx-build](/man/docker-buildx-build)(1), [docker-buildx-create](/man/docker-buildx-create)(1), [docker-buildx-ls](/man/docker-buildx-ls)(1), [docker-compose](/man/docker-compose)(1)

# RESOURCES

```[Source code](https://github.com/docker/buildx)```

```[Documentation](https://docs.docker.com/reference/cli/docker/buildx/bake/)```

<!-- verified: 2026-12-22 -->
