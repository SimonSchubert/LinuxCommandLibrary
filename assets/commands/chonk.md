# TAGLINE

Serve large mixture-of-experts models on one GPU

# TLDR

**Serve** a model

```chonk -m [model.gguf] -c [8192] -np 1```

Use a **draft model** for speculative decoding

```chonk -m [model.gguf] -md [draft.gguf] -c [8192] -np 1```

Serve **32 parallel** requests

```chonk -m [model.gguf] -c [16384] -np 32```

Add a **vision** projector

```chonk -m [model.gguf] --mmproj [mmproj.gguf] -c [8192] -np 1```

Set the **address and port**

```chonk -m [model.gguf] --host [0.0.0.0] --port [8080]```

Show the launch **plan** without starting

```chonk -m [model.gguf] --dry-run```

Print the underlying **command**

```chonk -m [model.gguf] --print-cmd```

# SYNOPSIS

**chonk -m** _model_ [_options_]

# PARAMETERS

**-m**, **--model** _file_
> GGUF model to load. Required.

**-md**, **--draft** _file_
> Draft model for speculative decoding.

**--mmproj** _file_
> Multimodal projector.

**-c**, **--ctx** _tokens_
> Context size.

**-np** _slots_
> Number of parallel request slots.

**--backend** _name_
> **cuda** (default) or **vulkan**.

**--vram-gib** _size_
> Override the detected GPU memory.

**--gpu-index** _n_
> GPU to use.

**--cache-mib** _size_
> Fixed size of the expert cache. 0 selects it automatically.

**--host** _address_
> Address to listen on (default 127.0.0.1).

**--port** _port_
> Port to listen on (default 8080).

**--temp** _value_
> Sampling temperature (default 0).

**--bin-dir** _dir_
> Directory that contains **llama-server**.

**--dry-run**
> Generate the plan without starting the server.

**--json**
> Print the launch plan as JSON.

# DESCRIPTION

**chonk** is the launcher of chonk.cpp, a patched version of llama.cpp for mixture-of-experts models that do not fit into GPU memory. Frequently used experts are kept in VRAM and the rest in system RAM. The launcher detects the hardware, selects suitable settings and starts the patched **llama-server**.

The server is ready when **/health** on its port returns status 200, and it can then be used through the HTTP API of llama.cpp.

# CAVEATS

The CUDA builds need a processor with AVX2, FMA, F16C and BMI2 and a compatible NVIDIA driver. Large models still require a lot of system RAM, about 64 GB for the 95B model at 8 bits. The server has no authentication by default, so take care when binding it to a public address.

# SEE ALSO

[ollama](/man/ollama)(1), [vllm](/man/vllm)(1), [nvidia-smi](/man/nvidia-smi)(1)

# RESOURCES

```[Source code](https://github.com/V3sr/chonk.cpp)```

<!-- verified: 2026-12-22 -->
