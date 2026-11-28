# TAGLINE

Headless dedicated server for Killing Floor

# TLDR

Start a **map**

```[path/to]/ucc-bin server KF-BioticsLab.rom```

Set the **player limit**

```[path/to]/ucc-bin server KF-BioticsLab.rom?MaxPlayers=6```

Enable **VAC**

```[path/to]/ucc-bin server KF-BioticsLab.rom?game=KFmod.KFGameType?VACSecured=true```

Start the usual **Linux dedicated** line

```[path/to]/ucc-bin server KF-BioticsLab.rom?game=KFmod.KFGameType?VACSecured=true -nohomedir```

# SYNOPSIS

**ucc-bin server** _map_[_?option=value_...] [_flags_]

# DESCRIPTION

**ucc-bin** is the Unreal Engine dedicated-server binary used by Killing Floor. The **server** argument loads a map, such as `KF-BioticsLab.rom`. Gameplay options are URL query parameters joined with `?`. The game type for the survival mode is `KFmod.KFGameType`.

**-nohomedir** keeps the server from using a home-directory config tree, which is how Linux dedicated hosts are normally started. An `ini=` argument points at the server's INI file, and `log=` points at the log file.

# PARAMETERS

**game=**_class_
> Game type. Survival servers use `KFmod.KFGameType`.

**VACSecured=**_true|false_
> Turn Valve Anti-Cheat on or off for the session.

**MaxPlayers=**_count_
> Maximum number of players.

**-nohomedir**
> Do not read or write configuration under the invoking user's home directory.

# CAVEATS

The typed command is `ucc-bin`, in the Killing Floor dedicated-server directory. There is no `killing-floor` executable. Map names and the game class are case-sensitive. VAC-secured servers expect clients that can speak VAC.

# CONFIGURATION

**KillingFloor.ini**
> Server name, admin password, game length, and mutators. Pass it with `ini=` on the `ucc-bin` command line when it does not sit in the default system directory.

# SEE ALSO

[screen](/man/screen)(1), [tmux](/man/tmux)(1)

# RESOURCES

```[Homepage](https://www.killingfloorthegame.com)```

<!-- verified: 2026-11-28 -->
