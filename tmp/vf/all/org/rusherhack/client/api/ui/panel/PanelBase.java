package org.rusherhack.client.api.ui.panel;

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
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class PanelBase<T extends IPanelItem>
   extends ScaledElementBase
   implements IRenderable2D,
   ITickable,
   IClickable,
   IScrollable,
   ITypeable,
   IHideable,
   JsonSerializable,
   INamed,
   IReferenceable {
   private final String ɋ;
   private boolean ȸ;
   public final PanelHandlerBase handler;
   public final List<T> items;
   private String Ɏ;
   private static final long a = C_D10D50.a(3043917560973148316L, 2849250441573747221L, MethodHandles.lookup().lookupClass()).a(209810978002638L);
   private static final String[] e;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final Object[] q = new Object[68];
   private static final String[] r = new String[68];

   public void setVisible(boolean var1) {
      long var2 = a ^ 12437093672917L;
      long var10002 = -8246023682105769713L;
      this.ȸ = var1;
   }

   public T addItem(T var1) {
      long var2 = a ^ 128979280525296L;
      long var10001 = -7082967191192011351L;
      long var10003 = -7084015559268813956L;
      this.items.add((T)var1);
      return (T)var1;
   }

   public List<T> getItemList() {
      long var1 = a ^ 27318540735335L;
      long var10001 = -494459951845435074L;
      return this.items;
   }

   public boolean deserialize(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/panel/PanelBase.a J
      // 003: ldc2_w 62830920101691
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 396016135232191088
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.ʘ ()I
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: instanceof com/google/gson/JsonObject
      // 01b: iload 4
      // 01d: ifeq 240
      // 020: ifeq 23c
      // 023: goto 033
      // 026: ldc2_w 395240916439061009
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 0
      // 034: checkcast com/google/gson/JsonObject
      // 037: dup
      // 038: astore 0
      // 039: sipush 15752
      // 03c: ldc2_w 4831740852450755088
      // 03f: lload 2
      // 040: lxor
      // 041: pop2
      // 042: pop
      // 043: ldc "name"
      // 045: ldc2_w 394488250687669243
      // 048: lload 2
      // 049: pop2
      // 04a: pop2
      // 04b: checkcast java/lang/String
      // 04e: ldc2_w 394149189404796067
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: checkcast java/lang/String
      // 057: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 05a: iload 4
      // 05c: ifeq 240
      // 05f: ifeq 23c
      // 062: goto 072
      // 065: ldc2_w 395240916439061009
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast net/minecraft/class_151
      // 06e: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 071: athrow
      // 072: aload 0
      // 073: sipush 18377
      // 076: ldc2_w 1419818579178584147
      // 079: lload 2
      // 07a: lxor
      // 07b: pop2
      // 07c: pop
      // 07d: ldc "_#\\'"
      // 07f: ldc2_w 395631158245954353
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: checkcast java/lang/String
      // 088: ldc2_w 394811428776432852
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast java/lang/String
      // 091: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 094: ldc2_w 392002576126901401
      // 097: lload 2
      // 098: pop2
      // 099: pop2
      // 09a: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 09d: aload 1
      // 09e: ldc2_w 395373629844064928
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: invokevirtual org/rusherhack/client/api/ui/panel/PanelBase.getName ()Ljava/lang/String;
      // 0a7: ldc2_w 396271845212405435
      // 0aa: lload 2
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast java/lang/String
      // 0b0: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 0b3: iload 4
      // 0b5: ifeq 240
      // 0b8: goto 0c8
      // 0bb: ldc2_w 395240916439061009
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: checkcast net/minecraft/class_151
      // 0c4: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c7: athrow
      // 0c8: ifeq 23c
      // 0cb: goto 0db
      // 0ce: ldc2_w 395240916439061009
      // 0d1: lload 2
      // 0d2: pop2
      // 0d3: pop2
      // 0d4: checkcast net/minecraft/class_151
      // 0d7: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0da: athrow
      // 0db: aload 0
      // 0dc: ldc "\u000e"
      // 0de: ldc2_w 394488250687669243
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast java/lang/String
      // 0e7: ldc2_w 394149189404796067
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast java/lang/String
      // 0f0: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0f3: iload 4
      // 0f5: ifeq 1d7
      // 0f8: goto 108
      // 0fb: ldc2_w 395240916439061009
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: ifeq 1b5
      // 10b: goto 11b
      // 10e: ldc2_w 395240916439061009
      // 111: lload 2
      // 112: pop2
      // 113: pop2
      // 114: checkcast net/minecraft/class_151
      // 117: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11a: athrow
      // 11b: aload 0
      // 11c: ldc ";"
      // 11e: ldc2_w 395631158245954353
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: checkcast java/lang/String
      // 127: ldc2_w 394149189404796067
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: checkcast java/lang/String
      // 130: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 133: iload 4
      // 135: ifeq 1d7
      // 138: goto 148
      // 13b: ldc2_w 395240916439061009
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: ifeq 1b5
      // 14b: goto 15b
      // 14e: ldc2_w 395240916439061009
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: checkcast net/minecraft/class_151
      // 157: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15a: athrow
      // 15b: aload 0
      // 15c: dup
      // 15d: ldc "\u000e"
      // 15f: ldc2_w 394488250687669243
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: checkcast java/lang/String
      // 168: ldc2_w 394811428776432852
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: checkcast java/lang/String
      // 171: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 174: ldc2_w 392064926023360694
      // 177: lload 2
      // 178: pop2
      // 179: pop2
      // 17a: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 17d: dstore 5
      // 17f: ldc ";"
      // 181: ldc2_w 395631158245954353
      // 184: lload 2
      // 185: pop2
      // 186: pop2
      // 187: checkcast java/lang/String
      // 18a: ldc2_w 394811428776432852
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: checkcast java/lang/String
      // 193: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 196: ldc2_w 392064926023360694
      // 199: lload 2
      // 19a: pop2
      // 19b: pop2
      // 19c: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 19f: aload 1
      // 1a0: dup_x2
      // 1a1: dload 5
      // 1a3: ldc2_w 395594220282688821
      // 1a6: lload 2
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: invokevirtual org/rusherhack/client/api/ui/ElementBase.setX (D)V
      // 1ac: ldc2_w 394402471630756256
      // 1af: lload 2
      // 1b0: pop2
      // 1b1: pop2
      // 1b2: invokevirtual org/rusherhack/client/api/ui/ElementBase.setY (D)V
      // 1b5: aload 0
      // 1b6: sipush 28038
      // 1b9: ldc2_w 2008698720037589535
      // 1bc: lload 2
      // 1bd: lxor
      // 1be: pop2
      // 1bf: pop
      // 1c0: ldc "visible"
      // 1c2: ldc2_w 394488250687669243
      // 1c5: lload 2
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: checkcast java/lang/String
      // 1cb: ldc2_w 394149189404796067
      // 1ce: lload 2
      // 1cf: pop2
      // 1d0: pop2
      // 1d1: checkcast java/lang/String
      // 1d4: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 1d7: iload 4
      // 1d9: ifeq 23b
      // 1dc: ifeq 237
      // 1df: goto 1ef
      // 1e2: ldc2_w 395240916439061009
      // 1e5: lload 2
      // 1e6: pop2
      // 1e7: pop2
      // 1e8: checkcast net/minecraft/class_151
      // 1eb: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ee: athrow
      // 1ef: aload 1
      // 1f0: aload 0
      // 1f1: sipush 31014
      // 1f4: ldc2_w 3564540125957080763
      // 1f7: lload 2
      // 1f8: lxor
      // 1f9: pop2
      // 1fa: pop
      // 1fb: ldc "4X1X ]'"
      // 1fd: ldc2_w 395631158245954353
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: checkcast java/lang/String
      // 206: pop
      // 207: ldc "visible"
      // 209: ldc2_w 394811428776432852
      // 20c: lload 2
      // 20d: pop2
      // 20e: pop2
      // 20f: checkcast java/lang/String
      // 212: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 215: ldc2_w 394082994836942894
      // 218: lload 2
      // 219: pop2
      // 21a: pop2
      // 21b: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 21e: ldc2_w 394987996449296801
      // 221: lload 2
      // 222: pop2
      // 223: pop2
      // 224: invokevirtual org/rusherhack/client/api/ui/panel/PanelBase.setVisible (Z)V
      // 227: goto 237
      // 22a: ldc2_w 395240916439061009
      // 22d: lload 2
      // 22e: pop2
      // 22f: pop2
      // 230: checkcast net/minecraft/class_151
      // 233: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 236: athrow
      // 237: bipush 1
      // 238: dup
      // 239: dup
      // 23a: pop2
      // 23b: ireturn
      // 23c: bipush 0
      // 23d: bipush 1
      // 23e: dup
      // 23f: pop2
      // 240: ireturn
   }

   @Override
   public IFontRenderer getFontRenderer() {
      long var1 = a ^ 39720466630622L;
      long var10001 = -5944170667365870587L;
      var10001 = -5937728266218742515L;
      return this.handler.getFontRenderer();
   }

   @Override
   public String getReferenceKey() {
      long var1 = a ^ 23823095228041L;
      short var10000 = 24684;
      long var10001 = 7623562328027682368L ^ var1;
      var10001 = -8301351860560639415L;
      String var3 = "ui.panel.%s";
      int var10003 = 2 ^ 3;
      Object[] var5 = new Object[2 ^ 3];
      int var6 = 1;
      var6 = 2 & 5;
      boolean var10005 = true;
      long var9 = -8300544544850246894L;
      String var10004 = this.getName();
      long var10006 = -8300207782924182909L;
      String var10 = "b";
      long var10007 = -8301351860560639415L;
      String var12 = ")";
      var10007 = -8301163543778525174L;
      var10004 = var10004.replace(var10, var12);
      long var11 = -8302108058192391395L;
      var5[var6] = var10004.toLowerCase();
      return d<"Í">(var3, var5, -8301639972314155662L, var1);
   }

   public void setDisplayName(String var1) {
      long var2 = a ^ 51938691708750L;
      long var10002 = -7130703514561061469L;
      this.Ɏ = var1;
   }

   @Override
   public String getDisplayName() {
      long var1 = a ^ 29588649120037L;
      long var10001 = -332823015025132600L;
      return this.Ɏ;
   }

   public T addItem(IFeature var1) {
      long var2 = a ^ 48824095877483L;
      long var10003 = 4841153744326441749L;
      IPanelItem var10001 = this.createFeatureItem(var1);
      long var10002 = 4840011760056143380L;
      return this.addItem((T)var10001);
   }

   public abstract T createFeatureItem(IFeature var1);

   public void sort() {
   }

   public PanelHandlerBase getPanelHandler() {
      long var1 = a ^ 66725597295607L;
      long var10001 = 6461267755690074156L;
      return this.handler;
   }

   public PanelBase(PanelHandlerBase<? extends PanelBase<T>> var1, String var2) {
      long var3 = a ^ 129570186269471L;
      PanelBase var8 = this;
      long var10 = 8745151168840090286L;
      int var11 = PanelItemBase.ϯ();
      int var10006 = 3 & 5;
      super();
      boolean var10008 = true;
      long var10007 = 8744376113419089349L;
      this.ȸ = (boolean)var10006;
      this.items = new ArrayList<>();
      long var10005 = 8744860204108921330L;
      this.Ɏ = var2;
      this.ɋ = var2;
      int var5 = var11;

      try {
         var8.handler = var1;
         var10 = 8743804328957983390L;
         if (Setting.ԉ()) {
            var5++;
            long var13 = 8737853879227429238L;
            PanelItemBase.Ɔ(var5);
         }
      } catch (class_151 var6) {
         long var10001 = 8743845844149448245L;
         throw b(var6);
      }
   }

   @Override
   public IRenderer2D getRenderer() {
      long var1 = a ^ 32884422072768L;
      long var10001 = -5504478958393341413L;
      var10001 = -5509430534544996291L;
      return this.handler.getRenderer();
   }

   public JsonElement serialize() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/panel/PanelBase.a J
      // 003: ldc2_w 135943005760643
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w 488266815507233224
      // 00e: lload 1
      // 00f: invokedynamic Í (JJ)I bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: new com/google/gson/JsonObject
      // 017: dup
      // 018: invokespecial com/google/gson/JsonObject.<init> ()V
      // 01b: astore 0
      // 01c: istore 3
      // 01d: sipush 300
      // 020: ldc2_w 5112530090876222735
      // 023: lload 1
      // 024: lxor
      // 025: pop2
      // 026: pop
      // 027: ldc "4X1X ]'"
      // 029: aload 0
      // 02a: dup_x1
      // 02b: ldc_w "\u000f"
      // 02e: ldc_w ":"
      // 031: aload 0
      // 032: dup_x1
      // 033: sipush 7674
      // 036: ldc2_w 2809330338371707357
      // 039: lload 1
      // 03a: lxor
      // 03b: pop2
      // 03c: pop
      // 03d: ldc "name"
      // 03f: ldc2_w 486884081530880067
      // 042: lload 1
      // 043: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 048: aload 4
      // 04a: ldc2_w 487766172886141208
      // 04d: lload 1
      // 04e: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: ldc2_w 487040922131241534
      // 056: lload 1
      // 057: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w 488028090747752585
      // 05f: lload 1
      // 060: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: aload 4
      // 067: ldc2_w 486559266165174674
      // 06a: lload 1
      // 06b: invokedynamic L (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: ldc2_w 488770826597637843
      // 073: lload 1
      // 074: invokedynamic Í (DJJ)Ljava/lang/Double; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 079: ldc2_w 487663093341292178
      // 07c: lload 1
      // 07d: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w 486884081530880067
      // 085: lload 1
      // 086: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: aload 4
      // 08d: ldc2_w 486812898793501006
      // 090: lload 1
      // 091: invokedynamic L (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 096: ldc2_w 488770826597637843
      // 099: lload 1
      // 09a: invokedynamic Í (DJJ)Ljava/lang/Double; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: ldc2_w 487663093341292178
      // 0a2: lload 1
      // 0a3: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a8: ldc2_w 488028090747752585
      // 0ab: lload 1
      // 0ac: invokedynamic Í (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b1: aload 4
      // 0b3: ldc2_w 495308976372309557
      // 0b6: lload 1
      // 0b7: invokedynamic L (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: iload 3
      // 0bd: ifeq 0e4
      // 0c0: ifne 0e3
      // 0c3: goto 0d0
      // 0c6: ldc2_w 487636721512599977
      // 0c9: lload 1
      // 0ca: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cf: athrow
      // 0d0: bipush 4
      // 0d1: bipush 5
      // 0d2: ixor
      // 0d3: dup
      // 0d4: dup
      // 0d5: pop2
      // 0d6: goto 0e7
      // 0d9: ldc2_w 487636721512599977
      // 0dc: lload 1
      // 0dd: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e2: athrow
      // 0e3: bipush 0
      // 0e4: bipush 1
      // 0e5: dup
      // 0e6: pop2
      // 0e7: ldc2_w 486991384446586579
      // 0ea: lload 1
      // 0eb: invokedynamic Í (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: ldc2_w 495343079382622165
      // 0f3: lload 1
      // 0f4: invokedynamic L (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f9: aload 0
      // 0fa: iload 3
      // 0fb: ifne 12f
      // 0fe: ldc2_w 487573765919360258
      // 101: lload 1
      // 102: invokedynamic Í (JJ)Z bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ifeq 125
      // 10a: goto 117
      // 10d: ldc2_w 487636721512599977
      // 110: lload 1
      // 111: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: athrow
      // 117: bipush 0
      // 118: goto 126
      // 11b: ldc2_w 487636721512599977
      // 11e: lload 1
      // 11f: invokedynamic Í (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: athrow
      // 125: bipush 1
      // 126: ldc2_w 488357369526565569
      // 129: lload 1
      // 12a: invokedynamic Í (ZJJ)V bsm=org/rusherhack/client/api/ui/panel/PanelBase.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12f: areturn
   }

   @Override
   public String getName() {
      long var1 = a ^ 112593388828517L;
      long var10001 = -7123710993880555553L;
      return this.ɋ;
   }

   @Override
   public boolean isHidden() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/ui/panel/PanelBase.a J
      // 03: ldc2_w 119040244208482
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4116322171316011731
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/ui/panel/PanelItemBase.ϯ ()I
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w 4118359533730149816
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/client/api/ui/panel/PanelBase.ȸ Z
      // 1c: iload 3
      // 1d: ifne 4b
      // 20: ifne 47
      // 23: goto 33
      // 26: ldc2_w 4117830355901804104
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: bipush 3
      // 34: bipush 5
      // 35: iand
      // 36: dup
      // 37: dup
      // 38: pop2
      // 39: ireturn
      // 3a: ldc2_w 4117830355901804104
      // 3d: lload 1
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast net/minecraft/class_151
      // 43: invokestatic org/rusherhack/client/api/ui/panel/PanelBase.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46: athrow
      // 47: bipush 0
      // 48: bipush 1
      // 49: dup
      // 4a: pop2
      // 4b: ireturn
   }

   static {
      a();
      long var0 = a ^ 65839915783489L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "aåªT¼6\u000fÍ[þäÆ\u0084ø{S\u0010=Û-ÇÝ\u001fn\u0002Évúù/\u00952@\u0018\r/»õnä¦É\u00adÕ$ÊW|\u009a6$½÷\u0002\bBÕ\u001b\u0010\\ÐlÎx³sAÜ4¸«f\u0019+\u000e\u0010F|¦\u0091fP\u001fz\u001cÈ\u0097ì\u0089FÊt";
      int var8 = "aåªT¼6\u000fÍ[þäÆ\u0084ø{S\u0010=Û-ÇÝ\u001fn\u0002Évúù/\u00952@\u0018\r/»õnä¦É\u00adÕ$ÊW|\u009a6$½÷\u0002\bBÕ\u001b\u0010\\ÐlÎx³sAÜ4¸«f\u0019+\u000e\u0010F|¦\u0091fP\u001fz\u001cÈ\u0097ì\u0089FÊt"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     e = var9;
                     f = new String[7];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "ê×[ú\u009f\u0090qn%Xs\u008dÿä?\u009eÁù\u0083\u0084Ú>¡\u009crfy\u008a\u0001À#5\u0010ÅPÖJ\u0089\u001eã9S`ëv\u0090¤\u0007B";
                  var8 = "ê×[ú\u009f\u0090qn%Xs\u008dÿä?\u009eÁù\u0083\u0084Ú>¡\u009crfy\u008a\u0001À#5\u0010ÅPÖJ\u0089\u001eã9S`ëv\u0090¤\u0007B".length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15084;
      if (f[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/ui/panel/PanelBase", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = e[var5].getBytes("ISO-8859-1");
         f[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return f[var5];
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
         throw new RuntimeException("org/rusherhack/client/api/ui/panel/PanelBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (r[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 2;
               case 1 -> 10;
               case 2 -> 28;
               case 3 -> 58;
               case 4 -> 1;
               case 5 -> 16;
               case 6 -> 48;
               case 7 -> 4;
               case 8 -> 34;
               case 9 -> 8;
               case 10 -> 13;
               case 11 -> 31;
               case 12 -> 0;
               case 13 -> 33;
               case 14 -> 21;
               case 15 -> 57;
               case 16 -> 53;
               case 17 -> 15;
               case 18 -> 14;
               case 19 -> 44;
               case 20 -> 5;
               case 21 -> 50;
               case 22 -> 39;
               case 23 -> 59;
               case 24 -> 55;
               case 25 -> 18;
               case 26 -> 63;
               case 27 -> 27;
               case 28 -> 7;
               case 29 -> 9;
               case 30 -> 35;
               case 31 -> 37;
               case 32 -> 61;
               case 33 -> 30;
               case 34 -> 43;
               case 35 -> 52;
               case 36 -> 23;
               case 37 -> 42;
               case 38 -> 29;
               case 39 -> 54;
               case 40 -> 11;
               case 41 -> 22;
               case 42 -> 56;
               case 43 -> 36;
               case 44 -> 32;
               case 45 -> 24;
               case 46 -> 6;
               case 47 -> 12;
               case 48 -> 51;
               case 49 -> 47;
               case 50 -> 40;
               case 51 -> 3;
               case 52 -> 19;
               case 53 -> 17;
               case 54 -> 25;
               case 55 -> 46;
               case 56 -> 60;
               case 57 -> 49;
               case 58 -> 26;
               case 59 -> 62;
               case 60 -> 20;
               case 61 -> 41;
               case 62 -> 45;
               default -> 38;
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

            r[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      q[0] = "T{e~\u0000aHag\"\u001auXb,3\u001e}^gv~\u0013dR'w9\\dZgg<\\DZgg<0uHl";
      q[1] = "%mB2=Z9w@n'N)t\u000b\u007f#F/qQ2._#1Pua_+q@pa\u007f+q@p\u0007N${Iy=m+l@";
      q[2] = "Jz\u0018w5:V`\u001a+/.FcQ:+&@f\u000bw&?L&\r<)+@zQ?(!Q&6\u001f(!QZ\u001a7#*Wm\r";
      q[3] = "qx:qa\u0004op >\u0003\u0018hm";
      q[4] = "\u0014;a)E`\u001f4pf$n\u0014?t<";
      q[5] = boolean.class;
      r[5] = "java/lang/Boolean";
      q[6] = "/mY}oL#eX6&D?mZ}BP#lq?mN)l@";
      q[7] = "\u0017=[\\\u001d\n\u0017=L\u0000\u0011\u0005\rvL\u001e\u0011\u0010\n\u0007\u001eGA";
      q[8] = "WXXZ\u0000@KBZ\u0006\u001aT[A\u0011\u0017\u001e\\]DKZ\u0013EQ\u0004J\u001d\\EYDZ\u0018\\eYDZ\u0018;A]G}\u0015\u0001P";
      q[9] = int.class;
      r[9] = "java/lang/Integer";
      q[10] = "V,bE)3]#s\nT+N$zC";
      q[11] = "?D\u0006}\u0001\\#^\u0004!\u001bH3]O0\u001c[5\u0018\u00126\u0007]9X\u0006} L$B\b=\u0014";
      q[12] = "N\u0014<}ihB\u001c=6 `^\u0014?}DtB\u0015\u001e1dbN\u000f";
      q[13] = "6;1/W\u0014=4 `7\r18\"<";
      q[14] = void.class;
      r[14] = "java/lang/Void";
      q[15] = "DHG\u0015W\bOGVZ=\u000b[K]\u0011";
      q[16] = double.class;
      r[16] = "java/lang/Double";
      q[17] = ",!!c\u0003\u0011'.0,o\u0012),2cC";
      q[18] = "\u0016toX\u0014G\nnm\u0004\u000eS\u001am&\u0015\n[\u001ch|X\u0007B\u0010(}\u001fHw\u0015ce\u0013\bF;g{\u0013";
      q[19] = "p\u001a]6\u0005\"l\u0000_j\u001f6|\u0003\u0014{\u001b>z\u0006N6\u0016'vF\\}\u0016#j\u001a_6\u00148r\u0005[v\u0013y~\u001a]6>#z\u0005h}\u00112m\rT{\u0012";
      q[20] = "bY\u0019\u0014 \u0002~C\u001bH:\u0016n@PY>\u001ehE\n\u00143\u0007d\u0005\u0018_3\u0003xY\u001b\u00141\u0018`F\u001fT6YlY\u0019\u0014\u0017\u0019nC\u001fT&%hM\u001bH7\u0019nN";
      q[21] = "?C\u000b\u0012Z+#Y\tN@?3ZB_D75_\u0018\u0012I.9\u001f\u0019U\u0006.1_\tP\u0006\u0017\u0000P\u0002YD\u0017$T\u0001";
      q[22] = ":X0#\u0010A&B2\u007f\nU6Ayn\rF0\u00041h\u0003@ X2#+r0K#x\u0010Q";
      q[23] = "EtMj\\pYnO6FdIm\u0004'BlOh^jOuC(X!@aOt\u0004\r|`DbO6OgFc\u0018\u0000";
      q[24] = "x&\u0010\u000fa\u0012d<\u0012S{\u0006t?YB\u007f\u000er:\u0003\u000fr\u0017~z\u0005D}\u0003r&YhA\u0002y0\u0012Sv\u0015%\u0010";
      q[25] = "`'*\u0013l\u001ck(;\\\u0001\u0018k4\u000f\u00173\u0005o(?\u0017";
      q[26] = "|&5dV\u0007\t\u0006>kGHh\b5`C\u0012\u001c";
      q[27] = "6Df>4\u001a4\u00151?L\u00194\u0004[5*\u001a4\u0002l\"L\u0019\"\u00121:7\u00149\u0013qX";
      q[28] = "~\u0012YtCO'V\u0004\r\u0013]9ABl\u0016T#^U\rCS<^[c\u000fN0P86\u0004\f&ES4\u001e\u000e),";
      q[29] = "n\u0011\u0015K\u0012_9JVWs\u0011mLSF4\u0001\u0004BLD\u000f_tO\u0017\u0015\u0013on\u0011\u0015K\u0012_9JVWs";
      q[30] = "\u001e\u0010<\u0007_LR\r0\t<MO\u000f\u000b\u000epE_\u0019&\u0018<H@\u001c>ELE\u001bM\"u";
      q[31] = "\tBbH13E_nFR2X]UA\t!O@zURb[[~\\m8UBn:";
      q[32] = "J[\u0018&\u0002|\u0013\u001fE__\u007f\u001b\u0000\u0002_\u00048\r\t\u001ao\u0007a\u0014U";
      q[33] = "h\u001d\ng}|1YW\u001e*y9J\u0017s\u000fn=_\u0016d,B(N\u000e\u001e/x+NZ}+j8\\ks>o/]\fb!:$#";
      q[34] = "\u0018\"\u000e1\u0002vB,\u0017!d$^1\u001d7\u001f\bH*\u0013)\t\u0002N7\u0019S['].\u0012l\u0001)D>th\u001fuC%\u001fj\u0005wLL";
      q[35] = "%\bO1f\u0005|L\u0012HȜz&XT*<E|VM:";
      q[36] = "I\u001bp$1\"\u0013\u0015i4Wg\u001b\rn/<pv\u0015iz3m\u0013\u001eh4i\u001d\u0016\u00166\"'x\u001d\u0017xxW\"\u0018\u000fh hx\u0016\u0016xF";
      q[37] = " \n7\u0004B\u0004yNj}Ɏ{'Oj\u0019\u0017\u0010%Uh\u0016";
      q[38] = "Y.\u0016]P\u000b]l_\u0015i˲g*\u0018P\u0005\u0001[\u007f\u001d\u0015\u000fb";
      q[39] = "/&^\u0016bUk,\u0016\u000fXƊ\u0010f\u001fL<\u0007{d\u0005N3ny1\u0014@`\u0003-c\u001a\u000eX";
      q[40] = "6+;gS~9io18a0)TVRx2)4&_#c5\u0004?Tjmmik\u0006d#U";
      q[41] = "\u0007:u|g3^~(\u0005ȘL\u0004jng=s^dww";
      q[42] = "\n\\f*)4\bKwZ#g\u0004ua<0P\u0015]j76g\u0002;<b|i\u0017@w&43x";
      q[43] = "zln\\\u0019to3(Ws1\u0017h8W\u0011{(26N\u0001\u001d(9,O\u0015\"r75_s";
      q[44] = "\u0003\u0019/57xG\u0013g,\rՂ<Ynoi*W[tmfC";
      q[45] = "s\u0013\u000fu3H*WR\fe7r\u0015\u001c|4W\u007f\u0013\u0011i\u000f\nw_\u001e7o\u0007qR\u000b\f";
      q[46] = "\t\u0005uZ\u0003\\R\u0002{Zh\\U\rQJ\u000fMT\u001buAh\nW\u001bkVWPY\u0002{0YTG\u00022\u0000\rD\u0002^\tY\u0004E\tYd\rVKGa";
      q[47] = "2C\u001aZ83k\u0007G#k!r;\u0012FiL1\u0013\u0001Absk\u001d\u0018Q\u0004";
      q[48] = "\u0005b;t\u001d!\\&f\rZ3E\u0002;v@4]1Z6Zb]514@`R\\3aQn\u00011g3_ 9";
      q[49] = "\u001f\u0003\flZpFGQ\u0015\u000fcO|\u0011x\u0003\u000fNB\u0001n\u0018h_]Tefb\\Q\u0016k\u0001sC\u0004\u001d\u0015";
      q[50] = "A\u0014e~:\fBM|\"YU\u0017C\u001e(+_\u0017@tj(^B/%ieX\u0012D'sgW{";
      q[51] = "\tCD\\mHP\u0007\u0019%*ZO\u001cLA0EX}\u0019F/EV\u0013U[#K5";
      q[52] = "h)>hg,qsi \u0007mjsz}@}\u0003,|,czh.f.l\u0013h)>hg,qsi \u0007";
      q[53] = " C+@D>{D%@/>|K\u000fPH/}]+[/h~]5L\u00102pD%*\u00109jE1\u0015J7sUWCC' \u001f:\u0017\u0011)n'";
      q[54] = "ty\u0005\u0019Gu.w\u001c\t!6,S\u0018\u0004L0\u0000~\u0004\u0016!u%m\u001d\u001d\u001e/+t\r{";
      q[55] = "W3/\u0006sq\f4!\u0006\u0018w\n+SSvb\u00051l\tx{\u0015Wo\u000ffj\u00049#\u0012jdg";
      q[56] = "->X\u0012\u000f%)|\u0011Z6Ϋ\u0013:V\u001fZ//oSZPL";
      q[57] = "\u00121a\u000bI$\u001ds5]\";\u00143\u000f:H\"\u00163nJEyG/^SN0Iw3\u0007\u001c>\u0007O";
      q[58] = "}\u0010~\u00154\u0005rR*C_\u000e{\u0012\u0010$5\u0003y\u0012qT8X(\u000eA";
      q[59] = "|\bLo\u001d\u0019*UXelG\u0010ZHt\u000e\r/\u0000Fm\u001ek/\u000b\\l\nTu\u0005E|l";
      q[60] = "\u0000\u0013)=M^[\u0014'=&WY\fUhHMR\u0011j2FTBwn,\u001aSY\u001cl6\u0018\\0";
      q[61] = "t/\u001b\b3!82\u0017\u0006P %0,\u0001\u001a(/(\b\u00136Os7Y\u001e9$q-[\u0011P";
      q[62] = "+TPE)U$\u0016\u0004\u0013B^-V?t(S/V_\u0004%\b~Jo";
      q[63] = "krIe#&1|PuEw3fVn9\u0019krIe#&1|PuExhzRb8zo{\n\u0007zw.~U8 y7n3";
      q[64] = ",r<1@g(0uyyƀ\u0012v2<\u0015m.#7y\u001f\u000e{$<pAc/v2>y";
      q[65] = "gE,=d\u0003>\u0001qD8\u0015=\u0017))\"|)\u001c-4=B+\u000b<";
      q[66] = "@\u001bZ\u0014'+\u0019_\u0007mz/<DW\u0001v2|\u001e@Q\u007f=\u0017\u001cZSpT";
      q[67] = "~&GSf\f%!IS\r\f\".cCj\u001d#8GH\rZ 8Y_2\u0000.!I9f[w:[\u0006\u007f\u0001 r;Pa\u0015~zV\u00043\u001b0B";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(r[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field a(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field b(Class var0, String var1, Class var2) {
      Field var3 = a(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = b(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field c(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     q[var4] = var13;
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
               var12 = b(303455328695821L, 0L);
            }
         }
      }
   }

   private static Method a(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method b(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = a(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = b(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method d(long var0, long var2) {
      int var4 = a(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = r[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = b(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = a(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(303455328695821L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = b(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     q[var4] = var19;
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
               var23 = b(303455328695821L, 0L);
            }
         }
      }
   }

   private static MethodHandle a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 186 && var8 != 198 && var8 != 254 && var8 != 'U') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'L') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 205) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 186) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 198) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 254) {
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

   private static Object a(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = a(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/panel/PanelBase" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
