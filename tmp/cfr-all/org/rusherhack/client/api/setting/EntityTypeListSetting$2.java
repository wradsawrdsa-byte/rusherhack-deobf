/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1299
 */
package org.rusherhack.client.api.setting;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1299;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.impl.Έ;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.setting.ListSetting;

public final class EntityTypeListSetting$2
extends AbstractCommand {
    public final /* synthetic */ EntityTypeListSetting this$0;
    private static final Map d = new HashMap(13);

    public EntityTypeListSetting$2(EntityTypeListSetting entityTypeListSetting, AbstractCommand abstractCommand, String string, String object) {
        EntityTypeListSetting$2 entityTypeListSetting$2 = object2;
        Object object2 = object;
        object = entityTypeListSetting$2;
        ((EntityTypeListSetting$2)object).this$0 = entityTypeListSetting;
        ((AbstractCommand)object)(abstractCommand, string, (String)object2);
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"entity type"})
    public String remove(class_1299<?> class_12992) {
        EntityTypeListSetting$2 entityTypeListSetting$2;
        EntityTypeListSetting$2 entityTypeListSetting$22 = entityTypeListSetting$2 = string;
        EntityTypeListSetting$2 entityTypeListSetting$23 = entityTypeListSetting$22;
        String string = EntityTypeListSetting.getElementDisplayName(class_12992);
        EntityTypeListSetting entityTypeListSetting = ((EntityTypeListSetting$2)((Object)entityTypeListSetting$22.this$0)).this$0;
        if (ListSetting.remove(class_12992)) {
            String string2 = Έ.p("//%4/&j'$6#63b>;:'jg9b,0%/j6\"'jg9b&+96");
            Object[] objectArray = new Object[2];
            objectArray[5 >> 3] = string;
            (2 ^ 3)[entityTypeListSetting$2.this$0] = ListSetting.getDisplayString();
            Object[] objectArray2 = objectArray;
            return String.format((String)objectArray, objectArray2);
        }
        String string3 = StringCapture.$("j<o8.<o! ;o) :!+o&!o;'*oj<o#&<;");
        Object[] objectArray = new Object[2];
        objectArray[3 >> 2] = string;
        (2 ^ 3)[entityTypeListSetting$2.this$0] = ListSetting.getDisplayString();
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

