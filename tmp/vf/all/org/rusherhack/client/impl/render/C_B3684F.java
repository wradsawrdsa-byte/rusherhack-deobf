package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.textures.GpuTexture;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1041;
import net.minecraft.class_11280;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_6367;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.screen.EventResizeDisplay;
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_B3684F {
   public static C_B3684F џ;
   private int ư;
   private static final int Ԗ;
   private final class_12137 ł;
   private ByteBuffer Ƴ;
   private ByteBuffer Ң;
   private final class_11280<C_01FDDB> ϡ;
   private final class_6367 Ϛ;
   private boolean T;
   private int С;
   private final class_6367 Ġ;
   private static boolean F;
   private static final long a = C_D10D50.a(1908062452364495286L, -5911142406751550445L, MethodHandles.lookup().lookupClass()).a(153764977522312L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;
   private static final Object[] h = new Object[142];
   private static final String[] i = new String[142];

   public void ȿ(class_276 var1, class_276 var2) {
      long var3 = a ^ 50015635022098L;
      CommandEncoder var10000 = c<"£">(c<"C">(-3341799417079155065L, var3), -3340022927851042211L, var3);
      GpuTexture var10001 = c<"£">(var1, -3339428121121332999L, var3);
      GpuTexture var10002 = c<"£">(var2, -3339428121121332999L, var3);
      boolean var10004 = true;
      var10004 = true;
      int var10003 = 3 >> 2;
      int var10005 = 1;
      var10005 = 2 & 5;
      boolean var10008 = true;
      int var10007 = 2 & 5;
      boolean var10009 = true;
      c<"£">(
         var10000,
         var10001,
         var10002,
         var10005,
         var10005,
         var10003,
         var10005,
         var10007,
         c<"ç">(var1, -3340919815939104880L, var3),
         c<"ç">(var1, -3340444479182116300L, var3),
         -3339789148072483079L,
         var3
      );
   }

   public void ʑ(class_276 param1, class_276 param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_B3684F.a J
      // 003: ldc2_w 112645486657063
      // 006: lxor
      // 007: lstore 5
      // 009: ldc2_w -3561089909699960874
      // 00c: lload 5
      // 00e: invokedynamic C (JJ)Z bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 013: istore 7
      // 015: aload 0
      // 016: fload 4
      // 018: fstore 0
      // 019: astore 4
      // 01b: aload 4
      // 01d: ldc2_w -3559299821231644613
      // 020: lload 5
      // 022: invokedynamic ç (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 027: iload 7
      // 029: ifne 076
      // 02c: ifeq 057
      // 02f: goto 03d
      // 032: ldc2_w -3558961229377197307
      // 035: lload 5
      // 037: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 03c: athrow
      // 03d: aload 4
      // 03f: ldc2_w -3558187070679961843
      // 042: lload 5
      // 044: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 049: goto 057
      // 04c: ldc2_w -3558961229377197307
      // 04f: lload 5
      // 051: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 056: athrow
      // 057: aload 4
      // 059: iload 7
      // 05b: ifne 094
      // 05e: ldc2_w -3560499641142095994
      // 061: lload 5
      // 063: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: goto 076
      // 06b: ldc2_w -3558961229377197307
      // 06e: lload 5
      // 070: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 075: athrow
      // 076: ifgt 07a
      // 079: return
      // 07a: aload 4
      // 07c: aload 1
      // 07d: aload 4
      // 07f: dup_x1
      // 080: ldc2_w -3562243005711666199
      // 083: lload 5
      // 085: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_6367; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08a: ldc2_w -3561491304686382435
      // 08d: lload 5
      // 08f: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 094: ldc2_w -3555540531422973172
      // 097: lload 5
      // 099: invokedynamic N (JJ)Lcom/mojang/blaze3d/vertex/VertexFormat; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09e: dup
      // 09f: aload 4
      // 0a1: ldc2_w -3560983708702195940
      // 0a4: lload 5
      // 0a6: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ab: ldc2_w -3562122446454037438
      // 0ae: lload 5
      // 0b0: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b5: ldc2_w -3555402808008065811
      // 0b8: lload 5
      // 0ba: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBuffer; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bf: astore 8
      // 0c1: aload 4
      // 0c3: ldc2_w -3558323939709823351
      // 0c6: lload 5
      // 0c8: invokedynamic ç (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0cd: ldc2_w -3562122446454037438
      // 0d0: lload 5
      // 0d2: invokedynamic £ (Ljava/lang/Object;JJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc2_w -3558424521468742383
      // 0da: lload 5
      // 0dc: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBuffer; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e1: astore 9
      // 0e3: ldc2_w -3565286586411561938
      // 0e6: lload 5
      // 0e8: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_11280; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ed: new org/rusherhack/client/impl/render/C_01FDDB
      // 0f0: dup
      // 0f1: aload 1
      // 0f2: ldc2_w -3560130489455099739
      // 0f5: lload 5
      // 0f7: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fc: i2f
      // 0fd: aload 1
      // 0fe: ldc2_w -3562047689733409535
      // 101: lload 5
      // 103: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 108: i2f
      // 109: fload 3
      // 10a: fload 0
      // 10b: invokespecial org/rusherhack/client/impl/render/C_01FDDB.<init> (FFFF)V
      // 10e: ldc2_w -3554675099238869983
      // 111: lload 5
      // 113: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 118: astore 3
      // 119: ldc2_w -3554817657482204750
      // 11c: lload 5
      // 11e: invokedynamic C (JJ)Lcom/mojang/blaze3d/systems/GpuDevice; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 123: ldc2_w -3562186941407931032
      // 126: lload 5
      // 128: invokedynamic £ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/systems/CommandEncoder; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: invokedynamic get ()Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, org/rusherhack/client/impl/render/C_B3684F.lambda$blur$1 ()Ljava/lang/String;, ()Ljava/lang/String; ]
      // 132: aload 4
      // 134: ldc2_w -3562243005711666199
      // 137: lload 5
      // 139: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_6367; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13e: ldc2_w -3560899222777525600
      // 141: lload 5
      // 143: invokedynamic £ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 148: ldc2_w -3554476727516916716
      // 14b: lload 5
      // 14d: invokedynamic C (JJ)Ljava/util/OptionalInt; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: aconst_null
      // 153: ldc2_w -3558234851289421345
      // 156: lload 5
      // 158: invokedynamic C (JJ)Ljava/util/OptionalDouble; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w -3561966666487260154
      // 160: lload 5
      // 162: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/systems/RenderPass; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 167: astore 0
      // 168: aload 0
      // 169: bipush 3
      // 16a: bipush 3
      // 16b: ixor
      // 16c: aload 9
      // 16e: aload 0
      // 16f: dup_x1
      // 170: bipush 3
      // 171: bipush 3
      // 172: ixor
      // 173: sipush 25873
      // 176: ldc2_w 9088797141864005785
      // 179: lload 5
      // 17b: lxor
      // 17c: pop2
      // 17d: pop
      // 17e: ldc "9n1d5"
      // 180: aload 0
      // 181: dup_x1
      // 182: sipush 1476
      // 185: ldc2_w 4651025723284922440
      // 188: lload 5
      // 18a: lxor
      // 18b: pop2
      // 18c: pop
      // 18d: ldc "CktuTihanult"
      // 18f: aload 0
      // 190: ldc2_w -3562289996354133064
      // 193: lload 5
      // 195: invokedynamic N (JJ)Lcom/mojang/blaze3d/pipeline/RenderPipeline; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 19a: ldc2_w -3560069407398301278
      // 19d: lload 5
      // 19f: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1a4: ldc2_w -3559978910931929717
      // 1a7: lload 5
      // 1a9: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ae: aload 3
      // 1af: ldc2_w -3559860994853795754
      // 1b2: lload 5
      // 1b4: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b9: ldc2_w -3565695402563887606
      // 1bc: lload 5
      // 1be: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c3: aload 1
      // 1c4: ldc2_w -3558859450923412348
      // 1c7: lload 5
      // 1c9: invokedynamic £ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/textures/GpuTextureView; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ce: aload 4
      // 1d0: ldc2_w -3554549229154003479
      // 1d3: lload 5
      // 1d5: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_12137; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1da: ldc2_w -3560630395581364724
      // 1dd: lload 5
      // 1df: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e4: bipush 1
      // 1e5: dup
      // 1e6: pop2
      // 1e7: aload 8
      // 1e9: ldc2_w -3559157597397424340
      // 1ec: lload 5
      // 1ee: invokedynamic £ (Ljava/lang/Object;ILjava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f3: ldc2_w -3561035023557673716
      // 1f6: lload 5
      // 1f8: invokedynamic N (JJ)Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1fd: ldc2_w -3557854779188228455
      // 200: lload 5
      // 202: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 207: bipush 1
      // 208: dup
      // 209: pop2
      // 20a: bipush 2
      // 20b: bipush 5
      // 20c: iand
      // 20d: bipush 1
      // 20e: dup
      // 20f: pop2
      // 210: aload 4
      // 212: ldc2_w -3560499641142095994
      // 215: lload 5
      // 217: invokedynamic ç (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: bipush 3
      // 21d: bipush 1
      // 21e: ishr
      // 21f: dup
      // 220: dup
      // 221: pop2
      // 222: ldc2_w -3560182888828459118
      // 225: lload 5
      // 227: invokedynamic £ (Ljava/lang/Object;IIIIJJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 22c: aload 0
      // 22d: ifnull 27c
      // 230: aload 4
      // 232: aload 0
      // 233: ldc2_w -3558123313461794190
      // 236: lload 5
      // 238: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 23d: goto 27e
      // 240: astore 10
      // 242: aload 0
      // 243: iload 7
      // 245: ifne 25a
      // 248: ifnull 279
      // 24b: goto 259
      // 24e: ldc2_w -3558961229377197307
      // 251: lload 5
      // 253: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 258: athrow
      // 259: aload 0
      // 25a: ldc2_w -3558123313461794190
      // 25d: lload 5
      // 25f: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 264: aload 10
      // 266: iload 7
      // 268: ifeq 27b
      // 26b: astore 1
      // 26c: aload 10
      // 26e: aload 1
      // 26f: ldc2_w -3558494457688262309
      // 272: lload 5
      // 274: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 279: aload 10
      // 27b: athrow
      // 27c: aload 4
      // 27e: aload 4
      // 280: ldc2_w -3562243005711666199
      // 283: lload 5
      // 285: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_6367; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 28a: aload 2
      // 28b: ldc2_w -3561491304686382435
      // 28e: lload 5
      // 290: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 295: aload 4
      // 297: ldc2_w -3565286586411561938
      // 29a: lload 5
      // 29c: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_11280; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2a1: ldc2_w -3560852771592022104
      // 2a4: lload 5
      // 2a6: invokedynamic £ (Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2ab: return
   }

   private int Ô(float var1, float var2) {
      long var3 = a ^ 70758836854943L;
      int var10002 = b<"e">(18547, 3200948350189564878L ^ var3);
      boolean var10004 = true;
      long var10003 = -8057189459309903230L;
      this.ӌ(var10002);
      long var10001 = -8065549440178247223L;
      long var13 = -8059981994519937849L;
      class_1041 var5 = Globals.mc.method_22683();
      var10003 = -8053275725313031200L;
      var1 /= (float)var5.method_4486();
      long var22 = -8065837439626706353L;
      float var7 = 1.0F - var2 / (float)var5.method_4502();
      var10001 = -8057786329154952796L;
      float var12 = var1 * 2.0F - 1.0F;
      long var14 = -8058200314754481622L;
      this.Ң.putFloat(var12);
      long var15 = -8057786329154952796L;
      float var16 = var7 * 2.0F - 1.0F;
      var10003 = -8058200314754481622L;
      this.Ң.putFloat(var16);
      long var23 = -8057786329154952796L;
      long var10005 = -8058200314754481622L;
      this.Ң.putFloat(0.0F);
      var10005 = -8057786329154952796L;
      long var10006 = -8058200314754481622L;
      this.Ң.putFloat(var1);
      var10006 = -8057786329154952796L;
      long var10007 = -8058200314754481622L;
      this.Ң.putFloat(var7);
      long var17 = -8065598260476938276L;
      int var10 = this.ư;
      int var25 = 3 & 5;
      var10002 = this.ư + (3 & 5);
      var10003 = -8065598260476938276L;
      this.ư = var10002;
      return var10;
   }

   public void ӑ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_B3684F.a J
      // 03: ldc2_w 15567468321402
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3083030346322148235
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/render/C_B3684F.ӡ ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 92
      // 17: ldc2_w 3082639111257621606
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/client/impl/render/C_B3684F.T Z
      // 20: ifeq 61
      // 23: goto 33
      // 26: ldc2_w 3080866516271976280
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast java/lang/Throwable
      // 2f: invokestatic org/rusherhack/client/impl/render/C_B3684F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 32: athrow
      // 33: new java/lang/IllegalStateException
      // 36: dup
      // 37: sipush 19928
      // 3a: ldc2_w 6018351780611722250
      // 3d: lload 1
      // 3e: lxor
      // 3f: pop2
      // 40: pop
      // 41: ldc_w "<enc:26420ed1>"
      // 44: ldc2_w 3087625152523106903
      // 47: lload 1
      // 48: pop2
      // 49: pop2
      // 4a: checkcast java/lang/String
      // 4d: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 50: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 53: athrow
      // 54: ldc2_w 3080866516271976280
      // 57: lload 1
      // 58: pop2
      // 59: pop2
      // 5a: checkcast java/lang/Throwable
      // 5d: invokestatic org/rusherhack/client/impl/render/C_B3684F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 60: athrow
      // 61: aload 0
      // 62: bipush 2
      // 63: bipush 5
      // 64: iand
      // 65: aload 0
      // 66: dup_x1
      // 67: bipush 3
      // 68: bipush 4
      // 69: iand
      // 6a: aload 0
      // 6b: bipush 3
      // 6c: bipush 1
      // 6d: ishr
      // 6e: dup
      // 6f: dup
      // 70: pop2
      // 71: ldc2_w 3082639111257621606
      // 74: lload 1
      // 75: pop2
      // 76: pop2
      // 77: putfield org/rusherhack/client/impl/render/C_B3684F.T Z
      // 7a: bipush 1
      // 7b: dup
      // 7c: pop2
      // 7d: ldc2_w 3095225767869402425
      // 80: lload 1
      // 81: pop2
      // 82: pop2
      // 83: putfield org/rusherhack/client/impl/render/C_B3684F.ư I
      // 86: bipush 1
      // 87: dup
      // 88: pop2
      // 89: ldc2_w 3083831233794091995
      // 8c: lload 1
      // 8d: pop2
      // 8e: pop2
      // 8f: putfield org/rusherhack/client/impl/render/C_B3684F.С I
      // 92: ldc2_w 3083189435538791233
      // 95: lload 1
      // 96: pop2
      // 97: pop2
      // 98: getfield org/rusherhack/client/impl/render/C_B3684F.Ң Ljava/nio/ByteBuffer;
      // 9b: ldc2_w 3095741860755335604
      // 9e: lload 1
      // 9f: pop2
      // a0: pop2
      // a1: invokevirtual java/nio/ByteBuffer.clear ()Ljava/nio/ByteBuffer;
      // a4: aload 0
      // a5: ldc2_w 3081345469814616788
      // a8: lload 1
      // a9: pop2
      // aa: pop2
      // ab: getfield org/rusherhack/client/impl/render/C_B3684F.Ƴ Ljava/nio/ByteBuffer;
      // ae: ldc2_w 3095741860755335604
      // b1: lload 1
      // b2: pop2
      // b3: pop2
      // b4: invokevirtual java/nio/ByteBuffer.clear ()Ljava/nio/ByteBuffer;
      // b7: pop2
      // b8: return
   }

   public C_B3684F() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_B3684F.a J
      // 003: ldc2_w 27056856322299
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 2326625730735740498
      // 00b: lload 1
      // 00c: invokedynamic C (JJ)Z bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: aload 0
      // 012: dup
      // 013: dup_x1
      // 014: bipush 3
      // 015: bipush 4
      // 016: iand
      // 017: aload 0
      // 018: dup_x1
      // 019: bipush 3
      // 01a: bipush 4
      // 01b: iand
      // 01c: dup
      // 01d: aload 0
      // 01e: dup_x1
      // 01f: sipush 19069
      // 022: ldc2_w 439098460316123557
      // 025: lload 1
      // 026: lxor
      // 027: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02c: sipush 2068
      // 02f: ldc2_w 514053809786225609
      // 032: lload 1
      // 033: lxor
      // 034: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 039: aload 0
      // 03a: dup_x1
      // 03b: invokespecial java/lang/Object.<init> ()V
      // 03e: bipush 1
      // 03f: dup
      // 040: pop2
      // 041: ldc2_w 2326051178208772166
      // 044: lload 1
      // 045: invokedynamic C (IJJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 04a: ldc2_w 2326292585320206784
      // 04d: lload 1
      // 04e: invokedynamic û (Ljava/lang/Object;Ljava/nio/ByteBuffer;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 053: bipush 1
      // 054: dup
      // 055: pop2
      // 056: ldc2_w 2326051178208772166
      // 059: lload 1
      // 05a: invokedynamic C (IJJ)Ljava/nio/ByteBuffer; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05f: ldc2_w 2324479534569306197
      // 062: lload 1
      // 063: invokedynamic û (Ljava/lang/Object;Ljava/nio/ByteBuffer;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 068: bipush 1
      // 069: dup
      // 06a: pop2
      // 06b: ldc2_w 2325736762235195111
      // 06e: lload 1
      // 06f: invokedynamic û (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 074: bipush 1
      // 075: dup
      // 076: pop2
      // 077: ldc2_w 2338887581189130168
      // 07a: lload 1
      // 07b: invokedynamic û (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 080: bipush 1
      // 081: dup
      // 082: pop2
      // 083: ldc2_w 2326934494808449370
      // 086: lload 1
      // 087: invokedynamic û (Ljava/lang/Object;IJJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08c: new net/minecraft/class_6367
      // 08f: aload 0
      // 090: dup_x2
      // 091: dup
      // 092: pop2
      // 093: dup
      // 094: sipush 13651
      // 097: ldc2_w 1129917393126686214
      // 09a: lload 1
      // 09b: lxor
      // 09c: pop2
      // 09d: pop
      // 09e: ldc_w "RusherHack Blur 1"
      // 0a1: ldc2_w 2325006269573618519
      // 0a4: lload 1
      // 0a5: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: ldc2_w 2338829754226547117
      // 0ad: lload 1
      // 0ae: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b3: ldc2_w 2324255246676823203
      // 0b6: lload 1
      // 0b7: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bc: ldc2_w 2331698181023104470
      // 0bf: lload 1
      // 0c0: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c5: ldc2_w 2338829754226547117
      // 0c8: lload 1
      // 0c9: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0ce: ldc2_w 2324255246676823203
      // 0d1: lload 1
      // 0d2: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d7: ldc2_w 2327789301663337648
      // 0da: lload 1
      // 0db: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0e0: bipush 5
      // 0e1: bipush 3
      // 0e2: ishr
      // 0e3: bipush 1
      // 0e4: dup
      // 0e5: pop2
      // 0e6: invokespecial net/minecraft/class_6367.<init> (Ljava/lang/String;IIZ)V
      // 0e9: putfield org/rusherhack/client/impl/render/C_B3684F.Ġ Lnet/minecraft/class_6367;
      // 0ec: new net/minecraft/class_6367
      // 0ef: aload 0
      // 0f0: dup
      // 0f1: pop2
      // 0f2: dup
      // 0f3: sipush 20699
      // 0f6: ldc2_w 6396196178275638156
      // 0f9: lload 1
      // 0fa: lxor
      // 0fb: pop2
      // 0fc: pop
      // 0fd: ldc_w "<enc:6dbf203c>"
      // 100: ldc2_w 2330722778201157846
      // 103: lload 1
      // 104: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 109: ldc2_w 2338829754226547117
      // 10c: lload 1
      // 10d: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 112: ldc2_w 2324255246676823203
      // 115: lload 1
      // 116: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 11b: ldc2_w 2331698181023104470
      // 11e: lload 1
      // 11f: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: ldc2_w 2338829754226547117
      // 127: lload 1
      // 128: invokedynamic N (JJ)Lnet/minecraft/class_310; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 12d: ldc2_w 2324255246676823203
      // 130: lload 1
      // 131: invokedynamic £ (Ljava/lang/Object;JJ)Lnet/minecraft/class_1041; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 136: ldc2_w 2327789301663337648
      // 139: lload 1
      // 13a: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 13f: bipush 2
      // 140: bipush 5
      // 141: iand
      // 142: bipush 1
      // 143: dup
      // 144: pop2
      // 145: invokespecial net/minecraft/class_6367.<init> (Ljava/lang/String;IIZ)V
      // 148: putfield org/rusherhack/client/impl/render/C_B3684F.Ϛ Lnet/minecraft/class_6367;
      // 14b: ldc2_w 2339266806629549934
      // 14e: lload 1
      // 14f: invokedynamic C (JJ)Lcom/mojang/blaze3d/systems/GpuDevice; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 154: ldc2_w 2325667603323754264
      // 157: lload 1
      // 158: invokedynamic N (JJ)Lcom/mojang/blaze3d/textures/AddressMode; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 15d: ldc2_w 2325667603323754264
      // 160: lload 1
      // 161: invokedynamic N (JJ)Lcom/mojang/blaze3d/textures/AddressMode; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 166: ldc2_w 2325476134153369388
      // 169: lload 1
      // 16a: invokedynamic N (JJ)Lcom/mojang/blaze3d/textures/FilterMode; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 16f: ldc2_w 2325476134153369388
      // 172: lload 1
      // 173: invokedynamic N (JJ)Lcom/mojang/blaze3d/textures/FilterMode; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 178: bipush 2
      // 179: bipush 3
      // 17a: ixor
      // 17b: dup
      // 17c: dup
      // 17d: pop2
      // 17e: ldc2_w 2324669576190772995
      // 181: lload 1
      // 182: invokedynamic C (JJ)Ljava/util/OptionalDouble; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 187: ldc2_w 2328006558190190967
      // 18a: lload 1
      // 18b: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;JJ)Lnet/minecraft/class_12137; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 190: putfield org/rusherhack/client/impl/render/C_B3684F.ł Lnet/minecraft/class_12137;
      // 193: new net/minecraft/class_11280
      // 196: aload 0
      // 197: dup
      // 198: pop2
      // 199: dup
      // 19a: sipush 6217
      // 19d: ldc2_w 2426862311829656351
      // 1a0: lload 1
      // 1a1: lxor
      // 1a2: pop2
      // 1a3: pop
      // 1a4: ldc_w "RusherHack Blur UBO"
      // 1a7: ldc2_w 2325006269573618519
      // 1aa: lload 1
      // 1ab: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/String; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1b0: new com/mojang/blaze3d/buffers/Std140SizeCalculator
      // 1b3: dup
      // 1b4: invokespecial com/mojang/blaze3d/buffers/Std140SizeCalculator.<init> ()V
      // 1b7: ldc2_w 2326708744925192196
      // 1ba: lload 1
      // 1bb: invokedynamic £ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/Std140SizeCalculator; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c0: ldc2_w 2326708744925192196
      // 1c3: lload 1
      // 1c4: invokedynamic £ (Ljava/lang/Object;JJ)Lcom/mojang/blaze3d/buffers/Std140SizeCalculator; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1c9: ldc2_w 2325798697687723367
      // 1cc: lload 1
      // 1cd: invokedynamic £ (Ljava/lang/Object;JJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1d2: bipush 3
      // 1d3: bipush 5
      // 1d4: iand
      // 1d5: dup
      // 1d6: dup
      // 1d7: pop2
      // 1d8: invokespecial net/minecraft/class_11280.<init> (Ljava/lang/String;II)V
      // 1db: putfield org/rusherhack/client/impl/render/C_B3684F.ϡ Lnet/minecraft/class_11280;
      // 1de: istore 3
      // 1df: ldc2_w 2326024088379535059
      // 1e2: lload 1
      // 1e3: invokedynamic N (JJ)Lorg/rusherhack/core/event/EventBus; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1e8: aload 0
      // 1e9: ldc2_w 2330888582791220251
      // 1ec: lload 1
      // 1ed: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1f2: iload 3
      // 1f3: ifne 227
      // 1f6: ldc2_w 2325329040637987599
      // 1f9: lload 1
      // 1fa: invokedynamic C (JJ)Z bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 1ff: ifeq 21d
      // 202: goto 20f
      // 205: ldc2_w 2323990958689830361
      // 208: lload 1
      // 209: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 20e: athrow
      // 20f: bipush 0
      // 210: goto 21e
      // 213: ldc2_w 2323990958689830361
      // 216: lload 1
      // 217: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 21c: athrow
      // 21d: bipush 1
      // 21e: ldc2_w 2325961945904535934
      // 221: lload 1
      // 222: invokedynamic C (ZJJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 227: return
   }

   private void e(int var1) {
      long var2 = a ^ 83876599914876L;
      boolean var4 = c<"C">(1283104870193670101L, var2);
      int var6 = var1;
      C_B3684F var8 = this;

      try {
         if (!var4 || c<"£">(c<"ç">(var8, 1280536324118743506L, var2), 1282532409933725923L, var2) >= var6) {
            return;
         }
      } catch (IllegalStateException var5) {
         throw c<"C">(var5, 1281042803040941150L, var2);
      }

      int var7 = c<"£">(c<"ç">(this, 1280536324118743506L, var2), 1279417871678591556L, var2);
      c<"û">(
         this,
         c<"C">(
            c<"ç">(this, 1280536324118743506L, var2),
            (int)((double)c<"£">(c<"ç">(this, 1280536324118743506L, var2), 1287551643203332732L, var2) * 1.5),
            1287707549400970372L,
            var2
         ),
         1280536324118743506L,
         var2
      );
      c<"£">(c<"ç">(this, 1280536324118743506L, var2), var7, 1282933726760779496L, var2);
   }

   public void Դ(int var1) {
      long var2 = a ^ 66979075463306L;
      c<"£">(this, c<"£">(c<"N">(7495138994821714396L, var2), 7495972978337735177L, var2), var1, 7508070261345184170L, var2);
   }

   public void ц(class_276 param1, int param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/render/C_B3684F.a J
      // 003: ldc2_w 8965545650306
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w -7480261850271109589
      // 00b: lload 3
      // 00c: invokedynamic C (JJ)Z bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 011: istore 5
      // 013: aload 0
      // 014: astore 6
      // 016: bipush 2
      // 017: bipush 5
      // 018: iand
      // 019: aload 1
      // 01a: aload 6
      // 01c: dup_x1
      // 01d: ldc2_w -7489496394736751947
      // 020: lload 3
      // 021: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_6367; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 026: ldc2_w -7478679273539582920
      // 029: lload 3
      // 02a: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 02f: bipush 1
      // 030: dup
      // 031: pop2
      // 032: dup
      // 033: istore 0
      // 034: iload 2
      // 035: if_icmpge 09e
      // 038: aload 6
      // 03a: dup
      // 03b: dup_x1
      // 03c: ldc2_w -7489496394736751947
      // 03f: lload 3
      // 040: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_6367; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 045: aload 6
      // 047: dup_x2
      // 048: ldc2_w -7489496394736751947
      // 04b: lload 3
      // 04c: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_6367; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 051: fconst_1
      // 052: fconst_0
      // 053: ldc2_w -7480336183279893206
      // 056: lload 3
      // 057: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 05c: ldc2_w -7489496394736751947
      // 05f: lload 3
      // 060: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_6367; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 065: aload 6
      // 067: ldc2_w -7489496394736751947
      // 06a: lload 3
      // 06b: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_6367; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 070: iinc 0 1
      // 073: fconst_0
      // 074: fconst_1
      // 075: ldc2_w -7480336183279893206
      // 078: lload 3
      // 079: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FFJJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 07e: iload 5
      // 080: ifeq 0b4
      // 083: goto 090
      // 086: ldc2_w -7477829389438419552
      // 089: lload 3
      // 08a: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 08f: athrow
      // 090: iload 0
      // 091: goto 034
      // 094: ldc2_w -7477829389438419552
      // 097: lload 3
      // 098: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 09d: athrow
      // 09e: aload 6
      // 0a0: dup
      // 0a1: ldc2_w -7489496394736751947
      // 0a4: lload 3
      // 0a5: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_6367; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0aa: aload 1
      // 0ab: ldc2_w -7478679273539582920
      // 0ae: lload 3
      // 0af: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0b4: ldc2_w -7478484311518174559
      // 0b7: lload 3
      // 0b8: invokedynamic N (JJ)Lorg/rusherhack/client/C_D4316F; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0bd: ldc2_w -7478199810384611019
      // 0c0: lload 3
      // 0c1: invokedynamic £ (Ljava/lang/Object;JJ)Lorg/rusherhack/client/impl/C_C0940A; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0c6: ldc_w org/rusherhack/client/impl/Module_14C56F
      // 0c9: ldc2_w -7478398602860181710
      // 0cc: lload 3
      // 0cd: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)Lorg/rusherhack/core/feature/IFeature; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0d2: checkcast org/rusherhack/client/impl/Module_14C56F
      // 0d5: dup
      // 0d6: astore 0
      // 0d7: iload 5
      // 0d9: ifeq 0ed
      // 0dc: ifnull 141
      // 0df: goto 0ec
      // 0e2: ldc2_w -7477829389438419552
      // 0e5: lload 3
      // 0e6: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0eb: athrow
      // 0ec: aload 0
      // 0ed: iload 5
      // 0ef: ifeq 132
      // 0f2: ldc2_w -7490140626525225658
      // 0f5: lload 3
      // 0f6: invokedynamic £ (Ljava/lang/Object;JJ)Z bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0fb: ifeq 141
      // 0fe: goto 10b
      // 101: ldc2_w -7477829389438419552
      // 104: lload 3
      // 105: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 10a: athrow
      // 10b: aload 6
      // 10d: ldc2_w -7489496394736751947
      // 110: lload 3
      // 111: invokedynamic ç (Ljava/lang/Object;JJ)Lnet/minecraft/class_6367; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 116: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, org/rusherhack/client/impl/render/C_B3684F.lambda$render$0 (Lnet/minecraft/class_1011;)V, (Lnet/minecraft/class_1011;)V ]
      // 11b: ldc2_w -7477268508441018663
      // 11e: lload 3
      // 11f: invokedynamic C (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 124: aload 0
      // 125: goto 132
      // 128: ldc2_w -7477829389438419552
      // 12b: lload 3
      // 12c: invokedynamic C (Ljava/lang/Object;JJ)Ljava/lang/Throwable; bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 131: athrow
      // 132: bipush 5
      // 133: bipush 3
      // 134: ishr
      // 135: bipush 1
      // 136: dup
      // 137: pop2
      // 138: ldc2_w -7478741402862441266
      // 13b: lload 3
      // 13c: invokedynamic £ (Ljava/lang/Object;ZJJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 141: return
   }

   private void ӌ(int var1) {
      long var2 = a ^ 7152354356457L;
      boolean var4 = c<"C">(2042971125749042456L, var2);
      int var6 = var1;
      C_B3684F var8 = this;

      try {
         if (var4 || c<"£">(c<"ç">(var8, 2043148640635579858L, var2), 2042719597764644214L, var2) >= var6) {
            return;
         }
      } catch (IllegalStateException var5) {
         throw c<"C">(var5, 2040807295279462859L, var2);
      }

      int var7 = c<"£">(c<"ç">(this, 2043148640635579858L, var2), 2041306072811790289L, var2);
      c<"û">(
         this,
         c<"C">(
            c<"ç">(this, 2043148640635579858L, var2),
            (int)((double)c<"£">(c<"ç">(this, 2043148640635579858L, var2), 2038731698348353513L, var2) * 1.5),
            2038883758502394129L,
            var2
         ),
         2043148640635579858L,
         var2
      );
      c<"£">(c<"ç">(this, 2043148640635579858L, var2), var7, 2042575554729390973L, var2);
   }

   @Subscribe
   private void ǵ(EventResizeDisplay var1) {
      long var2 = a ^ 50188276921976L;
      long var10000 = -8721778698154655954L;
      long var10001 = -8736318158771115488L;
      class_1041 var4 = Globals.mc.method_22683();
      long var10002 = -8721832866139950001L;
      class_6367 var7 = this.Ġ;
      long var10003 = -8729966079009629355L;
      int var10 = var4.method_4489();
      long var10004 = -8732816988872857037L;
      int var13 = var4.method_4506();
      var10004 = -8735203051573438417L;
      var7.method_1234(var10, var13);
      var10001 = -8732738019004318794L;
      class_6367 var6 = this.Ϛ;
      var10002 = -8729966079009629355L;
      int var9 = var4.method_4489();
      var10003 = -8732816988872857037L;
      int var12 = var4.method_4506();
      var10003 = -8735203051573438417L;
      var6.method_1234(var9, var12);
   }

   private void ɐ(int... var1) {
      long var2 = a ^ 34820227683522L;
      C_B3684F var9 = this;
      int var10003 = 1;
      int var10001 = 4 * var1.length;
      long var10002 = 2629179549172322346L;
      this.e(var10001);
      int[] var8;
      int var4 = (var8 = var1).length;
      int var10 = 3 ^ 3;
      boolean var12 = true;

      for (int var5 = var10; var10 < var4; var10 = var5) {
         int var6 = var8[var5];
         long var11 = 2628750756641586284L;
         var10002 = 2621405440381001724L;
         var9.Ƴ.putInt(var6);
         long var15 = 2626699918532355427L;
         var10003 = 3 >> 1;
         int var10005 = 3 >> 1;
         var5++;
         int var14 = var9.С + var10003;
         long var17 = 2626699918532355427L;
         var9.С = var14;
      }
   }

   public void Ż() {
      long var1 = a ^ 14887340915835L;
      int var10002 = 3 & 4;
      boolean var10004 = true;
      long var10003 = -3691060178985328025L;
      this.T = (boolean)var10002;
      long var10001 = -3690502161193026240L;
      var10001 = -3692707072028275537L;
      this.Ң.flip();
      long var4 = -3692352719893375787L;
      long var5 = -3692707072028275537L;
      this.Ƴ.flip();
   }

   public void ʭ(float param1, float param2, float param3, float param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_B3684F.a J
      // 03: ldc2_w 82278115082535
      // 06: lxor
      // 07: lstore 5
      // 09: aload 0
      // 0a: fload 2
      // 0b: fstore 0
      // 0c: astore 2
      // 0d: ldc2_w -1038775116117031026
      // 10: lload 5
      // 12: pop2
      // 13: pop2
      // 14: invokestatic org/rusherhack/client/impl/render/C_B3684F.Խ ()Z
      // 17: aload 2
      // 18: dup
      // 19: dup_x1
      // 1a: dup2
      // 1b: fload 1
      // 1c: fload 0
      // 1d: ldc2_w -1043497864611425334
      // 20: lload 5
      // 22: pop2
      // 23: pop2
      // 24: invokevirtual org/rusherhack/client/impl/render/C_B3684F.Ô (FF)I
      // 27: istore 8
      // 29: fload 1
      // 2a: fload 4
      // 2c: ldc2_w -1043497864611425334
      // 2f: lload 5
      // 31: pop2
      // 32: pop2
      // 33: invokevirtual org/rusherhack/client/impl/render/C_B3684F.Ô (FF)I
      // 36: istore 1
      // 37: fload 3
      // 38: fload 0
      // 39: ldc2_w -1043497864611425334
      // 3c: lload 5
      // 3e: pop2
      // 3f: pop2
      // 40: invokevirtual org/rusherhack/client/impl/render/C_B3684F.Ô (FF)I
      // 43: istore 0
      // 44: fload 3
      // 45: fload 4
      // 47: ldc2_w -1043497864611425334
      // 4a: lload 5
      // 4c: pop2
      // 4d: pop2
      // 4e: invokevirtual org/rusherhack/client/impl/render/C_B3684F.Ô (FF)I
      // 51: istore 3
      // 52: sipush 25022
      // 55: ldc2_w 5370807139065281464
      // 58: lload 5
      // 5a: lxor
      // 5b: invokedynamic e (IJ)I bsm=org/rusherhack/client/impl/render/C_B3684F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 60: bipush 1
      // 61: dup
      // 62: pop2
      // 63: newarray 10
      // 65: bipush 1
      // 66: dup
      // 67: pop2
      // 68: dup
      // 69: bipush 5
      // 6a: bipush 3
      // 6b: ishr
      // 6c: bipush 1
      // 6d: dup
      // 6e: pop2
      // 6f: iload 8
      // 71: iastore
      // 72: dup
      // 73: bipush 3
      // 74: bipush 5
      // 75: iand
      // 76: dup
      // 77: dup
      // 78: pop2
      // 79: iload 1
      // 7a: iastore
      // 7b: dup
      // 7c: bipush 2
      // 7d: bipush 1
      // 7e: dup
      // 7f: pop2
      // 80: iload 0
      // 81: iastore
      // 82: dup
      // 83: bipush 3
      // 84: bipush 1
      // 85: dup
      // 86: pop2
      // 87: iload 1
      // 88: iastore
      // 89: dup
      // 8a: bipush 4
      // 8b: bipush 1
      // 8c: dup
      // 8d: pop2
      // 8e: iload 0
      // 8f: iastore
      // 90: dup
      // 91: bipush 5
      // 92: bipush 1
      // 93: dup
      // 94: pop2
      // 95: iload 3
      // 96: iastore
      // 97: ldc2_w -1039205142122787775
      // 9a: lload 5
      // 9c: invokedynamic £ (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/client/impl/render/C_B3684F.c (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // a1: istore 7
      // a3: ldc2_w -1037683622381004077
      // a6: lload 5
      // a8: pop2
      // a9: pop2
      // aa: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // ad: ifeq e3
      // b0: iload 7
      // b2: ifeq d8
      // b5: goto c6
      // b8: ldc2_w -1036906287328095227
      // bb: lload 5
      // bd: pop2
      // be: pop2
      // bf: checkcast java/lang/Throwable
      // c2: invokestatic org/rusherhack/client/impl/render/C_B3684F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // c5: athrow
      // c6: bipush 0
      // c7: goto d9
      // ca: ldc2_w -1036906287328095227
      // cd: lload 5
      // cf: pop2
      // d0: pop2
      // d1: checkcast java/lang/Throwable
      // d4: invokestatic org/rusherhack/client/impl/render/C_B3684F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // d7: athrow
      // d8: bipush 1
      // d9: ldc2_w -1037884668763997794
      // dc: lload 5
      // de: pop2
      // df: pop2
      // e0: invokestatic org/rusherhack/client/impl/render/C_B3684F.ʱ (Z)V
      // e3: return
   }

   public static String ȭ(String param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/render/C_B3684F.a J
      // 03: ldc2_w 93087096276207
      // 06: lxor
      // 07: lstore 1
      // 08: aload 0
      // 09: astore 5
      // 0b: bipush 3
      // 0c: bipush 5
      // 0d: ixor
      // 0e: bipush 3
      // 0f: ishl
      // 10: bipush 3
      // 11: bipush 5
      // 12: ixor
      // 13: ixor
      // 14: bipush 3
      // 15: dup
      // 16: ishl
      // 17: bipush 2
      // 18: bipush 5
      // 19: ixor
      // 1a: ixor
      // 1b: bipush 2
      // 1c: bipush 3
      // 1d: ishl
      // 1e: aload 5
      // 20: checkcast java/lang/String
      // 23: dup
      // 24: astore 5
      // 26: ldc2_w -840815650657122663
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: invokevirtual java/lang/String.length ()I
      // 2f: dup
      // 30: newarray 5
      // 32: bipush 1
      // 33: dup
      // 34: pop2
      // 35: swap
      // 36: bipush 5
      // 37: bipush 2
      // 38: ishr
      // 39: isub
      // 3a: dup_x2
      // 3b: istore 0
      // 3c: astore 3
      // 3d: istore 6
      // 3f: dup_x2
      // 40: pop
      // 41: istore 4
      // 43: pop
      // 44: iflt 98
      // 47: aload 3
      // 48: aload 5
      // 4a: iload 0
      // 4b: dup_x1
      // 4c: ldc2_w -842204972330967740
      // 4f: lload 1
      // 50: pop2
      // 51: pop2
      // 52: invokevirtual java/lang/String.charAt (I)C
      // 55: iinc 0 -1
      // 58: iload 4
      // 5a: ixor
      // 5b: i2c
      // 5c: castore
      // 5d: iload 0
      // 5e: iflt 98
      // 61: goto 71
      // 64: ldc2_w -840988660262465075
      // 67: lload 1
      // 68: pop2
      // 69: pop2
      // 6a: checkcast java/lang/Throwable
      // 6d: invokestatic org/rusherhack/client/impl/render/C_B3684F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 70: athrow
      // 71: aload 3
      // 72: aload 5
      // 74: iload 0
      // 75: iinc 0 -1
      // 78: dup_x1
      // 79: ldc2_w -842204972330967740
      // 7c: lload 1
      // 7d: pop2
      // 7e: pop2
      // 7f: invokevirtual java/lang/String.charAt (I)C
      // 82: iload 6
      // 84: ixor
      // 85: i2c
      // 86: castore
      // 87: iload 0
      // 88: goto 44
      // 8b: ldc2_w -840988660262465075
      // 8e: lload 1
      // 8f: pop2
      // 90: pop2
      // 91: checkcast java/lang/Throwable
      // 94: invokestatic org/rusherhack/client/impl/render/C_B3684F.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 97: athrow
      // 98: new java/lang/String
      // 9b: dup
      // 9c: aload 3
      // 9d: invokespecial java/lang/String.<init> ([C)V
      // a0: areturn
   }

   public static void ʱ(boolean var0) {
      F = var0;
   }

   public static boolean ӡ() {
      return F;
   }

   public static boolean Խ() {
      boolean var0 = ӡ();

      try {
         return !var0;
      } catch (IllegalStateException var1) {
         throw a(var1);
      }
   }

   static {
      long var20 = a ^ 89529215541161L;
      a();
      long var10001 = -5830284799528720624L;
      ʱ(false);
      Cipher var11;
      Cipher var10000 = var11 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var12 = 1; var12 < 8; var12++) {
         var10003[var12] = (byte)((int)(var20 << var12 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var18 = new String[9];
      int var16 = 0;
      String var15 = "ä\\¹-}ò\u0000\u0092èÖ\u000e\u0091 ;ôR_É\u0017Q/\u001fÏÑ\u0015\u0092²±X#U]¯CP\u0081î\u008e\u009a\u009f\u0010)\u0004ÁÆïÁÂe\\t#ã\u0097]\u0095f(*\u0081\u000eÓ\\áÌ&¼¦\u0003ê=\u0007ýA*d\u00868\u0001m»\u0083\u008d§\u0019\u0084yë\u0093ì\u009en:\u001c>=HÅ0ÕÐ÷w\r\u0016^ù\u0013½Øõ²\u0085\u009faù2j@\u0097\u001d\u007f[ÿ/û*Ë\u000enýTCr\u0092Ò¾1\b\u0081\u009by\u008d\u0088¤\u0083°(ý6lP£!P¤MMå\u009a7ÿ\u009d&éûU\u0097\u0088`\u0012>1s¼\u001e^ZÂLñ\fÑÜ\u0087Ì\"¤ Èó\u009bUÔk5Óíó·Í\u000fÁî¯\u008d*HÇW\u0084ï\u0097\u0015\fX^\u000er0\u0011@\u0000Æ\u001b!ÎøT\u0013R^\u0094\u0088\u0094ÚöüY.ãª]ì\u001a\u0086\u0091?H²\u009ezÇ\u0000\u001eU ´\u0089º\u0098,ÊPÛ0\u0019Î\u0087N^Ýô!&ÏZ=Ò\u00ad>\u0099\u0089Ur¨";
      int var17 = "ä\\¹-}ò\u0000\u0092èÖ\u000e\u0091 ;ôR_É\u0017Q/\u001fÏÑ\u0015\u0092²±X#U]¯CP\u0081î\u008e\u009a\u009f\u0010)\u0004ÁÆïÁÂe\\t#ã\u0097]\u0095f(*\u0081\u000eÓ\\áÌ&¼¦\u0003ê=\u0007ýA*d\u00868\u0001m»\u0083\u008d§\u0019\u0084yë\u0093ì\u009en:\u001c>=HÅ0ÕÐ÷w\r\u0016^ù\u0013½Øõ²\u0085\u009faù2j@\u0097\u001d\u007f[ÿ/û*Ë\u000enýTCr\u0092Ò¾1\b\u0081\u009by\u008d\u0088¤\u0083°(ý6lP£!P¤MMå\u009a7ÿ\u009d&éûU\u0097\u0088`\u0012>1s¼\u001e^ZÂLñ\fÑÜ\u0087Ì\"¤ Èó\u009bUÔk5Óíó·Í\u000fÁî¯\u008d*HÇW\u0084ï\u0097\u0015\fX^\u000er0\u0011@\u0000Æ\u001b!ÎøT\u0013R^\u0094\u0088\u0094ÚöüY.ãª]ì\u001a\u0086\u0091?H²\u009ezÇ\u0000\u001eU ´\u0089º\u0098,ÊPÛ0\u0019Î\u0087N^Ýô!&ÏZ=Ò\u00ad>\u0099\u0089Ur¨"
         .length();
      char var14 = '(';
      int var24 = -1;

      label54:
      while (true) {
         String var25 = var15.substring(++var24, var24 + var14);
         byte var29 = -1;

         while (true) {
            byte[] var19 = var11.doFinal(var25.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var29) {
               case 0:
                  var18[var16++] = var37;
                  if ((var24 += var14) >= var17) {
                     b = var18;
                     c = new String[9];
                     g = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[5];
                     int var3 = 0;
                     String var4 = "5\u001f\u001cª)>=²\u0014áx}òÙ:\u009e¼¦]{8ã[«";
                     int var5 = "5\u001f\u001cª)>=²\u0014áx}òÙ:\u009e¼¦]{8ã[«".length();
                     byte var2 = 0;

                     label36:
                     while (true) {
                        byte var33 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var33, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        int var34 = var3++;
                        long var41 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
                        byte var44 = -1;

                        while (true) {
                           long var8 = var41;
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
                           long var46 = ((long)var10[0] & 255L) << 56
                              | ((long)var10[1] & 255L) << 48
                              | ((long)var10[2] & 255L) << 40
                              | ((long)var10[3] & 255L) << 32
                              | ((long)var10[4] & 255L) << 24
                              | ((long)var10[5] & 255L) << 16
                              | ((long)var10[6] & 255L) << 8
                              | (long)var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var28[var34] = var46;
                                 if (var2 >= var5) {
                                    e = var6;
                                    f = new Integer[5];
                                    Ԗ = b<"e">(11807, var20 ^ 1797353546322848406L);
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var34] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "°\u009b>!9\u008e6½üÏ\u0089Sª\u0010Ia";
                                 var5 = "°\u009b>!9\u008e6½üÏ\u0089Sª\u0010Ia".length();
                                 var2 = 0;
                           }

                           byte var35 = var2;
                           var2 += 8;
                           var7 = var4.substring(var35, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var34 = var3++;
                           var41 = ((long)var7[0] & 255L) << 56
                              | ((long)var7[1] & 255L) << 48
                              | ((long)var7[2] & 255L) << 40
                              | ((long)var7[3] & 255L) << 32
                              | ((long)var7[4] & 255L) << 24
                              | ((long)var7[5] & 255L) << 16
                              | ((long)var7[6] & 255L) << 8
                              | (long)var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var14 = var15.charAt(var24);
                  break;
               default:
                  var18[var16++] = var37;
                  if ((var24 += var14) < var17) {
                     var14 = var15.charAt(var24);
                     continue label54;
                  }

                  var15 = "GZB:\u0084\u0085A\u0002a³ä]~\u0090©\u0088\u0084B³\u0001·\u0094G¾8ª5â\u008ax,\u0017%RM\u0086¢\u008b\u0082ÇBæC4W\u001c«\u0018\u0018\u0000¨7ô\u009eàQû2F)´¿O|ÞÂ¾Ó¢È\bËá";
                  var17 = "GZB:\u0084\u0085A\u0002a³ä]~\u0090©\u0088\u0084B³\u0001·\u0094G¾8ª5â\u008ax,\u0017%RM\u0086¢\u008b\u0082ÇBæC4W\u001c«\u0018\u0018\u0000¨7ô\u009eàQû2F)´¿O|ÞÂ¾Ó¢È\bËá"
                     .length();
                  var14 = '0';
                  var24 = -1;
            }

            var25 = var15.substring(++var24, var24 + var14);
            var29 = 0;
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27395;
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
            throw new RuntimeException("org/rusherhack/client/impl/render/C_B3684F", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_B3684F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 11151;
      if (f[var3] == null) {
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
         long var5 = e[var3];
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
         Object[] var9 = (Object[])g.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/render/C_B3684F", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         f[var3] = var15;
      }

      return f[var3];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(int.class, var7);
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
         throw new RuntimeException("org/rusherhack/client/impl/render/C_B3684F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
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
               case 0 -> 53;
               case 1 -> 15;
               case 2 -> 37;
               case 3 -> 3;
               case 4 -> 8;
               case 5 -> 42;
               case 6 -> 45;
               case 7 -> 18;
               case 8 -> 35;
               case 9 -> 46;
               case 10 -> 13;
               case 11 -> 51;
               case 12 -> 41;
               case 13 -> 55;
               case 14 -> 30;
               case 15 -> 19;
               case 16 -> 17;
               case 17 -> 62;
               case 18 -> 34;
               case 19 -> 56;
               case 20 -> 9;
               case 21 -> 63;
               case 22 -> 36;
               case 23 -> 24;
               case 24 -> 22;
               case 25 -> 2;
               case 26 -> 44;
               case 27 -> 6;
               case 28 -> 59;
               case 29 -> 29;
               case 30 -> 11;
               case 31 -> 21;
               case 32 -> 26;
               case 33 -> 32;
               case 34 -> 12;
               case 35 -> 33;
               case 36 -> 1;
               case 37 -> 14;
               case 38 -> 60;
               case 39 -> 28;
               case 40 -> 48;
               case 41 -> 0;
               case 42 -> 5;
               case 43 -> 10;
               case 44 -> 38;
               case 45 -> 40;
               case 46 -> 31;
               case 47 -> 25;
               case 48 -> 58;
               case 49 -> 47;
               case 50 -> 16;
               case 51 -> 52;
               case 52 -> 54;
               case 53 -> 49;
               case 54 -> 27;
               case 55 -> 43;
               case 56 -> 4;
               case 57 -> 57;
               case 58 -> 50;
               case 59 -> 7;
               case 60 -> 23;
               case 61 -> 39;
               case 62 -> 20;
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

            i[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      h[0] = "a\u001cBuZ }\u0006@)@4m\u0005\u000b8G'k@I4O2g\u0000Bua\u0019a\t";
      h[1] = "\\j(E%WWe9\nXODb0C";
      h[2] = ")\u001b^Bib\\;UMx-=5^F|wI";
      h[3] = void.class;
      i[3] = "java/lang/Void";
      h[4] = "{\u0017\u007fO?\u0010g\r}\u0013%\u0004w\u000e6\u0002!\fq\u000blO$\bd\t6\u0013(\u000bp\u0000jOŔ";
      h[5] = "\u0017\u0003G]\u001f\u0018\u0017\u0003P\u0001\u0013\u0017\rHP\u001f\u0013\u0002\n9\u0002CC@";
      h[6] = "UR9A\u0006\nP\u001d\tID\u0006";
      h[7] = "#Y%d\u007f\u0015?C'8e\u0001/@l)a\t)E6dђ";
      h[8] = "[K\u0006E8WGQ\u0004\u0019\"CWRO\b%PQ\u0017\r\u0004-E]W\u0006E\u0006MS^\u0004\u0019";
      h[9] = "\u0000nF\u0000s1\u001ctD\\i%\fw\u000fMn6\n2BAl)\u000erE\u0000q6\u0000\u007fD]r-\u0001{\u000fmn)\u0002}OJQ6\u0000\u007fD]r-\u0001{rGo/";
      h[10] = "?.t\u0014\r7#4vH\u0017#37=Y\u001005r`_\u000b692t\u0014,'$(zT\u0018";
      h[11] = boolean.class;
      i[11] = "java/lang/Boolean";
      h[12] = "\u001d%\u00130*Z\u0001?\u0011l0N\u0011<Z}4F\u00179\u000001B\u0002;Zl=A\u00162\u00060ȵ";
      h[13] = float.class;
      i[13] = "java/lang/Float";
      h[14] = int.class;
      i[14] = "java/lang/Integer";
      h[15] = ")[;X!\u0003\"T*\u0017[\u00071U:Xm\u0003&";
      h[16] = "~]";
      h[17] = "^\u0018u! m]\u0016-\u0002wwQ;v&hfF";
      h[18] = ">\u0019$!(`\"\u0003&}2t2\u0000ml6|4\u00057!;e8E6{3y\"E\u0001z<s4\u0019\u0016{3y\"";
      h[19] = "H 9\"]\u0004H .~Q\u000bRk.`Q\u001eU\u001a|<\u0004\\";
      h[20] = "\u0010h[q>\u0005\frY-$\u0011\u001cq\u0012<#\u0002\u001a4Y))\u001e\u000b4y))\u001e\u000bXI,";
      h[21] = "p~D.\u0011j{qUapdpzQ;";
      h[22] = "VC\u000bxlA_M\b1/LYM\u001c32J\u001bX\u0003.u[GI\u0015x@JQ^\u0003%rcZH\u0003";
      h[23] = "2\u0015\u0002IM\u000b;\u001b\u0001\u0000\u000e\u0006=\u001b\u0015\u0002\u0013\u0000\u007f\u0018\u001a\u0001F\u0001#\tA4T\u0000`N_4I\u001e49\u000e\u000bC\u0011=\u001b\u001b\bR";
      h[24] = "0qI9\"!9\u007fJpa,?\u007f^r|*}jAo;;!{W9\t'?jAe\u0002!7{";
      h[25] = "\u0011CX\u0006\u0005A\u000fKBIdD\u000fKA\tJX?M[\u0005GQ";
      h[26] = "I\u0004`\u000eB\u0013@\ncG\u0001\u001eF\nwE\u001c\u0018\u0004\u0018tS[\u0019G\u0018#rJ\u0012N\u000e\u007fsV\u000f^\u000e`";
      h[27] = "y9\u0014r%\u0016p7\u0017;f\u001bv7\u00039{\u001d4%\u0000/<\u001cw%W\u001b8\f^3\u000f5+\u001c";
      h[28] = "P[L\u0017brP[[Kn}J\u0010[UnhMa\u000b\b?";
      h[29] = "\u001e:\u00121mz\u0002 \u0010mwn\u0012#[|sf\u0014&\u00011~\u007f\u0018f2spm\u0010$\u0006";
      h[30] = ".)0\u0005a\u0002.)'Ym\r4b'Gm\u00183\u0013u\u0019=Xw";
      h[31] = "RG\u000eBvlRG\u0019\u001ezcH\f\u0019\u0000zvO}H[-";
      h[32] = "'Co&m!;Ymzw5+Z&ks=-_|&v98]&zz:,Tz&O=8Tdaq1\u0005Pfix1:";
      h[33] = "DFH\u0001\u001fjMHKH\\gKH_JAa\tYL_\u0017iNG@\u0001 `IM@]\"lWLIF\u001c`";
      h[34] = "\t6+\r(6\t6<Q$9\u0013}<O$,\u0014\fi\u0010sh";
      h[35] = "A\u0002;C$\u0004H\f8\ng\tN\f,\bz\u000f\f\u001e/\u001e=\u000eO\u001ex.&\u0006O\f8\t\f\u0005A\u00022\b;";
      h[36] = "wkM78|wkZk4sm Zu4fjQ\b(g-)";
      h[37] = "\\)/l@qB!5#\bqX+-d\u0001j\u0018\u001b,}\u001eh_-+";
      h[38] = "[8u@`aR6v\t#lT6b\u000b>j\u0016#}\u0016y{J2k@J~M\u0003}\u0016y{J2N\u0007hy";
      h[39] = "$W\u0011\u0015\u0015\u0013:_\u000bZt\u0016:_\b\u001aZ\n\u0007X\u0013";
      h[40] = "}t6!6{tz5huvrz!jhp0h\"|/qshu]>zz~)_:gm";
      h[41] = "Lefy\u001f&Eke0\\+Ckq2A-\u0001h~1\u0014,]y%\u0010\u0002<m\u007fm1\u0017;";
      h[42] = "\u0017]J=~:\u001eSIt=7\u0018S]v 1ZPRuu0\u0006A\tTc 6GAuv''^Npv";
      h[43] = "$\u0004\r~7x-\n\u000e7tu+\n\u001a5isi\u001d\u0005\".r?E65(c\"\u0013&?(z&\u001fD36v4\u0018?eo.r";
      h[44] = "Yjh9E&Yj\u007feI)C!\u007f{I<DP-&\u001aw\u0007+\u007f{I<DP-&\u001aw\u0006";
      h[45] = "[\u0000W[L0R\u000eT\u0012\u000f=T\u000e@\u0010\u0012;\u0016\u0019_\u0007U:@Al\u0010S+]\u0017|\u001aS2Y\u001b";
      h[46] = "wH\u001f/?lkR\u001ds%x{QVb!p}T\f/,iq\u0014\u001ed,mmH\u001d/ v|O\u0014dcMw]\u001fm(xzV\u001dL\"}mV\u001d";
      h[47] = "o|\u0005bOho|\u0012>Cgu7\u0012 CrrFB}\u001a";
      h[48] = "3\u001aL)4X-\u0012Vf|X7\u0018N!uCw8U&iX4\u001eH";
      h[49] = "\b\u001c\u0017\\K]\u0014\u0006\u0015\u0000QI\u0004\u0005^\u0011UA\u0002\u0000\u0004\\PE\u0017\u0002^˳";
      h[50] = "\u0018$\u0013Z\tQ\u0013+\u0002\u0015dQ\u00136\u0016";
      h[51] = "*':^fn6=8\u0002|z&>s\u0013{i {;\u0015uo0'8^]] 4)\u0005f~";
      h[52] = char.class;
      i[52] = "java/lang/Character";
      h[53] = "F\u000b\u0016v 2O\u0005\u0015?c?I\u0005\u0001=~9\u000b\u0010\u001e 9(W\u0001\bv\n-P0\u001e 9(W\u0001";
      h[54] = "#\f\f!p\u0011!\tZf\u0017\t\"\u001fW~{;s_\u0007(\u0017]0YSy,\u001d-\u001e\\\u0019";
      h[55] = "Tut/\u0019mB\"!]C<ObW!(mY\"z=\u0013-Deu]\u0011dL%u!IgOic]";
      h[56] = "W_\u0011A\u001d?\u0012\u0001\u0005IvҰl\u001c\u0007D\u0004d]\nP\u0011v'\u0001\u0004\u0018\u001fG1VQj";
      h[57] = "eiG\u0007:\u00077cFM[\u001fs%}\u0010'g?&\u0006\u0012;\\\u007f;A\u001d[\f>\"M\u0017;^4#\u0007v";
      h[58] = "!\rxwI\u0001&\nid7G1Xy}M]&_\u0002{RS\"\tpuU]'28v[\u0006*\nhj\rGL";
      h[59] = " |bg\"\u007fzq+g\u001bÛ\u00102dr `)~64w\u0007!>%5|>mlcb\u001b6o9=n vr~2\u000e";
      h[60] = "\u00023^ \u0015P\u00006\bgrH\u0003 \u0005\u007f\u001ezR`U&r\u001c\u0011f\u0001xI\\\f!\u000e\u0018";
      h[61] = "z$w\u00166}(.v\\Wvxle\f6a`\u0014=\u0018myq/}\u0005*v\u0011";
      h[62] = "]\u0007z\u000bl\f\u0007\n3\u000bUΝm\u0000!\u00026EV\u001c>\u0006<";
      h[63] = "\u000fU\u001f ])\u0006\u0012\u0019%27\u000e\u0013\u0018._M\bX\u0002-S-ZR\u0003g2|\u001cR\u001d<\t<\u0001\u0015\u0012\\Y}\u0018\u0019\u0018<\u000bw\u0019Sy";
      h[64] = "Yu\u0013k\u00108R0\u001b,i\u0002sG2\u000b>\u0015pY:\u001f&\u00047`\f7Q0FkI?\u0016";
      h[65] = "+[\u0017i\u0003\u0010yQ\u0016#b\b'\u0010\rd\u0003\u0017&k]gX\u0014 P\u001dz\u001f\u001b@";
      h[66] = "cwQ_[jhj\\Mbf`{,\u0005\u001d3ig\u0017E\u0000tf\u0007";
      h[67] = "E3l%\u001a\u000f\u001f>%%#+us)t\u0018\u0015\t,>!L";
      h[68] = "\u0005\u000f%A4lQ\b9EWǹ:\u000e7\u0006l\u007fFQ S8\u001d\u0000Q%\u00041%PMsEW";
      h[69] = "\u0006hu1)G\u001fv&iES\u0011eEm?T\u0011iQ}+F\u0011c\u001b1:\u0012\u0018y q'U\u0017\u0019`n*Y\u0004hf>(\u0012|#{l\u007fNDsg:>(";
      h[70] = "[\u001e:\fx\u0003RY<\t\u0017\fMN5\fzg\u0006\\f\u0014w\\FA!\u001b\u0017\f\u0007X-\u0011w^\rYgp";
      h[71] = "\u001a\bqQ\u00028M\u0002cR~Ԑ&\u0017'K\u001f(\u001b\u0010 Z\f";
      h[72] = "\b.\u000b$/\u0012\u00110X|C\u0006\u001f#=t;\u0010\u0016>\u0003xC\u001bC8Te!@\u001e3\u0017\u0015y\u001d\u001ee\u0003-)\u0001H$e";
      h[73] = "$!\u001diTAd?\b4e\\\u001a-\f8\u0017A+;[me\u0002w5\u0013cT\u0014 `a";
      h[74] = "Z\u000bM\u007f!d\u0000\u0006\u0004\u007f\u0018ʥjK\b.#~\u0016\u0014\u001f{w\u001cP\u0014\u001a,~$\u0000\bLm\u0018";
      h[75] = "\u001e!P7b2\u0007?\u0003o\u000e&\t,c`o3\u0003*[\u0006|0\u000e\"\u000f7jg[PBkw-\b*T931dj^j4;\\:B<u]";
      h[76] = "N\rO,snC\u0010Gm\u0012:E\rEz~\b\u0011K\u001e!\u0012nWKA}).J\fN\u001d# \u0012\u0015E&c=U\u001a%'r3\u0012\u0017\u001dwneSq";
      h[77] = "\u0003\r7v*=W\n+rIՍ<\f%1r.@S2d&L";
      h[78] = "\b\u0005~/t>\u0007\u0003y0\u0006\u0016)|\n\u0005\\R\b\u0005~/t>\u0007\u0003y0";
      h[79] = "^z\u000f\u001ceA\u0004wF\u001c\\Tn4KO8YUtV\b79TeXO:\u0001\u0004y\u000e\u000e\\";
      h[80] = "<oanM9&o91, !+bi@\u0012ui<5,!>hp6F7vgi\u000e\\:/3maFz0h\u00024L)v1:dP\u007f7W";
      h[81] = ":Rb\u001cD8`_+\u001c}ǻ\nFi\u000e\f!j\u0014c\u000fF";
      h[82] = ":-Po~,!aPsF0?(]dF='![-7&k!G\u0015";
      h[83] = "W\u0007q=7:\r\n8=\u000eıgB*84$_\u00126nuB";
      h[84] = "<0\u0012'O=%.A\u007f#9\"&\u0007{#h&-Fp\u001b8:{\u0007\u0016";
      h[85] = "p\\CS0{*Q\nS\tэ@G\n\u0005{;*QB\nb\u0003q\\B^i81A\u0005Q\t9 OB\\1i<\u0019\u0003:";
      h[86] = "Z\rFQE#\u001aHZU?%\f\u000b[RS\u0017]L\u0001\b?|\u001a\u0011\u0002NQ{\u001a\fZ5\u0005 \rM]\rU<[\f;";
      h[87] = "A\u001a\b/(8X\u0004[wD,V\u0017'x(:K!\u001bp*:Ak\u001dp+&C\u001a\u001b )m;\u0016\u000fy<h\u0007\u0010\u0003p5W\u0001\u000b\n$\"oQ\u0017\\eD";
      h[88] = ".kHo\t\ftf\u0001o0\u001d\u001e}\u0003wKDfz\u001d<]twd\u0002}\u0000\fpzIk0";
      h[89] = "+[,9,\u0014=\u0013# \u0014\u001b\"Us,x)p\u0010-p%~6Xiu$\u001f Ha;\u0014";
      h[90] = "*zUa60xpT+W>%+V\u0010<`:;Opnj;q.";
      h[91] = "M\u0014\u00115sy[CDG&%Y\u0016\u0007'By@C\u001f'y9]\u0004\u0010G";
      h[92] = "`,)ZB'y=)\u0012./o+r\u0004B\u001d8m,S\u0015Jn8)[I7l=\u007f\u001c.";
      h[93] = "`pn8~\u00047z|;\u0002Ĉ\\s:%fUfbmhrj";
      h[94] = "3\u000f}=[54\u00116+k$6\u0013W;\u00135 \u0012w=\u0006!Z\u0016|7\u0010}\"\u0011b|\u0006M`\u001f`|\ru0\u00036=k";
      h[95] = "\u0007pCvqZ\u0004{\u000fyN\u001f\u0001{Tb\"#\u001cz^g/\u000b\u0005rrm\"\u000f\tUNe \u000f\u0003\u001fX;5\u0013\u0018\u007f\n14Yyd]d?\u001a\bb\rftb";
      h[96] = "\u0010|s<\"F\u0001+>(\u001dȺa30fb\u000e\u001b?j\"\"|\u0013;i(\"\f\\;b7\u001d";
      h[97] = "wF\u000f\u0013\u0010\u001b L\u001d\u0010lνK\b\u0014\u001a\f\t%_\u001e\b\u000f";
      h[98] = "M`\u0019\"rD[(\u0016;JKDnF7&y\u0012*\u001cou.\u0010*X,2BSt_i*.";
      h[99] = "up\n\\\u001efmw[\u0002&nm'\tGK^~/\u0018_K\u007f\u0017$\u001b_\u001e|f/^WY\u0005y1\u0004\u0003_trt\fD&e(s\u0003IJj.t\u001c;F:.)\u0012WI<)6`\nY?s*[JDx|J\u0000FW\u007f/;\u001b\nWc\u0017)\u0012PJt,q\u0003AY\u0005";
      h[100] = "YbV%>\u001e\u0003o\u001f%\u0007ɑiy\u001fsu^\u0003oW|lf\roR>?\f\u001b']'\u0007\\\tqW*?\f\u0015'\u0016L";
      h[101] = "xd;`kgywl`V%jz\nn91ck:\ti ?=4u67jiV362=`nc*d|\u0006";
      h[102] = "\u0010\u0000N2\u00014B\nOx`,\u0006L{'\u0007=\u00070\u0004~\u001co\u001c\tH,Z8{[\u00058\u00115\u001b\t\u000f9[T";
      h[103] = "Ej@l:|OoVnKxEi__&c^lTn\u0017t~|^\u007f6iO\u0011\u0017;5oZ}Te2*B\u0011\u0017;5oZ}Te2*B\u0011\u001f|qwB*_a6x\" Q9/s\u0019`L~ \u0013\u0013n\u0014g+(SsShK\"]+Jcpb@lE\u0003zl\u0018uN8:q_z.24)Fq\u0015r)nI\u0011\u001f|qwB*_a6x\"+Noqu\u001a{R90\u0013";
      h[104] = ";_$B3U3QfL_l^[g\u0014nW<\u0000:\u001f-";
      h[105] = "G{p&I\u0011\u001dv9&pλwb7%A\bFo*-\u0000";
      h[106] = "6bE~\u00026.e\u0014 :>.5FeW\u001e3=Jp\\9\u0019>D~V8.XHbT:%7BgB8T";
      h[107] = "@}3RGI\u0012w2\u0018&@P\u0017%JJnM)9i[GE 2#M\u0019P<)C\u001f\u0013QvH";
      h[108] = "$S#SZ\u001c2\u001b,Jb\u0018!LxM5O|\u0011%!S\tzE|\u001a\u0013\u0014=J";
      h[109] = "i@{\u0010v\u0011cEm\u0012\u0007\u0015tV|\u0003j$c]y\u0012}&g@n\u007f~@|Jq\u001di@dY\u0015\u0006v\u00040\u000bt\u0010f\f~;o\u0018m\u000ejAj\u0019;\f\u000eBd\u00059NoTt\rw~nFd\u0005?\u000fu\nd\u0019\u0007\u0004\u007fU$\u0013h\u001da\u0006|\u007f";
      h[110] = "\t['g/8\u000b^q H \bH|8$\u0012Y\t$aHt\u001a\u000ex?s4\u0007Iw_";
      h[111] = "^\u00121\u000f\u00069\t\u0018#\fzջb^g\u0013B<\u001a\u0019 \u001fC";
      h[112] = "5\u0002t\u0005\n\u0004,\u001c']f\u0001.\u0015vh\u000b\u001b3\u000e`Yf\u0019\"\u0019h\u0005W\u000fuL\u001aM\u0017\u0011qC{[\u0007\u0019?syF\r\u0007>H!W\u001c\u0014OIzX\\\rw\u0019f\u000e\u001dk";
      h[113] = "K_\u0012KO;@B\u001fYv XS1M\u001db%A\u001f]\u001daFJ\u0002P\u000fX";
      h[114] = "wK|JLw-F5JuЦG\u00058\u0019\u0011o|E%^\u001e";
      h[115] = "j-7z^z8'60?bff-w^}g\u001d}t\u0005~a&=iBq\u0001v|pN{a$vq\u0004\u001a";
      h[116] = "vV\u0001mA\u000b,[HmxҷF\u0018E>\u001c\u0013}XXy\u0013s|IV>\u001eK,U\u0000\u007fx";
      h[117] = "\u0007m\u00033\u001fnUg\u0002y~t\u00018\u0011#\u0018o\n2xs\u00014\b=C3\u001cs\u0007]";
      h[118] = "Lf\u0017 \"kUxDxNhL~\u0006P(h[g\u0014}N5I-\u001dquuTj\u0012\u0011\u007f{\fs\u0019*?fK|y 1>RwB`,y]\u0017Hnt`V,\bs3o6-\u0019}tb\u000e}\u0005+5\u0004";
      h[119] = "(qe\u001f1v>9j\u0006\tr-n>\u0001^%p3`m8cvg:Vx~1h";
      h[120] = "!H($`Q{Ea$Yɱ\u0011]v77\u0018*Nh2>)+W\u007fw?\u0011{K)6Y";
      h[121] = "I`q\u0002[T\u0013m8\u0002bӅy 4SYN\u0005\u007f#\u0006\r,";
      h[122] = "\u001c\u0018\u000e|Q1\u001a\u0014\u0007unc\u0000\u001c\rh97^JV?np\b\u0016\u0011;Rv\u0004\u001f\u0018";
      h[123] = "cO\u000bznb9BBzWҰS[\u0000h&{3\t\nil";
      h[124] = "\u0006u\u0015f\u001f!\u000bh\u001d'~u\ru\u001f0\u0012G_0AlO\u0010\u0019x\u0005iNq\u000fh\r'~";
      h[125] = "ej\u0017T,6yu\u0013^\u001dhpv\u0017PqZ\"3N\u000f%\r'j\u001b\r{5wvML\u001d";
      h[126] = "\u0006S]PZs\\^\u0014PcԾ6\u0013\u0018\u0001XiJL\u000fT\f\u000b";
      h[127] = "B3\nY8$\u0018>CY\u0001˅r(C\u000fsd\u0018>\u000b\u0000j\\\u0016>\u000eB96\u0000v\u0001[\u0001mO0\nW8!\u001dv]00a\u000ewV\t|3H 1\na0H*\tZ}f\tL";
      h[128] = "*\u000eN'd@5\u0017@WsQ0\u0019EWlF \f\u000efz\u0011u~\u00069yGzDP:|MJD_;$Mr\u0014Cme+";
      h[129] = "9'\u0011\u0019\fg 6\u0011Q`o6 JG\f]ba\u0010\u001a`n)cX\u0018\nxalA ";
      h[130] = ".U\u0018\t\u0004\u001atXQ\t=Ŋ\u001eL_\n\f\u0003/AB\u0002M";
      h[131] = "\"\u001ao\u0002OS-Ge\b2C.\u0007I\u0014LM(\u0016\u0005\u001b\bF$Cf\u0003\u000f\u0017z{";
      h[132] = "}\u001bS#0^/\u0011RiQUrFA(QU&PY31\u0007,Q\u0013R";
      h[133] = "%\u0013jB\u0013\u00139\fnH\"M0\u000fjFN\u007fbJ3\u0019\u0018(#Nv\u001d_\u0010dBgX\"T0\nzMXBbNf!";
      h[134] = "\nk\r;$2PfD;\u001dĀ:wD9q;\u0001/U(b";
      h[135] = "\u001bm\u001b\u0003m\u0018\u001elM\u0001\t\u000f\u0004r\r\u0002\t\u0018\u0006`\u0001\u0017s\u001d\u00076\u0003s";
      h[136] = "\u000e@\"\u00065&\u0006N`\bYԊk\\?G$kS_4\u000b+";
      h[137] = "<\u000b\u000fU`\u001d>\u000eY\u0012\u0007\u0005=\u0018T\nk7lY\fW\u0007Q/^P\r<\u00112\u0019_m";
      h[138] = "R\b/\u0001TVQ\u0003c\u000ek\u0013T\u00038\u0015\u0007/I\u00022\u0010\n\u0007P\n\u0001\u0011\u0011\u0012A\u0017\u0015\u0001\u0005\u0000A\u001d_\u0017[\u0015]\u0006?EQ\u0014\u0017g$\u0012\u0004\u001fT\u0016\"B\u0006T,";
      h[139] = "\u0002\u0005\n\u0004\u0003d\u0003\u0016]\u0004><\u0006;\u0000\u0002Q9\u0010\u000bgR@eF\u0005\u001b\rW0\u0012g";
      h[140] = "!\u001e#1\u001d;{\u0013j1$ǻ\u0011Pgb@#*\u0010z%O";
      h[141] = "y\u0017Iso4u\u0010\u001cf^3q}\u0010feov\u0010\twe'";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = i[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               h[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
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
               var12 = b(1485190530825924L, 0L);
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
      Object var5 = h[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = i[var4];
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
               h[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(1485190530825924L, 0L);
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
               var23 = b(1485190530825924L, 0L);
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
         if (var8 != 231 && var8 != 251 && var8 != 'N' && var8 != 'n') {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 163) {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'C') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 231) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 251) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'N') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/render/C_B3684F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
