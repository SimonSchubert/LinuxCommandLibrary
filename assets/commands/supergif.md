# TAGLINE

Convert videos to small GIF files

# TLDR

**Convert** a video

```supergif [input.mp4] [output.gif]```

Set the **frame rate** and width

```supergif --fps [20] --width [640] [input.mp4] [output.gif]```

Create a **smaller** file

```supergif --rate [2.5] [input.mp4] [output.gif]```

Keep **finer detail**

```supergif --rate [0.5] [input.mp4] [output.gif]```

# SYNOPSIS

**supergif** [_options_] _input_ _output_

# PARAMETERS

**--rate** _value_
> Tradeoff from 0 to 12. Higher values favor smaller files (default 1).

**--fps** _rate_
> Resample to 1, 2, 4, 5, 10, 20, 25 or 50 frames per second.

**--width** _pixels_
> Resize while keeping the aspect ratio.

# DESCRIPTION

**supergif** is a GIF encoder written in Rust that takes the cost of compressing each pixel into account when it chooses colors. It builds a palette for each scene, reuses the parts of the previous frame that have not changed, and prefers pixel patterns that the LZW compressor can store efficiently. The result is a standard GIF89a file.

The input can be any video that **FFmpeg** decodes. In the project's own benchmarks the files are 26 to 32 percent smaller than those of gifski, FFmpeg and gifsicle at comparable quality.

# CAVEATS

The whole clip is held in **memory** while encoding, so it is meant for short clips. 30 frames per second are not available, because GIF delays are counted in hundredths of a second. High **--rate** values can cause loss of detail and motion trails. Python 3.11 or newer and FFmpeg are required.

# INSTALL

```brew: brew install jordanful/tap/supergif```

<!-- packages: 2026-12-22 -->

# SEE ALSO

[ffmpeg](/man/ffmpeg)(1), [gifsicle](/man/gifsicle)(1), [convert](/man/convert)(1)

# RESOURCES

```[Source code](https://github.com/jordanful/supergif)```

```[Documentation](https://github.com/jordanful/supergif/blob/HEAD/GUIDE.md)```

<!-- verified: 2026-12-22 -->
