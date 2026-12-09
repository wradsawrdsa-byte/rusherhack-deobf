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
import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.feature.hud.HudElement.Alignment;
import org.rusherhack.client.api.feature.hud.HudElement.SnapPoint;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.impl.yd;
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
   public SnapPoint snapPoint;
   private final String δ;
   private double ŭ;
   public Alignment alignment;
   private final List<Setting<?>> ǵ;
   private String ť;
   private String ˣ;
   public boolean dragging;
   private static int[] Ѓ;
   private static final long a = yd.a(8331818771956683457L, -3257936806025677132L, MethodHandles.lookup().lookupClass()).a(10967642791526L);
   private static final String[] j;
   private static final String[] k;
   private static final Map l = new HashMap(13);
   private static final Object[] F = new Object[140];
   private static final String[] G = new String[140];

   public IFontRenderer getFontRenderer() {
      long var1 = a ^ 74452216715360L;
      return o<"$">(o<"Z">(-5943218625981871271L, var1), -5941678718261706452L, var1);
   }

   public void setStartX(double var1) {
      long var3 = a ^ 11288934378106L;

      HudElement var10000;
      label41: {
         try {
            switch (o<"$">(o<"$">(this, -2334260086099300420L, var3), -2330602849069662158L, var3)) {
               case 0:
               case 1:
               case 3:
                  var10000 = this;
                  break label41;
               case 2:
               case 4:
                  break;
               default:
                  return;
            }
         } catch (MatchException var6) {
            throw o<"Z">(var6, -2330466829361570789L, var3);
         }

         o<"$">(this, var1 + o<"$">(this, -2334108598297189868L, var3), -2332975063655619661L, var3);
         return;
      }

      try {
         while (false) {
         }

         o<"$">(var10000, var1, -2332975063655619661L, var3);
      } catch (MatchException var5) {
         throw o<"Z">(var5, -2330466829361570789L, var3);
      }
   }

   public void setStartY(double var1) {
      long var3 = a ^ 33259084336156L;

      HudElement var10000;
      label41: {
         try {
            switch (o<"$">(o<"$">(this, -433156272025925158L, var3), -446386923109046700L, var3)) {
               case 0:
               case 1:
               case 2:
                  var10000 = this;
                  break label41;
               case 3:
               case 4:
                  break;
               default:
                  return;
            }
         } catch (MatchException var6) {
            throw o<"Z">(var6, -446260159693014403L, var3);
         }

         o<"$">(this, var1 + o<"$">(this, -432550187212188278L, var3), -433658570884516880L, var3);
         return;
      }

      try {
         while (false) {
         }

         o<"$">(var10000, var1, -433658570884516880L, var3);
      } catch (MatchException var5) {
         throw o<"Z">(var5, -446260159693014403L, var3);
      }
   }

   public void setDescription(String var1) {
      long var2 = a ^ 63198869514282L;
      String var4 = var1;
      HudElement var5 = this;
      o<"è">(var5, var4, 6771440095244213730L, var2);
   }

   public boolean reset() {
      long var1 = a ^ 26501706245745L;
      HudElement var3 = this;
      boolean var4 = var3.reset();
      o<"$">(var3, 100.0, -3196724261099630291L, var1);
      o<"$">(var3, 100.0, -3199636820226715957L, var1);
      return var4;
   }

   public double getStartX() {
      long var1 = a ^ 56288756820115L;
      HudElement var10000 = this;
      double var3 = o<"$">(this, 6719489958890571180L, var1);

      label39: {
         try {
            switch (o<"$">(o<"$">(var10000, 6733501174036245845L, var1), 6719705425379721947L, var1)) {
               case 0:
               case 1:
               case 3:
                  var6 = var3;
                  break label39;
               case 2:
               case 4:
                  break;
               default:
                  return var3;
            }
         } catch (MatchException var5) {
            throw o<"Z">(var5, 6719860690353659634L, var1);
         }

         var3 -= o<"$">(this, 6733635627985215741L, var1);
         return var3;
      }

      while (false) {
      }

      return var6 + 0.0;
   }

   public String getName() {
      long var1 = a ^ 2138177677531L;
      return o<"F">(this, -7122656537116052171L, var1);
   }

   public HudElement(String var1) {
      long var2 = a ^ 8576994831970L;
      String var4 = var1;
      HudElement var5 = this;
      int var10008 = 5 >> 3;
      int var10016 = 3 & 4;
      var5./* $VF: Unable to resugar constructor */<init>();
      boolean var10018 = true;
      o<"è">(var5, (var10016 != 0), 6596921403080726721L, var2);
      o<"è">(var5, "", 6606994325967362986L, var2);
      var5.ǵ = new ArrayList<>();
      o<"è">(var5, null, 6595824456586437505L, var2);
      o<"è">(var5, o<"m">(6601049360920421441L, var2), 6595334665730588927L, var2);
      boolean var10010 = true;
      o<"è">(var5, (var10008 != 0), 6607520807329892897L, var2);
      o<"è">(var5, 0.0, 6602137740005594722L, var2);
      o<"è">(var5, 0.0, 6597023354555608189L, var2);
      o<"è">(var5, var4, 6601318140833060571L, var2);
      var5.δ = var4;
      var5.logger = o<"Z">(o<"$">(var5, 6596117398212349486L, var2), 6595876759318682005L, var2);
      var5.setX(0.25);
      var5.setY(0.25);
      o<"$">(o<"Z">(6595538599197470195L, var2), var5, 6600798768769023859L, var2);
   }

   public static Alignment calculateAlignment(HudElement param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 003: ldc2_w 131678046333313
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -7175767679688892266
      // 00b: lload 1
      // 00c: invokedynamic Z (JJ)[I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: aload 3
      // 014: ifnonnull 0c6
      // 017: ldc2_w -7175813740951182238
      // 01a: lload 1
      // 01b: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 020: ifnull 0c5
      // 023: goto 030
      // 026: ldc2_w -7182122915157778464
      // 029: lload 1
      // 02a: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: athrow
      // 030: aload 0
      // 031: ldc2_w -7175813740951182238
      // 034: lload 1
      // 035: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03a: ldc2_w -7176532135863139144
      // 03d: lload 1
      // 03e: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: tableswitch 43 0 4 63 87 97 107 120
      // 064: ldc2_w -7182122915157778464
      // 067: lload 1
      // 068: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: athrow
      // 06e: new java/lang/MatchException
      // 071: dup
      // 072: aconst_null
      // 073: dup
      // 074: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 077: athrow
      // 078: ldc2_w -7182122915157778464
      // 07b: lload 1
      // 07c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: athrow
      // 082: ldc2_w -7171749975071857758
      // 085: lload 1
      // 086: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: bipush 0
      // 08c: ifne 0b8
      // 08f: areturn
      // 090: ldc2_w -7182122915157778464
      // 093: lload 1
      // 094: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: athrow
      // 09a: ldc2_w -7178074816107451649
      // 09d: lload 1
      // 09e: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a3: areturn
      // 0a4: ldc2_w -7177258009246478511
      // 0a7: lload 1
      // 0a8: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ad: areturn
      // 0ae: ldc2_w -7176694289448240996
      // 0b1: lload 1
      // 0b2: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b7: areturn
      // 0b8: goto 08b
      // 0bb: ldc2_w -7174712485124232157
      // 0be: lload 1
      // 0bf: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: areturn
      // 0c5: aload 0
      // 0c6: ldc2_w -7178126372681469929
      // 0c9: lload 1
      // 0ca: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: ldc2_w -7182953360349742232
      // 0d2: lload 1
      // 0d3: invokedynamic m (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w -7174466611443635625
      // 0db: lload 1
      // 0dc: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w -7177300362962292282
      // 0e4: lload 1
      // 0e5: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: i2d
      // 0eb: aload 3
      // 0ec: ifnonnull 138
      // 0ef: dcmpl
      // 0f0: ifle 115
      // 0f3: goto 100
      // 0f6: ldc2_w -7182122915157778464
      // 0f9: lload 1
      // 0fa: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: athrow
      // 100: aload 0
      // 101: ldc2_w -7177570257720654052
      // 104: lload 1
      // 105: invokedynamic F (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: areturn
      // 10b: ldc2_w -7182122915157778464
      // 10e: lload 1
      // 10f: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 114: athrow
      // 115: aload 0
      // 116: ldc2_w -7182633963212651330
      // 119: lload 1
      // 11a: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: aload 0
      // 120: ldc2_w -7177741498095169478
      // 123: lload 1
      // 124: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: aload 0
      // 12a: ldc2_w -7178126372681469929
      // 12d: lload 1
      // 12e: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: ldc2_w 2.0
      // 136: ddiv
      // 137: dadd
      // 138: ldc2_w -7182589025951778723
      // 13b: lload 1
      // 13c: invokedynamic Z (DDJJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: areturn
      // try (8 -> 15): 16 java/lang/MatchException
      // try (11 -> 28): 28 java/lang/MatchException
      // try (20 -> 38): 38 java/lang/MatchException
      // try (45 -> 48): 48 java/lang/MatchException
      // try (70 -> 87): 88 java/lang/MatchException
      // try (85 -> 97): 97 java/lang/MatchException
   }

   public void setToggled(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 03: ldc2_w 16859504372266
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 6900066342016377661
      // 0b: lload 2
      // 0c: invokedynamic Z (JJ)[I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w 6900906104007580809
      // 1b: lload 2
      // 1c: invokedynamic F (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: aload 4
      // 23: ifnonnull 43
      // 26: iload 0
      // 27: if_icmpne 42
      // 2a: goto 37
      // 2d: ldc2_w 6915419980112206923
      // 30: lload 2
      // 31: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36: athrow
      // 37: return
      // 38: ldc2_w 6915419980112206923
      // 3b: lload 2
      // 3c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: iload 0
      // 43: ifeq 5b
      // 46: aload 1
      // 47: ldc2_w 6902556701492153530
      // 4a: lload 2
      // 4b: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50: return
      // 51: ldc2_w 6915419980112206923
      // 54: lload 2
      // 55: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a: athrow
      // 5b: aload 1
      // 5c: ldc2_w 6901765490680287993
      // 5f: lload 2
      // 60: invokedynamic $ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 65: return
      // 66: astore 0
      // 67: aload 1
      // 68: ldc2_w 6902848315137737074
      // 6b: lload 2
      // 6c: invokedynamic $ (Ljava/lang/Object;JJ)Lorg/rusherhack/core/logging/ILogger; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: sipush 30584
      // 74: ldc2_w 7187534709039042088
      // 77: lload 2
      // 78: lxor
      // 79: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: ldc2_w 6901480748674894098
      // 81: lload 2
      // 82: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: bipush 2
      // 88: bipush 1
      // 89: dup
      // 8a: pop2
      // 8b: anewarray 350
      // 8e: bipush 1
      // 8f: dup
      // 90: pop2
      // 91: dup
      // 92: bipush 2
      // 93: bipush 5
      // 94: iand
      // 95: bipush 1
      // 96: dup
      // 97: pop2
      // 98: aload 1
      // 99: ldc2_w 6900100990503389798
      // 9c: lload 2
      // 9d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: aastore
      // a3: dup
      // a4: bipush 4
      // a5: bipush 5
      // a6: ixor
      // a7: dup
      // a8: dup
      // a9: pop2
      // aa: aload 0
      // ab: aastore
      // ac: ldc2_w 6902963506291091395
      // af: lload 2
      // b0: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: return
      // try (31 -> 37): 37 java/lang/Throwable
      // try (18 -> 26): 26 java/lang/Throwable
      // try (12 -> 20): 21 java/lang/Throwable
      // try (30 -> 41): 46 java/lang/Throwable
      // try (41 -> 45): 46 java/lang/Throwable
   }

   public boolean mouseClicked(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 03: ldc2_w 114969092582547
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2776308630542391932
      // 0c: lload 6
      // 0e: invokedynamic Z (JJ)[I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: iload 0
      // 1c: aload 8
      // 1e: ifnonnull 99
      // 21: ifne 95
      // 24: goto 32
      // 27: ldc2_w -2791697337061041422
      // 2a: lload 6
      // 2c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31: athrow
      // 32: bipush 2
      // 33: bipush 3
      // 34: ixor
      // 35: aconst_null
      // 36: aload 5
      // 38: dup_x1
      // 39: bipush 2
      // 3a: bipush 3
      // 3b: ixor
      // 3c: dload 3
      // 3d: aload 5
      // 3f: dup_x2
      // 40: dload 1
      // 41: aload 5
      // 43: ldc2_w -2774514096069720202
      // 46: lload 6
      // 48: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: dsub
      // 4e: ldc2_w -2779022133992532845
      // 51: lload 6
      // 53: invokedynamic è (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 58: aload 5
      // 5a: ldc2_w -2778275178374474456
      // 5d: lload 6
      // 5f: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 64: dsub
      // 65: ldc2_w -2775278856722403700
      // 68: lload 6
      // 6a: invokedynamic è (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: bipush 1
      // 70: dup
      // 71: pop2
      // 72: ldc2_w -2791160337138710320
      // 75: lload 6
      // 77: invokedynamic è (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: ldc2_w -2776332585868091024
      // 7f: lload 6
      // 81: invokedynamic è (Ljava/lang/Object;Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: bipush 1
      // 87: dup
      // 88: pop2
      // 89: ireturn
      // 8a: ldc2_w -2791697337061041422
      // 8d: lload 6
      // 8f: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 94: athrow
      // 95: bipush 0
      // 96: bipush 1
      // 97: dup
      // 98: pop2
      // 99: ireturn
      // try (12 -> 16): 17 java/lang/MatchException
      // try (15 -> 63): 63 java/lang/MatchException
   }

   public void onKeybindEvent() {
      long var1 = a ^ 134503462334270L;
      o<"$">(this, 6551615647975988318L, var1);
   }

   public static Alignment calculateAlignment(double param0, double param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 003: ldc2_w 103822519420122
      // 006: lxor
      // 007: lstore 4
      // 009: ldc2_w 8156481818793921997
      // 00c: lload 4
      // 00e: invokedynamic Z (JJ)[I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: ldc2_w 8145371625968719411
      // 016: lload 4
      // 018: invokedynamic m (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 01d: ldc2_w 8157150388186679052
      // 020: lload 4
      // 022: invokedynamic $ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: astore 7
      // 029: astore 6
      // 02b: dload 0
      // 02c: aload 7
      // 02e: ldc2_w 8156191021284659716
      // 031: lload 4
      // 033: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 038: i2f
      // 039: fconst_2
      // 03a: fdiv
      // 03b: f2d
      // 03c: dcmpg
      // 03d: aload 6
      // 03f: ifnonnull 068
      // 042: ifge 067
      // 045: goto 053
      // 048: ldc2_w 8144989644096615099
      // 04b: lload 4
      // 04d: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: athrow
      // 053: bipush 3
      // 054: bipush 1
      // 055: ishr
      // 056: dup
      // 057: dup
      // 058: pop2
      // 059: goto 06b
      // 05c: ldc2_w 8144989644096615099
      // 05f: lload 4
      // 061: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 066: athrow
      // 067: bipush 0
      // 068: bipush 1
      // 069: dup
      // 06a: pop2
      // 06b: istore 1
      // 06c: dload 2
      // 06d: aload 7
      // 06f: ldc2_w 8160015613227916445
      // 072: lload 4
      // 074: invokedynamic $ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: i2f
      // 07a: fconst_2
      // 07b: fdiv
      // 07c: f2d
      // 07d: dcmpg
      // 07e: aload 6
      // 080: ifnonnull 0a9
      // 083: ifgt 0a8
      // 086: goto 094
      // 089: ldc2_w 8144989644096615099
      // 08c: lload 4
      // 08e: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 093: athrow
      // 094: bipush 4
      // 095: bipush 5
      // 096: ixor
      // 097: dup
      // 098: dup
      // 099: pop2
      // 09a: goto 0ac
      // 09d: ldc2_w 8144989644096615099
      // 0a0: lload 4
      // 0a2: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: athrow
      // 0a8: bipush 0
      // 0a9: bipush 1
      // 0aa: dup
      // 0ab: pop2
      // 0ac: istore 7
      // 0ae: iload 1
      // 0af: aload 6
      // 0b1: ifnonnull 102
      // 0b4: ifeq 101
      // 0b7: goto 0c5
      // 0ba: ldc2_w 8144989644096615099
      // 0bd: lload 4
      // 0bf: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: athrow
      // 0c5: iload 7
      // 0c7: aload 6
      // 0c9: ifnonnull 102
      // 0cc: goto 0da
      // 0cf: ldc2_w 8144989644096615099
      // 0d2: lload 4
      // 0d4: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d9: athrow
      // 0da: ifeq 101
      // 0dd: goto 0eb
      // 0e0: ldc2_w 8144989644096615099
      // 0e3: lload 4
      // 0e5: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: athrow
      // 0eb: ldc2_w 8152635498421161721
      // 0ee: lload 4
      // 0f0: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: areturn
      // 0f6: ldc2_w 8144989644096615099
      // 0f9: lload 4
      // 0fb: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 100: athrow
      // 101: iload 1
      // 102: aload 6
      // 104: ifnonnull 130
      // 107: ifeq 12e
      // 10a: goto 118
      // 10d: ldc2_w 8144989644096615099
      // 110: lload 4
      // 112: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: ldc2_w 8159514543090963911
      // 11b: lload 4
      // 11d: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: areturn
      // 123: ldc2_w 8144989644096615099
      // 126: lload 4
      // 128: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: athrow
      // 12e: iload 7
      // 130: ifeq 149
      // 133: ldc2_w 8160074412449047050
      // 136: lload 4
      // 138: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: areturn
      // 13e: ldc2_w 8144989644096615099
      // 141: lload 4
      // 143: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: athrow
      // 149: ldc2_w 8157536997227020664
      // 14c: lload 4
      // 14e: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: areturn
      // try (15 -> 28): 29 java/lang/MatchException
      // try (27 -> 40): 40 java/lang/MatchException
      // try (49 -> 62): 63 java/lang/MatchException
      // try (61 -> 74): 74 java/lang/MatchException
      // try (83 -> 87): 88 java/lang/MatchException
      // try (86 -> 95): 96 java/lang/MatchException
      // try (92 -> 101): 102 java/lang/MatchException
      // try (100 -> 110): 110 java/lang/MatchException
      // try (115 -> 118): 119 java/lang/MatchException
      // try (117 -> 127): 127 java/lang/MatchException
      // try (132 -> 137): 137 java/lang/MatchException
   }

   public String getReferenceKey() {
      long var1 = a ^ 125603542153527L;
      return a<"j">(13975, 916001123667713235L ^ var1) + super.getReferenceKey();
   }

   public JsonElement serialize() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // 025: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 03c: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: aload 0
      // 042: sipush 29746
      // 045: ldc2_w 3259112328642155993
      // 048: lload 1
      // 049: lxor
      // 04a: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 126: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 146: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 19f: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 244: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: ldc2_w -8689708538095202100
      // 24c: lload 1
      // 24d: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 252: aload 5
      // 254: ldc2_w -8686352535319970255
      // 257: lload 1
      // 258: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25d: aload 0
      // 25e: areturn
      // try (14 -> 91): 92 java/lang/MatchException
      // try (90 -> 100): 101 java/lang/MatchException
      // try (117 -> 136): 137 java/lang/MatchException
      // try (135 -> 145): 146 java/lang/MatchException
   }

   public SnapPoint getSnapPoint() {
      long var1 = a ^ 29561622937926L;
      return o<"F">(this, 8407391796821822629L, var1);
   }

   public boolean shouldUpdateAlignment() {
      int var10002 = 3 & 5;
      return true & true;
   }

   public boolean isListening() {
      long var1 = a ^ 4390565513442L;
      return o<"F">(this, -4824202774735503807L, var1);
   }

   public AbstractCommand createCommand() {
      return new ToggleableFeatureCommand(this);
   }

   public void onEnable() {
      long var1 = a ^ 800176109193L;
      int var10003 = 3 >> 1;
      o<"è">(this, (3 >> 1 != 0), -4366241595993833430L, var1);
   }

   public ILogger getLogger() {
      long var1 = a ^ 49239339989400L;
      return o<"F">(this, -3714935437144252364L, var1);
   }

   public boolean isDragging() {
      long var1 = a ^ 139715380035912L;
      return o<"F">(this, 8401704748998501643L, var1);
   }

   public Alignment getAlignment() {
      long var1 = a ^ 107826484248745L;
      return o<"F">(this, 3840497577409736244L, var1);
   }

   public void setX(double var1) {
      long var3 = a ^ 80662843988992L;
      HudElement var5 = this;
      class_1041 var6 = o<"$">(o<"m">(3012973466981961449L, var3), 3021372460110241750L, var3);
      var1 /= o<"$">(var6, 3020380109202606814L, var3);
      var5.setX(var1);
   }

   public boolean isToggled() {
      long var1 = a ^ 58445093183192L;
      return o<"F">(this, 3113900472787937403L, var1);
   }

   public String getDescription() {
      long var1 = a ^ 37530346415077L;
      return o<"F">(this, -3010683034421438931L, var1);
   }

   public double getStartY() {
      long var1 = a ^ 112734302128314L;
      HudElement var10000 = this;
      double var3 = o<"$">(this, -190580441954675741L, var1);

      label39: {
         try {
            switch (o<"$">(o<"$">(var10000, -190446280830775940L, var1), -186787496807062798L, var1)) {
               case 0:
               case 1:
               case 2:
                  var6 = var3;
                  break label39;
               case 3:
               case 4:
                  break;
               default:
                  return var3;
            }
         } catch (MatchException var5) {
            throw o<"Z">(var5, -186644261532942629L, var1);
         }

         var3 -= o<"$">(this, -191054083496324820L, var1);
         return var3;
      }

      while (false) {
      }

      return var6 + 0.0;
   }

   public String getDisplayName() {
      long var1 = a ^ 137987657059995L;
      return o<"F">(this, -331597947076544990L, var1);
   }

   public void setSnapPoint(SnapPoint var1) {
      long var2 = a ^ 104731517631532L;
      SnapPoint var4 = var1;
      HudElement var5 = this;
      o<"è">(var5, var4, 704615334832140751L, var2);
   }

   public String getBindReference() {
      long var1 = a ^ 49741093559642L;
      String var10000 = o<"Z">(a<"j">(7922, 1909300010211496150L ^ var1), -1682467294601773299L, var1);
      int var10003 = 5 >> 2;
      Object[] var10001 = new Object[5 >> 2];
      int var3 = 1;
      var3 = 3 >> 2;
      boolean var10005 = true;
      var10001[var3] = o<"$">(o<"$">(this, -1679219088436216554L, var1), -1682247608159042178L, var1);
      return o<"Z">(var10000, var10001, -1677562505776842457L, var1);
   }

   public boolean deserialize(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 003: ldc2_w 116752459936079
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 334551415074699352
      // 00b: lload 2
      // 00c: invokedynamic Z (JJ)[I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 338790498083971808
      // 01b: lload 2
      // 01c: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: aload 4
      // 023: ifnonnull 073
      // 026: ifeq 062
      // 029: goto 036
      // 02c: ldc2_w 332673392045475630
      // 02f: lload 2
      // 030: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 035: athrow
      // 036: aload 0
      // 037: aload 4
      // 039: ifnonnull 075
      // 03c: goto 049
      // 03f: ldc2_w 332673392045475630
      // 042: lload 2
      // 043: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: athrow
      // 049: ldc2_w 336959269522805785
      // 04c: lload 2
      // 04d: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 052: ifeq 074
      // 055: goto 062
      // 058: ldc2_w 332673392045475630
      // 05b: lload 2
      // 05c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: athrow
      // 062: bipush 0
      // 063: bipush 1
      // 064: dup
      // 065: pop2
      // 066: goto 073
      // 069: ldc2_w 332673392045475630
      // 06c: lload 2
      // 06d: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 072: athrow
      // 073: ireturn
      // 074: aload 0
      // 075: ldc2_w 339657506458047371
      // 078: lload 2
      // 079: invokedynamic $ (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: dup
      // 07f: astore 0
      // 080: sipush 19439
      // 083: ldc2_w 8190915973087619543
      // 086: lload 2
      // 087: lxor
      // 088: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08d: ldc2_w 334279392082825847
      // 090: lload 2
      // 091: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w 332368053399680122
      // 099: lload 2
      // 09a: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: aload 4
      // 0a1: ifnonnull 4d5
      // 0a4: ifeq 4d1
      // 0a7: goto 0b4
      // 0aa: ldc2_w 332673392045475630
      // 0ad: lload 2
      // 0ae: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: sipush 1703
      // 0b8: ldc2_w 3864886707956524183
      // 0bb: lload 2
      // 0bc: lxor
      // 0bd: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: ldc2_w 338873856290493208
      // 0c5: lload 2
      // 0c6: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cb: ldc2_w 335700470691452699
      // 0ce: lload 2
      // 0cf: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d4: ldc2_w 334233007329665865
      // 0d7: lload 2
      // 0d8: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dd: aload 1
      // 0de: ldc2_w 338709245591678113
      // 0e1: lload 2
      // 0e2: invokedynamic F (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w 334161758663580157
      // 0ea: lload 2
      // 0eb: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 4
      // 0f2: ifnonnull 4d5
      // 0f5: goto 102
      // 0f8: ldc2_w 332673392045475630
      // 0fb: lload 2
      // 0fc: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 101: athrow
      // 102: ifeq 4d1
      // 105: goto 112
      // 108: ldc2_w 332673392045475630
      // 10b: lload 2
      // 10c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: athrow
      // 112: aload 0
      // 113: sipush 13081
      // 116: ldc2_w 3339514072487924021
      // 119: lload 2
      // 11a: lxor
      // 11b: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 120: ldc2_w 334279392082825847
      // 123: lload 2
      // 124: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 129: ldc2_w 332368053399680122
      // 12c: lload 2
      // 12d: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 132: aload 4
      // 134: ifnonnull 1aa
      // 137: goto 144
      // 13a: ldc2_w 332673392045475630
      // 13d: lload 2
      // 13e: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: ifeq 194
      // 147: goto 154
      // 14a: ldc2_w 332673392045475630
      // 14d: lload 2
      // 14e: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 153: athrow
      // 154: aload 1
      // 155: aload 0
      // 156: sipush 11281
      // 159: ldc2_w 5319005921261555243
      // 15c: lload 2
      // 15d: lxor
      // 15e: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 163: ldc2_w 338873856290493208
      // 166: lload 2
      // 167: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16c: ldc2_w 335700470691452699
      // 16f: lload 2
      // 170: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 175: ldc2_w 333076926119534187
      // 178: lload 2
      // 179: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17e: ldc2_w 333711619228960748
      // 181: lload 2
      // 182: invokedynamic è (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: goto 194
      // 18a: ldc2_w 332673392045475630
      // 18d: lload 2
      // 18e: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 193: athrow
      // 194: aload 0
      // 195: ldc_w "\u0016"
      // 198: ldc2_w 334279392082825847
      // 19b: lload 2
      // 19c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: ldc2_w 332368053399680122
      // 1a4: lload 2
      // 1a5: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: aload 4
      // 1ac: ifnonnull 205
      // 1af: ifeq 1ef
      // 1b2: goto 1bf
      // 1b5: ldc2_w 332673392045475630
      // 1b8: lload 2
      // 1b9: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1be: athrow
      // 1bf: aload 1
      // 1c0: aload 0
      // 1c1: ldc_w "Y"
      // 1c4: ldc2_w 338873856290493208
      // 1c7: lload 2
      // 1c8: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cd: ldc2_w 335700470691452699
      // 1d0: lload 2
      // 1d1: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc2_w 333459698027419146
      // 1d9: lload 2
      // 1da: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1df: invokespecial org/rusherhack/client/api/ui/ScaledElementBase.setX (D)V
      // 1e2: goto 1ef
      // 1e5: ldc2_w 332673392045475630
      // 1e8: lload 2
      // 1e9: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ee: athrow
      // 1ef: aload 0
      // 1f0: ldc_w "\u0017"
      // 1f3: ldc2_w 334279392082825847
      // 1f6: lload 2
      // 1f7: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fc: ldc2_w 332368053399680122
      // 1ff: lload 2
      // 200: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 205: aload 4
      // 207: ifnonnull 27c
      // 20a: ifeq 24a
      // 20d: goto 21a
      // 210: ldc2_w 332673392045475630
      // 213: lload 2
      // 214: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 219: athrow
      // 21a: aload 1
      // 21b: aload 0
      // 21c: ldc_w "X"
      // 21f: ldc2_w 338873856290493208
      // 222: lload 2
      // 223: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 228: ldc2_w 335700470691452699
      // 22b: lload 2
      // 22c: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 231: ldc2_w 333459698027419146
      // 234: lload 2
      // 235: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23a: invokespecial org/rusherhack/client/api/ui/ScaledElementBase.setY (D)V
      // 23d: goto 24a
      // 240: ldc2_w 332673392045475630
      // 243: lload 2
      // 244: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 249: athrow
      // 24a: aload 0
      // 24b: sipush 15728
      // 24e: ldc2_w 5657093810538815300
      // 251: lload 2
      // 252: lxor
      // 253: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: ldc2_w 334279392082825847
      // 25b: lload 2
      // 25c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: aload 4
      // 263: ifnonnull 2a3
      // 266: ldc2_w 332368053399680122
      // 269: lload 2
      // 26a: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26f: goto 27c
      // 272: ldc2_w 332673392045475630
      // 275: lload 2
      // 276: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: athrow
      // 27c: ifeq 2dd
      // 27f: aload 0
      // 280: sipush 13236
      // 283: ldc2_w 5631314849348424095
      // 286: lload 2
      // 287: lxor
      // 288: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28d: ldc2_w 338873856290493208
      // 290: lload 2
      // 291: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 296: goto 2a3
      // 299: ldc2_w 332673392045475630
      // 29c: lload 2
      // 29d: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a2: athrow
      // 2a3: ldc2_w 335700470691452699
      // 2a6: lload 2
      // 2a7: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ac: ldc2_w 334233007329665865
      // 2af: lload 2
      // 2b0: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b5: astore 5
      // 2b7: aload 1
      // 2b8: aload 5
      // 2ba: ldc2_w 337842105728807575
      // 2bd: lload 2
      // 2be: invokedynamic Z (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c3: ldc2_w 334531389946297516
      // 2c6: lload 2
      // 2c7: invokedynamic è (Ljava/lang/Object;Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cc: aload 0
      // 2cd: goto 2de
      // 2d0: astore 6
      // 2d2: aload 1
      // 2d3: aconst_null
      // 2d4: ldc2_w 334531389946297516
      // 2d7: lload 2
      // 2d8: invokedynamic è (Ljava/lang/Object;Lorg/rusherhack/client/api/feature/hud/HudElement$SnapPoint;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2dd: aload 0
      // 2de: sipush 12195
      // 2e1: ldc2_w 5292802565673717150
      // 2e4: lload 2
      // 2e5: lxor
      // 2e6: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2eb: ldc2_w 334279392082825847
      // 2ee: lload 2
      // 2ef: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f4: aload 4
      // 2f6: ifnonnull 336
      // 2f9: ldc2_w 332368053399680122
      // 2fc: lload 2
      // 2fd: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 302: ifeq 374
      // 305: goto 312
      // 308: ldc2_w 332673392045475630
      // 30b: lload 2
      // 30c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 311: athrow
      // 312: aload 0
      // 313: sipush 13530
      // 316: ldc2_w 6894342881428575971
      // 319: lload 2
      // 31a: lxor
      // 31b: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: ldc2_w 338873856290493208
      // 323: lload 2
      // 324: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 329: goto 336
      // 32c: ldc2_w 332673392045475630
      // 32f: lload 2
      // 330: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 335: athrow
      // 336: ldc2_w 335700470691452699
      // 339: lload 2
      // 33a: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: ldc2_w 334233007329665865
      // 342: lload 2
      // 343: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 348: astore 5
      // 34a: aload 1
      // 34b: aload 5
      // 34d: ldc2_w 335272157606498419
      // 350: lload 2
      // 351: invokedynamic Z (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: ldc2_w 336142747019599826
      // 359: lload 2
      // 35a: invokedynamic è (Ljava/lang/Object;Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 35f: goto 3a8
      // 362: astore 6
      // 364: aload 1
      // 365: aconst_null
      // 366: ldc2_w 336142747019599826
      // 369: lload 2
      // 36a: invokedynamic è (Ljava/lang/Object;Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36f: aload 4
      // 371: ifnull 3a8
      // 374: aload 1
      // 375: dup
      // 376: ldc2_w 332199408408353904
      // 379: lload 2
      // 37a: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37f: aload 1
      // 380: ldc2_w 337735605952277014
      // 383: lload 2
      // 384: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 389: ldc2_w 332224829422690451
      // 38c: lload 2
      // 38d: invokedynamic Z (DDJJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 392: ldc2_w 336142747019599826
      // 395: lload 2
      // 396: invokedynamic è (Ljava/lang/Object;Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment;JJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39b: goto 3a8
      // 39e: ldc2_w 332673392045475630
      // 3a1: lload 2
      // 3a2: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: athrow
      // 3a8: aload 0
      // 3a9: sipush 18218
      // 3ac: ldc2_w 890126437958673688
      // 3af: lload 2
      // 3b0: lxor
      // 3b1: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b6: ldc2_w 334279392082825847
      // 3b9: lload 2
      // 3ba: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3bf: ldc2_w 332368053399680122
      // 3c2: lload 2
      // 3c3: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c8: aload 4
      // 3ca: ifnonnull 4d0
      // 3cd: ifeq 4cc
      // 3d0: goto 3dd
      // 3d3: ldc2_w 332673392045475630
      // 3d6: lload 2
      // 3d7: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3dc: athrow
      // 3dd: aload 0
      // 3de: sipush 31518
      // 3e1: ldc2_w 8771426789485467936
      // 3e4: lload 2
      // 3e5: lxor
      // 3e6: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3eb: ldc2_w 338873856290493208
      // 3ee: lload 2
      // 3ef: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f4: ldc2_w 335700470691452699
      // 3f7: lload 2
      // 3f8: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fd: ldc2_w 333688395774196445
      // 400: lload 2
      // 401: invokedynamic $ (Ljava/lang/Object;JJ)Lcom/google/gson/JsonArray; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 406: dup
      // 407: astore 5
      // 409: ldc2_w 337516940869215654
      // 40c: lload 2
      // 40d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 412: astore 6
      // 414: aload 6
      // 416: ldc2_w 337242356461911487
      // 419: lload 2
      // 41a: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41f: ifeq 4cc
      // 422: aload 6
      // 424: ldc2_w 337592581556322663
      // 427: lload 2
      // 428: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42d: checkcast com/google/gson/JsonElement
      // 430: dup
      // 431: astore 0
      // 432: aload 4
      // 434: ifnonnull 48b
      // 437: ldc2_w 338790498083971808
      // 43a: lload 2
      // 43b: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 440: aload 4
      // 442: ifnonnull 4d0
      // 445: goto 452
      // 448: ldc2_w 332673392045475630
      // 44b: lload 2
      // 44c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 451: athrow
      // 452: ifeq 414
      // 455: goto 462
      // 458: ldc2_w 332673392045475630
      // 45b: lload 2
      // 45c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 461: athrow
      // 462: aload 0
      // 463: ldc2_w 339657506458047371
      // 466: lload 2
      // 467: invokedynamic $ (Ljava/lang/Object;JJ)Lcom/google/gson/JsonObject; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: sipush 13912
      // 46f: ldc2_w 8967671620231206000
      // 472: lload 2
      // 473: lxor
      // 474: invokedynamic j (IJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.a (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 479: ldc2_w 334279392082825847
      // 47c: lload 2
      // 47d: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 482: ldc2_w 335700470691452699
      // 485: lload 2
      // 486: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48b: ldc2_w 334233007329665865
      // 48e: lload 2
      // 48f: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 494: astore 5
      // 496: aload 1
      // 497: aload 5
      // 499: ldc2_w 334355362157509274
      // 49c: lload 2
      // 49d: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a2: dup
      // 4a3: astore 5
      // 4a5: aload 4
      // 4a7: ifnonnull 4bc
      // 4aa: ifnull 414
      // 4ad: goto 4ba
      // 4b0: ldc2_w 332673392045475630
      // 4b3: lload 2
      // 4b4: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b9: athrow
      // 4ba: aload 5
      // 4bc: aload 0
      // 4bd: ldc2_w 333797688265886988
      // 4c0: lload 2
      // 4c1: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c6: pop
      // 4c7: aload 4
      // 4c9: ifnull 414
      // 4cc: bipush 1
      // 4cd: dup
      // 4ce: dup
      // 4cf: pop2
      // 4d0: ireturn
      // 4d1: bipush 0
      // 4d2: bipush 1
      // 4d3: dup
      // 4d4: pop2
      // 4d5: ireturn
      // try (247 -> 257): 258 java/lang/IllegalArgumentException
      // try (228 -> 242): 243 java/lang/IllegalArgumentException
      // try (204 -> 223): 224 java/lang/IllegalArgumentException
      // try (202 -> 205): 206 java/lang/IllegalArgumentException
      // try (170 -> 189): 190 java/lang/IllegalArgumentException
      // try (168 -> 171): 172 java/lang/IllegalArgumentException
      // try (130 -> 155): 156 java/lang/IllegalArgumentException
      // try (111 -> 131): 132 java/lang/IllegalArgumentException
      // try (105 -> 125): 126 java/lang/IllegalArgumentException
      // try (76 -> 106): 107 java/lang/IllegalArgumentException
      // try (70 -> 100): 101 java/lang/IllegalArgumentException
      // try (57 -> 71): 72 java/lang/IllegalArgumentException
      // try (32 -> 45): 46 java/lang/IllegalArgumentException
      // try (24 -> 36): 37 java/lang/IllegalArgumentException
      // try (18 -> 27): 28 java/lang/IllegalArgumentException
      // try (12 -> 19): 20 java/lang/IllegalArgumentException
      // try (269 -> 277): 279 java/lang/IllegalArgumentException
      // try (296 -> 314): 315 java/lang/IllegalArgumentException
      // try (286 -> 300): 301 java/lang/IllegalArgumentException
      // try (326 -> 334): 335 java/lang/IllegalArgumentException
      // try (336 -> 358): 359 java/lang/IllegalArgumentException
      // try (363 -> 378): 379 java/lang/IllegalArgumentException
      // try (416 -> 423): 424 java/lang/IllegalArgumentException
      // try (418 -> 429): 430 java/lang/IllegalArgumentException
      // try (460 -> 463): 464 java/lang/IllegalArgumentException
   }

   public double getX() {
      long var1 = a ^ 136781318240033L;
      HudElement var3 = this;
      int var4 = o<"$">(o<"$">(o<"m">(211966452354786760L, var1), 202423409388287223L, var1), 201464128905568767L, var1);
      return var3.getX() * var4;
   }

   public double getY() {
      long var1 = a ^ 125106874276705L;
      HudElement var3 = this;
      int var4 = o<"$">(o<"$">(o<"m">(7976160761016109448L, var1), 7966633179331270839L, var1), 7963803757634405158L, var1);
      return var3.getY() * var4;
   }

   public void correctPosition(Alignment param1, Alignment param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 003: ldc2_w 88228339224261
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 4264533555034884050
      // 00b: lload 3
      // 00c: invokedynamic Z (JJ)[I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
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
      // 01e: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 023: dstore 6
      // 025: ldc2_w 4262107173490366291
      // 028: lload 3
      // 029: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: dstore 8
      // 030: ldc2_w 4268555488029852902
      // 033: lload 3
      // 034: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: ldc2_w 4262279989033425142
      // 03c: lload 3
      // 03d: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 042: aload 5
      // 044: ifnonnull 09d
      // 047: ifne 08c
      // 04a: goto 057
      // 04d: ldc2_w 4258116881152440484
      // 050: lload 3
      // 051: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 0
      // 058: ldc2_w 4261361194102710232
      // 05b: lload 3
      // 05c: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 061: ldc2_w 4262279989033425142
      // 064: lload 3
      // 065: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06a: aload 5
      // 06c: ifnonnull 0a1
      // 06f: goto 07c
      // 072: ldc2_w 4258116881152440484
      // 075: lload 3
      // 076: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07b: athrow
      // 07c: ifeq 0a0
      // 07f: goto 08c
      // 082: ldc2_w 4258116881152440484
      // 085: lload 3
      // 086: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: athrow
      // 08c: bipush 1
      // 08d: dup
      // 08e: dup
      // 08f: pop2
      // 090: goto 09d
      // 093: ldc2_w 4258116881152440484
      // 096: lload 3
      // 097: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09c: athrow
      // 09d: goto 0a4
      // 0a0: bipush 0
      // 0a1: bipush 1
      // 0a2: dup
      // 0a3: pop2
      // 0a4: istore 10
      // 0a6: aload 0
      // 0a7: ldc2_w 4260799022517053461
      // 0aa: lload 3
      // 0ab: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: ldc2_w 4262279989033425142
      // 0b3: lload 3
      // 0b4: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b9: aload 5
      // 0bb: ifnonnull 114
      // 0be: ifne 103
      // 0c1: goto 0ce
      // 0c4: ldc2_w 4258116881152440484
      // 0c7: lload 3
      // 0c8: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: athrow
      // 0ce: aload 0
      // 0cf: ldc2_w 4263337640228588391
      // 0d2: lload 3
      // 0d3: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w 4262279989033425142
      // 0db: lload 3
      // 0dc: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: aload 5
      // 0e3: ifnonnull 118
      // 0e6: goto 0f3
      // 0e9: ldc2_w 4258116881152440484
      // 0ec: lload 3
      // 0ed: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f2: athrow
      // 0f3: ifeq 117
      // 0f6: goto 103
      // 0f9: ldc2_w 4258116881152440484
      // 0fc: lload 3
      // 0fd: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 102: athrow
      // 103: bipush 1
      // 104: dup
      // 105: dup
      // 106: pop2
      // 107: goto 114
      // 10a: ldc2_w 4258116881152440484
      // 10d: lload 3
      // 10e: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 113: athrow
      // 114: goto 11b
      // 117: bipush 0
      // 118: bipush 1
      // 119: dup
      // 11a: pop2
      // 11b: istore 11
      // 11d: aload 0
      // 11e: ldc2_w 4268555488029852902
      // 121: lload 3
      // 122: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 127: ldc2_w 4262279989033425142
      // 12a: lload 3
      // 12b: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 130: aload 5
      // 132: ifnonnull 18b
      // 135: ifne 17a
      // 138: goto 145
      // 13b: ldc2_w 4258116881152440484
      // 13e: lload 3
      // 13f: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 144: athrow
      // 145: aload 0
      // 146: ldc2_w 4260799022517053461
      // 149: lload 3
      // 14a: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14f: ldc2_w 4262279989033425142
      // 152: lload 3
      // 153: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 158: aload 5
      // 15a: ifnonnull 18f
      // 15d: goto 16a
      // 160: ldc2_w 4258116881152440484
      // 163: lload 3
      // 164: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: ifeq 18e
      // 16d: goto 17a
      // 170: ldc2_w 4258116881152440484
      // 173: lload 3
      // 174: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: athrow
      // 17a: bipush 1
      // 17b: dup
      // 17c: dup
      // 17d: pop2
      // 17e: goto 18b
      // 181: ldc2_w 4258116881152440484
      // 184: lload 3
      // 185: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: goto 192
      // 18e: bipush 0
      // 18f: bipush 1
      // 190: dup
      // 191: pop2
      // 192: istore 12
      // 194: aload 0
      // 195: ldc2_w 4261361194102710232
      // 198: lload 3
      // 199: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ldc2_w 4262279989033425142
      // 1a1: lload 3
      // 1a2: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: aload 5
      // 1a9: ifnonnull 202
      // 1ac: ifne 1f1
      // 1af: goto 1bc
      // 1b2: ldc2_w 4258116881152440484
      // 1b5: lload 3
      // 1b6: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1bb: athrow
      // 1bc: aload 0
      // 1bd: ldc2_w 4263337640228588391
      // 1c0: lload 3
      // 1c1: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c6: ldc2_w 4262279989033425142
      // 1c9: lload 3
      // 1ca: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: aload 5
      // 1d1: ifnonnull 206
      // 1d4: goto 1e1
      // 1d7: ldc2_w 4258116881152440484
      // 1da: lload 3
      // 1db: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: athrow
      // 1e1: ifeq 205
      // 1e4: goto 1f1
      // 1e7: ldc2_w 4258116881152440484
      // 1ea: lload 3
      // 1eb: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f0: athrow
      // 1f1: bipush 1
      // 1f2: dup
      // 1f3: dup
      // 1f4: pop2
      // 1f5: goto 202
      // 1f8: ldc2_w 4258116881152440484
      // 1fb: lload 3
      // 1fc: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 201: athrow
      // 202: goto 209
      // 205: bipush 0
      // 206: bipush 1
      // 207: dup
      // 208: pop2
      // 209: istore 13
      // 20b: iload 11
      // 20d: aload 5
      // 20f: ifnonnull 2a1
      // 212: ifeq 2a0
      // 215: goto 222
      // 218: ldc2_w 4258116881152440484
      // 21b: lload 3
      // 21c: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 221: athrow
      // 222: aload 2
      // 223: ldc2_w 4268555488029852902
      // 226: lload 3
      // 227: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: ldc2_w 4262279989033425142
      // 22f: lload 3
      // 230: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 235: aload 5
      // 237: ifnonnull 29d
      // 23a: goto 247
      // 23d: ldc2_w 4258116881152440484
      // 240: lload 3
      // 241: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 246: athrow
      // 247: ifne 28c
      // 24a: goto 257
      // 24d: ldc2_w 4258116881152440484
      // 250: lload 3
      // 251: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 256: athrow
      // 257: aload 2
      // 258: ldc2_w 4261361194102710232
      // 25b: lload 3
      // 25c: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: ldc2_w 4262279989033425142
      // 264: lload 3
      // 265: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26a: aload 5
      // 26c: ifnonnull 2a1
      // 26f: goto 27c
      // 272: ldc2_w 4258116881152440484
      // 275: lload 3
      // 276: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: athrow
      // 27c: ifeq 2a0
      // 27f: goto 28c
      // 282: ldc2_w 4258116881152440484
      // 285: lload 3
      // 286: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28b: athrow
      // 28c: bipush 1
      // 28d: dup
      // 28e: dup
      // 28f: pop2
      // 290: goto 29d
      // 293: ldc2_w 4258116881152440484
      // 296: lload 3
      // 297: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29c: athrow
      // 29d: goto 2a4
      // 2a0: bipush 0
      // 2a1: bipush 1
      // 2a2: dup
      // 2a3: pop2
      // 2a4: istore 0
      // 2a5: iload 10
      // 2a7: aload 5
      // 2a9: ifnonnull 33b
      // 2ac: ifeq 33a
      // 2af: goto 2bc
      // 2b2: ldc2_w 4258116881152440484
      // 2b5: lload 3
      // 2b6: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bb: athrow
      // 2bc: aload 2
      // 2bd: ldc2_w 4260799022517053461
      // 2c0: lload 3
      // 2c1: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: ldc2_w 4262279989033425142
      // 2c9: lload 3
      // 2ca: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: aload 5
      // 2d1: ifnonnull 337
      // 2d4: goto 2e1
      // 2d7: ldc2_w 4258116881152440484
      // 2da: lload 3
      // 2db: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: athrow
      // 2e1: ifne 326
      // 2e4: goto 2f1
      // 2e7: ldc2_w 4258116881152440484
      // 2ea: lload 3
      // 2eb: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f0: athrow
      // 2f1: aload 2
      // 2f2: ldc2_w 4263337640228588391
      // 2f5: lload 3
      // 2f6: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fb: ldc2_w 4262279989033425142
      // 2fe: lload 3
      // 2ff: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 304: aload 5
      // 306: ifnonnull 33b
      // 309: goto 316
      // 30c: ldc2_w 4258116881152440484
      // 30f: lload 3
      // 310: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 315: athrow
      // 316: ifeq 33a
      // 319: goto 326
      // 31c: ldc2_w 4258116881152440484
      // 31f: lload 3
      // 320: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 325: athrow
      // 326: bipush 1
      // 327: dup
      // 328: dup
      // 329: pop2
      // 32a: goto 337
      // 32d: ldc2_w 4258116881152440484
      // 330: lload 3
      // 331: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 336: athrow
      // 337: goto 33e
      // 33a: bipush 0
      // 33b: bipush 1
      // 33c: dup
      // 33d: pop2
      // 33e: istore 10
      // 340: iload 13
      // 342: aload 5
      // 344: ifnonnull 3d6
      // 347: ifeq 3d5
      // 34a: goto 357
      // 34d: ldc2_w 4258116881152440484
      // 350: lload 3
      // 351: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 356: athrow
      // 357: aload 2
      // 358: ldc2_w 4268555488029852902
      // 35b: lload 3
      // 35c: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: ldc2_w 4262279989033425142
      // 364: lload 3
      // 365: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36a: aload 5
      // 36c: ifnonnull 3d2
      // 36f: goto 37c
      // 372: ldc2_w 4258116881152440484
      // 375: lload 3
      // 376: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37b: athrow
      // 37c: ifne 3c1
      // 37f: goto 38c
      // 382: ldc2_w 4258116881152440484
      // 385: lload 3
      // 386: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 38b: athrow
      // 38c: aload 2
      // 38d: ldc2_w 4260799022517053461
      // 390: lload 3
      // 391: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 396: ldc2_w 4262279989033425142
      // 399: lload 3
      // 39a: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: aload 5
      // 3a1: ifnonnull 3d6
      // 3a4: goto 3b1
      // 3a7: ldc2_w 4258116881152440484
      // 3aa: lload 3
      // 3ab: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b0: athrow
      // 3b1: ifeq 3d5
      // 3b4: goto 3c1
      // 3b7: ldc2_w 4258116881152440484
      // 3ba: lload 3
      // 3bb: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c0: athrow
      // 3c1: bipush 1
      // 3c2: dup
      // 3c3: dup
      // 3c4: pop2
      // 3c5: goto 3d2
      // 3c8: ldc2_w 4258116881152440484
      // 3cb: lload 3
      // 3cc: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d1: athrow
      // 3d2: goto 3d9
      // 3d5: bipush 0
      // 3d6: bipush 1
      // 3d7: dup
      // 3d8: pop2
      // 3d9: istore 11
      // 3db: iload 12
      // 3dd: aload 5
      // 3df: ifnonnull 471
      // 3e2: ifeq 470
      // 3e5: goto 3f2
      // 3e8: ldc2_w 4258116881152440484
      // 3eb: lload 3
      // 3ec: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f1: athrow
      // 3f2: aload 2
      // 3f3: ldc2_w 4261361194102710232
      // 3f6: lload 3
      // 3f7: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3fc: ldc2_w 4262279989033425142
      // 3ff: lload 3
      // 400: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 405: aload 5
      // 407: ifnonnull 46d
      // 40a: goto 417
      // 40d: ldc2_w 4258116881152440484
      // 410: lload 3
      // 411: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 416: athrow
      // 417: ifne 45c
      // 41a: goto 427
      // 41d: ldc2_w 4258116881152440484
      // 420: lload 3
      // 421: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 426: athrow
      // 427: aload 2
      // 428: ldc2_w 4263337640228588391
      // 42b: lload 3
      // 42c: invokedynamic m (JJ)Lorg/rusherhack/client/api/feature/hud/HudElement$Alignment; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 431: ldc2_w 4262279989033425142
      // 434: lload 3
      // 435: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43a: aload 5
      // 43c: ifnonnull 471
      // 43f: goto 44c
      // 442: ldc2_w 4258116881152440484
      // 445: lload 3
      // 446: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 44b: athrow
      // 44c: ifeq 470
      // 44f: goto 45c
      // 452: ldc2_w 4258116881152440484
      // 455: lload 3
      // 456: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45b: athrow
      // 45c: bipush 1
      // 45d: dup
      // 45e: dup
      // 45f: pop2
      // 460: goto 46d
      // 463: ldc2_w 4258116881152440484
      // 466: lload 3
      // 467: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46c: athrow
      // 46d: goto 474
      // 470: bipush 0
      // 471: bipush 1
      // 472: dup
      // 473: pop2
      // 474: istore 12
      // 476: iload 0
      // 477: aload 5
      // 479: ifnonnull 4b2
      // 47c: ifeq 4b0
      // 47f: goto 48c
      // 482: ldc2_w 4258116881152440484
      // 485: lload 3
      // 486: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48b: athrow
      // 48c: aload 1
      // 48d: dup
      // 48e: ldc2_w 4257607591073506298
      // 491: lload 3
      // 492: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 497: dload 6
      // 499: dsub
      // 49a: ldc2_w 4260618485753415436
      // 49d: lload 3
      // 49e: invokedynamic $ (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a3: goto 4b0
      // 4a6: ldc2_w 4258116881152440484
      // 4a9: lload 3
      // 4aa: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4af: athrow
      // 4b0: iload 10
      // 4b2: aload 5
      // 4b4: ifnonnull 4ed
      // 4b7: ifeq 4eb
      // 4ba: goto 4c7
      // 4bd: ldc2_w 4258116881152440484
      // 4c0: lload 3
      // 4c1: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4c6: athrow
      // 4c7: aload 1
      // 4c8: dup
      // 4c9: ldc2_w 4257607591073506298
      // 4cc: lload 3
      // 4cd: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d2: dload 6
      // 4d4: dadd
      // 4d5: ldc2_w 4260618485753415436
      // 4d8: lload 3
      // 4d9: invokedynamic $ (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4de: goto 4eb
      // 4e1: ldc2_w 4258116881152440484
      // 4e4: lload 3
      // 4e5: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ea: athrow
      // 4eb: iload 11
      // 4ed: aload 5
      // 4ef: ifnonnull 528
      // 4f2: ifeq 526
      // 4f5: goto 502
      // 4f8: ldc2_w 4258116881152440484
      // 4fb: lload 3
      // 4fc: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 501: athrow
      // 502: aload 1
      // 503: dup
      // 504: ldc2_w 4262053068788356508
      // 507: lload 3
      // 508: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 50d: dload 8
      // 50f: dsub
      // 510: ldc2_w 4260998786901750057
      // 513: lload 3
      // 514: invokedynamic $ (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 519: goto 526
      // 51c: ldc2_w 4258116881152440484
      // 51f: lload 3
      // 520: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 525: athrow
      // 526: iload 12
      // 528: ifeq 54f
      // 52b: aload 1
      // 52c: dup
      // 52d: ldc2_w 4262053068788356508
      // 530: lload 3
      // 531: invokedynamic $ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 536: dload 8
      // 538: dadd
      // 539: ldc2_w 4260998786901750057
      // 53c: lload 3
      // 53d: invokedynamic $ (Ljava/lang/Object;DJJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 542: goto 54f
      // 545: ldc2_w 4258116881152440484
      // 548: lload 3
      // 549: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 54e: athrow
      // 54f: return
      // try (23 -> 32): 33 java/lang/MatchException
      // try (31 -> 46): 47 java/lang/MatchException
      // try (37 -> 52): 53 java/lang/MatchException
      // try (51 -> 61): 62 java/lang/MatchException
      // try (72 -> 82): 83 java/lang/MatchException
      // try (81 -> 96): 97 java/lang/MatchException
      // try (87 -> 102): 103 java/lang/MatchException
      // try (101 -> 111): 112 java/lang/MatchException
      // try (122 -> 132): 133 java/lang/MatchException
      // try (131 -> 146): 147 java/lang/MatchException
      // try (137 -> 152): 153 java/lang/MatchException
      // try (151 -> 161): 162 java/lang/MatchException
      // try (172 -> 182): 183 java/lang/MatchException
      // try (181 -> 196): 197 java/lang/MatchException
      // try (187 -> 202): 203 java/lang/MatchException
      // try (201 -> 211): 212 java/lang/MatchException
      // try (222 -> 226): 227 java/lang/MatchException
      // try (225 -> 240): 241 java/lang/MatchException
      // try (231 -> 246): 247 java/lang/MatchException
      // try (245 -> 260): 261 java/lang/MatchException
      // try (251 -> 266): 267 java/lang/MatchException
      // try (265 -> 275): 276 java/lang/MatchException
      // try (286 -> 290): 291 java/lang/MatchException
      // try (289 -> 304): 305 java/lang/MatchException
      // try (295 -> 310): 311 java/lang/MatchException
      // try (309 -> 324): 325 java/lang/MatchException
      // try (315 -> 330): 331 java/lang/MatchException
      // try (329 -> 339): 340 java/lang/MatchException
      // try (350 -> 354): 355 java/lang/MatchException
      // try (353 -> 368): 369 java/lang/MatchException
      // try (359 -> 374): 375 java/lang/MatchException
      // try (373 -> 388): 389 java/lang/MatchException
      // try (379 -> 394): 395 java/lang/MatchException
      // try (393 -> 403): 404 java/lang/MatchException
      // try (414 -> 418): 419 java/lang/MatchException
      // try (417 -> 432): 433 java/lang/MatchException
      // try (423 -> 438): 439 java/lang/MatchException
      // try (437 -> 452): 453 java/lang/MatchException
      // try (443 -> 458): 459 java/lang/MatchException
      // try (457 -> 467): 468 java/lang/MatchException
      // try (478 -> 482): 483 java/lang/MatchException
      // try (481 -> 497): 498 java/lang/MatchException
      // try (503 -> 506): 507 java/lang/MatchException
      // try (505 -> 521): 522 java/lang/MatchException
      // try (527 -> 530): 531 java/lang/MatchException
      // try (529 -> 545): 546 java/lang/MatchException
      // try (551 -> 562): 563 java/lang/MatchException
   }

   public void onDisable() {
      long var1 = a ^ 51774489981864L;
      int var10001 = 3 & 4;
      boolean var10003 = true;
      o<"è">(this, (var10001 != 0), -4159406539689179893L, var1);
   }

   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = a ^ 106574939587815L;
      int[] var8 = o<"Z">(3534369678554926576L, var6);
      int var11 = var5;
      HudElement var12 = this;

      int var13;
      label26: {
         try {
            var13 = o<"$">(var12, 3534424896231200496L, var6);
            if (var8 != null) {
               break label26;
            }

            if (var13 == 0) {
               return;
            }
         } catch (MatchException var10) {
            throw o<"Z">(var10, 3546002436136399494L, var6);
         }

         var13 = var11;
      }

      try {
         if (var13 == 0) {
            int var10001 = 3 >> 2;
            boolean var10003 = true;
            o<"è">(var12, (var10001 != 0), 3546520984594342052L, var6);
         }
      } catch (MatchException var9) {
         throw o<"Z">(var9, 3546002436136399494L, var6);
      }
   }

   public boolean isHovered(double var1, double var3) {
      long var5 = a ^ 74182774614614L;
      return o<"$">(o<"$">(o<"Z">(6892769629777288246L, var5), 6893790167230247585L, var5), this, var1, var3, 6899369390400800642L, var5);
   }

   public void setDisplayName(String var1) {
      long var2 = a ^ 61750589895963L;
      String var4 = var1;
      HudElement var5 = this;
      o<"è">(var5, var4, 64642737280978338L, var2);
   }

   public void mouseMoved(double var1, double var3) {
      long var5 = a ^ 30399959508854L;

      try {
         if (o<"$">(this, 1341430558773441889L, var5)) {
            o<"$">(this, var1 - o<"F">(this, 1336334481808203638L, var5), 1343752213742768170L, var5);
            o<"$">(this, var3 - o<"F">(this, 1340183329106650473L, var5), 1341959438489128908L, var5);
         }
      } catch (MatchException var7) {
         throw o<"Z">(var7, 1343362581338214679L, var5);
      }
   }

   public HudElement(String var1, String var2) {
      long var3 = a ^ 24815871732071L;
      String var5 = var2;
      HudElement var6 = this;
      var6./* $VF: Unable to resugar constructor */<init>(var1);
      o<"$">(var6, var5, -7169583762584517673L, var3);
   }

   public void setY(double var1) {
      long var3 = a ^ 90551607027L;
      HudElement var5 = this;
      class_1041 var6 = o<"$">(o<"m">(7720139730221878298L, var3), 7718425904223264037L, var3);
      var1 /= o<"$">(var6, 7716755849858729652L, var3);
      var5.setY(var1);
   }

   public double getScale() {
      long var1 = a ^ 28275757119486L;
      return o<"$">(o<"Z">(-4465593491525619932L, var1), -4466922646174492961L, var1);
   }

   public List<Setting<?>> getSettings() {
      long var1 = a ^ 121142688651897L;
      return o<"F">(this, 3430582091492468887L, var1);
   }

   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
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
      // try (10 -> 17): 18 java/lang/MatchException
      // try (28 -> 38): 39 java/lang/MatchException
      // try (30 -> 57): 58 java/lang/MatchException
   }

   public void toggle() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/hud/HudElement.a J
      // 03: ldc2_w 118915634134886
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -3851256398064748943
      // 0b: lload 1
      // 0c: invokedynamic Z (JJ)[I bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 3
      // 12: aload 0
      // 13: dup
      // 14: ldc2_w -3848153402768602211
      // 17: lload 1
      // 18: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d: aload 3
      // 1e: ifnonnull 45
      // 21: ifne 44
      // 24: goto 31
      // 27: ldc2_w -3840195374146942713
      // 2a: lload 1
      // 2b: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: athrow
      // 31: bipush 2
      // 32: bipush 3
      // 33: ixor
      // 34: dup
      // 35: dup
      // 36: pop2
      // 37: goto 48
      // 3a: ldc2_w -3840195374146942713
      // 3d: lload 1
      // 3e: invokedynamic Z (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 43: athrow
      // 44: bipush 0
      // 45: bipush 1
      // 46: dup
      // 47: pop2
      // 48: ldc2_w -3854691338203594051
      // 4b: lload 1
      // 4c: invokedynamic $ (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/api/feature/hud/HudElement.o (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 51: return
      // try (8 -> 16): 17 java/lang/MatchException
      // try (15 -> 28): 28 java/lang/MatchException
   }

   public static void ɏ(int[] var0) {
      Ѓ = var0;
   }

   public static int[] ŗ() {
      return Ѓ;
   }

   static {
      _clinit_done: {
      long var9 = a ^ 30409987363803L;
      j();
      o<"Z">(null, 2747893848939538308L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)(var9 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)(var9 << var1 * 8 >>> 56);
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[21];
      int var5 = 0;
      String var4 = "Ù¦4.-H|\u0015Ñ\f3¼æ9|P ´LÁï°Â\u001c\bªîÊíL\u008eå;fÄ¶(ÀP4ë\nÏ\u001eÑtëw\u0006\u0010\u008cÇ\u009f\u0094ÿ'@ß.ËÊ,\u0015Ó\u008cÿ\u0018b\u0007ÍéQ£ä\u0000só\u008cõXR&yQ3¾\u000b\u0098UN\u0095(\\0ñE\fÎ\u001f)\u008eëBørG,ñÁ÷ýZÁ\u0006\nHxvÅÃª*/`c~{¶\u0000ÇÜ\u001b }æ©ª\\\u0087ÐQ(\\¦LKh\u0084Û\u0013 i^)½\u0006rxÅ,ÿ\u0003\u00adÉF b\u0082\u0087ÑîÓ{\u0014tå\"\"æ·K0\u008a.M2ÄÃgo¼ýÿÈºVKM\u0010ó\u0098ö\u0015\u0017¤í\u0001\u0098|RÕ\u001aT\u0011-\u0010\u001bï°U-\u0098:C\u00893r·6\u0099£\n0&%¤¼\u0080Æ<ëC\u0005Fý\"\u0097\u000f¶nbæ9\u000e\u001b!g\u0005\u009e*¾ÚXh3$íãæ5ÄkCÌ F7!\u0091Ö\u001e ?¼A!\u0003x\u009b\u001d9u,\"\u008d\u0000\u009c\u0090\u0080@\u009e\u00834ë\u008e¡%¶\u001c/\u001d\u0087(!\u0010@\u000bz7V?øó\u0017ÉA\u0017ç?ÅË\u0010ÖÖÏËX\u00879\u009d3\u0084{G÷Mp\u001e@_È\u0086\u0006¬YG\u001aWjB°íFã\u001f\u0086Å<îg§£6âg\u0010@mèAd\u008e)`ª¤Á8ê{¤ÌÆE>ï¨E\u0084/_±\u0015Äo\u007f\u0002'{\u0097Ü\u008d\u0004\u0010\u008a \u0016\u0084\"|Å±Ú\u0088UQ±v¤\n \u0097âÍ\nUÏ\u0097×ä¸\u008b\u001e\u0090É\u009dY»\u009bµ\u000e\u001bezè\u000fÞ\u0002#À\u000b[.\u0010\u008fUß{Sb«ÃV \u008f\u001aY3\u0086\u0093\u0010ÉQõ\u009a¬\u009e÷ÙâO¸ô§øH¨\u0010H@\u0095\bì\\µ/\u0000Xøâ-9wF";
      int var6 = "Ù¦4.-H|\u0015Ñ\f3¼æ9|P ´LÁï°Â\u001c\bªîÊíL\u008eå;fÄ¶(ÀP4ë\nÏ\u001eÑtëw\u0006\u0010\u008cÇ\u009f\u0094ÿ'@ß.ËÊ,\u0015Ó\u008cÿ\u0018b\u0007ÍéQ£ä\u0000só\u008cõXR&yQ3¾\u000b\u0098UN\u0095(\\0ñE\fÎ\u001f)\u008eëBørG,ñÁ÷ýZÁ\u0006\nHxvÅÃª*/`c~{¶\u0000ÇÜ\u001b }æ©ª\\\u0087ÐQ(\\¦LKh\u0084Û\u0013 i^)½\u0006rxÅ,ÿ\u0003\u00adÉF b\u0082\u0087ÑîÓ{\u0014tå\"\"æ·K0\u008a.M2ÄÃgo¼ýÿÈºVKM\u0010ó\u0098ö\u0015\u0017¤í\u0001\u0098|RÕ\u001aT\u0011-\u0010\u001bï°U-\u0098:C\u00893r·6\u0099£\n0&%¤¼\u0080Æ<ëC\u0005Fý\"\u0097\u000f¶nbæ9\u000e\u001b!g\u0005\u009e*¾ÚXh3$íãæ5ÄkCÌ F7!\u0091Ö\u001e ?¼A!\u0003x\u009b\u001d9u,\"\u008d\u0000\u009c\u0090\u0080@\u009e\u00834ë\u008e¡%¶\u001c/\u001d\u0087(!\u0010@\u000bz7V?øó\u0017ÉA\u0017ç?ÅË\u0010ÖÖÏËX\u00879\u009d3\u0084{G÷Mp\u001e@_È\u0086\u0006¬YG\u001aWjB°íFã\u001f\u0086Å<îg§£6âg\u0010@mèAd\u008e)`ª¤Á8ê{¤ÌÆE>ï¨E\u0084/_±\u0015Äo\u007f\u0002'{\u0097Ü\u008d\u0004\u0010\u008a \u0016\u0084\"|Å±Ú\u0088UQ±v¤\n \u0097âÍ\nUÏ\u0097×ä¸\u008b\u001e\u0090É\u009dY»\u009bµ\u000e\u001bezè\u000fÞ\u0002#À\u000b[.\u0010\u008fUß{Sb«ÃV \u008f\u001aY3\u0086\u0093\u0010ÉQõ\u009a¬\u009e÷ÙâO¸ô§øH¨\u0010H@\u0095\bì\\µ/\u0000Xøâ-9wF".length();
      int var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         int var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     j = var7;
                     k = new String[21];
                     break _clinit_done;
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
         var6[0] = (byte)(var1 >>> 56);

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)(var1 << var7 * 8 >>> 56);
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
      }

      Object var5 = F[var4];
      if (!(var5 instanceof String)) {
         return var4;
      }

      int var6 = 0;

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
      }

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

   private static Field M(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = F[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      }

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
      }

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

   private static Method N(long var0, long var2) {
      int var4 = K(var0, var2);
      Object var5 = F[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      }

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

   private static MethodHandle j(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      int var8 = var2.charAt(0);
      MethodHandle var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 70 && var8 != 232 && var8 != 109 && var8 != 225) {
            var11 = N(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 36) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 90) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = M(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 70) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 232) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 109) {
               var9 = var0.findStaticGetter(var12, var18, var14);
            } else {
               var9 = var0.findStaticSetter(var12, var18, var14);
            }
         }

         return MethodHandles.dropArguments(var9, var3.parameterCount() - 2, long.class, long.class);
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
