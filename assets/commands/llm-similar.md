# TAGLINE

Find similar items in an embeddings collection

# TLDR

Find items similar to a **text**

```llm similar [collection] --content "[text]"```

Find items similar to a **stored item**

```llm similar [collection] [item_id]```

Find items similar to a **file**

```llm similar [collection] --input [path/to/file]```

Set the **number** of results

```llm similar [collection] --number [5] --content "[text]"```

Print **plain text** instead of JSON

```llm similar [collection] --plain --content "[text]"```

Only consider IDs with a **prefix**

```llm similar [collection] --prefix [docs/] --content "[text]"```

Use a specific **database**

```llm similar [collection] --database [embeddings.db] --content "[text]"```

# SYNOPSIS

**llm similar** [_options_] _collection_ [_id_]

# PARAMETERS

**-c**, **--content** _text_
> Content to embed for the comparison.

**-i**, **--input** _file_
> File to embed for the comparison.

**--binary**
> Treat the input as binary data.

**-a**, **--attachment** _path_
> Attachment to embed, given as a path, URL or **-**.

**--at**, **--attachment-type** _path_ _mimetype_
> Attachment with an explicit MIME type.

**-n**, **--number** _count_
> Number of results to return.

**-p**, **--plain**
> Output in plain text format.

**-d**, **--database** _file_
> Embeddings database to use.

**--prefix** _text_
> Only return IDs with this prefix.

# DESCRIPTION

**llm similar** returns the items of a collection that are closest to a given text, file or stored item, measured by cosine similarity. It is a subcommand of **llm** and searches by meaning rather than by keyword. The results are printed as one JSON object per line with the ID, the score and, if it was stored, the content.

Collections are filled beforehand with **llm embed** or **llm embed-multi**.

# CAVEATS

The query is embedded with the model of the collection, so that model has to be available, and for a hosted model the text is sent to its provider. Content only appears in the results if it was saved with **--store**. The comparison goes through every item, which becomes slow for very large collections.

# INSTALL

```brew: brew install llm```

```nix: nix profile install nixpkgs#llm```

<!-- packages: 2026-09-28 -->

# SEE ALSO

[llm](/man/llm)(1), [llm-models](/man/llm-models)(1), [llm-logs](/man/llm-logs)(1), [datasette](/man/datasette)(1)

# RESOURCES

```[Source code](https://github.com/simonw/llm)```

```[Homepage](https://llm.datasette.io)```

```[Documentation](https://llm.datasette.io/en/stable/embeddings/cli.html)```

<!-- verified: 2026-12-22 -->
