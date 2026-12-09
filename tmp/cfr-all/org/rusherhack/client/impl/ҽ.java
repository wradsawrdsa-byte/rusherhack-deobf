/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.impl.Ω;
import org.rusherhack.client.impl.ξ_0;
import org.rusherhack.client.impl.ϓ;
import org.rusherhack.client.impl.ԓ;
import org.rusherhack.client.impl.Է;
import org.rusherhack.client.џ_0;

public final class ҽ
extends ListItemContent {
    public final Waypoint Ӌ;
    public final /* synthetic */ ԓ й;
    private static final Map f = new HashMap(13);

    @Override
    public String getAsString(ListView$Column object) {
        boolean bl = ϓ.ę();
        ҽ ҽ2 = object2;
        Object object2 = object;
        object = ҽ2;
        if (object2 == ((ҽ)object).й.յ) {
            Waypoint waypoint = ((ҽ)object).Ӌ;
            return Waypoint.getName();
        }
        if (object2 == ((ҽ)object).й.c) {
            Waypoint waypoint = ((ҽ)object).Ӌ;
            return Waypoint.getServer();
        }
        if (object2 == ((ҽ)object).й.ɑ) {
            Waypoint waypoint = ((ҽ)object).Ӌ;
            if (Waypoint.isEnabled()) {
                return Ω.U("cqG}JzB");
            }
            return PlayerMessage.$(",( \n-\r%");
        }
        return Ω.U("qSsJ");
    }

    @Override
    @Nullable
    public List<ContextAction> getContextMenu() {
        ҽ ҽ2 = this;
        Object object = this = new ArrayList();
        List.add(new ContextAction(PlayerMessage.$("-%5"), () -> {
            IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
            ҽ ҽ2 = this;
            IWindowManager.popupWindow(new ξ_0(ҽ2.й, ҽ2.Ӌ));
        }));
        Object object2 = this;
        List.add(new ContextAction(Ω.U("KIxAsC"), () -> {
            boolean bl = ϓ.Σ();
            ҽ ҽ2 = this;
            Waypoint waypoint = ҽ2.Ӌ;
            Waypoint waypoint2 = ҽ2.Ӌ;
            Waypoint.setEnabled((!Waypoint.isEnabled() ? 3 & 5 : 0) != 0);
            џ_0 џ_02 = џ_0.π;
            Է է = џ_0.Ǿ();
            Է.ρ();
        }));
        Object object3 = this;
        List.add(new ContextAction(PlayerMessage.$(",$$$"), () -> {
            џ_0 џ_02 = џ_0.π;
            Է է = џ_0.Ǿ();
            Է.removeWaypoint(this.Ӌ);
        }));
        return this;
    }

    public ҽ(ԓ ԓ2, Window window, Waypoint object) {
        ҽ ҽ2 = object2;
        Object object2 = object;
        object = ҽ2;
        ((ҽ)object).й = ԓ2;
        ((ListItemContent)object)(window, ((ҽ)object).й.ħ);
        ((ҽ)object).Ӌ = object2;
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

