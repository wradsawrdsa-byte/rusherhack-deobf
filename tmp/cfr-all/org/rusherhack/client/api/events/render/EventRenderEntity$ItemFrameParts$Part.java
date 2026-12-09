/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.render;

public final class EventRenderEntity$ItemFrameParts$Part
extends Enum<EventRenderEntity$ItemFrameParts$Part> {
    public static final /* enum */ EventRenderEntity$ItemFrameParts$Part ITEM;
    private static final /* synthetic */ EventRenderEntity$ItemFrameParts$Part[] ϳ;
    public static final /* enum */ EventRenderEntity$ItemFrameParts$Part ENTITY;

    public static EventRenderEntity$ItemFrameParts$Part[] values() {
        return (EventRenderEntity$ItemFrameParts$Part[])ϳ.clone();
    }

    private EventRenderEntity$ItemFrameParts$Part() {
        int n2 = n;
        EventRenderEntity$ItemFrameParts$Part eventRenderEntity$ItemFrameParts$Part = this;
    }

    static {
        ENTITY = new EventRenderEntity$ItemFrameParts$Part();
        ITEM = new EventRenderEntity$ItemFrameParts$Part();
        ϳ = EventRenderEntity$ItemFrameParts$Part.ӭ();
    }

    private static EventRenderEntity$ItemFrameParts$Part[] ӭ() {
        EventRenderEntity$ItemFrameParts$Part[] eventRenderEntity$ItemFrameParts$PartArray = new EventRenderEntity$ItemFrameParts$Part[2];
        eventRenderEntity$ItemFrameParts$PartArray[2 & 5] = ENTITY;
        eventRenderEntity$ItemFrameParts$PartArray[2 ^ 3] = ITEM;
        return eventRenderEntity$ItemFrameParts$PartArray;
    }

    public static EventRenderEntity$ItemFrameParts$Part valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(EventRenderEntity$ItemFrameParts$Part.class, string2);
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

