# TAGLINE

Unreal Tournament dedicated server

# TLDR

Start a server on a **map**

```[path/to]/ucc-bin-amd64 server [DM-Morpheus]```

Start with a specific **game type**

```[path/to]/ucc-bin-amd64 server "[CTF-Face]?game=[Botpack.CTFGame]"```

Use a specific **configuration and log file**

```[path/to]/ucc-bin-amd64 server [DM-Morpheus] ini=[server.ini] log=[server.log]```

# SYNOPSIS

**ucc-bin-amd64 server** _map_[?_option=value_ ...] [_settings_]

# PARAMETERS

**server**
> Run the UCC commandlet that hosts a game.

**?game=**_class_
> Game type class, for example **Botpack.DeathMatchPlus** or **Botpack.CTFGame**.

**?mutator=**_classes_
> Mutators to load, separated by commas.

**ini=**_file_
> Configuration file to use.

**log=**_file_
> Log file to write.

# DESCRIPTION

**ucc-bin-amd64** is the 64-bit Linux build of UCC, the Unreal command-line tool, as shipped with the community patches for Unreal Tournament from 1999. Its **server** commandlet hosts a game without a graphical display. The map name is followed by options in URL style.

# CONFIGURATION

Server name, administrator password, ports and map rotation are read from the **ini** file, which is **UnrealTournament.ini** unless another one is given.

# CAVEATS

Quote the map argument when it contains a question mark, an asterisk or brackets, since the shell may try to expand them. The game data of the original release is required. The default game port is 7777 UDP.

# HISTORY

Unreal Tournament was released by Epic Games in **1999**. Since **2019** the OldUnreal community has maintained patches with Epic's permission, including the 64-bit Linux builds.

# SEE ALSO

[steamcmd](/man/steamcmd)(1), [counter-strike-1.6](/man/counter-strike-1.6)(1), [luantiserver](/man/luantiserver)(1)

# RESOURCES

```[Source code](https://github.com/OldUnreal/UnrealTournamentPatches)```

```[Documentation](https://www.oldunreal.com/wiki/index.php?title=UnrealTournament_Server_Guide)```

<!-- verified: 2026-12-22 -->
