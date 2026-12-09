package org.rusherhack.client.impl;

import baritone.api.BaritoneAPI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.StringUtils;

public final class Module_D75BB4 extends Module {
   private final BooleanSetting ListHudElement$ListItem$3;
   private final NullSetting ҍ;
   private final NumberSetting<Float> EventImpl12;
   private final BindSetting Շ;
   private static final Map e = new HashMap(13);

   public ModuleCommand Rusherhack$119() {
      return null;
   }

   @Override
   public AbstractCommand createCommand() {
      return Rusherhack$119();
   }

   @Subscribe
   private void WindowViewHandlerBase$2(EventBaritoneControl param1) {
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
      // 00: invokestatic org/rusherhack/client/impl/Rusherhack$6.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 03: astore 4
      // 05: aload 0
      // 06: aload 1
      // 07: astore 0
      // 08: astore 1
      // 09: aload 1
      // 0a: checkcast org/rusherhack/client/impl/Module_D75BB4
      // 0d: getfield org/rusherhack/client/impl/Module_D75BB4.Շ Lorg/rusherhack/client/api/setting/BindSetting;
      // 10: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 13: checkcast org/rusherhack/core/bind/key/IKey
      // 16: invokestatic org/rusherhack/core/bind/key/IKey.isKeyDown ()Z
      // 19: aload 4
      // 1b: ifnull 4d
      // 1e: ifeq 3d
      // 21: goto 2b
      // 24: checkcast java/lang/Exception
      // 27: invokestatic org/rusherhack/client/impl/Module_D75BB4.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 2a: athrow
      // 2b: aload 0
      // 2c: bipush 4
      // 2d: bipush 5
      // 2e: ixor
      // 2f: dup
      // 30: dup
      // 31: pop2
      // 32: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 35: return
      // 36: checkcast java/lang/Exception
      // 39: invokestatic org/rusherhack/client/impl/Module_D75BB4.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 3c: athrow
      // 3d: aload 1
      // 3e: checkcast org/rusherhack/client/impl/Module_D75BB4
      // 41: getfield org/rusherhack/client/impl/Module_D75BB4.ListHudElement$ListItem$3 Lorg/rusherhack/core/setting/BooleanSetting;
      // 44: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 47: checkcast java/lang/Boolean
      // 4a: invokestatic java/lang/Boolean.booleanValue ()Z
      // 4d: aload 4
      // 4f: ifnull 88
      // 52: ifeq 9f
      // 55: goto 5f
      // 58: checkcast java/lang/Exception
      // 5b: invokestatic org/rusherhack/client/impl/Module_D75BB4.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 5e: athrow
      // 5f: invokestatic java/lang/System.currentTimeMillis ()J
      // 62: getstatic org/rusherhack/client/impl/C_023F.ѣ Lorg/rusherhack/client/impl/C_023F;
      // 65: invokestatic org/rusherhack/client/impl/C_023F.getLastUpdate ()J
      // 68: lsub
      // 69: l2f
      // 6a: aload 1
      // 6b: checkcast org/rusherhack/client/impl/Module_D75BB4
      // 6e: getfield org/rusherhack/client/impl/Module_D75BB4.EventImpl12 Lorg/rusherhack/core/setting/NumberSetting;
      // 71: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 74: checkcast java/lang/Float
      // 77: invokestatic java/lang/Float.floatValue ()F
      // 7a: ldc 1000.0
      // 7c: fmul
      // 7d: fcmpl
      // 7e: goto 88
      // 81: checkcast java/lang/Exception
      // 84: invokestatic org/rusherhack/client/impl/Module_D75BB4.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 87: athrow
      // 88: ifle 9f
      // 8b: aload 0
      // 8c: bipush 3
      // 8d: bipush 5
      // 8e: iand
      // 8f: dup
      // 90: dup
      // 91: pop2
      // 92: invokestatic org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 95: goto 9f
      // 98: checkcast java/lang/Exception
      // 9b: invokestatic org/rusherhack/client/impl/Module_D75BB4.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 9e: athrow
      // 9f: return
   }

   public Module_D75BB4() {
      Module_D75BB4 var5 = this;
      Rusherhack$6.ʋ();
      this(StringUtils.$("&0\u00168\u0010>\n4"), Scrollbar.$("\u007f!R:N!Pn~/N'H!R+\u001c=Y:H'R)O"), ModuleCategory.CLIENT);
      String var10008 = StringUtils.$("\u001d\u000567%\u000b!");
      String var10009 = Scrollbar.$("l/I=Yn^/N'H!R+\u001c9T'P+\u001c:T+\u001c=Y<J+NiOnP/[)U [");
      int var10012 = 5 >> 2;
      var5.ListHudElement$ListItem$3 = new BooleanSetting(var10008, var10009, Boolean.valueOf((5 >> 2 != 0)));
      var5.EventImpl12 = new NumberSetting<>(StringUtils.$("08\t4"), 3.0F, 1.0F, 10.0F);
      var5.Շ = new BindSetting(
         Scrollbar.$("l/I=Y\fU X"),
         StringUtils.$("'$\u0017%\u000b<D:\u0001(D%\f0\u0010q\u00140\u0011\"\u0001\"D3\u0005#\r%\u000b?\u0001q\u00139\r=\u0001q\f4\b5"),
         NullKey.INSTANCE
      );
      var5.ҍ = new NullSetting(Scrollbar.$("\f]<U:S Y\u001dY:H'R)O"));
      int var10004 = 3 & 5;
      Setting[] var10002 = new Setting[3 & 5];
      int var12 = 1;
      var12 = 3 ^ 3;
      boolean var10006 = true;
      var10002[var12] = var5.EventImpl12;
      Setting.addSubSettings(var10002);
      int var10005 = 1;
      Setting[] var10003 = new Setting[3];
      var10005 = true;
      var10005 = 2 & 5;
      int var10007 = 1;
      var10003[var10005] = var5.ListHudElement$ListItem$3;
      var10007 = 4 ^ 5;
      var10003[4 ^ 5] = var5.Շ;
      int var17 = 1;
      var10003[2] = var5.ҍ;
      Module.registerSettings(var10003);
      List var11 = BaritoneAPI.getSettings().allSettings;
      Iterator var4 = List.iterator();
      List var3 = var11;

      while (Iterator.hasNext()) {
         baritone.api.Settings.Setting var8 = (baritone.api.Settings.Setting)Iterator.next();

         try {
            baritone.api.Settings.Setting.getName();
            var17 = 5 >> 3;
            boolean var19 = true;
            int var10010 = 4 ^ 5;
            String.substring(var17, 4 ^ 5);
            String.toUpperCase();
            String var20 = baritone.api.Settings.Setting.getName();
            int var10013 = 4 ^ 5;
            String var6 = var20 + String.substring(4 ^ 5);
            if (var3 == null || baritone.api.Settings.Setting.getValueClass() == Boolean.class) {
               baritone.api.Settings.Setting var9 = var8;
               BooleanSetting$4 var10 = new BooleanSetting$4(var5, var6, (Boolean)var9.value, var9);
               var10012 = 3 ^ 3;
               int var10014 = 1;
               BooleanSetting.setShouldSerialize((var10012 != 0));
               var10014 = 2 ^ 3;
               Setting[] var22 = new Setting[2 ^ 3];
               int var24 = 1;
               var24 = 3 ^ 3;
               boolean var10016 = true;
               var22[var24] = var10;
               Setting.addSubSettings(var22);
            }
         } catch (Exception var7) {
            if (var3 == null) {
               break;
            }
         }
      }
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
