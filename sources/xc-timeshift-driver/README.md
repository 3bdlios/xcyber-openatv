# XC timeshift demux module source snapshot

This source snapshot accompanies the exact aml_hardware_dmx.ko supplied by the user's timeshift repair script. It was read from the local trick-play module build directory; no OpenBH repository or files were modified. The published binary differs from the current local module binary, so no binary identity is claimed. Instead, source file MD5 entries embedded in its DWARF line tables were checked against this snapshot (see source-checks.json); all checked files matched.

Binary SHA256: `30cad7d897eedb7151d4067c2b4a003cea92744002b70d126d1373b4aca4ccf4`.
Kernel ABI: `5.15.196 SMP preempt mod_unload modversions aarch64`.
Compiler recorded by the binary: Debian clang 14.0.6.
Build from an already configured matching XC kernel output tree using the kernel external-module workflow (`make -C "$KERNEL_OUT" M="$PWD/drivers" ARCH=arm64 LLVM=1 modules`). The configured kernel tree, matching Module.symvers, toolchain and external Amlogic include paths remain prerequisites; this archive is not a standalone kernel build.

The OpenATV recipe intentionally installs the supplied, checksum-verified module rather than claiming a fresh source rebuild. All existing kernel image, DTB, tuner modules and firmware remain unchanged. Hardware behavior of this publication has not been independently retested during packaging.
