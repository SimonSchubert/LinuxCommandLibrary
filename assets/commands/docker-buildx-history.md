# TAGLINE

Inspect and manage past builds

# TLDR

**List** build records

```docker buildx history ls```

List only **failed** builds

```docker buildx history ls --filter status=error```

Show details of the **latest** build

```docker buildx history inspect```

Show the **logs** of a build

```docker buildx history logs [build_id]```

Show the logs of the build **before the latest**

```docker buildx history logs ^1```

**Export** a build record

```docker buildx history export [build_id] --output [file.dockerbuild]```

**Remove** build records

```docker buildx history rm [build_id]```

Remove **all** build records

```docker buildx history rm --all```

# SYNOPSIS

**docker buildx history** _subcommand_ [_options_]

# PARAMETERS

**--builder** _name_
> Builder instance to use.

**-D**, **--debug**
> Enable debug logging.

# SUBCOMMANDS

**ls**
> List build records.

**inspect** [_build_]
> Show details of a build record.

**logs** [_build_]
> Print the logs of a build record.

**trace** [_build_]
> Show the OpenTelemetry trace of a build record.

**open** [_build_]
> Open a build record in Docker Desktop.

**export** [_build_]
> Export build records into a Docker Desktop bundle.

**import**
> Import build records into Docker Desktop.

**rm** _build_ ...
> Remove build records.

# DESCRIPTION

**docker buildx history** works with the records that BuildKit keeps of completed and running builds. A record contains the build configuration, timings, cache usage, logs and attestations, so a failure can be examined without repeating the build.

Most subcommands accept a build ID from **ls** or a relative reference: **^1** is the build before the latest one, **^2** the one before that. Without a reference the latest build is used.

# CAVEATS

Records belong to a builder, so use **--builder** to see those of another one. They are subject to garbage collection and disappear when the builder is removed. **open** and **import** require Docker Desktop.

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

[docker-buildx-build](/man/docker-buildx-build)(1), [docker-buildx-ls](/man/docker-buildx-ls)(1), [docker-buildx-du](/man/docker-buildx-du)(1), [docker-buildx-prune](/man/docker-buildx-prune)(1)

# RESOURCES

```[Source code](https://github.com/docker/buildx)```

```[Documentation](https://docs.docker.com/reference/cli/docker/buildx/history/)```

<!-- verified: 2026-12-22 -->
