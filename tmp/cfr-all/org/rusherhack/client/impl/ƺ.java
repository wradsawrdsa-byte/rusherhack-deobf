/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.Map;
import java.util.function.Supplier;
import org.rusherhack.client.impl.Ң;
import org.rusherhack.core.setting.BooleanSetting;

public final class ƺ
extends BooleanSetting {
    public final /* synthetic */ Map.Entry ӊ;

    public ƺ(Ң ң, String string, Boolean bl, Map.Entry object) {
        ƺ ƺ2 = object2;
        Object object2 = object;
        object = ƺ2;
        ((ƺ)object).ӊ = object2;
        ((BooleanSetting)object)(string, bl);
    }

    @Override
    public String getDisplayName() {
        Map.Entry entry = this.ӊ;
        Supplier supplier = (Supplier)Map.Entry.getValue();
        return (String)Supplier.get();
    }
}

