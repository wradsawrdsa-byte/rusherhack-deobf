/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.member_0223005F0030;
import org.rusherhack.client.impl.member_046F005F0030;
import org.rusherhack.client.impl.RusherhackImpl41;
import org.rusherhack.core.setting.ListSetting;

public final class Module_6E2431
extends ListItemContent {
    public final /* synthetic */ member_0223005F0030 member_0266;
    private final Object Rusherhack$150;

    @Override
    public String getAsString(ListView$Column object) {
        Module_6E2431 Module_6E2431_x = object2;
        Object object2 = object;
        object = Module_6E2431_x;
        member_046F005F0030 local_046F005F00300032 = ((Module_6E2431)object).member_0266.member_01E9;
        ListSetting listSetting = (ListSetting)RusherhackImpl41.PopupWindowImpl();
        return ListSetting.getElementDisplayName(((Module_6E2431)object).Rusherhack$150);
    }

    public Module_6E2431(member_0223005F0030 member_0223005F00300032, Object object, ListView windowContent) {
        Module_6E2431 Module_6E2431_x = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = Module_6E2431_x;
        ((Module_6E2431)windowContent).member_0266 = member_0223005F00300032;
        super(((Module_6E2431)windowContent).member_0266, (ListView<?>)windowContent2);
        ((Module_6E2431)windowContent).Rusherhack$150 = object;
    }

    @Override
    public void onDoubleClick() {
        member_046F005F0030 local_046F005F00300032 = this.member_0266.member_01E9;
        ListSetting listSetting = (ListSetting)RusherhackImpl41.PopupWindowImpl();
        ListSetting.add(this.Rusherhack$150);
        int n = 3 & 5;
        this.member_0266.C_0515 = n;
    }
}

