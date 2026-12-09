package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2248;
import net.minecraft.class_5250;
import org.rusherhack.client.api.utils.registry.BlockRegistry;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public class BlockListSetting extends ListSetting<class_2248> {
   private static final long a = C_D10D50.a(4107062171325535174L, 5831970735057173038L, MethodHandles.lookup().lookupClass()).a(203743470239871L);
   private static final String[] k;
   private static final String[] l;
   private static final Map m = new HashMap(13);
   private static final Object[] q = new Object[41];
   private static final String[] v = new String[41];

   public class_2248 parseElement(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/BlockListSetting.a J
      // 03: ldc2_w 95044068210127
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -7449969507477645289
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w -7449012388387618365
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: checkcast java/lang/String
      // 21: invokestatic org/rusherhack/client/api/utils/registry/BlockRegistry.getBlocks (Ljava/lang/String;)[Lnet/minecraft/class_2248;
      // 24: dup
      // 25: astore 0
      // 26: aload 4
      // 28: ifnull 4f
      // 2b: arraylength
      // 2c: ifne 4e
      // 2f: goto 3f
      // 32: ldc2_w -7449922621928330436
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/api/setting/BlockListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: aconst_null
      // 40: areturn
      // 41: ldc2_w -7449922621928330436
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/api/setting/BlockListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 0
      // 4f: bipush 3
      // 50: bipush 4
      // 51: iand
      // 52: bipush 1
      // 53: dup
      // 54: pop2
      // 55: aaload
      // 56: areturn
   }

   public String[] getElementAttributes(class_2248 var1) {
      long var2 = a ^ 82394014047292L;
      class_2248 var5 = var1;

      try {
         if (var5 == null) {
            int var11 = 3 & 5;
            String[] var8 = new String[3 & 5];
            int var12 = 1;
            var12 = 3 & 4;
            boolean var14 = true;
            short var10003 = 8787;
            long var15 = 119382032957918221L ^ var2;
            long var16 = -5662101671907955387L;
            var8[var12] = "Block";
            return var8;
         }
      } catch (class_151 var4) {
         long var10001 = -5661145376400571697L;
         throw c(var4);
      }

      int var10002 = 1;
      String[] var7 = new String[1];
      var10002 = (boolean)1;
      var10002 = 3 >> 2;
      boolean var10004 = true;
      long var10005 = -5665048282334419014L;
      var7[var10002] = this.getElementDisplayName(var1);
      return var7;
   }

   @Override
   public AbstractCommand createListCommand(AbstractCommand var1) {
      long var2 = a ^ 105421249874516L;
      short var10004 = 24809;
      long var10005 = 2253889010471131351L ^ var2;
      var10005 = 7423121350112394029L;
      String var6 = "$@;]";
      short var8 = 32419;
      long var10006 = 2672610845989324440L ^ var2;
      var10006 = 7424493192947582680L;
      return new BlockListSetting$3(this, var1, var6, "List the blocks in the list");
   }

   @Override
   public AbstractCommand createRemoveCommand(AbstractCommand var1) {
      long var2 = a ^ 122438236842042L;
      long var9 = -4221740791527324190L;
      ColorSetting.ʚ();
      short var10005 = 10037;
      long var10006 = 1923815772745481570L ^ var2;
      var10006 = -4222360483131693898L;
      String var16 = "remove";
      short var21 = 31015;
      long var10007 = 196738839326221174L ^ var2;
      var10007 = -4221551582607926973L;
      BlockListSetting$2 var7;
      BlockListSetting$2 var10001 = var7 = new BlockListSetting$2(this, var1, var16, "Removes a block from the list");
      int var10004 = 1;
      String[] var10002 = new String[3];
      var10004 = (boolean)1;
      var10004 = 3 >> 2;
      boolean var22 = true;
      var10005 = 15779;
      var10006 = 3377886695410182138L ^ var2;
      var10006 = -4222360483131693898L;
      var10002[var10004] = "rm";
      var10004 = 3 >> 1;
      int var25 = 3 >> 1;
      var10005 = 25189;
      var10006 = 1504840026090305587L ^ var2;
      var10006 = -4221551582607926973L;
      var10002[var10004] = ",L$L<L";
      boolean var28 = true;
      var10005 = 18583;
      var10006 = 756843770980586181L ^ var2;
      var10006 = -4222360483131693898L;
      var10002[2] = "delete";
      g<"G">(var10001, var10002, -4221950773996202815L, var2);

      try {
         long var11 = -4221852173930782241L;
         if (!Setting.ϓ()) {
            long var12 = -4221996040688871739L;
            ColorSetting.ԡ("cN7QMb");
         }

         return var7;
      } catch (class_151 var5) {
         long var10 = -4221640922592315703L;
         throw c(var5);
      }
   }

   @Override
   public Collection<class_2248> getPossibleElements() {
      long var1 = a ^ 126297036973912L;
      long var10000 = -8501309991365753685L;
      long var10001 = -8499651308249263490L;
      return BlockRegistry.BLOCKS.values();
   }

   public String getElementDisplayName(class_2248 var1) {
      long var2 = a ^ 55674269468707L;
      long var10001 = -1913626226593729553L;
      class_5250 var10000 = var1.method_9518();
      var10001 = -1909756142677379310L;
      return var10000.getString();
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      return super.createCommand(var1);
   }

   public BlockListSetting(String var1, String var2, class_2248... var3) {
      super(var1, var2, new HashSet<>(List.of(var3)));
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      long var2 = a ^ 94778202806712L;
      short var10004 = 23944;
      long var10005 = 7144942134651008601L ^ var2;
      var10005 = -5411900776185817804L;
      String var6 = "add";
      short var8 = 25126;
      long var10006 = 306046739987630576L ^ var2;
      var10006 = -5411021781275514687L;
      return new BlockListSetting$1(this, var1, var6, "Adds a block to the list");
   }

   public class_2248 deserializeElement(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/BlockListSetting.a J
      // 03: ldc2_w 104756753695156
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7847360739155537004
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/api/setting/ColorSetting.ʚ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: astore 5
      // 16: aload 1
      // 17: aload 4
      // 19: ifnull 43
      // 1c: instanceof com/google/gson/JsonPrimitive
      // 1f: ifeq 54
      // 22: goto 32
      // 25: ldc2_w 7847390338383306567
      // 28: lload 2
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast net/minecraft/class_151
      // 2e: invokestatic org/rusherhack/client/api/setting/BlockListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31: athrow
      // 32: aload 1
      // 33: goto 43
      // 36: ldc2_w 7847390338383306567
      // 39: lload 2
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast net/minecraft/class_151
      // 3f: invokestatic org/rusherhack/client/api/setting/BlockListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42: athrow
      // 43: checkcast com/google/gson/JsonPrimitive
      // 46: dup
      // 47: astore 0
      // 48: ldc2_w 7848037939632352556
      // 4b: lload 2
      // 4c: pop2
      // 4d: pop2
      // 4e: invokevirtual com/google/gson/JsonPrimitive.isString ()Z
      // 51: ifne 63
      // 54: aconst_null
      // 55: areturn
      // 56: ldc2_w 7847390338383306567
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/client/api/setting/BlockListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: aload 5
      // 65: aload 0
      // 66: ldc2_w 7847787836310665595
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: invokevirtual com/google/gson/JsonPrimitive.getAsString ()Ljava/lang/String;
      // 6f: ldc2_w 7847572431412157722
      // 72: lload 2
      // 73: pop2
      // 74: pop2
      // 75: checkcast java/lang/String
      // 78: invokevirtual org/rusherhack/client/api/setting/BlockListSetting.parseElement (Ljava/lang/String;)Lnet/minecraft/class_2248;
      // 7b: areturn
   }

   public BlockListSetting(String var1, class_2248... var2) {
      super(var1, "", new HashSet<>(List.of(var2)));
   }

   public JsonElement serializeElement(class_2248 var1) {
      long var2 = a ^ 12084746602368L;
      long var10003 = -6137357552239729773L;
      return new JsonPrimitive(BlockRegistry.getID(var1));
   }

   public BlockListSetting(String var1, String var2, boolean var3, class_2248... var4) {
      super(var1, var2, var3, new HashSet<>(List.of(var4)));
   }

   static {
      c();
      long var0 = a ^ 70779643017628L;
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
      String var6 = "¬¯ÿÍÌðJø\u00ad\u008c±°\u0014,\u0092ö0a\f0jòHd~;\u0099X\u0000ßI§oÖûE¥Â\"cÐüO\u0011\u008c>-\u0007ªÃ©s\u0084zÏ\u0012^äï\u0001îi0ÁO\u0010\u0097\u009d\u00122\rj¡\u0001\u0097Æ\u0099d\u0089 k£\u0010Vu^G\u008fÛ¿d\u0091\rö\u0003R°OÊ8Ù\u008eÑïÛ\u009a/½@Bâ_\u00175p¿²ÿoD\u0085\u0094\u0012º£=gö\u0002ïs\u009c´&/\u0010\u001d\u0018º\u0003^®\u0001Cò\u0006Gí{z\\ÎB\u0006ìl8Ü\u0087Eæó×\u0083\u0099¬Am{\u0015KLõ2\u00adtñ\u008cvvNß¿\u0005'h#~fäåà\u0091\u0015)\fR\u0010W\b°æfe¿-D¾\u0001óëé}\u0010ù\u0088ì\u0091\u0090k\u0014)ùÕ;ä$²\u0088\"\u0010Í³Àïïè\u0007y\u001c\u009aç/ÇÄ(_";
      int var8 = "¬¯ÿÍÌðJø\u00ad\u008c±°\u0014,\u0092ö0a\f0jòHd~;\u0099X\u0000ßI§oÖûE¥Â\"cÐüO\u0011\u008c>-\u0007ªÃ©s\u0084zÏ\u0012^äï\u0001îi0ÁO\u0010\u0097\u009d\u00122\rj¡\u0001\u0097Æ\u0099d\u0089 k£\u0010Vu^G\u008fÛ¿d\u0091\rö\u0003R°OÊ8Ù\u008eÑïÛ\u009a/½@Bâ_\u00175p¿²ÿoD\u0085\u0094\u0012º£=gö\u0002ïs\u009c´&/\u0010\u001d\u0018º\u0003^®\u0001Cò\u0006Gí{z\\ÎB\u0006ìl8Ü\u0087Eæó×\u0083\u0099¬Am{\u0015KLõ2\u00adtñ\u008cvvNß¿\u0005'h#~fäåà\u0091\u0015)\fR\u0010W\b°æfe¿-D¾\u0001óëé}\u0010ù\u0088ì\u0091\u0090k\u0014)ùÕ;ä$²\u0088\"\u0010Í³Àïïè\u0007y\u001c\u009aç/ÇÄ(_"
         .length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var6.substring(++var12, var12 + var5);
         byte var10001 = -1;

         while (true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = c(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     k = var9;
                     l = new String[10];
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

                  var6 = "¹~d\u0094k{!o Æ\r0¶)R¾\u0010\u008aësú\u0000Wðq,x\u001eaÁ\u0006¡Z";
                  var8 = "¹~d\u0094k{!o Æ\r0¶)R¾\u0010\u008aësú\u0000Wðq,x\u001eaÁ\u0006¡Z".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static class_151 c(class_151 var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24383;
      if (l[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])m.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = k[var5].getBytes("ISO-8859-1");
         l[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return l[var5];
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
         throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (v[var4] != null) {
         return var4;
      } else {
         Object var5 = q[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 8;
               case 1 -> 36;
               case 2 -> 44;
               case 3 -> 30;
               case 4 -> 29;
               case 5 -> 10;
               case 6 -> 41;
               case 7 -> 55;
               case 8 -> 15;
               case 9 -> 39;
               case 10 -> 2;
               case 11 -> 11;
               case 12 -> 47;
               case 13 -> 9;
               case 14 -> 12;
               case 15 -> 18;
               case 16 -> 32;
               case 17 -> 1;
               case 18 -> 22;
               case 19 -> 16;
               case 20 -> 27;
               case 21 -> 48;
               case 22 -> 3;
               case 23 -> 43;
               case 24 -> 37;
               case 25 -> 4;
               case 26 -> 40;
               case 27 -> 57;
               case 28 -> 58;
               case 29 -> 54;
               case 30 -> 61;
               case 31 -> 53;
               case 32 -> 28;
               case 33 -> 62;
               case 34 -> 19;
               case 35 -> 13;
               case 36 -> 51;
               case 37 -> 17;
               case 38 -> 31;
               case 39 -> 6;
               case 40 -> 38;
               case 41 -> 45;
               case 42 -> 60;
               case 43 -> 56;
               case 44 -> 46;
               case 45 -> 35;
               case 46 -> 49;
               case 47 -> 42;
               case 48 -> 23;
               case 49 -> 33;
               case 50 -> 24;
               case 51 -> 7;
               case 52 -> 59;
               case 53 -> 20;
               case 54 -> 25;
               case 55 -> 26;
               case 56 -> 21;
               case 57 -> 63;
               case 58 -> 52;
               case 59 -> 34;
               case 60 -> 50;
               case 61 -> 14;
               case 62 -> 5;
               default -> 0;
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

            v[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      q[0] = "g{x#&\u0002{az\u007f<\u0016kb1n;\u0005m'jy=\u001b{'Ol=\u0005";
      q[1] = "l$\r\u0006A\u0003g+\u001cI<\u001bt,\u0015\u0000";
      q[2] = ";[\u000fm8.'A\r1\":7BF &21G\u001cm++=\u0007\u001d*d,=G\f,=u\u0003@\u0006'%,\u0002@\r4\u0002::M\u0004&8\u00195Z\r";
      q[3] = "TD\u0011\u0011c^H^\u0013MyJX]X\\}B^X\u0002\u0011p[R\u0018\u0003KxGH\u0018\u0004ZvBHB\u0004F?iWY\u0015TCN\\_\u0005KcR";
      q[4] = "\u00132\u000b~>\u0010%\u0017\u000b~)L)\u0018\u00115)R)\r\u0016Dx\f|F^";
      q[5] = "\u0001xC\u000b\u001er\u001dbAW\u0004f\ra\nF\u0000n\u000bdP\u000b\rw\u0007$W@\u0018s\u0007dC\u000b/h\u0002eVv\ts\u001acJB";
      q[6] = "\bW~SA\u0007\u0014M|\u000f[\u0013\u0004N7\u001e_\u001b\u0002KmSR\u0002\u000e\u000bj\u0018G\u0006\u000eK~Sq\u001e\bFr1Z\u0001\u0013v|\tG\u001b\tB";
      q[7] = "}\\vr+C}\\a.'Lg\u0017a0'Y`f3iw";
      q[8] = void.class;
      v[8] = "java/lang/Void";
      q[9] = "}t!Z)\u001aan#\u00063\u000eqmh\u00174\u001dw(5\u0011/\u001b{h!Z\b\nfr/\u001a<";
      q[10] = boolean.class;
      v[10] = "java/lang/Boolean";
      q[11] = "C$Da\n\u0002_>F=\u0010\u0016O=\r,\u0017\u0005Ix@ \u0015\u001aM8Ga9\u0015_\"Q.\u001b\u0003o9N\"\u0019\u0019H";
      q[12] = "I'b\u0011\u001dQ<\u0007i\u001e\f\u001eA\u001fz\u0019\u0005W)";
      q[13] = "\u0006bUIZ\u0011\njT\u0002\u0013\u0019\u0016bVIw\r\nch\u0015T\u0013\fyQ\u0011X";
      q[14] = "kr\ni\u000e!kr\u001d5\u0002.q9\u001d+\u0002;vHLuWp";
      q[15] = "\u0007es:&\u000f\u000bmrqo\u0007\u0017ep:\u000b\u0013\u000bd[x$\r\u0001dj";
      q[16] = "2\u0013~8vp,\u001bdw\u0015d(";
      q[17] = "\"\u0000\u0017Nup<\b\r\u0001\u0018j$\r\u0004L/l'\u000f";
      q[18] = "SC\u001dd\u00067SC\n8\n8I\b\n&\n-Ny\\x^n";
      q[19] = "y\u001fC\tcK\f?H\u0006r\u0004q'[\u0001{M\u0019";
      q[20] = "[\u0017tJ\u001fbP\u0018e\u0005~l[\u0013a_";
      q[21] = ")Kn\f\u0010nqA*3\u0006\u001ep\u001c/KW 9\u0016,A*'r\u001clN\u0014nx\u001ff3";
      q[22] = "f-m\ncR x}Q\fL14Y\fkH?3\u0013Q7\u0018$5-\u0018=\u001b.H(\u0007=\u0012e-a\u0002`H\\";
      q[23] = "\"b\u0013\u0007\u000bYz;\u0013\u001fjBsz\u0002\u001c\u000eXlm.\u0011\u0007\\sf\u001fu\u0003U 1\u001f\u0017\t\\fmc\u001c\u001a\u0005a1\u0012\u000b\u0012_ \u0000";
      q[24] = "(\u000e9(9np\u001c5)Bˌ\u0013U|b:#-\u001cva0^";
      q[25] = "h\u0014sC\u001eU;\b8O~Ok\ntP\u00051iStT\fZ2\u0007q\u0003~";
      q[26] = "KX\n k9\r\r\u001a{\u0004'\u001cA5\u000e\u0004!\u001d\u0003E>f+\u0014E\u0019B=sJE\t|tyIOt";
      q[27] = "5.,\u00140pmw,\fQ{\tp#\u001ah)v79\u000fj\u001053 _hor)5]Q";
      q[28] = "V\u0019/\u0010m\u0019\u000e\u000b#\u0011\u0016ԀmBjZnTS\u000b`Yd)P\u00038Y{HR\u00058\u001c\u0016";
      q[29] = "\u0013\u001b/=\u00075\u0019\u0012ia{2\u0017\u000bqk\u0017\u0000KJ(<{<\u0005\u001dznC/\u0015\u0015o\f";
      q[30] = "^\"f.^d\u001cd1'.Ϟ`b}\u007fJy\u0001#}&Q\u0005";
      q[31] = ",[\\`jyxDV:\u0001u\u007fN~8`uhOL\\mduXF.g%hY7ayu+OVc\u007fun\"";
      q[32] = ";yW|\u0013\u0004},G'|?E[b]'ukfS`\u001c\u00118z\u0018l";
      q[33] = "(A\u0003WvK.\u001b\u0014M\u0013\u0015\u0011\u001f^\u0007kD/VT\u0004a9(\u001d^Dn\u0007a\u0017]N\u0013";
      q[34] = "{Ti\b\"G{W\u007f\u0007^I1m~\u0002?N%6<\neL6W}\n<WJ";
      q[35] = "-?\te\u001bpuf\t}z\u007f|!4s\u0017u|;\u0005[\u001bki9\u0010f<yt0y~\u0016. !\u001bt\u001fh|]@,Ahlc\t&Bb\u0011";
      q[36] = "\u0007O^K\u001f\u0005\u0014_V^}R\u0001Lo\\\u0007\\\n_4\u0019F\u0006\u0014M\nPL\u0005\u001e0";
      q[37] = ",_\u001d\u007fQ8t\u0006\u001dg0 yG\u0016`}<}X\u0000kLX)\u0006VuMf`\fU\u007f01|\u0003\\qR;uE\u0000\r";
      q[38] = "y1;3{\u0019y2-<\u0007\u0019%/\u00198\\\n226,\u0007Osh(>9\u0006yk\"C";
      q[39] = "ppF\u0002RR()F\u001a3]!n{\u0014^W!tJ9ON6s\\\rO_7\u0012_\u001c\r\u00030pU\u0015K_L~N\u0016IC>t\u000f\u000bH2";
      q[40] = "{'tv4%#~tnU)*>i~4,#$vi\u0018!* ib)E.58{d49=b:U,+{5x7&\"=i\u0004";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = q[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(v[var4]);
            q[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field e(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field f(Class var0, String var1, Class var2) {
      Field var3 = e(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = f(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field k(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               q[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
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
               var12 = j(1436863952137527L, 0L);
            }
         }
      }
   }

   private static Method e(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method f(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = e(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = f(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method l(long var0, long var2) {
      int var4 = i(var0, var2);
      Object var5 = q[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = v[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = j(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = e(var23, var10, var15, var13, var14);
            if (var26 != null) {
               q[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(1436863952137527L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = f(var27[var18], var10, var15, var13, var14);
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
               var23 = j(1436863952137527L, 0L);
            }
         }
      }
   }

   private static MethodHandle c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 'a' && var8 != 224 && var8 != 201 && var8 != 216) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'G') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 213) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'a') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 224) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 201) {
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

   private static Object c(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = c(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/api/setting/BlockListSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
