/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.network;

public final class EventPlayerConnection$Action
extends Enum<EventPlayerConnection$Action> {
    public static final /* enum */ EventPlayerConnection$Action JOIN = new EventPlayerConnection$Action();
    private static final /* synthetic */ EventPlayerConnection$Action[] ʄ;
    public static final /* enum */ EventPlayerConnection$Action LEAVE = new EventPlayerConnection$Action();

    private static EventPlayerConnection$Action[] Ҁ() {
        EventPlayerConnection$Action[] eventPlayerConnection$ActionArray = new EventPlayerConnection$Action[2];
        eventPlayerConnection$ActionArray[5 >> 3] = JOIN;
        eventPlayerConnection$ActionArray[3 & 5] = LEAVE;
        return eventPlayerConnection$ActionArray;
    }

    static {
        ʄ = EventPlayerConnection$Action.Ҁ();
    }

    private EventPlayerConnection$Action() {
        int n2 = n;
        EventPlayerConnection$Action eventPlayerConnection$Action = this;
    }

    public static EventPlayerConnection$Action[] values() {
        return (EventPlayerConnection$Action[])ʄ.clone();
    }

    public static EventPlayerConnection$Action valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(EventPlayerConnection$Action.class, string2);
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

