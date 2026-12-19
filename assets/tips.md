# Tips

## Clear and reset the terminal
To clear the terminal, use the command below or press Ctrl+L on your keyboard.

```[clear](/man/clear)```

If you screw up the screen by e.g. accidentally reading a binary file with cat or less you might reinitialize the terminal with the reset command.

```[reset](/man/reset)```

## List of recent commands
Use the history command to list all recent commands.

```[history](/man/history)```

Search command history for query.

```[history](/man/history) | [grep](/man/grep) [query]```

Or press Ctrl+R to search and execute commands from the history.

## Close a frozen window/application
Execute the command and click on the frozen window.

```[xkill](/man/xkill)```

Or find the process id of an application and kill it.

```[ps](/man/ps) ax | [grep](/man/grep) firefox```
```[processID] ?? S 0:00.22 firefox```
```[kill](/man/kill) [processID]```

## Tab Completion
This might save you a lot of time. If you e.g. want to delete a file with a very long name you can type the first few characters of the name and press TAB to auto complete the name. If there is more than one possibility and you press TAB twice, you get a list of all possibilities.

## Temporary aliases
Save yourself time and create aliases for your most used commands. Aliases are like custom shortcuts.

```alias [name]="[command]"```

Example: Find out your external IP.

```alias publicip="[curl](/man/curl) ifconfig.me"```

## Permanent aliases
Use aliases between sessions or even distros.

Find out what shell you have: 
```[echo](/man/echo) $0```

Bash
```[vim](/man/vim) ~/.bashrc```

ZSH
```[vim](/man/vim) ~/.zshrc```

Fish
```[vim](/man/vim) ~/.config/fish/config.fish```

Find a place in the file, where you want to keep the aliases. Usually you find them at the end of the file.

```alias h="[history](/man/history)"```

## Chain commands
Automatically execute several commands in a row. Regardless of whether one of the commands fails:

```command1 ; command2 ; command3```

Separated by double ampersands, the next command is executed only if the previous one was executed successfully.

```command1 && command2```

Separated by double pipes, the next command is executed only if the previous one failed.

```command1 || command2```

## Command syntax
To find out the syntax of a command, it is best to check the manual page:

```[man](/man/man) [command]```

If there is no man page on your system, which hardly ever happens, you can check if the command has a help page in the most common way:

```[command] --help```

A very useful tool that gives you general examples of how to use commands is TLDR.

```[tldr](/man/tldr) [command]```

## Cursor navigation

|    |  |
|------------|--------|
| **ctrl + u** | Clear everything before the cursor |
| **ctrl + a** | To beginning of line |
| **ctrl + e** | To end of line |
| **ctrl + f** | Forward one character |
| **ctrl + b** | Back one character |
| **ctrl + w** | Cut last word |
| **ctrl + k** | Clear everything after cursor |
| **ctrl + _** | Undo |
| **meta + f** | Forward one word |
| **meta + b** | Back one word |

These are for the default emacs mode.
There is also a [vim](/man/vim) mode:

```bindkey -v```

## Redirection
You can redirect standard input, output and error by adding these sequences after a command.

|        |                                                                                                                    |
|--------|--------------------------------------------------------------------------------------------------------------------|
| **>**  | send output to file (overwriting and destroying whatever is in the file already)                                   |
| | `[echo](/man/echo) "Write output to file" > example.txt`                                                       |
| **>>** | append output to file                                                                                              |
| | `[echo](/man/echo) "Append this to file" >> example.txt`                                                       |
| **<**  | take input from file                                                                                               |
| | `[cowsay](/man/cowsay) < example.txt`                                                                          |
| **2>** | send error messages to file (overwriting). (This means that errors can be directed separately from normal output.) |
| | `[rm](/man/rm) -vf folder1 file1 > out.txt 2> err.txt` |
| **2>&1** | redirect standard error (stderr) to standard output (stdout) so both can be piped to another command |
| | `do_something 2>&1 \| [tee](/man/tee) output.log` |

## Special characters in commands
Shell special characters are interpreted by the shell as soon as it is given the command. For example, if you type ls *.bak, the shell translates *.bak to the list of all files in the current folder whose names end in .bak. The ls command never sees the asterisk. So if you want to search for files which actually have an asterisk in their names, you have to escape the asterisk to stop the shell from interpreting it.

|          |                                                                                                                             |
|----------|----------------------------------------------------------------------------------------------------------------------------------------|
| **\\**   | escapes itself and other specials                                                                                                      |
| **\***   | stands for anything (including nothing)                                                                                                |
|          | `[find](/man/find) ex*.txt`                                                                                                        |
| **?**    | stands for any single character                                                                                                        |
|          | `[find](/man/find) ex?mple.txt`                                                                                                    |
| **[]**   | encloses patterns for matching a single character                                                                                      |
|          | `[find](/man/find) ex[abc]mple.txt`                                                                                                |
| **()**   | runs the contents of the parentheses in a sub-shell                                                                                    |
|          | `[pwd](/man/pwd) && ([cd](/man/cd) /etc) && [pwd](/man/pwd)`                                                                       |
| **;**    | terminates a command pipeline - use it to separate commands on a single line                                                           |
|          | `[echo](/man/echo) Hi ; [uname](/man/uname)`                                                                                       |
| **''**   | The contents of the single quotes are passed to the command without any interpretation.                                                |
|          | `[find](/man/find) '(echo abc)'*`                                                                                                  |
| **``**   | The contents of the backquotes are run as a command and its output is used as part of this command                                     |
|          | `[echo](/man/echo) \`[uname](/man/uname)\``                                                                                       |
| **""**   | The contents of the quotes are treated as one argument; any specials inside the quotes, except for $ and \`\`, are left uninterpreted. |
|          | `[cd](/man/cd) "untitled folder"`                                                                                                  |
| **\|**   | Pipes allow you to send the output of a command to another command.                                                                    |
|          | `[fortune](/man/fortune) \| [cowsay](/man/cowsay)`                                                                                 |
| **&**    | Run a command in the background.                                                                                                       |
|          | `[cowsay](/man/cowsay) &`                                                                                                          |
| **&&**   | Only execute the second command if the first one was successful.                                                                       |
|          | `[ping](/man/ping) localhost -c 1 && [cowsay](/man/cowsay) great`                                                                  |
| **\|\|** | Only execute the second command if the first one was unsuccessful.                                                                     |
|          | `[ping](/man/ping) "not.reachable" -c 1 \|\| [cowsay](/man/cowsay) sorry`                                                          |
| **>>**   | These symbols are used for redirection.                                                                                                |
| **!!**   | Repeat the last command                                                                                                                |
|          | `[sudo](/man/sudo) !!`                                                                                                             |
| **!***   | Change the command, keep all arguments                                                                                                 |
|          | `[tail](/man/tail) !*`                                                                                                             |
| **^**    | Quick history substitution, changing one string to another.                                                                            |
|          | `^png^xcf^`                                                                                                                        |
| **#**    | Turns the line into a comment; the line is not processed in any way.                                                                   |
|          | `# hint text`                                                                                                                      |

Don't confuse shell special characters with special characters in regular expressions. Regular expressions must be protected from the shell by enclosing them in single quotes.

## View file permissions

```[ls](/man/ls) -l [file]```

| Position | Meaning |
|----------|---------|
| 1 | File type: '-' for a regular file, 'd' for a directory, 'l' for a symbolic link. |
| 2-4 | Owner permissions (rwx) |
| 5-7 | Group permissions (rwx) |
| 8-10 | Other permissions (rwx) |

Example: `-rwxr--r--` means the owner has read, write and execute permissions, but the group and others have only read permissions.

## Modify file permissions

```[chmod](/man/chmod) [modification] [file]```

Example: Give the group read and write access to the test.txt file.

```[chmod](/man/chmod) g+rw test.txt```

Permission groups:

|       |  |
|-------|---------|
| **u** | Owner |
| **g** | Group |
| **o** | Other |

Permission types:

|       |  |
|-------|---------|
| **r** | Read |
| **w** | Write |
| **x** | Execute |

Operators for the modification command are **+** (plus) and **-** (minus).

## Set file permissions via octal notation
Example: Give the owner read and write permission, the group read permission and no permission to other.

```[chmod](/man/chmod) 640 test.txt```

The first number represents the **owner** permissions, the second the **group** permissions, and the last number the permissions for all other users. Each octal digit is the sum of the enabled read (4), write (2), and execute (1) permission bits.

| Permission | Value |
|------------|--------|
| r | 4 |
| w | 2 |
| x | 1 |

## Running commands in the background
If a command is taking a long time, you can suspend it with **Ctrl+Z** and then resume it in the background.

```[bg](/man/bg)```

To bring a background job back to the foreground:

```[fg](/man/fg)```

To list all background jobs in the current session:

```[jobs](/man/jobs)```

If you want a command to keep running even after you log out, use nohup.

```[nohup](/man/nohup) [command] &```

For long-running tasks or managing multiple terminal sessions, use tmux. It lets you detach and reattach sessions, so your work survives disconnects.

```[tmux](/man/tmux) new -s mysession```

Detach from a session with **Ctrl+B** then **D**. Reattach later with:

```[tmux](/man/tmux) attach -t mysession```

## Scheduling tasks with cron
Edit your user's crontab to schedule recurring tasks.

```[crontab](/man/crontab) -e```

Each line in the crontab follows a five-field format:

| Field | Value |
|-------|-------|
| Minute | 0 - 59 |
| Hour | 0 - 23 |
| Day of month | 1 - 31 |
| Month | 1 - 12 |
| Day of week | 0 - 7 (0 and 7 are Sunday) |

Example: Run a backup script every day at 2 AM.

```0 2 * * * /home/user/backup.sh```
