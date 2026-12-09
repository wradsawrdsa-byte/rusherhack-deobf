/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ȧ_0;

public final class Ĉ
extends ListItemContent {
    public final int ϵ;
    public String ԥ;
    public final /* synthetic */ ȧ_0 E;
    private static boolean ѳ;
    private static final Map f;

    public String ʎ() {
        return this.ԥ;
    }

    @Override
    public String getAsString(ListView$Column object) {
        boolean bl = Ĉ.m();
        Ĉ ĉ = object2;
        Object object2 = object;
        object = ĉ;
        if (object2 == ((Ĉ)object).E.Ȝ) {
            Object object3 = object;
            return Ĉ.ʎ();
        }
        if (object2 == ((Ĉ)object).E.ù) {
            return String.valueOf(((Ĉ)object).ϵ);
        }
        return null;
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Ĉ(ȧ_0 ȧ_02, Window window, ListView windowContent) {
        Ĉ ĉ = windowContent2;
        WindowContent windowContent2 = windowContent;
        WindowContent windowContent3 = windowContent = ĉ;
        WindowContent windowContent4 = windowContent3;
        ((Ĉ)windowContent).E = ȧ_02;
        super(window, (ListView<?>)windowContent2);
        1990.ϵ = (int)(new Random() + Random.nextInt(50));
    }

    public static void λ(boolean bl) {
        ѳ = bl;
    }

    public static boolean m() {
        return ѳ;
    }

    public static boolean Ө() {
        boolean bl = Ĉ.m();
        return !bl;
    }

    static {
        f = new HashMap(13);
        Ĉ.λ(true);
    }
}

