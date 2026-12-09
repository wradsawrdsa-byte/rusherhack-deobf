package org.rusherhack.client.impl;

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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.C_CA6F47;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class C_089153 implements JsonSerializable {
   public Date Қ;
   public String ѕ;
   public static final SimpleDateFormat Ы;
   public String Ǉ;
   public boolean Ķ;
   public String П;
   private static final long a = C_D10D50.a(5732555925982637581L, -2852580310552562018L, MethodHandles.lookup().lookupClass()).a(47835851098039L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[47];
   private static final String[] f = new String[47];

   static {
      long var9 = a ^ 35070807088747L;
      a();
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
      String var4 = "\u0092þþ\u001bòVûRX\u0012\u0084ð¸¯x\u001aÌä\u0010hhyÿÿ½Åk[ô.ì>\u0018Ë\u0010°õ\bY~\u008a\u0098\u008bqj\u0093Ú\u0011\u0092ñ6\u0000VäH\u001b\u0088\u0018S\u001aòE!Uñ\u001e\u008f\u0098É^0\u0099¸svÞ\u008f?y\u0013\u0019k \u0083G;Û¶K¼\u0098ê\u0086ö¹qvßÚV\u0085Àmì$±×9¡BÝ\r\\Êá\u0010nÅ\"æ\u0014Y\t\tql[\u0018\\ûî\u0017\u0010\u0087½\u009a\u0013y\u0081ËY\u001bþ³=\u0012E\u0010³ 7´uì[ä\u009aI\u0090]&ÃooþCó¨\u0000ºä¡Ú1\u0096\u00adÛ\u00adEkL\u0019\u0018²\"º\u0084bKû7pD·\u001e\u001f]<NV\u0014óþ\\2PA(Óú\u008f j£\u001eíãßtF9Ü\u009a\u0088ë\u007f\u0088ñ\u0084\u009a\u009b±~åù\u009b¥:V¯Ñæ¦RÌê\u0012\u0092 ÆE\u0006\u009aDîU\u001fI\u008f«³\fe\u0088ÂxdÖ\\3ä»\u008e}N>|9\u0094î·\u0018«Å&ÃxÞNk7b\u0007\u0095\u0099ð\\1zE3\u001fº0°B";
      int var6 = "\u0092þþ\u001bòVûRX\u0012\u0084ð¸¯x\u001aÌä\u0010hhyÿÿ½Åk[ô.ì>\u0018Ë\u0010°õ\bY~\u008a\u0098\u008bqj\u0093Ú\u0011\u0092ñ6\u0000VäH\u001b\u0088\u0018S\u001aòE!Uñ\u001e\u008f\u0098É^0\u0099¸svÞ\u008f?y\u0013\u0019k \u0083G;Û¶K¼\u0098ê\u0086ö¹qvßÚV\u0085Àmì$±×9¡BÝ\r\\Êá\u0010nÅ\"æ\u0014Y\t\tql[\u0018\\ûî\u0017\u0010\u0087½\u009a\u0013y\u0081ËY\u001bþ³=\u0012E\u0010³ 7´uì[ä\u009aI\u0090]&ÃooþCó¨\u0000ºä¡Ú1\u0096\u00adÛ\u00adEkL\u0019\u0018²\"º\u0084bKû7pD·\u001e\u001f]<NV\u0014óþ\\2PA(Óú\u008f j£\u001eíãßtF9Ü\u009a\u0088ë\u007f\u0088ñ\u0084\u009a\u009b±~åù\u009b¥:V¯Ñæ¦RÌê\u0012\u0092 ÆE\u0006\u009aDîU\u001fI\u008f«³\fe\u0088ÂxdÖ\\3ä»\u008e}N>|9\u0094î·\u0018«Å&ÃxÞNk7b\u0007\u0095\u0099ð\\1zE3\u001fº0°B"
         .length();
      char var3 = ' ';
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
                     b = var7;
                     c = new String[13];
                     short var22 = 15220;
                     long var23 = 3046448170439338814L ^ var9;
                     long var24 = 1809294274234086525L;
                     Ы = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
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

                  var4 = "\u00ad8\u0001ÿ+\u009dN½Ù)¥eáW\u009dÛ«ø\u00adï³\u0002Ø·æp\u0011Í\u007fP|ó \u009dp\u0098à=MÝ°Lì;§ÐÌ\u009fñ\u0099@Ú\u0006Ñ_vøÂí\u009d\u009d\u0017¾Ð¸";
                  var6 = "\u00ad8\u0001ÿ+\u009dN½Ù)¥eáW\u009dÛ«ø\u00adï³\u0002Ø·æp\u0011Í\u007fP|ó \u009dp\u0098à=MÝ°Lì;§ÐÌ\u009fñ\u0099@Ú\u0006Ñ_vøÂí\u009d\u009d\u0017¾Ð¸"
                     .length();
                  var3 = ' ';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   public C_089153(String var1, String var2) {
      long var3 = a ^ 124554065307315L;
      int var10004 = 2 & 5;
      super();
      boolean var10006 = true;
      long var10005 = -2175536966724701701L;
      this.Ķ = (boolean)var10004;
      long var9 = -2179708055416493315L;
      this.Ǉ = var1;
      long var10002 = -2179160644330683296L;
      this.П = var1;
      var10002 = -2175962509976577749L;
      this.ѕ = var2;
      Date var10001 = new Date();
      var10002 = -2175782348000551710L;
      this.Қ = var10001;
   }

   public C_089153(JsonObject var1) {
      long var2 = a ^ 138148848576639L;
      int var10003 = 3 ^ 3;
      super();
      boolean var10005 = true;
      long var10004 = 3387547268646076215L;
      this.Ķ = (boolean)var10003;
      long var10002 = 3387045008357021377L;
      this.ը((JsonElement)var1);
   }

   public boolean ը(JsonElement var1) {
      long var2 = a ^ 51876414593439L;
      long var10000 = 2228588956371560708L;
      boolean var4 = C_E50EBB.ձ();
      JsonElement var7 = var1;
      C_089153 var9 = this;

      label39: {
         try {
            long var13 = 2225872133708141515L;
            boolean var11 = var7.isJsonObject();
            if (var4) {
               return var11;
            }

            if (var11) {
               break label39;
            }
         } catch (Exception var6) {
            long var10001 = 2225708254225976636L;
            throw a(var6);
         }

         boolean var10002 = true;
         return false;
      }

      long var14 = 2228320186860588755L;
      JsonObject var8;
      JsonObject var12 = var8 = var1.getAsJsonObject();
      short var15 = 7278;
      long var22 = 8715222899025693662L ^ var2;
      short var10004 = 1981;
      long var10005 = 1185943697457074176L ^ var2;
      short var10008 = 7550;
      long var10009 = 7757356798945446594L ^ var2;
      short var10011 = 5648;
      long var10012 = 781745069189349795L ^ var2;
      var10012 = 2228518791670038722L;
      String var54 = ".#&.<";
      var10012 = 2224846442669098798L;
      JsonElement var10010 = var8.get(var54);
      long var55 = 2228981286796721779L;
      String var53 = var10010.getAsString();
      long var56 = 2228805275601238860L;
      this.П = var53;
      var10009 = 2229237034212586377L;
      String var48 = "mR}Sv@uD";
      var10009 = 2224846442669098798L;
      JsonElement var10007 = var8.get(var48);
      long var49 = 2228981286796721779L;
      String var47 = var10007.getAsString();
      long var50 = 2228227882403321297L;
      this.Ǉ = var47;
      long var10006 = 2228518791670038722L;
      String var42 = StringCapture.$("?.<<8 =+");
      var10006 = 2224846442669098798L;
      JsonElement var36 = var8.get(var42);
      var10005 = 2228981286796721779L;
      String var37 = var36.getAsString();
      var10005 = 2229165448745557078L;
      String var38 = C_CA6F47.Y(var37);
      var10005 = 2225116617867896327L;
      this.ѕ = var38;
      long var10003 = 2229237034212586377L;
      String var23 = BlockReference.$("tud{`}fq");
      var10003 = 2224846442669098798L;
      JsonElement var16 = var12.get(var23);
      var22 = 2224960356376225478L;
      boolean var17 = var16.getAsBoolean();
      var22 = 2225533313403473623L;
      this.Ķ = var17;

      try {
         var14 = 2228163681387320920L;
         SimpleDateFormat var20 = Ы;
         short var32 = 24060;
         long var39 = 8986364813462211145L ^ var2;
         long var40 = 2228518791670038722L;
         String var33 = StringCapture.$("#.<;b:<*+");
         long var41 = 2224846442669098798L;
         JsonElement var27 = var8.get(var33);
         var10003 = 2228981286796721779L;
         String var28 = var27.getAsString();
         var10003 = 2229044120647400730L;
         Date var21 = var20.parse(var28);
         var22 = 2225428152338768846L;
         var9.Қ = var21;
      } catch (Exception var5) {
         Date var18 = new Date();
         var22 = 2225428152338768846L;
         this.Қ = var18;
      }

      boolean var30 = true;
      return true;
   }

   public boolean Ȱ() {
      long var1 = a ^ 22609421381120L;
      long var10001 = 2989836514479935896L;
      short var3 = 4369;
      long var10002 = 4147654060165099828L ^ var1;
      var10002 = 2986147119110734870L;
      String var4 = "refresh_token:";
      var10002 = 2990366022704341826L;
      return this.ѕ.startsWith(var4);
   }

   public C_089153(String var1, String var2, String var3, Date var4) {
      long var5 = a ^ 113381283654925L;
      int var10009 = 3 & 4;
      super();
      boolean var10011 = true;
      long var10010 = 7669884088665717317L;
      this.Ķ = (boolean)var10009;
      long var10008 = 7673015175936151518L;
      this.П = var3;
      long var10006 = 7673581006391353667L;
      this.Ǉ = var1;
      long var10004 = 7670610889513685653L;
      this.ѕ = var2;
      long var10002 = 7669638058843510620L;
      this.Қ = var4;
   }

   public JsonElement Տ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_089153.a J
      // 003: ldc2_w 32393801391676
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 4
      // 00b: ldc2_w -2788235745957133223
      // 00e: lload 1
      // 00f: invokedynamic É (JJ)Z bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: new com/google/gson/JsonObject
      // 017: dup
      // 018: invokespecial com/google/gson/JsonObject.<init> ()V
      // 01b: astore 0
      // 01c: istore 3
      // 01d: sipush 18577
      // 020: ldc2_w 7709872207712606339
      // 023: lload 1
      // 024: lxor
      // 025: pop2
      // 026: pop
      // 027: ldc_w "xsgf9ggwp"
      // 02a: aload 0
      // 02b: dup_x1
      // 02c: dup_x2
      // 02d: sipush 18971
      // 030: ldc2_w 7571396390504258060
      // 033: lload 1
      // 034: lxor
      // 035: pop2
      // 036: pop
      // 037: ldc_w ").9 =&;*"
      // 03a: sipush 11203
      // 03d: ldc2_w 7039825885902519254
      // 040: lload 1
      // 041: lxor
      // 042: pop2
      // 043: pop
      // 044: ldc_w "buage{`p"
      // 047: aload 0
      // 048: dup_x1
      // 049: sipush 29963
      // 04c: ldc2_w 768679612037817623
      // 04f: lload 1
      // 050: lxor
      // 051: pop2
      // 052: pop
      // 053: ldc_w ":<*=!.\"*"
      // 056: aload 0
      // 057: sipush 9932
      // 05a: ldc2_w 7132520186791999197
      // 05d: lload 1
      // 05e: lxor
      // 05f: pop2
      // 060: pop
      // 061: ldc_w "alias"
      // 064: ldc2_w -2788602153744780246
      // 067: lload 1
      // 068: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06d: aload 4
      // 06f: ldc2_w -2788435366644826897
      // 072: lload 1
      // 073: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 078: ldc2_w -2792059614708615357
      // 07b: lload 1
      // 07c: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 081: ldc2_w -2788158832046291103
      // 084: lload 1
      // 085: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: aload 4
      // 08c: ldc2_w -2787883010446290318
      // 08f: lload 1
      // 090: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: ldc2_w -2792059614708615357
      // 098: lload 1
      // 099: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: ldc2_w -2788602153744780246
      // 0a1: lload 1
      // 0a2: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a7: aload 4
      // 0a9: ldc2_w -2791667038860320348
      // 0ac: lload 1
      // 0ad: invokedynamic t (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w -2788715356315865039
      // 0b5: lload 1
      // 0b6: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w -2792059614708615357
      // 0be: lload 1
      // 0bf: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w -2788158832046291103
      // 0c7: lload 1
      // 0c8: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: aload 4
      // 0cf: ldc2_w -2791778108830414476
      // 0d2: lload 1
      // 0d3: invokedynamic t (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d8: ldc2_w -2792218126946245430
      // 0db: lload 1
      // 0dc: invokedynamic É (ZJJ)Ljava/lang/Boolean; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: ldc2_w -2791503276548680015
      // 0e4: lload 1
      // 0e5: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ea: ldc2_w -2788602153744780246
      // 0ed: lload 1
      // 0ee: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f3: ldc2_w -2787951060080045573
      // 0f6: lload 1
      // 0f7: invokedynamic þ (JJ)Ljava/text/SimpleDateFormat; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: aload 4
      // 0fe: ldc2_w -2791812557830380435
      // 101: lload 1
      // 102: invokedynamic t (Ljava/lang/Object;JJ)Ljava/util/Date; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 107: ldc2_w -2787734198507055985
      // 10a: lload 1
      // 10b: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 110: ldc2_w -2792059614708615357
      // 113: lload 1
      // 114: invokedynamic Ç (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 119: ldc2_w -2791697685117112664
      // 11c: lload 1
      // 11d: invokedynamic É (JJ)Z bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 122: ifne 14e
      // 125: iload 3
      // 126: ifeq 144
      // 129: goto 136
      // 12c: ldc2_w -2792091558612137313
      // 12f: lload 1
      // 130: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: athrow
      // 136: bipush 0
      // 137: goto 145
      // 13a: ldc2_w -2792091558612137313
      // 13d: lload 1
      // 13e: invokedynamic É (Ljava/lang/Object;JJ)Ljava/lang/Exception; bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 143: athrow
      // 144: bipush 1
      // 145: ldc2_w -2788020350880783576
      // 148: lload 1
      // 149: invokedynamic É (ZJJ)V bsm=org/rusherhack/client/impl/C_089153.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14e: areturn
   }

   public String w() {
      long var1 = a ^ 85898067051537L;
      long var10001 = -8975864309111309431L;
      String var10000 = this.ѕ;
      short var3 = 1007;
      long var10002 = 8494433450590980566L ^ var1;
      var10002 = -8979285706350060212L;
      String var4 = "refresh_token:";
      var10002 = -8976202731352569036L;
      int var5 = var4.length();
      var10002 = -8976699284779421616L;
      return var10000.substring(var5);
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18780;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_089153", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_089153" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 47;
               case 1 -> 38;
               case 2 -> 17;
               case 3 -> 13;
               case 4 -> 0;
               case 5 -> 40;
               case 6 -> 63;
               case 7 -> 45;
               case 8 -> 34;
               case 9 -> 61;
               case 10 -> 50;
               case 11 -> 37;
               case 12 -> 24;
               case 13 -> 49;
               case 14 -> 43;
               case 15 -> 54;
               case 16 -> 9;
               case 17 -> 28;
               case 18 -> 1;
               case 19 -> 10;
               case 20 -> 32;
               case 21 -> 18;
               case 22 -> 48;
               case 23 -> 2;
               case 24 -> 36;
               case 25 -> 57;
               case 26 -> 55;
               case 27 -> 41;
               case 28 -> 27;
               case 29 -> 44;
               case 30 -> 52;
               case 31 -> 7;
               case 32 -> 31;
               case 33 -> 51;
               case 34 -> 16;
               case 35 -> 8;
               case 36 -> 22;
               case 37 -> 35;
               case 38 -> 59;
               case 39 -> 19;
               case 40 -> 46;
               case 41 -> 26;
               case 42 -> 3;
               case 43 -> 14;
               case 44 -> 20;
               case 45 -> 30;
               case 46 -> 4;
               case 47 -> 12;
               case 48 -> 60;
               case 49 -> 33;
               case 50 -> 29;
               case 51 -> 15;
               case 52 -> 5;
               case 53 -> 21;
               case 54 -> 62;
               case 55 -> 56;
               case 56 -> 39;
               case 57 -> 6;
               case 58 -> 23;
               case 59 -> 42;
               case 60 -> 53;
               case 61 -> 11;
               case 62 -> 25;
               default -> 58;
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
      e[0] = "]\u0002>BX\u0015A\u0018<\u001eB\u0001Q\u001bw\u000fF\tW\u001e-BC\rB\u001cwА";
      e[1] = "b.\u0011\\$\u0016|&\u000b\u0013N\u0002|*";
      e[2] = "\u0017;Wk\"\u001e\u001c4F$_\u0006\u000f3Om";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = "z|\u0004y\u001e\u001eff\u0006%\u0004\nveM4\u0003\u0019p \u00102\u0018\u001f|`\u0004y?\u000eaz\n9\u000b";
      e[5] = "UK\nb`WIQ\b>zCYRC/~K_W\u0019bɘ";
      e[6] = "1* \u00120M:%1]\\N4'3\u0012p";
      e[7] = "O\nY!a<D\u0005Hn\n(F\u000e_4&?K";
      e[8] = "(#KO\u001cN49I\u0013\u0006Z$:\u0002\u0002\u0002R\"?XO\u000fK.\u007fJ\u0004\u000fO2#IO\rT*<M\u000f\n\u0015&#KO,W(2G3\u000b]\"#I\u000f\r^";
      e[9] = "sIaJ_\u001b|Pc\u0005\"\u0006tX{N5\u000emMQD\u0003\u0002x\\";
      e[10] = "\u000e\u0001f\u001bo\u0013\u0002\tgP&\u001b\u001e\u0001e\u001bB\u000f\u0002\u0000DWb\u0019\u000e\u001a";
      e[11] = void.class;
      f[11] = "java/lang/Void";
      e[12] = "p\"$Nk.l8&\u0012q:|;m\u0003u2z>7Np6o<m\u000b";
      e[13] = "Wo]O|'Ku_\u0013f3[v\u0014\u0002a ]3Y\u000ec?Ys^Oo _hW\u0004`&\u0016NN\u0013g<_^[\u0011z'Jx";
      e[14] = "i)y~\u0001[e!x5HSy)z~,Ge(Q<\u0003Yo(`";
      e[15] = int.class;
      f[15] = "java/lang/Integer";
      e[16] = "b'8\nN\u001ei()E/\u0010b#-\u001f";
      e[17] = "_q\u0000=\"\u001f\u0006o\n\fЍe[qW1}\u001a\u0001%\th";
      e[18] = "\u000eU:o*eWK0^Օ\u001f\u0002A2<{'Y\u0000*n\u0012";
      e[19] = ":\nkTAHaKs\u0006(\u001ff\rDMs\fq\u0010kY(IdH0QW\u00130\u0016i6";
      e[20] = "H@\u000b}JV\u0017\u0010\bp2\u0013\u001fU\f}2R\u0019\u0016JwM\bMH\u0013\u0010\u000b\u0001\u0017\u0017\u0016sR\u001b\u001dIw";
      e[21] = "u\u0003\u001b\u001as\nu\u001e\f\u0005\u0011фN@\u0018M,P1\u001aL\u0013u7w\u0016NIvH-B\u0010\u0010\u0011";
      e[22] = "\u001b\u0004R0\u0013\u0005\u001b\u0019E/qi GQgL__\u001d\u00059\u00158\u0019\u0011\u0007c\u0016GCEY:q";
      e[23] = "jGU\u0013RM=W@A(\rW\u000eP\u0014\u0015F(T\u0004JL!nX\u0006\u0010O^4\fXI(";
      e[24] = "[\u001c'\u0018\\\u007f\u0002\u0002-)ч\u0005X\u001c5D\u001c8\u0007L6I";
      e[25] = "\u001dNg3ovDPm\u0002Ƙ\f\u0019N0?0sC\u001anf";
      e[26] = "h;-\u0003u\u001d3z5Q\u001cJ4<\u0002\u001a^^>&\f\u000b~H2<K^|Xg+/\u000bvO$@";
      e[27] = "u^\u0013R\u0004**\u000e\u0010_|y,K\nV\u0000\u0017r[\u000e\u0007\u001dt+A\u0004Y|.$\bRX\u0003tpV\u000b?";
      e[28] = "\u0007T\u001b,ggKK_3\u0000ў7\n\u0007*ff\r\t\u00150rV";
      e[29] = "5f'\u0012/}\u007f4;\u0018\u0010 \u000467\u001b-k{lcEt\f=`a\u001fwsg4?F\u0010";
      e[30] = "$i#^.yhvgAIԱ\u00147?X/x.4-B;H";
      e[31] = "p\u000b{8%\u000e<\u0014?'BĞ@Ug>$\u000fzVu$0?p\u0006c.~Z*\rj0B";
      e[32] = "\u0017!^\u0017\tCMu\u0000NnGS$\u001cV\u0014]H!gC\u001c^J$\r[PN\u0016N^EW\u0001I1\u0004\u0011\tX.";
      e[33] = "lPy\rq\u00195Ns<ӛchUv\u0004(\u00001O|Z";
      e[34] = "Cn\u000ec]x\u001ap\u0004Rś\u0002Da\u00004U8Gs\u001a ";
      e[35] = "`,@}QL#(R0=ϴ[*P [\u001fa)B:O/";
      e[36] = ";\u0013c\u001ecb\u007f\u000b#\u001c[-n\u0013\"\u0017\u001c=\u0007M?\u001a=c=N-\u0000)S;\u0013c\u001ecb\u007f\u000b#\u001c[";
      e[37] = "$YMy^o}GGH\u000f\u0015%GAp\u000bxwZ\u001duf)hT\u001b%\u000b{u\b\u001eH";
      e[38] = "B4,VJ;\u0017>;\u0015!6\u00118\t\u0012F'\u0010.-\u0019!f\u0012ml\u000f^<F35h\u00180Di6\u0017Bd\u001a0QXH;\rh4\u0002C2\u0013T";
      e[39] = "6h\u0013n\u001c4m)\u000b<um|Q\u000ek\u0013Kmq\u0018g\t\f=s\u0015jE6>a\u000f~u";
      e[40] = "?%\u0017ohpj/\u0000,\u0003{m9jhl-=\"\u001528sdE[*evi}\u0000k}$\u0000";
      e[41] = "\u0011\u000e72\u0011IKZikvRE\u0007as\u00166A\u0013lk\u001c\\Y_|7v";
      e[42] = "\u0004$] \t\u0014_eEr`CX#r9*KR;V+\u0006,\u000f?[$P\u0016\f-A0`";
      e[43] = "\u001f\u00189X\u0014iELg\u0001smZ\u001ez\u0019\bIG\u000b`eJy\u001fJg\u001a\u0010-A\u0013\u0000_\u0013v@G:\\\u0001lTw";
      e[44] = "\u007fb+z\u0002\\&|!Kѧ&{b|v]Y!6\"/";
      e[45] = "{#LIB8\"=FxԚBw7D\u001a\u0013z,v\\Hzx&,DH@{46Px";
      e[46] = "T&b\u0015t\u001c\u0001,uV\u001f\u0011\u0007*GQx\u0000\u0006<cZ\u001fA\u0004\u007f\"L`\u001bP!{+#\u001cW\"'\u001ag\u0004\u0017 \u001f\u001bv\u001c\u001bzzA}\u0015\u0005F";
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
               var12 = b(1127821361973153L, 0L);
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
               var23 = b(1127821361973153L, 0L);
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
               var23 = b(1127821361973153L, 0L);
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
         if (var8 != 't' && var8 != 236 && var8 != 254 && var8 != 165) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 201) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 't') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 236) {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_089153" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
