# TAGLINE

Produce statistics from VCF and BCF files

# TLDR

Write the **statistics** of a file

```bcftools stats [input.vcf.gz] > [stats.txt]```

Show only the **summary numbers**

```bcftools stats [input.vcf.gz] | grep '^SN'```

Include **per-sample** statistics

```bcftools stats --samples - [input.vcf.gz] > [stats.txt]```

**Compare** two indexed files

```bcftools stats [a.vcf.gz] [b.vcf.gz] > [stats.txt]```

Count only sites that **passed** the filters

```bcftools stats --apply-filters PASS [input.vcf.gz] > [stats.txt]```

**Plot** the result

```plot-vcfstats --prefix [output_directory] [stats.txt]```

# SYNOPSIS

**bcftools stats** [_options_] _A.vcf.gz_ [_B.vcf.gz_]

# PARAMETERS

**-s**, **--samples** _list_
> Samples to include in the statistics. Use **-** for all.

**-f**, **--apply-filters** _list_
> Use only sites with one of these FILTER values.

**-F**, **--fasta-ref** _file_
> Indexed reference sequence, used to determine the indel context.

**-i**, **--include** _expression_
> Include only sites for which the expression is true.

**-e**, **--exclude** _expression_
> Exclude sites for which the expression is true.

**-r**, **--regions** _region_
> Restrict to regions, using an index.

**-d**, **--depth** _min,max,bin_
> Ranges of the depth distribution.

**-1**, **--1st-allele-only**
> Consider only the first alternate allele at multiallelic sites.

**-I**, **--split-by-ID**
> Collect statistics separately for known and novel sites.

**--af-bins** _list_
> Allele frequency bins.

**--threads** _int_
> Number of extra worker threads.

# DESCRIPTION

**bcftools stats** parses VCF or BCF files and produces a text report that is suitable for machine processing and can be plotted with **plot-vcfstats**. It covers record counts, the transition to transversion ratio, indel lengths, quality, depth and more. Each line starts with a code for its section, such as **SN** for summary numbers.

When two files are given, separate statistics are generated for the sites they share and for those unique to each file. With sample columns included, genotype concordance is reported as well.

# CAVEATS

By default only sites are compared, and **--samples** is needed to include genotypes. Comparing two files requires both to be indexed. **plot-vcfstats** needs Python with matplotlib, and LaTeX for the PDF summary.

# INSTALL

```apt: sudo apt install bcftools```

```dnf: sudo dnf install bcftools```

```aur: yay -S bcftools```

```zypper: sudo zypper install bcftools```

```brew: brew install bcftools```

```nix: nix profile install nixpkgs#bcftools```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[bcftools](/man/bcftools)(1), [bcftools-query](/man/bcftools-query)(1), [bcftools-index](/man/bcftools-index)(1), [vcftools](/man/vcftools)(1)

# RESOURCES

```[Source code](https://github.com/samtools/bcftools)```

```[Documentation](https://samtools.github.io/bcftools/bcftools.html#stats)```

<!-- verified: 2026-12-22 -->
