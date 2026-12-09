/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.TextHudElementImpl7;
import org.rusherhack.client.impl.member_01F5005F0030;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;

public final class Module_9862F5
extends ModuleCommand {
    public Module_9862F5(TextHudElementImpl7 TextHudElementImpl7, IModule iFeature) {
        Module_9862F5 Module_9862F5_x = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = Module_9862F5_x;
        super((IModule)iFeature2);
    }

    @CommandExecutor(subCommand={"reload"})
    private String C_0104() {
        member_01F5005F0030 local_01F5005F00300032 = member_01F5005F0030.C_02B3;
        member_01F5005F0030.Rusherhack$14();
        return ItemUtils.$("dZWBlockListSetting$4");
    }

    private static String d(byte[] byArray) {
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

