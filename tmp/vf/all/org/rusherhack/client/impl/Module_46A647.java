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
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.events.client.chat.EventAddChat;
import org.rusherhack.client.api.events.client.chat.EventChatCommand;
import org.rusherhack.client.api.events.client.chat.EventChatMessage;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.ModeSetting;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.locale.Language;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class Module_46A647 extends ToggleableModule {
   private boolean Ʒ;
   private final BooleanSetting ո;
   private final BooleanSetting Ҍ;
   private final StringSetting B;
   private final ModeSetting<Language> Ο;
   private final ModeSetting<Language> Ƀ;
   private final BooleanSetting Ƶ;
   private final BooleanSetting Ҋ;
   private final StringSetting ź;
   private final BooleanSetting ӄ;
   private final AtomicBoolean Ƹ;
   private final BooleanSetting Α;
   private final BooleanSetting Ƞ;
   private static final long a = C_D10D50.a(1103362624924160342L, 6034260387577945645L, MethodHandles.lookup().lookupClass()).a(119171960759928L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final Object[] j = new Object[210];
   private static final String[] k = new String[210];

   @Override
   public String getMetadata() {
      long var1 = a ^ 45867540823008L;

      String var4;
      Object[] var7;
      int var10;
      String var17;
      Object[] var10002;
      String var10004;
      label17: {
         try {
            short var10000 = 26970;
            long var5 = 3421774932753459984L ^ var1;
            long var6 = 2341298838008308106L;
            var4 = C_1F2043.ӭ("PkY8Pk");
            int var10003 = 1;
            var7 = new Object[2];
            var10003 = (boolean)1;
            var10003 = 2 & 5;
            boolean var10005 = true;
            long var11 = 2325512275225729042L;
            long var12 = 2331090371287226891L;
            var7[var10003] = this.Ƀ.getDisplayValue();
            var10002 = var7;
            var10 = 3 & 5;
            int var13 = 3 & 5;
            long var14 = 2327472421812011836L;
            long var15 = 2331090371287226891L;
            var10004 = this.Ο.getDisplayValue();
            long var10006 = 2331845475483790380L;
            var10006 = 2328094336941873163L;
            Boolean var16 = (Boolean)this.Ҋ.getValue();
            var10006 = 2341658127289748227L;
            if (var16) {
               short var18 = 22676;
               var10006 = 7092174081514085077L ^ var1;
               var10006 = 2327383434480177591L;
               var17 = C_78E698.ġ("'}d t!h8.");
               break label17;
            }
         } catch (class_151 var3) {
            long var10001 = 2328219134375117749L;
            throw a((Throwable)var3);
         }

         var17 = "";
      }

      var10002[var10] = var10004 + var17;
      return e<"æ">(var4, var7, 2338374518662762457L, var1);
   }

   private C_A0B64D ļ(String param1, Language param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_46A647.a J
      // 003: ldc2_w 63937913984727
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -8253429748262654886
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 1
      // 018: ldc2_w -8255814739503625145
      // 01b: lload 3
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_46A647.ź Lorg/rusherhack/core/setting/StringSetting;
      // 021: ldc2_w -8252812339135875780
      // 024: lload 3
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/String
      // 02d: sipush 23912
      // 030: ldc2_w 7386297033699890
      // 033: lload 3
      // 034: lxor
      // 035: pop2
      // 036: pop
      // 037: ldc "/translate"
      // 039: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 03e: ldc2_w -8252397039175499727
      // 041: lload 3
      // 042: pop2
      // 043: pop2
      // 044: checkcast java/lang/String
      // 047: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 04a: ldc2_w -8250884354869257112
      // 04d: lload 3
      // 04e: pop2
      // 04f: pop2
      // 050: invokestatic org/rusherhack/client/api/utils/WebUtils$FormBuilder.create ()Lorg/rusherhack/client/api/utils/WebUtils$FormBuilder;
      // 053: ldc "v"
      // 055: ldc2_w -8251837553916937088
      // 058: lload 3
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast java/lang/String
      // 05e: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 061: aload 0
      // 062: ldc2_w -8251480790815292067
      // 065: lload 3
      // 066: pop2
      // 067: pop2
      // 068: checkcast java/lang/String
      // 06b: checkcast java/lang/String
      // 06e: invokevirtual org/rusherhack/client/api/utils/WebUtils$FormBuilder.add (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/utils/WebUtils$FormBuilder;
      // 071: sipush 15376
      // 074: ldc2_w 4742155719492031320
      // 077: lload 3
      // 078: lxor
      // 079: pop2
      // 07a: pop
      // 07b: ldc "<enc:5fd38a68>"
      // 07d: ldc2_w -8265541885706531651
      // 080: lload 3
      // 081: pop2
      // 082: pop2
      // 083: checkcast java/lang/String
      // 086: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 089: sipush 12705
      // 08c: ldc2_w 2458074838979239632
      // 08f: lload 3
      // 090: lxor
      // 091: pop2
      // 092: pop
      // 093: ldc "4r!h"
      // 095: ldc2_w -8251837553916937088
      // 098: lload 3
      // 099: pop2
      // 09a: pop2
      // 09b: checkcast java/lang/String
      // 09e: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 0a1: ldc2_w -8251480790815292067
      // 0a4: lload 3
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: checkcast java/lang/String
      // 0aa: checkcast java/lang/String
      // 0ad: invokevirtual org/rusherhack/client/api/utils/WebUtils$FormBuilder.add (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/utils/WebUtils$FormBuilder;
      // 0b0: sipush 18422
      // 0b3: ldc2_w 4641692209894303925
      // 0b6: lload 3
      // 0b7: lxor
      // 0b8: pop2
      // 0b9: pop
      // 0ba: ldc "<enc:33015d51>"
      // 0bc: ldc2_w -8265541885706531651
      // 0bf: lload 3
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast java/lang/String
      // 0c5: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 0c8: aload 2
      // 0c9: ldc2_w -8251960390246931383
      // 0cc: lload 3
      // 0cd: pop2
      // 0ce: pop2
      // 0cf: invokevirtual org/rusherhack/core/locale/Language.getName ()Ljava/lang/String;
      // 0d2: ldc2_w -8251480790815292067
      // 0d5: lload 3
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast java/lang/String
      // 0db: checkcast java/lang/String
      // 0de: invokevirtual org/rusherhack/client/api/utils/WebUtils$FormBuilder.add (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/utils/WebUtils$FormBuilder;
      // 0e1: sipush 9025
      // 0e4: ldc2_w 6095258787414232065
      // 0e7: lload 3
      // 0e8: lxor
      // 0e9: pop2
      // 0ea: pop
      // 0eb: ldc "<enc:50242325>"
      // 0ed: ldc2_w -8251837553916937088
      // 0f0: lload 3
      // 0f1: pop2
      // 0f2: pop2
      // 0f3: checkcast java/lang/String
      // 0f6: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 0f9: aload 1
      // 0fa: ldc2_w -8265364357703265498
      // 0fd: lload 3
      // 0fe: pop2
      // 0ff: pop2
      // 100: getfield org/rusherhack/client/impl/Module_46A647.B Lorg/rusherhack/core/setting/StringSetting;
      // 103: ldc2_w -8252812339135875780
      // 106: lload 3
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 10c: checkcast java/lang/String
      // 10f: ldc2_w -8251480790815292067
      // 112: lload 3
      // 113: pop2
      // 114: pop2
      // 115: checkcast java/lang/String
      // 118: checkcast java/lang/String
      // 11b: invokevirtual org/rusherhack/client/api/utils/WebUtils$FormBuilder.add (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/utils/WebUtils$FormBuilder;
      // 11e: ldc2_w -8255534879297166061
      // 121: lload 3
      // 122: pop2
      // 123: pop2
      // 124: checkcast org/rusherhack/client/api/utils/WebUtils$FormBuilder
      // 127: checkcast java/net/URI
      // 12a: invokestatic org/rusherhack/client/api/utils/WebUtils.newFormPostRequest (Ljava/net/URI;Lorg/rusherhack/client/api/utils/WebUtils$FormBuilder;)Ljava/net/http/HttpRequest$Builder;
      // 12d: ldc2_w -8251426279706167768
      // 130: lload 3
      // 131: pop2
      // 132: pop2
      // 133: invokeinterface java/net/http/HttpRequest$Builder.build ()Ljava/net/http/HttpRequest; 1
      // 138: ldc com/google/gson/JsonObject
      // 13a: ldc2_w -8266272687643096331
      // 13d: lload 3
      // 13e: pop2
      // 13f: pop2
      // 140: checkcast java/lang/Class
      // 143: invokestatic org/rusherhack/client/api/utils/WebUtils.ofJson (Ljava/lang/Class;)Ljava/net/http/HttpResponse$BodyHandler;
      // 146: ldc2_w -8253768219802262726
      // 149: lload 3
      // 14a: pop2
      // 14b: pop2
      // 14c: checkcast java/net/http/HttpResponse$BodyHandler
      // 14f: checkcast java/net/http/HttpRequest
      // 152: invokestatic org/rusherhack/client/api/utils/WebUtils.sendRequest (Ljava/net/http/HttpRequest;Ljava/net/http/HttpResponse$BodyHandler;)Ljava/net/http/HttpResponse;
      // 155: dup
      // 156: astore 0
      // 157: aload 5
      // 159: ifnonnull 1c4
      // 15c: ldc2_w -8266979322831102014
      // 15f: lload 3
      // 160: pop2
      // 161: pop2
      // 162: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
      // 167: sipush 7461
      // 16a: ldc2_w 7927045858012091387
      // 16d: lload 3
      // 16e: lxor
      // 16f: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_46A647.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: bipush 1
      // 175: dup
      // 176: pop2
      // 177: if_icmpeq 1b8
      // 17a: goto 18a
      // 17d: ldc2_w -8252726030332137854
      // 180: lload 3
      // 181: pop2
      // 182: pop2
      // 183: checkcast java/lang/Throwable
      // 186: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 189: athrow
      // 18a: new java/lang/Exception
      // 18d: dup
      // 18e: sipush 12514
      // 191: ldc2_w 6325652716849749947
      // 194: lload 3
      // 195: lxor
      // 196: pop2
      // 197: pop
      // 198: ldc_w "<enc:697607a5>"
      // 19b: ldc2_w -8265541885706531651
      // 19e: lload 3
      // 19f: pop2
      // 1a0: pop2
      // 1a1: checkcast java/lang/String
      // 1a4: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 1a7: invokespecial java/lang/Exception.<init> (Ljava/lang/String;)V
      // 1aa: athrow
      // 1ab: ldc2_w -8252726030332137854
      // 1ae: lload 3
      // 1af: pop2
      // 1b0: pop2
      // 1b1: checkcast java/lang/Throwable
      // 1b4: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1b7: athrow
      // 1b8: aload 0
      // 1b9: ldc2_w -8255066754482151264
      // 1bc: lload 3
      // 1bd: pop2
      // 1be: pop2
      // 1bf: invokeinterface java/net/http/HttpResponse.body ()Ljava/lang/Object; 1
      // 1c4: checkcast com/google/gson/JsonObject
      // 1c7: dup
      // 1c8: sipush 24029
      // 1cb: ldc2_w 1784682757550322312
      // 1ce: lload 3
      // 1cf: lxor
      // 1d0: pop2
      // 1d1: pop
      // 1d2: ldc_w "<enc:3cc8f1c>"
      // 1d5: ldc2_w -8251837553916937088
      // 1d8: lload 3
      // 1d9: pop2
      // 1da: pop2
      // 1db: checkcast java/lang/String
      // 1de: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 1e1: ldc2_w -8251643775446677800
      // 1e4: lload 3
      // 1e5: pop2
      // 1e6: pop2
      // 1e7: checkcast java/lang/String
      // 1ea: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 1ed: ldc2_w -8254779118767459298
      // 1f0: lload 3
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 1f6: astore 0
      // 1f7: sipush 2086
      // 1fa: ldc2_w 3265310214011021164
      // 1fd: lload 3
      // 1fe: lxor
      // 1ff: pop2
      // 200: pop
      // 201: ldc_w "<enc:2bdc94bd>"
      // 204: ldc2_w -8265541885706531651
      // 207: lload 3
      // 208: pop2
      // 209: pop2
      // 20a: checkcast java/lang/String
      // 20d: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 210: ldc2_w -8251643775446677800
      // 213: lload 3
      // 214: pop2
      // 215: pop2
      // 216: checkcast java/lang/String
      // 219: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 21c: ldc2_w -8265875773294616859
      // 21f: lload 3
      // 220: pop2
      // 221: pop2
      // 222: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 225: sipush 26435
      // 228: ldc2_w 3974197493872560179
      // 22b: lload 3
      // 22c: lxor
      // 22d: pop2
      // 22e: pop
      // 22f: ldc_w "9f;` f2b"
      // 232: ldc2_w -8251837553916937088
      // 235: lload 3
      // 236: pop2
      // 237: pop2
      // 238: checkcast java/lang/String
      // 23b: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 23e: ldc2_w -8251643775446677800
      // 241: lload 3
      // 242: pop2
      // 243: pop2
      // 244: checkcast java/lang/String
      // 247: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 24a: ldc2_w -8254779118767459298
      // 24d: lload 3
      // 24e: pop2
      // 24f: pop2
      // 250: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 253: astore 2
      // 254: new org/rusherhack/client/impl/C_A0B64D
      // 257: dup
      // 258: aload 0
      // 259: aload 2
      // 25a: invokespecial org/rusherhack/client/impl/C_A0B64D.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 25d: areturn
   }

   @Subscribe
   private void ϴ(EventChatMessage param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_46A647.a J
      // 003: ldc2_w 5654258924634
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2880283261070149335
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 2881100213595239514
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_46A647.Ҍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w 2879244807818370993
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w 2865715686697667769
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnonnull 072
      // 03b: ifeq 075
      // 03e: goto 04e
      // 041: ldc2_w 2879298129408050191
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: aload 5
      // 050: ldc2_w 2866270938466988032
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getfield org/rusherhack/client/impl/Module_46A647.Ƹ Ljava/util/concurrent/atomic/AtomicBoolean;
      // 059: ldc2_w 2879376162799273385
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 062: goto 072
      // 065: ldc2_w 2879298129408050191
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: checkcast java/lang/Throwable
      // 06e: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 071: athrow
      // 072: ifeq 076
      // 075: return
      // 076: aload 1
      // 077: ldc2_w 2868189977720604673
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatMessage.getMessage ()Ljava/lang/String;
      // 080: astore 0
      // 081: aload 5
      // 083: ldc2_w 2879765286276138118
      // 086: lload 2
      // 087: pop2
      // 088: pop2
      // 089: getfield org/rusherhack/client/impl/Module_46A647.Ο Lorg/rusherhack/client/api/setting/ModeSetting;
      // 08c: ldc2_w 2879244807818370993
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 095: checkcast org/rusherhack/core/locale/Language
      // 098: aload 5
      // 09a: ldc2_w 2882248257650679720
      // 09d: lload 2
      // 09e: pop2
      // 09f: pop2
      // 0a0: getfield org/rusherhack/client/impl/Module_46A647.Ƀ Lorg/rusherhack/client/api/setting/ModeSetting;
      // 0a3: ldc2_w 2879244807818370993
      // 0a6: lload 2
      // 0a7: pop2
      // 0a8: pop2
      // 0a9: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0ac: ldc2_w 2867495958719837252
      // 0af: lload 2
      // 0b0: pop2
      // 0b1: pop2
      // 0b2: invokevirtual org/rusherhack/core/locale/Language.equals (Ljava/lang/Object;)Z
      // 0b5: aload 4
      // 0b7: ifnonnull 0ea
      // 0ba: ifeq 0ce
      // 0bd: goto 0cd
      // 0c0: ldc2_w 2879298129408050191
      // 0c3: lload 2
      // 0c4: pop2
      // 0c5: pop2
      // 0c6: checkcast java/lang/Throwable
      // 0c9: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0cc: athrow
      // 0cd: return
      // 0ce: aload 0
      // 0cf: ldc_w "9"
      // 0d2: ldc2_w 2866499863806682672
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast java/lang/String
      // 0db: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 0de: ldc2_w 2881897309092578448
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: checkcast java/lang/String
      // 0e7: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 0ea: aload 4
      // 0ec: ifnonnull 12e
      // 0ef: ifne 18a
      // 0f2: goto 102
      // 0f5: ldc2_w 2879298129408050191
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: checkcast java/lang/Throwable
      // 0fe: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 101: athrow
      // 102: aload 0
      // 103: ldc_w "$"
      // 106: ldc2_w 2879676427852305933
      // 109: lload 2
      // 10a: pop2
      // 10b: pop2
      // 10c: checkcast java/lang/String
      // 10f: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 112: ldc2_w 2881897309092578448
      // 115: lload 2
      // 116: pop2
      // 117: pop2
      // 118: checkcast java/lang/String
      // 11b: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 11e: goto 12e
      // 121: ldc2_w 2879298129408050191
      // 124: lload 2
      // 125: pop2
      // 126: pop2
      // 127: checkcast java/lang/Throwable
      // 12a: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 12d: athrow
      // 12e: aload 4
      // 130: ifnonnull 172
      // 133: ifne 18a
      // 136: goto 146
      // 139: ldc2_w 2879298129408050191
      // 13c: lload 2
      // 13d: pop2
      // 13e: pop2
      // 13f: checkcast java/lang/Throwable
      // 142: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 145: athrow
      // 146: aload 0
      // 147: ldc_w "6"
      // 14a: ldc2_w 2866499863806682672
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: checkcast java/lang/String
      // 153: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 156: ldc2_w 2881897309092578448
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: checkcast java/lang/String
      // 15f: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 162: goto 172
      // 165: ldc2_w 2879298129408050191
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: checkcast java/lang/Throwable
      // 16e: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 171: athrow
      // 172: aload 4
      // 174: ifnonnull 1bb
      // 177: ifeq 18b
      // 17a: goto 18a
      // 17d: ldc2_w 2879298129408050191
      // 180: lload 2
      // 181: pop2
      // 182: pop2
      // 183: checkcast java/lang/Throwable
      // 186: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 189: athrow
      // 18a: return
      // 18b: aload 1
      // 18c: bipush 3
      // 18d: bipush 1
      // 18e: ishr
      // 18f: dup
      // 190: dup
      // 191: pop2
      // 192: ldc2_w 2880861215500195244
      // 195: lload 2
      // 196: pop2
      // 197: pop2
      // 198: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 19b: aload 5
      // 19d: ldc2_w 2867798944816144672
      // 1a0: lload 2
      // 1a1: pop2
      // 1a2: pop2
      // 1a3: getfield org/rusherhack/client/impl/Module_46A647.Α Lorg/rusherhack/core/setting/BooleanSetting;
      // 1a6: ldc2_w 2879244807818370993
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1af: checkcast java/lang/Boolean
      // 1b2: ldc2_w 2865715686697667769
      // 1b5: lload 2
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 1bb: ifeq 259
      // 1be: ldc2_w 2875040922415030250
      // 1c1: lload 2
      // 1c2: pop2
      // 1c3: pop2
      // 1c4: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1c7: ldc2_w 2873871997149784544
      // 1ca: lload 2
      // 1cb: pop2
      // 1cc: pop2
      // 1cd: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 1d0: ldc2_w 2879973873943438711
      // 1d3: lload 2
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: invokevirtual net/minecraft/class_329.method_1743 ()Lnet/minecraft/class_338;
      // 1d9: aload 0
      // 1da: aload 5
      // 1dc: ldc2_w 2879765286276138118
      // 1df: lload 2
      // 1e0: pop2
      // 1e1: pop2
      // 1e2: getfield org/rusherhack/client/impl/Module_46A647.Ο Lorg/rusherhack/client/api/setting/ModeSetting;
      // 1e5: ldc2_w 2879244807818370993
      // 1e8: lload 2
      // 1e9: pop2
      // 1ea: pop2
      // 1eb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1ee: checkcast org/rusherhack/core/locale/Language
      // 1f1: ldc2_w 2882214595536853059
      // 1f4: lload 2
      // 1f5: pop2
      // 1f6: pop2
      // 1f7: invokevirtual org/rusherhack/core/locale/Language.getDisplayName ()Ljava/lang/String;
      // 1fa: sipush 13650
      // 1fd: ldc2_w 2400662068758900881
      // 200: lload 2
      // 201: lxor
      // 202: pop2
      // 203: pop
      // 204: ldc_w "Translating \""
      // 207: dup_x2
      // 208: pop
      // 209: sipush 18968
      // 20c: ldc2_w 4758841883009028033
      // 20f: lload 2
      // 210: lxor
      // 211: pop2
      // 212: pop
      // 213: ldc_w "\" to "
      // 216: swap
      // 217: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 21c: ldc2_w 2867968152038870469
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: checkcast java/lang/String
      // 225: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 228: ldc2_w 2865501541463480765
      // 22b: lload 2
      // 22c: pop2
      // 22d: pop2
      // 22e: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 231: ldc2_w 2881712804285806437
      // 234: lload 2
      // 235: pop2
      // 236: pop2
      // 237: checkcast net/minecraft/class_124
      // 23a: invokevirtual net/minecraft/class_5250.method_27692 (Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;
      // 23d: ldc2_w 2877930621826110598
      // 240: lload 2
      // 241: pop2
      // 242: pop2
      // 243: checkcast net/minecraft/class_2561
      // 246: invokevirtual net/minecraft/class_338.method_1812 (Lnet/minecraft/class_2561;)V
      // 249: goto 259
      // 24c: ldc2_w 2879298129408050191
      // 24f: lload 2
      // 250: pop2
      // 251: pop2
      // 252: checkcast java/lang/Throwable
      // 255: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 258: athrow
      // 259: aload 0
      // 25a: astore 1
      // 25b: ldc2_w 2867191006554123289
      // 25e: lload 2
      // 25f: pop2
      // 260: pop2
      // 261: getstatic org/rusherhack/client/C_C4ACF3.Ò Ljava/util/concurrent/ExecutorService;
      // 264: aload 5
      // 266: aload 1
      // 267: invokedynamic run (Lorg/rusherhack/client/impl/Module_46A647;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_46A647.lambda$onChatSend$2 (Ljava/lang/String;)V, ()V ]
      // 26c: ldc2_w 2881854421755967091
      // 26f: lload 2
      // 270: pop2
      // 271: pop2
      // 272: checkcast java/lang/Runnable
      // 275: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 27a: return
   }

   @Subscribe
   private void ŕ(EventChatCommand param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_46A647.a J
      // 003: ldc2_w 49853162061741
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -2013115429973867232
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 011: astore 4
      // 013: aload 0
      // 014: astore 6
      // 016: aload 6
      // 018: ldc2_w -2014075426615412819
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/client/impl/Module_46A647.Ҍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 021: ldc2_w -2017039139173753786
      // 024: lload 2
      // 025: pop2
      // 026: pop2
      // 027: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -2003475898648834226
      // 030: lload 2
      // 031: pop2
      // 032: pop2
      // 033: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 036: aload 4
      // 038: ifnonnull 07e
      // 03b: ifeq 0d2
      // 03e: goto 04e
      // 041: ldc2_w -2016915441325471752
      // 044: lload 2
      // 045: pop2
      // 046: pop2
      // 047: checkcast java/lang/Throwable
      // 04a: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 04d: athrow
      // 04e: aload 6
      // 050: ldc2_w -2013399575729034791
      // 053: lload 2
      // 054: pop2
      // 055: pop2
      // 056: getfield org/rusherhack/client/impl/Module_46A647.ӄ Lorg/rusherhack/core/setting/BooleanSetting;
      // 059: ldc2_w -2017039139173753786
      // 05c: lload 2
      // 05d: pop2
      // 05e: pop2
      // 05f: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 062: checkcast java/lang/Boolean
      // 065: ldc2_w -2003475898648834226
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 06e: goto 07e
      // 071: ldc2_w -2016915441325471752
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: checkcast java/lang/Throwable
      // 07a: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 07d: athrow
      // 07e: aload 4
      // 080: ifnonnull 0ba
      // 083: ifeq 0d2
      // 086: goto 096
      // 089: ldc2_w -2016915441325471752
      // 08c: lload 2
      // 08d: pop2
      // 08e: pop2
      // 08f: checkcast java/lang/Throwable
      // 092: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 095: athrow
      // 096: aload 6
      // 098: ldc2_w -2004064140049353737
      // 09b: lload 2
      // 09c: pop2
      // 09d: pop2
      // 09e: getfield org/rusherhack/client/impl/Module_46A647.Ƹ Ljava/util/concurrent/atomic/AtomicBoolean;
      // 0a1: ldc2_w -2016854870195501474
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 0aa: goto 0ba
      // 0ad: ldc2_w -2016915441325471752
      // 0b0: lload 2
      // 0b1: pop2
      // 0b2: pop2
      // 0b3: checkcast java/lang/Throwable
      // 0b6: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0b9: athrow
      // 0ba: aload 4
      // 0bc: ifnonnull 107
      // 0bf: ifeq 0d3
      // 0c2: goto 0d2
      // 0c5: ldc2_w -2016915441325471752
      // 0c8: lload 2
      // 0c9: pop2
      // 0ca: pop2
      // 0cb: checkcast java/lang/Throwable
      // 0ce: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d1: athrow
      // 0d2: return
      // 0d3: aload 6
      // 0d5: ldc2_w -2017098929054267535
      // 0d8: lload 2
      // 0d9: pop2
      // 0da: pop2
      // 0db: getfield org/rusherhack/client/impl/Module_46A647.Ο Lorg/rusherhack/client/api/setting/ModeSetting;
      // 0de: ldc2_w -2017039139173753786
      // 0e1: lload 2
      // 0e2: pop2
      // 0e3: pop2
      // 0e4: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0e7: checkcast org/rusherhack/core/locale/Language
      // 0ea: aload 6
      // 0ec: ldc2_w -2015107980540109729
      // 0ef: lload 2
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: getfield org/rusherhack/client/impl/Module_46A647.Ƀ Lorg/rusherhack/client/api/setting/ModeSetting;
      // 0f5: ldc2_w -2017039139173753786
      // 0f8: lload 2
      // 0f9: pop2
      // 0fa: pop2
      // 0fb: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0fe: ldc2_w -2000640491677878349
      // 101: lload 2
      // 102: pop2
      // 103: pop2
      // 104: invokevirtual org/rusherhack/core/locale/Language.equals (Ljava/lang/Object;)Z
      // 107: ifeq 10b
      // 10a: return
      // 10b: aload 1
      // 10c: ldc2_w -2010944494607183368
      // 10f: lload 2
      // 110: pop2
      // 111: pop2
      // 112: invokevirtual org/rusherhack/client/api/events/client/chat/EventChatCommand.getCommand ()Ljava/lang/String;
      // 115: ldc2_w -1999777378465727495
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 11e: astore 5
      // 120: aconst_null
      // 121: astore 8
      // 123: aload 5
      // 125: ldc_w "'"
      // 128: ldc2_w -2017188191204272646
      // 12b: lload 2
      // 12c: pop2
      // 12d: pop2
      // 12e: checkcast java/lang/String
      // 131: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 134: ldc2_w -2017383063909604692
      // 137: lload 2
      // 138: pop2
      // 139: pop2
      // 13a: checkcast java/lang/String
      // 13d: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 140: dup
      // 141: astore 7
      // 143: bipush 3
      // 144: bipush 2
      // 145: ishr
      // 146: bipush 1
      // 147: dup
      // 148: pop2
      // 149: aaload
      // 14a: ldc2_w -2000118516071155062
      // 14d: lload 2
      // 14e: pop2
      // 14f: pop2
      // 150: invokevirtual java/lang/String.toLowerCase ()Ljava/lang/String;
      // 153: astore 0
      // 154: ldc2_w -2013380857163449538
      // 157: lload 2
      // 158: pop2
      // 159: pop2
      // 15a: getstatic org/rusherhack/client/api/utils/ChatUtils.MESSAGE_COMMANDS Ljava/util/HashSet;
      // 15d: aload 0
      // 15e: ldc2_w -2014657254788166650
      // 161: lload 2
      // 162: pop2
      // 163: pop2
      // 164: invokevirtual java/util/HashSet.contains (Ljava/lang/Object;)Z
      // 167: aload 4
      // 169: ifnonnull 193
      // 16c: ifne 180
      // 16f: goto 17f
      // 172: ldc2_w -2016915441325471752
      // 175: lload 2
      // 176: pop2
      // 177: pop2
      // 178: checkcast java/lang/Throwable
      // 17b: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 17e: athrow
      // 17f: return
      // 180: ldc2_w -2011928783763882436
      // 183: lload 2
      // 184: pop2
      // 185: pop2
      // 186: getstatic org/rusherhack/client/api/utils/ChatUtils.REPLY_COMMANDS Ljava/util/HashSet;
      // 189: aload 0
      // 18a: ldc2_w -2014657254788166650
      // 18d: lload 2
      // 18e: pop2
      // 18f: pop2
      // 190: invokevirtual java/util/HashSet.contains (Ljava/lang/Object;)Z
      // 193: istore 0
      // 194: aload 7
      // 196: arraylength
      // 197: iload 0
      // 198: aload 4
      // 19a: ifnonnull 1c5
      // 19d: ifeq 1c4
      // 1a0: goto 1b0
      // 1a3: ldc2_w -2016915441325471752
      // 1a6: lload 2
      // 1a7: pop2
      // 1a8: pop2
      // 1a9: checkcast java/lang/Throwable
      // 1ac: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1af: athrow
      // 1b0: bipush 2
      // 1b1: bipush 1
      // 1b2: dup
      // 1b3: pop2
      // 1b4: goto 1c8
      // 1b7: ldc2_w -2016915441325471752
      // 1ba: lload 2
      // 1bb: pop2
      // 1bc: pop2
      // 1bd: checkcast java/lang/Throwable
      // 1c0: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1c3: athrow
      // 1c4: bipush 3
      // 1c5: bipush 1
      // 1c6: dup
      // 1c7: pop2
      // 1c8: if_icmpge 1cc
      // 1cb: return
      // 1cc: bipush 0
      // 1cd: bipush 1
      // 1ce: dup
      // 1cf: pop2
      // 1d0: istore 9
      // 1d2: bipush 3
      // 1d3: bipush 4
      // 1d4: iand
      // 1d5: bipush 1
      // 1d6: dup
      // 1d7: pop2
      // 1d8: dup
      // 1d9: istore 10
      // 1db: iload 0
      // 1dc: ifeq 20a
      // 1df: bipush 3
      // 1e0: bipush 5
      // 1e1: iand
      // 1e2: dup
      // 1e3: dup
      // 1e4: pop2
      // 1e5: aload 4
      // 1e7: ifnonnull 20b
      // 1ea: goto 1fa
      // 1ed: ldc2_w -2016915441325471752
      // 1f0: lload 2
      // 1f1: pop2
      // 1f2: pop2
      // 1f3: checkcast java/lang/Throwable
      // 1f6: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1f9: athrow
      // 1fa: goto 20e
      // 1fd: ldc2_w -2016915441325471752
      // 200: lload 2
      // 201: pop2
      // 202: pop2
      // 203: checkcast java/lang/Throwable
      // 206: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 209: athrow
      // 20a: bipush 2
      // 20b: bipush 1
      // 20c: dup
      // 20d: pop2
      // 20e: if_icmpge 237
      // 211: aload 7
      // 213: iload 10
      // 215: aaload
      // 216: astore 11
      // 218: iload 9
      // 21a: aload 11
      // 21c: ldc2_w -2000033431242119329
      // 21f: lload 2
      // 220: pop2
      // 221: pop2
      // 222: invokevirtual java/lang/String.length ()I
      // 225: bipush 5
      // 226: bipush 2
      // 227: ishr
      // 228: dup
      // 229: dup
      // 22a: pop2
      // 22b: iinc 10 1
      // 22e: iadd
      // 22f: iadd
      // 230: istore 9
      // 232: iload 10
      // 234: goto 1db
      // 237: aload 5
      // 239: dup
      // 23a: bipush 3
      // 23b: bipush 2
      // 23c: ishr
      // 23d: bipush 1
      // 23e: dup
      // 23f: pop2
      // 240: iload 9
      // 242: ldc2_w -2013947786989754821
      // 245: lload 2
      // 246: pop2
      // 247: pop2
      // 248: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 24b: astore 8
      // 24d: iload 9
      // 24f: ldc2_w -2000266895200307305
      // 252: lload 2
      // 253: pop2
      // 254: pop2
      // 255: invokevirtual java/lang/String.substring (I)Ljava/lang/String;
      // 258: aload 4
      // 25a: ifnonnull 330
      // 25d: astore 5
      // 25f: aload 6
      // 261: aload 1
      // 262: bipush 5
      // 263: bipush 2
      // 264: ishr
      // 265: dup
      // 266: dup
      // 267: pop2
      // 268: ldc2_w -2013733074179910053
      // 26b: lload 2
      // 26c: pop2
      // 26d: pop2
      // 26e: invokevirtual org/rusherhack/core/event/type/EventCancellable.setCancelled (Z)V
      // 271: ldc2_w -2000900601426582825
      // 274: lload 2
      // 275: pop2
      // 276: pop2
      // 277: getfield org/rusherhack/client/impl/Module_46A647.Α Lorg/rusherhack/core/setting/BooleanSetting;
      // 27a: ldc2_w -2017039139173753786
      // 27d: lload 2
      // 27e: pop2
      // 27f: pop2
      // 280: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 283: checkcast java/lang/Boolean
      // 286: ldc2_w -2003475898648834226
      // 289: lload 2
      // 28a: pop2
      // 28b: pop2
      // 28c: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 28f: ifeq 32e
      // 292: ldc2_w -2012798905198470115
      // 295: lload 2
      // 296: pop2
      // 297: pop2
      // 298: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 29b: ldc2_w -2011662996260656617
      // 29e: lload 2
      // 29f: pop2
      // 2a0: pop2
      // 2a1: getfield net/minecraft/class_310.field_1705 Lnet/minecraft/class_329;
      // 2a4: ldc2_w -2017453711171377536
      // 2a7: lload 2
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: invokevirtual net/minecraft/class_329.method_1743 ()Lnet/minecraft/class_338;
      // 2ad: aload 5
      // 2af: aload 6
      // 2b1: ldc2_w -2017098929054267535
      // 2b4: lload 2
      // 2b5: pop2
      // 2b6: pop2
      // 2b7: getfield org/rusherhack/client/impl/Module_46A647.Ο Lorg/rusherhack/client/api/setting/ModeSetting;
      // 2ba: ldc2_w -2017039139173753786
      // 2bd: lload 2
      // 2be: pop2
      // 2bf: pop2
      // 2c0: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 2c3: checkcast org/rusherhack/core/locale/Language
      // 2c6: ldc2_w -2015212861802914892
      // 2c9: lload 2
      // 2ca: pop2
      // 2cb: pop2
      // 2cc: invokevirtual org/rusherhack/core/locale/Language.getDisplayName ()Ljava/lang/String;
      // 2cf: sipush 17311
      // 2d2: ldc2_w 3316268695922394547
      // 2d5: lload 2
      // 2d6: lxor
      // 2d7: pop2
      // 2d8: pop
      // 2d9: ldc_w "Translating \""
      // 2dc: dup_x2
      // 2dd: pop
      // 2de: sipush 6750
      // 2e1: ldc2_w 7248094254063950965
      // 2e4: lload 2
      // 2e5: lxor
      // 2e6: pop2
      // 2e7: pop
      // 2e8: ldc_w "\" to "
      // 2eb: swap
      // 2ec: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001\u0001\u0001" ]
      // 2f1: ldc2_w -2001223699462435278
      // 2f4: lload 2
      // 2f5: pop2
      // 2f6: pop2
      // 2f7: checkcast java/lang/String
      // 2fa: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 2fd: ldc2_w -2003145209967797686
      // 300: lload 2
      // 301: pop2
      // 302: pop2
      // 303: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 306: ldc2_w -2014570335252401006
      // 309: lload 2
      // 30a: pop2
      // 30b: pop2
      // 30c: checkcast net/minecraft/class_124
      // 30f: invokevirtual net/minecraft/class_5250.method_27692 (Lnet/minecraft/class_124;)Lnet/minecraft/class_5250;
      // 312: ldc2_w -2015538042689693839
      // 315: lload 2
      // 316: pop2
      // 317: pop2
      // 318: checkcast net/minecraft/class_2561
      // 31b: invokevirtual net/minecraft/class_338.method_1812 (Lnet/minecraft/class_2561;)V
      // 31e: goto 32e
      // 321: ldc2_w -2016915441325471752
      // 324: lload 2
      // 325: pop2
      // 326: pop2
      // 327: checkcast java/lang/Throwable
      // 32a: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 32d: athrow
      // 32e: aload 5
      // 330: astore 10
      // 332: aload 8
      // 334: astore 11
      // 336: ldc2_w -2000328908670390290
      // 339: lload 2
      // 33a: pop2
      // 33b: pop2
      // 33c: getstatic org/rusherhack/client/C_C4ACF3.Ò Ljava/util/concurrent/ExecutorService;
      // 33f: aload 6
      // 341: aload 10
      // 343: aload 11
      // 345: invokedynamic run (Lorg/rusherhack/client/impl/Module_46A647;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_46A647.lambda$onSendCommand$5 (Ljava/lang/String;Ljava/lang/String;)V, ()V ]
      // 34a: ldc2_w -2014992356004268668
      // 34d: lload 2
      // 34e: pop2
      // 34f: pop2
      // 350: checkcast java/lang/Runnable
      // 353: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 358: return
   }

   @Subscribe
   private void ѽ(EventAddChat param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_46A647.a J
      // 003: ldc2_w 93616080600771
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -6529794647261871026
      // 00b: lload 2
      // 00c: invokedynamic æ (JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: astore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w -6529150886917088595
      // 01b: lload 2
      // 01c: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 021: ldc2_w -6526716531164553944
      // 024: lload 2
      // 025: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02a: checkcast java/lang/Boolean
      // 02d: ldc2_w -6531273637637157344
      // 030: lload 2
      // 031: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: aload 4
      // 038: ifnonnull 063
      // 03b: ifeq 066
      // 03e: goto 04b
      // 041: ldc2_w -6526839129551747434
      // 044: lload 2
      // 045: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: athrow
      // 04b: aload 5
      // 04d: ldc2_w -6531094530669575955
      // 050: lload 2
      // 051: invokedynamic é (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: goto 063
      // 059: ldc2_w -6526839129551747434
      // 05c: lload 2
      // 05d: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 062: athrow
      // 063: ifeq 067
      // 066: return
      // 067: new java/util/concurrent/atomic/AtomicReference
      // 06a: dup
      // 06b: aload 1
      // 06c: ldc2_w -6533908504917786835
      // 06f: lload 2
      // 070: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_2561; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: invokespecial java/util/concurrent/atomic/AtomicReference.<init> (Ljava/lang/Object;)V
      // 078: dup
      // 079: astore 7
      // 07b: ldc2_w -6533732824648877349
      // 07e: lload 2
      // 07f: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 084: checkcast net/minecraft/class_2561
      // 087: ldc2_w -6528443245345651012
      // 08a: lload 2
      // 08b: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 090: ldc2_w -6529576322807125264
      // 093: lload 2
      // 094: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 099: dup
      // 09a: astore 8
      // 09c: bipush 5
      // 09d: bipush 2
      // 09e: ishr
      // 09f: dup
      // 0a0: dup
      // 0a1: pop2
      // 0a2: ldc2_w -6528875684637796836
      // 0a5: lload 2
      // 0a6: invokedynamic æ (Ljava/lang/Object;ZJJ)Lorg/rusherhack/client/api/utils/objects/PlayerMessage; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: dup
      // 0ac: astore 0
      // 0ad: aload 4
      // 0af: ifnonnull 0c3
      // 0b2: ifnull 0e1
      // 0b5: goto 0c2
      // 0b8: ldc2_w -6526839129551747434
      // 0bb: lload 2
      // 0bc: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c1: athrow
      // 0c2: aload 0
      // 0c3: aload 4
      // 0c5: ifnonnull 0ed
      // 0c8: ldc2_w -6526440829736133863
      // 0cb: lload 2
      // 0cc: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d1: ifnonnull 0ec
      // 0d4: goto 0e1
      // 0d7: ldc2_w -6526839129551747434
      // 0da: lload 2
      // 0db: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: athrow
      // 0e1: return
      // 0e2: ldc2_w -6526839129551747434
      // 0e5: lload 2
      // 0e6: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: aload 4
      // 0ef: ifnonnull 14c
      // 0f2: instanceof org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper
      // 0f5: ifeq 14b
      // 0f8: goto 105
      // 0fb: ldc2_w -6526839129551747434
      // 0fe: lload 2
      // 0ff: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 104: athrow
      // 105: aload 0
      // 106: checkcast org/rusherhack/client/api/utils/objects/PlayerMessage$Whisper
      // 109: aload 4
      // 10b: ifnonnull 14c
      // 10e: goto 11b
      // 111: ldc2_w -6526839129551747434
      // 114: lload 2
      // 115: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: athrow
      // 11b: astore 6
      // 11d: aload 5
      // 11f: ldc2_w -6530061459911153481
      // 122: lload 2
      // 123: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 128: ldc2_w -6526716531164553944
      // 12b: lload 2
      // 12c: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: checkcast java/lang/Boolean
      // 134: ldc2_w -6531273637637157344
      // 137: lload 2
      // 138: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13d: ifne 14b
      // 140: return
      // 141: ldc2_w -6526839129551747434
      // 144: lload 2
      // 145: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14a: athrow
      // 14b: aload 0
      // 14c: ldc2_w -6526440829736133863
      // 14f: lload 2
      // 150: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 155: aload 4
      // 157: ifnonnull 1cf
      // 15a: ifnull 1c5
      // 15d: goto 16a
      // 160: ldc2_w -6526839129551747434
      // 163: lload 2
      // 164: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 169: athrow
      // 16a: aload 0
      // 16b: ldc2_w -6526440829736133863
      // 16e: lload 2
      // 16f: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 174: ldc2_w -6521385447701029517
      // 177: lload 2
      // 178: invokedynamic Ú (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17d: ldc2_w -6532531350510702141
      // 180: lload 2
      // 181: invokedynamic Ñ (Ljava/lang/Object;JJ)Lnet/minecraft/class_320; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 186: ldc2_w -6523451688216276239
      // 189: lload 2
      // 18a: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18f: aload 4
      // 191: ifnonnull 1d0
      // 194: goto 1a1
      // 197: ldc2_w -6526839129551747434
      // 19a: lload 2
      // 19b: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a0: athrow
      // 1a1: ldc2_w -6528564901121026016
      // 1a4: lload 2
      // 1a5: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1aa: ifeq 1c5
      // 1ad: goto 1ba
      // 1b0: ldc2_w -6526839129551747434
      // 1b3: lload 2
      // 1b4: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: athrow
      // 1ba: return
      // 1bb: ldc2_w -6526839129551747434
      // 1be: lload 2
      // 1bf: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c4: athrow
      // 1c5: aload 0
      // 1c6: ldc2_w -6529633314327396008
      // 1c9: lload 2
      // 1ca: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1cf: dup
      // 1d0: astore 6
      // 1d2: ldc2_w -6534709576492571087
      // 1d5: lload 2
      // 1d6: invokedynamic Ñ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1db: aload 4
      // 1dd: ifnonnull 21f
      // 1e0: bipush 2
      // 1e1: bipush 1
      // 1e2: dup
      // 1e3: pop2
      // 1e4: if_icmpgt 1ff
      // 1e7: goto 1f4
      // 1ea: ldc2_w -6526839129551747434
      // 1ed: lload 2
      // 1ee: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: athrow
      // 1f4: return
      // 1f5: ldc2_w -6526839129551747434
      // 1f8: lload 2
      // 1f9: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fe: athrow
      // 1ff: aload 5
      // 201: ldc2_w -6530735827056995332
      // 204: lload 2
      // 205: invokedynamic é (Ljava/lang/Object;JJ)Lorg/rusherhack/core/setting/BooleanSetting; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20a: ldc2_w -6526716531164553944
      // 20d: lload 2
      // 20e: invokedynamic Ñ (Ljava/lang/Object;JJ)Ljava/lang/Object; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 213: checkcast java/lang/Boolean
      // 216: ldc2_w -6531273637637157344
      // 219: lload 2
      // 21a: invokedynamic Ñ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21f: ifne 23f
      // 222: aload 1
      // 223: bipush 3
      // 224: bipush 1
      // 225: ishr
      // 226: dup
      // 227: dup
      // 228: pop2
      // 229: ldc2_w -6529181504198387915
      // 22c: lload 2
      // 22d: invokedynamic Ñ (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 232: goto 23f
      // 235: ldc2_w -6526839129551747434
      // 238: lload 2
      // 239: invokedynamic æ (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23e: athrow
      // 23f: ldc2_w -6533844518285283712
      // 242: lload 2
      // 243: invokedynamic Ú (JJ)Ljava/util/concurrent/ExecutorService; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 248: aload 5
      // 24a: aload 6
      // 24c: aload 8
      // 24e: aload 0
      // 24f: aload 7
      // 251: invokedynamic run (Lorg/rusherhack/client/impl/Module_46A647;Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/utils/objects/PlayerMessage;Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/Module_46A647.lambda$onChatReceive$6 (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/utils/objects/PlayerMessage;Ljava/util/concurrent/atomic/AtomicReference;)V, ()V ]
      // 256: ldc2_w -6528188304657632022
      // 259: lload 2
      // 25a: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 25f: return
   }

   public Module_46A647() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_46A647.a J
      // 003: ldc2_w 41159534611711
      // 006: lxor
      // 007: lstore 1
      // 008: aload 0
      // 009: astore 6
      // 00b: aload 6
      // 00d: sipush 12227
      // 010: ldc2_w 8085655443218094768
      // 013: lload 1
      // 014: lxor
      // 015: pop2
      // 016: pop
      // 017: ldc_w "S'f;t9f!b"
      // 01a: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 01d: sipush 10848
      // 020: ldc2_w 5450846518653476611
      // 023: lload 1
      // 024: lxor
      // 025: pop2
      // 026: pop
      // 027: ldc_w "Translates messages in chat"
      // 02a: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 02d: ldc2_w -7539374418186105365
      // 030: lload 1
      // 031: pop2
      // 032: pop2
      // 033: getstatic org/rusherhack/client/api/feature/module/ModuleCategory.CHAT Lorg/rusherhack/client/api/feature/module/ModuleCategory;
      // 036: invokespecial org/rusherhack/client/api/feature/module/ToggleableModule.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/client/api/feature/module/ModuleCategory;)V
      // 039: new org/rusherhack/client/api/setting/ModeSetting
      // 03c: aload 6
      // 03e: dup_x1
      // 03f: dup
      // 040: pop2
      // 041: dup
      // 042: sipush 28700
      // 045: ldc2_w 5208830290466637168
      // 048: lload 1
      // 049: lxor
      // 04a: pop2
      // 04b: pop
      // 04c: ldc_w "<enc:2be71a78>"
      // 04f: ldc2_w -7542532945691842904
      // 052: lload 1
      // 053: pop2
      // 054: pop2
      // 055: checkcast java/lang/String
      // 058: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 05b: sipush 3540
      // 05e: ldc2_w 1716212665218398398
      // 061: lload 1
      // 062: lxor
      // 063: pop2
      // 064: pop
      // 065: ldc_w "<enc:7497471b>"
      // 068: ldc2_w -7538187694458825067
      // 06b: lload 1
      // 06c: pop2
      // 06d: pop2
      // 06e: checkcast java/lang/String
      // 071: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 074: aconst_null
      // 075: bipush 2
      // 076: bipush 5
      // 077: iand
      // 078: bipush 1
      // 079: dup
      // 07a: pop2
      // 07b: anewarray 206
      // 07e: bipush 1
      // 07f: dup
      // 080: pop2
      // 081: invokespecial org/rusherhack/client/api/setting/ModeSetting.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/core/interfaces/INamed;[Lorg/rusherhack/core/interfaces/INamed;)V
      // 084: putfield org/rusherhack/client/impl/Module_46A647.Ƀ Lorg/rusherhack/client/api/setting/ModeSetting;
      // 087: aload 6
      // 089: dup
      // 08a: new org/rusherhack/core/setting/BooleanSetting
      // 08d: aload 6
      // 08f: dup_x1
      // 090: dup
      // 091: pop2
      // 092: dup
      // 093: sipush 28968
      // 096: ldc2_w 3727344010421339257
      // 099: lload 1
      // 09a: lxor
      // 09b: pop2
      // 09c: pop
      // 09d: ldc_w "<enc:6141c271>"
      // 0a0: ldc2_w -7542532945691842904
      // 0a3: lload 1
      // 0a4: pop2
      // 0a5: pop2
      // 0a6: checkcast java/lang/String
      // 0a9: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 0ac: sipush 1994
      // 0af: ldc2_w 5408135143541928622
      // 0b2: lload 1
      // 0b3: lxor
      // 0b4: pop2
      // 0b5: pop
      // 0b6: ldc_w "<enc:de58d71>"
      // 0b9: ldc2_w -7538187694458825067
      // 0bc: lload 1
      // 0bd: pop2
      // 0be: pop2
      // 0bf: checkcast java/lang/String
      // 0c2: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 0c5: bipush 5
      // 0c6: bipush 2
      // 0c7: ishr
      // 0c8: dup
      // 0c9: dup
      // 0ca: pop2
      // 0cb: ldc2_w -7534826933036354311
      // 0ce: lload 1
      // 0cf: pop2
      // 0d0: pop2
      // 0d1: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 0d4: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 0d7: putfield org/rusherhack/client/impl/Module_46A647.ӄ Lorg/rusherhack/core/setting/BooleanSetting;
      // 0da: new org/rusherhack/core/setting/BooleanSetting
      // 0dd: aload 6
      // 0df: dup_x2
      // 0e0: dup
      // 0e1: pop2
      // 0e2: dup
      // 0e3: sipush 7410
      // 0e6: ldc2_w 4100207856382077353
      // 0e9: lload 1
      // 0ea: lxor
      // 0eb: pop2
      // 0ec: pop
      // 0ed: ldc_w "T0i1n;`"
      // 0f0: ldc2_w -7542532945691842904
      // 0f3: lload 1
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast java/lang/String
      // 0f9: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 0fc: sipush 27553
      // 0ff: ldc2_w 7649062442673184456
      // 102: lload 1
      // 103: lxor
      // 104: pop2
      // 105: pop
      // 106: ldc_w "<enc:1ec2726f>"
      // 109: ldc2_w -7538187694458825067
      // 10c: lload 1
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast java/lang/String
      // 112: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 115: bipush 3
      // 116: bipush 4
      // 117: iand
      // 118: bipush 1
      // 119: dup
      // 11a: pop2
      // 11b: ldc2_w -7534826933036354311
      // 11e: lload 1
      // 11f: pop2
      // 120: pop2
      // 121: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 124: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 127: putfield org/rusherhack/client/impl/Module_46A647.Ҍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 12a: new org/rusherhack/core/setting/BooleanSetting
      // 12d: aload 6
      // 12f: dup
      // 130: pop2
      // 131: dup
      // 132: sipush 3143
      // 135: ldc2_w 842154162856687901
      // 138: lload 1
      // 139: lxor
      // 13a: pop2
      // 13b: pop
      // 13c: ldc_w "<enc:50235133>"
      // 13f: ldc2_w -7542532945691842904
      // 142: lload 1
      // 143: pop2
      // 144: pop2
      // 145: checkcast java/lang/String
      // 148: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 14b: bipush 5
      // 14c: bipush 2
      // 14d: ishr
      // 14e: dup
      // 14f: dup
      // 150: pop2
      // 151: ldc2_w -7534826933036354311
      // 154: lload 1
      // 155: pop2
      // 156: pop2
      // 157: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 15a: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 15d: putfield org/rusherhack/client/impl/Module_46A647.Α Lorg/rusherhack/core/setting/BooleanSetting;
      // 160: new org/rusherhack/client/api/setting/ModeSetting
      // 163: aload 6
      // 165: dup
      // 166: pop2
      // 167: dup
      // 168: sipush 16113
      // 16b: ldc2_w 7633106135603006380
      // 16e: lload 1
      // 16f: lxor
      // 170: pop2
      // 171: pop
      // 172: ldc_w "<enc:3f1e530c>"
      // 175: ldc2_w -7538187694458825067
      // 178: lload 1
      // 179: pop2
      // 17a: pop2
      // 17b: checkcast java/lang/String
      // 17e: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 181: sipush 19211
      // 184: ldc2_w 1198488352746454630
      // 187: lload 1
      // 188: lxor
      // 189: pop2
      // 18a: pop
      // 18b: ldc_w "S=buk4i2r4`0'!hut0i1',h uuj0t&f2b&'4t"
      // 18e: ldc2_w -7542532945691842904
      // 191: lload 1
      // 192: pop2
      // 193: pop2
      // 194: checkcast java/lang/String
      // 197: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 19a: aconst_null
      // 19b: bipush 5
      // 19c: bipush 3
      // 19d: ishr
      // 19e: bipush 1
      // 19f: dup
      // 1a0: pop2
      // 1a1: anewarray 206
      // 1a4: bipush 1
      // 1a5: dup
      // 1a6: pop2
      // 1a7: invokespecial org/rusherhack/client/api/setting/ModeSetting.<init> (Ljava/lang/String;Ljava/lang/String;Lorg/rusherhack/core/interfaces/INamed;[Lorg/rusherhack/core/interfaces/INamed;)V
      // 1aa: putfield org/rusherhack/client/impl/Module_46A647.Ο Lorg/rusherhack/client/api/setting/ModeSetting;
      // 1ad: ldc2_w -7539604021154171278
      // 1b0: lload 1
      // 1b1: pop2
      // 1b2: pop2
      // 1b3: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 1b6: bipush 3
      // 1b7: bipush 2
      // 1b8: ishr
      // 1b9: aload 6
      // 1bb: dup_x1
      // 1bc: dup_x2
      // 1bd: aload 6
      // 1bf: dup
      // 1c0: dup2
      // 1c1: new org/rusherhack/core/setting/BooleanSetting
      // 1c4: aload 6
      // 1c6: dup_x1
      // 1c7: dup
      // 1c8: pop2
      // 1c9: dup
      // 1ca: sipush 29034
      // 1cd: ldc2_w 5206714177442317328
      // 1d0: lload 1
      // 1d1: lxor
      // 1d2: pop2
      // 1d3: pop
      // 1d4: ldc_w "<enc:1e31cf9b>"
      // 1d7: ldc2_w -7538187694458825067
      // 1da: lload 1
      // 1db: pop2
      // 1dc: pop2
      // 1dd: checkcast java/lang/String
      // 1e0: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 1e3: sipush 7637
      // 1e6: ldc2_w 5414775853545777330
      // 1e9: lload 1
      // 1ea: lxor
      // 1eb: pop2
      // 1ec: pop
      // 1ed: ldc_w "<enc:13ed9738>"
      // 1f0: ldc2_w -7542532945691842904
      // 1f3: lload 1
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: checkcast java/lang/String
      // 1f9: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 1fc: bipush 3
      // 1fd: bipush 3
      // 1fe: ixor
      // 1ff: bipush 1
      // 200: dup
      // 201: pop2
      // 202: ldc2_w -7534826933036354311
      // 205: lload 1
      // 206: pop2
      // 207: pop2
      // 208: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 20b: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 20e: putfield org/rusherhack/client/impl/Module_46A647.Ƞ Lorg/rusherhack/core/setting/BooleanSetting;
      // 211: new org/rusherhack/core/setting/BooleanSetting
      // 214: aload 6
      // 216: dup_x2
      // 217: dup
      // 218: pop2
      // 219: dup
      // 21a: sipush 31497
      // 21d: ldc2_w 7568356158182035058
      // 220: lload 1
      // 221: lxor
      // 222: pop2
      // 223: pop
      // 224: ldc_w "<enc:598de6bf>"
      // 227: ldc2_w -7538187694458825067
      // 22a: lload 1
      // 22b: pop2
      // 22c: pop2
      // 22d: checkcast java/lang/String
      // 230: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 233: bipush 3
      // 234: bipush 1
      // 235: ishr
      // 236: dup
      // 237: dup
      // 238: pop2
      // 239: ldc2_w -7534826933036354311
      // 23c: lload 1
      // 23d: pop2
      // 23e: pop2
      // 23f: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 242: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 245: putfield org/rusherhack/client/impl/Module_46A647.ո Lorg/rusherhack/core/setting/BooleanSetting;
      // 248: new org/rusherhack/core/setting/BooleanSetting
      // 24b: aload 6
      // 24d: dup
      // 24e: pop2
      // 24f: dup
      // 250: sipush 10893
      // 253: ldc2_w 965945712216989666
      // 256: lload 1
      // 257: lxor
      // 258: pop2
      // 259: pop
      // 25a: ldc_w "<enc:144658b1>"
      // 25d: ldc2_w -7542532945691842904
      // 260: lload 1
      // 261: pop2
      // 262: pop2
      // 263: checkcast java/lang/String
      // 266: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 269: bipush 3
      // 26a: bipush 5
      // 26b: iand
      // 26c: dup
      // 26d: dup
      // 26e: pop2
      // 26f: ldc2_w -7534826933036354311
      // 272: lload 1
      // 273: pop2
      // 274: pop2
      // 275: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 278: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/Boolean;)V
      // 27b: putfield org/rusherhack/client/impl/Module_46A647.Ƶ Lorg/rusherhack/core/setting/BooleanSetting;
      // 27e: new org/rusherhack/core/setting/BooleanSetting
      // 281: aload 6
      // 283: dup
      // 284: pop2
      // 285: dup
      // 286: sipush 17946
      // 289: ldc2_w 8516448476379231045
      // 28c: lload 1
      // 28d: lxor
      // 28e: pop2
      // 28f: pop
      // 290: ldc_w "<enc:49b00b5>"
      // 293: ldc2_w -7538187694458825067
      // 296: lload 1
      // 297: pop2
      // 298: pop2
      // 299: checkcast java/lang/String
      // 29c: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 29f: sipush 27324
      // 2a2: ldc2_w 5094423118074060746
      // 2a5: lload 1
      // 2a6: lxor
      // 2a7: pop2
      // 2a8: pop
      // 2a9: ldc_w "<enc:7b301349>"
      // 2ac: ldc2_w -7542532945691842904
      // 2af: lload 1
      // 2b0: pop2
      // 2b1: pop2
      // 2b2: checkcast java/lang/String
      // 2b5: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 2b8: bipush 5
      // 2b9: bipush 3
      // 2ba: ishr
      // 2bb: bipush 1
      // 2bc: dup
      // 2bd: pop2
      // 2be: ldc2_w -7534826933036354311
      // 2c1: lload 1
      // 2c2: pop2
      // 2c3: pop2
      // 2c4: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 2c7: invokespecial org/rusherhack/core/setting/BooleanSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
      // 2ca: putfield org/rusherhack/client/impl/Module_46A647.Ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 2cd: new org/rusherhack/core/setting/StringSetting
      // 2d0: aload 6
      // 2d2: dup
      // 2d3: pop2
      // 2d4: dup
      // 2d5: sipush 21121
      // 2d8: ldc2_w 584596787742418898
      // 2db: lload 1
      // 2dc: lxor
      // 2dd: pop2
      // 2de: pop
      // 2df: ldc_w "M'T"
      // 2e2: ldc2_w -7538187694458825067
      // 2e5: lload 1
      // 2e6: pop2
      // 2e7: pop2
      // 2e8: checkcast java/lang/String
      // 2eb: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 2ee: sipush 1911
      // 2f1: ldc2_w 1333879646536954407
      // 2f4: lload 1
      // 2f5: lxor
      // 2f6: pop2
      // 2f7: pop
      // 2f8: ldc_w "<enc:4dbeba8e>"
      // 2fb: ldc2_w -7542532945691842904
      // 2fe: lload 1
      // 2ff: pop2
      // 300: pop2
      // 301: checkcast java/lang/String
      // 304: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 307: sipush 6274
      // 30a: ldc2_w 7068811623546252752
      // 30d: lload 1
      // 30e: lxor
      // 30f: pop2
      // 310: pop
      // 311: ldc_w "<enc:6b1be058>"
      // 314: ldc2_w -7538187694458825067
      // 317: lload 1
      // 318: pop2
      // 319: pop2
      // 31a: checkcast java/lang/String
      // 31d: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 320: invokespecial org/rusherhack/core/setting/StringSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 323: putfield org/rusherhack/client/impl/Module_46A647.ź Lorg/rusherhack/core/setting/StringSetting;
      // 326: new org/rusherhack/core/setting/StringSetting
      // 329: aload 6
      // 32b: dup
      // 32c: pop2
      // 32d: dup
      // 32e: sipush 24280
      // 331: ldc2_w 3197461014018993071
      // 334: lload 1
      // 335: lxor
      // 336: pop2
      // 337: pop
      // 338: ldc_w "S:l0i"
      // 33b: ldc2_w -7542532945691842904
      // 33e: lload 1
      // 33f: pop2
      // 340: pop2
      // 341: checkcast java/lang/String
      // 344: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 347: sipush 30793
      // 34a: ldc2_w 4221277524825443593
      // 34d: lload 1
      // 34e: lxor
      // 34f: pop2
      // 350: pop
      // 351: ldc_w "<enc:37d9db26>"
      // 354: ldc2_w -7538187694458825067
      // 357: lload 1
      // 358: pop2
      // 359: pop2
      // 35a: checkcast java/lang/String
      // 35d: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 360: sipush 21979
      // 363: ldc2_w 4848408069110014115
      // 366: lload 1
      // 367: lxor
      // 368: pop2
      // 369: pop
      // 36a: ldc_w "4e6cd5f3"
      // 36d: ldc2_w -7542532945691842904
      // 370: lload 1
      // 371: pop2
      // 372: pop2
      // 373: checkcast java/lang/String
      // 376: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 379: invokespecial org/rusherhack/core/setting/StringSetting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
      // 37c: putfield org/rusherhack/client/impl/Module_46A647.B Lorg/rusherhack/core/setting/StringSetting;
      // 37f: new java/util/concurrent/atomic/AtomicBoolean
      // 382: aload 6
      // 384: dup
      // 385: pop2
      // 386: dup
      // 387: bipush 3
      // 388: bipush 3
      // 389: ixor
      // 38a: bipush 1
      // 38b: dup
      // 38c: pop2
      // 38d: invokespecial java/util/concurrent/atomic/AtomicBoolean.<init> (Z)V
      // 390: putfield org/rusherhack/client/impl/Module_46A647.Ƹ Ljava/util/concurrent/atomic/AtomicBoolean;
      // 393: bipush 1
      // 394: dup
      // 395: pop2
      // 396: ldc2_w -7538862588218854703
      // 399: lload 1
      // 39a: pop2
      // 39b: pop2
      // 39c: putfield org/rusherhack/client/impl/Module_46A647.Ʒ Z
      // 39f: ldc2_w -7539420318779194113
      // 3a2: lload 1
      // 3a3: pop2
      // 3a4: pop2
      // 3a5: getfield org/rusherhack/client/impl/Module_46A647.Ҍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3a8: bipush 2
      // 3a9: bipush 1
      // 3aa: dup
      // 3ab: pop2
      // 3ac: anewarray 88
      // 3af: bipush 1
      // 3b0: dup
      // 3b1: pop2
      // 3b2: dup
      // 3b3: bipush 3
      // 3b4: bipush 2
      // 3b5: ishr
      // 3b6: bipush 1
      // 3b7: dup
      // 3b8: pop2
      // 3b9: aload 6
      // 3bb: ldc2_w -7536396047226433147
      // 3be: lload 1
      // 3bf: pop2
      // 3c0: pop2
      // 3c1: getfield org/rusherhack/client/impl/Module_46A647.Α Lorg/rusherhack/core/setting/BooleanSetting;
      // 3c4: aastore
      // 3c5: dup
      // 3c6: bipush 3
      // 3c7: bipush 1
      // 3c8: ishr
      // 3c9: dup
      // 3ca: dup
      // 3cb: pop2
      // 3cc: aload 6
      // 3ce: ldc2_w -7542444096068701149
      // 3d1: lload 1
      // 3d2: pop2
      // 3d3: pop2
      // 3d4: getfield org/rusherhack/client/impl/Module_46A647.Ο Lorg/rusherhack/client/api/setting/ModeSetting;
      // 3d7: aastore
      // 3d8: ldc2_w -7538272317897505566
      // 3db: lload 1
      // 3dc: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 3e1: aload 6
      // 3e3: ldc2_w -7539100989716207471
      // 3e6: lload 1
      // 3e7: pop2
      // 3e8: pop2
      // 3e9: getfield org/rusherhack/client/impl/Module_46A647.Ƞ Lorg/rusherhack/core/setting/BooleanSetting;
      // 3ec: bipush 2
      // 3ed: bipush 1
      // 3ee: dup
      // 3ef: pop2
      // 3f0: anewarray 88
      // 3f3: bipush 1
      // 3f4: dup
      // 3f5: pop2
      // 3f6: dup
      // 3f7: bipush 5
      // 3f8: bipush 3
      // 3f9: ishr
      // 3fa: bipush 1
      // 3fb: dup
      // 3fc: pop2
      // 3fd: aload 6
      // 3ff: ldc2_w -7539793436159378368
      // 402: lload 1
      // 403: pop2
      // 404: pop2
      // 405: getfield org/rusherhack/client/impl/Module_46A647.ո Lorg/rusherhack/core/setting/BooleanSetting;
      // 408: aastore
      // 409: dup
      // 40a: bipush 4
      // 40b: bipush 5
      // 40c: ixor
      // 40d: dup
      // 40e: dup
      // 40f: pop2
      // 410: aload 6
      // 412: ldc2_w -7538363774251310656
      // 415: lload 1
      // 416: pop2
      // 417: pop2
      // 418: getfield org/rusherhack/client/impl/Module_46A647.Ƶ Lorg/rusherhack/core/setting/BooleanSetting;
      // 41b: aastore
      // 41c: ldc2_w -7538272317897505566
      // 41f: lload 1
      // 420: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 425: astore 3
      // 426: aload 6
      // 428: ldc2_w -7547067867995661517
      // 42b: lload 1
      // 42c: pop2
      // 42d: pop2
      // 42e: getfield org/rusherhack/client/impl/Module_46A647.Ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 431: bipush 2
      // 432: bipush 1
      // 433: dup
      // 434: pop2
      // 435: anewarray 88
      // 438: bipush 1
      // 439: dup
      // 43a: pop2
      // 43b: dup
      // 43c: bipush 3
      // 43d: bipush 3
      // 43e: ixor
      // 43f: bipush 1
      // 440: dup
      // 441: pop2
      // 442: aload 6
      // 444: ldc2_w -7546507446716082577
      // 447: lload 1
      // 448: pop2
      // 449: pop2
      // 44a: getfield org/rusherhack/client/impl/Module_46A647.ź Lorg/rusherhack/core/setting/StringSetting;
      // 44d: aastore
      // 44e: dup
      // 44f: bipush 5
      // 450: bipush 2
      // 451: ishr
      // 452: dup
      // 453: dup
      // 454: pop2
      // 455: aload 6
      // 457: ldc2_w -7538012434381272818
      // 45a: lload 1
      // 45b: pop2
      // 45c: pop2
      // 45d: getfield org/rusherhack/client/impl/Module_46A647.B Lorg/rusherhack/core/setting/StringSetting;
      // 460: aastore
      // 461: ldc2_w -7538272317897505566
      // 464: lload 1
      // 465: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 46a: aload 6
      // 46c: bipush 5
      // 46d: bipush 1
      // 46e: dup
      // 46f: pop2
      // 470: anewarray 88
      // 473: bipush 1
      // 474: dup
      // 475: pop2
      // 476: dup
      // 477: bipush 3
      // 478: bipush 2
      // 479: ishr
      // 47a: bipush 1
      // 47b: dup
      // 47c: pop2
      // 47d: aload 6
      // 47f: ldc2_w -7540453149800567027
      // 482: lload 1
      // 483: pop2
      // 484: pop2
      // 485: getfield org/rusherhack/client/impl/Module_46A647.Ƀ Lorg/rusherhack/client/api/setting/ModeSetting;
      // 488: aastore
      // 489: dup
      // 48a: bipush 5
      // 48b: bipush 2
      // 48c: ishr
      // 48d: dup
      // 48e: dup
      // 48f: pop2
      // 490: aload 6
      // 492: ldc2_w -7539420318779194113
      // 495: lload 1
      // 496: pop2
      // 497: pop2
      // 498: getfield org/rusherhack/client/impl/Module_46A647.Ҍ Lorg/rusherhack/core/setting/BooleanSetting;
      // 49b: aastore
      // 49c: dup
      // 49d: bipush 2
      // 49e: bipush 1
      // 49f: dup
      // 4a0: pop2
      // 4a1: aload 6
      // 4a3: ldc2_w -7539100989716207471
      // 4a6: lload 1
      // 4a7: pop2
      // 4a8: pop2
      // 4a9: getfield org/rusherhack/client/impl/Module_46A647.Ƞ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4ac: aastore
      // 4ad: dup
      // 4ae: bipush 3
      // 4af: bipush 1
      // 4b0: dup
      // 4b1: pop2
      // 4b2: aload 6
      // 4b4: ldc2_w -7539870232508310901
      // 4b7: lload 1
      // 4b8: pop2
      // 4b9: pop2
      // 4ba: getfield org/rusherhack/client/impl/Module_46A647.ӄ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4bd: aastore
      // 4be: dup
      // 4bf: bipush 4
      // 4c0: bipush 1
      // 4c1: dup
      // 4c2: pop2
      // 4c3: aload 6
      // 4c5: ldc2_w -7547067867995661517
      // 4c8: lload 1
      // 4c9: pop2
      // 4ca: pop2
      // 4cb: getfield org/rusherhack/client/impl/Module_46A647.Ҋ Lorg/rusherhack/core/setting/BooleanSetting;
      // 4ce: aastore
      // 4cf: ldc2_w -7536621014793457141
      // 4d2: lload 1
      // 4d3: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d8: sipush 1295
      // 4db: ldc2_w 8762253464282722378
      // 4de: lload 1
      // 4df: lxor
      // 4e0: pop2
      // 4e1: pop
      // 4e2: ldc_w "<enc:4c882ccf>"
      // 4e5: ldc2_w -7538187694458825067
      // 4e8: lload 1
      // 4e9: pop2
      // 4ea: pop2
      // 4eb: checkcast java/lang/String
      // 4ee: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 4f1: ldc2_w -7543098555567465959
      // 4f4: lload 1
      // 4f5: pop2
      // 4f6: pop2
      // 4f7: checkcast java/lang/String
      // 4fa: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 4fd: ldc com/google/gson/JsonObject
      // 4ff: ldc2_w -7538933966941515555
      // 502: lload 1
      // 503: pop2
      // 504: pop2
      // 505: checkcast java/lang/Class
      // 508: invokestatic org/rusherhack/client/api/utils/WebUtils.ofJson (Ljava/lang/Class;)Ljava/net/http/HttpResponse$BodyHandler;
      // 50b: ldc2_w -7538497371619905854
      // 50e: lload 1
      // 50f: pop2
      // 510: pop2
      // 511: checkcast java/net/http/HttpResponse$BodyHandler
      // 514: checkcast java/net/URI
      // 517: invokestatic org/rusherhack/client/api/utils/WebUtils.sendGetRequest (Ljava/net/URI;Ljava/net/http/HttpResponse$BodyHandler;)Ljava/net/http/HttpResponse;
      // 51a: ldc2_w -7541273385718613368
      // 51d: lload 1
      // 51e: pop2
      // 51f: pop2
      // 520: invokeinterface java/net/http/HttpResponse.body ()Ljava/lang/Object; 1
      // 525: checkcast com/google/gson/JsonObject
      // 528: dup
      // 529: astore 4
      // 52b: ldc2_w -7536440326602440201
      // 52e: lload 1
      // 52f: pop2
      // 530: pop2
      // 531: invokevirtual com/google/gson/JsonObject.entrySet ()Ljava/util/Set;
      // 534: ldc2_w -7541470557143102004
      // 537: lload 1
      // 538: pop2
      // 539: pop2
      // 53a: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 53f: astore 5
      // 541: aload 5
      // 543: ldc2_w -7541508282887537563
      // 546: lload 1
      // 547: pop2
      // 548: pop2
      // 549: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 54e: ifeq 644
      // 551: aload 5
      // 553: ldc2_w -7536326938444909357
      // 556: lload 1
      // 557: pop2
      // 558: pop2
      // 559: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 55e: checkcast java/util/Map$Entry
      // 561: astore 0
      // 562: new org/rusherhack/core/locale/Language
      // 565: dup
      // 566: aload 0
      // 567: ldc2_w -7540769782980666587
      // 56a: lload 1
      // 56b: pop2
      // 56c: pop2
      // 56d: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 572: checkcast java/lang/String
      // 575: aload 0
      // 576: ldc2_w -7536149136725177859
      // 579: lload 1
      // 57a: pop2
      // 57b: pop2
      // 57c: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 581: checkcast com/google/gson/JsonElement
      // 584: ldc2_w -7540928579717321162
      // 587: lload 1
      // 588: pop2
      // 589: pop2
      // 58a: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 58d: invokespecial org/rusherhack/core/locale/Language.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 590: astore 0
      // 591: aload 6
      // 593: ldc2_w -7540453149800567027
      // 596: lload 1
      // 597: pop2
      // 598: pop2
      // 599: getfield org/rusherhack/client/impl/Module_46A647.Ƀ Lorg/rusherhack/client/api/setting/ModeSetting;
      // 59c: aload 3
      // 59d: ifnonnull 677
      // 5a0: aload 0
      // 5a1: aload 3
      // 5a2: ifnonnull 638
      // 5a5: goto 5b5
      // 5a8: ldc2_w -7543403825584343894
      // 5ab: lload 1
      // 5ac: pop2
      // 5ad: pop2
      // 5ae: checkcast java/lang/Throwable
      // 5b1: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 5b4: athrow
      // 5b5: ldc2_w -7542914131749546182
      // 5b8: lload 1
      // 5b9: pop2
      // 5ba: pop2
      // 5bb: invokevirtual org/rusherhack/core/setting/OptionSetting.addOption (Ljava/lang/Object;)Lorg/rusherhack/core/setting/OptionSetting;
      // 5be: aload 6
      // 5c0: ldc2_w -7542444096068701149
      // 5c3: lload 1
      // 5c4: pop2
      // 5c5: pop2
      // 5c6: getfield org/rusherhack/client/impl/Module_46A647.Ο Lorg/rusherhack/client/api/setting/ModeSetting;
      // 5c9: aload 0
      // 5ca: dup_x2
      // 5cb: ldc2_w -7542914131749546182
      // 5ce: lload 1
      // 5cf: pop2
      // 5d0: pop2
      // 5d1: invokevirtual org/rusherhack/core/setting/OptionSetting.addOption (Ljava/lang/Object;)Lorg/rusherhack/core/setting/OptionSetting;
      // 5d4: pop2
      // 5d5: ldc2_w -7541869434335024947
      // 5d8: lload 1
      // 5d9: pop2
      // 5da: pop2
      // 5db: invokevirtual org/rusherhack/core/locale/Language.getLocale ()Ljava/util/Locale;
      // 5de: ldc2_w -7536655675724076499
      // 5e1: lload 1
      // 5e2: pop2
      // 5e3: pop2
      // 5e4: invokevirtual java/util/Locale.getLanguage ()Ljava/lang/String;
      // 5e7: ldc2_w -7536119226765464575
      // 5ea: lload 1
      // 5eb: pop2
      // 5ec: pop2
      // 5ed: invokestatic java/util/Locale.getDefault ()Ljava/util/Locale;
      // 5f0: ldc2_w -7536655675724076499
      // 5f3: lload 1
      // 5f4: pop2
      // 5f5: pop2
      // 5f6: invokevirtual java/util/Locale.getLanguage ()Ljava/lang/String;
      // 5f9: ldc2_w -7540837202602546660
      // 5fc: lload 1
      // 5fd: pop2
      // 5fe: pop2
      // 5ff: checkcast java/lang/String
      // 602: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 605: ifeq 541
      // 608: goto 618
      // 60b: ldc2_w -7543403825584343894
      // 60e: lload 1
      // 60f: pop2
      // 610: pop2
      // 611: checkcast java/lang/Throwable
      // 614: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 617: athrow
      // 618: aload 6
      // 61a: dup
      // 61b: ldc2_w -7540453149800567027
      // 61e: lload 1
      // 61f: pop2
      // 620: pop2
      // 621: getfield org/rusherhack/client/impl/Module_46A647.Ƀ Lorg/rusherhack/client/api/setting/ModeSetting;
      // 624: aload 0
      // 625: ldc2_w -7541975932060014943
      // 628: lload 1
      // 629: pop2
      // 62a: pop2
      // 62b: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 62e: ldc2_w -7542444096068701149
      // 631: lload 1
      // 632: pop2
      // 633: pop2
      // 634: getfield org/rusherhack/client/impl/Module_46A647.Ο Lorg/rusherhack/client/api/setting/ModeSetting;
      // 637: aload 0
      // 638: ldc2_w -7541975932060014943
      // 63b: lload 1
      // 63c: pop2
      // 63d: pop2
      // 63e: invokevirtual org/rusherhack/core/setting/Setting.setValue (Ljava/lang/Object;)V
      // 641: goto 541
      // 644: aload 6
      // 646: ldc2_w -7540453149800567027
      // 649: lload 1
      // 64a: pop2
      // 64b: pop2
      // 64c: getfield org/rusherhack/client/impl/Module_46A647.Ƀ Lorg/rusherhack/client/api/setting/ModeSetting;
      // 64f: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/core/locale/Language.getDisplayName ()Ljava/lang/String;, (Lorg/rusherhack/core/locale/Language;)Ljava/lang/String; ]
      // 654: ldc2_w -7546685567758011526
      // 657: lload 1
      // 658: pop2
      // 659: pop2
      // 65a: checkcast java/util/function/Function
      // 65d: invokestatic java/util/Comparator.comparing (Ljava/util/function/Function;)Ljava/util/Comparator;
      // 660: ldc2_w -7541364464491481271
      // 663: lload 1
      // 664: pop2
      // 665: pop2
      // 666: checkcast java/util/Comparator
      // 669: invokevirtual org/rusherhack/core/setting/OptionSetting.sort (Ljava/util/Comparator;)V
      // 66c: aload 6
      // 66e: ldc2_w -7542444096068701149
      // 671: lload 1
      // 672: pop2
      // 673: pop2
      // 674: getfield org/rusherhack/client/impl/Module_46A647.Ο Lorg/rusherhack/client/api/setting/ModeSetting;
      // 677: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/core/locale/Language.getDisplayName ()Ljava/lang/String;, (Lorg/rusherhack/core/locale/Language;)Ljava/lang/String; ]
      // 67c: ldc2_w -7546685567758011526
      // 67f: lload 1
      // 680: pop2
      // 681: pop2
      // 682: checkcast java/util/function/Function
      // 685: invokestatic java/util/Comparator.comparing (Ljava/util/function/Function;)Ljava/util/Comparator;
      // 688: ldc2_w -7541364464491481271
      // 68b: lload 1
      // 68c: pop2
      // 68d: pop2
      // 68e: checkcast java/util/Comparator
      // 691: invokevirtual org/rusherhack/core/setting/OptionSetting.sort (Ljava/util/Comparator;)V
      // 694: return
      // 695: astore 4
      // 697: aload 6
      // 699: ldc2_w -7538738293438843210
      // 69c: lload 1
      // 69d: pop2
      // 69e: pop2
      // 69f: invokevirtual org/rusherhack/client/api/feature/module/Module.getLogger ()Lorg/rusherhack/core/logging/ILogger;
      // 6a2: sipush 2797
      // 6a5: ldc2_w 3080963325407887291
      // 6a8: lload 1
      // 6a9: lxor
      // 6aa: pop2
      // 6ab: pop
      // 6ac: ldc_w "<enc:745a951a>"
      // 6af: ldc2_w -7542532945691842904
      // 6b2: lload 1
      // 6b3: pop2
      // 6b4: pop2
      // 6b5: checkcast java/lang/String
      // 6b8: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 6bb: bipush 3
      // 6bc: bipush 1
      // 6bd: ishr
      // 6be: dup
      // 6bf: dup
      // 6c0: pop2
      // 6c1: anewarray 65
      // 6c4: bipush 1
      // 6c5: dup
      // 6c6: pop2
      // 6c7: dup
      // 6c8: bipush 3
      // 6c9: bipush 3
      // 6ca: ixor
      // 6cb: bipush 1
      // 6cc: dup
      // 6cd: pop2
      // 6ce: aload 4
      // 6d0: aastore
      // 6d1: ldc2_w -7541667746272101972
      // 6d4: lload 1
      // 6d5: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6da: return
   }

   private C_A0B64D ŵ(String param1, Language param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/Module_46A647.a J
      // 003: ldc2_w 115915828414427
      // 006: lxor
      // 007: lstore 3
      // 008: aload 0
      // 009: aload 2
      // 00a: astore 0
      // 00b: astore 2
      // 00c: new java/lang/String
      // 00f: dup
      // 010: ldc2_w -2571963709319165324
      // 013: lload 3
      // 014: pop2
      // 015: pop2
      // 016: invokestatic org/rusherhack/client/C_29F126.Á ()Ljava/io/File;
      // 019: ldc2_w -2573446564386137084
      // 01c: lload 3
      // 01d: pop2
      // 01e: pop2
      // 01f: invokevirtual java/io/File.toPath ()Ljava/nio/file/Path;
      // 022: ldc2_w -2560515677389526919
      // 025: lload 3
      // 026: pop2
      // 027: pop2
      // 028: checkcast java/nio/file/Path
      // 02b: invokestatic java/nio/file/Files.readAllBytes (Ljava/nio/file/Path;)[B
      // 02e: invokespecial java/lang/String.<init> ([B)V
      // 031: astore 6
      // 033: new java/lang/String
      // 036: dup
      // 037: ldc2_w -2558556215204633234
      // 03a: lload 3
      // 03b: pop2
      // 03c: pop2
      // 03d: invokestatic org/rusherhack/client/C_29F126.Ȕ ()Ljava/io/File;
      // 040: ldc2_w -2573446564386137084
      // 043: lload 3
      // 044: pop2
      // 045: pop2
      // 046: invokevirtual java/io/File.toPath ()Ljava/nio/file/Path;
      // 049: ldc2_w -2560515677389526919
      // 04c: lload 3
      // 04d: pop2
      // 04e: pop2
      // 04f: checkcast java/nio/file/Path
      // 052: invokestatic java/nio/file/Files.readAllBytes (Ljava/nio/file/Path;)[B
      // 055: invokespecial java/lang/String.<init> ([B)V
      // 058: astore 7
      // 05a: aload 6
      // 05c: aload 7
      // 05e: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001:\u0001" ]
      // 063: astore 6
      // 065: ldc2_w -2559805915087110826
      // 068: lload 3
      // 069: pop2
      // 06a: pop2
      // 06b: invokestatic org/rusherhack/client/impl/Module_A8CD24.i ()Ljava/lang/String;
      // 06e: ldc2_w -2571848840592047854
      // 071: lload 3
      // 072: pop2
      // 073: pop2
      // 074: invokestatic java/util/Base64.getEncoder ()Ljava/util/Base64$Encoder;
      // 077: aload 6
      // 079: ldc2_w -2561499953973601604
      // 07c: lload 3
      // 07d: pop2
      // 07e: pop2
      // 07f: invokevirtual java/lang/String.getBytes ()[B
      // 082: ldc2_w -2571703957599190955
      // 085: lload 3
      // 086: invokedynamic Ñ (Ljava/lang/Object;Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/Module_46A647.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08b: astore 6
      // 08d: astore 5
      // 08f: sipush 21625
      // 092: ldc2_w 1732399872444983864
      // 095: lload 3
      // 096: lxor
      // 097: pop2
      // 098: pop
      // 099: ldc_w "<enc:1717302b>"
      // 09c: ldc2_w -2574169781347689039
      // 09f: lload 3
      // 0a0: pop2
      // 0a1: pop2
      // 0a2: checkcast java/lang/String
      // 0a5: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 0a8: ldc2_w -2560916685136211651
      // 0ab: lload 3
      // 0ac: pop2
      // 0ad: pop2
      // 0ae: checkcast java/lang/String
      // 0b1: invokestatic java/net/URI.create (Ljava/lang/String;)Ljava/net/URI;
      // 0b4: ldc2_w -2561797021743657628
      // 0b7: lload 3
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokestatic org/rusherhack/client/api/utils/WebUtils$FormBuilder.create ()Lorg/rusherhack/client/api/utils/WebUtils$FormBuilder;
      // 0bd: sipush 698
      // 0c0: ldc2_w 152177689609780418
      // 0c3: lload 3
      // 0c4: lxor
      // 0c5: pop2
      // 0c6: pop
      // 0c7: ldc_w "t:r'd0X!b-s"
      // 0ca: ldc2_w -2560359899788923508
      // 0cd: lload 3
      // 0ce: pop2
      // 0cf: pop2
      // 0d0: checkcast java/lang/String
      // 0d3: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 0d6: aload 1
      // 0d7: ldc2_w -2562395656150936495
      // 0da: lload 3
      // 0db: pop2
      // 0dc: pop2
      // 0dd: checkcast java/lang/String
      // 0e0: checkcast java/lang/String
      // 0e3: invokevirtual org/rusherhack/client/api/utils/WebUtils$FormBuilder.add (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/utils/WebUtils$FormBuilder;
      // 0e6: sipush 25066
      // 0e9: ldc2_w 2817920055608827808
      // 0ec: lload 3
      // 0ed: lxor
      // 0ee: pop2
      // 0ef: pop
      // 0f0: ldc_w "<enc:77a19366>"
      // 0f3: ldc2_w -2574169781347689039
      // 0f6: lload 3
      // 0f7: pop2
      // 0f8: pop2
      // 0f9: checkcast java/lang/String
      // 0fc: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 0ff: aload 0
      // 100: ldc2_w -2560447070177807035
      // 103: lload 3
      // 104: pop2
      // 105: pop2
      // 106: invokevirtual org/rusherhack/core/locale/Language.getName ()Ljava/lang/String;
      // 109: ldc2_w -2562395656150936495
      // 10c: lload 3
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast java/lang/String
      // 112: checkcast java/lang/String
      // 115: invokevirtual org/rusherhack/client/api/utils/WebUtils$FormBuilder.add (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/utils/WebUtils$FormBuilder;
      // 118: ldc2_w -2566451943110773729
      // 11b: lload 3
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast org/rusherhack/client/api/utils/WebUtils$FormBuilder
      // 121: checkcast java/net/URI
      // 124: invokestatic org/rusherhack/client/api/utils/WebUtils.newFormPostRequest (Ljava/net/URI;Lorg/rusherhack/client/api/utils/WebUtils$FormBuilder;)Ljava/net/http/HttpRequest$Builder;
      // 127: sipush 22741
      // 12a: ldc2_w 7430359810066441860
      // 12d: lload 3
      // 12e: lxor
      // 12f: pop2
      // 130: pop
      // 131: ldc_w "F s=h'n/f!n:i"
      // 134: ldc2_w -2560359899788923508
      // 137: lload 3
      // 138: pop2
      // 139: pop2
      // 13a: checkcast java/lang/String
      // 13d: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 140: aload 6
      // 142: sipush 17185
      // 145: ldc2_w 4279202451828538724
      // 148: lload 3
      // 149: lxor
      // 14a: pop2
      // 14b: pop
      // 14c: ldc_w "Basic "
      // 14f: swap
      // 150: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 155: ldc2_w -2560858147732929569
      // 158: lload 3
      // 159: pop2
      // 15a: pop2
      // 15b: checkcast java/lang/String
      // 15e: checkcast java/lang/String
      // 161: invokeinterface java/net/http/HttpRequest$Builder.header (Ljava/lang/String;Ljava/lang/String;)Ljava/net/http/HttpRequest$Builder; 3
      // 166: ldc2_w -2562169069890820316
      // 169: lload 3
      // 16a: pop2
      // 16b: pop2
      // 16c: invokeinterface java/net/http/HttpRequest$Builder.build ()Ljava/net/http/HttpRequest; 1
      // 171: ldc2_w -2566916321160382098
      // 174: lload 3
      // 175: pop2
      // 176: pop2
      // 177: invokestatic java/net/http/HttpResponse$BodyHandlers.ofString ()Ljava/net/http/HttpResponse$BodyHandler;
      // 17a: ldc2_w -2560038266444746186
      // 17d: lload 3
      // 17e: pop2
      // 17f: pop2
      // 180: checkcast java/net/http/HttpResponse$BodyHandler
      // 183: checkcast java/net/http/HttpRequest
      // 186: invokestatic org/rusherhack/client/api/utils/WebUtils.sendRequest (Ljava/net/http/HttpRequest;Ljava/net/http/HttpResponse$BodyHandler;)Ljava/net/http/HttpResponse;
      // 189: dup
      // 18a: astore 0
      // 18b: ldc2_w -2573357137748603186
      // 18e: lload 3
      // 18f: pop2
      // 190: pop2
      // 191: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
      // 196: sipush 2207
      // 199: ldc2_w 5861921578164918094
      // 19c: lload 3
      // 19d: lxor
      // 19e: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_46A647.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a3: bipush 1
      // 1a4: dup
      // 1a5: pop2
      // 1a6: aload 5
      // 1a8: ifnonnull 21e
      // 1ab: if_icmpne 1ed
      // 1ae: goto 1be
      // 1b1: ldc2_w -2561353929366519922
      // 1b4: lload 3
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: checkcast java/lang/Throwable
      // 1ba: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1bd: athrow
      // 1be: new org/rusherhack/client/impl/C_A0B64D
      // 1c1: dup
      // 1c2: aload 1
      // 1c3: sipush 15410
      // 1c6: ldc2_w 4823869469652943465
      // 1c9: lload 3
      // 1ca: lxor
      // 1cb: pop2
      // 1cc: pop
      // 1cd: ldc_w "<enc:416bf563>"
      // 1d0: ldc2_w -2574169781347689039
      // 1d3: lload 3
      // 1d4: pop2
      // 1d5: pop2
      // 1d6: checkcast java/lang/String
      // 1d9: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 1dc: invokespecial org/rusherhack/client/impl/C_A0B64D.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 1df: areturn
      // 1e0: ldc2_w -2561353929366519922
      // 1e3: lload 3
      // 1e4: pop2
      // 1e5: pop2
      // 1e6: checkcast java/lang/Throwable
      // 1e9: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 1ec: athrow
      // 1ed: aload 0
      // 1ee: aload 5
      // 1f0: ifnonnull 2c2
      // 1f3: ldc2_w -2573357137748603186
      // 1f6: lload 3
      // 1f7: pop2
      // 1f8: pop2
      // 1f9: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
      // 1fe: sipush 9042
      // 201: ldc2_w 2159286630429015170
      // 204: lload 3
      // 205: lxor
      // 206: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_46A647.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20b: bipush 1
      // 20c: dup
      // 20d: pop2
      // 20e: goto 21e
      // 211: ldc2_w -2561353929366519922
      // 214: lload 3
      // 215: pop2
      // 216: pop2
      // 217: checkcast java/lang/Throwable
      // 21a: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 21d: athrow
      // 21e: if_icmpeq 299
      // 221: aload 0
      // 222: aload 5
      // 224: ifnonnull 2c2
      // 227: goto 237
      // 22a: ldc2_w -2561353929366519922
      // 22d: lload 3
      // 22e: pop2
      // 22f: pop2
      // 230: checkcast java/lang/Throwable
      // 233: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 236: athrow
      // 237: ldc2_w -2573357137748603186
      // 23a: lload 3
      // 23b: pop2
      // 23c: pop2
      // 23d: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
      // 242: sipush 18958
      // 245: ldc2_w 3379976349916091869
      // 248: lload 3
      // 249: lxor
      // 24a: invokedynamic b (IJ)I bsm=org/rusherhack/client/impl/Module_46A647.d (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 24f: bipush 1
      // 250: dup
      // 251: pop2
      // 252: if_icmpeq 299
      // 255: goto 265
      // 258: ldc2_w -2561353929366519922
      // 25b: lload 3
      // 25c: pop2
      // 25d: pop2
      // 25e: checkcast java/lang/Throwable
      // 261: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 264: athrow
      // 265: new java/lang/Exception
      // 268: dup
      // 269: aload 0
      // 26a: ldc2_w -2573357137748603186
      // 26d: lload 3
      // 26e: pop2
      // 26f: pop2
      // 270: invokeinterface java/net/http/HttpResponse.statusCode ()I 1
      // 275: sipush 3903
      // 278: ldc2_w 1438048128828518748
      // 27b: lload 3
      // 27c: lxor
      // 27d: pop2
      // 27e: pop
      // 27f: ldc_w "Unexpected response: "
      // 282: swap
      // 283: invokedynamic makeConcatWithConstants (Ljava/lang/String;I)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 288: invokespecial java/lang/Exception.<init> (Ljava/lang/String;)V
      // 28b: athrow
      // 28c: ldc2_w -2561353929366519922
      // 28f: lload 3
      // 290: pop2
      // 291: pop2
      // 292: checkcast java/lang/Throwable
      // 295: invokestatic org/rusherhack/client/impl/Module_46A647.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 298: athrow
      // 299: ldc2_w -2559403459739725988
      // 29c: lload 3
      // 29d: pop2
      // 29e: pop2
      // 29f: getstatic org/rusherhack/client/api/config/JsonConfiguration.GSON Lcom/google/gson/Gson;
      // 2a2: aload 0
      // 2a3: ldc2_w -2559082749309472340
      // 2a6: lload 3
      // 2a7: pop2
      // 2a8: pop2
      // 2a9: invokeinterface java/net/http/HttpResponse.body ()Ljava/lang/Object; 1
      // 2ae: checkcast java/lang/String
      // 2b1: ldc com/google/gson/JsonObject
      // 2b3: ldc2_w -2561947721981677431
      // 2b6: lload 3
      // 2b7: pop2
      // 2b8: pop2
      // 2b9: checkcast java/lang/Class
      // 2bc: checkcast java/lang/String
      // 2bf: invokevirtual com/google/gson/Gson.fromJson (Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;
      // 2c2: checkcast com/google/gson/JsonObject
      // 2c5: dup
      // 2c6: sipush 5013
      // 2c9: ldc2_w 3924651732602858945
      // 2cc: lload 3
      // 2cd: lxor
      // 2ce: pop2
      // 2cf: pop
      // 2d0: ldc_w "s4u2b!X!b-s"
      // 2d3: ldc2_w -2560359899788923508
      // 2d6: lload 3
      // 2d7: pop2
      // 2d8: pop2
      // 2d9: checkcast java/lang/String
      // 2dc: invokestatic org/rusherhack/client/impl/C_78E698.ġ (Ljava/lang/String;)Ljava/lang/String;
      // 2df: ldc2_w -2562522903600932908
      // 2e2: lload 3
      // 2e3: pop2
      // 2e4: pop2
      // 2e5: checkcast java/lang/String
      // 2e8: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 2eb: ldc2_w -2558764308969429742
      // 2ee: lload 3
      // 2ef: pop2
      // 2f0: pop2
      // 2f1: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 2f4: astore 1
      // 2f5: sipush 6272
      // 2f8: ldc2_w 3522202622450575091
      // 2fb: lload 3
      // 2fc: lxor
      // 2fd: pop2
      // 2fe: pop
      // 2ff: ldc_w "<enc:310d05c5>"
      // 302: ldc2_w -2574169781347689039
      // 305: lload 3
      // 306: pop2
      // 307: pop2
      // 308: checkcast java/lang/String
      // 30b: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 30e: ldc2_w -2562522903600932908
      // 311: lload 3
      // 312: pop2
      // 313: pop2
      // 314: checkcast java/lang/String
      // 317: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 31a: ldc2_w -2558764308969429742
      // 31d: lload 3
      // 31e: pop2
      // 31f: pop2
      // 320: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 323: astore 0
      // 324: new org/rusherhack/client/impl/C_A0B64D
      // 327: dup
      // 328: aload 1
      // 329: aload 0
      // 32a: invokespecial org/rusherhack/client/impl/C_A0B64D.<init> (Ljava/lang/String;Ljava/lang/String;)V
      // 32d: areturn
   }

   static {
      b();
      long var11 = a ^ 34888379503297L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[55];
      int var18 = 0;
      String var17 = "Û¢*`)\u001eÓW»\u0094ÉI\u0007\"ü´Ì¤\u009bÏx\u008d!ç·¹\"ÎA\u0089Ò\u0092fï\rì\u0015±t»Åû)mÙ\fD\u000fó¦^[Ñ½\u0014³ú\u0080L±O\u000bµ-Î1~[\u0083u¨{ ~»\u0096\u0085×{¤a²IofB\u008dü³l\u009d¾\u0095ìÇM\u009a¶äg\u001d\u009eáô\u0003H3\u009e$`âi\u0004±O¿\u001f\u008c\u009299Á1]3¥?ÃA@çý7øuU2VX\u0006æmÇ;l\u001cr\u0081½\u0093u_'Øw_d\u0011\r\u0090Nï(B\u009aDÞ\u008aé\u0010\u009c³ã\u0091FBÄÈ\u0010W*µ¿ôÊ{©`øØ\u0085\u0004\nÞm\u0018\u009f\u0010/ùªÐe\"óè¥¥s\u0091%\u001bæè\u0019\u0001\u008f¨Ì\u0002(ëÁ\u0016µ=²å¾\u0019N\u0091Ø\u0013kfÍ\u000eFö\u001dÑ\u0014oæï\u0017þwÈmx'\u0016½Þ@äsJ\r i\u0095ßîEô\fAâ\u0081\u0098ë\u000f\u0092\u0018\f\u0005}ZL»\u0084\u0099\u009bcþ±Õ\u0083)Eú\u0018\u0017¶Ü\f\u0002ÕL¦|÷\u0095ÜÒô\u008f?mgp\u0019Ä7\u0001Ì\u0010bèoxx\u000f\u008e«\u0087M\u001c,)I\u0015Ò \u0005\u009a\u001d\u0012æL\u0091\nëF\u0085\u0002à¦/ÔK@´^5\u0012\u007fÊFz/Dé³[A Ö\u0093\u0013\u0004Ïz\u0083\u0011Ðm\\\u0092\u007f)x\u0018½¼Ý§¦\u0085Yà\u008e7=\u0081\u0088zÍ\u0016\u0010ð\u0080µKsY[[ba\u0098\u001e>>\u0083¢ 8<Øî\u000b¶\u000eD\u001dÁ\u0010HÖ¥tcÌý\f\u0094&\u0090%Ð}»®ZÉ\u0096ò\u0002\u0010úLÁ\u0007xÅ/§\u0016ØÂ¯\u00171éC ¾Ú\u0093Å\u0010~Q³·\u0017 ë®õa\u0015\u009ccÒPû\u0005iª°C»Z\u001c]ÂB\u0010ºéÁ/xÆOÏA6un<dÂ|0´¶=bÙé§\u008d\u008aZ\u0019E³*]D¿{Þv°\u008e#\u0015]åùøú\u000eÖ±\u0095É\u001cÛçZÑóâéùømWÆtPÚ ïÍc\u0000\tÿ\u0082Ñ°Çü\u0090Bº\u009aÅç>¾\u0010m\u001aZ\u0081E\u000e®0\u0006Âj\u001c\u001bæ¤â¤Uh¯\u001c[nA#\u0001â&\u0000\u0096ÚUÎ\u009fAª7¾ÊÇ6v\u0080\r\u001f\u000bp<\u0018\u009e\u000bë4!ÍE<¥\u0018Õ^£m~ë\u001b\u0089¬\u000b¤ïü5l\u00ad\u000eÏ\u0092\u008c¬zÃJ8Ä4Å·ÏõTÙZ\tø\u0018y´GjD/\u0091^Ä×HÊx»O¯qÔ,\u0084\bÆÙBl\u0006Ígbn\u0094\u00968ÃHZd\u001d,\"¨&~¢\u0010´^!\u00adà\bÓA¼B¿f§iú\u0019\u0010ì Ä\\ÍÜ°g{\u0003\u0096O\u0089\u0011ç_0\u0001ÿ}<Søß¾¾\u008b :ëE\u0011»¼\u0089P\u0015\u0096¿»j\u0001¡\u008f·¿\u0097÷R8ïÿò%¯ì(ÁU:¡p²\u008288%\u009eáüÈ0»r\u0090Öû\u001edûµÓùDó\u0006\\ðµÝ¿Úè¹íC×Û\u000e\u0014L\u00857!ÿ<öP\u008e\rmwÁ©\u008b²&â\u0015®\u0091÷ °í\u0017Ëôà=¯b\u0000x`\u000e\u008eî\u0080Þ°L\u008eG\u001dB\u009d\u0019Ex\u0080P\\SF8¿{¨¹\u0007\nÂÊ^Æ¤«m\u0082\u0092\u001dè4w\u0004}\u009d*\u0018âh\u0094àôIãèRlLÁ¡v\u0099ëïíìËÐö\n:j\u0010\u0004So\u0089\b¹(£ÞËï®z°#\u001bä\n;¦÷HÈô\u009c\u000e$H±M\u0086\u009f\u0084PG¥Qîç\u0098{Û\u008eÙW\u001e\u001c \u0099²æavÚÂÄ¼±µ´E][\u008cã¦\u0082\u0015~ðÐ¾\u0015\t\u0080\u0083\u0003\u0080úÐ\u0010Æ\u0017Þ\u0011³ñëî\u000f\u0003¾«·7yµ8smÑK\u001fBívâ\f7?ãsÎZ\u0019\u0093ëÁöXZ¥ ×b»2.AÈ¬×ìÄ´0\u001a\u0014×FM\u008cÄ;\u0093\u0003\u008b,è8gi\u009eñHÌ,$ðt+\"²ðKAo¬\u0016K\u001bZ\u009bQ\u001eàáý\n¤?\u0093Ã0\u008cÿÊ\u008c\u0000Ë\u0089à[Ö¾\u0017×öS¹rÞ\b¢ÈÐEßj'Äq\u0087zïÏ-ÎjÞæê\u0013I]O\u0081\u0010NUä×\u000e5Ø\ngæ\u008eù\u000f\u001dU\u008c\u0018\u009b_\u001fì\u008f\rEü\u0017ï\u008e\u0004ÑJQ&ø\u009bHj\u0093ØÎb\u0010¤\riÚ\u008d7\r/Ûb(£Ä>\u0092¢8\u0083m\u0087¢gcÞ\u0082ß n\u009b÷\u0090²)¾«Â¬ËòÃ\u0091%G¹æha\u0082°\u0016\fi\u0080\u0095n\u0012\f²{â\u0017ÏÆý,Ñ\fs\u008fó+vW(\u0084NÄï%iþ\u007f\u0088\u008avÑ\u0013\u0089é\u0093\u009f\\\u0000²\u0014¤½®èÖïáÓÊÔ\u0006\u007fHÆÍßä=\u0002 O\u0019d\u0099V\u0098ü\u009c*í$/´röRÀÆ\u0090\u000e&Z&A\u008drRV\u0094Õ\u001fö(~ÐbÃb\nõ³{ÍúDµg*Ð\nª\u0097ÿ)9µ¼\u0006\u0086¼Ì®OÇ\u009c@srQe³m@0Î¶»ü%^õ\u0003ü)Ä\u0091Æ8\u0081µ\u0085\u009a¨\u0080]9Ì®2\u0096\u000fJ\u009aä\u00adG#Qæ`ï\u0011¶\u0002\u001f\u0005QÙ\u0093Ê[\u0083\u0010M÷ÖIQ¶:e|¬\u009cÕ\u000f^O\b\u0018mZL\u008fD\u0096duEG\u0004a\u0090ì>\u0018ô¼Ü\n\u0091íôî \u008aáä\u008f\\~Ôòk¢Á\u0011\u0002£þå×|2\u008a¨7¨ìxfR+z\u008fÖX G$Á\u009e\u001cExü:etìZÑÒ6Ký\u001a\u009bFº8úv\u0019Fÿ}Ð\\x\u0018:\u0011ôÿÂ\u009aB·¡r÷È¢¶\u00adµ\u0002Ë|\u0016E¸·¼\u0018e»O@ïÕS\u008f\u001dýM\u0092Vo8\u0092Î.\u0092b¢±\u0080&\u0010¥_\u0004_|«åh\u009e\u0092¢¡\u0084ôø\u001d\u0010$h\u0016:\u0085¦[Ý²UuªÏ..\u0005\u0010«Þo÷ÌÙ£G£ý]\u0096\u001eí\u001cKP`Ê\u0086ÑU·v\u008b\u0006y\u009c\nd\u0011«Zs?E\r\u001dhH3Ë-ÒÎ<\u0091CnQ\u0001\"»òT\u0090µvm<\u009aëÛ\u0004iùé\u008dßÃÏû\u0011ôG\u0002Ë£\u0088^úÃ\u0012kt\u009bI\fXtE°q½í\u001dºXm*`CÍ\u0000\u0000TÌÓAÇÈOÑîyæ¸\u0018k\u0088izÅ\u0093Ô9«m|\tË?\u001bÃjäl?\u009co¬æÍñûÆ$Kü\u0093\nVU`¸\u0016\u0091\u0007ô\"K·\u0093\u0089JÕ]2ûý×ÛÑígC\u0004#\u0096´O:gWÓÔ@y5 ×\u001dY>\u000e¬¸%[N\u008btO)\u0084t´/büG\\Ü\u0015÷\u008büó'\u0092jN×}%\u001cv\u0085¡\u009e\u0002\u0088xüb×£ÃZêÆd\u0015Ý\r5s¯ØË3(\u007fAA'\u009f«\u001atÂÍ¿»4Æ/Ä\u008e6d\u0089\\0,cÿ\u009eCÈiQ©£ãÎHÕ\u009e\u00834\u001c(ýì\f\u0090Ë-X{t8\u0001\rH¡º\u008b-\u0002B6h\u0089\u0002¼E\u0000±\u000b\u0083÷\u0098d\u0002¨éTYQÁ&";
      int var19 = "Û¢*`)\u001eÓW»\u0094ÉI\u0007\"ü´Ì¤\u009bÏx\u008d!ç·¹\"ÎA\u0089Ò\u0092fï\rì\u0015±t»Åû)mÙ\fD\u000fó¦^[Ñ½\u0014³ú\u0080L±O\u000bµ-Î1~[\u0083u¨{ ~»\u0096\u0085×{¤a²IofB\u008dü³l\u009d¾\u0095ìÇM\u009a¶äg\u001d\u009eáô\u0003H3\u009e$`âi\u0004±O¿\u001f\u008c\u009299Á1]3¥?ÃA@çý7øuU2VX\u0006æmÇ;l\u001cr\u0081½\u0093u_'Øw_d\u0011\r\u0090Nï(B\u009aDÞ\u008aé\u0010\u009c³ã\u0091FBÄÈ\u0010W*µ¿ôÊ{©`øØ\u0085\u0004\nÞm\u0018\u009f\u0010/ùªÐe\"óè¥¥s\u0091%\u001bæè\u0019\u0001\u008f¨Ì\u0002(ëÁ\u0016µ=²å¾\u0019N\u0091Ø\u0013kfÍ\u000eFö\u001dÑ\u0014oæï\u0017þwÈmx'\u0016½Þ@äsJ\r i\u0095ßîEô\fAâ\u0081\u0098ë\u000f\u0092\u0018\f\u0005}ZL»\u0084\u0099\u009bcþ±Õ\u0083)Eú\u0018\u0017¶Ü\f\u0002ÕL¦|÷\u0095ÜÒô\u008f?mgp\u0019Ä7\u0001Ì\u0010bèoxx\u000f\u008e«\u0087M\u001c,)I\u0015Ò \u0005\u009a\u001d\u0012æL\u0091\nëF\u0085\u0002à¦/ÔK@´^5\u0012\u007fÊFz/Dé³[A Ö\u0093\u0013\u0004Ïz\u0083\u0011Ðm\\\u0092\u007f)x\u0018½¼Ý§¦\u0085Yà\u008e7=\u0081\u0088zÍ\u0016\u0010ð\u0080µKsY[[ba\u0098\u001e>>\u0083¢ 8<Øî\u000b¶\u000eD\u001dÁ\u0010HÖ¥tcÌý\f\u0094&\u0090%Ð}»®ZÉ\u0096ò\u0002\u0010úLÁ\u0007xÅ/§\u0016ØÂ¯\u00171éC ¾Ú\u0093Å\u0010~Q³·\u0017 ë®õa\u0015\u009ccÒPû\u0005iª°C»Z\u001c]ÂB\u0010ºéÁ/xÆOÏA6un<dÂ|0´¶=bÙé§\u008d\u008aZ\u0019E³*]D¿{Þv°\u008e#\u0015]åùøú\u000eÖ±\u0095É\u001cÛçZÑóâéùømWÆtPÚ ïÍc\u0000\tÿ\u0082Ñ°Çü\u0090Bº\u009aÅç>¾\u0010m\u001aZ\u0081E\u000e®0\u0006Âj\u001c\u001bæ¤â¤Uh¯\u001c[nA#\u0001â&\u0000\u0096ÚUÎ\u009fAª7¾ÊÇ6v\u0080\r\u001f\u000bp<\u0018\u009e\u000bë4!ÍE<¥\u0018Õ^£m~ë\u001b\u0089¬\u000b¤ïü5l\u00ad\u000eÏ\u0092\u008c¬zÃJ8Ä4Å·ÏõTÙZ\tø\u0018y´GjD/\u0091^Ä×HÊx»O¯qÔ,\u0084\bÆÙBl\u0006Ígbn\u0094\u00968ÃHZd\u001d,\"¨&~¢\u0010´^!\u00adà\bÓA¼B¿f§iú\u0019\u0010ì Ä\\ÍÜ°g{\u0003\u0096O\u0089\u0011ç_0\u0001ÿ}<Søß¾¾\u008b :ëE\u0011»¼\u0089P\u0015\u0096¿»j\u0001¡\u008f·¿\u0097÷R8ïÿò%¯ì(ÁU:¡p²\u008288%\u009eáüÈ0»r\u0090Öû\u001edûµÓùDó\u0006\\ðµÝ¿Úè¹íC×Û\u000e\u0014L\u00857!ÿ<öP\u008e\rmwÁ©\u008b²&â\u0015®\u0091÷ °í\u0017Ëôà=¯b\u0000x`\u000e\u008eî\u0080Þ°L\u008eG\u001dB\u009d\u0019Ex\u0080P\\SF8¿{¨¹\u0007\nÂÊ^Æ¤«m\u0082\u0092\u001dè4w\u0004}\u009d*\u0018âh\u0094àôIãèRlLÁ¡v\u0099ëïíìËÐö\n:j\u0010\u0004So\u0089\b¹(£ÞËï®z°#\u001bä\n;¦÷HÈô\u009c\u000e$H±M\u0086\u009f\u0084PG¥Qîç\u0098{Û\u008eÙW\u001e\u001c \u0099²æavÚÂÄ¼±µ´E][\u008cã¦\u0082\u0015~ðÐ¾\u0015\t\u0080\u0083\u0003\u0080úÐ\u0010Æ\u0017Þ\u0011³ñëî\u000f\u0003¾«·7yµ8smÑK\u001fBívâ\f7?ãsÎZ\u0019\u0093ëÁöXZ¥ ×b»2.AÈ¬×ìÄ´0\u001a\u0014×FM\u008cÄ;\u0093\u0003\u008b,è8gi\u009eñHÌ,$ðt+\"²ðKAo¬\u0016K\u001bZ\u009bQ\u001eàáý\n¤?\u0093Ã0\u008cÿÊ\u008c\u0000Ë\u0089à[Ö¾\u0017×öS¹rÞ\b¢ÈÐEßj'Äq\u0087zïÏ-ÎjÞæê\u0013I]O\u0081\u0010NUä×\u000e5Ø\ngæ\u008eù\u000f\u001dU\u008c\u0018\u009b_\u001fì\u008f\rEü\u0017ï\u008e\u0004ÑJQ&ø\u009bHj\u0093ØÎb\u0010¤\riÚ\u008d7\r/Ûb(£Ä>\u0092¢8\u0083m\u0087¢gcÞ\u0082ß n\u009b÷\u0090²)¾«Â¬ËòÃ\u0091%G¹æha\u0082°\u0016\fi\u0080\u0095n\u0012\f²{â\u0017ÏÆý,Ñ\fs\u008fó+vW(\u0084NÄï%iþ\u007f\u0088\u008avÑ\u0013\u0089é\u0093\u009f\\\u0000²\u0014¤½®èÖïáÓÊÔ\u0006\u007fHÆÍßä=\u0002 O\u0019d\u0099V\u0098ü\u009c*í$/´röRÀÆ\u0090\u000e&Z&A\u008drRV\u0094Õ\u001fö(~ÐbÃb\nõ³{ÍúDµg*Ð\nª\u0097ÿ)9µ¼\u0006\u0086¼Ì®OÇ\u009c@srQe³m@0Î¶»ü%^õ\u0003ü)Ä\u0091Æ8\u0081µ\u0085\u009a¨\u0080]9Ì®2\u0096\u000fJ\u009aä\u00adG#Qæ`ï\u0011¶\u0002\u001f\u0005QÙ\u0093Ê[\u0083\u0010M÷ÖIQ¶:e|¬\u009cÕ\u000f^O\b\u0018mZL\u008fD\u0096duEG\u0004a\u0090ì>\u0018ô¼Ü\n\u0091íôî \u008aáä\u008f\\~Ôòk¢Á\u0011\u0002£þå×|2\u008a¨7¨ìxfR+z\u008fÖX G$Á\u009e\u001cExü:etìZÑÒ6Ký\u001a\u009bFº8úv\u0019Fÿ}Ð\\x\u0018:\u0011ôÿÂ\u009aB·¡r÷È¢¶\u00adµ\u0002Ë|\u0016E¸·¼\u0018e»O@ïÕS\u008f\u001dýM\u0092Vo8\u0092Î.\u0092b¢±\u0080&\u0010¥_\u0004_|«åh\u009e\u0092¢¡\u0084ôø\u001d\u0010$h\u0016:\u0085¦[Ý²UuªÏ..\u0005\u0010«Þo÷ÌÙ£G£ý]\u0096\u001eí\u001cKP`Ê\u0086ÑU·v\u008b\u0006y\u009c\nd\u0011«Zs?E\r\u001dhH3Ë-ÒÎ<\u0091CnQ\u0001\"»òT\u0090µvm<\u009aëÛ\u0004iùé\u008dßÃÏû\u0011ôG\u0002Ë£\u0088^úÃ\u0012kt\u009bI\fXtE°q½í\u001dºXm*`CÍ\u0000\u0000TÌÓAÇÈOÑîyæ¸\u0018k\u0088izÅ\u0093Ô9«m|\tË?\u001bÃjäl?\u009co¬æÍñûÆ$Kü\u0093\nVU`¸\u0016\u0091\u0007ô\"K·\u0093\u0089JÕ]2ûý×ÛÑígC\u0004#\u0096´O:gWÓÔ@y5 ×\u001dY>\u000e¬¸%[N\u008btO)\u0084t´/büG\\Ü\u0015÷\u008büó'\u0092jN×}%\u001cv\u0085¡\u009e\u0002\u0088xüb×£ÃZêÆd\u0015Ý\r5s¯ØË3(\u007fAA'\u009f«\u001atÂÍ¿»4Æ/Ä\u008e6d\u0089\\0,cÿ\u009eCÈiQ©£ãÎHÕ\u009e\u00834\u001c(ýì\f\u0090Ë-X{t8\u0001\rH¡º\u008b-\u0002B6h\u0089\u0002¼E\u0000±\u000b\u0083÷\u0098d\u0002¨éTYQÁ&"
         .length();
      char var16 = 'H';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var17.substring(++var24, var24 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     b = var20;
                     c = new String[55];
                     i = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "Á\u008aCèÄ\u0098\u0083p\rHj\u0089³\u001e)E";
                     int var5 = "Á\u008aCèÄ\u0098\u0083p\rHj\u0089³\u001e)E".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while (true) {
                           long var8 = var40;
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
                           long var45 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    f = var6;
                                    g = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Á«\u000e\u001f^ë\r¿·vct/\u008cpò";
                                 var5 = "Á«\u000e\u001f^ë\r¿·vct/\u008cpò".length();
                                 var2 = 0;
                           }

                           byte var34 = var2;
                           var2 += 8;
                           var7 = var4.substring(var34, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "§7\u000fæs\u0091\u000eÎT\u0092\u008c\u00054°\u0017Ó8:\u001d|÷¤\u008bI\u00125äÖ\u009e\u0087e\u00ad\u001d\u007fÍ°GgAK0\u007f^ce\u008b\u001f\\ôoúúZ»\u0015Â\u009f§]\u009c\u009a®À=(Z¥¤\u001e,\u0087øëÖ\u0096j²G2?\u0006Û(o{A)ó4Ì\u0004¿\u0089\u0093J\u0092>\u0098U\rÝrÖ> ";
                  var19 = "§7\u000fæs\u0091\u000eÎT\u0092\u008c\u00054°\u0017Ó8:\u001d|÷¤\u008bI\u00125äÖ\u009e\u0087e\u00ad\u001d\u007fÍ°GgAK0\u007f^ce\u008b\u001f\\ôoúúZ»\u0015Â\u009f§]\u009c\u009a®À=(Z¥¤\u001e,\u0087øëÖ\u0096j²G2?\u0006Û(o{A)ó4Ì\u0004¿\u0089\u0093J\u0092>\u0098U\rÝrÖ> "
                     .length();
                  var16 = '@';
                  var24 = -1;
            }

            var25 = var17.substring(++var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25091;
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
            throw new RuntimeException("org/rusherhack/client/impl/Module_46A647", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_46A647" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 17282;
      if (g[var3] == null) {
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
         long var5 = f[var3];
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
         Object[] var9 = (Object[])i.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/Module_46A647", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/Module_46A647" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int C(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (k[var4] != null) {
         return var4;
      } else {
         Object var5 = j[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 14;
               case 1 -> 31;
               case 2 -> 41;
               case 3 -> 27;
               case 4 -> 8;
               case 5 -> 21;
               case 6 -> 33;
               case 7 -> 43;
               case 8 -> 62;
               case 9 -> 63;
               case 10 -> 30;
               case 11 -> 12;
               case 12 -> 16;
               case 13 -> 51;
               case 14 -> 6;
               case 15 -> 9;
               case 16 -> 46;
               case 17 -> 29;
               case 18 -> 39;
               case 19 -> 18;
               case 20 -> 1;
               case 21 -> 61;
               case 22 -> 11;
               case 23 -> 36;
               case 24 -> 52;
               case 25 -> 53;
               case 26 -> 48;
               case 27 -> 47;
               case 28 -> 37;
               case 29 -> 19;
               case 30 -> 15;
               case 31 -> 25;
               case 32 -> 54;
               case 33 -> 40;
               case 34 -> 50;
               case 35 -> 5;
               case 36 -> 3;
               case 37 -> 7;
               case 38 -> 34;
               case 39 -> 10;
               case 40 -> 57;
               case 41 -> 45;
               case 42 -> 13;
               case 43 -> 38;
               case 44 -> 28;
               case 45 -> 0;
               case 46 -> 23;
               case 47 -> 56;
               case 48 -> 58;
               case 49 -> 42;
               case 50 -> 20;
               case 51 -> 22;
               case 52 -> 44;
               case 53 -> 59;
               case 54 -> 26;
               case 55 -> 2;
               case 56 -> 4;
               case 57 -> 49;
               case 58 -> 32;
               case 59 -> 55;
               case 60 -> 24;
               case 61 -> 60;
               case 62 -> 17;
               default -> 35;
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

            k[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void b() {
      j[0] = "U\u0000r<Rp^\u000fcs/hM\bj:";
      j[1] = "HYW!q5=y\\.`z@aO)i3(";
      j[2] = "V\tw\u001e5zJ\u0013uB/nZ\u0010>S(}\\U|_$nU\u001e>|&a^\u000eqW\"";
      j[3] = "\u0015k)i~d\tq+5dp\u0019r`$`x\u001fw:ie|\nu`ՙ";
      j[4] = "cE\"=]*}M8r\u00100gG!.\u0001:gPz=\u00070dM7r2+fI=?10fH1=\u001d";
      j[5] = "\u0001\u000b\"o,y\u001d\u0011 36m\r\u0012k\"2e\u000b\u00171o?|\u0007W6$*x\u0007\u0017\"o\u0013c\n\u001c\u0016$*x\u0007\u0017\"";
      j[6] = "b, \u0019kv~6\"Eqbn5iTvqhp4Rmwd0 \u0019Jfy*.Y~";
      j[7] = "p[B_S\u001c{TS\u00102\u0012p_WJ";
      j[8] = "*\n?Yy:!\u0005.\u0016\u0003>2\u0004>Y5:%";
      j[9] = boolean.class;
      k[9] = "java/lang/Boolean";
      j[10] = "g$p?Xn{>rcBzk=9rEimxdt^oa8p?htg:rpDHm\"cxD|";
      j[11] = "<Z)H3x<Z>\u0014?w&\u0011>\n?b!`lTj";
      j[12] = int.class;
      k[12] = "java/lang/Integer";
      j[13] = "Z,Oo4@Z,X38O@gX-8ZG\u0016\tto\u0018";
      j[14] = "lE\u000en \u0006lE\u00192,\tv\u000e\u0019,,\u001cq\u007fOrx_";
      j[15] = "O.<i9\u0015D!-&U\u0016J#/iy";
      j[16] = "\u0010\u0018Y\u001d+P\f\u0002[A1D\u001c\u0001\u0010P6W\u001aD[E<K\u000bDJJ)@Q/HV7Q<\u000bPP<I\u0013\u000b\\_<";
      j[17] = void.class;
      k[17] = "java/lang/Void";
      j[18] = "d\u001a8iw;x\u0000:5m/h\u0003q$i'n\u0006+iő";
      j[19] = "I\u001fO.q\u0018W\u0017Ua<\u0002M\u001dL=-\bM\n\u0017\n'\b@\u000bM ->F\fO&<\b";
      j[20] = "\u0002(H]{&\u001c R\u0012\u001d2\u001b!mY!";
      j[21] = "bD~9\fD~^|e\u0016Pn]7t\u0012XhXm9\u001fAd\u0018lc\u0017]~\u0018Z\u007f\u001fEXBp{\r";
      j[22] = "XfRSu]XfE\u000fyRB-E\u0011yGE\\\u0015L(";
      j[23] = "\t9^h\u001fm\t9I4\u0013b\u0013rI*\u0013w\u0014\u0003\u0019tK";
      j[24] = "\r-K-\u001aS\r-\\q\u0016\\\u0017f\\o\u0016I\u0010\u0017\f0O";
      j[25] = "t\f\nED`h\u0016\b\u0019^tx\u0015C\bZ|~\u0010\u0019E_xk\u0012Cɂ";
      j[26] = "@8:\u000490\\\"8X#$L!sI',J$)\u0004*5Fd8\\.+[9sI',J$)\u0004(-N>so= A>\u001eB*1l%0G*+K";
      j[27] = "\u000e\u000eyB\u0011\u0002\u0005\u0001h\rm\u001b\n\u0001nAS\u000b";
      j[28] = "b\u0017$;\"\"~\r&g86n\u000emv<>h\u000b7;9:}\tmũ";
      j[29] = "~\u0017R,\u007f\u000bb\rPpe\u001fr\u000e\u001baa\u0017t\u000bA,l\u000exKrnb\u001cp\tF";
      j[30] = "@c}\u0007+x\\y\u007f[1lLz4J5dJ\u007fn\u00070`_}4[<cKth\u0007ŀ";
      j[31] = "*@\u00035 }_`\b:12>n\u000315hJ";
      j[32] = "<=X%&8<=Oy*7&vOg*\"!\u0007\u001f9{";
      j[33] = "\r(s9W@\u00112qeMT\u00011:tI\\\u00074`9DE\u000btacLY\u0011t{uOP\u0001.g9uY\u0003#qehP\u0011)up@";
      j[34] = "X4%=\t!D.'a\u00135T-lp\u0017=R(6=\u001a$^h'e\u001e:C5lp\u0017=R(6=\u0018<V2lV\r1Y2\u0003w\u001f\u0017_'6";
      j[35] = "I>p2vlW6j};vM<s!*|M+(2,vN6e}\u0019mL2o0\n|E:t66zF";
      j[36] = "9\u0007FCjS%\u001dD\u001fpG5\u001e\u000f\u000ewT3[R\blR?\u001bFCKR$\u001cO\nKC\"\u0001H\u0003\u007f";
      j[37] = "\u0016f\u0003Q+\n\bn\u0019\u001eH\u001e\f#0^q\r\u0005";
      j[38] = "\tSM\u001f\fu jQ\u0005\u000e):~A\u0006E8=mGC\u0018>&kK\u0003\fu\u0001zV\u0019\u000255$";
      j[39] = "\"hQ7J0-}\t\u00036\u0017";
      j[40] = "kR@Mw2gZA\u0006>:{RCMZ.gSh\u000fu0mSY";
      j[41] = "\u001a\b\t4\u0000k\u0004\u0000\u0013{bq\u0013\b\u00130";
      j[42] = "I\u0007\"\u000e aE\u000f#EiiY\u0007!\u000e\r}E\u0006\u0000B-kI\u001c";
      j[43] = "a=\f<#/\u007f5\u0016s^?\u007f";
      j[44] = "r\u001f\u0004H\u0018wl\u0017\u001e\u0007\u007fv}\f\u0013]Yp";
      j[45] = "\u000f\bs\"~_\u0013\u0012q~dK\u0003\u0011:o`C\u0005\u0014`\"mZ\tTrim^\u0015\bq\"aE\u0004\u000fxi\"g\u000f\u001ea`i";
      j[46] = "ig\"O\u001fru} \u0013\u0005fe~k\u0002\u0002uc;)\u000e\n`o{\"O$Kir\"\u0004\u001f";
      j[47] = "*\u0018\\?#Q6\u0002^c9E&\u0001\u0015r=M \u0004O?0T,DNe8H6Dlt3q1\u0003Wb";
      j[48] = "2\u0000\u0006u\u0010P=\u0015^|JJ(O8`JN\n\u0004\u0003dQP+\u0004TVQZ!)\u0011zZR=\u0013";
      j[49] = "w\u0004F\u007f )x\u0011\u001evz3mKxjz7O\u0000Cna)n\u0000";
      j[50] = "GC=\u0006)snz!\u001c+/tn1\u001f`>s}7Z=8h{;\u001a)sOj&\u0000'3{4";
      j[51] = "8\u000bA+~\u000e3\u0004Pd\u0013\u000e3\u0019D";
      j[52] = "qd\fusCm~\u000e)iW}}E8nD{8\u0018>uBwx\fuNFj\u007f\u00045RSjb\u00025f";
      j[53] = "u\u0005a^&pk\r{\u0011Kjr\u0014vMiqp\u0016";
      j[54] = "@f( /m\\|*|5yL\u007fam1qJz; <hF:)k<lZf* 0wKa#ksU@p:b8[N`*i2jV";
      j[55] = "=`\u001de@\u0006!z\u001f9Z\u00121yT(]\u00017<\u0016$U\u0014;|\u001de{?=u";
      j[56] = "\u0018\u0010rA\u00195m0yN\bz\f>rE\f x";
      j[57] = "=\u000bQNG\u0015#\u0003K\u0001\u000f\u00159\tSF\u0006\u000ey,RA\n\u0014>\u0005I";
      j[58] = ">\u000eb_w&5\u0001s\u0010\n>&\u0006zY\u001b?=\u0003p[+";
      j[59] = "?B1iu'?B&5y(%\t&+y=\"xrs.";
      j[60] = ">\u000fI\u001fD\u0007>\u000f^CH\b$D^]H\u001d#5\u000b\u0002\u001d";
      j[61] = "Yt\rQU`Yt\u001a\rYoC?\u001a\u0013YzDNKJ\u0000:";
      j[62] = "<\u0018R}\r&<\u0018E!\u0001)&SE?\u0001<!\"\u0014fVw";
      j[63] = "%Mxk\u001cJ9Wz7\u0006^)T1&\u0002V/Qkk\u000fO#\u0011M0\u001dW/MW$\rT\u000boV";
      j[64] = "\u000b$4KZ\"\u0017>6\u0017@6\u0007=}\u0006D>\u00018'KI'\rx \u001c[#\u0001;},f8\u0010?5\fK6\u0010?<\u000be6\n74\u0000Z";
      j[65] = "=w|<\u0016]!m~`\fI1n5q\bA7ko<\rE\"i5ę";
      j[66] = "cQhIO@}Yr\u0006#TzU(\u001c";
      j[67] = "H\"nfP<V*t)<(Q&.3Z\fL wc\u001b;";
      j[68] = " 1Fd\u0006V<+D8\u001cB,(\u000f)\u0018J*-Ud\u0557";
      j[69] = " V*\u00172p%\u0019\u001a\u001fp|";
      j[70] = "]6iiy\u0012A,k5c\u0006Q/ $g\u000eW*zij\u0017[jm(e\u0001[# \rx\b\\\u0007a)m\u000eU1|&\u007f\u000e]*";
      j[71] = "`3Yntfl;X%=np3ZnTzl2";
      j[72] = "\u0007L";
      j[73] = "\u0010Ro\u0005d]\fHmY~I\u001cK&HzA\u001aN|\u0005wX\u0016\u000e}_\u007fD\f\u000e_Nt}\u000bIdX2n\u0010ReicA\u0013DmY";
      j[74] = "m\u001djX]\u001bb\b2Q\u0007\u0001wRTM\u0007\u0005U\u0019mL\u0016\u0006sX^L\u001a\u0019c\u0019n";
      j[75] = " R7,ub/Go%/x:\u001d\t9/|\u0018V08>\u007f>";
      j[76] = "4\u000fl4-Y7\u000143j[;@J4w_";
      j[77] = "'\u0010f0\u001b!(\u0005>9A;=_X%A?\u001f\u0014c!Z!>\u00144\u0013Z+49q?Q#(\u0003c";
      j[78] = "3>s8K\r00+?\f\u000f<qC0\t\u0006*";
      j[79] = "*%";
      j[80] = "b<";
      j[81] = "Ik\u0006tSxUq\u0004(IlErO9MdCw\u0015t@}O7\u0004,DcRjO9MdCw\u0015tBeGmO\u001fWhHm\"2@yk|\u0012)@jC";
      j[82] = "\u0000w+kM\u0001\u0006s##4;:n3yRJYvo}\u0005";
      j[83] = "L\u0011\u001db-\u0011\fF\u0019m\u0010\u0011\u001a\u0004f=|\n\u0011\u0016V>qZFx\r;,\t\u0018\u0001^<l\u000bw";
      j[84] = "\u001b\u0007\u001afaK\u001d\u0003\u0012.\u0018Ƌ!]\ndy\u0006Z\u001d]`v";
      j[85] = "\u000319[+\\\u000551\u0013RƑ9o{^8\\\u0003iz\u001b+";
      j[86] = "LyGhHh\u000fbH/y>\u001crbm\u0013\f\u001dbEq\u001f8\u000b\u001eK(\u0001n\u000b`PsD&pu\u0001,\u001a8\t&\u0006l\u0018W";
      j[87] = "m|Qu VlqTt@ӊ\u000e6Lrp\u0013\u007feU{@\u0015vg\u0004%1Fon4";
      j[88] = "|,j}\u0013F=,,i-Do0\u0012vBDo6Vn@I==gz\u0011U=L";
      j[89] = "%h6\u000369uwbWF'{uhU\u0011p\"(49y9 \"|I)&tv";
      j[90] = "\\\bEk\t$\u001aL\u0005uwuJO6`5a@U8q\u0015wLO\u007fgKaU\u000f\u0005}\bwL3";
      j[91] = "\tY4Q1rO\u001b'\rUl\u001bB&'8k,I3\u00158l\n$0S/*\u0016@zX-+vT$\u0004)pKJ:\f1\u0017\u0007K \u0002/~\u001a\u0018-\rU";
      j[92] = "\u001fl2H[$K3/X#\"\u001230LJ.+=0\\NHK84GMxH5d\u0010#";
      j[93] = "*\u0000\u001e\u0014\u001a|lB\rH~~;?\u001bJ\u0018\u0019'\u0002\u0003@B}lM\u000fP~i;\u0011\u001cJCw%\u0019\u0004-";
      j[94] = "FLFtEw@HN<<Ƹ|\u0013SmZiL\u0010^=\r";
      j[95] = "YucErALbr\u0000K\nSq\f@9\u000f^i1\r/\u001a\u0000\rgDw\u0012Qt4C7\u0010>";
      j[96] = "[\u0004\u0006a\u0011i]\u0000\u000e)hŤa_\u0007sX%\u0010\f\u001ezh \u0003\u000f\u001ff\u0012v\u0001\u0017\u0018\u0018Q(\u000f\n\u001f`Rx\u001e\u001bF\u0018";
      j[97] = "\"dHoPl){\u000fgaÏIp\u000bnYdv \u0001}[";
      j[98] = "QUF\u000e$b\u0002LO>cn\u0001VQDyu\u0004-\u001dF\"i\u0017\u0013N\\)\"k\u0017UU(/\u001aDL\\\u0018";
      j[99] = "m/O8\u0014Nx8^}-\u0011g+ =_\u0000j3\u001dpI\u00154W";
      j[100] = "(T0m9\u0014xKd9I\nvIn;\u001e]/\u001b4Wv\u0014-\u001ez'&\u000byJ";
      j[101] = "b\u001b\u0000\u001c\u0001\u00144\u0019\u0018\u001b\u007f\u0003\"\u0004\u0003\u0018\u0004ng\u000b\u0014\u001c\u001bS*\u001d\u0001B\u007fP7\u0019\f\u0012OS:I[|";
      j[102] = "\u0010;A\u0015i>\u0004 HL\u0015(\u001b:hI|;=!FQr!\u001b _)$.\u001bw]N*v\u0007=#";
      j[103] = "P!!pm\u0000\u0004~<`\u0015\u0012S}:tR\u0002:'+ys\u0002\n$&)$lP!!pm\u0000\u0004~<`\u0015";
      j[104] = "\u000bP=Gu(^S-\u001b\"\u0010N]\u0015K5p2\u0003\"S,!KSr^\"w2";
      j[105] = "&uEH\u00044ulLxD?}h.B@.,1_\u0011Y'\u001c";
      j[106] = "V25/UZ\u0002h?-mTRvd6\u0001f\u000624lW1\u000eci`\u0013V\u0000;u*mX\u0007;zi\u0006\f]1xQ";
      j[107] = "bsyGfm\u007f tH\u001c\u007fouoPgOtp~-,|)fo\u0013\u007ff\"-\u0013";
      j[108] = "x\":#\u001bX+;3\u0013[N\u0006=.~]b+!<\u0013\u001dQ)jmbNH Z";
      j[109] = "4t]%1\u0000gmT\u0015i\u001chcJu\rAv6Li3\u0012l=\u0007\u0015";
      j[110] = "l@y$wl?Yp\u0014%z,]{hK'.S\"(:t7Z\u0012-p <G*m*m$]\u0012.3vf\u0004c}*\u007fV";
      j[111] = "Gd_\u0010Ni\u00143^\u0015\u001fX\u0010;]\u0014I\u000fDf\u000bN\u001dXGd_\u0010Ni\u00143^\u0015\u001f";
      j[112] = "Hu\u0002:#\u000b\u0003c\t4om\u001cz\f3s\u0000-{<(e\f\u0017sgm}\nA\u007fY+\"\u0015\u0015#gng\u0006A \u0016=~\u000fq";
      j[113] = "D,T<>9\u00175]\fc340VjaH@8_jlxC5\u000f=\u0002";
      j[114] = "{]u3NinBw;*lxF-mF^,\u0007q:*lvT5sQtiX.\n";
      j[115] = "`\u001a(\u00050\r3M)\u0000a<<I;\u0005<P\u000e\u001d\u007fTd\u0003Y\u001b7_aL)K(\u000b5<`\u001a(\u00050\r3M)\u0000a<";
      j[116] = "\u000bF\u001b\u000bZ\u0010\u0015\u0006\u0001\u0000 \u0012\u001f\n;\u0000D\u0000\u001fvY\u001b^\u001d\u0016K\u0014\rKCr";
      j[117] = "#W<49;:Kb7U:5MI0;<%Uy].3aXi37/?[\u0005";
      j[118] = "/\u00185,\u0005\fj\u000fzo\u00052y\u001cw\\]Yq\u001dfk;\u000b\u007f\u0014e-]@i\u001fka;";
      j[119] = "j;Mv\u0011\u00046kVp\u0011x\u009aQ\u0010'\r\u001doiE$\u001dA8Q";
      j[120] = ".\u0016UA+\u00004UCX\u0017\u00174VTBL\u0017.*S\u000e'\u001ccK\u0014S-DR";
      j[121] = "Pc(6\u000f\u001bVg ~vϲj=j3\u001c\u001bP;kv\u000f";
      j[122] = "HZC\u0000@~\u0005VD\u000b8cXM\u00021\u0004wK]\u001a\fIa^\u0003~";
      j[123] = "vuX4h\t\"/R6P\u0007r1\t-<5%rW{nb&s\u0006*;Su$\u0007/jbvuX4h\t\"/R6P";
      j[124] = "3M%p_\u0003=\u00159:!\u0001oX(&M3>\u001ft~\u0019d8\\#q\u001d\u0015kE*AH\\3Zp*\u001c\u00069XH";
      j[125] = "+\u001f?U9[2\u0003aVUZ=\u0005BU3Z-\u0010iQU\u000f(\u00126\u0000$\\1\u001b\u0006";
      j[126] = "NWO<+*\u000fW\t(\u0015=]X\u0012+i*Jl\u001e,i&VX\bPg\u007fH\u000e\b.|$\rFs;-{SX\nh*;Q7";
      j[127] = "s~^BGatoZ\u001bT\u0010%pC?Ak1tP\u0017,*2v\u000fF]y+\u007f?";
      j[128] = "@Rb\u00148w\r^e\u001f@lTN\u0019H0p=\u000b3E&b\r\b>\u0015q\f";
      j[129] = "\u0005\u0003/+%KB^%s\u0014K\u0004Se$hM\u0002>b*)\u001b\u0000E/&.\u0010x";
      j[130] = ">;_l\\Di9JcP<|dB`>\u0005?}QdO\u0007w8H'>W??[sG\u00048\u007fY\u001c";
      j[131] = "!\u0014>\fG,r\r7<\u00140g&$@\u0016&\u001bU7[K>%\u0013hD\u001fb\u001b";
      j[132] = "IfHBp\u0005\u001d<B@H\u000bM\"\u0019[$9\u0019fI\u0002rn\u0019`\u0016\\#_J7\u0017YrnIfHBp\u0005\u001d<B@H";
      j[133] = "&U\u0002P\u0013ToVGS_$qC\u001e\fa_x_yS[O/\u0005\b\u0000BF\u001fK\u0006\nN\u0018{\u0000I\u0006^$#K\u0007\tG\u0019n]\u0012W#";
      j[134] = "7\u001e\\Hw]6\u001bNF;7c^FA374\\W\u0016uFgE^&p\f3NC\u001e0V~VY&\"\u000f2GS_q\brE<";
      j[135] = "~# ?i\u0017}*!2b+,7}5zFGt~leD{wwmhOG";
      j[136] = "()\u0011\u0013H\u000bn5@\u0014\u0016y{:\u001c\u0011\u0014y((\u0016JGD)w\u001d\u0012\u0007y";
      j[137] = "+KP\\'$;\u000b\t\u001b_()H\n\u00063\u001a}\u0004S[_|-Y[\u001f8ruE\u0011a4uxW\u0005\u0018gr8Uj";
      j[138] = "$ap&o~gz\u007fa^:uzP7:<u\u00062, !|;\u007f:5\u007f\u0018m6b=.a>1\"?A";
      j[139] = "-,ex\u001dT{.}\u007fcAy2K\u007f\bGp#\u000fc\u0005\u0017}\"az\u0019I~N";
      j[140] = "x2\u000eih\u001c8bSbq$$aKkuH\u00160\n4(\u0015A6O`\"\u00180eVi\u0012Oy0Tdk\u001c~pV\u000b";
      j[141] = "2\u007f8-0\u0006(<.4\f\u0013#?Cet\u0017~\u007f26m\u001eN8xe|\u0002p~<%b|";
      j[142] = "g<u6\u001e_7yqz\u0000`7xq&\n\f^:q \\\\/ih)lYb|t9S\t'x8'l";
      j[143] = "\u0000\u0016>Z\u0017V\u0003\u001f?W\u001cjP\u0014b9B\u0012RH2H\u0011\u000b[x4A\u0013Z\u0005\tgX\u001aj\u0000\u0016>Z\u0017V\u0003\u001f?W\u001cj";
      j[144] = "r\tY,Ks$\u000bA+5f&\u0017u%PdKQK'\u00055:\u0002R.5";
      j[145] = "=&Rd*w~7\u0002*,\u0017~*\u000by\u001cs`\r\u0013i8l\u0004~\rd0&}.]i>p\u0004~\u0000ret:8_m1(\u0004";
      j[146] = "~6C\nYQr$G\u0013>ē\u001c~T\u0011\u000e\u0006m-M\u0018>\u0000d/\u001cFOS}&,";
      j[147] = "\u0019E:\u001b{`\u001fA2S\u0002·#\u0018{\u0010rj]T}]9";
      j[148] = "XV\b)\u0018O\u000fT\u001d&\u00147\b\u0002\u0003\u001e\u0002K\u0000\t\tYFE\u001f\u000e\u000bd\u000bS\nPo`BP\u0011\f\u00177@E\u001e\u0000o";
      j[149] = "AI\u007fR3\"\u0007U.UmP\u0018JzXn*x\u001dk_3l\tNrV\u0003j\u0000L#\br9\u0019E\u0013\rm<\u001e\u0017aKqm\u0019I\u0013";
      j[150] = "vl1\u001fn\u0015$q\"\u0016\rHub>\baz!!bT\rBg$c\u0017dR'}$o";
      j[151] = "n\u0017\u0001^e4=\u000e\bn\"=0\u000e\u0016nc=?_V\u001f0$6oS\u0004g<d\u0005\u001b\n3zT";
      j[152] = "e\u0002EFT-m\nBNd%n\u001fuL\u0002&n\u0019.\u001b\u001c!3__H\u0005(\u0003";
      j[153] = ";K\bc{eh\u001c\tf*Tg\u0018\u001bcw8UL_2,e\u0002LXjr:iH\u0001xse\u0002LYlp?3\u001f\u000emun\u0002";
      j[154] = "\u001d\f;Ze\rW\u00079[\u0005\u0002\u001dZ(\u001bhi]O*W9\u0018\u000eV#g\u007fR\u001d\n!\u00035Y\u001f\u000bA";
      j[155] = "Pd:M}o\u0004>0OEaT kT)S\u0003c5\u0002~\u0004\u0003$`\u0003yuP=i3,<\b\"3Xxf\u0002 \u000b";
      j[156] = "\u001349O]`P/6\bl0B/\u0019^\b\"BS{E\u0012?Kn6S\u0007a/";
      j[157] = "-$\u001b\u001cRA+ \u0013T+X\u0017x\u001a\u000e\u0011\u000fu5\u0019\u0005G1*=\t_\u0015Sg>\u0002\t+";
      j[158] = ".\u0006\u007f%\b\u0007nQ{*5\u0013x\u0013\u0004zY\u001cs\u00014yTL$o";
      j[159] = "mf\u0012;_\u000f-&K)P`;;T\u000f\\\u001c58I\"R\u001c51N\fR\u0006=9E3;Yd:S&I\f7o\u0012%;";
      j[160] = "T!'or\u0019\u00078._5\u0015\u0004\"0%/\u000e\u0001Y|'t\u0012\u0012g/=\u007fYni4e4\u0014P:.n\u007fhT!'or\u0019\u00078._";
      j[161] = "B*\u0004\u000fd\u000b\n4J\u001dbu4\u001d}0\u001cL\u0017=\u0003Fl\u0005\u0014x\u0000\n";
      j[162] = "_\u0003\u0012)\t'Y\u0007\u001aapɿe]P,\u001a'_[Qi\t";
      j[163] = ":l\"6B)k2f3%4= R5C$=8}1IOn0y:K\u007fm=)m%$h`z3\\wo x\\";
      j[164] = "\u00188Y\u0018{\u0011\u000b;^N\u0002U\t&G_LI\u000f9O[~O\u00133&\u001dzEE`WNcLuf^L2\u0012\u00045GE\u0002";
      j[165] = "kq|\n\u0019\u0003cy{\u0002)\u000b`lR\u0000R\u001fd\u007fzm\u0013\u001cf +\u001c@\u0005o\u0010";
      j[166] = "\u0011A\\4Vp\u0017ET|/҄+\u001f\u001e1Ep\u0011\u0019\u001ftV";
      j[167] = "\u0015S\u00026\t\u0017W\n\u001a9\rmg*+\tvT\u0015\n\u0001*\f\u0016L\u0012\u000e.";
      j[168] = "h\u0001zQC8{\u0002}\u0007:BH>^'uJR.B+\u007fNC)^nVxd\u0014u\u0015\u0005yn\u0004";
      j[169] = ">\u00045DW\u007f8\u0000=\f.տ\u0004ZwAD\u007f>\\v\u0004W";
      j[170] = "\f m\u001c\u007f\u0006Xzg\u001eG\b\bd<\u0005+:\\ l\\ym\\&3\u0002,\\\u000fq2\u0007}m";
      j[171] = "*\r'z)qs\t{iHjJS2ix7;\u0000+`H";
      j[172] = "%\b+*N\u0019&X:;\u0017aӼ9\u007f=EQ H,$L";
      j[173] = "\u0001mT7caA=\t<zY]>\u00115~5ooPj\"a8i\u0015>)eI:\f7\u00192\u0000o\u000e:`a\u0007/\fU";
      j[174] = "[\u001c\u00035F^\u001d^\u0010i\"@I\u0007\u0011VOBY\f\u0006p\"\u0002K\nB3\u001f\u0003\u0014\u0001\u001as\"KJ\r\u0001k\u001fUT\u0005\u0019\fSTN\u000b\u0007eN\u0007C\u0004}";
      j[175] = "\u007f0\u0010d\u001e(y4\u0018,gҔEnRa\r(\u007fhS$\u001e";
      j[176] = "K)\u0007V2g\u001b6S\u0002By\u00154Y\u0000\u0015.Lg\u0005l}gNcM\u001c-x\u001a7";
      j[177] = "Q'\f,\nF\u0001-\u001f.{\u0014M1\ni\u0007\u0014=>Zn\u001dGPb\\r\u0019yVd]w\u0014\u0000\u0005c\u001du{";
      j[178] = "=FeJ$un_lzcxnDr\u0001Ge{^\u000e@`o7\u0002\u007f\u0013yf\u0007\u0000b\u001a~j7\u0003oJ)\u0004";
      j[179] = "\u0014,Ia#^\u0012(A)ZĚ.wHsj\u0012_$QzZ\u0017L'Pf AN?W\u0018c\u001f@\"P``OQ3\t\u0018";
      j[180] = "`=b$I\u0000ne~n7\b<(TiM\u00067;\u000f/O\fah~|V\u0005Q";
      j[181] = "p4Jz\u0004_,dQ|\u0004#ɕ^\u0017+\u0018FufB(\b\u001a\"^";
      j[182] = "+y0-0*}{(*N?\u007fg\u0016,5(vr+\u000b'5\u007f\u001b`5%`.j3,,P";
      j[183] = "7R\u0015lG81V\u001d$>ȃ\r\u000fTgN2sCR*\u0005";
      j[184] = "P%{l\u001c\u000f\u0016a;rb^Fb\bg9MQ\u007f'sb\u000bSuq \u0013XJ|A";
      j[185] = "?z^>Gm*e\\6#c0p\u0002kt4n'Z\u0007\u001a0`d\u0005|\u001f4;y\u001c";
      j[186] = "l`^>vJ?yW\u000e'B+qQu\u000bT0\u007fOc\u0001R-u542Pf$Dg+YV&Yn,Uf%T>{;";
      j[187] = "Iv\"Df+W68O\u001c)]:\u001fKmF\f4\"Fx{A\"7\u0018\u001c";
      j[188] = "\n\u000f\u001c\r=\u0012\u0017\\\u0011\u0002G\u0011\u001c\f\u0007g{\t\u0005\u0000\u0012Z6\u001f\u0010^v";
      j[189] = "\u0016 _\r=kE!U\u001dM{\u001d9B\u0015,v\u0001_\u0002\u000e3p\u001ebO\u0018&.zaR\u001c+~Jb_L|\u0010";
      j[190] = "F}\u001ba|ZNu\u001ciLEIf\u000bkL\u0007Xw@:=TA~p8 ]Fr@;-\r\u0011\u001c\u0016g'Z\u0010{\u001eo R ";
      j[191] = "^\u001aX_1t\n@R]\tzZ^\tFeH\r\u001dW\u00103\u001f\bRS\u001byoXM\u0007O\tv\u000f\u0013\u0017\u0019b\"U\u0019\u0015!";
      j[192] = "#\u001aqx\u0011{6\u0005spuu,\u0010--\"\"rEtA\u001bi\"\r*yIt1\u0004";
      j[193] = "MA&T9\u0015\u001d^r\u0000I\u000b\u0013\\x\u0002\u001e\\J\u000f%nv\u0015H\u000bl\u001e&\n\u001c_";
      j[194] = "R\u0011 \nv\u0015\u0002T$Fh*\u0017J\u0007\u000b~K\rB\\M|A[\u0011-\u001eeHk";
      j[195] = "\u0012\u007f\u0002\u007f!wG,W>\"\u0005F5\u0014c4\u0005\u00117\u00054rtB.\f\u0004%=\u0017,\u0001}v:W.n";
      j[196] = "r;\n\u0007n3a8\rQ\u0017VR\u00071i@GX\u001a0qQ@D_\u0019Gv}o$JF|m";
      j[197] = "~PD!Ns8\u0012W}*plRt\u007fPsYJAdp{xPWcV\u0016{\u0016@%Jr1\u001dB$*/o\u001dYw\u0016,f\u001cT|*/oA\\(Xis\u0010[v*";
      j[198] = "`]s\u000f\u0003\u0016,[>Dy\u00071\u0019M\u001e\u0002\u00108\fp!\u0010\f!\b\u0001E\u0001\u0003lYp\u0016\u0018\n\\";
      j[199] = "nv\u000eJ)Zm&\u001f[p\"үGZ]\"\u0012k6\tD+";
      j[200] = "K\u000f{1-%\u000bO\"#\"J\tT!.%7\u0016RA!r0\u0014\u0001,}t,\u0010?*{u)\u001dFy|5+r";
      j[201] = "y_x9\u0014\u0003\u007f[pqmāCF`+\u000bH ^</\\";
      j[202] = "gPN*\u0002?gZ\u001fwl1kT;|\t;oN\u001c\u001bV&m\u0018Lj\u0005?d(";
      j[203] = "8I\u0018]}[=MC@d o\u0015D@rw:E\u0015\u0018\u001e\u0019?MK^&Yo\u0010@G";
      j[204] = "\u000e1#7Lk^7sg\u0011\u0014P?\u0016*[uQ>M&OxK6p8QpSQ";
      j[205] = "Gi\u001b&C\u000e_v\u0017=:\u0010Ov\u00159V\"\u001b4J`:OZaEbK\u001cChu";
      j[206] = "bN\u0005\u0013)F1W\f#tQ4[\u001ed{7bN\u0005\u0013)F1W\f#%ObL\u0012\u001dvUi\u0007n";
      j[207] = "F\u0011O\u001fg%DY\n\u0006$T\u0014NT\u000ev.\u001eO^v&o\r\u0011_Lb2CDWv&l\u0001@I\u0007$$DY\nv";
      j[208] = "\\Ly1P\u001aM\u0003r'oBT|w?W\u001e[\u001cb U\u0016";
      j[209] = "\"\u0010Z\u001b\u001bn$\u0014RSbҜ\u0018N\u0018\u001e\bn\"H\u0019[\u001b";
   }

   private static Class D(long var0, long var2) {
      Class var5 = null;
      int var4 = C(var0, var2);
      Object var6 = j[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(k[var4]);
            j[var4] = var5;
            return var5;
         }
      } catch (Exception var8) {
         throw new RuntimeException(var8.toString());
      }

      return (Class)var6;
   }

   private static Field o(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field p(Class var0, String var1, Class var2) {
      Field var3 = o(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = p(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field E(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = D(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = o(var12, var10, var11);
            if (var13 != null) {
               j[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = p(var14[var15], var10, var11);
                  if (var13 != null) {
                     j[var4] = var13;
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
               var12 = D(507446247623046L, 0L);
            }
         }
      }
   }

   private static Method o(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method p(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = o(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = p(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method F(long var0, long var2) {
      int var4 = C(var0, var2);
      Object var5 = j[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = k[var4];
         int var7 = var6.indexOf(8);
         Class var8 = D(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = D(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = o(var23, var10, var15, var13, var14);
            if (var26 != null) {
               j[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = D(507446247623046L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = p(var27[var18], var10, var15, var13, var14);
                  if (var19 != null) {
                     j[var4] = var19;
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
               var23 = D(507446247623046L, 0L);
            }
         }
      }
   }

   private static MethodHandle h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 233 && var8 != 164 && var8 != 218 && var8 != 'u') {
            var11 = F(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 209) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 230) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = E(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 233) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 164) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 218) {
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

   private static Object h(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = h(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("h".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/Module_46A647" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
