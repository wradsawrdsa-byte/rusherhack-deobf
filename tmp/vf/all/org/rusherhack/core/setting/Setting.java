package org.rusherhack.core.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.C_7B66BF;
import org.rusherhack.client.impl.C_86EDD6;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public abstract class Setting<T> implements IFeature, IHideable, JsonSerializable {
   public T defaultValue;
   public boolean shouldSerialize;
   public String displayName;
   public Setting<?> parent;
   public boolean hidden;
   public IFeature attachedFeature;
   public BooleanSupplier visibilityTest;
   public boolean shouldHaveCommand;
   public final List<Setting<?>> subSettings;
   public Consumer<T> consumer;
   public T value;
   public String description;
   public final String name;
   private static boolean Ǐ;
   private static final long d = C_D10D50.a(1671508469960309665L, 6361696257606964326L, MethodHandles.lookup().lookupClass()).a(226422395352926L);
   private static final String[] e;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final Object[] r = new Object[91];
   private static final String[] s = new String[91];

   public abstract T parseValue(String var1, boolean var2);

   public Consumer<T> getConsumer() {
      long var1 = d ^ 91274446347671L;
      long var10001 = -1748658698815597788L;
      return this.consumer;
   }

   public void reset(boolean var1) {
      long var2 = d ^ 117764114633443L;
      long var10003 = 2940820196946677212L;
      var10003 = 2944571897593482142L;
      this.setValue(this.defaultValue);
      if (var1) {
         long var10001 = 2945247764858088359L;
         var10001 = 2936677660104937274L;
         Iterator var6;
         Iterator var8 = var6 = this.subSettings.iterator();

         try {
            while (true) {
               var10001 = 2943329980587543666L;
               if (!var8.hasNext()) {
                  break;
               }

               var10001 = 2938183089620051280L;
               Setting var9 = (Setting)var6.next();
               int var14 = 5 >> 2;
               int var16 = 5 >> 2;
               long var10002 = 2937203549355404643L;
               var9.reset((boolean)var14);
               var8 = var6;
            }
         } catch (class_151 var4) {
            var10001 = 2936347153096801451L;
            throw b(var4);
         }
      }
   }

   public Setting(String var1, String var2, T var3) {
      long var4 = d ^ 61124586362569L;
      int var10009 = 3 & 4;
      super();
      long var10014 = -5984743932739029424L;
      this.displayName = "";
      long var10012 = -5987112533356975149L;
      this.description = "";
      boolean var10011 = true;
      long var10010 = -5987242304030517843L;
      this.hidden = (boolean)var10009;
      this.subSettings = new ArrayList<>();
      long var10007 = -5986043928775468639L;
      this.parent = null;
      long var10005 = -5986386761523423097L;
      this.attachedFeature = null;
      long var10003 = -5988133043036923782L;
      this.consumer = null;
      BooleanSupplier var10001 = () -> {
         int var10002x = 4 ^ 5;
         return (boolean)(4 ^ 5);
      };
      long var10002 = -5984509029787657863L;
      this.visibilityTest = var10001;
      int var16 = 3 >> 1;
      int var18 = 3 >> 1;
      int var20 = 3 >> 1;
      long var10013 = -5985235674250700935L;
      this.shouldSerialize = (boolean)var18;
      boolean var19 = true;
      long var17 = -5986641861172242880L;
      this.shouldHaveCommand = (boolean)var16;
      long var13 = -5984743932739029424L;
      this.displayName = var1;
      var10007 = -5987269022009684108L;
      String var10006 = var1.toLowerCase();
      long var10008 = -5988548245104586778L;
      String var11 = C_86EDD6.p("b");
      long var14 = -5984686626277886366L;
      String var12 = C_7B66BF.Ӿ("\b");
      long var15 = -5984599390818002363L;
      this.name = var10006.replace(var11, var12);
      var10005 = -5987112533356975149L;
      this.description = var2;
      long var10004 = -5988176789020309002L;
      this.defaultValue = (T)var3;
      var10002 = -5985860011389386836L;
      this.value = (T)var3;
   }

   public Setting<T> onChange(Runnable var1) {
      long var2 = d ^ 88457109111548L;
      Consumer var10001 = var1x -> {
         long var2x = d ^ 2717478446546L;
         long var10001x = 2302756599558476596L;
         var1.run();
      };
      long var10002 = 8701948545004636017L;
      return this.onChange(var10001);
   }

   public void setAttachedFeature(IFeature var1) {
      long var2 = d ^ 24264085531378L;
      long var10003 = -8009874640355154756L;
      this.attachedFeature = var1;
      long var10001 = -8011065036697402998L;
      List var10000 = this.getSubSettings();
      var10001 = -8011813784464394453L;
      Iterator var6;
      Iterator var7 = var6 = var10000.iterator();

      try {
         while (true) {
            var10001 = -8013678281588525981L;
            if (!var7.hasNext()) {
               return;
            }

            var10001 = -8009659661343630015L;
            Setting var8 = (Setting)var6.next();
            long var10002 = -8013034990005641872L;
            var8.setAttachedFeature(var1);
            var7 = var6;
         }
      } catch (class_151 var5) {
         var10001 = -8011484652141624134L;
         throw b(var5);
      }
   }

   @Override
   public boolean reset() {
      long var1 = d ^ 128824578124201L;
      int var10001 = 3 >> 1;
      int var10000 = 3 >> 1;
      long var10003 = -3204006425611758039L;
      this.reset((boolean)var10001);
      boolean var10002 = true;
      return (boolean)var10000;
   }

   public Setting<T> setShouldHaveCommand(boolean var1) {
      long var2 = d ^ 13720333899866L;
      long var10003 = -6739611420218271533L;
      this.shouldHaveCommand = var1;
      return this;
   }

   public void setValueObj(Object var1) {
      long var2 = d ^ 86746189329036L;
      long var10002 = -8596776354637353999L;
      this.setValue((T)var1);
   }

   private boolean ƽ(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/setting/Setting.d J
      // 003: ldc2_w 114958568127469
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -9091946251121380468
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -9094788837302115081
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual com/google/gson/JsonElement.isJsonArray ()Z
      // 021: iload 4
      // 023: ifeq 051
      // 026: ifne 04d
      // 029: goto 039
      // 02c: ldc2_w -9093326494356875867
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: bipush 2
      // 03a: bipush 5
      // 03b: iand
      // 03c: bipush 1
      // 03d: dup
      // 03e: pop2
      // 03f: ireturn
      // 040: ldc2_w -9093326494356875867
      // 043: lload 2
      // 044: pop2
      // 045: pop2
      // 046: checkcast net/minecraft/class_151
      // 049: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04c: athrow
      // 04d: bipush 0
      // 04e: bipush 1
      // 04f: dup
      // 050: pop2
      // 051: istore 7
      // 053: aload 0
      // 054: ldc2_w -9094068163019381377
      // 057: lload 2
      // 058: pop2
      // 059: pop2
      // 05a: invokevirtual com/google/gson/JsonElement.getAsJsonArray ()Lcom/google/gson/JsonArray;
      // 05d: ldc2_w -9090737370684303996
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 066: astore 0
      // 067: aload 0
      // 068: ldc2_w -9090853865447217796
      // 06b: lload 2
      // 06c: pop2
      // 06d: pop2
      // 06e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 073: ifeq 1da
      // 076: aload 0
      // 077: ldc2_w -9094871678764626850
      // 07a: lload 2
      // 07b: pop2
      // 07c: pop2
      // 07d: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 082: checkcast com/google/gson/JsonElement
      // 085: dup
      // 086: astore 6
      // 088: iload 4
      // 08a: ifeq 0d1
      // 08d: ldc2_w -9093847099776260367
      // 090: lload 2
      // 091: pop2
      // 092: pop2
      // 093: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 096: iload 4
      // 098: ifeq 1dc
      // 09b: goto 0ab
      // 09e: ldc2_w -9093326494356875867
      // 0a1: lload 2
      // 0a2: pop2
      // 0a3: pop2
      // 0a4: checkcast net/minecraft/class_151
      // 0a7: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0aa: athrow
      // 0ab: ifne 0cf
      // 0ae: goto 0be
      // 0b1: ldc2_w -9093326494356875867
      // 0b4: lload 2
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: checkcast net/minecraft/class_151
      // 0ba: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0bd: athrow
      // 0be: aload 0
      // 0bf: goto 068
      // 0c2: ldc2_w -9093326494356875867
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast net/minecraft/class_151
      // 0cb: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ce: athrow
      // 0cf: aload 6
      // 0d1: ldc2_w -9097129833671087340
      // 0d4: lload 2
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 0da: dup
      // 0db: astore 5
      // 0dd: sipush 22052
      // 0e0: ldc2_w 7438311187518659248
      // 0e3: lload 2
      // 0e4: lxor
      // 0e5: pop2
      // 0e6: pop
      // 0e7: ldc_w "$#''"
      // 0ea: ldc2_w -9097209658403413310
      // 0ed: lload 2
      // 0ee: pop2
      // 0ef: pop2
      // 0f0: checkcast java/lang/String
      // 0f3: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 0f6: iload 4
      // 0f8: ifeq 135
      // 0fb: ldc2_w -9092421744800353704
      // 0fe: lload 2
      // 0ff: pop2
      // 100: pop2
      // 101: checkcast java/lang/String
      // 104: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 107: ifeq 067
      // 10a: goto 11a
      // 10d: ldc2_w -9093326494356875867
      // 110: lload 2
      // 111: pop2
      // 112: pop2
      // 113: checkcast net/minecraft/class_151
      // 116: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 119: athrow
      // 11a: aload 5
      // 11c: sipush 21487
      // 11f: ldc2_w 4578414560229990266
      // 122: lload 2
      // 123: lxor
      // 124: pop2
      // 125: pop
      // 126: ldc_w ")6*2"
      // 129: ldc2_w -9091008278976996538
      // 12c: lload 2
      // 12d: pop2
      // 12e: pop2
      // 12f: checkcast java/lang/String
      // 132: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 135: ldc2_w -9091664799887075254
      // 138: lload 2
      // 139: pop2
      // 13a: pop2
      // 13b: checkcast java/lang/String
      // 13e: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 141: ldc2_w -9094464146993396765
      // 144: lload 2
      // 145: pop2
      // 146: pop2
      // 147: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 14a: astore 5
      // 14c: aload 1
      // 14d: ldc2_w -9092313917798710615
      // 150: lload 2
      // 151: pop2
      // 152: pop2
      // 153: getfield org/rusherhack/core/setting/Setting.subSettings Ljava/util/List;
      // 156: ldc2_w -9092997088190077388
      // 159: lload 2
      // 15a: pop2
      // 15b: pop2
      // 15c: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 161: astore 8
      // 163: aload 8
      // 165: ldc2_w -9090853865447217796
      // 168: lload 2
      // 169: pop2
      // 16a: pop2
      // 16b: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 170: ifeq 067
      // 173: aload 8
      // 175: ldc2_w -9094871678764626850
      // 178: lload 2
      // 179: pop2
      // 17a: pop2
      // 17b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 180: checkcast org/rusherhack/core/setting/Setting
      // 183: dup
      // 184: astore 9
      // 186: ldc2_w -9091736393164143853
      // 189: lload 2
      // 18a: pop2
      // 18b: pop2
      // 18c: invokevirtual org/rusherhack/core/setting/Setting.getName ()Ljava/lang/String;
      // 18f: aload 5
      // 191: ldc2_w -9095002093900164984
      // 194: lload 2
      // 195: pop2
      // 196: pop2
      // 197: checkcast java/lang/String
      // 19a: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 19d: ifeq 163
      // 1a0: aload 9
      // 1a2: aload 6
      // 1a4: ldc2_w -9093934958516355170
      // 1a7: lload 2
      // 1a8: pop2
      // 1a9: pop2
      // 1aa: checkcast com/google/gson/JsonElement
      // 1ad: invokevirtual org/rusherhack/core/setting/Setting.deserialize (Lcom/google/gson/JsonElement;)Z
      // 1b0: iload 4
      // 1b2: ifeq 19d
      // 1b5: iload 4
      // 1b7: ifeq 1d3
      // 1ba: ifeq 067
      // 1bd: goto 1cd
      // 1c0: ldc2_w -9093326494356875867
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: checkcast net/minecraft/class_151
      // 1c9: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1cc: athrow
      // 1cd: bipush 4
      // 1ce: bipush 5
      // 1cf: ixor
      // 1d0: dup
      // 1d1: dup
      // 1d2: pop2
      // 1d3: istore 7
      // 1d5: iload 4
      // 1d7: ifne 067
      // 1da: iload 7
      // 1dc: ireturn
   }

   public List<Setting<?>> getSubSettings() {
      long var1 = d ^ 16446760463283L;
      long var10001 = -3346180215703743753L;
      return this.subSettings;
   }

   @Override
   public String getDescription() {
      long var1 = d ^ 86939013852221L;
      long var10001 = -3017983107576917721L;
      return this.description;
   }

   public void setParent(Setting<?> var1) {
      long var2 = d ^ 120980702980124L;
      long var10002 = 1312822779244373876L;
      this.parent = var1;
   }

   public boolean deserialize(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/setting/Setting.d J
      // 003: ldc2_w 56473807861123
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w -3477710338312667678
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc2_w -3485097889015600993
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: invokevirtual com/google/gson/JsonElement.isJsonObject ()Z
      // 021: iload 4
      // 023: ifeq 07f
      // 026: ifeq 06b
      // 029: goto 039
      // 02c: ldc2_w -3485688897534846005
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: checkcast net/minecraft/class_151
      // 035: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 038: athrow
      // 039: aload 0
      // 03a: iload 4
      // 03c: ifeq 081
      // 03f: goto 04f
      // 042: ldc2_w -3485688897534846005
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: checkcast net/minecraft/class_151
      // 04b: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 04e: athrow
      // 04f: ldc2_w -3484475778038553872
      // 052: lload 2
      // 053: pop2
      // 054: pop2
      // 055: invokevirtual com/google/gson/JsonElement.isJsonNull ()Z
      // 058: ifeq 080
      // 05b: goto 06b
      // 05e: ldc2_w -3485688897534846005
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: checkcast net/minecraft/class_151
      // 067: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 06a: athrow
      // 06b: bipush 0
      // 06c: bipush 1
      // 06d: dup
      // 06e: pop2
      // 06f: goto 07f
      // 072: ldc2_w -3485688897534846005
      // 075: lload 2
      // 076: pop2
      // 077: pop2
      // 078: checkcast net/minecraft/class_151
      // 07b: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07e: athrow
      // 07f: ireturn
      // 080: aload 0
      // 081: ldc2_w -3481604340942019206
      // 084: lload 2
      // 085: pop2
      // 086: pop2
      // 087: invokevirtual com/google/gson/JsonElement.getAsJsonObject ()Lcom/google/gson/JsonObject;
      // 08a: dup
      // 08b: astore 0
      // 08c: sipush 17575
      // 08f: ldc2_w 5251305101275547216
      // 092: lload 2
      // 093: lxor
      // 094: pop2
      // 095: pop
      // 096: ldc_w "4+.?'"
      // 099: ldc2_w -3481735704252191572
      // 09c: lload 2
      // 09d: pop2
      // 09e: pop2
      // 09f: checkcast java/lang/String
      // 0a2: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 0a5: ldc2_w -3476953416901624778
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast java/lang/String
      // 0ae: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0b1: iload 4
      // 0b3: ifeq 13b
      // 0b6: ifeq 13a
      // 0b9: goto 0c9
      // 0bc: ldc2_w -3485688897534846005
      // 0bf: lload 2
      // 0c0: pop2
      // 0c1: pop2
      // 0c2: checkcast net/minecraft/class_151
      // 0c5: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0c8: athrow
      // 0c9: aload 1
      // 0ca: aload 0
      // 0cb: sipush 26206
      // 0ce: ldc2_w 5702611355785946286
      // 0d1: lload 2
      // 0d2: lxor
      // 0d3: pop2
      // 0d4: pop
      // 0d5: ldc_w "!&;22"
      // 0d8: ldc2_w -3478999978353060568
      // 0db: lload 2
      // 0dc: pop2
      // 0dd: pop2
      // 0de: checkcast java/lang/String
      // 0e1: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 0e4: ldc2_w -3477428887110904284
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast java/lang/String
      // 0ed: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0f0: ldc2_w -3478338432730323105
      // 0f3: lload 2
      // 0f4: pop2
      // 0f5: pop2
      // 0f6: checkcast com/google/gson/JsonElement
      // 0f9: invokevirtual org/rusherhack/core/setting/Setting.deserializeValue (Lcom/google/gson/JsonElement;)Z
      // 0fc: iload 4
      // 0fe: ifeq 13b
      // 101: goto 111
      // 104: ldc2_w -3485688897534846005
      // 107: lload 2
      // 108: pop2
      // 109: pop2
      // 10a: checkcast net/minecraft/class_151
      // 10d: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 110: athrow
      // 111: ifeq 13a
      // 114: goto 124
      // 117: ldc2_w -3485688897534846005
      // 11a: lload 2
      // 11b: pop2
      // 11c: pop2
      // 11d: checkcast net/minecraft/class_151
      // 120: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 123: athrow
      // 124: bipush 4
      // 125: bipush 5
      // 126: ixor
      // 127: dup
      // 128: dup
      // 129: pop2
      // 12a: goto 13e
      // 12d: ldc2_w -3485688897534846005
      // 130: lload 2
      // 131: pop2
      // 132: pop2
      // 133: checkcast net/minecraft/class_151
      // 136: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 139: athrow
      // 13a: bipush 0
      // 13b: bipush 1
      // 13c: dup
      // 13d: pop2
      // 13e: istore 5
      // 140: aload 0
      // 141: sipush 26670
      // 144: ldc2_w 1494195891261303515
      // 147: lload 2
      // 148: lxor
      // 149: pop2
      // 14a: pop
      // 14b: ldc_w "<enc:32def41f>"
      // 14e: ldc2_w -3481735704252191572
      // 151: lload 2
      // 152: pop2
      // 153: pop2
      // 154: checkcast java/lang/String
      // 157: invokestatic org/rusherhack/client/impl/C_86EDD6.p (Ljava/lang/String;)Ljava/lang/String;
      // 15a: ldc2_w -3476953416901624778
      // 15d: lload 2
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast java/lang/String
      // 163: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 166: iload 4
      // 168: ifeq 1e3
      // 16b: ifeq 1e1
      // 16e: goto 17e
      // 171: ldc2_w -3485688897534846005
      // 174: lload 2
      // 175: pop2
      // 176: pop2
      // 177: checkcast net/minecraft/class_151
      // 17a: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 17d: athrow
      // 17e: aload 1
      // 17f: aload 0
      // 180: sipush 29116
      // 183: ldc2_w 4985787807020348237
      // 186: lload 2
      // 187: lxor
      // 188: pop2
      // 189: pop
      // 18a: ldc_w "<enc:52521fc7>"
      // 18d: ldc2_w -3478999978353060568
      // 190: lload 2
      // 191: pop2
      // 192: pop2
      // 193: checkcast java/lang/String
      // 196: invokestatic org/rusherhack/client/impl/C_7B66BF.Ӿ (Ljava/lang/String;)Ljava/lang/String;
      // 199: ldc2_w -3477428887110904284
      // 19c: lload 2
      // 19d: pop2
      // 19e: pop2
      // 19f: checkcast java/lang/String
      // 1a2: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 1a5: ldc2_w -3484253683618297066
      // 1a8: lload 2
      // 1a9: pop2
      // 1aa: pop2
      // 1ab: checkcast com/google/gson/JsonElement
      // 1ae: invokevirtual org/rusherhack/core/setting/Setting.ƽ (Lcom/google/gson/JsonElement;)Z
      // 1b1: iload 4
      // 1b3: ifeq 1e3
      // 1b6: goto 1c6
      // 1b9: ldc2_w -3485688897534846005
      // 1bc: lload 2
      // 1bd: pop2
      // 1be: pop2
      // 1bf: checkcast net/minecraft/class_151
      // 1c2: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1c5: athrow
      // 1c6: ifeq 1e1
      // 1c9: goto 1d9
      // 1cc: ldc2_w -3485688897534846005
      // 1cf: lload 2
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: checkcast net/minecraft/class_151
      // 1d5: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1d8: athrow
      // 1d9: bipush 3
      // 1da: bipush 1
      // 1db: ishr
      // 1dc: dup
      // 1dd: dup
      // 1de: pop2
      // 1df: istore 5
      // 1e1: iload 5
      // 1e3: ireturn
   }

   private JsonElement Ǚ() {
      long var1 = d ^ 122859904622508L;
      long var10000 = -6515604484229294131L;
      boolean var8 = BooleanSetting.i();
      JsonArray var4 = new JsonArray();
      long var10002 = -6516537573548906776L;
      var10002 = -6517227203571105163L;
      Iterator var7 = this.subSettings.iterator();
      boolean var3 = var8;

      while (true) {
         long var10001 = -6514514433796144835L;
         boolean var9 = var7.hasNext();

         Setting var6;
         do {
            if (!var9) {
               return var4;
            }

            var10001 = -6518536781537974241L;
            Setting var10 = var6 = (Setting)var7.next();
            int var12 = 5 >> 3;
            boolean var10003 = true;
            var10002 = -6514822685455226315L;
            var9 = var10.shouldSerialize((boolean)var12);
         } while (!var3);

         if (var9) {
            var10002 = -6518873877664851244L;
            JsonElement var13 = var6.serialize();
            var10002 = -6520852893652876471L;
            var4.add(var13);
            if (!var3) {
               return var4;
            }
         }
      }
   }

   public Setting(String var1, T var2) {
      this(var1, "", (T)var2);
   }

   public String getFullName() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/Setting.d J
      // 03: ldc2_w 135492779705475
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 9132447619856714978
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w 9126263644168162283
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/core/setting/Setting.parent Lorg/rusherhack/core/setting/Setting;
      // 1c: iload 3
      // 1d: ifeq 64
      // 20: ifnull 63
      // 23: goto 33
      // 26: ldc2_w 9124310490433530571
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 9126263644168162283
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/core/setting/Setting.parent Lorg/rusherhack/core/setting/Setting;
      // 3d: ldc2_w 9124472637617848246
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual org/rusherhack/core/setting/Setting.getFullName ()Ljava/lang/String;
      // 46: aload 0
      // 47: ldc2_w 9131447043333543268
      // 4a: lload 1
      // 4b: pop2
      // 4c: pop2
      // 4d: getfield org/rusherhack/core/setting/Setting.name Ljava/lang/String;
      // 50: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001.\u0001" ]
      // 55: areturn
      // 56: ldc2_w 9124310490433530571
      // 59: lload 1
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: aload 0
      // 64: ldc2_w 9131447043333543268
      // 67: lload 1
      // 68: pop2
      // 69: pop2
      // 6a: getfield org/rusherhack/core/setting/Setting.name Ljava/lang/String;
      // 6d: areturn
   }

   public AbstractCommand createCommand(AbstractCommand var1) {
      return new Setting$1(this, var1, this);
   }

   public JsonElement serialize() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/Setting.d J
      // 03: ldc2_w 42729116912461
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 4
      // 0b: ldc2_w -5660279953980194004
      // 0e: lload 1
      // 0f: invokedynamic Â (JJ)Z bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14: new com/google/gson/JsonObject
      // 17: dup
      // 18: invokespecial com/google/gson/JsonObject.<init> ()V
      // 1b: astore 0
      // 1c: istore 3
      // 1d: sipush 8083
      // 20: ldc2_w 548886555549721519
      // 23: lload 1
      // 24: lxor
      // 25: pop2
      // 26: pop
      // 27: ldc_w "4+.?'"
      // 2a: aload 0
      // 2b: dup_x1
      // 2c: sipush 6956
      // 2f: ldc2_w 8774792803566708500
      // 32: lload 1
      // 33: lxor
      // 34: pop2
      // 35: pop
      // 36: ldc_w ")6*2"
      // 39: ldc2_w -5659319991636792346
      // 3c: lload 1
      // 3d: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 42: aload 4
      // 44: ldc2_w -5659925516854103117
      // 47: lload 1
      // 48: invokedynamic h (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 4d: ldc2_w -5662119520559592974
      // 50: lload 1
      // 51: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 56: ldc2_w -5665398234477718942
      // 59: lload 1
      // 5a: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 5f: aload 4
      // 61: iload 3
      // 62: ifeq c0
      // 65: dup_x2
      // 66: ldc2_w -5660673486079029125
      // 69: lload 1
      // 6a: invokedynamic h (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 6f: ldc2_w -5665365675393001390
      // 72: lload 1
      // 73: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 78: ldc2_w -5660511279235943927
      // 7b: lload 1
      // 7c: invokedynamic è (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 81: ldc2_w -5658855613813662291
      // 84: lload 1
      // 85: invokedynamic h (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 8a: ifne d2
      // 8d: goto 9a
      // 90: ldc2_w -5661502013729544955
      // 93: lload 1
      // 94: invokedynamic Â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 99: athrow
      // 9a: aload 0
      // 9b: sipush 31154
      // 9e: ldc2_w 2967163817441494404
      // a1: lload 1
      // a2: lxor
      // a3: pop2
      // a4: pop
      // a5: ldc_w "<enc:4b2e5d79>"
      // a8: ldc2_w -5659319991636792346
      // ab: lload 1
      // ac: invokedynamic Â (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b1: aload 4
      // b3: goto c0
      // b6: ldc2_w -5661502013729544955
      // b9: lload 1
      // ba: invokedynamic Â (Ljava/lang/Object;JJ)Lnet/minecraft/class_151; bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // bf: athrow
      // c0: ldc2_w -5662485886311952096
      // c3: lload 1
      // c4: invokedynamic h (Ljava/lang/Object;JJ)Lcom/google/gson/JsonElement; bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // c9: ldc2_w -5665365675393001390
      // cc: lload 1
      // cd: invokedynamic h (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/setting/Setting.e (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // d2: aload 0
      // d3: areturn
   }

   public void addSubSettings(Setting<?>... var1) {
      long var2 = d ^ 5303200560977L;
      Setting var9 = this;
      long var10001 = -3643991586658071019L;
      List var10 = this.subSettings;
      List var13 = e<"Â">(var1, -3643248113027508216L, var2);
      long var10002 = -3642308673343772744L;
      var10.addAll(var13);
      Setting[] var8 = var1;
      int var4 = var1.length;
      int var11 = 3 ^ 3;
      boolean var16 = true;
      int var5 = var11;

      try {
         while (var11 < var4) {
            Setting var12 = var8[var5++];
            var10002 = -3641864509933012935L;
            var12.parent = var9;
            var11 = var5;
         }
      } catch (class_151 var6) {
         var10001 = -3642726123499251431L;
         throw b(var6);
      }
   }

   public abstract boolean deserializeValue(JsonElement var1);

   public Setting<T> setVisibility(BooleanSupplier var1) {
      long var2 = d ^ 87650249749647L;
      long var10003 = 5671360822247586623L;
      this.visibilityTest = var1;
      return this;
   }

   public Setting<T> onChange(Consumer<T> var1) {
      long var2 = d ^ 68665762179005L;
      long var10003 = -7092631349854705394L;
      this.consumer = var1;
      return this;
   }

   public T getDefaultValue() {
      long var1 = d ^ 32337476300598L;
      long var10001 = -3090997590700003319L;
      return this.defaultValue;
   }

   public Setting<T> setDescription(String var1) {
      long var2 = d ^ 30319397748108L;
      long var10003 = -4058679103822724970L;
      this.description = var1;
      return this;
   }

   @Override
   public String getName() {
      long var1 = d ^ 119580255905539L;
      long var10001 = -7117519954697373980L;
      return this.name;
   }

   public Setting<?> getSubSetting(String var1) {
      long var2 = d ^ 127482446027913L;
      long var10000 = 7397863874742191324L;
      boolean var11 = BooleanSetting.ʴ();
      long var10003 = 7396075520559433126L;
      String var10002 = C_86EDD6.p("x");
      long var10004 = 7400077600229702690L;
      String var31 = C_7B66BF.Ӿ("y");
      var10004 = 7400024320890556421L;
      String var10001 = var1.replace(var10002, var31);
      short var22 = 10766;
      var10003 = 3622399689706865143L ^ var2;
      var10003 = 7396075520559433126L;
      var10002 = C_86EDD6.p("<enc:3ae14048>");
      var10003 = 7396446215548436013L;
      String[] var8;
      String[] var15 = var8 = var10001.split(var10002);
      int var24 = 3 >> 2;
      boolean var39 = true;
      String var6 = var15[var24];
      long var25 = 7400970915949864397L;
      long var26 = 7398064189483254096L;
      Iterator var10 = this.subSettings.iterator();
      boolean var4 = var11;

      while (true) {
         long var16 = 7400214559564022296L;
         if (!var10.hasNext()) {
            return null;
         }

         long var17 = 7398461019167501114L;
         Setting var5;
         Setting var12 = var5 = (Setting)var10.next();
         long var18 = 7401580876707996791L;
         String var13 = var12.getName();
         long var27 = 7398311052277020652L;
         int var14 = var13.equalsIgnoreCase(var6);

         while (var14 != 0) {
            var14 = var8.length;
            if (!var4) {
               try {
                  int var20 = 3 >> 1;
                  int var35 = 3 >> 1;
                  if (var14 > var20) {
                     var10003 = 7399334943008962660L;
                     int var28 = var6.length();
                     int var10005 = 3 >> 1;
                     int var29 = var28 + (3 >> 1);
                     var10003 = 7397962071089376003L;
                     var10001 = var1.substring(var29);
                     long var30 = 7401462067946270824L;
                     return var5.getSubSetting(var10001);
                  }

                  return var5;
               } catch (class_151 var9) {
                  long var19 = 7397752582703231681L;
                  throw b(var9);
               }
            }
         }
      }
   }

   public Setting<?> getParent() {
      long var1 = d ^ 110409261543594L;
      long var10001 = 760579738671906754L;
      return this.parent;
   }

   @Deprecated
   public Setting<T> setChangeAction(Runnable var1) {
      long var2 = d ^ 123740856923755L;
      long var10002 = 5497788072604482402L;
      return this.onChange(var1);
   }

   public List<Setting<?>> getAllSubSettings() {
      long var1 = d ^ 17951279802773L;
      long var10003 = -7806457290919341871L;
      ArrayList var3 = new ArrayList<>(this.subSettings);
      long var10001 = -7806457290919341871L;
      var10001 = -7802671564985535412L;
      Iterator var6;
      Iterator var10000 = var6 = this.subSettings.iterator();

      while (true) {
         var10001 = -7805102859800660220L;
         if (!var10000.hasNext()) {
            return var3;
         }

         var10001 = -7804458073270821338L;
         Setting var5 = (Setting)var6.next();
         var10000 = var6;
         var10003 = -7805564634268787124L;
         List var10002 = var5.getAllSubSettings();
         var10003 = -7802487393402979972L;
         var3.addAll(var10002);
      }
   }

   @Override
   public String getReferenceKey() {
      long var1 = d ^ 34138505475823L;
      Setting var3 = this;
      StringBuilder var5 = new StringBuilder();

      try {
         long var8 = -8301756515808200543L;
         if (var3.attachedFeature != null) {
            long var10002 = -8301756515808200543L;
            var10002 = -8300080728437733333L;
            String var9 = var3.attachedFeature.getReferenceKey();
            var10002 = -8300011436837090288L;
            StringBuilder var10000 = var5.append(var9);
            var10002 = -8303987341635309632L;
            String var10 = C_86EDD6.p("l");
            var10002 = -8300011436837090288L;
            var10000.append(var10);
         }
      } catch (class_151 var4) {
         long var10001 = -8301132217458501465L;
         throw b(var4);
      }

      short var11 = 25018;
      long var19 = 3205695994117857314L ^ var1;
      var19 = -8298947038296353212L;
      String var12 = C_7B66BF.Ӿ("423#.9 y");
      var19 = -8300011436837090288L;
      StringBuilder var6 = var5.append(var12);
      var19 = -8301040439028920870L;
      String var13 = this.getFullName();
      var19 = -8300011436837090288L;
      var6 = var6.append(var13);
      long var14 = -8298303737410016109L;
      return var6.toString();
   }

   @Override
   public String getDisplayName() {
      long var1 = d ^ 17935359181123L;
      long var10001 = -325441413340913190L;
      return this.displayName;
   }

   public T getValue() {
      long var1 = d ^ 124251445178215L;
      long var10001 = -3079421325833796094L;
      return this.value;
   }

   @Override
   public boolean isHidden() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/Setting.d J
      // 03: ldc2_w 113124961501956
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 4124142090127903589
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w 4117516762146488416
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/core/setting/Setting.hidden Z
      // 1c: iload 3
      // 1d: ifeq 83
      // 20: ifne 6f
      // 23: goto 33
      // 26: ldc2_w 4118275589655063884
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 4125176088987372724
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/core/setting/Setting.visibilityTest Ljava/util/function/BooleanSupplier;
      // 3d: ldc2_w 4124200830607447380
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 48: iload 3
      // 49: ifeq 88
      // 4c: goto 5c
      // 4f: ldc2_w 4118275589655063884
      // 52: lload 1
      // 53: pop2
      // 54: pop2
      // 55: checkcast net/minecraft/class_151
      // 58: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 5b: athrow
      // 5c: ifne 84
      // 5f: goto 6f
      // 62: ldc2_w 4118275589655063884
      // 65: lload 1
      // 66: pop2
      // 67: pop2
      // 68: checkcast net/minecraft/class_151
      // 6b: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 6e: athrow
      // 6f: bipush 1
      // 70: dup
      // 71: dup
      // 72: pop2
      // 73: goto 83
      // 76: ldc2_w 4118275589655063884
      // 79: lload 1
      // 7a: pop2
      // 7b: pop2
      // 7c: checkcast net/minecraft/class_151
      // 7f: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 82: athrow
      // 83: ireturn
      // 84: bipush 0
      // 85: bipush 1
      // 86: dup
      // 87: pop2
      // 88: ireturn
   }

   public boolean shouldHaveCommand() {
      long var1 = d ^ 94299667235275L;
      long var10001 = 8928754212522852674L;
      return this.shouldHaveCommand;
   }

   public boolean isHiddenByDefault() {
      long var1 = d ^ 127098061148286L;
      long var10001 = 3052964284265485082L;
      return this.hidden;
   }

   public Setting<T> setHidden(boolean var1) {
      long var2 = d ^ 90477063751014L;
      long var10003 = -4663918288836835838L;
      this.hidden = var1;
      return this;
   }

   public void setValue(T param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/Setting.d J
      // 03: ldc2_w 47872550908993
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 5648118133642832916
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.ʴ ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: iload 4
      // 1a: ifne 56
      // 1d: ldc2_w 5649176485149187364
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/core/setting/Setting.value Ljava/lang/Object;
      // 26: aload 0
      // 27: if_acmpeq 9d
      // 2a: goto 3a
      // 2d: ldc2_w 5648148061286570505
      // 30: lload 2
      // 31: pop2
      // 32: pop2
      // 33: checkcast net/minecraft/class_151
      // 36: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 39: athrow
      // 3a: aload 1
      // 3b: dup
      // 3c: aload 0
      // 3d: ldc2_w 5649176485149187364
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: putfield org/rusherhack/core/setting/Setting.value Ljava/lang/Object;
      // 46: goto 56
      // 49: ldc2_w 5648148061286570505
      // 4c: lload 2
      // 4d: pop2
      // 4e: pop2
      // 4f: checkcast net/minecraft/class_151
      // 52: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 55: athrow
      // 56: ldc2_w 5651450892233521906
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 5f: iload 4
      // 61: ifne 91
      // 64: ifnull 9d
      // 67: goto 77
      // 6a: ldc2_w 5648148061286570505
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: checkcast net/minecraft/class_151
      // 73: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 76: athrow
      // 77: aload 1
      // 78: ldc2_w 5651450892233521906
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 81: goto 91
      // 84: ldc2_w 5648148061286570505
      // 87: lload 2
      // 88: pop2
      // 89: pop2
      // 8a: checkcast net/minecraft/class_151
      // 8d: invokestatic org/rusherhack/core/setting/Setting.b (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 90: athrow
      // 91: aload 0
      // 92: ldc2_w 5654696504605799047
      // 95: lload 2
      // 96: pop2
      // 97: pop2
      // 98: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 9d: return
   }

   public Setting<T> setShouldSerialize(boolean var1) {
      long var2 = d ^ 96521424727803L;
      long var10003 = -7727530984548028597L;
      this.shouldSerialize = var1;
      return this;
   }

   @Override
   public boolean shouldSerialize(boolean var1) {
      long var2 = d ^ 57440785566341L;
      long var10001 = -1099959713667888331L;
      return this.shouldSerialize;
   }

   public void setDisplayName(String var1) {
      long var2 = d ^ 130940736476167L;
      long var10002 = -1279115088548186978L;
      this.displayName = var1;
   }

   public abstract String getDisplayValue();

   public abstract JsonElement serializeValue();

   public static void Ǭ(boolean var0) {
      Ǐ = var0;
   }

   public static boolean ԉ() {
      return Ǐ;
   }

   public static boolean ϓ() {
      boolean var0 = ԉ();

      try {
         return !var0;
      } catch (class_151 var1) {
         throw b(var1);
      }
   }

   static {
      long var9 = d ^ 42533303858106L;
      b();
      long var10001 = -3920226270671756604L;
      Ǭ(false);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[11];
      int var5 = 0;
      String var4 = "am\u0085Ý\u0098\u009f£<\u008bÏt\u009ahIýK\u0010\f\nÕ°\rúNOOÒ\u009e2m\u0080S\u0007\u0010\n\fáÊ]A\u001d+gæ\u0004\u001d(\u0088á- ´«o\u0015P\u008e*æ4{\u000e\n¤o`mSñ,^À\u000f[¾G\u008d\u008cmk£W\u0017\u0010²ûÖÒ\tÝà\u0082®çAË®ffÎ\u0010¿\b¿Á\u0018\u008aQ2Ù\n#>·x©\n £Ï:*B¥Ï^¦ê9Ì6ÀÜÔÉH×D\u009d\u008a\u007fã\u008cßN\u0015sÝ°$ £\u009e%ùT\u0016§+\u0011\u0017ß2\u0093\u0084_¹úÿ#¾m\u0089¿r\u007f\u001bñ5Ó\u0013ûÂ\u0010;Ë³K<W~Ör\u009a0ÓåMø[";
      int var6 = "am\u0085Ý\u0098\u009f£<\u008bÏt\u009ahIýK\u0010\f\nÕ°\rúNOOÒ\u009e2m\u0080S\u0007\u0010\n\fáÊ]A\u001d+gæ\u0004\u001d(\u0088á- ´«o\u0015P\u008e*æ4{\u000e\n¤o`mSñ,^À\u000f[¾G\u008d\u008cmk£W\u0017\u0010²ûÖÒ\tÝà\u0082®çAË®ffÎ\u0010¿\b¿Á\u0018\u008aQ2Ù\n#>·x©\n £Ï:*B¥Ï^¦ê9Ì6ÀÜÔÉH×D\u009d\u008a\u007fã\u008cßN\u0015sÝ°$ £\u009e%ùT\u0016§+\u0011\u0017ß2\u0093\u0084_¹úÿ#¾m\u0089¿r\u007f\u001bñ5Ó\u0013ûÂ\u0010;Ë³K<W~Ör\u009a0ÓåMø["
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var15 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var15) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     e = var7;
                     f = new String[11];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "b\u0091\u0006À2?\u00ad\u0002\u0091a\u0099Íô#97 `ºÏ¿\u0000\u008dCÆv\u0014&\u0018( %\u0014¥\u0084ïõÍûµæ~×ÎÌUP¼Z";
                  var6 = "b\u0091\u0006À2?\u00ad\u0002\u0091a\u0099Íô#97 `ºÏ¿\u0000\u008dCÆv\u0014&\u0018( %\u0014¥\u0084ïõÍûµæ~×ÎÌUP¼Z".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var15 = 0;
         }
      }
   }

   private static class_151 b(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19803;
      if (f[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().threadId();
            var4 = (Object[])g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("org/rusherhack/core/setting/Setting", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for (int var7 = 1; var7 < 8; var7++) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = e[var5].getBytes("ISO-8859-1");
         f[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return f[var5];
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
         throw new RuntimeException("org/rusherhack/core/setting/Setting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int e(long var0, long var2) {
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
               case 0 -> 24;
               case 1 -> 51;
               case 2 -> 38;
               case 3 -> 21;
               case 4 -> 54;
               case 5 -> 11;
               case 6 -> 6;
               case 7 -> 19;
               case 8 -> 27;
               case 9 -> 63;
               case 10 -> 10;
               case 11 -> 53;
               case 12 -> 36;
               case 13 -> 12;
               case 14 -> 3;
               case 15 -> 1;
               case 16 -> 31;
               case 17 -> 44;
               case 18 -> 26;
               case 19 -> 34;
               case 20 -> 60;
               case 21 -> 55;
               case 22 -> 8;
               case 23 -> 43;
               case 24 -> 48;
               case 25 -> 62;
               case 26 -> 7;
               case 27 -> 52;
               case 28 -> 2;
               case 29 -> 13;
               case 30 -> 42;
               case 31 -> 4;
               case 32 -> 14;
               case 33 -> 28;
               case 34 -> 20;
               case 35 -> 30;
               case 36 -> 58;
               case 37 -> 22;
               case 38 -> 39;
               case 39 -> 5;
               case 40 -> 18;
               case 41 -> 56;
               case 42 -> 23;
               case 43 -> 35;
               case 44 -> 41;
               case 45 -> 50;
               case 46 -> 33;
               case 47 -> 17;
               case 48 -> 9;
               case 49 -> 57;
               case 50 -> 29;
               case 51 -> 32;
               case 52 -> 59;
               case 53 -> 46;
               case 54 -> 45;
               case 55 -> 61;
               case 56 -> 15;
               case 57 -> 0;
               case 58 -> 16;
               case 59 -> 40;
               case 60 -> 47;
               case 61 -> 37;
               case 62 -> 25;
               default -> 49;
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

   private static void b() {
      r[0] = "<|v>m\u0007 ftbw\u00130e?sp\u00006 buk\u0006:`v>L\u0017'zx~x";
      r[1] = boolean.class;
      s[1] = "java/lang/Boolean";
      r[2] = void.class;
      s[2] = "java/lang/Void";
      r[3] = "4GD,\u0007U8OEgN]$GG,*I8Fln\u0005W2F]";
      r[4] = "N?\u001fQ)\u0006E0\u000e\u001eT\u001eV7\u0007W";
      r[5] = "\u0010\f\\H/\u0019\f\u0016^\u00145\r\u001c\u0015\u0015\u00051\u0005\u001a\u0010OH4\u0001\u000f\u0012\u0015Ϯ";
      r[6] = "\u0017?(!=&\t72nZ'\u0018,?4|!";
      r[7] = "pO)_[^{@8\u0010:PpK<J";
      r[8] = "\u0014A*H`\u0019\u0018I+\u0003)\u0011\u0004A)HM\u0005\u0018@\u0006\u0014u\u0017\u000e";
      r[9] = "(R5F`\u0016$Z4\r)\u001e8R6FM\n$S\u0017\nm\u001c(I";
      r[10] = "\u0017]9xOq\u000bG;$Ue\u001bDp5Rv\u001d\u0001-3Ip\u0011A9x\u007fk\u0017C;7SW\u001d[*?Sc";
      r[11] = "IcI\u001c\u0001\u0014WkSSc\bPv";
      r[12] = "\u000b\"\u0006O!G\u00178\u0004\u0013;S\u0007;O\u0002?[\u0001>\u0015O:_\u0014<O ";
      r[13] = "\u0017\u0000@b\u0000m\u0017\u0000W>\fb\rKW \fw\n:\u0005y\\";
      r[14] = "RHX]@\u001f'hSRQPZp@UX\u00192";
      r[15] = ";Xz!\u000040Wknm00K_%_-4Wo%";
      r[16] = int.class;
      s[16] = "java/lang/Integer";
      r[17] = "ugSg\nx~hB(w`moKafavjAcV";
      r[18] = "^1Ha \u001aB+J=:\u000eR(\u0001,=\u001dTmI*3\u001bD1Ja\u001b)T\"[: \n";
      r[19] = "\u0013\rbG\u00132\u0018\u0002s\bo+\u0017\u0002uDQ;";
      r[20] = "}\\\u000eQJ\u0014cT\u0014\u001e\u0002\u0014y^\fY\u000b\u000f9\u007f\u0017_\b\u0004vS+E\u0014\u0011{T\u001dB";
      r[21] = "yfGY\u0017\u001agn]\u0016_\u001a}dEQV\u0001=D^VJ\u001a~bC";
      r[22] = "&hF5T\u00018`\\z;\u0006>hI'";
      r[23] = "c\t\\+TS\u0016)W$E\u001cw'\\/AF\u0003";
      r[24] = "d^RS[dzVH\u001c6~bSAQ\u0001xaQ";
      r[25] = "\u0016xN@|\u0003\u0014uG\u0006\u001a\u001cU!\u0017C\u001a\\\u0010}\tY~^\u001dtO?+\u0015\u0010'NMu[Jxv";
      r[26] = "$m\r\u001cKg pD-L0\u007fgKHJ-\u0019qML@n)b\\ON";
      r[27] = "\u0011~/RI@\u0015cfcI\u001dBfi\u0007Y.Eki\u000e%M\u0012k*\\B\u0012\u00125+";
      r[28] = "\u0007C=!L\u0016Z]-:3\n<\u0004z}L\u0014X\u0006wt\nr\u0007\u0002\u007f:U\u0016\u0005\u000fv|3";
      r[29] = "z#)\"h.x\u007fiy\u0011z+)\u0010 st'7v}`v&E)kvp$%(x)hG";
      r[30] = ";o\r\u0013H^f|\u000f\u0012:Wlq#\bxCfk-\u0019XUjqjMYEy4\u0014\u0017HS=\r";
      r[31] = "o\u0004T$\u0012p5\u0015B`+g=\u000b)g\u00166.\u0001Me\u001b?hg\u0013>Ln#\u0001N-NoQ^X;Hm1_KdP\u000e";
      r[32] = "\nGNKY.L]B\u0014?2IPJ@C4O=\fHU)J\f\rM\u0005?5";
      r[33] = "\"4T).@&)\u001d\u00189\u0010x8\u000bt\u0002\u0019a($\u007f'\u0015v#\u0003\u0018{H&+T}\"\t|\"";
      r[34] = "\u0019\u0013\u001cFPY_\t\u0010\u00196MJ\u0005+@R$I\u0015\u001b\u001cW[YV\rB6\u001d\u001eP\f\u001fSD_\n\u0005$";
      r[35] = "I3A\u0010J\u0014M.\b!ǂ$MzCO\u001dA\u0014;\u0019F&\u001d\u0005%\u0019BF\u001c\u0016z\u0001!";
      r[36] = "&oiq\u0017\u0015\"r @\u0011%*~#;\u001c]\"&;/{\u0014{o)'\u0003\u001c#w=@";
      r[37] = "bCF=\u001e\u0015,_\u0019b\"ˑ]\u001bN>LV8B\u000fdEm";
      r[38] = "\u0001 \u0013\u000b\u0019\"\u0005=Z:\u001a\u007f@\u001fU^\u0011TU4E:N/\u0004.N^L\"\rh(";
      r[39] = "\u0019rF~b}\u001b\u007fO8\u0004b_%\u0005}~xD ~k~dS4En8iDOE<<fD+G15 \"";
      r[40] = "E&Q'(SA;\u0018\u0016>\u000e\u0003:\u0016\u0016}[A9Qs$\u001a\u001b0j/5\u0004\u001b4\n.&[\u0003W";
      r[41] = "h_MJ,\u001clB\u0004{ M9B\u001b\u001d@\u0015m\u0017\u0018@%L,M\u0011";
      r[42] = "+\u0014\u0017`o\u0003/\t^Ql^j>Q;X^j\u0019M7lH\u0016ZV/aUk\u001cL#>3";
      r[43] = "-\u0003\u0003o;9)\u001eJ^;dk\u0019B?/uq\u0015^^l4(\r^:n9!K";
      r[44] = "w\f\u001cuam*\u001f\u001et\u0013j6,\u0000ruL'\f\u0016~o\u000btVB{(n-\u0017\u0018r\u0013";
      r[45] = "N$\u0014\b\\g\u00145\u0002Lep\u001c+1\n\u0002a\u001d=\u0015\u0001e\"M\u007f\u0016\u0016\u0001 @vPp^$H8\u000f\u0014\\)A~iI\u0014~\u0013$\tH\u0007!\u000bG";
      r[46] = "LcM\u0019WeNnD_1}\u0010\u001a\u0012\u0019\\{<7\u000e\u000b1:Jf\n\u0000U8GoLf";
      r[47] = "\u0004|-B\t!Ro,\tt$\u0011TuB\bM\u0005r(\u0003\r7\u0001lp[tr\u0010nv_\t4\nb)9";
      r[48] = "\n\u0002*`24\u000e\u001fcQǫ\u0004\r\u0011v1,bP\u0002t0^=\u000fJ\u007fj;dN\u0010vQ";
      r[49] = "E0\u000b\t]x\u0018#\t\b/q\u0012.%\u0012me\u00184%\u0013Uw\u000eRQ\u000f\u0016&\u0006oSSV}\u007f";
      r[50] = ",h\u000e@AU.e\u0007\u0006'Uz3YCG1}/KN\\\nxiFY'";
      r[51] = "e\fi<3\fa\u0011 \r3Q#\u0010(l6X9\u000f?\re^?\u001d k8M=\u001cR4g\u00056F7m&_?}";
      r[52] = "hM7\u000fK\\lP~>@\n\u001e\\eXH\u0001UPpB[]>XsUYlhM7\u000fK\\lP~>";
      r[53] = ">)@(NI6*W*\u007fX/3<m\u000eE16\\l\u001d\u001a)U";
      r[54] = "A\u0010U\u0014y\u001cE\r\u001c%Ǆ,F\u0003\tEgJ\u001b\u0010\u000bD\u0015";
      r[55] = "E\u001c\u0006Dep\u0018\u000f\u0004E\u0017w\u0004<\u001aCqP\u0002\u001a\u0005$..F\u0010ZAwo\u001c\u0019a";
      r[56] = "v\u0013A3\ryr\u000e\b\u0002\u0019 1\u000f\u001c~at:YKnQp'\u0010";
      r[57] = "e5%\u001f$,a(l.3q\"%wJ)n5D$L/|*\"y_-}X";
      r[58] = "tL\u0018bn\u000bpQQS|R-@NS?\u0005-\u0003\u001c4`\u0005s\u0002";
      r[59] = "BID\u000b,\u0018\u001fZF\n^\u0011\u0015Wj\u0010\u0005\u0002\u0002JE\u0004^EE\u0013\\\r:GH\u001a\u001ak";
      r[60] = "\u0018k`ViX\u001afi\u0010\u000fQZ+1Mt}L0?SbwJ-5)4\u0001\u001b)>M6\f\u0012oX\u00107\u0005Mm=Iv_DV";
      r[61] = "13G\u000fN\u001e5.\u000e>KRp+\u0017^OBB/\u0015B_TaB\u0017L\u001c\u0016n(D\u0001\u001a_";
      r[62] = "hqTJs;it\u0004\\\fl9`B0140.\u0001Wn4n/>";
      r[63] = "e\u00143>c\u00118\u00071?\u0011\u0016$4/9w>%\f=/\u0011NgO:et\u0017&\u00153^";
      r[64] = "\\aR}S\b^=\u0012&*T\u001dj\u0011,VR\u001b\u0007W$@O\u001e6V!\u0010Ya";
      r[65] = "]t_\u0016D.Yi\u0016'Nw\u0005hd\u001c\u0015&\u001fc\u0000\u001e\u0018/Y";
      r[66] = "<7\u001fO\u001c48*V~\u000bdf;@\u0012+i{'M\u001a\u0011vlF\u001dFIj:#D\u0007\u0013c\u0001\u007f\u001cG\u001e?d&]\u001d\u0017\u0004";
      r[67] = "\t\u007f?kEiOe34#uMH$q_e6<y0M/Se8jD\u0014";
      r[68] = "I!OX4\u007fK,F\u001eRa\u001fd\u0013N9vru\bY?uOu\u0013W0\u001b\u001bc\tJ<&\u001bx\u0007ER O$\bA6\"B-N'";
      r[69] = "?g@\u0007c{tx^_\tҳ\u000f.\f\u0005v#k,\u0001\f0E4(\tBo!6%\u0000\u0004\t";
      r[70] = "\u0017~1\u0012&I\u0013cx#4\u0018Qn`B.\u0018V~VN1\u0005*bj\u001b0\u001dF7u\u001d!";
      r[71] = "*T]\tM\u0015+Q\r\u001f2D\u007fNq\u001eBX\u0016\f\u000fJ\\\u001fsUN\u0010U$";
      r[72] = "M%kl9\u0013\u0018:m}]\u0010M9\u001am\u0017\u0018G!>\u007f;\u007f\u0019}jxf\u001a@<0q]";
      r[73] = "7u(u\u000b\u007f3haD\b\"vMw <2`_~8\u001b.lkhDX5tfu9\u001e/x9\u0013";
      r[74] = "-*/uj4)7fDjek#p-wBy>yD=9($r ?4!b";
      r[75] = "Zm%=XdI|&3a=\\})\"\u001dT\n( d^3U(~eamFq'9\u0001lU.?Z";
      r[76] = "k\u0001'\u000e]fo\u001cn?];-\u001df^X27\u0002qaX2+\u001d\u001c\u0005S16\u0002zX@37p%\u0007\b8m\u0015|FR1V";
      r[77] = "*\u0003yQ\u000b*.\u001e0`\u001czp\u000f&\f<wm\u0013+\u0004\u0006hzr{X^t,\u0017\"\u0019\u0004}";
      r[78] = "Dl\u0016\u0006`)@q_7wt\u0005TQKer\u0019pAyap\u0005`WZ\fr\u000b#\u0015Uf!F%\\75h\u001e~NW4{Af-";
      r[79] = "OB\u0000{tAB\u001a\u0016g\u001b]C\"\u0001szGKyF4#^B\u001dD9*\u0018$";
      r[80] = "d^\u0000+_t`CI\u001aH)%qR~N)Y\u0012\u0005~\r{>M\u0005 \fD`^\\yP$aM\u0003a3";
      r[81] = "J^O\u001aOqNC\u0006+L,\u000bt\tAx,\u000bS\u0015MLAL\u0012LTE%N\u001fE\u0012#|\u0006\u0014EG\u0013x\u001b]t";
      r[82] = "SQ\u001eX\r\u0000WLWi\u000e]\u0012fL\f\f0U\u001d\u001d\u0016\u0007TW\u0010\u0014Pa";
      r[83] = "\u0013RZ(K\"ICLlr3@M'kOdRWCiBm\u00141\u001d2\u0015<_W@!\u0017=-";
      r[84] = "R\r}I\u0012!_UkU}(ANm]\u0011A\u0002\u000b8D\u001b%\u0000\u00061\u0002}*\u0002KrT\u001d'Z]n;";
      r[85] = "4ME\u0000h\u0005g\u0000CI\n\u00002C!Ud\u0002%R\u001dSg,2N{\u00037W Y\u001f\u0001:^f?";
      r[86] = "+vmW\u001e\u001a/k$f\u0015L]g?\u0000\u001dG\u0016j-\u0007\u0015\u0013&y<\u0004\u001b*+vmW\u001e\u001a/k$f";
      r[87] = "\u0012\bP\u000f\u001fb\\\u0014\u000fP#{-PX\fM!H\t\u0019VD\u001a";
      r[88] = "W\fQkmb\r\u001dG/T|\u0000\u0014,(i$\u0016\tH*d-Po\u0015+mrR\nLj7{i";
      r[89] = "E\u000fl8sIA\u0012%\td\u0014\u0002\u001f>m~\u000b\u0015 >mb\u0014xD5n\u007f\u000b\u001e\u0019&l~y";
      r[90] = "4M\u000069}0PI\u0007.0cgV{),oS@\u0007j7w^]z,-{\u0001";
   }

   private static Class f(long var0, long var2) {
      Class var5 = null;
      int var4 = e(var0, var2);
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

   private static Field c(Class var0, String var1, Class var2) {
      for (Field var6 : var0.getDeclaredFields()) {
         if (var6.getName().equals(var1) && var6.getType() == var2) {
            return var6;
         }
      }

      return null;
   }

   private static Field d(Class var0, String var1, Class var2) {
      Field var3 = c(var0, var1, var2);
      if (var3 != null) {
         return var3;
      } else {
         Class[] var4 = var0.getInterfaces();
         if (var4 != null) {
            for (int var5 = 0; var5 < var4.length; var5++) {
               var3 = d(var4[var5], var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   private static Field g(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = s[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = f(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = c(var12, var10, var11);
            if (var13 != null) {
               r[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = d(var14[var15], var10, var11);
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
               var12 = f(526385615395183L, 0L);
            }
         }
      }
   }

   private static Method c(Class var0, String var1, Class var2, int var3, Class[] var4) {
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

   private static Method d(Class var0, String var1, Class var2, int var3, Class[] var4) {
      Method var5 = c(var0, var1, var2, var3, var4);
      if (var5 != null) {
         return var5;
      } else {
         Class[] var6 = var0.getInterfaces();
         if (var6 != null) {
            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = d(var6[var7], var1, var2, var3, var4);
               if (var5 != null) {
                  return var5;
               }
            }
         }

         return null;
      }
   }

   private static Method h(long var0, long var2) {
      int var4 = e(var0, var2);
      Object var5 = r[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = s[var4];
         int var7 = var6.indexOf(8);
         Class var8 = f(Long.parseLong(var6.substring(0, var7), 36), 0L);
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
            var15 = f(Long.parseLong(var6.substring(var12, var17), 36), 0L);
            if (var16 < var13) {
               var14[var16] = var15;
            }

            var12 = var17 + 1;
         }

         Class var23 = var8;

         while (true) {
            Method var26 = c(var23, var10, var15, var13, var14);
            if (var26 != null) {
               r[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = f(526385615395183L, 0L);
               break;
            }
         }

         var23 = var8;

         while (true) {
            Class[] var27;
            if ((var27 = var23.getInterfaces()) != null) {
               for (int var18 = 0; var18 < var27.length; var18++) {
                  Method var19 = d(var27[var18], var10, var15, var13, var14);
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
               var23 = f(526385615395183L, 0L);
            }
         }
      }
   }

   private static MethodHandle b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, long var4, long var6) {
      char var8 = var2.charAt(0);
      Object var9 = null;
      Field var10 = null;
      Method var11 = null;

      try {
         if (var8 != 232 && var8 != 217 && var8 != 214 && var8 != 212) {
            var11 = h(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'h') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 194) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = g(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 232) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 217) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 214) {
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

   private static Object b(Lookup var0, MutableCallSite var1, String var2, MethodType var3, Object[] var4) {
      int var5 = var4.length - 2;
      long var6 = (Long)var4[var5];
      long var9 = (Long)var4[++var5];
      MethodHandle var8 = b(var0, var1, var2, var3, var6, var9);
      var1.setTarget(MethodHandles.explicitCastArguments(var8, var3));
      return (Object)var8.asSpreader(Object[].class, var4.length).invoke(var4);
   }

   private static CallSite e(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/setting/Setting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
