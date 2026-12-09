package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.џ;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_ADEFEA extends ToggleableModule {
   private final BooleanSetting Ҳ;
   public static float Ѹ;
   private final NumberSetting<Float> Ǳ;
   private static final long a = C_D10D50.a(-2541329734833848609L, -7218262996048079974L, MethodHandles.lookup().lookupClass()).a(264415906924410L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[64];
   private static final String[] g = new String[64];

   static {
      long var9 = a ^ 93295430701574L;
      b();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[5];
      int var5 = 0;
      String var4 = ".\u0096ø\u0016s\u0001$\u0012\u001d?\u009aù¹(?Ã\u0010®¾\u001fP '´ú\u0094\r¨(ïfß| Áâ\u008bu\u009b<\u0089ý8Dç\u0098ÿ4ýjÀ ×Ò\u0012¡\rd÷\u001f¥\u0003õ3²`";
      int var6 = ".\u0096ø\u0016s\u0001$\u0012\u001d?\u009aù¹(?Ã\u0010®¾\u001fP '´ú\u0094\r¨(ïfß| Áâ\u008bu\u009b<\u0089ý8Dç\u0098ÿ4ýjÀ ×Ò\u0012¡\rd÷\u001f¥\u0003õ3²`"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[5];
                     long var18 = 6439885089071423325L;
                     Ѹ = 1.0F;
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "ú×ßª\u008eÜÊMÝjôÐ\u0010ÿÿN(ôÐX\u001c\bâ6$þÑ\u0006Úß\u0084N¯¯*®\u0007ËãE¥fµ\rý15÷×ÎÇ\u008fl~¦¸w";
                  var6 = "ú×ßª\u008eÜÊMÝjôÐ\u0010ÿÿN(ôÐX\u001c\bâ6$þÑ\u0006Úß\u0084N¯¯*®\u0007ËãE¥fµ\rý15÷×ÎÇ\u008fl~¦¸w".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 87702781291323L;
      long var10000 = 2333438860017641056L;
      long var10001 = 2333535902259337735L;
      return String.valueOf(Ѹ);
   }

   @Override
   public boolean isListening() {
      int var10002 = 2 ^ 3;
      return (boolean)(2 ^ 3);
   }

   public Module_ADEFEA() {
      long var1 = a ^ 89726554102766L;
      short var10002 = 12390;
      long var10003 = 6411405292161860940L ^ var1;
      short var6 = 5596;
      long var10004 = 2001744130909741297L ^ var1;
      var10004 = -8020048160703735394L;
      super("Timer", "Speeds up the game", ModuleCategory.WORLD);
      short var16 = 22404;
      long var10005 = 4128414085112980141L ^ var1;
      var10005 = -8020769203342428047L;
      long var10006 = -8020482275505134008L;
      Float var23 = 2.0F;
      long var10007 = -8020482275505134008L;
      Float var29 = 0.1F;
      long var10008 = -8020482275505134008L;
      NumberSetting var4 = new NumberSetting<>("Speed", var23, var29, 10.0F);
      var10004 = -8019936622652656804L;
      this.Ǳ = var4.incremental(0.1F);
      short var7 = 21842;
      var10004 = 1069946564595802233L ^ var1;
      var10004 = -8020879394090233511L;
      int var20 = 3 & 4;
      boolean var30 = true;
      var10005 = -8020383778906573490L;
      this.Ҳ = new BooleanSetting("TPS Sync", Boolean.valueOf((boolean)var20));
      long var10000 = -8020210798324496977L;
      C_95D639 var3 = d<"ò">(џ.π, -8019010732090924238L, var1);
      var10002 = 25393;
      var10003 = 1608529174236419609L ^ var1;
      var10003 = -8020769203342428047L;
      IFieldRegistry$Accessor var10 = () -> {
         long var0 = a ^ 93972255028900L;
         long var10000x = -144940973660603393L;
         long var10001x = -145380511602160894L;
         return Ѹ;
      };
      var10004 = -8020594593213259981L;
      var3.registerField(this, "speed", (String)var10);
      boolean var11 = true;
      Setting[] var10001 = new Setting[2];
      boolean var12 = true;
      int var13 = 3 & 4;
      boolean var25 = true;
      var10005 = -8019293621491283276L;
      var10001[var13] = this.Ǳ;
      int var14 = 2 ^ 3;
      int var27 = 2 ^ 3;
      var10005 = -8020176191868696314L;
      var10001[var14] = this.Ҳ;
      d<"ò">(this, var10001, -8019120460029980239L, var1);
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void ĥ(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_ADEFEA.a J
      // 003: ldc2_w 103988604695505
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4075267702222686535
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 4
      // 019: ifnull 080
      // 01c: ldc2_w 4074971405216771090
      // 01f: lload 2
      // 020: pop2
      // 021: pop2
      // 022: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 025: ldc2_w 4074488390163158793
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 02e: ifnull 066
      // 031: goto 041
      // 034: ldc2_w 4074368024825027682
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast net/minecraft/class_151
      // 03d: invokestatic org/rusherhack/client/impl/Module_ADEFEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 040: athrow
      // 041: ldc2_w 4074971405216771090
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04a: ldc2_w 4073709885763147465
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 053: ifnonnull 081
      // 056: goto 066
      // 059: ldc2_w 4074368024825027682
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast net/minecraft/class_151
      // 062: invokestatic org/rusherhack/client/impl/Module_ADEFEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 065: athrow
      // 066: fconst_1
      // 067: ldc2_w 4073535652492852874
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: putstatic org/rusherhack/client/impl/Module_ADEFEA.Ѹ F
      // 070: goto 080
      // 073: ldc2_w 4074368024825027682
      // 076: lload 2
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/client/impl/Module_ADEFEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: return
      // 081: new org/rusherhack/client/api/events/client/EventTimerSpeed
      // 084: dup
      // 085: fconst_1
      // 086: invokespecial org/rusherhack/client/api/events/client/EventTimerSpeed.<init> (F)V
      // 089: astore 0
      // 08a: ldc2_w 4073991155212722204
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: getstatic org/rusherhack/client/џ.Վ Lorg/rusherhack/core/event/EventBus;
      // 093: aload 0
      // 094: ldc2_w 4074314058560092799
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: checkcast org/rusherhack/core/event/type/Event
      // 09d: invokevirtual org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 0a0: aload 4
      // 0a2: ifnull 1cf
      // 0a5: aload 0
      // 0a6: dup
      // 0a7: ldc2_w 4075604191866337735
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: invokevirtual org/rusherhack/client/api/events/client/EventTimerSpeed.getSpeed ()F
      // 0b0: ldc2_w 4073535652492852874
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: putstatic org/rusherhack/client/impl/Module_ADEFEA.Ѹ F
      // 0b9: ldc2_w 4075128631900398477
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: invokevirtual org/rusherhack/client/api/events/client/EventTimerSpeed.shouldOverrideTimer ()Z
      // 0c2: ifne 1b1
      // 0c5: goto 0d5
      // 0c8: ldc2_w 4074368024825027682
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/client/impl/Module_ADEFEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: aload 1
      // 0d6: ldc2_w 4074791415669903058
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 0df: aload 4
      // 0e1: ifnull 136
      // 0e4: goto 0f4
      // 0e7: ldc2_w 4074368024825027682
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast net/minecraft/class_151
      // 0f0: invokestatic org/rusherhack/client/impl/Module_ADEFEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f3: athrow
      // 0f4: ifeq 1b1
      // 0f7: goto 107
      // 0fa: ldc2_w 4074368024825027682
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast net/minecraft/class_151
      // 103: invokestatic org/rusherhack/client/impl/Module_ADEFEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 106: athrow
      // 107: aload 1
      // 108: ldc2_w 4075075105144348985
      // 10b: lload 2
      // 10c: pop2
      // 10d: pop2
      // 10e: getfield org/rusherhack/client/impl/Module_ADEFEA.Ҳ Lorg/rusherhack/core/setting/BooleanSetting;
      // 111: ldc2_w 4074516835313408924
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 11a: checkcast java/lang/Boolean
      // 11d: ldc2_w 4073728837179550295
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 126: goto 136
      // 129: ldc2_w 4074368024825027682
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast net/minecraft/class_151
      // 132: invokestatic org/rusherhack/client/impl/Module_ADEFEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 135: athrow
      // 136: ifeq 16f
      // 139: ldc2_w 4073808704948854769
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 142: ldc2_w 4074618617300775277
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: invokeinterface org/rusherhack/client/api/system/IServerState.getTPS ()F 1
      // 14d: ldc_w 20.0
      // 150: fdiv
      // 151: ldc2_w 4073535652492852874
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: putstatic org/rusherhack/client/impl/Module_ADEFEA.Ѹ F
      // 15a: aload 4
      // 15c: ifnonnull 1b1
      // 15f: goto 16f
      // 162: ldc2_w 4074368024825027682
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: checkcast net/minecraft/class_151
      // 16b: invokestatic org/rusherhack/client/impl/Module_ADEFEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16e: athrow
      // 16f: ldc2_w 4073535652492852874
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: getstatic org/rusherhack/client/impl/Module_ADEFEA.Ѹ F
      // 178: aload 1
      // 179: ldc2_w 4074264495273370251
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: getfield org/rusherhack/client/impl/Module_ADEFEA.Ǳ Lorg/rusherhack/core/setting/NumberSetting;
      // 182: ldc2_w 4074516835313408924
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 18b: checkcast java/lang/Float
      // 18e: ldc2_w 4074882944947889936
      // 191: lload 2
      // 192: pop2
      // 193: pop2
      // 194: invokevirtual java/lang/Float.floatValue ()F
      // 197: fmul
      // 198: ldc2_w 4073535652492852874
      // 19b: lload 2
      // 19c: pop2
      // 19d: pop2
      // 19e: putstatic org/rusherhack/client/impl/Module_ADEFEA.Ѹ F
      // 1a1: goto 1b1
      // 1a4: ldc2_w 4074368024825027682
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast net/minecraft/class_151
      // 1ad: invokestatic org/rusherhack/client/impl/Module_ADEFEA.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b0: athrow
      // 1b1: ldc2_w 4073535652492852874
      // 1b4: lload 2
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: getstatic org/rusherhack/client/impl/Module_ADEFEA.Ѹ F
      // 1ba: ldc_w 0.01
      // 1bd: ldc2_w 4075747138017813191
      // 1c0: lload 2
      // 1c1: pop2
      // 1c2: pop2
      // 1c3: invokestatic java/lang/Math.max (FF)F
      // 1c6: ldc2_w 4073535652492852874
      // 1c9: lload 2
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: putstatic org/rusherhack/client/impl/Module_ADEFEA.Ѹ F
      // 1cf: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 114898710629641L;
      long var10001 = -4156771897289523118L;
      Ѹ = 1.0F;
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9620;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_ADEFEA", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_ADEFEA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 4;
               case 1 -> 19;
               case 2 -> 24;
               case 3 -> 32;
               case 4 -> 20;
               case 5 -> 14;
               case 6 -> 52;
               case 7 -> 7;
               case 8 -> 50;
               case 9 -> 44;
               case 10 -> 23;
               case 11 -> 57;
               case 12 -> 34;
               case 13 -> 0;
               case 14 -> 51;
               case 15 -> 13;
               case 16 -> 43;
               case 17 -> 63;
               case 18 -> 11;
               case 19 -> 35;
               case 20 -> 10;
               case 21 -> 48;
               case 22 -> 42;
               case 23 -> 55;
               case 24 -> 15;
               case 25 -> 60;
               case 26 -> 12;
               case 27 -> 21;
               case 28 -> 41;
               case 29 -> 31;
               case 30 -> 16;
               case 31 -> 45;
               case 32 -> 5;
               case 33 -> 8;
               case 34 -> 2;
               case 35 -> 39;
               case 36 -> 18;
               case 37 -> 61;
               case 38 -> 22;
               case 39 -> 29;
               case 40 -> 62;
               case 41 -> 46;
               case 42 -> 47;
               case 43 -> 27;
               case 44 -> 3;
               case 45 -> 33;
               case 46 -> 17;
               case 47 -> 38;
               case 48 -> 30;
               case 49 -> 40;
               case 50 -> 9;
               case 51 -> 28;
               case 52 -> 1;
               case 53 -> 25;
               case 54 -> 54;
               case 55 -> 59;
               case 56 -> 36;
               case 57 -> 53;
               case 58 -> 37;
               case 59 -> 6;
               case 60 -> 56;
               case 61 -> 58;
               case 62 -> 49;
               default -> 26;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "B:?5?,^ =i%8N#vx!0H&,5$4]$vժ";
      f[1] = float.class;
      g[1] = "java/lang/Float";
      f[2] = "2TqjJ49[`%7,*\\il";
      f[3] = "|=\\~T\u0019`'^\"N\rp$\u00153J\u0005v!O~O\u0001c#\u0015ǀ";
      f[4] = "\u001cR|b$Nirwm5\u0001\u0014jdj<H|";
      f[5] = "WH:Bl\u0003KR8\u001ev\u0017[Qs\u000fq\u0004]\u0014.\tj\u0002QT:BP\u0003UX8\u001eM\u0013LN4\u0002y";
      f[6] = "`\u001fI2G\f|\u0005Kn]\u0018l\u0006\u0000\u007fZ\u000bjCKjP\u0017{CkjP\u0017{/[o";
      f[7] = "4W@S'B(MB\u000f=V8N\t\u001e:E>\u000bB\u000b0Y/\u000bS\u0004%Ru`Q\u0018;C";
      f[8] = void.class;
      g[8] = "java/lang/Void";
      f[9] = "zV\u000e[8\u0000zV\u0019\u00074\u000f`\u001d\u0019\u00194\u001aglK@d";
      f[10] = "5hX\u001e8f5hOB4i/#O\\4|(R\u001f\u0001e";
      f[11] = "-5{zT(-5l&X'7~l8X20\u000f8`\u000f";
      f[12] = "w\r,z\u0012[k\u0017.&\bO{\u0014e7\u000f\\}Q81\u0014Zq\u0011,z3Kl\u000b\":\u0007";
      f[13] = "br\t'97i}\u0018hX9bv\u001c2";
      f[14] = "v@>y_ljZ<%ExzYw4Ap|\\-yLip\u001c*.^m|_w\u001e~|kD<%~mxF<";
      f[15] = "\u0000tCxb<\u001cnA$x(\fm\n5| \nhPxq9\u0006(A u'\u001bu\n5| \nhPxU?\nhP\u0002y$\ntw&u,\u000b";
      f[16] = "(w:\u0001W\u001e#x+N4\u00136~";
      f[17] = "q\u0014\u0013Feeq\u0014\u0004\u001aijk_\u0004\u0004i\u007fl.Q[0";
      f[18] = "\u001b<0Oz~\u00103!\u0000\u0016}\u001e1#O:";
      f[19] = boolean.class;
      g[19] = "java/lang/Boolean";
      f[20] = "\"XEBux>BG\u001eol.A\f\u000fkd(DVBn`=F\fɓ";
      f[21] = "+\u0011\u0013x!\u000e7\u000b\u0011$;\u001a'\bZ5?\u0012!\r\u0000x2\u000b-M\u001232\u000f1\u0011\u0011x>\u0014 \u0016\u00183}/+\u0004\u0013:6\u001a&\u000f\u0011\u001b<\u001f1\u000f\u0011";
      f[22] = "uHJk|Z~G[$\u0014ZpHH";
      f[23] = "\u0012\u0004e\fzO\u000e\u001egP`[\u001e\u001d,AdS\u0018\u0018v\fiJ\u0014XENgX\u001c\u001aq";
      f[24] = "\rp6\u00031P\u0011j4_+D\u0001i\u007fN,W\u0007,\"H7Q\u000bl6\u0003\u0001J\rn4L-v\u0007v%D-B";
      f[25] = ":B#\u000fNM&X!STY6[jBPQ0^0\u000fѣ";
      f[26] = "X\u0001\u0005\u001e\u00103D\u001b\u0007B\n'T\u0018LS\u000e/R\u001d\u0016\u001e\u000b+G\u001fLƘ";
      f[27] = "0\u0013,=I;,\t.aS/<\nepW':\u000f?=Z>6O8jH::\feZ}':\r/A^)6\u0012?aBj\u001e\u0002(vH=0\u0013";
      f[28] = "*o\u001d%\u0017=6u\u001fy\r)&vTh\t! s\u000e%\u00048,3\u000fbK?,s\u001ed\u0012f&r\u0014\u007f\u00000139d\u000b< e\u000eJ\u0006<,r\u0014";
      f[29] = "\u001anR7db\u0006tPk~v\u0016w\u001bzye\u00102@m\u007f{\u00062c|dd\u001cs[";
      f[30] = ":{?O;E&a=\u0013!Q6bv\u0002%Y0g,O(@<'>\u0004(D {=O$_1|4\u0004g}:m-\r,s4}=\u0006&B,";
      f[31] = double.class;
      g[31] = "java/lang/Double";
      f[32] = "~\fE3\nMb\u0016Go\u0010Yr\u0015\f~\u0014Qt\u0010V3\u0019HxPDx\u0019Ld\fG3\u0015Wu\u000bNxVu~\u001aWq\u001d";
      f[33] = "\u0001Yt\f.S(`h\u0016,\u000f2tx\u0015g\u001e5g~P:\u0018.ar\u0010.S\tpo\n \u0013=.";
      f[34] = "b\u00116H\\p:\u0018\"pǞ\f0\t\u007f\u000fB2a\u0001w\u001b";
      f[35] = "d*'}NC;!pzw\u0007?3a\u0004J\u0013:8q5\u0018C2:\u001d:J\u001f'pwx\u0013O9H";
      f[36] = "`\u000e\u0018\u0005dZ8\u0007\f=v&7\u0010\fOrOpU[V\u001f\u0018u\u0000\u0012Pv_0W\u000b=";
      f[37] = "Vl\u0002/\b\u001c\r}\nh4\u000e\bb\u0005<cYV5]P\u000b\u0010Vo\u001c H\r\n0";
      f[38] = "\u0012\u0000}\u0001,\bE\\rC\u0010\u0017O\u001e@\u001at\u0005Ob/MiC_\u0013d\b*\u0004\"";
      f[39] = "7hd^\u001a~`{ ^c ke\u0002o8O?(<J\b=}b9Ec";
      f[40] = "_6I7\u0006\u0005\u0007?]\u000fЍy\u000feSr\u0016\u000bM/V}";
      f[41] = "\u0010\t\f.=*J\u000f\u001f&A2@\u0012\u001f1\u0006\")OS><'[\r\u0019;3L\u0010\t\f.=*J\u000f\u001f&A";
      f[42] = "34{.n=h%siR/m:|=\u0005x2g'Q9+i1%.=0s3";
      f[43] = "^{Kh\u0003\u0017\nw\u0017<|FRbB:\u0015JklB*\u0011,YlK%\u001fI\\f\u0019n|";
      f[44] = "M\u0003\u001c?rtJZ\u0014!\u0014Т TO0r/\u001dS\u00168l";
      f[45] = "!8.\tC\u0017&)1\u0004{\u000f)+>N\u0007\u0018>\u001f2I\u0007\u0014\"+$5\u001d\u0019;}$[\u001f\t8~_\u000bF\u0015;|5I\u001fE%D";
      f[46] = "r\bE1Kpj\rN='Ւ\u0012UUn^-.\n^9Y";
      f[47] = "_h9n)\u0019Gm2bEǡ?hw`;\rM2-wy}";
      f[48] = "\u0007\u001bMe\u0015&]AZ'e.\u000bHG`\u00199\u001ciGv\u00018f\u0016\u0018b^)\u0017]]!\u0019T_XHi\u00192\u0005^[ae5\u001aYHv\u00062\u001fC\u001d\u001b[i\u0006X\u001eq\u00190VF&";
      f[49] = "`l\u0004XPod1G\u00132ʬZ5\u0002\u0006O(7hG\u001bL\u0014";
      f[50] = ":4,0oS:t!7T\u0012=,-4\u0013\u0002Tqa;)\u0007&3+>&l:4,0oS:t!7T";
      f[51] = "w\u000b^zP|#\u0007\u0002./9u\u0011N(h)\u001c\u0019Z(]$y\u001cPz\u0016Gw\u000b^zP|#\u0007\u0002./";
      f[52] = "d#\u0002\u0005!\u0006:3WJY\u0016\u0006dA\u001b+F`>G\b#:?\"P\u0007%\\e$C\u000fY";
      f[53] = "\u001a\u0013\u0001u{w\u001c\u0013\u0001|Ka\u001e\u000e#m&c\u001frA$)s\u0018\u0000\u0003n,|s";
      f[54] = "O3r3D\u001e\\`i{#\u0002,drdQRJ>twY.\u0015\"cx_HO$pp#";
      f[55] = "0G\u0001\u001e?r%\u0018\u0019\u0003\u0004p3U{V5w'N\t\u0014\u007fr(%B^fh1W\u0000\u0014cgZ\u001cJ\ry~(^\u0000\bv\u0015";
      f[56] = "l,m:8\u000b?1lqQ=H\u0007HOQ\u0001~<5j8Rc=~";
      f[57] = "4i{CQ`easW4?ix0QQ3io#X4:lo+DDb7rv<\u000f$>l/\u0002^,6xJ";
      f[58] = "6{,\u0018B}ci'\r&{ Z*\u001aI~6jM\u0019Ow)e(\u001cE%b\u0006";
      f[59] = "F~\rX\u0015NF>\u0000_.\u001fLe\u0018Mp\u0018L\u007f\u001c1\u0017@J\u007f\u001aCU\nOpq";
      f[60] = "\u007f\\oB!\u0017oZw\u001f\u001e\u0010{d/G}\n,\u0018tVuM";
      f[61] = "KZ_C\u001b\u000bS_TOwΧ+[LT\u0012\u0003OCI_\u001e";
      f[62] = "rSn$\u0006\t*Zz\u001cӇutL|yD\nt\u000e,%";
      f[63] = "rY\u000f\u0011F&tY\u000f\u0018v${_\u000b\u0015\u001a\u0018eU\f\u000b\u00173vd\u0017\u0014\u001b%\u001bT\u001f\u001c\u0004<~Q\u0015NO_";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = D(933012140462309L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(933012140462309L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     f[var4] = var19;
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
               var23 = D(933012140462309L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'H' && var8 != 218 && var8 != 'Q' && var8 != 223) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 242) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 245) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'H') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_ADEFEA" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
