package com.jagrosh.discordipc.entities.pipe;

import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.entities.Callback;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

public class MacPipe extends UnixPipe {
   MacPipe(IPCClient ipcClient, HashMap<String, Callback> callbacks, File location) throws IOException {
      super(ipcClient, callbacks, location);
   }

   private void registerCommand(String applicationId, String command) {
      String home = System.getenv("HOME");
      if (home == null) {
         throw new RuntimeException("Unable to find user HOME directory");
      } else {
         String path = home + "/Library/Application Support/discord";
         if (!this.mkdir(path)) {
            throw new RuntimeException("Failed to create directory '" + path + "'");
         } else {
            path = path + "/games";
            if (!this.mkdir(path)) {
               throw new RuntimeException("Failed to create directory '" + path + "'");
            } else {
               path = path + "/" + applicationId + ".json";

               try {
                  FileWriter fileWriter = new FileWriter(path);

                  try {
                     fileWriter.write("{\"command\": \"" + command + "\"}");
                  } catch (Throwable var9) {
                     try {
                        fileWriter.close();
                     } catch (Throwable var8) {
                        var9.addSuppressed(var8);
                     }

                     throw var9;
                  }

                  fileWriter.close();
               } catch (Exception var10) {
                  throw new RuntimeException("Failed to write fame info into '" + path + "'");
               }
            }
         }
      }
   }

   private void registerUrl(String applicationId) {
      throw new UnsupportedOperationException("MacOS URL registration is not supported at this time.");
   }

   @Override
   public void registerApp(String applicationId, String command) {
      try {
         if (command != null) {
            this.registerCommand(applicationId, command);
         } else {
            this.registerUrl(applicationId);
         }
      } catch (Exception var4) {
         throw new RuntimeException("Failed to register " + (command == null ? "url" : "command"), var4);
      }
   }

   @Override
   public void registerSteamGame(String applicationId, String steamId) {
      this.registerApp(applicationId, "steam://rungameid/" + steamId);
   }
}
