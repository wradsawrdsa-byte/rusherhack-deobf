/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1299
 */
package org.rusherhack.client.api.setting;

import net.minecraft.class_1299;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.utils.Timer;

public final class EntityTypeListSetting$1
extends AbstractCommand {
    public final /* synthetic */ EntityTypeListSetting this$0;

    public EntityTypeListSetting$1(EntityTypeListSetting entityTypeListSetting, AbstractCommand abstractCommand, String string, String object) {
        EntityTypeListSetting$1 entityTypeListSetting$1 = object2;
        Object object2 = object;
        object = entityTypeListSetting$1;
        ((EntityTypeListSetting$1)object).this$0 = entityTypeListSetting;
        ((AbstractCommand)object)(abstractCommand, string, (String)object2);
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"entity type"})
    public String add(class_1299<?> class_12992) {
        class_1299<?> class_12993 = object;
        Object object = class_12992;
        class_12992 = class_12993;
        EntityTypeListSetting entityTypeListSetting = ((EntityTypeListSetting$1)class_12992).this$0;
        boolean bl = ListSetting.add(object);
        EntityTypeListSetting cfr_ignored_0 = ((EntityTypeListSetting$1)class_12992).this$0;
        object = EntityTypeListSetting.getElementDisplayName(object);
        String string = Timer.$("y.\\/\\j]$L#L3>A:]j9>WjL\"]j9&Q9L");
        Object[] objectArray = new Object[2];
        objectArray[3 ^ 3] = object;
        (5 >> 2)[((EntityTypeListSetting$1)class_12992).this$0] = ListSetting.getDisplayString();
        Object[] objectArray2 = objectArray;
        return String.format((String)objectArray, objectArray2);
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

