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
import org.rusherhack.client.impl.Á;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.utils.Pair;

public final class ʚ
extends Command {
    private static final long b = 124270294168741L;
    private static final Map g = new HashMap(13);

    public ʚ() {
        super(Á.Ӿ(")83>!."), Pair.$("}'N/E-ZhD'M=E-\t<F/N$LhG']!O!J)]!F&Z"));
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"module"})
    public String в(Module globals) {
        long l = b ^ 0x4596851DE321L;
        String string = º.ɖ();
        ʚ ʚ2 = globals2;
        Globals globals2 = globals;
        globals = ʚ2;
        Globals globals3 = globals2;
        Globals globals4 = globals3;
        Globals globals5 = globals3;
        Module.setNotify((!Module.shouldNotify() ? 4 ^ 5 : 0) != 0);
        long cfr_ignored_0 = 0x19E1EAA99551E1DEL ^ l;
        String string2 = Á.Ӿ("r4wb$`$g9(#.1.4&#.8)$");
        Object[] objectArray = new Object[2];
        Object[] objectArray2 = objectArray;
        (5 >> 3)[globals2] = Module.shouldNotify() ? Pair.$("l&H*E-M") : Á.Ӿ(">46%;\"3");
        (5 >> 2)[globals2] = Module.getName();
        Object[] objectArray3 = objectArray;
        return String.format((String)objectArray, objectArray3);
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

