# TAGLINE

Migrate Postgres databases without WAL access

# TLDR

Run the read-only **readiness checks**

```chmig preflight```

Copy the schema and install **change capture**

```chmig setup```

**Copy** the existing data

```chmig copy --workers [4]```

Apply changes **continuously**

```chmig sync```

Copy and sync with one **long-running worker**

```chmig run```

Show **progress** and queue size

```chmig status```

**Compare** source and target

```chmig verify```

**Switch over** to the target

```chmig cutover```

**Restore** writes on the source

```chmig revert```

**Remove** triggers and bookkeeping

```chmig cleanup --target-too```

# SYNOPSIS

**chmig** [_options_] _command_ [_command options_]

# PARAMETERS

**--source** _url_
> Address of the source database. Defaults to **SOURCE_URL**.

**--target** _url_
> Address of the target database. Defaults to **TARGET_URL**.

**--schema** _name_
> Limit the migration to a schema. Can be repeated.

**--exclude-table** _schema.table_
> Leave out a table. Can be repeated.

**--accept** _code_
> Go ahead despite a CONFIRM item of the preflight.

**-v**, **--verbose**
> Print more details.

**--workers** _n_
> With **copy** and **run**, number of parallel copy streams (default 4).

**--batch** _n_
> With **sync** and **run**, maximum keys per table and round (default 20000).

**--once**
> With **sync**, drain the queue and exit.

**--fence** _mode_
> With **cutover**, block writes with **revoke** (default) or **read-only**.

# DESCRIPTION

**chmig** is a minimal-downtime migration tool for Postgres databases whose host provides neither a replication role nor logical replication. The main case is the classic tier of Heroku Postgres. Triggers on the source record the keys of changed rows, existing data is copied in chunks, and the queued changes are applied until both sides match.

During **cutover** the tool revokes write access on the source, drains the queue, synchronizes sequences and verifies the result. The application is then pointed at the target.

# CONFIGURATION

Connections are set through the environment variables **SOURCE_URL** and **TARGET_URL**. The worker also reads **CHMIG_AUTO_SETUP**, **CHMIG_COPY_WORKERS**, **CHMIG_INDEX_WORKERS** and **CHMIG_CHUNK_MB**.

# CAVEATS

Do not run **schema changes** on the source during the migration, since tables created after the setup are not replicated. The target address must not go through a pooler such as PgBouncer. Run the tool on a host close to the source. According to the project it has only been tested against Heroku and local Postgres 16. If the source supports logical replication, use that instead.

# SEE ALSO

[pg_dump](/man/pg_dump)(1), [psql](/man/psql)(1), [pg_restore](/man/pg_restore)(1)

# RESOURCES

```[Source code](https://github.com/ClickHouse/chmig)```

<!-- verified: 2026-12-22 -->
