package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_B6AF48 extends ToggleableModule {
   private int M;
   private final DecimalFormat ć;
   private final BooleanSetting Ȏ;
   private final NumberSetting<Float> Ô;
   private final BooleanSetting Ϫ;
   private static final long a = C_D10D50.a(-7000030984174580747L, -6080807469643373245L, MethodHandles.lookup().lookupClass()).a(109418222187115L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final Object[] g = new Object[70];
   private static final String[] i = new String[70];

   public Module_B6AF48() {
      long var1 = a ^ 2715065903260L;
      int var10003 = 3 >> 2;
      short var10008 = 22286;
      long var10009 = 1873560573499370629L ^ var1;
      short var16 = 1602;
      long var10010 = 4955898722218393032L ^ var1;
      var10010 = -6845350565068625345L;
      super("EntitySpeed", "Make entities go faster", ModuleCategory.MOVEMENT);
      short var22 = 17361;
      long var10011 = 1307856384373684318L ^ var1;
      var10011 = -6843473968808079198L;
      long var10012 = -6843332889208241949L;
      Float var30 = 2.0F;
      long var10013 = -6843332889208241949L;
      Float var35 = 0.0F;
      long var10014 = -6843332889208241949L;
      this.Ô = new NumberSetting<>("Speed", var30, var35, 10.0F);
      short var17 = 19853;
      var10010 = 8605428631766529540L ^ var1;
      var10010 = -6843539599772503623L;
      short var25 = 17538;
      var10011 = 7214932169591586575L ^ var1;
      var10011 = -6843473968808079198L;
      int var33 = 3 ^ 3;
      boolean var38 = true;
      var10012 = -6843611900761111047L;
      this.Ȏ = new BooleanSetting("TPSSync", "Syncs speed to the server TPS", Boolean.valueOf((boolean)var33));
      var10008 = 1588;
      var10009 = 2814428213935324602L ^ var1;
      var10009 = -6843539599772503623L;
      short var20 = 1710;
      var10010 = 6017602504568814882L ^ var1;
      var10010 = -6843473968808079198L;
      int var28 = 2 & 5;
      boolean var37 = true;
      var10011 = -6843611900761111047L;
      this.Ϫ = new BooleanSetting("Strict", "Pause when approaching obstacle", Boolean.valueOf((boolean)var28));
      short var10007 = 13294;
      long var14 = 429281713267214438L ^ var1;
      long var15 = -6843539599772503623L;
      this.ć = new DecimalFormat("#.##");
      int var10005 = 1;
      long var10004 = -6844174367411172992L;
      this.M = var10003;
      int var3 = 1;
      Setting[] var10001 = new Setting[3];
      var3 = (boolean)1;
      var3 = 3 ^ 3;
      var10005 = (boolean)1;
      long var8 = -6844795471983786729L;
      var10001[var3] = this.Ô;
      var3 = 3 & 5;
      var10005 = 3 & 5;
      long var10 = -6838257027714069967L;
      var10001[var3] = this.Ȏ;
      boolean var11 = true;
      long var12 = -6844297297787884184L;
      var10001[2] = this.Ϫ;
      d<"£">(this, var10001, -6844006237811164292L, var1);
   }

   @Subscribe
   private void ƛ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_B6AF48.a J
      // 003: ldc2_w 97662453718396
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3100377742415068577
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_C7F15E.Ã ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: ldc2_w -3100593490504540428
      // 019: lload 2
      // 01a: pop2
      // 01b: pop2
      // 01c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01f: ldc2_w -3106410736734732025
      // 022: lload 2
      // 023: invokedynamic p (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B6AF48.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 028: ldc2_w -3105691806464115589
      // 02b: lload 2
      // 02c: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1297; bsm=org/rusherhack/client/impl/Module_B6AF48.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 031: dup
      // 032: astore 1
      // 033: aload 4
      // 035: ifnull 060
      // 038: ifnonnull 04c
      // 03b: goto 04b
      // 03e: ldc2_w -3106531602074154392
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: checkcast net/minecraft/class_151
      // 047: invokestatic org/rusherhack/client/impl/Module_B6AF48.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04a: athrow
      // 04b: return
      // 04c: aload 5
      // 04e: ldc2_w -3100169945399574575
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: getfield org/rusherhack/client/impl/Module_B6AF48.Ȏ Lorg/rusherhack/core/setting/BooleanSetting;
      // 057: ldc2_w -3106587759757899563
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 060: checkcast java/lang/Boolean
      // 063: ldc2_w -3106773030566452670
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06c: ifeq 096
      // 06f: ldc2_w -3100728124670012117
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: invokestatic org/rusherhack/client/api/RusherHackAPI.getServerState ()Lorg/rusherhack/client/api/system/IServerState;
      // 078: ldc2_w -3106820352967247953
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: invokeinterface org/rusherhack/client/api/system/IServerState.getTPS ()F 1
      // 083: ldc 20.0
      // 085: fdiv
      // 086: goto 097
      // 089: ldc2_w -3106531602074154392
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast net/minecraft/class_151
      // 092: invokestatic org/rusherhack/client/impl/Module_B6AF48.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 095: athrow
      // 096: fconst_1
      // 097: fstore 0
      // 098: ldc2_w -3100593490504540428
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0a1: ldc2_w -3106410736734732025
      // 0a4: lload 2
      // 0a5: invokedynamic p (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B6AF48.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w -3100593490504540428
      // 0ad: lload 2
      // 0ae: pop2
      // 0af: pop2
      // 0b0: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0b3: ldc2_w -3106410736734732025
      // 0b6: lload 2
      // 0b7: invokedynamic p (Ljava/lang/Object;JJ)Lnet/minecraft/class_746; bsm=org/rusherhack/client/impl/Module_B6AF48.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w -3100372981329432137
      // 0bf: lload 2
      // 0c0: invokedynamic £ (Ljava/lang/Object;JJ)F bsm=org/rusherhack/client/impl/Module_B6AF48.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: aload 5
      // 0c7: ldc2_w -3106854399224237833
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: getfield org/rusherhack/client/impl/Module_B6AF48.Ô Lorg/rusherhack/core/setting/NumberSetting;
      // 0d0: ldc2_w -3106587759757899563
      // 0d3: lload 2
      // 0d4: pop2
      // 0d5: pop2
      // 0d6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d9: checkcast java/lang/Float
      // 0dc: ldc2_w -3100303496797343437
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: invokevirtual java/lang/Float.floatValue ()F
      // 0e5: ldc 5.0
      // 0e7: fdiv
      // 0e8: fload 0
      // 0e9: fmul
      // 0ea: f2d
      // 0eb: ldc2_w -3105838991845025444
      // 0ee: lload 2
      // 0ef: invokedynamic v (Ljava/lang/Object;FDJJ)[D bsm=org/rusherhack/client/impl/Module_B6AF48.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f4: astore 0
      // 0f5: aload 4
      // 0f7: ifnull 24f
      // 0fa: aload 5
      // 0fc: ldc2_w -3106233099319863160
      // 0ff: lload 2
      // 100: pop2
      // 101: pop2
      // 102: getfield org/rusherhack/client/impl/Module_B6AF48.Ϫ Lorg/rusherhack/core/setting/BooleanSetting;
      // 105: ldc2_w -3106587759757899563
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 10e: checkcast java/lang/Boolean
      // 111: ldc2_w -3106773030566452670
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 11a: ifeq 21b
      // 11d: goto 12d
      // 120: ldc2_w -3106531602074154392
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: checkcast net/minecraft/class_151
      // 129: invokestatic org/rusherhack/client/impl/Module_B6AF48.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12c: athrow
      // 12d: aload 1
      // 12e: ldc2_w -3107323630692003998
      // 131: lload 2
      // 132: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_B6AF48.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 137: ldc2_w 0.4
      // 13a: dconst_0
      // 13b: dup2_x2
      // 13c: ldc2_w -3106669307198233595
      // 13f: lload 2
      // 140: pop2
      // 141: pop2
      // 142: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 145: dup
      // 146: aload 0
      // 147: bipush 3
      // 148: bipush 4
      // 149: iand
      // 14a: bipush 1
      // 14b: dup
      // 14c: pop2
      // 14d: daload
      // 14e: ldc2_w 10.0
      // 151: dmul
      // 152: dconst_0
      // 153: aload 0
      // 154: bipush 4
      // 155: bipush 5
      // 156: ixor
      // 157: dup
      // 158: dup
      // 159: pop2
      // 15a: daload
      // 15b: ldc2_w 10.0
      // 15e: dmul
      // 15f: ldc2_w -3106669307198233595
      // 162: lload 2
      // 163: pop2
      // 164: pop2
      // 165: invokevirtual net/minecraft/class_243.method_1031 (DDD)Lnet/minecraft/class_243;
      // 168: ldc2_w -3105493622110740470
      // 16b: lload 2
      // 16c: pop2
      // 16d: pop2
      // 16e: getstatic net/minecraft/class_3959$class_3960.field_17558 Lnet/minecraft/class_3959$class_3960;
      // 171: ldc2_w -3107368912278616924
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: getstatic net/minecraft/class_3959$class_242.field_1348 Lnet/minecraft/class_3959$class_242;
      // 17a: aload 1
      // 17b: ldc2_w -3106293275298713431
      // 17e: lload 2
      // 17f: invokedynamic v (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_3965; bsm=org/rusherhack/client/impl/Module_B6AF48.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 184: ldc2_w -3107270617924530825
      // 187: lload 2
      // 188: pop2
      // 189: pop2
      // 18a: invokevirtual net/minecraft/class_3965.method_17783 ()Lnet/minecraft/class_239$class_240;
      // 18d: ldc2_w -3105771158364213996
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: getstatic net/minecraft/class_239$class_240.field_1332 Lnet/minecraft/class_239$class_240;
      // 196: if_acmpne 1cb
      // 199: goto 1a9
      // 19c: ldc2_w -3106531602074154392
      // 19f: lload 2
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: checkcast net/minecraft/class_151
      // 1a5: invokestatic org/rusherhack/client/impl/Module_B6AF48.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a8: athrow
      // 1a9: aload 5
      // 1ab: getstatic org/rusherhack/client/impl/Module_B6AF48.f J
      // 1ae: l2i
      // 1af: bipush 1
      // 1b0: dup
      // 1b1: pop2
      // 1b2: ldc2_w -3106145610780443552
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: putfield org/rusherhack/client/impl/Module_B6AF48.M I
      // 1bb: goto 1cb
      // 1be: ldc2_w -3106531602074154392
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: checkcast net/minecraft/class_151
      // 1c7: invokestatic org/rusherhack/client/impl/Module_B6AF48.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ca: athrow
      // 1cb: aload 5
      // 1cd: aload 4
      // 1cf: ifnull 200
      // 1d2: ldc2_w -3106145610780443552
      // 1d5: lload 2
      // 1d6: pop2
      // 1d7: pop2
      // 1d8: getfield org/rusherhack/client/impl/Module_B6AF48.M I
      // 1db: ifle 21b
      // 1de: goto 1ee
      // 1e1: ldc2_w -3106531602074154392
      // 1e4: lload 2
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: checkcast net/minecraft/class_151
      // 1ea: invokestatic org/rusherhack/client/impl/Module_B6AF48.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ed: athrow
      // 1ee: aload 5
      // 1f0: goto 200
      // 1f3: ldc2_w -3106531602074154392
      // 1f6: lload 2
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: checkcast net/minecraft/class_151
      // 1fc: invokestatic org/rusherhack/client/impl/Module_B6AF48.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ff: athrow
      // 200: dup
      // 201: ldc2_w -3106145610780443552
      // 204: lload 2
      // 205: pop2
      // 206: pop2
      // 207: getfield org/rusherhack/client/impl/Module_B6AF48.M I
      // 20a: bipush 2
      // 20b: bipush 3
      // 20c: ixor
      // 20d: dup
      // 20e: dup
      // 20f: pop2
      // 210: isub
      // 211: ldc2_w -3106145610780443552
      // 214: lload 2
      // 215: pop2
      // 216: pop2
      // 217: putfield org/rusherhack/client/impl/Module_B6AF48.M I
      // 21a: return
      // 21b: aload 1
      // 21c: new net/minecraft/class_243
      // 21f: dup
      // 220: aload 0
      // 221: bipush 3
      // 222: bipush 2
      // 223: ishr
      // 224: bipush 1
      // 225: dup
      // 226: pop2
      // 227: daload
      // 228: aload 1
      // 229: ldc2_w -3106176155954975314
      // 22c: lload 2
      // 22d: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/impl/Module_B6AF48.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: ldc2_w -3105935236549268476
      // 235: lload 2
      // 236: pop2
      // 237: pop2
      // 238: getfield net/minecraft/class_243.field_1351 D
      // 23b: aload 0
      // 23c: bipush 3
      // 23d: bipush 1
      // 23e: ishr
      // 23f: dup
      // 240: dup
      // 241: pop2
      // 242: daload
      // 243: invokespecial net/minecraft/class_243.<init> (DDD)V
      // 246: ldc2_w -3106447095922644310
      // 249: lload 2
      // 24a: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_B6AF48.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: return
   }

   @Override
   public String getMetadata() {
      long var1 = a ^ 46785461709309L;
      long var10002 = 2334106417517789428L;
      DecimalFormat var10000 = this.ć;
      var10002 = 2333795058566743158L;
      var10002 = 2333529517525711956L;
      Object var10001 = this.Ô.getValue();
      var10002 = 2334797527209607990L;
      return var10000.format(var10001);
   }

   @Override
   public void onEnable() {
      long var1 = a ^ 38061953682158L;
      int var10001 = 5 >> 3;
      boolean var10003 = true;
      long var10002 = -4362093266415588366L;
      this.M = var10001;
   }

   static {
      b();
      long var5 = a ^ 109210209239301L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var8 = 1; var8 < 8; var8++) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[8];
      int var12 = 0;
      String var11 = "\u0099Ún9ÒÓìäÐi÷1r\u0080\u009aU¶\u001egàµÖÛ%åæ%Øõ\u0007wè\u0006\r\u009f«Æa(\u008b(EäyÏ\u00839R84ÛE1\u001fà\u0085yNòv¤2/<|Ú\u0087Kd\u0097|y)ð\u0006\u0010{\u0015Éö\u0085,7Q&\u0091\u0095ôÔ\u0085û\u008a\fw\"\u0010F\u0080tàÔôÙ¨Å\u0010ä;ÿòÙ);Å¸¬Hü\u000f°ÜÂ\u0010|\u0099\u0095·´sJ\u0000a¶\u0007âj~\b\u0017\u0010(Î[:Ø÷aAÔ\u001cð\u0082\u001eý£×\u0010^È'\u0094Õ»Äã¸¦ÚR\u0084\u0014²s";
      int var13 = "\u0099Ún9ÒÓìäÐi÷1r\u0080\u009aU¶\u001egàµÖÛ%åæ%Øõ\u0007wè\u0006\r\u009f«Æa(\u008b(EäyÏ\u00839R84ÛE1\u001fà\u0085yNòv¤2/<|Ú\u0087Kd\u0097|y)ð\u0006\u0010{\u0015Éö\u0085,7Q&\u0091\u0095ôÔ\u0085û\u008a\fw\"\u0010F\u0080tàÔôÙ¨Å\u0010ä;ÿòÙ);Å¸¬Hü\u000f°ÜÂ\u0010|\u0099\u0095·´sJ\u0000a¶\u0007âj~\b\u0017\u0010(Î[:Ø÷aAÔ\u001cð\u0082\u001eý£×\u0010^È'\u0094Õ»Äã¸¦ÚR\u0084\u0014²s"
         .length();
      char var10 = '0';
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
                     c = new String[8];
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 7182042913668291908L;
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

                  var11 = "\u0084\u008cJ\n·?~RÒ\b¼ç*4ÖyQfmí`Õ\u009d\u008b2#_\u0012îápÀ\u0086¸\u0090Ñ\u0011µî\u0005 C/1u.òò\u0019´om¡ì¼{ñ¹£m/\u008dìÙìíMm×\u008e»áÀ";
                  var13 = "\u0084\u008cJ\n·?~RÒ\b¼ç*4ÖyQfmí`Õ\u009d\u008b2#_\u0012îápÀ\u0086¸\u0090Ñ\u0011µî\u0005 C/1u.òò\u0019´om¡ì¼{ñ¹£m/\u008dìÙìíMm×\u008e»áÀ"
                     .length();
                  var10 = '(';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6789;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_B6AF48", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B6AF48" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 0;
               case 1 -> 27;
               case 2 -> 33;
               case 3 -> 57;
               case 4 -> 32;
               case 5 -> 44;
               case 6 -> 52;
               case 7 -> 18;
               case 8 -> 39;
               case 9 -> 13;
               case 10 -> 63;
               case 11 -> 46;
               case 12 -> 62;
               case 13 -> 31;
               case 14 -> 1;
               case 15 -> 42;
               case 16 -> 38;
               case 17 -> 6;
               case 18 -> 59;
               case 19 -> 3;
               case 20 -> 15;
               case 21 -> 49;
               case 22 -> 12;
               case 23 -> 37;
               case 24 -> 35;
               case 25 -> 47;
               case 26 -> 5;
               case 27 -> 9;
               case 28 -> 25;
               case 29 -> 41;
               case 30 -> 24;
               case 31 -> 16;
               case 32 -> 58;
               case 33 -> 14;
               case 34 -> 17;
               case 35 -> 30;
               case 36 -> 4;
               case 37 -> 28;
               case 38 -> 43;
               case 39 -> 26;
               case 40 -> 48;
               case 41 -> 23;
               case 42 -> 21;
               case 43 -> 34;
               case 44 -> 2;
               case 45 -> 19;
               case 46 -> 20;
               case 47 -> 61;
               case 48 -> 7;
               case 49 -> 54;
               case 50 -> 45;
               case 51 -> 55;
               case 52 -> 29;
               case 53 -> 36;
               case 54 -> 56;
               case 55 -> 60;
               case 56 -> 10;
               case 57 -> 22;
               case 58 -> 50;
               case 59 -> 8;
               case 60 -> 51;
               case 61 -> 11;
               case 62 -> 53;
               default -> 40;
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
      g[0] = "bna\\\u0010ymwc\u0013zhkfz\\RKg}z\\J";
      g[1] = "Tp[p\u0018v_\u007fJ?yxTtNe";
      g[2] = " 9;`L\n+6*/1\u001281#f";
      g[3] = "B\u0007I|\n\u0012^\u001dK \u0010\u0006N\u001e\u00001\u0017\u0015H[]7\f\u0013D\u001bI|+\u0002Y\u0001G<\u001f";
      g[4] = "s$[-,6o>Yq6\"\u007f=\u0012`2*y8H-7.l:\u0012р";
      g[5] = "JT\u000f|D\u0012VN\r ^\u0006FMF1Y\u0015@\b\u001b7B\u0013LH\u000f|x\u0012HD\r e\u0002QR\u0001<Q";
      g[6] = int.class;
      i[6] = "java/lang/Integer";
      g[7] = "\b|~2i\u000f\b|ine\u0000\u00127ipe\u0015\u0015F9%1_Bzf}w\u00159+>.";
      g[8] = "50$(yU503tuZ/{3juO(\nc?\"\t";
      g[9] = "P9`,6\u000eP9wp:\u0001Jrwn:\u0014M\u0003&1bC]0uq(8\fh$";
      g[10] = "\u000f\u000bxH2C\u000f\u000bo\u0014>L\u0015@o\n>Y\u00121=Tf\u001d";
      g[11] = "\u0010\u000f&F\u001aV\u0010\u000f1\u001a\u0016Y\nD1\u0004\u0016L\r5`\\D";
      g[12] = "!X\\\u0001 T!XK],[;\u0013KC,N<b\u0019\u001a|";
      g[13] = ",\u0018?\t\u0004?,\u0018(U\b06S(K\b%1\"x\u0016Y";
      g[14] = "\u0000>(c+$\u0000>??'+\u001au?!'>\u001d\u0004kyp";
      g[15] = void.class;
      i[15] = "java/lang/Void";
      g[16] = "\u001f\u0017Q:Y/\u0003\rSfC;\u0013\u000e\u0018wG3\u0015\u000bB:J*\u0019KEmX.\u0015\b\u0018]x?\u0002\u0013Sfx.\u0011\u0011S";
      g[17] = float.class;
      i[17] = "java/lang/Float";
      g[18] = double.class;
      i[18] = "java/lang/Double";
      g[19] = "xs\f\u0003<$s|\u001dLP'}~\u001f\u0003|";
      g[20] = boolean.class;
      i[20] = "java/lang/Boolean";
      g[21] = "\u000f,?\u0011TU\u00136=MNA\u00035v\\JI\u00050,\u0011GP\tp-KOL\u0013p\bSGY\u0005,\rKOL\u0013";
      g[22] = "WN";
      g[23] = "!\u001fC//T=\u0005As5@-\u0006\nb2S+CWd)U'\u0003C/\u001fN!\u0001A`3r+\u0019Ph3F";
      g[24] = "~Fj3-wb\\ho7cr_#~3ktZy3Й";
      g[25] = "\u0000TO\nB\u000b\u0000TXVN\u0004\u001a\u001fXHN\u0011\u001dn\b\u001d\u001a[JRWE\\\u00111\u0002\u0002\u0012\u001f";
      g[26] = "jv}m%_vl\u007f1?Kfo4 ;C`jnm>Guh4ĳ";
      g[27] = "C\u0007\\p]Lj>@j_\u0010p*Pi\u0014\u0001w9V,I\u0007l?Zl]LK.GvS\f\u007fp";
      g[28] = "x\u0010.<9\u0017s\u001f?sQ\u0017}\u0010,";
      g[29] = "\\CqM\u001e\u001b@Ys\u0011\u0004\u000fPZ8\u0000\u0000\u0007V_bM\r\u001eZ\u001fQ\u000f\u0003\fR]e";
      g[30] = "SnoW\u0010ZOtm\u000b\nN_w&\u001a\u000eFYr|W\u0003_U2Z\f\u0011GYn@\u0018\u0001D}LA";
      g[31] = "zj(3=\u0019fp*o'\rvsa~#\u0005pv;3.\u001c|6)x.\u0018`j*3\"\u0003qm#xa!z|:q*/tl*z \u001el";
      g[32] = "qb|Z[\u001cmx~\u0006A\b}{5\u0017F\u001b{>n\u0000@\u0005m>M\u0011[\u001aw\u007fu";
      g[33] = "\f)qYIx\u00103s\u0005Sl\u000008\u0014Wd\u00065bYZ}\nup\u0012Zy\u0016)sYVb\u0007.z\u0012\u0015@\f?c\u001b^";
      g[34] = "D\u000fQ3y\u0002m6M){^w\"]*0Op1[omIk7W/y\u0002L&J5wBxx";
      g[35] = "Lp`\u0010)CPjbL3W@i)]7_Fls\u0010:FJ,rJ2ZP,h\\1S@vt\u0010\bUQmkR9WQ";
      g[36] = "b\u0012~8)\u007fe\u0019yt\u0017*>\u0016z(@}dG.D*-?\u0007 \u007f-&8K";
      g[37] = "c<c%\u000e0|\"q8oJ@\u0000W\f\"I[^~+\u0016cfaa5\u0004~";
      g[38] = "^'zIC\u007f\u0006zb\u0011'w\re{\u0012KEY&$E\u001c\u0012^gw\u0016F-Pd$\u0007'";
      g[39] = "iHy?@l=O048i;\ni#T[iM0t\t\ffKn=A|l\u0017x-8";
      g[40] = "\u0019z='\u001b.\u001d&j!w\"\"v?~\b3\u0012<?~\u0019K\u0013\u007f9?\u000f{Y\u007f9.w";
      g[41] = "HHd&Z]\u0016Os0 K\u001fT]!DY\u001f(:q\u001aJ\u001fZ>:OJr";
      g[42] = ")H\u001b&e3jH],\u00192yA\u0002{Ne'\u0016Z\u0017pd(@V&|-sJ";
      g[43] = "S)T\u001e$s\u0007.\u001d\u0015\\v\u0001kD\u00020DU'\u001bTm\u0013\\*C\u001c%cVvU\f\\z\u0014l\u0018\u001aemPfAe";
      g[44] = "~=u\u000eKUl}'Y-By8Ckv-\u007fx$\u000eV\u0012+|mI-";
      g[45] = "b|u5[xf \"37ÁY}wlNp!12hP";
      g[46] = "\u0016lmY?!\u001c0{IF4K-jG*\u0006\u001fi1\u0019F:T0nL7<\u0019)t -#G5fQ+n^/\nK40B={My)XQ:\u001d!(_!0A78&";
      g[47] = "\u0012@Nz{5AB\nfAe\u0019GQl(i IQ|,\u000f\u0013KYjxu\u0018AWpA";
      g[48] = "\t{\u0012\u000fh3R'\u000e\r\u00029\u0002u\u0013O~.\u0015A\u001fH~\"\tu\t4d&P'CL9|\u000b\u007fr]z8SeKJ>2\n\u001a";
      g[49] = "F@j\u0014b\fB\u001c=\u0012\u000eŦ}\u0017`\u001fl\u0016\u0001B7\u001d";
      g[50] = "yVL\u001dkDhG\u001d\u0013\u0005@yPm\f\u007fB\u007fP@\ncFpwY\u0000hC\u0014E\u0019]i\u001f%IP\u0006c/\u007f\u0010\u001aP~\u0010+\u0014S\u0017\u0005DfME\u0001tB+T_mk\u001eqEL\u0002|\u0011q\\!";
      g[51] = "x\u0004!\t%(rX7\u0019\\6)T\"\u001c\u000bas\u0004\u007fp7*)]*\u00011g0G";
      g[52] = "b%[\t\u0015Wfy\f\u000fyϐYw[\u0001AJ b\u0004\u0013A";
      g[53] = "\u0014:c\u000b'S\u0011/\u007f\u001fKɊtc$\u00072J\u0004ix\u0011\"3Dn~\u00192CN2h\tKS\u0013:!\\4XEh(`vZ\u0014/'[qQ\u0013c\u0019_uC\u000f+y\u000br\n\u0004S'^*\u000f\u0010>\u007f\u00032Wt";
      g[54] = "A&K')hEz\u001c!EHz'\u0010>.sGb\u001f1=";
      g[55] = "Q0<.\u0017T\u00057u%oQ\u0003r,2\u0003cW>sd_4^3+,\u0016DTo=<o";
      g[56] = "\u00192'\u000b+}\u000f3u\u0019K/~:!_:2\u00009z^&\u0003Gg\u007f\u0014z}D<~\bK";
      g[57] = "\u0018Q.mwJ\u0013\u0007|dK[\u0019[#9\u001c\fG\u000bzeKU\u001f_\u007fi4^I\rv";
      g[58] = "r^W'S\u0013)ES\"7\u0010yAW p\u0000\u0010N\u0016v\n\u0015/\u001a\u0012?Mnr^W'S\u0013)ES\"7";
      g[59] = "\u0018(\u0001\"iBM\u007f\u0003@xY\b}\u0004<\u0016\u0007K\"\u0003-d\u0003\u0000w\u0003@/ZHi\\>,\u0001Ium";
      g[60] = "T\u0005d= `XL?7\u00104PA46|\u0006\u0001\fj`,Q\u0002\u0003$*h1V\u0004m!\u0010";
      g[61] = "hg\u0011:\u0004@fdB+e\u00117t\u001952Fm\"GY[\u0001:z\u001cfU\u0002ik";
      g[62] = "\u0004|m;w^W~)'M\u001a\u0001xk-\n\nhq},&]\u0012zw\"<d\u0004|m;w^W~)'M";
      g[63] = "\u0015}\u0006\u0014\te\r#@Mu(p'\u0018\u0012\u00045\u000e$C\u0013\u0018\u0004IzFYDzJ!GEu";
      g[64] = "q\u0016&,\u0012\u0007}_}&\"SuRv'Na#\u0010*}\u001e6s\u0012-}Y\t'\u0016d:\"";
      g[65] = "m.\u001dBS\u001cq$\u0001A,î\fx\u0001\u0013\u0011\u0014t%[HI%";
      g[66] = "+\u0017\f\u0013%N/K[\u0015Iȭ\u0010E\f\u001bqSiPS\tq";
      g[67] = "\u0017pf`BHLkbe&[\u0011lrvx\\\u0011vv\nM\tN6`5\u0019\r\u0007q\u001b";
      g[68] = "(X?\u00167j(\u0000;\u0015]3 da\u0012 g7\u000b\"\u0012fm";
      g[69] = "*6W\u000f\u001f\u00008~WK|T$8f\u0019\u0006E$>f\b\u0015G$DW\r\u0016\u0006/<EMDQI";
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
               var12 = D(104571352231359L, 0L);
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
               var23 = D(104571352231359L, 0L);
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
               var23 = D(104571352231359L, 0L);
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
         if (var8 != 'p' && var8 != 238 && var8 != 243 && var8 != 196) {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'v') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'p') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 243) {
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_B6AF48" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
