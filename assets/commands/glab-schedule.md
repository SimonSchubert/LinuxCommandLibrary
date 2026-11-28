# TAGLINE

Manage GitLab CI/CD pipeline schedules

# TLDR

**List** schedules in the current repository

```glab schedule list```

List schedules in **another repository**

```glab schedule list --repo [owner]/[repository]```

**Create** a schedule

```glab schedule create --cron "0 * * * *" --description "Hourly build" --ref main```

Create a schedule with **variables**

```glab schedule create --cron "0 0 * * *" --description "Nightly" --ref main --variable "KEY:value"```

**Run** a schedule now

```glab schedule run [schedule_id]```

**Change** the cron expression

```glab schedule update [schedule_id] --cron "0 * * * *"```

**Delete** a schedule

```glab schedule delete [schedule_id]```

# SYNOPSIS

**glab** **schedule** _command_ [_flags_]

# SUBCOMMANDS

**list**
> List pipeline schedules. **--output json** prints JSON. **--page** and **--per-page** page the list.

**create**
> Create a schedule. **--cron**, **--description**, and **--ref** are required. **--variable** may be repeated as `key:value`. **--cronTimeZone** defaults to UTC. **--active** defaults to true.

**run** _id_
> Trigger one schedule immediately. The stored cron expression is unchanged.

**update** _id_
> Change cron, description, ref, time zone, or variables. Only the flags you pass are updated. **--create-variable**, **--update-variable**, and **--delete-variable** edit variables.

**delete** _id_
> Delete a schedule. Pipelines it already created stay.

# PARAMETERS

**-R**, **--repo** _owner/repository_
> Act on another project. A full Git URL is also accepted. Inherited by every subcommand.

**--cron** _expression_
> Cron recurrence, five fields.

**--ref** _branch-or-tag_
> Git ref the pipeline runs against.

**--description** _text_
> Label stored with the schedule.

**--active**
> On create, the schedule is active unless this is set false. On update, omitting it leaves the current state.

# DESCRIPTION

**glab schedule** manages GitLab CI/CD pipeline schedules for the current Git repository, or for the project named with **--repo**. Aliases are **sched** and **skd**.

A schedule stores a cron expression, a ref, a description, and optional variables. **run** starts one extra pipeline and does not change the next cron time.

# CAVEATS

Create and update talk to the GitLab API for the authenticated account. **glab auth** must already have a token that can edit CI schedules on that project. Variable values are sent to GitLab as part of the schedule.

# INSTALL

```apt: sudo apt install glab```

```dnf: sudo dnf install glab```

```pacman: sudo pacman -S glab```

```apk: sudo apk add glab```

```zypper: sudo zypper install glab```

```brew: brew install glab```

```nix: nix profile install nixpkgs#glab```

<!-- packages: 2026-11-28 -->

# SEE ALSO

[glab](/man/glab)(1), [glab-pipeline](/man/glab-pipeline)(1), [glab-auth](/man/glab-auth)(1)

# RESOURCES

```[Source code](https://gitlab.com/gitlab-org/cli)```

```[Documentation](https://gitlab.com/gitlab-org/cli/-/blob/main/docs/source/schedule/_index.md)```

<!-- verified: 2026-11-28 -->
