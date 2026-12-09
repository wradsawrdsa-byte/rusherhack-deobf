package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.local.LocalAccess;

public final class C_1842E9 extends ResizeableWindow {
   private final List<C_E592AA> ǐ;
   private final C_86236B ø;
   private final List<C_8FCD42> ƕ;
   private final C_140718 ĩ;
   private static final int Ɔ;
   private final WindowView Ɩ;
   private boolean Ԕ;
   private static final int Ϟ;
   private final TextFieldComponent խ;
   private static boolean Ձ;
   private static final long c = C_D10D50.a(2106517604692780876L, 940912310090050279L, MethodHandles.lookup().lookupClass()).a(59192365782178L);
   private static final String[] e;
   private static final String[] p;
   private static final Map q = new HashMap(13);
   private static final Object[] r = new Object[93];
   private static final String[] s = new String[93];

   @Override
   public void onClose() {
      long var1 = c ^ 72873982913457L;
      long var10000 = 7914131349094436524L;
      IWindowManager var3 = RusherHackAPI.getWindowManager();
      long var10002 = 7911522838717667620L;
      var3.closePopup(this);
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
      // 000: getstatic org/rusherhack/client/impl/C_1842E9.c J
      // 003: ldc2_w 1802733291159
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 69639168208498686
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_1842E9.Д ()Z
      // 011: istore 3
      // 012: aload 0
      // 013: astore 4
      // 015: aload 4
      // 017: iload 3
      // 018: ifeq 39f
      // 01b: ldc2_w 65441671690272995
      // 01e: lload 1
      // 01f: pop2
      // 020: pop2
      // 021: getfield org/rusherhack/client/impl/C_1842E9.Ԕ Z
      // 024: ifeq 39d
      // 027: goto 037
      // 02a: ldc2_w 66643958329040756
      // 02d: lload 1
      // 02e: pop2
      // 02f: pop2
      // 030: checkcast net/minecraft/class_151
      // 033: invokestatic org/rusherhack/client/impl/C_1842E9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 036: athrow
      // 037: aload 4
      // 039: dup
      // 03a: dup2
      // 03b: ldc2_w 69247530309616180
      // 03e: lload 1
      // 03f: pop2
      // 040: pop2
      // 041: getfield org/rusherhack/client/impl/C_1842E9.ǐ Ljava/util/List;
      // 044: ldc2_w 68937390133883531
      // 047: lload 1
      // 048: pop2
      // 049: pop2
      // 04a: invokeinterface java/util/List.clear ()V 1
      // 04f: ldc2_w 69703899728250656
      // 052: lload 1
      // 053: pop2
      // 054: pop2
      // 055: getfield org/rusherhack/client/impl/C_1842E9.ƕ Ljava/util/List;
      // 058: ldc2_w 68937390133883531
      // 05b: lload 1
      // 05c: pop2
      // 05d: pop2
      // 05e: invokeinterface java/util/List.clear ()V 1
      // 063: ldc2_w 68998492390059840
      // 066: lload 1
      // 067: pop2
      // 068: pop2
      // 069: getfield org/rusherhack/client/impl/C_1842E9.խ Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;
      // 06c: ldc2_w 66892264919675561
      // 06f: lload 1
      // 070: pop2
      // 071: pop2
      // 072: invokevirtual org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.getValue ()Ljava/lang/String;
      // 075: astore 7
      // 077: ldc2_w 65627073653833968
      // 07a: lload 1
      // 07b: pop2
      // 07c: pop2
      // 07d: getfield org/rusherhack/client/impl/C_1842E9.ǩ Lorg/rusherhack/client/impl/C_4E4229;
      // 080: ldc2_w 69209258582708491
      // 083: lload 1
      // 084: pop2
      // 085: pop2
      // 086: invokevirtual org/rusherhack/client/impl/C_A80DA6.Ց ()Lorg/rusherhack/core/setting/Setting;
      // 089: checkcast org/rusherhack/core/setting/ListSetting
      // 08c: ldc2_w 67958958485774171
      // 08f: lload 1
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual org/rusherhack/core/setting/ListSetting.getPossibleElements ()Ljava/util/Collection;
      // 095: ldc2_w 68712606473901451
      // 098: lload 1
      // 099: pop2
      // 09a: pop2
      // 09b: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 0a0: astore 5
      // 0a2: aload 5
      // 0a4: ldc2_w 68879137080575994
      // 0a7: lload 1
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0af: ifeq 219
      // 0b2: aload 5
      // 0b4: ldc2_w 69055447217846713
      // 0b7: lload 1
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0bf: astore 8
      // 0c1: new org/rusherhack/client/impl/C_E592AA
      // 0c4: dup
      // 0c5: aload 8
      // 0c7: aload 4
      // 0c9: dup_x1
      // 0ca: ldc2_w 65531679008801840
      // 0cd: lload 1
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: getfield org/rusherhack/client/impl/C_1842E9.ĩ Lorg/rusherhack/client/impl/C_140718;
      // 0d3: invokespecial org/rusherhack/client/impl/C_E592AA.<init> (Lorg/rusherhack/client/impl/C_1842E9;Ljava/lang/Object;Lorg/rusherhack/client/api/ui/window/view/ListView;)V
      // 0d6: astore 0
      // 0d7: aload 4
      // 0d9: ldc2_w 65627073653833968
      // 0dc: lload 1
      // 0dd: pop2
      // 0de: pop2
      // 0df: getfield org/rusherhack/client/impl/C_1842E9.ǩ Lorg/rusherhack/client/impl/C_4E4229;
      // 0e2: ldc2_w 69209258582708491
      // 0e5: lload 1
      // 0e6: pop2
      // 0e7: pop2
      // 0e8: invokevirtual org/rusherhack/client/impl/C_A80DA6.Ց ()Lorg/rusherhack/core/setting/Setting;
      // 0eb: checkcast org/rusherhack/core/setting/ListSetting
      // 0ee: aload 8
      // 0f0: ldc2_w 66145025209753860
      // 0f3: lload 1
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: invokevirtual org/rusherhack/core/setting/ListSetting.contains (Ljava/lang/Object;)Z
      // 0f9: iload 3
      // 0fa: ifeq 248
      // 0fd: iload 3
      // 0fe: ifeq 141
      // 101: goto 111
      // 104: ldc2_w 66643958329040756
      // 107: lload 1
      // 108: pop2
      // 109: pop2
      // 10a: checkcast net/minecraft/class_151
      // 10d: invokestatic org/rusherhack/client/impl/C_1842E9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 110: athrow
      // 111: ifeq 136
      // 114: goto 124
      // 117: ldc2_w 66643958329040756
      // 11a: lload 1
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast net/minecraft/class_151
      // 120: invokestatic org/rusherhack/client/impl/C_1842E9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 123: athrow
      // 124: aload 5
      // 126: goto 0a4
      // 129: ldc2_w 66643958329040756
      // 12c: lload 1
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast net/minecraft/class_151
      // 132: invokestatic org/rusherhack/client/impl/C_1842E9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 135: athrow
      // 136: aload 7
      // 138: ldc2_w 69573255398985352
      // 13b: lload 1
      // 13c: pop2
      // 13d: pop2
      // 13e: invokevirtual java/lang/String.isBlank ()Z
      // 141: iload 3
      // 142: ifeq 17f
      // 145: ifeq 184
      // 148: goto 158
      // 14b: ldc2_w 66643958329040756
      // 14e: lload 1
      // 14f: pop2
      // 150: pop2
      // 151: checkcast net/minecraft/class_151
      // 154: invokestatic org/rusherhack/client/impl/C_1842E9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 157: athrow
      // 158: aload 4
      // 15a: ldc2_w 69247530309616180
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: getfield org/rusherhack/client/impl/C_1842E9.ǐ Ljava/util/List;
      // 163: aload 0
      // 164: ldc2_w 68603357703744431
      // 167: lload 1
      // 168: pop2
      // 169: pop2
      // 16a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 16f: goto 17f
      // 172: ldc2_w 66643958329040756
      // 175: lload 1
      // 176: pop2
      // 177: pop2
      // 178: checkcast net/minecraft/class_151
      // 17b: invokestatic org/rusherhack/client/impl/C_1842E9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17e: athrow
      // 17f: pop
      // 180: iload 3
      // 181: ifne 0a2
      // 184: aload 4
      // 186: ldc2_w 65531679008801840
      // 189: lload 1
      // 18a: pop2
      // 18b: pop2
      // 18c: getfield org/rusherhack/client/impl/C_1842E9.ĩ Lorg/rusherhack/client/impl/C_140718;
      // 18f: ldc2_w 65775980657732127
      // 192: lload 1
      // 193: pop2
      // 194: pop2
      // 195: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.getColumns ()Ljava/util/List;
      // 198: ldc2_w 66218349122000621
      // 19b: lload 1
      // 19c: pop2
      // 19d: pop2
      // 19e: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1a3: astore 6
      // 1a5: aload 6
      // 1a7: ldc2_w 68879137080575994
      // 1aa: lload 1
      // 1ab: pop2
      // 1ac: pop2
      // 1ad: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1b2: ifeq 0a2
      // 1b5: aload 6
      // 1b7: ldc2_w 69055447217846713
      // 1ba: lload 1
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1c2: checkcast org/rusherhack/client/api/ui/window/view/ListView$Column
      // 1c5: astore 9
      // 1c7: aload 0
      // 1c8: aload 9
      // 1ca: ldc2_w 66379264082320307
      // 1cd: lload 1
      // 1ce: pop2
      // 1cf: pop2
      // 1d0: checkcast org/rusherhack/client/api/ui/window/view/ListView$Column
      // 1d3: invokevirtual org/rusherhack/client/impl/C_E592AA.getAsString (Lorg/rusherhack/client/api/ui/window/view/ListView$Column;)Ljava/lang/String;
      // 1d6: ldc2_w 65457463121834924
      // 1d9: lload 1
      // 1da: pop2
      // 1db: pop2
      // 1dc: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 1df: aload 7
      // 1e1: ldc2_w 65457463121834924
      // 1e4: lload 1
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 1ea: ldc2_w 68309269433227742
      // 1ed: lload 1
      // 1ee: pop2
      // 1ef: pop2
      // 1f0: checkcast java/lang/CharSequence
      // 1f3: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 1f6: ifeq 1a5
      // 1f9: aload 4
      // 1fb: ldc2_w 69247530309616180
      // 1fe: lload 1
      // 1ff: pop2
      // 200: pop2
      // 201: getfield org/rusherhack/client/impl/C_1842E9.ǐ Ljava/util/List;
      // 204: aload 0
      // 205: ldc2_w 68603357703744431
      // 208: lload 1
      // 209: pop2
      // 20a: pop2
      // 20b: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 210: pop
      // 211: iload 3
      // 212: ifeq 1c7
      // 215: iload 3
      // 216: ifne 0a2
      // 219: aload 4
      // 21b: ldc2_w 65627073653833968
      // 21e: lload 1
      // 21f: pop2
      // 220: pop2
      // 221: getfield org/rusherhack/client/impl/C_1842E9.ǩ Lorg/rusherhack/client/impl/C_4E4229;
      // 224: ldc2_w 69209258582708491
      // 227: lload 1
      // 228: pop2
      // 229: pop2
      // 22a: invokevirtual org/rusherhack/client/impl/C_A80DA6.Ց ()Lorg/rusherhack/core/setting/Setting;
      // 22d: checkcast org/rusherhack/core/setting/ListSetting
      // 230: ldc2_w 66343853009274373
      // 233: lload 1
      // 234: pop2
      // 235: pop2
      // 236: invokevirtual org/rusherhack/core/setting/ListSetting.iterator ()Ljava/util/Iterator;
      // 239: astore 5
      // 23b: aload 5
      // 23d: ldc2_w 68879137080575994
      // 240: lload 1
      // 241: pop2
      // 242: pop2
      // 243: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 248: ifeq 365
      // 24b: aload 5
      // 24d: ldc2_w 69055447217846713
      // 250: lload 1
      // 251: pop2
      // 252: pop2
      // 253: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 258: astore 8
      // 25a: new org/rusherhack/client/impl/C_8FCD42
      // 25d: dup
      // 25e: aload 8
      // 260: aload 4
      // 262: dup_x1
      // 263: ldc2_w 67571401681933844
      // 266: lload 1
      // 267: pop2
      // 268: pop2
      // 269: getfield org/rusherhack/client/impl/C_1842E9.ø Lorg/rusherhack/client/impl/C_86236B;
      // 26c: invokespecial org/rusherhack/client/impl/C_8FCD42.<init> (Lorg/rusherhack/client/impl/C_1842E9;Ljava/lang/Object;Lorg/rusherhack/client/impl/C_86236B;)V
      // 26f: astore 0
      // 270: aload 7
      // 272: ldc2_w 69573255398985352
      // 275: lload 1
      // 276: pop2
      // 277: pop2
      // 278: invokevirtual java/lang/String.isBlank ()Z
      // 27b: iload 3
      // 27c: ifeq 2ce
      // 27f: aload 4
      // 281: swap
      // 282: iload 3
      // 283: ifeq 394
      // 286: goto 296
      // 289: ldc2_w 66643958329040756
      // 28c: lload 1
      // 28d: pop2
      // 28e: pop2
      // 28f: checkcast net/minecraft/class_151
      // 292: invokestatic org/rusherhack/client/impl/C_1842E9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 295: athrow
      // 296: ifeq 2d2
      // 299: goto 2a9
      // 29c: ldc2_w 66643958329040756
      // 29f: lload 1
      // 2a0: pop2
      // 2a1: pop2
      // 2a2: checkcast net/minecraft/class_151
      // 2a5: invokestatic org/rusherhack/client/impl/C_1842E9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2a8: athrow
      // 2a9: ldc2_w 69703899728250656
      // 2ac: lload 1
      // 2ad: pop2
      // 2ae: pop2
      // 2af: getfield org/rusherhack/client/impl/C_1842E9.ƕ Ljava/util/List;
      // 2b2: aload 0
      // 2b3: ldc2_w 68603357703744431
      // 2b6: lload 1
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 2be: goto 2ce
      // 2c1: ldc2_w 66643958329040756
      // 2c4: lload 1
      // 2c5: pop2
      // 2c6: pop2
      // 2c7: checkcast net/minecraft/class_151
      // 2ca: invokestatic org/rusherhack/client/impl/C_1842E9.e (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 2cd: athrow
      // 2ce: pop
      // 2cf: goto 23b
      // 2d2: ldc2_w 67571401681933844
      // 2d5: lload 1
      // 2d6: pop2
      // 2d7: pop2
      // 2d8: getfield org/rusherhack/client/impl/C_1842E9.ø Lorg/rusherhack/client/impl/C_86236B;
      // 2db: ldc2_w 65775980657732127
      // 2de: lload 1
      // 2df: pop2
      // 2e0: pop2
      // 2e1: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.getColumns ()Ljava/util/List;
      // 2e4: ldc2_w 66218349122000621
      // 2e7: lload 1
      // 2e8: pop2
      // 2e9: pop2
      // 2ea: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2ef: astore 6
      // 2f1: aload 6
      // 2f3: ldc2_w 68879137080575994
      // 2f6: lload 1
      // 2f7: pop2
      // 2f8: pop2
      // 2f9: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 2fe: ifeq 23b
      // 301: aload 6
      // 303: ldc2_w 69055447217846713
      // 306: lload 1
      // 307: pop2
      // 308: pop2
      // 309: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 30e: checkcast org/rusherhack/client/api/ui/window/view/ListView$Column
      // 311: astore 9
      // 313: aload 0
      // 314: aload 9
      // 316: ldc2_w 67843824062171849
      // 319: lload 1
      // 31a: pop2
      // 31b: pop2
      // 31c: checkcast org/rusherhack/client/api/ui/window/view/ListView$Column
      // 31f: invokevirtual org/rusherhack/client/impl/C_8FCD42.getAsString (Lorg/rusherhack/client/api/ui/window/view/ListView$Column;)Ljava/lang/String;
      // 322: ldc2_w 65457463121834924
      // 325: lload 1
      // 326: pop2
      // 327: pop2
      // 328: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 32b: aload 7
      // 32d: ldc2_w 65457463121834924
      // 330: lload 1
      // 331: pop2
      // 332: pop2
      // 333: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 336: ldc2_w 68309269433227742
      // 339: lload 1
      // 33a: pop2
      // 33b: pop2
      // 33c: checkcast java/lang/CharSequence
      // 33f: invokevirtual java/lang/String.contains (Ljava/lang/CharSequence;)Z
      // 342: ifeq 2f1
      // 345: aload 4
      // 347: ldc2_w 69703899728250656
      // 34a: lload 1
      // 34b: pop2
      // 34c: pop2
      // 34d: getfield org/rusherhack/client/impl/C_1842E9.ƕ Ljava/util/List;
      // 350: aload 0
      // 351: ldc2_w 68603357703744431
      // 354: lload 1
      // 355: pop2
      // 356: pop2
      // 357: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 35c: pop
      // 35d: iload 3
      // 35e: ifeq 313
      // 361: iload 3
      // 362: ifne 23b
      // 365: aload 4
      // 367: bipush 3
      // 368: bipush 2
      // 369: ishr
      // 36a: aload 4
      // 36c: dup
      // 36d: ldc2_w 65531679008801840
      // 370: lload 1
      // 371: pop2
      // 372: pop2
      // 373: getfield org/rusherhack/client/impl/C_1842E9.ĩ Lorg/rusherhack/client/impl/C_140718;
      // 376: ldc2_w 66788495188235821
      // 379: lload 1
      // 37a: pop2
      // 37b: pop2
      // 37c: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.resort ()V
      // 37f: ldc2_w 67571401681933844
      // 382: lload 1
      // 383: pop2
      // 384: pop2
      // 385: getfield org/rusherhack/client/impl/C_1842E9.ø Lorg/rusherhack/client/impl/C_86236B;
      // 388: ldc2_w 66788495188235821
      // 38b: lload 1
      // 38c: pop2
      // 38d: pop2
      // 38e: invokevirtual org/rusherhack/client/api/ui/window/view/ListView.resort ()V
      // 391: bipush 1
      // 392: dup
      // 393: pop2
      // 394: ldc2_w 65441671690272995
      // 397: lload 1
      // 398: pop2
      // 399: pop2
      // 39a: putfield org/rusherhack/client/impl/C_1842E9.Ԕ Z
      // 39d: aload 4
      // 39f: invokespecial org/rusherhack/client/api/feature/window/ResizeableWindow.tick ()V
      // 3a2: return
   }

   public C_1842E9(C_4E4229 param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_1842E9.c J
      // 003: ldc2_w 124792064163056
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w -5002232985267114959
      // 00e: lload 2
      // 00f: invokedynamic E (JJ)Z bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: aload 1
      // 015: aload 6
      // 017: dup_x1
      // 018: aload 1
      // 019: putfield org/rusherhack/client/impl/C_1842E9.ǩ Lorg/rusherhack/client/impl/C_4E4229;
      // 01c: invokestatic org/rusherhack/client/impl/C_4E4229.Ԋ (Lorg/rusherhack/client/impl/C_4E4229;)Lorg/rusherhack/core/setting/Setting;
      // 01f: checkcast org/rusherhack/core/setting/ListSetting
      // 022: invokevirtual org/rusherhack/core/setting/ListSetting.getDisplayString ()Ljava/lang/String;
      // 025: ldc2_w -5001534345401732666
      // 028: lload 2
      // 029: invokedynamic s (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02e: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 031: invokevirtual net/minecraft/class_1041.method_4486 ()I
      // 034: i2f
      // 035: invokestatic org/rusherhack/client/api/RusherHackAPI.getThemeManager ()Lorg/rusherhack/client/api/ui/theme/IThemeManager;
      // 038: invokeinterface org/rusherhack/client/api/ui/theme/IThemeManager.getWindowHandler ()Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; 1
      // 03d: invokevirtual org/rusherhack/client/api/ui/window/WindowHandlerBase.getScale ()F
      // 040: fdiv
      // 041: fconst_2
      // 042: fdiv
      // 043: ldc_w 275.0
      // 046: fsub
      // 047: f2d
      // 048: ldc2_w -5001534345401732666
      // 04b: lload 2
      // 04c: invokedynamic s (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: invokevirtual net/minecraft/class_310.method_22683 ()Lnet/minecraft/class_1041;
      // 054: invokevirtual net/minecraft/class_1041.method_4502 ()I
      // 057: i2f
      // 058: invokestatic org/rusherhack/client/api/RusherHackAPI.getThemeManager ()Lorg/rusherhack/client/api/ui/theme/IThemeManager;
      // 05b: invokeinterface org/rusherhack/client/api/ui/theme/IThemeManager.getWindowHandler ()Lorg/rusherhack/client/api/ui/window/WindowHandlerBase; 1
      // 060: invokevirtual org/rusherhack/client/api/ui/window/WindowHandlerBase.getScale ()F
      // 063: fdiv
      // 064: fconst_2
      // 065: fdiv
      // 066: ldc_w 200.0
      // 069: fsub
      // 06a: f2d
      // 06b: ldc2_w 550.0
      // 06e: ldc2_w 400.0
      // 071: invokespecial org/rusherhack/client/api/feature/window/ResizeableWindow.<init> (Ljava/lang/String;DDDD)V
      // 074: istore 4
      // 076: aload 6
      // 078: dup
      // 079: dup2
      // 07a: dup2
      // 07b: bipush 3
      // 07c: bipush 1
      // 07d: ishr
      // 07e: dup
      // 07f: dup
      // 080: pop2
      // 081: ldc2_w -5003765240517887356
      // 084: lload 2
      // 085: invokedynamic Û (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: new java/util/ArrayList
      // 08d: aload 6
      // 08f: dup_x2
      // 090: dup
      // 091: pop2
      // 092: dup
      // 093: invokespecial java/util/ArrayList.<init> ()V
      // 096: ldc2_w -5003213659292910041
      // 099: lload 2
      // 09a: invokedynamic E (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09f: putfield org/rusherhack/client/impl/C_1842E9.ǐ Ljava/util/List;
      // 0a2: new java/util/ArrayList
      // 0a5: aload 6
      // 0a7: dup
      // 0a8: pop2
      // 0a9: dup
      // 0aa: invokespecial java/util/ArrayList.<init> ()V
      // 0ad: ldc2_w -5003213659292910041
      // 0b0: lload 2
      // 0b1: invokedynamic E (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b6: putfield org/rusherhack/client/impl/C_1842E9.ƕ Ljava/util/List;
      // 0b9: new org/rusherhack/client/impl/C_140718
      // 0bc: aload 6
      // 0be: dup
      // 0bf: pop2
      // 0c0: dup
      // 0c1: sipush 28475
      // 0c4: ldc2_w 4097303139323948194
      // 0c7: lload 2
      // 0c8: lxor
      // 0c9: pop2
      // 0ca: pop
      // 0cb: ldc_w "<enc:47fa54d>"
      // 0ce: ldc2_w -5003870497999288467
      // 0d1: lload 2
      // 0d2: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: aload 6
      // 0d9: dup
      // 0da: dup_x2
      // 0db: ldc2_w -5003089481087240109
      // 0de: lload 2
      // 0df: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e4: invokespecial org/rusherhack/client/impl/C_140718.<init> (Lorg/rusherhack/client/impl/C_1842E9;Ljava/lang/String;Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 0e7: putfield org/rusherhack/client/impl/C_1842E9.ĩ Lorg/rusherhack/client/impl/C_140718;
      // 0ea: new org/rusherhack/client/impl/C_86236B
      // 0ed: aload 6
      // 0ef: dup
      // 0f0: pop2
      // 0f1: dup
      // 0f2: sipush 3647
      // 0f5: ldc2_w 1949801643826761127
      // 0f8: lload 2
      // 0f9: lxor
      // 0fa: pop2
      // 0fb: pop
      // 0fc: ldc_w "Usuruqdl"
      // 0ff: ldc2_w -5003870497999288467
      // 102: lload 2
      // 103: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: aload 6
      // 10a: dup
      // 10b: dup_x2
      // 10c: ldc2_w -5003266574755054265
      // 10f: lload 2
      // 110: invokedynamic Ï (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 115: invokespecial org/rusherhack/client/impl/C_86236B.<init> (Lorg/rusherhack/client/impl/C_1842E9;Ljava/lang/String;Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 118: putfield org/rusherhack/client/impl/C_1842E9.ø Lorg/rusherhack/client/impl/C_86236B;
      // 11b: new org/rusherhack/client/api/ui/window/content/component/TextFieldComponent
      // 11e: aload 6
      // 120: dup
      // 121: pop2
      // 122: dup
      // 123: aload 6
      // 125: sipush 7208
      // 128: ldc2_w 5415984952497659827
      // 12b: lload 2
      // 12c: lxor
      // 12d: pop2
      // 12e: pop
      // 12f: ldc_w "Czqmsw"
      // 132: ldc2_w -5003870497999288467
      // 135: lload 2
      // 136: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13b: ldc2_w 100.0
      // 13e: invokespecial org/rusherhack/client/api/ui/window/content/component/TextFieldComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;D)V
      // 141: putfield org/rusherhack/client/impl/C_1842E9.խ Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent;
      // 144: ldc2_w -5002847039431453401
      // 147: lload 2
      // 148: invokedynamic Ï (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: ldc2_w -5004866811658011306
      // 150: lload 2
      // 151: invokedynamic f (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/TextField; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: aload 6
      // 158: invokedynamic accept (Lorg/rusherhack/client/impl/C_1842E9;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/C_1842E9.lambda$new$0 (Ljava/lang/String;)V, (Ljava/lang/String;)V ]
      // 15d: ldc2_w -5003312254905702278
      // 160: lload 2
      // 161: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 169: dup
      // 16a: aload 6
      // 16c: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 16f: dup
      // 170: astore 1
      // 171: aload 6
      // 173: ldc2_w -5002847039431453401
      // 176: lload 2
      // 177: invokedynamic Ï (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/window/content/component/TextFieldComponent; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17c: ldc2_w -5002983585783654078
      // 17f: lload 2
      // 180: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 185: new org/rusherhack/client/api/ui/window/view/SimpleView
      // 188: dup
      // 189: new java/util/ArrayList
      // 18c: aload 6
      // 18e: dup_x1
      // 18f: dup
      // 190: pop2
      // 191: dup
      // 192: invokespecial java/util/ArrayList.<init> ()V
      // 195: invokespecial org/rusherhack/client/api/ui/window/view/SimpleView.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 198: dup
      // 199: astore 5
      // 19b: dup
      // 19c: ldc2_w -5002351143966233966
      // 19f: lload 2
      // 1a0: invokedynamic s (JJ)Lorg/rusherhack/client/api/ui/window/view/SimpleView$Alignment; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a5: ldc2_w -5001663058545901055
      // 1a8: lload 2
      // 1a9: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: ldc2_w -5004635700700167492
      // 1b1: lload 2
      // 1b2: invokedynamic s (JJ)Lorg/rusherhack/client/api/ui/window/view/SimpleView$VerticalAlignment; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: ldc2_w -5005011987578546379
      // 1ba: lload 2
      // 1bb: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 1c3: dup
      // 1c4: ldc_w "!"
      // 1c7: ldc2_w -5003870497999288467
      // 1ca: lload 2
      // 1cb: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d0: aload 6
      // 1d2: dup_x1
      // 1d3: invokedynamic run (Lorg/rusherhack/client/impl/C_1842E9;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_1842E9.lambda$new$1 ()V, ()V ]
      // 1d8: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 1db: dup
      // 1dc: astore 0
      // 1dd: aload 6
      // 1df: invokedynamic test (Lorg/rusherhack/client/impl/C_1842E9;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_1842E9.lambda$new$2 (Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;)Z, (Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;)Z ]
      // 1e4: ldc2_w -5004290434356974425
      // 1e7: lload 2
      // 1e8: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ed: new org/rusherhack/client/api/ui/window/content/component/ButtonComponent
      // 1f0: dup
      // 1f1: ldc_w "#"
      // 1f4: ldc2_w -5003870497999288467
      // 1f7: lload 2
      // 1f8: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: aload 6
      // 1ff: dup_x1
      // 200: invokedynamic run (Lorg/rusherhack/client/impl/C_1842E9;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_1842E9.lambda$new$3 ()V, ()V ]
      // 205: invokespecial org/rusherhack/client/api/ui/window/content/component/ButtonComponent.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/lang/String;Ljava/lang/Runnable;)V
      // 208: dup
      // 209: astore 7
      // 20b: aload 6
      // 20d: invokedynamic test (Lorg/rusherhack/client/impl/C_1842E9;)Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/C_1842E9.lambda$new$4 (Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;)Z, (Lorg/rusherhack/client/api/ui/window/content/component/ButtonComponent;)Z ]
      // 212: ldc2_w -5004290434356974425
      // 215: lload 2
      // 216: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21b: aload 7
      // 21d: aload 5
      // 21f: dup_x1
      // 220: aload 0
      // 221: ldc2_w -5004814720616478551
      // 224: lload 2
      // 225: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: ldc2_w -5004814720616478551
      // 22d: lload 2
      // 22e: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 233: new org/rusherhack/client/api/ui/window/view/SimpleView
      // 236: dup
      // 237: new java/util/ArrayList
      // 23a: aload 6
      // 23c: dup_x1
      // 23d: dup
      // 23e: pop2
      // 23f: dup
      // 240: invokespecial java/util/ArrayList.<init> ()V
      // 243: invokespecial org/rusherhack/client/api/ui/window/view/SimpleView.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 246: astore 0
      // 247: new org/rusherhack/client/api/ui/window/view/SplitView
      // 24a: dup
      // 24b: sipush 4312
      // 24e: ldc2_w 8651760416349672258
      // 251: lload 2
      // 252: lxor
      // 253: pop2
      // 254: pop
      // 255: ldc_w "l`syk"
      // 258: ldc2_w -5003870497999288467
      // 25b: lload 2
      // 25c: invokedynamic E (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 261: aload 6
      // 263: dup
      // 264: ldc2_w -5003604276053115305
      // 267: lload 2
      // 268: invokedynamic Ï (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_140718; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26d: aload 5
      // 26f: ldc2_w 20.0
      // 272: aload 6
      // 274: ldc2_w -5001389188233646989
      // 277: lload 2
      // 278: invokedynamic Ï (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_86236B; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27d: invokespecial org/rusherhack/client/api/ui/window/view/SplitView.<init> (Ljava/lang/String;Lorg/rusherhack/client/api/feature/window/Window;Lorg/rusherhack/client/api/ui/window/view/WindowView;Lorg/rusherhack/client/api/ui/window/view/WindowView;DLorg/rusherhack/client/api/ui/window/view/WindowView;)V
      // 280: aload 0
      // 281: dup_x1
      // 282: aload 1
      // 283: ldc2_w -5004814720616478551
      // 286: lload 2
      // 287: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28c: ldc2_w -5004814720616478551
      // 28f: lload 2
      // 290: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: new org/rusherhack/client/api/ui/window/content/ComboContent
      // 298: dup
      // 299: aload 6
      // 29b: invokespecial org/rusherhack/client/api/ui/window/content/ComboContent.<init> (Lorg/rusherhack/client/api/feature/window/Window;)V
      // 29e: dup
      // 29f: aload 6
      // 2a1: dup_x1
      // 2a2: ldc2_w -5003604276053115305
      // 2a5: lload 2
      // 2a6: invokedynamic Ï (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_140718; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: ldc2_w -5002174342101644509
      // 2ae: lload 2
      // 2af: invokedynamic s (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b4: ldc2_w -5003072793258162022
      // 2b7: lload 2
      // 2b8: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bd: ldc2_w -5001389188233646989
      // 2c0: lload 2
      // 2c1: invokedynamic Ï (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_86236B; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2c6: ldc2_w -5002705319505330699
      // 2c9: lload 2
      // 2ca: invokedynamic s (JJ)Lorg/rusherhack/client/api/ui/window/content/ComboContent$AnchorSide; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2cf: ldc2_w -5003072793258162022
      // 2d2: lload 2
      // 2d3: invokedynamic f (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d8: new org/rusherhack/client/api/ui/window/view/TabbedView
      // 2db: aload 6
      // 2dd: dup
      // 2de: pop2
      // 2df: dup
      // 2e0: aload 6
      // 2e2: dup_x2
      // 2e3: aload 0
      // 2e4: ldc2_w -5002017703343264604
      // 2e7: lload 2
      // 2e8: invokedynamic E (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ed: invokespecial org/rusherhack/client/api/ui/window/view/TabbedView.<init> (Lorg/rusherhack/client/api/feature/window/Window;Ljava/util/List;)V
      // 2f0: putfield org/rusherhack/client/impl/C_1842E9.Ɩ Lorg/rusherhack/client/api/ui/window/view/WindowView;
      // 2f3: iload 4
      // 2f5: ifeq 329
      // 2f8: ldc2_w -5004029374440132291
      // 2fb: lload 2
      // 2fc: invokedynamic E (JJ)Z bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: ifeq 31f
      // 304: goto 311
      // 307: ldc2_w -5004708032886577901
      // 30a: lload 2
      // 30b: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 310: athrow
      // 311: bipush 0
      // 312: goto 320
      // 315: ldc2_w -5004708032886577901
      // 318: lload 2
      // 319: invokedynamic E (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 31e: athrow
      // 31f: bipush 1
      // 320: ldc2_w -5004234862282046595
      // 323: lload 2
      // 324: invokedynamic E (ZJJ)V bsm=org/rusherhack/client/impl/C_1842E9.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 329: return
   }

   @Override
   public WindowView getRootView() {
      long var1 = c ^ 107408512268054L;
      long var10001 = 3563227755037742272L;
      return this.Ɩ;
   }

   @Override
   public boolean shouldSerialize(boolean var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public static void Ĥ(boolean var0) {
      Ձ = var0;
   }

   public static boolean İ() {
      return Ձ;
   }

   public static boolean Д() {
      boolean var0 = İ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw e(var1);
      }
   }

   static {
      long var20 = c ^ 32830420096738L;
      j();
      long var10001 = 1189305312009944550L;
      Ĥ(false);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[4];
      int var16 = 0;
      String var15 = " \u0001\u0000ê~)¾á[bx¬\u0091÷Y\"c8¸\u008d>à/÷D\fDoñ.4^_²÷u9®ùM bêðIã¥í¤«Vu#ðÇ\u0010U÷MOmçtë¨¿\u009f1? shæ";
      int var17 = " \u0001\u0000ê~)¾á[bx¬\u0091÷Y\"c8¸\u008d>à/÷D\fDoñ.4^_²÷u9®ùM bêðIã¥í¤«Vu#ðÇ\u0010U÷MOmçtë¨¿\u009f1? shæ".length();
      char var14 = '(';
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var15.substring(++var23, var23 + var14);
         byte var27 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var24.getBytes("ISO-8859-1"));
            String var34 = f(var19).intern();
            switch (var27) {
               case 0:
                  var18[var16++] = var34;
                  if ((var23 += var14) >= var17) {
                     e = var18;
                     p = new String[4];
                     Cipher var1;
                     var10000 = var1 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var2 = 1; var2 < 8; var2++) {
                        var10003[var2] = (byte)((int)(var20 << var2 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var0 = new long[2];
                     int var4 = 0;
                     String var5 = "tâ\u0014'°R\u0015Uz9½N\u008f\u000f\u000e<";
                     int var6 = "tâ\u0014'°R\u0015Uz9½N\u008f\u000f\u000e<".length();
                     byte var3 = 0;

                     do {
                        byte var31 = var3;
                        var3 += 8;
                        byte[] var7 = var5.substring(var31, var3).getBytes("ISO-8859-1");
                        int var32 = var4++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte[] var10 = var1.doFinal(
                           new byte[]{
                              (byte)((int)(var8 >>> 56)),
                              (byte)((int)(var8 >>> 48)),
                              (byte)((int)(var8 >>> 40)),
                              (byte)((int)(var8 >>> 32)),
                              (byte)((int)(var8 >>> 24)),
                              (byte)((int)(var8 >>> 16)),
                              (byte)((int)(var8 >>> 8)),
                              (byte)((int)var8)
                           }
                        );
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var39 = -1;
                        var0[var32] = var10004;
                     } while (var3 < var6);

                     Ϟ = (int)var0[0];
                     Ɔ = (int)var0[1];
                     return;
                  }

                  var14 = var15.charAt(var23);
                  break;
               default:
                  var18[var16++] = var34;
                  if ((var23 += var14) < var17) {
                     var14 = var15.charAt(var23);
                     continue label45;
                  }

                  var15 = "Å\u0011\u008bÂkÙ+ýi\u0013\u0098R\u0010ú$\u009b\u0010\u007föCq4ø{»|\u009f\u0088r!I\u00840";
                  var17 = "Å\u0011\u008bÂkÙ+ýi\u0013\u0098R\u0010ú$\u009b\u0010\u007föCq4ø{»|\u009f\u0088r!I\u00840".length();
                  var14 = 16;
                  var23 = -1;
            }

            var24 = var15.substring(++var23, var23 + var14);
            var27 = 0;
         }
      }
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }

   private static String f(byte[] var0) {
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

   private static String d(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31001;
      if (p[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])q.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_1842E9", var10);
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
         p[var5] = f(((Cipher)var4[0]).doFinal(var9));
      }

      return p[var5];
   }

   private static Object d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_1842E9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int K(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (s[var4] != null) {
         return var4;
      } else {
         Object var5 = r[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 35;
               case 2 -> 1;
               case 3 -> 45;
               case 4 -> 13;
               case 5 -> 22;
               case 6 -> 48;
               case 7 -> 56;
               case 8 -> 8;
               case 9 -> 15;
               case 10 -> 20;
               case 11 -> 63;
               case 12 -> 4;
               case 13 -> 24;
               case 14 -> 11;
               case 15 -> 33;
               case 16 -> 6;
               case 17 -> 36;
               case 18 -> 40;
               case 19 -> 38;
               case 20 -> 41;
               case 21 -> 61;
               case 22 -> 7;
               case 23 -> 62;
               case 24 -> 29;
               case 25 -> 16;
               case 26 -> 0;
               case 27 -> 12;
               case 28 -> 34;
               case 29 -> 55;
               case 30 -> 32;
               case 31 -> 9;
               case 32 -> 19;
               case 33 -> 5;
               case 34 -> 21;
               case 35 -> 58;
               case 36 -> 46;
               case 37 -> 26;
               case 38 -> 52;
               case 39 -> 50;
               case 40 -> 57;
               case 41 -> 49;
               case 42 -> 39;
               case 43 -> 60;
               case 44 -> 14;
               case 45 -> 23;
               case 46 -> 54;
               case 47 -> 53;
               case 48 -> 18;
               case 49 -> 30;
               case 50 -> 10;
               case 51 -> 47;
               case 52 -> 25;
               case 53 -> 2;
               case 54 -> 51;
               case 55 -> 44;
               case 56 -> 3;
               case 57 -> 42;
               case 58 -> 27;
               case 59 -> 43;
               case 60 -> 37;
               case 61 -> 59;
               case 62 -> 17;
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

            s[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void j() {
      r[0] = "7p|u&\u0004+j~)<\u0010;i588\u0018=lou=\u001c(n5ɸ";
      r[1] = boolean.class;
      s[1] = "java/lang/Boolean";
      r[2] = "Ho_VA\"HoH\nM-R$H\u0014M8UU\u001aM\u001d";
      r[3] = "\u0013\rY\u001a\u0012y\u000f\u0017[F\bm\u001f\u0014\u0010W\fe\u0019\u0011J\u001a\u0001|\u0015QK]N{\u0015\u0011Z[\u0017\"\n\u0016[CN@\u0015\fJb\ti\u000b";
      r[4] = "Y\n\u001c6vdE\u0010\u001ejlpU\u0013U{hxS\u0016\u000f6ea_V\u000eq*f_\u0016\u001fws?U\u0017\u0015la\u007fBV7qwe\u007f\f\u001euG~X\f\u001evp";
      r[5] = "\\Hl\u001f\u0000c@RnC\u001awPQ%R\u001e\u007fVT\u007f\u001f\u001b{CV%K";
      r[6] = "a\u001dz9g|}\u0007xe}hm\u00043ty`k\u0001i9|d~\u00033Υ";
      r[7] = "\u000f?R=Z\u001a\u0013%Pa@\u000e\u0003&\u001bpD\u0006\u0005#A=A\u0002\u0010!\u001bʦ";
      r[8] = void.class;
      s[8] = "java/lang/Void";
      r[9] = "\u0010B#^\u0015\u0018\fX!\u0002\u000f\f\u001c[j\u0013\u000b\u0004\u001a^0^\u0006\u001d\u0016\u001e7\t\u0014\u0019\u001a]j90\u0004\u0011T+\u0007*\f\u0011Q#\u0015\u0015";
      r[10] = "ZxK\nc\u0011FbIVy\u0005Va\u0002G}\rPdX\np\u0014\\$JAp\u0010@xI\nf\r[nCS?3\\dHKf";
      r[11] = "vs+\u001dm;ji)Aw/zjbPs'|o8\u001d~>p/\u001eFl&|s\u0004R|%XQ\u0005";
      r[12] = "+Q\u0019\fda7K\u001bP~u'HPAz}!M\n\f\u007fy4OPҴ";
      r[13] = "whRs\u001a9i`H<x%n}";
      r[14] = "\t\u0007_z4\r\u0015\u001d]&.\u0019\u0005\u001e\u00167*\u0011\u0003\u001bLz'\b\u000f[M=h\u000f\u000f\u001b\\;1V\u0005\u001aV #\u0016\u0012[[;+\b\t\u001b]:2V2\u0010@ \u0000\u0011\u0003\u0019\\\u0017)\u0015\u0016\u001aV1(\f";
      r[15] = "\u0003{\u0018Xn\u007f\bt\t\u0017\u0013g\u001bs\u0000^";
      r[16] = "o|\u001c\rZBqt\u0006B=C`o\u000b\u0018\u001bE";
      r[17] = "E\u0012\u0019lsSN\u001d\b#\u0012]E\u0016\fy";
      r[18] = "k>!C\u0015iw$#\u001f\u000f}g'h\u000e\u000bua\"2C\u000eqt hլ";
      r[19] = "{#{SX\bg9y\u000fB\u001cw:2\u001eE\u000fq\u007fo\u0018^\t}?{Sy\u0018`%u\u0013M";
      r[20] = "\u0004fw\n\u0004w\u001anmEim\u0002kd\b^k\u0001i";
      r[21] = "V_IH\u001ajJEK\u0014\u0000~ZF\u0000\u0005\u0007m\\\u0003]\u0003\u001ckPCIH$vJY}\u0003\u001ckPCI";
      r[22] = "bN(h\u00188~T*4\u0002,nWa%\u0006$hR;h\u000b=d\u0012:/D:dR+)\u001dc{U*1D\u0001dO;\u0010\u0003(z\u0018\f)\u00068`R";
      r[23] = "+\u000b|s\u0011\u00137\u0011~/\u000b\u0007'\u00125>\u000f\u000f!\u0017os\n\u000b4\u00155в";
      r[24] = "(C\f8M\u0004#L\u001dw \u0000#P)<\u0012\u001d'L\u0019<";
      r[25] = "X\u0010\u0002nnQD\n\u00002tET\tK#pMR\f\u0011n}T^L\u00104uHDL\n\"vAT\u0016\u0016nHAO\u0016#)yHS";
      r[26] = "w\u001bO2^/i\u0013U}\u0016/s\u0019M:\u001f439V=\u0003/p\u001fK";
      r[27] = "8:=\f\u007f9$ ?Pe-4#tAa%2&.\fl<>f/K#;>&>Mzb!!?U#\u001f>%*Nh\u001a>--";
      r[28] = "A\u0005Q^GE]\u001fS\u0002]QM\u001c\u0018\u0013YYK\u0019B^T@GYC\u0019\u001bGG\u0019R\u001fB\u001eX\u001eS\u0007\u001bcG\u001aF\u001cPfG\u0012ATcU\\\u0003_\u0013T\\o\u001b_\u0017[]K\u0019B";
      r[29] = "gm_?UpyeEp8ja`L=\u000flbbZ";
      r[30] = "s\u0013\u0010\u0014\u0011Ao\t\u0012H\u000bU\u007f\nYY\u000f]y\u000f\u0003\u0014\u0002DuO\u0002SMCu\u000f\u0013U\u0014\u001a\u007f\u000e\u0019N\u0006ZhO4U\u000eVs\"\u0018T\u0017Qr\u0015";
      r[31] = "gT\u0000G\u000e\u0011{N\u0002\u001b\u0014\u0005kMI\n\u0010\rmH\u0013G\u001d\u0014a\b\u0012\u0000R\u0013aH\u0003\u0006\u000bJkI\t\u001d\u0019\n|\b0\u0000\u0012\u0000gQ$\u0006\u0012\u0010mH\u0013";
      r[32] = "\u0010\"\u001e}UQ\f8\u001c!OE\u001c;W0KM\u001a>\r}FT\u0016~\f:\tS\u0016>\u001d<P\n\u001c?\u0017'BJ\u000b~:<JF\u0010\u0013\u0016=SA\u0011$]\u0012IG\u0017?\u000b\u0000N@\u001a";
      r[33] = "j3S\u00148nv)QH\"zf*\u001aY&r`/@\u0014+kloASdll/PU=5s(QMdLl/PU=Ml$C";
      r[34] = "\u0000{G\u0003l2\u001caE_v&\fb\u000eNr.\ngT\u0003\u007f7\u0006'UD00\u0006gDBii\ffNY{)\u001b'CBs7\u0000gECji-|TYq),fM]q)\ngT";
      r[35] = "w\u001c!V=ai\u0014;\u0019uas\u001e#^|z3-%Rw}~\u001c#R";
      r[36] = "aeH<c3}\u007fJ`y'm|\u0001q}/ky[<x+~{\u0001`t(jr]<ɼ";
      r[37] = "\f@M\u001c\\'\u0010ZO@F3\u0000Y\u0004QB;\u0006\\^\u001cO\"\n\u001c_[\u0000%\n\\N]Y|\u0015[OE\u0000\u0001\n_Z^K\u0004\nW]\u0016o>\nUD_K<\u0017";
      r[38] = "\bEl\u001fh\\\u0014_nCrH\u0004\\%Rv@\u0002Y\u007f\u001f{Y\u000e\u0019L]uK\u0006[x";
      r[39] = "%d+\u0016\n[%d<J\u0006T?/<T\u0006A8^l\tW";
      r[40] = "tGpSl?tDrTV9.C6G\u000e52Y5*h 2N \u00120j3\u001dM\u0017371NsW06%$";
      r[41] = "?|gN\u0017yz\u007fcXg~hazH\u001b\u00048\u007fxI\r:x|y]g";
      r[42] = "{w~\u000eHa#?z\u0005'~'{\u0018VCl'\u0007/^@z8m$R\u001cqJ";
      r[43] = "J}Z6$_M6MaYXE0|5#_I'K<\u0010GI#D=4ETL@7(S\u0010)F$`](qG=\"I\u00161D<6#";
      r[44] = " \u0001t\u000b,{+Ws\nQ\u007f*\u0004\u000f\b#/}\u0005n\t l4h2\t4m,Vr\n5yF";
      r[45] = ">7g\\\u000eHf\u007fcWaWb;\u0003\u0000\u0011DA&2\t\r8o=\"\u001c\u0003Jb*b\u0002a";
      r[46] = "Z9\r1\u000eg\\*E?6Iu\u0010 \fl\u0002Z9\r1\u000eg\\*E?";
      r[47] = "j#&M*^x#|3vo=:|Zk\u0010b*4\u000e\u001bVtz%Cd\td2q3";
      r[48] = "'z\u001e\u0011DI*)GG-\\q]\u001b\u0005G_zZ\u0018\u0019FX\u0017,\u0019\u001dVQ)l\u001a\u001cB;";
      r[49] = "7uaE\u0010`;scB-jztt\u0012Ql|\u0019dF\u0010e>#p\u0016\u001dr\u0006";
      r[50] = "RZ`%\u0012K\u0003RxbnRCFc4\u0012TE+s`S]\u0007\u0011g0^J?";
      r[51] = "\u000eL\u0011KM0\u0003\u001fH\u001d$-S[:Y\u007f>DF\u0015M$,WE\u0017D_&CW\u001e\"M#YL\u0001HF/\u0005Gs";
      r[52] = "\u0017c\u0016?\u0006\u0015\u0002{S~zƐ{&T-K\u0012\u0019.\u0002\"\ntFz\f<\u0010J\u0006y\r(z";
      r[53] = "tt>\u0005\\Ip.9\u001f-S~7\u0019\u0002@Dr (\u0004@(t+~\u001dKUb*\u007f\u0005-\u0015v.:\u0012\u0013Uu/.x";
      r[54] = "<v!\u00068wyu%\u0010Hekl\u0000\u0017,gml6\u0016\tvku[At3;-`\u000b$4v\u0010";
      r[55] = "\\\u0016\u0004gmI\r\u001e\u001c \u0011ZV\u0001\u0001vpWJg\u0016!l\u0000\u000b\u0007Bzs\n1^@u WSV\u0016za1";
      r[56] = "ZI`ifOHI:\u0017ƶ~[O5w<\u0013]]h*";
      r[57] = "=\u001bQ_\u0014o(\u0003\u0014\u001ehԏQ^\u0013MYh3VEB\u0018\u000e";
      r[58] = "ez\u0006\u0006F\u0014 y\u0002\u00106\u00062`7\u001dR\u0014:z\u0007z\u0007\u00050\"A\u0011\u000b\u00032%|";
      r[59] = "2>Uv:~&\u007fF#UɢJlX\u007f>5 gT#5G#d^s'-(h\u0002xU";
      r[60] = "%\u001d5V?\u001f`\u001b3AQ\n~;*A;\tu<)]:\u000e\u0018J(Y*\u0007&\n+X>m";
      r[61] = "?\fc\u000fIM-\f9qդ|hXc@\u001e\u001e`\u000el\u0001";
      r[62] = "\u001bn:\u00006S\u0010bf\u000bDE\u0015K:\u0014)C9f&\u0006DP\u0013h6\u0019.[\u001f4=k";
      r[63] = "|z[sFtnz\u0001\rŖE.\u007f@5\u0018uhs\fs";
      r[64] = "kY=]~5`UaV\f>yr>_j<\u0002\u0001g\\=9`\t1S|_";
      r[65] = "|\u000f\u00159\u0005Nn\u000fOGШ\u007f+[\u0015vR\u001d#\r\u001a74";
      r[66] = "DS_D`(VS\u0005:ǌ\u0019\u001bVZ\u0004lr\u0017PX\u0003";
      r[67] = "?h\u0006{y\u00122\u007fFe\u001b\u001b2n0m}\u001b\"w\u0016p\u001b\u0001n*Br+]\"}\u0018\n&\u0005:i\u00114f\u0006;}{";
      r[68] = "dL\u0012lt\"vLH\u0012Ɲ\u0013;I\u0017,xx7O\u0015+";
      r[69] = "7UV\u000e0\u0015,[\t^\u0001T%\u0003ZT{H2\u0004CYmk5\u001eM40C;[\f_<E9\\1\u0005m@jXZ\tkBme";
      r[70] = "\u0013\u001fe\u0017+~\u0006@k\u0018\u001al\u001bO\u0010A|y\u001aE'&~wN\u00186G\u007ft\rQ[\u001b\u007f`\fIe[|a\u0018#";
      r[71] = "Y\u00058\u000ep\fLZ6\u0001A\u001eQUMX'\u000bP_z?%\u0005\u0004\u0002k^$\u0006GK\u0006Zp\u001dY[<]zN]9;Z$\fW\u0007{Y%\u0018=";
      r[72] = "\u001995Tm%\u000b9o*Թ\u0014F g\u001b3d\u001ehc\u0010";
      r[73] = "8\u0005S:|\n,U^-DV?H\u0012T/\u000e/\tT4{U0\u0003n";
      r[74] = "^\u0010Eq2\rY\u001a\u0016uPmznoIPR\nKKwjU\u0000\u0018O";
      r[75] = "h}Bxyn>rF6\u001aԊ\u0003a\u0005vb/bt\u001d3#S";
      r[76] = "\u0002U:`3.\u0000T{u\u000f \u0013U1ys&\u00158!-2/W\u00025}?8o";
      r[77] = "[Ako\u000fiIA1\u0011ĒX\f\u0015k X:\u0004Cda>ePMz{\u0000%SLn\u0011";
      r[78] = ":y,8bS.)!/Z\t9?W;*\u0015P},<k\u000f2uz3*i";
      r[79] = "vR\f\u0019\n$zT\u000e\u001e7$#S\n]7r\"[\u0018M\t2!Z\f'";
      r[80] = "\"F)[.\"0Fs%ħ\u0013u\u0012)\u0014yq}D&U\u001f";
      r[81] = "TVAezoAFDh\u001fJajeJE\u0001TVAezoAFDh";
      r[82] = "|V\u0019K(lpP\u001bL\u0015n!Vv\u001e+z|\u0000\u0016Jpev:OH\u007f6+XG\u001epwM";
      r[83] = "fIOk]EaC\u001co?;N6y\u000fZNi\u001cG5]D:\u0018";
      r[84] = "\b9Qm-s\u0004?Sj\u0010\u007fWUUmm)\u00035\u00016r#9dR<.%RhT>)\u0018";
      r[85] = "BB\u0003L}&PBY2ǒ\u0017JB\u0012U1zA\u0014\u0015T";
      r[86] = "99h\"a@254)\u0013A7>s rL+Xopt\u0011>?a9/LPa2#\"L2id,c*";
      r[87] = "z|\u001cs\u001f$.;\u001e(\"6'=>rD5->$zD0%,\u001b\u0013\u001c:w8[~\u001c9u?a";
      r[88] = "<l&F:\fyj QT\u0011lz\u0017W\u000f\u0002{g8CT\u0010hd:J/\u001a|v3,=\u001ffm,F6\u0013:f^";
      r[89] = "],jrKL\f$r57[]!KmLOQ7wgzP]8~lKO00~{G\b_2\u007f:R4";
      r[90] = "j\u001e\u001ax\u001e\u007f.\u001c\u0004v`uxs\u0019x\u001et+\rRu\u0005~";
      r[91] = "\u00061\bC3\"\u0001z\u001f\u0014N%\t|9I/1\u0002e\u001dK2^\u001cz\bO+0\tj\rBNc\u0001e\u000bGp#\u0002d\u001f-";
      r[92] = "Te\\\u0000.dFe\u0006~ïU\u0001p\u000e\u0019t0GjVF";
   }

   private static Class L(long var0, long var2) {
      Class var5 = null;
      int var4 = K(var0, var2);
      Object var6 = r[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(s[var4]);
            r[var4] = var5;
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = s[var4];
         int var7 = var6.indexOf(8);
         Class var8 = L(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = L(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = s(var12, var10, var11);
            if (var13 != null) {
               r[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = t(var14[var15], var10, var11);
                  if (var13 != null) {
                     r[var4] = var13;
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
               var12 = L(1238016805271247L, 0L);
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
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = s[var4];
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
               r[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = L(1238016805271247L, 0L);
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
                     r[var4] = var19;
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
               var23 = L(1238016805271247L, 0L);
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
         if (var8 != 207 && var8 != 219 && var8 != 's' && var8 != 197) {
            var11 = N(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'f') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'E') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = M(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 219) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 's') {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("j".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_1842E9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
