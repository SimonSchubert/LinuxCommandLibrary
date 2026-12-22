# TAGLINE

Normalize indels and split multiallelic sites

# TLDR

**Left-align** and normalize indels

```bcftools norm --fasta-ref [reference.fa] [input.vcf.gz] --output [output.vcf]```

**Split** multiallelic sites

```bcftools norm --multiallelics -both [input.vcf.gz]```

**Join** biallelic records into multiallelic sites

```bcftools norm --multiallelics +both [input.vcf.gz]```

**Exclude** sites that do not match the reference

```bcftools norm --fasta-ref [reference.fa] --check-ref x [input.vcf.gz]```

Remove exact **duplicates**

```bcftools norm --rm-dup exact [input.vcf.gz]```

Split, normalize and write a **compressed** file

```bcftools norm -m -both -f [reference.fa] [input.vcf.gz] -O z -o [output.vcf.gz]```

# SYNOPSIS

**bcftools norm** [_options_] _file_

# PARAMETERS

**-f**, **--fasta-ref** _file_
> Reference sequence. Turns on left-alignment and normalization.

**-m**, **--multiallelics** _-|+type_
> Split (**-**) or join (**+**) multiallelic sites. The type is **snps**, **indels**, **both** or **any**.

**-c**, **--check-ref** _e|w|x|s_
> On a wrong REF allele: exit, warn, exclude the site, or set it.

**-d**, **--rm-dup** _type_
> Output only the first of duplicate records: **snps**, **indels**, **both**, **all** or **exact**.

**-a**, **--atomize**
> Decompose complex variants, for example MNVs into consecutive SNVs.

**-N**, **--no-realign**
> Do not realign indels even though a reference is given.

**-S**, **--sort** _pos|lex_
> Order of records at the same position.

**--old-rec-tag** _name_
> Record the original variant in an INFO tag.

**-o**, **--output** _file_
> Output file name.

**-O**, **--output-type** _b|u|z|v_
> Compressed BCF, uncompressed BCF, compressed VCF or VCF.

**-r**, **--regions** _region_
> Restrict to regions, using an index.

**--threads** _int_
> Number of extra worker threads.

# DESCRIPTION

**bcftools norm** left-aligns and normalizes indels, checks whether REF alleles match the reference, splits multiallelic sites into several rows and joins them again. Because the same indel can be written in several ways, normalization is an important step before comparing or annotating call sets.

# CAVEATS

Indels are only normalized when **--fasta-ref** is supplied. The reference must be the one used for variant calling. **--check-ref s** can swap alleles, but does **not** fix strand issues and must not be used for that purpose.

# INSTALL

```apt: sudo apt install bcftools```

```dnf: sudo dnf install bcftools```

```aur: yay -S bcftools```

```zypper: sudo zypper install bcftools```

```brew: brew install bcftools```

```nix: nix profile install nixpkgs#bcftools```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[bcftools](/man/bcftools)(1), [bcftools-view](/man/bcftools-view)(1), [bcftools-index](/man/bcftools-index)(1), [samtools](/man/samtools)(1)

# RESOURCES

```[Source code](https://github.com/samtools/bcftools)```

```[Documentation](https://samtools.github.io/bcftools/bcftools.html#norm)```

<!-- verified: 2026-12-22 -->
