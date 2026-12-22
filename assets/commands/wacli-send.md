# TAGLINE

Send WhatsApp messages from the terminal

# TLDR

Send a **text** message

```wacli send text --to [recipient] --message "[text]"```

Send a **file** with a caption

```wacli send file --to [recipient] --file [path/to/file] --caption "[text]"```

Send a **voice** note

```wacli send voice --to [recipient] --file [path/to/audio.ogg]```

**Reply** to a message

```wacli send text --to [recipient] --message "[text]" --reply-to [message_id]```

**React** to a message

```wacli send react --to [recipient] --id [message_id] --reaction "[emoji]"```

Send a **location**

```wacli send location --to [recipient] --latitude [52.52] --longitude [13.405] --name "[place]"```

Create a **poll**

```wacli send poll --to [recipient] --question "[question]" --option "[option1]" --option "[option2]"```

Post a **status**

```wacli send status --message "[text]" --background-color "[#008888]"```

# SYNOPSIS

**wacli send** _type_ **--to** _recipient_ [_options_]

# PARAMETERS

**--to** _recipient_
> Phone number, JID, or synced contact, group or chat name.

**--message** _text_
> Text to send.

**--message-escapes**
> Interpret sequences such as \n in the message.

**--file** _path_
> File to send.

**--caption** _text_
> Caption for a file.

**--pick** _n_
> Choose a match when a name is ambiguous, for use in scripts.

**--reply-to** _id_
> Quote the message with this ID.

**--mention** _user_
> Mention a user in a text message. Can be repeated.

**--no-preview**
> Do not fetch a link preview.

**--ephemeral**
> Send as a disappearing message.

**--post-send-wait** _duration_
> Time to stay connected after sending.

# SUBCOMMANDS

**text**, **file**, **sticker**, **voice**
> Send a message or media.

**location**, **contact**, **poll**
> Send structured content.

**react**
> React to a message. An empty reaction removes it.

**select**
> Answer a message that offers buttons or a list.

**status**
> Post a status update.

# DESCRIPTION

**wacli send** sends messages through a WhatsApp account that has been linked to **wacli**. When **wacli sync --follow** is running for the same store, sending is delegated to that process instead of opening a second session.

# CAVEATS

Requires authentication with **wacli auth** and a live connection. The message **Sent to** means that WhatsApp accepted the message, not that it was delivered. Only messages in the local store can be quoted, so run **wacli sync** first. The tool uses the unofficial WhatsApp Web protocol, and sending in quick succession puts the account at **risk** of being limited.

# INSTALL

```aur: yay -S wacli```

<!-- packages: 2026-07-22 -->

# SEE ALSO

[wacli](/man/wacli)(1), [wacli-messages-list](/man/wacli-messages-list)(1), [wacli-messages-search](/man/wacli-messages-search)(1)

# RESOURCES

```[Source code](https://github.com/openclaw/wacli)```

```[Homepage](https://wacli.sh)```

```[Documentation](https://wacli.sh/send.html)```

<!-- verified: 2026-12-22 -->
