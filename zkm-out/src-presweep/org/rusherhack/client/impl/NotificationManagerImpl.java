package org.rusherhack.client.impl;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_303;
import net.minecraft.class_329;
import net.minecraft.class_332;
import net.minecraft.class_338;
import net.minecraft.class_5250;
import net.minecraft.class_7469;
import net.minecraft.class_7591;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.gui.IMixinChatComponent;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventMouse;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.api.ui.notification.RenderableNotification;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.LivingNotification;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.Setting;

public final class NotificationManagerImpl implements INotificationManager, IRenderable2D, Globals {
   private final List<LivingNotification> helpCommand;
   public static ImmutableMap<NotificationType, IGraphic> EventCancellableImpl16;
   private final List<RenderableNotification> AutoEat;
   private final Queue<Runnable> Rusherhack$3;
   private static final byte[] ϥ;
   private static int[] Ǝ;
   private static final Map j = new HashMap(13);

   public void Rusherhack$53(RenderableNotification var1) {
      RenderableNotification var2 = var1;
      List.add(var2);
   }

   public void ClickableImpl(class_2561 var1, int var2, class_2583 var3, int var4, boolean var5) {
      class_2561 var10 = var1;
      if (var5) {
         Logger.info(class_2561.getString());
      }

      if (Globals.mc.field_1687 != null) {
         int var9 = var4;
         class_2583 var8 = var3;
         int var7 = var2;
         class_2561 var6 = var10;
         Queue.add(() -> lambda$chat$2(var6, var7, var8, var9));
      }
   }

   public NotificationManagerImpl() {
      NotificationManagerImpl var3 = this;
      super();
      var3.helpCommand = new CopyOnWriteArrayList<>();
      var3.AutoEat = new CopyOnWriteArrayList<>();
      var3.Rusherhack$3 = new ConcurrentLinkedQueue<>();

      try {
         ImmutableMap.builder();
         NotificationType var12 = NotificationType.INFO;
         String var17 = InputBuilder.$("F\\GAQ[\\HWB\u001bNFHDA]JG\u0006ZF@@WLG\u0006]GRF\u001aZBN");
         boolean var10007 = true;
         boolean var10008 = true;
         Builder.put(var12, new VectorGraphic(var17, 112, 126));
         NotificationType var13 = NotificationType.WARNING;
         String var10005 = PlayerMessage.$("3\u001d2\u0000$\u001a)\t\"\u0003n\u000f3\t1\u0000(\u000b2G/\u00075\u0001\"\r2G6\t3\u0006(\u0006&F2\u001e&");
         var10008 = true;
         boolean var10009 = true;
         Builder.put(var13, new VectorGraphic(var10005, 128, 128));
         NotificationType var10003 = NotificationType.ERROR;
         String var20 = InputBuilder.$("[AZ\\LFAUJ_\u0006S[UY\\@WZ\u001bG[]]JQZ\u001bLF[[[\u001aZBN");
         var10009 = true;
         boolean var10010 = true;
         Builder.put(var10003, new VectorGraphic(var20, 128, 128));
         NotificationType var18 = NotificationType.HINT;
         String var21 = PlayerMessage.$("\u001a4\u001b)\r3\u0000 \u000b*G&\u001a \u0018)\u0001\"\u001bn\u0006.\u001c(\u000b$\u001bn\u0000(\u00065F2\u001e&");
         var10010 = true;
         boolean var10011 = true;
         Builder.put(var18, new VectorGraphic(var21, 128, 128));
         NotificationType var19 = NotificationType.DEBUG;
         String var23 = InputBuilder.$("[AZ\\LFAUJ_\u0006S[UY\\@WZ\u001bG[]]JQZ\u001b^U[Z@ZN\u001aZBN");
         var10011 = true;
         boolean var10012 = true;
         Builder.put(var19, new VectorGraphic(var23, 128, 128));
         EventCancellableImpl16 = Builder.build();

         try {
            ;
         } catch (Throwable var10) {
         }
      } catch (Throwable var11) {
         String var10001 = PlayerMessage.$(". \u0001-\r%H5\u0007a\u0004.\t%H/\u00075\u0001'\u0001\"\t5\u0001.\u0006a\u0001\"\u0007/\u001bo");
         int var10004 = 3 & 5;
         Object[] var10002 = new Object[3 & 5];
         int var15 = 1;
         var15 = 5 >> 3;
         boolean var10006 = true;
         var10002[var15] = var11;
         Object[] var8 = var10002;
         ILog.error(var10001, var8);
      }

      if (org.rusherhack.client.RusherhackImpl49.ծ) {
         org.rusherhack.client.RusherhackImpl49.Module_A8B988();
         IBindable var14 = () -> {
            ÿ var10001x = new ÿ();
            this(NotificationType.values(), ((Object[])(new Random()))[Random.nextInt(NotificationType.values().length)], this);
            Rusherhack$53(var10001x);
         };
         boolean var24 = true;
         KeyboardKey var9 = new KeyboardKey(296);
         BindManagerBase.register(var14, var9);
      }

      EventBus.subscribe(var3);
   }

   private static void RusherhackImpl9(class_2561 var0, int var1, class_2583 var2, int var3) {
      int var14 = var3;
      class_2561 var18 = var0;
      if (Globals.mc.field_1687 != null) {
         class_7591 var16 = new class_7591(var1, null, class_2561.method_43470(PlayerMessage.$(":4\u001b)\r3  \u000b*")), InputBuilder.$("f\\GAQ[|HWB"));
         class_2561.method_43470(PlayerMessage.$("\u001a"));
         class_2561.method_43470("rusherhack");
         class_5250.method_10852(class_5250.method_27696(var2));
         class_5250 var17 = class_5250.method_10852(class_2561.method_43470(InputBuilder.$("i\t")));
         boolean var10006 = true;
         int var11 = 256;
         byte[] var6;
         ByteBuffer.wrap(var6 = Arrays.copyOf(ϥ, var11));
         ByteBuffer.putInt(ϥ.length, var14);
         class_7469 var15 = new class_7469(var6);
         class_329.method_1743();
         class_5250 var10008 = class_5250.method_10852(var18);
         class_7591 var12 = var16;
         class_7469 var13 = var15;
         class_338.method_44811(var10008, var13, var12);
      }
   }

   static {
      Module_249EE9((int[])null);
      int var10002 = 1;
      int var10000 = (int)(new byte[8]);
      var10002 = true;
      var10002 = 5 >> 3;
      boolean var10004 = true;
      boolean var10005 = true;
      ((Object[])var10000)[var10002] = 13;
      boolean var10003 = true;
      ((Object[])var10000)[5 >> 2] = 14;
      var10004 = true;
      var10005 = true;
      ((Object[])var10000)[2] = 10;
      var10004 = true;
      var10005 = true;
      ((Object[])var10000)[3] = 13;
      var10004 = true;
      var10005 = true;
      ((Object[])var10000)[4] = 11;
      var10004 = true;
      var10005 = true;
      ((Object[])var10000)[5] = 14;
      var10004 = true;
      var10005 = true;
      ((Object[])var10000)[6] = 14;
      var10004 = true;
      var10005 = true;
      ((Object[])var10000)[7] = 15;
      ϥ = (byte[])var10000;
   }

   @Subscribe
   private void δ(EventMouse$Key var1) {
      int[] var4 = Rusherhack$49();
      EventMouse$Key var6 = var1;
      EventMouse$Key var10001 = EventMouse$Key.getAction();
      if (var4 == null) {
         int var10002 = 3 >> 1;
         int var10004 = 3 >> 1;
         if (var10001 != var10002) {
            return;
         }

         var10001 = var6;
         EventMouse$Key.getButton();
      }

      if (var10001 == 0) {
         Iterator var5 = List.iterator();

         while (Iterator.hasNext()) {
            RenderableNotification var7 = (RenderableNotification)Iterator.next();
            EventMouse.getMouseX();
            IClickable.mouseClicked(EventMouse.getMouseY(), (double)var6, EventMouse$Key.getButton());
         }
      }
   }

   @Subscribe(stage = Stage.PRE)
   private void Ɛ(EventRender2D var1) {
      NotificationManagerImpl var4 = this;
      Runnable var2;
      Object var10001 = var2 = (Runnable)Queue.poll();

      while (var10001 != null) {
         var10001 = var4;
         Runnable.run();
         Runnable var3 = (Runnable)Queue.poll();
      }
   }

   @Override
   public void chat(class_2561 var1, int var2, class_2583 var3, int var4) {
      int var16 = var4;
      Rusherhack$49();
      int var12 = 5 >> 2;
      int var13 = var16;
      class_2583 var14 = var3;
      int var15 = var2;
      ClickableImpl(var1, var15, var14, var13, (var12 != 0));
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      int[] var8 = Rusherhack$49();
      RenderContext var14 = var1;
      NotificationManagerImpl var15 = this;
      if (var8 == null) {
         if (List.isEmpty()) {
            return;
         }

         IRenderable2D.getRenderer();
         RenderContext.graphics();
         IFontRenderer var13 = IRenderable2D.getFontRenderer();
         IRenderer2D.begin((class_332)var15, var13);
      }

      Iterator var16 = List.iterator();

      do {
         if (!Iterator.hasNext()) {
            IRenderable2D.getRenderer();
            IRenderer2D.end();
            break;
         }

         RenderableNotification var10003 = (RenderableNotification)Iterator.next();
         IRenderable2D.render(var14);
      } while (var8 == null);
   }

   public void C_0515(Notification var1) {
      Object var8;
      label29: {
         int[] var4 = Rusherhack$49();
         Notification var5 = var1;
         NotificationManagerImpl var7 = this;
         var8 = var5 instanceof LivingNotification;
         if (var4 == null) {
            if (var8 == 0) {
               return;
            }

            var8 = var7.helpCommand;
            List.add((LivingNotification)var5);
            if (var4 != null) {
               break label29;
            }

            boolean var10001 = var5 instanceof RenderableNotification;
         }

         if (var8 == 0) {
            return;
         }

         var8 = var5;
      }

      RenderableNotification var6 = (RenderableNotification)var8;
      Rusherhack$53(var6);
   }

   @Subscribe
   private void Rusherhack$113(EventUpdate var1) {
      List.removeIf(LivingNotification::shouldKillSelf);
      List.removeIf(LivingNotification::shouldKillSelf);
      List.forEach(ITickable::tick);
   }

   @Override
   public void send(NotificationType param1, String param2, class_2561 param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1), const(2)], [const(3)], [const(4)], [const(5)], [null]] for selector of type Lorg/rusherhack/core/notification/NotificationType;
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
      // 000: aload 0
      // 001: astore 8
      // 003: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.Rusherhack$49 ()[I
      // 006: aload 3
      // 007: invokestatic net/minecraft/class_2561.getString ()Ljava/lang/String;
      // 00a: checkcast java/lang/String
      // 00d: invokestatic org/rusherhack/client/api/utils/ChatUtils.stripFormatting (Ljava/lang/String;)Ljava/lang/String;
      // 010: astore 0
      // 011: astore 7
      // 013: ldc_w ""
      // 016: astore 9
      // 018: aload 2
      // 019: aload 7
      // 01b: ifnonnull 063
      // 01e: invokestatic java/lang/String.isEmpty ()Z
      // 021: ifne 089
      // 024: goto 02e
      // 027: checkcast java/lang/Throwable
      // 02a: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 02d: athrow
      // 02e: ldc_w "r\u0011Zi\t"
      // 031: checkcast java/lang/String
      // 034: invokestatic org/rusherhack/client/api/utils/InputBuilder.$ (Ljava/lang/String;)Ljava/lang/String;
      // 037: bipush 4
      // 038: bipush 5
      // 039: ixor
      // 03a: dup
      // 03b: dup
      // 03c: pop2
      // 03d: anewarray 4
      // 040: bipush 1
      // 041: dup
      // 042: pop2
      // 043: dup
      // 044: bipush 2
      // 045: bipush 5
      // 046: iand
      // 047: bipush 1
      // 048: dup
      // 049: pop2
      // 04a: aload 2
      // 04b: aastore
      // 04c: astore 16
      // 04e: checkcast java/lang/String
      // 051: aload 16
      // 053: checkcast [Ljava/lang/Object;
      // 056: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 059: goto 063
      // 05c: checkcast java/lang/Throwable
      // 05f: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 062: athrow
      // 063: astore 9
      // 065: aload 7
      // 067: ifnull 0bd
      // 06a: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 06d: ifeq 085
      // 070: goto 07a
      // 073: checkcast java/lang/Throwable
      // 076: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 079: athrow
      // 07a: bipush 0
      // 07b: goto 086
      // 07e: checkcast java/lang/Throwable
      // 081: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 084: athrow
      // 085: bipush 1
      // 086: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 089: aload 1
      // 08a: ifnull 0bd
      // 08d: ldc_w "\u001aM25a"
      // 090: checkcast java/lang/String
      // 093: invokestatic org/rusherhack/client/api/utils/objects/PlayerMessage.$ (Ljava/lang/String;)Ljava/lang/String;
      // 096: bipush 3
      // 097: bipush 5
      // 098: iand
      // 099: dup
      // 09a: dup
      // 09b: pop2
      // 09c: anewarray 4
      // 09f: bipush 1
      // 0a0: dup
      // 0a1: pop2
      // 0a2: dup
      // 0a3: bipush 3
      // 0a4: bipush 2
      // 0a5: ishr
      // 0a6: bipush 1
      // 0a7: dup
      // 0a8: pop2
      // 0a9: aload 1
      // 0aa: invokestatic org/rusherhack/core/notification/NotificationType.name ()Ljava/lang/String;
      // 0ad: aastore
      // 0ae: astore 17
      // 0b0: checkcast java/lang/String
      // 0b3: aload 17
      // 0b5: checkcast [Ljava/lang/Object;
      // 0b8: invokestatic java/lang/String.format (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
      // 0bb: astore 9
      // 0bd: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 0c0: astore 2
      // 0c1: aload 1
      // 0c2: ifnull 182
      // 0c5: getstatic org/rusherhack/client/impl/Rusherhack$120.î [I
      // 0c8: aload 1
      // 0c9: invokestatic org/rusherhack/core/notification/NotificationType.ordinal ()I
      // 0cc: iaload
      // 0cd: tableswitch 176 1 5 42 42 88 123 159
      // 0f0: checkcast java/lang/Throwable
      // 0f3: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0f6: athrow
      // 0f7: getstatic org/rusherhack/client/C_045F.Module_E56D34 Lorg/rusherhack/core/logging/Logger;
      // 0fa: goto 104
      // 0fd: checkcast java/lang/Throwable
      // 100: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 103: athrow
      // 104: bipush 0
      // 105: ifne 169
      // 108: aload 9
      // 10a: aload 0
      // 10b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 110: checkcast java/lang/String
      // 113: invokestatic org/rusherhack/core/logging/Logger.info (Ljava/lang/String;)V
      // 116: aload 7
      // 118: ifnull 19d
      // 11b: goto 125
      // 11e: checkcast java/lang/Throwable
      // 121: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 124: athrow
      // 125: getstatic org/rusherhack/client/C_045F.Module_E56D34 Lorg/rusherhack/core/logging/Logger;
      // 128: aload 9
      // 12a: aload 0
      // 12b: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 130: checkcast java/lang/String
      // 133: invokestatic org/rusherhack/core/logging/Logger.warn (Ljava/lang/String;)V
      // 136: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 139: getstatic net/minecraft/class_124.field_1054 Lnet/minecraft/class_124;
      // 13c: checkcast net/minecraft/class_124
      // 13f: invokestatic net/minecraft/class_2583.method_10977 (Lnet/minecraft/class_124;)Lnet/minecraft/class_2583;
      // 142: astore 2
      // 143: aload 7
      // 145: ifnull 19d
      // 148: getstatic org/rusherhack/client/C_045F.Module_E56D34 Lorg/rusherhack/core/logging/Logger;
      // 14b: aload 9
      // 14d: aload 0
      // 14e: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 153: checkcast java/lang/String
      // 156: invokestatic org/rusherhack/core/logging/Logger.error (Ljava/lang/String;)V
      // 159: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 15c: getstatic net/minecraft/class_124.field_1061 Lnet/minecraft/class_124;
      // 15f: checkcast net/minecraft/class_124
      // 162: invokestatic net/minecraft/class_2583.method_10977 (Lnet/minecraft/class_124;)Lnet/minecraft/class_2583;
      // 165: astore 2
      // 166: goto 19d
      // 169: goto 104
      // 16c: getstatic org/rusherhack/client/C_045F.Module_E56D34 Lorg/rusherhack/core/logging/Logger;
      // 16f: aload 9
      // 171: aload 0
      // 172: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 177: checkcast java/lang/String
      // 17a: invokestatic org/rusherhack/core/logging/Logger.debug (Ljava/lang/String;)V
      // 17d: aload 7
      // 17f: ifnull 19d
      // 182: getstatic org/rusherhack/client/C_045F.Module_E56D34 Lorg/rusherhack/core/logging/Logger;
      // 185: aload 9
      // 187: aload 0
      // 188: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 18d: checkcast java/lang/String
      // 190: invokestatic org/rusherhack/core/logging/Logger.info (Ljava/lang/String;)V
      // 193: goto 19d
      // 196: checkcast java/lang/Throwable
      // 199: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 19c: athrow
      // 19d: getstatic org/rusherhack/client/impl/Module_2F0796.Ȥ Lorg/rusherhack/core/setting/EnumSetting;
      // 1a0: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1a3: checkcast org/rusherhack/client/impl/C_020D
      // 1a6: getstatic org/rusherhack/client/impl/C_020D.HUD Lorg/rusherhack/client/impl/C_020D;
      // 1a9: invokestatic org/rusherhack/client/impl/C_020D.equals (Ljava/lang/Object;)Z
      // 1ac: aload 7
      // 1ae: ifnonnull 1cf
      // 1b1: ifne 1ce
      // 1b4: goto 1be
      // 1b7: checkcast java/lang/Throwable
      // 1ba: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1bd: athrow
      // 1be: bipush 2
      // 1bf: bipush 3
      // 1c0: ixor
      // 1c1: dup
      // 1c2: dup
      // 1c3: pop2
      // 1c4: goto 1d2
      // 1c7: checkcast java/lang/Throwable
      // 1ca: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1cd: athrow
      // 1ce: bipush 0
      // 1cf: bipush 1
      // 1d0: dup
      // 1d1: pop2
      // 1d2: istore 0
      // 1d3: getstatic org/rusherhack/client/impl/Module_2F0796.Ȥ Lorg/rusherhack/core/setting/EnumSetting;
      // 1d6: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1d9: checkcast org/rusherhack/client/impl/C_020D
      // 1dc: getstatic org/rusherhack/client/impl/C_020D.CHAT Lorg/rusherhack/client/impl/C_020D;
      // 1df: invokestatic org/rusherhack/client/impl/C_020D.equals (Ljava/lang/Object;)Z
      // 1e2: aload 7
      // 1e4: ifnonnull 205
      // 1e7: ifne 204
      // 1ea: goto 1f4
      // 1ed: checkcast java/lang/Throwable
      // 1f0: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1f3: athrow
      // 1f4: bipush 5
      // 1f5: bipush 2
      // 1f6: ishr
      // 1f7: dup
      // 1f8: dup
      // 1f9: pop2
      // 1fa: goto 208
      // 1fd: checkcast java/lang/Throwable
      // 200: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 203: athrow
      // 204: bipush 0
      // 205: bipush 1
      // 206: dup
      // 207: pop2
      // 208: istore 10
      // 20a: new org/rusherhack/client/api/events/client/internal/EventNotification
      // 20d: dup
      // 20e: aload 1
      // 20f: aload 3
      // 210: iload 0
      // 211: iload 10
      // 213: invokespecial org/rusherhack/client/api/events/client/internal/EventNotification.<init> (Lorg/rusherhack/core/notification/NotificationType;Lnet/minecraft/class_2561;ZZ)V
      // 216: astore 11
      // 218: getstatic org/rusherhack/client/C_045F.Վ Lorg/rusherhack/core/event/EventBus;
      // 21b: aload 11
      // 21d: checkcast org/rusherhack/core/event/type/Event
      // 220: invokestatic org/rusherhack/core/event/EventBus.post (Lorg/rusherhack/core/event/type/Event;)V
      // 223: aload 11
      // 225: invokestatic org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 228: aload 7
      // 22a: ifnonnull 243
      // 22d: ifeq 23b
      // 230: goto 23a
      // 233: checkcast java/lang/Throwable
      // 236: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 239: athrow
      // 23a: return
      // 23b: aload 8
      // 23d: iload 4
      // 23f: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.Ȁ (I)V
      // 242: iload 0
      // 243: aload 7
      // 245: ifnonnull 2f8
      // 248: ifeq 2f6
      // 24b: goto 255
      // 24e: checkcast java/lang/Throwable
      // 251: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 254: athrow
      // 255: getstatic org/rusherhack/client/impl/Module_2F0796.C_0439 Lorg/rusherhack/core/setting/BooleanSetting;
      // 258: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 25b: checkcast java/lang/Boolean
      // 25e: invokestatic java/lang/Boolean.booleanValue ()Z
      // 261: ifeq 287
      // 264: goto 26e
      // 267: checkcast java/lang/Throwable
      // 26a: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 26d: athrow
      // 26e: aload 9
      // 270: checkcast java/lang/String
      // 273: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 276: aload 3
      // 277: checkcast net/minecraft/class_2561
      // 27a: invokestatic net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 27d: goto 28b
      // 280: checkcast java/lang/Throwable
      // 283: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 286: athrow
      // 287: aload 3
      // 288: invokestatic net/minecraft/class_2561.method_27661 ()Lnet/minecraft/class_5250;
      // 28b: astore 0
      // 28c: getstatic org/rusherhack/client/impl/Module_2F0796.ListItemContent$4 Lorg/rusherhack/core/setting/BooleanSetting;
      // 28f: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 292: checkcast java/lang/Boolean
      // 295: invokestatic java/lang/Boolean.booleanValue ()Z
      // 298: aload 7
      // 29a: ifnonnull 2c9
      // 29d: ifeq 2bd
      // 2a0: goto 2aa
      // 2a3: checkcast java/lang/Throwable
      // 2a6: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2a9: athrow
      // 2aa: aload 0
      // 2ab: aload 2
      // 2ac: checkcast net/minecraft/class_2583
      // 2af: invokestatic net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 2b2: pop
      // 2b3: goto 2bd
      // 2b6: checkcast java/lang/Throwable
      // 2b9: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2bc: athrow
      // 2bd: invokestatic org/rusherhack/client/api/RusherHackAPI.colors ()Lorg/rusherhack/client/api/system/Colors;
      // 2c0: invokestatic org/rusherhack/client/api/system/Colors.primaryColor ()Lorg/rusherhack/client/api/setting/ColorSetting;
      // 2c3: invokestatic org/rusherhack/client/api/setting/ColorSetting.getRealValue ()Ljava/awt/Color;
      // 2c6: invokestatic java/awt/Color.getRGB ()I
      // 2c9: istore 2
      // 2ca: aload 8
      // 2cc: aload 0
      // 2cd: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 2d0: iload 2
      // 2d1: dup_x1
      // 2d2: invokestatic net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 2d5: iload 4
      // 2d7: bipush 2
      // 2d8: bipush 5
      // 2d9: iand
      // 2da: bipush 1
      // 2db: dup
      // 2dc: pop2
      // 2dd: istore 18
      // 2df: astore 19
      // 2e1: istore 20
      // 2e3: astore 21
      // 2e5: checkcast net/minecraft/class_2561
      // 2e8: aload 21
      // 2ea: iload 20
      // 2ec: checkcast net/minecraft/class_2583
      // 2ef: aload 19
      // 2f1: iload 18
      // 2f3: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.ClickableImpl (Lnet/minecraft/class_2561;ILnet/minecraft/class_2583;IZ)V
      // 2f6: iload 10
      // 2f8: aload 7
      // 2fa: ifnonnull 33a
      // 2fd: ifeq 33b
      // 300: goto 30a
      // 303: checkcast java/lang/Throwable
      // 306: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 309: athrow
      // 30a: aload 8
      // 30c: checkcast org/rusherhack/client/impl/NotificationManagerImpl
      // 30f: getfield org/rusherhack/client/impl/NotificationManagerImpl.Rusherhack$3 Ljava/util/Queue;
      // 312: aload 8
      // 314: aload 3
      // 315: aload 1
      // 316: iload 4
      // 318: istore 25
      // 31a: astore 24
      // 31c: astore 23
      // 31e: astore 22
      // 320: aload 22
      // 322: aload 23
      // 324: aload 24
      // 326: iload 25
      // 328: invokedynamic run (Lorg/rusherhack/client/impl/NotificationManagerImpl;Lnet/minecraft/class_2561;Lorg/rusherhack/core/notification/NotificationType;I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/NotificationManagerImpl.lambda$wrap$1 (Lorg/rusherhack/client/impl/NotificationManagerImpl;Lnet/minecraft/class_2561;Lorg/rusherhack/core/notification/NotificationType;I)V, ()V ]
      // 32d: invokestatic java/util/Queue.add (Ljava/lang/Object;)Z
      // 330: goto 33a
      // 333: checkcast java/lang/Throwable
      // 336: invokestatic org/rusherhack/client/impl/NotificationManagerImpl.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 339: athrow
      // 33a: pop
      // 33b: return
   }

   private void Ȁ(int var1) {
      Rusherhack$49();
      EnumSetting var10001 = Module_2F0796.C_038C;
      K var8 = (K)Setting.getValue();
      EnumSetting var4 = var10001;
      K var25 = (K)var1;
      if (var4 == null) {
         if (var1 == 0) {
            return;
         }

         var25 = var8;
         K.equals(K.OFF);
      }

      if (var25 == 0) {
         Iterator var7 = List.iterator();

         while (Iterator.hasNext()) {
            LivingNotification var20 = (LivingNotification)Iterator.next();
            if (var4 == null) {
               if (!K.equals(K.ALL) && var4 == null && Notification.getID() != var1) {
                  continue;
               }

               LivingNotification.kill();
            }

            if (var4 != null) {
               break;
            }
         }

         IMixinChatComponent var22 = (IMixinChatComponent)class_329.method_1743();
         HashSet var21 = new HashSet();
         IMixinChatComponent.getAllMessages();
         Iterator var5 = List.iterator();

         label95:
         while (true) {
            class_303 var9;
            ByteBuffer var30;
            while (true) {
               while (true) {
                  if (!Iterator.hasNext()) {
                     break label95;
                  }

                  var9 = (class_303)Iterator.next();
                  class_7469 var10;
                  class_7469 var10009 = var10 = class_303.comp_915();
                  if (var4 != null) {
                     break;
                  }

                  if (var10009 != null) {
                     break;
                  }
               }

               byte[] var23;
               byte[] var10010 = var23 = class_7469.comp_925();
               int var10011 = 2 & 5;
               boolean var10013 = true;
               int var15 = ϥ.length;
               int var16 = var10011;
               byte[] var29 = Arrays.copyOfRange(var10010, var16, var15);
               byte[] var17 = ϥ;
               var30 = Arrays.equals(var29, var17);
               if (var4 != null) {
                  break;
               }

               if (var30 != false) {
                  var30 = ByteBuffer.wrap(var23);
                  ByteBuffer.getInt(ϥ.length);
                  break;
               }
            }

            ByteBuffer var24 = var30;
            boolean var32 = K.equals(K.ALL);
            label77:
            if (var4 == null) {
               if (!var32) {
                  if (var4 != null) {
                     break label77;
                  }

                  if (var24 != var1) {
                     continue;
                  }
               }

               Set.add(var9);
            }

            if (var4 != null) {
               break;
            }
         }

         if (!Set.isEmpty()) {
            try {
               List var31 = IMixinChatComponent.getAllMessages();
               List.removeAll(var21);
               RusherHackAPI.schedule(var31::invokeRefreshTrimmedMessage);
               return;
            } catch (Throwable var19) {
               String var26 = InputBuilder.$("oU@XLP\t@F\u0014O]E@LF\tWAU]\u0014G[]]O]JU]]FZ\b");
               int var10004 = 3 >> 1;
               Object[] var10002 = new Object[3 >> 1];
               int var27 = 1;
               var27 = 3 & 4;
               boolean var10006 = true;
               var10002[var27] = var19;
               Object[] var18 = var10002;
               ILog.warn(var26, var18);
            }
         }
      }
   }

   @Override
   public boolean shouldNotifyModuleToggles() {
      Boolean var10001 = (Boolean)Setting.getValue();
      return Boolean.booleanValue();
   }

   public List<RenderableNotification> C_0439() {
      return this.AutoEat;
   }

   public static void Module_249EE9(int[] var0) {
      Ǝ = var0;
   }

   public static int[] Rusherhack$49() {
      return Ǝ;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
