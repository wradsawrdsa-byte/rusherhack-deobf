package org.rusherhack.client.impl;

import com.google.common.collect.ImmutableMap;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_640;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.packet.IMixinClientPacketListener;
import org.rusherhack.client.api.events.client.EventQuit;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.events.network.EventPlayerConnection;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_A3BEC9 implements IServerState, Globals {
   private int ē;
   private List<class_640> Ԉ;
   private float հ;
   private final LinkedList<Double> ξ;
   private long ѽ;
   private final int ʴ;
   private double ղ;
   private float Κ;
   private boolean ԇ;
   private boolean Ů;
   private class_10185 ŕ;
   public static final C_A3BEC9 ѣ;
   private double ӂ;
   private double Ê;
   private float ԙ;
   private long ъ;
   private static Setting[] ȵ;
   private static final long b = C_D10D50.a(-8774045460130278803L, 5451670468307255871L, MethodHandles.lookup().lookupClass()).a(37454129148851L);
   private static final String c;
   private static final long[] d;
   private static final Integer[] e;
   private static final Map f;
   private static final long g;
   private static final Object[] j = new Object[119];
   private static final String[] k = new String[119];

   @Override
   public float getPing() {
      long var1 = b ^ 1478086440160L;
      long var10000 = 5901792508139400809L;
      return (float)C_D96A1A.ʨ();
   }

   private C_A3BEC9() {
      long var1 = b ^ 88193434136932L;
      long var10004 = g;
      long var10006 = g;
      int var10008 = a<"l">(7733, 7500538509134699538L ^ var1);
      int var10010 = 3 >> 2;
      super();
      ArrayList var10012 = new ArrayList();
      long var10013 = 6080313749129608894L;
      this.Ԉ = var10012;
      boolean var4 = true;
      long var10011 = 6085800805317426950L;
      this.Ů = (boolean)var10010;
      boolean var3 = true;
      this.ʴ = var10008;
      long var10007 = 6088298795241672633L;
      this.ъ = var10006;
      long var10005 = 6080497659156535344L;
      this.ѽ = var10004;
      this.ξ = new LinkedList<>();
      long var10002 = 6086799848986364862L;
      this.Κ = 20.0F;
   }

   @Override
   public String getServerIP() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A3BEC9.b J
      // 03: ldc2_w 137290052070924
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8428173691464962901
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_A3BEC9.Ӫ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: ldc2_w -8423401781211977473
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b: ldc2_w -8425788508077459138
      // 1e: lload 1
      // 1f: pop2
      // 20: pop2
      // 21: invokevirtual net/minecraft/class_310.method_1558 ()Lnet/minecraft/class_642;
      // 24: aload 3
      // 25: ifnull 5d
      // 28: ifnull 67
      // 2b: goto 3b
      // 2e: ldc2_w -8424710745936934869
      // 31: lload 1
      // 32: pop2
      // 33: pop2
      // 34: checkcast java/lang/MatchException
      // 37: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3a: athrow
      // 3b: ldc2_w -8423401781211977473
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 44: ldc2_w -8425788508077459138
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: invokevirtual net/minecraft/class_310.method_1558 ()Lnet/minecraft/class_642;
      // 4d: goto 5d
      // 50: ldc2_w -8424710745936934869
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: checkcast java/lang/MatchException
      // 59: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5c: athrow
      // 5d: ldc2_w -8424253670025404646
      // 60: lload 1
      // 61: pop2
      // 62: pop2
      // 63: getfield net/minecraft/class_642.field_3761 Ljava/lang/String;
      // 66: areturn
      // 67: getstatic org/rusherhack/client/impl/C_A3BEC9.c Ljava/lang/String;
      // 6a: ldc2_w -8426127062340585729
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast java/lang/String
      // 73: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 76: areturn
   }

   @Subscribe(
      stage = Stage.POST
   )
   private void ȶ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A3BEC9.b J
      // 03: ldc2_w 138694122352927
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6060189611884147640
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_A3BEC9.Ӫ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w 6060131076991250083
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 21: instanceof net/minecraft/class_2703
      // 24: aload 4
      // 26: ifnull 59
      // 29: ifne 5c
      // 2c: goto 3c
      // 2f: ldc2_w 6054641987383891768
      // 32: lload 2
      // 33: pop2
      // 34: pop2
      // 35: checkcast java/lang/MatchException
      // 38: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 3b: athrow
      // 3c: aload 0
      // 3d: ldc2_w 6060131076991250083
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 46: instanceof net/minecraft/class_7828
      // 49: goto 59
      // 4c: ldc2_w 6054641987383891768
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: checkcast java/lang/MatchException
      // 55: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 58: athrow
      // 59: ifeq 7c
      // 5c: aload 1
      // 5d: bipush 5
      // 5e: bipush 2
      // 5f: ishr
      // 60: dup
      // 61: dup
      // 62: pop2
      // 63: ldc2_w 6056837393016569725
      // 66: lload 2
      // 67: pop2
      // 68: pop2
      // 69: putfield org/rusherhack/client/impl/C_A3BEC9.Ů Z
      // 6c: goto 7c
      // 6f: ldc2_w 6054641987383891768
      // 72: lload 2
      // 73: pop2
      // 74: pop2
      // 75: checkcast java/lang/MatchException
      // 78: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 7b: athrow
      // 7c: return
   }

   @Override
   public long getLastUpdate() {
      long var1 = b ^ 135389634680717L;
      long var10001 = -5581244772160733479L;
      return this.ѽ;
   }

   @Subscribe
   private void հ(EventPacket$Receive param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A3BEC9.b J
      // 003: ldc2_w 39732150171888
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w 2158706711589468759
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/C_A3BEC9.Ӫ ()[Lorg/rusherhack/core/setting/Setting;
      // 015: ldc2_w 2153222151905835741
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokestatic java/lang/System.currentTimeMillis ()J
      // 01e: lstore 5
      // 020: astore 4
      // 022: aload 0
      // 023: ldc2_w 2159110011342104396
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 02c: instanceof net/minecraft/class_7438
      // 02f: aload 4
      // 031: ifnull 0a5
      // 034: ifne 098
      // 037: goto 047
      // 03a: ldc2_w 2155309739393277655
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: checkcast java/lang/MatchException
      // 043: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 046: athrow
      // 047: aload 0
      // 048: ldc2_w 2159110011342104396
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 051: instanceof net/minecraft/class_7439
      // 054: aload 4
      // 056: ifnull 0a5
      // 059: goto 069
      // 05c: ldc2_w 2155309739393277655
      // 05f: lload 2
      // 060: pop2
      // 061: pop2
      // 062: checkcast java/lang/MatchException
      // 065: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 068: athrow
      // 069: ifne 098
      // 06c: goto 07c
      // 06f: ldc2_w 2155309739393277655
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: checkcast java/lang/MatchException
      // 078: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07b: athrow
      // 07c: aload 1
      // 07d: lload 5
      // 07f: ldc2_w 2158966343083020708
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: putfield org/rusherhack/client/impl/C_A3BEC9.ѽ J
      // 088: goto 098
      // 08b: ldc2_w 2155309739393277655
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: checkcast java/lang/MatchException
      // 094: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 097: athrow
      // 098: aload 0
      // 099: ldc2_w 2159110011342104396
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 0a2: instanceof net/minecraft/class_2761
      // 0a5: ifeq 0cd
      // 0a8: ldc2_w 2154488954643889667
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b1: ldc2_w 2158838382585675662
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 0ba: ifnonnull 0db
      // 0bd: goto 0cd
      // 0c0: ldc2_w 2155309739393277655
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast java/lang/MatchException
      // 0c9: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0cc: athrow
      // 0cd: return
      // 0ce: ldc2_w 2155309739393277655
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast java/lang/MatchException
      // 0d7: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0da: athrow
      // 0db: aload 1
      // 0dc: ldc2_w 2155559835416430489
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: getfield org/rusherhack/client/impl/C_A3BEC9.ξ Ljava/util/LinkedList;
      // 0e5: ldc2_w 2152939513581781483
      // 0e8: lload 2
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual java/util/LinkedList.size ()I
      // 0ee: aload 4
      // 0f0: ifnull 145
      // 0f3: bipush 5
      // 0f4: bipush 1
      // 0f5: dup
      // 0f6: pop2
      // 0f7: if_icmpge 147
      // 0fa: goto 10a
      // 0fd: ldc2_w 2155309739393277655
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: checkcast java/lang/MatchException
      // 106: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 109: athrow
      // 10a: aload 1
      // 10b: ldc2_w 2155559835416430489
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: getfield org/rusherhack/client/impl/C_A3BEC9.ξ Ljava/util/LinkedList;
      // 114: ldc2_w 20.0
      // 117: ldc2_w 2159436625135175186
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 120: ldc2_w 2152837390180079550
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: invokevirtual java/util/LinkedList.add (Ljava/lang/Object;)Z
      // 129: aload 1
      // 12a: lload 5
      // 12c: ldc2_w 2155411589588829741
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: putfield org/rusherhack/client/impl/C_A3BEC9.ъ J
      // 135: goto 145
      // 138: ldc2_w 2155309739393277655
      // 13b: lload 2
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast java/lang/MatchException
      // 141: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 144: athrow
      // 145: pop
      // 146: return
      // 147: lload 5
      // 149: aload 1
      // 14a: ldc2_w 2155411589588829741
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: getfield org/rusherhack/client/impl/C_A3BEC9.ъ J
      // 153: lsub
      // 154: lstore 7
      // 156: ldc2_w 1000.0
      // 159: aload 1
      // 15a: dup_x2
      // 15b: dup_x2
      // 15c: lload 5
      // 15e: ldc2_w 2155411589588829741
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: putfield org/rusherhack/client/impl/C_A3BEC9.ъ J
      // 167: lload 7
      // 169: l2d
      // 16a: ddiv
      // 16b: ldc2_w 20.0
      // 16e: dmul
      // 16f: dstore 5
      // 171: ldc2_w 2155559835416430489
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: getfield org/rusherhack/client/impl/C_A3BEC9.ξ Ljava/util/LinkedList;
      // 17a: dload 5
      // 17c: ldc2_w 2159436625135175186
      // 17f: lload 2
      // 180: pop2
      // 181: pop2
      // 182: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 185: ldc2_w 2152837390180079550
      // 188: lload 2
      // 189: pop2
      // 18a: pop2
      // 18b: invokevirtual java/util/LinkedList.add (Ljava/lang/Object;)Z
      // 18e: pop
      // 18f: ldc2_w 2155559835416430489
      // 192: lload 2
      // 193: pop2
      // 194: pop2
      // 195: getfield org/rusherhack/client/impl/C_A3BEC9.ξ Ljava/util/LinkedList;
      // 198: aload 4
      // 19a: ifnull 1fa
      // 19d: ldc2_w 2152939513581781483
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: invokevirtual java/util/LinkedList.size ()I
      // 1a6: sipush 15545
      // 1a9: ldc2_w 9045789559339185929
      // 1ac: lload 2
      // 1ad: lxor
      // 1ae: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b3: bipush 1
      // 1b4: dup
      // 1b5: pop2
      // 1b6: if_icmple 1ed
      // 1b9: goto 1c9
      // 1bc: ldc2_w 2155309739393277655
      // 1bf: lload 2
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast java/lang/MatchException
      // 1c5: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1c8: athrow
      // 1c9: aload 1
      // 1ca: ldc2_w 2155559835416430489
      // 1cd: lload 2
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: getfield org/rusherhack/client/impl/C_A3BEC9.ξ Ljava/util/LinkedList;
      // 1d3: ldc2_w 2152741749677273009
      // 1d6: lload 2
      // 1d7: pop2
      // 1d8: pop2
      // 1d9: invokevirtual java/util/LinkedList.removeFirst ()Ljava/lang/Object;
      // 1dc: pop
      // 1dd: goto 1ed
      // 1e0: ldc2_w 2155309739393277655
      // 1e3: lload 2
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: checkcast java/lang/MatchException
      // 1e9: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 1ec: athrow
      // 1ed: dconst_0
      // 1ee: dstore 5
      // 1f0: aload 1
      // 1f1: ldc2_w 2155559835416430489
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: getfield org/rusherhack/client/impl/C_A3BEC9.ξ Ljava/util/LinkedList;
      // 1fa: ldc2_w 2158416917875836463
      // 1fd: lload 2
      // 1fe: pop2
      // 1ff: pop2
      // 200: invokevirtual java/util/LinkedList.descendingIterator ()Ljava/util/Iterator;
      // 203: astore 0
      // 204: bipush 5
      // 205: bipush 3
      // 206: ishr
      // 207: bipush 1
      // 208: dup
      // 209: pop2
      // 20a: istore 7
      // 20c: aload 0
      // 20d: ldc2_w 2153362980719581932
      // 210: lload 2
      // 211: pop2
      // 212: pop2
      // 213: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 218: ifeq 26f
      // 21b: iload 7
      // 21d: sipush 3026
      // 220: ldc2_w 3044543608844632160
      // 223: lload 2
      // 224: lxor
      // 225: invokedynamic l (IJ)I bsm=org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: aload 1
      // 22b: ldc2_w 2156886191106400003
      // 22e: lload 2
      // 22f: pop2
      // 230: pop2
      // 231: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 234: pop
      // 235: bipush 1
      // 236: dup
      // 237: pop2
      // 238: if_icmpge 26f
      // 23b: goto 24b
      // 23e: ldc2_w 2155309739393277655
      // 241: lload 2
      // 242: pop2
      // 243: pop2
      // 244: checkcast java/lang/MatchException
      // 247: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 24a: athrow
      // 24b: dload 5
      // 24d: aload 0
      // 24e: ldc2_w 2156218910536431993
      // 251: lload 2
      // 252: pop2
      // 253: pop2
      // 254: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 259: checkcast java/lang/Double
      // 25c: iinc 7 1
      // 25f: ldc2_w 2158526966922306633
      // 262: lload 2
      // 263: pop2
      // 264: pop2
      // 265: invokevirtual java/lang/Double.doubleValue ()D
      // 268: dadd
      // 269: dstore 5
      // 26b: aload 0
      // 26c: goto 20d
      // 26f: aload 1
      // 270: dload 5
      // 272: iload 7
      // 274: i2d
      // 275: ddiv
      // 276: d2f
      // 277: ldc2_w 2156340361790325290
      // 27a: lload 2
      // 27b: pop2
      // 27c: pop2
      // 27d: putfield org/rusherhack/client/impl/C_A3BEC9.Κ F
      // 280: return
   }

   @Subscribe
   private void Ӟ(EventPlayerConnection var1) {
      long var2 = b ^ 113192428675392L;
      int var10001 = 3 & 5;
      int var10003 = 3 & 5;
      long var10002 = -4300606338172735710L;
      this.Ů = (boolean)var10001;
   }

   @Override
   public double getPlayerX() {
      long var1 = b ^ 135704527479762L;
      long var10001 = -4119304484360952873L;
      return this.ղ;
   }

   @Override
   public float getTPS(boolean var1) {
      long var2 = b ^ 119073895386618L;
      long var10000 = -1657592669653414051L;
      Setting[] var4 = Ӫ();
      boolean var7 = var1;
      C_A3BEC9 var8 = this;

      try {
         if (var7) {
            long var14 = -1664479955731908832L;
            long var10002 = -1664368345485560649L;
            return Math.min(var8.Κ, 20.0F);
         }
      } catch (MatchException var6) {
         long var10001 = -1665352578630210595L;
         throw a(var6);
      }

      try {
         long var12 = -1664479955731908832L;
         float var10 = var8.Κ;
         var12 = -1657713300688671968L;
         if (Setting.ԉ()) {
            c<"u">(new Setting[4], -1665486695546810712L, var2);
         }

         return var10;
      } catch (MatchException var5) {
         long var11 = -1665352578630210595L;
         throw a(var5);
      }
   }

   @Override
   public boolean isPlayerSprinting() {
      long var1 = b ^ 51095030045789L;
      long var10001 = -486178014436010411L;
      return this.ԇ;
   }

   @Subscribe
   private void Œ(EventUpdate var1) {
      long var2 = b ^ 62269417174440L;
      C_A3BEC9 var6 = this;
      long var10001 = -3406565187504391222L;
      if (this.Ů) {
         try {
            long var10000 = -3405191037780298917L;
            var10001 = -3407739526482019485L;
            var10001 = -3404926762803838393L;
            IMixinClientPacketListener var7 = (IMixinClientPacketListener)Globals.mc.field_1724.field_3944;
            var10001 = -3409189652518223537L;
            Map var8 = var7.getPlayerInfoMap();
            var10001 = -3408583450972377863L;
            ImmutableMap var5 = ImmutableMap.copyOf(var8);
            long var10004 = -3406091569976476692L;
            CopyOnWriteArrayList var13 = new CopyOnWriteArrayList(var5.values());
            long var10002 = -3409799173100881294L;
            var6.Ԉ = var13;
            return;
         } catch (Throwable var4) {
         }
      }
   }

   @Override
   public double getPlayerY() {
      long var1 = b ^ 58299171337241L;
      long var10001 = -7995498764135529509L;
      return this.Ê;
   }

   @Subscribe
   private void ѥ(EventQuit var1) {
      long var2 = b ^ 8010666321026L;
      int var10001 = 2 ^ 3;
      int var10003 = 2 ^ 3;
      long var10002 = -4498167036450395424L;
      this.Ů = (boolean)var10001;
   }

   @Override
   public double getPlayerZ() {
      long var1 = b ^ 97944073209306L;
      long var10001 = 6975086095461203611L;
      return this.ӂ;
   }

   @Subscribe
   private void î(EventLoadWorld var1) {
      long var2 = b ^ 102784824022500L;
      int var10001 = 3 >> 1;
      long var10004 = -1081304375533081971L;
      var10004 = -1084025786384193141L;
      this.ξ.clear();
      long var10003 = -1083764997122189367L;
      var10003 = System.currentTimeMillis();
      var10004 = -1081437640514000071L;
      this.ъ = var10003;
      boolean var5 = true;
      long var10002 = -1083935001432056954L;
      this.Ů = (boolean)var10001;
   }

   public class_1799 İ(class_1268 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A3BEC9.b J
      // 03: ldc2_w 1402205991203
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 1451954813285020548
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_A3BEC9.Ӫ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: ldc2_w 1458407511674652471
      // 1a: lload 2
      // 1b: pop2
      // 1c: pop2
      // 1d: getstatic org/rusherhack/client/impl/C_EAA171.ԓ [I
      // 20: aload 0
      // 21: ldc2_w 1456929500553308871
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual java/lang/Enum.ordinal ()I
      // 2a: iaload
      // 2b: lookupswitch 25 2 1 48 2 112
      // 44: new java/lang/MatchException
      // 47: dup
      // 48: aconst_null
      // 49: dup
      // 4a: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 4d: athrow
      // 4e: ldc2_w 1457503462281893636
      // 51: lload 2
      // 52: pop2
      // 53: pop2
      // 54: checkcast java/lang/MatchException
      // 57: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 5a: athrow
      // 5b: ldc2_w 1456190101733390288
      // 5e: lload 2
      // 5f: pop2
      // 60: pop2
      // 61: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 64: bipush 0
      // 65: ifne 64
      // 68: ldc2_w 1458743039894487016
      // 6b: lload 2
      // 6c: pop2
      // 6d: pop2
      // 6e: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 71: ldc2_w 1458094260347316352
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: invokevirtual net/minecraft/class_1657.method_31548 ()Lnet/minecraft/class_1661;
      // 7a: aload 1
      // 7b: ldc2_w 1454891110807717971
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getPlayerSlot ()I
      // 84: ldc2_w 1451828323084080338
      // 87: lload 2
      // 88: pop2
      // 89: pop2
      // 8a: invokevirtual net/minecraft/class_1661.method_5438 (I)Lnet/minecraft/class_1799;
      // 8d: areturn
      // 8e: ldc2_w 1457503462281893636
      // 91: lload 2
      // 92: pop2
      // 93: pop2
      // 94: checkcast java/lang/MatchException
      // 97: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 9a: athrow
      // 9b: ldc2_w 1456190101733390288
      // 9e: lload 2
      // 9f: pop2
      // a0: pop2
      // a1: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // a4: ldc2_w 1458743039894487016
      // a7: lload 2
      // a8: pop2
      // a9: pop2
      // aa: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // ad: ldc2_w 1451649339431103021
      // b0: lload 2
      // b1: pop2
      // b2: pop2
      // b3: invokevirtual net/minecraft/class_1309.method_6079 ()Lnet/minecraft/class_1799;
      // b6: aload 4
      // b8: ifnonnull f2
      // bb: ldc2_w 1452397149919844345
      // be: lload 2
      // bf: pop2
      // c0: pop2
      // c1: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // c4: ifeq e8
      // c7: goto d7
      // ca: ldc2_w 1457503462281893636
      // cd: lload 2
      // ce: pop2
      // cf: pop2
      // d0: checkcast java/lang/MatchException
      // d3: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // d6: athrow
      // d7: bipush 0
      // d8: goto e9
      // db: ldc2_w 1457503462281893636
      // de: lload 2
      // df: pop2
      // e0: pop2
      // e1: checkcast java/lang/MatchException
      // e4: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // e7: athrow
      // e8: bipush 1
      // e9: ldc2_w 1452235961157757736
      // ec: lload 2
      // ed: pop2
      // ee: pop2
      // ef: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // f2: areturn
   }

   @Subscribe(
      stage = Stage.POST,
      priority = -1337
   )
   private void Э(EventPacket$Send param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_A3BEC9.b J
      // 003: ldc2_w 8316753091678
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 8744697328929464057
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_A3BEC9.Ӫ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 1
      // 017: ldc2_w 8737418385244795487
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/core/event/type/EventCancellable.isCancelled ()Z
      // 020: ifne 048
      // 023: ldc2_w 8739353792889379501
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 02c: ldc2_w 8737961597560656533
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 035: ifnonnull 056
      // 038: goto 048
      // 03b: ldc2_w 8738972823471962745
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: checkcast java/lang/MatchException
      // 044: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 047: athrow
      // 048: return
      // 049: ldc2_w 8738972823471962745
      // 04c: lload 2
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast java/lang/MatchException
      // 052: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 055: athrow
      // 056: aload 1
      // 057: ldc2_w 8743897758112826338
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 060: dup
      // 061: astore 6
      // 063: instanceof net/minecraft/class_2851
      // 066: aload 4
      // 068: ifnull 0aa
      // 06b: ifeq 09a
      // 06e: goto 07e
      // 071: ldc2_w 8738972823471962745
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast java/lang/MatchException
      // 07a: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 07d: athrow
      // 07e: aload 6
      // 080: checkcast net/minecraft/class_2851
      // 083: astore 0
      // 084: aload 5
      // 086: aload 0
      // 087: ldc2_w 8737193928920735332
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: invokevirtual net/minecraft/class_2851.comp_3139 ()Lnet/minecraft/class_10185;
      // 090: ldc2_w 8737870550555349569
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: putfield org/rusherhack/client/impl/C_A3BEC9.ŕ Lnet/minecraft/class_10185;
      // 099: return
      // 09a: aload 1
      // 09b: ldc2_w 8743897758112826338
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 0a4: dup
      // 0a5: astore 6
      // 0a7: instanceof net/minecraft/class_2848
      // 0aa: aload 4
      // 0ac: ifnull 158
      // 0af: ifeq 148
      // 0b2: goto 0c2
      // 0b5: ldc2_w 8738972823471962745
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast java/lang/MatchException
      // 0be: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c1: athrow
      // 0c2: aload 6
      // 0c4: checkcast net/minecraft/class_2848
      // 0c7: astore 0
      // 0c8: ldc2_w 8738925707872733871
      // 0cb: lload 2
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getstatic org/rusherhack/client/impl/C_EAA171.ш [I
      // 0d1: aload 0
      // 0d2: ldc2_w 8744196743585667163
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: invokevirtual net/minecraft/class_2848.method_12365 ()Lnet/minecraft/class_2848$class_2849;
      // 0db: ldc2_w 8740630882068351062
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: invokevirtual java/lang/Enum.ordinal ()I
      // 0e4: iaload
      // 0e5: lookupswitch 98 2 1 27 2 81
      // 100: aload 5
      // 102: goto 112
      // 105: ldc2_w 8738972823471962745
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast java/lang/MatchException
      // 10e: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 111: athrow
      // 112: bipush 0
      // 113: ifne 133
      // 116: bipush 3
      // 117: bipush 1
      // 118: ishr
      // 119: dup
      // 11a: dup
      // 11b: pop2
      // 11c: ldc2_w 8737992920561309270
      // 11f: lload 2
      // 120: pop2
      // 121: pop2
      // 122: putfield org/rusherhack/client/impl/C_A3BEC9.ԇ Z
      // 125: return
      // 126: ldc2_w 8738972823471962745
      // 129: lload 2
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast java/lang/MatchException
      // 12f: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 132: athrow
      // 133: goto 112
      // 136: aload 5
      // 138: bipush 2
      // 139: bipush 5
      // 13a: iand
      // 13b: bipush 1
      // 13c: dup
      // 13d: pop2
      // 13e: ldc2_w 8737992920561309270
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: putfield org/rusherhack/client/impl/C_A3BEC9.ԇ Z
      // 147: return
      // 148: aload 1
      // 149: ldc2_w 8743897758112826338
      // 14c: lload 2
      // 14d: pop2
      // 14e: pop2
      // 14f: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 152: dup
      // 153: astore 6
      // 155: instanceof net/minecraft/class_2828
      // 158: aload 4
      // 15a: ifnull 2de
      // 15d: ifeq 2b9
      // 160: goto 170
      // 163: ldc2_w 8738972823471962745
      // 166: lload 2
      // 167: pop2
      // 168: pop2
      // 169: checkcast java/lang/MatchException
      // 16c: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 16f: athrow
      // 170: aload 6
      // 172: checkcast net/minecraft/class_2828
      // 175: dup
      // 176: astore 0
      // 177: ldc2_w 8739390792300219842
      // 17a: lload 2
      // 17b: pop2
      // 17c: pop2
      // 17d: invokevirtual net/minecraft/class_2828.method_36171 ()Z
      // 180: aload 4
      // 182: ifnull 256
      // 185: ifeq 237
      // 188: goto 198
      // 18b: ldc2_w 8738972823471962745
      // 18e: lload 2
      // 18f: pop2
      // 190: pop2
      // 191: checkcast java/lang/MatchException
      // 194: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 197: athrow
      // 198: aload 0
      // 199: aload 5
      // 19b: dup_x1
      // 19c: aload 5
      // 19e: aload 0
      // 19f: dup_x1
      // 1a0: ldc2_w 8739353792889379501
      // 1a3: lload 2
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1a9: ldc2_w 8737961597560656533
      // 1ac: lload 2
      // 1ad: pop2
      // 1ae: pop2
      // 1af: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1b2: ldc2_w 8737039475147301454
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: invokevirtual net/minecraft/class_1297.method_23317 ()D
      // 1bb: ldc2_w 8738864783837193075
      // 1be: lload 2
      // 1bf: pop2
      // 1c0: pop2
      // 1c1: invokevirtual net/minecraft/class_2828.method_12269 (D)D
      // 1c4: ldc2_w 8744080183193459803
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: putfield org/rusherhack/client/impl/C_A3BEC9.ղ D
      // 1cd: ldc2_w 8739353792889379501
      // 1d0: lload 2
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1d6: ldc2_w 8737961597560656533
      // 1d9: lload 2
      // 1da: pop2
      // 1db: pop2
      // 1dc: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1df: ldc2_w 8739659165158970286
      // 1e2: lload 2
      // 1e3: pop2
      // 1e4: pop2
      // 1e5: invokevirtual net/minecraft/class_1297.method_23318 ()D
      // 1e8: ldc2_w 8738624676736522749
      // 1eb: lload 2
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: invokevirtual net/minecraft/class_2828.method_12268 (D)D
      // 1f1: ldc2_w 8740777321718901660
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: putfield org/rusherhack/client/impl/C_A3BEC9.Ê D
      // 1fa: ldc2_w 8739353792889379501
      // 1fd: lload 2
      // 1fe: pop2
      // 1ff: pop2
      // 200: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 203: ldc2_w 8737961597560656533
      // 206: lload 2
      // 207: pop2
      // 208: pop2
      // 209: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 20c: ldc2_w 8738550273758389063
      // 20f: lload 2
      // 210: pop2
      // 211: pop2
      // 212: invokevirtual net/minecraft/class_1297.method_23321 ()D
      // 215: ldc2_w 8738289427144304583
      // 218: lload 2
      // 219: pop2
      // 21a: pop2
      // 21b: invokevirtual net/minecraft/class_2828.method_12274 (D)D
      // 21e: ldc2_w 8739276158829799199
      // 221: lload 2
      // 222: pop2
      // 223: pop2
      // 224: putfield org/rusherhack/client/impl/C_A3BEC9.ӂ D
      // 227: goto 237
      // 22a: ldc2_w 8738972823471962745
      // 22d: lload 2
      // 22e: pop2
      // 22f: pop2
      // 230: checkcast java/lang/MatchException
      // 233: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 236: athrow
      // 237: aload 0
      // 238: aload 4
      // 23a: ifnull 25a
      // 23d: ldc2_w 8744616155625199541
      // 240: lload 2
      // 241: pop2
      // 242: pop2
      // 243: invokevirtual net/minecraft/class_2828.method_36172 ()Z
      // 246: goto 256
      // 249: ldc2_w 8738972823471962745
      // 24c: lload 2
      // 24d: pop2
      // 24e: pop2
      // 24f: checkcast java/lang/MatchException
      // 252: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 255: athrow
      // 256: ifeq 2fc
      // 259: aload 0
      // 25a: aload 5
      // 25c: dup_x1
      // 25d: aload 0
      // 25e: ldc2_w 8739353792889379501
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 267: ldc2_w 8737961597560656533
      // 26a: lload 2
      // 26b: pop2
      // 26c: pop2
      // 26d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 270: ldc2_w 8739743436088041865
      // 273: lload 2
      // 274: pop2
      // 275: pop2
      // 276: invokevirtual net/minecraft/class_1297.method_36454 ()F
      // 279: ldc2_w 8740545446293609338
      // 27c: lload 2
      // 27d: pop2
      // 27e: pop2
      // 27f: invokevirtual net/minecraft/class_2828.method_12271 (F)F
      // 282: ldc2_w 8738781514258523072
      // 285: lload 2
      // 286: pop2
      // 287: pop2
      // 288: putfield org/rusherhack/client/impl/C_A3BEC9.հ F
      // 28b: ldc2_w 8739353792889379501
      // 28e: lload 2
      // 28f: pop2
      // 290: pop2
      // 291: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 294: ldc2_w 8737961597560656533
      // 297: lload 2
      // 298: pop2
      // 299: pop2
      // 29a: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 29d: ldc2_w 8739520166831546599
      // 2a0: lload 2
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: invokevirtual net/minecraft/class_1297.method_36455 ()F
      // 2a6: ldc2_w 8739192555876447742
      // 2a9: lload 2
      // 2aa: pop2
      // 2ab: pop2
      // 2ac: invokevirtual net/minecraft/class_2828.method_12270 (F)F
      // 2af: ldc2_w 8737505834356135820
      // 2b2: lload 2
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: putfield org/rusherhack/client/impl/C_A3BEC9.ԙ F
      // 2b8: return
      // 2b9: aload 1
      // 2ba: ldc2_w 8743897758112826338
      // 2bd: lload 2
      // 2be: pop2
      // 2bf: pop2
      // 2c0: invokevirtual org/rusherhack/client/api/events/network/EventPacket.getPacket ()Lnet/minecraft/class_2596;
      // 2c3: dup
      // 2c4: astore 6
      // 2c6: aload 4
      // 2c8: ifnull 2e3
      // 2cb: instanceof net/minecraft/class_2868
      // 2ce: goto 2de
      // 2d1: ldc2_w 8738972823471962745
      // 2d4: lload 2
      // 2d5: pop2
      // 2d6: pop2
      // 2d7: checkcast java/lang/MatchException
      // 2da: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 2dd: athrow
      // 2de: ifeq 2fc
      // 2e1: aload 6
      // 2e3: checkcast net/minecraft/class_2868
      // 2e6: astore 1
      // 2e7: aload 5
      // 2e9: aload 1
      // 2ea: ldc2_w 8737358218892583056
      // 2ed: lload 2
      // 2ee: pop2
      // 2ef: pop2
      // 2f0: invokevirtual net/minecraft/class_2868.method_12442 ()I
      // 2f3: ldc2_w 8740837328248983621
      // 2f6: lload 2
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: putfield org/rusherhack/client/impl/C_A3BEC9.ē I
      // 2fc: return
   }

   @Override
   public float getPlayerYaw() {
      long var1 = b ^ 14397533376066L;
      long var10001 = -6099446244367601188L;
      return this.հ;
   }

   @Override
   public float getPlayerPitch() {
      long var1 = b ^ 57460359459920L;
      long var10001 = 1247471334410043266L;
      return this.ԙ;
   }

   @Override
   public boolean isPlayerSneaking() {
      long var1 = b ^ 89450796686082L;
      long var10001 = 9084737792302057160L;
      class_10185 var10000 = this.getInput();
      var10001 = 9083865652374458592L;
      return var10000.comp_3164();
   }

   @Override
   public Collection<class_640> getOnlinePlayers() {
      long var1 = b ^ 13055077064001L;
      long var10001 = 8666270155709354651L;
      return this.Ԉ;
   }

   static {
      long var19 = b ^ 36821547765137L;
      c();
      long var10000 = 2924033590440136502L;
      if (Ӫ() == null) {
         c<"u">(new Setting[4], 2920669697465765571L, var19);
      }

      Cipher var16;
      Cipher var21 = var16 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var19 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var17 = 1; var17 < 8; var17++) {
         var10003[var17] = (byte)((int)(var19 << var17 * 8 >>> 56));
      }

      var21.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var18 = var16.doFinal("æX\t\u0012¨ó{¯^8®8×:\u008cE".getBytes("ISO-8859-1"));
      String var27 = a(var18).intern();
      int var10001 = -1;
      c = var27;
      f = new HashMap(13);
      Cipher var5;
      Cipher var22 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)((int)(var19 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var6 = 1; var6 < 8; var6++) {
         var10003[var6] = (byte)((int)(var19 << var6 * 8 >>> 56));
      }

      var22.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long[] var11 = new long[3];
      int var8 = 0;
      String var9 = "ÔX\u00902Ï«\u009eÑÀX\u0007\u0006{\u001c?\u001e¨\u0011\u001dÖQ\u0012\u008b\u0099";
      int var10 = "ÔX\u00902Ï«\u009eÑÀX\u0007\u0006{\u001c?\u001e¨\u0011\u001dÖQ\u0012\u008b\u0099".length();
      byte var7 = 0;

      do {
         var10001 = var7;
         var7 += 8;
         byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
         var10001 = var8++;
         long var13 = ((long)var12[0] & 255L) << 56
            | ((long)var12[1] & 255L) << 48
            | ((long)var12[2] & 255L) << 40
            | ((long)var12[3] & 255L) << 32
            | ((long)var12[4] & 255L) << 24
            | ((long)var12[5] & 255L) << 16
            | ((long)var12[6] & 255L) << 8
            | (long)var12[7] & 255L;
         byte[] var15 = var5.doFinal(
            new byte[]{
               (byte)((int)(var13 >>> 56)),
               (byte)((int)(var13 >>> 48)),
               (byte)((int)(var13 >>> 40)),
               (byte)((int)(var13 >>> 32)),
               (byte)((int)(var13 >>> 24)),
               (byte)((int)(var13 >>> 16)),
               (byte)((int)(var13 >>> 8)),
               (byte)((int)var13)
            }
         );
         long var10004 = ((long)var15[0] & 255L) << 56
            | ((long)var15[1] & 255L) << 48
            | ((long)var15[2] & 255L) << 40
            | ((long)var15[3] & 255L) << 32
            | ((long)var15[4] & 255L) << 24
            | ((long)var15[5] & 255L) << 16
            | ((long)var15[6] & 255L) << 8
            | (long)var15[7] & 255L;
         byte var32 = -1;
         var11[var10001] = var10004;
      } while (var7 < var10);

      d = var11;
      e = new Integer[3];
      Cipher var0;
      Cipher var23 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
      var10002 = SecretKeyFactory.getInstance("DES");
      var10003 = new byte[]{(byte)((int)(var19 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var19 << var1 * 8 >>> 56));
      }

      var23.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var2 = -6289598315089679763L;
      byte[] var4 = var0.doFinal(
         new byte[]{
            (byte)((int)(var2 >>> 56)),
            (byte)((int)(var2 >>> 48)),
            (byte)((int)(var2 >>> 40)),
            (byte)((int)(var2 >>> 32)),
            (byte)((int)(var2 >>> 24)),
            (byte)((int)(var2 >>> 16)),
            (byte)((int)(var2 >>> 8)),
            (byte)((int)var2)
         }
      );
      long var30 = ((long)var4[0] & 255L) << 56
         | ((long)var4[1] & 255L) << 48
         | ((long)var4[2] & 255L) << 40
         | ((long)var4[3] & 255L) << 32
         | ((long)var4[4] & 255L) << 24
         | ((long)var4[5] & 255L) << 16
         | ((long)var4[6] & 255L) << 8
         | (long)var4[7] & 255L;
      byte var26 = -1;
      g = var30;
      ѣ = new C_A3BEC9();
   }

   @Override
   public class_10185 getInput() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_A3BEC9.b J
      // 03: ldc2_w 11385619431828
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 2635003982018609971
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_A3BEC9.Ӫ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 2632682955182608267
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/impl/C_A3BEC9.ŕ Lnet/minecraft/class_10185;
      // 1c: aload 3
      // 1d: ifnull 7b
      // 20: ifnonnull 71
      // 23: goto 33
      // 26: ldc2_w 2633792907140065203
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/MatchException
      // 2f: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 2630777498235963239
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 3d: ldc2_w 2632763054031097695
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 46: ldc2_w 2634275556432777866
      // 49: lload 1
      // 4a: pop2
      // 4b: pop2
      // 4c: getfield net/minecraft/class_746.field_3913 Lnet/minecraft/class_744;
      // 4f: ldc2_w 2631656726285752147
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: getfield net/minecraft/class_744.field_54155 Lnet/minecraft/class_10185;
      // 58: ldc2_w 2632682955182608267
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: putfield org/rusherhack/client/impl/C_A3BEC9.ŕ Lnet/minecraft/class_10185;
      // 61: goto 71
      // 64: ldc2_w 2633792907140065203
      // 67: lload 1
      // 68: pop2
      // 69: pop2
      // 6a: checkcast java/lang/MatchException
      // 6d: invokestatic org/rusherhack/client/impl/C_A3BEC9.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 70: athrow
      // 71: aload 0
      // 72: ldc2_w 2632682955182608267
      // 75: lload 1
      // 76: pop2
      // 77: pop2
      // 78: getfield org/rusherhack/client/impl/C_A3BEC9.ŕ Lnet/minecraft/class_10185;
      // 7b: areturn
   }

   @Override
   public int getPlayerSlot() {
      long var1 = b ^ 134471417320826L;
      long var10001 = -5734827386930488991L;
      return this.ē;
   }

   public static void Ύ(Setting[] var0) {
      ȵ = var0;
   }

   public static Setting[] Ӫ() {
      return ȵ;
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22089;
      if (e[var3] == null) {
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
         long var5 = d[var3];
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
         Object[] var9 = (Object[])f.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_A3BEC9", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         e[var3] = var15;
      }

      return e[var3];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A3BEC9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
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
               case 0 -> 37;
               case 1 -> 33;
               case 2 -> 23;
               case 3 -> 45;
               case 4 -> 38;
               case 5 -> 50;
               case 6 -> 35;
               case 7 -> 44;
               case 8 -> 10;
               case 9 -> 30;
               case 10 -> 16;
               case 11 -> 17;
               case 12 -> 13;
               case 13 -> 40;
               case 14 -> 43;
               case 15 -> 2;
               case 16 -> 4;
               case 17 -> 15;
               case 18 -> 63;
               case 19 -> 26;
               case 20 -> 24;
               case 21 -> 1;
               case 22 -> 52;
               case 23 -> 29;
               case 24 -> 41;
               case 25 -> 62;
               case 26 -> 34;
               case 27 -> 3;
               case 28 -> 11;
               case 29 -> 28;
               case 30 -> 49;
               case 31 -> 7;
               case 32 -> 21;
               case 33 -> 36;
               case 34 -> 19;
               case 35 -> 32;
               case 36 -> 20;
               case 37 -> 27;
               case 38 -> 12;
               case 39 -> 39;
               case 40 -> 46;
               case 41 -> 25;
               case 42 -> 42;
               case 43 -> 59;
               case 44 -> 53;
               case 45 -> 51;
               case 46 -> 61;
               case 47 -> 8;
               case 48 -> 57;
               case 49 -> 18;
               case 50 -> 5;
               case 51 -> 47;
               case 52 -> 58;
               case 53 -> 0;
               case 54 -> 48;
               case 55 -> 31;
               case 56 -> 60;
               case 57 -> 56;
               case 58 -> 6;
               case 59 -> 14;
               case 60 -> 55;
               case 61 -> 9;
               case 62 -> 22;
               default -> 54;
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

   private static void c() {
      j[0] = "\u001d~}\u001c\u001f\r\u0001d\u007f@\u0005\u0019\u0011g4Q\u0001\u0011\u0017bn\u001c\u0004\u0015\u0002`4ȍ";
      j[1] = long.class;
      k[1] = "java/lang/Long";
      j[2] = boolean.class;
      k[2] = "java/lang/Boolean";
      j[3] = float.class;
      k[3] = "java/lang/Float";
      j[4] = "\u001bg4@90\u0005o.\u000f[,\u0002r";
      j[5] = "\u000fuu\u001df@\u000fubAjO\u0015>b_jZ\u0012O6\u0007?";
      j[6] = "b{\u0001m*Eb{\u00161&Jx0\u0016/&_\u007fADsv\u00149";
      j[7] = "o\\TDzXo\\C\u0018vWu\u0017C\u0006vBrf\u0013['";
      j[8] = "\u0016\u0005\u0005Iw-\u0016\u0005\u0012\u0015{\"\fN\u0012\u000b{7\u000b?FS,";
      j[9] = "i|?\u0004J:bs.K)7w~! \u001c5fm=\f\u000b8";
      j[10] = "LA@Ck]ex\\Yi\u0001\u007flLZ\"\u0010x\u007fJ\u001f\u007f\u0016cyF_k]Dh[Ee\u001dp6";
      j[11] = "q[h\u001eizmAjBsn}B!Swf{G{\u001ez\u007fw\u0007H\\tm\u007fE|";
      j[12] = "R|S\u000f\u001a8NfQS\u0000,^e\u001aB\u0004$X`@\u000f\t=T QW\r#I}\u001aO\r9JaFJF\bKkZU8,^eQU";
      j[13] = "y1\u0001G5.y1\u0016\u001b9!cz\u0016\u000594d\u000bG\\aq";
      j[14] = "^\u0014VQfiR\u001cW\u001a/eR\u0016V\u0010o(^\u0014W\u0013deIUr\u0012lsI\u001aY\u0013dK\\\u000b";
      j[15] = "\u0011T\u0014O<h\u000f\\\u000e\u0000_|\u000b";
      j[16] = "y6:ghgy6-;dhc}-%d}d\fxz1";
      j[17] = "*GiUI\t&Oh\u001e\u0000\u0005&Ei\u0014@H*Gh\u0017K\u0005=\u0006M\u0016C\u0013=If\u0017K%&Dh\u001eM\u0012 Gj";
      j[18] = "n\u001br0\u0014'r\u0001pl\u000e3b\u0002;}\n;d\u0007a0\u0007\"hGt}\u00057r\u001azl\u0015|q\bvu\u0003&/ Xw\u001e;o*yw\u0003<u9t}\r7u%|m\u00127o\fg";
      j[19] = "7E\u001b/\u0019\t+_\u0019s\u0003\u001d;\\Rb\u0007\u0015=Y\b/\u0002\u0011([RD";
      j[20] = int.class;
      k[20] = "java/lang/Integer";
      j[21] = "\u0013\u0002j;A1\u0013\u0002}gM>\tI}yM+\u000e8(!\u001e";
      j[22] = "[&\u001e\u000fu`P)\u000f@\bxC.\u0006\t";
      j[23] = "udy6A&i~{j[2y}0{\\!\u007f8}w^>{xz6V+ysnlZ<te0\\Z jwj{[\u0016bu{hG:ux";
      j[24] = double.class;
      k[24] = "java/lang/Double";
      j[25] = "-#o\u0003\u001fZ19m_\u0005N!:&N\u0002]'\u007f{H\u0019[+?o\u0003>J6%aC\n";
      j[26] = "*L}\u001cc0*Lj@o?0\u0007j^o*7v8\u00008a";
      j[27] = "cD^)Ny\u007f^\\uTmo]\u0017dPeiXM)Ua|Z\u0017Η";
      j[28] = "%\u000f";
      j[29] = "C?=\u0006\u0011HC?*Z\u001dGYt*D\u001dR^\u0005x\u001fE\u0018";
      j[30] = "\u00102`3<\u0004\u00102wo0\u000b\nywq0\u001e\r\b%+g\\";
      j[31] = void.class;
      k[31] = "java/lang/Void";
      j[32] = "=\u00126IUu=\u0012!\u0015Yz'Y!\u000bYo (p_\r-";
      j[33] = "-zGBor-zP\u001ec}71P\u0000ch0@\u0001T6#";
      j[34] = "\u0003rcMy\u0012\u0003rt\u0011u\u001d\u00199t\u000fu\b\u001eH%[ CIt{\u0002g\b2%/W-";
      j[35] = "Z81VBnZ8&\nNa@s&\u0014NtG\u0002w@\u001d?";
      j[36] = "yA";
      j[37] = "\u00180o+\u0001F\u00180xw\rI\u0002{xi\r\\\u0005\n)=Z\u0017";
      j[38] = "`f1>C\u001f||3bY\u000bl\u007fxs^\u0018j:3fT\u0004{:\"iA\u000f!Q u_\u001eLu8sT\u0006cu4|T";
      j[39] = "\r|(\u0019\\)$E4\u0003^u>Q$\u0000\u0015d9B\"EHb\"D.\u0005\\)\u0005U3\u001fRi1\u000b";
      j[40] = "\f\u00013C\u0010\u0000\u0007\u000e\"\fs\r\u0012\b";
      j[41] = "<u\u001ddH\n\"}\u0007+)\u001d<q\bq\u0015";
      j[42] = "\u000e2i\u00168k\u0005=xYYe\u000e6|\u0003";
      j[43] = "+3f$D\" <wk.!40| ";
      j[44] = "4:\u001bps3*2\u0001?\u0011/00\bu\u0011/-/";
      j[45] = "dK]iI\roDL&4\u0018}^Ne";
      j[46] = "d{={R7zs'456kh*n\u00130";
      j[47] = "4*#Lv'4*4\u0010z(.a4\u000ez=)\u0010aQ#";
      j[48] = "};1\u0011\f\n(-5`Ոv$\u007f3\u001c\fL$!;\u001c";
      j[49] = "!>B`< ?`Q6F˹M=O6)==:S=~Y";
      j[50] = "z0\r%\u000b>l2\u0018*2kqw\u0017&^Y%1L\u007f\u000f\u000ezr\u001czX~}2\u001e'2";
      j[51] = "5zJp\u0017U\"mH3s[!uNc4KHq\fh\u000f\u001brqR`\u000f%5zJp\u0017U\"mH3s";
      j[52] = "{T\\\u0007]F.BXvЖ:8DG\tS\u00052E\u0007";
      j[53] = "\u0014\u0000X\u0018T\u001cJ\u001bX\u001bl\u0000D\u0006E\u0001\u00002\u0017B\u001aWl\u0006S\u0017\u0018_\u0017\u0018IBBf";
      j[54] = "BcXjlz\u0013j\b;]p\u001fnn=6|\u001fn6e`}\u000fkL4 bC\u0012";
      j[55] = "l\u0004Q]O\u001fkEM\u001fp\u001cb\b]\u0000\u001c.2H\u0006Wp\u0014o\u001bR\u0003\u0000\u0013s\u0010\u0005g\u0013\u0003bI\u0004\u001c\r\u00197\u0013=";
      j[56] = "GE8Q\u000e\bBN+M0VMR%U\\d\u001b\u0010|\r\n3\u0019I&\u0003B\u0003LS'B0";
      j[57] = "s3]8(\u000f&%YIӴs0/R#h\u001ev$C9\u0016";
      j[58] = "S\u0019#t]\n\u0007C,d'\u0006\u000fH$tpQP\u0015\u007f\u0018X\u000b\rW;qG\u000bU_";
      j[59] = "na\u0013\u0004c%;w\u0017u՝Yl'\u0005\rdfhcL\u0013";
      j[60] = "J\u000f[\np[\u0004]\u0012\r\u001aKYL\t[|KUQ\rwfJN^\u001eQ`'KUX\u0007h\u001bJRR_\u001a";
      j[61] = "\u007fgLo=5gz\u000b.Eƣ\u001f3\u0016<t5/f\f=5Gz2\u001a:?$ur\u0015aE";
      j[62] = "I\n\"@ s^\u001d \u0003DoS\u001c1Z)]]\u0005&SDc\u000b\u0007'\u0000~cU\u000f'>";
      j[63] = "w}\u0019Zq1o`^\u001b\tՂ\u0017)C\t81'|Y\byC";
      j[64] = "G;r3&K\\cz'CR\\i}-*Q&h|$,QVo`/{5";
      j[65] = ">\u0016C2\u001cq E\u0015g-|1E\u00182z)o\u0016E^Cw=E\u001cd\u0016sn\u0012";
      j[66] = "?\u001448$\u0003a\u000f4;\u001c\u001fo\u0012)!p-8Ur|%zbQ/:\"@b\u000f':\u001c";
      j[67] = "`'1^\n\u0010e,\"B4Nj0,ZX|>vv\u0003\u0004+gs*A\n\u0011g-\"A4K8*0\u0003\u000eKf\"0=";
      j[68] = "\u001f}ZS\u0012&Jk^\"ΚZX>\u0007\u001eF&\u0016lN\u0019";
      j[69] = "']D\t\r$2_A\n2\u007f)NWv\\\u0014'NK\r\u000eu0IB\u00012}%T\u001e\u000e\u0002h'Q\u001d1";
      j[70] = "\u0005L=e\u00039\u0000G.y=g\u000f[ aQU[\u001dz9\u0001\u0002\u0002\u0018&z\u00038\u0002F.z=b]A<8\u0007b\u0003I<\u0006";
      j[71] = "?Or'\u0003-aTr$;:cXk5lo3\f4Y\u0000+iVh0\\4?\n";
      j[72] = "B\"|ko\u000b\u00174x\u001a8wE2v*5\u0010\u001e$djQI\u00107(~6\u0012\u0006%h\u001a";
      j[73] = "tX4J\u0006I!N0;ξ57D;QFXqO*K8PuH5A[_5Gn;";
      j[74] = "nU^\u001b4U;CZjш)-EE\u0015:\u0016'D\u0005";
      j[75] = "|\u0006^?1*y\rM#\u000ftv\u0011C;cF\"W\u0019c7\u0011!\tL$0{#\u0002^9\u000f+\u007f\u0002[ce)t\u0010F\\";
      j[76] = "%hJm\r *+Fav #jx{\u001f>#lay\u0018(\u000b\u007fX\u001f\u001f7#*\u001c~\b0*& ";
      j[77] = "h\n7#\u0018z=\u001c3R՞\u0006k\u0015<*\u0019li\u001e.7";
      j[78] = "\\{}`IBYpn|w\u001cVl`d\u001b.\u0002*:=Fy[/f\u007fIC[qn\u007fw\u0019\u0004v|=M\u0019Z~|\u0003";
      j[79] = ",2uB)\b.1iGYЬM75B=\u0014/s4Yi";
      j[80] = "PZqDYi\u000eAqGau\u0000\\l]\rGV\u00191\u0006Q\u0010\u000eP`\u0000^v\t\u0011|Ba";
      j[81] = "\u0001 sM\fl\u0004|+A|k\u0015aqO\u0010YA'-\u0014F\u000e\u0015}~G\u0018~\u0012au\u0010|";
      j[82] = ", \u0019A\u0001\u00001>X\ts\u0006.\u000bL\u001e\u0018\n1$H\u0014s^2#\u0014\nC\u000b(\"Ux";
      j[83] = "d\u001f8o}31\t<\u001eՒOg\u00003f|%e\u000b!{";
      j[84] = "n\u00028\u0005\u0015{0\u00198\u0006-g>\u0004%\u001cAUiC~B\u0012\u00023G#\u0007\u001383\u0019+\u0007-";
      j[85] = "\u0001:r,]r\u00039n)-ԍ`?2,In\u0002{37\u001d";
      j[86] = "\"\u0017o2IvxLf0(` \u0017e\u001c\u00132|C\u001dwH4.\u0018e'G3%r";
      j[87] = "G\\Yv>\"\rGE:F3QZT&<$zDO\u0001;-X#Uz/5^\\Ix!3<_\u0014.:+CC\u0016 <I";
      j[88] = "\u0014R{z\u001d\u001dAD\u007f\u000bža\u0011I bI\u0019AF'i";
      j[89] = "LR\")kh\u0018\b-9\u0011d\u0010\u0003%)F3NT}E,p\f\u0010y<rk\f\u0013";
      j[90] = "\u0005\u0011}<}\u0004P\u0007yMՌx\u0005\rz|1HP\u0017{=";
      j[91] = "\u0017r\u001cD_hC(\u0013T%oG2\u001fOI]\u0013sB\u0018%d\u0014q\u0013\u0019FzG'F(";
      j[92] = "d\u0001\u0006 3:bCTnRs\u000bV\\|??1\u0003X/h_e]T|2e0Y\u0007+R";
      j[93] = "C~hzK^Byb\"9\u0004Ql.KE_U`04Y][fR";
      j[94] = "^\"v\u0007*^O.m\u0006\u0010KD.\r\u0007tA]wg\u0005\u007fS@H7Y\u007fV\u001a\"5RmK%riRh\u0011Opb@u.";
      j[95] = "pz\\{5a%lX\nΙ\u001dseWr4wqnEo";
      j[96] = "MP9m\u0006\u0012XR<n9\\M_&8B\"O\u0003\"-[\u0019E\u0004)?9";
      j[97] = "-k;?Q\u007fx}?N\u00ad\u0003t/92Q9tq12";
      j[98] = "\\.V\\!!\t8R-Ą]\b5]B{-\u000f)V\u0015";
      j[99] = "\u001cEdX\u000e\u000fIS`)_\u001eYfd@A\u001e_edNLsH^oFT\u0003OBd\u00110";
      j[100] = "E>,AIG\u00151+J#T\u001e;k\u007f\u0018\u0006Gb\u0013\u0011D\\H,#D^]\t^";
      j[101] = "\u0015;Z\u0014\bO\u0014<PLz\u0013\u0003\"&H\n\u000fj`\u0007FK\u0001Z5\u001dG\ns";
      j[102] = "U\u000fF?1AP\u0004U#\u000f\u001f_\u0018[;c-\u000b^\u0001c6z\b\u0000T$0\u0010\n\u000bF9\u000f@V\u000bCceB]\u0019^\\";
      j[103] = "t\u0013\u0001%>\u0005sS\u0003xT\u0012h\u0006\u000bx=\u0011\u0012\u0007\nq;\u0011b\u0000\u0016zlu";
      j[104] = "\f>@aR@Y(D\u0010\u0003QI\u0004Bh\u0011@5yD/\u0005VM)K(\u000e<";
      j[105] = "@^P\\\b%\u0015HT-ŐY@BW\u001cDi\u0015XV]";
      j[106] = "A.\tt#P\u001d1_(DW\u001b<\u0006{\u0013\u0004Fh_*D\u0005\u001an\u000b}<U\u0015i\u0000";
      j[107] = "\u0002;eW6pL;oMM~\u0001=%Q+i &:Q\bt\u0018#>GMo\u00178 \fre\u0016x_";
      j[108] = "x2CU1M6`\nR[Kko\u001d\u00176\u007fgp\u0001\u0015[M;c\u0006\u000b$Q9m\u0000i";
      j[109] = "Hb^\u001eq0\u00060\u0017\u0019\u001b%Z6g^&%J8\u0018B$+LZ^Ex}Dj\u000b_y<6";
      j[110] = "0wIo\u007f;~%\u0000h\u0015,*\"\u0019)\u0015\"v$\u0015)v-6+NS";
      j[111] = "s%2=@\u000e=w{:*\tlof\u0001G\u0012broq@\u000ei%\u000b";
      j[112] = "\u000fW *7wQL )\u000fk_Q=3cY\t\u0013ai2\u000e\bI2,0d\nB 1\u000f";
      j[113] = ":=]:WWd&]9o@f*D(8\u00156{\u001cD\u0005B9{\u00196\u0013\u0017d'";
      j[114] = "'+\u007fj\u001e%y0\u007fi&9w-bsJ\u000b j9-\u0016\\zndh\u0018fz0lh&";
      j[115] = "?j\u0014\fGSaq\u0014\u000f\u007fOol\t\u0015\u0013}9.UOC*8t\u0006\n@@:\u007f\u0014\u0017\u007f";
      j[116] = "H\u001dDw'k\u001d\u000b@\u0006ӓ\u0017\u0011YFz'-\u0011\u0007Nz";
      j[117] = "l\u0015-$S>5\u001c;&#17,\u007fd@8&N+>O(";
      j[118] = "GI0mc0BB#q]nM^-i1\\\u001b\u001ct1d\u000b\u0019E.?/;L_/~]";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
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

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(2960192264658219L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(2960192264658219L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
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
               var23 = j(2960192264658219L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'S' && var8 != 'N' && var8 != 207 && var8 != 202) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 235) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'u') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'S') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'N') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 207) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_A3BEC9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
