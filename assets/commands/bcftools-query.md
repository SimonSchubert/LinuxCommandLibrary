# TAGLINE

Extract fields from VCF and BCF files

# TLDR

Print position and **alleles** of each site

```bcftools query -f '%CHROM\t%POS\t%REF\t%ALT\n' [input.vcf.gz]```

Print the **genotype** of every sample

```bcftools query -f '%CHROM\t%POS[\t%GT]\n' [input.vcf.gz]```

Add a **header** line

```bcftools query -H -f '%CHROM\t%POS[\t%GT]\n' [input.vcf.gz]```

List the **sample names**

```bcftools query --list-samples [input.vcf.gz]```

Print only sites that match an **expression**

```bcftools query -i 'INFO/DP>[20]' -f '%CHROM\t%POS\t%INFO/DP\n' [input.vcf.gz]```

Restrict to a **region** and samples

```bcftools query -r [chr1:10000-20000] -s [sample1,sample2] -f '%POS[\t%GT]\n' [input.vcf.gz]```

Create a **BED** file

```bcftools query -f '%CHROM\t%POS0\t%END\t%ID\n' [input.bcf]```

# SYNOPSIS

**bcftools query** [_options_] _file_ ...

# PARAMETERS

**-f**, **--format** _format_
> Output format, as described below.

**-l**, **--list-samples**
> List sample names and exit.

**-H**, **--print-header**
> Print a header line. Give it twice to omit the column numbers.

**-i**, **--include** _expression_
> Include only sites for which the expression is true.

**-e**, **--exclude** _expression_
> Exclude sites for which the expression is true.

**-r**, **--regions** _region_
> Restrict to regions, using an index.

**-s**, **--samples** _list_
> Samples to include.

**-u**, **--allow-undef-tags**
> Print a dot for undefined tags instead of failing.

**-N**, **--disable-automatic-newline**
> Do not add a missing newline to the format.

**-v**, **--vcf-list** _file_
> Process the files listed in a file.

**-o**, **--output** _file_
> Output file name.

# DESCRIPTION

**bcftools query** extracts fields from VCF or BCF files and prints them in a user-defined format, which makes the data easy to use in scripts, spreadsheets and statistics packages.

In the format string, **%CHROM**, **%POS**, **%ID**, **%REF**, **%ALT**, **%QUAL** and **%FILTER** stand for the columns and **%INFO/TAG** for an INFO tag. Fields of the FORMAT column have to be enclosed in square brackets, which loop over all samples. There, **%SAMPLE** is the sample name, **%GT** the genotype and **%TGT** the translated genotype. Everything else is printed as is.

# CAVEATS

Quote the format string so that the shell leaves it alone. Subfields use curly brackets in the format (**%AC{1}**) but square brackets in filter expressions (**AC[1]**). Before version 1.18 a trailing newline had to be written explicitly.

# INSTALL

```apt: sudo apt install bcftools```

```dnf: sudo dnf install bcftools```

```aur: yay -S bcftools```

```zypper: sudo zypper install bcftools```

```brew: brew install bcftools```

```nix: nix profile install nixpkgs#bcftools```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[bcftools](/man/bcftools)(1), [bcftools-view](/man/bcftools-view)(1), [bcftools-stats](/man/bcftools-stats)(1), [awk](/man/awk)(1)

# RESOURCES

```[Source code](https://github.com/samtools/bcftools)```

```[Documentation](https://samtools.github.io/bcftools/bcftools.html#query)```

<!-- verified: 2026-12-22 -->
