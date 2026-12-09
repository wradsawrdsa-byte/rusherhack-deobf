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
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.local.LocalAccess;

public final class C_FBA8B8 extends ItemListSetting {
   private final HashMap<class_1792, Integer> Ł;
   private static final long b = C_D10D50.a(-4724765170143662462L, 8058410058798884941L, MethodHandles.lookup().lookupClass()).a(65727760245674L);
   private static final String[] o;
   private static final String[] p;
   private static final Map q = new HashMap(13);
   private static final Object[] x = new Object[44];
   private static final String[] y = new String[44];

   @Override
   public JsonElement serializeElement(class_1792 var1) {
      long var2 = b ^ 108889612842863L;
      JsonElement var4 = super.serializeElement(var1);
      JsonObject var6 = new JsonObject();
      short var10000 = 25114;
      long var10001 = 4858709567642480155L ^ var2;
      short var10004 = 4912;
      long var10005 = 4622226181638151990L ^ var2;
      h<"t">(var6, h<"ô">("uRyK", -4765171613352094187L, var2), var4, -4769079996727334494L, var2);
      h<"t">(
         var6,
         h<"ô">(", # =", -4769013314877773379L, var2),
         h<"ô">(h<"t">(this, var1, -4765041248818876639L, var2), -4768394796358551788L, var2),
         -4768798553347013985L,
         var2
      );
      return var6;
   }

   @Override
   public class_1792 deserializeElement(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_FBA8B8.b J
      // 003: ldc2_w 126534184258015
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 247358022697914512
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: aload 4
      // 01a: ifnull 044
      // 01d: instanceof com/google/gson/JsonObject
      // 020: ifeq 06e
      // 023: goto 033
      // 026: ldc2_w 243652688125279823
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/C_FBA8B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 0
      // 034: goto 044
      // 037: ldc2_w 243652688125279823
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/C_FBA8B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: checkcast com/google/gson/JsonObject
      // 047: dup
      // 048: astore 5
      // 04a: sipush 18060
      // 04d: ldc2_w 4078685117970494514
      // 050: lload 2
      // 051: lxor
      // 052: pop2
      // 053: pop
      // 054: ldc "uRyK"
      // 056: ldc2_w 247317239176636581
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast java/lang/String
      // 05f: ldc2_w 246701088724341988
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: checkcast java/lang/String
      // 068: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 06b: ifne 07d
      // 06e: aconst_null
      // 06f: areturn
      // 070: ldc2_w 243652688125279823
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/C_FBA8B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: aload 1
      // 07e: aload 5
      // 080: sipush 9532
      // 083: ldc2_w 7061362689702844300
      // 086: lload 2
      // 087: lxor
      // 088: pop2
      // 089: pop
      // 08a: ldc "&;*\""
      // 08c: ldc2_w 243510719556982541
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: checkcast java/lang/String
      // 095: ldc2_w 247487534227645986
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: checkcast java/lang/String
      // 09e: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0a1: invokespecial org/rusherhack/client/api/setting/ItemListSetting.deserializeElement (Lcom/google/gson/JsonElement;)Lnet/minecraft/class_1792;
      // 0a4: dup
      // 0a5: astore 0
      // 0a6: ifnonnull 0b8
      // 0a9: aconst_null
      // 0aa: areturn
      // 0ab: ldc2_w 243652688125279823
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/C_FBA8B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: aload 5
      // 0ba: aload 4
      // 0bc: ifnull 14f
      // 0bf: sipush 15418
      // 0c2: ldc2_w 5074048313680940686
      // 0c5: lload 2
      // 0c6: lxor
      // 0c7: pop2
      // 0c8: pop
      // 0c9: ldc "EsJsT"
      // 0cb: ldc2_w 247317239176636581
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast java/lang/String
      // 0d4: ldc2_w 246701088724341988
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast java/lang/String
      // 0dd: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0e0: ifeq 150
      // 0e3: goto 0f3
      // 0e6: ldc2_w 243652688125279823
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: checkcast net/minecraft/class_151
      // 0ef: invokestatic org/rusherhack/client/impl/C_FBA8B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f2: athrow
      // 0f3: aload 1
      // 0f4: ldc2_w 246579136274618282
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: getfield org/rusherhack/client/impl/C_FBA8B8.Ł Ljava/util/HashMap;
      // 0fd: aload 0
      // 0fe: aload 5
      // 100: sipush 12287
      // 103: ldc2_w 7670549454739004738
      // 106: lload 2
      // 107: lxor
      // 108: pop2
      // 109: pop
      // 10a: ldc ", # ="
      // 10c: ldc2_w 243510719556982541
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: checkcast java/lang/String
      // 115: invokestatic org/rusherhack/core/command/argument/StringCapture.$ (Ljava/lang/String;)Ljava/lang/String;
      // 118: ldc2_w 247487534227645986
      // 11b: lload 2
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast java/lang/String
      // 121: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 124: ldc2_w 247193299729650391
      // 127: lload 2
      // 128: pop2
      // 129: pop2
      // 12a: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 12d: ldc2_w 244129168798878116
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 136: ldc2_w 246783050871260483
      // 139: lload 2
      // 13a: pop2
      // 13b: pop2
      // 13c: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 13f: goto 14f
      // 142: ldc2_w 243652688125279823
      // 145: lload 2
      // 146: pop2
      // 147: pop2
      // 148: checkcast net/minecraft/class_151
      // 14b: invokestatic org/rusherhack/client/impl/C_FBA8B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14e: athrow
      // 14f: pop
      // 150: aload 0
      // 151: areturn
   }

   public boolean Ș(class_1792 var1) {
      return super.add(var1);
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      long var2 = b ^ 97208567889492L;
      short var10004 = 9270;
      long var10005 = 3214090311157309706L ^ var2;
      var10005 = -5411762371183599826L;
      String var6 = "GxB";
      short var8 = 32022;
      long var10006 = 2481804503245961262L ^ var2;
      var10006 = -5410453961335168890L;
      return new C_505E56(this, var1, var6, StringCapture.$("Adds an item to the list"));
   }

   @Override
   public String[] getElementAttributes(class_1792 var1) {
      long var2 = b ^ 22280961002455L;
      class_1792 var6 = var1;

      try {
         if (var6 == null) {
            int var14 = 1;
            String[] var9 = new String[2];
            var14 = (boolean)1;
            var14 = 3 ^ 3;
            int var21 = 1;
            short var10003 = 7489;
            long var22 = 2614244487873408508L ^ var2;
            long var23 = -4510703704031434067L;
            var9[var14] = "URyK";
            var14 = 2 ^ 3;
            var21 = 2 ^ 3;
            var10003 = 2766;
            long var25 = 2845138540671384180L ^ var2;
            long var26 = -4509940634744826619L;
            var9[var14] = StringCapture.$("Color");
            return var9;
         }
      } catch (class_151 var5) {
         long var10001 = -4509854188299584441L;
         throw d(var5);
      }

      long var10002 = -4510535963475946599L;
      int var4 = this.ļ(var1);
      boolean var10 = true;
      String[] var8 = new String[2];
      boolean var11 = true;
      int var12 = 3 >> 2;
      int var10004 = 1;
      long var10005 = -4509346312719351852L;
      var8[var12] = this.getElementDisplayName(var1);
      int var13 = 3 >> 1;
      var10004 = 3 >> 1;
      long var20 = -4510432498289436128L;
      var8[var13] = Integer.toHexString(var4);
      return var8;
   }

   public C_FBA8B8(Module_1796C2 var1, String var2, String var3) {
      long var4 = b ^ 137039235649725L;
      this.k = var1;
      int var10003 = 3 & 5;
      int var10005 = 3 & 5;
      short var10004 = 146;
      long var8 = 8467314270368541519L ^ var4;
      super(var2, var3, (boolean)var10003, ItemRegistry.getItems("shulkers"));
      this.Ł = new HashMap<>();
   }

   @Override
   public void reset(boolean var1) {
      long var2 = b ^ 14189350937200L;
      super.reset(var1);
      long var10001 = 2937325083175812101L;
      var10001 = 2940586167800888523L;
      this.Ł.clear();
   }

   public int ļ(class_1792 var1) {
      long var2 = b ^ 48812079552696L;
      long var10001 = 5911916908237063885L;
      HashMap var6 = this.Ł;
      long var10003 = 5912017614798354522L;
      var10003 = 5910479859752474153L;
      var10003 = 5910083302544173441L;
      int var10002 = this.k.Ӻ.getValueRGB();
      var10003 = 5909863310444124355L;
      Integer var9 = var10002;
      var10003 = 5910356480754971412L;
      Integer var7 = var6.getOrDefault(var1, var9);
      var10001 = 5910796543017841245L;
      return var7;
   }

   @Override
   public void clear() {
      long var1 = b ^ 115740750969790L;
      long var10002 = 3534512335000036811L;
      var10002 = 3531220330285819141L;
      this.Ł.clear();
      super.clear();
   }

   public void ɮ(class_1792 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_FBA8B8.b J
      // 03: ldc2_w 71710392344589
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -6143762138702005950
      // 0b: lload 3
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/Module_1796C2.Շ ()Ljava/lang/String;
      // 11: astore 5
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 5
      // 1a: ifnull 6b
      // 1d: aload 0
      // 1e: ldc2_w -6147079957727042789
      // 21: lload 3
      // 22: pop2
      // 23: pop2
      // 24: checkcast net/minecraft/class_1792
      // 27: invokevirtual org/rusherhack/client/impl/C_FBA8B8.Ș (Lnet/minecraft/class_1792;)Z
      // 2a: ifeq 6c
      // 2d: goto 3d
      // 30: ldc2_w -6146407466723043427
      // 33: lload 3
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_FBA8B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 1
      // 3e: ldc2_w -6143415364626186632
      // 41: lload 3
      // 42: pop2
      // 43: pop2
      // 44: getfield org/rusherhack/client/impl/C_FBA8B8.Ł Ljava/util/HashMap;
      // 47: aload 0
      // 48: iload 2
      // 49: ldc2_w -6147026450768912266
      // 4c: lload 3
      // 4d: pop2
      // 4e: pop2
      // 4f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 52: ldc2_w -6143316925873623919
      // 55: lload 3
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 5b: goto 6b
      // 5e: ldc2_w -6146407466723043427
      // 61: lload 3
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/impl/C_FBA8B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: pop
      // 6c: return
   }

   static {
      d();
      long var0 = b ^ 68236854549485L;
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
      String var6 = "3ÑÝ\"\u0092\u008eÓ\t\u0017\u0005î%\u0001\u0013¥ñ\u0010\u0011d\u0092ÐD<!.6W\u0006\u001amÕV\u0086\u0010<\u008eæ²\u0098\u0006\u008e\u001f\\Bé³\"b(Ò\u0010´p·õ3=\u008f2¶A\u007f\u0084 Ä\u009dm0\u0013°´\u0081.ÕµK\u0011_Ïè÷ºü£ôü)Ih¨·7\u008a\u0002p\u001ct\u0004\u008dÿ3å±Gxðm\t?YÜ\u0004\u001f\btñ\u0010doÞ¸ë\"ºfIÂJ\u000e àA\u008f\u0010-0o8Ë\u0015\u0013Â\u0090\u0014Îµd\u001bëØ\u0010¤ÚmH\u0082\u0013\u0011¤\u0090Ãôåó^ó\t\u0018äTJ\u0096:o\u001a`\u007f\u0083x\u00872³Öã ®nx6\u00904\u008f";
      int var8 = "3ÑÝ\"\u0092\u008eÓ\t\u0017\u0005î%\u0001\u0013¥ñ\u0010\u0011d\u0092ÐD<!.6W\u0006\u001amÕV\u0086\u0010<\u008eæ²\u0098\u0006\u008e\u001f\\Bé³\"b(Ò\u0010´p·õ3=\u008f2¶A\u007f\u0084 Ä\u009dm0\u0013°´\u0081.ÕµK\u0011_Ïè÷ºü£ôü)Ih¨·7\u008a\u0002p\u001ct\u0004\u008dÿ3å±Gxðm\t?YÜ\u0004\u001f\btñ\u0010doÞ¸ë\"ºfIÂJ\u000e àA\u008f\u0010-0o8Ë\u0015\u0013Â\u0090\u0014Îµd\u001bëØ\u0010¤ÚmH\u0082\u0013\u0011¤\u0090Ãôåó^ó\t\u0018äTJ\u0096:o\u001a`\u007f\u0083x\u00872³Öã ®nx6\u00904\u008f"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = d(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     o = var9;
                     p = new String[11];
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

                  var6 = "h\u0087) =»øí\u000e¼\u0018ÿþ¨*\u0085\u0010Tç=Ú0Á1_Bp\u0091d®|\u0012!";
                  var8 = "h\u0087) =»øí\u000e¼\u0018ÿþ¨*\u0085\u0010Tç=Ú0Á1_Bp\u0091d®|\u0012!".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 d(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 29137;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_FBA8B8", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = o[var5].getBytes("ISO-8859-1");
         p[var5] = d(((Cipher)var4[0]).doFinal(var9));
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
         throw new RuntimeException("org/rusherhack/client/impl/C_FBA8B8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (y[var4] != null) {
         return var4;
      } else {
         Object var5 = x[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 9;
               case 1 -> 11;
               case 2 -> 21;
               case 3 -> 44;
               case 4 -> 60;
               case 5 -> 48;
               case 6 -> 16;
               case 7 -> 10;
               case 8 -> 12;
               case 9 -> 35;
               case 10 -> 54;
               case 11 -> 58;
               case 12 -> 22;
               case 13 -> 37;
               case 14 -> 13;
               case 15 -> 41;
               case 16 -> 26;
               case 17 -> 18;
               case 18 -> 32;
               case 19 -> 31;
               case 20 -> 62;
               case 21 -> 20;
               case 22 -> 39;
               case 23 -> 14;
               case 24 -> 38;
               case 25 -> 34;
               case 26 -> 43;
               case 27 -> 52;
               case 28 -> 3;
               case 29 -> 1;
               case 30 -> 36;
               case 31 -> 40;
               case 32 -> 55;
               case 33 -> 28;
               case 34 -> 33;
               case 35 -> 23;
               case 36 -> 59;
               case 37 -> 42;
               case 38 -> 27;
               case 39 -> 51;
               case 40 -> 17;
               case 41 -> 30;
               case 42 -> 56;
               case 43 -> 49;
               case 44 -> 2;
               case 45 -> 8;
               case 46 -> 4;
               case 47 -> 57;
               case 48 -> 0;
               case 49 -> 47;
               case 50 -> 50;
               case 51 -> 46;
               case 52 -> 6;
               case 53 -> 19;
               case 54 -> 29;
               case 55 -> 45;
               case 56 -> 15;
               case 57 -> 25;
               case 58 -> 5;
               case 59 -> 53;
               case 60 -> 63;
               case 61 -> 61;
               case 62 -> 24;
               default -> 7;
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

            y[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      x[0] = ";^i[xT%Vs\u0014\u001e@\"WR[&";
      x[1] = "uw\u0019\u0000?\u0016~x\bO^\u0018us\f\u0015";
      x[2] = "@&s2B\u0017K)b}%\u0015^\"b6\u001e";
      x[3] = int.class;
      y[3] = "java/lang/Integer";
      x[4] = "\bZh[:\b\u0014@j\u0007 \u001c\u0004C!\u0016$\u0014\u0002F{[)\r\u000e\u0006|\u0010<\t\u000eFh[\u000b\u0012\u000bG}&-\t\u0013Aa\u0012";
      x[5] = "$8!4g^8\"#h}J(!hyyB.$24|F;&hͪ";
      x[6] = "\u0012'Oo\u0001\u001c\u000e=M3\u001b\b\u001e>\u0006\"\u001f\u0000\u0018;\\o\u001a\u0004\r9\u0006˦";
      x[7] = "\u0006v?1|c\n~>z5k\u0016v<1Q\u007f\nw\u0017s~a\u0000w&";
      x[8] = "\u0001{Wg*-\u0001{@;&\"\u001b0@%&7\u001cA\u0012~~v";
      x[9] = "G4/*V7G48vZ8]\u007f8hZ-Z\u000ej1\n";
      x[10] = boolean.class;
      y[10] = "java/lang/Boolean";
      x[11] = "v\nPiO\u0013}\u0005A&2\u000bn\u0002Ho";
      x[12] = "(}A*VG4gCvLS$d\bgK@\"!SpM^4!kePZ\u0012{OhW";
      x[13] = "\u0004W\u0005~F\u0005\u0018M\u0007\"\\\u0011\bNL3[\u0002\u000e\u000b\u0001?Y\u001d\nK\u0006~U\u0002\fP\u000f5Z\u0004Ev\u0016\"]\u001e\ff\u0003 @\u0005\u0019@";
      x[14] = void.class;
      y[14] = "java/lang/Void";
      x[15] = "}\r9<\u0005xq\u00058wLpm\r:<(dq\f\u001bp\br}\u0016";
      x[16] = "w\bw\u0018%\"|\u0007fWE;p\u000bd\u000b";
      x[17] = "t\u0015}v(;h\u000f\u007f*2/x\f4;6'~\tnv;>rIi=.:r\t}v\u0013:~\nV1):H\u0002n,3 |";
      x[18] = "L\u0002n\b\u0019)9\"e\u0007\bfD:v\u0000\u0001/,";
      x[19] = "Wh\u007fX*o\u0003;,>%p\u0015\u0010gr's\u0000*yBJf\u0014om^7mV:\u001dE7%\u00197`Nupi,`\u0006:}\u0014'\"SJ";
      x[20] = "\\J&\u0010x\t\u000e\bb\r\u0004O\fU \fC_e\u000bm\u0005aK\u001fH-\u001db1\\J&\u0010x\t\u000e\bb\r\u0004";
      x[21] = "J+Z\u0000\u0000`\u001a6YS|ȈvwTQ\u001d~\u001dwA\u001bE\u0018I/\\Q\u0000}\u0019&Q\u0012|";
      x[22] = "\u0001 \u0002(\u0019\u0010\u000eh\fsdN\u0006,!&\tD\u00066\u0010\u000e\u0005Z\u00134\u00053\"H\u000e=l\u007f\u0000\u0019\n6\u0007\u007f\u0015SRP\\{^\u0018\t\"\n#\u0001^k";
      x[23] = "e\u0015Z\t)\u0013>\u001f^\u0017R\u00043\u0002<\f6\u00163$-/RQn\u001a\u0007\u001f(\u0012.\u0002\u0004e";
      x[24] = "\u0006\u0010\u0004\u0005t\fRCWc\u007f\u001aUF\u001cc}O^Q\f^-\u001cHRf";
      x[25] = "j-3\u007fv.8owb\nw5*\u0016gnk>Vr>ns),1~vpS";
      x[26] = "tzRcZNceWmeXqu/l\\\u000b${]:\u0004Tb\u0019\u0012>\u000f\no&\u0016`\u001d_\u001dp\u001e:\u001b[  M,\u00181";
      x[27] = "\u0017\r\u007fjDLG\u0010|98OF\u0016tj\\UY\u0001XgUQF\ni\u0003\u0005P\u0013\rsh\u0005EYU\u0015>Z^\u0010\u001e*:\u0004LEl";
      x[28] = ";W&aJdo\u001a'4zӨ\u0000\u001c7i\u0016axG=m\b";
      x[29] = "\u001fq\u0016?p{Oq\u00111\u0001h.|\u0015a8&\\*M>~D\u001eu\u0016bc6H-I$\u0001";
      x[30] = "U|W\u0001tyBcR\u000fKoPsrD,~QeVOK6\u0005%\u0013\\9`]zU>!8A#ZDzkS$*Wz`Bu\u0017\u0007)vA\u001f";
      x[31] = "^SS\u000eO\u001a\u000eNP]3\u000eb\fZ\\\n\u0006\u001cNS\u0015\\b\\Q\u0002^W\u001c\u001eXK\b3";
      x[32] = "+Z[L\u001b\u0014{GX\u001fg\u0003zG|A\n\tz]Ml\u001b\u0010mZ[X\u001b\u0001l;\fA_\rqP\fT\u0015U\u0017W\b@\u0016\u0017.V^J\bl";
      x[33] = "?C;\u0019{8;\u001d)L\tho]\u0018YHa~!k\u0012mbx[(Rua\u0002";
      x[34] = "|]_#4-(\u0010^v\u0004ԜG\u001d\u001c)=15KDv{S";
      x[35] = "pqfFcc\u007f\u007f*M\u0012\"@0a\u0015+l2f9Jm\u000ep9b\u0016p|&a=P\u0012";
      x[36] = "\u0005\u0003d 9\u007f\u0012\u001ca.\u0006o\u0001\u001c\u0019/?:U\u0002kyge\u0013`$}l;\u001e_ #~nl";
      x[37] = "7J\u0019K\u00053gW\u001a\u0018yſ\u000b\u0016\u0017\u001a\u0018-`\u0016\u0002P@K1\u001b\u0017G\u00031r[\u000fDy";
      x[38] = "`-V\u007fk\u00072o\u0012b\u0017C>\u0016@~LC#7Ka\u0017\u0005i2HtmF)*K\u000e'\u0006coO|q^<)-";
      x[39] = "t[\u0018L{`$F\u001b\u001f\u0007t%A\u001f_fq,[\u0000HJ|%_\u001fC{\u0018uX\u0018\u001eu'q\u0006\nK\u0007%,\u0002\u0013Cl%9HK%";
      x[40] = "\u0017 2\u0017;(\u0000?7\u0019\u00047\u00178O\u0018=mG!=Ne2\u0001CpMho\u0002& De,~";
      x[41] = "^\u001fQfaH\u000e\u0002R5\u001dŹb@\u0004m{P\u0010\u0014W>";
      x[42] = "s`.5$'#}-fX<O:4&ho1ny'=";
      x[43] = ",I}\u001c?\nx\u001a.z'\u0005nvd\u0007g\br\u000boE2xi\u000b'\n?\u0005bIrz$\u0005*\u0006\u007f\u0007/G\u007fv";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = x[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(y[var4]);
            x[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field g(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field h(Class var0, String var1, Class var2) {
      Field var3 = g(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = h(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field o(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = x[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = y[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               x[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     x[var4] = var13;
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
               var12 = n(81344027711642L, 0L);
            }
         }
      }
   }

   private static Method g(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method h(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = g(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = h(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method p(long var0, long var2) {
      int var4 = m(var0, var2);
      Object var5 = x[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = y[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = n(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = g(var23, var10, var15, var13, var14);
            if (var26 != null) {
               x[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(81344027711642L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = h(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     x[var4] = var19;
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
               var23 = n(81344027711642L, 0L);
            }
         }
      }
   }

   private static MethodHandle d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 163 && var8 != 201 && var8 != 'H' && var8 != 234) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 't') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 244) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 163) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 201) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'H') {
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

   private static Object d(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = d(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite h(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_FBA8B8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
