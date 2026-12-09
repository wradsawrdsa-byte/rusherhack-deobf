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
import java.util.LinkedList;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.events.player.EventPlayerUpdate;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class C_09F2E8 extends TextHudElement {
   private double Ρ;
   private final EnumSetting<Enum_D87E9F> Ӳ;
   private final LinkedList<Double> º;
   private final NumberSetting<Double> Ǹ;
   private final BooleanSetting ě;
   private static final long e = C_D10D50.a(3403876052908016333L, -5140213111381931480L, MethodHandles.lookup().lookupClass()).a(252452947656254L);
   private static final String[] f;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] q = new Object[62];
   private static final String[] u = new String[62];

   @Override
   public String getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_09F2E8.e J
      // 03: ldc2_w 133656522701516
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: aload 4
      // 0d: ldc2_w -5297187405861452091
      // 10: lload 1
      // 11: pop2
      // 12: pop2
      // 13: getfield org/rusherhack/client/impl/C_09F2E8.Ρ D
      // 16: bipush 2
      // 17: bipush 1
      // 18: dup
      // 19: pop2
      // 1a: ldc2_w -5297281197654603361
      // 1d: lload 1
      // 1e: pop2
      // 1f: pop2
      // 20: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 23: sipush 31001
      // 26: ldc2_w 6642824266204759952
      // 29: lload 1
      // 2a: lxor
      // 2b: pop2
      // 2c: pop
      // 2d: ldc " b/s"
      // 2f: invokedynamic makeConcatWithConstants (DLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 34: astore 3
      // 35: aload 4
      // 37: ldc2_w -5297187405861452091
      // 3a: lload 1
      // 3b: pop2
      // 3c: pop2
      // 3d: getfield org/rusherhack/client/impl/C_09F2E8.Ρ D
      // 40: ldc2_w 3.6
      // 43: dmul
      // 44: bipush 4
      // 45: bipush 5
      // 46: ixor
      // 47: dup
      // 48: dup
      // 49: pop2
      // 4a: ldc2_w -5297281197654603361
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: invokestatic org/rusherhack/core/utils/MathUtils.round (DI)D
      // 53: sipush 22412
      // 56: ldc2_w 8603631800770783494
      // 59: lload 1
      // 5a: lxor
      // 5b: pop2
      // 5c: pop
      // 5d: ldc " km/h"
      // 5f: invokedynamic makeConcatWithConstants (DLjava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 64: astore 0
      // 65: aload 4
      // 67: ldc2_w -5296386592361721981
      // 6a: lload 1
      // 6b: pop2
      // 6c: pop2
      // 6d: getfield org/rusherhack/client/impl/C_09F2E8.Ӳ Lorg/rusherhack/core/setting/EnumSetting;
      // 70: ldc2_w -5296526100530952492
      // 73: lload 1
      // 74: pop2
      // 75: pop2
      // 76: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 79: checkcast org/rusherhack/client/impl/Enum_D87E9F
      // 7c: ldc2_w -5298242825766039739
      // 7f: lload 1
      // 80: pop2
      // 81: pop2
      // 82: invokevirtual java/lang/Enum.ordinal ()I
      // 85: tableswitch 27 0 2 50 69 71
      // a0: new java/lang/MatchException
      // a3: dup
      // a4: aconst_null
      // a5: dup
      // a6: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // a9: athrow
      // aa: ldc2_w -5296352606502616986
      // ad: lload 1
      // ae: pop2
      // af: pop2
      // b0: checkcast java/lang/MatchException
      // b3: invokestatic org/rusherhack/client/impl/C_09F2E8.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // b6: athrow
      // b7: aload 3
      // b8: bipush 0
      // b9: ifne b8
      // bc: areturn
      // bd: ldc2_w -5296352606502616986
      // c0: lload 1
      // c1: pop2
      // c2: pop2
      // c3: checkcast java/lang/MatchException
      // c6: invokestatic org/rusherhack/client/impl/C_09F2E8.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // c9: athrow
      // ca: aload 0
      // cb: areturn
      // cc: aload 0
      // cd: aload 3
      // ce: sipush 24549
      // d1: ldc2_w 3343197421271277933
      // d4: lload 1
      // d5: lxor
      // d6: pop2
      // d7: pop
      // d8: ldc " ("
      // da: swap
      // db: ldc ")"
      // dd: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // e2: areturn
   }

   @Subscribe
   private void Ⱦ(EventPlayerUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_09F2E8.e J
      // 003: ldc2_w 61492615964970
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: ldc2_w -1900752592827195839
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/client/impl/C_7A0C66.ʊ ()[Lorg/rusherhack/core/setting/Setting;
      // 015: ldc2_w -1901681831587444049
      // 018: lload 2
      // 019: pop2
      // 01a: pop2
      // 01b: invokestatic org/rusherhack/client/api/utils/PlayerUtils.getCurrentSpeed ()D
      // 01e: ldc2_w -1902412671533826463
      // 021: lload 2
      // 022: pop2
      // 023: pop2
      // 024: getstatic org/rusherhack/client/impl/Module_ADEFEA.Ѹ F
      // 027: f2d
      // 028: dmul
      // 029: ldc2_w 20.0
      // 02c: dmul
      // 02d: dstore 5
      // 02f: astore 4
      // 031: aload 1
      // 032: dup
      // 033: ldc2_w -1901566874583174818
      // 036: lload 2
      // 037: pop2
      // 038: pop2
      // 039: getfield org/rusherhack/client/impl/C_09F2E8.º Ljava/util/LinkedList;
      // 03c: dload 5
      // 03e: ldc2_w -1902540409072970441
      // 041: lload 2
      // 042: pop2
      // 043: pop2
      // 044: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 047: ldc2_w -1901440075385859665
      // 04a: lload 2
      // 04b: pop2
      // 04c: pop2
      // 04d: invokevirtual java/util/LinkedList.add (Ljava/lang/Object;)Z
      // 050: pop
      // 051: ldc2_w -1901566874583174818
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: getfield org/rusherhack/client/impl/C_09F2E8.º Ljava/util/LinkedList;
      // 05a: ldc2_w -1901280698837981056
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: invokevirtual java/util/LinkedList.size ()I
      // 063: i2d
      // 064: aload 1
      // 065: ldc2_w -1901860372837766494
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: getfield org/rusherhack/client/impl/C_09F2E8.Ǹ Lorg/rusherhack/core/setting/NumberSetting;
      // 06e: ldc2_w -1902564199166520014
      // 071: lload 2
      // 072: pop2
      // 073: pop2
      // 074: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 077: checkcast java/lang/Double
      // 07a: ldc2_w -1901997720941394598
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: invokevirtual java/lang/Double.doubleValue ()D
      // 083: ldc2_w 20.0
      // 086: dmul
      // 087: dcmpl
      // 088: ifle 0c5
      // 08b: aload 1
      // 08c: dup
      // 08d: ldc2_w -1901566874583174818
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: getfield org/rusherhack/client/impl/C_09F2E8.º Ljava/util/LinkedList;
      // 096: ldc2_w -1901582780759435767
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: invokevirtual java/util/LinkedList.removeFirst ()Ljava/lang/Object;
      // 09f: pop
      // 0a0: aload 4
      // 0a2: ifnonnull 0ed
      // 0a5: goto 0b5
      // 0a8: ldc2_w -1902246102447697024
      // 0ab: lload 2
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast java/lang/MatchException
      // 0b1: invokestatic org/rusherhack/client/impl/C_09F2E8.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0b4: athrow
      // 0b5: goto 051
      // 0b8: ldc2_w -1902246102447697024
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: checkcast java/lang/MatchException
      // 0c1: invokestatic org/rusherhack/client/impl/C_09F2E8.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0c4: athrow
      // 0c5: aload 1
      // 0c6: aload 4
      // 0c8: ifnonnull 15f
      // 0cb: ldc2_w -1901004406720421057
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: getfield org/rusherhack/client/impl/C_09F2E8.ě Lorg/rusherhack/core/setting/BooleanSetting;
      // 0d4: ldc2_w -1902564199166520014
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0dd: goto 0ed
      // 0e0: ldc2_w -1902246102447697024
      // 0e3: lload 2
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/lang/MatchException
      // 0e9: invokestatic org/rusherhack/client/impl/C_09F2E8.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0ec: athrow
      // 0ed: checkcast java/lang/Boolean
      // 0f0: ldc2_w -1902111526083335794
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 0f9: ifeq 15e
      // 0fc: aload 1
      // 0fd: aload 4
      // 0ff: ifnonnull 15f
      // 102: goto 112
      // 105: ldc2_w -1902246102447697024
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: checkcast java/lang/MatchException
      // 10e: invokestatic org/rusherhack/client/impl/C_09F2E8.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 111: athrow
      // 112: ldc2_w -1901566874583174818
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: getfield org/rusherhack/client/impl/C_09F2E8.º Ljava/util/LinkedList;
      // 11b: ldc2_w -1901222390623254643
      // 11e: lload 2
      // 11f: pop2
      // 120: pop2
      // 121: invokeinterface java/util/Collection.stream ()Ljava/util/stream/Stream; 1
      // 126: invokedynamic applyAsDouble ()Ljava/util/function/ToDoubleFunction; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)D, java/lang/Number.doubleValue ()D, (Ljava/lang/Double;)D ]
      // 12b: ldc2_w -1902326954011029298
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: checkcast java/util/function/ToDoubleFunction
      // 134: invokeinterface java/util/stream/Stream.mapToDouble (Ljava/util/function/ToDoubleFunction;)Ljava/util/stream/DoubleStream; 2
      // 139: ldc2_w -1901046341603528709
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: invokeinterface java/util/stream/DoubleStream.average ()Ljava/util/OptionalDouble; 1
      // 144: dup
      // 145: astore 0
      // 146: ldc2_w -1900719271612651514
      // 149: lload 2
      // 14a: pop2
      // 14b: pop2
      // 14c: invokevirtual java/util/OptionalDouble.isPresent ()Z
      // 14f: ifeq 15e
      // 152: aload 0
      // 153: ldc2_w -1901431124198229595
      // 156: lload 2
      // 157: pop2
      // 158: pop2
      // 159: invokevirtual java/util/OptionalDouble.getAsDouble ()D
      // 15c: dstore 5
      // 15e: aload 1
      // 15f: dload 5
      // 161: ldc2_w -1901976459556301533
      // 164: lload 2
      // 165: pop2
      // 166: pop2
      // 167: putfield org/rusherhack/client/impl/C_09F2E8.Ρ D
      // 16a: return
   }

   public C_09F2E8() {
      long var1 = e ^ 80408928792501L;
      short var10000 = 31309;
      long var10001 = 4319434666312061371L ^ var1;
      short var10009 = 25706;
      long var10010 = 6683326208139153310L ^ var1;
      super("Speed");
      int var10011 = 23516;
      long var10012 = 5261309702419542062L ^ var1;
      var10012 = 2523362640449962699L;
      String var28 = "q+]=I<Y#Y H";
      var10012 = 2522468209541054138L;
      this.Ӳ = new EnumSetting<>(var28, Enum_D87E9F.BPS);
      short var23 = 13232;
      long var29 = 7507775656345245767L ^ var1;
      long var30 = 2523999580972518717L;
      String var24 = Pair.$("h>L:H/L");
      var10011 = 2 & 5;
      boolean var10013 = true;
      var10012 = 2522699174093777786L;
      this.ě = new BooleanSetting(var24, Boolean.valueOf((boolean)var10011));
      var10009 = 10562;
      var10010 = 8433426201155076791L ^ var1;
      var10010 = 2523362640449962699L;
      String var22 = Scrollbar.$("Time");
      long var32 = 2524178938960663464L;
      Double var27 = 2.0;
      var10012 = 2524178938960663464L;
      Double var33 = 0.5;
      long var38 = 2524178938960663464L;
      this.Ǹ = new NumberSetting<>(var22, var27, var33, 10.0);
      this.º = new LinkedList<>();
      long var10005 = 2523613039213220796L;
      this.Ρ = 0.0;
      long var10003 = 2523999580972518717L;
      String var10002 = Pair.$("The player's current speed");
      var10003 = 2522774502176349151L;
      this.setDescription(var10002);
      var10001 = 2522359236522861984L;
      BooleanSetting var3 = this.ě;
      int var8 = 5 >> 2;
      Setting[] var5 = new Setting[5 >> 2];
      boolean var9 = true;
      int var10 = 5 >> 3;
      boolean var15 = true;
      var10005 = 2523215211221494845L;
      var5[var10] = this.Ǹ;
      e<"È">(var3, var5, 2524068574809199859L, var1);
      boolean var11 = true;
      Setting[] var6 = new Setting[2];
      boolean var12 = true;
      int var13 = 2 & 5;
      boolean var17 = true;
      var10005 = 2523780345708337914L;
      var6[var13] = this.Ӳ;
      int var14 = 5 >> 2;
      int var19 = 5 >> 2;
      var10005 = 2522359236522861984L;
      var6[var14] = this.ě;
      e<"È">(this, var6, 2523170448481983452L, var1);
   }

   static {
      l();
      long var0 = e ^ 113477560900242L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[8];
      int var7 = 0;
      String var6 = "\u000bèÔ\u0002½\u008c«z\u008fq>å\u001aOÀE\u0018Gÿ(LûìBª&\u0090\u0099\u001ds\u0094\u0005:ièª*ûÝ©.8q¸\u0016âÚ\u0080Ô\u0005×áÎ{H\u009c/}|ÛI\u0086x\u0084±F\u001c÷\u009dÓäÅ\"\u001eÂ¦ÇjgR\u0086\u00adA\u009f\u0001 µó·Û\"\u0012>¿±ü¹à\u0010ÈÚ°:\nKÄðÚst`k7\u0085è\u0010ÿ÷\u0095\u0095\u0084G\r`¯AÞ\u001c\u0085-¡w\u0010àÛ\u0016k\u00ad8Ñ\u001dO\u0088BC\u0013|Q\u008f";
      int var8 = "\u000bèÔ\u0002½\u008c«z\u008fq>å\u001aOÀE\u0018Gÿ(LûìBª&\u0090\u0099\u001ds\u0094\u0005:ièª*ûÝ©.8q¸\u0016âÚ\u0080Ô\u0005×áÎ{H\u009c/}|ÛI\u0086x\u0084±F\u001c÷\u009dÓäÅ\"\u001eÂ¦ÇjgR\u0086\u00adA\u009f\u0001 µó·Û\"\u0012>¿±ü¹à\u0010ÈÚ°:\nKÄðÚst`k7\u0085è\u0010ÿ÷\u0095\u0095\u0084G\r`¯AÞ\u001c\u0085-¡w\u0010àÛ\u0016k\u00ad8Ñ\u001dO\u0088BC\u0013|Q\u008f"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = e(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     f = var9;
                     o = new String[8];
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

                  var6 = "L§\u0006rúþ\u0084õT\u0080Ð\u0089Z\u0012Ú\u0013k©CðÀìÌ¹ü\u0006\u001dJUJ± \u0010«)+uúÌ ºÀXÛ,Úxc\u009a";
                  var8 = "L§\u0006rúþ\u0084õT\u0080Ð\u0089Z\u0012Ú\u0013k©CðÀìÌ¹ü\u0006\u001dJUJ± \u0010«)+uúÌ ºÀXÛ,Úxc\u009a".length();
                  var5 = ' ';
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static MatchException a(MatchException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2299;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_09F2E8", var10);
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
         o[var5] = e(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_09F2E8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int S(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 28;
               case 1 -> 52;
               case 2 -> 17;
               case 3 -> 36;
               case 4 -> 53;
               case 5 -> 29;
               case 6 -> 49;
               case 7 -> 25;
               case 8 -> 31;
               case 9 -> 62;
               case 10 -> 60;
               case 11 -> 33;
               case 12 -> 59;
               case 13 -> 11;
               case 14 -> 6;
               case 15 -> 2;
               case 16 -> 12;
               case 17 -> 15;
               case 18 -> 38;
               case 19 -> 20;
               case 20 -> 56;
               case 21 -> 0;
               case 22 -> 19;
               case 23 -> 30;
               case 24 -> 50;
               case 25 -> 63;
               case 26 -> 37;
               case 27 -> 26;
               case 28 -> 22;
               case 29 -> 7;
               case 30 -> 34;
               case 31 -> 5;
               case 32 -> 55;
               case 33 -> 48;
               case 34 -> 32;
               case 35 -> 10;
               case 36 -> 3;
               case 37 -> 44;
               case 38 -> 8;
               case 39 -> 21;
               case 40 -> 46;
               case 41 -> 4;
               case 42 -> 43;
               case 43 -> 27;
               case 44 -> 58;
               case 45 -> 13;
               case 46 -> 40;
               case 47 -> 39;
               case 48 -> 45;
               case 49 -> 61;
               case 50 -> 47;
               case 51 -> 41;
               case 52 -> 57;
               case 53 -> 24;
               case 54 -> 1;
               case 55 -> 42;
               case 56 -> 14;
               case 57 -> 54;
               case 58 -> 9;
               case 59 -> 18;
               case 60 -> 35;
               case 61 -> 16;
               case 62 -> 51;
               default -> 23;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void l() {
      q[0] = ".)J\u0019\u0013{%&[Vyx1*P\u001d";
      q[1] = double.class;
      u[1] = "java/lang/Double";
      q[2] = "V\u0001_0\u0010+J\u001b]l\n?Z\u0018\u0016}\u000e7\\\u001dL0\u000b3I\u001f\u0016Ӌ";
      q[3] = "we9_\u001d3im#\u0010\u007f/so*Z\u007f/np";
      q[4] = "\u000f6&zh`\u0004975\tn\u000f23o";
      q[5] = "b#GN\u0013'|+]\u0001r\"|+^A\\>L-DMQ7";
      q[6] = "\u0017|\u0005*\u0001t\u000bf\u0007v\u001b`\u001beLg\u001cs\u001d \u0011a\u0007u\u0011`\u0005* d\fz\u000bj\u0014";
      q[7] = boolean.class;
      u[7] = "java/lang/Boolean";
      q[8] = int.class;
      u[8] = "java/lang/Integer";
      q[9] = "Q[\u007f>PNMA}bJZ]B6sNR[Gl>KVNE6ա";
      q[10] = float.class;
      u[10] = "java/lang/Float";
      q[11] = "\u0013m(u\u00049\u0018b9:g4\ro6QR6\u001c|*}E;";
      q[12] = "\u0016>uW8e\b6o\u0018ed\u000e:b[8C\b-fW{";
      q[13] = "\f\u0007\u00048kn\u0010\u001d\u0006dqz\u0000\u001eMuvi\u0006[\u0010smo\n\u001b\u00048[t\f\u0019\u0006wwH\u0006\u0001\u0017\u007fw|";
      q[14] = "]zu\"9\u0016Cromq\u0016Yxw*x\r\u0019Ol\u0007x\u0016Uwf\u0005b\rToj,y";
      q[15] = "5u\u001b^\u001a~+}\u0001\u0011G\u007f-q\fR\u001aO0a\u000fSQX+f\b^Y";
      q[16] = "W\u00069Cz\u007f\\\t(\f\u0016|R\u000b*C:";
      q[17] = "GyG\u001cl\f[cE@v\u0018K`\u000eQq\u000bM%SWj\rAeG\u001cP\fEiE@M\u001c\\\u007fI\\y";
      q[18] = "\u001fUfP\u0004\u000e\u0003Od\f\u001e\u001a\u0013L/\u001d\u001a\u0012\u0015IuP\u0017\u000b\u0019\tt\n\u001f\u0017\u0003\tQ\u0012\u0017\u0002\u0015UT\n\u001f\u0017\u0003";
      q[19] = "t0!K,\u0004h*#\u00176\u0010x)h\u00062\u0018~,2K7\u001ck.hр";
      q[20] = "B\u000f_\u001b-Zk6C\u0001/\u0006q\"S\u0002d\u0017v1UG9\u0011m7Y\u0007-ZJ&D\u001d#\u001a~x";
      q[21] = "z\u0017ph<jf\rr4&~v\u000e9%!mpKd#:k|\u000bph\u000bq`\bD#:k|\u000bp";
      q[22] = ";gO2)L'}Mn3X7~\u0006\u007f4K1;]h2U';e}/Q\u0001aAp(";
      q[23] = "yy;\u001dTeec9ANqu`rPJyse(\u001dO}fgrЉ";
      q[24] = "Bd8r6J^~:.,^N}q?+MH8*(-S^8\u000f=-M";
      q[25] = "\u0015\u000e6\nlp\u001e\u0001'E\u0011h\r\u0006.\f";
      q[26] = "u\u001d\u0001\u000142\\$\u001d\u001b6nF0\r\u0018}\u007fA#\u000b] yZ%\u0007\u001d42}4\u001a\u0007:rIj";
      q[27] = void.class;
      u[27] = "java/lang/Void";
      q[28] = "O2\u0000+U\u0019S(\u0002wO\rC+IfK\u0005E.\u0013+F\u001cIn\u0001`F\u0018U2\u0002+O\u0019Dn/pC)L%\n`I\u0018";
      q[29] = "p_\u001f\u0011}<lE\u001dMg(|FV\\`;z\u0003\u001eZn=j_\u001d\u0011F\u000fzL\fJ},\\B\u0016Yf.j_\u0019]c,";
      q[30] = "K2!j\\Ub\u000b=p^\tx\u001f-s\u0015\u0018\u007f\f+6H\u001ed\n'v\\UC\u001b:lR\u0015wE";
      q[31] = "7\"n\tw`+8lUmt;;'Di|=>}\tde1~|Sly+~fEop;$z\tVv*?eKgt*";
      q[32] = "&v*<'T;%0#^\bF( :,Fvt+ =$&'/(<\u0014z,59^";
      q[33] = "35\u007f;_\u001f6j79b\u0016c7\u001c \b$b';<\u0004\u0010t[$ \u0004\u001f4jwcXD\u000f9wcZ\u0003}c.0\u0018\u007f";
      q[34] = "[\u00079|7.@\rb\u0017/~\\KjP?\u0017EJhfn(^\u000e{\u00172&\u0006]a.),]6";
      q[35] = "e2C\u001f\u000b\u0017`m\u000b\u001d6\u00184 %\u0010R\n4\\@E\\Nb0\u0006\u001dL\u0019Y";
      q[36] = "87X`b+g(@&\u001bе\u0006qN|a5d/A~d";
      q[37] = "\u0003\bGA43\n\u0015V\u001dUҭ:\u0018C\u001ao)F\u0015\u0002\u00018";
      q[38] = "0!I\u0014)\b9<XHH\u0005\tc@X4\u00176g\nO*l6-AT3S2gVJH";
      q[39] = "C\u007f/\u0002\f>\u0016{&Pa0\u001acC[-2\u000eq{Qa<M#&U\u000b8\u001fkf<\u000bo\u0001rf^\u0018j\u0003v\u001f";
      q[40] = "\u000771aJt\u0001f,:wg\n`$l\u001ek3n$|\u001a\rQy':Mc\u0006{=|w";
      q[41] = "vX`\u0001J%`[>N{/\u007fJeR{(dXr\u0001D3 K\u0003\u0003\u00054%\u000bm[\u0007+h7~B\u0014$'\be\u0006\u0007U";
      q[42] = "\f_+x0G\u0005B:$QΊ5_/+ \u001c\nDk8";
      q[43] = "56_n_\u000b.<\u0004\u0005UU+m\u0005hg[2z\f\u0005DN9v^:_\n*\u0007";
      q[44] = "\u001dC9\\\"\\B\u001f+\u0019X@\u0013I!\u001c$W\u0004}-\u001b$[\u0018I;g;G\u0018F{Vh\u0004D\u001d@\u0005h\u0004FZ2_1W\u0004&";
      q[45] = "0\u0013I}~G9\u000eX!\u001fǓ\t\u0005\u00003oM3\u0014X# ";
      q[46] = "{h}1Trsmx+:t}kX(@a}qo\u000eBv}{\u0013(Fta(,3\u0002g\u0010";
      q[47] = "Z\u00055\u001cMW\\BaC$\t>\u001eeMVG\u000eBnWG%^\u0011j_F\u0015\u0002\u001apN$";
      q[48] = "w:FtlF~'W(\r\u0090N}X.gN46O&t";
      q[49] = "7:Z=5q|-R.Yq`9[)4El&G+Y016\u0005l5vi&RW";
      q[50] = "\u0017\u0014}\u001b\u007f\"I\u0006`\u001b\u0010rA\u001aO\u001b\\zQ\fb\r\u0010`P\tw_/{\u0014\u001a\u0006";
      q[51] = "/BN\u001e!ndUF\rM}yH(Oq~,\u001fD\t)n{$\u0014\n*//JC\b0i\u0015";
      q[52] = "t\u0002M7\u001a\u0006?\u0015E$v\u0007/\u0016F]K\u0002/Y\u00173\u0013\u00000\u0014+";
      q[53] = "-&\u0013tH\u0013+w\u000e/u\u0014.r\u001fy2\u0004G*\u001csNP)}\u001ei\bj-&\u0013tH\u0013+w\u000e/u";
      q[54] = "\b ,q;\u0016\u000b\"-pIS\u0007 \u0004l2C\u0010=0}(O\f\\(n)Z\blte3Kj>x?qT\u0018d!l3(";
      q[55] = "f4b\u0017q\u001c-#j\u0004\u001d\u001d (i\u0014xfl64Cp\r92=\u0011\u001d";
      q[56] = "\u0005.O\u0013\u0000g\f3^OaĐ<b\tRZ|A<^S\u001f";
      q[57] = "\u0000<\u0002\u0004\u001e,\u00139\u0000\u0000g'\u0014k\n\u0004\b#j=\u0002\u0016\u001c!Uc\u0010\u000b\u001cN";
      q[58] = "F\u00118I\u0014nOL&O(Xqs_\u001f\u0011u\u0010\u0014#\u0016Lk\u0016";
      q[59] = "'cIdEF.>Wby]26O;\u0010^HgP<D\u0006&?R#\t:";
      q[60] = ")n=\u001b\u0018Mw| \u001bw\u0013iD<\r\f\u001ft`F\\\t\u0015)&(\u000b\u000b\u000fo\u001c";
      q[61] = "\"\u000fxBvo+\fw\u001fMʕN\u0006j\u001c-,\u007fU)@v\u0017";
   }

   private static Class T(long var0, long var2) {
      Class var5 = null;
      int var4 = S(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field w(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field x(Class var0, String var1, Class var2) {
      Field var3 = w(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = x(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field U(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = T(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = w(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = x(var14[var15], var10, var11);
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
               var12 = T(316828696883883L, 0L);
            }
         }
      }
   }

   private static Method w(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method x(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = w(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = x(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method V(long var0, long var2) {
      int var4 = S(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = T(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = T(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = w(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = T(316828696883883L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = x(var27[var18], var10, var15, var13, var14);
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
               var23 = T(316828696883883L, 0L);
            }
         }
      }
   }

   private static MethodHandle l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 231 && var8 != 201 && var8 != 'x' && var8 != 'q') {
            var11 = V(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 200) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 225) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = U(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'x') {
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

   private static Object l(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = l(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("l".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_09F2E8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
