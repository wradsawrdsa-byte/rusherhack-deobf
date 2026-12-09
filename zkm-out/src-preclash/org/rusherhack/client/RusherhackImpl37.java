package org.rusherhack.client;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.SharedConstants;
import net.minecraft.WorldVersion;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.render.RenderImpl3;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.net.fabricmc.mapping.reader.v2.TinyV2Factory;

public final class RusherhackImpl37 {
   private static boolean Rusherhack$13;
   public static final Map<String, String> field_0120 = new HashMap<>();
   public static final Map<String, String> TextHudElementImpl7 = new HashMap<>();
   public static final File C_03E3 = new File(RusherhackImpl49.member_02E0, RusherhackImpl38.U("E~EwC"));
   public static final Map<String, String> member_0117 = new HashMap<>();
   private static final List<Runnable> C_01D4 = new ArrayList<>();
   private static final File member_0143 = new File(C_03E3, RenderImpl3.member_01E4("5T(E1[?F"));
   private static File Render$24 = null;

   private static void member_0436(File var0) {
      boolean var3 = Rusherhack$124.C_027A();
      File var6 = var0;

      try {
         FileInputStream var4 = new FileInputStream(var6);

         try {
            label73: {
               BufferedReader var5 = new BufferedReader(new InputStreamReader(var4));

               try {
                  Rusherhack$124 var12 = new Rusherhack$124();
                  TinyV2Factory.visit(var5, var12);
                  Rusherhack$13 = (5 >> 2 != 0);
                  Iterator var20 = List.iterator();

                  while (Iterator.hasNext()) {
                     Runnable var21 = (Runnable)Iterator.next();
                     Runnable.run();
                     if (var3) {
                        break label73;
                     }
                  }
               } catch (Throwable var16) {
                  Object var22;
                  label49: {
                     try {
                        var22 = var5;
                        BufferedReader.close();
                     } catch (Throwable var15) {
                        var22 = var15;
                        break label49;
                     }

                     if (!var3) {
                        throw var16;
                     }
                  }

                  Object var7 = var22;
                  Throwable.addSuppressed((Throwable)var7);
                  throw var16;
               }

               BufferedReader.close();
            }
         } catch (Throwable var17) {
            Object var10000;
            label41: {
               try {
                  var10000 = var4;
                  InputStream.close();
               } catch (Throwable var14) {
                  var10000 = var14;
                  break label41;
               }

               if (!var3) {
                  throw var17;
               }
            }

            Object var19 = var10000;
            Throwable.addSuppressed((Throwable)var19);
            throw var17;
         }

         InputStream.close();
      } catch (Throwable var18) {
         String var10001 = RusherhackImpl38.U("YGvJzB?Rp\u0006sI~B?KpL~Hx\u0006rGoVvHxU");
         int var10004 = 5 >> 2;
         Object[] var10002 = new Object[5 >> 2];
         int var25 = 1;
         var25 = 3 ^ 3;
         boolean var10006 = true;
         var10002[var25] = var18;
         Object[] var13 = var10002;
         ILog.error(var10001, var13);
      }
   }

   static {
      int var10000 = 3 >> 2;
      boolean var10002 = true;
      Rusherhack$13 = (var10000 != 0);
   }

   public static void member_0544(Runnable var0) {
      boolean var3 = Rusherhack$124.C_0175();
      if (var3) {
         if (Rusherhack$13) {
            Runnable.run();
            return;
         }

         List.add(var0);
      }
   }

   public static void Module_E42AA4() {
      Map.clear();
      Rusherhack$124.C_027A();
      Map var10002 = field_0120;
      Map.clear();
      Map var2 = var10002;
      Map.clear();
      int var10003 = 2 & 5;
      boolean var10005 = true;
      Rusherhack$13 = (var10003 != 0);
      File.mkdirs();
      SharedConstants.getCurrentVersion();
      String var3 = WorldVersion.name();
      File var4 = new File(member_0143, var3);
      File.mkdirs();
      RusherhackImpl38.U("vHkCmKzBvGm_-KpLrGo\bkOq_");
      Render$24 = new File(var4, RenderImpl3.member_01E4("1[,P*X=Q1T*LjX7_5T(\u001b,\\6L"));
      if (var2 == false && !File.exists()) {
         String var5 = var3;
         RusherhackImpl43.EventImpl10(() -> {});
      } else {
         member_0436(Render$24);
         if (var2 != false) {
            Setting.member_01EC(!Setting.member_0509());
         }
      }
   }

   private static Throwable keyCodec(Throwable var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
