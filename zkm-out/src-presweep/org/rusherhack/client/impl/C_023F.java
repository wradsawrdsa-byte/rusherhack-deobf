package org.rusherhack.client.impl;

import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_2703;
import net.minecraft.class_2761;
import net.minecraft.class_310;
import net.minecraft.class_640;
import net.minecraft.class_642;
import net.minecraft.class_7438;
import net.minecraft.class_7439;
import net.minecraft.class_7828;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinClientPacketListener;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;

public final class C_023F implements IServerState, Globals {
   private int GlobalsImpl8;
   private List<class_640> Ԉ;
   private float հ;
   private final LinkedList<Double> PopupWindow$2;
   private long ѽ;
   private final int ʴ;
   private double ղ;
   private float Rusherhack$23;
   private boolean Rusherhack$37;
   private boolean Ů;
   private class_10185 ŕ;
   public static final C_023F ѣ;
   private double ӂ;
   private double GlobalsImpl7;
   private float ԙ;
   private long RusherhackImpl36;
   private static Setting[] NumberSetting$2;
   private static final long b = 30704157353227L;
   private static final long g;

   @Override
   public float getPing() {
      return E.ʨ();
   }

   private C_023F() {
      long var10004 = g;
      long var10006 = g;
      int var10010 = 3 >> 2;
      super();
      ArrayList var7 = new ArrayList();
      this.Ԉ = var7;
      boolean var10012 = true;
      int var8 = var10010;
      this.Ů = (var8 != 0);
      boolean var14 = true;
      this.ʴ = 20;
      long var9 = var10006;
      this.RusherhackImpl36 = var9;
      long var11 = var10004;
      this.ѽ = var11;
      this.PopupWindow$2 = new LinkedList<>();
      float var13 = 20.0F;
      this.Rusherhack$23 = var13;
   }

   @Override
   public String getServerIP() {
      Setting[] var3 = Ӫ();
      Object var10001 = class_310.method_1558();
      if (var3 != null) {
         if (var10001 == null) {
            return DispatchException.$("\u0006)\t'\u0006.\u00055\u001e");
         }

         var10001 = Globals.mc;
         class_310.method_1558();
      }

      return ((class_642)var10001).field_3761;
   }

   @Subscribe(stage = Stage.POST)
   private void C_0236(EventPacket$Receive var1) {
      label20: {
         Setting[] var4 = Ӫ();
         EventPacket$Receive var10 = var1;
         var11 = this;
         EventPacket$Receive var10001 = EventPacket.getPacket() instanceof class_2703;
         if (var4 != null) {
            if (var10001 != false) {
               break label20;
            }

            var10001 = var10;
            boolean var10002 = EventPacket.getPacket() instanceof class_7828;
         }

         if (var10001 == false) {
            return;
         }
      }

      int var9 = 5 >> 2;
      var11.Ů = (var9 != 0);
   }

   @Override
   public long getLastUpdate() {
      return this.ѽ;
   }

   @Subscribe
   private void հ(EventPacket$Receive var1) {
      Setting[] var4;
      long var5;
      EventPacket$Receive var10001;
      EventPacket$Receive var20 = var1;
      var22 = this;
      Setting[] var25 = Ӫ();
      var5 = System.currentTimeMillis();
      var4 = var25;
      var10001 = EventPacket.getPacket() instanceof class_7438;
      label69:
      if (var4 != null) {
         if (var10001 == false) {
            var10001 = var20;
            boolean var10002 = EventPacket.getPacket() instanceof class_7439;
            if (var4 == null) {
               break label69;
            }

            if (!var10002) {
               long var13 = var5;
               var22.ѽ = var13;
            }
         }

         var10001 = var20;
         boolean var26 = EventPacket.getPacket() instanceof class_2761;
      }

      if (var10001 != false && Globals.mc.field_1687 != null) {
         int var27 = LinkedList.size();
         if (var4 != null) {
            boolean var10005 = true;
            if (var27 >= 5) {
               long var7 = var5 - var22.RusherhackImpl36;
               long var17 = var5;
               var22.RusherhackImpl36 = var17;
               double var23 = 1000.0 / var7 * 20.0;
               LinkedList.add(var23);
               if (var4 != null) {
                  int var10004 = LinkedList.size();
                  boolean var10007 = true;
                  if (var10004 > 60) {
                     LinkedList.removeFirst();
                  }

                  var23 = 0.0;
               }

               Iterator var21 = LinkedList.descendingIterator();
               int var28 = 5 >> 3;
               boolean var10006 = true;
               int var24 = var28;

               while (Iterator.hasNext()) {
                  boolean var10008 = true;
                  if (var24 >= 20) {
                     break;
                  }

                  Double var29 = (Double)Iterator.next();
                  var24++;
                  var23 = var29 + Double.doubleValue();
               }

               float var19 = (float)(var23 / var24);
               var22.Rusherhack$23 = var19;
               return;
            }

            LinkedList.add(20.0);
            long var15 = var5;
            var22.RusherhackImpl36 = var15;
         }
      }
   }

   @Subscribe
   private void Ӟ(EventPlayerConnection var1) {
      C_023F var9 = this;
      int var8 = 3 & 5;
      var9.Ů = (var8 != 0);
   }

   @Override
   public double getPlayerX() {
      return this.ղ;
   }

   @Override
   public float getTPS(boolean var1) {
      Setting[] var4 = Ӫ();
      boolean var5 = var1;
      C_023F var6 = this;
      return var5 ? Math.min(var6.Rusherhack$23, 20.0F) : var6.Rusherhack$23;
   }

   @Override
   public boolean isPlayerSprinting() {
      return this.Rusherhack$37;
   }

   @Subscribe
   private void Œ(EventUpdate var1) {
      C_023F var11 = this;
      if (var11.Ů) {
         try {
            ImmutableMap var10 = ImmutableMap.copyOf(IMixinClientPacketListener.getPlayerInfoMap());
            CopyOnWriteArrayList var10002 = new CopyOnWriteArrayList();
            this(ImmutableMap.values());
            CopyOnWriteArrayList var8 = var10002;
            ((C_023F)var10002).Ԉ = var8;
            return;
         } catch (Throwable var9) {
         }
      }
   }

   @Override
   public double getPlayerY() {
      return this.GlobalsImpl7;
   }

   @Subscribe
   private void ArgImpl11(EventQuit var1) {
      C_023F var9 = this;
      int var8 = 2 ^ 3;
      var9.Ů = (var8 != 0);
   }

   @Override
   public double getPlayerZ() {
      return this.ӂ;
   }

   @Subscribe
   private void î(EventLoadWorld var1) {
      C_023F var11 = this;
      Object var10001 = 3 >> 1;
      LinkedList var10003 = var11.PopupWindow$2;
      LinkedList.clear();
      long var8 = System.currentTimeMillis();
      ((C_023F)var10003).RusherhackImpl36 = var8;
      boolean var10004 = true;
      C_023F var10 = var11;
      ((C_023F)var10001).Ů = (boolean)var10;
   }

   public class_1799 İ(class_1268 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [null]] for selector of type Lnet/minecraft/class_1268;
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
      // 00: invokestatic org/rusherhack/client/impl/C_023F.Ӫ ()[Lorg/rusherhack/core/setting/Setting;
      // 03: astore 4
      // 05: aload 0
      // 06: aload 1
      // 07: astore 0
      // 08: astore 1
      // 09: getstatic org/rusherhack/client/impl/Rusherhack$157.ResizeableWindowImpl2 [I
      // 0c: aload 0
      // 0d: invokestatic net/minecraft/class_1268.ordinal ()I
      // 10: iaload
      // 11: lookupswitch 27 2 1 37 2 61
      // 2c: new java/lang/MatchException
      // 2f: dup
      // 30: aconst_null
      // 31: dup
      // 32: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 35: athrow
      // 36: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 39: bipush 0
      // 3a: ifne 39
      // 3d: checkcast net/minecraft/class_310
      // 40: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 43: invokestatic net/minecraft/class_746.method_31548 ()Lnet/minecraft/class_1661;
      // 46: aload 1
      // 47: invokestatic org/rusherhack/client/impl/C_023F.getPlayerSlot ()I
      // 4a: invokestatic net/minecraft/class_1661.method_5438 (I)Lnet/minecraft/class_1799;
      // 4d: areturn
      // 4e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 51: checkcast net/minecraft/class_310
      // 54: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 57: invokestatic net/minecraft/class_746.method_6079 ()Lnet/minecraft/class_1799;
      // 5a: goto 5d
      // 5d: areturn
   }

   @Subscribe(stage = Stage.POST, priority = -1337)
   private void Э(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [null]] for selector of type Lnet/minecraft/class_2848$class_2849;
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
      // 000: invokestatic org/rusherhack/client/impl/C_023F.Ӫ ()[Lorg/rusherhack/core/setting/Setting;
      // 003: astore 4
      // 005: aload 0
      // 006: astore 5
      // 008: aload 1
      // 009: invokestatic org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 00c: ifne 025
      // 00f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 012: checkcast net/minecraft/class_310
      // 015: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 018: ifnonnull 02d
      // 01b: goto 025
      // 01e: checkcast java/lang/MatchException
      // 021: invokestatic org/rusherhack/client/impl/C_023F.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 024: athrow
      // 025: return
      // 026: checkcast java/lang/MatchException
      // 029: invokestatic org/rusherhack/client/impl/C_023F.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 02c: athrow
      // 02d: aload 1
      // 02e: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 031: dup
      // 032: astore 6
      // 034: instanceof net/minecraft/class_2851
      // 037: aload 4
      // 039: ifnull 06a
      // 03c: ifeq 060
      // 03f: goto 049
      // 042: checkcast java/lang/MatchException
      // 045: invokestatic org/rusherhack/client/impl/C_023F.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 048: athrow
      // 049: aload 6
      // 04b: checkcast net/minecraft/class_2851
      // 04e: astore 0
      // 04f: aload 5
      // 051: aload 0
      // 052: invokestatic net/minecraft/class_2851.comp_3139 ()Lnet/minecraft/class_10185;
      // 055: astore 11
      // 057: checkcast org/rusherhack/client/impl/C_023F
      // 05a: aload 11
      // 05c: putfield org/rusherhack/client/impl/C_023F.ŕ Lnet/minecraft/class_10185;
      // 05f: return
      // 060: aload 1
      // 061: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 064: dup
      // 065: astore 6
      // 067: instanceof net/minecraft/class_2848
      // 06a: aload 4
      // 06c: ifnull 0f0
      // 06f: ifeq 0e6
      // 072: goto 07c
      // 075: checkcast java/lang/MatchException
      // 078: invokestatic org/rusherhack/client/impl/C_023F.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07b: athrow
      // 07c: aload 6
      // 07e: checkcast net/minecraft/class_2848
      // 081: astore 0
      // 082: getstatic org/rusherhack/client/impl/Rusherhack$157.Module_F6F54C [I
      // 085: aload 0
      // 086: invokestatic net/minecraft/class_2848.method_12365 ()Lnet/minecraft/class_2848$class_2849;
      // 089: invokestatic net/minecraft/class_2848$class_2849.ordinal ()I
      // 08c: iaload
      // 08d: lookupswitch 88 2 1 27 2 70
      // 0a8: aload 5
      // 0aa: goto 0b4
      // 0ad: checkcast java/lang/MatchException
      // 0b0: invokestatic org/rusherhack/client/impl/C_023F.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b3: athrow
      // 0b4: bipush 0
      // 0b5: ifne 0d0
      // 0b8: bipush 3
      // 0b9: bipush 1
      // 0ba: ishr
      // 0bb: dup
      // 0bc: dup
      // 0bd: pop2
      // 0be: istore 12
      // 0c0: checkcast org/rusherhack/client/impl/C_023F
      // 0c3: iload 12
      // 0c5: putfield org/rusherhack/client/impl/C_023F.Rusherhack$37 Z
      // 0c8: return
      // 0c9: checkcast java/lang/MatchException
      // 0cc: invokestatic org/rusherhack/client/impl/C_023F.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cf: athrow
      // 0d0: goto 0b4
      // 0d3: aload 5
      // 0d5: bipush 2
      // 0d6: bipush 5
      // 0d7: iand
      // 0d8: bipush 1
      // 0d9: dup
      // 0da: pop2
      // 0db: istore 13
      // 0dd: checkcast org/rusherhack/client/impl/C_023F
      // 0e0: iload 13
      // 0e2: putfield org/rusherhack/client/impl/C_023F.Rusherhack$37 Z
      // 0e5: return
      // 0e6: aload 1
      // 0e7: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 0ea: dup
      // 0eb: astore 6
      // 0ed: instanceof net/minecraft/class_2828
      // 0f0: aload 4
      // 0f2: ifnull 1e2
      // 0f5: ifeq 1c9
      // 0f8: goto 102
      // 0fb: checkcast java/lang/MatchException
      // 0fe: invokestatic org/rusherhack/client/impl/C_023F.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 101: athrow
      // 102: aload 6
      // 104: checkcast net/minecraft/class_2828
      // 107: dup
      // 108: astore 0
      // 109: invokestatic net/minecraft/class_2828.method_36171 ()Z
      // 10c: aload 4
      // 10e: ifnull 18e
      // 111: ifeq 17b
      // 114: goto 11e
      // 117: checkcast java/lang/MatchException
      // 11a: invokestatic org/rusherhack/client/impl/C_023F.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 11d: athrow
      // 11e: aload 0
      // 11f: aload 5
      // 121: dup_x1
      // 122: aload 5
      // 124: aload 0
      // 125: dup_x1
      // 126: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 129: checkcast net/minecraft/class_310
      // 12c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 12f: invokestatic net/minecraft/class_746.method_23317 ()D
      // 132: invokestatic net/minecraft/class_2828.method_12269 (D)D
      // 135: dstore 14
      // 137: checkcast org/rusherhack/client/impl/C_023F
      // 13a: dload 14
      // 13c: putfield org/rusherhack/client/impl/C_023F.ղ D
      // 13f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 142: checkcast net/minecraft/class_310
      // 145: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 148: invokestatic net/minecraft/class_746.method_23318 ()D
      // 14b: invokestatic net/minecraft/class_2828.method_12268 (D)D
      // 14e: dstore 16
      // 150: checkcast org/rusherhack/client/impl/C_023F
      // 153: dload 16
      // 155: putfield org/rusherhack/client/impl/C_023F.GlobalsImpl7 D
      // 158: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 15b: checkcast net/minecraft/class_310
      // 15e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 161: invokestatic net/minecraft/class_746.method_23321 ()D
      // 164: invokestatic net/minecraft/class_2828.method_12274 (D)D
      // 167: dstore 18
      // 169: checkcast org/rusherhack/client/impl/C_023F
      // 16c: dload 18
      // 16e: putfield org/rusherhack/client/impl/C_023F.ӂ D
      // 171: goto 17b
      // 174: checkcast java/lang/MatchException
      // 177: invokestatic org/rusherhack/client/impl/C_023F.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 17a: athrow
      // 17b: aload 0
      // 17c: aload 4
      // 17e: ifnull 192
      // 181: invokestatic net/minecraft/class_2828.method_36172 ()Z
      // 184: goto 18e
      // 187: checkcast java/lang/MatchException
      // 18a: invokestatic org/rusherhack/client/impl/C_023F.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 18d: athrow
      // 18e: ifeq 1fb
      // 191: aload 0
      // 192: aload 5
      // 194: dup_x1
      // 195: aload 0
      // 196: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 199: checkcast net/minecraft/class_310
      // 19c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 19f: invokestatic net/minecraft/class_746.method_36454 ()F
      // 1a2: invokestatic net/minecraft/class_2828.method_12271 (F)F
      // 1a5: fstore 20
      // 1a7: checkcast org/rusherhack/client/impl/C_023F
      // 1aa: fload 20
      // 1ac: putfield org/rusherhack/client/impl/C_023F.հ F
      // 1af: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b2: checkcast net/minecraft/class_310
      // 1b5: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1b8: invokestatic net/minecraft/class_746.method_36455 ()F
      // 1bb: invokestatic net/minecraft/class_2828.method_12270 (F)F
      // 1be: fstore 21
      // 1c0: checkcast org/rusherhack/client/impl/C_023F
      // 1c3: fload 21
      // 1c5: putfield org/rusherhack/client/impl/C_023F.ԙ F
      // 1c8: return
      // 1c9: aload 1
      // 1ca: invokestatic org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 1cd: dup
      // 1ce: astore 6
      // 1d0: aload 4
      // 1d2: ifnull 1e7
      // 1d5: instanceof net/minecraft/class_2868
      // 1d8: goto 1e2
      // 1db: checkcast java/lang/MatchException
      // 1de: invokestatic org/rusherhack/client/impl/C_023F.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1e1: athrow
      // 1e2: ifeq 1fb
      // 1e5: aload 6
      // 1e7: checkcast net/minecraft/class_2868
      // 1ea: astore 1
      // 1eb: aload 5
      // 1ed: aload 1
      // 1ee: invokestatic net/minecraft/class_2868.method_12442 ()I
      // 1f1: istore 22
      // 1f3: checkcast org/rusherhack/client/impl/C_023F
      // 1f6: iload 22
      // 1f8: putfield org/rusherhack/client/impl/C_023F.GlobalsImpl8 I
      // 1fb: return
   }

   @Override
   public float getPlayerYaw() {
      return this.հ;
   }

   @Override
   public float getPlayerPitch() {
      return this.ԙ;
   }

   @Override
   public boolean isPlayerSneaking() {
      getInput();
      return class_10185.comp_3164();
   }

   @Override
   public Collection<class_640> getOnlinePlayers() {
      return this.Ԉ;
   }

   static {
      long var19 = b ^ 36821547765137L;
      if (Ӫ() == null) {
         C_038E(new Setting[4]);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var19 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var19 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -6289598315089679763L;
      int var4 = (int)var0.doFinal(new byte[]{(byte)(var2 >>> 56), (byte)(var2 >>> 48), (byte)(var2 >>> 40), (byte)(var2 >>> 32), (byte)(var2 >>> 24), (byte)(var2 >>> 16), (byte)(var2 >>> 8), (byte)var2});
      long var21 = (((Object[])var4)[0] & 255L) << 56 | (((Object[])var4)[1] & 255L) << 48 | (((Object[])var4)[2] & 255L) << 40 | (((Object[])var4)[3] & 255L) << 32 | (((Object[])var4)[4] & 255L) << 24 | (((Object[])var4)[5] & 255L) << 16 | (((Object[])var4)[6] & 255L) << 8 | ((Object[])var4)[7] & 255L;
      int var10001 = -1;
      g = var21;
      ѣ = new C_023F();
   }

   @Override
   public class_10185 getInput() {
      Setting[] var3 = Ӫ();
      if (this.ŕ == null) {
         class_10185 var8 = Globals.mc.field_1724.field_3913.field_54155;
         this.ŕ = var8;
      }

      return this.ŕ;
   }

   @Override
   public int getPlayerSlot() {
      return this.GlobalsImpl8;
   }

   public static void C_038E(Setting[] var0) {
      NumberSetting$2 = var0;
   }

   public static Setting[] Ӫ() {
      return NumberSetting$2;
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
