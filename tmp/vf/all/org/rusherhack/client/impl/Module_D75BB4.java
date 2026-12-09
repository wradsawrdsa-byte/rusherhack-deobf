package org.rusherhack.client.impl;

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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Module_D75BB4 extends Module {
   private final BooleanSetting Ƒ;
   private final NullSetting ҍ;
   private final NumberSetting<Float> ţ;
   private final BindSetting Շ;
   private static final long a = C_D10D50.a(3499502494038493393L, -3215361188215699901L, MethodHandles.lookup().lookupClass()).a(266746730363337L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final Object[] f = new Object[71];
   private static final String[] g = new String[71];

   public ModuleCommand ԛ() {
      return null;
   }

   @Subscribe
   private void ˀ(EventBaritoneControl param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_D75BB4.a J
      // 003: ldc2_w 70839457379668
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2323378540121458869
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_0737C0.ʋ ()[Lorg/rusherhack/core/setting/Setting;
      // 011: astore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w 2322771066729590370
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_D75BB4.Շ Lorg/rusherhack/client/api/setting/BindSetting;
      // 021: ldc2_w 2323836662448501266
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast org/rusherhack/core/bind/key/IKey
      // 02d: ldc2_w 2322950869197987852
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokeinterface org/rusherhack/core/bind/key/IKey.isKeyDown ()Z 1
      // 038: aload 4
      // 03a: ifnull 08d
      // 03d: ifeq 06e
      // 040: goto 050
      // 043: ldc2_w 2323725510650556681
      // 046: lload 2
      // 047: pop2
      // 048: pop2
      // 049: checkcast java/lang/Exception
      // 04c: invokestatic org/rusherhack/client/impl/Module_D75BB4.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 04f: athrow
      // 050: aload 0
      // 051: bipush 4
      // 052: bipush 5
      // 053: ixor
      // 054: dup
      // 055: dup
      // 056: pop2
      // 057: ldc2_w 2321642281240000181
      // 05a: lload 2
      // 05b: pop2
      // 05c: pop2
      // 05d: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 060: return
      // 061: ldc2_w 2323725510650556681
      // 064: lload 2
      // 065: pop2
      // 066: pop2
      // 067: checkcast java/lang/Exception
      // 06a: invokestatic org/rusherhack/client/impl/Module_D75BB4.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 06d: athrow
      // 06e: aload 1
      // 06f: ldc2_w 2321781285359510050
      // 072: lload 2
      // 073: pop2
      // 074: pop2
      // 075: getfield org/rusherhack/client/impl/Module_D75BB4.Ƒ Lorg/rusherhack/core/setting/BooleanSetting;
      // 078: ldc2_w 2323836662448501266
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 081: checkcast java/lang/Boolean
      // 084: ldc2_w 2322016147376932559
      // 087: lload 2
      // 088: pop2
      // 089: pop2
      // 08a: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 08d: aload 4
      // 08f: ifnull 0f5
      // 092: ifeq 118
      // 095: goto 0a5
      // 098: ldc2_w 2323725510650556681
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast java/lang/Exception
      // 0a1: invokestatic org/rusherhack/client/impl/Module_D75BB4.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0a4: athrow
      // 0a5: ldc2_w 2316391795367006494
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: invokestatic java/lang/System.currentTimeMillis ()J
      // 0ae: ldc2_w 2321914555291045212
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getstatic org/rusherhack/client/impl/C_A3BEC9.ѣ Lorg/rusherhack/client/impl/C_A3BEC9;
      // 0b7: ldc2_w 2323541949101457862
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual org/rusherhack/client/impl/C_A3BEC9.getLastUpdate ()J
      // 0c0: lsub
      // 0c1: l2f
      // 0c2: aload 1
      // 0c3: ldc2_w 2323578815075671327
      // 0c6: lload 2
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: getfield org/rusherhack/client/impl/Module_D75BB4.ţ Lorg/rusherhack/core/setting/NumberSetting;
      // 0cc: ldc2_w 2323836662448501266
      // 0cf: lload 2
      // 0d0: pop2
      // 0d1: pop2
      // 0d2: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0d5: checkcast java/lang/Float
      // 0d8: ldc2_w 2316210482929751054
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: invokevirtual java/lang/Float.floatValue ()F
      // 0e1: ldc 1000.0
      // 0e3: fmul
      // 0e4: fcmpl
      // 0e5: goto 0f5
      // 0e8: ldc2_w 2323725510650556681
      // 0eb: lload 2
      // 0ec: pop2
      // 0ed: pop2
      // 0ee: checkcast java/lang/Exception
      // 0f1: invokestatic org/rusherhack/client/impl/Module_D75BB4.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 0f4: athrow
      // 0f5: ifle 118
      // 0f8: aload 0
      // 0f9: bipush 3
      // 0fa: bipush 5
      // 0fb: iand
      // 0fc: dup
      // 0fd: dup
      // 0fe: pop2
      // 0ff: ldc2_w 2321642281240000181
      // 102: lload 2
      // 103: pop2
      // 104: pop2
      // 105: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 108: goto 118
      // 10b: ldc2_w 2323725510650556681
      // 10e: lload 2
      // 10f: pop2
      // 110: pop2
      // 111: checkcast java/lang/Exception
      // 114: invokestatic org/rusherhack/client/impl/Module_D75BB4.a (Ljava/lang/Exception;)Ljava/lang/Exception;
      // 117: athrow
      // 118: return
   }

   public Module_D75BB4() {
      long var1 = a ^ 126539200335540L;
      Module_D75BB4 var5 = this;
      long var10000 = 6619868154721203029L;
      Setting[] var12 = C_0737C0.ʋ();
      short var10006 = 14994;
      long var10007 = 8987573239178296815L ^ var1;
      short var61 = 28370;
      long var10008 = 7720940989908494764L ^ var1;
      var10008 = 6618621609587695517L;
      super("Baritone", "Control Baritone settings", ModuleCategory.CLIENT);
      short var69 = 5315;
      long var10009 = 191183685450421183L ^ var1;
      var10009 = 6612509902723336989L;
      String var70 = "LagStop";
      short var78 = 6077;
      long var10010 = 1244337069414437062L ^ var1;
      var10010 = 6619041546524441227L;
      String var79 = "Pause baritone while the server's lagging";
      int var83 = 5 >> 2;
      int var10012 = 5 >> 2;
      long var10011 = 6612920330422994156L;
      this.Ƒ = new BooleanSetting(var70, var79, Boolean.valueOf((boolean)var83));
      short var62 = 31448;
      var10008 = 1959982090930109857L ^ var1;
      var10008 = 6612509902723336989L;
      String var63 = "Time";
      var10009 = 6618878933986174139L;
      Float var73 = 3.0F;
      var10010 = 6618878933986174139L;
      Float var81 = 1.0F;
      var10011 = 6618878933986174139L;
      this.ţ = new NumberSetting<>(var63, var73, var81, 10.0F);
      var10006 = 17340;
      var10007 = 6874433472433489094L ^ var1;
      var10007 = 6619041546524441227L;
      String var50 = "PauseBind";
      short var66 = 16456;
      var10008 = 4631512092430796599L ^ var1;
      var10008 = 6612509902723336989L;
      String var67 = "Custom key that pauses baritone while held";
      var10008 = 6612423068123531045L;
      this.Շ = new BindSetting(var50, var67, NullKey.INSTANCE);
      short var10005 = 6859;
      long var51 = 3195976194212126131L ^ var1;
      long var52 = 6619041546524441227L;
      this.ҍ = new NullSetting("BaritoneSettings");
      long var10002 = 6618229578905655746L;
      BooleanSetting var10001 = this.Ƒ;
      int var10004 = 3 & 5;
      Setting[] var27 = new Setting[3 & 5];
      int var39 = 1;
      var39 = 3 ^ 3;
      int var53 = 1;
      long var54 = 6620064835609700095L;
      var27[var39] = this.ţ;
      c<"u">(var10001, var27, 6619357280001498064L, var1);
      int var41 = 1;
      Setting[] var28 = new Setting[3];
      var41 = (boolean)1;
      var41 = 2 & 5;
      var53 = (boolean)1;
      long var56 = 6618229578905655746L;
      var28[var41] = this.Ƒ;
      var41 = 4 ^ 5;
      var53 = 4 ^ 5;
      long var58 = 6619183699275519362L;
      var28[var41] = this.Շ;
      boolean var59 = true;
      long var60 = 6612734325427884450L;
      var28[2] = this.ҍ;
      c<"u">(this, var28, 6618463156277471713L, var1);
      List var18 = c<"m">(c<"Z">(6620148017025245486L, var1), 6618289771948521787L, var1);
      var10002 = 6618577078568581299L;
      Iterator var4 = var18.iterator();
      Setting[] var3 = var12;

      while (true) {
         long var19 = 6618166151008021928L;
         if (!var4.hasNext()) {
            break;
         }

         long var20 = 6619768969480163825L;
         baritone.api.Settings.Setting var9 = (baritone.api.Settings.Setting)var4.next();

         try {
            String var13 = c<"u">(var9, 6618697822758901446L, var1);
            int var21 = 5 >> 3;
            int var10003 = 1;
            int var30 = 4 ^ 5;
            var41 = 4 ^ 5;
            long var33 = 6619932808052223021L;
            String var14 = var13.substring(var21, var30);
            long var22 = 6619006076802629677L;
            String var15 = var14.toUpperCase();
            String var23 = c<"u">(var9, 6618697822758901446L, var1);
            int var31 = 4 ^ 5;
            var41 = 4 ^ 5;
            long var34 = 6618908591703607743L;
            String var6 = var15 + var23.substring(var31);

            label29: {
               try {
                  var16 = var9;
                  if (var3 == null) {
                     break label29;
                  }

                  if (c<"u">(var9, 6619126445072672191L, var1) != Boolean.class) {
                     continue;
                  }
               } catch (Exception var7) {
                  long var24 = 6620216075515693801L;
                  throw a(var7);
               }

               var16 = var9;
            }

            baritone.api.Settings.Setting var10 = var16;
            BooleanSetting_6C21DD var11 = new BooleanSetting_6C21DD(var5, var6, (Boolean)c<"m">(var10, 6618800555066040534L, var1), var10);
            int var32 = 3 ^ 3;
            boolean var47 = true;
            long var35 = 6619255475001699358L;
            var11.setShouldSerialize((boolean)var32);
            long var25 = 6612734325427884450L;
            NullSetting var17 = var5.ҍ;
            var10003 = 2 ^ 3;
            Setting[] var26 = new Setting[2 ^ 3];
            int var37 = 1;
            var37 = 3 ^ 3;
            boolean var48 = true;
            var26[var37] = var11;
            c<"u">(var17, var26, 6619357280001498064L, var1);
         } catch (Exception var8) {
            if (var3 == null) {
               break;
            }
         }
      }
   }

   static {
      b();
      long var0 = a ^ 21576385925932L;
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
      String var6 = "äì\"\u0019.µ\u0083ò\u009a¨Ù\u0086\u0005_Q÷*æ\u0095Ò^\u0080ôó:\u008dÊ5k`ÓPª\u0014^i:²\u0083ip\u0004Ðêå\u001a·i µò\u0016\u0096óÈvúÝ_t\u009bïp\u0005½«&âCn\u001aµÐÁMük±±Ú8\u0006ZzIö\u0087\u009bñ¨\u001e'ò\u0088 ukeîjÁµ\u0095«T\u0085\u008cm÷¹ºì\u0012W\u007fé Ï\u0011A \u0012©g\u0098[:\u000e~à\u0098\u0082Ä\u0004ç-A \u001blí\u0019\\r_1¹å\u0087\u0010!t\u0001Ë\u0016vkS\u008f\u0011Om\u008bÅ¹PøÇ:°\u0010Ì\u0000Ì\"\u0010\u009c+ófñ¯\u00985H\u0096ñH2\u0088\u0098g¸w$\u0018\u00903\u0097\u0083Ð7\u0001\u0016«vµÜI D\u008d\u000eÈÎÜàjÍÁ\u009d}\u0003$Ñ\u0006\u0095¢>B,%d\u009c²T]k¸Eu*b\u0014\u0015¸d«@èÐêµ#\u0016@¢?ý\u0007 ×\u0095%I\u0002_íb·\u0013Ð~\u008f!\u0097óD¨9\u0016®ej?\u0007ðÙÍàhîr";
      int var8 = "äì\"\u0019.µ\u0083ò\u009a¨Ù\u0086\u0005_Q÷*æ\u0095Ò^\u0080ôó:\u008dÊ5k`ÓPª\u0014^i:²\u0083ip\u0004Ðêå\u001a·i µò\u0016\u0096óÈvúÝ_t\u009bïp\u0005½«&âCn\u001aµÐÁMük±±Ú8\u0006ZzIö\u0087\u009bñ¨\u001e'ò\u0088 ukeîjÁµ\u0095«T\u0085\u008cm÷¹ºì\u0012W\u007fé Ï\u0011A \u0012©g\u0098[:\u000e~à\u0098\u0082Ä\u0004ç-A \u001blí\u0019\\r_1¹å\u0087\u0010!t\u0001Ë\u0016vkS\u008f\u0011Om\u008bÅ¹PøÇ:°\u0010Ì\u0000Ì\"\u0010\u009c+ófñ¯\u00985H\u0096ñH2\u0088\u0098g¸w$\u0018\u00903\u0097\u0083Ð7\u0001\u0016«vµÜI D\u008d\u000eÈÎÜàjÍÁ\u009d}\u0003$Ñ\u0006\u0095¢>B,%d\u009c²T]k¸Eu*b\u0014\u0015¸d«@èÐêµ#\u0016@¢?ý\u0007 ×\u0095%I\u0002_íb·\u0013Ð~\u008f!\u0097óD¨9\u0016®ej?\u0007ðÙÍàhîr"
         .length();
      char var5 = 'P';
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

                  var6 = " ªõÖå·ªmBë6é¼È¯Ã(\u000f\u000b*x\u009aÅQÄµ\u00104m%?møý7\u0088\u008b\u009cÎZÛ\u0012\u00ad\u0091x\u0097³¡\u0098æÑ\bMBÚ£¾";
                  var8 = " ªõÖå·ªmBë6é¼È¯Ã(\u000f\u000b*x\u009aÅQÄµ\u00104m%?møý7\u0088\u008b\u009cÎZÛ\u0012\u00ad\u0091x\u0097³¡\u0098æÑ\bMBÚ£¾".length();
                  var5 = 16;
                  var12 = -1;
            }

            var13 = var6.substring(++var12, var12 + var5);
            var10001 = 0;
         }
      }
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7338;
      if (c[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_D75BB4", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_D75BB4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int i(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (g[var4] != null) {
         return var4;
      } else {
         Object var5 = f[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 31;
               case 1 -> 23;
               case 2 -> 5;
               case 3 -> 24;
               case 4 -> 51;
               case 5 -> 11;
               case 6 -> 44;
               case 7 -> 1;
               case 8 -> 50;
               case 9 -> 38;
               case 10 -> 9;
               case 11 -> 37;
               case 12 -> 43;
               case 13 -> 30;
               case 14 -> 48;
               case 15 -> 58;
               case 16 -> 52;
               case 17 -> 63;
               case 18 -> 57;
               case 19 -> 45;
               case 20 -> 40;
               case 21 -> 54;
               case 22 -> 55;
               case 23 -> 3;
               case 24 -> 56;
               case 25 -> 2;
               case 26 -> 25;
               case 27 -> 10;
               case 28 -> 17;
               case 29 -> 42;
               case 30 -> 41;
               case 31 -> 4;
               case 32 -> 34;
               case 33 -> 7;
               case 34 -> 0;
               case 35 -> 12;
               case 36 -> 61;
               case 37 -> 60;
               case 38 -> 59;
               case 39 -> 46;
               case 40 -> 26;
               case 41 -> 53;
               case 42 -> 18;
               case 43 -> 19;
               case 44 -> 8;
               case 45 -> 32;
               case 46 -> 47;
               case 47 -> 14;
               case 48 -> 13;
               case 49 -> 33;
               case 50 -> 62;
               case 51 -> 29;
               case 52 -> 20;
               case 53 -> 35;
               case 54 -> 36;
               case 55 -> 28;
               case 56 -> 27;
               case 57 -> 15;
               case 58 -> 6;
               case 59 -> 21;
               case 60 -> 16;
               case 61 -> 22;
               case 62 -> 49;
               default -> 39;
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

            g[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      f[0] = "]\u0011\u0002~2\u007fA\u000b\u0000\"(kQ\bK3/xWM\u001654~[\r\u0002~\u0002e]\u000f\u00001.YW\u0017\u00119.m";
      f[1] = boolean.class;
      g[1] = "java/lang/Boolean";
      f[2] = "\f|<zB\r\u0010f>&X\u0019\u0000eu7\\\u0011\u0006`/zY\u0015\u0013buɏ";
      f[3] = "SPp=CiOJraY}_I9p]uYLc=PlU\fdvEhULp=suRFDvEhULp";
      f[4] = "?L|\u0015y #V~Ic43U5Xd'5\u0010h^\u007f!9P|\u0015X0$JrUl";
      f[5] = ",\u0004\b\r\u0005k\u0005=\u0014\u0017\u00077\u001f)\u0004\u0014L&\u0018:\u0002Q\u0011 \u0003<\u000e\u0011\u0005k$-\u0013\u000b\u000b+\u0010s";
      f[6] = void.class;
      g[6] = "java/lang/Void";
      f[7] = "\u001c+;9N-\u0010/g1J+P\b(\"S6\u0011$,\u0011j\u000b";
      f[8] = "4}L\u007fx58y\u0010w|3xO[bx38{M";
      f[9] = "W\\\u0017\u0014*+KF\u0015H0?[E^Y7,]\u0000\u0003_,*Q@\u0017\u0014\u0016+UL\u0015H\u000b;LZ\u0019T?";
      f[10] = "\u0003o>?7d\b`/p\\p\nk8*pg\u0007";
      f[11] = "Q:z|U\u0000M x O\u0014]#31K\u001c[&i|N\u0018N$3ȋ";
      f[12] = "\\@'\u001c\riuy;\u0006\u000f5om+\u0005D$h~-@\u0019\"sx!\u0000\riTi<\u001a\u0003)`7";
      f[13] = "V:\u001d\u001bvBH2\u0007T\u0011CY)\n\u000e7E";
      f[14] = "\u000e\u001d\u001c\u0007ID\u0005\u0012\rH(J\u000e\u0019\t\u0012";
      f[15] = "\b\u00049\u001eWr\u0003\u000b(Q*j\u0010\f!\u0018";
      f[16] = int.class;
      g[16] = "java/lang/Integer";
      f[17] = "\\An\u0011:\u0004BIt^X\u0018ET";
      f[18] = "5(\u0016\u0011yA)2\u0014McU91_\\g]?4\u0005\u0011jD3t\u0017Zj@/(\u0014\u0011f[>/\u001dZ%y5>\u0004Sn";
      f[19] = "+W<\u0017,D\u0002n \r.\u0018\u0018z0\u000ee\t\u001fi6K8\u000f\u0004o:\u000b,D#~'\u0011\"\u0004\u0017 ";
      f[20] = "]\u0013L\u0017*+Q\u0017\u0010\u001f.-\u0011![\n*-Q\u0015MZ\r!K\u0006W\u00109";
      f[21] = "\u001c[VtzO\u0017TG;\u0017O\u0017IS";
      f[22] = "\u001f!Q2$0\u0003;Sn>$\u00138\u0018\u007f:,\u0015=B275\u0019}Ch?)\u0003}Y~< \u0013'E2\u0005&\u0002<Zp4$\u0002";
      f[23] = "Po-aX\u0000Lu/=B\u0014\\vd,F\u001cZs>aK\u0005V3,*K\u0001Jo/aG\u001a[h&*\u00048Py?#O6^i/(E\u0007F";
      f[24] = "\n\u0005\u0012A\bf\u0001\n\u0003\u000e`f\u000f\u0005\u0010";
      f[25] = float.class;
      g[25] = "java/lang/Float";
      f[26] = ":a1bP)&{3>J=6xx/M.0=%)V(<}1bl)9\u007f\u0005)V(<}1";
      f[27] = "|\u0001]\n%Jw\u000eLEIIy\fN\ne";
      f[28] = "[Mb8\u001a\"GW`d\u00006WT+u\u0007%Q\u0011pb\u0001;G\u0011Vb\u001a>ZXPb\u0001;G";
      f[29] = "\u0005\t-\u0002\u00028\u0019\u0013/^\u0018,\t\u0010dO\u001f?\u000fU(E\u001e)D\u0010/U^\u0003\u001f\u0017&g\u00154";
      f[30] = "C~\u0011\u00102q_d\u0013L(eOgX],mIb\u0002\u0010!tE\"\u0010[!pY~\u0013\u0010#kAa\u0017P$*ac\u0012K,aoc\u001bS!jH";
      f[31] = "\u001blIO11\u0007vK\u0013+%\u0017u\u0000\u0002,6\u00110L\b- ZuK\u0018m\r?{W";
      f[32] = "XS\u001b\n0yS\\\nEMlAF\b\u0006";
      f[33] = long.class;
      g[33] = "java/lang/Long";
      f[34] = "5C:\b.))Y8T4=9ZsE05?_)\b51*]sș";
      f[35] = "~6\u0010J\u00124b,\u0012\u0016\b r/Y\u0007\u000f3tj\u0012\u0012\u0005/ej\u0003\u001d\u0010$?\u0001\u0001\u0001\u000e5R%\u0019\u0007\u0005-}%\u0015\b\u0005";
      f[36] = "A\tzN_s\u001cT#wFt\\mx\u0010@}Lmu\r\\pDWj\u001a= \u001dZg\fF&\u0019M!w\\&B\u000fz\u001d\u0001{\u001b6";
      f[37] = "v\u0006u>n50\fn*\u0010ԔOPh<b;,\u0006<>w";
      f[38] = "e^&\u0005)GnJ}\u0004M\u0017zxvH\u0001\u0011~]\u001b\u0000p\u001a~@`\u0006t\r8;";
      f[39] = "8\u001e(g\u001c\u001clQ`k{\u0019n\f\u0003\u007f\u0011+o\u001c$c\u001d\u001fy`4yF\u000fb\u001d&r\u001d\u001e\u0002\\4m\u0006As\u0010by\u0000p";
      f[40] = "\u0002 @L =CoR\u001bJ/Rcv\u001a6<^yB\fJ}\\m\u001c\u000bp9N.Iw";
      f[41] = "UX\u001a3\u0001A\u0013R\u0001'\u007fńl\n\u0013`\u0006\u001e\u0001XRf\u0019";
      f[42] = ":==cs{nruo\u0014xm?\u0013opjmC$9h)`:&=fi\u0000";
      f[43] = "#,\u007fY\t\u007fe&dMwx\u001a\u007f5R\u0018ak<~\t\b\u0011%{l_\u0007`f07Ow";
      f[44] = "?|O}v8gv\u000fi\u0016ˆ\u0000j\f*i%}x\u0007qxE";
      f[45] = "0oem7_j*v2S\u0005l#e]:\\}my$8Xs-\u0019";
      f[46] = "fDfa\u0005\u0000;N\"m=\u0002m]^vF\u0011]YvvA\u0000\u0000G*~_\u0006cB}'\u0006m";
      f[47] = "_-rh&'\t\"w}D&K91n><P<Jxxf[9-p}6IS .\u007f0\\4(+/\"6:4*>?Ll;/+]";
      f[48] = "eV\u0010G5A~\u0000\u0017AL\u0013`\f\u001a\u0010%\u001fY\u0002\u001a\u0000!y>V\u0012\u00027\u00028R\u0005DL";
      f[49] = "\u0002$E\r+O_.\u0001\u0001\u0013щd'\\\u000fm\u001a\tzVKa";
      f[50] = "XhZ+K,Y \u001a?76O<\u001d8K0IQVmKgWm\f(X83";
      f[51] = "\nE'}9n\u0018J#-Gm\fNyf;z\u001bzua;v\u0007Nc\u001d+l\\^x`9g\u0007O\u0018!+x\u001c\u0010im}l\u001a!";
      f[52] = "\u0000\nCE\u0007HZOP\u001ac\u0014XMy\u0018\u0013\b1\u000f\u0002\u0019\u001c\u000fJ\t\u0006\u000eZt";
      f[53] = "t\bZ'\u001d\u001e)XY2!\u000f~\u0014~4G\u001f~\fQ0Mt*UY\"Z\u000f,QNd!H\u007f\u0007HlP\u0004)\u0013N]";
      f[54] = "\u001d\\X\u000eMPYN\u001b[1\u0003D[qRM\u0016AYED1\u0001\u0019\u0002PCJ\u0000QBD";
      f[55] = "\u000eV#\u0017\u0001lH\\8\u0003\u007fƛ7[m\u001cF`]\u00060E";
      f[56] = "\u0007~~(r+Qq{=\u0010-\t]>*}+%i=?\u00108\u00108<0jn\u001f=)R";
      f[57] = "\bP/)\u00113^_*<s2\u001cDl/\t(\u0007A\u00179Or\fDp1J\"\u001e.~-K3\u0003T(\"N&a";
      f[58] = "+s3 A\u0017x#1*|\u0005+b\u0013)\u0018\u0017+U))\u0007\u0011Fs2\u007f\u001d\u000e,$5*\u0015j";
      f[59] = "D\u001d`\u0003\u0016%J\u001d-\u001b/g*\u0012.BU)PD!G@KC\u0005h\u0000M1\u0015\nm\u0015/";
      f[60] = "=B-M_\u0016n\u0012/Gb\u0004=S\u0015D\u0007\u0006PF-\u0015\u0018\t*\u0010\"\u0010\rk";
      f[61] = "\t<\u0000!hq^;\ff\f\u0007\"\u0016*\u001cPL\t<\u0000!hq^;\ff";
      f[62] = "\u0012m!_{\u0003M&s^JD\u0014{7\u0003\rT}\u007f1\u00012Z\u001fr3\u0010):\u0012m!_{\u0003M&s^J";
      f[63] = "SZN+g*\u0000\nL!Z)WSM&Z>\u0001K\u000e+#<\u0005EN";
      f[64] = "=og+\u0004`<-#*4f%l$ Rq\u0004w; ql<r?64khw<&Wn?.eM";
      f[65] = "y\u0003\u000b\u001e-X?\t\u0010\nSҳ@\u000e\u001a\u001b)P\"SD\f.";
      f[66] = "'X\u0000tA\u001b<\u000e\u0007r8],\u0001\u0013#\u007fME\\S\"GX>ZW5\u0001#'X\u0000tA\u001b<\u000e\u0007r8";
      f[67] = "5O\r@g\u0016sE\u0016T\u0019ի\fGFY(\u0006c]\rS{x";
      f[68] = "\u0004!@\u0006;\u0012\n9XL\u000b\u000ef:F\u0004q@\u001clI\u0001d\"\u000f-\u0000FiXY\"\u0005S\u000b";
      f[69] = "Ao8\u0016\u0001\u001f_0t\u001d?'dP\u00142y-o\u000b+\u001fO\u000b\u001cr5@\u0003\u0000";
      f[70] = "v-dxQ\n)f6y`]}8f5>Z}\"bI\u0000Hv'o+\rJg<\u000f";
   }

   private static Class j(long var0, long var2) {
      Class var5 = null;
      int var4 = i(var0, var2);
      Object var6 = f[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(g[var4]);
            f[var4] = var5;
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = g[var4];
         int var7 = var6.indexOf(8);
         Class var8 = j(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = j(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = e(var12, var10, var11);
            if (var13 != null) {
               f[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = f(var14[var15], var10, var11);
                  if (var13 != null) {
                     f[var4] = var13;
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
               var12 = j(1037634029649211L, 0L);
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
      Object var5 = f[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = g[var4];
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
               f[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = j(1037634029649211L, 0L);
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
                     f[var4] = var19;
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
               var23 = j(1037634029649211L, 0L);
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
         if (var8 != 'm' && var8 != 230 && var8 != 201 && var8 != 246) {
            var11 = l(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'u') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'Z') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = k(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'm') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 230) {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_D75BB4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
