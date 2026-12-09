package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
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
import net.minecraft.class_1792;
import net.minecraft.class_1887;
import net.minecraft.class_5321;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public record C_6CC4C4() implements JsonSerializable {
   private final int a;
   private final int Ѐ;
   private final Object2IntOpenHashMap<class_5321<class_1887>> ԍ;
   private final int ƈ;
   private final class_1792 Ǫ;
   private final class_1792 À;
   private final class_1792 ƞ;
   private static final long b = C_D10D50.a(-5889107214818173710L, 7103050245756068197L, MethodHandles.lookup().lookupClass()).a(208711978531939L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[88];
   private static final String[] h = new String[88];

   public Object2IntOpenHashMap<class_5321<class_1887>> Α() {
      long var1 = b ^ 19588183417721L;
      long var10001 = -8622183915109300531L;
      return this.ԍ;
   }

   public class_1792 Ѿ() {
      long var1 = b ^ 1133364656760L;
      long var10001 = 5857821390846568055L;
      return this.Ǫ;
   }

   public int Ď() {
      long var1 = b ^ 89521711038084L;
      long var10001 = 6173567331958731478L;
      return this.ƈ;
   }

   public JsonElement ι() {
      long var1 = b ^ 104870226686327L;
      int var10000 = b<"l">(-7331614397735852988L, var1);
      JsonObject var10 = new JsonObject();
      short var10001 = 8212;
      long var10002 = 5809162431471077387L ^ var1;
      short var10004 = 18460;
      long var10005 = 5468697197729783808L ^ var1;
      short var17 = 20492;
      long var10006 = 8350169757439539225L ^ var1;
      short var10008 = 13321;
      long var10009 = 9107730574222154769L ^ var1;
      short var10010 = 10441;
      long var10011 = 1813345365715665106L ^ var1;
      b<"Ú">(
         var10,
         b<"l">("<enc:1ae2b0d0>", -7329932003095387957L, var1),
         b<"l">(
            b<"Ú">(b<"ó">(-7331341594705192005L, var1), b<"¢">(this, -7330602479994802824L, var1), -7330336688792560466L, var1), -7330436999894092391L, var1
         ),
         -7324277077608646380L,
         var1
      );
      b<"Ú">(
         var10,
         b<"l">("<enc:9b43134>", -7324481190400584492L, var1),
         b<"l">(b<"¢">(this, -7331850668915766446L, var1), -7323477517123759387L, var1),
         -7324554822231268867L,
         var1
      );
      b<"Ú">(
         var10,
         b<"l">("qHaBlIVBQHnA", -7329932003095387957L, var1),
         b<"l">(
            b<"Ú">(b<"ó">(-7331341594705192005L, var1), b<"¢">(this, -7324253814089976435L, var1), -7330336688792560466L, var1), -7330436999894092391L, var1
         ),
         -7324277077608646380L,
         var1
      );
      b<"Ú">(
         var10,
         b<"l">("{>k4f?\\\\4[>d7E:p\\u000Bz2k>", -7324481190400584492L, var1),
         b<"l">(b<"¢">(this, -7322882895951299291L, var1), -7323477517123759387L, var1),
         -7324554822231268867L,
         var1
      );
      b<"Ú">(
         var10,
         b<"l">("YmowT", -7329932003095387957L, var1),
         b<"l">(
            b<"Ú">(b<"ó">(-7331341594705192005L, var1), b<"¢">(this, -7324780471760736622L, var1), -7330336688792560466L, var1), -7330436999894092391L, var1
         ),
         -7324277077608646380L,
         var1
      );
      JsonArray var5 = new JsonArray();
      int var3 = var10000;
      ObjectIterator var6;
      ObjectIterator var11 = var6 = b<"Ú">(b<"Ú">(b<"¢">(this, -7324656360979704637L, var1), -7329719554623386418L, var1), -7323190823850495149L, var1);

      while (true) {
         if (!b<"Ú">(var11, -7329779053188033704L, var1)) {
            var12 = var10;
            short var15 = 17923;
            long var10003 = 6127090738027474457L ^ var1;
            b<"Ú">(var10, b<"l">("toBuyEnchants", -7324481190400584492L, var1), var5, -7322985574696536165L, var1);
            break;
         }

         Entry var7 = (Entry)b<"Ú">(var6, -7330269111528807851L, var1);
         JsonObject var8;
         var12 = var8 = new JsonObject();

         try {
            if (var3 == 0) {
               break;
            }

            var10001 = 22624;
            var10002 = 4874994830035038333L ^ var1;
            b<"Ú">(
               var12,
               b<"l">("$E", -7324481190400584492L, var1),
               b<"Ú">(b<"Ú">((class_5321)b<"Ú">(var7, -7324182246304571701L, var1), -7324898783255141451L, var1), -7330169060940712695L, var1),
               -7324277077608646380L,
               var1
            );
            var11 = var6;
            var10004 = 28301;
            var10005 = 5551308743203260052L ^ var1;
            b<"Ú">(
               var8,
               b<"l">(";\"!\";", -7329932003095387957L, var1),
               b<"l">(b<"Ú">(var7, -7323025271392399104L, var1), -7323477517123759387L, var1),
               -7324554822231268867L,
               var1
            );
            b<"Ú">(var5, var8, -7323505494465142994L, var1);
         } catch (class_151 var9) {
            throw b<"l">(var9, -7324026314863809793L, var1);
         }
      }

      return var12;
   }

   public int Շ() {
      long var1 = b ^ 56838504552348L;
      long var10001 = -238358158116879443L;
      return this.Ѐ;
   }

   @Override
   public boolean equals(Object var1) {
      long var2 = b ^ 30602251979033L;
      int var10002 = 3 & 4;
      boolean var10004 = true;
      long var10003 = -6758971813083921775L;
      return this.ճ(var1, (boolean)var10002);
   }

   public int Ȧ() {
      long var1 = b ^ 62320162451422L;
      long var10001 = 4965622550692238843L;
      return this.a;
   }

   @Override
   public String toString() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_6CC4C4.b J
      // 003: ldc2_w 135750125909528
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 2101341242952065978
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 014: new java/util/StringJoiner
      // 017: dup
      // 018: ldc_w "{"
      // 01b: ldc2_w 2101489676671575972
      // 01e: lload 1
      // 01f: pop2
      // 020: pop2
      // 021: checkcast java/lang/String
      // 024: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 027: invokespecial java/util/StringJoiner.<init> (Ljava/lang/CharSequence;)V
      // 02a: astore 7
      // 02c: aload 4
      // 02e: ldc2_w 2105067578143298476
      // 031: lload 1
      // 032: pop2
      // 033: pop2
      // 034: getfield org/rusherhack/client/impl/C_6CC4C4.ԍ Lit/unimi/dsi/fastutil/objects/Object2IntOpenHashMap;
      // 037: dup
      // 038: astore 5
      // 03a: ldc2_w 2101139170643921825
      // 03d: lload 1
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.object2IntEntrySet ()Lit/unimi/dsi/fastutil/objects/Object2IntMap$FastEntrySet;
      // 043: ldc2_w 2103718314234491964
      // 046: lload 1
      // 047: pop2
      // 048: pop2
      // 049: invokeinterface it/unimi/dsi/fastutil/objects/ObjectSet.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectIterator; 1
      // 04e: astore 6
      // 050: istore 3
      // 051: aload 6
      // 053: ldc2_w 2101000552660030519
      // 056: lload 1
      // 057: pop2
      // 058: pop2
      // 059: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 05e: ifeq 0da
      // 061: aload 6
      // 063: ldc2_w 2101636226403345722
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 06e: checkcast it/unimi/dsi/fastutil/objects/Object2IntMap$Entry
      // 071: dup
      // 072: astore 0
      // 073: ldc2_w 2104415891630889380
      // 076: lload 1
      // 077: pop2
      // 078: pop2
      // 079: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 07e: checkcast net/minecraft/class_5321
      // 081: astore 8
      // 083: aload 0
      // 084: ldc2_w 2103259397791749743
      // 087: lload 1
      // 088: pop2
      // 089: pop2
      // 08a: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntMap$Entry.getIntValue ()I 1
      // 08f: dup
      // 090: istore 0
      // 091: iload 3
      // 092: ifne 05e
      // 095: ifle 051
      // 098: aload 7
      // 09a: aload 8
      // 09c: ldc2_w 2102726024347229376
      // 09f: lload 1
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast net/minecraft/class_5321
      // 0a5: invokestatic org/rusherhack/client/C_C69C99.ƽ (Lnet/minecraft/class_5321;)Ljava/util/Optional;
      // 0a8: ldc2_w 2105265306092131723
      // 0ab: lload 1
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: invokevirtual java/util/Optional.get ()Ljava/lang/Object;
      // 0b1: checkcast net/minecraft/class_6880
      // 0b4: iload 0
      // 0b5: ldc2_w 2102624885630778695
      // 0b8: lload 1
      // 0b9: invokedynamic l (Ljava/lang/Object;IJJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/C_6CC4C4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: ldc2_w 2101812094892403854
      // 0c1: lload 1
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 0c9: ldc2_w 2102817179525122950
      // 0cc: lload 1
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast java/lang/CharSequence
      // 0d2: invokevirtual java/util/StringJoiner.add (Ljava/lang/CharSequence;)Ljava/util/StringJoiner;
      // 0d5: pop
      // 0d6: iload 3
      // 0d7: ifeq 051
      // 0da: sipush 29567
      // 0dd: ldc2_w 207087035791481870
      // 0e0: lload 1
      // 0e1: lxor
      // 0e2: pop2
      // 0e3: pop
      // 0e4: ldc_w "[%s %s]&[%s %s]->[%s%s]"
      // 0e7: ldc2_w 2104609556946949051
      // 0ea: lload 1
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast java/lang/String
      // 0f0: getstatic org/rusherhack/client/impl/C_6CC4C4.f J
      // 0f3: l2i
      // 0f4: bipush 1
      // 0f5: dup
      // 0f6: pop2
      // 0f7: anewarray 408
      // 0fa: bipush 1
      // 0fb: dup
      // 0fc: pop2
      // 0fd: dup
      // 0fe: bipush 2
      // 0ff: bipush 5
      // 100: iand
      // 101: bipush 1
      // 102: dup
      // 103: pop2
      // 104: aload 4
      // 106: ldc2_w 2101865967072864791
      // 109: lload 1
      // 10a: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_6CC4C4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: ldc2_w 2103078560913251551
      // 112: lload 1
      // 113: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_6CC4C4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: aastore
      // 119: dup
      // 11a: bipush 3
      // 11b: bipush 1
      // 11c: ishr
      // 11d: dup
      // 11e: dup
      // 11f: pop2
      // 120: aload 4
      // 122: ldc2_w 2101865967072864791
      // 125: lload 1
      // 126: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_6CC4C4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: aastore
      // 12c: dup
      // 12d: bipush 2
      // 12e: bipush 1
      // 12f: dup
      // 130: pop2
      // 131: aload 4
      // 133: ldc2_w 2104344179978957538
      // 136: lload 1
      // 137: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_6CC4C4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13c: ldc2_w 2103078560913251551
      // 13f: lload 1
      // 140: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_6CC4C4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: aastore
      // 146: dup
      // 147: bipush 3
      // 148: bipush 1
      // 149: dup
      // 14a: pop2
      // 14b: aload 4
      // 14d: ldc2_w 2104344179978957538
      // 150: lload 1
      // 151: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_6CC4C4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: aastore
      // 157: dup
      // 158: bipush 4
      // 159: bipush 1
      // 15a: dup
      // 15b: pop2
      // 15c: aload 4
      // 15e: ldc2_w 2104873105261865469
      // 161: lload 1
      // 162: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1792; bsm=org/rusherhack/client/impl/C_6CC4C4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ldc2_w 2103078560913251551
      // 16a: lload 1
      // 16b: invokedynamic Ú (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_6CC4C4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: iload 3
      // 171: ifne 1b6
      // 174: aastore
      // 175: dup
      // 176: bipush 5
      // 177: bipush 1
      // 178: dup
      // 179: pop2
      // 17a: aload 5
      // 17c: ldc2_w 2101976271708752263
      // 17f: lload 1
      // 180: pop2
      // 181: pop2
      // 182: invokevirtual it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.isEmpty ()Z
      // 185: ifeq 1ab
      // 188: goto 198
      // 18b: ldc2_w 2104571672815103376
      // 18e: lload 1
      // 18f: pop2
      // 190: pop2
      // 191: checkcast net/minecraft/class_151
      // 194: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 197: athrow
      // 198: ldc_w ""
      // 19b: goto 1bb
      // 19e: ldc2_w 2104571672815103376
      // 1a1: lload 1
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: checkcast net/minecraft/class_151
      // 1a7: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1aa: athrow
      // 1ab: aload 7
      // 1ad: ldc2_w 2101538857156424438
      // 1b0: lload 1
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 1b6: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ " \u0001" ]
      // 1bb: aastore
      // 1bc: ldc2_w 2104479999743294110
      // 1bf: lload 1
      // 1c0: invokedynamic l (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_6CC4C4.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c5: areturn
   }

   public boolean ճ(Object param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_6CC4C4.b J
      // 003: ldc2_w 21644840055576
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -2868912524503554517
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: iload 5
      // 01a: ifeq 046
      // 01d: aload 1
      // 01e: if_acmpne 045
      // 021: goto 031
      // 024: ldc2_w -2867499866404771696
      // 027: lload 3
      // 028: pop2
      // 029: pop2
      // 02a: checkcast net/minecraft/class_151
      // 02d: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 030: athrow
      // 031: bipush 4
      // 032: bipush 5
      // 033: ixor
      // 034: dup
      // 035: dup
      // 036: pop2
      // 037: ireturn
      // 038: ldc2_w -2867499866404771696
      // 03b: lload 3
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast net/minecraft/class_151
      // 041: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 044: athrow
      // 045: aload 0
      // 046: instanceof org/rusherhack/client/impl/C_6CC4C4
      // 049: iload 5
      // 04b: ifeq 1c4
      // 04e: ifeq 1c0
      // 051: goto 061
      // 054: ldc2_w -2867499866404771696
      // 057: lload 3
      // 058: pop2
      // 059: pop2
      // 05a: checkcast net/minecraft/class_151
      // 05d: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 060: athrow
      // 061: aload 0
      // 062: checkcast org/rusherhack/client/impl/C_6CC4C4
      // 065: dup
      // 066: astore 6
      // 068: ldc2_w -2870135274605334761
      // 06b: lload 3
      // 06c: pop2
      // 06d: pop2
      // 06e: getfield org/rusherhack/client/impl/C_6CC4C4.Ǫ Lnet/minecraft/class_1792;
      // 071: aload 1
      // 072: ldc2_w -2870135274605334761
      // 075: lload 3
      // 076: pop2
      // 077: pop2
      // 078: getfield org/rusherhack/client/impl/C_6CC4C4.Ǫ Lnet/minecraft/class_1792;
      // 07b: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 07e: iload 5
      // 080: ifeq 12a
      // 083: ifeq 116
      // 086: goto 096
      // 089: ldc2_w -2867499866404771696
      // 08c: lload 3
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: aload 6
      // 098: ldc2_w -2867586554710804510
      // 09b: lload 3
      // 09c: pop2
      // 09d: pop2
      // 09e: getfield org/rusherhack/client/impl/C_6CC4C4.À Lnet/minecraft/class_1792;
      // 0a1: aload 1
      // 0a2: ldc2_w -2867586554710804510
      // 0a5: lload 3
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: getfield org/rusherhack/client/impl/C_6CC4C4.À Lnet/minecraft/class_1792;
      // 0ab: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0ae: iload 5
      // 0b0: ifeq 12a
      // 0b3: goto 0c3
      // 0b6: ldc2_w -2867499866404771696
      // 0b9: lload 3
      // 0ba: pop2
      // 0bb: pop2
      // 0bc: checkcast net/minecraft/class_151
      // 0bf: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c2: athrow
      // 0c3: ifeq 116
      // 0c6: goto 0d6
      // 0c9: ldc2_w -2867499866404771696
      // 0cc: lload 3
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast net/minecraft/class_151
      // 0d2: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d5: athrow
      // 0d6: aload 6
      // 0d8: iload 5
      // 0da: ifeq 12d
      // 0dd: goto 0ed
      // 0e0: ldc2_w -2867499866404771696
      // 0e3: lload 3
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast net/minecraft/class_151
      // 0e9: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ec: athrow
      // 0ed: ldc2_w -2866987329537381123
      // 0f0: lload 3
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: getfield org/rusherhack/client/impl/C_6CC4C4.ƞ Lnet/minecraft/class_1792;
      // 0f6: aload 1
      // 0f7: ldc2_w -2866987329537381123
      // 0fa: lload 3
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getfield org/rusherhack/client/impl/C_6CC4C4.ƞ Lnet/minecraft/class_1792;
      // 100: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 103: ifne 12b
      // 106: goto 116
      // 109: ldc2_w -2867499866404771696
      // 10c: lload 3
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: bipush 0
      // 117: bipush 1
      // 118: dup
      // 119: pop2
      // 11a: goto 12a
      // 11d: ldc2_w -2867499866404771696
      // 120: lload 3
      // 121: pop2
      // 122: pop2
      // 123: checkcast net/minecraft/class_151
      // 126: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 129: athrow
      // 12a: ireturn
      // 12b: aload 6
      // 12d: ldc2_w -2866863223219120468
      // 130: lload 3
      // 131: pop2
      // 132: pop2
      // 133: getfield org/rusherhack/client/impl/C_6CC4C4.ԍ Lit/unimi/dsi/fastutil/objects/Object2IntOpenHashMap;
      // 136: astore 7
      // 138: aload 1
      // 139: ldc2_w -2866863223219120468
      // 13c: lload 3
      // 13d: pop2
      // 13e: pop2
      // 13f: getfield org/rusherhack/client/impl/C_6CC4C4.ԍ Lit/unimi/dsi/fastutil/objects/Object2IntOpenHashMap;
      // 142: astore 8
      // 144: aload 7
      // 146: ldc2_w -2869971015951659897
      // 149: lload 3
      // 14a: pop2
      // 14b: pop2
      // 14c: invokevirtual it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.isEmpty ()Z
      // 14f: aload 8
      // 151: ldc2_w -2869971015951659897
      // 154: lload 3
      // 155: pop2
      // 156: pop2
      // 157: invokevirtual it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.isEmpty ()Z
      // 15a: iload 5
      // 15c: ifeq 1bd
      // 15f: if_icmpne 1bb
      // 162: goto 172
      // 165: ldc2_w -2867499866404771696
      // 168: lload 3
      // 169: pop2
      // 16a: pop2
      // 16b: checkcast net/minecraft/class_151
      // 16e: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 171: athrow
      // 172: aload 7
      // 174: aload 8
      // 176: ldc2_w -2867158434400027520
      // 179: lload 3
      // 17a: pop2
      // 17b: pop2
      // 17c: invokevirtual it/unimi/dsi/fastutil/objects/AbstractObject2IntMap.equals (Ljava/lang/Object;)Z
      // 17f: iload 5
      // 181: ifeq 1bf
      // 184: goto 194
      // 187: ldc2_w -2867499866404771696
      // 18a: lload 3
      // 18b: pop2
      // 18c: pop2
      // 18d: checkcast net/minecraft/class_151
      // 190: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 193: athrow
      // 194: ifeq 1bb
      // 197: goto 1a7
      // 19a: ldc2_w -2867499866404771696
      // 19d: lload 3
      // 19e: pop2
      // 19f: pop2
      // 1a0: checkcast net/minecraft/class_151
      // 1a3: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a6: athrow
      // 1a7: bipush 3
      // 1a8: bipush 5
      // 1a9: iand
      // 1aa: dup
      // 1ab: dup
      // 1ac: pop2
      // 1ad: ireturn
      // 1ae: ldc2_w -2867499866404771696
      // 1b1: lload 3
      // 1b2: pop2
      // 1b3: pop2
      // 1b4: checkcast net/minecraft/class_151
      // 1b7: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ba: athrow
      // 1bb: bipush 0
      // 1bc: bipush 1
      // 1bd: dup
      // 1be: pop2
      // 1bf: ireturn
      // 1c0: aload 0
      // 1c1: instanceof net/minecraft/class_1914
      // 1c4: iload 5
      // 1c6: ifeq 542
      // 1c9: ifeq 53e
      // 1cc: goto 1dc
      // 1cf: ldc2_w -2867499866404771696
      // 1d2: lload 3
      // 1d3: pop2
      // 1d4: pop2
      // 1d5: checkcast net/minecraft/class_151
      // 1d8: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1db: athrow
      // 1dc: aload 0
      // 1dd: checkcast net/minecraft/class_1914
      // 1e0: dup
      // 1e1: astore 6
      // 1e3: dup
      // 1e4: dup_x1
      // 1e5: ldc2_w -2866663337643880139
      // 1e8: lload 3
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokevirtual net/minecraft/class_1914.method_19272 ()Lnet/minecraft/class_1799;
      // 1ee: astore 7
      // 1f0: ldc2_w -2868679036920365213
      // 1f3: lload 3
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: invokevirtual net/minecraft/class_1914.method_8247 ()Lnet/minecraft/class_1799;
      // 1f9: astore 8
      // 1fb: ldc2_w -2870300809522863942
      // 1fe: lload 3
      // 1ff: pop2
      // 200: pop2
      // 201: invokevirtual net/minecraft/class_1914.method_8250 ()Lnet/minecraft/class_1799;
      // 204: astore 0
      // 205: aload 7
      // 207: aload 1
      // 208: ldc2_w -2870135274605334761
      // 20b: lload 3
      // 20c: pop2
      // 20d: pop2
      // 20e: getfield org/rusherhack/client/impl/C_6CC4C4.Ǫ Lnet/minecraft/class_1792;
      // 211: ldc2_w -2870495759414884490
      // 214: lload 3
      // 215: pop2
      // 216: pop2
      // 217: checkcast net/minecraft/class_1792
      // 21a: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 21d: iload 5
      // 21f: ifeq 2c8
      // 222: ifeq 2b4
      // 225: goto 235
      // 228: ldc2_w -2867499866404771696
      // 22b: lload 3
      // 22c: pop2
      // 22d: pop2
      // 22e: checkcast net/minecraft/class_151
      // 231: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 234: athrow
      // 235: aload 8
      // 237: aload 1
      // 238: ldc2_w -2867586554710804510
      // 23b: lload 3
      // 23c: pop2
      // 23d: pop2
      // 23e: getfield org/rusherhack/client/impl/C_6CC4C4.À Lnet/minecraft/class_1792;
      // 241: ldc2_w -2870495759414884490
      // 244: lload 3
      // 245: pop2
      // 246: pop2
      // 247: checkcast net/minecraft/class_1792
      // 24a: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 24d: iload 5
      // 24f: ifeq 2c8
      // 252: goto 262
      // 255: ldc2_w -2867499866404771696
      // 258: lload 3
      // 259: pop2
      // 25a: pop2
      // 25b: checkcast net/minecraft/class_151
      // 25e: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 261: athrow
      // 262: ifeq 2b4
      // 265: goto 275
      // 268: ldc2_w -2867499866404771696
      // 26b: lload 3
      // 26c: pop2
      // 26d: pop2
      // 26e: checkcast net/minecraft/class_151
      // 271: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 274: athrow
      // 275: aload 0
      // 276: aload 1
      // 277: ldc2_w -2866987329537381123
      // 27a: lload 3
      // 27b: pop2
      // 27c: pop2
      // 27d: getfield org/rusherhack/client/impl/C_6CC4C4.ƞ Lnet/minecraft/class_1792;
      // 280: ldc2_w -2870495759414884490
      // 283: lload 3
      // 284: pop2
      // 285: pop2
      // 286: checkcast net/minecraft/class_1792
      // 289: invokevirtual net/minecraft/class_1799.method_31574 (Lnet/minecraft/class_1792;)Z
      // 28c: iload 5
      // 28e: ifeq 2d4
      // 291: goto 2a1
      // 294: ldc2_w -2867499866404771696
      // 297: lload 3
      // 298: pop2
      // 299: pop2
      // 29a: checkcast net/minecraft/class_151
      // 29d: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a0: athrow
      // 2a1: ifne 2c9
      // 2a4: goto 2b4
      // 2a7: ldc2_w -2867499866404771696
      // 2aa: lload 3
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: checkcast net/minecraft/class_151
      // 2b0: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b3: athrow
      // 2b4: bipush 0
      // 2b5: bipush 1
      // 2b6: dup
      // 2b7: pop2
      // 2b8: goto 2c8
      // 2bb: ldc2_w -2867499866404771696
      // 2be: lload 3
      // 2bf: pop2
      // 2c0: pop2
      // 2c1: checkcast net/minecraft/class_151
      // 2c4: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2c7: athrow
      // 2c8: ireturn
      // 2c9: aload 7
      // 2cb: ldc2_w -2870952921473459564
      // 2ce: lload 3
      // 2cf: pop2
      // 2d0: pop2
      // 2d1: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 2d4: aload 1
      // 2d5: ldc2_w -2868999228430251715
      // 2d8: lload 3
      // 2d9: pop2
      // 2da: pop2
      // 2db: getfield org/rusherhack/client/impl/C_6CC4C4.a I
      // 2de: iload 5
      // 2e0: ifeq 345
      // 2e3: if_icmpgt 333
      // 2e6: goto 2f6
      // 2e9: ldc2_w -2867499866404771696
      // 2ec: lload 3
      // 2ed: pop2
      // 2ee: pop2
      // 2ef: checkcast net/minecraft/class_151
      // 2f2: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2f5: athrow
      // 2f6: aload 8
      // 2f8: ldc2_w -2870952921473459564
      // 2fb: lload 3
      // 2fc: pop2
      // 2fd: pop2
      // 2fe: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 301: iload 5
      // 303: ifeq 352
      // 306: goto 316
      // 309: ldc2_w -2867499866404771696
      // 30c: lload 3
      // 30d: pop2
      // 30e: pop2
      // 30f: checkcast net/minecraft/class_151
      // 312: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 315: athrow
      // 316: aload 1
      // 317: ldc2_w -2868608229740200118
      // 31a: lload 3
      // 31b: pop2
      // 31c: pop2
      // 31d: getfield org/rusherhack/client/impl/C_6CC4C4.ƈ I
      // 320: if_icmple 348
      // 323: goto 333
      // 326: ldc2_w -2867499866404771696
      // 329: lload 3
      // 32a: pop2
      // 32b: pop2
      // 32c: checkcast net/minecraft/class_151
      // 32f: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 332: athrow
      // 333: bipush 0
      // 334: bipush 1
      // 335: goto 345
      // 338: ldc2_w -2867499866404771696
      // 33b: lload 3
      // 33c: pop2
      // 33d: pop2
      // 33e: checkcast net/minecraft/class_151
      // 341: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 344: athrow
      // 345: dup
      // 346: pop2
      // 347: ireturn
      // 348: aload 1
      // 349: ldc2_w -2867369530814912727
      // 34c: lload 3
      // 34d: pop2
      // 34e: pop2
      // 34f: getfield org/rusherhack/client/impl/C_6CC4C4.Ѐ I
      // 352: iload 5
      // 354: ifeq 3bc
      // 357: ifle 3bb
      // 35a: goto 36a
      // 35d: ldc2_w -2867499866404771696
      // 360: lload 3
      // 361: pop2
      // 362: pop2
      // 363: checkcast net/minecraft/class_151
      // 366: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 369: athrow
      // 36a: aload 6
      // 36c: ldc2_w -2868292808929039855
      // 36f: lload 3
      // 370: pop2
      // 371: pop2
      // 372: invokevirtual net/minecraft/class_1914.method_8249 ()I
      // 375: iload 5
      // 377: ifeq 3bc
      // 37a: goto 38a
      // 37d: ldc2_w -2867499866404771696
      // 380: lload 3
      // 381: pop2
      // 382: pop2
      // 383: checkcast net/minecraft/class_151
      // 386: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 389: athrow
      // 38a: aload 1
      // 38b: ldc2_w -2867369530814912727
      // 38e: lload 3
      // 38f: pop2
      // 390: pop2
      // 391: getfield org/rusherhack/client/impl/C_6CC4C4.Ѐ I
      // 394: if_icmple 3bb
      // 397: goto 3a7
      // 39a: ldc2_w -2867499866404771696
      // 39d: lload 3
      // 39e: pop2
      // 39f: pop2
      // 3a0: checkcast net/minecraft/class_151
      // 3a3: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a6: athrow
      // 3a7: bipush 2
      // 3a8: bipush 5
      // 3a9: iand
      // 3aa: bipush 1
      // 3ab: dup
      // 3ac: pop2
      // 3ad: ireturn
      // 3ae: ldc2_w -2867499866404771696
      // 3b1: lload 3
      // 3b2: pop2
      // 3b3: pop2
      // 3b4: checkcast net/minecraft/class_151
      // 3b7: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ba: athrow
      // 3bb: iload 2
      // 3bc: iload 5
      // 3be: ifeq 3ea
      // 3c1: ifeq 3eb
      // 3c4: goto 3d4
      // 3c7: ldc2_w -2867499866404771696
      // 3ca: lload 3
      // 3cb: pop2
      // 3cc: pop2
      // 3cd: checkcast net/minecraft/class_151
      // 3d0: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3d3: athrow
      // 3d4: bipush 3
      // 3d5: bipush 5
      // 3d6: iand
      // 3d7: dup
      // 3d8: dup
      // 3d9: pop2
      // 3da: goto 3ea
      // 3dd: ldc2_w -2867499866404771696
      // 3e0: lload 3
      // 3e1: pop2
      // 3e2: pop2
      // 3e3: checkcast net/minecraft/class_151
      // 3e6: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e9: athrow
      // 3ea: ireturn
      // 3eb: aload 0
      // 3ec: ldc2_w -2866709961004184875
      // 3ef: lload 3
      // 3f0: pop2
      // 3f1: pop2
      // 3f2: invokevirtual net/minecraft/class_1799.method_58657 ()Lnet/minecraft/class_9304;
      // 3f5: ldc2_w -2870892772695033960
      // 3f8: lload 3
      // 3f9: pop2
      // 3fa: pop2
      // 3fb: checkcast net/minecraft/class_9304
      // 3fe: invokestatic org/rusherhack/client/impl/Module_C1821F.Զ (Lnet/minecraft/class_9304;)Lit/unimi/dsi/fastutil/objects/Object2IntOpenHashMap;
      // 401: astore 0
      // 402: aload 1
      // 403: ldc2_w -2866863223219120468
      // 406: lload 3
      // 407: pop2
      // 408: pop2
      // 409: getfield org/rusherhack/client/impl/C_6CC4C4.ԍ Lit/unimi/dsi/fastutil/objects/Object2IntOpenHashMap;
      // 40c: astore 2
      // 40d: aload 0
      // 40e: ldc2_w -2867081862674691760
      // 411: lload 3
      // 412: pop2
      // 413: pop2
      // 414: invokevirtual it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.size ()I
      // 417: iload 5
      // 419: ifeq 46d
      // 41c: aload 2
      // 41d: ldc2_w -2867081862674691760
      // 420: lload 3
      // 421: pop2
      // 422: pop2
      // 423: invokevirtual it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.size ()I
      // 426: if_icmpeq 44d
      // 429: goto 439
      // 42c: ldc2_w -2867499866404771696
      // 42f: lload 3
      // 430: pop2
      // 431: pop2
      // 432: checkcast net/minecraft/class_151
      // 435: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 438: athrow
      // 439: bipush 5
      // 43a: bipush 3
      // 43b: ishr
      // 43c: bipush 1
      // 43d: dup
      // 43e: pop2
      // 43f: ireturn
      // 440: ldc2_w -2867499866404771696
      // 443: lload 3
      // 444: pop2
      // 445: pop2
      // 446: checkcast net/minecraft/class_151
      // 449: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 44c: athrow
      // 44d: aload 0
      // 44e: iload 5
      // 450: ifeq 485
      // 453: aload 2
      // 454: ldc2_w -2867158434400027520
      // 457: lload 3
      // 458: pop2
      // 459: pop2
      // 45a: invokevirtual it/unimi/dsi/fastutil/objects/AbstractObject2IntMap.equals (Ljava/lang/Object;)Z
      // 45d: goto 46d
      // 460: ldc2_w -2867499866404771696
      // 463: lload 3
      // 464: pop2
      // 465: pop2
      // 466: checkcast net/minecraft/class_151
      // 469: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46c: athrow
      // 46d: ifeq 484
      // 470: bipush 2
      // 471: bipush 3
      // 472: ixor
      // 473: dup
      // 474: dup
      // 475: pop2
      // 476: ireturn
      // 477: ldc2_w -2867499866404771696
      // 47a: lload 3
      // 47b: pop2
      // 47c: pop2
      // 47d: checkcast net/minecraft/class_151
      // 480: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 483: athrow
      // 484: aload 2
      // 485: ldc2_w -2870809291421708639
      // 488: lload 3
      // 489: pop2
      // 48a: pop2
      // 48b: invokevirtual it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.object2IntEntrySet ()Lit/unimi/dsi/fastutil/objects/Object2IntMap$FastEntrySet;
      // 48e: ldc2_w -2868370267180699332
      // 491: lload 3
      // 492: pop2
      // 493: pop2
      // 494: invokeinterface it/unimi/dsi/fastutil/objects/ObjectSet.iterator ()Lit/unimi/dsi/fastutil/objects/ObjectIterator; 1
      // 499: astore 2
      // 49a: aload 2
      // 49b: ldc2_w -2871000749213773513
      // 49e: lload 3
      // 49f: pop2
      // 4a0: pop2
      // 4a1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4a6: ifeq 539
      // 4a9: aload 2
      // 4aa: ldc2_w -2870222490710974406
      // 4ad: lload 3
      // 4ae: pop2
      // 4af: pop2
      // 4b0: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4b5: checkcast it/unimi/dsi/fastutil/objects/Object2IntMap$Entry
      // 4b8: dup
      // 4b9: astore 6
      // 4bb: ldc2_w -2867654127103484764
      // 4be: lload 3
      // 4bf: pop2
      // 4c0: pop2
      // 4c1: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 4c6: checkcast net/minecraft/class_5321
      // 4c9: astore 7
      // 4cb: aload 0
      // 4cc: aload 6
      // 4ce: ldc2_w -2868740606901234833
      // 4d1: lload 3
      // 4d2: pop2
      // 4d3: pop2
      // 4d4: invokeinterface it/unimi/dsi/fastutil/objects/Object2IntMap$Entry.getIntValue ()I 1
      // 4d9: istore 6
      // 4db: aload 7
      // 4dd: ldc2_w -2868373378739622077
      // 4e0: lload 3
      // 4e1: pop2
      // 4e2: pop2
      // 4e3: invokevirtual it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.containsKey (Ljava/lang/Object;)Z
      // 4e6: iload 5
      // 4e8: ifeq 504
      // 4eb: ifne 502
      // 4ee: bipush 2
      // 4ef: bipush 5
      // 4f0: iand
      // 4f1: bipush 1
      // 4f2: dup
      // 4f3: pop2
      // 4f4: ireturn
      // 4f5: ldc2_w -2867499866404771696
      // 4f8: lload 3
      // 4f9: pop2
      // 4fa: pop2
      // 4fb: checkcast net/minecraft/class_151
      // 4fe: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 501: athrow
      // 502: iload 6
      // 504: iload 5
      // 506: ifeq 528
      // 509: ifeq 49a
      // 50c: goto 51c
      // 50f: ldc2_w -2867499866404771696
      // 512: lload 3
      // 513: pop2
      // 514: pop2
      // 515: checkcast net/minecraft/class_151
      // 518: invokestatic org/rusherhack/client/impl/C_6CC4C4.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 51b: athrow
      // 51c: aload 0
      // 51d: aload 7
      // 51f: ldc2_w -2868481401817677278
      // 522: lload 3
      // 523: pop2
      // 524: pop2
      // 525: invokevirtual it/unimi/dsi/fastutil/objects/Object2IntOpenHashMap.getInt (Ljava/lang/Object;)I
      // 528: iload 6
      // 52a: if_icmpeq 49a
      // 52d: bipush 5
      // 52e: bipush 3
      // 52f: ishr
      // 530: bipush 1
      // 531: dup
      // 532: pop2
      // 533: iload 5
      // 535: ifeq 4e6
      // 538: ireturn
      // 539: bipush 1
      // 53a: dup
      // 53b: dup
      // 53c: pop2
      // 53d: ireturn
      // 53e: bipush 0
      // 53f: bipush 1
      // 540: dup
      // 541: pop2
      // 542: ireturn
   }

   public class_1792 Ѽ() {
      long var1 = b ^ 106261670333774L;
      long var10001 = 7377523133925493172L;
      return this.À;
   }

   public boolean ǩ(JsonElement var1) {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public class_1792 Ӈ() {
      long var1 = b ^ 3374662945303L;
      long var10001 = 7005765422502270450L;
      return this.ƞ;
   }

   public C_6CC4C4(class_1792 var1, int var2, class_1792 var3, int var4, class_1792 var5, Object2IntOpenHashMap<class_5321<class_1887>> var6, int var7) {
      this.Ǫ = var1;
      this.a = var2;
      this.À = var3;
      this.ƈ = var4;
      this.ƞ = var5;
      this.ԍ = var6;
      this.Ѐ = var7;
   }

   static {
      a();
      long var5 = b ^ 79570566126053L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[9];
      int var12 = 0;
      String var11 = "sUù\u0006sû8$}F\u0090ÙÖ*X\u0011(&Tís\u009cÒ¿ vd\u0098¬)M\u0086\u0016\t\u009fQåð*Nkb\u0014\u00ad©\u000eÒø0\u008bÝ\r\u00957å¾±\u0010\u000e\u008cn)\u000e2Î\u0019jéÎ(àÇa\b(\u0015sZJ=ò§!\u00104ä\u0086\u009f»$çK@â4,ÞÉÕ»¸(&quY\u0017#\u0087Âíã$Jc\u0010·\u0004ß%.y\u0010|´ñ\u0019[Ð]-\u0091 µ\u0004y\u0001MS\u0011NÞ¼2\f¥Û\u0001\u0014\u0017¸>sÝ,Gµ\u0013®f\u0099\u001b\u0090\u0002W\u0018\u001fb ¿\u0005C\u0084\u0092m\u0093ûö¶±Ìò©ff^Ò}as";
      int var13 = "sUù\u0006sû8$}F\u0090ÙÖ*X\u0011(&Tís\u009cÒ¿ vd\u0098¬)M\u0086\u0016\t\u009fQåð*Nkb\u0014\u00ad©\u000eÒø0\u008bÝ\r\u00957å¾±\u0010\u000e\u008cn)\u000e2Î\u0019jéÎ(àÇa\b(\u0015sZJ=ò§!\u00104ä\u0086\u009f»$çK@â4,ÞÉÕ»¸(&quY\u0017#\u0087Âíã$Jc\u0010·\u0004ß%.y\u0010|´ñ\u0019[Ð]-\u0091 µ\u0004y\u0001MS\u0011NÞ¼2\f¥Û\u0001\u0014\u0017¸>sÝ,Gµ\u0013®f\u0099\u001b\u0090\u0002W\u0018\u001fb ¿\u0005C\u0084\u0092m\u0093ûö¶±Ìò©ff^Ò}as"
         .length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     c = var14;
                     d = new String[9];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -4541215661824043656L;
                     byte[] var4 = var0.doFinal(
                        new byte[]{
                           (byte)((int)(var2 >>> 56)),
                           (byte)((int)(var2 >>> 48)),
                           (byte)((int)(var2 >>> 40)),
                           (byte)((int)(var2 >>> 32)),
                           (byte)((int)(var2 >>> 24)),
                           (byte)((int)(var2 >>> 16)),
                           (byte)((int)(var2 >>> 8)),
                           (byte)((int)var2)
                        }
                     );
                     long var30 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     var10001 = -1;
                     f = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "s9\u008d\u008eE°z°m8\u0015\u0090N/j\u001cÔDþHU'4é\u0017¾§M\u0093rÉ¥ \u00961t\u0018\u0080yf¬ñdCS1¹¾m& ÏÑ\u008dÊz&)!ý\u008a,âM\u0080";
                  var13 = "s9\u008d\u008eE°z°m8\u0015\u0090N/j\u001cÔDþHU'4é\u0017¾§M\u0093rÉ¥ \u00961t\u0018\u0080yf¬ñdCS1¹¾m& ÏÑ\u008dÊz&)!ý\u008a,âM\u0080"
                     .length();
                  var10 = ' ';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29257;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_6CC4C4", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_6CC4C4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (h[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 0;
               case 1 -> 55;
               case 2 -> 58;
               case 3 -> 52;
               case 4 -> 51;
               case 5 -> 31;
               case 6 -> 39;
               case 7 -> 9;
               case 8 -> 14;
               case 9 -> 1;
               case 10 -> 8;
               case 11 -> 40;
               case 12 -> 17;
               case 13 -> 57;
               case 14 -> 6;
               case 15 -> 32;
               case 16 -> 2;
               case 17 -> 4;
               case 18 -> 13;
               case 19 -> 54;
               case 20 -> 29;
               case 21 -> 37;
               case 22 -> 33;
               case 23 -> 62;
               case 24 -> 3;
               case 25 -> 53;
               case 26 -> 30;
               case 27 -> 46;
               case 28 -> 24;
               case 29 -> 44;
               case 30 -> 12;
               case 31 -> 15;
               case 32 -> 22;
               case 33 -> 63;
               case 34 -> 21;
               case 35 -> 48;
               case 36 -> 49;
               case 37 -> 43;
               case 38 -> 5;
               case 39 -> 11;
               case 40 -> 19;
               case 41 -> 41;
               case 42 -> 16;
               case 43 -> 34;
               case 44 -> 38;
               case 45 -> 59;
               case 46 -> 26;
               case 47 -> 7;
               case 48 -> 28;
               case 49 -> 56;
               case 50 -> 27;
               case 51 -> 25;
               case 52 -> 36;
               case 53 -> 10;
               case 54 -> 50;
               case 55 -> 60;
               case 56 -> 42;
               case 57 -> 18;
               case 58 -> 23;
               case 59 -> 47;
               case 60 -> 35;
               case 61 -> 61;
               case 62 -> 45;
               default -> 20;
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
      g[0] = "J\u0016\u001e`\u0017tV\f\u001c<\r`F\u000fW-\th@\n\r`\flU\bW¯";
      g[1] = "i\u0017s\u0007<'e\u001frLu/y\u0017p\u0007\u0011;e\u0016[E>%o\u0016j";
      g[2] = boolean.class;
      h[2] = "java/lang/Boolean";
      g[3] = int.class;
      h[3] = "java/lang/Integer";
      g[4] = "\u0016\rGq_V\u0016\rP-SY\fFP3SL\u000b7\u0002h\u000b\r";
      g[5] = "H\u001e0\u0016|\u0007H\u001e'Jp\bRU'Tp\u001dU$s\u0001#\\";
      g[6] = "B|HiqaIsY&\u0010oBx]|";
      g[7] = "e)``\u0007He)w<\u000bG\u007fbw\"\u000bRx\u0013&w\\\u0011";
      g[8] = "B<A*00I3PeM(Z4Y,";
      g[9] = "!F\nV\bX*I\u001b\u0019oZ?B\u001bRT";
      g[10] = "\u0006\u0000#[k>\n\b\"\u0010\"6\u0016\u0000 [F\"\n\u0001\u000f\u0007~0\u001c";
      g[11] = void.class;
      h[11] = "java/lang/Void";
      g[12] = "\rPk$\\d\u0013Xqk;e\u0002C|1\u001dc";
      g[13] = "g\u0015HZI]c\bHKT] \u0007\u0007\\SAz\b\n\u0001HVd\u0004\u0005[T\u001aA\u0003\fJD@<(\b[jU~E NT@K\u000f\u0012]^gk\u0015";
      g[14] = "\u007f!\u0012M_'{<\u0012\\B'83]KE;b<P\u0016^,|0_LB`Y7V]R:_!YJP:y'";
      g[15] = "\u0013@K\rN4\u0017]K\u001cS4TR\u0004\u000bT(\u000e]\tVO?\u0010Q\u0006\fSs5V\u000f\u001dC)H}\u000b\fm<\n\u0010 \u0016T/\u0003";
      g[16] = "O\u000b\u0012\r}/C\u0003\u0013F4'_\u000b\u0011\rP3C\n0Ap%O\u0010";
      g[17] = "xU\u001dE|\u007fdO\u001f\u0019fktLT\bbcrI\u000eEgggKTª";
      g[18] = "\\\u0019/Y\u0013b\\\u00198\u0005\u001fmFR8\u001b\u001fxA#nDL:";
      g[19] = "'jedG\u001e#weuZ\u001e`x*b]\u0002:w'?F\u0015${(eZY\u0001|!tJ\u0003|W%ef\u0007+p\u0003pZ\u001f\u0003\u007f;";
      g[20] = "t\u0000F%[b\u007f\u000fWj;{s\u0003U6";
      g[21] = "\u0017PB^-7\u000bJ@\u00027#\u001bI\u000b\u00133+\u001dLQ^6/\bN\u000b̌";
      g[22] = "*L\u001cMjH6V\u001e\u0011p\\&UU\u0000wO \u0010\u0018\fuP$P\u001fM[R(S\u001a\r|h1W\u0017\u0010";
      g[23] = "\u0011\u0016^\u0016L%\u0011\u0016IJ@*\u000b]IT@?\f,\u001d\u0001\u0013\u007f";
      g[24] = "bZ\u001egltbZ\t;`{x\u0011\t%`n\u007f`[|0";
      g[25] = "8y#\u0015tW8y4IxX\"24WxM%Cf\u0002(\n";
      g[26] = "d\u007f\u001d4Upd\u007f\nhY\u007f~4\nvYjyEX-\u0001 ";
      g[27] = "vb(\u0012>\fvb?N2\u0003l)?P2\u0016kXe\u000fcQ";
      g[28] = "x\u0007\u001dW\u0013\u0014d\u001d\u001f\u000b\t\u0000t\u001eT\u001a\r\br\u001b\u000eW\b\fg\u0019TÌ";
      g[29] = "VEe\t\\}HM\u007fF=xHM|\u0006\u0013d";
      g[30] = "`\u001bsa{\u001e|\u0001q=a\nl\u0002:,e\u0002j\u0007`aſ";
      g[31] = "Njw)\t~Nj`u\u0005qT!`k\u0005dSP2?\\ ";
      g[32] = "4Le'\u001fK4Lr{\u0013D.\u0007re\u0013Q)v'1J\u0012";
      g[33] = "D\u0015\u000f&tVD\u0015\u0018zxY^^\u0018dxLY/I=/\u000e";
      g[34] = "\u0019\"\u0002Vu/l\u0002\tYd`\r\f\u0002R`:y";
      g[35] = "x\u001a\u0015\u0006\u0001Ef\u0012\u000fI|D`\u0012\r\u0000e_{\u0015\u0006\u0015";
      g[36] = "}1;:&>v>*uK:v\"\u001e>y'r>.>";
      g[37] = "?4=-G\u0018e\"`\u0015Ռ!a20,PE&*?(7\u0018-g (\tC1hg\u0015\u000eQb&c+UMma^";
      g[38] = "\u0006w^e\nqQiQ`iwQwS2.g8)C8\u0000c[jS$X\t\u0006w^e\nqQiQ`i";
      g[39] = "\u000b<GI\u001f_TkLBp\tX=(\u0017@ZY/HG\u0014\u001bKQ\u0018\u0011\u001f^E0A^\u000b\u00004";
      g[40] = "\u0000m\u001e*@aRqE}#w\u0001}<q_\u0018Pk\u0013.D|\u0017s\u001c*#\"\u0001f\u0014}@a\u0011zL\u0017";
      g[41] = "M3wp\t\u001d\u001f/,'j\u000fF9h$\u000b\u0002Z\u001cy<jXK1-*\u000e\u001fS>)MS\u0014\u001e!)s\b\b\u0011f\u0014";
      g[42] = "p)V[k8 /BX\u001b!=yVLg';\u0014\u001d_gz{eS\u001az$A";
      g[43] = "V:t2'{G$ym@c[%kl,Q\u0006c7:@<[>ba#\u007fK\":\u000b";
      g[44] = "\u000f\u000488t'\nY2!\u0006+\b@\u0016&z\u001a\fX*-\u0006~\b[>*e=\u0018Gf@";
      g[45] = "\u001al\u001cB$ \u000br\u0011\u001dC8\u0017s\u0003\u001c/\nJ5_DC<\u0010w\fC;;CuS{";
      g[46] = "\u000e-\u0019+T~T;D\u0013ƤGV,\u001dzN$\u0015<\u0001\"";
      g[47] = ";\u0002K\u001f*_:W\u0019UJW=\nzX/\u000f4X\u0003\\tEjfCUpS/\u0006\u0013\u00011AQVE\ntO0\u000f\n\u001e*>";
      g[48] = "D0)4fD\u001e>z;_\u0011J'Bk5\u0010\u001e<&,-\u001f\u001a[";
      g[49] = "/\u0010o9\u0012\u001b(Cmf*\u0006#\u0006w1F4sJ)k\u0015c/\u0005xkU\u000e3\u0016.2*";
      g[50] = "\u0007sJT\b\u0016\u0016mG\u000bo\u000e\nlU\n\u0003<^!\u000fRUk\u0006zM\u0002W\u0013\u0001)O]o";
      g[51] = "5|>\f'\u0007+*i\u001fXS4=d\u00014acp=Yg6e3}\u000f!X33u\\X";
      g[52] = "*\u0005|\"\u0004Ix\u0019'ugK'\u001br\u001f]]!\u0000u|\u001eM=X\u001f";
      g[53] = "xm&vC)\"{{Nƥ\u0010 }:7\t*ps77";
      g[54] = "pfT\f\u0018Kq3\u0006FxCvn=\f\u001fRwx\u0019\u0007x\u0017\u007f3\u0000H\u0001\u0013$y^v\u0014X i\nM@CtieFGE$s\u0004\u001f\bQz\u0002";
      g[55] = "B\u001b,\u0019\u0019j\u0018\rq!լSL\u001b,\u001c\n*\u001e\u0007wK";
      g[56] = "q^\u000e\u007f<i+HSGфP)_\n.&3jO\u0016v";
      g[57] = "\rk\fNdH]c\u0018\u0012\u0006Uc3\u0003@cG\u001a7X\n=y^kW\u00148\u0000Z0\u001dJ\u0006";
      g[58] = "\u000e87\u0010DO\u000fmeZ$G\b0^\u0010CV\t&z\u001b$\u0013\u0001mcT]\u0017Z'=j\u0019KU98\u0013\u001d\u0010\u001fg\u0006Z\u001bAZ-g\u0003TU\u0004\\";
      g[59] = "^YP\u0011EQ\fE\u000bF&EKHZH](\u000e_]\u0015ALIGR\u0011&\u0011B\nM\u0011\u0018J^\u0005\n,";
      g[60] = "(\u001car/\u0000-Akk]\f/XMg,c~N`3:\u00079Vo7]";
      g[61] = "\u0001E\u0003\u0007Q\u0012[S^?é+YU\u001fF\u001b\u0011\t[\u0012F";
      g[62] = "\u0013+K\u0012.\u0011I=\u0016*7(\u001e?\u0011\u0015?\u0015\u0014{B\u001a^G\t~\u0017KcMM-\u0018*";
      g[63] = "8IHi\u001as<\u0012\u00027$dbV\u001ceX\n8IHi\u001as<\u0012\u00027$m5@Hw]1hGD\f\u0019o4IGu\u001d4~\u0017y";
      g[64] = ")\u0012U56=s\u0004\b\rƤ\u0004q\u0002It|>!\fDt";
      g[65] = "`\t^FJ\u000flE\u000bQ%\u0018h\u00054C_\u0016c\u0016o\u0002@F`G\u0016\u0006\u001b\f>y";
      g[66] = "\u000b\nH\n{\u000bQ\u001c\u00152κ2PV\u0011_uR\u0000\u0002PM\u000b";
      g[67] = "n'\u0001\u007ftC<;Z(\u0017[y\u0006\u0007:kK\u0002r\u0012}i\u0007<)\u000er.:";
      g[68] = "-6\r8\u0012\u001ex?H:w\u0001{;\u0012a\u001b3/\u007fH<Nd*-\u001c?\u0010\u0000m5\u0013;wXd>\u001b\u007f\u0019\u000ed6H\u0006";
      g[69] = "zl>qm8~7t/S?.mry\u0014/G5ezj&#r}unAzl>qm8~7t/S";
      g[70] = "jr\fG1\u001b{l\u0001\u0018V\u0003gm\u0013\u0019:1:+NFV\u0007`i\u001cF.\u00003kC~";
      g[71] = "v>>\u00008 |!i\u0015I<+5syu0(|h\u001d2('x\u000f";
      g[72] = "F<r/8iL\"3-^Ƃ+vd&78H5t:oR";
      g[73] = "d\u000f\u00161 62\u000f\u001ebY$?&\u0013\"8>7}R=h=f\u0004Vf\"cX";
      g[74] = "\u001a\u000bZ<,VMB\u0010)LҐq\rM\u007f)X\b\t\u00165wfLU\u0019+r\u001fH\u000eSuL";
      g[75] = "Fx)k1`A++4\t}Jn1ceO\u001c+l;5\u0018\u001dn.}3\"M`#}\t!W-/97zK\"h\u0004";
      g[76] = "f\r\u0018\u0000\u0013\u0016l\u0012O\u0015b\f?\ro\u0014\u0012\u0010VOYF\u001cQh\u0014EI[l";
      g[77] = "8g0fPz?429hg4q(n\u0004Uf<t6h84j!c\u000b{$vy\t";
      g[78] = "{]a\u0004F\u001b\"\u0004pR'Յ\u0019X}Z\u001a\u0004tDn\fC{uUa\bD\u0002'I:_'";
      g[79] = "{Ix\u0002b\u0007)U#U\u0001\u0019}GvT}DVCgrg\u0002mT@R}~&\u0018aAq\u0006v\u001euB\u0001";
      g[80] = "6\u0011WW\u0013il\u0007\noƂPmM\u000e\u0002\u001d0=\u0019O\u0010ci$BJR]28M\ro";
      g[81] = "bN)gX58Xt_A\f:O-6Boy_1n";
      g[82] = "&6LK?V,(\rIYҠK|ZB0\u0007(?J^hm";
      g[83] = "\u0019yIiXyIwDib&NyVw\u000e\u0014\u001c5\t.b~F4S.\u001bz\u001d~\r\u0010";
      g[84] = "O'o\u0001%uS1{PGǺ,;(\u0004-0\u001d%~S>OO<~]~u\u00152-RG";
      g[85] = "Q*>kUf\r!8m*3X4!5F\u0001\u0005q~c*3Kr'/N/V7{R\u0010;R!+1S+NyA7ZgL'9;\u00162[H";
      g[86] = "8BxYLP.RgUp\u00026AqG'Pn\u0015*\u001bpW&S+N\n\u0002/\u0016)";
      g[87] = "b\u001a)\\\u000b|t\u0018fAsji\tWF\u0010>b\u001a<A\u0001mne0A\ra}\u001a&CB|\u0005";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(h[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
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
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = b(438451162711997L, 0L);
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
      Object var5 = g[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(438451162711997L, 0L);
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
                     g[var4] = var19;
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
               var23 = b(438451162711997L, 0L);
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
         if (var8 != 162 && var8 != 163 && var8 != 243 && var8 != 238) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 218) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'l') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 162) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 163) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 243) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_6CC4C4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
