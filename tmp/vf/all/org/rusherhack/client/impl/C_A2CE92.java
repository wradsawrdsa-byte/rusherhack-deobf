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
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_A2CE92 extends Command {
   private static Setting[] я;
   private static final long b = C_D10D50.a(6858752675146705204L, -4585414983264935274L, MethodHandles.lookup().lookupClass()).a(248814297969097L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[34];
   private static final String[] i = new String[34];

   public C_A2CE92() {
      long var1 = b ^ 87454810563703L;
      long var10000 = 6468153618667237883L;
      ն();
      int var10002 = 2 ^ 3;
      short var10004 = 12420;
      long var10005 = 7009332619105558218L ^ var1;
      short var10 = 31455;
      long var10006 = 8540700197835150482L ^ var1;
      super("send", "Send a chat message to the server");
      int var7 = 1;
      String[] var6 = new String[var10002];
      var7 = (boolean)1;
      var7 = 2 & 5;
      boolean var12 = true;
      short var11 = 4764;
      var10006 = 5216532222775262416L ^ var1;
      var10006 = 6470657890952611192L;
      var6[var7] = EnchantReference.$("R*P6");
      b<"ç">(this, var6, 6467689152434369438L, var1);

      try {
         var10000 = 6467462749344683060L;
         if (!Setting.ϓ()) {
            b<"F">(new Setting[4], 6467560756810889563L, var1);
         }
      } catch (class_151 var4) {
         long var10001 = 6467785856217444869L;
         throw a(var4);
      }
   }

   @CommandExecutor
   @CommandExecutor$Argument({"string"})
   private void ĕ(StringCapture param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A2CE92.b J
      // 003: ldc2_w 27353319375031
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 4396401748300338491
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_A2CE92.ն ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 4396537653011392026
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: aload 4
      // 022: ifnull 05a
      // 025: ldc2_w 4396275253246157562
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02e: ifnull 066
      // 031: goto 041
      // 034: ldc2_w 4396190112206722757
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast net/minecraft/class_151
      // 03d: invokestatic org/rusherhack/client/impl/C_A2CE92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 040: athrow
      // 041: ldc2_w 4396537653011392026
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04a: goto 05a
      // 04d: ldc2_w 4396190112206722757
      // 050: lload 2
      // 051: pop2
      // 052: pop2
      // 053: checkcast net/minecraft/class_151
      // 056: invokestatic org/rusherhack/client/impl/C_A2CE92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 059: athrow
      // 05a: ldc2_w 4396050301427321462
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 063: ifnonnull 090
      // 066: new org/rusherhack/core/command/exceptions/ValidationException
      // 069: dup
      // 06a: sipush 24597
      // 06d: ldc2_w 479666208483404442
      // 070: lload 2
      // 071: lxor
      // 072: pop2
      // 073: pop
      // 074: ldc "You must be in-game to use this command."
      // 076: ldc2_w 4398946439985062328
      // 079: lload 2
      // 07a: pop2
      // 07b: pop2
      // 07c: checkcast java/lang/String
      // 07f: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 082: athrow
      // 083: ldc2_w 4396190112206722757
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: checkcast net/minecraft/class_151
      // 08c: invokestatic org/rusherhack/client/impl/C_A2CE92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08f: athrow
      // 090: aload 0
      // 091: ldc2_w 4395717162676453757
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: invokevirtual org/rusherhack/core/command/argument/StringCapture.string ()Ljava/lang/String;
      // 09a: dup
      // 09b: astore 0
      // 09c: ldc "m"
      // 09e: ldc2_w 4398946439985062328
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast java/lang/String
      // 0a7: ldc2_w 4396630725411840857
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast java/lang/String
      // 0b0: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0b3: ifeq 0fb
      // 0b6: ldc2_w 4396537653011392026
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0bf: ldc2_w 4396050301427321462
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c8: ldc2_w 4396349252688083884
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 0d1: aload 0
      // 0d2: bipush 2
      // 0d3: bipush 3
      // 0d4: ixor
      // 0d5: dup
      // 0d6: dup
      // 0d7: pop2
      // 0d8: ldc2_w 4398962646348235117
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 0e1: ldc2_w 4396495594485438438
      // 0e4: lload 2
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast java/lang/String
      // 0ea: invokevirtual net/minecraft/class_634.method_45730 (Ljava/lang/String;)V
      // 0ed: return
      // 0ee: ldc2_w 4396190112206722757
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/impl/C_A2CE92.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: ldc2_w 4396537653011392026
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 104: ldc2_w 4396050301427321462
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 10d: ldc2_w 4396349252688083884
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 116: aload 0
      // 117: ldc2_w 4396108445710189313
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast java/lang/String
      // 120: invokevirtual net/minecraft/class_634.method_45729 (Ljava/lang/String;)V
      // 123: return
   }

   public static void Ф(Setting[] var0) {
      я = var0;
   }

   public static Setting[] ն() {
      return я;
   }

   static {
      long var9 = b ^ 79162468641673L;
      d();
      Setting[] var10000 = new Setting[1];
      b<"F">(var10000, 1603119051993806501L, var9);
      Cipher var0;
      Cipher var13 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "KÄJS\u0084¶cZá\u001c®v\u008fi¤úÓÏ\u0016]jüä\"\u0089¥U¾\"\u0097?íã\u0086\u008cÚ\u0003XQø\u0004æyÓ©¿£úP\u0000\f¿S2\u0017t´\u00074ócÌ\u0097W\u009ars\u008auÖ·\u009c¨ç!Ð0{&o\u0010ë\u001f£æÍÎ\u0001P\u0090\u008dú\u0010\u009eAYû";
      int var6 = "KÄJS\u0084¶cZá\u001c®v\u008fi¤úÓÏ\u0016]jüä\"\u0089¥U¾\"\u0097?íã\u0086\u008cÚ\u0003XQø\u0004æyÓ©¿£úP\u0000\f¿S2\u0017t´\u00074ócÌ\u0097W\u009ars\u008auÖ·\u009c¨ç!Ð0{&o\u0010ë\u001f£æÍÎ\u0001P\u0090\u008dú\u0010\u009eAYû"
         .length();
      char var3 = 'P';
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = b(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     c = var7;
                     d = new String[4];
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

                  var4 = "øøÃ\u0016zÓ\u0080 fÏM\u001ca\u0011õ:+úù´}\u0091Å\u001d×eâü¤\u0080\u008cwâ\u0011[#¬¿QÊ·!Ì\u001c\bð\u008a\u0012\u0097Ù%Þ\u009d2Ü\u0003b\u0001\b,ZÇ\\\u0080\u0010lÉ\u009aKkNpRã\u000bÉ.+c4R";
                  var6 = "øøÃ\u0016zÓ\u0080 fÏM\u001ca\u0011õ:+úù´}\u0091Å\u001d×eâü¤\u0080\u008cwâ\u0011[#¬¿QÊ·!Ì\u001c\bð\u008a\u0012\u0097Ù%Þ\u009d2Ü\u0003b\u0001\b,ZÇ\\\u0080\u0010lÉ\u009aKkNpRã\u000bÉ.+c4R"
                     .length();
                  var3 = '@';
                  var12 = -1;
            }

            var14 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14219;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_A2CE92", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_A2CE92" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 13;
               case 1 -> 2;
               case 2 -> 58;
               case 3 -> 33;
               case 4 -> 1;
               case 5 -> 22;
               case 6 -> 18;
               case 7 -> 56;
               case 8 -> 47;
               case 9 -> 8;
               case 10 -> 60;
               case 11 -> 20;
               case 12 -> 34;
               case 13 -> 50;
               case 14 -> 61;
               case 15 -> 7;
               case 16 -> 31;
               case 17 -> 52;
               case 18 -> 12;
               case 19 -> 38;
               case 20 -> 23;
               case 21 -> 45;
               case 22 -> 37;
               case 23 -> 14;
               case 24 -> 62;
               case 25 -> 32;
               case 26 -> 53;
               case 27 -> 51;
               case 28 -> 40;
               case 29 -> 35;
               case 30 -> 21;
               case 31 -> 5;
               case 32 -> 15;
               case 33 -> 43;
               case 34 -> 29;
               case 35 -> 55;
               case 36 -> 10;
               case 37 -> 9;
               case 38 -> 28;
               case 39 -> 44;
               case 40 -> 54;
               case 41 -> 42;
               case 42 -> 4;
               case 43 -> 17;
               case 44 -> 24;
               case 45 -> 63;
               case 46 -> 16;
               case 47 -> 3;
               case 48 -> 49;
               case 49 -> 57;
               case 50 -> 46;
               case 51 -> 36;
               case 52 -> 11;
               case 53 -> 59;
               case 54 -> 30;
               case 55 -> 19;
               case 56 -> 27;
               case 57 -> 25;
               case 58 -> 39;
               case 59 -> 6;
               case 60 -> 26;
               case 61 -> 0;
               case 62 -> 41;
               default -> 48;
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

   private static void d() {
      h[0] = "js\tQ-0vi\u000b\r7$fj@\u001c07`/\u001d\u001a+1lo\tQ\f qu\u0007\u00118";
      h[1] = boolean.class;
      i[1] = "java/lang/Boolean";
      h[2] = "[%L\u0003K8G?N_Q,W<\u0005NU$Q9_\u0003P D;\u0005ȥ";
      h[3] = "CD\u0004\b\u0016`j}\u0018\u0012\u0014<pi\b\u0011_-wz\u000eT\u0002+l|\u0002\u0014\u0016`Km\u001f\u000e\u0018 \u007f3";
      h[4] = void.class;
      i[4] = "java/lang/Void";
      h[5] = "xS\u0011\u0011'\u001ddI\u0013M=\ttJX\\:\u001ar\u000f\u0015P8\u0005vO\u0012\u0011\u0014\ndU\u0004^6\u001cTN\u001bR4\u0006s";
      h[6] = ")\u000eF7Qi\\.M8@&!6^?IoI";
      h[7] = "\u0018\rp,\u0016\u001e\u0018\rgp\u001a\u0011\u0002Fgn\u001a\u0004\u0005757J";
      h[8] = "Q5\u001c,)rx\f\u00006+.b\u0018\u00105`?e\u000b\u0016p=9~\r\u001a0)rY\u001c\u0007*'2mB";
      h[9] = "\u0013P\u007f\bQx\u000fJ}TKl\u001fI6EOd\u0019Ll\bB}\u0015\f~CBy\tP}\b@b\u0011OyHG#\u001dP\u007f\bfc\u001fJyHW_\u0019D}TFc\u001fG";
      h[10] = "\\\u000eI`\u001f=W\u0001X/b%D\u0006Qf";
      h[11] = "1&Ps}o-<R/g{=?\u0019>`h;zT2bw?:Ssnh9!Z8anp\u0007C/ft9\u0017V-{o,1";
      h[12] = "0sl\u007f\u001e_0s{#\u0012P*8{=\u0012E-I+`C";
      h[13] = "[\u0018wQr%[\u0018`\r~*AS`\u0013~?F\"4K)";
      h[14] = ">Np\u0002Xo>Ng^T`$\u0005g@Tu#t2\u001f\u0001";
      h[15] = "pXQ\u001e5MpXFB9Bj\u0013F\\9Wmb\u0013\u0003`";
      h[16] = "\u00179j\u0011\u0018/\u000b#hM\u0002;\u001b #\\\u00063\u001d%y\u0011\u000b*\u0011eJS\u00058\u0019'~";
      h[17] = int.class;
      i[17] = "java/lang/Integer";
      h[18] = "iT\u0011\n;Ib[\u0000EZGiP\u0004\u001f";
      h[19] = "e\u0019_z?'<YJ+@:)_D\"/AjN@611,\u0014T6@";
      h[20] = "/|C\n}kox\u000f`ϚVh'\u0002\u0002zkh#\u001c`";
      h[21] = "\u0014f \u0003kNHb,\u000f\u0016ј->6\u0016wI\\h-\fvt\u00169q\u0007tLB{~\u0005\u0016";
      h[22] = "#\ru?*\u0012h\u001b4~U\u0007r\u001coo\u0002P,K7\u0003dX\"\u001asljUs\u0015";
      h[23] = "rr\u00078VB%q\f?.M%c~2OM2bLV\u0012E,uW9\u0014Zxf7m\u0014\u001b(m\u000f9V\u0014*\u000f";
      h[24] = "\u00132n&] O6b* s*jo)@`\u0013(jr\u001b\u001a\u00178j#Z#U=1x ";
      h[25] = "\u0002&LJ8\u0006\u001a'\u001eK_\r\u0006eNJ3?W$\u0011\u0017nhTrK_.\u0018\u0012(___SQ&OOg\u0007\u0013)M-";
      h[26] = "\u001fNJ+zB\u0011C\u001b$\u0002CO\u0012\u001f,U\u0016\u001fCG@k\u0012L\u0018\u001c.s\u0013\u001e\u0019";
      h[27] = "Q\t\u00061R\u0017\u001a\u001fGp-\u0002\u0000\u0018\u001cazU_EG\rGT\u001c\u000f\u0002wQS^\u0005";
      h[28] = ".\u001c)\u001dwC6\u001d{\u001c\u0010H*_+\u001d|z{\u001etA(-xH.\ba]>\u0012:\b\u0010\u0016}\u001c*\u0018(B?\u0013(z";
      h[29] = "_L\u0017lh>\u0003H\u001b`\u0015պf\u0014\u0001yt9\u0017B\u001acu\u0004";
      h[30] = "\u0011\\eY@\"W\u0006qY1)R^zWJ\rOK`+\u000e9KEq[Hc_E\u0000QW.LL=QS0.";
      h[31] = "Y\u007fx-v3\bu&&\u0015hXOsak1L48w*p";
      h[32] = "49\u0003\u001a\u000f\u001frc\u0017\u001a~\u0014v8\u001d\u0014\u0004\u000em=f\u0003@\u00053lW\u0005\u001b\u000fkRY\u0003\u001b\u001dz\"\u001fY\u000f\u001d\u000b";
      h[33] = "|*\u000eB\u007f+8s\u0019D\u001e=Bq\u0002Gl`27XSl\u0011}%\fPoa;\u007f\u0018P\u001e";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = n(1272641797595216L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1272641797595216L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     h[var4] = var19;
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
               var23 = n(1272641797595216L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 217 && var8 != 't' && var8 != 'l' && var8 != 'Y') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 231) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'F') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 217) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 't') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A2CE92" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
