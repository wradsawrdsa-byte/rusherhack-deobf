package org.rusherhack.client.api;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IChunkProcessor;
import org.rusherhack.client.api.system.IConfigManager;
import org.rusherhack.client.api.system.IFieldRegistry;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.system.IInteractions;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.system.waypoint.IWaypointManager;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.ICommandManager;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherHackAPI {
   private static IRusherHack İ;
   public static final boolean PLUGINS_ENABLED;
   private static Setting[] ɠ;
   private static final long a = C_D10D50.a(6331509785065009079L, 8990717765374975846L, MethodHandles.lookup().lookupClass()).a(174435807109752L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[84];
   private static final String[] f = new String[84];

   static {
      long var9 = a ^ 12335754746887L;
      a();
      b<"Ý">(null, -6248108823178543471L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "!d½s³y»\u0088Ük\u001f%\u0001\u0088\u0084O8*»P´î¨é\u0084\u009f§\u0091Ö¬7³\u0006\u0099\t\u0090\\eë3\u0007L\u001f;¯\"nñb ÊË®eü\u008bv\u008cì\u001fºW=Ð¹¨c\b\u0085\u0004ûsC";
      int var6 = "!d½s³y»\u0088Ük\u001f%\u0001\u0088\u0084O8*»P´î¨é\u0084\u009f§\u0091Ö¬7³\u0006\u0099\t\u0090\\eë3\u0007L\u001f;¯\"nñb ÊË®eü\u008bv\u008cì\u001fºW=Ð¹¨c\b\u0085\u0004ûsC"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         short var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var27 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var27;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[4];
                     short var15 = 1067;
                     long var21 = 1056663487607473293L ^ var9;
                     long var22 = -6247104960138210970L;
                     String var16 = ":\\;A-[ H+BfL&H*E-y$\\/@&Z";
                     var10001 = 18791;
                     long var30 = 3440467482854672832L ^ var9;
                     long var31 = -6247751824577962098L;
                     long var32 = -6244606458937668009L;
                     String var17 = System.getProperty(var16, "rusherhack.enablePlugins");
                     var10001 = 10763;
                     long var33 = 2859915318139005614L ^ var9;
                     long var34 = -6247104960138210970L;
                     long var35 = -6245153582488653358L;
                     PLUGINS_ENABLED = var17.equals("true");
                     long var25 = -6248196583401859543L;
                     İ = null;
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var27;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "R\u0087Ç`\n\u0017?\u008f²d\u0097â\u0019\u0087ûË\u0010\u0095\u0090\u0007,\u0093\u0001\u0091\u00992dw¯$¿\u0015\u0089";
                  var6 = "R\u0087Ç`\n\u0017?\u008f²d\u0097â\u0019\u0087ûË\u0010\u0095\u0090\u0007,\u0093\u0001\u0091\u00992dw¯$¿\u0015\u0089".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   public static IWaypointManager getWaypointManager() {
      long var0 = a ^ 118604750407552L;
      long var10000 = 8272710821042589102L;
      long var10001 = 8273495243240759268L;
      return İ.getWaypointManager();
   }

   public static Colors colors() {
      long var0 = a ^ 79115502383082L;
      long var10000 = 6531554831199905220L;
      long var10001 = 6537706902417543981L;
      return İ.colors();
   }

   public static IRenderer3D getRenderer3D() {
      long var0 = a ^ 106453339118432L;
      long var10000 = -5895605922013327026L;
      long var10001 = -5895905324202741151L;
      return İ.getRenderer3D();
   }

   public static IThemeManager getThemeManager() {
      long var0 = a ^ 15477142785278L;
      long var10000 = 4157094466649016016L;
      long var10001 = 4155376987427530306L;
      return İ.getThemeManager();
   }

   public static IBindManager getBindManager() {
      long var0 = a ^ 47233705955312L;
      long var10000 = -378632760677268002L;
      long var10001 = -379609120339631848L;
      return İ.getBindManager();
   }

   public static IRusherHackRegistry getRegistry() {
      long var0 = a ^ 27108045145425L;
      long var10000 = -1143947494734655617L;
      long var10001 = -1144638004965683933L;
      return İ.getRegistry();
   }

   public static Path getPath() {
      long var0 = a ^ 3089846178146L;
      long var10000 = 2606735054229822284L;
      long var10001 = 2607864348462010650L;
      return İ.getPath();
   }

   @Deprecated
   public static void sendNotification(NotificationType var0, String var1, String var2) {
      long var3 = a ^ 6973032943663L;
      b<"Ý">(-1918356313636227625L, var3);
      b<"W">(b<"Ý">(-1917477810642758223L, var3), var0, var1, var2, -1910551948337004625L, var3);

      try {
         if (b<"Ý">(-1909984892360470600L, var3)) {
            b<"Ý">(new Setting[5], -1917883291775257927L, var3);
         }
      } catch (class_151 var6) {
         throw b<"Ý">(var6, -1917681443426798390L, var3);
      }
   }

   public static IRelationManager getRelationManager() {
      long var0 = a ^ 104792735727739L;
      long var10000 = -777532596404123051L;
      long var10001 = -780465334623650981L;
      return İ.getRelationManager();
   }

   public static IFieldRegistry getFieldRegistry() {
      long var0 = a ^ 20221225850532L;
      long var10000 = -2023546611598517110L;
      long var10001 = -2023908610605987330L;
      return İ.getFieldRegistry();
   }

   public static IWindowManager getWindowManager() {
      long var0 = a ^ 117918594520132L;
      long var10000 = 6992562213209906794L;
      long var10001 = 6995326358723926721L;
      return İ.getWindowManager();
   }

   public static Language getLanguage() {
      long var0 = a ^ 111094109719314L;
      long var10000 = 9105324611468263740L;
      long var10001 = 9097673322677103653L;
      return İ.getLanguage();
   }

   public static IRotationManager getRotationManager() {
      long var0 = a ^ 47069159748404L;
      long var10000 = -4144767716335961830L;
      long var10001 = -4150558777401161650L;
      return İ.getRotationManager();
   }

   public static IChunkProcessor getChunkProcessor() {
      long var0 = a ^ 78155686382961L;
      long var10000 = -5170204515287251105L;
      long var10001 = -5178934875419319543L;
      return İ.getChunkProcessor();
   }

   public static IServerState getServerState() {
      long var0 = a ^ 69958204153322L;
      long var10000 = 7540370305029117892L;
      long var10001 = 7547485795592302313L;
      return İ.getServerState();
   }

   @Deprecated
   public static void sendNotification(NotificationType param0, String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/RusherHackAPI.a J
      // 03: ldc2_w 88786976054833
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 3134214585861045193
      // 0f: lload 2
      // 10: invokedynamic Ý (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/RusherHackAPI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15: ldc2_w 3133826396430539695
      // 18: lload 2
      // 19: invokedynamic Ý (JJ)Lorg/rusherhack/client/api/system/INotificationManager; bsm=org/rusherhack/client/api/RusherHackAPI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e: aload 1
      // 1f: ldc_w ""
      // 22: aload 0
      // 23: ldc2_w 3126076175265100209
      // 26: lload 2
      // 27: invokedynamic W (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/RusherHackAPI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: astore 4
      // 2e: aload 4
      // 30: ifnull 64
      // 33: ldc2_w 3125507263795560870
      // 36: lload 2
      // 37: invokedynamic Ý (JJ)Z bsm=org/rusherhack/client/api/RusherHackAPI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ifeq 5a
      // 3f: goto 4c
      // 42: ldc2_w 3133749378777496276
      // 45: lload 2
      // 46: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/RusherHackAPI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: athrow
      // 4c: bipush 0
      // 4d: goto 5b
      // 50: ldc2_w 3133749378777496276
      // 53: lload 2
      // 54: invokedynamic Ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/RusherHackAPI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 59: athrow
      // 5a: bipush 1
      // 5b: ldc2_w 3134471216826276837
      // 5e: lload 2
      // 5f: invokedynamic Ý (ZJJ)V bsm=org/rusherhack/client/api/RusherHackAPI.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: return
   }

   public static Fonts fonts() {
      long var0 = a ^ 45042723644154L;
      long var10000 = -2903465508969338668L;
      long var10001 = -2904666950173163938L;
      return İ.fonts();
   }

   public static Entities entities() {
      long var0 = a ^ 124897049498275L;
      long var10000 = -1734579784882153331L;
      long var10001 = -1734701344039996318L;
      return İ.entities();
   }

   public static IConfigManager getConfigManager() {
      long var0 = a ^ 29871051876822L;
      long var10000 = -7162726318026660872L;
      long var10001 = -7162555672435955528L;
      return İ.getConfigManager();
   }

   public static IRenderer2D getRenderer2D() {
      long var0 = a ^ 2964230633714L;
      long var10000 = -3621743173527948580L;
      long var10001 = -3629432292952937124L;
      return İ.getRenderer2D();
   }

   public static void schedule(Runnable var0) {
      long var1 = a ^ 78504108300162L;
      long var10000 = 2510431447208033902L;
      long var10002 = 2507782404161366247L;
      Globals.mc.method_63588(var0);
   }

   public static String getVersion() {
      long var0 = a ^ 80673022462062L;
      long var10000 = -206971893572795840L;
      long var10001 = -198479910092991234L;
      return İ.getVersion();
   }

   public static Path getConfigPath() {
      long var0 = a ^ 106581076207545L;
      long var10000 = -3245849271054204430L;
      Path var2 = getPath();
      short var10001 = 20994;
      long var10002 = 2324159291810294040L ^ var0;
      var10002 = -3245427345480014800L;
      String var3 = "config";
      var10002 = -3248407414671516354L;
      return var2.resolve(var3);
   }

   public static IFeatureManager<IModule> getModuleManager() {
      long var0 = a ^ 105187334636471L;
      long var10000 = 8573066834842290585L;
      long var10001 = 8566700609372032979L;
      return İ.getModuleManager();
   }

   public static IEventBus getEventBus() {
      long var0 = a ^ 34001512256215L;
      long var10000 = 7465252512192076025L;
      long var10001 = 7466090293457375275L;
      return İ.getEventBus();
   }

   public static ICommandManager getCommandManager() {
      long var0 = a ^ 121053160501288L;
      long var10000 = 5000850939396176390L;
      long var10001 = 5006525959190615362L;
      return İ.getCommandManager();
   }

   public static ILogger createLogger(String var0) {
      long var1 = a ^ 106324625455821L;
      long var10000 = -3493779817570651933L;
      long var10002 = -3493843510695754256L;
      return İ.createLogger(var0);
   }

   public static INotificationManager getNotificationManager() {
      long var0 = a ^ 37127243077491L;
      long var10000 = -6756005599590163107L;
      long var10001 = -6757594610248428618L;
      return İ.getNotificationManager();
   }

   public static IHudManager getHudManager() {
      long var0 = a ^ 37683805171622L;
      long var10000 = 1939040647815128456L;
      long var10001 = 1940384422860090065L;
      return İ.getHudManager();
   }

   public static IInteractions interactions() {
      long var0 = a ^ 63286430345048L;
      long var10000 = 1303441317563559286L;
      long var10001 = 1303738670141242263L;
      return İ.interactions();
   }

   public static void ù(Setting[] var0) {
      ɠ = var0;
   }

   public static Setting[] s() {
      return ɠ;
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
            char var6 = (char)((char)(var5 & 31) << 6);
            byte var8 = var0[++var4];
            var6 = (char)(var6 | (char)(var8 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << '\f');
            byte var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63) << 6);
            var9 = var0[++var4];
            var12 = (char)(var12 | (char)(var9 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 10720;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/RusherHackAPI", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/RusherHackAPI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 28;
               case 1 -> 4;
               case 2 -> 1;
               case 3 -> 20;
               case 4 -> 56;
               case 5 -> 8;
               case 6 -> 32;
               case 7 -> 33;
               case 8 -> 5;
               case 9 -> 37;
               case 10 -> 12;
               case 11 -> 52;
               case 12 -> 54;
               case 13 -> 11;
               case 14 -> 53;
               case 15 -> 27;
               case 16 -> 0;
               case 17 -> 24;
               case 18 -> 35;
               case 19 -> 51;
               case 20 -> 30;
               case 21 -> 38;
               case 22 -> 15;
               case 23 -> 58;
               case 24 -> 59;
               case 25 -> 7;
               case 26 -> 21;
               case 27 -> 55;
               case 28 -> 13;
               case 29 -> 19;
               case 30 -> 36;
               case 31 -> 44;
               case 32 -> 49;
               case 33 -> 26;
               case 34 -> 62;
               case 35 -> 31;
               case 36 -> 34;
               case 37 -> 42;
               case 38 -> 43;
               case 39 -> 16;
               case 40 -> 46;
               case 41 -> 22;
               case 42 -> 23;
               case 43 -> 48;
               case 44 -> 45;
               case 45 -> 50;
               case 46 -> 18;
               case 47 -> 47;
               case 48 -> 17;
               case 49 -> 41;
               case 50 -> 25;
               case 51 -> 6;
               case 52 -> 9;
               case 53 -> 60;
               case 54 -> 14;
               case 55 -> 29;
               case 56 -> 10;
               case 57 -> 40;
               case 58 -> 63;
               case 59 -> 2;
               case 60 -> 57;
               case 61 -> 3;
               case 62 -> 39;
               default -> 61;
            };
            int[] var7 = new int[6];

            for (int var8 = 0; var8 < 6; var8++) {
               int var9 = 7 * (5 - var8);
               int var10 = (int)(var0 >>> var9 & 127L);
               var10 -= var6;
               if (var10 < 0) {
                  var10 += 128;
               }

               var7[var8] = var10;
            }

            char[] var13 = ((String)var5).toCharArray();

            for (int var14 = 0; var14 < var13.length; var14++) {
               int var16 = var7[var14 % var7.length];
               if (var16 == 0) {
                  break;
               }

               var13[var14] = (char)(var13[var14] ^ var16);
            }

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "\r\u001eRx:6\u0011\u0004P$ \"\u0001\u0007\u001b5$*\u0007\u0002Ax)3\u000bB|\u0004=0\n\tG\u001e) \t";
      e[1] = "\"Sk&\u000fO>Iiz\u0015[.J\"k\u0012H(\u000fi~\u0018T9\u000fEM\u000b_#UN}\u000e";
      e[2] = " G\u001bb=\u0001<]\u0019>'\u0015,^R/#\u001d*[\bb.\u0004&\u001b.9<\u001c*G4-,\u001f\u000ee5";
      e[3] = "\u001f\u0001qk4\u000b\u0003\u001bs7.\u001f\u0013\u00188&*\u0017\u0015\u001dbk'\u000e\u0019]c,h\n\u0018\u0016{ h7$\u001bs(#3\u0011\u001dw\"#\f";
      e[4] = "u6\u0018[h\u0010i,\u001a\u0007r\u0004y/Q\u0016v\f\u007f*\u000b[{\u0015sj\n\u0001s\tij\u0010\u0017p\u0000y0\f[J\t{=\u001a\u0007W\u0000i7\u001e\u0012\u007f";
      e[5] = "I<@x\u001e,B3Q7c4Q4X~";
      e[6] = "\u000eL3\u0017w?\rBk\u00100=\u0001\u0003\u0015\u0017-9";
      e[7] = "D\u0010l%IRX\nnySFH\t%hWNN\f\u007f%ZWBLxrHSN\u000f%BxO^\f`[IHH\u0007xxTU";
      e[8] = "H{~@\u001e\u0010Ta|\u001c\u0004\u0004Db7\r\u0000\fBgm@\r\u0015N'j\u0017\u001f\u0011Bd7'?\u0000U\u007f|\u001c?\u0011F}|";
      e[9] = "W\u000f+O%\u0011K\u0015)\u0013?\u0005[\u0016b\u0002;\r]\u00138O6\u0014QS?\u0018$\u0010]\u0010b\u00166\u001dH\u0012%\u000f#Jq*-\u0018'\u000bQ\u00138,6\nY\u001a)\u0013";
      e[10] = "BX\u001dgG_^B\u001f;]KNAT*ZXH\u0004\t,A^DD\u001dgfOY^\u0013'R";
      e[11] = boolean.class;
      f[11] = "java/lang/Boolean";
      e[12] = "lQ-\u000e\u0019FlQ:R\u0015Iv\u001a:L\u0015\\qkh\u0015E";
      e[13] = "\n\u0010\t{\u001d>\u0016\n\u000b'\u0007*\u0006\t@6\u0003\"\u0000\f\u001a{\u000e;\fL\u001d,\u001c?\u0000\u000f@\u001c!$\u0011\u000b\b<\f*\u0011\u000b\u0001;\"*\u000b\u0003\t0\u001d";
      e[14] = "\u0011,n\u0015z\u001a\r6lI`\u000e\u001d5'Xg\u001d\u001bpgT|\u0006\u00187jZ|\u0006\u00110'ug\u001b\u00178`Xi\u001b\u00171goq\u001f\u001b";
      e[15] = void.class;
      f[15] = "java/lang/Void";
      e[16] = "?\u0000]\u001d;J\u00169A\u00079\u0016\f-Q\u0004r\u0007\u000b>WA/\u0001\u00108[\u0001;J7)F\u001b5\n\u0003w";
      e[17] = "S (C'\bO:*\u001f=\u001c_9a\u000e9\u0014Y<;C4\rU|<\u0014&\tY?a$\u001d\bX\u001f.\u00034\u001aY ";
      e[18] = "GA\u007f y)[[}|c=KX6mg5M]l j,A\u001djke8MA6GY9FW}|n.\u001bw";
      e[19] = "\u000bi-]m%\u0017s/\u0001w1\u0007pd\u0010s9\u0001u>]~ \r59\nl$\u0001vd:M5\bz>\u001ap>)z$\u0012x5\u0016";
      e[20] = "S\u0007\u0007U,AO\u001d\u0005\t6U_\u001eN\u00182]Y\u001b\u0014U?DU[\u0013\u0002-@Y\u0018N2\t]R\u0011\u000f\f\u0013UR\u0014\u0007\u001e,";
      e[21] = "\u0014\u0012sG}\u001e\u0014\u0012d\u001bq\u0011\u000eYd\u0005q\u0004\t(4X ";
      e[22] = "P2u{\u0017p[=d4kiT=bxUy";
      e[23] = "OBa\u001d\u00129SXcA\b-C[(P\f%E^r\u001d\u0001<I\u001eA_\u000f.A\\u";
      e[24] = "\u000e\u0013D\u001b\u0015\u001f\u0012\tFG\u000f\u000b\u0002\n\rV\u000b\u0003\u0004\u000fW\u001b\u0006\u001a\bOPL\u0014\u001e\u0004\f\r|!\u0003\u0004\rGg\u0002\r\b\u0012WG\u001e";
      e[25] = "B>\u001a[\u0002\u0017^$\u0018\u0007\u0018\u0003N'S\u0016\u001c\u000bH\"\t[\u0011\u0012Db\u000e\f\u0003\u0016H!S3\u001f\fY?";
      e[26] = "F,4\u0015\u000e\u0003Z66I\u0014\u0017J5}X\u0010\u001fL0'\u0015\u001d\u0006@p B\u000f\u0002L3}x\u0013\u001aF, ";
      e[27] = "\u0003\u0011O'#3\u001f\u000bM{9'\u000f\b\u0006j>4\tMKf<+\r\rL'\u0018\u0005\u0003\u000eEh?\"!\u0002Fh6#\u001e";
      e[28] = "&Ds\u0000Q\r:^q\\K\u0019*]:ML\n,\u0018rKB\f<Dq\u0000j>,W`[Q\u001d\u0004WzOD\u001d;";
      e[29] = "*e l='6\u007f\"0'3&|i!#; y3l.\",94;<& zi\u000b\u0006<1r5#,&,x)1";
      e[30] = "Tz\u0000eL\u001aH`\u00029V\u000eXcI(Q\u001d^&\u000b$]\u000eWmI\u0007_\u0001\\}\u0006,[";
      e[31] = "\u0019[!^B\\\u0005A#\u0002XH\u0015Bh\u0013\\@\u0013G2^QY\u001f\u00075\tC]\u0013Dh9sF\u0018O/\u0017}H\u0018H!\u0015B";
      e[32] = "\bHY\t\fL\u0014R[U\u0016X\u0004Q\u0010D\u0011K\u0002\u0014KS\u0017U\u0014\u0014nF\u0017K";
      e[33] = "~1\u00151t[u>\u0004~\tNg$\u0006=";
      e[34] = "hp}z%\u0016AIa`'J[]qcl[\\Nw&1]GH{f%\u0016`Yf|+VT\u0007";
      e[35] = "3uN\u001b\u000488z_Te63q[\u000e";
      e[36] = "{\u0003v)\u0018\u0014g\u0019tu\u0002\u0000w\u001a?d\u0006\bq\u001fe)\u000b\u0011}_sn\u0004\u0005:8Sn\u0004\u0005Y\u0010\u007ff\r\u0004f";
      e[37] = "]z\u0007\u001ah%A`\u0005Fr1QcNWv9Wf\u0014\u001a{ [&\u0013Mi$WeNqt$[|\tQi";
      e[38] = "\u001d\u0012\u0016}:9\u0001\b\u0014! -\u0011\u000b_0$%\u0017\u000e\u0005})<\u001bN\u00036&(\u0017\u0012_\u001a\u001a)\u001c\u0004\u0014!->@$";
      e[39] = "gS\u0002,o\u0005{I\u0000pu\u0011kJKar\u0002m\u000f\tmz\u0017aO\u0002,T<gF\u0002go";
      e[40] = "\u0015m\u0003\u001eu\u000b\tw\u0001Bo\u001f\u0019tJSk\u0017\u001fq\u0010\u001ef\u000e\u00131\u0017It\n\u001frJyU\u000b\tw\u0001BO\u001f\u0019t6U`\u0017\tk\u0016I";
      e[41] = "2\u0011{{\f5.\u000by'\u0016!>\b26\u0012)8\rh{\u001f04Mo,\r48\u000e2\u001c,/)\u0002h<\u0011.\u0010\u0002r4\u0019%/";
      e[42] = "\u001fZx\u0001'\u0003\u0003^j\u000fJWz\u001ai\u0005wA\u0001\u001bh\u000f8{A\\\u007fSp\u0000@]u\u001cJ";
      e[43] = "3TK\b]/wDN1P(iC\t1^3~_\u0010[\u0004w7Gr";
      e[44] = "8\u0012Z\u0010]O|\u0002_)QBx3\u0002ORjm\u001f\nFSU\u0004\u0001\u0003M\u0006M?\t\u001bTP/";
      e[45] = "bAD\u0013%\u0018&QA*)\u0015\"l\u001aV'\u0016?A\u0014V'\u001f8o\u0014L/\u00173P}\u001b}\u00183\u0014\rQ$H#*";
      e[46] = "\u0006n\u00149>JB~\u0011\u00002GFHSm;VpxV\u0000d\u001a@?M`%\u0012Ac-";
      e[47] = "-\u0011\u0011\tRxi\u0001\u00140^um:U\\tqw\u0013G]K\u0018z\u0013LZ]\"wDEK1";
      e[48] = "N!iU\rv\n1ll\u0001{\u000e\u0010=\u0003\u000fm\u000e0!l\u0014f\u0011%-\u000e\u000f,\u001e+P";
      e[49] = " }n1\u0010k\"q'fw`\u00190ivI7p9.lI\t)~m2I` 9w2w";
      e[50] = "\rK_\u0014]E\u000fG\u0016C:HYJ`NFFZWM@FFSPc@\\N[[\\)\u000b\u001cT[\u0018YAE\u0004K&";
      e[51] = "(\b9\u001d\u0004?aW9\u000fbb\u0013]8\u001f_th\\9\u0015\u0010N(\u001b.IX5)\u001a$\u0006b";
      e[52] = "{K\u0005$\u0016JyGLsqÙBP\u0001}\u001bL|G\u0001\"\u0017(+Y\u0017$\u0001\u0017z_\u0003bq";
      e[53] = "5\u001als|\u00127\u0016%$\u001b\u001fa\u001bM'g\u0010\f[i'q\u00150\u000eu)tp";
      e[54] = "D4{w}w\u0000$~Nqz\u0004\u0005/(rz\u000228uR\u0017\u0013-}4wrE=z5\u001e";
      e[55] = "\b[#ZPiLK&c\\dH~{\u000eWen]u\u0002HuNA\u001a\u0003\u000f0DMx\u0002\u000bg\u000e0";
      e[56] = "\u0017)\u0018\u000f\u0004!S9\u001d6\n'W#]W\n:+;\u0011\u000e\u0019\"\u0016.PI\\A";
      e[57] = "\u0003\u007f_>\u0017\rGoZ\u0007\u001f\u0017R}\u001aj0\nP{\u000b}tVB\u007f[=\u000fWCu\u0014\u0007\u000e\u0001_kVwHP\u0003mf";
      e[58] = "m\u001d5a\"Wo\u0011|6EčT\\'e|V4\u00187`";
      e[59] = ";@|P!\u001d}CxR@Ɨ\u0004D9I=\u0017t\u0007xT1sm\u0014.\u000b0L<\u0012:M@";
      e[60] = "g|3\u0019,e#l6  h'\\mF!d4RcF&j6m\nD-:`tp\u001f=t\"\u0017";
      e[61] = "\u001d$\n$\u0015c\u0001`\b:~j\u001d'\u001a8\u0012XN`GoN\u000f\u001e=\u0000 \u0018rIg\u001f&~f\u001f0G/A7\u0019$\u0001_";
      e[62] = "T\u000e\u0001G_\u0018\u0010\u001e\u0004~]\u001e\u0014\bB\u0017W\u0004\t\u0002^\u0005<\u001b\u000e_@\u0004YF\u000e\u0005R~";
      e[63] = "\u001c\u0002\u001c\u0011kq\u001e\u000eUF\fh%\u0019\u0018Hfw\u001b\u000e\u0018\u0017j\u0013";
      e[64] = "B\u0010\u0007;\u0010W\u0006\u0000\u0002\u0002\u001cZ\u0002!Sf\u001aK\u001f\u001cXG\u001aQ\u0017\u0014Sxs[\u0011\u0006NpJJA\u001bF\u0002";
      e[65] = "\rIGe\u000fZIYB\\\u0003WM}\u001f:\u0000]Ng\u0017:\u0005U\\X~1RJ\r^\u0006fU\u000b\b\"";
      e[66] = "z\u001b\nT\u0016\u0019>\u000b\u000fm\u001e\u001e\"\u0017I\u0016u\u0018-MS\\I@ \u0016Jm";
      e[67] = "\u000f\u0019Uu\u007fyK\tPLstO,\u00016gxT\u0014lwar\u000eH\u0017v`xAr";
      e[68] = "\u001ak\r594\\h\t7X՛%oH,%>U,\t1)Z";
      e[69] = "\u0013P6\u001eL\u0019W@3'@\u0014SdfVW\u001eN]sbF\u001fFTb]/GNCiG\u001e\u0013\u0011]i'";
      e[70] = "^\u0016n\u0016wv\u001a\u0006k/{{\u001e67Rru:\u00070Dym\u0019\u001a-/)v\f\u001cfIi|\u0007CW";
      e[71] = "NN8\u0016\b\nSN8C5\u0018FL\rWR\u000fFJ)\\5LV[h\u0017NMWQ'-\u000e\n@\roV\u000f\u000bJBU\u0016H\u001c\u0016\n.\u0017I\u0016Y0";
      e[72] = "\u001f;Z\u0015\u000fj[+_,\u0003g_\n\u0004P\u0005vB7\u0005i\u0005lJ?\u000eVlq_!_I\nm]m\u0011,";
      e[73] = "\f\u007fpe\u0001 Yc~`df]x~k\u001aq08ddY&K9en\u0016\u001c\f\u007fpe\u0001 Yc~`d";
      e[74] = "=\u0001vt;vy\u0011sM7{}2&18\u0016=\u0016&'=*h\n(\"X";
      e[75] = "\n\u0016\u0011,\u000f\u0006N\u0006\u0014\u0015\u0003\u000bJ6Op\t\u000fP\u0011m|\n\u000fY\u0010R\u0015\r\u001dQGX~\u000e\u0007Q\u0003(";
      e[76] = "QK$K&c\u001b\u0012t[\u0018h\r\u0016(&)nQK:A(t\u001b\rD\u001dex]J?\u001cdr\u0012p\u007f[s.Z\u000b~Zya`\u0019+M%c_H-Yc\u0013";
      e[77] = "\u001eGM:|\u0002ZWH\u0003p\u000f^h\u001dep\u001fKC\u0019\u0003{X]V\u0010hb\u0012OMt";
      e[78] = "x\u0007__6\u001by\u0006U\u0010\f\r:\u0007]\u0006w`$\u001a\u000fY5\u0007\u007fK\u000f\u0001\f_?\u0005I\u0006|\u001c~\u0018Eb";
      e[79] = "/M]DS\rk]X}_\u0000o|\t\u001b\\\u0000iK\u001eG|mjC\u0018EH\u0002aW\r\u001e0";
      e[80] = ",p\u000eDU\u0018h`\u000b}Y\u0015l^P\u0011K\u001c}^^\u001b_\u0017}a7\u001fNB!wH\u001d\u000e\u001ek\u001b";
      e[81] = "N\u0019tf\u0002H\n\tq_\u000eE\u000e) %\u001fE\b)16\u001dErLt#QFI\u001352\u0001(";
      e[82] = "\u0007<4?C\rC,1\u0006O\u0000G\u000bmkE\u0000~>koO\u0000AW7aP\u0011\n8=xY\u0001;";
      e[83] = "C\u001bnEhnNC9W\u0019iG~3PiwG\u0012/\u0014ki";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
                     return var13;
                  }
               }
            }

            if (var12.getName().equals("java.lang.Object")) {
               StringBuffer var19 = new StringBuffer();
               var19.append("NoSuchFieldException in ").append(var8.getName()).append(' ').append(var11.getName()).append(' ').append(var10);
               throw new RuntimeException(var19.toString());
            }

            var12 = var12.getSuperclass();
            if (var12 == null) {
               var12 = b(2485639552283408L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
      label33:
      for (Method var8 : var0.getDeclaredMethods()) {
         if (var8.getName().equals(var1) && var8.getReturnType() == var2) {
            Class[] var9 = var8.getParameterTypes();
            if (var9.length == var3) {
               for (int var10 = 0; var10 < var3; var10++) {
                  if (var9[var10] != var4[var10]) {
                     continue label33;
                  }
               }

               return var8;
            }
         }
      }

      return null;
   }

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         int var11 = -1;
         int var12 = var9;

         do {
            var11++;
            var12++;
         } while ((var12 = var6.indexOf(8, var12)) > -1);

         int var13;
         Class[] var14 = new Class[var13 = var11 - 1];
         Class var15 = null;
         var12 = var9 + 1;

         for (int var16 = 0; var16 < var11; var16++) {
            int var17 = var6.indexOf(8, var12);
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(2485639552283408L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     e[var4] = var19;
                     return var19;
                  }
               }
            }

            if (var23.getName().equals("java.lang.Object")) {
               StringBuffer var28 = new StringBuffer();
               var28.append("NoSuchMethodException in ").append(var8.getName()).append(' ').append(var15.getName()).append(' ').append(var10).append('(');
               int var29 = 0;

               while (var29 < var13) {
                  var28.append(var14[var29].getName());
                  if (++var29 < var13) {
                     var28.append(", ");
                  }
               }

               var28.append(')');
               throw new RuntimeException(var28.toString());
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(2485639552283408L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 203 && var8 != 'V' && var8 != 'G' && var8 != 234) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'W') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 221) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 203) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'V') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'G') {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments((MethodHandle)var9, var3.parameterCount() - 2, long.class, long.class);
      } catch (Exception var15) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var15.getClass().getName())
            .append(" : ")
            .append(var10 != null ? var10.toString() : (var11 != null ? var11.toString() : " null "))
            .append(" : ")
            .append(var15.toString());
         throw new RuntimeException(var13.toString());
      }
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/RusherHackAPI" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
