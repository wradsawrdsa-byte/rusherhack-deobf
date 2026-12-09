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
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_820DD8 extends ToggleableModule {
   private final EnumSetting<Enum_853368> æ;
   private final NumberSetting<Integer> ș;
   private static final long a = C_D10D50.a(-4184194818355354803L, -4084271172133424948L, MethodHandles.lookup().lookupClass()).a(80428655932144L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[90];
   private static final String[] k = new String[90];

   public Module_820DD8() {
      long var1 = a ^ 6771249401793L;
      short var10005 = 899;
      long var10006 = 8001412348832159175L ^ var1;
      String var6 = C_78E698.ġ("\\u0019f2`0u");
      short var12 = 22635;
      long var10007 = 8798195023030505005L ^ var1;
      var10007 = 3029707501539021962L;
      super(var6, "Spam servers with packets", ModuleCategory.MISC);
      short var13 = 12939;
      var10007 = 4797730930879800523L ^ var1;
      var10007 = 3031889770492448623L;
      String var14 = C_78E698.ġ("<enc:52294ab7>");
      var10007 = 3030961189876160611L;
      this.æ = new EnumSetting<>(var14, Enum_853368.SWAP);
      var10005 = 20597;
      var10006 = 882280957117679156L ^ var1;
      var10006 = 3028933737857026540L;
      int var17 = d<"x">(13264, 7232401162138813909L ^ var1);
      int var10008 = 1;
      var10007 = 3030118972035971271L;
      Integer var18 = var17;
      int var24 = 2 ^ 3;
      int var10009 = 2 ^ 3;
      long var26 = 3030118972035971271L;
      Integer var25 = var24;
      var10008 = d<"x">(19582, 1870854516421851768L ^ var1);
      boolean var10010 = true;
      long var28 = 3030118972035971271L;
      this.ș = new NumberSetting<>("Spam servers with packets", var18, var25, var10008);
      int var10003 = 1;
      Setting[] var10001 = new Setting[2];
      var10003 = (boolean)1;
      var10003 = 5 >> 3;
      int var8 = 1;
      long var9 = 3031542190455554492L;
      var10001[var10003] = this.æ;
      var10003 = 3 >> 1;
      var8 = 3 >> 1;
      long var11 = 3029647146550272274L;
      var10001[var10003] = this.ș;
      e<"e">(this, var10001, 3029100804907229887L, var1);
   }

   @Subscribe
   private void Ւ(EventQuit var1) {
      long var2 = a ^ 82364771147886L;
      long var10001 = 5025447356646373885L;
      this.toggle();
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 96944284911023L;
      long var10001 = 2340866356065766354L;
      var10001 = 2334113688868466494L;
      return this.æ.getDisplayValue();
   }

   @Subscribe
   private void ȃ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_820DD8.a J
      // 003: ldc2_w 27390367538026
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -90220840669476997
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -91992501476633321
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_820DD8.æ Lorg/rusherhack/core/setting/EnumSetting;
      // 021: ldc2_w -98592643879484121
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/client/impl/Enum_853368
      // 02d: ldc2_w -91121409392417812
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Enum.ordinal ()I
      // 036: tableswitch 2837 0 11 62 215 614 729 1288 1653 2837 1976 2137 2343 2585 2721
      // 074: bipush 0
      // 075: goto 085
      // 078: ldc2_w -90520671966995749
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: bipush 0
      // 086: ifne ad4
      // 089: bipush 1
      // 08a: dup
      // 08b: pop2
      // 08c: dup
      // 08d: istore 0
      // 08e: aload 1
      // 08f: ldc2_w -98966187183082055
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: getfield org/rusherhack/client/impl/Module_820DD8.ș Lorg/rusherhack/core/setting/NumberSetting;
      // 098: ldc2_w -98592643879484121
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a1: checkcast java/lang/Integer
      // 0a4: ldc2_w -98392275270029595
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual java/lang/Integer.intValue ()I
      // 0ad: if_icmpge b4b
      // 0b0: ldc2_w -92316730272564913
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b9: ldc2_w -98540046989874250
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c2: ldc2_w -90435353364083016
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 0cb: new net/minecraft/class_2846
      // 0ce: dup
      // 0cf: ldc2_w -98861649818075176
      // 0d2: lload 2
      // 0d3: pop2
      // 0d4: pop2
      // 0d5: getstatic net/minecraft/class_2846$class_2847.field_12969 Lnet/minecraft/class_2846$class_2847;
      // 0d8: ldc2_w -90575831394107640
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: getstatic net/minecraft/class_2338.field_10980 Lnet/minecraft/class_2338;
      // 0e1: iinc 0 1
      // 0e4: ldc2_w -90285760095153269
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 0ed: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 0f0: ldc2_w -91127600675926787
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast net/minecraft/class_2596
      // 0f9: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 0fc: iload 0
      // 0fd: goto 08e
      // 100: ldc2_w -90520671966995749
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: checkcast net/minecraft/class_151
      // 109: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10c: athrow
      // 10d: new net/minecraft/class_2828$class_2829
      // 110: dup
      // 111: ldc2_w -92316730272564913
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11a: ldc2_w -98540046989874250
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 123: ldc2_w -92141280533742958
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 12c: ldc2_w -92316730272564913
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 135: ldc2_w -98540046989874250
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 13e: ldc2_w -91956048373341955
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 147: ldc2_w -92316730272564913
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 150: ldc2_w -98540046989874250
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 159: ldc2_w -91023643026482297
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 162: bipush 2
      // 163: bipush 3
      // 164: ixor
      // 165: dup
      // 166: dup
      // 167: pop2
      // 168: ldc2_w -92316730272564913
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 171: ldc2_w -98540046989874250
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 17a: ldc2_w -97196691431040987
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: getfield net/minecraft/class_1297.field_5976 Z
      // 183: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 186: astore 0
      // 187: new net/minecraft/class_2828$class_2829
      // 18a: dup
      // 18b: ldc2_w -92316730272564913
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 194: ldc2_w -98540046989874250
      // 197: lload 2
      // 198: pop2
      // 199: pop2
      // 19a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 19d: ldc2_w -92141280533742958
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 1a6: ldc2_w -92316730272564913
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1af: ldc2_w -98540046989874250
      // 1b2: lload 2
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1b8: ldc2_w -91956048373341955
      // 1bb: lload 2
      // 1bc: pop2
      // 1bd: pop2
      // 1be: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 1c1: ldc2_w 1.0E-9
      // 1c4: dadd
      // 1c5: ldc2_w -92316730272564913
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ce: ldc2_w -98540046989874250
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1d7: ldc2_w -91023643026482297
      // 1da: lload 2
      // 1db: pop2
      // 1dc: pop2
      // 1dd: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 1e0: bipush 5
      // 1e1: bipush 2
      // 1e2: ishr
      // 1e3: dup
      // 1e4: dup
      // 1e5: pop2
      // 1e6: ldc2_w -92316730272564913
      // 1e9: lload 2
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1ef: ldc2_w -98540046989874250
      // 1f2: lload 2
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1f8: ldc2_w -97196691431040987
      // 1fb: lload 2
      // 1fc: pop2
      // 1fd: pop2
      // 1fe: getfield net/minecraft/class_1297.field_5976 Z
      // 201: invokespecial net/minecraft/class_2828$class_2829.<init> (DDDZZ)V
      // 204: astore 5
      // 206: bipush 3
      // 207: bipush 4
      // 208: iand
      // 209: bipush 1
      // 20a: dup
      // 20b: pop2
      // 20c: dup
      // 20d: istore 6
      // 20f: aload 1
      // 210: ldc2_w -98966187183082055
      // 213: lload 2
      // 214: pop2
      // 215: pop2
      // 216: getfield org/rusherhack/client/impl/Module_820DD8.ș Lorg/rusherhack/core/setting/NumberSetting;
      // 219: ldc2_w -98592643879484121
      // 21c: lload 2
      // 21d: pop2
      // 21e: pop2
      // 21f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 222: checkcast java/lang/Integer
      // 225: ldc2_w -98392275270029595
      // 228: lload 2
      // 229: pop2
      // 22a: pop2
      // 22b: invokevirtual java/lang/Integer.intValue ()I
      // 22e: bipush 2
      // 22f: bipush 1
      // 230: dup
      // 231: pop2
      // 232: idiv
      // 233: if_icmpge b4b
      // 236: ldc2_w -92316730272564913
      // 239: lload 2
      // 23a: pop2
      // 23b: pop2
      // 23c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 23f: ldc2_w -98540046989874250
      // 242: lload 2
      // 243: pop2
      // 244: pop2
      // 245: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 248: ldc2_w -90435353364083016
      // 24b: lload 2
      // 24c: pop2
      // 24d: pop2
      // 24e: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 251: aload 0
      // 252: ldc2_w -91127600675926787
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: checkcast net/minecraft/class_2596
      // 25b: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 25e: ldc2_w -92316730272564913
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 267: ldc2_w -98540046989874250
      // 26a: lload 2
      // 26b: pop2
      // 26c: pop2
      // 26d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 270: iinc 6 1
      // 273: ldc2_w -90435353364083016
      // 276: lload 2
      // 277: pop2
      // 278: pop2
      // 279: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 27c: aload 5
      // 27e: ldc2_w -91127600675926787
      // 281: lload 2
      // 282: pop2
      // 283: pop2
      // 284: checkcast net/minecraft/class_2596
      // 287: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 28a: iload 6
      // 28c: goto 20f
      // 28f: ldc2_w -90520671966995749
      // 292: lload 2
      // 293: pop2
      // 294: pop2
      // 295: checkcast net/minecraft/class_151
      // 298: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29b: athrow
      // 29c: bipush 0
      // 29d: bipush 1
      // 29e: dup
      // 29f: pop2
      // 2a0: dup
      // 2a1: istore 0
      // 2a2: aload 1
      // 2a3: ldc2_w -98966187183082055
      // 2a6: lload 2
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: getfield org/rusherhack/client/impl/Module_820DD8.ș Lorg/rusherhack/core/setting/NumberSetting;
      // 2ac: ldc2_w -98592643879484121
      // 2af: lload 2
      // 2b0: pop2
      // 2b1: pop2
      // 2b2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2b5: checkcast java/lang/Integer
      // 2b8: ldc2_w -98392275270029595
      // 2bb: lload 2
      // 2bc: pop2
      // 2bd: pop2
      // 2be: invokevirtual java/lang/Integer.intValue ()I
      // 2c1: if_icmpge b4b
      // 2c4: ldc2_w -92316730272564913
      // 2c7: lload 2
      // 2c8: pop2
      // 2c9: pop2
      // 2ca: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 2cd: ldc2_w -98540046989874250
      // 2d0: lload 2
      // 2d1: pop2
      // 2d2: pop2
      // 2d3: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 2d6: ldc2_w -90435353364083016
      // 2d9: lload 2
      // 2da: pop2
      // 2db: pop2
      // 2dc: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 2df: new net/minecraft/class_2879
      // 2e2: dup
      // 2e3: iinc 0 1
      // 2e6: ldc2_w -91773110312219606
      // 2e9: lload 2
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 2ef: invokespecial net/minecraft/class_2879.<init> (Lnet/minecraft/class_1268;)V
      // 2f2: ldc2_w -91127600675926787
      // 2f5: lload 2
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: checkcast net/minecraft/class_2596
      // 2fb: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 2fe: iload 0
      // 2ff: goto 2a2
      // 302: ldc2_w -90520671966995749
      // 305: lload 2
      // 306: pop2
      // 307: pop2
      // 308: checkcast net/minecraft/class_151
      // 30b: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30e: athrow
      // 30f: bipush 0
      // 310: bipush 1
      // 311: dup
      // 312: pop2
      // 313: dup
      // 314: istore 0
      // 315: aload 1
      // 316: ldc2_w -98966187183082055
      // 319: lload 2
      // 31a: pop2
      // 31b: pop2
      // 31c: getfield org/rusherhack/client/impl/Module_820DD8.ș Lorg/rusherhack/core/setting/NumberSetting;
      // 31f: ldc2_w -98592643879484121
      // 322: lload 2
      // 323: pop2
      // 324: pop2
      // 325: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 328: checkcast java/lang/Integer
      // 32b: ldc2_w -98392275270029595
      // 32e: lload 2
      // 32f: pop2
      // 330: pop2
      // 331: invokevirtual java/lang/Integer.intValue ()I
      // 334: if_icmpge b4b
      // 337: sipush 17027
      // 33a: ldc2_w 5781629511779131439
      // 33d: lload 2
      // 33e: lxor
      // 33f: invokedynamic x (IJ)I bsm=org/rusherhack/client/impl/Module_820DD8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 344: bipush 1
      // 345: dup
      // 346: pop2
      // 347: dup
      // 348: istore 5
      // 34a: sipush 18812
      // 34d: ldc2_w 2529347768110066644
      // 350: lload 2
      // 351: lxor
      // 352: invokedynamic x (IJ)I bsm=org/rusherhack/client/impl/Module_820DD8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 357: bipush 1
      // 358: dup
      // 359: pop2
      // 35a: if_icmpgt 44d
      // 35d: ldc2_w -92316730272564913
      // 360: lload 2
      // 361: pop2
      // 362: pop2
      // 363: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 366: ldc2_w -98540046989874250
      // 369: lload 2
      // 36a: pop2
      // 36b: pop2
      // 36c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 36f: ldc2_w -90168289641321265
      // 372: lload 2
      // 373: pop2
      // 374: pop2
      // 375: getfield net/minecraft/class_1657.field_7498 Lnet/minecraft/class_1723;
      // 378: iload 5
      // 37a: ldc2_w -98210205340337563
      // 37d: lload 2
      // 37e: pop2
      // 37f: pop2
      // 380: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 383: ldc2_w -90821547309920926
      // 386: lload 2
      // 387: pop2
      // 388: pop2
      // 389: invokevirtual net/minecraft/class_1735.method_7677 ()Lnet/minecraft/class_1799;
      // 38c: dup
      // 38d: astore 6
      // 38f: iload 4
      // 391: ifeq 3c7
      // 394: ldc2_w -97290466634358156
      // 397: lload 2
      // 398: pop2
      // 399: pop2
      // 39a: getstatic net/minecraft/class_1799.field_8037 Lnet/minecraft/class_1799;
      // 39d: iload 4
      // 39f: ifeq 4a7
      // 3a2: goto 3b2
      // 3a5: ldc2_w -90520671966995749
      // 3a8: lload 2
      // 3a9: pop2
      // 3aa: pop2
      // 3ab: checkcast net/minecraft/class_151
      // 3ae: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b1: athrow
      // 3b2: if_acmpeq 445
      // 3b5: goto 3c5
      // 3b8: ldc2_w -90520671966995749
      // 3bb: lload 2
      // 3bc: pop2
      // 3bd: pop2
      // 3be: checkcast net/minecraft/class_151
      // 3c1: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c4: athrow
      // 3c5: aload 6
      // 3c7: ldc2_w -97132435345490870
      // 3ca: lload 2
      // 3cb: pop2
      // 3cc: pop2
      // 3cd: checkcast net/minecraft/class_1799
      // 3d0: invokestatic org/rusherhack/client/api/utils/ItemUtils.isArmor (Lnet/minecraft/class_1799;)Z
      // 3d3: iload 4
      // 3d5: ifeq 44a
      // 3d8: ifeq 445
      // 3db: goto 3eb
      // 3de: ldc2_w -90520671966995749
      // 3e1: lload 2
      // 3e2: pop2
      // 3e3: pop2
      // 3e4: checkcast net/minecraft/class_151
      // 3e7: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3ea: athrow
      // 3eb: aload 6
      // 3ed: ldc2_w -90670058748171436
      // 3f0: lload 2
      // 3f1: pop2
      // 3f2: pop2
      // 3f3: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 3f6: iload 4
      // 3f8: ifeq 44a
      // 3fb: goto 40b
      // 3fe: ldc2_w -90520671966995749
      // 401: lload 2
      // 402: pop2
      // 403: pop2
      // 404: checkcast net/minecraft/class_151
      // 407: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 40a: athrow
      // 40b: bipush 3
      // 40c: bipush 1
      // 40d: ishr
      // 40e: dup
      // 40f: dup
      // 410: pop2
      // 411: if_icmpne 445
      // 414: goto 424
      // 417: ldc2_w -90520671966995749
      // 41a: lload 2
      // 41b: pop2
      // 41c: pop2
      // 41d: checkcast net/minecraft/class_151
      // 420: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 423: athrow
      // 424: iload 5
      // 426: bipush 3
      // 427: bipush 5
      // 428: iand
      // 429: dup
      // 42a: dup
      // 42b: pop2
      // 42c: ldc2_w -98248591377702797
      // 42f: lload 2
      // 430: pop2
      // 431: pop2
      // 432: invokestatic org/rusherhack/client/api/utils/InventoryUtils.clickSlot (IZ)V
      // 435: goto 445
      // 438: ldc2_w -90520671966995749
      // 43b: lload 2
      // 43c: pop2
      // 43d: pop2
      // 43e: checkcast net/minecraft/class_151
      // 441: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 444: athrow
      // 445: iinc 5 1
      // 448: iload 5
      // 44a: goto 34a
      // 44d: bipush 5
      // 44e: bipush 1
      // 44f: dup
      // 450: pop2
      // 451: dup
      // 452: istore 5
      // 454: sipush 29131
      // 457: ldc2_w 308786083776926564
      // 45a: lload 2
      // 45b: lxor
      // 45c: invokedynamic x (IJ)I bsm=org/rusherhack/client/impl/Module_820DD8.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: bipush 1
      // 462: dup
      // 463: pop2
      // 464: if_icmpgt 537
      // 467: ldc2_w -92316730272564913
      // 46a: lload 2
      // 46b: pop2
      // 46c: pop2
      // 46d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 470: ldc2_w -98540046989874250
      // 473: lload 2
      // 474: pop2
      // 475: pop2
      // 476: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 479: ldc2_w -90168289641321265
      // 47c: lload 2
      // 47d: pop2
      // 47e: pop2
      // 47f: getfield net/minecraft/class_1657.field_7498 Lnet/minecraft/class_1723;
      // 482: iload 5
      // 484: ldc2_w -98210205340337563
      // 487: lload 2
      // 488: pop2
      // 489: pop2
      // 48a: invokevirtual net/minecraft/class_1703.method_7611 (I)Lnet/minecraft/class_1735;
      // 48d: ldc2_w -90821547309920926
      // 490: lload 2
      // 491: pop2
      // 492: pop2
      // 493: invokevirtual net/minecraft/class_1735.method_7677 ()Lnet/minecraft/class_1799;
      // 496: dup
      // 497: astore 6
      // 499: iload 4
      // 49b: ifeq 4c1
      // 49e: ldc2_w -97290466634358156
      // 4a1: lload 2
      // 4a2: pop2
      // 4a3: pop2
      // 4a4: getstatic net/minecraft/class_1799.field_8037 Lnet/minecraft/class_1799;
      // 4a7: iload 4
      // 4a9: ifeq 3b2
      // 4ac: if_acmpeq 52f
      // 4af: goto 4bf
      // 4b2: ldc2_w -90520671966995749
      // 4b5: lload 2
      // 4b6: pop2
      // 4b7: pop2
      // 4b8: checkcast net/minecraft/class_151
      // 4bb: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4be: athrow
      // 4bf: aload 6
      // 4c1: ldc2_w -97132435345490870
      // 4c4: lload 2
      // 4c5: pop2
      // 4c6: pop2
      // 4c7: checkcast net/minecraft/class_1799
      // 4ca: invokestatic org/rusherhack/client/api/utils/ItemUtils.isArmor (Lnet/minecraft/class_1799;)Z
      // 4cd: iload 4
      // 4cf: ifeq 534
      // 4d2: ifeq 52f
      // 4d5: aload 6
      // 4d7: ldc2_w -90670058748171436
      // 4da: lload 2
      // 4db: pop2
      // 4dc: pop2
      // 4dd: invokevirtual net/minecraft/class_1799.method_7947 ()I
      // 4e0: iload 4
      // 4e2: ifeq 534
      // 4e5: goto 4f5
      // 4e8: ldc2_w -90520671966995749
      // 4eb: lload 2
      // 4ec: pop2
      // 4ed: pop2
      // 4ee: checkcast net/minecraft/class_151
      // 4f1: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4f4: athrow
      // 4f5: bipush 3
      // 4f6: bipush 5
      // 4f7: iand
      // 4f8: dup
      // 4f9: dup
      // 4fa: pop2
      // 4fb: if_icmpne 52f
      // 4fe: goto 50e
      // 501: ldc2_w -90520671966995749
      // 504: lload 2
      // 505: pop2
      // 506: pop2
      // 507: checkcast net/minecraft/class_151
      // 50a: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50d: athrow
      // 50e: iload 5
      // 510: bipush 4
      // 511: bipush 5
      // 512: ixor
      // 513: dup
      // 514: dup
      // 515: pop2
      // 516: ldc2_w -98248591377702797
      // 519: lload 2
      // 51a: pop2
      // 51b: pop2
      // 51c: invokestatic org/rusherhack/client/api/utils/InventoryUtils.clickSlot (IZ)V
      // 51f: goto 52f
      // 522: ldc2_w -90520671966995749
      // 525: lload 2
      // 526: pop2
      // 527: pop2
      // 528: checkcast net/minecraft/class_151
      // 52b: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52e: athrow
      // 52f: iinc 5 1
      // 532: iload 5
      // 534: goto 454
      // 537: iinc 0 1
      // 53a: iload 0
      // 53b: goto 315
      // 53e: sipush 29875
      // 541: ldc2_w 4840779769382778463
      // 544: lload 2
      // 545: lxor
      // 546: pop2
      // 547: pop
      // 548: ldc_w "<enc:76d404ab>"
      // 54b: ldc2_w -92199070325728316
      // 54e: lload 2
      // 54f: pop2
      // 550: pop2
      // 551: checkcast java/lang/String
      // 554: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 557: astore 0
      // 558: bipush 3
      // 559: bipush 2
      // 55a: ishr
      // 55b: bipush 1
      // 55c: dup
      // 55d: pop2
      // 55e: dup
      // 55f: istore 5
      // 561: aload 1
      // 562: ldc2_w -98966187183082055
      // 565: lload 2
      // 566: pop2
      // 567: pop2
      // 568: getfield org/rusherhack/client/impl/Module_820DD8.ș Lorg/rusherhack/core/setting/NumberSetting;
      // 56b: ldc2_w -98592643879484121
      // 56e: lload 2
      // 56f: pop2
      // 570: pop2
      // 571: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 574: checkcast java/lang/Integer
      // 577: ldc2_w -98392275270029595
      // 57a: lload 2
      // 57b: pop2
      // 57c: pop2
      // 57d: invokevirtual java/lang/Integer.intValue ()I
      // 580: if_icmpge b4b
      // 583: bipush 3
      // 584: bipush 4
      // 585: iand
      // 586: bipush 1
      // 587: dup
      // 588: pop2
      // 589: ldc2_w -98118701472086914
      // 58c: lload 2
      // 58d: pop2
      // 58e: pop2
      // 58f: invokestatic org/rusherhack/client/api/utils/WorldUtils.getBlockEntities (Z)Ljava/util/List;
      // 592: ldc2_w -98460455398643776
      // 595: lload 2
      // 596: pop2
      // 597: pop2
      // 598: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 59d: astore 6
      // 59f: aload 6
      // 5a1: ldc2_w -90860829712185411
      // 5a4: lload 2
      // 5a5: pop2
      // 5a6: pop2
      // 5a7: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 5ac: ifeq 6a3
      // 5af: aload 6
      // 5b1: ldc2_w -98054920852031366
      // 5b4: lload 2
      // 5b5: pop2
      // 5b6: pop2
      // 5b7: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 5bc: checkcast net/minecraft/class_2586
      // 5bf: dup
      // 5c0: astore 7
      // 5c2: iload 4
      // 5c4: ifeq 5f4
      // 5c7: instanceof net/minecraft/class_2625
      // 5ca: iload 4
      // 5cc: ifeq 6a8
      // 5cf: goto 5df
      // 5d2: ldc2_w -90520671966995749
      // 5d5: lload 2
      // 5d6: pop2
      // 5d7: pop2
      // 5d8: checkcast net/minecraft/class_151
      // 5db: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5de: athrow
      // 5df: ifeq 59f
      // 5e2: goto 5f2
      // 5e5: ldc2_w -90520671966995749
      // 5e8: lload 2
      // 5e9: pop2
      // 5ea: pop2
      // 5eb: checkcast net/minecraft/class_151
      // 5ee: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5f1: athrow
      // 5f2: aload 7
      // 5f4: checkcast net/minecraft/class_2625
      // 5f7: astore 7
      // 5f9: ldc2_w -92316730272564913
      // 5fc: lload 2
      // 5fd: pop2
      // 5fe: pop2
      // 5ff: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 602: ldc2_w -98540046989874250
      // 605: lload 2
      // 606: pop2
      // 607: pop2
      // 608: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 60b: ldc2_w -90435353364083016
      // 60e: lload 2
      // 60f: pop2
      // 610: pop2
      // 611: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 614: new net/minecraft/class_2877
      // 617: dup
      // 618: aload 7
      // 61a: ldc2_w -98671499080784772
      // 61d: lload 2
      // 61e: pop2
      // 61f: pop2
      // 620: invokevirtual net/minecraft/class_2586.method_11016 ()Lnet/minecraft/class_2338;
      // 623: bipush 2
      // 624: bipush 3
      // 625: ixor
      // 626: dup
      // 627: dup
      // 628: pop2
      // 629: sipush 26096
      // 62c: ldc2_w 9031235632659080984
      // 62f: lload 2
      // 630: lxor
      // 631: pop2
      // 632: pop
      // 633: ldc_w "RUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACK"
      // 636: ldc2_w -97968761933341369
      // 639: lload 2
      // 63a: pop2
      // 63b: pop2
      // 63c: checkcast java/lang/String
      // 63f: pop
      // 640: ldc_w "RUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACK"
      // 643: sipush 20759
      // 646: ldc2_w 3416000313341416446
      // 649: lload 2
      // 64a: lxor
      // 64b: pop2
      // 64c: pop
      // 64d: ldc_w "<enc:2236756e>"
      // 650: ldc2_w -92199070325728316
      // 653: lload 2
      // 654: pop2
      // 655: pop2
      // 656: checkcast java/lang/String
      // 659: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 65c: sipush 9546
      // 65f: ldc2_w 3777344756472670116
      // 662: lload 2
      // 663: lxor
      // 664: pop2
      // 665: pop
      // 666: ldc_w "RUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACK"
      // 669: ldc2_w -97968761933341369
      // 66c: lload 2
      // 66d: pop2
      // 66e: pop2
      // 66f: checkcast java/lang/String
      // 672: pop
      // 673: ldc_w "RUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACKRUSHERHACK"
      // 676: sipush 20759
      // 679: ldc2_w 3416000313341416446
      // 67c: lload 2
      // 67d: lxor
      // 67e: pop2
      // 67f: pop
      // 680: ldc_w "<enc:5839306e>"
      // 683: ldc2_w -92199070325728316
      // 686: lload 2
      // 687: pop2
      // 688: pop2
      // 689: checkcast java/lang/String
      // 68c: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 68f: invokespecial net/minecraft/class_2877.<init> (Lnet/minecraft/class_2338;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 692: ldc2_w -91127600675926787
      // 695: lload 2
      // 696: pop2
      // 697: pop2
      // 698: checkcast net/minecraft/class_2596
      // 69b: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 69e: iload 4
      // 6a0: ifne 59f
      // 6a3: iinc 5 1
      // 6a6: iload 5
      // 6a8: goto 561
      // 6ab: bipush 0
      // 6ac: bipush 1
      // 6ad: dup
      // 6ae: pop2
      // 6af: dup
      // 6b0: istore 0
      // 6b1: aload 1
      // 6b2: ldc2_w -98966187183082055
      // 6b5: lload 2
      // 6b6: pop2
      // 6b7: pop2
      // 6b8: getfield org/rusherhack/client/impl/Module_820DD8.ș Lorg/rusherhack/core/setting/NumberSetting;
      // 6bb: ldc2_w -98592643879484121
      // 6be: lload 2
      // 6bf: pop2
      // 6c0: pop2
      // 6c1: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6c4: checkcast java/lang/Integer
      // 6c7: ldc2_w -98392275270029595
      // 6ca: lload 2
      // 6cb: pop2
      // 6cc: pop2
      // 6cd: invokevirtual java/lang/Integer.intValue ()I
      // 6d0: bipush 4
      // 6d1: bipush 1
      // 6d2: dup
      // 6d3: pop2
      // 6d4: idiv
      // 6d5: if_icmpge b4b
      // 6d8: ldc2_w -92316730272564913
      // 6db: lload 2
      // 6dc: pop2
      // 6dd: pop2
      // 6de: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 6e1: ldc2_w -98540046989874250
      // 6e4: lload 2
      // 6e5: pop2
      // 6e6: pop2
      // 6e7: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 6ea: ldc2_w -90435353364083016
      // 6ed: lload 2
      // 6ee: pop2
      // 6ef: pop2
      // 6f0: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 6f3: new net/minecraft/class_2868
      // 6f6: dup
      // 6f7: bipush 2
      // 6f8: bipush 1
      // 6f9: dup
      // 6fa: pop2
      // 6fb: invokespecial net/minecraft/class_2868.<init> (I)V
      // 6fe: ldc2_w -91127600675926787
      // 701: lload 2
      // 702: pop2
      // 703: pop2
      // 704: checkcast net/minecraft/class_2596
      // 707: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 70a: ldc2_w -92316730272564913
      // 70d: lload 2
      // 70e: pop2
      // 70f: pop2
      // 710: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 713: ldc2_w -98540046989874250
      // 716: lload 2
      // 717: pop2
      // 718: pop2
      // 719: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 71c: ldc2_w -90435353364083016
      // 71f: lload 2
      // 720: pop2
      // 721: pop2
      // 722: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 725: new net/minecraft/class_2828$class_5911
      // 728: dup
      // 729: bipush 4
      // 72a: bipush 5
      // 72b: ixor
      // 72c: dup
      // 72d: dup
      // 72e: pop2
      // 72f: ldc2_w -92316730272564913
      // 732: lload 2
      // 733: pop2
      // 734: pop2
      // 735: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 738: ldc2_w -98540046989874250
      // 73b: lload 2
      // 73c: pop2
      // 73d: pop2
      // 73e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 741: ldc2_w -97196691431040987
      // 744: lload 2
      // 745: pop2
      // 746: pop2
      // 747: getfield net/minecraft/class_1297.field_5976 Z
      // 74a: invokespecial net/minecraft/class_2828$class_5911.<init> (ZZ)V
      // 74d: ldc2_w -91127600675926787
      // 750: lload 2
      // 751: pop2
      // 752: pop2
      // 753: checkcast net/minecraft/class_2596
      // 756: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 759: ldc2_w -92316730272564913
      // 75c: lload 2
      // 75d: pop2
      // 75e: pop2
      // 75f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 762: ldc2_w -98540046989874250
      // 765: lload 2
      // 766: pop2
      // 767: pop2
      // 768: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 76b: ldc2_w -90435353364083016
      // 76e: lload 2
      // 76f: pop2
      // 770: pop2
      // 771: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 774: new net/minecraft/class_2868
      // 777: dup
      // 778: bipush 2
      // 779: bipush 1
      // 77a: dup
      // 77b: pop2
      // 77c: invokespecial net/minecraft/class_2868.<init> (I)V
      // 77f: ldc2_w -91127600675926787
      // 782: lload 2
      // 783: pop2
      // 784: pop2
      // 785: checkcast net/minecraft/class_2596
      // 788: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 78b: ldc2_w -92316730272564913
      // 78e: lload 2
      // 78f: pop2
      // 790: pop2
      // 791: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 794: ldc2_w -98540046989874250
      // 797: lload 2
      // 798: pop2
      // 799: pop2
      // 79a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 79d: ldc2_w -90435353364083016
      // 7a0: lload 2
      // 7a1: pop2
      // 7a2: pop2
      // 7a3: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 7a6: new net/minecraft/class_2828$class_5911
      // 7a9: dup
      // 7aa: bipush 3
      // 7ab: bipush 1
      // 7ac: ishr
      // 7ad: dup
      // 7ae: dup
      // 7af: pop2
      // 7b0: ldc2_w -92316730272564913
      // 7b3: lload 2
      // 7b4: pop2
      // 7b5: pop2
      // 7b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 7b9: ldc2_w -98540046989874250
      // 7bc: lload 2
      // 7bd: pop2
      // 7be: pop2
      // 7bf: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 7c2: iinc 0 1
      // 7c5: ldc2_w -97196691431040987
      // 7c8: lload 2
      // 7c9: pop2
      // 7ca: pop2
      // 7cb: getfield net/minecraft/class_1297.field_5976 Z
      // 7ce: invokespecial net/minecraft/class_2828$class_5911.<init> (ZZ)V
      // 7d1: ldc2_w -91127600675926787
      // 7d4: lload 2
      // 7d5: pop2
      // 7d6: pop2
      // 7d7: checkcast net/minecraft/class_2596
      // 7da: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 7dd: iload 0
      // 7de: goto 6b1
      // 7e1: ldc2_w -90520671966995749
      // 7e4: lload 2
      // 7e5: pop2
      // 7e6: pop2
      // 7e7: checkcast net/minecraft/class_151
      // 7ea: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7ed: athrow
      // 7ee: bipush 0
      // 7ef: bipush 1
      // 7f0: dup
      // 7f1: pop2
      // 7f2: dup
      // 7f3: istore 0
      // 7f4: aload 1
      // 7f5: ldc2_w -98966187183082055
      // 7f8: lload 2
      // 7f9: pop2
      // 7fa: pop2
      // 7fb: getfield org/rusherhack/client/impl/Module_820DD8.ș Lorg/rusherhack/core/setting/NumberSetting;
      // 7fe: ldc2_w -98592643879484121
      // 801: lload 2
      // 802: pop2
      // 803: pop2
      // 804: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 807: checkcast java/lang/Integer
      // 80a: ldc2_w -98392275270029595
      // 80d: lload 2
      // 80e: pop2
      // 80f: pop2
      // 810: invokevirtual java/lang/Integer.intValue ()I
      // 813: if_icmpge b4b
      // 816: ldc2_w -92316730272564913
      // 819: lload 2
      // 81a: pop2
      // 81b: pop2
      // 81c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 81f: ldc2_w -98540046989874250
      // 822: lload 2
      // 823: pop2
      // 824: pop2
      // 825: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 828: ldc2_w -90435353364083016
      // 82b: lload 2
      // 82c: pop2
      // 82d: pop2
      // 82e: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 831: new net/minecraft/class_2886
      // 834: dup
      // 835: ldc2_w -91773110312219606
      // 838: lload 2
      // 839: pop2
      // 83a: pop2
      // 83b: getstatic net/minecraft/class_1268.field_5808 Lnet/minecraft/class_1268;
      // 83e: bipush 5
      // 83f: bipush 3
      // 840: ishr
      // 841: bipush 1
      // 842: dup
      // 843: pop2
      // 844: ldc2_w -91386559466572450
      // 847: lload 2
      // 848: pop2
      // 849: pop2
      // 84a: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 84d: ldc2_w -90946022030956476
      // 850: lload 2
      // 851: pop2
      // 852: pop2
      // 853: invokeinterface org/rusherhack/client/api/system/IServerState.getPlayerYaw ()F 1
      // 858: ldc2_w -91386559466572450
      // 85b: lload 2
      // 85c: pop2
      // 85d: pop2
      // 85e: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 861: iinc 0 1
      // 864: ldc2_w -90715424481655531
      // 867: lload 2
      // 868: pop2
      // 869: pop2
      // 86a: invokeinterface org/rusherhack/client/api/system/IServerState.getPlayerPitch ()F 1
      // 86f: invokespecial net/minecraft/class_2886.<init> (Lnet/minecraft/class_1268;IFF)V
      // 872: ldc2_w -91127600675926787
      // 875: lload 2
      // 876: pop2
      // 877: pop2
      // 878: checkcast net/minecraft/class_2596
      // 87b: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 87e: iload 0
      // 87f: goto 7f4
      // 882: ldc2_w -90520671966995749
      // 885: lload 2
      // 886: pop2
      // 887: pop2
      // 888: checkcast net/minecraft/class_151
      // 88b: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 88e: athrow
      // 88f: bipush 0
      // 890: bipush 1
      // 891: dup
      // 892: pop2
      // 893: dup
      // 894: istore 0
      // 895: aload 1
      // 896: ldc2_w -98966187183082055
      // 899: lload 2
      // 89a: pop2
      // 89b: pop2
      // 89c: getfield org/rusherhack/client/impl/Module_820DD8.ș Lorg/rusherhack/core/setting/NumberSetting;
      // 89f: ldc2_w -98592643879484121
      // 8a2: lload 2
      // 8a3: pop2
      // 8a4: pop2
      // 8a5: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 8a8: checkcast java/lang/Integer
      // 8ab: ldc2_w -98392275270029595
      // 8ae: lload 2
      // 8af: pop2
      // 8b0: pop2
      // 8b1: invokevirtual java/lang/Integer.intValue ()I
      // 8b4: if_icmpge b4b
      // 8b7: ldc2_w -92316730272564913
      // 8ba: lload 2
      // 8bb: pop2
      // 8bc: pop2
      // 8bd: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8c0: ldc2_w -98540046989874250
      // 8c3: lload 2
      // 8c4: pop2
      // 8c5: pop2
      // 8c6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 8c9: ldc2_w -90435353364083016
      // 8cc: lload 2
      // 8cd: pop2
      // 8ce: pop2
      // 8cf: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 8d2: new net/minecraft/class_2848
      // 8d5: dup
      // 8d6: ldc2_w -92316730272564913
      // 8d9: lload 2
      // 8da: pop2
      // 8db: pop2
      // 8dc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 8df: ldc2_w -98540046989874250
      // 8e2: lload 2
      // 8e3: pop2
      // 8e4: pop2
      // 8e5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 8e8: ldc2_w -92069978043394681
      // 8eb: lload 2
      // 8ec: pop2
      // 8ed: pop2
      // 8ee: getstatic net/minecraft/class_2848$class_2849.field_12981 Lnet/minecraft/class_2848$class_2849;
      // 8f1: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 8f4: ldc2_w -91127600675926787
      // 8f7: lload 2
      // 8f8: pop2
      // 8f9: pop2
      // 8fa: checkcast net/minecraft/class_2596
      // 8fd: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 900: ldc2_w -92316730272564913
      // 903: lload 2
      // 904: pop2
      // 905: pop2
      // 906: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 909: ldc2_w -98540046989874250
      // 90c: lload 2
      // 90d: pop2
      // 90e: pop2
      // 90f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 912: ldc2_w -90435353364083016
      // 915: lload 2
      // 916: pop2
      // 917: pop2
      // 918: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 91b: new net/minecraft/class_2848
      // 91e: dup
      // 91f: ldc2_w -92316730272564913
      // 922: lload 2
      // 923: pop2
      // 924: pop2
      // 925: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 928: ldc2_w -98540046989874250
      // 92b: lload 2
      // 92c: pop2
      // 92d: pop2
      // 92e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 931: iinc 0 1
      // 934: ldc2_w -99034096491847979
      // 937: lload 2
      // 938: pop2
      // 939: pop2
      // 93a: getstatic net/minecraft/class_2848$class_2849.field_12985 Lnet/minecraft/class_2848$class_2849;
      // 93d: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // 940: ldc2_w -91127600675926787
      // 943: lload 2
      // 944: pop2
      // 945: pop2
      // 946: checkcast net/minecraft/class_2596
      // 949: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 94c: iload 0
      // 94d: goto 895
      // 950: ldc2_w -90520671966995749
      // 953: lload 2
      // 954: pop2
      // 955: pop2
      // 956: checkcast net/minecraft/class_151
      // 959: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 95c: athrow
      // 95d: bipush 0
      // 95e: bipush 1
      // 95f: dup
      // 960: pop2
      // 961: dup
      // 962: istore 0
      // 963: aload 1
      // 964: ldc2_w -98966187183082055
      // 967: lload 2
      // 968: pop2
      // 969: pop2
      // 96a: getfield org/rusherhack/client/impl/Module_820DD8.ș Lorg/rusherhack/core/setting/NumberSetting;
      // 96d: ldc2_w -98592643879484121
      // 970: lload 2
      // 971: pop2
      // 972: pop2
      // 973: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 976: checkcast java/lang/Integer
      // 979: ldc2_w -98392275270029595
      // 97c: lload 2
      // 97d: pop2
      // 97e: pop2
      // 97f: invokevirtual java/lang/Integer.intValue ()I
      // 982: if_icmpge b4b
      // 985: ldc2_w -92316730272564913
      // 988: lload 2
      // 989: pop2
      // 98a: pop2
      // 98b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 98e: ldc2_w -98540046989874250
      // 991: lload 2
      // 992: pop2
      // 993: pop2
      // 994: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 997: ldc2_w -90435353364083016
      // 99a: lload 2
      // 99b: pop2
      // 99c: pop2
      // 99d: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 9a0: new net/minecraft/class_2846
      // 9a3: dup
      // 9a4: ldc2_w -96909773621735421
      // 9a7: lload 2
      // 9a8: pop2
      // 9a9: pop2
      // 9aa: getstatic net/minecraft/class_2846$class_2847.field_12968 Lnet/minecraft/class_2846$class_2847;
      // 9ad: ldc2_w -92316730272564913
      // 9b0: lload 2
      // 9b1: pop2
      // 9b2: pop2
      // 9b3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 9b6: ldc2_w -98540046989874250
      // 9b9: lload 2
      // 9ba: pop2
      // 9bb: pop2
      // 9bc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 9bf: ldc2_w -96883026574982337
      // 9c2: lload 2
      // 9c3: pop2
      // 9c4: pop2
      // 9c5: invokevirtual net/minecraft/class_1297.method_24515 ()Lnet/minecraft/class_2338;
      // 9c8: ldc2_w -90285760095153269
      // 9cb: lload 2
      // 9cc: pop2
      // 9cd: pop2
      // 9ce: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 9d1: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // 9d4: ldc2_w -91127600675926787
      // 9d7: lload 2
      // 9d8: pop2
      // 9d9: pop2
      // 9da: checkcast net/minecraft/class_2596
      // 9dd: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // 9e0: ldc2_w -92316730272564913
      // 9e3: lload 2
      // 9e4: pop2
      // 9e5: pop2
      // 9e6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 9e9: ldc2_w -98540046989874250
      // 9ec: lload 2
      // 9ed: pop2
      // 9ee: pop2
      // 9ef: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 9f2: ldc2_w -90435353364083016
      // 9f5: lload 2
      // 9f6: pop2
      // 9f7: pop2
      // 9f8: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 9fb: new net/minecraft/class_2846
      // 9fe: dup
      // 9ff: ldc2_w -90358530062911718
      // a02: lload 2
      // a03: pop2
      // a04: pop2
      // a05: getstatic net/minecraft/class_2846$class_2847.field_12973 Lnet/minecraft/class_2846$class_2847;
      // a08: ldc2_w -92316730272564913
      // a0b: lload 2
      // a0c: pop2
      // a0d: pop2
      // a0e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a11: ldc2_w -98540046989874250
      // a14: lload 2
      // a15: pop2
      // a16: pop2
      // a17: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // a1a: ldc2_w -96883026574982337
      // a1d: lload 2
      // a1e: pop2
      // a1f: pop2
      // a20: invokevirtual net/minecraft/class_1297.method_24515 ()Lnet/minecraft/class_2338;
      // a23: iinc 0 1
      // a26: ldc2_w -90285760095153269
      // a29: lload 2
      // a2a: pop2
      // a2b: pop2
      // a2c: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // a2f: invokespecial net/minecraft/class_2846.<init> (Lnet/minecraft/class_2846$class_2847;Lnet/minecraft/class_2338;Lnet/minecraft/class_2350;)V
      // a32: ldc2_w -91127600675926787
      // a35: lload 2
      // a36: pop2
      // a37: pop2
      // a38: checkcast net/minecraft/class_2596
      // a3b: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // a3e: iload 0
      // a3f: goto 963
      // a42: ldc2_w -90520671966995749
      // a45: lload 2
      // a46: pop2
      // a47: pop2
      // a48: checkcast net/minecraft/class_151
      // a4b: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a4e: athrow
      // a4f: bipush 0
      // a50: bipush 1
      // a51: dup
      // a52: pop2
      // a53: dup
      // a54: istore 0
      // a55: aload 1
      // a56: ldc2_w -98966187183082055
      // a59: lload 2
      // a5a: pop2
      // a5b: pop2
      // a5c: getfield org/rusherhack/client/impl/Module_820DD8.ș Lorg/rusherhack/core/setting/NumberSetting;
      // a5f: ldc2_w -98592643879484121
      // a62: lload 2
      // a63: pop2
      // a64: pop2
      // a65: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a68: checkcast java/lang/Integer
      // a6b: ldc2_w -98392275270029595
      // a6e: lload 2
      // a6f: pop2
      // a70: pop2
      // a71: invokevirtual java/lang/Integer.intValue ()I
      // a74: if_icmpge b4b
      // a77: ldc2_w -92316730272564913
      // a7a: lload 2
      // a7b: pop2
      // a7c: pop2
      // a7d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a80: ldc2_w -98540046989874250
      // a83: lload 2
      // a84: pop2
      // a85: pop2
      // a86: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // a89: ldc2_w -90435353364083016
      // a8c: lload 2
      // a8d: pop2
      // a8e: pop2
      // a8f: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // a92: new net/minecraft/class_2848
      // a95: dup
      // a96: ldc2_w -92316730272564913
      // a99: lload 2
      // a9a: pop2
      // a9b: pop2
      // a9c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a9f: ldc2_w -98540046989874250
      // aa2: lload 2
      // aa3: pop2
      // aa4: pop2
      // aa5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // aa8: iinc 0 1
      // aab: ldc2_w -90075049827611125
      // aae: lload 2
      // aaf: pop2
      // ab0: pop2
      // ab1: getstatic net/minecraft/class_2848$class_2849.field_12982 Lnet/minecraft/class_2848$class_2849;
      // ab4: invokespecial net/minecraft/class_2848.<init> (Lnet/minecraft/class_1297;Lnet/minecraft/class_2848$class_2849;)V
      // ab7: ldc2_w -91127600675926787
      // aba: lload 2
      // abb: pop2
      // abc: pop2
      // abd: checkcast net/minecraft/class_2596
      // ac0: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // ac3: iload 0
      // ac4: goto a55
      // ac7: ldc2_w -90520671966995749
      // aca: lload 2
      // acb: pop2
      // acc: pop2
      // acd: checkcast net/minecraft/class_151
      // ad0: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ad3: athrow
      // ad4: goto 085
      // ad7: bipush 0
      // ad8: bipush 1
      // ad9: dup
      // ada: pop2
      // adb: dup
      // adc: istore 0
      // add: aload 1
      // ade: ldc2_w -98966187183082055
      // ae1: lload 2
      // ae2: pop2
      // ae3: pop2
      // ae4: getfield org/rusherhack/client/impl/Module_820DD8.ș Lorg/rusherhack/core/setting/NumberSetting;
      // ae7: ldc2_w -98592643879484121
      // aea: lload 2
      // aeb: pop2
      // aec: pop2
      // aed: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // af0: checkcast java/lang/Integer
      // af3: ldc2_w -98392275270029595
      // af6: lload 2
      // af7: pop2
      // af8: pop2
      // af9: invokevirtual java/lang/Integer.intValue ()I
      // afc: if_icmpge b4b
      // aff: ldc2_w -92316730272564913
      // b02: lload 2
      // b03: pop2
      // b04: pop2
      // b05: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // b08: ldc2_w -98540046989874250
      // b0b: lload 2
      // b0c: pop2
      // b0d: pop2
      // b0e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // b11: ldc2_w -90435353364083016
      // b14: lload 2
      // b15: pop2
      // b16: pop2
      // b17: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // b1a: new net/minecraft/class_2836
      // b1d: dup
      // b1e: bipush 1
      // b1f: dup
      // b20: pop2
      // b21: bipush 3
      // b22: bipush 5
      // b23: iand
      // b24: dup
      // b25: dup_x1
      // b26: dup
      // b27: iinc 0 1
      // b2a: pop2
      // b2b: invokespecial net/minecraft/class_2836.<init> (ZZ)V
      // b2e: ldc2_w -91127600675926787
      // b31: lload 2
      // b32: pop2
      // b33: pop2
      // b34: checkcast net/minecraft/class_2596
      // b37: invokevirtual net/minecraft/class_8673.method_52787 (Lnet/minecraft/class_2596;)V
      // b3a: iload 0
      // b3b: goto add
      // b3e: ldc2_w -90520671966995749
      // b41: lload 2
      // b42: pop2
      // b43: pop2
      // b44: checkcast net/minecraft/class_151
      // b47: invokestatic org/rusherhack/client/impl/Module_820DD8.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b4a: athrow
      // b4b: return
   }

   static {
      b();
      long var11 = a ^ 132575309667432L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[8];
      int var18 = 0;
      String var17 = "`¤\u0092BÑy7\u0010\u008e\u0014¤&ó\\\u008a\n\u0010\u008bXDC\u001c\rÞp\fi\u008fp\\ò¹·ÀañvÀf\u0093¤mG\u0019\u001e\u008c\u0082\u008fÐaÛ\u007f\u0013\b!`ÛM\u000fÒªÜX¢Ö\u009dÙ.ÊÃ\u0081tx1.\u008fÜÚcómÛ\u0014\u001c\u0097=\u008bÔÿ\u0094§®ø<\u0006ÙP#Ó:¼\\?-îVoSÁÒÁ8ò\u008a\tíâ¬\u008f%Æ\u001bÓY¶ç\u00adÈÁ¶ú±\u008dï\u0002z\u0081ØÊ}\u0084ûB\b¶Ë\u0096Z\u008b>ù¢\u0014-\u0001½N\u0085Ãÿ\u0093ÃÈËò\u001dÿÈGçHø_'ü\u009c< \u0000e\u0085ñf\u001eX\u008b\"F<òz;å\u0095Ô\u001aÆ\n\bE\u008b½\u0096¤\u0093Ðòè\f\u0013\u0006\u009d ¡¡IÆ°úQ\u0082¶ª\u0087·®Ø8þ\u0005ÒÄ¶°TYSÂ\u0084ÓÍU:Tª'~¨«\u0019àH&\u0017G&Ç¡'HyÛÏ®ûá²¤4\u0092«e\u0095ÛÃ\u001dRþª4U)¼xR=ÀÀ-E\u008b<©\u001fÞ©\u0093\f\u009d?\u0014º\u001bÀ\u0092\u0095n\u001aø\u008bóf\u008e_V\u008eÈ¾dNÀ\u0083\u008f3Ñã\u0011ÖXMn\u0099n\u0096)âð¾A©2'²\u0013Sýú\u001555,<ç®©ô]SÕ±Í\u0081ù÷£Ï\u0006ý|PÞI©f\u0084o\r,tæ9\u0081OV¿g,&¶åø\u008c=é'&ãÿQ\u001b\u0096\u008cj\u001e\u009aû\u008ax\u0081Ëå\u0004\u0081Ø;qÐðY\nã\u0085]í\u0004\u009aWszäÿ¶\u008aÊV\u0010\u009dxâ$Ã\u0082\u000b\u00109\u0017N\u0092\u00ad\u0092\u001d\u0080v¹ôÐ\b?ùtÐ\u0085N<\u0019j[6\u0087J·8MG¹Ý\u0003\bû9ë\u00ad~R¯x\u00908\u000fr\u0091?\fÂ\u0006CfÂ\u0096¶`ï¾ýz\u0010\u001aAm\u00006Ú Yõ¦NZ{n\u001d+ì\u009e3\u009dØ-;µ\u0091Vó³Û:Nc,Ä\u0019ÔPQ\u000f«kGÇ\u009e\u0096¿\u001co;9Û¼Á\u0081½nE\u001aT²\u001eu\u0098õ©ÓOÍ\u0004¦\u0001>%À\u0095Â.'\b\u0015q\u0094\u001f\u0010?²èA5Õ\\¯\u009ecïbe\u0091³]LÀ%\u0080K¤\u000f¯M^üSKìÒ|ìË\u0016½××.»yeú\u001d\u0087R\r\u007f¢ãaîèNK\u008c'î!c\u00897\n\u0001;Þè\u008e/û<Dd·ê&\u0006\bN";
      int var19 = "`¤\u0092BÑy7\u0010\u008e\u0014¤&ó\\\u008a\n\u0010\u008bXDC\u001c\rÞp\fi\u008fp\\ò¹·ÀañvÀf\u0093¤mG\u0019\u001e\u008c\u0082\u008fÐaÛ\u007f\u0013\b!`ÛM\u000fÒªÜX¢Ö\u009dÙ.ÊÃ\u0081tx1.\u008fÜÚcómÛ\u0014\u001c\u0097=\u008bÔÿ\u0094§®ø<\u0006ÙP#Ó:¼\\?-îVoSÁÒÁ8ò\u008a\tíâ¬\u008f%Æ\u001bÓY¶ç\u00adÈÁ¶ú±\u008dï\u0002z\u0081ØÊ}\u0084ûB\b¶Ë\u0096Z\u008b>ù¢\u0014-\u0001½N\u0085Ãÿ\u0093ÃÈËò\u001dÿÈGçHø_'ü\u009c< \u0000e\u0085ñf\u001eX\u008b\"F<òz;å\u0095Ô\u001aÆ\n\bE\u008b½\u0096¤\u0093Ðòè\f\u0013\u0006\u009d ¡¡IÆ°úQ\u0082¶ª\u0087·®Ø8þ\u0005ÒÄ¶°TYSÂ\u0084ÓÍU:Tª'~¨«\u0019àH&\u0017G&Ç¡'HyÛÏ®ûá²¤4\u0092«e\u0095ÛÃ\u001dRþª4U)¼xR=ÀÀ-E\u008b<©\u001fÞ©\u0093\f\u009d?\u0014º\u001bÀ\u0092\u0095n\u001aø\u008bóf\u008e_V\u008eÈ¾dNÀ\u0083\u008f3Ñã\u0011ÖXMn\u0099n\u0096)âð¾A©2'²\u0013Sýú\u001555,<ç®©ô]SÕ±Í\u0081ù÷£Ï\u0006ý|PÞI©f\u0084o\r,tæ9\u0081OV¿g,&¶åø\u008c=é'&ãÿQ\u001b\u0096\u008cj\u001e\u009aû\u008ax\u0081Ëå\u0004\u0081Ø;qÐðY\nã\u0085]í\u0004\u009aWszäÿ¶\u008aÊV\u0010\u009dxâ$Ã\u0082\u000b\u00109\u0017N\u0092\u00ad\u0092\u001d\u0080v¹ôÐ\b?ùtÐ\u0085N<\u0019j[6\u0087J·8MG¹Ý\u0003\bû9ë\u00ad~R¯x\u00908\u000fr\u0091?\fÂ\u0006CfÂ\u0096¶`ï¾ýz\u0010\u001aAm\u00006Ú Yõ¦NZ{n\u001d+ì\u009e3\u009dØ-;µ\u0091Vó³Û:Nc,Ä\u0019ÔPQ\u000f«kGÇ\u009e\u0096¿\u001co;9Û¼Á\u0081½nE\u001aT²\u001eu\u0098õ©ÓOÍ\u0004¦\u0001>%À\u0095Â.'\b\u0015q\u0094\u001f\u0010?²èA5Õ\\¯\u009ecïbe\u0091³]LÀ%\u0080K¤\u000f¯M^üSKìÒ|ìË\u0016½××.»yeú\u001d\u0087R\r\u007f¢ãaîèNK\u008c'î!c\u00897\n\u0001;Þè\u008e/û<Dd·ê&\u0006\bN"
         .length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[8];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "f§/åØØ¿w\u0093\"UD6\\ºPï¦H|Þ\u0000~W";
                     int var5 = "f§/åØØ¿w\u0093\"UD6\\ºPï¦H|Þ\u0000~W".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ð\u000búÞ\u0004Ò³\u0092>\u0015\u001e[\u0094³ò\u0005";
                                 var5 = "ð\u000búÞ\u0004Ò³\u0092>\u0015\u001e[\u0094³ò\u0005".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\u0087-Cy{\b\u009d¼«\n¹\u0099ÂÁ\u00934\u0084ëâ; \u0003³\\\f¾\u0085ÝcçS\u009eýï\u0082e\u000fA\u001b{E\u0098ýÉ\u0091\u0086\u009f¬í÷pu\b\u0084û\u001e¸jpÊ¬\"\u001a> ô\u001d)@\u008dsPE\u0093Ë¿=N\nq\u0010\u008eÄa\u009f\u0091#\u009a?\u0090\u0086)ÔÉ·_Ù\u0010°GÑqÜo¶è^¢=\f\u0088\u0010\u00ad\u000fG\\Þ±\u0017Æn\n\u0004ïÇV\u0013%/·Ø\u001cáOm¿*ìÔÏ\u000b\u0005\u00ad\u0089/ÞÝ\u0011\u0004n~\u0080\u009c\u0017T\u0091Îic)ó%¬\u007f\u0097\u0013ü\f\u0007$Å\u001f\u0095Ëø\u001d\u0084\u0091s£SÿÃhà\u009f.¡<Üi¤Õ\t¼\u001a\u0092#\u000bäÖå\u0001üÁÞ§\u009f\u0088)gê\\þHhN£¼\u0092Qc\u009f~\f\u0082l§\u00063¯8·Ö.\"LUU@Z";
                  var19 = "\u0087-Cy{\b\u009d¼«\n¹\u0099ÂÁ\u00934\u0084ëâ; \u0003³\\\f¾\u0085ÝcçS\u009eýï\u0082e\u000fA\u001b{E\u0098ýÉ\u0091\u0086\u009f¬í÷pu\b\u0084û\u001e¸jpÊ¬\"\u001a> ô\u001d)@\u008dsPE\u0093Ë¿=N\nq\u0010\u008eÄa\u009f\u0091#\u009a?\u0090\u0086)ÔÉ·_Ù\u0010°GÑqÜo¶è^¢=\f\u0088\u0010\u00ad\u000fG\\Þ±\u0017Æn\n\u0004ïÇV\u0013%/·Ø\u001cáOm¿*ìÔÏ\u000b\u0005\u00ad\u0089/ÞÝ\u0011\u0004n~\u0080\u009c\u0017T\u0091Îic)ó%¬\u007f\u0097\u0013ü\f\u0007$Å\u001f\u0095Ëø\u001d\u0084\u0091s£SÿÃhà\u009f.¡<Üi¤Õ\t¼\u001a\u0092#\u000bäÖå\u0001üÁÞ§\u009f\u0088)gê\\þHhN£¼\u0092Qc\u009f~\f\u0082l§\u00063¯8·Ö.\"LUU@Z"
                     .length();
                  var16 = '8';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15430;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_820DD8", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_820DD8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7169;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_820DD8", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_820DD8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 62;
               case 1 -> 8;
               case 2 -> 4;
               case 3 -> 25;
               case 4 -> 29;
               case 5 -> 41;
               case 6 -> 9;
               case 7 -> 54;
               case 8 -> 23;
               case 9 -> 35;
               case 10 -> 56;
               case 11 -> 61;
               case 12 -> 59;
               case 13 -> 50;
               case 14 -> 32;
               case 15 -> 60;
               case 16 -> 48;
               case 17 -> 2;
               case 18 -> 51;
               case 19 -> 5;
               case 20 -> 55;
               case 21 -> 11;
               case 22 -> 1;
               case 23 -> 49;
               case 24 -> 37;
               case 25 -> 7;
               case 26 -> 27;
               case 27 -> 58;
               case 28 -> 3;
               case 29 -> 46;
               case 30 -> 36;
               case 31 -> 0;
               case 32 -> 18;
               case 33 -> 34;
               case 34 -> 17;
               case 35 -> 57;
               case 36 -> 24;
               case 37 -> 26;
               case 38 -> 39;
               case 39 -> 42;
               case 40 -> 13;
               case 41 -> 16;
               case 42 -> 21;
               case 43 -> 19;
               case 44 -> 63;
               case 45 -> 45;
               case 46 -> 15;
               case 47 -> 20;
               case 48 -> 38;
               case 49 -> 43;
               case 50 -> 22;
               case 51 -> 10;
               case 52 -> 52;
               case 53 -> 28;
               case 54 -> 44;
               case 55 -> 6;
               case 56 -> 31;
               case 57 -> 53;
               case 58 -> 40;
               case 59 -> 12;
               case 60 -> 14;
               case 61 -> 33;
               case 62 -> 47;
               default -> 30;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "\u0017$*]B\u0019\u000b>(\u0001X\r\u001b=c\u0010\\\u0005\u001d89]Q\u001c\u0011x+\u0016Q\u0018\r$(]]\u0003\u001c#!\u0016\u001e8\u00171*\u001fU\r\u001a:(>_\b\r:(";
      j[1] = void.class;
      k[1] = "java/lang/Void";
      j[2] = "\u0015\u0010:\u0017t(\t\n8Kn<\u0019\tsZi/\u001fL.\\r)\u0013\f:\u0017C3\u000f\u000f\u000e\\r)\u0013\f:";
      j[3] = "0\u0006\u0006AO<;\t\u0017\u000e2$(\u000e\u001eG";
      j[4] = "\u0018UL\u0017\u0007W\u0004ONK\u001dC\u0014L\u0005Z\u0019K\u0012I_\u0017\u001cO\u0007K\u0005Ƹ";
      j[5] = ".\u0001\u0006L\u0011u.\u0001\u0011\u0010\u001dz4J\u0011\u000e\u001do3;EVJ";
      j[6] = "w$0\u0015~Ww$'IrXmo'WrMj\u001ev\b \u0006";
      j[7] = "\u0000>ck\u0011q\u0000>t7\u001d~\u001aut)\u001dk\u001d\u0004%}H.J8{$\u000fk1i/qK";
      j[8] = ",\"B*;c,\"Uv7l6iUh7y1\u0018\u00073o3";
      j[9] = "6\u0003\u0006\u007fbn*\u0019\u0004#xz:\u001aO2|r<\u001f\u0015\u007fqk0_\u0014%yw*_(%uv\f\u0005\b=c";
      j[10] = boolean.class;
      k[10] = "java/lang/Boolean";
      j[11] = "\u0007@Kgw\u001c\u0007@\\;{\u0013\u001d\u000b\\%{\u0006\u001az\r\u007f(@";
      j[12] = "\t7'\u001dF\u0007\t70AJ\b\u0013|0_J\u001d\u0014\r`\u0002\u001b";
      j[13] = "@#01;M\\92m!YL:y|&JJ\u007f$z=LF?01\u001a][%>q.";
      j[14] = "!P\u00155),*_\u0004zH\"!T\u0000 ";
      j[15] = "O0\u0007+\u0003\nS*\u0005w\u0019\u001eC)Nf\u001e\rEl\u0013`\u0005\u000bI,\u0007+?\nM \u0005w\"\u001aT6\tk\u0016";
      j[16] = "Q\u0013\u0018\u0018U^Q\u0013\u000fDYQKX\u000fZYDL)^\u000e\f\u000f\u001b\u0015\u0000WKD`DT\u0002\u0001";
      j[17] = "8d\u0006$YE$~\u0004xCQ4}OiGY2x\u0015$J@>8\u0014~B\\$86eY\\3C\u0015cGC";
      j[18] = "wx\b`\u0018;ip\u0012/z'nm";
      j[19] = "\r^k\u001fN,\r^|CB#\u0017\u0015|]B6\u0010d.\u0006\u0011v";
      j[20] = int.class;
      k[20] = "java/lang/Integer";
      j[21] = "bW $,1bW7x >x\u001c7f +\u007fme=rm";
      j[22] = "\u001egtd|U\u0002}v8fA\u0012~=)bI\u0014{gdoP\u0018;f>gL\u0002;|(dE\u0012a`d^L\u0010lv8CE\u0002fr-k";
      j[23] = "|W\u0013Dy$b_\t\u000b\u001e%sD\u0004Q8#";
      j[24] = "Y``pFuRoq?!wGdqt\u001a";
      j[25] = "\u0016/nZ)p\n5l\u00063d\u001a6'\u00177l\u001c3}Z:u\u0010s|\u00002i\ns@\u001a-`\u0017)f\u0006\"P\r4e\u0007";
      j[26] = "%Q\u0017)xH9K\u0015ub\\)H^dfT/M\u0004)kM#\r\u0003~yI/N^NYX8U\u0015uYI+W\u0015";
      j[27] = float.class;
      k[27] = "java/lang/Float";
      j[28] = "\u0016yhd\\\u0004\ncj8F\u0010\u001a`!)B\u0018\u001ce{dG\u001c\tg!˙";
      j[29] = "\u0019\u000f`\u0015\u0005\u0016\u0019\u000fwI\t\u0019\u0003DwW\t\f\u00045\"\b\\";
      j[30] = "jmrz%\bjme&)\u0007p&e8)\u0012wW4aqW";
      j[31] = double.class;
      k[31] = "java/lang/Double";
      j[32] = "sRkee%oHi9\u007f1\u007fK\"({9yNxe~=lL\"̷";
      j[33] = "\\q\u0015{s\u0010\\q\u0002'\u007f\u001fF:\u00029\u007f\nAKSf+I";
      j[34] = "\u0007\u00062i\u001be\u0007\u0006%5\u0017j\u001dM%+\u0017\u007f\u001a<wrG";
      j[35] = "WZYR1%WZN\u000e=*M\u0011N\u0010=?J`\u001cNjt";
      j[36] = "id\u0018i\u0012Yu~\u001a5\bMe}Q$\fEcx\u000bi\tAvzQĻ";
      j[37] = "?\u0012.Zss#\b,\u0006ig3\u000bg\u0017mo5\u000e=Z`v9N\u000e\u0018nd1\f:";
      j[38] = "!W\u001fES$=M\u001d\u0019I0-NV\bM8+K\fE@!'\u000b*\u001eR9+W0\nB:\u000fu1";
      j[39] = "[!#0JFG;!lPRW8j}TZQ=00YC]}\"{YGA!!0U\\P&({\u0016~[71r]pU'!yWAM";
      j[40] = "\u001fCWpZ\u0013\u0003YU,@\u0007\u0013Z\u001e=D\u000f\u0015_DpI\u0016\u0019\u001fV;I\u0012\u0005CUpE\t\u0014D\\;\u0006+\u001fUE2M";
      j[41] = "\u0016H2o\u0015m?q.u\u00171%e>v\\ \"v83\u0001&9p4s\u0015m\u001ea)i\u001b-*?";
      j[42] = "%OE<\u0005\roTZ0`\u0012sNKf\f $\u000e\u00168]w\"YJ:\u0012F{QF|`";
      j[43] = ">H)V,`\u007fJn\u0007Itb\u001d7\u0006\u001e#9AmZI';\no\u000f3f9M>";
      j[44] = "\t\u0012=\u000f|SV]&M\u0011_VA:\u001fF\u0001\u000f\u0017as/\u000fTP3\u0011p@O\u0012";
      j[45] = "\u001f q5Wv\u0013;n?,6\u0019#|2k&p*ag\\w\u0000\u007f8!AH\u001f q5Wv\u0013;n?,";
      j[46] = "py\b\u0017\u0004>4)\u0006V|?5ZLO\u001b$N-\bI\u00003,rGRB^qwTIG5)qMK|";
      j[47] = "aQ\u0002)t&+J\u001d%\u00112;A\bxFak\u0013R\u0014.88OW\u007fv>!M";
      j[48] = "\b\u0019'auUMC(f\u0010YZ\u0000$g|k\u000eE|9.<\u000b\u0017%;b\rR\u001f)}\u0010";
      j[49] = "T?^B\u0001z\u00149\rDox\u0000=-N\u0014o\t(\u0010q\u0006s\u0010,a\u0015\u000b'\u00013\u000bBSk]A";
      j[50] = "\u0005CL(q3N\u0019\u000fh\u0011lTDR4F;\n\u0013\nX*\u007f[\u0014S\"`dD\u0018";
      j[51] = "\u0010\r\u001bU2:\\\u0012\u001cVC9L\u0010=\u0005'+LlR\u0013%/^\n\u001e\r--!";
      j[52] = "fp\u0016M\u007fi/9\\M\u0006ȕ]\"CQzm4u^\rx";
      j[53] = "\u0010\u000bblg?\u0018\u000ek2\u0005#\u001b\u000finRt@S=?\u0005'\u0013\rc`w/\u0016\u0004=";
      j[54] = "\u001bCP\u000b\u001f\u0017ZA\u0017Zz\u0003G\u0016N[-T\u001cJ\u0014\u0006zP\u001e\u0001\u0016R\u0000\u0011\u001cFG";
      j[55] = ">?fY}4>)3\u0007A\u0015\u0005\u001c\u0012c;({}e\u0007;>.#";
      j[56] = "S?h(\u000b'F7t{y(U-N'\u001e,[\u001cb?\u0018;Y<\u007fCF#Z2?(\u001e%C0\u0004(\u0002=@ab\u007fH$_Q";
      j[57] = "EAEj!kWDA<SwDTG5?E\u0016\u0016\u001ekS\u007fI\u0010Wm#*\u0010VJR>uQEDb=y\u0017\u0015'";
      j[58] = "FL\u000bh\u00199X\u0014Sn'v(\u001f\f`K(BHT,\u0017Z\u0012AX<U0E\u0019\u0014`'";
      j[59] = "6\u007f5'\u001f\u0005&yq!o_4`4[^F?i7=\u0012X7kH";
      j[60] = "\u0012U\u0013\u0000p\u001d\u001eN\f\n\u000bB\u001bN=\u0003o^\u00102\u000e\n3SBB[SuN}";
      j[61] = "xBFSCX/\b_Ls_oTFB\u000fYi9SD\u000eBc\u0005CBJD\u0013";
      j[62] = "81f\u0018K#&7 \u0015-%<65\u001fv*?+^\u0011Mv(h.D\u001405Wa\u0018O-c<9\u001eV/Xno\fJ($>>\f\u0014N";
      j[63] = "yXXz\u0017d2\nUejxo\u000e\u0005y\u0016ox:\t~\u0016cd\u000e\u001f\u0002\u0011m=\u001a\u0002c\u0003}a\u0013d;[re\u0007\u0018k\nr;a";
      j[64] = "\u007f\u0013`T^%|\u001f&\u0004=p\u007f\bx^QB-J'\u0006=+,\u0017dT_tc\f&9";
      j[65] = "zr=0Cmjty631|f\u0006!C-\u0015\"$.Pj~z\"7RQ";
      j[66] = "Dq*A|\r\u001b>1\u0003\u0011\n\u00173)Z}8E~u\u0002\u0011\u0002\u001aw9\u0002aWC1$=";
      j[67] = ")l\u0011\u0005!h&7\t\u0000S{%!+\u001e:e%'+\u001b/\u007f(]\u0012\u0001!+*a\u001dF=rH";
      j[68] = "{\\-\u000fuvkP'N\u001fqc^>\u0015vr\u0019_?Ko)i\nf\rr\u0016";
      j[69] = ",{P[V'0c[\r;r\"`\u000b\u0006W@r&TQ\u0004\u0017,b\f\u0006\u0000w&-\u0011\u0004;.~l\f\u0007G~/lRa";
      j[70] = "lM\u0007\u0016q3c\u0016\u001f\u0013\u0003 `\u0000=\rj>`\u00064\u0000|Ol\u0007\u0017Vasc@\u000b\u000f\u0003";
      j[71] = "\u001f\u001a6^A~U\u0001)R$aI\u001b8\u0004HS\u001e\\cY\u001d\u0004@\u0019`Y@jA\u000e<\\$";
      j[72] = "`'\u0018$\u0004$fb\u0003~b҈\u00051\u0002v\u0012zud[0\u000fE";
      j[73] = "h\u0000D-\u001c\u00107RI-!\u0013oU@$vD7\u0000\u001fs!\u001b6XAuLDdUA";
      j[74] = "\u001a\u001dY&]\u0006\u0012\u0018Px?\u001a\u0011\u0019R$hMJE\u0006r?\u001e\u0019\u001bX*M\u0016\u001c\u0012\u0006";
      j[75] = "A\nd\u001ec>\u000b\u0011{\u0012\u0006*\u001b\u001anOQ{FF:#j-\u0018OxZx(\u001c\u0019";
      j[76] = "CE\u0003G1\u000b\n\fIGH\u000fx\u0018WF:V\u0006\u0012T\\!f\u001e\u001aINx\u0018\u0014\u0019SUH";
      j[77] = "\u0006\u001cAe\u0002#_\u0014M#p|[\u001aD2'+\u0002F\u0010fp.Q\u0016\u001b,AwY\u001a]";
      j[78] = "wy%/\u0001b6{b~dv+,;\u007f3!pp`(d%r;cv\u001edp|2";
      j[79] = "*R\tA)\u000b`I\u0016ML\u001fpB\u0003\u0010\u001bJ \u0013[|/\u0016*\u0015\nL3\u000e!C";
      j[80] = "=}\u001a\u000b\u0012awf\u0005\u0007w~k|\u0014Q\u001bL<;O\u000fG\u001bb~L\f\u0013uci\u0010\tw";
      j[81] = "\u0014z_\u000e#P]3\u0015\u000eZÓ/x\u0011J7SB8\u0017\u00191";
      j[82] = "j&\u001aZ#_0r\\^C\u000bl!\u0002\\\u0014X=tV0$\u000fq&\u0006\n~[7\"";
      j[83] = "hCR\u001d\u0005Mi\u0005\rs\u0016Q;S\t\u001ej\u000feL\n\u0015\u0016_4LTs";
      j[84] = "{\f[\u0013Z~fY\u0002\u001a%ŭ\u0003\nZRI6i]\u0002\u001e\u0015D9T\u000e\u000eW.n\fBR%";
      j[85] = "1-.\u0003mc\"js\u0004\u00006\"Q.\nz#)`eP9c";
      j[86] = "_Ws\u0000^rWRz^<nTSx\u0002k9\u000f\u000f,W<j\\Qr\fNbYX,";
      j[87] = "<c!x0fvx>tUyjb/\"9K=%t|j\u001cc`w\u007f1rbw+zU";
      j[88] = "'\u0002%*\t#9\r{3m&3\u000e\u001b?\u001773\b\u001b.\u000453r!c\u000f6,\u000e.8\u00173^";
      j[89] = "b'.\u001cQ\\r+$];g_\u0000\u0004`YRr56\u0000I^xt";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(1006176074141656L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(1006176074141656L, 0L);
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
                     j[var4] = var19;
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
               var23 = D(1006176074141656L, 0L);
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
         if (var8 != 254 && var8 != 227 && var8 != 'f' && var8 != 231) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 232) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 254) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 227) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'f') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_820DD8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
