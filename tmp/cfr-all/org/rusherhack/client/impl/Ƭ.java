/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.Ů;
import org.rusherhack.client.impl.ǵ_0;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;

public final class Ƭ
extends ModuleCommand {
    public Ƭ(Ů ů, IModule iFeature) {
        Ƭ ƭ = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = ƭ;
        super((IModule)iFeature2);
    }

    @CommandExecutor(subCommand={"reload"})
    private String Ą() {
        ǵ_0 ǵ_02 = ǵ_0.ʳ;
        ǵ_0.Ү();
        return ItemUtils.$("dZWS");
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

