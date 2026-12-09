package org.rusherhack.client.impl;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.WeakHashMap;
import net.minecraft.class_3544;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.network.EventPlayerConnection$Action;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class Module_DF8A46 extends ToggleableModule {
   private final NumberSetting<Float> Τ;
   private File ɬ;
   private final BooleanSetting ǭ;
   private final BooleanSetting Rusherhack$114;
   private final EnumSetting<C_053F> Rusherhack$38;
   private final WeakHashMap<String, EventPlayerConnection$Action> AbstractCommand$5;
   private File C_03BB;
   private final EnumSetting<C_0454> Rusherhack$17;
   private final Timer CommandImpl12;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void ListView$3(EventPlayerConnection var1) {
      String var4 = Module_A8CD24.i();
      Module_DF8A46 var5 = this;
      EventPlayerConnection$Action var13 = EventPlayerConnection.getAction();
      String var12;
      Object var10002 = class_3544.method_57179(var12 = EventPlayerConnection.getName());
      if (var4 == null) {
         if (var10002 == 0) {
            return;
         }

         var10002 = var5.Rusherhack$38;
         C_053F var10003 = (C_053F)Setting.getValue();
         C_053F.equals(C_053F.FRIENDS);
      }

      label92:
      if (var4 == null) {
         if (var10002 != 0) {
            var10002 = RusherHackAPI.getRelationManager();
            boolean var14 = IRelationManager.isFriend(var12);
            if (var4 != null) {
               break label92;
            }

            if (!var14) {
               return;
            }
         }

         var10002 = var5.AbstractCommand$5;
         WeakHashMap.containsKey(var12);
      }

      label85:
      if (var4 == null) {
         if (var10002 != 0) {
            var10002 = var5.AbstractCommand$5;
            EventPlayerConnection$Action var15 = (EventPlayerConnection$Action)WeakHashMap.get(var12);
            boolean var10004 = EventPlayerConnection$Action.equals(var13);
            if (var4 != null) {
               break label85;
            }

            if (var10004) {
               return;
            }
         }

         var10002 = var5.ǭ;
         Boolean var16 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label97: {
         label77:
         if (var4 == null) {
            if (var10002 != 0) {
               var10002 = var13;
               boolean var17 = EventPlayerConnection$Action.equals(EventPlayerConnection$Action.LEAVE);
               if (var4 != null) {
                  break label77;
               }

               if (var17) {
                  File var10 = var5.C_03BB;
                  Ҥ(var12, var10);
                  break label97;
               }
            }

            var10002 = var5.Rusherhack$114;
            Boolean var18 = (Boolean)Setting.getValue();
            Boolean.booleanValue();
         }

         if (var4 == null) {
            if (var10002 == 0) {
               break label97;
            }

            var10002 = var13;
            EventPlayerConnection$Action.equals(EventPlayerConnection$Action.JOIN);
         }

         if (var10002 != 0) {
            File var11 = var5.ɬ;
            Ҥ(var12, var11);
         }
      }

      WeakHashMap.put(var12, var13);
   }

   private void Ҥ(String param1, File param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 003: astore 5
      // 005: aload 0
      // 006: aload 2
      // 007: astore 0
      // 008: astore 2
      // 009: aload 2
      // 00a: aload 5
      // 00c: ifnonnull 072
      // 00f: checkcast org/rusherhack/client/impl/Module_DF8A46
      // 012: getfield org/rusherhack/client/impl/Module_DF8A46.Rusherhack$17 Lorg/rusherhack/core/setting/EnumSetting;
      // 015: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 018: checkcast org/rusherhack/client/impl/C_0454
      // 01b: getstatic org/rusherhack/client/impl/C_0454.OFF Lorg/rusherhack/client/impl/C_0454;
      // 01e: invokestatic org/rusherhack/client/impl/C_0454.equals (Ljava/lang/Object;)Z
      // 021: ifeq 071
      // 024: goto 02e
      // 027: checkcast java/lang/Throwable
      // 02a: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02d: athrow
      // 02e: aload 2
      // 02f: dup
      // 030: aload 5
      // 032: ifnonnull 073
      // 035: goto 03f
      // 038: checkcast java/lang/Throwable
      // 03b: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 03e: athrow
      // 03f: checkcast org/rusherhack/client/impl/Module_DF8A46
      // 042: getfield org/rusherhack/client/impl/Module_DF8A46.CommandImpl12 Lorg/rusherhack/core/utils/Timer;
      // 045: swap
      // 046: checkcast org/rusherhack/client/impl/Module_DF8A46
      // 049: getfield org/rusherhack/client/impl/Module_DF8A46.Τ Lorg/rusherhack/core/setting/NumberSetting;
      // 04c: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 04f: checkcast java/lang/Float
      // 052: invokestatic java/lang/Float.floatValue ()F
      // 055: ldc 1000.0
      // 057: fmul
      // 058: f2d
      // 059: invokestatic org/rusherhack/core/utils/Timer.passed (D)Z
      // 05c: ifne 071
      // 05f: goto 069
      // 062: checkcast java/lang/Throwable
      // 065: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 068: athrow
      // 069: return
      // 06a: checkcast java/lang/Throwable
      // 06d: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 070: athrow
      // 071: aload 2
      // 072: dup
      // 073: aload 1
      // 074: aload 0
      // 075: astore 10
      // 077: checkcast java/lang/String
      // 07a: aload 10
      // 07c: checkcast java/io/File
      // 07f: invokestatic org/rusherhack/client/impl/Module_DF8A46.Ƃ (Ljava/lang/String;Ljava/io/File;)Ljava/lang/String;
      // 082: astore 0
      // 083: checkcast org/rusherhack/client/impl/Module_DF8A46
      // 086: getfield org/rusherhack/client/impl/Module_DF8A46.Rusherhack$17 Lorg/rusherhack/core/setting/EnumSetting;
      // 089: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 08c: checkcast org/rusherhack/client/impl/C_0454
      // 08f: invokestatic org/rusherhack/client/impl/C_0454.ordinal ()I
      // 092: tableswitch 128 0 2 26 73 102
      // 0ac: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0af: goto 0b9
      // 0b2: checkcast java/lang/Throwable
      // 0b5: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b8: athrow
      // 0b9: bipush 0
      // 0ba: ifne 0f5
      // 0bd: checkcast net/minecraft/class_310
      // 0c0: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c3: checkcast net/minecraft/class_746
      // 0c6: getfield net/minecraft/class_746.field_3944 Lnet/minecraft/class_634;
      // 0c9: aload 0
      // 0ca: checkcast java/lang/String
      // 0cd: invokestatic net/minecraft/class_634.method_45729 (Ljava/lang/String;)V
      // 0d0: aload 2
      // 0d1: goto 113
      // 0d4: checkcast java/lang/Throwable
      // 0d7: invokestatic org/rusherhack/client/impl/Module_DF8A46.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0da: athrow
      // 0db: aload 0
      // 0dc: checkcast java/lang/String
      // 0df: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 0e2: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 0e5: checkcast net/minecraft/class_124
      // 0e8: invokestatic net/minecraft/class_5250.method_27692 (Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;
      // 0eb: checkcast net/minecraft/class_2561
      // 0ee: invokestatic org/rusherhack/client/api/utils/ChatUtils.print (Lnet/minecraft/class_2561;)V
      // 0f1: aload 2
      // 0f2: goto 113
      // 0f5: goto 0b9
      // 0f8: aload 2
      // 0f9: getstatic org/rusherhack/core/notification/NotificationType.INFO Lorg/rusherhack/core/notification/NotificationType;
      // 0fc: aload 0
      // 0fd: aload 1
      // 0fe: invokestatic java/lang/String.hashCode ()I
      // 101: astore 11
      // 103: astore 12
      // 105: checkcast org/rusherhack/core/notification/NotificationType
      // 108: aload 12
      // 10a: checkcast java/lang/String
      // 10d: aload 11
      // 10f: invokestatic org/rusherhack/client/api/feature/module/Module.sendNotification (Lorg/rusherhack/core/notification/NotificationType;Ljava/lang/String;I)V
      // 112: aload 2
      // 113: checkcast org/rusherhack/client/impl/Module_DF8A46
      // 116: getfield org/rusherhack/client/impl/Module_DF8A46.CommandImpl12 Lorg/rusherhack/core/utils/Timer;
      // 119: invokestatic org/rusherhack/core/utils/Timer.reset ()V
      // 11c: return
      // 11d: astore 0
      // 11e: return
      // try (49 -> 84): 112 java/lang/Throwable
      // try (84 -> 111): 112 java/lang/Throwable
   }

   private String Ƃ(String var1, File var2) {
      File var13 = var2;
      Module_A8CD24.i();
      FileInputStream var10001 = new FileInputStream();
      this(File.getAbsolutePath());
      FileInputStream var14 = var10001;
      DataInputStream var15 = new DataInputStream(var14);
      Object var10006 = var15;
      BufferedReader var16 = new BufferedReader(new InputStreamReader(var15));
      FileInputStream var5 = var10001;
      ArrayList var7 = new ArrayList();

      while (true) {
         String var6;
         if ((var6 = BufferedReader.readLine()) != null) {
            String var10003 = ContextAction.$("\b\u0001");
            String var12 = var1;
            var6 = String.replaceAll(var10003, var12);
            ArrayList.add(var6);
            if (var5 == null) {
               continue;
            }
            break;
         }

         BufferedReader.close();
         new Random();
         var10006 = ArrayList.get(Random.nextInt(ArrayList.size()));
         break;
      }

      return (String)var10006;
   }

   @Subscribe
   private void Module_C30314(EventLoadWorld var1) {
      WeakHashMap.clear();
   }

   public Module_DF8A46() {
      Module_DF8A46 var4 = this;
      this(ContextAction.$("6[\u0014L\u0005L\u0003"), RusherhackImpl25.C_0121("\u0006b;cufuj0t&f2bup=b;'%k4~0u&'?h<iuh''9b4q0'!o0'&b'q0u"), ModuleCategory.CHAT);
      var4.Rusherhack$17 = new EnumSetting<>(
         ContextAction.$("j\u001d@\u0014G\u0005z\u0018M\u0014"), RusherhackImpl25.C_0121("P=b!o0uus=buj0t&f2b&'&o:r9cue0'\"u<s!b;'9h6f9k,':uun;'%r7k<du`4j0'6o4s"), C_0454.CHAT
      );
      var4.Rusherhack$38 = new EnumSetting<>(ContextAction.$("o\u0018E\u0005L\u0003"), C_053F.ALL);
      String var10005 = RusherhackImpl25.C_0121("M:n;t");
      int var10008 = 4 ^ 5;
      var4.Rusherhack$114 = new BooleanSetting(var10005, true ^ true);
      String var10004 = ContextAction.$("e\u0014H\u0007L\u0002");
      int var10007 = 3 >> 1;
      var4.ǭ = new BooleanSetting(var10004, Boolean.valueOf((3 >> 1 != 0)));
      (new NumberSetting<Float>(RusherhackImpl25.C_0121("C0k4~"), 1.0F, 0.0F, 10.0F)).Τ = NumberSetting.setVisibility(() -> {
         if (Setting.getValue() != C_0454.OFF) {
            int var1 = 3 & 5;
            return true & true;
         } else {
            boolean var10003x = true;
            return false;
         }
      });
      String var10001 = Module_A8CD24.i();
      var4.AbstractCommand$5 = new WeakHashMap<>();
      var4.CommandImpl12 = new Timer();
      String var3 = var10001;

      try {
         label28: {
            RusherHackAPI.getConfigPath();
            Path.resolve(ContextAction.$("\u0016[\u0014L\u0005L\u0003"));
            File var14 = Path.toFile();
            File.mkdirs();
            File var10 = new File(var14, RusherhackImpl25.C_0121("\u001fh<i\u0018b&t4`0t{s-s"));
            var4.ɬ = var10;
            File var19 = File.exists();
            if (var3 == null) {
               if (var19 == false) {
                  File.createNewFile();
                  new BufferedWriter(new FileWriter(var4.ɬ));
                  BufferedWriter.write(
                     ContextAction.$("9L\u001dE\u001e\u0005Q\b\u0001${~\u0014E\u0012F\u001cL]\tPY|#6[\u0014L\u0005@\u001fN\u0002\u0005Q\b\u0001")
                  );
                  BufferedWriter.close();
               }

               File var11 = new File(var14, RusherhackImpl25.C_0121("K0f#b\u0018b&t4`0t{s-s"));
               var4.C_03BB = var11;
               if (var3 != null) {
                  break label28;
               }

               var19 = var4.C_03BB;
               File.exists();
            }

            if (var19 == false) {
               File.createNewFile();
               BufferedWriter var5 = new BufferedWriter(new FileWriter(var4.C_03BB));
               BufferedWriter.write(ContextAction.$("6F\u001eM\u0013P\u0014\u0005Q\b\u0001${k\bL]\tPY|#2P\u0010\u0005Q\b\u0001"));
               BufferedWriter.close();
            }
         }
      } catch (Throwable var13) {
         Module.getLogger();
         String var10002 = RusherhackImpl25.C_0121("\u0013f<k0cus:'2b;b'f!bu@'b0s0uua<k0t");
         int var16 = 3 & 5;
         Object[] var10003 = new Object[3 & 5];
         boolean var17 = true;
         int var18 = 3 >> 2;
         boolean var23 = true;
         var10003[var18] = var13;
         Object[] var12 = var10003;
         ILog.error(var10002, var12);
      }

      boolean var20 = true;
      Setting[] var15 = new Setting[5];
      boolean var21 = true;
      int var22 = 3 >> 2;
      int var24 = 1;
      var15[var22] = var4.Rusherhack$17;
      var24 = 4 ^ 5;
      var15[4 ^ 5] = var4.Rusherhack$38;
      boolean var26 = true;
      var15[2] = var4.Rusherhack$114;
      var26 = true;
      var15[3] = var4.ǭ;
      var26 = true;
      var15[4] = var4.Τ;
      Module.registerSettings(var15);
   }

   private static Throwable a(Throwable var0) {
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
