package org.rusherhack.client.impl;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_7469;
import net.minecraft.class_7591;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.render.EventRender2D;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.system.INotificationManager;
import org.rusherhack.client.api.ui.notification.RenderableNotification;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.notification.type.LivingNotification;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.local.LocalAccess;

public final class C_0954A2 implements INotificationManager, IRenderable2D, Globals {
   private final List<LivingNotification> ȝ;
   public static ImmutableMap<NotificationType, IGraphic> Ɔ;
   private final List<RenderableNotification> Ș;
   private final Queue<Runnable> ƴ;
   private static final byte[] ϥ;
   private static int[] Ǝ;
   private static final long b = C_D10D50.a(-8971932110000077694L, -746137549026432176L, MethodHandles.lookup().lookupClass()).a(45007027784504L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long[] k;
   private static final Integer[] l;
   private static final Map m;
   private static final Object[] r = new Object[224];
   private static final String[] s = new String[224];

   public void Ŏ(RenderableNotification var1) {
      long var2 = b ^ 10308504682266L;
      long var10001 = 6683501402749822462L;
      long var10002 = 6698911836492933331L;
      this.Ș.add(var1);
   }

   public void Ĩ(class_2561 var1, int var2, class_2583 var3, int var4, boolean var5) {
      long var6 = b ^ 4103381845142L;
      class_2561 var10 = var1;

      try {
         if (var5) {
            long var12 = 2843469471720849454L;
            Logger var13 = C_D4316F.Ԥ;
            long var10002 = 2838157563054699679L;
            String var16 = var10.getString();
            var10002 = 2843166507905824822L;
            var13.info(var16);
         }
      } catch (class_151 var8) {
         long var10001 = 2837456794334210532L;
         throw a((Throwable)var8);
      }

      try {
         long var14 = 2839142190750544935L;
         long var18 = 2846104246269794716L;
         if (Globals.mc.field_1687 == null) {
            return;
         }
      } catch (class_151 var9) {
         long var17 = 2837456794334210532L;
         throw a((Throwable)var9);
      }

      long var19 = 2838994308586951869L;
      Queue var15 = this.ƴ;
      Runnable var20 = () -> {
         long var4x = b ^ 140614239497934L;
         g<"ý">(var1, var2, var3, var4, -8270099809537860526L, var4x);
      };
      long var22 = 2842388319511776986L;
      var15.add(var20);
   }

   public C_0954A2() {
      long var1 = b ^ 94258477095121L;
      C_0954A2 var3 = this;
      super();
      this.ȝ = new CopyOnWriteArrayList<>();
      this.Ș = new CopyOnWriteArrayList<>();
      this.ƴ = new ConcurrentLinkedQueue<>();

      try {
         long var8 = 8877178344163268272L;
         Builder var9 = ImmutableMap.builder();
         long var21 = 8872890974056603292L;
         NotificationType var22 = NotificationType.INFO;
         short var52 = 20701;
         long var10005 = 826809414018922505L ^ var1;
         var10005 = 8873399292872793891L;
         String var53 = "rusherhack/graphics/notices/info.svg";
         int var64 = c<"v">(15363, 8888182171677483941L ^ var1);
         boolean var10007 = true;
         int var77 = c<"v">(8575, 2122707684776705759L ^ var1);
         boolean var10008 = true;
         VectorGraphic var38 = new VectorGraphic(var53, var64, var77);
         long var10003 = 8867499378015999221L;
         Builder var10 = var9.put(var22, var38);
         var21 = 8880363680673380507L;
         NotificationType var24 = NotificationType.WARNING;
         var52 = 12653;
         var10005 = 7152309321902365106L ^ var1;
         var10005 = 8879901941981047351L;
         String var55 = "rusherhack/graphics/notices/warning.svg";
         int var67 = c<"v">(1988, 5337366329795270761L ^ var1);
         var10007 = true;
         var77 = c<"v">(18224, 5805894241701075100L ^ var1);
         var10008 = true;
         var38 = new VectorGraphic(var55, var67, var77);
         var10003 = 8867499378015999221L;
         Builder var11 = var10.put(var24, var38);
         var21 = 8878528511057367306L;
         NotificationType var26 = NotificationType.ERROR;
         var52 = 26151;
         var10005 = 1399905645168709367L ^ var1;
         var10005 = 8873399292872793891L;
         String var57 = "rusherhack/graphics/notices/error.svg";
         int var70 = c<"v">(18224, 5805894241701075100L ^ var1);
         var10007 = true;
         var77 = c<"v">(18224, 5805894241701075100L ^ var1);
         var10008 = true;
         var38 = new VectorGraphic(var57, var70, var77);
         var10003 = 8867499378015999221L;
         Builder var12 = var11.put(var26, var38);
         var21 = 8873032764273997843L;
         NotificationType var28 = NotificationType.HINT;
         var52 = 30024;
         var10005 = 8468485719629225362L ^ var1;
         var10005 = 8879901941981047351L;
         String var59 = "rusherhack/graphics/notices/hint.svg";
         int var73 = c<"v">(18224, 5805894241701075100L ^ var1);
         var10007 = true;
         var77 = c<"v">(18224, 5805894241701075100L ^ var1);
         var10008 = true;
         var38 = new VectorGraphic(var59, var73, var77);
         var10003 = 8867499378015999221L;
         Builder var13 = var12.put(var28, var38);
         var21 = 8866182077018211775L;
         NotificationType var30 = NotificationType.DEBUG;
         var52 = 19816;
         var10005 = 1343415331896747444L ^ var1;
         var10005 = 8873399292872793891L;
         String var61 = "rusherhack/graphics/notices/warning.svg";
         int var76 = c<"v">(18224, 5805894241701075100L ^ var1);
         var10007 = true;
         var77 = c<"v">(18224, 5805894241701075100L ^ var1);
         var10008 = true;
         var38 = new VectorGraphic(var61, var76, var77);
         var10003 = 8867499378015999221L;
         Builder var14 = var13.put(var30, var38);
         var21 = 8880126992202822280L;
         ImmutableMap var15 = var14.build();
         var21 = 8865586982344266298L;
         Ɔ = var15;

         try {
            ;
         } catch (Throwable var4) {
         }
      } catch (Throwable var5) {
         long var10000 = 8876980151628569705L;
         Logger var7 = C_D4316F.Ԥ;
         short var10001 = 32552;
         long var10002 = 7344858422638073853L ^ var1;
         var10002 = 8879901941981047351L;
         String var20 = "Failed to load notification icons.";
         int var10004 = 3 & 5;
         Object[] var37 = new Object[3 & 5];
         int var50 = 1;
         var50 = 5 >> 3;
         boolean var10006 = true;
         var37[var50] = var5;
         g<"å">(var7, var20, var37, 8880833293685302796L, var1);
      }

      try {
         long var16 = 8866125180636503245L;
         if (C_D4316F.ծ) {
            var16 = 8878178686976114762L;
            long var34 = 8865471602928646150L;
            C_2EDE41 var18 = C_D4316F.π.ӡ();
            IBindable var35 = () -> {
               long var1x = b ^ 76981257289399L;
               short var10003x = 15924;
               long var10004x = 5710565641512218755L ^ var1x;
               var10004x = -7107334982315471791L;
               String var3x = "This is a test notification.";
               var10004x = -7109183835347638154L;
               class_5250 var4x = class_2561.method_43470(var3x);
               var10004x = -7114373302715387727L;
               NotificationType[] var8x = NotificationType.values();
               Random var10005x = new Random();
               long var10006x = -7114373302715387727L;
               int var9x = NotificationType.values().length;
               long var10007x = -7108031713948830549L;
               C_E26028 var10001x = new C_E26028(var4x, var8x[var10005x.nextInt(var9x)], this);
               long var10002x = -7103190118060720779L;
               this.Ŏ(var10001x);
            };
            int var62 = c<"v">(28921, 1729977102090809176L ^ var1);
            boolean var82 = true;
            KeyboardKey var43 = new KeyboardKey(var62);
            long var49 = 8867564979355996894L;
            var18.register(var35, (IBindable)var43);
         }
      } catch (Throwable var6) {
         long var33 = 8874340776052159907L;
         throw a(var6);
      }

      long var19 = 8874034954733841079L;
      long var44 = 8879440652519805077L;
      C_D4316F.Վ.subscribe(this);
   }

   private static void ě(class_2561 var0, int var1, class_2583 var2, int var3) {
      long var4 = b ^ 75864883758491L;
      if (g<"Þ">(g<"I">(-6454802292881345238L, var4), -6453055736346257263L, var4) != null) {
         short var10004 = 17021;
         long var10005 = 2435674974960465893L ^ var4;
         class_5250 var18 = g<"ý">(g<"ý">("RusherHack", -6453184920554752131L, var4), -6450535601725009062L, var4);
         short var19 = 12693;
         long var10006 = 122838533868373004L ^ var4;
         class_7591 var9 = new class_7591(var1, null, var18, g<"ý">("f\\GAQ[|HWB", -6454022336816659863L, var4));
         class_5250 var12 = g<"ý">(g<"ý">("\u001a", -6453184920554752131L, var4), -6450535601725009062L, var4);
         int var10001 = 20041;
         long var10002 = 7695775434370300890L ^ var4;
         var12 = g<"å">(var12, g<"å">(g<"ý">("rusherhack", -6450535601725009062L, var4), var2, -6450742694936286009L, var4), -6449698293597692173L, var4);
         var10001 = (short)24845;
         var10002 = 4828211576036889753L ^ var4;
         class_5250 var10 = g<"å">(var12, g<"ý">(g<"ý">("] ", -6454022336816659863L, var4), -6450535601725009062L, var4), -6449698293597692173L, var4);
         byte[] var14 = g<"I">(-6466303363380267830L, var4);
         var10001 = c<"v">(27057, 5551479314156022612L ^ var4);
         boolean var10003 = true;
         byte[] var6;
         g<"å">(
            g<"ý">(var6 = g<"ý">(var14, var10001, -6465143843924227089L, var4), -6465879488419934135L, var4),
            g<"I">(-6466303363380267830L, var4).length,
            var3,
            -6452076331895647241L,
            var4
         );
         class_7469 var8 = new class_7469(var6);
         g<"å">(
            g<"å">(g<"Þ">(g<"I">(-6454802292881345238L, var4), -6455394805344105844L, var4), -6451408949898763774L, var4),
            g<"å">(var10, var0, -6449698293597692173L, var4),
            var8,
            var9,
            -6465830268156657890L,
            var4
         );
      }
   }

   static {
      long var20 = b ^ 46555109580192L;
      e();
      g<"ý">(null, -121957941751976972L, var20);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[14];
      int var16 = 0;
      String var15 = "P\u0094\"\u0090&\u00063Ý\u00070ÖgïyÕ\u0015uhÇ~\u0088¶j·Ûy,ûO\n#Â\u0010\u008a~Ù\u0005Õ{a¿\"\u0002õ\u0002¶ÅhÄ@\u008b¥\u0015é\u0014\u0019§\u0016*Âç¬ø6Hðí\u0012\u0091\u0004ìXûñ^\u009cTÏ\u0013Û\u0015L\n6ôÔl\u0091Äû^1ô°ÚÒÆj¤\u000b¹I\u008d2\u0006&Rk~Ô\u0099=\u0006B@íö\u0004R\u0010ubQ\u008e¦\bZ\u000bã¹\f\u0013¢u¡YWUÐë:õÇ\u008a¡\u0015\u008b\fOWt\u0004³\u0012·ÓóbïýÕj\\\"mÓÜPÑ®à~\u0098öF's%n\u0010\u001c)ØM\u0004îÕ\u001c¼\u0093b.¦\u0085M\u000f@.$Ú\u0012\u0004$¬nÌ.\u009a\u0010 M]GÅ\u00adÑ÷î=C\u009eLuË¬æÓOÂfzp«Æý&a\u008a£pÖÿê\u009b\u0011\u0015<d\u008f\u009d|n¬ÛÖ©\u001cMÃ·EP\u000fMÄ\u007fK\u0096yM(wi\u0003¬z\u0001jQÔßÑFñ\u0095´óÌ±{âCZ\ni3À\u008b\u008fÉðµb\u0097\u0001\u0088H{ôyn´4\"\u0019ê_2\u0012_ÿ«\u001fþM8\u0080Æ\u00ad+êÂ\u007fâJY«lï\u0090LS\u0010àd\f\u008e\u008d\u001b\u0003µ2FhSÕ\u001b´D8¢K\u0093|-FùïCQZºÍÙ\"\u0016c)Ç\u0084c(°ÿ\u009a4-\u0091\u0018Ä\"°\u0001\u001au¨Z#Mé\u0094\u00001Jå÷5\u0012ìùs!ï«¸r@<Ë4}ú\u0019ÂßAó\u009dé:++î\u0013\u0002\u0086\u007feW\u0091÷æNÕÐSZ\u0004ù´\u0085|ë\tVµ\u0082Ð\u0083Î~\u0095K\u009f\u001az\u0090§âöþ&1\u001fá\u0016\u009fÈÞfÙ \u008a?QÂ\u0014Túk\u008föRÒÕlËZ%BiÄ\u008fòXÔ-ca(1yo\u009f\u0018£;²\u009e~\u0098ûü\u001dc]\b¢^\u001a\u0017se\u0088D\u0088öÙý";
      int var17 = "P\u0094\"\u0090&\u00063Ý\u00070ÖgïyÕ\u0015uhÇ~\u0088¶j·Ûy,ûO\n#Â\u0010\u008a~Ù\u0005Õ{a¿\"\u0002õ\u0002¶ÅhÄ@\u008b¥\u0015é\u0014\u0019§\u0016*Âç¬ø6Hðí\u0012\u0091\u0004ìXûñ^\u009cTÏ\u0013Û\u0015L\n6ôÔl\u0091Äû^1ô°ÚÒÆj¤\u000b¹I\u008d2\u0006&Rk~Ô\u0099=\u0006B@íö\u0004R\u0010ubQ\u008e¦\bZ\u000bã¹\f\u0013¢u¡YWUÐë:õÇ\u008a¡\u0015\u008b\fOWt\u0004³\u0012·ÓóbïýÕj\\\"mÓÜPÑ®à~\u0098öF's%n\u0010\u001c)ØM\u0004îÕ\u001c¼\u0093b.¦\u0085M\u000f@.$Ú\u0012\u0004$¬nÌ.\u009a\u0010 M]GÅ\u00adÑ÷î=C\u009eLuË¬æÓOÂfzp«Æý&a\u008a£pÖÿê\u009b\u0011\u0015<d\u008f\u009d|n¬ÛÖ©\u001cMÃ·EP\u000fMÄ\u007fK\u0096yM(wi\u0003¬z\u0001jQÔßÑFñ\u0095´óÌ±{âCZ\ni3À\u008b\u008fÉðµb\u0097\u0001\u0088H{ôyn´4\"\u0019ê_2\u0012_ÿ«\u001fþM8\u0080Æ\u00ad+êÂ\u007fâJY«lï\u0090LS\u0010àd\f\u008e\u008d\u001b\u0003µ2FhSÕ\u001b´D8¢K\u0093|-FùïCQZºÍÙ\"\u0016c)Ç\u0084c(°ÿ\u009a4-\u0091\u0018Ä\"°\u0001\u001au¨Z#Mé\u0094\u00001Jå÷5\u0012ìùs!ï«¸r@<Ë4}ú\u0019ÂßAó\u009dé:++î\u0013\u0002\u0086\u007feW\u0091÷æNÕÐSZ\u0004ù´\u0085|ë\tVµ\u0082Ð\u0083Î~\u0095K\u009f\u001az\u0090§âöþ&1\u001fá\u0016\u009fÈÞfÙ \u008a?QÂ\u0014Túk\u008föRÒÕlËZ%BiÄ\u008fòXÔ-ca(1yo\u009f\u0018£;²\u009e~\u0098ûü\u001dc]\b¢^\u001a\u0017se\u0088D\u0088öÙý"
         .length();
      char var14 = ' ';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         int var10001 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var38 = b(var19).intern();
            switch (var10001) {
               case 0:
                  var18[var16++] = var38;
                  if ((var24 += var14) >= var17) {
                     h = var18;
                     i = new String[14];
                     m = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[18];
                     int var3 = 0;
                     String var4 = "U°×C\u0007<d\u0080\u0005\u0094ô\u0010\nÒªö&'²\u000fÝ\u0007o\u0080a\u0090§\u001c\u0002Ã²íì¤x±y\u007f\u00ad}=/¶°\u0013FÉé\u008e\u0080Æ:\f\u0086¾ú\u0089L¹=¾\b]\u009eh\u0004qp\u0014ö\n\u0017cæFàG|\u0016a\u0012-~\u001ap¡@6\fº!®\u0017o\u0001\u0010\u0099ÊM\u0097kþ\u0013öí\u001e¹{Ò\u000b \u000fVÃçKã¡¹\u0014\u001dã+ôçÂÿI";
                     int var5 = "U°×C\u0007<d\u0080\u0005\u0094ô\u0010\nÒªö&'²\u000fÝ\u0007o\u0080a\u0090§\u001c\u0002Ã²íì¤x±y\u007f\u00ad}=/¶°\u0013FÉé\u008e\u0080Æ:\f\u0086¾ú\u0089L¹=¾\b]\u009eh\u0004qp\u0014ö\n\u0017cæFàG|\u0016a\u0012-~\u001ap¡@6\fº!®\u0017o\u0001\u0010\u0099ÊM\u0097kþ\u0013öí\u001e¹{Ò\u000b \u000fVÃçKã¡¹\u0014\u001dã+ôçÂÿI"
                        .length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var42 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var50 = -1;

                        while (true) {
                           long var8 = var42;
                           byte[] var10 = var0.doFinal(
                              new byte[]{
                                 (byte)((int)(var8 >>> 56)),
                                 (byte)((int)(var8 >>> 48)),
                                 (byte)((int)(var8 >>> 40)),
                                 (byte)((int)(var8 >>> 32)),
                                 (byte)((int)(var8 >>> 24)),
                                 (byte)((int)(var8 >>> 16)),
                                 (byte)((int)(var8 >>> 8)),
                                 (byte)((int)var8)
                              }
                           );
                           long var60 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var50) {
                              case 0:
                                 var28[var10001] = var60;
                                 if (var2 >= var5) {
                                    k = var6;
                                    l = new Integer[18];
                                    int var29 = c<"v">(9327, 421544541532257977L ^ var20);
                                    boolean var44 = true;
                                    byte[] var30 = new byte[var29];
                                    boolean var45 = true;
                                    int var46 = 5 >> 3;
                                    boolean var61 = true;
                                    int var52 = c<"v">(7097, 2565521914019365244L ^ var20);
                                    boolean var10005 = true;
                                    var30[var46] = (byte)var52;
                                    boolean var53 = true;
                                    var30[5 >> 2] = (byte)c<"v">(9571, 5829609725669244854L ^ var20);
                                    boolean var62 = true;
                                    int var54 = c<"v">(11068, 4637139737470235119L ^ var20);
                                    var10005 = true;
                                    var30[2] = (byte)var54;
                                    boolean var63 = true;
                                    int var55 = c<"v">(3025, 5462726293556449547L ^ var20);
                                    var10005 = true;
                                    var30[3] = (byte)var55;
                                    boolean var64 = true;
                                    int var56 = c<"v">(26594, 1208692312072469808L ^ var20);
                                    var10005 = true;
                                    var30[4] = (byte)var56;
                                    boolean var65 = true;
                                    int var57 = c<"v">(26672, 5983194916854772456L ^ var20);
                                    var10005 = true;
                                    var30[5] = (byte)var57;
                                    int var47 = c<"v">(17211, 2251349911142537696L ^ var20);
                                    boolean var66 = true;
                                    int var58 = c<"v">(26672, 5983194916854772456L ^ var20);
                                    var10005 = true;
                                    var30[var47] = (byte)var58;
                                    int var48 = c<"v">(22687, 2195705144678253126L ^ var20);
                                    boolean var67 = true;
                                    int var59 = c<"v">(23802, 1087651873173112357L ^ var20);
                                    var10005 = true;
                                    var30[var48] = (byte)var59;
                                    ϥ = var30;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var60;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "\u00149\u0011rú¥\n¡>Ì÷ú×î³@";
                                 var5 = "\u00149\u0011rú¥\n¡>Ì÷ú×î³@".length();
                                 var2 = 0;
                           }

                           byte var36 = var2;
                           var2 += 8;
                           var7 = var4.substring(var36, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var42 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var50 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var38;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "Ö\u001b\u008bá\u008c\u001cºN²}*ý½(¬<\n7\rCrnû¦h\u007f\u008bÉ\u008cÀ½ËV\u001dõ°!\u0086å¡¹%Ï\u0093°\u0080~n\u0002\u0005u÷Æ\u0092Î®@#µ\u0098Æç³ÅP\u0002Çë'A\u0003ãª\u008aÓ¤[Ô\u001d\rL}Á\u001f¥©${wÏq¨B\u0099íÈ\u0017X\u0099J\u0090å k+¯\u0089\u009dMðÀ\u0003I\u0085U\rBú\u0000\u000eÖ";
                  var17 = "Ö\u001b\u008bá\u008c\u001cºN²}*ý½(¬<\n7\rCrnû¦h\u007f\u008bÉ\u008cÀ½ËV\u001dõ°!\u0086å¡¹%Ï\u0093°\u0080~n\u0002\u0005u÷Æ\u0092Î®@#µ\u0098Æç³ÅP\u0002Çë'A\u0003ãª\u008aÓ¤[Ô\u001d\rL}Á\u001f¥©${wÏq¨B\u0099íÈ\u0017X\u0099J\u0090å k+¯\u0089\u009dMðÀ\u0003I\u0085U\rBú\u0000\u000eÖ"
                     .length();
                  var14 = '8';
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var10001 = 0;
         }
      }
   }

   @Subscribe
   private void δ(EventMouse$Key param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_0954A2.b J
      // 03: ldc2_w 33242563404839
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4052648760346822580
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_0954A2.ʢ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w -4051752469640127991
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse$Key.getAction ()I
      // 21: aload 4
      // 23: ifnonnull 59
      // 26: bipush 3
      // 27: bipush 1
      // 28: ishr
      // 29: dup
      // 2a: dup
      // 2b: pop2
      // 2c: if_icmpne ce
      // 2f: goto 3f
      // 32: ldc2_w -4048254018202384043
      // 35: lload 2
      // 36: pop2
      // 37: pop2
      // 38: checkcast java/lang/Throwable
      // 3b: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 3e: athrow
      // 3f: aload 0
      // 40: ldc2_w -4051299896592456890
      // 43: lload 2
      // 44: pop2
      // 45: pop2
      // 46: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse$Key.getButton ()I
      // 49: goto 59
      // 4c: ldc2_w -4048254018202384043
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: checkcast java/lang/Throwable
      // 55: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 58: athrow
      // 59: ifne ce
      // 5c: aload 1
      // 5d: ldc2_w -4035922052772331837
      // 60: lload 2
      // 61: pop2
      // 62: pop2
      // 63: getfield org/rusherhack/client/impl/C_0954A2.Ș Ljava/util/List;
      // 66: ldc2_w -4049067805523044302
      // 69: lload 2
      // 6a: pop2
      // 6b: pop2
      // 6c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 71: dup
      // 72: astore 5
      // 74: ldc2_w -4050901413757499689
      // 77: lload 2
      // 78: pop2
      // 79: pop2
      // 7a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 7f: ifeq ce
      // 82: aload 5
      // 84: ldc2_w -4051421033794108545
      // 87: lload 2
      // 88: pop2
      // 89: pop2
      // 8a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 8f: checkcast org/rusherhack/client/api/ui/notification/RenderableNotification
      // 92: aload 0
      // 93: ldc2_w -4051122834459699940
      // 96: lload 2
      // 97: pop2
      // 98: pop2
      // 99: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse.getMouseX ()D
      // 9c: aload 0
      // 9d: ldc2_w -4048947813066222793
      // a0: lload 2
      // a1: pop2
      // a2: pop2
      // a3: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse.getMouseY ()D
      // a6: aload 0
      // a7: ldc2_w -4051299896592456890
      // aa: lload 2
      // ab: pop2
      // ac: pop2
      // ad: invokevirtual org/rusherhack/client/api/events/client/input/EventMouse$Key.getButton ()I
      // b0: ldc2_w -4048644949628116552
      // b3: lload 2
      // b4: pop2
      // b5: pop2
      // b6: invokeinterface org/rusherhack/core/interfaces/IClickable.mouseClicked (DDI)Z 6
      // bb: pop
      // bc: aload 5
      // be: goto 74
      // c1: ldc2_w -4048254018202384043
      // c4: lload 2
      // c5: pop2
      // c6: pop2
      // c7: checkcast java/lang/Throwable
      // ca: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // cd: athrow
      // ce: return
   }

   @Subscribe(
      stage = Stage.PRE
   )
   private void Ɛ(EventRender2D var1) {
      long var2 = b ^ 72967827099246L;
      C_0954A2 var5 = this;
      long var10001 = 3287174378937802309L;
      var10001 = 3285419787415848492L;

      for (Runnable var10000 = var4 = this.ƴ.poll(); var10000 != null; var10000 = var4 = var5.ƴ.poll()) {
         long var10002 = 3281447099108005864L;
         var4.run();
         var10001 = 3287174378937802309L;
         var10001 = 3285419787415848492L;
      }
   }

   @Override
   public void chat(class_2561 var1, int var2, class_2583 var3, int var4) {
      long var5 = b ^ 82105240640689L;
      g<"ý">(-48327951828877094L, var5);
      int var10008 = 5 >> 2;
      g<"å">(this, var1, var2, var3, var4, (boolean)(5 >> 2), -46999459013022424L, var5);

      try {
         if (!g<"ý">(-52183593460177473L, var5)) {
            g<"ý">(new int[5], -45080947315250459L, var5);
         }
      } catch (class_151 var8) {
         throw g<"ý">(var8, -51823297743883837L, var5);
      }
   }

   @Override
   public void render(RenderContext param1, double param2, double param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_0954A2.b J
      // 003: ldc2_w 108403081448084
      // 006: lxor
      // 007: lstore 6
      // 009: ldc2_w -6237092130198726913
      // 00c: lload 6
      // 00e: pop2
      // 00f: pop2
      // 010: invokestatic org/rusherhack/client/impl/C_0954A2.ʢ ()[I
      // 013: astore 8
      // 015: aload 0
      // 016: aload 1
      // 017: astore 0
      // 018: astore 1
      // 019: aload 1
      // 01a: ldc2_w -6246779746507452304
      // 01d: lload 6
      // 01f: pop2
      // 020: pop2
      // 021: getfield org/rusherhack/client/impl/C_0954A2.Ș Ljava/util/List;
      // 024: aload 8
      // 026: ifnonnull 09a
      // 029: ldc2_w -6239894004573601332
      // 02c: lload 6
      // 02e: pop2
      // 02f: pop2
      // 030: invokeinterface java/util/List.isEmpty ()Z 1
      // 035: ifeq 058
      // 038: goto 049
      // 03b: ldc2_w -6241203176855787546
      // 03e: lload 6
      // 040: pop2
      // 041: pop2
      // 042: checkcast java/lang/Throwable
      // 045: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 048: athrow
      // 049: return
      // 04a: ldc2_w -6241203176855787546
      // 04d: lload 6
      // 04f: pop2
      // 050: pop2
      // 051: checkcast java/lang/Throwable
      // 054: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 057: athrow
      // 058: aload 1
      // 059: dup
      // 05a: ldc2_w -6235077364185787636
      // 05d: lload 6
      // 05f: pop2
      // 060: pop2
      // 061: invokeinterface org/rusherhack/client/api/render/IRenderable2D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D; 1
      // 066: aload 0
      // 067: ldc2_w -6233516701478103429
      // 06a: lload 6
      // 06c: pop2
      // 06d: pop2
      // 06e: invokevirtual org/rusherhack/client/api/render/RenderContext.graphics ()Lnet/minecraft/class_332;
      // 071: aload 1
      // 072: ldc2_w -6246729441782887689
      // 075: lload 6
      // 077: pop2
      // 078: pop2
      // 079: invokeinterface org/rusherhack/client/api/render/IRenderable2D.getFontRenderer ()Lorg/rusherhack/client/api/render/font/IFontRenderer; 1
      // 07e: ldc2_w -6248382797015124214
      // 081: lload 6
      // 083: pop2
      // 084: pop2
      // 085: checkcast org/rusherhack/client/api/render/font/IFontRenderer
      // 088: checkcast net/minecraft/class_332
      // 08b: invokeinterface org/rusherhack/client/api/render/IRenderer2D.begin (Lnet/minecraft/class_332;Lorg/rusherhack/client/api/render/font/IFontRenderer;)V 3
      // 090: ldc2_w -6246779746507452304
      // 093: lload 6
      // 095: pop2
      // 096: pop2
      // 097: getfield org/rusherhack/client/impl/C_0954A2.Ș Ljava/util/List;
      // 09a: ldc2_w -6233634011574208895
      // 09d: lload 6
      // 09f: pop2
      // 0a0: pop2
      // 0a1: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0a6: dup
      // 0a7: astore 2
      // 0a8: ldc2_w -6234334231626241948
      // 0ab: lload 6
      // 0ad: pop2
      // 0ae: pop2
      // 0af: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0b4: ifeq 0ff
      // 0b7: aload 2
      // 0b8: ldc2_w -6236066407097864756
      // 0bb: lload 6
      // 0bd: pop2
      // 0be: pop2
      // 0bf: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0c4: checkcast org/rusherhack/client/api/ui/notification/RenderableNotification
      // 0c7: aload 0
      // 0c8: ldc2_w -6248441477388163744
      // 0cb: lload 6
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: checkcast org/rusherhack/client/api/render/RenderContext
      // 0d2: invokeinterface org/rusherhack/client/api/render/IRenderable2D.render (Lorg/rusherhack/client/api/render/RenderContext;)V 2
      // 0d7: aload 8
      // 0d9: ifnonnull 118
      // 0dc: goto 0ed
      // 0df: ldc2_w -6241203176855787546
      // 0e2: lload 6
      // 0e4: pop2
      // 0e5: pop2
      // 0e6: checkcast java/lang/Throwable
      // 0e9: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ec: athrow
      // 0ed: aload 2
      // 0ee: goto 0a8
      // 0f1: ldc2_w -6241203176855787546
      // 0f4: lload 6
      // 0f6: pop2
      // 0f7: pop2
      // 0f8: checkcast java/lang/Throwable
      // 0fb: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0fe: athrow
      // 0ff: aload 1
      // 100: ldc2_w -6235077364185787636
      // 103: lload 6
      // 105: pop2
      // 106: pop2
      // 107: invokeinterface org/rusherhack/client/api/render/IRenderable2D.getRenderer ()Lorg/rusherhack/client/api/render/IRenderer2D; 1
      // 10c: ldc2_w -6247369611224184308
      // 10f: lload 6
      // 111: pop2
      // 112: pop2
      // 113: invokeinterface org/rusherhack/client/api/render/IRenderer2D.end ()V 1
      // 118: return
   }

   public void ԕ(Notification param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_0954A2.b J
      // 03: ldc2_w 67028007420832
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -6898041689699131445
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_0954A2.ʢ ()[I
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: instanceof org/rusherhack/core/notification/type/LivingNotification
      // 1b: aload 4
      // 1d: ifnonnull 76
      // 20: ifeq 8c
      // 23: goto 33
      // 26: ldc2_w -6893158736613626158
      // 29: lload 2
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/Throwable
      // 2f: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 32: athrow
      // 33: aload 1
      // 34: ldc2_w -6897303327426404307
      // 37: lload 2
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/client/impl/C_0954A2.ȝ Ljava/util/List;
      // 3d: aload 0
      // 3e: checkcast org/rusherhack/core/notification/type/LivingNotification
      // 41: ldc2_w -6895744108925365143
      // 44: lload 2
      // 45: pop2
      // 46: pop2
      // 47: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 4c: pop
      // 4d: aload 0
      // 4e: aload 4
      // 50: ifnonnull 7a
      // 53: goto 63
      // 56: ldc2_w -6893158736613626158
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast java/lang/Throwable
      // 5f: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 62: athrow
      // 63: instanceof org/rusherhack/client/api/ui/notification/RenderableNotification
      // 66: goto 76
      // 69: ldc2_w -6893158736613626158
      // 6c: lload 2
      // 6d: pop2
      // 6e: pop2
      // 6f: checkcast java/lang/Throwable
      // 72: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 75: athrow
      // 76: ifeq 8c
      // 79: aload 0
      // 7a: checkcast org/rusherhack/client/api/ui/notification/RenderableNotification
      // 7d: astore 0
      // 7e: aload 1
      // 7f: aload 0
      // 80: ldc2_w -6882875937034026910
      // 83: lload 2
      // 84: pop2
      // 85: pop2
      // 86: checkcast org/rusherhack/client/api/ui/notification/RenderableNotification
      // 89: invokevirtual org/rusherhack/client/impl/C_0954A2.Ŏ (Lorg/rusherhack/client/api/ui/notification/RenderableNotification;)V
      // 8c: return
   }

   @Subscribe
   private void ѷ(EventUpdate var1) {
      long var2 = b ^ 53299662441427L;
      long var10001 = 7496707792536490295L;
      List var10000 = this.Ș;
      Predicate var6 = LivingNotification::shouldKillSelf;
      long var10002 = 7508943251819620872L;
      var10000.removeIf(var6);
      var10001 = 7508863583128774750L;
      var10000 = this.ȝ;
      Predicate var8 = LivingNotification::shouldKillSelf;
      var10002 = 7508943251819620872L;
      var10000.removeIf(var8);
      var10001 = 7508863583128774750L;
      var10000 = this.ȝ;
      Consumer var10 = ITickable::tick;
      var10002 = 7497300287037057167L;
      var10000.forEach(var10);
   }

   @Override
   public void send(NotificationType param1, String param2, class_2561 param3, int param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_0954A2.b J
      // 003: ldc2_w 12455169792093
      // 006: lxor
      // 007: lstore 5
      // 009: aload 0
      // 00a: astore 8
      // 00c: ldc2_w -4920169378582903754
      // 00f: lload 5
      // 011: invokedynamic ý (JJ)[I bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 016: aload 3
      // 017: ldc2_w -4924649167108691884
      // 01a: lload 5
      // 01c: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -4920757039119894981
      // 024: lload 5
      // 026: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02b: astore 0
      // 02c: astore 7
      // 02e: ldc_w ""
      // 031: astore 9
      // 033: aload 2
      // 034: aload 7
      // 036: ifnonnull 099
      // 039: ldc2_w -4919959086729313895
      // 03c: lload 5
      // 03e: invokedynamic å (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 043: ifne 0d5
      // 046: goto 054
      // 049: ldc2_w -4923662532865313489
      // 04c: lload 5
      // 04e: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: athrow
      // 054: sipush 20695
      // 057: ldc2_w 6259306854246168707
      // 05a: lload 5
      // 05c: lxor
      // 05d: pop2
      // 05e: pop
      // 05f: ldc_w "[%s] "
      // 062: ldc2_w -4924409882468065361
      // 065: lload 5
      // 067: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06c: bipush 4
      // 06d: bipush 5
      // 06e: ixor
      // 06f: dup
      // 070: dup
      // 071: pop2
      // 072: anewarray 4
      // 075: bipush 1
      // 076: dup
      // 077: pop2
      // 078: dup
      // 079: bipush 2
      // 07a: bipush 5
      // 07b: iand
      // 07c: bipush 1
      // 07d: dup
      // 07e: pop2
      // 07f: aload 2
      // 080: aastore
      // 081: ldc2_w -4919702220594002180
      // 084: lload 5
      // 086: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: goto 099
      // 08e: ldc2_w -4923662532865313489
      // 091: lload 5
      // 093: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 098: athrow
      // 099: astore 9
      // 09b: aload 7
      // 09d: ifnull 11c
      // 0a0: ldc2_w -4919507409157752208
      // 0a3: lload 5
      // 0a5: invokedynamic ý (JJ)Z bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ifeq 0ca
      // 0ad: goto 0bb
      // 0b0: ldc2_w -4923662532865313489
      // 0b3: lload 5
      // 0b5: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ba: athrow
      // 0bb: bipush 0
      // 0bc: goto 0cb
      // 0bf: ldc2_w -4923662532865313489
      // 0c2: lload 5
      // 0c4: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c9: athrow
      // 0ca: bipush 1
      // 0cb: ldc2_w -4920866595646399791
      // 0ce: lload 5
      // 0d0: invokedynamic ý (ZJJ)V bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d5: aload 1
      // 0d6: ifnull 11c
      // 0d9: sipush 3444
      // 0dc: ldc2_w 6716654165103469861
      // 0df: lload 5
      // 0e1: lxor
      // 0e2: pop2
      // 0e3: pop
      // 0e4: ldc_w "[%s] "
      // 0e7: ldc2_w -4920216484239168837
      // 0ea: lload 5
      // 0ec: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f1: bipush 3
      // 0f2: bipush 5
      // 0f3: iand
      // 0f4: dup
      // 0f5: dup
      // 0f6: pop2
      // 0f7: anewarray 4
      // 0fa: bipush 1
      // 0fb: dup
      // 0fc: pop2
      // 0fd: dup
      // 0fe: bipush 3
      // 0ff: bipush 2
      // 100: ishr
      // 101: bipush 1
      // 102: dup
      // 103: pop2
      // 104: aload 1
      // 105: ldc2_w -4920715940734007012
      // 108: lload 5
      // 10a: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10f: aastore
      // 110: ldc2_w -4919702220594002180
      // 113: lload 5
      // 115: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: astore 9
      // 11c: ldc2_w -4918481851292968737
      // 11f: lload 5
      // 121: invokedynamic I (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 126: astore 2
      // 127: aload 1
      // 128: ifnull 252
      // 12b: ldc2_w -4935516305809729411
      // 12e: lload 5
      // 130: invokedynamic I (JJ)[I bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 135: aload 1
      // 136: ldc2_w -4919257444002922187
      // 139: lload 5
      // 13b: invokedynamic å (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 140: iaload
      // 141: tableswitch 268 1 5 46 46 111 175 240
      // 164: ldc2_w -4923662532865313489
      // 167: lload 5
      // 169: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16e: athrow
      // 16f: ldc2_w -4918774651704812315
      // 172: lload 5
      // 174: invokedynamic I (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 179: goto 187
      // 17c: ldc2_w -4923662532865313489
      // 17f: lload 5
      // 181: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: athrow
      // 187: bipush 0
      // 188: ifne 22e
      // 18b: aload 9
      // 18d: aload 0
      // 18e: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 193: ldc2_w -4917935154218588931
      // 196: lload 5
      // 198: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19d: aload 7
      // 19f: ifnull 27c
      // 1a2: goto 1b0
      // 1a5: ldc2_w -4923662532865313489
      // 1a8: lload 5
      // 1aa: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1af: athrow
      // 1b0: ldc2_w -4918774651704812315
      // 1b3: lload 5
      // 1b5: invokedynamic I (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ba: aload 9
      // 1bc: aload 0
      // 1bd: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 1c2: ldc2_w -4921266361023572448
      // 1c5: lload 5
      // 1c7: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cc: ldc2_w -4918481851292968737
      // 1cf: lload 5
      // 1d1: invokedynamic I (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d6: ldc2_w -4924284395908468002
      // 1d9: lload 5
      // 1db: invokedynamic I (JJ)Lnet/minecraft/class_124; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e0: ldc2_w -4918283291459064308
      // 1e3: lload 5
      // 1e5: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ea: astore 2
      // 1eb: aload 7
      // 1ed: ifnull 27c
      // 1f0: ldc2_w -4918774651704812315
      // 1f3: lload 5
      // 1f5: invokedynamic I (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fa: aload 9
      // 1fc: aload 0
      // 1fd: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 202: ldc2_w -4921624076206378580
      // 205: lload 5
      // 207: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20c: ldc2_w -4918481851292968737
      // 20f: lload 5
      // 211: invokedynamic I (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 216: ldc2_w -4922485467887166125
      // 219: lload 5
      // 21b: invokedynamic I (JJ)Lnet/minecraft/class_124; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 220: ldc2_w -4918283291459064308
      // 223: lload 5
      // 225: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22a: astore 2
      // 22b: goto 27c
      // 22e: goto 187
      // 231: ldc2_w -4918774651704812315
      // 234: lload 5
      // 236: invokedynamic I (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23b: aload 9
      // 23d: aload 0
      // 23e: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 243: ldc2_w -4922878925323761410
      // 246: lload 5
      // 248: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24d: aload 7
      // 24f: ifnull 27c
      // 252: ldc2_w -4918774651704812315
      // 255: lload 5
      // 257: invokedynamic I (JJ)Lorg/rusherhack/core/logging/Logger; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25c: aload 9
      // 25e: aload 0
      // 25f: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 264: ldc2_w -4917935154218588931
      // 267: lload 5
      // 269: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 26e: goto 27c
      // 271: ldc2_w -4923662532865313489
      // 274: lload 5
      // 276: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 27b: athrow
      // 27c: ldc2_w -4924065369336837260
      // 27f: lload 5
      // 281: invokedynamic I (JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 286: ldc2_w -4920440950375226171
      // 289: lload 5
      // 28b: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 290: checkcast org/rusherhack/client/impl/Enum_ABA5F0
      // 293: ldc2_w -4935409010324354721
      // 296: lload 5
      // 298: invokedynamic I (JJ)Lorg/rusherhack/client/impl/Enum_ABA5F0; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 29d: ldc2_w -4919574941091272592
      // 2a0: lload 5
      // 2a2: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a7: aload 7
      // 2a9: ifnonnull 2d2
      // 2ac: ifne 2d1
      // 2af: goto 2bd
      // 2b2: ldc2_w -4923662532865313489
      // 2b5: lload 5
      // 2b7: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2bc: athrow
      // 2bd: bipush 2
      // 2be: bipush 3
      // 2bf: ixor
      // 2c0: dup
      // 2c1: dup
      // 2c2: pop2
      // 2c3: goto 2d5
      // 2c6: ldc2_w -4923662532865313489
      // 2c9: lload 5
      // 2cb: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2d0: athrow
      // 2d1: bipush 0
      // 2d2: bipush 1
      // 2d3: dup
      // 2d4: pop2
      // 2d5: istore 0
      // 2d6: ldc2_w -4924065369336837260
      // 2d9: lload 5
      // 2db: invokedynamic I (JJ)Lorg/rusherhack/core/setting/EnumSetting; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2e0: ldc2_w -4920440950375226171
      // 2e3: lload 5
      // 2e5: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ea: checkcast org/rusherhack/client/impl/Enum_ABA5F0
      // 2ed: ldc2_w -4918882176931682428
      // 2f0: lload 5
      // 2f2: invokedynamic I (JJ)Lorg/rusherhack/client/impl/Enum_ABA5F0; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2f7: ldc2_w -4919574941091272592
      // 2fa: lload 5
      // 2fc: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 301: aload 7
      // 303: ifnonnull 32c
      // 306: ifne 32b
      // 309: goto 317
      // 30c: ldc2_w -4923662532865313489
      // 30f: lload 5
      // 311: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 316: athrow
      // 317: bipush 5
      // 318: bipush 2
      // 319: ishr
      // 31a: dup
      // 31b: dup
      // 31c: pop2
      // 31d: goto 32f
      // 320: ldc2_w -4923662532865313489
      // 323: lload 5
      // 325: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 32a: athrow
      // 32b: bipush 0
      // 32c: bipush 1
      // 32d: dup
      // 32e: pop2
      // 32f: istore 10
      // 331: new org/rusherhack/client/api/events/client/internal/EventNotification
      // 334: dup
      // 335: aload 1
      // 336: aload 3
      // 337: iload 0
      // 338: iload 10
      // 33a: invokespecial org/rusherhack/client/api/events/client/internal/EventNotification.<init> (Lorg/rusherhack/core/notification/NotificationType;Lnet/minecraft/class_2561;ZZ)V
      // 33d: astore 11
      // 33f: ldc2_w -4923919627240822213
      // 342: lload 5
      // 344: invokedynamic I (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 349: aload 11
      // 34b: ldc2_w -4920565754457278004
      // 34e: lload 5
      // 350: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 355: aload 11
      // 357: ldc2_w -4923616953147933740
      // 35a: lload 5
      // 35c: invokedynamic å (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 361: aload 7
      // 363: ifnonnull 387
      // 366: ifeq 378
      // 369: goto 377
      // 36c: ldc2_w -4923662532865313489
      // 36f: lload 5
      // 371: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 376: athrow
      // 377: return
      // 378: aload 8
      // 37a: iload 4
      // 37c: ldc2_w -4923824980262175694
      // 37f: lload 5
      // 381: invokedynamic å (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 386: iload 0
      // 387: aload 7
      // 389: ifnonnull 4a8
      // 38c: ifeq 4a6
      // 38f: goto 39d
      // 392: ldc2_w -4923662532865313489
      // 395: lload 5
      // 397: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 39c: athrow
      // 39d: ldc2_w -4921159168841707945
      // 3a0: lload 5
      // 3a2: invokedynamic I (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3a7: ldc2_w -4920440950375226171
      // 3aa: lload 5
      // 3ac: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3b1: checkcast java/lang/Boolean
      // 3b4: ldc2_w -4933948651915011024
      // 3b7: lload 5
      // 3b9: invokedynamic å (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3be: ifeq 3f4
      // 3c1: goto 3cf
      // 3c4: ldc2_w -4923662532865313489
      // 3c7: lload 5
      // 3c9: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ce: athrow
      // 3cf: aload 9
      // 3d1: ldc2_w -4918678840384844132
      // 3d4: lload 5
      // 3d6: invokedynamic ý (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3db: aload 3
      // 3dc: ldc2_w -4920078969448922315
      // 3df: lload 5
      // 3e1: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e6: goto 3ff
      // 3e9: ldc2_w -4923662532865313489
      // 3ec: lload 5
      // 3ee: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3f3: athrow
      // 3f4: aload 3
      // 3f5: ldc2_w -4934025843313010458
      // 3f8: lload 5
      // 3fa: invokedynamic å (Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3ff: astore 0
      // 400: ldc2_w -4920290262985243610
      // 403: lload 5
      // 405: invokedynamic I (JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 40a: ldc2_w -4920440950375226171
      // 40d: lload 5
      // 40f: invokedynamic å (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 414: checkcast java/lang/Boolean
      // 417: ldc2_w -4933948651915011024
      // 41a: lload 5
      // 41c: invokedynamic å (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 421: aload 7
      // 423: ifnonnull 47a
      // 426: ifeq 452
      // 429: goto 437
      // 42c: ldc2_w -4923662532865313489
      // 42f: lload 5
      // 431: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 436: athrow
      // 437: aload 0
      // 438: aload 2
      // 439: ldc2_w -4919034573638438655
      // 43c: lload 5
      // 43e: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Lnet/minecraft/class_5250; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 443: pop
      // 444: goto 452
      // 447: ldc2_w -4923662532865313489
      // 44a: lload 5
      // 44c: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 451: athrow
      // 452: ldc2_w -4924243070165096571
      // 455: lload 5
      // 457: invokedynamic ý (JJ)Lorg/rusherhack/client/api/system/Colors; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 45c: ldc2_w -4919099701686368540
      // 45f: lload 5
      // 461: invokedynamic å (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/setting/ColorSetting; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 466: ldc2_w -4921826198421810259
      // 469: lload 5
      // 46b: invokedynamic å (Ljava/lang/Object;JJ)Ljava/awt/Color; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 470: ldc2_w -4923419110087278174
      // 473: lload 5
      // 475: invokedynamic å (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 47a: istore 2
      // 47b: aload 8
      // 47d: aload 0
      // 47e: ldc2_w -4918481851292968737
      // 481: lload 5
      // 483: invokedynamic I (JJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 488: iload 2
      // 489: dup_x1
      // 48a: ldc2_w -4921583384757088222
      // 48d: lload 5
      // 48f: invokedynamic å (Ljava/lang/Object;IJJ)Lnet/minecraft/class_2583; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 494: iload 4
      // 496: bipush 2
      // 497: bipush 5
      // 498: iand
      // 499: bipush 1
      // 49a: dup
      // 49b: pop2
      // 49c: ldc2_w -4920948115647764028
      // 49f: lload 5
      // 4a1: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;IZJJ)V bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4a6: iload 10
      // 4a8: aload 7
      // 4aa: ifnonnull 4ed
      // 4ad: ifeq 4ee
      // 4b0: goto 4be
      // 4b3: ldc2_w -4923662532865313489
      // 4b6: lload 5
      // 4b8: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4bd: athrow
      // 4be: aload 8
      // 4c0: ldc2_w -4923231948147996554
      // 4c3: lload 5
      // 4c5: invokedynamic Þ (Ljava/lang/Object;JJ)Ljava/util/Queue; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ca: aload 8
      // 4cc: aload 3
      // 4cd: aload 1
      // 4ce: iload 4
      // 4d0: invokedynamic run (Lorg/rusherhack/client/impl/C_0954A2;Lnet/minecraft/class_2561;Lorg/rusherhack/core/notification/NotificationType;I)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_0954A2.lambda$send$1 (Lnet/minecraft/class_2561;Lorg/rusherhack/core/notification/NotificationType;I)V, ()V ]
      // 4d5: ldc2_w -4919837391761534447
      // 4d8: lload 5
      // 4da: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4df: goto 4ed
      // 4e2: ldc2_w -4923662532865313489
      // 4e5: lload 5
      // 4e7: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4ec: athrow
      // 4ed: pop
      // 4ee: return
   }

   private void Ȁ(int param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_0954A2.b J
      // 003: ldc2_w 8921477847742
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: astore 6
      // 00b: ldc2_w -5090458141385832747
      // 00e: lload 2
      // 00f: pop2
      // 010: pop2
      // 011: invokestatic org/rusherhack/client/impl/C_0954A2.ʢ ()[I
      // 014: ldc2_w -5091136540884095364
      // 017: lload 2
      // 018: pop2
      // 019: pop2
      // 01a: getstatic org/rusherhack/client/impl/Module_2F0796.Ό Lorg/rusherhack/core/setting/EnumSetting;
      // 01d: ldc2_w -5092420777087244762
      // 020: lload 2
      // 021: pop2
      // 022: pop2
      // 023: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 026: checkcast org/rusherhack/client/impl/Enum_32B1B3
      // 029: astore 8
      // 02b: astore 4
      // 02d: iload 1
      // 02e: aload 4
      // 030: ifnonnull 06a
      // 033: ifeq 06d
      // 036: goto 046
      // 039: ldc2_w -5095646723266201652
      // 03c: lload 2
      // 03d: pop2
      // 03e: pop2
      // 03f: checkcast java/lang/Throwable
      // 042: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 045: athrow
      // 046: aload 8
      // 048: ldc2_w -5088458553559879184
      // 04b: lload 2
      // 04c: pop2
      // 04d: pop2
      // 04e: getstatic org/rusherhack/client/impl/Enum_32B1B3.OFF Lorg/rusherhack/client/impl/Enum_32B1B3;
      // 051: ldc2_w -5086859167898806831
      // 054: lload 2
      // 055: pop2
      // 056: pop2
      // 057: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 05a: goto 06a
      // 05d: ldc2_w -5095646723266201652
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: checkcast java/lang/Throwable
      // 066: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 069: athrow
      // 06a: ifeq 06e
      // 06d: return
      // 06e: aload 6
      // 070: ldc2_w -5090774288039462605
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: getfield org/rusherhack/client/impl/C_0954A2.ȝ Ljava/util/List;
      // 079: ldc2_w -5091384874997225813
      // 07c: lload 2
      // 07d: pop2
      // 07e: pop2
      // 07f: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 084: astore 7
      // 086: aload 7
      // 088: ldc2_w -5093192368238020530
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 093: ifeq 115
      // 096: aload 7
      // 098: ldc2_w -5089243302423527962
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a3: checkcast org/rusherhack/core/notification/type/LivingNotification
      // 0a6: astore 0
      // 0a7: aload 4
      // 0a9: ifnonnull 110
      // 0ac: aload 8
      // 0ae: ldc2_w -5089375285063484451
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getstatic org/rusherhack/client/impl/Enum_32B1B3.ALL Lorg/rusherhack/client/impl/Enum_32B1B3;
      // 0b7: ldc2_w -5086859167898806831
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 0c0: ifne 106
      // 0c3: goto 0d3
      // 0c6: ldc2_w -5095646723266201652
      // 0c9: lload 2
      // 0ca: pop2
      // 0cb: pop2
      // 0cc: checkcast java/lang/Throwable
      // 0cf: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d2: athrow
      // 0d3: aload 0
      // 0d4: aload 4
      // 0d6: ifnonnull 107
      // 0d9: goto 0e9
      // 0dc: ldc2_w -5095646723266201652
      // 0df: lload 2
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: checkcast java/lang/Throwable
      // 0e5: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0e8: athrow
      // 0e9: ldc2_w -5094563832931771499
      // 0ec: lload 2
      // 0ed: pop2
      // 0ee: pop2
      // 0ef: invokevirtual org/rusherhack/core/notification/type/Notification.getID ()I
      // 0f2: iload 1
      // 0f3: if_icmpne 086
      // 0f6: goto 106
      // 0f9: ldc2_w -5095646723266201652
      // 0fc: lload 2
      // 0fd: pop2
      // 0fe: pop2
      // 0ff: checkcast java/lang/Throwable
      // 102: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 105: athrow
      // 106: aload 0
      // 107: ldc2_w -5095235875429994963
      // 10a: lload 2
      // 10b: pop2
      // 10c: pop2
      // 10d: invokevirtual org/rusherhack/core/notification/type/LivingNotification.kill ()V
      // 110: aload 4
      // 112: ifnull 086
      // 115: ldc2_w -5093954487616787953
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 11e: ldc2_w -5094529665127279191
      // 121: lload 2
      // 122: pop2
      // 123: pop2
      // 124: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 127: ldc2_w -5092813206444557017
      // 12a: lload 2
      // 12b: pop2
      // 12c: pop2
      // 12d: invokevirtual net/minecraft/class_329.method_1743 ()Lnet/minecraft/class_338;
      // 130: checkcast org/rusherhack/client/api/accessors/gui/IMixinChatComponent
      // 133: astore 7
      // 135: new java/util/HashSet
      // 138: dup
      // 139: invokespecial java/util/HashSet.<init> ()V
      // 13c: astore 0
      // 13d: aload 7
      // 13f: ldc2_w -5089700550064259045
      // 142: lload 2
      // 143: pop2
      // 144: pop2
      // 145: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinChatComponent.getAllMessages ()Ljava/util/List; 1
      // 14a: ldc2_w -5091384874997225813
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 155: astore 5
      // 157: aload 5
      // 159: ldc2_w -5093192368238020530
      // 15c: lload 2
      // 15d: pop2
      // 15e: pop2
      // 15f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 164: ifeq 29e
      // 167: aload 5
      // 169: ldc2_w -5089243302423527962
      // 16c: lload 2
      // 16d: pop2
      // 16e: pop2
      // 16f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 174: checkcast net/minecraft/class_303
      // 177: dup
      // 178: astore 9
      // 17a: ldc2_w -5087325749477137799
      // 17d: lload 2
      // 17e: pop2
      // 17f: pop2
      // 180: invokevirtual net/minecraft/class_303.comp_915 ()Lnet/minecraft/class_7469;
      // 183: dup
      // 184: astore 10
      // 186: aload 4
      // 188: ifnonnull 1b2
      // 18b: ifnonnull 1b0
      // 18e: goto 19e
      // 191: ldc2_w -5095646723266201652
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: checkcast java/lang/Throwable
      // 19a: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 19d: athrow
      // 19e: aload 5
      // 1a0: goto 159
      // 1a3: ldc2_w -5095646723266201652
      // 1a6: lload 2
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: checkcast java/lang/Throwable
      // 1ac: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1af: athrow
      // 1b0: aload 10
      // 1b2: ldc2_w -5090130225516054095
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: invokevirtual net/minecraft/class_7469.comp_925 ()[B
      // 1bb: dup
      // 1bc: astore 10
      // 1be: bipush 2
      // 1bf: bipush 5
      // 1c0: iand
      // 1c1: bipush 1
      // 1c2: dup
      // 1c3: pop2
      // 1c4: ldc2_w -5087273471009346577
      // 1c7: lload 2
      // 1c8: pop2
      // 1c9: pop2
      // 1ca: getstatic org/rusherhack/client/impl/C_0954A2.ϥ [B
      // 1cd: arraylength
      // 1ce: ldc2_w -5088954066791085803
      // 1d1: lload 2
      // 1d2: invokedynamic ý (Ljava/lang/Object;IIJJ)[B bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d7: ldc2_w -5087273471009346577
      // 1da: lload 2
      // 1db: pop2
      // 1dc: pop2
      // 1dd: getstatic org/rusherhack/client/impl/C_0954A2.ϥ [B
      // 1e0: ldc2_w -5093128061680438375
      // 1e3: lload 2
      // 1e4: invokedynamic ý (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e9: aload 4
      // 1eb: ifnonnull 231
      // 1ee: ifne 213
      // 1f1: goto 201
      // 1f4: ldc2_w -5095646723266201652
      // 1f7: lload 2
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: checkcast java/lang/Throwable
      // 1fd: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 200: athrow
      // 201: aload 5
      // 203: goto 159
      // 206: ldc2_w -5095646723266201652
      // 209: lload 2
      // 20a: pop2
      // 20b: pop2
      // 20c: checkcast java/lang/Throwable
      // 20f: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 212: athrow
      // 213: aload 10
      // 215: ldc2_w -5088548341159506068
      // 218: lload 2
      // 219: invokedynamic ý (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21e: ldc2_w -5087273471009346577
      // 221: lload 2
      // 222: pop2
      // 223: pop2
      // 224: getstatic org/rusherhack/client/impl/C_0954A2.ϥ [B
      // 227: arraylength
      // 228: ldc2_w -5091891434909032433
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: invokevirtual java/nio/ByteBuffer.getInt (I)I
      // 231: istore 10
      // 233: aload 8
      // 235: ldc2_w -5089375285063484451
      // 238: lload 2
      // 239: pop2
      // 23a: pop2
      // 23b: getstatic org/rusherhack/client/impl/Enum_32B1B3.ALL Lorg/rusherhack/client/impl/Enum_32B1B3;
      // 23e: ldc2_w -5086859167898806831
      // 241: lload 2
      // 242: pop2
      // 243: pop2
      // 244: invokevirtual java/lang/Enum.equals (Ljava/lang/Object;)Z
      // 247: aload 4
      // 249: ifnonnull 298
      // 24c: ifne 28a
      // 24f: goto 25f
      // 252: ldc2_w -5095646723266201652
      // 255: lload 2
      // 256: pop2
      // 257: pop2
      // 258: checkcast java/lang/Throwable
      // 25b: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 25e: athrow
      // 25f: iload 10
      // 261: aload 4
      // 263: ifnonnull 298
      // 266: goto 276
      // 269: ldc2_w -5095646723266201652
      // 26c: lload 2
      // 26d: pop2
      // 26e: pop2
      // 26f: checkcast java/lang/Throwable
      // 272: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 275: athrow
      // 276: iload 1
      // 277: if_icmpne 157
      // 27a: goto 28a
      // 27d: ldc2_w -5095646723266201652
      // 280: lload 2
      // 281: pop2
      // 282: pop2
      // 283: checkcast java/lang/Throwable
      // 286: invokestatic org/rusherhack/client/impl/C_0954A2.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 289: athrow
      // 28a: aload 0
      // 28b: aload 9
      // 28d: ldc2_w -5093731622192209443
      // 290: lload 2
      // 291: pop2
      // 292: pop2
      // 293: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 298: pop
      // 299: aload 4
      // 29b: ifnull 157
      // 29e: aload 0
      // 29f: ldc2_w -5093788396698070616
      // 2a2: lload 2
      // 2a3: pop2
      // 2a4: pop2
      // 2a5: invokeinterface java/util/Set.isEmpty ()Z 1
      // 2aa: ifne 328
      // 2ad: aload 7
      // 2af: dup
      // 2b0: ldc2_w -5089700550064259045
      // 2b3: lload 2
      // 2b4: pop2
      // 2b5: pop2
      // 2b6: invokeinterface org/rusherhack/client/api/accessors/gui/IMixinChatComponent.getAllMessages ()Ljava/util/List; 1
      // 2bb: aload 0
      // 2bc: ldc2_w -5094821954890087173
      // 2bf: lload 2
      // 2c0: pop2
      // 2c1: pop2
      // 2c2: checkcast java/util/Collection
      // 2c5: invokeinterface java/util/List.removeAll (Ljava/util/Collection;)Z 2
      // 2ca: pop
      // 2cb: dup
      // 2cc: ldc2_w -5094892694699829831
      // 2cf: lload 2
      // 2d0: pop2
      // 2d1: pop2
      // 2d2: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 2d5: pop
      // 2d6: invokedynamic run (Lorg/rusherhack/client/api/accessors/gui/IMixinChatComponent;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/api/accessors/gui/IMixinChatComponent.invokeRefreshTrimmedMessage ()V, ()V ]
      // 2db: ldc2_w -5094006235644026713
      // 2de: lload 2
      // 2df: pop2
      // 2e0: pop2
      // 2e1: checkcast java/lang/Runnable
      // 2e4: invokestatic org/rusherhack/client/api/RusherHackAPI.schedule (Ljava/lang/Runnable;)V
      // 2e7: return
      // 2e8: astore 5
      // 2ea: ldc2_w -5089626349433496058
      // 2ed: lload 2
      // 2ee: pop2
      // 2ef: pop2
      // 2f0: getstatic org/rusherhack/client/C_D4316F.Ԥ Lorg/rusherhack/core/logging/Logger;
      // 2f3: sipush 3813
      // 2f6: ldc2_w 6566052443925341265
      // 2f9: lload 2
      // 2fa: lxor
      // 2fb: pop2
      // 2fc: pop
      // 2fd: ldc_w "Failed to filter chat notification!"
      // 300: ldc2_w -5094705858660704948
      // 303: lload 2
      // 304: pop2
      // 305: pop2
      // 306: checkcast java/lang/String
      // 309: bipush 3
      // 30a: bipush 1
      // 30b: ishr
      // 30c: dup
      // 30d: dup
      // 30e: pop2
      // 30f: anewarray 4
      // 312: bipush 1
      // 313: dup
      // 314: pop2
      // 315: dup
      // 316: bipush 3
      // 317: bipush 4
      // 318: iand
      // 319: bipush 1
      // 31a: dup
      // 31b: pop2
      // 31c: aload 5
      // 31e: aastore
      // 31f: ldc2_w -5086978852778732609
      // 322: lload 2
      // 323: invokedynamic å (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_0954A2.g (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 328: return
   }

   @Override
   public boolean shouldNotifyModuleToggles() {
      long var1 = b ^ 79724496919620L;
      long var10000 = -4640440622070980552L;
      long var10001 = -4634671481724313380L;
      Boolean var3 = (Boolean)Module_2F0796.x.getValue();
      var10001 = -4639178180840679383L;
      return var3;
   }

   public List<RenderableNotification> й() {
      long var1 = b ^ 74249111700275L;
      long var10001 = -6851703490682185257L;
      return this.Ș;
   }

   public static void ҵ(int[] var0) {
      Ǝ = var0;
   }

   public static int[] ʢ() {
      return Ǝ;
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21455;
      if (i[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/C_0954A2", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = h[var5].getBytes("ISO-8859-1");
         i[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, int.class, long.class));
      return var7;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_0954A2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9395;
      if (l[var3] == null) {
         byte[] var4 = new byte[]{
            (byte)((int)(var1 >>> 56)),
            (byte)((int)(var1 >>> 48)),
            (byte)((int)(var1 >>> 40)),
            (byte)((int)(var1 >>> 32)),
            (byte)((int)(var1 >>> 24)),
            (byte)((int)(var1 >>> 16)),
            (byte)((int)(var1 >>> 8)),
            (byte)((int)var1)
         };
         long var5 = k[var3];
         byte[] var7 = new byte[]{
            (byte)((int)(var5 >>> 56)),
            (byte)((int)(var5 >>> 48)),
            (byte)((int)(var5 >>> 40)),
            (byte)((int)(var5 >>> 32)),
            (byte)((int)(var5 >>> 24)),
            (byte)((int)(var5 >>> 16)),
            (byte)((int)(var5 >>> 8)),
            (byte)((int)var5)
         };
         Long var8 = Thread.currentThread().threadId();
         Object[] var9 = (Object[])m.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_0954A2", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         l[var3] = var15;
      }

      return l[var3];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_0954A2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int q(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (s[var4] != null) {
         return var4;
      } else {
         Object var5 = r[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 50;
               case 1 -> 11;
               case 2 -> 35;
               case 3 -> 0;
               case 4 -> 36;
               case 5 -> 32;
               case 6 -> 46;
               case 7 -> 49;
               case 8 -> 44;
               case 9 -> 37;
               case 10 -> 8;
               case 11 -> 14;
               case 12 -> 20;
               case 13 -> 23;
               case 14 -> 56;
               case 15 -> 6;
               case 16 -> 7;
               case 17 -> 9;
               case 18 -> 30;
               case 19 -> 21;
               case 20 -> 45;
               case 21 -> 33;
               case 22 -> 40;
               case 23 -> 16;
               case 24 -> 54;
               case 25 -> 52;
               case 26 -> 60;
               case 27 -> 48;
               case 28 -> 38;
               case 29 -> 63;
               case 30 -> 43;
               case 31 -> 29;
               case 32 -> 17;
               case 33 -> 39;
               case 34 -> 57;
               case 35 -> 10;
               case 36 -> 15;
               case 37 -> 41;
               case 38 -> 5;
               case 39 -> 47;
               case 40 -> 27;
               case 41 -> 19;
               case 42 -> 24;
               case 43 -> 58;
               case 44 -> 25;
               case 45 -> 28;
               case 46 -> 51;
               case 47 -> 3;
               case 48 -> 55;
               case 49 -> 31;
               case 50 -> 13;
               case 51 -> 34;
               case 52 -> 62;
               case 53 -> 4;
               case 54 -> 22;
               case 55 -> 2;
               case 56 -> 42;
               case 57 -> 26;
               case 58 -> 61;
               case 59 -> 1;
               case 60 -> 12;
               case 61 -> 53;
               case 62 -> 59;
               default -> 18;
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

            s[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void e() {
      r[0] = "I\u0016l-\nRU\fnq\u0010FE\u000f%`\u0014NC\n\u007f-\u0011JV\b%ʨ";
      r[1] = "\u000bF\u00104KU\u0015N\n{)I\u0012S";
      r[2] = "X\u0002Y\u000507F\nCJx7\\\u0000[\rq,\u001c3]\u0001z+Q\u0002[\u0001";
      r[3] = boolean.class;
      s[3] = "java/lang/Boolean";
      r[4] = ":(\bP8T$ \u0012\u001fpT>*\nXyO~\n\u0011_eT=,\f";
      r[5] = void.class;
      s[5] = "java/lang/Void";
      r[6] = "*l],\u000f\u007f&d\\gFs&n]m\u0006>*l\\n\rs=-yo\u0005e=bRn\r](s";
      r[7] = "g\u0010QG*uk\u0018P\fcyk\u0012Q\u0006#4g\u0010P\u0005(ypQu\u0004 op\u001e^\u0005(We\u000f\u0018+8sh\u001bY\u001b";
      r[8] = "kt\u001dQ\u0019%wn\u001f\r\u00031gmT\u001c\u0004\"a(\u001f\t\u000e>p(?\t\u000e>pD\u000f\f";
      r[9] = "kmQ1!|`b@~@rkiD$";
      r[10] = "p\u0017\"o-X\u007f\u0002z[Qz";
      r[11] = "A:][\u0005\u001eN/\u0005oy9";
      r[12] = "f1/G\rHz+-\u001b\u0017\\j(f\n\u0010Olm*\u0000\u0011Y'\u0001!\u0007\u001bph-)\u000e\u001aOK\";\f";
      r[13] = "Z\t\u0012>\u000fUF\u0013\u0010b\u0015AV\u0010[s\u0012RPU\u0017y\u0013D\u001b27y\u0013DT\u0019\u0019u";
      r[14] = "\u00184pc!O\u0004.r?;[\u0014-9.<H\u0012hu$=^Y-r4}s<#n";
      r[15] = "M6^WO\u0017Q,\\\u000bU\u0003A/\u0017\u001aQ\u000bG*MW\\\u0012KjL\rT\u000eQjp\u0017M\u0017V\u0006L\u0010Q\u0006G6";
      r[16] = "x.k`=]s!z/@E`&sf";
      r[17] = "zj<\u001d]guh?\u000e\u001a`i%\t\u0013\u0017qCd?\u000e\u0010q";
      r[18] = "z/5H;uy!mO|wu`\u0013Has";
      r[19] = "a:\n6wEdu:>5I";
      r[20] = "ZabJy6F{`\u0016c\"Vx+\u0007g*P}qJj3\\=p\u0010b/F=j\u0006a&VgvJ[/Tj`\u0016F&F`d\u0003n";
      r[21] = "{\u0000\"~\u0006'g\u001a \"\u001c3w\u0019k3\u0018;q\u001c1~Ы";
      r[22] = "<fLW-U |N\u000b7A0\u007f\u0005\u001a0R6:G\u00168G:zLW\u0013O4sN\u000b";
      r[23] = "44{8sH(.ydi\\8-2unO>hryuT=/\u007fwuT4(2XnI2 uu`I2)rBxM>";
      r[24] = "\u0018D9J-s\u001d\u000b\r^e|\u0017W*OLo\u0006U:_Pn\u0000@.F";
      r[25] = "\b:";
      r[26] = int.class;
      s[26] = "java/lang/Integer";
      r[27] = "&\u0014y\u0019\u0002N:\u000e{E\u0018Z*\r0T\u001cR,\bj\u0019\u0019V9\n0ķ";
      r[28] = "j!b\u000e\u0004\nv;`R\u001e\u001ef8+C\u0019\r`}iO\u0011\u0018l=b\u000e?3j4";
      r[29] = "\u001e97%\n\u0002k\u0019<*\u001bM\n\u00177!\u001f\u0017~";
      r[30] = "R%UK\u001d7Q+\rLZ5]jsKG1K";
      r[31] = "\u0019\b\u0004\u000eN}\u0016\n\u0007\u001d\tz\nG\"\u001d\u000fz\u0016\n\u0006\u0006\u000f`7\u0006\u001f\u000e\t`";
      r[32] = "|V;-:\u0016wY*b@\u0012dX:-v\u0016s";
      r[33] = "\u0018$V\nT\u0002\u0013+GE9\u0002\u00136S";
      r[34] = "Z<";
      r[35] = "%[>\u0016\u0016\u001d9A<J\f\t)Bw[\u000b\u001a/\u0007*]\u0010\u001c#G>\u00167\r>]0V\u0003";
      r[36] = "-@";
      r[37] = "uve\"U-uvr~Y\"o=r`Y7hL#9\u000eu";
      r[38] = ")TZNDO)TM\u0012H@3\u001fM\fHU4n\u001cU\u0011\u0015";
      r[39] = "\u0011(\\L\u00077\u000f F\u0003x7\u001e<O";
      r[40] = "f\u000e>\u0000kZm\u0001/O\u0017Cb\u0001)\u0003)S";
      r[41] = "mB\u0006\\\u0002\u0001mB\u0011\u0000\u000e\u000ew\t\u0011\u001e\u000e\u001bpxAAW";
      r[42] = "kWl\u0010{CkW{LwLq\u001c{RwYvm/\n \u0013";
      r[43] = "\u001cBFOnk\u001cBQ\u0013bd\u0006\tQ\rbq\u0001x\u0005T:3";
      r[44] = "\u0011E\u00108\"\n\u0012KH\u001bu\u0010\u001ef\u0013?j\u0001\t";
      r[45] = "Y%";
      r[46] = "P7u\u0000\u0016+P7b\\\u001a$J|bB\u001a1M\r2\u001fK";
      r[47] = "KP#U*3KP4\t&<Q\u001b4\u0017&)VjdI~";
      r[48] = "q\u0003W\u0004+eo\u000bMKDbi\u0003X\u0016";
      r[49] = "\u0007Z";
      r[50] = "I2";
      r[51] = "'vzY#U'vm\u0005/Z==m\u001b/O:L;E{\f";
      r[52] = "\u00005F#\t0\u00005Q\u007f\u0005?\u001a~Qa\u0005*\u001d\u000f\u0004>\\";
      r[53] = "j\u001aL_:\u0015v\u0000N\u0003 \u0001f\u0003\u0005\u0012$\t`\u0006__)\u0010lFl\u001d'\u0002d\u0004X";
      r[54] = "j\u0001";
      r[55] = "#\r0[iN?\u00172\u0007sZ/\u0014y\u0016wR)\u0011#[zK%Q6\u0016x^?\f8\u0007h\u0015+\n>[Rv%\u0007>\u001bXS-\u000b\u0014\u001avK#\u00112\u001bo";
      r[56] = "\u0011(";
      r[57] = "[^ TW\u0002EV:\u001b6\u0015[Z5A\n";
      r[58] = "2stY\u000b$,{n\u0016f>4~g[Q87|";
      r[59] = "\u001bA";
      r[60] = "V\u0000";
      r[61] = "\u0019\bDe`Z\u0005\u0012F9zN\u0015\u0011\r(}]\u0013TM$fF\u0010\u0013@*fF\u0019\u0014\r?k_\u0013To\"dF\u0018\u001dm$fF\u0010\u0013@*fF\u0019\u0014";
      r[62] = "\tBqw}Q\u0015Xs+gE\u0005[8:cM\u0003^bwfI\u0016\\8\u0012";
      r[63] = "\u0013\nO\u001c;_\r\u0002US\\^\u001c\u0019X\tzX";
      r[64] = "k\u0001\\yQ\u0018\u001e!Wv@W\u007f/\\}D\r\u000b";
      r[65] = "jV!K\u0016njV6\u0017\u001aap\u001d6\t\u001atwlfUH";
      r[66] = "\u007fa";
      r[67] = "W\b";
      r[68] = "\u0019\u0000~1[t\u0005\u001a|mA`\u0015\u00197|Fs\u0013\\wp]h\u0010\u001bz~]h\u0019\u001c7kPq\u0013\\Wp]h\u0010\u001bz~]h\u0019\u001c";
      r[69] = "\u000fy\u0013\u0002GE\u0011q\tM:U\u0011";
      r[70] = ">v3Ax\b\"l1\u001db\u001c2oz\ff\u00144j Ac\u0010!hzҐ";
      r[71] = "A7YP.h]-[\f4|M.\u0010\u001d3oKkM\u001b(iG+YP\u0019s[(m\u001b(iG+Y";
      r[72] = ")\u0015Z\n$f5\u000fXV>r%\f\u0013G:z#\tI\n7c/IoQ%{#\u0015uE5x\u00077t";
      r[73] = "SLP\r\u0014WOVRQ\u000eC_U\u0019@\nKYPC\r\u0007RU\u0010BJHLSJ^E\u000fA]J^L\b\fn[YG\u0003P]\\[F(MHWQJ\u0005CHWXM";
      r[74] = "n\u0011]\\s8G(AFqd]<QE:uZ/W\u0000zyA4TGwwA4]@:XZ)[H}uT)[AzBL-W\u0015";
      r[75] = ":\u000b\u0000\rN\u001f$\u0003\u001aB2\u000b>\u000e\u0019\u0001";
      r[76] = "yS\b\u000b\u0000\u000fyS\u001fW\f\u0000c\u0018\u001fI\f\u0015diM\u0017Y";
      r[77] = "Xb.t5\tDx,(/\u001dT{g9(\u000eR>,,\"\u0012C>=#7\u0019\u0019U??)\b";
      r[78] = "^| 6!GBf\"j;SRei{<@T 4}'FX` 6\u0011]^b\"y=aTz3q=U";
      r[79] = "~\nGga\u0012b\u0010E;{\u0006r\u0013\u000e*\u007f\u000et\u0016Tgr\u0017xVS0`\u0013t\u0015\u000e\n|\u000b~\nS";
      r[80] = "B_&]1F^E$\u0001+RNFo\u0010/ZHC5]*^]Aoɾ";
      r[81] = "'jSCI-;pQ\u001fS9+s\u001a\u000eW1-v@CR58t\u001aд";
      r[82] = "H>";
      r[83] = "\u0007D\u0004H\u0000}\fK\u0015\u0007l~\u0002I\u0017H@";
      r[84] = "I qiG\tU:s5]\u001dE98$Y\u0015C<biT\fO|e\"A\bO<qiv\u0013J=d\u0014P\bR;x ";
      r[85] = "\u0005yU.{y\u0018l\r\f:t\u0000j";
      r[86] = "M\\ES&aQFG\u000f<uAE\f\u001e8}G@VS5dK\u0000W\t=xQ\u0000a\u00155`wZK\u0011'";
      r[87] = "Jt\u0001W\u0017O?T\nX\u0006\u0000^Z\u0001S\u0002Z*";
      r[88] = "xg\u000e\u00132-d}\fO(9t~G^/*r;\fK%6c;\u001dD0=9P\u001fX.,Tt\u0007^%4{t\u000bQ%";
      r[89] = "^\t\neA\u001dB\u0013\b9[\tR\u0010C(_\u0001T\u0015\u0019eR\u0018XU\b=V\u0006E\bC(_\u0001T\u0015\u0019eZ\u0006A\u000e\u0019ev\u001eT\u0015\u0019\u0006\\\u001dB\u001eI\u0000V\u0011";
      r[90] = "#Nw\u0012j\u0016?TuNp\u0002/W>_t\n)Rd\u0012y\u0013%\u0012uJ}\r8O>_t\n)Rd\u0012q\r<Id\u0012]\u0015)Rdqw\u0016?Y";
      r[91] = double.class;
      s[91] = "java/lang/Double";
      r[92] = "j!yz-`v;{&7tf8070g`}w:+pw5\u007f7:f+\u001a]86vn2|8:";
      r[93] = "\u001a)\u0016\\\"K\u00063\u0014\u00008_\u00160_\u0011<W\u00105\u0005\\1N\u001cu\u0003\u0017>Z\u0010)_;\u0002[\u001b?\u0014\u00001\\\u0019>C6";
      r[94] = "=h\u001bcL0!r\u0019?V$1qR.R,7t\bc_5;4\u000e(P!7hR\u0004l <~\u0019?[7`^";
      r[95] = "ASI5S]AS^i_R[\u0018^w_G\\i\u000e(\f";
      r[96] = "\u0004h\u001e\u0019KG\u0018r\u001cEQS\bqWTU[\u000et\r\u0019XB\u00024\u000bRWV\u000ehWQV\\\u001f40qV\\\u001fH\u001cY]W\u0019\u007f\u000b";
      r[97] = "\r\bX6e\u0001\u0011\u0012Zj\u007f\u0015\u0001\u0011\u0011{{\u001d\u0007\u0014K6v\u0004\u000bTM}y\u0010\u0007\b\u0011Jr\u001a\u0006\u001fM[x\u001a\u0016\u001fGl";
      r[98] = "SA\u0014cua\u0015^P>\u000b~EE\t:gL\u0014\u0005Yd2\u001bQ\u0007\u0007fn\u007fWI\u000f \u000bg\u0018Y\u00199upD\u0003\u0012]v+QI\u0011-k*OWia7q\u0012\u0000\u001b/s%L9";
      r[99] = "%#MFozezQ[W\u007f!rX4njcrDY<0=rG4)86i\u0018Nia*t ";
      r[100] = "`E5U3\u00166O<CB\n8t\nkBFnFoD'\f?F**";
      r[101] = "9=}MSA06gY)N.'ngG\u007f 9pM)\u001c#gvDDNy9vG)D'/.J[Z'%t HK9nuRVK34\u001f\u0019C\u001d ;rK\u0019C 8\u001f";
      r[102] = "\u001d+\u007f\u0001'M\u00103%\u001dHG@>\"\u001e4PWQr\u000epG\\>\"\u0014%Z-8r\u001d6\u0007\u0012=#\f5=\u0011m)_qO_)}\u0001H";
      r[103] = "N\u0004Cp^N\u0014\u0000Xi=I\u000e\u0016 -T\u000f\u0019\u000bM(B\u0000\u0017j\u001ez\u0003[\u0012\u0007\u001bl\fUsWNp^R\f\rJkG1";
      r[104] = "%5m<\\4b0a~AMv$?\"FM%4` E0|rhxQM%4)\"]+ wi,\u001aM u:y\u0019?n1n' ";
      r[105] = "9\u0014(;,\u000e`\r/:-\u007fz\u00027.9\u0005\u0000V/.2\u00040Va 7N\u0000Sm(nFr\u001d)|0\u007f";
      r[106] = "V\u007fc\nw#\u0017\u007f&\u0005k\u001c\u001f\u0013d\u0004zyPm4\u001ak'\u0005";
      r[107] = "vbm<vV}9 !\u001cEzO~\"q9q?f)#\u0003l=u \u001c";
      r[108] = "\u00124\u0003\u001b`7\u0010f\u001dYjYlE+%hfM5TKj4Sw^";
      r[109] = "nlFXYogg\\L#`yvUrM\u000b'd\u001c\\Gfu>B\\D\u000b\u007f`T\u0004Iya`^^#2t6MQN`.hMR#";
      r[110] = "\u0012egBmDB<m\u0003{6Í\u0006n]-\u000fA::WzS\u0013";
      r[111] = "tBDFF`sMR\tZ\u0018\r}y4\u0001z<RKL\u0006u*\u001dW";
      r[112] = "\u001c\\j\f9#E_eqņE\u001a\u000e'\nguN\u0002tJ{E\u001f\\qK97Q\u0018%\u0015\u0000";
      r[113] = "G_dFj\u000e\u001eFcGk\u007f\u0011Iaqu\u0019\u0002~pY~\u0012\u0004Ig?+\u0002\u0007E`Y.AGK'?";
      r[114] = "8\u0016T{V81Q\u0017}6ԤV\u0015L,\u0007{&T\u0016%W";
      r[115] = "rUh\fb)t\u001b`J\u0007(f\u0017fPk\u001a1T8\t>My\u0006wZw2m\u0019jQ\u0007";
      r[116] = "X*YA&+\u0010-P\r=\u0017\u000b(\u0006Y!~\u0007\u0011\bY1zau\u0002\r}.\u00114X\u0004-\u0017";
      r[117] = ",\u000e(\\\u0005\u007f$Y|F`P\u000et\u001bc`ssP6I\u0003{$\u0004,";
      r[118] = "m\u0004brP|4\u0007m\u000fɹ\u001akTmf\u0010+7\u0007uo";
      r[119] = "Q\u000b\u000e\n3n\\ZQ\u0017BiKW\u001c\u0003B/[\u000e\t\n/}\u0001P\t\tBw_FQ\u00040i_L\u000bn#xA\u0007\n\u001c=xK]`R~|\u000b\u000f\u0012\u001c:(U6";
      r[120] = "@CY|\u0007\u000bI\u0004\u001azgҘ.\u001bYr\u0016\u0011T\u0017\u0019u\nq";
      r[121] = "\rlF\u001fAm\bm\u0015M\"l\u0006w\u0019sH~\u0013w\u000e\bK\"\u0000l\u007fJEw_sN\u0003\\c\u0015n\u007fO\u001eyU4\r\u0001Z-\u000b\r";
      r[122] = "p[i\u001c\u000bz)XfaƼ\u001cs\ti\u001aQf*\u000b!\u0011";
      r[123] = "Xyi.u}Z+wl\u007f\u0013\f?ry haxf..r\f}p! \u0013[%?!}c\u001a\u007f6qD";
      r[124] = "\u0007>1:?bGwxae\\UhoxUm\u00072\n|2<NktknfE\u000f";
      r[125] = "Lj,\u0000!o\u0015i#}ϵ\tJ<e\u0014|d\u0018f;\u0014\u007f";
      r[126] = "B\u0017u\u00045+\u0005\u0012yF(R\u0016\r${un\u0011Qq\t;*E\u000fH";
      r[127] = "Kf\u0007\u00115g\u00175\u001f\u0018L8\u0015p4\u0011'6r1\u0015\u0011>k\u0018jI\n'VN6\u0013Bu$\u0000rG\u001cL";
      r[128] = "Sv\u0003u\u0019BTy\u0015:\u0005:\u0007m\u000fn\u0003Aj*\u001b9\r[\u0007/\r6\u0003:PwB6^J\u0011-Kfg";
      r[129] = "b(\u000fJ&Dw1\n\u001fLԢ\u0005o\u0011\u001e}\u001au.K\u0017-#";
      r[130] = "\u001fG\f0(f\u0017\u0010X*MH*-%\u001aMj@\u0019\u0012%.b\u0017M\b";
      r[131] = ":|\u0005Q_Vc\u007f\n,ɳ0<,\nE\u001f\u0001`\u007f\u0012L";
      r[132] = "th\u001dd\u0010@(;\u0005mi\u000b a\u0004s\u00040#\u0004Zw\u0003M t\u001fuQ\u001dM>\u0000=XH=\u007fZ4\bq";
      r[133] = "\u001cK\u0012\u0010 l\u0014\u001cF\nEh\t\u0017\u001d\u0006,ks\u001a\u0012\u0010te\u0001\u0004\u0012\u001a.\u000f";
      r[134] = "##E\u007f}^b#\u0000paaΞOB|a\u0001v~\t q\u0005g";
      r[135] = "4k}c]\u0006n6gbXyupl|\f\u0003|Aj}\u0002\u0003\r3ha_@kp5$U\u0000\r";
      r[136] = "j\u001b\u001c\u0001\u007f\u00153\u0018\u0013|ˬslCVE,O8I\u0001\u0019~s";
      r[137] = "NN]f$mZQ@mTwQ_Ll8E\u0005\u001b\u001c6n\u0012E\u001dB01vCSJvT`QRA{+tNOJ\u000b";
      r[138] = ",9jpE3!h5m4 (c\u007fy4wpn>-F94:`\u0014";
      r[139] = "2!nS'\u001e1}}HV\u0004#\u0001wQ*\u0014Xvq\u0019g\\(7+\u00107e";
      r[140] = "Z\u0013\u00011<eP\u0001Q+CbL\u0011:n*5J\u001cWk<:D}\u00003s:\u0019\rAizj ";
      r[141] = "9-gQ=r\"b9_Of?v\u0003]svx)q\u00137\"&\u0010";
      r[142] = "\u001d\u000fgV\u001e \u001eStMo5\u0010\u0018~E\u0013[\u001d\u000fgV\u001e \u001eStMob\u0010\u0006+R^+\t\u0012aOo1\u001a\u001ea]\u00142F\rz,";
      r[143] = "= *&\u001d)4gi }ΛSwh:\u001a3)~/y\u001c";
      r[144] = "W\u000f\u001c5(xPM\u0003w\u0010qO\u001c\u0001 G%\u0012J[t\u0010fP\b\u001ctwa\u0012\u0017^";
      r[145] = "B\u001d\u0003G d\u001b\u001fKLCt\u0003\u0012\u0016P.d~N\u001c_ }\u0001\u0014\u0018D9\u001e";
      r[146] = "Yn\u0015zA3^,\n8y1Ml\fd\u0015\u0003\u0019(]<FT\u0019pQi\u001d.]~Po\u0006TYn\u0015zA3^,\n8y";
      r[147] = "\u001e9\u0010aCNHyM(A,HnWXXHbnPjUCJx+(PRNz\u001at\u0003JG\u0003";
      r[148] = ";\u0013\u001e!\u00156,OD*q# F\u0006\u0006@rz#G;I!#N\u0015a\u0017! #";
      r[149] = "*\u007f6?W7phpy\u0010\\|ks\u000eE raiGO2c7e5Q2im\u000f";
      r[150] = "\u001a{~N#sMv}ORc\u001cmWU9e\rptTR3\u001dtlC2e\u0017}z2";
      r[151] = "hBs9K\u0015=L$y5\u000f`G-\u0005_\u0003zS;~\\_iHJ9\t\u0004<\u00108wMPb)";
      r[152] = "xZ\u0001MrglE\u001cF\u0002}gK\u0010GnO0\bN\u0011<\u0018sI\tY:\u007ft\u000b\u0016\u001b\u0002jgF\u001dP}~x[\u0016 ";
      r[153] = "\rH.O\u0019LU\u000fk\u000fUqR\u001a!IkO]I;T\u0006JKF55";
      r[154] = "~}\f$Xdyr\u001akD\u001c\f_4\n&%%n\u000f(^\"*x@4";
      r[155] = "J\"ECn\u001f\u00105\u0003\u0005)t\u001c6\u0000qj\b\u000f<\u001a;v\u001a\u0003j\u0016Ih\u001a\t0|";
      r[156] = "\u001cC@XB)\u0015\u0004\u0003^\"տr\u0014P\u0006\u001e-\tA^Q^";
      r[157] = "\u0000~* \f\u0011\u00060\"fi\u0010\u0014<$|\u0005\"E{x$Qu\u0013-8a\u0018\u000e\u0010q+zi\u0007\u00141)k\u0016\u0013\u000b,\"\u001b";
      r[158] = "BB(\u000ecY\u0004[$[zc\u0014V%${\u001e\u0000V\ta%\u0019EE>^wR\u0014Y5a";
      r[159] = "\u0019d\u0001\u001as\u000f\u001b6\u001fXyai\u001f#${^FeVJy\fX'\\";
      r[160] = "Cz\u001e\r)\u0011\u0000'[\u0007iw\u0015r\u001am}\u001e\u001eA\u000fSm\u001az&\u0003Ep\u0011\u000b W\u0006a\nz";
      r[161] = "h8eb\u001e,0\u007f \"R\u00111na^\u0001a-\u0007 {\\ hwa!UpQ";
      r[162] = "\u000e\u000e\u0001zv#\u0007\u0005\u001bn\f*\u0007\u0011\nswGG\u0006[~h*\u0015\\\u0005~kGG\u0006[~h*\u0015\\\u0005~kGD\u000fS&57\u0005UZv\f";
      r[163] = "c\u0014 w~Y6\u001aw7\u0000Ow\u0005~1\u0000H`\u0003c:{K<\u0010xK<\u001egE 9rZ3\u001b\u0019";
      r[164] = "`6IP\u0007wgtV\u0012?ut4PNSG\"v\t\u0012\u000e\u0010x&@\u0018Ubf&JB?ig1I\u0011Xn%.\u000b)";
      r[165] = "ha5vXem`f$;vpzk`;qg|vk@r;om\u001a\u0002|n0r+Kezzo\u001a\u0007'`:5hIc4d\f";
      r[166] = "\u001c\"]`5\u0002E!R\u001dұd\u001az\u0017$fXNp@x4d\u001f\"F'5\u0016Qf\u0012y\f";
      r[167] = "\u001a>g\u000f\u0004\u0006Zg{\u0012<\u0004\u0019zK\u001b@|\u0005hzLV\u000e\u001bhp\u0016<\u001d\nv;\u0017N\u0003\n|a}BD\tt2\u0007\u0002\u001d\u0015i\n";
      r[168] = "\u001a+\u0019B\u0018-\u0006m\u0012]%'\u0013mt\f\u0014'A\u007f\u0011FE'\u0004\u0011\u001f_W2\u0014~\u0014\u0004\u001a/~";
      r[169] = "zQ6S\u0010>&\u0002.Zif/QH\u0004\u00001)\\%\u0001\u0016>'=rYY>zM3\u0003PnC";
      r[170] = "\u001dv/6.DDu KԊ\"\u001b b-p^E#</y\"\u001ev4q.PP2`/\u0017";
      r[171] = "\u0013('j7\u0010I,<sT\u0005S' eTS@7?j.\nB\u007f4\t";
      r[172] = "p\u0004u{\u0014\u0014xS!aq(Vn]J78\u001f[+e\u0001\u0012|S|1\u001b";
      r[173] = "\u007f\u0014\u0017\"T\u001b%\u0010\u000b;\u0010# \u0016\n?jE:{\u001b-[\u0012,\t\u0005-QHF\u001a\u00143\u001aI4\u0004\u00149@#";
      r[174] = "Fw\u0004iY9\\+\u0011se.Tn\u001dp\t\u001c\u0000-A,e0AoCi\u001fv^+\u001e\u0017";
      r[175] = "\u000f\u000bOVOSV\u0012HWN\"Y\u001dJuZDZ\u001dLBM\"\u000f\f\u000bPK[H\t\u0007\u0012V\"";
      r[176] = "WtzU/\b_#.OJ\rQ!y% \u0006D>e^#ZW%\u0014";
      r[177] = "\u0012\u0010\u001d<\u001b.J\u000bI9\"%R\u000b]oX?E\f&:K`E\u0000K?]oKa\u001a8Hd\u0016\u0013T|\u001c:/";
      r[178] = "P6P}ZE\b-\u0004xcM\n<\u0017EZU\t%W;\u0013OP5\u001bE_\t\u0007}R7\u0011MS#k";
      r[179] = "\u0001\u0011[$(.AHG9\u0010;\u0012Uw0lT\u001eGFgz&\u0000GL=\u00105\u0011Y\u0007<b+\u0011S]V";
      r[180] = "L4\\\u0018Q;Y-YM;3F5\u007f\u0015_!FI\u001f\u0015\u00056J$\u001a\u0003\n8+";
      r[181] = "\u007f.\u000fA;J\u007f`\u0001Dqz)*\n_ \u001b-+c\u001e=J%5\u001eG{B}!c";
      r[182] = "st{-\u001a\u00052t>\"\u0006:ӎ\u0018|#\u0017_uf,=\u0006\u0001 ";
      r[183] = "z\f\u001eC|v~\u0018\u001e\n\u001e1\u0017\r\u000e\u000edll\u000eR\u001d\u007f\u001d}\n\u001f\bof~V\f\u0013\u001e";
      r[184] = "KxH`2P\u001ev\u001f LTLi\u0017\\&FYi\u0000'%\u001aJrq`pA\u001f*\u0003.4\u0015A\u0013";
      r[185] = "\u0010L}MQI\u001e\u001c|MhV\u000e\u001b}\u0010?\u0001QF&|Q\u0000P\u0014(\u0003\u0005\u0005S\u0012(";
      r[186] = "\u007fKQh-\u0013>K\u0014g1,ѷ'Vf IyY\u0006x1\u0017,";
      r[187] = "WxFnJw\u000b+^g3'\u0012yBnO!\u0014\u0014\u00018L<\u001c)Y\u007f\t|P\u0014";
      r[188] = "':'\u0003\u0006-a#+V\u001f\u0017q.*)\u001eje.\u0007l@m =1S\u0012&q!:l";
      r[189] = "bQ]q2S;RR\fī5$SB7nQ\"\u001dJq\u000bT3\u001d\u001dfyJ3\u0017G\frK$\u0014\u0014ku\t;V,meEl\u0007^seO6m\u0016o;\u0004d\u001dW52T]Q\u0010f1\f/\u001fT2o5";
      r[190] = "N2\u007fASU[+z\u00149ǖ)ua\u0015\b\u000bY4;\u001cX2\u0015sh\u001f\u0000@[7<A9";
      r[191] = "\u0014j\b76>D|\u0001ag\u000fVp\u0002lqAJv\u001ddusLj\u0017\rcbQv\tv`>BmxgdsW}\u0003d8`L\f";
      r[192] = "D8\u001c\u0012S~\u00058Y\u001dOAɑT\u001b\u0011O!\u0011ePM_%\u0000";
      r[193] = "f__t\u0012\\;HR\u007fZ?:C\u001fcNt;E\t{NS_\u001d\u0018&]X`OSwAS_\u001d\u0018&]X`OSwAS_E\fh\u0012U-[\fbH?eGR)\u001aO$\u001d[y#";
      r[194] = "u\fv?c{|K59\u0003Շ\u001b\b|c;8kPg7>";
      r[195] = "$~o\u0007JS1gjR ϯC9qS\u0011\r3x+ZA4";
      r[196] = "\u0002\u0005P o\u0019[\u0006_]ɞ\u007f\\WQl<\rBW[6VC\u0001S\u001bd$\rE\u0007E]";
      r[197] = "D;E\u0002M\u000eN)\u0015\u00182\u0018Y1\u001ac\f\t\u0000?\u001f\u000e\t\u001f\u000f1~";
      r[198] = "b1eV5r;2j+e\u00148mfE=(24~E\fq=\u007fz\u001a0{dgz+";
      r[199] = "O>n\nLz\u0019>|\u001d\nD\u0017=I\u001f\u0010/\u001b\"f\u001b\u001aDL%2GO4\r\u007f;\u0017v";
      r[200] = "V{Bu~VP5J3\u001b]B9w2aSI*,$vNU4W'*]NE";
      r[201] = "$+} !Y}q4!\u007f8gz?3 BpQ!(\u0007EysFp(\u0006wv+u>\ty\u0017x'\u007fR|z}1p\\\u001d";
      r[202] = "J=#u=j\u0016n;|D!\u001e4:b)\u0012\u00175]%x \u000bj;x'5\u001e*]&'kBh-g}b\u0012Q";
      r[203] = "KU4\u0011e\u001b\u001aQ7U\u0003\\\"]>Vy\u0001Y^bEbpHZ/Pr\u000bK\u0006<K\u0003";
      r[204] = "\u007f\u0002\u0002_K{7S\u001dLHA%]\u000bW+}zVU\nY3>\u0002\u000b3";
      r[205] = "7M_\u001c\u0019UsC^\u001a\u0002/`L\u000f\u0012\u0011x7\u0015_J}\u0016n\u0010\b\u0012\u0007R`\u0011\u000e\t";
      r[206] = "l>@mWt7,KeV\u0006>4DaU}UjAvU>*0\u001clT;U";
      r[207] = "lrE\fUs5qJqſ\u0015*pZJ\tq,>R\flt=>\u0005\u001b\u001ej=4_q\u0015k*7\f\u0016\u0012)5u4\u0010\u0002eb$F\u000e\u0002o8N\bM\u0006/j<F\tRqS";
      r[208] = "D\u0006O&_E\u0018UW/&\u0015\u0006'T7Z\u0005}PR\u007f\u0017M\r\u0011\bvGt";
      r[209] = "+\rb\u0013MJ~\u00035S3](\f&@3[(\u001a!^HXt\t:/\u000f\r/\\b]AI{\u0002[";
      r[210] = "SK\u0001\u0015+n[\u001cU\u000fNLz5(e!=R\u000b\n\u0006)j\u0006\u0011";
      r[211] = "k\t\u001e6Kgc^J,.zm]\r+U\u0004=W\f&^|8\u0006H%P\u0004";
      r[212] = "]2F\u001d\u000b\u000eUe\u0012\u0007n-sDtm\u0001]\\rM\u000e\t\n\bh";
      r[213] = "7c_rfDi`\u0001po8ad\u001fUM8og\u0013%kJqg\u0019\u007f\u0001";
      r[214] = "A\u001d\u000b\u0000\u0011nOM\n\u0000(q_J\u000b]\u007f&\u0001\u001fR1WzGYSCM&RC";
      r[215] = "9ZhAz`}TiGa\u001an[8OrM9\u0002k\u0012\u001e#`\u0007?Odgn\u00069T";
      r[216] = "\u0010#\u0017''%Dy\u001c}*AH3`'9=XH\u0017!qp\u00108V{x )";
      r[217] = "9=dTzkmgo\u000ew\u000fi:21\"f><?\\'p12^\u000b\u007f?1o.J%6aV";
      r[218] = "B.\u0012b\u000bPDzQs\u0010!\u0014&\u001cX\"k{*\u000er\\K\t4\u000ex\u0006!";
      r[219] = "R\u0018\r>Z[K@\u000e4bVZ]'>\u000eTlF\u0011#\tT7J\u00064\u001eHH\u001d\u000b7\u001f9";
      r[220] = "\u0015]\u007ft\u001eZL^p\tƛ<P\u000f5hXRZ\u001der";
      r[221] = "\bx9\u0015\u000fPSj2\u001d\u000e\"J~9\u0013\u001b_UxY\u0005JF\u0001g7\u001e\u0005\u0018\u000f\u0015eB\u001d\u0018\bg+\u0006IF1";
      r[222] = "CpPAc.K8\u0011\u0004iU\u001f#.\u0006?1Kq_\bo0K";
      r[223] = "Qn-;m1\tz(9QeYcJ-6vYtn66lxxw>0l4z+662Vcs5<\n";
   }

   private static Class r(long var0, long var2) {
      Class var5 = null;
      int var4 = q(var0, var2);
      Object var6 = r[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(s[var4]);
            r[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field i(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field j(Class var0, String var1, Class var2) {
      Field var3 = i(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = j(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field s(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = s[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = r(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = i(var12, var10, var11);
            if (var13 != null) {
               r[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = j(var14[var15], var10, var11);
                  if (var13 != null) {
                     r[var4] = var13;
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
               var12 = r(638066080762905L, 0L);
            }
         }
      }
   }

   private static Method i(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method j(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = i(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = j(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method t(long var0, long var2) {
      int var4 = q(var0, var2);
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = s[var4];
         int var7 = var6.indexOf(8);
         Class var8 = r(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = r(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = i(var23, var10, var15, var13, var14);
            if (var26 != null) {
               r[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = r(638066080762905L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = j(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     r[var4] = var19;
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
               var23 = r(638066080762905L, 0L);
            }
         }
      }
   }

   private static MethodHandle e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 222 && var8 != 255 && var8 != 'I' && var8 != 242) {
            var11 = t(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 229) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 253) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = s(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 222) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 255) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'I') {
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

   private static Object e(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = e(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite g(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("e".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_0954A2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
