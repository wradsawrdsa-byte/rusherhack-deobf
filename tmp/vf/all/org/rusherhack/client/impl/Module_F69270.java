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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1664;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_F69270 extends ToggleableModule {
   private final Map<class_1664, BooleanSetting> Ÿ;
   private final EnumSetting<Enum_96CCD4> ѕ;
   private final NullSetting ΰ;
   private final Timer Ǭ;
   private final NumberSetting<Integer> ϣ;
   private static final long a = C_D10D50.a(1765695621605891000L, 347513814030501882L, MethodHandles.lookup().lookupClass()).a(220995946703938L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[68];
   private static final String[] i = new String[68];

   public Module_F69270() {
      long var1 = a ^ 3790952747817L;
      Module_F69270 var4 = this;
      long var10000 = 9152642237358167946L;
      int var11 = C_95FCAA.ǘ();
      short var10006 = 8535;
      long var10007 = 63956644195107165L ^ var1;
      short var46 = 11557;
      long var10008 = 5531395793514990894L ^ var1;
      var10008 = 9152544684875037913L;
      super("SkinBlink", "Flash skin layers on and off", ModuleCategory.MISC);
      short var52 = 18332;
      long var10009 = 3587360170905397139L ^ var1;
      var10009 = 9152340237317939034L;
      String var53 = "Mode";
      var10009 = 9152699017161831814L;
      this.ѕ = new EnumSetting<>(var53, Enum_96CCD4.ALL);
      short var47 = 27051;
      var10008 = 2351311454209067426L ^ var1;
      var10008 = 9151804540905712435L;
      String var48 = "V_~[k";
      int var10010 = 1;
      var10009 = 9153302969877347996L;
      Integer var56 = 3;
      int var60 = 3 & 4;
      boolean var10011 = true;
      long var62 = 9153302969877347996L;
      Integer var61 = var60;
      var10010 = (int)f;
      boolean var10012 = true;
      long var64 = 9153302969877347996L;
      this.ϣ = new NumberSetting<>(var48, var56, var61, var10010);
      var10006 = 23522;
      var10007 = 3637312781492485098L ^ var1;
      var10007 = 9152340237317939034L;
      this.ΰ = new NullSetting("Layers");
      this.Ǭ = new Timer();
      this.Ÿ = new HashMap<>();
      int var3 = var11;
      var10000 = 9152084242116671063L;
      class_1664[] var7;
      int var8 = (var7 = class_1664.values()).length;
      int var13 = 3 ^ 3;
      boolean var10002 = true;
      int var6 = var13;

      while (true) {
         if (var13 >= var8) {
            int var31 = 1;
            Setting[] var21 = new Setting[3];
            var31 = (boolean)1;
            var31 = 3 ^ 3;
            int var39 = 1;
            long var40 = 9159864471280676256L;
            var21[var31] = var4.ѕ;
            var31 = 3 & 5;
            var39 = 3 & 5;
            long var42 = 9152813605374869301L;
            var21[var31] = var4.ϣ;
            boolean var43 = true;
            long var44 = 9152229023836127284L;
            var21[2] = var4.ΰ;
            d<"e">(var4, var21, 9151893459742161313L, var1);
            break;
         }

         class_1664 var10 = var7[var6];

         BooleanSetting var16;
         int var26;
         label26: {
            label25: {
               try {
                  if (var3 != 0) {
                     break;
                  }

                  var14 = new BooleanSetting;
                  var16 = var14;
                  long var10003 = 9153382003338839270L;
                  String var22 = var10.name();
                  long var25 = 9151696323748423871L;
                  var23 = StringUtils.toTitleCase(var22);
                  long var10004 = 9153492514047655991L;
                  long var10005 = 9160014708475416188L;
                  if (!var10.equals(class_1664.field_7559)) {
                     break label25;
                  }
               } catch (class_151 var9) {
                  long var10001 = 9159912413407008638L;
                  throw a(var9);
               }

               var26 = 0;
               boolean var36 = true;
               break label26;
            }

            var26 = 4 ^ 5;
            int var37 = 4 ^ 5;
         }

         long var35 = 9151479115064296561L;
         var16./* $VF: Unable to resugar constructor */<init>(var23, Boolean.valueOf((boolean)var26));
         BooleanSetting var5 = var14;
         Consumer var17 = var1x -> {
            long var2 = a ^ 58866104016328L;
            Boolean var5x = var1x;
            class_1664 var6x = var10;

            try {
               long var10001x = 3595249249348787944L;
               if (!var5x) {
                  long var7x = 3594133402261189489L;
                  var10001x = 3593909502350986324L;
                  int var10002x = 3 >> 1;
                  int var10004x = 3 >> 1;
                  long var10003x = 3602626701075950567L;
                  Globals.mc.field_1690.method_1635(var6x, (boolean)((class_1664)var10002x));
               }
            } catch (class_151 var4x) {
               throw d<"Á">(var4x, 3602806259927783839L, var2);
            }
         };
         long var24 = 9151965255631179619L;
         var14.onChange(var17);
         long var18 = 9152229023836127284L;
         NullSetting var15 = var4.ΰ;
         var26 = 3 & 5;
         Setting[] var19 = new Setting[3 & 5];
         int var28 = 1;
         var28 = 5 >> 3;
         boolean var38 = true;
         var19[var28] = var5;
         d<"e">(var15, var19, 9153084447449446935L, var1);
         long var20 = 9153154343845383941L;
         var6++;
         long var30 = 9151345848269797834L;
         var4.Ÿ.put(var10, var5);
         var13 = var6;
      }
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 9431217465981L;
      long var10000 = -4154931564030341373L;
      class_1664[] var3;
      int var4 = (var3 = class_1664.values()).length;
      int var8 = 3 ^ 3;
      int var10002 = 1;

      for (int var7 = var8; var8 < var4; var8 = var7) {
         class_1664 var6 = var3[var7];
         var10000 = -4155186024797895484L;
         long var10001 = -4155383484716811295L;
         var10002 = 2 ^ 3;
         int var10003 = 2 ^ 3;
         var7++;
         long var11 = -4158470625828152238L;
         Globals.mc.field_1690.method_1635(var6, (boolean)((class_1664)var10002));
      }
   }

   @Subscribe
   public void β(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F69270.a J
      // 003: ldc2_w 28670406968766
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7607616604707242269
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/ͼ.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: dup
      // 019: ldc2_w 7607171696895992968
      // 01c: lload 2
      // 01d: invokedynamic t (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: swap
      // 023: ldc2_w 7607224200485611938
      // 026: lload 2
      // 027: invokedynamic t (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: ldc2_w 7606815502411760223
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 035: checkcast java/lang/Integer
      // 038: ldc2_w 7607296325163163854
      // 03b: lload 2
      // 03c: pop2
      // 03d: pop2
      // 03e: invokevirtual java/lang/Integer.intValue ()I
      // 041: ldc2_w 7608644387812706128
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: invokevirtual org/rusherhack/core/utils/Timer.ticksPassed (I)Z
      // 04a: ifne 058
      // 04d: return
      // 04e: ldc2_w 7604770726005490153
      // 051: lload 2
      // 052: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 057: athrow
      // 058: ldc2_w 7608168844688384192
      // 05b: lload 2
      // 05c: pop2
      // 05d: pop2
      // 05e: invokestatic net/minecraft/class_1664.values ()[Lnet/minecraft/class_1664;
      // 061: dup
      // 062: astore 1
      // 063: arraylength
      // 064: istore 7
      // 066: bipush 3
      // 067: bipush 2
      // 068: ishr
      // 069: bipush 1
      // 06a: dup
      // 06b: pop2
      // 06c: dup
      // 06d: istore 0
      // 06e: iload 7
      // 070: if_icmpge 1dc
      // 073: aload 1
      // 074: iload 0
      // 075: aaload
      // 076: astore 5
      // 078: aload 6
      // 07a: iload 4
      // 07c: ifne 1f9
      // 07f: ldc2_w 7607019578101750162
      // 082: lload 2
      // 083: invokedynamic t (Ljava/lang/Object;JJ)Ljava/util/Map; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: aload 5
      // 08a: ldc2_w 7607142436601006984
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 095: checkcast org/rusherhack/core/setting/BooleanSetting
      // 098: ldc2_w 7606815502411760223
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0a1: checkcast java/lang/Boolean
      // 0a4: ldc2_w 7607366739067192990
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0ad: iload 4
      // 0af: ifne 117
      // 0b2: goto 0bf
      // 0b5: ldc2_w 7604770726005490153
      // 0b8: lload 2
      // 0b9: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0be: athrow
      // 0bf: ifne 0e1
      // 0c2: goto 0cf
      // 0c5: ldc2_w 7604770726005490153
      // 0c8: lload 2
      // 0c9: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: athrow
      // 0cf: iload 4
      // 0d1: ifeq 1d5
      // 0d4: goto 0e1
      // 0d7: ldc2_w 7604770726005490153
      // 0da: lload 2
      // 0db: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: aload 6
      // 0e3: ldc2_w 7604742853355371319
      // 0e6: lload 2
      // 0e7: invokedynamic t (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ldc2_w 7606815502411760223
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f5: checkcast org/rusherhack/client/impl/Enum_96CCD4
      // 0f8: ldc2_w 7607690426270049041
      // 0fb: lload 2
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: getstatic org/rusherhack/client/impl/Ձ.ALL Lorg/rusherhack/client/impl/Ձ;
      // 101: ldc2_w 7608776963140758308
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 10a: goto 117
      // 10d: ldc2_w 7604770726005490153
      // 110: lload 2
      // 111: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: iload 4
      // 119: ifne 148
      // 11c: ifne 15d
      // 11f: goto 12c
      // 122: ldc2_w 7604770726005490153
      // 125: lload 2
      // 126: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: athrow
      // 12c: ldc2_w 7607456696890902832
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: invokestatic java/lang/Math.random ()D
      // 135: ldc2_w 3.0
      // 138: dmul
      // 139: dconst_1
      // 13a: dcmpl
      // 13b: goto 148
      // 13e: ldc2_w 7604770726005490153
      // 141: lload 2
      // 142: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 147: athrow
      // 148: iload 4
      // 14a: ifne 1d9
      // 14d: ifle 1d5
      // 150: goto 15d
      // 153: ldc2_w 7604770726005490153
      // 156: lload 2
      // 157: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: athrow
      // 15d: ldc2_w 7608482835765177095
      // 160: lload 2
      // 161: pop2
      // 162: pop2
      // 163: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 166: ldc2_w 7608284272001831970
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 16f: ldc2_w 7608482835765177095
      // 172: lload 2
      // 173: pop2
      // 174: pop2
      // 175: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 178: ldc2_w 7608284272001831970
      // 17b: lload 2
      // 17c: pop2
      // 17d: pop2
      // 17e: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 181: aload 5
      // 183: dup_x1
      // 184: ldc2_w 7608241744580768424
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: checkcast net/minecraft/class_1664
      // 18d: invokevirtual net/minecraft/class_315.method_32594 (Lnet/minecraft/class_1664;)Z
      // 190: iload 4
      // 192: ifne 1c6
      // 195: goto 1a2
      // 198: ldc2_w 7604770726005490153
      // 19b: lload 2
      // 19c: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: athrow
      // 1a2: ifne 1c5
      // 1a5: goto 1b2
      // 1a8: ldc2_w 7604770726005490153
      // 1ab: lload 2
      // 1ac: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: athrow
      // 1b2: bipush 4
      // 1b3: bipush 5
      // 1b4: ixor
      // 1b5: dup
      // 1b6: dup
      // 1b7: pop2
      // 1b8: goto 1c9
      // 1bb: ldc2_w 7604770726005490153
      // 1be: lload 2
      // 1bf: invokedynamic Á (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: bipush 0
      // 1c6: bipush 1
      // 1c7: dup
      // 1c8: pop2
      // 1c9: ldc2_w 7604669365613261713
      // 1cc: lload 2
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: checkcast net/minecraft/class_1664
      // 1d2: invokevirtual net/minecraft/class_315.method_1635 (Lnet/minecraft/class_1664;Z)V
      // 1d5: iinc 0 1
      // 1d8: iload 0
      // 1d9: goto 06e
      // 1dc: ldc2_w 7608482835765177095
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e5: ldc2_w 7608284272001831970
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: getfield net/minecraft/class_310.field_1690 Lnet/minecraft/class_315;
      // 1ee: ldc2_w 7607966110661268066
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: invokevirtual net/minecraft/class_315.method_1643 ()V
      // 1f7: aload 6
      // 1f9: ldc2_w 7607171696895992968
      // 1fc: lload 2
      // 1fd: invokedynamic t (Ljava/lang/Object;JJ)Lorg/rusherhack/core/utils/Timer; bsm=org/rusherhack/client/impl/Module_F69270.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 202: ldc2_w 7607825954365901942
      // 205: lload 2
      // 206: pop2
      // 207: pop2
      // 208: invokevirtual org/rusherhack/core/utils/Timer.reset ()V
      // 20b: return
   }

   static {
      b();
      long var5 = a ^ 124419202913467L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[5];
      int var12 = 0;
      String var11 = "ªÕTâ\u000647`÷\u001a\u009d\u0003\u008bù\u0017tOÐãèÙ\tÅklè4\u009fÄË}\fÑ\u0002:\u0098t)\u0018·$ÎmÝ»Ôý. \u009de\u009fòPØ\u008cHcxå\u0002áÔ\u00017gtªO\u009eÆ^Uþ\u0081a\u001c¯¹³Í\u0010\u0001w\u0099Ó7{Ê-Öõ\u0081À F\u000br";
      int var13 = "ªÕTâ\u000647`÷\u001a\u009d\u0003\u008bù\u0017tOÐãèÙ\tÅklè4\u009fÄË}\fÑ\u0002:\u0098t)\u0018·$ÎmÝ»Ôý. \u009de\u009fòPØ\u008cHcxå\u0002áÔ\u00017gtªO\u009eÆ^Uþ\u0081a\u001c¯¹³Í\u0010\u0001w\u0099Ó7{Ê-Öõ\u0081À F\u000br"
         .length();
      char var10 = '0';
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
                     b = var14;
                     c = new String[5];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -2592382893256993769L;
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

                  var11 = "æò!6òU©+1úäq+\u0094JÆ\u0010tUK\nt6HOÈ/°zÓ]}õ";
                  var13 = "æò!6òU©+1úäq+\u0094JÆ\u0010tUK\nt6HOÈ/°zÓ]}õ".length();
                  var10 = 16;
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24325;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_F69270", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F69270" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 3;
               case 1 -> 47;
               case 2 -> 55;
               case 3 -> 60;
               case 4 -> 48;
               case 5 -> 45;
               case 6 -> 44;
               case 7 -> 9;
               case 8 -> 38;
               case 9 -> 40;
               case 10 -> 7;
               case 11 -> 25;
               case 12 -> 41;
               case 13 -> 22;
               case 14 -> 34;
               case 15 -> 53;
               case 16 -> 32;
               case 17 -> 28;
               case 18 -> 43;
               case 19 -> 2;
               case 20 -> 37;
               case 21 -> 8;
               case 22 -> 33;
               case 23 -> 16;
               case 24 -> 61;
               case 25 -> 58;
               case 26 -> 63;
               case 27 -> 42;
               case 28 -> 35;
               case 29 -> 14;
               case 30 -> 46;
               case 31 -> 39;
               case 32 -> 13;
               case 33 -> 31;
               case 34 -> 59;
               case 35 -> 17;
               case 36 -> 26;
               case 37 -> 51;
               case 38 -> 0;
               case 39 -> 52;
               case 40 -> 19;
               case 41 -> 49;
               case 42 -> 12;
               case 43 -> 29;
               case 44 -> 62;
               case 45 -> 5;
               case 46 -> 21;
               case 47 -> 18;
               case 48 -> 1;
               case 49 -> 27;
               case 50 -> 10;
               case 51 -> 30;
               case 52 -> 36;
               case 53 -> 20;
               case 54 -> 6;
               case 55 -> 56;
               case 56 -> 23;
               case 57 -> 24;
               case 58 -> 50;
               case 59 -> 11;
               case 60 -> 57;
               case 61 -> 4;
               case 62 -> 54;
               default -> 15;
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
      g[0] = "fh12w~zr3nmjjqx\u007fjyl4%yq\u007f`t12Vn}n?rb";
      g[1] = "'T$T\u0017_\u000em8N\u0015\u0003\u0014y(M^\u0012\u0013j.\b\u0003\u0014\bl\"H\u0017_/}?R\u0019\u001f\u001b#";
      g[2] = void.class;
      i[2] = "java/lang/Void";
      g[3] = "\n-\u0014Ab&\u00167\u0016\u001dx2\u00064]\f|:\u00001\u0007Ay>\u00153]̞";
      g[4] = "lj\u0001C\u0014Zrb\u001b\fwNv";
      g[5] = "%JaIi\u000f.Ep\u0006\b\u0001%Nt\\";
      g[6] = ">k4\u0011tG5d%^\u0013E o%\u0015(";
      g[7] = int.class;
      i[7] = "java/lang/Integer";
      g[8] = "k\rl\u0014.\u0013k\r{H\"\u001cqF{V\"\tv7)\fuN";
      g[9] = "?6QS(U49@\u001cUM'>IU";
      g[10] = "\\\u001e\u0015%<\rW\u0011\u0004jP\u000eY\u0013\u0006%|";
      g[11] = boolean.class;
      i[11] = "java/lang/Boolean";
      g[12] = "6`r\u0016gM*zpJ}Y:y;[yQ<|a\u0016tH0<s]tL,`p\u0016xW=gy];u6v`Tp{8fp_zJ ";
      g[13] = "PLHGRbLVJ\u001bHv\\U\u0001\nL~ZP[GIzOR\u0001̕";
      g[14] = "Z%`\u0006`]F?bZzIV<)K~AP9s\u0006{EE;)թ";
      g[15] = "O)\u00156*:S3\u0017j0.C0\\{7=Eu\u0001},;I5\u00156\u0016:M9\u0017j\u000b*T/\u001bv?";
      g[16] = "v$\u0007Q\u001c\u0010j>\u0005\r\u0006\u0004z=N\u001c\u0002\f|8\u0014Q\u000f\u0015px\u0006\u001a\u000f\u0011l$\u0005Q\u0003\n}#\f\u001a@(v2\u0015\u0013\u000b";
      g[17] = "_\u0000qpVAv9mjT\u001dl-}i\u001f\fk>{,B\np8wlVAW)jvX\u0001cw";
      g[18] = "w\u007f9I\u0007\u0018ke;\u0015\u001d\f{fp\u0004\u001a\u001f}#+\u0013\u001c\u0001k#\r\u0013\u0007\u0004vj\u000b\u0013\u001c\u0001k";
      g[19] = "$\f\u001dd\\\u00138\u0016\u001f8F\u0007(\u0015T)A\u0014.P\t/Z\u0012\"\u0010\u001ddl\t$\u0012\u001f+@5.\n\u000e#@\u0001";
      g[20] = "C\"]rC\u0007]*G=\u000b\u0007G _z\u0002\u001c\u0007\u0000D}\u001e\u0007D&Y";
      g[21] = "\nny-|D<Ky-k\u00180Dcfk\u00060Qd\u00179\\g\u0016,";
      g[22] = "\u0014dW?X\u000f\b~UcB\u001b\u0018}\u001erE\b\u001e8S~G\u0017\u001axT?O\u0002\u0018s@eC\u0015\u0015e\u001eRE\u0017\u0016w^uo\u0002\u0018s@eC\u0015\u0015";
      g[23] = "\\E%\t]\u0007@_'UG\u0013P\\lD@\u0000V\u00191B[\u0006ZY%\tj\u001cFZ\u0011B[\u0006ZY%";
      g[24] = "#/\u0011}\u007fV?5\u0013!eB/6X0bQ)s\u00056yW%3\u0011}CV 1%6yW%3\u0011";
      g[25] = "\u001as7Hhm\u0006i5\u0014ry\u0016j~\u0005vq\u0010o$H{h\u001c/%\u0012st\u0006/?\u0004p}\u0016u#HI{\u0007n<\nxy\u0007";
      g[26] = "\fP$^<U\fP3\u00020Z\u0016\u001b3\u001c0O\u0011jaE`";
      g[27] = "_I.i;1_I957>E\u00029+7+Bsivf";
      g[28] = "R\u001eREE-R\u001eE\u0019I\"HUE\u0007I7O$\u0015Z\u001d";
      g[29] = "\u0012.:&j \u000e48zp4\u001e7skt<\u00182)&y%\u0014r\u001adw7\u001c0.";
      g[30] = "B\nC|GH^\u0010A ]\\N\u0013\n1ZOHVQ&\\Q^Vp;XX_";
      g[31] = "\n~\u00114>8\u0001q\u0000{]5\u0014w";
      g[32] = double.class;
      i[32] = "java/lang/Double";
      g[33] = "{g-\r\u001aDcb$p\u000f\u0019w_>\u001a=\u0018gx\"\u0016\t\u000e\u001bos\u001f[\u0011t`2\u0001Xu\"z|\u0019\u001cOy4(If";
      g[34] = ")\u001d\u0004$4\u0007iCD2IĔ\u0013\u001a\u00009\"Y,L\u0000n#";
      g[35] = "(\\\t\u0014'h~\\^\u0015\u001a8~\u001eeDh<p[\u0007\u0010},ob^\rq4*\u0000\n\u0018a+\u0013";
      g[36] = "JY}pL\u007fNAn>r\u007f\u001fXn-5ov\u0000c{LjLZp~\u0014\u0001JY}pL\u007fNAn>r";
      g[37] = "&N\u00063\u001cS!\u0013\u00001g\u000erO\u0012IY\u000fqV\u0010q\u0001\u0001'\u001a\u007f";
      g[38] = "\u007fd\u000f-3Hx9\t/H\u001d#m\u0012;\u001fL\u007f=GWu\u0017;z\rlrJ=x";
      g[39] = "\u001dqZ\u0001\"|\u0005tS|1 \u0001L]\u0018# })F\u0017=t\u001f}S\u0007\"M";
      g[40] = "8\u0016IhxJlIYi\u0002\u00005\u0011Kvgz9\u0019Bu8\u00056\u001c^u\u0002";
      g[41] = "\u001do\u001c\fTTK~\b\bj\u007flK&6ZE\\*SX\fTH.";
      g[42] = "i}>;T\u001e1z;/4ƷX 6l\n\fbz%iRg";
      g[43] = "\u00072Rd\u000bA\u00044\u001aiu1*\u001c#1\u001f\tR&\u001a2\u0019A_";
      g[44] = "\u0007\u001bu\u0010+>GE5\u0006Vƹ=C\u007f\u0005:l\u0002Kp^*";
      g[45] = "[V\u0013\u0010\u0005@\u001b\bS\u0006xψa\u0003P\\BX\u0019\u0012@XC";
      g[46] = ",&u)hU(>fgVJv?Ep2V}C'im\u0015{y}zhM\u0010";
      g[47] = "\"\u000e^lK5y[\u001e&.-z\u0000A{G!C\u000eAkCG\"\u001dEt\u001f~`\nOw.";
      g[48] = " %\u00103\u007f\u0019wz\u001c3\u0002^'w\u0013x~I0C\u001f\u007f~E,w\t\u0003i\u0014%%\u0016lfU;&r:|\u001b#bHa2Os\u0018";
      g[49] = "/Kq0wy$BisH\"%lp .*.'}ty9}\u0019-2\"$CK|(1z\u007f@u0rE";
      g[50] = "a~5d'(f#3f\\m5~1s'\u00131e#c6/!f1`\\";
      g[51] = "x\nDe\f\fk\u000e\u00043u\u0015w\u0018\u001b2\u0019'!^FdIp'\u0000\u0002/\u000eK ]\u0004-uO`\u0004\u0019dL\rw\u000e\u001aU";
      g[52] = "t%S  z4{\u00136]ΡNySj4y7s\n3#";
      g[53] = "\u0004H9K$v\fGb[\u00153\r\u00030[\u0015p\u001eG4]/+P\u0013d'";
      g[54] = "\u0014f\u000b\u0006@{\u0016?[R<lt9Q\u0005@/La_S\f@J`\\\u0013Sx\u0012n\n_<";
      g[55] = "\u0001\tPh01\u0012\r\u0010>I(\u000e\u001b\u000f?%\u001aZYScIt\u001dX\u0006\"s/S\fVX";
      g[56] = "g\u0019NQh#1\u0019\u0019PUd![\"\u0001'w?\u001e@U2g '\u0019H>\u007feEM].`\\\u001cPQ6%>HEA)\u001c";
      g[57] = "\u000exvS\u0004\u001e\u0006w-C5]\u000b#qDmH\u00113\u007fS5\u001d\u001as,T\u000fG\tvt?\n[\n*#\u0006HL\u0000)\u0012";
      g[58] = "\u0019wi&\u001b\u0005B\")l~\tOzo19\u0019&!h<\u001cF\u001fc\u007f6\u001fw\u0019wi&\u001b\u0005B\")l~";
      g[59] = "\u000bq\u001e3\t\u0006\bwV>wR\u001bf\u0006k\f?Yi\u0004lN]\r|\u0014sw\u0000\u0018{\r>NB\u000fq\u000e\u000f";
      g[60] = "8%Ey!k8g\u001bpGi81\u001a|\u0010>gmF\u0010%ifl\u0007l6m&:";
      g[61] = "\u0010\bH\u000fKJ\u0001Y\\\u0010/]\u001bhW\u000eKL7]M\u001f/\u001f\u001b^J\u001d\u0017G\u0015\b\u0006r\u0011F\u0016HYJIH@\u00046";
      g[62] = "\u0005*5A\u000e\u001c\u0006,kLb[ktnF\u001e\u0018S,`\u0010RwU-cP\rO\r#5\u001cb";
      g[63] = "'\rlP\u0012y6\u0011j\u0017yg/`b\u0012Bk\"\fbP\u001cb";
      g[64] = "%l\u0014f\u007f\u00166hT0\u0006\u000f*~K1j=~<\u0010k\u0006W#{Q-=P~}SV9\u0010'`\u001ao{\u0007-c+oxU.x\u001146\u0001~\u0002";
      g[65] = "TY\u000f\u0019\u000eo\u0014\u0007O\u000fsёn\u000bD\u0003\u0019u\u0002\tZX\u0011";
      g[66] = "b:\tND:\"dIX90XgSPI=eaV\u0005FY9f\\O]d?c\t@9";
      g[67] = "@.E\u00009iGsC\u0002B?\u00047U\u001e9RF8W\u0019{0\u0012-G\u0006Bm\u0007*^K{/\u0010 ]z";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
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
               var12 = D(404402715539597L, 0L);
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
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(404402715539597L, 0L);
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
               var23 = D(404402715539597L, 0L);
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
         if (var8 != 't' && var8 != 181 && var8 != 'l' && var8 != 170) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 193) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 181) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'l') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F69270" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
