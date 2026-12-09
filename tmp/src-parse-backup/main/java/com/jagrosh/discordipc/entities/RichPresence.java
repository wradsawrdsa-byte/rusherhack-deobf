/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 */
package com.jagrosh.discordipc.entities;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;

public class RichPresence {
    private final String state;
    private final String details;
    private final long startTimestamp;
    private final long endTimestamp;
    private final String largeImageKey;
    private final String largeImageText;
    private final String smallImageKey;
    private final String smallImageText;
    private final String partyId;
    private final int partySize;
    private final int partyMax;
    private final int partyPrivacy;
    private final String matchSecret;
    private final String joinSecret;
    private final String spectateSecret;
    private final JsonArray buttons;
    private final boolean instance;

    public RichPresence(String state, String details, long startTimestamp, long endTimestamp, String largeImageKey, String largeImageText, String smallImageKey, String smallImageText, String partyId, int partySize, int partyMax, int partyPrivacy, String matchSecret, String joinSecret, String spectateSecret, JsonArray buttons, boolean instance) {
        this.state = state;
        this.details = details;
        this.startTimestamp = startTimestamp;
        this.endTimestamp = endTimestamp;
        this.largeImageKey = largeImageKey;
        this.largeImageText = largeImageText;
        this.smallImageKey = smallImageKey;
        this.smallImageText = smallImageText;
        this.partyId = partyId;
        this.partySize = partySize;
        this.partyMax = partyMax;
        this.partyPrivacy = partyPrivacy;
        this.matchSecret = matchSecret;
        this.joinSecret = joinSecret;
        this.spectateSecret = spectateSecret;
        this.buttons = buttons;
        this.instance = instance;
    }

    public JsonObject toJson() {
        JsonObject timestamps = new JsonObject();
        JsonObject assets = new JsonObject();
        JsonObject party = new JsonObject();
        JsonObject secrets = new JsonObject();
        JsonObject finalObject = new JsonObject();
        if (this.startTimestamp > 0L) {
            timestamps.addProperty("start", (Number)this.startTimestamp);
            if (this.endTimestamp > this.startTimestamp) {
                timestamps.addProperty("end", (Number)this.endTimestamp);
            }
        }
        if (this.largeImageKey != null && !this.largeImageKey.isEmpty()) {
            assets.addProperty("large_image", this.largeImageKey);
            if (this.largeImageText != null && !this.largeImageText.isEmpty()) {
                assets.addProperty("large_text", this.largeImageText);
            }
        }
        if (this.smallImageKey != null && !this.smallImageKey.isEmpty()) {
            assets.addProperty("small_image", this.smallImageKey);
            if (this.smallImageText != null && !this.smallImageText.isEmpty()) {
                assets.addProperty("small_text", this.smallImageText);
            }
        }
        if (this.partyId != null && !this.partyId.isEmpty() || this.partySize > 0 && this.partyMax > 0 || this.partyPrivacy >= 0) {
            if (this.partyId != null && !this.partyId.isEmpty()) {
                party.addProperty("id", this.partyId);
            }
            JsonArray partyData = new JsonArray();
            if (this.partySize > 0) {
                partyData.add((JsonElement)new JsonPrimitive((Number)this.partySize));
                if (this.partyMax >= this.partySize) {
                    partyData.add((JsonElement)new JsonPrimitive((Number)this.partyMax));
                }
            }
            party.add("size", (JsonElement)partyData);
            if (this.partyPrivacy >= 0) {
                party.add("privacy", (JsonElement)new JsonPrimitive((Number)this.partyPrivacy));
            }
        }
        if (this.joinSecret != null && !this.joinSecret.isEmpty()) {
            secrets.addProperty("join", this.joinSecret);
        }
        if (this.spectateSecret != null && !this.spectateSecret.isEmpty()) {
            secrets.addProperty("spectate", this.spectateSecret);
        }
        if (this.matchSecret != null && !this.matchSecret.isEmpty()) {
            secrets.addProperty("match", this.matchSecret);
        }
        if (this.state != null && !this.state.isEmpty()) {
            finalObject.addProperty("state", this.state);
        }
        if (this.details != null && !this.details.isEmpty()) {
            finalObject.addProperty("details", this.details);
        }
        if (timestamps.has("start")) {
            finalObject.add("timestamps", (JsonElement)timestamps);
        }
        if (assets.has("large_image")) {
            finalObject.add("assets", (JsonElement)assets);
        }
        if (party.has("id")) {
            finalObject.add("party", (JsonElement)party);
        }
        if (secrets.has("join") || secrets.has("spectate") || secrets.has("match")) {
            finalObject.add("secrets", (JsonElement)secrets);
        }
        if (this.buttons != null && !this.buttons.isJsonNull() && this.buttons.size() > 0 && this.buttons.size() < 3) {
            finalObject.add("buttons", (JsonElement)this.buttons);
        }
        finalObject.addProperty("instance", Boolean.valueOf(this.instance));
        return finalObject;
    }

    public String toDecodedJson(String encoding) {
        try {
            return new String(this.toJson().toString().getBytes(encoding));
        }
        catch (Exception ex) {
            return this.toJson().toString();
        }
    }

    public static class Builder {
        private String state;
        private String details;
        private long startTimestamp;
        private long endTimestamp;
        private String largeImageKey;
        private String largeImageText;
        private String smallImageKey;
        private String smallImageText;
        private String partyId;
        private int partySize;
        private int partyMax;
        private int partyPrivacy;
        private String matchSecret;
        private String joinSecret;
        private String spectateSecret;
        private JsonArray buttons;
        private boolean instance;

        public RichPresence build() {
            return new RichPresence(this.state, this.details, this.startTimestamp, this.endTimestamp, this.largeImageKey, this.largeImageText, this.smallImageKey, this.smallImageText, this.partyId, this.partySize, this.partyMax, this.partyPrivacy, this.matchSecret, this.joinSecret, this.spectateSecret, this.buttons, this.instance);
        }

        public Builder setState(String state) {
            this.state = state;
            return this;
        }

        public Builder setDetails(String details) {
            this.details = details;
            return this;
        }

        public Builder setStartTimestamp(long startTimestamp) {
            this.startTimestamp = startTimestamp;
            return this;
        }

        public Builder setEndTimestamp(long endTimestamp) {
            this.endTimestamp = endTimestamp;
            return this;
        }

        public Builder setLargeImage(String largeImageKey, String largeImageText) {
            this.largeImageKey = largeImageKey;
            this.largeImageText = largeImageText;
            return this;
        }

        public Builder setLargeImage(String largeImageKey) {
            return this.setLargeImage(largeImageKey, null);
        }

        public Builder setSmallImage(String smallImageKey, String smallImageText) {
            this.smallImageKey = smallImageKey;
            this.smallImageText = smallImageText;
            return this;
        }

        public Builder setSmallImage(String smallImageKey) {
            return this.setSmallImage(smallImageKey, null);
        }

        public Builder setParty(String partyId, int partySize, int partyMax, int partyPrivacy) {
            this.partyId = partyId;
            this.partySize = partySize;
            this.partyMax = partyMax;
            this.partyPrivacy = partyPrivacy;
            return this;
        }

        public Builder setMatchSecret(String matchSecret) {
            this.matchSecret = matchSecret;
            return this;
        }

        public Builder setJoinSecret(String joinSecret) {
            this.joinSecret = joinSecret;
            return this;
        }

        public Builder setSpectateSecret(String spectateSecret) {
            this.spectateSecret = spectateSecret;
            return this;
        }

        public Builder setButtons(JsonArray buttons) {
            this.buttons = buttons;
            return this;
        }

        public Builder setInstance(boolean instance) {
            this.instance = instance;
            return this;
        }
    }
}

