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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import org.rusherhack.client.џ;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Module_F523E6 extends ToggleableModule {
   private final ListSetting<class_1792> ʛ;
   private final BooleanSetting ȶ;
   private final BooleanSetting Ҭ;
   private final Timer ҿ;
   private final BooleanSetting Ԉ;
   private final NullSetting Ұ;
   private final BooleanSetting Җ;
   private final NumberSetting<Integer> ǝ;
   private final ListSetting<class_1792> O;
   private final EnumSetting<Enum_A1CC37> ͱ;
   private static final long a = C_D10D50.a(6794118590135107939L, 8611183274740038929L, MethodHandles.lookup().lookupClass()).a(17171558372774L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[109];
   private static final String[] k = new String[109];

   private boolean Ε(class_1799 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_F523E6.a J
      // 03: ldc2_w 140306571524583
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2651959235144181205
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 2651018009892094451
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/impl/Module_F523E6.ͱ Lorg/rusherhack/core/setting/EnumSetting;
      // 21: ldc2_w 2653882321834482274
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2a: checkcast org/rusherhack/client/impl/Enum_A1CC37
      // 2d: ldc2_w 2654283286571913707
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: getstatic org/rusherhack/client/impl/Enum_A1CC37.BLACKLIST Lorg/rusherhack/client/impl/Enum_A1CC37;
      // 36: ldc2_w 2651170602200549713
      // 39: lload 2
      // 3a: pop2
      // 3b: pop2
      // 3c: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 3f: iload 4
      // 41: ifeq 9f
      // 44: ifeq 82
      // 47: goto 57
      // 4a: ldc2_w 2652287238607738634
      // 4d: lload 2
      // 4e: pop2
      // 4f: pop2
      // 50: checkcast net/minecraft/class_151
      // 53: invokestatic org/rusherhack/client/impl/Module_F523E6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 56: athrow
      // 57: aload 1
      // 58: ldc2_w 2648263233524218157
      // 5b: lload 2
      // 5c: pop2
      // 5d: pop2
      // 5e: getfield org/rusherhack/client/impl/Module_F523E6.ʛ Lorg/rusherhack/core/setting/ListSetting;
      // 61: aload 0
      // 62: ldc2_w 2648778960439746779
      // 65: lload 2
      // 66: pop2
      // 67: pop2
      // 68: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 6b: ldc2_w 2651240087461469463
      // 6e: lload 2
      // 6f: pop2
      // 70: pop2
      // 71: invokevirtual org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 74: ireturn
      // 75: ldc2_w 2652287238607738634
      // 78: lload 2
      // 79: pop2
      // 7a: pop2
      // 7b: checkcast net/minecraft/class_151
      // 7e: invokestatic org/rusherhack/client/impl/Module_F523E6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 81: athrow
      // 82: aload 1
      // 83: ldc2_w 2650375281651312292
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: getfield org/rusherhack/client/impl/Module_F523E6.O Lorg/rusherhack/core/setting/ListSetting;
      // 8c: aload 0
      // 8d: ldc2_w 2648778960439746779
      // 90: lload 2
      // 91: pop2
      // 92: pop2
      // 93: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 96: ldc2_w 2651240087461469463
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: invokevirtual org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 9f: iload 4
      // a1: ifeq cf
      // a4: ifne cb
      // a7: goto b7
      // aa: ldc2_w 2652287238607738634
      // ad: lload 2
      // ae: pop2
      // af: pop2
      // b0: checkcast net/minecraft/class_151
      // b3: invokestatic org/rusherhack/client/impl/Module_F523E6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b6: athrow
      // b7: bipush 4
      // b8: bipush 5
      // b9: ixor
      // ba: dup
      // bb: dup
      // bc: pop2
      // bd: ireturn
      // be: ldc2_w 2652287238607738634
      // c1: lload 2
      // c2: pop2
      // c3: pop2
      // c4: checkcast net/minecraft/class_151
      // c7: invokestatic org/rusherhack/client/impl/Module_F523E6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ca: athrow
      // cb: bipush 0
      // cc: bipush 1
      // cd: dup
      // ce: pop2
      // cf: ireturn
   }

   @Subscribe
   private void ʟ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_F523E6.a J
      // 03: ldc2_w 123724891864420
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w 6942191065278591938
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/impl/Ș.Ō ()I
      // 15: ldc2_w 6936125916362384767
      // 18: lload 2
      // 19: pop2
      // 1a: pop2
      // 1b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e: ldc2_w 6939401556498000298
      // 21: lload 2
      // 22: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_F523E6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27: ldc2_w 6941601149211288703
      // 2a: lload 2
      // 2b: invokedynamic k (Ljava/lang/Object;JJ)Lnet/minecraft/class_1703; bsm=org/rusherhack/client/impl/Module_F523E6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: astore 0
      // 31: istore 4
      // 33: aload 1
      // 34: aload 0
      // 35: iload 4
      // 37: ifne 60
      // 3a: ldc2_w 6936430907067537765
      // 3d: lload 2
      // 3e: invokedynamic A (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_F523E6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: ifne 5e
      // 46: goto 53
      // 49: ldc2_w 6939446888704005001
      // 4c: lload 2
      // 4d: invokedynamic q (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F523E6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: athrow
      // 53: return
      // 54: ldc2_w 6939446888704005001
      // 57: lload 2
      // 58: invokedynamic q (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/Module_F523E6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d: athrow
      // 5e: aload 1
      // 5f: aload 0
      // 60: invokedynamic apply (Lorg/rusherhack/client/impl/Module_F523E6;Lnet/minecraft/class_1703;)Ljava/util/function/BiFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/client/impl/Module_F523E6.lambda$onUpdate$2 (Lnet/minecraft/class_1703;Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean;, (Ljava/lang/Integer;Lnet/minecraft/class_1799;)Ljava/lang/Boolean; ]
      // 65: bipush 1
      // 66: dup
      // 67: pop2
      // 68: bipush 3
      // 69: bipush 4
      // 6a: iand
      // 6b: bipush 2
      // 6c: bipush 3
      // 6d: ixor
      // 6e: dup_x1
      // 6f: dup
      // 70: pop2
      // 71: aload 1
      // 72: ldc2_w 6939721568260305165
      // 75: lload 2
      // 76: invokedynamic k (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_F523E6.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7b: ldc2_w 6942145943911423713
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 84: checkcast java/lang/Boolean
      // 87: ldc2_w 6938127017820058808
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 90: bipush 3
      // 91: bipush 4
      // 92: iand
      // 93: bipush 1
      // 94: dup
      // 95: pop2
      // 96: ldc2_w 6937968949530634007
      // 99: lload 2
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast java/util/function/BiFunction
      // 9f: invokestatic org/rusherhack/client/api/utils/InventoryUtils.loopInventory (Ljava/util/function/BiFunction;ZZZZ)V
      // a2: return
   }

   public Module_F523E6() {
      long var1 = a ^ 78015930466708L;
      Module_F523E6 var6 = this;
      int var10002 = 25546;
      long var10003 = 3756622864999523801L ^ var1;
      short var57 = 20154;
      long var10004 = 3527526479943207098L ^ var1;
      var10004 = 6681306104609261004L;
      super("InventoryCleaner", "Cleans your inventory of items you specify", ModuleCategory.PLAYER);
      short var70 = 13877;
      long var10005 = 4927678814327402532L ^ var1;
      var10005 = 6681198828489815592L;
      String var71 = "Mode";
      var10005 = 6676254368656288152L;
      this.ͱ = new EnumSetting<>(var71, Enum_A1CC37.BLACKLIST);
      short var58 = 2103;
      var10004 = 5713126316658609706L ^ var1;
      var10004 = 6679269029596563682L;
      int var74 = 2 & 5;
      short var10006 = 1;
      class_1792[] var75 = new class_1792[var74];
      var10006 = (boolean)1;
      ItemListSetting var10001 = new ItemListSetting("Whitelist", var75);
      BooleanSupplier var45 = () -> {
         long var1x = a ^ 38439524178692L;
         long var10001x = -4167778282621770992L;
         var10001x = -4163816967576749951L;
         Enum_A1CC37 var10000x = this.ͱ.getValue();
         var10001x = -4166615365604785151L;
         long var10002x = -4167653796875686990L;
         return var10000x.equals(Enum_A1CC37.WHITELIST);
      };
      var10003 = 6682541774606608433L;
      this.O = var10001.setVisibility(var45);
      short var60 = 7853;
      var10004 = 5070409954517801151L ^ var1;
      var10004 = 6681198828489815592L;
      String var61 = "Blacklist";
      int var78 = 2 & 5;
      var10006 = (boolean)1;
      class_1792[] var79 = new class_1792[var78];
      var10006 = (boolean)1;
      var10001 = new ItemListSetting(var61, var79);
      BooleanSupplier var46 = () -> {
         long var1x = a ^ 134495474314675L;
         long var10001x = -5720051890575993433L;
         var10001x = -5728440049356206538L;
         Enum_A1CC37 var10000x = this.ͱ.getValue();
         var10001x = -5728036258546809409L;
         long var10002x = -5719892220178473723L;
         return var10000x.equals(Enum_A1CC37.BLACKLIST);
      };
      var10003 = 6682541774606608433L;
      this.ʛ = var10001.setVisibility(var46);
      long var10000 = 6676493592887430962L;
      int var16 = Module_9EA2A6.Ō();
      int var10010 = 3049;
      long var10011 = 4652663037706915327L ^ var1;
      var10011 = 6679269029596563682L;
      int var156 = 2 ^ 3;
      int var10013 = 2 ^ 3;
      long var10012 = 6675501131026532058L;
      Integer var157 = var156;
      int var166 = 3 & 4;
      int var10014 = 1;
      long var172 = 6675501131026532058L;
      Integer var167 = var166;
      var10013 = d<"x">(7637, 969525976451062236L ^ var1);
      boolean var10015 = true;
      long var175 = 6675501131026532058L;
      this.ǝ = new NumberSetting<>("Delay", var157, var167, var10013);
      var10010 = (short)22519;
      var10011 = 4067430635434676716L ^ var1;
      var10011 = 6681198828489815592L;
      String var146 = "Hotbar";
      short var160 = 21084;
      var10012 = 2265307569984115782L ^ var1;
      var10012 = 6679269029596563682L;
      String var161 = "Clean items from hotbar slots";
      int var170 = 3 & 5;
      var10014 = 3 & 5;
      long var174 = 6682136701865201535L;
      this.ȶ = new BooleanSetting(var146, var161, Boolean.valueOf((boolean)var170));
      int var10009 = 450;
      long var147 = 177187182040893402L ^ var1;
      long var148 = 6681198828489815592L;
      String var136 = "Screens";
      var10010 = (short)19074;
      var10011 = 6607716990725557379L ^ var1;
      var10011 = 6679269029596563682L;
      this.Ұ = new NullSetting(var136, "Choose what screens the inventory cleaner will run in");
      int var10008 = 486;
      long var137 = 675614223364409316L ^ var1;
      long var138 = 6681198828489815592L;
      String var128 = "Inventory";
      var10009 = (short)1918;
      long var150 = 5644009100346868064L ^ var1;
      long var151 = 6679269029596563682L;
      String var140 = "Run while the inventory is open";
      var10010 = 4 ^ 5;
      int var171 = 4 ^ 5;
      var10011 = 6682136701865201535L;
      this.Ҭ = new BooleanSetting(var128, var140, Boolean.valueOf((boolean)var10010));
      short var10007 = 24293;
      long var129 = 8692347898946853109L ^ var1;
      long var130 = 6681198828489815592L;
      String var123 = "CraftingTable";
      var10008 = (short)13562;
      long var141 = 6782100293794755321L ^ var1;
      long var142 = 6679269029596563682L;
      String var132 = "Run while in a crafting table";
      var10009 = 3 & 5;
      int var165 = 3 & 5;
      long var153 = 6682136701865201535L;
      this.Ԉ = new BooleanSetting(var123, var132, Boolean.valueOf((boolean)var10009));
      var10006 = 31049;
      long var124 = 4014386499711385430L ^ var1;
      long var125 = 6681198828489815592L;
      String var104 = "Containers";
      var10007 = 31763;
      long var133 = 3720168329899391503L ^ var1;
      long var134 = 6679269029596563682L;
      String var127 = "Run while inside containers";
      var10008 = 3 & 4;
      boolean var154 = true;
      long var144 = 6682136701865201535L;
      this.Җ = new BooleanSetting(var104, var127, Boolean.valueOf((boolean)var10008));
      this.ҿ = new Timer();
      long var47 = 6675541666762644558L;
      NullSetting var29 = this.Ұ;
      boolean var80 = true;
      Setting[] var48 = new Setting[3];
      boolean var81 = true;
      int var82 = 5 >> 3;
      int var105 = 1;
      long var106 = 6681685798669326629L;
      var48[var82] = this.Ҭ;
      int var83 = 4 ^ 5;
      var105 = 4 ^ 5;
      long var108 = 6681758084107749395L;
      var48[var83] = this.Ԉ;
      int var109 = 1;
      long var110 = 6681910384479401115L;
      var48[2] = this.Җ;
      e<"A">(var29, var48, 6676022450816305140L, var1);
      var10002 = d<"x">(1986, 4360717582598046665L ^ var1);
      boolean var84 = true;
      Setting[] var50 = new Setting[var10002];
      boolean var85 = true;
      int var86 = 3 >> 2;
      var109 = (boolean)1;
      long var112 = 6681503164006431104L;
      var50[var86] = this.ͱ;
      int var87 = 4 ^ 5;
      var109 = 4 ^ 5;
      long var114 = 6682003917808934615L;
      var50[var87] = this.O;
      boolean var115 = true;
      long var116 = 6679889444620222814L;
      var50[2] = this.ʛ;
      var115 = true;
      long var118 = 6676547384387302761L;
      var50[3] = this.ǝ;
      var115 = true;
      long var120 = 6683026892933402109L;
      var50[4] = this.ȶ;
      var115 = true;
      long var122 = 6675541666762644558L;
      var50[5] = this.Ұ;
      e<"A">(this, var50, 6683308806740925702L, var1);
      short var63 = 29109;
      var10004 = 1529572661681076130L ^ var1;
      var10004 = 6681198828489815592L;
      String var64 = "inventorycleaner";
      short var90 = 22046;
      var10005 = 6719455279198670858L ^ var1;
      var10005 = 6679269029596563682L;
      C_238D57 var7 = new C_238D57(var64, "whitelist");
      short var65 = 19188;
      var10004 = 6586246735834909933L ^ var1;
      var10004 = 6681198828489815592L;
      String var66 = "inventorycleaner";
      short var93 = 22612;
      var10005 = 2725179168667868737L ^ var1;
      var10005 = 6679269029596563682L;
      C_238D57 var5 = new C_238D57(var66, "blacklist");
      int var3 = var16;

      label77: {
         label76: {
            label75: {
               label83: {
                  try {
                     File var17 = e<"A">(var7, 6678946566628229734L, var1);
                     long var31 = 6682180441428575512L;
                     var18 = var17.exists();
                     if (var3 != 0) {
                        break label75;
                     }

                     if (!var18) {
                        break label83;
                     }
                  } catch (class_151 var12) {
                     long var30 = 6682752917865000825L;
                     throw a(var12);
                  }

                  e<"A">(var7, var7, 6676198796118652154L, var1);
                  List var19 = e<"A">(var7, 6679105449798074756L, var1);
                  long var32 = 6681548011199506385L;
                  Iterator var13;
                  var20 = var13 = var19.iterator();

                  while (true) {
                     long var33 = 6682816835643932380L;
                     if (!var20.hasNext()) {
                        var10000 = 6681809392970825819L;
                        C_E4830C var22 = e<"A">(e<"A">(џ.π, 6682432368886414888L, var1), 6676356886551524060L, var1);
                        long var53 = 6682003917808934615L;
                        e<"A">(var22, var6.O, 6678852894090004787L, var1);
                        break;
                     }

                     long var34 = 6682326696639562445L;
                     C_F7B658 var4 = (C_F7B658)var13.next();

                     try {
                        var20 = var13;
                        long var51 = 6682003917808934615L;
                        ListSetting var36 = var6.O;
                        class_1792 var52 = e<"A">(var4, 6683138801340579096L, var1);
                        var10003 = 6679393167817681051L;
                        var36.add(var52);
                        if (var3 != 0) {
                           break label77;
                        }
                     } catch (class_151 var10) {
                        long var35 = 6682752917865000825L;
                        throw a(var10);
                     }
                  }
               }

               try {
                  var23 = var5;
                  if (var3 != 0) {
                     break label76;
                  }

                  File var24 = e<"A">(var5, 6678946566628229734L, var1);
                  long var38 = 6682180441428575512L;
                  var18 = var24.exists();
               } catch (class_151 var11) {
                  long var37 = 6682752917865000825L;
                  throw a(var11);
               }
            }

            try {
               if (!var18) {
                  return;
               }

               var23 = var5;
               e<"A">(var5, var5, 6676198796118652154L, var1);
            } catch (class_151 var9) {
               long var39 = 6682752917865000825L;
               throw a(var9);
            }
         }

         List var25 = e<"A">(var23, 6679105449798074756L, var1);
         long var40 = 6681548011199506385L;
         var20 = var25.iterator();
      }

      Iterator var14 = var20;

      while (true) {
         long var41 = 6682816835643932380L;
         if (!var20.hasNext()) {
            var10000 = 6681809392970825819L;
            C_E4830C var27 = e<"A">(e<"A">(џ.π, 6682432368886414888L, var1), 6676356886551524060L, var1);
            long var56 = 6679889444620222814L;
            e<"A">(var27, var6.ʛ, 6678852894090004787L, var1);
            break;
         }

         long var42 = 6682326696639562445L;
         C_F7B658 var15 = (C_F7B658)var14.next();

         try {
            if (var3 != 0) {
               break;
            }

            var20 = var14;
            long var54 = 6679889444620222814L;
            ListSetting var44 = var6.ʛ;
            class_1792 var55 = e<"A">(var15, 6683138801340579096L, var1);
            var10003 = 6679393167817681051L;
            var44.add(var55);
         } catch (class_151 var8) {
            long var43 = 6682752917865000825L;
            throw a(var8);
         }
      }
   }

   private boolean õ(class_1703 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_F523E6.a J
      // 003: ldc2_w 86703132767283
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2961564939793393665
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_9EA2A6.ς ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: ldc2_w 2960324661113416744
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 020: ldc2_w 2961477629634024200
      // 023: lload 2
      // 024: pop2
      // 025: pop2
      // 026: getfield net/minecraft/class_310.field_1755 Lnet/minecraft/class_437;
      // 029: instanceof net/minecraft/class_465
      // 02c: iload 4
      // 02e: ifeq 05c
      // 031: ifne 058
      // 034: goto 044
      // 037: ldc2_w 2961926478296718046
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/Module_F523E6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: bipush 5
      // 045: bipush 2
      // 046: ishr
      // 047: dup
      // 048: dup
      // 049: pop2
      // 04a: ireturn
      // 04b: ldc2_w 2961926478296718046
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: checkcast net/minecraft/class_151
      // 054: invokestatic org/rusherhack/client/impl/Module_F523E6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 057: athrow
      // 058: aload 0
      // 059: instanceof net/minecraft/class_1723
      // 05c: iload 4
      // 05e: ifeq 0a5
      // 061: ifeq 0a1
      // 064: goto 074
      // 067: ldc2_w 2961926478296718046
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: checkcast net/minecraft/class_151
      // 070: invokestatic org/rusherhack/client/impl/Module_F523E6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 073: athrow
      // 074: aload 1
      // 075: ldc2_w 2962548295123758210
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: getfield org/rusherhack/client/impl/Module_F523E6.Ҭ Lorg/rusherhack/core/setting/BooleanSetting;
      // 07e: ldc2_w 2954443447992653750
      // 081: lload 2
      // 082: pop2
      // 083: pop2
      // 084: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 087: checkcast java/lang/Boolean
      // 08a: ldc2_w 2962827176747154927
      // 08d: lload 2
      // 08e: pop2
      // 08f: pop2
      // 090: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 093: ireturn
      // 094: ldc2_w 2961926478296718046
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: checkcast net/minecraft/class_151
      // 09d: invokestatic org/rusherhack/client/impl/Module_F523E6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a0: athrow
      // 0a1: aload 0
      // 0a2: instanceof net/minecraft/class_1714
      // 0a5: iload 4
      // 0a7: ifeq 109
      // 0aa: ifeq 0ea
      // 0ad: goto 0bd
      // 0b0: ldc2_w 2961926478296718046
      // 0b3: lload 2
      // 0b4: pop2
      // 0b5: pop2
      // 0b6: checkcast net/minecraft/class_151
      // 0b9: invokestatic org/rusherhack/client/impl/Module_F523E6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bc: athrow
      // 0bd: aload 1
      // 0be: ldc2_w 2962620595598605748
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: getfield org/rusherhack/client/impl/Module_F523E6.Ԉ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0c7: ldc2_w 2954443447992653750
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d0: checkcast java/lang/Boolean
      // 0d3: ldc2_w 2962827176747154927
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0dc: ireturn
      // 0dd: ldc2_w 2961926478296718046
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast net/minecraft/class_151
      // 0e6: invokestatic org/rusherhack/client/impl/Module_F523E6.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e9: athrow
      // 0ea: aload 1
      // 0eb: ldc2_w 2962772864276365628
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: getfield org/rusherhack/client/impl/Module_F523E6.Җ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0f4: ldc2_w 2954443447992653750
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0fd: checkcast java/lang/Boolean
      // 100: ldc2_w 2962827176747154927
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 109: ireturn
   }

   static {
      b();
      long var11 = a ^ 113577619579105L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[20];
      int var18 = 0;
      String var17 = "tÙ¸qJ}bàbkúrÃ¬îûp\u0087@H©j²¾\u0085\\&\u0091\u0084OÍÕ(©\u000e·Ä\u000e\u000fF)½²xëì\u0013mïó\u0015\u0096yÐ\u0013DU\u00adýG«óã²Ë¿\u001dàÐÌ\u0093\u008cº ÷\u008f½\u0083\u0088ú´\u0094\u009aþÛ&hæÆúx\u0001Ï\u0089\u0017\u0014rø\t×\u008eªÉ¢9R\u0010§©'¥*S}Fº#\u008cdW \u009a\u0016\u0010\rG*;7Ò\u0086õ\u0013G¼>lî\u0094!(ø.:\u001d\u0016\u001fõ\u0001lÞ\b²¾àÌU\u0016\u001fÆ¡µ¡Uî¨°\u008aY\u009f\u0014\u009cKâ\u0096Ø/éS\u0094¸\u0018ET.B3x¶\u007f¶{ù\u0086g|u\u0096g\u000e\u007f÷gÝ\u0002\u0095  ´Ð\u0013\"ú\u0006â_2~wêó\u007fâ\u000esì¶Å;cÿõÆ3z\u0091\"Á¿@+ø\u008bÂÞÌ>\u0001\u008b.=íà8\u0014ß\u000b\u0093¾Yàrì¾\u0099¨3\u0004ªV\u0018\u000f¸å\u0010úwÃ\u0015+\u0011Ôx5Öi\t%3°\u0082¸ÚÝ¯¿\u0002Yª$ùDB\r\u0010µ¯\u001fÿí\u001dFeö+1Ã)à\u000f\u0015\u0010\u008c\\\u0018ÆÛüÁ\u0081ì©©ËÇí,p(8*ýå\u001cS\u0088wW\"\u0091¿\u001b^\u0014¯7ý´^« \u001bÙ*\rL\r\u007f\b°°E¸\u0014ÕÜÁ&û8Qï½\u0081\u0010ì?_I\u000fk\u0003\nK\u0094Áv\u008c¥/\be['÷\u0092\tÜ@\tµ\u0091Î\u001d;2¦[Oz\u009f.mô\u008f)&8Í½3Ý²gNð \u001cß)1Ì}\u0084ÚBqÌPì\u009e] ×áú£âd\r\u000f]½Ò,ZôÓ÷8E\u0014²Jå\u0086¶,GPM\u00017\u0006\u008bÛx1xnÃ\"2K»\t\rX8¾\rÓ\u009cÂY/\u008f_f×@\r5Ø±£%\u0083X\u0089º`\ttCH \u0005^3¯|\u0094iLÎ\u0018ú4¦ÒPC1»£\u0007\u0011ê=e3)©Gý¡§\u0082\u0018j\u0004\bFÊ\u0006^©i/-ÕvçR-\u0084\u001d\u0093Lýs\"|8@\u009f\u0098\u007f¬K9v\n\u008c%I\rÖ\u000fü\u0011\u007f\u0014ÿæã\u0085\u0013>Wù\\\rkÚ\u008f\u0091µ3cú\u0013tª=\u0089ò\u0096\u0088\u009fÒ3Ù^©\u0080Õ\u008bße";
      int var19 = "tÙ¸qJ}bàbkúrÃ¬îûp\u0087@H©j²¾\u0085\\&\u0091\u0084OÍÕ(©\u000e·Ä\u000e\u000fF)½²xëì\u0013mïó\u0015\u0096yÐ\u0013DU\u00adýG«óã²Ë¿\u001dàÐÌ\u0093\u008cº ÷\u008f½\u0083\u0088ú´\u0094\u009aþÛ&hæÆúx\u0001Ï\u0089\u0017\u0014rø\t×\u008eªÉ¢9R\u0010§©'¥*S}Fº#\u008cdW \u009a\u0016\u0010\rG*;7Ò\u0086õ\u0013G¼>lî\u0094!(ø.:\u001d\u0016\u001fõ\u0001lÞ\b²¾àÌU\u0016\u001fÆ¡µ¡Uî¨°\u008aY\u009f\u0014\u009cKâ\u0096Ø/éS\u0094¸\u0018ET.B3x¶\u007f¶{ù\u0086g|u\u0096g\u000e\u007f÷gÝ\u0002\u0095  ´Ð\u0013\"ú\u0006â_2~wêó\u007fâ\u000esì¶Å;cÿõÆ3z\u0091\"Á¿@+ø\u008bÂÞÌ>\u0001\u008b.=íà8\u0014ß\u000b\u0093¾Yàrì¾\u0099¨3\u0004ªV\u0018\u000f¸å\u0010úwÃ\u0015+\u0011Ôx5Öi\t%3°\u0082¸ÚÝ¯¿\u0002Yª$ùDB\r\u0010µ¯\u001fÿí\u001dFeö+1Ã)à\u000f\u0015\u0010\u008c\\\u0018ÆÛüÁ\u0081ì©©ËÇí,p(8*ýå\u001cS\u0088wW\"\u0091¿\u001b^\u0014¯7ý´^« \u001bÙ*\rL\r\u007f\b°°E¸\u0014ÕÜÁ&û8Qï½\u0081\u0010ì?_I\u000fk\u0003\nK\u0094Áv\u008c¥/\be['÷\u0092\tÜ@\tµ\u0091Î\u001d;2¦[Oz\u009f.mô\u008f)&8Í½3Ý²gNð \u001cß)1Ì}\u0084ÚBqÌPì\u009e] ×áú£âd\r\u000f]½Ò,ZôÓ÷8E\u0014²Jå\u0086¶,GPM\u00017\u0006\u008bÛx1xnÃ\"2K»\t\rX8¾\rÓ\u009cÂY/\u008f_f×@\r5Ø±£%\u0083X\u0089º`\ttCH \u0005^3¯|\u0094iLÎ\u0018ú4¦ÒPC1»£\u0007\u0011ê=e3)©Gý¡§\u0082\u0018j\u0004\bFÊ\u0006^©i/-ÕvçR-\u0084\u001d\u0093Lýs\"|8@\u009f\u0098\u007f¬K9v\n\u008c%I\rÖ\u000fü\u0011\u007f\u0014ÿæã\u0085\u0013>Wù\\\rkÚ\u008f\u0091µ3cú\u0013tª=\u0089ò\u0096\u0088\u009fÒ3Ù^©\u0080Õ\u008bße"
         .length();
      char var16 = ' ';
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
                     c = new String[20];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "å\u00816X\u0088\u0085Ñ\u008cb\u009f&lÒM;Á";
                     int var5 = "å\u00816X\u0088\u0085Ñ\u008cb\u009f&lÒM;Á".length();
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
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u000fX\u0013\u0090R\u0092ï\u001f:Íá¢G\u0015\u009bi";
                                 var5 = "\u000fX\u0013\u0090R\u0092ï\u001f:Íá¢G\u0015\u009bi".length();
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

                  var17 = "«Ïê\u001c\u0099\u001d/[aBõ\u0080Û_}°§*\"bXuUAïùûT\u0093oZH\u000e*\t\bV±QCY[×\u0089eoN\u0002ÿ\")>©n\u009f\u0083Ò\u0013ÛCT\u0099\u0097]ÚÄ-ì«\u009ddû6RôÿO3]\u0013XÌ¯Â\u0017\u0017·\u009aü0¡¨Ì)\u0088$-\nZ\r\u0002dOa¾\u0012;×@\u0003\u000f\u00885ê·ÛÏ\u008ef¡\u0019ö\u00072Óê\u001e\u0098{úc\u0015\u0094»PÄþ\u009c\u0096Î\u0012\u0084ÞD\u0082\u0099\u0090±j¢Z3\f7\u0004lÞo\u0013^£s«\u009fùøã\u0083m";
                  var19 = "«Ïê\u001c\u0099\u001d/[aBõ\u0080Û_}°§*\"bXuUAïùûT\u0093oZH\u000e*\t\bV±QCY[×\u0089eoN\u0002ÿ\")>©n\u009f\u0083Ò\u0013ÛCT\u0099\u0097]ÚÄ-ì«\u009ddû6RôÿO3]\u0013XÌ¯Â\u0017\u0017·\u009aü0¡¨Ì)\u0088$-\nZ\r\u0002dOa¾\u0012;×@\u0003\u000f\u00885ê·ÛÏ\u008ef¡\u0019ö\u00072Óê\u001e\u0098{úc\u0015\u0094»PÄþ\u009c\u0096Î\u0012\u0084ÞD\u0082\u0099\u0090±j¢Z3\f7\u0004lÞo\u0013^£s«\u009fùøã\u0083m"
                     .length();
                  var16 = 'P';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6843;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_F523E6", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F523E6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22689;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_F523E6", var14);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F523E6" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 18;
               case 1 -> 16;
               case 2 -> 37;
               case 3 -> 7;
               case 4 -> 15;
               case 5 -> 63;
               case 6 -> 3;
               case 7 -> 0;
               case 8 -> 43;
               case 9 -> 42;
               case 10 -> 61;
               case 11 -> 29;
               case 12 -> 1;
               case 13 -> 8;
               case 14 -> 26;
               case 15 -> 49;
               case 16 -> 44;
               case 17 -> 36;
               case 18 -> 25;
               case 19 -> 14;
               case 20 -> 62;
               case 21 -> 60;
               case 22 -> 4;
               case 23 -> 6;
               case 24 -> 45;
               case 25 -> 22;
               case 26 -> 51;
               case 27 -> 53;
               case 28 -> 40;
               case 29 -> 19;
               case 30 -> 59;
               case 31 -> 56;
               case 32 -> 17;
               case 33 -> 12;
               case 34 -> 28;
               case 35 -> 11;
               case 36 -> 34;
               case 37 -> 33;
               case 38 -> 57;
               case 39 -> 31;
               case 40 -> 47;
               case 41 -> 24;
               case 42 -> 39;
               case 43 -> 27;
               case 44 -> 58;
               case 45 -> 13;
               case 46 -> 52;
               case 47 -> 32;
               case 48 -> 41;
               case 49 -> 9;
               case 50 -> 23;
               case 51 -> 20;
               case 52 -> 50;
               case 53 -> 10;
               case 54 -> 21;
               case 55 -> 55;
               case 56 -> 30;
               case 57 -> 46;
               case 58 -> 54;
               case 59 -> 35;
               case 60 -> 2;
               case 61 -> 48;
               case 62 -> 5;
               default -> 38;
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
      j[0] = "aPmFVi}Jo\u001aL}mI$\u000bKnk\fy\rPhgLmFwyzVc\u0006C";
      j[1] = "\u0011#\u0004\u0012`c\u001a,\u0015]\u0001m\u0011'\u0011\u0007";
      j[2] = "6FuG@E*\\w\u001bZQ:_<\n^Y<ZfG[])X<#";
      j[3] = ",TGR\t\u0012,TP\u000e\u0005\u001d6\u001fP\u0010\u0005\b1n\u0002IU";
      j[4] = "p8~h\u001enl\"|4\u0004z|!7%\u0003izdj#\u0018ov$~h.tp&|'\u0002Hz>m/\u0002|";
      j[5] = "Xr~gHFS}o($E]\u007fmg\b";
      j[6] = boolean.class;
      k[6] = "java/lang/Boolean";
      j[7] = "}JJZ8\u001c}J]\u00064\u0013g\u0001]\u00184\u0006`p\rEe";
      j[8] = "\u00076_|(4\u00076H $;\u001d}H>$.\u001a\f\u001far";
      j[9] = "\u0005*qz\u001dV\u00190s&\u0007B\t387\u0003J\u000f6bz\u000eS\u0003vQ8\u0000A\u000b4e";
      j[10] = "FuyF\u0015HZo{\u001a\u000f\\Jl0\u000b\u000bTLijF\u000ePYk0ɰ";
      j[11] = int.class;
      k[11] = "java/lang/Integer";
      j[12] = "jy#F\u001cqvc!\u001a\u0006ef`j\u000b\u0001v`%7\r\u001aple#F\"mv\u007f\u0017\r\u001aple#";
      j[13] = "\r.\u0014W&n\u00114\u0016\u000b<z\u00017]\u001a8r\u00072\u0007W=v\u00120]в";
      j[14] = "0.\"\"6},4 ~,i<7ko+z:r6i0|62\"\"\u0001f*1\u0016i0|62\"";
      j[15] = "\u0016u\u0003*=M\u0016u\u0014v1B\f>\u0014h1W\u000bOF3i\u001d";
      j[16] = "1\u0004E\u000b,L1\u0004RW C+ORI V,>\u0000\u0012x\u0017";
      j[17] = "\u0001\u0012,^\u001a\u001b(+0D\u0018G2? GSV5,&\u0002\u000eP.**B\u001a\u001b\t;7X\u0014[=e";
      j[18] = void.class;
      k[18] = "java/lang/Void";
      j[19] = "i*%\b1\u0007b%4GV\u0005w.4\fm";
      j[20] = "\u0011\b\u0006KB\\\r\u0012\u0004\u0017XH\u001d\u0011O\u0006_[\u001bT\u0012\u0000D]\u0017\u0014\u0006K~\\\u0012\u00162\u0000D]\u0017\u0014\u0006";
      j[21] = "\b2MzB\u0000\u0014(O&X\u0014\u0004+\u00047\\\u001c\u0002.^zY\u0018\u0017,\u0004¯";
      j[22] = "{B\u0000(F\u0011gX\u0002t\\\u0005w[IeX\rq^\u0013(]\td\\Iɚ";
      j[23] = "@mU\u0012K\u0014^eO],\u0015O~B\u0007\n\u0013";
      j[24] = "a(0\u001b}+}22Gg?m1yV`,kt$P{*g40\u001bA+c82G\\;z.>[h";
      j[25] = "}\u0006\u001d6;Ia\u001c\u001fj!]q\u001fT{%Uw\u001a\u000e6Ж";
      j[26] = "]\u0003\u001c\u0016i|A\u0019\u001eJshQ\u001aU[w`W\u001f\u000f\u0016zy[_\u0018Wuo[\u0016Urhf\\2\u0014V}`U\u0004\tYo`]\u001f";
      j[27] = "\buBu\u00114\u0014o@)\u000b \u0004l\u000b8\f3\u0002)V>\u0011(\u0006kL!\u0006o.T@)\n \u000bn_:\u0001-\u0002";
      j[28] = "$!Dm\u0000%8;F1\u001a1(8\r \u001e9.=Wm\u001b=;?\rǝ";
      j[29] = "3\b\b\u0013EO-\u0000\u0012\\'S*\u001d";
      j[30] = "\u0004uIqZX\u0018oK-@L\bl\u0000<DD\u000eiZqI]\u0002)H:IY\u001euKqEB\u000frB:\u0006`\u0004c[3M";
      j[31] = "'^=sS\u0010\u000eg!iQL\u0014s1j\u001a]\u0013`7/G[\bf;oS\u0010/w&u]P\u001b)";
      j[32] = " S\u001b[Lt<I\u0019\u0007V`,JR\u0016Qs*\u000f\u001f\u001aSl.O\u0018[Ns B\u0019\u0006Mh!FR6Ql\"@\u0012\u0011ns B\u0019\u0006Mh!F/\u001cPj";
      j[33] = "c_JW+ChP[\u0018V[{WRQ";
      j[34] = "h2fm;Bt(d1!Vd+/ %^b.um(Gnnt7 [tnn!#Rd4rm\u001aTu/m/+Vu";
      j[35] = "\u001f(\u0003\u0006/K\u00032\u0001Z5_\u00131JK1W\u00154\u0010\u0006<N\u0019t\u0002M<J\u0005(\u0001\u00060Q\u0014/\bMss\u001f>\u0011D8}\u0011.\u0001O2L\t";
      j[36] = "x\u0010\u0002W\u000b>d\n\u0000\u000b\u0011*t\tK\u001a\u00169rL\f\u0017\r.e\u0004\u0004\u001a\u001c89+7\u001c\u001f.e\u0007\u000b\u001a\u001c*u\u000e\u0000";
      j[37] = "-\u0000\u0002\u0003c31\u001a\u0000_y'!\u0019KN}/'\u001c\u0011\u0003p6+\\\u0006B\u007f +\u0015Kn~($\u001b\u0002Xc'6\u001b\nC";
      j[38] = "\u001dD;=1c\u0018\u000b\u000b5so";
      j[39] = "&9m4u.:#oho:* $yk2,%~4n69'$ʚ";
      j[40] = "O0Y\u000fD\u0002Q8C@\f\u0002K2[\u0007\u0005\u0019\u000b\u0013@\u0001\u0006\u0012D?|\u001b\u001a\u0007I8J\u001c";
      j[41] = "S\n:}P=S\n-!\\2IA-?\\'N0yg\u000b";
      j[42] = "01i~{r01~\"w}*z~<wh-\u000b,g&(";
      j[43] = "wj;%\nskp9y\u0010g{srh\u0014o}v(%\u0019vq6)\u007f\u0011jk6\u0015e\u000ecvl3y\u0001Slq0x";
      j[44] = "'isbv^9ai->^#kqj7EcJlE-E.|ll6";
      j[45] = "\u00189o\u0001mw\u0004#m]wc\u0014 &Lpp\u0012e}[vn\u0004e\\Frg\u0005";
      j[46] = "fw3P@\u000efw$\fL\u0001|<$\u0012L\u0014{MvI\u001cT";
      j[47] = "QbHhT,Qb_4X#K)_*X6LX\u000eu\u000et";
      j[48] = ".1\u0016G\u007f\u0003.1\u0001\u001bs\f4z\u0001\u0005s\u00193\u000bTZ$";
      j[49] = "^02/\u0000\u001e^0%s\f\u0011D{%m\f\u0004C\nw7X@";
      j[50] = "SA`\u0004.\u0005B\nh\u0006Q\u0011I^t\b\u0006@\u0015\n*d-\u0010\u0019S ]0G\u0019\r";
      j[51] = "Ihc%qYD2<\u0015r^O\b\"\u007f@__/>stI#7!nfY\\+9(+2H- svUGl;{\u001b";
      j[52] = "NO\u001a^O\r\u001aPFI$\u001dKNXTc\r\"\u001a\u001a\u0004Y\u001bB\u0014W\u0005JcNO\u001a^O\r\u001aPFI$";
      j[53] = "\"/&<\u0015\u0013i+qvuӓ\u001b#&{M[ <,z\u001c";
      j[54] = ".\u001b\u001fUyP>R\u0014J\u001eZ0F\u0019KI\u000bn\u001a@'a\u00043Y\u001aCqM8F";
      j[55] = "$+E7\u001a\u00199|Ei*N9)\u0010;}\u001fgzOW\u001a\u001fe9\f7\u0014Rd*";
      j[56] = "}`\t0Z2\u007f'\u0013,#ɬ\u0010q\u0014*Js.e\u00108XL";
      j[57] = "#$fR]\u0019.~9bX\u001f5A3\u0006J\u001fIa$\rX\u000b+|`_7";
      j[58] = "\u001dY!O\u000b\u000b\u0012\u000e}\u0001{ī\"\u0007s\u0000\u0006\u0017B\t>\u0001\u0015o";
      j[59] = "=I88W\\vMor7Ǳ\u0004G$>^]eL88[";
      j[60] = "8PObR+k\u0012Qf\"%eOQnur;\u001c\f\u0002R2iZY\u007f\u001a(>\\";
      j[61] = ":$D\u0001n\u000b #GC\u0013\u0001+i\u0011>#Ewf\u0004^-\bvu|";
      j[62] = "^xFn,;Mt\\&M:R-N\u0017/+Z/\u001es,!G5\"|3?Y)Esr$QD";
      j[63] = "^\u0014F\u001f;{\u0013NB@IJ+?6<\rA4*}N+;\u000f\u0004\u0006\u0003q?P";
      j[64] = "\u0007qk16Y\u0002py}\f^[nr.eRb`r>a4\u0000c,&`\bXkrr\f";
      j[65] = "sa[\u0018\\c8e\fR<͢JiX_^k!a^\u0013C";
      j[66] = "n+n'\u000bZ7r4'4Wq%s4HQwHfc\bJj8j0PP\r";
      j[67] = "\u0016p83#z[*<lQl^oj7*\u0001Yll<(cD(>Smk\u001dwoo5cC#\u0003";
      j[68] = "/<Im\u00076/!N<z/x(Yh\u001b\"dN[\u007f\u0015+f,F;GD#$\u001fd\u0016x{,A0z";
      j[69] = "'r$\u0006_-=)d\u0005%}Bu/\u0002\u001co!ty\u000e\u0018Q$\"}X\u001b2%tq\\%";
      j[70] = "\u0019&A? b\u00032B(Rv\u00023A\u000e4l\b2E((ce)E#>}\u0003+X\"0\u0012Y>\u0003*>.\u00016]~R.\u000fn\\#nv\u00070\bOnx_1Us6p\u0001e9s8(\u00008\u0005+0vTTR1-t\b3]p6|e";
      j[71] = "ZJc\u0018KhD\\~\u0015 \u000bymU;zSZJc\u0018KhD\\~\u0015";
      j[72] = "\u001cg<\n\u000f\u0011Wck@o.%6 \u001c\u0003\u0014W6=\u001bR";
      j[73] = "\u001123|[E\n0rvf[\u000eg/h>N\u0014w!\u007ff\u0017P11k\u0006\u0019\u001d0\"\u0013ZMUi /\u0002E\u000b=L";
      j[74] = "\t&&y=[\f'45\u0007H[:&f@X2b11bZ\u000e:9o66\t&&y=[\f'45\u0007";
      j[75] = "4$\fas,(`L$\u0017x=<Mfl\u0015q7\f\u007f{))?R+\u0017";
      j[76] = "?\u000b]<lut\u000f\nv\fҩ\u0006Q\u000b>u}t\u0006\t!u";
      j[77] = "~\u001638s\\5\u0012dr\u0013ԤGLe:jT5\u001bg%j";
      j[78] = "!%y\u0019p0p'o@\u0012ΓA*p\u0018u9*{r\u000e,";
      j[79] = "YR\u000fu#]\u0012VX?Cһ`\bYw:U\u0012_[h:";
      j[80] = "3LR\u0015:\u00043QUDG\rnB`\u0018<\u0017i_Z\u0018;\u0007\u0003DO\u0003,\tzU[C*v3LR\u0015:\u00043QUDG";
      j[81] = "ntZn\"\u007f#.^1P[\u001fW=C\u0014E\u0004Ja?2??d\u001arh;`";
      j[82] = "ia$C\t9:#:Gy74~:O.`j)b#\u0002+%s!Y\u0013`-q";
      j[83] = ".-BY\n;e)\u0015\u0013j*\u0017vVC\f8i7JAWC-6LE\u0011=l*N\u001ej";
      j[84] = "wvn\u007f0\u0001<r95PϤN~aw:\u00196u~l/yr}:`<E*ud4P";
      j[85] = "B'\u0004XF)Nt\\B!?@iD$_'BvAFBc\u0010\u0019";
      j[86] = "|p9_\rs7tn\u0015mҼEoiZ\u00026'tk\u001b\b";
      j[87] = "C>qKQ\u0014\u0012<g\u00123˛#<hNR\u0006]>/TN\u007f";
      j[88] = "\u00163Y\u0007\u001a\u0017B,\u0005\u0010q\u0018\u001c*8\t\u0015\u0004\u0017VV_L\u0004\u00026X\u0012M\u0017z";
      j[89] = "cL[_}Cg@X\u0002\u000fȢ\u0001W\r\bk@|\f\u001cV?}";
      j[90] = "O0(-l\u0016^{ /\u0013\tY>8*\u007f;\b\u007f`t.l\b(b(\u007fPP <|\u0013";
      j[91] = "ce7,1L6n,p\t_j`6muH}T:juDa`,\u0016m[|r<iqC:?W}wZab0r6Ai\u000f";
      j[92] = "\u0019\u001bxC,\f\u0015H YK\u001c\u001f^\u0002R;\u0000v\u0019.\u0005.\u0010JA&[z|";
      j[93] = "Z\u001dP>N \t_N:>.\u0007\u0002N2iyYR\u0017^\u00038\u0002\r[.T=[\u0000";
      j[94] = "yTK\u0016\u000fhv\u0003\u0017X\u007fφF\n\u0019Y\u0002t&\u0004TX\u0011\f";
      j[95] = "-\u0001|GH\"f\u0005+\r(ɤ\u0014[*EQ*f\f(ZQ";
      j[96] = "S\u0000TxO\"H\u0002\u0015rr:@EFkr+SAMz\u0015$\u0012ZE\u0017";
      j[97] = "F\u0012+\u0002\b)M\r0\u0017h4B\u000f9\u000f\u0004\u0006\u0010BaYh;C\u0015=U\u0015`RKih";
      j[98] = "[\u001ev57GA\u0005a3\u000f\u000e=\u0003+76\u001c^\u0002};2\"[Tym1AZ\u0002ui\u000f";
      j[99] = ";\u001d4uG\u0006;\u00003$:\u001dg\u0003XgD\u001bd\u0016:z\u0000I\u000bS2#_\u00187\u000b:}\u000bt";
      j[100] = "cn8,\u001c,wj*>#Л\riz9A,\u007f!85H\u00121{y O.is't#";
      j[101] = "&3Mw'H:=\u0018~\u001d@2&2syB_#\u0005(fKf?Ah#/";
      j[102] = "_\u0002u\u0016?rBUuH\u000f%B\u0000 \u001aXt\u001cS}v\u007ft\u001bR9\u0007es\u0018\u0010";
      j[103] = "C4\u0007Np7\u0006g\u0010\r\u0014ə9=\u001cPn8UdE\nn\u0007";
      j[104] = "Ce@q\bZ\ba\u0017;hßzxA:\b\u0012Ce\u0016:V\"Fn\u0014n\u0004\u001e\u001efJ:h";
      j[105] = "\u00191<w[\u0012\u0012.'b;\u000f\u001d,.zW=Oap%;V\u001aj+q\u0007\u000e\u00124\u007f\u001d";
      j[106] = "\"Py7H,iT.}(ˇ\u001b\u0001e!D)i\u0001x&\u0015";
      j[107] = "fnY\\'}.t\u000eZKe{kTC'W,&\f\u001aK0)*I\\+>d+Z${?+jLDur*y4\u0014t=koT\u001a9<x\u0017K\u0014)rqs[]\"m\u0016fVN4p/oEE:\u0000}iKB&gr(PJK";
      j[108] = "g6F\u0014i+>wC\u0004\ns2K\u0013\u0007pv)+@Enr";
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
               var12 = D(89919536776781L, 0L);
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
               var23 = D(89919536776781L, 0L);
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
               var23 = D(89919536776781L, 0L);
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
         if (var8 != 'k' && var8 != 200 && var8 != 'r' && var8 != 'y') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'A') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'k') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 200) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'r') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_F523E6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
