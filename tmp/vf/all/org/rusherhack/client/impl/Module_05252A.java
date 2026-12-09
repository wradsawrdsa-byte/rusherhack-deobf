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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1309;
import net.minecraft.class_151;
import net.minecraft.class_238;
import net.minecraft.class_243;
import org.rusherhack.client.џ;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.system.IFieldRegistry$Accessor;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.utils.RotationUtils;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_05252A extends ToggleableModule {
   public static Module_05252A Ũ;
   private final Setting_68FECE ϣ;
   private final NumberSetting<Integer> Ҥ;
   private class_1309 Ƈ;
   private float[] ȶ;
   private static final long a = C_D10D50.a(8492476953515200032L, -2884623221452108458L, MethodHandles.lookup().lookupClass()).a(199051747754576L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[92];
   private static final String[] i = new String[92];

   public Module_05252A() {
      long var1 = a ^ 105104850083021L;
      short var10003 = 19059;
      long var10004 = 3826603573039249184L ^ var1;
      short var13 = 26564;
      long var10005 = 3211504306754886289L ^ var1;
      var10005 = -2195603897250460223L;
      super("BowAimbot", "Automatically aims your bow", ModuleCategory.COMBAT);
      Setting_68FECE var7 = new Setting_68FECE();
      boolean var19 = true;
      int var14 = 3 & 4;
      int var10006 = 4 ^ 5;
      long var28 = -2189292057520989550L;
      this.ϣ = var7.Є((boolean)var10006, (boolean)var14);
      short var16 = 30177;
      var10005 = 8427311661857704113L ^ var1;
      var10005 = -2189596092989061791L;
      short var23 = 1262;
      long var29 = 2368297610479663548L ^ var1;
      long var30 = -2190769753107866514L;
      var10006 = 3 & 4;
      int var10008 = 1;
      long var10007 = -2195668414529375369L;
      Integer var32 = var10006;
      int var33 = 2 & 5;
      boolean var10009 = true;
      long var35 = -2195668414529375369L;
      Integer var34 = var33;
      var10008 = (int)f;
      boolean var10010 = true;
      long var37 = -2195668414529375369L;
      this.Ҥ = new NumberSetting<>("Extrapolation", "How many ticks in the future to extrapolate", var32, var34, var10008);
      long var10001 = -2196333729830904540L;
      Ũ = this;
      long var10000 = -2189792095397686121L;
      C_95D639 var3 = d<"ó">(џ.π, -2190567199544489038L, var1);
      short var4 = 17496;
      long var10002 = 3489771496327330057L ^ var1;
      var10002 = -2189596092989061791L;
      IFieldRegistry$Accessor var8 = this::į;
      var10004 = -2190474074664305832L;
      var3.registerField(this, "target", (String)var8);
      int var9 = 1;
      Setting[] var5 = new Setting[2];
      var9 = (boolean)1;
      var9 = 3 ^ 3;
      boolean var24 = true;
      var10005 = -2195797614713960113L;
      var5[var9] = this.ϣ;
      var9 = 5 >> 2;
      int var26 = 5 >> 2;
      var10005 = -2195938173930249430L;
      var5[var9] = this.Ҥ;
      d<"ó">(this, var5, -2189930568872438530L, var1);
   }

   public float[] Ώ() {
      long var1 = a ^ 64043178528296L;
      long var10001 = 3703039204735048417L;
      return this.ȶ;
   }

   public boolean ǘ() {
      long var1 = a ^ 71293001532094L;

      try {
         long var4 = 4608779328567891575L;
         if (this.ȶ != null) {
            int var5 = 2 ^ 3;
            return (boolean)(2 ^ 3);
         }
      } catch (class_151 var3) {
         long var10001 = 4605350455147771874L;
         throw a(var3);
      }

      boolean var10002 = true;
      return false;
   }

   public class_1309 į() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_05252A.a J
      // 03: ldc2_w 28986903475497
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -8612004728158097686
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 11: astore 3
      // 12: aload 0
      // 13: aload 3
      // 14: ifnonnull 44
      // 17: ldc2_w -8612146704904510993
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 20: ifeq 4e
      // 23: goto 33
      // 26: ldc2_w -8611402159225208715
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: goto 44
      // 37: ldc2_w -8611402159225208715
      // 3a: lload 1
      // 3b: pop2
      // 3c: pop2
      // 3d: checkcast net/minecraft/class_151
      // 40: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 43: athrow
      // 44: ldc2_w -8611131126723705442
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: getfield org/rusherhack/client/impl/Module_05252A.Ƈ Lnet/minecraft/class_1309;
      // 4d: areturn
      // 4e: aconst_null
      // 4f: areturn
   }

   private class_1309 Һ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_05252A.a J
      // 003: ldc2_w 120694943624455
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 9
      // 00b: aconst_null
      // 00c: astore 10
      // 00e: ldc2_w 100.0
      // 011: dstore 5
      // 013: bipush 5
      // 014: bipush 3
      // 015: ishr
      // 016: bipush 1
      // 017: dup
      // 018: pop2
      // 019: istore 7
      // 01b: ldc2_w -8047241166530349372
      // 01e: lload 1
      // 01f: pop2
      // 020: pop2
      // 021: invokestatic org/rusherhack/client/impl/Module_9862F5.ƒ ()[I
      // 024: bipush 2
      // 025: bipush 5
      // 026: iand
      // 027: bipush 1
      // 028: dup
      // 029: pop2
      // 02a: istore 8
      // 02c: ldc2_w -8048457462975229673
      // 02f: lload 1
      // 030: pop2
      // 031: pop2
      // 032: invokestatic org/rusherhack/client/api/utils/WorldUtils.getEntities ()Ljava/util/List;
      // 035: ldc2_w -8047446755341913398
      // 038: lload 1
      // 039: pop2
      // 03a: pop2
      // 03b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 040: astore 0
      // 041: astore 3
      // 042: aload 0
      // 043: ldc2_w -8046983596819740697
      // 046: lload 1
      // 047: pop2
      // 048: pop2
      // 049: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 04e: ifeq 28e
      // 051: aload 0
      // 052: ldc2_w -8047933213646480800
      // 055: lload 1
      // 056: pop2
      // 057: pop2
      // 058: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 05d: checkcast net/minecraft/class_1297
      // 060: dup
      // 061: astore 4
      // 063: aload 3
      // 064: ifnonnull 07f
      // 067: instanceof net/minecraft/class_1309
      // 06a: ifeq 042
      // 06d: goto 07d
      // 070: ldc2_w -8047843727333287845
      // 073: lload 1
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: aload 4
      // 07f: checkcast net/minecraft/class_1309
      // 082: astore 11
      // 084: aload 9
      // 086: ldc2_w -8048838639835252603
      // 089: lload 1
      // 08a: pop2
      // 08b: pop2
      // 08c: getfield org/rusherhack/client/impl/Module_05252A.ϣ Lorg/rusherhack/client/impl/Setting_68FECE;
      // 08f: aload 11
      // 091: ldc2_w -8047917117965714975
      // 094: lload 1
      // 095: pop2
      // 096: pop2
      // 097: checkcast net/minecraft/class_1297
      // 09a: invokevirtual org/rusherhack/client/impl/Setting_68FECE.f (Lnet/minecraft/class_1297;)Z
      // 09d: aload 3
      // 09e: ifnonnull 0ca
      // 0a1: ifne 0c5
      // 0a4: goto 0b4
      // 0a7: ldc2_w -8047843727333287845
      // 0aa: lload 1
      // 0ab: pop2
      // 0ac: pop2
      // 0ad: checkcast net/minecraft/class_151
      // 0b0: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b3: athrow
      // 0b4: aload 0
      // 0b5: goto 043
      // 0b8: ldc2_w -8047843727333287845
      // 0bb: lload 1
      // 0bc: pop2
      // 0bd: pop2
      // 0be: checkcast net/minecraft/class_151
      // 0c1: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c4: athrow
      // 0c5: aload 4
      // 0c7: instanceof net/minecraft/class_1657
      // 0ca: aload 3
      // 0cb: ifnonnull 144
      // 0ce: ifeq 142
      // 0d1: goto 0e1
      // 0d4: ldc2_w -8047843727333287845
      // 0d7: lload 1
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast net/minecraft/class_151
      // 0dd: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e0: athrow
      // 0e1: aload 4
      // 0e3: checkcast net/minecraft/class_1657
      // 0e6: astore 12
      // 0e8: aload 9
      // 0ea: ldc2_w -8048838639835252603
      // 0ed: lload 1
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: getfield org/rusherhack/client/impl/Module_05252A.ϣ Lorg/rusherhack/client/impl/Setting_68FECE;
      // 0f3: ldc2_w -8046679260225471247
      // 0f6: lload 1
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: invokevirtual org/rusherhack/client/impl/Setting_68FECE.ɚ ()Z
      // 0fc: aload 3
      // 0fd: ifnonnull 144
      // 100: ifeq 142
      // 103: goto 113
      // 106: ldc2_w -8047843727333287845
      // 109: lload 1
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast net/minecraft/class_151
      // 10f: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 112: athrow
      // 113: ldc2_w -8046499507464868815
      // 116: lload 1
      // 117: pop2
      // 118: pop2
      // 119: invokestatic org/rusherhack/client/api/RusherHackAPI.getRelationManager ()Lorg/rusherhack/client/api/system/IRelationManager;
      // 11c: aload 12
      // 11e: ldc2_w -8047218247910072370
      // 121: lload 1
      // 122: pop2
      // 123: pop2
      // 124: invokevirtual net/minecraft/class_1657.method_5477 ()Lnet/minecraft/class_2561;
      // 127: ldc2_w -8046071567985201875
      // 12a: lload 1
      // 12b: pop2
      // 12c: pop2
      // 12d: invokeinterface net/minecraft/class_2561.getString ()Ljava/lang/String; 1
      // 132: ldc2_w -8048053765557789622
      // 135: lload 1
      // 136: pop2
      // 137: pop2
      // 138: checkcast java/lang/String
      // 13b: invokeinterface org/rusherhack/client/api/system/IRelationManager.isEnemy (Ljava/lang/String;)Z 2
      // 140: istore 7
      // 142: iload 7
      // 144: aload 3
      // 145: ifnonnull 1c9
      // 148: ifne 195
      // 14b: goto 15b
      // 14e: ldc2_w -8047843727333287845
      // 151: lload 1
      // 152: pop2
      // 153: pop2
      // 154: checkcast net/minecraft/class_151
      // 157: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 15a: athrow
      // 15b: iload 8
      // 15d: aload 3
      // 15e: ifnonnull 1c9
      // 161: goto 171
      // 164: ldc2_w -8047843727333287845
      // 167: lload 1
      // 168: pop2
      // 169: pop2
      // 16a: checkcast net/minecraft/class_151
      // 16d: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 170: athrow
      // 171: ifeq 195
      // 174: goto 184
      // 177: ldc2_w -8047843727333287845
      // 17a: lload 1
      // 17b: pop2
      // 17c: pop2
      // 17d: checkcast net/minecraft/class_151
      // 180: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 183: athrow
      // 184: aload 0
      // 185: goto 043
      // 188: ldc2_w -8047843727333287845
      // 18b: lload 1
      // 18c: pop2
      // 18d: pop2
      // 18e: checkcast net/minecraft/class_151
      // 191: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 194: athrow
      // 195: ldc2_w -8046180937140297355
      // 198: lload 1
      // 199: pop2
      // 19a: pop2
      // 19b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 19e: ldc2_w -8048361729544219906
      // 1a1: lload 1
      // 1a2: pop2
      // 1a3: pop2
      // 1a4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1a7: aload 3
      // 1a8: ifnonnull 1ef
      // 1ab: aload 4
      // 1ad: ldc2_w -8049099427569264913
      // 1b0: lload 1
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: checkcast net/minecraft/class_1297
      // 1b6: invokevirtual net/minecraft/class_1309.method_6057 (Lnet/minecraft/class_1297;)Z
      // 1b9: goto 1c9
      // 1bc: ldc2_w -8047843727333287845
      // 1bf: lload 1
      // 1c0: pop2
      // 1c1: pop2
      // 1c2: checkcast net/minecraft/class_151
      // 1c5: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c8: athrow
      // 1c9: ifne 1dd
      // 1cc: aload 0
      // 1cd: goto 043
      // 1d0: ldc2_w -8047843727333287845
      // 1d3: lload 1
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: checkcast net/minecraft/class_151
      // 1d9: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1dc: athrow
      // 1dd: ldc2_w -8046180937140297355
      // 1e0: lload 1
      // 1e1: pop2
      // 1e2: pop2
      // 1e3: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1e6: ldc2_w -8048361729544219906
      // 1e9: lload 1
      // 1ea: pop2
      // 1eb: pop2
      // 1ec: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1ef: ldc2_w -8048277415535130295
      // 1f2: lload 1
      // 1f3: pop2
      // 1f4: pop2
      // 1f5: invokevirtual net/minecraft/class_1297.method_33571 ()Lnet/minecraft/class_243;
      // 1f8: aload 4
      // 1fa: ldc2_w -8048721067871320977
      // 1fd: lload 1
      // 1fe: pop2
      // 1ff: pop2
      // 200: invokevirtual net/minecraft/class_1297.method_73189 ()Lnet/minecraft/class_243;
      // 203: ldc2_w -8048560582332001830
      // 206: lload 1
      // 207: pop2
      // 208: pop2
      // 209: checkcast net/minecraft/class_243
      // 20c: invokevirtual net/minecraft/class_243.method_1022 (Lnet/minecraft/class_243;)D
      // 20f: dup2
      // 210: dstore 12
      // 212: aload 3
      // 213: ifnonnull 280
      // 216: dload 5
      // 218: dcmpg
      // 219: iflt 27e
      // 21c: goto 22c
      // 21f: ldc2_w -8047843727333287845
      // 222: lload 1
      // 223: pop2
      // 224: pop2
      // 225: checkcast net/minecraft/class_151
      // 228: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 22b: athrow
      // 22c: iload 7
      // 22e: aload 3
      // 22f: ifnonnull 288
      // 232: goto 242
      // 235: ldc2_w -8047843727333287845
      // 238: lload 1
      // 239: pop2
      // 23a: pop2
      // 23b: checkcast net/minecraft/class_151
      // 23e: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 241: athrow
      // 242: ifeq 286
      // 245: goto 255
      // 248: ldc2_w -8047843727333287845
      // 24b: lload 1
      // 24c: pop2
      // 24d: pop2
      // 24e: checkcast net/minecraft/class_151
      // 251: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 254: athrow
      // 255: iload 8
      // 257: aload 3
      // 258: ifnonnull 288
      // 25b: goto 26b
      // 25e: ldc2_w -8047843727333287845
      // 261: lload 1
      // 262: pop2
      // 263: pop2
      // 264: checkcast net/minecraft/class_151
      // 267: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 26a: athrow
      // 26b: ifne 286
      // 26e: goto 27e
      // 271: ldc2_w -8047843727333287845
      // 274: lload 1
      // 275: pop2
      // 276: pop2
      // 277: checkcast net/minecraft/class_151
      // 27a: invokestatic org/rusherhack/client/impl/Module_05252A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 27d: athrow
      // 27e: dload 12
      // 280: dstore 5
      // 282: aload 11
      // 284: astore 10
      // 286: iload 7
      // 288: istore 8
      // 28a: aload 3
      // 28b: ifnull 042
      // 28e: aload 10
      // 290: areturn
   }

   @Subscribe
   private void Ά(EventUpdate var1) {
      long var2 = a ^ 78738226711480L;
      long var10000 = -5265448406687690629L;
      int[] var11 = Module_9862F5.ƒ();
      d<"z">(this, null, -5265200423009109233L, var2);
      long var10003 = -5263675342162010255L;
      this.ȶ = null;
      int[] var4 = var11;

      label54: {
         label49: {
            try {
               var10000 = -5266657086522095670L;
               var13 = d<"ó">(d<"Ï">(Globals.mc, -5264334130683956159L, var2), -5265828502868943949L, var2);
               if (var4 != null) {
                  break label49;
               }

               if (!var13) {
                  return;
               }
            } catch (class_151 var8) {
               long var10001 = -5264854623985549596L;
               throw a(var8);
            }

            try {
               var10000 = -5266657086522095670L;
               var15 = d<"Ï">(Globals.mc, -5264334130683956159L, var2);
               if (var4 != null) {
                  break label54;
               }

               long var20 = -5266657086522095670L;
               var13 = d<"ä">(
                  d<"ó">(var15, d<"ó">(d<"Ï">(Globals.mc, -5264334130683956159L, var2), -5265955854762352352L, var2), -5263841896355359605L, var2),
                  -5265207411436969146L,
                  var2
               );
            } catch (class_151 var7) {
               long var19 = -5264854623985549596L;
               throw a(var7);
            }
         }

         if (!var13) {
            return;
         }

         d<"z">(this, d<"ó">(this, -5266191274440847123L, var2), -5265200423009109233L, var2);
         var15 = d<"Ï">(this, -5265200423009109233L, var2);
      }

      label39: {
         try {
            if (var4 != null) {
               break label39;
            }

            if (var15 == null) {
               return;
            }
         } catch (class_151 var6) {
            long var21 = -5264854623985549596L;
            throw a(var6);
         }

         var15 = d<"Ï">(this, -5265200423009109233L, var2);
      }

      class_238 var16 = d<"ó">(var15, -5264750909872267882L, var2);
      long var22 = -5265871094017665080L;
      class_243 var17 = var16.method_1005();
      class_1309 var23 = d<"Ï">(this, -5265200423009109233L, var2);
      var10003 = -5263742771304156065L;
      var10003 = -5264272909428037131L;
      Integer var10002 = this.Ҥ.getValue();
      var10003 = -5264848551056583872L;
      class_243 var10;
      class_243 var18 = var10 = d<"ä">(var17, var23, var10002, -5264589386030201226L, var2);
      var22 = -5266312066576982916L;
      float[] var9 = RotationUtils.getRotations(var18);
      int var25 = 3 >> 1;
      int var32 = 3 >> 1;
      int var10007 = 3 >> 1;
      double var10004 = (double)var9[3 >> 1];
      long var10005 = -5266657086522095670L;
      class_243 var36 = d<"ó">(d<"Ï">(Globals.mc, -5264334130683956159L, var2), -5264166949410050058L, var2);
      long var38 = -5263882699451992219L;
      var9[var25] = (float)(var10004 + var36.method_1022(var10) * -0.15F);
      long var26 = -5265488616681100262L;
      IRotationManager var27 = RusherHackAPI.getRotationManager();
      int var34 = 3 ^ 3;
      boolean var10006 = true;
      float var33 = var9[var34];
      var10007 = 5 >> 2;
      float var35 = var9[5 >> 2];
      var10005 = -5263410834836659182L;
      var27.updateRotation(var33, var35);
      long var28 = -5263675342162010255L;
      this.ȶ = var9;
   }

   static {
      b();
      long var5 = a ^ 132147894281324L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[5];
      int var12 = 0;
      String var11 = "õ\u0082ÚË¬FÕIv\u009d\u0006^\u0088\u0016pÅ\u0018¸Åç¯ô\u0016\b{6þà\u00079¸?\u0091N ;`_ôÚ5 \u0016·¢\rÎ\u0007ÐòðíoÄ\u0087N»\\Þ¿®&`\u00904P\u0004øï§NÙÔ[";
      int var13 = "õ\u0082ÚË¬FÕIv\u009d\u0006^\u0088\u0016pÅ\u0018¸Åç¯ô\u0016\b{6þà\u00079¸?\u0091N ;`_ôÚ5 \u0016·¢\rÎ\u0007ÐòðíoÄ\u0087N»\\Þ¿®&`\u00904P\u0004øï§NÙÔ["
         .length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while (true) {
         String var18 = var11.substring(++var17, var17 + var10);
         byte var10001 = -1;

         while (true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     b = var14;
                     c = new String[5];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -7672149853482856123L;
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
                     var10001 = -1;
                     f = var30;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "á]³t\u0099.\u0012ÀÔe!\u0097\u0084Ï\u0013\u0010ì[ß¼A·Mòzä0·DrÁnL´/Ó'CSVD>\u0093\u000b©ýÞ§ò#\u0083º;`\u0085\u0001¸\u009b\u0090\u001fúq½c\u001a5[ \u008aê|ï8(Ü\\Y\u0092\u0004\u009bô\"!>\u001d\u009dG<2?ù\tx«'\u0095µ\u0095\f§dÏ\u0003m\u009f]¥\u0019Ún\u000bOü;\u0016\u0010ú5y×J}'ø\u001b\u0092µÆð";
                  var13 = "á]³t\u0099.\u0012ÀÔe!\u0097\u0084Ï\u0013\u0010ì[ß¼A·Mòzä0·DrÁnL´/Ó'CSVD>\u0093\u000b©ýÞ§ò#\u0083º;`\u0085\u0001¸\u009b\u0090\u001fúq½c\u001a5[ \u008aê|ï8(Ü\\Y\u0092\u0004\u009bô\"!>\u001d\u009dG<2?ù\tx«'\u0095µ\u0095\f§dÏ\u0003m\u009f]¥\u0019Ún\u000bOü;\u0016\u0010ú5y×J}'ø\u001b\u0092µÆð"
                     .length();
                  var10 = 'H';
                  var17 = -1;
            }

            var18 = var11.substring(++var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7387;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_05252A", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = b[var5].getBytes("ISO-8859-1");
         c[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return c[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_05252A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = g[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 25;
               case 2 -> 21;
               case 3 -> 39;
               case 4 -> 28;
               case 5 -> 40;
               case 6 -> 38;
               case 7 -> 11;
               case 8 -> 54;
               case 9 -> 5;
               case 10 -> 45;
               case 11 -> 60;
               case 12 -> 26;
               case 13 -> 31;
               case 14 -> 13;
               case 15 -> 56;
               case 16 -> 16;
               case 17 -> 37;
               case 18 -> 63;
               case 19 -> 3;
               case 20 -> 48;
               case 21 -> 24;
               case 22 -> 22;
               case 23 -> 36;
               case 24 -> 52;
               case 25 -> 49;
               case 26 -> 12;
               case 27 -> 30;
               case 28 -> 43;
               case 29 -> 58;
               case 30 -> 9;
               case 31 -> 6;
               case 32 -> 50;
               case 33 -> 57;
               case 34 -> 7;
               case 35 -> 46;
               case 36 -> 1;
               case 37 -> 15;
               case 38 -> 59;
               case 39 -> 20;
               case 40 -> 8;
               case 41 -> 34;
               case 42 -> 14;
               case 43 -> 33;
               case 44 -> 17;
               case 45 -> 51;
               case 46 -> 42;
               case 47 -> 27;
               case 48 -> 44;
               case 49 -> 19;
               case 50 -> 61;
               case 51 -> 0;
               case 52 -> 4;
               case 53 -> 23;
               case 54 -> 35;
               case 55 -> 18;
               case 56 -> 29;
               case 57 -> 2;
               case 58 -> 32;
               case 59 -> 62;
               case 60 -> 53;
               case 61 -> 10;
               case 62 -> 41;
               default -> 55;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      g[0] = "@o6R=p\\u4\u000e'dLv\u007f\u001f#lJs%R.uF3\"\u0005<qJp\u007f5\u001dj[|%\u0015 kb|?\u001d(`]";
      g[1] = float.class;
      i[1] = "java/lang/Float";
      g[2] = void.class;
      i[2] = "java/lang/Void";
      g[3] = "\u001c\u0014\t\u0004e\u0013\u001c\u0014\u001eXi\u001c\u0006_\u001eFi\t\u0001.J\u001e>";
      g[4] = "\u0002$ m\u0013\u0006\u0002$71\u001f\t\u0018o7/\u001f\u001c\u001f\u001eeqHW";
      g[5] = ">NR@>\u000b>NE\u001c2\u0004$\u0005E\u00022\u0011#t\u0017Yj[";
      g[6] = "\u0000\u0005\u0016o\u0006}\u001c\u001f\u00143\u001ci\f\u001c_\"\u0018a\n\u0019\u0005o\u001de\u001f\u001b_ ";
      g[7] = "PY2\u0017\t\u001aLC0K\u0013\u000e\\@{Z\u0014\u001dZ\u0005&\\\u000f\u001bVE2\u00175\u001aRI0K(\nK_<W\u001c";
      g[8] = "8q";
      g[9] = "\r\\4\u00030}\r\\#_<r\u0017\u0017#A<g\u0010fr\u0019n";
      g[10] = double.class;
      i[10] = "java/lang/Double";
      g[11] = "o6.2K*o69nG%u}9pG0r\fi-\u0016";
      g[12] = "_K$i\u000b\u0011CQ&5\u0011\u0005SRm$\u0016\u0016U\u00170\"\r\u0010YW$i*\u0001DM*)\u001e";
      g[13] = "f\bf\n!_m\u0007wE@Qf\fs\u001f";
      g[14] = "[t$x\u00078[t3$\u000b7A?3:\u000b\"FNbeR";
      g[15] = "EteN\u0002<Yng\u0012\u0018(Im,\u0003\u001c OhvNѦ";
      g[16] = "\u000b!\u0014\u007f([\u000b!\u0003#$T\u0011j\u0003=$A\u0016\u001bQbu\u000b";
      g[17] = int.class;
      i[17] = "java/lang/Integer";
      g[18] = "Y\u0015;Fn\rY\u0015,\u001ab\u0002C^,\u0004b\u0017D/~]2";
      g[19] = "Xh)^D;Sg8\u0011#9Fl8Z\u0018";
      g[20] = "^$e{'GB>g'=SR=,69[T8v{4BXxw!<^BxP:!SE?m;\u0000FX:q";
      g[21] = "Rz";
      g[22] = ":<X\r4\u0005&&ZQ.\u00116%\u0011@*\u00190 K\r'\u0000<`JW/\u001c&`vW#\u001d\u0000:VO5";
      g[23] = boolean.class;
      i[23] = "java/lang/Boolean";
      g[24] = "a}Mz\u0018s}gO&\u0002gmd\u00047\u0006oka^z\u000bvg!x!\u0019nk}b5\tmO_c";
      g[25] = "\u0010g7aB>\f}5=X*\u001c~~,\\\"\u001a{$aY&\u000fy~Ǣ";
      g[26] = "\b2";
      g[27] = "\r\u001e\u001a% =\u0011\u0004\u0018y:)\u0001\u0007Sh>!\u0007\u0002\t%38\u000bB:g=*\u0003\u0000\u000e";
      g[28] = ">d\u001d\u000b\u0003\u0011>d\nW\u000f\u001e$/\nI\u000f\u000b#^X\u0017WO";
      g[29] = "\u001aI\u0010A\u0010!\u0006S\u0012\u001d\n5\u0016PY\f\u000e=\u0010U\u0003A\u000b9\u0005WYɨ";
      g[30] = "8\\\u0004pX?$F\u0006,B+4EM=F#2@\u0017pK:>\u0000\u0016*C&$\u000041X&3{\u00177F9";
      g[31] = "\u0014XR}9j\nPH2[v\rM";
      g[32] = "h\u000e:%]#t\u00148yG7d\u0017shC?b\u0012)%N&nR.r\\\"b\u0011sB}3k\u001d)b@8J\u001d3jH3u";
      g[33] = "\u0017uVh\u000fE\u001czG'r]\u000f}Nn";
      g[34] = "/t`W\u0019o1|z\u0018~n gwBXh";
      g[35] = "dE>\u001d,\u000bdE)A \u0004~\u000e)_ \u0011y\u007f{\u0005tU";
      g[36] = "}5wN`\u001a}5`\u0012l\u0015g~`\fl\u0000`\u000f1U;B";
      g[37] = "\u001f`\u0018Vg`\u0003z\u001a\n}t\u0013yQ\u001by|\u0015|\u000bVte\u0019<\u0019\u001dta\u0005`\u001aVxz\u0014g\u0013\u001d;A\u001fu\u0018\u0014pt\u0012~\u001a5zq\u0005~\u001a";
      g[38] = "\u001fL ]n0\u0003V\"\u0001t$\u0013Ui\u0010p,\u0015P3]u(\u0000RiǛ";
      g[39] = "3\u0004\"37b/\u001e o-v?\u001dk~)~9\u001813$g5X6d6c9\u001bkT\u0003~9\u001a!O p5\u00051o<3\u001d\u0015&x6d3\u0004";
      g[40] = "cIy\u0019\u0005c\u007fS{E\u001fwoP0T\u001b\u007fiUj\u0019\u0016fe\u0015xR\u0016byI{\u0019\u001ayhNrRY[c_k[\u0012UmO{P\u0018du";
      g[41] = "\u0012yA,U\u0005\u000ecCpO\u0011\u001e`\baK\u0019\u0018eR,F\u0000\u0014%@gF\u0004\byC,J\u001f\u0019~Jg\t=\u0012oSnB";
      g[42] = "9or3\u0014/\u0010Vn)\u0016s\nB~*]b\rQxo\u0000d\u0016Wt/\u0014/1Fi5\u001ao\u0005\u0018";
      g[43] = "Pn\u007fR\u007fTLt}\u000ee@\\w6\u001fbSZ2{\u0013`L^r|RlSXiu\u0019cU\u0011Ol\u000edOX_y\fyTMy";
      g[44] = "\u001c\u0012\u0014\u000b\u0015\f\u0000\b\u0016W\u000f\u0018\u0010\u000b]F\u000b\u0010\u0016\u000e\u0007\u000bи";
      g[45] = "0\bHcXt,\u0012J?B`<\u0011\u0001.Fh:\u0014[cKq6T](De:\b\u0001\tX`(7@)O";
      g[46] = "P\u00023;URW\u00142R\u0019D\u0001\u0012%?>[\u0011\u0012%3\u0003Zm\n`3]BU\u001c>*dMT\u001a`,\\[\n\u0003Yk\nZ\t\u001ch#\u000f\u0005\u001d{";
      g[47] = "\u0004s]r\u007f\u0000\u0004:\u0002-G\u001cS4\u0002++.\u0000p_sG\u001bX/\u0001p5C\u0004!\u0005L(\u0019Ss\t'zI\u000e#b";
      g[48] = "G\f}+-<GE\"t\u0015 \u0010K\"ry\u0012@\u0006s%\u0015~A\n|m(5\u0016\t3\u0015)x@T?ek:D\u000bB";
      g[49] = "\u001cf\n[3\u0016]?\u0011\u0004Rӑ d\u001cG6MG\"\b[>";
      g[50] = "m5R\u001aI8,lIE(ɭQgV\u001f\u0010l-kT\u0012P";
      g[51] = "\u001d\u0018q<us\\Ajc\u0014ϳ!Dc0nr\u0010M1#(";
      g[52] = "5,[3;lmpU7\u0007{:6\\7kIhq\u0005`6\u001ei{C=xx00\u0002+\u0007";
      g[53] = "\u0014bs,fm\u00197k!\u000f)\u00116d1H9x9p;~m\u0012;|91W\u0014bs,fm\u00197k!\u000f";
      g[54] = "?=8Dh\"urx\u001fX\u0000\u0003G\t3\u0004K?=8Dh\"urx\u001f";
      g[55] = "0?\u001c\u00199\u000bit]\u000fF\bcr\u0003\u0013*:76YNFS?q\u000e\u000b \nt0\u0018ty\rog\u0006\u0013x]71c";
      g[56] = "#^q2bK:\u0011-aRH-R\u0006l.F<O&qRC;B{j-\u001e}\u001er\n";
      g[57] = "$\u0019692Pg\u001d=`\n]z\rck]\n$Z;\u00070\b$^?~0A{\u0001";
      g[58] = "5\u00169\u001b@M4\u0004\u007fH'\u001ch\u0013_MC\u000eho0DW\u001d?V1^BB\u0005";
      g[59] = "\u0001\u0017\u000e\u0016M%\u0001^QIu9VPQO\u0019\u000b\u0000\u0017\f\u0017L\\\u0005\u001dNE\n:\\V\u000fSu";
      g[60] = "\"x\u0018{\rzc!\u0003$lű\u001e{_e\npu:\u0006~U";
      g[61] = "9\u0017KUV5?\u0006RE/\u0382PR\u0002XB86\u000bI\u0019TG:\n]\u0017B-?\u001cN\u0016/,9\u000bB\u001dE.5\t\r'\u0011v/\u0001LAH=n\u00173";
      g[62] = "\u001eK;\u0005G\u001b\u001e\u001d>\n~\u0001\u0000k>\u0006\u001b\u0011{C&\u0002\u0000_C\u001a$U\u001e`\u0014F5P\u0015\u000bF\u0016h\u0000~";
      g[63] = "~kS=!\u0010)*G5_\rt RWn\u000bi>\u0014no\u0011|a.";
      g[64] = ">->K$-7\u007f-\rNr]%2V- /}nX)\u001c2'9\n%w`wdZN";
      g[65] = "=\"\u0003)6\t|{\u0018vW\u000b\u0001v\u00016<\u00018w\u001b)5bjg\u0002$4[k}\u001d-W";
      g[66] = "=)8UV\u00190| X?B7e\fL[^<\u00199LXRks;@Z\u001dQ";
      g[67] = "\u0006fZg&4\u0003pIfK;\u0001|T0'\tQ0\u000efK7\u0007?\n;;#\u000b;ZW";
      g[68] = "*\u0015\u0006\n\u0010F~H\u0013U.]?/\u0014QAQ(*\u0010^V[\"uA\n\u0013_9\u0005\u0003H\u0017\u0000D\u001a\u001dZ\u0015W/HM\u0007E<";
      g[69] = "r\u000fP@\u001e/3VK\u001f\u007fǋNZNHO)$_X[N";
      g[70] = "\u0006.F\u0012\u007f+[h\u001a\u001b\u001f5\u001e8PKc3\u0018UM\u0019b>\u001c.\u001aXv6b";
      g[71] = "gZ?b\u0018F`\u001a2a%Ev\u000fb YRa;n'Y^}\u000fx[YG~Y=cX\u0005$\u000e\u0003bKY\u007f\u00072*N\u0006k`";
      g[72] = "Cf.vJY\\+,|8\u0007Af\u0019zD\u0001P{${}\u0001Js,pBh\u0011c)t\t\u0006\u0016u(\u001d";
      g[73] = "CH*\u0019G\u0002\\M\"\u001f5Ǧ#H?LX\u0011SCz\u001f\r|";
      g[74] = "\u0014|cik\u001c\u000b&6c\f\u001e\u001ecjg`,N#5?\f\u0003\u001c%xgn\u001cIu1\u0000";
      g[75] = "T}Od\u0000tKqHoli)$Qd\u0012z\u0011}S3\fEL?FsS}\u0015=\u0011ml";
      g[76] = "}Yq\\\u0004W}\u0010.\u0003<K*\u001e.\u0005Pyy[w_<A'\u000fu\tW\u0013wR%b";
      g[77] = "Xt?hUh\u000f5+`+sV4\u0004o[o? \"o\u0010xTrr2@\u0013";
      g[78] = "dE\"[HmxU`Q.ƞ\u0019LhLPc%\u0005kKA\u0002";
      g[79] = "\u0013W|9{\u001bZT{(\u001a]\u0007Jq<fJ\u0010kq*~Kj\u0014p7t\u001dS\u0015j\"+'\u000f[y9%\u001fVY.'\u001a]Z\u001an)\"E\u0011Y/G#I\fAwvkLSU\u0010";
      g[80] = "\u0014oqS,I\u001d=b\u0015FѴwj{D}\u0013\u001c8+\u0019-x\u0018ev\u0012-\u0013J5+BF\u001b\u001doaCw\u0012O|')";
      g[81] = "_9\u001efV5Vk\r <ɖ<<\u0014q\u0007oWnD,W\u0004";
      g[82] = "(\u001fW\u000b1@(V\bT\t\\\u007fX\bRen,\u001cU\u0005\t\u0002.\u0019VM4Iy\u001a\u00195";
      g[83] = "`\u001f\u00059rst\u0013\u0001i\u001efd\bZ`rT0L\u0002:\u001e=8\u000bWxxdsJA\u0007";
      g[84] = "u\u007f5^8\u0002j27TJ\\w\u007f\u0002X.Zfb?S\u000fZ|j7X03\u007fn;[sH\u007f8>TJ";
      g[85] = "~\u001c}B_)oJbG-4~\rF\u0018Q2o\u0010{\u0019V[-@c\u0012R=t\u000b\"\u0004-6o\u0012$@Q:m\u001fd\u007f";
      g[86] = "&~qbC\u0013g'j=\"ӊ\u001a+oj\u0012\u0015p.yy\u0013x";
      g[87] = "\u001a:.\u000bD/\u0007jmF/<\u0018Y1[@9\u000eiV[O0Xn=\t\u001fm\b\u0005";
      g[88] = "3\u0015%BJo4Dg\\3c:\u007f X\u00028i\u001cc\\\ta";
      g[89] = "nPgF\t}r@%LoϚ\u0013]/\u0005\u0014t|A?G\u001e";
      g[90] = "Uo!N\u00035J:q\u0007d8@|@@\u001e6Ko\u001bY\u001a>S?#\u0000\u0018iM\u0000";
      g[91] = "[H <O$B\\34(f%U72Vu\u001d\f5eHJ@N %\u0017r\u0019Lw;(";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = g[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            g[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               g[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     g[var4] = var13;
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
               var12 = D(964617270613713L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = g[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               g[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(964617270613713L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     g[var4] = var19;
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
               var23 = D(964617270613713L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 207 && var8 != 'z' && var8 != 239 && var8 != 'S') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 243) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 228) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 207) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'z') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 239) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_05252A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
