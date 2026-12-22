# TAGLINE

Report or set the console keyboard mode

# TLDR

Show the **current** keyboard mode

```kbd_mode```

Set **Unicode** (UTF-8) mode

```kbd_mode --unicode```

Set **ASCII** (XLATE) mode

```kbd_mode --ascii```

Restore the keyboard of a **specific console**

```sudo kbd_mode --unicode --console [/dev/tty1]```

**Force** a change that may make the keyboard unusable

```sudo kbd_mode --force --scancode```

# SYNOPSIS

**kbd_mode** [_options_]

# PARAMETERS

**-a**, **--ascii**
> Set ASCII mode (XLATE).

**-u**, **--unicode**
> Set UTF-8 mode (UNICODE).

**-k**, **--keycode**
> Set keycode mode (MEDIUMRAW).

**-s**, **--scancode**
> Set scancode mode (RAW).

**-d**, **--disable**
> Set disabled mode (OFF), in which all key events are ignored.

**-f**, **--force**
> Switch the mode even if it makes the keyboard unusable.

**-C**, **--console=**_device_
> Operate on the given console device instead of the one on standard input.

# DESCRIPTION

**kbd_mode** prints or changes the keyboard mode of a Linux virtual console. The mode decides what the kernel passes to programs: raw scancodes, keycodes, or characters produced by the key map loaded with **loadkeys**.

It is mainly a recovery tool. When a program such as a crashed display server leaves the keyboard in the wrong state, the mode can be set back from a remote login.

# CAVEATS

Changing to any mode other than ASCII or Unicode will probably make the keyboard unusable, which is why such changes require **--force**. The command works on virtual consoles only, not on terminal emulators or SSH sessions, so remote use needs **--console**.

# INSTALL

```apt: sudo apt install kbd```

```dnf: sudo dnf install kbd```

```pacman: sudo pacman -S kbd```

```apk: sudo apk add kbd```

```zypper: sudo zypper install kbd```

```nix: nix profile install nixpkgs#kbd```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[kbdinfo](/man/kbdinfo)(1), [loadkeys](/man/loadkeys)(1), [dumpkeys](/man/dumpkeys)(1), [showkey](/man/showkey)(1), [setleds](/man/setleds)(1)

# RESOURCES

```[Source code](https://git.kernel.org/pub/scm/linux/kernel/git/legion/kbd.git)```

```[Homepage](https://kbd-project.org)```

<!-- verified: 2026-12-22 -->
