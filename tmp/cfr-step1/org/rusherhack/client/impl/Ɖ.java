/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.render.ę;
import org.rusherhack.client.impl.Ō;
import org.rusherhack.client.impl.Ǚ;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class Ɖ
extends Command {
    private final boolean ȟ = true;
    private static Setting[] Ǘ;
    private static final Map g;

    public Ɖ() {
        Setting[] settingArray = Ɖ.Փ();
        Ɖ ɖ = this;
        super(Pair.$("<L;]"), ę.ӭ("LkqU{uy|"));
        ɖ.ȟ = 2 ^ 3;
        Ɖ ɖ2 = this;
        AbstractCommand.registerSubCommand(new Ǚ(this, Pair.$("L0M-L"), ę.ӭ("|}8p8`X|}")));
        Ɖ ɖ3 = ɖ;
        if (ɖ3 == null) {
            Setting.Ǭ(true);
        }
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"enum"})
    private String ɹ(Ō object) {
        Ɖ ɖ = object2;
        Object object2 = object;
        object = ɖ;
        Object object3 = object2;
        return "Tested " + Ō.name();
    }

    public static void ɧ(Setting[] settingArray) {
        Ǘ = settingArray;
    }

    public static Setting[] Փ() {
        return Ǘ;
    }

    static {
        g = new HashMap(13);
        Ɖ.ɧ(new Setting[5]);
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

