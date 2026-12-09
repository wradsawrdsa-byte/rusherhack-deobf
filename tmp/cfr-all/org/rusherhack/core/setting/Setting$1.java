/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.Setting$SettingCommand;
import org.rusherhack.core.setting.Setting$ValueHolder;

public final class Setting$1
extends Setting$SettingCommand {
    public Setting$1(Setting setting, AbstractCommand abstractCommand, Setting iFeature) {
        Setting$1 setting$1 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = setting$1;
        super(abstractCommand, iFeature2);
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"value"})
    private String Չ(Setting$ValueHolder object) {
        Setting$1 setting$1 = object2;
        Object object2 = object;
        object = setting$1;
        String string = "P,}FxA7}F";
        Object t = ((Setting$SettingCommand)object).setting;
        Setting.setValueObj(Setting$ValueHolder.value());
        String string2 = ԡ.Ǥ((String)object2);
        Object[] objectArray = new Object[2];
        Object[] objectArray2 = objectArray;
        (2 & 5)[((Setting$SettingCommand)object).setting] = Setting.getName();
        (3 & 5)[((Setting$SettingCommand)object).setting] = Setting.getDisplayValue();
        Object[] objectArray3 = objectArray;
        return String.format((String)objectArray, objectArray3);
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

