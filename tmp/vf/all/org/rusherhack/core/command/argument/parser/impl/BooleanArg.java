package org.rusherhack.core.command.argument.parser.impl;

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
import org.rusherhack.client.impl.C_78E698;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.local.LocalAccess;

public final class BooleanArg implements IArg<Boolean> {
   public static final String[] TRUE_ALIASES;
   public static final String[] FALSE_ALIASES;
   private static final long a = C_D10D50.a(-3331737754823190906L, -6256110755119639811L, MethodHandles.lookup().lookupClass()).a(194360872914767L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final Object[] h = new Object[30];
   private static final String[] i = new String[30];

   public Boolean parse(CommandProcessingSink param1, String param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a J
      // 003: ldc2_w 86856323032734
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w 8514407948078992122
      // 00e: lload 3
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/core/command/argument/parser/impl/StringCapturerArg.ȷ ()I
      // 014: ldc2_w 8514861576511370823
      // 017: lload 3
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.TRUE_ALIASES [Ljava/lang/String;
      // 01d: dup
      // 01e: astore 1
      // 01f: arraylength
      // 020: istore 7
      // 022: istore 5
      // 024: bipush 3
      // 025: bipush 2
      // 026: ishr
      // 027: bipush 1
      // 028: dup
      // 029: pop2
      // 02a: dup
      // 02b: istore 0
      // 02c: iload 7
      // 02e: if_icmpge 0a4
      // 031: aload 1
      // 032: iload 0
      // 033: aaload
      // 034: dup
      // 035: pop
      // 036: aload 2
      // 037: ldc2_w 8514560337857807599
      // 03a: lload 3
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast java/lang/String
      // 040: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 043: iload 5
      // 045: ifne 0b8
      // 048: goto 058
      // 04b: ldc2_w 8514779079732228476
      // 04e: lload 3
      // 04f: pop2
      // 050: pop2
      // 051: checkcast net/minecraft/class_151
      // 054: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 057: athrow
      // 058: iload 5
      // 05a: ifne 0a1
      // 05d: goto 06d
      // 060: ldc2_w 8514779079732228476
      // 063: lload 3
      // 064: pop2
      // 065: pop2
      // 066: checkcast net/minecraft/class_151
      // 069: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06c: athrow
      // 06d: ifeq 09d
      // 070: goto 080
      // 073: ldc2_w 8514779079732228476
      // 076: lload 3
      // 077: pop2
      // 078: pop2
      // 079: checkcast net/minecraft/class_151
      // 07c: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07f: athrow
      // 080: bipush 2
      // 081: bipush 3
      // 082: ixor
      // 083: dup
      // 084: dup
      // 085: pop2
      // 086: ldc2_w 8514376745075197742
      // 089: lload 3
      // 08a: pop2
      // 08b: pop2
      // 08c: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 08f: areturn
      // 090: ldc2_w 8514779079732228476
      // 093: lload 3
      // 094: pop2
      // 095: pop2
      // 096: checkcast net/minecraft/class_151
      // 099: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09c: athrow
      // 09d: iinc 0 1
      // 0a0: iload 0
      // 0a1: goto 02c
      // 0a4: ldc2_w 8514326734517994845
      // 0a7: lload 3
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getstatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.FALSE_ALIASES [Ljava/lang/String;
      // 0ad: dup
      // 0ae: astore 1
      // 0af: arraylength
      // 0b0: istore 7
      // 0b2: bipush 2
      // 0b3: bipush 5
      // 0b4: iand
      // 0b5: bipush 1
      // 0b6: dup
      // 0b7: pop2
      // 0b8: dup
      // 0b9: istore 0
      // 0ba: iload 7
      // 0bc: if_icmpge 11d
      // 0bf: aload 1
      // 0c0: iload 0
      // 0c1: aaload
      // 0c2: dup
      // 0c3: pop
      // 0c4: aload 2
      // 0c5: ldc2_w 8514560337857807599
      // 0c8: lload 3
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast java/lang/String
      // 0ce: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0d1: iload 5
      // 0d3: ifne 11a
      // 0d6: goto 0e6
      // 0d9: ldc2_w 8514779079732228476
      // 0dc: lload 3
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast net/minecraft/class_151
      // 0e2: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e5: athrow
      // 0e6: ifeq 116
      // 0e9: goto 0f9
      // 0ec: ldc2_w 8514779079732228476
      // 0ef: lload 3
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: checkcast net/minecraft/class_151
      // 0f5: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f8: athrow
      // 0f9: bipush 5
      // 0fa: bipush 3
      // 0fb: ishr
      // 0fc: bipush 1
      // 0fd: dup
      // 0fe: pop2
      // 0ff: ldc2_w 8514376745075197742
      // 102: lload 3
      // 103: pop2
      // 104: pop2
      // 105: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 108: areturn
      // 109: ldc2_w 8514779079732228476
      // 10c: lload 3
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: iinc 0 1
      // 119: iload 0
      // 11a: goto 0ba
      // 11d: new org/rusherhack/core/command/exceptions/ArgumentException
      // 120: dup
      // 121: aload 2
      // 122: sipush 21690
      // 125: ldc2_w 5209320728952629857
      // 128: lload 3
      // 129: lxor
      // 12a: pop2
      // 12b: pop
      // 12c: ldc "Invalid boolean: "
      // 12e: swap
      // 12f: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 134: invokespecial org/rusherhack/core/command/exceptions/ArgumentException.<init> (Ljava/lang/String;)V
      // 137: athrow
   }

   static {
      long var20 = a ^ 133559866168166L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[11];
      int var16 = 0;
      String var15 = "Á`\u0087:>w&A÷ªå \u00106\u000fð(oN\u000fµ¤k$x\u001a\u0098ÛK\u0004ÃÒðz\r }\u000eï¨\u001c\u00ad\u00ad\u0086\u0081=÷n\u001bôÊîÛ\f`y\u0086\u0010\u0086½Ê¨@_£×îôd\\û\u001aÍw\u0010IbrÌ \u001cïØÑ\u008b\u009e7¥º\u001e¦\u0018¬v\u009c\u00ad\u0090\u0002ñ\u0006U6ùr9Ãºí\u009füh\"¦ê-\b\u0010.ÃB\\\u0014«Ìõ9\u0005TèÛ\\[º\u0010\u0019_\u0090\\=ê\u0010\u009b\u0012T\u009c¬ Hý\u009c\u0010Ú=\u0018\u0090\u00982ñlv\u0086 æQ0J~\u0010Ð®þ~Å>cè±\u009b[\u0017æ¦}z";
      int var17 = "Á`\u0087:>w&A÷ªå \u00106\u000fð(oN\u000fµ¤k$x\u001a\u0098ÛK\u0004ÃÒðz\r }\u000eï¨\u001c\u00ad\u00ad\u0086\u0081=÷n\u001bôÊîÛ\f`y\u0086\u0010\u0086½Ê¨@_£×îôd\\û\u001aÍw\u0010IbrÌ \u001cïØÑ\u008b\u009e7¥º\u001e¦\u0018¬v\u009c\u00ad\u0090\u0002ñ\u0006U6ùr9Ãºí\u009füh\"¦ê-\b\u0010.ÃB\\\u0014«Ìõ9\u0005TèÛ\\[º\u0010\u0019_\u0090\\=ê\u0010\u009b\u0012T\u009c¬ Hý\u009c\u0010Ú=\u0018\u0090\u00982ñlv\u0086 æQ0J~\u0010Ð®þ~Å>cè±\u009b[\u0017æ¦}z"
         .length();
      char var14 = 16;
      int var23 = -1;

      label47:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var37;
                  if ((var23 += var14) >= var17) {
                     c = var18;
                     d = new String[11];
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)((int)(var20 << var2 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "ØX\u000f\u000béjït+'\nGè·wþ";
                     int var6 = "ØX\u000f\u000béjït+'\nGè·wþ".length();
                     byte var3 = 0;

                     do {
                        var10001 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var10001, var3).getBytes("ISO-8859-1");
                        var10001 = var4++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte[] var10 = var1.doFinal(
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
                        byte var50 = -1;
                        var0[var10001] = var10004;
                     } while (var3 < var6);

                     int var27 = (int)var0[1];
                     boolean var41 = true;
                     String[] var28 = new String[var27];
                     boolean var42 = true;
                     int var43 = 3 & 4;
                     int var61 = 1;
                     short var51 = 12271;
                     long var62 = 4353026695470408910L ^ var20;
                     long var63 = -8947771465440568109L;
                     var28[var43] = C_78E698.ġ("!u b");
                     int var44 = 3 >> 1;
                     var61 = 3 >> 1;
                     short var52 = 3326;
                     long var65 = 8035720360533116889L ^ var20;
                     long var66 = -8948582673329358239L;
                     var28[var44] = "on";
                     int var67 = 1;
                     short var53 = 13162;
                     long var68 = 4533307896664619073L ^ var20;
                     long var69 = -8947771465440568109L;
                     var28[2] = C_78E698.ġ("0i4e9b");
                     var67 = (boolean)1;
                     short var54 = 9234;
                     long var71 = 6209605267142668086L ^ var20;
                     long var72 = -8948582673329358239L;
                     var28[3] = "enabled";
                     var67 = (boolean)1;
                     long var74 = -8947771465440568109L;
                     var28[4] = C_78E698.ġ("6");
                     var67 = (boolean)1;
                     short var55 = 11033;
                     long var76 = 5767406647642218556L ^ var20;
                     long var77 = -8948582673329358239L;
                     var28[5] = "yes";
                     TRUE_ALIASES = var28;
                     int var29 = (int)var0[0];
                     boolean var45 = true;
                     String[] var30 = new String[var29];
                     boolean var46 = true;
                     int var47 = 3 ^ 3;
                     var67 = (boolean)1;
                     short var56 = 17285;
                     long var79 = 3702631842373011631L ^ var20;
                     long var80 = -8947771465440568109L;
                     var30[var47] = C_78E698.ġ("a4k&b");
                     int var48 = 2 ^ 3;
                     var67 = 2 ^ 3;
                     short var57 = 19910;
                     long var82 = 7075587383642588902L ^ var20;
                     long var83 = -8948582673329358239L;
                     var30[var48] = "off";
                     boolean var84 = true;
                     short var58 = 3744;
                     long var85 = 2784729527230973320L ^ var20;
                     long var86 = -8947771465440568109L;
                     var30[2] = C_78E698.ġ("c<t4e9b");
                     var84 = true;
                     short var59 = 21804;
                     long var88 = 2274142792608718346L ^ var20;
                     long var89 = -8948582673329358239L;
                     var30[3] = "disabled";
                     var84 = true;
                     long var91 = -8947771465440568109L;
                     var30[4] = C_78E698.ġ("7");
                     var84 = true;
                     short var60 = 25073;
                     long var93 = 7870183695547214547L ^ var20;
                     long var94 = -8948582673329358239L;
                     var30[5] = "no";
                     FALSE_ALIASES = var30;
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label47;
                  }

                  var15 = "\u0011g\u0007zñðå}\u0080£-\u0084\u0001¡×A\u0010f.½\u0013\u009b\t²\u008dªùF®É?ºâ";
                  var17 = "\u0011g\u0007zñðå}\u0080£-\u0084\u0001¡×A\u0010f.½\u0013\u009b\t²\u008dªùF®É?ºâ".length();
                  var14 = 16;
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var10001 = 0;
         }
      }
   }

   @Override
   public List<String> getSuggestions(CommandProcessingSink param1, CommandData$ArgumentData param2, String param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a J
      // 003: ldc2_w 44909437349722
      // 006: lxor
      // 007: lstore 4
      // 009: aload 0
      // 00a: astore 8
      // 00c: new java/util/ArrayList
      // 00f: dup
      // 010: invokespecial java/util/ArrayList.<init> ()V
      // 013: astore 1
      // 014: ldc2_w -5305364907408578
      // 017: lload 4
      // 019: pop2
      // 01a: pop2
      // 01b: invokestatic org/rusherhack/core/command/argument/parser/impl/StringCapturerArg.ȷ ()I
      // 01e: ldc2_w -4860546291744893
      // 021: lload 4
      // 023: pop2
      // 024: pop2
      // 025: getstatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.TRUE_ALIASES [Ljava/lang/String;
      // 028: dup
      // 029: astore 2
      // 02a: arraylength
      // 02b: istore 7
      // 02d: istore 6
      // 02f: bipush 2
      // 030: bipush 5
      // 031: iand
      // 032: bipush 1
      // 033: dup
      // 034: pop2
      // 035: dup
      // 036: istore 0
      // 037: iload 7
      // 039: if_icmpge 0d1
      // 03c: aload 2
      // 03d: iload 0
      // 03e: aaload
      // 03f: dup
      // 040: astore 9
      // 042: ldc2_w -5017579199866765
      // 045: lload 4
      // 047: pop2
      // 048: pop2
      // 049: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 04c: aload 3
      // 04d: ldc2_w -5017579199866765
      // 050: lload 4
      // 052: pop2
      // 053: pop2
      // 054: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 057: ldc2_w -4721391512818212
      // 05a: lload 4
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast java/lang/String
      // 061: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 064: iload 6
      // 066: ifne 0e6
      // 069: iload 6
      // 06b: ifne 0ce
      // 06e: goto 07f
      // 071: ldc2_w -4797911471392584
      // 074: lload 4
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: ifeq 0b9
      // 082: goto 093
      // 085: ldc2_w -4797911471392584
      // 088: lload 4
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: aload 1
      // 094: aload 9
      // 096: ldc2_w -5602494853380480
      // 099: lload 4
      // 09b: pop2
      // 09c: pop2
      // 09d: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0a2: pop
      // 0a3: iload 6
      // 0a5: ifeq 0d1
      // 0a8: goto 0b9
      // 0ab: ldc2_w -4797911471392584
      // 0ae: lload 4
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast net/minecraft/class_151
      // 0b5: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b8: athrow
      // 0b9: iinc 0 1
      // 0bc: iload 0
      // 0bd: goto 0ce
      // 0c0: ldc2_w -4797911471392584
      // 0c3: lload 4
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast net/minecraft/class_151
      // 0ca: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cd: athrow
      // 0ce: goto 037
      // 0d1: ldc2_w -5469883588014951
      // 0d4: lload 4
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: getstatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.FALSE_ALIASES [Ljava/lang/String;
      // 0db: dup
      // 0dc: astore 2
      // 0dd: arraylength
      // 0de: istore 7
      // 0e0: bipush 3
      // 0e1: bipush 3
      // 0e2: ixor
      // 0e3: bipush 1
      // 0e4: dup
      // 0e5: pop2
      // 0e6: dup
      // 0e7: istore 0
      // 0e8: iload 7
      // 0ea: if_icmpge 155
      // 0ed: aload 2
      // 0ee: iload 0
      // 0ef: aaload
      // 0f0: dup
      // 0f1: astore 9
      // 0f3: ldc2_w -5017579199866765
      // 0f6: lload 4
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 0fd: aload 3
      // 0fe: ldc2_w -5017579199866765
      // 101: lload 4
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 108: ldc2_w -4721391512818212
      // 10b: lload 4
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast java/lang/String
      // 112: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 115: iload 6
      // 117: ifne 152
      // 11a: ifeq 14e
      // 11d: goto 12e
      // 120: ldc2_w -4797911471392584
      // 123: lload 4
      // 125: pop2
      // 126: pop2
      // 127: checkcast net/minecraft/class_151
      // 12a: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12d: athrow
      // 12e: aload 1
      // 12f: dup
      // 130: aload 9
      // 132: ldc2_w -5602494853380480
      // 135: lload 4
      // 137: pop2
      // 138: pop2
      // 139: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 13e: pop
      // 13f: areturn
      // 140: ldc2_w -4797911471392584
      // 143: lload 4
      // 145: pop2
      // 146: pop2
      // 147: checkcast net/minecraft/class_151
      // 14a: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14d: athrow
      // 14e: iinc 0 1
      // 151: iload 0
      // 152: goto 0e8
      // 155: aload 1
      // 156: ldc2_w -5397303018582987
      // 159: lload 4
      // 15b: pop2
      // 15c: pop2
      // 15d: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 160: ifne 183
      // 163: iinc 6 1
      // 166: iload 6
      // 168: ldc2_w -5095423280688063
      // 16b: lload 4
      // 16d: pop2
      // 16e: pop2
      // 16f: invokestatic org/rusherhack/core/command/argument/parser/impl/StringCapturerArg.Ո (I)V
      // 172: goto 183
      // 175: ldc2_w -4797911471392584
      // 178: lload 4
      // 17a: pop2
      // 17b: pop2
      // 17c: checkcast net/minecraft/class_151
      // 17f: invokestatic org/rusherhack/core/command/argument/parser/impl/BooleanArg.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 182: athrow
      // 183: areturn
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18678;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/BooleanArg", var10);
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
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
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
         throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/BooleanArg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 9;
               case 1 -> 63;
               case 2 -> 19;
               case 3 -> 35;
               case 4 -> 32;
               case 5 -> 51;
               case 6 -> 25;
               case 7 -> 52;
               case 8 -> 31;
               case 9 -> 4;
               case 10 -> 49;
               case 11 -> 47;
               case 12 -> 41;
               case 13 -> 3;
               case 14 -> 50;
               case 15 -> 55;
               case 16 -> 26;
               case 17 -> 58;
               case 18 -> 21;
               case 19 -> 5;
               case 20 -> 62;
               case 21 -> 16;
               case 22 -> 1;
               case 23 -> 53;
               case 24 -> 57;
               case 25 -> 28;
               case 26 -> 34;
               case 27 -> 12;
               case 28 -> 61;
               case 29 -> 48;
               case 30 -> 14;
               case 31 -> 8;
               case 32 -> 60;
               case 33 -> 46;
               case 34 -> 7;
               case 35 -> 11;
               case 36 -> 56;
               case 37 -> 22;
               case 38 -> 18;
               case 39 -> 42;
               case 40 -> 54;
               case 41 -> 29;
               case 42 -> 23;
               case 43 -> 20;
               case 44 -> 10;
               case 45 -> 24;
               case 46 -> 45;
               case 47 -> 30;
               case 48 -> 39;
               case 49 -> 40;
               case 50 -> 43;
               case 51 -> 17;
               case 52 -> 6;
               case 53 -> 15;
               case 54 -> 38;
               case 55 -> 36;
               case 56 -> 37;
               case 57 -> 59;
               case 58 -> 33;
               case 59 -> 13;
               case 60 -> 2;
               case 61 -> 27;
               case 62 -> 44;
               default -> 0;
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
      h[0] = "\"\u000f?\u000bZ!>\u0015=W@5.\u0016vFD=(\u0013,\u000bI$$S-QA8>S\u0011QM9\u0018\t1I[";
      h[1] = "'s[6t<,|Jy\t$?{C0";
      h[2] = "\u007f\u001a;D0Wc\u00009\u0018*Cs\u0003r\t.Ku\u0006(D+O`\u0004rĖ";
      h[3] = "(8C/<z4\"As&n$!\nb!}\"dGn#b&$@//} ?Id {i:Es=j5dMl>ci\bKn\"j&$es)";
      h[4] = "e\u0005\u000fA \ry\u001f\r\u001d:\u0019i\u001cF\f=\noY\u000b\u0000?\u0015k\u0019\fA\"\ne\u0014\r\u001c!\u0011d\u0010F,=\u0015g\u0016\u0006\u000b\u0002\ne\u0014\r\u001c!\u0011d\u0010;\u0006<\u0013";
      h[5] = "Ue\u00194g\t^j\b{\u000b\nPh\n4'";
      h[6] = "U\ra\u0003^\u0018K\u0005{L<\u0004L\u0018";
      h[7] = "\f\u001fqF\u0013E\u0007\u0010`\trK\f\u001bdS";
      h[8] = boolean.class;
      i[8] = "java/lang/Boolean";
      h[9] = "k4y\u0017\u0018hw.{K\u0002|g-0Z\u0005oahm\\\u001eim(y\u00179xp2wW\r";
      h[10] = "\u001fQe\u0017O'jqn\u0018^h\u0017i}\u001fW!\u007f";
      h[11] = "\u000f\u0002:|k2\u0013\u00188 q&\u0003\u001bs1v5\u0005^>=t*\u0001\u001e9|x5\u0007\u000507w3N\u0000< j\"\u0012^4?i+N#) p)\u00073<\"m2\u0012\u0015/\u0013k ";
      h[12] = int.class;
      i[12] = "java/lang/Integer";
      h[13] = void.class;
      i[13] = "java/lang/Void";
      h[14] = "b~\u0001x!Nb~\u0016$-Ax5\u0016:-T\u007fDDc}";
      h[15] = "\u007fP2J^\u0007\np9EOHwh*BF\u0001\u001f";
      h[16] = "[\u0018\u0015\u0007\\\\QE\u001cxN$\u0002\u0019\u000fA\u001cT\nG\u000bBb\u001d\u0006[I\u0006\u0012\u0015X_Jx";
      h[17] = "ryZ\u00008T<zV\fJY\"v&Tv\u000b>$XV$Uq\u001a\u0018S.\n\"*LR%QN";
      h[18] = "RH\u001c}\u007fQ\nZ]xAϬl\t\u001f%{[\\]\u001e. 7";
      h[19] = "piJ_\u0010\u0003pfBOn7\u0003Apn90\u000eDbx#\"JlE\u0019\t\u001ar>Y[\u0016";
      h[20] = "7,@\u0012^j3-\u001d\u0001;%bs]\u0012|5\u000b)\u001a\u001b\u00017;}\u001b\u0010Z[7,@\u0012^j3-\u001d\u0001;";
      h[21] = "\u0011XSw\u001c\"H\u0004\u001allɶ!PP6\u000e+@\fQ2VI";
      h[22] = "qX\u00017(A(\u0004H,XժAP\u0002v:H \f\u0003rb*pY\u0014<gS'\u0011\u0004/X";
      h[23] = "\u001ds,oHd\u0015-(l6y]3:2MUK(4,[_M5>V\u000f)[w-&\u0007w_tSh\fp\u001e\"c<\r{EN";
      h[24] = "\u0001K\u0017O*\t\u0001D\u001f_T\u000bR]\r^THQ\u001c\u000b\u000b6\u001fX[\u001a3mND\u001e\bCe\u0010@\u001dv\u000fo\u0013VBG\u000bnNE'";
      h[25] = "m9\u0005GCyeg\u0001D=u3@\u001d\u0001Ps\u001fm\u0001\u0013=0i{C\u0000M87\u007f@~";
      h[26] = "i\u0012\u001a \nLi\u001d\u00120t_S\u0017C'\u0018\\2B\u00127M6:F\u00000\u001eWo\u0017\u0010et";
      h[27] = "O\u0011\u0005B\u0007.O\u001e\rRy\b/ )i0\u001044?s\"T\u001c\u0013^Y\u001alN\u000f\u001cF";
      h[28] = "uQ-\u0011m4p\u0014>\u000b\u0002ŲOP\u007f\u000e;%?X!\n8[vT=H|+~\n9K\u0002";
      h[29] = "{I\u001a3b\\s\u0017\u001e0\u001cW>\u001d\u001fvgs#\b\u0005\n%\u0011=M\u001bz-O9Ne4&Hx\u0018U`'C#t";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(519391564493263L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(519391564493263L, 0L);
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
               var23 = f(519391564493263L, 0L);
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
         if (var8 != 239 && var8 != 254 && var8 != 'L' && var8 != 'e') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'c') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 239) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 254) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'L') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/command/argument/parser/impl/BooleanArg" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
