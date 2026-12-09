package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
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
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.C_D4316F;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.feature.IFeatureManager;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class C_C0940A implements IFeatureManager<IModule>, JsonSerializable {
   private final HashSet<IModule> О;
   private boolean Ր;
   private JsonConfiguration ɀ;
   private final List<IModule> Ą;
   private static int Ј;
   private static final long a = C_D10D50.a(-1259338274481149544L, 2759690503678963488L, MethodHandles.lookup().lookupClass()).a(218388121878763L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final Object[] e = new Object[119];
   private static final String[] f = new String[119];

   public String Я() {
      long var1 = a ^ 9136086217829L;
      long var10001 = -6256529833189161979L;
      var10001 = -6252978556306033655L;
      File var10000 = this.ɀ.getFile();
      var10001 = -6256333396187664580L;
      String var3 = var10000.getName();
      short var6 = 4113;
      long var10002 = 941497790684072571L ^ var1;
      var10002 = -6255384460897868622L;
      String var7 = "l[1^,";
      long var10003 = -6252919460717113913L;
      return var3.replace(var7, "");
   }

   public <T extends IFeature> T Ɏ(Class<T> var1) {
      long var2 = a ^ 6415545364272L;
      long var10000 = -5591602540394415347L;
      int var8 = կ();
      long var10002 = -5585704493367066316L;
      var10002 = -5585890782214332722L;
      Iterator var7 = this.Ą.iterator();
      int var4 = var8;

      while (true) {
         long var10001 = -5589891551594724758L;
         if (!var7.hasNext()) {
            return null;
         }

         var10001 = -5592684178580227488L;
         IModule var6;
         IModule var9 = var6 = (IModule)var7.next();

         while (var9.getClass() == var1) {
            var9 = var6;
            if (var4 != 0) {
               return (T)var6;
            }
         }
      }
   }

   @Override
   public Optional<IModule> getFeature(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_C0940A.a J
      // 03: ldc2_w 118795960798247
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w -7966363324326062054
      // 0e: lload 2
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_C0940A.կ ()I
      // 14: aload 6
      // 16: ldc2_w -7967713791799746013
      // 19: lload 2
      // 1a: pop2
      // 1b: pop2
      // 1c: getfield org/rusherhack/client/impl/C_C0940A.Ą Ljava/util/List;
      // 1f: ldc2_w -7967566810621248039
      // 22: lload 2
      // 23: pop2
      // 24: pop2
      // 25: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 2a: astore 5
      // 2c: istore 4
      // 2e: aload 5
      // 30: ldc2_w -7963526741635669635
      // 33: lload 2
      // 34: pop2
      // 35: pop2
      // 36: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 3b: ifeq d2
      // 3e: aload 5
      // 40: ldc2_w -7965281694867449481
      // 43: lload 2
      // 44: pop2
      // 45: pop2
      // 46: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4b: checkcast org/rusherhack/client/api/feature/module/IModule
      // 4e: dup
      // 4f: astore 9
      // 51: ldc2_w -7964416081633971003
      // 54: lload 2
      // 55: pop2
      // 56: pop2
      // 57: invokeinterface org/rusherhack/core/interfaces/INamed.getAliases ()[Ljava/lang/String; 1
      // 5c: dup
      // 5d: astore 7
      // 5f: arraylength
      // 60: istore 8
      // 62: bipush 3
      // 63: bipush 3
      // 64: ixor
      // 65: bipush 1
      // 66: dup
      // 67: pop2
      // 68: dup
      // 69: istore 0
      // 6a: iload 8
      // 6c: if_icmpge 2e
      // 6f: aload 7
      // 71: iload 0
      // 72: aaload
      // 73: aload 1
      // 74: ldc2_w -7965332842096748782
      // 77: lload 2
      // 78: pop2
      // 79: pop2
      // 7a: checkcast java/lang/String
      // 7d: invokevirtual java/lang/String.equalsIgnoreCase (Ljava/lang/String;)Z
      // 80: iload 4
      // 82: ifeq 68
      // 85: goto 95
      // 88: ldc2_w -7966749775270842561
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: checkcast net/minecraft/class_151
      // 91: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 94: athrow
      // 95: iload 4
      // 97: ifeq 3b
      // 9a: iload 4
      // 9c: ifeq cf
      // 9f: ifeq cb
      // a2: goto b2
      // a5: ldc2_w -7966749775270842561
      // a8: lload 2
      // a9: pop2
      // aa: pop2
      // ab: checkcast net/minecraft/class_151
      // ae: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // b1: athrow
      // b2: aload 9
      // b4: ldc2_w -7966011762991810453
      // b7: lload 2
      // b8: pop2
      // b9: pop2
      // ba: invokestatic java/util/Optional.of (Ljava/lang/Object;)Ljava/util/Optional;
      // bd: areturn
      // be: ldc2_w -7966749775270842561
      // c1: lload 2
      // c2: pop2
      // c3: pop2
      // c4: checkcast net/minecraft/class_151
      // c7: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ca: athrow
      // cb: iinc 0 1
      // ce: iload 0
      // cf: goto 6a
      // d2: ldc2_w -7967464623832190501
      // d5: lload 2
      // d6: pop2
      // d7: pop2
      // d8: invokestatic java/util/Optional.empty ()Ljava/util/Optional;
      // db: areturn
   }

   public C_C0940A(String param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_C0940A.a J
      // 003: ldc2_w 109417869027355
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: aload 1
      // 00a: astore 0
      // 00b: astore 1
      // 00c: sipush 7582
      // 00f: ldc2_w 3087966227220028301
      // 012: lload 2
      // 013: lxor
      // 014: pop2
      // 015: pop
      // 016: ldc "OoFuNeQ"
      // 018: aload 1
      // 019: dup_x1
      // 01a: bipush 4
      // 01b: bipush 5
      // 01c: ixor
      // 01d: bipush 2
      // 01e: bipush 5
      // 01f: iand
      // 020: aload 1
      // 021: dup_x1
      // 022: dup
      // 023: dup_x2
      // 024: invokespecial java/lang/Object.<init> ()V
      // 027: new java/util/ArrayList
      // 02a: aload 1
      // 02b: dup
      // 02c: pop2
      // 02d: dup
      // 02e: invokespecial java/util/ArrayList.<init> ()V
      // 031: putfield org/rusherhack/client/impl/C_C0940A.Ą Ljava/util/List;
      // 034: bipush 1
      // 035: dup
      // 036: pop2
      // 037: ldc2_w -771386594767976984
      // 03a: lload 2
      // 03b: pop2
      // 03c: pop2
      // 03d: putfield org/rusherhack/client/impl/C_C0940A.Ր Z
      // 040: new java/util/HashSet
      // 043: aload 1
      // 044: dup_x2
      // 045: dup
      // 046: pop2
      // 047: dup
      // 048: invokespecial java/util/HashSet.<init> ()V
      // 04b: putfield org/rusherhack/client/impl/C_C0940A.О Ljava/util/HashSet;
      // 04e: ldc2_w -773532867411454544
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: invokevirtual org/rusherhack/client/impl/C_C0940A.Ӆ ()V
      // 057: bipush 1
      // 058: dup
      // 059: pop2
      // 05a: ldc2_w -771386594767976984
      // 05d: lload 2
      // 05e: pop2
      // 05f: pop2
      // 060: putfield org/rusherhack/client/impl/C_C0940A.Ր Z
      // 063: ldc2_w -769454952969527557
      // 066: lload 2
      // 067: pop2
      // 068: pop2
      // 069: checkcast java/lang/String
      // 06c: invokestatic org/rusherhack/client/api/ui/window/WindowViewHandlerBase.$ (Ljava/lang/String;)Ljava/lang/String;
      // 06f: aload 0
      // 070: ldc2_w -773640098923681416
      // 073: lload 2
      // 074: pop2
      // 075: pop2
      // 076: checkcast java/lang/String
      // 079: checkcast java/lang/String
      // 07c: invokestatic org/rusherhack/client/api/config/JsonConfiguration.createConfiguration (Ljava/lang/String;Ljava/lang/String;)Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 07f: ldc2_w -769486001008863109
      // 082: lload 2
      // 083: pop2
      // 084: pop2
      // 085: putfield org/rusherhack/client/impl/C_C0940A.ɀ Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 088: ldc2_w -771243073780396139
      // 08b: lload 2
      // 08c: pop2
      // 08d: pop2
      // 08e: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 091: ldc2_w -772361280454969511
      // 094: lload 2
      // 095: pop2
      // 096: pop2
      // 097: invokevirtual org/rusherhack/client/C_D4316F.ʬ ()Lorg/rusherhack/client/impl/C_75C6FC;
      // 09a: aload 1
      // 09b: ldc2_w -769486001008863109
      // 09e: lload 2
      // 09f: pop2
      // 0a0: pop2
      // 0a1: getfield org/rusherhack/client/impl/C_C0940A.ɀ Lorg/rusherhack/client/api/config/JsonConfiguration;
      // 0a4: aload 1
      // 0a5: ldc2_w -774035836432600495
      // 0a8: lload 2
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: checkcast org/rusherhack/core/serialize/ISerializable
      // 0ae: checkcast org/rusherhack/client/api/config/Configuration
      // 0b1: invokevirtual org/rusherhack/client/impl/C_75C6FC.registerConfig (Lorg/rusherhack/client/api/config/Configuration;Lorg/rusherhack/core/serialize/ISerializable;)V
      // 0b4: ldc2_w -771636012678040528
      // 0b7: lload 2
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: invokestatic org/rusherhack/client/impl/C_C0940A.ς ()I
      // 0bd: ldc2_w -770182998074446515
      // 0c0: lload 2
      // 0c1: pop2
      // 0c2: pop2
      // 0c3: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 0c6: aload 1
      // 0c7: ldc2_w -768799994259496510
      // 0ca: lload 2
      // 0cb: pop2
      // 0cc: pop2
      // 0cd: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 0d0: istore 4
      // 0d2: iload 4
      // 0d4: ifeq 10e
      // 0d7: ldc2_w -770546845128457783
      // 0da: lload 2
      // 0db: pop2
      // 0dc: pop2
      // 0dd: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 0e0: ifeq 104
      // 0e3: goto 0f3
      // 0e6: ldc2_w -771130654003655933
      // 0e9: lload 2
      // 0ea: pop2
      // 0eb: pop2
      // 0ec: checkcast net/minecraft/class_151
      // 0ef: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f2: athrow
      // 0f3: bipush 0
      // 0f4: goto 105
      // 0f7: ldc2_w -771130654003655933
      // 0fa: lload 2
      // 0fb: pop2
      // 0fc: pop2
      // 0fd: checkcast net/minecraft/class_151
      // 100: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 103: athrow
      // 104: bipush 1
      // 105: ldc2_w -769936776995161149
      // 108: lload 2
      // 109: pop2
      // 10a: pop2
      // 10b: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // 10e: return
   }

   public void Ο(IModule param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_C0940A.a J
      // 03: ldc2_w 36156452416540
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 8164421680821350455
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_C0940A.ς ()I
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: iload 4
      // 19: ifne a7
      // 1c: aload 1
      // 1d: dup
      // 1e: ldc2_w 8167192627867828760
      // 21: lload 2
      // 22: pop2
      // 23: pop2
      // 24: getfield org/rusherhack/client/impl/C_C0940A.Ą Ljava/util/List;
      // 27: aload 0
      // 28: ldc2_w 8161126595462125211
      // 2b: lload 2
      // 2c: pop2
      // 2d: pop2
      // 2e: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 33: ldc2_w 8162917009094191434
      // 36: lload 2
      // 37: pop2
      // 38: pop2
      // 39: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 3c: aload 0
      // 3d: ldc2_w 8166133452880520645
      // 40: lload 2
      // 41: pop2
      // 42: pop2
      // 43: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 46: pop
      // 47: ldc2_w 8163962463489671663
      // 4a: lload 2
      // 4b: pop2
      // 4c: pop2
      // 4d: getfield org/rusherhack/client/impl/C_C0940A.Ր Z
      // 50: ifeq 88
      // 53: goto 63
      // 56: ldc2_w 8163662321932373764
      // 59: lload 2
      // 5a: pop2
      // 5b: pop2
      // 5c: checkcast net/minecraft/class_151
      // 5f: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 62: athrow
      // 63: aload 1
      // 64: ldc2_w 8164813657138181519
      // 67: lload 2
      // 68: pop2
      // 69: pop2
      // 6a: getfield org/rusherhack/client/impl/C_C0940A.О Ljava/util/HashSet;
      // 6d: aload 0
      // 6e: ldc2_w 8163333317254052397
      // 71: lload 2
      // 72: pop2
      // 73: pop2
      // 74: invokevirtual java/util/HashSet.add (Ljava/lang/Object;)Z
      // 77: pop
      // 78: goto 88
      // 7b: ldc2_w 8163662321932373764
      // 7e: lload 2
      // 7f: pop2
      // 80: pop2
      // 81: checkcast net/minecraft/class_151
      // 84: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 87: athrow
      // 88: ldc2_w 8164109008083438482
      // 8b: lload 2
      // 8c: pop2
      // 8d: pop2
      // 8e: getstatic org/rusherhack/client/C_D4316F.π Lorg/rusherhack/client/C_D4316F;
      // 91: ldc2_w 8164554330700172333
      // 94: lload 2
      // 95: pop2
      // 96: pop2
      // 97: invokevirtual org/rusherhack/client/C_D4316F.Ĥ ()Lorg/rusherhack/client/impl/C_9A59AA;
      // 9a: aload 0
      // 9b: ldc2_w 8164921095557466694
      // 9e: lload 2
      // 9f: pop2
      // a0: pop2
      // a1: checkcast org/rusherhack/core/interfaces/IReferenceable
      // a4: invokevirtual org/rusherhack/client/impl/C_9A59AA.register (Lorg/rusherhack/core/interfaces/IReferenceable;)V
      // a7: return
   }

   @Subscribe
   private void х(EventRusherHack$PostInit var1) {
      long var2 = a ^ 15656851175374L;
      long var10000 = -6153983117630741517L;
      int var10 = կ();
      long var10002 = -6156158987540451081L;
      List var10001 = this.ҽ();
      var10002 = -6159545480872442320L;
      Iterator var9 = var10001.iterator();
      int var4 = var10;

      while (true) {
         long var15 = -6155650307440420204L;
         if (!var9.hasNext()) {
            break;
         }

         long var16 = -6152831102248082786L;
         IModule var7;
         IModule var11 = var7 = (IModule)var9.next();

         label28: {
            try {
               if (var4 == 0) {
                  break label28;
               }

               if (!(var11 instanceof Module)) {
                  continue;
               }
            } catch (class_151 var6) {
               long var17 = -6153876971328056106L;
               throw a(var6);
            }

            var11 = var7;
         }

         Module var12 = (Module)var11;
         long var18 = -6153730810404311689L;
         AbstractCommand var8;
         if ((var8 = var12.createCommand()) != null) {
            var10000 = -6152318154901254080L;
            long var19 = -6159089133678090226L;
            C_6C712C var14 = C_D4316F.π.ü();
            var10002 = -6152062484448419997L;
            var14.registerFeature(var8);
            if (var4 == 0) {
               break;
            }
         }
      }
   }

   public List<File> Û() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_C0940A.a J
      // 03: ldc2_w 3917856510717
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 6
      // 0b: ldc2_w -3482134421284843818
      // 0e: lload 1
      // 0f: pop2
      // 10: pop2
      // 11: invokestatic org/rusherhack/client/impl/C_C0940A.ς ()I
      // 14: new java/util/ArrayList
      // 17: dup
      // 18: invokespecial java/util/ArrayList.<init> ()V
      // 1b: astore 4
      // 1d: ldc2_w -3482052514189331994
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: getstatic org/rusherhack/client/impl/Module_A8B988.Ő Ljava/io/File;
      // 26: ldc2_w -3479540312026341160
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual java/io/File.listFiles ()[Ljava/io/File;
      // 2f: dup
      // 30: astore 8
      // 32: arraylength
      // 33: istore 7
      // 35: istore 3
      // 36: bipush 3
      // 37: bipush 2
      // 38: ishr
      // 39: bipush 1
      // 3a: dup
      // 3b: pop2
      // 3c: dup
      // 3d: istore 0
      // 3e: iload 7
      // 40: if_icmpge f8
      // 43: aload 8
      // 45: iload 0
      // 46: aaload
      // 47: dup
      // 48: astore 5
      // 4a: ldc2_w -3485372952922889702
      // 4d: lload 1
      // 4e: pop2
      // 4f: pop2
      // 50: invokevirtual java/io/File.isDirectory ()Z
      // 53: iload 3
      // 54: ifne f5
      // 57: ifne f1
      // 5a: goto 6a
      // 5d: ldc2_w -3482966059211312667
      // 60: lload 1
      // 61: pop2
      // 62: pop2
      // 63: checkcast net/minecraft/class_151
      // 66: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 69: athrow
      // 6a: aload 5
      // 6c: ldc2_w -3479872717253228124
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: invokevirtual java/io/File.getName ()Ljava/lang/String;
      // 75: sipush 30533
      // 78: ldc2_w 8383471631970896819
      // 7b: lload 1
      // 7c: lxor
      // 7d: pop2
      // 7e: pop
      // 7f: ldc "l[1^,"
      // 81: ldc2_w -3483425293925793238
      // 84: lload 1
      // 85: pop2
      // 86: pop2
      // 87: checkcast java/lang/String
      // 8a: ldc2_w -3479906791475812380
      // 8d: lload 1
      // 8e: pop2
      // 8f: pop2
      // 90: checkcast java/lang/String
      // 93: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 96: iload 3
      // 97: ifne f0
      // 9a: goto aa
      // 9d: ldc2_w -3482966059211312667
      // a0: lload 1
      // a1: pop2
      // a2: pop2
      // a3: checkcast net/minecraft/class_151
      // a6: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a9: athrow
      // aa: ifne d1
      // ad: goto bd
      // b0: ldc2_w -3482966059211312667
      // b3: lload 1
      // b4: pop2
      // b5: pop2
      // b6: checkcast net/minecraft/class_151
      // b9: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // bc: athrow
      // bd: iload 3
      // be: ifeq f1
      // c1: goto d1
      // c4: ldc2_w -3482966059211312667
      // c7: lload 1
      // c8: pop2
      // c9: pop2
      // ca: checkcast net/minecraft/class_151
      // cd: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d0: athrow
      // d1: aload 4
      // d3: aload 5
      // d5: ldc2_w -3484935002352654214
      // d8: lload 1
      // d9: pop2
      // da: pop2
      // db: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // e0: goto f0
      // e3: ldc2_w -3482966059211312667
      // e6: lload 1
      // e7: pop2
      // e8: pop2
      // e9: checkcast net/minecraft/class_151
      // ec: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // ef: athrow
      // f0: pop
      // f1: iinc 0 1
      // f4: iload 0
      // f5: goto 3e
      // f8: aload 4
      // fa: areturn
   }

   public void Ƕ(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_C0940A.a J
      // 003: ldc2_w 20324524186315
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -8675365694255053088
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_C0940A.ς ()I
      // 011: istore 5
      // 013: aload 0
      // 014: astore 6
      // 016: sipush 30042
      // 019: ldc2_w 4433658923756700059
      // 01c: lload 3
      // 01d: lxor
      // 01e: pop2
      // 01f: pop
      // 020: ldc_w "modules"
      // 023: ldc2_w -8682331828559123413
      // 026: lload 3
      // 027: pop2
      // 028: pop2
      // 029: checkcast java/lang/String
      // 02c: aload 1
      // 02d: ldc2_w -8677579334403515480
      // 030: lload 3
      // 031: invokedynamic ç (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/config/JsonConfiguration; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 036: dup
      // 037: astore 0
      // 038: ldc2_w -8676484767231157593
      // 03b: lload 3
      // 03c: invokedynamic â (Ljava/lang/Object;JJ)Ljava/io/File; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 041: ldc2_w -8674926253202296735
      // 044: lload 3
      // 045: pop2
      // 046: pop2
      // 047: invokevirtual java/io/File.exists ()Z
      // 04a: iload 5
      // 04c: ifne 07f
      // 04f: ifne 07e
      // 052: goto 062
      // 055: ldc2_w -8675035423949522477
      // 058: lload 3
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast net/minecraft/class_151
      // 05e: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 061: athrow
      // 062: aload 0
      // 063: aload 6
      // 065: ldc2_w -8682820905559115303
      // 068: lload 3
      // 069: invokedynamic â (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 06e: goto 07e
      // 071: ldc2_w -8675035423949522477
      // 074: lload 3
      // 075: pop2
      // 076: pop2
      // 077: checkcast net/minecraft/class_151
      // 07a: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 07d: athrow
      // 07e: iload 2
      // 07f: iload 5
      // 081: ifne 15f
      // 084: ifeq 0de
      // 087: goto 097
      // 08a: ldc2_w -8675035423949522477
      // 08d: lload 3
      // 08e: pop2
      // 08f: pop2
      // 090: checkcast net/minecraft/class_151
      // 093: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 096: athrow
      // 097: ldc2_w -8675182488841437883
      // 09a: lload 3
      // 09b: invokedynamic q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a0: ldc2_w -8676056597462825591
      // 0a3: lload 3
      // 0a4: invokedynamic â (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0a9: ldc2_w -8675182488841437883
      // 0ac: lload 3
      // 0ad: invokedynamic q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b2: ldc2_w -8676056597462825591
      // 0b5: lload 3
      // 0b6: invokedynamic â (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bb: ldc2_w -8681999216147237914
      // 0be: lload 3
      // 0bf: invokedynamic â (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E4830C; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c4: ldc2_w -8674297052044164082
      // 0c7: lload 3
      // 0c8: invokedynamic â (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: pop
      // 0ce: goto 0de
      // 0d1: ldc2_w -8675035423949522477
      // 0d4: lload 3
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: checkcast net/minecraft/class_151
      // 0da: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0dd: athrow
      // 0de: ldc2_w -8675182488841437883
      // 0e1: lload 3
      // 0e2: invokedynamic q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e7: ldc2_w -8676056597462825591
      // 0ea: lload 3
      // 0eb: invokedynamic â (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0f0: aload 6
      // 0f2: ldc2_w -8682291984376304981
      // 0f5: lload 3
      // 0f6: invokedynamic R (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/config/JsonConfiguration; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: iload 2
      // 0fc: ldc2_w -8676251471176923631
      // 0ff: lload 3
      // 100: invokedynamic â (Ljava/lang/Object;Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 105: aload 6
      // 107: aload 0
      // 108: ldc2_w -8682291984376304981
      // 10b: lload 3
      // 10c: invokedynamic i (Ljava/lang/Object;Lorg/rusherhack/client/api/config/JsonConfiguration;JJ)V bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 111: ldc2_w -8675182488841437883
      // 114: lload 3
      // 115: invokedynamic q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11a: ldc2_w -8676056597462825591
      // 11d: lload 3
      // 11e: invokedynamic â (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: aload 6
      // 125: ldc2_w -8682291984376304981
      // 128: lload 3
      // 129: invokedynamic R (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/config/JsonConfiguration; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12e: aload 6
      // 130: ldc2_w -8677764139050909567
      // 133: lload 3
      // 134: invokedynamic â (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 139: ldc2_w -8675182488841437883
      // 13c: lload 3
      // 13d: invokedynamic q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 142: ldc2_w -8676056597462825591
      // 145: lload 3
      // 146: invokedynamic â (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 14b: aload 6
      // 14d: ldc2_w -8682291984376304981
      // 150: lload 3
      // 151: invokedynamic R (Ljava/lang/Object;JJ)Lorg/rusherhack/client/api/config/JsonConfiguration; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 156: ldc2_w -8674698530561883836
      // 159: lload 3
      // 15a: invokedynamic â (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15f: ldc2_w -8675182488841437883
      // 162: lload 3
      // 163: invokedynamic q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 168: ldc2_w -8676056597462825591
      // 16b: lload 3
      // 16c: invokedynamic â (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 171: ldc2_w -8675182488841437883
      // 174: lload 3
      // 175: invokedynamic q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 17a: ldc2_w -8676056597462825591
      // 17d: lload 3
      // 17e: invokedynamic â (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_75C6FC; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 183: ldc2_w -8681999216147237914
      // 186: lload 3
      // 187: invokedynamic â (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_E4830C; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 18c: ldc2_w -8674698530561883836
      // 18f: lload 3
      // 190: invokedynamic â (Ljava/lang/Object;Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 195: ldc2_w -8675182488841437883
      // 198: lload 3
      // 199: invokedynamic q (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19e: ldc2_w -8681624719650391487
      // 1a1: lload 3
      // 1a2: invokedynamic â (Ljava/lang/Object;JJ)Lorg/rusherhack/client/C_B639B7; bsm=org/rusherhack/client/impl/C_C0940A.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a7: aload 1
      // 1a8: ldc2_w -8675568755113487700
      // 1ab: lload 3
      // 1ac: pop2
      // 1ad: pop2
      // 1ae: checkcast java/lang/String
      // 1b1: invokevirtual org/rusherhack/client/C_B639B7.Ŀ (Ljava/lang/String;)V
      // 1b4: pop2
      // 1b5: invokedynamic run ()Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, org/rusherhack/client/impl/C_C0940A.lambda$setProfile$1 ()V, ()V ]
      // 1ba: ldc2_w -8677202185320108067
      // 1bd: lload 3
      // 1be: pop2
      // 1bf: pop2
      // 1c0: checkcast java/lang/Runnable
      // 1c3: invokestatic org/rusherhack/client/api/RusherHackAPI.schedule (Ljava/lang/Runnable;)V
      // 1c6: ldc2_w -8674521828968165290
      // 1c9: lload 3
      // 1ca: pop2
      // 1cb: pop2
      // 1cc: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // 1cf: ifne 1f0
      // 1d2: iinc 5 1
      // 1d5: iload 5
      // 1d7: ldc2_w -8677451387643363773
      // 1da: lload 3
      // 1db: pop2
      // 1dc: pop2
      // 1dd: invokestatic org/rusherhack/client/impl/C_C0940A.ɚ (I)V
      // 1e0: goto 1f0
      // 1e3: ldc2_w -8675035423949522477
      // 1e6: lload 3
      // 1e7: pop2
      // 1e8: pop2
      // 1e9: checkcast net/minecraft/class_151
      // 1ec: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1ef: athrow
      // 1f0: return
   }

   public boolean О(IModule var1) {
      long var2 = a ^ 138142822087284L;
      long var10001 = 7433019122942518247L;
      long var10002 = 7433604081600840590L;
      return this.О.contains(var1);
   }

   public JsonElement ϕ() {
      long var1 = a ^ 49960547250483L;
      long var10000 = 3199116735164245262L;
      int var9 = կ();
      JsonArray var4 = new JsonArray();
      int var3 = var9;
      long var10001 = 3204522234268557111L;
      var10001 = 3204809523669418189L;
      Iterator var8;
      Iterator var10 = var8 = this.Ą.iterator();

      while (true) {
         var10001 = 3201953670054534249L;
         if (!var10.hasNext()) {
            var11 = var4;
            break;
         }

         var10001 = 3198087877957362787L;
         IModule var6 = (IModule)var8.next();

         try {
            var11 = var4;
            if (var3 == 0) {
               break;
            }

            long var10002 = 3204672553784652039L;
            JsonElement var16 = (JsonElement)var6.serialize();
            var10002 = 3205392327741624118L;
            var4.add(var16);
            var10 = var8;
         } catch (class_151 var7) {
            var10001 = 3198728033622970923L;
            throw a(var7);
         }
      }

      return var11;
   }

   public List<IModule> ҽ() {
      long var1 = a ^ 76597084924128L;
      long var10001 = 8479107273456174820L;
      return this.Ą;
   }

   private void Ӆ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_C0940A.a J
      // 003: ldc2_w 6178198808403
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -5043187985915151496
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_C0940A.ς ()I
      // 011: istore 3
      // 012: ldc2_w -5036942171291295920
      // 015: lload 1
      // 016: pop2
      // 017: pop2
      // 018: getstatic org/rusherhack/client/C_D4316F.ծ Z
      // 01b: iload 3
      // 01c: ifne 062
      // 01f: ifeq 059
      // 022: goto 032
      // 025: ldc2_w -5042902535327857589
      // 028: lload 1
      // 029: pop2
      // 02a: pop2
      // 02b: checkcast net/minecraft/class_151
      // 02e: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 031: athrow
      // 032: new org/rusherhack/client/impl/Module_14C56F
      // 035: aload 0
      // 036: dup_x1
      // 037: dup
      // 038: pop2
      // 039: dup
      // 03a: invokespecial org/rusherhack/client/impl/Module_14C56F.<init> ()V
      // 03d: ldc2_w -5040259568785000140
      // 040: lload 1
      // 041: pop2
      // 042: pop2
      // 043: checkcast org/rusherhack/client/api/feature/module/IModule
      // 046: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 049: goto 059
      // 04c: ldc2_w -5042902535327857589
      // 04f: lload 1
      // 050: pop2
      // 051: pop2
      // 052: checkcast net/minecraft/class_151
      // 055: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 058: athrow
      // 059: ldc2_w -5040484282815344002
      // 05c: lload 1
      // 05d: pop2
      // 05e: pop2
      // 05f: getstatic org/rusherhack/client/C_D4316F.Ƴ Z
      // 062: iload 3
      // 063: ifne 4c9
      // 066: ifeq 0a0
      // 069: goto 079
      // 06c: ldc2_w -5042902535327857589
      // 06f: lload 1
      // 070: pop2
      // 071: pop2
      // 072: checkcast net/minecraft/class_151
      // 075: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 078: athrow
      // 079: new org/rusherhack/client/impl/Module_D75BB4
      // 07c: aload 0
      // 07d: dup_x1
      // 07e: dup
      // 07f: pop2
      // 080: dup
      // 081: invokespecial org/rusherhack/client/impl/Module_D75BB4.<init> ()V
      // 084: ldc2_w -5040259568785000140
      // 087: lload 1
      // 088: pop2
      // 089: pop2
      // 08a: checkcast org/rusherhack/client/api/feature/module/IModule
      // 08d: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 090: goto 0a0
      // 093: ldc2_w -5042902535327857589
      // 096: lload 1
      // 097: pop2
      // 098: pop2
      // 099: checkcast net/minecraft/class_151
      // 09c: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09f: athrow
      // 0a0: aload 0
      // 0a1: dup
      // 0a2: dup2
      // 0a3: dup2
      // 0a4: dup2
      // 0a5: dup2
      // 0a6: dup2
      // 0a7: dup2
      // 0a8: dup2
      // 0a9: dup2
      // 0aa: dup2
      // 0ab: dup2
      // 0ac: dup2
      // 0ad: dup2
      // 0ae: dup2
      // 0af: dup2
      // 0b0: dup2
      // 0b1: dup2
      // 0b2: dup2
      // 0b3: dup2
      // 0b4: dup2
      // 0b5: dup2
      // 0b6: dup2
      // 0b7: dup2
      // 0b8: new org/rusherhack/client/impl/Module_A8B988
      // 0bb: dup
      // 0bc: invokespecial org/rusherhack/client/impl/Module_A8B988.<init> ()V
      // 0bf: ldc2_w -5040259568785000140
      // 0c2: lload 1
      // 0c3: pop2
      // 0c4: pop2
      // 0c5: checkcast org/rusherhack/client/api/feature/module/IModule
      // 0c8: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 0cb: new org/rusherhack/client/impl/Module_84B487
      // 0ce: aload 0
      // 0cf: dup_x2
      // 0d0: dup
      // 0d1: pop2
      // 0d2: dup
      // 0d3: invokespecial org/rusherhack/client/impl/Module_84B487.<init> ()V
      // 0d6: ldc2_w -5040259568785000140
      // 0d9: lload 1
      // 0da: pop2
      // 0db: pop2
      // 0dc: checkcast org/rusherhack/client/api/feature/module/IModule
      // 0df: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 0e2: new org/rusherhack/client/impl/Module_03F45A
      // 0e5: aload 0
      // 0e6: dup
      // 0e7: pop2
      // 0e8: dup
      // 0e9: invokespecial org/rusherhack/client/impl/Module_03F45A.<init> ()V
      // 0ec: ldc2_w -5040259568785000140
      // 0ef: lload 1
      // 0f0: pop2
      // 0f1: pop2
      // 0f2: checkcast org/rusherhack/client/api/feature/module/IModule
      // 0f5: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 0f8: new org/rusherhack/client/impl/Module_653C6C
      // 0fb: aload 0
      // 0fc: dup
      // 0fd: pop2
      // 0fe: dup
      // 0ff: invokespecial org/rusherhack/client/impl/Module_653C6C.<init> ()V
      // 102: ldc2_w -5040259568785000140
      // 105: lload 1
      // 106: pop2
      // 107: pop2
      // 108: checkcast org/rusherhack/client/api/feature/module/IModule
      // 10b: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 10e: new org/rusherhack/client/impl/Module_6E4AC5
      // 111: aload 0
      // 112: dup
      // 113: pop2
      // 114: dup
      // 115: invokespecial org/rusherhack/client/impl/Module_6E4AC5.<init> ()V
      // 118: ldc2_w -5040259568785000140
      // 11b: lload 1
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast org/rusherhack/client/api/feature/module/IModule
      // 121: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 124: new org/rusherhack/client/impl/Module_78B2C1
      // 127: aload 0
      // 128: dup
      // 129: pop2
      // 12a: dup
      // 12b: invokespecial org/rusherhack/client/impl/Module_78B2C1.<init> ()V
      // 12e: ldc2_w -5040259568785000140
      // 131: lload 1
      // 132: pop2
      // 133: pop2
      // 134: checkcast org/rusherhack/client/api/feature/module/IModule
      // 137: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 13a: new org/rusherhack/client/impl/Module_704912
      // 13d: aload 0
      // 13e: dup
      // 13f: pop2
      // 140: dup
      // 141: invokespecial org/rusherhack/client/impl/Module_704912.<init> ()V
      // 144: ldc2_w -5040259568785000140
      // 147: lload 1
      // 148: pop2
      // 149: pop2
      // 14a: checkcast org/rusherhack/client/api/feature/module/IModule
      // 14d: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 150: new org/rusherhack/client/impl/Module_2F0796
      // 153: aload 0
      // 154: dup
      // 155: pop2
      // 156: dup
      // 157: invokespecial org/rusherhack/client/impl/Module_2F0796.<init> ()V
      // 15a: ldc2_w -5040259568785000140
      // 15d: lload 1
      // 15e: pop2
      // 15f: pop2
      // 160: checkcast org/rusherhack/client/api/feature/module/IModule
      // 163: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 166: new org/rusherhack/client/impl/Module_A04050
      // 169: aload 0
      // 16a: dup
      // 16b: pop2
      // 16c: dup
      // 16d: invokespecial org/rusherhack/client/impl/Module_A04050.<init> ()V
      // 170: ldc2_w -5040259568785000140
      // 173: lload 1
      // 174: pop2
      // 175: pop2
      // 176: checkcast org/rusherhack/client/api/feature/module/IModule
      // 179: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 17c: new org/rusherhack/client/impl/Module_A06682
      // 17f: aload 0
      // 180: dup
      // 181: pop2
      // 182: dup
      // 183: invokespecial org/rusherhack/client/impl/Module_A06682.<init> ()V
      // 186: ldc2_w -5040259568785000140
      // 189: lload 1
      // 18a: pop2
      // 18b: pop2
      // 18c: checkcast org/rusherhack/client/api/feature/module/IModule
      // 18f: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 192: new org/rusherhack/client/impl/Module_7CFFA3
      // 195: aload 0
      // 196: dup
      // 197: pop2
      // 198: dup
      // 199: invokespecial org/rusherhack/client/impl/Module_7CFFA3.<init> ()V
      // 19c: ldc2_w -5040259568785000140
      // 19f: lload 1
      // 1a0: pop2
      // 1a1: pop2
      // 1a2: checkcast org/rusherhack/client/api/feature/module/IModule
      // 1a5: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 1a8: new org/rusherhack/client/impl/Module_C30314
      // 1ab: aload 0
      // 1ac: dup
      // 1ad: pop2
      // 1ae: dup
      // 1af: invokespecial org/rusherhack/client/impl/Module_C30314.<init> ()V
      // 1b2: ldc2_w -5040259568785000140
      // 1b5: lload 1
      // 1b6: pop2
      // 1b7: pop2
      // 1b8: checkcast org/rusherhack/client/api/feature/module/IModule
      // 1bb: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 1be: new org/rusherhack/client/impl/Module_D18B59
      // 1c1: aload 0
      // 1c2: dup
      // 1c3: pop2
      // 1c4: dup
      // 1c5: invokespecial org/rusherhack/client/impl/Module_D18B59.<init> ()V
      // 1c8: ldc2_w -5040259568785000140
      // 1cb: lload 1
      // 1cc: pop2
      // 1cd: pop2
      // 1ce: checkcast org/rusherhack/client/api/feature/module/IModule
      // 1d1: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 1d4: new org/rusherhack/client/impl/Module_94718C
      // 1d7: aload 0
      // 1d8: dup
      // 1d9: pop2
      // 1da: dup
      // 1db: invokespecial org/rusherhack/client/impl/Module_94718C.<init> ()V
      // 1de: ldc2_w -5040259568785000140
      // 1e1: lload 1
      // 1e2: pop2
      // 1e3: pop2
      // 1e4: checkcast org/rusherhack/client/api/feature/module/IModule
      // 1e7: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 1ea: new org/rusherhack/client/impl/Module_8131F5
      // 1ed: aload 0
      // 1ee: dup
      // 1ef: pop2
      // 1f0: dup
      // 1f1: invokespecial org/rusherhack/client/impl/Module_8131F5.<init> ()V
      // 1f4: ldc2_w -5040259568785000140
      // 1f7: lload 1
      // 1f8: pop2
      // 1f9: pop2
      // 1fa: checkcast org/rusherhack/client/api/feature/module/IModule
      // 1fd: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 200: new org/rusherhack/client/impl/Module_AEAE70
      // 203: aload 0
      // 204: dup
      // 205: pop2
      // 206: dup
      // 207: invokespecial org/rusherhack/client/impl/Module_AEAE70.<init> ()V
      // 20a: ldc2_w -5040259568785000140
      // 20d: lload 1
      // 20e: pop2
      // 20f: pop2
      // 210: checkcast org/rusherhack/client/api/feature/module/IModule
      // 213: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 216: new org/rusherhack/client/impl/Module_FC9C2F
      // 219: aload 0
      // 21a: dup
      // 21b: pop2
      // 21c: dup
      // 21d: invokespecial org/rusherhack/client/impl/Module_FC9C2F.<init> ()V
      // 220: ldc2_w -5040259568785000140
      // 223: lload 1
      // 224: pop2
      // 225: pop2
      // 226: checkcast org/rusherhack/client/api/feature/module/IModule
      // 229: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 22c: new org/rusherhack/client/impl/Module_77BB41
      // 22f: aload 0
      // 230: dup
      // 231: pop2
      // 232: dup
      // 233: invokespecial org/rusherhack/client/impl/Module_77BB41.<init> ()V
      // 236: ldc2_w -5040259568785000140
      // 239: lload 1
      // 23a: pop2
      // 23b: pop2
      // 23c: checkcast org/rusherhack/client/api/feature/module/IModule
      // 23f: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 242: new org/rusherhack/client/impl/Module_EE8105
      // 245: aload 0
      // 246: dup
      // 247: pop2
      // 248: dup
      // 249: invokespecial org/rusherhack/client/impl/Module_EE8105.<init> ()V
      // 24c: ldc2_w -5040259568785000140
      // 24f: lload 1
      // 250: pop2
      // 251: pop2
      // 252: checkcast org/rusherhack/client/api/feature/module/IModule
      // 255: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 258: new org/rusherhack/client/impl/Module_DDD435
      // 25b: aload 0
      // 25c: dup
      // 25d: pop2
      // 25e: dup
      // 25f: invokespecial org/rusherhack/client/impl/Module_DDD435.<init> ()V
      // 262: ldc2_w -5040259568785000140
      // 265: lload 1
      // 266: pop2
      // 267: pop2
      // 268: checkcast org/rusherhack/client/api/feature/module/IModule
      // 26b: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 26e: new org/rusherhack/client/impl/Module_228DA0
      // 271: aload 0
      // 272: dup
      // 273: pop2
      // 274: dup
      // 275: invokespecial org/rusherhack/client/impl/Module_228DA0.<init> ()V
      // 278: ldc2_w -5040259568785000140
      // 27b: lload 1
      // 27c: pop2
      // 27d: pop2
      // 27e: checkcast org/rusherhack/client/api/feature/module/IModule
      // 281: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 284: new org/rusherhack/client/impl/Module_57C1BC
      // 287: aload 0
      // 288: dup
      // 289: pop2
      // 28a: dup
      // 28b: invokespecial org/rusherhack/client/impl/Module_57C1BC.<init> ()V
      // 28e: ldc2_w -5040259568785000140
      // 291: lload 1
      // 292: pop2
      // 293: pop2
      // 294: checkcast org/rusherhack/client/api/feature/module/IModule
      // 297: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 29a: new org/rusherhack/client/impl/Module_DF8A46
      // 29d: aload 0
      // 29e: dup
      // 29f: pop2
      // 2a0: dup
      // 2a1: invokespecial org/rusherhack/client/impl/Module_DF8A46.<init> ()V
      // 2a4: ldc2_w -5040259568785000140
      // 2a7: lload 1
      // 2a8: pop2
      // 2a9: pop2
      // 2aa: checkcast org/rusherhack/client/api/feature/module/IModule
      // 2ad: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 2b0: new org/rusherhack/client/impl/Module_AB1B82
      // 2b3: aload 0
      // 2b4: dup
      // 2b5: pop2
      // 2b6: dup
      // 2b7: invokespecial org/rusherhack/client/impl/Module_AB1B82.<init> ()V
      // 2ba: ldc2_w -5040259568785000140
      // 2bd: lload 1
      // 2be: pop2
      // 2bf: pop2
      // 2c0: checkcast org/rusherhack/client/api/feature/module/IModule
      // 2c3: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 2c6: new org/rusherhack/client/impl/Module_89004C
      // 2c9: aload 0
      // 2ca: dup
      // 2cb: pop2
      // 2cc: dup
      // 2cd: invokespecial org/rusherhack/client/impl/Module_89004C.<init> ()V
      // 2d0: ldc2_w -5040259568785000140
      // 2d3: lload 1
      // 2d4: pop2
      // 2d5: pop2
      // 2d6: checkcast org/rusherhack/client/api/feature/module/IModule
      // 2d9: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 2dc: new org/rusherhack/client/impl/Module_A8CD24
      // 2df: aload 0
      // 2e0: dup
      // 2e1: pop2
      // 2e2: dup
      // 2e3: invokespecial org/rusherhack/client/impl/Module_A8CD24.<init> ()V
      // 2e6: ldc2_w -5040259568785000140
      // 2e9: lload 1
      // 2ea: pop2
      // 2eb: pop2
      // 2ec: checkcast org/rusherhack/client/api/feature/module/IModule
      // 2ef: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 2f2: new org/rusherhack/client/impl/Module_BA5656
      // 2f5: aload 0
      // 2f6: dup
      // 2f7: pop2
      // 2f8: dup
      // 2f9: invokespecial org/rusherhack/client/impl/Module_BA5656.<init> ()V
      // 2fc: ldc2_w -5040259568785000140
      // 2ff: lload 1
      // 300: pop2
      // 301: pop2
      // 302: checkcast org/rusherhack/client/api/feature/module/IModule
      // 305: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 308: new org/rusherhack/client/impl/Module_46A647
      // 30b: aload 0
      // 30c: dup
      // 30d: pop2
      // 30e: dup
      // 30f: invokespecial org/rusherhack/client/impl/Module_46A647.<init> ()V
      // 312: ldc2_w -5040259568785000140
      // 315: lload 1
      // 316: pop2
      // 317: pop2
      // 318: checkcast org/rusherhack/client/api/feature/module/IModule
      // 31b: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 31e: new org/rusherhack/client/impl/Module_3CE849
      // 321: aload 0
      // 322: dup
      // 323: pop2
      // 324: dup
      // 325: invokespecial org/rusherhack/client/impl/Module_3CE849.<init> ()V
      // 328: ldc2_w -5040259568785000140
      // 32b: lload 1
      // 32c: pop2
      // 32d: pop2
      // 32e: checkcast org/rusherhack/client/api/feature/module/IModule
      // 331: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 334: new org/rusherhack/client/impl/Module_03EAC8
      // 337: aload 0
      // 338: dup
      // 339: pop2
      // 33a: dup
      // 33b: invokespecial org/rusherhack/client/impl/Module_03EAC8.<init> ()V
      // 33e: ldc2_w -5040259568785000140
      // 341: lload 1
      // 342: pop2
      // 343: pop2
      // 344: checkcast org/rusherhack/client/api/feature/module/IModule
      // 347: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 34a: new org/rusherhack/client/impl/Module_4E234A
      // 34d: aload 0
      // 34e: dup
      // 34f: pop2
      // 350: dup
      // 351: invokespecial org/rusherhack/client/impl/Module_4E234A.<init> ()V
      // 354: ldc2_w -5040259568785000140
      // 357: lload 1
      // 358: pop2
      // 359: pop2
      // 35a: checkcast org/rusherhack/client/api/feature/module/IModule
      // 35d: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 360: new org/rusherhack/client/impl/Module_D2017B
      // 363: aload 0
      // 364: dup
      // 365: pop2
      // 366: dup
      // 367: invokespecial org/rusherhack/client/impl/Module_D2017B.<init> ()V
      // 36a: ldc2_w -5040259568785000140
      // 36d: lload 1
      // 36e: pop2
      // 36f: pop2
      // 370: checkcast org/rusherhack/client/api/feature/module/IModule
      // 373: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 376: new org/rusherhack/client/impl/Module_20654F
      // 379: aload 0
      // 37a: dup
      // 37b: pop2
      // 37c: dup
      // 37d: invokespecial org/rusherhack/client/impl/Module_20654F.<init> ()V
      // 380: ldc2_w -5040259568785000140
      // 383: lload 1
      // 384: pop2
      // 385: pop2
      // 386: checkcast org/rusherhack/client/api/feature/module/IModule
      // 389: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 38c: new org/rusherhack/client/impl/Module_2A52DB
      // 38f: aload 0
      // 390: dup
      // 391: pop2
      // 392: dup
      // 393: invokespecial org/rusherhack/client/impl/Module_2A52DB.<init> ()V
      // 396: ldc2_w -5040259568785000140
      // 399: lload 1
      // 39a: pop2
      // 39b: pop2
      // 39c: checkcast org/rusherhack/client/api/feature/module/IModule
      // 39f: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 3a2: new org/rusherhack/client/impl/Module_5F62B0
      // 3a5: aload 0
      // 3a6: dup
      // 3a7: pop2
      // 3a8: dup
      // 3a9: invokespecial org/rusherhack/client/impl/Module_5F62B0.<init> ()V
      // 3ac: ldc2_w -5040259568785000140
      // 3af: lload 1
      // 3b0: pop2
      // 3b1: pop2
      // 3b2: checkcast org/rusherhack/client/api/feature/module/IModule
      // 3b5: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 3b8: new org/rusherhack/client/impl/Module_9862F5
      // 3bb: aload 0
      // 3bc: dup
      // 3bd: pop2
      // 3be: dup
      // 3bf: invokespecial org/rusherhack/client/impl/Module_9862F5.<init> ()V
      // 3c2: ldc2_w -5040259568785000140
      // 3c5: lload 1
      // 3c6: pop2
      // 3c7: pop2
      // 3c8: checkcast org/rusherhack/client/api/feature/module/IModule
      // 3cb: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 3ce: new org/rusherhack/client/impl/Module_82CD12
      // 3d1: aload 0
      // 3d2: dup
      // 3d3: pop2
      // 3d4: dup
      // 3d5: invokespecial org/rusherhack/client/impl/Module_82CD12.<init> ()V
      // 3d8: ldc2_w -5040259568785000140
      // 3db: lload 1
      // 3dc: pop2
      // 3dd: pop2
      // 3de: checkcast org/rusherhack/client/api/feature/module/IModule
      // 3e1: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 3e4: new org/rusherhack/client/impl/Module_6775C7
      // 3e7: aload 0
      // 3e8: dup
      // 3e9: pop2
      // 3ea: dup
      // 3eb: invokespecial org/rusherhack/client/impl/Module_6775C7.<init> ()V
      // 3ee: ldc2_w -5040259568785000140
      // 3f1: lload 1
      // 3f2: pop2
      // 3f3: pop2
      // 3f4: checkcast org/rusherhack/client/api/feature/module/IModule
      // 3f7: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 3fa: new org/rusherhack/client/impl/Module_05252A
      // 3fd: aload 0
      // 3fe: dup
      // 3ff: pop2
      // 400: dup
      // 401: invokespecial org/rusherhack/client/impl/Module_05252A.<init> ()V
      // 404: ldc2_w -5040259568785000140
      // 407: lload 1
      // 408: pop2
      // 409: pop2
      // 40a: checkcast org/rusherhack/client/api/feature/module/IModule
      // 40d: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 410: new org/rusherhack/client/impl/Module_C08946
      // 413: aload 0
      // 414: dup
      // 415: pop2
      // 416: dup
      // 417: invokespecial org/rusherhack/client/impl/Module_C08946.<init> ()V
      // 41a: ldc2_w -5040259568785000140
      // 41d: lload 1
      // 41e: pop2
      // 41f: pop2
      // 420: checkcast org/rusherhack/client/api/feature/module/IModule
      // 423: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 426: new org/rusherhack/client/impl/Module_D55077
      // 429: aload 0
      // 42a: dup
      // 42b: pop2
      // 42c: dup
      // 42d: invokespecial org/rusherhack/client/impl/Module_D55077.<init> ()V
      // 430: ldc2_w -5040259568785000140
      // 433: lload 1
      // 434: pop2
      // 435: pop2
      // 436: checkcast org/rusherhack/client/api/feature/module/IModule
      // 439: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 43c: new org/rusherhack/client/impl/Module_2B0DD0
      // 43f: aload 0
      // 440: dup
      // 441: pop2
      // 442: dup
      // 443: invokespecial org/rusherhack/client/impl/Module_2B0DD0.<init> ()V
      // 446: ldc2_w -5040259568785000140
      // 449: lload 1
      // 44a: pop2
      // 44b: pop2
      // 44c: checkcast org/rusherhack/client/api/feature/module/IModule
      // 44f: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 452: new org/rusherhack/client/impl/Module_BE0AEA
      // 455: aload 0
      // 456: dup
      // 457: pop2
      // 458: dup
      // 459: invokespecial org/rusherhack/client/impl/Module_BE0AEA.<init> ()V
      // 45c: ldc2_w -5040259568785000140
      // 45f: lload 1
      // 460: pop2
      // 461: pop2
      // 462: checkcast org/rusherhack/client/api/feature/module/IModule
      // 465: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 468: new org/rusherhack/client/impl/Module_E96276
      // 46b: aload 0
      // 46c: dup
      // 46d: pop2
      // 46e: dup
      // 46f: invokespecial org/rusherhack/client/impl/Module_E96276.<init> ()V
      // 472: ldc2_w -5040259568785000140
      // 475: lload 1
      // 476: pop2
      // 477: pop2
      // 478: checkcast org/rusherhack/client/api/feature/module/IModule
      // 47b: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 47e: new org/rusherhack/client/impl/Module_F7EF0F
      // 481: aload 0
      // 482: dup
      // 483: pop2
      // 484: dup
      // 485: invokespecial org/rusherhack/client/impl/Module_F7EF0F.<init> ()V
      // 488: ldc2_w -5040259568785000140
      // 48b: lload 1
      // 48c: pop2
      // 48d: pop2
      // 48e: checkcast org/rusherhack/client/api/feature/module/IModule
      // 491: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 494: new org/rusherhack/client/impl/Module_BE1216
      // 497: aload 0
      // 498: dup
      // 499: pop2
      // 49a: dup
      // 49b: invokespecial org/rusherhack/client/impl/Module_BE1216.<init> ()V
      // 49e: ldc2_w -5040259568785000140
      // 4a1: lload 1
      // 4a2: pop2
      // 4a3: pop2
      // 4a4: checkcast org/rusherhack/client/api/feature/module/IModule
      // 4a7: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 4aa: new org/rusherhack/client/impl/Module_53B461
      // 4ad: aload 0
      // 4ae: dup
      // 4af: pop2
      // 4b0: dup
      // 4b1: invokespecial org/rusherhack/client/impl/Module_53B461.<init> ()V
      // 4b4: ldc2_w -5040259568785000140
      // 4b7: lload 1
      // 4b8: pop2
      // 4b9: pop2
      // 4ba: checkcast org/rusherhack/client/api/feature/module/IModule
      // 4bd: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 4c0: ldc2_w -5040484282815344002
      // 4c3: lload 1
      // 4c4: pop2
      // 4c5: pop2
      // 4c6: getstatic org/rusherhack/client/C_D4316F.Ƴ Z
      // 4c9: iload 3
      // 4ca: ifne 631
      // 4cd: ifeq 507
      // 4d0: goto 4e0
      // 4d3: ldc2_w -5042902535327857589
      // 4d6: lload 1
      // 4d7: pop2
      // 4d8: pop2
      // 4d9: checkcast net/minecraft/class_151
      // 4dc: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 4df: athrow
      // 4e0: new org/rusherhack/client/impl/Module_420DCF
      // 4e3: aload 0
      // 4e4: dup_x1
      // 4e5: dup
      // 4e6: pop2
      // 4e7: dup
      // 4e8: invokespecial org/rusherhack/client/impl/Module_420DCF.<init> ()V
      // 4eb: ldc2_w -5040259568785000140
      // 4ee: lload 1
      // 4ef: pop2
      // 4f0: pop2
      // 4f1: checkcast org/rusherhack/client/api/feature/module/IModule
      // 4f4: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 4f7: goto 507
      // 4fa: ldc2_w -5042902535327857589
      // 4fd: lload 1
      // 4fe: pop2
      // 4ff: pop2
      // 500: checkcast net/minecraft/class_151
      // 503: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 506: athrow
      // 507: aload 0
      // 508: dup
      // 509: dup_x1
      // 50a: dup2
      // 50b: dup2
      // 50c: dup2
      // 50d: dup2
      // 50e: new org/rusherhack/client/impl/Module_646CB5
      // 511: dup
      // 512: invokespecial org/rusherhack/client/impl/Module_646CB5.<init> ()V
      // 515: ldc2_w -5040259568785000140
      // 518: lload 1
      // 519: pop2
      // 51a: pop2
      // 51b: checkcast org/rusherhack/client/api/feature/module/IModule
      // 51e: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 521: new org/rusherhack/client/impl/Module_B413A4
      // 524: aload 0
      // 525: dup_x2
      // 526: dup
      // 527: pop2
      // 528: dup
      // 529: invokespecial org/rusherhack/client/impl/Module_B413A4.<init> ()V
      // 52c: ldc2_w -5040259568785000140
      // 52f: lload 1
      // 530: pop2
      // 531: pop2
      // 532: checkcast org/rusherhack/client/api/feature/module/IModule
      // 535: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 538: new org/rusherhack/client/impl/Module_2DCCF9
      // 53b: aload 0
      // 53c: dup
      // 53d: pop2
      // 53e: dup
      // 53f: invokespecial org/rusherhack/client/impl/Module_2DCCF9.<init> ()V
      // 542: ldc2_w -5040259568785000140
      // 545: lload 1
      // 546: pop2
      // 547: pop2
      // 548: checkcast org/rusherhack/client/api/feature/module/IModule
      // 54b: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 54e: new org/rusherhack/client/impl/Module_B31D24
      // 551: aload 0
      // 552: dup
      // 553: pop2
      // 554: dup
      // 555: invokespecial org/rusherhack/client/impl/Module_B31D24.<init> ()V
      // 558: ldc2_w -5040259568785000140
      // 55b: lload 1
      // 55c: pop2
      // 55d: pop2
      // 55e: checkcast org/rusherhack/client/api/feature/module/IModule
      // 561: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 564: new org/rusherhack/client/impl/Module_90E2E9
      // 567: aload 0
      // 568: dup
      // 569: pop2
      // 56a: dup
      // 56b: invokespecial org/rusherhack/client/impl/Module_90E2E9.<init> ()V
      // 56e: ldc2_w -5040259568785000140
      // 571: lload 1
      // 572: pop2
      // 573: pop2
      // 574: checkcast org/rusherhack/client/api/feature/module/IModule
      // 577: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 57a: new org/rusherhack/client/impl/Module_3DA9FF
      // 57d: aload 0
      // 57e: dup
      // 57f: pop2
      // 580: dup
      // 581: invokespecial org/rusherhack/client/impl/Module_3DA9FF.<init> ()V
      // 584: ldc2_w -5040259568785000140
      // 587: lload 1
      // 588: pop2
      // 589: pop2
      // 58a: checkcast org/rusherhack/client/api/feature/module/IModule
      // 58d: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 590: new org/rusherhack/client/impl/Module_B1E881
      // 593: aload 0
      // 594: dup
      // 595: pop2
      // 596: dup
      // 597: invokespecial org/rusherhack/client/impl/Module_B1E881.<init> ()V
      // 59a: ldc2_w -5040259568785000140
      // 59d: lload 1
      // 59e: pop2
      // 59f: pop2
      // 5a0: checkcast org/rusherhack/client/api/feature/module/IModule
      // 5a3: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 5a6: new org/rusherhack/client/impl/Module_2A3B58
      // 5a9: aload 0
      // 5aa: dup
      // 5ab: pop2
      // 5ac: dup
      // 5ad: invokespecial org/rusherhack/client/impl/Module_2A3B58.<init> ()V
      // 5b0: ldc2_w -5040259568785000140
      // 5b3: lload 1
      // 5b4: pop2
      // 5b5: pop2
      // 5b6: checkcast org/rusherhack/client/api/feature/module/IModule
      // 5b9: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 5bc: new org/rusherhack/client/impl/Module_7A6F06
      // 5bf: aload 0
      // 5c0: dup
      // 5c1: pop2
      // 5c2: dup
      // 5c3: invokespecial org/rusherhack/client/impl/Module_7A6F06.<init> ()V
      // 5c6: ldc2_w -5040259568785000140
      // 5c9: lload 1
      // 5ca: pop2
      // 5cb: pop2
      // 5cc: checkcast org/rusherhack/client/api/feature/module/IModule
      // 5cf: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 5d2: new org/rusherhack/client/impl/Module_812704
      // 5d5: aload 0
      // 5d6: dup
      // 5d7: pop2
      // 5d8: dup
      // 5d9: invokespecial org/rusherhack/client/impl/Module_812704.<init> ()V
      // 5dc: ldc2_w -5040259568785000140
      // 5df: lload 1
      // 5e0: pop2
      // 5e1: pop2
      // 5e2: checkcast org/rusherhack/client/api/feature/module/IModule
      // 5e5: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 5e8: new org/rusherhack/client/impl/Module_ADB0EF
      // 5eb: aload 0
      // 5ec: dup
      // 5ed: pop2
      // 5ee: dup
      // 5ef: invokespecial org/rusherhack/client/impl/Module_ADB0EF.<init> ()V
      // 5f2: ldc2_w -5040259568785000140
      // 5f5: lload 1
      // 5f6: pop2
      // 5f7: pop2
      // 5f8: checkcast org/rusherhack/client/api/feature/module/IModule
      // 5fb: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 5fe: new org/rusherhack/client/impl/Module_C1821F
      // 601: aload 0
      // 602: dup
      // 603: pop2
      // 604: dup
      // 605: invokespecial org/rusherhack/client/impl/Module_C1821F.<init> ()V
      // 608: ldc2_w -5040259568785000140
      // 60b: lload 1
      // 60c: pop2
      // 60d: pop2
      // 60e: checkcast org/rusherhack/client/api/feature/module/IModule
      // 611: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 614: iload 3
      // 615: ifne fa9
      // 618: ldc2_w -5040484282815344002
      // 61b: lload 1
      // 61c: pop2
      // 61d: pop2
      // 61e: getstatic org/rusherhack/client/C_D4316F.Ƴ Z
      // 621: goto 631
      // 624: ldc2_w -5042902535327857589
      // 627: lload 1
      // 628: pop2
      // 629: pop2
      // 62a: checkcast net/minecraft/class_151
      // 62d: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 630: athrow
      // 631: ifeq 65b
      // 634: new org/rusherhack/client/impl/Module_2EA83D
      // 637: aload 0
      // 638: dup_x1
      // 639: dup
      // 63a: pop2
      // 63b: dup
      // 63c: invokespecial org/rusherhack/client/impl/Module_2EA83D.<init> ()V
      // 63f: ldc2_w -5040259568785000140
      // 642: lload 1
      // 643: pop2
      // 644: pop2
      // 645: checkcast org/rusherhack/client/api/feature/module/IModule
      // 648: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 64b: goto 65b
      // 64e: ldc2_w -5042902535327857589
      // 651: lload 1
      // 652: pop2
      // 653: pop2
      // 654: checkcast net/minecraft/class_151
      // 657: invokestatic org/rusherhack/client/impl/C_C0940A.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65a: athrow
      // 65b: aload 0
      // 65c: dup
      // 65d: dup_x1
      // 65e: dup2
      // 65f: dup2
      // 660: dup2
      // 661: dup2
      // 662: dup2
      // 663: dup2
      // 664: dup2
      // 665: dup2
      // 666: dup2
      // 667: dup2
      // 668: dup2
      // 669: dup2
      // 66a: dup2
      // 66b: dup2
      // 66c: dup2
      // 66d: dup2
      // 66e: dup2
      // 66f: dup2
      // 670: dup2
      // 671: dup2
      // 672: dup2
      // 673: dup2
      // 674: dup2
      // 675: dup2
      // 676: dup2
      // 677: dup2
      // 678: dup2
      // 679: dup2
      // 67a: dup2
      // 67b: dup2
      // 67c: dup2
      // 67d: dup2
      // 67e: dup2
      // 67f: dup2
      // 680: dup2
      // 681: dup2
      // 682: dup2
      // 683: dup2
      // 684: dup2
      // 685: dup2
      // 686: dup2
      // 687: dup2
      // 688: dup2
      // 689: dup2
      // 68a: dup2
      // 68b: dup2
      // 68c: dup2
      // 68d: new org/rusherhack/client/impl/Module_8EDE0D
      // 690: dup
      // 691: invokespecial org/rusherhack/client/impl/Module_8EDE0D.<init> ()V
      // 694: ldc2_w -5040259568785000140
      // 697: lload 1
      // 698: pop2
      // 699: pop2
      // 69a: checkcast org/rusherhack/client/api/feature/module/IModule
      // 69d: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 6a0: new org/rusherhack/client/impl/Module_1091C1
      // 6a3: aload 0
      // 6a4: dup_x2
      // 6a5: dup
      // 6a6: pop2
      // 6a7: dup
      // 6a8: invokespecial org/rusherhack/client/impl/Module_1091C1.<init> ()V
      // 6ab: ldc2_w -5040259568785000140
      // 6ae: lload 1
      // 6af: pop2
      // 6b0: pop2
      // 6b1: checkcast org/rusherhack/client/api/feature/module/IModule
      // 6b4: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 6b7: new org/rusherhack/client/impl/Module_339ADB
      // 6ba: aload 0
      // 6bb: dup
      // 6bc: pop2
      // 6bd: dup
      // 6be: invokespecial org/rusherhack/client/impl/Module_339ADB.<init> ()V
      // 6c1: ldc2_w -5040259568785000140
      // 6c4: lload 1
      // 6c5: pop2
      // 6c6: pop2
      // 6c7: checkcast org/rusherhack/client/api/feature/module/IModule
      // 6ca: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 6cd: new org/rusherhack/client/impl/Module_374534
      // 6d0: aload 0
      // 6d1: dup
      // 6d2: pop2
      // 6d3: dup
      // 6d4: invokespecial org/rusherhack/client/impl/Module_374534.<init> ()V
      // 6d7: ldc2_w -5040259568785000140
      // 6da: lload 1
      // 6db: pop2
      // 6dc: pop2
      // 6dd: checkcast org/rusherhack/client/api/feature/module/IModule
      // 6e0: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 6e3: new org/rusherhack/client/impl/Module_43DA93
      // 6e6: aload 0
      // 6e7: dup
      // 6e8: pop2
      // 6e9: dup
      // 6ea: invokespecial org/rusherhack/client/impl/Module_43DA93.<init> ()V
      // 6ed: ldc2_w -5040259568785000140
      // 6f0: lload 1
      // 6f1: pop2
      // 6f2: pop2
      // 6f3: checkcast org/rusherhack/client/api/feature/module/IModule
      // 6f6: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 6f9: new org/rusherhack/client/impl/Module_1A2A56
      // 6fc: aload 0
      // 6fd: dup
      // 6fe: pop2
      // 6ff: dup
      // 700: invokespecial org/rusherhack/client/impl/Module_1A2A56.<init> ()V
      // 703: ldc2_w -5040259568785000140
      // 706: lload 1
      // 707: pop2
      // 708: pop2
      // 709: checkcast org/rusherhack/client/api/feature/module/IModule
      // 70c: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 70f: new org/rusherhack/client/impl/Module_BFD738
      // 712: aload 0
      // 713: dup
      // 714: pop2
      // 715: dup
      // 716: invokespecial org/rusherhack/client/impl/Module_BFD738.<init> ()V
      // 719: ldc2_w -5040259568785000140
      // 71c: lload 1
      // 71d: pop2
      // 71e: pop2
      // 71f: checkcast org/rusherhack/client/api/feature/module/IModule
      // 722: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 725: new org/rusherhack/client/impl/Module_0CA42A
      // 728: aload 0
      // 729: dup
      // 72a: pop2
      // 72b: dup
      // 72c: invokespecial org/rusherhack/client/impl/Module_0CA42A.<init> ()V
      // 72f: ldc2_w -5040259568785000140
      // 732: lload 1
      // 733: pop2
      // 734: pop2
      // 735: checkcast org/rusherhack/client/api/feature/module/IModule
      // 738: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 73b: new org/rusherhack/client/impl/Module_8F57E9
      // 73e: aload 0
      // 73f: dup
      // 740: pop2
      // 741: dup
      // 742: invokespecial org/rusherhack/client/impl/Module_8F57E9.<init> ()V
      // 745: ldc2_w -5040259568785000140
      // 748: lload 1
      // 749: pop2
      // 74a: pop2
      // 74b: checkcast org/rusherhack/client/api/feature/module/IModule
      // 74e: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 751: new org/rusherhack/client/impl/Module_82D0B9
      // 754: aload 0
      // 755: dup
      // 756: pop2
      // 757: dup
      // 758: invokespecial org/rusherhack/client/impl/Module_82D0B9.<init> ()V
      // 75b: ldc2_w -5040259568785000140
      // 75e: lload 1
      // 75f: pop2
      // 760: pop2
      // 761: checkcast org/rusherhack/client/api/feature/module/IModule
      // 764: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 767: new org/rusherhack/client/impl/Module_8D392C
      // 76a: aload 0
      // 76b: dup
      // 76c: pop2
      // 76d: dup
      // 76e: invokespecial org/rusherhack/client/impl/Module_8D392C.<init> ()V
      // 771: ldc2_w -5040259568785000140
      // 774: lload 1
      // 775: pop2
      // 776: pop2
      // 777: checkcast org/rusherhack/client/api/feature/module/IModule
      // 77a: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 77d: new org/rusherhack/client/impl/Module_425F2B
      // 780: aload 0
      // 781: dup
      // 782: pop2
      // 783: dup
      // 784: invokespecial org/rusherhack/client/impl/Module_425F2B.<init> ()V
      // 787: ldc2_w -5040259568785000140
      // 78a: lload 1
      // 78b: pop2
      // 78c: pop2
      // 78d: checkcast org/rusherhack/client/api/feature/module/IModule
      // 790: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 793: new org/rusherhack/client/impl/Module_3FE478
      // 796: aload 0
      // 797: dup
      // 798: pop2
      // 799: dup
      // 79a: invokespecial org/rusherhack/client/impl/Module_3FE478.<init> ()V
      // 79d: ldc2_w -5040259568785000140
      // 7a0: lload 1
      // 7a1: pop2
      // 7a2: pop2
      // 7a3: checkcast org/rusherhack/client/api/feature/module/IModule
      // 7a6: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 7a9: new org/rusherhack/client/impl/Module_17DEAA
      // 7ac: aload 0
      // 7ad: dup
      // 7ae: pop2
      // 7af: dup
      // 7b0: invokespecial org/rusherhack/client/impl/Module_17DEAA.<init> ()V
      // 7b3: ldc2_w -5040259568785000140
      // 7b6: lload 1
      // 7b7: pop2
      // 7b8: pop2
      // 7b9: checkcast org/rusherhack/client/api/feature/module/IModule
      // 7bc: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 7bf: new org/rusherhack/client/impl/Module_F69270
      // 7c2: aload 0
      // 7c3: dup
      // 7c4: pop2
      // 7c5: dup
      // 7c6: invokespecial org/rusherhack/client/impl/Module_F69270.<init> ()V
      // 7c9: ldc2_w -5040259568785000140
      // 7cc: lload 1
      // 7cd: pop2
      // 7ce: pop2
      // 7cf: checkcast org/rusherhack/client/api/feature/module/IModule
      // 7d2: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 7d5: new org/rusherhack/client/impl/Module_940F2C
      // 7d8: aload 0
      // 7d9: dup
      // 7da: pop2
      // 7db: dup
      // 7dc: invokespecial org/rusherhack/client/impl/Module_940F2C.<init> ()V
      // 7df: ldc2_w -5040259568785000140
      // 7e2: lload 1
      // 7e3: pop2
      // 7e4: pop2
      // 7e5: checkcast org/rusherhack/client/api/feature/module/IModule
      // 7e8: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 7eb: new org/rusherhack/client/impl/Module_7C0FA7
      // 7ee: aload 0
      // 7ef: dup
      // 7f0: pop2
      // 7f1: dup
      // 7f2: invokespecial org/rusherhack/client/impl/Module_7C0FA7.<init> ()V
      // 7f5: ldc2_w -5040259568785000140
      // 7f8: lload 1
      // 7f9: pop2
      // 7fa: pop2
      // 7fb: checkcast org/rusherhack/client/api/feature/module/IModule
      // 7fe: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 801: new org/rusherhack/client/impl/Module_C7F15E
      // 804: aload 0
      // 805: dup
      // 806: pop2
      // 807: dup
      // 808: invokespecial org/rusherhack/client/impl/Module_C7F15E.<init> ()V
      // 80b: ldc2_w -5040259568785000140
      // 80e: lload 1
      // 80f: pop2
      // 810: pop2
      // 811: checkcast org/rusherhack/client/api/feature/module/IModule
      // 814: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 817: new org/rusherhack/client/impl/Module_1C12D4
      // 81a: aload 0
      // 81b: dup
      // 81c: pop2
      // 81d: dup
      // 81e: invokespecial org/rusherhack/client/impl/Module_1C12D4.<init> ()V
      // 821: ldc2_w -5040259568785000140
      // 824: lload 1
      // 825: pop2
      // 826: pop2
      // 827: checkcast org/rusherhack/client/api/feature/module/IModule
      // 82a: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 82d: new org/rusherhack/client/impl/Module_E4C5BA
      // 830: aload 0
      // 831: dup
      // 832: pop2
      // 833: dup
      // 834: invokespecial org/rusherhack/client/impl/Module_E4C5BA.<init> ()V
      // 837: ldc2_w -5040259568785000140
      // 83a: lload 1
      // 83b: pop2
      // 83c: pop2
      // 83d: checkcast org/rusherhack/client/api/feature/module/IModule
      // 840: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 843: new org/rusherhack/client/impl/Module_B6AF48
      // 846: aload 0
      // 847: dup
      // 848: pop2
      // 849: dup
      // 84a: invokespecial org/rusherhack/client/impl/Module_B6AF48.<init> ()V
      // 84d: ldc2_w -5040259568785000140
      // 850: lload 1
      // 851: pop2
      // 852: pop2
      // 853: checkcast org/rusherhack/client/api/feature/module/IModule
      // 856: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 859: new org/rusherhack/client/impl/Module_812EEF
      // 85c: aload 0
      // 85d: dup
      // 85e: pop2
      // 85f: dup
      // 860: invokespecial org/rusherhack/client/impl/Module_812EEF.<init> ()V
      // 863: ldc2_w -5040259568785000140
      // 866: lload 1
      // 867: pop2
      // 868: pop2
      // 869: checkcast org/rusherhack/client/api/feature/module/IModule
      // 86c: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 86f: new org/rusherhack/client/impl/Module_A373A4
      // 872: aload 0
      // 873: dup
      // 874: pop2
      // 875: dup
      // 876: invokespecial org/rusherhack/client/impl/Module_A373A4.<init> ()V
      // 879: ldc2_w -5040259568785000140
      // 87c: lload 1
      // 87d: pop2
      // 87e: pop2
      // 87f: checkcast org/rusherhack/client/api/feature/module/IModule
      // 882: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 885: new org/rusherhack/client/impl/Module_E99F29
      // 888: aload 0
      // 889: dup
      // 88a: pop2
      // 88b: dup
      // 88c: invokespecial org/rusherhack/client/impl/Module_E99F29.<init> ()V
      // 88f: ldc2_w -5040259568785000140
      // 892: lload 1
      // 893: pop2
      // 894: pop2
      // 895: checkcast org/rusherhack/client/api/feature/module/IModule
      // 898: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 89b: new org/rusherhack/client/impl/Module_F4BD25
      // 89e: aload 0
      // 89f: dup
      // 8a0: pop2
      // 8a1: dup
      // 8a2: invokespecial org/rusherhack/client/impl/Module_F4BD25.<init> ()V
      // 8a5: ldc2_w -5040259568785000140
      // 8a8: lload 1
      // 8a9: pop2
      // 8aa: pop2
      // 8ab: checkcast org/rusherhack/client/api/feature/module/IModule
      // 8ae: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 8b1: new org/rusherhack/client/impl/Module_11FBA7
      // 8b4: aload 0
      // 8b5: dup
      // 8b6: pop2
      // 8b7: dup
      // 8b8: invokespecial org/rusherhack/client/impl/Module_11FBA7.<init> ()V
      // 8bb: ldc2_w -5040259568785000140
      // 8be: lload 1
      // 8bf: pop2
      // 8c0: pop2
      // 8c1: checkcast org/rusherhack/client/api/feature/module/IModule
      // 8c4: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 8c7: new org/rusherhack/client/impl/Module_E23B24
      // 8ca: aload 0
      // 8cb: dup
      // 8cc: pop2
      // 8cd: dup
      // 8ce: invokespecial org/rusherhack/client/impl/Module_E23B24.<init> ()V
      // 8d1: ldc2_w -5040259568785000140
      // 8d4: lload 1
      // 8d5: pop2
      // 8d6: pop2
      // 8d7: checkcast org/rusherhack/client/api/feature/module/IModule
      // 8da: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 8dd: new org/rusherhack/client/impl/Module_CC6D98
      // 8e0: aload 0
      // 8e1: dup
      // 8e2: pop2
      // 8e3: dup
      // 8e4: invokespecial org/rusherhack/client/impl/Module_CC6D98.<init> ()V
      // 8e7: ldc2_w -5040259568785000140
      // 8ea: lload 1
      // 8eb: pop2
      // 8ec: pop2
      // 8ed: checkcast org/rusherhack/client/api/feature/module/IModule
      // 8f0: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 8f3: new org/rusherhack/client/impl/Module_EA7FD4
      // 8f6: aload 0
      // 8f7: dup
      // 8f8: pop2
      // 8f9: dup
      // 8fa: invokespecial org/rusherhack/client/impl/Module_EA7FD4.<init> ()V
      // 8fd: ldc2_w -5040259568785000140
      // 900: lload 1
      // 901: pop2
      // 902: pop2
      // 903: checkcast org/rusherhack/client/api/feature/module/IModule
      // 906: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 909: new org/rusherhack/client/impl/Module_E15C8D
      // 90c: aload 0
      // 90d: dup
      // 90e: pop2
      // 90f: dup
      // 910: invokespecial org/rusherhack/client/impl/Module_E15C8D.<init> ()V
      // 913: ldc2_w -5040259568785000140
      // 916: lload 1
      // 917: pop2
      // 918: pop2
      // 919: checkcast org/rusherhack/client/api/feature/module/IModule
      // 91c: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 91f: new org/rusherhack/client/impl/Module_271E7A
      // 922: aload 0
      // 923: dup
      // 924: pop2
      // 925: dup
      // 926: invokespecial org/rusherhack/client/impl/Module_271E7A.<init> ()V
      // 929: ldc2_w -5040259568785000140
      // 92c: lload 1
      // 92d: pop2
      // 92e: pop2
      // 92f: checkcast org/rusherhack/client/api/feature/module/IModule
      // 932: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 935: new org/rusherhack/client/impl/Module_1ECB3E
      // 938: aload 0
      // 939: dup
      // 93a: pop2
      // 93b: dup
      // 93c: invokespecial org/rusherhack/client/impl/Module_1ECB3E.<init> ()V
      // 93f: ldc2_w -5040259568785000140
      // 942: lload 1
      // 943: pop2
      // 944: pop2
      // 945: checkcast org/rusherhack/client/api/feature/module/IModule
      // 948: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 94b: new org/rusherhack/client/impl/Module_C74C76
      // 94e: aload 0
      // 94f: dup
      // 950: pop2
      // 951: dup
      // 952: invokespecial org/rusherhack/client/impl/Module_C74C76.<init> ()V
      // 955: ldc2_w -5040259568785000140
      // 958: lload 1
      // 959: pop2
      // 95a: pop2
      // 95b: checkcast org/rusherhack/client/api/feature/module/IModule
      // 95e: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 961: new org/rusherhack/client/impl/Module_474312
      // 964: aload 0
      // 965: dup
      // 966: pop2
      // 967: dup
      // 968: invokespecial org/rusherhack/client/impl/Module_474312.<init> ()V
      // 96b: ldc2_w -5040259568785000140
      // 96e: lload 1
      // 96f: pop2
      // 970: pop2
      // 971: checkcast org/rusherhack/client/api/feature/module/IModule
      // 974: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 977: new org/rusherhack/client/impl/Module_8EAD79
      // 97a: aload 0
      // 97b: dup
      // 97c: pop2
      // 97d: dup
      // 97e: invokespecial org/rusherhack/client/impl/Module_8EAD79.<init> ()V
      // 981: ldc2_w -5040259568785000140
      // 984: lload 1
      // 985: pop2
      // 986: pop2
      // 987: checkcast org/rusherhack/client/api/feature/module/IModule
      // 98a: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 98d: new org/rusherhack/client/impl/Module_DC0F83
      // 990: aload 0
      // 991: dup
      // 992: pop2
      // 993: dup
      // 994: invokespecial org/rusherhack/client/impl/Module_DC0F83.<init> ()V
      // 997: ldc2_w -5040259568785000140
      // 99a: lload 1
      // 99b: pop2
      // 99c: pop2
      // 99d: checkcast org/rusherhack/client/api/feature/module/IModule
      // 9a0: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 9a3: new org/rusherhack/client/impl/Module_406737
      // 9a6: aload 0
      // 9a7: dup
      // 9a8: pop2
      // 9a9: dup
      // 9aa: invokespecial org/rusherhack/client/impl/Module_406737.<init> ()V
      // 9ad: ldc2_w -5040259568785000140
      // 9b0: lload 1
      // 9b1: pop2
      // 9b2: pop2
      // 9b3: checkcast org/rusherhack/client/api/feature/module/IModule
      // 9b6: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 9b9: new org/rusherhack/client/impl/Module_880EB6
      // 9bc: aload 0
      // 9bd: dup
      // 9be: pop2
      // 9bf: dup
      // 9c0: invokespecial org/rusherhack/client/impl/Module_880EB6.<init> ()V
      // 9c3: ldc2_w -5040259568785000140
      // 9c6: lload 1
      // 9c7: pop2
      // 9c8: pop2
      // 9c9: checkcast org/rusherhack/client/api/feature/module/IModule
      // 9cc: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 9cf: new org/rusherhack/client/impl/Module_9EA2A6
      // 9d2: aload 0
      // 9d3: dup
      // 9d4: pop2
      // 9d5: dup
      // 9d6: invokespecial org/rusherhack/client/impl/Module_9EA2A6.<init> ()V
      // 9d9: ldc2_w -5040259568785000140
      // 9dc: lload 1
      // 9dd: pop2
      // 9de: pop2
      // 9df: checkcast org/rusherhack/client/api/feature/module/IModule
      // 9e2: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 9e5: new org/rusherhack/client/impl/Module_10B7E8
      // 9e8: aload 0
      // 9e9: dup
      // 9ea: pop2
      // 9eb: dup
      // 9ec: invokespecial org/rusherhack/client/impl/Module_10B7E8.<init> ()V
      // 9ef: ldc2_w -5040259568785000140
      // 9f2: lload 1
      // 9f3: pop2
      // 9f4: pop2
      // 9f5: checkcast org/rusherhack/client/api/feature/module/IModule
      // 9f8: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // 9fb: new org/rusherhack/client/impl/Module_8A8ADC
      // 9fe: aload 0
      // 9ff: dup
      // a00: pop2
      // a01: dup
      // a02: invokespecial org/rusherhack/client/impl/Module_8A8ADC.<init> ()V
      // a05: ldc2_w -5040259568785000140
      // a08: lload 1
      // a09: pop2
      // a0a: pop2
      // a0b: checkcast org/rusherhack/client/api/feature/module/IModule
      // a0e: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // a11: new org/rusherhack/client/impl/Module_9C7AF0
      // a14: aload 0
      // a15: dup
      // a16: pop2
      // a17: dup
      // a18: invokespecial org/rusherhack/client/impl/Module_9C7AF0.<init> ()V
      // a1b: ldc2_w -5040259568785000140
      // a1e: lload 1
      // a1f: pop2
      // a20: pop2
      // a21: checkcast org/rusherhack/client/api/feature/module/IModule
      // a24: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // a27: new org/rusherhack/client/impl/Module_724FD1
      // a2a: aload 0
      // a2b: dup
      // a2c: pop2
      // a2d: dup
      // a2e: invokespecial org/rusherhack/client/impl/Module_724FD1.<init> ()V
      // a31: ldc2_w -5040259568785000140
      // a34: lload 1
      // a35: pop2
      // a36: pop2
      // a37: checkcast org/rusherhack/client/api/feature/module/IModule
      // a3a: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // a3d: new org/rusherhack/client/impl/Module_60D6F7
      // a40: aload 0
      // a41: dup
      // a42: pop2
      // a43: dup
      // a44: invokespecial org/rusherhack/client/impl/Module_60D6F7.<init> ()V
      // a47: ldc2_w -5040259568785000140
      // a4a: lload 1
      // a4b: pop2
      // a4c: pop2
      // a4d: checkcast org/rusherhack/client/api/feature/module/IModule
      // a50: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // a53: new org/rusherhack/client/impl/Module_5A0BAB
      // a56: aload 0
      // a57: dup
      // a58: pop2
      // a59: dup
      // a5a: invokespecial org/rusherhack/client/impl/Module_5A0BAB.<init> ()V
      // a5d: ldc2_w -5040259568785000140
      // a60: lload 1
      // a61: pop2
      // a62: pop2
      // a63: checkcast org/rusherhack/client/api/feature/module/IModule
      // a66: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // a69: new org/rusherhack/client/impl/Module_150758
      // a6c: aload 0
      // a6d: dup
      // a6e: pop2
      // a6f: dup
      // a70: invokespecial org/rusherhack/client/impl/Module_150758.<init> ()V
      // a73: ldc2_w -5040259568785000140
      // a76: lload 1
      // a77: pop2
      // a78: pop2
      // a79: checkcast org/rusherhack/client/api/feature/module/IModule
      // a7c: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // a7f: new org/rusherhack/client/impl/Module_83DB6A
      // a82: aload 0
      // a83: dup
      // a84: pop2
      // a85: dup
      // a86: invokespecial org/rusherhack/client/impl/Module_83DB6A.<init> ()V
      // a89: ldc2_w -5040259568785000140
      // a8c: lload 1
      // a8d: pop2
      // a8e: pop2
      // a8f: checkcast org/rusherhack/client/api/feature/module/IModule
      // a92: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // a95: new org/rusherhack/client/impl/Module_F523E6
      // a98: aload 0
      // a99: dup
      // a9a: pop2
      // a9b: dup
      // a9c: invokespecial org/rusherhack/client/impl/Module_F523E6.<init> ()V
      // a9f: ldc2_w -5040259568785000140
      // aa2: lload 1
      // aa3: pop2
      // aa4: pop2
      // aa5: checkcast org/rusherhack/client/api/feature/module/IModule
      // aa8: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // aab: new org/rusherhack/client/impl/Module_9F780A
      // aae: aload 0
      // aaf: dup
      // ab0: pop2
      // ab1: dup
      // ab2: invokespecial org/rusherhack/client/impl/Module_9F780A.<init> ()V
      // ab5: ldc2_w -5040259568785000140
      // ab8: lload 1
      // ab9: pop2
      // aba: pop2
      // abb: checkcast org/rusherhack/client/api/feature/module/IModule
      // abe: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // ac1: new org/rusherhack/client/impl/Module_CC334E
      // ac4: aload 0
      // ac5: dup
      // ac6: pop2
      // ac7: dup
      // ac8: invokespecial org/rusherhack/client/impl/Module_CC334E.<init> ()V
      // acb: ldc2_w -5040259568785000140
      // ace: lload 1
      // acf: pop2
      // ad0: pop2
      // ad1: checkcast org/rusherhack/client/api/feature/module/IModule
      // ad4: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // ad7: new org/rusherhack/client/impl/Module_1AAE58
      // ada: aload 0
      // adb: dup
      // adc: pop2
      // add: dup
      // ade: invokespecial org/rusherhack/client/impl/Module_1AAE58.<init> ()V
      // ae1: ldc2_w -5040259568785000140
      // ae4: lload 1
      // ae5: pop2
      // ae6: pop2
      // ae7: checkcast org/rusherhack/client/api/feature/module/IModule
      // aea: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // aed: new org/rusherhack/client/impl/Module_AD3BE8
      // af0: aload 0
      // af1: dup
      // af2: pop2
      // af3: dup
      // af4: invokespecial org/rusherhack/client/impl/Module_AD3BE8.<init> ()V
      // af7: ldc2_w -5040259568785000140
      // afa: lload 1
      // afb: pop2
      // afc: pop2
      // afd: checkcast org/rusherhack/client/api/feature/module/IModule
      // b00: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // b03: new org/rusherhack/client/impl/Module_BD6CC3
      // b06: aload 0
      // b07: dup
      // b08: pop2
      // b09: dup
      // b0a: invokespecial org/rusherhack/client/impl/Module_BD6CC3.<init> ()V
      // b0d: ldc2_w -5040259568785000140
      // b10: lload 1
      // b11: pop2
      // b12: pop2
      // b13: checkcast org/rusherhack/client/api/feature/module/IModule
      // b16: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // b19: new org/rusherhack/client/impl/Module_76467B
      // b1c: aload 0
      // b1d: dup
      // b1e: pop2
      // b1f: dup
      // b20: invokespecial org/rusherhack/client/impl/Module_76467B.<init> ()V
      // b23: ldc2_w -5040259568785000140
      // b26: lload 1
      // b27: pop2
      // b28: pop2
      // b29: checkcast org/rusherhack/client/api/feature/module/IModule
      // b2c: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // b2f: new org/rusherhack/client/impl/Module_B25C0B
      // b32: aload 0
      // b33: dup
      // b34: pop2
      // b35: dup
      // b36: invokespecial org/rusherhack/client/impl/Module_B25C0B.<init> ()V
      // b39: ldc2_w -5040259568785000140
      // b3c: lload 1
      // b3d: pop2
      // b3e: pop2
      // b3f: checkcast org/rusherhack/client/api/feature/module/IModule
      // b42: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // b45: new org/rusherhack/client/impl/Module_0285D3
      // b48: aload 0
      // b49: dup
      // b4a: pop2
      // b4b: dup
      // b4c: invokespecial org/rusherhack/client/impl/Module_0285D3.<init> ()V
      // b4f: ldc2_w -5040259568785000140
      // b52: lload 1
      // b53: pop2
      // b54: pop2
      // b55: checkcast org/rusherhack/client/api/feature/module/IModule
      // b58: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // b5b: new org/rusherhack/client/impl/Module_249EE9
      // b5e: aload 0
      // b5f: dup
      // b60: pop2
      // b61: dup
      // b62: invokespecial org/rusherhack/client/impl/Module_249EE9.<init> ()V
      // b65: ldc2_w -5040259568785000140
      // b68: lload 1
      // b69: pop2
      // b6a: pop2
      // b6b: checkcast org/rusherhack/client/api/feature/module/IModule
      // b6e: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // b71: new org/rusherhack/client/impl/Module_E56D34
      // b74: aload 0
      // b75: dup
      // b76: pop2
      // b77: dup
      // b78: invokespecial org/rusherhack/client/impl/Module_E56D34.<init> ()V
      // b7b: ldc2_w -5040259568785000140
      // b7e: lload 1
      // b7f: pop2
      // b80: pop2
      // b81: checkcast org/rusherhack/client/api/feature/module/IModule
      // b84: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // b87: new org/rusherhack/client/impl/Module_AF9E7C
      // b8a: aload 0
      // b8b: dup
      // b8c: pop2
      // b8d: dup
      // b8e: invokespecial org/rusherhack/client/impl/Module_AF9E7C.<init> ()V
      // b91: ldc2_w -5040259568785000140
      // b94: lload 1
      // b95: pop2
      // b96: pop2
      // b97: checkcast org/rusherhack/client/api/feature/module/IModule
      // b9a: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // b9d: new org/rusherhack/client/impl/Module_A27211
      // ba0: aload 0
      // ba1: dup
      // ba2: pop2
      // ba3: dup
      // ba4: invokespecial org/rusherhack/client/impl/Module_A27211.<init> ()V
      // ba7: ldc2_w -5040259568785000140
      // baa: lload 1
      // bab: pop2
      // bac: pop2
      // bad: checkcast org/rusherhack/client/api/feature/module/IModule
      // bb0: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // bb3: new org/rusherhack/client/impl/Module_C8F3C2
      // bb6: aload 0
      // bb7: dup
      // bb8: pop2
      // bb9: dup
      // bba: invokespecial org/rusherhack/client/impl/Module_C8F3C2.<init> ()V
      // bbd: ldc2_w -5040259568785000140
      // bc0: lload 1
      // bc1: pop2
      // bc2: pop2
      // bc3: checkcast org/rusherhack/client/api/feature/module/IModule
      // bc6: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // bc9: new org/rusherhack/client/impl/Module_C25ED6
      // bcc: aload 0
      // bcd: dup
      // bce: pop2
      // bcf: dup
      // bd0: invokespecial org/rusherhack/client/impl/Module_C25ED6.<init> ()V
      // bd3: ldc2_w -5040259568785000140
      // bd6: lload 1
      // bd7: pop2
      // bd8: pop2
      // bd9: checkcast org/rusherhack/client/api/feature/module/IModule
      // bdc: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // bdf: new org/rusherhack/client/impl/Module_8E1CE6
      // be2: aload 0
      // be3: dup
      // be4: pop2
      // be5: dup
      // be6: invokespecial org/rusherhack/client/impl/Module_8E1CE6.<init> ()V
      // be9: ldc2_w -5040259568785000140
      // bec: lload 1
      // bed: pop2
      // bee: pop2
      // bef: checkcast org/rusherhack/client/api/feature/module/IModule
      // bf2: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // bf5: new org/rusherhack/client/impl/Module_45F40C
      // bf8: aload 0
      // bf9: dup
      // bfa: pop2
      // bfb: dup
      // bfc: invokespecial org/rusherhack/client/impl/Module_45F40C.<init> ()V
      // bff: ldc2_w -5040259568785000140
      // c02: lload 1
      // c03: pop2
      // c04: pop2
      // c05: checkcast org/rusherhack/client/api/feature/module/IModule
      // c08: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // c0b: new org/rusherhack/client/impl/Module_F4C8D7
      // c0e: aload 0
      // c0f: dup
      // c10: pop2
      // c11: dup
      // c12: invokespecial org/rusherhack/client/impl/Module_F4C8D7.<init> ()V
      // c15: ldc2_w -5040259568785000140
      // c18: lload 1
      // c19: pop2
      // c1a: pop2
      // c1b: checkcast org/rusherhack/client/api/feature/module/IModule
      // c1e: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // c21: new org/rusherhack/client/impl/Module_4CD29A
      // c24: aload 0
      // c25: dup
      // c26: pop2
      // c27: dup
      // c28: invokespecial org/rusherhack/client/impl/Module_4CD29A.<init> ()V
      // c2b: ldc2_w -5040259568785000140
      // c2e: lload 1
      // c2f: pop2
      // c30: pop2
      // c31: checkcast org/rusherhack/client/api/feature/module/IModule
      // c34: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // c37: new org/rusherhack/client/impl/Module_E42AA4
      // c3a: aload 0
      // c3b: dup
      // c3c: pop2
      // c3d: dup
      // c3e: invokespecial org/rusherhack/client/impl/Module_E42AA4.<init> ()V
      // c41: ldc2_w -5040259568785000140
      // c44: lload 1
      // c45: pop2
      // c46: pop2
      // c47: checkcast org/rusherhack/client/api/feature/module/IModule
      // c4a: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // c4d: new org/rusherhack/client/impl/Module_BC2B4C
      // c50: aload 0
      // c51: dup
      // c52: pop2
      // c53: dup
      // c54: invokespecial org/rusherhack/client/impl/Module_BC2B4C.<init> ()V
      // c57: ldc2_w -5040259568785000140
      // c5a: lload 1
      // c5b: pop2
      // c5c: pop2
      // c5d: checkcast org/rusherhack/client/api/feature/module/IModule
      // c60: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // c63: new org/rusherhack/client/impl/Module_CDEB30
      // c66: aload 0
      // c67: dup
      // c68: pop2
      // c69: dup
      // c6a: invokespecial org/rusherhack/client/impl/Module_CDEB30.<init> ()V
      // c6d: ldc2_w -5040259568785000140
      // c70: lload 1
      // c71: pop2
      // c72: pop2
      // c73: checkcast org/rusherhack/client/api/feature/module/IModule
      // c76: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // c79: new org/rusherhack/client/impl/Module_7B21D8
      // c7c: aload 0
      // c7d: dup
      // c7e: pop2
      // c7f: dup
      // c80: invokespecial org/rusherhack/client/impl/Module_7B21D8.<init> ()V
      // c83: ldc2_w -5040259568785000140
      // c86: lload 1
      // c87: pop2
      // c88: pop2
      // c89: checkcast org/rusherhack/client/api/feature/module/IModule
      // c8c: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // c8f: new org/rusherhack/client/impl/Module_25BD62
      // c92: aload 0
      // c93: dup
      // c94: pop2
      // c95: dup
      // c96: invokespecial org/rusherhack/client/impl/Module_25BD62.<init> ()V
      // c99: ldc2_w -5040259568785000140
      // c9c: lload 1
      // c9d: pop2
      // c9e: pop2
      // c9f: checkcast org/rusherhack/client/api/feature/module/IModule
      // ca2: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // ca5: new org/rusherhack/client/impl/Module_A94185
      // ca8: aload 0
      // ca9: dup
      // caa: pop2
      // cab: dup
      // cac: invokespecial org/rusherhack/client/impl/Module_A94185.<init> ()V
      // caf: ldc2_w -5040259568785000140
      // cb2: lload 1
      // cb3: pop2
      // cb4: pop2
      // cb5: checkcast org/rusherhack/client/api/feature/module/IModule
      // cb8: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // cbb: new org/rusherhack/client/impl/Module_2AAF25
      // cbe: aload 0
      // cbf: dup
      // cc0: pop2
      // cc1: dup
      // cc2: invokespecial org/rusherhack/client/impl/Module_2AAF25.<init> ()V
      // cc5: ldc2_w -5040259568785000140
      // cc8: lload 1
      // cc9: pop2
      // cca: pop2
      // ccb: checkcast org/rusherhack/client/api/feature/module/IModule
      // cce: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // cd1: new org/rusherhack/client/impl/Module_6562B6
      // cd4: aload 0
      // cd5: dup
      // cd6: pop2
      // cd7: dup
      // cd8: invokespecial org/rusherhack/client/impl/Module_6562B6.<init> ()V
      // cdb: ldc2_w -5040259568785000140
      // cde: lload 1
      // cdf: pop2
      // ce0: pop2
      // ce1: checkcast org/rusherhack/client/api/feature/module/IModule
      // ce4: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // ce7: new org/rusherhack/client/impl/Module_0FEF57
      // cea: aload 0
      // ceb: dup
      // cec: pop2
      // ced: dup
      // cee: invokespecial org/rusherhack/client/impl/Module_0FEF57.<init> ()V
      // cf1: ldc2_w -5040259568785000140
      // cf4: lload 1
      // cf5: pop2
      // cf6: pop2
      // cf7: checkcast org/rusherhack/client/api/feature/module/IModule
      // cfa: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // cfd: new org/rusherhack/client/impl/Module_AA3687
      // d00: aload 0
      // d01: dup
      // d02: pop2
      // d03: dup
      // d04: invokespecial org/rusherhack/client/impl/Module_AA3687.<init> ()V
      // d07: ldc2_w -5040259568785000140
      // d0a: lload 1
      // d0b: pop2
      // d0c: pop2
      // d0d: checkcast org/rusherhack/client/api/feature/module/IModule
      // d10: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // d13: new org/rusherhack/client/impl/Module_1796C2
      // d16: aload 0
      // d17: dup
      // d18: pop2
      // d19: dup
      // d1a: invokespecial org/rusherhack/client/impl/Module_1796C2.<init> ()V
      // d1d: ldc2_w -5040259568785000140
      // d20: lload 1
      // d21: pop2
      // d22: pop2
      // d23: checkcast org/rusherhack/client/api/feature/module/IModule
      // d26: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // d29: new org/rusherhack/client/impl/Module_6E2431
      // d2c: aload 0
      // d2d: dup
      // d2e: pop2
      // d2f: dup
      // d30: invokespecial org/rusherhack/client/impl/Module_6E2431.<init> ()V
      // d33: ldc2_w -5040259568785000140
      // d36: lload 1
      // d37: pop2
      // d38: pop2
      // d39: checkcast org/rusherhack/client/api/feature/module/IModule
      // d3c: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // d3f: new org/rusherhack/client/impl/Module_EA4702
      // d42: aload 0
      // d43: dup
      // d44: pop2
      // d45: dup
      // d46: invokespecial org/rusherhack/client/impl/Module_EA4702.<init> ()V
      // d49: ldc2_w -5040259568785000140
      // d4c: lload 1
      // d4d: pop2
      // d4e: pop2
      // d4f: checkcast org/rusherhack/client/api/feature/module/IModule
      // d52: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // d55: new org/rusherhack/client/impl/Module_B954EF
      // d58: aload 0
      // d59: dup
      // d5a: pop2
      // d5b: dup
      // d5c: invokespecial org/rusherhack/client/impl/Module_B954EF.<init> ()V
      // d5f: ldc2_w -5040259568785000140
      // d62: lload 1
      // d63: pop2
      // d64: pop2
      // d65: checkcast org/rusherhack/client/api/feature/module/IModule
      // d68: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // d6b: new org/rusherhack/client/impl/Module_B1E7B6
      // d6e: aload 0
      // d6f: dup
      // d70: pop2
      // d71: dup
      // d72: invokespecial org/rusherhack/client/impl/Module_B1E7B6.<init> ()V
      // d75: ldc2_w -5040259568785000140
      // d78: lload 1
      // d79: pop2
      // d7a: pop2
      // d7b: checkcast org/rusherhack/client/api/feature/module/IModule
      // d7e: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // d81: new org/rusherhack/client/impl/Module_A93C6F
      // d84: aload 0
      // d85: dup
      // d86: pop2
      // d87: dup
      // d88: invokespecial org/rusherhack/client/impl/Module_A93C6F.<init> ()V
      // d8b: ldc2_w -5040259568785000140
      // d8e: lload 1
      // d8f: pop2
      // d90: pop2
      // d91: checkcast org/rusherhack/client/api/feature/module/IModule
      // d94: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // d97: new org/rusherhack/client/impl/Module_9B45A9
      // d9a: aload 0
      // d9b: dup
      // d9c: pop2
      // d9d: dup
      // d9e: invokespecial org/rusherhack/client/impl/Module_9B45A9.<init> ()V
      // da1: ldc2_w -5040259568785000140
      // da4: lload 1
      // da5: pop2
      // da6: pop2
      // da7: checkcast org/rusherhack/client/api/feature/module/IModule
      // daa: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // dad: new org/rusherhack/client/impl/Module_E4D625
      // db0: aload 0
      // db1: dup
      // db2: pop2
      // db3: dup
      // db4: invokespecial org/rusherhack/client/impl/Module_E4D625.<init> ()V
      // db7: ldc2_w -5040259568785000140
      // dba: lload 1
      // dbb: pop2
      // dbc: pop2
      // dbd: checkcast org/rusherhack/client/api/feature/module/IModule
      // dc0: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // dc3: new org/rusherhack/client/impl/Module_5F6448
      // dc6: aload 0
      // dc7: dup
      // dc8: pop2
      // dc9: dup
      // dca: invokespecial org/rusherhack/client/impl/Module_5F6448.<init> ()V
      // dcd: ldc2_w -5040259568785000140
      // dd0: lload 1
      // dd1: pop2
      // dd2: pop2
      // dd3: checkcast org/rusherhack/client/api/feature/module/IModule
      // dd6: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // dd9: new org/rusherhack/client/impl/Module_7BB173
      // ddc: aload 0
      // ddd: dup
      // dde: pop2
      // ddf: dup
      // de0: invokespecial org/rusherhack/client/impl/Module_7BB173.<init> ()V
      // de3: ldc2_w -5040259568785000140
      // de6: lload 1
      // de7: pop2
      // de8: pop2
      // de9: checkcast org/rusherhack/client/api/feature/module/IModule
      // dec: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // def: new org/rusherhack/client/impl/Module_1D623E
      // df2: aload 0
      // df3: dup
      // df4: pop2
      // df5: dup
      // df6: invokespecial org/rusherhack/client/impl/Module_1D623E.<init> ()V
      // df9: ldc2_w -5040259568785000140
      // dfc: lload 1
      // dfd: pop2
      // dfe: pop2
      // dff: checkcast org/rusherhack/client/api/feature/module/IModule
      // e02: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // e05: new org/rusherhack/client/impl/Module_8756DD
      // e08: aload 0
      // e09: dup
      // e0a: pop2
      // e0b: dup
      // e0c: invokespecial org/rusherhack/client/impl/Module_8756DD.<init> ()V
      // e0f: ldc2_w -5040259568785000140
      // e12: lload 1
      // e13: pop2
      // e14: pop2
      // e15: checkcast org/rusherhack/client/api/feature/module/IModule
      // e18: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // e1b: new org/rusherhack/client/impl/Module_8B4286
      // e1e: aload 0
      // e1f: dup
      // e20: pop2
      // e21: dup
      // e22: invokespecial org/rusherhack/client/impl/Module_8B4286.<init> ()V
      // e25: ldc2_w -5040259568785000140
      // e28: lload 1
      // e29: pop2
      // e2a: pop2
      // e2b: checkcast org/rusherhack/client/api/feature/module/IModule
      // e2e: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // e31: new org/rusherhack/client/impl/Module_15DF97
      // e34: aload 0
      // e35: dup
      // e36: pop2
      // e37: dup
      // e38: invokespecial org/rusherhack/client/impl/Module_15DF97.<init> ()V
      // e3b: ldc2_w -5040259568785000140
      // e3e: lload 1
      // e3f: pop2
      // e40: pop2
      // e41: checkcast org/rusherhack/client/api/feature/module/IModule
      // e44: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // e47: new org/rusherhack/client/impl/Module_69A968
      // e4a: aload 0
      // e4b: dup
      // e4c: pop2
      // e4d: dup
      // e4e: invokespecial org/rusherhack/client/impl/Module_69A968.<init> ()V
      // e51: ldc2_w -5040259568785000140
      // e54: lload 1
      // e55: pop2
      // e56: pop2
      // e57: checkcast org/rusherhack/client/api/feature/module/IModule
      // e5a: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // e5d: new org/rusherhack/client/impl/Module_8C7096
      // e60: aload 0
      // e61: dup
      // e62: pop2
      // e63: dup
      // e64: invokespecial org/rusherhack/client/impl/Module_8C7096.<init> ()V
      // e67: ldc2_w -5040259568785000140
      // e6a: lload 1
      // e6b: pop2
      // e6c: pop2
      // e6d: checkcast org/rusherhack/client/api/feature/module/IModule
      // e70: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // e73: new org/rusherhack/client/impl/Module_3A39C1
      // e76: aload 0
      // e77: dup
      // e78: pop2
      // e79: dup
      // e7a: invokespecial org/rusherhack/client/impl/Module_3A39C1.<init> ()V
      // e7d: ldc2_w -5040259568785000140
      // e80: lload 1
      // e81: pop2
      // e82: pop2
      // e83: checkcast org/rusherhack/client/api/feature/module/IModule
      // e86: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // e89: new org/rusherhack/client/impl/Module_973884
      // e8c: aload 0
      // e8d: dup
      // e8e: pop2
      // e8f: dup
      // e90: invokespecial org/rusherhack/client/impl/Module_973884.<init> ()V
      // e93: ldc2_w -5040259568785000140
      // e96: lload 1
      // e97: pop2
      // e98: pop2
      // e99: checkcast org/rusherhack/client/api/feature/module/IModule
      // e9c: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // e9f: new org/rusherhack/client/impl/Module_F870FC
      // ea2: aload 0
      // ea3: dup
      // ea4: pop2
      // ea5: dup
      // ea6: invokespecial org/rusherhack/client/impl/Module_F870FC.<init> ()V
      // ea9: ldc2_w -5040259568785000140
      // eac: lload 1
      // ead: pop2
      // eae: pop2
      // eaf: checkcast org/rusherhack/client/api/feature/module/IModule
      // eb2: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // eb5: new org/rusherhack/client/impl/Module_F6F54C
      // eb8: aload 0
      // eb9: dup
      // eba: pop2
      // ebb: dup
      // ebc: invokespecial org/rusherhack/client/impl/Module_F6F54C.<init> ()V
      // ebf: ldc2_w -5040259568785000140
      // ec2: lload 1
      // ec3: pop2
      // ec4: pop2
      // ec5: checkcast org/rusherhack/client/api/feature/module/IModule
      // ec8: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // ecb: new org/rusherhack/client/impl/Module_7B8EFD
      // ece: aload 0
      // ecf: dup
      // ed0: pop2
      // ed1: dup
      // ed2: invokespecial org/rusherhack/client/impl/Module_7B8EFD.<init> ()V
      // ed5: ldc2_w -5040259568785000140
      // ed8: lload 1
      // ed9: pop2
      // eda: pop2
      // edb: checkcast org/rusherhack/client/api/feature/module/IModule
      // ede: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // ee1: new org/rusherhack/client/impl/Module_BB9D63
      // ee4: aload 0
      // ee5: dup
      // ee6: pop2
      // ee7: dup
      // ee8: invokespecial org/rusherhack/client/impl/Module_BB9D63.<init> ()V
      // eeb: ldc2_w -5040259568785000140
      // eee: lload 1
      // eef: pop2
      // ef0: pop2
      // ef1: checkcast org/rusherhack/client/api/feature/module/IModule
      // ef4: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // ef7: aload 0
      // ef8: dup
      // ef9: dup_x1
      // efa: dup2
      // efb: new org/rusherhack/client/impl/Module_C2B813
      // efe: aload 0
      // eff: dup_x1
      // f00: dup
      // f01: pop2
      // f02: dup
      // f03: invokespecial org/rusherhack/client/impl/Module_C2B813.<init> ()V
      // f06: ldc2_w -5040259568785000140
      // f09: lload 1
      // f0a: pop2
      // f0b: pop2
      // f0c: checkcast org/rusherhack/client/api/feature/module/IModule
      // f0f: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // f12: new org/rusherhack/client/impl/Module_7488B7
      // f15: aload 0
      // f16: dup_x2
      // f17: dup
      // f18: pop2
      // f19: dup
      // f1a: invokespecial org/rusherhack/client/impl/Module_7488B7.<init> ()V
      // f1d: ldc2_w -5040259568785000140
      // f20: lload 1
      // f21: pop2
      // f22: pop2
      // f23: checkcast org/rusherhack/client/api/feature/module/IModule
      // f26: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // f29: new org/rusherhack/client/impl/Module_B604C7
      // f2c: aload 0
      // f2d: dup
      // f2e: pop2
      // f2f: dup
      // f30: invokespecial org/rusherhack/client/impl/Module_B604C7.<init> ()V
      // f33: ldc2_w -5040259568785000140
      // f36: lload 1
      // f37: pop2
      // f38: pop2
      // f39: checkcast org/rusherhack/client/api/feature/module/IModule
      // f3c: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // f3f: new org/rusherhack/client/impl/Module_76BBAF
      // f42: aload 0
      // f43: dup
      // f44: pop2
      // f45: dup
      // f46: invokespecial org/rusherhack/client/impl/Module_76BBAF.<init> ()V
      // f49: ldc2_w -5040259568785000140
      // f4c: lload 1
      // f4d: pop2
      // f4e: pop2
      // f4f: checkcast org/rusherhack/client/api/feature/module/IModule
      // f52: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // f55: new org/rusherhack/client/impl/Module_ADEFEA
      // f58: aload 0
      // f59: dup
      // f5a: pop2
      // f5b: dup
      // f5c: invokespecial org/rusherhack/client/impl/Module_ADEFEA.<init> ()V
      // f5f: ldc2_w -5040259568785000140
      // f62: lload 1
      // f63: pop2
      // f64: pop2
      // f65: checkcast org/rusherhack/client/api/feature/module/IModule
      // f68: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // f6b: new org/rusherhack/client/impl/Module_B2AB97
      // f6e: aload 0
      // f6f: dup
      // f70: pop2
      // f71: dup
      // f72: invokespecial org/rusherhack/client/impl/Module_B2AB97.<init> ()V
      // f75: ldc2_w -5040259568785000140
      // f78: lload 1
      // f79: pop2
      // f7a: pop2
      // f7b: checkcast org/rusherhack/client/api/feature/module/IModule
      // f7e: invokevirtual org/rusherhack/client/impl/C_C0940A.Ο (Lorg/rusherhack/client/api/feature/module/IModule;)V
      // f81: ldc2_w -5037110087003895465
      // f84: lload 1
      // f85: pop2
      // f86: pop2
      // f87: getfield org/rusherhack/client/impl/C_C0940A.Ą Ljava/util/List;
      // f8a: invokedynamic apply ()Ljava/util/function/Function; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Ljava/lang/Object;, org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String;, (Lorg/rusherhack/client/api/feature/module/IModule;)Ljava/lang/String; ]
      // f8f: ldc2_w -5040709057721627086
      // f92: lload 1
      // f93: pop2
      // f94: pop2
      // f95: checkcast java/util/function/Function
      // f98: invokestatic java/util/Comparator.comparing (Ljava/util/function/Function;)Ljava/util/Comparator;
      // f9b: ldc2_w -5040961453797648483
      // f9e: lload 1
      // f9f: pop2
      // fa0: pop2
      // fa1: checkcast java/util/Comparator
      // fa4: invokeinterface java/util/List.sort (Ljava/util/Comparator;)V 2
      // fa9: return
   }

   public boolean ɐ(JsonElement var1) {
      long var2 = a ^ 113933152617643L;
      C_C0940A var5 = this;
      long var10000 = -2739704531736782720L;
      int var11 = ς();
      long var10002 = -2739162408112839439L;
      JsonArray var10001 = var1.getAsJsonArray();
      var10002 = -2739935681095073195L;
      Iterator var10 = var10001.iterator();
      int var4 = var11;

      while (true) {
         long var17 = -2740487606966474255L;
         if (!var10.hasNext()) {
            break;
         }

         long var18 = -2739972993041214981L;
         JsonElement var8 = (JsonElement)var10.next();

         try {
            long var21 = -2746398744319406873L;
            JsonObject var9;
            JsonObject var14 = var9 = var8.getAsJsonObject();
            short var22 = 23368;
            var10002 = 1010885520765825514L ^ var2;
            var10002 = -2738743647991999364L;
            String var23 = "_#\\'";
            var10002 = -2741456739811563904L;
            JsonElement var15 = var14.get(var23);
            long var24 = -2739623290446739451L;
            String var6 = var15.getAsString();
            var10002 = -2738367813092366989L;
            Optional var16 = var5.getFeature(var6);
            Consumer var25 = var1x -> {
               long var2x = a ^ 56307970750087L;
               long var10002x = -1451930212863056532L;
               var1x.deserialize(var9);
            };
            var10002 = -2739448029274035726L;
            var16.ifPresent(var25);
         } catch (Throwable var7) {
            var10000 = -2740288419348083277L;
            Logger var13 = C_D4316F.Ԥ;
            short var19 = 20293;
            var10002 = 7714313899959920096L ^ var2;
            var10002 = -2746530770063052213L;
            String var20 = "Failed to deserialize module";
            int var10004 = 2 ^ 3;
            Object[] var29 = new Object[2 ^ 3];
            int var36 = 1;
            var36 = 3 ^ 3;
            boolean var10006 = true;
            var29[var36] = var7;
            b<"â">(var13, var20, var29, -2740724030873204068L, var2);
            if (var4 != 0) {
               break;
            }
         }
      }

      boolean var35 = true;
      return true;
   }

   public static void ɚ(int var0) {
      Ј = var0;
   }

   public static int ς() {
      return Ј;
   }

   public static int կ() {
      int var0 = ς();

      try {
         return var0 == 0 ? 41 : 0;
      } catch (class_151 var1) {
         throw a(var1);
      }
   }

   static {
      long var9 = a ^ 139768977259912L;
      a();
      long var10001 = -6858961811794962176L;
      ɚ(0);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[6];
      int var5 = 0;
      String var4 = "Ø^hhâ±\u0092LX\u001d\u00187o\u007f«x\u0010åªC¡Ã\u0096VH\u0094¡¦+\u001dE\u001cÿ\u0010ï\u00adæ§\u0086w!ÅúA,R\u009d²t°\u0010îÔ\u008cxÅ\u009bAÎ Ñ\u0087ÇOàâ\u0001";
      int var6 = "Ø^hhâ±\u0092LX\u001d\u00187o\u007f«x\u0010åªC¡Ã\u0096VH\u0094¡¦+\u001dE\u001cÿ\u0010ï\u00adæ§\u0086w!ÅúA,R\u009d²t°\u0010îÔ\u008cxÅ\u009bAÎ Ñ\u0087ÇOàâ\u0001"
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
                     b = var7;
                     c = new String[6];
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

                  var4 = "ÐHKþñÉ\u0012\u00ad\u0016ÿÛe»[1sÜýÙz<#gÆ¿½\u001a\u0080\u0093mY7\u007f\u009cM,m\u0019Õ¬#ê K\u0011t¾Ï\u00104¥Ît44Nf\u0000ª:²h\u0081[\u0014";
                  var6 = "ÐHKþñÉ\u0012\u00ad\u0016ÿÛe»[1sÜýÙz<#gÆ¿½\u001a\u0080\u0093mY7\u007f\u009cM,m\u0019Õ¬#ê K\u0011t¾Ï\u00104¥Ît44Nf\u0000ª:²h\u0081[\u0014"
                     .length();
                  var3 = '0';
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
            var15 = 0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13134;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_C0940A", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_C0940A" + " : " + var1 + " : " + var2.toString(), var5);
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
               case 0 -> 35;
               case 1 -> 58;
               case 2 -> 14;
               case 3 -> 4;
               case 4 -> 46;
               case 5 -> 47;
               case 6 -> 1;
               case 7 -> 40;
               case 8 -> 51;
               case 9 -> 26;
               case 10 -> 25;
               case 11 -> 17;
               case 12 -> 11;
               case 13 -> 18;
               case 14 -> 7;
               case 15 -> 8;
               case 16 -> 62;
               case 17 -> 52;
               case 18 -> 60;
               case 19 -> 5;
               case 20 -> 41;
               case 21 -> 50;
               case 22 -> 10;
               case 23 -> 0;
               case 24 -> 59;
               case 25 -> 13;
               case 26 -> 57;
               case 27 -> 20;
               case 28 -> 39;
               case 29 -> 31;
               case 30 -> 2;
               case 31 -> 16;
               case 32 -> 45;
               case 33 -> 38;
               case 34 -> 53;
               case 35 -> 56;
               case 36 -> 42;
               case 37 -> 23;
               case 38 -> 63;
               case 39 -> 24;
               case 40 -> 49;
               case 41 -> 33;
               case 42 -> 9;
               case 43 -> 6;
               case 44 -> 27;
               case 45 -> 21;
               case 46 -> 32;
               case 47 -> 12;
               case 48 -> 54;
               case 49 -> 48;
               case 50 -> 43;
               case 51 -> 30;
               case 52 -> 55;
               case 53 -> 15;
               case 54 -> 44;
               case 55 -> 28;
               case 56 -> 37;
               case 57 -> 36;
               case 58 -> 29;
               case 59 -> 19;
               case 60 -> 34;
               case 61 -> 3;
               case 62 -> 22;
               default -> 61;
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
      e[0] = "L\u0019m\u0011u\u001bP\u0003oMo\u000f@\u0000$\\k\u0007F\u0005~\u0011f\u001eJEiPi\bJ\f$|h\u0000E\u0002mJu\u000fW\u0002eQ";
      e[1] = "\r\u000eF\u0016W\r\bAv\u001e\u0015\u0001";
      e[2] = "c\u000e\u0015Tsr\u007f\u0014\u0017\bifo\u0017\\\u0019mni\u0012\u0006Thj|\u0010\\\u0081";
      e[3] = boolean.class;
      f[3] = "java/lang/Boolean";
      e[4] = "W\f\u0007]\u0010KK\u0016\u0005\u0001\n_[\u0015N\u0010\u000eW]\u0010\u0014]н";
      e[5] = "7)*fN<+3(:T(;0c+P =59f˘";
      e[6] = "\u0019\u00054}\"_\u0005\u001f6!8K\u0015\u001c}0<C\u0013\u0019'}9G\u0006\u001b}ȏ";
      e[7] = "\u0001ex\u0000L\u0019\u001d\u007fz\\V\r\r|1MQ\u001e\u000b9lKJ\u0018\u0007yx\u0000m\t\u001acv@Y";
      e[8] = "\u0007o_zS8\u001bu]&I,\u000bv\u00167M$\rsLzH \u0018q\u0016˕";
      e[9] = "F\fw3W\u0004Z\u0016uoM\u0010J\u0015>~I\u0018L\u0010d3D\u0001@PsrK\u0017@\u0019>WV\u001eG=\u007fsC\u0018N\u000bb|Q\u0018F\u0010";
      e[10] = "\u0013s(dpO\u0013s?8|@\t8?&|U\u000eIm\u007f,";
      e[11] = "\u001e\u0016\\T8^\u0002\f^\b\"J\u0012\u000f\u0015\u0019&B\u0014\nOT+[\u0018JN\u0013d\\\u0018\n_\u0015=\u0005&\rU\u001e%\\'\r^\r\u0002J\u001f\u0000W\u001f8i\u0010\u0017^";
      e[12] = "84\u001d4^r3;\f{#j <\u00052";
      e[13] = "msw7p\u001dqiukj\taj>zn\u0001god7c\u0018k/Blq\u0000gsXxa\u0003CQY";
      e[14] = "VH\u001b\u0011Hx]G\n^4aRG\f\u0012\nq";
      e[15] = void.class;
      f[15] = "java/lang/Void";
      e[16] = "\u001f2_m^y\u0003(]1Dm\u0013+\u0016 C~\u0015nK&^e\u0011,Q9I\"9\u0013]1Em\u001c)B\"N`\u0015";
      e[17] = int.class;
      f[17] = "java/lang/Integer";
      e[18] = "/d\u0018\\[P3~\u001a\u0000AD#}Q\u0011EL%x\u000b\\@H0zQҊ";
      e[19] = "!2\u001d9\u0012E?:\u0007vpY8'";
      e[20] = "0L\u0003n>/.D\u0019!Y.?_\u0014{\u007f(";
      e[21] = "tkK\u0019\u0000\\\u007fdZVaRto^\f";
      e[22] = "]vG`7&AlE<-2Qo\u000e-):WjT`$#[*F+$'GvE`(<VqL+k\u001e]`U\" ";
      e[23] = "\r\u001bvS7K\u0011\u0001t\u000f-_\u0001\u0002?\u001e*L\u0007Gr\u0012(S\u0003\u0007uS\u0004\\\u0011\u001dc\u001c&J!\u0006|\u0010$P\u0006";
      e[24] = "7 Oi@?;(N\"\t7' Lim#;!g+B=1!V";
      e[25] = "\b;<\u001aQF\u0014!>FKR\u0004\"uWLA\u0002g2ZWV\u0015/:WF@I\u0000\u0015UNV\u0003";
      e[26] = "g\fnJuK\u0012,eEd\u0004o4vBmM\u0007";
      e[27] = "\u0015vy\u0016c|\u000b~cY\u0002y\u000b~`\u0019,e";
      e[28] = "K\u0012Q2\"->7T}\u0012%|;\u0000";
      e[29] = "@1\u0017[\u0013'\\+\u0015\u0007\t3L(^\u0016\r;J-\u0004[\b?_/^Ҕ";
      e[30] = "$Y_\u001a)28C]F3&(@\u0016W7..EL\u001a:7\"\u0005^Q:3>Y]\u001a8(&FYZ?i*Y_\u001a\u001e)(CYZ/\u0015.M]F>)(N";
      e[31] = "XRBD\u001b/DH@\u0018\u0001;TK\u000b\t\u0006(R\u000eI\u0005\u000e=^NBD \u0016XG";
      e[32] = "\u000bb>Tz\u001a~B5[kU\u001fL>Po\u000fk";
      e[33] = "q%\u0003Jl\u001f}-\u0002\u0001%\u0017a%\u0000JA\u0003}$/\u0016y\u0011k";
      e[34] = "\u0001\u0011/:Wg\r\u0019.q\u001eo\u0011\u0011,:z{\r\u0010\rvZm\u0001\n";
      e[35] = ">\u0006WODt\"\u001cU\u0013^`2\u001f\u001e\u0002Ys4Z\\\u000eQf8\u001aWOzn6\u0013U\u0013";
      e[36] = "'$H\u0005\u0014p9,RJ\\p#&J\rUkc\u0006Q\nIp  L";
      e[37] = ">XN5?\u001c5W_zR\u00185Kk1`\u00051W[1";
      e[38] = "&8\u0002_\u0007\u0017:\"\u0000\u0003\u001d\u0003*!K\u0012\u0019\u000b,$\u0011_\u0014\u0012 d\u0003\u0014\u0014\u0016<8\u0000_\u0018\r-?\t\u0014[+\u0004%\u0001\u0004\u0019\u0007";
      e[39] = "\u0000p3sT8\u001ex)<9\"\u0007a$`\u001b9\u0005c";
      e[40] = "DE#yqQZM969Q@G!q0J\u0000b v<PGK;";
      e[41] = "*neN\\D6tg\u0012FP&w,\u0003BX rvNG\\5p,Х";
      e[42] = "wfe\u0013\n\u0019k|gO\u0010\r{\u007f,^\u0017\u001e}:gK\u001d\u0002l:GK\u001d\u0002lVwN";
      e[43] = "[?tm?\\E7n\"YHB6Qie";
      e[44] = "Yz\u000fn{|E`\r2ahUcF#e`Sf\u001cn`dFdFɜ";
      e[45] = "&\u0010\tv\u0017z:\n\u000b*\rn*\t@;\n},L\u00076\u0011j;\u0004\u000f;\u0000|g+<=\u0003j;\u0007\u0000;\u0000n+\u000e\u000b";
      e[46] = "o\t',\t\u0003h\u0000,7y\u0016n\u00019$\u0003\fy\u0006B\"\u0007V}\u001b((\u0015Wtk+4\u0007]aW~5\u0015W\u0013";
      e[47] = "\u001f;o\u001d\\r\u001dggQ6ġ$=w]IeIcm\u0007T\u0019";
      e[48] = "i]$nTB,\fn1&ȇSY{1TC7[e8^'";
      e[49] = "kG9x+jc\u0002)&F8?\u0002\u0002)#:RN 8|(<\f<zyW";
      e[50] = "&!)6TL%+o4.@,-\u0016-\u0015J'&+#JO<A\u007f6P\u00192}*7B\u0013@";
      e[51] = "-\u0007\u000b^8:/[\u0003\u0012R¥\u0016Q\u0018]7:p\\\fF Q";
      e[52] = "\u0010JNPU\u000f]J\t\u0010:ȼ-\u0013\u0013\u0011YE@\u0016J\u001eS";
      e[53] = "{B\u0004\u0011-L)\u0000G\u0014]\u0006KBZ\tgU%\u0000FKb*{\u0016FK\"D9\n\u0004N]";
      e[54] = "?GY#hJ}[\u001b&\u0017IiOZFvXo#\u0011}o\u001epMSa-\u001b\u000f\u0019Gg(\u001avQQ|q$";
      e[55] = "I$VcgSG{Sx\u0000\u0001Dc|\u007fB\u0015Nyrnb\u0003Bc5bxTXn\rtn\u0003N\u001f";
      e[56] = "\u0018\u000b\u007f\u0005H5\u0010[h@(%\u001fJuSL?\u0000]\u0014WVe\u001c@~]Dd\u00150";
      e[57] = "\u001e\u0019\u0015Ssm\u001cE\u001d\u001f\u0019ՠ%\u001e\u0011\\&8\\V\u0007G\u007f";
      e[58] = "F\u00115_%\u0006EO:AXXV\u0018%S$^Pu2W$UE\t=]d]*";
      e[59] = "\u0001ZNu\u001b(\rWOu+\u007f\u0006\u0013H\u007f+pR\u0011O>\u0011|_\u0010O\u000e";
      e[60] = "Q\u0018-aM+TA\"k|9\u0015\u001foo|,T\u0015,b\u0017$\u0004\u0002i\u0002\u0015=\u0011Na>@<\u0003D\u0013";
      e[61] = "\u0016\u0002\u0012NR\u000f\u001eG\u0002\u0010?VN@\u00138^VB@o\u0015\u0005\tPB^\u0017\u0005P\u001f;";
      e[62] = "TqJ\bBZ\u001b<]\u0000xƃi{RNGY\u00103DU\u001eg\u0000:J\u0000\n[U;X\nx";
      e[63] = "sD\u00172Hz>DPr'čNOH'B|qL\u0016(\\";
      e[64] = "\t6\u000f\u0013\u0000\\\u0005;\u000e\u00130\u0001\u0005\u0007\u0018\u0016\u000b\b\u001bm\u0012\u0004\n\u0001keD\u0012KVQiI\u0013Kf";
      e[65] = "\u000b&FF\u0010iF&\u0001\u0006\u007f}[=3T\u0016nK;\u00109OvN{\u0002W\rj\f~}[NhMqGWCiMA";
      e[66] = "\u00075D|ek\u001e?\u001a`\u0001х|-\u00164xf\u00154\u001cjd";
      e[67] = "Py._i\u000eR%&\u0013\u0003ԣk8.K`\u0015\u0005?'@{";
      e[68] = "l@hO\u000f\u0007~[yL`D\u000f\u000ebOZ\u0017aL~\r_h?Z~\r\u001f\u0006}F<\b`";
      e[69] = "LSZ\t\u0005Q\u0003\u001eM\u0001?խqYBO\u0000R\b\u0011TTYl";
      e[70] = "Q]\u0010:\u001fmHZ\u00187v<@Qy'\bnBM\u0013-\u001aoK=C,\bj\u0012D\u000b:\u00133,";
      e[71] = "d\r-]\u00190!\\g\u0002k.7Kq/\f30Tsd\u0006/ [p\u0014\u000b0!5&\u0002\u0015j`Ln\u0014\u000e3^";
      e[72] = "ZZ)\u0014$q\u001f\u000bcKVn\r\u0006\u007fD:_\u0007\u0004vL9\u0014\r\u0018fC:d\u0000\u0007g-lr\u001e]&T$d\u0005\u0004\u0018";
      e[73] = "r`PV Akj\u000eJDѴ\tj\u001aQtZ5?\u001bC~(";
      e[74] = "}i4.=\f2$#&\u0007Ϫ@c,h8\u000f9+:sa1";
      e[75] = "d\u0006Tx\t&)\u0006\u00138fԺY\nVa\f!%\u0011\u0012kW]";
      e[76] = "h\u0004no3``A~1^0!\\h+%]k[mh`$#Mv1^";
      e[77] = "%\u0018nB/[h\u0018)\u0002@I\u0018@j_yYa\u0006h\u0001} '@7\u00049YaBi\u0000@";
      e[78] = "x-*\u0004\u001b-vr/\u001f|\u007fuj\u0000\u0018>k\u007fp\u0000\u0019\u0006yi\u0016/\u0003Ckbs,\t\u0005i\u0018";
      e[79] = "\u0016}\u0007O0vF?C\nQ$\u0002l\u0011\r<\u0004\u001fd\u001d\u00187#xn\u001aN5pDn\t\r=O";
      e[80] = "caUK*_0=J\u0013QŬ\u0000h\u000bUiY=`NE7";
      e[81] = ",co30^ac(s_ս\u0011>22`\u001bhv$)9";
      e[82] = "7xGi\u0017^;uFi'\u0005;\u0011G\u007f\\\t35=jB\t>tR-Y\u001alITiYT'u\u0001hK^U";
      e[83] = "CND%;MA\u0012LiQϮxH\u001b6 L\u0013JG>l";
      e[84] = "b/.\u0016:9o;5\u0001Q%d1=\b-2s\u00101\u001a-\"s3\\\u001c3`ma`\u001c #e^5\b/o{b`\t=e\t";
      e[85] = "\u0018\u001c6v\u001b\rF\u0006lkgŗ#Vcq]\u001fM\u0014\u007f3X`J\u001dy9\u0015\\\u001f\u001ck3g";
      e[86] = "m\u001bd\u0000\u0005< \u001b#@j\u038dP\u0017f\u0019\u0000;,\f\"\u0013[G";
      e[87] = "m\u0004 >\u0002\u0001c[%%eS`C\n\">@w^%6e\fiGy&\u000bNu\u0005|Y";
      e[88] = "Re.\u0012\r\tP9&^gŎi%)\u001c\u0004\u000f\u0011(0\u001d\u0017b";
      e[89] = "jo=({\u0017(s\u007f-\u0004\u0014#v,v\u007f85m\"hi23p(\u00124\u001d\"1:|v\u0001`4E(b\u0007e5<`t\u001c<\u000b";
      e[90] = " \u0018\u0005z?(/\u0012ErP2 \u0005\u0005\u0016=*v\u001b\t|78w\u0012y";
      e[91] = "BT(\u0007VJA^n\u0005,NXYm\u0015PH^4z\u0011PCKHu\u001b\u0010K$";
      e[92] = "a<1\u001c\b\u000fc`9PbˀZ;k\\[\u0016?~:\u0016\u0004d";
      e[93] = "]z\u001d`n$\u0010zZ \u0001щ``Fvq6XyA~|";
      e[94] = " p0T@5\",8\u0018*ղ\u001b*5EJ`*+8UJ";
      e[95] = "|#&w%\u0018q:'dH\u001al)8o4\r{F'm*\n?7;h)\u001d\u0001/\"jx\u0012=z#xr`";
      e[96] = "%\u001aW*,$-_GtAxgoKh,r`DPcA#z]\u0015,8klFL\u0012";
      e[97] = "\u0006IWVyMDU\u0015S\u0006Y[UK\u0005mN6UIQ6\u0013SKT\u0010\u007f#NK\u0012\\6FPVS\u0015\u0006\u0013RU\u0015\u0013hQN\u0017\u0010l";
      e[98] = "S\u001afa#\u0019\u0016K,>QɫiO-&?\u0010\u0019B2'QF\u000f\\hf(\u000e\u0019G1X8\u0007\u0017\u0012%dm\u0006\u0005\u0018W";
      e[99] = "9\\\u0018yY\b6VXq6\u0014=J\"xF\bT\u000b\u0002k\tJ-C\u0014pPt";
      e[100] = "2Vq'OD\u007fV6g ɧ\u000fQq;GX2_.>\\?5W4g\u001eF}A/> ";
      e[101] = "Y|\u001b8l2@{\u00135\u0005aCz\u000e!dl_\u001c\u001f6>dTv\u0015$?m$&\u00146:4]n\u0002-c\n";
      e[102] = "\u0010\u00127MJd\u001d\r6#Iy\u0001&(GK\u0014DQ4\u001bK)L\u0014$E&";
      e[103] = "\u001fXHY\t#J\u0016PZr\"\u0001PE\u0019r\u007f\u001fR\u0018\u001c\u001c=\u0003\u0010\u001dc\u0017!\u0019M_\u0000\u001frE\u0010\"\n\t1KX\u001e_\b#A*";
      e[104] = "-B=\u00034\u0003`BzC[ϯ\u0010\\`\r>\u001e+\u001fgF:xy^xL)D,_jF[";
      e[105] = "\f~cQn8\u000f lO\u0013n\fv\tYm<\u000ejcS\u007f=\u0007\u001a3Rm8^c{Dva`";
      e[106] = "O0a8d?\u00020&x\u000bӱr;>-n9M8`\"pD";
      e[107] = "]~WW\u0005\u001cU.@\u0012e\u001bZ>Q\u0012\u0004\u001eS$N\u0005e\u001aI~R\u0018\u000f\u0010[\u007f[h_\u0011Iz\u0002\u0011\u0017\u0007R#<";
      e[108] = "\u001fu/,p1Kpj;M4E\u007f},0+C\u001fyp? \u001ex+?7=.vk>}=\u0012#j,wO";
      e[109] = "\u0016\u0014P\u001f3\u000b\u0000\u0002\u0007\tB\\\u001d\u0010j^&KJ\u0013\u0004\u001c:\tOl\nU!T\u0017Q\u0004\n$Op";
      e[110] = ">V\\\u001dz\u0011oD\u0003Q\u0004\u00003WuHe\u0006%FG,eRgEAGn\u0000?M<";
      e[111] = "\b~O#V.\n\"Go<Ǿ3yK,\u0003{J1]7Z";
      e[112] = "9_!\u001b\u0005Ht_f[jɡ\u0004S#\u0002\u0000OxHg\b[3mCdT\u0018\u000f8Bv^j";
      e[113] = "18IY\u0017x4aFS&~u3\u001eFK^h8\u0019[Ihu7\u000b[As\u000fn\u0013B\u001cja,\u000f\u0000\u0019\u0015?:\u000f\u0000Y{}&M\u0005&+i`\u0014\u000bK.0o\u001e:";
      e[114] = "\u0002 G2^\u0017\u0013z]l;\u0013\u001f'_fA\u0019\u001e-'t\u0000\u0015\u001e#Ct\u000b\t\u0016B]m[E\u001d-L7A\u001bx";
      e[115] = "90\u0007YL*t0@\u0019#Ҝ\u0004>GX\u0013#8kFJ\u0019Q";
      e[116] = "3(@\u0015ynvy\nJ\u000bqd\u007f\u0010Wwfs[\u0016Jejf\u0010\u001cVuee`\u0011It\u000bc+\u001a\u0013k`k{\rV\u000bbrnA^77s|K,";
      e[117] = "\u0012i,\nV-_ikJ9\u038b/n,\u0016^1\u0012`s\u0013EV";
      e[118] = "uM`$ 3v\u0013o:]w~SvA'ny\u0014o.64cJ\n(&r)[6}'`#)";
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
               var12 = b(1509563559712560L, 0L);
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
               var23 = b(1509563559712560L, 0L);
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
               var23 = b(1509563559712560L, 0L);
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
         if (var8 != 'R' && var8 != 'i' && var8 != 'q' && var8 != 'b') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 226) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 231) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'R') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'i') {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'q') {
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
         throw new RuntimeException("org/rusherhack/client/impl/C_C0940A" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
