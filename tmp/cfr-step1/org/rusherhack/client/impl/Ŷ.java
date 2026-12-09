/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.List;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.ę_0;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;

public final class Ŷ
extends Logger {
    public static final SimpleDateFormat ӑ = new SimpleDateFormat(ContextAction.$("a9DKZ\"z\""));

    public Ŷ() {
        ę_0 ę_02;
        Ŷ ŷ = this;
        super(InputBuilder.$("dHWBQ]xFSNQ["));
        List<ILog> list = ((Logger)ŷ).outputs;
        ę_0 ę_03 = ę_02;
        ę_0 ę_04 = ę_02;
        Ŷ ŷ2 = this;
        super((Ŷ)((Object)Path.resolve(ContextAction.$("EN"))), Path.resolve(InputBuilder.$("DHWBQ]XFSNQ[")));
        List.add(џ_0.ˠ);
    }

    private static String c(byte[] byArray) {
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

