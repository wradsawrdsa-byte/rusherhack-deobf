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
import java.util.LinkedHashSet;
import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.local.LocalAccess;

public class StringSetting extends Setting<String> {
   private final LinkedHashSet<String> ȓ;
   private boolean ª;
   private static final long b = C_D10D50.a(3830140909450426223L, 415104552321719491L, MethodHandles.lookup().lookupClass()).a(239611837656134L);
   private static final Object[] h = new Object[43];
   private static final String[] i = new String[43];

   public LinkedHashSet<String> getOptions() {
      long var1 = b ^ 135741631061598L;
      long var10001 = -5143656607327889133L;
      return this.ȓ;
   }

   @Override
   public JsonElement serializeValue() {
      long var1 = b ^ 5074233715103L;
      long var10003 = 1104371554178575124L;
      return new JsonPrimitive((String)this.getValue());
   }

   public StringSetting onChange(Runnable var1) {
      return (StringSetting)super.onChange(var1);
   }

   public void setValue(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/StringSetting.b J
      // 03: ldc2_w 92717552314216
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4492184647374851373
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 5
      // 18: ldc2_w -4492304658708619227
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/core/setting/StringSetting.ȓ Ljava/util/LinkedHashSet;
      // 21: ldc2_w -4491484318874055454
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual java/util/HashSet.isEmpty ()Z
      // 2a: iload 4
      // 2c: ifeq 59
      // 2f: ifne 58
      // 32: goto 42
      // 35: ldc2_w -4491849003478165727
      // 38: lload 2
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: bipush 4
      // 43: bipush 5
      // 44: ixor
      // 45: dup
      // 46: dup
      // 47: pop2
      // 48: goto 5c
      // 4b: ldc2_w -4491849003478165727
      // 4e: lload 2
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: bipush 0
      // 59: bipush 1
      // 5a: dup
      // 5b: pop2
      // 5c: istore 0
      // 5d: iload 4
      // 5f: ifeq d0
      // 62: iload 0
      // 63: ifeq ca
      // 66: goto 76
      // 69: ldc2_w -4491849003478165727
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: aload 5
      // 78: ldc2_w -4492304658708619227
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: getfield org/rusherhack/core/setting/StringSetting.ȓ Ljava/util/LinkedHashSet;
      // 81: ldc2_w -4493449168580899379
      // 84: lload 2
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual java/util/HashSet.iterator ()Ljava/util/Iterator;
      // 8a: astore 0
      // 8b: aload 0
      // 8c: ldc2_w -4491954112413090417
      // 8f: lload 2
      // 90: pop2
      // 91: pop2
      // 92: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 97: ifeq c9
      // 9a: aload 0
      // 9b: ldc2_w -4492582296900290344
      // 9e: lload 2
      // 9f: pop2
      // a0: pop2
      // a1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // a6: checkcast java/lang/String
      // a9: dup
      // aa: astore 6
      // ac: aload 1
      // ad: ldc2_w -4492531661195581434
      // b0: lload 2
      // b1: pop2
      // b2: pop2
      // b3: checkcast java/lang/String
      // b6: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // b9: ifeq 8b
      // bc: aload 5
      // be: iload 4
      // c0: ifeq a6
      // c3: aload 6
      // c5: invokespecial org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // c8: return
      // c9: return
      // ca: aload 5
      // cc: aload 1
      // cd: invokespecial org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // d0: return
   }

   public StringSetting setDescription(String var1) {
      return (StringSetting)super.setDescription(var1);
   }

   public StringSetting(String var1, String var2) {
      this(var1, "", var2);
   }

   public StringSetting setNameVisible(boolean var1) {
      long var2 = b ^ 39647354532241L;
      long var10003 = 6295198904432285825L;
      this.ª = var1;
      return this;
   }

   public boolean isNameVisible() {
      long var1 = b ^ 4463049229201L;
      long var10001 = 2692354387108440705L;
      return this.ª;
   }

   public StringSetting onChange(Consumer<String> var1) {
      return (StringSetting)super.onChange(var1);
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
      // 00: getstatic org/rusherhack/core/setting/StringSetting.b J
      // 03: ldc2_w 43828324059104
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2391059660477424667
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.ʴ ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 2391323133075563605
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual com/google/gson/JsonElement.isJsonPrimitive ()Z
      // 21: iload 4
      // 23: ifne 75
      // 26: ifne 4d
      // 29: goto 39
      // 2c: ldc2_w 2387414328360253353
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: bipush 3
      // 3a: bipush 4
      // 3b: iand
      // 3c: bipush 1
      // 3d: dup
      // 3e: pop2
      // 3f: ireturn
      // 40: ldc2_w 2387414328360253353
      // 43: lload 2
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: aload 0
      // 4e: ldc2_w 2391407971705072276
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: invokevirtual com/google/gson/JsonElement.getAsJsonPrimitive ()Lcom/google/gson/JsonPrimitive;
      // 57: iload 4
      // 59: ifne 8d
      // 5c: ldc2_w 2390851791111894115
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: invokevirtual com/google/gson/JsonPrimitive.isString ()Z
      // 65: goto 75
      // 68: ldc2_w 2387414328360253353
      // 6b: lload 2
      // 6c: pop2
      // 6d: pop2
      // 6e: checkcast net/minecraft/class_151
      // 71: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 74: athrow
      // 75: ifne 8c
      // 78: bipush 3
      // 79: bipush 3
      // 7a: ixor
      // 7b: bipush 1
      // 7c: dup
      // 7d: pop2
      // 7e: ireturn
      // 7f: ldc2_w 2387414328360253353
      // 82: lload 2
      // 83: pop2
      // 84: pop2
      // 85: checkcast net/minecraft/class_151
      // 88: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8b: athrow
      // 8c: aload 0
      // 8d: ldc2_w 2390838276028161977
      // 90: lload 2
      // 91: pop2
      // 92: pop2
      // 93: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 96: dup
      // 97: astore 0
      // 98: ifnonnull af
      // 9b: bipush 5
      // 9c: bipush 3
      // 9d: ishr
      // 9e: bipush 1
      // 9f: dup
      // a0: pop2
      // a1: ireturn
      // a2: ldc2_w 2387414328360253353
      // a5: lload 2
      // a6: pop2
      // a7: pop2
      // a8: checkcast net/minecraft/class_151
      // ab: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ae: athrow
      // af: aload 1
      // b0: aload 0
      // b1: ldc2_w 2391027867931077505
      // b4: lload 2
      // b5: pop2
      // b6: pop2
      // b7: checkcast java/lang/String
      // ba: invokevirtual org/rusherhack/core/setting/StringSetting.setValue (Ljava/lang/String;)V
      // bd: bipush 3
      // be: bipush 5
      // bf: iand
      // c0: dup
      // c1: dup
      // c2: pop2
      // c3: ireturn
   }

   public String parseValue(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/StringSetting.b J
      // 03: ldc2_w 133224104045099
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 5542700396811829136
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 11: istore 5
      // 13: aload 0
      // 14: astore 6
      // 16: aload 6
      // 18: ldc2_w 5542538949277756774
      // 1b: lload 3
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/core/setting/StringSetting.ȓ Ljava/util/LinkedHashSet;
      // 21: ldc2_w 5541723007487492513
      // 24: lload 3
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual java/util/HashSet.isEmpty ()Z
      // 2a: iload 5
      // 2c: ifeq 59
      // 2f: ifne 58
      // 32: goto 42
      // 35: ldc2_w 5542403200392190562
      // 38: lload 3
      // 39: pop2
      // 3a: pop2
      // 3b: checkcast net/minecraft/class_151
      // 3e: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 41: athrow
      // 42: bipush 5
      // 43: bipush 2
      // 44: ishr
      // 45: dup
      // 46: dup
      // 47: pop2
      // 48: goto 5c
      // 4b: ldc2_w 5542403200392190562
      // 4e: lload 3
      // 4f: pop2
      // 50: pop2
      // 51: checkcast net/minecraft/class_151
      // 54: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 57: athrow
      // 58: bipush 0
      // 59: bipush 1
      // 5a: dup
      // 5b: pop2
      // 5c: istore 0
      // 5d: iload 0
      // 5e: iload 5
      // 60: ifeq e2
      // 63: ifeq e1
      // 66: goto 76
      // 69: ldc2_w 5542403200392190562
      // 6c: lload 3
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast net/minecraft/class_151
      // 72: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 75: athrow
      // 76: aload 6
      // 78: ldc2_w 5542538949277756774
      // 7b: lload 3
      // 7c: pop2
      // 7d: pop2
      // 7e: getfield org/rusherhack/core/setting/StringSetting.ȓ Ljava/util/LinkedHashSet;
      // 81: ldc2_w 5541436005843107982
      // 84: lload 3
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual java/util/HashSet.iterator ()Ljava/util/Iterator;
      // 8a: astore 0
      // 8b: aload 0
      // 8c: ldc2_w 5542368672554922188
      // 8f: lload 3
      // 90: pop2
      // 91: pop2
      // 92: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 97: ifeq df
      // 9a: aload 0
      // 9b: ldc2_w 5540563672162383259
      // 9e: lload 3
      // 9f: pop2
      // a0: pop2
      // a1: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // a6: checkcast java/lang/String
      // a9: dup
      // aa: astore 7
      // ac: aload 1
      // ad: ldc2_w 5540693321872926021
      // b0: lload 3
      // b1: pop2
      // b2: pop2
      // b3: checkcast java/lang/String
      // b6: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // b9: ifeq 8b
      // bc: iload 2
      // bd: iload 5
      // bf: ifeq b9
      // c2: ifeq dc
      // c5: aload 6
      // c7: aload 7
      // c9: invokespecial org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // cc: goto dc
      // cf: ldc2_w 5542403200392190562
      // d2: lload 3
      // d3: pop2
      // d4: pop2
      // d5: checkcast net/minecraft/class_151
      // d8: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // db: athrow
      // dc: aload 7
      // de: areturn
      // df: aconst_null
      // e0: areturn
      // e1: iload 2
      // e2: ifeq fb
      // e5: aload 6
      // e7: aload 1
      // e8: invokespecial org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // eb: goto fb
      // ee: ldc2_w 5542403200392190562
      // f1: lload 3
      // f2: pop2
      // f3: pop2
      // f4: checkcast net/minecraft/class_151
      // f7: invokestatic org/rusherhack/core/setting/StringSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // fa: athrow
      // fb: aload 1
      // fc: areturn
   }

   public void addOptions(String... var1) {
      long var2 = b ^ 74018754284845L;
      long var10001 = -6058124675435967904L;
      LinkedHashSet var6 = this.ȓ;
      List var7 = b<"c">(var1, -6058199237971333760L, var2);
      long var10002 = -6057954937945017789L;
      var6.addAll(var7);
   }

   public StringSetting setHidden(boolean var1) {
      return (StringSetting)super.setHidden(var1);
   }

   public StringSetting setShouldSerialize(boolean var1) {
      return (StringSetting)super.setShouldSerialize(var1);
   }

   public StringSetting(String var1, String var2, String var3) {
      int var10004 = 3 >> 2;
      boolean var10006 = true;
      String[] var6 = new String[var10004];
      var10006 = true;
      this(var1, var2, var3, var6);
   }

   @Override
   public String getDisplayValue() {
      long var1 = b ^ 40051990641194L;
      long var10001 = 6694219195050457249L;
      return (String)this.getValue();
   }

   public StringSetting(String var1, String var2, String var3, String... var4) {
      long var5 = b ^ 22278895363739L;
      int var10002 = 3 >> 1;
      super(var1, var2, var3);
      this.ȓ = new LinkedHashSet<>();
      boolean var10004 = true;
      long var10003 = 24552373598949259L;
      this.ª = (boolean)var10002;
      long var10001 = 25720491573961174L;
      LinkedHashSet var9 = this.ȓ;
      List var10 = b<"c">(var4, 25514128299230774L, var5);
      long var11 = 25760485615606261L;
      var9.addAll(var10);
   }

   public StringSetting setVisibility(BooleanSupplier var1) {
      return (StringSetting)super.setVisibility(var1);
   }

   static {
      a();
   }

   private static class_151 a(class_151 var0) {
      return var0;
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
               case 0 -> 49;
               case 1 -> 60;
               case 2 -> 44;
               case 3 -> 41;
               case 4 -> 28;
               case 5 -> 23;
               case 6 -> 55;
               case 7 -> 7;
               case 8 -> 20;
               case 9 -> 24;
               case 10 -> 30;
               case 11 -> 9;
               case 12 -> 47;
               case 13 -> 59;
               case 14 -> 26;
               case 15 -> 50;
               case 16 -> 38;
               case 17 -> 6;
               case 18 -> 61;
               case 19 -> 17;
               case 20 -> 25;
               case 21 -> 58;
               case 22 -> 43;
               case 23 -> 29;
               case 24 -> 56;
               case 25 -> 39;
               case 26 -> 12;
               case 27 -> 40;
               case 28 -> 37;
               case 29 -> 3;
               case 30 -> 2;
               case 31 -> 1;
               case 32 -> 52;
               case 33 -> 22;
               case 34 -> 53;
               case 35 -> 0;
               case 36 -> 13;
               case 37 -> 10;
               case 38 -> 18;
               case 39 -> 34;
               case 40 -> 5;
               case 41 -> 45;
               case 42 -> 63;
               case 43 -> 32;
               case 44 -> 35;
               case 45 -> 48;
               case 46 -> 14;
               case 47 -> 31;
               case 48 -> 21;
               case 49 -> 54;
               case 50 -> 11;
               case 51 -> 51;
               case 52 -> 46;
               case 53 -> 42;
               case 54 -> 16;
               case 55 -> 36;
               case 56 -> 8;
               case 57 -> 62;
               case 58 -> 4;
               case 59 -> 19;
               case 60 -> 33;
               case 61 -> 15;
               case 62 -> 57;
               default -> 27;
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
      h[0] = "A5BAW\t]/@\u001dM\u001dM,\u000b\fJ\u000eKiV\nQ\bG)BAv\b\\.K\bv\u0019Z3L\u0001B";
      h[1] = "\u0013f*eYT\u0018i;*%M\u0017i=f\u001b]";
      h[2] = "9=X%})22Ij\u00001!5@#";
      h[3] = boolean.class;
      i[3] = "java/lang/Boolean";
      h[4] = "\u0006m[X(\u0007\u0018eA\u0017`\u0007\u0002oYPi\u001cBNBVj\u0017\rb~Lv\u0002\u0000eHK";
      h[5] = "|rE\u000fo+bz_@\r7xxV\n\t?e{`\u000b5";
      h[6] = "X\u000e_\u0012\u0013eF\u0006E]tdW\u001dH\u0007Rb";
      h[7] = "zV\u0001\u0004k(qY\u0010K\n&zR\u0014\u0011";
      h[8] = "yjZQ{ZepX\raNus\u0013\u001cf]s6N\u001a}[\u007fvZQK@ytX\u001eg|slI\u0016gH";
      h[9] = "q\u0000\bx\u0010\u0016q\u0000\u001f$\u001c\u0019kK\u001f:\u001c\fl:McL";
      h[10] = "-\u0014K\u000b1r1\u000eIW+f!\r\u0002F,u'H_@7s+\bK\u000b\u0010b6\u0012EK$";
      h[11] = "\u0001[jkq\u0018\u001fSp$9\u0018\u0005Yhc0\u0003Eysd,\u0018\u0006_n";
      h[12] = "_HXz\u0018DA@B5u^YEKxBXZG";
      h[13] = "`:L}[U~2V29Iy/";
      h[14] = "U\u000eu]\r, .~R\u001ccA uY\u001895";
      h[15] = void.class;
      i[15] = "java/lang/Void";
      h[16] = "X\r1\u0007wDT\u00050L>LH\r2\u0007ZXT\f\u0019EuF^\f(";
      h[17] = "\u0010065R\"\u001c87~\u001b*\u0000055\u007f>\u001c1\u000bi\\ \u001a+2mP";
      h[18] = "U&nhyW\u00142m\u0007nF\u0014\u0004q`hO\u0004\u0004|}tB\f>cj\u0015\u0011\f$t\u007f.A\u0018$`\u0007(R\u00170}{iF\u0014_";
      h[19] = "1\u0006\u0012>)\u00128\u0005Q<G\u00056\u0016&.\u001c\u0016!\u000b\t:GPc\u0015\fe'\t9\u000b\u0015U";
      h[20] = "QwM\u0004r$\u0010cNk¼XVjI\u000efc\u0006~I\u001a";
      h[21] = "\u0000\u0000H#\u001apG\u000fU~e(G\u000bPq\u0019.Af\u0016`\b,K\u0002\u0012~\u0007/;";
      h[22] = "?My5#8qL|%\u001cimQK=x{m-(hwz=Sh.dy\u0000";
      h[23] = "|\u0013g\u0015\u0005h=\u0007dz\u0012y=&u\u0001\u0002n \u0012d\u001b\u000erAP \u0005\n$!\tz\u001b\u0013\u0014|\u0013g\u0015\u0005h=\u0007dz";
      h[24] = "\u0001S\u00143/\u0003X\t\n*\u001f\u000eB\u0016\u00024d\"T\r\f*r(R\u0010\u0006P%[D\b[0|\u0001Z\u0011kj{\u0018^\u0013P:o\u0018Jk";
      h[25] = "HQtA58LO{BE:\u0019Ye$x`\u001fU$Z8&\fV\u0019";
      h[26] = "\u000e-JF37\u0007.\tD].\u001f\u0003LJ;\u0017\u001e RL!.\u001a,7\u001794\u00019\fG-4\u0015A";
      h[27] = "X:T)a]Q9\u0017+\u000fJ_*`9M^U0q8n@S*H<b%Y<\u0010#uYUg\u0017+\u000f";
      h[28] = "|6rk`Fpmuc\u001a[l\u00077p{\\x\\qna_og!zaK\u0017";
      h[29] = "S\u001b<3Gh\u0012\u000f?\\Py\u0012<\"'J~\u000f\u0006\" Z\u0014U\t\" [y\u0002\u001cx<+)\u0017\u001d,0Wh\u0003\u001eC";
      h[30] = "(f\u0018\u0018\u001bfir\u001bw\fwiA\u000e\u0013\nw\u0015%_\b\u0014*u|\u0005\u0016\r\u001a|y\u000b\fK`v\"\u001b\rw";
      h[31] = "#2I[&Cg.\\UDˀ\u001ezWR!\u0004%*CR5|";
      h[32] = "\u001e\u0013%.4n\u001a\r*-DjK\u0010\u000e&4v\"Q,0!r\u0019\u0001805\n";
      h[33] = "zN4\"!i;Z7M*s\fW\"+\"xG\b;-#d9J:.=\u0015zN4\"!i;Z7M";
      h[34] = "!%\u0011;\u00103jr\u0001/a.~C[#\\,s)\u0007fZw\u0010r\f$\u00058j9[4\u0011I";
      h[35] = "\n|rwM\bKhq\u0018Ht\t|l)XM^8a#!JNd<a\u0018\u001d\ni6\u0018";
      h[36] = "\u000b8ad5\\J,b\u000b!IL:sU0DK,\u001e1a_Uq~h;ALA$o\"ENzt{\"Q6{&t:\u0010V\"|j# ";
      h[37] = "\u001b\u0017r[$uZ\u0003q4ɓ\t\u001d\bo\u000f70Z\u0007rR";
      h[38] = "K4P4Q+\f;Mi.{\u001c>{kJ\u0012@(BnTx\fc\tm.(\u0014)Ww\u0015x\u0000)C\u000f";
      h[39] = "9<\u0002!<U} \u0017/^\u000b\u0004t\u001c(;\u0012?$\b(/j";
      h[40] = "9\u0019jT96x\ri;2,O\u0000|]:'\u0004Y%\u0003/vu_dE%J9\u0019jT96x\ri;";
      h[41] = "R6\rn\n\u0017\u00159\u00103uO\u0012\u001d\n-\t_ij\u000b.\u0010VR:\u001f.\u0004.";
      h[42] = "9U^\u001cw-xA]s`<xl@\u001fw<b,\u001b\u0017`4|\u0017K\u0003` \u0004\u0011X\ft=xPL\u000f\u001b";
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
               var12 = b(520088075463380L, 0L);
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
               var23 = b(520088075463380L, 0L);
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
               var23 = b(520088075463380L, 0L);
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
         if (var8 != 200 && var8 != 226 && var8 != 'L' && var8 != 'Z') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 's') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'c') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 200) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 226) {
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
         throw new RuntimeException("org/rusherhack/core/setting/StringSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
