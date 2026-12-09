/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.Ś;
import org.rusherhack.client.impl.ǘ_0;
import org.rusherhack.client.impl.ʞ;
import org.rusherhack.client.impl.ʸ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.exceptions.DispatchException;

public final class ӣ
extends ListView<ʸ> {
    public final /* synthetic */ Ś Ǯ;
    private static final Map h = new HashMap(13);

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ӣ(Ś ś, String string, List listView) {
        ӣ ӣ2 = listView2;
        ListView listView2 = listView;
        ListView listView3 = listView = ӣ2;
        ListView listView4 = listView3;
        ((ӣ)listView).Ǯ = ś;
        listView3(string, (Window)((ӣ)listView).Ǯ, listView2);
        ListView listView5 = listView3;
        ListView listView6 = listView;
        ListView.addColumn(BindManagerBase.$("7#\b6[\b'"));
        ListView.setDeleteCallback(windowContent -> {
            ӣ ӣ2 = windowContent2;
            WindowContent windowContent2 = windowContent;
            windowContent = ӣ2;
            џ_0 џ_02 = џ_0.π;
            ǘ_0 ǘ_02 = џ_0.ȟ();
            ǘ_0.ѫ(((ʸ)windowContent2).A);
            Ś ś = ((ӣ)windowContent).Ǯ;
            Ś.ʱ();
        });
        ListView listView7 = listView;
        WindowContent.setContextMenu(List.of(new ContextAction(DispatchException.$("$#"), () -> {
            IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
            ӣ ӣ2 = this;
            IWindowManager.popupWindow(new ʞ(ӣ2.Ǯ, (((WindowView)ӣ2).contentList == this.Ǯ.Î ? 4 ^ 5 : 0) != 0));
        })));
    }

    private static String b(byte[] byArray) {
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

