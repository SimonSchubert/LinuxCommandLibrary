# TAGLINE

Compress files with the Kitten Red format

# TLDR

**Compress** a file

```kitten-red-cli -9 [input]```

Compress to a specific **output file**

```kitten-red-cli -9 [input] -o [output.kit]```

Use the **highest** compression level

```kitten-red-cli -22 [input]```

Use a custom maximum **match offset**

```kitten-red-cli -c[20000] [input]```

**Decompress** a file

```kitten-red-cli -d [input.kit]```

Decompress to a specific **file**

```kitten-red-cli -d [input.kit] -o [output]```

# SYNOPSIS

**kitten-red-cli** _mode_ _file_ [_options_]

# PARAMETERS

**-1** ... **-22**
> Compress with this level.

**-c_offset_**
> Compress with a custom maximum match offset, from 8192 to 16777215.

**-d**
> Decompress.

**-o**, **--output** _file_
> Output file name.

**-l**, **--min-match-length** _n_
> Minimum match length, from 4 to 254 (default 4).

**-m**, **--memory-usage-level** _n_
> Memory usage level, from 0 to 4 (default 3).

**-h**, **--hash-table-chain-limit** _n_
> Limit for every hash table chain. Lower values are faster but compress less.

**-n**, **--min-match-offset** _n_
> Reject matches with smaller offsets, from 0 to 256.

**-C**, **--cache-miss-optimization**
> Reject short matches with far offsets.

**-u**, **--min-uncompressed-block-size** _n_
> Minimum amount of data to check for storing it uncompressed.

**--help**
> Print usage information.

# DESCRIPTION

**kitten-red-cli** compresses and decompresses files with Kitten Red, a byte-aligned LZSS format. It is designed for data that is compressed once and read often: according to the project, ratios come close to **zlib -9** while decompression runs at speeds similar to **LZ4**. Compressed files get the extension **.kit**.

# CAVEATS

**Compression is very slow**, at roughly 3 MB/s on level 1 and far less on high levels. The mode has to be the first argument, followed by the input file. Note that **-h** sets the chain limit and does not show help. The tool has to be downloaded from the releases page or built with **make** in **tools/cli**.

# HISTORY

Written by **Nazar Fedorenko** and published under the BSD 2-Clause license.

# SEE ALSO

[lz4](/man/lz4)(1), [zstd](/man/zstd)(1), [gzip](/man/gzip)(1), [xz](/man/xz)(1)

# RESOURCES

```[Source code](https://github.com/FedNazar/KittenRed)```

<!-- verified: 2026-12-22 -->
