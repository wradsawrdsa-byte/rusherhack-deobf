package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_2877;
import net.minecraft.class_3545;
import net.minecraft.class_437;
import net.minecraft.class_634;
import net.minecraft.class_7743;
import org.rusherhack.client.api.accessors.gui.IMixinAbstractSignEditScreen;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.screen.EventScreen;
import org.rusherhack.client.api.events.client.screen.EventScreen$Initialize;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;

public final class Module_374534 extends ToggleableModule {
   private long Module_B6AF48;
   private final BooleanSetting C_03DF;
   private final BooleanSetting Օ;
   private final StringSetting Ѩ;
   private final List<class_3545<class_2877, Long>> Ϡ;
   private final BooleanSetting Module_7A6F06;
   private final BooleanSetting Ǥ;
   private final StringSetting RusherhackImpl21;
   private final StringSetting ArgImpl;
   private final BooleanSetting BlockListSetting$4;
   private final StringSetting Rusherhack$123;
   private final BooleanSetting C_03E7;
   private final StringSetting ColorSetting$8;
   private final NumberSetting<Integer> ListItemContent$4;
   private static final Map e = new HashMap(13);

   private long Ԣ(String[] var1) {
      boolean var10004 = true;
      HashSet var11 = new HashSet(60);
      long var6 = 150L;
      int var10000 = RusherhackImpl33.RusherhackImpl10();
      int var10001 = 5 >> 3;
      int var10003 = 1;
      int var8 = var10001;
      String[] var17;
      int var9 = (var17 = var1).length;
      int var4 = var10000;
      String var18 = 3 & 4;
      boolean var10002 = true;
      String var10 = var18;

      while (true) {
         label46:
         while (true) {
            if (!(var18 < var9)) {
               var10001 = 5 >> 2;
               var10003 = 5 >> 2;
               if (var8 > var10001) {
                  var6 += 50L * var8;
               }

               return var6;
            }

            String var14;
            var18 = var14 = var17[var10];
            if (var4 == 0) {
               if (var18 == null) {
                  break;
               }

               var18 = var14;
               String.trim();
               String var15 = String.toLowerCase();
            }

            boolean var19 = String.isEmpty();
            if (var4 == 0) {
               if (var19) {
                  break;
               }

               var8++;
               Set.clear();
               int var16;
               int var12 = ((Object[])(var16 = (int)String.toCharArray())).length;
               HashSet var21 = 5 >> 3;
               boolean var10005 = true;
               HashSet var13 = var21;

               while (var21 < var12) {
                  var21 = var11;
                  Set.add(Character.valueOf((char)((Object[])var16)[var13++]));
                  if (var4 != 0) {
                     continue label46;
                  }
               }

               var6 = 50L + var11 * Set.size();
               break;
            }
         }

         var10++;
      }
   }

   @Subscribe
   private void oeaCommand(EventUpdate var1) {
      int var4;
      label49: {
         var4 = RusherhackImpl33.RusherhackImpl10();
         Module_374534 var8 = this;
         Boolean var10001 = (Boolean)Setting.getValue();
         List var10002 = Boolean.booleanValue();
         if (var4 == 0) {
            if (var10002 == false) {
               return;
            }

            var10002 = var8.Ϡ;
            if (var4 != 0) {
               break label49;
            }

            List.isEmpty();
         }

         if (var10002 != false) {
            return;
         }
      }

      Iterator var7 = List.iterator();

      while (Iterator.hasNext()) {
         class_3545 var5 = (class_3545)Iterator.next();
         class_2877 var6 = (class_2877)class_3545.method_15442();
         if (var4 == 0) {
            System.currentTimeMillis();
            long var10008 = (Long)class_3545.method_15441() - Long.longValue();
            if (var6 <= Ԣ(class_2877.method_12508())) {
               continue;
            }

            class_634.method_52787(var6);
            Iterator.remove();
         }

         if (var4 != 0) {
            break;
         }
      }
   }

   @Subscribe
   private void ҭ(EventScreen$Initialize var1) {
      int var4 = RusherhackImpl33.Ӆ();
      Module_374534 var5 = this;
      class_437 var12;
      class_437 var10001 = var12 = EventScreen.getScreen();
      if (var4 != 0) {
         if (!(var10001 instanceof class_7743)) {
            return;
         }

         var10001 = var12;
      }

      class_7743 var14 = (class_7743)var10001;
      Boolean var10002 = (Boolean)Setting.getValue();
      BooleanSetting var10003 = Boolean.booleanValue();
      if (var4 != 0) {
         if (var10003 != false) {
            IMixinAbstractSignEditScreen var13 = (IMixinAbstractSignEditScreen)var14;
            IMixinAbstractSignEditScreen.getMessages();
            int var10005 = 3 & 4;
            boolean var10007 = true;
            ((Object[])var10005)[var5.Ѩ] = (int)((String)Setting.getValue());
            IMixinAbstractSignEditScreen.getMessages();
            int var10009 = 3 & 5;
            ((Object[])(3 & 5))[var5.ColorSetting$8] = (int)((String)Setting.getValue());
            IMixinAbstractSignEditScreen.getMessages();
            boolean var10011 = true;
            ((Object[])2)[var5.RusherhackImpl21] = (Object)((String)Setting.getValue());
            IMixinAbstractSignEditScreen.getMessages();
            boolean var10013 = true;
            ((Object[])3)[var5.ArgImpl] = (Object)((String)Setting.getValue());
         }

         long var10 = System.currentTimeMillis();
         var5.Module_B6AF48 = var10;
         var10003 = var5.BlockListSetting$4;
         Boolean var10004 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10003 != false) {
         class_7743.method_25419();
      }
   }

   public Module_374534() {
      super(Scrollbar.$("y6H<]\u001dU)R"), PlayerMessage.$("%.\f(\u000e(\u000b \u001c(\u0007/\u001ba\u001c.H2\u0001&\u00062"), ModuleCategory.MISC);
      String var10009 = Scrollbar.$("\rS\"S<Y*o'[ O");
      int var10012 = 5 >> 2;
      this.Օ = new BooleanSetting(var10009, Boolean.valueOf((5 >> 2 != 0)));
      String var10008 = PlayerMessage.$(")4\u001c.;(\u000f/");
      int var20 = 5 >> 3;
      int var10011 = 1;
      this.Ǥ = new BooleanSetting(var10008, Boolean.valueOf((var20 != 0)));
      StringSetting var10005 = new StringSetting(Scrollbar.$("p'R+\r"), PlayerMessage.$("\n4\u0011a\u001a4\u001b)\r3\u0000 \u000b*"));
      int var10006 = 3 ^ 3;
      boolean var15 = true;
      var10005.Ѩ = StringSetting.setNameVisible((var10006 != 0));
      var10005 = new StringSetting(Scrollbar.$("p'R+\u000e"), PlayerMessage.$("\u001c.\f \u0011a\t5"));
      var10006 = 5 >> 3;
      boolean var16 = true;
      var10005.ColorSetting$8 = StringSetting.setNameVisible((var10006 != 0));
      var10005 = new StringSetting(Scrollbar.$("p'R+\u000f"), PlayerMessage.$("\u001a4\u001b)\r3\u0000 \u000b*F.\u001a&"));
      var10006 = 5 >> 3;
      boolean var17 = true;
      var10005.RusherhackImpl21 = StringSetting.setNameVisible((var10006 != 0));
      var10005 = new StringSetting(Scrollbar.$("p'R+\b"), PlayerMessage.$("\n4\u0011a\u001a4\u001b)\r3\u0000 \u000b*"));
      var10006 = 3 & 4;
      boolean var18 = true;
      var10005.ArgImpl = StringSetting.setNameVisible((var10006 != 0));
      String var10007 = Scrollbar.$("\u000fI:S\u001bL*]:Y");
      int var19 = 2 & 5;
      boolean var10010 = true;
      (new BooleanSetting(var10007, Boolean.valueOf((var19 != 0)))).C_03DF = BooleanSetting.setVisibility(() -> {
         int var3 = RusherhackImpl33.Ӆ();
         Boolean var10001 = (Boolean)Setting.getValue();
         if (!Boolean.booleanValue()) {
            int var4 = 4 ^ 5;
            return true ^ true;
         } else {
            boolean var10004 = true;
            return false;
         }
      });
      String var10014 = PlayerMessage.$("\u0000\u001d5\u0007\u0002\u0004.\u001b$");
      int var10015 = 3 >> 2;
      int var10017 = 1;
      this.BlockListSetting$4 = new BooleanSetting(var10014, Boolean.valueOf((var10015 != 0)));
      var10014 = Scrollbar.$("\n]:Y\u000fL>Y X");
      var10017 = 4 ^ 5;
      this.C_03E7 = new BooleanSetting(var10014, true ^ true);
      String var10013 = PlayerMessage.$("$(\u0006$");
      boolean var10016 = true;
      Integer var43 = 4;
      var10017 = 3 & 5;
      Integer var47 = 3 & 5;
      boolean var10018 = true;
      NumberSetting var23 = new NumberSetting<>(var10013, var43, var47, 4);
      NumberSetting.clampMin().ListItemContent$4 = NumberSetting.clampMax();
      StringSetting var28 = new StringSetting(Scrollbar.$("\bS<Q/H"), PlayerMessage.$("%\fE%\fl\u00118\u00118"));
      int var32 = 3 & 4;
      boolean var48 = true;
      var28.Rusherhack$123 = StringSetting.setNameVisible((var32 != 0));
      var10014 = Scrollbar.$("\u001dH<U-H");
      var10017 = 2 ^ 3;
      var23.Module_7A6F06 = new BooleanSetting(var10014, true ^ true);
      long var7 = System.currentTimeMillis();
      this.Module_B6AF48 = var7;
      this.Ϡ = new ArrayList<>();
      var10011 = true;
      Setting[] var21 = new Setting[6];
      var10011 = true;
      var10011 = 3 & 4;
      boolean var33 = true;
      var21[var10011] = this.Ѩ;
      int var34 = 3 >> 1;
      var21[3 >> 1] = this.ColorSetting$8;
      boolean var35 = true;
      var21[2] = this.RusherhackImpl21;
      boolean var36 = true;
      var21[3] = this.ArgImpl;
      boolean var37 = true;
      var21[4] = this.C_03DF;
      boolean var38 = true;
      var21[5] = this.BlockListSetting$4;
      Setting.addSubSettings(var21);
      int var29 = 1;
      Setting[] var22 = new Setting[2];
      var29 = true;
      var29 = 3 ^ 3;
      boolean var45 = true;
      var22[var29] = this.ListItemContent$4;
      int var46 = 3 & 5;
      var22[3 & 5] = this.Rusherhack$123;
      Setting.addSubSettings(var22);
      boolean var39 = true;
      Setting[] var27 = new Setting[4];
      boolean var40 = true;
      int var41 = 3 ^ 3;
      boolean var49 = true;
      var27[var41] = this.Օ;
      int var50 = 5 >> 2;
      var27[5 >> 2] = this.Ǥ;
      boolean var51 = true;
      var27[2] = this.C_03E7;
      var51 = true;
      var27[3] = this.Module_7A6F06;
      Module.registerSettings(var27);
   }

   @Subscribe
   private void Õ(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: Invalid argument: OBJECT
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.getZeroConstant(ConstExprent.java:614)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:391)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:256)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:147)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:135)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SecondaryFunctionsHelper.identifySecondaryFunctions(SecondaryFunctionsHelper.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:327)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/RusherhackImpl33.RusherhackImpl10 ()I
      // 003: istore 4
      // 005: aload 0
      // 006: astore 6
      // 008: aload 1
      // 009: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 00c: dup
      // 00d: astore 0
      // 00e: iload 4
      // 010: ifne 02e
      // 013: instanceof net/minecraft/class_2877
      // 016: ifeq 342
      // 019: goto 023
      // 01c: checkcast java/lang/Exception
      // 01f: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 022: athrow
      // 023: aload 0
      // 024: goto 02e
      // 027: checkcast java/lang/Exception
      // 02a: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 02d: athrow
      // 02e: checkcast net/minecraft/class_2877
      // 031: astore 5
      // 033: aload 6
      // 035: checkcast org/rusherhack/client/impl/Module_374534
      // 038: getfield org/rusherhack/client/impl/Module_374534.Ϡ Ljava/util/List;
      // 03b: invokestatic java/util/List.stream ()Ljava/util/stream/Stream;
      // 03e: aload 5
      // 040: astore 13
      // 042: aload 13
      // 044: invokedynamic test (Lnet/minecraft/class_2877;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/Module_374534.lambda$wrap$0 (Lnet/minecraft/class_2877;Ljava/lang/Object;)Z, (Ljava/lang/Object;)Z ]
      // 049: checkcast java/util/function/Predicate
      // 04c: invokestatic java/util/stream/Stream.anyMatch (Ljava/util/function/Predicate;)Z
      // 04f: iload 4
      // 051: ifne 073
      // 054: ifeq 062
      // 057: goto 061
      // 05a: checkcast java/lang/Exception
      // 05d: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 060: athrow
      // 061: return
      // 062: aload 6
      // 064: checkcast org/rusherhack/client/impl/Module_374534
      // 067: getfield org/rusherhack/client/impl/Module_374534.Ǥ Lorg/rusherhack/core/setting/BooleanSetting;
      // 06a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 06d: checkcast java/lang/Boolean
      // 070: invokestatic java/lang/Boolean.booleanValue ()Z
      // 073: iload 4
      // 075: ifne 1a2
      // 078: ifeq 191
      // 07b: goto 085
      // 07e: checkcast java/lang/Exception
      // 081: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 084: athrow
      // 085: aload 6
      // 087: checkcast org/rusherhack/client/impl/Module_374534
      // 08a: getfield org/rusherhack/client/impl/Module_374534.C_03DF Lorg/rusherhack/core/setting/BooleanSetting;
      // 08d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 090: checkcast java/lang/Boolean
      // 093: invokestatic java/lang/Boolean.booleanValue ()Z
      // 096: iload 4
      // 098: ifne 1a2
      // 09b: goto 0a5
      // 09e: checkcast java/lang/Exception
      // 0a1: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a4: athrow
      // 0a5: ifeq 191
      // 0a8: goto 0b2
      // 0ab: checkcast java/lang/Exception
      // 0ae: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0b1: athrow
      // 0b2: bipush 3
      // 0b3: bipush 2
      // 0b4: ishr
      // 0b5: bipush 1
      // 0b6: dup
      // 0b7: pop2
      // 0b8: dup
      // 0b9: istore 0
      // 0ba: aload 5
      // 0bc: invokestatic net/minecraft/class_2877.method_12508 ()[Ljava/lang/String;
      // 0bf: arraylength
      // 0c0: if_icmpge 191
      // 0c3: iload 0
      // 0c4: iload 4
      // 0c6: ifne 1a2
      // 0c9: goto 0d3
      // 0cc: checkcast java/lang/Exception
      // 0cf: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0d2: athrow
      // 0d3: iload 4
      // 0d5: ifne 18e
      // 0d8: goto 0e2
      // 0db: checkcast java/lang/Exception
      // 0de: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0e1: athrow
      // 0e2: tableswitch 168 0 3 37 77 113 147
      // 100: checkcast java/lang/Exception
      // 103: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 106: athrow
      // 107: aload 6
      // 109: bipush 0
      // 10a: ifne 172
      // 10d: checkcast org/rusherhack/client/impl/Module_374534
      // 110: getfield org/rusherhack/client/impl/Module_374534.Ѩ Lorg/rusherhack/core/setting/StringSetting;
      // 113: aload 5
      // 115: invokestatic net/minecraft/class_2877.method_12508 ()[Ljava/lang/String;
      // 118: iload 0
      // 119: aaload
      // 11a: checkcast java/lang/String
      // 11d: invokestatic org/rusherhack/core/setting/StringSetting.setValue (Ljava/lang/String;)V
      // 120: iload 4
      // 122: ifeq 18a
      // 125: goto 12f
      // 128: checkcast java/lang/Exception
      // 12b: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 12e: athrow
      // 12f: aload 6
      // 131: checkcast org/rusherhack/client/impl/Module_374534
      // 134: getfield org/rusherhack/client/impl/Module_374534.ColorSetting$8 Lorg/rusherhack/core/setting/StringSetting;
      // 137: aload 5
      // 139: invokestatic net/minecraft/class_2877.method_12508 ()[Ljava/lang/String;
      // 13c: iload 0
      // 13d: aaload
      // 13e: checkcast java/lang/String
      // 141: invokestatic org/rusherhack/core/setting/StringSetting.setValue (Ljava/lang/String;)V
      // 144: iload 4
      // 146: ifeq 18a
      // 149: goto 153
      // 14c: checkcast java/lang/Exception
      // 14f: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 152: athrow
      // 153: aload 6
      // 155: checkcast org/rusherhack/client/impl/Module_374534
      // 158: getfield org/rusherhack/client/impl/Module_374534.RusherhackImpl21 Lorg/rusherhack/core/setting/StringSetting;
      // 15b: aload 5
      // 15d: invokestatic net/minecraft/class_2877.method_12508 ()[Ljava/lang/String;
      // 160: iload 0
      // 161: aaload
      // 162: checkcast java/lang/String
      // 165: invokestatic org/rusherhack/core/setting/StringSetting.setValue (Ljava/lang/String;)V
      // 168: goto 18a
      // 16b: checkcast java/lang/Exception
      // 16e: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 171: athrow
      // 172: goto 109
      // 175: aload 6
      // 177: checkcast org/rusherhack/client/impl/Module_374534
      // 17a: getfield org/rusherhack/client/impl/Module_374534.ArgImpl Lorg/rusherhack/core/setting/StringSetting;
      // 17d: aload 5
      // 17f: invokestatic net/minecraft/class_2877.method_12508 ()[Ljava/lang/String;
      // 182: iload 0
      // 183: aaload
      // 184: checkcast java/lang/String
      // 187: invokestatic org/rusherhack/core/setting/StringSetting.setValue (Ljava/lang/String;)V
      // 18a: iinc 0 1
      // 18d: iload 0
      // 18e: goto 0ba
      // 191: aload 6
      // 193: checkcast org/rusherhack/client/impl/Module_374534
      // 196: getfield org/rusherhack/client/impl/Module_374534.C_03E7 Lorg/rusherhack/core/setting/BooleanSetting;
      // 199: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 19c: checkcast java/lang/Boolean
      // 19f: invokestatic java/lang/Boolean.booleanValue ()Z
      // 1a2: iload 4
      // 1a4: ifne 1d6
      // 1a7: ifeq 23d
      // 1aa: goto 1b4
      // 1ad: checkcast java/lang/Exception
      // 1b0: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1b3: athrow
      // 1b4: aload 6
      // 1b6: checkcast org/rusherhack/client/impl/Module_374534
      // 1b9: getfield org/rusherhack/client/impl/Module_374534.ListItemContent$4 Lorg/rusherhack/core/setting/NumberSetting;
      // 1bc: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1bf: checkcast java/lang/Integer
      // 1c2: invokestatic java/lang/Integer.intValue ()I
      // 1c5: bipush 3
      // 1c6: bipush 5
      // 1c7: iand
      // 1c8: dup
      // 1c9: dup
      // 1ca: pop2
      // 1cb: isub
      // 1cc: goto 1d6
      // 1cf: checkcast java/lang/Exception
      // 1d2: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 1d5: athrow
      // 1d6: istore 0
      // 1d7: aload 5
      // 1d9: invokestatic net/minecraft/class_2877.method_12508 ()[Ljava/lang/String;
      // 1dc: iload 0
      // 1dd: aaload
      // 1de: invokestatic java/lang/String.isEmpty ()Z
      // 1e1: ifeq 23d
      // 1e4: new java/text/SimpleDateFormat
      // 1e7: dup
      // 1e8: aload 6
      // 1ea: checkcast org/rusherhack/client/impl/Module_374534
      // 1ed: getfield org/rusherhack/client/impl/Module_374534.Rusherhack$123 Lorg/rusherhack/core/setting/StringSetting;
      // 1f0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1f3: checkcast java/lang/String
      // 1f6: invokespecial java/text/SimpleDateFormat.<init> (Ljava/lang/String;)V
      // 1f9: astore 7
      // 1fb: aload 5
      // 1fd: invokestatic net/minecraft/class_2877.method_12508 ()[Ljava/lang/String;
      // 200: iload 0
      // 201: new java/util/Date
      // 204: aload 7
      // 206: dup_x1
      // 207: dup
      // 208: pop2
      // 209: dup
      // 20a: invokespecial java/util/Date.<init> ()V
      // 20d: checkcast java/util/Date
      // 210: invokestatic java/text/SimpleDateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 213: aastore
      // 214: aload 6
      // 216: goto 23f
      // 219: astore 7
      // 21b: aload 6
      // 21d: invokestatic org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 220: aload 6
      // 222: checkcast org/rusherhack/client/impl/Module_374534
      // 225: getfield org/rusherhack/client/impl/Module_374534.Rusherhack$123 Lorg/rusherhack/core/setting/StringSetting;
      // 228: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 22b: checkcast java/lang/String
      // 22e: ldc_w "Invalid date format: "
      // 231: swap
      // 232: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 237: checkcast java/lang/String
      // 23a: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;)V
      // 23d: aload 6
      // 23f: checkcast org/rusherhack/client/impl/Module_374534
      // 242: getfield org/rusherhack/client/impl/Module_374534.Օ Lorg/rusherhack/core/setting/BooleanSetting;
      // 245: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 248: checkcast java/lang/Boolean
      // 24b: invokestatic java/lang/Boolean.booleanValue ()Z
      // 24e: iload 4
      // 250: ifne 2c6
      // 253: ifeq 2b5
      // 256: goto 260
      // 259: checkcast java/lang/Exception
      // 25c: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 25f: athrow
      // 260: bipush 3
      // 261: bipush 4
      // 262: iand
      // 263: bipush 1
      // 264: dup
      // 265: pop2
      // 266: dup
      // 267: istore 0
      // 268: aload 5
      // 26a: invokestatic net/minecraft/class_2877.method_12508 ()[Ljava/lang/String;
      // 26d: arraylength
      // 26e: if_icmpge 2b5
      // 271: aload 5
      // 273: invokestatic net/minecraft/class_2877.method_12508 ()[Ljava/lang/String;
      // 276: aload 5
      // 278: invokestatic net/minecraft/class_2877.method_12508 ()[Ljava/lang/String;
      // 27b: iload 0
      // 27c: dup_x1
      // 27d: aaload
      // 27e: ldc_w "g"
      // 281: checkcast java/lang/String
      // 284: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.$ (Ljava/lang/String;)Ljava/lang/String;
      // 287: ldc_w "§"
      // 28a: astore 12
      // 28c: checkcast java/lang/String
      // 28f: aload 12
      // 291: checkcast java/lang/String
      // 294: invokestatic java/lang/String.replaceAll (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
      // 297: iinc 0 1
      // 29a: aastore
      // 29b: iload 0
      // 29c: iload 4
      // 29e: ifne 2c6
      // 2a1: goto 2ab
      // 2a4: checkcast java/lang/Exception
      // 2a7: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2aa: athrow
      // 2ab: goto 268
      // 2ae: checkcast java/lang/Exception
      // 2b1: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2b4: athrow
      // 2b5: aload 6
      // 2b7: checkcast org/rusherhack/client/impl/Module_374534
      // 2ba: getfield org/rusherhack/client/impl/Module_374534.Module_7A6F06 Lorg/rusherhack/core/setting/BooleanSetting;
      // 2bd: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c0: checkcast java/lang/Boolean
      // 2c3: invokestatic java/lang/Boolean.booleanValue ()Z
      // 2c6: iload 4
      // 2c8: ifne 2fc
      // 2cb: ifeq 342
      // 2ce: goto 2d8
      // 2d1: checkcast java/lang/Exception
      // 2d4: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2d7: athrow
      // 2d8: invokestatic java/lang/System.currentTimeMillis ()J
      // 2db: aload 6
      // 2dd: checkcast org/rusherhack/client/impl/Module_374534
      // 2e0: getfield org/rusherhack/client/impl/Module_374534.Module_B6AF48 J
      // 2e3: lsub
      // 2e4: aload 6
      // 2e6: aload 5
      // 2e8: invokestatic net/minecraft/class_2877.method_12508 ()[Ljava/lang/String;
      // 2eb: checkcast [Ljava/lang/String;
      // 2ee: invokestatic org/rusherhack/client/impl/Module_374534.Ԣ ([Ljava/lang/String;)J
      // 2f1: lcmp
      // 2f2: goto 2fc
      // 2f5: checkcast java/lang/Exception
      // 2f8: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2fb: athrow
      // 2fc: iload 4
      // 2fe: ifne 341
      // 301: ifge 342
      // 304: goto 30e
      // 307: checkcast java/lang/Exception
      // 30a: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 30d: athrow
      // 30e: aload 6
      // 310: checkcast org/rusherhack/client/impl/Module_374534
      // 313: getfield org/rusherhack/client/impl/Module_374534.Ϡ Ljava/util/List;
      // 316: new net/minecraft/class_3545
      // 319: dup
      // 31a: aload 5
      // 31c: aload 6
      // 31e: checkcast org/rusherhack/client/impl/Module_374534
      // 321: getfield org/rusherhack/client/impl/Module_374534.Module_B6AF48 J
      // 324: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 327: invokespecial net/minecraft/class_3545.<init> (Ljava/lang/Object;Ljava/lang/Object;)V
      // 32a: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 32d: aload 1
      // 32e: bipush 4
      // 32f: bipush 5
      // 330: ixor
      // 331: dup
      // 332: dup
      // 333: pop2
      // 334: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 337: goto 341
      // 33a: checkcast java/lang/Exception
      // 33d: invokestatic org/rusherhack/client/impl/Module_374534.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 340: athrow
      // 341: pop
      // 342: return
      // try (195 -> 217): 219 java/lang/Exception
   }

   private static Exception a(Exception var0) {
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
