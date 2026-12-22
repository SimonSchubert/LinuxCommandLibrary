# TAGLINE

Look up files in a TeX installation

# TLDR

Print the **path** of a TeX file

```kpsewhich [article.cls]```

Print **all** matches

```kpsewhich -all [texmf.cnf]```

Search for a specific **file type**

```kpsewhich -format=[bib] [filename]```

Search as a specific **program** would

```kpsewhich -progname=[pdflatex] [filename]```

Print the value of a **variable**

```kpsewhich -var-value=[TEXMFHOME]```

Show the **search path** for a file type

```kpsewhich -show-path=[tex]```

**Expand** a path expression

```kpsewhich -expand-path='[$TEXMFLOCAL]'```

# SYNOPSIS

**kpsewhich** [_options_] [_filename_ ...]

# PARAMETERS

**-all**
> Output all matches, not only the first.

**-format=**_name_
> Use this file type. **-help** prints the list of names.

**-progname=**_name_
> Set the program name, which can influence the search paths.

**-engine=**_name_
> Set the engine name used in some search paths.

**-var-value=**_name_
> Print the expansion of a variable.

**-expand-var=**_string_
> Print the variable expansion of a string.

**-expand-braces=**_string_
> Print the variable and brace expansion of a string.

**-expand-path=**_string_
> Print the complete path expansion of a string.

**-show-path=**_name_
> Output the search path for a file type.

**-path=**_string_
> Search in this path.

**-must-exist**
> Search the disk as well as the ls-R database if necessary.

**-interactive**
> Ask for additional file names to look up.

**-debug=**_num_
> Set debugging flags.

# DESCRIPTION

**kpsewhich** is the standalone front end of Kpathsea, the library that TeX programs use to find their files. It shows which copy of a class, style or font would be used, and prints the variables that make up the configuration.

When no format is given, the file type is inferred from the extension. If the extension is unknown, the search path for TeX source files is used. The command prints nothing and returns a non-zero status when a file is not found.

# CONFIGURATION

Paths are defined in **texmf.cnf**, which **kpsewhich texmf.cnf** locates. Personal files belong in the directory that **TEXMFHOME** names, commonly **~/texmf**.

# CAVEATS

Newly added files in the system trees are not found until the **ls-R** database has been refreshed with **mktexlsr**. Options can be written with one or two dashes.

# INSTALL

```apt: sudo apt install texlive-binaries```

```dnf: sudo dnf install texlive```

```apk: sudo apk add texlive```

```zypper: sudo zypper install texlive```

```brew: brew install texlive```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[tex](/man/tex)(1), [pdflatex](/man/pdflatex)(1), [tlmgr](/man/tlmgr)(1)

# RESOURCES

```[Source code](https://github.com/TeX-Live/texlive-source)```

```[Homepage](https://tug.org/kpathsea/)```

```[Documentation](https://tug.org/texinfohtml/kpathsea.html)```

<!-- verified: 2026-12-22 -->
