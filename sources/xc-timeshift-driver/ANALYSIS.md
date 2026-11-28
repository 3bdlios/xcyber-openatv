# Supplied demux module static analysis

ELF64 little-endian AArch64 ET_REL Linux module, unstripped. Build ID: 2c8187e2d73d6d1c204730641bde861ffc34f656. Compiler: Debian clang 14.0.6. vermagic: 5.15.196 SMP preempt mod_unload modversions aarch64.

Symbols, strings, sections and DWARF were inspected with readelf and strings. Trick-play logging is present. All 156 shared symbol CRCs match the previously distributed module. Additional strscpy CRC dd64e639 matches the configured XC kernel. All 13 checked source-file MD5 entries from DWARF match the accompanying snapshot. The current local compiled binary differs, so binary identity to it is not claimed.

Process PIE/RELRO/stack policy does not apply to this relocatable kernel module. No target binary was executed. Runtime playback was not independently tested during publication.
