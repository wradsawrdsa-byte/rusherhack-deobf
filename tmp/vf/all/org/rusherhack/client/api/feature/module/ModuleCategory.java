package org.rusherhack.client.api.feature.module;

import com.google.common.collect.ImmutableList;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.local.LocalAccess;

public final class ModuleCategory implements INamed, IReferenceable {
   public static final ModuleCategory MOVEMENT;
   public static final ModuleCategory EXTERNAL;
   public static final ModuleCategory COMBAT;
   private static final List<ModuleCategory> ң;
   public static final ModuleCategory CHAT;
   public static final ModuleCategory MISC;
   public static final ModuleCategory PLAYER;
   public static final ModuleCategory WORLD;
   private String ј;
   public static final ModuleCategory RENDER;
   public static final ModuleCategory CLIENT;
   private final String Ӌ;
   private static int ɵ;
   private static final long a = C_D10D50.a(3564361054291446153L, 6032747102274515697L, MethodHandles.lookup().lookupClass()).a(95611267001602L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[61];
   private static final String[] f = new String[61];

   @Deprecated
   public static ModuleCategory[] values() {
      long var0 = a ^ 32384120926917L;
      long var10000 = -4768707660922569813L;
      List var2 = ң;
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      ModuleCategory[] var3 = new ModuleCategory[var10001];
      var10003 = true;
      return (ModuleCategory[])b<"Ø">(var2, var3, -4768132417468168847L, var0);
   }

   public static ModuleCategory getCategoryByName(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.a J
      // 03: ldc2_w 98700838815506
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w 5188960109854625739
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/api/feature/module/Module.Ϧ ()[Lorg/rusherhack/core/setting/Setting;
      // 14: ldc2_w 5188606874427905552
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.getCategories ()Ljava/util/List;
      // 1d: ldc2_w 5189333838986283483
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 28: astore 4
      // 2a: astore 3
      // 2b: aload 4
      // 2d: ldc2_w 5189491343481503499
      // 30: lload 1
      // 31: pop2
      // 32: pop2
      // 33: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 38: ifeq c4
      // 3b: aload 4
      // 3d: ldc2_w 5191432613852081768
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 48: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 4b: dup
      // 4c: astore 8
      // 4e: ldc2_w 5188675873516671823
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 59: dup
      // 5a: astore 6
      // 5c: arraylength
      // 5d: istore 7
      // 5f: bipush 3
      // 60: bipush 2
      // 61: ishr
      // 62: bipush 1
      // 63: dup
      // 64: pop2
      // 65: dup
      // 66: istore 0
      // 67: iload 7
      // 69: if_icmpge 2b
      // 6c: aload 6
      // 6e: iload 0
      // 6f: aaload
      // 70: aload 5
      // 72: ldc2_w 5191471837309600419
      // 75: lload 1
      // 76: pop2
      // 77: pop2
      // 78: checkcast java/lang/String
      // 7b: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 7e: aload 3
      // 7f: ifnull 65
      // 82: goto 92
      // 85: ldc2_w 5189788323454656227
      // 88: lload 1
      // 89: pop2
      // 8a: pop2
      // 8b: checkcast net/minecraft/class_151
      // 8e: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 91: athrow
      // 92: aload 3
      // 93: ifnull 38
      // 96: aload 3
      // 97: ifnull c1
      // 9a: ifeq bd
      // 9d: goto ad
      // a0: ldc2_w 5189788323454656227
      // a3: lload 1
      // a4: pop2
      // a5: pop2
      // a6: checkcast net/minecraft/class_151
      // a9: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ac: athrow
      // ad: aload 8
      // af: areturn
      // b0: ldc2_w 5189788323454656227
      // b3: lload 1
      // b4: pop2
      // b5: pop2
      // b6: checkcast net/minecraft/class_151
      // b9: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bc: athrow
      // bd: iinc 0 1
      // c0: iload 0
      // c1: goto 67
      // c4: aconst_null
      // c5: areturn
   }

   @Override
   public String getReferenceKey() {
      long var1 = a ^ 121348543546331L;
      short var10000 = 22069;
      long var10001 = 9007131721377856828L ^ var1;
      var10001 = -8301109876809906631L;
      String var3 = "module.category.%s";
      int var10003 = 3 & 5;
      Object[] var5 = new Object[3 & 5];
      int var6 = 1;
      var6 = 3 ^ 3;
      boolean var10005 = true;
      long var9 = -8301246099356245423L;
      String var10004 = this.getName();
      long var10006 = -8301372996680905212L;
      String var10 = "\u0018";
      long var10007 = -8301109876809906631L;
      String var12 = "\u001d";
      var10007 = -8300856527808330479L;
      var10004 = var10004.replace(var10, var12);
      long var11 = -8302079852366292886L;
      var5[var6] = var10004.toLowerCase();
      return b<"z">(var3, var5, -8301421250949001056L, var1);
   }

   public boolean isDefaultCategory() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.a J
      // 003: ldc2_w 40402248711943
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 3465412986566342622
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/feature/module/Module.Ϧ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 3
      // 012: aload 0
      // 013: ldc2_w 3464289303682204653
      // 016: lload 1
      // 017: pop2
      // 018: pop2
      // 019: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CHAT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 01c: aload 3
      // 01d: ifnull 04d
      // 020: if_acmpeq 176
      // 023: goto 033
      // 026: ldc2_w 3463454487970932470
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 0
      // 034: ldc2_w 3467732421830613277
      // 037: lload 1
      // 038: pop2
      // 039: pop2
      // 03a: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.COMBAT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 03d: goto 04d
      // 040: ldc2_w 3463454487970932470
      // 043: lload 1
      // 044: pop2
      // 045: pop2
      // 046: checkcast net/minecraft/class_151
      // 049: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04c: athrow
      // 04d: aload 3
      // 04e: ifnull 07e
      // 051: if_acmpeq 176
      // 054: goto 064
      // 057: ldc2_w 3463454487970932470
      // 05a: lload 1
      // 05b: pop2
      // 05c: pop2
      // 05d: checkcast net/minecraft/class_151
      // 060: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 063: athrow
      // 064: aload 0
      // 065: ldc2_w 3467323458525072372
      // 068: lload 1
      // 069: pop2
      // 06a: pop2
      // 06b: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.MISC Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 06e: goto 07e
      // 071: ldc2_w 3463454487970932470
      // 074: lload 1
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: aload 3
      // 07f: ifnull 0af
      // 082: if_acmpeq 176
      // 085: goto 095
      // 088: ldc2_w 3463454487970932470
      // 08b: lload 1
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast net/minecraft/class_151
      // 091: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 094: athrow
      // 095: aload 0
      // 096: ldc2_w 3467645646259864788
      // 099: lload 1
      // 09a: pop2
      // 09b: pop2
      // 09c: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.MOVEMENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 09f: goto 0af
      // 0a2: ldc2_w 3463454487970932470
      // 0a5: lload 1
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast net/minecraft/class_151
      // 0ab: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ae: athrow
      // 0af: aload 3
      // 0b0: ifnull 0e0
      // 0b3: if_acmpeq 176
      // 0b6: goto 0c6
      // 0b9: ldc2_w 3463454487970932470
      // 0bc: lload 1
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast net/minecraft/class_151
      // 0c2: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: ldc2_w 3464136754073338186
      // 0ca: lload 1
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.PLAYER Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 0d0: goto 0e0
      // 0d3: ldc2_w 3463454487970932470
      // 0d6: lload 1
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: checkcast net/minecraft/class_151
      // 0dc: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0df: athrow
      // 0e0: aload 3
      // 0e1: ifnull 111
      // 0e4: if_acmpeq 176
      // 0e7: goto 0f7
      // 0ea: ldc2_w 3463454487970932470
      // 0ed: lload 1
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: checkcast net/minecraft/class_151
      // 0f3: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f6: athrow
      // 0f7: aload 0
      // 0f8: ldc2_w 3464198182425450022
      // 0fb: lload 1
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.RENDER Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 101: goto 111
      // 104: ldc2_w 3463454487970932470
      // 107: lload 1
      // 108: pop2
      // 109: pop2
      // 10a: checkcast net/minecraft/class_151
      // 10d: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 110: athrow
      // 111: aload 3
      // 112: ifnull 142
      // 115: if_acmpeq 176
      // 118: goto 128
      // 11b: ldc2_w 3463454487970932470
      // 11e: lload 1
      // 11f: pop2
      // 120: pop2
      // 121: checkcast net/minecraft/class_151
      // 124: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 127: athrow
      // 128: aload 0
      // 129: ldc2_w 3464504967959152775
      // 12c: lload 1
      // 12d: pop2
      // 12e: pop2
      // 12f: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.WORLD Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 132: goto 142
      // 135: ldc2_w 3463454487970932470
      // 138: lload 1
      // 139: pop2
      // 13a: pop2
      // 13b: checkcast net/minecraft/class_151
      // 13e: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 141: athrow
      // 142: aload 3
      // 143: ifnull 173
      // 146: if_acmpeq 176
      // 149: goto 159
      // 14c: ldc2_w 3463454487970932470
      // 14f: lload 1
      // 150: pop2
      // 151: pop2
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: aload 0
      // 15a: ldc2_w 3464332520606663862
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CLIENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 163: goto 173
      // 166: ldc2_w 3463454487970932470
      // 169: lload 1
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast net/minecraft/class_151
      // 16f: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 172: athrow
      // 173: if_acmpne 188
      // 176: bipush 1
      // 177: dup
      // 178: dup
      // 179: pop2
      // 17a: ireturn
      // 17b: ldc2_w 3463454487970932470
      // 17e: lload 1
      // 17f: pop2
      // 180: pop2
      // 181: checkcast net/minecraft/class_151
      // 184: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 187: athrow
      // 188: bipush 0
      // 189: bipush 1
      // 18a: dup
      // 18b: pop2
      // 18c: ireturn
   }

   @Override
   public String getName() {
      long var1 = a ^ 32504967074359L;
      long var10001 = -7122634747683127398L;
      return this.Ӌ;
   }

   public ModuleCategory(String var1) {
      long var2 = a ^ 108557402817088L;
      super();
      long var10004 = 5572570306285914255L;
      this.ј = var1;
      this.Ӌ = var1;
   }

   @Override
   public String getDisplayName() {
      long var1 = a ^ 106782334547063L;
      long var10001 = -332496102412550472L;
      return this.ј;
   }

   static {
      long var9 = a ^ 68146825952258L;
      a();
      long var10001 = -930235745288969470L;
      Ӭ(0);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[10];
      int var5 = 0;
      String var4 = "Bø\u0092ÍN5Ò.\u001a^i\"r\u001aï\u0018öúÏ éYoèOð&ø\u0016\u008f\u0003\u0011\u0010\u008729ª^ËÓ\u0000Ã¯Ð|\u008a\u0084\b|\u0010Ú»\u0003\u007fÙW\u0001Îâ\u0096\u007f*3eÖå\u0018ä5\u00005±½c\u008eu\nLOÂ\u008dÿSÀ«y¨,[)¸(\u0018=XÜÃO\u008f©S2¡Ö\u0095|®§jÐäÈ\u0088Um\u0085I\u0084\u0088\u0001U\u000fÒ@êlñö\u009c<ù\u0084\u0010\u0006@½Zò f\u0080uÒ¢\u0083é k\u009c\u0010ø\u0090\u0096FÅ¡\u00127zr\u009díQ\u001d¦V GÑÏ¯\u0001é\bòNU\u0004ë\f\u008c ¹ M,Ðü`\u0010à¡D\u0011\u00849+7\u00ad";
      int var6 = "Bø\u0092ÍN5Ò.\u001a^i\"r\u001aï\u0018öúÏ éYoèOð&ø\u0016\u008f\u0003\u0011\u0010\u008729ª^ËÓ\u0000Ã¯Ð|\u008a\u0084\b|\u0010Ú»\u0003\u007fÙW\u0001Îâ\u0096\u007f*3eÖå\u0018ä5\u00005±½c\u008eu\nLOÂ\u008dÿSÀ«y¨,[)¸(\u0018=XÜÃO\u008f©S2¡Ö\u0095|®§jÐäÈ\u0088Um\u0085I\u0084\u0088\u0001U\u000fÒ@êlñö\u009c<ù\u0084\u0010\u0006@½Zò f\u0080uÒ¢\u0083é k\u009c\u0010ø\u0090\u0096FÅ¡\u00127zr\u009díQ\u001d¦V GÑÏ¯\u0001é\bòNU\u0004ë\f\u008c ¹ M,Ðü`\u0010à¡D\u0011\u00849+7\u00ad"
         .length();
      char var3 = ' ';
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var15 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var15) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[10];
                     ң = new ArrayList<>();
                     short var23 = 29062;
                     long var32 = 4466828324640122195L ^ var9;
                     long var33 = -931459405921127971L;
                     CHAT = new ModuleCategory("Chat");
                     short var24 = 2589;
                     long var34 = 7003711338109509323L ^ var9;
                     long var35 = -930596768829326880L;
                     COMBAT = new ModuleCategory("r-\\ P6");
                     short var25 = 5376;
                     long var36 = 3249563770825540060L ^ var9;
                     long var37 = -931459405921127971L;
                     MISC = new ModuleCategory("u#K)]&T+V/W?K");
                     short var26 = 31119;
                     long var38 = 7809095302323760476L ^ var9;
                     long var39 = -930596768829326880L;
                     MOVEMENT = new ModuleCategory("|-G'\\'_6");
                     short var27 = 5001;
                     long var40 = 4674879776469026651L ^ var9;
                     long var41 = -931459405921127971L;
                     PLAYER = new ModuleCategory("Player");
                     short var28 = 28250;
                     long var42 = 6928986135740054151L ^ var9;
                     long var43 = -930596768829326880L;
                     RENDER = new ModuleCategory("c'_&T0");
                     short var29 = 15502;
                     long var44 = 5150815533043034207L ^ var9;
                     long var45 = -931459405921127971L;
                     WORLD = new ModuleCategory("o%J&\\");
                     short var30 = 13322;
                     long var46 = 8375813882745331933L ^ var9;
                     long var47 = -930596768829326880L;
                     CLIENT = new ModuleCategory("Miscellaneous");
                     short var31 = 4504;
                     long var48 = 8057051582813832524L ^ var9;
                     long var49 = -931459405921127971L;
                     EXTERNAL = new ModuleCategory("Movement");
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "íÂ\u0083R¥~\u0002¾2jz¿XªiÚ\u0019\u008b\u008déë$¸ZÄ.h}<zM\u0099\u0010pÃØ\u00adUd\u0084+Óæ\u0082P±ÎáÖ";
                  var6 = "íÂ\u0083R¥~\u0002¾2jz¿XªiÚ\u0019\u008b\u008déë$¸ZÄ.h}<zM\u0099\u0010pÃØ\u00adUd\u0084+Óæ\u0082P±ÎáÖ".length();
                  var3 = ' ';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var15 = 0;
         }
      }
   }

   public static ModuleCategory register(String var0) {
      long var1 = a ^ 119553308856816L;
      ModuleCategory var10000 = new ModuleCategory(var0);
      long var10002 = 2225606227460970447L;
      ǘ(var10000);
      return var10000;
   }

   private static void ǘ(ModuleCategory var0) {
      long var1 = a ^ 132044511916919L;
      long var10000 = -4868851571107018593L;
      IRusherHackRegistry var3 = RusherHackAPI.getRegistry();
      long var10002 = -4872069634173221177L;
      var3.register(var0);
      var10000 = -4872823560768669159L;
      var10002 = -4872272039407833158L;
      ң.add(var0);
   }

   public static List<ModuleCategory> getCategories() {
      long var0 = a ^ 32464106210113L;
      long var10000 = 5500625051789314607L;
      long var10001 = 5501442861529146151L;
      return ImmutableList.copyOf(ң);
   }

   public void setDisplayName(String var1) {
      long var2 = a ^ 67635922656686L;
      long var10002 = 5961604908028647265L;
      this.ј = var1;
   }

   public static void initializeCategories() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.a J
      // 003: ldc2_w 42488993222167
      // 006: lxor
      // 007: lstore 0
      // 008: ldc2_w -9151280953608796295
      // 00b: lload 0
      // 00c: pop2
      // 00d: pop2
      // 00e: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.ң Ljava/util/List;
      // 011: ldc2_w -9150783103126656752
      // 014: lload 0
      // 015: pop2
      // 016: pop2
      // 017: invokeinterface java/util/List.clear ()V 1
      // 01c: ldc2_w -9150290942482287875
      // 01f: lload 0
      // 020: pop2
      // 021: pop2
      // 022: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CHAT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 025: ldc2_w -9149701401739409368
      // 028: lload 0
      // 029: pop2
      // 02a: pop2
      // 02b: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 02e: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.ǘ (Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 031: ldc2_w -9149171656039053618
      // 034: lload 0
      // 035: pop2
      // 036: pop2
      // 037: invokestatic org/rusherhack/client/api/feature/module/Module.Ϧ ()[Lorg/rusherhack/core/setting/Setting;
      // 03a: ldc2_w -9146847841788483571
      // 03d: lload 0
      // 03e: pop2
      // 03f: pop2
      // 040: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.COMBAT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 043: ldc2_w -9149701401739409368
      // 046: lload 0
      // 047: pop2
      // 048: pop2
      // 049: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 04c: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.ǘ (Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 04f: ldc2_w -9147256923757495580
      // 052: lload 0
      // 053: pop2
      // 054: pop2
      // 055: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.MISC Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 058: ldc2_w -9149701401739409368
      // 05b: lload 0
      // 05c: pop2
      // 05d: pop2
      // 05e: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 061: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.ǘ (Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 064: ldc2_w -9146934754794768956
      // 067: lload 0
      // 068: pop2
      // 069: pop2
      // 06a: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.MOVEMENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 06d: ldc2_w -9149701401739409368
      // 070: lload 0
      // 071: pop2
      // 072: pop2
      // 073: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 076: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.ǘ (Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 079: ldc2_w -9150447905329565606
      // 07c: lload 0
      // 07d: pop2
      // 07e: pop2
      // 07f: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.PLAYER Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 082: ldc2_w -9149701401739409368
      // 085: lload 0
      // 086: pop2
      // 087: pop2
      // 088: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 08b: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.ǘ (Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 08e: ldc2_w -9150382061990549706
      // 091: lload 0
      // 092: pop2
      // 093: pop2
      // 094: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.RENDER Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 097: ldc2_w -9149701401739409368
      // 09a: lload 0
      // 09b: pop2
      // 09c: pop2
      // 09d: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 0a0: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.ǘ (Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 0a3: ldc2_w -9150075344798107241
      // 0a6: lload 0
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.WORLD Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 0ac: ldc2_w -9149701401739409368
      // 0af: lload 0
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 0b5: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.ǘ (Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 0b8: astore 2
      // 0b9: ldc2_w -9150247878848957018
      // 0bc: lload 0
      // 0bd: pop2
      // 0be: pop2
      // 0bf: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CLIENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 0c2: ldc2_w -9149701401739409368
      // 0c5: lload 0
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 0cb: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.ǘ (Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 0ce: ldc2_w -9146971788807428724
      // 0d1: lload 0
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: getstatic org/rusherhack/client/api/RusherHackAPI.PLUGINS_ENABLED Z
      // 0d7: aload 2
      // 0d8: ifnull 11b
      // 0db: ifeq 11c
      // 0de: goto 0ee
      // 0e1: ldc2_w -9151125756585519130
      // 0e4: lload 0
      // 0e5: pop2
      // 0e6: pop2
      // 0e7: checkcast net/minecraft/class_151
      // 0ea: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ed: athrow
      // 0ee: ldc2_w -9151280953608796295
      // 0f1: lload 0
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.ң Ljava/util/List;
      // 0f7: ldc2_w -9150155002178712600
      // 0fa: lload 0
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.EXTERNAL Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 100: ldc2_w -9150636208468782374
      // 103: lload 0
      // 104: pop2
      // 105: pop2
      // 106: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 10b: goto 11b
      // 10e: ldc2_w -9151125756585519130
      // 111: lload 0
      // 112: pop2
      // 113: pop2
      // 114: checkcast net/minecraft/class_151
      // 117: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11a: athrow
      // 11b: pop
      // 11c: return
   }

   public static ModuleCategory getOrRegister(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.a J
      // 03: ldc2_w 27586646534038
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -1691484935079776433
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/module/Module.Ϧ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: astore 4
      // 15: aload 4
      // 17: ldc2_w -1692215653702345457
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: checkcast java/lang/String
      // 20: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.getCategoryByName (Ljava/lang/String;)Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 23: dup
      // 24: astore 0
      // 25: aload 3
      // 26: ifnull 59
      // 29: ifnull 4b
      // 2c: goto 3c
      // 2f: ldc2_w -1692909083938013593
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: checkcast net/minecraft/class_151
      // 38: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3b: athrow
      // 3c: aload 0
      // 3d: areturn
      // 3e: ldc2_w -1692909083938013593
      // 41: lload 1
      // 42: pop2
      // 43: pop2
      // 44: checkcast net/minecraft/class_151
      // 47: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4a: athrow
      // 4b: aload 4
      // 4d: ldc2_w -1691990279387169404
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: checkcast java/lang/String
      // 56: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.register (Ljava/lang/String;)Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 59: areturn
   }

   public static void Ӭ(int var0) {
      ɵ = var0;
   }

   public static int д() {
      return ɵ;
   }

   public static int W() {
      int var0 = д();

      try {
         return var0 == 0 ? 17 : 0;
      } catch (class_151 var1) {
         throw a(var1);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26568;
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
            throw new RuntimeException("org/rusherhack/client/api/feature/module/ModuleCategory", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/feature/module/ModuleCategory" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 15;
               case 1 -> 51;
               case 2 -> 10;
               case 3 -> 9;
               case 4 -> 34;
               case 5 -> 29;
               case 6 -> 28;
               case 7 -> 14;
               case 8 -> 60;
               case 9 -> 47;
               case 10 -> 63;
               case 11 -> 39;
               case 12 -> 12;
               case 13 -> 44;
               case 14 -> 57;
               case 15 -> 30;
               case 16 -> 26;
               case 17 -> 17;
               case 18 -> 38;
               case 19 -> 21;
               case 20 -> 33;
               case 21 -> 1;
               case 22 -> 25;
               case 23 -> 48;
               case 24 -> 46;
               case 25 -> 52;
               case 26 -> 58;
               case 27 -> 62;
               case 28 -> 27;
               case 29 -> 59;
               case 30 -> 36;
               case 31 -> 53;
               case 32 -> 23;
               case 33 -> 13;
               case 34 -> 16;
               case 35 -> 11;
               case 36 -> 55;
               case 37 -> 54;
               case 38 -> 32;
               case 39 -> 40;
               case 40 -> 24;
               case 41 -> 19;
               case 42 -> 8;
               case 43 -> 7;
               case 44 -> 18;
               case 45 -> 42;
               case 46 -> 4;
               case 47 -> 61;
               case 48 -> 6;
               case 49 -> 35;
               case 50 -> 0;
               case 51 -> 41;
               case 52 -> 3;
               case 53 -> 22;
               case 54 -> 50;
               case 55 -> 43;
               case 56 -> 20;
               case 57 -> 56;
               case 58 -> 49;
               case 59 -> 45;
               case 60 -> 5;
               case 61 -> 2;
               case 62 -> 37;
               default -> 31;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "7\u0015\tN\u0010\u001d)\u001d\u0013\u0001r\u0001.\u0000";
      e[1] = "\u0002jA\u0013&6\teP\\G8\u0002nT\u0006";
      e[2] = boolean.class;
      f[2] = "java/lang/Boolean";
      e[3] = "\u001eWbHW\u0013\u0002M`\u0014M\u0007\u0012N+\u0005I\u000f\u0014KqHD\u0016\u0018\u000bv\u001fV\u0012\u0014H+/w\u0013\u0002M`\u0014m\u0007\u0012NW\u0003B\u000f\u0002Qw\u001f";
      e[4] = "U<K\u001fLiI&ICV}Y%\u0002RQn_`E_JyH(MR[o\u0014\u0007~TXyH+BR[}X\"I";
      e[5] = void.class;
      f[5] = "java/lang/Void";
      e[6] = "\u0010~SM\u000f>\fdQ\u0011\u0015*\u001cg\u001a\u0000\u0011\"\u001ab@M\u001c;\u0016\"f\u0016\u000e#\u001a~|\u0002\u001e >\\}";
      e[7] = ">Gf\u0003\u0010\u0002\"]d_\n\u00162^/N\u000e\u001e4[u\u0003\u0003\u00078\u001bgH\u0003\u0003$Gd\u0003\u000f\u00185@mHL:>QtA\u000740AdJ\r\u0005(";
      e[8] = "5mT\f/A>bECRY-eL\n";
      e[9] = "i\r{3Ufw\u0005a|2gf\u001el&\u0014a";
      e[10] = "Y*\u00045\u001a}E0\u0006i\u0000iU3Mx\u0007zSv\nu\u001cmD>\u0002x\r{\u0018\u0011-z\u0005mR";
      e[11] = "\u000eEINo\u0001{eBA~N\u0006}QFw\u0007n";
      e[12] = "8\u0016Ue,\u0013$\fW96\u00074\u000f\u001c(2\u000f2\nFe?\u0016>JT.?\u0012\"\u0016We3\t3\u0011^.p+8\u0000G';";
      e[13] = "D(X\u001fmom\u0011D\u0005o3w\u0005T\u0006$\"p\u0016RCy$k\u0010^\u0003moL\u0001C\u0019c/x_";
      e[14] = "J\u0011(uqrJ\u0011?)}}PZ?7}hW+mn-";
      e[15] = int.class;
      f[15] = "java/lang/Integer";
      e[16] = "J=Y5sWV'[iiCF$\u0010xmK@!J5`RLaX~`VP=[5bMH\"_ue\fD=Y5DLF'_uup@)[idLF*";
      e[17] = "Bk\u001b7R=^q\u0019kH)NrRzO:H7\tmI$^7(pM-_";
      e[18] = "d\u0003:\u0017\"\u0002o\f+XO\u0006o\u0010\u001f\u0013}\u001bk\f/\u0013";
      e[19] = "=1Y7\u001c9H\u0011R8\rv)\u001fY3\t,]";
      e[20] = "Tbq`^2Xjp+\u0017>X`q!WsTbp\"\\>C#U#T(Cl~\"\\\u0011^~h";
      e[21] = "q;\u0012U\u0004(o3\b\u001ai2w6\u0001W^4t4";
      e[22] = "k\u0012\u0018|PY\u001e2\u0013sA\u0016\u007f<\u0018xEL\u000b";
      e[23] = "<1\u0007EVgI\u0011\fJG((\u001f\u0007ACr\\";
      e[24] = "\u0004%F\u001a\u001bxWtAK'*\u000e1\tcIA\u0004-\b\u001aM.W(IM',\u0005wF\u0018\u001e\u007fTp\u0017$";
      e[25] = "\u001a\u0011}A#aT['C\u001c\u0000b6SpZ\u0003q&ZxV\u001ck'\u001c\bm*M\u0012dAm1O";
      e[26] = "$m?\")\u0017v06vIh^Q\u001e^\u0004kE\u000fny%\u0014y5<$,@";
      e[27] = "G,\u000bhAi\u0015q\u0002<!\u0018=\u000b-\u0018}SG,\u000bhAi\u0015q\u0002<";
      e[28] = "8\u001c\u0015MpevVOOO3i\u001a.P =\u007f\u001a\u000eLOfi]\u001eF\"=g\u001b\f=";
      e[29] = "@\\\u0014\u0001;{\u0012\u0001\u001dU[\u0004<e38f#\u0011\u0007\u0018\u00024~\u0018S";
      e[30] = "N]c\u0011/B\t\u001ctMP\u0017\nPpJ+;\u001cK~T=1\u001aVt.m\n\t\u0012f\u0016*K\u001eN\u0019\u0017!\b\u0018Ta^!\u0013\u001a-";
      e[31] = "\u001aZR--m\u001cP\u00104N0IMRP4$\u0014@W630J=";
      e[32] = "P\u0017\u0013K\u0010\u0018\u0017V\u0004\u0017oZ\u0000\u001f\r\u001d\u0004Mm\f\u0011\u0010\u001dG\u0000]U\u0014W \u0006\u001f\r\u0006\bMW[\tLo\u001d\u001d\u001dV\u000bWZ\\\n\nt";
      e[33] = "N$\u001d\u0006\u0019SFb\u001bd\u0003JJ\"\t\u0018\u0005L'f\u0007\u0018\u001fU\u001c`\rZ\u00066";
      e[34] = "n\b\t\u001b\rLh\u0002K\u0002n\u00179\u00143\u000b\u001e\u000bPV\u0004\u0014\u0005\u000e(\u001f\u0004\u000f\u0007w";
      e[35] = "R\u001b\u001c\u00038yZ]\u001aa(xV\u000e\u001ba\u007f$Y\u0001\u0005\u0013<zP\u0016a";
      e[36] = " pzBkUr-s\u0016\u000bӄ\u001d{j\u0006i\u0014xs,\u0000";
      e[37] = "ot\u001a\u00004!=)\u0013TTt?j0P1vR+\u0006CkdjlGT7\u001b";
      e[38] = "*.3\u001cAYxs:H!\n\u0017}-H\u001e\u0013.. \u001eOc&>2\u001aQZu3dK!";
      e[39] = "9z^\u0012d\u00143j@C\u001a]S*HR%\u000ekm\tEyqngB\u0017eI)&UK\u001a";
      e[40] = "\u0015\u0014.\nG\u0012GI'^'pl?\u0013~}(\u0015\u0014.\nG\u0012GI'^";
      e[41] = "J\u0001n\u0012t=\u0018\\gF\u0014]:%NfN\u0007J\u0001n\u0012t=\u0018\\gF";
      e[42] = "Li]`=P\u001e4T4]!1BmY`\b\u001d2Qc2U\u0014f";
      e[43] = "j\"\u0000C_O8\u007f\t\u0017?>\u0013\u0001!<cuj\"\u0000C_O8\u007f\t\u0017";
      e[44] = "9tUA\tmk)\\\u0015iҳ\u0004|\u0000\u0017T0:wK\u0002PW8.[\u001e\r%{pR\ti";
      e[45] = "F=_\fpBN{YnbKCAX\u001c;ZV'_\be'\u00160P\u0005r__0K\u0007\u000b";
      e[46] = "\u0002\u0012da.sY\u001c\"sUdU\u0010>p)sB\u007fev3eJ\u000291'%8Cgi3zJ\u00009`$\u001e";
      e[47] = "0bWx2\u0012b?^,RѸ\r=K;mW5z\n,1";
      e[48] = "x\nu2Tj*W|f4?(\u0014RbH=*\u000fcz~!\u0003\u0001|f4m5\u0012&t\f*t\u0005z\u000b\t2)Qy1[o \u0005\u0019";
      e[49] = "Zv\u0018(c*\u001d7\u000ft\u001cn\u0000B\u0005hqh,o\u0019z\u001c/\u0017|]h$hVk\u0001\u0017";
      e[50] = "\u001cr\u001a\u0014b+N/\u0013@\u0002ǁ!-\u0014A;q\u001b\u007fIHo\u0011\u001d(\u0014Kfc^v\u001d\\\u0002";
      e[51] = "\u000fc_!mU]>Vu\r\u0015_nRcq\u0002H\u0001\u000ehwPM9I)`\f2<Qt4\u000f\bn\f}`o";
      e[52] = "B32mdj\u0010n;9\u0004\u001d/\r\u0013\u000eB\u0019;Qc6hi\u001fk1ka=";
      e[53] = "fdu\u0018^Q49|L>4\u001c\\]m>V9j A\u0004\u0004dct";
      e[54] = "8G#+J\t:\u0001!/#_j\u0002\u0004wBY|\u00136\u0013\u001c@n\u0007t,^\ri\u0000M";
      e[55] = "|\u0004:x{A.Y3,\u001b\u0014,\u001a\u001d(g\u0016.\u0001, v\u0000A\u000f*<y\u0000$\u0007l:\u001b";
      e[56] = "\re}P{\tJ$j\f\u0004_Wob\u0006x1\re}P{\tJ$j\f\u0004^\u000f-{\f:J\\hdo9AJ*xW~\u0000]v\u0007";
      e[57] = "BC\fCI=\u0010\u001e\u0005\u0017)ӄ\u007f\u001c\u0010\u0000\u0016xG[Q\u0017J";
      e[58] = "x/\u0004G}Wx5Z\u001f\fϚH|\\\u001ar[:'\u0000\u001fb4";
      e[59] = "\u0001V\"\u0018\bY\b\u0000+\fw\u001fj\u00071\u0010HLR@p\u0007\u00143WJ;U\b\u000b\u0010\u000b,\tw";
      e[60] = "uVHL&c}\u0010N.!aUPOG,\u0006s\u0015\rR>8gFHM]i#\u0012IMc}pWV.";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(78931986271467L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(78931986271467L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(78931986271467L, 0L);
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
         if (var8 != 'G' && var8 != 205 && var8 != 210 && var8 != 213) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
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
            if (var8 == 'G') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 210) {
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
         throw new RuntimeException("org/rusherhack/client/api/feature/module/ModuleCategory" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
