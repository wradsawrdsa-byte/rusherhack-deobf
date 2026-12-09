package org.rusherhack.client.api.feature.window;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Window
   extends ElementBase
   implements IFeatureConfigurable,
   Globals,
   IDraggable,
   IScrollable,
   ITypeable,
   ITickable,
   IHideable,
   IBindable,
   JsonSerializable {
   private final double Ͱ;
   private final double ƺ;
   private double Ɠ;
   private final String Ȕ;
   private final double Є;
   private boolean Ƕ;
   @Nullable
   private IGraphic Ʊ;
   private final double ɮ;
   private boolean ф;
   private String ц;
   private final List<Setting<?>> Ы;
   private String Ե;
   public double width;
   private boolean Ւ;
   private double ʮ;
   public double height;
   private static Setting[] Ϗ;
   private static final long d = C_D10D50.a(8771458205664981554L, 2008013812569684657L, MethodHandles.lookup().lookupClass()).a(5015912392603L);
   private static final String[] f;
   private static final String[] g;
   private static final Map i = new HashMap(13);
   private static final Object[] v = new Object[124];
   private static final String[] w = new String[124];

   private double á(double param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/window/Window.d J
      // 03: ldc2_w 20964161351638
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w 886210185389006297
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/window/Window.ʧ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 5
      // 13: aload 0
      // 14: astore 6
      // 16: ldc2_w 885901194220598657
      // 19: lload 3
      // 1a: pop2
      // 1b: pop2
      // 1c: invokestatic org/rusherhack/client/api/RusherHackAPI.getWindowManager ()Lorg/rusherhack/client/api/system/IWindowManager;
      // 1f: ldc2_w 883994053134448402
      // 22: lload 3
      // 23: pop2
      // 24: pop2
      // 25: invokeinterface org/rusherhack/client/api/system/IWindowManager.getWindowHandler ()Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; 1
      // 2a: ldc2_w 884458954108169716
      // 2d: lload 3
      // 2e: pop2
      // 2f: pop2
      // 30: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.getScale ()F
      // 33: dup
      // 34: fstore 0
      // 35: fconst_0
      // 36: aload 5
      // 38: ifnonnull 6d
      // 3b: fcmpg
      // 3c: ifgt 5e
      // 3f: goto 4f
      // 42: ldc2_w 885964071433133621
      // 45: lload 3
      // 46: pop2
      // 47: pop2
      // 48: checkcast net/minecraft/class_151
      // 4b: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4e: athrow
      // 4f: dload 1
      // 50: dreturn
      // 51: ldc2_w 885964071433133621
      // 54: lload 3
      // 55: pop2
      // 56: pop2
      // 57: checkcast net/minecraft/class_151
      // 5a: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5d: athrow
      // 5e: dload 1
      // 5f: fload 0
      // 60: f2d
      // 61: dmul
      // 62: ldc2_w 886594622211791004
      // 65: lload 3
      // 66: pop2
      // 67: pop2
      // 68: invokestatic java/lang/Math.round (D)J
      // 6b: l2f
      // 6c: fload 0
      // 6d: fdiv
      // 6e: f2d
      // 6f: dreturn
   }

   public Window(String var1, double var2, double var4) {
      this(var1, 100.0, 100.0, var2, var4);
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = d ^ 135285144146581L;
      long var10001 = 3538027692042227729L;
      WindowView var10 = this.getRootView();
      long var10004 = 3532440764969884568L;
      var10.mouseReleased(var1, var3, var5);
   }

   public void setDescription(String var1) {
      long var2 = d ^ 46438014857128L;
      long var10002 = -3736102863988782611L;
      this.Ե = var1;
   }

   @Override
   public boolean isHovered(double var1, double var3) {
      long var5 = d ^ 97441708948516L;
      return g<"J">(g<"J">(g<"ª">(6897564092023547507L, var5), 6896937812293297376L, var5), this, var1, var3, 6896708465118128826L, var5);
   }

   public IRenderer2D getRenderer() {
      long var1 = d ^ 91221949688528L;
      long var10000 = -3941463763104354169L;
      IWindowManager var3 = RusherHackAPI.getWindowManager();
      long var10001 = -3936880326328055124L;
      return var3.getRenderer();
   }

   @Override
   public boolean reset() {
      long var1 = d ^ 4385284698115L;
      int var10000 = 2 ^ 3;
      int var10010 = 3 >> 2;
      boolean var10012 = true;
      long var10011 = -3199487719112736171L;
      this.setHidden((boolean)var10010);
      long var10009 = -3201923175306689599L;
      var10009 = -3198806228651081579L;
      this.setX(this.Ͱ);
      long var10007 = -3202215906406279189L;
      var10007 = -3201716016989074335L;
      this.setY(this.Є);
      long var10005 = -3197776167617153082L;
      var10005 = -3204292172829007872L;
      this.width = this.ƺ;
      long var10003 = -3202333027546859827L;
      var10003 = -3201822886808292303L;
      this.height = this.ɮ;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public void setDisplayName(String var1) {
      long var2 = d ^ 64107633749024L;
      long var10002 = 5741768123836341173L;
      this.ц = var1;
   }

   public boolean deserialize(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/window/Window.d J
      // 003: ldc2_w 102905638992992
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 6915908284941373039
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/feature/window/Window.ʧ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w 6913544104866680976
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 021: aload 4
      // 023: ifnonnull 3b4
      // 026: ifeq 3b0
      // 029: goto 039
      // 02c: ldc2_w 6916927764682149251
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 0
      // 03a: ldc2_w 6912205921368262126
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 043: dup
      // 044: astore 0
      // 045: ldc_w "9"
      // 048: ldc2_w 6912161942630590520
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: checkcast java/lang/String
      // 051: ldc2_w 6916596419799842878
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: checkcast java/lang/String
      // 05a: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 05d: aload 4
      // 05f: ifnonnull 0ca
      // 062: ifeq 0b1
      // 065: goto 075
      // 068: ldc2_w 6916927764682149251
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast net/minecraft/class_151
      // 071: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 074: athrow
      // 075: aload 1
      // 076: aload 0
      // 077: ldc_w "e"
      // 07a: ldc2_w 6912937061653470553
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: checkcast java/lang/String
      // 083: ldc2_w 6916351734469326409
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: checkcast java/lang/String
      // 08c: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 08f: ldc2_w 6914664233121375424
      // 092: lload 2
      // 093: pop2
      // 094: pop2
      // 095: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 098: ldc2_w 6915506769312255222
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: invokevirtual org/rusherhack/client/api/ui/ElementBase.setX (D)V
      // 0a1: goto 0b1
      // 0a4: ldc2_w 6916927764682149251
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast net/minecraft/class_151
      // 0ad: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: ldc_w "8"
      // 0b5: ldc2_w 6912161942630590520
      // 0b8: lload 2
      // 0b9: pop2
      // 0ba: pop2
      // 0bb: checkcast java/lang/String
      // 0be: ldc2_w 6916596419799842878
      // 0c1: lload 2
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: checkcast java/lang/String
      // 0c7: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0ca: aload 4
      // 0cc: ifnonnull 141
      // 0cf: ifeq 11e
      // 0d2: goto 0e2
      // 0d5: ldc2_w 6916927764682149251
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast net/minecraft/class_151
      // 0de: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e1: athrow
      // 0e2: aload 1
      // 0e3: aload 0
      // 0e4: ldc_w "d"
      // 0e7: ldc2_w 6912937061653470553
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: checkcast java/lang/String
      // 0f0: ldc2_w 6916351734469326409
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast java/lang/String
      // 0f9: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0fc: ldc2_w 6914664233121375424
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 105: ldc2_w 6913700890656931842
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: invokevirtual org/rusherhack/client/api/ui/ElementBase.setY (D)V
      // 10e: goto 11e
      // 111: ldc2_w 6916927764682149251
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: checkcast net/minecraft/class_151
      // 11a: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 11d: athrow
      // 11e: aload 0
      // 11f: sipush 18590
      // 122: ldc2_w 6774020198464212014
      // 125: lload 2
      // 126: lxor
      // 127: pop2
      // 128: pop
      // 129: ldc_w "hidden"
      // 12c: ldc2_w 6912161942630590520
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: checkcast java/lang/String
      // 135: ldc2_w 6916596419799842878
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: checkcast java/lang/String
      // 13e: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 141: aload 4
      // 143: ifnonnull 1c2
      // 146: ifeq 19f
      // 149: goto 159
      // 14c: ldc2_w 6916927764682149251
      // 14f: lload 2
      // 150: pop2
      // 151: pop2
      // 152: checkcast net/minecraft/class_151
      // 155: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 158: athrow
      // 159: aload 1
      // 15a: aload 0
      // 15b: sipush 22918
      // 15e: ldc2_w 3282162245547253048
      // 161: lload 2
      // 162: lxor
      // 163: pop2
      // 164: pop
      // 165: ldc_w "hidden"
      // 168: ldc2_w 6912937061653470553
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: checkcast java/lang/String
      // 171: ldc2_w 6916351734469326409
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: checkcast java/lang/String
      // 17a: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 17d: ldc2_w 6916761453811128457
      // 180: lload 2
      // 181: pop2
      // 182: pop2
      // 183: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 186: ldc2_w 6915977292167974454
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: invokevirtual org/rusherhack/client/api/feature/window/Window.setHidden (Z)V
      // 18f: goto 19f
      // 192: ldc2_w 6916927764682149251
      // 195: lload 2
      // 196: pop2
      // 197: pop2
      // 198: checkcast net/minecraft/class_151
      // 19b: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19e: athrow
      // 19f: aload 0
      // 1a0: sipush 26856
      // 1a3: ldc2_w 4739408472260996181
      // 1a6: lload 2
      // 1a7: lxor
      // 1a8: pop2
      // 1a9: pop
      // 1aa: ldc_w "focused"
      // 1ad: ldc2_w 6912161942630590520
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: checkcast java/lang/String
      // 1b6: ldc2_w 6916596419799842878
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: checkcast java/lang/String
      // 1bf: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 1c2: aload 4
      // 1c4: ifnonnull 278
      // 1c7: ifeq 255
      // 1ca: goto 1da
      // 1cd: ldc2_w 6916927764682149251
      // 1d0: lload 2
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: checkcast net/minecraft/class_151
      // 1d6: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d9: athrow
      // 1da: aload 1
      // 1db: aload 0
      // 1dc: sipush 4484
      // 1df: ldc2_w 7790108274995565877
      // 1e2: lload 2
      // 1e3: lxor
      // 1e4: pop2
      // 1e5: pop
      // 1e6: ldc_w "focused"
      // 1e9: ldc2_w 6912937061653470553
      // 1ec: lload 2
      // 1ed: pop2
      // 1ee: pop2
      // 1ef: checkcast java/lang/String
      // 1f2: ldc2_w 6916351734469326409
      // 1f5: lload 2
      // 1f6: pop2
      // 1f7: pop2
      // 1f8: checkcast java/lang/String
      // 1fb: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 1fe: ldc2_w 6916761453811128457
      // 201: lload 2
      // 202: pop2
      // 203: pop2
      // 204: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 207: dup
      // 208: istore 5
      // 20a: ldc2_w 6915559910895536011
      // 20d: lload 2
      // 20e: pop2
      // 20f: pop2
      // 210: invokevirtual org/rusherhack/client/api/feature/window/Window.setFocused (Z)V
      // 213: iload 5
      // 215: aload 4
      // 217: ifnonnull 278
      // 21a: ifeq 255
      // 21d: goto 22d
      // 220: ldc2_w 6916927764682149251
      // 223: lload 2
      // 224: pop2
      // 225: pop2
      // 226: checkcast net/minecraft/class_151
      // 229: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22c: athrow
      // 22d: ldc2_w 6916707657238816311
      // 230: lload 2
      // 231: pop2
      // 232: pop2
      // 233: invokestatic org/rusherhack/client/api/RusherHackAPI.getWindowManager ()Lorg/rusherhack/client/api/system/IWindowManager;
      // 236: aload 1
      // 237: ldc2_w 6917170230912641325
      // 23a: lload 2
      // 23b: pop2
      // 23c: pop2
      // 23d: checkcast org/rusherhack/client/api/feature/window/Window
      // 240: invokeinterface org/rusherhack/client/api/system/IWindowManager.moveToTop (Lorg/rusherhack/client/api/feature/window/Window;)V 2
      // 245: goto 255
      // 248: ldc2_w 6916927764682149251
      // 24b: lload 2
      // 24c: pop2
      // 24d: pop2
      // 24e: checkcast net/minecraft/class_151
      // 251: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 254: athrow
      // 255: aload 0
      // 256: sipush 30603
      // 259: ldc2_w 6823728944014553917
      // 25c: lload 2
      // 25d: lxor
      // 25e: pop2
      // 25f: pop
      // 260: ldc_w "settings"
      // 263: ldc2_w 6912161942630590520
      // 266: lload 2
      // 267: pop2
      // 268: pop2
      // 269: checkcast java/lang/String
      // 26c: ldc2_w 6916596419799842878
      // 26f: lload 2
      // 270: pop2
      // 271: pop2
      // 272: checkcast java/lang/String
      // 275: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 278: aload 4
      // 27a: ifnonnull 3af
      // 27d: ifeq 3ab
      // 280: goto 290
      // 283: ldc2_w 6916927764682149251
      // 286: lload 2
      // 287: pop2
      // 288: pop2
      // 289: checkcast net/minecraft/class_151
      // 28c: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28f: athrow
      // 290: aload 0
      // 291: sipush 12107
      // 294: ldc2_w 7723555750945467388
      // 297: lload 2
      // 298: lxor
      // 299: pop2
      // 29a: pop
      // 29b: ldc_w "settings"
      // 29e: ldc2_w 6912937061653470553
      // 2a1: lload 2
      // 2a2: pop2
      // 2a3: pop2
      // 2a4: checkcast java/lang/String
      // 2a7: ldc2_w 6916351734469326409
      // 2aa: lload 2
      // 2ab: pop2
      // 2ac: pop2
      // 2ad: checkcast java/lang/String
      // 2b0: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 2b3: ldc2_w 6913479829531338004
      // 2b6: lload 2
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 2bc: dup
      // 2bd: astore 5
      // 2bf: ldc2_w 6915099633701054932
      // 2c2: lload 2
      // 2c3: pop2
      // 2c4: pop2
      // 2c5: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 2c8: astore 0
      // 2c9: aload 0
      // 2ca: ldc2_w 6915455700807393410
      // 2cd: lload 2
      // 2ce: pop2
      // 2cf: pop2
      // 2d0: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2d5: ifeq 3ab
      // 2d8: aload 0
      // 2d9: ldc2_w 6914935274344738960
      // 2dc: lload 2
      // 2dd: pop2
      // 2de: pop2
      // 2df: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2e4: checkcast com/google/gson/JsonElement
      // 2e7: dup
      // 2e8: astore 5
      // 2ea: aload 4
      // 2ec: ifnonnull 35e
      // 2ef: ldc2_w 6913544104866680976
      // 2f2: lload 2
      // 2f3: pop2
      // 2f4: pop2
      // 2f5: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 2f8: aload 4
      // 2fa: ifnonnull 3af
      // 2fd: goto 30d
      // 300: ldc2_w 6916927764682149251
      // 303: lload 2
      // 304: pop2
      // 305: pop2
      // 306: checkcast net/minecraft/class_151
      // 309: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 30c: athrow
      // 30d: ifne 331
      // 310: goto 320
      // 313: ldc2_w 6916927764682149251
      // 316: lload 2
      // 317: pop2
      // 318: pop2
      // 319: checkcast net/minecraft/class_151
      // 31c: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31f: athrow
      // 320: aload 0
      // 321: goto 2ca
      // 324: ldc2_w 6916927764682149251
      // 327: lload 2
      // 328: pop2
      // 329: pop2
      // 32a: checkcast net/minecraft/class_151
      // 32d: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 330: athrow
      // 331: aload 5
      // 333: ldc2_w 6912205921368262126
      // 336: lload 2
      // 337: pop2
      // 338: pop2
      // 339: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 33c: sipush 15158
      // 33f: ldc2_w 7060651027988955011
      // 342: lload 2
      // 343: lxor
      // 344: pop2
      // 345: pop
      // 346: ldc_w "name"
      // 349: ldc2_w 6912161942630590520
      // 34c: lload 2
      // 34d: pop2
      // 34e: pop2
      // 34f: checkcast java/lang/String
      // 352: ldc2_w 6916351734469326409
      // 355: lload 2
      // 356: pop2
      // 357: pop2
      // 358: checkcast java/lang/String
      // 35b: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 35e: ldc2_w 6914632305572487276
      // 361: lload 2
      // 362: pop2
      // 363: pop2
      // 364: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 367: astore 6
      // 369: aload 1
      // 36a: aload 6
      // 36c: ldc2_w 6914748453634744479
      // 36f: lload 2
      // 370: pop2
      // 371: pop2
      // 372: checkcast java/lang/String
      // 375: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSetting (Ljava/lang/String;)Lorg/rusherhack/core/setting/Setting; 2
      // 37a: dup
      // 37b: astore 6
      // 37d: aload 4
      // 37f: ifnonnull 397
      // 382: ifnull 2c9
      // 385: goto 395
      // 388: ldc2_w 6916927764682149251
      // 38b: lload 2
      // 38c: pop2
      // 38d: pop2
      // 38e: checkcast net/minecraft/class_151
      // 391: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 394: athrow
      // 395: aload 6
      // 397: aload 5
      // 399: ldc2_w 6913758769450521071
      // 39c: lload 2
      // 39d: pop2
      // 39e: pop2
      // 39f: checkcast com/google/gson/JsonElement
      // 3a2: invokevirtual org/rusherhack/core/setting/Setting.deserialize (Lcom/google/gson/JsonElement;)Z
      // 3a5: pop
      // 3a6: aload 4
      // 3a8: ifnull 2c9
      // 3ab: bipush 1
      // 3ac: dup
      // 3ad: dup
      // 3ae: pop2
      // 3af: ireturn
      // 3b0: bipush 0
      // 3b1: bipush 1
      // 3b2: dup
      // 3b3: pop2
      // 3b4: ireturn
   }

   public IFontRenderer getFontRenderer() {
      long var1 = d ^ 97678835195961L;
      long var10000 = -4349331862544893330L;
      IWindowManager var3 = RusherHackAPI.getWindowManager();
      long var10001 = -4348212020498586986L;
      return var3.getFontRenderer();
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
      // 00: getstatic org/rusherhack/client/api/feature/window/Window.d J
      // 03: ldc2_w 126955952487137
      // 06: lxor
      // 07: lstore 6
      // 09: ldc2_w -2775603778296936210
      // 0c: lload 6
      // 0e: pop2
      // 0f: pop2
      // 10: invokestatic org/rusherhack/client/api/feature/window/Window.ʧ ()[Lorg/rusherhack/core/setting/Setting;
      // 13: astore 8
      // 15: aload 0
      // 16: iload 5
      // 18: istore 0
      // 19: astore 5
      // 1b: aload 5
      // 1d: ldc2_w -2779405907997820827
      // 20: lload 6
      // 22: pop2
      // 23: pop2
      // 24: invokevirtual org/rusherhack/client/api/feature/window/Window.getRootView ()Lorg/rusherhack/client/api/ui/window/view/WindowView;
      // 27: dload 1
      // 28: dload 3
      // 29: iload 0
      // 2a: ldc2_w -2774361336062408640
      // 2d: lload 6
      // 2f: pop2
      // 30: pop2
      // 31: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.mouseClicked (DDI)Z
      // 34: aload 8
      // 36: ifnonnull 66
      // 39: ifeq 62
      // 3c: goto 4d
      // 3f: ldc2_w -2775075233729148158
      // 42: lload 6
      // 44: pop2
      // 45: pop2
      // 46: checkcast net/minecraft/class_151
      // 49: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4c: athrow
      // 4d: bipush 3
      // 4e: bipush 5
      // 4f: iand
      // 50: dup
      // 51: dup
      // 52: pop2
      // 53: ireturn
      // 54: ldc2_w -2775075233729148158
      // 57: lload 6
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast net/minecraft/class_151
      // 5e: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 61: athrow
      // 62: bipush 0
      // 63: bipush 1
      // 64: dup
      // 65: pop2
      // 66: ireturn
   }

   public boolean isFocused() {
      long var1 = d ^ 133538702059342L;
      long var10001 = -8874390677150969546L;
      return this.Ƕ;
   }

   @Override
   public void onKeybindEvent() {
      long var1 = d ^ 107425328314700L;
      int var10002 = 3 ^ 3;
      boolean var10004 = true;
      long var10003 = 6545490095931198234L;
      this.setHidden((boolean)var10002);
      Runnable var10000 = () -> {
         long var1x = d ^ 117827213058558L;
         long var10000x = 172018910178245545L;
         IWindowManager var3 = RusherHackAPI.getWindowManager();
         long var10002x = 171294099743650995L;
         var3.moveToTop(this);
      };
      long var10001 = 6545788042487027210L;
      RusherHackAPI.schedule(var10000);
   }

   @Override
   public boolean charTyped(char var1) {
      long var2 = d ^ 130551144898806L;
      long var10001 = 250676307493659250L;
      WindowView var6 = this.getRootView();
      long var10002 = 243710847537000013L;
      return var6.charTyped(var1);
   }

   @Override
   public String getBindReference() {
      long var1 = d ^ 60310730378024L;
      short var10000 = 9314;
      long var10001 = 6042860932909799321L ^ var1;
      var10001 = -1682159417306682863L;
      String var3 = "feature_window_%s";
      int var10003 = 2 ^ 3;
      Object[] var5 = new Object[2 ^ 3];
      int var6 = 1;
      var6 = 3 ^ 3;
      boolean var10005 = true;
      long var9 = -1679558610872212151L;
      String var10004 = this.getName();
      long var10 = -1677282522153499149L;
      var10004 = var10004.toLowerCase();
      long var10006 = -1683073130897088656L;
      String var11 = "a";
      long var10007 = -1682159417306682863L;
      String var12 = Animation.$("B");
      var10007 = -1679724571392799951L;
      var5[var6] = var10004.replace(var11, var12);
      return g<"ª">(var3, var5, -1676563580610505253L, var1);
   }

   public void onClose() {
      long var1 = d ^ 116363214818881L;
      int var10001 = 4 ^ 5;
      int var10003 = 4 ^ 5;
      long var10002 = 7916000996068441111L;
      this.setHidden((boolean)var10001);
   }

   public void setFocused(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/feature/window/Window.d J
      // 03: ldc2_w 101792366911541
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 265497915681460794
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/feature/window/Window.ʧ ()[Lorg/rusherhack/core/setting/Setting;
      // 11: astore 4
      // 13: aload 0
      // 14: iload 1
      // 15: istore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnonnull 4c
      // 1d: iload 0
      // 1e: dup_x1
      // 1f: ldc2_w 264851825974859341
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: putfield org/rusherhack/client/api/feature/window/Window.Ƕ Z
      // 28: ifne 5e
      // 2b: goto 3b
      // 2e: ldc2_w 263702627412005334
      // 31: lload 2
      // 32: pop2
      // 33: pop2
      // 34: checkcast net/minecraft/class_151
      // 37: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3a: athrow
      // 3b: aload 1
      // 3c: goto 4c
      // 3f: ldc2_w 263702627412005334
      // 42: lload 2
      // 43: pop2
      // 44: pop2
      // 45: checkcast net/minecraft/class_151
      // 48: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4b: athrow
      // 4c: ldc2_w 268455582930248369
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: invokevirtual org/rusherhack/client/api/feature/window/Window.getRootView ()Lorg/rusherhack/client/api/ui/window/view/WindowView;
      // 55: ldc2_w 269880638389233759
      // 58: lload 2
      // 59: pop2
      // 5a: pop2
      // 5b: invokevirtual org/rusherhack/client/api/ui/window/view/WindowView.unfocus ()V
      // 5e: return
   }

   public abstract WindowView getRootView();

   @Override
   public void mouseMoved(double var1, double var3) {
      long var5 = d ^ 280873070852L;

      try {
         long var8 = 1341704192390754975L;
         if (this.isDragging()) {
            long var10007 = 1341773079852575713L;
            double var10005 = var1 - this.ʮ;
            long var10006 = 1338361912239676994L;
            double var10004 = this.á(var10005);
            long var12 = 1341101900618187154L;
            this.setX(var10004);
            long var11 = 1340353986547982830L;
            double var10002 = var3 - this.Ɠ;
            long var10003 = 1338361912239676994L;
            double var9 = this.á(var10002);
            long var10 = 1339323371232480614L;
            this.setY(var9);
         }
      } catch (class_151 var7) {
         long var10001 = 1340244138803773671L;
         throw c(var7);
      }
   }

   @Override
   public String getReferenceKey() {
      long var1 = d ^ 116390209810245L;
      String var10000 = IFeatureConfigurable.super.getReferenceKey();
      short var10001 = 3599;
      long var10002 = 5626981057436309909L ^ var1;
      return "feature.window." + var10000;
   }

   @Override
   public List<Setting<?>> getSettings() {
      long var1 = d ^ 129514024979467L;
      long var10001 = 3423026234375173247L;
      return this.Ы;
   }

   public Window(String param1, double param2, double param4, double param6, double param8) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/window/Window.d J
      // 003: ldc2_w 25144044164605
      // 006: lxor
      // 007: lstore 10
      // 009: aload 0
      // 00a: aload 1
      // 00b: astore 0
      // 00c: astore 1
      // 00d: ldc2_w -691453482099529742
      // 010: lload 10
      // 012: pop2
      // 013: pop2
      // 014: invokestatic org/rusherhack/client/api/feature/window/Window.ʧ ()[Lorg/rusherhack/core/setting/Setting;
      // 017: dload 8
      // 019: aload 1
      // 01a: dup_x2
      // 01b: dload 6
      // 01d: dload 4
      // 01f: aload 1
      // 020: dup_x2
      // 021: dload 2
      // 022: dload 4
      // 024: aload 1
      // 025: dup_x2
      // 026: dload 2
      // 027: dload 8
      // 029: aload 1
      // 02a: dup_x2
      // 02b: dload 6
      // 02d: ldc_w ""
      // 030: aload 1
      // 031: dup_x1
      // 032: aload 1
      // 033: aload 0
      // 034: dup_x1
      // 035: bipush 3
      // 036: bipush 3
      // 037: ixor
      // 038: aload 1
      // 039: dup_x1
      // 03a: bipush 3
      // 03b: bipush 3
      // 03c: ixor
      // 03d: aconst_null
      // 03e: aload 1
      // 03f: dup_x1
      // 040: dup_x2
      // 041: invokespecial org/rusherhack/client/api/ui/ElementBase.<init> ()V
      // 044: ldc2_w -693180922534250334
      // 047: lload 10
      // 049: pop2
      // 04a: pop2
      // 04b: putfield org/rusherhack/client/api/feature/window/Window.Ʊ Lorg/rusherhack/client/api/render/graphic/IGraphic;
      // 04e: new java/util/ArrayList
      // 051: aload 1
      // 052: dup
      // 053: pop2
      // 054: dup
      // 055: invokespecial java/util/ArrayList.<init> ()V
      // 058: putfield org/rusherhack/client/api/feature/window/Window.Ы Ljava/util/List;
      // 05b: bipush 1
      // 05c: dup
      // 05d: pop2
      // 05e: ldc2_w -690817063474698942
      // 061: lload 10
      // 063: pop2
      // 064: pop2
      // 065: putfield org/rusherhack/client/api/feature/window/Window.ф Z
      // 068: bipush 1
      // 069: dup
      // 06a: pop2
      // 06b: ldc2_w -690442837621483900
      // 06e: lload 10
      // 070: pop2
      // 071: pop2
      // 072: putfield org/rusherhack/client/api/feature/window/Window.Ւ Z
      // 075: ldc2_w -690114612201596122
      // 078: lload 10
      // 07a: pop2
      // 07b: pop2
      // 07c: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 07f: ldc_w "="
      // 082: ldc2_w -688236106849684284
      // 085: lload 10
      // 087: pop2
      // 088: pop2
      // 089: checkcast java/lang/String
      // 08c: ldc_w "\u001e"
      // 08f: ldc2_w -688586869345828443
      // 092: lload 10
      // 094: pop2
      // 095: pop2
      // 096: checkcast java/lang/String
      // 099: ldc2_w -692064081240648220
      // 09c: lload 10
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast java/lang/CharSequence
      // 0a3: checkcast java/lang/CharSequence
      // 0a6: invokevirtual java/lang/String.replace (Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;
      // 0a9: putfield org/rusherhack/client/api/feature/window/Window.Ȕ Ljava/lang/String;
      // 0ac: ldc2_w -687934465711562136
      // 0af: lload 10
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: putfield org/rusherhack/client/api/feature/window/Window.ц Ljava/lang/String;
      // 0b6: ldc2_w -688049229241633864
      // 0b9: lload 10
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: putfield org/rusherhack/client/api/feature/window/Window.Ե Ljava/lang/String;
      // 0c0: ldc2_w -687357367382030850
      // 0c3: lload 10
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: putfield org/rusherhack/client/api/feature/window/Window.width D
      // 0ca: ldc2_w -689400185073741361
      // 0cd: lload 10
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: putfield org/rusherhack/client/api/feature/window/Window.height D
      // 0d4: ldc2_w -691975935398369941
      // 0d7: lload 10
      // 0d9: pop2
      // 0da: pop2
      // 0db: invokevirtual org/rusherhack/client/api/ui/ElementBase.setX (D)V
      // 0de: ldc2_w -689282612212782689
      // 0e1: lload 10
      // 0e3: pop2
      // 0e4: pop2
      // 0e5: invokevirtual org/rusherhack/client/api/ui/ElementBase.setY (D)V
      // 0e8: putfield org/rusherhack/client/api/feature/window/Window.Ͱ D
      // 0eb: putfield org/rusherhack/client/api/feature/window/Window.Є D
      // 0ee: putfield org/rusherhack/client/api/feature/window/Window.ƺ D
      // 0f1: putfield org/rusherhack/client/api/feature/window/Window.ɮ D
      // 0f4: astore 12
      // 0f6: ldc2_w -686867377927548865
      // 0f9: lload 10
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: invokestatic org/rusherhack/client/api/RusherHackAPI.getBindManager ()Lorg/rusherhack/client/api/bind/IBindManager;
      // 100: aload 1
      // 101: ldc2_w -687075756257063825
      // 104: lload 10
      // 106: pop2
      // 107: pop2
      // 108: checkcast org/rusherhack/core/bind/IBindable
      // 10b: invokeinterface org/rusherhack/client/api/bind/IBindManager.register (Lorg/rusherhack/core/bind/IBindable;)V 2
      // 110: aload 12
      // 112: ifnull 150
      // 115: ldc2_w -688417412289429711
      // 118: lload 10
      // 11a: pop2
      // 11b: pop2
      // 11c: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 11f: ifeq 145
      // 122: goto 133
      // 125: ldc2_w -693388941994875874
      // 128: lload 10
      // 12a: pop2
      // 12b: pop2
      // 12c: checkcast net/minecraft/class_151
      // 12f: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 132: athrow
      // 133: bipush 0
      // 134: goto 146
      // 137: ldc2_w -693388941994875874
      // 13a: lload 10
      // 13c: pop2
      // 13d: pop2
      // 13e: checkcast net/minecraft/class_151
      // 141: invokestatic org/rusherhack/client/api/feature/window/Window.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 144: athrow
      // 145: bipush 1
      // 146: ldc2_w -688067395015841774
      // 149: lload 10
      // 14b: pop2
      // 14c: pop2
      // 14d: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 150: return
   }

   public JsonElement serialize() {
      long var1 = d ^ 68015803954959L;
      Setting[] var10000 = g<"ª">(-7740177327618308864L, var1);
      JsonObject var8 = new JsonObject();
      Setting[] var3 = var10000;
      short var10005 = 30073;
      long var10006 = 4903177995882838698L ^ var1;
      short var12 = 28869;
      long var10007 = 7905985765075238686L ^ var1;
      short var10009 = 25896;
      long var10010 = 2059706665747852021L ^ var1;
      g<"J">(var8, g<"ª">("name", -7745189834517142697L, var1), g<"J">(this, -7739988663576094354L, var1), -7737219228975636227L, var1);
      g<"J">(
         var8,
         g<"ª">("b5n8o2", -7745962754516249034L, var1),
         g<"ª">(g<"J">(this, -7745844884070340931L, var1), -7737391600191164831L, var1),
         -7741252080160998057L,
         var1
      );
      g<"J">(
         var8,
         g<"ª">(" S%I5Y\"", -7745189834517142697L, var1),
         g<"ª">(g<"J">(this, -7744831414792675593L, var1), -7737391600191164831L, var1),
         -7741252080160998057L,
         var1
      );
      g<"J">(
         var8,
         g<"ª">("e", -7745962754516249034L, var1),
         g<"ª">(g<"J">(this, -7738288882888824410L, var1), -7744620182042318400L, var1),
         -7746024717943682415L,
         var1
      );
      g<"J">(
         var8,
         g<"ª">("8", -7745189834517142697L, var1),
         g<"ª">(g<"J">(this, -7740671044267202789L, var1), -7744620182042318400L, var1),
         -7746024717943682415L,
         var1
      );
      if (!g<"J">(g<"à">(this, -7744713411029577861L, var1), -7739710428052948921L, var1)) {
         JsonArray var5 = new JsonArray();
         Iterator var6 = g<"J">(g<"à">(this, -7744713411029577861L, var1), -7745415886919367162L, var1);

         label23:
         while (true) {
            boolean var9 = g<"J">(var6, -7739504016525562899L, var1);

            Setting var7;
            do {
               if (!var9) {
                  break label23;
               }

               Setting var10 = var7 = (Setting)g<"J">(var6, -7738968987169899521L, var1);
               int var10001 = 3 >> 2;
               boolean var10003 = true;
               var9 = g<"J">(var10, (boolean)var10001, -7739157263327096636L, var1);
            } while (var3 != null);

            if (var9) {
               g<"J">(var5, g<"J">(var7, -7738832654315959084L, var1), -7744950406636958167L, var1);
               if (var3 != null) {
                  break;
               }
            }
         }

         short var11 = 25913;
         long var10002 = 2370225295092820719L ^ var1;
         g<"J">(var8, g<"ª">("settings", -7745962754516249034L, var1), var5, -7745441132324810911L, var1);
      }

      return var8;
   }

   public AbstractCommand createCommand() {
      return new ToggleableFeatureCommand(this);
   }

   @Override
   public boolean keyTyped(int var1, int var2, int var3) {
      long var4 = d ^ 51131700267188L;
      long var10001 = 3114464522036644400L;
      WindowView var8 = this.getRootView();
      long var10004 = 3115125757098988557L;
      return var8.keyTyped(var1, var2, var3);
   }

   @Override
   public String getDescription() {
      long var1 = d ^ 63519771342231L;
      long var10001 = -3019204211928198190L;
      return this.Ե;
   }

   @Override
   public double getHeight() {
      long var1 = d ^ 117066324976341L;
      long var10001 = -4519715677146028313L;
      return this.height;
   }

   @Nullable
   public IGraphic getIcon() {
      long var1 = d ^ 89897233700725L;
      long var10001 = -5410770923458856406L;
      return this.Ʊ;
   }

   @Override
   public double getWidth() {
      long var1 = d ^ 127778983483199L;
      long var10001 = 8409459607370188604L;
      return this.width;
   }

   public void setIcon(IGraphic var1) {
      long var2 = d ^ 85022366366571L;
      long var10002 = 1798915450120656436L;
      this.Ʊ = var1;
   }

   @Override
   public String getName() {
      long var1 = d ^ 28684925632169L;
      long var10001 = -7116423781061136929L;
      return this.Ȕ;
   }

   @Override
   public boolean isDragging() {
      long var1 = d ^ 111005208647482L;
      long var10001 = 8407235129584276547L;
      return this.Ւ;
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      long var7 = d ^ 106581063838462L;
      int var10000 = 3 >> 2;
      long var10002 = -3930935947789932422L;
      WindowView var10001 = this.getRootView();
      long var10005 = -3936083521870692110L;
      var10001.mouseScrolled(var1, var3, var5);
      boolean var9 = true;
      return (boolean)var10000;
   }

   public void setHidden(boolean var1) {
      long var2 = d ^ 29145821443018L;
      long var10002 = -8043791952882662539L;
      this.ф = var1;
   }

   @Override
   public void tick() {
      long var1 = d ^ 46386125988711L;
      long var10001 = 66366841153790435L;
      WindowView var10000 = this.getRootView();
      var10001 = 68237433594273888L;
      var10000.tick();
   }

   @Override
   public boolean isHidden() {
      long var1 = d ^ 17822994717358L;
      long var10001 = 4123818834397833745L;
      return this.ф;
   }

   public boolean renderIcon(double var1, double var3, double var5, double var7) {
      long var9 = d ^ 86822630610927L;

      try {
         if (g<"à">(this, -5443994643574752592L, var9) != null) {
            int var10000 = 4 ^ 5;
            g<"J">(g<"J">(this, -5443683952275949716L, var9), g<"à">(this, -5443994643574752592L, var9), var1, var3, var5, var7, -5441672656467622147L, var9);
            boolean var12 = true;
            return (boolean)var10000;
         }
      } catch (class_151 var11) {
         throw g<"ª">(var11, -5444062195721017844L, var9);
      }

      boolean var10002 = true;
      return false;
   }

   @Override
   public String getDisplayName() {
      long var1 = d ^ 112805954394345L;
      long var10001 = -331147091990106244L;
      return this.ц;
   }

   public void setDragging(boolean var1, double var2, double var4) {
      long var6 = d ^ 25926307703252L;
      long var10006 = -8484204799966467411L;
      this.Ւ = var1;
      long var10004 = -8480568005330078927L;
      this.ʮ = var2;
      long var10002 = -8481981188222600898L;
      this.Ɠ = var4;
   }

   public static void Ǎ(Setting[] var0) {
      Ϗ = var0;
   }

   public static Setting[] ʧ() {
      return Ϗ;
   }

   static {
      long var9 = d ^ 118234496220956L;
      b();
      g<"ª">(null, 6666886696119643372L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[13];
      int var5 = 0;
      String var4 = "\u0093:º:Ã,d'$A%ìýb\u001fb\u0010\u009a;zrKóÝÍÅY»§wÁ¿\b\u0018íÖ\t\u0084Ñ\u008e]U8=vãÙì]<Ò3?¥Ø\u008dðÕ\u00187ç|\u0081óòN£Aõóº\u0086<\u0094|\u008càÙG&u\u009cF\u0010Uãw¾ºD½Xh¿{\u009f4\u0084ÑÐ\u0010%Ó>ô¡\u000f¶ \u001c%\u0090&ûV©\u00130¨I\fMKµÇ{ëÎ°ÈY\u0091\u007fVY\u001f\u0096z×\"æ-M\r\u0016\u0017·Ó\u000bä\u001b~MÁ£¬ÞN\u0098Á\u009bî4ð\u0086\u0089\u0010ÆtL«õ¶64\u0090\u001an¨á3!M\u0010¡ fØC£#\u0083·%qp«\u0005Pg\u0010=\u008bÆïJ8Ð\u0002mÏ\u0086\u0002ä¤ïn \b[æ\u0003\u0014\u0088l2\u0003×¸óâ¸*û^\u0005\u0088G\n\u0004ïÈ\u0002ñz\u008eº\u0011Ûý";
      int var6 = "\u0093:º:Ã,d'$A%ìýb\u001fb\u0010\u009a;zrKóÝÍÅY»§wÁ¿\b\u0018íÖ\t\u0084Ñ\u008e]U8=vãÙì]<Ò3?¥Ø\u008dðÕ\u00187ç|\u0081óòN£Aõóº\u0086<\u0094|\u008càÙG&u\u009cF\u0010Uãw¾ºD½Xh¿{\u009f4\u0084ÑÐ\u0010%Ó>ô¡\u000f¶ \u001c%\u0090&ûV©\u00130¨I\fMKµÇ{ëÎ°ÈY\u0091\u007fVY\u001f\u0096z×\"æ-M\r\u0016\u0017·Ó\u000bä\u001b~MÁ£¬ÞN\u0098Á\u009bî4ð\u0086\u0089\u0010ÆtL«õ¶64\u0090\u001an¨á3!M\u0010¡ fØC£#\u0083·%qp«\u0005Pg\u0010=\u008bÆïJ8Ð\u0002mÏ\u0086\u0002ä¤ïn \b[æ\u0003\u0014\u0088l2\u0003×¸óâ¸*û^\u0005\u0088G\n\u0004ïÈ\u0002ñz\u008eº\u0011Ûý"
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
                     f = var7;
                     g = new String[13];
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

                  var4 = "¶\nr»z\u008aëH¬\u008aðí\u009b \u009a¨\u0018ä\u0014©ÖÌ\u009b\u0010\u0010\u009euIÃÄMò¸ê\u0083{q\u0088:\u0019*";
                  var6 = "¶\nr»z\u008aëH¬\u008aðí\u009b \u009a¨\u0018ä\u0014©ÖÌ\u009b\u0010\u0010\u009euIÃÄMò¸ê\u0083{q\u0088:\u0019*".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private static class_151 c(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23381;
      if (g[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/feature/window/Window", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = f[var5].getBytes("ISO-8859-1");
         g[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return g[var5];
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
         throw new RuntimeException("org/rusherhack/client/api/feature/window/Window" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (w[var4] != null) {
         return var4;
      } else {
         Object var5 = v[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 39;
               case 1 -> 9;
               case 2 -> 43;
               case 3 -> 38;
               case 4 -> 16;
               case 5 -> 50;
               case 6 -> 28;
               case 7 -> 24;
               case 8 -> 15;
               case 9 -> 19;
               case 10 -> 55;
               case 11 -> 13;
               case 12 -> 46;
               case 13 -> 59;
               case 14 -> 33;
               case 15 -> 45;
               case 16 -> 48;
               case 17 -> 56;
               case 18 -> 1;
               case 19 -> 14;
               case 20 -> 29;
               case 21 -> 26;
               case 22 -> 12;
               case 23 -> 32;
               case 24 -> 30;
               case 25 -> 57;
               case 26 -> 51;
               case 27 -> 52;
               case 28 -> 4;
               case 29 -> 34;
               case 30 -> 49;
               case 31 -> 20;
               case 32 -> 61;
               case 33 -> 54;
               case 34 -> 62;
               case 35 -> 23;
               case 36 -> 25;
               case 37 -> 17;
               case 38 -> 22;
               case 39 -> 11;
               case 40 -> 10;
               case 41 -> 36;
               case 42 -> 2;
               case 43 -> 47;
               case 44 -> 58;
               case 45 -> 53;
               case 46 -> 6;
               case 47 -> 0;
               case 48 -> 31;
               case 49 -> 41;
               case 50 -> 18;
               case 51 -> 35;
               case 52 -> 8;
               case 53 -> 5;
               case 54 -> 3;
               case 55 -> 7;
               case 56 -> 21;
               case 57 -> 42;
               case 58 -> 27;
               case 59 -> 40;
               case 60 -> 37;
               case 61 -> 44;
               case 62 -> 60;
               default -> 63;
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

            w[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      v[0] = "P!\u001cl9-L;\u001e0#9\\8U!'1Z=\u000fl*(V}\u001d'*,J!\u001el<1Q7\u00145e\u000fV=\u001f-<";
      v[1] = boolean.class;
      w[1] = "java/lang/Boolean";
      v[2] = void.class;
      w[2] = "java/lang/Void";
      v[3] = "\rc_E'-\u0001k^\u000en%\u001dc\\E\n1\u0001bw\u0007%/\u000bbF";
      v[4] = "ng\u001a&MKr}\u0018zW_b~SkSWd{\t&^Nh;\ba\u0011Ih{\u0019gH\u0010w|\u0018\u007f\u0011ih{\u0019gHhhp\n";
      v[5] = char.class;
      w[5] = "java/lang/Character";
      v[6] = "%tOx*\u001d9nM$0\t)m\u000654\u0001/h\\x9\u0018#(Z36\f/t\u00061*\t:nA5v!\rtI&0\u0001)";
      v[7] = "#*W\u0015}w(%FZ\u0000o;\"O\u0013";
      v[8] = "!h\u001ax C\bQ\u0006b\"\u001f\u0012E\u0016ai\u000e\u0015V\u0010$4\b\u000eP\u001cd C)A\u0001~.\u0003\u001d\u001f";
      v[9] = "!L?\n+m=V=V1y-UvG6j+\u0010+A-l'P?\n\n}:J1J>";
      v[10] = "?\u007f2i>\u00193w3\"w\u0011/\u007f1i\u0013\u00053~\u0010%3\u0013?d";
      v[11] = "OAS\u0000::DNBOZ#HB@\u0013";
      v[12] = "7\u001d)1\r7+\u0007+m\u0017#;\u0004`|\u00100=A/q\u0016/9\u001b'p\u0011l\u0019\u0001'r\u001e61\u0000 ";
      v[13] = "g|-e<lyt7*^p~i";
      v[14] = "\u0006\u0005\u0000`\"G\r\n\u0011/HD\u0019\u0006\u001ad";
      v[15] = double.class;
      w[15] = "java/lang/Double";
      v[16] = "\tM?(]M\u0005E>c\u0014E\u0019M<(pQ\u0005L\u0013tHC\u0013";
      v[17] = "\u0004m\u001c\u000fY\u0018\u000fb\r@5\u001b\u0001`\u000f\u000f\u0019";
      v[18] = "D\u000e\u001f0\u00076X\u0014\u001dl\u001d\"H\u0017V}\u0019*N\u0012\f0\u00143BR\rj\u001c/XR\u0017|\u001f&H\b\u000b0%/J\u0005\u001dl8&X\u000f\u0019y\u0010";
      v[19] = "\u0004}\u001dsU\"\u001au\u0007<2#\u000bn\nf\u0014%";
      v[20] = "]\u001cA8\u0003\\V\u0013PwbR]\u0018T-";
      v[21] = "\u0015qOXjN\tkM\u0004pZ\u0019h\u0006\u0015tR\u001fm\\XyK\u0013-]\u001f6~\u0016fE\u0013vO8b[\u0013";
      v[22] = "_\u001b\u0017uL\u0002C\u0001\u0015)V\u0016S\u0002^8R\u001eU\u0007\u0004u_\u0007YG\".M\u001fU\u001b8:]\u001cq99";
      v[23] = "\u0010+]NC<\u001b$L\u0001?%\u0014$JM\u00015";
      v[24] = "8E>d d$_<8:p4\\w)>x2Y-d3a>\u0019*3!e2Zw\u0003\u0005x9S6=\u001fp9V>/ ";
      v[25] = "nFP\u001fQ\u0000r\\RCK\u0014b_\u0019RO\u001cdZC\u001fB\u0005h\u001aUXM\u0011/}uXM\u0011LUYPD\u0010s";
      v[26] = "\u0006{34:\u001a\u001aa1h \u000e\nbzy'\u001d\f'6s&\u000bG@\u0016s&\u000b\bk8\u007f";
      v[27] = "G=\f[]NL2\u001d\u00140JL.)_\u0002WH2\u0019_";
      v[28] = "\u0016'\u001fH.\u0002\u0016'\b\u0014\"\r\fl\b\n\"\u0018\u000b\u001dZSr";
      v[29] = "\u0004\u0002P~I]\u0018\u0018R\"SI\b\u001b\u00193WA\u000e\u001eC~ZX\u0002^E5UL\u000e\u0002\u00196TF\u001f^~\u0016TF\u001f\"R>_M\u0019\u0015E";
      v[30] = "G{3<y|[a1`chKbzqg`Mg <jyA'&wemM{z[YlFm1`n{\u001aM";
      v[31] = "r\\\u0016PbDnF\u0014\fxP~E_\u001d|Xx@\u0005PqAt\u0000\u0004\u0017>Ft@\u0015\u0011g\u001fJG\u001f\u001a\u007fFUO\u001f\u001a|Tol\u0010\ru";
      v[32] = "@0g8V!i\t{\"T}s\u001dk!\u001flt\u000emdBjo\ba$V!H\u0019|>Xa|G";
      v[33] = int.class;
      w[33] = "java/lang/Integer";
      v[34] = " 1}\u000f\r#<+\u007fS\u00177,(4B\u0013?*-n\u000f\u001e&&moHQ\u0013#&wD\u0011\"\u0007\"tE\u00133=\u0001{R\u001a";
      v[35] = float.class;
      w[35] = "java/lang/Float";
      v[36] = "|:$CTiw55\f7db3";
      v[37] = long.class;
      w[37] = "java/lang/Long";
      v[38] = "Mg:\u0004X}8G1\u000bI2YI:\u0000Mh-";
      v[39] = "\u001e09I<V\u0002*;\u0015&B\u0012)p\u0004!Q\u0014l8\u0002/W\u00040;I\u0007e\u0014#*\u0012<F2-0\u0001'D\u00040?\u0005\"F";
      v[40] = "q4\u001b>\u0014y+=Humq|0E~\u0011fk_E<U6x0E5\u0007t\u0011fY=\u000e;qo\u001dd\u0011\u000b";
      v[41] = "RQ)\u000eZ^O\u000bzwЂn\u0005\u0006pI\\\u0012\r\u0015f\u0010";
      v[42] = "['gyUXU&g?lO[rdn+_2\u007fbi\u000bO^-\u007fi\\1['gyUXU&g?l";
      v[43] = "\u000b\u0005\u0016CU)\u0007\u000f\u000b\u0000*\u007f\b\u001e-\\L| \u000b\u0001TE}\u001fb\u0007V\u0015+\u001c\u0010]_F`e";
      v[44] = "sl2:+Ln6aC/\u001dy(mC9\u0007\u007f3s/k\u001a\u007fd";
      v[45] = "@\u0013\u00139\u000f[X@\u0018&t\fF\u0015#{\u0014XS\u0012_p\u001f\u0002Ay\u001a<L\u0006\u001a\u0019\u0013x\u0015\u0019*";
      v[46] = "NVy'%PH](lE\u0015\u0012I!=8\u0013t\u001e;n&X\u0014\u0017\u007f79h";
      v[47] = "?jZ\u001ebM\"0\tgx\u0006\u00175\u000e\u001ab\u00105R\\\u000b%\u0013`+]\u000b%BY";
      v[48] = "@9Sz|+]c\u0000\u0003ɡ\u001bOz\u0006dyw\u001dg\u00063";
      v[49] = "fR8s+\u0000{\bk\nќ0i\u0011mm.\\;\fm:";
      v[50] = "2`\u0013 \na<*\rw:?^gE/Ex/8C7S\u0013cb\u00194Qb<d\u0001\":";
      v[51] = "]XDEID@\u0002\u0017<]\u0019G:\u001c[N*Z\r\u0004<\b\u0005\u0004\u0011\u001b\u0004\u000e\u000eUZ{";
      v[52] = "Dd\u001dM\u001c\u0005Ag^\u0016v\u0014Fez\u001f\u0010\u0017FcM\bv\u001f\u001bt\\\u001e\b\u0011\u0011i\u001fr";
      v[53] = "PmyD`)[f#V\u000b:\u0007q\rFI.\rk\u0003Wi8\u0001qD\u00023+\u000fb=R:lR\r";
      v[54] = "V6EUt;\u0006?\u0002\b\u001b+\u0005b;\r#&\u0016eJR%>\u0000\u000e\u0001P&;\u0002r\n[|)i7F\bxr\t>\u0002QgB";
      v[55] = "z\u000e\u0016Qw\u0012r\u001d\u0000\b\n\u000f7\f\n\u0006v\t1a\u001c\u000ed\u001es\u0003\r\u001fi\u0005K";
      v[56] = "\u001f>`oZO\u0002d3\u0016@\u00049g3zL\u0019y?3*OF\u0000>3*\u001e\u007f";
      v[57] = "ntd#R\u001a`-xc8ƏP-k.VR),k.\u0007kii?q\b\u000b`-fn8";
      v[58] = "\u001c\u000fB(z{\u0001U\u0011QԼKG\u000f\u0019.j:\u0018\t\u00018";
      v[59] = ".p\u0004dS53*W\u001dѦ\u0005up_bCt*vGt";
      v[60] = "|m5v5(zfd=Us+mVv-}*\u001cow$i&-wf>}Fyzv,pwakl8\u0010#l{~5!;}ajU)* d>,(* 5\u0007";
      v[61] = "@\u000b7<;jNR+|QԚ~R81?\"\u0007S81n\u001b";
      v[62] = "\u001f~{\\AyOw<\u0001.iL*]CIxM<yH.=\u0018\"zR_b\u001e:l9\u001e:Zxh]\u0015p\u0010\u007f\u0005\u0000S8Cve\t\u0017a\\F";
      v[63] = "+}I\u0010\u0004o*eF\u0004n>\u001b \u0013\u001f\u0011yj\u007f\u0015\u0007\u0007\u0012&%O\u0004\u0005cy#W\u0012n";
      v[64] = "JR)Y\u001flO\u0007=X/a@\u0014\rLFj@h1^\u0011rP\u0018(\u001bW5-";
      v[65] = "u9u\u0011R\u000b!!*\u000bo\u0016v,8\u0017(\u0006\u001fq)F\u0001Qfp)FPhu9u\u0011R\u000b!!*\u000bo";
      v[66] = "`L>=\u007f\u007ffGov\u001f\"=@z!E*>Ph7r+ZTz&x96\u0006g&/G3Fk+a+a[k|\u001f\"*Lx,.:;VlL&:b^1,/~;A\u0001";
      v[67] = "\u0013#=\\';C*z\u0001H+@w\u001bC/:Aa?HH\u007f\u0014\u007f<R9 \u0012g*9uzHd(H*|PrC\u00005zO+#\tq#P\u001b";
      v[68] = "?2 W!:`48AJ7eN#W'1Ic?EJv:n;C;)<v-(";
      v[69] = "HHoYk\u0000MK,\u0002\u0001\u0011JI\u001c\u0001g\u0002}X4\nl\u0004JOR\u0005c\u0014AG(\u0005?\fI5";
      v[70] = "\u0019bBV{\u001e\u0012i\u0018D\u0010\u0003X@\u0004Hv%I`\u0012Dlb\u001anCA)\u001b\u001bnC\u0010\u0010";
      v[71] = "{w\u0001Y3;p|[KX(,ku[\u001a<&quZ\".0\u0017VJh?:)N\u0019c A";
      v[72] = "\u00044Cl-[\u0007u\u001dj\u001cD\u00044\"\u0010uD\u0003/\r|'Y\u0003xs)a\u0007\nx\u0013 %^\u0015H";
      v[73] = "\u0007*&<[\u0019\rhqg>\u0003\u0019[|n[\u000f\u0004jXd@\u000f\u0018{t\u0003XZ]oc3E\u0000\u000e\u0016qxT\u0005\u001cz#eTRb\u007fciY\u001c\u000e-~i\u000eb[z$m\u0007\u001bZz$<>";
      v[74] = "V|\u0000\u0012^|S\u007fCI4mT}bLRn^~}DRn]lG-Q>\u0007>XV[|Pe=";
      v[75] = "[\u0014H(\u0012\u001aUMThx\u0007\b\u000fFc\u0019\u0002\u0001\u0015YtxQ\u0005IRr\u0004Z\u000e\u0013@\u0019A\u0007Y\u001a\u0012`@\u0007YK+";
      v[76] = "jS?h[}i\u0012anjvjS_\u0014\u0003bmHqxQ\u007fm\u001f\u000f";
      v[77] = "\u001eUcwly\u0003\u000f0\u000eͯI\u0011\u00166ii%C\u000b6>";
      v[78] = "i6\b|\u0013\u001060\u0010jx\u000f3t\tj\u0004ai6\b|\u0013\u001060\u0010jx\u001872\u0010a\u0004Z8`U\u0003EY0q\u0007r\u001a_(gl";
      v[79] = ".(6UV03re,Mm)\u007fiP-i3znRA;.z9";
      v[80] = "L\u0003EyN!B\tX:\"3RZWJX6PSInx2COAcM;E3\u0014bL6\u0012Q\u0014yM>(ZSoE!D\bNo\u0012_AHBb\\3\u0013UB5\"6SYO{NdNY\u0018\u0005K$BTVi\u00199B\u0003(<_gK\u0003H5\u001b>T3";
      v[81] = "\u0013f\u0016K\u0013M\u000e<E2ɴ}HfMM\u0003\f\u0017`U[";
      v[82] = "}<YPh\f`f\n)џ<\"hZG*E#hZ\u0016";
      v[83] = "ME\u0016Ci'P\u001fE:izQ\u001c@^seF}\u0013Z/n@\u0001\u0018Qu|+";
      v[84] = "\u0014\u001au;\u001b]\u001aCi{qWG\u0000wc\u0015MX\u0017\u00160\u0011\u0011S\u0011j;\u001aKAz";
      v[85] = "l\u0013~6wUj\u0018/}\u0017\u00117\t\"G.\u0010n\u0001q''T7\u001eA";
      v[86] = ";\u0005F!\u0015T0\u000e\u001c3~Gl\u00192#2O|\u000f\u001f5~Az\u000f\u001c&\u0012\u0013g\u000fKX";
      v[87] = "Wm+I\u001f}\\fq[tn\u0000q_K/}\u0017lp_t<Uii[\u0005cSq\u007f0";
      v[88] = "2\u0004\u001d4yz/^NM\u0558JmP\u001e#;3lP\u001er";
      v[89] = "RHD_\u0002\u001eH\u001cQ\u001er\u001cE\u000fnJ\u000e\u000fI\u0015Z'OKL\f^V\u0010MT\u001a5\u0019\u0012\u0010\u0019\u0019D\u0017K\fYs";
      v[90] = "Qt\n>\n&@e\u0007%2\"Pe\u0018N_zDg\u001f/Ox\u0002~d";
      v[91] = "'p(1w\t:*{Hå9(3}/rUz.}x\fP:\"p6`\u0002'\"'H";
      v[92] = "9;2^M0!h9A6o/<xOJi)QnGX~k3\u007fVUeS";
      v[93] = "%9\u0005u_\u00178cV\fHJ8l@mMC\"sW\f\u001eG~xQp\u0015L$j:5H\u001b-8C4H\u001b|\u0001";
      v[94] = "I\u0017!R)\u0012O\u001cp\u0019IA\u0013\u000fd\u007f8R\u001e\n\u001e\u00186R\u0013\\a_\"L\u0014f'OuDJ\u001f&Ou\u0015s";
      v[95] = "\r\t}\\\u0001_\u0003Pa\u001ckUS\u000ec\t\u0007u^\u0013\u007f\u0004\u000fOA\u0004\u001eT\u0007\u0012]PgU\u0007\u0012\fi'\u0001W@\n\u0010&\u0001W\u00113";
      v[96] = "`_FB[ihLP\u001b&t*}E\u0004ZdQ\tL@H,(\bL@\u0019\u0015";
      v[97] = ":TqHp\u001ceRi^\u001b\u0017j\u0014q^p\u0000\u0007\u000e$\t}\ra\n+Rume]+Q{\u000baRpY\u001bP?\bj\\j\u000f9\u0010|7";
      v[98] = ";\u001d|?\u001fz8\\\"9.e;\u001d\u001cCGe<\u00062/\u0015x<QLzS&5Q,s\u0017\u007f*a";
      v[99] = "\rfDrkU\u001cwIiSW\b|lo#Ka>F>=\u000e\u0018?F>l7";
      v[100] = "26\u0000\u0018a`/lSau=(HV\u0004wPi6[\u001eq!60C\b\u001a";
      v[101] = "_5L-\u000f\u000fBo\u001fT\u000fREC\u0014?\tDTasm\u0018\u0003W4\nl\u0018\u0003\u0006\rJ)L\\\tmCm\u0015C9";
      v[102] = "/\b\rGSU2R^>ǖep\\\u000eP\u0011\u001cq\\\u000e\u0001";
      v[103] = "W|\u0018@+PJ&K9ƕ`T<\\A9\\\u000f ]IPYL|D\t0P\b%[9";
      v[104] = ".kd\\`~317%`#4\u0013:Iw#.SbI' q*cI'qHj&\u001dx~(cbDgN";
      v[105] = "5.{\u0007uJ(t(~ʡz6n?\u0006gFmr>\u000e\u000e";
      v[106] = "D\u001cQ]pfYF\u0002$j-n^\u0007Kd7DKn\u001dgjL\u001d\u0017\u001cgj\u001d$";
      v[107] = "khIW\u0018fv2\u001a.˅Vd+\u001cI\u001d:66\u001c\u001e";
      v[108] = "}/?Vv\u001fq%\"\u0015\t]x(#DtB~H!Ae\u0019a'~\u0016{^\u0013q3\u0010j\u0016sxwIu&";
      v[109] = "9'\u001a\u0004\tO$}I}\u001d\u0012#EH\u001b\u001e\u0012%r_}\u0016O2cI\u0003\u0018E/ %";
      v[110] = "Y<rA4X\t55\u001c[N\u000bx\f\u0019cE\u0019o}Fe]\u000f\u00046DfX\rx=O<Jf";
      v[111] = "`^\u0004WjF \u0011\u000f\u0017\fW\u007f\u001d\u0004\u0005\fDc\n\u0005\u0017`\u0016~\nRiu\u0016e\u001b\u000b\u00157N#^b";
      v[112] = "\u001cu<+L\u0004\u0001/oRƅ4\u00136i5IXA+ib";
      v[113] = "T\u0018\u0004.\b\u0005IBWWǊ5\u000eGU>IW\u000e\\T6";
      v[114] = "%ldUw\u0017&-:SF\u001c%l\u0005)/\b\"w*E}\u0015\" T";
      v[115] = "\u0017y\u0001IGNGpF\u0014(WA:\u007f\u0011\u0010SW*\u000eN\u0016KAAF@\u0014Y\u00118G@\u0014\b(";
      v[116] = "q*;24Fz!a _U&6O0\u0015],.k\"9:r&:%fCs&:t_";
      v[117] = "AO<\u00005\u0017ME!CJABT\u0012\u001f,BHW\b\u0017,G@E7~%S\u0012\u0017'\u0000 PQLM";
      v[118] = "F+\u001b`\u0019\u0011[qH\u0019\t!Bp^v\u0010J\u001dqE\"bCCiKk\t\u001cBr\u001f\u0019";
      v[119] = "\f\u007f\f,\u0012]\u0011%_Uǲm\u0003<Y2\u0017\u0001Q!Ye";
      v[120] = "9\r\u000b\u0003\u001dD?\u0006ZH}\u0019d\u0001O\u001f6\u0018b\u0017W\u001f\u0011|j\u0007^\u0015\u0003\u00108\u001a^B}\u0015x\u0016S\f\u0011Ge\u0016\u0004r\u0018\fr\u0005TC\u0000\u001dh\u00114K\u0011@mEMJ\u0011@<|";
      v[121] = "pIS\u0019\bivB\u0002Rh4-E\u0017\u00053:0_\b\f\u0005=JQ\u0017\u0002\u000f/&\u0003\n\u0002XQ#C\u0006\u000f\u0016=q^\u0006Xh81R\u000b\u0016\u0004j,R\\hQ=vVU\u0011P=v\u0007l";
      v[122] = "<\u0014?Yqjl\u001dx\u0004\u001ezo@\u0019FyknV=M\u001e.;H>Woq=P(<tb3G|_ zl]A\u0005c+`\u001c!\f'r\u007f,";
      v[123] = "\t\u000f8\u001c\n>\f\f{G`%\u0001\fh\u007f\u0007\u001c\u0001\n\u0005EX\u007f\u001f\t5X\u0002,fKx\u001b\u0003p\u0006B<B\u001c@";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
      Object var6 = v[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(w[var4]);
            v[var4] = var5;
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
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = w[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               v[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
                  if (var13 != null) {
                     v[var4] = var13;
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
               var12 = f(1440881433141960L, 0L);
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
      Object var5 = v[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = w[var4];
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
               v[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(1440881433141960L, 0L);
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
                     v[var4] = var19;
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
               var23 = f(1440881433141960L, 0L);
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
         if (var8 != 224 && var8 != 242 && var8 != 'e' && var8 != 237) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'J') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 170) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 224) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 242) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'e') {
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

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/window/Window" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
