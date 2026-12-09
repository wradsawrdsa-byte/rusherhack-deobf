package org.rusherhack.client.api.system.waypoint;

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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_243;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Waypoint implements INamed, JsonSerializable {
   private class_243 ɕ;
   private String Ź;
   private boolean R;
   private String è;
   private Dimension Ě;
   private static Setting[] Զ;
   private static final long a = C_D10D50.a(-6105773609729959815L, -1905455899911719613L, MethodHandles.lookup().lookupClass()).a(245026340816825L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[42];
   private static final String[] f = new String[42];

   public Waypoint(String var1, String var2, class_243 var3, Dimension var4) {
      long var5 = a ^ 109658192626008L;
      long var11 = 5158667773812243831L;
      Ɍ();
      int var10010 = 5 >> 2;
      super();
      boolean var10012 = true;
      long var10011 = 5158459398455646874L;
      this.R = (boolean)var10010;
      long var10009 = 5159057038824269104L;
      this.Ź = var1;
      long var10007 = 5159008617853668311L;
      this.è = var2;
      long var10005 = 5159436591935462222L;
      this.ɕ = var3;
      long var10003 = 5158798280127476432L;
      this.Ě = var4;

      try {
         var11 = 5159874195849116761L;
         if (Setting.ԉ()) {
            b<"q">(new Setting[3], 5159092348535042793L, var5);
         }
      } catch (class_151 var8) {
         long var10001 = 5158650472090701559L;
         throw a(var8);
      }
   }

   public void setEnabled(boolean var1) {
      long var2 = a ^ 125367850505601L;
      long var10002 = 1391496564254772803L;
      this.R = var1;
   }

   public class_243 getPos() {
      long var1 = a ^ 124484711547232L;
      long var10001 = 550022662452829046L;
      return this.ɕ;
   }

   @Override
   public String getName() {
      long var1 = a ^ 37456624917486L;
      long var10001 = -7120500384978321530L;
      return this.Ź;
   }

   public String getServer() {
      long var1 = a ^ 121227378122638L;
      long var10001 = 6435211740770325761L;
      return this.è;
   }

   public void setName(String var1) {
      long var2 = a ^ 136186521187009L;
      long var10002 = -864199177201985879L;
      this.Ź = var1;
   }

   public JsonElement serialize() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/api/system/waypoint/Waypoint.a J
      // 003: ldc2_w 80938799903238
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -5419678472167387607
      // 00e: lload 1
      // 00f: invokedynamic q (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: new com/google/gson/JsonObject
      // 017: dup
      // 018: invokespecial com/google/gson/JsonObject.<init> ()V
      // 01b: astore 0
      // 01c: astore 3
      // 01d: sipush 26437
      // 020: ldc2_w 1611607136054513171
      // 023: lload 1
      // 024: lxor
      // 025: pop2
      // 026: pop
      // 027: ldc "\"&&*+-#"
      // 029: aload 0
      // 02a: dup_x1
      // 02b: dup_x2
      // 02c: sipush 15872
      // 02f: ldc2_w 2555447858189588309
      // 032: lload 1
      // 033: lxor
      // 034: pop2
      // 035: pop
      // 036: ldc "Q1X=[+\\7["
      // 038: ldc "="
      // 03a: aload 0
      // 03b: dup_x1
      // 03c: ldc "L"
      // 03e: ldc "?"
      // 040: aload 0
      // 041: dup_x1
      // 042: sipush 30963
      // 045: ldc2_w 5724384523576185252
      // 048: lload 1
      // 049: lxor
      // 04a: pop2
      // 04b: pop
      // 04c: ldc "+P*C=G"
      // 04e: aload 0
      // 04f: sipush 7992
      // 052: ldc2_w 272564599437981292
      // 055: lload 1
      // 056: lxor
      // 057: pop2
      // 058: pop
      // 059: ldc "&&%\""
      // 05b: ldc2_w -5419188604818592839
      // 05e: lload 1
      // 05f: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 064: aload 4
      // 066: ldc2_w -5420489880319977874
      // 069: lload 1
      // 06a: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06f: ldc2_w -5420580353357010106
      // 072: lload 1
      // 073: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc2_w -5420188026774700816
      // 07b: lload 1
      // 07c: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: aload 4
      // 083: ldc2_w -5420555869829187447
      // 086: lload 1
      // 087: invokedynamic A (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w -5420580353357010106
      // 08f: lload 1
      // 090: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w -5419188604818592839
      // 098: lload 1
      // 099: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: aload 4
      // 0a0: ldc2_w -5421161767428167664
      // 0a3: lload 1
      // 0a4: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w -5420261155926749785
      // 0ac: lload 1
      // 0ad: invokedynamic A (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w -5421024154771308136
      // 0b5: lload 1
      // 0b6: invokedynamic q (DJJ)Ljava/lang/Double; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w -5420956768019063709
      // 0be: lload 1
      // 0bf: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w -5420188026774700816
      // 0c7: lload 1
      // 0c8: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: aload 4
      // 0cf: ldc2_w -5421161767428167664
      // 0d2: lload 1
      // 0d3: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w -5420030944721818586
      // 0db: lload 1
      // 0dc: invokedynamic A (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w -5421024154771308136
      // 0e4: lload 1
      // 0e5: invokedynamic q (DJJ)Ljava/lang/Double; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ldc2_w -5420956768019063709
      // 0ed: lload 1
      // 0ee: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w -5419188604818592839
      // 0f6: lload 1
      // 0f7: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: aload 4
      // 0fe: ldc2_w -5421161767428167664
      // 101: lload 1
      // 102: invokedynamic A (Ljava/lang/Object;JJ)Lnet/minecraft/class_243; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ldc2_w -5419805752300893376
      // 10a: lload 1
      // 10b: invokedynamic A (Ljava/lang/Object;JJ)D bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc2_w -5421024154771308136
      // 113: lload 1
      // 114: invokedynamic q (DJJ)Ljava/lang/Double; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w -5420956768019063709
      // 11c: lload 1
      // 11d: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ldc2_w -5420188026774700816
      // 125: lload 1
      // 126: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12b: aload 4
      // 12d: ldc2_w -5419640616905604722
      // 130: lload 1
      // 131: invokedynamic A (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/utils/objects/Dimension; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w -5420350187051200654
      // 139: lload 1
      // 13a: invokedynamic Õ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: ldc2_w -5420580353357010106
      // 142: lload 1
      // 143: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: ldc2_w -5419188604818592839
      // 14b: lload 1
      // 14c: invokedynamic q (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 151: aload 4
      // 153: ldc2_w -5419891554836960828
      // 156: lload 1
      // 157: invokedynamic A (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15c: ldc2_w -5420087320872749995
      // 15f: lload 1
      // 160: invokedynamic q (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 165: ldc2_w -5419107153399096942
      // 168: lload 1
      // 169: invokedynamic Õ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: aload 3
      // 16f: ifnonnull 1a3
      // 172: ldc2_w -5420746149445333241
      // 175: lload 1
      // 176: invokedynamic q (JJ)Z bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17b: ifeq 199
      // 17e: goto 18b
      // 181: ldc2_w -5419766166288925271
      // 184: lload 1
      // 185: invokedynamic q (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18a: athrow
      // 18b: bipush 0
      // 18c: goto 19a
      // 18f: ldc2_w -5419766166288925271
      // 192: lload 1
      // 193: invokedynamic q (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 198: athrow
      // 199: bipush 1
      // 19a: ldc2_w -5419953771849531649
      // 19d: lload 1
      // 19e: invokedynamic q (ZJJ)V bsm=org/rusherhack/client/api/system/waypoint/Waypoint.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: areturn
   }

   public boolean isEnabled() {
      long var1 = a ^ 18846431154454L;
      long var10001 = -7504978428832871724L;
      return this.R;
   }

   public void setServer(String var1) {
      long var2 = a ^ 120960884642554L;
      long var10002 = -7765764067498059659L;
      this.è = var1;
   }

   public boolean deserialize(JsonElement var1) {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public void setPos(class_243 var1) {
      long var2 = a ^ 57467017366741L;
      long var10002 = 727146352554890947L;
      this.ɕ = var1;
   }

   public Dimension getDimension() {
      long var1 = a ^ 119790647061005L;
      long var10001 = 3225339282634676613L;
      return this.Ě;
   }

   public void setDimension(Dimension var1) {
      long var2 = a ^ 3907674002886L;
      long var10002 = 5983554931615852110L;
      this.Ě = var1;
   }

   public static void Ҝ(Setting[] var0) {
      Զ = var0;
   }

   public static Setting[] Ɍ() {
      return Զ;
   }

   static {
      long var9 = a ^ 67992426884988L;
      a();
      Setting[] var10000 = new Setting[2];
      b<"q">(var10000, -6215924862499676979L, var9);
      Cipher var0;
      Cipher var13 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[4];
      int var5 = 0;
      String var4 = "\u008a\u0089äù²Cæ\u0003°\u0090Û³ðQ\u008aî\u0010\u0013Ó\u001förjæóÕª_1í®\u0094Ì";
      int var6 = "\u008a\u0089äù²Cæ\u0003°\u0090Û³ðQ\u008aî\u0010\u0013Ó\u001förjæóÕª_1í®\u0094Ì".length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var14 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     b = var7;
                     c = new String[4];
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

                  var4 = "\u008dè&Í\u008b\u009c+®zÇë\u0091Ô3\u008f\u00adï\u0086è3ÞÖ´¯\u0001ª¶5qSl¯\u0010ÈÍÀG£q\u0002}Ï&È\u0085ÿxM\u008d";
                  var6 = "\u008dè&Í\u008b\u009c+®zÇë\u0091Ô3\u008f\u00adï\u0086è3ÞÖ´¯\u0001ª¶5qSl¯\u0010ÈÍÀG£q\u0002}Ï&È\u0085ÿxM\u008d".length();
                  var3 = ' ';
                  var12 = -1;
            }

            var14 = var4.substring(++var12, var12 + var3);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23958;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])d.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/system/waypoint/Waypoint", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/system/waypoint/Waypoint" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (f[var4] != null) {
         return var4;
      } else {
         Object var5 = e[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 46;
               case 1 -> 62;
               case 2 -> 40;
               case 3 -> 6;
               case 4 -> 37;
               case 5 -> 3;
               case 6 -> 21;
               case 7 -> 38;
               case 8 -> 61;
               case 9 -> 27;
               case 10 -> 23;
               case 11 -> 29;
               case 12 -> 33;
               case 13 -> 55;
               case 14 -> 58;
               case 15 -> 28;
               case 16 -> 59;
               case 17 -> 34;
               case 18 -> 44;
               case 19 -> 16;
               case 20 -> 60;
               case 21 -> 31;
               case 22 -> 63;
               case 23 -> 45;
               case 24 -> 53;
               case 25 -> 35;
               case 26 -> 0;
               case 27 -> 26;
               case 28 -> 18;
               case 29 -> 9;
               case 30 -> 15;
               case 31 -> 14;
               case 32 -> 52;
               case 33 -> 20;
               case 34 -> 48;
               case 35 -> 56;
               case 36 -> 50;
               case 37 -> 36;
               case 38 -> 32;
               case 39 -> 2;
               case 40 -> 39;
               case 41 -> 8;
               case 42 -> 13;
               case 43 -> 10;
               case 44 -> 12;
               case 45 -> 41;
               case 46 -> 49;
               case 47 -> 5;
               case 48 -> 43;
               case 49 -> 51;
               case 50 -> 47;
               case 51 -> 25;
               case 52 -> 1;
               case 53 -> 30;
               case 54 -> 22;
               case 55 -> 42;
               case 56 -> 24;
               case 57 -> 54;
               case 58 -> 17;
               case 59 -> 7;
               case 60 -> 57;
               case 61 -> 11;
               case 62 -> 19;
               default -> 4;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "/uX5XS3oZiBG#l\u0011xFO%iK5KV))LbYR%j\u0011lK_0hVu^\b\u0017fFkEO.s";
      e[1] = "3\u001eB\u001f\u001763\u001eUC\u001b9)UU]\u001b,.$\u0004\u0005I";
      e[2] = "s\u0016*\u0002:Yo\f(^ M\u007f\u000fcO'^yJ>I<Xu\n*\u0002\u001bIh\u0010$B/";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = "\"Gc<Kv.Obw\u0002~2G`<fj.FApF|\"\\";
      e[5] = "\u0004Rk5Ot\u000f]zz2l\u001cZs3";
      e[6] = "#v|0\u000bv(ym\u007fko$uo#";
      e[7] = void.class;
      f[7] = "java/lang/Void";
      e[8] = ":\u0004UQ[#1\u000bD\u001e1 %\u0007OU";
      e[9] = double.class;
      f[9] = "java/lang/Double";
      e[10] = "'Hf:La;RdfVu+Q/wR}-Tu:_d!\u0014t`Wx;\u0014nvTq+Nr:z}%_ogW{&";
      e[11] = "\u0001N\u0013sXZ\nA\u0002<4Y\u0004C\u0000s\u0018";
      e[12] = "?I#<D@#S!`^T3PjqZ\\5U0<_X Wj`S[4^6<ԗ";
      e[13] = "\u0004\f3\u0016V\u0015-5/\fTI7!?\u000f\u001fX029JB^+45\nV\u0015\f%(\u0010XU8{";
      e[14] = "KR#x\"hKR4$.gQ\u00194:.rVhfc~";
      e[15] = "x':e\u001a d=89\u00004t>s(\u0007'r{8=\r;c{.>\n&t'4)\r{D ?8\u000b'~789*4d0";
      e[16] = "\u0002\u0014]\u0003\u000bM+-A\u0019\t\u001119Q\u001aB\u00006*W_\u001f\u0006-,[\u001f\u000bM\n=F\u0005\u0005\r>c";
      e[17] = "\t(\u000e3T=\u0005 \u000fx\u001d5\u0019(\r3y!\u0005)&qV?\u000f)\u0017";
      e[18] = "H\u001ej?\u0014\u0000C\u0011{pu\u000eH\u001a\u007f*";
      e[19] = "?IE\t&gi@MYIԙ\u0006\b@\u000e-`cV\u0011Jv\u0018";
      e[20] = "gT\u0013NC>n[\\%_+\u007fJGAE4h+E\u0014\u001475EOFJ)\u0005";
      e[21] = "n\rSbV!g\u0002\u001c\tɬY5\u001e\u000bsU'w\u0000^u";
      e[22] = "|(c\t m%4f\u0005A{*4Q\u0011&j+\"u\u001aA);)q\f1`9&wk}{w4b\r=i{=\tV,yzbg\t-r{X";
      e[23] = "LM=ZZM@\u0004&\u001d<U\u0018Q)\b{Eq\u000b/\f\u0000ROJm\u001eR+LM=ZZM@\u0004&\u001d<";
      e[24] = "\nQ\b/ 6HO])D&RP\t9\u0013q\b\u0000WUz3Z\u0001\u0014k;qHS";
      e[25] = "\u00078zzUFZ?n2oMQ3sKTVI.y;\u001dTF(\u001e";
      e[26] = "J|#\u0010`RIrh\u0012X\u0015\u001cd.\u0005\u001f\u0005u::P<\u0013\u0010dk\u0014gkJ|#\u0010`RIrh\u0012X";
      e[27] = "?tH\bVr}|UBnǣ\u000f6S\u000b\u0016h\u007f\u007fQ\u0004\u0010\u000f4p_\u0002\t\u007f}rP\u0004n";
      e[28] = "T*/z\u001cS]%`\u0011\u009b+\r(ci\u001c[D*lo";
      e[29] = ">CrSY\u000fg_w_8\u0019h_@K_\biId@8KyB`VH\u0002{Mf1\u0003\ruK\u007fAJ\u000fzM\u0018\fU\u001b8\tvST\u001093";
      e[30] = "6p\u001cC\u000f\u001c?\u007fS(Ӽd>?QV\u0012\u00039kYLhY9d\u001d\u0012\u0006\u00068o\u001c(";
      e[31] = "#T9|Cf*[v\u0017ŕ\u001ezVuoCn3Tzi";
      e[32] = "lc\u0017\b7;elXcȔCd,Z\u001d*$cxR\u0007P";
      e[33] = "\u0014U?\u001b\nK\u001dZpp\u00043\u001f\u0012f\nQPOKg\u001amZNNxL\u000e\n\u0017Ohp";
      e[34] = "\nj>B\\+\u0003eq)W>\u0013xyHR7\tgn)PbXd3GZ0\u0006z\u0003\u0013Rk\fmfM\u0003/W\u0015";
      e[35] = "\u001e%<.\u0006>\u0017*sEųFC4et[+\u001e3q<";
      e[36] = "\u0019n\u0001\n:pOg\tZUǫ /\u0004\r1wEqUIj\u000f\u001dx\u0006\toaBy\r\bU";
      e[37] = "JY4:{;\bGa<\u001f+\u0012X5,H|H\bh@!>\u001a\t(~`|\b[";
      e[38] = "KO]9\"&\tQ\b?F6\u0013N\\/\u0011aI\u001e\u0000Cx#\u001b\u001fA}9a\tM";
      e[39] = "\u000f\u001bxR\\\u000e\u0006\u001479avW\r}]C\u0013\t\\9\u0006";
      e[40] = "ZIG*Jk\u0003UB&+}\fUu2Ll\rCQ9+/\u001dHU/[f\u001fGSH\u0014h\u0010A\u0015q\u0017f[C-uF\u007f\\\u0003C*Gt]9";
      e[41] = "Z%b\u0003E0L`h^,z0&~HT1@o|GRV\u000b`rAK&Bb}G,";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = e[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(f[var4]);
            e[var4] = var5;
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = f[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               e[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     e[var4] = var13;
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
               var12 = b(1298661004287598L, 0L);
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
      Object var5 = e[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = f[var4];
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
               e[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1298661004287598L, 0L);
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
                     e[var4] = var19;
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
               var23 = b(1298661004287598L, 0L);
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
         if (var8 != 'A' && var8 != 'K' && var8 != 223 && var8 != 'S') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 213) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'q') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'A') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'K') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 223) {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/system/waypoint/Waypoint" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
