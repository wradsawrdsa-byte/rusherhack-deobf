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
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.network.EventPacket$Send;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.C_1DE792;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_8756DD extends ToggleableModule {
   private final BooleanSetting â;
   private int ӌ;
   private boolean Й;
   private final List<class_1792> Ϣ;
   public static Module_8756DD ҍ;
   private static final long a = C_D10D50.a(7916206395787521072L, -6915404176820203656L, MethodHandles.lookup().lookupClass()).a(140771112885489L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[62];
   private static final String[] k = new String[62];

   @Subscribe
   private void ӂ(EventPacket$Send var1) {
   }

   public Module_8756DD() {
      long var1 = a ^ 41479882058707L;
      int var10001 = d<"l">(19169, 7129234695498777904L ^ var1);
      short var10004 = 14133;
      long var10005 = 2350560884263318501L ^ var1;
      short var31 = 10579;
      long var10006 = 4726259549097782657L ^ var1;
      String var32 = C_1DE792.Ǥ("Tweaks for block related actions");
      var10006 = 5421468290385800621L;
      super("BlockTweaks", var32, ModuleCategory.WORLD);
      short var33 = 25989;
      var10006 = 2933481893887746388L ^ var1;
      var10006 = 5421079282211256420L;
      short var52 = 15463;
      long var10007 = 3935726462135105716L ^ var1;
      var10007 = 5420899618010973057L;
      String var53 = C_1DE792.Ǥ("<enc:5fcb223>");
      int var57 = 2 ^ 3;
      int var10009 = 2 ^ 3;
      long var10008 = 5421950502352249718L;
      this.â = new BooleanSetting("BlockTweaks", var53, Boolean.valueOf((boolean)var57));
      int var10003 = 1;
      class_1792[] var3 = new class_1792[var10001];
      var10003 = (boolean)1;
      var10003 = 3 >> 2;
      boolean var34 = true;
      long var19 = 5422100618712731102L;
      var3[var10003] = class_1802.field_8884;
      var10003 = 4 ^ 5;
      int var35 = 4 ^ 5;
      long var20 = 5421889932658007710L;
      var3[var10003] = class_1802.field_8301;
      boolean var36 = true;
      long var21 = 5420415366643946400L;
      var3[2] = class_1802.field_8691;
      boolean var37 = true;
      long var22 = 5422276155003482349L;
      var3[3] = class_1802.field_8517;
      boolean var38 = true;
      long var23 = 5421226905845466374L;
      var3[4] = class_1802.field_8758;
      boolean var39 = true;
      long var24 = 5420589458130309385L;
      var3[5] = class_1802.field_8594;
      var10003 = d<"l">(29980, 1374641386706270927L ^ var1);
      boolean var40 = true;
      long var25 = 5422217298691175718L;
      var3[var10003] = class_1802.field_8438;
      var10003 = d<"l">(11476, 4586892414385824516L ^ var1);
      boolean var41 = true;
      long var26 = 5420322074368348620L;
      var3[var10003] = class_1802.field_8199;
      var10003 = d<"l">(28732, 2841027238570786793L ^ var1);
      boolean var42 = true;
      long var27 = 5421285194749454358L;
      var3[var10003] = class_1802.field_8165;
      var10003 = d<"l">(32767, 2712923970767941675L ^ var1);
      boolean var43 = true;
      long var28 = 5421782127503670616L;
      var3[var10003] = class_1802.field_8725;
      var10003 = d<"l">(9708, 3436130610622179902L ^ var1);
      boolean var44 = true;
      long var29 = 5420983363626452873L;
      var3[var10003] = class_1802.field_8619;
      var10003 = d<"l">(24, 703038370323501007L ^ var1);
      boolean var45 = true;
      long var30 = 5419451862114942096L;
      var3[var10003] = class_1802.field_8857;
      this.Ϣ = e<"î">(var3, 5419404728521384066L, var1);
      var10001 = 4 ^ 5;
      int var54 = 3 ^ 3;
      boolean var59 = true;
      var10007 = 5420554212096895750L;
      this.Й = (boolean)var54;
      boolean var55 = true;
      var10005 = 5420116100594656080L;
      this.ӌ = -1;
      long var15 = 5419274465928309242L;
      ҍ = this;
      int var16 = 1;
      Setting[] var5 = new Setting[var10001];
      var16 = (boolean)1;
      var16 = 5 >> 3;
      boolean var47 = true;
      var10005 = 5420264440876269946L;
      var5[var16] = this.â;
      e<"Ø">(this, var5, 5420178170863816894L, var1);
   }

   public boolean ļ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/Module_8756DD.a J
      // 03: ldc2_w 29632089608179
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3395405445041705683
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 11: astore 3
      // 12: aload 0
      // 13: ldc2_w 3394772503275816879
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: invokevirtual org/rusherhack/client/api/feature/module/ToggleableModule.isToggled ()Z
      // 1c: aload 3
      // 1d: ifnull c2
      // 20: ifeq be
      // 23: goto 33
      // 26: ldc2_w 3393861987459239548
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 3393632193779787098
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/Module_8756DD.â Lorg/rusherhack/core/setting/BooleanSetting;
      // 3d: ldc2_w 3394110946923097953
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 46: checkcast java/lang/Boolean
      // 49: ldc2_w 3394571615923491631
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 52: aload 3
      // 53: ifnull c2
      // 56: goto 66
      // 59: ldc2_w 3393861987459239548
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: ifeq be
      // 69: goto 79
      // 6c: ldc2_w 3393861987459239548
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 0
      // 7a: ldc2_w 3393904445879619366
      // 7d: lload 1
      // 7e: pop2
      // 7f: pop2
      // 80: getfield org/rusherhack/client/impl/Module_8756DD.Й Z
      // 83: aload 3
      // 84: ifnull c2
      // 87: goto 97
      // 8a: ldc2_w 3393861987459239548
      // 8d: lload 1
      // 8e: pop2
      // 8f: pop2
      // 90: checkcast net/minecraft/class_151
      // 93: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 96: athrow
      // 97: ifne be
      // 9a: goto aa
      // 9d: ldc2_w 3393861987459239548
      // a0: lload 1
      // a1: pop2
      // a2: pop2
      // a3: checkcast net/minecraft/class_151
      // a6: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a9: athrow
      // aa: bipush 3
      // ab: bipush 1
      // ac: ishr
      // ad: dup
      // ae: dup
      // af: pop2
      // b0: ireturn
      // b1: ldc2_w 3393861987459239548
      // b4: lload 1
      // b5: pop2
      // b6: pop2
      // b7: checkcast net/minecraft/class_151
      // ba: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bd: athrow
      // be: bipush 0
      // bf: bipush 1
      // c0: dup
      // c1: pop2
      // c2: ireturn
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void S(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_8756DD.a J
      // 003: ldc2_w 41317931369534
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6569669780485121762
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_69A968.ʰ ()[Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 4
      // 019: ifnull 094
      // 01c: ldc2_w -6570711166863182532
      // 01f: lload 2
      // 020: pop2
      // 021: pop2
      // 022: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 025: ldc2_w -6568970565343070044
      // 028: lload 2
      // 029: pop2
      // 02a: pop2
      // 02b: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02e: ifnull 066
      // 031: goto 041
      // 034: ldc2_w -6569533492935916111
      // 037: lload 2
      // 038: pop2
      // 039: pop2
      // 03a: checkcast net/minecraft/class_151
      // 03d: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 040: athrow
      // 041: ldc2_w -6570711166863182532
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 04a: ldc2_w -6568717223624917320
      // 04d: lload 2
      // 04e: pop2
      // 04f: pop2
      // 050: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 053: ifnonnull 095
      // 056: goto 066
      // 059: ldc2_w -6569533492935916111
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: checkcast net/minecraft/class_151
      // 062: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 065: athrow
      // 066: aload 1
      // 067: bipush -1
      // 068: aload 1
      // 069: bipush 3
      // 06a: bipush 2
      // 06b: ishr
      // 06c: bipush 1
      // 06d: dup
      // 06e: pop2
      // 06f: ldc2_w -6569435208524397333
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: putfield org/rusherhack/client/impl/Module_8756DD.Й Z
      // 078: bipush 1
      // 079: dup
      // 07a: pop2
      // 07b: ldc2_w -6569310612471673667
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: putfield org/rusherhack/client/impl/Module_8756DD.ӌ I
      // 084: goto 094
      // 087: ldc2_w -6569533492935916111
      // 08a: lload 2
      // 08b: pop2
      // 08c: pop2
      // 08d: checkcast net/minecraft/class_151
      // 090: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 093: athrow
      // 094: return
      // 095: aload 1
      // 096: ldc2_w -6569310612471673667
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: getfield org/rusherhack/client/impl/Module_8756DD.ӌ I
      // 09f: ldc2_w -6570109097818272558
      // 0a2: lload 2
      // 0a3: pop2
      // 0a4: pop2
      // 0a5: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 0a8: aload 4
      // 0aa: ifnull 0f3
      // 0ad: if_icmpeq 154
      // 0b0: goto 0c0
      // 0b3: ldc2_w -6569533492935916111
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast net/minecraft/class_151
      // 0bc: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bf: athrow
      // 0c0: aload 1
      // 0c1: aload 4
      // 0c3: ifnull 142
      // 0c6: goto 0d6
      // 0c9: ldc2_w -6569533492935916111
      // 0cc: lload 2
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast net/minecraft/class_151
      // 0d2: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0d5: athrow
      // 0d6: ldc2_w -6569310612471673667
      // 0d9: lload 2
      // 0da: pop2
      // 0db: pop2
      // 0dc: getfield org/rusherhack/client/impl/Module_8756DD.ӌ I
      // 0df: bipush -1
      // 0e0: bipush 1
      // 0e1: dup
      // 0e2: pop2
      // 0e3: goto 0f3
      // 0e6: ldc2_w -6569533492935916111
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: checkcast net/minecraft/class_151
      // 0ef: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f2: athrow
      // 0f3: if_icmpeq 141
      // 0f6: bipush 3
      // 0f7: bipush 4
      // 0f8: iand
      // 0f9: aload 1
      // 0fa: dup_x1
      // 0fb: bipush 3
      // 0fc: bipush 1
      // 0fd: ishr
      // 0fe: dup
      // 0ff: dup
      // 100: pop2
      // 101: ldc2_w -6569435208524397333
      // 104: lload 2
      // 105: pop2
      // 106: pop2
      // 107: putfield org/rusherhack/client/impl/Module_8756DD.Й Z
      // 10a: ldc2_w -6570711166863182532
      // 10d: lload 2
      // 10e: pop2
      // 10f: pop2
      // 110: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 113: ldc2_w -6568615876196127570
      // 116: lload 2
      // 117: pop2
      // 118: pop2
      // 119: getfield net/minecraft/class_310.field_1761 Lnet/minecraft/class_636;
      // 11c: ldc2_w -6570679702634369227
      // 11f: lload 2
      // 120: pop2
      // 121: pop2
      // 122: invokevirtual net/minecraft/class_636.method_2925 ()V
      // 125: bipush 1
      // 126: dup
      // 127: pop2
      // 128: ldc2_w -6569435208524397333
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: putfield org/rusherhack/client/impl/Module_8756DD.Й Z
      // 131: goto 141
      // 134: ldc2_w -6569533492935916111
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: checkcast net/minecraft/class_151
      // 13d: invokestatic org/rusherhack/client/impl/Module_8756DD.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 140: athrow
      // 141: aload 1
      // 142: ldc2_w -6570109097818272558
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: invokestatic org/rusherhack/client/api/utils/InventoryUtils.getSelectedHotbarSlot ()I
      // 14b: ldc2_w -6569310612471673667
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: putfield org/rusherhack/client/impl/Module_8756DD.ӌ I
      // 154: return
   }

   static {
      b();
      long var11 = a ^ 78102064174959L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[4];
      int var18 = 0;
      String var17 = "+p_\u008a#\u007fóPñâtì/Sêö¾Wk\b\u009cÏé®\u0005#À«d ]»\u0010m\u001dÌax2\u001bR\u0099q\u001b\u0018a5tÉ";
      int var19 = "+p_\u008a#\u007fóPñâtì/Sêö¾Wk\b\u009cÏé®\u0005#À«d ]»\u0010m\u001dÌax2\u001bR\u0099q\u001b\u0018a5tÉ".length();
      char var16 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[4];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "Ì¨ <tG\u00136h\u0015\u0085\u008bD÷\u008dt¨H§ \n½m\u001d¹a\u001f/4á#±Cs»\u008d+\u0097uì";
                     int var5 = "Ì¨ <tG\u00136h\u0015\u0085\u008bD÷\u008dt¨H§ \n½m\u001d¹a\u001f/4á#±Cs»\u008d+\u0097uì".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
                           byte[] var10 = var0.doFinal(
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
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[7];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "2\u0016d\u009dvTë¢¨\u0018Xu\u0005´û\t";
                                 var5 = "2\u0016d\u009dvTë¢¨\u0018Xu\u0005´û\t".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "_fX\u0083\u009fÒF\r\u0012ò\u0096Î^'÷ò&È\u0013kp\u0005)\u00adJ~\u009dò\u0004«õÂ/TDm=\u0085#Oøá=(0þ=õr:x¾\u0080®\u0019\u0012T-ÔÔ\u009a\u0089\u0083úp±öZÆ»\u0081®ãã£\f`\u0083¥\\¡bíE4¡8ëÅ)¨3\u001aý¿ù\u008acB-º#\u0094Õi§\u0084ÈÆ\u001d9\u0097IC<0Ò#^Y=¶»mö{Â\u008cA\u0098;±\u0084{\u0081ê\u000f\u0091\u0010¶4£\u0080KÇ¶C\u00967¢ëâ*ÉnMâ\"%\u008b\bÑ\u0092Î\u0086Èö\u0088\u000fg3¼«\fJU\u008b";
                  var19 = "_fX\u0083\u009fÒF\r\u0012ò\u0096Î^'÷ò&È\u0013kp\u0005)\u00adJ~\u009dò\u0004«õÂ/TDm=\u0085#Oøá=(0þ=õr:x¾\u0080®\u0019\u0012T-ÔÔ\u009a\u0089\u0083úp±öZÆ»\u0081®ãã£\f`\u0083¥\\¡bíE4¡8ëÅ)¨3\u001aý¿ù\u008acB-º#\u0094Õi§\u0084ÈÆ\u001d9\u0097IC<0Ò#^Y=¶»mö{Â\u008cA\u0098;±\u0084{\u0081ê\u000f\u0091\u0010¶4£\u0080KÇ¶C\u00967¢ëâ*ÉnMâ\"%\u008b\bÑ\u0092Î\u0086Èö\u0088\u000fg3¼«\fJU\u008b"
                     .length();
                  var16 = '@';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4066;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_8756DD", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8756DD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17635;
      if (g[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = f[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_8756DD", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_8756DD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 44;
               case 1 -> 13;
               case 2 -> 21;
               case 3 -> 9;
               case 4 -> 53;
               case 5 -> 18;
               case 6 -> 50;
               case 7 -> 51;
               case 8 -> 17;
               case 9 -> 12;
               case 10 -> 11;
               case 11 -> 39;
               case 12 -> 52;
               case 13 -> 38;
               case 14 -> 35;
               case 15 -> 59;
               case 16 -> 10;
               case 17 -> 33;
               case 18 -> 4;
               case 19 -> 45;
               case 20 -> 3;
               case 21 -> 49;
               case 22 -> 47;
               case 23 -> 1;
               case 24 -> 42;
               case 25 -> 41;
               case 26 -> 30;
               case 27 -> 15;
               case 28 -> 16;
               case 29 -> 25;
               case 30 -> 28;
               case 31 -> 55;
               case 32 -> 60;
               case 33 -> 19;
               case 34 -> 43;
               case 35 -> 20;
               case 36 -> 6;
               case 37 -> 37;
               case 38 -> 14;
               case 39 -> 63;
               case 40 -> 2;
               case 41 -> 22;
               case 42 -> 36;
               case 43 -> 0;
               case 44 -> 27;
               case 45 -> 29;
               case 46 -> 56;
               case 47 -> 24;
               case 48 -> 31;
               case 49 -> 57;
               case 50 -> 40;
               case 51 -> 62;
               case 52 -> 5;
               case 53 -> 7;
               case 54 -> 34;
               case 55 -> 23;
               case 56 -> 8;
               case 57 -> 48;
               case 58 -> 58;
               case 59 -> 54;
               case 60 -> 46;
               case 61 -> 32;
               case 62 -> 61;
               default -> 26;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = ")R?\f%P5H=P?D%KvA;L#N,\f>H6LvƲ";
      j[1] = "hfdFEd\u001dFoIT+`^|N]b\b";
      j[2] = "\u001c$5XxX\u0000>7\u0004bL\u0010=|\u0015e_\u0016x!\u0013~Y\u001a85XYH\u0007\";\u0018m";
      j[3] = "k\n\u001d~*p`\u0005\f1K~k\u000e\bk";
      j[4] = "\u0004\u001b\u0015;\u0006\u0015\u000f\u0014\u0004tj\u0016\u0001\u0016\u0006;F";
      j[5] = boolean.class;
      k[5] = "java/lang/Boolean";
      j[6] = "h\"\rKb\"t8\u000f\u0017x6d;D\u0006|>b>\u001eKq'n~\f\u0000q#r\"\u000fK}8c%\u0006\u0000>\u0003h7\r\tu6e<\u000f(\u007f3r<\u000f";
      j[7] = "\u00044H\u000fW.\u0018.JSM:\b-\u0001BI2\u000e([\u000fL6\u001b*\u0001δ";
      j[8] = "\u001bT,]'m\u0007N.\u0001=y\u0017Me\u0010:j\u0011\b8\u0016!l\u001dH,]\u0017w\u001bJ.\u0012;K\u0011R?\u001a;\u007f";
      j[9] = "GU26qtGU%j}{]\u001e%t}nZow--";
      j[10] = "M\u001e]Sw\u001fM\u001eJ\u000f{\u0010WUJ\u0011{\u0005P$\u001aL*";
      j[11] = "KXM,:eKXZp6jQ\u0013Zn6\u007fVb\u000e6a";
      j[12] = "rI9d-MnS;87Y~Pp)3QxU*d>Ht\u0015+>6Tn\u0015\u0017$)]sO18&miR29";
      j[13] = int.class;
      k[13] = "java/lang/Integer";
      j[14] = "kuX\u001d&kkuOA*dq>O_*qvO\u001a\u0000}";
      j[15] = "\u001cjE\u0000Z\u0015\u001cjR\\V\u001a\u0006!RBV\u000f\u0001P\u0007\u001d\u000f";
      j[16] = void.class;
      k[16] = "java/lang/Void";
      j[17] = "j0\u007f\u0001\u0000?v*}]\u001a+f)6L\u001e#`,l\u0001\u0013:ll_C\u001d(d.k";
      j[18] = "\\\u0017\t~\u0005_\\\u0017\u001e\"\tPF\\\u001e<\tEA-LhX\u0004";
      j[19] = "\u0018\"2t*8\u0018\"%(&7\u0002i%6&\"\u0005\u0018wm~c";
      j[20] = "\u0004mQ@\"Q\beP\u000bk]\boQ\u0001+\u0010\u0004mP\u0002 ]\u0013,p\u00076J\u0014";
      j[21] = "Zl\u0019\u001f\tM/L\u0012\u0010\u0018\u0002NB\u0019\u001b\u001cX:";
      j[22] = "<~N\u0011Ge\"vT^(b$~A<\u0000c\"";
      j[23] = "\n\u0019dZz#\u0016\u0003f\u0006`7\u0006\u0000-\u0017d?\u0000\u0005wZa;\u0015\u0007-\u0006m8\u0001\u000eqZԩ";
      j[24] = "\u0007K`[\u0001X\fDq\u0014|@\u001fCx]";
      j[25] = "Su]Z&*Oo_\u0006<>_l\u0014\u001786YiNZ5/U)\\\u00115+Iu_Z90XrV\u0011z\u0012ScO\u00181\u001c]s_\u0013;-E";
      j[26] = "\r5Y7mm\u0011/[kwy\u0001,\u0010zpj\u0007i\\pq|L\u0005Ww{U\u0003)_~zj &M|";
      j[27] = "\u0005+<\u0004\u001ea\u00191>X\u0004u\t2uI\u0000}\u000f7/\u0004\rd\u0003w=O\r`\u001f+>\u0004\u0001{\u000e,7OBY\u0005=.F\t";
      j[28] = "U'XWXz|\u001eDMZ&f\nTN\u00117a\u0019R\u000bL1z\u001f^KXz]\u000eCQV:iP";
      j[29] = "Dot!HI\b908,ҪyhqxJK\u001f$'<S";
      j[30] = "2]Ika?=XOxQj8QGy\u00064i\u0001\u001c\u0015=niY]%jy#N";
      j[31] = "pW%\u0018Qh%V%E!lpI\u000b\u000e[clr#\u000f]\npNxJS1zM:\u0010!d\u007f]y\f\u0018vvI?t";
      j[32] = "hr.X^\u0013)'-\u001ff\u0006<j\u0014M\u0002\u0014<\u0016pB\u0007Q+f0\u001e\t\u0012Q";
      j[33] = "C.W\u0015P\u0004\u0017=\r\u0010;\u0000\u001d(\u000e\u0007lWC\u007fVk\u0004\u001fExPVI\u0015\u0016#";
      j[34] = "s\u0004<;:\u0000qWk6]Ɠ\u001cY3a<\u0012vIo!,\u007f|\u00061=0\u0015lZq-]";
      j[35] = "v\b\u001cX\u0001!\"\u001bF]j%(\u000eEJ=rv]\u0018&[2q\b\\L\u000f\"6\u001e";
      j[36] = "3\u001e\u0011Ng%g\rKK\f!m\u0018H\\[v2E\u00130e/h\u0018CTaq|\n";
      j[37] = "y8W3P9v=Q `ls4Y!72,`\fM\fh\"<C}[\u007fh+";
      j[38] = "\u0015\b?zfvU\u00049z\\{I\u0001=h5wp\u000f=x1\u0011\u0015\u001f:t'+\u0016W%=\\";
      j[39] = "D$ApDWCs\u0013w8\u0004%)N'YEO9\u0012gI(EvL{UBU*\fk8";
      j[40] = "H\u0010_K0:Q\b\u001cL\u000b*D\u000eLVw=S:@Qw1O\u000eV-i+RZVGp4C]-Gh7Q\u000eIJzn\u0014a";
      j[41] = "r\u000e\u0015tX(>XQm<ҊO\u0005FwEw=VAtX";
      j[42] = "\u0002\u0019iC%U\r\u001coP\u0015\u0000\b\u0015gQB^PI2=y\u0004Y\u001d}\r.\u0013\u0013\n";
      j[43] = "Rez\n\u0019G\u001e3>\u0013}Ëob:WA^\u0015=t\u0016\u0011";
      j[44] = "0`\n\u0004bT|6N\u001d\u0006[\rdO\u001dhSf7\bS~23 J\fgY`g\u0004\u001a\u0006";
      j[45] = "9Y%\u0005\u0015=6\\#\u0016%h3U+\u0017r6l\tv{Ilb]1K\u001e{(J";
      j[46] = "\f\u001b\u001au($\u0003\u001e\u001cf\u0018q\u0006\u0017\u0014gO/ZKL\u000btuW\u001f\u000e;#b\u001d\b";
      j[47] = "X&eFtb\u0014p!_\u0010Еe'#Ca\u007f_$k\\(";
      j[48] = "F7\u001b\u000b.$I2\u001d\u0018\u001eqL;\u0015\u0019I/\u0016nHuru\u001d3\u000fE%bW$";
      j[49] = "\u000eC\"=eh\u0001F$.U=\u0004O,/\u0002cZ\u0018uC99UG6sn.\u001fP";
      j[50] = "\u0014F\u001e\u001a\u0004B^KG%˓!VB\u0006\u0014VN\u0015J\u0007%";
      j[51] = "-t\u0000\u001e%dmx\u0006\u001e\u001f}\u007f~\u001b\fXm\u0016!\u001f\u0002nx,\"W\u001d'\u0003-t\u0000\u001e%dmx\u0006\u001e\u001f";
      j[52] = "9@\u0002vQ\u0016q@B-!\u0001dB`#E\u0003bBV\"a\tuTR4z\nnB;\u007fM\u000bp\u0007I,J\bm>";
      j[53] = "zH\u0017eX\fuM\u0011vhYpD\u0019w?\u0007!\u0019A\u001b\u0004]!L\u0003+SJk[";
      j[54] = "1D>1Ol>A8\"\u007f9;H0#(gg\u001ckO\u0013=j@*\u007fD* W";
      j[55] = "6\u001fC\tvU9\u001aE\u001aF\u0000<\u0013M\u001b\u0011^aE\u0019w*\u0004m\u001bWG}\u0013'\f";
      j[56] = "\nS~\u0016\r \u0005Vx\u0005=u\u0000_p\u0004j+X\f)hQqQWjX\u0006f\u001b@";
      j[57] = "a\u000eBx;(n\u000bDk\u000b}k\u0002Lj\\#5R\u0018\u0006gy:\nV60np\u001d";
      j[58] = "\u0017\u000b#`\u001a\u0004\u001aH2**#0.\u0018\u001d*\u001c\b\u000bmaR\u0011K\u001a'";
      j[59] = "?VOp_Do[\u0011x?Jxk\u0019&POn[~rFHrLDq\u000eW;7";
      j[60] = "D\u001fe>~<\u0010\u000f\"(\u00033\u0018\u001a=2o\u0001OWgh\u0003<\u0016\u0001%:g1\u0004X`U";
      j[61] = "rftJ|4g\"5Z\u00114s\u001d{J,/sw/Yv*";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(269417685439036L, 0L);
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
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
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
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(269417685439036L, 0L);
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
                     j[var4] = var19;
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
               var23 = D(269417685439036L, 0L);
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
         if (var8 != 204 && var8 != 165 && var8 != 195 && var8 != 'B') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 238) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 165) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 195) {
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

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_8756DD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
