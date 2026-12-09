package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2960;
import net.minecraft.class_9145;
import org.rusherhack.client.Ĩ;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_B31D24 extends ToggleableModule {
   private final BooleanSetting Ⱦ;
   private final HashMap<class_9145<?>, BooleanSetting> ϝ;
   private final BooleanSetting Ғ;
   private final BooleanSetting ŝ;
   private final HashMap<class_9145<?>, BooleanSetting> ϓ;
   private final BooleanSetting ր;
   public static Module_B31D24 û;
   private final BooleanSetting ƥ;
   private final StringSetting ӊ;
   private final StringSetting Ě;
   private static final long a = C_D10D50.a(-1629132847393620799L, -4173801454835416481L, MethodHandles.lookup().lookupClass()).a(33203538001731L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[86];
   private static final String[] g = new String[86];

   public Module_B31D24() {
      long var1 = a ^ 46036556944000L;
      Module_B31D24 var4 = this;
      long var10000 = -2020722989372836113L;
      int var15 = C_95FCAA.ǘ();
      int var10002 = 3 >> 1;
      int var10018 = 22786;
      long var10019 = 3786002372902732296L ^ var1;
      String var138 = C_A4B63F.U("^HkOOG|MzR");
      short var145 = 22340;
      long var10020 = 8299742610522426445L ^ var1;
      var10020 = -2021736079865708236L;
      super(var138, "Allows you to cancel certain packets", ModuleCategory.MISC);
      short var155 = 26284;
      long var10021 = 4338588918297329056L ^ var1;
      var10021 = -2024158139108113819L;
      String var156 = C_A4B63F.U("bzDjA");
      int var164 = 3 >> 2;
      boolean var10023 = true;
      long var10022 = -2020257825970193623L;
      this.Ⱦ = new BooleanSetting(var156, Boolean.valueOf((boolean)var164));
      short var146 = 6654;
      var10020 = 2536395012712301299L ^ var1;
      var10020 = -2019949540935747849L;
      int var159 = 3 ^ 3;
      boolean var168 = true;
      var10021 = -2020257825970193623L;
      this.ր = new BooleanSetting("Clientbound", Boolean.valueOf((boolean)var159));
      var10018 = (short)29041;
      var10019 = 4949577466415966847L ^ var1;
      var10019 = -2024158139108113819L;
      String var140 = C_A4B63F.U("uzTiCmDpSqB");
      int var149 = 3 & 4;
      boolean var166 = true;
      var10020 = -2020257825970193623L;
      this.Ғ = new BooleanSetting(var140, Boolean.valueOf((boolean)var149));
      var10018 = (short)25144;
      var10019 = 5507101879233968447L ^ var1;
      var10019 = -2019949540935747849L;
      int var152 = 3 ^ 3;
      boolean var167 = true;
      var10020 = -2020257825970193623L;
      this.ƥ = new BooleanSetting_F12879(this, "Toggle All", Boolean.valueOf((boolean)var152));
      short var10017 = 32209;
      long var142 = 6962480961920394970L ^ var1;
      long var143 = -2024158139108113819L;
      String var137 = C_A4B63F.U("KIxAsC?gsJ");
      var10018 = 2 & 5;
      boolean var162 = true;
      var10019 = -2020257825970193623L;
      this.ŝ = new BooleanSetting_C65744(this, var137, Boolean.valueOf((boolean)var10018));
      short var10015 = 10454;
      long var10016 = 8838107916881605598L ^ var1;
      var10016 = -2019949540935747849L;
      this.Ě = new StringSetting("Search", "");
      short var10014 = 7937;
      long var134 = 7544491615266341895L ^ var1;
      long var135 = -2024158139108113819L;
      this.ӊ = new StringSetting(C_A4B63F.U("LC~T|N"), "");
      this.ϓ = new HashMap<>();
      this.ϝ = new HashMap<>();
      long var10009 = -2021936403171479921L;
      û = this;
      long var10008 = -2023563372566744607L;
      var10009 = -2023847191147355489L;
      var10009 = -2023634383786396004L;
      this.Ě.setParent(this.ր);
      long var10007 = -2022389010822696775L;
      var10008 = -2023847191147355489L;
      var10008 = -2023634383786396004L;
      this.ƥ.setParent(this.ր);
      long var10006 = -2020146779360924537L;
      var10007 = -2020289926352261557L;
      var10007 = -2023634383786396004L;
      this.ӊ.setParent(this.Ғ);
      long var10005 = -2021350937563524551L;
      var10006 = -2020289926352261557L;
      var10006 = -2023634383786396004L;
      this.ŝ.setParent(this.Ғ);
      long var10004 = -2023563372566744607L;
      int var63 = 3 ^ 3;
      boolean var88 = true;
      var10005 = -2021458416299454291L;
      this.Ě.setShouldSerialize((boolean)var63);
      var10005 = -2022389010822696775L;
      int var77 = 3 >> 2;
      boolean var98 = true;
      var10006 = -2021530528422549856L;
      this.ƥ.setShouldSerialize((boolean)var77);
      var10006 = -2020146779360924537L;
      int var91 = 3 & 4;
      boolean var105 = true;
      var10007 = -2021458416299454291L;
      this.ӊ.setShouldSerialize((boolean)var91);
      var10007 = -2021350937563524551L;
      int var101 = 5 >> 3;
      boolean var114 = true;
      var10008 = -2021530528422549856L;
      this.ŝ.setShouldSerialize((boolean)var101);
      long var10010 = -2023847191147355489L;
      var10010 = -2020397131015827712L;
      List var115 = this.ր.getSubSettings();
      int var123 = 2 & 5;
      boolean var10012 = true;
      long var130 = -2022389010822696775L;
      long var131 = -2019925215333981291L;
      var115.add(var123, this.ƥ);
      var10009 = -2023847191147355489L;
      var10009 = -2020397131015827712L;
      List var107 = this.ր.getSubSettings();
      int var118 = 5 >> 3;
      boolean var10011 = true;
      long var132 = -2023563372566744607L;
      long var133 = -2019925215333981291L;
      var107.add(var118, this.Ě);
      var10009 = -2020289926352261557L;
      var10009 = -2020397131015827712L;
      List var108 = this.Ғ.getSubSettings();
      int var121 = 3 ^ 3;
      var10011 = true;
      long var128 = -2021350937563524551L;
      long var129 = -2019925215333981291L;
      var108.add(var121, this.ŝ);
      var10008 = -2020289926352261557L;
      var10008 = -2020397131015827712L;
      List var102 = this.Ғ.getSubSettings();
      int var111 = 3 & 4;
      boolean var124 = true;
      var10010 = -2020146779360924537L;
      var10010 = -2019925215333981291L;
      var102.add(var111, this.ӊ);
      boolean var64 = true;
      Setting[] var45 = new Setting[var10002];
      boolean var65 = true;
      int var66 = 3 ^ 3;
      boolean var92 = true;
      var10006 = -2020705887244776749L;
      var45[var66] = this.Ⱦ;
      d<"î">(this, var45, -2023789410171575081L, var1);
      int var3 = var15;
      var10000 = -2021554008757268167L;
      long var10001 = -2020068261488825998L;
      Set var17 = C_21404A.ħ.entrySet();
      var10001 = -2023995114416568062L;
      Iterator var7;
      Iterator var18 = var7 = var17.iterator();

      while (true) {
         var10001 = -2024027593767172578L;
         if (var18.hasNext()) {
            var10001 = -2023497959450221481L;
            Entry var5;
            Entry var21 = var5 = (Entry)var7.next();
            var10001 = -2023665008378359198L;
            class_9145 var6 = (class_9145)var21.getKey();
            var10004 = -2024148596065445009L;
            class_2960 var10003 = var6.comp_2231();
            var10004 = -2023881190788042073L;
            String var50 = var10003.method_12832();
            int var69 = 2 & 5;
            boolean var94 = true;
            var10005 = -2020257825970193623L;
            BooleanSetting_985CF4 var10 = new BooleanSetting_985CF4(var4, var50, Boolean.valueOf((boolean)var69), var5);

            try {
               BooleanSupplier var33 = () -> {
                  long var2 = a ^ 131240297426483L;
                  long var10001x = -6963942099339543107L;
                  String var6x = var10.getDisplayName();
                  var10001x = -6969609625167835817L;
                  var6x = var6x.toLowerCase();
                  long var10002x = -6964388739934352046L;
                  var10002x = -6970881741624901653L;
                  String var9x = (String)this.Ě.getValue();
                  var10002x = -6969609625167835817L;
                  String var10x = var9x.toLowerCase();
                  var10002x = -6963651001097392891L;
                  return var6x.contains(var10x);
               };
               long var46 = -2023244402560700186L;
               var10.setVisibility(var33);
               long var47 = -2023367308962775710L;
               var10004 = -2020917746788748920L;
               var4.ϓ.put(var6, var10);
               var10001 = -2023847191147355489L;
               BooleanSetting var22 = var4.ր;
               int var51 = 3 >> 1;
               Setting[] var35 = new Setting[3 >> 1];
               boolean var52 = true;
               int var53 = 3 & 4;
               boolean var79 = true;
               var35[var53] = var10;
               d<"î">(var22, var35, -2021330348604275864L, var1);
               var18 = var7;
               if (var3 == 0) {
                  continue;
               }
               break;
            } catch (class_151 var9) {
               var10001 = -2020447004775176778L;
               throw a(var9);
            }
         }

         var10000 = -2021652588134776806L;
         var10001 = -2020068261488825998L;
         Set var20 = C_21404A.Ћ.entrySet();
         var10001 = -2023995114416568062L;
         var18 = var20.iterator();
         break;
      }

      var7 = var18;

      while (true) {
         var10001 = -2024027593767172578L;
         if (!var18.hasNext()) {
            Runnable var25 = () -> {
               long var1x = a ^ 137850070576793L;
               long var10001x = 6913180677443673734L;
               var10001x = 6912830825402200857L;
               List var10000x = this.ր.getSubSettings();
               Function var5x = Setting::getDisplayName;
               long var10002x = 6915105799941282190L;
               Comparator var6x = Comparator.comparing(var5x);
               var10002x = 6915059862617594427L;
               var10000x.sort(var6x);
               var10001x = 6912789604590129746L;
               var10001x = 6912830825402200857L;
               var10000x = this.Ғ.getSubSettings();
               Function var9x = Setting::getDisplayName;
               var10002x = 6915105799941282190L;
               Comparator var10x = Comparator.comparing(var9x);
               var10002x = 6915059862617594427L;
               var10000x.sort(var10x);
            };
            var10001 = -2020107553816322881L;
            Ĩ.Մ(var25);
            int var59 = 1;
            Setting[] var44 = new Setting[2];
            var59 = (boolean)1;
            var59 = 3 ^ 3;
            boolean var82 = true;
            var10005 = -2023847191147355489L;
            var44[var59] = var4.ր;
            var59 = 5 >> 2;
            int var84 = 5 >> 2;
            var10005 = -2020289926352261557L;
            var44[var59] = var4.Ғ;
            d<"î">(var4, var44, -2023789410171575081L, var1);
            break;
         }

         var10001 = -2023497959450221481L;
         Entry var12;
         Entry var23 = var12 = (Entry)var7.next();
         var10001 = -2023665008378359198L;
         class_9145 var13 = (class_9145)var23.getKey();
         var10004 = -2024148596065445009L;
         class_2960 var54 = var13.comp_2231();
         var10004 = -2023881190788042073L;
         String var55 = var54.method_12832();
         int var73 = 5 >> 3;
         boolean var95 = true;
         var10005 = -2020257825970193623L;
         BooleanSetting_6070EA var11 = new BooleanSetting_6070EA(var4, var55, Boolean.valueOf((boolean)var73), var12);

         try {
            BooleanSupplier var40 = () -> {
               long var2 = a ^ 121460909985801L;
               long var10001x = -6818165450127424633L;
               String var6x = var11.getDisplayName();
               var10001x = -6810320236285234323L;
               var6x = var6x.toLowerCase();
               long var10002x = -6809521129310278130L;
               var10002x = -6811576967664844335L;
               String var9x = (String)this.ӊ.getValue();
               var10002x = -6810320236285234323L;
               String var10x = var9x.toLowerCase();
               var10002x = -6816693485553200321L;
               return var6x.contains(var10x);
            };
            long var48 = -2023244402560700186L;
            var11.setVisibility(var40);
            long var49 = -2022248050035503931L;
            var10004 = -2020917746788748920L;
            var4.ϝ.put(var13, var11);
            var10001 = -2020289926352261557L;
            BooleanSetting var24 = var4.Ғ;
            int var56 = 4 ^ 5;
            Setting[] var42 = new Setting[4 ^ 5];
            boolean var57 = true;
            int var58 = 5 >> 3;
            boolean var81 = true;
            var42[var58] = var11;
            d<"î">(var24, var42, -2021330348604275864L, var1);
            if (var3 != 0) {
               break;
            }

            var18 = var7;
         } catch (class_151 var8) {
            var10001 = -2020447004775176778L;
            throw a(var8);
         }
      }
   }

   @Subscribe
   private void ª(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B31D24.a J
      // 003: ldc2_w 8025278486457
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1814646723834517175
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.Ӆ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -1815140220371653774
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_B31D24.Ғ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -1817198133073836447
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -1816835935090473277
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: ifne 047
      // 039: return
      // 03a: ldc2_w -1815864664645459825
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast net/minecraft/class_151
      // 043: invokestatic org/rusherhack/client/impl/Module_B31D24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 046: athrow
      // 047: aload 1
      // 048: ldc2_w -1816857304386253266
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 051: astore 0
      // 052: aload 5
      // 054: ldc2_w -1813078667418908164
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: getfield org/rusherhack/client/impl/Module_B31D24.ϝ Ljava/util/HashMap;
      // 05d: aload 0
      // 05e: ldc2_w -1814259389879565671
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: invokeinterface net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145; 1
      // 069: ldc2_w -1815732672563653996
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 072: iload 4
      // 074: ifeq 0c3
      // 077: ifne 08b
      // 07a: goto 08a
      // 07d: ldc2_w -1815864664645459825
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: checkcast net/minecraft/class_151
      // 086: invokestatic org/rusherhack/client/impl/Module_B31D24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 089: athrow
      // 08a: return
      // 08b: aload 5
      // 08d: ldc2_w -1813078667418908164
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: getfield org/rusherhack/client/impl/Module_B31D24.ϝ Ljava/util/HashMap;
      // 096: aload 0
      // 097: ldc2_w -1814259389879565671
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: invokeinterface net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145; 1
      // 0a2: ldc2_w -1815973758832377802
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0ab: checkcast org/rusherhack/core/setting/BooleanSetting
      // 0ae: ldc2_w -1817198133073836447
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b7: checkcast java/lang/Boolean
      // 0ba: ldc2_w -1816835935090473277
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c3: iload 4
      // 0c5: ifeq 10b
      // 0c8: ifeq 16b
      // 0cb: goto 0db
      // 0ce: ldc2_w -1815864664645459825
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/Module_B31D24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: aload 5
      // 0dd: ldc2_w -1816028026866233366
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getfield org/rusherhack/client/impl/Module_B31D24.Ⱦ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e6: ldc2_w -1817198133073836447
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ef: checkcast java/lang/Boolean
      // 0f2: ldc2_w -1816835935090473277
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0fb: goto 10b
      // 0fe: ldc2_w -1815864664645459825
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: checkcast net/minecraft/class_151
      // 107: invokestatic org/rusherhack/client/impl/Module_B31D24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10a: athrow
      // 10b: ifeq 15b
      // 10e: aload 0
      // 10f: ldc2_w -1814259389879565671
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: invokeinterface net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145; 1
      // 11a: ldc2_w -1814412981234442666
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: invokevirtual net/minecraft/class_9145.comp_2231 ()Lnet/minecraft/class_2960;
      // 123: ldc2_w -1815619640405927815
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 12c: sipush 19972
      // 12f: ldc2_w 8746749041964372018
      // 132: lload 2
      // 133: lxor
      // 134: pop2
      // 135: pop
      // 136: ldc_w "Cancelled "
      // 139: swap
      // 13a: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 13f: ldc2_w -1812997444499749132
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: checkcast java/lang/String
      // 148: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 14b: goto 15b
      // 14e: ldc2_w -1815864664645459825
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: checkcast net/minecraft/class_151
      // 157: invokestatic org/rusherhack/client/impl/Module_B31D24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15a: athrow
      // 15b: aload 1
      // 15c: bipush 5
      // 15d: bipush 2
      // 15e: ishr
      // 15f: dup
      // 160: dup
      // 161: pop2
      // 162: ldc2_w -1816642112512685885
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 16b: return
   }

   @Subscribe
   private void ʃ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B31D24.a J
      // 003: ldc2_w 7703809347783
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6794843344096119640
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_95FCAA.ǘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -6796222741110120232
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_B31D24.ր Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -6794239001328893665
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -6793876734626577987
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: ifne 047
      // 039: return
      // 03a: ldc2_w -6795156714240743439
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast net/minecraft/class_151
      // 043: invokestatic org/rusherhack/client/impl/Module_B31D24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 046: athrow
      // 047: aload 1
      // 048: ldc2_w -6793898130733168304
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 051: astore 0
      // 052: aload 5
      // 054: ldc2_w -6796880750371340507
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: getfield org/rusherhack/client/impl/Module_B31D24.ϓ Ljava/util/HashMap;
      // 05d: aload 0
      // 05e: ldc2_w -6796929097587915289
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: invokeinterface net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145; 1
      // 069: ldc2_w -6795025238593923606
      // 06c: lload 2
      // 06d: pop2
      // 06e: pop2
      // 06f: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 072: iload 4
      // 074: ifne 0c3
      // 077: ifne 08b
      // 07a: goto 08a
      // 07d: ldc2_w -6795156714240743439
      // 080: lload 2
      // 081: pop2
      // 082: pop2
      // 083: checkcast net/minecraft/class_151
      // 086: invokestatic org/rusherhack/client/impl/Module_B31D24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 089: athrow
      // 08a: return
      // 08b: aload 5
      // 08d: ldc2_w -6796880750371340507
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: getfield org/rusherhack/client/impl/Module_B31D24.ϓ Ljava/util/HashMap;
      // 096: aload 0
      // 097: ldc2_w -6796929097587915289
      // 09a: lload 2
      // 09b: pop2
      // 09c: pop2
      // 09d: invokeinterface net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145; 1
      // 0a2: ldc2_w -6795266418581190840
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0ab: checkcast org/rusherhack/core/setting/BooleanSetting
      // 0ae: ldc2_w -6794239001328893665
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0b7: checkcast java/lang/Boolean
      // 0ba: ldc2_w -6793876734626577987
      // 0bd: lload 2
      // 0be: pop2
      // 0bf: pop2
      // 0c0: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0c3: iload 4
      // 0c5: ifne 10b
      // 0c8: ifeq 16b
      // 0cb: goto 0db
      // 0ce: ldc2_w -6795156714240743439
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/impl/Module_B31D24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: aload 5
      // 0dd: ldc2_w -6795320042336401260
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: getfield org/rusherhack/client/impl/Module_B31D24.Ⱦ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0e6: ldc2_w -6794239001328893665
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ef: checkcast java/lang/Boolean
      // 0f2: ldc2_w -6793876734626577987
      // 0f5: lload 2
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0fb: goto 10b
      // 0fe: ldc2_w -6795156714240743439
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: checkcast net/minecraft/class_151
      // 107: invokestatic org/rusherhack/client/impl/Module_B31D24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 10a: athrow
      // 10b: ifeq 15b
      // 10e: aload 0
      // 10f: ldc2_w -6796929097587915289
      // 112: lload 2
      // 113: pop2
      // 114: pop2
      // 115: invokeinterface net/minecraft/class_2596.method_65080 ()Lnet/minecraft/class_9145; 1
      // 11a: ldc2_w -6795956797625099992
      // 11d: lload 2
      // 11e: pop2
      // 11f: pop2
      // 120: invokevirtual net/minecraft/class_9145.comp_2231 ()Lnet/minecraft/class_2960;
      // 123: ldc2_w -6794911751437574393
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 12c: sipush 12027
      // 12f: ldc2_w 4209482832203773880
      // 132: lload 2
      // 133: lxor
      // 134: pop2
      // 135: pop
      // 136: ldc_w "Cancelled "
      // 139: swap
      // 13a: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 13f: ldc2_w -6797919603782024822
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: checkcast java/lang/String
      // 148: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Ljava/lang/String;)V
      // 14b: goto 15b
      // 14e: ldc2_w -6795156714240743439
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: checkcast net/minecraft/class_151
      // 157: invokestatic org/rusherhack/client/impl/Module_B31D24.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15a: athrow
      // 15b: aload 1
      // 15c: bipush 2
      // 15d: bipush 3
      // 15e: ixor
      // 15f: dup
      // 160: dup
      // 161: pop2
      // 162: ldc2_w -6793682432086978627
      // 165: lload 2
      // 166: pop2
      // 167: pop2
      // 168: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 16b: return
   }

   static {
      b();
      long var0 = a ^ 70604132298160L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[11];
      int var7 = 0;
      String var6 = "G\u0085Ý\u001cBG.\u0096à\u0094:féøú\u001e!Ë\u0011\u0019^½ãF +\u0003¤Fß\u0093sw\u0080E±\u009b²¥@ÄÅ\u008bmõ÷_è·mz\u0004\\\u0094 £-\u0010×º\u0013]\u0012\u0096ù\u0099¦gjI-C®\u001b ñÛ~!hiÅR\u0011ßßi,<n?\u000f\u0099W/¾Åc\u0090\u008c\\\bw»þ\u008f2\u0018Mò»ÀL;\u001a SÚ\u0095;@\t®Ý¼ë14d¤ß. \u000bk$\u0099×8Ëõy\t³\t\u0097Ìc;×÷P\u009cüâ7Y9;\\gì\u001fW\b\u0010Vå\u00963í\u0097@\\xÊÙ?ú5\rb@þ§+Ib/ê¹Köä\u000bÓ\u0085Ê\u0095´\u008fö\u009fþ\u0001Ê£jÂ½0þ£ÁÏ\u0011\u007fÜç\u0084\u009fH\u008a\u00ad\u0015q\u0090Ánï]ÎyH³Õ'N\u0002\u001b\u009b{©ý7ÎÎ\u0010õç\u0098Gú\u001f\u009a¹I ³,\u001cäï\u001a";
      int var8 = "G\u0085Ý\u001cBG.\u0096à\u0094:féøú\u001e!Ë\u0011\u0019^½ãF +\u0003¤Fß\u0093sw\u0080E±\u009b²¥@ÄÅ\u008bmõ÷_è·mz\u0004\\\u0094 £-\u0010×º\u0013]\u0012\u0096ù\u0099¦gjI-C®\u001b ñÛ~!hiÅR\u0011ßßi,<n?\u000f\u0099W/¾Åc\u0090\u008c\\\bw»þ\u008f2\u0018Mò»ÀL;\u001a SÚ\u0095;@\t®Ý¼ë14d¤ß. \u000bk$\u0099×8Ëõy\t³\t\u0097Ìc;×÷P\u009cüâ7Y9;\\gì\u001fW\b\u0010Vå\u00963í\u0097@\\xÊÙ?ú5\rb@þ§+Ib/ê¹Köä\u000bÓ\u0085Ê\u0095´\u008fö\u009fþ\u0001Ê£jÂ½0þ£ÁÏ\u0011\u007fÜç\u0084\u009fH\u008a\u00ad\u0015q\u0090Ánï]ÎyH³Õ'N\u0002\u001b\u009b{©ý7ÎÎ\u0010õç\u0098Gú\u001f\u009a¹I ³,\u001cäï\u001a"
         .length();
      char var5 = 24;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     b = var9;
                     c = new String[11];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "^D£\u000bÅÒ¶\u0011\u0019JI\u001eô\u0003ª»í±%5ýi\u0097@ô§ª¥$ok9\u0018\u0088ìbþ{\"W\u0094{+£nX[\u0094\u0094´xó±\u0001Ø{õ";
                  var8 = "^D£\u000bÅÒ¶\u0011\u0019JI\u001eô\u0003ª»í±%5ýi\u0097@ô§ª¥$ok9\u0018\u0088ìbþ{\"W\u0094{+£nX[\u0094\u0094´xó±\u0001Ø{õ".length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30965;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_B31D24", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B31D24" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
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
               case 0 -> 54;
               case 1 -> 4;
               case 2 -> 59;
               case 3 -> 50;
               case 4 -> 0;
               case 5 -> 1;
               case 6 -> 56;
               case 7 -> 9;
               case 8 -> 17;
               case 9 -> 29;
               case 10 -> 24;
               case 11 -> 51;
               case 12 -> 22;
               case 13 -> 6;
               case 14 -> 40;
               case 15 -> 2;
               case 16 -> 41;
               case 17 -> 10;
               case 18 -> 57;
               case 19 -> 55;
               case 20 -> 15;
               case 21 -> 26;
               case 22 -> 16;
               case 23 -> 35;
               case 24 -> 18;
               case 25 -> 21;
               case 26 -> 19;
               case 27 -> 63;
               case 28 -> 62;
               case 29 -> 60;
               case 30 -> 43;
               case 31 -> 12;
               case 32 -> 38;
               case 33 -> 46;
               case 34 -> 52;
               case 35 -> 39;
               case 36 -> 30;
               case 37 -> 47;
               case 38 -> 42;
               case 39 -> 58;
               case 40 -> 8;
               case 41 -> 5;
               case 42 -> 28;
               case 43 -> 61;
               case 44 -> 3;
               case 45 -> 33;
               case 46 -> 49;
               case 47 -> 37;
               case 48 -> 13;
               case 49 -> 36;
               case 50 -> 20;
               case 51 -> 7;
               case 52 -> 48;
               case 53 -> 31;
               case 54 -> 32;
               case 55 -> 53;
               case 56 -> 27;
               case 57 -> 23;
               case 58 -> 14;
               case 59 -> 25;
               case 60 -> 45;
               case 61 -> 44;
               case 62 -> 34;
               default -> 11;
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

   private static void b() {
      f[0] = "PjF~\r\u0012[eW1p\nHb^x";
      f[1] = "*Wy1>=!Xh~_3*Sl$";
      f[2] = "`Q\n/Ug|K\bsOslHCbH`j\r\u001edSffM\n/tw{W\u0004o@";
      f[3] = "\fweVN`\u0010mg\nTt\u0000n,\u001bP|\u0006kvVUx\u0013i,\u000b";
      f[4] = ")Kx+$z5Qzw>n%R1f9}#\u0017l`\"{/Wx+\u0014`)Uzd8\\#Mkl8h";
      f[5] = "86f&54&>|iS !?]&k";
      f[6] = "\r\u007foE'{\u0011em\u0019=o\u0001f&\b9g\u0007c|E<c\u0012a&̗";
      f[7] = int.class;
      g[7] = "java/lang/Integer";
      f[8] = ")\u0013&w\u0015]5\t$+\u000fI%\no:\u000bA#\u000f5w\u0006X/O$/\u0002F2\u0012o7\u0002\\1\u000e32Im0\u0004/-7I%\n$-";
      f[9] = "77\u0000\u0001 \u000f77\u0017],\u0000-|\u0017C,\u0015*\rF\u001atP";
      f[10] = "(ps>f!(pdbj.2;d|j;5J>!?}";
      f[11] = "pDz2F\npDmnJ\u0005j\u000fmpJ\u0010m~<%\u001dS";
      f[12] = ".\u007f\n2\u00078.\u007f\u001dn\u000b744\u001dp\u000b\"3EO)[";
      f[13] = "\u000b;r.\u0014Y\u00004caxZ\u000e6a.T";
      f[14] = boolean.class;
      g[14] = "java/lang/Boolean";
      f[15] = "3\u0015+icJ/\u000f)5y^?\fb$~M9I)1tQ(I8>aZr\":\"\u007fK\u001f\u0006\"$tS0\u0006.+t";
      f[16] = void.class;
      g[16] = "java/lang/Void";
      f[17] = "JPy:\u0012!VJ{f\b5FI0w\f=@Lj:\u0001$L\fk`\t8V\f]|\u0001 pVwx\u0013";
      f[18] = "S\u0010|P/SO\n~\f5G_\t5\u001d2TYLh\u001b)RU\f|P\u000eRN\u000bu\u0019\u000eCH\u0016r\u0010:";
      f[19] = "E[uU|\u0002NTd\u001a\u0011\u0006NHPQ#\u001bJT`Q";
      f[20] = "\u0014Fk5\u00165\nNqzt)\rS";
      f[21] = "Rv#3&FL~9|K\\Ug4 iGWe";
      f[22] = "AZCX\u00165_RY\u0017^5EXAPW.\u0005}@W[4BT[";
      f[23] = "\u0001\u001e\u0013H?\u0018('\u000fR=D23\u001fQvU5 \u0019\u0014+S.&\u0015T?\u0018\t7\bN1X=i";
      f[24] = "<baok? xc3q+0{(\"u#6~rox::>`$x>&bcot%7ej$7\u0007<ts-|\t2dc&v8*";
      f[25] = "2)'aJ\u0003.3%=P\u0017>0n,T\u001f854aQ\u001b-7nѽ";
      f[26] = "FKK@V\u0004XCQ\u000f1\u0005IX\\U\u0017\u0003";
      f[27] = "pE\fD\u0007UnM\u0016\u000bOUtG\u000eLFN4f\u0015JEE{J)PYPvM\u001fW";
      f[28] = "\u0011kT,\u0012W\rqVp\bC\u001dr\u001da\fK\u001bwG,\u0001R\u00177Ug\u0001V\u000bkV,\rM\u001al_gNo\u0011}Fn\u0005";
      f[29] = "3$/\u0018oP\u001a\u001d3\u0002m\f\u0000\t#\u0001&\u001d\u0007\u001a%D{\u001b\u001c\u001c)\u0004oP;\r4\u001ea\u0010\u000fS";
      f[30] = "Br,\fI\u000f\\z6C*\u001bX7\u001f\u0003\u0013\bQ";
      f[31] = "9\b\\+d\u001c'\u0000Fd\u0019\f'";
      f[32] = "z\u0014\u0002+,Mf\u000e\u0000w6Yv\rKf2Qp\b\u0011+Ŷ";
      f[33] = "Iu-J\u001e\u0013Bz<\u0005b\nMz:I\\\u001a";
      f[34] = "~bt0arbxvl{fr{=}|ut>rpzjpdzq})P~zsrsx\u007f}";
      f[35] = "\u0017\bw\u0001e.\u000b\u0012u]\u007f:\u001b\u0011>L{2\u001d\u0014d\u0001~6\b\u0016>Ά";
      f[36] = "\u0014q76\u0010{\u0015\",ez0B7\u000bg\u001d6K'\u000bj\u0000*F/1u\u0017K\u001e:0zF!Hu<dzp\u0015,amJqF72\u0007";
      f[37] = "*\u0015SO1+%N\u0002_[0+Qg_<6\"AgR!*/I]M6Kw\\\\Bg!!\u0013P\\['~BLU;(%\u0013\\?";
      f[38] = "H-0#CaB)-*=ŉr*jt\fvB+9o_";
      f[39] = "w\u001eHQ!\u000b(G]V\u001d\u0006!KlQw4 [KM{\u00006'TMm\u000esHTA\u007fPMMYUz\u00127DJ\u0012po";
      f[40] = "4\u0007vDuOk^cCIDcBWP-Vc>sT3GdL`\u0007;+";
      f[41] = "nV4\u0010\u0003^cDeA8w@rB,WM<\u00152@Z_mD";
      f[42] = "\u001an\"Se]\u001f=gS\u0015мz68\u0001%\u000f\u0011\u007f4Wj";
      f[43] = "^v.C _[%kCPĒ>.4\u0011`\rUg8G/";
      f[44] = "\u001b>a-Ml\u001a~~y13K<W!Z?K<\u000fvA`\u00181c'XmK@";
      f[45] = "\u0017K\u007fa.oMN\u007fc\u0015<A\u0017cg|0x\u0019cwxV\u0017\u0001gw)<ANki\u0015";
      f[46] = ",jpd\u0016O&nmmhÁ\u0016l,4XLkf()Q";
      f[47] = "Nt\u00126u\u0005\u001fp\u00190K\u001bJw+e-\u000bJo\u0004a'`\u0016z\u0000qw\n@5\foK\nIr\u0007q1\u0003Z5\r\f";
      f[48] = "\u0001i\u0018\u000e\u0007AUd\u001e\u0014}տd?\u001c\u0010\u0006_\u001c2MS\u001c3\u000e7[\b\u0000I\u0007$\u001c\u0002}";
      f[49] = "|\u0018\u001bIR=5\u0014M\u0006b;!\u0003\\\b9;;\u007fCD\u00195w\u0014\\\u0015\u001cfG";
      f[50] = "=n\n[p\u00111n\u0013[\u000bA[~\f\u001beP7z\n\u000f\u000b\u0004\"f\u001bWg\u0000$ru";
      f[51] = "vgJ\u0001$#yv\u0012\u0005\\#wj{P\"8r6\u0005\u000f-+*\u0006\u0001\u0001&&qt\u0012R.Jqh\u0002\u000b!0x{E\u0001\\";
      f[52] = "\u000eQr0\b2Q\bg749Y\u0014V0^\rY\u0014q,R9Oh`,\u0005;L\u0001o=]?4";
      f[53] = "RoT\u0012\u0004rXkI\u001bzҕhh\u000eEKeXi]^\u0018";
      f[54] = "S\u0013\u000f\u0000\u001f|\t\u0016\u000f\u0002$;\u000bL\n\u0006c+b\u0019\u0006\u000bYy\bOI\u0007GES\u0013\u000f\u0000\u001f|\t\u0016\u000f\u0002$";
      f[55] = "p3\u00017g\u001az7\u001c>\u0019ҥJcYhi\r*l\u00029y";
      f[56] = "OI5}&SEM(tXȘuNo*iDEO<1:";
      f[57] = ".\u001b:2.^g\u0017l}\u001eZx\u0000\u0007xsOy\u0016uk G\u0015\u0006jxr_g\u00159p\u001e";
      f[58] = "]2j\u0017O\u0011Y4~y\u000e\u001ap,d\u0014\b6]0vy\u001b\u0004E%&\u0015\u001f\u0002QK";
      f[59] = "\u000f78!*h\u00053%(T|5;)\u007fk\u007fQm2.8\u0015\u0005z6.>qSag}T";
      f[60] = "x370h]1?a\u007fX]$2vi9P8\u0017gqXL..fj*_}&\n1)V>h`gfZ T";
      f[61] = "n\u0015\u001d\u0005 \u0004'\u0019KJ\u0010\u0017(\u000e O}\u00159\u0018R\\.\u001dU\bMO|\u0005'\u001b\u001eG\u0010\u00158\bL_b\u0006k\u0000 ";
      f[62] = "\u0002+Qocp\u0006-E\u0001 u\u000f/MF0\u001c\u0011?Zm4n\u0002lR\u00017e\u001a<\u001dm3c\u000eR";
      f[63] = "rc.\u0014Z5qz\u007f\u0011+ǕN#l\u0019B50|c\n\u001a\u0005";
      f[64] = "B\u00011\u0018FxI\u0014hE\u007fzN\u001fs \u0005qY\u0003eR\u0016\"Qo";
      f[65] = "nT\u0019EJ\"?M\u0014\u0016;+=XE\u001cW\u0019n\u0019\u001dK\u0003No\u0014\u0018\u0001F60ZG\u001e;";
      f[66] = "X\u0005t\u0002LcR\u0001i\u000b2υb\u0002s\u000f\u0002.\tK\u007fYM";
      f[67] = "4\u0017bH{(5Dy\u001b\u0011cbQ[\u0018jyeLa\u0018mi\u000fO9E)vmI{F{\u00184\u0017bH{(5Dy\u001b\u0011";
      f[68] = " \u000eH#\u0015`yF]dpd.XUd\fs9lYc\f\u007f%XO\u001f\u0013\u007f3V\np\u0013s!\b4u\u001eg$JN|\r .7";
      f[69] = "p\u0015f\u001cQHk\u0003'G2\u0017y\u0000]HCxn\u0011dIX\n}Bl%";
      f[70] = "{\u0007\rk\u0011\u000e$^\u0018l-\u0011,B*\u007fW\u0007'Br,\u0014\u0015<\u0002\u0016sM\u0000;>\u0018xT\r<D\u0011k\u0013\u0007A";
      f[71] = "\u000eO|={v\u0004Ka4\u0005ę4\u001f$buaT\u0010\u007f3e";
      f[72] = "\u000bw8o!F\u0000ba2\u0018B\u0003b@:h^j(w7e\u001e\u0000~8;{\"";
      f[73] = "`\u001fdW.Y\u007fNa\u0004\u001eSyOe]bU\u007f\"~Z \n<FuOyW\u0005";
      f[74] = "tk\u0005\\A\u0018)k\r\u0018|C&e\u0007E\u0010qr#W\u0019F&\"`\u0016LAJ&f\u0002\"";
      f[75] = ":U*\u0013\u001d80Q7\u001ac\u05cd\u0000RpDR/0S#_\u0001";
      f[76] = "F:DUb?E#\u0015P\u0013ӂzz\u0006Xz?\u0004%\tK\"\u000f";
      f[77] = "olg\u0005.&05r\u0002\u0012-8)T\u0019i:1<i>{'8Uq\u0001c,h9u\u0007wB";
      f[78] = " \u0002xO/N,\u000eh@\u0015-G\u0017x_{M+\u0013~K\u0015\u0019>\u000fo\u0013y\u001d8\u001b\u0001";
      f[79] = "\u000ecz\u001c:\u0002Q-%\u0003G\u0011V6?1}@\njGY5\u0018Ony\u00045\u0010\u000bS";
      f[80] = "\u001e\u0017T.\bo\u0014\u0013I'vƿ$\u0010\u000eyGx\u0014\u0011]b\u0014";
      f[81] = "\u0007vE5o'\u0003pQ[9,\bs]:40ncR*4,\u000e>\u000e58K_~T&n!\t1X8R";
      f[82] = ";^@MKh1Z]D5π\u0001YG@\u0005%j\u0010K\u0016J";
      f[83] = "8^\u000ebGub\u0018\nd-k)\u0002Ve-z*\u0012^$A~,\u00060sCj4\u001eJzP->c";
      f[84] = "l\u0012\n'lY=\u001b@uRYf\u0013Js(Sg\u00192t(\fx\u001fHt(X8v_~j\u000f?\u001d\u000ew ]\u0001";
      f[85] = "\u0004FVC\f+\u000bW\u000eGt9\u000e]\u001b.\u0019&Q\u001aYEH/\u001bHgD\u001a;\u000eZ\u001dM\t|\u0004'";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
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
               var12 = D(77326645103963L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(77326645103963L, 0L);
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
               var23 = D(77326645103963L, 0L);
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
         if (var8 != 201 && var8 != 205 && var8 != 'Q' && var8 != 'H') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 238) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 181) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 201) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 205) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B31D24" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
