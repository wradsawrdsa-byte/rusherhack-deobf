package org.rusherhack.client.api.ui;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1041;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public abstract class ElementHandlerBase<T extends ElementBase>
   implements Globals,
   IRenderable2D,
   IDraggable,
   IScrollable,
   ITypeable,
   ITickable,
   JsonSerializable {
   private final boolean ӣ;
   public boolean positionsInitialized;
   private static String[] Ө;
   private static final long a = C_D10D50.a(-8146349946877630030L, -1942525102147002264L, MethodHandles.lookup().lookupClass()).a(168819392490092L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final Object[] n = new Object[128];
   private static final String[] o = new String[128];

   public boolean consumeMouseScroll(double param1, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 87411081024955
      // 06: lxor
      // 07: lstore 7
      // 09: aload 0
      // 0a: astore 11
      // 0c: ldc2_w -1996611549681462209
      // 0f: lload 7
      // 11: invokedynamic L (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: aload 11
      // 18: ldc2_w -1996398398755730167
      // 1b: lload 7
      // 1d: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: dup
      // 23: ldc2_w -1992007241198149436
      // 26: lload 7
      // 28: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ldc2_w -1998363612516034400
      // 30: lload 7
      // 32: invokedynamic ¤ (Ljava/lang/Object;IJJ)Ljava/util/ListIterator; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: astore 10
      // 39: astore 9
      // 3b: aload 10
      // 3d: ldc2_w -1995938869814097054
      // 40: lload 7
      // 42: invokedynamic ¤ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ifeq da
      // 4a: aload 10
      // 4c: ldc2_w -1995567799724851096
      // 4f: lload 7
      // 51: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: checkcast org/rusherhack/client/api/ui/ElementBase
      // 59: astore 0
      // 5a: aload 11
      // 5c: aload 0
      // 5d: ldc2_w -1996206944419893397
      // 60: lload 7
      // 62: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: aload 9
      // 69: ifnull de
      // 6c: aload 9
      // 6e: ifnull a4
      // 71: goto 7f
      // 74: ldc2_w -1992684573808413668
      // 77: lload 7
      // 79: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: ifne a0
      // 82: goto 90
      // 85: ldc2_w -1992684573808413668
      // 88: lload 7
      // 8a: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 10
      // 92: goto 3d
      // 95: ldc2_w -1992684573808413668
      // 98: lload 7
      // 9a: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: aload 0
      // a1: instanceof org/rusherhack/core/interfaces/IScrollable
      // a4: aload 9
      // a6: ifnull cb
      // a9: ifeq 3b
      // ac: goto ba
      // af: ldc2_w -1992684573808413668
      // b2: lload 7
      // b4: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: aload 11
      // bc: aload 0
      // bd: dload 1
      // be: dload 3
      // bf: dload 5
      // c1: ldc2_w -1995458716850702174
      // c4: lload 7
      // c6: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;DDDJJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb: ifeq 3b
      // ce: bipush 3
      // cf: bipush 5
      // d0: iand
      // d1: dup
      // d2: dup
      // d3: pop2
      // d4: aload 9
      // d6: ifnull 47
      // d9: ireturn
      // da: bipush 0
      // db: bipush 1
      // dc: dup
      // dd: pop2
      // de: ireturn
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
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 106729537951934
      // 06: lxor
      // 07: lstore 6
      // 09: aload 0
      // 0a: astore 10
      // 0c: ldc2_w -6246578231116949190
      // 0f: lload 6
      // 11: invokedynamic L (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: aload 1
      // 17: ldc2_w -6250504221377467614
      // 1a: lload 6
      // 1c: invokedynamic ¤ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21: dup
      // 22: astore 9
      // 24: aload 10
      // 26: ldc2_w -6250290390175494567
      // 29: lload 6
      // 2b: invokedynamic ¤ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30: fstore 0
      // 31: dload 2
      // 32: fload 0
      // 33: f2d
      // 34: ddiv
      // 35: dstore 2
      // 36: dload 4
      // 38: fload 0
      // 39: f2d
      // 3a: ddiv
      // 3b: dstore 4
      // 3d: ldc2_w -6249336047166766140
      // 40: lload 6
      // 42: invokedynamic ¤ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: aload 9
      // 49: fconst_0
      // 4a: dup
      // 4b: ldc2_w -6249086617060540075
      // 4e: lload 6
      // 50: invokedynamic ¤ (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55: aload 9
      // 57: fload 0
      // 58: dup
      // 59: ldc2_w -6248940926474146861
      // 5c: lload 6
      // 5e: invokedynamic ¤ (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: aload 9
      // 65: aload 10
      // 67: aload 1
      // 68: dload 2
      // 69: dload 4
      // 6b: ldc2_w -6247490998884241634
      // 6e: lload 6
      // 70: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 75: ldc2_w -6247661950242537138
      // 78: lload 6
      // 7a: invokedynamic ¤ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7f: pop2
      // 80: pop2
      // 81: astore 8
      // 83: aload 8
      // 85: ifnonnull bd
      // 88: ldc2_w -6250700418694825900
      // 8b: lload 6
      // 8d: invokedynamic L (JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 92: ifeq b2
      // 95: goto a3
      // 98: ldc2_w -6242655808373196519
      // 9b: lload 6
      // 9d: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a2: athrow
      // a3: bipush 0
      // a4: goto b3
      // a7: ldc2_w -6242655808373196519
      // aa: lload 6
      // ac: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: athrow
      // b2: bipush 1
      // b3: ldc2_w -6242898347113756156
      // b6: lload 6
      // b8: invokedynamic L (ZJJ)V bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd: return
   }

   public float getScale() {
      long var1 = a ^ 64612631223019L;

      try {
         long var4 = 7716726606557227982L;
         if (this.ӣ) {
            return 1.0F;
         }
      } catch (class_151 var3) {
         long var10001 = 7712689566770936652L;
         throw b(var3);
      }

      long var5 = 7717408054500242405L;
      long var10002 = 7715584933394419149L;
      class_1041 var6 = Globals.mc.method_22683();
      var10002 = 7716100504255214442L;
      return 2.0F / (float)var6.method_4495();
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      long var6 = a ^ 97261121972364L;
      long var10002 = -2778514923995578773L;
      float var9 = this.getScale();
      var1 /= (double)var9;
      var3 /= (double)var9;
      long var10004 = -2777257384954926979L;
      return this.consumeMouseClick(var1, var3, var5);
   }

   public boolean consumeElementMouseScroll(T param1, double param2, double param4, double param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 68802752423021
      // 06: lxor
      // 07: lstore 8
      // 09: ldc2_w -3054305092678556183
      // 0c: lload 8
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/ui/ElementBase.τ ()Ljava/lang/String;
      // 13: astore 10
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 0
      // 1a: instanceof org/rusherhack/core/interfaces/IScrollable
      // 1d: aload 10
      // 1f: ifnull 5e
      // 22: ifeq 5a
      // 25: goto 36
      // 28: ldc2_w -3058227698354715190
      // 2b: lload 8
      // 2d: pop2
      // 2e: pop2
      // 2f: checkcast net/minecraft/class_151
      // 32: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35: athrow
      // 36: aload 0
      // 37: checkcast org/rusherhack/core/interfaces/IScrollable
      // 3a: dload 2
      // 3b: dload 4
      // 3d: dload 6
      // 3f: ldc2_w -3058548587464852221
      // 42: lload 8
      // 44: pop2
      // 45: pop2
      // 46: invokeinterface org/rusherhack/core/interfaces/IScrollable.mouseScrolled (DDD)Z 7
      // 4b: ireturn
      // 4c: ldc2_w -3058227698354715190
      // 4f: lload 8
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: bipush 0
      // 5b: bipush 1
      // 5c: dup
      // 5d: pop2
      // 5e: ireturn
   }

   public boolean deserialize(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 003: ldc2_w 34050889327617
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6192675816028890501
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/ui/ElementBase.τ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 6194907251593160040
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 021: ldc2_w 6194476245065331574
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 02a: dup
      // 02b: astore 0
      // 02c: ldc2_w 6192582079247783991
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 037: ifeq 14a
      // 03a: aload 0
      // 03b: ldc2_w 6194368145875781153
      // 03e: lload 2
      // 03f: pop2
      // 040: pop2
      // 041: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 046: checkcast com/google/gson/JsonElement
      // 049: dup
      // 04a: astore 5
      // 04c: aload 4
      // 04e: ifnull 095
      // 051: ldc2_w 6196867328752559455
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 05a: aload 4
      // 05c: ifnull 160
      // 05f: goto 06f
      // 062: ldc2_w 6188753444836804006
      // 065: lload 2
      // 066: pop2
      // 067: pop2
      // 068: checkcast net/minecraft/class_151
      // 06b: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06e: athrow
      // 06f: ifne 093
      // 072: goto 082
      // 075: ldc2_w 6188753444836804006
      // 078: lload 2
      // 079: pop2
      // 07a: pop2
      // 07b: checkcast net/minecraft/class_151
      // 07e: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 081: athrow
      // 082: aload 0
      // 083: goto 02c
      // 086: ldc2_w 6188753444836804006
      // 089: lload 2
      // 08a: pop2
      // 08b: pop2
      // 08c: checkcast net/minecraft/class_151
      // 08f: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 092: athrow
      // 093: aload 5
      // 095: ldc2_w 6188235396148386848
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 09e: dup
      // 09f: astore 5
      // 0a1: sipush 6019
      // 0a4: ldc2_w 4689532485077589506
      // 0a7: lload 2
      // 0a8: lxor
      // 0a9: pop2
      // 0aa: pop
      // 0ab: ldc_w "jfib"
      // 0ae: ldc2_w 6195616483052865941
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: checkcast java/lang/String
      // 0b7: aload 4
      // 0b9: ifnull 104
      // 0bc: ldc2_w 6193216789048224246
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast java/lang/String
      // 0c5: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0c8: ifne 0ec
      // 0cb: goto 0db
      // 0ce: ldc2_w 6188753444836804006
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: aload 0
      // 0dc: goto 02c
      // 0df: ldc2_w 6188753444836804006
      // 0e2: lload 2
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: checkcast net/minecraft/class_151
      // 0e8: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0eb: athrow
      // 0ec: aload 5
      // 0ee: sipush 6629
      // 0f1: ldc2_w 598409773366988901
      // 0f4: lload 2
      // 0f5: lxor
      // 0f6: pop2
      // 0f7: pop
      // 0f8: ldc_w "name"
      // 0fb: ldc2_w 6196296166058318647
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast java/lang/String
      // 104: ldc2_w 6192979586577887256
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: checkcast java/lang/String
      // 10d: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 110: ldc2_w 6193977740666547837
      // 113: lload 2
      // 114: pop2
      // 115: pop2
      // 116: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 119: astore 6
      // 11b: aload 1
      // 11c: aload 6
      // 11e: ldc2_w 6192491982858347974
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: checkcast java/lang/String
      // 127: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.getElement (Ljava/lang/String;)Ljava/util/Optional;
      // 12a: aload 1
      // 12b: aload 5
      // 12d: invokedynamic accept (Lorg/rusherhack/client/api/ui/ElementHandlerBase;Lcom/google/gson/JsonObject;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/api/ui/ElementHandlerBase.lambda$deserialize$0 (Lcom/google/gson/JsonObject;Lorg/rusherhack/client/api/ui/ElementBase;)V, (Lorg/rusherhack/client/api/ui/ElementBase;)V ]
      // 132: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/api/ui/ElementHandlerBase.lambda$deserialize$1 ()V, ()V ]
      // 137: ldc2_w 6195329667041985478
      // 13a: lload 2
      // 13b: pop2
      // 13c: pop2
      // 13d: checkcast java/lang/Runnable
      // 140: checkcast java/util/function/Consumer
      // 143: invokevirtual java/util/Optional.ifPresentOrElse (Ljava/util/function/Consumer;Ljava/lang/Runnable;)V
      // 146: aload 0
      // 147: goto 02c
      // 14a: aload 1
      // 14b: bipush 2
      // 14c: bipush 3
      // 14d: ixor
      // 14e: dup
      // 14f: dup
      // 150: pop2
      // 151: ldc2_w 6188926493522611843
      // 154: lload 2
      // 155: pop2
      // 156: pop2
      // 157: putfield org/rusherhack/client/api/ui/ElementHandlerBase.positionsInitialized Z
      // 15a: bipush 3
      // 15b: bipush 1
      // 15c: ishr
      // 15d: dup
      // 15e: dup
      // 15f: pop2
      // 160: ireturn
   }

   public boolean isElementHovered(T param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 003: ldc2_w 102764947764944
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w 513848336484185940
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/ui/ElementBase.τ ()Ljava/lang/String;
      // 013: astore 8
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 0
      // 01a: dup
      // 01b: dup_x1
      // 01c: ldc2_w 515847432935846784
      // 01f: lload 6
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual org/rusherhack/client/api/ui/ElementBase.getX ()D
      // 026: dstore 9
      // 028: ldc2_w 514304608504896312
      // 02b: lload 6
      // 02d: pop2
      // 02e: pop2
      // 02f: invokevirtual org/rusherhack/client/api/ui/ElementBase.getY ()D
      // 032: dstore 11
      // 034: aload 8
      // 036: ifnull 065
      // 039: instanceof org/rusherhack/client/api/ui/ScaledElementBase
      // 03c: ifeq 064
      // 03f: goto 050
      // 042: ldc2_w 518932075838199671
      // 045: lload 6
      // 047: pop2
      // 048: pop2
      // 049: checkcast net/minecraft/class_151
      // 04c: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04f: athrow
      // 050: aload 0
      // 051: checkcast org/rusherhack/client/api/ui/ScaledElementBase
      // 054: dup
      // 055: astore 15
      // 057: ldc2_w 513936534703507881
      // 05a: lload 6
      // 05c: pop2
      // 05d: pop2
      // 05e: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledWidth ()D
      // 061: goto 06f
      // 064: aload 0
      // 065: ldc2_w 516337008015294618
      // 068: lload 6
      // 06a: pop2
      // 06b: pop2
      // 06c: invokevirtual org/rusherhack/client/api/ui/ElementBase.getWidth ()D
      // 06f: dstore 13
      // 071: aload 0
      // 072: aload 8
      // 074: ifnull 0ae
      // 077: instanceof org/rusherhack/client/api/ui/ScaledElementBase
      // 07a: ifeq 0ad
      // 07d: goto 08e
      // 080: ldc2_w 518932075838199671
      // 083: lload 6
      // 085: pop2
      // 086: pop2
      // 087: checkcast net/minecraft/class_151
      // 08a: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08d: athrow
      // 08e: aload 0
      // 08f: checkcast org/rusherhack/client/api/ui/ScaledElementBase
      // 092: ldc2_w 516419276809891113
      // 095: lload 6
      // 097: pop2
      // 098: pop2
      // 099: invokevirtual org/rusherhack/client/api/ui/ScaledElementBase.getScaledHeight ()D
      // 09c: goto 0b8
      // 09f: ldc2_w 518932075838199671
      // 0a2: lload 6
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast net/minecraft/class_151
      // 0a9: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ac: athrow
      // 0ad: aload 0
      // 0ae: ldc2_w 513426312348621664
      // 0b1: lload 6
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: invokevirtual org/rusherhack/client/api/ui/ElementBase.getHeight ()D
      // 0b8: dstore 15
      // 0ba: dload 2
      // 0bb: dload 9
      // 0bd: dcmpl
      // 0be: aload 8
      // 0c0: ifnull 182
      // 0c3: iflt 17e
      // 0c6: goto 0d7
      // 0c9: ldc2_w 518932075838199671
      // 0cc: lload 6
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast net/minecraft/class_151
      // 0d3: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d6: athrow
      // 0d7: dload 2
      // 0d8: dload 9
      // 0da: dload 13
      // 0dc: dadd
      // 0dd: dcmpg
      // 0de: aload 8
      // 0e0: ifnull 182
      // 0e3: goto 0f4
      // 0e6: ldc2_w 518932075838199671
      // 0e9: lload 6
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast net/minecraft/class_151
      // 0f0: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f3: athrow
      // 0f4: ifgt 17e
      // 0f7: goto 108
      // 0fa: ldc2_w 518932075838199671
      // 0fd: lload 6
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: dload 4
      // 10a: dload 11
      // 10c: dcmpl
      // 10d: aload 8
      // 10f: ifnull 182
      // 112: goto 123
      // 115: ldc2_w 518932075838199671
      // 118: lload 6
      // 11a: pop2
      // 11b: pop2
      // 11c: checkcast net/minecraft/class_151
      // 11f: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 122: athrow
      // 123: iflt 17e
      // 126: goto 137
      // 129: ldc2_w 518932075838199671
      // 12c: lload 6
      // 12e: pop2
      // 12f: pop2
      // 130: checkcast net/minecraft/class_151
      // 133: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 136: athrow
      // 137: dload 4
      // 139: dload 11
      // 13b: dload 15
      // 13d: dadd
      // 13e: dcmpg
      // 13f: aload 8
      // 141: ifnull 182
      // 144: goto 155
      // 147: ldc2_w 518932075838199671
      // 14a: lload 6
      // 14c: pop2
      // 14d: pop2
      // 14e: checkcast net/minecraft/class_151
      // 151: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 154: athrow
      // 155: ifgt 17e
      // 158: goto 169
      // 15b: ldc2_w 518932075838199671
      // 15e: lload 6
      // 160: pop2
      // 161: pop2
      // 162: checkcast net/minecraft/class_151
      // 165: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 168: athrow
      // 169: bipush 4
      // 16a: bipush 5
      // 16b: ixor
      // 16c: dup
      // 16d: dup
      // 16e: pop2
      // 16f: ireturn
      // 170: ldc2_w 518932075838199671
      // 173: lload 6
      // 175: pop2
      // 176: pop2
      // 177: checkcast net/minecraft/class_151
      // 17a: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17d: athrow
      // 17e: bipush 0
      // 17f: bipush 1
      // 180: dup
      // 181: pop2
      // 182: ldc2_w 517686843677447738
      // 185: lload 6
      // 187: pop2
      // 188: pop2
      // 189: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 18c: ifne 1b0
      // 18f: ldc_w "OAO35"
      // 192: ldc2_w 519866172034128098
      // 195: lload 6
      // 197: pop2
      // 198: pop2
      // 199: checkcast java/lang/String
      // 19c: invokestatic org/rusherhack/client/api/ui/ElementBase.ԗ (Ljava/lang/String;)V
      // 19f: goto 1b0
      // 1a2: ldc2_w 518932075838199671
      // 1a5: lload 6
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: checkcast net/minecraft/class_151
      // 1ac: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1af: athrow
      // 1b0: ireturn
   }

   public abstract void moveElementToTop(T var1);

   public void renderElement(T param1, RenderContext param2, double param3, double param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 83744476584448
      // 06: lxor
      // 07: lstore 7
      // 09: ldc2_w -6056885156400915580
      // 0c: lload 7
      // 0e: invokedynamic L (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13: astore 9
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 0
      // 1a: aload 9
      // 1c: ifnull 42
      // 1f: instanceof org/rusherhack/client/api/render/IRenderable2D
      // 22: ifeq 4b
      // 25: goto 33
      // 28: ldc2_w -6060846030376141913
      // 2b: lload 7
      // 2d: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: athrow
      // 33: aload 0
      // 34: goto 42
      // 37: ldc2_w -6060846030376141913
      // 3a: lload 7
      // 3c: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41: athrow
      // 42: checkcast org/rusherhack/client/api/render/IRenderable2D
      // 45: astore 10
      // 47: aload 2
      // 48: goto 4c
      // 4b: return
      // 4c: ldc2_w -6052958032268990052
      // 4f: lload 7
      // 51: invokedynamic ¤ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: dup
      // 57: astore 11
      // 59: ldc2_w -6054024538161561222
      // 5c: lload 7
      // 5e: invokedynamic ¤ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63: aload 11
      // 65: aload 0
      // 66: ldc2_w -6054885338994466992
      // 69: lload 7
      // 6b: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 70: d2f
      // 71: aload 0
      // 72: ldc2_w -6056431044738648088
      // 75: lload 7
      // 77: invokedynamic ¤ (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c: d2f
      // 7d: ldc2_w -6054836883861502997
      // 80: lload 7
      // 82: invokedynamic ¤ (Ljava/lang/Object;FFJJ)Lorg/joml/Matrix3x2f; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 87: aload 11
      // 89: aload 10
      // 8b: aload 2
      // 8c: dload 3
      // 8d: dload 5
      // 8f: ldc2_w -6055511207158068874
      // 92: lload 7
      // 94: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: ldc2_w -6055663964499164176
      // 9c: lload 7
      // 9e: invokedynamic ¤ (Ljava/lang/Object;JJ)Lorg/joml/Matrix3x2fStack; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a3: pop
      // a4: pop2
      // a5: return
   }

   public boolean consumeElementCharTyped(T param1, char param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 29352105991496
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 3222828637958806732
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/ElementBase.τ ()Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: instanceof org/rusherhack/core/interfaces/ITypeable
      // 1b: aload 5
      // 1d: ifnull 55
      // 20: ifeq 51
      // 23: goto 33
      // 26: ldc2_w 3218906318493023471
      // 29: lload 3
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: checkcast org/rusherhack/core/interfaces/ITypeable
      // 37: iload 2
      // 38: ldc2_w 3223618767198505386
      // 3b: lload 3
      // 3c: pop2
      // 3d: pop2
      // 3e: invokeinterface org/rusherhack/core/interfaces/ITypeable.charTyped (C)Z 2
      // 43: ireturn
      // 44: ldc2_w 3218906318493023471
      // 47: lload 3
      // 48: pop2
      // 49: pop2
      // 4a: checkcast net/minecraft/class_151
      // 4d: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 50: athrow
      // 51: bipush 0
      // 52: bipush 1
      // 53: dup
      // 54: pop2
      // 55: ireturn
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      long var7 = a ^ 83482162247827L;
      long var10002 = -3931738142102573452L;
      float var10 = this.getScale();
      var1 /= (double)var10;
      var3 /= (double)var10;
      long var10004 = -3932336460746813787L;
      return this.consumeMouseScroll(var1, var3, var5);
   }

   public boolean isEnabled(T param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 40711218223267
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6245659086229661401
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/ElementBase.τ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: instanceof org/rusherhack/core/interfaces/IToggleable
      // 1b: aload 4
      // 1d: ifnull 84
      // 20: ifeq 80
      // 23: goto 33
      // 26: ldc2_w -6250743905153451772
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: checkcast org/rusherhack/core/interfaces/IToggleable
      // 37: dup
      // 38: pop
      // 39: ldc2_w -6246139546120385024
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: invokeinterface org/rusherhack/core/interfaces/IToggleable.isToggled ()Z 1
      // 44: aload 4
      // 46: ifnull 84
      // 49: goto 59
      // 4c: ldc2_w -6250743905153451772
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: ifne 80
      // 5c: goto 6c
      // 5f: ldc2_w -6250743905153451772
      // 62: lload 2
      // 63: pop2
      // 64: pop2
      // 65: checkcast net/minecraft/class_151
      // 68: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6b: athrow
      // 6c: bipush 3
      // 6d: bipush 4
      // 6e: iand
      // 6f: bipush 1
      // 70: dup
      // 71: pop2
      // 72: ireturn
      // 73: ldc2_w -6250743905153451772
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: checkcast net/minecraft/class_151
      // 7c: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7f: athrow
      // 80: aload 0
      // 81: instanceof org/rusherhack/core/interfaces/IHideable
      // 84: aload 4
      // 86: ifnull ed
      // 89: ifeq e9
      // 8c: goto 9c
      // 8f: ldc2_w -6250743905153451772
      // 92: lload 2
      // 93: pop2
      // 94: pop2
      // 95: checkcast net/minecraft/class_151
      // 98: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9b: athrow
      // 9c: aload 0
      // 9d: checkcast org/rusherhack/core/interfaces/IHideable
      // a0: dup
      // a1: pop
      // a2: ldc2_w -6245335604109132393
      // a5: lload 2
      // a6: pop2
      // a7: pop2
      // a8: invokeinterface org/rusherhack/core/interfaces/IHideable.isHidden ()Z 1
      // ad: aload 4
      // af: ifnull ed
      // b2: goto c2
      // b5: ldc2_w -6250743905153451772
      // b8: lload 2
      // b9: pop2
      // ba: pop2
      // bb: checkcast net/minecraft/class_151
      // be: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c1: athrow
      // c2: ifeq e9
      // c5: goto d5
      // c8: ldc2_w -6250743905153451772
      // cb: lload 2
      // cc: pop2
      // cd: pop2
      // ce: checkcast net/minecraft/class_151
      // d1: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d4: athrow
      // d5: bipush 5
      // d6: bipush 3
      // d7: ishr
      // d8: bipush 1
      // d9: dup
      // da: pop2
      // db: ireturn
      // dc: ldc2_w -6250743905153451772
      // df: lload 2
      // e0: pop2
      // e1: pop2
      // e2: checkcast net/minecraft/class_151
      // e5: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e8: athrow
      // e9: bipush 1
      // ea: dup
      // eb: dup
      // ec: pop2
      // ed: ireturn
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      long var5 = a ^ 47566889018217L;
      long var10002 = 1339196725188556174L;
      float var8 = this.getScale();
      var1 /= (double)var8;
      var3 /= (double)var8;
      long var10003 = 1341056974438405697L;
      this.consumeMouseMove(var1, var3);
   }

   @Override
   public boolean keyTyped(int param1, int param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 6061877091033
      // 06: lxor
      // 07: lstore 4
      // 09: aload 0
      // 0a: astore 9
      // 0c: ldc2_w 3109971539821566813
      // 0f: lload 4
      // 11: invokedynamic L (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: aload 9
      // 18: ldc2_w 3110039863855497835
      // 1b: lload 4
      // 1d: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: dup
      // 23: ldc2_w 3114446998343266214
      // 26: lload 4
      // 28: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ldc2_w 3109216698998364098
      // 30: lload 4
      // 32: invokedynamic ¤ (Ljava/lang/Object;IJJ)Ljava/util/ListIterator; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: astore 7
      // 39: bipush 2
      // 3a: bipush 5
      // 3b: iand
      // 3c: bipush 1
      // 3d: dup
      // 3e: pop2
      // 3f: istore 8
      // 41: astore 6
      // 43: aload 7
      // 45: ldc2_w 3111788127455200256
      // 48: lload 4
      // 4a: invokedynamic ¤ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f: ifeq e9
      // 52: aload 7
      // 54: ldc2_w 3110891490773667594
      // 57: lload 4
      // 59: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e: checkcast org/rusherhack/client/api/ui/ElementBase
      // 61: astore 0
      // 62: aload 9
      // 64: aload 0
      // 65: ldc2_w 3111502049289166857
      // 68: lload 4
      // 6a: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: aload 6
      // 71: ifnull eb
      // 74: aload 6
      // 76: ifnull ac
      // 79: goto 87
      // 7c: ldc2_w 3115018749939776382
      // 7f: lload 4
      // 81: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 86: athrow
      // 87: ifne a8
      // 8a: goto 98
      // 8d: ldc2_w 3115018749939776382
      // 90: lload 4
      // 92: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 97: athrow
      // 98: aload 7
      // 9a: goto 45
      // 9d: ldc2_w 3115018749939776382
      // a0: lload 4
      // a2: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a7: athrow
      // a8: aload 0
      // a9: instanceof org/rusherhack/core/interfaces/ITypeable
      // ac: aload 6
      // ae: ifnull d7
      // b1: ifeq 43
      // b4: goto c2
      // b7: ldc2_w 3115018749939776382
      // ba: lload 4
      // bc: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c1: athrow
      // c2: aload 0
      // c3: checkcast org/rusherhack/core/interfaces/ITypeable
      // c6: pop
      // c7: aload 9
      // c9: aload 0
      // ca: iload 1
      // cb: iload 2
      // cc: iload 3
      // cd: ldc2_w 3108518226047717900
      // d0: lload 4
      // d2: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;IIIJJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d7: ifeq 43
      // da: bipush 2
      // db: bipush 3
      // dc: ixor
      // dd: dup
      // de: dup
      // df: pop2
      // e0: dup
      // e1: istore 8
      // e3: aload 6
      // e5: ifnull 4f
      // e8: ireturn
      // e9: iload 8
      // eb: ireturn
   }

   public JsonElement serialize() {
      long var1 = a ^ 102558111371388L;
      long var10000 = -2193940872248667656L;
      String var10 = ElementBase.τ();
      JsonArray var4 = new JsonArray();
      long var10002 = -2194295344720607026L;
      List var10001 = this.getElements();
      var10002 = -2188777728163275786L;
      Iterator var5 = var10001.iterator();
      String var3 = var10;

      label37:
      while (true) {
         long var14 = -2194032392540902326L;
         boolean var11 = var5.hasNext();

         do {
            if (!var11) {
               return var4;
            }

            long var15 = -2194499053737315748L;
            ElementBase var8;
            ElementBase var12 = var8 = (ElementBase)var5.next();

            label32: {
               try {
                  if (var3 == null) {
                     break label32;
                  }

                  if (!(var12 instanceof JsonSerializable)) {
                     continue label37;
                  }
               } catch (class_151 var7) {
                  long var16 = -2188857406105275941L;
                  throw b(var7);
               }

               var12 = var8;
            }

            JsonSerializable var13 = var9 = (JsonSerializable)var12;
            int var17 = 5 >> 3;
            boolean var10003 = true;
            var10002 = -2189393033244932343L;
            var11 = var13.shouldSerialize((boolean)var17);
         } while (var3 == null);

         if (var11) {
            var10002 = -2189839701218889642L;
            JsonElement var18 = (JsonElement)var9.serialize();
            var10002 = -2190232676165835794L;
            var4.add(var18);
            if (var3 == null) {
               return var4;
            }
         }
      }
   }

   public boolean consumeElementMouseRelease(T param1, double param2, double param4, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 6509252916442
      // 06: lxor
      // 07: lstore 7
      // 09: ldc2_w -4239058453834664610
      // 0c: lload 7
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/ui/ElementBase.τ ()Ljava/lang/String;
      // 13: astore 9
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 0
      // 1a: instanceof org/rusherhack/core/interfaces/IClickable
      // 1d: aload 9
      // 1f: ifnull 60
      // 22: ifeq 5c
      // 25: goto 36
      // 28: ldc2_w -4235136939610237571
      // 2b: lload 7
      // 2d: pop2
      // 2e: pop2
      // 2f: checkcast net/minecraft/class_151
      // 32: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35: athrow
      // 36: aload 0
      // 37: checkcast org/rusherhack/core/interfaces/IClickable
      // 3a: dload 2
      // 3b: dload 4
      // 3d: iload 6
      // 3f: ldc2_w -4239856558304056362
      // 42: lload 7
      // 44: pop2
      // 45: pop2
      // 46: invokeinterface org/rusherhack/core/interfaces/IClickable.mouseReleased (DDI)V 6
      // 4b: goto 5c
      // 4e: ldc2_w -4235136939610237571
      // 51: lload 7
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: bipush 0
      // 5d: bipush 1
      // 5e: dup
      // 5f: pop2
      // 60: ireturn
   }

   public boolean consumeElementMouseMove(T param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 126829319912514
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -8236062847815434810
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/ui/ElementBase.τ ()Ljava/lang/String;
      // 13: astore 8
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 0
      // 1a: instanceof org/rusherhack/core/interfaces/IDraggable
      // 1d: aload 8
      // 1f: ifnull 5e
      // 22: ifeq 5a
      // 25: goto 36
      // 28: ldc2_w -8241108110628889115
      // 2b: lload 6
      // 2d: pop2
      // 2e: pop2
      // 2f: checkcast net/minecraft/class_151
      // 32: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35: athrow
      // 36: aload 0
      // 37: checkcast org/rusherhack/core/interfaces/IDraggable
      // 3a: dload 2
      // 3b: dload 4
      // 3d: ldc2_w -8234158659697737968
      // 40: lload 6
      // 42: pop2
      // 43: pop2
      // 44: invokeinterface org/rusherhack/core/interfaces/IDraggable.mouseMoved (DD)V 5
      // 49: goto 5a
      // 4c: ldc2_w -8241108110628889115
      // 4f: lload 6
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: bipush 0
      // 5b: bipush 1
      // 5c: dup
      // 5d: pop2
      // 5e: ireturn
   }

   public boolean consumeMouseClick(double param1, double param3, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 138951783316371
      // 06: lxor
      // 07: lstore 6
      // 09: aload 0
      // 0a: astore 10
      // 0c: ldc2_w -8475021058317272553
      // 0f: lload 6
      // 11: invokedynamic L (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: aload 10
      // 18: ldc2_w -8474807873006607583
      // 1b: lload 6
      // 1d: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: dup
      // 23: ldc2_w -8470489248865153300
      // 26: lload 6
      // 28: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d: ldc2_w -8472304448232081784
      // 30: lload 6
      // 32: invokedynamic ¤ (Ljava/lang/Object;IJJ)Ljava/util/ListIterator; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37: astore 9
      // 39: astore 8
      // 3b: aload 9
      // 3d: ldc2_w -8474313024443357878
      // 40: lload 6
      // 42: invokedynamic ¤ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: ifeq ec
      // 4a: aload 9
      // 4c: ldc2_w -8473979307642769856
      // 4f: lload 6
      // 51: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: checkcast org/rusherhack/client/api/ui/ElementBase
      // 59: astore 0
      // 5a: aload 10
      // 5c: aload 0
      // 5d: ldc2_w -8474581238643998397
      // 60: lload 6
      // 62: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: aload 8
      // 69: ifnull f0
      // 6c: aload 8
      // 6e: ifnull a4
      // 71: goto 7f
      // 74: ldc2_w -8471060961795515852
      // 77: lload 6
      // 79: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e: athrow
      // 7f: ifne a0
      // 82: goto 90
      // 85: ldc2_w -8471060961795515852
      // 88: lload 6
      // 8a: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8f: athrow
      // 90: aload 9
      // 92: goto 3d
      // 95: ldc2_w -8471060961795515852
      // 98: lload 6
      // 9a: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9f: athrow
      // a0: aload 0
      // a1: instanceof org/rusherhack/core/interfaces/IClickable
      // a4: aload 8
      // a6: ifnull d0
      // a9: ifeq 3b
      // ac: goto ba
      // af: ldc2_w -8471060961795515852
      // b2: lload 6
      // b4: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9: athrow
      // ba: aload 0
      // bb: checkcast org/rusherhack/core/interfaces/IClickable
      // be: pop
      // bf: aload 10
      // c1: aload 0
      // c2: dload 1
      // c3: dload 3
      // c4: iload 5
      // c6: ldc2_w -8470169083422867717
      // c9: lload 6
      // cb: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;DDIJJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0: ifeq 3b
      // d3: bipush 2
      // d4: bipush 3
      // d5: ixor
      // d6: aload 10
      // d8: aload 0
      // d9: ldc2_w -8474104687538950752
      // dc: lload 6
      // de: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e3: bipush 1
      // e4: dup
      // e5: pop2
      // e6: aload 8
      // e8: ifnull 47
      // eb: ireturn
      // ec: bipush 0
      // ed: bipush 1
      // ee: dup
      // ef: pop2
      // f0: ireturn
   }

   public void consumeMouseMove(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 73065654739737
      // 06: lxor
      // 07: lstore 5
      // 09: aload 0
      // 0a: astore 9
      // 0c: ldc2_w -7860873360337460579
      // 0f: lload 5
      // 11: invokedynamic L (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16: aload 9
      // 18: ldc2_w -7860660175654618197
      // 1b: lload 5
      // 1d: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22: ldc2_w -7855692314874484589
      // 25: lload 5
      // 27: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c: astore 8
      // 2e: astore 7
      // 30: aload 8
      // 32: ldc2_w -7860993444224737489
      // 35: lload 5
      // 37: invokedynamic ¤ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c: ifeq bf
      // 3f: aload 8
      // 41: ldc2_w -7859188677654150855
      // 44: lload 5
      // 46: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b: checkcast org/rusherhack/client/api/ui/ElementBase
      // 4e: astore 0
      // 4f: aload 9
      // 51: aload 0
      // 52: ldc2_w -7859342855169025591
      // 55: lload 5
      // 57: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c: aload 7
      // 5e: ifnull 86
      // 61: ifne 82
      // 64: goto 72
      // 67: ldc2_w -7855822581105573186
      // 6a: lload 5
      // 6c: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: athrow
      // 72: aload 8
      // 74: goto 32
      // 77: ldc2_w -7855822581105573186
      // 7a: lload 5
      // 7c: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: athrow
      // 82: aload 0
      // 83: instanceof org/rusherhack/core/interfaces/IDraggable
      // 86: aload 7
      // 88: ifnull ab
      // 8b: ifeq 30
      // 8e: goto 9c
      // 91: ldc2_w -7855822581105573186
      // 94: lload 5
      // 96: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b: athrow
      // 9c: aload 9
      // 9e: aload 0
      // 9f: dload 1
      // a0: dload 3
      // a1: ldc2_w -7862511664008919839
      // a4: lload 5
      // a6: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;DDJJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab: ifeq 30
      // ae: aload 7
      // b0: ifnull bf
      // b3: return
      // b4: ldc2_w -7855822581105573186
      // b7: lload 5
      // b9: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // be: athrow
      // bf: return
   }

   public void consumeMouseRelease(double var1, double var3, int var5) {
      long var6 = a ^ 45292675411189L;
      ElementHandlerBase var10 = this;
      String var10000 = d<"L">(-2520614937320985231L, var6);
      Iterator var9 = d<"¤">(d<"¤">(this, -2520546338400455609L, var6), -2515662574459902081L, var6);
      String var8 = var10000;

      while (d<"¤">(var9, -2520802622131269437L, var6)) {
         ElementBase var12;
         ElementBase var13 = var12 = (ElementBase)d<"¤">(var9, -2521199077591986475L, var6);

         label28: {
            try {
               var14 = var13 instanceof IClickable;
               if (var8 == null) {
                  break label28;
               }

               if (!var14) {
                  continue;
               }
            } catch (class_151 var11) {
               throw d<"L">(var11, -2515566337791324846L, var6);
            }

            var14 = d<"¤">(var10, var12, var1, var3, var5, -2517951272417778859L, var6);
         }

         if (var14 && var8 != null) {
            return;
         }
      }
   }

   @Override
   public boolean isHovered(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 127118291873353
      // 06: lxor
      // 07: lstore 5
      // 09: aload 0
      // 0a: astore 9
      // 0c: ldc2_w 6897439563732873165
      // 0f: lload 5
      // 11: pop2
      // 12: pop2
      // 13: invokestatic org/rusherhack/client/api/ui/ElementBase.τ ()Ljava/lang/String;
      // 16: aload 9
      // 18: ldc2_w 6897652989093164795
      // 1b: lload 5
      // 1d: pop2
      // 1e: pop2
      // 1f: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.getElements ()Ljava/util/List;
      // 22: ldc2_w 6893542748224693699
      // 25: lload 5
      // 27: pop2
      // 28: pop2
      // 29: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2e: astore 8
      // 30: astore 7
      // 32: aload 8
      // 34: ldc2_w 6897286960516928127
      // 37: lload 5
      // 39: pop2
      // 3a: pop2
      // 3b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 40: ifeq e5
      // 43: aload 8
      // 45: ldc2_w 6899158831648197737
      // 48: lload 5
      // 4a: pop2
      // 4b: pop2
      // 4c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 51: checkcast org/rusherhack/client/api/ui/ElementBase
      // 54: astore 0
      // 55: aload 9
      // 57: aload 0
      // 58: ldc2_w 6899005274756060313
      // 5b: lload 5
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast org/rusherhack/client/api/ui/ElementBase
      // 62: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.isEnabled (Lorg/rusherhack/client/api/ui/ElementBase;)Z
      // 65: aload 7
      // 67: ifnull e9
      // 6a: aload 7
      // 6c: ifnull ab
      // 6f: goto 80
      // 72: ldc2_w 6893519073400917998
      // 75: lload 5
      // 77: pop2
      // 78: pop2
      // 79: checkcast net/minecraft/class_151
      // 7c: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7f: athrow
      // 80: ifne a7
      // 83: goto 94
      // 86: ldc2_w 6893519073400917998
      // 89: lload 5
      // 8b: pop2
      // 8c: pop2
      // 8d: checkcast net/minecraft/class_151
      // 90: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 93: athrow
      // 94: aload 8
      // 96: goto 34
      // 99: ldc2_w 6893519073400917998
      // 9c: lload 5
      // 9e: pop2
      // 9f: pop2
      // a0: checkcast net/minecraft/class_151
      // a3: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a6: athrow
      // a7: aload 0
      // a8: instanceof org/rusherhack/core/interfaces/IClickable
      // ab: aload 7
      // ad: ifnull d6
      // b0: ifeq 32
      // b3: goto c4
      // b6: ldc2_w 6893519073400917998
      // b9: lload 5
      // bb: pop2
      // bc: pop2
      // bd: checkcast net/minecraft/class_151
      // c0: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c3: athrow
      // c4: aload 0
      // c5: checkcast org/rusherhack/core/interfaces/IClickable
      // c8: dload 1
      // c9: dload 3
      // ca: ldc2_w 6898814173676228662
      // cd: lload 5
      // cf: pop2
      // d0: pop2
      // d1: invokeinterface org/rusherhack/core/interfaces/IHoverable.isHovered (DD)Z 5
      // d6: ifeq 32
      // d9: bipush 3
      // da: bipush 1
      // db: ishr
      // dc: dup
      // dd: dup
      // de: pop2
      // df: aload 7
      // e1: ifnull 40
      // e4: ireturn
      // e5: bipush 0
      // e6: bipush 1
      // e7: dup
      // e8: pop2
      // e9: ireturn
   }

   public Optional<T> getElement(String var1) {
      long var2 = a ^ 93583829773706L;
      long var10000 = -2559304366304891890L;
      String var8 = ElementBase.τ();
      long var10002 = -2559658289155492552L;
      List var10001 = this.getElements();
      var10002 = -2564256712111905280L;
      Iterator var5 = var10001.iterator();
      String var4 = var8;

      label26:
      while (true) {
         long var14 = -2559395396937576004L;
         if (!var5.hasNext()) {
            var10000 = -2564678522799797067L;
            return Optional.empty();
         }

         long var15 = -2558718694885929046L;
         Object var9 = var5.next();

         do {
            ElementBase var7;
            boolean var10 = (var7 = (ElementBase)var9) instanceof INamed;
            if (var4 != null) {
               if (!var10) {
                  continue label26;
               }

               INamed var11 = (INamed)var7;
               long var16 = -2561412959298894051L;
               String var12 = var11.getName();
               var10002 = -2558626040785905796L;
               var10 = var12.equalsIgnoreCase(var1);
            }

            if (!var10) {
               continue label26;
            }

            long var17 = -2560555077374491915L;
            var9 = Optional.of(var7);
         } while (var4 == null);

         return (Optional<T>)var9;
      }
   }

   @Override
   public boolean charTyped(char param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 103071368540827
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w 246165939252015903
      // 0e: lload 2
      // 0f: invokedynamic L (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: aload 5
      // 16: ldc2_w 246375241283037737
      // 19: lload 2
      // 1a: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f: dup
      // 20: ldc2_w 250764749501958116
      // 23: lload 2
      // 24: invokedynamic ¤ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29: ldc2_w 244443562556243840
      // 2c: lload 2
      // 2d: invokedynamic ¤ (Ljava/lang/Object;IJJ)Ljava/util/ListIterator; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32: astore 7
      // 34: astore 4
      // 36: bipush 3
      // 37: bipush 2
      // 38: ishr
      // 39: bipush 1
      // 3a: dup
      // 3b: pop2
      // 3c: istore 6
      // 3e: aload 7
      // 40: ldc2_w 246874367608745026
      // 43: lload 2
      // 44: invokedynamic ¤ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 49: ifeq da
      // 4c: aload 7
      // 4e: ldc2_w 247209149582059336
      // 51: lload 2
      // 52: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 57: checkcast org/rusherhack/client/api/ui/ElementBase
      // 5a: astore 0
      // 5b: aload 5
      // 5d: aload 0
      // 5e: ldc2_w 246605741766395979
      // 61: lload 2
      // 62: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67: aload 4
      // 69: ifnull dc
      // 6c: aload 4
      // 6e: ifnull a1
      // 71: goto 7e
      // 74: ldc2_w 250122616363176764
      // 77: lload 2
      // 78: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d: athrow
      // 7e: ifne 9d
      // 81: goto 8e
      // 84: ldc2_w 250122616363176764
      // 87: lload 2
      // 88: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d: athrow
      // 8e: aload 7
      // 90: goto 40
      // 93: ldc2_w 250122616363176764
      // 96: lload 2
      // 97: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9c: athrow
      // 9d: aload 0
      // 9e: instanceof org/rusherhack/core/interfaces/ITypeable
      // a1: aload 4
      // a3: ifnull c8
      // a6: ifeq 3e
      // a9: goto b6
      // ac: ldc2_w 250122616363176764
      // af: lload 2
      // b0: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b5: athrow
      // b6: aload 0
      // b7: checkcast org/rusherhack/core/interfaces/ITypeable
      // ba: pop
      // bb: aload 5
      // bd: aload 0
      // be: iload 1
      // bf: ldc2_w 250001240422890535
      // c2: lload 2
      // c3: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;CJJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c8: ifeq 3e
      // cb: bipush 5
      // cc: bipush 2
      // cd: ishr
      // ce: dup
      // cf: dup
      // d0: pop2
      // d1: dup
      // d2: istore 6
      // d4: aload 4
      // d6: ifnull 49
      // d9: ireturn
      // da: iload 6
      // dc: ireturn
   }

   public boolean consumeElementMouseClick(T param1, double param2, double param4, int param6) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 40076325079704
      // 06: lxor
      // 07: lstore 7
      // 09: ldc2_w 4281224855702637340
      // 0c: lload 7
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/ui/ElementBase.τ ()Ljava/lang/String;
      // 13: astore 9
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 0
      // 1a: instanceof org/rusherhack/core/interfaces/IClickable
      // 1d: aload 9
      // 1f: ifnull 5e
      // 22: ifeq 5a
      // 25: goto 36
      // 28: ldc2_w 4286271245949758271
      // 2b: lload 7
      // 2d: pop2
      // 2e: pop2
      // 2f: checkcast net/minecraft/class_151
      // 32: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35: athrow
      // 36: aload 0
      // 37: checkcast org/rusherhack/core/interfaces/IClickable
      // 3a: dload 2
      // 3b: dload 4
      // 3d: iload 6
      // 3f: ldc2_w 4279842910555424263
      // 42: lload 7
      // 44: pop2
      // 45: pop2
      // 46: invokeinterface org/rusherhack/core/interfaces/IClickable.mouseClicked (DDI)Z 6
      // 4b: ireturn
      // 4c: ldc2_w 4286271245949758271
      // 4f: lload 7
      // 51: pop2
      // 52: pop2
      // 53: checkcast net/minecraft/class_151
      // 56: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 59: athrow
      // 5a: bipush 0
      // 5b: bipush 1
      // 5c: dup
      // 5d: pop2
      // 5e: ireturn
   }

   public boolean consumeElementKeyTyped(T param1, int param2, int param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 14306060653131
      // 06: lxor
      // 07: lstore 5
      // 09: ldc2_w 2574614378281014223
      // 0c: lload 5
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/ui/ElementBase.τ ()Ljava/lang/String;
      // 13: astore 7
      // 15: aload 0
      // 16: aload 1
      // 17: astore 0
      // 18: astore 1
      // 19: aload 0
      // 1a: instanceof org/rusherhack/core/interfaces/ITypeable
      // 1d: aload 7
      // 1f: ifnull 5d
      // 22: ifeq 59
      // 25: goto 36
      // 28: ldc2_w 2569529593115014124
      // 2b: lload 5
      // 2d: pop2
      // 2e: pop2
      // 2f: checkcast net/minecraft/class_151
      // 32: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 35: athrow
      // 36: aload 0
      // 37: checkcast org/rusherhack/core/interfaces/ITypeable
      // 3a: iload 2
      // 3b: iload 3
      // 3c: iload 4
      // 3e: ldc2_w 2573410772293353683
      // 41: lload 5
      // 43: pop2
      // 44: pop2
      // 45: invokeinterface org/rusherhack/core/interfaces/ITypeable.keyTyped (III)Z 4
      // 4a: ireturn
      // 4b: ldc2_w 2569529593115014124
      // 4e: lload 5
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_151
      // 55: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 58: athrow
      // 59: bipush 0
      // 5a: bipush 1
      // 5b: dup
      // 5c: pop2
      // 5d: ireturn
   }

   public abstract void initialize();

   public void renderElements(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 003: ldc2_w 102427319961769
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w 8743894841561303341
      // 00c: lload 6
      // 00e: invokedynamic L (JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: astore 8
      // 015: aload 0
      // 016: astore 11
      // 018: aload 11
      // 01a: ldc2_w 8741226005649114295
      // 01d: lload 6
      // 01f: invokedynamic ¤ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/IRenderer2D; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 024: dup
      // 025: astore 9
      // 027: ldc2_w 8741650861580966993
      // 02a: lload 6
      // 02c: invokedynamic ¤ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: dup
      // 032: istore 10
      // 034: ifne 068
      // 037: aload 9
      // 039: aload 1
      // 03a: ldc2_w 8739304686256462138
      // 03d: lload 6
      // 03f: invokedynamic ¤ (Ljava/lang/Object;JJ)Lnet/minecraft/class_332; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 044: aload 11
      // 046: ldc2_w 8739868569645052862
      // 049: lload 6
      // 04b: invokedynamic ¤ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/render/font/IFontRenderer; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 050: ldc2_w 8739366760455960628
      // 053: lload 6
      // 055: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05a: goto 068
      // 05d: ldc2_w 8739971371055261966
      // 060: lload 6
      // 062: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 067: athrow
      // 068: aload 11
      // 06a: ldc2_w 8744104178632822811
      // 06d: lload 6
      // 06f: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: ldc2_w 8740051112901673763
      // 077: lload 6
      // 079: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: dup
      // 07f: astore 0
      // 080: ldc2_w 8743803853929952415
      // 083: lload 6
      // 085: invokedynamic ¤ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ifeq 0f9
      // 08d: aload 0
      // 08e: ldc2_w 8745588958144490121
      // 091: lload 6
      // 093: invokedynamic ¤ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: checkcast org/rusherhack/client/api/ui/ElementBase
      // 09b: astore 12
      // 09d: aload 11
      // 09f: aload 12
      // 0a1: aload 8
      // 0a3: ifnull 0e7
      // 0a6: ldc2_w 8745460561170772601
      // 0a9: lload 6
      // 0ab: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b0: aload 8
      // 0b2: ifnull 0fb
      // 0b5: goto 0c3
      // 0b8: ldc2_w 8739971371055261966
      // 0bb: lload 6
      // 0bd: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c2: athrow
      // 0c3: ifne 0e3
      // 0c6: goto 0d4
      // 0c9: ldc2_w 8739971371055261966
      // 0cc: lload 6
      // 0ce: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d3: athrow
      // 0d4: aload 0
      // 0d5: goto 080
      // 0d8: ldc2_w 8739971371055261966
      // 0db: lload 6
      // 0dd: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: aload 11
      // 0e5: aload 12
      // 0e7: aload 1
      // 0e8: dload 2
      // 0e9: dload 4
      // 0eb: ldc2_w 8743410022616421111
      // 0ee: lload 6
      // 0f0: invokedynamic ¤ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;DDJJ)V bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f5: aload 0
      // 0f6: goto 080
      // 0f9: iload 10
      // 0fb: ifne 118
      // 0fe: aload 9
      // 100: ldc2_w 8740240319981432642
      // 103: lload 6
      // 105: invokedynamic ¤ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: goto 118
      // 10d: ldc2_w 8739971371055261966
      // 110: lload 6
      // 112: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/ElementHandlerBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 117: athrow
      // 118: return
   }

   @Override
   public void tick() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/ElementHandlerBase.a J
      // 03: ldc2_w 1316380012810
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: ldc2_w 70881195096322190
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/api/ui/ElementBase.τ ()Ljava/lang/String;
      // 14: aload 5
      // 16: ldc2_w 70386844515330488
      // 19: lload 1
      // 1a: pop2
      // 1b: pop2
      // 1c: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.getElements ()Ljava/util/List;
      // 1f: ldc2_w 65788403837991552
      // 22: lload 1
      // 23: pop2
      // 24: pop2
      // 25: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2a: astore 4
      // 2c: astore 3
      // 2d: aload 4
      // 2f: ldc2_w 70763868509883708
      // 32: lload 1
      // 33: pop2
      // 34: pop2
      // 35: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3a: ifeq b4
      // 3d: aload 4
      // 3f: ldc2_w 71440527624409898
      // 42: lload 1
      // 43: pop2
      // 44: pop2
      // 45: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4a: checkcast org/rusherhack/client/api/ui/ElementBase
      // 4d: astore 0
      // 4e: aload 5
      // 50: aload 0
      // 51: ldc2_w 71285813238615002
      // 54: lload 1
      // 55: pop2
      // 56: pop2
      // 57: checkcast org/rusherhack/client/api/ui/ElementBase
      // 5a: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.isEnabled (Lorg/rusherhack/client/api/ui/ElementBase;)Z
      // 5d: aload 3
      // 5e: ifnull 9e
      // 61: ifne 86
      // 64: goto 74
      // 67: ldc2_w 65796689491677357
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast net/minecraft/class_151
      // 70: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 73: athrow
      // 74: aload 4
      // 76: goto 2f
      // 79: ldc2_w 65796689491677357
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: checkcast net/minecraft/class_151
      // 82: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 85: athrow
      // 86: aload 0
      // 87: aload 3
      // 88: ifnull a2
      // 8b: instanceof org/rusherhack/core/interfaces/ITickable
      // 8e: goto 9e
      // 91: ldc2_w 65796689491677357
      // 94: lload 1
      // 95: pop2
      // 96: pop2
      // 97: checkcast net/minecraft/class_151
      // 9a: invokestatic org/rusherhack/client/api/ui/ElementHandlerBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9d: athrow
      // 9e: ifeq 2d
      // a1: aload 0
      // a2: checkcast org/rusherhack/core/interfaces/ITickable
      // a5: ldc2_w 70034609915145058
      // a8: lload 1
      // a9: pop2
      // aa: pop2
      // ab: invokeinterface org/rusherhack/core/interfaces/ITickable.tick ()V 1
      // b0: aload 3
      // b1: ifnonnull 2d
      // b4: return
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = a ^ 87999117705464L;
      long var10002 = 3532144925080147487L;
      float var9 = this.getScale();
      var1 /= (double)var9;
      var3 /= (double)var9;
      long var10004 = 3532077174161204619L;
      this.consumeMouseRelease(var1, var3, var5);
   }

   @Override
   public boolean shouldSerialize(boolean var1) {
      long var2 = a ^ 116448696205634L;
      long var10001 = -1107871438969312320L;
      return this.positionsInitialized;
   }

   public abstract void setDefaultPositions();

   public ElementHandlerBase(boolean var1) {
      long var2 = a ^ 15673569894063L;
      int var10003 = 3 >> 2;
      super();
      boolean var10005 = true;
      long var10004 = 3408498563214357549L;
      this.positionsInitialized = (boolean)var10003;
      this.ӣ = var1;
   }

   public abstract List<T> getElements();

   public static void Յ(String[] var0) {
      Ө = var0;
   }

   public static String[] È() {
      return Ө;
   }

   static {
      long var9 = a ^ 41661083306188L;
      b();
      d<"L">(null, -5102036464410766934L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[2];
      int var5 = 0;
      String var4 = "¹\u0012Øa\u0088°§k\n\u0001i¨;$\u0090ì\u0010\u0080(\u001ak$Õv·(t[ª~\u0098-e";
      int var6 = "¹\u0012Øa\u0088°§k\n\u0001i¨;$\u0090ì\u0010\u0080(\u001ak$Õv·(t[ª~\u0098-e".length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var13 = a(var8).intern();
         byte var10001 = -1;
         var7[var5++] = var13;
         if ((var2 += var3) >= var6) {
            g = var7;
            h = new String[2];
            return;
         }

         var3 = var4.charAt(var2);
      }
   }

   private static class_151 b(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7276;
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/ui/ElementHandlerBase", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = g[var5].getBytes("ISO-8859-1");
         h[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return h[var5];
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
         throw new RuntimeException("org/rusherhack/client/api/ui/ElementHandlerBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (o[var4] != null) {
         return var4;
      } else {
         Object var5 = n[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 61;
               case 1 -> 4;
               case 2 -> 10;
               case 3 -> 36;
               case 4 -> 1;
               case 5 -> 16;
               case 6 -> 51;
               case 7 -> 21;
               case 8 -> 8;
               case 9 -> 6;
               case 10 -> 45;
               case 11 -> 20;
               case 12 -> 62;
               case 13 -> 42;
               case 14 -> 3;
               case 15 -> 40;
               case 16 -> 23;
               case 17 -> 34;
               case 18 -> 47;
               case 19 -> 48;
               case 20 -> 11;
               case 21 -> 28;
               case 22 -> 37;
               case 23 -> 0;
               case 24 -> 53;
               case 25 -> 5;
               case 26 -> 12;
               case 27 -> 7;
               case 28 -> 30;
               case 29 -> 50;
               case 30 -> 46;
               case 31 -> 35;
               case 32 -> 25;
               case 33 -> 22;
               case 34 -> 33;
               case 35 -> 32;
               case 36 -> 31;
               case 37 -> 57;
               case 38 -> 49;
               case 39 -> 41;
               case 40 -> 24;
               case 41 -> 43;
               case 42 -> 38;
               case 43 -> 55;
               case 44 -> 58;
               case 45 -> 26;
               case 46 -> 27;
               case 47 -> 52;
               case 48 -> 19;
               case 49 -> 17;
               case 50 -> 54;
               case 51 -> 63;
               case 52 -> 59;
               case 53 -> 60;
               case 54 -> 29;
               case 55 -> 9;
               case 56 -> 56;
               case 57 -> 15;
               case 58 -> 44;
               case 59 -> 18;
               case 60 -> 14;
               case 61 -> 13;
               case 62 -> 39;
               default -> 2;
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

            o[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      n[0] = "32x\u0010\u001f\u0016/(zL\u0005\u0002?+1]\u0001\n9.k\u0010\f\u00135njWC&0%r[\u0003\u0017\u0014!qZ\u0001\u0006.\u0002~M\b";
      n[1] = float.class;
      o[1] = "java/lang/Float";
      n[2] = double.class;
      o[2] = "java/lang/Double";
      n[3] = boolean.class;
      o[3] = "java/lang/Boolean";
      n[4] = "%'%\u001fj>;/?P\b\"<2\u001a\n!9.2<\f";
      n[5] = "\u0016 rE\u0015c\u001d/c\ntm\u0016$gP";
      n[6] = "f8d\u0019\u0001vx0~Vcj\u007f-";
      n[7] = int.class;
      o[7] = "java/lang/Integer";
      n[8] = "8\u0003iX!.$\u0019k\u0004;:4\u001a \u0015?22\u001fzX2+>_{\u001f}\u001e;\u0014c\u0013=/\u0015\u0010}\u0013";
      n[9] = void.class;
      o[9] = "java/lang/Void";
      n[10] = "+/Hk\tG+/_7\u0005H1d_)\u0005]6\u0015\rpU";
      n[11] = "Xt\u0013T\u001biS{\u0002\u001bfq@|\u000bR";
      n[12] = "]\u0001R\rT<A\u001bPQN(Q\u0018\u001b@I;W]\\MR,@\u0015T@C:\u001c:aZV,S\u0011YF";
      n[13] = "l^>\u0006p\tpD<Zj\u001d`GwKm\u000ef\u00020Fv\u0019qJ8Kg\u000f-e\u001dZc\u001bdM;Dg";
      n[14] = "\u00036o`':\u001f,m<=.\u000f/&-:=\tja !*\u001e\"i-0<B\r[-' \u0000(i,9*";
      n[15] = "\u007f\u001e*\u0019\u0000\u0014c\u0004(E\u001a\u0000s\u0007cT\u001d\u0013uB$Y\u0006\u0004b\n,T\u0017\u0012>%\u000e[\u001b\u0002{\r/[\u0017";
      n[16] = char.class;
      o[16] = "java/lang/Character";
      n[17] = ">+lb\t] #v-n\\18{wHZ";
      n[18] = "\u0016&e;ZM\u0016&rgVB\fmryVW\u000b\u001c %\u0003\u0015";
      n[19] = "\u0003,\u0015Y4O\u0003,\u0002\u00058@\u0019g\u0002\u001b8U\u001e\u0016RFi";
      n[20] = "J9[\u0014k-V#YHq9F \u0012Yu1@%H\u0014x(Le{Vv:D'O";
      n[21] = ";-,\u0013g+'7.O}?74e^y711?\u0013t.=q9X{:1-etG;:;.Ot<8:yy";
      n[22] = "\u00140n!F;\b*l}\\/\u0018)'lX'\u001e,}!U>\u0012l{jZ*\u001e0'Ff+\u0015&l}Q<I\u0006";
      n[23] = "7Odu\u0019 7Os)\u0015/-\u0004s7\u0015:*u#hF";
      n[24] = "72\u001eLF{+(\u001c\u0010\\o;+W\u0001Xg=.\rLU~1n\u000b\u0007Zj=2W\u0004[`,n0$[`,\u0012\u001c\fPk*%\u000b";
      n[25] = "P7K<;xL-I`!l\\.\u0002q%dZ+X<(}Vk^w'iZ7\u0002@,c[ ^Q&cK Tf";
      n[26] = "a)M*E`}3Ov_tm0\u0004gXgkuCjCp|=KgRf \u0012~mT~o9Fa";
      n[27] = ";h\u001fnY09vV\rR+&s\u0000sKm2I\f!P4";
      n[28] = "\u001f\u001f\u0013\u0003\u000f`\u0003\u0005\u0011_\u0015t\u0013\u0006ZN\u0012g\u0015C\u0007H\ta\u0019\u0003\u0013\u0003.p\u0004\u0019\u001dC\u001a";
      n[29] = "\u0005N\u001e2^[\u0007PWQU@\u0018U\u0001/L\u0006\f";
      n[30] = "ti8iVU\u0001I3fG\u001a|Q aNS\u0014";
      n[31] = "~]\u0000m'[bG\u00021=OrDI :\\t\u0001\u000e-!KcI\u0006 0]?f)\"8Ku";
      n[32] = "\u000b]S5\u001c-\u0015UIz}(\u0015UJ:S4";
      n[33] = "\u0013*\u001676W\u001f\"\u0017|\u007f_\u0003*\u00157\u001bK\u001f+>u4U\u0015+\u000f";
      n[34] = "y}X\u0000$JegZ\\>^ud\u0011M9Ms!V@\"Zdi^M3L8FwG2ZwmSK";
      n[35] = "nT6rc.rN4.y:bM\u007f?~)d\b82e>s@0?t(/o\u00053v<mC0>}>";
      n[36] = "e>`so2y$b/u&i')>r5obf3t*k8n2siK\"n0|3c#i";
      n[37] = "50/[:\u000b98.\u0010s\u0003%0,[\u0017\u001791\u0003\u0007/\u0005/";
      n[38] = "<]](t\b0U\\c=\u0000,]^(Y\u00140\\\u007fdy\u0002<F";
      n[39] = "\u0002\u0016Wo\u000fq\u001c\u001eM Gq\u0006\u0014UgNjF4N`Rq\u0005\u0012S";
      n[40] = "=\u0003Lt\u000eV6\f];rO9\f[wL_";
      n[41] = "J\u007f~^8(Ve|\u0002\"<Ff7\u0013&4@cm^+-L#k\u0015$9@\u007f748<R@v\u0014/";
      n[42] = "`|M-\u000eZ|fOq\u0014Nle\u0004`\u0013]j Yf\u000eFnbCy\u0019\u0001F]Oq\u0015NcgPb\u001eCj";
      n[43] = "\u0014s/\bg'\bi-T}3\u0018jfEy;\u001eo<\bt\"\u0012/=O;\u0001\u0018`$Cq\u0017\u0017d%C{&9`;C";
      n[44] = ">d\u00007F|\"~\u0002k\\h2}Iz[{48\u000ew@l#p\u0006zQz\u007f_/vBl#w\u0005uQ";
      n[45] = "/j/\u00101<{vy\u0010W0/rI\u000513/t~\u0012W1\"1,W1:!~ah";
      n[46] = "\u0011:l\u0002uTM&8A\u0011Ԯ,u+\u0004j\u0000\u0015unC.1\u0012##\u0006wN\u0017t/\u001b\u0011";
      n[47] = "\u0011#\u0014oo\u0013\u000e8\u0004t\n\u001c\u0005>jvu\u0005\u0004)\rr2D\fRTz{\r\u000f-Q-w\u0010i";
      n[48] = "mx4!s\\f{{lLPnwjxLU>bj/#Eb&g\u001e,\u0002j}o},Gx&\u000b %K{~t%rGf\u0018";
      n[49] = "B7&V`3I-\u007f\u000f\u001a7X58_{3Y\\/\u0002`9\u00133?^$4\"";
      n[50] = "Y3\u001b\"\u0012\u0010\u001an\r\"y\t\u0004\"\u001a\u0018D\u001d\u0002)\u0016v\u0006\r]0w";
      n[51] = ".KH\u0005Zy3@PV7y2HS[[Y?UOVSc B.\u0005\u0006y;]Q\u000f[:-/\u0014\u000eLk P\u001eS\u000f}R";
      n[52] = "\b.\\&%`\fi\u001d.^h\u0000-e0\u001c|\n7k!<j\u0006-,2\"n\\=C.3:\u0004Q";
      n[53] = "_<l={1B7tn\u00161N\"knr+Q5\n<f5Y#p`'*RX";
      n[54] = "\u00150+5>\u000eM;8W*\n\u0015%'2, \u00173?:'\u001169',,&\u0017?14AP\u0003`&3$\f\u001f4eWx\u0016K4;:|SN$Zn:U\u0019?7j\u007fP\t^g8&\u0014\u00120%(y\rsdk,(\u001f\fn6o>m";
      n[55] = "mL\u0003\n,xd\b\u0018\u0016Glc\b\u0001\u0001\u001cb~\u0012\u001e\b*e\u0004L\u0001T-hiHDQ=\t=\u000eB\u0006&d9KG\u0016G0\u007fM\u0010\r*4:H\u0000l}8\u007f\u001c\b\u0013we<\nz";
      n[56] = "U\u0019mX\u007f\u001d\u0001\u0005;X\u0019\u0011U\u0001\u001fG\u007f\u0002b\u00107Lt\u0004U\u0007Q@!\u0017]\u00192@d\u0005\u0006}";
      n[57] = "\u0000Y~\n\u0005.XRmh\u0011*\u0000Lr\r\u0017\u0000\u0002Zj\u0005\u001c1-Wf\u0012&<\u001eZchG=XKk\r\u001b!\f\b\u000f\u0002\u0015'\fR?\u0017\u001e*\u001975Y\u0001$\u0014H?\u0004B2f";
      n[58] = "h\u0010\u0011G?%+M\u0007GT&(\u001e\u0007\u0014( .s\u0016F&(?I\u0014E1(T";
      n[59] = "\u0006\t]RtF^\u0002N0a%_W\u001cU3C\u0003\u0001LZ\u000b\u001aPWI\bmF\u0006\u0007F0";
      n[60] = "\u001dH\u001a\u0013n?\u0002QU\u0004\u0011/\u001dT\u0017\u0019\u0011'\u001c]\u0010\u0017l8\u0005\u0012\u0007h";
      n[61] = "cF\u000b\u0013d';M\u0018qc#~I\u0006\u0010|\"~i\u001c\u0010g%lL\u001b\u0003v(\u0005\u0012K\nr6z\u0018\u0016Id";
      n[62] = "\b\f\u0001\u007fpQ\u0006\u000e@3\u001aǏjS\u00004sY\u0015Y]we+T\u0000@7|TQWL*\u001a";
      n[63] = "[c,ZG$P`c\u0017x/So\u0013[\u00113Mel^F?P\u0003";
      n[64] = "wIR\u0019[\rrEW\u00194YyS\u0013N\u007fX\u007fE\u000bNX<'UPIUQ#\u0010UY4\u0005e\u0016\u0002BY\u0001 \u0013\u0012#\tSyW\tMKC&Nh\u0019\u0005Gw\\\u0017\u0013X\u0004a.";
      n[65] = "\u0016b\u001cfo\u0018\t{Sq\u0010\u0002\u001d\u0006Vmo\u001f\b|\n,p\u0014sc\tlk\u001a\u000e|\u0010#|e";
      n[66] = "yUN\"T,'M\u000f+%7$[j4]9%*\u000b*B-(DI:\u001d4I\u0017Y\"\\5'UI}ETtEQ<D:6U\u000e%%nxQ_7Zd%\u0012IE";
      n[67] = "\u0016\u0014\u00068a;N\u001f\u0015ZՓX\u0014E\u0019(#\"\n\u0001M<\u001ef\u0019\u000b\u000f<acN\u0007\u0012Z";
      n[68] = "|\\n\u001dv\u001d$W}\u007fb\u0019|Ib\u001ad;}Od\u0012S\u0013~_v\u0004d~#I'\u0015h\u0013'\f\"\u0005\tGa\nu\u001edC$\u000fe\u007f4\u0011}K~\u0011v\u0001\"R\u001fA`\u000fbT`D7\u0003\u007f2";
      n[69] = ":a.}\u0014Abj=\u001fҀ\"f>$v\u0019]lcg`";
      n[70] = "\u0013)V\u0003\u0003W\u000f6\u0017\fn\u0000kt^\u001f\u0015\u001dRt\u001bXQ,T2]\u001e_\u0015Tw\u001aZn";
      n[71] = "!5\".P\by>1L@\u0006;\u00008%K\u0006GbnsR\u00137:5&\u0011k";
      n[72] = "I\rUj,&\nPCjG \u0014\u0015E\u0011;)\u000f\u0007E7=DH\u0001^)&*\n\u0011\u00010G\u007f\u001cRH0wyN\u0002CP";
      n[73] = "\b0J\b\u0012'\u00062\u000bDxΆjoKC\u0011/\u0015e\u0016\u0000\u0007]";
      n[74] = "\u001a\u0000r\u001bO\u007fB\u000bayJq\u001a\u0002n\u0003}x\u0011\u000bn\u001fL\u001cA\u001e=\u0005Ty\u001d\u0002iF0|\u0017\bj\u0003[w\rQ3y\tgD\u0004b\u0014\r\"A\u0014\u0003@K$\u0016\u000fnD\u000e!\u0006n=\u0010Ad\u001a\u00118GMy|";
      n[75] = "]\u0011D\u0013\u0001\u0003V\u000b\u001dJ{\u0010Z\u0001Oz\u001a\u0011D\u0018\u001f\u0002\u001bXD\u0013\"";
      n[76] = ":i\t9EP-g\u0012!%\u0004<i\u000f%I6m)^\u007f%\\>r\u0016#K\u001e.-\u000fB";
      n[77] = "zH\"\u000bp6gT:\b\u001c?sJ\u0003\ry=\u001e\t<\u001ega'\tyY#P";
      n[78] = "\u001c\u00128n4v\u0018UyfOp\u0002/3d)V\u0013\u000f%h3\u0011C\\3j=nI\u0001p|O";
      n[79] = "8\u0016v:\u0005U`\u001deX\u0011Q8\u0003z=\u0017s9\u0005|5!]$\u001fc<z\u000f%@m9\u0017\u000b`E}XCMf\u0012f5G\bc\u0002\u0007a\u0001\u000e4\u0019jeD\u000b$x=i\u0001_,\u000774BI^";
      n[80] = "\u001by\u0015ln&\u001a0\u0015gS%\u0011i\bcSgG?\u0011v#?\u001cjR\u000ejcE}\u0014~28\u0010>lm7!\u0013m\u0006p>3\b\u0000";
      n[81] = "5T&z3\u0015m_5\u0018'\u00115A*}!34G,u\u0007\u00122Q4\u0018u\rkP6uqHn@W!7N9[:%rK):jw+\u000f2T(gt\u0016S\u0000fc%\u0004,\n; 3v";
      n[82] = "\u0000\\'.^?\u0004\u001bf&%7\b_\u001e8g#\u0002E\u001e9_1\u0014#/2[$\u0000E0)K?e";
      n[83] = "<\u0017\u0003n847\u0014L#\u00073)=A0c>3\u0011SQ=c)\u001eN.7>j\b<";
      n[84] = "hV'I(w(\u0007uJIv>B`\u001a\ft'RwwphaUz\u001at-dE\u001bN2+3^vJw.#?%\u001e8k?@ I4vY";
      n[85] = "n\u0014-rz\"z\ru&\u0010{o\f-%|I8Jsr+\u001ei\f+9p/~\u00020!\u0010";
      n[86] = "\u001b\u001cB$#<\u001aUB/\u001e8\u0000\f]=z-\u0006\b;\u007f#{\u0007\u001dK'x.De\u0002{!9\u0002\u0015Z tzz\u0006_9w)\u0010\u001bV+lD";
      n[87] = "-\b%\u0006;Fq\u0014qE_L}\u0004KzfX(\u0012z\u0017b\u001d-\u0002\u001b";
      n[88] = "~GlBswa^#U\fku{gTwg}_ZCAn`N\u001dCij`\u0013,\u0000la{#f\ttoj\u001f|P6e\u001b\u001dtHtld\u0018#Di\n";
      n[89] = "~-\u00198\u0012]&&\nZ\u0006Y~8\u0015?\u0000s|.\r7\u000bB]$\u0015!\u0000du'\u00053\u0016S\u0018~\u0018d\u0011Z}\"\u00040R>!8P0\fS%}U m\u0007c{\u0002;\u0000\u0003&~\u0012ZPQ\u007f:\t4\u0012A #h`\\Eq1\u0017j\u0001\u0006gC";
      n[90] = "\t?\b\u000e\u0019\u001e\bv\b\u0005$\u001e\u0015=\u0011)M\u001a\u0012'\u0001lE\u001f\u0011$L\u0014DV\u0011/q";
      n[91] = "J\u0013q\u0011jm\u0012\u0018bs~iJ\u0006}\u0016xCH\u0010e\u001esri\u001a}\bxKK\u0003ms(~\u0012\u0001d\u0016tbFB\u0000Jn6F\u001cmN+3V}9\b-dM\u0010=M(t,G1\b||SMlKj\u000e";
      n[92] = "OAq7kr\u0013]%t\u000fx\u001fM\u0010*ck\u00121v07}\u0013\\ru2mr";
      n[93] = "mg~J';zgv\r\u001es\u0016?v\u000een/?3I!_)yu\u000f/f)<2K\u001e";
      n[94] = "k^\u001b3O\u00153U\bQ[\u0011kK\u00174];i]\u000f<V\nN]\u001b\rA\u000e`\\jl@HqT\u000f0\\\u001c20W>W\u000fl^\u0015.\b\u0016\r\r\u00056I\u0017cO\u0015iPv0_\r(Q\u0018rOR10L<K\u0003#OFa\b\u0015Q";
      n[95] = "i1\u001eZ)~e;\u0006PO`y}#\u0001&kym8\u0007.`t}xS47~`\u0015Wq2n\u0001";
      n[96] = "yc5\u0013,\u0002\u007f1e\u0018LJ8gw\u0003+O9\n2\u00123H9pnS,CB";
      n[97] = "0hIV\u001aBhcZ4\u000eF0}EQ\bd1{CY F(k8\r\u001e\u0019<gU\t[\u001c,\u0006\u0001O]K7k\u0005\nX[V8QE\u001dG)=\u0006I\u0000!";
      n[98] = "f\u0019gk\rugPg`0u`\u0018[`Lwf\u0010\u001ehIte]fi\u0000tn`";
      n[99] = "FJD9vW\u001eAW[bSF_H>dyDIP6oHeCH doK^R?m4\u001dT\u000b'mQAH_d\t\r[\u001c_:d\t\u001e\u0019O[0O\u0018NT64\n\u001d^5br\fJEXf7\tZ$\u000fjr]R[\u000571K ";
      n[100] = "y\u0010F~&)!\u001bU\u001c5'd\u0013M}0.~\fZ\u001c<5o\u0013L{8r.\u001b7&h1v\fH,5r`~";
      n[101] = "\u0004\u0012r4\u0018j\u0000U3<cb\f\u0011K\"8q\u001b\fd6c2\u0018\u0017yhZ2]P=Y";
      n[102] = "+T'W`.uLf^\u0011={B%l`.vG_Z~<qNoOu1d+e\u0001j?iTo\\))\u001b";
      n[103] = "{M,6A\u001f{\t,<{\u000f~6\"(\u0016\u0014h\u001aEo\u0000Vo\u0017(kES\u007fv|-C\u0004d\u001bxhF\u0014\u0005Lt-\u0012\u001czF)n\u0004n";
      n[104] = "YN{^HaSD8G)8DhdPE4Y(?\rR0MW5P\u0011&?";
      n[105] = "%B-\u0018\u0006s}I>z\u0018k\u000eJ5\u0010\u001d}/,a\nGl'I=\u0016\u0013/C\u0016m\u0001\u0010b<\u001c0B\u0006\u0010";
      n[106] = "\r9eUG2\r|\"\u0011vfK=vJ\rJ]&xT\u001b@[;r.IrH;.\u0017I7\u000f\u007f\u001f\u0014Gp[2`\u001e\u001a3M@";
      n[107] = "L*G\u0005\b#N)P\u0005c\u007fJaIjXiXkN\u0010\u0004(G`5";
      n[108] = "\u0007o74N\u001e\u0018t'/+\u0019\u0003s3!W\u001f\u0005\u001e\"sY\u0017\u0014$ pN\u0017\u007f";
      n[109] = "QS6.* W\u0001f%Jp\u0003AR%'n\u000b]w$J*[Ac-5 \u0006\u0002u_";
      n[110] = "\u0002\u0007Z}YVZ\fI\u001fCR\u001a\u0004f{KP\t\u000fWCAi\u0003\u0011+\"V\u000b\u0018\rN~J_[i\u0015vWM\u0002\u0016\u0010![Pd";
      n[111] = ",A.wg4x]xw\u0001-,C~b{W!Ntf{<*T-?\u0001n:\u001dxnlj\u007f\u0018h\u000f8,yOsb<i|_\u00121h&9Cm4?*$%";
      n[112] = "ynz$/I!eiF?GcMo+5Gy|\u000by)Pd12yl\u0017 \u0000n\"!Q`}q;nF\u001f";
      n[113] = "UQq{\u001b\nWRf{pPW\u0011Ey\u0000L>P2o\u0019BAZo,\u000f0";
      n[114] = "Ot+W\u0002\u001aC~3]d\u0004_8\u0016\f\r\u000f_(\u0012\u0006\b\u0017RDt\u001c\\\u0001S)pYY\u00112";
      n[115] = "\u000fC\n$F^S_^g\"Ϸ2\fM\"Y\n\u000b\f\be\u001d;";
      n[116] = "\\@CI?>\u0004KP+/0FcVF%0\\RI+|>V\u0014YI?c@\u00142";
      n[117] = "\u000e|<leCR`h/\u0001I^pB}`ISp\u0002)z\u001eYmo-?\u001bI\f";
      n[118] = "1;\"3y\r,0:`\u0014\u001a $)su\u001f)>6d\u0014M= >rn\u0011|?5\t.G666v$\u001au D";
      n[119] = "\b\fIxX\u0002\u0014\u001d\u001d 4\u0002\u001c\f vM\u0017\nA\u0019v\bPNpE6D\u0000\n\u0017Aq\u0005\bq";
      n[120] = "~\u0002`P/u{\u000eeP@!p\u0018!\u0007\u001a)s\b3\u0011-(\u0017\\!R*%zXdW:D.\u001eb\u0000!)*[g\u0010@yx\u0002#\u000b.;h]:j~-f\u001d<\u0015{zj\u0000Z";
      n[121] = "1{~;@\u0014mg*x$\u001eaw\u0011G\u001d\n4a!*\u0019O1q@";
      n[122] = "Mgz\u0015 \u0001Qv.ML\u000e]`\u0013\u001b5\u0014O**\u001bpS\u000b\u001b)\u00157\u0007Fd#Ht\u00114";
      n[123] = "dI\u001e\u0010\u0012_<B\rr\u0016QxF\u0006\u0016\fNo'\n\r\u001dQy@\u000eJ\\Y\u0002";
      n[124] = "}6;/\u001fB%=(M\u001aL}4'7-Ev='+\u001cZ\u001b8!+\t[p3;rP!\"#r'\u0001L&fw7`\u0018`` ,\r\u001c%e0M^Hj ,2[\u001ff=J";
      n[125] = "\u0001_EnMF\u001c\\Kn#B\u001d\u007fM~LG\u000bO*+\u0012X\u000fQU!O\u001b\u0019#";
      n[126] = "7l\u0017D>Wg1\u000fE\u0000W1S\u0004N`\u00020o\u0010W8V";
      n[127] = "\u0012L\u0006-\u0017vMZ\u0003>);\u0012H\u001fD\u0017.\u0002[\u001a;\u0012y\u000eF|";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = n[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(o[var4]);
            n[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               n[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     n[var4] = var13;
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
               var12 = f(400344662860054L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = n[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = o[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               n[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(400344662860054L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     n[var4] = var19;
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
               var23 = f(400344662860054L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 204 && var8 != 243 && var8 != 236 && var8 != 'w') {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 243) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 236) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/ElementHandlerBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
