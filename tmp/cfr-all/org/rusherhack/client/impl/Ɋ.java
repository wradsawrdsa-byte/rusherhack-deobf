/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1011
 */
package org.rusherhack.client.impl;

import net.minecraft.class_1011;
import org.rusherhack.client.impl.ȩ;
import org.rusherhack.client.ț;

public final class Ɋ
extends ț {
    public boolean Ǘ;
    public long ч;

    public Ɋ() {
        long l;
        this.ч = l = System.currentTimeMillis();
        int n = 3 ^ 3;
        this.Ǘ = n;
    }

    @Override
    public void ƪ(class_1011 object) {
        long l;
        String string = ȩ.i();
        Ɋ ɋ = ɋ2;
        Ɋ ɋ2 = object;
        object = ɋ;
        if (ɋ2 == null) {
            int n = 3 & 5;
            ((Ɋ)object).Ǘ = n;
            return;
        }
        super.ƪ((class_1011)ɋ2);
        ((Ɋ)object).ч = l = System.currentTimeMillis();
    }
}

