# TAGLINE

Check calendar expressions of systemd timers

# TLDR

Normalize an expression and show when it **next elapses**

```systemd-analyze calendar "[Mon..Fri *-*-* 09:00]"```

Check a **shorthand** expression

```systemd-analyze calendar [weekly]```

Show the **next five** times

```systemd-analyze calendar --iterations=5 "[*-*-* 00:00:00]"```

Calculate from a given **point in time**

```systemd-analyze calendar --base-time="[2027-01-01 00:00:00]" "[monthly]"```

Check **several** expressions

```systemd-analyze calendar "[expression1]" "[expression2]"```

# SYNOPSIS

**systemd-analyze calendar** [_options_] _expression_ ...

# PARAMETERS

**--iterations=**_number_
> Number of upcoming times to show. Defaults to 1.

**--base-time=**_timestamp_
> Calculate relative to this time instead of now.

# DESCRIPTION

**systemd-analyze calendar** parses and normalizes repetitive calendar time events and calculates when they elapse next. It takes the same input as **OnCalendar=** in a timer unit, so an expression can be tested before it is put into a file.

An expression has the form **DayOfWeek Year-Month-Day Hour:Minute:Second**. Parts can be a list separated by commas, a range written with **..**, a repetition such as **0/15**, or an asterisk for any value. The words **minutely**, **hourly**, **daily**, **weekly**, **monthly**, **quarterly** and **yearly** are shorthands.

# CAVEATS

Quote expressions so that the shell does not expand the asterisks. Cron syntax is not accepted. A **RandomizedDelaySec=** set in the timer unit is not taken into account.

# HISTORY

**--iterations** was added in systemd **242** and **--base-time** in **244**.

# INSTALL

```apt: sudo apt install systemd```

```dnf: sudo dnf install systemd```

```pacman: sudo pacman -S systemd```

```zypper: sudo zypper install systemd```

```brew: brew install systemd```

```nix: nix profile install nixpkgs#systemd```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[systemd-analyze](/man/systemd-analyze)(1), [systemctl](/man/systemctl)(1), [systemd-run](/man/systemd-run)(1), [crontab](/man/crontab)(1)

# RESOURCES

```[Source code](https://github.com/systemd/systemd)```

```[Documentation](https://www.freedesktop.org/software/systemd/man/latest/systemd-analyze.html)```

<!-- verified: 2026-12-22 -->
