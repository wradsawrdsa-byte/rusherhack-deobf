/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_634
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_634;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.setting.Setting;

public final class Ȉ
extends Command {
    private static Setting[] я;
    private static final Map g;

    public Ȉ() {
        Setting[] settingArray = Ȉ.ն();
        Ȉ ȉ = this;
        super(EnchantReference.$("B'_&"), EnchantReference.$("T,UbPbR*P6/T1B#V'6^bE*TbB'C4T0"));
        String[] stringArray = new String[2 ^ 3];
        stringArray[2 & 5] = EnchantReference.$("R*P6");
        AbstractCommand.addAliases(stringArray);
        Ȉ ȉ2 = ȉ;
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"string"})
    private void ĕ(StringCapture object) {
        Setting[] settingArray = Ȉ.ն();
        Ȉ ȉ = object2;
        Object object2 = object;
        object = ȉ;
        if (Globals.mc.field_1687 == null || Globals.mc.field_1724 == null) {
            throw new ValidationException(EnchantReference.$("h-Db\\7B6 TbX,%P/TbE-7B'6Y+BbR-\\/P,Ul"));
        }
        Object object3 = object2;
        Object object4 = object2 = StringCapture.string();
        if (String.startsWith(EnchantReference.$("m"))) {
            class_634 class_6342 = Globals.mc.field_1724.field_3944;
            Object object5 = object2;
            class_634.method_45730((String)String.substring(2 ^ 3));
            return;
        }
        class_634 class_6343 = Globals.mc.field_1724.field_3944;
        class_634.method_45729((String)((String)object2));
    }

    public static void Ф(Setting[] settingArray) {
        я = settingArray;
    }

    public static Setting[] ն() {
        return я;
    }

    static {
        g = new HashMap(13);
        Ȉ.Ф(new Setting[1]);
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

