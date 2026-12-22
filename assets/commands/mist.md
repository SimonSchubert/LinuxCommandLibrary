# TAGLINE

Serve language models to parallel agents on one GPU

# TLDR

**Download** the supported model

```mist fetch qwen4-35b-a3b```

**Serve** the model

```mist serve qwen4-35b-a3b```

Listen on a specific **address**

```mist serve qwen4-35b-a3b --listen [127.0.0.1:8080]```

Limit the number of **active requests**

```mist serve qwen4-35b-a3b --active-slots [16]```

Limit **decisions** while completions are running

```mist serve qwen4-35b-a3b --max-decision-slots [4]```

Use a local **checkpoint**

```mist serve qwen4-35b-a3b --checkpoint-dir [path/to/model]```

# SYNOPSIS

**mist fetch|serve** _model_ [_options_]

# PARAMETERS

**--listen** _address:port_
> Address to listen on (default 127.0.0.1:8080).

**--active-slots** _n_
> Number of requests to run at once. Chosen automatically by default.

**--max-decision-slots** _n_
> Limit for decisions while completions are active or waiting.

**--decision-decode-window** _n_
> Number of completion decode steps for which decision prefills are deferred.

**--checkpoint-dir** _dir_
> Directory with the model files.

# SUBCOMMANDS

**fetch** _model_
> Download a model from Hugging Face into the cache.

**serve** _model_
> Start the HTTP server.

# DESCRIPTION

**mist** is an inference server for language models, written in Rust and optimized for several agents sharing one GPU. It answers chat completions and **decisions**, in which the model scores a set of options, with a single copy of the model in memory.

Clients connect to the compatible chat API below **/v1**. The addresses **/v1/capacity** and **/v1/occupancy** show the configured limits and the current load. Under systemd the server reports when it is ready.

# CAVEATS

Only the model **qwen4-35b-a3b** is supported, and the published build recognizes only the **GeForce RTX 5090**. At least 24 GB of GPU memory is needed. **serve** is missing unless the program was built with the **cuda** feature. The Homebrew and Nix packages called mist are different programs.

# SEE ALSO

[vllm](/man/vllm)(1), [ollama](/man/ollama)(1), [nvidia-smi](/man/nvidia-smi)(1)

# RESOURCES

```[Source code](https://github.com/intentee/mist)```

```[Homepage](https://mist.intentee.com)```

<!-- verified: 2026-12-22 -->
