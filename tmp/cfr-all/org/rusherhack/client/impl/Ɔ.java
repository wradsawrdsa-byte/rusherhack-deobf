/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_640
 */
package org.rusherhack.client.impl;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_640;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.ȿ;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.utils.MathUtils;

public final class Ɔ
extends TextHudElement {
    private static final Map p = new HashMap(13);

    @Override
    public String getLabel() {
        return MathUtils.$("vpGeCnU");
    }

    @Override
    public String getText() {
        ȿ ȿ2 = ȿ.ѣ;
        Collection<class_640> collection = ȿ.getOnlinePlayers();
        return String.valueOf(Collection.size());
    }

    public Ɔ() {
        Ɔ ɔ = this;
        Ɔ ɔ2 = ɔ;
        super(MathUtils.$("vpGeCnesSrR"));
        HudElement.setDescription(CommandUtils.$("b\"T#U>9I(#T C(SmN+=M,X(S>\"O!H#D"));
    }

    private static String e(byte[] byArray) {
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

