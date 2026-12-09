package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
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
import net.minecraft.class_155;
import net.minecraft.class_6489;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_86EDD6 {
   private String[] Ǩ;
   private String ĩ;
   private String ƅ;
   private String[] Թ;
   private String Ǥ;
   private String[] н;
   private String[] ӻ;
   private String Î;
   private final String Ū;
   private static int ǿ;
   private static final long a = C_D10D50.a(7252113423384323637L, 4738689311163821735L, MethodHandles.lookup().lookupClass()).a(147701781294249L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final Object[] f = new Object[58];
   private static final String[] g = new String[58];

   public void ԛ(String[] var1) {
      long var2 = a ^ 19416083879152L;
      long var10002 = 22341694600555462L;
      this.ӻ = var1;
   }

   @Override
   public String toString() {
      long var1 = a ^ 11513588808141L;
      long var10002 = -5948387237547519760L;
      String var10000 = this.Ū;
      var10002 = -5947598893075270867L;
      String var10001 = this.Ǥ;
      long var10004 = -5948857592645735989L;
      String var14 = this.ĩ;
      var10004 = -5947273272032259399L;
      String var10003 = b<"¢">(this.Թ, -5945174378644149545L, var1);
      long var10006 = -5948427346723657448L;
      String var18 = this.ƅ;
      var10006 = -5948989046123389787L;
      String var10005 = this.Î;
      long var10007 = -5949187505120681452L;
      String var22 = b<"¢">(this.Ǩ, -5945174378644149545L, var1);
      long var10008 = -5948616878874294533L;
      String var3 = b<"¢">(this.ӻ, -5945174378644149545L, var1);
      String var4 = var22;
      String var5 = var10005;
      String var6 = var18;
      String var7 = var10003;
      String var8 = var14;
      String var9 = var10001;
      String var10 = var10000;
      short var11 = 9126;
      long var12 = 2588710190391794042L ^ var1;
      short var15 = 14429;
      long var16 = 7486440855031939718L ^ var1;
      short var19 = 23528;
      long var20 = 4823468263959945529L ^ var1;
      short var23 = 28737;
      var10007 = 8919270882464483998L ^ var1;
      short var25 = 17370;
      long var10009 = 5007323108918950159L ^ var1;
      short var10010 = 17941;
      long var10011 = 7440866956883918021L ^ var1;
      short var10012 = 2767;
      long var10013 = 4152613317599080466L ^ var1;
      short var10014 = 9884;
      long var10015 = 3530909943361707086L ^ var1;
      return "CorePluginMetadata[pluginClass="
         + var10
         + ", name="
         + var9
         + ", version="
         + var8
         + ", supportedMinecraftVersions="
         + var7
         + ", description="
         + var6
         + ", url="
         + var5
         + ", authors="
         + var4
         + ", mixinConfigs="
         + var3
         + "]";
   }

   public String[] ϡ() {
      long var1 = a ^ 97592107488084L;
      long var10001 = 570816519157036535L;
      return this.н;
   }

   public String Ž() {
      long var1 = a ^ 80857335796917L;
      long var10001 = 4615522915115605589L;
      return this.Ǥ;
   }

   public void ǽ(String[] var1) {
      long var2 = a ^ 123930401583353L;
      long var10002 = 7224742156007201677L;
      this.Թ = var1;
   }

   public C_86EDD6(String var1) {
      long var2 = a ^ 20170325180984L;
      int var10001 = 3 >> 1;
      super();
      long var10012 = 1621571231070439640L;
      this.Ǥ = null;
      long var10010 = 1622546737509470782L;
      this.ĩ = null;
      long var10008 = 1623522346031551213L;
      this.ƅ = null;
      long var10006 = 1622960370755807056L;
      this.Î = null;
      long var10004 = 1622744313598925281L;
      this.Ǩ = null;
      int var10003 = 1;
      String[] var6 = new String[var10001];
      var10003 = (boolean)1;
      var10003 = 3 ^ 3;
      boolean var10005 = true;
      var10004 = 1621410418370602506L;
      class_6489 var10 = class_155.method_16673();
      long var12 = 1623173636400986221L;
      var6[var10003] = var10.comp_4025();
      long var10002 = 1621878988800010572L;
      this.Թ = var6;
      var10006 = 1623367722903649550L;
      this.ӻ = null;
      var10004 = 1623468516863681691L;
      this.н = null;
      this.Ū = var1;
   }

   public void K(String[] var1) {
      long var2 = a ^ 26273054252657L;
      long var10002 = -8445339027194198616L;
      this.Ǩ = var1;
   }

   public void Ԅ(String var1) {
      long var2 = a ^ 14418979896678L;
      long var10002 = -1595410480945276914L;
      this.Î = var1;
   }

   public String[] ƙ() {
      long var1 = a ^ 51886021166376L;
      long var10001 = 1266945481382321905L;
      return this.Ǩ;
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
      // 000: getstatic org/rusherhack/client/impl/C_86EDD6.a J
      // 003: ldc2_w 24164643564192
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -4750411103504146819
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_86EDD6.ѱ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: iload 4
      // 01a: ifeq 046
      // 01d: aload 1
      // 01e: if_acmpne 045
      // 021: goto 031
      // 024: ldc2_w -4747082832188933251
      // 027: lload 2
      // 028: pop2
      // 029: pop2
      // 02a: checkcast net/minecraft/class_151
      // 02d: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 030: athrow
      // 031: bipush 2
      // 032: bipush 3
      // 033: ixor
      // 034: dup
      // 035: dup
      // 036: pop2
      // 037: ireturn
      // 038: ldc2_w -4747082832188933251
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: checkcast net/minecraft/class_151
      // 041: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 044: athrow
      // 045: aload 0
      // 046: iload 4
      // 048: ifeq 05f
      // 04b: ifnull 07e
      // 04e: goto 05e
      // 051: ldc2_w -4747082832188933251
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: checkcast net/minecraft/class_151
      // 05a: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05d: athrow
      // 05e: aload 0
      // 05f: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 062: iload 4
      // 064: ifeq 091
      // 067: aload 1
      // 068: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 06b: if_acmpeq 090
      // 06e: goto 07e
      // 071: ldc2_w -4747082832188933251
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: bipush 0
      // 07f: bipush 1
      // 080: dup
      // 081: pop2
      // 082: ireturn
      // 083: ldc2_w -4747082832188933251
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: checkcast net/minecraft/class_151
      // 08c: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08f: athrow
      // 090: aload 0
      // 091: checkcast org/rusherhack/client/impl/C_86EDD6
      // 094: astore 0
      // 095: aload 1
      // 096: ldc2_w -4747345067857722467
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: getfield org/rusherhack/client/impl/C_86EDD6.Ū Ljava/lang/String;
      // 09f: aload 0
      // 0a0: ldc2_w -4747345067857722467
      // 0a3: lload 2
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: getfield org/rusherhack/client/impl/C_86EDD6.Ū Ljava/lang/String;
      // 0a9: ldc2_w -4747240986075456097
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0b2: iload 4
      // 0b4: ifeq 23b
      // 0b7: ifeq 237
      // 0ba: goto 0ca
      // 0bd: ldc2_w -4747082832188933251
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: checkcast net/minecraft/class_151
      // 0c6: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c9: athrow
      // 0ca: aload 1
      // 0cb: ldc2_w -4748766722434146240
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: getfield org/rusherhack/client/impl/C_86EDD6.Ǥ Ljava/lang/String;
      // 0d4: aload 0
      // 0d5: ldc2_w -4748766722434146240
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: getfield org/rusherhack/client/impl/C_86EDD6.Ǥ Ljava/lang/String;
      // 0de: ldc2_w -4747240986075456097
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 0e7: iload 4
      // 0e9: ifeq 23b
      // 0ec: goto 0fc
      // 0ef: ldc2_w -4747082832188933251
      // 0f2: lload 2
      // 0f3: pop2
      // 0f4: pop2
      // 0f5: checkcast net/minecraft/class_151
      // 0f8: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fb: athrow
      // 0fc: ifeq 237
      // 0ff: goto 10f
      // 102: ldc2_w -4747082832188933251
      // 105: lload 2
      // 106: pop2
      // 107: pop2
      // 108: checkcast net/minecraft/class_151
      // 10b: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10e: athrow
      // 10f: aload 1
      // 110: ldc2_w -4747790116442391898
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: getfield org/rusherhack/client/impl/C_86EDD6.ĩ Ljava/lang/String;
      // 119: aload 0
      // 11a: ldc2_w -4747790116442391898
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: getfield org/rusherhack/client/impl/C_86EDD6.ĩ Ljava/lang/String;
      // 123: ldc2_w -4747240986075456097
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 12c: iload 4
      // 12e: ifeq 23b
      // 131: goto 141
      // 134: ldc2_w -4747082832188933251
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: checkcast net/minecraft/class_151
      // 13d: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 140: athrow
      // 141: ifeq 237
      // 144: goto 154
      // 147: ldc2_w -4747082832188933251
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: checkcast net/minecraft/class_151
      // 150: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 153: athrow
      // 154: aload 1
      // 155: ldc2_w -4748458689764556332
      // 158: lload 2
      // 159: pop2
      // 15a: pop2
      // 15b: getfield org/rusherhack/client/impl/C_86EDD6.Թ [Ljava/lang/String;
      // 15e: aload 0
      // 15f: ldc2_w -4748458689764556332
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: getfield org/rusherhack/client/impl/C_86EDD6.Թ [Ljava/lang/String;
      // 168: ldc2_w -4748761795258897393
      // 16b: lload 2
      // 16c: invokedynamic ¢ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: iload 4
      // 173: ifeq 23b
      // 176: goto 186
      // 179: ldc2_w -4747082832188933251
      // 17c: lload 2
      // 17d: pop2
      // 17e: pop2
      // 17f: checkcast net/minecraft/class_151
      // 182: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 185: athrow
      // 186: ifeq 237
      // 189: goto 199
      // 18c: ldc2_w -4747082832188933251
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: checkcast net/minecraft/class_151
      // 195: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 198: athrow
      // 199: aload 1
      // 19a: ldc2_w -4746812308876871051
      // 19d: lload 2
      // 19e: pop2
      // 19f: pop2
      // 1a0: getfield org/rusherhack/client/impl/C_86EDD6.ƅ Ljava/lang/String;
      // 1a3: aload 0
      // 1a4: ldc2_w -4746812308876871051
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: getfield org/rusherhack/client/impl/C_86EDD6.ƅ Ljava/lang/String;
      // 1ad: ldc2_w -4747240986075456097
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokestatic java/util/Objects.equals (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 1b6: iload 4
      // 1b8: ifeq 23b
      // 1bb: goto 1cb
      // 1be: ldc2_w -4747082832188933251
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: checkcast net/minecraft/class_151
      // 1c7: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ca: athrow
      // 1cb: ifeq 237
      // 1ce: goto 1de
      // 1d1: ldc2_w -4747082832188933251
      // 1d4: lload 2
      // 1d5: pop2
      // 1d6: pop2
      // 1d7: checkcast net/minecraft/class_151
      // 1da: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dd: athrow
      // 1de: aload 1
      // 1df: ldc2_w -4747599979257335431
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: getfield org/rusherhack/client/impl/C_86EDD6.Ǩ [Ljava/lang/String;
      // 1e8: aload 0
      // 1e9: ldc2_w -4747599979257335431
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: getfield org/rusherhack/client/impl/C_86EDD6.Ǩ [Ljava/lang/String;
      // 1f2: ldc2_w -4748761795258897393
      // 1f5: lload 2
      // 1f6: invokedynamic ¢ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fb: iload 4
      // 1fd: ifeq 23b
      // 200: goto 210
      // 203: ldc2_w -4747082832188933251
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: checkcast net/minecraft/class_151
      // 20c: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 20f: athrow
      // 210: ifeq 237
      // 213: goto 223
      // 216: ldc2_w -4747082832188933251
      // 219: lload 2
      // 21a: pop2
      // 21b: pop2
      // 21c: checkcast net/minecraft/class_151
      // 21f: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 222: athrow
      // 223: bipush 5
      // 224: bipush 2
      // 225: ishr
      // 226: dup
      // 227: dup
      // 228: pop2
      // 229: ireturn
      // 22a: ldc2_w -4747082832188933251
      // 22d: lload 2
      // 22e: pop2
      // 22f: pop2
      // 230: checkcast net/minecraft/class_151
      // 233: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 236: athrow
      // 237: bipush 0
      // 238: bipush 1
      // 239: dup
      // 23a: pop2
      // 23b: ireturn
   }

   public String ģ() {
      long var1 = a ^ 127044185811801L;
      long var10001 = -4619267723367990433L;
      return this.ĩ;
   }

   public String ɻ() {
      long var1 = a ^ 27689568167740L;
      long var10001 = -5511836377383023103L;
      return this.Ū;
   }

   public String[] Ӳ() {
      long var1 = a ^ 10397641773027L;
      long var10001 = -2641069311535881065L;
      return this.Թ;
   }

   public String[] Б() {
      long var1 = a ^ 12705708017391L;
      long var10001 = -3292054903804495399L;
      return this.ӻ;
   }

   public void ȷ(String var1) {
      long var2 = a ^ 50907096240237L;
      long var10002 = 347144123629338731L;
      this.ĩ = var1;
   }

   public String Ţ() {
      long var1 = a ^ 16053169779609L;
      long var10001 = 2820648760018048753L;
      return this.Î;
   }

   public void ƌ(String var1) {
      long var2 = a ^ 132582393302512L;
      long var10002 = -7399552495724585691L;
      this.ƅ = var1;
   }

   public void ς(String var1) {
      long var2 = a ^ 99252371426977L;
      long var10002 = -2730955514334378943L;
      this.Ǥ = var1;
   }

   public JsonObject Β() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_86EDD6.a J
      // 003: ldc2_w 104480511987549
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -2599020392557102208
      // 00e: lload 1
      // 00f: invokedynamic ¢ (JJ)I bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: new com/google/gson/JsonObject
      // 017: dup
      // 018: invokespecial com/google/gson/JsonObject.<init> ()V
      // 01b: astore 4
      // 01d: istore 3
      // 01e: sipush 13185
      // 021: ldc2_w 7805400149968715730
      // 024: lload 1
      // 025: lxor
      // 026: pop2
      // 027: pop
      // 028: ldc_w "<enc:30e9f28>"
      // 02b: aload 4
      // 02d: dup_x1
      // 02e: sipush 16721
      // 031: ldc2_w 5121439255548726555
      // 034: lload 1
      // 035: lxor
      // 036: pop2
      // 037: pop
      // 038: ldc_w "<enc:5e9affdc>"
      // 03b: ldc2_w -2601067180234449703
      // 03e: lload 1
      // 03f: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: aload 5
      // 046: ldc2_w -2602165601110579616
      // 049: lload 1
      // 04a: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04f: ldc2_w -2601434898168467012
      // 052: lload 1
      // 053: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: ldc2_w -2601680837617994531
      // 05b: lload 1
      // 05c: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: aload 5
      // 063: dup_x2
      // 064: ldc2_w -2601471795312818755
      // 067: lload 1
      // 068: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: ldc2_w -2601434898168467012
      // 070: lload 1
      // 071: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 076: ldc2_w -2602732076907864229
      // 079: lload 1
      // 07a: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07f: iload 3
      // 080: ifeq 0d7
      // 083: ifnull 0cc
      // 086: goto 093
      // 089: ldc2_w -2602038605367566720
      // 08c: lload 1
      // 08d: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: athrow
      // 093: aload 4
      // 095: sipush 30352
      // 098: ldc2_w 6883142563197139668
      // 09b: lload 1
      // 09c: lxor
      // 09d: pop2
      // 09e: pop
      // 09f: ldc_w "KPoFtZs"
      // 0a2: ldc2_w -2601067180234449703
      // 0a5: lload 1
      // 0a6: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: aload 5
      // 0ad: ldc2_w -2602732076907864229
      // 0b0: lload 1
      // 0b1: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: ldc2_w -2601434898168467012
      // 0b9: lload 1
      // 0ba: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: goto 0cc
      // 0c2: ldc2_w -2602038605367566720
      // 0c5: lload 1
      // 0c6: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: athrow
      // 0cc: aload 5
      // 0ce: ldc2_w -2602335498680508536
      // 0d1: lload 1
      // 0d2: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: iload 3
      // 0d8: ifeq 12f
      // 0db: ifnull 124
      // 0de: goto 0eb
      // 0e1: ldc2_w -2602038605367566720
      // 0e4: lload 1
      // 0e5: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: aload 4
      // 0ed: sipush 31449
      // 0f0: ldc2_w 3905233906045826719
      // 0f3: lload 1
      // 0f4: lxor
      // 0f5: pop2
      // 0f6: pop
      // 0f7: ldc_w "C0t6u<w!n:i"
      // 0fa: ldc2_w -2601680837617994531
      // 0fd: lload 1
      // 0fe: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 103: aload 5
      // 105: ldc2_w -2602335498680508536
      // 108: lload 1
      // 109: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10e: ldc2_w -2601434898168467012
      // 111: lload 1
      // 112: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: goto 124
      // 11a: ldc2_w -2602038605367566720
      // 11d: lload 1
      // 11e: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: athrow
      // 124: aload 5
      // 126: ldc2_w -2602899690366997963
      // 129: lload 1
      // 12a: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: ifnull 16b
      // 132: aload 4
      // 134: sipush 11963
      // 137: ldc2_w 4766398745773564661
      // 13a: lload 1
      // 13b: lxor
      // 13c: pop2
      // 13d: pop
      // 13e: ldc_w "HgQ"
      // 141: ldc2_w -2601067180234449703
      // 144: lload 1
      // 145: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: aload 5
      // 14c: ldc2_w -2602899690366997963
      // 14f: lload 1
      // 150: invokedynamic ÿ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: ldc2_w -2601434898168467012
      // 158: lload 1
      // 159: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15e: goto 16b
      // 161: ldc2_w -2602038605367566720
      // 164: lload 1
      // 165: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16a: athrow
      // 16b: new com/google/gson/JsonArray
      // 16e: dup
      // 16f: invokespecial com/google/gson/JsonArray.<init> ()V
      // 172: astore 0
      // 173: aload 5
      // 175: ldc2_w -2602966213876935548
      // 178: lload 1
      // 179: invokedynamic ÿ (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: dup
      // 17f: astore 7
      // 181: arraylength
      // 182: istore 6
      // 184: bipush 5
      // 185: bipush 3
      // 186: ishr
      // 187: bipush 1
      // 188: dup
      // 189: pop2
      // 18a: dup
      // 18b: istore 8
      // 18d: iload 6
      // 18f: if_icmpge 1bb
      // 192: aload 7
      // 194: iload 8
      // 196: aaload
      // 197: astore 9
      // 199: iinc 8 1
      // 19c: aload 0
      // 19d: aload 9
      // 19f: ldc2_w -2601581886065423344
      // 1a2: lload 1
      // 1a3: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: iload 3
      // 1a9: ifeq 1dd
      // 1ac: iload 8
      // 1ae: goto 18d
      // 1b1: ldc2_w -2602038605367566720
      // 1b4: lload 1
      // 1b5: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: athrow
      // 1bb: aload 4
      // 1bd: sipush 26287
      // 1c0: ldc2_w 7022750635499858662
      // 1c3: lload 1
      // 1c4: lxor
      // 1c5: pop2
      // 1c6: pop
      // 1c7: ldc_w "F s=h't"
      // 1ca: ldc2_w -2601680837617994531
      // 1cd: lload 1
      // 1ce: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d3: aload 0
      // 1d4: ldc2_w -2602634975160042891
      // 1d7: lload 1
      // 1d8: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1dd: new com/google/gson/JsonArray
      // 1e0: dup
      // 1e1: invokespecial com/google/gson/JsonArray.<init> ()V
      // 1e4: astore 7
      // 1e6: aload 5
      // 1e8: ldc2_w -2601005776604175319
      // 1eb: lload 1
      // 1ec: invokedynamic ÿ (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f1: dup
      // 1f2: astore 6
      // 1f4: arraylength
      // 1f5: istore 8
      // 1f7: bipush 3
      // 1f8: bipush 2
      // 1f9: ishr
      // 1fa: bipush 1
      // 1fb: dup
      // 1fc: pop2
      // 1fd: dup
      // 1fe: istore 9
      // 200: iload 8
      // 202: if_icmpge 22d
      // 205: aload 6
      // 207: iload 9
      // 209: aaload
      // 20a: astore 0
      // 20b: iinc 9 1
      // 20e: aload 7
      // 210: aload 0
      // 211: ldc2_w -2601581886065423344
      // 214: lload 1
      // 215: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: iload 9
      // 21c: iload 3
      // 21d: ifeq 346
      // 220: goto 200
      // 223: ldc2_w -2602038605367566720
      // 226: lload 1
      // 227: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: athrow
      // 22d: aload 4
      // 22f: sipush 13426
      // 232: ldc2_w 2134267530961713205
      // 235: lload 1
      // 236: lxor
      // 237: pop2
      // 238: pop
      // 239: ldc_w "xt[xVoT{A0cxGn\\r[n"
      // 23c: ldc2_w -2601067180234449703
      // 23f: lload 1
      // 240: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: aload 7
      // 247: ldc2_w -2602634975160042891
      // 24a: lload 1
      // 24b: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 250: aload 5
      // 252: ldc2_w -2602498900936003477
      // 255: lload 1
      // 256: invokedynamic ÿ (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25b: iload 3
      // 25c: ifeq 319
      // 25f: ifnull 30e
      // 262: goto 26f
      // 265: ldc2_w -2602038605367566720
      // 268: lload 1
      // 269: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: athrow
      // 26f: aload 5
      // 271: ldc2_w -2602498900936003477
      // 274: lload 1
      // 275: invokedynamic ÿ (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27a: iload 3
      // 27b: ifeq 319
      // 27e: goto 28b
      // 281: ldc2_w -2602038605367566720
      // 284: lload 1
      // 285: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: athrow
      // 28b: arraylength
      // 28c: ifle 30e
      // 28f: goto 29c
      // 292: ldc2_w -2602038605367566720
      // 295: lload 1
      // 296: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29b: athrow
      // 29c: new com/google/gson/JsonArray
      // 29f: dup
      // 2a0: invokespecial com/google/gson/JsonArray.<init> ()V
      // 2a3: astore 6
      // 2a5: aload 5
      // 2a7: ldc2_w -2602498900936003477
      // 2aa: lload 1
      // 2ab: invokedynamic ÿ (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b0: dup
      // 2b1: astore 8
      // 2b3: arraylength
      // 2b4: istore 9
      // 2b6: bipush 2
      // 2b7: bipush 5
      // 2b8: iand
      // 2b9: bipush 1
      // 2ba: dup
      // 2bb: pop2
      // 2bc: dup
      // 2bd: istore 0
      // 2be: iload 9
      // 2c0: if_icmpge 2eb
      // 2c3: aload 8
      // 2c5: iload 0
      // 2c6: aaload
      // 2c7: astore 7
      // 2c9: iinc 0 1
      // 2cc: aload 6
      // 2ce: aload 7
      // 2d0: ldc2_w -2601581886065423344
      // 2d3: lload 1
      // 2d4: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d9: iload 0
      // 2da: iload 3
      // 2db: ifeq 346
      // 2de: goto 2be
      // 2e1: ldc2_w -2602038605367566720
      // 2e4: lload 1
      // 2e5: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: athrow
      // 2eb: aload 4
      // 2ed: sipush 6098
      // 2f0: ldc2_w 1605332491716385690
      // 2f3: lload 1
      // 2f4: lxor
      // 2f5: pop2
      // 2f6: pop
      // 2f7: ldc_w "<enc:76a756f>"
      // 2fa: ldc2_w -2601680837617994531
      // 2fd: lload 1
      // 2fe: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 303: aload 6
      // 305: ldc2_w -2602634975160042891
      // 308: lload 1
      // 309: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30e: aload 5
      // 310: ldc2_w -2602247851707962882
      // 313: lload 1
      // 314: invokedynamic ÿ (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 319: iload 3
      // 31a: ifeq 345
      // 31d: ifnull 3bb
      // 320: goto 32d
      // 323: ldc2_w -2602038605367566720
      // 326: lload 1
      // 327: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32c: athrow
      // 32d: aload 5
      // 32f: ldc2_w -2602247851707962882
      // 332: lload 1
      // 333: invokedynamic ÿ (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 338: goto 345
      // 33b: ldc2_w -2602038605367566720
      // 33e: lload 1
      // 33f: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: athrow
      // 345: arraylength
      // 346: ifle 3bb
      // 349: new com/google/gson/JsonArray
      // 34c: dup
      // 34d: invokespecial com/google/gson/JsonArray.<init> ()V
      // 350: astore 6
      // 352: aload 5
      // 354: ldc2_w -2602247851707962882
      // 357: lload 1
      // 358: invokedynamic ÿ (Ljava/lang/Object;JJ)[Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35d: dup
      // 35e: astore 8
      // 360: arraylength
      // 361: istore 9
      // 363: bipush 3
      // 364: bipush 4
      // 365: iand
      // 366: bipush 1
      // 367: dup
      // 368: pop2
      // 369: dup
      // 36a: istore 0
      // 36b: iload 9
      // 36d: if_icmpge 398
      // 370: aload 8
      // 372: iload 0
      // 373: aaload
      // 374: astore 7
      // 376: iinc 0 1
      // 379: aload 6
      // 37b: aload 7
      // 37d: ldc2_w -2601581886065423344
      // 380: lload 1
      // 381: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: iload 3
      // 387: ifeq 3bb
      // 38a: iload 0
      // 38b: goto 36b
      // 38e: ldc2_w -2602038605367566720
      // 391: lload 1
      // 392: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 397: athrow
      // 398: aload 4
      // 39a: sipush 23991
      // 39d: ldc2_w 4858773835039379956
      // 3a0: lload 1
      // 3a1: lxor
      // 3a2: pop2
      // 3a3: pop
      // 3a4: ldc_w "\\V~PnF0btQx[xGn"
      // 3a7: ldc2_w -2601067180234449703
      // 3aa: lload 1
      // 3ab: invokedynamic ¢ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: aload 6
      // 3b2: ldc2_w -2602634975160042891
      // 3b5: lload 1
      // 3b6: invokedynamic Y (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bb: aload 4
      // 3bd: iload 3
      // 3be: ifne 3f2
      // 3c1: ldc2_w -2602445000397347729
      // 3c4: lload 1
      // 3c5: invokedynamic ¢ (JJ)Z bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ca: ifeq 3e8
      // 3cd: goto 3da
      // 3d0: ldc2_w -2602038605367566720
      // 3d3: lload 1
      // 3d4: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d9: athrow
      // 3da: bipush 0
      // 3db: goto 3e9
      // 3de: ldc2_w -2602038605367566720
      // 3e1: lload 1
      // 3e2: invokedynamic ¢ (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e7: athrow
      // 3e8: bipush 1
      // 3e9: ldc2_w -2602557209287526838
      // 3ec: lload 1
      // 3ed: invokedynamic ¢ (ZJJ)V bsm=org/rusherhack/client/impl/C_86EDD6.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f2: areturn
   }

   @Override
   public int hashCode() {
      long var1 = a ^ 19332014095927L;
      long var10000 = 7677278720768120198L;
      int var3 = Η();

      try {
         int var6 = (int)e;
         int var10002 = 1;
         Object[] var7 = new Object[var6];
         var10002 = (boolean)1;
         var10002 = 2 & 5;
         int var10004 = 1;
         long var15 = 7676683255026325258L;
         var7[var10002] = this.Ū;
         var10002 = 5 >> 2;
         var10004 = 5 >> 2;
         long var17 = 7678630476163462359L;
         var7[var10002] = this.Ǥ;
         boolean var18 = true;
         long var19 = 7677355763882061361L;
         var7[2] = this.ĩ;
         var18 = true;
         long var21 = 7677812274418701635L;
         int var10003 = b<"¢">(this.Թ, 7677116471486150976L, var1);
         long var22 = 7675449472534698603L;
         var7[3] = var10003;
         var18 = true;
         long var24 = 7676644179880636130L;
         var7[4] = this.ƅ;
         var18 = true;
         long var26 = 7676990941929743854L;
         var10003 = b<"¢">(this.Ǩ, 7677116471486150976L, var1);
         long var27 = 7675449472534698603L;
         var7[5] = var10003;
         int var8 = b<"¢">(var7, 7677060464436216932L, var1);
         long var9 = 7676399429775758597L;
         if (!Setting.ϓ()) {
            var3++;
            long var13 = 7678159689835418380L;
            o(var3);
         }

         return var8;
      } catch (class_151 var4) {
         long var10001 = 7676945490699497450L;
         throw a(var4);
      }
   }

   public String Ӎ() {
      long var1 = a ^ 117203207531824L;
      long var10001 = 8759378374385925605L;
      return this.ƅ;
   }

   public void ɉ(String[] var1) {
      long var2 = a ^ 85957433330376L;
      long var10002 = -2416211477575340949L;
      this.н = var1;
   }

   public static String p(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_86EDD6.a J
      // 03: ldc2_w 24537063022596
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 5
      // 0c: bipush 4
      // 0d: ishl
      // 0e: bipush 3
      // 0f: bipush 2
      // 10: ishl
      // 11: bipush 3
      // 12: ixor
      // 13: ixor
      // 14: bipush 4
      // 15: dup
      // 16: ishl
      // 17: bipush 3
      // 18: bipush 5
      // 19: iand
      // 1a: dup
      // 1b: ishl
      // 1c: ixor
      // 1d: bipush 4
      // 1e: dup
      // 1f: ishl
      // 20: bipush 5
      // 21: bipush 2
      // 22: bipush 3
      // 23: ixor
      // 24: ishl
      // 25: ixor
      // 26: aload 5
      // 28: checkcast java/lang/String
      // 2b: dup
      // 2c: astore 5
      // 2e: ldc2_w -5422912993036433910
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: invokevirtual java/lang/String.length ()I
      // 37: dup
      // 38: newarray 5
      // 3a: bipush 1
      // 3b: dup
      // 3c: pop2
      // 3d: swap
      // 3e: bipush 5
      // 3f: bipush 2
      // 40: ishr
      // 41: isub
      // 42: dup_x2
      // 43: istore 0
      // 44: astore 3
      // 45: istore 6
      // 47: dup_x2
      // 48: pop
      // 49: istore 4
      // 4b: pop
      // 4c: iflt a0
      // 4f: aload 3
      // 50: aload 5
      // 52: iload 0
      // 53: dup_x1
      // 54: ldc2_w -5424637584534487233
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: invokevirtual java/lang/String.charAt (I)C
      // 5d: iinc 0 -1
      // 60: iload 4
      // 62: ixor
      // 63: i2c
      // 64: castore
      // 65: iload 0
      // 66: iflt a0
      // 69: goto 79
      // 6c: ldc2_w -5423746849396231719
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 3
      // 7a: aload 5
      // 7c: iload 0
      // 7d: iinc 0 -1
      // 80: dup_x1
      // 81: ldc2_w -5424637584534487233
      // 84: lload 1
      // 85: pop2
      // 86: pop2
      // 87: invokevirtual java/lang/String.charAt (I)C
      // 8a: iload 6
      // 8c: ixor
      // 8d: i2c
      // 8e: castore
      // 8f: iload 0
      // 90: goto 4c
      // 93: ldc2_w -5423746849396231719
      // 96: lload 1
      // 97: pop2
      // 98: pop2
      // 99: checkcast net/minecraft/class_151
      // 9c: invokestatic org/rusherhack/client/impl/C_86EDD6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9f: athrow
      // a0: new java/lang/String
      // a3: dup
      // a4: aload 3
      // a5: invokespecial java/lang/String.<init> ([C)V
      // a8: areturn
   }

   public static void o(int var0) {
      ǿ = var0;
   }

   public static int ѱ() {
      return ǿ;
   }

   public static int Η() {
      int var0 = ѱ();

      try {
         return var0 == 0 ? 13 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var14 = a ^ 25105421390560L;
      a();
      long var10001 = 457479089858641883L;
      o(92);
      Cipher var5;
      Cipher var10000 = var5 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var14 << var6 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var12 = new String[17];
      int var10 = 0;
      String var9 = "©\u0090\u009b\u0085k\u0017I¥8\u0085a Ì7á\u0010rBùôû\u009c\u001b\u0091Dö\u0094;B©\u0016Ö ^»Ú\u0091x\u0092\\yûábÁõ\u0001xpµÈ£\u0003Y\u0096\u0016½úxý½\u0013:Ø\u008e \u0004ü>XÂDóºô<Y\tä\u001a\u0087Âþ\u001dhÛäÀO\u000fæe\u0091\u001e{¡å8\u0010iºÞ@±\u001brÛd\u001e\u008a×Y\u0094öÙ0}¸ø\u001b×\u009c\u0081ýÖ\u0089\"c\u0095y·&¬ÀR\u007f\u0011V\u0094\tá\u0005*\u0097¹°\fê\u008a<Py¿<lã «&°h\u009d\u0013ã\u0018\u000f\u0084êÄ\tñB\u0099·Û\u0082xc¼ÝYfÑm\u0095ÇÅ÷\u009d\u0018:{ûË\u000bàvpÐPªÔ`U\u0092\u008bB1à$ìÚ\u0091l\u0010Ãày§ë\u0012\u0098/\u0003ÁM×\u001b\u0086\u0089\u000f\u0010°PGz`$\u0089kÅk\u00110~\u0088¾/ v¤ÿKÒá(\u0096B\u0014ð#yi\u0001DB\u0001D&Òú±á\u008aµÄ1XOÓð\u0010X\u000b\u000e:ñ}rúãà²}5n(B °\u0087ä® ¼ìÒ³JKêW\u0098¥Ù)EgC+6èTfÑóß}¾Úo8E\u0019ã\b¢Wp û\u001ciW\u008b~÷U]²ÕVxêà1ñ»\u0006 ËoÍñV9iOÈè\u0096ég±*Þ\u001fPaÅ\r\u0081N\u001e\u0005E\f?\u0010Ú~i;§\u0007É?½!\u0014e»ù\u0091Ð <V\u0014n\u008e\u0083+\u000f¡\u0091âotß,z\u0018\u00adsè\u008fIf@x\u0005\u0012*\u0019Qn\u001e";
      int var11 = "©\u0090\u009b\u0085k\u0017I¥8\u0085a Ì7á\u0010rBùôû\u009c\u001b\u0091Dö\u0094;B©\u0016Ö ^»Ú\u0091x\u0092\\yûábÁõ\u0001xpµÈ£\u0003Y\u0096\u0016½úxý½\u0013:Ø\u008e \u0004ü>XÂDóºô<Y\tä\u001a\u0087Âþ\u001dhÛäÀO\u000fæe\u0091\u001e{¡å8\u0010iºÞ@±\u001brÛd\u001e\u008a×Y\u0094öÙ0}¸ø\u001b×\u009c\u0081ýÖ\u0089\"c\u0095y·&¬ÀR\u007f\u0011V\u0094\tá\u0005*\u0097¹°\fê\u008a<Py¿<lã «&°h\u009d\u0013ã\u0018\u000f\u0084êÄ\tñB\u0099·Û\u0082xc¼ÝYfÑm\u0095ÇÅ÷\u009d\u0018:{ûË\u000bàvpÐPªÔ`U\u0092\u008bB1à$ìÚ\u0091l\u0010Ãày§ë\u0012\u0098/\u0003ÁM×\u001b\u0086\u0089\u000f\u0010°PGz`$\u0089kÅk\u00110~\u0088¾/ v¤ÿKÒá(\u0096B\u0014ð#yi\u0001DB\u0001D&Òú±á\u008aµÄ1XOÓð\u0010X\u000b\u000e:ñ}rúãà²}5n(B °\u0087ä® ¼ìÒ³JKêW\u0098¥Ù)EgC+6èTfÑóß}¾Úo8E\u0019ã\b¢Wp û\u001ciW\u008b~÷U]²ÕVxêà1ñ»\u0006 ËoÍñV9iOÈè\u0096ég±*Þ\u001fPaÅ\r\u0081N\u001e\u0005E\f?\u0010Ú~i;§\u0007É?½!\u0014e»ù\u0091Ð <V\u0014n\u008e\u0083+\u000f¡\u0091âotß,z\u0018\u00adsè\u008fIf@x\u0005\u0012*\u0019Qn\u001e"
         .length();
      char var8 = ' ';
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var9.substring(++var17, var17 + var8);
         byte var21 = -1;

         while (true) {
            byte[] var13 = var5.doFinal(var18.getBytes("ISO-8859-1"));
            String var27 = a(var13).intern();
            switch (var21) {
               case 0:
                  var12[var10++] = var27;
                  if ((var17 += var8) >= var11) {
                     b = var12;
                     c = new String[17];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7353216529842639606L;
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
                     long var31 = ((long)var4[0] & 255L) << 56
                        | ((long)var4[1] & 255L) << 48
                        | ((long)var4[2] & 255L) << 40
                        | ((long)var4[3] & 255L) << 32
                        | ((long)var4[4] & 255L) << 24
                        | ((long)var4[5] & 255L) << 16
                        | ((long)var4[6] & 255L) << 8
                        | (long)var4[7] & 255L;
                     byte var25 = -1;
                     e = var31;
                     return;
                  }

                  var8 = var9.charAt(var17);
                  break;
               default:
                  var12[var10++] = var27;
                  if ((var17 += var8) < var11) {
                     var8 = var9.charAt(var17);
                     continue label37;
                  }

                  var9 = "Þá;Ãû¶£\u0004sd\u0082:gN\ro\u000bd\u0083â0\u008dÒ4ùm5µ\u0011ÎpÃ(É\u0018\u0098\u0015úkÀ\u009a ¢9ÍD\u0005h\u0010G?¯\u00ad\u0002÷´\u0095îºlÔÌc;\u0092";
                  var11 = "Þá;Ãû¶£\u0004sd\u0082:gN\ro\u000bd\u0083â0\u008dÒ4ùm5µ\u0011ÎpÃ(É\u0018\u0098\u0015úkÀ\u009a ¢9ÍD\u0005h\u0010G?¯\u00ad\u0002÷´\u0095îºlÔÌc;\u0092"
                     .length();
                  var8 = '0';
                  var17 = -1;
            }

            var18 = var9.substring(++var17, var17 + var8);
            var21 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6058;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_86EDD6", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_86EDD6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 35;
               case 1 -> 12;
               case 2 -> 40;
               case 3 -> 33;
               case 4 -> 58;
               case 5 -> 37;
               case 6 -> 28;
               case 7 -> 39;
               case 8 -> 1;
               case 9 -> 30;
               case 10 -> 27;
               case 11 -> 2;
               case 12 -> 10;
               case 13 -> 51;
               case 14 -> 43;
               case 15 -> 53;
               case 16 -> 5;
               case 17 -> 61;
               case 18 -> 6;
               case 19 -> 7;
               case 20 -> 50;
               case 21 -> 55;
               case 22 -> 22;
               case 23 -> 59;
               case 24 -> 57;
               case 25 -> 54;
               case 26 -> 52;
               case 27 -> 45;
               case 28 -> 18;
               case 29 -> 16;
               case 30 -> 26;
               case 31 -> 48;
               case 32 -> 46;
               case 33 -> 41;
               case 34 -> 38;
               case 35 -> 56;
               case 36 -> 29;
               case 37 -> 0;
               case 38 -> 47;
               case 39 -> 21;
               case 40 -> 44;
               case 41 -> 17;
               case 42 -> 11;
               case 43 -> 63;
               case 44 -> 4;
               case 45 -> 32;
               case 46 -> 49;
               case 47 -> 25;
               case 48 -> 3;
               case 49 -> 60;
               case 50 -> 8;
               case 51 -> 9;
               case 52 -> 62;
               case 53 -> 31;
               case 54 -> 20;
               case 55 -> 14;
               case 56 -> 36;
               case 57 -> 19;
               case 58 -> 15;
               case 59 -> 34;
               case 60 -> 24;
               case 61 -> 42;
               case 62 -> 13;
               default -> 23;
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

   private static void a() {
      f[0] = "z+J|tgf1H nsv2\u00031j{p7Y|o\u007fe5\u0003Ϛ";
      f[1] = int.class;
      g[1] = "java/lang/Integer";
      f[2] = "\u000bJ\n`g\u0011\u0000E\u001b/\u001a\t\u0013B\u0012f";
      f[3] = "\u0000'\"2s?\u001e/8}\u001c8\u0018'- ";
      f[4] = "H~\u0000_hA=^\u000bPy\u000e\\P\u0000[}T(";
      f[5] = ")m\u001fK\u0014'\\M\u0014D\u0005h=C\u001fO\u00012I";
      f[6] = boolean.class;
      g[6] = "java/lang/Boolean";
      f[7] = "\u001a=\u0000R_no\u001d\u000b]N!\u0012\u0005\u0018ZGhz";
      f[8] = "G\u0006XuHkY\u000eB:)|G\u0002M`\u0015";
      f[9] = "kO'\u001ds\u0006`@6R\u0012\bkK2\b";
      f[10] = "Z\u0012Yn\u00124Z\u0012N2\u001e;@YN,\u001e.G(\u001cuN";
      f[11] = "\u0015m\u0018BlK`M\u0013M}\u0004\u001dU\u0000JtMu";
      f[12] = "p\u0007\u000fV\u001a\u001a\u0005'\u0004Y\u000bUx?\u0017^\u0002\u001c\u0010";
      f[13] = "?<WQ\u0002\nJ\u001c\\^\u0013E7\u0004OY\u001a\f_";
      f[14] = "$\u001d$#=\u001d$\u001d3\u007f1\u0012>V3a1\u00079'a8e";
      f[15] = "'d\\pGs'dK,K|=/K2Ki:^\u001ej\u0012#";
      f[16] = "\u001b\bY#Y\u0010\u0007\u0012[\u007fC\u0004\u0017\u0011\u0010nD\u0017\u0011TMh_\u0011\u001d\u0014Y#x\u0000\u0000\u000eWcL";
      f[17] = "\u000elFk\u0016\t\u0002dG _\u0001\u001elEk;\u0015\u0002mj7\u0003\u0007\u0014";
      f[18] = void.class;
      g[18] = "java/lang/Void";
      f[19] = "GH]%M\u001bK@\\n\u0004\u0013WH^%`\u0007KI\u007fi@\u0011GS";
      f[20] = "A\f^vnTM\u0004_='\\Q\f]vCHM\rv4lVG\rG";
      f[21] = "Uvi\u0000\u00074Ilk\\\u001d Yo M\u0019(_jz\u0000\u001c,Jh Œ";
      f[22] = "EI)g}\u001fYS+;g\u000bIP`*c\u0003OU:gϋ";
      f[23] = "!I\u0011Xa}*F\u0000\u0017\u0006\u007f?M\u0000\\=";
      f[24] = "K\u0007'S\u007f9>',\\nv_)'Wj,+";
      f[25] = ".)J@lf[\tAO}):\u0007JDysN";
      f[26] = char.class;
      g[26] = "java/lang/Character";
      f[27] = "\t@M#\u0012>|`F,\u0003q\u001dnM'\u0007+i";
      f[28] = "s)Xu\u0004n':\u001e;fy.\u001e]0\u0007c&ECv\u001f}5$P%];I|Lp\u001a}pz\u001bw\u0000\u0005";
      f[29] = "\t\u0000Ik@\u0002Z\u0016Q\tыkG\u0017EoM\u0010@\u001eW\t";
      f[30] = "FC\u0013O\u000eG@\u0014\u0014Uv\u0015\u001fGSz\n~\u0000H@U\t\u0005\u0007AR3\u0017F\u0006\u0013I\t\u0014\u0015\u001cB)";
      f[31] = "L5\fOIT\u001dk\u0011\u001d-ZJ`\tOjJ#{\u0012KK[X|\u001bY-K\u0012|\u0019F]\u001aLaK\"";
      f[32] = "\u001a\u0004\u0015\u0014\u0017wI\u0012\rvń\u001e\u0012\u0018J\n\u001d'\u0014OM\u0010";
      f[33] = "\u0005E\u000ft;)VS\u0017\u0016ϖ@KR\u0003p6;L[\u0011\u0016";
      f[34] = "a{\u0006yYag!\u001277yauoqZ*qaVw\r-k\u0019\u0002tEk6(U3Or\rr\u00115Yoqi\u0012pI\u0010";
      f[35] = "v\u000bwv-lcRbuFǺ\u001cWeqy&w\u0006zq8\u001ew\u0015a}9bl\u0016$mF";
      f[36] = "\u001dYfHXp\u001dE>U4.IX?*VrY[#KE!\u001b\u001d_UR'F\\$R[5 ";
      f[37] = "#OY|m\u0007pYA\u001eǿn#ZM%\"\b)G\u0003`";
      f[38] = ":qQrOOigI\u0010û&2m\u000elE\u001f4:\tv";
      f[39] = "aS\u007f[eH5@9\u0015\u0007C2Df/`O6?dX~['^w\u000b<\u001d[@`\ra\\ Gi\u001f\u0007";
      f[40] = "pY5\u0000_IpEm\u001d3\u001a4^e\u0006HwsYb\u0018K\u001aq]4\t3I7Mv\u001a^K3\u001bgb\u000f\u000e/\u001c4\t^\u0011/]\f";
      f[41] = "W\u0001d\u007f?2\u0004\u0017|\u001dį[_\u001d;a5bYJ<{";
      f[42] = "m_S;p\b>IKYkab_S%9\f<KU#\u0002_-KJbo\u00019MLY";
      f[43] = "\fPfL#3\bQlNR=\u0002Ootnn_\u0017\u0017\u001a?l\u0019R.\u001chk\u0003*";
      f[44] = "tGW!^.'QOCӟGtRCx\u0011!~O\r=";
      f[45] = "H\f |**]U5\u007fA\u0383\"P2{~`I\u0001-{?X";
      f[46] = "^+\u000e> R\r=\u0016\\ǟ;V7Q *\u0002P`V:";
      f[47] = "u\u0001c\u0016\\8&\u0017{tЛQu\u0014wO\u00137\u007f\t9\n";
      f[48] = "U!\u000eIF\u000b\u0019:I\r6\u000e\t!\u0016\u0017Z<]cHO\rk\r'\u0007\u001fG\u000e\t&\r\u001d6";
      f[49] = "R\u0005Kgw\u0018_\u0010\u0011?\u0017\bT\u0016(az[D\u0002\u0011g-\\^zC&j\u000fG\u0006X%/\u001f8";
      f[50] = "\u001e\u0004L~eVM\u0012T\u001cǻ?\u0016\u0018\u0013`o\u0006\u0010O\u0014z";
      f[51] = "{\u001dOQ[G}G[\u001f5_{\u0013~\u001aRNz\u0005Z\u00115\u000fzEZ\u0018\f\t-B@`\f[-\u0003^Y\n\f*\u0019&\u000bKKy\u0000Z\u0010H\u000ei\u007f";
      f[52] = "\u001dmR\u0015/\u0010N{Jw:ySz^\u0011\"\u0002TsLw6\u0007QrH\u000b-\u0004\u0014b7";
      f[53] = "8~\u000f\u0014\u001d\rlmIZ\u007f\u000b{o\u001fO\u0004f`.\u000fS\u0003\u0007s}M\u0015\u007f\u0004>k\u000eW\u001e\u0017m)H+C\u001f`-N@\u0012\u0000`lv";
      f[54] = ":[\u0018K \u0014<\f\u001fQXInPMK8-|PKQ'V{YY7";
      f[55] = "\u0017w91hE\u00004 {Xćz5&q$VC3qv>.Caq7 \u0017E6v-X";
      f[56] = "G\u001d[~\u0013b\u0017]\u001asc˩)ZN/\u001f}\u0010\\\u0019(\u0005\u0005\u0010\u000e\u0019i\u001b<\u0016Y\u001esc";
      f[57] = "\u001e\u0010z\u0014\u001fGM\u0006bv՜.\u001e\u0005nMPH\u0014\u0018 \b";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(686765478492156L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(686765478492156L, 0L);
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
               var23 = b(686765478492156L, 0L);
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
         if (var8 != 255 && var8 != 197 && var8 != 'W' && var8 != 202) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 162) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 255) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 197) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'W') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_86EDD6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
