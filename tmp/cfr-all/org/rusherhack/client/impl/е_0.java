/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.ƀ;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;

/*
 * Renamed from org.rusherhack.client.impl.е
 */
public final class е_0
extends ModuleCommand {
    public final /* synthetic */ ƀ λ;

    public е_0(ƀ ƀ2, IModule iFeature) {
        е_0 е_02 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = е_02;
        ((е_0)iFeature).λ = ƀ2;
        super((IModule)iFeature2);
    }

    @CommandExecutor(subCommand={"reset"})
    private String ǘ() {
        String string = ":$$a+-\"=\b";
        ƀ.reset();
        return PlayerMessage.$((String)((Object)this.λ));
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

