/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_124
 *  net.minecraft.class_2561
 *  net.minecraft.class_2583
 *  net.minecraft.class_5250
 */
package org.rusherhack.client.api.utils;

import java.awt.Color;
import java.util.HashSet;
import java.util.List;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.DispatchException;

public final class ChatUtils
implements Globals {
    public static final HashSet<String> REPLY_COMMANDS;
    public static final String SECTION_SIGN = "§";
    public static final HashSet<String> MESSAGE_COMMANDS;

    public static void print(class_2561 class_25612) {
        class_2561 class_25613 = class_25612;
        Colors colors = RusherHackAPI.colors();
        ColorSetting colorSetting = Colors.primaryColor();
        Color color = ColorSetting.getRealValue();
        int n = Color.getRGB();
        class_2561 class_25614 = class_25613;
        int n2 = n;
        int n3 = 3 >> 2;
        class_2583 class_25832 = class_2583.method_36139((int)n2);
        class_2583 class_25833 = class_2583.field_24360;
        ChatUtils.print((class_2561)n2, (int)class_25833, class_25832, n3);
    }

    public static void print(String string, class_2583 object) {
        String string2 = string;
        string = object;
        object = string2;
        class_5250 class_52502 = class_2561.method_43470((String)((String)object));
        ChatUtils.print((class_2561)class_5250.method_27696((class_2583)((class_2583)string)));
    }

    public static String stripFormatting(String string) {
        return class_124.method_539((String)string);
    }

    static {
        MESSAGE_COMMANDS = new HashSet<String>(List.of(DispatchException.$(""), CommandException.$("Iu"), DispatchException.$("6"), CommandException.$("f"), DispatchException.$("2*"), CommandException.$("eR{Ib_`"), DispatchException.$(""), CommandException.$("`_bVk"), DispatchException.$(""), CommandException.$("VsIf")));
        REPLY_COMMANDS = new HashSet<String>(List.of(DispatchException.$(""), CommandException.$("`_bVk"), DispatchException.$(""), CommandException.$("VsIf")));
    }

    public static void print(class_2561 class_25612, int n, class_2583 class_25832, int n2) {
        int n3 = n2;
        class_2561 class_25613 = class_25612;
        INotificationManager iNotificationManager = RusherHackAPI.getNotificationManager();
        int n4 = n3;
        class_2583 class_25833 = class_25832;
        int n5 = n;
        INotificationManager.chat(class_25613, n5, class_25833, n4);
    }

    public static void print(String string) {
        class_2583 class_25832 = class_2583.field_24360;
        ChatUtils.print(string, class_25832);
    }

    private static String a(byte[] byArray) {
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

