/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.impl.Ω;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.setting.ListSetting;

public final class ItemListSetting$2
extends AbstractCommand {
    public final /* synthetic */ ItemListSetting this$0;
    private static final Map d = new HashMap(13);

    @CommandExecutor
    @CommandExecutor$Argument(value={"item"})
    public String remove(ItemReference itemReference) {
        ItemListSetting$2 itemListSetting$2 = string;
        ItemReference itemReference2 = itemReference;
        String string = ItemReference.description();
        ItemListSetting itemListSetting = itemListSetting$2.this$0;
        ItemReference itemReference3 = itemReference;
        if (ListSetting.removeAll((Object[])ItemReference.items())) {
            String string2 = Ω.U("MCrIiC{vRzK?lyTpK?RwC?lsOlR");
            Object[] objectArray = new Object[2];
            objectArray[3 >> 2] = string;
            (4 ^ 5)[itemListSetting$2.this$0] = ListSetting.getDisplayString();
            Object[] objectArray2 = objectArray;
            return String.format((String)objectArray, objectArray2);
        }
        String string3 = SubscriberBase.$("b;g?&;g&(<g.(=),g!)h3 \"hb;g$.;3");
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = string;
        (3 >> 1)[itemListSetting$2.this$0] = ListSetting.getDisplayString();
        Object[] objectArray3 = objectArray;
        return String.format((String)objectArray, objectArray3);
    }

    public ItemListSetting$2(ItemListSetting itemListSetting, AbstractCommand abstractCommand, String string, String object) {
        ItemListSetting$2 itemListSetting$2 = object2;
        Object object2 = object;
        object = itemListSetting$2;
        ((ItemListSetting$2)object).this$0 = itemListSetting;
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

