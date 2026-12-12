package org.fmtux.util;

public class GetOS {
    public static String getOsName() {
        return System.getProperty("os.name");
    }
    public static boolean isWindows() {
        return getOsName().toLowerCase().startsWith("win");
    }

    public static boolean isMacOS() {
        return getOsName().toLowerCase().startsWith("mac");
    }

    public static boolean isLinux() {
        return getOsName().toLowerCase().startsWith("linux");
    }
}
