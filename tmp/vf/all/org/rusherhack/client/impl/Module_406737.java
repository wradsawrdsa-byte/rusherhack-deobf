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
import org.rusherhack.client.C_50E836;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_406737 extends ToggleableModule {
   private final EnumSetting<Enum_80EF62> È;
   private static final long a = C_D10D50.a(-6077820169151797863L, -6603630737808122585L, MethodHandles.lookup().lookupClass()).a(265902354848787L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[52];
   private static final String[] g = new String[52];

   public Module_406737() {
      long var1 = a ^ 132504681313027L;
      int var10001 = 2 ^ 3;
      short var10004 = 21489;
      long var10005 = 5443987434273308408L ^ var1;
      short var6 = 16366;
      long var10006 = 7917988584998736612L ^ var1;
      String var7 = C_50E836.ˤ("Removes the levitation effect");
      var10006 = -8758800969137919949L;
      super("AntiLevitation", var7, ModuleCategory.PLAYER);
      short var8 = 27211;
      var10006 = 2763351504545007427L ^ var1;
      var10006 = -8758921362174277523L;
      short var14 = 16926;
      long var10007 = 6911878727261810453L ^ var1;
      var10007 = -8757400627763334464L;
      String var15 = C_50E836.ˤ("<enc:2fc6e673>");
      var10007 = -8758592368572736865L;
      this.È = new EnumSetting<>("AntiLevitation", var15, Enum_80EF62.REMOVE);
      int var10003 = 1;
      Setting[] var3 = new Setting[var10001];
      var10003 = (boolean)1;
      var10003 = 5 >> 3;
      boolean var9 = true;
      var10005 = -8759382589297843578L;
      var3[var10003] = this.È;
      d<"ù">(this, var3, -8758469957938001267L, var1);
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 86986003338512L;
      long var10001 = 2333810666378921109L;
      var10001 = 2337070610286059986L;
      return this.È.getDisplayValue();
   }

   @Subscribe
   private void ǎ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_406737.a J
      // 003: ldc2_w 95819428957924
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -316453225095323338
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.Ō ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w -319731359760857041
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w -316599770897256113
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 029: ldc2_w -318103230342736237
      // 02c: lload 2
      // 02d: pop2
      // 02e: pop2
      // 02f: getstatic net/minecraft/class_1294.field_5902 Lnet/minecraft/class_6880;
      // 032: ldc2_w -319579869621285768
      // 035: lload 2
      // 036: pop2
      // 037: pop2
      // 038: checkcast net/minecraft/class_6880
      // 03b: invokevirtual net/minecraft/class_1309.method_6059 (Lnet/minecraft/class_6880;)Z
      // 03e: iload 4
      // 040: ifne 085
      // 043: ifeq 29b
      // 046: goto 056
      // 049: ldc2_w -316417039243995705
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast net/minecraft/class_151
      // 052: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 055: athrow
      // 056: aload 1
      // 057: ldc2_w -317710107509366943
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: getfield org/rusherhack/client/impl/Module_406737.È Lorg/rusherhack/core/setting/EnumSetting;
      // 060: ldc2_w -316586169456154833
      // 063: lload 2
      // 064: pop2
      // 065: pop2
      // 066: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 069: checkcast org/rusherhack/client/impl/Enum_80EF62
      // 06c: ldc2_w -317855448525295759
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual java/lang/Enum.ordinal ()I
      // 075: goto 085
      // 078: ldc2_w -316417039243995705
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: lookupswitch 534 2 0 27 1 85
      // 0a0: ldc2_w -319731359760857041
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a9: bipush 0
      // 0aa: ifne 0a9
      // 0ad: ldc2_w -316599770897256113
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b6: ldc2_w -318103230342736237
      // 0b9: lload 2
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: getstatic net/minecraft/class_1294.field_5902 Lnet/minecraft/class_6880;
      // 0bf: ldc2_w -318188241368421434
      // 0c2: lload 2
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast net/minecraft/class_6880
      // 0c8: invokevirtual net/minecraft/class_1309.method_6016 (Lnet/minecraft/class_6880;)Z
      // 0cb: pop
      // 0cc: return
      // 0cd: ldc2_w -316417039243995705
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast net/minecraft/class_151
      // 0d6: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d9: athrow
      // 0da: ldc2_w -319731359760857041
      // 0dd: lload 2
      // 0de: pop2
      // 0df: pop2
      // 0e0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e3: ldc2_w -316599770897256113
      // 0e6: lload 2
      // 0e7: pop2
      // 0e8: pop2
      // 0e9: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0ec: ldc2_w -319509411377096373
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual net/minecraft/class_1657.method_31549 ()Lnet/minecraft/class_1656;
      // 0f5: bipush 3
      // 0f6: bipush 3
      // 0f7: ixor
      // 0f8: bipush 1
      // 0f9: dup
      // 0fa: pop2
      // 0fb: ldc2_w -318558618489014349
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: putfield net/minecraft/class_1656.field_7479 Z
      // 104: dconst_0
      // 105: dstore 5
      // 107: ldc2_w -319731359760857041
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 110: ldc2_w -317725193700055913
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 119: ldc2_w -318029465371290557
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: getfield net/minecraft/class_315.field_1903 Lnet/minecraft/class_304;
      // 122: ldc2_w -317919289760647224
      // 125: lload 2
      // 126: pop2
      // 127: pop2
      // 128: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 12b: iload 4
      // 12d: ifne 1e2
      // 130: ifeq 199
      // 133: goto 143
      // 136: ldc2_w -316417039243995705
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast net/minecraft/class_151
      // 13f: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 142: athrow
      // 143: ldc2_w -319731359760857041
      // 146: lload 2
      // 147: pop2
      // 148: pop2
      // 149: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 14c: ldc2_w -317725193700055913
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 155: ldc2_w -317562803345478608
      // 158: lload 2
      // 159: pop2
      // 15a: pop2
      // 15b: getfield net/minecraft/class_315.field_1832 Lnet/minecraft/class_304;
      // 15e: ldc2_w -317919289760647224
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 167: iload 4
      // 169: ifne 1e2
      // 16c: goto 17c
      // 16f: ldc2_w -316417039243995705
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: checkcast net/minecraft/class_151
      // 178: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17b: athrow
      // 17c: ifne 199
      // 17f: goto 18f
      // 182: ldc2_w -316417039243995705
      // 185: lload 2
      // 186: pop2
      // 187: pop2
      // 188: checkcast net/minecraft/class_151
      // 18b: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 18e: athrow
      // 18f: ldc2_w 0.1
      // 192: dstore 5
      // 194: iload 4
      // 196: ifeq 236
      // 199: ldc2_w -319731359760857041
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a2: iload 4
      // 1a4: ifne 23f
      // 1a7: goto 1b7
      // 1aa: ldc2_w -316417039243995705
      // 1ad: lload 2
      // 1ae: pop2
      // 1af: pop2
      // 1b0: checkcast net/minecraft/class_151
      // 1b3: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1b6: athrow
      // 1b7: ldc2_w -317725193700055913
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 1c0: ldc2_w -317562803345478608
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: getfield net/minecraft/class_315.field_1832 Lnet/minecraft/class_304;
      // 1c9: ldc2_w -317919289760647224
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 1d2: goto 1e2
      // 1d5: ldc2_w -316417039243995705
      // 1d8: lload 2
      // 1d9: pop2
      // 1da: pop2
      // 1db: checkcast net/minecraft/class_151
      // 1de: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e1: athrow
      // 1e2: ifeq 236
      // 1e5: ldc2_w -319731359760857041
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ee: iload 4
      // 1f0: ifne 23f
      // 1f3: goto 203
      // 1f6: ldc2_w -316417039243995705
      // 1f9: lload 2
      // 1fa: pop2
      // 1fb: pop2
      // 1fc: checkcast net/minecraft/class_151
      // 1ff: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 202: athrow
      // 203: ldc2_w -317725193700055913
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 20c: ldc2_w -318029465371290557
      // 20f: lload 2
      // 210: pop2
      // 211: pop2
      // 212: getfield net/minecraft/class_315.field_1903 Lnet/minecraft/class_304;
      // 215: ldc2_w -317919289760647224
      // 218: lload 2
      // 219: pop2
      // 21a: pop2
      // 21b: invokevirtual net/minecraft/class_304.method_1434 ()Z
      // 21e: ifne 236
      // 221: goto 231
      // 224: ldc2_w -316417039243995705
      // 227: lload 2
      // 228: pop2
      // 229: pop2
      // 22a: checkcast net/minecraft/class_151
      // 22d: invokestatic org/rusherhack/client/impl/Module_406737.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 230: athrow
      // 231: ldc2_w -0.15
      // 234: dstore 5
      // 236: ldc2_w -319731359760857041
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 23f: ldc2_w -316599770897256113
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 248: ldc2_w -319731359760857041
      // 24b: lload 2
      // 24c: pop2
      // 24d: pop2
      // 24e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 251: ldc2_w -316599770897256113
      // 254: lload 2
      // 255: pop2
      // 256: pop2
      // 257: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 25a: ldc2_w -316752128435752080
      // 25d: lload 2
      // 25e: pop2
      // 25f: pop2
      // 260: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 263: ldc2_w -317932350183973076
      // 266: lload 2
      // 267: pop2
      // 268: pop2
      // 269: getfield net/minecraft/class_243.field_1352 D
      // 26c: dload 5
      // 26e: ldc2_w -319731359760857041
      // 271: lload 2
      // 272: pop2
      // 273: pop2
      // 274: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 277: ldc2_w -316599770897256113
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 280: ldc2_w -316752128435752080
      // 283: lload 2
      // 284: pop2
      // 285: pop2
      // 286: invokevirtual net/minecraft/class_1297.method_18798 ()Lnet/minecraft/class_243;
      // 289: ldc2_w -318392625109731398
      // 28c: lload 2
      // 28d: pop2
      // 28e: pop2
      // 28f: getfield net/minecraft/class_243.field_1350 D
      // 292: ldc2_w -317626727958504387
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: invokevirtual net/minecraft/class_1297.method_18800 (DDD)V
      // 29b: return
   }

   static {
      b();
      long var0 = a ^ 129527978097761L;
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
      String var6 = "æç\u0080r0÷7kÂë\u0004iûhÛÚ\u0018øùT\u0005©Qk\u0004\b¿lßK¼~.Z\u0098¤¢Ô\u0012Ê\u0097";
      int var8 = "æç\u0080r0÷7kÂë\u0004iûhÛÚ\u0018øùT\u0005©Qk\u0004\b¿lßK¼~.Z\u0098¤¢Ô\u0012Ê\u0097".length();
      char var5 = 16;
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

                  var6 = "^ß\u001a\u0084\u0001 d-¡ñi^\u0007,Û\u009eá^\u0093Û\u0007N\u0005H÷\u0094\u0017ßy»C\rjÄ!E1¨\u008e\u001dÞ®\u0087m¬,Ä\u009a@ifýgãâÍj\bc\u0085ägIOmû3\u0002~À\u00ad×½\u001b×ÄlZ¶[\u001d\u0097+ìmTE\u008c2\u0011ËHñáa\u000f\u009f\u001fÌ>\u0007)t¦0º\u0018¤Á\u001c\u0003ÂG";
                  var8 = "^ß\u001a\u0084\u0001 d-¡ñi^\u0007,Û\u009eá^\u0093Û\u0007N\u0005H÷\u0094\u0017ßy»C\rjÄ!E1¨\u008e\u001dÞ®\u0087m¬,Ä\u009a@ifýgãâÍj\bc\u0085ägIOmû3\u0002~À\u00ad×½\u001b×ÄlZ¶[\u001d\u0097+ìmTE\u008c2\u0011ËHñáa\u000f\u009f\u001fÌ>\u0007)t¦0º\u0018¤Á\u001c\u0003ÂG"
                     .length();
                  var5 = '0';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11123;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_406737", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_406737" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 7;
               case 1 -> 44;
               case 2 -> 29;
               case 3 -> 41;
               case 4 -> 33;
               case 5 -> 17;
               case 6 -> 42;
               case 7 -> 50;
               case 8 -> 15;
               case 9 -> 24;
               case 10 -> 46;
               case 11 -> 37;
               case 12 -> 61;
               case 13 -> 5;
               case 14 -> 56;
               case 15 -> 43;
               case 16 -> 19;
               case 17 -> 62;
               case 18 -> 0;
               case 19 -> 30;
               case 20 -> 32;
               case 21 -> 28;
               case 22 -> 39;
               case 23 -> 54;
               case 24 -> 47;
               case 25 -> 9;
               case 26 -> 21;
               case 27 -> 22;
               case 28 -> 6;
               case 29 -> 51;
               case 30 -> 16;
               case 31 -> 52;
               case 32 -> 55;
               case 33 -> 2;
               case 34 -> 1;
               case 35 -> 59;
               case 36 -> 25;
               case 37 -> 11;
               case 38 -> 26;
               case 39 -> 8;
               case 40 -> 13;
               case 41 -> 53;
               case 42 -> 27;
               case 43 -> 23;
               case 44 -> 45;
               case 45 -> 18;
               case 46 -> 49;
               case 47 -> 38;
               case 48 -> 57;
               case 49 -> 14;
               case 50 -> 63;
               case 51 -> 58;
               case 52 -> 12;
               case 53 -> 31;
               case 54 -> 34;
               case 55 -> 40;
               case 56 -> 3;
               case 57 -> 4;
               case 58 -> 35;
               case 59 -> 20;
               case 60 -> 48;
               case 61 -> 36;
               case 62 -> 10;
               default -> 60;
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
      f[0] = "\\$\b?oS@>\ncuGP=ArrTVx\u001ctiRZ8\b?XHF;<tiRZ8\b";
      f[1] = "\u001e\tmX[)\u0015\u0006|\u0017&1\u0006\u0001u^";
      f[2] = "\\\"\u0007$`\u001a@8\u0005xz\u000eP;Ni~\u0006V>\u0014${\u0002C<Nλ";
      f[3] = "$\u0015\u001b=\\\u001d8\u000f\u0019aF\t(\fRpB\u0001.\t\b=G\u0005;\u000bRƼ";
      f[4] = "q\u0015Ie6qm\u000fK9,e}\f\u0000((m{\tZe%twIH.%pk\u0015Ke)kz\u0012B.jIq\u0003['!";
      f[5] = ")~E<]2\u0000GY&_n\u001aSI%\u0014\u007f\u001d@O`Iy\u0006FC ]2!W^:Sr\u0015\t";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = "g\u001c$\u000fx:{\u0006&Sb.k\u0005mBf&m\u00007\u000fώ";
      f[8] = "=A\u0005+\u0016\r![\u0007w\f\u00191XLf\b\u00117]\u0016+\u0005\b;\u001d\u0017q\r\u0014!\u001d\rg\u000e\u001d1G\u0011+7\u001b \\\u000ei\u0006\u0019 ";
      f[9] = "w\u0001\rr6+k\u001b\u000f.,?{\u0018D?(7}\u001d\u001er%.q]\f9%*m\u0001\u000fr)1|\u0006\u00069j\u0013w\u0017\u001f0!\u001dy\u0007\u000f;+,a";
      f[10] = "7\u0001\u0019\u0005jg7\u0001\u000eYfh-J\u000eGf}*;Z\u001f1";
      f[11] = "#I-\b0\u001c#I:T<\u00139\u0002:J<\u0006>sk\u0012n";
      f[12] = "\rFT%OS\rFCyC\\\u0017\rCgCI\u0010|\u00163\u001a\n";
      f[13] = boolean.class;
      g[13] = "java/lang/Boolean";
      f[14] = "`uhqs\u0018`u\u007f-\u007f\u0017z>\u007f3\u007f\u0002}O-m'E";
      f[15] = "a:q\u0006h\u0000a:fZd\u000f{qfDd\u001a|\u00006\u00190";
      f[16] = "z\u0006^;J7z\u0006IgF8`MIyF-g<\u0019%\u0013";
      f[17] = double.class;
      g[17] = "java/lang/Double";
      f[18] = "[2Kue\u0003[2\\)i\fAy\\7i\u0019F\b\fj8";
      f[19] = "\u0010\u001ciY\u001d%\f\u0006k\u0005\u00071\u001c\u0005 \u0014\u0000\"\u001a@}\u0012\u001b$\u0016\u0000iY<5\u000b\u001ag\u0019\b";
      f[20] = "K{V/(\u001f@tG`I\u0011K\u007fC:";
      f[21] = "iekA!3u\u007fi\u001d;'e|\"\f?/cyxA:+v{\"ɷ";
      f[22] = int.class;
      g[22] = "java/lang/Integer";
      f[23] = "\u001f_f1\u001bz\u001f_qm\u0017u\u0005\u0014qs\u0017`\u0002e#*G";
      f[24] = "g_c2#ng_tn/a}\u0014tp/tze&*{1";
      f[25] = "\u001d-j/\u0012l\u00017hs\bx\u00114#b\fp\u00171y/\u0001i\u001bqJm\u000f{\u00133~";
      f[26] = "gzCtJ8d#\u0001,p>5>\u001f(\u001c\far@~@[hrFt\u000b)e9C~p";
      f[27] = "O\u0002v]NB\u0012\u0015v \u0010K_'&[\u0007BJ\u001a\u0019I\u001b[Nk?\u0019\u0010@Y\u0013,]\u0000&";
      f[28] = "U<^\u001f\u001cBGj\r_dL_7\u0003K3\u001b\u0001`['[\u001a\u0002a]DXC@9";
      f[29] = "_0\u00004@\u0013T Q>!D^!elEV^]W{M\u0011WbK\u007fSV3";
      f[30] = "[t\u0012:G\t\rq\u001aqvĿ5 \u0011e\f\u0004\u0005-\u000b6\u001c{";
      f[31] = "#d9\u0010/8vh/\u0012P6\u001ai*N!4qa+\u000f\"_uj{\u0002;4}k:\u0001P";
      f[32] = "',\u0001MvQ\u007fc\u0006H\u001cmPW|tQ7',\u0001MvQ\u007fc\u0006H";
      f[33] = "\u001e\u0001%yciH\u0000<3\u0000y\u0010\u000b?-W(MYjA1)L\n\"9e.\u001d\u001e";
      f[34] = "\u0018\u001aq~@!A\u001dv>{\"NO(4\u00075Y{$3\u00079EO2O@>\u001dA5-\u0011*\u0019\u001cIs\u0003i\u001a\\r!F:\u001b ";
      f[35] = "mU)Wwh`\u001e,]\ft<\bt\u0000[#fX(lg&2\u001d~\u0007u&2\u0017";
      f[36] = "lpSw\u001a^-{WlzHQxUy\u001c\u001e)k\u0011iz\u001cho\nl\u0002\u000f,\u007fl";
      f[37] = "hg\u00194?Qk>\u0002+Oc\u0012M#\t\u0015;hg\u00194?Qk>\u0002+";
      f[38] = "-!\u001a@7T.xX\u0018\rR\u007feF\u001ca`,!\u001fE\r\u0007iz\\\u0014hT,y\\{<\t/u_\u0003h\u000e~a&";
      f[39] = "^_\u0011K,8HM\u0000\u000f^mVX\t\u001a\t>\u0006\rWvnxTO\u0002\u0013==WO";
      f[40] = "\u001duMlGF\u0016zZ3=S\u0015fPfj\u0004E3\u000f\nW\u0003\b:RwXFDq";
      f[41] = "ql\u001c\"Eg|'\u0019(>{ 1Aui,za\u001f\u0019U).$KrG)..";
      f[42] = "P}?\r\u001c[_8sFzCW?#[\u0016q\u0003\u007fx\u0000z\u0017\u0004~/E\u0002C\u0003/;<";
      f[43] = "&Z\u0004\u001e}\r~\u0015\u0003\u001b\u0017\ff\b_\u001f~\u000f\u001c\nZ\u0016m\u0014,\u0007@E}k";
      f[44] = "C.\u0017\u0017e\nQxDW\u001d\u0004I%JCJS\u0016y\u0016/t\u0014Q.TT\u007f\u001bFq";
      f[45] = "mW$-b&8[2/\u001d\u0081TY2\u007f`p0\u0004%\u007f";
      f[46] = "3\u0019\\\u007f\u0006m0@\u001e'<ka]\u0000#PY5\u0011P|\u0004\u000eg\u001d\u000f<Reu\u001d\u000f6<e0N\u0018*Ww0N\u0012DW2cY\u000e/E2cS`xD?5][*\u0001l4!";
      f[47] = "A$\u0001q\r\u000fJ+\u0016.w\u001aI7\u001c{ M\u0018aB\u0017\u001dJTk\u001ej\u0012\u000f\u0018 ";
      f[48] = "]QK\u00164|]K\u001c\fJcV;F\rs>E[T[ ~";
      f[49] = ":\b\u0014_Tjj\u0000ZQ2˨\u0007\u001c_@T~\u007f\u000f\u001bP2|>\u000b\u0000UJoz\u001bf";
      f[50] = "\u0019\u0012\u0002{\bD\u001aK@#2BKV^'^p\u0018\u0012\u0003q2\u0017]ID/WD\u0018JD@\u0003\u0019\u001bFG8W\u001eJR>";
      f[51] = "U.\u0016As8VwT\u0019I>\u0007jJ\u001d%\fQ/\u0017Fx[\u0005qTB*%SpM\bI";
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
               var12 = D(1408758214641402L, 0L);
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
               var23 = D(1408758214641402L, 0L);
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
               var23 = D(1408758214641402L, 0L);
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
         if (var8 != 'D' && var8 != 'h' && var8 != 220 && var8 != 'P') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 249) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'b') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'D') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'h') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 220) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_406737" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
