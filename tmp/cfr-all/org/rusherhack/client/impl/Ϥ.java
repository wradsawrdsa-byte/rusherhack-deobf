/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.Map;
import java.util.function.Supplier;
import org.rusherhack.client.impl.Ң;
import org.rusherhack.core.setting.BooleanSetting;

public final class Ϥ
extends BooleanSetting {
    public final /* synthetic */ Map.Entry ќ;

    @Override
    public String getDisplayName() {
        Map.Entry entry = this.ќ;
        Supplier supplier = (Supplier)Map.Entry.getValue();
        return (String)Supplier.get();
    }

    public Ϥ(Ң ң, String string, Boolean bl, Map.Entry object) {
        Ϥ ϥ = object2;
        Object object2 = object;
        object = ϥ;
        ((Ϥ)object).ќ = object2;
        ((BooleanSetting)object)(string, bl);
    }
}

