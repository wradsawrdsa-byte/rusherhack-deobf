/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.internal;

public final class EventKeybindPress$Type
extends Enum<EventKeybindPress$Type> {
    public static final /* enum */ EventKeybindPress$Type KEYBOARD = new EventKeybindPress$Type();
    public static final /* enum */ EventKeybindPress$Type MOUSE = new EventKeybindPress$Type();
    private static final /* synthetic */ EventKeybindPress$Type[] Ώ;

    public static EventKeybindPress$Type valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(EventKeybindPress$Type.class, string2);
    }

    static {
        Ώ = EventKeybindPress$Type.ʃ();
    }

    private EventKeybindPress$Type() {
        int n2 = n;
        EventKeybindPress$Type eventKeybindPress$Type = this;
    }

    private static EventKeybindPress$Type[] ʃ() {
        EventKeybindPress$Type[] eventKeybindPress$TypeArray = new EventKeybindPress$Type[2];
        eventKeybindPress$TypeArray[2 & 5] = KEYBOARD;
        eventKeybindPress$TypeArray[5 >> 2] = MOUSE;
        return eventKeybindPress$TypeArray;
    }

    public static EventKeybindPress$Type[] values() {
        return (EventKeybindPress$Type[])Ώ.clone();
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

