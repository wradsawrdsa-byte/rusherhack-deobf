package org.rusherhack.client.api.ui.theme;

import com.google.gson.JsonElement;
import java.awt.Color;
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
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public interface ITheme extends IFeatureConfigurable, JsonSerializable {
   long a = C_D10D50.a(-6950991331671553948L, -4815858986945365389L, MethodHandles.lookup().lookupClass()).a(275556008652926L);
   String[] d;
   String[] e;
   Map f = new HashMap(13);
   Object[] q = new Object[62];
   String[] r = new String[62];

   default boolean deserialize(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/theme/ITheme.a J
      // 003: ldc2_w 27146621226011
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1786690853723512148
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/api/ui/theme/ThemeBase.ϝ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -1783907352827134341
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 021: aload 4
      // 023: ifnull 07f
      // 026: ifeq 06b
      // 029: goto 039
      // 02c: ldc2_w -1784200516911009982
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 0
      // 03a: aload 4
      // 03c: ifnull 081
      // 03f: goto 04f
      // 042: ldc2_w -1784200516911009982
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: checkcast net/minecraft/class_151
      // 04b: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04e: athrow
      // 04f: ldc2_w -1784170712475643331
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual com/google/gson/JsonElement.isJsonNull ()Z
      // 058: ifeq 080
      // 05b: goto 06b
      // 05e: ldc2_w -1784200516911009982
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: bipush 0
      // 06c: bipush 1
      // 06d: dup
      // 06e: pop2
      // 06f: goto 07f
      // 072: ldc2_w -1784200516911009982
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: ireturn
      // 080: aload 0
      // 081: ldc2_w -1784856191428459896
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 08a: dup
      // 08b: astore 0
      // 08c: sipush 29804
      // 08f: ldc2_w 936410322469180412
      // 092: lload 2
      // 093: lxor
      // 094: pop2
      // 095: pop
      // 096: ldc "czdkyqwl"
      // 098: ldc2_w -1785317632841023097
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast java/lang/String
      // 0a1: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 0a4: aload 4
      // 0a6: ifnull 0f1
      // 0a9: ldc2_w -1784511621444688444
      // 0ac: lload 2
      // 0ad: pop2
      // 0ae: pop2
      // 0af: checkcast java/lang/String
      // 0b2: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0b5: ifeq 1e6
      // 0b8: goto 0c8
      // 0bb: ldc2_w -1784200516911009982
      // 0be: lload 2
      // 0bf: pop2
      // 0c0: pop2
      // 0c1: checkcast net/minecraft/class_151
      // 0c4: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c7: athrow
      // 0c8: aload 0
      // 0c9: sipush 14917
      // 0cc: ldc2_w 2265641738455522770
      // 0cf: lload 2
      // 0d0: lxor
      // 0d1: pop2
      // 0d2: pop
      // 0d3: ldc "GL@]]GSZ"
      // 0d5: ldc2_w -1786259290921251603
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: checkcast java/lang/String
      // 0de: pop
      // 0df: ldc "settings"
      // 0e1: goto 0f1
      // 0e4: ldc2_w -1784200516911009982
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: ldc2_w -1783792578325753507
      // 0f4: lload 2
      // 0f5: pop2
      // 0f6: pop2
      // 0f7: checkcast java/lang/String
      // 0fa: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0fd: ldc2_w -1783643141427141409
      // 100: lload 2
      // 101: pop2
      // 102: pop2
      // 103: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 106: ldc2_w -1784968898482200993
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 10f: astore 5
      // 111: aload 5
      // 113: ldc2_w -1785511473564987228
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 11e: ifeq 1e6
      // 121: aload 5
      // 123: ldc2_w -1784977456356842646
      // 126: lload 2
      // 127: pop2
      // 128: pop2
      // 129: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 12e: checkcast com/google/gson/JsonElement
      // 131: dup
      // 132: astore 6
      // 134: aload 4
      // 136: ifnull 169
      // 139: ldc2_w -1783907352827134341
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 142: ifne 167
      // 145: goto 155
      // 148: ldc2_w -1784200516911009982
      // 14b: lload 2
      // 14c: pop2
      // 14d: pop2
      // 14e: checkcast net/minecraft/class_151
      // 151: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 154: athrow
      // 155: aload 5
      // 157: goto 113
      // 15a: ldc2_w -1784200516911009982
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast net/minecraft/class_151
      // 163: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 166: athrow
      // 167: aload 6
      // 169: ldc2_w -1784856191428459896
      // 16c: lload 2
      // 16d: pop2
      // 16e: pop2
      // 16f: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 172: dup
      // 173: astore 7
      // 175: sipush 1283
      // 178: ldc2_w 2483187115364098719
      // 17b: lload 2
      // 17c: lxor
      // 17d: pop2
      // 17e: pop
      // 17f: ldc "~~}z"
      // 181: ldc2_w -1785317632841023097
      // 184: lload 2
      // 185: pop2
      // 186: pop2
      // 187: checkcast java/lang/String
      // 18a: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 18d: ldc2_w -1783792578325753507
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: checkcast java/lang/String
      // 196: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 199: ldc2_w -1786498524017946776
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 1a2: astore 8
      // 1a4: aload 1
      // 1a5: aload 8
      // 1a7: ldc2_w -1785077561635134510
      // 1aa: lload 2
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: checkcast java/lang/String
      // 1b0: invokeinterface org/rusherhack/core/feature/IFeatureConfigurable.getSetting (Ljava/lang/String;)Lorg/rusherhack/core/setting/Setting; 2
      // 1b5: dup
      // 1b6: astore 8
      // 1b8: aload 4
      // 1ba: ifnull 1d2
      // 1bd: ifnull 111
      // 1c0: goto 1d0
      // 1c3: ldc2_w -1784200516911009982
      // 1c6: lload 2
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: checkcast net/minecraft/class_151
      // 1cc: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cf: athrow
      // 1d0: aload 8
      // 1d2: aload 6
      // 1d4: ldc2_w -1784401163144216036
      // 1d7: lload 2
      // 1d8: pop2
      // 1d9: pop2
      // 1da: checkcast com/google/gson/JsonElement
      // 1dd: invokevirtual org/rusherhack/core/setting/Setting.deserialize (Lcom/google/gson/JsonElement;)Z
      // 1e0: pop
      // 1e1: aload 4
      // 1e3: ifnonnull 111
      // 1e6: aload 1
      // 1e7: ldc2_w -1785190239577850336
      // 1ea: lload 2
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: invokeinterface org/rusherhack/client/api/ui/theme/ITheme.getClickGuiHandler ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase; 1
      // 1f2: astore 5
      // 1f4: aload 0
      // 1f5: sipush 10407
      // 1f8: ldc2_w 102742615231663921
      // 1fb: lload 2
      // 1fc: lxor
      // 1fd: pop2
      // 1fe: pop
      // 1ff: ldc "WE]J_NA@"
      // 201: ldc2_w -1786259290921251603
      // 204: lload 2
      // 205: pop2
      // 206: pop2
      // 207: checkcast java/lang/String
      // 20a: pop
      // 20b: ldc "clickgui"
      // 20d: ldc2_w -1784511621444688444
      // 210: lload 2
      // 211: pop2
      // 212: pop2
      // 213: checkcast java/lang/String
      // 216: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 219: ifeq 27a
      // 21c: aload 5
      // 21e: aload 4
      // 220: ifnull 248
      // 223: goto 233
      // 226: ldc2_w -1784200516911009982
      // 229: lload 2
      // 22a: pop2
      // 22b: pop2
      // 22c: checkcast net/minecraft/class_151
      // 22f: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 232: athrow
      // 233: ifnull 27a
      // 236: goto 246
      // 239: ldc2_w -1784200516911009982
      // 23c: lload 2
      // 23d: pop2
      // 23e: pop2
      // 23f: checkcast net/minecraft/class_151
      // 242: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 245: athrow
      // 246: aload 5
      // 248: aload 0
      // 249: sipush 9508
      // 24c: ldc2_w 23182815467209397
      // 24f: lload 2
      // 250: lxor
      // 251: pop2
      // 252: pop
      // 253: ldc "ssy|{xev"
      // 255: ldc2_w -1785317632841023097
      // 258: lload 2
      // 259: pop2
      // 25a: pop2
      // 25b: checkcast java/lang/String
      // 25e: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 261: ldc2_w -1783792578325753507
      // 264: lload 2
      // 265: pop2
      // 266: pop2
      // 267: checkcast java/lang/String
      // 26a: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 26d: ldc2_w -1786547322908398973
      // 270: lload 2
      // 271: pop2
      // 272: pop2
      // 273: checkcast com/google/gson/JsonElement
      // 276: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.deserialize (Lcom/google/gson/JsonElement;)Z
      // 279: pop
      // 27a: aload 1
      // 27b: ldc2_w -1783746807853512455
      // 27e: lload 2
      // 27f: pop2
      // 280: pop2
      // 281: invokeinterface org/rusherhack/client/api/ui/theme/ITheme.getHudHandler ()Lorg/rusherhack/client/api/ui/hud/HudHandlerBase; 1
      // 286: dup
      // 287: astore 6
      // 289: aload 4
      // 28b: ifnull 2a3
      // 28e: ifnull 2af
      // 291: goto 2a1
      // 294: ldc2_w -1784200516911009982
      // 297: lload 2
      // 298: pop2
      // 299: pop2
      // 29a: checkcast net/minecraft/class_151
      // 29d: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a0: athrow
      // 2a1: aload 6
      // 2a3: ldc2_w -1786323517498761170
      // 2a6: lload 2
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: invokevirtual org/rusherhack/client/api/ui/hud/HudHandlerBase.getHudManagerPanel ()Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase;
      // 2ac: goto 2b0
      // 2af: aconst_null
      // 2b0: astore 7
      // 2b2: aload 0
      // 2b3: sipush 16457
      // 2b6: ldc2_w 3601095367931258842
      // 2b9: lload 2
      // 2ba: lxor
      // 2bb: pop2
      // 2bc: pop
      // 2bd: ldc "\\\\PdUGUNQ["
      // 2bf: ldc2_w -1786259290921251603
      // 2c2: lload 2
      // 2c3: pop2
      // 2c4: pop2
      // 2c5: checkcast java/lang/String
      // 2c8: pop
      // 2c9: ldc "hudManager"
      // 2cb: ldc2_w -1784511621444688444
      // 2ce: lload 2
      // 2cf: pop2
      // 2d0: pop2
      // 2d1: checkcast java/lang/String
      // 2d4: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 2d7: aload 4
      // 2d9: ifnull 351
      // 2dc: ifeq 34d
      // 2df: goto 2ef
      // 2e2: ldc2_w -1784200516911009982
      // 2e5: lload 2
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: checkcast net/minecraft/class_151
      // 2eb: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2ee: athrow
      // 2ef: aload 7
      // 2f1: aload 4
      // 2f3: ifnull 31b
      // 2f6: goto 306
      // 2f9: ldc2_w -1784200516911009982
      // 2fc: lload 2
      // 2fd: pop2
      // 2fe: pop2
      // 2ff: checkcast net/minecraft/class_151
      // 302: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 305: athrow
      // 306: ifnull 34d
      // 309: goto 319
      // 30c: ldc2_w -1784200516911009982
      // 30f: lload 2
      // 310: pop2
      // 311: pop2
      // 312: checkcast net/minecraft/class_151
      // 315: invokestatic org/rusherhack/client/api/ui/theme/ITheme.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 318: athrow
      // 319: aload 7
      // 31b: aload 0
      // 31c: sipush 5649
      // 31f: ldc2_w 4454727824510202245
      // 322: lload 2
      // 323: lxor
      // 324: pop2
      // 325: pop
      // 326: ldc "xjtRqqqxum"
      // 328: ldc2_w -1785317632841023097
      // 32b: lload 2
      // 32c: pop2
      // 32d: pop2
      // 32e: checkcast java/lang/String
      // 331: invokestatic org/rusherhack/client/impl/render/C_B3684F.ȭ (Ljava/lang/String;)Ljava/lang/String;
      // 334: ldc2_w -1783792578325753507
      // 337: lload 2
      // 338: pop2
      // 339: pop2
      // 33a: checkcast java/lang/String
      // 33d: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 340: ldc2_w -1786547322908398973
      // 343: lload 2
      // 344: pop2
      // 345: pop2
      // 346: checkcast com/google/gson/JsonElement
      // 349: invokevirtual org/rusherhack/client/api/ui/ElementHandlerBase.deserialize (Lcom/google/gson/JsonElement;)Z
      // 34c: pop
      // 34d: bipush 1
      // 34e: dup
      // 34f: dup
      // 350: pop2
      // 351: ireturn
   }

   @Nullable
   default WindowHandlerBase getWindowHandler() {
      return null;
   }

   default JsonElement serialize() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/ui/theme/ITheme.a J
      // 003: ldc2_w 91579889946757
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -312386816027722190
      // 00b: lload 1
      // 00c: invokedynamic L (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 3
      // 012: aload 0
      // 013: astore 5
      // 015: new com/google/gson/JsonObject
      // 018: dup
      // 019: invokespecial com/google/gson/JsonObject.<init> ()V
      // 01c: dup
      // 01d: astore 7
      // 01f: sipush 18268
      // 022: ldc2_w 6308742950926646359
      // 025: lload 1
      // 026: lxor
      // 027: pop2
      // 028: pop
      // 029: ldc "~~}z"
      // 02b: ldc2_w -313267456875619047
      // 02e: lload 1
      // 02f: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 034: aload 5
      // 036: dup_x2
      // 037: ldc2_w -313086126814533328
      // 03a: lload 1
      // 03b: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 040: ldc2_w -315164164823783467
      // 043: lload 1
      // 044: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: aload 3
      // 04a: ifnull 0f5
      // 04d: ldc2_w -314764699025797599
      // 050: lload 1
      // 051: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: ldc2_w -313843236522738808
      // 059: lload 1
      // 05a: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ifne 0f3
      // 062: goto 06f
      // 065: ldc2_w -314278978216299556
      // 068: lload 1
      // 069: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: athrow
      // 06f: new com/google/gson/JsonArray
      // 072: dup
      // 073: invokespecial com/google/gson/JsonArray.<init> ()V
      // 076: astore 0
      // 077: aload 5
      // 079: ldc2_w -314764699025797599
      // 07c: lload 1
      // 07d: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 082: ldc2_w -313529178022916594
      // 085: lload 1
      // 086: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: dup
      // 08c: astore 6
      // 08e: ldc2_w -313319872916468678
      // 091: lload 1
      // 092: invokedynamic $ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 097: ifeq 0d2
      // 09a: aload 6
      // 09c: ldc2_w -314064982801301516
      // 09f: lload 1
      // 0a0: invokedynamic $ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a5: checkcast org/rusherhack/core/setting/Setting
      // 0a8: astore 4
      // 0aa: aload 3
      // 0ab: ifnull 0f3
      // 0ae: aload 6
      // 0b0: aload 0
      // 0b1: aload 4
      // 0b3: ldc2_w -312172935270328002
      // 0b6: lload 1
      // 0b7: invokedynamic $ (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w -312119158930908475
      // 0bf: lload 1
      // 0c0: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: goto 08e
      // 0c8: ldc2_w -314278978216299556
      // 0cb: lload 1
      // 0cc: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: athrow
      // 0d2: aload 7
      // 0d4: sipush 14397
      // 0d7: ldc2_w 8908742240647349041
      // 0da: lload 1
      // 0db: lxor
      // 0dc: pop2
      // 0dd: pop
      // 0de: ldc "GL@]]GSZ"
      // 0e0: ldc2_w -311973945259732877
      // 0e3: lload 1
      // 0e4: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e9: aload 0
      // 0ea: ldc2_w -313694768766879620
      // 0ed: lload 1
      // 0ee: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: aload 5
      // 0f5: dup
      // 0f6: ldc2_w -313016574651948354
      // 0f9: lload 1
      // 0fa: invokedynamic $ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: astore 0
      // 100: ldc2_w -315093366832393113
      // 103: lload 1
      // 104: invokedynamic $ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/hud/HudHandlerBase; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: dup
      // 10a: astore 6
      // 10c: aload 3
      // 10d: ifnull 122
      // 110: ifnull 12e
      // 113: goto 120
      // 116: ldc2_w -314278978216299556
      // 119: lload 1
      // 11a: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11f: athrow
      // 120: aload 6
      // 122: ldc2_w -311874533236179792
      // 125: lload 1
      // 126: invokedynamic $ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: goto 12f
      // 12e: aconst_null
      // 12f: astore 4
      // 131: aload 0
      // 132: aload 3
      // 133: ifnull 1b0
      // 136: ifnull 1ae
      // 139: goto 146
      // 13c: ldc2_w -314278978216299556
      // 13f: lload 1
      // 140: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 145: athrow
      // 146: aload 0
      // 147: aload 3
      // 148: ifnull 1b0
      // 14b: goto 158
      // 14e: ldc2_w -314278978216299556
      // 151: lload 1
      // 152: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 157: athrow
      // 158: bipush 3
      // 159: bipush 2
      // 15a: ishr
      // 15b: bipush 1
      // 15c: dup
      // 15d: pop2
      // 15e: ldc2_w -313463718476345951
      // 161: lload 1
      // 162: invokedynamic $ (Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: ifeq 1ae
      // 16a: goto 177
      // 16d: ldc2_w -314278978216299556
      // 170: lload 1
      // 171: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: athrow
      // 177: aload 7
      // 179: sipush 27938
      // 17c: ldc2_w 1724933643234760226
      // 17f: lload 1
      // 180: lxor
      // 181: pop2
      // 182: pop
      // 183: ldc "ssy|{xev"
      // 185: ldc2_w -313267456875619047
      // 188: lload 1
      // 189: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18e: aload 0
      // 18f: ldc2_w -314506834844397113
      // 192: lload 1
      // 193: invokedynamic $ (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: ldc2_w -313694768766879620
      // 19b: lload 1
      // 19c: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a1: goto 1ae
      // 1a4: ldc2_w -314278978216299556
      // 1a7: lload 1
      // 1a8: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ad: athrow
      // 1ae: aload 4
      // 1b0: aload 3
      // 1b1: ifnull 1c6
      // 1b4: ifnull 210
      // 1b7: goto 1c4
      // 1ba: ldc2_w -314278978216299556
      // 1bd: lload 1
      // 1be: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: athrow
      // 1c4: aload 4
      // 1c6: bipush 5
      // 1c7: bipush 3
      // 1c8: ishr
      // 1c9: bipush 1
      // 1ca: dup
      // 1cb: pop2
      // 1cc: ldc2_w -313463718476345951
      // 1cf: lload 1
      // 1d0: invokedynamic $ (Ljava/lang/Object;ZJJ)Z bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d5: ifeq 210
      // 1d8: aload 7
      // 1da: sipush 3329
      // 1dd: ldc2_w 4728630765518599682
      // 1e0: lload 1
      // 1e1: lxor
      // 1e2: pop2
      // 1e3: pop
      // 1e4: ldc "\\\\PdUGUNQ["
      // 1e6: ldc2_w -311973945259732877
      // 1e9: lload 1
      // 1ea: invokedynamic L (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ef: aload 4
      // 1f1: ldc2_w -314506834844397113
      // 1f4: lload 1
      // 1f5: invokedynamic $ (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: ldc2_w -313694768766879620
      // 1fd: lload 1
      // 1fe: invokedynamic $ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: goto 210
      // 206: ldc2_w -314278978216299556
      // 209: lload 1
      // 20a: invokedynamic L (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/ui/theme/ITheme.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20f: athrow
      // 210: aload 7
      // 212: areturn
   }

   ColorSetting getColorSetting();

   @Nullable
   default PanelHandlerBase<?> getClickGuiHandler() {
      return null;
   }

   default Color getPrimaryColor() {
      long var1 = a ^ 16702988575579L;
      long var10001 = -8612910967262516028L;
      ColorSetting var10000 = this.getColorSetting();
      var10001 = -8614238161660192010L;
      return var10000.getValue();
   }

   default void initialize() {
      long var1 = a ^ 70228871302804L;
      long var10000 = -6504533435791138781L;
      Setting[] var3 = ThemeBase.ϝ();
      long var10001 = -6505839436340790097L;
      PanelHandlerBase var8;
      PanelHandlerBase var11 = var8 = this.getClickGuiHandler();

      label57: {
         label56: {
            try {
               if (var3 == null) {
                  break label56;
               }

               if (var11 == null) {
                  break label57;
               }
            } catch (class_151 var7) {
               var10001 = -6507111596057612851L;
               throw b(var7);
            }

            var11 = var8;
         }

         var10001 = -6506537061730162493L;
         var11.initialize();
      }

      var10001 = -6507141993154622858L;
      HudHandlerBase var9;
      HudHandlerBase var12 = var9 = this.getHudHandler();

      label47: {
         label46: {
            try {
               if (var3 == null) {
                  break label46;
               }

               if (var12 == null) {
                  break label47;
               }
            } catch (class_151 var6) {
               var10001 = -6507111596057612851L;
               throw b(var6);
            }

            var12 = var9;
         }

         var10001 = -6507514822270252489L;
         var12.initialize();
      }

      var10001 = -6507603202371264769L;
      WindowHandlerBase var10;
      WindowHandlerBase var13 = var10 = this.getWindowHandler();

      label36: {
         try {
            if (var3 == null) {
               break label36;
            }

            if (var13 == null) {
               return;
            }
         } catch (class_151 var5) {
            var10001 = -6507111596057612851L;
            throw b(var5);
         }

         var13 = var10;
      }

      var10001 = -6506378294448820223L;
      var13.initialize();
   }

   @Nullable
   default HudHandlerBase getHudHandler() {
      return null;
   }

   static {
      a();
      long var0 = a ^ 28843092626635L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[11];
      int var7 = 0;
      String var6 = "\u0081(\u0083iÖ\tü©ÃqA\u008aÈkG:\u0005f\u0005Pð\u0015!\u0010].Ê9A?W(\u0010^\u0005Á\u00845\u0014î\u0002(Ë2\u0003\u0086ÃäÖ \u0082\u001bÄí\u009dT,¾-Ú\u0004\u008f&Ç¹P\u001féø@ücy¼\u0011|É\u0006HKÁØ \u0003d\u001fGÇ\u009ct\\\u0003\u0085\u000f°²\u0000k\u00940´õLÙ\u0000mâL;§U\u009fh\u0006Ä \u0092g\u0091br²tI\u0012¹ëø\"\u00adb\u0097êgK\u0089TýeÙÆû)/FèÓ\u0088 \u00934Db/\u0007Éô\u001fú-³\u0001¨cjkSo\u0004üb\u0096\fCýÂ¼hü\bË\u0018Z8ôò\u000b\r\u0094 ã O9ø\u0005\u0016\u001dÄü£Õ>ð\u0002¡\u0018O\u001d¹æËÈ#\u0011Ø\u0006uq%ö\tÓGô%ÂýC¾%\u0010°tìºÚ;¤;ô7F\b@Ö%?";
      int var8 = "\u0081(\u0083iÖ\tü©ÃqA\u008aÈkG:\u0005f\u0005Pð\u0015!\u0010].Ê9A?W(\u0010^\u0005Á\u00845\u0014î\u0002(Ë2\u0003\u0086ÃäÖ \u0082\u001bÄí\u009dT,¾-Ú\u0004\u008f&Ç¹P\u001féø@ücy¼\u0011|É\u0006HKÁØ \u0003d\u001fGÇ\u009ct\\\u0003\u0085\u000f°²\u0000k\u00940´õLÙ\u0000mâL;§U\u009fh\u0006Ä \u0092g\u0091br²tI\u0012¹ëø\"\u00adb\u0097êgK\u0089TýeÙÆû)/FèÓ\u0088 \u00934Db/\u0007Éô\u001fú-³\u0001¨cjkSo\u0004üb\u0096\fCýÂ¼hü\bË\u0018Z8ôò\u000b\r\u0094 ã O9ø\u0005\u0016\u001dÄü£Õ>ð\u0002¡\u0018O\u001d¹æËÈ#\u0011Ø\u0006uq%ö\tÓGô%ÂýC¾%\u0010°tìºÚ;¤;ô7F\b@Ö%?"
         .length();
      char var5 = ' ';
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
                     d = var9;
                     e = new String[11];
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

                  var6 = ",ÊA!Õ\u009dÈ\u0082\u0088£Û@ª|ÿü1:ik¾Laa\u0018èrØ2\u008b\u0089g\u009b\\wþ\u0000Ôò\u001aÆ5\"\rl\u0082\u009b@f";
                  var8 = ",ÊA!Õ\u009dÈ\u0082\u0088£Û@ª|ÿü1:ik¾Laa\u0018èrØ2\u008b\u0089g\u009b\\wþ\u0000Ôò\u001aÆ5\"\rl\u0082\u009b@f".length();
                  var5 = 24;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16550;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/ui/theme/ITheme", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("org/rusherhack/client/api/ui/theme/ITheme" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 21;
               case 1 -> 61;
               case 2 -> 9;
               case 3 -> 52;
               case 4 -> 3;
               case 5 -> 15;
               case 6 -> 18;
               case 7 -> 42;
               case 8 -> 14;
               case 9 -> 22;
               case 10 -> 59;
               case 11 -> 36;
               case 12 -> 51;
               case 13 -> 63;
               case 14 -> 35;
               case 15 -> 43;
               case 16 -> 38;
               case 17 -> 17;
               case 18 -> 46;
               case 19 -> 41;
               case 20 -> 5;
               case 21 -> 19;
               case 22 -> 50;
               case 23 -> 60;
               case 24 -> 45;
               case 25 -> 8;
               case 26 -> 37;
               case 27 -> 47;
               case 28 -> 48;
               case 29 -> 24;
               case 30 -> 16;
               case 31 -> 2;
               case 32 -> 31;
               case 33 -> 33;
               case 34 -> 6;
               case 35 -> 13;
               case 36 -> 44;
               case 37 -> 30;
               case 38 -> 39;
               case 39 -> 12;
               case 40 -> 56;
               case 41 -> 20;
               case 42 -> 11;
               case 43 -> 25;
               case 44 -> 7;
               case 45 -> 55;
               case 46 -> 32;
               case 47 -> 27;
               case 48 -> 29;
               case 49 -> 54;
               case 50 -> 1;
               case 51 -> 58;
               case 52 -> 62;
               case 53 -> 57;
               case 54 -> 28;
               case 55 -> 40;
               case 56 -> 49;
               case 57 -> 26;
               case 58 -> 34;
               case 59 -> 53;
               case 60 -> 23;
               case 61 -> 10;
               case 62 -> 4;
               default -> 0;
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
      q[0] = "a\u007f,\u0003)m}e._3ymfeN7qkc?\u00032u~ae_>vjh9\u0003ȶ";
      q[1] = "V'+\u001bBV](:T?NN/3\u001d";
      q[2] = "\u0017%\u0012\n\u001d4\u000b?\u0010V\u0007 \u001b<[G\u0003(\u001d9\u0001\n\u000e1\u0011y\u0000MA5\u00102\u0018AA\u0015\u00102\u0018A- \u000b2";
      q[3] = "\u001a\u000eN\u007fCm37ReA1)#Bf\n .0D#W&56HcCm\u0012'UyM-&y";
      q[4] = "qM\u0000K(4mW\u0002\u00172 }TI\u000653{\u0011\u0014\u0000.5wQ\u0000K\t$jK\u000e\u000b=";
      q[5] = "\u0010)\\#\tg\u001c!]h@o\u0000)_#${\u001c(ta\u000be\u0016(E";
      q[6] = "\u0010XX\u0010+x\u001cPY[bp\u0000X[\u0010\u0006d\u001cYtL>v\n";
      q[7] = void.class;
      r[7] = "java/lang/Void";
      q[8] = "wW\u0003\u001dp'kM\u0001Aj3{NJPn;}K\u0010\u001dc\"q\u000b\u0011Z,:mAJ{w6PD\nWn7jg\u0005@g";
      q[9] = "CAxN/P_[z\u00125DOX1\u00031LI]kN<UE\u001dj\tsUM]z\fsuM]z\f\u0015DBWs\u0005/gM@z";
      q[10] = "\u0012\u0012%`3\u001b\u000e\b'<)\u000f\u001e\u000bl--\u0007\u0018\u000e6` \u001e\u0014N7:(\u0002\u000eN\u000b 1\u001b\t\"7'-\n\u0018\u0012";
      q[11] = "<up{\u000em\"}j4il3fgnOj";
      q[12] = "-#uyc\u001b&,d6\u0002\u0015-'`l";
      q[13] = "\u0015=NMQW\t'L\u0011KC\u0019$\u0007\u0000OK\u001f!]MBR\u0013a\\\n\rV\u0012*D\u0006\rk.'L\u000eF";
      q[14] = "|=m+!\b`'ow;\u001cp$$f<\u000fvack'\u0018a)kf6\u000e=\u0006Dd>\u0018w";
      q[15] = "h??U%^d7>\u001elVx?<U\bBd>\u001d\u0019(Th$";
      q[16] = "\u000fQS2\rB\u0011YI}o^\u0016D";
      q[17] = boolean.class;
      r[17] = "java/lang/Boolean";
      q[18] = "'\nx1$E;\u0010zm>Q+\u00131|:Y-\u0016k17@!Vjvxu$\u001drz8D\u0000\u0019q{:U::~l3";
      q[19] = "\u0014y;lkF\bc90qR\u0018`r!vA\u001e%:'xG\u000ey9lPu\u001ej(7kV8d2$pT\u000ey= uV";
      q[20] = "0G;2;\u001e0G,n7\u0011*\f,p7\u0004-}~)g";
      q[21] = "R4~Pz)N.|\f`=^-7\u001dd5X(mPi,Thj\u001b|(T(~PK3Q)k-m(I/w\u0019";
      q[22] = "BFQ\u000f7k_S\t-vfGU";
      q[23] = "}\u001d8i}Ja\u0007:5g^q\u0004q$cVw\u0001+inO{A*.!H{\u0001;(x\u0011E\u00061#`HZ\u000e1#cZ`->4j";
      q[24] = ";f&qCi$o,ar>;}Hi\u0016,;\u0001xjM(18|pH3V";
      q[25] = ";\u00135^)]z\u0005*\u001aQα\u0002U.\u001a1\u00078\u00055\u0018+d";
      q[26] = "Y \u001ehKG\u0019-L|,\u0002\u000e*\u0010eH\u0018\u0011=q7L@]+\u0013<P\u0016\u001eP";
      q[27] = "W>\u001b\u0010P\u0010N @Bj\u001cQ5\u0012V\u000b\u0019X/\rAjK\\wAW\b@@!\u0002,\u0001M\\*\u0019C\rO\f(\u007f";
      q[28] = "-Jc4fu&V5w\u001dx{V\u0013qFklK<e\u001d.z\u0011k1p('P%\n";
      q[29] = "(%r0Io)<zj'7x5B0Gg*\" ;[1iY\u007ffK;o6.h@8\u0014";
      q[30] = "LSCa0$\u0018_\u0003 \u0000q\u001cQ2al[\u0018K\u001bsmd)D\u0014qd\u001eON\u0015x8|\u0016_\u0010!\u0000";
      q[31] = "Y,\"\u0013vCVz}C\u0011\u0005fzqA \u0012\u000b|,\u0000n)_/&K*DYrg\u0005\u0011";
      q[32] = "O\f8*/LO\u0007>!WQN\u001e\u0000*+BB\u00044GnR\u0018S`*h\u000fY\u001d[}'QG\u0005e=*\u0003Sb";
      q[33] = "g<x8R\u00014+*4j\\51h\u0005ZYfp(:\u0004P2(\u0014";
      q[34] = "kBB\u00104tj[JJZ$+S\bB&\"->MV6xo\u0005\u001eAdtW";
      q[35] = "T\u001f\u0010Xak_\u0003F\u001b\u001af\u0002\u0003`\u001dXr\b\u0019n\fxd\u0004\u0003)\u000fuhP\u001e\u0019\u0004|9\t\u007f";
      q[36] = "16<~E3((g,\u007f2<'$#\u00167;45BB>6##-\u00130= X";
      q[37] = "jIj{\tim\u0012f\"`e{oe3\u001cu\u0000I=+\u0004boE?{\u0006\u0004";
      q[38] = "\ny9cN\u0005\u001c\u007fle(X\u0003!\u007fkA]\u00042n\n\u0015T\t%xeDZ\u0002&\u0003";
      q[39] = "n'\bqnhe.Y(\u000f1k$iwcc6s\u0004q>\"xHR.6f|*Y2`%\u0007u\u0004\"j#h$\n)iX";
      q[40] = "E\u000ff-z\u0001\\\u0011=\u007f@\u001aN\u0018\u007fu,:C\u0005cx$\u0000\\\u0012\u0002z}\u0001J\u0019mv\u007fQH\u007fi, \u0005H\u0010e.p\u0007.";
      q[41] = "U%\u0013E'\u0018R~\u001f\u001cN\u0014C#\u0003\u001c2\u0012ENF\b\"H\u0007u\u0015\u001fpD?";
      q[42] = "\"<\u0003\u0006T8q+Q\nlct:)V\u001c\u007f\u001d*R[\ber&P\u000b\n\u0003";
      q[43] = "\u0003bg5/aR,&1\u0010b_.\u0016itjH\t0rllT=]cw=Cce|~7SR";
      q[44] = "{\u001d\u0000\rY`*SA\tf`'VWL\u0007e.LH[f7*\u0014\u0004M\u0004<6BG6\r1*I\\Y\u00013zK:";
      q[45] = "`nQ\u001bYFinU+Ȑ-;cU\u001a\u000e@=>\u0014T5\u0014n4_\u0010X\u00123u\u0011+";
      q[46] = "=\u001dtk&\u0015lS5o\u0019\u0016aQ\u00054x\u0012ob31Y\u0010jA*=cy2N)4!\u001bk_,m\u0019";
      q[47] = "fA@O[^r\u000bBKg\u0001b\u0006\u007f\u001b\u0002\u0003\u000fCUIVUbE\b\b\u0018n";
      q[48] = "8_F.|n3V\u0017w\u001d7=\\\u007fkz&<J[`\u001dg=\u000b\u0016*pa`JX\u0011$2j\u0001\u001c|\"o+O',p24KH}~970";
      q[49] = "\u0005,\u0011\u0016i[\u000e0GU\u0012XE\u000eSOt~T.ECn9UqHLtVYs\u0018N\u0012";
      q[50] = "Oxo66ZDq>oW\u0005Kk\u000e0;Q\u0017,c6f\u0010Y\u00175inT]u>u8\u0017&";
      q[51] = "LF\u001d,rU\u001d\b\\(MV\u0010\ngj!y\u0014\u0010Ks C}KY&0\tG\u001fUfq9";
      q[52] = "H/yo9ZC3/,BW\u001e3\t*\u0000C\u0014)\t+8Q\u0002O|-r\u0003\u001d~}4zYs";
      q[53] = "!WM^gxp\u0019\fZX{}\u001b(\u0004>xw\u00187\f>xt\n\re7-*\u000e\u0011Y!+\u007f\bw";
      q[54] = ".BcZ`1zN#\u001bPju].F9orN?'mf\u007fY)H<htZR";
      q[55] = "Ly{\u0018A)Lr}\u001394MkC\u0018E'Aqw\u000e91K}(\u001cT6\u0010qqu";
      q[56] = "\u000baB\u0000\u001a\\\u0000h\u0013Y{\f\u000bu#\u0006\u0017WS5N\u0000J\u0016\u001d\u000eH\u0002\u001b\b\u0004aD\u0000K\nb";
      q[57] = "kPy[S9:\u001e8_l.7\u001a\"\t\b4(\rC[\fld\u001b!P\u0010:'`";
      q[58] = "\u0006|+I|AFqy]\u001b\u0013Qw)Wz\u0016Xm6@\u001bD\\5zVyO@c9-pB\\h\"B|@\fjD";
      q[59] = "\u0010\u001cx\u001a$E\t\u0002#H\u001e^\u0016\u0016}OzD\t\u0001\u001c\u001d~\u001cE\u0017~\u0016bJ\u0006l";
      q[60] = "<u\u0000fL?m;Abs9\r(U%\u000f77%\u00079\u0016S`*B!\u0017imx^8s";
      q[61] = "\u0005[\u0014v\u0011m\u000eGB5jnEyV/\fIC_IH\u00012^_K'\r0\u000e]-";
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
               var12 = b(869391881858566L, 0L);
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
               var23 = b(869391881858566L, 0L);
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
               var23 = b(869391881858566L, 0L);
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
         if (var8 != 'b' && var8 != 240 && var8 != 'T' && var8 != 't') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == '$') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'L') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'b') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 240) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'T') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/ui/theme/ITheme" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
