# TAGLINE

Run tests for Terraform modules

# TLDR

Run **all tests**

```terraform test```

Run a specific **test file**

```terraform test -filter=[tests/example.tftest.hcl]```

Use another **test directory**

```terraform test -test-directory=[path/to/directory]```

Show the **plan or state** of each run

```terraform test -verbose```

Print **JSON** output

```terraform test -json```

Save a **JUnit** report

```terraform test -junit-xml=[path/to/results.xml]```

Set an input **variable**

```terraform test -var '[name]=[value]'```

# SYNOPSIS

**terraform test** [_options_]

# PARAMETERS

**-filter=**_file_
> Limit the run to the given test file. Can be repeated.

**-test-directory=**_dir_
> Directory to search for test files. The default is **tests**.

**-verbose**
> Print the plan or state of each run block.

**-json**
> Display machine-readable output.

**-junit-xml=**_file_
> Save a report in JUnit XML format.

**-parallelism=**_n_
> Number of parallel operations within a run (default 10).

**-run-parallelism=**_n_
> Number of run blocks to execute in parallel within a file (default 10).

**-cloud-run=**_source_
> Run remotely on HCP Terraform for a private registry module.

**-var** _name=value_
> Set an input variable.

# DESCRIPTION

**terraform test** loads the test files of a module and executes them. A file ending in **.tftest.hcl** contains **run** blocks, each of which performs a plan or an apply and checks **assert** conditions against the result. Test files are found in the current directory and in the test directory.

The state of a test is kept in memory and is separate from any existing state, so running tests does not affect infrastructure that is already deployed. Providers can be replaced by mocks in order to test without real resources.

# CAVEATS

Tests that apply create **real infrastructure** that can cost money. Terraform tries to destroy it at the end and reports what it could not remove, which then has to be cleaned up by hand. Use **command = plan** or mock providers where that is sufficient. Run **terraform init** first.

# HISTORY

The testing framework became generally available in Terraform **1.6**, and mock providers were added in **1.7**.

# INSTALL

```pacman: sudo pacman -S terraform```

```nix: nix profile install nixpkgs#terraform```

<!-- packages: 2026-09-27 -->

# SEE ALSO

[terraform](/man/terraform)(1), [terraform-validate](/man/terraform-validate)(1), [terraform-plan](/man/terraform-plan)(1), [terraform-init](/man/terraform-init)(1)

# RESOURCES

```[Source code](https://github.com/hashicorp/terraform)```

```[Documentation](https://developer.hashicorp.com/terraform/cli/commands/test)```

<!-- verified: 2026-12-22 -->
