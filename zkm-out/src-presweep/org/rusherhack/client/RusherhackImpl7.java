package org.rusherhack.client;

import java.io.File;
import java.io.Serializable;
import java.util.Locale;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.render.RenderImpl4;

public final class RusherhackImpl7 {
   public static final File Rusherhack$152;
   public static final File ʯ = new File(System.getProperty(InputBuilder.$("\\GLF\u0007\\FYL")), RenderImpl4.Module_1A2A56("6\u0007m\u0006p\u0010j\u001dy\u0016s"));

   public static File Ȕ() {
      int[] var2 = AutoCloseableImpl.Rusherhack$42();
      File var3 = new File(Rusherhack$152, InputBuilder.$("DHGZCFFM"));
      File var10001 = File.exists();
      if (var2 != null) {
         if (var10001 != false) {
            return var3;
         }

         var10001 = var3 = new File(ʯ, RenderImpl4.Module_1A2A56("\u0005y\u0006k\u0002w\u0007|"));
         if (var2 == null) {
            return var10001;
         }

         File.exists();
      }

      return var10001 == false ? null : var3;
   }

   public static File Á() {
      int[] var2 = AutoCloseableImpl.Rusherhack$42();
      File var3 = new File(Rusherhack$152, InputBuilder.$("AZQ[ZHYL"));
      File var10001 = File.exists();
      if (var2 != null) {
         if (var10001 != false) {
            return var3;
         }

         var10001 = var3 = new File(ʯ, RenderImpl4.Module_1A2A56("\u0000k\u0010j\u001by\u0018}"));
         if (var2 == null) {
            return var10001;
         }

         File.exists();
      }

      return var10001 == false ? null : var3;
   }

   static {
      System.getProperty(InputBuilder.$("FG\u0007ZHYL"));
      String var11 = String.toLowerCase(Locale.ROOT);
      File var12 = ʯ;
      Serializable var10002;
      if (String.contains(RenderImpl4.Module_1A2A56("o\u001cv"))) {
         String var13 = System.getProperty(InputBuilder.$("\\GLF\u0007\\FYL")) + File.separator + "AppData" + File.separator + "Local";
         var10002 = new File(var13, "rusherhack");
      } else {
         var10002 = var11;
         if (String.contains(RenderImpl4.Module_1A2A56("t\u001cv\u0000`"))) {
            String var15;
            if ((var15 = System.getenv(InputBuilder.$("qpnkmu}uv|fyl"))) == null) {
               var15 = System.getProperty(RenderImpl4.Module_1A2A56("m\u0006}\u00076\u001dw\u0018}")) + File.separator + ".local" + File.separator + "share";
            }

            new File(var15, "rusherhack");
         } else if (String.contains(InputBuilder.$("DUJ"))) {
            String var16 = System.getProperty(RenderImpl4.Module_1A2A56("m\u0006}\u00076\u001dw\u0018}")) + File.separator + "Library" + File.separator + "Application Support";
            var12 = new File(var16, "rusherhack");
         }
      }

      Rusherhack$152 = var10002;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
