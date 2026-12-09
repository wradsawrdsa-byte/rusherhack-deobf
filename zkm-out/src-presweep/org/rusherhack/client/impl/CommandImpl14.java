package org.rusherhack.client.impl;

import java.io.File;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import net.minecraft.class_151;
import net.minecraft.class_156;
import net.minecraft.class_156.class_158;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;

public final class CommandImpl14 extends Command {
   private static final long b = 117379361534739L;
   private static final Map g = new HashMap(13);

   @CommandExecutor
   @CommandExecutor$Argument("subfolder")
   private String Module_CC334E(Optional<String> var1) {
      long var2 = b ^ 93709348234193L;
      String var4 = Rusherhack$130.ɖ();
      Optional var6 = var1;
      if (var4 != null) {
         if (!Optional.isEmpty()) {
            new File();
            this(var6, (String)Optional.get());
            Path.resolve((String)Optional.get());
            File var10006 = Path.toFile();
            File var10007 = new File();
            this(var6, (String)Optional.get());
            Set.of(var10006, var10007, var10007);
            Iterator var7 = Set.iterator();

            label33:
            while (Iterator.hasNext()) {
               Object var10009 = Iterator.next();

               do {
                  File var5;
                  var10009 = var5 = (File)var10009;
                  File var10010 = File.exists();
                  if (var4 != null) {
                     if (var10010 == false) {
                        continue label33;
                     }

                     var10010 = var5;
                     File.isDirectory();
                  }

                  if (var10010 == false) {
                     continue label33;
                  }

                  class_156.method_668();
                  class_158.method_672(var5);
                  int var10011 = 8469;
                  long var10012 = 5475814581757670407L ^ var2;
               } while (var4 == null);

               return org.rusherhack.client.RusherhackImpl15.CommandImpl4("REx[xQ=SrYyPo");
            }

            return PlayerMessage.$("\u0007\u0007-\f$\u001aa\f.\r2H/\u00075H$\u0010(\u001b5");
         }

         class_156.method_668();
         class_158.method_672(org.rusherhack.client.RusherhackImpl49.ˠ);
      }

      return PlayerMessage.$("\u000e\u0018$\u0006$\fa\u000e.\u0004%\r3");
   }

   public CommandImpl14() {
      int var10001 = 3 >> 1;
      super(
         org.rusherhack.client.RusherhackImpl15.CommandImpl4("ZmPsSrYyPo"),
         PlayerMessage.$("'1\r/\u001ba\ta\u000e.\u0004%\r3H5\u0007a\u001c)\ra\u001a4\u001b)\r3\u0000 \u000b*H%\u00013\r\"\u001c.\u001a8")
      );
      int var10003 = 1;
      String[] var1 = new String[var10001];
      var10003 = true;
      var10003 = 2 & 5;
      boolean var10005 = true;
      var1[var10003] = org.rusherhack.client.RusherhackImpl15.CommandImpl4("SrYyPo");
      AbstractCommand.addAliases(var1);
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
