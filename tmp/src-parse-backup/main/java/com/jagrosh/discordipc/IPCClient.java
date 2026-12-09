/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package com.jagrosh.discordipc;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.jagrosh.discordipc.IPCListener;
import com.jagrosh.discordipc.entities.Callback;
import com.jagrosh.discordipc.entities.DiscordBuild;
import com.jagrosh.discordipc.entities.Packet;
import com.jagrosh.discordipc.entities.RichPresence;
import com.jagrosh.discordipc.entities.User;
import com.jagrosh.discordipc.entities.pipe.Pipe;
import com.jagrosh.discordipc.entities.pipe.PipeStatus;
import com.jagrosh.discordipc.exceptions.NoDiscordClientException;
import com.jagrosh.discordipc.impl.Backoff;
import java.io.Closeable;
import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class IPCClient
implements Closeable {
    private static final Logger LOGGER = LoggerFactory.getLogger(IPCClient.class);
    private final Backoff RECONNECT_TIME_MS = new Backoff(500L, 60000L);
    private final long clientId;
    private final boolean autoRegister;
    private final HashMap<String, Callback> callbacks = new HashMap();
    private final String applicationId;
    private final String optionalSteamId;
    private volatile Pipe pipe;
    private Logger forcedLogger = null;
    private IPCListener listener = null;
    private Thread readThread = null;
    private String encoding = "UTF-8";
    private long nextDelay = 0L;
    private boolean debugMode;
    private boolean verboseLogging;

    public IPCClient(long clientId, boolean debugMode, boolean verboseLogging, boolean autoRegister, String applicationId, String optionalSteamId) {
        this.clientId = clientId;
        this.debugMode = debugMode;
        this.verboseLogging = verboseLogging;
        this.applicationId = applicationId;
        this.autoRegister = autoRegister;
        this.optionalSteamId = optionalSteamId;
    }

    public IPCClient(long clientId, boolean debugMode, boolean verboseLogging, boolean autoRegister, String applicationId) {
        this(clientId, debugMode, verboseLogging, autoRegister, applicationId, null);
    }

    public IPCClient(long clientId, boolean debugMode, boolean verboseLogging) {
        this(clientId, debugMode, verboseLogging, false, null);
    }

    public IPCClient(long clientId, boolean debugMode, boolean autoRegister, String applicationId, String optionalSteamId) {
        this(clientId, debugMode, false, autoRegister, applicationId, optionalSteamId);
    }

    public IPCClient(long clientId, boolean debugMode, boolean autoRegister, String applicationId) {
        this(clientId, debugMode, autoRegister, applicationId, null);
    }

    public IPCClient(long clientId, boolean debugMode) {
        this(clientId, debugMode, false, null);
    }

    public IPCClient(long clientId, boolean autoRegister, String applicationId, String optionalSteamId) {
        this(clientId, false, autoRegister, applicationId, optionalSteamId);
    }

    public IPCClient(long clientId, boolean autoRegister, String applicationId) {
        this(clientId, autoRegister, applicationId, null);
    }

    public IPCClient(long clientId) {
        this(clientId, false, null);
    }

    private static int getPID() {
        String pr = ManagementFactory.getRuntimeMXBean().getName();
        return Integer.parseInt(pr.substring(0, pr.indexOf(64)));
    }

    public Logger getCurrentLogger(Logger instance) {
        return this.forcedLogger != null ? this.forcedLogger : instance;
    }

    public void setForcedLogger(Logger forcedLogger) {
        this.forcedLogger = forcedLogger;
    }

    public void setListener(IPCListener listener) {
        this.listener = listener;
        if (this.pipe != null) {
            this.pipe.setListener(listener);
        }
    }

    public String getApplicationId() {
        return this.applicationId;
    }

    public String getOptionalSteamId() {
        return this.optionalSteamId;
    }

    public boolean isAutoRegister() {
        return this.autoRegister;
    }

    public String getEncoding() {
        return this.encoding;
    }

    public void setEncoding(String encoding) {
        this.encoding = encoding;
    }

    public long getClientID() {
        return this.clientId;
    }

    public boolean isDebugMode() {
        return this.debugMode;
    }

    public void setDebugMode(boolean debugMode) {
        this.debugMode = debugMode;
    }

    public boolean isVerboseLogging() {
        return this.verboseLogging;
    }

    public void setVerboseLogging(boolean verboseLogging) {
        this.verboseLogging = verboseLogging;
    }

    public void connect(DiscordBuild ... discordBuildArray) throws NoDiscordClientException, InterruptedException {
        throw new NoDiscordClientException();
    }

    public void sendRichPresence(RichPresence presence) {
        this.sendRichPresence(presence, null);
    }

    public void sendRichPresence(RichPresence presence, Callback callback) {
        this.checkConnected(true);
        if (this.debugMode) {
            this.getCurrentLogger(LOGGER).info("[DEBUG] Sending RichPresence to discord: " + (presence == null ? null : presence.toDecodedJson(this.encoding)));
        }
        JsonObject finalObject = new JsonObject();
        JsonObject args = new JsonObject();
        finalObject.addProperty("cmd", "SET_ACTIVITY");
        args.addProperty("pid", (Number)IPCClient.getPID());
        args.add("activity", (JsonElement)(presence == null ? new JsonObject() : presence.toJson()));
        finalObject.add("args", (JsonElement)args);
        this.pipe.send(Packet.OpCode.FRAME, finalObject, callback);
    }

    public void registerSteamGame(String applicationId, String optionalSteamId) {
        if (this.pipe != null) {
            this.pipe.registerSteamGame(applicationId, optionalSteamId);
        }
    }

    public void registerApp(String applicationId, String command) {
        if (this.pipe != null) {
            this.pipe.registerApp(applicationId, command);
        }
    }

    public void subscribe(Event sub) {
        this.subscribe(sub, null);
    }

    public void subscribe(Event sub, Callback callback) {
        this.checkConnected(true);
        if (!sub.isSubscribable()) {
            throw new IllegalStateException("Cannot subscribe to " + (Object)((Object)sub) + " event!");
        }
        if (this.debugMode) {
            this.getCurrentLogger(LOGGER).info(String.format("[DEBUG] Subscribing to Event: %s", sub.name()));
        }
        JsonObject pipeData = new JsonObject();
        pipeData.addProperty("cmd", "SUBSCRIBE");
        pipeData.addProperty("evt", sub.name());
        this.pipe.send(Packet.OpCode.FRAME, pipeData, callback);
    }

    public void respondToJoinRequest(User user, ApprovalMode approvalMode, Callback callback) {
        this.checkConnected(true);
        if (user != null) {
            if (this.debugMode) {
                this.getCurrentLogger(LOGGER).info(String.format("[DEBUG] Sending response to %s as %s", user.getName(), approvalMode.name()));
            }
            JsonObject pipeData = new JsonObject();
            pipeData.addProperty("cmd", approvalMode == ApprovalMode.ACCEPT ? "SEND_ACTIVITY_JOIN_INVITE" : "CLOSE_ACTIVITY_JOIN_REQUEST");
            JsonObject args = new JsonObject();
            args.addProperty("user_id", user.getId());
            pipeData.add("args", (JsonElement)args);
            this.pipe.send(Packet.OpCode.FRAME, pipeData, callback);
        }
    }

    public void respondToJoinRequest(User user, ApprovalMode approvalMode) {
        this.respondToJoinRequest(user, approvalMode, null);
    }

    public PipeStatus getStatus() {
        if (this.pipe == null) {
            return PipeStatus.UNINITIALIZED;
        }
        return this.pipe.getStatus();
    }

    @Override
    public void close() {
        block2: {
            this.checkConnected(true);
            try {
                this.pipe.close();
            }
            catch (IOException e) {
                if (!this.debugMode) break block2;
                this.getCurrentLogger(LOGGER).info(String.format("[DEBUG] Failed to close pipe: %s", e));
            }
        }
    }

    public DiscordBuild getDiscordBuild() {
        if (this.pipe == null) {
            return null;
        }
        return this.pipe.getDiscordBuild();
    }

    public User getCurrentUser() {
        if (this.pipe == null) {
            return null;
        }
        return this.pipe.getCurrentUser();
    }

    private void checkConnected(boolean connected) {
        if (connected && this.getStatus() != PipeStatus.CONNECTED) {
            throw new IllegalStateException(String.format("IPCClient (ID: %d) is not connected!", this.clientId));
        }
        if (!connected && this.getStatus() == PipeStatus.CONNECTED) {
            throw new IllegalStateException(String.format("IPCClient (ID: %d) is already connected!", this.clientId));
        }
    }

    private void startReading() {
        final IPCClient localInstance = this;
        this.readThread = new Thread(new Runnable(){

            @Override
            public void run() {
                IPCClient.this.readPipe(localInstance);
            }
        }, "IPCClient-Reader");
        this.readThread.setDaemon(true);
        if (this.debugMode) {
            this.getCurrentLogger(LOGGER).info("[DEBUG] Starting IPCClient reading thread!");
        }
        this.readThread.start();
    }

// [decompilation] body replaced: obfuscated control flow
    private void readPipe(IPCClient instance) {

    }
    private void updateReconnectTime() {
        this.nextDelay = System.currentTimeMillis() + this.RECONNECT_TIME_MS.nextDelay();
    }

    public static enum Event {
        NULL(false),
        READY(false),
        ERROR(false),
        ACTIVITY_JOIN(true),
        ACTIVITY_SPECTATE(true),
        ACTIVITY_JOIN_REQUEST(true),
        UNKNOWN(false);

        private final boolean subscribable;

        private Event(boolean subscribable) {
            this.subscribable = subscribable;
        }

        static Event of(String str) {
            if (str == null) {
                return NULL;
            }
            for (Event s : Event.values()) {
                if (s == UNKNOWN || !s.name().equalsIgnoreCase(str)) continue;
                return s;
            }
            return UNKNOWN;
        }

        public boolean isSubscribable() {
            return this.subscribable;
        }
    }

    public static enum ApprovalMode {
        ACCEPT,
        DENY;

    }
}

