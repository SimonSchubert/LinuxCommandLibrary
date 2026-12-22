# TAGLINE

Don't Starve Together dedicated server

# TLDR

Start a server in **LAN** mode

```[path/to]/dontstarve_dedicated_server_nullrenderer_x64 -lan```

Start the **overworld** of a cluster

```./dontstarve_dedicated_server_nullrenderer_x64 -console -cluster [MyDediServer] -shard Master```

Start the **caves** of the same cluster

```./dontstarve_dedicated_server_nullrenderer_x64 -console -cluster [MyDediServer] -shard Caves```

# SYNOPSIS

**dontstarve_dedicated_server_nullrenderer_x64** [_options_]

# PARAMETERS

**-cluster** _name_
> Name of the cluster directory to load.

**-shard** _name_
> Name of the shard directory in the cluster, usually **Master** or **Caves**.

**-console**
> Accept console commands on standard input.

**-lan**
> Run the server for the local network.

**-persistent_storage_root** _path_
> Root directory for the saved data.

**-conf_dir** _name_
> Directory below the storage root that holds the clusters.

# DESCRIPTION

**dontstarve_dedicated_server_nullrenderer_x64** is the headless dedicated server for Don't Starve Together by Klei Entertainment. A world is a **cluster** made of one or more **shards**. The surface and the caves are separate shards, each running as its own process.

The server files are installed with **SteamCMD**. The 64-bit binary is in the **bin64** directory of the installation.

# CONFIGURATION

Clusters are stored in **~/.klei/DoNotStarveTogether/** by default. Each one contains **cluster.ini** with the name, password and player limit, **cluster_token.txt** with the server token, and a **server.ini** for every shard.

# CAVEATS

Public servers need a **token** generated on the Klei account page. Start the binary from inside its own directory, because it loads game data through relative paths. Shards of one cluster must use different ports.

# SEE ALSO

[steamcmd](/man/steamcmd)(1), [terraria](/man/terraria)(1), [valheim](/man/valheim)(1)

# RESOURCES

```[Homepage](https://www.klei.com/games/dont-starve-together)```

```[Documentation](https://dontstarve.wiki.gg/wiki/Guides/Don%E2%80%99t_Starve_Together_Dedicated_Servers)```

<!-- verified: 2026-12-22 -->
