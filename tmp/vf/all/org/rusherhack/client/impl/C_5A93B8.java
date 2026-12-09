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
import net.minecraft.class_1299;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.local.LocalAccess;

public final class C_5A93B8 extends EntityTypeListSetting {
   private final HashMap<class_1299<?>, Integer> ĺ;
   private static final long b = C_D10D50.a(-561023924787137562L, -3778090873021931046L, MethodHandles.lookup().lookupClass()).a(38771635111033L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] w = new Object[44];
   private static final String[] x = new String[44];

   public void Ն(class_1299<?> param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_5A93B8.b J
      // 03: ldc2_w 75288182976600
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -8767332189233518380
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
      // 1e: ldc2_w -8765997900785644313
      // 21: lload 3
      // 22: pop2
      // 23: pop2
      // 24: checkcast net/minecraft/class_1299
      // 27: invokevirtual org/rusherhack/client/impl/C_5A93B8.ɢ (Lnet/minecraft/class_1299;)Z
      // 2a: ifeq 6c
      // 2d: goto 3d
      // 30: ldc2_w -8766276002745062687
      // 33: lload 3
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_5A93B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 1
      // 3e: ldc2_w -8766230176012244771
      // 41: lload 3
      // 42: pop2
      // 43: pop2
      // 44: getfield org/rusherhack/client/impl/C_5A93B8.ĺ Ljava/util/HashMap;
      // 47: aload 0
      // 48: iload 2
      // 49: ldc2_w -8766116616232206437
      // 4c: lload 3
      // 4d: pop2
      // 4e: pop2
      // 4f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 52: ldc2_w -8766343580277032038
      // 55: lload 3
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 5b: goto 6b
      // 5e: ldc2_w -8766276002745062687
      // 61: lload 3
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/impl/C_5A93B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: pop
      // 6c: return
   }

   @Override
   public String[] getElementAttributes(class_1299<?> var1) {
      long var2 = b ^ 27905249421916L;
      class_1299 var6 = var1;

      try {
         if (var6 == null) {
            int var14 = 1;
            String[] var9 = new String[2];
            var14 = (boolean)1;
            var14 = 5 >> 3;
            int var21 = 1;
            short var10003 = 27986;
            long var22 = 7135391702458390937L ^ var2;
            long var23 = -2567925126027318026L;
            var9[var14] = "Entity Type";
            var14 = 5 >> 2;
            var21 = 5 >> 2;
            var10003 = 26580;
            long var25 = 1185312954417894170L ^ var2;
            long var26 = -2567412434797683062L;
            var9[var14] = "Color";
            return var9;
         }
      } catch (class_151 var5) {
         long var10001 = -2570513653610237723L;
         throw d(var5);
      }

      long var10002 = -2567232822105235250L;
      int var4 = this.Ŧ(var1);
      boolean var10 = true;
      String[] var8 = new String[2];
      boolean var11 = true;
      int var12 = 2 & 5;
      int var10004 = 1;
      long var10005 = -2571203398366573604L;
      var8[var12] = this.getElementDisplayName(var1);
      int var13 = 3 & 5;
      var10004 = 3 & 5;
      long var20 = -2571296874295143241L;
      var8[var13] = Integer.toHexString(var4);
      return var8;
   }

   public int Ŧ(class_1299<?> var1) {
      long var2 = b ^ 118185416001757L;
      long var10001 = 9141523420513636440L;
      HashMap var6 = this.ĺ;
      long var10003 = 9142168130944493065L;
      var10003 = 9142044527477085474L;
      var10003 = 9141880606680333172L;
      int var10002 = this.ȳ.Ӻ.getValueRGB();
      var10003 = 9141551216290924318L;
      Integer var9 = var10002;
      var10003 = 9141354523117713191L;
      Integer var7 = var6.getOrDefault(var1, var9);
      var10001 = 9141951665917338259L;
      return var7;
   }

   @Override
   public JsonElement serializeElement(class_1299<?> var1) {
      long var2 = b ^ 92747533888045L;
      JsonElement var4 = super.serializeElement(var1);
      JsonObject var6 = new JsonObject();
      short var10000 = 29496;
      long var10001 = 6550397385557002117L ^ var2;
      short var10004 = 1867;
      long var10005 = 675234853861274610L ^ var2;
      h<"e">(var6, h<"Ë">("LZ]]]Mv@PDL", -2581221678056838009L, var2), var4, -2580741512174440825L, var2);
      h<"e">(
         var6,
         h<"Ë">(", # =", -2580568337406517509L, var2),
         h<"Ë">(h<"e">(this, var1, -2581100922599595841L, var2), -2581284678002727442L, var2),
         -2584834683209066421L,
         var2
      );
      return var6;
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      long var2 = b ^ 100129698857704L;
      short var10004 = 18035;
      long var10005 = 2231584520076990982L ^ var2;
      var10005 = -5410890489949060030L;
      String var6 = "HPM";
      short var8 = 27445;
      long var10006 = 2607375856290346828L ^ var2;
      var10006 = -5410242011180698050L;
      return new C_DE2A5E(this, var1, var6, StringCapture.$("Adds an entity type to the list"));
   }

   @Override
   public class_1299<?> deserializeElement(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_5A93B8.b J
      // 003: ldc2_w 131961501424211
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -1414392316601367841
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
      // 026: ldc2_w -1415025190461177622
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/C_5A93B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 0
      // 034: goto 044
      // 037: ldc2_w -1415025190461177622
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/C_5A93B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: checkcast com/google/gson/JsonObject
      // 047: dup
      // 048: astore 5
      // 04a: sipush 18710
      // 04d: ldc2_w 4320788182871035353
      // 050: lload 2
      // 051: lxor
      // 052: pop2
      // 053: pop
      // 054: ldc "LZ]]]Mv@PDL"
      // 056: ldc2_w -1417643422071169799
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast java/lang/String
      // 05f: ldc2_w -1415173170041051114
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: checkcast java/lang/String
      // 068: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 06b: ifne 07d
      // 06e: aconst_null
      // 06f: areturn
      // 070: ldc2_w -1415025190461177622
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/C_5A93B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: aload 1
      // 07e: aload 5
      // 080: sipush 20724
      // 083: ldc2_w 5403627737790075954
      // 086: lload 2
      // 087: lxor
      // 088: pop2
      // 089: pop
      // 08a: ldc_w "entity_type"
      // 08d: ldc2_w -1418116442747392379
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: checkcast java/lang/String
      // 096: ldc2_w -1414190249612940494
      // 099: lload 2
      // 09a: pop2
      // 09b: pop2
      // 09c: checkcast java/lang/String
      // 09f: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0a2: invokespecial org/rusherhack/client/api/setting/EntityTypeListSetting.deserializeElement (Lcom/google/gson/JsonElement;)Lnet/minecraft/class_1299;
      // 0a5: dup
      // 0a6: astore 0
      // 0a7: ifnonnull 0b9
      // 0aa: aconst_null
      // 0ab: areturn
      // 0ac: ldc2_w -1415025190461177622
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: checkcast net/minecraft/class_151
      // 0b5: invokestatic org/rusherhack/client/impl/C_5A93B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b8: athrow
      // 0b9: aload 5
      // 0bb: aload 4
      // 0bd: ifnull 154
      // 0c0: sipush 673
      // 0c3: ldc2_w 5385804025196316257
      // 0c6: lload 2
      // 0c7: lxor
      // 0c8: pop2
      // 0c9: pop
      // 0ca: ldc_w "J[E[["
      // 0cd: ldc2_w -1417643422071169799
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast java/lang/String
      // 0d6: invokestatic org/rusherhack/client/api/utils/InputBuilder.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0d9: ldc2_w -1415173170041051114
      // 0dc: lload 2
      // 0dd: pop2
      // 0de: pop2
      // 0df: checkcast java/lang/String
      // 0e2: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0e5: ifeq 155
      // 0e8: goto 0f8
      // 0eb: ldc2_w -1415025190461177622
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast net/minecraft/class_151
      // 0f4: invokestatic org/rusherhack/client/impl/C_5A93B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f7: athrow
      // 0f8: aload 1
      // 0f9: ldc2_w -1417749443755212074
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: getfield org/rusherhack/client/impl/C_5A93B8.ĺ Ljava/util/HashMap;
      // 102: aload 0
      // 103: aload 5
      // 105: sipush 4647
      // 108: ldc2_w 936070743084439266
      // 10b: lload 2
      // 10c: lxor
      // 10d: pop2
      // 10e: pop
      // 10f: ldc ", # ="
      // 111: ldc2_w -1418116442747392379
      // 114: lload 2
      // 115: pop2
      // 116: pop2
      // 117: checkcast java/lang/String
      // 11a: invokestatic org/rusherhack/core/command/argument/StringCapture.$ (Ljava/lang/String;)Ljava/lang/String;
      // 11d: ldc2_w -1414190249612940494
      // 120: lload 2
      // 121: pop2
      // 122: pop2
      // 123: checkcast java/lang/String
      // 126: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 129: ldc2_w -1414275767355190579
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 132: ldc2_w -1417715669367515760
      // 135: lload 2
      // 136: pop2
      // 137: pop2
      // 138: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 13b: ldc2_w -1415101665051946607
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 144: goto 154
      // 147: ldc2_w -1415025190461177622
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: checkcast net/minecraft/class_151
      // 150: invokestatic org/rusherhack/client/impl/C_5A93B8.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 153: athrow
      // 154: pop
      // 155: aload 0
      // 156: areturn
   }

   @Override
   public void reset(boolean var1) {
      long var2 = b ^ 17179167776460L;
      super.reset(var1);
      long var10001 = 2939817011450824265L;
      var10001 = 2940767927912224160L;
      this.ĺ.clear();
   }

   public C_5A93B8(Module_1796C2 var1, String var2, String var3) {
      this.ȳ = var1;
      boolean var10004 = true;
      int var10003 = 3 ^ 3;
      int var10005 = 2 ^ 3;
      class_1299[] var6 = new class_1299[var10003];
      boolean var10006 = true;
      super(var2, var3, (boolean)var10005, var6);
      this.ĺ = new HashMap<>();
   }

   public boolean ɢ(class_1299<?> var1) {
      return super.add(var1);
   }

   @Override
   public void clear() {
      long var1 = b ^ 116804308518658L;
      long var10002 = 3531444823511621511L;
      var10002 = 3531333918566501486L;
      this.ĺ.clear();
      super.clear();
   }

   static {
      d();
      long var0 = b ^ 25635515780017L;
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
      String var6 = "~Â æÛÈ\u0001\u008csm\n\\\u0018\u0086ÑPZå\u0002µ§çÄ3 ·ÿ:-\u0016æ5J\\â Oå\u0085O+\u00adL¯ô\u007f\u009aZ\u0088½O\u0015I+\u0085\u0080\u0010\u0010¡ì \u0084HÍ\u000eªoÑE#\u009b\u001a\u00886 «YK|\u009e\u009b\\\u001bz\\\u0097û\u008bÃ½[Ó\u0000\u0099l}¹b\u0096B<J\u001bKä89\u0010ï\u001d¹ÅyH*ÆÓ\fdHÎ\t\u0005.8÷\u008eÆK\u0018aUi\u000eçá2¯2½¯[\u009bC.å\u001b4Æ\u009f\u0093^áeõ¹\u009d\u0090ì\u009d\u000f\u009d\bì\u0097Ý~\u0010Ú\u00adC¸±ÂLº\u0005\u00adÍ#\u0011\u0010#3N©zD>Þ¤\u000f\fo\u0014\u0083ø\u0087\u0010äáf\u008d\u0014\u0096rìtôhØ²\u001eïZ";
      int var8 = "~Â æÛÈ\u0001\u008csm\n\\\u0018\u0086ÑPZå\u0002µ§çÄ3 ·ÿ:-\u0016æ5J\\â Oå\u0085O+\u00adL¯ô\u007f\u009aZ\u0088½O\u0015I+\u0085\u0080\u0010\u0010¡ì \u0084HÍ\u000eªoÑE#\u009b\u001a\u00886 «YK|\u009e\u009b\\\u001bz\\\u0097û\u008bÃ½[Ó\u0000\u0099l}¹b\u0096B<J\u001bKä89\u0010ï\u001d¹ÅyH*ÆÓ\fdHÎ\t\u0005.8÷\u008eÆK\u0018aUi\u000eçá2¯2½¯[\u009bC.å\u001b4Æ\u009f\u0093^áeõ¹\u009d\u0090ì\u009d\u000f\u009d\bì\u0097Ý~\u0010Ú\u00adC¸±ÂLº\u0005\u00adÍ#\u0011\u0010#3N©zD>Þ¤\u000f\fo\u0014\u0083ø\u0087\u0010äáf\u008d\u0014\u0096rìtôhØ²\u001eïZ"
         .length();
      char var5 = 24;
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
                     n = var9;
                     o = new String[10];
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

                  var6 = "ä©x»ÑÉ\u0082¬\u0013À\u001dîfý¯c\u0015üe_·KG%áy'VÞÌâ\u0095\u0010×í)7ÁeÖ\u009bH\u0090X\u001f~c!\u0096";
                  var8 = "ä©x»ÑÉ\u0082¬\u0013À\u001dîfý¯c\u0015üe_·KG%áy'VÞÌâ\u0095\u0010×í)7ÁeÖ\u009bH\u0090X\u001f~c!\u0096".length();
                  var5 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26769;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_5A93B8", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = n[var5].getBytes("ISO-8859-1");
         o[var5] = d(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5A93B8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (x[var4] != null) {
         return var4;
      } else {
         Object var5 = w[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 47;
               case 1 -> 57;
               case 2 -> 63;
               case 3 -> 54;
               case 4 -> 60;
               case 5 -> 3;
               case 6 -> 31;
               case 7 -> 24;
               case 8 -> 56;
               case 9 -> 17;
               case 10 -> 40;
               case 11 -> 25;
               case 12 -> 36;
               case 13 -> 30;
               case 14 -> 41;
               case 15 -> 32;
               case 16 -> 15;
               case 17 -> 46;
               case 18 -> 44;
               case 19 -> 43;
               case 20 -> 38;
               case 21 -> 45;
               case 22 -> 62;
               case 23 -> 8;
               case 24 -> 42;
               case 25 -> 16;
               case 26 -> 49;
               case 27 -> 52;
               case 28 -> 55;
               case 29 -> 28;
               case 30 -> 18;
               case 31 -> 4;
               case 32 -> 11;
               case 33 -> 34;
               case 34 -> 48;
               case 35 -> 35;
               case 36 -> 51;
               case 37 -> 33;
               case 38 -> 19;
               case 39 -> 58;
               case 40 -> 29;
               case 41 -> 2;
               case 42 -> 53;
               case 43 -> 26;
               case 44 -> 14;
               case 45 -> 59;
               case 46 -> 37;
               case 47 -> 9;
               case 48 -> 27;
               case 49 -> 39;
               case 50 -> 22;
               case 51 -> 12;
               case 52 -> 23;
               case 53 -> 1;
               case 54 -> 5;
               case 55 -> 6;
               case 56 -> 50;
               case 57 -> 7;
               case 58 -> 20;
               case 59 -> 13;
               case 60 -> 0;
               case 61 -> 10;
               case 62 -> 21;
               default -> 61;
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

            x[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      w[0] = "\u0014\"\u0010#\u0012i\u0018*\u0011h[a\u0004\"\u0013#?u\u0018#2o\u001fc\u00149";
      w[1] = "8{.qx93t?>\u0005! s6w";
      w[2] = "\u00108\u0018=\">\u001b7\trB'\u0017;\u000b.";
      w[3] = void.class;
      x[3] = "java/lang/Void";
      w[4] = "X!Az]tS.P5:vF%P~\u0001";
      w[5] = int.class;
      x[5] = "java/lang/Integer";
      w[6] = ":+\u0019?h%&1\u001bcr162Prv907\n?{ <w\u000bes<&w7\u007fj%!\u001b\u000bxv40+";
      w[7] = "\u0018:\u0001w\u001f\u0001\u0004 \u0003+\u0005\u0015\u0014#H:\u0001\u001d\u0012&\u0012w\u0004\u0019\u0007$Hȸ";
      w[8] = "<\u0017C^%F<\u0017T\u0002)I&\\T\u001c)\\!-\u0006Bq\u0016";
      w[9] = "`3\r\u0012%>l;\fYl6p3\u000e\u0012\b\"l2%P'<f2\u0014";
      w[10] = "3{e\u001e)J/agB3^?b,S4M9'a_6R=gf\u001e:M;|oU5KrZvB2Q;Jc@/J.l";
      w[11] = "P\u0007o^mRN\u000fu\u0011\u000bFI\u000eT^3";
      w[12] = boolean.class;
      x[12] = "java/lang/Boolean";
      w[13] = "\u001f~IJl\u0014\u0003dK\u0016v\u0000\u0013g\u0000\u0007r\b\u0015bZJw\f\u0000`\u0000̔";
      w[14] = "\u000bT>\u0002\fN\u000bT)^\u0000A\u0011\u001f)@\u0000T\u0016n{\u0019P";
      w[15] = "F2?1\u001bzM=.~ztF6*$";
      w[16] = "/<\u0004xQ03&\u0006$K$#%M5O,% \u0017xB5)`\u00103W1) \u0004x`*,!\u0011\u0005F14'\r1";
      w[17] = "\u0001NoE\"\u0006\u001dTm\u00198\u0012\rW&\b<\u001a\u000bR|E1\u0003\u0007\u0012{\u000e$\u0007\u0007RoE\u0015\u001d\u001aU|\u0012\u0004\n\u001eYD\u0002#\u0007=Y|\u001f9\u001d\t";
      w[18] = "\u0001<\u0007C\u0015bt\u001c\fL\u0004-\t\u0004\u001fK\rda";
      w[19] = "W_e*`\u0010W\u0019>$\u001a\u0019\u0005\\C=V\u001b\u0006Iy#fv\u0001O}&#\u001f\u0004\u001e8+\u001a\u001f\u0007Ye~s\u001aV\u001chGs\u0019\u0011A=.vHTL\u0004";
      w[20] = "\rwLs'\u0012V-\nf\\Q_)\rq\u001bA6v\u0002xfAJ&Kp'/\rwLs'\u0012V-\nf\\";
      w[21] = "\u001a'|w-JZos=Qņ&jil<\u000e@j/72";
      w[22] = "\u0003@V\u0015\u0006!C\bY_zɵ?\u000f^\f\u0010{\u000eBM\u0011\u000b\u001f\u000fN\fQ\u001ceMH\rRz";
      w[23] = "*\u0001\n\"*A|I\u0003~S\r\u0016OP,.GfI\u001d+S_+]\u0010&#YfZm";
      w[24] = "h\u0016^[\feoG\u001fFooo\u000b<R\u000b}o--qo;p\u0013XU\u0013k9\u001b\u0019;";
      w[25] = "{F(Y;[;\u000e'\u0013GċG\t @-\u0001vD3]6e|F&\u0019)\u0019,\u000f.XG";
      w[26] = "t\u0004)\r\u00158tBr\u0003o5/\u0016!\u001aod!\u001b4\u0007V87\u0014&`";
      w[27] = "\u000b8kp]tPb-e&(V~\tvB4]\u0002lmBs^~<$J20";
      w[28] = "\u001e0/oQ2\u00140v\u0004\\c\u0011Ro9Yr\u001b\"it^\u000fC+{5TrB(-955\u00172mc\fi\u0001=\u007f\u0004";
      w[29] = "\u000bmfoqXF7oj\u0011ӆ:d`6qW_c1wl";
      w[30] = "}Hq\u001eT@{\u0019aJj\u0014B\u000e.B\u0017^2\bcEjF\u007f\u001cnH\u001a@2\u001b\u0013";
      w[31] = "\\\u007f)No\r\u001c7&\u0004\u0013Ȉ`< SvS\fqzZs";
      w[32] = "\u0011:\u0000} \u000fQr\u000f7\\]@3\u0007}=XI)\u0018j\u0011U@-\u0007a 1\u00131\u00006=L\u00122V:\\\fO+\u0000cmA\\6\u001b\u0007";
      w[33] = "f)v\u0002j\u001b|=4A\u0015\u0014a%\u0002Xx\u001ea?3pt\u0000t=&MS\u0012i4O\u0001w\u0018f=~Ld\u0005}Y1\u0001y\u0006j)7L~{";
      w[34] = "\th]yjT\u0003h\u0004\u0012g\u0005\u0006R\u0019uv\u0004\u0010v\u0012\u0012pT\u0006w\u0005bv\u0019\u0001\nZmv\u0000Z1\u000fqt\nj0\trr\u000eSl\u001f}`i";
      w[35] = "25$\u0014ZSr}+^&\u0016c=/\u0007B\f|*\u0003\nK\bc!2n\u001b\u000fm-*_V\u001cp6NP_\u0007?&3Q\\Q3G";
      w[36] = "%c\tE,\u0016$`_IM\u0004vf*\u000f\f\rg\u001aX\u0006)Quf\bO!\u0010\u001b";
      w[37] = "fI}.Y9+\u0013t+9ԚWT''D3'Rj 9";
      w[38] = "6/U\u001a7\u0004</\fq<T)M\u0015L?D3=\u0013\u000189k4\u0001@2Dj7WLS";
      w[39] = "i?r^\tb2e4Kr#5E#A)#(d(^rd at_\u000e4ii51\fb>x(A\n/9\u0005";
      w[40] = "~w\u0013\\ 1twJ7$ef\u0015S\n(q{eUG/\f-i\u001d\t\"voo\u001c\nD";
      w[41] = "\u0011\u0002\u000b\u000bk2QJ\u0004A\u0017c@\f,\u0015zi@\u0016\u001d8kpW\u0011\u000b\fkaVp\\\u0013tfIA\u0011\u0000i}-\u001b\u0018\u0018-~FKX\u001et\f";
      w[42] = "xm\u0001%]:8%\u000eo!hDvZ!Ek{c\u000e=D\u0004-.\u0015;N;8z\t:!";
      w[43] = "\u0019We>\b(\u0019\u0011>0r6[T\u0004:\u001d7G\u0011m?LrJ(m<\u000b/\u001fAhmN\"&Ak*\u0013wOD:o\u001eN";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = w[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(x[var4]);
            w[var4] = var5;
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = x[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               w[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     w[var4] = var13;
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
               var12 = n(1062814053428797L, 0L);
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
      Object var5 = w[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = x[var4];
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
               w[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1062814053428797L, 0L);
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
                     w[var4] = var19;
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
               var23 = n(1062814053428797L, 0L);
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
         if (var8 != 'l' && var8 != 238 && var8 != 'F' && var8 != 'o') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'e') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 203) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'l') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 238) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'F') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_5A93B8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
