package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.awt.Color;
import java.io.File;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_1972;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2382;
import net.minecraft.class_2596;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2680;
import net.minecraft.class_2814;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2834;
import net.minecraft.class_2837;
import net.minecraft.class_2841;
import net.minecraft.class_315;
import net.minecraft.class_3417;
import net.minecraft.class_3610;
import net.minecraft.class_5321;
import net.minecraft.class_638;
import net.minecraft.class_6490;
import net.minecraft.class_6564;
import net.minecraft.class_6880;
import net.minecraft.class_7172;
import net.minecraft.class_746;
import net.minecraft.class_7522;
import net.minecraft.class_2841.class_6561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.world.IMixinPalettedContainer;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventChunk;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.IOUtils;
import org.rusherhack.core.utils.MathUtils;

public final class Module_F6F54C extends ToggleableModule {
   private static final File EnumSetting$2;
   private final BooleanSetting EventImpl7;
   private final ColorSetting Ó;
   public final HashSet<class_1923> ȋ;
   private boolean Ͱ;
   private final EnumSetting<Ń> Game$6;
   private static final File C_0258;
   private final HashSet<class_1923> Render$6;
   private final NullSetting Module_1AAE58;
   private final BooleanSetting Ԡ;
   private final BooleanSetting Rusherhack$98;
   private final BooleanSetting ą;
   private final BooleanSetting ColorSetting$10;
   private final ColorSetting ArgImpl3;
   private final BooleanSetting Ԗ;
   private final NumberSetting<Integer> Module_D75BB4;
   private final NullSetting s;
   private final IntSet C_0455;
   public final EnumSetting<C_0407> Rusherhack$141 = new EnumSetting<>(MathUtils.$("QIxC"), C_0407.PALETTE);
   public static Module_F6F54C Rusherhack$114;
   public final HashMap<class_5321<class_1937>, HashSet<class_1923>> ǫ;
   private final BooleanSetting Rusherhack$14;
   private final BooleanSetting ÿ;
   private final ColorSetting ա;
   private final BooleanSetting Rusherhack$55;
   private final NumberSetting<Float> ƫ;
   private static final long a = 97739241685534L;
   private static final Map e = new HashMap(13);

   @Subscribe
   private void TextHudElementImpl3(EventQuit var1) {
      HashMap.clear();
      HashSet.clear();
   }

   static {
      File var10001 = new File();
      this(Path.toFile(), WindowViewHandlerBase.$("\u0007|\u001ez\u0001l\u0007r\u001a"));
      C_0258 = var10001;
      EnumSetting$2 = new File(C_0258, MathUtils.$("pI{U"));
   }

   public ModuleCommand CommandImpl() {
      return new Ȃ(this, this);
   }

   @Override
   public void onEnable() {
      String[] var3 = Ɛ.C_02B0();
      if (var3 != null) {
         if (Globals.mc.field_1724 == null) {
            HashMap.clear();
         }

         HashSet.clear();
         HashSet.clear();
      }
   }

   public void ShortListHudElementImpl2(class_1923 var1) {
      long var2 = a ^ 126592657117347L;
      class_1923 var17 = var1;
      Module_F6F54C var20 = this;
      Ɛ.C_02B0();
      HashMap.putIfAbsent(class_638.method_27983(), new HashSet());
      HashSet var10005 = (HashSet)HashMap.get(class_638.method_27983());
      HashSet.add(var17);
      HashSet var4 = var10005;
      Boolean var10006 = (Boolean)Setting.getValue();
      BooleanSetting var10007 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10007 == false) {
            return;
         }

         var10007 = var20.Rusherhack$55;
         Boolean var10008 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var4 != null) {
         if (var10007 != false) {
            int var10 = 3 & 5;
            var20.Ͱ = (var10 != 0);
         }

         var10007 = var20.Rusherhack$14;
         Boolean var27 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      label56: {
         if (var4 != null) {
            if (var10007 != false) {
               var25 = var17.field_9181 + ", " + var17.field_9180;
               break label56;
            }

            boolean var10010 = true;
            var10007 = var17.field_9181 * 16;
         }

         boolean var10011 = true;
         var25 = var10007 + ", " + var17.field_9180 * 16;
      }

      String var5 = var25;
      String var18 = "New chunk found at " + var5;
      Boolean var28 = (Boolean)Setting.getValue();
      BooleanSetting var10009 = Boolean.booleanValue();
      if (var4 != null) {
         if (var10009 != false) {
            ChatUtils.print(var18);
         }

         var10009 = var20.Rusherhack$98;
         Boolean var29 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10009 != false) {
         File var30 = new File();
         this(C_023F.ѣ, C_023F.getServerIP() + ".txt");
         File var21 = var30;
         int var31 = 7765;
         long var32 = 1551742632936537886L ^ var2;
         WindowViewHandlerBase.$("2<\u001aD2<\u001aDI<\u001a");
         int var10013 = 1;
         Object[] var33 = new Object[3];
         var10013 = true;
         var10013 = 3 & 4;
         boolean var10015 = true;
         ((Object[])var10013)[C_023F.ѣ] = (int)C_023F.getServerIP();
         int var10016 = 3 & 5;
         ((Object[])(3 & 5))[IOUtils.LOG_DATE_FORMAT] = (int)SimpleDateFormat.format(Date.from(Instant.now()));
         boolean var10017 = true;
         var33[2] = var18;
         Object[] var11 = var33;
         String var19 = String.format((String)var33, var11);

         try {
            var10015 = true;
            int var10014 = 5 >> 3;
            var10016 = 3 >> 1;
            int var12 = var10014;
            int var13 = var10016;
            String var14 = var19;
            IOUtils.writeStringToFile(var21, var14, (var13 != 0), (var12 != 0));
            return;
         } catch (Throwable var16) {
            Module.getLogger();
            String var10002 = MathUtils.$("`}OpCx\u0006hI<QnOhC<Rs\u0006pI{\u0006zOpC");
            int var22 = 5 >> 2;
            Object[] var10003 = new Object[5 >> 2];
            boolean var23 = true;
            int var24 = 3 & 4;
            boolean var26 = true;
            var10003[var24] = var16;
            Object[] var15 = var10003;
            ILog.error(var10002, var15);
         }
      }
   }

   @Subscribe
   private void Ҋ(EventUpdate var1) {
      String[] var4;
      Module_F6F54C var6;
      Module_F6F54C var10000;
      var4 = Ɛ.C_02B0();
      var6 = this;
      var10000 = var6.Ͱ;
      label77:
      if (var4 != null) {
         if (var6.Ͱ) {
            boolean var10003 = true;
            var10000 = Globals.mc.field_1724.field_6012 % 20;
            if (var4 == null) {
               break label77;
            }

            if (var10000 == false) {
               float var12 = 1.0F;
               float var13 = 1.0F;
               class_746.method_5783(class_3417.field_14627, var13, var12);
               int var10002 = 3 >> 2;
               boolean var10004 = true;
               int var14 = var10002;
               var6.Ͱ = (var14 != 0);
            }
         }

         var10000 = var6;
         HashMap.putIfAbsent(class_638.method_27983(), new HashSet());
         HashSet.clear();
         Boolean var21 = (Boolean)Setting.getValue();
         Boolean.booleanValue();
      }

      if (var10000 != 0) {
         WorldUtils.getChunks();
         Iterator var17 = List.iterator();

         while (Iterator.hasNext()) {
            class_2818 var5 = (class_2818)Iterator.next();
            class_1923 var15 = class_2818.method_12004();
            HashSet var10006 = (HashSet)HashMap.get(class_638.method_27983());
            if (var4 != null && !HashSet.contains(var15)) {
               HashSet.add(var15);
            }
         }
      } else {
         class_1923 var18 = class_746.method_31476();
         class_315.method_42503();
         Integer var20 = (Integer)class_7172.method_41753();
         Object var16;
         int var19;
         Object var22 = var16 = -(var19 = Integer.intValue());

         label57:
         while (true) {
            if (var22 >= var19) {
               HashSet.removeIf(var1x -> {
                  String[] var4x = Ɛ.C_02B0();
                  class_1923 var5x = var1x;
                  HashSet var10002x = (HashSet)HashMap.get(class_638.method_27983());
                  if (!HashSet.contains(var5x)) {
                     int var6x = 5 >> 2;
                     return (5 >> 2 != 0);
                  } else {
                     boolean var10005 = true;
                     return false;
                  }
               });
               break;
            }

            var22 = -var19;
            if (var4 == null) {
               break;
            }

            Object var7 = var22;

            while (var22 < var19) {
               var22 = var6.ȋ;
               HashSet.add(new class_1923(var18.field_9181 + var16, var18.field_9180 + var7++));
               if (var4 == null) {
                  continue label57;
               }
            }

            var22 = ++var16;
         }
      }
   }

   @Subscribe
   private void ResizeableWindowImpl3(EventPacket$Receive var1) {
      String[] var4 = Ɛ.C_02B0();
      Module_F6F54C var6 = this;
      C_0407 var10001 = (C_0407)Setting.getValue();
      if (C_0407.equals(C_0407.LIQUID_MOTION)) {
         label34: {
            class_2596 var12;
            EventPacket$Receive var10003 = (var12 = EventPacket.getPacket()) instanceof class_2626;
            if (var4 != null) {
               if (var10003 != false) {
                  class_2626 var5 = (class_2626)var12;
                  class_2626.method_11309();
                  class_2680 var11 = class_2626.method_11308();
                  Module_D75BB4((class_2338)var5, var11);
                  return;
               }

               var10003 = var1;
               class_2596 var13;
               class_2596 var10004 = var13 = EventPacket.getPacket();
               if (var4 == null) {
                  break label34;
               }

               boolean var14 = var10004 instanceof class_2637;
            }

            if (var10003 == false) {
               return;
            }
         }

         class_2637.method_30621(var6::Module_D75BB4);
      }
   }

   @Subscribe
   private void Module_CDEB30(EventRender3D param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(0)], [const(1)], [const(2)], [const(3)], [null]] for selector of type Lorg/rusherhack/core/setting/NumberSetting;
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
      // 003: astore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 5
      // 00a: checkcast org/rusherhack/client/impl/Module_F6F54C
      // 00d: getfield org/rusherhack/client/impl/Module_F6F54C.ȋ Ljava/util/HashSet;
      // 010: invokestatic java/util/HashSet.isEmpty ()Z
      // 013: ifeq 01e
      // 016: return
      // 017: checkcast java/lang/Throwable
      // 01a: invokestatic org/rusherhack/client/impl/Module_F6F54C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 01d: athrow
      // 01e: invokestatic org/rusherhack/client/api/utils/objects/Dimension.getLoaded ()Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 021: astore 0
      // 022: aload 1
      // 023: invokestatic org/rusherhack/client/api/events/render/EventRender3D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer3D;
      // 026: astore 6
      // 028: aload 5
      // 02a: aload 6
      // 02c: dup_x1
      // 02d: aload 1
      // 02e: invokestatic org/rusherhack/client/api/events/render/EventRender3D.getMatrixStack ()Lnet/minecraft/class_4587;
      // 031: checkcast net/minecraft/class_4587
      // 034: invokestatic org/rusherhack/client/api/render/IRenderer3D.begin (Lnet/minecraft/class_4587;)V
      // 037: checkcast org/rusherhack/client/impl/Module_F6F54C
      // 03a: getfield org/rusherhack/client/impl/Module_F6F54C.ƫ Lorg/rusherhack/core/setting/NumberSetting;
      // 03d: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 040: checkcast java/lang/Float
      // 043: invokestatic java/lang/Float.floatValue ()F
      // 046: invokestatic org/rusherhack/client/api/render/IRenderer3D.setLineWidth (F)V
      // 049: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04c: checkcast net/minecraft/class_310
      // 04f: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 052: aload 1
      // 053: invokestatic org/rusherhack/client/api/events/render/EventRender.getPartialTicks ()F
      // 056: fstore 15
      // 058: checkcast net/minecraft/class_1297
      // 05b: fload 15
      // 05d: invokestatic org/rusherhack/client/api/utils/EntityUtils.interpolateEntityPosition (Lnet/minecraft/class_1297;F)[D
      // 060: bipush 2
      // 061: bipush 3
      // 062: ixor
      // 063: dup
      // 064: dup
      // 065: pop2
      // 066: daload
      // 067: dstore 7
      // 069: aload 5
      // 06b: checkcast org/rusherhack/client/impl/Module_F6F54C
      // 06e: getfield org/rusherhack/client/impl/Module_F6F54C.Game$6 Lorg/rusherhack/core/setting/EnumSetting;
      // 071: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 074: checkcast org/rusherhack/client/impl/Ń
      // 077: invokestatic org/rusherhack/client/impl/Ń.ordinal ()I
      // 07a: aload 4
      // 07c: ifnull 0fb
      // 07f: tableswitch 36 0 3 53 90 99 107
      // 09c: checkcast java/lang/Throwable
      // 09f: invokestatic org/rusherhack/client/impl/Module_F6F54C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a2: athrow
      // 0a3: new java/lang/MatchException
      // 0a6: dup
      // 0a7: aconst_null
      // 0a8: dup
      // 0a9: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0ac: athrow
      // 0ad: checkcast java/lang/Throwable
      // 0b0: invokestatic org/rusherhack/client/impl/Module_F6F54C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b3: athrow
      // 0b4: invokestatic org/rusherhack/client/api/utils/WorldUtils.getMinY ()I
      // 0b7: bipush 0
      // 0b8: ifne 0e7
      // 0bb: i2d
      // 0bc: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0bf: checkcast net/minecraft/class_310
      // 0c2: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0c5: invokestatic net/minecraft/class_746.method_23318 ()D
      // 0c8: ldc2_w 256.0
      // 0cb: dsub
      // 0cc: invokestatic java/lang/Math.max (DD)D
      // 0cf: goto 0fc
      // 0d2: checkcast java/lang/Throwable
      // 0d5: invokestatic org/rusherhack/client/impl/Module_F6F54C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d8: athrow
      // 0d9: dload 7
      // 0db: ldc2_w 20.0
      // 0de: dadd
      // 0df: goto 0fc
      // 0e2: dload 7
      // 0e4: goto 0fc
      // 0e7: goto 0b7
      // 0ea: aload 5
      // 0ec: checkcast org/rusherhack/client/impl/Module_F6F54C
      // 0ef: getfield org/rusherhack/client/impl/Module_F6F54C.Module_D75BB4 Lorg/rusherhack/core/setting/NumberSetting;
      // 0f2: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f5: checkcast java/lang/Integer
      // 0f8: invokestatic java/lang/Integer.intValue ()I
      // 0fb: i2d
      // 0fc: dstore 9
      // 0fe: aload 0
      // 0ff: getstatic org/rusherhack/client/api/utils/objects/Dimension.NETHER Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 102: invokestatic org/rusherhack/client/api/utils/objects/Dimension.equals (Ljava/lang/Object;)Z
      // 105: aload 4
      // 107: ifnull 12b
      // 10a: ifeq 124
      // 10d: goto 117
      // 110: checkcast java/lang/Throwable
      // 113: invokestatic org/rusherhack/client/impl/Module_F6F54C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 116: athrow
      // 117: aload 5
      // 119: dup
      // 11a: checkcast org/rusherhack/client/impl/Module_F6F54C
      // 11d: getfield org/rusherhack/client/impl/Module_F6F54C.Ó Lorg/rusherhack/client/api/setting/ColorSetting;
      // 120: astore 1
      // 121: goto 146
      // 124: aload 0
      // 125: getstatic org/rusherhack/client/api/utils/objects/Dimension.END Lorg/rusherhack/client/api/utils/objects/Dimension;
      // 128: invokestatic org/rusherhack/client/api/utils/objects/Dimension.equals (Ljava/lang/Object;)Z
      // 12b: aload 5
      // 12d: swap
      // 12e: ifeq 13d
      // 131: checkcast org/rusherhack/client/impl/Module_F6F54C
      // 134: getfield org/rusherhack/client/impl/Module_F6F54C.ա Lorg/rusherhack/client/api/setting/ColorSetting;
      // 137: astore 1
      // 138: aload 5
      // 13a: goto 146
      // 13d: checkcast org/rusherhack/client/impl/Module_F6F54C
      // 140: getfield org/rusherhack/client/impl/Module_F6F54C.ArgImpl3 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 143: astore 1
      // 144: aload 5
      // 146: checkcast org/rusherhack/client/impl/Module_F6F54C
      // 149: getfield org/rusherhack/client/impl/Module_F6F54C.ȋ Ljava/util/HashSet;
      // 14c: invokestatic java/util/HashSet.iterator ()Ljava/util/Iterator;
      // 14f: dup
      // 150: astore 0
      // 151: invokestatic java/util/Iterator.hasNext ()Z
      // 154: ifeq 1bf
      // 157: aload 0
      // 158: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 15b: checkcast net/minecraft/class_1923
      // 15e: astore 7
      // 160: aload 6
      // 162: aload 7
      // 164: invokestatic net/minecraft/class_1923.method_8326 ()I
      // 167: i2d
      // 168: dload 9
      // 16a: aload 7
      // 16c: invokestatic net/minecraft/class_1923.method_8328 ()I
      // 16f: i2d
      // 170: ldc2_w 16.0
      // 173: dup2
      // 174: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 177: aload 5
      // 179: checkcast org/rusherhack/client/impl/Module_F6F54C
      // 17c: getfield org/rusherhack/client/impl/Module_F6F54C.Ԡ Lorg/rusherhack/core/setting/BooleanSetting;
      // 17f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 182: checkcast java/lang/Boolean
      // 185: invokestatic java/lang/Boolean.booleanValue ()Z
      // 188: aload 5
      // 18a: checkcast org/rusherhack/client/impl/Module_F6F54C
      // 18d: getfield org/rusherhack/client/impl/Module_F6F54C.ÿ Lorg/rusherhack/core/setting/BooleanSetting;
      // 190: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 193: checkcast java/lang/Boolean
      // 196: invokestatic java/lang/Boolean.booleanValue ()Z
      // 199: aload 1
      // 19a: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 19d: istore 16
      // 19f: istore 17
      // 1a1: astore 18
      // 1a3: checkcast net/minecraft/class_2350
      // 1a6: aload 18
      // 1a8: iload 17
      // 1aa: iload 16
      // 1ac: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawPlane (DDDDDLnet/minecraft/class_2350;ZZI)V
      // 1af: aload 0
      // 1b0: aload 4
      // 1b2: ifnull 1ca
      // 1b5: goto 151
      // 1b8: checkcast java/lang/Throwable
      // 1bb: invokestatic org/rusherhack/client/impl/Module_F6F54C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1be: athrow
      // 1bf: aload 5
      // 1c1: checkcast org/rusherhack/client/impl/Module_F6F54C
      // 1c4: getfield org/rusherhack/client/impl/Module_F6F54C.Render$6 Ljava/util/HashSet;
      // 1c7: invokestatic java/util/HashSet.iterator ()Ljava/util/Iterator;
      // 1ca: dup
      // 1cb: astore 0
      // 1cc: invokestatic java/util/Iterator.hasNext ()Z
      // 1cf: ifeq 226
      // 1d2: aload 0
      // 1d3: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 1d6: checkcast net/minecraft/class_1923
      // 1d9: astore 7
      // 1db: aload 4
      // 1dd: ifnull 22b
      // 1e0: aload 0
      // 1e1: aload 6
      // 1e3: aload 7
      // 1e5: invokestatic net/minecraft/class_1923.method_8326 ()I
      // 1e8: i2d
      // 1e9: dload 9
      // 1eb: aload 7
      // 1ed: invokestatic net/minecraft/class_1923.method_8328 ()I
      // 1f0: i2d
      // 1f1: ldc2_w 16.0
      // 1f4: dup2
      // 1f5: getstatic net/minecraft/class_2350.field_11033 Lnet/minecraft/class_2350;
      // 1f8: bipush 3
      // 1f9: bipush 4
      // 1fa: iand
      // 1fb: bipush 1
      // 1fc: dup
      // 1fd: pop2
      // 1fe: bipush 4
      // 1ff: bipush 5
      // 200: ixor
      // 201: dup
      // 202: dup
      // 203: pop2
      // 204: getstatic java/awt/Color.BLUE Ljava/awt/Color;
      // 207: invokestatic java/awt/Color.getRGB ()I
      // 20a: istore 19
      // 20c: istore 20
      // 20e: astore 21
      // 210: checkcast net/minecraft/class_2350
      // 213: aload 21
      // 215: iload 20
      // 217: iload 19
      // 219: invokestatic org/rusherhack/client/api/render/IRenderer3D.drawPlane (DDDDDLnet/minecraft/class_2350;ZZI)V
      // 21c: goto 1cc
      // 21f: checkcast java/lang/Throwable
      // 222: invokestatic org/rusherhack/client/impl/Module_F6F54C.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 225: athrow
      // 226: aload 6
      // 228: invokestatic org/rusherhack/client/api/render/IRenderer3D.end ()V
      // 22b: return
   }

   @Override
   public AbstractCommand createCommand() {
      return CommandImpl();
   }

   private void Module_D75BB4(class_2338 var1, class_2680 var2) {
      String[] var5;
      label72: {
         var5 = Ɛ.C_02B0();
         var10 = var2;
         Boolean var10001 = (Boolean)Setting.getValue();
         class_2338 var10002 = Boolean.booleanValue();
         if (var5 != null) {
            if (var10002 == 0) {
               break label72;
            }

            var10002 = var1;
            class_2338.method_10264();
         }

         if (var10002 < 0) {
            return;
         }
      }

      class_1923 var6 = new class_1923(var1);
      HashSet var10004 = (HashSet)HashMap.get(class_638.method_27983());
      class_2680 var10005 = HashSet.contains(var6);
      if (var5 != null) {
         if (var10005 != false) {
            return;
         }

         var10005 = var10;
         class_2680.method_26227();
         class_3610.method_15769();
      }

      if (var5 != null) {
         if (var10005 != false) {
            return;
         }

         var10005 = var10;
         class_2680.method_26227();
         class_3610.method_15771();
      }

      if (var10005 == false) {
         class_2350[] var11;
         int var7 = (var11 = class_2350.values()).length;
         var10005 = 3 ^ 3;
         boolean var10007 = true;
         Object var8 = var10005;

         while (var10005 < var7) {
            label76: {
               class_2350 var9;
               if ((var9 = var11[var8]) == class_2350.field_11033) {
                  var10005 = var5;
                  if (var5 != null) {
                     break label76;
                  }
               }

               var10005 = Globals.mc.field_1687;
               class_638.method_8320(class_2338.method_10093(var9));
               class_2680.method_26227();
               boolean var10009 = class_3610.method_15771();
               if (var5 == null) {
                  continue;
               }

               if (var10009) {
                  ShortListHudElementImpl2(var6);
               }
            }

            var8++;
         }
      }
   }

   private boolean i(class_2826 var1, boolean var2) {
      String[] var5 = Ɛ.C_02B0();
      Module_F6F54C var11 = this;
      class_7522 var8;
      class_7522 var10001 = var8 = class_2826.method_38294();
      if (var5 != null) {
         if (!(var10001 instanceof class_2841)) {
            int var13 = 3 ^ 3;
            boolean var15 = true;
            return (var13 != 0);
         }

         var10001 = var8;
      }

      IMixinPalettedContainer var9 = (IMixinPalettedContainer)var10001;
      IMixinPalettedContainer.getData();
      class_2837 var6;
      class_2837 var10003 = (var6 = class_6561.comp_119()) instanceof class_6564;
      if (var5 != null) {
         if (var10003 != false) {
            int var14 = 2 & 5;
            boolean var10005 = true;
            return (var14 != 0);
         }

         var10003 = var6;
         class_2837.method_19525(var0 -> class_6880.method_40225(class_1972.field_9451));
      }

      class_2837 var7 = var10003;
      if (var5 != null) {
         if (var10003 != false) {
            if (var5 == null) {
               return (var2 != 0);
            }

            if (var2) {
               IntSet.clear();
               IMixinPalettedContainer.getData();
               class_6561.comp_118();
               class_6490.method_21739(var11.C_0455::add);
               IntIterator var10 = IntSet.iterator();

               while (Iterator.hasNext()) {
                  Integer var10010 = (Integer)Iterator.next();
                  var2 = Integer.intValue();
                  class_6880 var10012 = (class_6880)class_2837.method_12288(var2);
                  int var10013 = class_6880.method_40225(class_1972.field_9451);

                  while (var10013 != 0) {
                     var10013 = 3 & 4;
                     boolean var10015 = true;
                     if (var5 != null) {
                        return (var10013 != 0);
                     }
                  }
               }
            }
         }

         var10003 = var7;
      }

      return (boolean)var10003;
   }

   @Subscribe(stage = Stage.ON)
   private void oeaCommand(EventChunk$Load var1) {
      Module_F6F54C var6 = this;
      Ɛ.C_02B0();
      EventChunk$Load.getChunk();
      class_1937 var10003 = class_2818.method_12200();
      class_5321 var5 = class_1937.method_27983();
      class_1937 var4 = var10003;
      HashMap.putIfAbsent(var5, new HashSet());
      C_0407 var10005 = (C_0407)Setting.getValue();
      if (C_0407.equals(C_0407.PALETTE)) {
         class_1923 var24 = EventChunk.getChunkPos();
         class_2818 var10 = EventChunk$Load.getChunk();
         HashSet var10009 = (HashSet)HashMap.get(var5);
         if (!HashSet.contains(var24)) {
            class_2826[] var25;
            class_2826[] var10011 = var25 = class_2818.method_12006();
            if (var4 != null) {
               if (var10011.length == 0) {
                  return;
               }

               var10011 = var25;
            }

            Object var10013;
            label196: {
               label184: {
                  int var10012 = 3 ^ 3;
                  int var10014 = 1;
                  class_2826 var7 = var10011[var10012];
                  Dimension.getLoaded();
                  Module_F6F54C var31 = Dimension.equals(Dimension.END);
                  if (var4 != null) {
                     if (var31 == false) {
                        Dimension.getLoaded();
                        var10013 = Dimension.equals(Dimension.NETHER);
                        if (var4 == null) {
                           break label196;
                        }

                        if (var10013 == 0) {
                           var10013 = var6;
                           int var17 = 2 ^ 3;
                           i(var7, (var17 != 0));
                           break label196;
                        }
                     }

                     var31 = var6;
                     if (var4 == null) {
                        break label184;
                     }

                     var10014 = 3 & 4;
                     boolean var10016 = true;
                     int var16 = var10014;
                     i(var7, (var16 != 0));
                  }

                  if (var31 == false) {
                     return;
                  }
               }

               ShortListHudElementImpl2(var24);
               return;
            }

            if (var4 != null) {
               if (var10013 != 0) {
                  ShortListHudElementImpl2(var24);
                  return;
               }

               var10013 = var6.ColorSetting$10;
               Boolean var35 = (Boolean)Setting.getValue();
               Boolean.booleanValue();
            }

            label186: {
               if (var4 != null) {
                  if (var10013 == 0) {
                     break label186;
                  }

                  var10013 = var10;
                  int var36 = 3 ^ 3;
                  boolean var38 = true;
                  class_2818.method_31602(var36);
               }

               Object var8 = var10013;
               int var10015 = 3 ^ 3;
               boolean var10017 = true;
               AtomicBoolean var9 = new AtomicBoolean((var10015 != 0));
               Object var21;
               var10013 = var21 = var8;

               do {
                  if (var10013 >= var25.length) {
                     var10013 = var9;
                     AtomicBoolean.get();
                     break;
                  }

                  class_2826 var11;
                  var10013 = var11 = var25[var21];
                  Predicate var37 = var0 -> class_2680.method_26204().equals(class_2246.field_27120);
                  var21++;
                  AtomicBoolean var20 = var9;
                  BiConsumer var18 = (var1x, var2) -> lambda$onChunkLoad$4(var20, (class_2382)var1x, (class_2680)var2);
                  Predicate var19 = var37;
                  org.rusherhack.client.GlobalsImpl5.Ż(var10013, var19, var18);
                  var10013 = var21;
               } while (var4 != null);

               if (var10013 == 0) {
                  return;
               }
            }

            IMixinPalettedContainer var28 = (IMixinPalettedContainer)class_2826.method_12265();
            IMixinPalettedContainer.getData();
            class_2837 var22 = class_6561.comp_119();
            class_2837 var39 = class_2837.method_12197();
            if (var4 != null) {
               if (var39 == 0) {
                  return;
               }

               var39 = var22 instanceof class_2834;
            }

            label143:
            if (var4 != null) {
               if (var39 != 0) {
                  var39 = var22;
                  int var10018 = 3 ^ 3;
                  boolean var10020 = true;
                  class_2680 var41 = (class_2680)class_2837.method_12288(var10018);
                  boolean var10019 = class_2680.method_26204().equals(class_2246.field_10124);
                  if (var4 == null) {
                     break label143;
                  }

                  if (var10019) {
                     ShortListHudElementImpl2(var24);
                     return;
                  }
               }

               var39 = var22 instanceof class_2814;
            }

            if (var39 != 0) {
               class_2826[] var30 = var25;
               int var26 = var25.length;
               class_2826 var40 = 5 >> 3;
               boolean var43 = true;
               class_2826 var29 = var40;

               while (var40 < var26) {
                  label188: {
                     var40 = var30[var29];
                     IMixinPalettedContainer var42 = (IMixinPalettedContainer)class_2826.method_12265();
                     class_6561 var27 = IMixinPalettedContainer.getData();
                     class_2837 var23;
                     boolean var44 = (var23 = class_6561.comp_119()) instanceof class_2834;
                     label128:
                     if (var4 != null) {
                        if (!var44) {
                           var44 = var23 instanceof class_2814;
                           if (var4 == null) {
                              break label128;
                           }

                           if (!var44 && var4 != null) {
                              break label188;
                           }
                        }

                        IntSet.clear();
                        class_6561.comp_118();
                        class_6490.method_21739(var6.C_0455::add);
                        class_2837.method_12197();
                     }

                     if (var4 == null) {
                        continue;
                     }

                     if (var6.C_0455 > IntSet.size()) {
                        ShortListHudElementImpl2(var24);
                        return;
                     }
                  }

                  var29++;
               }
            }
         }
      }
   }

   public Module_F6F54C() {
      super(MathUtils.$("hyQ_NiHwU"), WindowViewHandlerBase.$("!p\u000eq\u0005p\u000eq\u001djIw\fnIz\u0001l\u0007r\u001a"), ModuleCategory.WORLD);
      String var10016 = WindowViewHandlerBase.$(" w\u001f|\u001bj\f");
      int var10017 = 3 & 4;
      boolean var10019 = true;
      this.EventImpl7 = new BooleanSetting(var10016, Boolean.valueOf((var10017 != 0)));
      String var10015 = MathUtils.$("]JyThU");
      var10016 = WindowViewHandlerBase.$("(u\fk\u001djI\u007f\u0006kIw\fnIz\u0001l\u0007r\u001a");
      var10017 = 3 ^ 3;
      var10019 = true;
      this.ą = new BooleanSetting(var10015, var10016, Boolean.valueOf((var10017 != 0)));
      String var10014 = MathUtils.$("usSrB");
      var10017 = 3 & 5;
      this.Rusherhack$55 = new BooleanSetting(var10014, true & true);
      String var10013 = WindowViewHandlerBase.$("Z\u0001x\u001d");
      int var64 = 3 & 4;
      boolean var71 = true;
      this.Ԗ = new BooleanSetting(var10013, Boolean.valueOf((var64 != 0)));
      String var10012 = MathUtils.$("jsA");
      int var58 = 5 >> 3;
      boolean var69 = true;
      this.Rusherhack$98 = new BooleanSetting(var10012, Boolean.valueOf((var58 != 0)));
      String var10011 = WindowViewHandlerBase.$("Z\u0001l\u0007r9v\u001a");
      int var56 = 3 ^ 3;
      boolean var65 = true;
      this.Rusherhack$14 = new BooleanSetting(var10011, Boolean.valueOf((var56 != 0)));
      String var10010 = MathUtils.$("`nCoN");
      var10011 = WindowViewHandlerBase.$("P\u000ew\u0006k\fjIw\fnIj\fz\u001dp\u0006w\u001a9\u001cw\r|\u001b909\u0005|\u001f|\u00059Y");
      int var66 = 5 >> 2;
      this.ColorSetting$10 = new BooleanSetting(var10010, var10011, Boolean.valueOf((5 >> 2 != 0)));
      this.Module_1AAE58 = new NullSetting(MathUtils.$("tyHxCn\u0006OChRuH{U"));
      this.s = new NullSetting(WindowViewHandlerBase.$("Z\u0006u\u0006k\u001a"));
      String var10007 = MathUtils.$("ijCnQsTpB");
      boolean var47 = true;
      int var7 = 64;
      this.ArgImpl3 = new ColorSetting(var10007, ColorUtils.transparency(Color.GREEN, var7));
      String var10006 = WindowViewHandlerBase.$("W\fm\u0001|\u001b");
      boolean var37 = true;
      int var8 = 64;
      this.Ó = new ColorSetting(var10006, ColorUtils.transparency(Color.RED, var8));
      String var10005 = MathUtils.$("crB");
      int var10009 = 1;
      int var9 = 64;
      this.ա = new ColorSetting(var10005, ColorUtils.transparency(Color.GRAY, var9));
      this.Game$6 = new EnumSetting<>(WindowViewHandlerBase.$("@%|\u001f|\u0005"), Ń.VOID);
      String var10003 = MathUtils.$("_SoRsKEjyPyJ");
      int var10004 = 3 >> 2;
      boolean var18 = true;
      Integer var13 = var10004;
      boolean var20 = true;
      Integer var15 = -64;
      int var10008 = 1;
      (new NumberSetting<Integer>(var10003, var13, var15, 320)).Module_D75BB4 = NumberSetting.setVisibility(() -> {
         Ń var10001 = (Ń)Setting.getValue();
         return Ń.equals(Ń.CUSTOM);
      });
      int var12 = 3 & 4;
      var10011 = WindowViewHandlerBase.$("_\u0000u\u0005");
      int var67 = 4 ^ 5;
      this.Ԡ = new BooleanSetting(var10011, true ^ true);
      var10011 = MathUtils.$("iiRpOrC");
      int var68 = 3 & 5;
      this.ÿ = new BooleanSetting(var10011, true & true);
      this.ƫ = new NumberSetting<>(WindowViewHandlerBase.$(">p\rm\u0001"), 2.0F, 1.0F, 5.0F);
      this.ǫ = new HashMap<>();
      this.ȋ = new HashSet<>();
      this.Render$6 = new HashSet<>();
      boolean var16 = true;
      int var10 = var12;
      this.Ͱ = (var10 != 0);
      this.C_0455 = new IntOpenHashSet();
      Rusherhack$114 = this;
      org.rusherhack.client.RusherhackImpl49.Ɣ();
      String var14 = MathUtils.$("\u007fNiHwU");
      IFieldRegistry$Accessor var11 = () -> {
         String[] var3 = Ɛ.C_02B0();
         if (Globals.mc.field_1687 == null) {
            return null;
         }

         Object var10002 = class_638.method_27983();
         if (var3 != null) {
            if (!HashMap.containsKey(var10002)) {
               return null;
            }

            var10002 = this.ǫ;
            class_638.method_27983();
         }

         return HashMap.get(var10002);
      };
      FieldRegistryImpl.registerField(this, var14, var11);
      File.mkdirs();
      boolean var21 = true;
      Setting[] var17 = new Setting[4];
      boolean var22 = true;
      int var23 = 3 >> 2;
      var10009 = true;
      var17[var23] = this.Rusherhack$55;
      var10009 = 3 & 5;
      var17[3 & 5] = this.Ԗ;
      int var31 = 1;
      var17[2] = this.Rusherhack$98;
      var31 = true;
      var17[3] = this.Rusherhack$14;
      Setting.addSubSettings(var17);
      var10008 = true;
      Setting[] var19 = new Setting[5];
      var10008 = true;
      var10008 = 3 ^ 3;
      boolean var38 = true;
      var19[var10008] = this.s;
      int var39 = 3 & 5;
      var19[3 & 5] = this.Game$6;
      boolean var40 = true;
      var19[2] = this.Module_D75BB4;
      boolean var41 = true;
      var19[3] = this.Ԡ;
      boolean var42 = true;
      var19[4] = this.ÿ;
      Setting.addSubSettings(var19);
      var31 = true;
      Setting[] var24 = new Setting[3];
      var31 = true;
      var31 = 3 & 4;
      boolean var50 = true;
      var24[var31] = this.ArgImpl3;
      int var51 = 3 >> 1;
      var24[3 >> 1] = this.Ó;
      boolean var52 = true;
      var24[2] = this.ա;
      Setting.addSubSettings(var24);
      int var43 = 4 ^ 5;
      Setting[] var28 = new Setting[4 ^ 5];
      boolean var44 = true;
      int var45 = 3 ^ 3;
      boolean var57 = true;
      var28[var45] = this.ƫ;
      Setting.addSubSettings(var28);
      boolean var53 = true;
      Setting[] var36 = new Setting[5];
      boolean var54 = true;
      int var55 = 5 >> 3;
      boolean var59 = true;
      var36[var55] = this.Rusherhack$141;
      int var60 = 5 >> 2;
      var36[5 >> 2] = this.EventImpl7;
      boolean var61 = true;
      var36[2] = this.ą;
      boolean var62 = true;
      var36[3] = this.ColorSetting$10;
      boolean var63 = true;
      var36[4] = this.Module_1AAE58;
      Module.registerSettings(var36);
      org.rusherhack.client.RusherhackImpl49.C_0234();
      org.rusherhack.client.GlobalsImpl5.registerProcessee(new Ԏ());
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
