package org.rusherhack.client.impl.render;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.utils.IOUtils;

public final class RenderImpl5 {
   private static final HashMap<String, NamedImpl> Module_406737 = new HashMap<>();
   private static boolean Ώ;
   private static final HashMap<String, NamedImpl2> ListItemContent$3 = new HashMap<>();

   public static NamedImpl2 C_03B6(String var0) {
      return (NamedImpl2)HashMap.get(String.toLowerCase());
   }

   public static Iterable<NamedImpl2> C_0104() {
      return HashMap.values();
   }

   static {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      Ώ = (var10000 != 0);
      List var11 = List.of(DispatchException.$("<#\u0018\"\u000b(\u000b"), Notification.$("\u0012F,a*B1M+n7M7\u000e\u0015F<J-N"));
      File var12 = new File(RusherhackImpl49.ˠ, DispatchException.$("\f)\u00042\u0019"));
      File.mkdirs();
      Iterator var13 = List.iterator();

      while (Iterator.hasNext()) {
         String var14 = (String)Iterator.next();
         File var15 = new File(var12, var14 + ".ttf");

         try {
            Class<RenderImpl5> var31 = RenderImpl5.class;
            InputStream var16 = Class.getResourceAsStream("/rusherhack/fonts/" + var14 + ".ttf");

            try {
               InputStream var22 = var16;
               IOUtils.writeToFile(var15, var22);
            } catch (Throwable var25) {
               label34: {
                  if (var16 != null) {
                     try {
                        var10000 = (int)var16;
                        InputStream.close();
                        break label34;
                     } catch (Throwable var24) {
                        Throwable.addSuppressed(var24);
                     }
                  }

                  var10000 = (int)var25;
               }

               throw var10000;
            }

            if (var16 != null) {
               InputStream.close();
            }
         } catch (Throwable var26) {
            String var10001 = Notification.$("e9J4F<\u0003,LxO7B<\u0003:V6G4F<\u0003>L6Wb\u0003");
            int var10004 = 3 & 5;
            Object[] var28 = new Object[3 & 5];
            int var29 = 1;
            var29 = 3 >> 2;
            boolean var10006 = true;
            var28[var29] = var14;
            Object[] var23 = var28;
            ILog.warn(var10001, var23);
         }
      }
   }

   public static NamedImpl Ĉ(String var0) {
      return (NamedImpl)HashMap.get(String.toLowerCase());
   }

   public static void C_03B5() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/render/C_021A.Module_5F6448 ()[Ljava/lang/String;
      // 003: astore 2
      // 004: getstatic org/rusherhack/client/impl/render/RenderImpl5.Ώ Z
      // 007: ifeq 012
      // 00a: return
      // 00b: checkcast java/lang/Throwable
      // 00e: invokestatic org/rusherhack/client/impl/render/RenderImpl5.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 011: athrow
      // 012: getstatic org/rusherhack/client/impl/render/RenderImpl5.Module_406737 Ljava/util/HashMap;
      // 015: invokestatic java/util/HashMap.clear ()V
      // 018: getstatic org/rusherhack/client/impl/render/RenderImpl5.ListItemContent$3 Ljava/util/HashMap;
      // 01b: invokestatic java/util/HashMap.clear ()V
      // 01e: invokestatic org/rusherhack/client/impl/render/RenderImpl5.ƒ ()Ljava/util/List;
      // 021: invokestatic java/util/List.iterator ()Ljava/util/Iterator;
      // 024: astore 3
      // 025: aload 3
      // 026: invokestatic java/util/Iterator.hasNext ()Z
      // 029: ifeq 181
      // 02c: aload 3
      // 02d: invokestatic java/util/Iterator.next ()Ljava/lang/Object;
      // 030: checkcast java/nio/file/Path
      // 033: astore 4
      // 035: aload 4
      // 037: bipush 5
      // 038: bipush 3
      // 039: ishr
      // 03a: bipush 1
      // 03b: dup
      // 03c: pop2
      // 03d: anewarray 152
      // 040: bipush 1
      // 041: dup
      // 042: pop2
      // 043: astore 13
      // 045: checkcast java/nio/file/Path
      // 048: aload 13
      // 04a: checkcast [Ljava/nio/file/LinkOption;
      // 04d: invokestatic java/nio/file/Files.isDirectory (Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z
      // 050: aload 2
      // 051: ifnull 13b
      // 054: ifeq 137
      // 057: goto 061
      // 05a: checkcast java/lang/Throwable
      // 05d: invokestatic org/rusherhack/client/impl/render/RenderImpl5.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 060: athrow
      // 061: aload 4
      // 063: bipush 5
      // 064: bipush 3
      // 065: ishr
      // 066: bipush 1
      // 067: dup
      // 068: pop2
      // 069: anewarray 259
      // 06c: bipush 1
      // 06d: dup
      // 06e: pop2
      // 06f: astore 14
      // 071: checkcast java/nio/file/Path
      // 074: aload 14
      // 076: checkcast [Ljava/nio/file/FileVisitOption;
      // 079: invokestatic java/nio/file/Files.walk (Ljava/nio/file/Path;[Ljava/nio/file/FileVisitOption;)Ljava/util/stream/Stream;
      // 07c: dup
      // 07d: astore 5
      // 07f: astore 4
      // 081: aload 5
      // 083: astore 6
      // 085: aload 5
      // 087: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/render/RenderImpl5.lambda$loadFonts$0 (Ljava/nio/file/Path;)Z, (Ljava/nio/file/Path;)Z ]
      // 08c: checkcast java/util/function/Predicate
      // 08f: invokestatic java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream;
      // 092: invokedynamic test ()Ljava/util/function/Predicate; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)Z, org/rusherhack/client/impl/render/RenderImpl5.lambda$loadFonts$1 (Ljava/nio/file/Path;)Z, (Ljava/nio/file/Path;)Z ]
      // 097: checkcast java/util/function/Predicate
      // 09a: invokestatic java/util/stream/Stream.filter (Ljava/util/function/Predicate;)Ljava/util/stream/Stream;
      // 09d: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/render/RenderImpl5.lambda$loadFonts$2 (Ljava/nio/file/Path;)V, (Ljava/nio/file/Path;)V ]
      // 0a2: checkcast java/util/function/Consumer
      // 0a5: invokestatic java/util/stream/Stream.forEach (Ljava/util/function/Consumer;)V
      // 0a8: aload 6
      // 0aa: aload 2
      // 0ab: ifnull 0c2
      // 0ae: ifnull 0f4
      // 0b1: aload 4
      // 0b3: aload 6
      // 0b5: invokestatic java/util/stream/Stream.close ()V
      // 0b8: goto 0c2
      // 0bb: checkcast java/lang/Throwable
      // 0be: invokestatic org/rusherhack/client/impl/render/RenderImpl5.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0c1: athrow
      // 0c2: goto 0f6
      // 0c5: astore 7
      // 0c7: aload 6
      // 0c9: aload 2
      // 0ca: ifnull 0dc
      // 0cd: ifnull 0f1
      // 0d0: goto 0da
      // 0d3: checkcast java/lang/Throwable
      // 0d6: invokestatic org/rusherhack/client/impl/render/RenderImpl5.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0d9: athrow
      // 0da: aload 6
      // 0dc: invokestatic java/util/stream/Stream.close ()V
      // 0df: aload 7
      // 0e1: aload 2
      // 0e2: ifnonnull 0f3
      // 0e5: astore 8
      // 0e7: aload 7
      // 0e9: aload 8
      // 0eb: checkcast java/lang/Throwable
      // 0ee: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 0f1: aload 7
      // 0f3: athrow
      // 0f4: aload 4
      // 0f6: ifnull 137
      // 0f9: aload 4
      // 0fb: invokestatic java/util/stream/Stream.close ()V
      // 0fe: goto 137
      // 101: checkcast java/lang/Throwable
      // 104: invokestatic org/rusherhack/client/impl/render/RenderImpl5.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 107: athrow
      // 108: astore 6
      // 10a: aload 4
      // 10c: aload 2
      // 10d: ifnull 11f
      // 110: ifnull 134
      // 113: goto 11d
      // 116: checkcast java/lang/Throwable
      // 119: invokestatic org/rusherhack/client/impl/render/RenderImpl5.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 11c: athrow
      // 11d: aload 4
      // 11f: invokestatic java/util/stream/Stream.close ()V
      // 122: aload 6
      // 124: aload 2
      // 125: ifnonnull 136
      // 128: astore 7
      // 12a: aload 6
      // 12c: aload 7
      // 12e: checkcast java/lang/Throwable
      // 131: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // 134: aload 6
      // 136: athrow
      // 137: bipush 1
      // 138: dup
      // 139: dup
      // 13a: pop2
      // 13b: putstatic org/rusherhack/client/impl/render/RenderImpl5.Ώ Z
      // 13e: goto 025
      // 141: astore 5
      // 143: getstatic org/rusherhack/client/RusherhackImpl49.Module_E56D34 Lorg/rusherhack/core/logging/Logger;
      // 146: ldc_w "\u001dQ*L*\u0003/K1O=\u00034L9G1M?\u0003>L6W+\u0019xXh^"
      // 149: checkcast java/lang/String
      // 14c: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 14f: bipush 2
      // 150: bipush 1
      // 151: dup
      // 152: pop2
      // 153: anewarray 4
      // 156: bipush 1
      // 157: dup
      // 158: pop2
      // 159: dup
      // 15a: bipush 3
      // 15b: bipush 3
      // 15c: ixor
      // 15d: bipush 1
      // 15e: dup
      // 15f: pop2
      // 160: aload 5
      // 162: invokestatic java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 165: aastore
      // 166: dup
      // 167: bipush 3
      // 168: bipush 1
      // 169: ishr
      // 16a: dup
      // 16b: dup
      // 16c: pop2
      // 16d: aload 5
      // 16f: aastore
      // 170: astore 15
      // 172: checkcast java/lang/String
      // 175: aload 15
      // 177: checkcast [Ljava/lang/Object;
      // 17a: invokestatic org/rusherhack/core/logging/ILog.error (Ljava/lang/String;[Ljava/lang/Object;)V
      // 17d: aload 2
      // 17e: ifnonnull 025
      // 181: return
      // try (66 -> 76): 88 java/lang/Throwable
      // try (97 -> 99): 102 java/lang/Throwable
      // try (64 -> 88): 117 java/lang/Throwable
      // try (88 -> 109): 117 java/lang/Throwable
      // try (126 -> 128): 131 java/lang/Throwable
      // try (22 -> 88): 144 java/lang/Throwable
      // try (88 -> 143): 144 java/lang/Throwable
   }

   private static List<Path> ƒ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IllegalStateException: Invalid switch case set: [[const(1)], [const(2)], [const(3)], [null]] for selector of type Lnet/minecraft/class_156$class_158;
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchHeadExprent.checkExprTypeBounds(SwitchHeadExprent.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExpr(VarTypeProcessor.java:156)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.checkTypeExprent(VarTypeProcessor.java:137)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.lambda$processVarTypes$2(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.flow.DirectGraph.iterateExprents(DirectGraph.java:114)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.processVarTypes(VarTypeProcessor.java:125)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarTypeProcessor.calculateVarTypes(VarTypeProcessor.java:44)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarVersionsProcessor.setVarVersions(VarVersionsProcessor.java:68)
      //   at org.jetbrains.java.decompiler.modules.decompiler.vars.VarProcessor.setVarVersions(VarProcessor.java:47)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:241)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/render/C_021A.Module_5F6448 ()[Ljava/lang/String;
      // 003: new java/util/ArrayList
      // 006: dup
      // 007: invokespecial java/util/ArrayList.<init> ()V
      // 00a: dup
      // 00b: astore 3
      // 00c: getstatic org/rusherhack/client/RusherhackImpl49.ˠ Ljava/io/File;
      // 00f: invokestatic java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 012: bipush 5
      // 013: bipush 2
      // 014: ishr
      // 015: dup
      // 016: dup
      // 017: pop2
      // 018: anewarray 20
      // 01b: bipush 1
      // 01c: dup
      // 01d: pop2
      // 01e: dup
      // 01f: bipush 3
      // 020: bipush 4
      // 021: iand
      // 022: bipush 1
      // 023: dup
      // 024: pop2
      // 025: ldc "\f)\u00042\u0019"
      // 027: checkcast java/lang/String
      // 02a: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 02d: aastore
      // 02e: astore 8
      // 030: checkcast java/lang/String
      // 033: aload 8
      // 035: checkcast [Ljava/lang/String;
      // 038: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 03b: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 03e: pop
      // 03f: astore 2
      // 040: aload 3
      // 041: aload 2
      // 042: ifnull 30b
      // 045: ldc_w "I9U9\r0L5F"
      // 048: checkcast java/lang/String
      // 04b: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 04e: checkcast java/lang/String
      // 051: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 054: ldc_w "/lib/fonts"
      // 057: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\u0001" ]
      // 05c: bipush 5
      // 05d: bipush 3
      // 05e: ishr
      // 05f: bipush 1
      // 060: dup
      // 061: pop2
      // 062: anewarray 20
      // 065: bipush 1
      // 066: dup
      // 067: pop2
      // 068: astore 9
      // 06a: checkcast java/lang/String
      // 06d: aload 9
      // 06f: checkcast [Ljava/lang/String;
      // 072: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 075: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 078: pop
      // 079: getstatic org/rusherhack/client/impl/render/Render$13.ե [I
      // 07c: invokestatic net/minecraft/class_156.method_668 ()Lnet/minecraft/class_156$class_158;
      // 07f: invokestatic net/minecraft/class_156$class_158.ordinal ()I
      // 082: iaload
      // 083: tableswitch 647 1 3 32 209 443
      // 09c: checkcast java/lang/Throwable
      // 09f: invokestatic org/rusherhack/client/impl/render/RenderImpl5.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0a2: athrow
      // 0a3: aload 3
      // 0a4: goto 0ae
      // 0a7: checkcast java/lang/Throwable
      // 0aa: invokestatic org/rusherhack/client/impl/render/RenderImpl5.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 0ad: athrow
      // 0ae: bipush 0
      // 0af: ifne 0ae
      // 0b2: ldc_w "\u0011#\b.\u000f8"
      // 0b5: checkcast java/lang/String
      // 0b8: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0bb: checkcast java/lang/String
      // 0be: invokestatic java/lang/System.getenv (Ljava/lang/String;)Ljava/lang/String;
      // 0c1: bipush 3
      // 0c2: bipush 5
      // 0c3: iand
      // 0c4: dup
      // 0c5: dup
      // 0c6: pop2
      // 0c7: anewarray 20
      // 0ca: bipush 1
      // 0cb: dup
      // 0cc: pop2
      // 0cd: dup
      // 0ce: bipush 2
      // 0cf: bipush 5
      // 0d0: iand
      // 0d1: bipush 1
      // 0d2: dup
      // 0d3: pop2
      // 0d4: ldc_w "e7M,P"
      // 0d7: checkcast java/lang/String
      // 0da: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0dd: aastore
      // 0de: astore 10
      // 0e0: checkcast java/lang/String
      // 0e3: aload 10
      // 0e5: checkcast [Ljava/lang/String;
      // 0e8: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 0eb: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 0ee: pop
      // 0ef: aload 3
      // 0f0: ldc_w "+\u0016:\u0002+\u0012+"
      // 0f3: checkcast java/lang/String
      // 0f6: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 0f9: checkcast java/lang/String
      // 0fc: invokestatic java/lang/System.getenv (Ljava/lang/String;)Ljava/lang/String;
      // 0ff: bipush 3
      // 100: bipush 1
      // 101: dup
      // 102: pop2
      // 103: anewarray 20
      // 106: bipush 1
      // 107: dup
      // 108: pop2
      // 109: dup
      // 10a: bipush 3
      // 10b: bipush 3
      // 10c: ixor
      // 10d: bipush 1
      // 10e: dup
      // 10f: pop2
      // 110: ldc_w "n1@*L+L>W"
      // 113: checkcast java/lang/String
      // 116: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 119: aastore
      // 11a: dup
      // 11b: bipush 3
      // 11c: bipush 1
      // 11d: ishr
      // 11e: dup
      // 11f: dup
      // 120: pop2
      // 121: ldc_w "=/\u0004\"\u00051\u0019"
      // 124: checkcast java/lang/String
      // 127: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 12a: aastore
      // 12b: dup
      // 12c: bipush 2
      // 12d: bipush 1
      // 12e: dup
      // 12f: pop2
      // 130: ldc_w "e7M,P"
      // 133: checkcast java/lang/String
      // 136: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 139: aastore
      // 13a: astore 11
      // 13c: checkcast java/lang/String
      // 13f: aload 11
      // 141: checkcast [Ljava/lang/String;
      // 144: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 147: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 14a: pop
      // 14b: aload 3
      // 14c: areturn
      // 14d: checkcast java/lang/Throwable
      // 150: invokestatic org/rusherhack/client/impl/render/RenderImpl5.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 153: athrow
      // 154: aload 3
      // 155: ldc_w "\u001f5\u000f4D.\u0005+\u000f"
      // 158: checkcast java/lang/String
      // 15b: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 15e: checkcast java/lang/String
      // 161: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 164: bipush 3
      // 165: bipush 1
      // 166: dup
      // 167: pop2
      // 168: anewarray 20
      // 16b: bipush 1
      // 16c: dup
      // 16d: pop2
      // 16e: dup
      // 16f: bipush 3
      // 170: bipush 4
      // 171: iand
      // 172: bipush 1
      // 173: dup
      // 174: pop2
      // 175: ldc_w "vO7@9O"
      // 178: checkcast java/lang/String
      // 17b: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 17e: aastore
      // 17f: dup
      // 180: bipush 3
      // 181: bipush 1
      // 182: ishr
      // 183: dup
      // 184: dup
      // 185: pop2
      // 186: ldc_w "\u0019.\u000b4\u000f"
      // 189: checkcast java/lang/String
      // 18c: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 18f: aastore
      // 190: dup
      // 191: bipush 2
      // 192: bipush 1
      // 193: dup
      // 194: pop2
      // 195: ldc_w "E7M,P"
      // 198: checkcast java/lang/String
      // 19b: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 19e: aastore
      // 19f: astore 12
      // 1a1: checkcast java/lang/String
      // 1a4: aload 12
      // 1a6: checkcast [Ljava/lang/String;
      // 1a9: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 1ac: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 1af: pop
      // 1b0: aload 3
      // 1b1: ldc_w "\u001f5\u000f4D.\u0005+\u000f"
      // 1b4: checkcast java/lang/String
      // 1b7: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1ba: checkcast java/lang/String
      // 1bd: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 1c0: bipush 2
      // 1c1: bipush 3
      // 1c2: ixor
      // 1c3: dup
      // 1c4: dup
      // 1c5: pop2
      // 1c6: anewarray 20
      // 1c9: bipush 1
      // 1ca: dup
      // 1cb: pop2
      // 1cc: dup
      // 1cd: bipush 3
      // 1ce: bipush 3
      // 1cf: ixor
      // 1d0: bipush 1
      // 1d1: dup
      // 1d2: pop2
      // 1d3: ldc_w "vE7M,P"
      // 1d6: checkcast java/lang/String
      // 1d9: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1dc: aastore
      // 1dd: astore 13
      // 1df: checkcast java/lang/String
      // 1e2: aload 13
      // 1e4: checkcast [Ljava/lang/String;
      // 1e7: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 1ea: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 1ed: pop
      // 1ee: aload 3
      // 1ef: ldc_w "i\u001f5\u0018i\u0019.\u000b4\u000fi\f)\u00042\u0019"
      // 1f2: checkcast java/lang/String
      // 1f5: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1f8: bipush 5
      // 1f9: bipush 3
      // 1fa: ishr
      // 1fb: bipush 1
      // 1fc: dup
      // 1fd: pop2
      // 1fe: anewarray 20
      // 201: bipush 1
      // 202: dup
      // 203: pop2
      // 204: astore 14
      // 206: checkcast java/lang/String
      // 209: aload 14
      // 20b: checkcast [Ljava/lang/String;
      // 20e: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 211: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 214: pop
      // 215: aload 3
      // 216: ldc_w "wV+QwO7@9OwP0B*FwE7M,P"
      // 219: checkcast java/lang/String
      // 21c: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 21f: bipush 3
      // 220: bipush 4
      // 221: iand
      // 222: bipush 1
      // 223: dup
      // 224: pop2
      // 225: anewarray 20
      // 228: bipush 1
      // 229: dup
      // 22a: pop2
      // 22b: astore 15
      // 22d: checkcast java/lang/String
      // 230: aload 15
      // 232: checkcast [Ljava/lang/String;
      // 235: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 238: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 23b: pop
      // 23c: aload 3
      // 23d: areturn
      // 23e: aload 3
      // 23f: ldc_w "\u001f5\u000f4D.\u0005+\u000f"
      // 242: checkcast java/lang/String
      // 245: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 248: checkcast java/lang/String
      // 24b: invokestatic java/lang/System.getProperty (Ljava/lang/String;)Ljava/lang/String;
      // 24e: bipush 2
      // 24f: bipush 1
      // 250: dup
      // 251: pop2
      // 252: anewarray 20
      // 255: bipush 1
      // 256: dup
      // 257: pop2
      // 258: dup
      // 259: bipush 3
      // 25a: bipush 4
      // 25b: iand
      // 25c: bipush 1
      // 25d: dup
      // 25e: pop2
      // 25f: ldc_w "o1A*B*Z"
      // 262: checkcast java/lang/String
      // 265: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 268: aastore
      // 269: dup
      // 26a: bipush 3
      // 26b: bipush 5
      // 26c: iand
      // 26d: dup
      // 26e: dup
      // 26f: pop2
      // 270: ldc_w ",)\u00042\u0019"
      // 273: checkcast java/lang/String
      // 276: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 279: aastore
      // 27a: astore 16
      // 27c: checkcast java/lang/String
      // 27f: aload 16
      // 281: checkcast [Ljava/lang/String;
      // 284: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 287: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 28a: pop
      // 28b: aload 3
      // 28c: ldc_w "wo1A*B*Z"
      // 28f: checkcast java/lang/String
      // 292: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 295: bipush 2
      // 296: bipush 3
      // 297: ixor
      // 298: dup
      // 299: dup
      // 29a: pop2
      // 29b: anewarray 20
      // 29e: bipush 1
      // 29f: dup
      // 2a0: pop2
      // 2a1: dup
      // 2a2: bipush 2
      // 2a3: bipush 5
      // 2a4: iand
      // 2a5: bipush 1
      // 2a6: dup
      // 2a7: pop2
      // 2a8: ldc_w ",)\u00042\u0019"
      // 2ab: checkcast java/lang/String
      // 2ae: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2b1: aastore
      // 2b2: astore 17
      // 2b4: checkcast java/lang/String
      // 2b7: aload 17
      // 2b9: checkcast [Ljava/lang/String;
      // 2bc: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 2bf: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 2c2: pop
      // 2c3: aload 3
      // 2c4: ldc_w "\f\u000bZ+W=N"
      // 2c7: checkcast java/lang/String
      // 2ca: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2cd: bipush 2
      // 2ce: bipush 1
      // 2cf: dup
      // 2d0: pop2
      // 2d1: anewarray 20
      // 2d4: bipush 1
      // 2d5: dup
      // 2d6: pop2
      // 2d7: dup
      // 2d8: bipush 3
      // 2d9: bipush 4
      // 2da: iand
      // 2db: bipush 1
      // 2dc: dup
      // 2dd: pop2
      // 2de: ldc_w "&/\b4\u000b4\u0013"
      // 2e1: checkcast java/lang/String
      // 2e4: invokestatic org/rusherhack/core/command/exceptions/DispatchException.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2e7: aastore
      // 2e8: dup
      // 2e9: bipush 2
      // 2ea: bipush 3
      // 2eb: ixor
      // 2ec: dup
      // 2ed: dup
      // 2ee: pop2
      // 2ef: ldc_w "e7M,P"
      // 2f2: checkcast java/lang/String
      // 2f5: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 2f8: aastore
      // 2f9: astore 18
      // 2fb: checkcast java/lang/String
      // 2fe: aload 18
      // 300: checkcast [Ljava/lang/String;
      // 303: invokestatic java/nio/file/Path.of (Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;
      // 306: invokestatic java/util/List.add (Ljava/lang/Object;)Z
      // 309: pop
      // 30a: aload 3
      // 30b: areturn
   }

   public static Iterable<NamedImpl> C_01EA() {
      return HashMap.values();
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
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
