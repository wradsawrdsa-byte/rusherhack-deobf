/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.client;

public final class EventQuit$Reason
extends Enum<EventQuit$Reason> {
    private static final /* synthetic */ EventQuit$Reason[] ɲ;
    public static final /* enum */ EventQuit$Reason GAME_QUIT = new EventQuit$Reason();
    public static final /* enum */ EventQuit$Reason DISCONNECT = new EventQuit$Reason();

    public static EventQuit$Reason valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(EventQuit$Reason.class, string2);
    }

    private static EventQuit$Reason[] ȑ() {
        EventQuit$Reason[] eventQuit$ReasonArray = new EventQuit$Reason[2];
        eventQuit$ReasonArray[3 >> 2] = GAME_QUIT;
        eventQuit$ReasonArray[2 ^ 3] = DISCONNECT;
        return eventQuit$ReasonArray;
    }

    public static EventQuit$Reason[] values() {
        return (EventQuit$Reason[])ɲ.clone();
    }

    private EventQuit$Reason() {
        int n2 = n;
        EventQuit$Reason eventQuit$Reason = this;
    }

    static {
        ɲ = EventQuit$Reason.ȑ();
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

