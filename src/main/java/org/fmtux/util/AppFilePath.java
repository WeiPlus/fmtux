package org.fmtux.util;

import java.nio.file.Path;
import java.nio.file.Paths;

public class AppFilePath {
    public static Path getGlobalConfigFile() {
        Path base;
        String os = System.getProperty("os.name").toLowerCase();
        if (os.startsWith("win")) {
            base = Paths.get(System.getenv("APPDATA"));
        } else {
            base = Paths.get(System.getProperty("user.home"), ".config");
        }
        return base.resolve("fmtux").resolve("fmtux.toml");
    }

}
