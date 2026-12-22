# TAGLINE

Convert OVF and VMX machines to libvirt guests

# TLDR

Convert an **OVA** archive and start the guest

```virt-convert [path/to/vm.ova]```

Convert an extracted machine and use **qcow2** disks

```virt-convert [path/to/directory] --disk-format qcow2```

**Copy** the disks without converting them

```virt-convert [path/to/vm.vmx] --disk-format none --destination [path/to/directory]```

Print the generated **XML** only

```virt-convert [path/to/vm.vmx] --print-xml```

# SYNOPSIS

**virt-convert** _input_ [_options_]

# PARAMETERS

**--connect** _uri_
> Connect to a non-default hypervisor.

**-i**, **--input-format** _format_
> Force the input format: **vmx** or **ovf**.

**-D**, **--disk-format** _format_
> Output disk format. Defaults to **raw**, and **none** copies the disks unchanged.

**--destination** _directory_
> Directory for the converted disk images.

**--noautoconsole**
> Do not connect to the guest console automatically.

**--print-xml**
> Print the libvirt XML without converting disks or starting the guest.

**--dry-run**
> Go through the process without writing any files.

**-q**, **--quiet**
> Avoid verbose output.

**-d**, **--debug**
> Print debugging information.

# DESCRIPTION

**virt-convert** converts VMX or OVF virtual machines to native libvirt XML and can convert the disk format at the same time. The input can be a **.vmx** or **.ovf** file, a directory containing one, or an archive such as **.zip**, **.tar.gz** or **.ova**.

Disk images are converted with **qemu-img** and written to a new location, by default usually **/var/lib/libvirt/images**. The original images are not altered.

# CAVEATS

The command was **removed in virt-manager 3.0.0** and is missing from current distributions. The recommended replacement is **virt-v2v**, which also adapts the guest by installing virtio drivers.

# HISTORY

virt-convert was part of the **virt-manager** project alongside **virt-install** and **virt-clone**. The 3.0.0 release of **2020** dropped it in favor of virt-v2v.

# SEE ALSO

[virt-install](/man/virt-install)(1), [virt-manager](/man/virt-manager)(1), [virt-clone](/man/virt-clone)(1), [qemu-img](/man/qemu-img)(1), [virsh](/man/virsh)(1)

# RESOURCES

```[Source code](https://github.com/virt-manager/virt-manager)```

```[Homepage](https://virt-manager.org)```

<!-- verified: 2026-12-22 -->
