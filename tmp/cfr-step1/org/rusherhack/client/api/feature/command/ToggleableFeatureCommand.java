/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.feature.command;

import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IToggleable;

public class ToggleableFeatureCommand
extends FeatureCommand {
    private static final Map l = new HashMap(13);

    @CommandExecutor
    private String ʙ() {
        ToggleableFeatureCommand toggleableFeatureCommand;
        String string = Command.Ӌ();
        ToggleableFeatureCommand toggleableFeatureCommand2 = toggleableFeatureCommand = iFeature;
        IFeature iFeature = FeatureCommand.getFeature();
        if (iFeature instanceof IToggleable) {
            IToggleable iToggleable = (IToggleable)((Object)iFeature);
            IFeature iFeature2 = iFeature;
            IToggleable iToggleable2 = iToggleable;
            IToggleable.toggle();
            String string2 = INamed.getName();
            return "Toggled " + (String)((Object)iToggleable) + " to " + IToggleable.isToggled();
        }
        IFeature iFeature3 = iFeature;
        return "Feature " + INamed.getName() + " is not toggleable";
    }

    public ToggleableFeatureCommand(IFeatureConfigurable iFeature) {
        ToggleableFeatureCommand toggleableFeatureCommand = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = toggleableFeatureCommand;
        super((IFeatureConfigurable)iFeature2);
    }

    private static String c(byte[] byArray) {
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

