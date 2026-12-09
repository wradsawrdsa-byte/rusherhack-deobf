/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ȣ_0;
import org.rusherhack.client.impl.ѯ_0;
import org.rusherhack.client.impl.ԁ;
import org.rusherhack.core.setting.ListSetting;

public final class Җ
extends ListItemContent {
    public final /* synthetic */ ȣ_0 ɦ;
    private final Object ϯ;

    @Override
    public String getAsString(ListView$Column object) {
        Җ җ = object2;
        Object object2 = object;
        object = җ;
        ѯ_0 ѯ_02 = ((Җ)object).ɦ.ǩ;
        ListSetting listSetting = (ListSetting)ԁ.Ց();
        return ListSetting.getElementDisplayName(((Җ)object).ϯ);
    }

    public Җ(ȣ_0 ȣ_02, Object object, ListView windowContent) {
        Җ җ = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = җ;
        ((Җ)windowContent).ɦ = ȣ_02;
        super(((Җ)windowContent).ɦ, (ListView<?>)windowContent2);
        ((Җ)windowContent).ϯ = object;
    }

    @Override
    public void onDoubleClick() {
        ѯ_0 ѯ_02 = this.ɦ.ǩ;
        ListSetting listSetting = (ListSetting)ԁ.Ց();
        ListSetting.add(this.ϯ);
        int n = 3 & 5;
        this.ɦ.Ԕ = n;
    }
}

