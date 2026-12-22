# TAGLINE

Read the state of the console keyboard

# TLDR

Show the virtual console **mode**

```kbdinfo getmode```

**Test** whether the console is in text mode

```kbdinfo getmode text```

Show the **keyboard mode**

```kbdinfo gkbmode```

Test whether the keyboard is in **Unicode** mode

```kbdinfo gkbmode unicode```

Show how the **Meta key** is handled

```kbdinfo gkbmeta```

Show the Caps Lock, Num Lock and Scroll Lock **flags**

```kbdinfo gkbled```

Query a **specific console**

```sudo kbdinfo --console [/dev/tty1] gkbmode```

# SYNOPSIS

**kbdinfo** [_options_] _command_ [_value_]

# PARAMETERS

**-C**, **--console=**_device_
> Console device to query.

**-V**, **--version**
> Print the version and exit.

**-h**, **--help**
> Print a usage message and exit.

# SUBCOMMANDS

**getmode** [_text_ | _graphics_]
> Get or check the virtual console mode.

**gkbmode** [_raw_ | _xlate_ | _mediumraw_ | _unicode_]
> Get or check the keyboard mode.

**gkbmeta** [_metabit_ | _escprefix_]
> Get or check whether Meta sets the high bit or sends an escape prefix.

**gkbled** [_scrolllock_ | _numlock_ | _capslock_]
> Get or check the keyboard flags.

# DESCRIPTION

**kbdinfo** reads and checks parameters of the keyboard and the virtual console. Without a value a subcommand prints the current setting. With a value it prints nothing and reports through its **exit status** whether the setting matches, which makes it suitable for scripts.

# CAVEATS

**gkbled** reports the keyboard flags, not the state of the lights. The command only works on Linux virtual consoles, so it fails in terminal emulators and SSH sessions unless **--console** names a console that the user may open.

# HISTORY

Written by **Alexey Gladkov** as part of the **kbd** project.

# INSTALL

```apt: sudo apt install kbd```

```dnf: sudo dnf install kbd```

```pacman: sudo pacman -S kbd```

```apk: sudo apk add kbd```

```zypper: sudo zypper install kbd```

```nix: nix profile install nixpkgs#kbd```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[kbd_mode](/man/kbd_mode)(1), [setleds](/man/setleds)(1), [loadkeys](/man/loadkeys)(1), [showkey](/man/showkey)(1)

# RESOURCES

```[Source code](https://git.kernel.org/pub/scm/linux/kernel/git/legion/kbd.git)```

```[Homepage](https://kbd-project.org)```

<!-- verified: 2026-12-22 -->
