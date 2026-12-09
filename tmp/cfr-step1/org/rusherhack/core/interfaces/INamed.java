/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.interfaces;

import org.rusherhack.client.api.feature.window.ResizeableWindow;

public interface INamed {
    default public String getDisplayName() {
        INamed iNamed = this;
        return INamed.getName();
    }

    public String getName();

    default public String[] getAliases() {
        String string2;
        INamed iNamed = string2;
        String string = ResizeableWindow.ǩ();
        INamed iNamed3 = iNamed;
        iNamed3 = iNamed3;
        string2 = INamed.getName();
        String string3 = INamed.getDisplayName();
        INamed iNamed4 = iNamed2;
        Object object = string2;
        int n = String.equals(string3);
        if (iNamed4 == null) {
            if (n != 0) {
                String[] stringArray = new String[2 ^ 3];
                stringArray[3 ^ 3] = string2;
                return stringArray;
            }
            n = 2;
        }
        String[] stringArray = new String[n];
        stringArray[2 & 5] = string2;
        stringArray[2 ^ 3] = string3;
        return stringArray;
    }
}

