# TAGLINE

Install an operating system onto a target disk

# TLDR

Start the **interactive** installer

```sudo systemd-sysinstall```

Install onto a **chosen disk**

```sudo systemd-sysinstall /dev/disk/by-id/[disk]```

Erase the disk and **skip confirmation**

```sudo systemd-sysinstall --erase yes --confirm no /dev/disk/by-id/[disk]```

**Register** the boot loader with the firmware

```sudo systemd-sysinstall --variables yes /dev/disk/by-id/[disk]```

Install a **specific UKI**

```sudo systemd-sysinstall --kernel [path/to/kernel.efi] /dev/disk/by-id/[disk]```

Install a root **SSH authorized key**

```sudo systemd-sysinstall --load-credential ssh.authorized_keys.root:[path/to/key] /dev/disk/by-id/[disk]```

**Show help**

```systemd-sysinstall -h```

**Show the version**

```systemd-sysinstall --version```

# SYNOPSIS

**systemd-sysinstall** [_options_] [_block-device_]

# PARAMETERS

**--definitions** _directory_
> Partition definitions for **systemd-repart**. The default is `/usr/lib/repart.sysinstall.d/` when that directory has files, otherwise `/usr/lib/repart.d/`.

**--erase** _yes|no_
> Erase the target disk. When omitted, the installer asks.

**--confirm** _yes|no_
> Ask before writing. The default is yes.

**--variables** _yes|no_
> Register the new boot loader in the firmware boot menu. When omitted, the installer asks.

**--kernel** _path_
> Unified kernel image to install. The default is the kernel that is currently booted.

**--reboot** _yes|no_
> Reboot after a successful install. The default is no.

**--summary** _yes|no_
> Show the planned install before confirmation. The default is yes.

**--welcome** _yes|no_
> Show the welcome text. The default is yes.

**--chrome** _yes|no_
> Show the colored bars of the terminal interface. The default is yes.

**--set-credential** _id:value_
> Encrypt a credential and place it next to the installed kernel. May be repeated. Use **--load-credential** for secrets.

**--load-credential** _id:path_
> Same as **--set-credential**, reading the value from a file or an `AF_UNIX` socket.

**--copy-locale** _yes|no_
> Copy the running system's locale. The default is yes.

**--copy-keymap** _yes|no_
> Copy the running system's keymap. The default is yes.

**--copy-timezone** _yes|no_
> Copy the running system's timezone. The default is yes.

**--mute-console** _yes|no_
> Hide kernel and service-manager logs on this console while the installer runs. The default is no.

**-h**, **--help**
> Show help and exit.

**--version**
> Print the version and exit.

# DESCRIPTION

**systemd-sysinstall** is a terminal installer for an operating system image. It is meant to start when an installer medium boots, and it can also be run from a shell. It picks a target disk, optionally erases it, builds the partition layout with **systemd-repart**, copies locale, keymap, and timezone as encrypted credentials, installs a unified kernel image and **systemd-boot** with **bootctl**, and can reboot.

It does not ask for a user account or a root password. Those are left to the new system's first boot, for example **systemd-firstboot**. Extra credentials, such as a root SSH key, can be passed with **--load-credential**.

Added in systemd 261.

# CAVEATS

**--erase yes** destroys the contents of the target disk. The tool installs the OS image that the installer medium was built with, using the repart definitions on that medium. It returns 0 on success and a non-zero status on failure.

# SEE ALSO

[systemd-repart](/man/systemd-repart)(8), [bootctl](/man/bootctl)(1), [systemd-firstboot](/man/systemd-firstboot)(1), [systemd-creds](/man/systemd-creds)(1)

# RESOURCES

```[Source code](https://github.com/systemd/systemd)```

```[Homepage](https://systemd.io)```

```[Documentation](https://www.freedesktop.org/software/systemd/man/latest/systemd-sysinstall.html)```

<!-- verified: 2026-11-28 -->
