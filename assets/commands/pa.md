# TAGLINE

Coding agent that works on tasks in parallel

# TLDR

**Sign in**

```pa login```

Start an **interactive** session

```pa```

Start with a **request**

```pa "[fix the failing test]"```

**Resume** the latest session

```pa resume --last```

Run a task from a **script**

```pa exec "[explain the failing test]"```

Run **read-only** and save the answer

```pa exec --sandbox read-only -o [answer.md] "[find the test entry points]"```

**Review** uncommitted changes

```pa review --uncommitted```

Work in a new Git **worktree**

```pa --worktree "[add a dry-run flag]"```

Use a single conversation **without the scheduler**

```pa --no-scheduler```

# SYNOPSIS

**pa** [_options_] [_command_] [_prompt_]

# PARAMETERS

**-m**, **--model** _model_
> Model to use.

**-C**, **--cd** _dir_
> Working directory.

**-i**, **--image** _file_
> Attach images.

**-p**, **--profile** _name_
> Apply a configuration profile.

**-s**, **--sandbox** _mode_
> **read-only**, **workspace-write** or **danger-full-access**.

**-a**, **--ask-for-approval** _policy_
> **on-request** or **never**.

**--add-dir** _dir_
> Request an additional writable directory.

**--worktree**
> Work in a new managed Git worktree.

**--scheduler**, **--no-scheduler**
> Select parallel threads (default) or a single conversation.

**--search**
> Enable live web search.

**--oss**
> Use a local provider such as Ollama or LM Studio.

**--json**
> With **exec**, print events as JSON lines.

**-o**, **--output-last-message** _file_
> With **exec**, write the final reply to a file.

# SUBCOMMANDS

**resume**, **fork**
> Continue or branch a saved session.

**agents**
> Browse and switch sessions.

**exec**
> Run without the interface. **e** is an alias.

**review**
> Review uncommitted changes, a branch or a commit.

**archive**, **unarchive**, **delete**
> Manage saved sessions.

**mcp**
> Manage MCP servers.

**login**
> Sign in.

# DESCRIPTION

**pa** starts PolyAct, a terminal coding agent derived from the OpenAI Codex CLI. Instead of handling requests one after another, a **scheduler** assigns tasks to several threads that work at the same time and share a log, so that a later thread can build on what an earlier one found. **polyact** starts the same program.

# CONFIGURATION

Settings are read from **config.toml** in the directory named by **POLYACT_HOME**, and profiles from **name.config.toml** next to it.

# CAVEATS

The agent edits files and runs commands. **--dangerously-bypass-approvals-and-sandbox** removes all protection and is only meant for isolated environments. The project's own measurements show that parallel work can cost several times as much as a single agent. It is not affiliated with OpenAI. An unrelated password manager is also called **pa**.

# SEE ALSO

[codex](/man/codex)(1), [claude](/man/claude)(1), [opencode](/man/opencode)(1), [aider](/man/aider)(1)

# RESOURCES

```[Source code](https://github.com/ringlochid/polyact-cli)```

```[Documentation](https://github.com/ringlochid/polyact-cli/blob/HEAD/docs/en/cli.md)```

<!-- verified: 2026-12-22 -->
