SUMMARY = "XC timeshift driver and Enigma2 update coordination"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"
PR = "r0"
PACKAGE_ARCH = "${MACHINE_ARCH}"
ALLOW_EMPTY:${PN} = "1"
RDEPENDS:${PN} = "xc-hardware (>= 5.15.196-r2) enigma2 (>= 8.0.1+git1+b4ac3bd0+b4ac3bd50a-r1.xcyber9)"
RCONFLICTS:${PN} = "xc-timeshift-preview"
RREPLACES:${PN} = "xc-timeshift-preview"
pkg_postinst:${PN}() {
 if [ -z "$D" ] && [ -d /usr/lib/enigma2/python/Plugins/SystemPlugins/XCTimeshiftPreview ]; then
  mkdir -p /var/lib/xc-timeshift-fix
  if [ -e /var/lib/xc-timeshift-fix/XCTimeshiftPreview ]; then
   echo "Old preview backup exists; disable XCTimeshiftPreview before retrying." >&2
   exit 1
  fi
  mv /usr/lib/enigma2/python/Plugins/SystemPlugins/XCTimeshiftPreview /var/lib/xc-timeshift-fix/XCTimeshiftPreview
 fi
 echo "XC timeshift update installed. Restart the receiver to load the demux driver."
}
