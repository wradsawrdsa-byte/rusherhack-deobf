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
import java.text.DecimalFormat;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public class NumberSetting<T extends Number> extends Setting<T> {
   private boolean Մ;
   private final T Δ;
   private boolean Ґ;
   private final T ɸ;
   private boolean ń;
   private double Ӯ;
   public static final DecimalFormat DISPLAY_FORMAT;
   private static int ɟ;
   private static final long b = C_D10D50.a(4726137344553349344L, -4731180817995855934L, MethodHandles.lookup().lookupClass()).a(63362759752499L);
   private static final Object[] c = new Object[67];
   private static final String[] h = new String[67];

   public NumberSetting<T> setShouldSerialize(boolean var1) {
      return (NumberSetting<T>)super.setShouldSerialize(var1);
   }

   @Override
   public String getDisplayValue() {
      long var1 = b ^ 131153286904661L;
      long var10000 = 6696560386127029682L;
      DecimalFormat var3 = DISPLAY_FORMAT;
      long var10002 = 6695528709112348374L;
      Object var10001 = this.getValue();
      var10002 = 6696673979935336375L;
      return var3.format(var10001);
   }

   public NumberSetting(String var1, T var2, T var3, T var4) {
      this(var1, "", (T)var2, (T)var3, (T)var4);
   }

   public NumberSetting<T> clampMax() {
      long var1 = b ^ 79793866774121L;
      int var10002 = 3 & 5;
      int var10004 = 3 & 5;
      long var10003 = 8202244948896555677L;
      this.Ґ = (boolean)var10002;
      return this;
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
      // 00: getstatic org/rusherhack/core/setting/NumberSetting.b J
      // 03: ldc2_w 128613971183263
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2389044581118996207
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
      // 18: ldc2_w 2386930611970614057
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual com/google/gson/JsonElement.isJsonPrimitive ()Z
      // 21: iload 4
      // 23: ifeq 88
      // 26: ifeq 74
      // 29: goto 39
      // 2c: ldc2_w 2388520978869195086
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast java/lang/Throwable
      // 35: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 38: athrow
      // 39: aload 0
      // 3a: ldc2_w 2387056957078123455
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual com/google/gson/JsonElement.getAsJsonPrimitive ()Lcom/google/gson/JsonPrimitive;
      // 43: iload 4
      // 45: ifeq 93
      // 48: goto 58
      // 4b: ldc2_w 2388520978869195086
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: checkcast java/lang/Throwable
      // 54: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 57: athrow
      // 58: ldc2_w 2387191733247983166
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: invokevirtual com/google/gson/JsonPrimitive.isNumber ()Z
      // 61: ifne 89
      // 64: goto 74
      // 67: ldc2_w 2388520978869195086
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast java/lang/Throwable
      // 70: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 73: athrow
      // 74: bipush 0
      // 75: bipush 1
      // 76: dup
      // 77: pop2
      // 78: goto 88
      // 7b: ldc2_w 2388520978869195086
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: checkcast java/lang/Throwable
      // 84: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 87: athrow
      // 88: ireturn
      // 89: aload 0
      // 8a: ldc2_w 2387056957078123455
      // 8d: lload 2
      // 8e: pop2
      // 8f: pop2
      // 90: invokevirtual com/google/gson/JsonElement.getAsJsonPrimitive ()Lcom/google/gson/JsonPrimitive;
      // 93: ldc2_w 2387176389764701204
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: invokevirtual com/google/gson/JsonPrimitive.getAsNumber ()Ljava/lang/Number;
      // 9c: astore 0
      // 9d: aload 1
      // 9e: aload 0
      // 9f: iload 4
      // a1: ifeq d1
      // a4: ldc2_w 2388167807540920192
      // a7: lload 2
      // a8: pop2
      // a9: pop2
      // aa: invokevirtual java/lang/Number.doubleValue ()D
      // ad: ldc2_w 2388841523988373059
      // b0: lload 2
      // b1: pop2
      // b2: pop2
      // b3: invokevirtual org/rusherhack/core/setting/NumberSetting.ɝ (D)Ljava/lang/Number;
      // b6: dup
      // b7: astore 0
      // b8: ifnonnull cf
      // bb: bipush 3
      // bc: bipush 2
      // bd: ishr
      // be: bipush 1
      // bf: dup
      // c0: pop2
      // c1: ireturn
      // c2: ldc2_w 2388520978869195086
      // c5: lload 2
      // c6: pop2
      // c7: pop2
      // c8: checkcast java/lang/Throwable
      // cb: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // ce: athrow
      // cf: aload 1
      // d0: aload 0
      // d1: ldc2_w 2388049158161176852
      // d4: lload 2
      // d5: pop2
      // d6: pop2
      // d7: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // da: bipush 3
      // db: bipush 5
      // dc: iand
      // dd: dup
      // de: dup
      // df: pop2
      // e0: ireturn
   }

   static {
      long var4 = b ^ 114205220335154L;
      a();
      long var10000 = 690332597150865597L;
      if (ū() != 0) {
         long var10001 = 687435399133007017L;
         ĩ(112);
      }

      Cipher var1;
      Cipher var6 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var4 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var2 = 1; var2 < 8; var2++) {
         var10003[var2] = (byte)((int)(var4 << var2 * 8 >>> 56));
      }

      var6.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var3 = var1.doFinal("!/:~´î¯Å".getBytes("ISO-8859-1"));
      String var8 = b(var3).intern();
      byte var7 = -1;
      String var0 = var8;
      long var9 = 688116539143979973L;
      DISPLAY_FORMAT = new DecimalFormat(PlayerInput.$(var0));
   }

   public NumberSetting<T> incremental(double var1) {
      long var3 = b ^ 122582214816848L;
      int var10004 = 3 & 5;
      int var10006 = 3 & 5;
      long var10005 = 6047124779868057682L;
      this.ń = (boolean)var10004;
      long var10003 = 6046143959004142030L;
      this.Ӯ = var1;
      return this;
   }

   public NumberSetting<T> clampMin() {
      long var1 = b ^ 53937266938315L;
      int var10002 = 4 ^ 5;
      int var10004 = 4 ^ 5;
      long var10003 = 3923678464729050577L;
      this.Մ = (boolean)var10002;
      return this;
   }

   public void setValue(double param1, boolean param3, boolean param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/setting/NumberSetting.b J
      // 003: ldc2_w 112404523121740
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 2014381864098223164
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 013: istore 7
      // 015: aload 0
      // 016: iload 3
      // 017: istore 0
      // 018: astore 3
      // 019: iload 0
      // 01a: iload 7
      // 01c: ifeq 04f
      // 01f: ifeq 150
      // 022: goto 033
      // 025: ldc2_w 2014984725473143709
      // 028: lload 5
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast java/lang/Throwable
      // 02f: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 032: athrow
      // 033: aload 3
      // 034: ldc2_w 2013413579248027832
      // 037: lload 5
      // 039: pop2
      // 03a: pop2
      // 03b: getfield org/rusherhack/core/setting/NumberSetting.Ґ Z
      // 03e: goto 04f
      // 041: ldc2_w 2014984725473143709
      // 044: lload 5
      // 046: pop2
      // 047: pop2
      // 048: checkcast java/lang/Throwable
      // 04b: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04e: athrow
      // 04f: iload 7
      // 051: ifeq 0cf
      // 054: ifeq 0c4
      // 057: goto 068
      // 05a: ldc2_w 2014984725473143709
      // 05d: lload 5
      // 05f: pop2
      // 060: pop2
      // 061: checkcast java/lang/Throwable
      // 064: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 067: athrow
      // 068: dload 1
      // 069: aload 3
      // 06a: ldc2_w 2014643860352705323
      // 06d: lload 5
      // 06f: pop2
      // 070: pop2
      // 071: getfield org/rusherhack/core/setting/NumberSetting.Δ Ljava/lang/Number;
      // 074: ldc2_w 2015197236765705555
      // 077: lload 5
      // 079: pop2
      // 07a: pop2
      // 07b: invokevirtual java/lang/Number.doubleValue ()D
      // 07e: dcmpl
      // 07f: iload 7
      // 081: ifeq 0cf
      // 084: goto 095
      // 087: ldc2_w 2014984725473143709
      // 08a: lload 5
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast java/lang/Throwable
      // 091: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 094: athrow
      // 095: ifle 0c4
      // 098: goto 0a9
      // 09b: ldc2_w 2014984725473143709
      // 09e: lload 5
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast java/lang/Throwable
      // 0a5: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a8: athrow
      // 0a9: aload 3
      // 0aa: ldc2_w 2014643860352705323
      // 0ad: lload 5
      // 0af: pop2
      // 0b0: pop2
      // 0b1: getfield org/rusherhack/core/setting/NumberSetting.Δ Ljava/lang/Number;
      // 0b4: ldc2_w 2015197236765705555
      // 0b7: lload 5
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: invokevirtual java/lang/Number.doubleValue ()D
      // 0be: dstore 1
      // 0bf: iload 4
      // 0c1: goto 152
      // 0c4: aload 3
      // 0c5: ldc2_w 2014485567887065174
      // 0c8: lload 5
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: getfield org/rusherhack/core/setting/NumberSetting.Մ Z
      // 0cf: iload 7
      // 0d1: ifeq 126
      // 0d4: ifeq 150
      // 0d7: goto 0e8
      // 0da: ldc2_w 2014984725473143709
      // 0dd: lload 5
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast java/lang/Throwable
      // 0e4: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e7: athrow
      // 0e8: dload 1
      // 0e9: iload 7
      // 0eb: ifeq 14f
      // 0ee: goto 0ff
      // 0f1: ldc2_w 2014984725473143709
      // 0f4: lload 5
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/Throwable
      // 0fb: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fe: athrow
      // 0ff: aload 3
      // 100: ldc2_w 2017023875391270358
      // 103: lload 5
      // 105: pop2
      // 106: pop2
      // 107: getfield org/rusherhack/core/setting/NumberSetting.ɸ Ljava/lang/Number;
      // 10a: ldc2_w 2015197236765705555
      // 10d: lload 5
      // 10f: pop2
      // 110: pop2
      // 111: invokevirtual java/lang/Number.doubleValue ()D
      // 114: dcmpg
      // 115: goto 126
      // 118: ldc2_w 2014984725473143709
      // 11b: lload 5
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast java/lang/Throwable
      // 122: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 125: athrow
      // 126: ifge 150
      // 129: aload 3
      // 12a: ldc2_w 2017023875391270358
      // 12d: lload 5
      // 12f: pop2
      // 130: pop2
      // 131: getfield org/rusherhack/core/setting/NumberSetting.ɸ Ljava/lang/Number;
      // 134: ldc2_w 2015197236765705555
      // 137: lload 5
      // 139: pop2
      // 13a: pop2
      // 13b: invokevirtual java/lang/Number.doubleValue ()D
      // 13e: goto 14f
      // 141: ldc2_w 2014984725473143709
      // 144: lload 5
      // 146: pop2
      // 147: pop2
      // 148: checkcast java/lang/Throwable
      // 14b: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 14e: athrow
      // 14f: dstore 1
      // 150: iload 4
      // 152: ifeq 1a1
      // 155: aload 3
      // 156: iload 7
      // 158: ifeq 1a2
      // 15b: goto 16c
      // 15e: ldc2_w 2014984725473143709
      // 161: lload 5
      // 163: pop2
      // 164: pop2
      // 165: checkcast java/lang/Throwable
      // 168: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 16b: athrow
      // 16c: ldc2_w 2015284645134481486
      // 16f: lload 5
      // 171: pop2
      // 172: pop2
      // 173: getfield org/rusherhack/core/setting/NumberSetting.ń Z
      // 176: ifeq 1a1
      // 179: goto 18a
      // 17c: ldc2_w 2014984725473143709
      // 17f: lload 5
      // 181: pop2
      // 182: pop2
      // 183: checkcast java/lang/Throwable
      // 186: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 189: athrow
      // 18a: dload 1
      // 18b: aload 3
      // 18c: ldc2_w 2014303800116220370
      // 18f: lload 5
      // 191: pop2
      // 192: pop2
      // 193: getfield org/rusherhack/core/setting/NumberSetting.Ӯ D
      // 196: ldc2_w 2013116002181001954
      // 199: lload 5
      // 19b: pop2
      // 19c: pop2
      // 19d: invokestatic org/rusherhack/core/utils/MathUtils.round (DD)D
      // 1a0: dstore 1
      // 1a1: aload 3
      // 1a2: dload 1
      // 1a3: ldc2_w 2014741223813457040
      // 1a6: lload 5
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: invokevirtual org/rusherhack/core/setting/NumberSetting.ɝ (D)Ljava/lang/Number;
      // 1ad: dup
      // 1ae: astore 0
      // 1af: ifnonnull 1b3
      // 1b2: return
      // 1b3: aload 3
      // 1b4: aload 0
      // 1b5: ldc2_w 2015111024593937351
      // 1b8: lload 5
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 1bf: return
   }

   @Override
   public void setValueObj(Object param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/NumberSetting.b J
      // 03: ldc2_w 98791985868560
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8599418691521427616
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
      // 18: iload 4
      // 1a: ifeq 44
      // 1d: instanceof java/lang/Number
      // 20: ifeq 5c
      // 23: goto 33
      // 26: ldc2_w -8598895558360778559
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/Throwable
      // 2f: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 32: athrow
      // 33: aload 0
      // 34: goto 44
      // 37: ldc2_w -8598895558360778559
      // 3a: lload 2
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast java/lang/Throwable
      // 40: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 43: athrow
      // 44: checkcast java/lang/Number
      // 47: astore 0
      // 48: aload 1
      // 49: aload 0
      // 4a: ldc2_w -8598685780009396721
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: invokevirtual java/lang/Number.doubleValue ()D
      // 53: ldc2_w -8598266418483433723
      // 56: lload 2
      // 57: pop2
      // 58: pop2
      // 59: invokevirtual org/rusherhack/core/setting/NumberSetting.setValue (D)V
      // 5c: return
   }

   @Override
   public JsonElement serializeValue() {
      long var1 = b ^ 96450912119008L;
      long var10003 = 1107440286811516259L;
      return new JsonPrimitive(this.getValue());
   }

   public T getMaximum() {
      long var1 = b ^ 50621779617528L;
      long var10001 = -4521266735769945697L;
      return this.Δ;
   }

   public NumberSetting<T> onChange(Consumer<T> var1) {
      return (NumberSetting<T>)super.onChange(var1);
   }

   public T getMinimum() {
      long var1 = b ^ 88507951042233L;
      long var10001 = -6266513951186673885L;
      return this.ɸ;
   }

   public NumberSetting<T> setDescription(String var1) {
      return (NumberSetting<T>)super.setDescription(var1);
   }

   public void setValue(double var1) {
      long var3 = b ^ 79766576859996L;
      int var10002 = 2 & 5;
      boolean var10004 = true;
      int var10003 = 2 & 5;
      boolean var10005 = true;
      long var5 = 7845821059706366055L;
      this.setValue(var1, (boolean)var10002, (boolean)var10003);
   }

   public NumberSetting<T> setHidden(boolean var1) {
      return (NumberSetting<T>)super.setHidden(var1);
   }

   public NumberSetting<T> setVisibility(BooleanSupplier var1) {
      return (NumberSetting<T>)super.setVisibility(var1);
   }

   private T ɝ(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/setting/NumberSetting.b J
      // 003: ldc2_w 76188593290061
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 2086757422259655485
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 011: istore 5
      // 013: aload 0
      // 014: ldc2_w 2086145061707873998
      // 017: lload 3
      // 018: pop2
      // 019: pop2
      // 01a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 01d: instanceof java/lang/Double
      // 020: iload 5
      // 022: ifeq 05d
      // 025: ifeq 050
      // 028: goto 038
      // 02b: ldc2_w 2087289366338088092
      // 02e: lload 3
      // 02f: pop2
      // 030: pop2
      // 031: checkcast java/lang/Throwable
      // 034: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 037: athrow
      // 038: dload 1
      // 039: ldc2_w 2088656610223176035
      // 03c: lload 3
      // 03d: pop2
      // 03e: pop2
      // 03f: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 042: areturn
      // 043: ldc2_w 2087289366338088092
      // 046: lload 3
      // 047: pop2
      // 048: pop2
      // 049: checkcast java/lang/Throwable
      // 04c: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04f: athrow
      // 050: aload 0
      // 051: ldc2_w 2086145061707873998
      // 054: lload 3
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 05a: instanceof java/lang/Float
      // 05d: iload 5
      // 05f: ifeq 09b
      // 062: ifeq 08e
      // 065: goto 075
      // 068: ldc2_w 2087289366338088092
      // 06b: lload 3
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast java/lang/Throwable
      // 071: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 074: athrow
      // 075: dload 1
      // 076: d2f
      // 077: ldc2_w 2087204915227143940
      // 07a: lload 3
      // 07b: pop2
      // 07c: pop2
      // 07d: invokestatic java/lang/Float.valueOf (F)Ljava/lang/Float;
      // 080: areturn
      // 081: ldc2_w 2087289366338088092
      // 084: lload 3
      // 085: pop2
      // 086: pop2
      // 087: checkcast java/lang/Throwable
      // 08a: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08d: athrow
      // 08e: aload 0
      // 08f: ldc2_w 2086145061707873998
      // 092: lload 3
      // 093: pop2
      // 094: pop2
      // 095: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 098: instanceof java/lang/Long
      // 09b: iload 5
      // 09d: ifeq 0d9
      // 0a0: ifeq 0cc
      // 0a3: goto 0b3
      // 0a6: ldc2_w 2087289366338088092
      // 0a9: lload 3
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: checkcast java/lang/Throwable
      // 0af: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b2: athrow
      // 0b3: dload 1
      // 0b4: d2l
      // 0b5: ldc2_w 2083888459247842576
      // 0b8: lload 3
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 0be: areturn
      // 0bf: ldc2_w 2087289366338088092
      // 0c2: lload 3
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast java/lang/Throwable
      // 0c8: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0cb: athrow
      // 0cc: aload 0
      // 0cd: ldc2_w 2086145061707873998
      // 0d0: lload 3
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d6: instanceof java/lang/Integer
      // 0d9: iload 5
      // 0db: ifeq 117
      // 0de: ifeq 10a
      // 0e1: goto 0f1
      // 0e4: ldc2_w 2087289366338088092
      // 0e7: lload 3
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast java/lang/Throwable
      // 0ed: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f0: athrow
      // 0f1: dload 1
      // 0f2: d2i
      // 0f3: ldc2_w 2088746752465952671
      // 0f6: lload 3
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0fc: areturn
      // 0fd: ldc2_w 2087289366338088092
      // 100: lload 3
      // 101: pop2
      // 102: pop2
      // 103: checkcast java/lang/Throwable
      // 106: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 109: athrow
      // 10a: aload 0
      // 10b: ldc2_w 2086145061707873998
      // 10e: lload 3
      // 10f: pop2
      // 110: pop2
      // 111: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 114: instanceof java/lang/Short
      // 117: iload 5
      // 119: ifeq 156
      // 11c: ifeq 149
      // 11f: goto 12f
      // 122: ldc2_w 2087289366338088092
      // 125: lload 3
      // 126: pop2
      // 127: pop2
      // 128: checkcast java/lang/Throwable
      // 12b: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12e: athrow
      // 12f: dload 1
      // 130: d2i
      // 131: i2s
      // 132: ldc2_w 2085287741010889467
      // 135: lload 3
      // 136: pop2
      // 137: pop2
      // 138: invokestatic java/lang/Short.valueOf (S)Ljava/lang/Short;
      // 13b: areturn
      // 13c: ldc2_w 2087289366338088092
      // 13f: lload 3
      // 140: pop2
      // 141: pop2
      // 142: checkcast java/lang/Throwable
      // 145: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 148: athrow
      // 149: aload 0
      // 14a: ldc2_w 2086145061707873998
      // 14d: lload 3
      // 14e: pop2
      // 14f: pop2
      // 150: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 153: instanceof java/lang/Byte
      // 156: iload 5
      // 158: ifeq 181
      // 15b: ifeq 18b
      // 15e: goto 16e
      // 161: ldc2_w 2087289366338088092
      // 164: lload 3
      // 165: pop2
      // 166: pop2
      // 167: checkcast java/lang/Throwable
      // 16a: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 16d: athrow
      // 16e: dload 1
      // 16f: d2i
      // 170: i2b
      // 171: goto 181
      // 174: ldc2_w 2087289366338088092
      // 177: lload 3
      // 178: pop2
      // 179: pop2
      // 17a: checkcast java/lang/Throwable
      // 17d: invokestatic org/rusherhack/core/setting/NumberSetting.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 180: athrow
      // 181: ldc2_w 2085809912697559789
      // 184: lload 3
      // 185: pop2
      // 186: pop2
      // 187: invokestatic java/lang/Byte.valueOf (B)Ljava/lang/Byte;
      // 18a: areturn
      // 18b: aconst_null
      // 18c: areturn
   }

   public NumberSetting<T> onChange(Runnable var1) {
      return (NumberSetting<T>)super.onChange(var1);
   }

   public T parseValue(String var1, boolean var2) {
      long var3 = b ^ 92071397189812L;
      String var7 = var1;
      NumberSetting var9 = this;

      try {
         long var10002 = -8138684844571466234L;
         double var10001 = Double.parseDouble(var7);
         var10002 = -8138574134566506392L;
         Number var8 = var9.ɝ(var10001);

         try {
            if (var2) {
               var10002 = -8138240600095672513L;
               var9.setValue(var8);
            }
         } catch (Throwable var5) {
            long var10 = -8138395503287222427L;
            throw a(var5);
         }

         return (T)var8;
      } catch (Throwable var6) {
         return null;
      }
   }

   public NumberSetting(String var1, String var2, T var3, T var4, T var5) {
      long var6 = b ^ 61763163974176L;
      int var10002 = 5 >> 3;
      int var10010 = 2 & 5;
      super(var1, var2, (T)var3);
      boolean var10012 = true;
      long var10011 = 980628730438430242L;
      this.ń = (boolean)var10010;
      long var10009 = 979639250120902590L;
      this.Ӯ = 1.0;
      this.ɸ = (T)var4;
      this.Δ = (T)var5;
      boolean var10004 = true;
      long var11 = 981022675434462932L;
      this.Ґ = (boolean)var10002;
      long var10 = 979741706101872186L;
      this.Մ = (boolean)var10002;
   }

   public static void ĩ(int var0) {
      ɟ = var0;
   }

   public static int ū() {
      return ɟ;
   }

   public static int ȕ() {
      int var0 = ū();

      try {
         return var0 == 0 ? 81 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   private static Throwable a(Throwable var0) {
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
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = c[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 55;
               case 1 -> 23;
               case 2 -> 30;
               case 3 -> 51;
               case 4 -> 39;
               case 5 -> 27;
               case 6 -> 50;
               case 7 -> 53;
               case 8 -> 43;
               case 9 -> 31;
               case 10 -> 59;
               case 11 -> 11;
               case 12 -> 62;
               case 13 -> 24;
               case 14 -> 20;
               case 15 -> 4;
               case 16 -> 2;
               case 17 -> 57;
               case 18 -> 1;
               case 19 -> 35;
               case 20 -> 22;
               case 21 -> 61;
               case 22 -> 41;
               case 23 -> 48;
               case 24 -> 63;
               case 25 -> 36;
               case 26 -> 18;
               case 27 -> 8;
               case 28 -> 9;
               case 29 -> 19;
               case 30 -> 56;
               case 31 -> 47;
               case 32 -> 6;
               case 33 -> 0;
               case 34 -> 3;
               case 35 -> 46;
               case 36 -> 42;
               case 37 -> 52;
               case 38 -> 40;
               case 39 -> 38;
               case 40 -> 10;
               case 41 -> 32;
               case 42 -> 54;
               case 43 -> 58;
               case 44 -> 14;
               case 45 -> 12;
               case 46 -> 60;
               case 47 -> 25;
               case 48 -> 15;
               case 49 -> 34;
               case 50 -> 16;
               case 51 -> 26;
               case 52 -> 44;
               case 53 -> 13;
               case 54 -> 29;
               case 55 -> 7;
               case 56 -> 33;
               case 57 -> 17;
               case 58 -> 49;
               case 59 -> 28;
               case 60 -> 21;
               case 61 -> 5;
               case 62 -> 37;
               default -> 45;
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

            h[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      c[0] = "[f\u00071`/G|\u0005mz;W\u007fN|}(Q:\u0013zf.]z\u00071\\/Yv\u0005mA?@`\tqu";
      c[1] = boolean.class;
      h[1] = "java/lang/Boolean";
      c[2] = double.class;
      h[2] = "java/lang/Double";
      c[3] = "\u0001t>;A\f\n{/t;\b\u0019z?;\r\f\u000e";
      c[4] = ".\u000b\u0014'{K2\u0011\u0016{a_\"\u0012]jfL$W\u0000l}J(\u0017\u0014'Z[5\r\u001agn";
      c[5] = ")HGA#>\"GV\u000eB0)LRT";
      c[6] = void.class;
      h[6] = "java/lang/Void";
      c[7] = "\u007fPf`>UsXg+w]oPe`\u0013IsQ[<0WuKb8<";
      c[8] = "$#o)Lb/,~f,{# |:";
      c[9] = "\u0006LCB)$\nDB\t`,\u0016L@B\u00048\nMk\u0000+&\u0000MZ";
      c[10] = "\u0010J1\\\u000f\u001e\fP3\u0000\u0015\n\u001cSx\u0011\u0012\u0019\u001a\u0016%\u0017\t\u001f\u0016V1\\?\u0004\u0010T3\u0013\u00138\u001aL\"\u001b\u0013\f";
      c[11] = ",$\u0015s\f\u0012#=\u0017<f\u0003%,\u000esN )7\u000esV";
      c[12] = "'zTJ3,,uE\u0005N4?rLL";
      c[13] = "=l>S\u000b0!v<\u000f\u0011$1uw\u001e\u0016770,\t\u0010)!0\u0014\u001c\r-\u0007j0\u0011\n";
      c[14] = "LzWNeqGuF\u0001\u0019hHu@M'x";
      c[15] = "_Le\u0004u&TCtK\u001f%@O\u007f\u0000";
      c[16] = "\fM\u0013bqt\u0012E\t-9t\bO\u0011j0oHn\nl3d\u0007B6v/q\nE\u0000q";
      c[17] = "D8\u0001j{>O7\u0010%\u0013>A8\u0003";
      c[18] = float.class;
      h[18] = "java/lang/Float";
      c[19] = "Xc\u0005\u0010\u0011!Sl\u0014_v#Fg\u0014\u0014M";
      c[20] = int.class;
      h[20] = "java/lang/Integer";
      c[21] = "z\u001fB7\u0006\u001cq\u0010Sxj\td\u001b";
      c[22] = byte.class;
      h[22] = "java/lang/Byte";
      c[23] = "Xd\u001b\u000f\u0004\u0002Sk\n@f\u0001\\b";
      c[24] = long.class;
      h[24] = "java/lang/Long";
      c[25] = "i{|\u0005\"<btmJ_8lh~";
      c[26] = short.class;
      h[26] = "java/lang/Short";
      c[27] = "-,0+>)3$*dv)).2#\u007f2i\u000e)$c)*(4";
      c[28] = ",_EV\u0007Q0EG\n\u001dE F\f\u001b\u0019M&CVV\u0014T*\u0003W\f\u001cH0\u0003M\u001a\u001fA YQV%H\"TG\n<J3XV";
      c[29] = "{K\u0007>uhhWX$Jy{K\u0019,\ri\u0012\u0016\u0016?$?,_\u0002 u\u0007{K\u0007>uhhWX$J";
      c[30] = "MIJ?4NE[\u0005lD\\HTIl\u0003L!][f(SSMQdz\"MIJ?4NE[\u0005lD";
      c[31] = "zXdf\rT\u007fLc\u0003ȝ-!\u001eiy\\Kn\u001deb";
      c[32] = "G\u0013]fz\u001e\u0002\u0010K \u0017\u0011\u0001iF~}\u001d\u0000/E y\u001eD\u0013@zkp";
      c[33] = "g\"t=UF`x$14J15\u0013dPX1Iq7\rI0 /pMY\\";
      c[34] = ";-\u0015~\u0003)#.\u000bpd=Yb\ri\u000e{#(\u0005n\u001e\u0011i+\u0013d\u000ek##\u0014td";
      c[35] = "~UkN*6{Al+-)PMlM%\"\u001bLtB8vzS9H2O~UkN*6{Al+";
      c[36] = "5:g~(vj<3\u007fN+p\u0019$g(\u0012q::a2+u6_~u$eec{/6\u000b";
      c[37] = "w_\u0007Tm\fyQ_YT\u0010sJ\u001aW\u0013\u0000\u001a@\u0004B$\u0015'@\u0000\\nnw_\u0007Tm\fyQ_YT";
      c[38] = ".\u0015U8u8q\u0013\u00019\u0013k}\b$=Q\u007fw\u00125<raq\b\f8~\u0004-H\u000b;~jhK\u001d}\u0013";
      c[39] = "\u0007W\u0017~+wBT\u00018FvW\u00178x\u0000d_\u0001\u001cyF'\u0004\b\u000b2 h\u0007\u0004\u0010\u0003";
      c[40] = "?F\u0006\u0011w,1D\u0015\u0018\u001c(i\u0002\t\u001e\u001ck|\u0001\u0001J\"\"h\u001ePr% p\u0011WLl4o@oKn,`GQ\u0002z31\u007f";
      c[41] = "\u0004\bN\u001f \u0006\u0001\u001cIz;\u0012\u001d<M\u0001+\u0005\u0000\b\\\u001b'\u0019a@Y\u001d*\u0015\u001b\nQ\u001a:\u007f\u0004\bN\u001f \u0006\u0001\u001cIz";
      c[42] = "&bX\u0007\u0000a#v_b\u0007~\bz_\u0004\u000fuCs\u000fXX$'tO\r\u0012\u0018&bX\u0007\u0000a#v_b";
      c[43] = "u\u0018)\u0019Zwp\f.|Acl>.\u0018Gc\u0010Y5\u0002T6.\u0010!\u001d\u0005\u000e,^;\u001c@h \\>A:";
      c[44] = "\u000bI\u0013y\u0013f\u000e]\u0014\u001cӫ\u001f\u0010\n\u0013rM#\u0015P\u0001";
      c[45] = "\u0004\be-F%\u0014A'>|>\r\u0015#8;.d\u00109%F%\u0000L!j\u0017@\u0004\be-F%\u0014A'>|";
      c[46] = "$EY[6\\!Q^>.L;FZ`?A<P7\u000e/B+WMD'E;=I\u00058K\u007f\u0001L_*%\u007f\u0003TDgC0\u0000X_V";
      c[47] = "\\Nd~\u0005\u0000YZc\u001b\u001e\u0014Ehc\u007f\u0018\u00149\u000fxe\u000bA\u0007FlzZyG\rdu[EBWv\u001b\u001bBWX4'\u001e\u0018E66%\u0019\u0019CP:'\u001cD9";
      c[48] = "|\u001d{D^uu\u0007~\u0006$2\u007f\u0004{Tc\"\u0016\f:ZBqx\u0005lVCL|\u001d{D^uu\u0007~\u0006$";
      c[49] = "oO\u0007i\u0006k+OFh6z7M]zJ\u0014l\r\u0001\u007fZ}2JAo6$)PRyLn!WB\u0013";
      c[50] = "`~y\u000bR0ej~n[I?aj\u0013H&4yn\u00122sb{j\u0014]xz\u007fkn";
      c[51] = "_\u001euf\u0013$Z\nr\u0003\b0F={d\u000e9V=vy\u00124^\u0007ins#\u0001\bu=O&[\u001a\u001bf\u000b3_\u0006bc\u001f4:";
      c[52] = "o;\rM\\iha]A=q9,j\u0014Yw9P\bG\u0004f89V\u0000DvTl\n\u0001]p2`\b\u0004\u0000\n";
      c[53] = "\u000e`\u001du4\u0017Ac\u0011n\u0005\u001dW#\u0014kh/Y:\u0003b\u0005HB \u00107;\u0001V?A\u000f";
      c[54] = "G.(3qwB:/Vŝ\u000e\\m(8/2Y7:";
      c[55] = "WM\u0017+.TRY\u0010N\u0002lim=\u0007\u001fz|r#\u000b\u0007q2\n\u0001q4\u001dMN\u000105";
      c[56] = "Q+qy\u001e{T?v\u001cҘ\u0002\r!arF<D5~#";
      c[57] = ";k\u0016H\u001fk>\u007f\u0011-Ş\u00123|\u001fA\u000e`#v\u001d\u0013\u007f.`o\u0018W\u0019\"bjE-";
      c[58] = "\u001bX\u00124kLU\f\\8\u0019Q$B\u00151w\u000e\u0018GO#\u0019";
      c[59] = "\u000e.%aBn\u000b:\"\u0004ծ\u0017\u0015m%j\u001c+\u001077";
      c[60] = "2\nbG\u0014g7\u001ee\"\u000fs+2mN\u0018s1rr\u0019\u001apiNwC\b\u001e2\nbG\u0014g7\u001ee\"";
      c[61] = "WM.HPiRY)-ά\u0010\f\u000b#W\u0001vC\b/L";
      c[62] = "\u0003\u0014\u0006X)7\u0010\bYB\u0016 \u0003\n\u001eJZ?\u0017\u001a\u0001J\u0016h\u0013\u0017\u000fMl\"\u001b\u0010\u001f'/*\u0014\u001e]\u0019f>\u000bOe";
      c[63] = "6\u000e\u0016\\143\u001a\u00119ȄMj\u0004\u0006Wis#\u0010\u0019\u0006Qsm\u0015\u0002\b7<n\u0019\u00199";
      c[64] = "y{a<=\u001a|ofY&\u000e`]n\"<\t}gn%,cv2na2\u0004!>n6]\u0006dmj9$\u0003pj\u000f";
      c[65] = "wR\u0006\u0007~^}\u001b\u0004\u0018\u001cZpG\u001b\u0015[J\u0019CW\u001drMcJX\bs$wR\u0006\u0007~^}\u001b\u0004\u0018\u001c";
      c[66] = "![KJ\u000e\f$OL/ču)LBC\u001f\u00079F@\u0011n";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = c[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            c[var4] = var5;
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = h[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               c[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     c[var4] = var13;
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
               var12 = b(411989512605797L, 0L);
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
      Object var5 = c[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = h[var4];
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
               c[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(411989512605797L, 0L);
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
                     c[var4] = var19;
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
               var23 = b(411989512605797L, 0L);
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
         if (var8 != 209 && var8 != 229 && var8 != 202 && var8 != 'V') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'T') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 209) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 229) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 202) {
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
         throw new RuntimeException("org/rusherhack/core/setting/NumberSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
