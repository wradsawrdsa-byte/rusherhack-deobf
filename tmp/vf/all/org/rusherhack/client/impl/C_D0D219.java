package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.awt.Color;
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
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.hud.IHudElement;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class C_D0D219 implements IHudManager, JsonSerializable {
   private final JsonConfiguration ɬ;
   private final CopyOnWriteArrayList<HudElement> Ą;
   private static boolean ѳ;
   private static final long a = C_D10D50.a(5315668481765361931L, -7547740109376779776L, MethodHandles.lookup().lookupClass()).a(118817272021647L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[98];
   private static final String[] f = new String[98];

   @Override
   public double getScale() {
      long var1 = a ^ 139090603579452L;
      long var10000 = -5348128388024594108L;
      long var10001 = -5349368187480637782L;
      Double var3 = Module_2F0796.ƃ.getValue();
      var10001 = -5348186135219617146L;
      return var3;
   }

   @Override
   public Color getSecondaryColor() {
      long var1 = a ^ 104929294129491L;

      try {
         long var10000 = -5427757830283162819L;
         long var9 = -5427936961489141819L;
         Boolean var4 = (Boolean)Module_2F0796.ɷ.getValue();
         var9 = -5428294929733604727L;
         if (var4) {
            var10000 = -5425159450767681279L;
            var9 = -5427526359255260418L;
            C_B4FC8B var7 = C_D4316F.π.Է();
            var9 = -5427823729847893629L;
            ITheme var8 = var7.getHudTheme();
            var9 = -5426362250241062046L;
            return var8.getPrimaryColor();
         }
      } catch (class_151 var3) {
         long var10001 = -5427269104319923318L;
         throw a(var3);
      }

      long var5 = -5426479550163024951L;
      long var11 = -5427223714472338432L;
      return Module_2F0796.Ƴ.getValue();
   }

   @Override
   public boolean isGlobalColorSynced() {
      long var1 = a ^ 23916882456134L;
      long var10000 = 4874015480530747994L;
      long var10001 = 4880022629500324048L;
      Boolean var3 = (Boolean)Module_2F0796.č.getValue();
      var10001 = 4881787834851745180L;
      return var3;
   }

   public CopyOnWriteArrayList<HudElement> K() {
      long var1 = a ^ 83994431731467L;
      long var10001 = 1942041804778139306L;
      return this.Ą;
   }

   public boolean Ƽ(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D0D219.a J
      // 03: ldc2_w 103387952681382
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4880345774571065231
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_D0D219.ɻ ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 0
      // 18: ldc2_w -4880844756709733721
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 21: ldc2_w -4880004678800879720
      // 24: lload 2
      // 25: pop2
      // 26: pop2
      // 27: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 2a: dup
      // 2b: astore 0
      // 2c: ldc2_w -4879750826842998241
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 37: ifeq f7
      // 3a: aload 0
      // 3b: ldc2_w -4880107814536372777
      // 3e: lload 2
      // 3f: pop2
      // 40: pop2
      // 41: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 46: checkcast com/google/gson/JsonElement
      // 49: dup
      // 4a: astore 5
      // 4c: iload 4
      // 4e: ifne 95
      // 51: ldc2_w -4880928059730570594
      // 54: lload 2
      // 55: pop2
      // 56: pop2
      // 57: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 5a: iload 4
      // 5c: ifne fb
      // 5f: goto 6f
      // 62: ldc2_w -4874171432693468289
      // 65: lload 2
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/client/impl/C_D0D219.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: ifne 93
      // 72: goto 82
      // 75: ldc2_w -4874171432693468289
      // 78: lload 2
      // 79: pop2
      // 7a: pop2
      // 7b: checkcast net/minecraft/class_151
      // 7e: invokestatic org/rusherhack/client/impl/C_D0D219.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 81: athrow
      // 82: aload 0
      // 83: goto 2c
      // 86: ldc2_w -4874171432693468289
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/client/impl/C_D0D219.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: aload 5
      // 95: ldc2_w -4873218602023710429
      // 98: lload 2
      // 99: pop2
      // 9a: pop2
      // 9b: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 9e: dup
      // 9f: astore 5
      // a1: sipush 23858
      // a4: ldc2_w 4476258846114102351
      // a7: lload 2
      // a8: lxor
      // a9: pop2
      // aa: pop
      // ab: ldc "&H%L"
      // ad: ldc2_w -4881609239472992893
      // b0: lload 2
      // b1: pop2
      // b2: pop2
      // b3: checkcast java/lang/String
      // b6: pop
      // b7: ldc "name"
      // b9: ldc2_w -4880503287180185881
      // bc: lload 2
      // bd: pop2
      // be: pop2
      // bf: checkcast java/lang/String
      // c2: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // c5: ldc2_w -4881462373871104426
      // c8: lload 2
      // c9: pop2
      // ca: pop2
      // cb: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // ce: astore 6
      // d0: aload 1
      // d1: aload 6
      // d3: ldc2_w -4880222940065231382
      // d6: lload 2
      // d7: pop2
      // d8: pop2
      // d9: checkcast java/lang/String
      // dc: invokevirtual org/rusherhack/client/impl/C_D0D219.getFeature (Ljava/lang/String;)Ljava/util/Optional;
      // df: aload 1
      // e0: aload 5
      // e2: invokedynamic accept (Lorg/rusherhack/client/impl/C_D0D219;Lcom/google/gson/JsonObject;)Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/C_D0D219.lambda$deserialize$0 (Lcom/google/gson/JsonObject;Lorg/rusherhack/client/api/feature/hud/HudElement;)V, (Lorg/rusherhack/client/api/feature/hud/HudElement;)V ]
      // e7: ldc2_w -4881691273993638085
      // ea: lload 2
      // eb: pop2
      // ec: pop2
      // ed: checkcast java/util/function/Consumer
      // f0: invokevirtual java/util/Optional.ifPresent (Ljava/util/function/Consumer;)V
      // f3: aload 0
      // f4: goto 2c
      // f7: bipush 1
      // f8: dup
      // f9: dup
      // fa: pop2
      // fb: ireturn
   }

   public <T extends IFeature> T ϙ(Class<T> var1) {
      long var2 = a ^ 48135116426766L;
      long var10000 = 2588992132956647385L;
      boolean var8 = ɻ();
      long var10002 = 2591508328991578031L;
      var10002 = 2588106264309658652L;
      Iterator var7 = this.Ą.iterator();
      boolean var4 = var8;

      while (true) {
         long var10001 = 2589518910427440567L;
         if (!var7.hasNext()) {
            return null;
         }

         var10001 = 2589053070139064959L;
         IHudElement var6;
         IHudElement var9 = var6 = (IHudElement)var7.next();

         while (var9.getClass() == var1) {
            var9 = var6;
            if (!var4) {
               return (T)var6;
            }
         }
      }
   }

   public C_D0D219() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D0D219.a J
      // 03: ldc2_w 96989495853570
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -5773191058932374571
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_D0D219.ɻ ()Z
      // 11: sipush 4500
      // 14: ldc2_w 2003113682758067020
      // 17: lload 1
      // 18: lxor
      // 19: pop2
      // 1a: pop
      // 1b: ldc_w "o c"
      // 1e: aload 0
      // 1f: dup_x1
      // 20: dup_x1
      // 21: invokespecial java/lang/Object.<init> ()V
      // 24: ldc2_w -5769641007542690937
      // 27: lload 1
      // 28: pop2
      // 29: pop2
      // 2a: checkcast java/lang/String
      // 2d: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 30: ldc2_w -5772542239837004488
      // 33: lload 1
      // 34: pop2
      // 35: pop2
      // 36: checkcast java/lang/String
      // 39: invokestatic org/rusherhack/client/api/config/JsonConfiguration.createConfiguration (Ljava/lang/String;)Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 3c: putfield org/rusherhack/client/impl/C_D0D219.ɬ Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 3f: new java/util/concurrent/CopyOnWriteArrayList
      // 42: aload 0
      // 43: dup_x2
      // 44: dup
      // 45: pop2
      // 46: dup
      // 47: invokespecial java/util/concurrent/CopyOnWriteArrayList.<init> ()V
      // 4a: putfield org/rusherhack/client/impl/C_D0D219.Ą Ljava/util/concurrent/CopyOnWriteArrayList;
      // 4d: ldc2_w -5772446303616720270
      // 50: lload 1
      // 51: pop2
      // 52: pop2
      // 53: invokevirtual org/rusherhack/client/impl/C_D0D219.ϑ ()V
      // 56: istore 3
      // 57: ldc2_w -5772223420144254384
      // 5a: lload 1
      // 5b: pop2
      // 5c: pop2
      // 5d: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 60: ldc2_w -5772774366022846189
      // 63: lload 1
      // 64: pop2
      // 65: pop2
      // 66: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 69: aload 0
      // 6a: ldc2_w -5773567018141833311
      // 6d: lload 1
      // 6e: pop2
      // 6f: pop2
      // 70: getfield org/rusherhack/client/impl/C_D0D219.ɬ Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 73: aload 0
      // 74: ldc2_w -5769598907331874250
      // 77: lload 1
      // 78: pop2
      // 79: pop2
      // 7a: checkcast org/rusherhack/core/serialize/ISerializable
      // 7d: checkcast org/rusherhack/client/api/config/Configuration
      // 80: invokevirtual org/rusherhack/client/impl/C_75C6FC.registerConfig (Lorg/rusherhack/client/api/config/Configuration;Lorg/rusherhack/core/serialize/ISerializable;)V
      // 83: iload 3
      // 84: ifeq be
      // 87: ldc2_w -5771789816098854885
      // 8a: lload 1
      // 8b: pop2
      // 8c: pop2
      // 8d: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 90: ifeq b4
      // 93: goto a3
      // 96: ldc2_w -5764764917316853541
      // 99: lload 1
      // 9a: pop2
      // 9b: pop2
      // 9c: checkcast net/minecraft/class_151
      // 9f: invokestatic org/rusherhack/client/impl/C_D0D219.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a2: athrow
      // a3: bipush 0
      // a4: goto b5
      // a7: ldc2_w -5764764917316853541
      // aa: lload 1
      // ab: pop2
      // ac: pop2
      // ad: checkcast net/minecraft/class_151
      // b0: invokestatic org/rusherhack/client/impl/C_D0D219.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b3: athrow
      // b4: bipush 1
      // b5: ldc2_w -5766613929800179792
      // b8: lload 1
      // b9: pop2
      // ba: pop2
      // bb: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // be: return
   }

   @Override
   public void moveToTop(HudElement var1) {
      long var2 = a ^ 82854606665078L;
      long var10001 = -2842189711766475561L;
      long var10002 = -2842850014983011948L;
      this.Ą.remove(var1);
      var10002 = -2842189711766475561L;
      long var10003 = -2842786272562659520L;
      this.Ą.add(var1);
   }

   @Override
   public Color getModuleToggleColor(boolean var1) {
      long var2 = a ^ 118471199092954L;
      boolean var5 = var1;

      try {
         if (var5) {
            long var6 = -2504251396002201915L;
            long var8 = -2510875435517233783L;
            return Module_2F0796.î.getValue();
         }
      } catch (class_151 var4) {
         long var10001 = -2510964255008779773L;
         throw a(var4);
      }

      long var10000 = -2504727222790772710L;
      long var7 = -2510875435517233783L;
      return Module_2F0796.ƙ.getValue();
   }

   private void ϑ() {
      long var1 = a ^ 83644127893433L;
      C_8AC047 var10031 = new C_8AC047();
      long var10032 = -414175898257891839L;
      this.դ(var10031);
      C_63B6B6 var32 = new C_63B6B6();
      var10032 = -414175898257891839L;
      this.դ(var32);
      C_7E2B77 var10030 = new C_7E2B77();
      long var33 = -414175898257891839L;
      this.դ(var10030);
      C_94A121 var10029 = new C_94A121();
      long var31 = -414175898257891839L;
      this.դ(var10029);
      C_C38417 var10028 = new C_C38417();
      long var30 = -414175898257891839L;
      this.դ(var10028);
      C_E62C16 var10027 = new C_E62C16();
      long var29 = -414175898257891839L;
      this.դ(var10027);
      C_9D5899 var10026 = new C_9D5899();
      long var28 = -414175898257891839L;
      this.դ(var10026);
      C_0898CE var10025 = new C_0898CE();
      long var27 = -414175898257891839L;
      this.դ(var10025);
      C_CEC10E var10024 = new C_CEC10E();
      long var26 = -414175898257891839L;
      this.դ(var10024);
      C_79E4A6 var10023 = new C_79E4A6();
      long var25 = -414175898257891839L;
      this.դ(var10023);
      C_76FD5C var10022 = new C_76FD5C();
      long var24 = -414175898257891839L;
      this.դ(var10022);
      C_FB1C4B var10021 = new C_FB1C4B();
      long var23 = -414175898257891839L;
      this.դ(var10021);
      C_6126B4 var10020 = new C_6126B4();
      long var22 = -414175898257891839L;
      this.դ(var10020);
      C_62A89C var10019 = new C_62A89C();
      long var21 = -414175898257891839L;
      this.դ(var10019);
      C_DAE861 var10018 = new C_DAE861();
      long var20 = -414175898257891839L;
      this.դ(var10018);
      C_E00C38 var10017 = new C_E00C38();
      long var19 = -414175898257891839L;
      this.դ(var10017);
      C_7A0C66 var10016 = new C_7A0C66();
      long var18 = -414175898257891839L;
      this.դ(var10016);
      C_E8093B var10015 = new C_E8093B();
      long var17 = -414175898257891839L;
      this.դ(var10015);
      C_87C01E var10014 = new C_87C01E();
      long var16 = -414175898257891839L;
      this.դ(var10014);
      C_09F2E8 var10013 = new C_09F2E8();
      long var15 = -414175898257891839L;
      this.դ(var10013);
      C_8B4E42 var10012 = new C_8B4E42();
      long var14 = -414175898257891839L;
      this.դ(var10012);
      C_161EFF var10011 = new C_161EFF();
      long var13 = -414175898257891839L;
      this.դ(var10011);
      C_3677EA var10010 = new C_3677EA();
      long var12 = -414175898257891839L;
      this.դ(var10010);
      C_17E0DF var10009 = new C_17E0DF();
      long var11 = -414175898257891839L;
      this.դ(var10009);
      C_600418 var10008 = new C_600418();
      long var10 = -414175898257891839L;
      this.դ(var10008);
      C_D96A1A var10007 = new C_D96A1A();
      long var9 = -414175898257891839L;
      this.դ(var10007);
      C_534035 var10006 = new C_534035();
      long var8 = -414175898257891839L;
      this.դ(var10006);
      C_FD0158 var10005 = new C_FD0158();
      long var7 = -414175898257891839L;
      this.դ(var10005);
      C_58C03E var10004 = new C_58C03E();
      long var6 = -414175898257891839L;
      this.դ(var10004);
      C_7F2B97 var10003 = new C_7F2B97();
      long var5 = -414175898257891839L;
      this.դ(var10003);
      C_9512CE var10002 = new C_9512CE();
      long var4 = -414175898257891839L;
      this.դ(var10002);
      C_BA48D5 var10001 = new C_BA48D5();
      long var3 = -414175898257891839L;
      this.դ(var10001);
   }

   @Override
   public boolean isThemeColorSynced() {
      long var1 = a ^ 61782163342631L;
      long var10000 = 7555030665856243529L;
      long var10001 = 7554928328798512049L;
      Boolean var3 = (Boolean)Module_2F0796.ɷ.getValue();
      var10001 = 7556677179518973693L;
      return var3;
   }

   public JsonElement ʥ() {
      long var1 = a ^ 2198139926854L;
      JsonArray var4 = new JsonArray();
      long var10000 = 6099519418309810321L;
      boolean var8 = ɻ();
      long var10002 = 6106539287692386535L;
      var10002 = 6098690659776889684L;
      Iterator var7 = this.Ą.iterator();
      boolean var3 = var8;

      while (true) {
         long var10001 = 6100120756949242623L;
         boolean var9 = var7.hasNext();

         IHudElement var6;
         do {
            if (!var9) {
               return var4;
            }

            var10001 = 6099562970161575223L;
            IHudElement var10 = var6 = (IHudElement)var7.next();
            int var12 = 3 ^ 3;
            boolean var10003 = true;
            var10002 = 6105096047507910815L;
            var9 = var10.shouldSerialize((boolean)var12);
         } while (var3);

         if (var9) {
            var10002 = 6106387151445126172L;
            JsonElement var13 = (JsonElement)var6.serialize();
            var10002 = 6104825069165056761L;
            var4.add(var13);
            if (var3) {
               return var4;
            }
         }
      }
   }

   public Configuration Ȫ() {
      long var1 = a ^ 29743998451668L;
      long var10001 = 1312351075247463031L;
      return this.ɬ;
   }

   @Override
   public Optional<HudElement> getFeature(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D0D219.a J
      // 03: ldc2_w 120616705506455
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w -7968290530831747046
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_D0D219.է ()Z
      // 14: aload 6
      // 16: ldc2_w -7966967331154500298
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getfield org/rusherhack/client/impl/C_D0D219.Ą Ljava/util/concurrent/CopyOnWriteArrayList;
      // 1f: ldc2_w -7965870916317657467
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: invokevirtual java/util/concurrent/CopyOnWriteArrayList.iterator ()Ljava/util/Iterator;
      // 28: astore 5
      // 2a: istore 4
      // 2c: aload 5
      // 2e: ldc2_w -7965011976780146898
      // 31: lload 2
      // 32: pop2
      // 33: pop2
      // 34: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 39: ifeq d0
      // 3c: aload 5
      // 3e: ldc2_w -7964778149820976922
      // 41: lload 2
      // 42: pop2
      // 43: pop2
      // 44: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 49: checkcast org/rusherhack/client/api/feature/hud/HudElement
      // 4c: dup
      // 4d: astore 9
      // 4f: ldc2_w -7965638306709131955
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 5a: dup
      // 5b: astore 7
      // 5d: arraylength
      // 5e: istore 8
      // 60: bipush 3
      // 61: bipush 3
      // 62: ixor
      // 63: bipush 1
      // 64: dup
      // 65: pop2
      // 66: dup
      // 67: istore 0
      // 68: iload 8
      // 6a: if_icmpge 2c
      // 6d: aload 7
      // 6f: iload 0
      // 70: aaload
      // 71: aload 1
      // 72: ldc2_w -7964848775353619326
      // 75: lload 2
      // 76: pop2
      // 77: pop2
      // 78: checkcast java/lang/String
      // 7b: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 7e: iload 4
      // 80: ifeq 66
      // 83: goto 93
      // 86: ldc2_w -7968480326385017266
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/client/impl/C_D0D219.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: iload 4
      // 95: ifeq 39
      // 98: iload 4
      // 9a: ifeq cd
      // 9d: ifeq c9
      // a0: goto b0
      // a3: ldc2_w -7968480326385017266
      // a6: lload 2
      // a7: pop2
      // a8: pop2
      // a9: checkcast net/minecraft/class_151
      // ac: invokestatic org/rusherhack/client/impl/C_D0D219.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // af: athrow
      // b0: aload 9
      // b2: ldc2_w -7965989580263840601
      // b5: lload 2
      // b6: pop2
      // b7: pop2
      // b8: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // bb: areturn
      // bc: ldc2_w -7968480326385017266
      // bf: lload 2
      // c0: pop2
      // c1: pop2
      // c2: checkcast net/minecraft/class_151
      // c5: invokestatic org/rusherhack/client/impl/C_D0D219.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // c8: athrow
      // c9: iinc 0 1
      // cc: iload 0
      // cd: goto 68
      // d0: ldc2_w -7967518716354954676
      // d3: lload 2
      // d4: pop2
      // d5: pop2
      // d6: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // d9: areturn
   }

   @Override
   public Color getBackgroundColor() {
      long var1 = a ^ 131699860444403L;
      long var10000 = 4112489256264283595L;
      long var10001 = 4111373457015919008L;
      return Module_2F0796.Ē.getValue();
   }

   public void դ(HudElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_D0D219.a J
      // 03: ldc2_w 85069115657778
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w -6642365001287405595
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/client/impl/C_D0D219.ɻ ()Z
      // 15: aload 1
      // 16: ldc2_w -6644351508434528365
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getfield org/rusherhack/client/impl/C_D0D219.Ą Ljava/util/concurrent/CopyOnWriteArrayList;
      // 1f: aload 0
      // 20: ldc2_w -6644952433858067452
      // 23: lload 2
      // 24: pop2
      // 25: pop2
      // 26: invokevirtual java/util/concurrent/CopyOnWriteArrayList.add (Ljava/lang/Object;)Z
      // 29: ldc2_w -6644507950497414499
      // 2c: lload 2
      // 2d: pop2
      // 2e: pop2
      // 2f: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 32: aload 0
      // 33: ldc2_w -6643930716825742070
      // 36: lload 2
      // 37: pop2
      // 38: pop2
      // 39: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 3c: ldc2_w -6641432821749150112
      // 3f: lload 2
      // 40: pop2
      // 41: pop2
      // 42: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 45: ldc2_w -6641143964506756881
      // 48: lload 2
      // 49: pop2
      // 4a: pop2
      // 4b: invokevirtual org/rusherhack/client/C_D4316F.Ĥ ()Lorg/rusherhack/client/impl/C_9A59AA;
      // 4e: aload 0
      // 4f: ldc2_w -6641930951141416459
      // 52: lload 2
      // 53: pop2
      // 54: pop2
      // 55: checkcast org/rusherhack/core/interfaces/IReferenceable
      // 58: invokevirtual org/rusherhack/client/impl/C_9A59AA.register (Lorg/rusherhack/core/interfaces/IReferenceable;)V
      // 5b: pop
      // 5c: istore 4
      // 5e: ldc2_w -6640847567085843652
      // 61: lload 2
      // 62: pop2
      // 63: pop2
      // 64: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 67: ifne 9a
      // 6a: iload 4
      // 6c: ifeq 90
      // 6f: goto 7f
      // 72: ldc2_w -6642979112926778133
      // 75: lload 2
      // 76: pop2
      // 77: pop2
      // 78: checkcast net/minecraft/class_151
      // 7b: invokestatic org/rusherhack/client/impl/C_D0D219.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 7e: athrow
      // 7f: bipush 0
      // 80: goto 91
      // 83: ldc2_w -6642979112926778133
      // 86: lload 2
      // 87: pop2
      // 88: pop2
      // 89: checkcast net/minecraft/class_151
      // 8c: invokestatic org/rusherhack/client/impl/C_D0D219.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8f: athrow
      // 90: bipush 1
      // 91: ldc2_w -6644722770629525882
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: invokestatic org/rusherhack/client/impl/C_D0D219.Լ (Z)V
      // 9a: return
   }

   @Override
   public Color getPrimaryColor() {
      long var1 = a ^ 84598403065001L;

      try {
         long var10000 = 5284596605560714951L;
         long var9 = 5284423892913816127L;
         Boolean var4 = (Boolean)Module_2F0796.ɷ.getValue();
         var9 = 5282934681554278259L;
         if (var4) {
            var10000 = 5282693393345766651L;
            var9 = 5284866511696797444L;
            C_B4FC8B var7 = C_D4316F.π.Է();
            var9 = 5284530563707174009L;
            ITheme var8 = var7.getHudTheme();
            var9 = 5281495133098096280L;
            return var8.getPrimaryColor();
         }
      } catch (class_151 var3) {
         long var10001 = 5283958346850764400L;
         throw a(var3);
      }

      long var5 = 5283042896800557241L;
      long var11 = 5284045447290298874L;
      return Module_2F0796.с.getValue();
   }

   public static void Լ(boolean var0) {
      ѳ = var0;
   }

   public static boolean ɻ() {
      return ѳ;
   }

   public static boolean է() {
      boolean var0 = ɻ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var9 = a ^ 116252425594721L;
      a();
      long var10001 = 763948641769412565L;
      Լ(false);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[2];
      int var5 = 0;
      String var4 = "®u\u0016P,û^o\u0004Ëß\u0000è¥Â3\u0010\u0019k\u0013ÿUàM=þÚ\u0017\u007fp,h\u0006";
      int var6 = "®u\u0016P,û^o\u0004Ëß\u0000è¥Â3\u0010\u0019k\u0013ÿUàM=þÚ\u0017\u007fp,h\u0006".length();
      char var3 = 16;
      int var2 = -1;

      while (true) {
         byte[] var8 = var0.doFinal(var4.substring(++var2, var2 + var3).getBytes("ISO-8859-1"));
         String var14 = a(var8).intern();
         byte var12 = -1;
         var7[var5++] = var14;
         if ((var2 += var3) >= var6) {
            b = var7;
            c = new String[2];
            return;
         }

         var3 = var4.charAt(var2);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23855;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_D0D219", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D0D219" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 46;
               case 1 -> 38;
               case 2 -> 39;
               case 3 -> 61;
               case 4 -> 14;
               case 5 -> 52;
               case 6 -> 17;
               case 7 -> 22;
               case 8 -> 43;
               case 9 -> 8;
               case 10 -> 36;
               case 11 -> 42;
               case 12 -> 20;
               case 13 -> 0;
               case 14 -> 48;
               case 15 -> 30;
               case 16 -> 55;
               case 17 -> 31;
               case 18 -> 41;
               case 19 -> 24;
               case 20 -> 2;
               case 21 -> 27;
               case 22 -> 26;
               case 23 -> 18;
               case 24 -> 25;
               case 25 -> 34;
               case 26 -> 29;
               case 27 -> 16;
               case 28 -> 37;
               case 29 -> 50;
               case 30 -> 12;
               case 31 -> 60;
               case 32 -> 28;
               case 33 -> 63;
               case 34 -> 40;
               case 35 -> 10;
               case 36 -> 56;
               case 37 -> 58;
               case 38 -> 3;
               case 39 -> 47;
               case 40 -> 54;
               case 41 -> 35;
               case 42 -> 21;
               case 43 -> 33;
               case 44 -> 53;
               case 45 -> 1;
               case 46 -> 44;
               case 47 -> 5;
               case 48 -> 51;
               case 49 -> 13;
               case 50 -> 32;
               case 51 -> 57;
               case 52 -> 45;
               case 53 -> 9;
               case 54 -> 49;
               case 55 -> 7;
               case 56 -> 62;
               case 57 -> 4;
               case 58 -> 59;
               case 59 -> 15;
               case 60 -> 6;
               case 61 -> 19;
               case 62 -> 11;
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

            f[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      e[0] = "|0n\f\u001b\u001b`*lP\u0001\u000fp)'A\u0005\u0007v,}\f\u0000\u0003c.'ԅ";
      e[1] = "k\u0006a\u0004E\u000ew\u001ccX_\u001ag\u001f(I[\u0012a\u001ar\u0004V\u000bmZ`OV\u000fq\u0006c\u0004_\u000e`ZN_S>h\u0011kOY\u000f";
      e[2] = void.class;
      f[2] = "java/lang/Void";
      e[3] = "\u0000_\u0002\u0016\\\u0011\fW\u0003]\u0015\u0019\u0010_\u0001\u0016q\r\f^*T^\u0013\u0006^\u001b";
      e[4] = boolean.class;
      f[4] = "java/lang/Boolean";
      e[5] = "-'WAk\u00013/M\u000e&\u001b)%TR7\u0011)2\u000fc*\u0004>\tOw7\u001d3#`R7\u0015>\nHS1";
      e[6] = "H8bp\u0018\u001bV0x?\u007f\u001aG+ueY\u001c";
      e[7] = "\u000eyu QP\u0002qtk\u0018X\u001eyv |L\u0002xY|D^\u0014";
      e[8] = "\u0016\t(BOf\u001d\u00069\r.h\u0016\r=W";
      e[9] = "\u001e\u0004n(\u0007V\u0002\u001elt\u001dB\u0012\u001d'e\u001aQ\u0014Xzc\u0007J\u0010\u001a`|\u0010\r8%lt\u001cB\u001d\u001fsg\u0017O\u0014";
      e[10] = "\u0010%\"\u00197\u0004\f? E-\u0010\u001c<kT*\u0003\u001ay6R1\u0005\u00169\"\u0019\u0016\u0014\u000b#,Y\"";
      e[11] = "a=Xq|ga=O-ph{vO3p}|\u0007\u001dj ";
      e[12] = "Gy^5~2[c\\id&K`\u0017x`.MeM5m7A%Ztb!Al\u0017Q\u007f(FHVuj.O~Kzx.Ge";
      e[13] = "'\u001cJ\\Ix;\u0006H\u0000Sl+\u0005\u0003\u0011Wd-\u0000Y\\Ѥ";
      e[14] = "NvSbfnRlQ>|zBo\u001a/xrDj@b}vQh\u001a·";
      e[15] = "JH=l6,VR?0,8FQt!(0@T.l-4UVtľ";
      e[16] = "N/\u000eBX\u0000E \u001f\r%\u0018V'\u0016D";
      e[17] = "(Z: IC4@8|SW$CsmW_\"F) ZF.\u0006>aUP.OsMTX!A:{IW3A2`";
      e[18] = "\u0003 oDc\u0002\u001f:m\u0018y\u0016\u000f9&\t~\u0005\t|}\u001ex\u001b\u001f|X\u000bx\u0005";
      e[19] = "XXx\u007fEzTPy4\frHX{\u007fhfTYZ3HpXC";
      e[20] = "A:\u0007\u0005_b_2\u001dJ>g_2\u001e\n\u0010{";
      e[21] = "\\oNP>aBgT\u001fvaXmLX\u007fz\u0018MW_ca[kJ";
      e[22] = "8kp\u0004\u000bS$qrX\u0011G4r9I\u0015O2wc\u0004\u0010K'u9ӕ";
      e[23] = "\u0010.6m\u0002\u001c\f441\u0018\b\u001c7\u007f \u001f\u001b\u001ar\"&\u0004\u001d\u001626m2\u0006\u001004\"\u001e:\u001a(%*\u001e\u000e";
      e[24] = "C7O\u001c 3H8^SL0F:\\\u001c`";
      e[25] = "i[[AA uAY\u001d[4eB\u0012\f_<cGHAR%o\u0007O\nG!oG[Ap:jFN<V!r@R\b";
      e[26] = "\u0012})G3^\u000fhqerS\u0017n";
      e[27] = "go\bAl6{u\n\u001dv\"kvA\fr*ms\u001bAw.xqAӏ";
      e[28] = "tYlolShCn3vGx@%\"rO~E\u007fo\u007fVr\u0005~(0RsNf$0oOCn,{";
      e[29] = "jwK\u000f*\tvmIS0\u001dfn\u0002B7\u000e`+IW=\u0012q+iW=\u0012qGYR";
      e[30] = ",\u0010\u0001\u0005o\t0\n\u0003Yu\u001d \tHHq\u0015&\f\u0012\u0005t\u00113\u000eHȷ";
      e[31] = "/m?8<R3w=d&F#tvu!U%11x:B2y9u+TnV\ns(B2z6u+F\"s=";
      e[32] = "K)iMX\u0017W3k\u0011B\u0003G0 \u0000E\u0010Aug\r^\u0007V=o\u0000O\u0011\n\u0012@\u0002G\u0007@";
      e[33] = "H\u001cr;Q\u000b=<y4@D@$j3I\r(";
      e[34] = "\u0015\u0000gy(j\u001e\u000fv6Bi\n\u0003}}";
      e[35] = double.class;
      f[35] = "java/lang/Double";
      e[36] = "=I\fA[F!S\u000e\u001dAR1PE\fFA7\u0015\u0018\n]G;U\fAgF?Y\u000e\u001dzV&O\u0002\u0001N";
      e[37] = "_\u000f/Qqe\u0000\u0017'0`\u0018^\u0019|Qj}\b\u0019$H\t'\u0011\n~Slq\u0011Rg0";
      e[38] = "\u0002\u000b\u0013j#L\u001d\u0019I DE\u000f\u0007+9 W\u000f{\u0014?-A\u0003\n\u0015,+\u0016b";
      e[39] = "=}Q\u001a;\u0007beY{Ԭz8*\u0018@~\u0005|pP\u001dC";
      e[40] = "d\u000b\u001eB*Bm\u0015\u0003RNVz\u0002\u001fR4Lm\u0005d\u0004<O=\u000b\u001dZ)Cfh]\\!_gS\nB*\u001c\u0007";
      e[41] = "G\u001f(7c\u0011\u0018\u0007 VXlB\u0006!=j\u0014\u0010Bi+\u001b";
      e[42] = "6ULv\fH}IA6|Ԗ\u0007XC'C\u00186\t\\uL)";
      e[43] = "jq\"t7w-cc\u007f\u000e$;}]\u007foq;-l:`,>\u0011d a?7*3>j|W";
      e[44] = "y\\;\u0000\t]|V5\u0019x[+\u001aU\u0002\u001cI+f6\u0019\u001a\u000e%\u001fh\f\u0016UF";
      e[45] = "\u00127J^h2C(\u0018QYl\u001e4f\u001c5_\u0013%C\fYa\t2\u001b\u001a<n\u0013xVa";
      e[46] = "\u0015e\u001f':\u0002FyR~TȀ{zO~k\u001e\u0003h\\<7";
      e[47] = "OoxYjC\u0014+iC\u0005\u0001\u0011rjLi!\u001covAa\u001b\u0003x\u0017\u00134\u0003J(hWnK\u0017\u0015,\u0019|ALjhC4\u001cq";
      e[48] = "->\u0010\u001b\u007fO~\"]B\u0011ѻC.Q\u001b+U%1CAa";
      e[49] = "vg|\u0015RC-#m\u000f=\u0001%gr\rY\u001b:p\u0013YO\u0018r~j\u0007Z\u0014)\u001d";
      e[50] = "n'~p0X1?v\u0011ń%k>wz9]9z?l";
      e[51] = "l\u0019.yy])\u0016s|E\u0003;\u0004[n\u0007\u00171\u001eU\u007f'\u0001=\u0004\u0012y>\tm\u0012vr~Wjx";
      e[52] = "b\u007fQ\u0004(~=gYeǤ\u0003fx]\tl2#w\u0000\fP8m`ZX/|7(\u0007e";
      e[53] = "}\u001dqu%\u0017\u007f\u00187\u000fw\u0005}\u00152nr\fg\n%\u000f!\t:\u0014t>d\u0006g\u0011H4*\u0011=E7ppY`x";
      e[54] = "\u0015,\\7\\EJ4TVՈ8P/U,\u001aGR*\u0013V\u001d]D8\fmJCO{l";
      e[55] = "\u0005JsT6GZJyE\u000b\u0017\u0002\u0013,Fb\u001b;\u001d,Vf}^E1\u00106\u0002\u001a\u001fyM\u000b";
      e[56] = "7\u0000\u001c\u001c~\u001beDT\n\u000f\u0019a\u001aB\tbc1\rGMl\u001ao\u0018K\u0016\u000fX=\u0006\u001eJp\u001cgNCw";
      e[57] = "mp|2FB?44$7S:cEdEXll<:PT7\u000f~hN\u0001kp:2\u0006\\V";
      e[58] = "Rw.\u000f@#_'?[2vZo.D2v_khG\n{\u000fz<5";
      e[59] = "\\7}'*XY=s>[Ǖc6|5`\f\u001cr&}=1Zh\">;\n\rv)}[";
      e[60] = "\u001b!>LlWD96-Ԡ*\u001evw\u0016)UZ,?K\u0014\u0013@(|M/D^#?-";
      e[61] = "\u0007\u0001bcU*Q\u000b}}d(\u0007Gfk\t\u001a\t^qbd#\u000f\u0007<5\u00164_E3\u000f";
      e[62] = ",\u0012Vg|(\u007f\u000e\u001b>\u0012ǞB\u001a\u00051j,9\bWfp";
      e[63] = "u\u000bp+O9>\u0017}k?ԞD\u0004clD<+\r}qT";
      e[64] = "\u0001\"rP-\u0000\frc\u0004__\u0002B3\u0018=\u0002\u000f;m\r1Yl/n\u0016eJT\">\u000718";
      e[65] = "fX\u000fO\u000f5cR\u0001V~՝YY\u000e]Ea&\u001dT\u0015\u0018\\";
      e[66] = "h*%Gu3:nmQ\u0004*/8fEx,)U Bdp*4\"HazS";
      e[67] = "\u0010\u0002@qG\u0006\u0015\bNh6δ/\u0003Ac\rRPG\u001b+Po";
      e[68] = "\u0019zFI!\u001eJf\u000b\u0010O\u0085wj\u0007Iu\u0004\u0011u\u0015\u0013?";
      e[69] = "w)>\bt\u00162&c\rHF6\ny\u0003.`'*o\u000f4'vy{_uX2#3\u0002H";
      e[70] = "L\b\u001cA\u00042\u001f\u0014Q\u0018jŊ\"\u0017L\u0018U.Z\u0005_Z\t";
      e[71] = "Qw\u0015\u0007RW\u0014xH\u0002n\t\u0006j`\u0010,\u001d\fp`\u0011\u0014\u000f\u001a\u0016\u0014\u000b\u0011WR,S\u0019P\\k";
      e[72] = "\u001cT0{\r\u0013CL8\u001aάn\u001bWoh\u0015ULId+u";
      e[73] = "21*bb<m)\"\u0003\u007f&r:FdF&tWaf#;2(cceA52uqzzb,~2\u001a";
      e[74] = "\u001c\b\u0016\n\n\u0003\u0011X\u0007^xZ\u001f0\u0010]\u0003V\u0017\u0014j^C^\u0000Q\u0010SF\u0001\u0011hSU\u0017I\u0011S\u0004K\u001c\nq";
      e[75] = "O'v\u0010X\u0002\u0004;{P(Ϋ~zj]\u0015\u0013\u001f1vPU";
      e[76] = "<R \u0016C$'K`I'9WCjA@egUvUV\u0015=SyOW%+OmY'";
      e[77] = "\u0006\u0004\u00172U\bU\u0018Zk;Ǥh\u0014V2\u0001\u0012\u000e\u000bDhK";
      e[78] = "[\u0007 [\u0018u\u001e\b}^$+\f\u001aUL\u007f8\u001b\u0007zX$.\u001b\u000f{G\u00148\u0007\u001bm7";
      e[79] = "]\u0001G&jL\u0016\u001dJf\u001aāl\t\\{sS\u0014SSe'-";
      e[80] = "\u001eDP15\u000b\bXD'EV\rCP2>z\u001bX^,(p\u001dETV/A\u001dYIf9]\tO9mtBO\u0003F).\n\u0012>";
      e[81] = "_d]*}']nX \u0004 \u000ezA\u001194\u00010^hg!\rk=";
      e[82] = "\u0007Y\u0018 \u0000&@KY+9}FT\u001dxE{@9[\u007fY'CXYu\\-:";
      e[83] = ")A\u0000CQ\bb]\r\u0003!ˍ\u0018DM\u0011EY|B\u001d\u000f\u0011i";
      e[84] = "\rFG-\u0000UWIYy~W\u0004BF?\u0002@\u0013-B|\u0002@\u0004\u0013\u001f*GUi\u0014B+\fMRC\\ O-";
      e[85] = ":3^a\u0016Vi/\u00138xıT#\u001faBL2<\r;\b";
      e[86] = "\u001cU3{\u0011H\u001e_6qhII@\u0015-\u0018U \u0000b9S\u0014_D8q\u000e)";
      e[87] = "_5D\":6\u0003sVgT&\u0015 ] 9\u0006\b+Z=;0\u0015$H=3+o'N53=_1R!%M_5D\":6\u0003sVgT";
      e[88] = "kW0=\f64O8\\ȐKeIp\"\u001a09\u000fbg";
      e[89] = "M\"Kl2!\u001e>\u00065\\ǧ#2\nlf;E-\u00186,";
      e[90] = "46?\u0011-I;,u\\VC;0\u001dV7I?64g1H16EM9E=-4L*CjL";
      e[91] = "0eYoC];%\u0007h)V1b<>SP;n\f(OD-\u001e\u00065\u0015U`/C:HP\\";
      e[92] = "\u007f6JoOt .B\u000eʚ\t{1Fb\u000b8>>\u001bg7";
      e[93] = ".=\u0014yk=uc\u0013p[n&q;{:h0`\t\u001f=8-5\f&8|/jr";
      e[94] = "\u0002\u0015<\u0003eU]\r4bɮ(\u0007BuY WC\u0018=\u0004\u001d";
      e[95] = "H$\u000b~X\b\u0017<\u0003\u001fO\u0018\n\fVv\\\b\f/;uZ\u001c\u00112\u000bcF\b\u0007BV\u007f\\O\u0004z[/M\u001bv";
      e[96] = "XH\u00058q1HE\u0016=JŪ1F\u0012=-3\u0001P\u000e);C[V\u00013:sMJ\u0015%J";
      e[97] = "e)@m\u0011Bcy^9!\\a{Nr]Kv_HoOGc\u0014D5\u0018B`$\u00145XY\f*UfPI5q\u0011wJ&5q@{A\u001dboK8!";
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
               var12 = b(608033156743854L, 0L);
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
               var23 = b(608033156743854L, 0L);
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
               var23 = b(608033156743854L, 0L);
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
         if (var8 != 211 && var8 != 'B' && var8 != 'p' && var8 != 'I') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 164) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 234) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 211) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'B') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'p') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_D0D219" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
