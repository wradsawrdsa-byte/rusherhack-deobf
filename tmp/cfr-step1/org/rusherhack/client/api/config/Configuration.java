/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.config;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.client.impl.Á;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.serialize.ISerializable;

public abstract class Configuration
implements INamed {
    private final String Ԋ;
    public final ILogger logger;
    public static final Path CONFIG_DIRECTORY;
    public int loadPriority;
    private final File ɏ;
    private static final Map g;

    public int getLoadPriority() {
        return this.loadPriority;
    }

    public void setLoadPriority(int n) {
        int n2;
        int n3 = n;
        Configuration configuration = this;
        configuration.loadPriority = n2 = n3;
    }

    static {
        g = new HashMap(13);
        CONFIG_DIRECTORY = RusherHackAPI.getConfigPath();
    }

    public File createTempFile() {
        String[] stringArray = ElementHandlerBase.È();
        Configuration configuration = this;
        try {
            File file;
            Path path = RusherHackAPI.getPath();
            Object object = this = Path.resolve(Á.Ӿ("32*'"));
            Object v2 = null;
            Object object2 = object;
            File file2 = Path.toFile();
            File.mkdirs();
            FileAttribute[] fileAttributeArray = new FileAttribute[3 >> 2];
            String string = ɭ.ȭ(">k}o");
            File file3 = file2;
            Path path2 = Files.createTempFile((Path)object, (String)((Object)file3), string, fileAttributeArray);
            File file4 = file = Path.toFile();
            File.deleteOnExit();
            return file;
        }
        catch (Exception exception) {
            ILogger iLogger = configuration.logger;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[3 >> 2] = exception;
            Object[] objectArray2 = objectArray;
            ILog.warn(Á.Ӿ("&>+2#w38g452&#\"w32*'g4(9!> w!>+2"), objectArray2);
            return null;
        }
    }

    public Configuration(File object) {
        Configuration configuration = object2;
        Object object2 = object;
        object = configuration;
        ((Configuration)object)(((File)object2).getName().split(ɭ.ȭ("L1"))[2 & 5], (File)object2);
    }

    @Override
    public String getName() {
        return this.Ԋ;
    }

    public abstract void write(ISerializable<?> var1);

    public File getFile() {
        return this.ɏ;
    }

    public abstract void read(ISerializable<?> var1);

    public Configuration(String object, File file) {
        Configuration configuration = object2;
        Object object2 = object;
        Object object3 = object = configuration;
        object();
        ((Configuration)object).Ԋ = object2;
        ((Configuration)object3).ɏ = file;
        ((Configuration)object3).logger = RusherHackAPI.createLogger("Config/" + (String)object2);
        String[] stringArray = ElementHandlerBase.È();
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

