SUMMARY = "Boot-time selection of native X11 or Weston"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"
SRC_URI = "file://opentina-display-session file://opentina-display-boot.service \
           file://opentina-x11.service file://opentina-x11 file://wayland-only.conf"
inherit systemd useradd features_check
REQUIRED_DISTRO_FEATURES = "x11 wayland systemd pam"

USERADD_PACKAGES = "${PN}"
USERADD_PARAM:${PN} = "--create-home --user-group --groups video --shell /bin/sh opentina-x11"
SYSTEMD_SERVICE:${PN} = "opentina-display-boot.service opentina-x11.service"
RDEPENDS:${PN} += "xinit xauth dbus xfce4-session pam-plugin-unix pam-plugin-deny"

do_install() {
    install -Dm0755 ${UNPACKDIR}/opentina-display-session ${D}${bindir}/opentina-display-session
    install -Dm0644 ${UNPACKDIR}/opentina-x11 ${D}${sysconfdir}/pam.d/opentina-x11
    for unit in opentina-display-boot.service opentina-x11.service; do
        install -Dm0644 ${UNPACKDIR}/$unit ${D}${systemd_system_unitdir}/$unit
    done
    for unit in weston.service weston.socket opentina-kiosk.service; do
        install -Dm0644 ${UNPACKDIR}/wayland-only.conf ${D}${systemd_system_unitdir}/$unit.d/50-display-session.conf
    done
}
FILES:${PN} += "${systemd_system_unitdir}/*.d"
