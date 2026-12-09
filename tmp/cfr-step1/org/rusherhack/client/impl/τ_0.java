/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.impl.º;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.utils.Version;

/*
 * Renamed from org.rusherhack.client.impl.τ
 */
public final class τ_0
extends Command {
    private static final Map g = new HashMap(13);

    public τ_0() {
        super(Version.$("\t\n\f"), Animation.$("6rzxBknqi=\r{B|Bp\ryq=sBi\nxB[|hx.ti"));
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"module"})
    public String ӫ(Module globals) {
        String string = º.ɖ();
        τ_0 τ_02 = globals2;
        Globals globals2 = globals;
        globals = τ_02;
        Globals globals3 = globals2;
        Globals globals4 = globals3;
        Globals globals5 = globals3;
        Module.setDrawn(!Module.isDrawn() ? 3 >> 1 : false);
        Globals globals6 = globals2;
        String string2 = Module.getName();
        return "Set visibility of " + (String)((Object)globals2) + " to " + ((!Module.isDrawn() ? 4 ^ 5 : 0) != 0);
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

