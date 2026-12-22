# TAGLINE

View, subset and convert VCF and BCF files

# TLDR

Show the records **without the header**

```bcftools view --no-header [input.vcf.gz]```

Show only the **header**

```bcftools view --header-only [input.vcf.gz]```

Convert VCF to compressed **BCF**

```bcftools view [input.vcf] -O b -o [output.bcf]```

Extract a **region** from an indexed file

```bcftools view -r [chr1:10000-20000] [input.vcf.gz]```

Keep specific **samples**

```bcftools view -s [sample1,sample2] [input.vcf.gz]```

Keep only **SNPs**

```bcftools view -v snps [input.vcf.gz]```

Filter with an **expression**

```bcftools view -i '[QUAL>=30 && INFO/DP>10]' [input.vcf.gz]```

Keep only **biallelic** sites

```bcftools view -m 2 -M 2 [input.vcf.gz] -O z -o [output.vcf.gz]```

# SYNOPSIS

**bcftools view** [_options_] _file_ [_region_ ...]

# PARAMETERS

**-h**, **--header-only**
> Output the header only.

**-H**, **--no-header**
> Suppress the header.

**-O**, **--output-type** _b|u|z|v_
> Compressed BCF, uncompressed BCF, compressed VCF or VCF.

**-o**, **--output** _file_
> Output file name.

**-r**, **--regions** _region_
> Restrict to regions, using an index.

**-t**, **--targets** _region_
> Like **--regions**, but streams the file instead of using the index.

**-s**, **--samples** _list_
> Samples to include, or to exclude if prefixed with ^.

**-G**, **--drop-genotypes**
> Drop individual genotype information.

**-a**, **--trim-alt-alleles**
> Remove alternate alleles that are not seen in the genotypes.

**-i**, **--include** _expression_
> Include sites for which the expression is true.

**-e**, **--exclude** _expression_
> Exclude sites for which the expression is true.

**-f**, **--apply-filters** _list_
> Keep only sites with one of these FILTER values.

**-v**, **--types** _list_
> Variant types to select, such as **snps** or **indels**.

**-m**, **--min-alleles** _int_
> Minimum number of alleles in REF and ALT.

**-M**, **--max-alleles** _int_
> Maximum number of alleles in REF and ALT.

**-c**, **--min-ac** _int_
> Minimum allele count.

**-W**, **--write-index**
> Index the output file automatically.

# DESCRIPTION

**bcftools view** views, subsets and filters VCF or BCF files by position and expression, and converts between the two formats. The output goes to standard output unless **--output** is given, so the command is often the first stage of a pipeline.

# CAVEATS

Sample selection and filtering in one command can be ambiguous, because **-i** and **-e** are applied before samples are removed. Split such work into two commands joined with **-O u**. Region queries require a compressed and indexed file.

# INSTALL

```apt: sudo apt install bcftools```

```dnf: sudo dnf install bcftools```

```aur: yay -S bcftools```

```zypper: sudo zypper install bcftools```

```brew: brew install bcftools```

```nix: nix profile install nixpkgs#bcftools```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[bcftools](/man/bcftools)(1), [bcftools-query](/man/bcftools-query)(1), [bcftools-index](/man/bcftools-index)(1), [bcftools-norm](/man/bcftools-norm)(1), [tabix](/man/tabix)(1)

# RESOURCES

```[Source code](https://github.com/samtools/bcftools)```

```[Documentation](https://samtools.github.io/bcftools/bcftools.html#view)```

<!-- verified: 2026-12-22 -->
