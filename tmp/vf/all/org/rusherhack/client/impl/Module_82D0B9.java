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
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_82D0B9 extends ToggleableModule {
   private float Ɉ;
   private float ʲ;
   private final EnumSetting<Enum_FDE626> Ɨ;
   private static final long a = C_D10D50.a(-1076216207844902293L, 1953015587434841727L, MethodHandles.lookup().lookupClass()).a(94330390928058L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[43];
   private static final String[] i = new String[43];

   public Module_82D0B9() {
      long var1 = a ^ 14229944947860L;
      short var10001 = 5590;
      long var10002 = 5338688773224601665L ^ var1;
      short var3 = 30562;
      long var10003 = 6777246584566708982L ^ var1;
      String var4 = C_1F2043.ӭ("Prevents the server from rotating you");
      var10003 = 675201605025736956L;
      super("NoForceRotate", var4, ModuleCategory.MISC);
      short var6 = 32344;
      long var10004 = 2243562723010606030L ^ var1;
      var10004 = 671829258376885778L;
      var10004 = 671068062724783136L;
      this.Ɨ = new EnumSetting<>("Mode", Enum_FDE626.NORMAL);
   }

   @Subscribe(
      stage = Stage.ALL
   )
   private void ĕ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_82D0B9.a J
      // 003: ldc2_w 49191223820163
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6752869898318260515
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w -6752944127110992020
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 020: dup
      // 021: astore 0
      // 022: iload 4
      // 024: ifne 04e
      // 027: instanceof net/minecraft/class_2708
      // 02a: ifeq 057
      // 02d: goto 03d
      // 030: ldc2_w -6752407772324543764
      // 033: lload 2
      // 034: pop2
      // 035: pop2
      // 036: checkcast net/minecraft/class_151
      // 039: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03c: athrow
      // 03d: aload 0
      // 03e: goto 04e
      // 041: ldc2_w -6752407772324543764
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast net/minecraft/class_151
      // 04a: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04d: athrow
      // 04e: checkcast net/minecraft/class_2708
      // 051: pop
      // 052: iload 4
      // 054: ifeq 065
      // 057: return
      // 058: ldc2_w -6752407772324543764
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast net/minecraft/class_151
      // 061: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 064: athrow
      // 065: ldc2_w -6753963320896960330
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 06e: ldc2_w -6752751418000999562
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 077: iload 4
      // 079: ifne 0b1
      // 07c: ifnull 0d9
      // 07f: goto 08f
      // 082: ldc2_w -6752407772324543764
      // 085: lload 2
      // 086: pop2
      // 087: pop2
      // 088: checkcast net/minecraft/class_151
      // 08b: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08e: athrow
      // 08f: ldc2_w -6753963320896960330
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 098: ldc2_w -6752751418000999562
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0a1: goto 0b1
      // 0a4: ldc2_w -6752407772324543764
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast net/minecraft/class_151
      // 0ad: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b0: athrow
      // 0b1: ldc2_w -6753670914456755306
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getfield net/minecraft/class_1297.field_6012 I
      // 0ba: iload 4
      // 0bc: ifne 104
      // 0bf: getstatic org/rusherhack/client/impl/Module_82D0B9.f J
      // 0c2: l2i
      // 0c3: bipush 1
      // 0c4: dup
      // 0c5: pop2
      // 0c6: if_icmpge 0e7
      // 0c9: goto 0d9
      // 0cc: ldc2_w -6752407772324543764
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: checkcast net/minecraft/class_151
      // 0d5: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d8: athrow
      // 0d9: return
      // 0da: ldc2_w -6752407772324543764
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: checkcast net/minecraft/class_151
      // 0e3: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e6: athrow
      // 0e7: ldc2_w -6753585291570019877
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: getstatic org/rusherhack/client/impl/C_D82B2B.Ѩ [I
      // 0f0: aload 1
      // 0f1: ldc2_w -6752319027113320672
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: invokevirtual org/rusherhack/core/event/type/Event.getStage ()Lorg/rusherhack/core/event/stage/Stage;
      // 0fa: ldc2_w -6753061838008296397
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: invokevirtual java/lang/Enum.ordinal ()I
      // 103: iaload
      // 104: lookupswitch 143 2 1 28 2 124
      // 120: aload 5
      // 122: bipush 0
      // 123: ifne 17d
      // 126: dup
      // 127: ldc2_w -6753963320896960330
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 130: ldc2_w -6752751418000999562
      // 133: lload 2
      // 134: pop2
      // 135: pop2
      // 136: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 139: ldc2_w -6753173093669022319
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 142: ldc2_w -6753875488940831179
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: putfield org/rusherhack/client/impl/Module_82D0B9.Ɉ F
      // 14b: ldc2_w -6753963320896960330
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 154: ldc2_w -6752751418000999562
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 15d: ldc2_w -6752694403947412243
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 166: ldc2_w -6753442970290035593
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: putfield org/rusherhack/client/impl/Module_82D0B9.ʲ F
      // 16f: return
      // 170: ldc2_w -6752407772324543764
      // 173: lload 2
      // 174: pop2
      // 175: pop2
      // 176: checkcast net/minecraft/class_151
      // 179: invokestatic org/rusherhack/client/impl/Module_82D0B9.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17c: athrow
      // 17d: goto 122
      // 180: aload 5
      // 182: invokedynamic run (Lorg/rusherhack/client/impl/Module_82D0B9;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_82D0B9.lambda$onPacketReceive$0 ()V, ()V ]
      // 187: ldc2_w -6753095050570681312
      // 18a: lload 2
      // 18b: pop2
      // 18c: pop2
      // 18d: checkcast java/lang/Runnable
      // 190: invokestatic org/rusherhack/client/api/RusherHackAPI.schedule (Ljava/lang/Runnable;)V
      // 193: return
   }

   static {
      b();
      long var5 = a ^ 81213459940679L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[3];
      int var12 = 0;
      String var11 = "\u0017îÒú¶Ñ!/\u001a\u009dÕ\u0000Ñ\u0006Ü¶ Çì\u001e®\u0095¦&iÇ\u001d\u0098¨Â×`\u007fWàÆäÒ¶\u000f»2qZÓÛ\u0019\u0019ú@\u0007\u0010v51ø\u001d\u0087gTý\u00970´\u0000?â>\u001aÑQÈPÎ\f-Ý0 !\u0017\u00019\u0013\u0094\n\u0090Ó\\Ñ\u00945GCc§ mó·\u0007}ÛÜÙ\u001eÙ;¶L\u007fÉG²";
      int var13 = "\u0017îÒú¶Ñ!/\u001a\u009dÕ\u0000Ñ\u0006Ü¶ Çì\u001e®\u0095¦&iÇ\u001d\u0098¨Â×`\u007fWàÆäÒ¶\u000f»2qZÓÛ\u0019\u0019ú@\u0007\u0010v51ø\u001d\u0087gTý\u00970´\u0000?â>\u001aÑQÈPÎ\f-Ý0 !\u0017\u00019\u0013\u0094\n\u0090Ó\\Ñ\u00945GCc§ mó·\u0007}ÛÜÙ\u001eÙ;¶L\u007fÉG²"
         .length();
      char var10 = 16;
      int var9 = -1;

      while (true) {
         byte[] var15 = var7.doFinal(var11.substring(++var9, var9 + var10).getBytes("ISO-8859-1"));
         String var20 = a(var15).intern();
         byte var10001 = -1;
         var14[var12++] = var20;
         if ((var9 += var10) >= var13) {
            b = var14;
            c = new String[3];
            Cipher var0;
            var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
            var10002 = SecretKeyFactory.getInstance("DES");
            var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

            for (int var1 = 1; var1 < 8; var1++) {
               var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
            }

            var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
            long var2 = 2424601884825736884L;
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
            long var23 = ((long)var4[0] & 255L) << 56
               | ((long)var4[1] & 255L) << 48
               | ((long)var4[2] & 255L) << 40
               | ((long)var4[3] & 255L) << 32
               | ((long)var4[4] & 255L) << 24
               | ((long)var4[5] & 255L) << 16
               | ((long)var4[6] & 255L) << 8
               | (long)var4[7] & 255L;
            var10001 = -1;
            f = var23;
            return;
         }

         var10 = var11.charAt(var9);
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1230;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_82D0B9", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_82D0B9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 20;
               case 1 -> 46;
               case 2 -> 59;
               case 3 -> 25;
               case 4 -> 22;
               case 5 -> 0;
               case 6 -> 48;
               case 7 -> 9;
               case 8 -> 1;
               case 9 -> 35;
               case 10 -> 49;
               case 11 -> 6;
               case 12 -> 17;
               case 13 -> 16;
               case 14 -> 36;
               case 15 -> 39;
               case 16 -> 45;
               case 17 -> 2;
               case 18 -> 41;
               case 19 -> 53;
               case 20 -> 44;
               case 21 -> 26;
               case 22 -> 11;
               case 23 -> 15;
               case 24 -> 55;
               case 25 -> 58;
               case 26 -> 61;
               case 27 -> 4;
               case 28 -> 10;
               case 29 -> 13;
               case 30 -> 24;
               case 31 -> 38;
               case 32 -> 54;
               case 33 -> 29;
               case 34 -> 3;
               case 35 -> 43;
               case 36 -> 23;
               case 37 -> 5;
               case 38 -> 14;
               case 39 -> 62;
               case 40 -> 63;
               case 41 -> 51;
               case 42 -> 21;
               case 43 -> 47;
               case 44 -> 33;
               case 45 -> 34;
               case 46 -> 50;
               case 47 -> 37;
               case 48 -> 30;
               case 49 -> 27;
               case 50 -> 12;
               case 51 -> 57;
               case 52 -> 42;
               case 53 -> 56;
               case 54 -> 31;
               case 55 -> 18;
               case 56 -> 28;
               case 57 -> 52;
               case 58 -> 8;
               case 59 -> 60;
               case 60 -> 19;
               case 61 -> 32;
               case 62 -> 7;
               default -> 40;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      g[0] = "tT]BJ{tTJ\u001eFtn\u001fJ\u0000Fain\u001a]\u0017";
      g[1] = "8Fjk2\u00008F}7>\u000f\"\r})>\u001a%|)qi";
      g[2] = float.class;
      i[2] = "java/lang/Float";
      g[3] = void.class;
      i[3] = "java/lang/Void";
      g[4] = "g[aW\u0014~{Ac\u000b\u000ejkB(\u001a\nbmGrW\u000ffxE(\u0381";
      g[5] = "\u0010\u0014Y\rT\r\f\u000e[QN\u0019\u001c\r\u0010@J\u0011\u001a\bJ\rG\b\u0016HyOI\u001a\u001e\nM";
      g[6] = "^\\'>\u0004kBF%b\u001e\u007fREns\u001awT@4>\u0017nX\u0000&u\u0017jD\\%>\u001bqU[,uXS^J5|\u0013]PZ%w\u0019lH";
      g[7] = "FDOWFaZ^M\u000b\\uJ]\u0006\u001aX}LX\\W]yYZ\u0006Ž";
      g[8] = "p.:7|\u0014l48kf\u0000|7szb\bz2)7o\u0011vr/|`\u0005z.s]|\u0000h\u00112}k";
      g[9] = "Y\u0005$:$CR\n5uY[A\r<<";
      g[10] = "-\u001c\u001b2V\r1\u0006\u0019nL\u0019!\u0005R\u007fK\n'@\u0019jA\u00166@\beT\u001dl+\nyJ\f";
      g[11] = "t{[}MohaY!W{xb\u00120Ph~'Y%Zto'O'^}~'o'^}~";
      g[12] = "-o\u0001FcD-o\u0016\u001aoK7$\u0016\u0004o^0UD]?";
      g[13] = int.class;
      i[13] = "java/lang/Integer";
      g[14] = "UULvsIION*i]YL\u0005;mU_I_v`LS\ty-rT_Uc9bW{wb";
      g[15] = "1\u0019L\u0001Q\u001f:\u0016]N-\u00065\u0016[\u0002\u0013\u0016";
      g[16] = "\u0010IGo[e\fSE3Aq\u001cP\u000e\"Ey\u001aUTo@}\u000fW\u000e̽";
      g[17] = "l0`\u0004kGp*bXqS`))Iu[f,s\u0004xBjlb\\|\\w1)D|Ft-uA7wu'i^IS`)b^";
      g[18] = "\u001c\u0007\u007f!\"\u0018\u001c\u0007h}.\u0017\u0006Lhc.\u0002\u0001=9:vG";
      g[19] = "\u001d\u000b\u0006X=q\u0001\u0011\u0004\u0004'e\u0011\u0012O\u0015#m\u0017\u0017\u0015X&i\u0002\u0015OҤ";
      g[20] = "x\u0005";
      g[21] = "G\u0019qk\u0017ML\u0016`$vCG\u001dd~";
      g[22] = "fR\u0013\u0007KZ&U\u001e[4V4\u0016u\u001a]V4j\u001e_X_`WV\u0014RHY";
      g[23] = "[v\u001aik\u0004\u0011l\u0016,\u0000\u000b`,In=]\u001f`\rmgbQ%Ik?\u001d\u001daJ1\u0000";
      g[24] = "b1~{1q}-\u0018imne0O>39=\\!nb>1\"ew}~";
      g[25] = "Q]\u0000\u0011b\u0005\u0015D\u001fQR\u0015\tY\n@\u0005EP\fR,hC\u0011K\u0016^c@XT";
      g[26] = "25\f\u000b5\u001d3;IZ\u0005#O\u0000<f9\bu6G\u001d8\u00060g";
      g[27] = "\u0016@\\q\u0002yRYC12bBUR+^P\u0014\u0017\u000eq\u000f\u0007\u0015\u0011K3Ju\u001e\u0012\u0002,2";
      g[28] = "DecbJN\f.ius\u0014\u000e0nb\u001a\u0017tmla\u000fM\f=\u007fv\u0016s";
      g[29] = "xnh~\u00056{/z:w1z2fi\n.|Rb{\u0013tv9{>\nu\u0011hf\u007fM{a)pyGJ";
      g[30] = "z\b3s(\nj\t/>Zƣ\u0010_2g&Mh\u000f!p?s";
      g[31] = "\u0005e^\u0003\u0018\r\u0005wTQj\f\u0002eaS\u0001\u0000\u0002e9Q\u0018\u0013\u0006`\u0000X\u0013\u0013\u0002\u0019";
      g[32] = "<\u000e-Q\u001c,x\u00172\u0011,7h\u001b#\u000b@\u0005>Y\u007fQ\u0013R?_:\u0013T 4\\s\f,hh\u001dy]\\)~\u001bsl";
      g[33] = "7febP4v7i{6\u0002M\u0004@JrD7febP4v7i{";
      g[34] = ";TXIj7\u007fMG\tZ,oAV\u00136\u001e9\u0003\nIfI8\u0005O\u000b\";3\u0006\u0006\u0014Z";
      g[35] = "oN\\x,\u0001+WC8\u001c\u001a;[R\"p(m\u0019\u000ex\"\u007fl\u001fK:d\rg\u001c\u0002%\u001cE;]\btl\u0004-[\u0002E";
      g[36] = "\u001dnr^Za\u0012fvO6ѣqi YN>Ng/X\r";
      g[37] = "$\u000bR9bF`\u0012MyRV|\u000fXh\u0005\u0006%[\u0006\u0004c[x\u001e\u0002|3Ho\u0007";
      g[38] = "!\b\u001fh-\u0014k\u0012\u0013-Fˈ\u001aYL.9\nhROg&";
      g[39] = "\u0015sEmg\u0018QjZ-W\bMwO<\u0000[\u001d*\u0011Pm^UeS\"f]\u001cz";
      g[40] = "}\u0011  I\"7\u000b,e\"ȄF@sf]<4Kp/B";
      g[41] = "X\u001d(\u001f#\u001cYDqA@\u0001\b{+C&\u0018^\t4_";
      g[42] = "e\u0018\"K-~>Os^H([\u001f|\u00138|gSrIv\u0004eB \\08)Lz\u0012H";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = D(1510593463215152L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1510593463215152L, 0L);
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
                     g[var4] = var19;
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
               var23 = D(1510593463215152L, 0L);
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
         if (var8 != 195 && var8 != 'D' && var8 != 'b' && var8 != 237) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 198) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 195) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'D') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_82D0B9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
