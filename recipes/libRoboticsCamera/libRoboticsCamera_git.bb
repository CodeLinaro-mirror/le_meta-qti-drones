inherit autotools pkgconfig

DESCRIPTION = "libRoboticsCamera"
LICENSE = "BSD"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/\
${LICENSE};md5=3775480a712fc46a69647678acb234cb"

PR = "r0"

def get_depends(d):
  if d.getVar('MACHINE', True) == 'apq8096':
    return "qmmf-sdk"
  else:
    return "media rb-camera av-frameworks"

def get_depends_robot(d):
    if d.getVar('DISTRO', True) == 'robot-som':
        return "binder"
    elif d.getVar('DISTRO', True) == 'robot-som-ros':
        return "binder"
    else:
        return "native-frameworks"

DEPENDS = "liblog"
DEPENDS += "libcutils"
DEPENDS += "${@get_depends_robot(d)}"
DEPENDS += "system-core"
DEPENDS += "glib-2.0"
DEPENDS += "${@get_depends(d)}"

CPPFLAGS_append_robot-som += "-I${WORKSPACE}/hardware/qcom/media/libstagefrighthw -I${WORKSPACE}/frameworks/native/include/"
CPPFLAGS_append_robot-som-ros += "-I${WORKSPACE}/hardware/qcom/media/libstagefrighthw -I${WORKSPACE}/frameworks/native/include/"
LDFLAGS_append_robot-som += "-lbinder"
LDFLAGS_append_robot-som-ros += "-lbinder"

def get_oeconf(d):
  if d.getVar('MACHINE', True) == 'apq8096':
    return "--with-camerahal=${WORKSPACE}/camera/lib/QCamera2/HAL3 --with-qmmf_sdk"
  else:
    return "--with-camhal1"

EXTRA_OECONF_append = " --with-sanitized-headers=${STAGING_KERNEL_BUILDDIR}/usr/include"
EXTRA_OECONF += "${@get_oeconf(d)}"

FILESPATH =+ "${WORKSPACE}:"
SRC_URI   = "file://vendor/qcom/opensource/libroboticscamera/"
 
SRCREV = "${AUTOREV}"
S      = "${WORKDIR}/vendor/qcom/opensource/libroboticscamera/"

PACKAGES = "lib-robotics-camera"
PACKAGES += "lib-robotics-camera-dev"
PACKAGES += "lib-robotics-camera-dbg"

FILES_lib-robotics-camera-dbg    = "${libdir}/.debug/libcamera.*"
FILES_lib-robotics-camera        = "${libdir}/libcamera.so.* ${bindir}/*"
FILES_lib-robotics-camera-dev    = "${libdir}/libcamera.* ${libdir}/libcamera.la ${includedir}"
