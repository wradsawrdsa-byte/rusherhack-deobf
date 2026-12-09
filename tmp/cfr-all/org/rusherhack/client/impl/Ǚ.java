/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.impl.Ɖ;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;

public final class Ǚ
extends AbstractCommand {
    private static final Map d = new HashMap(13);

    @CommandExecutor
    private String Ќ() {
        return BindManagerBase.$("6[501Z");
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"arg"})
    private String ь(String object) {
        Ǚ ǚ = object2;
        Object object2 = object;
        object = ǚ;
        return "it works: " + (String)object2;
    }

    public Ǚ(Ɖ ɖ, String string, String object) {
        Ǚ ǚ = object2;
        Object object2 = object;
        object = ǚ;
        ((AbstractCommand)object)(string, (String)object2);
    }

    private static String b(byte[] byArray) {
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

