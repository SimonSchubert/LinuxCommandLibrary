# TAGLINE

Inspect and create images in a registry

# TLDR

Show the **details** and platforms of an image

```docker buildx imagetools inspect [image:tag]```

Show the **raw** manifest

```docker buildx imagetools inspect --raw [image:tag]```

**Combine** images into a multi-platform image

```docker buildx imagetools create --tag [image:tag] [image:amd64] [image:arm64]```

**Copy** or retag an image without pulling it

```docker buildx imagetools create --tag [registry.example.com/image:tag] [image:tag]```

**Append** to an existing multi-platform image

```docker buildx imagetools create --append --tag [image:tag] [image:riscv64]```

**Preview** the resulting manifest

```docker buildx imagetools create --dry-run --tag [image:tag] [image:amd64] [image:arm64]```

# SYNOPSIS

**docker buildx imagetools create|inspect** [_options_] [_image_ ...]

# PARAMETERS

**-t**, **--tag** _name_
> Reference for the new image.

**--append**
> Append to an existing manifest.

**--dry-run**
> Show the final image instead of pushing it.

**-p**, **--platform** _list_
> Keep only the given platforms.

**--annotation** _key=value_
> Add an annotation to the image.

**-f**, **--file** _file_
> Read a source descriptor from a file.

**--prefer-index**
> For a single source, prefer an index over an exact copy (default true).

**--raw**
> With **inspect**, show the original JSON manifest.

**--format** _template_
> With **inspect**, format the output using a Go template.

**--builder** _name_
> Builder instance to use.

# SUBCOMMANDS

**create**
> Create a new image based on source images.

**inspect**
> Show details of an image in the registry.

# DESCRIPTION

**docker buildx imagetools** works on manifests directly in a registry, without pulling layers to the local machine. **inspect** shows which platforms an image provides along with their digests. **create** builds a new manifest list from existing manifests, typically to join images that were built on separate machines for different architectures.

# CAVEATS

**create** pushes its result right away, so write access to the target repository is needed. Use **--dry-run** to check first. Locally built images have to be pushed before they can be used as a source.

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

[docker-buildx-build](/man/docker-buildx-build)(1), [docker-buildx-inspect](/man/docker-buildx-inspect)(1), [skopeo](/man/skopeo)(1), [crane](/man/crane)(1), [regctl](/man/regctl)(1)

# RESOURCES

```[Source code](https://github.com/docker/buildx)```

```[Documentation](https://docs.docker.com/reference/cli/docker/buildx/imagetools/)```

<!-- verified: 2026-12-22 -->
