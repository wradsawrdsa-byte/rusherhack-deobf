/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Either
 *  net.minecraft.class_1959
 *  net.minecraft.class_2338
 *  net.minecraft.class_2960
 *  net.minecraft.class_5321
 *  net.minecraft.class_638
 *  net.minecraft.class_6880
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import com.mojang.datafixers.util.Either;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.class_1959;
import net.minecraft.class_2338;
import net.minecraft.class_2960;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.utils.StringUtils;

public final class Ϲ
extends TextHudElement {
    private static final Map p = new HashMap(13);

    @Override
    public String getText() {
        class_638 class_6382 = Globals.mc.field_1687;
        class_746 class_7462 = Globals.mc.field_1724;
        class_6880 class_68802 = class_638.method_23753((class_2338)class_746.method_24515());
        Either either = class_6880.method_40229();
        Function<class_1959, String> function = class_19592 -> "[unregistered " + String.valueOf(class_19592) + "]";
        String string = (String)Either.map(class_53212 -> {
            class_5321 class_53213 = class_53212;
            class_2960 class_29602 = class_5321.method_29177();
            return class_2960.toString();
        }, function);
        return StringUtils.toTitleCase(String.split(ż_0.ġ("="))[4 ^ 5]);
    }

    public Ϲ() {
        Ϲ ϲ = this;
        Ϲ ϲ2 = ϲ;
        super(ż_0.ġ("E<h8b"));
        HudElement.setDescription(BindManagerBase.$("'[ -'[6'[2#'\tb1[!0\t'6;[+"));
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

