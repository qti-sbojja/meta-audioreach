SUMMARY = "Audioroute for AudioReach"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${UNPACKDIR}/${PN}-${PV}/LICENSE;md5=ef516c5438f1b599326a5e207572f477"

SRCREV = "8e56ff590b552c661a49fd7a2c56dafb6c0a05b2"
PV = "0.0+git"
SRC_URI = "git://github.com/AudioReach/audioreach-audio-utils.git;protocol=https;branch=main"

S = "${UNPACKDIR}/${PN}-${PV}/audio-route"

inherit autotools pkgconfig

DEPENDS = "glib-2.0 tinyalsa expat"

SOLIBS = ".so*"
FILES_SOLIBSDEV = ""
INSANE_SKIP:${PN} = "dev-so"
RDEPENDS:${PN} += "tinyalsa expat"
