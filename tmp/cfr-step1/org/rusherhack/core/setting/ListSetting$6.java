/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.util.Collection;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.ListSetting;

public final class ListSetting$6
extends AbstractCommand {
    public final /* synthetic */ ListSetting this$0;

    @CommandExecutor
    private String Æ() {
        String string = "kOn_\"Y/N+X";
        ListSetting listSetting = this.this$0;
        Collection collection = ListSetting.getList();
        Collection.clear();
        String string2 = Scrollbar.$((String)((Object)collection));
        (2 & 5)[this.this$0] = ListSetting.getDisplayString();
        Object[] objectArray = new Object[2 ^ 3];
        return String.format((String)objectArray, objectArray);
    }

    public ListSetting$6(ListSetting listSetting, AbstractCommand abstractCommand, String string, String object) {
        ListSetting$6 listSetting$6 = object2;
        Object object2 = object;
        object = listSetting$6;
        ((ListSetting$6)object).this$0 = listSetting;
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

