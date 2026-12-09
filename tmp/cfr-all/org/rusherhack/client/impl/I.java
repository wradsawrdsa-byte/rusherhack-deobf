/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_243
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.events.game.ш;
import org.rusherhack.client.τ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class I
extends Command {
    private class_243 ƿ;
    private final DecimalFormat ϗ;
    private static final Map g = new HashMap(13);

    public I() {
        I i = this;
        I i2 = i;
        super(DispatchException.$("#2%)\""), τ.ˤ("IPqYndZhj]xGxdZhqTnA=QtPy"));
        I i3 = this;
        i.ϗ = new DecimalFormat(DispatchException.$("vDvZ"));
        String[] stringArray = new String[2];
        stringArray[5 >> 3] = τ.ˤ("yP|Au");
        stringArray[2 ^ 3] = DispatchException.$("\"'.)");
        AbstractCommand.addAliases(stringArray);
        EventBus eventBus = џ_0.Վ;
        EventBus.subscribe(this);
    }

    @Subscribe
    private void э(ш object) {
        class_243 class_2432;
        I i = object2;
        Object object2 = object;
        Object object3 = object = i;
        ((I)Globals.mc.field_1724).ƿ = class_2432 = class_746.method_73189();
    }

    @CommandExecutor
    private String П() {
        if (this.ƿ == null) {
            return τ.ˤ("SZ=QxTi]n{Zh[y");
        }
        String string = DispatchException.$("3J*5f/\"J'f2|JcjJPfO5Ff0|Jc");
        Object[] objectArray = new Object[3];
        Object[] objectArray2 = objectArray;
        I i = this;
        (3 >> 2)[i.ϗ] = DecimalFormat.format(i.ƿ.field_1352);
        Object[] objectArray3 = objectArray;
        I i2 = this;
        (4 ^ 5)[i2.ϗ] = DecimalFormat.format(i2.ƿ.field_1351);
        I i3 = this;
        2[i3.ϗ] = DecimalFormat.format(i3.ƿ.field_1350);
        Object[] objectArray4 = objectArray;
        return String.format((String)objectArray, objectArray4);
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

