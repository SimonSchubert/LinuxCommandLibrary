# TAGLINE

Create GitLab snippets

# TLDR

Create a **project** snippet from a file

```glab snippet create [path/to/file] --title "[title]"```

Create a **personal** snippet

```glab snippet create --personal [path/to/file] --title "[title]"```

Add a **description**

```glab snippet create [path/to/file] --title "[title]" --description "[description]"```

Set the **visibility**

```glab snippet create [path/to/file] --title "[title]" --visibility [public|internal|private]```

Read the content from **standard input**

```echo "[code]" | glab snippet create --title "[title]" --filename "[main.go]"```

Create it in **another repository**

```glab snippet create --repo [owner/repo] [path/to/file] --title "[title]"```

# SYNOPSIS

**glab snippet create -t** _title_ [_options_] [_file_ ...]

# PARAMETERS

**-t**, **--title** _title_
> Title of the snippet. Required.

**-d**, **--description** _text_
> Description of the snippet. Use **-** to open an editor.

**-f**, **--filename** _name_
> File name of the snippet in GitLab.

**-p**, **--personal**
> Create a personal snippet instead of a project snippet.

**-v**, **--visibility** _level_
> **public**, **internal** or **private** (default).

**-R**, **--repo** _owner/repo_
> Select another repository.

# DESCRIPTION

**glab snippet** creates snippets, GitLab's way of sharing pieces of code or text. The content comes from one or more files or from standard input, in which case **--filename** is required. The subcommand **new** is an alias of **create**.

# CAVEATS

Requires authentication with **glab auth login**. Without **--personal** the command has to run inside a GitLab repository or be given **--repo**. Existing snippets are managed on the website or through **glab api**.

# INSTALL

```apt: sudo apt install glab```

```dnf: sudo dnf install glab```

```pacman: sudo pacman -S glab```

```apk: sudo apk add glab```

```zypper: sudo zypper install glab```

```brew: brew install glab```

```nix: nix profile install nixpkgs#glab```

<!-- packages: 2026-11-26 -->

# SEE ALSO

[glab](/man/glab)(1), [glab-repo](/man/glab-repo)(1), [gh-gist](/man/gh-gist)(1)

# RESOURCES

```[Source code](https://gitlab.com/gitlab-org/cli)```

```[Documentation](https://docs.gitlab.com/cli/snippet/)```

<!-- verified: 2026-12-22 -->
