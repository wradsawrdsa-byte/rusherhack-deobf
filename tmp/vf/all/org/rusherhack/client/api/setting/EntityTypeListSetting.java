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
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.rusherhack.client.api.utils.registry.EntityTypeRegistry;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public class EntityTypeListSetting extends ListSetting<class_1299<?>> {
   private static final long a = C_D10D50.a(-5584787008216913159L, 4715938459021837669L, MethodHandles.lookup().lookupClass()).a(139796958470010L);
   private static final String[] k;
   private static final String[] l;
   private static final Map m = new HashMap(13);
   private static final Object[] q = new Object[40];
   private static final String[] v = new String[40];

   public EntityTypeListSetting(String var1, String var2, class_1299<?>... var3) {
      super(var1, var2, new HashSet<>(List.of(var3)));
   }

   @Override
   public Collection<class_1299<?>> getPossibleElements() {
      long var1 = a ^ 140231820115010L;
      long var10000 = -8499675986671785080L;
      long var10001 = -8500369182760759357L;
      return EntityTypeRegistry.ENTITY_TYPES.values();
   }

   public String[] getElementAttributes(class_1299<?> var1) {
      long var2 = a ^ 27576467958294L;
      class_1299 var5 = var1;

      try {
         if (var5 == null) {
            int var11 = 3 & 5;
            String[] var8 = new String[3 & 5];
            int var12 = 1;
            var12 = 2 & 5;
            boolean var14 = true;
            short var10003 = 12029;
            long var15 = 8383004203195363287L ^ var2;
            long var16 = -2571126655065168607L;
            var8[var12] = "Entity Type";
            return var8;
         }
      } catch (class_151 var4) {
         long var10001 = -2567470116997570446L;
         throw c(var4);
      }

      int var10002 = 1;
      String[] var7 = new String[1];
      var10002 = (boolean)1;
      var10002 = 3 >> 2;
      boolean var10004 = true;
      long var10005 = -2571036250268035082L;
      var7[var10002] = this.getElementDisplayName(var1);
      return var7;
   }

   public String getElementDisplayName(class_1299<?> var1) {
      long var2 = a ^ 69084388738112L;
      long var10001 = 3605136521004353421L;
      String var10000 = var1.method_5882();
      var10001 = 3604828751684691212L;
      class_5250 var4 = class_2561.method_43471(var10000);
      var10001 = 3605363992932398465L;
      return var4.getString();
   }

   public EntityTypeListSetting(String var1, class_1299<?>... var2) {
      super(var1, "", new HashSet<>(List.of(var2)));
   }

   public JsonElement serializeElement(class_1299<?> var1) {
      long var2 = a ^ 92564600826471L;
      long var10003 = -2584559614765624977L;
      return new JsonPrimitive(EntityTypeRegistry.getID(var1));
   }

   public class_1299<?> parseElement(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/EntityTypeListSetting.a J
      // 03: ldc2_w 139609739936131
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -5203256160294298318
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
      // 18: ldc2_w -5203616782242624033
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: checkcast java/lang/String
      // 21: invokestatic org/rusherhack/client/api/utils/registry/EntityTypeRegistry.getEntityTypes (Ljava/lang/String;)[Lnet/minecraft/class_1299;
      // 24: dup
      // 25: astore 0
      // 26: aload 4
      // 28: ifnull 4f
      // 2b: arraylength
      // 2c: ifne 4e
      // 2f: goto 3f
      // 32: ldc2_w -5202813818538128409
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: checkcast net/minecraft/class_151
      // 3b: invokestatic org/rusherhack/client/api/setting/EntityTypeListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 3e: athrow
      // 3f: aconst_null
      // 40: areturn
      // 41: ldc2_w -5202813818538128409
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: checkcast net/minecraft/class_151
      // 4a: invokestatic org/rusherhack/client/api/setting/EntityTypeListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4d: athrow
      // 4e: aload 0
      // 4f: bipush 2
      // 50: bipush 5
      // 51: iand
      // 52: bipush 1
      // 53: dup
      // 54: pop2
      // 55: aaload
      // 56: areturn
   }

   public class_1299<?> deserializeElement(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/api/setting/EntityTypeListSetting.a J
      // 03: ldc2_w 132427691563545
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -1418540839415789912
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
      // 25: ldc2_w -1418102897878642563
      // 28: lload 2
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast net/minecraft/class_151
      // 2e: invokestatic org/rusherhack/client/api/setting/EntityTypeListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31: athrow
      // 32: aload 1
      // 33: goto 43
      // 36: ldc2_w -1418102897878642563
      // 39: lload 2
      // 3a: pop2
      // 3b: pop2
      // 3c: checkcast net/minecraft/class_151
      // 3f: invokestatic org/rusherhack/client/api/setting/EntityTypeListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 42: athrow
      // 43: checkcast com/google/gson/JsonPrimitive
      // 46: dup
      // 47: astore 0
      // 48: ldc2_w -1418351698678678071
      // 4b: lload 2
      // 4c: pop2
      // 4d: pop2
      // 4e: invokevirtual com/google/gson/JsonPrimitive.isString ()Z
      // 51: ifne 63
      // 54: aconst_null
      // 55: areturn
      // 56: ldc2_w -1418102897878642563
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/client/api/setting/EntityTypeListSetting.c (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: aload 5
      // 65: aload 0
      // 66: ldc2_w -1414648684286644352
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: invokevirtual com/google/gson/JsonPrimitive.getAsString ()Ljava/lang/String;
      // 6f: ldc2_w -1414382670903756731
      // 72: lload 2
      // 73: pop2
      // 74: pop2
      // 75: checkcast java/lang/String
      // 78: invokevirtual org/rusherhack/client/api/setting/EntityTypeListSetting.parseElement (Ljava/lang/String;)Lnet/minecraft/class_1299;
      // 7b: areturn
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      return super.createCommand(var1);
   }

   @Override
   public AbstractCommand createRemoveCommand(AbstractCommand var1) {
      long var2 = a ^ 107807140066080L;
      short var10004 = 10377;
      long var10005 = 3354053814528405651L ^ var2;
      var10005 = -4222568919358871990L;
      String var11 = "vbihrb";
      short var16 = 25145;
      long var10006 = 4737214404087560743L ^ var2;
      var10006 = -4222125794872820713L;
      EntityTypeListSetting$2 var5;
      EntityTypeListSetting$2 var7 = var5 = new EntityTypeListSetting$2(this, var1, var11, "Removes an entity type from the list");
      int var10003 = 1;
      String[] var10001 = new String[3];
      var10003 = (boolean)1;
      var10003 = 3 ^ 3;
      boolean var17 = true;
      var10004 = 2637;
      var10005 = 5098863098736071254L ^ var2;
      var10005 = -4222568919358871990L;
      var10001[var10003] = "vj";
      var10003 = 4 ^ 5;
      int var20 = 4 ^ 5;
      var10004 = 21605;
      var10005 = 6984496357057563773L ^ var2;
      var10005 = -4222125794872820713L;
      var10001[var10003] = "delete";
      boolean var23 = true;
      var10004 = 31508;
      var10005 = 4479760800547644173L ^ var2;
      var10005 = -4222568919358871990L;
      var10001[2] = "cak";
      g<"ô">(var7, var10001, -4221689383956578053L, var2);
      return var5;
   }

   @Override
   public AbstractCommand createListCommand(AbstractCommand var1) {
      long var2 = a ^ 90945361154382L;
      short var10004 = 15749;
      long var10005 = 1464776004759767028L ^ var2;
      var10005 = 7424692301612244601L;
      String var6 = "list";
      short var8 = 4200;
      long var10006 = 8314757768863246865L ^ var2;
      var10006 = 7424284362087711780L;
      return new EntityTypeListSetting$3(this, var1, var6, "Kmtp'poa'aipnp~$s}wat$nj'poa'hnws");
   }

   public EntityTypeListSetting(String var1, String var2, boolean var3, class_1299<?>... var4) {
      super(var1, var2, var3, new HashSet<>(List.of(var4)));
   }

   @Override
   public AbstractCommand createAddCommand(AbstractCommand var1) {
      long var2 = a ^ 100488624784034L;
      short var10004 = 31854;
      long var10005 = 8311841037978850801L ^ var2;
      var10005 = -5412110036308387896L;
      String var6 = "f`c";
      short var8 = 9236;
      long var10006 = 4815644332475026816L ^ var2;
      var10006 = -5411699897724957291L;
      return new EntityTypeListSetting$1(this, var1, var6, "Adds an entity type to the list");
   }

   static {
      c();
      long var0 = a ^ 61484033386921L;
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
      String var6 = "\u009e\u008cSÔ¯6V¦Öq\u0005í×<-^\u0085ì®]\u0095I\t¥@'J\u0002+3\u0092Ö\u0006æ(Õ\u008aêm\u0097a'$§ìÒ\u000f¹x\u0018\u0085\u0090q8c\u0081³\u009aj9ì\u0012ô\u0019ã·JP*yt\u007fhWÌ\u001a\u0083î(\\ 0É\u008f\u0098XÉÀÌ\u0010§d¦xÖw¢\"\u0005Ôk{Gêµx Ü]°FZÜ¦9'M»YI[\u0087ûix°\\FÉ|\u001cºzÑ6ª(ö\u0098\u00108¦\u001bfû7º\u008b\r\u0087¼Þ\u0094Ê0~\u0010+\u0000\u007f%@koë+(j¨·6Þ®\u0010láV¬n\t®¦ð|5 m\u009cð\f\u0010ö°\\ÛQ^Å\u0089áÑ·Å!\u0097ª\u007f";
      int var8 = "\u009e\u008cSÔ¯6V¦Öq\u0005í×<-^\u0085ì®]\u0095I\t¥@'J\u0002+3\u0092Ö\u0006æ(Õ\u008aêm\u0097a'$§ìÒ\u000f¹x\u0018\u0085\u0090q8c\u0081³\u009aj9ì\u0012ô\u0019ã·JP*yt\u007fhWÌ\u001a\u0083î(\\ 0É\u008f\u0098XÉÀÌ\u0010§d¦xÖw¢\"\u0005Ôk{Gêµx Ü]°FZÜ¦9'M»YI[\u0087ûix°\\FÉ|\u001cºzÑ6ª(ö\u0098\u00108¦\u001bfû7º\u008b\r\u0087¼Þ\u0094Ê0~\u0010+\u0000\u007f%@koë+(j¨·6Þ®\u0010láV¬n\t®¦ð|5 m\u009cð\f\u0010ö°\\ÛQ^Å\u0089áÑ·Å!\u0097ª\u007f"
         .length();
      char var5 = 24;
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

                  var6 = "ü.\u0015¥Ý\u001f\u0089¹\u0082 â\u001c¿\u0001\u0084syF\u0080 \u000eõ\u0014~#h\u0099Ø\u0014e½°ê¬P?³y\r¯°Þ8Çõ\u008eÓ3%\u0010\u000eú.\u0005\u0087kbè\u001e¢É\u009f\u0092I0?£\u008cáúu¸¤L)þ\u0002o#\\\b¡VÁf\u0097¸¯*nàf\u007f¢ `\u0089FÃAp0n½\u0010b'³ÎÓ\r§õ";
                  var8 = "ü.\u0015¥Ý\u001f\u0089¹\u0082 â\u001c¿\u0001\u0084syF\u0080 \u000eõ\u0014~#h\u0099Ø\u0014e½°ê¬P?³y\r¯°Þ8Çõ\u008eÓ3%\u0010\u000eú.\u0005\u0087kbè\u001e¢É\u009f\u0092I0?£\u008cáúu¸¤L)þ\u0002o#\\\b¡VÁf\u0097¸¯*nàf\u007f¢ `\u0089FÃAp0n½\u0010b'³ÎÓ\r§õ"
                     .length();
                  var5 = '@';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7536;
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
            throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting", var10);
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
         throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 0;
               case 1 -> 28;
               case 2 -> 13;
               case 3 -> 3;
               case 4 -> 8;
               case 5 -> 29;
               case 6 -> 59;
               case 7 -> 57;
               case 8 -> 44;
               case 9 -> 18;
               case 10 -> 49;
               case 11 -> 35;
               case 12 -> 51;
               case 13 -> 30;
               case 14 -> 48;
               case 15 -> 25;
               case 16 -> 62;
               case 17 -> 37;
               case 18 -> 10;
               case 19 -> 19;
               case 20 -> 11;
               case 21 -> 16;
               case 22 -> 40;
               case 23 -> 42;
               case 24 -> 43;
               case 25 -> 36;
               case 26 -> 54;
               case 27 -> 20;
               case 28 -> 34;
               case 29 -> 26;
               case 30 -> 56;
               case 31 -> 33;
               case 32 -> 27;
               case 33 -> 21;
               case 34 -> 58;
               case 35 -> 24;
               case 36 -> 14;
               case 37 -> 4;
               case 38 -> 38;
               case 39 -> 52;
               case 40 -> 32;
               case 41 -> 5;
               case 42 -> 6;
               case 43 -> 46;
               case 44 -> 53;
               case 45 -> 47;
               case 46 -> 31;
               case 47 -> 45;
               case 48 -> 1;
               case 49 -> 41;
               case 50 -> 61;
               case 51 -> 39;
               case 52 -> 22;
               case 53 -> 55;
               case 54 -> 63;
               case 55 -> 15;
               case 56 -> 2;
               case 57 -> 60;
               case 58 -> 17;
               case 59 -> 12;
               case 60 -> 9;
               case 61 -> 50;
               case 62 -> 7;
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

            v[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void c() {
      q[0] = "\u00187\u001c)\u0019D\u0006?\u0006fzP\u0002";
      q[1] = "C^XNiY]VB\u0001\u0004CESKL3EFQ";
      q[2] = "n~$\u001eGQrd&B]EbgmSYMdb7\u001eTTh\"6D\\Hr\"1URMrx1I\u001baox*DLpx|&bPCh\u007f7BL";
      q[3] = "E\u007fqexqE\u007ff9t~_4f'tkXE4y,!";
      q[4] = "\f`@J\u001e)\u0007oQ\u0005c1\u0014hXL";
      q[5] = "7$\u001eg.A\u0001\u0001\u001eg9\u001d\r\u000e\u0004,9\u0003\r\u001b\u0003]k]UQK";
      q[6] = "g\u000e.\u0018\u0001Q{\u0014,D\u001bEk\u0017gU\u001fMm\u0012=\u0018\u0012TaR:S\u0007Pa\u0012.\u00180Kd\u0013;e\u0016P|\u0015'Q";
      q[7] = "[~HsU4GdJ/O Wg\u0001>K(Qb[sF1]\"\\8S5]bHsb/@e[$s8Dic4T5gi[)N/S";
      q[8] = "(R}E*z(Rj\u0019&u2\u0019j\u0007&`5h8^v";
      q[9] = "12}QPr=:|\u001a\u0019z!2~Q}n=3U\u0013Rp73d";
      q[10] = "[X\u0003fOB[X\u0014:CMA\u0013\u0014$CXFbBz\u0017\u001b";
      q[11] = "E\u0016lb[[E\u0016{>WT_]{ WAX,*y\u0000\u0003";
      q[12] = "Vut\u001b\r(JovG\u0017<Zl=V\u0010/\\)pZ\u00120Xiw\u001b\u000f/VdvF\f4W`=v\u00100Tf}Q//VdvF\f4W`@\\\u00116";
      q[13] = "1>ZGPq-$X\u001bJe='\u0013\nNm;\"IGCt7bO\fL`;>\u0013-Pe)\u0001R\rG";
      q[14] = "X\u0006\u001c\u0013h\u001fT\u000e\u001dX!\u0017H\u0006\u001f\u0013E\u0003T\u0007!Of\u001dR\u001d\u0018Kj";
      q[15] = boolean.class;
      v[15] = "java/lang/Boolean";
      q[16] = "-7\u001fidHX\u0017\u0014fu\u0007%\u000f\u0007a|NM";
      q[17] = "\u0014\u0001]cl\u0011\b\u001b_?v\u0005\u0018\u0018\u0014.q\u0016\u001e]Y\"s\t\u001a\u001d^c_\u0006\b\u0007H,}\u00108\u001cW \u007f\n\u001f";
      q[18] = ";Ou|\u001btNo~s\n;3wmt\u0003r[";
      q[19] = void.class;
      v[19] = "java/lang/Void";
      q[20] = "]$!dKLV+0+*B] 4q";
      q[21] = "-\u007fzw\tnrf9qldys\u0006{\u0010jh~\u0017l\u0014fo\u000fqb\u0005olw-,\u00131\u00143w,\u0002n\u007fs2!\u0013\u000b";
      q[22] = "0\"\u0003\u0018PLjtZ\u0011(\t`3\u0000\u0018L\u0013\u007f$,\u0015E\u0017`/\u001dq\u0012\u00173#^\u0017\u0015\u0013f)aOC\u000bj%\u0002\u0018H\u000e6I";
      q[23] = "M\u001d\u000b\u0017\u007f!IWNe|,D[Y\u001e\u0002|JWQ\u0015k*NJKe";
      q[24] = "\u001e?!*(J\u001b9aqZˡ\"}b|>\u000bZ!,j`s";
      q[25] = "]\u0001tpT\u0016\u0002\u00187v1>\"-\u0004F`$8 \u001dWjs\tJzhL\u0017\r\u0000?";
      q[26] = "\u001d@uI\u0005\u0000G\u0016,@}QMWZD\u0010[MMki\u0001BZJ}]\u0001S[+-ECT\u001fM*A\u0016^ @eQ\u0016@\u0010\u0011/\u001d\u0018>";
      q[27] = "/!\b5zc'5\u001e#F6)686'6>7\nR--41\u000fb|gx?q>/'#(\u000bcw>7Z";
      q[28] = "\u000fXO5\u0007)\b\\\u001a?8*XA\u00118T\u0018\b\rAe8uJT\u0015'@)\u0004BK_";
      q[29] = ";:3%\u0003\u0010k<}rs\u001eq\u001c04\u0012\u0019eG%!\n\u0010h{7/\u0015\u0007\n";
      q[30] = "q<Md):+j\u0014mQoLjIj7=,i\u0011=.\u0004q1Hkhdri\u001frQ";
      q[31] = "j\u0013c&\u001b\t0\u0017c1`\u00008PG=\u001a\u000e3C\u001c{\u001f\u00061Td'Q\u0010o,";
      q[32] = "r\u0012.'7j(Dw.O8\"\u0002!4.=+\u0018>#\u00020\"\u001c!(3Tq\u00125)#7&\u00190uOn*G&q)i.\u0012,N";
      q[33] = "55`e\u001dSe3.2mSi4Vu6@~)yam\u0006{!{v\u0015Z57%\u000e";
      q[34] = ":\u0000\u0001\u0013<~m\u0004Z\bMo\nAA\u0018);r\u001d\u000f\u000ewC0\u0004W\u00155;lJAKM";
      q[35] = "!m\u0005\fe\u001b{;\\\u0005\u001dJqz*\u0001p@q`\u001b)|^db\u000e\u0014[Lykg_x\u001bv9\u0001X|N|\u0006]\u001atAd~\u0001Tb\u001f\u001c";
      q[36] = "g+d)tM=,}w\u001dPVpi y\u0004.,'6'|l5\u007f-e\u00040{is\u001d";
      q[37] = "\u0007F/4\u001ac]\u0010v=b%SW60/9WH ;\u001e]\u0000R$9\u001a%\\\u001c2gbg_\u0013'b\u0004`[F-]";
      q[38] = "2G\\\u000e\u0016Em^\u001f\bsOfK,(s\u001an\t\u0007[\u0015\u001dj\\\rdI_bS\u0015\u001c\u0015\u0011t\rm";
      q[39] = "B\u007fWcQ\b\u001a0F~-\u0017\u0010}[iA%A:\u00071\u0014rG~RjU\n\u001b0D4-MB~\\uK\u0017F~K\u000e";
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
               var12 = j(1432277884633405L, 0L);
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
               var23 = j(1432277884633405L, 0L);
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
               var23 = j(1432277884633405L, 0L);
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
         if (var8 != 208 && var8 != 216 && var8 != 225 && var8 != 193) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 244) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 202) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 208) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 216) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 225) {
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
         throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
