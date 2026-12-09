/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.events.player;

public final class EventInteract$Action
extends Enum<EventInteract$Action> {
    public static final /* enum */ EventInteract$Action INTERACT = new EventInteract$Action();
    public static final /* enum */ EventInteract$Action ATTACK = new EventInteract$Action();
    private static final /* synthetic */ EventInteract$Action[] Р;
    public static final /* enum */ EventInteract$Action INTERACT_AT = new EventInteract$Action();

    public static EventInteract$Action[] values() {
        return (EventInteract$Action[])Р.clone();
    }

    private static EventInteract$Action[] Ĥ() {
        EventInteract$Action[] eventInteract$ActionArray = new EventInteract$Action[3];
        eventInteract$ActionArray[5 >> 3] = INTERACT;
        eventInteract$ActionArray[3 >> 1] = ATTACK;
        eventInteract$ActionArray[2] = INTERACT_AT;
        return eventInteract$ActionArray;
    }

    private EventInteract$Action() {
        int n2 = n;
        EventInteract$Action eventInteract$Action = this;
    }

    static {
        Р = EventInteract$Action.Ĥ();
    }

    public static EventInteract$Action valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(EventInteract$Action.class, string2);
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

