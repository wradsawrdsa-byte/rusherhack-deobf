package org.rusherhack.local;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.rusherhack.core.locale.Language;

public final class LocalResources {
   private LocalResources() {
   }

   private static List<String> names() throws IOException {
      InputStream var0 = LocalResources.class.getResourceAsStream("/local-resources/index.txt");

      List var1;
      try {
         if (var0 == null) {
            throw new FileNotFoundException("Resource index missing");
         }

         var1 = new String(var0.readAllBytes(), StandardCharsets.UTF_8).lines().filter(var0x -> !var0x.isBlank()).toList();
      } catch (Throwable var4) {
         if (var0 != null) {
            try {
               var0.close();
            } catch (Throwable var3) {
               var4.addSuppressed(var3);
            }
         }

         throw var4;
      }

      var0.close();
      return var1;
   }

   public static void install() {
      Path var0 = Path.of("rusherhack").toAbsolutePath().normalize();

      try {
         for (String var2 : names()) {
            Path var3 = var0.resolve(var2).normalize();
            if (!var3.startsWith(var0)) {
               throw new IOException("Invalid resource path");
            }

            if (!Files.exists(var3)) {
               Files.createDirectories(var3.getParent());
               InputStream var4 = LocalResources.class.getResourceAsStream("/local-resources/" + var2);

               try {
                  if (var4 == null) {
                     throw new FileNotFoundException(var2);
                  }

                  Files.copy(var4, var3);
               } catch (Throwable var8) {
                  if (var4 != null) {
                     try {
                        var4.close();
                     } catch (Throwable var7) {
                        var8.addSuppressed(var7);
                     }
                  }

                  throw var8;
               }

               var4.close();
            }
         }
      } catch (IOException var9) {
         throw new IllegalStateException("Could not install resources", var9);
      }
   }

   public static String find(String var0) throws IOException {
      if (var0 != null && !var0.contains("..") && !var0.contains("\\")) {
         for (String var2 : names()) {
            if (var0.endsWith("/" + var2) || var0.endsWith("/" + Path.of(var2).getFileName())) {
               return var2;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public static void languages(Map var0) {
      Language var1 = new Language(Locale.US);
      loadLanguage(var1);
      var0.put(var1, null);
   }

   public static void loadLanguage(Language var0) {
      try {
         InputStream var1 = LocalResources.class.getResourceAsStream("/local-resources/cache/languages/en-US.lang");

         try {
            if (var1 == null) {
               throw new FileNotFoundException("English language resource missing");
            }

            String var3;
            try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8))) {
               while ((var3 = var2.readLine()) != null) {
                  if (!var3.isBlank() && !var3.startsWith("#")) {
                     int var4 = var3.indexOf(61);
                     if (var4 > 0) {
                        var0.add(var3.substring(0, var4), var3.substring(var4 + 1));
                     }
                  }
               }
            }
         } catch (Throwable var8) {
            if (var1 != null) {
               try {
                  var1.close();
               } catch (Throwable var5) {
                  var8.addSuppressed(var5);
               }
            }

            throw var8;
         }

         var1.close();
      } catch (IOException var9) {
         throw new IllegalStateException("Could not read bundled language", var9);
      }
   }
}
