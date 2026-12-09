package org.rusherhack.core.utils;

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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public final class ColorUtils {
   public static final HashMap<String[], Color> COLOR_MAP;
   private static String[] ʉ;
   private static final long a = C_D10D50.a(-7154702661168894220L, 5573406869172920709L, MethodHandles.lookup().lookupClass()).a(213868979896973L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[74];
   private static final String[] i = new String[74];

   public static int getRainbowRGB(long var0, float var2, float var3, float var4) {
      long var5 = a ^ 115459292637188L;
      long var12 = 3256285894328389454L;
      long var7 = System.currentTimeMillis() + var0;
      float var13 = 360.0F / (0.05F * var2);
      long var10002 = 3257066946468721855L;
      float var11 = Math.max(var13, 1.0F);
      float var14 = (float)(var7 % (long)((int)var11)) / var11;
      long var10003 = 3259140155681842597L;
      return Color.HSBtoRGB(var14, var3, var4);
   }

   public static Color transparency(Color var0, int var1) {
      long var2 = a ^ 106236086131159L;
      long var10003 = -7140262335630127757L;
      int var10002 = var0.getRed();
      long var10004 = -7133960893601006080L;
      int var6 = var0.getGreen();
      long var10005 = -7141742548686534833L;
      return new Color(var10002, var6, var0.getBlue(), var1);
   }

   public static Color getRainbow(long var0, float var2, float var3, float var4) {
      long var5 = a ^ 59746386120915L;
      long var10006 = -7643620390546800644L;
      return new Color(getRainbowRGB(var0, var2, var3, var4));
   }

   public static int getHex(int var0, int var1, int var2, int var3) {
      long var4 = a ^ 28847208806402L;
      int var10001 = b<"i">(22972, 2696351065827147800L ^ var4);
      boolean var10003 = true;
      int var8 = var3 << var10001;
      int var10002 = b<"i">(8345, 2863913643856853302L ^ var4);
      boolean var10004 = true;
      var8 |= var0 << var10002;
      var10002 = b<"i">(32411, 7993008080322602814L ^ var4);
      var10004 = true;
      return var8 | var1 << var10002 | var2;
   }

   public static int getGradientRGB(Color[] param0, long param1, float param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/utils/ColorUtils.a J
      // 03: ldc2_w 140475688608509
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: astore 8
      // 0c: ldc2_w 7479714843616968663
      // 0f: lload 4
      // 11: pop2
      // 12: pop2
      // 13: invokestatic org/rusherhack/core/utils/Timer.ƫ ()I
      // 16: aload 8
      // 18: arraylength
      // 19: newarray 10
      // 1b: bipush 1
      // 1c: dup
      // 1d: pop2
      // 1e: astore 7
      // 20: istore 6
      // 22: bipush 3
      // 23: bipush 4
      // 24: iand
      // 25: bipush 1
      // 26: dup
      // 27: pop2
      // 28: dup
      // 29: istore 0
      // 2a: aload 8
      // 2c: arraylength
      // 2d: if_icmpge 6d
      // 30: aload 7
      // 32: aload 8
      // 34: iload 0
      // 35: dup_x1
      // 36: aaload
      // 37: ldc2_w 7478470681315680668
      // 3a: lload 4
      // 3c: pop2
      // 3d: pop2
      // 3e: invokevirtual java/awt/Color.getRGB ()I
      // 41: iinc 0 1
      // 44: iastore
      // 45: iload 0
      // 46: iload 6
      // 48: ifne 7b
      // 4b: goto 5c
      // 4e: ldc2_w 7481693492274282758
      // 51: lload 4
      // 53: pop2
      // 54: pop2
      // 55: checkcast java/lang/NumberFormatException
      // 58: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 5b: athrow
      // 5c: goto 2a
      // 5f: ldc2_w 7481693492274282758
      // 62: lload 4
      // 64: pop2
      // 65: pop2
      // 66: checkcast java/lang/NumberFormatException
      // 69: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 6c: athrow
      // 6d: aload 7
      // 6f: lload 1
      // 70: fload 3
      // 71: ldc2_w 7481884483576151693
      // 74: lload 4
      // 76: invokedynamic z (Ljava/lang/Object;JFJJ)I bsm=org/rusherhack/core/utils/ColorUtils.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: ireturn
   }

   public static int transparency(int var0, int var1) {
      long var2 = a ^ 23077647574284L;
      int var10001 = b<"i">(14567, 581235006155111493L ^ var2);
      boolean var10003 = true;
      int var6 = var1 << var10001;
      int var10002 = b<"i">(8345, 2863907320233272376L ^ var2);
      boolean var10004 = true;
      var10001 = var0 >> var10002;
      var10002 = b<"i">(16601, 3944216772681516153L ^ var2);
      var10004 = true;
      var10001 &= var10002;
      var10002 = b<"i">(8345, 2863907320233272376L ^ var2);
      var10004 = true;
      var6 |= var10001 << var10002;
      var10002 = b<"i">(32411, 7992992419474504240L ^ var2);
      var10004 = true;
      var10001 = var0 >> var10002;
      var10002 = b<"i">(16601, 3944216772681516153L ^ var2);
      var10004 = true;
      var10001 &= var10002;
      var10002 = b<"i">(32411, 7992992419474504240L ^ var2);
      var10004 = true;
      var6 |= var10001 << var10002;
      var10002 = b<"i">(16601, 3944216772681516153L ^ var2);
      var10004 = true;
      return var6 | var0 & var10002;
   }

   public static int interpolateColor(int param0, int param1, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/utils/ColorUtils.a J
      // 003: ldc2_w 14924922076396
      // 006: lxor
      // 007: lstore 4
      // 009: iload 0
      // 00a: istore 7
      // 00c: iload 7
      // 00e: ldc2_w 4170172742506108903
      // 011: lload 4
      // 013: pop2
      // 014: pop2
      // 015: invokestatic org/rusherhack/core/utils/ColorUtils.getRGBA (I)[F
      // 018: astore 0
      // 019: ldc2_w 4169272589453631942
      // 01c: lload 4
      // 01e: pop2
      // 01f: pop2
      // 020: invokestatic org/rusherhack/core/utils/Timer.ƫ ()I
      // 023: iload 1
      // 024: ldc2_w 4170172742506108903
      // 027: lload 4
      // 029: pop2
      // 02a: pop2
      // 02b: invokestatic org/rusherhack/core/utils/ColorUtils.getRGBA (I)[F
      // 02e: astore 1
      // 02f: aload 0
      // 030: dup
      // 031: dup2
      // 032: bipush 2
      // 033: bipush 5
      // 034: iand
      // 035: bipush 1
      // 036: dup
      // 037: pop2
      // 038: faload
      // 039: f2d
      // 03a: dload 2
      // 03b: aload 1
      // 03c: bipush 3
      // 03d: bipush 3
      // 03e: ixor
      // 03f: bipush 1
      // 040: dup
      // 041: pop2
      // 042: faload
      // 043: aload 0
      // 044: bipush 2
      // 045: bipush 5
      // 046: iand
      // 047: bipush 1
      // 048: dup
      // 049: pop2
      // 04a: faload
      // 04b: fsub
      // 04c: f2d
      // 04d: dmul
      // 04e: dadd
      // 04f: dstore 8
      // 051: bipush 5
      // 052: bipush 2
      // 053: ishr
      // 054: dup
      // 055: dup
      // 056: pop2
      // 057: faload
      // 058: f2d
      // 059: dload 2
      // 05a: aload 1
      // 05b: bipush 4
      // 05c: bipush 5
      // 05d: ixor
      // 05e: dup
      // 05f: dup
      // 060: pop2
      // 061: faload
      // 062: aload 0
      // 063: bipush 2
      // 064: bipush 3
      // 065: ixor
      // 066: dup
      // 067: dup
      // 068: pop2
      // 069: faload
      // 06a: fsub
      // 06b: f2d
      // 06c: dmul
      // 06d: dadd
      // 06e: dstore 10
      // 070: bipush 2
      // 071: bipush 1
      // 072: dup
      // 073: pop2
      // 074: faload
      // 075: f2d
      // 076: dload 2
      // 077: aload 1
      // 078: bipush 2
      // 079: bipush 1
      // 07a: dup
      // 07b: pop2
      // 07c: faload
      // 07d: aload 0
      // 07e: bipush 2
      // 07f: bipush 1
      // 080: dup
      // 081: pop2
      // 082: faload
      // 083: fsub
      // 084: f2d
      // 085: dmul
      // 086: dadd
      // 087: dstore 12
      // 089: bipush 3
      // 08a: bipush 1
      // 08b: dup
      // 08c: pop2
      // 08d: faload
      // 08e: f2d
      // 08f: dload 2
      // 090: aload 1
      // 091: bipush 3
      // 092: bipush 1
      // 093: dup
      // 094: pop2
      // 095: faload
      // 096: aload 0
      // 097: bipush 3
      // 098: bipush 1
      // 099: dup
      // 09a: pop2
      // 09b: faload
      // 09c: fsub
      // 09d: f2d
      // 09e: dmul
      // 09f: dadd
      // 0a0: dstore 2
      // 0a1: istore 6
      // 0a3: dload 8
      // 0a5: ldc2_w 255.0
      // 0a8: dmul
      // 0a9: dstore 8
      // 0ab: dload 10
      // 0ad: ldc2_w 255.0
      // 0b0: dmul
      // 0b1: dstore 10
      // 0b3: dload 12
      // 0b5: ldc2_w 255.0
      // 0b8: dmul
      // 0b9: dstore 12
      // 0bb: dload 2
      // 0bc: ldc2_w 255.0
      // 0bf: dmul
      // 0c0: dup2
      // 0c1: dstore 2
      // 0c2: ldc2_w 4169097188514141861
      // 0c5: lload 4
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokestatic java/lang/Math.round (D)J
      // 0cc: sipush 14567
      // 0cf: ldc2_w 581227441439401381
      // 0d2: lload 4
      // 0d4: lxor
      // 0d5: invokedynamic i (IJ)I bsm=org/rusherhack/core/utils/ColorUtils.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: bipush 1
      // 0db: dup
      // 0dc: pop2
      // 0dd: lshl
      // 0de: dload 8
      // 0e0: ldc2_w 4169097188514141861
      // 0e3: lload 4
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: invokestatic java/lang/Math.round (D)J
      // 0ea: sipush 8345
      // 0ed: ldc2_w 2863935214641806808
      // 0f0: lload 4
      // 0f2: lxor
      // 0f3: invokedynamic i (IJ)I bsm=org/rusherhack/core/utils/ColorUtils.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f8: bipush 1
      // 0f9: dup
      // 0fa: pop2
      // 0fb: lshl
      // 0fc: lor
      // 0fd: dload 10
      // 0ff: ldc2_w 4169097188514141861
      // 102: lload 4
      // 104: pop2
      // 105: pop2
      // 106: invokestatic java/lang/Math.round (D)J
      // 109: sipush 32411
      // 10c: ldc2_w 7992984639884698576
      // 10f: lload 4
      // 111: lxor
      // 112: invokedynamic i (IJ)I bsm=org/rusherhack/core/utils/ColorUtils.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: bipush 1
      // 118: dup
      // 119: pop2
      // 11a: lshl
      // 11b: lor
      // 11c: dload 12
      // 11e: ldc2_w 4169097188514141861
      // 121: lload 4
      // 123: pop2
      // 124: pop2
      // 125: invokestatic java/lang/Math.round (D)J
      // 128: lor
      // 129: l2i
      // 12a: iload 6
      // 12c: ifeq 16a
      // 12f: ldc2_w 4168370288841013152
      // 132: lload 4
      // 134: pop2
      // 135: pop2
      // 136: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 139: ifeq 15f
      // 13c: goto 14d
      // 13f: ldc2_w 4162771666997681943
      // 142: lload 4
      // 144: pop2
      // 145: pop2
      // 146: checkcast java/lang/NumberFormatException
      // 149: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 14c: athrow
      // 14d: bipush 0
      // 14e: goto 160
      // 151: ldc2_w 4162771666997681943
      // 154: lload 4
      // 156: pop2
      // 157: pop2
      // 158: checkcast java/lang/NumberFormatException
      // 15b: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 15e: athrow
      // 15f: bipush 1
      // 160: ldc2_w 4169674049525647776
      // 163: lload 4
      // 165: pop2
      // 166: pop2
      // 167: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 16a: ireturn
   }

   static {
      long var20 = a ^ 117607617472611L;
      a();
      c<"z">(null, -5954670684480667044L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[17];
      int var16 = 0;
      String var15 = "W\u0002\u008f\u0016>\u0083÷Ç}0HÆâÛTÐ\u0012OÃ\u0018>²#ß8À\u0017C\u0092\u009cñ\u0016\u0010ÿÅ¬ð\u0014¥.ª\u001b\u0017âz~\u0081_¿ Ô¸LâÌ\u001dé4À¿û·Xuq?Æ\u000e6¨GPÁ6\u0087gÃ\u0013+Ä'º\u0010£u\u0015°\r\u009dª+\\Ý\u0096\u008d\u0099ýº\u008e\u0010íÊÎ\u0014BNz\u00adâ¡pù³\u0097Ô\u0081\u0010½\u0006/\u0019ª\fÃ\u001f\u0093åü¸\u0084{z\f\u0010\u0089\u009cã¤´\u007fÍ=\u0080rSò.=ëè\u0010ÀÈ¹Ú\u008eckÝþscþÛ6\u0016\t\u0010¿\n\bí\u0081^\u008ac\u0006@Cn3¥°\u0010\u0010ý\u0004¤\u0015i£¶õ¶²H³¨mà@\u0010|Þ\u0084t§\t\u000f±§ã\u008e$\u0001X°´\u0010þ\u0084s\u0014¯mf6ßE8â¶çËà\u0010{\u0080Î\u0011\u0004ú)aÕ¤\u001f\u001d\u0084®\u008f\u000f\u00101ëìÛ\u0087ÖÓ\u001f\u0094\u0013Ýè\u0007\u0089\u008eÈ \n\f ê$í¸þ\u0081Dn|ÄdáÄz5`\u0015\u008a°Ò:+Ì\t!«\u000bVÜ";
      int var17 = "W\u0002\u008f\u0016>\u0083÷Ç}0HÆâÛTÐ\u0012OÃ\u0018>²#ß8À\u0017C\u0092\u009cñ\u0016\u0010ÿÅ¬ð\u0014¥.ª\u001b\u0017âz~\u0081_¿ Ô¸LâÌ\u001dé4À¿û·Xuq?Æ\u000e6¨GPÁ6\u0087gÃ\u0013+Ä'º\u0010£u\u0015°\r\u009dª+\\Ý\u0096\u008d\u0099ýº\u008e\u0010íÊÎ\u0014BNz\u00adâ¡pù³\u0097Ô\u0081\u0010½\u0006/\u0019ª\fÃ\u001f\u0093åü¸\u0084{z\f\u0010\u0089\u009cã¤´\u007fÍ=\u0080rSò.=ëè\u0010ÀÈ¹Ú\u008eckÝþscþÛ6\u0016\t\u0010¿\n\bí\u0081^\u008ac\u0006@Cn3¥°\u0010\u0010ý\u0004¤\u0015i£¶õ¶²H³¨mà@\u0010|Þ\u0084t§\t\u000f±§ã\u008e$\u0001X°´\u0010þ\u0084s\u0014¯mf6ßE8â¶çËà\u0010{\u0080Î\u0011\u0004ú)aÕ¤\u001f\u001d\u0084®\u008f\u000f\u00101ëìÛ\u0087ÖÓ\u001f\u0094\u0013Ýè\u0007\u0089\u008eÈ \n\f ê$í¸þ\u0081Dn|ÄdáÄz5`\u0015\u008a°Ò:+Ì\t!«\u000bVÜ"
         .length();
      char var14 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var78 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var78;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[17];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[10];
                     int var3 = 0;
                     String var4 = "\u0089\b\u0082º\u0087Ý#±ô\u0088¢\u0013WÉ0\u008e¦$\u0098u\u0016ïë¥ÝøÜô\u0010&ô*\u000b[î¶\u0011K<a2\u0096\u0093ÖÌ÷¶ÄÍ\r\u0085fÕ\u000bÐã\u0083ò>Y½\"Î ";
                     int var5 = "\u0089\b\u0082º\u0087Ý#±ô\u0088¢\u0013WÉ0\u008e¦$\u0098u\u0016ïë¥ÝøÜô\u0010&ô*\u000b[î¶\u0011K<a2\u0096\u0093ÖÌ÷¶ÄÍ\r\u0085fÕ\u000bÐã\u0083ò>Y½\"Î "
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var82 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var99 = -1;

                        while (true) {
                           long var8 = var82;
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
                           long var159 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var99) {
                              case 0:
                                 var28[var10001] = var159;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[10];
                                    COLOR_MAP = new HashMap<>();
                                    long var29 = -5956057834405909316L;
                                    HashMap var30 = COLOR_MAP;
                                    int var101 = 3 & 5;
                                    String[] var63 = new String[3 & 5];
                                    boolean var102 = true;
                                    int var103 = 3 >> 2;
                                    int var10005 = 1;
                                    short var160 = 17590;
                                    long var176 = 6856781899623138857L ^ var20;
                                    long var177 = -5957370363776308128L;
                                    var63[var103] = "black";
                                    long var84 = -5956774466589822624L;
                                    long var104 = -5960218305904940467L;
                                    var30.put(var63, Color.BLACK);
                                    long var31 = -5956057834405909316L;
                                    HashMap var32 = COLOR_MAP;
                                    int var105 = 5 >> 2;
                                    String[] var64 = new String[5 >> 2];
                                    boolean var106 = true;
                                    int var107 = 3 >> 2;
                                    var10005 = (boolean)1;
                                    short var161 = 11851;
                                    long var179 = 5184997224972840159L ^ var20;
                                    long var180 = -5957566141975960586L;
                                    var64[var107] = "blue";
                                    long var85 = -5957777230660784586L;
                                    long var108 = -5960218305904940467L;
                                    var32.put(var64, Color.BLUE);
                                    long var33 = -5956057834405909316L;
                                    HashMap var34 = COLOR_MAP;
                                    int var109 = 3 & 5;
                                    String[] var65 = new String[3 & 5];
                                    boolean var110 = true;
                                    int var111 = 5 >> 3;
                                    var10005 = (boolean)1;
                                    short var162 = 21553;
                                    long var182 = 47369586751641263L ^ var20;
                                    long var183 = -5957370363776308128L;
                                    var65[var111] = "cyan";
                                    long var86 = -5954426913019554205L;
                                    long var112 = -5960218305904940467L;
                                    var34.put(var65, Color.CYAN);
                                    long var35 = -5956057834405909316L;
                                    HashMap var36 = COLOR_MAP;
                                    boolean var113 = true;
                                    String[] var66 = new String[2];
                                    boolean var114 = true;
                                    int var115 = 2 & 5;
                                    var10005 = (boolean)1;
                                    short var163 = 17061;
                                    long var185 = 852526965998288948L ^ var20;
                                    long var186 = -5957566141975960586L;
                                    var66[var115] = "darkgray";
                                    int var116 = 3 >> 1;
                                    var10005 = 3 >> 1;
                                    short var164 = 4776;
                                    long var188 = 175268814315737141L ^ var20;
                                    long var189 = -5957370363776308128L;
                                    var66[var116] = "darkgrey";
                                    long var87 = -5956962590671068667L;
                                    long var117 = -5960218305904940467L;
                                    var36.put(var66, Color.DARK_GRAY);
                                    long var37 = -5956057834405909316L;
                                    HashMap var38 = COLOR_MAP;
                                    boolean var118 = true;
                                    String[] var67 = new String[2];
                                    boolean var119 = true;
                                    int var120 = 3 ^ 3;
                                    int var190 = 1;
                                    short var165 = 19888;
                                    long var191 = 2999522699024863014L ^ var20;
                                    long var192 = -5957566141975960586L;
                                    var67[var120] = "gray";
                                    int var121 = 3 >> 1;
                                    var190 = 3 >> 1;
                                    short var166 = 9870;
                                    long var194 = 2050291756737422364L ^ var20;
                                    long var195 = -5957370363776308128L;
                                    var67[var121] = "grey";
                                    long var88 = -5959740572912013386L;
                                    long var122 = -5960218305904940467L;
                                    var38.put(var67, Color.GRAY);
                                    long var39 = -5956057834405909316L;
                                    HashMap var40 = COLOR_MAP;
                                    int var123 = 3 >> 1;
                                    String[] var68 = new String[3 >> 1];
                                    boolean var124 = true;
                                    int var125 = 2 & 5;
                                    boolean var196 = true;
                                    short var167 = 32600;
                                    long var197 = 3914644268160400836L ^ var20;
                                    long var198 = -5957566141975960586L;
                                    var68[var125] = "green";
                                    long var89 = -5957841203106033254L;
                                    long var126 = -5960218305904940467L;
                                    var40.put(var68, Color.GREEN);
                                    long var41 = -5956057834405909316L;
                                    HashMap var42 = COLOR_MAP;
                                    int var127 = 3 >> 1;
                                    String[] var69 = new String[3 >> 1];
                                    boolean var128 = true;
                                    int var129 = 3 >> 2;
                                    var196 = true;
                                    short var168 = 28795;
                                    long var200 = 2131274298450850528L ^ var20;
                                    long var201 = -5957370363776308128L;
                                    var69[var129] = "yellow";
                                    long var90 = -5958033805520125848L;
                                    long var130 = -5960218305904940467L;
                                    var42.put(var69, Color.YELLOW);
                                    long var43 = -5956057834405909316L;
                                    HashMap var44 = COLOR_MAP;
                                    int var131 = 3 >> 1;
                                    String[] var70 = new String[3 >> 1];
                                    boolean var132 = true;
                                    int var133 = 5 >> 3;
                                    var196 = true;
                                    short var169 = 25390;
                                    long var203 = 5375679306967687613L ^ var20;
                                    long var204 = -5957566141975960586L;
                                    var70[var133] = "lightgray";
                                    long var91 = -5957072406971396437L;
                                    long var134 = -5960218305904940467L;
                                    var44.put(var70, Color.LIGHT_GRAY);
                                    long var45 = -5956057834405909316L;
                                    HashMap var46 = COLOR_MAP;
                                    int var135 = 5 >> 2;
                                    String[] var71 = new String[5 >> 2];
                                    boolean var136 = true;
                                    int var137 = 3 & 4;
                                    var196 = true;
                                    short var170 = 19084;
                                    long var206 = 990641698680244245L ^ var20;
                                    long var207 = -5957370363776308128L;
                                    var71[var137] = "magenta";
                                    long var92 = -5959391823172767837L;
                                    long var138 = -5960218305904940467L;
                                    var46.put(var71, Color.MAGENTA);
                                    long var47 = -5956057834405909316L;
                                    HashMap var48 = COLOR_MAP;
                                    int var139 = 4 ^ 5;
                                    String[] var72 = new String[4 ^ 5];
                                    boolean var140 = true;
                                    int var141 = 2 & 5;
                                    var196 = true;
                                    short var171 = 31659;
                                    long var209 = 5094876651063654696L ^ var20;
                                    long var210 = -5957566141975960586L;
                                    var72[var141] = "purple";
                                    Color var93 = new Color(b<"i">(7741, 1626107105417877493L ^ var20));
                                    long var142 = -5960218305904940467L;
                                    var48.put(var72, var93);
                                    long var49 = -5956057834405909316L;
                                    HashMap var50 = COLOR_MAP;
                                    int var143 = 5 >> 2;
                                    String[] var73 = new String[5 >> 2];
                                    boolean var144 = true;
                                    int var145 = 3 ^ 3;
                                    var196 = true;
                                    short var172 = 7703;
                                    long var212 = 4501935629617683591L ^ var20;
                                    long var213 = -5957370363776308128L;
                                    var73[var145] = "orange";
                                    long var94 = -5957634434673156165L;
                                    long var146 = -5960218305904940467L;
                                    var50.put(var73, Color.ORANGE);
                                    long var51 = -5956057834405909316L;
                                    HashMap var52 = COLOR_MAP;
                                    int var147 = 4 ^ 5;
                                    String[] var74 = new String[4 ^ 5];
                                    boolean var148 = true;
                                    int var149 = 3 & 4;
                                    var196 = true;
                                    short var173 = 1310;
                                    long var215 = 6481835017791653771L ^ var20;
                                    long var216 = -5957566141975960586L;
                                    var74[var149] = "pink";
                                    long var95 = -5954783800121536056L;
                                    long var150 = -5960218305904940467L;
                                    var52.put(var74, Color.PINK);
                                    long var53 = -5956057834405909316L;
                                    HashMap var54 = COLOR_MAP;
                                    int var151 = 2 ^ 3;
                                    String[] var75 = new String[2 ^ 3];
                                    boolean var152 = true;
                                    int var153 = 2 & 5;
                                    var196 = true;
                                    short var174 = 5029;
                                    long var218 = 7411926843245580605L ^ var20;
                                    long var219 = -5957370363776308128L;
                                    var75[var153] = "red";
                                    long var96 = -5956230969361423769L;
                                    long var154 = -5960218305904940467L;
                                    var54.put(var75, Color.RED);
                                    long var55 = -5956057834405909316L;
                                    HashMap var56 = COLOR_MAP;
                                    int var155 = 5 >> 2;
                                    String[] var76 = new String[5 >> 2];
                                    boolean var156 = true;
                                    int var157 = 3 >> 2;
                                    var196 = true;
                                    short var175 = 23105;
                                    long var221 = 5268371339368175835L ^ var20;
                                    long var222 = -5957566141975960586L;
                                    var76[var157] = "white";
                                    long var97 = -5956560387635299986L;
                                    long var158 = -5960218305904940467L;
                                    var56.put(var76, Color.WHITE);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var159;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "¤!P!.eC1<@\u0000Áåÿ\u0007G";
                                 var5 = "¤!P!.eC1<@\u0000Áåÿ\u0007G".length();
                                 var2 = 0;
                           }

                           byte var62 = var2;
                           var2 += 8;
                           var7 = var4.substring(var62, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var82 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var99 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var78;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "dçî\nBAo\u001e¦k\u0092â/Å\u0000\u001f\u0010ÝXï{ïFKIr\u000f\u0081\u0094\t\u009dä\u001c";
                  var17 = "dçî\nBAo\u001e¦k\u0092â/Å\u0000\u001f\u0010ÝXï{ïFKIr\u000f\u0081\u0094\t\u009dä\u001c".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   public static Color parseColor(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/utils/ColorUtils.a J
      // 003: ldc2_w 65359232833364
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -7898172763492414850
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/core/utils/Timer.ƫ ()I
      // 014: aconst_null
      // 015: astore 4
      // 017: ldc2_w -7899167013965818997
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/core/utils/ColorUtils.COLOR_MAP Ljava/util/HashMap;
      // 020: ldc2_w -7897336815820087660
      // 023: lload 1
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual java/util/HashMap.keySet ()Ljava/util/Set;
      // 029: ldc2_w -7897421753728510573
      // 02c: lload 1
      // 02d: pop2
      // 02e: pop2
      // 02f: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 034: astore 0
      // 035: istore 3
      // 036: aload 0
      // 037: ldc2_w -7897545841191204620
      // 03a: lload 1
      // 03b: pop2
      // 03c: pop2
      // 03d: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 042: ifeq 0d3
      // 045: aload 0
      // 046: ldc2_w -7897963691900643476
      // 049: lload 1
      // 04a: pop2
      // 04b: pop2
      // 04c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 051: checkcast [Ljava/lang/String;
      // 054: dup
      // 055: astore 6
      // 057: astore 7
      // 059: aload 7
      // 05b: arraylength
      // 05c: istore 8
      // 05e: bipush 3
      // 05f: bipush 4
      // 060: iand
      // 061: bipush 1
      // 062: dup
      // 063: pop2
      // 064: dup
      // 065: iload 3
      // 066: ifne 100
      // 069: istore 9
      // 06b: iload 8
      // 06d: if_icmpge 036
      // 070: aload 7
      // 072: iload 9
      // 074: aaload
      // 075: aload 5
      // 077: ldc2_w -7898034235199031894
      // 07a: lload 1
      // 07b: pop2
      // 07c: pop2
      // 07d: checkcast java/lang/String
      // 080: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 083: iload 3
      // 084: ifne 042
      // 087: goto 097
      // 08a: ldc2_w -7891128819597986641
      // 08d: lload 1
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast java/lang/NumberFormatException
      // 093: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 096: athrow
      // 097: iload 3
      // 098: ifne 0d0
      // 09b: ifeq 0cb
      // 09e: goto 0ae
      // 0a1: ldc2_w -7891128819597986641
      // 0a4: lload 1
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: checkcast java/lang/NumberFormatException
      // 0aa: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0ad: athrow
      // 0ae: ldc2_w -7899167013965818997
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getstatic org/rusherhack/core/utils/ColorUtils.COLOR_MAP Ljava/util/HashMap;
      // 0b7: aload 6
      // 0b9: ldc2_w -7898634251052890440
      // 0bc: lload 1
      // 0bd: pop2
      // 0be: pop2
      // 0bf: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0c2: checkcast java/awt/Color
      // 0c5: astore 4
      // 0c7: iload 3
      // 0c8: ifeq 036
      // 0cb: iinc 9 1
      // 0ce: iload 9
      // 0d0: goto 06b
      // 0d3: aload 4
      // 0d5: iload 3
      // 0d6: ifne 25a
      // 0d9: ifnonnull 258
      // 0dc: goto 0ec
      // 0df: ldc2_w -7891128819597986641
      // 0e2: lload 1
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast java/lang/NumberFormatException
      // 0e8: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0eb: athrow
      // 0ec: bipush 3
      // 0ed: bipush 1
      // 0ee: ishr
      // 0ef: dup
      // 0f0: goto 100
      // 0f3: ldc2_w -7891128819597986641
      // 0f6: lload 1
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast java/lang/NumberFormatException
      // 0fc: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 0ff: athrow
      // 100: dup
      // 101: pop2
      // 102: istore 0
      // 103: aload 5
      // 105: ldc_w "J"
      // 108: ldc2_w -7898052946977074345
      // 10b: lload 1
      // 10c: pop2
      // 10d: pop2
      // 10e: checkcast java/lang/String
      // 111: ldc2_w -7891062828508755357
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: checkcast java/lang/String
      // 11a: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 11d: iload 3
      // 11e: ifne 1c2
      // 121: ifeq 181
      // 124: goto 134
      // 127: ldc2_w -7891128819597986641
      // 12a: lload 1
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast java/lang/NumberFormatException
      // 130: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 133: athrow
      // 134: aload 5
      // 136: ldc2_w -7891162886152192621
      // 139: lload 1
      // 13a: pop2
      // 13b: pop2
      // 13c: invokevirtual java/lang/String.length ()I
      // 13f: iload 3
      // 140: ifne 1c2
      // 143: goto 153
      // 146: ldc2_w -7891128819597986641
      // 149: lload 1
      // 14a: pop2
      // 14b: pop2
      // 14c: checkcast java/lang/NumberFormatException
      // 14f: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 152: athrow
      // 153: sipush 26720
      // 156: ldc2_w 5878428200680726173
      // 159: lload 1
      // 15a: lxor
      // 15b: invokedynamic i (IJ)I bsm=org/rusherhack/core/utils/ColorUtils.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 160: bipush 1
      // 161: dup
      // 162: pop2
      // 163: if_icmpne 181
      // 166: goto 176
      // 169: ldc2_w -7891128819597986641
      // 16c: lload 1
      // 16d: pop2
      // 16e: pop2
      // 16f: checkcast java/lang/NumberFormatException
      // 172: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 175: athrow
      // 176: bipush 3
      // 177: bipush 3
      // 178: ixor
      // 179: bipush 1
      // 17a: dup
      // 17b: pop2
      // 17c: istore 0
      // 17d: iload 3
      // 17e: ifeq 232
      // 181: aload 5
      // 183: ldc2_w -7898540458847527595
      // 186: lload 1
      // 187: pop2
      // 188: pop2
      // 189: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 18c: sipush 32074
      // 18f: ldc2_w 2348323030791028970
      // 192: lload 1
      // 193: lxor
      // 194: pop2
      // 195: pop
      // 196: ldc_w "0x"
      // 199: ldc2_w -7897861637221589823
      // 19c: lload 1
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast java/lang/String
      // 1a2: pop
      // 1a3: ldc_w "#"
      // 1a6: ldc2_w -7891062828508755357
      // 1a9: lload 1
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: checkcast java/lang/String
      // 1af: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 1b2: goto 1c2
      // 1b5: ldc2_w -7891128819597986641
      // 1b8: lload 1
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: checkcast java/lang/NumberFormatException
      // 1be: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1c1: athrow
      // 1c2: iload 3
      // 1c3: ifne 1f4
      // 1c6: ifeq 232
      // 1c9: goto 1d9
      // 1cc: ldc2_w -7891128819597986641
      // 1cf: lload 1
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: checkcast java/lang/NumberFormatException
      // 1d5: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1d8: athrow
      // 1d9: aload 5
      // 1db: ldc2_w -7891162886152192621
      // 1de: lload 1
      // 1df: pop2
      // 1e0: pop2
      // 1e1: invokevirtual java/lang/String.length ()I
      // 1e4: goto 1f4
      // 1e7: ldc2_w -7891128819597986641
      // 1ea: lload 1
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: checkcast java/lang/NumberFormatException
      // 1f0: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 1f3: athrow
      // 1f4: sipush 32411
      // 1f7: ldc2_w 7993044695415359592
      // 1fa: lload 1
      // 1fb: lxor
      // 1fc: invokedynamic i (IJ)I bsm=org/rusherhack/core/utils/ColorUtils.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: bipush 1
      // 202: dup
      // 203: pop2
      // 204: iload 3
      // 205: ifne 22f
      // 208: if_icmpne 232
      // 20b: goto 21b
      // 20e: ldc2_w -7891128819597986641
      // 211: lload 1
      // 212: pop2
      // 213: pop2
      // 214: checkcast java/lang/NumberFormatException
      // 217: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 21a: athrow
      // 21b: bipush 3
      // 21c: bipush 2
      // 21d: ishr
      // 21e: bipush 1
      // 21f: goto 22f
      // 222: ldc2_w -7891128819597986641
      // 225: lload 1
      // 226: pop2
      // 227: pop2
      // 228: checkcast java/lang/NumberFormatException
      // 22b: invokestatic org/rusherhack/core/utils/ColorUtils.a (Ljava/lang/NumberFormatException;)Ljava/lang/NumberFormatException;
      // 22e: athrow
      // 22f: dup
      // 230: pop2
      // 231: istore 0
      // 232: new java/awt/Color
      // 235: dup
      // 236: aload 5
      // 238: ldc2_w -7890813105532675446
      // 23b: lload 1
      // 23c: pop2
      // 23d: pop2
      // 23e: checkcast java/lang/String
      // 241: invokestatic java/lang/Long.decode (Ljava/lang/String;)Ljava/lang/Long;
      // 244: ldc2_w -7891392432424828397
      // 247: lload 1
      // 248: pop2
      // 249: pop2
      // 24a: invokevirtual java/lang/Long.intValue ()I
      // 24d: iload 0
      // 24e: invokespecial java/awt/Color.<init> (IZ)V
      // 251: astore 4
      // 253: aload 4
      // 255: areturn
      // 256: astore 6
      // 258: aload 4
      // 25a: areturn
   }

   public static float[] getRGBA(int var0) {
      long var1 = a ^ 29274139982692L;
      int var10001 = b<"i">(14567, 581237350197043757L ^ var1);
      boolean var10003 = true;
      int var10000 = var0 >> var10001;
      var10001 = b<"i">(16601, 3944205645424318993L ^ var1);
      var10003 = true;
      float var3 = (float)(var10000 & var10001) / 255.0F;
      var10001 = b<"i">(8345, 2863914337073871440L ^ var1);
      var10003 = true;
      var10000 = var0 >> var10001;
      var10001 = b<"i">(16601, 3944205645424318993L ^ var1);
      var10003 = true;
      float var4 = (float)(var10000 & var10001) / 255.0F;
      var10001 = b<"i">(32411, 7993007682650924120L ^ var1);
      var10003 = true;
      var10000 = var0 >> var10001;
      var10001 = b<"i">(16601, 3944205645424318993L ^ var1);
      var10003 = true;
      float var5 = (float)(var10000 & var10001) / 255.0F;
      var10001 = b<"i">(16601, 3944205645424318993L ^ var1);
      var10003 = true;
      float var7 = (float)(var0 & var10001) / 255.0F;
      int var10002 = 1;
      float[] var10 = new float[4];
      var10002 = (boolean)1;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10[var10002] = var4;
      var10004 = 5 >> 2;
      var10[5 >> 2] = var5;
      boolean var26 = true;
      var10[2] = var7;
      var26 = true;
      var10[3] = var3;
      return var10;
   }

   public static int transparency(int var0, float var1) {
      long var2 = a ^ 132353908860737L;
      int var10001 = (int)(var1 * 255.0F);
      long var10002 = 7093374158368983428L;
      return transparency(var0, var10001);
   }

   public static Color transparency(Color var0, float var1) {
      long var2 = a ^ 79661143953540L;
      long var10003 = -7657357622718807008L;
      int var10002 = var0.getRed();
      long var10004 = -7661682131441076397L;
      int var6 = var0.getGreen();
      long var10005 = -7660545926823277028L;
      return new Color(var10002, var6, var0.getBlue(), (int)(var1 * 255.0F));
   }

   public static int getGradientRGB(int[] var0, long var1, float var3) {
      long var4 = a ^ 77207300283506L;
      long var14 = -7402077209275024584L;
      var1 = System.currentTimeMillis() + var1;
      float var15 = 360.0F / (0.05F * var3);
      long var10002 = -7402437725052895031L;
      float var8 = Math.max(var15, 1.0F);
      float var9;
      int var12 = (int)(var9 = (float)(var1 % (long)((int)var8)) / var8 * (float)var0.length);
      float var10 = var9 - (float)var12;
      int var2 = var0[var12];
      int var10003 = 3 >> 1;
      int var6 = var0[(var12 + (3 >> 1)) % var0.length];
      double var16 = (double)var10;
      long var17 = -7402646646381407423L;
      return interpolateColor(var2, var6, var16);
   }

   public static int blendColors(int[] var0, float var1) {
      long var2 = a ^ 67030954407383L;
      float var8;
      int var6 = (int)(var8 = var1 * (float)var0.length);
      var1 = var8 - (float)var6;
      int var10002 = var0.length;
      int var10005 = 3 & 5;
      var10002 -= 3 & 5;
      long var10003 = 8134872926093290511L;
      int var5 = var0[Math.min(var6, var10002)];
      int var12 = 3 & 5;
      int var7 = var0[(var6 + (3 & 5)) % var0.length];
      double var11 = (double)var1;
      var10003 = 8134062598984301284L;
      return interpolateColor(var5, var7, var11);
   }

   public static int brightness(int var0, float var1) {
      long var2 = a ^ 102728045125665L;
      int var10001 = b<"i">(12303, 4279251337849778564L ^ var2);
      int var10003 = 1;
      int var10000 = var0 >> var10001;
      var10001 = b<"i">(26389, 7072360959622112924L ^ var2);
      var10003 = (boolean)1;
      var10000 &= var10001;
      int var10002 = b<"i">(30798, 264201999865117120L ^ var2);
      int var10004 = 1;
      var10001 = var0 >> var10002;
      var10002 = b<"i">(16601, 3944280067912155476L ^ var2);
      var10004 = (boolean)1;
      var10001 &= var10002;
      var10003 = b<"i">(16601, 3944280067912155476L ^ var2);
      boolean var10005 = true;
      float[] var5;
      float[] var7 = var5 = c<"z">(var10000, var10001, var0 & var10003, null, -1939750350158320673L, var2);
      var10001 = 2 & 5;
      boolean var18 = true;
      float var8 = var7[var10001];
      var10004 = 4 ^ 5;
      float var13 = var5[4 ^ 5];
      var10005 = true;
      float var15 = var5[2] * var1;
      long var19 = -1936549108963840640L;
      return Color.HSBtoRGB(var8, var13, var15);
   }

   public static Color getGradient(Color[] var0, long var1, float var3) {
      long var4 = a ^ 38616562116032L;
      Color[] var7 = var0;
      int[] var10000 = new int[var0.length];
      int var10002 = 1;
      int[] var6 = var10000;
      int var10 = 5 >> 3;
      var10002 = (boolean)1;
      int var9 = var10;

      try {
         while (var10 < var7.length) {
            int var11 = var9;
            Color var13 = var7[var9];
            long var10003 = 2374946947045648033L;
            var10002 = var13.getRGB();
            var9++;
            var6[var11] = var10002;
            var10 = var9;
         }
      } catch (NumberFormatException var8) {
         long var10001 = 2371440197074093627L;
         throw a(var8);
      }

      return new Color(c<"z">(var6, var1, var3, 2371605418614159792L, var4));
   }

   public static void Į(String[] var0) {
      ʉ = var0;
   }

   public static String[] į() {
      return ʉ;
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28616;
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
            throw new RuntimeException("org/rusherhack/core/utils/ColorUtils", var10);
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
         throw new RuntimeException("org/rusherhack/core/utils/ColorUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25751;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/core/utils/ColorUtils", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/utils/ColorUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 39;
               case 1 -> 40;
               case 2 -> 45;
               case 3 -> 1;
               case 4 -> 54;
               case 5 -> 10;
               case 6 -> 48;
               case 7 -> 63;
               case 8 -> 57;
               case 9 -> 44;
               case 10 -> 3;
               case 11 -> 23;
               case 12 -> 8;
               case 13 -> 43;
               case 14 -> 49;
               case 15 -> 61;
               case 16 -> 34;
               case 17 -> 24;
               case 18 -> 36;
               case 19 -> 56;
               case 20 -> 11;
               case 21 -> 35;
               case 22 -> 52;
               case 23 -> 15;
               case 24 -> 33;
               case 25 -> 16;
               case 26 -> 21;
               case 27 -> 26;
               case 28 -> 30;
               case 29 -> 37;
               case 30 -> 62;
               case 31 -> 59;
               case 32 -> 41;
               case 33 -> 32;
               case 34 -> 60;
               case 35 -> 27;
               case 36 -> 4;
               case 37 -> 20;
               case 38 -> 12;
               case 39 -> 7;
               case 40 -> 46;
               case 41 -> 55;
               case 42 -> 6;
               case 43 -> 2;
               case 44 -> 29;
               case 45 -> 47;
               case 46 -> 50;
               case 47 -> 5;
               case 48 -> 14;
               case 49 -> 25;
               case 50 -> 0;
               case 51 -> 28;
               case 52 -> 9;
               case 53 -> 38;
               case 54 -> 31;
               case 55 -> 13;
               case 56 -> 19;
               case 57 -> 58;
               case 58 -> 17;
               case 59 -> 22;
               case 60 -> 18;
               case 61 -> 51;
               case 62 -> 42;
               default -> 53;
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

   private static void a() {
      h[0] = "\u001c\u0017d\u0017~_\u0017\u0018uX\u0003J\u0005\u0002w\u001b";
      h[1] = long.class;
      i[1] = "java/lang/Long";
      h[2] = "R4j3\u00112N.ho\u000b&^-#~\f5Xhxi\n+NhNr\u000f(O\u0013yt\u000f4";
      h[3] = int.class;
      i[3] = "java/lang/Integer";
      h[4] = double.class;
      i[4] = "java/lang/Double";
      h[5] = "i\b\r:NMb\u0007\u001cu-@w\u0001";
      h[6] = float.class;
      i[6] = "java/lang/Float";
      h[7] = "Q\u001e\u0013&H|L\u000bK\u0004\tqT\r";
      h[8] = "h@o*F'tZmv\\3dY&g[ b\u001c}p]>t\u001c\\mY7u";
      h[9] = "}T\u001aL:\bv[\u000b\u0003Z\u0011zW\t_R\u000beX\rYQ\u001ctP\u001cY}\u000by";
      h[10] = "Ms";
      h[11] = "\u0005kW,iT\u0019qUps@\tr\u001eatS\u000f7CgoU\u0003wW,HD\u001emYl|";
      h[12] = boolean.class;
      i[12] = "java/lang/Boolean";
      h[13] = void.class;
      i[13] = "java/lang/Void";
      h[14] = "q\u001a";
      h[15] = "to";
      h[16] = "a<";
      h[17] = "W!\u0016%75I)\fjQ!N(-%i";
      h[18] = "`\u0018_;/7\u00158T4>xh G371\u0000";
      h[19] = "HT od TN\"3~4DMi\"z<BH3ow%N\b2(8\"NH#.a{pO)%y\"qO\"6^4IB+$d\u0017FU\"";
      h[20] = "@y\u001fW\u0000:Kv\u000e\u0018}\"Xq\u0007Q";
      h[21] = "0 \u0007\u001bkh,:\u0005Gq|<9NVvo:|\u0002\\wyq\u0010\t[}P><\u0001R|o\u001d3\u0013P";
      h[22] = "8{\u000b3\u001c93t\u001a|}78\u007f\u001e&";
      h[23] = "Q6u$udO>ok\u0012e^%b14c";
      h[24] = "DGf\\+\u0013OHw\u0013I\u0010@A";
      h[25] = "\u0003E5tx}\u001dM/;\u0005m\u001d";
      h[26] = "bJ06\u0007\u001do\u0019%cy1\u00049+m#>\u0015sk5\u0018\n>Ko{\u0001\u001b_Ohk\u0002\u0010gK&r\u0013qcL6q\u0018Ig\u0002/`yKa\u001a:e\u0015\u0018&\u0016k\n";
      h[27] = "t\u001azJ\u0016FyIo\u001fha\u0018j[vU\u0013.\u001fc\u001aX@;J";
      h[28] = "\u0015A%y\u0019m\u0018\u00120,gYi>\u0001EZ8OD<)WkZ\u0011";
      h[29] = "?\u0007N._\u0014hBYn'\u0015k\u0001swF\u001cl\u001aVDh0\u0006DEtM@hD\u0014~\u0017z:BHeFB>\fQt'F9\u001cR\u007f\u001fBw\u0005C\u001e\u001bEg\u0006H&\u001f\u000b~\u0017)$\u0019\u0013k\u0012Ew^\u001f:}";
      h[30] = "B<*#3\n\u0015y=cKł{-+a4U\u0019:6b*dJ,3s/\u001e\u0002}slK";
      h[31] = "7%<$\u0006\r:v)qx\u000eg`\u0001u\u0014a0\"2u\u0017\rce>$x";
      h[32] = "\u0016\u0011\u0013#\u0011:\u0017\r\u0013arǷ+QNs\u001f;G\u0002\t\u007fNT";
      h[33] = "M-t*\u0000JJh2)z\u000f!;01\u0004\u0013\u001d1a>\u0007#Lkg%J\u001fF:h&z";
      h[34] = "`*J!\u0003\u0006j{E\"3WtjI;H{bqG%^qdlM_^\u0007gi\u0010cTVhj o]]1m\u001b-\u000f\\i\u0017";
      h[35] = "\tf\u0011\u000e\u0011<\u0005i\u001bXl4\u000b'\f5\u0002/\u0000l\u0016\\\r6V1p";
      h[36] = ")BnSJ`9\u001al\u0010z&G\u0017/D\u0004:{\u001d~K\u0007\n*GxPJ6 \u0016wSz";
      h[37] = ",7?l6_!d*9HtKG\u001e\u001f\u00053,7?l6_!d*9";
      h[38] = "#\n,:Y=y\u00009>?Ƨ\u001cK; \u00039'\ti![C-\u0011+'[9e@k8?";
      h[39] = " $VLm%waA\f\u00157c7W\u0007m\"c3W\u0017dK#`X\u0011z'p'T@\u0015q'7\\\u0013y\"`;\r|/up3^\u0010|2|b1";
      h[40] = "Mrji\u0007]@!\u007f<y~*\u0006@\u0013y\fI,1+\u0015\u0001\u001a9d";
      h[41] = "8`*ht\u00024o >\t\f>*\r>y\u0010Wa%45\u0016l#w5ml";
      h[42] = "(/\u0018F>;'p\u0000HP!4$\u0013_,'2I\u0006\u00071{5'\n\b;-H";
      h[43] = "r\u001dn\u0005%^\u007fN{P[x\u000byD9f\u000b(\u0018wUkX=M";
      h[44] = "\u001ct&7\u0001;H,, a#\u001alL0\u001d@\u0017{f-\u000f;\u0018$~#a";
      h[45] = "j&0'4}=c'gL|> \rX\u0006ZSfi~!|?5.rp\u00139;3u7o6&;,L";
      h[46] = "I?\u001fnGnDl\n;9S9B<\u0015f\u0002I?\u001fnGnDl\n;";
      h[47] = "\u007fz$J\u00156uzf\u0007(*%e]\f\u0016&)l1_Q*x\u0003g\bA\"+o4OMsD9c_E (j$S\u0014O";
      h[48] = "\u007fb\b'Byr1\u001dr<z/'%\u007fAxBaQrQz.2\u0016~\u0000\u0015";
      h[49] = "G =\u0000\u0016\u001aJs(Uh,7UZ\u0001Q\u0011Fg6\f\u0002\u0004\u0013";
      h[50] = "\u0004?\u007f`\u0007=Szh \u007f\u0018z\u0001_\n(\u0016t\u001d\u0018;\u0016bW%coNh@";
      h[51] = "\u0005cD`\u0005\u0017\u0006zZ\u0003P\u0014\u001apXeG5\u0001oXFZ\r\u0004kN\u0003\u0002\u0005\n`\u000fm\u0002T\u0000:5";
      h[52] = "yW\u0002@k+#]\u0017D\rΎF\u0016\u0015Z1/}TG[iU";
      h[53] = ">\u00131Xfy3@$\r\u0018JCk\n)\u0018(:Mj\u001at%iX?";
      h[54] = "\u0002:\u000e#\u001a]\u000fi\u001bvd^R\u007f3P.1\u0005=\u0000r\u000b]Vz\f#d";
      h[55] = "9 (G\u0015h4s=\u0012k^KS3\u001c+_N\u0019uE\u0002iku&\u0002\u000e8\u0004#q\u0012\u0006khp6\u001eW\u0004>'&\u0016\u0004hm`*Gknc}-\u0000\u0017a~ut{\u0001c`{4\u0007\u000e~h\"O";
      h[56] = "ga\u0001afwj2\u00144\u0018Q\u001e\u0011-\u001e\u0018&c?Z#t+0*\u000f";
      h[57] = "H\n\u0000tl\\\u001cR\nc\fHN\u001f1pqA\u0018\u0005X\u007fh\u0017Ec_cj\u001cE\nPz<A#";
      h[58] = "=2jHH?7ceKx\u007f7KgI\u0015y\u001bf{[xnme~\u0006Dd<j}6";
      h[59] = ":I'4*7m\f0tR8eO-~*>gZ<i\u0019>gT:\u0004hgj^/h; f\u000f@>l0n\\,m+<?3{:-bnM0e0'\u0003\t~m?6oZ9anY";
      h[60] = "\u007fym\u0017O;uy/Zr'-p\u0014WM#?a,S\u0003:.\u0000(T\u00139%8,\u001a\n(D<+\n\t#|8e\u0013\u0018B";
      h[61] = "A\u0010\u0013ZT/LC\u0006\u000f*\u0007=f4:}\f&`%f\u0017z\u001b\u0015\n\n\u001a)\u000e@";
      h[62] = "\u001e\u00016ct%\u0014\u0001t.I&B\u0005)sIg\u001b\u0007tr7,D\u001a1\u001fp0O\u0012uqpaEHO";
      h[63] = "!q\u001a{c1,\"\u000f.\u001d\u0011U\u0012>\u0010R\u0007U\u0019}z$: 6\u0011ww/u";
      h[64] = "ZFs'\b\u007f\\\u0015%ug'\\\n\u0015q\u0003;Wvq&\u000e+U\u001a\"a\u0002z:";
      h[65] = ";~\ncL\u00006-\u001f62\u0003k;\"%_\u0001`GWa[\u0001i+\u0004&WP\u0006";
      h[66] = "\u0019i\u0011V\u001e?\u0014:\u0004\u0003`\u0016m\u001f;,<\u001a$mO\r\\-H`\u001c\u0018\t";
      h[67] = "\\\u0001FnvZVPImF\u0002\\ZCl&f\u000b\u0002E})\nXEI,F";
      h[68] = "\u000f~@7PpX;Ww(w6:EyHoY5\u001fl\u0013\u001e\bfYgYq\u0007<L<(";
      h[69] = "W }5@c]qr6p$Ftm7\u000b\u0000[awK\u001dbPc'w\u00173_`\u0017{\u001e8\u0006g,9L9^\u001d";
      h[70] = "H*`n\u000bw\u001fow.sv\u001c,H$\u001au\u0010=a\")V;P82\u001fw\u000b4nn\u000f#qik4\u0019#\u001fi:>C\u0019Mof%\u0012!I!\u007f4s#O9j1\u001fp\b5;^";
      h[71] = "(Pi*\u0005?%\u0003|\u007f{\u001cO _\u0016FjrUpzK9g\u0000";
      h[72] = "\u0007P2s\u001d~\u0001\u0003d!r+\n\u000bm \u001fG\n]`2B{\u0000\fo1r'WX5#K!\u0004\u000egL";
      h[73] = ">*UW\u0004\u0007jr_@d\u0004(?dS\u0019\u001an%\r\\\u0000L3C\n@\u0002G3*\u0005YT\u001aU-\u0019[_\u001a<\"\u0000\r\u0002|";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(1609842961756679L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1609842961756679L, 0L);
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
               var23 = b(1609842961756679L, 0L);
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
         if (var8 != 'W' && var8 != 197 && var8 != 225 && var8 != 'O') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 220) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'W') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/utils/ColorUtils" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
