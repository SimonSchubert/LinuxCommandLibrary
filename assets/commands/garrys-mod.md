# TAGLINE

Garry's Mod dedicated server

# TLDR

Start the server on a **map**

```[path/to]/srcds_run -game garrysmod +map [gm_flatgrass]```

Set the **player limit**

```[path/to]/srcds_run -game garrysmod +maxplayers [12] +map [gm_flatgrass]```

Choose a **gamemode**

```[path/to]/srcds_run -game garrysmod +gamemode [sandbox] +map [gm_flatgrass]```

Load a **Workshop collection**

```[path/to]/srcds_run -game garrysmod +host_workshop_collection [collection_id] +map [gm_flatgrass]```

Start with a Game Server **Login Token**

```[path/to]/srcds_run -game garrysmod +sv_setsteamaccount [token] +map [gm_flatgrass]```

# SYNOPSIS

**srcds_run -game garrysmod** [_options_] [+_commands_]

# PARAMETERS

**-game garrysmod**
> Run the Garry's Mod game directory.

**-console**
> Run in console mode.

**-port** _number_
> Port to listen on. The default is 27015.

**+map** _map_
> Map to load.

**+maxplayers** _number_
> Maximum number of players.

**+gamemode** _name_
> Gamemode to run.

**+host_workshop_collection** _id_
> Steam Workshop collection to download and mount.

**+sv_setsteamaccount** _token_
> Game Server Login Token to sign in with.

# DESCRIPTION

The Garry's Mod dedicated server is a headless Source engine server. **srcds_run** is the launcher script that starts the Linux binary and restarts it after a crash. Options with a dash configure the engine, and words with a plus sign are console commands run at startup.

The files are installed with **SteamCMD** as app **4020**, for which an anonymous login is sufficient.

# CONFIGURATION

Persistent settings such as **hostname**, **rcon_password** and **sv_password** go into **garrysmod/cfg/server.cfg**.

# CAVEATS

The server does not start a game without **+map**. Content from other Source games has to be installed and mounted separately, otherwise players see missing textures. Do not run the server as root.

# SEE ALSO

[steamcmd](/man/steamcmd)(1), [counter-strike-1.6](/man/counter-strike-1.6)(1), [counter-strike-2](/man/counter-strike-2)(1), [left-4-dead-2](/man/left-4-dead-2)(1)

# RESOURCES

```[Homepage](https://gmod.facepunch.com)```

```[Documentation](https://wiki.facepunch.com/gmod/Linux_Dedicated_Server_Hosting)```

<!-- verified: 2026-12-22 -->
