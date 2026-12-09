package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandler;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.C_C4ACF3;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.hud.ShortListHudElement;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class C_FD0158 extends ShortListHudElement {
   private final BooleanSetting Ɋ;
   private final Timer К;
   private int ʞ;
   private final BooleanSetting Ĵ;
   private int Ƃ;
   private static final long e = C_D10D50.a(8467860576453008216L, -6341636109417251224L, MethodHandles.lookup().lookupClass()).a(194221498368466L);
   private static final String[] g;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final long q;
   private static final Object[] u = new Object[75];
   private static final String[] v = new String[75];

   public C_FD0158() {
      long var1 = e ^ 27608768736202L;
      short var10003 = 1425;
      long var10004 = 2554989902465051522L ^ var1;
      short var10011 = 14111;
      long var10012 = 4753436995937900801L ^ var1;
      super(C_86EDD6.p("iz]z]"));
      int var10013 = 14859;
      long var10014 = 7541167359671145490L ^ var1;
      var10014 = 2959497294484819235L;
      String var15 = "Normal";
      int var20 = 3 & 5;
      int var10016 = 3 & 5;
      long var10015 = 2958177285249972394L;
      this.Ɋ = new BooleanSetting(var15, Boolean.valueOf((boolean)var20));
      short var13 = 21626;
      long var16 = 5050565229141097066L ^ var1;
      long var17 = 2957041867965977347L;
      String var14 = C_86EDD6.p("<enc:b17f68>");
      var10013 = 4 ^ 5;
      int var22 = 4 ^ 5;
      var10014 = 2958177285249972394L;
      this.Ĵ = new BooleanSetting(var14, Boolean.valueOf((boolean)var10013));
      this.К = new Timer(0L);
      boolean var10009 = true;
      long var10008 = 2957996747461101945L;
      this.Ƃ = -1;
      boolean var10007 = true;
      long var10006 = 2959819543533721454L;
      this.ʞ = -1;
      var10004 = 2959497294484819235L;
      String var3 = Notification.$("I+|:v*=-u<=7h4\\u007F<oyr?=)q8d<o*=0sy/;/-:*=(h<h<");
      var10004 = 2957757740898739978L;
      this.setDescription(var3);
      int var4 = 1;
      Setting[] var10001 = new Setting[2];
      var4 = (boolean)1;
      var4 = 3 & 4;
      int var10005 = 1;
      long var10 = 2957811701722182672L;
      var10001[var4] = this.Ɋ;
      var4 = 2 ^ 3;
      var10005 = 2 ^ 3;
      long var12 = 2957942449252229493L;
      var10001[var4] = this.Ĵ;
      e<"x">(this, var10001, 2958318617978388776L, var1);
   }

   private void В() {
      long var1 = e ^ 62613291613136L;
      long var10000 = 8724823787683910043L;
      ExecutorService var3 = C_C4ACF3.Ò;
      Runnable var10001 = () -> {
         long var1x = e ^ 92951225043308L;
         C_FD0158 var3x = this;

         try {
            long var6 = 5455253925106920663L;
            int[] var5;
            int[] var7 = var5 = ʦ();
            int var13 = 3 >> 1;
            int var10005 = 3 >> 2;
            boolean var10007 = true;
            int var17 = var5[var10005];
            long var19 = 5452354791037758431L;
            var3x.Ƃ = var17;
            boolean var18 = true;
            int var10 = var7[var13];
            long var14 = 5455312310758045128L;
            var3x.ʞ = var10;
         } catch (Throwable var4) {
            long var10001x = 5451655556612569407L;
            ILogger var10000x = this.getLogger();
            short var8 = 22933;
            long var10002x = 1454932631103804715L ^ var1x;
            var10002x = 5455111003826368389L;
            String var9 = "Unable to update queue length: {0}";
            int var10004 = 1;
            Object[] var12 = new Object[2];
            var10004 = (boolean)1;
            var10004 = 5 >> 3;
            int var10006 = 1;
            long var20 = 5455876560866224768L;
            var12[var10004] = var4.getMessage();
            var10006 = 3 >> 1;
            var12[3 >> 1] = var4;
            e<"x">(var10000x, var9, var12, 5451886505143085197L, var1x);
         }
      };
      long var10002 = 8721327240388748551L;
      var3.execute(var10001);
   }

   @Subscribe
   private void Ż(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_FD0158.e J
      // 03: ldc2_w 16083984840676
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5386907432148464530
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -5386445158915039254
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/C_FD0158.К Lorg/rusherhack/core/utils/Timer;
      // 21: aload 4
      // 23: ifnonnull 7c
      // 26: ldc2_w -5386938723789105573
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: getstatic java/util/concurrent/TimeUnit.MINUTES Ljava/util/concurrent/TimeUnit;
      // 2f: getstatic org/rusherhack/client/impl/C_FD0158.q J
      // 32: ldc2_w -5394948855539683665
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: invokevirtual java/util/concurrent/TimeUnit.toMillis (J)J
      // 3b: l2d
      // 3c: ldc2_w -5393518538515280306
      // 3f: lload 2
      // 40: pop2
      // 41: pop2
      // 42: invokevirtual org/rusherhack/core/utils/Timer.passed (D)Z
      // 45: ifeq 85
      // 48: goto 58
      // 4b: ldc2_w -5393105416650478211
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/client/impl/C_FD0158.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: aload 1
      // 59: dup
      // 5a: ldc2_w -5387178209611391031
      // 5d: lload 2
      // 5e: pop2
      // 5f: pop2
      // 60: invokevirtual org/rusherhack/client/impl/C_FD0158.В ()V
      // 63: ldc2_w -5386445158915039254
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: getfield org/rusherhack/client/impl/C_FD0158.К Lorg/rusherhack/core/utils/Timer;
      // 6c: goto 7c
      // 6f: ldc2_w -5393105416650478211
      // 72: lload 2
      // 73: pop2
      // 74: pop2
      // 75: checkcast net/minecraft/class_151
      // 78: invokestatic org/rusherhack/client/impl/C_FD0158.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7b: athrow
      // 7c: ldc2_w -5394400325272737849
      // 7f: lload 2
      // 80: pop2
      // 81: pop2
      // 82: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 85: return
   }

   public static int[] ʦ() {
      long var0 = e ^ 9516849158789L;
      short var10000 = 27825;
      long var10001 = 2179318464044069868L ^ var0;
      var10001 = -7474123449172860340L;
      String var3 = C_86EDD6.p("*>6:1pme#:+dp(p>l<!e3?'?'");
      var10001 = -7474157250516463071L;
      URI var4 = URI.create(var3);
      long var10002 = -7475776065858308939L;
      BodyHandler var9 = WebUtils.ofJson(JsonObject.class);
      var10002 = -7473802376125516986L;
      HttpResponse var5 = WebUtils.sendGetRequest(var4, (URI)var9);
      var10001 = -7475704440944493406L;
      JsonObject var2 = (JsonObject)var5.body();
      boolean var12 = true;
      int[] var6 = new int[2];
      boolean var13 = true;
      int var14 = 3 ^ 3;
      int var10004 = 1;
      var10004 = (short)17973;
      long var10005 = 4186732659281516907L ^ var0;
      var10005 = -7467761342149231508L;
      String var18 = Notification.$("Q=D-O9Q");
      var10005 = -7468087943589417087L;
      JsonElement var10003 = var2.get(var18);
      long var19 = -7475160961427637674L;
      var6[var14] = var10003.getAsInt();
      int var15 = 5 >> 2;
      var10004 = 5 >> 2;
      short var21 = 19460;
      var10005 = 5808287283791680343L ^ var0;
      var10005 = -7474123449172860340L;
      String var22 = C_86EDD6.p(":0#-");
      var10005 = -7468087943589417087L;
      var10003 = var2.get(var22);
      long var23 = -7475160961427637674L;
      var6[var15] = var10003.getAsInt();
      return var6;
   }

   @Override
   public class_2561[] getComponents() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_FD0158.e J
      // 003: ldc2_w 23869488489298
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -6806127411177776936
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 014: new java/util/ArrayList
      // 017: dup
      // 018: invokespecial java/util/ArrayList.<init> ()V
      // 01b: astore 0
      // 01c: astore 3
      // 01d: aload 4
      // 01f: ldc2_w -6803726567838090104
      // 022: lload 1
      // 023: pop2
      // 024: pop2
      // 025: getfield org/rusherhack/client/impl/C_FD0158.Ɋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 028: ldc2_w -6804902310244467332
      // 02b: lload 1
      // 02c: pop2
      // 02d: pop2
      // 02e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 031: checkcast java/lang/Boolean
      // 034: ldc2_w -6802921816510898560
      // 037: lload 1
      // 038: pop2
      // 039: pop2
      // 03a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 03d: aload 3
      // 03e: ifnonnull 10a
      // 041: ifeq 0ea
      // 044: goto 054
      // 047: ldc2_w -6804433090480293429
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: checkcast net/minecraft/class_151
      // 050: invokestatic org/rusherhack/client/impl/C_FD0158.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 053: athrow
      // 054: aload 0
      // 055: aload 4
      // 057: ldc2_w -6803559188424982047
      // 05a: lload 1
      // 05b: pop2
      // 05c: pop2
      // 05d: getfield org/rusherhack/client/impl/C_FD0158.Ƃ I
      // 060: aload 3
      // 061: ifnonnull 0bf
      // 064: goto 074
      // 067: ldc2_w -6804433090480293429
      // 06a: lload 1
      // 06b: pop2
      // 06c: pop2
      // 06d: checkcast net/minecraft/class_151
      // 070: invokestatic org/rusherhack/client/impl/C_FD0158.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 073: athrow
      // 074: bipush -1
      // 075: bipush 1
      // 076: dup
      // 077: pop2
      // 078: if_icmpne 0b4
      // 07b: goto 08b
      // 07e: ldc2_w -6804433090480293429
      // 081: lload 1
      // 082: pop2
      // 083: pop2
      // 084: checkcast net/minecraft/class_151
      // 087: invokestatic org/rusherhack/client/impl/C_FD0158.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08a: athrow
      // 08b: sipush 27491
      // 08e: ldc2_w 861204909287362016
      // 091: lload 1
      // 092: lxor
      // 093: pop2
      // 094: pop
      // 095: ldc_w "<enc:463d48b2>"
      // 098: ldc2_w -6804506650642588773
      // 09b: lload 1
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast java/lang/String
      // 0a1: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 0a4: goto 0d2
      // 0a7: ldc2_w -6804433090480293429
      // 0aa: lload 1
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast net/minecraft/class_151
      // 0b0: invokestatic org/rusherhack/client/impl/C_FD0158.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b3: athrow
      // 0b4: aload 4
      // 0b6: ldc2_w -6803559188424982047
      // 0b9: lload 1
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: getfield org/rusherhack/client/impl/C_FD0158.Ƃ I
      // 0bf: sipush 31621
      // 0c2: ldc2_w 1441545692656229639
      // 0c5: lload 1
      // 0c6: lxor
      // 0c7: pop2
      // 0c8: pop
      // 0c9: ldc_w "Queue: "
      // 0cc: swap
      // 0cd: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 0d2: ldc2_w -6804710104799628813
      // 0d5: lload 1
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast java/lang/String
      // 0db: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 0de: ldc2_w -6803417482668109863
      // 0e1: lload 1
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0e9: pop
      // 0ea: aload 4
      // 0ec: ldc2_w -6803614855606441491
      // 0ef: lload 1
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: getfield org/rusherhack/client/impl/C_FD0158.Ĵ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f5: ldc2_w -6804902310244467332
      // 0f8: lload 1
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0fe: checkcast java/lang/Boolean
      // 101: ldc2_w -6802921816510898560
      // 104: lload 1
      // 105: pop2
      // 106: pop2
      // 107: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 10a: ifeq 1a0
      // 10d: aload 0
      // 10e: aload 4
      // 110: ldc2_w -6806231406353735690
      // 113: lload 1
      // 114: pop2
      // 115: pop2
      // 116: getfield org/rusherhack/client/impl/C_FD0158.ʞ I
      // 119: aload 3
      // 11a: ifnonnull 175
      // 11d: goto 12d
      // 120: ldc2_w -6804433090480293429
      // 123: lload 1
      // 124: pop2
      // 125: pop2
      // 126: checkcast net/minecraft/class_151
      // 129: invokestatic org/rusherhack/client/impl/C_FD0158.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12c: athrow
      // 12d: bipush -1
      // 12e: bipush 1
      // 12f: dup
      // 130: pop2
      // 131: if_icmpne 16a
      // 134: goto 144
      // 137: ldc2_w -6804433090480293429
      // 13a: lload 1
      // 13b: pop2
      // 13c: pop2
      // 13d: checkcast net/minecraft/class_151
      // 140: invokestatic org/rusherhack/client/impl/C_FD0158.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 143: athrow
      // 144: sipush 16543
      // 147: ldc2_w 3794557946235938328
      // 14a: lload 1
      // 14b: lxor
      // 14c: pop2
      // 14d: pop
      // 14e: ldc_w "Grabbing priority queue length"
      // 151: ldc2_w -6806571045848037957
      // 154: lload 1
      // 155: pop2
      // 156: pop2
      // 157: checkcast java/lang/String
      // 15a: goto 188
      // 15d: ldc2_w -6804433090480293429
      // 160: lload 1
      // 161: pop2
      // 162: pop2
      // 163: checkcast net/minecraft/class_151
      // 166: invokestatic org/rusherhack/client/impl/C_FD0158.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 169: athrow
      // 16a: aload 4
      // 16c: ldc2_w -6806231406353735690
      // 16f: lload 1
      // 170: pop2
      // 171: pop2
      // 172: getfield org/rusherhack/client/impl/C_FD0158.ʞ I
      // 175: sipush 29947
      // 178: ldc2_w 3900126472008159870
      // 17b: lload 1
      // 17c: lxor
      // 17d: pop2
      // 17e: pop
      // 17f: ldc_w "Priority Queue: "
      // 182: swap
      // 183: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 188: ldc2_w -6804710104799628813
      // 18b: lload 1
      // 18c: pop2
      // 18d: pop2
      // 18e: checkcast java/lang/String
      // 191: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 194: ldc2_w -6803417482668109863
      // 197: lload 1
      // 198: pop2
      // 199: pop2
      // 19a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 19f: pop
      // 1a0: aload 0
      // 1a1: bipush 3
      // 1a2: bipush 3
      // 1a3: ixor
      // 1a4: bipush 1
      // 1a5: dup
      // 1a6: pop2
      // 1a7: anewarray 374
      // 1aa: bipush 1
      // 1ab: dup
      // 1ac: pop2
      // 1ad: ldc2_w -6806872493654123190
      // 1b0: lload 1
      // 1b1: invokedynamic x (Ljava/lang/Object;Ljava/lang/Object;JJ)[Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_FD0158.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: checkcast [Lnet/minecraft/class_2561;
      // 1b9: areturn
   }

   static {
      l();
      long var5 = e ^ 79497439802117L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[12];
      int var12 = 0;
      String var11 = "fs73A'Ò\u0007¨\u009b\bÂ«à-Ý\u0093BÆ,/'ËùÅ\u009c\u0099ô\u0015X\u008e$\u0083ê\u008e\u001aI\u0007N4wW¶Ê\u008acF&QJä¤YïIy³\u000e\u001aFÆä\u001a¹\u0010¢¬ø@\u0091°?ý¡¢\u0002ø\u0083X@à\u0010\u0091\u0096ã_0¼\u008faPÏÔË\u0015\u008b¶¾0¬µ'-*iÎTw/ÃÃ[2\"ýí¨È\r\bÙíÇ\u0097î\u0017Ïó\u0019óO\u0004C±Xý>=¤+\u0080N³\u00adÊÜQ\u0010*È\u0006±Õ\n\u0087sY¡\u0002¬ÎªÒw0uS\u0019ÌÉè\u0096\u0015hU\u001cÀ\u0017{2øùfxð_¨·\fÜ\u008bÁ\u0085N.Êsº*KìJ \u0005[\u0001jMÜ×\u0012|\u0014\u0010e0Å¶Å'Hþ\u0006QÁ\b½\u0011iW8á!¢\u0013\u0084j¹:\"Jb<Lå\u009f\u0016\u009cÂ\\mº]ngW¬<¶`,\u009c\\\u0002§2£\u000b\u0093©t÷\u0004ä6¬\u0005,\\g $¸\u0018|>\u0093\u0018*ð#»s¤1~VM\u0006cÏË0Ù¸Ú¬\u0080¦à¤\\\u0010¬\u0096õv{°Zkþ%°~~\u0085cm";
      int var13 = "fs73A'Ò\u0007¨\u009b\bÂ«à-Ý\u0093BÆ,/'ËùÅ\u009c\u0099ô\u0015X\u008e$\u0083ê\u008e\u001aI\u0007N4wW¶Ê\u008acF&QJä¤YïIy³\u000e\u001aFÆä\u001a¹\u0010¢¬ø@\u0091°?ý¡¢\u0002ø\u0083X@à\u0010\u0091\u0096ã_0¼\u008faPÏÔË\u0015\u008b¶¾0¬µ'-*iÎTw/ÃÃ[2\"ýí¨È\r\bÙíÇ\u0097î\u0017Ïó\u0019óO\u0004C±Xý>=¤+\u0080N³\u00adÊÜQ\u0010*È\u0006±Õ\n\u0087sY¡\u0002¬ÎªÒw0uS\u0019ÌÉè\u0096\u0015hU\u001cÀ\u0017{2øùfxð_¨·\fÜ\u008bÁ\u0085N.Êsº*KìJ \u0005[\u0001jMÜ×\u0012|\u0014\u0010e0Å¶Å'Hþ\u0006QÁ\b½\u0011iW8á!¢\u0013\u0084j¹:\"Jb<Lå\u009f\u0016\u009cÂ\\mº]ngW¬<¶`,\u009c\\\u0002§2£\u000b\u0093©t÷\u0004ä6¬\u0005,\\g $¸\u0018|>\u0093\u0018*ð#»s¤1~VM\u0006cÏË0Ù¸Ú¬\u0080¦à¤\\\u0010¬\u0096õv{°Zkþ%°~~\u0085cm"
         .length();
      char var10 = '@';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = e(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     g = var14;
                     o = new String[12];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 9000358160267464763L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     q = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "E7lJ\u001f\u008a \u008bFÅ\u001f·\u0085[÷E§\u001fm+`]Ïø\u0086\u000fÊ\f\u0001&Ï(Y¾û\u0087íi\u0005IÓ\u0082\u0006ð\u0007#B\u0001jD*\n\u0010Tð\u0090P«+\u0088\u000b\u000e\u000bf\u0003®\u001dR\u008dä\u0007ÇcC\u0092öë\u0094ç#\u0081ëàÑf\"».Ä#øá\u0014ä\u0014\u008c\u0013\u008eöN{ZÕ\u008cèd\u0013\u008e~^eø\u000bi¡®\u0012^×\u009eºù\u0015¸£äjLpsüÛB\u009fÑäc";
                  var13 = "E7lJ\u001f\u008a \u008bFÅ\u001f·\u0085[÷E§\u001fm+`]Ïø\u0086\u000fÊ\f\u0001&Ï(Y¾û\u0087íi\u0005IÓ\u0082\u0006ð\u0007#B\u0001jD*\n\u0010Tð\u0090P«+\u0088\u000b\u000e\u000bf\u0003®\u001dR\u008dä\u0007ÇcC\u0092öë\u0094ç#\u0081ëàÑf\"».Ä#øá\u0014ä\u0014\u008c\u0013\u008eöN{ZÕ\u008cèd\u0013\u008e~^eø\u000bi¡®\u0012^×\u009eºù\u0015¸£äjLpsüÛB\u009fÑäc"
                     .length();
                  var10 = '8';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1819;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_FD0158", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = g[var5].getBytes("ISO-8859-1");
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_FD0158" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      } else {
         Object var5 = u[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 62;
               case 1 -> 50;
               case 2 -> 28;
               case 3 -> 47;
               case 4 -> 37;
               case 5 -> 24;
               case 6 -> 1;
               case 7 -> 55;
               case 8 -> 45;
               case 9 -> 8;
               case 10 -> 49;
               case 11 -> 42;
               case 12 -> 3;
               case 13 -> 26;
               case 14 -> 25;
               case 15 -> 5;
               case 16 -> 14;
               case 17 -> 9;
               case 18 -> 48;
               case 19 -> 43;
               case 20 -> 33;
               case 21 -> 63;
               case 22 -> 22;
               case 23 -> 15;
               case 24 -> 12;
               case 25 -> 34;
               case 26 -> 7;
               case 27 -> 21;
               case 28 -> 23;
               case 29 -> 53;
               case 30 -> 19;
               case 31 -> 4;
               case 32 -> 40;
               case 33 -> 2;
               case 34 -> 46;
               case 35 -> 31;
               case 36 -> 58;
               case 37 -> 20;
               case 38 -> 52;
               case 39 -> 10;
               case 40 -> 29;
               case 41 -> 60;
               case 42 -> 17;
               case 43 -> 57;
               case 44 -> 18;
               case 45 -> 39;
               case 46 -> 36;
               case 47 -> 0;
               case 48 -> 32;
               case 49 -> 13;
               case 50 -> 30;
               case 51 -> 38;
               case 52 -> 11;
               case 53 -> 59;
               case 54 -> 44;
               case 55 -> 27;
               case 56 -> 51;
               case 57 -> 6;
               case 58 -> 61;
               case 59 -> 35;
               case 60 -> 56;
               case 61 -> 41;
               case 62 -> 16;
               default -> 54;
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

            v[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      u[0] = "+[\u0019\u0014+X7A\u001bH1L'BPY5D!G\n\u00140@4EPβ";
      u[1] = "F\u0014D\tI\u007fM\u001bUF4g^\u001c\\\u000f";
      u[2] = "\u000bMLK5\u000b\u0017WN\u0017/\u001f\u0007T\u0005\u0006+\u0017\u0001Q_K.\u0013\u0014S\u0005η";
      u[3] = "\n0\u00151.Z\n0\u0002m\"U\u0010{\u0002s\"@\u0017\nP*r";
      u[4] = "MIp0^USAj\u007f<IT\\";
      u[5] = "t\u0002oiO*\u007f\r~&.$t\u0006z|";
      u[6] = boolean.class;
      v[6] = "java/lang/Boolean";
      u[7] = "!~\u007f\u001d`\u0005=d}Az\u0011-g6P}\u0002+\"kVf\u0004'b\u007f\u001dA\u0015:xq]u";
      u[8] = "\f\u0013Y6\u0012]\u0010\t[j\bI\u0000\n\u0010{\u000fZ\u0006OM}\u0014\\\n\u000fY6\"G\f\r[y\u000e{\u0006\u0015Jq\u000eO";
      u[9] = int.class;
      v[9] = "java/lang/Integer";
      u[10] = "wGeM\t9wGr\u0011\u00056m\fr\u000f\u0005#j}#VRa";
      u[11] = "\u00076\u0006C\u0000}\u00076\u0011\u001f\fr\u001d}\u0011\u0001\fg\u001a\fG_X$";
      u[12] = "1_)4j\u0015:P8{\u0006\u00164R:4*";
      u[13] = "{(q<\u0012\rg2s`\b\u0019w18q\f\u0011q4b<\t\u0015d68ӌ";
      u[14] = "\u0006g {(gsG+t9(\u000e_8s0af";
      u[15] = "gH@U\r7{RB\t\u0017#kQ\t\u0018\u00100m\u0014I\u0014\u000b+nSD\u001a\u000b+gT\t\u000f\u00062m\u0014i\u0014\u000b+nSD\u001a\u000b+gT";
      u[16] = "h\u001by@l:\u001d;rO}u|5yDy/\b";
      u[17] = "q\u001b&#sr\u0004;-,b=e5&'fg\u0011";
      u[18] = "ixZ-/\nfm\u0002\u0019S-";
      u[19] = "W=4\u001a\u001cf[55QUnG=7\u001a1z[<\u001cX\u001edQ<-";
      u[20] = "V&Io^\fZ.H$\u0017\u0004F&Jos\u0010Z'k#S\u0006V=";
      u[21] = "C'uUHW_=w\tRCO><\u0018VKI;fU[RE{g\u000fSN_{E\u001eXwX<~\b";
      u[22] = "s/uSUV|:-Z\u000fLi`KF\u000fHK+pB\u0014Vj+'p\u0014\\`\u0006b\\\u001fT|<";
      u[23] = "YRX<[lVG\u00005\u0001vC\u001df)\u0001raV]-\u001al@V";
      u[24] = "vm\u0018\tSL}b\tF>L}\u007f\u001d";
      u[25] = "Tjf\u0011g\u0000HpdM}\u0014Xs/\\y\u001c^vu\u0011t\u0005R6gZt\u0001Njd\u0011}\u0000_6IJq0W}lZ{\u0001";
      u[26] = void.class;
      v[26] = "java/lang/Void";
      u[27] = "egj#6^y}h\u007f,Ji~#n+Yo;kh%_\u007fgh#\rmotyx6NIzck-L\u007fglo(N";
      u[28] = "\u0014k\u0016\n\u00121=R\n\u0010\u0010m'F\u001a\u0013[| U\u001cV\u0006z;S\u0010\u0016\u00121\u001cB\r\f\u001cq(\u001c";
      u[29] = "4dL\u0016\u0001y*lVYLc0fO\u0005]i0q\u00142Wi=pN\u0018]_;wL\u001eLi";
      u[30] = "2g1~{v9h 1\u0007o6h&}9\u007f";
      u[31] = "zoYM\u0011lfu[\u0011\u000bxvv\u0010\u0000\u000fppsJMķ";
      u[32] = "`\u000eZ\u0003j\u001e|\u0014X_p\nl\u0017\u0013Nw\u0019jRQB\u007f\ff\u0012Z\u0003Q'`\u001bZHj";
      u[33] = "$hZb=;8rX>'/(q\u0013/ <.4Q#()\"tZb\u0006\u0002$}";
      u[34] = "r\u001eg$y~\u0007>l+h1f0g lk\u0012";
      u[35] = "2<";
      u[36] = "`5,*<;k:=eF?x;-*p;o";
      u[37] = "bty\u001aYY~n{FCMnm0WD^h(k@B@~(J]FI\u007f";
      u[38] = double.class;
      v[38] = "java/lang/Double";
      u[39] = "r$_Gill,E\b$vv&\\T5|v1\u0007r.t}\u0010GO3";
      u[40] = long.class;
      v[40] = "java/lang/Long";
      u[41] = "B53w=\u0013H*)o\u0005\u0005S8;hhn\u0010m1lx\fJm7}\u0005\u0005I41,x\u000fV.)\u0014";
      u[42] = "\nf?\u0004+3\u0010g+m6ZSf!\u001538\tf'\u0004NcR=:\u0010,9R;+m";
      u[43] = "'('<lX|>:4\u0002K\u001e}bvlF`z4or\"$z-jf\\#,4t\u0002";
      u[44] = "Ry\\LvT\u000b9\fK\u0004]\u00028m\u001a`O\u0002D\b\u0012~]R?KOu\ro";
      u[45] = "Z\u0014\u001eFY>JD\u0016Ee*JP\u0017L\tRZ[\rE\u0017kHV\fQen\u0013K]C\u0018=]L\\!";
      u[46] = "2$3\u0010|) ydK\u0012=1|1d\u007f:\u0006w$V\u007f= \u001a6Ks%dg<Ti=\\t\"D|<<j2B}F3\u007f1Hm80&mL\u0012";
      u[47] = "\u0004\u000fcbbkG\u001bg?\u001d0V\u0017?`q\u0002\u0007Pc8%U\u0002S<\u007f`7XS:n\u001de\u0000\f'6fj\u0006\u000e1\u0007";
      u[48] = "\u0003_Kl\u007f\u0004\tV\u001ewE\bT]@},\u0004mS@m(b\u000f\nD!'\u001f\\DC E";
      u[49] = "\u001aH'E!\u0017[\u001b9Y\u001e\u0015\u0007d4]z\b\u001b!/@.\b\u001a\u001a5Ve\u0003`[,\t\u007f\u0013[A:Bti";
      u[50] = "G\u0006=O.\u000fU[j\u0014@\u0007Gz(\u0013&`F@n\tpPLG.\r@\u000eVW=\u000e \u0010FQ<t";
      u[51] = "}\f\u0007I{G~U[M\u0004Su\u0005\u001a*?Xh\u0006VQ|\u0005cVk";
      u[52] = "y\u001f\u0018ep\u000f%\u0006T{\u001a\u001fu\b\u000bbf\bb<\u0007ef\u0004~\b\u0011\u0019x\u0018 \u001f\u0018#\"Y'\u0004jx+U![\u000e\u007fyY%g";
      u[53] = "5<_w?'n/C3Vt82bm9t84&o;t(0Ea1|'N";
      u[54] = "Nu|grK\u0014ghfN_B}`\u0007w\u0018H\u007f{e-\u0018Nn\u0006a5ER<tgqRM\u0007g6~\u0019\u0017c`dr\u001d+";
      u[55] = "\u0011o(\u001e|v\tkyG\u0016\u009duvy\u001du:\u001ej>\u000bw";
      u[56] = "\u001c \u0003\u0012)\u0006\fp\u000b\u0011\u0015\u0010\bd\u001c\t\u0015\u000bT/HIq\f\u0006#Lu";
      u[57] = "\u0012\\\u0005oLJV]\nb2AE\t`=SRFX\u001b~\u000eY\u0016e\\6R\u0019K\u0018\u000fxU\u0018)";
      u[58] = "o2X(Ioe;\r3sw63J94g_k\u00074Bk\"8I3C\to2X(Ioe;\r3s";
      u[59] = "\u0018\u0016x*A8\b\rn#<m\u0019\u0017U*}d\bk\"6[nN\u0000`*@nt";
      u[60] = "\u0013>\u0001C\u0004fH-\u001d\u0007m!\u001e04S\u00161\t-\u0000B\f=\u0015LA\u0006\u000e\"\u000e.\u001b\u0006\b3s-I\u000eTf\u0017*\u001b\u0002PZ";
      u[61] = "uk*,i\u001a.}7$\u0007ȢL:ium\trc5ha";
      u[62] = ":Wn&\u000f=aAs.aŻ\u0003\u0006-\u007f\u000b.=_qb\u0007";
      u[63] = "Q\u0015{V\\\u0006\n\u0003f^2ǶhDd\t^F\u0003\u0006x\u0012^";
      u[64] = "B\u00180\u000b\u00009O\bnMf+B\t\u0001J^'W\bc\u0010^!Fum\u000e\u0002?RO}\u0015\u00146/";
      u[65] = "\u0015\u001a=5\u0013\u0014N\f =}˸,K\"j\u0011TG\t>q\u0011";
      u[66] = "\u0014)ON=LUzQR\u0002w/\u0006`nOin:T@~\r\u0010{\u0007^b";
      u[67] = "i>F_\u0012Q'?A\u001bmρX=\u001a\r\u0016C63E\u0000\n>";
      u[68] = "*BAT=~$B[\u0016M9C\u001b\u0000M5h!A\u0000K$\u0015z\u001a[V0w \u001a]GM";
      u[69] = "\t\u001bn1x\u0010\u0015\\x3\u0005\u0016\u001aJb/y\u0016jDx(|\u0016\u0007Bo(b{\u000b\u00169k9\u001f\fD5o\u0005";
      u[70] = "VZ\u001dTA9\rL\u0000\\/˭oRTQ\u0017\u007f\u0002\\]\u0001OC";
      u[71] = "\u001f+fyy\\D={q\u0017м&%/q.\u001aB\"}}*&";
      u[72] = "oj?w:N+k0zDP3\u001a d-]T5!{=\u0017&3el\",2(?g\u007f^4l(xD";
      u[73] = "N\u0011vNU-U\u0003gH3y[\u0000Z\u0019Hm_\u0013rt\n.U\u0004b\u0016P.S\u0015\u001f";
      u[74] = "*$vjGaq2kb)Љ\u001321 N'\u007f\"a(M";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = u[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4]);
            u[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               u[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     u[var4] = var13;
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
               var12 = T(357610859820367L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = u[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               u[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(357610859820367L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     u[var4] = var19;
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
               var23 = T(357610859820367L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 234 && var8 != 216 && var8 != 'M') {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'x') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 234) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 216) {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_FD0158" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
