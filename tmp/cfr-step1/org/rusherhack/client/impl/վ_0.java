/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.IPCListener;
import com.jagrosh.discordipc.entities.Packet;
import com.jagrosh.discordipc.entities.RichPresence;
import com.jagrosh.discordipc.entities.User;
import java.util.HashMap;
import java.util.Map;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.impl.ʫ;
import org.rusherhack.client.impl.ͽ;
import org.rusherhack.client.τ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.notification.NotificationType;

/*
 * Renamed from org.rusherhack.client.impl.վ
 */
public final class վ_0
implements IPCListener {
    private static final Map d = new HashMap(13);

    @Override
    public void onPacketReceived(IPCClient iPCClient, Packet object) {
        վ_0 վ_02 = object2;
        Object object2 = object;
        object = վ_02;
    }

    @Override
    public void onActivityJoin(IPCClient iPCClient, String object) {
        վ_0 վ_02 = object2;
        Object object2 = object;
        object = վ_02;
    }

    @Override
    public void onPacketSent(IPCClient iPCClient, Packet object) {
        վ_0 վ_02 = object2;
        Object object2 = object;
        object = վ_02;
    }

    @Override
    public void onDisconnect(IPCClient iPCClient, Throwable object) {
        վ_0 վ_02 = object2;
        Object object2 = object;
        object = վ_02;
        џ_0 џ_02 = џ_0.π;
        ʫ ʫ2 = џ_0.Ֆ();
        String string = τ.ˤ("qtF~ZoQ=gtVuMGxFx[~P=QtF~Zs[xViPy");
        INotificationManager.send(NotificationType.ERROR, string);
    }

    @Override
    public void onReady(IPCClient object) {
        վ_0 վ_02 = object2;
        Object object2 = object;
        object = վ_02;
        Object object3 = object2;
        RichPresence.Builder builder = ͽ.я;
        IPCClient.sendRichPresence(RichPresence.Builder.build());
        џ_0 џ_02 = џ_0.π;
        ʫ ʫ2 = џ_0.Ֆ();
        NotificationType notificationType = NotificationType.INFO;
        Object object4 = object2;
        String string = "Discord Rich Presence established: " + User.getName();
        INotificationManager.send((NotificationType)((Object)IPCClient.getCurrentUser()), string);
    }

    @Override
    public void onClose(IPCClient iPCClient, JsonObject object) {
        վ_0 վ_02 = վ_03;
        վ_0 վ_03 = object;
        object = վ_02;
    }

    @Override
    public void onActivityJoinRequest(IPCClient iPCClient, String string, User object) {
        վ_0 վ_02 = object2;
        Object object2 = object;
        object = վ_02;
    }

    @Override
    public void onActivitySpectate(IPCClient iPCClient, String object) {
        վ_0 վ_02 = object2;
        Object object2 = object;
        object = վ_02;
    }

    private static String a(byte[] byArray) {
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

