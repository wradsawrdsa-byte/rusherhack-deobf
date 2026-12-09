/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.Map;
import java.util.function.Supplier;
import org.rusherhack.client.impl.s;
import org.rusherhack.core.setting.BooleanSetting;

public final class Ù
extends BooleanSetting {
    public final /* synthetic */ Map.Entry Ս;

    public Ù(s s2, String string, Boolean bl, Map.Entry object) {
        Ù ù = object2;
        Object object2 = object;
        object = ù;
        ((Ù)object).Ս = object2;
        ((BooleanSetting)object)(string, bl);
    }

    @Override
    public String getDisplayName() {
        Map.Entry entry = this.Ս;
        Supplier supplier = (Supplier)Map.Entry.getValue();
        return (String)Supplier.get();
    }
}

