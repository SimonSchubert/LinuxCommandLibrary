# TAGLINE

Convert GXL graphs to DOT

# TLDR

**Convert** a GXL file to DOT

```gxl2dot -o [output.dot] [input.gxl]```

Convert in a **pipeline**

```gxl2dot < [input.gxl] > [output.dot]```

Treat the input as **GXL** regardless of its name

```gxl2dot -d -o [output.dot] [input_file]```

Convert and **render** a graph

```gxl2dot [input.gxl] | dot -Tsvg -o [output.svg]```

Show **usage** information

```gxl2dot -?```

# SYNOPSIS

**gxl2dot** [_options_] [_file_ ...]

# PARAMETERS

**-d**
> Take the input as GXL and generate DOT, ignoring the command name and file extension.

**-g**
> Take the input as DOT and generate GXL, ignoring the command name and file extension.

**-o** _file_
> Write the output to a file instead of standard output.

**-?**
> Print usage information and exit.

# DESCRIPTION

**gxl2dot** converts graphs from GXL, the XML-based Graph eXchange Language, to DOT, the language of Graphviz. It is another name for **gxl2gv**. Unless a flag is given, the direction is deduced from the extension of the input file, or from the name of the command when reading from a pipe.

GXL supports a much richer graph model than DOT. Constructs are mapped to an equivalent where possible and stored as attributes otherwise, so that converting back and forth preserves the meaning.

# CAVEATS

Only one graph per GXL file is handled, and some GXL constructs are not supported. All files of one call are converted in the same direction. The tool is only available if Graphviz was built with expat.

# HISTORY

Written by **Krishnam Pericherla** and **Emden R. Gansner** at AT&T Research.

# INSTALL

```apt: sudo apt install graphviz```

```dnf: sudo dnf install graphviz```

```pacman: sudo pacman -S graphviz```

```apk: sudo apk add graphviz```

```zypper: sudo zypper install graphviz```

```brew: brew install graphviz```

```nix: nix profile install nixpkgs#graphviz```

<!-- packages: 2026-10-18 -->

# SEE ALSO

[gxl2gv](/man/gxl2gv)(1), [dot2gxl](/man/dot2gxl)(1), [gv2gxl](/man/gv2gxl)(1), [dot](/man/dot)(1)

# RESOURCES

```[Source code](https://gitlab.com/graphviz/graphviz)```

```[Homepage](https://graphviz.org)```

```[Documentation](https://graphviz.org/pdf/gxl2gv.1.pdf)```

<!-- verified: 2026-12-22 -->
