# TAGLINE

Lightweight coding agent for the terminal

# TLDR

**Start** in the current directory

```xibe```

**Sign in** to a provider

```xibe login```

Run **one prompt** and print the answer

```xibe run "[fix the failing test]"```

**Review** a diff from a pipe

```git diff | xibe run "[review this]"```

Use a **local model**

```xibe --provider ollama -m [qwen2.5-coder]```

Run **read-only** without network access

```xibe run --read-only --no-network "[prompt]"```

Work on a host **without internet** through SSH

```xibe airgap [user@host]```

Serve the tools over **MCP**

```xibe mcp-serve```

**Update** the program

```xibe update```

# SYNOPSIS

**xibe** [_command_] [_options_]

# PARAMETERS

**-m** _model_
> Model to use.

**--provider** _name_
> Provider or **host:port** of a compatible server. The choice is remembered.

**-w** _dir_
> Working directory.

**-k** _key_
> API key for this session only.

**--sandbox** _on|off_
> Require the sandbox for shell commands, or turn it off.

**--json**
> With **run**, print JSON.

**--timeout** _duration_
> With **run**, time limit such as **5m**.

**--max-turns** _n_
> With **run**, limit the number of turns.

# SUBCOMMANDS

**run** [_prompt_]
> Run a prompt without the interface.

**login**, **logout**, **status**
> Manage credentials.

**acp**
> Run as an Agent Client Protocol agent for editors such as Zed.

**mcp-serve**, **mcp**
> Serve tools over MCP or import servers from other programs.

**airgap** _user@host_
> Run on a remote host through an SSH tunnel.

**sessions**
> List sessions of Codex and Claude Code that can be continued.

**plugin**, **skill**, **hooks**
> Manage extensions.

**config**
> Show the directories in use.

**update**
> Install the latest release.

# DESCRIPTION

**xibe** is a coding agent written in C++ and shipped as a single small binary. It reads and edits files, runs commands and searches the code base on behalf of a language model. Models can be used through existing subscriptions, API keys or a local Ollama server, and can be switched in the middle of a thread.

Commands run in a sandbox that is based on seccomp, Landlock and cgroups on Linux. Credential files are masked, and file tools refuse paths outside of the workspace.

# CONFIGURATION

Data is stored in **~/.xibe** and project settings in **.xibe/**, including **mcp.json** and **skills/**. Keys are read from variables such as **OPENAI_API_KEY**, **GEMINI_API_KEY** or **OPENROUTER_API_KEY**.

# CAVEATS

Except with a local model, prompts and code are sent to the chosen provider. Plugins and hooks only run after they have been approved. **run** uses its exit status to report the outcome, for example 1 for a failure, 3 for provider errors and 124 for a timeout.

# HISTORY

The program was formerly called **agentty**. The old command and environment variables continue to work.

# INSTALL

```aur: yay -S xibe-bin```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[claude](/man/claude)(1), [codex](/man/codex)(1), [opencode](/man/opencode)(1), [aider](/man/aider)(1), [ollama](/man/ollama)(1)

# RESOURCES

```[Source code](https://github.com/xibe-ai/xibe)```

```[Homepage](https://xibe.ai)```

```[Documentation](https://xibe.ai/docs/)```

<!-- verified: 2026-12-22 -->
