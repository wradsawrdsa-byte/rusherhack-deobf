/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.impl.ǳ_0;
import org.rusherhack.core.setting.Setting;

public final class υ
implements ǳ_0 {
    public static ǳ_0 ˁ = new υ();
    private static Setting[] ќ;

    static {
        υ.Ѫ(new Setting[5]);
    }

    public static void Ѫ(Setting[] settingArray) {
        ќ = settingArray;
    }

    public static Setting[] ȯ() {
        return ќ;
    }
}

