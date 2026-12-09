/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.process.IBaritoneProcess
 *  baritone.api.process.PathingCommand
 *  baritone.api.process.PathingCommandType
 */
package org.rusherhack.client.impl;

import baritone.api.process.IBaritoneProcess;
import baritone.api.process.PathingCommand;
import baritone.api.process.PathingCommandType;
import org.rusherhack.core.bind.BindManagerBase;

public final class ź
implements IBaritoneProcess {
    public static boolean ͷ = 5 >> 3;

    public boolean isTemporary() {
        return 3 >> 1;
    }

    public boolean isActive() {
        return ͷ;
    }

    public void onLostControl() {
    }

    public String displayName0() {
        return BindManagerBase.$(".3)\n:0b+.>b+4>(");
    }

    public PathingCommand onTick(boolean bl, boolean bl2) {
        boolean bl3 = bl2;
        ź ź2 = this;
        return new PathingCommand(null, PathingCommandType.REQUEST_PAUSE);
    }

    public double priority() {
        return 69.0;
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

