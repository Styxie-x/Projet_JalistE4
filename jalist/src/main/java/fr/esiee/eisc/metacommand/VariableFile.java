package fr.esiee.eisc.metacommand;

import fr.esiee.eisc.data.IntValue;
import fr.esiee.eisc.data.ListValue;
import fr.esiee.eisc.data.StringValue;
import fr.esiee.eisc.data.Value;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Map;
import java.util.Properties;

final class VariableFile {

    private static final String FORMAT = "jalist.version";

    private VariableFile() {
    }

    static Path path(String arg) {
        if (arg == null || arg.isBlank()) {
            throw new IllegalArgumentException("Expected a filename");
        }
        String filename = arg.strip();
        if (filename.length() >= 2 && filename.startsWith("\"") && filename.endsWith("\"")) {
            filename = filename.substring(1, filename.length() - 1);
        }
        if (filename.isEmpty()) {
            throw new IllegalArgumentException("Expected a filename");
        }
        return Path.of(filename).toAbsolutePath().normalize();
    }

    static void save(Path path, Map<String, Value> variables) throws IOException {
        Properties data = new Properties();
        data.setProperty(FORMAT, "1");
        for (String name : variables.keySet()) {
            store(data, encodeName(name), variables.get(name));
        }
        if (path.getParent() == null) {
            throw new IOException("Expected a file");
        }
        Path temp = Files.createTempFile(path.getParent(), ".jalist-", ".tmp");
        try {
            try (BufferedWriter writer = Files.newBufferedWriter(temp)) {
                data.store(writer, "JaList variables");
            }
            Files.move(temp, path, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    private static void store(Properties data, String name, Value val) {
        if (val instanceof IntValue number) {
            data.setProperty(name, "int");
            data.setProperty(name + ".value", Integer.toString(number.getVal()));
        } else if (val instanceof StringValue str) {
            data.setProperty(name, "string");
            data.setProperty(name + ".value", str.getVal());
        } else if (val instanceof ListValue list) {
            data.setProperty(name, "list");
            data.setProperty(name + ".size", Integer.toString(list.getVal().size()));
            for (int i = 0; i < list.getVal().size(); i++) {
                data.setProperty(name + "." + i, list.getVal().get(i));
            }
        }
    }

    private static String encodeName(String name) {
        return name.replace("%", "%25").replace(".", "%2E");
    }

}
