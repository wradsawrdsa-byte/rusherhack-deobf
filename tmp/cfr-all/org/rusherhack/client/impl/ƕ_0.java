/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_310
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_310;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;

/*
 * Renamed from org.rusherhack.client.impl.Ƕ
 */
public final class ƕ_0
extends Command {
    private static final Map g = new HashMap(13);

    @CommandExecutor
    public String Ⱦ() {
        class_310 class_3102 = Globals.mc;
        class_310.method_1592();
        return BindManagerBase.$("-2,");
    }

    public ƕ_0() {
        ƕ_0 ƕ_02 = this;
        ƕ_0 ƕ_03 = ƕ_02;
        super(DrawMode.$("woqs`hsi"), BindManagerBase.$("(62[6'[!+,"));
        String[] stringArray = new String[3];
        stringArray[2 & 5] = DrawMode.$("wskw");
        stringArray[4 ^ 5] = BindManagerBase.$(",");
        stringArray[2] = DrawMode.$("ams");
        AbstractCommand.addAliases(stringArray);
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

