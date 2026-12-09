/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.util.Optional;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.Setting$SettingCommand;

public final class BooleanSetting$1
extends Setting$SettingCommand<BooleanSetting> {
    @CommandExecutor
    @CommandExecutor$Argument(value={"true/false"})
    private String ƈ(Optional<Boolean> object) {
        boolean bl = BooleanSetting.i();
        BooleanSetting$1 booleanSetting$1 = object2;
        Object object2 = object;
        object = booleanSetting$1;
        BooleanSetting booleanSetting = (BooleanSetting)((Setting$SettingCommand)object).setting;
        Object object3 = object2;
        BooleanSetting booleanSetting2 = (BooleanSetting)((Setting$SettingCommand)object).setting;
        Boolean bl2 = (Boolean)Setting.getValue();
        Setting.setValue(Optional.orElse(!Boolean.booleanValue() ? 3 >> 1 : false));
        String string = PlayerMessage.$(";$aM2H5aM2");
        Object[] objectArray = new Object[2];
        Object[] objectArray2 = objectArray;
        (2 & 5)[(BooleanSetting)((Setting$SettingCommand)object).setting] = Setting.getName();
        (5 >> 2)[(BooleanSetting)((Setting$SettingCommand)object).setting] = BooleanSetting.getDisplayValue();
        Object[] objectArray3 = objectArray;
        return String.format((String)objectArray, objectArray3);
    }

    public BooleanSetting$1(BooleanSetting booleanSetting, AbstractCommand abstractCommand, BooleanSetting iFeature) {
        BooleanSetting$1 booleanSetting$1 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = booleanSetting$1;
        super(abstractCommand, iFeature2);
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

