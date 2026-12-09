package org.rusherhack.client.api.feature.window;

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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_50E836;
import org.rusherhack.client.impl.C_7B66BF;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ResizeableWindow extends PinnableWindow {
   public double maxHeight;
   public double maxWidth;
   private double Ȇ;
   public double minHeight;
   public double minWidth;
   public boolean resizing;
   private double ɻ;
   private static String õ;
   private static final long b = C_D10D50.a(5897450364122319906L, -243700710468325430L, MethodHandles.lookup().lookupClass()).a(138786029689402L);
   private static final String[] m;
   private static final String[] n;
   private static final Map o = new HashMap(13);
   private static final Object[] A = new Object[36];
   private static final String[] C = new String[36];

   public void setMaxHeight(double var1) {
      long var3 = b ^ 83640245382683L;
      long var10002 = 1997390624670815728L;
      this.maxHeight = var1;
   }

   @Override
   public boolean deserialize(JsonElement var1) {
      long var2 = b ^ 47583067449925L;
      long var10000 = 6909537205903244408L;
      Setting[] var4 = Window.ʧ();
      JsonElement var6 = var1;
      ResizeableWindow var8 = this;

      label27: {
         try {
            boolean var10 = var8.deserialize(var6);
            if (var4 != null) {
               return var10;
            }

            if (var10) {
               break label27;
            }
         } catch (class_151 var5) {
            long var10001 = 6910034731152654261L;
            throw b(var5);
         }

         boolean var10002 = true;
         return false;
      }

      long var12 = 6910266146770608400L;
      JsonObject var7 = var1.getAsJsonObject();
      int var11 = 5 >> 2;
      short var13 = 1471;
      long var10003 = 243488512196993412L ^ var2;
      short var10006 = 4577;
      long var10007 = 6895116012827899353L ^ var2;
      var10007 = 6910760885086116528L;
      String var22 = C_7B66BF.Ӿ(" .33?");
      var10007 = 6910358176009289650L;
      JsonElement var10005 = var7.get(var22);
      long var23 = 6909909113125148642L;
      double var21 = var10005.getAsDouble();
      long var24 = 6909797486716882742L;
      super.width = var21;
      long var10004 = 6910839584395870778L;
      String var17 = C_50E836.ˤ("]x\\z]i");
      var10004 = 6910358176009289650L;
      JsonElement var14 = var7.get(var17);
      var10003 = 6909909113125148642L;
      double var15 = var14.getAsDouble();
      var10003 = 6910909096413811556L;
      super.height = var15;
      boolean var16 = true;
      return (boolean)var11;
   }

   public boolean isResizing() {
      long var1 = b ^ 26659276713961L;
      long var10001 = -7328783813982351153L;
      return this.resizing;
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      long var6 = b ^ 15237926241456L;
      int var10003 = 3 >> 2;
      boolean var10005 = true;
      long var10004 = 3536442912775256982L;
      this.resizing = (boolean)var10003;
      super.mouseReleased(var1, var3, var5);
   }

   public void setResizing(boolean var1, double var2, double var4) {
      long var6 = b ^ 1395952173689L;
      long var10006 = -5198573948475851425L;
      this.resizing = var1;
      long var10004 = -5200329756831886521L;
      this.ɻ = var2;
      long var10002 = -5198885462147063622L;
      this.Ȇ = var4;
   }

   public void setMaxWidth(double var1) {
      long var3 = b ^ 61591218076634L;
      long var10002 = -3569085960387549550L;
      this.maxWidth = var1;
   }

   public void setMinHeight(double var1) {
      long var3 = b ^ 62820122556452L;
      long var10002 = -8249460082487863689L;
      this.minHeight = var1;
   }

   public void setMinWidth(double var1) {
      long var3 = b ^ 75804339004482L;
      long var10002 = -7935067512754592227L;
      this.minWidth = var1;
   }

   public ResizeableWindow(String var1, double var2, double var4) {
      long var6 = b ^ 108947179087627L;
      int var10001 = 2 & 5;
      super(var1, var2, var4);
      long var10010 = -3266836219742427820L;
      this.minWidth = 100.0;
      long var10008 = -3266413787200779944L;
      this.minHeight = 50.0;
      long var10006 = -3266987519727617469L;
      this.maxWidth = -1.0;
      long var10004 = -3267353605513487136L;
      this.maxHeight = -1.0;
      boolean var10003 = true;
      long var10002 = -3267195665424558035L;
      this.resizing = (boolean)var10001;
   }

   @Override
   public void mouseMoved(double param1, double param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/feature/window/ResizeableWindow.b J
      // 003: ldc2_w 130361796159265
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w 1335254264954319132
      // 00c: lload 5
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/api/feature/window/Window.ʧ ()[Lorg/rusherhack/core/setting/Setting;
      // 013: astore 7
      // 015: aload 0
      // 016: aload 7
      // 018: ifnonnull 2b3
      // 01b: ldc2_w 1333772871952603143
      // 01e: lload 5
      // 020: pop2
      // 021: pop2
      // 022: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.resizing Z
      // 025: ifeq 2b2
      // 028: goto 039
      // 02b: ldc2_w 1333349356651115217
      // 02e: lload 5
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: dload 3
      // 03a: aload 0
      // 03b: dup_x2
      // 03c: dup_x2
      // 03d: dload 1
      // 03e: aload 0
      // 03f: ldc2_w 1336654805624616479
      // 042: lload 5
      // 044: pop2
      // 045: pop2
      // 046: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.ɻ D
      // 049: dsub
      // 04a: ldc2_w 1333300659209749074
      // 04d: lload 5
      // 04f: pop2
      // 050: pop2
      // 051: putfield org/rusherhack/client/api/feature/window/Window.width D
      // 054: aload 0
      // 055: ldc2_w 1333539253274969570
      // 058: lload 5
      // 05a: pop2
      // 05b: pop2
      // 05c: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.Ȇ D
      // 05f: dsub
      // 060: ldc2_w 1336485949405306368
      // 063: lload 5
      // 065: pop2
      // 066: pop2
      // 067: putfield org/rusherhack/client/api/feature/window/Window.height D
      // 06a: ldc2_w 1334130101427283326
      // 06d: lload 5
      // 06f: pop2
      // 070: pop2
      // 071: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.minWidth D
      // 074: dconst_0
      // 075: dcmpl
      // 076: aload 7
      // 078: ifnonnull 115
      // 07b: goto 08c
      // 07e: ldc2_w 1333349356651115217
      // 081: lload 5
      // 083: pop2
      // 084: pop2
      // 085: checkcast net/minecraft/class_151
      // 088: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08b: athrow
      // 08c: ifle 108
      // 08f: goto 0a0
      // 092: ldc2_w 1333349356651115217
      // 095: lload 5
      // 097: pop2
      // 098: pop2
      // 099: checkcast net/minecraft/class_151
      // 09c: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: ldc2_w 1333300659209749074
      // 0a4: lload 5
      // 0a6: pop2
      // 0a7: pop2
      // 0a8: getfield org/rusherhack/client/api/feature/window/Window.width D
      // 0ab: aload 0
      // 0ac: ldc2_w 1334130101427283326
      // 0af: lload 5
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.minWidth D
      // 0b6: dcmpg
      // 0b7: aload 7
      // 0b9: ifnonnull 115
      // 0bc: goto 0cd
      // 0bf: ldc2_w 1333349356651115217
      // 0c2: lload 5
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast net/minecraft/class_151
      // 0c9: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0cc: athrow
      // 0cd: ifge 108
      // 0d0: goto 0e1
      // 0d3: ldc2_w 1333349356651115217
      // 0d6: lload 5
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast net/minecraft/class_151
      // 0dd: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e0: athrow
      // 0e1: aload 0
      // 0e2: dup
      // 0e3: ldc2_w 1334130101427283326
      // 0e6: lload 5
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.minWidth D
      // 0ed: ldc2_w 1333300659209749074
      // 0f0: lload 5
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: putfield org/rusherhack/client/api/feature/window/Window.width D
      // 0f7: goto 108
      // 0fa: ldc2_w 1333349356651115217
      // 0fd: lload 5
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast net/minecraft/class_151
      // 104: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 107: athrow
      // 108: aload 0
      // 109: ldc2_w 1333426616877992306
      // 10c: lload 5
      // 10e: pop2
      // 10f: pop2
      // 110: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.minHeight D
      // 113: dconst_0
      // 114: dcmpl
      // 115: aload 7
      // 117: ifnonnull 1a3
      // 11a: ifle 196
      // 11d: goto 12e
      // 120: ldc2_w 1333349356651115217
      // 123: lload 5
      // 125: pop2
      // 126: pop2
      // 127: checkcast net/minecraft/class_151
      // 12a: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12d: athrow
      // 12e: aload 0
      // 12f: ldc2_w 1336485949405306368
      // 132: lload 5
      // 134: pop2
      // 135: pop2
      // 136: getfield org/rusherhack/client/api/feature/window/Window.height D
      // 139: aload 0
      // 13a: ldc2_w 1333426616877992306
      // 13d: lload 5
      // 13f: pop2
      // 140: pop2
      // 141: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.minHeight D
      // 144: dcmpg
      // 145: aload 7
      // 147: ifnonnull 1a3
      // 14a: goto 15b
      // 14d: ldc2_w 1333349356651115217
      // 150: lload 5
      // 152: pop2
      // 153: pop2
      // 154: checkcast net/minecraft/class_151
      // 157: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15a: athrow
      // 15b: ifge 196
      // 15e: goto 16f
      // 161: ldc2_w 1333349356651115217
      // 164: lload 5
      // 166: pop2
      // 167: pop2
      // 168: checkcast net/minecraft/class_151
      // 16b: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 16e: athrow
      // 16f: aload 0
      // 170: dup
      // 171: ldc2_w 1333426616877992306
      // 174: lload 5
      // 176: pop2
      // 177: pop2
      // 178: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.minHeight D
      // 17b: ldc2_w 1336485949405306368
      // 17e: lload 5
      // 180: pop2
      // 181: pop2
      // 182: putfield org/rusherhack/client/api/feature/window/Window.height D
      // 185: goto 196
      // 188: ldc2_w 1333349356651115217
      // 18b: lload 5
      // 18d: pop2
      // 18e: pop2
      // 18f: checkcast net/minecraft/class_151
      // 192: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 195: athrow
      // 196: aload 0
      // 197: ldc2_w 1333982134446455401
      // 19a: lload 5
      // 19c: pop2
      // 19d: pop2
      // 19e: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.maxWidth D
      // 1a1: dconst_0
      // 1a2: dcmpl
      // 1a3: aload 7
      // 1a5: ifnonnull 247
      // 1a8: ifle 224
      // 1ab: goto 1bc
      // 1ae: ldc2_w 1333349356651115217
      // 1b1: lload 5
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: checkcast net/minecraft/class_151
      // 1b8: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1bb: athrow
      // 1bc: aload 0
      // 1bd: ldc2_w 1333300659209749074
      // 1c0: lload 5
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: getfield org/rusherhack/client/api/feature/window/Window.width D
      // 1c7: aload 0
      // 1c8: ldc2_w 1333982134446455401
      // 1cb: lload 5
      // 1cd: pop2
      // 1ce: pop2
      // 1cf: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.maxWidth D
      // 1d2: dcmpl
      // 1d3: aload 7
      // 1d5: ifnonnull 247
      // 1d8: goto 1e9
      // 1db: ldc2_w 1333349356651115217
      // 1de: lload 5
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: checkcast net/minecraft/class_151
      // 1e5: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1e8: athrow
      // 1e9: ifle 224
      // 1ec: goto 1fd
      // 1ef: ldc2_w 1333349356651115217
      // 1f2: lload 5
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: checkcast net/minecraft/class_151
      // 1f9: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fc: athrow
      // 1fd: aload 0
      // 1fe: dup
      // 1ff: ldc2_w 1333982134446455401
      // 202: lload 5
      // 204: pop2
      // 205: pop2
      // 206: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.maxWidth D
      // 209: ldc2_w 1333300659209749074
      // 20c: lload 5
      // 20e: pop2
      // 20f: pop2
      // 210: putfield org/rusherhack/client/api/feature/window/Window.width D
      // 213: goto 224
      // 216: ldc2_w 1333349356651115217
      // 219: lload 5
      // 21b: pop2
      // 21c: pop2
      // 21d: checkcast net/minecraft/class_151
      // 220: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 223: athrow
      // 224: aload 0
      // 225: aload 7
      // 227: ifnonnull 2b3
      // 22a: ldc2_w 1333648999640669386
      // 22d: lload 5
      // 22f: pop2
      // 230: pop2
      // 231: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.maxHeight D
      // 234: dconst_0
      // 235: dcmpl
      // 236: goto 247
      // 239: ldc2_w 1333349356651115217
      // 23c: lload 5
      // 23e: pop2
      // 23f: pop2
      // 240: checkcast net/minecraft/class_151
      // 243: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 246: athrow
      // 247: ifle 2b2
      // 24a: aload 0
      // 24b: aload 7
      // 24d: ifnonnull 2b3
      // 250: goto 261
      // 253: ldc2_w 1333349356651115217
      // 256: lload 5
      // 258: pop2
      // 259: pop2
      // 25a: checkcast net/minecraft/class_151
      // 25d: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 260: athrow
      // 261: ldc2_w 1336485949405306368
      // 264: lload 5
      // 266: pop2
      // 267: pop2
      // 268: getfield org/rusherhack/client/api/feature/window/Window.height D
      // 26b: aload 0
      // 26c: ldc2_w 1333648999640669386
      // 26f: lload 5
      // 271: pop2
      // 272: pop2
      // 273: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.maxHeight D
      // 276: dcmpl
      // 277: ifle 2b2
      // 27a: goto 28b
      // 27d: ldc2_w 1333349356651115217
      // 280: lload 5
      // 282: pop2
      // 283: pop2
      // 284: checkcast net/minecraft/class_151
      // 287: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 28a: athrow
      // 28b: aload 0
      // 28c: dup
      // 28d: ldc2_w 1333648999640669386
      // 290: lload 5
      // 292: pop2
      // 293: pop2
      // 294: getfield org/rusherhack/client/api/feature/window/ResizeableWindow.maxHeight D
      // 297: ldc2_w 1336485949405306368
      // 29a: lload 5
      // 29c: pop2
      // 29d: pop2
      // 29e: putfield org/rusherhack/client/api/feature/window/Window.height D
      // 2a1: goto 2b2
      // 2a4: ldc2_w 1333349356651115217
      // 2a7: lload 5
      // 2a9: pop2
      // 2aa: pop2
      // 2ab: checkcast net/minecraft/class_151
      // 2ae: invokestatic org/rusherhack/client/api/feature/window/ResizeableWindow.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2b1: athrow
      // 2b2: aload 0
      // 2b3: dload 1
      // 2b4: dload 3
      // 2b5: invokespecial org/rusherhack/client/api/feature/window/PinnableWindow.mouseMoved (DD)V
      // 2b8: return
   }

   @Override
   public JsonElement serialize() {
      long var1 = b ^ 82521153790250L;
      JsonObject var4 = n<"F">(super.serialize(), -7743567677466039681L, var1);
      short var10000 = 4092;
      long var10001 = 8585581951411265706L ^ var1;
      short var10004 = 22763;
      long var10005 = 3547713427601389502L ^ var1;
      n<"F">(
         var4,
         n<"ñ">(" .33?", -7743776682344771105L, var1),
         n<"ñ">(n<"ú">(this, -7742839498307910567L, var1), -7743000155171824192L, var1),
         -7743077959993163215L,
         var1
      );
      n<"F">(
         var4,
         n<"ñ">("]x\\z]i", -7744120192161805995L, var1),
         n<"ñ">(n<"ú">(this, -7744190803691890677L, var1), -7743000155171824192L, var1),
         -7743077959993163215L,
         var1
      );
      return var4;
   }

   public ResizeableWindow(String var1, double var2, double var4, double var6, double var8) {
      long var10 = b ^ 84230735546648L;
      int var10001 = 2 & 5;
      super(var1, var2, var4, var6, var8);
      long var10010 = 4376076385373227847L;
      this.minWidth = 100.0;
      long var10008 = 4375372907351598923L;
      this.minHeight = 50.0;
      long var10006 = 4375945939697456208L;
      this.maxWidth = -1.0;
      long var10004 = 4376136241062359795L;
      this.maxHeight = -1.0;
      boolean var10003 = true;
      long var10002 = 4376295246306653758L;
      this.resizing = (boolean)var10001;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      return super.mouseClicked(var1, var3, var5);
   }

   public static void վ(String var0) {
      õ = var0;
   }

   public static String ǩ() {
      return õ;
   }

   static {
      long var9 = b ^ 126665735342474L;
      i();
      long var10001 = 8946310263066736614L;
      վ((String)null);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "\u009f\u001eoþü{=w©´y\u0092\u000eR\u0001\u0084\u0010²R¤N¦Õ\rÅC\u0006ØQ;C\u0011Ó";
      int var6 = "\u009f\u001eoþü{=w©´y\u0092\u000eR\u0001\u0084\u0010²R¤N¦Õ\rÅC\u0006ØQ;C\u0011Ó".length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var15 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = e(var8).intern();
            switch (var15) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     m = var7;
                     n = new String[4];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "OFAg\u009c\u0098·È¡\u001d\u0013â\u0081\u008fñ\u001f\u0010\u0084\u0018+\n?ÓX\r\u0016±(\u0007\u0016|\u0096X";
                  var6 = "OFAg\u009c\u0098·È¡\u001d\u0013â\u0081\u008fñ\u001f\u0010\u0084\u0018+\n?ÓX\r\u0016±(\u0007\u0016|\u0096X".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var15 = 0;
         }
      }
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }

   private static String e(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15320;
      if (n[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])o.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/feature/window/ResizeableWindow", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = m[var5].getBytes("ISO-8859-1");
         n[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return n[var5];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/window/ResizeableWindow" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int G(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (C[var4] != null) {
         return var4;
      } else {
         Object var5 = A[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 3;
               case 1 -> 19;
               case 2 -> 6;
               case 3 -> 8;
               case 4 -> 32;
               case 5 -> 35;
               case 6 -> 52;
               case 7 -> 61;
               case 8 -> 10;
               case 9 -> 33;
               case 10 -> 27;
               case 11 -> 30;
               case 12 -> 2;
               case 13 -> 14;
               case 14 -> 56;
               case 15 -> 9;
               case 16 -> 1;
               case 17 -> 44;
               case 18 -> 39;
               case 19 -> 38;
               case 20 -> 51;
               case 21 -> 63;
               case 22 -> 49;
               case 23 -> 23;
               case 24 -> 26;
               case 25 -> 29;
               case 26 -> 28;
               case 27 -> 60;
               case 28 -> 16;
               case 29 -> 31;
               case 30 -> 54;
               case 31 -> 48;
               case 32 -> 62;
               case 33 -> 13;
               case 34 -> 5;
               case 35 -> 36;
               case 36 -> 0;
               case 37 -> 12;
               case 38 -> 59;
               case 39 -> 37;
               case 40 -> 21;
               case 41 -> 25;
               case 42 -> 41;
               case 43 -> 22;
               case 44 -> 11;
               case 45 -> 42;
               case 46 -> 57;
               case 47 -> 15;
               case 48 -> 55;
               case 49 -> 46;
               case 50 -> 40;
               case 51 -> 7;
               case 52 -> 58;
               case 53 -> 4;
               case 54 -> 45;
               case 55 -> 17;
               case 56 -> 43;
               case 57 -> 18;
               case 58 -> 24;
               case 59 -> 53;
               case 60 -> 20;
               case 61 -> 34;
               case 62 -> 50;
               default -> 47;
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

            C[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void i() {
      A[0] = "j\u000b[4^\u0019f\u0003Z\u007f\u0017\u0011z\u000bX4s\u0005f\nyxS\u0013j\u0010";
      A[1] = "{F\n\u0002\n%pI\u001bMw=cN\u0012\u0004";
      A[2] = "tP5FQ\u0018\u007f_$\t1\u0001sS&U";
      A[3] = void.class;
      C[3] = "java/lang/Void";
      A[4] = "\u000e\u000f6q9}\u0005\u0000'>S~\u0011\f,u";
      A[5] = double.class;
      C[5] = "java/lang/Double";
      A[6] = "2v\u0014y\u0013\u0014.l\u0016%\t\u0000>o]4\r\b8j\u0007y\u0000\u00114*\u00152\u0000\u0015(v\u0016y\u0016\b3`\u001c O64j\u00178\u0016";
      A[7] = "?nROu\u00063fS\u0004<\u000e/nQOX\u001a3oz\rw\u00049oK";
      A[8] = "B\f~!6\\^\u0016|},HN\u00157l(@H\u0010m!-D]\u00127Î";
      A[9] = "\u0015uj\u0003K7\toh_Q#\u0019l#NU+\u001fiy\u0003Ͻ";
      A[10] = "iF&\\H&u\\$\u0000R2e_o\u0011V:cZ5\\[#o\u001a'\u0017['sF$\\M:hP.\u0005\u0014\u0001cG(\b_2dX$%S=b[6";
      A[11] = boolean.class;
      C[11] = "java/lang/Boolean";
      A[12] = "G!\u001e/>}n\u0018\u00025<!t\f\u00126w0s\u001f\u0014s*6h\u0019\u00183>}O\b\u0005)0={V";
      A[13] = "ZG\u0012|h\u007fZG\u0005 dp@\f\u0005>deG}Wg4";
      A[14] = "8\u001c%1[k3\u00134~:e8\u00180$";
      A[15] = "3\t\u001cvKE2\u0018\u000bj-ˑ\u000fC\tt\u0012\u001c~\u001e\u0001w\u0012~";
      A[16] = "\\\u00103VM\f\u000f\u0016j5K_]*+RZ^K\u000e 5YI\b\u001ci\\\u001f]\rrh[P\u000fMHmU\u001cK1H;\n\u001aXWB!\rE3";
      A[17] = "`|W(\bu4h\f'ih3i\u0010{.xZ6\u0016(\u0019z+m\u0013}\u000b\u0016`|W(\bu4h\f'i";
      A[18] = "\u0006t\u0019(00D>\u0012uZ#V9\"l\u0016+F/\u000fzZw@{\u001b{+,E.\t\u0017";
      A[19] = "\u001a$8\u0000aw\u001b5/\u001c\u00073G2>\r\u0007w]`2\u0001v,X5 ";
      A[20] = "\u0001pT_D7^r\u0002P61?3\u0002^\n9E~\u001fI\u000e[\u000ed\t\u000fT!Cy\u001e\u000b6";
      A[21] = "\ne5o{$Ugc`\t-UqEnh'Tk\u00058rvD{tcw#V";
      A[22] = "M9\u00031s%\u0012;U>\u0001ɇspHcq%\u0002+M6c";
      A[23] = "nW<:E\u000f1Uj57\u0018=_m?S\u0002\"H\fk\u0006\u0011oOp)L\u001a2%";
      A[24] = "\u0016\u0019Lfh I\u001b\u001ai\u001a)A\u001b<g{#H\u0017|1arX\u0007\rjd'J";
      A[25] = "DS_\u0002\u0004-\u0006\u0019T_n>\u0014\u001edF,*\u001e\u0004jW\f<\u0012\u001e-P\f3\u001a\r\u0012\u0003\njy";
      A[26] = ":\u00012\u007fp\u001ce\u0003dp\u0002\ni\bcac\u0016ks=om\u000e?\u001aghp\u001c";
      A[27] = "\u000f0>mO\r\\6g\u000eO_\u001eR't\u0019\\Z;a`\u001c2_c.1JN\u001d)%l ";
      A[28] = "@bpN0P\u001f`&ABP\u0013k-X#U\u001aq2OB\u0001Ob\u007fH>C\u0005i\"\"}@\u0011n{K'G\f|@";
      A[29] = "\u000fg`c;9Pe6lI0Xe\u000fn%)Q\u0015ktw%]d0q\"7";
      A[30] = "%q/,?y{az Gӫ\u0018q?v)%q7+sGfb3+w. v6E";
      A[31] = "tU\u001c\\G,+WJS5%+AsQY<*'\u0017K\u000b0&VLN^\"";
      A[32] = "I.v\"\u0018RH?a>~\t\u00185c/\u0002iN/2?\u0012\u0018\u0015*g-";
      A[33] = "LBT3K/NBKft˿rV\\n\u001a+\u001b\u0010Hkth\b\u0014Ho\u001d.\u001c\u0011&";
      A[34] = "\u0000@g*&j_B1%Tհ>I-\u007f:>W\u000f9zT<T\ro-26N\n0F";
      A[35] = "hocSOc7m5\\=ɼV&(\u0001Mc'}-T_";
   }

   private static Class H(long var0, long var2) {
      Class var5 = null;
      int var4 = G(var0, var2);
      Object var6 = A[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(C[var4]);
            A[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field q(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field r(Class var0, String var1, Class var2) {
      Field var3 = q(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = r(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field I(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = C[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = H(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = q(var12, var10, var11);
            if (var13 != null) {
               A[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = r(var14[var15], var10, var11);
                  if (var13 != null) {
                     A[var4] = var13;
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
               var12 = H(1023890895226140L, 0L);
            }
         }
      }
   }

   private static Method q(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method r(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = q(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = r(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method J(long var0, long var2) {
      int var4 = G(var0, var2);
      Object var5 = A[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = C[var4];
         int var7 = var6.indexOf(8);
         Class var8 = H(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = H(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = q(var23, var10, var15, var13, var14);
            if (var26 != null) {
               A[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = H(1023890895226140L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = r(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     A[var4] = var19;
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
               var23 = H(1023890895226140L, 0L);
            }
         }
      }
   }

   private static MethodHandle i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 250 && var8 != 'X' && var8 != 216 && var8 != 181) {
            var11 = J(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'F') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 241) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = I(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 250) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'X') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 216) {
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

   private static Object i(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = i(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite n(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("i".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/feature/window/ResizeableWindow" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
