/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.command;

import org.rusherhack.client.api.Globals;
import org.rusherhack.core.command.AbstractCommand;

public abstract class Command
extends AbstractCommand
implements Globals {
    private static String Ҁ;

    public Command(String string, String object) {
        Command command = object2;
        Object object2 = object;
        object = command;
        ((AbstractCommand)object)(string, (String)object2);
        String string2 = Command.Ӌ();
    }

    public static void ĕ(String string) {
        Ҁ = string;
    }

    public static String Ӌ() {
        return Ҁ;
    }

    static {
        if (Command.Ӌ() == null) {
            Command.ĕ("cdFVwc");
        }
    }
}

