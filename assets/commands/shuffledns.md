# TAGLINE

Resolve and brute-force subdomains with massdns

# TLDR

**Brute-force** subdomains with a wordlist

```shuffledns -d [example.com] -r [resolvers.txt] -w [wordlist.txt] -mode bruteforce```

**Resolve** a list of subdomains

```shuffledns -d [example.com] -r [resolvers.txt] -l [subdomains.txt] -mode resolve```

Read subdomains from another tool through a **pipe**

```subfinder -silent -d [example.com] | shuffledns -d [example.com] -r [resolvers.txt] -mode resolve```

Write the results to a **file**

```shuffledns -d [example.com] -r [resolvers.txt] -w [wordlist.txt] -mode bruteforce -o [output.txt]```

Output **JSON** lines

```shuffledns -d [example.com] -r [resolvers.txt] -w [wordlist.txt] -mode bruteforce -json```

Set the path to the **massdns** binary

```shuffledns -d [example.com] -r [resolvers.txt] -l [subdomains.txt] -mode resolve -m [path/to/massdns]```

# SYNOPSIS

**shuffledns** [_options_]

# PARAMETERS

**-d**, **-domain** _domain_
> Domain to find or resolve subdomains for.

**-mode** _mode_
> Execution mode: **bruteforce**, **resolve** or **filter**.

**-l**, **-list** _file_
> File with subdomains to resolve.

**-w**, **-wordlist** _file_
> File with words for brute-forcing.

**-r**, **-resolver** _file_
> File with DNS resolvers.

**-tr**, **-trusted-resolver** _file_
> File with trusted resolvers.

**-ri**, **-raw-input** _file_
> Validate raw massdns output.

**-t** _number_
> Number of concurrent massdns resolves (default 10000).

**-o**, **-output** _file_
> File to write the output to.

**-j**, **-json**
> Write newline-delimited JSON.

**-wo**, **-wildcard-output** _file_
> Write wildcard IP addresses to a file.

**-m**, **-massdns** _path_
> Path to the massdns binary.

**-retries** _number_
> Number of retries for DNS enumeration (default 5).

**-sw**, **-strict-wildcard**
> Perform the wildcard check on all found subdomains.

**-silent**
> Show only subdomains in the output.

# DESCRIPTION

**shuffledns** is a wrapper around **massdns** written in Go. It enumerates valid subdomains by active brute force and resolves lists of candidates. Its main addition is **wildcard handling**: domains that answer for every name are detected and filtered out, which would otherwise flood the results with false positives.

# CAVEATS

**massdns** and a list of working resolvers are required. The default concurrency generates a very high number of DNS queries, which can overload a home router or lead to blocking, so lower **-t** if necessary. Only test domains you are **authorized** to assess.

# HISTORY

Developed by **ProjectDiscovery**, the authors of subfinder, httpx and nuclei.

# INSTALL

```aur: yay -S shuffledns```

```brew: brew install shuffledns```

```nix: nix profile install nixpkgs#shuffledns```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[massdns](/man/massdns)(1), [subfinder](/man/subfinder)(1), [dnsx](/man/dnsx)(1), [amass](/man/amass)(1)

# RESOURCES

```[Source code](https://github.com/projectdiscovery/shuffledns)```

<!-- verified: 2026-12-22 -->
