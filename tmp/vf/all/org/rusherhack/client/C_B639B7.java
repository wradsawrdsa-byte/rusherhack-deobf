package org.rusherhack.client;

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
import net.minecraft.class_155;
import net.minecraft.class_6489;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class C_B639B7 implements JsonSerializable {
   private boolean Ϯ;
   private String ç;
   private String Ә;
   private String Ѽ;
   private static final long a = C_D10D50.a(7648657422176636004L, -3864867309149506188L, MethodHandles.lookup().lookupClass()).a(80670783260999L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[35];
   private static final String[] f = new String[35];

   public JsonElement Ґ() {
      long var1 = a ^ 134930605588329L;
      JsonObject var4 = new JsonObject();
      short var10000 = 22635;
      long var10001 = 3856362350142484784L ^ var1;
      short var10004 = 26137;
      long var10005 = 7166485835917020997L ^ var1;
      short var10006 = 12735;
      long var10007 = 1722733969057323234L ^ var1;
      var10007 = 7165060898541396930L;
      String var12 = C_1F2043.ӭ("<enc:2f4daa0c>");
      var10007 = 7164352522234860732L;
      long var10008 = 7164799548341356085L;
      var4.addProperty(var12, C_6D1B3F.þ);
      var10005 = 7161642266111670801L;
      String var5 = DrawMode.$("ketpJgQauwnki");
      var10005 = 7165111267685067566L;
      class_6489 var10 = class_155.method_16673();
      long var13 = 7161755928954789535L;
      String var11 = var10.comp_4025();
      long var14 = 7164799548341356085L;
      var4.addProperty(var5, var11);
      long var10003 = 7165060898541396930L;
      String var10002 = C_1F2043.ӭ("moduleProfile");
      long var6 = 7164189352109684569L;
      long var7 = 7164799548341356085L;
      var4.addProperty(var10002, this.Ѽ);
      return var4;
   }

   public boolean ȷ(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/C_B639B7.a J
      // 003: ldc2_w 30257174634269
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -8999969065378479700
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/C_50E836.Ș ()[I
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -8999416763444011371
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 021: aload 4
      // 023: ifnonnull 22b
      // 026: ifeq 227
      // 029: goto 039
      // 02c: ldc2_w -9000637766127726753
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/client/C_B639B7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 0
      // 03a: ldc2_w -9000142574939310654
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 043: dup
      // 044: astore 0
      // 045: sipush 17926
      // 048: ldc2_w 6374101125333520168
      // 04b: lload 2
      // 04c: lxor
      // 04d: pop2
      // 04e: pop
      // 04f: ldc "ketpQauwnki"
      // 051: ldc2_w -9000687391639889307
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: checkcast java/lang/String
      // 05a: ldc2_w -9000176760021590172
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: checkcast java/lang/String
      // 063: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 066: aload 4
      // 068: ifnonnull 140
      // 06b: ifeq 11e
      // 06e: goto 07e
      // 071: ldc2_w -9000637766127726753
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/C_B639B7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: aload 1
      // 07f: dup
      // 080: dup_x1
      // 081: aload 0
      // 082: sipush 8914
      // 085: ldc2_w 7547641380840565745
      // 088: lload 2
      // 089: lxor
      // 08a: pop2
      // 08b: pop
      // 08c: ldc "<enc:4bd52ca4>"
      // 08e: ldc2_w -8999588573138385994
      // 091: lload 2
      // 092: pop2
      // 093: pop2
      // 094: checkcast java/lang/String
      // 097: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 09a: ldc2_w -9000069575479368397
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: checkcast java/lang/String
      // 0a3: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0a6: ldc2_w -8999459615325958311
      // 0a9: lload 2
      // 0aa: pop2
      // 0ab: pop2
      // 0ac: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 0af: ldc2_w -8999165914670373683
      // 0b2: lload 2
      // 0b3: pop2
      // 0b4: pop2
      // 0b5: putfield org/rusherhack/client/C_B639B7.Ә Ljava/lang/String;
      // 0b8: ldc2_w -8999165914670373683
      // 0bb: lload 2
      // 0bc: pop2
      // 0bd: pop2
      // 0be: getfield org/rusherhack/client/C_B639B7.Ә Ljava/lang/String;
      // 0c1: ldc2_w -9000296958097722168
      // 0c4: lload 2
      // 0c5: pop2
      // 0c6: pop2
      // 0c7: getstatic org/rusherhack/client/C_6D1B3F.þ Ljava/lang/String;
      // 0ca: ldc2_w -9000313743176812485
      // 0cd: lload 2
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0d3: aload 4
      // 0d5: ifnonnull 112
      // 0d8: goto 0e8
      // 0db: ldc2_w -9000637766127726753
      // 0de: lload 2
      // 0df: pop2
      // 0e0: pop2
      // 0e1: checkcast net/minecraft/class_151
      // 0e4: invokestatic org/rusherhack/client/C_B639B7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e7: athrow
      // 0e8: ifne 111
      // 0eb: goto 0fb
      // 0ee: ldc2_w -9000637766127726753
      // 0f1: lload 2
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: checkcast net/minecraft/class_151
      // 0f7: invokestatic org/rusherhack/client/C_B639B7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0fa: athrow
      // 0fb: bipush 3
      // 0fc: bipush 5
      // 0fd: iand
      // 0fe: dup
      // 0ff: dup
      // 100: pop2
      // 101: goto 115
      // 104: ldc2_w -9000637766127726753
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: checkcast net/minecraft/class_151
      // 10d: invokestatic org/rusherhack/client/C_B639B7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 110: athrow
      // 111: bipush 0
      // 112: bipush 1
      // 113: dup
      // 114: pop2
      // 115: ldc2_w -8999680534876670271
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: putfield org/rusherhack/client/C_B639B7.Ϯ Z
      // 11e: aload 0
      // 11f: sipush 13803
      // 122: ldc2_w 9131734868743453888
      // 125: lload 2
      // 126: lxor
      // 127: pop2
      // 128: pop
      // 129: ldc "ketpJgQauwnki"
      // 12b: ldc2_w -9000687391639889307
      // 12e: lload 2
      // 12f: pop2
      // 130: pop2
      // 131: checkcast java/lang/String
      // 134: ldc2_w -9000176760021590172
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: checkcast java/lang/String
      // 13d: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 140: aload 4
      // 142: ifnonnull 1c2
      // 145: ifeq 1a0
      // 148: goto 158
      // 14b: ldc2_w -9000637766127726753
      // 14e: lload 2
      // 14f: pop2
      // 150: pop2
      // 151: checkcast net/minecraft/class_151
      // 154: invokestatic org/rusherhack/client/C_B639B7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 157: athrow
      // 158: aload 1
      // 159: aload 0
      // 15a: sipush 19365
      // 15d: ldc2_w 4638335983762113159
      // 160: lload 2
      // 161: lxor
      // 162: pop2
      // 163: pop
      // 164: ldc "<enc:5d9e5f2f>"
      // 166: ldc2_w -8999588573138385994
      // 169: lload 2
      // 16a: pop2
      // 16b: pop2
      // 16c: checkcast java/lang/String
      // 16f: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 172: ldc2_w -9000069575479368397
      // 175: lload 2
      // 176: pop2
      // 177: pop2
      // 178: checkcast java/lang/String
      // 17b: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 17e: ldc2_w -8999459615325958311
      // 181: lload 2
      // 182: pop2
      // 183: pop2
      // 184: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 187: ldc2_w -8999610426850295034
      // 18a: lload 2
      // 18b: pop2
      // 18c: pop2
      // 18d: putfield org/rusherhack/client/C_B639B7.ç Ljava/lang/String;
      // 190: goto 1a0
      // 193: ldc2_w -9000637766127726753
      // 196: lload 2
      // 197: pop2
      // 198: pop2
      // 199: checkcast net/minecraft/class_151
      // 19c: invokestatic org/rusherhack/client/C_B639B7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 19f: athrow
      // 1a0: aload 0
      // 1a1: sipush 21326
      // 1a4: ldc2_w 518630132645861987
      // 1a7: lload 2
      // 1a8: lxor
      // 1a9: pop2
      // 1aa: pop
      // 1ab: ldc "jkcqkaWvhbnhb"
      // 1ad: ldc2_w -9000687391639889307
      // 1b0: lload 2
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: checkcast java/lang/String
      // 1b6: ldc2_w -9000176760021590172
      // 1b9: lload 2
      // 1ba: pop2
      // 1bb: pop2
      // 1bc: checkcast java/lang/String
      // 1bf: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 1c2: aload 4
      // 1c4: ifnonnull 226
      // 1c7: ifeq 222
      // 1ca: goto 1da
      // 1cd: ldc2_w -9000637766127726753
      // 1d0: lload 2
      // 1d1: pop2
      // 1d2: pop2
      // 1d3: checkcast net/minecraft/class_151
      // 1d6: invokestatic org/rusherhack/client/C_B639B7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d9: athrow
      // 1da: aload 1
      // 1db: aload 0
      // 1dc: sipush 12803
      // 1df: ldc2_w 408566564569053993
      // 1e2: lload 2
      // 1e3: lxor
      // 1e4: pop2
      // 1e5: pop
      // 1e6: ldc "<enc:455d026d>"
      // 1e8: ldc2_w -8999588573138385994
      // 1eb: lload 2
      // 1ec: pop2
      // 1ed: pop2
      // 1ee: checkcast java/lang/String
      // 1f1: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 1f4: ldc2_w -9000069575479368397
      // 1f7: lload 2
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: checkcast java/lang/String
      // 1fd: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 200: ldc2_w -8999459615325958311
      // 203: lload 2
      // 204: pop2
      // 205: pop2
      // 206: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 209: ldc2_w -9000389493180082387
      // 20c: lload 2
      // 20d: pop2
      // 20e: pop2
      // 20f: putfield org/rusherhack/client/C_B639B7.Ѽ Ljava/lang/String;
      // 212: goto 222
      // 215: ldc2_w -9000637766127726753
      // 218: lload 2
      // 219: pop2
      // 21a: pop2
      // 21b: checkcast net/minecraft/class_151
      // 21e: invokestatic org/rusherhack/client/C_B639B7.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 221: athrow
      // 222: bipush 1
      // 223: dup
      // 224: dup
      // 225: pop2
      // 226: ireturn
      // 227: bipush 0
      // 228: bipush 1
      // 229: dup
      // 22a: pop2
      // 22b: ireturn
   }

   public C_B639B7() {
      long var1 = a ^ 5312328487588L;
      int var10001 = 2 & 5;
      short var10003 = 8748;
      long var10004 = 4945771863715866297L ^ var1;
      super();
      long var10006 = 1054293981109221745L;
      long var10007 = 1055413616625478004L;
      this.Ә = C_6D1B3F.þ;
      long var10005 = 1054661309031188195L;
      class_6489 var5 = class_155.method_16673();
      var10006 = 1058017646014280530L;
      String var6 = var5.comp_4025();
      var10006 = 1054944778262236863L;
      this.ç = var6;
      var10004 = 1054174508014983828L;
      this.Ѽ = "construct";
      boolean var3 = true;
      long var10002 = 1054873020968680312L;
      this.Ϯ = (boolean)var10001;
   }

   public void Ŀ(String var1) {
      long var2 = a ^ 114863435321723L;
      long var10002 = 5583973715654220107L;
      this.Ѽ = var1;
   }

   public String ſ() {
      long var1 = a ^ 75848609590094L;
      long var10001 = -5238972734979120258L;
      return this.Ѽ;
   }

   static {
      a();
      long var0 = a ^ 13152954248321L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var3 = 1; var3 < 8; var3++) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[10];
      int var7 = 0;
      String var6 = "Ð\u009cU\u008dg'Y*t\u001e^ÚP\u0018\u00120ð\u000f\u009að0:Oh\u0018\u0012\u008aëÜ+0\u0000\u0090\u008fÁ\u0091^ß(GqÜóÆÖ\u008d\u0097V' ÁÞ\u008cám(aßG«\u0010)4\u0002×\bú?\u0083·¶ªi¼ËÐ\u0093\u008d¿×È\u0018\u0018\u000fU\u0000ê¸õ*\u000b\u0016\u0081\u0001!\u0087í88ú\u008e´\"¦)i\u009b µÙ\u008b\u008ftÓZn'Bdn\u0080\u0096¯uå\u0001Ù+êàw\u0091%û\u0014°6ÐK\u008a Ó\u008b\u0018&¸\u000e\\MAêºúZ°®2Õ*\u0004Ë=Q Ñ¦JÙ\u007f\u009füÑÿ \u009bãþ\u007fx\u0090~\u0090O\u0012²÷õú$\u0090\u0007 \u009bè\u0092\u0012PézØu]~¢«\u0089\u0018¢\u0098ÑÁ\u0085â(\u001dNR2§ÒUÜ\u0085tè\u0018L\u001e\u009d\u0003Ø";
      int var8 = "Ð\u009cU\u008dg'Y*t\u001e^ÚP\u0018\u00120ð\u000f\u009að0:Oh\u0018\u0012\u008aëÜ+0\u0000\u0090\u008fÁ\u0091^ß(GqÜóÆÖ\u008d\u0097V' ÁÞ\u008cám(aßG«\u0010)4\u0002×\bú?\u0083·¶ªi¼ËÐ\u0093\u008d¿×È\u0018\u0018\u000fU\u0000ê¸õ*\u000b\u0016\u0081\u0001!\u0087í88ú\u008e´\"¦)i\u009b µÙ\u008b\u008ftÓZn'Bdn\u0080\u0096¯uå\u0001Ù+êàw\u0091%û\u0014°6ÐK\u008a Ó\u008b\u0018&¸\u000e\\MAêºúZ°®2Õ*\u0004Ë=Q Ñ¦JÙ\u007f\u009füÑÿ \u009bãþ\u007fx\u0090~\u0090O\u0012²÷õú$\u0090\u0007 \u009bè\u0092\u0012PézØu]~¢«\u0089\u0018¢\u0098ÑÁ\u0085â(\u001dNR2§ÒUÜ\u0085tè\u0018L\u001e\u009d\u0003Ø"
         .length();
      char var5 = 24;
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
                     b = var9;
                     c = new String[10];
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

                  var6 = "\u009b¦g-\u000eðü(¿ü\u0097\u0096X^\u008c\nc¸âÉ\u0081_¼µ\u0018bò$\u008f.\u008bGô^PâaþªÅ´Ù\u008fDøÊC\u0087i";
                  var8 = "\u009b¦g-\u000eðü(¿ü\u0097\u0096X^\u008c\nc¸âÉ\u0081_¼µ\u0018bò$\u008f.\u008bGô^PâaþªÅ´Ù\u008fDøÊC\u0087i".length();
                  var5 = 24;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 18997;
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
            throw new RuntimeException("org/rusherhack/client/C_B639B7", var10);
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
         throw new RuntimeException("org/rusherhack/client/C_B639B7" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 49;
               case 1 -> 33;
               case 2 -> 16;
               case 3 -> 52;
               case 4 -> 59;
               case 5 -> 8;
               case 6 -> 13;
               case 7 -> 19;
               case 8 -> 42;
               case 9 -> 45;
               case 10 -> 9;
               case 11 -> 58;
               case 12 -> 63;
               case 13 -> 57;
               case 14 -> 11;
               case 15 -> 1;
               case 16 -> 38;
               case 17 -> 2;
               case 18 -> 50;
               case 19 -> 60;
               case 20 -> 55;
               case 21 -> 51;
               case 22 -> 46;
               case 23 -> 15;
               case 24 -> 27;
               case 25 -> 37;
               case 26 -> 7;
               case 27 -> 21;
               case 28 -> 23;
               case 29 -> 62;
               case 30 -> 53;
               case 31 -> 6;
               case 32 -> 14;
               case 33 -> 31;
               case 34 -> 4;
               case 35 -> 24;
               case 36 -> 61;
               case 37 -> 32;
               case 38 -> 43;
               case 39 -> 18;
               case 40 -> 44;
               case 41 -> 30;
               case 42 -> 54;
               case 43 -> 48;
               case 44 -> 28;
               case 45 -> 39;
               case 46 -> 47;
               case 47 -> 3;
               case 48 -> 34;
               case 49 -> 25;
               case 50 -> 40;
               case 51 -> 26;
               case 52 -> 5;
               case 53 -> 56;
               case 54 -> 12;
               case 55 -> 41;
               case 56 -> 35;
               case 57 -> 36;
               case 58 -> 22;
               case 59 -> 17;
               case 60 -> 20;
               case 61 -> 29;
               case 62 -> 0;
               default -> 10;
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
      e[0] = "t\u000eNs]Oh\u0014L/G[x\u0017\u0007>CS~\u0012]sˋ";
      e[1] = "32\u000f\u0004\\B8=\u001eK!Z+:\u0017\u0002";
      e[2] = "\u0000\bY6+\u0004\u0000\bNj'\u000b\u001aCNt'\u001e\u001d2\u001c-s";
      e[3] = "RPA\u001b*bRPVG&mH\u001bVY&xOj\u0003\u0001\u007f2";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "u9u\u0007\u0017(i#w[\r<y <J\t4\u007f%f\u0007м";
      e[6] = "UGv\u0006\f\u001dYOwME\u0015EGu\u0006!\u0001YF^D\u000e\u001fSFo";
      e[7] = "#N7jF\u000b?T56\\\u001f/W~'X\u0017)R$j]\u0013<P~6Q\u0010(Y\"jĭ";
      e[8] = "=w\rZ-K1\u007f\f\u0011dC-w\u000eZ\u0000W1v/\u0016 A=l";
      e[9] = "N\u0019 H\u0016-R\u0003\"\u0014\f9B\u0000i\u0005\b1D\u00053HΠ";
      e[10] = "\\^";
      e[11] = "\r\u00110\u001f)%\u0006\u001e!PH+\r\u0015%\n";
      e[12] = "G\u00111TdDG\u0011&\bhK]Z&\u0016h^Z+tO8";
      e[13] = "\u001cX;&\u0015w\u0000B9z\u000fc\u0010Ark\u000bk\u0016D(&\u0006r\u001a\u0004.m\tf\u0016XrL\u0015c\u0004g3l\u0002";
      e[14] = void.class;
      f[14] = "java/lang/Void";
      e[15] = "%DE!!#;A\t\u0011қN8\u0004]t:s/\u0013\u0003";
      e[16] = "\u000f8/Tf}\u000fo(PVk^(\f\u0014\rxI5#\u0000VxM0 \u001ekoZnE";
      e[17] = "H\u007f)31O\u0015+~n[Җu984>\u0002H./j[\u000f\u000b!#!f\u0018\u001c\u007fF";
      e[18] = "r=\u00139EK\" \u001bkzJ& \u001e=\u0016xrb@eA/q1\f6\u0007\u0010:3\u00071z";
      e[19] = "\u0003a\u0003\u0005&\u001c\u00036\u0004\u0001\u0016\u0004DO\u0012Yp\"Uo\u0004Uje\u00040\u0018F|\u001cB3WN\u0016";
      e[20] = "t~\u0006a\u001b|j{JQө\u0011),\u0010jAh){\u0017nq";
      e[21] = "*))]jOy=e\f\u0010M{;\fMw\\z-(F\u0010Xi31F-O~mTKn@r&i\\y\u001e\u0017>?H*\u0018+nmH\u007f$";
      e[22] = "xWpS\u0000\u001efR<c\u0085se\u0017h\u0006\u001bNr\u00006";
      e[23] = "Z)jd%_D,&TΩ2\u0000*g,%KF)($";
      e[24] = "N.}tYh\u001d:1%#l\u001e,\u0000b]g\u0016!=uJ9sllt\u00183\nl;s\u001c\u0003";
      e[25] = "\u001eoi\u0016\u007fF\u001e8n\u0012OPO\u007fJV\rDEeDG-RI\u007f\u0003\u00101BHyhC%\u000e\u0019\u0003";
      e[26] = "d2\u0006$\u0016dz7J\u0014Ƀ\t9`\u0010/Lp97\u0017+|28}\u0002~\u0005t;2\n\u0014";
      e[27] = "Vp\u000b\n\u0014C\fgQ\u000esȱh\"\u000bBC\u001cVw\u0006\tK!";
      e[28] = "YA_h0BNV\u0001\r,\u0006XV_vAO\u0019M]k-GWQV\rzBTGQt<A\u001bO;";
      e[29] = "JJ\u0012vorTO^Fѱ\u001fW\n\n#t\"@\u001dT";
      e[30] = "\u0014x7?~,Gl{n\u0004'@}J)z#Lww>m})=w$|-P{tktG";
      e[31] = "X\u00164bU)^]6&?ác\u001b%;Zf^\f2e";
      e[32] = "8\u001fQ\u0016gH&\u001a\u001d&d%iS\u001dLcJ4DBK\r\u0015+\u0011GHbH<N@&";
      e[33] = "\u0010\u001bxei\u001bKBze\u0013G!\u000e?=v\u001a\u001c\u0019(c\u0013\u0017_\u0016$(.\u0000HHA";
      e[34] = "\u001b\u0014:/%~P\u00161(X*F\u001c0\u0014dy\u001bDH?&%D\bu(1{!";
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
               var12 = b(826558317317210L, 0L);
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
               var23 = b(826558317317210L, 0L);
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
               var23 = b(826558317317210L, 0L);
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
         if (var8 != 237 && var8 != 'H' && var8 != 'M' && var8 != 204) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 214) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'S') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 237) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'H') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'M') {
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
         throw new RuntimeException("org/rusherhack/client/C_B639B7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
