/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.List;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ȣ_0;
import org.rusherhack.client.impl.ѯ_0;
import org.rusherhack.client.impl.Җ;
import org.rusherhack.client.impl.ԁ;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.ListSetting;

/*
 * Renamed from org.rusherhack.client.impl.β
 */
public final class β_0
extends ListView<Җ> {
    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public β_0(ȣ_0 iScrollable, String string, Window window, List list) {
        β_0 β_02 = iNamed;
        INamed iNamed = iScrollable;
        IScrollable iScrollable2 = iScrollable = β_02;
        IScrollable iScrollable3 = iScrollable2;
        super(string, window, list);
        ѯ_0 ѯ_02 = ((ȣ_0)iNamed).ǩ;
        ListSetting listSetting = (ListSetting)ԁ.Ց();
        iNamed = ListView.addColumn(ListSetting.getElementAttributes(null)[3 & 4]);
        IScrollable iScrollable4 = iScrollable;
        ListView.sortByColumn((ListView$Column)iNamed);
    }
}

