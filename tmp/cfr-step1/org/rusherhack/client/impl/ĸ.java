/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_746
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.interfaces.INamed;

public final class ĸ
extends Command {
    private static String Ӵ;
    private static final long b;
    private static final Map g;

    @CommandExecutor
    @CommandExecutor$Argument(value={"value"})
    public String ԍ(double d2) {
        long l = b ^ 0x3E89B9E294F6L;
        String string = ĸ.ʇ();
        if (Globals.mc.field_1687 == null || Globals.mc.field_1724 == null) {
            throw new ValidationException(BindManagerBase.$("7[/1b'[+o#'[6b1b*1[!/#&U"));
        }
        class_746 class_7462 = Globals.mc.field_1724;
        class_746.method_36456((float)((float)d2));
        long cfr_ignored_0 = 0x6728A2758ACF658EL ^ l;
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[3 >> 2] = d2;
        Object[] objectArray2 = objectArray;
        return String.format(CommandUtils.$("D94N8SmX,VmU\"hR"), objectArray2);
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"waypoint"})
    public String ƛ(Waypoint iNamed) {
        ĸ ĸ2 = iNamed2;
        INamed iNamed2 = iNamed;
        INamed iNamed3 = iNamed = ĸ2;
        INamed iNamed4 = iNamed2;
        return ĸ.ԍ(RotationUtils.getRotations(Waypoint.getPos())[3 >> 2]);
    }

    public ĸ() {
        super(BindManagerBase.$("#\f"), CommandUtils.$("b%@#F(4N8SmX,V"));
    }

    public static void Ǉ(String string) {
        Ӵ = string;
    }

    public static String ʇ() {
        return Ӵ;
    }

    static {
        b = 17230665847954L;
        g = new HashMap(13);
        ĸ.Ǉ("x0phEc");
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

