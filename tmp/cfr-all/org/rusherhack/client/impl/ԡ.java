/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.ɹ;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;

public final class ԡ
extends ModuleCommand {
    public final /* synthetic */ ɹ Ԣ;
    private static final Map o = new HashMap(13);

    @CommandExecutor(subCommand={"coordinates", "coords", "position"})
    @CommandExecutor$Argument(value={"x", "y", "z"})
    public String ȁ(double d2, double d3, double d4) {
        ԡ ԡ2 = this;
        return ԡ.ɚ(d2, d4);
    }

    @CommandExecutor(subCommand={"coordinates", "coords", "position"})
    @CommandExecutor$Argument(value={"x", "z"})
    public String ɚ(double d2, double d3) {
        double d4;
        double d5;
        ԡ ԡ2 = this;
        ԡ2.Ԣ.ͱ = d5 = d2;
        ԡ2.Ԣ.a = d4 = d3;
        double d6 = d3;
        double d7 = d5;
        return "Coordinates set to " + d7 + ", " + d6;
    }

    public ԡ(ɹ ɹ2, IModule iFeature) {
        ԡ ԡ2 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = ԡ2;
        ((ԡ)iFeature).Ԣ = ɹ2;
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

