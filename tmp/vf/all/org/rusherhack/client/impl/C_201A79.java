package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonWriter;
import java.io.File;
import java.io.FileWriter;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.FeatureCommand;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class C_201A79 extends Command {
   private static final File ņ;
   private static final long b = C_D10D50.a(6788900324343190066L, -5643209086537726465L, MethodHandles.lookup().lookupClass()).a(232138733581564L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final Object[] h = new Object[176];
   private static final String[] i = new String[176];

   static {
      long var9 = b ^ 62016960939412L;
      d();
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[41];
      int var5 = 0;
      String var4 = "Ê\n°K@\u009aü]ã\u0014\"ûÀLa\u0092\u0010\u0012å\u008ay\u0099\u0011´\u0017+\u008aåÁZ«<\u0099\u0010c(\u001eÞ\u009eæ\u008c \u0091ÜëY\u0001Ôv$ ßõ´ºaoì6,å\u0011s:ä=\u0014ã\u0014ü\u001dï5ê\u000e\u0010.\u0004ö;\u001bu\u009a\u0010\u000f¼\u001a\u0002\u0000\u0087â\u00adÏ\"ù'\u008ez¤º\u0010·\u000fæ\u0089Îá\n\t\u0019\u0015\f\u0010\u001cWM38bg`é÷~òªH«áÐûG!>\rákA\u001d{\u001dMBOdqÏ\u001d \u009dGí]\u0000\r\tn\tþ|i\u0005@K¸º@Í½\u008co\u008b\u0012G w.Ú\u001a{Ì1@\u007fØ6øÉñ\u0013\u0019ïî\u0007\u001a,\u0010\u0081\u0007\u0084#\u0080¯\u0017R\u0081< \u009b\u0095ì%O³\u001cOhçZh¼ÀZ\u0013vñ\u009d[¬8º@C<A\u0090¶ uá\u0018u\u0007ºb\u007f¡5t\u0090Ý¼ ÁJ6cVe\u0089WÃ¯~\u0014 \u0082Ââ¢O)\u0088Ô:¿Ó\u0015jXoÁ9È5èQÖ\u009a\u001dÝ®ðsÖ\n²¥\u0010\u009axjê7\u0091Ê\u009bH\u0012à\u0011\u000ee^Ù\u0010\u008dR\u0090\u009eã\u001bý\u001fÌ%\u009e´²¬\u001eô(øm=C\u0010¡rÂ\\»yÈ\u001bØT\u0085\u008c[\u0005u§k\u0003´W\u0094\u0006\u0096mÝË\u0011½N/X'zY<\u0018@\u0093\u008e\u001b\u000b2\u0000òâ\u009f7vvÜ\u001dªªyZtð\u0016\u0011ú\u0010\u008d§\u0096\u0007\u009e\u009fìA\u009el#P;)/} !yBH\nV$\u009a¶\u0014Í2[\u0005Ñ½V¦Å¯\u0001ð\u0018Zë\u001e\"\u008d,æ\u0086\u009e É¢q¥XG¨8\u0096p\u008dº&KØl\u009dþ®Í¡å\u0013\u000fÑë\u0015ù;ao£\u0010O\u000bö\"\u0003\u0019¦Å\u009c6´\u0004\u009e\u0096®P\u0010\u0002\u00ad¿Ä\u0000ñ)\u0094(ÝC4Jù\u0018| \\T¸6§¦¼\u009e\u0080\u0006¢ÐÉþîÇÞAÄ\u008f2\u0088YíÃÆ*¶Â#·U\u0010\tO[ÐR\tâ!\u0087\u0083ó\u001ePÊõ(\u0010\u008d¢Ðf8éù/\u000fïÒhæ\u008f\u00004\u0010d\u0081y+\u0082ùe¡0\u0001VÚµèp\u0097 o\u0088ºowk0kýaÀ\u0011xîÊ\u0006$Ì*ÌwRÄ\u0010iãÖ\u0013T\"\\\u0095\u0010Äb\f²$\u001c\u001b×Te\u0018½¶,\u0006/ \u007f£#ïÜm\u0083ø\rey\u0004ü\u0087\u0082ÎPØ¸zõ·÷Kj\u0089ÌQÄGiÀ(\u0091\u0012\u008dÔÆÂ\u0092ÄÌh\u0006\u0084OøFÞ\u008bðóã\u008eùeiM\u0016\u0012ÃËØ]3\u0018àÂ&-\u0014Yþ \u008c\b\u007f¾TªÞ\u0090C°\u0099Uî\f\fj+Ï\\O?\"è\u0085p\u0083\u0007Õ\u0098Ñq¥ \u0099úc=\u009e\u0005ºb\u001e\u001bE;^üû²4b\u000b$x:±\u0007]<0\u0017¶Í\u0016\u001e\u0018^ì\u0081q\u0014ÓÖ3ÿkÄ\u0010\u0011g\u0007æ\u0002ë6Ö\u0080%q« {\u0014\u0081kUCÊQ1Ï¬eU©\u0006PëÑ»x\u000e£\u0090f\u0081\u008ccp\u0089ð\u0010Ò ~\u0089\u0007ÿKYÆqv[\tbø}\u0082ò4X*x\u00141ùQI¾ÔªV\u0095\u000f~\u0018\u008b\bÈæ±\u0010\u0012\u001d²\u0016âôÊ~\u00ad%¹ºI\u0097\u0007ö\u0012Ó ùg \tC`ÑpOÓµ\u0091\u0000¡\u008eýVö©õÍ\u0084å½hiöÊ¯'ö\u0093\u0010@W^m\u0010\u0082ªO\u009c8\u008aÉl2\u0097= \u008eÉõÌ×\u001f\u0086ðèö\u0010¹ß'ÖQp#æ/Ð¤_/\u008f«ÓD\u0002ø\u0006\u0010 ~ê\u009b\u0096\u000e\tÓË6ÿ§-SËºvÓhÏj9\u008b~`\u00971\u0094kç\u0006¸z )*\u001fà6é²ç8×&cC\u0015'Òå\u0081ã¾R¶Ð|¥¾=-\u0094{â¸";
      int var6 = "Ê\n°K@\u009aü]ã\u0014\"ûÀLa\u0092\u0010\u0012å\u008ay\u0099\u0011´\u0017+\u008aåÁZ«<\u0099\u0010c(\u001eÞ\u009eæ\u008c \u0091ÜëY\u0001Ôv$ ßõ´ºaoì6,å\u0011s:ä=\u0014ã\u0014ü\u001dï5ê\u000e\u0010.\u0004ö;\u001bu\u009a\u0010\u000f¼\u001a\u0002\u0000\u0087â\u00adÏ\"ù'\u008ez¤º\u0010·\u000fæ\u0089Îá\n\t\u0019\u0015\f\u0010\u001cWM38bg`é÷~òªH«áÐûG!>\rákA\u001d{\u001dMBOdqÏ\u001d \u009dGí]\u0000\r\tn\tþ|i\u0005@K¸º@Í½\u008co\u008b\u0012G w.Ú\u001a{Ì1@\u007fØ6øÉñ\u0013\u0019ïî\u0007\u001a,\u0010\u0081\u0007\u0084#\u0080¯\u0017R\u0081< \u009b\u0095ì%O³\u001cOhçZh¼ÀZ\u0013vñ\u009d[¬8º@C<A\u0090¶ uá\u0018u\u0007ºb\u007f¡5t\u0090Ý¼ ÁJ6cVe\u0089WÃ¯~\u0014 \u0082Ââ¢O)\u0088Ô:¿Ó\u0015jXoÁ9È5èQÖ\u009a\u001dÝ®ðsÖ\n²¥\u0010\u009axjê7\u0091Ê\u009bH\u0012à\u0011\u000ee^Ù\u0010\u008dR\u0090\u009eã\u001bý\u001fÌ%\u009e´²¬\u001eô(øm=C\u0010¡rÂ\\»yÈ\u001bØT\u0085\u008c[\u0005u§k\u0003´W\u0094\u0006\u0096mÝË\u0011½N/X'zY<\u0018@\u0093\u008e\u001b\u000b2\u0000òâ\u009f7vvÜ\u001dªªyZtð\u0016\u0011ú\u0010\u008d§\u0096\u0007\u009e\u009fìA\u009el#P;)/} !yBH\nV$\u009a¶\u0014Í2[\u0005Ñ½V¦Å¯\u0001ð\u0018Zë\u001e\"\u008d,æ\u0086\u009e É¢q¥XG¨8\u0096p\u008dº&KØl\u009dþ®Í¡å\u0013\u000fÑë\u0015ù;ao£\u0010O\u000bö\"\u0003\u0019¦Å\u009c6´\u0004\u009e\u0096®P\u0010\u0002\u00ad¿Ä\u0000ñ)\u0094(ÝC4Jù\u0018| \\T¸6§¦¼\u009e\u0080\u0006¢ÐÉþîÇÞAÄ\u008f2\u0088YíÃÆ*¶Â#·U\u0010\tO[ÐR\tâ!\u0087\u0083ó\u001ePÊõ(\u0010\u008d¢Ðf8éù/\u000fïÒhæ\u008f\u00004\u0010d\u0081y+\u0082ùe¡0\u0001VÚµèp\u0097 o\u0088ºowk0kýaÀ\u0011xîÊ\u0006$Ì*ÌwRÄ\u0010iãÖ\u0013T\"\\\u0095\u0010Äb\f²$\u001c\u001b×Te\u0018½¶,\u0006/ \u007f£#ïÜm\u0083ø\rey\u0004ü\u0087\u0082ÎPØ¸zõ·÷Kj\u0089ÌQÄGiÀ(\u0091\u0012\u008dÔÆÂ\u0092ÄÌh\u0006\u0084OøFÞ\u008bðóã\u008eùeiM\u0016\u0012ÃËØ]3\u0018àÂ&-\u0014Yþ \u008c\b\u007f¾TªÞ\u0090C°\u0099Uî\f\fj+Ï\\O?\"è\u0085p\u0083\u0007Õ\u0098Ñq¥ \u0099úc=\u009e\u0005ºb\u001e\u001bE;^üû²4b\u000b$x:±\u0007]<0\u0017¶Í\u0016\u001e\u0018^ì\u0081q\u0014ÓÖ3ÿkÄ\u0010\u0011g\u0007æ\u0002ë6Ö\u0080%q« {\u0014\u0081kUCÊQ1Ï¬eU©\u0006PëÑ»x\u000e£\u0090f\u0081\u008ccp\u0089ð\u0010Ò ~\u0089\u0007ÿKYÆqv[\tbø}\u0082ò4X*x\u00141ùQI¾ÔªV\u0095\u000f~\u0018\u008b\bÈæ±\u0010\u0012\u001d²\u0016âôÊ~\u00ad%¹ºI\u0097\u0007ö\u0012Ó ùg \tC`ÑpOÓµ\u0091\u0000¡\u008eýVö©õÍ\u0084å½hiöÊ¯'ö\u0093\u0010@W^m\u0010\u0082ªO\u009c8\u008aÉl2\u0097= \u008eÉõÌ×\u001f\u0086ðèö\u0010¹ß'ÖQp#æ/Ð¤_/\u008f«ÓD\u0002ø\u0006\u0010 ~ê\u009b\u0096\u000e\tÓË6ÿ§-SËºvÓhÏj9\u008b~`\u00971\u0094kç\u0006¸z )*\u001fà6é²ç8×&cC\u0015'Òå\u0081ã¾R¶Ð|¥¾=-\u0094{â¸"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     c = var7;
                     d = new String[41];
                     File var22 = b<"Q">(3629462664585874789L, var9);
                     short var23 = 8465;
                     long var10004 = 5175574411894379860L ^ var9;
                     ņ = new File(var22, b<"ä">("w)} z1:/g*z", 3625595670146231153L, var9));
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

                  var4 = "\u008c>ÙzHbø½BÉâ\u0086r\u0010g\u0089\u000b¡9\u0000ç \u0016\\\\8D±5\u008al@ \u0019·T¨\u0017Ãe½Õ5B´jþbÌÌ0±\u008eÐ\u0010!CÞJ-\"\u0017\u008f÷Ì";
                  var6 = "\u008c>ÙzHbø½BÉâ\u0086r\u0010g\u0089\u000b¡9\u0000ç \u0016\\\\8D±5\u008al@ \u0019·T¨\u0017Ãe½Õ5B´jþbÌÌ0±\u008eÐ\u0010!CÞJ-\"\u0017\u008f÷Ì"
                     .length();
                  var3 = ' ';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var10001 = 0;
         }
      }
   }

   private String Ӳ(INamed param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_201A79.b J
      // 03: ldc2_w 34837758144993
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -8780014336644485556
      // 0b: lload 2
      // 0c: invokedynamic ä (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: aload 4
      // 1a: ifnull 49
      // 1d: instanceof org/rusherhack/core/interfaces/IReferenceable
      // 20: ifeq 48
      // 23: goto 30
      // 26: ldc2_w -8785437432644188551
      // 29: lload 2
      // 2a: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f: athrow
      // 30: aload 0
      // 31: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 34: ldc2_w -8783702881899021797
      // 37: lload 2
      // 38: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3d: areturn
      // 3e: ldc2_w -8785437432644188551
      // 41: lload 2
      // 42: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47: athrow
      // 48: aload 0
      // 49: ldc2_w -8784711310843879014
      // 4c: lload 2
      // 4d: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52: ldc2_w -8780804282027256776
      // 55: lload 2
      // 56: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b: ldc "4"
      // 5d: ldc2_w -8780449421006659836
      // 60: lload 2
      // 61: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 66: ldc "K"
      // 68: ldc2_w -8780449421006659836
      // 6b: lload 2
      // 6c: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 71: ldc2_w -8778719396204216646
      // 74: lload 2
      // 75: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7a: areturn
   }

   @CommandExecutor
   private void Ԋ() {
      long var1 = b ^ 40474679959503L;
      C_201A79 var5 = this;
      JsonObject var10 = new JsonObject();
      Setting[] var10000 = b<"ä">(-6338495305256877982L, var1);
      short var10001 = 8009;
      long var10002 = 7233078645230039362L ^ var1;
      int var10004 = 20747;
      long var10005 = 8407308561452318477L ^ var1;
      b<"Ø">(var10, b<"ä">("b f6}*z", -6337786622657679062L, var1), b<"Q">(-6326151525621620847L, var1), -6338201021405583689L, var1);
      b<"Ø">(
         var10,
         b<"ä">("!u1q", -6337786622657679062L, var1),
         b<"Ø">(b<"ä">(b<"ä">(-6324442596436854600L, var1), -6337723096938041307L, var1), -6326249885397253138L, var1),
         -6338201021405583689L,
         var1
      );
      List var9 = b<"Ø">(b<"Ø">(b<"Q">(-6337923586352892096L, var1), -6325062352052644413L, var1), -6340866907566777632L, var1);
      Setting[] var3 = var10000;
      JsonObject var8 = new JsonObject();
      Iterator var29 = b<"Ø">(var9, -6323810365899462389L, var1);

      label121:
      while (true) {
         var10000 = var29;

         label119:
         while (b<"Ø">(var10000, -6339310839436014756L, var1)) {
            var10000 = (Setting[])b<"Ø">(var29, -6339799129969961243L, var1);

            JsonArray var4;
            Module var6;
            do {
               IModule var7;
               if (!((var7 = (IModule)var10000) instanceof Module)) {
                  continue label121;
               }

               var6 = (Module)var7;
               short var44 = 6226;
               var17 = new JsonObject();
               long var53 = 8407951862927062653L ^ var1;
               short var10003 = 2481;
               long var82 = 7122460535507773349L ^ var1;
               short var88 = 14959;
               long var10006 = 3327397929841742918L ^ var1;
               b<"Ø">(var17, b<"ä">("+u(q", -6337786622657679062L, var1), b<"Ø">(var6, -6337205223312068137L, var1), -6338201021405583689L, var1);
               b<"Ø">(var17, b<"ä">("p g&f,d1}*z", -6337786622657679062L, var1), b<"Ø">(var6, -6324463584764525144L, var1), -6338201021405583689L, var1);
               b<"Ø">(
                  var17,
                  b<"ä">("<enc:698cc99d>", -6337786622657679062L, var1),
                  b<"Ø">(b<"Ø">(var6, -6337852320054974306L, var1), -6338965254943367462L, var1),
                  -6338201021405583689L,
                  var1
               );
               var4 = new JsonArray();
               var10000 = b<"Ø">(b<"Ø">(var6, -6325163018302385056L, var1), -6323810365899462389L, var1);
            } while (var3 == null);

            Object var11 = var10000;

            while (b<"Ø">(var10000, -6339310839436014756L, var1)) {
               Setting var12 = (Setting)b<"Ø">(var11, -6339799129969961243L, var1);
               JsonObject var13 = new JsonObject();
               var10000 = (Setting[])var11;
               b<"Ø">(var5, var12, var13, -6339903909938612429L, var1);
               b<"Ø">(var4, var13, -6340194751070422347L, var1);
               if (var3 == null) {
                  continue label119;
               }
            }

            var10001 = 21721;
            var10002 = 186558040403229403L ^ var1;
            b<"Ø">(var17, b<"ä">("6q1`,z\"g", -6337786622657679062L, var1), var4, -6323868206758547834L, var1);
            if ((
                  var11 = b<"Ø">(
                     b<"Ø">(b<"Q">(-6337923586352892096L, var1), -6339951289927427271L, var1),
                     b<"Ø">(var6, -6337035680523157477L, var1),
                     -6325472201876303286L,
                     var1
                  )
               )
               != null) {
               JsonArray var36 = new JsonArray();
               boolean var67 = true;
               List var45 = b<"ä">(var11, (boolean)(2 ^ 3), (boolean)(2 ^ 3), -6323193614205375303L, var1);
               b<"ä">(var36, -6324707838540779912L, var1);
               b<"Ø">(var45, var36::add, -6338718659921987547L, var1);
               var10001 = 8735;
               var10002 = 2147449612539644937L ^ var1;
               b<"Ø">(var17, b<"ä">("&{(y$z!g", -6337786622657679062L, var1), var36, -6323868206758547834L, var1);
            }

            b<"Ø">(var8, b<"Ø">(var6, -6337035680523157477L, var1), var17, -6323868206758547834L, var1);
            var10000 = var29;
         }

         var10001 = 30818;
         var10002 = 8001515501078746751L ^ var1;
         b<"Ø">(var10, b<"ä">("y*p0x g", -6337786622657679062L, var1), var8, -6323868206758547834L, var1);
         var9 = b<"Ø">(b<"Ø">(b<"Q">(-6337923586352892096L, var1), -6339951289927427271L, var1), -6336727897700353921L, var1);
         JsonObject var25 = new JsonObject();
         Iterator var23 = b<"Ø">(var9, -6323810365899462389L, var1);

         label99:
         while (true) {
            Iterator var46 = var23;

            label97:
            while (true) {
               int var47 = b<"Ø">(var46, -6339310839436014756L, var1);

               label93:
               while (var47 != 0) {
                  AbstractCommand var18;
                  if ((var18 = (AbstractCommand)b<"Ø">(var23, -6339799129969961243L, var1)).equals(var5)) {
                     continue label99;
                  }

                  var47 = var18 instanceof FeatureCommand;
                  if (var3 != null) {
                     try {
                        if (var47 != 0) {
                           var46 = var23;
                           continue label97;
                        }
                     } catch (Exception var16) {
                        throw b<"ä">(var16, -6323651653798205353L, var1);
                     }

                     JsonObject var20;
                     JsonObject var48 = var20 = new JsonObject();
                     var10001 = 14959;
                     var10002 = 3327397929841742918L ^ var1;
                     b<"Ø">(var48, b<"ä">("+u(q", -6337786622657679062L, var1), b<"Ø">(var18, -6338308875495236143L, var1), -6338201021405583689L, var1);
                     JsonArray var34 = new JsonArray();
                     String[] var37;
                     int var40 = (var37 = b<"Ø">(var18, -6338747785992356117L, var1)).length;
                     var47 = 3 & 4;
                     boolean var71 = true;
                     int var31 = var47;

                     while (var47 < var40) {
                        String var27 = var37[var31];
                        var31++;
                        b<"Ø">(var34, var27, -6325292937018813840L, var1);
                        var47 = var31;
                        if (var3 == null) {
                           continue label93;
                        }
                     }

                     var10001 = 2481;
                     var10002 = 7122460535507773349L ^ var1;
                     short var80 = 21955;
                     long var83 = 9201293069786561499L ^ var1;
                     b<"Ø">(var20, b<"ä">("u)}$g g", -6337786622657679062L, var1), var34, -6323868206758547834L, var1);
                     b<"Ø">(var20, b<"ä">("p g&f,d1}*z", -6337786622657679062L, var1), b<"Ø">(var18, -6340792999123203101L, var1), -6338201021405583689L, var1);
                     CommandData var38;
                     if ((var38 = b<"Ø">(b<"Ø">(b<"Q">(-6337923586352892096L, var1), -6339951289927427271L, var1), var18, -6338600335594034797L, var1)) != null
                        )
                      {
                        JsonArray var41 = new JsonArray();
                        boolean var73 = true;
                        List var49 = b<"ä">(var38, (boolean)(2 ^ 3), (boolean)(2 ^ 3), -6323193614205375303L, var1);
                        b<"ä">(var41, -6324707838540779912L, var1);
                        b<"Ø">(var49, var41::add, -6338718659921987547L, var1);
                        var10001 = 25007;
                        var10002 = 7997103094774173600L ^ var1;
                        b<"Ø">(var20, b<"ä">("6m+`$l", -6337786622657679062L, var1), var41, -6323868206758547834L, var1);
                     }

                     b<"Ø">(var25, b<"Ø">(var18, -6325758139457788170L, var1), var20, -6323868206758547834L, var1);
                     var46 = var23;
                     continue label97;
                  }
               }

               var10001 = 23077;
               var10002 = 1054247999032669195L ^ var1;
               b<"Ø">(var10, b<"ä">("&{(y$z!g", -6337786622657679062L, var1), var25, -6323868206758547834L, var1);
               CopyOnWriteArrayList var24 = b<"Ø">(b<"Ø">(b<"Q">(-6337923586352892096L, var1), -6323722290425118782L, var1), -6340250096290614625L, var1);
               JsonObject var19 = new JsonObject();
               Iterator var21;
               Iterator var50 = var21 = b<"Ø">(var24, -6323353463109962085L, var1);

               label70:
               while (true) {
                  if (!b<"Ø">(var50, -6339310839436014756L, var1)) {
                     var10001 = 4219;
                     var10002 = 2692974851408526966L ^ var1;
                     b<"Ø">(var10, b<"ä">("hudElements", -6337786622657679062L, var1), var19, -6323868206758547834L, var1);
                     break;
                  }

                  IHudElement var35 = (IHudElement)b<"Ø">(var21, -6339799129969961243L, var1);
                  short var51 = 2481;
                  JsonObject var39 = new JsonObject();
                  long var61 = 7122460535507773349L ^ var1;
                  short var81 = 14959;
                  long var84 = 3327397929841742918L ^ var1;
                  b<"Ø">(var39, b<"ä">("+u(q", -6337786622657679062L, var1), b<"Ø">(var35, -6337064280511841132L, var1), -6338201021405583689L, var1);
                  b<"Ø">(var39, b<"ä">("description", -6337786622657679062L, var1), b<"Ø">(var35, -6340485910848881938L, var1), -6338201021405583689L, var1);
                  JsonArray var42 = new JsonArray();
                  if (var3 == null) {
                     break;
                  }

                  Iterator var32;
                  var50 = var32 = b<"Ø">(b<"Ø">(var35, -6340651497861812599L, var1), -6323810365899462389L, var1);

                  while (b<"Ø">(var50, -6339310839436014756L, var1)) {
                     Setting var28 = (Setting)b<"Ø">(var32, -6339799129969961243L, var1);
                     var25 = new JsonObject();

                     try {
                        var50 = var32;
                        b<"Ø">(var5, var28, var25, -6339903909938612429L, var1);
                        b<"Ø">(var42, var25, -6340194751070422347L, var1);
                        if (var3 == null) {
                           continue label70;
                        }
                     } catch (Exception var15) {
                        throw b<"ä">(var15, -6323651653798205353L, var1);
                     }
                  }

                  var10001 = 30639;
                  var10002 = 3904678762166360495L ^ var1;
                  b<"Ø">(var39, b<"ä">("6q1`,z\"g", -6337786622657679062L, var1), var42, -6323868206758547834L, var1);
                  var50 = var21;
                  b<"Ø">(var19, b<"Ø">(var35, -6325212235936149580L, var1), var39, -6323868206758547834L, var1);
               }

               try {
                  JsonWriter var22 = b<"Ø">(
                     b<"Q">(-6323993375595413609L, var1), new FileWriter(b<"Q">(-6324344800526596226L, var1)), -6340770592651946245L, var1
                  );
                  b<"Ø">(b<"Q">(-6323993375595413609L, var1), var10, var22, -6324608737210922478L, var1);
                  b<"Ø">(var22, -6340929967331732188L, var1);
                  return;
               } catch (Exception var14) {
                  Logger var52 = b<"Q">(-6339616207847410981L, var1);
                  var10001 = 16891;
                  var10002 = 6976921748892037111L ^ var1;
                  String var65 = b<"ä">("Failed to dump client data", -6337786622657679062L, var1);
                  var10004 = 4 ^ 5;
                  Object[] var79 = new Object[4 ^ 5];
                  int var86 = 1;
                  var86 = 5 >> 3;
                  boolean var89 = true;
                  var79[var86] = var14;
                  b<"Ø">(var52, var65, var79, -6338821817493061202L, var1);
                  return;
               }
            }
         }
      }
   }

   private void Ҭ(Setting<?> var1, JsonObject var2) {
      long var3 = b ^ 120664583086285L;
      Setting[] var5 = b<"ä">(-2951144822052110496L, var3);
      C_201A79 var6 = this;
      JsonObject var22;
      JsonObject var10000 = var22 = new JsonObject();
      short var10001 = 21816;
      long var10002 = 6884659691488986171L ^ var3;
      String var50 = b<"ä">("+u(q", -2951579777545056728L, var3);
      Object var29 = var1;
      b<"Ø">(var10000, var50, b<"Ø">(var1, -2939465297101227799L, var3), -2951996644214875723L, var3);
      String var7 = b<"Ø">(var1, -2953277385033692892L, var3);

      label112: {
         label116: {
            label117: {
               label109: {
                  try {
                     if (var5 == null) {
                        break label117;
                     }

                     if (var29 instanceof EnumSetting) {
                        break label109;
                     }
                  } catch (RuntimeException var21) {
                     throw b<"ä">(var21, -2936442464711698603L, var3);
                  }

                  var29 = b<"Ø">(var1, -2953839557418621013L, var3);
                  break label117;
               }

               EnumSetting var8 = (EnumSetting)var1;
               var10001 = 1714;
               var10002 = 963178675079223212L ^ var3;
               var7 = "(Enum) " + var7;
               JsonObject var9 = new JsonObject();
               JsonArray var10 = new JsonArray();
               int var10003 = 3 & 5;
               String[] var11;
               int var12 = (var11 = b<"Ø">(var8, (boolean)(3 & 5), -2952231691422088211L, var3)).length;
               var30 = 5 >> 3;
               boolean var52 = true;
               int var13 = var30;

               while (var30 < var12) {
                  String var14 = var11[var13];
                  JsonObject var15 = new JsonObject();

                  try {
                     short var53 = 14959;
                     long var60 = 3327319790214785860L ^ var3;
                     String var61 = b<"ä">("+u(q", -2951579777545056728L, var3);
                     var13++;
                     b<"Ø">(var15, var61, var14, -2951996644214875723L, var3);
                     b<"Ø">(var9, var14, var15, -2936538070764072572L, var3);
                     var30 = var13;
                     if (var5 == null) {
                        break label112;
                     }
                  } catch (RuntimeException var19) {
                     throw b<"ä">(var19, -2936442464711698603L, var3);
                  }
               }

               b<"Ø">(var10, var9, -2953988591571581513L, var3);
               short var31 = 30210;
               long var40 = 5995649148755961623L ^ var3;
               short var62 = 29745;
               long var10004 = 3198134512858326299L ^ var3;
               short var10005 = 5963;
               long var10006 = 8278550322795251267L ^ var3;
               String var64 = b<"ä">("1m5q", -2951579777545056728L, var3);
               short var66 = 21559;
               long var10007 = 3414541268497679675L ^ var3;
               b<"Ø">(var22, var64, b<"ä">("Enum", -2951579777545056728L, var3), -2951996644214875723L, var3);
               b<"Ø">(var22, b<"ä">("q+a([5`,{+g", -2951579777545056728L, var3), var10, -2936538070764072572L, var3);
               b<"Ø">(
                  var22,
                  b<"ä">("<enc:78a5c127>", -2951579777545056728L, var3),
                  b<"Ø">((Enum)b<"Ø">(var8, -2936804120904463452L, var3), -2953307105549684138L, var3),
                  -2951996644214875723L,
                  var3
               );
               var32 = var1;
               break label116;
            }

            try {
               if (var29 != null) {
                  var10001 = 19465;
                  var10002 = 2016039496233245972L ^ var3;
                  b<"Ø">(
                     var22,
                     b<"ä">("1m5q", -2951579777545056728L, var3),
                     b<"Ø">(b<"Ø">(var1, -2953839557418621013L, var3).getClass(), -2939626027635610741L, var3),
                     -2951996644214875723L,
                     var3
                  );
               }
            } catch (RuntimeException var20) {
               throw b<"ä">(var20, -2936442464711698603L, var3);
            }

            var32 = var1;
         }

         var30 = var32 instanceof NumberSetting;
      }

      label85: {
         label119: {
            label83: {
               try {
                  if (var5 == null) {
                     break label83;
                  }

                  var33 = var1;
                  if (var30 != 0) {
                     break label119;
                  }
               } catch (RuntimeException var18) {
                  throw b<"ä">(var18, -2936442464711698603L, var3);
               }

               var30 = var33 instanceof BooleanSetting;
            }

            if (var30 != 0) {
               BooleanSetting var25 = (BooleanSetting)var1;
               var10001 = 8180;
               var10002 = 2627615866051661533L ^ var3;
               b<"Ø">(
                  var22, b<"ä">("!q#u0x1B$x0q", -2951579777545056728L, var3), (Boolean)b<"Ø">(var25, -2936804120904463452L, var3), -2939235691241555932L, var3
               );
            }

            var10000 = var22;
            break label85;
         }

         NumberSetting var23 = (NumberSetting)var33;
         var10001 = 8180;
         var10002 = 2627615866051661533L ^ var3;
         b<"Ø">(var22, b<"ä">("!q#u0x1B$x0q", -2951579777545056728L, var3), (Number)b<"Ø">(var23, -2936804120904463452L, var3), -2951238746647224332L, var3);
         short var34 = 22954;
         long var44 = 5071644972532713645L ^ var3;
         var10000 = var22;
         short var63 = 26182;
         long var65 = 5067735180393510732L ^ var3;
         b<"Ø">(var22, b<"ä">("y,z", -2951579777545056728L, var3), b<"Ø">(var23, -2954091290536450974L, var3), -2951238746647224332L, var3);
         b<"Ø">(var22, b<"ä">("<enc:24c036b7>", -2951579777545056728L, var3), b<"Ø">(var23, -2939371511510187263L, var3), -2951238746647224332L, var3);
      }

      label73: {
         label120: {
            try {
               var10001 = 20397;
               var10002 = 5538686520746565300L ^ var3;
               b<"Ø">(var10000, b<"ä">("p g&f,d1}*z", -2951579777545056728L, var3), var7, -2951996644214875723L, var3);
               var10000 = var22;
               var10001 = 30156;
               var10002 = 8514773072109921501L ^ var3;
               var48 = b<"ä">("-}!p z", -2951579777545056728L, var3);
               if (var5 == null) {
                  break label73;
               }

               b<"Ø">(var22, var48, b<"ä">(b<"Ø">(var1, -2938678105744929955L, var3), -2951005353239278838L, var3), -2939235691241555932L, var3);
               if (b<"Ø">(b<"Ø">(var1, -2937167839176540908L, var3), -2938072448732874856L, var3)) {
                  break label120;
               }
            } catch (RuntimeException var17) {
               throw b<"ä">(var17, -2936442464711698603L, var3);
            }

            JsonArray var24 = new JsonArray();
            Iterator var26;
            Iterator var37 = var26 = b<"Ø">(b<"Ø">(var1, -2937167839176540908L, var3), -2936621233676593655L, var3);

            while (b<"Ø">(var37, -2953104539779763106L, var3)) {
               Setting var27 = (Setting)b<"Ø">(var26, -2952449071937738265L, var3);
               JsonObject var28 = new JsonObject();

               try {
                  if (var5 == null) {
                     return;
                  }

                  var37 = var26;
                  b<"Ø">(var6, var27, var28, -2952554264598624207L, var3);
                  b<"Ø">(var24, var28, -2953988591571581513L, var3);
               } catch (RuntimeException var16) {
                  throw b<"ä">(var16, -2936442464711698603L, var3);
               }
            }

            var10001 = 7027;
            var10002 = 455987383211461219L ^ var3;
            b<"Ø">(var22, b<"ä">("subSettings", -2951579777545056728L, var3), var24, -2936538070764072572L, var3);
         }

         var10000 = var2;
         var48 = b<"Ø">(var1, -2939534774427460738L, var3);
      }

      b<"Ø">(var10000, var48, var22, -2936538070764072572L, var3);
   }

   public C_201A79() {
      long var1 = b ^ 63401335850676L;
      b<"ä">(8174659479432796441L, var1);
      short var10002 = 10094;
      long var10003 = 7653839536348598294L ^ var1;
      short var5 = 2481;
      long var10004 = 7122457622306635486L ^ var1;
      super("debugdump", "description");

      try {
         if (b<"ä">(8175030398456205805L, var1)) {
            b<"ä">(new Setting[4], 8162077657146852234L, var1);
         }
      } catch (RuntimeException var4) {
         throw b<"ä">(var4, 8162489780022161708L, var1);
      }
   }

   @CommandExecutor(
      subCommand = {"language"}
   )
   private void à() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_201A79.b J
      // 003: ldc2_w 138813086277057
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w -1583157200342777236
      // 00e: lload 1
      // 00f: invokedynamic ä (JJ)[Lorg/rusherhack/core/setting/Setting; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 014: new java/io/File
      // 017: dup
      // 018: ldc2_w -1582110058182814416
      // 01b: lload 1
      // 01c: invokedynamic Q (JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: sipush 11730
      // 024: ldc2_w 8086783536175153662
      // 027: lload 1
      // 028: lxor
      // 029: pop2
      // 02a: pop
      // 02b: ldc_w "en-US.lang"
      // 02e: ldc2_w -1583593247062789340
      // 031: lload 1
      // 032: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 037: invokespecial java/io/File.<init> (Ljava/io/File;Ljava/lang/String;)V
      // 03a: dup
      // 03b: astore 8
      // 03d: ldc2_w -1582828612064660079
      // 040: lload 1
      // 041: invokedynamic ä (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 046: new java/util/HashMap
      // 049: dup
      // 04a: invokespecial java/util/HashMap.<init> ()V
      // 04d: astore 7
      // 04f: new java/util/StringJoiner
      // 052: dup
      // 053: ldc_w "\u001e"
      // 056: ldc2_w -1583593247062789340
      // 059: lload 1
      // 05a: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: invokespecial java/util/StringJoiner.<init> (Ljava/lang/CharSequence;)V
      // 062: dup
      // 063: astore 0
      // 064: sipush 24206
      // 067: ldc2_w 5273361696809349802
      // 06a: lload 1
      // 06b: lxor
      // 06c: pop2
      // 06d: pop
      // 06e: ldc_w "f4&u1q\"{7} g"
      // 071: ldc2_w -1583593247062789340
      // 074: lload 1
      // 075: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07a: ldc2_w -1568963627294110986
      // 07d: lload 1
      // 07e: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 083: ldc2_w -1583879221789938699
      // 086: lload 1
      // 087: invokedynamic ä (JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: ldc2_w -1570888710583981307
      // 08f: lload 1
      // 090: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 095: astore 5
      // 097: pop2
      // 098: astore 3
      // 099: aload 5
      // 09b: ldc2_w -1582904696681838254
      // 09e: lload 1
      // 09f: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a4: ifeq 126
      // 0a7: aload 5
      // 0a9: ldc2_w -1582214035882502933
      // 0ac: lload 1
      // 0ad: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: checkcast org/rusherhack/client/api/feature/module/ModuleCategory
      // 0b5: astore 4
      // 0b7: aload 0
      // 0b8: sipush 3092
      // 0bb: ldc2_w 3193004544218177566
      // 0be: lload 1
      // 0bf: lxor
      // 0c0: pop2
      // 0c1: pop
      // 0c2: ldc_w "`gkz$y )`g"
      // 0c5: ldc2_w -1583593247062789340
      // 0c8: lload 1
      // 0c9: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: bipush 2
      // 0cf: bipush 1
      // 0d0: dup
      // 0d1: pop2
      // 0d2: anewarray 54
      // 0d5: bipush 1
      // 0d6: dup
      // 0d7: pop2
      // 0d8: dup
      // 0d9: bipush 3
      // 0da: bipush 3
      // 0db: ixor
      // 0dc: bipush 1
      // 0dd: dup
      // 0de: pop2
      // 0df: aload 6
      // 0e1: aload 4
      // 0e3: ldc2_w -1584792096408235296
      // 0e6: lload 1
      // 0e7: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ec: aastore
      // 0ed: dup
      // 0ee: bipush 3
      // 0ef: bipush 5
      // 0f0: iand
      // 0f1: dup
      // 0f2: dup
      // 0f3: pop2
      // 0f4: aload 4
      // 0f6: ldc2_w -1568598053371698282
      // 0f9: lload 1
      // 0fa: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ff: aastore
      // 100: ldc2_w -1583985098976473487
      // 103: lload 1
      // 104: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ldc2_w -1568963627294110986
      // 10c: lload 1
      // 10d: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: pop
      // 113: aload 5
      // 115: aload 3
      // 116: ifnull 1a0
      // 119: goto 09b
      // 11c: ldc2_w -1570706633727497639
      // 11f: lload 1
      // 120: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 125: athrow
      // 126: aload 0
      // 127: ldc_w ""
      // 12a: ldc2_w -1568963627294110986
      // 12d: lload 1
      // 12e: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 133: aload 0
      // 134: ldc_w ""
      // 137: ldc2_w -1568963627294110986
      // 13a: lload 1
      // 13b: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: aload 0
      // 141: ldc_w ""
      // 144: ldc2_w -1568963627294110986
      // 147: lload 1
      // 148: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14d: aload 0
      // 14e: sipush 22020
      // 151: ldc2_w 4523825148350298655
      // 154: lload 1
      // 155: lxor
      // 156: pop2
      // 157: pop
      // 158: ldc_w "f45u+q)g"
      // 15b: ldc2_w -1583593247062789340
      // 15e: lload 1
      // 15f: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 164: ldc2_w -1568963627294110986
      // 167: lload 1
      // 168: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16d: ldc2_w -1583728973475154610
      // 170: lload 1
      // 171: invokedynamic Q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 176: ldc2_w -1584245812493960574
      // 179: lload 1
      // 17a: invokedynamic Ø (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_B4FC8B; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17f: ldc2_w -1569668840297557113
      // 182: lload 1
      // 183: invokedynamic Ø (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/panel/PanelHandlerBase; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 188: ldc2_w -1571375024564082013
      // 18b: lload 1
      // 18c: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 191: ldc2_w -1570888710583981307
      // 194: lload 1
      // 195: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: astore 5
      // 19c: pop2
      // 19d: pop2
      // 19e: aload 5
      // 1a0: ldc2_w -1582904696681838254
      // 1a3: lload 1
      // 1a4: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a9: ifeq 24a
      // 1ac: aload 5
      // 1ae: ldc2_w -1582214035882502933
      // 1b1: lload 1
      // 1b2: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b7: checkcast org/rusherhack/client/api/ui/ElementBase
      // 1ba: dup
      // 1bb: astore 4
      // 1bd: aload 3
      // 1be: ifnull 1e7
      // 1c1: instanceof org/rusherhack/client/api/ui/panel/PanelBase
      // 1c4: aload 3
      // 1c5: ifnull 284
      // 1c8: goto 1d5
      // 1cb: ldc2_w -1570706633727497639
      // 1ce: lload 1
      // 1cf: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d4: athrow
      // 1d5: ifeq 19e
      // 1d8: goto 1e5
      // 1db: ldc2_w -1570706633727497639
      // 1de: lload 1
      // 1df: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: athrow
      // 1e5: aload 4
      // 1e7: checkcast org/rusherhack/client/api/ui/panel/PanelBase
      // 1ea: astore 9
      // 1ec: aload 0
      // 1ed: sipush 9754
      // 1f0: ldc2_w 4822487589618911801
      // 1f3: lload 1
      // 1f4: lxor
      // 1f5: pop2
      // 1f6: pop
      // 1f7: ldc_w "`gkz$y )`g"
      // 1fa: ldc2_w -1583593247062789340
      // 1fd: lload 1
      // 1fe: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 203: bipush 2
      // 204: bipush 1
      // 205: dup
      // 206: pop2
      // 207: anewarray 54
      // 20a: bipush 1
      // 20b: dup
      // 20c: pop2
      // 20d: dup
      // 20e: bipush 2
      // 20f: bipush 5
      // 210: iand
      // 211: bipush 1
      // 212: dup
      // 213: pop2
      // 214: aload 9
      // 216: ldc2_w -1582656072507458228
      // 219: lload 1
      // 21a: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: aastore
      // 220: dup
      // 221: bipush 3
      // 222: bipush 1
      // 223: ishr
      // 224: dup
      // 225: dup
      // 226: pop2
      // 227: aload 9
      // 229: ldc2_w -1571011472228745224
      // 22c: lload 1
      // 22d: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: aastore
      // 233: ldc2_w -1583985098976473487
      // 236: lload 1
      // 237: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23c: ldc2_w -1568963627294110986
      // 23f: lload 1
      // 240: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 245: pop
      // 246: aload 3
      // 247: ifnonnull 19e
      // 24a: ldc2_w -1583728973475154610
      // 24d: lload 1
      // 24e: invokedynamic Q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 253: ldc2_w -1584245812493960574
      // 256: lload 1
      // 257: invokedynamic Ø (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_B4FC8B; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: ldc2_w -1568399276107918609
      // 25f: lload 1
      // 260: invokedynamic Ø (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/ui/hud/HudHandlerBase; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 265: ldc2_w -1569629267699200211
      // 268: lload 1
      // 269: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: ldc2_w -1570888710583981307
      // 271: lload 1
      // 272: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 277: astore 5
      // 279: aload 5
      // 27b: ldc2_w -1582904696681838254
      // 27e: lload 1
      // 27f: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 284: ifeq 325
      // 287: aload 5
      // 289: ldc2_w -1582214035882502933
      // 28c: lload 1
      // 28d: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 292: checkcast org/rusherhack/client/api/ui/ElementBase
      // 295: dup
      // 296: astore 4
      // 298: aload 3
      // 299: ifnull 2c2
      // 29c: instanceof org/rusherhack/client/api/ui/panel/PanelBase
      // 29f: aload 3
      // 2a0: ifnull 39f
      // 2a3: goto 2b0
      // 2a6: ldc2_w -1570706633727497639
      // 2a9: lload 1
      // 2aa: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2af: athrow
      // 2b0: ifeq 279
      // 2b3: goto 2c0
      // 2b6: ldc2_w -1570706633727497639
      // 2b9: lload 1
      // 2ba: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bf: athrow
      // 2c0: aload 4
      // 2c2: checkcast org/rusherhack/client/api/ui/panel/PanelBase
      // 2c5: astore 9
      // 2c7: aload 0
      // 2c8: sipush 9754
      // 2cb: ldc2_w 4822487589618911801
      // 2ce: lload 1
      // 2cf: lxor
      // 2d0: pop2
      // 2d1: pop
      // 2d2: ldc_w "`gkz$y )`g"
      // 2d5: ldc2_w -1583593247062789340
      // 2d8: lload 1
      // 2d9: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2de: bipush 2
      // 2df: bipush 1
      // 2e0: dup
      // 2e1: pop2
      // 2e2: anewarray 54
      // 2e5: bipush 1
      // 2e6: dup
      // 2e7: pop2
      // 2e8: dup
      // 2e9: bipush 3
      // 2ea: bipush 4
      // 2eb: iand
      // 2ec: bipush 1
      // 2ed: dup
      // 2ee: pop2
      // 2ef: aload 9
      // 2f1: ldc2_w -1582656072507458228
      // 2f4: lload 1
      // 2f5: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2fa: aastore
      // 2fb: dup
      // 2fc: bipush 5
      // 2fd: bipush 2
      // 2fe: ishr
      // 2ff: dup
      // 300: dup
      // 301: pop2
      // 302: aload 9
      // 304: ldc2_w -1571011472228745224
      // 307: lload 1
      // 308: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 30d: aastore
      // 30e: ldc2_w -1583985098976473487
      // 311: lload 1
      // 312: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 317: ldc2_w -1568963627294110986
      // 31a: lload 1
      // 31b: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 320: pop
      // 321: aload 3
      // 322: ifnonnull 279
      // 325: aload 0
      // 326: ldc_w ""
      // 329: ldc2_w -1568963627294110986
      // 32c: lload 1
      // 32d: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 332: aload 0
      // 333: ldc_w ""
      // 336: ldc2_w -1568963627294110986
      // 339: lload 1
      // 33a: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 33f: aload 0
      // 340: ldc_w ""
      // 343: ldc2_w -1568963627294110986
      // 346: lload 1
      // 347: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 34c: aload 0
      // 34d: sipush 7517
      // 350: ldc2_w 1851042856530784639
      // 353: lload 1
      // 354: lxor
      // 355: pop2
      // 356: pop
      // 357: ldc_w "7eg&f q+g"
      // 35a: ldc2_w -1583593247062789340
      // 35d: lload 1
      // 35e: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 363: ldc2_w -1568963627294110986
      // 366: lload 1
      // 367: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 36c: ldc2_w -1583728973475154610
      // 36f: lload 1
      // 370: invokedynamic Q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 375: ldc2_w -1584245812493960574
      // 378: lload 1
      // 379: invokedynamic Ø (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_B4FC8B; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 37e: ldc2_w -1571683482273827454
      // 381: lload 1
      // 382: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 387: ldc2_w -1570888710583981307
      // 38a: lload 1
      // 38b: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 390: astore 5
      // 392: pop2
      // 393: pop2
      // 394: aload 5
      // 396: ldc2_w -1582904696681838254
      // 399: lload 1
      // 39a: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39f: ifeq 41f
      // 3a2: aload 5
      // 3a4: ldc2_w -1582214035882502933
      // 3a7: lload 1
      // 3a8: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ad: checkcast org/rusherhack/client/impl/C_93551E
      // 3b0: astore 4
      // 3b2: aload 0
      // 3b3: sipush 9754
      // 3b6: ldc2_w 4822487589618911801
      // 3b9: lload 1
      // 3ba: lxor
      // 3bb: pop2
      // 3bc: pop
      // 3bd: ldc_w "`gkz$y )`g"
      // 3c0: ldc2_w -1583593247062789340
      // 3c3: lload 1
      // 3c4: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3c9: bipush 2
      // 3ca: bipush 1
      // 3cb: dup
      // 3cc: pop2
      // 3cd: anewarray 54
      // 3d0: bipush 1
      // 3d1: dup
      // 3d2: pop2
      // 3d3: dup
      // 3d4: bipush 2
      // 3d5: bipush 5
      // 3d6: iand
      // 3d7: bipush 1
      // 3d8: dup
      // 3d9: pop2
      // 3da: aload 4
      // 3dc: ldc2_w -1582513276062109877
      // 3df: lload 1
      // 3e0: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e5: aastore
      // 3e6: dup
      // 3e7: bipush 3
      // 3e8: bipush 5
      // 3e9: iand
      // 3ea: dup
      // 3eb: dup
      // 3ec: pop2
      // 3ed: aload 4
      // 3ef: ldc2_w -1568930361225494193
      // 3f2: lload 1
      // 3f3: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f8: aastore
      // 3f9: ldc2_w -1583985098976473487
      // 3fc: lload 1
      // 3fd: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 402: ldc2_w -1568963627294110986
      // 405: lload 1
      // 406: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40b: pop
      // 40c: aload 5
      // 40e: aload 3
      // 40f: ifnull 490
      // 412: goto 396
      // 415: ldc2_w -1570706633727497639
      // 418: lload 1
      // 419: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 41e: athrow
      // 41f: aload 0
      // 420: ldc_w ""
      // 423: ldc2_w -1568963627294110986
      // 426: lload 1
      // 427: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42c: aload 0
      // 42d: ldc_w ""
      // 430: ldc2_w -1568963627294110986
      // 433: lload 1
      // 434: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 439: aload 0
      // 43a: ldc_w ""
      // 43d: ldc2_w -1568963627294110986
      // 440: lload 1
      // 441: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 446: aload 0
      // 447: sipush 9780
      // 44a: ldc2_w 4259109044251724320
      // 44d: lload 1
      // 44e: lxor
      // 44f: pop2
      // 450: pop
      // 451: ldc_w "7ey*p0x g"
      // 454: ldc2_w -1583593247062789340
      // 457: lload 1
      // 458: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45d: ldc2_w -1568963627294110986
      // 460: lload 1
      // 461: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: ldc2_w -1583728973475154610
      // 469: lload 1
      // 46a: invokedynamic Q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46f: ldc2_w -1569918173637126195
      // 472: lload 1
      // 473: invokedynamic Ø (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_C0940A; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 478: ldc2_w -1581064920744945426
      // 47b: lload 1
      // 47c: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 481: ldc2_w -1570888710583981307
      // 484: lload 1
      // 485: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 48a: astore 5
      // 48c: pop2
      // 48d: pop2
      // 48e: aload 5
      // 490: ldc2_w -1582904696681838254
      // 493: lload 1
      // 494: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 499: ifeq 83b
      // 49c: aload 5
      // 49e: ldc2_w -1582214035882502933
      // 4a1: lload 1
      // 4a2: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a7: checkcast org/rusherhack/client/api/feature/module/IModule
      // 4aa: dup
      // 4ab: astore 4
      // 4ad: ldc2_w -1570051977230217798
      // 4b0: lload 1
      // 4b1: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4b6: aload 3
      // 4b7: ifnull 516
      // 4ba: sipush 11764
      // 4bd: ldc2_w 7077870968230314467
      // 4c0: lload 1
      // 4c1: lxor
      // 4c2: pop2
      // 4c3: pop
      // 4c4: ldc_w "p v0s"
      // 4c7: ldc2_w -1583593247062789340
      // 4ca: lload 1
      // 4cb: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d0: ldc2_w -1570397467418935221
      // 4d3: lload 1
      // 4d4: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d9: aload 3
      // 4da: ifnull 8b5
      // 4dd: goto 4ea
      // 4e0: ldc2_w -1570706633727497639
      // 4e3: lload 1
      // 4e4: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4e9: athrow
      // 4ea: ifeq 509
      // 4ed: goto 4fa
      // 4f0: ldc2_w -1570706633727497639
      // 4f3: lload 1
      // 4f4: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4f9: athrow
      // 4fa: aload 5
      // 4fc: goto 490
      // 4ff: ldc2_w -1570706633727497639
      // 502: lload 1
      // 503: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 508: athrow
      // 509: aload 6
      // 50b: aload 4
      // 50d: ldc2_w -1584792096408235296
      // 510: lload 1
      // 511: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 516: astore 9
      // 518: aload 0
      // 519: sipush 9754
      // 51c: ldc2_w 4822487589618911801
      // 51f: lload 1
      // 520: lxor
      // 521: pop2
      // 522: pop
      // 523: ldc_w "`gkz$y )`g"
      // 526: ldc2_w -1583593247062789340
      // 529: lload 1
      // 52a: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 52f: bipush 2
      // 530: bipush 1
      // 531: dup
      // 532: pop2
      // 533: anewarray 54
      // 536: bipush 1
      // 537: dup
      // 538: pop2
      // 539: dup
      // 53a: bipush 3
      // 53b: bipush 2
      // 53c: ishr
      // 53d: bipush 1
      // 53e: dup
      // 53f: pop2
      // 540: aload 9
      // 542: aastore
      // 543: dup
      // 544: bipush 2
      // 545: bipush 3
      // 546: ixor
      // 547: dup
      // 548: dup
      // 549: pop2
      // 54a: aload 4
      // 54c: ldc2_w -1585157749046559078
      // 54f: lload 1
      // 550: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 555: aastore
      // 556: ldc2_w -1583985098976473487
      // 559: lload 1
      // 55a: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 55f: ldc2_w -1568963627294110986
      // 562: lload 1
      // 563: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 568: pop
      // 569: aload 0
      // 56a: sipush 9497
      // 56d: ldc2_w 4895229603228715270
      // 570: lload 1
      // 571: lxor
      // 572: pop2
      // 573: pop
      // 574: ldc_w "16:!q6w7}5`,{+)`g"
      // 577: ldc2_w -1583593247062789340
      // 57a: lload 1
      // 57b: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 580: bipush 2
      // 581: bipush 1
      // 582: dup
      // 583: pop2
      // 584: anewarray 54
      // 587: bipush 1
      // 588: dup
      // 589: pop2
      // 58a: dup
      // 58b: bipush 3
      // 58c: bipush 3
      // 58d: ixor
      // 58e: bipush 1
      // 58f: dup
      // 590: pop2
      // 591: aload 9
      // 593: aastore
      // 594: dup
      // 595: bipush 3
      // 596: bipush 1
      // 597: ishr
      // 598: dup
      // 599: dup
      // 59a: pop2
      // 59b: aload 4
      // 59d: ldc2_w -1581806527748835104
      // 5a0: lload 1
      // 5a1: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5a6: aastore
      // 5a7: ldc2_w -1583985098976473487
      // 5aa: lload 1
      // 5ab: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b0: ldc2_w -1568963627294110986
      // 5b3: lload 1
      // 5b4: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5b9: aload 7
      // 5bb: aload 4
      // 5bd: ldc2_w -1585157749046559078
      // 5c0: lload 1
      // 5c1: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5c6: new java/util/ArrayList
      // 5c9: dup
      // 5ca: invokespecial java/util/ArrayList.<init> ()V
      // 5cd: ldc2_w -1571747996371629790
      // 5d0: lload 1
      // 5d1: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5d6: pop2
      // 5d7: aload 7
      // 5d9: aload 4
      // 5db: ldc2_w -1585157749046559078
      // 5de: lload 1
      // 5df: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5e4: ldc2_w -1571266602059489062
      // 5e7: lload 1
      // 5e8: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5ed: checkcast java/util/List
      // 5f0: aload 4
      // 5f2: ldc2_w -1581250184844227125
      // 5f5: lload 1
      // 5f6: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5fb: aload 4
      // 5fd: ldc2_w -1581007565633049465
      // 600: lload 1
      // 601: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 606: ldc2_w -1570888710583981307
      // 609: lload 1
      // 60a: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60f: astore 10
      // 611: pop
      // 612: aload 10
      // 614: ldc2_w -1582904696681838254
      // 617: lload 1
      // 618: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 61d: ifeq 828
      // 620: aload 10
      // 622: ldc2_w -1582214035882502933
      // 625: lload 1
      // 626: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 62b: checkcast org/rusherhack/core/setting/Setting
      // 62e: astore 11
      // 630: aload 6
      // 632: aload 11
      // 634: ldc2_w -1584792096408235296
      // 637: lload 1
      // 638: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 63d: astore 12
      // 63f: aload 0
      // 640: sipush 9754
      // 643: ldc2_w 4822487589618911801
      // 646: lload 1
      // 647: lxor
      // 648: pop2
      // 649: pop
      // 64a: ldc_w "`gkz$y )`g"
      // 64d: ldc2_w -1583593247062789340
      // 650: lload 1
      // 651: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 656: bipush 2
      // 657: bipush 1
      // 658: dup
      // 659: pop2
      // 65a: anewarray 54
      // 65d: bipush 1
      // 65e: dup
      // 65f: pop2
      // 660: dup
      // 661: bipush 5
      // 662: bipush 3
      // 663: ishr
      // 664: bipush 1
      // 665: dup
      // 666: pop2
      // 667: aload 12
      // 669: aastore
      // 66a: dup
      // 66b: bipush 4
      // 66c: bipush 5
      // 66d: ixor
      // 66e: dup
      // 66f: dup
      // 670: pop2
      // 671: aload 11
      // 673: ldc2_w -1569231364012685851
      // 676: lload 1
      // 677: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 67c: aastore
      // 67d: ldc2_w -1583985098976473487
      // 680: lload 1
      // 681: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 686: ldc2_w -1568963627294110986
      // 689: lload 1
      // 68a: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 68f: pop
      // 690: aload 0
      // 691: sipush 27089
      // 694: ldc2_w 6840082378881123800
      // 697: lload 1
      // 698: lxor
      // 699: pop2
      // 69a: pop
      // 69b: ldc_w "16:!q6w7}5`,{+)`g"
      // 69e: ldc2_w -1583593247062789340
      // 6a1: lload 1
      // 6a2: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6a7: bipush 2
      // 6a8: bipush 1
      // 6a9: dup
      // 6aa: pop2
      // 6ab: anewarray 54
      // 6ae: bipush 1
      // 6af: dup
      // 6b0: pop2
      // 6b1: dup
      // 6b2: bipush 5
      // 6b3: bipush 3
      // 6b4: ishr
      // 6b5: bipush 1
      // 6b6: dup
      // 6b7: pop2
      // 6b8: aload 12
      // 6ba: aastore
      // 6bb: dup
      // 6bc: bipush 4
      // 6bd: bipush 5
      // 6be: ixor
      // 6bf: dup
      // 6c0: dup
      // 6c1: pop2
      // 6c2: aload 11
      // 6c4: ldc2_w -1580822447346584536
      // 6c7: lload 1
      // 6c8: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6cd: aastore
      // 6ce: ldc2_w -1583985098976473487
      // 6d1: lload 1
      // 6d2: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6d7: ldc2_w -1568963627294110986
      // 6da: lload 1
      // 6db: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6e0: aload 11
      // 6e2: ldc2_w -1568568744957516423
      // 6e5: lload 1
      // 6e6: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6eb: ldc2_w -1570888710583981307
      // 6ee: lload 1
      // 6ef: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f4: astore 13
      // 6f6: pop
      // 6f7: aload 3
      // 6f8: ifnull 836
      // 6fb: aload 13
      // 6fd: goto 70a
      // 700: ldc2_w -1570706633727497639
      // 703: lload 1
      // 704: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 709: athrow
      // 70a: ldc2_w -1582904696681838254
      // 70d: lload 1
      // 70e: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 713: ifeq 612
      // 716: aload 13
      // 718: ldc2_w -1582214035882502933
      // 71b: lload 1
      // 71c: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 721: checkcast org/rusherhack/core/setting/Setting
      // 724: astore 14
      // 726: aload 4
      // 728: ldc2_w -1584721842290968636
      // 72b: lload 1
      // 72c: invokedynamic Q (JJ)Lorg/rusherhack/client/impl/Module_B31D24; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 731: invokeinterface org/rusherhack/client/api/feature/module/IModule.equals (Ljava/lang/Object;)Z 2
      // 736: aload 3
      // 737: ifnull 61d
      // 73a: aload 3
      // 73b: ifnull 75e
      // 73e: ifne 612
      // 741: goto 74e
      // 744: ldc2_w -1570706633727497639
      // 747: lload 1
      // 748: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 74d: athrow
      // 74e: aload 4
      // 750: ldc2_w -1584852206798156917
      // 753: lload 1
      // 754: invokedynamic Q (JJ)Lorg/rusherhack/client/impl/Module_1AAE58; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 759: invokeinterface org/rusherhack/client/api/feature/module/IModule.equals (Ljava/lang/Object;)Z 2
      // 75e: ifeq 772
      // 761: aload 3
      // 762: ifnonnull 612
      // 765: goto 772
      // 768: ldc2_w -1570706633727497639
      // 76b: lload 1
      // 76c: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 771: athrow
      // 772: aload 6
      // 774: aload 14
      // 776: ldc2_w -1584792096408235296
      // 779: lload 1
      // 77a: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 77f: astore 15
      // 781: aload 0
      // 782: sipush 9754
      // 785: ldc2_w 4822487589618911801
      // 788: lload 1
      // 789: lxor
      // 78a: pop2
      // 78b: pop
      // 78c: ldc_w "`gkz$y )`g"
      // 78f: ldc2_w -1583593247062789340
      // 792: lload 1
      // 793: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 798: bipush 2
      // 799: bipush 1
      // 79a: dup
      // 79b: pop2
      // 79c: anewarray 54
      // 79f: bipush 1
      // 7a0: dup
      // 7a1: pop2
      // 7a2: dup
      // 7a3: bipush 3
      // 7a4: bipush 4
      // 7a5: iand
      // 7a6: bipush 1
      // 7a7: dup
      // 7a8: pop2
      // 7a9: aload 15
      // 7ab: aastore
      // 7ac: dup
      // 7ad: bipush 2
      // 7ae: bipush 3
      // 7af: ixor
      // 7b0: dup
      // 7b1: dup
      // 7b2: pop2
      // 7b3: aload 14
      // 7b5: ldc2_w -1569231364012685851
      // 7b8: lload 1
      // 7b9: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7be: aastore
      // 7bf: ldc2_w -1583985098976473487
      // 7c2: lload 1
      // 7c3: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7c8: ldc2_w -1568963627294110986
      // 7cb: lload 1
      // 7cc: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7d1: pop
      // 7d2: aload 0
      // 7d3: sipush 27089
      // 7d6: ldc2_w 6840082378881123800
      // 7d9: lload 1
      // 7da: lxor
      // 7db: pop2
      // 7dc: pop
      // 7dd: ldc_w "16:!q6w7}5`,{+)`g"
      // 7e0: ldc2_w -1583593247062789340
      // 7e3: lload 1
      // 7e4: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 7e9: bipush 2
      // 7ea: bipush 1
      // 7eb: dup
      // 7ec: pop2
      // 7ed: anewarray 54
      // 7f0: bipush 1
      // 7f1: dup
      // 7f2: pop2
      // 7f3: dup
      // 7f4: bipush 3
      // 7f5: bipush 4
      // 7f6: iand
      // 7f7: bipush 1
      // 7f8: dup
      // 7f9: pop2
      // 7fa: aload 15
      // 7fc: aastore
      // 7fd: dup
      // 7fe: bipush 3
      // 7ff: bipush 1
      // 800: ishr
      // 801: dup
      // 802: dup
      // 803: pop2
      // 804: aload 14
      // 806: ldc2_w -1580822447346584536
      // 809: lload 1
      // 80a: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 80f: aastore
      // 810: ldc2_w -1583985098976473487
      // 813: lload 1
      // 814: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 819: ldc2_w -1568963627294110986
      // 81c: lload 1
      // 81d: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 822: pop
      // 823: aload 13
      // 825: goto 70a
      // 828: aload 0
      // 829: ldc_w ""
      // 82c: ldc2_w -1568963627294110986
      // 82f: lload 1
      // 830: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 835: pop
      // 836: aload 5
      // 838: goto 490
      // 83b: aload 0
      // 83c: ldc_w ""
      // 83f: ldc2_w -1568963627294110986
      // 842: lload 1
      // 843: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 848: aload 0
      // 849: ldc_w ""
      // 84c: ldc2_w -1568963627294110986
      // 84f: lload 1
      // 850: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 855: aload 0
      // 856: ldc_w ""
      // 859: ldc2_w -1568963627294110986
      // 85c: lload 1
      // 85d: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 862: aload 0
      // 863: sipush 13304
      // 866: ldc2_w 3627926228804542463
      // 869: lload 1
      // 86a: lxor
      // 86b: pop2
      // 86c: pop
      // 86d: ldc_w "f4-a!4 x y z1g"
      // 870: ldc2_w -1583593247062789340
      // 873: lload 1
      // 874: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 879: ldc2_w -1568963627294110986
      // 87c: lload 1
      // 87d: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 882: ldc2_w -1583728973475154610
      // 885: lload 1
      // 886: invokedynamic Q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 88b: ldc2_w -1570635985268179508
      // 88e: lload 1
      // 88f: invokedynamic Ø (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_D0D219; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 894: ldc2_w -1581692756631261039
      // 897: lload 1
      // 898: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/concurrent/CopyOnWriteArrayList; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 89d: ldc2_w -1571556745430338411
      // 8a0: lload 1
      // 8a1: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a6: astore 5
      // 8a8: pop2
      // 8a9: pop2
      // 8aa: aload 5
      // 8ac: ldc2_w -1582904696681838254
      // 8af: lload 1
      // 8b0: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8b5: ifeq b74
      // 8b8: aload 5
      // 8ba: ldc2_w -1582214035882502933
      // 8bd: lload 1
      // 8be: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8c3: checkcast org/rusherhack/client/api/feature/hud/HudElement
      // 8c6: astore 4
      // 8c8: aload 6
      // 8ca: aload 4
      // 8cc: ldc2_w -1584792096408235296
      // 8cf: lload 1
      // 8d0: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8d5: astore 9
      // 8d7: aload 0
      // 8d8: sipush 9754
      // 8db: ldc2_w 4822487589618911801
      // 8de: lload 1
      // 8df: lxor
      // 8e0: pop2
      // 8e1: pop
      // 8e2: ldc_w "`gkz$y )`g"
      // 8e5: ldc2_w -1583593247062789340
      // 8e8: lload 1
      // 8e9: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8ee: bipush 2
      // 8ef: bipush 1
      // 8f0: dup
      // 8f1: pop2
      // 8f2: anewarray 54
      // 8f5: bipush 1
      // 8f6: dup
      // 8f7: pop2
      // 8f8: dup
      // 8f9: bipush 5
      // 8fa: bipush 3
      // 8fb: ishr
      // 8fc: bipush 1
      // 8fd: dup
      // 8fe: pop2
      // 8ff: aload 9
      // 901: aastore
      // 902: dup
      // 903: bipush 3
      // 904: bipush 1
      // 905: ishr
      // 906: dup
      // 907: dup
      // 908: pop2
      // 909: aload 4
      // 90b: ldc2_w -1582960517568807590
      // 90e: lload 1
      // 90f: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 914: aastore
      // 915: ldc2_w -1583985098976473487
      // 918: lload 1
      // 919: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 91e: ldc2_w -1568963627294110986
      // 921: lload 1
      // 922: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 927: pop
      // 928: aload 0
      // 929: sipush 27089
      // 92c: ldc2_w 6840082378881123800
      // 92f: lload 1
      // 930: lxor
      // 931: pop2
      // 932: pop
      // 933: ldc_w "16:!q6w7}5`,{+)`g"
      // 936: ldc2_w -1583593247062789340
      // 939: lload 1
      // 93a: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 93f: bipush 2
      // 940: bipush 1
      // 941: dup
      // 942: pop2
      // 943: anewarray 54
      // 946: bipush 1
      // 947: dup
      // 948: pop2
      // 949: dup
      // 94a: bipush 3
      // 94b: bipush 4
      // 94c: iand
      // 94d: bipush 1
      // 94e: dup
      // 94f: pop2
      // 950: aload 9
      // 952: aastore
      // 953: dup
      // 954: bipush 2
      // 955: bipush 3
      // 956: ixor
      // 957: dup
      // 958: dup
      // 959: pop2
      // 95a: aload 4
      // 95c: ldc2_w -1581819138588670805
      // 95f: lload 1
      // 960: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 965: aastore
      // 966: ldc2_w -1583985098976473487
      // 969: lload 1
      // 96a: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 96f: ldc2_w -1568963627294110986
      // 972: lload 1
      // 973: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 978: aload 4
      // 97a: ldc2_w -1570206589924764166
      // 97d: lload 1
      // 97e: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 983: ldc2_w -1570888710583981307
      // 986: lload 1
      // 987: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 98c: astore 10
      // 98e: aload 3
      // 98f: ifnull b81
      // 992: pop
      // 993: goto 9a0
      // 996: ldc2_w -1570706633727497639
      // 999: lload 1
      // 99a: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99f: athrow
      // 9a0: aload 10
      // 9a2: ldc2_w -1582904696681838254
      // 9a5: lload 1
      // 9a6: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9ab: ifeq b61
      // 9ae: aload 10
      // 9b0: ldc2_w -1582214035882502933
      // 9b3: lload 1
      // 9b4: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9b9: checkcast org/rusherhack/core/setting/Setting
      // 9bc: astore 11
      // 9be: aload 6
      // 9c0: aload 11
      // 9c2: ldc2_w -1584792096408235296
      // 9c5: lload 1
      // 9c6: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9cb: astore 12
      // 9cd: aload 0
      // 9ce: sipush 9754
      // 9d1: ldc2_w 4822487589618911801
      // 9d4: lload 1
      // 9d5: lxor
      // 9d6: pop2
      // 9d7: pop
      // 9d8: ldc_w "`gkz$y )`g"
      // 9db: ldc2_w -1583593247062789340
      // 9de: lload 1
      // 9df: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 9e4: bipush 2
      // 9e5: bipush 1
      // 9e6: dup
      // 9e7: pop2
      // 9e8: anewarray 54
      // 9eb: bipush 1
      // 9ec: dup
      // 9ed: pop2
      // 9ee: dup
      // 9ef: bipush 5
      // 9f0: bipush 3
      // 9f1: ishr
      // 9f2: bipush 1
      // 9f3: dup
      // 9f4: pop2
      // 9f5: aload 12
      // 9f7: aastore
      // 9f8: dup
      // 9f9: bipush 3
      // 9fa: bipush 5
      // 9fb: iand
      // 9fc: dup
      // 9fd: dup
      // 9fe: pop2
      // 9ff: aload 11
      // a01: ldc2_w -1569231364012685851
      // a04: lload 1
      // a05: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a0a: aastore
      // a0b: ldc2_w -1583985098976473487
      // a0e: lload 1
      // a0f: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a14: ldc2_w -1568963627294110986
      // a17: lload 1
      // a18: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1d: pop
      // a1e: aload 0
      // a1f: sipush 27089
      // a22: ldc2_w 6840082378881123800
      // a25: lload 1
      // a26: lxor
      // a27: pop2
      // a28: pop
      // a29: ldc_w "16:!q6w7}5`,{+)`g"
      // a2c: ldc2_w -1583593247062789340
      // a2f: lload 1
      // a30: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a35: bipush 2
      // a36: bipush 1
      // a37: dup
      // a38: pop2
      // a39: anewarray 54
      // a3c: bipush 1
      // a3d: dup
      // a3e: pop2
      // a3f: dup
      // a40: bipush 3
      // a41: bipush 2
      // a42: ishr
      // a43: bipush 1
      // a44: dup
      // a45: pop2
      // a46: aload 12
      // a48: aastore
      // a49: dup
      // a4a: bipush 2
      // a4b: bipush 3
      // a4c: ixor
      // a4d: dup
      // a4e: dup
      // a4f: pop2
      // a50: aload 11
      // a52: ldc2_w -1580822447346584536
      // a55: lload 1
      // a56: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a5b: aastore
      // a5c: ldc2_w -1583985098976473487
      // a5f: lload 1
      // a60: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a65: ldc2_w -1568963627294110986
      // a68: lload 1
      // a69: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a6e: aload 11
      // a70: ldc2_w -1568568744957516423
      // a73: lload 1
      // a74: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a79: ldc2_w -1570888710583981307
      // a7c: lload 1
      // a7d: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a82: astore 13
      // a84: pop
      // a85: aload 13
      // a87: ldc2_w -1582904696681838254
      // a8a: lload 1
      // a8b: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a90: ifeq 9a0
      // a93: aload 13
      // a95: ldc2_w -1582214035882502933
      // a98: lload 1
      // a99: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a9e: checkcast org/rusherhack/core/setting/Setting
      // aa1: astore 14
      // aa3: aload 6
      // aa5: aload 14
      // aa7: ldc2_w -1584792096408235296
      // aaa: lload 1
      // aab: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ab0: astore 15
      // ab2: aload 0
      // ab3: sipush 9754
      // ab6: ldc2_w 4822487589618911801
      // ab9: lload 1
      // aba: lxor
      // abb: pop2
      // abc: pop
      // abd: ldc_w "`gkz$y )`g"
      // ac0: ldc2_w -1583593247062789340
      // ac3: lload 1
      // ac4: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ac9: bipush 2
      // aca: bipush 1
      // acb: dup
      // acc: pop2
      // acd: anewarray 54
      // ad0: bipush 1
      // ad1: dup
      // ad2: pop2
      // ad3: dup
      // ad4: bipush 3
      // ad5: bipush 3
      // ad6: ixor
      // ad7: bipush 1
      // ad8: dup
      // ad9: pop2
      // ada: aload 15
      // adc: aastore
      // add: dup
      // ade: bipush 2
      // adf: bipush 3
      // ae0: ixor
      // ae1: dup
      // ae2: dup
      // ae3: pop2
      // ae4: aload 14
      // ae6: ldc2_w -1569231364012685851
      // ae9: lload 1
      // aea: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // aef: aastore
      // af0: ldc2_w -1583985098976473487
      // af3: lload 1
      // af4: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // af9: ldc2_w -1568963627294110986
      // afc: lload 1
      // afd: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b02: pop
      // b03: aload 0
      // b04: sipush 27089
      // b07: ldc2_w 6840082378881123800
      // b0a: lload 1
      // b0b: lxor
      // b0c: pop2
      // b0d: pop
      // b0e: ldc_w "16:!q6w7}5`,{+)`g"
      // b11: ldc2_w -1583593247062789340
      // b14: lload 1
      // b15: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1a: bipush 2
      // b1b: bipush 1
      // b1c: dup
      // b1d: pop2
      // b1e: anewarray 54
      // b21: bipush 1
      // b22: dup
      // b23: pop2
      // b24: dup
      // b25: bipush 5
      // b26: bipush 3
      // b27: ishr
      // b28: bipush 1
      // b29: dup
      // b2a: pop2
      // b2b: aload 15
      // b2d: aastore
      // b2e: dup
      // b2f: bipush 5
      // b30: bipush 2
      // b31: ishr
      // b32: dup
      // b33: dup
      // b34: pop2
      // b35: aload 14
      // b37: ldc2_w -1580822447346584536
      // b3a: lload 1
      // b3b: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b40: aastore
      // b41: ldc2_w -1583985098976473487
      // b44: lload 1
      // b45: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b4a: ldc2_w -1568963627294110986
      // b4d: lload 1
      // b4e: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b53: pop
      // b54: aload 13
      // b56: aload 3
      // b57: ifnull 9b9
      // b5a: aload 3
      // b5b: ifnull 9a2
      // b5e: goto a87
      // b61: aload 0
      // b62: ldc_w ""
      // b65: ldc2_w -1568963627294110986
      // b68: lload 1
      // b69: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b6e: pop
      // b6f: aload 5
      // b71: goto 8ac
      // b74: aload 0
      // b75: ldc_w ""
      // b78: ldc2_w -1568963627294110986
      // b7b: lload 1
      // b7c: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b81: aload 0
      // b82: ldc_w ""
      // b85: ldc2_w -1568963627294110986
      // b88: lload 1
      // b89: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b8e: aload 0
      // b8f: ldc_w ""
      // b92: ldc2_w -1568963627294110986
      // b95: lload 1
      // b96: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b9b: aload 0
      // b9c: sipush 10896
      // b9f: ldc2_w 442921076165346958
      // ba2: lload 1
      // ba3: lxor
      // ba4: pop2
      // ba5: pop
      // ba6: ldc_w "7ec,z!{2g"
      // ba9: ldc2_w -1583593247062789340
      // bac: lload 1
      // bad: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bb2: ldc2_w -1568963627294110986
      // bb5: lload 1
      // bb6: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bbb: ldc2_w -1583728973475154610
      // bbe: lload 1
      // bbf: invokedynamic Q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bc4: ldc2_w -1585068486335188676
      // bc7: lload 1
      // bc8: invokedynamic Ø (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_00B3D6; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bcd: ldc2_w -1571146893504402400
      // bd0: lload 1
      // bd1: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Iterable; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bd6: ldc2_w -1582254149424012846
      // bd9: lload 1
      // bda: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bdf: astore 5
      // be1: pop2
      // be2: pop2
      // be3: aload 5
      // be5: ldc2_w -1582904696681838254
      // be8: lload 1
      // be9: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bee: ifeq e9c
      // bf1: aload 5
      // bf3: ldc2_w -1582214035882502933
      // bf6: lload 1
      // bf7: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bfc: checkcast org/rusherhack/client/api/feature/window/Window
      // bff: astore 4
      // c01: aload 6
      // c03: aload 4
      // c05: ldc2_w -1584792096408235296
      // c08: lload 1
      // c09: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c0e: astore 9
      // c10: aload 0
      // c11: sipush 9754
      // c14: ldc2_w 4822487589618911801
      // c17: lload 1
      // c18: lxor
      // c19: pop2
      // c1a: pop
      // c1b: ldc_w "`gkz$y )`g"
      // c1e: ldc2_w -1583593247062789340
      // c21: lload 1
      // c22: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c27: bipush 2
      // c28: bipush 1
      // c29: dup
      // c2a: pop2
      // c2b: anewarray 54
      // c2e: bipush 1
      // c2f: dup
      // c30: pop2
      // c31: dup
      // c32: bipush 5
      // c33: bipush 3
      // c34: ishr
      // c35: bipush 1
      // c36: dup
      // c37: pop2
      // c38: aload 9
      // c3a: aastore
      // c3b: dup
      // c3c: bipush 5
      // c3d: bipush 2
      // c3e: ishr
      // c3f: dup
      // c40: dup
      // c41: pop2
      // c42: aload 4
      // c44: ldc2_w -1582760666408221380
      // c47: lload 1
      // c48: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c4d: aastore
      // c4e: ldc2_w -1583985098976473487
      // c51: lload 1
      // c52: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c57: ldc2_w -1568963627294110986
      // c5a: lload 1
      // c5b: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c60: pop
      // c61: aload 0
      // c62: sipush 27089
      // c65: ldc2_w 6840082378881123800
      // c68: lload 1
      // c69: lxor
      // c6a: pop2
      // c6b: pop
      // c6c: ldc_w "16:!q6w7}5`,{+)`g"
      // c6f: ldc2_w -1583593247062789340
      // c72: lload 1
      // c73: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c78: bipush 2
      // c79: bipush 1
      // c7a: dup
      // c7b: pop2
      // c7c: anewarray 54
      // c7f: bipush 1
      // c80: dup
      // c81: pop2
      // c82: dup
      // c83: bipush 3
      // c84: bipush 3
      // c85: ixor
      // c86: bipush 1
      // c87: dup
      // c88: pop2
      // c89: aload 9
      // c8b: aastore
      // c8c: dup
      // c8d: bipush 2
      // c8e: bipush 3
      // c8f: ixor
      // c90: dup
      // c91: dup
      // c92: pop2
      // c93: aload 4
      // c95: ldc2_w -1585030591748944919
      // c98: lload 1
      // c99: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9e: aastore
      // c9f: ldc2_w -1583985098976473487
      // ca2: lload 1
      // ca3: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ca8: ldc2_w -1568963627294110986
      // cab: lload 1
      // cac: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cb1: aload 4
      // cb3: ldc2_w -1569542604056902628
      // cb6: lload 1
      // cb7: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cbc: ldc2_w -1570888710583981307
      // cbf: lload 1
      // cc0: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cc5: astore 10
      // cc7: pop
      // cc8: aload 10
      // cca: ldc2_w -1582904696681838254
      // ccd: lload 1
      // cce: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cd3: ifeq e89
      // cd6: aload 10
      // cd8: ldc2_w -1582214035882502933
      // cdb: lload 1
      // cdc: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ce1: checkcast org/rusherhack/core/setting/Setting
      // ce4: astore 11
      // ce6: aload 6
      // ce8: aload 11
      // cea: ldc2_w -1584792096408235296
      // ced: lload 1
      // cee: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // cf3: astore 12
      // cf5: aload 0
      // cf6: sipush 9754
      // cf9: ldc2_w 4822487589618911801
      // cfc: lload 1
      // cfd: lxor
      // cfe: pop2
      // cff: pop
      // d00: ldc_w "`gkz$y )`g"
      // d03: ldc2_w -1583593247062789340
      // d06: lload 1
      // d07: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d0c: bipush 2
      // d0d: bipush 1
      // d0e: dup
      // d0f: pop2
      // d10: anewarray 54
      // d13: bipush 1
      // d14: dup
      // d15: pop2
      // d16: dup
      // d17: bipush 2
      // d18: bipush 5
      // d19: iand
      // d1a: bipush 1
      // d1b: dup
      // d1c: pop2
      // d1d: aload 12
      // d1f: aastore
      // d20: dup
      // d21: bipush 2
      // d22: bipush 3
      // d23: ixor
      // d24: dup
      // d25: dup
      // d26: pop2
      // d27: aload 11
      // d29: ldc2_w -1569231364012685851
      // d2c: lload 1
      // d2d: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d32: aastore
      // d33: ldc2_w -1583985098976473487
      // d36: lload 1
      // d37: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d3c: ldc2_w -1568963627294110986
      // d3f: lload 1
      // d40: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d45: pop
      // d46: aload 0
      // d47: sipush 27089
      // d4a: ldc2_w 6840082378881123800
      // d4d: lload 1
      // d4e: lxor
      // d4f: pop2
      // d50: pop
      // d51: ldc_w "16:!q6w7}5`,{+)`g"
      // d54: ldc2_w -1583593247062789340
      // d57: lload 1
      // d58: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d5d: bipush 2
      // d5e: bipush 1
      // d5f: dup
      // d60: pop2
      // d61: anewarray 54
      // d64: bipush 1
      // d65: dup
      // d66: pop2
      // d67: dup
      // d68: bipush 5
      // d69: bipush 3
      // d6a: ishr
      // d6b: bipush 1
      // d6c: dup
      // d6d: pop2
      // d6e: aload 12
      // d70: aastore
      // d71: dup
      // d72: bipush 2
      // d73: bipush 3
      // d74: ixor
      // d75: dup
      // d76: dup
      // d77: pop2
      // d78: aload 11
      // d7a: ldc2_w -1580822447346584536
      // d7d: lload 1
      // d7e: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d83: aastore
      // d84: ldc2_w -1583985098976473487
      // d87: lload 1
      // d88: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d8d: ldc2_w -1568963627294110986
      // d90: lload 1
      // d91: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d96: aload 11
      // d98: ldc2_w -1568568744957516423
      // d9b: lload 1
      // d9c: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // da1: ldc2_w -1570888710583981307
      // da4: lload 1
      // da5: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/util/Iterator; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // daa: astore 13
      // dac: pop
      // dad: aload 13
      // daf: ldc2_w -1582904696681838254
      // db2: lload 1
      // db3: invokedynamic Ø (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // db8: ifeq cc8
      // dbb: aload 13
      // dbd: ldc2_w -1582214035882502933
      // dc0: lload 1
      // dc1: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dc6: checkcast org/rusherhack/core/setting/Setting
      // dc9: astore 14
      // dcb: aload 6
      // dcd: aload 14
      // dcf: ldc2_w -1584792096408235296
      // dd2: lload 1
      // dd3: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // dd8: astore 15
      // dda: aload 0
      // ddb: sipush 9754
      // dde: ldc2_w 4822487589618911801
      // de1: lload 1
      // de2: lxor
      // de3: pop2
      // de4: pop
      // de5: ldc_w "`gkz$y )`g"
      // de8: ldc2_w -1583593247062789340
      // deb: lload 1
      // dec: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // df1: bipush 2
      // df2: bipush 1
      // df3: dup
      // df4: pop2
      // df5: anewarray 54
      // df8: bipush 1
      // df9: dup
      // dfa: pop2
      // dfb: dup
      // dfc: bipush 3
      // dfd: bipush 2
      // dfe: ishr
      // dff: bipush 1
      // e00: dup
      // e01: pop2
      // e02: aload 15
      // e04: aastore
      // e05: dup
      // e06: bipush 5
      // e07: bipush 2
      // e08: ishr
      // e09: dup
      // e0a: dup
      // e0b: pop2
      // e0c: aload 14
      // e0e: ldc2_w -1569231364012685851
      // e11: lload 1
      // e12: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e17: aastore
      // e18: ldc2_w -1583985098976473487
      // e1b: lload 1
      // e1c: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e21: ldc2_w -1568963627294110986
      // e24: lload 1
      // e25: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e2a: pop
      // e2b: aload 0
      // e2c: sipush 27089
      // e2f: ldc2_w 6840082378881123800
      // e32: lload 1
      // e33: lxor
      // e34: pop2
      // e35: pop
      // e36: ldc_w "16:!q6w7}5`,{+)`g"
      // e39: ldc2_w -1583593247062789340
      // e3c: lload 1
      // e3d: invokedynamic ä (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e42: bipush 2
      // e43: bipush 1
      // e44: dup
      // e45: pop2
      // e46: anewarray 54
      // e49: bipush 1
      // e4a: dup
      // e4b: pop2
      // e4c: dup
      // e4d: bipush 2
      // e4e: bipush 5
      // e4f: iand
      // e50: bipush 1
      // e51: dup
      // e52: pop2
      // e53: aload 15
      // e55: aastore
      // e56: dup
      // e57: bipush 3
      // e58: bipush 1
      // e59: ishr
      // e5a: dup
      // e5b: dup
      // e5c: pop2
      // e5d: aload 14
      // e5f: ldc2_w -1580822447346584536
      // e62: lload 1
      // e63: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e68: aastore
      // e69: ldc2_w -1583985098976473487
      // e6c: lload 1
      // e6d: invokedynamic ä (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e72: ldc2_w -1568963627294110986
      // e75: lload 1
      // e76: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e7b: pop
      // e7c: aload 13
      // e7e: aload 3
      // e7f: ifnull ce1
      // e82: aload 3
      // e83: ifnull cca
      // e86: goto daf
      // e89: aload 0
      // e8a: ldc_w ""
      // e8d: ldc2_w -1568963627294110986
      // e90: lload 1
      // e91: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/util/StringJoiner; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // e96: pop
      // e97: aload 5
      // e99: goto be5
      // e9c: new java/io/FileWriter
      // e9f: dup
      // ea0: aload 8
      // ea2: bipush 3
      // ea3: bipush 3
      // ea4: ixor
      // ea5: bipush 1
      // ea6: dup
      // ea7: pop2
      // ea8: invokespecial java/io/FileWriter.<init> (Ljava/io/File;Z)V
      // eab: astore 5
      // ead: aload 5
      // eaf: aload 0
      // eb0: ldc2_w -1581569783210537131
      // eb3: lload 1
      // eb4: invokedynamic Ø (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // eb9: ldc2_w -1584371465172437986
      // ebc: lload 1
      // ebd: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ec2: aload 5
      // ec4: ldc2_w -1582430689159090689
      // ec7: lload 1
      // ec8: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ecd: return
      // ece: astore 4
      // ed0: aload 5
      // ed2: ldc2_w -1582430689159090689
      // ed5: lload 1
      // ed6: invokedynamic Ø (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // edb: aload 4
      // edd: aload 3
      // ede: ifnonnull ef1
      // ee1: astore 9
      // ee3: aload 4
      // ee5: dup
      // ee6: aload 9
      // ee8: ldc2_w -1569783520343522312
      // eeb: lload 1
      // eec: invokedynamic Ø (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_201A79.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // ef1: athrow
      // ef2: astore 5
      // ef4: new java/lang/RuntimeException
      // ef7: dup
      // ef8: aload 5
      // efa: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/Throwable;)V
      // efd: athrow
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 17942;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_201A79", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_201A79" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (i[var4] != null) {
         return var4;
      } else {
         Object var5 = h[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 52;
               case 1 -> 51;
               case 2 -> 47;
               case 3 -> 44;
               case 4 -> 13;
               case 5 -> 23;
               case 6 -> 32;
               case 7 -> 21;
               case 8 -> 54;
               case 9 -> 42;
               case 10 -> 11;
               case 11 -> 22;
               case 12 -> 24;
               case 13 -> 63;
               case 14 -> 17;
               case 15 -> 25;
               case 16 -> 46;
               case 17 -> 0;
               case 18 -> 16;
               case 19 -> 59;
               case 20 -> 56;
               case 21 -> 20;
               case 22 -> 41;
               case 23 -> 10;
               case 24 -> 61;
               case 25 -> 57;
               case 26 -> 34;
               case 27 -> 45;
               case 28 -> 49;
               case 29 -> 40;
               case 30 -> 5;
               case 31 -> 3;
               case 32 -> 2;
               case 33 -> 37;
               case 34 -> 27;
               case 35 -> 19;
               case 36 -> 50;
               case 37 -> 33;
               case 38 -> 55;
               case 39 -> 38;
               case 40 -> 12;
               case 41 -> 18;
               case 42 -> 6;
               case 43 -> 58;
               case 44 -> 62;
               case 45 -> 48;
               case 46 -> 4;
               case 47 -> 31;
               case 48 -> 43;
               case 49 -> 36;
               case 50 -> 60;
               case 51 -> 35;
               case 52 -> 9;
               case 53 -> 15;
               case 54 -> 26;
               case 55 -> 53;
               case 56 -> 7;
               case 57 -> 39;
               case 58 -> 14;
               case 59 -> 8;
               case 60 -> 30;
               case 61 -> 1;
               case 62 -> 28;
               default -> 29;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      h[0] = "\u001dZ\u001ax\u0012s\u0001@\u0018$\bg\u0011CS5\fo\u0017F\txп";
      h[1] = "<\u0006rw:A9IB\u007fxM";
      h[2] = "x\u00187c\"\td\u00025?8\u001dt\u0001~.<\u0015r\u0004$c1\f~D%$~9{\u000f=(>\bU\u000b#(";
      h[3] = "Q&\u0017\u001a^\rZ)\u0006U#\u0015I.\u000f\u001c";
      h[4] = "#\u0014\u0015(\f7?\u000e\u0017t\u0016#/\r\\e\u00110)H\u0001c\n6%\b\u0015(-'8\u0012\u001bh\u0019";
      h[5] = boolean.class;
      i[5] = "java/lang/Boolean";
      h[6] = "RYi(\u0003\u0019NCkt\u0019\r^@ e\u001d\u0005XEz(\u0018\u0001MG Ə";
      h[7] = "W\u001fu\u0015m]~&i\u000fo\u0001d2y\f$\u0010c!\u007fIy\u0016x's\tm]_6n\u0013c\u001dkh";
      h[8] = "TkJ\u0004sIHqHXi]Xr\u0003ImU^wY\u0004hQKu\u0003ԥ";
      h[9] = ";/\u001e\\\u000ea0 \u000f\u0013te#!\u001f\\Ba4";
      h[10] = "\u0017UrJ_0>lnP]l$x~S\u0016}#kx\u0016K{8mtV_0\u001f|iLQp+\"";
      h[11] = void.class;
      i[11] = "java/lang/Void";
      h[12] = "8Dzdl~$^x8vj4]3)qy2\u0018n/j\u007f>XzdP~:Tx8Mn#Bt$y";
      h[13] = "'\u0000U\u0002\u0011T,\u000fDMqM \u0003F\u0011";
      h[14] = "\u000bV\u0015\u0015z[\u0007^\u0014^3S\u001bV\u0016\u0015WG\u0007W7YwQ\u000bM";
      h[15] = "\u0018%G$\u00061\u0014-FoO9\b%D$+-\u0014$kx\u0013?\u0002";
      h[16] = "9X3cI[5P2(\u0000S)X0cdG5Y\u001b!KY?Y*";
      h[17] = "s3l\u0006bix<}I\u0003gs7y\u0013";
      h[18] = ".\u0007 \u0011|Q0\u000f:^\u001bP!\u00147\u0004=V";
      h[19] = "mu\u0015E\u0003;s}\u000f\na't`";
      h[20] = "Jz9\u001dR'V`;AH3FcpPO @&-VT&Lf9\u001de<Pe\rVT&Lf9";
      h[21] = "zqV\u0011y\u0002\u000fQ]\u001ehMrIN\u0019a\u0004\u001a";
      h[22] = "4s+-jI?|:b\u0007I?a.";
      h[23] = "2p! \bw9\u007f0odt7}2 H";
      h[24] = "H\u0011\u001bk\u0013*C\u001e\n$x(W\u001d";
      h[25] = "_1[7\u0017YC+Yk\rMS(\u0012z\n^UmUw\u0011IB%]z\u0000_\u001e\nrx\bIT";
      h[26] = "8%\u001e-Tz3*\u000fb9~36;)\u000bc7*\u000b)";
      h[27] = "EvGL8}YlE\u0010\"iIo\u000e\u0001%zO*I\f>mXbA\u0001/{\u0004Mr\u0007,mXaN\u0001/iHhE";
      h[28] = "\t\u0002\r48l\fM=<z`4\u0011\u0012!sw";
      h[29] = "Gd8@,/[~:\u001c6;K}q\r23Mx+@77XzqՉ";
      h[30] = "\u001d3\u00009A\u0017\u0003;\u001av\f\r\u00191\u0003*\u001d\u0007\u0019&X\u001b\u0000\u0012\u000e\u001d\u0018\u000f\u001d\u000b\u000377*\u001d\u0003\u000e\u001e\u001f+\u001b";
      h[31] = "O*N\u0018$.S0LD>:C3\u0007U:2E6]\u0018?6P4\u0007Җ";
      h[32] = "\u0016'\u000fAIM\b/\u0015\u000e4L\u000e/\u0017G-W\u0015(\u001cR";
      h[33] = ";`F\u00072@'zD[(T7y\u000fJ,\\1|U\u0007!E=<GL!A!`D\u00077\\:vN^nb=|EF7";
      h[34] = "b\u0017u\u0006\u007fO~\rwZe[n\u000e<KaSh\u000bf\u0006dW}\t<Ǚ";
      h[35] = "\u0018h)o\u0014q\u0013g8 si\u0017{>lVx";
      h[36] = "\nw\u0018\tOz\u0016m\u001aUUn\u0006nQDQf\u0000k\u000b\tTb\u0015iQ҅";
      h[37] = "\u001dn8<(C\u0001t:`2W\u0011wqq6_\u0017r+<;F\u001b2*{tF\u0013r:~tf\u0013r:~\u0018W\u0001y";
      h[38] = "g*w~=T{0u\"'@k3>3#Hm6d~&Lx4>#";
      h[39] = "\u0004!~:G7\u001a)du!#\u001d(E:\u0019";
      h[40] = "\u001b3s;f\u000e\u0007)qg|\u001a\u0017*:vx\u0012\u0011/`;u\u000b\u001doa|:\u000b\u0015/qy:+\u0015/qy\\\u001a\u001a%xpf9\u00152q";
      h[41] = "~D\u001aM\u0012*b^\u0018\u0011\b>r]S\u0000\f6tX\tM\u0001/x\u0018\u001b\u0006\u0001+dD\u0018M\r0uC\u0011\u0006N\u0012~R\b\u000f\u0005\u001cpB\u0018\u0004\u000f-h";
      h[42] = "I+\u0007[\btU1\u0005\u0007\u0012`E2N\u0016\u0016hC7\u0014[\u0013lV5N˴";
      h[43] = ".bsO&\u0002[Bx@7M:LsK3\u0017N";
      h[44] = "P\u0014I4z'L\u000eKh`3\\\r\u0000yd;Z\bZ4i\"VH[s&:J\u0002\u0000R}6w\u0007@~d7M$Oim";
      h[45] = "\u0018p\u001agl-\u0004j\u0018;v9\u0014iS*r1\u0012l\tg\u007f(\u001e,\u001b,\u007f,\u0002p\u0018gv-\u0013,5<z\u001d\u001bg\u0010,p,";
      h[46] = "J\\#lffVF!0|rFEj!xz@@0l}~UBjő";
      h[47] = "'\u000b?CvX;\u0011=\u001flL+\u0012v\u000ek_-W-\u0019mA;W\u0011\"QY!\u0015+";
      h[48] = "R&V]\u0016\u0014N<T\u0001\f\u0000^?\u001f\u0010\u000b\u0013XzW\u0016\u0005\u0015H&T]-'X5E\u0006\u0016\u0004~;_\u0015\r\u0006H&P\u0011\b\u0004";
      h[49] = "/_ G$G3E\"\u001b>S#Fi\n9@%\u0003!\f7F5_\"G\u001ft%L3\u001c$W";
      h[50] = "'QAcS\u001d;KC?I\t+H\b.M\u0001-MRc@\u0018!\r@(@\u001c=QCcL\u0007,VJ(\u000f%'GS!D";
      h[51] = "\\\u001fZYC}@\u0005X\u0005YiP\u0006\u0013\u0014]aV\u0003IYXeC\u0001\u0013ҏ";
      h[52] = "\u0002ji>\u0012\u0013\u001epkb\b\u0007\u000es s\f\u000f\bvz>\u0001\u0016\u00046m\u007f\u000e\u0000\u0004\u007f Z\u0013\t\u0003[a~\u0006\u000f\nm|q\u0014\u000f\u0002v";
      h[53] = "su\u001bbJl\u007f}\u001a)\u0003dcu\u0018bjp\u007ft";
      h[54] = "0S\u0000Y18,I\u0002\u0005+,<JI\u0014,?:\u000f\u0004\u0018. >O\u0003Y\u0000\"2L\u0006\u0019'\u0000>O\u0006\u0010&?";
      h[55] = "unJ\u0001p\ritH]j\u0019yw\u0003Lm\n\u007f2N@o\u0015{rI\u0001C\u001aih_Na\fYs@Bc\u0016~";
      h[56] = "FO-^t=3o&QerNw5Vl;&";
      h[57] = "==\u0014\u001cg4#5\u000eS/49?\u0016\u0014&/y\u001f\r\u0013:4:9\u0010";
      h[58] = "l\n?b\u0010zp\u0010=>\nn`\u0013v/\r}fV;#\u000fbb\u0016<b!`n\u00159\"\u0006Kb\f9";
      h[59] = "&\u0019<\u001b8|:\u0003>G\"h*\u0000uV%{,E8Z'd(\u0005?\u001b\tf$\u0006:[.\\=\u00027F";
      h[60] = "\u000bMX\u001dD}\u0015EBR.i\u0015I";
      h[61] = "q\u001fdC$Mr\u0013w\fCWh\nsL~";
      h[62] = "Cf\u0006m]T]n\u001c\"<CCb\u0013x\u0000";
      h[63] = "d\u0012\u001fu1Kh\u001a\u001e>xCt\u0012\u001cu%Pu\u0018\u00136xnt\u0012\u001c\f$Ms\u0018\u0000";
      h[64] = "\u00156{\u0001og\t,y]us\u0019/2Lr`\u001fjp@zu\u0013*{\u0001Q}\u001d#y]";
      h[65] = "[\u000593[)G\u001f;oA=W\u001cp~E5Q\u0019*3Ѱ";
      h[66] = "FT\u0005\u001c3lZN\u0007@)xJMLQ.kL\b\u000e]&~@H\u0005\u001c\bUFA";
      h[67] = "x1V\u0004_\u0014\r\u0011]\u000bN[l\u001fV\u0000J\u0001\u0018";
      h[68] = "0\u0018\u0003{Fp5W\"h\u0001m?\u000b";
      h[69] = "\u000bRQNIw\u000fET\u0011w8\u0013V\u0014\u001dw}\u0005\u0007Y@\u0007z\u0005P\u0002pGz\u000eMW\u001c\u0015~VYh";
      h[70] = "{8P\u0019\u000b&i?\u0001\u0013qvg;-\u0016\nan.\u00101\u0018|gG[\u001bA(:7\\\u001b\u0016s\n";
      h[71] = ".\u000e*t,d\u007fAk\u0015Ԯ\u0000 G.+*8}\u001b+q\u0011";
      h[72] = "d\u0001fMeBm\u0014f\t\u001b\u0015i\u0002ZP`\u0002`\u0017gwr\u001fi~,]+K4\u000e+]|\u0010\u0004";
      h[73] = "\u001bJ,t\"0\tM}~X`\u0007I[s=bj\u000fq*i?\u001a\bq}2\u000f";
      h[74] = "\u0018\u000fE*<0D\r\u001az\u0004#\u0013O6*\u007f'\u0004R\u0002;e+\u00183@+4}NCG+c&~";
      h[75] = "#\u001f/\n/~rPnkă\u001a.\u0016o\u0017jyt\u00004\u001b\u0012";
      h[76] = "Vj==`hAx*#\f¥.{.5~>\u0014l<\"`";
      h[77] = "l7\u001b2k\u001a3p\u0015?$h:c\u0015\u0011x\u0001)s\u00132nh9e\u0005e)T,l\u0019d\u0015";
      h[78] = "V:>\u0005\u0017}\u0011z \u0007'±/9!\u0004Cr\u0010~a\u001aA";
      h[79] = "\u001c\u000b<G\u0007XG\b Zbҙ!\u0012%F\u001e\u001d\u0019\u001b0FZc\u001b\u001ej\u0007R\u0013\u001c\u001e=\\b";
      h[80] = "b~\u001b7XUb$H$Ld4)\b\u0004N\u00052?\u00196*]`*D&\u0015Z9<\u0015)*";
      h[81] = "0\u0006 wQJ%\u000f<vm\u0018;\u0017\u0001$\u0006\u0016\\Tpq\u0014\u000f&\\,+\u0015\u0017\\]q*\u0017I0\u000fur\u0003v";
      h[82] = "W\u0002\u0001b\u000f|\n\u0006\u0010}7ԁmD\u0002{Q\u007fS\u001d\u001fv\n\u0000";
      h[83] = "K^@A\f|\u0014\u0019NLC\u000e\u001d\nNg\u0015k\u0017\u000eT@>g\u000e\u000e2\u0015Ha\b\u0015\u0003\u0015\u00122\u001b\u00012\u0015Nb\u0017YM\u0011\u001f4\n\u001b2";
      h[84] = "N/R7\u000b\u0002\u0010;\u0005<0Եr|^bH\u000eM|]d[n";
      h[85] = "\tbt8pnY,6/\t;T~\u0010-n*Uh4&\thT\"ygyoTu\"W83Gs1mm8Q~Hg45B-$50mV\u0012";
      h[86] = "\u001ej_o\u00191\u0017>]hr \u00186Y:50qiY5\u0014!O0D8O^\u001ej_o\u00191\u0017>]hr";
      h[87] = ";\u0002\f@+\n;X_S?;mU\u001fv8@z\\\nK\u001fRgUc\u00005\u000b3\b\u0013\u00075\\h8";
      h[88] = "aE9J}.1\u000b{]\u0004{<Y]_cj=OyT\u0004(<\u00054\u0015t/<Ro%>~`\u00045U9~7_\u0005\u00159u*\niG=->5";
      h[89] = "h\\)-\u0019\u007fo\\~v)s5t~cDu\u0019Ybq)5>\u0000(,Y2>Ws\u001c";
      h[90] = "\b820\u0012k\n{'o\u007f<\u0019~\u0013<\u0003>\u001be\"4\u0012(tn39EoH{:%DS";
      h[91] = "tW@$%@sW\u0017\u007f\u0015^)A\u0015|i0tW@$%@sW\u0017\u007f\u0015\t'D\u000f|+Z VAm\u0015\n\"\u000bA%e\r\"\\\u001a\u0015";
      h[92] = "a\u001e\nf\u0018'0QK\u0007ϭCa\u001e\nf\u0018'0QK";
      h[93] = "qt\u0003F\u000eJcsRLt\u001amwyA\b\u0018olHYt\t:aWEL\u000byt\b(";
      h[94] = "W\u0003\u001d_c%\n\u001bEN\u001b3nFI\u001f*/\u001eAIHq\u001fT\u0010\u0015\u001e+oS\u0010BE\u001b";
      h[95] = "j3\u001aO_\f7s\u001aQ\u001b0=t\u0001X'\tmd\tXI\noj\u001cA'\tnr\u0014E\u001bT.r\n\u0001'";
      h[96] = ":H\u001c\u0010\u0012CaK\u0000\rwӜ\u0007\u000b\u0007\u001f\f@{V\u0003\u000e\u0013x6AF\u000e\u000eDf\u000f\u0004\u0019wH:V\u0000^\u001b\u001a>\u000e\u0014a";
      h[97] = "Z\u0015 \b3[^\u0002%W\r\u0000\\\u0017b[\r[\u0005\u0017c\ta\t\u0001Ow6";
      h[98] = "[rS%4>\u0001(\u0014>T6]`SB?<\f(];0;Lh/";
      h[99] = "C\u000b?l\n\u0012E\u0018>ksMX\u0005+8\u000fK^h:3\u000fKD\u0006`iHP$";
      h[100] = "\u000f{El)B^4\u0004\rԸ&]:S|m\u001c\u001ec[`y";
      h[101] = "B0/\u0002Lq\u0013\u007fncʙ\u0015\u0010-<\\\u001deK9c\u0005";
      h[102] = "\u000b{BCh\u001f\f{\u0015\u0018X\u0015\\o\u0016\u001b3\u00021v\u0014\u001f(\u0003_oL\u001b9oPq\u001f\u00024\u0001I)\u001b\u0013XU]'CB(R]p\u0018r";
      h[103] = "\u001a+\u0000,|5\u001c&\u0014m\u000e7\u001a<>-r9\u0010&\u0002U5%\u0015&\u0006kl8\u0018}yl56G+Fkl \u0016$y";
      h[104] = "1T4<SSk\u000es'3]3M\u000e6CAZ\r59UBdT(4\u000e=";
      h[105] = "\u0005\u00195]\u00191\u0001\u0018\"\u0018#\"\u0016\u000f\u0003\u0003X5\u001f\u001a>$J(\u0016su\u000e\u0013|K\u0003r\u000eD'{";
      h[106] = "V\u0005/Lh\\\n\u0007p\u001cPO]E\\@+XTPag9E]9*M`\u0011\u0000I-M7J0";
      h[107] = "(yX\u001e*,$8T\f\u0010?\"(X\u0012}\u001a9!\\n)86z]\u001er,i#1Um6>:\u000f\fp;eE";
      h[108] = "\u001byVy\u001aG\u001d~\u000f wH\u000eyk(\u0019J\u0019hW.\u001ad\u000et1\u007f\u001b\u0017R5Ax\u001b@\t\u0005";
      h[109] = "##7R%)!`\"\rH~2e\u001b^-|_#1\u0007y!/$1P\"\u0011";
      h[110] = "Npz\u0006\u001cD\\}|QmS\\e\u001cP\u0003QKt V\u0000\u007f\\hF\u0007\u0001\f\u0000)6\u0000\u0001[[\u0019";
      h[111] = "\\\u001d\n\u0012{\u001e\n\u0006\u0004\r#\"\b\u000e\u001a\u00139\"_\u0018PEsRX\u0018\u0007\u001eC\u001b\f\u000b\u001f\u001d}H\u000b\u0019Q\fC\u0012X\u0013\u001aK/@\\K\u000et";
      h[112] = "R\tc\u000b\u0014\u001eG\u0000\u007f\n(KR\u000e\u000fZD\u001e\u0006\u0010vUC^Fb4LJDA\\mQG\u001f>";
      h[113] = "7w\u0018C?\u007f4:P\u001b-\u001ee,\u000f\u0007=\u001e>u\u000f\u0006orlqW\u0012P";
      h[114] = "\u001dmx9:\u0006ZfcaQӍafbikD]skujx";
      h[115] = "c66EENcleVQ\u007f5a%sZ\u00041v8GK\u001e=jY\u0005[Ok<)\u0002[\u00180\f";
      h[116] = "\u0017M\u001fl+5H\u0019\u0013kjOH\u0018\u001cO.(H*\u0019l)\"TuZg?)VE_<+&CuZ2%pA\u0014Y\u007fm(Su";
      h[117] = ";o>%\u0016\u0000*h~fh\u000f&u[q\u0014\u001c*oogh\f e: T\u0019)y;\u001c";
      h[118] = "m(0\"'a0,!=\u001fr:)\u00024dv-46%~z1Ut5/,g%s5xwW";
      h[119] = "9\rR\b\"/gNI\u000fK/?\u0017C1q%fC\u001eAv%1\u0018.";
      h[120] = "\bs\u0012t\u0014\r\u000b&@\u007fzX\u0014dn`\u0001\\\u0003yZq\u001bP\u001f\u0018\u0018aJ\u0006Ih\u001fa\u001d]y";
      h[121] = "uo}=\u001e|qnjx$ofyKo_kqd\u007f~Egm\u0005=n\u00141;u:nCj\u000b";
      h[122] = ">Ay\u0001Y\u0005d_=\u0018h\u0011cR\u0005\u0007\u000e\u001fkS%fY\u001fqO9\\\f\u0014gB@";
      h[123] = "\u0013Q\u0004CpP\u0015\f\u001aF\u0010-pTX\u0014v\u0013\bAQ\u000b/n";
      h[124] = "R`/YO\u0012U{:\u0012q\u001cWl_B\u0017J\n{%I\u0011\u001eP\u0000o\u0015\u0016\u000f\u0004l=\u0011N\u001b;";
      h[125] = "\u0000\u00115wpu\u000eN6n\u0015n\u0002{4ntt\n rx%#UPuxrxe";
      h[126] = "z;jP\fd'?{O4w-:JBPe-F\u007fG\b 2?p@H`@";
      h[127] = "\u0005\u00036DjrTLw%£\u0016\u001c\u001ezY6{\u0015\u0012.OW";
      h[128] = "\u0012U.I\u0010UOQ?V(FET\u001c_F@UL,lAMUEPYD\u0015\u0010Z)VCUP(";
      h[129] = "!R\u0015F#\u0012{DNJ[\u001e*VfW2\r:PEA[\u0016$D\u0015Ce\u00107E\u0012:";
      h[130] = "3*\u0017_t\u0019gh\u0018\u000b~dEI;!\u0018]2n\u001d\u0019b\u0002fb\u001aX";
      h[131] = "%\u001el\u0002x4#\u00195[\u0015;0\u001eG_n,9\u000bzx|10b1R%em\u00126Rr>]";
      h[132] = "wspq\u0010Z'=2fi\u000f*oL$\u0005Vw3<#\u0005\u0001,\u0003&xVW=y-~\u0002\rF3qy\u0013Y*au!\u0007f";
      h[133] = "!_.\u001bmZ4V2\u001aQ\u00071Y8H-\u000174)C-\u0001-Zs\u0019j\u001aM";
      h[134] = "\u0000#\u001c\u0019JBQl]x£&\b3\u0005B\u0017\u0018\u000en\u001bGw";
      h[135] = "/\u0002s\u0001\u0012yt\u0001o\u001cw+\u0012Ev\u0011\u000bz+Jr\u001f\u0011B,\u0018t\fO{#\u001cz\u0016w";
      h[136] = "0tT\u0011 Tm(QK\u001bĂU FC!Pi5O_ l";
      h[137] = "]#\u0012k\u0002PBr\u0007.>PZb+<wB\\s\f.>CK\"R GLLb\u0012RUD\u001b&\u0018+ZC[fj9R\u0014\u001fl\u00136UT_\u001e";
      h[138] = "j\u0010\u0016\fa>4\u0004A\u0007ZȽVC\u001aY\"2iC\u0019_1RfA@\u001ce>4E\u0018\bZ";
      h[139] = "))wtT\u001b< h-)\u00021|`{U\u00047\u0011qpU\u0004-\u007f+*\u0012\u001fM";
      h[140] = "sy\u001f\u001a\u0003,o;\u000e\u0013b}dw9\u0019\u000fwdm\b\u0006b~bgNA^kk{O}";
      h[141] = "0H\"Pt\u000emL3OL\u001dgI\u0007V&)gI J*\u001dq50@ H6\t%I<I\n";
      h[142] = "Z\u001c$T\u0018c\u000fC5X\u0001\f\fL-D\u001ae\u001fL\u0010X\u0006p\nQ\u000fH\u001bpc\u0018wE\u00052\u001c\u001c&\u0013\u0018pc\u001a6K\u0006s]C+F]\fX\\)O\u001f2\u0001A$\u0014``\bMq\u0015\\u\u0001Qp)";
      h[143] = "4\u000f\\@CZ+^I\u0005\u007fM#N$\u0012\u0013\u001ev@]\u001d\u0014^62O\u0015C\u001a<K@\u0012\u0003ZN";
      h[144] = "/x>\ti8(c+BW6*tNB;ow(>E;8,\u0018~E0%yt,Ah1F";
      h[145] = "\b;H\u0005WJ\u0001.HA)\u001d\u00058~\u0010L\u001fh~TI\u0018B\u0018yT\u001eCr";
      h[146] = "|d{K%lnc*A_<`g\u0011H#/l}%^_?fwp\u0019c*okq%";
      h[147] = "\u001f,R!\nONc\u0013@ŕ+\b:^|\\UO1E$7";
      h[148] = "\u0018\u0000;qz[E\\>+A\f\u0010D\t+ \b\u001ew?.\u0001\n\u001bT&\";c\u0007J)( ]\u001b\b8!A";
      h[149] = "x;\u001f.(\u001ew?\u00114\u0010N*4%/h_<5\u0005)}KFf\u001d3l\u001f\u007fi\u0019=v've\u0019(/K$aA<\u0010";
      h[150] = "]\u0011#{\u001a(\u0001\u0013|+\";VQG{^(ZKsm\"8PA&*\u001e-Y]'\u0016";
      h[151] = "#?\u0014B(%?aE\u0007\u0017s0x3^zy0b\u0002A\u0017p6hD\u0006+e?tE:";
      h[152] = "\u0006\u007f?d-\u0007\u0001|djl=E-%g4GR\u0006;|\u0013@[$\\q9\u0001\u00072%~>AG@7vi\u0005M98q)E?";
      h[153] = "LmN\ba\u0013\u00139B\u000f i\t2p\u0012x\u000fu?TV.\u0012\u000f4R\u0002tiLjBVp\bO'\n\u000ebiEhU\u0013 \u0005\u0017l\r\u0007\u001f";
      h[154] = "=, m\u0016K:,w6&V~=y8]zh&w&Kpn;}\\\u001cW7q ,\u001bW`*\u0010g[Ya?.>FT:@";
      h[155] = "fJ`\u001c?\u0011tM1\u0016EAzI\u001d\u001f>EmT)\u000e$Iq5k\u001eu\u001f'El\u001e\"D\u0017";
      h[156] = "m:\u0001$\u0003\u0017n8\u000f1\u001ay2c\u0014K_G>k\u000e%\\E0~\u0017K";
      h[157] = "\u001c?\u001126lG<\r/Sę!\u007f\u001b-l;Q$\u000fr5";
      h[158] = "\fm$\u0013\u000b0\u0019d8\u00127m\u001bK-QK}`=5KQs^d(F\n\f";
      h[159] = "I\u000b\u007fQn1M\nh\u0014T\"Z\u001d^\u0003(1V\u0007j\u0015T!\\\r?Rh4U\u0011>n";
      h[160] = "06c&\u0000\u007fcai&ey?vY9\u000b{(ge?\bU?{\u0003n\t&c:si\tq8\n";
      h[161] = "|@VQ/-nMP\u0006^:nU&\u000b%-g@\u001b,70n)P\u0006nd3YW\u00069?\u0003";
      h[162] = "I@(Di\u0000\u0014\u0000(Z-<\f\u001a\u001bsMg\f\u00075P~<J\u0011d\u0007!LM\u00113\\\u0011";
      h[163] = "\bK\u0003V\u0006MX\u0014WHYwÇz\u0002XYF\u0001\n\u0005X\u000e\u001d";
      h[164] = "+Ji`9\"vNx\u007f\u00011|K^\u007fe\u0005l]Lv}\"pQx`\u00012z[-'='sG,\u001b";
      h[165] = "o\u0000=\u0002\u000elmC(]c;~F\u001b\u0006\u0018,wS&!\n1~:m\u000bSe#Jj\u000b\u0004>\u0013";
      h[166] = "3W\u0005gVAn\u000b\u0000=m\u0016;\u0013<$\u00019?\t\u0010=\u0000\u0003V\u0011G3\u0015Fo\r\u0019bPy";
      h[167] = "\u0005\u000fk*\u001aAX\u000bz5\"\\D2t=NPY8d\u001dOSV\u000fq-\"\u0006B\u0010s.\u001c__\u001d(Q";
      h[168] = "0G\u0017O5\tb@\u0014NN\u00053E7\u0012+\u0012:T*\u001a+\u0007^\u0003\u0000C\u007fZ.\u0004\u0000\u0014$j";
      h[169] = "\\h^#\u0016\u0000\\2\r0\u00021\n?M\u001f\rT\bR\u000b5T\u0000U\"\f5\u0003[e";
      h[170] = "!1&m\u001f3|57r' v0\u0014w\\7\u007f%)PN*vLbz\u0017~+<ez@%\u001b";
      h[171] = "9+'EJ6d/6Zr%n*\u001fW\u0017'\u0003l5\u000eCzsk5Y\u0018J";
      h[172] = "=r\u0005z*yglAc\u001bm`aytkch`Y\u001d*cr|E'\u007fhdq<";
      h[173] = "LF]\u000e\u0007)\u0013\u0001S\u0003H[\u001a\u0012S(\u001e>\u0010\u0016I\u000f52\t\u0016/Y\u0015kDO_^\u0015<\u001f\u007f\u0016_\u0015>K\u0000\u0012\u000eC#\t\u007f";
      h[174] = "LD\u001aKB=B\u001b\u0019R'3E\u0019gIA7Y\u0019\tP\u00193Hu\u0002\u0019Z9L\u0012\fFY )";
      h[175] = "\u001bI\u000bq&\u0007K\u0007If_RFUod8CGCKo_\u0001F\t\u0006./\u0006F^]\u001e0\u0003Q\u0001\\q9WS\u00067.b\\P\u0006[|f\u0004D9";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = h[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(i[var4]);
            h[var4] = var5;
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     h[var4] = var13;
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
               var12 = n(1255709526456877L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(1255709526456877L, 0L);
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
                     h[var4] = var19;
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
               var23 = n(1255709526456877L, 0L);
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
         if (var8 != 204 && var8 != 'S' && var8 != 'Q' && var8 != 'y') {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 216) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 228) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'S') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'Q') {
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

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_201A79" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
