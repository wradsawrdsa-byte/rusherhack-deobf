/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.ListSetting;

public final class BlockListSetting$1
extends AbstractCommand {
    public final /* synthetic */ BlockListSetting this$0;

    public BlockListSetting$1(BlockListSetting blockListSetting, AbstractCommand abstractCommand, String string, String object) {
        BlockListSetting$1 blockListSetting$1 = object2;
        Object object2 = object;
        object = blockListSetting$1;
        ((BlockListSetting$1)object).this$0 = blockListSetting;
        ((AbstractCommand)object)(abstractCommand, string, (String)object2);
    }

    @CommandExecutor
    @CommandExecutor.Argument(value={"block"})
    public String addBlock(BlockReference blockReference) {
        BlockListSetting$1 blockListSetting$1 = string;
        BlockReference blockReference2 = blockReference;
        String string = BlockReference.description();
        String string2 = ":&'b.!b^1[6b*b^1[.1";
        BlockListSetting blockListSetting = blockListSetting$1.this$0;
        ListSetting.addAll((Object[])BlockReference.blocks());
        String string3 = BindManagerBase.$((String)((Object)blockReference));
        Object[] objectArray = new Object[2];
        objectArray[5 >> 3] = string;
        (5 >> 2)[blockListSetting$1.this$0] = ListSetting.getDisplayString();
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

