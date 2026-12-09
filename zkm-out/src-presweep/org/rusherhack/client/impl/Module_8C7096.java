package org.rusherhack.client.impl;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1747;
import net.minecraft.class_1755;
import net.minecraft.class_1792;
import net.minecraft.class_2248;
import net.minecraft.class_2680;
import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_3612;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.client.IMixinMinecraft;
import org.rusherhack.client.api.accessors.world.IMixinBucketItem;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

public final class Module_8C7096 extends ToggleableModule {
   private final EnumSetting<C_03BB> Ս;
   private final ListSetting<class_2248> disconnectCommand;
   private final ListSetting<class_2248> Ϻ;
   private final NumberSetting<Integer> ѣ;
   public static Module_8C7096 C_057B;
   private static final Map e = new HashMap(13);

   public class_2248 PopupWindow$3(class_1792... var1) {
      String[] var10000 = Ɛ.C_02B0();
      class_1792[] var10;
      int var7 = (var10 = var1).length;
      String[] var4 = var10000;
      int var11 = 3 & 4;
      boolean var10002 = true;
      int var6 = var11;

      while (var11 < var7) {
         class_1792 var8;
         var11 = (var8 = var10[var6]) instanceof class_1747;
         if (var4 != null) {
            if (var11 != 0) {
               return class_1747.method_7711();
            }

            var11 = var8 instanceof class_1755;
         }

         if (var4 != null) {
            class_3611 var9;
            if (var11 != 0 && (var4 == null || (var9 = IMixinBucketItem.getContent()) != class_3612.field_15906 || var4 == null)) {
               class_3611.method_15785();
               class_3610.method_15759();
               return class_2680.method_26204();
            }

            var11 = ++var6;
         }
      }

      return null;
   }

   private boolean Ȟ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(0)], [const(1)], [null]] for selector of type Lorg/rusherhack/core/setting/ListSetting;
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Ɛ.C_02B0 ()[Ljava/lang/String;
      // 003: astore 3
      // 004: aload 0
      // 005: astore 4
      // 007: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 00a: checkcast net/minecraft/class_310
      // 00d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 010: invokestatic net/minecraft/class_746.method_6047 ()Lnet/minecraft/class_1799;
      // 013: invokestatic net/minecraft/class_1799.method_7960 ()Z
      // 016: aload 3
      // 017: ifnull 040
      // 01a: ifeq 062
      // 01d: goto 027
      // 020: checkcast java/lang/MatchException
      // 023: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 026: athrow
      // 027: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02a: checkcast net/minecraft/class_310
      // 02d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 030: invokestatic net/minecraft/class_746.method_6079 ()Lnet/minecraft/class_1799;
      // 033: invokestatic net/minecraft/class_1799.method_7960 ()Z
      // 036: goto 040
      // 039: checkcast java/lang/MatchException
      // 03c: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 03f: athrow
      // 040: aload 3
      // 041: ifnull 061
      // 044: ifeq 062
      // 047: goto 051
      // 04a: checkcast java/lang/MatchException
      // 04d: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 050: athrow
      // 051: bipush 5
      // 052: bipush 2
      // 053: ishr
      // 054: dup
      // 055: dup
      // 056: pop2
      // 057: goto 061
      // 05a: checkcast java/lang/MatchException
      // 05d: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 060: athrow
      // 061: ireturn
      // 062: aload 4
      // 064: bipush 2
      // 065: bipush 1
      // 066: dup
      // 067: pop2
      // 068: anewarray 102
      // 06b: bipush 1
      // 06c: dup
      // 06d: pop2
      // 06e: dup
      // 06f: bipush 2
      // 070: bipush 5
      // 071: iand
      // 072: bipush 1
      // 073: dup
      // 074: pop2
      // 075: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 078: checkcast net/minecraft/class_310
      // 07b: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 07e: invokestatic net/minecraft/class_746.method_6047 ()Lnet/minecraft/class_1799;
      // 081: invokestatic net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 084: aastore
      // 085: dup
      // 086: bipush 2
      // 087: bipush 3
      // 088: ixor
      // 089: dup
      // 08a: dup
      // 08b: pop2
      // 08c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 08f: checkcast net/minecraft/class_310
      // 092: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 095: invokestatic net/minecraft/class_746.method_6079 ()Lnet/minecraft/class_1799;
      // 098: invokestatic net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 09b: aastore
      // 09c: checkcast [Lnet/minecraft/class_1792;
      // 09f: invokestatic org/rusherhack/client/impl/Module_8C7096.PopupWindow$3 ([Lnet/minecraft/class_1792;)Lnet/minecraft/class_2248;
      // 0a2: dup
      // 0a3: astore 0
      // 0a4: aload 3
      // 0a5: ifnull 0ca
      // 0a8: ifnull 150
      // 0ab: goto 0b5
      // 0ae: checkcast java/lang/MatchException
      // 0b1: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b4: athrow
      // 0b5: aload 4
      // 0b7: checkcast org/rusherhack/client/impl/Module_8C7096
      // 0ba: getfield org/rusherhack/client/impl/Module_8C7096.Ս Lorg/rusherhack/core/setting/EnumSetting;
      // 0bd: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0c0: goto 0ca
      // 0c3: checkcast java/lang/MatchException
      // 0c6: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c9: athrow
      // 0ca: checkcast org/rusherhack/client/impl/C_03BB
      // 0cd: invokestatic org/rusherhack/client/impl/C_03BB.ordinal ()I
      // 0d0: aload 3
      // 0d1: ifnull 12c
      // 0d4: lookupswitch 35 2 0 52 1 76
      // 0f0: checkcast java/lang/MatchException
      // 0f3: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0f6: athrow
      // 0f7: new java/lang/MatchException
      // 0fa: dup
      // 0fb: aconst_null
      // 0fc: dup
      // 0fd: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 100: athrow
      // 101: checkcast java/lang/MatchException
      // 104: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 107: athrow
      // 108: aload 4
      // 10a: bipush 0
      // 10b: ifne 10a
      // 10e: checkcast org/rusherhack/client/impl/Module_8C7096
      // 111: getfield org/rusherhack/client/impl/Module_8C7096.Ϻ Lorg/rusherhack/core/setting/ListSetting;
      // 114: aload 0
      // 115: invokestatic org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 118: ireturn
      // 119: checkcast java/lang/MatchException
      // 11c: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11f: athrow
      // 120: aload 4
      // 122: checkcast org/rusherhack/client/impl/Module_8C7096
      // 125: getfield org/rusherhack/client/impl/Module_8C7096.disconnectCommand Lorg/rusherhack/core/setting/ListSetting;
      // 128: aload 0
      // 129: invokestatic org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 12c: aload 3
      // 12d: ifnull 14f
      // 130: ifne 14b
      // 133: goto 13d
      // 136: checkcast java/lang/MatchException
      // 139: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 13c: athrow
      // 13d: bipush 4
      // 13e: bipush 5
      // 13f: ixor
      // 140: dup
      // 141: dup
      // 142: pop2
      // 143: ireturn
      // 144: checkcast java/lang/MatchException
      // 147: invokestatic org/rusherhack/client/impl/Module_8C7096.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 14a: athrow
      // 14b: bipush 0
      // 14c: bipush 1
      // 14d: dup
      // 14e: pop2
      // 14f: ireturn
      // 150: bipush 0
      // 151: bipush 1
      // 152: dup
      // 153: pop2
      // 154: ireturn
   }

   public Module_8C7096() {
      String[] var3;
      Module_8C7096 var6;
      label55: {
         label59: {
            var6 = this;
            this(Á.Ӿ("\u0011&$3\u0007+6$2"), ItemUtils.$("\"Z\u0013U\u0017\u0016\u0010Z\u001dU\u0019ERP\u0013E\u0006S\u0000"), ModuleCategory.WORLD);
            var6.Ս = new EnumSetting<>(Á.Ӿ("\n8#2"), C_03BB.BLACKLIST);
            String var10003 = ItemUtils.$("%^\u001bB\u0017Z\u001bE\u0006");
            String var10004 = Á.Ӿ("\u0014(9!> \"52g\u0011&$3\u0007+6$2g\u0000/>32+>4#");
            int var10005 = 2 & 5;
            int var10007 = 1;
            class_2248[] var13 = new class_2248[var10005];
            var10007 = true;
            (new BlockListSetting(var10003, var10004, var13)).Ϻ = ListSetting.setVisibility(() -> {
               C_03BB var10001 = (C_03BB)Setting.getValue();
               return C_03BB.equals(C_03BB.WHITELIST);
            });
            var10004 = ItemUtils.$("0Z\u0013U\u0019Z\u001bE\u0006");
            String var14 = Á.Ӿ("\u0014(9!> \"52g\u0011&$3\u0007+6$2g\u0015+6$<+>4#");
            int var10006 = 2 & 5;
            boolean var10008 = true;
            class_2248[] var19 = new class_2248[var10006];
            var10008 = true;
            (new BlockListSetting(var10004, var14, var19)).disconnectCommand = ListSetting.setVisibility(() -> {
               C_03BB var10001 = (C_03BB)Setting.getValue();
               return C_03BB.equals(C_03BB.BLACKLIST);
            });
            String var26 = ItemUtils.$("6S\u001eW\u000b");
            String var10009 = Á.Ӿ("\u0013>$<g3\";&.g6!#\"%g'+6$>)0");
            int var10010 = 3 ^ 3;
            boolean var10012 = true;
            Integer var27 = var10010;
            int var10011 = 3 ^ 3;
            boolean var10013 = true;
            Integer var28 = var10011;
            boolean var10014 = true;
            var6.ѣ = new NumberSetting<>(var26, var10009, var27, var28, 3);
            C_057B = var6;
            int var15 = 1;
            Setting[] var10 = new Setting[4];
            var15 = true;
            var15 = 3 ^ 3;
            var10007 = true;
            var10[var15] = var6.Ս;
            var10007 = 5 >> 2;
            var10[5 >> 2] = var6.Ϻ;
            boolean var23 = true;
            var10[2] = var6.disconnectCommand;
            var23 = true;
            var10[3] = var6.ѣ;
            Module.registerSettings(var10);
            Ѡ var7 = new Ѡ(ItemUtils.$("\u0014W\u0001B\u0002Z\u0013U\u0017"), Á.Ӿ(" />32+>4#"));
            String[] var11 = Ɛ.C_02B0();
            Ѡ var5 = new Ѡ(ItemUtils.$("\u0014W\u0001B\u0002Z\u0013U\u0017"), Á.Ӿ("5+6$<+>4#"));
            var3 = var11;
            Configuration.getFile();
            Ѡ var18 = File.exists();
            if (var3 != null) {
               if (var18 != false) {
                  JsonConfiguration.read(var7);
                  JsonConfigurationImpl.ɖ();
                  Iterator var8 = List.iterator();

                  while (Iterator.hasNext()) {
                     Rusherhack$131 var4 = (Rusherhack$131)Iterator.next();
                     ListSetting.add(Rusherhack$131.Ҟ());
                     if (var3 == null) {
                        break label55;
                     }
                  }

                  org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
                  ConfigManagerImpl.Ȩ();
                  JsonConfigurationImpl2.C_0401(var6.Ϻ);
               }

               var18 = var5;
               if (var3 == null) {
                  break label59;
               }

               Configuration.getFile();
               File.exists();
            }

            if (var18 == false) {
               return;
            }

            JsonConfiguration.read(var5);
         }

         JsonConfigurationImpl.ɖ();
         List.iterator();
      }

      while (true) {
         if (!Iterator.hasNext()) {
            org.rusherhack.client.RusherhackImpl49.Module_1ECB3E();
            ConfigManagerImpl.Ȩ();
            JsonConfigurationImpl2.C_0401(var6.disconnectCommand);
            break;
         }

         Rusherhack$131 var9 = (Rusherhack$131)Iterator.next();
         if (var3 == null) {
            break;
         }

         ListSetting.add(Rusherhack$131.Ҟ());
      }
   }

   @Subscribe(stage = Stage.PRE)
   private void ListView$3(EventUpdate var1) {
      String[] var4 = Ɛ.C_02B0();
      if (Globals.mc.field_1724 != null) {
         label36: {
            boolean var10001 = Ȟ();
            if (var4 != null) {
               if (!var10001) {
                  return;
               }

               if (var4 == null) {
                  break label36;
               }

               IMixinMinecraft.getRightClickDelay();
            }

            if ((Integer)Setting.getValue() <= Integer.intValue()) {
               return;
            }
         }

         Integer var10005 = (Integer)Setting.getValue();
         IMixinMinecraft.setRightClickDelay(Integer.intValue());
      }
   }

   private static MatchException a(MatchException var0) {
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
