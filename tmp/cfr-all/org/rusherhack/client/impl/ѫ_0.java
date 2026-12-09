/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_156
 *  net.minecraft.class_156$class_158
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_156;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ѫ
 */
public final class ѫ_0
extends Command {
    private static int Ũ;
    private static final Map g;

    public ѫ_0() {
        int n = ѫ_0.ſ();
        ѫ_0 ѫ_02 = this;
        super(DrawMode.$("jfibid"), CommandProcessingSink.$(">9'i9Q(Q'$$i ->Q>=i!i;?--Q'$"));
        String[] stringArray = new String[4];
        stringArray[3 >> 2] = DrawMode.$("jfib");
        stringArray[2 ^ 3] = CommandProcessingSink.$("$");
        stringArray[2] = DrawMode.$("iejat");
        stringArray[3] = CommandProcessingSink.$("&-(,");
        AbstractCommand.addAliases(stringArray);
        ѫ_0 ѫ_03 = ѫ_02;
        if (ѫ_03 == false) {
            Setting.Ǭ(false);
        }
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"player"})
    public String Ɓ(PlayerReference object) {
        ѫ_0 ѫ_02 = object2;
        Object object2 = object;
        object = ѫ_02;
        class_156.class_158 class_1582 = class_156.method_668();
        Object object3 = object2;
        class_156.class_158.method_670((String)("https://namemc.com/profile/" + PlayerReference.name()));
        return DrawMode.$("Kwaiac$evhstau");
    }

    public static void Ԓ(int n) {
        Ũ = n;
    }

    public static int М() {
        return Ũ;
    }

    public static int ſ() {
        int n = ѫ_0.М();
        if (n == 0) {
            return 118;
        }
        return 0;
    }

    static {
        g = new HashMap(13);
        ѫ_0.Ԓ(0);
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

