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
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_17E0DF extends TextHudElement {
   private final BooleanSetting ԅ;
   private static final long e = C_D10D50.a(7735672066618969810L, -2502751313303104558L, MethodHandles.lookup().lookupClass()).a(226080590403774L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[37];
   private static final String[] u = new String[37];

   @Override
   public String getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_17E0DF.e J
      // 003: ldc2_w 92040578533674
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -5296762527098147918
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_3677EA.Ϸ ()[Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 4
      // 015: ldc2_w -5296569733267688754
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: ldc2_w -5300606462353101471
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: invokevirtual net/minecraft/class_310.method_1558 ()Lnet/minecraft/class_642;
      // 027: aload 3
      // 028: ifnonnull 060
      // 02b: ifnull 06c
      // 02e: goto 03e
      // 031: ldc2_w -5296511649674950342
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/impl/C_17E0DF.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: ldc2_w -5296569733267688754
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 047: ldc2_w -5300606462353101471
      // 04a: lload 1
      // 04b: pop2
      // 04c: pop2
      // 04d: invokevirtual net/minecraft/class_310.method_1558 ()Lnet/minecraft/class_642;
      // 050: goto 060
      // 053: ldc2_w -5296511649674950342
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: checkcast net/minecraft/class_151
      // 05c: invokestatic org/rusherhack/client/impl/C_17E0DF.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05f: athrow
      // 060: ldc2_w -5299764397170322518
      // 063: lload 1
      // 064: pop2
      // 065: pop2
      // 066: getfield net/minecraft/class_642.field_3761 Ljava/lang/String;
      // 069: goto 081
      // 06c: sipush 19205
      // 06f: ldc2_w 2609127203068543966
      // 072: lload 1
      // 073: lxor
      // 074: pop2
      // 075: pop
      // 076: ldc "Singleplayer"
      // 078: ldc2_w -5296690392148538448
      // 07b: lload 1
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast java/lang/String
      // 081: astore 0
      // 082: aload 0
      // 083: aload 3
      // 084: ifnonnull 135
      // 087: ldc "L"
      // 089: ldc2_w -5300310680376436172
      // 08c: lload 1
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast java/lang/String
      // 092: ldc2_w -5300192953126129011
      // 095: lload 1
      // 096: pop2
      // 097: pop2
      // 098: checkcast java/lang/CharSequence
      // 09b: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 09e: ifeq 134
      // 0a1: goto 0b1
      // 0a4: ldc2_w -5296511649674950342
      // 0a7: lload 1
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast net/minecraft/class_151
      // 0ad: invokestatic org/rusherhack/client/impl/C_17E0DF.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b0: athrow
      // 0b1: aload 4
      // 0b3: ldc2_w -5300327876182184295
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getfield org/rusherhack/client/impl/C_17E0DF.ԅ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0bc: ldc2_w -5299685544097303469
      // 0bf: lload 1
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c5: checkcast java/lang/Boolean
      // 0c8: ldc2_w -5300421017153975615
      // 0cb: lload 1
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0d1: aload 3
      // 0d2: ifnonnull 10e
      // 0d5: goto 0e5
      // 0d8: ldc2_w -5296511649674950342
      // 0db: lload 1
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast net/minecraft/class_151
      // 0e1: invokestatic org/rusherhack/client/impl/C_17E0DF.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e4: athrow
      // 0e5: ifne 134
      // 0e8: goto 0f8
      // 0eb: ldc2_w -5296511649674950342
      // 0ee: lload 1
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast net/minecraft/class_151
      // 0f4: invokestatic org/rusherhack/client/impl/C_17E0DF.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f7: athrow
      // 0f8: bipush 3
      // 0f9: bipush 4
      // 0fa: iand
      // 0fb: bipush 1
      // 0fc: dup
      // 0fd: pop2
      // 0fe: goto 10e
      // 101: ldc2_w -5296511649674950342
      // 104: lload 1
      // 105: pop2
      // 106: pop2
      // 107: checkcast net/minecraft/class_151
      // 10a: invokestatic org/rusherhack/client/impl/C_17E0DF.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10d: athrow
      // 10e: aload 0
      // 10f: dup_x1
      // 110: ldc "\u0019"
      // 112: ldc2_w -5296690392148538448
      // 115: lload 1
      // 116: pop2
      // 117: pop2
      // 118: checkcast java/lang/String
      // 11b: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 11e: ldc2_w -5300557444834968116
      // 121: lload 1
      // 122: pop2
      // 123: pop2
      // 124: checkcast java/lang/String
      // 127: invokevirtual java/lang/String.lastIndexOf (Ljava/lang/String;)I
      // 12a: ldc2_w -5300490299444695918
      // 12d: lload 1
      // 12e: pop2
      // 12f: pop2
      // 130: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 133: astore 0
      // 134: aload 0
      // 135: areturn
   }

   public C_17E0DF() {
      long var1 = e ^ 138904588952593L;
      int var10001 = 3 & 5;
      short var10003 = 12006;
      long var10004 = 7734050993456794372L ^ var1;
      short var10005 = 7132;
      long var10006 = 8951393713006837311L ^ var1;
      super("IP");
      short var10007 = 2635;
      long var10008 = 3779908887806603178L ^ var1;
      var10008 = 1965062325779080843L;
      String var12 = Notification.$("Port");
      int var14 = 3 >> 1;
      int var10010 = 3 >> 1;
      long var10009 = 1966048939224166634L;
      this.ԅ = new BooleanSetting(var12, Boolean.valueOf((boolean)var14));
      var10004 = 1966575933358323471L;
      String var4 = ItemReference.$("The IP address of the server");
      var10004 = 1966734482672938563L;
      this.setDescription(var4);
      int var5 = 1;
      Setting[] var3 = new Setting[var10001];
      var5 = (boolean)1;
      var5 = 3 ^ 3;
      boolean var10 = true;
      long var11 = 1966487549452796834L;
      var3[var5] = this.ԅ;
      e<"ì">(this, var3, 1965121472893744191L, var1);
   }

   static {
      l();
      long var0 = e ^ 15170663258708L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = " ÀàM|ð\u0017\u009b}½5n#|l¡8\u0097\\ô?(Âï\u0095]÷\u00914¬êÞTãû@\u009d®£\u0002\u0096¸ÒðgYAËï&ë\u0011¾î·?\nÜÌÝ8m\u0011^¸\u009f¥¿¼ó)ý\u007f";
      int var8 = " ÀàM|ð\u0017\u009b}½5n#|l¡8\u0097\\ô?(Âï\u0095]÷\u00914¬êÞTãû@\u009d®£\u0002\u0096¸ÒðgYAËï&ë\u0011¾î·?\nÜÌÝ8m\u0011^¸\u009f¥¿¼ó)ý\u007f"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = e(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     o = new String[4];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "8/7o*\u001b¢\u0005\u0096ÔÆ\u0011f\u0018\u0092U\u0018È`#Ô8$ø\u008eÏXG\u0095-l5È\u0004Ø\u0015ê¶l\u001f·";
                  var8 = "8/7o*\u001b¢\u0005\u0096ÔÆ\u0011f\u0018\u0092U\u0018È`#Ô8$ø\u008eÏXG\u0095-l5È\u0004Ø\u0015ê¶l\u001f·".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 b(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 32430;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_17E0DF", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_17E0DF" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 37;
               case 1 -> 10;
               case 2 -> 40;
               case 3 -> 36;
               case 4 -> 49;
               case 5 -> 2;
               case 6 -> 57;
               case 7 -> 14;
               case 8 -> 7;
               case 9 -> 22;
               case 10 -> 32;
               case 11 -> 50;
               case 12 -> 44;
               case 13 -> 51;
               case 14 -> 60;
               case 15 -> 4;
               case 16 -> 46;
               case 17 -> 61;
               case 18 -> 52;
               case 19 -> 42;
               case 20 -> 31;
               case 21 -> 18;
               case 22 -> 8;
               case 23 -> 29;
               case 24 -> 41;
               case 25 -> 26;
               case 26 -> 20;
               case 27 -> 15;
               case 28 -> 9;
               case 29 -> 0;
               case 30 -> 1;
               case 31 -> 56;
               case 32 -> 3;
               case 33 -> 38;
               case 34 -> 47;
               case 35 -> 63;
               case 36 -> 59;
               case 37 -> 48;
               case 38 -> 12;
               case 39 -> 53;
               case 40 -> 43;
               case 41 -> 33;
               case 42 -> 25;
               case 43 -> 6;
               case 44 -> 39;
               case 45 -> 27;
               case 46 -> 13;
               case 47 -> 23;
               case 48 -> 24;
               case 49 -> 16;
               case 50 -> 17;
               case 51 -> 5;
               case 52 -> 35;
               case 53 -> 45;
               case 54 -> 55;
               case 55 -> 34;
               case 56 -> 54;
               case 57 -> 21;
               case 58 -> 19;
               case 59 -> 30;
               case 60 -> 62;
               case 61 -> 11;
               case 62 -> 28;
               default -> 58;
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
      q[0] = "(k\u000fObV#d\u001e\u0000\u000eU-f\u001cO\"";
      q[1] = boolean.class;
      u[1] = "java/lang/Boolean";
      q[2] = "KN\u0017\u0017\u0005rWT\u0015K\u001ffGW^Z\u001bnAR\u0004\u0017\u0016wM\u0012\u0016\\\u0016sQN\u0015\u0017\u001fr@\u00128L\u0013BHY\u001d\\\u0019s";
      q[3] = "HF\u001a3^hCI\u000b|#pPN\u00025";
      q[4] = void.class;
      u[4] = "java/lang/Void";
      q[5] = "bEw\u0000\u0015\u007f~_u\\\u000fkn\\>M\u000bchYd\u0000\u000eg}[>͜";
      q[6] = "\u0016}\u0001l\u0001o\ng\u00030\u001b{\u001adH!\u001ch\u001c!\u0015'\u0007n\u0010a\u0001l1u\u0016c\u0003#\u001dI\u001c{\u0012+\u001d}";
      q[7] = "xNO_\u001aMdTM\u0003\u0000YtW\u0006\u0012\u0004QrR\\_\tH~\u0012N\u0014\tLbNM_\u000bWzQI\u001f\f\u0016vNO_!LrQz\u0014\u000e]eYF\u0012\r";
      q[8] = "7XP\u0019\u0001W+BRE\u001bC;A\u0019T\u001cP=\u0004YX\u0007K>CTV\u0007K7D\u0019C\nR=\u0004yX\u0007K>CTV\u0007K7D";
      q[9] = "_\u00154\u0006'\rC\u000f6Z=\u0019S\f}K:\nUI5M4\fE\u00156\u0006\u001c>U\u0006']'\u001ds\b=N<\u001fE\u00152J9\u001d";
      q[10] = "BKx7v)krd-tuqft.?dvurkbbms~+v)Jbc1xi~<";
      q[11] = "%\u0005\f\"r<%\u0005\u001b~~3?N\u001b`~&8?N8-";
      q[12] = "F\u0011\u001030rZ\u000b\u0012o*fJ\bY~-uLM\u0004x6s@\r\u00103\u0011b]\u0017\u001es%";
      q[13] = "vv>\u00043+}y/KR%vr+\u0011";
      q[14] = "\\y\u0004O<a\\y\u0013\u00130nF2\u0013\r0{ACCPa";
      q[15] = int.class;
      u[15] = "java/lang/Integer";
      q[16] = "`XlE(vkW}\nErkKIAwooWyA";
      q[17] = "\"qR\\8;>kP\u0000\"/.h\u001b\u0011&'(mA\\##=o\u001bҬ";
      q[18] = "\u0015nDW\u007f6`NOXny\u001dV\\_g0u";
      q[19] = "\u0014(WEQ4\b2U\u0019K \u00181\u001e\bO(\u001e4DEB1\u0012tw\u0007L#\u001a6C";
      q[20] = "z\u0000JTUDz\u0000]\bYK`K]\u0016Y^g:\u000fO\t";
      q[21] = "|%rzz0v&juJ5-tjw\u001d`s'7\u001bp`.z3qte|b";
      q[22] = "\u000f< \u001e\u0004p^e=N\u007f\u007fR'\u0013N\u001bmR[|NE!\u0001a}A\u0010n?";
      q[23] = "e 3Ptkw#p 4sof%g$\u001a2$:\u001f%w6 s\u001bJt0`8\u001e;f3#H";
      q[24] = "\u0017s\u0015Q\u000boVwWE`\u007fCj!F\u001boTw\u0015W\u0001cH\u0016W\u0010\u0002g\u0013|S\u0015P\u007f.,\u0016\u0015\u001d=\u0016&QN^\u0004";
      q[25] = "4C\fJ@d5]\tM%chC\rHIQ<\u0002P\u001f%69C\f\u001fN<:[\u0003/";
      q[26] = "1-arC{5(3j~ubm\u007fP\u0018}ffD\u007f~+0t`,\u0014/5&x\u0011\u0017hk.znO dj\u0003";
      q[27] = "\u001f!JG\u0015-\u001b$\u0018_(<XpSXR&Cu(MQ'\u001dcW\u0015\u0019(Y\u001aA]H\u007f\\e\u0019\u0015G;% \u0013FKzO$\u0016\u0014SG";
      q[28] = "\f\u000e4 v\u0007\u001e\rwP\"\u0011\u0005Q\"9.(\u000bQ2=HO]Gp?%KY\u000etP";
      q[29] = "\t'tC^\u001d@0%\u000e9ժ2}sXI\u001aH/yAZ";
      q[30] = "%\u0005g[Wqw\u001auE:8\u0018^.ZY)rZ+\bA\u0014\"_w[\u0007~&Z%C:";
      q[31] = "3$\"\u0013C\n7!p\u000b~\u000bny<\u0019\u001f\u0006r\u001f*L\u0001\u0006q.*\f\u0006\u000f\t&\u007f\u0002A\u000fd\"{KE`";
      q[32] = "<Q>\u0013hxmA\u007fK\nϼVKdPty?QcQw\u0003";
      q[33] = "\u001db\u0000\u0012\u0015X],\u0001@i\b )K\u001a\n\u0019J-NH\u0012$\u001a(\u0012\u001bTN\u001e-@\u0003i";
      q[34] = "Y@\u0010\u001a.5\u001d\u001fD\u001bM+\nOJ\u00191<\u001d{F\u001e10\u0001OPbr8\u001eGNZ(0\r\u001e+X6o\u001a\u0019\u0013Rq4Y ";
      q[35] = "\rj\u0001\f\u0017I\u000e?L\u0003pJ\n[\u000f\u001a\u0011J\u00049\u000e\u0004\u0014M";
      q[36] = "5J5d\u001b0|]d)| \u000eAdz\u0010uh\u0016?,\u001eJc\u001d;xC,4Fmv|";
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
               var12 = T(942427395019471L, 0L);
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
               var23 = T(942427395019471L, 0L);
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
               var23 = T(942427395019471L, 0L);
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
         if (var8 != 251 && var8 != 244 && var8 != 254 && var8 != 207) {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 236) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'x') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 251) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 244) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_17E0DF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
