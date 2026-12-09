/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_309
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_309;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.client.impl.ĸ;
import org.rusherhack.client.impl.ƍ;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.ValidationException;

public final class Ʊ
extends Command {
    private static final long b = 127621254780529L;
    private static final Map g = new HashMap(13);

    @CommandExecutor
    private String Ƴ() {
        long l = b ^ 0x7EE3F54F5209L;
        String string = ĸ.ʇ();
        if (Globals.mc.field_1687 == null || Globals.mc.field_1724 == null) {
            throw new ValidationException(CommandException.$("c}O2WgIfp_2S|u[_2N}gIwfR{I2Y}W[|^<"));
        }
        class_309 class_3092 = Globals.mc.field_1774;
        ƍ ƍ2 = ƍ.Ǵ;
        class_309.method_1455((String)ƍ.Ƚ());
        long cfr_ignored_0 = 0x19D19EE1E6CD828L ^ l;
        return ԡ.Ǥ("Z(\\=QxV7Z*Q+,ZxV4\\(W7T*Q");
    }

    public Ʊ() {
        Ʊ ʊ2 = this;
        Ʊ ʊ3 = ʊ2;
        super(ԡ.Ǥ(";Z7G<F"), CommandException.$("y}JkkUgH2YgH`_|N2Y}U`^afU2C}O`qV{JpUsHv"));
        String[] stringArray = new String[3];
        stringArray[5 >> 3] = ԡ.Ǥ("E7F");
        stringArray[5 >> 2] = CommandException.$("J}I{N{U|");
        stringArray[2] = ԡ.Ǥ("V7Z*Q1[9A=F");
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

