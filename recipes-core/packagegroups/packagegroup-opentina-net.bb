SUMMARY = "OpenTina networking tools"
DESCRIPTION = "Network tools shared by the minimal and HMI images. Kept apart \
from packagegroup-opentina so that a minimal build does not resolve the HMI \
groups (gstreamer1.0-libav needs the commercial licence flag)."
LICENSE = "MIT"

inherit packagegroup

RDEPENDS:${PN} = " \
    iproute2 iproute2-ss iputils ethtool wpa-supplicant iw \
"
