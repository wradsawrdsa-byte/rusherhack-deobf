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
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.local.LocalAccess;

public final class C_88FB25 extends C_964CFF {
   private final HashMap<ModuleCategory, C_C07718> ơ;
   private C_304BA0 ĉ;
   private C_C07718 e;
   private static final long c = C_D10D50.a(-136479298199963379L, -7071126159938178200L, MethodHandles.lookup().lookupClass()).a(83404027176570L);
   private static final long[] j;
   private static final Integer[] k;
   private static final Map l = new HashMap(13);
   private static final Object[] s = new Object[163];
   private static final String[] t = new String[163];

   public void Ը(C_C07718 var1, RenderContext var2, double var3, double var5) {
      super.renderElement(var1, var2, var3, var5);
   }

   public boolean ž(C_C07718 var1, double var2, double var4) {
      long var6 = c ^ 120977403665053L;
      C_C07718 var9 = var1;
      C_88FB25 var10 = this;

      try {
         long var10002 = -6192786797554324975L;
         if (var9 == var10.Ȃ) {
            int var12 = 4 ^ 5;
            return (boolean)(4 ^ 5);
         }
      } catch (class_151 var8) {
         long var10001 = -6193462758429555580L;
         throw a(var8);
      }

      boolean var11 = true;
      return false;
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      long var4 = c ^ 84426925431735L;
      long var10000 = 3103795737175091967L;
      int var6 = C_964CFF.Ǧ();
      boolean var9;
      boolean var10 = var9 = super.keyTyped(var1, var2, var3);

      try {
         if (var6 == 0) {
            return var10;
         }

         if (var10) {
            return var9;
         }
      } catch (class_151 var8) {
         long var10001 = 3109248053475771822L;
         throw a(var8);
      }

      long var11 = 3111126054904328204L;
      long var10004 = 3109065578248764946L;
      return this.ĉ.keyTyped(var1, var2, var3);
   }

   @Override
   public void initialize() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_88FB25.c J
      // 003: ldc2_w 35858353792358
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 5
      // 00b: ldc2_w -3043437660847238098
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_964CFF.Ǧ ()I
      // 014: aload 5
      // 016: dup
      // 017: ldc2_w -3028548086684172934
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/impl/C_88FB25.ơ Ljava/util/HashMap;
      // 020: ldc2_w -3032439482681570654
      // 023: lload 1
      // 024: pop2
      // 025: pop2
      // 026: invokevirtual java/util/HashMap.clear ()V
      // 029: ldc2_w -3043767538466790589
      // 02c: lload 1
      // 02d: pop2
      // 02e: pop2
      // 02f: invokevirtual org/rusherhack/client/impl/C_88FB25.э ()V
      // 032: istore 3
      // 033: ldc2_w -3029068962865130271
      // 036: lload 1
      // 037: pop2
      // 038: pop2
      // 039: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 03c: ldc2_w -3042792525614822984
      // 03f: lload 1
      // 040: pop2
      // 041: pop2
      // 042: invokevirtual org/rusherhack/client/C_D4316F.Ū ()Lorg/rusherhack/client/impl/C_C0940A;
      // 045: ldc2_w -3027009456046945618
      // 048: lload 1
      // 049: pop2
      // 04a: pop2
      // 04b: invokevirtual org/rusherhack/client/impl/C_C0940A.ҽ ()Ljava/util/List;
      // 04e: ldc2_w -3028370388014430245
      // 051: lload 1
      // 052: pop2
      // 053: pop2
      // 054: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 059: astore 4
      // 05b: aload 4
      // 05d: ldc2_w -3029872910157104349
      // 060: lload 1
      // 061: pop2
      // 062: pop2
      // 063: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 068: ifeq 1ca
      // 06b: aload 4
      // 06d: ldc2_w -3030885685192877645
      // 070: lload 1
      // 071: pop2
      // 072: pop2
      // 073: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 078: checkcast org/rusherhack/client/api/feature/module/IModule
      // 07b: astore 0
      // 07c: ldc2_w -3028776378869966919
      // 07f: lload 1
      // 080: pop2
      // 081: pop2
      // 082: getstatic org/rusherhack/client/impl/Module_653C6C.ʓ Lorg/rusherhack/core/setting/BooleanSetting;
      // 085: ldc2_w -3026892958220619388
      // 088: lload 1
      // 089: pop2
      // 08a: pop2
      // 08b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08e: checkcast java/lang/Boolean
      // 091: iload 3
      // 092: ifeq 1b4
      // 095: ldc2_w -3029513946734090040
      // 098: lload 1
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 09e: iload 3
      // 09f: ifeq 1f7
      // 0a2: goto 0b2
      // 0a5: ldc2_w -3028907194580370561
      // 0a8: lload 1
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast net/minecraft/class_151
      // 0ae: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b1: athrow
      // 0b2: ifne 194
      // 0b5: goto 0c5
      // 0b8: ldc2_w -3028907194580370561
      // 0bb: lload 1
      // 0bc: pop2
      // 0bd: pop2
      // 0be: checkcast net/minecraft/class_151
      // 0c1: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c4: athrow
      // 0c5: ldc2_w -3029068962865130271
      // 0c8: lload 1
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 0ce: ldc2_w -3042792525614822984
      // 0d1: lload 1
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: invokevirtual org/rusherhack/client/C_D4316F.Ū ()Lorg/rusherhack/client/impl/C_C0940A;
      // 0d7: iload 3
      // 0d8: ifeq 1b4
      // 0db: goto 0eb
      // 0de: ldc2_w -3028907194580370561
      // 0e1: lload 1
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast net/minecraft/class_151
      // 0e7: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ea: athrow
      // 0eb: aload 0
      // 0ec: ldc2_w -3030666287344819725
      // 0ef: lload 1
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: checkcast org/rusherhack/client/api/feature/module/IModule
      // 0f5: invokevirtual org/rusherhack/client/impl/C_C0940A.О (Lorg/rusherhack/client/api/feature/module/IModule;)Z
      // 0f8: ifeq 194
      // 0fb: goto 10b
      // 0fe: ldc2_w -3028907194580370561
      // 101: lload 1
      // 102: pop2
      // 103: pop2
      // 104: checkcast net/minecraft/class_151
      // 107: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10a: athrow
      // 10b: aload 0
      // 10c: ldc2_w -3040638849308426933
      // 10f: lload 1
      // 110: pop2
      // 111: pop2
      // 112: invokeinterface org/rusherhack/client/api/feature/module/IModule.getCategory ()Lorg/rusherhack/client/api/feature/module/ModuleCategory; 1
      // 117: iload 3
      // 118: ifeq 1b4
      // 11b: goto 12b
      // 11e: ldc2_w -3028907194580370561
      // 121: lload 1
      // 122: pop2
      // 123: pop2
      // 124: checkcast net/minecraft/class_151
      // 127: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12a: athrow
      // 12b: ldc2_w -3029011922957836994
      // 12e: lload 1
      // 12f: pop2
      // 130: pop2
      // 131: invokevirtual org/rusherhack/client/api/feature/module/ModuleCategory.isDefaultCategory ()Z
      // 134: ifeq 194
      // 137: goto 147
      // 13a: ldc2_w -3028907194580370561
      // 13d: lload 1
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast net/minecraft/class_151
      // 143: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 146: athrow
      // 147: aload 5
      // 149: ldc2_w -3028461175983961728
      // 14c: lload 1
      // 14d: pop2
      // 14e: pop2
      // 14f: getfield org/rusherhack/client/impl/C_88FB25.e Lorg/rusherhack/client/impl/C_C07718;
      // 152: ifnull 05b
      // 155: goto 165
      // 158: ldc2_w -3028907194580370561
      // 15b: lload 1
      // 15c: pop2
      // 15d: pop2
      // 15e: checkcast net/minecraft/class_151
      // 161: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 164: athrow
      // 165: aload 4
      // 167: aload 5
      // 169: ldc2_w -3028461175983961728
      // 16c: lload 1
      // 16d: pop2
      // 16e: pop2
      // 16f: getfield org/rusherhack/client/impl/C_88FB25.e Lorg/rusherhack/client/impl/C_C07718;
      // 172: aload 0
      // 173: ldc2_w -3028211717037297370
      // 176: lload 1
      // 177: pop2
      // 178: pop2
      // 179: checkcast org/rusherhack/core/feature/IFeature
      // 17c: invokevirtual org/rusherhack/client/api/ui/panel/PanelBase.addItem (Lorg/rusherhack/core/feature/IFeature;)Lorg/rusherhack/client/api/ui/panel/IPanelItem;
      // 17f: pop
      // 180: iload 3
      // 181: ifeq 1e9
      // 184: goto 05d
      // 187: ldc2_w -3028907194580370561
      // 18a: lload 1
      // 18b: pop2
      // 18c: pop2
      // 18d: checkcast net/minecraft/class_151
      // 190: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 193: athrow
      // 194: aload 5
      // 196: ldc2_w -3028548086684172934
      // 199: lload 1
      // 19a: pop2
      // 19b: pop2
      // 19c: getfield org/rusherhack/client/impl/C_88FB25.ơ Ljava/util/HashMap;
      // 19f: aload 0
      // 1a0: ldc2_w -3040638849308426933
      // 1a3: lload 1
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: invokeinterface org/rusherhack/client/api/feature/module/IModule.getCategory ()Lorg/rusherhack/client/api/feature/module/ModuleCategory; 1
      // 1ab: ldc2_w -3028050186784724480
      // 1ae: lload 1
      // 1af: pop2
      // 1b0: pop2
      // 1b1: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 1b4: checkcast org/rusherhack/client/impl/C_C07718
      // 1b7: aload 0
      // 1b8: ldc2_w -3028211717037297370
      // 1bb: lload 1
      // 1bc: pop2
      // 1bd: pop2
      // 1be: checkcast org/rusherhack/core/feature/IFeature
      // 1c1: invokevirtual org/rusherhack/client/api/ui/panel/PanelBase.addItem (Lorg/rusherhack/core/feature/IFeature;)Lorg/rusherhack/client/api/ui/panel/IPanelItem;
      // 1c4: pop
      // 1c5: aload 4
      // 1c7: goto 05d
      // 1ca: aload 5
      // 1cc: ldc2_w -3028548086684172934
      // 1cf: lload 1
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: getfield org/rusherhack/client/impl/C_88FB25.ơ Ljava/util/HashMap;
      // 1d5: ldc2_w -3040547234739853701
      // 1d8: lload 1
      // 1d9: pop2
      // 1da: pop2
      // 1db: invokevirtual java/util/HashMap.values ()Ljava/util/Collection;
      // 1de: ldc2_w -3044108836009752092
      // 1e1: lload 1
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 1e9: dup
      // 1ea: astore 4
      // 1ec: ldc2_w -3029872910157104349
      // 1ef: lload 1
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1f7: ifeq 22b
      // 1fa: aload 4
      // 1fc: ldc2_w -3030885685192877645
      // 1ff: lload 1
      // 200: pop2
      // 201: pop2
      // 202: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 207: checkcast org/rusherhack/client/impl/C_C07718
      // 20a: astore 0
      // 20b: iload 3
      // 20c: ifeq 241
      // 20f: aload 4
      // 211: aload 0
      // 212: ldc2_w -3030097755931491557
      // 215: lload 1
      // 216: pop2
      // 217: pop2
      // 218: invokevirtual org/rusherhack/client/impl/C_C07718.sort ()V
      // 21b: goto 1ec
      // 21e: ldc2_w -3028907194580370561
      // 221: lload 1
      // 222: pop2
      // 223: pop2
      // 224: checkcast net/minecraft/class_151
      // 227: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22a: athrow
      // 22b: aload 5
      // 22d: new org/rusherhack/client/impl/C_F69EEA
      // 230: dup
      // 231: bipush 2
      // 232: bipush 1
      // 233: dup
      // 234: pop2
      // 235: invokespecial org/rusherhack/client/impl/C_F69EEA.<init> (I)V
      // 238: ldc2_w -3027090767930847523
      // 23b: lload 1
      // 23c: pop2
      // 23d: pop2
      // 23e: putfield org/rusherhack/client/impl/C_88FB25.ĉ Lorg/rusherhack/client/impl/C_304BA0;
      // 241: return
   }

   public C_88FB25(C_632E92 var1) {
      long var2 = c ^ 13792157093673L;
      super(var1);
      this.ơ = new HashMap<>();
      long var10004 = -4632072558286117937L;
      this.e = null;
      long var10002 = -4633446539850586990L;
      this.ĉ = null;
   }

   @Override
   public void tick() {
      long var1 = c ^ 79681151660132L;
      super.tick();
      long var10001 = 72044506204330975L;
      var10001 = 71406296006374161L;
      this.ĉ.tick();
   }

   @Override
   public void renderElements(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_88FB25.c J
      // 003: ldc2_w 22413033343431
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w 8746761698359326863
      // 00c: lload 6
      // 00e: invokedynamic Ï (JJ)I bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 8
      // 015: aload 0
      // 016: astore 14
      // 018: ldc2_w 8739922895048929163
      // 01b: lload 6
      // 01d: invokedynamic ã (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 022: ldc2_w 8745819067844418853
      // 025: lload 6
      // 027: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: checkcast java/lang/Boolean
      // 02f: ldc2_w 8742672027020035177
      // 032: lload 6
      // 034: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: iload 8
      // 03b: ifeq 07e
      // 03e: ifeq 1be
      // 041: goto 04f
      // 044: ldc2_w 8743206559317612510
      // 047: lload 6
      // 049: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04e: athrow
      // 04f: ldc2_w 8739722770740701660
      // 052: lload 6
      // 054: invokedynamic ã (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 059: ldc2_w 8745819067844418853
      // 05c: lload 6
      // 05e: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: checkcast java/lang/Boolean
      // 066: ldc2_w 8742672027020035177
      // 069: lload 6
      // 06b: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: goto 07e
      // 073: ldc2_w 8743206559317612510
      // 076: lload 6
      // 078: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07d: athrow
      // 07e: ifne 1be
      // 081: aload 14
      // 083: dup
      // 084: ldc2_w 8742856359299823404
      // 087: lload 6
      // 089: invokedynamic p (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08e: fstore 9
      // 090: ldc2_w 8747929122217597209
      // 093: lload 6
      // 095: invokedynamic ã (JJ)Lorg/rusherhack/client/impl/render/C_B3684F; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: ldc2_w 8742061880140704009
      // 09d: lload 6
      // 09f: invokedynamic p (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ldc2_w 8744911837071241502
      // 0a7: lload 6
      // 0a9: invokedynamic C (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: ldc2_w 8743780268105673594
      // 0b1: lload 6
      // 0b3: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: dup
      // 0b9: astore 10
      // 0bb: ldc2_w 8742206347083585410
      // 0be: lload 6
      // 0c0: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ifeq 175
      // 0c8: aload 10
      // 0ca: ldc2_w 8741791963551347986
      // 0cd: lload 6
      // 0cf: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: checkcast org/rusherhack/client/impl/C_C07718
      // 0d7: astore 11
      // 0d9: aload 14
      // 0db: iload 8
      // 0dd: ifeq 1c0
      // 0e0: aload 11
      // 0e2: ldc2_w 8747863383614829165
      // 0e5: lload 6
      // 0e7: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: ifne 10d
      // 0ef: goto 0fd
      // 0f2: ldc2_w 8743206559317612510
      // 0f5: lload 6
      // 0f7: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: athrow
      // 0fd: aload 10
      // 0ff: goto 0bb
      // 102: ldc2_w 8743206559317612510
      // 105: lload 6
      // 107: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10c: athrow
      // 10d: aload 11
      // 10f: dup
      // 110: dup2
      // 111: ldc2_w 8747475133441670218
      // 114: lload 6
      // 116: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: d2f
      // 11c: fload 9
      // 11e: fmul
      // 11f: fstore 12
      // 121: ldc2_w 8747024345655345319
      // 124: lload 6
      // 126: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: d2f
      // 12c: fload 9
      // 12e: fmul
      // 12f: fstore 13
      // 131: ldc2_w 8741554622290758152
      // 134: lload 6
      // 136: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: d2f
      // 13c: fload 9
      // 13e: fmul
      // 13f: fstore 0
      // 140: ldc2_w 8739973358895888416
      // 143: lload 6
      // 145: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: d2f
      // 14b: fload 9
      // 14d: fmul
      // 14e: fstore 15
      // 150: ldc2_w 8747929122217597209
      // 153: lload 6
      // 155: invokedynamic ã (JJ)Lorg/rusherhack/client/impl/render/C_B3684F; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: fload 13
      // 15c: fload 12
      // 15e: dup_x1
      // 15f: fload 0
      // 160: fadd
      // 161: fload 13
      // 163: fload 15
      // 165: fadd
      // 166: ldc2_w 8742711855702483080
      // 169: lload 6
      // 16b: invokedynamic p (Ljava/lang/Object;FFFFJJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 170: aload 10
      // 172: goto 0bb
      // 175: ldc2_w 8747929122217597209
      // 178: lload 6
      // 17a: invokedynamic ã (JJ)Lorg/rusherhack/client/impl/render/C_B3684F; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ldc2_w 8744310990742096205
      // 182: lload 6
      // 184: invokedynamic p (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 189: ldc2_w 8747929122217597209
      // 18c: lload 6
      // 18e: invokedynamic ã (JJ)Lorg/rusherhack/client/impl/render/C_B3684F; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: ldc2_w 8746866351901984136
      // 196: lload 6
      // 198: invokedynamic ã (JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: ldc2_w 8745819067844418853
      // 1a0: lload 6
      // 1a2: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: checkcast java/lang/Integer
      // 1aa: ldc2_w 8746100656021828186
      // 1ad: lload 6
      // 1af: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b4: ldc2_w 8742138723577699620
      // 1b7: lload 6
      // 1b9: invokedynamic p (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: aload 14
      // 1c0: dup
      // 1c1: dup2
      // 1c2: ldc2_w 8745315652388100939
      // 1c5: lload 6
      // 1c7: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: astore 9
      // 1ce: ldc2_w 8746307365380421164
      // 1d1: lload 6
      // 1d3: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d8: astore 10
      // 1da: aload 1
      // 1db: dup
      // 1dc: ldc2_w 8745967281132357879
      // 1df: lload 6
      // 1e1: invokedynamic p (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e6: astore 11
      // 1e8: ldc2_w 8744672709333860339
      // 1eb: lload 6
      // 1ed: invokedynamic p (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: astore 12
      // 1f4: dload 2
      // 1f5: dload 4
      // 1f7: ldc2_w 8747777218770375616
      // 1fa: lload 6
      // 1fc: invokedynamic p (Ljava/lang/Object;DDJJ)Lorg/rusherhack/client/impl/C_C07718; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: ldc2_w 8742814342229293387
      // 204: lload 6
      // 206: invokedynamic ÿ (Ljava/lang/Object;Lorg/rusherhack/client/impl/C_C07718;JJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: aload 9
      // 20d: aload 11
      // 20f: aload 10
      // 211: dup_x2
      // 212: ldc2_w 8740079299187467734
      // 215: lload 6
      // 217: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: ldc2_w 8741898618543297522
      // 21f: lload 6
      // 221: invokedynamic ã (JJ)Lorg/rusherhack/client/impl/Module_704912; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 226: ldc2_w 8744436006478513420
      // 229: lload 6
      // 22b: invokedynamic C (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 230: ldc2_w 8745819067844418853
      // 233: lload 6
      // 235: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: checkcast java/lang/Boolean
      // 23d: ldc2_w 8742672027020035177
      // 240: lload 6
      // 242: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 247: ldc2_w 8740114348806688692
      // 24a: lload 6
      // 24c: invokedynamic p (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 251: aload 14
      // 253: ldc2_w 8744541891477079295
      // 256: lload 6
      // 258: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: ldc2_w 8743780268105673594
      // 260: lload 6
      // 262: invokedynamic p (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 267: astore 13
      // 269: aload 13
      // 26b: ldc2_w 8742206347083585410
      // 26e: lload 6
      // 270: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 275: ifeq 43a
      // 278: aload 13
      // 27a: ldc2_w 8741791963551347986
      // 27d: lload 6
      // 27f: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: checkcast org/rusherhack/client/impl/C_C07718
      // 287: astore 0
      // 288: iload 8
      // 28a: ifeq 446
      // 28d: aload 14
      // 28f: aload 0
      // 290: ldc2_w 8747863383614829165
      // 293: lload 6
      // 295: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29a: iload 8
      // 29c: ifeq 300
      // 29f: goto 2ad
      // 2a2: ldc2_w 8743206559317612510
      // 2a5: lload 6
      // 2a7: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: athrow
      // 2ad: ifne 2ce
      // 2b0: goto 2be
      // 2b3: ldc2_w 8743206559317612510
      // 2b6: lload 6
      // 2b8: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: athrow
      // 2be: aload 13
      // 2c0: goto 26b
      // 2c3: ldc2_w 8743206559317612510
      // 2c6: lload 6
      // 2c8: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cd: athrow
      // 2ce: aload 14
      // 2d0: aload 0
      // 2d1: aload 1
      // 2d2: dload 2
      // 2d3: dload 4
      // 2d5: ldc2_w 8745386490489794471
      // 2d8: lload 6
      // 2da: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2df: ldc2_w 8746654237474427160
      // 2e2: lload 6
      // 2e4: invokedynamic ã (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e9: ldc2_w 8745819067844418853
      // 2ec: lload 6
      // 2ee: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f3: checkcast java/lang/Boolean
      // 2f6: ldc2_w 8742672027020035177
      // 2f9: lload 6
      // 2fb: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 300: iload 8
      // 302: ifeq 321
      // 305: ifeq 269
      // 308: goto 316
      // 30b: ldc2_w 8743206559317612510
      // 30e: lload 6
      // 310: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: athrow
      // 316: aload 0
      // 317: ldc2_w 8745281312859233694
      // 31a: lload 6
      // 31c: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 321: ifeq 269
      // 324: aload 12
      // 326: ldc2_w 8747619573104927729
      // 329: lload 6
      // 32b: invokedynamic p (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 330: aload 12
      // 332: aload 0
      // 333: ldc2_w 8747475133441670218
      // 336: lload 6
      // 338: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33d: d2f
      // 33e: aload 0
      // 33f: ldc2_w 8747024345655345319
      // 342: lload 6
      // 344: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: d2f
      // 34a: ldc2_w 8747238637157888612
      // 34d: lload 6
      // 34f: invokedynamic p (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 354: aload 9
      // 356: dup
      // 357: aload 0
      // 358: dup
      // 359: aload 9
      // 35b: dup_x2
      // 35c: dconst_0
      // 35d: ldc2_w 13.0
      // 360: aload 0
      // 361: ldc2_w 8741554622290758152
      // 364: lload 6
      // 366: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36b: aload 0
      // 36c: ldc2_w 8739973358895888416
      // 36f: lload 6
      // 371: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 376: ldc2_w 12.0
      // 379: dsub
      // 37a: dconst_1
      // 37b: dsub
      // 37c: ldc2_w 8742512657181878716
      // 37f: lload 6
      // 381: invokedynamic p (Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: ldc2_w 8742328467140809388
      // 389: lload 6
      // 38b: invokedynamic p (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: istore 15
      // 392: ldc2_w 8747301328500668347
      // 395: lload 6
      // 397: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_007646; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: astore 10
      // 39e: dconst_0
      // 39f: dup2
      // 3a0: aload 0
      // 3a1: ldc2_w 8741554622290758152
      // 3a4: lload 6
      // 3a6: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ab: aload 10
      // 3ad: ldc2_w 8747740854220977983
      // 3b0: lload 6
      // 3b2: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b7: aload 0
      // 3b8: ldc2_w 8747024345655345319
      // 3bb: lload 6
      // 3bd: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c2: dsub
      // 3c3: iload 15
      // 3c5: ldc2_w 8743280616144460894
      // 3c8: lload 6
      // 3ca: invokedynamic p (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3cf: dconst_0
      // 3d0: aload 10
      // 3d2: ldc2_w 8747740854220977983
      // 3d5: lload 6
      // 3d7: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: aload 10
      // 3de: bipush 2
      // 3df: bipush 3
      // 3e0: ixor
      // 3e1: dup
      // 3e2: dup
      // 3e3: pop2
      // 3e4: ldc2_w 8746366011467725077
      // 3e7: lload 6
      // 3e9: invokedynamic p (Ljava/lang/Object;ZJJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ee: dadd
      // 3ef: aload 0
      // 3f0: ldc2_w 8747024345655345319
      // 3f3: lload 6
      // 3f5: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fa: dsub
      // 3fb: aload 0
      // 3fc: ldc2_w 8741554622290758152
      // 3ff: lload 6
      // 401: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: aload 0
      // 407: ldc2_w 8739973358895888416
      // 40a: lload 6
      // 40c: invokedynamic p (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 411: iload 15
      // 413: ldc2_w 8743280616144460894
      // 416: lload 6
      // 418: invokedynamic p (Ljava/lang/Object;DDDDIJJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41d: ldc2_w 8741948860926770898
      // 420: lload 6
      // 422: invokedynamic p (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 427: aload 12
      // 429: ldc2_w 8741742309654429766
      // 42c: lload 6
      // 42e: invokedynamic p (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 433: pop
      // 434: pop2
      // 435: iload 8
      // 437: ifne 269
      // 43a: aload 9
      // 43c: ldc2_w 8743025971621068634
      // 43f: lload 6
      // 441: invokedynamic p (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 446: return
   }

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_88FB25.c J
      // 003: ldc2_w 44374005373392
      // 006: lxor
      // 007: lstore 6
      // 009: aload 0
      // 00a: astore 11
      // 00c: aload 11
      // 00e: dup
      // 00f: dup_x1
      // 010: aload 1
      // 011: dload 2
      // 012: dload 4
      // 014: invokespecial org/rusherhack/client/impl/C_964CFF.render (Lorg/rusherhack/client/api/render/RenderContext;DD)V
      // 017: ldc2_w -6247998491760112804
      // 01a: lload 6
      // 01c: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: astore 9
      // 023: ldc2_w -6235765793333303749
      // 026: lload 6
      // 028: invokedynamic p (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02d: astore 10
      // 02f: ldc2_w -6235935903504340840
      // 032: lload 6
      // 034: invokedynamic Ï (JJ)I bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 1
      // 03a: ldc2_w -6247498432889327644
      // 03d: lload 6
      // 03f: invokedynamic p (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: astore 0
      // 045: aload 10
      // 047: aload 0
      // 048: ldc2_w -6236652473036327962
      // 04b: lload 6
      // 04d: invokedynamic p (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: aload 0
      // 053: fconst_0
      // 054: dup
      // 055: ldc2_w -6236549748956208525
      // 058: lload 6
      // 05a: invokedynamic p (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: aload 9
      // 061: aload 1
      // 062: ldc2_w -6248508231302080288
      // 065: lload 6
      // 067: invokedynamic p (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: aload 10
      // 06e: ldc2_w -6242618102955657791
      // 071: lload 6
      // 073: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: pop2
      // 079: ldc2_w -6249225777867947035
      // 07c: lload 6
      // 07e: invokedynamic ã (JJ)Lorg/rusherhack/client/impl/Module_704912; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w -6247260081755368165
      // 086: lload 6
      // 088: invokedynamic C (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w -6248647575486624462
      // 090: lload 6
      // 092: invokedynamic p (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: checkcast java/lang/Boolean
      // 09a: ldc2_w -6250141023294335874
      // 09d: lload 6
      // 09f: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ldc2_w -6243075913720979549
      // 0a7: lload 6
      // 0a9: invokedynamic p (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: istore 8
      // 0b0: iload 8
      // 0b2: ifeq 137
      // 0b5: aload 11
      // 0b7: dup
      // 0b8: ldc2_w -6247737075475582357
      // 0bb: lload 6
      // 0bd: invokedynamic C (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_304BA0; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: aload 1
      // 0c3: dload 2
      // 0c4: dload 4
      // 0c6: ldc2_w -6247454242962410618
      // 0c9: lload 6
      // 0cb: invokedynamic p (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d0: ldc2_w -6247737075475582357
      // 0d3: lload 6
      // 0d5: invokedynamic C (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_304BA0; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: ldc2_w -6247337526569733223
      // 0dd: lload 6
      // 0df: invokedynamic p (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: ifne 11f
      // 0e7: goto 0f5
      // 0ea: ldc2_w -6250679403898337335
      // 0ed: lload 6
      // 0ef: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: athrow
      // 0f5: aload 11
      // 0f7: ldc2_w -6247737075475582357
      // 0fa: lload 6
      // 0fc: invokedynamic C (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_304BA0; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: bipush 5
      // 102: bipush 2
      // 103: ishr
      // 104: dup
      // 105: dup
      // 106: pop2
      // 107: ldc2_w -6250267683540425208
      // 10a: lload 6
      // 10c: invokedynamic p (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: goto 11f
      // 114: ldc2_w -6250679403898337335
      // 117: lload 6
      // 119: invokedynamic Ï (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11e: athrow
      // 11f: aload 9
      // 121: ldc2_w -6250349814441365683
      // 124: lload 6
      // 126: invokedynamic p (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: aload 0
      // 12c: ldc2_w -6248792409228750767
      // 12f: lload 6
      // 131: invokedynamic p (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/C_88FB25.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: pop
      // 137: return
   }

   private void э() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_88FB25.c J
      // 003: ldc2_w 116201745333542
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -3624725552101425812
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_964CFF.ж ()I
      // 011: istore 3
      // 012: aload 0
      // 013: astore 6
      // 015: ldc2_w -3623594352039056192
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: invokestatic org/rusherhack/client/api/feature/module/ModuleCategory.getCategories ()Ljava/util/List;
      // 01e: ldc2_w -3622767535450579045
      // 021: lload 1
      // 022: pop2
      // 023: pop2
      // 024: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 029: dup
      // 02a: astore 4
      // 02c: ldc2_w -3624285442617007261
      // 02f: lload 1
      // 030: pop2
      // 031: pop2
      // 032: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 037: ifeq 151
      // 03a: aload 4
      // 03c: ldc2_w -3625282574828240397
      // 03f: lload 1
      // 040: pop2
      // 041: pop2
      // 042: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 047: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 04a: dup
      // 04b: astore 5
      // 04d: ldc2_w -3623280923576300680
      // 050: lload 1
      // 051: pop2
      // 052: pop2
      // 053: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.EXTERNAL Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 056: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 059: ifeq 07c
      // 05c: new org/rusherhack/client/impl/C_8748A1
      // 05f: aload 6
      // 061: dup
      // 062: pop2
      // 063: dup
      // 064: aload 6
      // 066: dup_x2
      // 067: aload 6
      // 069: invokespecial org/rusherhack/client/impl/C_8748A1.<init> (Lorg/rusherhack/client/impl/C_88FB25;Lorg/rusherhack/client/impl/C_88FB25;)V
      // 06c: dup
      // 06d: astore 0
      // 06e: ldc2_w -3622873596560797248
      // 071: lload 1
      // 072: pop2
      // 073: pop2
      // 074: putfield org/rusherhack/client/impl/C_88FB25.e Lorg/rusherhack/client/impl/C_C07718;
      // 077: aload 5
      // 079: goto 098
      // 07c: aload 6
      // 07e: aload 5
      // 080: ldc2_w -3621699014543665309
      // 083: lload 1
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual org/rusherhack/client/api/feature/module/ModuleCategory.getName ()Ljava/lang/String;
      // 089: ldc2_w -3622795736815754562
      // 08c: lload 1
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast java/lang/String
      // 092: invokevirtual org/rusherhack/client/impl/C_964CFF.ǘ (Ljava/lang/String;)Lorg/rusherhack/client/impl/C_C07718;
      // 095: astore 0
      // 096: aload 5
      // 098: ldc2_w -3623567528969845378
      // 09b: lload 1
      // 09c: pop2
      // 09d: pop2
      // 09e: invokevirtual org/rusherhack/client/api/feature/module/ModuleCategory.isDefaultCategory ()Z
      // 0a1: iload 3
      // 0a2: ifne 0ea
      // 0a5: ifne 10d
      // 0a8: goto 0b8
      // 0ab: ldc2_w -3623319863862664385
      // 0ae: lload 1
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: aload 5
      // 0ba: iload 3
      // 0bb: ifne 14b
      // 0be: goto 0ce
      // 0c1: ldc2_w -3623319863862664385
      // 0c4: lload 1
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: checkcast net/minecraft/class_151
      // 0ca: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cd: athrow
      // 0ce: ldc2_w -3623280923576300680
      // 0d1: lload 1
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.EXTERNAL Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 0d7: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 0da: goto 0ea
      // 0dd: ldc2_w -3623319863862664385
      // 0e0: lload 1
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast net/minecraft/class_151
      // 0e6: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e9: athrow
      // 0ea: ifne 10d
      // 0ed: aload 0
      // 0ee: bipush 5
      // 0ef: bipush 3
      // 0f0: ishr
      // 0f1: bipush 1
      // 0f2: dup
      // 0f3: pop2
      // 0f4: ldc2_w -3637955434327828547
      // 0f7: lload 1
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual org/rusherhack/client/api/ui/panel/PanelBase.setVisible (Z)V
      // 0fd: goto 10d
      // 100: ldc2_w -3623319863862664385
      // 103: lload 1
      // 104: pop2
      // 105: pop2
      // 106: checkcast net/minecraft/class_151
      // 109: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10c: athrow
      // 10d: aload 6
      // 10f: ldc2_w -3623103310859328198
      // 112: lload 1
      // 113: pop2
      // 114: pop2
      // 115: getfield org/rusherhack/client/impl/C_88FB25.ơ Ljava/util/HashMap;
      // 118: aload 5
      // 11a: aload 0
      // 11b: ldc2_w -3625046685571865938
      // 11e: lload 1
      // 11f: pop2
      // 120: pop2
      // 121: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 124: aload 6
      // 126: aload 0
      // 127: ldc2_w -3636955221013880110
      // 12a: lload 1
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast org/rusherhack/client/api/ui/ElementBase
      // 130: invokevirtual org/rusherhack/client/api/ui/panel/PanelHandlerBase.addPanel (Lorg/rusherhack/client/api/ui/ElementBase;)V
      // 133: ldc2_w -3621368711846250387
      // 136: lload 1
      // 137: pop2
      // 138: pop2
      // 139: invokestatic org/rusherhack/client/api/RusherHackAPI.getRegistry ()Lorg/rusherhack/client/api/system/IRusherHackRegistry;
      // 13c: aload 0
      // 13d: ldc2_w -3637868898429918043
      // 140: lload 1
      // 141: pop2
      // 142: pop2
      // 143: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 146: invokeinterface org/rusherhack/client/api/system/IRusherHackRegistry.register (Lorg/rusherhack/core/interfaces/IReferenceable;)V 2
      // 14b: pop
      // 14c: aload 4
      // 14e: goto 02c
      // 151: return
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_88FB25.c J
      // 03: ldc2_w 18962654013922
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2790058921474746198
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/impl/C_964CFF.Ǧ ()I
      // 13: istore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: ldc2_w -2775997067994135975
      // 20: lload 6
      // 22: pop2
      // 23: pop2
      // 24: getfield org/rusherhack/client/impl/C_88FB25.ĉ Lorg/rusherhack/client/impl/C_304BA0;
      // 27: dload 1
      // 28: dload 3
      // 29: iload 0
      // 2a: ldc2_w -2775579957171389941
      // 2d: lload 6
      // 2f: pop2
      // 30: pop2
      // 31: invokevirtual org/rusherhack/client/impl/C_304BA0.mouseClicked (DDI)Z
      // 34: iload 8
      // 36: ifeq 75
      // 39: ifeq 6d
      // 3c: goto 4d
      // 3f: ldc2_w -2777848680829913093
      // 42: lload 6
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: bipush 2
      // 4e: bipush 3
      // 4f: ixor
      // 50: aload 5
      // 52: ldc2_w -1.0
      // 55: dup2
      // 56: iload 0
      // 57: invokespecial org/rusherhack/client/impl/C_964CFF.mouseClicked (DDI)Z
      // 5a: pop
      // 5b: bipush 1
      // 5c: dup
      // 5d: pop2
      // 5e: ireturn
      // 5f: ldc2_w -2777848680829913093
      // 62: lload 6
      // 64: pop2
      // 65: pop2
      // 66: checkcast net/minecraft/class_151
      // 69: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6c: athrow
      // 6d: aload 5
      // 6f: dload 1
      // 70: dload 3
      // 71: iload 0
      // 72: invokespecial org/rusherhack/client/impl/C_964CFF.mouseClicked (DDI)Z
      // 75: ireturn
   }

   public void У(C_304BA0 var1) {
      long var2 = c ^ 28782299958824L;
      long var10002 = -4705234333610449517L;
      this.ĉ = var1;
   }

   @Override
   public boolean charTyped(char var1) {
      long var2 = c ^ 23039893795829L;
      long var10000 = 238899661857374909L;
      int var4 = C_964CFF.Ǧ();
      boolean var7;
      boolean var8 = var7 = super.charTyped(var1);

      try {
         if (var4 == 0) {
            return var8;
         }

         if (var8) {
            return var7;
         }
      } catch (class_151 var6) {
         long var10001 = 244351739777953260L;
         throw a(var6);
      }

      long var9 = 247320385614370894L;
      long var10002 = 250499695621656106L;
      return this.ĉ.charTyped(var1);
   }

   @Override
   public void setDefaultPositions() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_88FB25.c J
      // 003: ldc2_w 35372850099097
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 4831565065584702419
      // 00e: lload 1
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_964CFF.ж ()I
      // 014: ldc2_w 4841989062945566407
      // 017: lload 1
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: ldc2_w 4844201213141446437
      // 020: lload 1
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 026: ldc2_w 4843985051629756571
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: invokevirtual net/minecraft/class_1041.method_4506 ()I
      // 02f: i2f
      // 030: ldc_w 1080.0
      // 033: fdiv
      // 034: fstore 0
      // 035: istore 3
      // 036: ldc2_w 4841989062945566407
      // 039: lload 1
      // 03a: pop2
      // 03b: pop2
      // 03c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 03f: ldc2_w 4844201213141446437
      // 042: lload 1
      // 043: pop2
      // 044: pop2
      // 045: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 048: ldc2_w 4827976108367034601
      // 04b: lload 1
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual net/minecraft/class_1041.method_4489 ()I
      // 051: i2f
      // 052: fconst_2
      // 053: fload 0
      // 054: fmul
      // 055: fdiv
      // 056: f2i
      // 057: istore 0
      // 058: sipush 24355
      // 05b: ldc2_w 8000877493190867536
      // 05e: lload 1
      // 05f: lxor
      // 060: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_88FB25.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: bipush 1
      // 066: dup
      // 067: pop2
      // 068: anewarray 199
      // 06b: bipush 1
      // 06c: dup
      // 06d: pop2
      // 06e: dup
      // 06f: bipush 5
      // 070: bipush 3
      // 071: ishr
      // 072: bipush 1
      // 073: dup
      // 074: pop2
      // 075: ldc2_w 4830052157862276752
      // 078: lload 1
      // 079: pop2
      // 07a: pop2
      // 07b: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CHAT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 07e: aastore
      // 07f: dup
      // 080: bipush 5
      // 081: bipush 2
      // 082: ishr
      // 083: dup
      // 084: dup
      // 085: pop2
      // 086: ldc2_w 4833539342792058744
      // 089: lload 1
      // 08a: pop2
      // 08b: pop2
      // 08c: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.COMBAT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 08f: aastore
      // 090: dup
      // 091: bipush 2
      // 092: bipush 1
      // 093: dup
      // 094: pop2
      // 095: ldc2_w 4828294444381857074
      // 098: lload 1
      // 099: pop2
      // 09a: pop2
      // 09b: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.MISC Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 09e: aastore
      // 09f: dup
      // 0a0: bipush 3
      // 0a1: bipush 1
      // 0a2: dup
      // 0a3: pop2
      // 0a4: ldc2_w 4828041941571405642
      // 0a7: lload 1
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.MOVEMENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 0ad: aastore
      // 0ae: dup
      // 0af: bipush 4
      // 0b0: bipush 1
      // 0b1: dup
      // 0b2: pop2
      // 0b3: ldc2_w 4830964696369727563
      // 0b6: lload 1
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.PLAYER Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 0bc: aastore
      // 0bd: dup
      // 0be: bipush 5
      // 0bf: bipush 1
      // 0c0: dup
      // 0c1: pop2
      // 0c2: ldc2_w 4845827700358823238
      // 0c5: lload 1
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.RENDER Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 0cb: aastore
      // 0cc: dup
      // 0cd: sipush 18035
      // 0d0: ldc2_w 3661809098378093315
      // 0d3: lload 1
      // 0d4: lxor
      // 0d5: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_88FB25.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0da: bipush 1
      // 0db: dup
      // 0dc: pop2
      // 0dd: ldc2_w 4845277328211113695
      // 0e0: lload 1
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.WORLD Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 0e6: aastore
      // 0e7: dup
      // 0e8: sipush 13993
      // 0eb: ldc2_w 1606261936029586392
      // 0ee: lload 1
      // 0ef: lxor
      // 0f0: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_88FB25.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: bipush 1
      // 0f6: dup
      // 0f7: pop2
      // 0f8: ldc2_w 4845781722799746714
      // 0fb: lload 1
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CLIENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 101: aastore
      // 102: dup
      // 103: astore 5
      // 105: arraylength
      // 106: sipush 1083
      // 109: ldc2_w 5237612813742661961
      // 10c: lload 1
      // 10d: lxor
      // 10e: invokedynamic s (IJ)I bsm=org/rusherhack/client/impl/C_88FB25.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: bipush 1
      // 114: dup
      // 115: pop2
      // 116: imul
      // 117: i2f
      // 118: ldc2_w 4844123717867996254
      // 11b: lload 1
      // 11c: pop2
      // 11d: pop2
      // 11e: getstatic org/rusherhack/client/impl/Module_653C6C.Ĺ Lorg/rusherhack/core/setting/NumberSetting;
      // 121: ldc2_w 4828228594179925883
      // 124: lload 1
      // 125: pop2
      // 126: pop2
      // 127: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 12a: checkcast java/lang/Float
      // 12d: ldc2_w 4844630187845653277
      // 130: lload 1
      // 131: pop2
      // 132: pop2
      // 133: invokevirtual java/lang/Float.floatValue ()F
      // 136: fmul
      // 137: f2d
      // 138: dstore 6
      // 13a: dconst_0
      // 13b: iload 0
      // 13c: i2d
      // 13d: dload 6
      // 13f: dsub
      // 140: ldc2_w 2.0
      // 143: ddiv
      // 144: ldc2_w 4843935001300858420
      // 147: lload 1
      // 148: pop2
      // 149: pop2
      // 14a: invokestatic java/lang/Math.max (DD)D
      // 14d: dstore 6
      // 14f: ldc2_w 50.0
      // 152: dstore 8
      // 154: aload 5
      // 156: dup
      // 157: astore 0
      // 158: arraylength
      // 159: istore 10
      // 15b: bipush 2
      // 15c: bipush 5
      // 15d: iand
      // 15e: bipush 1
      // 15f: dup
      // 160: pop2
      // 161: dup
      // 162: istore 11
      // 164: iload 10
      // 166: if_icmpge 1d8
      // 169: aload 0
      // 16a: iload 11
      // 16c: aaload
      // 16d: astore 5
      // 16f: aload 4
      // 171: ldc2_w 4829951414545066885
      // 174: lload 1
      // 175: pop2
      // 176: pop2
      // 177: getfield org/rusherhack/client/impl/C_88FB25.ơ Ljava/util/HashMap;
      // 17a: aload 5
      // 17c: ldc2_w 4829324256015727871
      // 17f: lload 1
      // 180: pop2
      // 181: pop2
      // 182: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 185: checkcast org/rusherhack/client/impl/C_C07718
      // 188: iload 3
      // 189: ifne 1f8
      // 18c: astore 12
      // 18e: dload 6
      // 190: bipush 5
      // 191: bipush 2
      // 192: ishr
      // 193: aload 12
      // 195: dup_x1
      // 196: bipush 2
      // 197: bipush 3
      // 198: ixor
      // 199: dload 8
      // 19b: aload 12
      // 19d: dup_x2
      // 19e: dload 6
      // 1a0: ldc2_w 4845500466503239875
      // 1a3: lload 1
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: invokevirtual org/rusherhack/client/api/ui/ElementBase.setX (D)V
      // 1a9: ldc2_w 4830494594927015055
      // 1ac: lload 1
      // 1ad: pop2
      // 1ae: pop2
      // 1af: invokevirtual org/rusherhack/client/api/ui/ElementBase.setY (D)V
      // 1b2: bipush 1
      // 1b3: dup
      // 1b4: pop2
      // 1b5: ldc2_w 4828731592785952339
      // 1b8: lload 1
      // 1b9: pop2
      // 1ba: pop2
      // 1bb: invokevirtual org/rusherhack/client/impl/C_C07718.ǆ (Z)V
      // 1be: bipush 1
      // 1bf: dup
      // 1c0: pop2
      // 1c1: ldc2_w 4844794896338032898
      // 1c4: lload 1
      // 1c5: pop2
      // 1c6: pop2
      // 1c7: invokevirtual org/rusherhack/client/api/ui/panel/PanelBase.setVisible (Z)V
      // 1ca: iinc 11 1
      // 1cd: ldc2_w 95.0
      // 1d0: dadd
      // 1d1: dstore 6
      // 1d3: iload 11
      // 1d5: goto 164
      // 1d8: aload 4
      // 1da: ldc2_w 4829951414545066885
      // 1dd: lload 1
      // 1de: pop2
      // 1df: pop2
      // 1e0: getfield org/rusherhack/client/impl/C_88FB25.ơ Ljava/util/HashMap;
      // 1e3: ldc2_w 4845781722799746714
      // 1e6: lload 1
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CLIENT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 1ec: ldc2_w 4829324256015727871
      // 1ef: lload 1
      // 1f0: pop2
      // 1f1: pop2
      // 1f2: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 1f5: checkcast org/rusherhack/client/impl/C_C07718
      // 1f8: astore 0
      // 1f9: dload 6
      // 1fb: dstore 10
      // 1fd: aload 4
      // 1ff: aload 0
      // 200: ldc2_w 4845195925233416953
      // 203: lload 1
      // 204: pop2
      // 205: pop2
      // 206: invokevirtual org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 209: aload 0
      // 20a: ldc2_w 4833676588112659070
      // 20d: lload 1
      // 20e: pop2
      // 20f: pop2
      // 210: invokevirtual org/rusherhack/client/impl/C_C07718.getHeight ()D
      // 213: dadd
      // 214: ldc2_w 3.0
      // 217: dadd
      // 218: dstore 8
      // 21a: ldc2_w 4829951414545066885
      // 21d: lload 1
      // 21e: pop2
      // 21f: pop2
      // 220: getfield org/rusherhack/client/impl/C_88FB25.ơ Ljava/util/HashMap;
      // 223: ldc2_w 4829845391167769279
      // 226: lload 1
      // 227: pop2
      // 228: pop2
      // 229: invokevirtual java/util/HashMap.entrySet ()Ljava/util/Set;
      // 22c: ldc2_w 4831632776278793487
      // 22f: lload 1
      // 230: pop2
      // 231: pop2
      // 232: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 237: dup
      // 238: astore 5
      // 23a: ldc2_w 4831441091798183388
      // 23d: lload 1
      // 23e: pop2
      // 23f: pop2
      // 240: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 245: ifeq 32f
      // 248: aload 5
      // 24a: ldc2_w 4832117415722192716
      // 24d: lload 1
      // 24e: pop2
      // 24f: pop2
      // 250: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 255: checkcast java/util/Map$Entry
      // 258: dup
      // 259: astore 12
      // 25b: ldc2_w 4845522760100409434
      // 25e: lload 1
      // 25f: pop2
      // 260: pop2
      // 261: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 266: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 269: ldc2_w 4830613091562965953
      // 26c: lload 1
      // 26d: pop2
      // 26e: pop2
      // 26f: invokevirtual org/rusherhack/client/api/feature/module/ModuleCategory.isDefaultCategory ()Z
      // 272: iload 3
      // 273: ifne 2dc
      // 276: ifeq 29b
      // 279: goto 289
      // 27c: ldc2_w 4830154870180015488
      // 27f: lload 1
      // 280: pop2
      // 281: pop2
      // 282: checkcast net/minecraft/class_151
      // 285: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 288: athrow
      // 289: aload 5
      // 28b: goto 23a
      // 28e: ldc2_w 4830154870180015488
      // 291: lload 1
      // 292: pop2
      // 293: pop2
      // 294: checkcast net/minecraft/class_151
      // 297: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 29a: athrow
      // 29b: aload 12
      // 29d: ldc2_w 4832003077427799695
      // 2a0: lload 1
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 2a8: checkcast org/rusherhack/client/impl/C_C07718
      // 2ab: astore 0
      // 2ac: iload 3
      // 2ad: ifne 32a
      // 2b0: aload 12
      // 2b2: ldc2_w 4845522760100409434
      // 2b5: lload 1
      // 2b6: pop2
      // 2b7: pop2
      // 2b8: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 2bd: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 2c0: ldc2_w 4830335686121063879
      // 2c3: lload 1
      // 2c4: pop2
      // 2c5: pop2
      // 2c6: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.EXTERNAL Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 2c9: invokevirtual java/lang/Object.equals (Ljava/lang/Object;)Z
      // 2cc: goto 2dc
      // 2cf: ldc2_w 4830154870180015488
      // 2d2: lload 1
      // 2d3: pop2
      // 2d4: pop2
      // 2d5: checkcast net/minecraft/class_151
      // 2d8: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2db: athrow
      // 2dc: ifeq 2ff
      // 2df: aload 0
      // 2e0: bipush 3
      // 2e1: bipush 1
      // 2e2: ishr
      // 2e3: dup
      // 2e4: dup
      // 2e5: pop2
      // 2e6: ldc2_w 4828731592785952339
      // 2e9: lload 1
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: invokevirtual org/rusherhack/client/impl/C_C07718.ǆ (Z)V
      // 2ef: goto 2ff
      // 2f2: ldc2_w 4830154870180015488
      // 2f5: lload 1
      // 2f6: pop2
      // 2f7: pop2
      // 2f8: checkcast net/minecraft/class_151
      // 2fb: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2fe: athrow
      // 2ff: aload 0
      // 300: dload 8
      // 302: aload 0
      // 303: dload 10
      // 305: ldc2_w 4845500466503239875
      // 308: lload 1
      // 309: pop2
      // 30a: pop2
      // 30b: invokevirtual org/rusherhack/client/api/ui/ElementBase.setX (D)V
      // 30e: ldc2_w 4830494594927015055
      // 311: lload 1
      // 312: pop2
      // 313: pop2
      // 314: invokevirtual org/rusherhack/client/api/ui/ElementBase.setY (D)V
      // 317: dload 8
      // 319: aload 0
      // 31a: ldc2_w 4833676588112659070
      // 31d: lload 1
      // 31e: pop2
      // 31f: pop2
      // 320: invokevirtual org/rusherhack/client/impl/C_C07718.getHeight ()D
      // 323: ldc2_w 3.0
      // 326: dadd
      // 327: dadd
      // 328: dstore 8
      // 32a: aload 5
      // 32c: goto 23a
      // 32f: aload 4
      // 331: bipush 2
      // 332: bipush 3
      // 333: ixor
      // 334: dup
      // 335: dup
      // 336: pop2
      // 337: ldc2_w 4829771193895629974
      // 33a: lload 1
      // 33b: pop2
      // 33c: pop2
      // 33d: putfield org/rusherhack/client/api/ui/ElementHandlerBase.positionsInitialized Z
      // 340: ldc2_w 4829170564770492483
      // 343: lload 1
      // 344: pop2
      // 345: pop2
      // 346: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 349: ifne 369
      // 34c: iinc 3 1
      // 34f: iload 3
      // 350: ldc2_w 4833853588702161156
      // 353: lload 1
      // 354: pop2
      // 355: pop2
      // 356: invokestatic org/rusherhack/client/impl/C_964CFF.Ū (I)V
      // 359: goto 369
      // 35c: ldc2_w 4830154870180015488
      // 35f: lload 1
      // 360: pop2
      // 361: pop2
      // 362: checkcast net/minecraft/class_151
      // 365: invokestatic org/rusherhack/client/impl/C_88FB25.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 368: athrow
      // 369: return
   }

   @Override
   public boolean consumeMouseClick(double var1, double var3, int var5) {
      return super.consumeMouseClick(var1, var3, var5);
   }

   static {
      f();
      long var0 = c ^ 102818879564975L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var8 = new long[4];
      int var5 = 0;
      String var6 = "m¯¥Ay8Ì\u008fjÒµ]zïÚâ";
      int var7 = "m¯¥Ay8Ì\u008fjÒµ]zïÚâ".length();
      byte var4 = 0;

      label23:
      while (true) {
         int var10001 = var4;
         var4 += 8;
         byte[] var9 = var6.substring(var10001, var4).getBytes("ISO-8859-1");
         long[] var14 = var8;
         var10001 = var5++;
         long var17 = ((long)var9[0] & 255L) << 56
            | ((long)var9[1] & 255L) << 48
            | ((long)var9[2] & 255L) << 40
            | ((long)var9[3] & 255L) << 32
            | ((long)var9[4] & 255L) << 24
            | ((long)var9[5] & 255L) << 16
            | ((long)var9[6] & 255L) << 8
            | (long)var9[7] & 255L;
         byte var19 = -1;

         while (true) {
            long var10 = var17;
            byte[] var12 = var2.doFinal(
               new byte[]{
                  (byte)((int)(var10 >>> 56)),
                  (byte)((int)(var10 >>> 48)),
                  (byte)((int)(var10 >>> 40)),
                  (byte)((int)(var10 >>> 32)),
                  (byte)((int)(var10 >>> 24)),
                  (byte)((int)(var10 >>> 16)),
                  (byte)((int)(var10 >>> 8)),
                  (byte)((int)var10)
               }
            );
            long var21 = ((long)var12[0] & 255L) << 56
               | ((long)var12[1] & 255L) << 48
               | ((long)var12[2] & 255L) << 40
               | ((long)var12[3] & 255L) << 32
               | ((long)var12[4] & 255L) << 24
               | ((long)var12[5] & 255L) << 16
               | ((long)var12[6] & 255L) << 8
               | (long)var12[7] & 255L;
            switch (var19) {
               case 0:
                  var14[var10001] = var21;
                  if (var4 >= var7) {
                     j = var8;
                     k = new Integer[4];
                     return;
                  }
                  break;
               default:
                  var14[var10001] = var21;
                  if (var4 < var7) {
                     continue label23;
                  }

                  var6 = "R®´_ÀCªK \f\u000bË\u0005#P\u009a";
                  var7 = "R®´_ÀCªK \f\u000bË\u0005#P\u009a".length();
                  var4 = 0;
            }

            byte var16 = var4;
            var4 += 8;
            var9 = var6.substring(var16, var4).getBytes("ISO-8859-1");
            var14 = var8;
            var10001 = var5++;
            var17 = ((long)var9[0] & 255L) << 56
               | ((long)var9[1] & 255L) << 48
               | ((long)var9[2] & 255L) << 40
               | ((long)var9[3] & 255L) << 32
               | ((long)var9[4] & 255L) << 24
               | ((long)var9[5] & 255L) << 16
               | ((long)var9[6] & 255L) << 8
               | (long)var9[7] & 255L;
            var19 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9834;
      if (k[var3] == null) {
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
         long var5 = j[var3];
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
         Object[] var9 = (Object[])l.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_88FB25", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         k[var3] = var15;
      }

      return k[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_88FB25" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int u(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (t[var4] != null) {
         return var4;
      } else {
         Object var5 = s[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 57;
               case 1 -> 3;
               case 2 -> 18;
               case 3 -> 21;
               case 4 -> 4;
               case 5 -> 29;
               case 6 -> 25;
               case 7 -> 37;
               case 8 -> 51;
               case 9 -> 48;
               case 10 -> 60;
               case 11 -> 58;
               case 12 -> 22;
               case 13 -> 27;
               case 14 -> 44;
               case 15 -> 59;
               case 16 -> 39;
               case 17 -> 20;
               case 18 -> 47;
               case 19 -> 40;
               case 20 -> 11;
               case 21 -> 30;
               case 22 -> 8;
               case 23 -> 2;
               case 24 -> 10;
               case 25 -> 28;
               case 26 -> 7;
               case 27 -> 23;
               case 28 -> 32;
               case 29 -> 16;
               case 30 -> 52;
               case 31 -> 54;
               case 32 -> 53;
               case 33 -> 38;
               case 34 -> 9;
               case 35 -> 43;
               case 36 -> 62;
               case 37 -> 50;
               case 38 -> 46;
               case 39 -> 17;
               case 40 -> 33;
               case 41 -> 42;
               case 42 -> 45;
               case 43 -> 14;
               case 44 -> 55;
               case 45 -> 24;
               case 46 -> 26;
               case 47 -> 6;
               case 48 -> 41;
               case 49 -> 0;
               case 50 -> 5;
               case 51 -> 12;
               case 52 -> 31;
               case 53 -> 34;
               case 54 -> 36;
               case 55 -> 19;
               case 56 -> 13;
               case 57 -> 63;
               case 58 -> 1;
               case 59 -> 35;
               case 60 -> 61;
               case 61 -> 49;
               case 62 -> 56;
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

            t[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void f() {
      s[0] = "\u001b\u0012r\u001eJC\u0007\bpBPW\u0017\u000b;ST_\u0011\u000ea\u001eQ[\u0004\f;þ";
      s[1] = "9\u0010\u0005+o\f9\u0010\u0012wc\u0003#[\u0012ic\u0016$*@03";
      s[2] = "\u007f@j';DcZh{!PsY#j%Xu\\y' \\`^#҃";
      s[3] = "D\u0007\bEJ\u0002X\u001d\n\u0019P\u0016H\u001eA\bT\u001eN\u001b\u001bEQ\u001a[\u0019A\u009b";
      s[4] = "\u0013o3\u0019\u000b{\u000fu1E\u0011o\u001fvzT\u0015g\u0019s \u0019\u0010c\fqzӅ";
      s[5] = int.class;
      t[5] = "java/lang/Integer";
      s[6] = boolean.class;
      t[6] = "java/lang/Boolean";
      s[7] = "F\u001a\u001c2e#Z\u0000\u001en\u007f7J\u0003U\u007f{?L\u0006\u000f2v&@F\u000eu9&H\u0006\u001ep9\u0006H\u0006\u001epU7Z\r";
      s[8] = void.class;
      t[8] = "java/lang/Void";
      s[9] = "\"-|KA\u001a>7~\u0017[\u000e.45\u0006_\u0006(1oKR\u001f$qh\u001c@\u001b(25,a\u001a>7~\u0017{\u000e.4I\u0000T\u0006>+i\u001c";
      s[10] = "`ba244|xcn. l{(\u007f)3j>or2$}vg\u007f#2!YTy $}uh\u007f# m|c";
      s[11] = "%{;B[n9a9\u001eAz)br\u000fEr/g(BHk#'\u000e\u0019Zs/{\u0014\rJp\u000bY\u0015";
      s[12] = "n\u0004\b\u0010V\u0018p\f\u0012_1\u0019a\u0017\u001f\u0005\u0017\u001f";
      s[13] = "$jrp\t\u0001/ec?h\u000f$nge";
      s[14] = "0!4\u0003&k;.%L[s(),\u0005";
      s[15] = "L{\u000fTIGPa\r\bSS@bF\u0019W[Fg\u001cTZBJ'\u000e\u001fZFV{\rTV]G|\u0004\u001f\u0015\u007fLm\u001d\u0016^qB}\r\u001dT@Z";
      s[16] = "LM\"S\u0006\nPW \u000f\u001c\u001e@Tk\u001e\u0018\u0016FQ1S\u0015\u000fJ\u00110\u0014Z\u000fBQ \u0011Z/BQ \u0011<\u001eM[)\u0018\u0006=BL ";
      s[17] = "P@y[.8LZ{\u00074,\\Y0\u00160$Z\\j[==V\u001ck\u001cr\bSWs\u001029}Sm\u0010";
      s[18] = "\u00155h#'C\u000b=rlE_\f ";
      s[19] = "aXw7vz\u007fPmx\u0010nxQL7(";
      s[20] = "#jO\\l%?pM\u0000v1/s\u0006\u0011q\")6[\u0017j$%vO\\M58lA\u001cy";
      s[21] = "y_>%\u0013jeE<y\t~uFwh\rvsC-%\brfAwʊ";
      s[22] = "1`=1~N-z?mdZ=yt|`R;|.1mK7<<zmO+`?1aT:g6z\"r\u0013}>j`^";
      s[23] = "w)2UAX|&#\u001a-[r$!U\u0001";
      s[24] = "7}A\u0014Z9+gCH@-;d\bYD%=aR\u0014A!(c\bƺ";
      s[25] = "|\u000e\f\b|\u0014`\u0014\u000eTf\u0000p\u0017EEa\u0013vR\u0018Cz\u0015z\u0012\f\bL\u000e|\u0010\u000eG`2v\b\u001fO`\u0006";
      s[26] = "\\9\u0003\u007f03B1\u00190])Z4\u0010}j/Y6";
      s[27] = "\u0011&\u0007w<m\r<\u0005+&y\u001d?N:\"q\u001b:\u0014wБ";
      s[28] = "x-'\u001a\u00006d7%F\u001a\"t4nW\u001d1rq&Q\u00137b-%\u001a;\u0005r>4A\u0000&";
      s[29] = "\u0005\u0003\u000eXE[\u0019\u0019\f\u0004_O\t\u001aG\u0015[G\u000f\u001f\u001dXV^\u0003_\u001c\u001f\u0019^\u000b\u001f\f\u001a\u0019g:\u0010\u0007\u0013[g\u001e\u0014\u0004";
      s[30] = " \u0019oH-\u0018<\u0003m\u00147\f,\u0000&\u00053\u0004*\u0005|H>\u001d&Ez\u00031\t*\u0019&/\r\b!\u000fm\u0014>\u000f#\u000e:\"";
      s[31] = "\u000fnA\u001eAA\u0013tCB[U\u0003w\bS_]\u0005rR\u001eRD\t2TU]P\u0005n\byaQ\u000exCBVFRX";
      s[32] = "v\tB\"s<j\u0013@~i(z\u0010\u000bom |\u0015Q\"h$i\u0017\u000bö";
      s[33] = "HkLe\u0014\u0014Ju\u0005\u0006\u001f\u000fUpSx\u0006IAJ_*\u001d\u0010";
      s[34] = "U\u0006\u0007\f)kU\u0006\u0010P%dOM\u0010N%qH<@\u0011v";
      s[35] = "\\LM7\u0004J@VOk\u001e^PU\u0004z\u001aVVP^7\u0017OZ\u0010X|\u0018[VL\u0004\u007f\u0019QG\u0010c_\u0019QGlOw\u0012ZA[X";
      s[36] = "\u007fuwh\u0014\u000fcou4\u000e\u001bsl>%\n\u0013uidh\u0007\ny)b#\b\u001euu>\u0014\u0003\u0014tbb\u0005\t\u0014dbh2";
      s[37] = double.class;
      t[37] = "java/lang/Double";
      s[38] = float.class;
      t[38] = "java/lang/Float";
      s[39] = "(FE\u007fxP*X\f\u001csK5]Zbj\r!";
      s[40] = "\u000f$\u0013LAl\u0013>\u0011\u0010[x\u0003=Z\u0001_p\u00058\u0000LZt\u0010:ZĿ";
      s[41] = "\u000f@6VwA\u0013Z4\nmU\u0003Y\u007f\u001bi]\u0005\\%VlY\u0010^\u007fԼ";
      s[42] = "I6Lk]\\U,N7GHE/\u0005&C@C*_kFDV(\u00057JGB!Ykɂ";
      s[43] = "bx?-U\u001c~b=qO\bnav`K\u0000hd,-F\u0019d$-j\t,ao5fI\u001dEk6gK\f\u007fH9pB";
      s[44] = "W?hK\u001aMK%j\u0017\u0000Y[&!\u0006\u0004Q]#{K\tHQc}\u0000\u0006\\]?!,;[Q>|\n\u001aYZ!j";
      s[45] = "is2<Y\fb|#s>\u000eww#8\u0005";
      s[46] = "\t[#g\f&\u0015A!;\u00162\u0005Bj*\u0011!\u0003\u00077,\n'\u000fG#g0&\u000bK!;-6\u0012]-'\u0019";
      s[47] = char.class;
      t[47] = "java/lang/Character";
      s[48] = "\u0010}\u000bW V\u0010}\u001c\u000b,Y\n6\u001c\u0015,L\rGNIy\u000e";
      s[49] = ";\u000e\u0004h\tL%\u0006\u001e'jX!K7gSK(";
      s[50] = "h\u00182=@\u001ac\u0017#r#\u0017v\u0011";
      s[51] = "\u007fA$o\u0016\u0010aI> k\u0000a";
      s[52] = "a\u0001*?\u0007 a\u0001=c\u000b/{J=}\u000b:|;m Z";
      s[53] = "\u000fr4\fk\u0013\u0004}%C\u0003\u0013\nr6";
      s[54] = "l\u001eo!R;p\u0004m}H/`\u0007&lL'f\u0002|!A>jBOcO,b\u0000{";
      s[55] = "E1\u001fo{k\u0002iZr\u001aԨ9i\u0000sa8\u0006fX1x";
      s[56] = "\u001cx=E{V[ xX\u001aӟ` \"Ya\u0005_/z\u001bx";
      s[57] = "\u0012^p7w\u000e\u0005\u0019u0N#<gV\u0001\u0012h\u0012^p7w\u000e\u0005\u0019u0";
      s[58] = "]\u001bg_pL\\\u001bc\u0013\u0017\u001aT\u0005>H\u0017\u0016\\\u0016'\u0013*O\u0002Z8.p\f\u0002\u0018$\u0013l\u000fB\u0001_\u0013r\t\u0006\u0011!S+\u0010Hj";
      s[59] = "\t\u001a}g)tXBabV'^\u0003A77'S\u0003\u0001\"/7IA8%,pQ\u007f";
      s[60] = "6\"VJtUm'FE\u0011ĉ\f O\u0017aTfjEP|k1~M\u0010j\u0015q'T^\u0011";
      s[61] = "P*[X\u0016]L)\u001bAm\u001bZ*,G\u0003\tJ2\u001cq\r\t[1\u001fq\u0011\tK;`\u0016]\u0018\rn\u001d\u001a\u0006\u0003LV]O\u0014_L(\u001d\u0016\r\u00117";
      s[62] = "Chq/\u0007\u0014Ibn~kF\u0018ovN\u001aU\u0015j\fm\u000eGBo7k\u0007\u0015\u001d\u00060\"\u0013\u0017@{<y\bVx";
      s[63] = "fby\u0014(L0ih\u0017\u0013GnnhQ\u0013\u0011oz>PmQ6cp+";
      s[64] = "9xE3dP<!Ll\u0006ʊEgEloP:cF.x/<~\u00155yP8}W\"\u0006V%.L#yR&l[\\\u007fOuwZ#{L7`%acVze[!:O4\u001e";
      s[65] = "\n\u0012\u0010\u0001 `\bF\u0015\u0012Ro\u0002J\t\u001c;c;D\t\f?\u0005Y\u001d\u0015KjxUF\u000e\nR";
      s[66] = "`\n]H\u0003\f;\u000fMGf]7OdF\u000fV73FMV[%LBN\u0014LZ";
      s[67] = ",/v>.dw*f1Kɐ\u0016,q'v%*});s";
      s[68] = "^Y\u000e%\u0019<_Y\ni~m\\D6i\u001by\u0005SH)B`K(";
      s[69] = "\fk\u001dJSs\u001b,\u0018MjM!^ x0\u0015\fk\u001dJSs\u001b,\u0018M";
      s[70] = "\u000f,^M\u0011@\u0005&A\u001c}\u001aY3\u007f\u0001\u0005\u0014XB\u0018\u000bE\t\u000b(R\u0001\u0002\u00144yXH\rF^3R\u000f\u0010y\u000f9\u001b\u0000B\u0013E3\\\u001d}E\u0004:\u0019H\u0000I_!Xp";
      s[71] = "s*\u007f.\u001f\ty `\u007fsӛHx2kI\b5tip\b0u!{,\bN5xbbs";
      s[72] = "(ih2^5)il~9e6q/\u0019Tb0q6,]dL`)<C7ug*{[\t4a/9\u000703bh!9q5g*}\u0000v6 2CAp3bnzFstzPxB1<':2Hv!\u0018m&@67f-\u007fYxL";
      s[73] = "\u001bb)\u0001mg[&\u007ff4\u001a\u0019g|\u00167\u007fKdf]]#\u001a9h\f8q\u0019##f";
      s[74] = "I\u000bfF69^LcA\u000f\u0012p+GcI\u0016dwcEc \u0019\u0011t\u0002f'";
      s[75] = "W\"\u0005K\bO\u0006*U\u0016iʪ80[\f\u0012\b\u0007?\u0003N\u000b";
      s[76] = "\u0007\u00031+Y<\u0004\u000fq&=(\u0000\r^ME*\u0012\u000b1tB)U\u0013\u000fpX*R\nq0\u00013\u001cq";
      s[77] = "`\n\u001b\u001d\u00064wM\u001e\u001a?=d\n<\u000bC?f\u0011\r\u0003R)\t\u001d\u0012\\Gld\u0010\u001b\u0001\u0006R";
      s[78] = "\u001f7p1F/\bpu6\u007f(\r\u0007q \u00164\u00127W'\u0003$\u0019,f?\u007fuF3&v\u0002y\u001d(gN";
      s[79] = "?\\\u0005r&2!\u000f\u001coK΅]\u000eJh. \"\u0010\u0019q3";
      s[80] = "\b#y\u0007h`^(h\u0004Sx\u0019>\u0001\t?|U `T>c[B0T/1\u0006#mU0?dsmDbb\u0005.l[l\u0000";
      s[81] = "|\u0003%:E,-[9?:\u007f+\u001a\u0006fVl&f!~Ejx_&}\u0002rF";
      s[82] = "C\\h?W\u0012\u0019_o)l\u0004B\u001aO$\u0010\u0006D\u0012\n+R\u001eWYdqQ\u0019Ab";
      s[83] = "`\fgp3uc^e?Nw|I\u0001k*e|5nn2)sT3o-'\u0011";
      s[84] = "\u0005_\u0015\r\u000bD]^B\u00037Ո`W\u001e\u0004X\u0014\f\u000f\u001fSV";
      s[85] = "+(\u0007!j-}+\u0015;\u0005%v&\n\\4/gg\u0014=i.xiv";
      s[86] = ";$Z,S\u0002h9O$2ѶV5Q*L\u001f:kG4C`jkEr\n\u001df0^32";
      s[87] = "Q\u0013{\u00114k^\u001b(C\nyHS\u001aAkzTL;`mq/\u0016$S5zQV}J{\u0001";
      s[88] = "y<\u0012oA4|e\u001b0#շ\u0005a\t8Sto+\u0003\u007fNK8?\u000b?X5xf\u0012q#";
      s[89] = "3\u0001\u0015\n\u0012R6X\u001cUpӴOZ\u0010\u001cOV1\u001aI\u0005\u0001-";
      s[90] = "0zTtJza\"Hq5Ĕ\n$SqEy`nY6XF";
      s[91] = "M#s%?'\u001b a?P)\u0014&D5 5}a2 jq\u0000mi;+I";
      s[92] = "f\u0014*\u0002R\u001bjT7N+\u0015h\u0007-ZW\u0013njgMZ\t{\u00041NH\u0013\u0014";
      s[93] = "h\u0010\u0019/4w3\u0015\t QѷR\u0012\u0000r!v8X\n5<I";
      s[94] = "kTg\"kY:\f{'\u0014\u001e6Kg\u001f)\u0000(\u000e`aiY1@\u001b";
      s[95] = "TcO\u001d\"\t[k\u001cO\u001c\u0018A:\u000e]{\u0019`<\u0005&d\u001aU!K\u001fc\u0019\u00129u^e\u001cPeLYf[H[\r_c\u0019\u0014b\n\\$\u0001*#\fYf]\u0013$\u000f\u001e~c\u0017>\f\u0019g\u001dWg\u0015W\u001c";
      s[96] = "=I\u0006%-C*\u000e\u0003\"\u0014J9I,3qHT\\Q3hA8_\u0005:x%";
      s[97] = "5^r<\n =D)9q36]~1\nK4^--O&9Wpl";
      s[98] = "[\u0011\n\nes\b\f\u001f\u0002\u0004Ҥ6\u0005\bP|/[\b\u0001\r=\u0011";
      s[99] = "=\u0001\u001dg+`}EK\u0000Ě\u001d=PQ=w$7ZNl";
      s[100] = "$\u000bJ+y+uSV.\u0006Ӝ\u001eR\u0006n</c^]u}\u0017";
      s[101] = "Hp!l\u0004v\u0019(=i{Ƅr)m)Ar\u000f%62\u0000JOp$n\u00004\u000f)= {";
      s[102] = "` tn$' d\"\tԤZaz94kf0\"%1\u0014=)e+xi`).t\tl#$e{0k c}Eqm%!!|vnb9\u001fxlme a85t+[";
      s[103] = "\r\u0014k\u0019\u0001\b\u0017\ba\u001e9\u001b\u0003\u0016X\u0011_\u0018\u0003\u0010o\u00069\u0010\u001fRs\u001b\u0005\u0011\u001fV?|";
      s[104] = "-:O\u0002?+6<\u001b\u0016V708J\u0017:\u0005ax\u001aAVi&|ZO<#,;Gp";
      s[105] = "5\u0006F@[R?\fY\u00117\u000ei\u0015@\u0010|\u000fo\u0003X\u0010[kv\u0011D\u0007\tRq\u0012\u0003\u001f7\u0013w\u0017AC\u000e\u0014tPY}\f\u00106\u0018\u0004\u0017F\u001aq\u0005;A\u0007\u00134PFM\\\buh";
      s[106] = "\u001d\u0016yw+o\u0017\u001cf&G*G\u0013gJz3_G\u007f4:jF\t\u0004";
      s[107] = ")7\u001b\u001cW@>p\u001e\u001bnc\u0007\u0015:&#`\u001cK\u001e\u001f\u0002Yy-\tX\u0007^";
      s[108] = "\u001a\u001a\u0006$,M\u001bK\u0005u\u001dI\u001a])|y[\u001a!Fya\u0017\u0015@\u001bx~\u0019w";
      s[109] = "L%/>\u001ew\u0019'-0l&\u001e\"N/\u0003(\b\"n3lw\u0019no.R-\u000f9vB";
      s[110] = "0\u0002\u0003 ,Pm\u0002H\u007f]B-\u0019\u0001.<F,p\u001f+!UjMFumJW";
      s[111] = "Nx\u0010B\fwY?\u0015E5Tf_7=\\mK{E[K*N|";
      s[112] = "v\u001d+M6.-\u0018;BSǀLMrA/t N&H?\u0010vA5\u0015,,'\u0019)\u0010S";
      s[113] = "b./\u000f,Qo'rN\u0012]u&k\u001en[sK!\tcAf%w\nq[\t";
      s[114] = "BMQ98\u0018Z\u001cQ<]\u0002X\tR+<\u001dY\tr1<\u0006^\u001bW6/\u0017Sr\u000fg%@\u0007\u000f\u0003<>\u0001";
      s[115] = "WP1E@QR\u00039B\"E\u0006Q\u0013\u0005OIj_0\u001f\u0012]U\rl\u0007Y,\t^3\u000b\u0012T\u0006Cj\u001d\"";
      s[116] = "\t\n7A\u0014\u000fINa&ƍr^T~\u0019\u001f\u0012\b_o\u001a";
      s[117] = "OM?#n\u0007\u0019F. U\nEP=m\u000e\n_,5b(VZC9\"5\u001a#";
      s[118] = "(>@Ep\u001e?yEBI3\u0001\u000bp: \u0004-=\u0015\\7C(:";
      s[119] = "B*U\u0000\u0014,\u0002n\u0003gIQCp\u0018Z[m\u0012(\u0004_";
      s[120] = "Q7|\u000b\ti\t6+\u00055@4:\u007f\u001eN<\u000b5'\\W";
      s[121] = "\rcb&R\u0016\b:ky0Ěq8g0\u000f\u0012\u000fx>)Ai";
      s[122] = "2}g\u001f\u0019I:g<\u001abM5dK\u0012\u000fG5~z\rbI=&~H\u000fD4{?v";
      s[123] = "\u0010\u0011{W{V\u0011@x\u0006JϦ}\u0016:\u001ep\u0005\u0000\u001aa\u00051=";
      s[124] = "n\u0013A\u001c\to3\u0013\nCxjn\u001aVr\u001e,k\u0013\u0000\u001cD/l\u0005;";
      s[125] = "jZ\"\u0018X9<Q3\u001bc6kGZ\u0016\u000f%7Y;K\u000e:9;kK\u001fhdZ6J\u0000f\u0006";
      s[126] = ",9?nk\u0015&3 ?\u0007ҕ\u0017kr+=\u0014jg)0|,";
      s[127] = "F\u0011mkv\u0003L\u001br:\u001a@\u0010\u0019|;`:\u001a\rj8kGG\r!g\u001aB\u0004\u0000jh#E\u0007GrVbC\u0002\u0005.oe@E\u001d\u0010k\u007fCB\u0004n+&Z\f\u007f";
      s[128] = "u\"KGi\u0002/!LQR\u0010iuON6\u0005oq)L2\\zcVH1\u001em\u001cPUb\u0005lcTV \u0012\u0013f\u0015H7\u0010*z\u0015W5l";
      s[129] = "-iI3U;k+T8\u0012\u0001q<M8MmCk\u000bf\u001a:\u0014!O=Xhm:IiL\u0001";
      s[130] = "\u0010b\u0002_kD\u000e1\u001bB\u0006řr?\u0002]bZ\u0010l\u001fHj;";
      s[131] = "&\u001b\u0004\u0001\rhwC\u0018\u0004rǣ\u001c\u0005\u0012D\u000e%l\u000e\u0005\u0000\u0016T";
      s[132] = "]HZA=2^D\u001aLY2ZF4'!$H@Z\u001e&'\u000fXd";
      s[133] = "D\u0017sp\u00105\u0004S%\u0017ŖHEM>*_t\u0014\u0015\"/ 0\u0006W8)\u00197\u0005\u0010 \u0017X1\u0000R|._2GJB+\u00100E\u0010?'K+\u0004(";
      s[134] = "4VY\u007f9lnU^i\u0002z/\u0013[Hk~(\tK\rd<0\u001a\u0000c>?7\f;";
      s[135] = "iV-?\u0003|3\u001f#)V@>\u000bz-\u0015\u001e9\u000b`)i90_t;\u0016=3\u001dcD";
      s[136] = "Yc q]i\u0002f0~8ɍc\";kBiZ%8,ZW\u001b#=n\u0006n\u001c zv8m\u0006&\u007fk\u0004<^:z\u0014";
      s[137] = "\\j\u007f\u0018\u0005#W};\u0000t§'x~\u001b\u000em\u001e\u007f}\\\u0016S";
      s[138] = "Y'\u0015D|D\\~\u001c\u001b\u001eѬ%=\u0013KqYZ8JB.";
      s[139] = "%2 \u001adv=c \u001f\u0001u#@$\u001dkp5aB\u001es*>i-\u001d\u007fj3\r~Dy.`pr\u001fboX";
      s[140] = ";d})z$ b)=\u00138&fx<\u007f\nw' e\u0013f0\"hdy,:eu[";
      s[141] = "rbT\u001b?}d4\u0010\u0011[zi+.Y\"`ze\u0017^!'b[VX$e>bQ[c}\u0000#W^!!9$T\u00199\u001f";
      s[142] = "n:\u0010V\u001d\\?2@\u000b|ē\u00017A[\u001d];$N\b\u0013";
      s[143] = "`*\u0019+*\u0011h0B.Q\u0013f# +7\u0017nO\u00120o\u001cn \u0011</\u0011\nr\u001d;n\u0001t2D\" z";
      s[144] = "r\u0005\u0006+U\\l\u001bL*k\u0002j\u001bc\"\u000f\u001eag\u00060S\u00133\rL:\u0014\u000e\f";
      s[145] = "ET>Q}\b\u001a\f2^\u0012\nXZ'[n\f^7mLc\u0016KY;Oq\f$";
      s[146] = " SpaZl#\u0001r.'n<\u0016\u000b~V\u0001`\u00064\"E`=\u0007+,'";
      s[147] = "g&e\u0013h!d*%\u001e\f5`(\u000but7r.eLs456[Hi72/%\b0.|T";
      s[148] = "\u000fN+$\u00055\u0004Yo<t*\u0019X\u00135\u0015*\u0014XSdD=N\u001c.h\u001f&\u000f$+!\u000b?J\u001d,\"L't";
      s[149] = "ygu\u000bq/q}.\u000e\n+~~Z\u0005l8Ior\u000eg>~x\u0014\u0005v\u007fay)\u0019u?x\u0002";
      s[150] = " \".~c\\7e+yZ`\u0004\u0018\u000eL\u0000: \".~c\\7e+y";
      s[151] = "oi&\u0005y\u0003x.#\u0002@.BT\u0007<\u001ceoi&\u0005y\u0003x.#\u0002";
      s[152] = "kZ\u0006BBU,\u0002C_#ȇ\u0017\u0002\u0019^X\u0006(\rA\u001cA";
      s[153] = "|$,\u007fFeyw$x$c,5\u0011\"_y+-\"C\u0018(9sw>\u0014s\"2O~Aa~21>\u0018x0I";
      s[154] = "\u0019g\"\u000b-ACqu\u0012A\u0005Jbs\u000b=\u0012]\r-H<\u001cLm+\u000b#\u0002'0w\t~\u0004Yp.\u00100\u007f";
      s[155] = "VI\bx&%\rL\u0018wCǵlK\u0011%3$\u0006\u0001\u001bb.\u001b";
      s[156] = "V+r\u000f\u000b\u0019\u0016o$hѾdPq:W@\u001a\u0010(#\u0019;";
      s[157] = "ncjZ\u0018&);/GyП\u0012$z\f\u00183(7u_\u0016";
      s[158] = "Z.Q\u0013\u001ciMiT\u0014%Pt\by %fO>BUCq\b;E";
      s[159] = "UOe\u0002\u001e\u0005VC%\u000fz\u0005RA\nd\u0002\u0013@Ge]\u0005\u0010\u0007_[";
      s[160] = "\\k.\fHx\u0002}0\u00037{_{\u0007\u001bKy]`6\u00037}Nk3KQj\tn4r";
      s[161] = "\u001cP\u0000}C\u0000\u001aVU9_>@\u00019x\u0004FN\u0015\u0003>F[ER";
      s[162] = "8\u001fQ]Rpn\u0014@^in=\u001aT\u000f\u0012\u00105\u001dJ\u0001\u0006sjEF\u000ei";
   }

   private static Class v(long var0, long var2) {
      Class var5 = null;
      int var4 = u(var0, var2);
      Object var6 = s[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(t[var4]);
            s[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field k(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field l(Class var0, String var1, Class var2) {
      Field var3 = k(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = l(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field w(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = v(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = k(var12, var10, var11);
            if (var13 != null) {
               s[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = l(var14[var15], var10, var11);
                  if (var13 != null) {
                     s[var4] = var13;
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
               var12 = v(953007370328311L, 0L);
            }
         }
      }
   }

   private static Method k(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method l(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = k(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = l(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method x(long var0, long var2) {
      int var4 = u(var0, var2);
      Object var5 = s[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = t[var4];
         int var7 = var6.indexOf(8);
         Class var8 = v(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = v(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = k(var23, var10, var15, var13, var14);
            if (var26 != null) {
               s[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = v(953007370328311L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = l(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     s[var4] = var19;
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
               var23 = v(953007370328311L, 0L);
            }
         }
      }
   }

   private static MethodHandle f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'C' && var8 != 255 && var8 != 227 && var8 != 'y') {
            var11 = x(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'p') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 207) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = w(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'C') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 227) {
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

   private static Object f(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = f(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_88FB25" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
