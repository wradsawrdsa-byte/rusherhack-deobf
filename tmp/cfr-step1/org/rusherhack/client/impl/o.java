/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.BaritoneAPI
 *  baritone.api.IBaritone
 *  baritone.api.IBaritoneProvider
 *  baritone.api.command.manager.ICommandManager
 */
package org.rusherhack.client.impl;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.command.manager.ICommandManager;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.º;
import org.rusherhack.client.impl.Έ;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.exceptions.ValidationException;

public final class o
extends Command {
    private static final Map g = new HashMap(13);

    @CommandExecutor
    @CommandExecutor$Argument(value={"command"})
    public void Ԣ(StringCapture object) {
        String string = º.ɖ();
        o o2 = object2;
        Object object2 = object;
        object = o2;
        if (Globals.mc.field_1687 == null || Globals.mc.field_1724 == null) {
            throw new ValidationException(RenderContext.$("e0*(6~eh *,dhm$g *1ee6oe~-c6*&e(g$d!$"));
        }
        IBaritoneProvider iBaritoneProvider = BaritoneAPI.getProvider();
        IBaritone iBaritone = IBaritoneProvider.getPrimaryBaritone();
        ICommandManager iCommandManager = IBaritone.getCommandManager();
        Object object3 = object2;
        ICommandManager.execute((String)StringCapture.string());
    }

    public o() {
        o o2 = this;
        o o3 = o2;
        super(Έ.p("(#8+>-$'"), RenderContext.$("e(g$d!*2x$z5o7*#e7*'k7c1e+o"));
        String[] stringArray = new String[2 ^ 3];
        stringArray[3 ^ 3] = Έ.p(" ");
        AbstractCommand.addAliases(stringArray);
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

