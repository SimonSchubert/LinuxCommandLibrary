# TAGLINE

Command-line client for Baidu Netdisk

# TLDR

**Log in** with BDUSS and STOKEN cookies

```BaiduPCS-Go login -bduss=[bduss] -stoken=[stoken]```

**Log in** with a cookie string

```BaiduPCS-Go login -cookies=[cookies]```

**Download** remote files into a directory

```BaiduPCS-Go download [remote_path] --saveto [path/to/directory]```

**Upload** local files

```BaiduPCS-Go upload [path/to/local] [remote_directory]```

**Save** a shared link into the working directory

```BaiduPCS-Go transfer [share_url] [access_code]```

**Change** the remote directory

```BaiduPCS-Go cd [remote_directory]```

**List** a remote directory

```BaiduPCS-Go ls [remote_directory]```

Open the **interactive** shell

```BaiduPCS-Go```

# SYNOPSIS

**BaiduPCS-Go** [_command_] [_arguments_]

# SUBCOMMANDS

**login**
> Store a Baidu Netdisk session. `-bduss` and `-stoken` take those cookie fields. `-cookies` takes a full cookie header. Interactive username login is unmaintained.

**loglist**
> List saved accounts.

**who**
> Show the active account.

**su** _uid_
> Switch to another saved account.

**cd** _path_
> Change the remote working directory.

**ls** [_path_]
> List a remote directory.

**download** _path_...
> Download files or directories. **d** is the short form. **--saveto** sets the local directory. **--ow** overwrites existing files. **--test** does not write files. The default destination is the `download` directory next to the program, unless `config set -savedir` changed it.

**upload** _local_... _remote-directory_
> Upload files or directories. **u** is the short form. **--norapid** skips the rapid-upload check. A name that matches an existing file is skipped unless the upload policy says otherwise.

**transfer** _url_ _code_
> Save a shared link into the remote working directory.

**config**
> Show or set options, including the download directory.

# DESCRIPTION

**BaiduPCS-Go** uploads, downloads, and manages files on Baidu Netdisk (Baidu Pan). With no arguments it starts an interactive shell. In that shell the same commands are typed without the `BaiduPCS-Go` prefix, and Tab completes commands and paths.

The binary name keeps this capitalization. This page follows the qjfoidnh fork, which is the maintained client the command's examples refer to.

# CAVEATS

Login cookies are account credentials. BDUSS and STOKEN must come from a Baidu Netdisk page; an STOKEN taken from another Baidu site is rejected. Downloads skip files that already exist unless **--ow** is set. Uploads do not resume a partial transfer.

# CONFIGURATION

Download location, concurrency, and the upload policy are stored by **config set**. `config set -savedir` replaces the default `download` directory beside the executable.

# INSTALL

```pacman: sudo pacman -S baidupcs-go```

```brew: brew install baidupcs-go```

```nix: nix profile install nixpkgs#baidupcs-go```

<!-- packages: 2026-11-28 -->

# SEE ALSO

[curl](/man/curl)(1), [rclone](/man/rclone)(1)

# RESOURCES

```[Source code](https://github.com/qjfoidnh/BaiduPCS-Go)```

<!-- verified: 2026-11-28 -->
