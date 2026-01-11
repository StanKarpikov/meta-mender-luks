SUMMARY          = "mender-luks /init script"
LICENSE          = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://mender-luks-init.sh"

FILES:${PN} = " \
  /init         \
  /dev          \
"

RDEPENDS:${PN} = " \
  ${@bb.utils.contains('DISTRO_FEATURES', 'busybox', '', 'bash', d)} \
  ${@bb.utils.contains('DISTRO_FEATURES', 'busybox', 'busybox', 'coreutils', d)} \
  cryptsetup       \
  kmod             \
  ${@bb.utils.contains('DISTRO_FEATURES', 'busybox', '', 'util-linux', d)} \
"

RECOMMENDS_${PN} = "    \
  kernel-module-tpm-crb \
  kernel-module-tpm-tis \
"

inherit bitbake-variable-substitution

do_install () {
  install -m 0755 ${WORKDIR}/mender-luks-init.sh ${D}/init
}
