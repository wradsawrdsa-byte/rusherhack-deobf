/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.local;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.rusherhack.core.locale.Language;

public final class LocalResources {
    private LocalResources() {
    }

    private static List<String> names() throws IOException {
        List<String> list;
        InputStream inputStream = LocalResources.class.getResourceAsStream("/local-resources/index.txt");
        try {
            if (inputStream == null) {
                throw new FileNotFoundException("Resource index missing");
            }
            list = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8).lines().filter(string -> !string.isBlank()).toList();
        }
        catch (Throwable throwable) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
            }
            throw throwable;
        }
        inputStream.close();
        return list;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void install() {
        Path path = Path.of("rusherhack", new String[0]).toAbsolutePath().normalize();
        try {
            for (String string : LocalResources.names()) {
                Path path2 = path.resolve(string).normalize();
                if (!path2.startsWith(path)) {
                    throw new IOException("Invalid resource path");
                }
                if (Files.exists(path2, new LinkOption[0])) continue;
                Files.createDirectories(path2.getParent(), new FileAttribute[0]);
                InputStream inputStream = LocalResources.class.getResourceAsStream("/local-resources/" + string);
                try {
                    if (inputStream == null) {
                        throw new FileNotFoundException(string);
                    }
                    Files.copy(inputStream, path2, new CopyOption[0]);
                }
                catch (Throwable throwable) {
                    if (inputStream == null) throw throwable;
                    try {
                        inputStream.close();
                        throw throwable;
                    }
                    catch (Throwable throwable2) {
                        throwable.addSuppressed(throwable2);
                    }
                    throw throwable;
                    return;
                }
                inputStream.close();
            }
        }
        catch (IOException iOException) {
            throw new IllegalStateException("Could not install resources", iOException);
        }
    }

    public static String find(String string) throws IOException {
        if (string == null || string.contains("..") || string.contains("\\")) {
            return null;
        }
        for (String string2 : LocalResources.names()) {
            if (!string.endsWith("/" + string2) && !string.endsWith("/" + String.valueOf(Path.of(string2, new String[0]).getFileName()))) continue;
            return string2;
        }
        return null;
    }

    public static void languages(Map map) {
        Language language = new Language(Locale.US);
        LocalResources.loadLanguage(language);
        map.put(language, null);
    }

    public static void loadLanguage(Language language) {
        try {
            InputStream inputStream = LocalResources.class.getResourceAsStream("/local-resources/cache/languages/en-US.lang");
            try {
                if (inputStream == null) {
                    throw new FileNotFoundException("English language resource missing");
                }
                try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));){
                    String string;
                    while ((string = bufferedReader.readLine()) != null) {
                        int n;
                        if (string.isBlank() || string.startsWith("#") || (n = string.indexOf(61)) <= 0) continue;
                        language.add(string.substring(0, n), string.substring(n + 1));
                    }
                }
            }
            catch (Throwable throwable) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    }
                    catch (Throwable throwable2) {
                        throwable.addSuppressed(throwable2);
                    }
                }
                throw throwable;
            }
            inputStream.close();
        }
        catch (IOException iOException) {
            throw new IllegalStateException("Could not read bundled language", iOException);
        }
    }
}

