/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.client.impl.Ω;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.ListSetting;

public final class BlockListSetting$2
extends AbstractCommand {
    public final /* synthetic */ BlockListSetting this$0;
    private static final Map d = new HashMap(13);

    public BlockListSetting$2(BlockListSetting blockListSetting, AbstractCommand abstractCommand, String string, String object) {
        BlockListSetting$2 blockListSetting$2 = object2;
        Object object2 = object;
        object = blockListSetting$2;
        ((BlockListSetting$2)object).this$0 = blockListSetting;
        ((AbstractCommand)object)(abstractCommand, string, (String)object2);
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"block"})
    public String removeBlock(BlockReference blockReference) {
        BlockListSetting$2 blockListSetting$2 = string;
        BlockReference blockReference2 = blockReference;
        String string = BlockReference.description();
        BlockListSetting blockListSetting = blockListSetting$2.this$0;
        BlockReference blockReference3 = blockReference;
        if (ListSetting.removeAll((Object[])BlockReference.blocks())) {
            String string2 = ż_0.ġ("U0j:q0cue9h6lu\"&'3u:jus=bu\"&'9n&s");
            Object[] objectArray = new Object[2];
            objectArray[3 >> 2] = string;
            (2 ^ 3)[blockListSetting$2.this$0] = ListSetting.getDisplayString();
            Object[] objectArray2 = objectArray;
            return String.format((String)objectArray, objectArray2);
        }
        String string3 = Ω.U("lhGlqIkyIjH{vH?RwC?lsOlR");
        Object[] objectArray = new Object[2];
        objectArray[3 >> 2] = string;
        (4 ^ 5)[blockListSetting$2.this$0] = ListSetting.getDisplayString();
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

