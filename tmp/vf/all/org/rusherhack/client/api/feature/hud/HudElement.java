package org.rusherhack.client.api.feature.hud;

import com.google.gson.JsonElement;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1041;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.logging.ILoggable;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class HudElement extends ScaledElementBase implements IHudElement, IBindable, EventListener, ILoggable, Globals {
   private double Λ;
   private boolean Ӏ;
   public final ILogger logger;
   public HudElement$SnapPoint snapPoint;
   private final String δ;
   private double ŭ;
   public HudElement$Alignment alignment;
   private final List<Setting<?>> ǵ;
   private String ť;
   private String ˣ;
   public boolean dragging;
   private static int[] Ѓ;
   private static final long a = C_D10D50.a(8331818771956683457L, -3257936806025677132L, MethodHandles.lookup().lookupClass()).a(10967642791526L);
   private static final String[] j;
   private static final String[] k;
   private static final Map l = new HashMap(13);
   private static final Object[] F = new Object[140];
   private static final String[] G = new String[140];

   @Override
   public IFontRenderer getFontRenderer() {
      long var1 = a ^ 74452216715360L;
      long var10000 = -5943218625981871271L;
      Fonts var3 = RusherHackAPI.fonts();
      long var10001 = -5941678718261706452L;
      return var3.getHudFontRenderer();
   }

   public void setStartX(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "classStruct" because "classNode" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifyNewEnumSwitch(SwitchHelper.java:319)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplify(SwitchHelper.java:41)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:376)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 03: ldc2_w 11288934378106
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: ldc2_w -2334260086099300420
      // 0c: lload 3
      // 0d: pop2
      // 0e: pop2
      // 0f: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 12: ldc2_w -2330602849069662158
      // 15: lload 3
      // 16: pop2
      // 17: pop2
      // 18: invokevirtual java/lang/Enum.ordinal ()I
      // 1b: tableswitch 100 0 4 33 33 78 33 78
      // 3c: aload 0
      // 3d: goto 4d
      // 40: ldc2_w -2330466829361570789
      // 43: lload 3
      // 44: pop2
      // 45: pop2
      // 46: checkcast java/lang/Throwable
      // 49: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c: athrow
      // 4d: bipush 0
      // 4e: ifne 4d
      // 51: dload 1
      // 52: ldc2_w -2332975063655619661
      // 55: lload 3
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setX (D)V
      // 5b: return
      // 5c: ldc2_w -2330466829361570789
      // 5f: lload 3
      // 60: pop2
      // 61: pop2
      // 62: checkcast java/lang/Throwable
      // 65: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 68: athrow
      // 69: aload 0
      // 6a: dload 1
      // 6b: aload 0
      // 6c: ldc2_w -2334108598297189868
      // 6f: lload 3
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 75: dadd
      // 76: ldc2_w -2332975063655619661
      // 79: lload 3
      // 7a: pop2
      // 7b: pop2
      // 7c: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setX (D)V
      // 7f: return
   }

   public void setStartY(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "classStruct" because "classNode" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifyNewEnumSwitch(SwitchHelper.java:319)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplify(SwitchHelper.java:41)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:376)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 03: ldc2_w 33259084336156
      // 06: lxor
      // 07: lstore 3
      // 08: aload 0
      // 09: ldc2_w -433156272025925158
      // 0c: lload 3
      // 0d: pop2
      // 0e: pop2
      // 0f: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 12: ldc2_w -446386923109046700
      // 15: lload 3
      // 16: pop2
      // 17: pop2
      // 18: invokevirtual java/lang/Enum.ordinal ()I
      // 1b: tableswitch 100 0 4 33 33 33 78 78
      // 3c: aload 0
      // 3d: goto 4d
      // 40: ldc2_w -446260159693014403
      // 43: lload 3
      // 44: pop2
      // 45: pop2
      // 46: checkcast java/lang/Throwable
      // 49: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4c: athrow
      // 4d: bipush 0
      // 4e: ifne 4d
      // 51: dload 1
      // 52: ldc2_w -433658570884516880
      // 55: lload 3
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setY (D)V
      // 5b: return
      // 5c: ldc2_w -446260159693014403
      // 5f: lload 3
      // 60: pop2
      // 61: pop2
      // 62: checkcast java/lang/Throwable
      // 65: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 68: athrow
      // 69: aload 0
      // 6a: dload 1
      // 6b: aload 0
      // 6c: ldc2_w -432550187212188278
      // 6f: lload 3
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 75: dadd
      // 76: ldc2_w -433658570884516880
      // 79: lload 3
      // 7a: pop2
      // 7b: pop2
      // 7c: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setY (D)V
      // 7f: return
   }

   public void setDescription(String var1) {
      long var2 = a ^ 63198869514282L;
      long var10002 = 6771440095244213730L;
      this.ť = var1;
   }

   @Override
   public boolean reset() {
      long var1 = a ^ 26501706245745L;
      boolean var4 = IHudElement.super.reset();
      long var10003 = -3196724261099630291L;
      this.setStartX(100.0);
      long var10002 = -3199636820226715957L;
      this.setStartY(100.0);
      return var4;
   }

   public double getStartX() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "classStruct" because "classNode" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifyNewEnumSwitch(SwitchHelper.java:319)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplify(SwitchHelper.java:41)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:376)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 03: ldc2_w 56288756820115
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: dup
      // 0a: ldc2_w 6719489958890571180
      // 0d: lload 1
      // 0e: pop2
      // 0f: pop2
      // 10: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getX ()D
      // 13: dstore 3
      // 14: ldc2_w 6733501174036245845
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 1d: ldc2_w 6719705425379721947
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual java/lang/Enum.ordinal ()I
      // 26: tableswitch 73 0 4 34 34 60 34 60
      // 48: dload 3
      // 49: goto 59
      // 4c: ldc2_w 6719860690353659634
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: checkcast java/lang/Throwable
      // 55: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 58: athrow
      // 59: bipush 0
      // 5a: ifne 59
      // 5d: dconst_0
      // 5e: dadd
      // 5f: dup2
      // 60: dstore 3
      // 61: dreturn
      // 62: dload 3
      // 63: aload 0
      // 64: ldc2_w 6733635627985215741
      // 67: lload 1
      // 68: pop2
      // 69: pop2
      // 6a: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 6d: dsub
      // 6e: dstore 3
      // 6f: dload 3
      // 70: dreturn
   }

   @Override
   public String getName() {
      long var1 = a ^ 2138177677531L;
      long var10001 = -7122656537116052171L;
      return this.δ;
   }

   public HudElement(String var1) {
      long var2 = a ^ 8576994831970L;
      int var10008 = 5 >> 3;
      int var10016 = 3 & 4;
      super();
      boolean var10018 = true;
      long var10017 = 6596921403080726721L;
      this.Ӏ = (boolean)var10016;
      long var10015 = 6606994325967362986L;
      this.ť = "";
      this.ǵ = new ArrayList<>();
      long var10012 = 6595824456586437505L;
      this.snapPoint = null;
      long var10010 = 6601049360920421441L;
      long var10011 = 6595334665730588927L;
      this.alignment = HudElement$Alignment.TOP_LEFT;
      boolean var10 = true;
      long var10009 = 6607520807329892897L;
      this.dragging = (boolean)var10008;
      long var10007 = 6602137740005594722L;
      this.ŭ = 0.0;
      long var10005 = 6597023354555608189L;
      this.Λ = 0.0;
      long var10004 = 6601318140833060571L;
      this.ˣ = var1;
      this.δ = var1;
      long var10006 = 6596117398212349486L;
      String var8 = this.getName();
      var10006 = 6595876759318682005L;
      this.logger = RusherHackAPI.createLogger(var8);
      super.setX(0.25);
      super.setY(0.25);
      long var6 = 6595538599197470195L;
      IBindManager var7 = RusherHackAPI.getBindManager();
      long var10002 = 6600798768769023859L;
      var7.register(this);
   }

   public static HudElement$Alignment calculateAlignment(HudElement param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 003: ldc2_w 131678046333313
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -7175767679688892266
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 011: astore 3
      // 012: aload 0
      // 013: aload 3
      // 014: ifnonnull 0d3
      // 017: ldc2_w -7175813740951182238
      // 01a: lload 1
      // 01b: pop2
      // 01c: pop2
      // 01d: getfield org/rusherhack/client/api/feature/hud/HudElement.snapPoint Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;
      // 020: ifnull 0d2
      // 023: goto 033
      // 026: ldc2_w -7182122915157778464
      // 029: lload 1
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast java/lang/Throwable
      // 02f: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 032: athrow
      // 033: aload 0
      // 034: ldc2_w -7175813740951182238
      // 037: lload 1
      // 038: pop2
      // 039: pop2
      // 03a: getfield org/rusherhack/client/api/feature/hud/HudElement.snapPoint Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;
      // 03d: ldc2_w -7176532135863139144
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: invokevirtual java/lang/Enum.ordinal ()I
      // 046: tableswitch 47 0 4 70 97 107 117 130
      // 068: ldc2_w -7182122915157778464
      // 06b: lload 1
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast java/lang/Throwable
      // 071: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 074: athrow
      // 075: new java/lang/MatchException
      // 078: dup
      // 079: aconst_null
      // 07a: dup
      // 07b: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 07e: athrow
      // 07f: ldc2_w -7182122915157778464
      // 082: lload 1
      // 083: pop2
      // 084: pop2
      // 085: checkcast java/lang/Throwable
      // 088: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 08b: athrow
      // 08c: ldc2_w -7171749975071857758
      // 08f: lload 1
      // 090: pop2
      // 091: pop2
      // 092: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 095: bipush 0
      // 096: ifne 0c5
      // 099: areturn
      // 09a: ldc2_w -7182122915157778464
      // 09d: lload 1
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast java/lang/Throwable
      // 0a3: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a6: athrow
      // 0a7: ldc2_w -7178074816107451649
      // 0aa: lload 1
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_CENTER Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 0b0: areturn
      // 0b1: ldc2_w -7177258009246478511
      // 0b4: lload 1
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 0ba: areturn
      // 0bb: ldc2_w -7176694289448240996
      // 0be: lload 1
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 0c4: areturn
      // 0c5: goto 095
      // 0c8: ldc2_w -7174712485124232157
      // 0cb: lload 1
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 0d1: areturn
      // 0d2: aload 0
      // 0d3: ldc2_w -7178126372681469929
      // 0d6: lload 1
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 0dc: ldc2_w -7182953360349742232
      // 0df: lload 1
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0e5: ldc2_w -7174466611443635625
      // 0e8: lload 1
      // 0e9: pop2
      // 0ea: pop2
      // 0eb: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 0ee: ldc2_w -7177300362962292282
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokevirtual net/minecraft/class_1041.method_4502 ()I
      // 0f7: i2d
      // 0f8: aload 3
      // 0f9: ifnonnull 14b
      // 0fc: dcmpl
      // 0fd: ifle 128
      // 100: goto 110
      // 103: ldc2_w -7182122915157778464
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: checkcast java/lang/Throwable
      // 10c: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 10f: athrow
      // 110: aload 0
      // 111: ldc2_w -7177570257720654052
      // 114: lload 1
      // 115: pop2
      // 116: pop2
      // 117: getfield org/rusherhack/client/api/feature/hud/HudElement.alignment Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 11a: areturn
      // 11b: ldc2_w -7182122915157778464
      // 11e: lload 1
      // 11f: pop2
      // 120: pop2
      // 121: checkcast java/lang/Throwable
      // 124: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 127: athrow
      // 128: aload 0
      // 129: ldc2_w -7182633963212651330
      // 12c: lload 1
      // 12d: pop2
      // 12e: pop2
      // 12f: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getX ()D
      // 132: aload 0
      // 133: ldc2_w -7177741498095169478
      // 136: lload 1
      // 137: pop2
      // 138: pop2
      // 139: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartY ()D
      // 13c: aload 0
      // 13d: ldc2_w -7178126372681469929
      // 140: lload 1
      // 141: pop2
      // 142: pop2
      // 143: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 146: ldc2_w 2.0
      // 149: ddiv
      // 14a: dadd
      // 14b: ldc2_w -7182589025951778723
      // 14e: lload 1
      // 14f: pop2
      // 150: pop2
      // 151: invokestatic org/rusherhack/client/api/feature/hud/HudElement.calculateAlignment (DD)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 154: areturn
   }

   @Override
   public void setToggled(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 03: ldc2_w 16859504372266
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6900066342016377661
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 6900906104007580809
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: getfield org/rusherhack/client/api/feature/hud/HudElement.Ӏ Z
      // 21: aload 4
      // 23: ifnonnull 49
      // 26: iload 0
      // 27: if_icmpne 48
      // 2a: goto 3a
      // 2d: ldc2_w 6915419980112206923
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: checkcast java/lang/Throwable
      // 36: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 39: athrow
      // 3a: return
      // 3b: ldc2_w 6915419980112206923
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: checkcast java/lang/Throwable
      // 44: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 47: athrow
      // 48: iload 0
      // 49: ifeq 64
      // 4c: aload 1
      // 4d: ldc2_w 6902556701492153530
      // 50: lload 2
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.onEnable ()V
      // 56: return
      // 57: ldc2_w 6915419980112206923
      // 5a: lload 2
      // 5b: pop2
      // 5c: pop2
      // 5d: checkcast java/lang/Throwable
      // 60: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 63: athrow
      // 64: aload 1
      // 65: ldc2_w 6901765490680287993
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.onDisable ()V
      // 6e: return
      // 6f: astore 0
      // 70: aload 1
      // 71: ldc2_w 6902848315137737074
      // 74: lload 2
      // 75: pop2
      // 76: pop2
      // 77: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 7a: sipush 30584
      // 7d: ldc2_w 7187534709039042088
      // 80: lload 2
      // 81: lxor
      // 82: pop2
      // 83: pop
      // 84: ldc_w "Error while toggling hud element {0}"
      // 87: ldc2_w 6901480748674894098
      // 8a: lload 2
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast java/lang/String
      // 90: bipush 2
      // 91: bipush 1
      // 92: dup
      // 93: pop2
      // 94: anewarray 382
      // 97: bipush 1
      // 98: dup
      // 99: pop2
      // 9a: dup
      // 9b: bipush 2
      // 9c: bipush 5
      // 9d: iand
      // 9e: bipush 1
      // 9f: dup
      // a0: pop2
      // a1: aload 1
      // a2: ldc2_w 6900100990503389798
      // a5: lload 2
      // a6: pop2
      // a7: pop2
      // a8: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getName ()Ljava/lang/String;
      // ab: aastore
      // ac: dup
      // ad: bipush 4
      // ae: bipush 5
      // af: ixor
      // b0: dup
      // b1: dup
      // b2: pop2
      // b3: aload 0
      // b4: aastore
      // b5: ldc2_w 6902963506291091395
      // b8: lload 2
      // b9: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: return
   }

   @Override
   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 03: ldc2_w 114969092582547
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2776308630542391932
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: iload 0
      // 1c: aload 8
      // 1e: ifnonnull 9f
      // 21: ifne 9b
      // 24: goto 35
      // 27: ldc2_w -2791697337061041422
      // 2a: lload 6
      // 2c: pop2
      // 2d: pop2
      // 2e: checkcast java/lang/Throwable
      // 31: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 34: athrow
      // 35: bipush 2
      // 36: bipush 3
      // 37: ixor
      // 38: aconst_null
      // 39: aload 5
      // 3b: dup_x1
      // 3c: bipush 2
      // 3d: bipush 3
      // 3e: ixor
      // 3f: dload 3
      // 40: aload 5
      // 42: dup_x2
      // 43: dload 1
      // 44: aload 5
      // 46: ldc2_w -2774514096069720202
      // 49: lload 6
      // 4b: pop2
      // 4c: pop2
      // 4d: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartX ()D
      // 50: dsub
      // 51: ldc2_w -2779022133992532845
      // 54: lload 6
      // 56: pop2
      // 57: pop2
      // 58: putfield org/rusherhack/client/api/feature/hud/HudElement.ŭ D
      // 5b: aload 5
      // 5d: ldc2_w -2778275178374474456
      // 60: lload 6
      // 62: pop2
      // 63: pop2
      // 64: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getStartY ()D
      // 67: dsub
      // 68: ldc2_w -2775278856722403700
      // 6b: lload 6
      // 6d: pop2
      // 6e: pop2
      // 6f: putfield org/rusherhack/client/api/feature/hud/HudElement.Λ D
      // 72: bipush 1
      // 73: dup
      // 74: pop2
      // 75: ldc2_w -2791160337138710320
      // 78: lload 6
      // 7a: pop2
      // 7b: pop2
      // 7c: putfield org/rusherhack/client/api/feature/hud/HudElement.dragging Z
      // 7f: ldc2_w -2776332585868091024
      // 82: lload 6
      // 84: pop2
      // 85: pop2
      // 86: putfield org/rusherhack/client/api/feature/hud/HudElement.snapPoint Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;
      // 89: bipush 1
      // 8a: dup
      // 8b: pop2
      // 8c: ireturn
      // 8d: ldc2_w -2791697337061041422
      // 90: lload 6
      // 92: pop2
      // 93: pop2
      // 94: checkcast java/lang/Throwable
      // 97: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 9a: athrow
      // 9b: bipush 0
      // 9c: bipush 1
      // 9d: dup
      // 9e: pop2
      // 9f: ireturn
   }

   @Override
   public void onKeybindEvent() {
      long var1 = a ^ 134503462334270L;
      long var10001 = 6551615647975988318L;
      this.toggle();
   }

   public static HudElement$Alignment calculateAlignment(double param0, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 003: ldc2_w 103822519420122
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 8156481818793921997
      // 00c: lload 4
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 013: ldc2_w 8145371625968719411
      // 016: lload 4
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01d: ldc2_w 8157150388186679052
      // 020: lload 4
      // 022: pop2
      // 023: pop2
      // 024: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 027: astore 7
      // 029: astore 6
      // 02b: dload 0
      // 02c: aload 7
      // 02e: ldc2_w 8156191021284659716
      // 031: lload 4
      // 033: pop2
      // 034: pop2
      // 035: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 038: i2f
      // 039: fconst_2
      // 03a: fdiv
      // 03b: f2d
      // 03c: dcmpg
      // 03d: aload 6
      // 03f: ifnonnull 06e
      // 042: ifge 06d
      // 045: goto 056
      // 048: ldc2_w 8144989644096615099
      // 04b: lload 4
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast java/lang/Throwable
      // 052: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 055: athrow
      // 056: bipush 3
      // 057: bipush 1
      // 058: ishr
      // 059: dup
      // 05a: dup
      // 05b: pop2
      // 05c: goto 071
      // 05f: ldc2_w 8144989644096615099
      // 062: lload 4
      // 064: pop2
      // 065: pop2
      // 066: checkcast java/lang/Throwable
      // 069: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06c: athrow
      // 06d: bipush 0
      // 06e: bipush 1
      // 06f: dup
      // 070: pop2
      // 071: istore 1
      // 072: dload 2
      // 073: aload 7
      // 075: ldc2_w 8160015613227916445
      // 078: lload 4
      // 07a: pop2
      // 07b: pop2
      // 07c: invokevirtual net/minecraft/class_1041.method_4502 ()I
      // 07f: i2f
      // 080: fconst_2
      // 081: fdiv
      // 082: f2d
      // 083: dcmpg
      // 084: aload 6
      // 086: ifnonnull 0b5
      // 089: ifgt 0b4
      // 08c: goto 09d
      // 08f: ldc2_w 8144989644096615099
      // 092: lload 4
      // 094: pop2
      // 095: pop2
      // 096: checkcast java/lang/Throwable
      // 099: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 09c: athrow
      // 09d: bipush 4
      // 09e: bipush 5
      // 09f: ixor
      // 0a0: dup
      // 0a1: dup
      // 0a2: pop2
      // 0a3: goto 0b8
      // 0a6: ldc2_w 8144989644096615099
      // 0a9: lload 4
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast java/lang/Throwable
      // 0b0: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b3: athrow
      // 0b4: bipush 0
      // 0b5: bipush 1
      // 0b6: dup
      // 0b7: pop2
      // 0b8: istore 7
      // 0ba: iload 1
      // 0bb: aload 6
      // 0bd: ifnonnull 11a
      // 0c0: ifeq 119
      // 0c3: goto 0d4
      // 0c6: ldc2_w 8144989644096615099
      // 0c9: lload 4
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: checkcast java/lang/Throwable
      // 0d0: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d3: athrow
      // 0d4: iload 7
      // 0d6: aload 6
      // 0d8: ifnonnull 11a
      // 0db: goto 0ec
      // 0de: ldc2_w 8144989644096615099
      // 0e1: lload 4
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast java/lang/Throwable
      // 0e8: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0eb: athrow
      // 0ec: ifeq 119
      // 0ef: goto 100
      // 0f2: ldc2_w 8144989644096615099
      // 0f5: lload 4
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast java/lang/Throwable
      // 0fc: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ff: athrow
      // 100: ldc2_w 8152635498421161721
      // 103: lload 4
      // 105: pop2
      // 106: pop2
      // 107: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 10a: areturn
      // 10b: ldc2_w 8144989644096615099
      // 10e: lload 4
      // 110: pop2
      // 111: pop2
      // 112: checkcast java/lang/Throwable
      // 115: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 118: athrow
      // 119: iload 1
      // 11a: aload 6
      // 11c: ifnonnull 14e
      // 11f: ifeq 14c
      // 122: goto 133
      // 125: ldc2_w 8144989644096615099
      // 128: lload 4
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast java/lang/Throwable
      // 12f: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 132: athrow
      // 133: ldc2_w 8159514543090963911
      // 136: lload 4
      // 138: pop2
      // 139: pop2
      // 13a: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 13d: areturn
      // 13e: ldc2_w 8144989644096615099
      // 141: lload 4
      // 143: pop2
      // 144: pop2
      // 145: checkcast java/lang/Throwable
      // 148: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 14b: athrow
      // 14c: iload 7
      // 14e: ifeq 16a
      // 151: ldc2_w 8160074412449047050
      // 154: lload 4
      // 156: pop2
      // 157: pop2
      // 158: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 15b: areturn
      // 15c: ldc2_w 8144989644096615099
      // 15f: lload 4
      // 161: pop2
      // 162: pop2
      // 163: checkcast java/lang/Throwable
      // 166: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 169: athrow
      // 16a: ldc2_w 8157536997227020664
      // 16d: lload 4
      // 16f: pop2
      // 170: pop2
      // 171: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 174: areturn
   }

   @Override
   public String getReferenceKey() {
      long var1 = a ^ 125603542153527L;
      String var10000 = IHudElement.super.getReferenceKey();
      short var10001 = 13975;
      long var10002 = 916001123667713235L ^ var1;
      return "feature.hud_element." + var10000;
   }

   public JsonElement serialize() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 003: ldc2_w 129512424747675
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -8687286070052308084
      // 00e: lload 1
      // 00f: invokedynamic Z (JJ)[I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: new com/google/gson/JsonObject
      // 017: dup
      // 018: invokespecial com/google/gson/JsonObject.<init> ()V
      // 01b: astore 0
      // 01c: astore 3
      // 01d: sipush 27380
      // 020: ldc2_w 5507141165625166602
      // 023: lload 1
      // 024: lxor
      // 025: pop2
      // 026: pop
      // 027: ldc_w ">O,Q"
      // 02a: aload 0
      // 02b: dup_x1
      // 02c: ldc_w "\u0017"
      // 02f: ldc_w "Y"
      // 032: aload 0
      // 033: dup_x1
      // 034: sipush 18798
      // 037: ldc2_w 3718187579131914387
      // 03a: lload 1
      // 03b: lxor
      // 03c: pop2
      // 03d: pop
      // 03e: ldc_w ";u(}#\\u007F+"
      // 041: aload 0
      // 042: sipush 29746
      // 045: ldc2_w 3259112328642155993
      // 048: lload 1
      // 049: lxor
      // 04a: pop2
      // 04b: pop
      // 04c: ldc_w "#@ D"
      // 04f: ldc2_w -8689708538095202100
      // 052: lload 1
      // 053: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 058: aload 4
      // 05a: ldc2_w -8689895977276575883
      // 05d: lload 1
      // 05e: invokedynamic F (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 063: ldc2_w -8690151369646084997
      // 066: lload 1
      // 067: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: ldc2_w -8685325248739929693
      // 06f: lload 1
      // 070: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: aload 4
      // 077: ldc2_w -8685883375893576648
      // 07a: lload 1
      // 07b: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: ldc2_w -8690595933085897123
      // 083: lload 1
      // 084: invokedynamic Z (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 089: ldc2_w -8697713428856268381
      // 08c: lload 1
      // 08d: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 092: ldc2_w -8689708538095202100
      // 095: lload 1
      // 096: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09b: aload 4
      // 09d: invokespecial org/rusherhack/client/api/ui/ScaledElementBase.getX ()D
      // 0a0: ldc2_w -8690900294090697630
      // 0a3: lload 1
      // 0a4: invokedynamic Z (DJJ)Ljava/lang/Double; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w -8690801455683598518
      // 0ac: lload 1
      // 0ad: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w -8685325248739929693
      // 0b5: lload 1
      // 0b6: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: aload 4
      // 0bd: invokespecial org/rusherhack/client/api/ui/ScaledElementBase.getY ()D
      // 0c0: ldc2_w -8690900294090697630
      // 0c3: lload 1
      // 0c4: invokedynamic Z (DJJ)Ljava/lang/Double; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: ldc2_w -8690801455683598518
      // 0cc: lload 1
      // 0cd: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: ldc2_w -8689708538095202100
      // 0d5: lload 1
      // 0d6: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0db: aload 4
      // 0dd: ldc2_w -8687336602612793480
      // 0e0: lload 1
      // 0e1: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e6: aload 3
      // 0e7: ifnonnull 112
      // 0ea: ifnull 11e
      // 0ed: goto 0fa
      // 0f0: ldc2_w -8698144909943847686
      // 0f3: lload 1
      // 0f4: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: athrow
      // 0fa: aload 4
      // 0fc: ldc2_w -8687336602612793480
      // 0ff: lload 1
      // 100: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: goto 112
      // 108: ldc2_w -8698144909943847686
      // 10b: lload 1
      // 10c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: ldc2_w -8686075287018858602
      // 115: lload 1
      // 116: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: goto 134
      // 11e: sipush 19161
      // 121: ldc2_w 8545590625709157179
      // 124: lload 1
      // 125: lxor
      // 126: pop2
      // 127: pop
      // 128: ldc_w "null"
      // 12b: ldc2_w -8685325248739929693
      // 12e: lload 1
      // 12f: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 134: ldc2_w -8690151369646084997
      // 137: lload 1
      // 138: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: aload 0
      // 13e: sipush 4190
      // 141: ldc2_w 3796458667732775357
      // 144: lload 1
      // 145: lxor
      // 146: pop2
      // 147: pop
      // 148: ldc_w "@!H*O D#U"
      // 14b: ldc2_w -8689708538095202100
      // 14e: lload 1
      // 14f: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: aload 4
      // 156: ldc2_w -8683459146099860474
      // 159: lload 1
      // 15a: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: aload 3
      // 160: ifnonnull 18b
      // 163: ifnull 197
      // 166: goto 173
      // 169: ldc2_w -8698144909943847686
      // 16c: lload 1
      // 16d: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 172: athrow
      // 173: aload 4
      // 175: ldc2_w -8683459146099860474
      // 178: lload 1
      // 179: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: goto 18b
      // 181: ldc2_w -8698144909943847686
      // 184: lload 1
      // 185: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: ldc2_w -8683011343893416455
      // 18e: lload 1
      // 18f: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 194: goto 1ad
      // 197: sipush 11572
      // 19a: ldc2_w 8823905734931451091
      // 19d: lload 1
      // 19e: lxor
      // 19f: pop2
      // 1a0: pop
      // 1a1: ldc_w "null"
      // 1a4: ldc2_w -8685325248739929693
      // 1a7: lload 1
      // 1a8: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: ldc2_w -8690151369646084997
      // 1b0: lload 1
      // 1b1: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b6: aload 4
      // 1b8: ldc2_w -8684633485357940619
      // 1bb: lload 1
      // 1bc: invokedynamic F (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c1: ldc2_w -8685751377866509029
      // 1c4: lload 1
      // 1c5: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ca: ifne 25d
      // 1cd: new com/google/gson/JsonArray
      // 1d0: dup
      // 1d1: invokespecial com/google/gson/JsonArray.<init> ()V
      // 1d4: astore 5
      // 1d6: aload 4
      // 1d8: ldc2_w -8684633485357940619
      // 1db: lload 1
      // 1dc: invokedynamic F (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e1: ldc2_w -8686420213526796686
      // 1e4: lload 1
      // 1e5: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: astore 6
      // 1ec: aload 6
      // 1ee: ldc2_w -8684558807116530069
      // 1f1: lload 1
      // 1f2: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f7: ifeq 23b
      // 1fa: aload 6
      // 1fc: ldc2_w -8684275644792814925
      // 1ff: lload 1
      // 200: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: checkcast org/rusherhack/core/setting/Setting
      // 208: dup
      // 209: astore 7
      // 20b: bipush 3
      // 20c: bipush 4
      // 20d: iand
      // 20e: bipush 1
      // 20f: dup
      // 210: pop2
      // 211: ldc2_w -8685633091128737150
      // 214: lload 1
      // 215: invokedynamic $ (Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21a: aload 3
      // 21b: ifnonnull 1f7
      // 21e: ifeq 1ec
      // 221: aload 5
      // 223: aload 7
      // 225: ldc2_w -8684965324572150946
      // 228: lload 1
      // 229: invokedynamic $ (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22e: ldc2_w -8687138052708508918
      // 231: lload 1
      // 232: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 237: aload 3
      // 238: ifnull 1ec
      // 23b: aload 0
      // 23c: sipush 17219
      // 23f: ldc2_w 8731742304477012652
      // 242: lload 1
      // 243: lxor
      // 244: pop2
      // 245: pop
      // 246: ldc_w ">D9U$O*R"
      // 249: ldc2_w -8689708538095202100
      // 24c: lload 1
      // 24d: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: aload 5
      // 254: ldc2_w -8686352535319970255
      // 257: lload 1
      // 258: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 0
      // 25e: areturn
   }

   public HudElement$SnapPoint getSnapPoint() {
      long var1 = a ^ 29561622937926L;
      long var10001 = 8407391796821822629L;
      return this.snapPoint;
   }

   public boolean shouldUpdateAlignment() {
      int var10002 = 3 & 5;
      return (boolean)(3 & 5);
   }

   @Override
   public boolean isListening() {
      long var1 = a ^ 4390565513442L;
      long var10001 = -4824202774735503807L;
      return this.Ӏ;
   }

   public AbstractCommand createCommand() {
      return new ToggleableFeatureCommand(this);
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 800176109193L;
      int var10001 = 3 >> 1;
      int var10003 = 3 >> 1;
      long var10002 = -4366241595993833430L;
      this.Ӏ = (boolean)var10001;
   }

   @Override
   public ILogger getLogger() {
      long var1 = a ^ 49239339989400L;
      long var10001 = -3714935437144252364L;
      return this.logger;
   }

   @Override
   public boolean isDragging() {
      long var1 = a ^ 139715380035912L;
      long var10001 = 8401704748998501643L;
      return this.dragging;
   }

   public HudElement$Alignment getAlignment() {
      long var1 = a ^ 107826484248745L;
      long var10001 = 3840497577409736244L;
      return this.alignment;
   }

   @Override
   public void setX(double var1) {
      long var3 = a ^ 80662843988992L;
      long var10000 = 3012973466981961449L;
      long var10001 = 3021372460110241750L;
      class_1041 var6 = Globals.mc.method_22683();
      long var10002 = 3020380109202606814L;
      var1 /= (double)var6.method_4486();
      super.setX(var1);
   }

   @Override
   public boolean isToggled() {
      long var1 = a ^ 58445093183192L;
      long var10001 = 3113900472787937403L;
      return this.Ӏ;
   }

   @Override
   public String getDescription() {
      long var1 = a ^ 37530346415077L;
      long var10001 = -3010683034421438931L;
      return this.ť;
   }

   public double getStartY() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "classStruct" because "classNode" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifyNewEnumSwitch(SwitchHelper.java:319)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplify(SwitchHelper.java:41)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:30)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper.simplifySwitches(SwitchHelper.java:34)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:376)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 03: ldc2_w 112734302128314
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: dup
      // 0a: ldc2_w -190580441954675741
      // 0d: lload 1
      // 0e: pop2
      // 0f: pop2
      // 10: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getY ()D
      // 13: dstore 3
      // 14: ldc2_w -190446280830775940
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getAlignment ()Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 1d: ldc2_w -186787496807062798
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: invokevirtual java/lang/Enum.ordinal ()I
      // 26: tableswitch 73 0 4 34 34 34 60 60
      // 48: dload 3
      // 49: goto 59
      // 4c: ldc2_w -186644261532942629
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: checkcast java/lang/Throwable
      // 55: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 58: athrow
      // 59: bipush 0
      // 5a: ifne 59
      // 5d: dconst_0
      // 5e: dadd
      // 5f: dup2
      // 60: dstore 3
      // 61: dreturn
      // 62: dload 3
      // 63: aload 0
      // 64: ldc2_w -191054083496324820
      // 67: lload 1
      // 68: pop2
      // 69: pop2
      // 6a: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 6d: dsub
      // 6e: dstore 3
      // 6f: dload 3
      // 70: dreturn
   }

   @Override
   public String getDisplayName() {
      long var1 = a ^ 137987657059995L;
      long var10001 = -331597947076544990L;
      return this.ˣ;
   }

   public void setSnapPoint(HudElement$SnapPoint var1) {
      long var2 = a ^ 104731517631532L;
      long var10002 = 704615334832140751L;
      this.snapPoint = var1;
   }

   @Override
   public String getBindReference() {
      long var1 = a ^ 49741093559642L;
      short var10000 = 7922;
      long var10001 = 1909300010211496150L ^ var1;
      var10001 = -1682467294601773299L;
      String var3 = "feature_hudelement_toggle_%s";
      int var10003 = 5 >> 2;
      Object[] var5 = new Object[5 >> 2];
      int var6 = 1;
      var6 = 3 >> 2;
      boolean var10005 = true;
      long var8 = -1679219088436216554L;
      String var10004 = this.getName();
      long var9 = -1682247608159042178L;
      var5[var6] = var10004.toLowerCase();
      return o<"Z">(var3, var5, -1677562505776842457L, var1);
   }

   public boolean deserialize(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 003: ldc2_w 116752459936079
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 334551415074699352
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 338790498083971808
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 021: aload 4
      // 023: ifnonnull 07f
      // 026: ifeq 06b
      // 029: goto 039
      // 02c: ldc2_w 332673392045475630
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast java/lang/Throwable
      // 035: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 038: athrow
      // 039: aload 0
      // 03a: aload 4
      // 03c: ifnonnull 081
      // 03f: goto 04f
      // 042: ldc2_w 332673392045475630
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: checkcast java/lang/Throwable
      // 04b: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04e: athrow
      // 04f: ldc2_w 336959269522805785
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual com/google/gson/JsonElement.isJsonNull ()Z
      // 058: ifeq 080
      // 05b: goto 06b
      // 05e: ldc2_w 332673392045475630
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast java/lang/Throwable
      // 067: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 06a: athrow
      // 06b: bipush 0
      // 06c: bipush 1
      // 06d: dup
      // 06e: pop2
      // 06f: goto 07f
      // 072: ldc2_w 332673392045475630
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast java/lang/Throwable
      // 07b: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07e: athrow
      // 07f: ireturn
      // 080: aload 0
      // 081: ldc2_w 339657506458047371
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 08a: dup
      // 08b: astore 0
      // 08c: sipush 19439
      // 08f: ldc2_w 8190915973087619543
      // 092: lload 2
      // 093: lxor
      // 094: pop2
      // 095: pop
      // 096: ldc_w "name"
      // 099: ldc2_w 334279392082825847
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast java/lang/String
      // 0a2: ldc2_w 332368053399680122
      // 0a5: lload 2
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: checkcast java/lang/String
      // 0ab: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0ae: aload 4
      // 0b0: ifnonnull 578
      // 0b3: ifeq 574
      // 0b6: goto 0c6
      // 0b9: ldc2_w 332673392045475630
      // 0bc: lload 2
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast java/lang/Throwable
      // 0c2: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c5: athrow
      // 0c6: aload 0
      // 0c7: sipush 1703
      // 0ca: ldc2_w 3864886707956524183
      // 0cd: lload 2
      // 0ce: lxor
      // 0cf: pop2
      // 0d0: pop
      // 0d1: ldc_w "#@ D"
      // 0d4: ldc2_w 338873856290493208
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast java/lang/String
      // 0dd: ldc2_w 335700470691452699
      // 0e0: lload 2
      // 0e1: pop2
      // 0e2: pop2
      // 0e3: checkcast java/lang/String
      // 0e6: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0e9: ldc2_w 334233007329665865
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 0f2: aload 1
      // 0f3: ldc2_w 338709245591678113
      // 0f6: lload 2
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: getfield org/rusherhack/client/api/feature/hud/HudElement.δ Ljava/lang/String;
      // 0fc: ldc2_w 334161758663580157
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: checkcast java/lang/String
      // 105: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 108: aload 4
      // 10a: ifnonnull 578
      // 10d: goto 11d
      // 110: ldc2_w 332673392045475630
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: checkcast java/lang/Throwable
      // 119: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11c: athrow
      // 11d: ifeq 574
      // 120: goto 130
      // 123: ldc2_w 332673392045475630
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: checkcast java/lang/Throwable
      // 12c: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12f: athrow
      // 130: aload 0
      // 131: sipush 13081
      // 134: ldc2_w 3339514072487924021
      // 137: lload 2
      // 138: lxor
      // 139: pop2
      // 13a: pop
      // 13b: ldc_w "toggled"
      // 13e: ldc2_w 334279392082825847
      // 141: lload 2
      // 142: pop2
      // 143: pop2
      // 144: checkcast java/lang/String
      // 147: ldc2_w 332368053399680122
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: checkcast java/lang/String
      // 150: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 153: aload 4
      // 155: ifnonnull 1da
      // 158: goto 168
      // 15b: ldc2_w 332673392045475630
      // 15e: lload 2
      // 15f: pop2
      // 160: pop2
      // 161: checkcast java/lang/Throwable
      // 164: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 167: athrow
      // 168: ifeq 1c1
      // 16b: goto 17b
      // 16e: ldc2_w 332673392045475630
      // 171: lload 2
      // 172: pop2
      // 173: pop2
      // 174: checkcast java/lang/Throwable
      // 177: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17a: athrow
      // 17b: aload 1
      // 17c: aload 0
      // 17d: sipush 11281
      // 180: ldc2_w 5319005921261555243
      // 183: lload 2
      // 184: lxor
      // 185: pop2
      // 186: pop
      // 187: ldc_w "U\"F*M(E"
      // 18a: ldc2_w 338873856290493208
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast java/lang/String
      // 193: ldc2_w 335700470691452699
      // 196: lload 2
      // 197: pop2
      // 198: pop2
      // 199: checkcast java/lang/String
      // 19c: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 19f: ldc2_w 333076926119534187
      // 1a2: lload 2
      // 1a3: pop2
      // 1a4: pop2
      // 1a5: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 1a8: ldc2_w 333711619228960748
      // 1ab: lload 2
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: putfield org/rusherhack/client/api/feature/hud/HudElement.Ӏ Z
      // 1b1: goto 1c1
      // 1b4: ldc2_w 332673392045475630
      // 1b7: lload 2
      // 1b8: pop2
      // 1b9: pop2
      // 1ba: checkcast java/lang/Throwable
      // 1bd: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c0: athrow
      // 1c1: aload 0
      // 1c2: ldc_w "\u0016"
      // 1c5: ldc2_w 334279392082825847
      // 1c8: lload 2
      // 1c9: pop2
      // 1ca: pop2
      // 1cb: checkcast java/lang/String
      // 1ce: ldc2_w 332368053399680122
      // 1d1: lload 2
      // 1d2: pop2
      // 1d3: pop2
      // 1d4: checkcast java/lang/String
      // 1d7: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 1da: aload 4
      // 1dc: ifnonnull 241
      // 1df: ifeq 228
      // 1e2: goto 1f2
      // 1e5: ldc2_w 332673392045475630
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: checkcast java/lang/Throwable
      // 1ee: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1f1: athrow
      // 1f2: aload 1
      // 1f3: aload 0
      // 1f4: ldc_w "Y"
      // 1f7: ldc2_w 338873856290493208
      // 1fa: lload 2
      // 1fb: pop2
      // 1fc: pop2
      // 1fd: checkcast java/lang/String
      // 200: ldc2_w 335700470691452699
      // 203: lload 2
      // 204: pop2
      // 205: pop2
      // 206: checkcast java/lang/String
      // 209: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 20c: ldc2_w 333459698027419146
      // 20f: lload 2
      // 210: pop2
      // 211: pop2
      // 212: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 215: invokespecial org/rusherhack/client/api/ui/ScaledElementBase.setX (D)V
      // 218: goto 228
      // 21b: ldc2_w 332673392045475630
      // 21e: lload 2
      // 21f: pop2
      // 220: pop2
      // 221: checkcast java/lang/Throwable
      // 224: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 227: athrow
      // 228: aload 0
      // 229: ldc_w "\u0017"
      // 22c: ldc2_w 334279392082825847
      // 22f: lload 2
      // 230: pop2
      // 231: pop2
      // 232: checkcast java/lang/String
      // 235: ldc2_w 332368053399680122
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: checkcast java/lang/String
      // 23e: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 241: aload 4
      // 243: ifnonnull 2cb
      // 246: ifeq 28f
      // 249: goto 259
      // 24c: ldc2_w 332673392045475630
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: checkcast java/lang/Throwable
      // 255: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 258: athrow
      // 259: aload 1
      // 25a: aload 0
      // 25b: ldc_w "X"
      // 25e: ldc2_w 338873856290493208
      // 261: lload 2
      // 262: pop2
      // 263: pop2
      // 264: checkcast java/lang/String
      // 267: ldc2_w 335700470691452699
      // 26a: lload 2
      // 26b: pop2
      // 26c: pop2
      // 26d: checkcast java/lang/String
      // 270: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 273: ldc2_w 333459698027419146
      // 276: lload 2
      // 277: pop2
      // 278: pop2
      // 279: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 27c: invokespecial org/rusherhack/client/api/ui/ScaledElementBase.setY (D)V
      // 27f: goto 28f
      // 282: ldc2_w 332673392045475630
      // 285: lload 2
      // 286: pop2
      // 287: pop2
      // 288: checkcast java/lang/Throwable
      // 28b: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 28e: athrow
      // 28f: aload 0
      // 290: sipush 15728
      // 293: ldc2_w 5657093810538815300
      // 296: lload 2
      // 297: lxor
      // 298: pop2
      // 299: pop
      // 29a: ldc_w "snap"
      // 29d: ldc2_w 334279392082825847
      // 2a0: lload 2
      // 2a1: pop2
      // 2a2: pop2
      // 2a3: checkcast java/lang/String
      // 2a6: pop
      // 2a7: ldc_w "name"
      // 2aa: aload 4
      // 2ac: ifnonnull 2f9
      // 2af: ldc2_w 332368053399680122
      // 2b2: lload 2
      // 2b3: pop2
      // 2b4: pop2
      // 2b5: checkcast java/lang/String
      // 2b8: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 2bb: goto 2cb
      // 2be: ldc2_w 332673392045475630
      // 2c1: lload 2
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: checkcast java/lang/Throwable
      // 2c7: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2ca: athrow
      // 2cb: ifeq 339
      // 2ce: aload 0
      // 2cf: sipush 13236
      // 2d2: ldc2_w 5631314849348424095
      // 2d5: lload 2
      // 2d6: lxor
      // 2d7: pop2
      // 2d8: pop
      // 2d9: ldc_w ">O,Q"
      // 2dc: ldc2_w 338873856290493208
      // 2df: lload 2
      // 2e0: pop2
      // 2e1: pop2
      // 2e2: checkcast java/lang/String
      // 2e5: pop
      // 2e6: ldc_w "toggled"
      // 2e9: goto 2f9
      // 2ec: ldc2_w 332673392045475630
      // 2ef: lload 2
      // 2f0: pop2
      // 2f1: pop2
      // 2f2: checkcast java/lang/Throwable
      // 2f5: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2f8: athrow
      // 2f9: ldc2_w 335700470691452699
      // 2fc: lload 2
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: checkcast java/lang/String
      // 302: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 305: ldc2_w 334233007329665865
      // 308: lload 2
      // 309: pop2
      // 30a: pop2
      // 30b: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 30e: astore 5
      // 310: aload 1
      // 311: aload 5
      // 313: ldc2_w 337842105728807575
      // 316: lload 2
      // 317: pop2
      // 318: pop2
      // 319: checkcast java/lang/String
      // 31c: invokestatic org/rusherhack/client/api/feature/hud/HudElement$SnapPoint.valueOf (Ljava/lang/String;)Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;
      // 31f: ldc2_w 334531389946297516
      // 322: lload 2
      // 323: pop2
      // 324: pop2
      // 325: putfield org/rusherhack/client/api/feature/hud/HudElement.snapPoint Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;
      // 328: aload 0
      // 329: goto 33a
      // 32c: astore 6
      // 32e: aload 1
      // 32f: aconst_null
      // 330: ldc2_w 334531389946297516
      // 333: lload 2
      // 334: pop2
      // 335: pop2
      // 336: putfield org/rusherhack/client/api/feature/hud/HudElement.snapPoint Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;
      // 339: aload 0
      // 33a: sipush 12195
      // 33d: ldc2_w 5292802565673717150
      // 340: lload 2
      // 341: lxor
      // 342: pop2
      // 343: pop
      // 344: ldc_w "alignment"
      // 347: ldc2_w 334279392082825847
      // 34a: lload 2
      // 34b: pop2
      // 34c: pop2
      // 34d: checkcast java/lang/String
      // 350: pop
      // 351: ldc_w "x"
      // 354: aload 4
      // 356: ifnonnull 3a3
      // 359: ldc2_w 332368053399680122
      // 35c: lload 2
      // 35d: pop2
      // 35e: pop2
      // 35f: checkcast java/lang/String
      // 362: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 365: ifeq 3e7
      // 368: goto 378
      // 36b: ldc2_w 332673392045475630
      // 36e: lload 2
      // 36f: pop2
      // 370: pop2
      // 371: checkcast java/lang/Throwable
      // 374: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 377: athrow
      // 378: aload 0
      // 379: sipush 13530
      // 37c: ldc2_w 6894342881428575971
      // 37f: lload 2
      // 380: lxor
      // 381: pop2
      // 382: pop
      // 383: ldc_w "@!H*O D#U"
      // 386: ldc2_w 338873856290493208
      // 389: lload 2
      // 38a: pop2
      // 38b: pop2
      // 38c: checkcast java/lang/String
      // 38f: pop
      // 390: ldc_w "y"
      // 393: goto 3a3
      // 396: ldc2_w 332673392045475630
      // 399: lload 2
      // 39a: pop2
      // 39b: pop2
      // 39c: checkcast java/lang/Throwable
      // 39f: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3a2: athrow
      // 3a3: ldc2_w 335700470691452699
      // 3a6: lload 2
      // 3a7: pop2
      // 3a8: pop2
      // 3a9: checkcast java/lang/String
      // 3ac: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 3af: ldc2_w 334233007329665865
      // 3b2: lload 2
      // 3b3: pop2
      // 3b4: pop2
      // 3b5: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 3b8: astore 5
      // 3ba: aload 1
      // 3bb: aload 5
      // 3bd: ldc2_w 335272157606498419
      // 3c0: lload 2
      // 3c1: pop2
      // 3c2: pop2
      // 3c3: checkcast java/lang/String
      // 3c6: invokestatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.valueOf (Ljava/lang/String;)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 3c9: ldc2_w 336142747019599826
      // 3cc: lload 2
      // 3cd: pop2
      // 3ce: pop2
      // 3cf: putfield org/rusherhack/client/api/feature/hud/HudElement.alignment Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 3d2: goto 41e
      // 3d5: astore 6
      // 3d7: aload 1
      // 3d8: aconst_null
      // 3d9: ldc2_w 336142747019599826
      // 3dc: lload 2
      // 3dd: pop2
      // 3de: pop2
      // 3df: putfield org/rusherhack/client/api/feature/hud/HudElement.alignment Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 3e2: aload 4
      // 3e4: ifnull 41e
      // 3e7: aload 1
      // 3e8: dup
      // 3e9: ldc2_w 332199408408353904
      // 3ec: lload 2
      // 3ed: pop2
      // 3ee: pop2
      // 3ef: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getX ()D
      // 3f2: aload 1
      // 3f3: ldc2_w 337735605952277014
      // 3f6: lload 2
      // 3f7: pop2
      // 3f8: pop2
      // 3f9: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getY ()D
      // 3fc: ldc2_w 332224829422690451
      // 3ff: lload 2
      // 400: pop2
      // 401: pop2
      // 402: invokestatic org/rusherhack/client/api/feature/hud/HudElement.calculateAlignment (DD)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 405: ldc2_w 336142747019599826
      // 408: lload 2
      // 409: pop2
      // 40a: pop2
      // 40b: putfield org/rusherhack/client/api/feature/hud/HudElement.alignment Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 40e: goto 41e
      // 411: ldc2_w 332673392045475630
      // 414: lload 2
      // 415: pop2
      // 416: pop2
      // 417: checkcast java/lang/Throwable
      // 41a: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 41d: athrow
      // 41e: aload 0
      // 41f: sipush 18218
      // 422: ldc2_w 890126437958673688
      // 425: lload 2
      // 426: lxor
      // 427: pop2
      // 428: pop
      // 429: ldc_w "settings"
      // 42c: ldc2_w 334279392082825847
      // 42f: lload 2
      // 430: pop2
      // 431: pop2
      // 432: checkcast java/lang/String
      // 435: pop
      // 436: ldc_w "snap"
      // 439: ldc2_w 332368053399680122
      // 43c: lload 2
      // 43d: pop2
      // 43e: pop2
      // 43f: checkcast java/lang/String
      // 442: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 445: aload 4
      // 447: ifnonnull 573
      // 44a: ifeq 56f
      // 44d: goto 45d
      // 450: ldc2_w 332673392045475630
      // 453: lload 2
      // 454: pop2
      // 455: pop2
      // 456: checkcast java/lang/Throwable
      // 459: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 45c: athrow
      // 45d: aload 0
      // 45e: sipush 31518
      // 461: ldc2_w 8771426789485467936
      // 464: lload 2
      // 465: lxor
      // 466: pop2
      // 467: pop
      // 468: ldc_w ">D9U$O*R"
      // 46b: ldc2_w 338873856290493208
      // 46e: lload 2
      // 46f: pop2
      // 470: pop2
      // 471: checkcast java/lang/String
      // 474: pop
      // 475: ldc_w "alignment"
      // 478: ldc2_w 335700470691452699
      // 47b: lload 2
      // 47c: pop2
      // 47d: pop2
      // 47e: checkcast java/lang/String
      // 481: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 484: ldc2_w 333688395774196445
      // 487: lload 2
      // 488: pop2
      // 489: pop2
      // 48a: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 48d: dup
      // 48e: astore 5
      // 490: ldc2_w 337516940869215654
      // 493: lload 2
      // 494: pop2
      // 495: pop2
      // 496: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 499: astore 6
      // 49b: aload 6
      // 49d: ldc2_w 337242356461911487
      // 4a0: lload 2
      // 4a1: pop2
      // 4a2: pop2
      // 4a3: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 4a8: ifeq 56f
      // 4ab: aload 6
      // 4ad: ldc2_w 337592581556322663
      // 4b0: lload 2
      // 4b1: pop2
      // 4b2: pop2
      // 4b3: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4b8: checkcast com/google/gson/JsonElement
      // 4bb: dup
      // 4bc: astore 0
      // 4bd: aload 4
      // 4bf: ifnonnull 523
      // 4c2: ldc2_w 338790498083971808
      // 4c5: lload 2
      // 4c6: pop2
      // 4c7: pop2
      // 4c8: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 4cb: aload 4
      // 4cd: ifnonnull 573
      // 4d0: goto 4e0
      // 4d3: ldc2_w 332673392045475630
      // 4d6: lload 2
      // 4d7: pop2
      // 4d8: pop2
      // 4d9: checkcast java/lang/Throwable
      // 4dc: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4df: athrow
      // 4e0: ifeq 49b
      // 4e3: goto 4f3
      // 4e6: ldc2_w 332673392045475630
      // 4e9: lload 2
      // 4ea: pop2
      // 4eb: pop2
      // 4ec: checkcast java/lang/Throwable
      // 4ef: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4f2: athrow
      // 4f3: aload 0
      // 4f4: ldc2_w 339657506458047371
      // 4f7: lload 2
      // 4f8: pop2
      // 4f9: pop2
      // 4fa: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 4fd: sipush 13912
      // 500: ldc2_w 8967671620231206000
      // 503: lload 2
      // 504: lxor
      // 505: pop2
      // 506: pop
      // 507: ldc_w "name"
      // 50a: ldc2_w 334279392082825847
      // 50d: lload 2
      // 50e: pop2
      // 50f: pop2
      // 510: checkcast java/lang/String
      // 513: pop
      // 514: ldc_w "settings"
      // 517: ldc2_w 335700470691452699
      // 51a: lload 2
      // 51b: pop2
      // 51c: pop2
      // 51d: checkcast java/lang/String
      // 520: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 523: ldc2_w 334233007329665865
      // 526: lload 2
      // 527: pop2
      // 528: pop2
      // 529: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 52c: astore 5
      // 52e: aload 1
      // 52f: aload 5
      // 531: ldc2_w 334355362157509274
      // 534: lload 2
      // 535: pop2
      // 536: pop2
      // 537: checkcast java/lang/String
      // 53a: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSetting (Ljava/lang/String;)Lorg/rusherhack/core/setting/Setting; 2
      // 53f: dup
      // 540: astore 5
      // 542: aload 4
      // 544: ifnonnull 55c
      // 547: ifnull 49b
      // 54a: goto 55a
      // 54d: ldc2_w 332673392045475630
      // 550: lload 2
      // 551: pop2
      // 552: pop2
      // 553: checkcast java/lang/Throwable
      // 556: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 559: athrow
      // 55a: aload 5
      // 55c: aload 0
      // 55d: ldc2_w 333797688265886988
      // 560: lload 2
      // 561: pop2
      // 562: pop2
      // 563: checkcast com/google/gson/JsonElement
      // 566: invokevirtual org/rusherhack/core/setting/Setting.deserialize (Lcom/google/gson/JsonElement;)Z
      // 569: pop
      // 56a: aload 4
      // 56c: ifnull 49b
      // 56f: bipush 1
      // 570: dup
      // 571: dup
      // 572: pop2
      // 573: ireturn
      // 574: bipush 0
      // 575: bipush 1
      // 576: dup
      // 577: pop2
      // 578: ireturn
   }

   @Override
   public double getX() {
      long var1 = a ^ 136781318240033L;
      long var10000 = 211966452354786760L;
      long var10001 = 202423409388287223L;
      class_1041 var5 = Globals.mc.method_22683();
      var10001 = 201464128905568767L;
      int var4 = var5.method_4486();
      return super.getX() * (double)var4;
   }

   @Override
   public double getY() {
      long var1 = a ^ 125106874276705L;
      long var10000 = 7976160761016109448L;
      long var10001 = 7966633179331270839L;
      class_1041 var5 = Globals.mc.method_22683();
      var10001 = 7963803757634405158L;
      int var4 = var5.method_4502();
      return super.getY() * (double)var4;
   }

   public void correctPosition(HudElement$Alignment param1, HudElement$Alignment param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 003: ldc2_w 88228339224261
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 4264533555034884050
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 011: astore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: aload 1
      // 019: dup
      // 01a: ldc2_w 4261758620031665835
      // 01d: lload 3
      // 01e: pop2
      // 01f: pop2
      // 020: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 023: dstore 6
      // 025: ldc2_w 4262107173490366291
      // 028: lload 3
      // 029: pop2
      // 02a: pop2
      // 02b: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 02e: dstore 8
      // 030: ldc2_w 4268555488029852902
      // 033: lload 3
      // 034: pop2
      // 035: pop2
      // 036: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 039: ldc2_w 4262279989033425142
      // 03c: lload 3
      // 03d: pop2
      // 03e: pop2
      // 03f: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 042: aload 5
      // 044: ifnonnull 0a9
      // 047: ifne 095
      // 04a: goto 05a
      // 04d: ldc2_w 4258116881152440484
      // 050: lload 3
      // 051: pop2
      // 052: pop2
      // 053: checkcast java/lang/Throwable
      // 056: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 059: athrow
      // 05a: aload 0
      // 05b: ldc2_w 4261361194102710232
      // 05e: lload 3
      // 05f: pop2
      // 060: pop2
      // 061: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 064: ldc2_w 4262279989033425142
      // 067: lload 3
      // 068: pop2
      // 069: pop2
      // 06a: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 06d: aload 5
      // 06f: ifnonnull 0ad
      // 072: goto 082
      // 075: ldc2_w 4258116881152440484
      // 078: lload 3
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast java/lang/Throwable
      // 07e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 081: athrow
      // 082: ifeq 0ac
      // 085: goto 095
      // 088: ldc2_w 4258116881152440484
      // 08b: lload 3
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast java/lang/Throwable
      // 091: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 094: athrow
      // 095: bipush 1
      // 096: dup
      // 097: dup
      // 098: pop2
      // 099: goto 0a9
      // 09c: ldc2_w 4258116881152440484
      // 09f: lload 3
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast java/lang/Throwable
      // 0a5: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a8: athrow
      // 0a9: goto 0b0
      // 0ac: bipush 0
      // 0ad: bipush 1
      // 0ae: dup
      // 0af: pop2
      // 0b0: istore 10
      // 0b2: aload 0
      // 0b3: ldc2_w 4260799022517053461
      // 0b6: lload 3
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 0bc: ldc2_w 4262279989033425142
      // 0bf: lload 3
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0c5: aload 5
      // 0c7: ifnonnull 12c
      // 0ca: ifne 118
      // 0cd: goto 0dd
      // 0d0: ldc2_w 4258116881152440484
      // 0d3: lload 3
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: checkcast java/lang/Throwable
      // 0d9: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0dc: athrow
      // 0dd: aload 0
      // 0de: ldc2_w 4263337640228588391
      // 0e1: lload 3
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 0e7: ldc2_w 4262279989033425142
      // 0ea: lload 3
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0f0: aload 5
      // 0f2: ifnonnull 130
      // 0f5: goto 105
      // 0f8: ldc2_w 4258116881152440484
      // 0fb: lload 3
      // 0fc: pop2
      // 0fd: pop2
      // 0fe: checkcast java/lang/Throwable
      // 101: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 104: athrow
      // 105: ifeq 12f
      // 108: goto 118
      // 10b: ldc2_w 4258116881152440484
      // 10e: lload 3
      // 10f: pop2
      // 110: pop2
      // 111: checkcast java/lang/Throwable
      // 114: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 117: athrow
      // 118: bipush 1
      // 119: dup
      // 11a: dup
      // 11b: pop2
      // 11c: goto 12c
      // 11f: ldc2_w 4258116881152440484
      // 122: lload 3
      // 123: pop2
      // 124: pop2
      // 125: checkcast java/lang/Throwable
      // 128: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12b: athrow
      // 12c: goto 133
      // 12f: bipush 0
      // 130: bipush 1
      // 131: dup
      // 132: pop2
      // 133: istore 11
      // 135: aload 0
      // 136: ldc2_w 4268555488029852902
      // 139: lload 3
      // 13a: pop2
      // 13b: pop2
      // 13c: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 13f: ldc2_w 4262279989033425142
      // 142: lload 3
      // 143: pop2
      // 144: pop2
      // 145: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 148: aload 5
      // 14a: ifnonnull 1af
      // 14d: ifne 19b
      // 150: goto 160
      // 153: ldc2_w 4258116881152440484
      // 156: lload 3
      // 157: pop2
      // 158: pop2
      // 159: checkcast java/lang/Throwable
      // 15c: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 15f: athrow
      // 160: aload 0
      // 161: ldc2_w 4260799022517053461
      // 164: lload 3
      // 165: pop2
      // 166: pop2
      // 167: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 16a: ldc2_w 4262279989033425142
      // 16d: lload 3
      // 16e: pop2
      // 16f: pop2
      // 170: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 173: aload 5
      // 175: ifnonnull 1b3
      // 178: goto 188
      // 17b: ldc2_w 4258116881152440484
      // 17e: lload 3
      // 17f: pop2
      // 180: pop2
      // 181: checkcast java/lang/Throwable
      // 184: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 187: athrow
      // 188: ifeq 1b2
      // 18b: goto 19b
      // 18e: ldc2_w 4258116881152440484
      // 191: lload 3
      // 192: pop2
      // 193: pop2
      // 194: checkcast java/lang/Throwable
      // 197: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 19a: athrow
      // 19b: bipush 1
      // 19c: dup
      // 19d: dup
      // 19e: pop2
      // 19f: goto 1af
      // 1a2: ldc2_w 4258116881152440484
      // 1a5: lload 3
      // 1a6: pop2
      // 1a7: pop2
      // 1a8: checkcast java/lang/Throwable
      // 1ab: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ae: athrow
      // 1af: goto 1b6
      // 1b2: bipush 0
      // 1b3: bipush 1
      // 1b4: dup
      // 1b5: pop2
      // 1b6: istore 12
      // 1b8: aload 0
      // 1b9: ldc2_w 4261361194102710232
      // 1bc: lload 3
      // 1bd: pop2
      // 1be: pop2
      // 1bf: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 1c2: ldc2_w 4262279989033425142
      // 1c5: lload 3
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 1cb: aload 5
      // 1cd: ifnonnull 232
      // 1d0: ifne 21e
      // 1d3: goto 1e3
      // 1d6: ldc2_w 4258116881152440484
      // 1d9: lload 3
      // 1da: pop2
      // 1db: pop2
      // 1dc: checkcast java/lang/Throwable
      // 1df: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1e2: athrow
      // 1e3: aload 0
      // 1e4: ldc2_w 4263337640228588391
      // 1e7: lload 3
      // 1e8: pop2
      // 1e9: pop2
      // 1ea: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 1ed: ldc2_w 4262279989033425142
      // 1f0: lload 3
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 1f6: aload 5
      // 1f8: ifnonnull 236
      // 1fb: goto 20b
      // 1fe: ldc2_w 4258116881152440484
      // 201: lload 3
      // 202: pop2
      // 203: pop2
      // 204: checkcast java/lang/Throwable
      // 207: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 20a: athrow
      // 20b: ifeq 235
      // 20e: goto 21e
      // 211: ldc2_w 4258116881152440484
      // 214: lload 3
      // 215: pop2
      // 216: pop2
      // 217: checkcast java/lang/Throwable
      // 21a: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 21d: athrow
      // 21e: bipush 1
      // 21f: dup
      // 220: dup
      // 221: pop2
      // 222: goto 232
      // 225: ldc2_w 4258116881152440484
      // 228: lload 3
      // 229: pop2
      // 22a: pop2
      // 22b: checkcast java/lang/Throwable
      // 22e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 231: athrow
      // 232: goto 239
      // 235: bipush 0
      // 236: bipush 1
      // 237: dup
      // 238: pop2
      // 239: istore 13
      // 23b: iload 11
      // 23d: aload 5
      // 23f: ifnonnull 2e3
      // 242: ifeq 2e2
      // 245: goto 255
      // 248: ldc2_w 4258116881152440484
      // 24b: lload 3
      // 24c: pop2
      // 24d: pop2
      // 24e: checkcast java/lang/Throwable
      // 251: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 254: athrow
      // 255: aload 2
      // 256: ldc2_w 4268555488029852902
      // 259: lload 3
      // 25a: pop2
      // 25b: pop2
      // 25c: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 25f: ldc2_w 4262279989033425142
      // 262: lload 3
      // 263: pop2
      // 264: pop2
      // 265: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 268: aload 5
      // 26a: ifnonnull 2df
      // 26d: goto 27d
      // 270: ldc2_w 4258116881152440484
      // 273: lload 3
      // 274: pop2
      // 275: pop2
      // 276: checkcast java/lang/Throwable
      // 279: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 27c: athrow
      // 27d: ifne 2cb
      // 280: goto 290
      // 283: ldc2_w 4258116881152440484
      // 286: lload 3
      // 287: pop2
      // 288: pop2
      // 289: checkcast java/lang/Throwable
      // 28c: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 28f: athrow
      // 290: aload 2
      // 291: ldc2_w 4261361194102710232
      // 294: lload 3
      // 295: pop2
      // 296: pop2
      // 297: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 29a: ldc2_w 4262279989033425142
      // 29d: lload 3
      // 29e: pop2
      // 29f: pop2
      // 2a0: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 2a3: aload 5
      // 2a5: ifnonnull 2e3
      // 2a8: goto 2b8
      // 2ab: ldc2_w 4258116881152440484
      // 2ae: lload 3
      // 2af: pop2
      // 2b0: pop2
      // 2b1: checkcast java/lang/Throwable
      // 2b4: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2b7: athrow
      // 2b8: ifeq 2e2
      // 2bb: goto 2cb
      // 2be: ldc2_w 4258116881152440484
      // 2c1: lload 3
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: checkcast java/lang/Throwable
      // 2c7: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2ca: athrow
      // 2cb: bipush 1
      // 2cc: dup
      // 2cd: dup
      // 2ce: pop2
      // 2cf: goto 2df
      // 2d2: ldc2_w 4258116881152440484
      // 2d5: lload 3
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: checkcast java/lang/Throwable
      // 2db: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 2de: athrow
      // 2df: goto 2e6
      // 2e2: bipush 0
      // 2e3: bipush 1
      // 2e4: dup
      // 2e5: pop2
      // 2e6: istore 0
      // 2e7: iload 10
      // 2e9: aload 5
      // 2eb: ifnonnull 38f
      // 2ee: ifeq 38e
      // 2f1: goto 301
      // 2f4: ldc2_w 4258116881152440484
      // 2f7: lload 3
      // 2f8: pop2
      // 2f9: pop2
      // 2fa: checkcast java/lang/Throwable
      // 2fd: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 300: athrow
      // 301: aload 2
      // 302: ldc2_w 4260799022517053461
      // 305: lload 3
      // 306: pop2
      // 307: pop2
      // 308: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 30b: ldc2_w 4262279989033425142
      // 30e: lload 3
      // 30f: pop2
      // 310: pop2
      // 311: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 314: aload 5
      // 316: ifnonnull 38b
      // 319: goto 329
      // 31c: ldc2_w 4258116881152440484
      // 31f: lload 3
      // 320: pop2
      // 321: pop2
      // 322: checkcast java/lang/Throwable
      // 325: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 328: athrow
      // 329: ifne 377
      // 32c: goto 33c
      // 32f: ldc2_w 4258116881152440484
      // 332: lload 3
      // 333: pop2
      // 334: pop2
      // 335: checkcast java/lang/Throwable
      // 338: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 33b: athrow
      // 33c: aload 2
      // 33d: ldc2_w 4263337640228588391
      // 340: lload 3
      // 341: pop2
      // 342: pop2
      // 343: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 346: ldc2_w 4262279989033425142
      // 349: lload 3
      // 34a: pop2
      // 34b: pop2
      // 34c: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 34f: aload 5
      // 351: ifnonnull 38f
      // 354: goto 364
      // 357: ldc2_w 4258116881152440484
      // 35a: lload 3
      // 35b: pop2
      // 35c: pop2
      // 35d: checkcast java/lang/Throwable
      // 360: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 363: athrow
      // 364: ifeq 38e
      // 367: goto 377
      // 36a: ldc2_w 4258116881152440484
      // 36d: lload 3
      // 36e: pop2
      // 36f: pop2
      // 370: checkcast java/lang/Throwable
      // 373: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 376: athrow
      // 377: bipush 1
      // 378: dup
      // 379: dup
      // 37a: pop2
      // 37b: goto 38b
      // 37e: ldc2_w 4258116881152440484
      // 381: lload 3
      // 382: pop2
      // 383: pop2
      // 384: checkcast java/lang/Throwable
      // 387: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 38a: athrow
      // 38b: goto 392
      // 38e: bipush 0
      // 38f: bipush 1
      // 390: dup
      // 391: pop2
      // 392: istore 10
      // 394: iload 13
      // 396: aload 5
      // 398: ifnonnull 43c
      // 39b: ifeq 43b
      // 39e: goto 3ae
      // 3a1: ldc2_w 4258116881152440484
      // 3a4: lload 3
      // 3a5: pop2
      // 3a6: pop2
      // 3a7: checkcast java/lang/Throwable
      // 3aa: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3ad: athrow
      // 3ae: aload 2
      // 3af: ldc2_w 4268555488029852902
      // 3b2: lload 3
      // 3b3: pop2
      // 3b4: pop2
      // 3b5: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 3b8: ldc2_w 4262279989033425142
      // 3bb: lload 3
      // 3bc: pop2
      // 3bd: pop2
      // 3be: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 3c1: aload 5
      // 3c3: ifnonnull 438
      // 3c6: goto 3d6
      // 3c9: ldc2_w 4258116881152440484
      // 3cc: lload 3
      // 3cd: pop2
      // 3ce: pop2
      // 3cf: checkcast java/lang/Throwable
      // 3d2: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3d5: athrow
      // 3d6: ifne 424
      // 3d9: goto 3e9
      // 3dc: ldc2_w 4258116881152440484
      // 3df: lload 3
      // 3e0: pop2
      // 3e1: pop2
      // 3e2: checkcast java/lang/Throwable
      // 3e5: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3e8: athrow
      // 3e9: aload 2
      // 3ea: ldc2_w 4260799022517053461
      // 3ed: lload 3
      // 3ee: pop2
      // 3ef: pop2
      // 3f0: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.TOP_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 3f3: ldc2_w 4262279989033425142
      // 3f6: lload 3
      // 3f7: pop2
      // 3f8: pop2
      // 3f9: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 3fc: aload 5
      // 3fe: ifnonnull 43c
      // 401: goto 411
      // 404: ldc2_w 4258116881152440484
      // 407: lload 3
      // 408: pop2
      // 409: pop2
      // 40a: checkcast java/lang/Throwable
      // 40d: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 410: athrow
      // 411: ifeq 43b
      // 414: goto 424
      // 417: ldc2_w 4258116881152440484
      // 41a: lload 3
      // 41b: pop2
      // 41c: pop2
      // 41d: checkcast java/lang/Throwable
      // 420: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 423: athrow
      // 424: bipush 1
      // 425: dup
      // 426: dup
      // 427: pop2
      // 428: goto 438
      // 42b: ldc2_w 4258116881152440484
      // 42e: lload 3
      // 42f: pop2
      // 430: pop2
      // 431: checkcast java/lang/Throwable
      // 434: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 437: athrow
      // 438: goto 43f
      // 43b: bipush 0
      // 43c: bipush 1
      // 43d: dup
      // 43e: pop2
      // 43f: istore 11
      // 441: iload 12
      // 443: aload 5
      // 445: ifnonnull 4e9
      // 448: ifeq 4e8
      // 44b: goto 45b
      // 44e: ldc2_w 4258116881152440484
      // 451: lload 3
      // 452: pop2
      // 453: pop2
      // 454: checkcast java/lang/Throwable
      // 457: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 45a: athrow
      // 45b: aload 2
      // 45c: ldc2_w 4261361194102710232
      // 45f: lload 3
      // 460: pop2
      // 461: pop2
      // 462: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_LEFT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 465: ldc2_w 4262279989033425142
      // 468: lload 3
      // 469: pop2
      // 46a: pop2
      // 46b: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 46e: aload 5
      // 470: ifnonnull 4e5
      // 473: goto 483
      // 476: ldc2_w 4258116881152440484
      // 479: lload 3
      // 47a: pop2
      // 47b: pop2
      // 47c: checkcast java/lang/Throwable
      // 47f: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 482: athrow
      // 483: ifne 4d1
      // 486: goto 496
      // 489: ldc2_w 4258116881152440484
      // 48c: lload 3
      // 48d: pop2
      // 48e: pop2
      // 48f: checkcast java/lang/Throwable
      // 492: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 495: athrow
      // 496: aload 2
      // 497: ldc2_w 4263337640228588391
      // 49a: lload 3
      // 49b: pop2
      // 49c: pop2
      // 49d: getstatic org/rusherhack/client/api/feature/hud/HudElement$Alignment.BOTTOM_RIGHT Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;
      // 4a0: ldc2_w 4262279989033425142
      // 4a3: lload 3
      // 4a4: pop2
      // 4a5: pop2
      // 4a6: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 4a9: aload 5
      // 4ab: ifnonnull 4e9
      // 4ae: goto 4be
      // 4b1: ldc2_w 4258116881152440484
      // 4b4: lload 3
      // 4b5: pop2
      // 4b6: pop2
      // 4b7: checkcast java/lang/Throwable
      // 4ba: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4bd: athrow
      // 4be: ifeq 4e8
      // 4c1: goto 4d1
      // 4c4: ldc2_w 4258116881152440484
      // 4c7: lload 3
      // 4c8: pop2
      // 4c9: pop2
      // 4ca: checkcast java/lang/Throwable
      // 4cd: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4d0: athrow
      // 4d1: bipush 1
      // 4d2: dup
      // 4d3: dup
      // 4d4: pop2
      // 4d5: goto 4e5
      // 4d8: ldc2_w 4258116881152440484
      // 4db: lload 3
      // 4dc: pop2
      // 4dd: pop2
      // 4de: checkcast java/lang/Throwable
      // 4e1: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 4e4: athrow
      // 4e5: goto 4ec
      // 4e8: bipush 0
      // 4e9: bipush 1
      // 4ea: dup
      // 4eb: pop2
      // 4ec: istore 12
      // 4ee: iload 0
      // 4ef: aload 5
      // 4f1: ifnonnull 530
      // 4f4: ifeq 52e
      // 4f7: goto 507
      // 4fa: ldc2_w 4258116881152440484
      // 4fd: lload 3
      // 4fe: pop2
      // 4ff: pop2
      // 500: checkcast java/lang/Throwable
      // 503: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 506: athrow
      // 507: aload 1
      // 508: dup
      // 509: ldc2_w 4257607591073506298
      // 50c: lload 3
      // 50d: pop2
      // 50e: pop2
      // 50f: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getX ()D
      // 512: dload 6
      // 514: dsub
      // 515: ldc2_w 4260618485753415436
      // 518: lload 3
      // 519: pop2
      // 51a: pop2
      // 51b: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setX (D)V
      // 51e: goto 52e
      // 521: ldc2_w 4258116881152440484
      // 524: lload 3
      // 525: pop2
      // 526: pop2
      // 527: checkcast java/lang/Throwable
      // 52a: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 52d: athrow
      // 52e: iload 10
      // 530: aload 5
      // 532: ifnonnull 571
      // 535: ifeq 56f
      // 538: goto 548
      // 53b: ldc2_w 4258116881152440484
      // 53e: lload 3
      // 53f: pop2
      // 540: pop2
      // 541: checkcast java/lang/Throwable
      // 544: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 547: athrow
      // 548: aload 1
      // 549: dup
      // 54a: ldc2_w 4257607591073506298
      // 54d: lload 3
      // 54e: pop2
      // 54f: pop2
      // 550: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getX ()D
      // 553: dload 6
      // 555: dadd
      // 556: ldc2_w 4260618485753415436
      // 559: lload 3
      // 55a: pop2
      // 55b: pop2
      // 55c: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setX (D)V
      // 55f: goto 56f
      // 562: ldc2_w 4258116881152440484
      // 565: lload 3
      // 566: pop2
      // 567: pop2
      // 568: checkcast java/lang/Throwable
      // 56b: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 56e: athrow
      // 56f: iload 11
      // 571: aload 5
      // 573: ifnonnull 5b2
      // 576: ifeq 5b0
      // 579: goto 589
      // 57c: ldc2_w 4258116881152440484
      // 57f: lload 3
      // 580: pop2
      // 581: pop2
      // 582: checkcast java/lang/Throwable
      // 585: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 588: athrow
      // 589: aload 1
      // 58a: dup
      // 58b: ldc2_w 4262053068788356508
      // 58e: lload 3
      // 58f: pop2
      // 590: pop2
      // 591: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getY ()D
      // 594: dload 8
      // 596: dsub
      // 597: ldc2_w 4260998786901750057
      // 59a: lload 3
      // 59b: pop2
      // 59c: pop2
      // 59d: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setY (D)V
      // 5a0: goto 5b0
      // 5a3: ldc2_w 4258116881152440484
      // 5a6: lload 3
      // 5a7: pop2
      // 5a8: pop2
      // 5a9: checkcast java/lang/Throwable
      // 5ac: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5af: athrow
      // 5b0: iload 12
      // 5b2: ifeq 5dc
      // 5b5: aload 1
      // 5b6: dup
      // 5b7: ldc2_w 4262053068788356508
      // 5ba: lload 3
      // 5bb: pop2
      // 5bc: pop2
      // 5bd: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.getY ()D
      // 5c0: dload 8
      // 5c2: dadd
      // 5c3: ldc2_w 4260998786901750057
      // 5c6: lload 3
      // 5c7: pop2
      // 5c8: pop2
      // 5c9: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setY (D)V
      // 5cc: goto 5dc
      // 5cf: ldc2_w 4258116881152440484
      // 5d2: lload 3
      // 5d3: pop2
      // 5d4: pop2
      // 5d5: checkcast java/lang/Throwable
      // 5d8: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5db: athrow
      // 5dc: return
   }

   @Override
   public void onDisable() {
      long var1 = a ^ 51774489981864L;
      int var10001 = 3 & 4;
      boolean var10003 = true;
      long var10002 = -4159406539689179893L;
      this.Ӏ = (boolean)var10001;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = a ^ 106574939587815L;
      long var10000 = 3534369678554926576L;
      int[] var8 = ŗ();
      HudElement var12 = this;

      label26: {
         try {
            long var15 = 3534424896231200496L;
            var14 = var12.isDragging();
            if (var8 != null) {
               break label26;
            }

            if (var14 == 0) {
               return;
            }
         } catch (MatchException var10) {
            long var10001 = 3546002436136399494L;
            throw a(var10);
         }

         var14 = var5;
      }

      try {
         if (var14 == 0) {
            int var17 = 3 >> 2;
            boolean var10003 = true;
            long var10002 = 3546520984594342052L;
            var12.dragging = (boolean)var17;
         }
      } catch (MatchException var9) {
         long var16 = 3546002436136399494L;
         throw a(var9);
      }
   }

   @Override
   public boolean isHovered(double var1, double var3) {
      long var5 = a ^ 74182774614614L;
      return o<"$">(o<"$">(o<"Z">(6892769629777288246L, var5), 6893790167230247585L, var5), this, var1, var3, 6899369390400800642L, var5);
   }

   public void setDisplayName(String var1) {
      long var2 = a ^ 61750589895963L;
      long var10002 = 64642737280978338L;
      this.ˣ = var1;
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      long var5 = a ^ 30399959508854L;

      try {
         long var8 = 1341430558773441889L;
         if (this.isDragging()) {
            long var10005 = 1336334481808203638L;
            double var10003 = var1 - this.ŭ;
            long var10004 = 1343752213742768170L;
            this.setStartX(var10003);
            long var10 = 1340183329106650473L;
            double var9 = var3 - this.Λ;
            long var10002 = 1341959438489128908L;
            this.setStartY(var9);
         }
      } catch (MatchException var7) {
         long var10001 = 1343362581338214679L;
         throw a(var7);
      }
   }

   public HudElement(String var1, String var2) {
      long var3 = a ^ 24815871732071L;
      this(var1);
      long var10002 = -7169583762584517673L;
      this.setDescription(var2);
   }

   @Override
   public void setY(double var1) {
      long var3 = a ^ 90551607027L;
      long var10000 = 7720139730221878298L;
      long var10001 = 7718425904223264037L;
      class_1041 var6 = Globals.mc.method_22683();
      long var10002 = 7716755849858729652L;
      var1 /= (double)var6.method_4502();
      super.setY(var1);
   }

   @Override
   public double getScale() {
      long var1 = a ^ 28275757119486L;
      long var10000 = -4465593491525619932L;
      IHudManager var3 = RusherHackAPI.getHudManager();
      long var10001 = -4466922646174492961L;
      return var3.getScale();
   }

   @Override
   public List<Setting<?>> getSettings() {
      long var1 = a ^ 121142688651897L;
      long var10001 = 3430582091492468887L;
      return this.ǵ;
   }

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 03: ldc2_w 90112264117409
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -6247993077790075466
      // 0c: lload 6
      // 0e: invokedynamic Z (JJ)[I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: aload 0
      // 16: astore 9
      // 18: aload 9
      // 1a: aload 8
      // 1c: ifnonnull a7
      // 1f: ldc2_w -6249333757067825572
      // 22: lload 6
      // 24: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ifeq a5
      // 2c: goto 3a
      // 2f: ldc2_w -6236395367143773504
      // 32: lload 6
      // 34: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39: athrow
      // 3a: aload 9
      // 3c: dup
      // 3d: ldc2_w -6242379185392510508
      // 40: lload 6
      // 42: invokedynamic Z (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: astore 0
      // 48: aload 8
      // 4a: ifnonnull a7
      // 4d: ldc2_w -6249866159647755716
      // 50: lload 6
      // 52: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: aload 0
      // 58: ldc2_w -6250247670523737454
      // 5b: lload 6
      // 5d: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62: ifne a5
      // 65: goto 73
      // 68: ldc2_w -6236395367143773504
      // 6b: lload 6
      // 6d: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 72: athrow
      // 73: aload 0
      // 74: aload 9
      // 76: dup
      // 77: dup_x2
      // 78: ldc2_w -6249866159647755716
      // 7b: lload 6
      // 7d: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 82: aload 0
      // 83: ldc2_w -6248680695891854169
      // 86: lload 6
      // 88: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: ldc2_w -6249866159647755716
      // 90: lload 6
      // 92: invokedynamic è (Ljava/lang/Object;Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: goto a5
      // 9a: ldc2_w -6236395367143773504
      // 9d: lload 6
      // 9f: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a4: athrow
      // a5: aload 9
      // a7: aload 1
      // a8: dload 2
      // a9: dload 4
      // ab: ldc2_w -6249704744082984994
      // ae: lload 6
      // b0: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: return
   }

   @Override
   public void toggle() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 03: ldc2_w 118915634134886
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3851256398064748943
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/hud/HudElement.ŗ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: dup
      // 14: ldc2_w -3848153402768602211
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.isToggled ()Z
      // 1d: aload 3
      // 1e: ifnonnull 4b
      // 21: ifne 4a
      // 24: goto 34
      // 27: ldc2_w -3840195374146942713
      // 2a: lload 1
      // 2b: pop2
      // 2c: pop2
      // 2d: checkcast java/lang/Throwable
      // 30: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 33: athrow
      // 34: bipush 2
      // 35: bipush 3
      // 36: ixor
      // 37: dup
      // 38: dup
      // 39: pop2
      // 3a: goto 4e
      // 3d: ldc2_w -3840195374146942713
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: checkcast java/lang/Throwable
      // 46: invokestatic org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 49: athrow
      // 4a: bipush 0
      // 4b: bipush 1
      // 4c: dup
      // 4d: pop2
      // 4e: ldc2_w -3854691338203594051
      // 51: lload 1
      // 52: pop2
      // 53: pop2
      // 54: invokevirtual org/rusherhack/client/api/feature/hud/HudElement.setToggled (Z)V
      // 57: return
   }

   public static void ɏ(int[] var0) {
      Ѓ = var0;
   }

   public static int[] ŗ() {
      return Ѓ;
   }

   static {
      long var9 = a ^ 30409987363803L;
      j();
      o<"Z">(null, 2747893848939538308L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[21];
      int var5 = 0;
      String var4 = "Ù¦4.-H|\u0015Ñ\f3¼æ9|P ´LÁï°Â\u001c\bªîÊíL\u008eå;fÄ¶(ÀP4ë\nÏ\u001eÑtëw\u0006\u0010\u008cÇ\u009f\u0094ÿ'@ß.ËÊ,\u0015Ó\u008cÿ\u0018b\u0007ÍéQ£ä\u0000só\u008cõXR&yQ3¾\u000b\u0098UN\u0095(\\0ñE\fÎ\u001f)\u008eëBørG,ñÁ÷ýZÁ\u0006\nHxvÅÃª*/`c~{¶\u0000ÇÜ\u001b }æ©ª\\\u0087ÐQ(\\¦LKh\u0084Û\u0013 i^)½\u0006rxÅ,ÿ\u0003\u00adÉF b\u0082\u0087ÑîÓ{\u0014tå\"\"æ·K0\u008a.M2ÄÃgo¼ýÿÈºVKM\u0010ó\u0098ö\u0015\u0017¤í\u0001\u0098|RÕ\u001aT\u0011-\u0010\u001bï°U-\u0098:C\u00893r·6\u0099£\n0&%¤¼\u0080Æ<ëC\u0005Fý\"\u0097\u000f¶nbæ9\u000e\u001b!g\u0005\u009e*¾ÚXh3$íãæ5ÄkCÌ F7!\u0091Ö\u001e ?¼A!\u0003x\u009b\u001d9u,\"\u008d\u0000\u009c\u0090\u0080@\u009e\u00834ë\u008e¡%¶\u001c/\u001d\u0087(!\u0010@\u000bz7V?øó\u0017ÉA\u0017ç?ÅË\u0010ÖÖÏËX\u00879\u009d3\u0084{G÷Mp\u001e@_È\u0086\u0006¬YG\u001aWjB°íFã\u001f\u0086Å<îg§£6âg\u0010@mèAd\u008e)`ª¤Á8ê{¤ÌÆE>ï¨E\u0084/_±\u0015Äo\u007f\u0002'{\u0097Ü\u008d\u0004\u0010\u008a \u0016\u0084\"|Å±Ú\u0088UQ±v¤\n \u0097âÍ\nUÏ\u0097×ä¸\u008b\u001e\u0090É\u009dY»\u009bµ\u000e\u001bezè\u000fÞ\u0002#À\u000b[.\u0010\u008fUß{Sb«ÃV \u008f\u001aY3\u0086\u0093\u0010ÉQõ\u009a¬\u009e÷ÙâO¸ô§øH¨\u0010H@\u0095\bì\\µ/\u0000Xøâ-9wF";
      int var6 = "Ù¦4.-H|\u0015Ñ\f3¼æ9|P ´LÁï°Â\u001c\bªîÊíL\u008eå;fÄ¶(ÀP4ë\nÏ\u001eÑtëw\u0006\u0010\u008cÇ\u009f\u0094ÿ'@ß.ËÊ,\u0015Ó\u008cÿ\u0018b\u0007ÍéQ£ä\u0000só\u008cõXR&yQ3¾\u000b\u0098UN\u0095(\\0ñE\fÎ\u001f)\u008eëBørG,ñÁ÷ýZÁ\u0006\nHxvÅÃª*/`c~{¶\u0000ÇÜ\u001b }æ©ª\\\u0087ÐQ(\\¦LKh\u0084Û\u0013 i^)½\u0006rxÅ,ÿ\u0003\u00adÉF b\u0082\u0087ÑîÓ{\u0014tå\"\"æ·K0\u008a.M2ÄÃgo¼ýÿÈºVKM\u0010ó\u0098ö\u0015\u0017¤í\u0001\u0098|RÕ\u001aT\u0011-\u0010\u001bï°U-\u0098:C\u00893r·6\u0099£\n0&%¤¼\u0080Æ<ëC\u0005Fý\"\u0097\u000f¶nbæ9\u000e\u001b!g\u0005\u009e*¾ÚXh3$íãæ5ÄkCÌ F7!\u0091Ö\u001e ?¼A!\u0003x\u009b\u001d9u,\"\u008d\u0000\u009c\u0090\u0080@\u009e\u00834ë\u008e¡%¶\u001c/\u001d\u0087(!\u0010@\u000bz7V?øó\u0017ÉA\u0017ç?ÅË\u0010ÖÖÏËX\u00879\u009d3\u0084{G÷Mp\u001e@_È\u0086\u0006¬YG\u001aWjB°íFã\u001f\u0086Å<îg§£6âg\u0010@mèAd\u008e)`ª¤Á8ê{¤ÌÆE>ï¨E\u0084/_±\u0015Äo\u007f\u0002'{\u0097Ü\u008d\u0004\u0010\u008a \u0016\u0084\"|Å±Ú\u0088UQ±v¤\n \u0097âÍ\nUÏ\u0097×ä¸\u008b\u001e\u0090É\u009dY»\u009bµ\u000e\u001bezè\u000fÞ\u0002#À\u000b[.\u0010\u008fUß{Sb«ÃV \u008f\u001aY3\u0086\u0093\u0010ÉQõ\u009a¬\u009e÷ÙâO¸ô§øH¨\u0010H@\u0095\bì\\µ/\u0000Xøâ-9wF"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     j = var7;
                     k = new String[21];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "Z\u001bØÇx ++IÄGD\u001c\u0097RÒ\u0010\u008czÙWùÛïÀ\u009ey\u0087\u009c\u0094Èâ\u008c";
                  var6 = "Z\u001bØÇx ++IÄGD\u001c\u0097RÒ\u0010\u008czÙWùÛïÀ\u009ey\u0087\u009c\u0094Èâ\u008c".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9861;
      if (k[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])l.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/feature/hud/HudElement", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = j[var5].getBytes("ISO-8859-1");
         k[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return k[var5];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/HudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int K(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (G[var4] != null) {
         return var4;
      } else {
         Object var5 = F[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 6;
               case 1 -> 53;
               case 2 -> 11;
               case 3 -> 54;
               case 4 -> 63;
               case 5 -> 50;
               case 6 -> 4;
               case 7 -> 49;
               case 8 -> 42;
               case 9 -> 22;
               case 10 -> 34;
               case 11 -> 19;
               case 12 -> 41;
               case 13 -> 21;
               case 14 -> 39;
               case 15 -> 60;
               case 16 -> 55;
               case 17 -> 0;
               case 18 -> 35;
               case 19 -> 18;
               case 20 -> 33;
               case 21 -> 40;
               case 22 -> 37;
               case 23 -> 20;
               case 24 -> 38;
               case 25 -> 14;
               case 26 -> 24;
               case 27 -> 2;
               case 28 -> 56;
               case 29 -> 7;
               case 30 -> 25;
               case 31 -> 44;
               case 32 -> 3;
               case 33 -> 15;
               case 34 -> 32;
               case 35 -> 9;
               case 36 -> 30;
               case 37 -> 1;
               case 38 -> 16;
               case 39 -> 46;
               case 40 -> 5;
               case 41 -> 12;
               case 42 -> 13;
               case 43 -> 45;
               case 44 -> 10;
               case 45 -> 52;
               case 46 -> 27;
               case 47 -> 31;
               case 48 -> 8;
               case 49 -> 26;
               case 50 -> 48;
               case 51 -> 58;
               case 52 -> 43;
               case 53 -> 61;
               case 54 -> 59;
               case 55 -> 17;
               case 56 -> 23;
               case 57 -> 62;
               case 58 -> 51;
               case 59 -> 57;
               case 60 -> 47;
               case 61 -> 29;
               case 62 -> 36;
               default -> 28;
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

            G[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      F[0] = "psf*U2lidvO&|j/gK.zou*F7v/gaF3jsd*O2{/IqC\u0002sdlaI3";
      F[1] = "TU?g\u001a\u001aX]>,S\u0012DU<g7\u0006XT\u0017%\u0018\u0018RT&";
      F[2] = boolean.class;
      G[2] = "java/lang/Boolean";
      F[3] = "\u0002$K\f#\u0001\u001e>IP9\u0015\u000e=\u0002A=\u001d\b8X\f0\u0004\u0004x~W\"\u001c\b$dC2\u001f,\u0006e";
      F[4] = "\u0019c\u0003B6\u0007\u0005y\u0001\u001e,\u0013\u0015zJ\u000f(\u001b\u0013\u007f\u0010B%\u0002\u001f?\u0011\u0005j\u0006\u001et\t\tj;\"y\u0001\u0001!?\u0017\u007f\u0005\u000b!\u0000";
      F[5] = "6\"4r.<*86.4(:;}?0 <>'r=90~&5r!,4}\u0014)-\u00111=80,+\u00122/9";
      F[6] = double.class;
      G[6] = "java/lang/Double";
      F[7] = "\n\"Sp^f\u0001-B?#~\u0012*Kv";
      F[8] = "\r\u000fc\u0012\u001f|\r\u000ftN\u0013s\u0017DtP\u0013f\u00105&\fF$";
      F[9] = int.class;
      G[9] = "java/lang/Integer";
      F[10] = "^Z1(\u0019?^Z&t\u00150D\u0011&j\u0015%C`v7D";
      F[11] = "HV\u0013V\u0015PTL\u0011\n\u000fDDOZ\u001b\u000bLBJ\u0000V\u0006UN\n3\u0014\bGFH\u0007";
      F[12] = "\u000e\u000eqFcN\u0012\u0014s\u001ayZ\u0002\u00178\u000b}R\u0004\u0012bFpK\bRc\u0001?h\u0002\u001dz\ru~\r\u0019{\r\u007fO#\u001de\r";
      F[13] = void.class;
      G[13] = "java/lang/Void";
      F[14] = "k%K\u0015\u007f\bw?IIe\u001cg<\u0002Xa\u0014a9X\u0015l\rmyJ^l\tq%I\u0015e\b`ydNi8h2A^c\t \u0016@Rj\u0013i2BO";
      F[15] = "]V(?\u000bpVY9pqtEX)?GpR";
      F[16] = "uP\n\u0007g<iJ\b[}(yICJy \u007fL\u0019\u0007t9s\f\u000bLt=oP\b\u0007}<~\f%\\q\fvG\u0000L{=>q\u0003He\u0019uK\u0003]";
      F[17] = ";\u0019*\u001cO\u0005'\u0003(@U\u00117\u0000cQR\u00021E+W\\\u0004!\u0019(\u001ct61\n9GO\u0015\u0017\u0004#TT\u0017!\u0019,PQ\u0015";
      F[18] = "+s_\u001c\u0016@7i]@\fT'j\u0016Q\u000bG!/KW\u0010A-o_\u001c7P0uQ\\\u0003";
      F[19] = "Y}\r2s\u001eEg\u000fni\nUdD\u007fm\u0002Sa\u001e2`\u001b_!\fy`\u001fC}\u000f2b\u0004[b\u000breEW}\r2C\u0007Yl\u0001Nd\rS}\u000frb\u000e";
      F[20] = "\n\u0011";
      F[21] = "MQy,}\u000fSYcc\u001a\u000eBBn9<\b";
      F[22] = "O\u0018\u001fC\u00173D\u0017\u000e\fv=O\u001c\nV";
      F[23] = ")^<+p)%V=`9!9^?+]5%_\u0010we'3";
      F[24] = "R?q\u0016AW^7p]\b_B?r\u0016lK^>SZL]R$";
      F[25] = "\u001dL-{mt\u0001V/'w`\u0011Ud6ps\u0017\u0010):rl\u0013P.{\\n\u001fS+;{T\u0006W&&";
      F[26] = "Z?";
      F[27] = "VlDA\u007f\u001cJvF\u001de\bZu\r\fa\u0000\\pWAl\u0019P0P\u0016~\u001d\\s\r&E\u001c]SB\u0001l\u000e\\l";
      F[28] = "\u001a8S,\u001e4\u0006\"Qp\u0004 \u0016!\u001aa\u0000(\u0010$@,\r1\u001cdRg\r5\u00008Q,\u00044\u0011d}J\u0019%0&Qo\t/\u0001";
      F[29] = "e\fV?3Ny\u0016Tc)Zi\u0015\u001fr-Ro\u0010E? KcPCt/_o\f\u001fC$Un\u001bCR.U~\u001bIe";
      F[30] = "ym/\u0016\nOge5YhS`x";
      F[31] = "h]$t`,cR5;\u00005o^7g";
      F[32] = "e\fFU@\u0005n\u0003W\u001a*\u0006z\u000f\\Q";
      F[33] = "Y\u000b%4#4R\u00044{O7\\\u000664c";
      F[34] = "\u0005\u0006:)m>\u0019\u001c8uw*\t\u001fsdp9\u000fZ1hx,\u0003\u001a:)V\u0007\u0005\u0013";
      F[35] = "?\n\u0017xJfJ*\u001cw[)+$\u0017|_s_";
      F[36] = "f/Z\u000b~Uz5XWdAj6\u0013FcRlsQJkG`3Z\u000bElf:Z@~";
      F[37] = "CT\u001cbQ\"_N\u001e>K6OMU/O>IH\u000fbB'E\b\u0019%M3\u0002o9%M3aG\u0015-D2^";
      F[38] = "|\"3Y%s`81\u0005?gp;z\u00148tv~6\u001e9b=\u0019\u0016\u001e9br28\u0012";
      F[39] = "@W\u0014z1t5w\u001fu ;Ty\u0014~$a ";
      F[40] = ":PKhbp&JI4xd6I\u0002%|l0LXhqu<\f_?cq0O\u0002\u0000\u007fk!Q";
      F[41] = "\u001cF\t|\u0014@\u0000\\\u000b \u000eT\u0010_@1\n\\\u0016Z\u001a|\u0007E\u001a\u001a\u001c7\bQ\u0016F@4\t[\u0007\u001a'\u0014\t[\u0007f\u000b<\u0002P\u0001Q\u001c";
      F[42] = "\u0013'\u000f\u0000\u001cp\u0001#\u0001\u0007#7\u00063\u0005\u001c_ \u0011\\\u001d\u001aS \u0005,Y\u0005_&km\u0007VI=\fl\r\u0016\u0013M";
      F[43] = "\u0015\f\u0000S\r;\u0014Z\u0000U`;\u0019\u0002\u0005B'+pZ\u001e\u0012\\}I\u0005\u0007\u0010[E\u0015\f\u0000S\r;\u0014Z\u0000U`";
      F[44] = "o\u001b\u000fH*&2J\u0016\u0016Mt8[/U!^<A\u0006G aUEVA*b>^\u000fK4\u001b";
      F[45] = "\u00145Q_\t2\b6\u0010/ȯ\u0002\u0017l\u0004A\u0010o\f.^Oh3\u0015`\u0005_\u000f2\u001f _/";
      F[46] = "*)ph\u00150k`/u~\u001c\\\u0001\u001dT3\u000eGY{`D8p):)\u001b%";
      F[47] = "O+6\u0000{}K/1?v|J\u000b)}bvP\u00058]tzJB2\u0007)uI:k\\ct6";
      F[48] = "\u0016];;l(\n^zKau\u000fT\u007f*d|\u0015KhKtq\u0010\u0006g'pu\u00179<.2&\u0012G|(4tt";
      F[49] = "\u0011{[8\u000eYL*Bfi\u000bF;g8\u0004\u0001F\u0002R>\u0000\u000bF=;cQ^\u001a!Fb\u0016\u0005PG";
      F[50] = "\u0005\u0017,\u0011\u0016\b\u0019\u0014maʜ8Z\u0011s\n\u001e\u0000Y\u0013s\f";
      F[51] = "6\u0015Y\u000f.v*\u0016\u0018\u007f.=\b\u0016\b\u0010++8q^\u001apx2\u000f\u001e\u001cv*T";
      F[52] = "\u001a\f1B\u000e\u0014A\u0016qBnR\u0019\u00020U)Bp[/Y\u0005EHX-Y\u0003,\u001a\f1B\u000e\u0014A\u0016qBn";
      F[53] = "\bT\u000fP\u0019aQ\u000fEQfp\u0004\u0000gN\u0001a\u0005\u0016CEf$\n\rT]^'\b\rR4\u0003!\u000b\u0002PU\u001fs\n\u000e?\u0005\u0005(\u0002\u001cX\u0004\u000fhXl";
      F[54] = "\u001c+a~Y|\u0001z1.<`\u0013uq~{pz(i,\u0002x\u0004ho*P\u001e\u001c+a~Y|\u0001z1.<";
      F[55] = "8\u0007)lJq$\u0004h\u001c@(>\bjxB=7*s}D'?\u000eq`+#>]g}\u001b?=\u001c\u0017-[{\"\bgl\u0012$?c";
      F[56] = "9BsqwR%A2\u0001ΪbfD,j\u007fZeF,l";
      F[57] = "\bj'\f\fD\u00133-\u0012u@\u0007/\u0015\u0000\u001cK\u0007Sr\rH\u0013Rj-\u0014J\u0014j";
      F[58] = "M\u000b}-EbLVx9*<-[}(Ay\u0015X\u007f(G\u0010\u0010\u0004~\"C(\u0013\u0006~$*";
      F[59] = "@K#h_\"DO$W\\5{Y 1z$[O,+=w\\\u001dy1C7Z\u001b+W";
      F[60] = "6\u000b/5m&oPe4\u00127:_G+u&;Ic \u0012c4Rt8*`6RrQ/<7Xvi,>7^\u001f`qo<Cxa{/f3";
      F[61] = "4\r&lB.7\u000f&j+jn+ xFlB\u0006<j++k\u000e,n\u0013(i\u000e*\u0007";
      F[62] = "AA\"\r\u0007}]Bc}ăM\u001fC!A^t@Z#F";
      F[63] = "x\u0007\u0006{<\by@]1Z\u001a.C|765*YP.7\u000fC\u0003\u0006w'\u0016.ZF 9u";
      F[64] = "POqM\u0013nSMqKz8\nWuO\u0006VPOqM\u0013nSMqKz,\tW/\\\u0016gSLy&G4\fFy\u001eD6\f@\u0010";
      F[65] = "u.?Egtq*8zdcN<<\u001cCeh#[C`'2!%\u0003f!`G";
      F[66] = "T^\t\u001ek(H]HnǷ\u0018UE\u000e\u00110}VYF\u000f";
      F[67] = "\u001d\u0017|q24\u0001\u0014=\u0001<i\u0003(>h)x.s~gn8GJ!~l?\u007f";
      F[68] = "C`.\\[/\u0002)qA0\u00035HCo}\u0019.]N$\u0001/Hh\u007fT@f\u0017u";
      F[69] = "\u0003,ukPXNn#t(K^\"\u0014mA@^2\u000fkIKS\"O:N\u0019\u000ffveW\u001b\b^";
      F[70] = "6\u0001x_)qdPcMBj7@hG&p(W\tW+ueXeS/rZ";
      F[71] = ";_~d\u007fnz\u0016!y\u0014ssR-xo\u001edT}swn3R&`\u0014'o\u0010zzjgi\u0016(\u001c";
      F[72] = "\u0001zwX*\u0010\u0004|n\u0018RG\u00021l&<ZV.sVk\\\r=\u0010";
      F[73] = "6;\u0002;d\u0003`z\u0001%\u0015\u001f%k\u0014<i\u0019#\u0006\u0000nr\u0000!7\u0005hk@Y";
      F[74] = "?A!l1\u001e#B`\u001c?C!t\u001f 6\u0013a\u001d&\u007f/\u0011f%";
      F[75] = "h7#$\u001a\u0017t4bT\u001cAG5t>\u001fJ\nb~e\u0011Wmct%K'";
      F[76] = "\u00121[\u0007W*\u000e2\u001awYw\f\u001c\u0001\u0016Y|\u00158\u0003\u000b6+\u0000o\u001d\u001cFjI0\u0000w";
      F[77] = "E}Zn<e@{C.D4B={}4(+\u007fX/z2U?^)(T";
      F[78] = "'A~\u00107\u001cj\u0003(\u000fO\u000fzO\u001f\u0016&\u0004z_\u001b\u001c#\u001cw3x\u001br\\/\n'\u0002p[\u0017";
      F[79] = "\u0004-m=gC\u0018.,Mi\u001e\u001a\r4\"i\u001e\u001cI+,cH\u001ev(4b\u0003f";
      F[80] = "H\u0013[@{F\tZ\u0004]\u0010|>?=\u007fUa=./d\u0010\u0007\tY\u0019S`F@\u0006\u0004";
      F[81] = "\tW>b\u00074\u0017W,=jh\u0015P))j8\rK%:R;\u000fK#S\u0010a\u0015\u00154?[;\u000eCNb\t4\u0005Z)c\u0003t_*";
      F[82] = "ss%Oy\u001b(ieO\u0019Dcu8SpG\u0019'!\tsGb`\"M{#";
      F[83] = "es\u000bt\u0014SypJ\u0004\u000e\u000e}v\\`\u0014\u0011j\u0017Lm\u0011\\e{Hi\u0016c";
      F[84] = "(I|W\u0013+4J='\tv6q%H\u001d\u007f'AB\u001e\u0017$tK<^\u0011\"&-sDCq:JrN\u0003+J";
      F[85] = "%RV*\u0007@9Q\u0017Z\u001d\u001d;ghf\u0000M{\u000eQ9\u0019O|6Y9W\u001a7QX3\u0017@G";
      F[86] = ":*xnJ\u001f&)9\u001ePB$\u0002+e@U96:\u007fLIXs$\u007f@F`p&\u007fF/i-wt[Hh'7.+";
      F[87] = "^b\u0013e\u001e\u0018\u00079Yda\u000fS&#<\u0003\u0001U3\u001b?\u0001\u0001SZZh\u0005_\\6^l\u0002`";
      F[88] = "#O\u0005v\u0016\tb\u0006Zk}%UghT<6Rc??\rCjTO~D\u001cw";
      F[89] = ".k\u0014C0Cxv\u001c\u0012SX~p\u0016\u001b?j/1NFS\u0003k0\u001c\u0018(Dht\u0014|";
      F[90] = "s\bFu\u0019Io\u000b\u0007\u0005\u0003\u0019v\u0011\u001ci%\u0001}\u0005\u0004h1\u001dp\u0003\u001e`\u0015\u001fmlA`GGw\u0012\u0001fA\u0015\u0011";
      F[91] = "\u0004\u001bPY-\u0001ER\u000fDF\u0017\\\u000e\u0007!{\u0013T\u0000\u0003\u0019x\u0011T\u0006j";
      F[92] = "\u00048@\f&rYiYRA!Yb\\\u0017A5DjF\u0005'*\u000eoIl";
      F[93] = "Y\u0013J\btnE\u0010\u000bx|:Z\u0018\u0012\u001dx8GwE\b/&P\u0007\u0004Ap;";
      F[94] = "|ITK4\u0018`J\u0015;.Eb}j\u00073\u0015\"\u0015SX*\u0017%-[XdBnJZR$\u0018\u001e";
      F[95] = "BG\u0013\u001e m\u0010@G\u001a\\&L\u0019\u001b\u0010&\u0017F\u0019\u000b\u0010: !\u001c\u001a\u001bl?\u001b\u0006\u000b\u001a\"\\\u001d\u0019JAdeB\u0000HF\\`GBKEe?^@L}m?\u0010\u0015\u0007\u001al5POw";
      F[96] = "@{RT-\f\u001d*K\nJ^\u0017;xU,]?.T]%\\\u0000GJO!VEzXK/Qz";
      F[97] = "\u000bi:(l5](96\u001d!\b8V?t,[6:;p+de5ww8\u0003d?7-H";
      F[98] = "ZC\u0015~7UE\t\u0010q^\\ME;e2}G_\u0007B3ULT\u0001u$3[IJ~>A\u001d\u0003\u0001r^";
      F[99] = "\u0017\u0002\u00045x\u000fA\u001f\fd\u001b\u0014G\u0019\u0006mw&\u0016YV4\u001bORY\fn`\bQ\u001d\u0004\n";
      F[100] = "\u000b\u0017\u007f]]m\u0017\u0014>-G;\u0000\u000b\u0019J];\u0015s+G@'\tKp]\u0000'";
      F[101] = "\u001f\"y`m6Bs`>\n`_sp|gOBqvmp\u000b\u0018|xkc3\u001b~xm\nsD{\"x5p\\zi\u0000";
      F[102] = "\u001e\u0019ff)n\u0002\u001a'\u0016)%0\u00071y'?\u001a\u0012X/-aB\u001b&o+g\u0010}";
      F[103] = "E\u000f\u0012w'\u0002Y\fS\u0007ę2FVGi>_]\u0014\u001dgF";
      F[104] = "H]>~k-T^\u007f\u000eepV\u007fikg\u001d\u0017[aec%\u0014Yac\n";
      F[105] = "&@?1`Pg\t`,\u000b^~Tx$LN\u0017\rg(`I/\u000ee(f &@?1`Pg\t`,\u000b";
      F[106] = "v\u0017g|$I/L-}[XzCW%9P}Fo&;P{/.q?\u000etC*u81'Lfr+V&F&([";
      F[107] = "$$ol\u0014\u0012'8'r.\u0016;6,zR\u0010=[8(I\t?j=.PIG";
      F[108] = "h,N\u000b\u001a\u00021l\u0019\u0015y\u000e/[\u0017\u001b\u001c\u00022j3\u0011\u0007\u0002.{\u001fv\u001b\u000bjf\u0012F\u0007\b+\u0016O\u0010DSl/\u0010\tFTT*\u0015KEWmu\fIBomsLH\u001f\u0011-uJ\u001ay";
      F[109] = "Ur=h\u001d\u0005Iq|\u0018\u0017RMlns\u0000mPmbd\u001dRQ\u00162hFM\\fs!\u0019P7's\"\u0004^Gf:}\u00195\u0006u2r\fR\u0007\u007fr(|";
      F[110] = "<^;\rD\u0003 ]z}^^\"ay\u0014_O\u000f:9\u001b\u0018\u000ff\u0003f\u0002\u001a\b^\u000bfLOC9\nl\f\u00153";
      F[111] = "|QR:(\u007f`R\u0013J-(qZ\u00010I7\u007fPW2v4gQ\u001c";
      F[112] = "\nH$n*@\u000eL#Q'A\u000fh;\u00133K\u0015h:+!]sN}=&]\u000e\u0018<>8,";
      F[113] = "\u001a5~*\u0000YM}y?<\u0001I;d4P3\u001e}:c\u0007d\u0019 fl_\u001aO=n=<";
      F[114] = "A]\u0019\u0005mD\u0013\f\u0002\u0017\u0006H@\u001d\u0005\u000egMI\u0007\u001a\u0019\u0006]D\u0002W\u0016jY@\u0005hMc\u001b\u0013\u0000\u0016\re\u001dAf";
      F[115] = "|B\u000fG ,`AN7҉\u001c'C\u000e\t'bgE\b[";
      F[116] = "(\u0011#SBiiX|N)S^=EllNC Vku\u0019(\u0011#SBiiX|N";
      F[117] = "E;^d?lY8\u001f\u0014ύ\\\u001b9](feD _/";
      F[118] = "\u007f#SUvL$9\u0013U\u0016\u0012|,B/+\u0016t\"F\u0017(\u0014t$/";
      F[119] = "\u000f\u0003g\u0007\u0006\u001a\u000b\u0007`8\u000b\u001b\n#xt\u0003\u000b\u001c\u000en8X\u0010KV;\u0001\u0007\tIQ\u0003";
      F[120] = "gG;}V\u0005cC<B[\u0004bg$\u0019H\u0013\u007fH0B\t\u000b\u007fE6z\n\t\u007fC_";
      F[121] = "1'\u0004{Y\u000e2%\u0004}0[u8\ftKwc#\u0002j]}e>\b\u0010\rTm.\f(\u000eVm(e)U\t2#\u001biS\u000f`E";
      F[122] = "1=|J\u007f\b'l.\u0003F\u001e7~N\u001f:\r;dzr{\u0013;i|Jx\u0011;o\u0015\u001e}\u0000+iuL,\u001b9\u0002";
      F[123] = "H\u001e\u0000^\u00078OM\u0017Ez+$J\u000bZ\u0011n\u001cI\tZ\u0017\u0007\u0019\u0015\bP\u0013?\u001a\u0017\bVz";
      F[124] = "Yl\u0000-\u0001*\u000b=\u001b?j1U0\f8\u0006\u0011X-\u00105\u000e+G:qe\u000fu\u000b1\u000f%\tsYWH9UtS)\b?S&5";
      F[125] = "*GWMb3)[\u001fSX72u\u000bJ$'I\u0001\u000b\rf07A\r\u000b4V";
      F[126] = ">G\u0019([5\"DXXUh x[1@y\f#\u001b>\u00079d\u001aD'\u0005>\\";
      F[127] = "!\u001d>16^=\u001e\u007fA0\b\u000f\u0018{(=\n.y1\"f\u00043\u001e0(&^C";
      F[128] = "\u0006\u0012oC~`G[0^\u0015wM\u000e4]|t7\\-\u0007\u007ftL\u001b.Cw\u0010";
      F[129] = "~!#\u001d\u0005Ib\"bm\u0018\u001es*y\u0000dH\u007ftw\u001d\u0003Iu4-m";
      F[130] = "&u\u0000)\u0012?:vAY\u001a\u000f-m[5\u0013v9|W8sf8tR9\nr)x_Y";
      F[131] = "h\u0010wC.9t\u001363Ģ\t7\u0016(X&14\u0014(^";
      F[132] = "NM<-{@RN}]q\u0019HB\u007f9s\fA`f<u\u0016IDd!\u001aLJ\u0014>e#\u0013S\u00169]&\u0016\u0011\u0015:dy\u000f\u0013\u0012\u0002ljJTBr-#\u0015I)";
      F[133] = "\u001d\u0018#fC~\u0001\u001bb\u0016M#\u0003,\u001d*DsCD$u]qD|";
      F[134] = "amu\u0004/N86?\u0005PVh.E]2Wj<}^0WlU|\u0005o\bg+<\u0003iZ\u0001";
      F[135] = "\u0018\u0019)\u007f\u0002,\u0004\u001ah\u000f\u0018q\u0006&kf\u0019`*}+i^ BDtp\\'zLt>\tl\u001dM~~S\u001c";
      F[136] = "\rMP#\u001cs\tIW\u001c\u0011r\bmOV\u0019x\u0010I]z~&\u0011\u001b\nz\u0000f\u0017\u001dX\u001c";
      F[137] = "\u0012\u000e\u001cS@DD\u0007\u0014\u0013!\u001bIgF\u001d[\u0007\u001eZ\u0011U\\\u0012";
      F[138] = "!P06s\u0010=SqF~Z*[a'tOC\rky,F=Mm\u007f~";
      F[139] = "]D\u00117[I\u0004\u001f[6$XQ\u0010y)CIP\u0006]\"$\f_\u001dJ:\u001c\u000f]\u001dLSB\u000bP\u0011D1_Z\u0000A!bG\u0000W\fFcM@\r|";
   }

   private static Class L(long var0, long var2) {
      Class var5 = null;
      int var4 = K(var0, var2);
      Object var6 = F[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(G[var4]);
            F[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field s(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field t(Class var0, String var1, Class var2) {
      Field var3 = s(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = t(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field M(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = F[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = G[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = L(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = s(var12, var10, var11);
            if (var13 != null) {
               F[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = t(var14[var15], var10, var11);
                  if (var13 != null) {
                     F[var4] = var13;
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
               var12 = L(1602504884953577L, 0L);
            }
         }
      }
   }

   private static Method s(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method t(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = s(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = t(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method N(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = F[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = G[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = L(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = s(var23, var10, var15, var13, var14);
            if (var26 != null) {
               F[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = L(1602504884953577L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = t(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     F[var4] = var19;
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
               var23 = L(1602504884953577L, 0L);
            }
         }
      }
   }

   private static MethodHandle j(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'F' && var8 != 232 && var8 != 'm' && var8 != 225) {
            var11 = N(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = M(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'F') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'm') {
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

   private static Object j(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = j(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite o(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("j".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/hud/HudElement" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
