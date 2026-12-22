# TAGLINE

Run and manage coding agents in parallel

# TLDR

Start the daemon and open the **web console**

```noyce console```

Show active and recent **sessions**

```noyce status```

**Launch** an agent in a repository

```noyce launch [claude|codex|opencode] --repo [path/to/repo]```

**Attach** to a session

```noyce attach [session_id]```

**Stop** a session

```noyce stop [session_id]```

Switch a session to another **model**

```noyce switch [session_id] --model [model]```

Show token **usage** of the last week

```noyce report --range [7d]```

Run **diagnostic checks**

```noyce doctor```

Run **headless** on a server

```noyce daemon --headless```

# SYNOPSIS

**noyce** _command_ [_options_]

# PARAMETERS

**--port** _port_
> Port of the local server (default 41738).

**-r**, **--repo** _dir_
> With **launch**, repository directory.

**-m**, **--model** _model_
> With **launch** and **switch**, model to use.

**--json**
> With **doctor**, print the report as JSON.

# SUBCOMMANDS

**console**, **open**
> Open the local console, starting the daemon when needed.

**daemon**
> Start the background daemon.

**status**, **report**
> Show sessions, token usage and quotas.

**launch**, **attach**, **stop**, **switch**, **resume**
> Control agent sessions.

**models**
> List the models of the signed-in agents.

**worktree**, **session**, **worker**, **schedule**
> Control the running daemon from scripts.

**policy**
> Show or set the routing policy between models.

**integrate**
> Add or remove the Claude Code hooks.

**mcp-server**
> Run the local MCP server.

**uninstall**
> Remove hooks and links. **--purge** also deletes all data.

# DESCRIPTION

**noyce** is the command-line interface of Noyce, an open-source environment for running coding agents such as Claude Code, Codex, Antigravity and OpenCode next to each other. Every agent gets its own Git worktree, branch and terminal, so several can work on a repository at the same time. The changes are reviewed in the console.

A local daemon owns the sessions. The desktop app, the web console and the command line all talk to it.

# CAVEATS

The agents themselves have to be installed and signed in separately. What works depends on the agent, since only some report approvals and limits. **uninstall --purge** cannot be undone. The project is young and changes quickly.

# SEE ALSO

[claude](/man/claude)(1), [codex](/man/codex)(1), [opencode](/man/opencode)(1), [tmux](/man/tmux)(1)

# RESOURCES

```[Source code](https://github.com/NoyceDev/noyce)```

<!-- verified: 2026-12-22 -->
