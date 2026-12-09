package org.rusherhack.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.IRusherHack;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.system.Colors;
import org.rusherhack.client.api.system.Entities;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IChunkProcessor;
import org.rusherhack.client.api.system.IConfigManager;
import org.rusherhack.client.api.system.IFieldRegistry;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.system.IInteractions;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.system.IRotationManager;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.system.waypoint.IWaypointManager;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.impl.C_5BB6CC;
import org.rusherhack.client.impl.C_82420B;
import org.rusherhack.client.impl.C_86EDD6;
import org.rusherhack.client.impl.C_A3BEC9;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.client.impl.Module_6E4AC5;
import org.rusherhack.client.impl.Module_704912;
import org.rusherhack.client.impl.Module_78B2C1;
import org.rusherhack.client.impl.render.C_779829;
import org.rusherhack.client.impl.render.C_95F83B;
import org.rusherhack.core.command.ICommandManager;
import org.rusherhack.core.event.IEventBus;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.local.LocalAccess;

public final class C_A0C98F implements IRusherHack {
   private C_D4316F š;
   private static final long a = C_D10D50.a(-5921172453766793101L, 2235638969947064929L, MethodHandles.lookup().lookupClass()).a(74877857752217L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[95];
   private static final String[] f = new String[95];

   public static HashMap<C_02735C, ClassLoader> Ђ() {
      long var0 = a ^ 110163451819596L;

      try {
         short var7 = 29695;
         long var12 = 851096135158274867L ^ var0;
         var12 = 6927471216162610785L;
         String var8 = C_82420B.a("org.rusherhack.launcher.Bootstrap");
         var12 = 6927157825572149943L;
         Class var9 = Class.forName(var8);
         short var15 = 12644;
         long var20 = 159742219658779052L ^ var0;
         var20 = 6928522848552054783L;
         String var16 = "getCorePlugins";
         int var22 = 5 >> 3;
         boolean var29 = true;
         Class[] var23 = new Class[var22];
         var29 = true;
         Method var10 = b<"Ç">(var9, C_82420B.b(var16, var9, var23), var23, 6926683411160897120L, var0);
         int var24 = 3 >> 2;
         var29 = true;
         Object[] var25 = new Object[var24];
         var29 = true;
         HashMap var3 = (HashMap)b<"Ç">(var10, null, var25, 6934017957413551280L, var0);
         HashMap var4 = new HashMap();
         BiConsumer var17 = (var1, var2) -> {
            long var3x = a ^ 2183447733579L;
            short var10003 = 1905;
            long var10004x = 2739889388408454331L ^ var3x;
            var10004x = -5539309759354192648L;
            String var15x = ")&#*";
            var10004x = -5537315064266556645L;
            JsonElement var10002x = var1.get(var15x);
            long var16x = -5530523341768485866L;
            File var5x = new File(var10002x.getAsString());
            short var10001x = 29480;
            long var12x = 6575557069794724064L ^ var3x;
            long var13x = -5538240536892912282L;
            long var14x = -5537542059101791963L;
            JsonObject var10x = var1.getAsJsonObject("metadata");
            long var11x = -5530666934952614203L;
            C_86EDD6 var7x = C_5BB6CC.ʕ(var10x);
            C_02735C var8x = new C_02735C(var5x, var7x);
            long var17x = -5537823317644737432L;
            var4.put(var8x, var2);
         };
         var20 = 6927821688976672619L;
         var3.forEach(var17);
         return var4;
      } catch (Throwable var5) {
         long var10000 = 6928136799489385931L;
         Logger var6 = C_D4316F.Ԥ;
         short var10001 = 4974;
         long var10002 = 8744626201566804896L ^ var0;
         var10002 = 6927471216162610785L;
         String var11 = "Failed to run Bootstrap#getCorePlugins";
         int var10004 = 3 >> 1;
         Object[] var19 = new Object[3 >> 1];
         int var27 = 1;
         var27 = 2 & 5;
         boolean var10006 = true;
         var19[var27] = var5;
         b<"Ç">(var6, var11, var19, 6926830871019972446L, var0);
         return null;
      }
   }

   @Override
   public IThemeManager getThemeManager() {
      long var1 = a ^ 50635123685905L;
      long var10001 = -6024058685836565591L;
      var10001 = -6023906884012529506L;
      return this.š.Է();
   }

   @Override
   public Entities entities() {
      long var1 = a ^ 40878770395032L;
      long var10000 = 4751148881343526876L;
      return Module_78B2C1.ҹ;
   }

   @Override
   public Colors colors() {
      long var1 = a ^ 89721055360960L;
      long var10000 = -2183062064921458883L;
      return Module_6E4AC5.ü;
   }

   @Override
   public IServerState getServerState() {
      long var1 = a ^ 82254265685194L;
      long var10000 = 4801674171287858854L;
      return C_A3BEC9.ѣ;
   }

   @Override
   public IBindManager getBindManager() {
      long var1 = a ^ 58161675769152L;
      long var10001 = -4379992107153912584L;
      var10001 = -4383628379720233226L;
      return this.š.ӡ();
   }

   public static void ʅ(Runnable var0) {
      long var1 = a ^ 26905450421871L;
      Runnable var3 = var0;

      try {
         short var6 = 9481;
         long var11 = 1360470811826152931L ^ var1;
         var11 = 5189398682338215900L;
         String var7 = C_82420B.a("org.rusherhack.launcher.Bootstrap");
         var11 = 5188508639927906964L;
         Class var8 = Class.forName(var7);
         short var14 = 30175;
         long var18 = 3443082748954850614L ^ var1;
         var18 = 5188197447647934018L;
         String var15 = "execMain";
         int var24 = 5 >> 2;
         Class[] var20 = new Class[5 >> 2];
         int var25 = 1;
         var25 = 2 & 5;
         boolean var30 = true;
         var20[var25] = Runnable.class;
         Method var9 = b<"Ç">(var8, C_82420B.b(var15, var8, var20), var20, 5189265609802595907L, var1);
         var25 = 2 ^ 3;
         Object[] var21 = new Object[2 ^ 3];
         int var28 = 1;
         var28 = 3 >> 2;
         var30 = true;
         var21[var28] = var3;
         b<"Ç">(var9, null, var21, 5195439630122046611L, var1);
      } catch (Throwable var4) {
         long var10000 = 5190068714310553064L;
         Logger var5 = C_D4316F.Ԥ;
         short var10001 = 32465;
         long var10002 = 6854577181679828537L ^ var1;
         var10002 = 5189398682338215900L;
         String var10 = "Failed to run Bootstrap#execMain";
         int var10004 = 3 >> 1;
         Object[] var17 = new Object[3 >> 1];
         int var22 = 1;
         var22 = 3 ^ 3;
         boolean var10006 = true;
         var17[var22] = var4;
         b<"Ç">(var5, var10, var17, 5188841332086656893L, var1);
      }
   }

   @Override
   public Language getLanguage() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/C_A0C98F.a J
      // 03: ldc2_w 10748368383319
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4269169718513559764
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/C_50E836.Ș ()[I
      // 11: astore 3
      // 12: ldc2_w 4268647429231187751
      // 15: lload 1
      // 16: pop2
      // 17: pop2
      // 18: getstatic org/rusherhack/client/impl/Module_A04050.ę Lorg/rusherhack/client/impl/Module_A04050;
      // 1b: aload 3
      // 1c: ifnonnull 5d
      // 1f: ifnull 61
      // 22: goto 32
      // 25: ldc2_w 4268022129737525285
      // 28: lload 1
      // 29: pop2
      // 2a: pop2
      // 2b: checkcast net/minecraft/class_151
      // 2e: invokestatic org/rusherhack/client/C_A0C98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 31: athrow
      // 32: ldc2_w 4268647429231187751
      // 35: lload 1
      // 36: pop2
      // 37: pop2
      // 38: getstatic org/rusherhack/client/impl/Module_A04050.ę Lorg/rusherhack/client/impl/Module_A04050;
      // 3b: ldc2_w 4268080579169934196
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: getfield org/rusherhack/client/impl/Module_A04050.я Lorg/rusherhack/client/api/setting/ModeSetting;
      // 44: ldc2_w 4260839731083259626
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 4d: goto 5d
      // 50: ldc2_w 4268022129737525285
      // 53: lload 1
      // 54: pop2
      // 55: pop2
      // 56: checkcast net/minecraft/class_151
      // 59: invokestatic org/rusherhack/client/C_A0C98F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5c: athrow
      // 5d: checkcast org/rusherhack/core/locale/Language
      // 60: areturn
      // 61: aconst_null
      // 62: areturn
   }

   @Override
   public IWindowManager getWindowManager() {
      long var1 = a ^ 79246225808725L;
      long var10001 = 5413987100623504621L;
      var10001 = 5421224197931447618L;
      return this.š.ę();
   }

   @Override
   public Fonts fonts() {
      long var1 = a ^ 120446227604552L;
      long var10000 = -5611126971797366750L;
      return Module_704912.ը;
   }

   @Override
   public IWaypointManager getWaypointManager() {
      long var1 = a ^ 58055339524796L;
      long var10001 = 1498331204027833092L;
      var10001 = 1500264423931662783L;
      return this.š.Ǿ();
   }

   @Override
   public IRelationManager getRelationManager() {
      long var1 = a ^ 46747680667111L;
      long var10001 = -6660760060446905249L;
      var10001 = -6662806181561586388L;
      return this.š.Ӗ();
   }

   @Override
   public IRenderer2D getRenderer2D() {
      long var1 = a ^ 136880308091961L;
      long var10000 = 3048297170095188920L;
      return C_779829.ɚ;
   }

   @Override
   public IRenderer3D getRenderer3D() {
      long var1 = a ^ 37758896176069L;
      long var10000 = 3289932722851514081L;
      return C_95F83B.Ӑ;
   }

   @Override
   public ILogger createLogger(String var1) {
      long var2 = a ^ 10997124732872L;
      long var10003 = 4729273870391919695L;
      return new C_EF7C2F(var1, C_D4316F.Ԥ, null);
   }

   @Override
   public IFeatureManager<IModule> getModuleManager() {
      long var1 = a ^ 112876102740844L;
      long var10001 = 4403243003445277396L;
      var10001 = 4396597951639400668L;
      return this.š.Ū();
   }

   @Override
   public IRusherHackRegistry getRegistry() {
      long var1 = a ^ 67447140598491L;
      long var10001 = -7733756086866486429L;
      var10001 = -7733628221067107987L;
      return this.š.Ĥ();
   }

   @Override
   public IFieldRegistry getFieldRegistry() {
      long var1 = a ^ 125424672288500L;
      long var10001 = 8683892899011376972L;
      var10001 = 8691570711037867525L;
      return this.š.Ɣ();
   }

   @Override
   public String getVersion() {
      long var1 = a ^ 103768261548900L;
      long var10000 = -8282124719523931399L;
      return C_6D1B3F.þ;
   }

   @Override
   public Path getPath() {
      long var1 = a ^ 37626955211327L;
      long var10000 = 8383299898507316965L;
      long var10001 = 8381978754794712126L;
      return C_D4316F.ˠ.toPath();
   }

   @Override
   public INotificationManager getNotificationManager() {
      long var1 = a ^ 138888030281829L;
      long var10001 = -5327073540340385315L;
      var10001 = -5326839007737056495L;
      return this.š.Ֆ();
   }

   @Override
   public IChunkProcessor getChunkProcessor() {
      long var1 = a ^ 75577633452410L;
      long var10001 = 7425683974693529794L;
      var10001 = 7426348915054472620L;
      return this.š.ȴ();
   }

   @Override
   public ICommandManager getCommandManager() {
      long var1 = a ^ 83007118333836L;
      long var10001 = -9080563097754087884L;
      var10001 = -9080889815334801065L;
      return this.š.ü();
   }

   @Override
   public IConfigManager getConfigManager() {
      long var1 = a ^ 25093882419027L;
      long var10001 = 4693883674639666923L;
      var10001 = 4700260167777054788L;
      return this.š.ʬ();
   }

   @Override
   public IInteractions interactions() {
      long var1 = a ^ 44162623088986L;
      long var10000 = -57066867095582598L;
      return C_393BF8.Ѓ;
   }

   @Override
   public IEventBus getEventBus() {
      long var1 = a ^ 109262367005084L;
      long var10000 = 5762064010728161192L;
      return C_D4316F.Վ;
   }

   public void ƈ(C_D4316F var1) {
      long var2 = a ^ 24578484967715L;
      long var10002 = 5716201374166286491L;
      this.š = var1;
   }

   @Override
   public IRotationManager getRotationManager() {
      long var1 = a ^ 63037021692852L;
      long var10001 = -737699926143878644L;
      var10001 = -729585099953875269L;
      return this.š.А();
   }

   @Override
   public IHudManager getHudManager() {
      long var1 = a ^ 28223126398815L;
      long var10001 = -5681280842769760537L;
      var10001 = -5677895687045088810L;
      return this.š.Ü();
   }

   static {
      a();
      long var0 = a ^ 81386738511018L;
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
      String var6 = "Æ¦Ý\u001eyÊ<\u0083(\u009dg»\u001fÅàië©ä\u0005$å\u0097\u0085ÕÔèöAG\u0090B\r$\u0011@\u009fw\u0016Su±H/ÜxO\u0090¾ÕìÎÁ\tý¾k¦Öê\u0006ôÖ¯\u0018Bk\u0081±ô\u009f\u0099rí>4Þ\u009c\u001aQ°Q;§ÞõÀü\u00178J\u0091K1èZôèh\u0097\u000eTDL<\u001aPq¼ÓÕþ\\±Áºæó*£rnU\u00adyÕ`>xåÀp¨Ò\u00ad[©ÖO¬«Ô½µ!\u0094\u0018à«ü\u0091Ï\u008c\u009c¸\u0080@\u001fd\u00ad·Ú®ò\u0016IñÈ\u0002Ø\u00ad\u0010+Hc\b9\u008f\u0082µ\u0084\u008f¢\u0095MUøC@ÞêE\u0001\u00ad#\u0012Fäê\t\u0097\bö*\\Ú\u0004g\u0095×l\u0007Ì3\rí¨ò,ò;ã\u0095öü1:'¬§\u001e\u0090\bXÑïÞ`¥ó\u0086\u00adX=\u0095¾gZ\u0017líp\u001e";
      int var8 = "Æ¦Ý\u001eyÊ<\u0083(\u009dg»\u001fÅàië©ä\u0005$å\u0097\u0085ÕÔèöAG\u0090B\r$\u0011@\u009fw\u0016Su±H/ÜxO\u0090¾ÕìÎÁ\tý¾k¦Öê\u0006ôÖ¯\u0018Bk\u0081±ô\u009f\u0099rí>4Þ\u009c\u001aQ°Q;§ÞõÀü\u00178J\u0091K1èZôèh\u0097\u000eTDL<\u001aPq¼ÓÕþ\\±Áºæó*£rnU\u00adyÕ`>xåÀp¨Ò\u00ad[©ÖO¬«Ô½µ!\u0094\u0018à«ü\u0091Ï\u008c\u009c¸\u0080@\u001fd\u00ad·Ú®ò\u0016IñÈ\u0002Ø\u00ad\u0010+Hc\b9\u008f\u0082µ\u0084\u008f¢\u0095MUøC@ÞêE\u0001\u00ad#\u0012Fäê\t\u0097\bö*\\Ú\u0004g\u0095×l\u0007Ì3\rí¨ò,ò;ã\u0095öü1:'¬§\u001e\u0090\bXÑïÞ`¥ó\u0086\u00adX=\u0095¾gZ\u0017líp\u001e"
         .length();
      char var5 = '@';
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
                     c = new String[8];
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

                  var6 = "Ì}\u007f\u001eåÅ³µd\u0001÷\u0081AV\u0089\u008aF\u0007°ïUQ´X8Ë\u0004\u0011ÆÂrë\u0013á#Õ¹¬´\u0019\u000e¦\u0092\u001d \"cûÁñ\u008a?\u0013\u008dGq¥{à¦7iM?\u001b³\u0000:i§}D\u001f`Qã\u0087@þ¸S";
                  var8 = "Ì}\u007f\u001eåÅ³µd\u0001÷\u0081AV\u0089\u008aF\u0007°ïUQ´X8Ë\u0004\u0011ÆÂrë\u0013á#Õ¹¬´\u0019\u000e¦\u0092\u001d \"cûÁñ\u008a?\u0013\u008dGq¥{à¦7iM?\u001b³\u0000:i§}D\u001f`Qã\u0087@þ¸S"
                     .length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2300;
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
            throw new RuntimeException("org/rusherhack/client/C_A0C98F", var10);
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
         throw new RuntimeException("org/rusherhack/client/C_A0C98F" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 39;
               case 1 -> 63;
               case 2 -> 41;
               case 3 -> 8;
               case 4 -> 37;
               case 5 -> 52;
               case 6 -> 30;
               case 7 -> 34;
               case 8 -> 15;
               case 9 -> 22;
               case 10 -> 56;
               case 11 -> 57;
               case 12 -> 17;
               case 13 -> 2;
               case 14 -> 45;
               case 15 -> 0;
               case 16 -> 13;
               case 17 -> 50;
               case 18 -> 11;
               case 19 -> 25;
               case 20 -> 27;
               case 21 -> 53;
               case 22 -> 38;
               case 23 -> 23;
               case 24 -> 42;
               case 25 -> 14;
               case 26 -> 47;
               case 27 -> 49;
               case 28 -> 32;
               case 29 -> 24;
               case 30 -> 43;
               case 31 -> 44;
               case 32 -> 10;
               case 33 -> 9;
               case 34 -> 4;
               case 35 -> 5;
               case 36 -> 21;
               case 37 -> 35;
               case 38 -> 36;
               case 39 -> 51;
               case 40 -> 48;
               case 41 -> 28;
               case 42 -> 6;
               case 43 -> 12;
               case 44 -> 7;
               case 45 -> 3;
               case 46 -> 20;
               case 47 -> 61;
               case 48 -> 60;
               case 49 -> 46;
               case 50 -> 33;
               case 51 -> 55;
               case 52 -> 58;
               case 53 -> 18;
               case 54 -> 29;
               case 55 -> 54;
               case 56 -> 19;
               case 57 -> 40;
               case 58 -> 62;
               case 59 -> 26;
               case 60 -> 16;
               case 61 -> 59;
               case 62 -> 31;
               default -> 1;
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
      e[0] = "\u0011.U\u0010;@\r4WL!T\u001d7\u001c]%\\\u001b2F\u0010\u000e";
      e[1] = "^wB1c?Bm@my+Rn\u000b|}#TkQ1ю";
      e[2] = "\u0013S5\u0002QB\u000fI7^KV\u001fJ|OO^\u0019O&\u0002JZ\fM|Ҍ";
      e[3] = "\u0004$zyn\f\u0018>x%t\u0018\b=34s\u000b\u000exq8{\u001e\u00028zyU5\u00041";
      e[4] = "pn\u0006\u0001\u0001\f{a\u0017N|\u0014hf\u001e\u0007";
      e[5] = "]0Y73E(\u0010R8\"\nI\u001eY3&P=";
      e[6] = void.class;
      f[6] = "java/lang/Void";
      e[7] = "->}P\u0001|&1l\u001f]u!3nR[>\n:\u007fY@t";
      e[8] = "8|d\u0016J)3suY+'8xq\u0003";
      e[9] = "\nT=/$6\u007ft6 5y\u001ez=+1#j";
      e[10] = "3H%e@\u0019/R'9Z\r?Ql(]\u001e9\u0014.$U\u000b5T%e~\u0003;]'9";
      e[11] = "p\u001fG\u000fY\u0014{\u0010V@4\u0014{\rB";
      e[12] = "\f\u0016)MO\u001cy6\"B^S\u00146\"_JF";
      e[13] = "\fzb\u001e7e\u0012rxQQq\u0015sY\u001ei";
      e[14] = ")c\u001f\u0004AX7k\u0005K\tX-a\u001d\f\u0000Cm@\u0000&\u0000C0w\u0004\u0000\u001d";
      e[15] = "\u0017(\bQ\u0017\u001c\u000b2\n\r\r\b\u001b1A\u001c\n\u001b\u001dt\u0001\u0010\u0011\u0000\u001e3\f\u001e\u0011\u0000\u00174A\u000b\u001c\u0019\u001dt!\u0010\u0011\u0000\u001e3\f\u001e\u0011\u0000\u00174";
      e[16] = "djn03oxpll){hs'}.hn6jq,wjvm0 hlmd{/n%K}l(tl[hn5oy}";
      e[17] = "*\u001d86ew6\u0007:j\u007fc&\u0004q{{k \u0001+6~o5\u0003qп";
      e[18] = "ZO\u001b8|\tFU\u0019df\u001dVVRub\u0015PS\b8g\u0011EQRƾ";
      e[19] = "f`)y\u000e7zz+%\u0014#jy`4\u0010+l|:y\u0015/y~`հ";
      e[20] = "N3-M_RR)/\u0011EFB*d\u0000AND/>MDJQ-dˈ";
      e[21] = "\u0011H5>U\u0005\rR7bO\u0011\u001dQ|sK\u0019\u001bT&>N\u001d\u000eV|ɰ";
      e[22] = "\u0010\u001fEiw_\u001c\u0017D\">W\u0000\u001fFiZC\u001c\u001eg%zU\u0010\u0004";
      e[23] = "uuu\u0001vUiow]lAyl<LhI\u007fif\u0001mMjk<Χ";
      e[24] = "PN\u0003N\u001a'\\F\u0002\u0005S/@N\u0000N7;\\O+\f\u0018%VO\u001a";
      e[25] = "n\u0003\u000b\u0013\u0014\tr\u0019\tO\u000e\u001db\u001aB^\t\u000ed_\tK\u0003\u0012u_)K\u0003\u0012u3\u0019N";
      e[26] = "[t=9\u0003'^;\r1A+";
      e[27] = "b!U\u0003\u001b$a/\r\u0004\\&mns\u0003A\"";
      e[28] = "ujUZ$GipW\u0006>Sys\u001c\u0017:[\u007fvFZ?_jt\u001c\u008f";
      e[29] = "\r a\u0013o\u0018\u0011:cOu\f\u00019(^q\u0004\u0007<r\u0013t\u0000\u0012>(ũ";
      e[30] = "\u000b\u0012I#Z'\u0017\bK\u007f@3\u0007\u000b\u0000nD;\u0001\u000eZ#A?\u0014\f\u0000Ȳ";
      e[31] = "H:xS\u0012\u001cT z\u000f\b\bD#1\u001e\f\u0000B&kS\t\u0004W$1Պ";
      e[32] = "2\bFA\u0018T.\u0012D\u001d\u0002@>\u0011\u000f\f\u0006H8\u0014UA\u0003L-\u0016\u000f\u0095";
      e[33] = "P|Y4@\u0003Lf[hZ\u0017\\e\u0010y^\u001fZ`J4ѫ";
      e[34] = "Z\u001e\u0006u\u0007\u0010F\u0004\u0004)\u001d\u0004V\u0007O8\u0019\fP\u0002\u0015u\u001c\bE\u0000Oң";
      e[35] = "+m\u00151\u007f\u00047w\u0017me\u0010't\\|a\u0018!q\u00061d\u001c4s\\Ǯ";
      e[36] = "sK>f2NoQ<:(Z\u007fRw+,RyW-f)VlUwň";
      e[37] = "-Rs*\b>1Hqv\u0012*!K:g\u0016\"'N`*\u0013&2L:v\u001f%&Ef*α";
      e[38] = "f+ZK^^z1X\u0017DJj2\u0013\u0006@Bl7IKEFy5\u0013ˤ";
      e[39] = "Nf\u0010I=tR|\u0012\u0015'`B\u007fY\u0004#hDz\u0003I&lQxY\u0015*oEq\u0005Iѥ";
      e[40] = "k79cf\rw-;?|\u0019g.p.x\u0011a+*c}\u0015t)pǱ";
      e[41] = "6mMXZ~*wO\u0004@j:t\u0004\u0015Db<q^XAf)s\u0004ɪ";
      e[42] = "*\u0000.#P\t6\u001a,\u007fJ\u001d&\u0019gnN\u0015 \u001c=#K\u00115\u001egū";
      e[43] = "]aWt \u0016A{U(:\u0002Qx\u001e9>\nW}Dt˶";
      e[44] = "'f[jD.;|Y6^:+\u007f\u0012'Z2-zHjď";
      e[45] = "SnPJ0^OtR\u0016*J_w\u0019\u0007-YY2D\u00016_UrPJ\u0011NHh^\n%";
      e[46] = "mL21\u001a5mL%m\u0016:w\u0007%s\u0016/pvw*F";
      e[47] = "\u000eX\u001f\u00050W\u0012B\u001dY*C\u0002AVH.K\u0004D\f\u0005+O\u0011FVΗ";
      e[48] = "*L7\u000f.76V5S4#&U~B0+ P$\u000f=2,\u0010#D(6,P7\u000f\u0011-![\u0003D(6,P7";
      e[49] = "aew+\u001ek}\u007fuw\u0004\u007fm|>f\u0000wkyd+Ψ";
      e[50] = "(\u0000";
      e[51] = "Br_y\u0004vAw\u001b\u007feȳ{e^y\u0018o\nz\u001bd\u0005\u000f";
      e[52] = "6\u001ab\u0011M\u001c$\u0006j\u0012+˺[\tk\u0019R\u0000`[~\u0011Ug4\fr\nJ\n%\u0000b\u0013+";
      e[53] = "oRif\u0003YvZia=\u0090\u0013M71WZ.T?1P";
      e[54] = "8MN\u001c(pk_G\u0014Oz:J>\u0000\u0014i-W\u0011\u0014O.9VI\u0003r%*D\u0014{";
      e[55] = "4\u0002\u001a{\u001b\u001c$P\u0000oyȼN\u0011\fu\b\f<\u0001^o\u001c";
      e[56] = "jB\b\u001b\txe@\u0010vę\u0012mMN\u0011\u0011knH\n\u0017";
      e[57] = "k$SF1\u0012z,\r\u0007[ҝ\u0000~[\u0007#F>oSYb";
      e[58] = "D\t\b\u0003\u000f;G\fL\u0005nŮ}\u001bQ]W:\u0019\u000fW\u000bPB";
      e[59] = "7wkx'J4r/~FԌ\u000e'+ =Z3|*x}3";
      e[60] = "\u0014U\u0013\u001c;$\u0017PW\u001aZԃ-Q\u0015Ca,\u001cAK\u0000>]";
      e[61] = "F',~[\u0002E\"hx:\u008f\u007f)'dH\u001a\u0019\u007f/uW{";
      e[62] = "OZ+>p\u001dLX\u007fh\u001eH\\O\u001ahzZ\\3ys/@]Mt{#_1";
      e[63] = "FBanB\u0000B\\tk.\u001b\u001d\\ajCzFP7nB\u0004KX;q.D\u0010[i3\u0011J\u0000\u001aw\t\u0013\bJEjw\u001e\u0000FZ\u0006";
      e[64] = "\u0005XU\u001eBP\u000b]\u0013^/Ԏ`V\u0005\\V\u0003^X\u0000\u001a\u0016";
      e[65] = ">Zr\u0015.H=_6\u0013OĠ\u0007T%\u001e6^;\tp\u001b61";
      e[66] = "I\u001c K5\u0019J\u0019dMT˄p\u0017i\u0015i\u0005I\u0012u\u001dl`";
      e[67] = "w\\xX\u0007\u0010tY<^fՅN\nzFW\u0006!_<O\r";
      e[68] = "f\u0007A1N;.\u0002\u0014{rɕ\u0017\u0010\u0016;I8t\u000eOh\u0000E";
      e[69] = "mD\u000f\u001f*\u0000nAK\u0019KʑTL\b\u00117\u0017)D\u0005\u001a.";
      e[70] = "PA\t/\u001eQK\u0010\u0004+ І4\u001eSs\u001dS\b\u0005\u0002~\u0019";
      e[71] = "7\u0019\u001dEK\u0006;\u001a\u0011\u0017.PaZ7\u0012E^\u0006IF\u0016A_yJ\u0017\u0015B>:IB\u0019\u0014R~NJ\u0014.";
      e[72] = "(u2;;@+pv=Zí\u0011p9a%@k t6f9";
      e[73] = "F\u0000\u001d\u0005\u0017y\u0010\u001b\u0017\u001e|;,]\u0012\u0015Bo\u0011V\u0001\u0007\u001f\u0017\u0017\b\u001cK\u0004*\u001c\u001b\u000e\u0016|";
      e[74] = "@3\u0001\u0011\u001cXHqQ\\$\u009f&2\u000fL\u001a\u0011\u001b9\u001c^G";
      e[75] = "\\l\u001d\u001d]\u0015_iY\u001b<ѴefM\u0006@\u0001\u0014fL\u0019^l";
      e[76] = "6\u0017>w\u0010\\5\u0012zqqӌ\u000f\u0006ah@W0\u0003;v\u000f%";
      e[77] = "fR1\u000eG\u001fa\u001b5\u001a5ŷ\u0019\\ \u001fD\u0014`[i\u001bP";
      e[78] = "\u0014-hA>5\u0017(,G_Ԋ-$>X`/\u00128c_!";
      e[79] = "qp|~\u0015\u0016ru8xtǳHr7p\bT!`\u007fp\ro";
      e[80] = "^X|\u001b\u001fLTTj\u001d'Ӧ&Q}S\u001f\u0006T[qE\u0019";
      e[81] = "\fFI*\b\fU\u0007\u0004qjZL\u0003^`j\fX\u0019\u0007bW\u0007K\u000bZ\u001aT\\O\u0016\u0003%ZL\u000e\b9&\u0003\u000fTCUb\u0004\u0007Yy";
      e[82] = " .c|KTr;k{,\u0000#)[~n\u0014)3UoN\u0002%)\u0012>B\u000fp-/5Q\u001d-U|~]\u0016)n.kU\u0011N";
      e[83] = "(\u0004#S\u0013H \t(J}I.`#S\u001d5+\b*O\u0004L \t;\u0015}";
      e[84] = "\u0011*D~\u00035\u001e(\\\u0013\u0013_P|Xy\u001bbR1\\pz \u001f-SrG\"R)Z\u0013";
      e[85] = "P\t1!S2W@55!Ќ/\b</SzWAk!P";
      e[86] = "\u0016\u0015\u0010\r\u0014'D\u0000\u0018\nss\u0015\u0012aO\u001d|F\u0016\\D\u000en\u001bn\u000e\u000fJ{\u001f\u000b]\u001dCsx";
      e[87] = ").&\n7\"})e\u0011T\"{+U\u0018?)\u007f-t\u0019\u0011 j7~\u0019Tvx7'\ri}k%zud2q3r\f0#gh\u0019H4*q;cL*?tW";
      e[88] = ")6s|\u0010Y>.qbn\u001a@tgePN}\u007ftw\r6{!i;\u0016\u000bp2{fn";
      e[89] = "\u000b+\u0006Cw[Ib\u0003EKЭvn\u0002\u00015\u001a\u000b,K\u00043";
      e[90] = ":k~[fL9n:]\u0007ŗ\u0003{:U=O3i8\u0001~5";
      e[91] = "\u001b\u0016L6\u000f\n\u0018\u0013\b0nҭ\"\u0004H7\u0002\u001eK\u0013\u000bm\u000es";
      e[92] = "tYR\u0010\u001d\u0015w\\\u0016\u0016|ƚMT\b\u0018\u001d\u0011<S\tH\u0004l";
      e[93] = "\u0005NW\u0019\u0003\u0012QI\u0014\u0002`\u0013]M.\u000f\u0005\u0010:\f\u0006\u0006^\u0005\u0007\u0007\u0015\u0014\u0003}\u0005NW\u0019\u0003\u0012QI\u0014\u0002`";
      e[94] = "$\u0005\u0011\u0010S\u001a(\u0006\u001dB6Zh@v\u0013D\u0013rP\b\u001eL\u001fm<K\\\u0007EyBFT\u000bZ\u0015\u0001\u0004\u001fQNk\f\f\u0013N\"";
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
               var12 = b(607296988892797L, 0L);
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
               var23 = b(607296988892797L, 0L);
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
               var23 = b(607296988892797L, 0L);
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
         if (var8 != 226 && var8 != 'p' && var8 != 'a' && var8 != 205) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 199) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 186) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 226) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'p') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'a') {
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
         throw new RuntimeException("org/rusherhack/client/C_A0C98F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
