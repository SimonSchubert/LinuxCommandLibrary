# TAGLINE

Route AI agent traces to several backends

# TLDR

**Run** the router

```openspans run --config [config.yaml]```

**Validate** a configuration

```openspans check --config [config.yaml]```

Validate it and **contact** each destination

```openspans check --config [config.yaml] --probe```

Show how a **sample trace** would be routed

```openspans test --config [config.yaml] [trace.json]```

**Report** what an agent sends

```openspans doctor```

Report on a **saved** trace

```openspans doctor [trace.json]```

List the destination **presets**

```openspans presets```

# SYNOPSIS

**openspans** _command_ [_options_]

# PARAMETERS

**-c**, **--config** _file_
> Configuration file. Defaults to **OPENSPANS_CONFIG**, then /etc/openspans/config.yaml.

**--probe**
> With **check**, also send an empty export to each destination.

# SUBCOMMANDS

**run**
> Receive spans and deliver them to the destinations of their routes.

**check**
> Validate a configuration file and exit.

**test** _file_
> Route a trace offline and show what each destination would get.

**doctor** [_file_]
> Report calls, cost and the fields that carry prompts or personal data.

**presets**
> List the destination presets and their fields.

**version**
> Print the version.

# DESCRIPTION

**openspans** is a stateless router for the traces of AI agents and language model applications. Agents send their traces once over **OpenTelemetry**, and the router forwards them to one or more tools such as Braintrust, Langfuse or Datadog. For each destination it can hash email addresses and API keys or drop prompts, and it can keep a full copy in an S3 bucket.

**doctor** without a file listens on ports 4317 and 4318 until it is interrupted and then summarizes what arrived, without printing any values.

# CONFIGURATION

Destinations and routes are described in a YAML file. For a quick start without a file, **OPENSPANS_DESTINATIONS** takes a list of **name=url** pairs and **OPENSPANS_KEY** the key that senders have to present.

# CAVEATS

For **test** and **doctor**, a trace file has to be in OTLP JSON format, and **-** reads it from standard input. Check the redaction rules with **test** before sending real data.

# SEE ALSO

[docker](/man/docker)(1), [curl](/man/curl)(1), [jq](/man/jq)(1)

# RESOURCES

```[Source code](https://github.com/openspans/openspans)```

<!-- verified: 2026-12-22 -->
