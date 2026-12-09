package com.jagrosh.discordipc.entities.pipe;

import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.entities.Callback;
import com.jagrosh.discordipc.entities.Packet;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import org.newsclub.net.unix.AFUNIXSocket;
import org.newsclub.net.unix.AFUNIXSocketAddress;
import org.rusherhack.local.LocalAccess;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UnixPipe extends Pipe {
   private static final Logger LOGGER = LoggerFactory.getLogger(UnixPipe.class);
   private final AFUNIXSocket socket = AFUNIXSocket.newInstance();

   UnixPipe(IPCClient ipcClient, HashMap<String, Callback> callbacks, File location) throws IOException {
      super(ipcClient, callbacks);
      this.socket.connect(AFUNIXSocketAddress.of(location));
   }

   @Override
   public Packet read() throws IOException, JsonParseException {
      InputStream is = this.socket.getInputStream();

      while ((this.status == PipeStatus.CONNECTED || this.status == PipeStatus.CLOSING) && is.available() == 0) {
         try {
            Thread.sleep(50L);
         } catch (InterruptedException var7) {
         }
      }

      if (this.status == PipeStatus.DISCONNECTED) {
         throw new IOException("Disconnected!");
      } else if (this.status == PipeStatus.CLOSED) {
         return new Packet(Packet.OpCode.CLOSE, null, this.ipcClient.getEncoding());
      } else {
         byte[] d = new byte[8];
         int readResult = is.read(d);
         ByteBuffer bb = ByteBuffer.wrap(d);
         if (this.ipcClient.isDebugMode() && this.ipcClient.isVerboseLogging()) {
            this.ipcClient.getCurrentLogger(LOGGER).info(String.format("[DEBUG] Read Byte Data: %s with result %s", new String(d), readResult));
         }

         Packet.OpCode op = Packet.OpCode.values()[Integer.reverseBytes(bb.getInt())];
         d = new byte[Integer.reverseBytes(bb.getInt())];
         int reversedResult = is.read(d);
         if (this.ipcClient.isDebugMode() && this.ipcClient.isVerboseLogging()) {
            this.ipcClient.getCurrentLogger(LOGGER).info(String.format("[DEBUG] Read Reversed Byte Data: %s with result %s", new String(d), reversedResult));
         }

         return this.receive(op, d);
      }
   }

   @Override
   public void write(byte[] b) throws IOException {
      this.socket.getOutputStream().write(b);
   }

   @Override
   public void close() throws IOException {
      if (this.ipcClient.isDebugMode()) {
         this.ipcClient.getCurrentLogger(LOGGER).info("[DEBUG] Closing IPC pipe...");
      }

      this.status = PipeStatus.CLOSING;
      this.send(Packet.OpCode.CLOSE, new JsonObject());
      this.status = PipeStatus.CLOSED;
      this.socket.close();
   }

   public boolean mkdir(String path) {
      File file = new File(path);
      return file.exists() && file.isDirectory() || file.mkdir();
   }

   @Override
   public void registerApp(String applicationId, String command) {
      String home = System.getenv("HOME");
      if (home == null) {
         throw new RuntimeException("Unable to find user HOME directory");
      } else {
         if (command == null) {
            try {
               command = Files.readSymbolicLink(Paths.get("/proc/self/exe")).toString();
            } catch (Exception var14) {
               throw new RuntimeException("Unable to get current exe path from /proc/self/exe", var14);
            }
         }

         String desktopFile = "[Desktop Entry]\nName=Game "
            + applicationId
            + "\nExec="
            + command
            + " %%u\nType=Application\nNoDisplay=true\nCategories=Discord;Games;\nMimeType=x-scheme-handler/discord-"
            + applicationId
            + ";\n";
         String desktopFileName = "/discord-" + applicationId + ".desktop";
         String desktopFilePath = home + "/.local";
         if (this.mkdir(desktopFilePath)) {
            this.ipcClient.getCurrentLogger(LOGGER).warn("[DEBUG] Failed to create directory '" + desktopFilePath + "', may already exist");
         }

         desktopFilePath = desktopFilePath + "/share";
         if (this.mkdir(desktopFilePath)) {
            this.ipcClient.getCurrentLogger(LOGGER).warn("[DEBUG] Failed to create directory '" + desktopFilePath + "', may already exist");
         }

         desktopFilePath = desktopFilePath + "/applications";
         if (this.mkdir(desktopFilePath)) {
            this.ipcClient.getCurrentLogger(LOGGER).warn("[DEBUG] Failed to create directory '" + desktopFilePath + "', may already exist");
         }

         desktopFilePath = desktopFilePath + desktopFileName;

         try {
            FileWriter fileWriter = new FileWriter(desktopFilePath);

            try {
               fileWriter.write(desktopFile);
            } catch (Throwable var12) {
               try {
                  fileWriter.close();
               } catch (Throwable var10) {
                  var12.addSuppressed(var10);
               }

               throw var12;
            }

            fileWriter.close();
         } catch (Exception var13) {
            throw new RuntimeException("Failed to write desktop info into '" + desktopFilePath + "'");
         }

         String xdgMimeCommand = "xdg-mime default discord-" + applicationId + ".desktop x-scheme-handler/discord-" + applicationId;

         try {
            ProcessBuilder processBuilder = new ProcessBuilder(xdgMimeCommand.split(" "));
            processBuilder.environment();
            int result = LocalAccess.start(processBuilder).waitFor();
            if (result < 0) {
               throw new Exception("xdg-mime returned " + result);
            }
         } catch (Exception var11) {
            throw new RuntimeException("Failed to register mime handler", var11);
         }
      }
   }

   @Override
   public void registerSteamGame(String applicationId, String steamId) {
      this.registerApp(applicationId, "xdg-open steam://rungameid/" + steamId);
   }
}
