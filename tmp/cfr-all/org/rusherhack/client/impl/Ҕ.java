/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.º;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.event.subscribe.SubscriberBase;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IToggleable;

public final class Ҕ
extends Command {
    private static final Map g = new HashMap(13);

    public Ҕ() {
        Ҕ ҕ = this;
        Ҕ ҕ2 = ҕ;
        super(SubscriberBase.$("<(/ $\""), StringCapture.$(" ((#*o)*.;:=*<o !` ))"));
        String[] stringArray = new String[4 ^ 5];
        stringArray[2 & 5] = SubscriberBase.$("3");
        AbstractCommand.addAliases(stringArray);
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"feature", "state"})
    private String И(IFeature iFeature, Optional<Boolean> optional) {
        String string = º.ɖ();
        Ҕ ҕ = iToggleable;
        if (iFeature instanceof IToggleable) {
            IToggleable iToggleable = (IToggleable)((Object)iFeature);
            Optional<Boolean> optional2 = optional;
            Runnable runnable = iToggleable::toggle;
            Optional.ifPresentOrElse(iToggleable::setToggled, runnable);
            IFeature iFeature2 = iFeature;
            String string2 = INamed.getName();
            return "Toggled " + (String)((Object)iToggleable) + " to " + (IToggleable.isToggled() ? StringCapture.$(" !") : SubscriberBase.$("(.!"));
        }
        return StringCapture.$("\t*.;:=*o&<o! ;o; ((#*.-#*");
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

