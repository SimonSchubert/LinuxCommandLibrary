# TAGLINE

Manage AWS Database Migration Service

# TLDR

Create a **replication instance**

```aws dms create-replication-instance --replication-instance-identifier [instance_id] --replication-instance-class [dms.t3.medium]```

List **replication instances**

```aws dms describe-replication-instances```

Create an **endpoint**

```aws dms create-endpoint --endpoint-identifier [endpoint_id] --endpoint-type [source|target] --engine-name [postgres]```

List **endpoints**

```aws dms describe-endpoints```

**Test** the connection to an endpoint

```aws dms test-connection --replication-instance-arn [instance_arn] --endpoint-arn [endpoint_arn]```

List **replication tasks**

```aws dms describe-replication-tasks```

**Start** a replication task

```aws dms start-replication-task --replication-task-arn [task_arn] --start-replication-task-type [start-replication|resume-processing|reload-target]```

**Stop** a replication task

```aws dms stop-replication-task --replication-task-arn [task_arn]```

# SYNOPSIS

**aws dms** _subcommand_ [_options_]

# PARAMETERS

**--replication-instance-identifier** _id_
> Name of the replication instance.

**--replication-instance-class** _class_
> Compute and memory capacity of the instance.

**--endpoint-type** _type_
> Whether the endpoint is a **source** or a **target**.

**--engine-name** _engine_
> Database engine of the endpoint, such as **mysql**, **postgres**, **oracle** or **s3**.

**--migration-type** _type_
> **full-load**, **cdc** or **full-load-and-cdc**.

**--table-mappings** _json_
> Rules that select and transform tables.

**--region** _region_
> AWS region to use.

# SUBCOMMANDS

**create-replication-instance**
> Create the server that runs migrations.

**create-endpoint**
> Define a source or target database.

**create-replication-task**
> Define a migration between two endpoints.

**describe-table-statistics**
> Show per-table progress of a task.

**delete-replication-task**, **delete-endpoint**, **delete-replication-instance**
> Remove resources.

# DESCRIPTION

**aws dms** is the AWS CLI interface to Database Migration Service, which moves databases to, from and within AWS while the source stays in use. A **replication instance** connects to a source and a target **endpoint** and runs **replication tasks** that copy existing data, replicate ongoing changes, or both.

# CAVEATS

Replication instances are billed while they exist, even when no task is running. **reload-target** starts the load again from the beginning. Passwords given on the command line end up in the shell history, so prefer Secrets Manager settings. DMS migrates tables and primary keys, but not every secondary object of a schema.

# INSTALL

```dnf: sudo dnf install aws```

```pacman: sudo pacman -S aws-cli```

```apk: sudo apk add aws-cli```

```zypper: sudo zypper install aws-cli```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[aws](/man/aws)(1), [aws-rds](/man/aws-rds)(1), [aws-dynamodb](/man/aws-dynamodb)(1)

# RESOURCES

```[Source code](https://github.com/aws/aws-cli)```

```[Homepage](https://aws.amazon.com/dms/)```

```[Documentation](https://docs.aws.amazon.com/cli/latest/reference/dms/)```

<!-- verified: 2026-12-22 -->
