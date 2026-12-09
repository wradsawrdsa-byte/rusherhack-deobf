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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_465;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.render.C_1F2043;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class C_DB947F extends Command {
   private class_465<?> ɘ;
   private static final long b = C_D10D50.a(3688531540507167331L, -4566049026475561835L, MethodHandles.lookup().lookupClass()).a(18126323735445L);
   private static final String[] c;
   private static final String[] d;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;
   private static final Object[] k = new Object[58];
   private static final String[] l = new String[58];

   @CommandExecutor(
      subCommand = {"shulker"}
   )
   private String ώ() {
      long var1 = b ^ 42741813362729L;
      long var10001 = 8503669991252068091L;
      return this.ԟ();
   }

   @CommandExecutor(
      subCommand = {"enderchest", "echest"}
   )
   private String ɺ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DB947F.b J
      // 003: ldc2_w 41999252566243
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w -8733654825047197702
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 6
      // 015: ldc2_w -8732974388406611733
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: aload 3
      // 01f: ifnull 057
      // 022: ldc2_w -8734052553354751070
      // 025: lload 1
      // 026: pop2
      // 027: pop2
      // 028: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02b: ifnull 063
      // 02e: goto 03e
      // 031: ldc2_w -8733948030202893487
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: ldc2_w -8732974388406611733
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 047: goto 057
      // 04a: ldc2_w -8733948030202893487
      // 04d: lload 1
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast net/minecraft/class_151
      // 053: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 056: athrow
      // 057: ldc2_w -8734319943725590860
      // 05a: lload 1
      // 05b: pop2
      // 05c: pop2
      // 05d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 060: ifnonnull 090
      // 063: new org/rusherhack/core/command/exceptions/ValidationException
      // 066: dup
      // 067: sipush 32749
      // 06a: ldc2_w 3116883829918050663
      // 06d: lload 1
      // 06e: lxor
      // 06f: pop2
      // 070: pop
      // 071: ldc "<enc:1da1a8a4>"
      // 073: ldc2_w -8734455429513992321
      // 076: lload 1
      // 077: pop2
      // 078: pop2
      // 079: checkcast java/lang/String
      // 07c: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 07f: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 082: athrow
      // 083: ldc2_w -8733948030202893487
      // 086: lload 1
      // 087: pop2
      // 088: pop2
      // 089: checkcast net/minecraft/class_151
      // 08c: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 08f: athrow
      // 090: ldc2_w -8733872567236966014
      // 093: lload 1
      // 094: pop2
      // 095: pop2
      // 096: getstatic org/rusherhack/client/impl/Module_1A2A56.ւ Lorg/rusherhack/client/impl/Module_1A2A56;
      // 099: ldc2_w -8734602417003970944
      // 09c: lload 1
      // 09d: pop2
      // 09e: pop2
      // 09f: invokevirtual org/rusherhack/client/impl/Module_1A2A56.Ě ()Lnet/minecraft/class_2371;
      // 0a2: dup
      // 0a3: astore 4
      // 0a5: ifnonnull 0cb
      // 0a8: sipush 24194
      // 0ab: ldc2_w 2474876433141794829
      // 0ae: lload 1
      // 0af: lxor
      // 0b0: pop2
      // 0b1: pop
      // 0b2: ldc "Unable to find ender chest cache for this server. You have to be using the ExtraTooltips EnderChest setting for this command to work!"
      // 0b4: ldc2_w -8733360879000219349
      // 0b7: lload 1
      // 0b8: pop2
      // 0b9: pop2
      // 0ba: checkcast java/lang/String
      // 0bd: areturn
      // 0be: ldc2_w -8733948030202893487
      // 0c1: lload 1
      // 0c2: pop2
      // 0c3: pop2
      // 0c4: checkcast net/minecraft/class_151
      // 0c7: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ca: athrow
      // 0cb: new net/minecraft/class_1277
      // 0ce: dup
      // 0cf: sipush 9892
      // 0d2: ldc2_w 649626556577994393
      // 0d5: lload 1
      // 0d6: lxor
      // 0d7: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/C_DB947F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 0dc: bipush 1
      // 0dd: dup
      // 0de: pop2
      // 0df: invokespecial net/minecraft/class_1277.<init> (I)V
      // 0e2: astore 5
      // 0e4: bipush 3
      // 0e5: bipush 3
      // 0e6: ixor
      // 0e7: bipush 1
      // 0e8: dup
      // 0e9: pop2
      // 0ea: dup
      // 0eb: istore 0
      // 0ec: aload 4
      // 0ee: ldc2_w -8734307400171598691
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokevirtual net/minecraft/class_2371.size ()I
      // 0f7: if_icmpge 12e
      // 0fa: aload 5
      // 0fc: aload 4
      // 0fe: iload 0
      // 0ff: dup_x1
      // 100: iinc 0 1
      // 103: ldc2_w -8733450207085398262
      // 106: lload 1
      // 107: pop2
      // 108: pop2
      // 109: invokevirtual net/minecraft/class_2371.get (I)Ljava/lang/Object;
      // 10c: checkcast net/minecraft/class_1799
      // 10f: ldc2_w -8734020738230845932
      // 112: lload 1
      // 113: pop2
      // 114: pop2
      // 115: checkcast net/minecraft/class_1799
      // 118: invokeinterface net/minecraft/class_1263.method_5447 (ILnet/minecraft/class_1799;)V 3
      // 11d: iload 0
      // 11e: goto 0ec
      // 121: ldc2_w -8733948030202893487
      // 124: lload 1
      // 125: pop2
      // 126: pop2
      // 127: checkcast net/minecraft/class_151
      // 12a: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 12d: athrow
      // 12e: new net/minecraft/class_1733
      // 131: dup
      // 132: bipush -1
      // 133: bipush 1
      // 134: dup
      // 135: pop2
      // 136: ldc2_w -8732974388406611733
      // 139: lload 1
      // 13a: pop2
      // 13b: pop2
      // 13c: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 13f: ldc2_w -8734319943725590860
      // 142: lload 1
      // 143: pop2
      // 144: pop2
      // 145: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 148: ldc2_w -8732929121180646482
      // 14b: lload 1
      // 14c: pop2
      // 14d: pop2
      // 14e: invokevirtual net/minecraft/class_1657.method_31548 ()Lnet/minecraft/class_1661;
      // 151: aload 5
      // 153: invokespecial net/minecraft/class_1733.<init> (ILnet/minecraft/class_1661;Lnet/minecraft/class_1263;)V
      // 156: astore 0
      // 157: sipush 3213
      // 15a: ldc2_w 2360793989287565829
      // 15d: lload 1
      // 15e: lxor
      // 15f: pop2
      // 160: pop
      // 161: ldc "Opened this shulker"
      // 163: new net/minecraft/class_495
      // 166: aload 6
      // 168: dup_x1
      // 169: dup
      // 16a: pop2
      // 16b: dup
      // 16c: aload 0
      // 16d: ldc2_w -8732974388406611733
      // 170: lload 1
      // 171: pop2
      // 172: pop2
      // 173: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 176: ldc2_w -8734319943725590860
      // 179: lload 1
      // 17a: pop2
      // 17b: pop2
      // 17c: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 17f: ldc2_w -8732929121180646482
      // 182: lload 1
      // 183: pop2
      // 184: pop2
      // 185: invokevirtual net/minecraft/class_1657.method_31548 ()Lnet/minecraft/class_1661;
      // 188: sipush 5866
      // 18b: ldc2_w 3202301995279138927
      // 18e: lload 1
      // 18f: lxor
      // 190: pop2
      // 191: pop
      // 192: ldc "<enc:34fb399b>"
      // 194: ldc2_w -8734455429513992321
      // 197: lload 1
      // 198: pop2
      // 199: pop2
      // 19a: checkcast java/lang/String
      // 19d: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 1a0: ldc2_w -8734142763779228324
      // 1a3: lload 1
      // 1a4: pop2
      // 1a5: pop2
      // 1a6: checkcast java/lang/String
      // 1a9: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 1ac: invokespecial net/minecraft/class_495.<init> (Lnet/minecraft/class_1733;Lnet/minecraft/class_1661;Lnet/minecraft/class_2561;)V
      // 1af: ldc2_w -8734672727148962030
      // 1b2: lload 1
      // 1b3: pop2
      // 1b4: pop2
      // 1b5: putfield org/rusherhack/client/impl/C_DB947F.ɘ Lnet/minecraft/class_465;
      // 1b8: ldc2_w -8733713672043857585
      // 1bb: lload 1
      // 1bc: pop2
      // 1bd: pop2
      // 1be: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 1c1: aload 6
      // 1c3: ldc2_w -8734561527677571695
      // 1c6: lload 1
      // 1c7: pop2
      // 1c8: pop2
      // 1c9: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 1cc: ldc2_w -8733360879000219349
      // 1cf: lload 1
      // 1d0: pop2
      // 1d1: pop2
      // 1d2: checkcast java/lang/String
      // 1d5: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1d8: areturn
   }

   @Subscribe
   private void Ҡ(EventUpdate param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/client/impl/C_DB947F.b J
      // 03: ldc2_w 33410170033326
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 2487934667454010295
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 11: astore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: aload 4
      // 1a: ifnull 69
      // 1d: ldc2_w 2487408931465919327
      // 20: lload 2
      // 21: pop2
      // 22: pop2
      // 23: getfield org/rusherhack/client/impl/C_DB947F.ɘ Lnet/minecraft/class_465;
      // 26: ifnull 86
      // 29: goto 39
      // 2c: ldc2_w 2488222138824003356
      // 2f: lload 2
      // 30: pop2
      // 31: pop2
      // 32: checkcast net/minecraft/class_151
      // 35: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 38: athrow
      // 39: ldc2_w 2486838293294363814
      // 3c: lload 2
      // 3d: pop2
      // 3e: pop2
      // 3f: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 42: aload 1
      // 43: ldc2_w 2487408931465919327
      // 46: lload 2
      // 47: pop2
      // 48: pop2
      // 49: getfield org/rusherhack/client/impl/C_DB947F.ɘ Lnet/minecraft/class_465;
      // 4c: ldc2_w 2486129499855927589
      // 4f: lload 2
      // 50: pop2
      // 51: pop2
      // 52: checkcast net/minecraft/class_437
      // 55: invokevirtual net/minecraft/class_310.method_1507 (Lnet/minecraft/class_437;)V
      // 58: aload 1
      // 59: goto 69
      // 5c: ldc2_w 2488222138824003356
      // 5f: lload 2
      // 60: pop2
      // 61: pop2
      // 62: checkcast net/minecraft/class_151
      // 65: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 68: athrow
      // 69: aconst_null
      // 6a: ldc2_w 2487408931465919327
      // 6d: lload 2
      // 6e: pop2
      // 6f: pop2
      // 70: putfield org/rusherhack/client/impl/C_DB947F.ɘ Lnet/minecraft/class_465;
      // 73: ldc2_w 2487858227271490818
      // 76: lload 2
      // 77: pop2
      // 78: pop2
      // 79: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 7c: aload 1
      // 7d: ldc2_w 2487774563012385480
      // 80: lload 2
      // 81: pop2
      // 82: pop2
      // 83: invokevirtual org/rusherhack/core/event/EventBus.unsubscribe (Ljava/lang/Object;)V
      // 86: return
   }

   public C_DB947F() {
      long var1 = b ^ 78651712204072L;
      short var10003 = 3174;
      long var10004 = 7929264077635290922L ^ var1;
      String var3 = C_1F2043.ӭ("tTaZ");
      short var8 = 25082;
      long var10005 = 4479456919002966714L ^ var1;
      super(var3, "Peek into a shulker's contents while you are holding it");
      int var4 = 1;
      String[] var10001 = new String[2];
      var4 = (boolean)1;
      var4 = 3 >> 2;
      boolean var11 = true;
      short var9 = 2895;
      var10005 = 7051479439755477005L ^ var1;
      var10005 = -2665116498186700108L;
      var10001[var4] = C_1F2043.ӭ("<enc:2f110efa>");
      var4 = 5 >> 2;
      int var14 = 5 >> 2;
      short var10 = 20669;
      var10005 = 8195158049849564152L ^ var1;
      var10005 = -2663950409638589216L;
      var10001[var4] = "shulker";
      c<"Y">(this, var10001, -2664042500059426380L, var1);
   }

   @CommandExecutor
   private String ԟ() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/client/impl/C_DB947F.b J
      // 003: ldc2_w 111850062169592
      // 006: lxor
      // 007: lstore 1
      // 008: ldc2_w 8345329251134833377
      // 00b: lload 1
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/client/impl/C_AF7537.ʇ ()Ljava/lang/String;
      // 011: astore 3
      // 012: aload 0
      // 013: astore 6
      // 015: ldc2_w 8346715578535142896
      // 018: lload 1
      // 019: pop2
      // 01a: pop2
      // 01b: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 01e: aload 3
      // 01f: ifnull 057
      // 022: ldc2_w 8345498807157171897
      // 025: lload 1
      // 026: pop2
      // 027: pop2
      // 028: getfield net/minecraft/class_310.field_1687 Lnet/minecraft/class_638;
      // 02b: ifnull 077
      // 02e: goto 03e
      // 031: ldc2_w 8345604428769156682
      // 034: lload 1
      // 035: pop2
      // 036: pop2
      // 037: checkcast net/minecraft/class_151
      // 03a: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 03d: athrow
      // 03e: ldc2_w 8346715578535142896
      // 041: lload 1
      // 042: pop2
      // 043: pop2
      // 044: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 047: goto 057
      // 04a: ldc2_w 8345604428769156682
      // 04d: lload 1
      // 04e: pop2
      // 04f: pop2
      // 050: checkcast net/minecraft/class_151
      // 053: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 056: athrow
      // 057: ldc2_w 8345792163423888303
      // 05a: lload 1
      // 05b: pop2
      // 05c: pop2
      // 05d: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 060: aload 3
      // 061: ifnull 0b7
      // 064: ifnonnull 0a5
      // 067: goto 077
      // 06a: ldc2_w 8345604428769156682
      // 06d: lload 1
      // 06e: pop2
      // 06f: pop2
      // 070: checkcast net/minecraft/class_151
      // 073: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 076: athrow
      // 077: new org/rusherhack/core/command/exceptions/ValidationException
      // 07a: dup
      // 07b: sipush 3214
      // 07e: ldc2_w 982476688924684056
      // 081: lload 1
      // 082: lxor
      // 083: pop2
      // 084: pop
      // 085: ldc_w "<enc:1c83c000>"
      // 088: ldc2_w 8346217500792902244
      // 08b: lload 1
      // 08c: pop2
      // 08d: pop2
      // 08e: checkcast java/lang/String
      // 091: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 094: invokespecial org/rusherhack/core/command/exceptions/ValidationException.<init> (Ljava/lang/String;)V
      // 097: athrow
      // 098: ldc2_w 8345604428769156682
      // 09b: lload 1
      // 09c: pop2
      // 09d: pop2
      // 09e: checkcast net/minecraft/class_151
      // 0a1: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0a4: athrow
      // 0a5: ldc2_w 8346715578535142896
      // 0a8: lload 1
      // 0a9: pop2
      // 0aa: pop2
      // 0ab: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 0ae: ldc2_w 8345792163423888303
      // 0b1: lload 1
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 0b7: ldc2_w 8346966997851058745
      // 0ba: lload 1
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokevirtual net/minecraft/class_1309.method_6047 ()Lnet/minecraft/class_1799;
      // 0c0: dup
      // 0c1: astore 4
      // 0c3: ldc2_w 8347197596395066770
      // 0c6: lload 1
      // 0c7: pop2
      // 0c8: pop2
      // 0c9: invokevirtual net/minecraft/class_1799.method_7909 ()Lnet/minecraft/class_1792;
      // 0cc: dup
      // 0cd: astore 5
      // 0cf: instanceof net/minecraft/class_1747
      // 0d2: aload 3
      // 0d3: ifnull 10a
      // 0d6: ifeq 10d
      // 0d9: goto 0e9
      // 0dc: ldc2_w 8345604428769156682
      // 0df: lload 1
      // 0e0: pop2
      // 0e1: pop2
      // 0e2: checkcast net/minecraft/class_151
      // 0e5: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0e8: athrow
      // 0e9: aload 5
      // 0eb: checkcast net/minecraft/class_1747
      // 0ee: ldc2_w 8348793380693353455
      // 0f1: lload 1
      // 0f2: pop2
      // 0f3: pop2
      // 0f4: invokevirtual net/minecraft/class_1747.method_7711 ()Lnet/minecraft/class_2248;
      // 0f7: instanceof net/minecraft/class_2480
      // 0fa: goto 10a
      // 0fd: ldc2_w 8345604428769156682
      // 100: lload 1
      // 101: pop2
      // 102: pop2
      // 103: checkcast net/minecraft/class_151
      // 106: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 109: athrow
      // 10a: ifne 131
      // 10d: sipush 20217
      // 110: ldc2_w 3385517093638827366
      // 113: lload 1
      // 114: lxor
      // 115: pop2
      // 116: pop
      // 117: ldc_w "You are not holding a shulker box"
      // 11a: ldc2_w 8347313083153703984
      // 11d: lload 1
      // 11e: pop2
      // 11f: pop2
      // 120: checkcast java/lang/String
      // 123: areturn
      // 124: ldc2_w 8345604428769156682
      // 127: lload 1
      // 128: pop2
      // 129: pop2
      // 12a: checkcast net/minecraft/class_151
      // 12d: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 130: athrow
      // 131: aload 4
      // 133: ldc2_w 8347039586575273182
      // 136: lload 1
      // 137: pop2
      // 138: pop2
      // 139: checkcast net/minecraft/class_1799
      // 13c: invokestatic org/rusherhack/client/api/utils/ItemUtils.getContainerItemsFromStack (Lnet/minecraft/class_1799;)Ljava/util/List;
      // 13f: astore 5
      // 141: new net/minecraft/class_1277
      // 144: dup
      // 145: sipush 11424
      // 148: ldc2_w 3829384337438255495
      // 14b: lload 1
      // 14c: lxor
      // 14d: invokedynamic c (IJ)I bsm=org/rusherhack/client/impl/C_DB947F.b (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 152: bipush 1
      // 153: dup
      // 154: pop2
      // 155: invokespecial net/minecraft/class_1277.<init> (I)V
      // 158: astore 4
      // 15a: bipush 5
      // 15b: bipush 3
      // 15c: ishr
      // 15d: bipush 1
      // 15e: dup
      // 15f: pop2
      // 160: dup
      // 161: istore 0
      // 162: aload 5
      // 164: ldc2_w 8345930327828546972
      // 167: lload 1
      // 168: pop2
      // 169: pop2
      // 16a: invokeinterface java/util/List.size ()I 1
      // 16f: if_icmpge 1a8
      // 172: aload 4
      // 174: aload 5
      // 176: iload 0
      // 177: dup_x1
      // 178: iinc 0 1
      // 17b: ldc2_w 8346920420373823445
      // 17e: lload 1
      // 17f: pop2
      // 180: pop2
      // 181: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
      // 186: checkcast net/minecraft/class_1799
      // 189: ldc2_w 8345669156756261647
      // 18c: lload 1
      // 18d: pop2
      // 18e: pop2
      // 18f: checkcast net/minecraft/class_1799
      // 192: invokeinterface net/minecraft/class_1263.method_5447 (ILnet/minecraft/class_1799;)V 3
      // 197: iload 0
      // 198: goto 162
      // 19b: ldc2_w 8345604428769156682
      // 19e: lload 1
      // 19f: pop2
      // 1a0: pop2
      // 1a1: checkcast net/minecraft/class_151
      // 1a4: invokestatic org/rusherhack/client/impl/C_DB947F.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1a7: athrow
      // 1a8: new net/minecraft/class_1733
      // 1ab: dup
      // 1ac: bipush -1
      // 1ad: bipush 1
      // 1ae: dup
      // 1af: pop2
      // 1b0: ldc2_w 8346715578535142896
      // 1b3: lload 1
      // 1b4: pop2
      // 1b5: pop2
      // 1b6: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1b9: ldc2_w 8345792163423888303
      // 1bc: lload 1
      // 1bd: pop2
      // 1be: pop2
      // 1bf: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1c2: ldc2_w 8346617835935758005
      // 1c5: lload 1
      // 1c6: pop2
      // 1c7: pop2
      // 1c8: invokevirtual net/minecraft/class_1657.method_31548 ()Lnet/minecraft/class_1661;
      // 1cb: aload 4
      // 1cd: invokespecial net/minecraft/class_1733.<init> (ILnet/minecraft/class_1661;Lnet/minecraft/class_1263;)V
      // 1d0: astore 0
      // 1d1: sipush 8888
      // 1d4: ldc2_w 3924968415435620655
      // 1d7: lload 1
      // 1d8: lxor
      // 1d9: pop2
      // 1da: pop
      // 1db: ldc "Opened this shulker"
      // 1dd: new net/minecraft/class_495
      // 1e0: aload 6
      // 1e2: dup_x1
      // 1e3: dup
      // 1e4: pop2
      // 1e5: dup
      // 1e6: aload 0
      // 1e7: ldc2_w 8346715578535142896
      // 1ea: lload 1
      // 1eb: pop2
      // 1ec: pop2
      // 1ed: getstatic org/rusherhack/client/api/Globals.mc Lnet/minecraft/class_310;
      // 1f0: ldc2_w 8345792163423888303
      // 1f3: lload 1
      // 1f4: pop2
      // 1f5: pop2
      // 1f6: getfield net/minecraft/class_310.field_1724 Lnet/minecraft/class_746;
      // 1f9: ldc2_w 8346617835935758005
      // 1fc: lload 1
      // 1fd: pop2
      // 1fe: pop2
      // 1ff: invokevirtual net/minecraft/class_1657.method_31548 ()Lnet/minecraft/class_1661;
      // 202: sipush 13428
      // 205: ldc2_w 8069707755332147177
      // 208: lload 1
      // 209: lxor
      // 20a: pop2
      // 20b: pop
      // 20c: ldc_w "<enc:e198e7f>"
      // 20f: ldc2_w 8346217500792902244
      // 212: lload 1
      // 213: pop2
      // 214: pop2
      // 215: checkcast java/lang/String
      // 218: invokestatic org/rusherhack/client/impl/render/C_1F2043.ӭ (Ljava/lang/String;)Ljava/lang/String;
      // 21b: ldc2_w 8345544931898361927
      // 21e: lload 1
      // 21f: pop2
      // 220: pop2
      // 221: checkcast java/lang/String
      // 224: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 227: invokespecial net/minecraft/class_495.<init> (Lnet/minecraft/class_1733;Lnet/minecraft/class_1661;Lnet/minecraft/class_2561;)V
      // 22a: ldc2_w 8346145266763606537
      // 22d: lload 1
      // 22e: pop2
      // 22f: pop2
      // 230: putfield org/rusherhack/client/impl/C_DB947F.ɘ Lnet/minecraft/class_465;
      // 233: ldc2_w 8345414444140235860
      // 236: lload 1
      // 237: pop2
      // 238: pop2
      // 239: getstatic org/rusherhack/client/C_D4316F.Վ Lorg/rusherhack/core/event/EventBus;
      // 23c: aload 6
      // 23e: ldc2_w 8346253239339112586
      // 241: lload 1
      // 242: pop2
      // 243: pop2
      // 244: invokevirtual org/rusherhack/core/event/EventBus.subscribe (Ljava/lang/Object;)V
      // 247: ldc2_w 8347313083153703984
      // 24a: lload 1
      // 24b: pop2
      // 24c: pop2
      // 24d: checkcast java/lang/String
      // 250: invokestatic org/rusherhack/client/api/ui/window/context/ContextAction.$ (Ljava/lang/String;)Ljava/lang/String;
      // 253: areturn
   }

   static {
      d();
      long var11 = b ^ 120646606000322L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var14 = 1; var14 < 8; var14++) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[12];
      int var18 = 0;
      String var17 = "\u0085ç8Y´þý½\u0083f\u008b÷[ÃSÌÐ\u0093\u0002T\u0088o°\u0001y\u000bTC·\u0081\u001b\b¸ê\u0007ã°\u0013¸ãþÒÞäu²\u0088Z^ÌìÈÀíêÜ\tú¨X\u0080ÕMï\u009e\u009aËÏu\u0099ÿýfÖ\u009bô^\u0006ïã££C÷>59H÷âÊÍÂ¯õû*\f²\u0005\u0018èF)o)(P/\u0014L\u0006ì~¹a\fÁQ]\r=\u0010\nÕ\u00195vGj¶\u009fg°ßÊÏÔ\u008e\"|HU«\u0098;\u009cà>,íÔ&\tý\u009e}\u0015J;\u0093&\u0006ß0\u00ad\u0015\u0095]\u0095Ä#\u001cFp9|DÉ\u0002îÛFiS'.,\u009aEHN\u008aðp\u0018ï\u009dz$$ï[aB±2\u0014a\u008eI´\u0003à¦\u0081Ñt\u00ad\u000e\u0085Ò:N;0'ÄÐ¶ûõb\u0002Ó`\rmY´g:\u0090§®:Q\u0087¹Rú\"0Ò\u001d\u0087)û,gL\u0000Ð\u009dÞ®\u001eÙLØ¾\u0089DÔHó§À\u0089RøV\u0010¼\u008aKòÆ\u000f Ú+]Rd\u00976¶7\u0003\u0096Xî\u001d¿\u0005Ô\u0004Ïn\u0082\u008afóN\u0007ü\u0083êÒÜ.\"dîâêG3IýÙ)\u008d\u008b\u000b=\u0005±\u0005\u0096Ht#\u001aµ\u0003P)\u0080?(ßµ÷²\u0018]öÉ`_\u007f\u0097\u009d5E¦½\u0089vÌûZÆ¬\u001a\rf»©ïõy¥\u008d³rÓ[\u001bÿy\u0086@dsÎ'\u0007\u0091\u008cã¦\u001cefY\u000by}\u0091\u001aÇÅÃ\u008a}¹0Tì4®\u0019\u0089\u001cVX)\u009d\u00192¡a\u000f_\u001c\b\u00877\nÌ<R'£gBÔ7Â0iú\u0004Í+¿ý!nK\u0016«GÐÊVk«6È¯\u0096¿¾ç¸D\u001d\u0089m4ÓKûu«\u000fY5\u0001pa>kF\u009bG4© \u000b\u001a\u0094\u0015ýéæ\\ÞAá\u000b$H(O6A[\u0000?\u001fuÒNMN[pRÜÛ.\u008eN©\räÚAÍzBÇpês£\u001bÜË)¾\u00045 ð&e@\u0011â\u008c|ua\u001f_\u009fSÓÙÎðk\u0010\u0085\u0011fuá¥a\u0088¼Ý\u001aD \u0084qò?uØXÇ\u008e©¹¼ÿgÐjÃ\n\u0006öeÒ!\u001d¤\u00129l\u0011Òä\u0014\u0010J\u0016\u0093\u0086ª]\u009ea\u001a¶Y¨ÐÐ9!";
      int var19 = "\u0085ç8Y´þý½\u0083f\u008b÷[ÃSÌÐ\u0093\u0002T\u0088o°\u0001y\u000bTC·\u0081\u001b\b¸ê\u0007ã°\u0013¸ãþÒÞäu²\u0088Z^ÌìÈÀíêÜ\tú¨X\u0080ÕMï\u009e\u009aËÏu\u0099ÿýfÖ\u009bô^\u0006ïã££C÷>59H÷âÊÍÂ¯õû*\f²\u0005\u0018èF)o)(P/\u0014L\u0006ì~¹a\fÁQ]\r=\u0010\nÕ\u00195vGj¶\u009fg°ßÊÏÔ\u008e\"|HU«\u0098;\u009cà>,íÔ&\tý\u009e}\u0015J;\u0093&\u0006ß0\u00ad\u0015\u0095]\u0095Ä#\u001cFp9|DÉ\u0002îÛFiS'.,\u009aEHN\u008aðp\u0018ï\u009dz$$ï[aB±2\u0014a\u008eI´\u0003à¦\u0081Ñt\u00ad\u000e\u0085Ò:N;0'ÄÐ¶ûõb\u0002Ó`\rmY´g:\u0090§®:Q\u0087¹Rú\"0Ò\u001d\u0087)û,gL\u0000Ð\u009dÞ®\u001eÙLØ¾\u0089DÔHó§À\u0089RøV\u0010¼\u008aKòÆ\u000f Ú+]Rd\u00976¶7\u0003\u0096Xî\u001d¿\u0005Ô\u0004Ïn\u0082\u008afóN\u0007ü\u0083êÒÜ.\"dîâêG3IýÙ)\u008d\u008b\u000b=\u0005±\u0005\u0096Ht#\u001aµ\u0003P)\u0080?(ßµ÷²\u0018]öÉ`_\u007f\u0097\u009d5E¦½\u0089vÌûZÆ¬\u001a\rf»©ïõy¥\u008d³rÓ[\u001bÿy\u0086@dsÎ'\u0007\u0091\u008cã¦\u001cefY\u000by}\u0091\u001aÇÅÃ\u008a}¹0Tì4®\u0019\u0089\u001cVX)\u009d\u00192¡a\u000f_\u001c\b\u00877\nÌ<R'£gBÔ7Â0iú\u0004Í+¿ý!nK\u0016«GÐÊVk«6È¯\u0096¿¾ç¸D\u001d\u0089m4ÓKûu«\u000fY5\u0001pa>kF\u009bG4© \u000b\u001a\u0094\u0015ýéæ\\ÞAá\u000b$H(O6A[\u0000?\u001fuÒNMN[pRÜÛ.\u008eN©\räÚAÍzBÇpês£\u001bÜË)¾\u00045 ð&e@\u0011â\u008c|ua\u001f_\u009fSÓÙÎðk\u0010\u0085\u0011fuá¥a\u0088¼Ý\u001aD \u0084qò?uØXÇ\u008e©¹¼ÿgÐjÃ\n\u0006öeÒ!\u001d¤\u00129l\u0011Òä\u0014\u0010J\u0016\u0093\u0086ª]\u009ea\u001a¶Y¨ÐÐ9!"
         .length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while (true) {
         String var24 = var17.substring(++var23, var23 + var16);
         int var10001 = -1;

         while (true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     c = var20;
                     d = new String[12];
                     j = new HashMap(13);
                     Cipher var0;
                     var10000 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     var10002 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for (int var1 = 1; var1 < 8; var1++) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "ÆiÓ\u0000\u0006ló\u0092+\u0002S\u008c\u0000\u0098\rÍ";
                     int var5 = "ÆiÓ\u0000\u0006ló\u0092+\u0002S\u008c\u0000\u0098\rÍ".length();
                     byte var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56
                           | ((long)var7[1] & 255L) << 48
                           | ((long)var7[2] & 255L) << 40
                           | ((long)var7[3] & 255L) << 32
                           | ((long)var7[4] & 255L) << 24
                           | ((long)var7[5] & 255L) << 16
                           | ((long)var7[6] & 255L) << 8
                           | (long)var7[7] & 255L;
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
                        long var10004 = ((long)var10[0] & 255L) << 56
                           | ((long)var10[1] & 255L) << 48
                           | ((long)var10[2] & 255L) << 40
                           | ((long)var10[3] & 255L) << 32
                           | ((long)var10[4] & 255L) << 24
                           | ((long)var10[5] & 255L) << 16
                           | ((long)var10[6] & 255L) << 8
                           | (long)var10[7] & 255L;
                        byte var38 = -1;
                        var6[var10001] = var10004;
                     } while (var2 < var5);

                     h = var6;
                     i = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "Ö\u008fq\u0015r\u000bÂÅÉ\u008fS´\tª\u0085ú&TåÝô½\u0083Ä\u0080\u000fUÿ\u0081[QÙ\u0001èí6í\u0080¿=Æ)\u0005åø\u008f\u000f\nÉ\u0018\u001b\u0094]Ù;?9`ÇT9>tÃ\u0018|OµûXöQwHxºÖÝ\u0006£<\u000fç·s\u0096Õ-â";
                  var19 = "Ö\u008fq\u0015r\u000bÂÅÉ\u008fS´\tª\u0085ú&TåÝô½\u0083Ä\u0080\u000fUÿ\u0081[QÙ\u0001èí6í\u0080¿=Æ)\u0005åø\u008f\u000f\nÉ\u0018\u001b\u0094]Ù;?9`ÇT9>tÃ\u0018|OµûXöQwHxºÖÝ\u0006£<\u000fç·s\u0096Õ-â"
                     .length();
                  var16 = '@';
                  var23 = -1;
            }

            var24 = var17.substring(++var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static class_151 a(class_151 var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20558;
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
            throw new RuntimeException("org/rusherhack/client/impl/C_DB947F", var10);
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DB947F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30460;
      if (i[var3] == null) {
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
         long var5 = h[var3];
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
         Object[] var9 = (Object[])j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("org/rusherhack/client/impl/C_DB947F", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         i[var3] = var15;
      }

      return i[var3];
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
         throw new RuntimeException("org/rusherhack/client/impl/C_DB947F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int m(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (l[var4] != null) {
         return var4;
      } else {
         Object var5 = k[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 57;
               case 1 -> 42;
               case 2 -> 45;
               case 3 -> 39;
               case 4 -> 21;
               case 5 -> 13;
               case 6 -> 40;
               case 7 -> 48;
               case 8 -> 46;
               case 9 -> 20;
               case 10 -> 47;
               case 11 -> 43;
               case 12 -> 55;
               case 13 -> 19;
               case 14 -> 12;
               case 15 -> 61;
               case 16 -> 2;
               case 17 -> 63;
               case 18 -> 22;
               case 19 -> 23;
               case 20 -> 7;
               case 21 -> 18;
               case 22 -> 50;
               case 23 -> 3;
               case 24 -> 41;
               case 25 -> 51;
               case 26 -> 9;
               case 27 -> 49;
               case 28 -> 38;
               case 29 -> 56;
               case 30 -> 60;
               case 31 -> 4;
               case 32 -> 30;
               case 33 -> 5;
               case 34 -> 32;
               case 35 -> 6;
               case 36 -> 16;
               case 37 -> 62;
               case 38 -> 29;
               case 39 -> 35;
               case 40 -> 37;
               case 41 -> 53;
               case 42 -> 17;
               case 43 -> 27;
               case 44 -> 11;
               case 45 -> 36;
               case 46 -> 59;
               case 47 -> 26;
               case 48 -> 1;
               case 49 -> 34;
               case 50 -> 8;
               case 51 -> 33;
               case 52 -> 15;
               case 53 -> 25;
               case 54 -> 44;
               case 55 -> 52;
               case 56 -> 14;
               case 57 -> 10;
               case 58 -> 31;
               case 59 -> 24;
               case 60 -> 58;
               case 61 -> 54;
               case 62 -> 0;
               default -> 28;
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

            l[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void d() {
      k[0] = "[9N+[\u0004G#LwA\u0010W \u0007fE\u0018Q%]+@\u001cD'\u0007Ѭ";
      k[1] = "\u0003QA.)d\b^PaT|\u001bYY(";
      k[2] = "l\"\n\u001f\b\fp8\bC\u0012\u0018`;CR\u0016\u0010f>\u0019\u001f\u0013\u0014s<CC\u001f\u0017g5\u001f\u001fţ";
      k[3] = "V\u00051\u0017\u0012MJ\u001f3K\bYZ\u001cxZ\u000fJ\\Y5V\rUX\u00192\u0017!ZJ\u0003$X\u0003Lz\u0018;T\u0001V]";
      k[4] = "\u0003\u0012\u0006\u001d\u001anv2\r\u0012\u000b!\u000b*\u001e\u0015\u0002hc";
      k[5] = void.class;
      l[5] = "java/lang/Void";
      k[6] = "pB!p(elX#,2q|[h=6yz^2p;`v\u001e37tgv^\"1->|_(*?hk\u001e\u000514dzH2\u001f9dv_(";
      k[7] = " DPK!\r DG\u0017-\u0002:\u000fG\t-\u0017=~\u0015RxS";
      k[8] = "\u0006qc\u0012\u000bZ\u0006qtN\u0007U\u001c:tP\u0007@\u001bK%\u000eR\u000b";
      k[9] = "\u0013\u0013F-Mu\u0013\u0013QqAz\tXQoAo\u000e)\u00065\u0015";
      k[10] = "\u001aT\u007f\u000bpZ\u0006N}WjN\u0016M6Fm]\u0010\b}SgA\u0001\b]SgA\u0001dmV";
      k[11] = "\u001d,#3_W\u0016#2|>Y\u001d(6&";
      k[12] = ">7\u0014E4f>7\u0003\u00198i$|\u0003\u00078|#\rSZi";
      k[13] = "3gLj\u0019A3g[6\u0015N),[(\u0015[.]\u000fpB";
      k[14] = "{J\u000b=\u001cOeB\u0011r~Sb_";
      k[15] = int.class;
      l[15] = "java/lang/Integer";
      k[16] = "A`\u001123RA`\u0006n?][+\u0006p?H\\ZT+g\u0002";
      k[17] = "y;*NrOy;=\u0012~@cp=\f~Ud\u0001hS'";
      k[18] = ":,6\u0003=\n:,!_1\u0005 g!A1\u0010'\u0016p\u0018fR";
      k[19] = "~\u0016XjRS~\u0016O6^\\d]O(^Ic,\u0019v\n\n";
      k[20] = "\t\u0002#u\u0010\\\u0015\u0018!)\nH\u0005\u001bj8\u000e@\u0003\u001e0u\u0003Y\u000f^1/\u000bE\u0015^\r/\u0007D3\u0004-7\u0011";
      k[21] = "\u0012\u0001INFJ\u0012\u0001^\u0012JE\bJ^\fJP\u000f;\fU\u001a";
      k[22] = "}\bKDk=}\b\\\u0018g2gC\\\u0006g'`2\u000eX0g";
      k[23] = "ZP|\b3\u000eZPkT?\u0001@\u001bkJ?\u0014Gj9\u0010hV";
      k[24] = "\u001f88$\u0018>\u0003\":x\u0002*\u0013!qi\u0006\"\u0015$+$\u0003&\u0000&qĲ";
      k[25] = "\"*t[\u0002\u007f>0v\u0007\u0018k.3=\u0016\u001cc(6g[\u0011z$vT\u0019\u001fh,4`";
      k[26] = "\u001c\b2cd\r\u0000\u00120?~\u0019\u0010\u0011{.z\u0011\u0016\u0014!cщ";
      k[27] = "EI\r~ZBEI\u001a\"VM_\u0002\u001a<VXXsHg\u000e\u0019";
      k[28] = "/(#V;632!\n!\"#1j\u001b%*%40V .06jҕ";
      k[29] = "G^a\u0001>xG^v]2w]\u0015vC2bZd'\u001cd ";
      k[30] = "D\u000eL\u000bPAD\u000e[W\\N^E[I\\[Y4\f\u0016\n";
      k[31] = "Dg\u0006]sR@9\b\u0004\u0017^\u0014&\tS{lFeP\r\u0017\u0006\u000ba\u0005HtW\u00154\u00134";
      k[32] = "\u007fjNF+ubeL\u0003Iċ\u001dxBD'fqdM\\(\u0019";
      k[33] = "][\u0001wP;^\u000bPNɲA\nV\u001a#R<Z\u0003\u001b(";
      k[34] = "dTOMhgeGI\r\u0006ӧ]S\u0013\u000b:y'R\u0012H\u0006{l\u0010\u001eJ|zmS\"";
      k[35] = "/CMGA\u0016rR\u001dM<\\mF\u000bGFFzAp\u001c\u0001@w\u0015\u0014@[Ih,KRQA/B\u0011RUJ\u0010";
      k[36] = "JtAa\u0003\"Jm\u000bry#\u001b|\u0015l.tE+M\u0000Hs\u0011a\u000e?\b0\u0015o";
      k[37] = "\f}A]X@\u000f-\u0010dԽ:\u001c,\u001bXQ@\u001d-Xd";
      k[38] = "8giGfU=9 EY_0%5%0^32 \\gKh<X";
      k[39] = "AX1W\u0017M]W)XhZCE!9\u0001[@R4@VN\u001b\\L";
      k[40] = "\f\u000fM\u0005e(\f\u0016\u0007\u0016\u001f)]\u0007\u0019\bH~\u0002ZBdt+\r\u0016\u0019\u001dr'\u0006T";
      k[41] = "\fV\u0000TXw\u001cO\u0015Tik\nW\u0010L\u0005Y[\u0010L\u0014Q\u000e\u001e\u001aJ\u0017\u0012t\u001f\u001b\t+\u0005e\u0005I\u0011B\u0003`\u0018Sp";
      k[42] = "ZP\u0017gg!Y\u0000F^|[]\u000e\u001d%(cRA\u0011e\u00155\rZ\fc-:BVL^";
      k[43] = "\u001fF!\\5\u001d\u001bL)^ME\u001cT/^!wL\u0014s\u0006MI\u000bJ*A4\u001e\u001e\u0011$9'O\tHv\t \\IPO\u00023M\u0017\u0017!X3I\u001c(";
      k[44] = ")|\u007f F1tm/*;}ph?!@klr(&;0+t%r_lq}:K\u0000~{u}%Z~\u007f~B";
      k[45] = ",h\u001bu}_1g\u00190\u001fֹN{\ti`Q\"f\u0006k%";
      k[46] = "o}Ghh^`6\tcTʳ\u0000t\u00077hGzu\u0006tT";
      k[47] = "4g^mFwn2K)vՀUfMk\u001d{d;\\;\u0017";
      k[48] = "Y8%m\u0010&^+eu)s^+=jEA\ffe<)t\u000297sDqIn=\r";
      k[49] = "-kzTeFk~jQ\u000bL{\u007f_\tjLl~mm1Xfxd\u0014k\u0015lx\u0016VuHq,x\fuLz\u0013";
      k[50] = "/\b:h(xc\u0005=#\u0019i\u0013\u0016u\"%>i\u0017ta\u0019<\"Uxcc=#\u0016D";
      k[51] = "YH+P#_EG3_\\\\W[VW&Q__/\u00003\nQ'f\u0003;T\u0003C:Y2K:";
      k[52] = "W4V\u0001^&Rj\u001f\u0003a8Sxg\n\u001b5[|\u001e]\u000enU\u0004W^\u00060\u0007`\u000b\u0004\u000f/>";
      k[53] = "t[)y\bi4\u0018-ww3(\u0019\"n\u001b\u0001{]~6w<*\u001d\"0G;9]:\t";
      k[54] = "3_`,q;d\u0000};K-3\u001cO\"->7\u0001b(1\u0003\"\ra>\u000589\u0005_9\")=`n*3\"gPi9s:^\t4t)}/\fj=+B";
      k[55] = "\u007f\t]+_y\u007f\u0010\u00178%s\"\u0010\r-IAvQUu%r&\u0005\u0017&Zu\"\u0012RJ\u001eh\"\nR$Dh&\u0001m";
      k[56] = ":h`N\tUz+d@v\u000ff*kY\u001a=0o6\u0002FjdjqP\u0011\u0004:-gOv";
      k[57] = "i\\e\u007fkohOv\"\u000bob\"%&;ksM%?qx";
   }

   private static Class n(long var0, long var2) {
      Class var5 = null;
      int var4 = m(var0, var2);
      Object var6 = k[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(l[var4]);
            k[var4] = var5;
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = l[var4];
         int var7 = var6.indexOf(8);
         Class var8 = n(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = n(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = g(var12, var10, var11);
            if (var13 != null) {
               k[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = h(var14[var15], var10, var11);
                  if (var13 != null) {
                     k[var4] = var13;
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
               var12 = n(828518281975285L, 0L);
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
      Object var5 = k[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = l[var4];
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
               k[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = n(828518281975285L, 0L);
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
                     k[var4] = var19;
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
               var23 = n(828518281975285L, 0L);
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
         if (var8 != 'f' && var8 != 225 && var8 != 'b' && var8 != 248) {
            var11 = p(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'Y') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 'N') {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = o(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 'f') {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 225) {
               var9 = var0.findSetter(var12, var18, var14);
            } else if (var8 == 'b') {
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

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/client/impl/C_DB947F" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
