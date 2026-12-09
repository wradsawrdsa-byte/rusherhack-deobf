/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1299
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.Optional;
import net.minecraft.class_1299;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.impl.ɡ;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.setting.ListSetting;

public final class Ψ
extends AbstractCommand {
    public final /* synthetic */ ɡ ǧ;

    public Ψ(ɡ ɡ2, AbstractCommand abstractCommand, String string, String object) {
        Ψ ψ = object2;
        Object object2 = object;
        object = ψ;
        ((Ψ)object).ǧ = ɡ2;
        ((AbstractCommand)object)(abstractCommand, string, (String)object2);
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"entity type", "color"})
    public String ɾ(class_1299<?> class_12992, Optional<Color> optional) {
        class_1299<?> class_12993 = object;
        Object object = class_12992;
        class_12992 = class_12993;
        Optional<Color> optional2 = optional;
        Optional<Integer> optional3 = Optional.map(Color::getRGB);
        Integer n = Optional.orElseGet(((Ψ)class_12992).ǧ.ȳ.Ӻ::getValueRGB);
        int n2 = Integer.intValue();
        class_1299<?> class_12994 = class_12992;
        class_1299<?> class_12995 = class_12994;
        ɡ ɡ2 = ((Ψ)class_12994).ǧ;
        int n3 = n2;
        ɡ.Ն(object, n3);
        ɡ ɡ3 = ((Ψ)((Object)ɡ2)).ǧ;
        object = EntityTypeListSetting.getElementDisplayName(object);
        String string = SubscriberBase.$(",#-#h\"&3!31g<>8\"hb;g<(h3 \"hb;g$.;3");
        Object[] objectArray = new Object[2];
        objectArray[3 & 4] = object;
        (5 >> 2)[((Ψ)class_12992).ǧ] = ListSetting.getDisplayString();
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

