package org.rusherhack.client.impl;

import java.io.File;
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
import org.rusherhack.client.api.events.player.EventInteract;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.graphic.TextureGraphic;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_7B21D8 extends ToggleableModule {
   private final NumberSetting<Float> ƌ;
   private final NumberSetting<Float> ѐ;
   private final NumberSetting<Integer> Ҍ;
   private int Թ;
   private final Setting_68FECE Ǔ;
   private final BooleanSetting Պ;
   private static final File Ԧ;
   private TextureGraphic î;
   private static final long a = C_D10D50.a(-1814389539304803666L, 3998153050439306776L, MethodHandles.lookup().lookupClass()).a(212697530247452L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[79];
   private static final String[] k = new String[79];

   public Module_7B21D8() {
      long var1 = a ^ 107595410662232L;
      c<"u">(23565, 4757006496031076096L ^ var1);
      c<"u">(20551, 310816836567524171L ^ var1);
      super("Hitmarkers", "Hitmarkers from Call of Duty", e<"i">(-6901186168043573797L, var1));
      String var10010 = e<"Í">(c<"u">(19075, 707595637148842381L ^ var1), -6907053375139064213L, var1);
      int var10011 = d<"u">(23109, 1192148809703093128L ^ var1);
      int var10013 = 1;
      Integer var19 = e<"Í">(var10011, -6899825753430163899L, var1);
      int var10014 = 3 >> 1;
      Integer var10012 = e<"Í">(3 >> 1, -6899825753430163899L, var1);
      var10013 = d<"u">(27738, 474831165421602198L ^ var1);
      boolean var10015 = true;
      this.Ҍ = new NumberSetting<>(var10010, var19, var10012, e<"Í">(var10013, -6899825753430163899L, var1));
      this.ѐ = new NumberSetting<>(
         e<"Í">(c<"u">(21593, 1501947916699789142L ^ var1), -6901713659308920068L, var1),
         e<"Í">(1.0F, -6901049563917871130L, var1),
         e<"Í">(0.5F, -6901049563917871130L, var1),
         e<"Í">(5.0F, -6901049563917871130L, var1)
      );
      String var10008 = e<"Í">(c<"u">(24458, 63700385268722826L ^ var1), -6907053375139064213L, var1);
      int var20 = 4 ^ 5;
      this.Պ = new BooleanSetting(var10008, e<"Í">((boolean)(4 ^ 5), -6900739216023907128L, var1));
      this.ƌ = new NumberSetting<>(
         e<"Í">(c<"u">(4919, 4738676992790601788L ^ var1), -6901713659308920068L, var1),
         e<"Í">(1.0F, -6901049563917871130L, var1),
         e<"Í">(0.0F, -6901049563917871130L, var1),
         e<"Í">(1.0F, -6901049563917871130L, var1)
      );
      Setting_68FECE var10004 = new Setting_68FECE();
      int var10005 = 3 >> 2;
      boolean var10007 = true;
      int var18 = 3 & 5;
      this.Ǔ = e<"w">(var10004, (boolean)var10005, (boolean)(3 & 5), -6900836488063728016L, var1);
      e<"î">(this, null, -6899584855635756975L, var1);
      BooleanSetting var10000 = e<"Ü">(this, -6901422259902832373L, var1);
      int var10003 = 4 ^ 5;
      Setting[] var10001 = new Setting[4 ^ 5];
      int var5 = 1;
      var5 = 3 >> 2;
      int var12 = 1;
      var10001[var5] = e<"Ü">(this, -6900088344394397303L, var1);
      e<"w">(var10000, var10001, -6899964436325850555L, var1);
      int var7 = 1;
      var10001 = new Setting[3];
      var7 = (boolean)1;
      var7 = 3 ^ 3;
      var12 = (boolean)1;
      var10001[var7] = e<"Ü">(this, -6906516973544293656L, var1);
      var12 = 2 ^ 3;
      var10001[2 ^ 3] = e<"Ü">(this, -6906294066516423121L, var1);
      int var15 = 1;
      var10001[2] = e<"Ü">(this, -6899931982061926809L, var1);
      e<"w">(this, var10001, -6901277692070438895L, var1);

      try {
         String var10 = e<"Í">(c<"u">(21244, 2895425459869409781L ^ var1), -6907053375139064213L, var1);
         int var11 = d<"u">(15306, 7191581612439671301L ^ var1);
         boolean var10006 = true;
         var15 = d<"u">(32736, 1807868570090362414L ^ var1);
         var10007 = true;
         e<"î">(this, new TextureGraphic(var10, var11, var15), -6899584855635756975L, var1);
      } catch (Throwable var3) {
         e<"w">(
            e<"w">(this, -6901496385302509350L, var1),
            e<"Í">(c<"u">(6536, 8601542980736264832L ^ var1), -6901713659308920068L, var1),
            -6900905965200548270L,
            var1
         );
      }
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 36014081769495L;
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      e<"î">(this, var10001, -4366213661107694259L, var1);
   }

   @Subscribe(
      priority = -420
   )
   private void ȧ(EventRender2D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_7B21D8.a J
      // 003: ldc2_w 23211096068940
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1166592488735461666
      // 00b: lload 2
      // 00c: invokedynamic Í (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: aload 4
      // 01a: ifnull 044
      // 01d: ldc2_w 1165223832252041285
      // 020: lload 2
      // 021: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/graphic/TextureGraphic; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ifnull 062
      // 029: goto 036
      // 02c: ldc2_w 1165038378746721428
      // 02f: lload 2
      // 030: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 1
      // 037: goto 044
      // 03a: ldc2_w 1165038378746721428
      // 03d: lload 2
      // 03e: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: athrow
      // 044: ldc2_w 1167314196029244950
      // 047: lload 2
      // 048: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04d: aload 4
      // 04f: ifnull 113
      // 052: ifgt 063
      // 055: goto 062
      // 058: ldc2_w 1165038378746721428
      // 05b: lload 2
      // 05c: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: return
      // 063: aload 1
      // 064: dup
      // 065: ldc2_w 1167314196029244950
      // 068: lload 2
      // 069: invokedynamic Ü (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: bipush 4
      // 06f: bipush 5
      // 070: ixor
      // 071: dup
      // 072: dup
      // 073: pop2
      // 074: isub
      // 075: ldc2_w 1167314196029244950
      // 078: lload 2
      // 079: invokedynamic î (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: aload 0
      // 07f: ldc2_w 1166891108713054378
      // 082: lload 2
      // 083: invokedynamic w (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 088: ldc2_w 1166966496157418318
      // 08b: lload 2
      // 08c: invokedynamic w (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 091: ldc2_w 1166663863220144664
      // 094: lload 2
      // 095: invokedynamic Í (JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09a: aload 0
      // 09b: dup_x2
      // 09c: ldc2_w 1167141048786819741
      // 09f: lload 2
      // 0a0: invokedynamic w (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: ldc2_w 1165349402820769413
      // 0a8: lload 2
      // 0a9: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ae: pop
      // 0af: ldc2_w 1166891108713054378
      // 0b2: lload 2
      // 0b3: invokedynamic w (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b8: aload 1
      // 0b9: ldc2_w 1167451434703076923
      // 0bc: lload 2
      // 0bd: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w 1165122282127356352
      // 0c5: lload 2
      // 0c6: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: checkcast java/lang/Float
      // 0ce: ldc2_w 1167043842420421960
      // 0d1: lload 2
      // 0d2: invokedynamic w (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: aload 1
      // 0d8: ldc2_w 1167451434703076923
      // 0db: lload 2
      // 0dc: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w 1165122282127356352
      // 0e4: lload 2
      // 0e5: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: checkcast java/lang/Float
      // 0ed: ldc2_w 1167043842420421960
      // 0f0: lload 2
      // 0f1: invokedynamic w (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f6: ldc2_w 1166778764795747837
      // 0f9: lload 2
      // 0fa: invokedynamic w (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: pop
      // 100: aload 0
      // 101: ldc2_w 1167141048786819741
      // 104: lload 2
      // 105: invokedynamic w (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: ldc2_w 1167216237713307119
      // 10d: lload 2
      // 10e: invokedynamic w (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: i2f
      // 114: fconst_2
      // 115: fdiv
      // 116: ldc_w 8.0
      // 119: aload 1
      // 11a: ldc2_w 1167451434703076923
      // 11d: lload 2
      // 11e: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w 1165122282127356352
      // 126: lload 2
      // 127: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12c: checkcast java/lang/Float
      // 12f: ldc2_w 1167043842420421960
      // 132: lload 2
      // 133: invokedynamic w (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 138: fmul
      // 139: fsub
      // 13a: fconst_1
      // 13b: aload 1
      // 13c: ldc2_w 1167451434703076923
      // 13f: lload 2
      // 140: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: ldc2_w 1165122282127356352
      // 148: lload 2
      // 149: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: checkcast java/lang/Float
      // 151: ldc2_w 1167043842420421960
      // 154: lload 2
      // 155: invokedynamic w (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15a: fdiv
      // 15b: fmul
      // 15c: f2d
      // 15d: ldc2_w 0.5
      // 160: dsub
      // 161: dstore 5
      // 163: aload 0
      // 164: ldc2_w 1167141048786819741
      // 167: lload 2
      // 168: invokedynamic w (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w 1166565448438743041
      // 170: lload 2
      // 171: invokedynamic w (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: i2f
      // 177: fconst_2
      // 178: fdiv
      // 179: ldc_w 8.0
      // 17c: aload 1
      // 17d: ldc2_w 1167451434703076923
      // 180: lload 2
      // 181: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: ldc2_w 1165122282127356352
      // 189: lload 2
      // 18a: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: checkcast java/lang/Float
      // 192: ldc2_w 1167043842420421960
      // 195: lload 2
      // 196: invokedynamic w (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19b: fmul
      // 19c: fsub
      // 19d: fconst_1
      // 19e: aload 1
      // 19f: ldc2_w 1167451434703076923
      // 1a2: lload 2
      // 1a3: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a8: ldc2_w 1165122282127356352
      // 1ab: lload 2
      // 1ac: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b1: checkcast java/lang/Float
      // 1b4: ldc2_w 1167043842420421960
      // 1b7: lload 2
      // 1b8: invokedynamic w (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bd: fdiv
      // 1be: fmul
      // 1bf: f2d
      // 1c0: ldc2_w 0.5
      // 1c3: dsub
      // 1c4: dstore 7
      // 1c6: ldc2_w 1166663863220144664
      // 1c9: lload 2
      // 1ca: invokedynamic Í (JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: aload 1
      // 1d0: ldc2_w 1165223832252041285
      // 1d3: lload 2
      // 1d4: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/graphic/TextureGraphic; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d9: dload 5
      // 1db: dload 7
      // 1dd: ldc2_w 16.0
      // 1e0: dup2
      // 1e1: ldc2_w 1167076809010824804
      // 1e4: lload 2
      // 1e5: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;DDDDJJ)V bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: ldc2_w 1166663863220144664
      // 1ed: lload 2
      // 1ee: invokedynamic Í (JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ldc2_w 1165915772085361064
      // 1f6: lload 2
      // 1f7: invokedynamic w (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: aload 0
      // 1fd: ldc2_w 1166891108713054378
      // 200: lload 2
      // 201: invokedynamic w (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 206: ldc2_w 1164813853318313646
      // 209: lload 2
      // 20a: invokedynamic w (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: pop
      // 210: return
   }

   static {
      long var20 = a ^ 41289985403345L;
      b();
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[9];
      int var16 = 0;
      String var15 = "\u001d\u0096\u0091a\u009b{Îw-YÃ¥[N\n¹¡oÃhF\u0002f\u007fó1é:ªti\nè_çkõ\bæ\u008b\u0095F÷\u0015dö)\u008dZÿµ¡».¥¢U¤\u001dªüJÂ\u009cHÊ¡\u0097e\\Ä÷f¨M\\Ñ¿¼\u0015tÛÁ\u008f[\u001aý$\u0013õ±Äøü¥ÆÊMð/·D÷r·¦v\u001fQ\u00ad!o·«\u001as±»\u0092\u0093\u0096å¦\u009a\u0002i2È\nÍs>cU\u0087OJ\u0018}[p\u0013²±h\b=\u0092è©\u0011\u001duÅó¦¹Ø\u008e\u0082Á¬\u0010\u009bÿk»±¼G\u001a±\u008d\u0099BQ\u0089àá0ØpÍ~Ø\u0082êÝ)!òé\u0017\\ed\u0012\u0005\u00ad\u009c\u0005\u0083\to©ví=\u001aþoóáÚú\u001a\u001e\u007fJó#Föå¢ú\u0011\r \t\u0095wr?S\u0085\u0002§¹¢LXò\u0001ü\u009c\u0016\\\u008cäõg\u008a\f\u008d ý\u0080-\u008cÉ\u0010;N^åà<nZ(\u009aX\u0093!\u0080\u009aD";
      int var17 = "\u001d\u0096\u0091a\u009b{Îw-YÃ¥[N\n¹¡oÃhF\u0002f\u007fó1é:ªti\nè_çkõ\bæ\u008b\u0095F÷\u0015dö)\u008dZÿµ¡».¥¢U¤\u001dªüJÂ\u009cHÊ¡\u0097e\\Ä÷f¨M\\Ñ¿¼\u0015tÛÁ\u008f[\u001aý$\u0013õ±Äøü¥ÆÊMð/·D÷r·¦v\u001fQ\u00ad!o·«\u001as±»\u0092\u0093\u0096å¦\u009a\u0002i2È\nÍs>cU\u0087OJ\u0018}[p\u0013²±h\b=\u0092è©\u0011\u001duÅó¦¹Ø\u008e\u0082Á¬\u0010\u009bÿk»±¼G\u001a±\u008d\u0099BQ\u0089àá0ØpÍ~Ø\u0082êÝ)!òé\u0017\\ed\u0012\u0005\u00ad\u009c\u0005\u0083\to©ví=\u001aþoóáÚú\u001a\u001e\u007fJó#Föå¢ú\u0011\r \t\u0095wr?S\u0085\u0002§¹¢LXò\u0001ü\u009c\u0016\\\u008cäõg\u008a\f\u008d ý\u0080-\u008cÉ\u0010;N^åà<nZ(\u009aX\u0093!\u0080\u009aD"
         .length();
      char var14 = '@';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var36;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[9];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "Zot\u0015,\u0081$Ë\\z¬\u0007\u009f¡}*";
                     int var5 = "Zot\u0015,\u0081$Ë\\z¬\u0007\u009f¡}*".length();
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
                                    g = new Integer[4];
                                    Ԧ = new File(
                                       e<"w">(e<"Í">(7688392129073017484L, var20), 7689569660346705759L, var20),
                                       e<"Í">(c<"u">(20472, 3173193290534991483L ^ var20), 7686646048365649122L, var20)
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u0088\u001d¼ÌO\u008ea;ª§ªú³\u0092\u001dÓ";
                                 var5 = "\u0088\u001d¼ÌO\u008ea;ª§ªú³\u0092\u001dÓ".length();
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

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var36;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "\u0017Üz`\u008dý\u009eÈZÆ\u0092ì>Ô\u009cÉ\u0010Yºmùè,\u001d9è\u0013¹\u0087Vò8²";
                  var17 = "\u0017Üz`\u008dý\u009eÈZÆ\u0092ì>Ô\u009cÉ\u0010Yºmùè,\u001d9è\u0013¹\u0087Vò8²".length();
                  var14 = 16;
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   @Subscribe
   public void ΐ(EventInteract param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_7B21D8.a J
      // 03: ldc2_w 111038132373879
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 723918805196753689
      // 0b: lload 2
      // 0c: invokedynamic Í (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 723811654316677079
      // 1b: lload 2
      // 1c: invokedynamic w (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/events/player/EventInteract$Action; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: ldc2_w 726763178426701803
      // 24: lload 2
      // 25: invokedynamic i (JJ)Lorg/rusherhack/client/api/events/player/EventInteract$Action; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a: if_acmpne c4
      // 2d: aload 1
      // 2e: ldc2_w 725503186529627208
      // 31: lload 2
      // 32: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/Setting_68FECE; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: aload 0
      // 38: ldc2_w 725798219995322002
      // 3b: lload 2
      // 3c: invokedynamic w (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: ldc2_w 727259916326530328
      // 44: lload 2
      // 45: invokedynamic w (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a: aload 4
      // 4c: ifnull 98
      // 4f: goto 5c
      // 52: ldc2_w 725217918746898095
      // 55: lload 2
      // 56: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: athrow
      // 5c: ifeq c4
      // 5f: goto 6c
      // 62: ldc2_w 725217918746898095
      // 65: lload 2
      // 66: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6b: athrow
      // 6c: aload 1
      // 6d: ldc2_w 726834513301211940
      // 70: lload 2
      // 71: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 76: ldc2_w 725125082621078523
      // 79: lload 2
      // 7a: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: checkcast java/lang/Boolean
      // 82: ldc2_w 727028392226303640
      // 85: lload 2
      // 86: invokedynamic w (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b: goto 98
      // 8e: ldc2_w 725217918746898095
      // 91: lload 2
      // 92: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: ifeq 9b
      // 9b: aload 1
      // 9c: dup
      // 9d: ldc2_w 722856607523475655
      // a0: lload 2
      // a1: invokedynamic Ü (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/NumberSetting; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6: ldc2_w 725125082621078523
      // a9: lload 2
      // aa: invokedynamic w (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af: checkcast java/lang/Integer
      // b2: ldc2_w 726871255927720672
      // b5: lload 2
      // b6: invokedynamic w (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb: ldc2_w 722920042510228525
      // be: lload 2
      // bf: invokedynamic î (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/Module_7B21D8.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4: return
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4924;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_7B21D8", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7B21D8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 2552;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_7B21D8", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7B21D8" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 23;
               case 1 -> 6;
               case 2 -> 9;
               case 3 -> 39;
               case 4 -> 48;
               case 5 -> 21;
               case 6 -> 14;
               case 7 -> 53;
               case 8 -> 3;
               case 9 -> 11;
               case 10 -> 8;
               case 11 -> 52;
               case 12 -> 2;
               case 13 -> 56;
               case 14 -> 5;
               case 15 -> 30;
               case 16 -> 33;
               case 17 -> 59;
               case 18 -> 22;
               case 19 -> 27;
               case 20 -> 60;
               case 21 -> 37;
               case 22 -> 57;
               case 23 -> 15;
               case 24 -> 24;
               case 25 -> 45;
               case 26 -> 25;
               case 27 -> 29;
               case 28 -> 31;
               case 29 -> 50;
               case 30 -> 10;
               case 31 -> 36;
               case 32 -> 13;
               case 33 -> 54;
               case 34 -> 62;
               case 35 -> 17;
               case 36 -> 51;
               case 37 -> 35;
               case 38 -> 41;
               case 39 -> 1;
               case 40 -> 4;
               case 41 -> 34;
               case 42 -> 32;
               case 43 -> 38;
               case 44 -> 18;
               case 45 -> 28;
               case 46 -> 46;
               case 47 -> 40;
               case 48 -> 44;
               case 49 -> 58;
               case 50 -> 55;
               case 51 -> 26;
               case 52 -> 0;
               case 53 -> 12;
               case 54 -> 19;
               case 55 -> 7;
               case 56 -> 47;
               case 57 -> 20;
               case 58 -> 49;
               case 59 -> 16;
               case 60 -> 43;
               case 61 -> 61;
               case 62 -> 42;
               default -> 63;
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
      j[0] = "#R^Jl\u001c?H\\\u0016v\b/K\u0017\u0007r\u0000)NMJw\u0004<L\u0017ҥ";
      j[1] = int.class;
      k[1] = "java/lang/Integer";
      j[2] = "p\u0013+2D\u0014l\t)n^\u0000|\nb\u007fZ\bz\u000f82W\u0011vO*yW\u0015j\u0013)2[\u000e{\u0014 y\u0018,p\u00059pS\"~\u0015){Y\u0013f";
      j[3] = "`duGT\u0000kkd\b<\u0000edw";
      j[4] = float.class;
      k[4] = "java/lang/Float";
      j[5] = "\u0010T\u000e`*\u0011\fN\f<0\u0005\u001cMG-7\u0016\u001a\b\u001a+,\u0010\u0016H\u000e`\u0016\u0011\u0012D\f<\u000b\u0001\u000bR\u0000 ?";
      j[6] = "\u001d0;\u000fv#\u0001*9Sl7\u0011)rBh?\u0017,(\u000fm;\u0002.rȦ";
      j[7] = boolean.class;
      k[7] = "java/lang/Boolean";
      j[8] = "uQ\u0000\u0007-tiK\u0002[7`yHIJ0s\u007f\r\u0014L+usM\u0000\u0007\fdnW\u000eG8";
      j[9] = "@,\u0006S\u001e^i\u0015\u001aI\u001c\u0002s\u0001\nJW\u0013t\u0012\f\u000f\n\u0015o\u0014\u0000O\u001e^H\u0005\u001dU\u0010\u001e|[";
      j[10] = void.class;
      k[10] = "java/lang/Void";
      j[11] = "\u0017$hG}b\u001c+y\b\u001a`\t yC!";
      j[12] = "\u001dx;\np\u000b\u0001b9Vj\u001f\u0011arGm\f\u0017$0Ke\u0019\u001bd;\nK2\u001dm";
      j[13] = "\u0015Du\u0011\u000b\u0018\u001eKd^v\u0000\rLm\u0017";
      j[14] = "\t2Kw_9\u0002=Z83:\f?Xw\u001f";
      j[15] = "a\u001f#6^/}\u0005!jD;m\u0006j{@3k\u000306M*gC6}B>k\u001fj\u007f^;~\u0005-{\u0002\u000ek\u00150m^?I\u001f%hD3m";
      j[16] = "4\\\rU\u0018%(F\u000f\t\u000218ED\u0018\u00069>@\u001eU\u000b 2\u0000\u001f\u000f\u0003<(\u0000\u0005\u0019\u000058Z\u0019U:<:W\u000f\t'5(]\u000b\u001c\u000f";
      j[17] = "jC>&\u0018&vY<z\u00022fZwk\u0006:`_-&\u000b#l\u001f?m\u000b'pC<&\u0007<aD5mD\u001ejU,d\u000f";
      j[18] = "~\u0014ot>1b\u000em($%r\r&9#6tHd5+#x\bot\u0005\b~\u0001o?>";
      j[19] = "H\u0007\u00152\u000f\u000fT\u001d\u0017n\u0015\u001bD\u001e\\\u007f\u0012\bB[\u0001y\t\u000eN\u001b\u00152?\u0015H\u0019\u0017}\u0013)B\u0001\u0006u\u0013\u001d";
      j[20] = "\u007f%}\u000eVkV\u001ca\u0014T7L\bq\u0017\u001f&K\u001bwRB P\u001d{\u0012Vkw\ff\bX+CR";
      j[21] = "29v\u0013(T.#tO2@> ?^6H8%e\u0013;Q4ewX;U(9t\u00139N0&pS>\u000f<9v\u0013\u0013U8&CX<D/.\u007f^?";
      j[22] = "a_\u0014\u0015v{}E\u0016IlomF]XhgkC\u0007\u0015e~g\u0003\u0016Ma`z^]KhowH\u0001\u0015AxkC\u0007rjzk_\u0012Xp*ON\u0007Rk`";
      j[23] = "F\u0018{\u0004\u0011ZZ\u0002yX\u000bNJ\u00012I\u000fFL\u0004h\u0004\u0002_@Dy\\\u0006A]\u00192Z\u000fNP\u000fn\u0004&YL\u0004hc\r[L\u0018}I\u0017";
      j[24] = "\u001bi!(&m\u001bi6t*b\u0001\"6j*w\u0006Sd4r3";
      j[25] = "\u00052\u0007A\\?\u00052\u0010\u001dP0\u001fy\u0010\u0003P%\u0018\bBZ\u0000";
      j[26] = "!S_4U<*\\N{42!WJ!";
      j[27] = "tb\\\\TFhx^\u0000NRx{\u0015\u0011JZ~~O\\O^k|\u0015̂";
      j[28] = ")S;w\u001c_5I9+\u0006K%Jr:\u0002C#O(w\u000fZ/\u000f\u000e,\u001dB#S\u00148\rA\u0007q\u0015";
      j[29] = "q;\u0018Jf&r5@M!$~t>J< ";
      j[30] = "\u0014:#\t\t|\u0011u\u0013\u0001Kp";
      j[31] = "\u0014.TNiK\u00160\u001d-bP\t5KS{\u0016\u001d\u000fG\u0001`O";
      j[32] = "E\u001f@7\n\u007fE\u001fWk\u0006p_TWu\u0006eX%\u0007*U";
      j[33] = "m-\u0018\u000f!zq7\u001aS;na4QB?fg1\u000b\u000f2\u007fkq\rD=kg-Qh\u0001jl;\u001aS6}0\u001b";
      j[34] = "%\u0014$Bc\u000b'\nm!h\u00108\u000f;_qV,";
      j[35] = "cd-I{=\u007f~/\u0015a)o}d\u0004e!ix>Ih8e8/\u0011l&xed\u0015l&hs8IL>ix>5l&hs8UM";
      j[36] = "LqD,\fGPkFp\u0016S@h\ra\u0012[FmW,\u001fBJ-Qg\u0010VFq\re\fSSkJaP{dqBr\u0016[@";
      j[37] = double.class;
      k[37] = "java/lang/Double";
      j[38] = "\u0014\u0007  8T\u0014J%\u0011Ǟ4J\u0005%s5I\u001e\u0000/(";
      j[39] = "\u001a\\irh0\u0018\bbe\u0002=\u0018KU~x=\u0018KDq~3\tF\tx}k\u001a\tgjo7\f7";
      j[40] = "\fD')-8IP4rU+]R\fj?\u0019\\B+v3-J>:()<P_j|(-1\u0001op-)O\u000f<h0B";
      j[41] = "y\u007f\u0019K\u000bGf-\u001a\u001b6\u000fzd.IJ\r|lkDU\u0005v![[\u0007\u0006&\u001c";
      j[42] = ";`s)@\u0002{%=(#\u0016mz~=d\u0006\u0004ei;I\u0016myc;#Wznz3I\u0017? {P";
      j[43] = "L\u007f+QV+L2.`ǯK\u0015m,\u001aMsHg;\u001a";
      j[44] = "\u001eM2\u001dsl\u001e\u00007,x\f\u001bNaI\u007f1\u0006X>\u0010\u0011l\u0004\u000e;B,q\u0012Qb,";
      j[45] = "O1~RxW\n%m\t\u0000B\u001f7P\u0005dP\u001fKoUe\u0014\nr2\nlUr";
      j[46] = "ui|Vz-u$ygþMywz\u0007i7oxzW";
      j[47] = "(\u0002K9F\f%\u001bNhyL,6Hg\u00140(\b\u0017lENq\u001a\u0012jy";
      j[48] = ",\n\u0004wpY5Z\nz@B'\u0004\u0017r@Mz\u0000\u0011t8J%\u0007F\u0014\u007f\u0010-\u0013\u001djqC5\u000ev";
      j[49] = "j}n\u0013^limbUb)\u00006xPXkf~n\u000f^\u00051`$Q\fcyv{Wb";
      j[50] = "mk\u0006\r?\u000emfGQX\nk}}S7\nk{9_$\u001c?1\u0002K6Te\u0001";
      j[51] = "M\u0005x\u0011?3\u0010\u000fo\u0011Feq\u0004lR)5\u001f\u0016~\u000e?\u000bM\u0019+\u00154nARq\u0013F";
      j[52] = "\u0010hy\t\u0014\u001bP-7\bw\u0010IjW\u0019\u0013\fB\u0016r\u001a\u001c\u001bQ\u007fn\u0010\u001cq";
      j[53] = "\r5-A,k\rx(pԌ\u000b\u0004w1\u0001\"6\u0017,<\u001d";
      j[54] = "ky/%DD>!}/4\u0014e/ 0]\u0018\\!  Y~>:|#F\u001b2q&%4";
      j[55] = "Ct<j\u000bzCy}6lkEqb(\u0010|REn/\u0010pNqxS\u0001.T`b2QzUq\u0003lTvPu}b\u0007nM\u001e";
      j[56] = "D\u001b\u001aRc)]K\u0014_S5D\u0016h\u000ek?Z\u0011\u0016\u00008'Gz";
      j[57] = "/a7\u0001\u001d8y\u007fw\u001cf\u0010[Y\u0005/<J/a7\u0001\u001d8y\u007fw\u001c";
      j[58] = "+-\u0005\u0017yz#%\u0013N\u0010\f\u0019\u001d0>SE+-\u0005\u0017yz#%\u0013N";
      j[59] = "&TU\u0018.Hb\u000fE\u0002HUuSA\f\u000fE\u001c\f\u0000\u0003qAp\\\u0001\u00015+&TU\u0018.Hb\u000fE\u0002H";
      j[60] = "MZh\u000e0\t\u0010P\u007f\u000eIнq\bqL7C\u0014\u0004:\u001611MF;\n;TA\ra\fI\r\u001f_y\rqP\u0015Hyt";
      j[61] = "yl\u001db)U2/DtG\\3nEjG\u0000./\u0018~!H8p\u001e\u0010x\t.lInvZ6q\"";
      j[62] = "geqz\u0015Ac:n/z\u0014hzTy\u001c\u0015diGw\u0006\u001b\u0005ee|@D9h|y\u0011{";
      j[63] = "\u0000\u0015*\u00167PUMx\u001cG\u0014\u0000@<\u0003\u0000\u0004i\u00183V9\u0018\f\u0014x\f?j\u0000\u0015*\u00167PUMx\u001cG";
      j[64] = "t\u0003\u001d\u001civvW\u0016\u000b\u0003{v\u00144\u0012\u007fu|\u000e}\u0017ohy\u0001B\u001fg~ h";
      j[65] = "7\u001e\u000e>\u001b\u00040A\ti{\u0019?R\u0005>\u0017+o\u0017Ye@|)D\u000e3\u0005\u00155N\u000eY";
      j[66] = "k\\6iHF3Rb`yԶ\t\u0006l?C\u0017oNz`Ey";
      j[67] = "72UP},3mJ\u0005\u0012y8-aYtz8+VN(ZU7ZFq&$.\nH|\u0016";
      j[68] = "P\u001adL%jOHg\u001c\u0018!_\u0010rJ\u0018a\b\u001b/Mt1\t\u0019k'#fV@|KsgT\u0004\u0016Ah;W\u0010)]s:\by";
      j[69] = "[<jmh;\u000f&l~Ut6jf;o6P\"pdiX\u0007<::;>O*e<U";
      j[70] = "\u000bp3Y\u000f\u000f\u0002>9\u0007q\u0005\u0001r\u0017T\r\u0010\r~\tA\u0018\u0001\u000f\u000e6^\u0003\u0001Q>)\f\u0000Ql";
      j[71] = "\u0019G|rI|\u0006\u0015\u007f\"t4\u0000_n\\\u001d0\u0007E~\u0019\u0010/\u000fO3)\u000f}\f\u001f\u000e";
      j[72] = "\u0012U4)&\rV\u000e$3@\u0000LQ4,\u001e\u0007LK0P{RJ\u000f7<+SHK]";
      j[73] = "R\u001ce1?fKLk<\u000f{N\u0014h\u001du~L\u001dv9Uz_\u0001~4`sY}oimhF\u001ah>}k4\u0004+7f)U\u0018zb?\u0017MAr;1vQ\u0010'b\u000fn\b\u0018~lnrYM'Rv+Q\u0014)3jz\u0004M\u0017m7pL\u0016icdhQ}";
      j[74] = "aVj\u001f\u001ayh\u0018`AdskTD\u0001\rdfI`\u0000dy6Cl\u001b\u001c~iD;{";
      j[75] = "BZi{W3E\u0005n,7.J\u0016b{[\u001c\u001aS>&\u000eK\\\u0000ivI\"@\ni\u001c";
      j[76] = "%?\u000b;dp%r\u000e\nԷ\u0010;)\f`xy'#\f";
      j[77] = "sP^_iBs\u001d[nҏ\"-R[\fd_yWQW";
      j[78] = "\u0006fu\u0016%f\u0006+p'П\u0006XdpE({\faz\u001e";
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
               var12 = D(1832628031882333L, 0L);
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
               var23 = D(1832628031882333L, 0L);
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
               var23 = D(1832628031882333L, 0L);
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
         if (var8 != 220 && var8 != 238 && var8 != 'i' && var8 != 195) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'w') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 205) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 220) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'i') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_7B21D8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
