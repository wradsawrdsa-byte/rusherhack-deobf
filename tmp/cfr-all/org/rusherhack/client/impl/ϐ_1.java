/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_329
 *  net.minecraft.class_338
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_329;
import net.minecraft.class_338;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.ui.window.view.RichTextView;
import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.client.impl.Ȉ;
import org.rusherhack.client.impl.ͺ;
import org.rusherhack.client.impl.ϓ;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ϐ
 */
public final class ϐ_1
extends Command {
    private static final long b = 11970116274165L;
    private static final Map g = new HashMap(13);

    @CommandExecutor
    private String Ѳ() {
        long l = b ^ 0xB89B1D2A4F5L;
        Setting[] settingArray = Ȉ.ն();
        if (Globals.mc.field_1755 instanceof ͺ) {
            ϓ ϓ2 = ϓ.ƹ;
            RichTextView richTextView = ϓ.ǝ();
            RichTextView.clear();
            long cfr_ignored_0 = 0x148801C900617ACFL ^ l;
            return Animation.$("^xoyB~\rsrx");
        }
        class_329 class_3292 = Globals.mc.field_1705;
        class_338 class_3382 = class_329.method_1743();
        class_338.method_1808((boolean)(5 >> 3));
        long cfr_ignored_1 = 0x20BA28C226DB6908L ^ l;
        return ɭ.ȭ("Ssu~bzt?swqk");
    }

    public ϐ_1() {
        Setting[] settingArray = Ȉ.ն();
        ϐ_1 ϐ_12 = this;
        super(ɭ.ȭ("||zqm"), Animation.$("^xoB~\n|=s=r\fn\rq=\rhmi"));
        String[] stringArray = new String[3];
        stringArray[2 & 5] = ɭ.ȭ("||m");
        stringArray[4 ^ 5] = Animation.$("q");
        stringArray[2] = ɭ.ȭ("||zqq");
        AbstractCommand.addAliases(stringArray);
        ϐ_1 ϐ_13 = ϐ_12;
        if (ϐ_13 == null) {
            Setting.Ǭ(false);
        }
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

