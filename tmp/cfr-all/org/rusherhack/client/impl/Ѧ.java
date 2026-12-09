/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.impl.ð_0;
import org.rusherhack.client.impl.Ѷ;
import org.rusherhack.client.impl.Ҋ;

public final class Ѧ
extends ð_0 {
    public final /* synthetic */ Ѷ ʛ;

    public Ѧ(Ѷ ѷ2, PanelHandlerBase panelHandlerBase, String object) {
        Ѧ ѧ2 = object2;
        Object object2 = object;
        object = ѧ2;
        ((Ѧ)object).ʛ = ѷ2;
        ((ð_0)object)(panelHandlerBase, (String)object2);
    }

    @Override
    public boolean isHovered(double d2, double d3) {
        int n = Ҋ.Ǧ();
        if (this.ʛ.Ҁ.ʳ == this && super.isHovered(d2, d3)) {
            return 3 >> 1;
        }
        return false;
    }
}

