package org.rusherhack.client.api.ui.theme;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ThemeBase implements ITheme {
   private final ColorSetting ò;
   private final List<Setting<?>> Ք;
   private final String ʕ;
   private final String Ė;
   private static Setting[] ʯ;
   private static final long b = C_D10D50.a(5704882268439284866L, -3659789374174436925L, MethodHandles.lookup().lookupClass()).a(59012742390741L);
   private static final String g;
   private static final long[] k;
   private static final Integer[] l;
   private static final Map m;
   private static final Object[] s = new Object[30];
   private static final String[] t = new String[30];

   public ThemeBase(String param1, String param2, Color param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/theme/ThemeBase.b J
      // 003: ldc2_w 56771476067365
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: aload 3
      // 00b: astore 0
      // 00c: astore 3
      // 00d: ldc2_w 7194829166985749104
      // 010: lload 4
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/api/ui/theme/ThemeBase.ϝ ()[Lorg/rusherhack/core/setting/Setting;
      // 017: bipush 3
      // 018: bipush 5
      // 019: iand
      // 01a: aload 3
      // 01b: dup
      // 01c: dup_x2
      // 01d: aload 2
      // 01e: aload 1
      // 01f: aload 3
      // 020: dup
      // 021: dup_x2
      // 022: aload 3
      // 023: invokespecial java/lang/Object.<init> ()V
      // 026: new java/util/ArrayList
      // 029: aload 3
      // 02a: dup
      // 02b: pop2
      // 02c: dup
      // 02d: invokespecial java/util/ArrayList.<init> ()V
      // 030: putfield org/rusherhack/client/api/ui/theme/ThemeBase.Ք Ljava/util/List;
      // 033: new org/rusherhack/client/api/setting/ColorSetting
      // 036: aload 3
      // 037: dup
      // 038: pop2
      // 039: dup
      // 03a: getstatic org/rusherhack/client/api/ui/theme/ThemeBase.g Ljava/lang/String;
      // 03d: ldc2_w 7195351579378958347
      // 040: lload 4
      // 042: pop2
      // 043: pop2
      // 044: checkcast java/lang/String
      // 047: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 04a: new java/awt/Color
      // 04d: dup
      // 04e: bipush 5
      // 04f: bipush 3
      // 050: ishr
      // 051: bipush 1
      // 052: dup
      // 053: pop2
      // 054: sipush 9367
      // 057: ldc2_w 753716408110393266
      // 05a: lload 4
      // 05c: lxor
      // 05d: invokedynamic z (IJ)I bsm=org/rusherhack/client/api/ui/theme/ThemeBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: bipush 1
      // 063: dup
      // 064: pop2
      // 065: sipush 9895
      // 068: ldc2_w 2025586452998530432
      // 06b: lload 4
      // 06d: lxor
      // 06e: invokedynamic z (IJ)I bsm=org/rusherhack/client/api/ui/theme/ThemeBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 073: bipush 1
      // 074: dup
      // 075: pop2
      // 076: sipush 25762
      // 079: ldc2_w 2977655490202167174
      // 07c: lload 4
      // 07e: lxor
      // 07f: invokedynamic z (IJ)I bsm=org/rusherhack/client/api/ui/theme/ThemeBase.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: bipush 1
      // 085: dup
      // 086: pop2
      // 087: invokespecial java/awt/Color.<init> (IIII)V
      // 08a: invokespecial org/rusherhack/client/api/setting/ColorSetting.<init> (Ljava/lang/String;Ljava/awt/Color;)V
      // 08d: bipush 5
      // 08e: bipush 3
      // 08f: ishr
      // 090: bipush 1
      // 091: dup
      // 092: pop2
      // 093: ldc2_w 7194769374833540761
      // 096: lload 4
      // 098: pop2
      // 099: pop2
      // 09a: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setThemeSync (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 09d: bipush 3
      // 09e: bipush 4
      // 09f: iand
      // 0a0: bipush 1
      // 0a1: dup
      // 0a2: pop2
      // 0a3: ldc2_w 7194863384613581359
      // 0a6: lload 4
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual org/rusherhack/client/api/setting/ColorSetting.setThemeSyncAllowed (Z)Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0ad: putfield org/rusherhack/client/api/ui/theme/ThemeBase.ò Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0b0: putfield org/rusherhack/client/api/ui/theme/ThemeBase.Ė Ljava/lang/String;
      // 0b3: putfield org/rusherhack/client/api/ui/theme/ThemeBase.ʕ Ljava/lang/String;
      // 0b6: ldc2_w 7195159852388960012
      // 0b9: lload 4
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: getfield org/rusherhack/client/api/ui/theme/ThemeBase.ò Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0c0: aload 0
      // 0c1: ldc2_w 7194955919251217435
      // 0c4: lload 4
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 0cb: bipush 1
      // 0cc: dup
      // 0cd: pop2
      // 0ce: anewarray 112
      // 0d1: bipush 1
      // 0d2: dup
      // 0d3: pop2
      // 0d4: dup
      // 0d5: bipush 3
      // 0d6: bipush 4
      // 0d7: iand
      // 0d8: bipush 1
      // 0d9: dup
      // 0da: pop2
      // 0db: aload 3
      // 0dc: ldc2_w 7195159852388960012
      // 0df: lload 4
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getfield org/rusherhack/client/api/ui/theme/ThemeBase.ò Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0e6: aastore
      // 0e7: ldc2_w 7195578295490088131
      // 0ea: lload 4
      // 0ec: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/theme/ThemeBase.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: astore 6
      // 0f3: aload 6
      // 0f5: ifnonnull 133
      // 0f8: ldc2_w 7194570246289509856
      // 0fb: lload 4
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 102: ifeq 128
      // 105: goto 116
      // 108: ldc2_w 7194629273174455566
      // 10b: lload 4
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/client/api/ui/theme/ThemeBase.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: bipush 0
      // 117: goto 129
      // 11a: ldc2_w 7194629273174455566
      // 11d: lload 4
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/api/ui/theme/ThemeBase.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: bipush 1
      // 129: ldc2_w 7195422486347242051
      // 12c: lload 4
      // 12e: pop2
      // 12f: pop2
      // 130: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 133: return
   }

   @Override
   public Color getPrimaryColor() {
      long var1 = b ^ 132185433309066L;
      long var10001 = -8613947541858669405L;
      var10001 = -8614835105546124720L;
      return this.ò.getValue();
   }

   @Override
   public List<Setting<?>> getSettings() {
      long var1 = b ^ 24275994237043L;
      long var10001 = 3426599519024918497L;
      return this.Ք;
   }

   @Override
   public String getDescription() {
      long var1 = b ^ 99075199902191L;
      long var10001 = -3021831884822600492L;
      return this.ʕ;
   }

   @Override
   public String getName() {
      long var1 = b ^ 133901473147601L;
      long var10001 = -7120876468231482227L;
      return this.Ė;
   }

   @Override
   public ColorSetting getColorSetting() {
      long var1 = b ^ 21425843594905L;
      long var10001 = -7969551523415181904L;
      return this.ò;
   }

   public static void ҵ(Setting[] var0) {
      ʯ = var0;
   }

   public static Setting[] ϝ() {
      return ʯ;
   }

   static {
      long var14 = b ^ 9273527173385L;
      b();
      long var10000 = 8571775938007611228L;
      if (ϝ() == null) {
         f<"L">(new Setting[2], 8571619916857599357L, var14);
      }

      Cipher var11;
      Cipher var16 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var14 << var12 * 8 >>> 56));
      }

      var16.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var13 = var11.doFinal("\u000eMÖg\f\u00adb*".getBytes("ISO-8859-1"));
      String var20 = b(var13).intern();
      int var10001 = -1;
      g = var20;
      m = new HashMap(13);
      Cipher var0;
      Cipher var17 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
      }

      var17.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var6 = new long[3];
      int var3 = 0;
      String var4 = "{\u0014§x>3\u0082á\u009b3Í\u0087þ\u001e0ÓÃ\u0083\u009aÇÛ*hú";
      int var5 = "{\u0014§x>3\u0082á\u009b3Í\u0087þ\u001e0ÓÃ\u0083\u009aÇÛ*hú".length();
      byte var2 = 0;

      do {
         var10001 = var2;
         var2 += 8;
         byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
         var10001 = var3++;
         long var8 = ((long)var7[0] & 255L) << 56
            | ((long)var7[1] & 255L) << 48
            | ((long)var7[2] & 255L) << 40
            | ((long)var7[3] & 255L) << 32
            | ((long)var7[4] & 255L) << 24
            | ((long)var7[5] & 255L) << 16
            | ((long)var7[6] & 255L) << 8
            | (long)var7[7] & 255L;
         byte[] var10 = var0.doFinal(
            new byte[]{
               (byte)((int)(var8 >>> 56)),
               (byte)((int)(var8 >>> 48)),
               (byte)((int)(var8 >>> 40)),
               (byte)((int)(var8 >>> 32)),
               (byte)((int)(var8 >>> 24)),
               (byte)((int)(var8 >>> 16)),
               (byte)((int)(var8 >>> 8)),
               (byte)((int)var8)
            }
         );
         long var10004 = ((long)var10[0] & 255L) << 56
            | ((long)var10[1] & 255L) << 48
            | ((long)var10[2] & 255L) << 40
            | ((long)var10[3] & 255L) << 32
            | ((long)var10[4] & 255L) << 24
            | ((long)var10[5] & 255L) << 16
            | ((long)var10[6] & 255L) << 8
            | (long)var10[7] & 255L;
         byte var23 = -1;
         var6[var10001] = var10004;
      } while (var2 < var5);

      k = var6;
      l = new Integer[3];
   }

   private static class_151 c(class_151 var0) {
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

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 24824;
      if (l[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = k[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])m.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/api/ui/theme/ThemeBase", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         l[var3] = var15;
      }

      return l[var3];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/api/ui/theme/ThemeBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      } else {
         Object var5 = s[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 18;
               case 1 -> 39;
               case 2 -> 58;
               case 3 -> 37;
               case 4 -> 60;
               case 5 -> 7;
               case 6 -> 28;
               case 7 -> 49;
               case 8 -> 27;
               case 9 -> 26;
               case 10 -> 25;
               case 11 -> 21;
               case 12 -> 30;
               case 13 -> 63;
               case 14 -> 23;
               case 15 -> 24;
               case 16 -> 6;
               case 17 -> 45;
               case 18 -> 32;
               case 19 -> 51;
               case 20 -> 22;
               case 21 -> 8;
               case 22 -> 14;
               case 23 -> 31;
               case 24 -> 5;
               case 25 -> 54;
               case 26 -> 41;
               case 27 -> 9;
               case 28 -> 50;
               case 29 -> 47;
               case 30 -> 13;
               case 31 -> 16;
               case 32 -> 11;
               case 33 -> 20;
               case 34 -> 15;
               case 35 -> 42;
               case 36 -> 52;
               case 37 -> 34;
               case 38 -> 48;
               case 39 -> 43;
               case 40 -> 1;
               case 41 -> 35;
               case 42 -> 12;
               case 43 -> 59;
               case 44 -> 38;
               case 45 -> 19;
               case 46 -> 10;
               case 47 -> 55;
               case 48 -> 40;
               case 49 -> 46;
               case 50 -> 4;
               case 51 -> 62;
               case 52 -> 3;
               case 53 -> 17;
               case 54 -> 56;
               case 55 -> 0;
               case 56 -> 61;
               case 57 -> 36;
               case 58 -> 57;
               case 59 -> 44;
               case 60 -> 53;
               case 61 -> 33;
               case 62 -> 2;
               default -> 29;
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

            t[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      s[0] = "'(CW\u0017t;2A\u000b\r`+1\n\u001a\th-4PW\u0004q!tQ\u0010Ku ?I\u001cKU ?I\u001c'`;?";
      s[1] = "\u0010El?\u001dY\u001bJ}p`A\bMt9";
      s[2] = "R2\u000b*-rN(\tv7f^+Bg3nX.\u0018*>wTn\u001fa+sT.\u000b*\u001chQ/\u001eW:sI)\u0002c";
      s[3] = "\u001d$\u001eH^\u0010\u00001Fj\u001f\u001d\u00187";
      s[4] = boolean.class;
      t[4] = "java/lang/Boolean";
      s[5] = "i\u0006DV:5@?XL8iZ+HOsx]8N\n.~F>BJ:5a/_P4uUq";
      s[6] = "Cz\r;bW_`\u000fgxCOcDv\u007fPI&\u0019pdVEf\r;CGX|\u0003{w";
      s[7] = ")\u001aa\u0016\u00120\"\u0015pYs>)\u001et\u0003";
      s[8] = void.class;
      t[8] = "java/lang/Void";
      s[9] = "\u0002>\u0006Fs;\u0002>\u0011\u001a\u007f4\u0018u\u0011\u0004\u007f!\u001f\u0004C]/";
      s[10] = "L\u000086!vP\u001a:j;b@\u0019q{<qF\\1w'jE\u001b<y'jL\u001cql*sF\\\u0011w'jE\u001b<y'jL\u001c";
      s[11] = "X\u000e(\u001e}.D\u0014*Bg:T\u0017aS`)RR)Un/B\u000e*\u001eF\u001dR\u001d;E}>t\u0013!Vf<B\u000e.Rc>";
      s[12] = ",hcx\u001fk\u0005Q\u007fb\u001d7\u001fEoaV&\u0018Vi$\u000b \u0003Ped\u001fk$Ax~\u0011+\u0010\u001f";
      s[13] = "8\u00018\u0014\u000f\f&\t\"[m\u0010!\u0014";
      s[14] = "ktZv7\u0010BMFl5LXYVo~]_JP*#[DL\\j7\u0010c]Ap9PW\u0003";
      s[15] = "\u001a\u0015\u001d1pAF\nFo\u001cEN\u0015x8xWNi\u001c:fMX\u000eToxN#";
      s[16] = "\u0017\b\u0017+n:K\u0017Lu\u0002*C\bp+o4C/]-i\u0018J\u0010K4o=.OEq~iJD^vbQ\u0017\b\u0017+n:K\u0017Lu\u0002";
      s[17] = "\u001d^!_T=\u0002\u0010?aξ\u0005\u001aS#\r[b\u0019\u00158\u0010k";
      s[18] = "|U91>*c\u001b'\u000fğ\u0012m\u001f<2g|-\u000f`";
      s[19] = "!\u0003+'\u0003GsT&djZp\u0012\u00185\u000e\\pn{3QJwV$a\t]\u001dS<9\u0013\u0011xR #P!";
      s[20] = "0qGZ\u0011|/?YdED`$W\u0018D+:;J\u001b.z;1[\u000eA $,Xd";
      s[21] = "XH\u000e\u001a\\p\n\u001f\u0003Y5ύd\u001e\n[I.\u0000\u0015\u0011\\U\u0016";
      s[22] = "|\t\u0004\u0004|A \u0016_Z\u0010Q(\tc\u0004}O(.N\u0002{*~\u001c\u0005\u0018(Nu\u0007\u0002\u0004\u0010\u00139N_\b{O&\u0015\u0001d";
      s[23] = "@N/\u001cXd_\u00001\"Ӛ\\GC-NW;D\u00056SgaT\u001b6\u0012\u0002`H\u0001u\"";
      s[24] = "!\u001e$?8jsI)|QǨ\u001dH ~-4yC;y1\f \t,=ai!\u00156~Q";
      s[25] = ">S{&uNx\t`b\u0019\u0004\u0001\u001dh=$No]xa\u0019W{\u0007/>w\u0017k[\u0012";
      s[26] = "f]\u0004\u001c3l5\u0000DYCy;\u0002\u001a\u001b?n,6\u0016\u001c?b0\u0002\u0000`*>4\u0001K\u0007)x/\u001c{]9f/]\u001e\\%|lm";
      s[27] = "\u0017\u001c=ET}\bR#{ԷEHM?K\u000e\"@H#\u001e";
      s[28] = "\"ZRi=\"=\u0014LWø\u001au\u0016\t7nq)\tRi";
      s[29] = "M4}\u0007h\rRzc9ˊ5\\~x\u00041[\u001cn$";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = s[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4]);
            s[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               s[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     s[var4] = var13;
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
               var12 = f(553199421763325L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               s[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(553199421763325L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     s[var4] = var19;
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
               var23 = f(553199421763325L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 242 && var8 != 'M' && var8 != 'H' && var8 != 232) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'C') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 242) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'M') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/theme/ThemeBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
