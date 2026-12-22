# TAGLINE

Manage Grafana plugins

# TLDR

List **installed** plugins

```grafana cli plugins ls```

List all **available** plugins

```grafana cli plugins list-remote```

List the **versions** of a plugin

```grafana cli plugins list-versions [plugin_id]```

**Install** a plugin

```sudo grafana cli plugins install [plugin_id]```

Install a specific **version**

```sudo grafana cli plugins install [plugin_id] [version]```

**Update** all plugins

```sudo grafana cli plugins update-all```

**Remove** a plugin

```sudo grafana cli plugins remove [plugin_id]```

Install from a **ZIP file** address

```sudo grafana cli --pluginUrl [https://example.com/plugin.zip] plugins install [plugin_id]```

# SYNOPSIS

**grafana cli** [_options_] **plugins** _subcommand_ [_args_]

# PARAMETERS

**--pluginsDir** _path_
> Directory in which Grafana stores plugins.

**--repo** _url_
> Use another plugin repository.

**--pluginUrl** _url_
> Download the plugin as a ZIP file from this address.

**--insecure**
> Skip TLS verification.

**--homepath** _path_
> Grafana installation path.

**--config** _file_
> Path to the configuration file.

**--debug**
> Enable debug logging.

# SUBCOMMANDS

**ls**
> List installed plugins, without the core plugins.

**list-remote**
> List plugins available in the repository.

**list-versions** _id_
> List the available versions of a plugin.

**install** _id_ [_version_]
> Install a plugin.

**update** _id_
> Update a plugin.

**update-all**
> Update all installed plugins.

**remove** _id_
> Remove a plugin.

# DESCRIPTION

**grafana cli plugins** installs, updates and removes plugins of a local Grafana server, such as data sources, panels and apps. The plugin ID is the last part of the plugin's address in the Grafana catalog.

# CAVEATS

Grafana has to be **restarted** before changes take effect. Options such as **--pluginsDir** belong before the word **plugins**. On Linux, root privileges are normally needed. Unsigned plugins are not loaded unless they are allowed in the server configuration. The standalone **grafana-cli** command is deprecated in favor of **grafana cli**.

# INSTALL

```dnf: sudo dnf install grafana```

```pacman: sudo pacman -S grafana```

```apk: sudo apk add grafana```

```zypper: sudo zypper install grafana```

```brew: brew install grafana```

```nix: nix profile install nixpkgs#grafana```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[grafana](/man/grafana)(1), [grafana-cli](/man/grafana-cli)(1), [grafana-server](/man/grafana-server)(1)

# RESOURCES

```[Source code](https://github.com/grafana/grafana)```

```[Documentation](https://grafana.com/docs/grafana/latest/administration/cli/)```

<!-- verified: 2026-12-22 -->
