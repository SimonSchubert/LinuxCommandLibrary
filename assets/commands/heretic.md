# TAGLINE

Modify a language model without training it

# TLDR

Process a **Hugging Face model**

```heretic [org/model-name]```

Load settings from a **config file**

```heretic --config [path/to/config.toml] [org/model-name]```

**Reproduce** a published run

```heretic --reproduce [path/to/reproduce.json]```

# SYNOPSIS

**heretic** [_options_] [_model_]

# DESCRIPTION

**heretic** steers an already trained language model by optimizing scores on contrasting prompts. It does not run a training job. The default configuration suppresses refusals. Other configs shipped with the project target slop, humor, sycophancy, emotional alignment, or shorter answers.

The package name on PyPI is `heretic-llm`. The command it installs is **heretic**. A bare model id at the end of the command is read as **--model**. Settings come from the command line, then from `config.toml` in the working directory, then from the file named by the environment variable in Configuration.

At the end of a run the program can save the result, upload it, chat with it, or run benchmarks. **--quantization bnb_4bit** loads the model in 4-bit so it fits in less memory.

# PARAMETERS

**--model** _id-or-path_
> Hugging Face model id, or a path to a model on disk. A final argument that does not start with `-` is treated as this option.

**--config** _file_
> TOML settings file. The default file is `config.toml` in the current directory.

**--quantization** _method_
> How to load weights. `bnb_4bit` uses bitsandbytes 4-bit quantization.

**--reproduce** _file_
> Rebuild a model from a version-4 `reproduce.json` instead of searching for a new modification.

**--collect-reproducibles** _directory_
> Download public `reproduce.json` files into a directory and exit.

**--help**
> List configuration parameters. The same names are documented in `config.default.toml`.

# CONFIGURATION

**config.toml**
> Working-directory settings. Heretic 1.x files do not load in Heretic 2.x.

```HERETIC_CONFIG_FILE```
> Path of the TOML file to load. The variable must name a file that exists.

Environment variables with the `HERETIC_` prefix override fields. Boolean options accept an implicit flag, so `--print-debug-information` turns that setting on.

# CAVEATS

The upstream Git repository is archived. Install still comes from the `heretic-llm` package. The process needs a working PyTorch build for the machine's GPU or CPU, and enough memory for the chosen model. A `reproduce.json` from before the plugin format (version 4) is rejected.

# INSTALL

```nix: nix profile install nixpkgs#heretic```

<!-- packages: 2026-11-28 -->

# SEE ALSO

[python](/man/python)(1), [huggingface-cli](/man/huggingface-cli)(1)

# RESOURCES

```[Source code](https://github.com/p-e-w/heretic)```

```[Homepage](https://heretic-project.org)```

```[Documentation](https://heretic-project.org/tutorial)```

<!-- verified: 2026-11-28 -->
