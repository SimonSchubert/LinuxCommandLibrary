# TAGLINE

Administer the libvirt daemon

# TLDR

Start the **interactive** shell

```sudo virt-admin```

Connect to a **specific daemon**

```sudo virt-admin --connect [virtqemud:///system] version```

List the **servers** in a daemon

```sudo virt-admin server-list```

List the **clients** connected to a server

```sudo virt-admin client-list [server]```

Show details about a **client**

```sudo virt-admin client-info [server] [client_id]```

**Disconnect** a client

```sudo virt-admin client-disconnect [server] [client_id]```

Show the **worker pool** of a server

```sudo virt-admin server-threadpool-info [server]```

Shut the daemon down **gracefully**

```sudo virt-admin daemon-shutdown```

# SYNOPSIS

**virt-admin** [_options_] [_command_] [_args_]

# PARAMETERS

**-c**, **--connect** _uri_
> Connect to the given daemon URI instead of the default one.

**-d**, **--debug** _level_
> Enable debug messages at this level and above, from 0 to 4.

**-l**, **--log** _file_
> Write logging details to a file.

**-q**, **--quiet**
> Avoid extra informational messages.

**-v**, **--version**
> Print the libvirt version and exit.

**-h**, **--help**
> Show help and exit.

# SUBCOMMANDS

**server-list**
> List the servers contained in the daemon.

**server-threadpool-info** _server_
> Show the worker thread limits and usage.

**server-threadpool-set** _server_
> Change the worker thread limits at runtime.

**server-clients-info** _server_
> Show the client connection limits.

**server-clients-set** _server_
> Change the client connection limits at runtime.

**server-update-tls** _server_
> Reload the TLS files of a server.

**client-list** _server_
> List the connected clients.

**client-info** _server_ _client_
> Show identity and connection details of a client.

**client-disconnect** _server_ _client_
> Close the connection of a client.

**daemon-log-filters**, **daemon-log-outputs**
> Show or change the logging setup.

**daemon-timeout**
> Set the daemon's auto shutdown timeout.

**daemon-shutdown**
> Stop the daemon.

# DESCRIPTION

**virt-admin** is the administration interface for the libvirt daemon itself, as opposed to the virtual machines it runs. It changes the daemon configuration at runtime and monitors and manages the clients connected to it. Without a command it starts a small interactive interpreter that ends with **quit**.

Both the monolithic **libvirtd** and the modular daemons are supported. The connection URI is based on the name of the daemon, for example **libvirtd:///system** or **virtqemud:///system**.

# CAVEATS

Root privileges are required for URIs that end in **/system**. Changes last only until the daemon restarts, so make them permanent in its configuration file. To manage guests, networks and storage, use **virsh**.

# INSTALL

```apt: sudo apt install libvirt-daemon-common```

```dnf: sudo dnf install libvirt-daemon-common```

```apk: sudo apk add libvirt-client```

```zypper: sudo zypper install libvirt-daemon-common```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[virsh](/man/virsh)(1), [virt-manager](/man/virt-manager)(1), [virt-install](/man/virt-install)(1), [virt-viewer](/man/virt-viewer)(1)

# RESOURCES

```[Source code](https://gitlab.com/libvirt/libvirt)```

```[Homepage](https://libvirt.org)```

```[Documentation](https://libvirt.org/manpages/virt-admin.html)```

<!-- verified: 2026-12-22 -->
