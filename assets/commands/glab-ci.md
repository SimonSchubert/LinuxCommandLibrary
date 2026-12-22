# TAGLINE

Work with GitLab CI/CD pipelines and jobs

# TLDR

**Watch** the latest pipeline of the current branch

```glab ci status --live```

View and control jobs **interactively**

```glab ci view```

**List** pipelines with a given status

```glab ci list --status [failed]```

Validate the **configuration** file

```glab ci lint```

Print the fully **merged** configuration

```glab ci config compile```

**Run** a pipeline on a branch with a variable

```glab ci run --branch [branch] --variables [key]:[value]```

Follow the **log** of a job

```glab ci trace [job]```

**Retry** a job

```glab ci retry [job]```

# SYNOPSIS

**glab ci** _subcommand_ [_options_]

# PARAMETERS

**-R**, **--repo** _owner/repo_
> Select another repository. A full URL is also accepted.

**-h**, **--help**
> Show help.

# SUBCOMMANDS

**status**
> Show the status of a pipeline.

**view**
> View, run, trace, log and cancel jobs interactively.

**list**
> List pipelines.

**get**
> Show a pipeline and its jobs.

**run**
> Create a new pipeline.

**run-trig**
> Run a pipeline through a trigger token.

**trigger**
> Start a manual job.

**trace**
> Follow a job log in real time.

**retry**
> Retry a job.

**cancel**
> Cancel running pipelines or jobs.

**delete**
> Delete pipelines.

**lint**
> Check whether a configuration file is valid.

**config compile**
> Print the expanded configuration.

# DESCRIPTION

**glab ci** manages the CI/CD pipelines and jobs of a GitLab project from the terminal. By default it works on the repository in the current directory and on the pipeline of the current branch. The **view** subcommand opens a full-screen interface in which jobs can be opened, retried and canceled.

# CAVEATS

Requires authentication with **glab auth login**. The older names **glab pipe** and **glab pipeline** are deprecated aliases. Linting is done by the GitLab server, so it needs network access.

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

[glab](/man/glab)(1), [glab-pipeline](/man/glab-pipeline)(1), [glab-schedule](/man/glab-schedule)(1), [glab-variable](/man/glab-variable)(1), [glab-mr](/man/glab-mr)(1)

# RESOURCES

```[Source code](https://gitlab.com/gitlab-org/cli)```

```[Documentation](https://docs.gitlab.com/cli/ci/)```

<!-- verified: 2026-12-22 -->
