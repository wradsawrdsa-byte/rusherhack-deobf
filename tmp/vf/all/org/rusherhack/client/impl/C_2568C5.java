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
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import org.rusherhack.client.C_463632;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.setting.BlockListSetting;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.local.LocalAccess;

public final class C_2568C5 extends BlockListSetting {
   private final HashMap<class_2248, Integer> Ѝ;
   private static final long b = C_D10D50.a(8216341402170475565L, 5259868218237746910L, MethodHandles.lookup().lookupClass()).a(85210373050767L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static final Object[] w = new Object[56];
   private static final String[] x = new String[56];

   public int ĸ(class_2248 var1) {
      long var2 = b ^ 135003406658637L;
      long var10002 = 5287093964986513283L;
      HashMap var6 = this.Ѝ;
      var10002 = 5283388958880762143L;
      long var10004 = 5286352379735141473L;
      int var9 = this.ʜ.ʂ(var1);
      long var10003 = 5283816439269718210L;
      Integer var10 = var9;
      var10003 = 5283648648738348659L;
      Integer var7 = var6.getOrDefault(var1, var10);
      long var10001 = 5286512537089672333L;
      return var7;
   }

   public C_2568C5(Module_1796C2 var1, String var2, String var3) {
      long var4 = b ^ 1978022328786L;
      this.ʜ = var1;
      boolean var10004 = true;
      int var10003 = 5 >> 2;
      class_2248[] var8 = new class_2248[2];
      int var10006 = 1;
      var10006 = 3 & 4;
      int var10008 = 1;
      long var10007 = -2536222053155751640L;
      var8[var10006] = class_2246.field_10316;
      var10006 = 3 >> 1;
      var10008 = 3 >> 1;
      var10007 = -2538965612378985840L;
      var8[var10006] = class_2246.field_10027;
      super(var2, var3, (boolean)var10003, var8);
      this.Ѝ = new HashMap<>();
      Consumer var10001 = var1x -> {
         long var2x = b ^ 77316063979821L;
         C_2568C5 var5 = this;

         try {
            long var7 = -3732812450096968577L;
            var7 = -3730081515908274030L;
            var7 = -3730996129827291142L;
            if (var5.ʜ.Ϭ.isActive()) {
               long var10000 = -3731207979478979278L;
               var7 = -3732582128888563446L;
               C_463632 var6 = C_D4316F.π.ȴ();
               var7 = -3729220240961135677L;
               var6.reloadChunks();
            }
         } catch (class_151 var4x) {
            long var10001x = -3732457687174542601L;
            throw d(var4x);
         }
      };
      long var10002 = -2539262481751526065L;
      this.onChange(var10001);
   }

   @Override
   public class_2248 deserializeElement(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_2568C5.b J
      // 003: ldc2_w 90366798514681
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 7848310306967228753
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
      // 026: ldc2_w 7847436468202154531
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/client/impl/C_2568C5.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 0
      // 034: goto 044
      // 037: ldc2_w 7847436468202154531
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: checkcast net/minecraft/class_151
      // 040: invokestatic org/rusherhack/client/impl/C_2568C5.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 043: athrow
      // 044: checkcast com/google/gson/JsonObject
      // 047: dup
      // 048: astore 5
      // 04a: sipush 20315
      // 04d: ldc2_w 7820551273758083190
      // 050: lload 2
      // 051: lxor
      // 052: pop2
      // 053: pop
      // 054: ldc "block"
      // 056: ldc2_w 7848257848181512747
      // 059: lload 2
      // 05a: pop2
      // 05b: pop2
      // 05c: checkcast java/lang/String
      // 05f: ldc2_w 7848786333783654390
      // 062: lload 2
      // 063: pop2
      // 064: pop2
      // 065: checkcast java/lang/String
      // 068: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 06b: ifne 07d
      // 06e: aconst_null
      // 06f: areturn
      // 070: ldc2_w 7847436468202154531
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast net/minecraft/class_151
      // 079: invokestatic org/rusherhack/client/impl/C_2568C5.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07c: athrow
      // 07d: aload 1
      // 07e: aload 5
      // 080: sipush 6667
      // 083: ldc2_w 3703342936477998383
      // 086: lload 2
      // 087: lxor
      // 088: pop2
      // 089: pop
      // 08a: ldc "block"
      // 08c: ldc2_w 7849085413198149135
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: checkcast java/lang/String
      // 095: ldc2_w 7848978558592966186
      // 098: lload 2
      // 099: pop2
      // 09a: pop2
      // 09b: checkcast java/lang/String
      // 09e: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0a1: invokespecial org/rusherhack/client/api/setting/BlockListSetting.deserializeElement (Lcom/google/gson/JsonElement;)Lnet/minecraft/class_2248;
      // 0a4: dup
      // 0a5: astore 0
      // 0a6: ifnonnull 0b8
      // 0a9: aconst_null
      // 0aa: areturn
      // 0ab: ldc2_w 7847436468202154531
      // 0ae: lload 2
      // 0af: pop2
      // 0b0: pop2
      // 0b1: checkcast net/minecraft/class_151
      // 0b4: invokestatic org/rusherhack/client/impl/C_2568C5.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b7: athrow
      // 0b8: aload 5
      // 0ba: aload 4
      // 0bc: ifnull 14c
      // 0bf: sipush 27184
      // 0c2: ldc2_w 7864855274262555932
      // 0c5: lload 2
      // 0c6: lxor
      // 0c7: pop2
      // 0c8: pop
      // 0c9: ldc "color"
      // 0cb: ldc2_w 7848257848181512747
      // 0ce: lload 2
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: checkcast java/lang/String
      // 0d4: ldc2_w 7848786333783654390
      // 0d7: lload 2
      // 0d8: pop2
      // 0d9: pop2
      // 0da: checkcast java/lang/String
      // 0dd: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0e0: ifeq 14d
      // 0e3: goto 0f3
      // 0e6: ldc2_w 7847436468202154531
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: checkcast net/minecraft/class_151
      // 0ef: invokestatic org/rusherhack/client/impl/C_2568C5.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f2: athrow
      // 0f3: aload 1
      // 0f4: ldc2_w 7848559233843188279
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: getfield org/rusherhack/client/impl/C_2568C5.Ѝ Ljava/util/HashMap;
      // 0fd: aload 0
      // 0fe: aload 5
      // 100: sipush 11085
      // 103: ldc2_w 5022983941062110309
      // 106: lload 2
      // 107: lxor
      // 108: pop2
      // 109: pop
      // 10a: ldc "color"
      // 10c: ldc2_w 7849085413198149135
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: checkcast java/lang/String
      // 115: ldc2_w 7848978558592966186
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: checkcast java/lang/String
      // 11e: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 121: ldc2_w 7848158879777526294
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 12a: ldc2_w 7847465134346624374
      // 12d: lload 2
      // 12e: pop2
      // 12f: pop2
      // 130: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 133: ldc2_w 7848846624810653942
      // 136: lload 2
      // 137: pop2
      // 138: pop2
      // 139: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 13c: goto 14c
      // 13f: ldc2_w 7847436468202154531
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: checkcast net/minecraft/class_151
      // 148: invokestatic org/rusherhack/client/impl/C_2568C5.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 14b: athrow
      // 14c: pop
      // 14d: aload 0
      // 14e: areturn
   }

   @Override
   public String[] getElementAttributes(class_2248 var1) {
      long var2 = b ^ 78724134016113L;
      class_2248 var6 = var1;

      try {
         if (var6 == null) {
            int var14 = 1;
            String[] var9 = new String[2];
            var14 = (boolean)1;
            var14 = 3 & 4;
            int var21 = 1;
            short var10003 = 10551;
            long var22 = 5335314762724373398L ^ var2;
            long var23 = -5664814442867587165L;
            var9[var14] = "Block";
            var14 = 3 >> 1;
            var21 = 3 >> 1;
            var10003 = 695;
            long var25 = 7387446649528277008L ^ var2;
            long var26 = -5663953617618998393L;
            var9[var14] = "Color";
            return var9;
         }
      } catch (class_151 var5) {
         long var10001 = -5661125566157981781L;
         throw d(var5);
      }

      long var10002 = -5664951935591705967L;
      int var4 = this.ĸ(var1);
      boolean var10 = true;
      String[] var8 = new String[2];
      boolean var11 = true;
      int var12 = 3 >> 2;
      int var10004 = 1;
      long var10005 = -5665422760229328550L;
      var8[var12] = this.getElementDisplayName(var1);
      int var13 = 3 & 5;
      var10004 = 3 & 5;
      long var20 = -5663845118465530442L;
      var8[var13] = Integer.toHexString(var4);
      return var8;
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      long var2 = b ^ 100356086764021L;
      short var10004 = 28480;
      long var10005 = 1823302739680276583L ^ var2;
      var10005 = -5411473406962171353L;
      String var6 = "add";
      short var8 = 3443;
      long var10006 = 2514437047456158298L ^ var2;
      var10006 = -5412899123522441725L;
      return new C_96815E(this, var1, var6, "Adds a block to the list");
   }

   public boolean Ӣ(class_2248 var1) {
      return super.add(var1);
   }

   @Override
   public void clear() {
      long var1 = b ^ 117025587827743L;
      long var10002 = 3534647674549473233L;
      var10002 = 3530836423981261150L;
      this.Ѝ.clear();
      super.clear();
   }

   @Override
   public void reset(boolean var1) {
      long var2 = b ^ 17366397717969L;
      super.reset(var1);
      long var10001 = 2937458500735768095L;
      var10001 = 2940402649331792016L;
      this.Ѝ.clear();
   }

   @Override
   public JsonElement serializeElement(class_2248 var1) {
      long var2 = b ^ 8293833248717L;
      JsonElement var4 = super.serializeElement(var1);
      JsonObject var6 = new JsonObject();
      short var10000 = 29498;
      long var10001 = 1144147671044829732L ^ var2;
      short var10004 = 11655;
      long var10005 = 8652555178393791645L ^ var2;
      h<"Y">(var6, h<"ú">("block", -6134244273432355809L, var2), var4, -6134644290873867396L, var2);
      h<"Y">(
         var6,
         h<"ú">("HNGNY", -6135635368194543557L, var2),
         h<"ú">(h<"Y">(this, var1, -6134381903528982227L, var2), -6137387811983156414L, var2),
         -6134160801941883854L,
         var2
      );
      return var6;
   }

   public void Շ(class_2248 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_2568C5.b J
      // 03: ldc2_w 38670680006524
      // 06: lxor
      // 07: lstore 3
      // 08: ldc2_w -5012579228762748972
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
      // 1e: ldc2_w -5012868212478847994
      // 21: lload 3
      // 22: pop2
      // 23: pop2
      // 24: checkcast net/minecraft/class_2248
      // 27: invokevirtual org/rusherhack/client/impl/C_2568C5.Ӣ (Lnet/minecraft/class_2248;)Z
      // 2a: ifeq 6c
      // 2d: goto 3d
      // 30: ldc2_w -5016234861465469786
      // 33: lload 3
      // 34: pop2
      // 35: pop2
      // 36: checkcast net/minecraft/class_151
      // 39: invokestatic org/rusherhack/client/impl/C_2568C5.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3c: athrow
      // 3d: aload 1
      // 3e: ldc2_w -5012825167481797454
      // 41: lload 3
      // 42: pop2
      // 43: pop2
      // 44: getfield org/rusherhack/client/impl/C_2568C5.Ѝ Ljava/util/HashMap;
      // 47: aload 0
      // 48: iload 2
      // 49: ldc2_w -5016241504256553997
      // 4c: lload 3
      // 4d: pop2
      // 4e: pop2
      // 4f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 52: ldc2_w -5014259625129341325
      // 55: lload 3
      // 56: pop2
      // 57: pop2
      // 58: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 5b: goto 6b
      // 5e: ldc2_w -5016234861465469786
      // 61: lload 3
      // 62: pop2
      // 63: pop2
      // 64: checkcast net/minecraft/class_151
      // 67: invokestatic org/rusherhack/client/impl/C_2568C5.d (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6a: athrow
      // 6b: pop
      // 6c: return
   }

   static {
      d();
      long var0 = b ^ 24576367689881L;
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
      String var6 = "\u0095\u009b\u009f\u0080Ø£Ì\\\u0005ÝµÔÄ\u0080\u001eþ\u0010Q\u000e5\u0086Õ\u0091¥õ¦á%Ôò=îc\u0010¶â~¹ú°1ä9j\u0080\u009byw¾p\u0010QUVÏ\u00ad\u001dRFSøxñ\u0012K\u0082b\u0010F,\b'|P Â)ØÖÐ\u008dAË{\u0010H\u00ad¼ày¼N\u0003|áÿ5g\u008f\u0017J\u0010\u008d\u0019:E\u0086\u0000/ºÊ\\zßóq®Ç\u0010\u001e0ò\u0007¾&\u0091ü\u001e\u008b\u008aEË^\u00ad\n";
      int var8 = "\u0095\u009b\u009f\u0080Ø£Ì\\\u0005ÝµÔÄ\u0080\u001eþ\u0010Q\u000e5\u0086Õ\u0091¥õ¦á%Ôò=îc\u0010¶â~¹ú°1ä9j\u0080\u009byw¾p\u0010QUVÏ\u00ad\u001dRFSøxñ\u0012K\u0082b\u0010F,\b'|P Â)ØÖÐ\u008dAË{\u0010H\u00ad¼ày¼N\u0003|áÿ5g\u008f\u0017J\u0010\u008d\u0019:E\u0086\u0000/ºÊ\\zßóq®Ç\u0010\u001e0ò\u0007¾&\u0091ü\u001e\u008b\u008aEË^\u00ad\n"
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

                  var6 = "5ª!\u009cñóøKûuç\nÝ`PÀ8¦\u0090\u001d \u0016¡\u0095B\u0087¾\u0086·Ç:`\"8ã~\u009eÆ^\u009cª\u0091\u0094\u0088û}\u0000Yíã\u0010ô>Qªð}À*R\u0084\rC\u009b.øðY\u0086Å\u001bÃ¶";
                  var8 = "5ª!\u009cñóøKûuç\nÝ`PÀ8¦\u0090\u001d \u0016¡\u0095B\u0087¾\u0086·Ç:`\"8ã~\u009eÆ^\u009cª\u0091\u0094\u0088û}\u0000Yíã\u0010ô>Qªð}À*R\u0084\rC\u009b.øðY\u0086Å\u001bÃ¶"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27597;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_2568C5", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2568C5" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 0;
               case 1 -> 57;
               case 2 -> 55;
               case 3 -> 28;
               case 4 -> 63;
               case 5 -> 34;
               case 6 -> 13;
               case 7 -> 31;
               case 8 -> 6;
               case 9 -> 40;
               case 10 -> 33;
               case 11 -> 42;
               case 12 -> 37;
               case 13 -> 44;
               case 14 -> 19;
               case 15 -> 58;
               case 16 -> 11;
               case 17 -> 16;
               case 18 -> 56;
               case 19 -> 36;
               case 20 -> 49;
               case 21 -> 8;
               case 22 -> 12;
               case 23 -> 22;
               case 24 -> 15;
               case 25 -> 1;
               case 26 -> 62;
               case 27 -> 48;
               case 28 -> 27;
               case 29 -> 50;
               case 30 -> 20;
               case 31 -> 2;
               case 32 -> 35;
               case 33 -> 41;
               case 34 -> 17;
               case 35 -> 25;
               case 36 -> 24;
               case 37 -> 3;
               case 38 -> 14;
               case 39 -> 26;
               case 40 -> 45;
               case 41 -> 52;
               case 42 -> 54;
               case 43 -> 10;
               case 44 -> 32;
               case 45 -> 4;
               case 46 -> 59;
               case 47 -> 30;
               case 48 -> 9;
               case 49 -> 18;
               case 50 -> 29;
               case 51 -> 60;
               case 52 -> 5;
               case 53 -> 38;
               case 54 -> 46;
               case 55 -> 21;
               case 56 -> 7;
               case 57 -> 39;
               case 58 -> 61;
               case 59 -> 53;
               case 60 -> 47;
               case 61 -> 51;
               case 62 -> 23;
               default -> 43;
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
      w[0] = "5H IG\r)R\"\u0015]\u00199Qi\u0004Y\u0011?T3I\\\u0015*ViĘ";
      w[1] = "U3\u000e`\u0015PU3\u0019<\u0019_Ox\u0019\"\u0019JH\tH|L\u0001";
      w[2] = boolean.class;
      x[2] = "java/lang/Boolean";
      w[3] = "\u0004Eh\n&F\u0004E\u007fV*I\u001e\u000e\u007fH*\\\u0019\u007f.\u0016\u007f\u0019";
      w[4] = "\u0017/-\u000e/\u0006\u000b5/R5\u0012\u001b6dC2\u0001\u001ds9E)\u0007\u00113-\u000e\u0011\u001a\u000b)\u0019E)\u0007\u00113-";
      w[5] = "7#\u0002Is\r)+\u0018\u0006;\r3!\u0000A2\u0016s\u0001\u001bF.\r0'\u0006";
      w[6] = "`m;y)9\u0015M0v8vhU#q1?\u0000";
      w[7] = "b#!ew\u001cn+ .>\u0014r#\"eZ\u0000n\"\t'u\u001ed\"8";
      w[8] = "hLB\"aHdDCi(@xLA\"LTdM`nlBhW";
      w[9] = "\"2\u0006Uit)=\u0017\u001a\u0014l::\u001eS";
      w[10] = "\u0013]=^Vy\u0018R,\u00116`\u0014^.M";
      w[11] = void.class;
      x[11] = "java/lang/Void";
      w[12] = "f\t\u000eKZ\u0003m\u0006\u001f\u0004=\u0001x\r\u001fO\u0006";
      w[13] = int.class;
      x[13] = "java/lang/Integer";
      w[14] = "s|\\aHhof^=R|\u007fe\u0015,Uoy N;Sqo m*HnuaU";
      w[15] = "Ss\u0004O>sOi\u0006\u0013$g_jM\u0002#tY/\u0016\u0015%jO/0\u0015>oRf6\u0015%jO";
      w[16] = "$DEPh+:L_\u001f\u000e?=M~P6";
      w[17] = "f*d}!\u0001f*s!-\u000e|as?-\u001b{\u0010!f}";
      w[18] = "\b^I\u0014bC\u0014DKHxW\u0004G\u0000Y|_\u0002BZ\u0014y[\u0017@\u0000͊";
      w[19] = "\u0006%\u001eAT\u0014\r*\u000f\u000e5\u001a\u0006!\u000bT";
      w[20] = "X\u001a7z/~D\u00005&5jT\u0003~71bR\u0006$zЂ";
      w[21] = "\"J5x=y>P7$'m.S|5#e(V&xŶ";
      w[22] = "\u0006Dsc`1\u001a^q?z%\n]:.~-\fX`c{)\u0019Z:ɾ";
      w[23] = "\u0016c\"n\u001d\u0005\ny 2\u0007\u0011\u001azk#\u0003\u0019\u001c\u007f1n\u000e\u0000\u0010?6%\u001b\u0004\u0010\u007f\"n-\u001c\u0016r.\f\u0006\u0003\rB 4\u001b\u0019\u0017v";
      w[24] = "\u0006=\u001a7\u0017\u0015\u0014!Oog\u0000\u0001'b*+\u0002\u00022X4\u001bo\u0000\"Ai\u001b\u0001\u00059W>g\u0003\u0015?\u001c,\t\u0006\u000e)KP\u000b\u0016\bbY>\u000e\r\u001e5%";
      w[25] = "'1\u00169\fd70N}1ȺK!Dx\u000b}*&K9L\u0006";
      w[26] = "is\u0014\u0003Zo$aN\u0002 *0j\f\bg:Y?\u0015\u001aJ%:4I\u0005@Tis\u0014\u0003Zo$aN\u0002 ";
      w[27] = "$\u007fPkm\b4*PZ`1&\"T4tT&u\u00139\fZu#\u0003\"iZ\"d\u000eZ";
      w[28] = "\r0p=. \u001dep\f˛\u0019\u000f'6e$r\no3u";
      w[29] = "+\u0018\u0014dh;9\u0004A<\u0018*%\u0013By\u0018~'DRg|# \u0013M\u0003";
      w[30] = "\u001c|{M!F\u001b;k\u0018\u001fHGh\u007f\u0011H\u001f\u001e>\"C\u001f\u001fOgv@dD\u0018? ";
      w[31] = ")\u0011+^Sn9D+o^:;\u0019l\u000e[3!\u0006{\"V:%\u0019p\u00132j.\u0015s\u001f\u000fmz\u0019{o\u000b>\"\u0019+\u0014PizO\u0016";
      w[32] = "gMd5\u0003\u001d*_>4yG1L_:\u001d[:007\u0006L&S;k\u0019FW";
      w[33] = "W\u0006<\u0007It\r\u0006>\b7t\u0005UG\u0007LsQ\u0003,^Z'\u00039zWVx\u0019\u0004}\u0003Zpi\u0006!\u0003Ny\r[&TQ\u001d";
      w[34] = "\u000f[~\u0003|B^\t)QM\u0018R!uT+\u0010Yj._(FI\fx\u0005uO4Q$VsN\t\u0000v\u0001!\u007f";
      w[35] = "<}\"lA5,(\"][a/yv9A~8U{0Ea3d\u001fdIn8%d?\u001e6n\u0018\"3Ai%%%gMaU";
      w[36] = "i\u000fu\f\u0014\u001exXw\u0014\u007f\u001dkNF\u0011\u0012\u0017kTw9\u001e\t~Vb\u00049\u001bc_\u000bL\u0016\u0010k\u000fp\u0017AH=25\u000e\u0011J<Yl\u0018E\u0018\u0006";
      w[37] = "qR\u0016^Mot\u001a\u0013N&Ϡ\u001aN\u0017S\u001ctf[\u001dXE";
      w[38] = "G\u0007\u0010\u001fOuBO\u0015\u000f$ʔ,L\u0002\u0014I#W\u0017UL\u001f\u001e\u001d\u0011\u0014\u001cU}\u0016M\u000b\u0016$";
      w[39] = "\u007f\u007f\n\u0003\u0019ux8\u001aV'{$k\u000e_p,}>P\f',,d\u0007\u000e\\w{<Q";
      w[40] = "~X\u001eZn#$X\u001cU\u0010#,\u000b=\u001ew2-\u001d\u0019\u0015\u0010t;\t]^{--]\u000fd/p+V\u0007\u0015j8}\u000ee[vp9\u0003\u0001\u0006q'&g";
      w[41] = "S=i\u0000W\u0002T2(G,\u0019Pi0S@(]p1YWc\u0002kmCH\u0007_l:\\,";
      w[42] = "iMv41oy\u0018v\u0005ҺV9A)hm-b\u0016q>PopW';(.\u007f\u0019%\u0005";
      w[43] = "\u001f\u001fuH\u0001p\u000fJuyѥI\u001c\u001cw\u001e\u00103\u000e\u0000\"F";
      w[44] = "?\u000bv\u0007 g8_z\u000fP5o\u0019^\u0019\u0011<~e&\u0006/0s\u0006-Z0:\u0002";
      w[45] = "c7\u001c%`\u000bsb\u001c\u0014ı23;Cy<Ihl\u001b/\u0001\u0003n-Keb\b22A\u0014";
      w[46] = "+84\u0018>q.p1\bUՕ@t4\u001fm +-\"K?\u001a";
      w[47] = "[oH)Od\\<\u001d\u007f012=Y\u007f\b'YdO+Z\u001d\fxL)\nvUn\u0018{0";
      w[48] = "V\u007f\u000e\u00061:F*\u000e7?nCWWZ5nYfzK,y^pNK=x?#ZU=>Dx\r\rk\u0003\u0003x^P2xB$OWP";
      w[49] = "_\u0015z@9T\u0005\u0015xOGR\fV\u0001@<SY\u0010j\u0019*\u0007\u000b*<\u0010&X\u0011\u0017;D*Pa";
      w[50] = ":Z7:}vwHm;\u00071mg?,\\1pF43\u0007|nX8-dw2G2\\96d\u001fh7` 0MR";
      w[51] = "w\u0018oSy7\u007fO~P\u0002g\u001eKf@:qu\u0012p\u0014hK \u000es\u00168 y\u0018'D\u0002";
      w[52] = "\u0012i$>|\u001aHi&1\u0002\u0013E-_>y\u001d\u0014l4goIFVfp}\u001f\u0012.'\u007f3\u001d,";
      w[53] = "F*'X\u0012\u0006V+\u007f\u001c/ά*8;EPYH(:\u001d\u0014";
      w[54] = "at^\b?[t~UQOFtGQN.Yb\u000e\u0003B0K1vBM~I\u000f";
      w[55] = "\u000fd\u0000\u007f.w\u001dxU'^u\u0018~?t'i\\~Qq<\u007f\u000b\u0002Sa:4\u0019lVz,cenF|gq\u000bk]j0\r";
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
               var12 = n(1395277897717419L, 0L);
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
               var23 = n(1395277897717419L, 0L);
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
               var23 = n(1395277897717419L, 0L);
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
         if (var8 != 'Q' && var8 != 218 && var8 != 'B' && var8 != 224) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 250) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'Q') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 218) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'B') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_2568C5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
