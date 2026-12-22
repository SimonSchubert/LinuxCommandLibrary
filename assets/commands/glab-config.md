# TAGLINE

Manage settings of the GitLab CLI

# TLDR

Show the value of a **key**

```glab config get [editor]```

Set a key for the current **repository**

```glab config set [key] [value]```

Set a key **globally**

```glab config set --global [check_update] [false]```

Set a key for a specific **host**

```glab config set [api_protocol] [https] --host [gitlab.example.com]```

**Edit** the global configuration file

```glab config edit```

Edit the **local** configuration file

```glab config edit --local```

Show the **path** of the global configuration file

```glab config path```

# SYNOPSIS

**glab config** _subcommand_ [_options_]

# PARAMETERS

**-g**, **--global**
> Use the global configuration file.

**-l**, **--local**
> With **edit**, open the configuration of the repository.

**--host** _host_
> Read or write a per-host setting.

# SUBCOMMANDS

**get** _key_
> Print the value of a key.

**set** _key_ _value_
> Update a key.

**edit**
> Open the configuration file in an editor.

**path**
> Print the location of the global configuration file.

# DESCRIPTION

**glab config** reads and changes the settings of **glab**. Settings can apply globally, to a single GitLab host, or to a single repository.

# CONFIGURATION

The global file is **~/.config/glab-cli/config.yml** and the local one is **.git/glab-cli/config.yml** in the repository. Common keys are **editor**, **browser**, **glab_pager**, **check_update**, **color**, **display_hyperlinks**, **host**, **api_host** and **api_protocol**. Most keys can be overridden by an environment variable such as **GLAB_CHECK_UPDATE**.

# CAVEATS

Keys that name a program to run, namely **editor**, **browser** and **glab_pager**, are always written to the global file. Per-host keys need **--host** and cannot be set in a repository. Tokens are better stored with **glab auth login** than passed on the command line.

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

[glab](/man/glab)(1), [glab-auth](/man/glab-auth)(1), [glab-alias](/man/glab-alias)(1)

# RESOURCES

```[Source code](https://gitlab.com/gitlab-org/cli)```

```[Documentation](https://docs.gitlab.com/cli/config/)```

<!-- verified: 2026-12-22 -->
