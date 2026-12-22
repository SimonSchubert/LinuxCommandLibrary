# TAGLINE

Calligra vector drawing application

# TLDR

**Start** the application

```karbon```

**Open** a drawing

```karbon [path/to/file.svg]```

Create a new document from a **template**

```karbon --new [path/to/file.svg]```

Export to **PDF**

```karbon [path/to/input.svg] --export-pdf --export-filename [path/to/output.pdf]```

**Print** a drawing

```karbon [path/to/file.svg] --print```

# SYNOPSIS

**karbon** [_options_] [_file_]

# PARAMETERS

**--new**
> Use the file as a template for a new document.

**--print**
> Open the print dialog for the document.

**--export-pdf**
> Export the document to PDF.

**--export-filename** _file_
> File name for the PDF export.

**-v**, **--version**
> Show version information.

**--help**
> Show help about options.

# DESCRIPTION

**karbon** is the vector graphics application of the Calligra suite from KDE. It is used to create logos, illustrations and diagrams with paths, shapes, gradients and text, and offers a customizable interface. Drawings are stored as OpenDocument Graphics, and SVG files can be opened and saved.

# CAVEATS

A graphical session is required, also for the PDF export, which shows a dialog when no output file name is given. Development is slow compared with **Inkscape**.

# HISTORY

Karbon began as **Karbon14** in the KOffice suite. It moved to **Calligra** when that project split off from KOffice in **2010**.

# INSTALL

```apt: sudo apt install karbon```

```dnf: sudo dnf install calligra```

```pacman: sudo pacman -S calligra```

```apk: sudo apk add calligra```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[calligrawords](/man/calligrawords)(1), [calligrasheets](/man/calligrasheets)(1), [calligrastage](/man/calligrastage)(1), [inkscape](/man/inkscape)(1)

# RESOURCES

```[Source code](https://invent.kde.org/office/calligra)```

```[Homepage](https://calligra.org/)```

<!-- verified: 2026-12-22 -->
