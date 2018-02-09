#Include the robot settings

IMAGE_INSTALL += "lib-robotics-camera"
IMAGE_INSTALL += "lib-robotics-camera-dev"
#these 3 lines below is to add curl
IMAGE_INSTALL += "nettle"
IMAGE_INSTALL += "gnutls"
IMAGE_INSTALL += "curl"
IMAGE_INSTALL += "libwebp"
#ROS
IMAGE_INSTALL += "${@base_contains('DISTRO_FEATURES', 'ROS', 'packagegroup-ros-qti', '', d)}"
IMAGE_INSTALL += "${@base_contains('DISTRO_FEATURES', 'ROS', 'ros-tests', '', d)}"
