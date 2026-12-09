package com.jagrosh.discordipc;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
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

public final class IPCClient implements Closeable {
   private static final Logger LOGGER = LoggerFactory.getLogger(IPCClient.class);
   private final Backoff RECONNECT_TIME_MS = new Backoff(500L, 60000L);
   private final long clientId;
   private final boolean autoRegister;
   private final HashMap<String, Callback> callbacks = new HashMap<>();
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

   public void connect(DiscordBuild... var1) throws NoDiscordClientException, InterruptedException {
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
      args.addProperty("pid", getPID());
      args.add("activity", presence == null ? new JsonObject() : presence.toJson());
      finalObject.add("args", args);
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

   public void subscribe(IPCClient.Event sub) {
      this.subscribe(sub, null);
   }

   public void subscribe(IPCClient.Event sub, Callback callback) {
      this.checkConnected(true);
      if (!sub.isSubscribable()) {
         throw new IllegalStateException("Cannot subscribe to " + sub + " event!");
      } else {
         if (this.debugMode) {
            this.getCurrentLogger(LOGGER).info(String.format("[DEBUG] Subscribing to Event: %s", sub.name()));
         }

         JsonObject pipeData = new JsonObject();
         pipeData.addProperty("cmd", "SUBSCRIBE");
         pipeData.addProperty("evt", sub.name());
         this.pipe.send(Packet.OpCode.FRAME, pipeData, callback);
      }
   }

   public void respondToJoinRequest(User user, IPCClient.ApprovalMode approvalMode, Callback callback) {
      this.checkConnected(true);
      if (user != null) {
         if (this.debugMode) {
            this.getCurrentLogger(LOGGER).info(String.format("[DEBUG] Sending response to %s as %s", user.getName(), approvalMode.name()));
         }

         JsonObject pipeData = new JsonObject();
         pipeData.addProperty("cmd", approvalMode == IPCClient.ApprovalMode.ACCEPT ? "SEND_ACTIVITY_JOIN_INVITE" : "CLOSE_ACTIVITY_JOIN_REQUEST");
         JsonObject args = new JsonObject();
         args.addProperty("user_id", user.getId());
         pipeData.add("args", args);
         this.pipe.send(Packet.OpCode.FRAME, pipeData, callback);
      }
   }

   public void respondToJoinRequest(User user, IPCClient.ApprovalMode approvalMode) {
      this.respondToJoinRequest(user, approvalMode, null);
   }

   public PipeStatus getStatus() {
      return this.pipe == null ? PipeStatus.UNINITIALIZED : this.pipe.getStatus();
   }

   @Override
   public void close() {
      this.checkConnected(true);

      try {
         this.pipe.close();
      } catch (IOException var2) {
         if (this.debugMode) {
            this.getCurrentLogger(LOGGER).info(String.format("[DEBUG] Failed to close pipe: %s", var2));
         }
      }
   }

   public DiscordBuild getDiscordBuild() {
      return this.pipe == null ? null : this.pipe.getDiscordBuild();
   }

   public User getCurrentUser() {
      return this.pipe == null ? null : this.pipe.getCurrentUser();
   }

   private void checkConnected(boolean connected) {
      if (connected && this.getStatus() != PipeStatus.CONNECTED) {
         throw new IllegalStateException(String.format("IPCClient (ID: %d) is not connected!", this.clientId));
      } else if (!connected && this.getStatus() == PipeStatus.CONNECTED) {
         throw new IllegalStateException(String.format("IPCClient (ID: %d) is already connected!", this.clientId));
      }
   }

   private void startReading() {
      this.readThread = new Thread(new Runnable() {
         @Override
         public void run() {
            IPCClient.this.readPipe(IPCClient.this);
         }
      }, "IPCClient-Reader");
      this.readThread.setDaemon(true);
      if (this.debugMode) {
         this.getCurrentLogger(LOGGER).info("[DEBUG] Starting IPCClient reading thread!");
      }

      this.readThread.start();
   }

   private void readPipe(IPCClient instance) {
      try {
         while (true) {
            Packet p;
            if ((p = this.pipe.read()).getOp() != Packet.OpCode.CLOSE) {
               JsonObject json = p.getJson();
               if (json != null) {
                  IPCClient.Event event = IPCClient.Event.of(
                     json.has("evt") && !json.get("evt").isJsonNull() ? json.getAsJsonPrimitive("evt").getAsString() : null
                  );
                  String nonce = json.has("nonce") && !json.get("nonce").isJsonNull() ? json.getAsJsonPrimitive("nonce").getAsString() : null;
                  switch (event) {
                     case NULL:
                        if (nonce != null && this.callbacks.containsKey(nonce)) {
                           this.callbacks.remove(nonce).succeed(p);
                        }
                        break;
                     case ERROR:
                        if (nonce != null && this.callbacks.containsKey(nonce)) {
                           this.callbacks
                              .remove(nonce)
                              .fail(
                                 json.has("data") && json.getAsJsonObject("data").has("message")
                                    ? json.getAsJsonObject("data").getAsJsonObject("message").getAsString()
                                    : null
                              );
                        }
                        break;
                     case ACTIVITY_JOIN:
                        if (this.debugMode) {
                           this.getCurrentLogger(LOGGER).info("[DEBUG] Reading thread received a 'join' event.");
                        }
                        break;
                     case ACTIVITY_SPECTATE:
                        if (this.debugMode) {
                           this.getCurrentLogger(LOGGER).info("[DEBUG] Reading thread received a 'spectate' event.");
                        }
                        break;
                     case ACTIVITY_JOIN_REQUEST:
                        if (this.debugMode) {
                           this.getCurrentLogger(LOGGER).info("[DEBUG] Reading thread received a 'join request' event.");
                        }
                        break;
                     case UNKNOWN:
                        if (this.debugMode) {
                           this.getCurrentLogger(LOGGER)
                              .info("[DEBUG] Reading thread encountered an event with an unknown type: " + json.getAsJsonPrimitive("evt").getAsString());
                        }
                  }

                  if (this.listener != null && json.has("cmd") && json.getAsJsonPrimitive("cmd").getAsString().equals("DISPATCH")) {
                     try {
                        JsonObject data = json.getAsJsonObject("data");
                        switch (IPCClient.Event.of(json.getAsJsonPrimitive("evt").getAsString())) {
                           case ACTIVITY_JOIN:
                              this.listener.onActivityJoin(instance, data.getAsJsonPrimitive("secret").getAsString());
                              break;
                           case ACTIVITY_SPECTATE:
                              this.listener.onActivitySpectate(instance, data.getAsJsonPrimitive("secret").getAsString());
                              break;
                           case ACTIVITY_JOIN_REQUEST:
                              JsonObject u = data.getAsJsonObject("user");
                              User user = new User(
                                 u.getAsJsonPrimitive("username").getAsString(),
                                 u.has("global_name") && u.get("global_name").isJsonPrimitive() ? u.getAsJsonPrimitive("global_name").getAsString() : null,
                                 u.has("discriminator") && u.get("discriminator").isJsonPrimitive() ? u.getAsJsonPrimitive("discriminator").getAsString() : "0",
                                 Long.parseLong(u.getAsJsonPrimitive("id").getAsString()),
                                 u.has("avatar") && u.get("avatar").isJsonPrimitive() ? u.getAsJsonPrimitive("avatar").getAsString() : null
                              );
                              this.listener.onActivityJoinRequest(instance, data.has("secret") ? data.getAsJsonObject("secret").getAsString() : null, user);
                        }
                     } catch (Exception var9) {
                        this.getCurrentLogger(LOGGER).error(String.format("Exception when handling event: %s", var9));
                     }
                  }
               }
            } else {
               this.pipe.setStatus(PipeStatus.DISCONNECTED);
               if (this.listener != null) {
                  this.listener.onClose(instance, p.getJson());
               }
               break;
            }
         }
      } catch (JsonParseException | IOException var10) {
         this.getCurrentLogger(LOGGER).error(String.format("Reading thread encountered an Exception: %s", var10));
         this.pipe.setStatus(PipeStatus.DISCONNECTED);
         if (this.listener != null) {
            this.RECONNECT_TIME_MS.reset();
            this.updateReconnectTime();
            this.listener.onDisconnect(instance, var10);
         }
      }
   }

   private void updateReconnectTime() {
      this.nextDelay = System.currentTimeMillis() + this.RECONNECT_TIME_MS.nextDelay();
   }

   public static enum ApprovalMode {
      ACCEPT,
      DENY;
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

      static IPCClient.Event of(String str) {
         if (str == null) {
            return NULL;
         } else {
            for (IPCClient.Event s : values()) {
               if (s != UNKNOWN && s.name().equalsIgnoreCase(str)) {
                  return s;
               }
            }

            return UNKNOWN;
         }
      }

      public boolean isSubscribable() {
         return this.subscribable;
      }
   }
}
