package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_151FDE {
   private final class_243 ƀ;
   private final class_2350 ϳ;
   private final class_243 ѥ;
   private final class_243 Ѷ;
   private final class_243 Ő;
   private static final DecimalFormat ӏ;
   private static final long a = C_D10D50.a(-382563817621288020L, 5770661505991682895L, MethodHandles.lookup().lookupClass()).a(119447977380802L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[29];
   private static final String[] f = new String[29];

   public class_243[] ȡ() {
      long var1 = a ^ 6528580123759L;
      int var10002 = 1;
      class_243[] var10000 = new class_243[4];
      var10002 = (boolean)1;
      var10002 = 3 >> 2;
      int var10004 = 1;
      long var6 = -8304651474933042670L;
      var10000[var10002] = this.ѥ;
      var10002 = 2 ^ 3;
      var10004 = 2 ^ 3;
      long var8 = -8305589815241758347L;
      var10000[var10002] = this.Ѷ;
      boolean var9 = true;
      long var10 = -8304826676098228705L;
      var10000[2] = this.ƀ;
      var9 = true;
      long var12 = -8304919400851485521L;
      var10000[3] = this.Ő;
      return var10000;
   }

   public class_243 U() {
      long var1 = a ^ 105149481399374L;
      long var10001 = -4279048277067308716L;
      return this.Ѷ;
   }

   private boolean ȱ(
      class_243 param1, class_243 param2, class_243 param3, class_243 param4, class_243 param5, class_243 param6, class_243 param7, class_243 param8
   ) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_151FDE.a J
      // 03: ldc2_w 23358142735999
      // 06: lxor
      // 07: lstore 9
      // 09: ldc2_w -7588662257691500691
      // 0c: lload 9
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/render/C_1DE792.ì ()[Ljava/lang/String;
      // 13: astore 11
      // 15: aload 0
      // 16: aload 8
      // 18: astore 0
      // 19: astore 8
      // 1b: aload 1
      // 1c: aload 2
      // 1d: ldc2_w -7588994298649718781
      // 20: lload 9
      // 22: pop2
      // 23: pop2
      // 24: invokevirtual net/minecraft/class_243.equals (Ljava/lang/Object;)Z
      // 27: aload 11
      // 29: ifnonnull ff
      // 2c: ifeq fb
      // 2f: goto 40
      // 32: ldc2_w -7589466995382042495
      // 35: lload 9
      // 37: pop2
      // 38: pop2
      // 39: checkcast net/minecraft/class_151
      // 3c: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3f: athrow
      // 40: aload 3
      // 41: aload 4
      // 43: ldc2_w -7588994298649718781
      // 46: lload 9
      // 48: pop2
      // 49: pop2
      // 4a: invokevirtual net/minecraft/class_243.equals (Ljava/lang/Object;)Z
      // 4d: aload 11
      // 4f: ifnonnull ff
      // 52: goto 63
      // 55: ldc2_w -7589466995382042495
      // 58: lload 9
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: ifeq fb
      // 66: goto 77
      // 69: ldc2_w -7589466995382042495
      // 6c: lload 9
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: aload 5
      // 79: aload 6
      // 7b: ldc2_w -7588994298649718781
      // 7e: lload 9
      // 80: pop2
      // 81: pop2
      // 82: invokevirtual net/minecraft/class_243.equals (Ljava/lang/Object;)Z
      // 85: aload 11
      // 87: ifnonnull ff
      // 8a: goto 9b
      // 8d: ldc2_w -7589466995382042495
      // 90: lload 9
      // 92: pop2
      // 93: pop2
      // 94: checkcast net/minecraft/class_151
      // 97: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9a: athrow
      // 9b: ifeq fb
      // 9e: goto af
      // a1: ldc2_w -7589466995382042495
      // a4: lload 9
      // a6: pop2
      // a7: pop2
      // a8: checkcast net/minecraft/class_151
      // ab: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ae: athrow
      // af: aload 7
      // b1: aload 0
      // b2: ldc2_w -7588994298649718781
      // b5: lload 9
      // b7: pop2
      // b8: pop2
      // b9: invokevirtual net/minecraft/class_243.equals (Ljava/lang/Object;)Z
      // bc: aload 11
      // be: ifnonnull ff
      // c1: goto d2
      // c4: ldc2_w -7589466995382042495
      // c7: lload 9
      // c9: pop2
      // ca: pop2
      // cb: checkcast net/minecraft/class_151
      // ce: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d1: athrow
      // d2: ifeq fb
      // d5: goto e6
      // d8: ldc2_w -7589466995382042495
      // db: lload 9
      // dd: pop2
      // de: pop2
      // df: checkcast net/minecraft/class_151
      // e2: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e5: athrow
      // e6: bipush 4
      // e7: bipush 5
      // e8: ixor
      // e9: dup
      // ea: dup
      // eb: pop2
      // ec: ireturn
      // ed: ldc2_w -7589466995382042495
      // f0: lload 9
      // f2: pop2
      // f3: pop2
      // f4: checkcast net/minecraft/class_151
      // f7: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // fa: athrow
      // fb: bipush 0
      // fc: bipush 1
      // fd: dup
      // fe: pop2
      // ff: ireturn
   }

   @Override
   public String toString() {
      long var1 = a ^ 122713737458100L;
      String var10000 = super.toString();
      long var10002 = -9122998649868435511L;
      var10002 = -9122550931036407926L;
      String var10001 = this.ѥ.toString();
      long var10003 = -9122053711409863506L;
      var10003 = -9122550931036407926L;
      String var9 = this.Ѷ.toString();
      long var10004 = -9122720930257747596L;
      var10004 = -9122550931036407926L;
      String var12 = this.Ő.toString();
      long var10005 = -9123098465768696892L;
      var10005 = -9122550931036407926L;
      String var3 = this.ƀ.toString();
      String var4 = var12;
      String var5 = var9;
      String var6 = var10001;
      short var7 = 25269;
      var10002 = 6263832081785726232L ^ var1;
      short var13 = 3742;
      var10004 = 3858277136727066928L ^ var1;
      short var17 = 20053;
      long var10006 = 1250740900099459578L ^ var1;
      short var10007 = 1387;
      long var10008 = 3078763994175718087L ^ var1;
      return var10000 + "{topLeft=" + var6 + ", topRight=" + var5 + ", bottomLeft=" + var4 + ", bottomRight=" + var3 + "}";
   }

   public class_243 Ȟ() {
      long var1 = a ^ 83213903625433L;
      long var10001 = 867253528012431017L;
      return this.ƀ;
   }

   public C_151FDE(class_243 var1, class_243 var2, class_243 var3, class_243 var4, class_2350 var5) {
      this.ѥ = var1;
      this.Ѷ = var2;
      this.Ő = var3;
      this.ƀ = var4;
      this.ϳ = var5;
   }

   public class_2350 ԛ() {
      long var1 = a ^ 102586823811872L;
      long var10001 = 6049213827321828993L;
      return this.ϳ;
   }

   static {
      a();
      long var0 = a ^ 129005904009404L;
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
      String var6 = "É'¿\u0015\u0097\u0097í{gé\u000b_\u00064)\u008düVøPÝøf\u0097\u009eX\u000eÂ\u009cðfë H\u00ad´:\u0095^ÝR\u008al\u0094Ðîå£å\u008eíôd\u000e áj=\u0001ÆTG\u0093\u0080\u0000";
      int var8 = "É'¿\u0015\u0097\u0097í{gé\u000b_\u00064)\u008düVøPÝøf\u0097\u009eX\u000eÂ\u009cðfë H\u00ad´:\u0095^ÝR\u008al\u0094Ðîå£å\u008eíôd\u000e áj=\u0001ÆTG\u0093\u0080\u0000"
         .length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[4];
                     ӏ = new DecimalFormat();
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

                  var6 = "\u0003ÎyyrW8\u0095¬G\u0004¹\u0091ãc¢Å\u009a£÷ÐF&[cí\fÕ)\r\u0097\u0011\u0018D9\u0018Ñ£ýËÊì\u0004º\u0092±Y \u0001C²\u0090²±g\u0090\u0098";
                  var8 = "\u0003ÎyyrW8\u0095¬G\u0004¹\u0091ãc¢Å\u009a£÷ÐF&[cí\fÕ)\r\u0097\u0011\u0018D9\u0018Ñ£ýËÊì\u0004º\u0092±Y \u0001C²\u0090²±g\u0090\u0098"
                     .length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 89139304989540L;
      long var10000 = 8337539284889418358L;
      String[] var3 = C_1DE792.ì();

      try {
         int var10002 = 1;
         Object[] var5 = new Object[4];
         var10002 = (boolean)1;
         var10002 = 2 & 5;
         int var10004 = 1;
         long var11 = 8337473088226577689L;
         var5[var10002] = this.ѥ;
         var10002 = 5 >> 2;
         var10004 = 5 >> 2;
         long var13 = 8338356381019494014L;
         var5[var10002] = this.Ѷ;
         boolean var14 = true;
         long var15 = 8337289642333495572L;
         var5[2] = this.ƀ;
         var14 = true;
         long var17 = 8337758491532964772L;
         var5[3] = this.Ő;
         int var6 = b<"d">(var5, 8338211708045002114L, var1);
         long var7 = 8336957798659085582L;
         if (Setting.ԉ()) {
            b<"d">(new String[2], 8337655682015486271L, var1);
         }

         return var6;
      } catch (class_151 var4) {
         long var10001 = 8338291385876817306L;
         throw a(var4);
      }
   }

   public class_243 ւ() {
      long var1 = a ^ 129860522768987L;
      long var10001 = 759573581601032859L;
      return this.Ő;
   }

   private boolean Ʉ(C_151FDE param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_151FDE.a J
      // 003: ldc2_w 134414213144740
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1185793482732853686
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/render/C_1DE792.ì ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 1185727308639416025
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/render/C_151FDE.ѥ Lnet/minecraft/class_243;
      // 021: aload 0
      // 022: ldc2_w 1185727308639416025
      // 025: lload 2
      // 026: pop2
      // 027: pop2
      // 028: getfield org/rusherhack/client/impl/render/C_151FDE.ѥ Lnet/minecraft/class_243;
      // 02b: aload 1
      // 02c: dup_x2
      // 02d: ldc2_w 1186665374036669886
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: getfield org/rusherhack/client/impl/render/C_151FDE.Ѷ Lnet/minecraft/class_243;
      // 036: aload 0
      // 037: ldc2_w 1186665374036669886
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: getfield org/rusherhack/client/impl/render/C_151FDE.Ѷ Lnet/minecraft/class_243;
      // 040: aload 1
      // 041: ldc2_w 1185994822241013860
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getfield org/rusherhack/client/impl/render/C_151FDE.Ő Lnet/minecraft/class_243;
      // 04a: aload 0
      // 04b: ldc2_w 1185994822241013860
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: getfield org/rusherhack/client/impl/render/C_151FDE.Ő Lnet/minecraft/class_243;
      // 054: aload 1
      // 055: ldc2_w 1185620895107220180
      // 058: lload 2
      // 059: pop2
      // 05a: pop2
      // 05b: getfield org/rusherhack/client/impl/render/C_151FDE.ƀ Lnet/minecraft/class_243;
      // 05e: aload 0
      // 05f: ldc2_w 1185620895107220180
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: getfield org/rusherhack/client/impl/render/C_151FDE.ƀ Lnet/minecraft/class_243;
      // 068: ldc2_w 1185711380954171740
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast net/minecraft/class_243
      // 071: checkcast net/minecraft/class_243
      // 074: checkcast net/minecraft/class_243
      // 077: checkcast net/minecraft/class_243
      // 07a: checkcast net/minecraft/class_243
      // 07d: checkcast net/minecraft/class_243
      // 080: checkcast net/minecraft/class_243
      // 083: checkcast net/minecraft/class_243
      // 086: invokevirtual org/rusherhack/client/impl/render/C_151FDE.ȱ (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Z
      // 089: aload 4
      // 08b: ifnonnull 283
      // 08e: ifne 26f
      // 091: goto 0a1
      // 094: ldc2_w 1186598427917698650
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: checkcast net/minecraft/class_151
      // 09d: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a0: athrow
      // 0a1: aload 1
      // 0a2: ldc2_w 1185727308639416025
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: getfield org/rusherhack/client/impl/render/C_151FDE.ѥ Lnet/minecraft/class_243;
      // 0ab: aload 0
      // 0ac: ldc2_w 1186665374036669886
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: getfield org/rusherhack/client/impl/render/C_151FDE.Ѷ Lnet/minecraft/class_243;
      // 0b5: aload 1
      // 0b6: dup_x2
      // 0b7: ldc2_w 1186665374036669886
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: getfield org/rusherhack/client/impl/render/C_151FDE.Ѷ Lnet/minecraft/class_243;
      // 0c0: aload 0
      // 0c1: ldc2_w 1185620895107220180
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: getfield org/rusherhack/client/impl/render/C_151FDE.ƀ Lnet/minecraft/class_243;
      // 0ca: aload 1
      // 0cb: ldc2_w 1185994822241013860
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: getfield org/rusherhack/client/impl/render/C_151FDE.Ő Lnet/minecraft/class_243;
      // 0d4: aload 0
      // 0d5: ldc2_w 1185994822241013860
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: getfield org/rusherhack/client/impl/render/C_151FDE.Ő Lnet/minecraft/class_243;
      // 0de: aload 1
      // 0df: ldc2_w 1185620895107220180
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: getfield org/rusherhack/client/impl/render/C_151FDE.ƀ Lnet/minecraft/class_243;
      // 0e8: aload 0
      // 0e9: ldc2_w 1185727308639416025
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: getfield org/rusherhack/client/impl/render/C_151FDE.ѥ Lnet/minecraft/class_243;
      // 0f2: ldc2_w 1185711380954171740
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast net/minecraft/class_243
      // 0fb: checkcast net/minecraft/class_243
      // 0fe: checkcast net/minecraft/class_243
      // 101: checkcast net/minecraft/class_243
      // 104: checkcast net/minecraft/class_243
      // 107: checkcast net/minecraft/class_243
      // 10a: checkcast net/minecraft/class_243
      // 10d: checkcast net/minecraft/class_243
      // 110: invokevirtual org/rusherhack/client/impl/render/C_151FDE.ȱ (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Z
      // 113: aload 4
      // 115: ifnonnull 283
      // 118: goto 128
      // 11b: ldc2_w 1186598427917698650
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: ifne 26f
      // 12b: goto 13b
      // 12e: ldc2_w 1186598427917698650
      // 131: lload 2
      // 132: pop2
      // 133: pop2
      // 134: checkcast net/minecraft/class_151
      // 137: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 13a: athrow
      // 13b: aload 1
      // 13c: ldc2_w 1185727308639416025
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: getfield org/rusherhack/client/impl/render/C_151FDE.ѥ Lnet/minecraft/class_243;
      // 145: aload 0
      // 146: ldc2_w 1185994822241013860
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: getfield org/rusherhack/client/impl/render/C_151FDE.Ő Lnet/minecraft/class_243;
      // 14f: aload 1
      // 150: dup_x2
      // 151: ldc2_w 1186665374036669886
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: getfield org/rusherhack/client/impl/render/C_151FDE.Ѷ Lnet/minecraft/class_243;
      // 15a: aload 0
      // 15b: ldc2_w 1185620895107220180
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: getfield org/rusherhack/client/impl/render/C_151FDE.ƀ Lnet/minecraft/class_243;
      // 164: aload 1
      // 165: ldc2_w 1185994822241013860
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: getfield org/rusherhack/client/impl/render/C_151FDE.Ő Lnet/minecraft/class_243;
      // 16e: aload 0
      // 16f: ldc2_w 1185727308639416025
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: getfield org/rusherhack/client/impl/render/C_151FDE.ѥ Lnet/minecraft/class_243;
      // 178: aload 1
      // 179: ldc2_w 1185620895107220180
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: getfield org/rusherhack/client/impl/render/C_151FDE.ƀ Lnet/minecraft/class_243;
      // 182: aload 0
      // 183: ldc2_w 1186665374036669886
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: getfield org/rusherhack/client/impl/render/C_151FDE.Ѷ Lnet/minecraft/class_243;
      // 18c: ldc2_w 1185711380954171740
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: checkcast net/minecraft/class_243
      // 195: checkcast net/minecraft/class_243
      // 198: checkcast net/minecraft/class_243
      // 19b: checkcast net/minecraft/class_243
      // 19e: checkcast net/minecraft/class_243
      // 1a1: checkcast net/minecraft/class_243
      // 1a4: checkcast net/minecraft/class_243
      // 1a7: checkcast net/minecraft/class_243
      // 1aa: invokevirtual org/rusherhack/client/impl/render/C_151FDE.ȱ (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Z
      // 1ad: aload 4
      // 1af: ifnonnull 283
      // 1b2: goto 1c2
      // 1b5: ldc2_w 1186598427917698650
      // 1b8: lload 2
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: checkcast net/minecraft/class_151
      // 1be: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c1: athrow
      // 1c2: ifne 26f
      // 1c5: goto 1d5
      // 1c8: ldc2_w 1186598427917698650
      // 1cb: lload 2
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast net/minecraft/class_151
      // 1d1: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d4: athrow
      // 1d5: aload 1
      // 1d6: ldc2_w 1185727308639416025
      // 1d9: lload 2
      // 1da: pop2
      // 1db: pop2
      // 1dc: getfield org/rusherhack/client/impl/render/C_151FDE.ѥ Lnet/minecraft/class_243;
      // 1df: aload 0
      // 1e0: ldc2_w 1185620895107220180
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: getfield org/rusherhack/client/impl/render/C_151FDE.ƀ Lnet/minecraft/class_243;
      // 1e9: aload 1
      // 1ea: dup_x2
      // 1eb: ldc2_w 1186665374036669886
      // 1ee: lload 2
      // 1ef: pop2
      // 1f0: pop2
      // 1f1: getfield org/rusherhack/client/impl/render/C_151FDE.Ѷ Lnet/minecraft/class_243;
      // 1f4: aload 0
      // 1f5: ldc2_w 1185727308639416025
      // 1f8: lload 2
      // 1f9: pop2
      // 1fa: pop2
      // 1fb: getfield org/rusherhack/client/impl/render/C_151FDE.ѥ Lnet/minecraft/class_243;
      // 1fe: aload 1
      // 1ff: ldc2_w 1185994822241013860
      // 202: lload 2
      // 203: pop2
      // 204: pop2
      // 205: getfield org/rusherhack/client/impl/render/C_151FDE.Ő Lnet/minecraft/class_243;
      // 208: aload 0
      // 209: ldc2_w 1186665374036669886
      // 20c: lload 2
      // 20d: pop2
      // 20e: pop2
      // 20f: getfield org/rusherhack/client/impl/render/C_151FDE.Ѷ Lnet/minecraft/class_243;
      // 212: aload 1
      // 213: ldc2_w 1185620895107220180
      // 216: lload 2
      // 217: pop2
      // 218: pop2
      // 219: getfield org/rusherhack/client/impl/render/C_151FDE.ƀ Lnet/minecraft/class_243;
      // 21c: aload 0
      // 21d: ldc2_w 1185994822241013860
      // 220: lload 2
      // 221: pop2
      // 222: pop2
      // 223: getfield org/rusherhack/client/impl/render/C_151FDE.Ő Lnet/minecraft/class_243;
      // 226: ldc2_w 1185711380954171740
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: checkcast net/minecraft/class_243
      // 22f: checkcast net/minecraft/class_243
      // 232: checkcast net/minecraft/class_243
      // 235: checkcast net/minecraft/class_243
      // 238: checkcast net/minecraft/class_243
      // 23b: checkcast net/minecraft/class_243
      // 23e: checkcast net/minecraft/class_243
      // 241: checkcast net/minecraft/class_243
      // 244: invokevirtual org/rusherhack/client/impl/render/C_151FDE.ȱ (Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;Lnet/minecraft/class_243;)Z
      // 247: aload 4
      // 249: ifnonnull 288
      // 24c: goto 25c
      // 24f: ldc2_w 1186598427917698650
      // 252: lload 2
      // 253: pop2
      // 254: pop2
      // 255: checkcast net/minecraft/class_151
      // 258: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 25b: athrow
      // 25c: ifeq 284
      // 25f: goto 26f
      // 262: ldc2_w 1186598427917698650
      // 265: lload 2
      // 266: pop2
      // 267: pop2
      // 268: checkcast net/minecraft/class_151
      // 26b: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26e: athrow
      // 26f: bipush 1
      // 270: dup
      // 271: dup
      // 272: pop2
      // 273: goto 283
      // 276: ldc2_w 1186598427917698650
      // 279: lload 2
      // 27a: pop2
      // 27b: pop2
      // 27c: checkcast net/minecraft/class_151
      // 27f: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 282: athrow
      // 283: ireturn
      // 284: bipush 0
      // 285: bipush 1
      // 286: dup
      // 287: pop2
      // 288: ireturn
   }

   public class_243 Ђ() {
      long var1 = a ^ 16103819920367L;
      long var10001 = 3692943099122978194L;
      return this.ѥ;
   }

   @Override
   public boolean equals(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_151FDE.a J
      // 03: ldc2_w 128168198335504
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7151498173851085566
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/render/C_1DE792.ì ()[Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull 46
      // 1d: aload 0
      // 1e: if_acmpne 45
      // 21: goto 31
      // 24: ldc2_w -7150684499145012498
      // 27: lload 2
      // 28: pop2
      // 29: pop2
      // 2a: checkcast net/minecraft/class_151
      // 2d: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30: athrow
      // 31: bipush 3
      // 32: bipush 1
      // 33: ishr
      // 34: dup
      // 35: dup
      // 36: pop2
      // 37: ireturn
      // 38: ldc2_w -7150684499145012498
      // 3b: lload 2
      // 3c: pop2
      // 3d: pop2
      // 3e: checkcast net/minecraft/class_151
      // 41: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44: athrow
      // 45: aload 0
      // 46: ifnull 79
      // 49: aload 1
      // 4a: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 4d: aload 4
      // 4f: ifnonnull 8c
      // 52: goto 62
      // 55: ldc2_w -7150684499145012498
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast net/minecraft/class_151
      // 5e: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 61: athrow
      // 62: aload 0
      // 63: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 66: if_acmpeq 8b
      // 69: goto 79
      // 6c: ldc2_w -7150684499145012498
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: bipush 0
      // 7a: bipush 1
      // 7b: dup
      // 7c: pop2
      // 7d: ireturn
      // 7e: ldc2_w -7150684499145012498
      // 81: lload 2
      // 82: pop2
      // 83: pop2
      // 84: checkcast net/minecraft/class_151
      // 87: invokestatic org/rusherhack/client/impl/render/C_151FDE.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8a: athrow
      // 8b: aload 0
      // 8c: checkcast org/rusherhack/client/impl/render/C_151FDE
      // 8f: astore 0
      // 90: aload 1
      // 91: aload 0
      // 92: ldc2_w -7151181076515694639
      // 95: lload 2
      // 96: pop2
      // 97: pop2
      // 98: checkcast org/rusherhack/client/impl/render/C_151FDE
      // 9b: invokevirtual org/rusherhack/client/impl/render/C_151FDE.Ʉ (Lorg/rusherhack/client/impl/render/C_151FDE;)Z
      // 9e: ireturn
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18126;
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
            throw new RuntimeException("org/rusherhack/client/impl/render/C_151FDE", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_151FDE" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 39;
               case 1 -> 8;
               case 2 -> 22;
               case 3 -> 41;
               case 4 -> 40;
               case 5 -> 51;
               case 6 -> 54;
               case 7 -> 33;
               case 8 -> 14;
               case 9 -> 52;
               case 10 -> 9;
               case 11 -> 49;
               case 12 -> 63;
               case 13 -> 53;
               case 14 -> 15;
               case 15 -> 6;
               case 16 -> 25;
               case 17 -> 61;
               case 18 -> 47;
               case 19 -> 16;
               case 20 -> 26;
               case 21 -> 0;
               case 22 -> 28;
               case 23 -> 31;
               case 24 -> 38;
               case 25 -> 11;
               case 26 -> 4;
               case 27 -> 32;
               case 28 -> 7;
               case 29 -> 45;
               case 30 -> 18;
               case 31 -> 1;
               case 32 -> 27;
               case 33 -> 24;
               case 34 -> 3;
               case 35 -> 55;
               case 36 -> 43;
               case 37 -> 37;
               case 38 -> 62;
               case 39 -> 42;
               case 40 -> 20;
               case 41 -> 23;
               case 42 -> 10;
               case 43 -> 5;
               case 44 -> 50;
               case 45 -> 2;
               case 46 -> 60;
               case 47 -> 17;
               case 48 -> 57;
               case 49 -> 35;
               case 50 -> 30;
               case 51 -> 59;
               case 52 -> 56;
               case 53 -> 44;
               case 54 -> 36;
               case 55 -> 46;
               case 56 -> 34;
               case 57 -> 19;
               case 58 -> 48;
               case 59 -> 58;
               case 60 -> 12;
               case 61 -> 13;
               case 62 -> 29;
               default -> 21;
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
      e[0] = "g3]\u0017I\u0014{)_KS\u0000k*\u0014ZW\bm/N\u0017R\fx-\u0014K^\u000fl$H\u0017ɇ";
      e[1] = "\u001f\u001c\u000f2{&\u001f\u001c\u0018nw)\u0005W\u0018pw<\u0002&I/#\u007f";
      e[2] = "\r\u000eCI\\\\\r\u000eT\u0015PS\u0017ET\u000bPF\u00104\u0005S\u0002";
      e[3] = "x|9nl\u0013ss(!\r\u001dxx,{";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "q\u0001)C.bm\u001b+\u001f4v}\u0018`\u000e0~{\u001d:C5zn\u001f`\u001f9yz\u0016<Cս";
      e[6] = "-\u0015IF~}X5BIo2%-QNf{M";
      e[7] = "\\\u000fc\u0013X8\\\u000ftOT7FDtQT\"A5&\b\u0004";
      e[8] = "\u000f\u0006I\u001d<:\u0013\u001cKA&.\u0003\u001f\u0000P!=\u0005Z]V:;\t\u001aI\u001d\u001d*\u0014\u0000G])";
      e[9] = "\u0011\u0003vKI\u0003d#}DXL\u0019;nCQ\u0005q";
      e[10] = void.class;
      f[10] = "java/lang/Void";
      e[11] = "o\f*-\\\u0004q\u00040b=\u0013o\b?8\u0001";
      e[12] = ".3fW\u0015b[\u0013mX\u0004-:\u001dfS\u0000wN";
      e[13] = int.class;
      f[13] = "java/lang/Integer";
      e[14] = " MI}C\f+BX2>\u00148EQ{";
      e[15] = "\ffV3ZHJ9K28ԫ1?\u000f>\u0000OV?\u000e%B*";
      e[16] = "O4w%8G\f? tR\u0013\u000f;s~)~Lwh'o\u001b\u001a8h`REJ;\"\u007f5EK `\u001a";
      e[17] = "\u0001X9~wp^X7u\u0012Ð:\u00027hkvAX.c|\u000b\u0005X1tsg\u0004E3t\u0012";
      e[18] = "<ZjZ\b\u001f#@$0ĵrcK7\u000f\u0007K @`^";
      e[19] = "P7\u0006)\u000b\u0001O-HCȢlP7\u0006)\u000b\u0001O-HCUPKlS$UQP.6";
      e[20] = "ial_qyv{\"5Ɯ\u00146p1\n~-u{f[";
      e[21] = "G;b\u0016\\IX!,|Ȁ$\u0018*?CS\u001d[!h\u00129\u001dS5m\u0016\u0000^Xb<|\u0000VLg8EC]\u001b6REKI\u001e2k\u0006@\u001eOXk\u000eT\u001bKa(\u0005\u0003J!a \u0011\u0006N\u0018\"+FW$\u0018*?CS\u001d[!h\u00129\u001dS5m\u0016\u0000^Xb<|\u0002\u0018\\`7\u001b\u0002\u0019G\"R";
      e[22] = "*4|Q+\u00145.2;Уyu%!\u0004$@6.vU";
      e[23] = "`\"9$\u0018Z?\"7/}Å[x72\u0004\\ \".9\u0013!";
      e[24] = "\u0001KRH\u0016\u0000\u001eQ\u001c\"Έm^\u0011\u001a\u001f\u0018T\\U\u0001\u001f";
      e[25] = "{s\u0016V|e,-\u0018\u0017D{\"2\u0013gtktw\u001d\u0001{v,(sV \"%w\u0001\u0000%bsI";
      e[26] = "58=`xq*\"s\nt\u001cn:s5x,(8=4\u001d!2%2o-g0k3\n";
      e[27] = "Zqw\u0004DHEk9nџ%\u0005`*QK\u001cFk}\u0000";
      e[28] = ",s\u0012D[\u0006oxE\u00151CrZ\u0003\u0001PYz\u0001\u0016\u0011\rU.{\u0019FNT\u0015";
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
               var12 = b(231263872089399L, 0L);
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
               var23 = b(231263872089399L, 0L);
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
               var23 = b(231263872089399L, 0L);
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
         if (var8 != 204 && var8 != 'I' && var8 != 162 && var8 != 'G') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 210) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'd') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'I') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 162) {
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_151FDE" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
