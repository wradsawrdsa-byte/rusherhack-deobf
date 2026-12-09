/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.ListSetting;

public final class ListSetting$3
extends AbstractCommand {
    public final /* synthetic */ ListSetting this$0;

    @CommandExecutor
    @CommandExecutor$Argument(value={"element"})
    public String add(Object object) {
        ListSetting$3 listSetting$3 = object2;
        Object object2 = object;
        object = listSetting$3;
        String string = "^t{u{0:c?dp0kxz0:c?|vck";
        ListSetting listSetting = ((ListSetting$3)object).this$0;
        ListSetting.add(object2);
        String string2 = ɭ.ȭ((String)((Object)listSetting));
        Object[] objectArray = new Object[2];
        Object[] objectArray2 = objectArray;
        (3 ^ 3)[((ListSetting$3)object).this$0] = ListSetting.getElementDisplayName(object2);
        (3 & 5)[((ListSetting$3)object).this$0] = ListSetting.getDisplayString();
        Object[] objectArray3 = objectArray;
        return String.format((String)objectArray, objectArray3);
    }

    public ListSetting$3(ListSetting listSetting, AbstractCommand abstractCommand, String string, String object) {
        ListSetting$3 listSetting$3 = object2;
        Object object2 = object;
        object = listSetting$3;
        ((ListSetting$3)object).this$0 = listSetting;
        ((AbstractCommand)object)(abstractCommand, string, (String)object2);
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

