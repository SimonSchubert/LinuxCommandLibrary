# TAGLINE

Arma 3 dedicated server

# TLDR

Start the server from its **install directory**

```./arma3server_x64```

Start with a **configuration file**

```./arma3server_x64 -config=[server.cfg]```

Choose the **port** and profile directory

```./arma3server_x64 -config=[server.cfg] -port=[2302] -profiles=[path/to/profiles]```

Load **mods**

```./arma3server_x64 -config=[server.cfg] "-mod=[@mod1;@mod2]"```

# SYNOPSIS

**./arma3server_x64** [_options_]

# PARAMETERS

**-config=**_file_
> Server configuration file, with the host name, passwords and mission rotation.

**-cfg=**_file_
> Basic network configuration file with bandwidth settings.

**-port=**_number_
> Game port. The default is 2302.

**-profiles=**_dir_
> Directory for profiles and logs.

**-name=**_name_
> Name of the profile to use.

**-mod=**_list_
> Mod directories to load, separated by semicolons.

**-serverMod=**_list_
> Mods that are loaded on the server only and not required from clients.

# DESCRIPTION

**arma3server_x64** is the headless 64-bit dedicated server for Arma 3 by Bohemia Interactive. It runs multiplayer missions without a graphical display. The server is installed with **SteamCMD** and has to be started from its own directory so that it finds the game data.

# CONFIGURATION

Settings such as **hostname**, **password**, **passwordAdmin**, **maxPlayers** and the **Missions** class go into the file named by **-config**. Mission files are placed in the **mpmissions** directory.

# CAVEATS

Quote the **-mod** option, since the shell treats a semicolon as the end of the command. Mod folder and file names should be lowercase on Linux. Besides the game port, the server uses several of the ports directly after it, all UDP. Do not run it as root.

# SEE ALSO

[steamcmd](/man/steamcmd)(1), [palworld](/man/palworld)(1), [valheim](/man/valheim)(1)

# RESOURCES

```[Homepage](https://arma3.com)```

```[Documentation](https://community.bistudio.com/wiki/Arma_3:_Dedicated_Server)```

<!-- verified: 2026-12-22 -->
