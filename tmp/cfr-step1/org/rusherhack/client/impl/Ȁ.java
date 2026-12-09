/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.Map;
import java.util.function.Supplier;
import org.rusherhack.client.impl.s;
import org.rusherhack.core.setting.BooleanSetting;

public final class Ȁ
extends BooleanSetting {
    public final /* synthetic */ Map.Entry Ċ;

    public Ȁ(s s2, String string, Boolean bl, Map.Entry object) {
        Ȁ ȁ = object2;
        Object object2 = object;
        object = ȁ;
        ((Ȁ)object).Ċ = object2;
        ((BooleanSetting)object)(string, bl);
    }

    @Override
    public String getDisplayName() {
        Map.Entry entry = this.Ċ;
        Supplier supplier = (Supplier)Map.Entry.getValue();
        return (String)Supplier.get();
    }
}

