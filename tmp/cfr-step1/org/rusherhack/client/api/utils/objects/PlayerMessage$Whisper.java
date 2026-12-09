/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.objects;

import org.rusherhack.client.api.utils.objects.PlayerMessage;

public final class PlayerMessage$Whisper
extends PlayerMessage {
    private final String ү;

    public String getRecipient() {
        return this.ү;
    }

    public PlayerMessage$Whisper(String string, String string2, String object) {
        PlayerMessage$Whisper playerMessage$Whisper = object2;
        Object object2 = object;
        object = playerMessage$Whisper;
        ((PlayerMessage)object)(string, (String)object2);
        ((PlayerMessage$Whisper)object).ү = string2;
    }
}

