/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.player;

public final class EventTravel$Action
extends Enum<EventTravel$Action> {
    public static final /* enum */ EventTravel$Action JUMP;
    private static final /* synthetic */ EventTravel$Action[] Ͷ;
    public static final /* enum */ EventTravel$Action MOVE;

    public static EventTravel$Action[] values() {
        return (EventTravel$Action[])Ͷ.clone();
    }

    private EventTravel$Action() {
        int n2 = n;
        EventTravel$Action eventTravel$Action = this;
    }

    private static EventTravel$Action[] Ћ() {
        EventTravel$Action[] eventTravel$ActionArray = new EventTravel$Action[2];
        eventTravel$ActionArray[3 >> 2] = MOVE;
        eventTravel$ActionArray[2 ^ 3] = JUMP;
        return eventTravel$ActionArray;
    }

    public static EventTravel$Action valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(EventTravel$Action.class, string2);
    }

    static {
        MOVE = new EventTravel$Action();
        JUMP = new EventTravel$Action();
        Ͷ = EventTravel$Action.Ћ();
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

