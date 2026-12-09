package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.C_78E698;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.local.LocalAccess;

public class BooleanSetting extends Setting<Boolean> {
   public static final String[] FALSE_ALIASES;
   public static final String[] TRUE_ALIASES;
   private static boolean ș;
   private static final long c = C_D10D50.a(-8178636206845022681L, 8174520924050452596L, MethodHandles.lookup().lookupClass()).a(176581116200520L);
   private static final Object[] n = new Object[41];
   private static final String[] o = new String[41];

   static {
      long var20 = c ^ 93577299406664L;
      a();
      long var10000 = -4962996692917767660L;
      if (ʴ()) {
         long var10001 = -4966361405978493137L;
         ͽ(true);
      }

      Cipher var12;
      Cipher var24 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var13 = 1; var13 < 8; var13++) {
         var10003[var13] = (byte)((int)(var20 << var13 * 8 >>> 56));
      }

      var24.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[10];
      int var17 = 0;
      String var16 = "äúëí»\u0000Nm\u0010\u0091qº;\u0097\u001fè\u009a\u00843·SÓò§B\bEé_ç×f¸è\bªM\u008bâ¡4Ó;\b\u0082©\u001f¥L\r\u0090Ç\b]=\u0093\u001dºÆ×õ\b;Ý+dÞ^{È\bõ\u000f\u0096+\u0081(Â\u0096";
      int var18 = "äúëí»\u0000Nm\u0010\u0091qº;\u0097\u001fè\u009a\u00843·SÓò§B\bEé_ç×f¸è\bªM\u008bâ¡4Ó;\b\u0082©\u001f¥L\r\u0090Ç\b]=\u0093\u001dºÆ×õ\b;Ý+dÞ^{È\bõ\u000f\u0096+\u0081(Â\u0096"
         .length();
      char var15 = '\b';
      int var23 = -1;

      label51:
      while (true) {
         String var25 = var16.substring(++var23, var23 + var15);
         int var32 = -1;

         while (true) {
            byte[] var19 = var12.doFinal(var25.getBytes("ISO-8859-1"));
            String var39 = b(var19).intern();
            switch (var32) {
               case 0:
                  var11[var17++] = var39;
                  if ((var23 += var15) >= var18) {
                     Cipher var1;
                     Cipher var27 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)((int)(var20 << var2 * 8 >>> 56));
                     }

                     var27.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "[\u0085YpFþ\u001cYÍTM¦£\u009aó1";
                     int var6 = "[\u0085YpFþ\u001cYÍTM¦£\u009aó1".length();
                     byte var3 = 0;

                     do {
                        var32 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var32, var3).getBytes("ISO-8859-1");
                        var32 = var4++;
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
                        byte var52 = -1;
                        var0[var32] = var10004;
                     } while (var3 < var6);

                     int var28 = (int)var0[1];
                     boolean var43 = true;
                     String[] var29 = new String[var28];
                     boolean var44 = true;
                     int var45 = 3 ^ 3;
                     int var63 = 1;
                     String var53 = var11[6];
                     long var64 = -4963770927320827110L;
                     var29[var45] = var53;
                     int var46 = 2 ^ 3;
                     var63 = 2 ^ 3;
                     String var54 = var11[9];
                     long var66 = -4963496577419172243L;
                     var29[var46] = C_78E698.ġ(var54);
                     int var67 = 1;
                     String var55 = var11[0];
                     long var68 = -4963770927320827110L;
                     var29[2] = var55;
                     var67 = (boolean)1;
                     String var56 = var11[2];
                     long var70 = -4963496577419172243L;
                     var29[3] = C_78E698.ġ(var56);
                     var67 = (boolean)1;
                     long var72 = -4963770927320827110L;
                     var29[4] = EnchantReference.$("s");
                     var67 = (boolean)1;
                     String var57 = var11[4];
                     long var74 = -4963496577419172243L;
                     var29[5] = C_78E698.ġ(var57);
                     TRUE_ALIASES = var29;
                     int var30 = (int)var0[0];
                     boolean var47 = true;
                     String[] var31 = new String[var30];
                     boolean var48 = true;
                     int var49 = 3 ^ 3;
                     var67 = (boolean)1;
                     String var58 = var11[8];
                     long var76 = -4963770927320827110L;
                     var31[var49] = EnchantReference.$(var58);
                     int var50 = 4 ^ 5;
                     var67 = 4 ^ 5;
                     String var59 = var11[3];
                     long var78 = -4963496577419172243L;
                     var31[var50] = C_78E698.ġ(var59);
                     boolean var79 = true;
                     String var60 = var11[5];
                     long var80 = -4963770927320827110L;
                     var31[2] = EnchantReference.$(var60);
                     var79 = true;
                     String var61 = var11[1];
                     long var82 = -4963496577419172243L;
                     var31[3] = C_78E698.ġ(var61);
                     var79 = true;
                     long var84 = -4963770927320827110L;
                     var31[4] = EnchantReference.$("r");
                     var79 = true;
                     String var62 = var11[7];
                     long var86 = -4963496577419172243L;
                     var31[5] = C_78E698.ġ(var62);
                     FALSE_ALIASES = var31;
                     return;
                  }

                  var15 = var16.charAt(var23);
                  break;
               default:
                  var11[var17++] = var39;
                  if ((var23 += var15) < var18) {
                     var15 = var16.charAt(var23);
                     continue label51;
                  }

                  var16 = "1õ´Z\"W<\u0092\b?ò¸Ù9\u0010 í";
                  var18 = "1õ´Z\"W<\u0092\b?ò¸Ù9\u0010 í".length();
                  var15 = '\b';
                  var23 = -1;
            }

            var25 = var16.substring(++var23, var23 + var15);
            var32 = 0;
         }
      }
   }

   @Override
   public boolean deserializeValue(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/BooleanSetting.c J
      // 03: ldc2_w 92561398052214
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2390935335738135332
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 2391347067416442153
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual com/google/gson/JsonElement.isJsonPrimitive ()Z
      // 21: iload 4
      // 23: ifeq 88
      // 26: ifeq 74
      // 29: goto 39
      // 2c: ldc2_w 2391155356027578479
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: aload 0
      // 3a: ldc2_w 2390910729790072875
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual com/google/gson/JsonElement.getAsJsonPrimitive ()Lcom/google/gson/JsonPrimitive;
      // 43: ldc2_w 2390765493871247814
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: invokevirtual com/google/gson/JsonPrimitive.isBoolean ()Z
      // 4c: iload 4
      // 4e: ifeq ac
      // 51: goto 61
      // 54: ldc2_w 2391155356027578479
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: checkcast net/minecraft/class_151
      // 5d: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 60: athrow
      // 61: ifne 89
      // 64: goto 74
      // 67: ldc2_w 2391155356027578479
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: bipush 0
      // 75: bipush 1
      // 76: dup
      // 77: pop2
      // 78: goto 88
      // 7b: ldc2_w 2391155356027578479
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: checkcast net/minecraft/class_151
      // 84: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 87: athrow
      // 88: ireturn
      // 89: aload 1
      // 8a: aload 0
      // 8b: ldc2_w 2387348616578198472
      // 8e: lload 2
      // 8f: pop2
      // 90: pop2
      // 91: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 94: ldc2_w 2390526326236310267
      // 97: lload 2
      // 98: pop2
      // 99: pop2
      // 9a: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 9d: ldc2_w 2390334588390334546
      // a0: lload 2
      // a1: pop2
      // a2: pop2
      // a3: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // a6: bipush 2
      // a7: bipush 3
      // a8: ixor
      // a9: dup
      // aa: dup
      // ab: pop2
      // ac: ireturn
   }

   public BooleanSetting setHidden(boolean var1) {
      return (BooleanSetting)super.setHidden(var1);
   }

   @Override
   public JsonElement serializeValue() {
      long var1 = c ^ 131318038534921L;
      long var10003 = 1104376639994601625L;
      return new JsonPrimitive((Boolean)this.getValue());
   }

   public BooleanSetting onChange(Runnable var1) {
      return (BooleanSetting)super.onChange(var1);
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      return new BooleanSetting$1(this, var1, this);
   }

   public BooleanSetting setVisibility(BooleanSupplier var1) {
      return (BooleanSetting)super.setVisibility(var1);
   }

   public BooleanSetting setDescription(String var1) {
      return (BooleanSetting)super.setDescription(var1);
   }

   public BooleanSetting setShouldSerialize(boolean var1) {
      return (BooleanSetting)super.setShouldSerialize(var1);
   }

   @Override
   public String getDisplayValue() {
      long var1 = c ^ 96339979618492L;
      long var10001 = 6694222905445151532L;
      Boolean var10000 = (Boolean)this.getValue();
      var10001 = 6693873395347803643L;
      return var10000.toString();
   }

   public BooleanSetting onChange(Consumer<Boolean> var1) {
      return (BooleanSetting)super.onChange(var1);
   }

   public BooleanSetting(String var1, String var2, Boolean var3) {
      super(var1, var2, var3);
   }

   public BooleanSetting(String var1, Boolean var2) {
      super(var1, var2);
   }

   public Boolean parseValue(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/setting/BooleanSetting.c J
      // 003: ldc2_w 82057394227384
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w -7142619349435781398
      // 00e: lload 3
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 014: ldc2_w -7142512660202182411
      // 017: lload 3
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/core/setting/BooleanSetting.TRUE_ALIASES [Ljava/lang/String;
      // 01d: dup
      // 01e: astore 8
      // 020: arraylength
      // 021: istore 7
      // 023: istore 5
      // 025: bipush 2
      // 026: bipush 5
      // 027: iand
      // 028: bipush 1
      // 029: dup
      // 02a: pop2
      // 02b: dup
      // 02c: istore 0
      // 02d: iload 7
      // 02f: if_icmpge 0ea
      // 032: aload 8
      // 034: iload 0
      // 035: aaload
      // 036: dup
      // 037: pop
      // 038: aload 1
      // 039: ldc2_w -7142267224254422194
      // 03c: lload 3
      // 03d: pop2
      // 03e: pop2
      // 03f: checkcast java/lang/String
      // 042: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 045: iload 5
      // 047: ifeq 0ff
      // 04a: goto 05a
      // 04d: ldc2_w -7142416887775865439
      // 050: lload 3
      // 051: pop2
      // 052: pop2
      // 053: checkcast net/minecraft/class_151
      // 056: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 059: athrow
      // 05a: iload 5
      // 05c: ifeq 0e7
      // 05f: goto 06f
      // 062: ldc2_w -7142416887775865439
      // 065: lload 3
      // 066: pop2
      // 067: pop2
      // 068: checkcast net/minecraft/class_151
      // 06b: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06e: athrow
      // 06f: ifeq 0e3
      // 072: goto 082
      // 075: ldc2_w -7142416887775865439
      // 078: lload 3
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast net/minecraft/class_151
      // 07e: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 081: athrow
      // 082: iload 2
      // 083: iload 5
      // 085: ifeq 0d9
      // 088: goto 098
      // 08b: ldc2_w -7142416887775865439
      // 08e: lload 3
      // 08f: pop2
      // 090: pop2
      // 091: checkcast net/minecraft/class_151
      // 094: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 097: athrow
      // 098: ifeq 0d5
      // 09b: goto 0ab
      // 09e: ldc2_w -7142416887775865439
      // 0a1: lload 3
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast net/minecraft/class_151
      // 0a7: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0aa: athrow
      // 0ab: aload 6
      // 0ad: bipush 2
      // 0ae: bipush 3
      // 0af: ixor
      // 0b0: dup
      // 0b1: dup
      // 0b2: pop2
      // 0b3: ldc2_w -7141928865024354507
      // 0b6: lload 3
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0bc: ldc2_w -7142090900473094756
      // 0bf: lload 3
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 0c5: goto 0d5
      // 0c8: ldc2_w -7142416887775865439
      // 0cb: lload 3
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast net/minecraft/class_151
      // 0d1: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d4: athrow
      // 0d5: bipush 1
      // 0d6: dup
      // 0d7: dup
      // 0d8: pop2
      // 0d9: ldc2_w -7141928865024354507
      // 0dc: lload 3
      // 0dd: pop2
      // 0de: pop2
      // 0df: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0e2: areturn
      // 0e3: iinc 0 1
      // 0e6: iload 0
      // 0e7: goto 02d
      // 0ea: ldc2_w -7138441773275231142
      // 0ed: lload 3
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: getstatic org/rusherhack/core/setting/BooleanSetting.FALSE_ALIASES [Ljava/lang/String;
      // 0f3: dup
      // 0f4: astore 8
      // 0f6: arraylength
      // 0f7: istore 7
      // 0f9: bipush 3
      // 0fa: bipush 2
      // 0fb: ishr
      // 0fc: bipush 1
      // 0fd: dup
      // 0fe: pop2
      // 0ff: dup
      // 100: istore 0
      // 101: iload 7
      // 103: if_icmpge 1a9
      // 106: aload 8
      // 108: iload 0
      // 109: aaload
      // 10a: dup
      // 10b: pop
      // 10c: aload 1
      // 10d: ldc2_w -7142267224254422194
      // 110: lload 3
      // 111: pop2
      // 112: pop2
      // 113: checkcast java/lang/String
      // 116: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 119: iload 5
      // 11b: ifeq 1a6
      // 11e: goto 12e
      // 121: ldc2_w -7142416887775865439
      // 124: lload 3
      // 125: pop2
      // 126: pop2
      // 127: checkcast net/minecraft/class_151
      // 12a: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12d: athrow
      // 12e: ifeq 1a2
      // 131: goto 141
      // 134: ldc2_w -7142416887775865439
      // 137: lload 3
      // 138: pop2
      // 139: pop2
      // 13a: checkcast net/minecraft/class_151
      // 13d: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 140: athrow
      // 141: iload 2
      // 142: iload 5
      // 144: ifeq 198
      // 147: goto 157
      // 14a: ldc2_w -7142416887775865439
      // 14d: lload 3
      // 14e: pop2
      // 14f: pop2
      // 150: checkcast net/minecraft/class_151
      // 153: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 156: athrow
      // 157: ifeq 194
      // 15a: goto 16a
      // 15d: ldc2_w -7142416887775865439
      // 160: lload 3
      // 161: pop2
      // 162: pop2
      // 163: checkcast net/minecraft/class_151
      // 166: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 169: athrow
      // 16a: aload 6
      // 16c: bipush 3
      // 16d: bipush 2
      // 16e: ishr
      // 16f: bipush 1
      // 170: dup
      // 171: pop2
      // 172: ldc2_w -7141928865024354507
      // 175: lload 3
      // 176: pop2
      // 177: pop2
      // 178: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 17b: ldc2_w -7142090900473094756
      // 17e: lload 3
      // 17f: pop2
      // 180: pop2
      // 181: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 184: goto 194
      // 187: ldc2_w -7142416887775865439
      // 18a: lload 3
      // 18b: pop2
      // 18c: pop2
      // 18d: checkcast net/minecraft/class_151
      // 190: invokestatic org/rusherhack/core/setting/BooleanSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 193: athrow
      // 194: bipush 0
      // 195: bipush 1
      // 196: dup
      // 197: pop2
      // 198: ldc2_w -7141928865024354507
      // 19b: lload 3
      // 19c: pop2
      // 19d: pop2
      // 19e: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 1a1: areturn
      // 1a2: iinc 0 1
      // 1a5: iload 0
      // 1a6: goto 101
      // 1a9: aconst_null
      // 1aa: areturn
   }

   public static void ͽ(boolean var0) {
      ș = var0;
   }

   public static boolean ʴ() {
      return ș;
   }

   public static boolean i() {
      boolean var0 = ʴ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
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

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      } else {
         Object var5 = n[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 4;
               case 1 -> 9;
               case 2 -> 44;
               case 3 -> 55;
               case 4 -> 37;
               case 5 -> 49;
               case 6 -> 56;
               case 7 -> 17;
               case 8 -> 8;
               case 9 -> 27;
               case 10 -> 12;
               case 11 -> 29;
               case 12 -> 51;
               case 13 -> 63;
               case 14 -> 10;
               case 15 -> 31;
               case 16 -> 54;
               case 17 -> 5;
               case 18 -> 2;
               case 19 -> 41;
               case 20 -> 40;
               case 21 -> 11;
               case 22 -> 61;
               case 23 -> 28;
               case 24 -> 6;
               case 25 -> 46;
               case 26 -> 45;
               case 27 -> 53;
               case 28 -> 43;
               case 29 -> 15;
               case 30 -> 16;
               case 31 -> 7;
               case 32 -> 36;
               case 33 -> 62;
               case 34 -> 24;
               case 35 -> 59;
               case 36 -> 19;
               case 37 -> 0;
               case 38 -> 22;
               case 39 -> 32;
               case 40 -> 35;
               case 41 -> 60;
               case 42 -> 1;
               case 43 -> 20;
               case 44 -> 18;
               case 45 -> 38;
               case 46 -> 50;
               case 47 -> 48;
               case 48 -> 14;
               case 49 -> 34;
               case 50 -> 21;
               case 51 -> 23;
               case 52 -> 26;
               case 53 -> 3;
               case 54 -> 39;
               case 55 -> 33;
               case 56 -> 25;
               case 57 -> 57;
               case 58 -> 58;
               case 59 -> 13;
               case 60 -> 52;
               case 61 -> 47;
               case 62 -> 30;
               default -> 42;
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

            o[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      n[0] = "$\u007f#\ff.8e!P|:(fjA{).#7G`/\"c#\fG>?y-Ls";
      n[1] = "F]^\u0010]BMRO_<LFYK\u0005";
      n[2] = void.class;
      o[2] = "java/lang/Void";
      n[3] = "{_(m\\bpP9\"0a~R;m\u001c";
      n[4] = boolean.class;
      o[4] = "java/lang/Boolean";
      n[5] = "\u0013C\u0011\u0016YG\u000fY\u0013JCS\u001fZX[D@\u0019\u001f\u0005]_F\u0015_\u0011\u0016i]\u0013]\u0013YEa\u0019E\u0002QEU";
      n[6] = "0\u00149IV\f0\u0014.\u0015Z\u0003*_.\u000bZ\u0016-.|R\n";
      n[7] = "7+:\u0013\u000fP<$+\\rH/#\"\u0015";
      n[8] = "\u0017y\u007f\u0006\u0018JbYt\t\t\u0005\u001fAg\u000e\u0000Lw";
      n[9] = "}+\u0013#\u001e$\b\u000b\u0018,\u000fku\u0013\u000b+\u0006\"\u001d";
      n[10] = "&K$lkm*C%'\"e6K'lFq*J\u00190eo,P 4i";
      n[11] = "\u000b:l{K\u0018\u00072m0\u0002\u0010\u001b:o{f\u0004\u0007;D9I\u001a\r;u";
      n[12] = "u[xM\u007f\u001fkSb\u00027\u001fqYzE>\u00041xaC=\u000f~T]Y!\u001asSk^";
      n[13] = "}A1g);a[3;3/qXx*7'w]\"g2#b_xĵ";
      n[14] = "\u0016?W#I\u000e\n%U\u007fS\u001a\u001a&\u001enW\u0012\u001c#D#Z\u000b\u0010cVhZ\u000f\f?U#X\u0014\u0014 Qc_U\u0018?W#~\u0015\u001a%QcO)\u001c+U\u007f^\u0015\u001a(";
      n[15] = "E\\\u0003YC'[T\u0019\u0016\u000b'A^\u0001Q\u0002<\u0001~\u001aV\u001e'BX\u0007";
      n[16] = "\u001bdVQl\u001e\u0010kG\u001e\u0010\u0007\u001fkAR.\u0017";
      n[17] = ":\u007f_h7qn6\u001b\u007fOxlz~y(~ej~t5bhbDk\"\u0003:m\u001fp\u007fzl<\u0019eO8x|Ta=l18C\u0019";
      n[18] = "\u0003K\\`\\$VER~&5Ga\u0004fB9UMc:MnU\u001b\u001al\u001ch@+";
      n[19] = "S/\u001c2uO\u0007fX%\r͈hm\ryd\r\u0011;\\\u007fq=Q5\n(n\u0002\u0014hY3\r";
      n[20] = "/hdKn{l88{%*b\\2\u001f#*\u001ep?F/8e3!\u0015^~}n0\u0018a; =+{";
      n[21] = "Vn\u0011\u0003G:\u0002'U\u0014?0\u0004m\u0010\u001fa!\tj\u0006r\u0002tUp\u000bNM3\u0017qkITr\u0004'\u0012\u001f\u0005t\u0011\u0017Q\u001fSp\u001f)\t\u001cM*m";
      n[22] = "TB\u0003e\u001c \u0017\u0012_UCq\u0019vU1QqeZXh]c\u001e\u0019F;,";
      n[23] = ">:{q\u0017\u001ef9e+e^m3j$\"N\u0004l|s\f\u0010}:-u\u0019 >:{q\u0017\u001ef9e+e";
      n[24] = "L1\u0012M/i\u0018xVZWrwt\t\u0001=x\u001c&\u001a@k\u001bK)UV4p\u0019:\u0014\u0000W";
      n[25] = "qNo\u001d\u0003Y)MqGq\u001b,x\u007f_\u0010\u0001$#>\u0019I\u0000+\u001fq^\u000b\u0001K";
      n[26] = "\bz)i\u0016\u001cG=khvML;xj\raZ vt\u001bk\\=|\u000eK\u001c\r!q2\u0004[O \u00115\u001d\u001a\\vhcL\u001cIF";
      n[27] = "X+x^<^\u0005z|_\u0007\u000e\u0013Q\u007fSa7\u0012raU{\u000e\u0016~\u0004\u000flU\u0001#}Y=S\u0014\u0013";
      n[28] = "\t\u0017\u0016\u00032HTF\u0012\u0002\t\u0016TS#\u0012K\u0002^I2\u0013h\u001cXS\u000b\u0017dy\u0006OU\bs\tSA[\u0016\t";
      n[29] = ":\n^{G\u001anC\u001al?\t\u0001HO0VXx\u001e\u001e6Ch";
      n[30] = "\u000e6\u001cc \u0000Z\u007fXtX.o\u0012+E\u00116t\u0006=_\u0003r\u000b~\u0003,5\u0013\u0004(\u001fp";
      n[31] = "IZ]v,;\u001d\u0013\u0019aT2\u001f_yf/(\u0018BCf(8r\u0013Uh&/MXUv4IIZ]v,;\u001d\u0013\u0019aT";
      n[32] = "16^9\fbe\u007f\u001a.t^C\u000b\u007f\u0005#YN\u000em\u00139K\nq\u0015-J}k~C1\u0016";
      n[33] = "\u0010^Q\u000bBLD\u0017\u0015\u001c:YMlK\u0013\\QF'A\u001a\u0003[@\u0019I\u0000\u0002W+\u001cR\u0000KFYH\u001bD\\>";
      n[34] = "\u001d\u0014Z+\\\u0002@E^*g\\@Po:-TJHK(\u00013\u0016G\u001c(WJ@\u0016\u001a=g";
      n[35] = "h-/Kt\u000f<dk\\\fˁSo>\u0000eM*9o\u0006p}";
      n[36] = "\u0012.G6\u0000F\u001a-\u0011%8ő#,Dp_\u0018\u001fc\u00032^x\u001e-@/XDQj\u0002.8";
      n[37] = "iW%\u0003\u0002+=\u001ea\u0014z>4e?\u001b\u001c6?.5H\u001f\"?I;\u001f\u0016iR\u0015&\b\u000b! AoL\u001cY";
      n[38] = "m=\t'Gv9tM0?\u007f;8?;Do,%\u000b*^c0DNj\u0007c6x\u0001-EbV\u007f\n,N|$+ChY\u0004";
      n[39] = "1E:j\u0004\u0007e\f~}|\u000eg@\u0000z\u0010\u0019gZ@ \u0017Oc\f9vFIv<{b\u0006\u0004rN/+B\u0013\n";
      n[40] = "Y\u0017\u001baL\u007f\u0010\u0019F<t-h[G;\u0013aT\u0014\u0000y\u0012\u0001UZCd\u0014=\u001a\u001d\u0001et";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4]);
            n[var4] = var5;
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               n[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     n[var4] = var13;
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
               var12 = b(100397489035371L, 0L);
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
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = o[var4];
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
               n[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(100397489035371L, 0L);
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
                     n[var4] = var19;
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
               var23 = b(100397489035371L, 0L);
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
         if (var8 != 236 && var8 != 'b' && var8 != 'a' && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 193) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 254) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 236) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'b') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/setting/BooleanSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
