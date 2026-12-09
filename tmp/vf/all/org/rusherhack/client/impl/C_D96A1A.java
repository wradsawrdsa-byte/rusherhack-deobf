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
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_D96A1A extends TextHudElement {
   private static int ε;
   private static final long e = C_D10D50.a(-5346639348069493956L, 2139109487271529712L, MethodHandles.lookup().lookupClass()).a(66303045689060L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[44];
   private static final String[] u = new String[44];

   public static int ʨ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D96A1A.e J
      // 03: ldc2_w 86297135866122
      // 06: lxor
      // 07: lstore 0
      // 08: ldc2_w -2958789349465302419
      // 0b: lload 0
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 11: ldc2_w -2958665527526578807
      // 14: lload 0
      // 15: pop2
      // 16: pop2
      // 17: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a: ldc2_w -2954500756404013486
      // 1d: lload 0
      // 1e: pop2
      // 1f: pop2
      // 20: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 23: ldc2_w -2958470701620692934
      // 26: lload 0
      // 27: pop2
      // 28: pop2
      // 29: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 2c: ldc2_w -2958665527526578807
      // 2f: lload 0
      // 30: pop2
      // 31: pop2
      // 32: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 35: ldc2_w -2954500756404013486
      // 38: lload 0
      // 39: pop2
      // 3a: pop2
      // 3b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 3e: ldc2_w -2954788908983526740
      // 41: lload 0
      // 42: pop2
      // 43: pop2
      // 44: invokevirtual net/minecraft/class_1297.method_5667 ()Ljava/util/UUID;
      // 47: ldc2_w -2954379250268283102
      // 4a: lload 0
      // 4b: pop2
      // 4c: pop2
      // 4d: checkcast java/util/UUID
      // 50: invokevirtual net/minecraft/class_634.method_2871 (Ljava/util/UUID;)Lnet/minecraft/class_640;
      // 53: astore 3
      // 54: astore 2
      // 55: bipush 3
      // 56: bipush 4
      // 57: iand
      // 58: bipush 1
      // 59: dup
      // 5a: pop2
      // 5b: istore 4
      // 5d: aload 3
      // 5e: aload 2
      // 5f: ifnonnull 76
      // 62: ifnull 81
      // 65: goto 75
      // 68: ldc2_w -2957965512131199955
      // 6b: lload 0
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast java/lang/NumberFormatException
      // 71: invokestatic org/rusherhack/client/impl/C_D96A1A.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 74: athrow
      // 75: aload 3
      // 76: ldc2_w -2954867833427540115
      // 79: lload 0
      // 7a: pop2
      // 7b: pop2
      // 7c: invokevirtual net/minecraft/class_640.method_2959 ()I
      // 7f: istore 4
      // 81: iload 4
      // 83: aload 2
      // 84: ifnonnull db
      // 87: ifne d9
      // 8a: goto 9a
      // 8d: ldc2_w -2957965512131199955
      // 90: lload 0
      // 91: pop2
      // 92: pop2
      // 93: checkcast java/lang/NumberFormatException
      // 96: invokestatic org/rusherhack/client/impl/C_D96A1A.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 99: athrow
      // 9a: ldc2_w -2958402687505618108
      // 9d: lload 0
      // 9e: pop2
      // 9f: pop2
      // a0: getstatic org/rusherhack/client/impl/C_D96A1A.ε I
      // a3: aload 2
      // a4: ifnonnull db
      // a7: goto b7
      // aa: ldc2_w -2957965512131199955
      // ad: lload 0
      // ae: pop2
      // af: pop2
      // b0: checkcast java/lang/NumberFormatException
      // b3: invokestatic org/rusherhack/client/impl/C_D96A1A.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // b6: athrow
      // b7: bipush -1
      // b8: bipush 1
      // b9: dup
      // ba: pop2
      // bb: if_icmpeq d9
      // be: goto ce
      // c1: ldc2_w -2957965512131199955
      // c4: lload 0
      // c5: pop2
      // c6: pop2
      // c7: checkcast java/lang/NumberFormatException
      // ca: invokestatic org/rusherhack/client/impl/C_D96A1A.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // cd: athrow
      // ce: ldc2_w -2958402687505618108
      // d1: lload 0
      // d2: pop2
      // d3: pop2
      // d4: getstatic org/rusherhack/client/impl/C_D96A1A.ε I
      // d7: istore 4
      // d9: iload 4
      // db: ireturn
   }

   public C_D96A1A() {
      long var1 = e ^ 6769589525783L;
      short var10000 = 13978;
      long var10001 = 4905234981911300900L ^ var1;
      short var10003 = 3259;
      long var10004 = 2821243728965153028L ^ var1;
      super("S m.");
      long var10002 = -6129781296442042954L;
      String var3 = CommandProcessingSink.$("The latency between your game to the server");
      var10002 = -6132882855776850206L;
      this.setDescription(var3);
   }

   @Subscribe
   private void Τ(EventLoadWorld var1) {
      long var2 = e ^ 112975127746655L;
      boolean var10002 = true;
      long var10001 = -5790348384756706799L;
      ε = -1;
   }

   static {
      long var9 = e ^ 138958971596881L;
      l();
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
      String var4 = "!4t¶W\u0084ô\\\u000e,\"éÆfÃ¨HÖ\u0004U.<\u0000gös1\u0084+:\u0005¿ÅÇÑ\u001eßZ{Ñ¸ïÜ$ÒV\u001aùa\u001f·þ4ø|_\u0088VI\u0002DÇ\u009f¶¦C¥\u0096UOã(5;Xñ\u007f\" ¦AÕvVúWÚ¹E";
      int var6 = "!4t¶W\u0084ô\\\u000e,\"éÆfÃ¨HÖ\u0004U.<\u0000gös1\u0084+:\u0005¿ÅÇÑ\u001eßZ{Ñ¸ïÜ$ÒV\u001aùa\u001f·þ4ø|_\u0088VI\u0002DÇ\u009f¶¦C¥\u0096UOã(5;Xñ\u007f\" ¦AÕvVúWÚ¹E"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = e(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     f = var7;
                     o = new String[4];
                     boolean var23 = true;
                     long var18 = -4059268890823640545L;
                     ε = -1;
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

                  var4 = "_Í~»Ï(ò#2*ëÖÆS\rj\u0010Ô\u001dB\n\u0095¹¾\u0007ù\u0013»Û*oß\u00ad";
                  var6 = "_Í~»Ï(ò#2*ëÖÆS\rj\u0010Ô\u001dB\n\u0095¹¾\u0007ù\u0013»Û*oß\u00ad".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   @Override
   public String getText() {
      long var1 = e ^ 58794010509701L;
      long var10000 = -5300700082684853090L;
      int var3 = ʨ();
      long var10001 = -5300658368963435456L;
      return String.valueOf(var3);
   }

   @Subscribe
   private void ɪ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_D96A1A.e J
      // 003: ldc2_w 126957717517483
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4850792175307247564
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 4854752071466562106
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 021: dup
      // 022: astore 5
      // 024: aload 4
      // 026: ifnonnull 051
      // 029: instanceof net/minecraft/class_2772
      // 02c: ifeq 059
      // 02f: goto 03f
      // 032: ldc2_w 4850956253588334988
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast java/lang/NumberFormatException
      // 03b: invokestatic org/rusherhack/client/impl/C_D96A1A.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 03e: athrow
      // 03f: aload 5
      // 041: goto 051
      // 044: ldc2_w 4850956253588334988
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast java/lang/NumberFormatException
      // 04d: invokestatic org/rusherhack/client/impl/C_D96A1A.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 050: athrow
      // 051: checkcast net/minecraft/class_2772
      // 054: dup
      // 055: astore 0
      // 056: goto 05a
      // 059: return
      // 05a: ldc2_w 4854204879512659369
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: invokevirtual net/minecraft/class_2772.comp_2283 ()Lnet/minecraft/class_2561;
      // 063: ldc2_w 4851055948155472063
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 06e: ldc2_w 4850907648841220702
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: checkcast java/lang/String
      // 077: invokestatic org/rusherhack/client/api/utils/ChatUtils.stripFormatting (Ljava/lang/String;)Ljava/lang/String;
      // 07a: dup
      // 07b: astore 5
      // 07d: dup
      // 07e: sipush 14321
      // 081: ldc2_w 1961501179950425073
      // 084: lload 2
      // 085: lxor
      // 086: pop2
      // 087: pop
      // 088: ldc_w "<enc:4146577c>"
      // 08b: ldc2_w 4851149654657902748
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: checkcast java/lang/String
      // 094: ldc2_w 4850430612860060149
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: checkcast java/lang/String
      // 09d: invokevirtual java/lang/String.lastIndexOf (Ljava/lang/String;)I
      // 0a0: istore 0
      // 0a1: sipush 28149
      // 0a4: ldc2_w 6884179700434745844
      // 0a7: lload 2
      // 0a8: lxor
      // 0a9: pop2
      // 0aa: pop
      // 0ab: ldc_w " ping"
      // 0ae: ldc2_w 4851169807579544586
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast java/lang/String
      // 0b7: invokestatic org/rusherhack/core/command/processing/CommandProcessingSink.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0ba: ldc2_w 4850430612860060149
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: checkcast java/lang/String
      // 0c3: invokevirtual java/lang/String.lastIndexOf (Ljava/lang/String;)I
      // 0c6: istore 6
      // 0c8: iload 0
      // 0c9: bipush -1
      // 0ca: bipush 1
      // 0cb: dup
      // 0cc: pop2
      // 0cd: aload 4
      // 0cf: ifnonnull 17a
      // 0d2: if_icmpeq 178
      // 0d5: goto 0e5
      // 0d8: ldc2_w 4850956253588334988
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast java/lang/NumberFormatException
      // 0e1: invokestatic org/rusherhack/client/impl/C_D96A1A.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0e4: athrow
      // 0e5: iload 6
      // 0e7: bipush -1
      // 0e8: bipush 1
      // 0e9: dup
      // 0ea: pop2
      // 0eb: aload 4
      // 0ed: ifnonnull 17a
      // 0f0: goto 100
      // 0f3: ldc2_w 4850956253588334988
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast java/lang/NumberFormatException
      // 0fc: invokestatic org/rusherhack/client/impl/C_D96A1A.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0ff: athrow
      // 100: if_icmpeq 178
      // 103: goto 113
      // 106: ldc2_w 4850956253588334988
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast java/lang/NumberFormatException
      // 10f: invokestatic org/rusherhack/client/impl/C_D96A1A.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 112: athrow
      // 113: iload 6
      // 115: iload 0
      // 116: aload 4
      // 118: ifnonnull 17a
      // 11b: goto 12b
      // 11e: ldc2_w 4850956253588334988
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: checkcast java/lang/NumberFormatException
      // 127: invokestatic org/rusherhack/client/impl/C_D96A1A.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 12a: athrow
      // 12b: if_icmple 178
      // 12e: goto 13e
      // 131: ldc2_w 4850956253588334988
      // 134: lload 2
      // 135: pop2
      // 136: pop2
      // 137: checkcast java/lang/NumberFormatException
      // 13a: invokestatic org/rusherhack/client/impl/C_D96A1A.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 13d: athrow
      // 13e: aload 5
      // 140: iload 0
      // 141: bipush 2
      // 142: bipush 1
      // 143: dup
      // 144: pop2
      // 145: iadd
      // 146: iload 6
      // 148: ldc2_w 4850655674652746188
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 151: astore 0
      // 152: aload 0
      // 153: ldc2_w 4850688751376986952
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: checkcast java/lang/String
      // 15c: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 15f: ldc2_w 4850545458540265189
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: putstatic org/rusherhack/client/impl/C_D96A1A.ε I
      // 168: return
      // 169: pop
      // 16a: bipush -1
      // 16b: bipush 1
      // 16c: dup
      // 16d: pop2
      // 16e: ldc2_w 4850545458540265189
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: putstatic org/rusherhack/client/impl/C_D96A1A.ε I
      // 177: return
      // 178: bipush -1
      // 179: bipush 1
      // 17a: dup
      // 17b: pop2
      // 17c: ldc2_w 4850545458540265189
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: putstatic org/rusherhack/client/impl/C_D96A1A.ε I
      // 185: return
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5979;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_D96A1A", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D96A1A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 9;
               case 1 -> 53;
               case 2 -> 33;
               case 3 -> 19;
               case 4 -> 8;
               case 5 -> 56;
               case 6 -> 47;
               case 7 -> 35;
               case 8 -> 30;
               case 9 -> 17;
               case 10 -> 58;
               case 11 -> 5;
               case 12 -> 55;
               case 13 -> 40;
               case 14 -> 41;
               case 15 -> 45;
               case 16 -> 23;
               case 17 -> 52;
               case 18 -> 21;
               case 19 -> 0;
               case 20 -> 11;
               case 21 -> 43;
               case 22 -> 6;
               case 23 -> 49;
               case 24 -> 18;
               case 25 -> 62;
               case 26 -> 48;
               case 27 -> 57;
               case 28 -> 39;
               case 29 -> 31;
               case 30 -> 2;
               case 31 -> 10;
               case 32 -> 50;
               case 33 -> 13;
               case 34 -> 34;
               case 35 -> 3;
               case 36 -> 22;
               case 37 -> 28;
               case 38 -> 15;
               case 39 -> 63;
               case 40 -> 44;
               case 41 -> 20;
               case 42 -> 36;
               case 43 -> 7;
               case 44 -> 12;
               case 45 -> 24;
               case 46 -> 25;
               case 47 -> 61;
               case 48 -> 16;
               case 49 -> 60;
               case 50 -> 27;
               case 51 -> 54;
               case 52 -> 59;
               case 53 -> 29;
               case 54 -> 14;
               case 55 -> 1;
               case 56 -> 37;
               case 57 -> 38;
               case 58 -> 51;
               case 59 -> 26;
               case 60 -> 32;
               case 61 -> 46;
               case 62 -> 42;
               default -> 4;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = "/f'\u0019@\u000e3|%EZ\u001a#\u007fnT^\u0012%z4\u0019[\u00160xnr";
      q[1] = int.class;
      u[1] = "java/lang/Integer";
      q[2] = "{\u0001p\b%\u001b{\u0001gT)\u0014aJgJ)\u0001f;6\u0011\u007f@";
      q[3] = "i\n!8]Oi\n6dQ@sA6zQUt0g#\u0006\u0017";
      q[4] = "0ZE\u0000,\u0005,@G\\6\u0011<C\fM2\u0019:FV\u0000?\u00006\u0006GX;\u001e+[\f@;\u0004(GPEp5)MLZ\u000e\u0011<CGZ";
      q[5] = "\n@gqvl\n@p-zc\u0010\u000bp3zv\u0017z!j\"3";
      q[6] = "Dj?X)\u001cOe.\u0017T\u0004\\b'^";
      q[7] = "$\u00068z\u001ac8\u001c:&\u0000w(\u001fq7\u0004\u007f.\u001a+z\u0001{;\u0018qҊ";
      q[8] = "\u001bR#Q[%nr(^Jj\u0013j;YC#{";
      q[9] = "^VhxS$UYy74&@Ry|\u000f";
      q[10] = "\u00132`h]0\u000f(b4G$\u001f+)%C,\u0019.shN5\u0015nr2F)\u000fnD.N1)4n*\\";
      q[11] = "\u0018dx1\u00155\u0013ki~u,\u001fgk\"}6\u0000ho$~!\u0011`~$R6\u001c";
      q[12] = "1\u0006\u0007+o6-\u001c\u0005wu\"=\u001fNfr1;Z\u0003jp.?\u001a\u0004+m11\u0017\u0005vn*0\u0013NFr.3\u0015\u000eaM11\u0017\u0005vn*0\u00133ls(";
      q[13] = "Ql\u0003^b\u007fMv\u0001\u0002xk]uJ\u0013\u007fx[0\u0011\u0004yfM00\u0019}oL";
      q[14] = "Qh@m}]MrB1gI]q\t cA[tSmnXW4A&n\\KhBmg]Z4o6kmR\u007fJ&a\\";
      q[15] = void.class;
      u[15] = "java/lang/Void";
      q[16] = "A#?!ySA#(}u\\[h(cuI\\\u0019}< ";
      q[17] = "PFrp\u0001PNNh?zpsc";
      q[18] = "7\rx\u0002t47\ro^x;-Fo@x.*7:\u0018)";
      q[19] = "R/\u0010N\u001a!R/\u0007\u0012\u0016.Hd\u0007\f\u0016;O\u0015WQG";
      q[20] = "_c(K$Q_c?\u0017(^E(?\t(KBYkQ\u007f";
      q[21] = "l~\u000ePe\bpd\f\f\u007f\u001c`gG\u001d{\u0014fb\u001dPv\rj\".\u0012x\u001fb`\u001a";
      q[22] = "Hc6tW\tCl';6\u0007Hg#a";
      q[23] = "\u0017?XHZ\u0013_<Z\u00127\u0000I \u001d\u007f\rQ\u001e~e\u0012\\\u0004G*\u0006M\u000f\u0000\u0012E";
      q[24] = "eo\bS=fm$\u000e/˼_mdUUe?0#\u0007\u0016\\";
      q[25] = ",oV+n&yo\u000b6\u0005iyhK4By\u00105\fd\u007f.phK6<\u0017,oV+n&yo\u000b6\u0005";
      q[26] = "Yaa\r\tpM`'\u0015u(^v<\u0013\u0019\u001a\t:cMu&Yz'K\u000b5Qp3t\u001e4\fg$M\u0017#Uf\\";
      q[27] = "\u0018WOmT\u0012\u0015\u0017Lb5A\u0015\nZ>b\u0016K]\u0002RY^\u0006\u001d\u000e2GUJ\u0007";
      q[28] = "ik|Y[Hw`0CkMhfnD\u0007\u007f8$0\u001ckCoju\u001c\u0015Pg`a#";
      q[29] = ".7PYS%' \tX+y(2\u000fSGK\u007f\u007fR\u0005+%\u007fs\u0015\rKx8!V4";
      q[30] = "\u0000FBR\r\u0006_\u0006\u0014Kl\u0011\\@iF\u0017\u0001K]]W\r\rW<\u0019H\f\u0018Z\rLHQ\u00051V\u001cE\u001e\u0005Z\u0005YR\u0017j";
      q[31] = "`ld\u001e0\"e9h\u0005O 6{\u0000\u000b$,6{XY0,fl)\u0013!)j\u0007";
      q[32] = "!\fE)\u0016|?\u0007\t3&r,\u0010S?q'|A\u000bSLwp\u0004KnXv6\u001c";
      q[33] = "Fh!k=?\u0013h|vVj\u0013p=X0b\u0017{\u0006wV2\u0019k3rgg\u00196.\u0019o4Gqxy2s\u00152A";
      q[34] = "B\n\u001dwkn\u0017\n@j\u0000$\u0003\u0003\u0006yz>\u0018\u0006}<:b\u0004P\u001da}0GiD?=%G\t\u0019xof~U\u001eer4O\u0000\u001e8o_";
      q[35] = "$jJ;\u0004\u001e,!LGϘ',a\u0017=\\Gq&E~";
      q[36] = "!{X\u001c\u001b[gcQ@xΜ\u001d9\u0018B\u001a\u0011x{VM\u0018c";
      q[37] = "\\\\\f6.nR]\u0013!Rz\u000bY\u0012)\u0013d\u001e#U'2p\t\u0012\u0000'omb\u001aSy(;\u0002G\u0014+k\u0002";
      q[38] = "\u0005\u0016hg$,C\u0010nv^)FWom\u00105@Hgi\"3\\B\u000e)=2HF?|=oU-2v> Q\u001cgvc=:";
      q[39] = "\n\u000b(?\u007f8\u000e\u001aw1C8\fz\">2b\u0006G/~1m";
      q[40] = "JF\u001e':F\u0015\u0015\u001arUJ\u001dQ*2/D\u0016Bqr6E\u0002F@'6\u0018\u001f-";
      q[41] = "^'AC<eVlG?4\\_,OU 8\u0002(]X]lUxKB91QjF?";
      q[42] = "2\u0018 3^Jm\u001c&;`\u0018\u0002];<\u0012_3\b;a\u000f4>\u00028.\u000b\u0005k\u0002e3`";
      q[43] = "o\u0006VE!&e\u0003V\u001b[d^\u0003_\u001f)#oV_B4Hb\\\\\r0y7\\\u0001\u0010[";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            q[var4] = var5;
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = T(1602473396028145L, 0L);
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
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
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
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(1602473396028145L, 0L);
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
                     q[var4] = var19;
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
               var23 = T(1602473396028145L, 0L);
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
         if (var8 != 'r' && var8 != 230 && var8 != 238 && var8 != 204) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'J') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'r') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 238) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D96A1A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
