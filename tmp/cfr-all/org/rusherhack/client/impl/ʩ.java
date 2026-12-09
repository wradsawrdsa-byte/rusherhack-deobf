/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.ȩ;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeature;

public final class ʩ
extends ModuleCommand {
    public final /* synthetic */ ȩ ͻ;

    @Override
    public boolean isHidden() {
        return (3 ^ 3) != 0;
    }

    @CommandExecutor(subCommand={"reload"})
    public String Ϫ() {
        String string = "*# .+*+o<?.\"\"*=o)&#*";
        ʩ ʩ2 = this;
        ʩ ʩ3 = ʩ2;
        ȩ ȩ2 = ʩ2.ͻ;
        ȩ.ɮ((3 ^ 3) != 0);
        ȩ ȩ3 = ((ʩ)((Object)ȩ2)).ͻ;
        ȩ.Γ();
        return StringCapture.$((String)((Object)ȩ3));
    }

    public ʩ(ȩ ȩ2, IModule iFeature) {
        ʩ ʩ2 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = ʩ2;
        ((ʩ)iFeature).ͻ = ȩ2;
        super((IModule)iFeature2);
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

