/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.util.Optional;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.Setting$SettingCommand;
import org.rusherhack.core.utils.Timer;

public final class ListSetting$1
extends Setting$SettingCommand {
    public final /* synthetic */ ListSetting this$0;

    @CommandExecutor
    @CommandExecutor$Argument(value={"true/false"})
    private String ͳ(Optional<Boolean> object) {
        boolean bl = BooleanSetting.ʴ();
        ListSetting$1 listSetting$1 = object2;
        Object object2 = object;
        Object object3 = object = listSetting$1;
        ListSetting listSetting = ((ListSetting$1)object3).this$0;
        ListSetting listSetting2 = ((ListSetting$1)object3).this$0;
        ListSetting.setToggled((!ListSetting.isToggled() ? 2 ^ 3 : 0) != 0);
        String string = Timer.$("]>oKjL%oK");
        Object[] objectArray = new Object[2];
        Object[] objectArray2 = objectArray;
        (2 & 5)[(ListSetting)((Setting$SettingCommand)object).setting] = Setting.getName();
        (3 >> 1)[(ListSetting)((Setting$SettingCommand)object).setting] = ListSetting.getDisplayValue();
        Object[] objectArray3 = objectArray;
        return String.format((String)objectArray, objectArray3);
    }

    public ListSetting$1(ListSetting listSetting, AbstractCommand abstractCommand, ListSetting iFeature) {
        ListSetting$1 listSetting$1 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = listSetting$1;
        ((ListSetting$1)iFeature).this$0 = listSetting;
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

