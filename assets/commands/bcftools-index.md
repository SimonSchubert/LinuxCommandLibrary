# TAGLINE

Index compressed VCF and BCF files

# TLDR

Create a **CSI** index

```bcftools index [input.vcf.gz]```

Create a **TBI** index

```bcftools index --tbi [input.vcf.gz]```

**Overwrite** an existing index

```bcftools index --force [input.vcf.gz]```

Write the index to a **specific file**

```bcftools index --output [index.csi] [input.vcf.gz]```

Print the number of **records per contig**

```bcftools index --stats [input.vcf.gz]```

Print the **total** number of records

```bcftools index --nrecords [input.vcf.gz]```

# SYNOPSIS

**bcftools index** [_options_] _file_

# PARAMETERS

**-c**, **--csi**
> Generate a CSI index (default).

**-t**, **--tbi**
> Generate a TBI index, for VCF files only.

**-f**, **--force**
> Overwrite the index if it already exists.

**-m**, **--min-shift** _int_
> Set the minimal interval size for CSI indices to 2^_int_. The default is 14.

**-o**, **--output** _file_
> Output file name.

**--threads** _int_
> Number of extra worker threads.

**-s**, **--stats**
> Print contig name, contig length and record count from an existing index.

**-a**, **--all**
> With **--stats**, include contigs without records.

**-n**, **--nrecords**
> Print the total number of records from an existing index.

# DESCRIPTION

**bcftools index** creates an index for bgzip-compressed VCF or BCF files, which gives other commands random access to regions. CSI, the default, supports chromosomes up to 2^31 bases long, while TBI is limited to 2^29. When loading an index, bcftools tries CSI first and TBI second.

# CAVEATS

The input must be sorted by position and compressed with **bgzip**. Files compressed with plain gzip cannot be indexed. Other bcftools commands can index their output directly with **--write-index**.

# INSTALL

```apt: sudo apt install bcftools```

```dnf: sudo dnf install bcftools```

```aur: yay -S bcftools```

```zypper: sudo zypper install bcftools```

```brew: brew install bcftools```

```nix: nix profile install nixpkgs#bcftools```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[bcftools](/man/bcftools)(1), [bcftools-view](/man/bcftools-view)(1), [tabix](/man/tabix)(1), [bgzip](/man/bgzip)(1)

# RESOURCES

```[Source code](https://github.com/samtools/bcftools)```

```[Documentation](https://samtools.github.io/bcftools/bcftools.html#index)```

<!-- verified: 2026-12-22 -->
