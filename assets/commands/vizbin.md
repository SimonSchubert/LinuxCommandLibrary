# TAGLINE

Visualize the structure of binary files

# TLDR

**Render** a file as an image

```vizbin render [file.bin] -w [256] -o [output.png]```

Show an **entropy** map in the terminal

```vizbin render [file.bin] -m entropy --term```

**Suggest** likely record widths

```vizbin suggest [file.bin]```

Compare several widths in a **contact sheet**

```vizbin contact [file.bin] --widths [64,128,256,512]```

**Read** bytes at an offset as typed values

```vizbin inspect [file.bin] --offset [0x24] --as u32,u16```

**Find** a byte pattern

```vizbin find [file.bin] --hex [89504e47]```

**Dump** a range as hex

```vizbin dump [file.bin] --offset [0x20] --length [48]```

Draft a **record layout**

```vizbin infer [file.bin]```

**Compare** two files

```vizbin diff [old.bin] [new.bin] --term```

# SYNOPSIS

**vizbin** _command_ [_options_] _file_ ...

# PARAMETERS

**-w** _width_
> Bytes or pixels per row.

**-m** _mode_
> Projection: **gray**, **raw-rgb**, **byteclass**, **entropy**, **delta**, **xor**, **bitplane**, **nibble** or **text**.

**--offset** _n_
> Start of the region.

**--length** _n_
> Length of the region.

**-t**, **--transform** _list_
> Chain of transforms to apply.

**--paint** _name_
> Color scheme: **gray**, **magma**, **palette** or **nibble**.

**--rgb** _a,b,c_
> Use three transforms as the color channels.

**--term**
> Draw in the terminal.

**-o** _file_
> Output file. The extension selects PNG, SVG or BMP.

# SUBCOMMANDS

**render**, **sweep**, **contact**, **animate**
> Create one or more images.

**suggest**, **profile**, **infer**
> Look for widths, statistics and record layouts.

**inspect**, **find**, **dump**
> Look at offsets and bytes.

**chunks**, **inflate**, **checksum**
> Test for tagged chunks, compressed streams and checksums.

**diff**
> Compare two binaries.

**bmp**, **unbmp**
> Wrap a file in a BMP image and recover it.

# DESCRIPTION

**vizbin** renders arbitrary bytes as images so that hidden structure becomes visible. It is a reconnaissance tool for executables, firmware, memory dumps, packet captures and unknown file formats. When the row width matches the size of a record, repeated fields line up as vertical patterns, while different modes bring out text, padding or compressed data.

# CAVEATS

Requires Python 3.11 or newer and has no other dependencies, except **ffmpeg** for MP4 output. The results are hints and not proof of a format. SVG output becomes very large for data with high entropy.

# SEE ALSO

[binwalk](/man/binwalk)(1), [xxd](/man/xxd)(1), [hexyl](/man/hexyl)(1), [strings](/man/strings)(1)

# RESOURCES

```[Source code](https://github.com/scottvr/vizbin)```

<!-- verified: 2026-12-22 -->
