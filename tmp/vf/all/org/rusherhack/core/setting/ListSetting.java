package org.rusherhack.core.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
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
import org.rusherhack.client.impl.C_D10D50;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.local.LocalAccess;

public abstract class ListSetting<T> extends Setting<ListSetting$ListHolder<T>> implements Iterable<T> {
   private final boolean ƶ;
   private static String[] է;
   private static final long c = C_D10D50.a(-3240450930157683956L, 7360448880117293902L, MethodHandles.lookup().lookupClass()).a(232259583782754L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final Object[] t = new Object[111];
   private static final String[] u = new String[111];

   public AbstractCommand createClearCommand(AbstractCommand var1) {
      long var2 = c ^ 89501119773876L;
      short var10004 = 11618;
      long var10005 = 1348302330243684694L ^ var2;
      var10005 = 5212296687748001464L;
      String var6 = "clear";
      short var8 = 23513;
      long var10006 = 297523123539079147L ^ var2;
      var10006 = 5210680182882195294L;
      return new ListSetting$6(this, var1, var6, "Clears the list");
   }

   public Collection<T> getList() {
      long var1 = c ^ 103267989625412L;
      long var10001 = -5862362596924658056L;
      ListSetting$ListHolder var10000 = (ListSetting$ListHolder)this.getValue();
      var10001 = -5855615449907508814L;
      return var10000.ӊ;
   }

   public ListSetting<T> setDescription(String var1) {
      return (ListSetting<T>)super.setDescription(var1);
   }

   public ListSetting(String var1, T... var2) {
      this(var1, "", new ArrayList<>(List.of((T[])var2)));
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 003: ldc2_w 27414048745018
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 1353888424843102947
      // 00b: lload 2
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 011: istore 4
      // 013: aload 0
      // 014: astore 5
      // 016: aload 5
      // 018: ldc2_w 1352636101064895859
      // 01b: lload 2
      // 01c: pop2
      // 01d: pop2
      // 01e: getfield org/rusherhack/core/setting/ListSetting.ƶ Z
      // 021: ifeq 035
      // 024: new org/rusherhack/core/setting/ListSetting$1
      // 027: dup
      // 028: aload 1
      // 029: aload 5
      // 02b: dup_x1
      // 02c: invokespecial org/rusherhack/core/setting/ListSetting$1.<init> (Lorg/rusherhack/core/setting/ListSetting;Lorg/rusherhack/core/command/AbstractCommand;Lorg/rusherhack/core/setting/ListSetting;)V
      // 02f: astore 0
      // 030: aload 5
      // 032: goto 043
      // 035: new org/rusherhack/core/setting/ListSetting$2
      // 038: dup
      // 039: aload 1
      // 03a: aload 5
      // 03c: dup_x1
      // 03d: invokespecial org/rusherhack/core/setting/ListSetting$2.<init> (Lorg/rusherhack/core/setting/ListSetting;Lorg/rusherhack/core/command/AbstractCommand;Lorg/rusherhack/core/setting/ListSetting;)V
      // 040: astore 0
      // 041: aload 5
      // 043: aload 0
      // 044: ldc2_w 1353492013323144861
      // 047: lload 2
      // 048: pop2
      // 049: pop2
      // 04a: checkcast org/rusherhack/core/command/AbstractCommand
      // 04d: invokevirtual org/rusherhack/core/setting/ListSetting.createAddCommand (Lorg/rusherhack/core/command/AbstractCommand;)Lorg/rusherhack/core/command/AbstractCommand;
      // 050: dup
      // 051: astore 1
      // 052: iload 4
      // 054: ifeq 099
      // 057: ifnull 088
      // 05a: goto 06a
      // 05d: ldc2_w 1359528589717911391
      // 060: lload 2
      // 061: pop2
      // 062: pop2
      // 063: checkcast net/minecraft/class_151
      // 066: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 069: athrow
      // 06a: aload 0
      // 06b: aload 1
      // 06c: ldc2_w 1352498030488581892
      // 06f: lload 2
      // 070: pop2
      // 071: pop2
      // 072: checkcast org/rusherhack/core/command/AbstractCommand
      // 075: invokevirtual org/rusherhack/core/command/AbstractCommand.registerSubCommand (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 078: goto 088
      // 07b: ldc2_w 1359528589717911391
      // 07e: lload 2
      // 07f: pop2
      // 080: pop2
      // 081: checkcast net/minecraft/class_151
      // 084: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 087: athrow
      // 088: aload 5
      // 08a: aload 0
      // 08b: ldc2_w 1359999271610525170
      // 08e: lload 2
      // 08f: pop2
      // 090: pop2
      // 091: checkcast org/rusherhack/core/command/AbstractCommand
      // 094: invokevirtual org/rusherhack/core/setting/ListSetting.createRemoveCommand (Lorg/rusherhack/core/command/AbstractCommand;)Lorg/rusherhack/core/command/AbstractCommand;
      // 097: dup
      // 098: astore 1
      // 099: iload 4
      // 09b: ifeq 0e0
      // 09e: ifnull 0cf
      // 0a1: goto 0b1
      // 0a4: ldc2_w 1359528589717911391
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast net/minecraft/class_151
      // 0ad: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: aload 1
      // 0b3: ldc2_w 1352498030488581892
      // 0b6: lload 2
      // 0b7: pop2
      // 0b8: pop2
      // 0b9: checkcast org/rusherhack/core/command/AbstractCommand
      // 0bc: invokevirtual org/rusherhack/core/command/AbstractCommand.registerSubCommand (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 0bf: goto 0cf
      // 0c2: ldc2_w 1359528589717911391
      // 0c5: lload 2
      // 0c6: pop2
      // 0c7: pop2
      // 0c8: checkcast net/minecraft/class_151
      // 0cb: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ce: athrow
      // 0cf: aload 5
      // 0d1: aload 0
      // 0d2: ldc2_w 1354254328687299351
      // 0d5: lload 2
      // 0d6: pop2
      // 0d7: pop2
      // 0d8: checkcast org/rusherhack/core/command/AbstractCommand
      // 0db: invokevirtual org/rusherhack/core/setting/ListSetting.createListCommand (Lorg/rusherhack/core/command/AbstractCommand;)Lorg/rusherhack/core/command/AbstractCommand;
      // 0de: dup
      // 0df: astore 1
      // 0e0: iload 4
      // 0e2: ifeq 127
      // 0e5: ifnull 116
      // 0e8: goto 0f8
      // 0eb: ldc2_w 1359528589717911391
      // 0ee: lload 2
      // 0ef: pop2
      // 0f0: pop2
      // 0f1: checkcast net/minecraft/class_151
      // 0f4: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f7: athrow
      // 0f8: aload 0
      // 0f9: aload 1
      // 0fa: ldc2_w 1352498030488581892
      // 0fd: lload 2
      // 0fe: pop2
      // 0ff: pop2
      // 100: checkcast org/rusherhack/core/command/AbstractCommand
      // 103: invokevirtual org/rusherhack/core/command/AbstractCommand.registerSubCommand (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 106: goto 116
      // 109: ldc2_w 1359528589717911391
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast net/minecraft/class_151
      // 112: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 115: athrow
      // 116: aload 5
      // 118: aload 0
      // 119: ldc2_w 1353218580529000622
      // 11c: lload 2
      // 11d: pop2
      // 11e: pop2
      // 11f: checkcast org/rusherhack/core/command/AbstractCommand
      // 122: invokevirtual org/rusherhack/core/setting/ListSetting.createClearCommand (Lorg/rusherhack/core/command/AbstractCommand;)Lorg/rusherhack/core/command/AbstractCommand;
      // 125: dup
      // 126: astore 1
      // 127: ifnull 148
      // 12a: aload 0
      // 12b: aload 1
      // 12c: ldc2_w 1352498030488581892
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: checkcast org/rusherhack/core/command/AbstractCommand
      // 135: invokevirtual org/rusherhack/core/command/AbstractCommand.registerSubCommand (Lorg/rusherhack/core/command/AbstractCommand;)V
      // 138: goto 148
      // 13b: ldc2_w 1359528589717911391
      // 13e: lload 2
      // 13f: pop2
      // 140: pop2
      // 141: checkcast net/minecraft/class_151
      // 144: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 147: athrow
      // 148: aload 0
      // 149: areturn
   }

   public boolean add(T param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 03: ldc2_w 61406942586737
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -3205765312652407896
      // 0b: lload 2
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 11: istore 4
      // 13: aload 0
      // 14: aload 1
      // 15: astore 0
      // 16: astore 1
      // 17: aload 1
      // 18: ldc2_w -3200167893746795882
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/core/setting/ListSetting.getList ()Ljava/util/Collection;
      // 21: aload 0
      // 22: ldc2_w -3201226404085120516
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
      // 2d: dup
      // 2e: istore 0
      // 2f: iload 4
      // 31: ifeq ac
      // 34: ifeq ab
      // 37: goto 47
      // 3a: ldc2_w -3200604427198958060
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast net/minecraft/class_151
      // 43: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46: athrow
      // 47: aload 1
      // 48: ldc2_w -3200965798593436661
      // 4b: lload 2
      // 4c: pop2
      // 4d: pop2
      // 4e: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 51: iload 4
      // 53: ifeq 93
      // 56: goto 66
      // 59: ldc2_w -3200604427198958060
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: ifnull ab
      // 69: goto 79
      // 6c: ldc2_w -3200604427198958060
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 1
      // 7a: ldc2_w -3200965798593436661
      // 7d: lload 2
      // 7e: pop2
      // 7f: pop2
      // 80: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 83: goto 93
      // 86: ldc2_w -3200604427198958060
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: aload 1
      // 94: ldc2_w -3201533263291247795
      // 97: lload 2
      // 98: pop2
      // 99: pop2
      // 9a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 9d: checkcast org/rusherhack/core/setting/ListSetting$ListHolder
      // a0: ldc2_w -3202911999631871219
      // a3: lload 2
      // a4: pop2
      // a5: pop2
      // a6: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // ab: iload 0
      // ac: ireturn
   }

   public AbstractCommand createRemoveCommand(AbstractCommand param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 03: ldc2_w 93184688779653
      // 06: lxor
      // 07: lstore 2
      // 08: aload 0
      // 09: aload 1
      // 0a: astore 0
      // 0b: astore 1
      // 0c: ldc2_w -4217983374730486436
      // 0f: lload 2
      // 10: pop2
      // 11: pop2
      // 12: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 15: new org/rusherhack/core/setting/ListSetting$4
      // 18: dup
      // 19: aload 1
      // 1a: aload 0
      // 1b: sipush 2241
      // 1e: ldc2_w 7952809593409745356
      // 21: lload 2
      // 22: lxor
      // 23: pop2
      // 24: pop
      // 25: ldc "=*\" 9*"
      // 27: ldc2_w -4224082185068815761
      // 2a: lload 2
      // 2b: pop2
      // 2c: pop2
      // 2d: checkcast java/lang/String
      // 30: sipush 25592
      // 33: ldc2_w 5054541382599006968
      // 36: lload 2
      // 37: lxor
      // 38: pop2
      // 39: pop
      // 3a: ldc "Removes from the list"
      // 3c: ldc2_w -4223028868461845623
      // 3f: lload 2
      // 40: pop2
      // 41: pop2
      // 42: checkcast java/lang/String
      // 45: invokespecial org/rusherhack/core/setting/ListSetting$4.<init> (Lorg/rusherhack/core/setting/ListSetting;Lorg/rusherhack/core/command/AbstractCommand;Ljava/lang/String;Ljava/lang/String;)V
      // 48: dup
      // 49: astore 0
      // 4a: bipush 3
      // 4b: bipush 1
      // 4c: dup
      // 4d: pop2
      // 4e: anewarray 49
      // 51: bipush 1
      // 52: dup
      // 53: pop2
      // 54: dup
      // 55: bipush 3
      // 56: bipush 4
      // 57: iand
      // 58: bipush 1
      // 59: dup
      // 5a: pop2
      // 5b: sipush 27966
      // 5e: ldc2_w 852254858013070371
      // 61: lload 2
      // 62: lxor
      // 63: pop2
      // 64: pop
      // 65: ldc "=\""
      // 67: ldc2_w -4224082185068815761
      // 6a: lload 2
      // 6b: pop2
      // 6c: pop2
      // 6d: checkcast java/lang/String
      // 70: aastore
      // 71: dup
      // 72: bipush 3
      // 73: bipush 5
      // 74: iand
      // 75: dup
      // 76: dup
      // 77: pop2
      // 78: sipush 31748
      // 7b: ldc2_w 5076770163003802880
      // 7e: lload 2
      // 7f: lxor
      // 80: pop2
      // 81: pop
      // 82: ldc "delete"
      // 84: ldc2_w -4223028868461845623
      // 87: lload 2
      // 88: pop2
      // 89: pop2
      // 8a: checkcast java/lang/String
      // 8d: aastore
      // 8e: dup
      // 8f: bipush 2
      // 90: bipush 1
      // 91: dup
      // 92: pop2
      // 93: sipush 21887
      // 96: ldc2_w 6317588310355602531
      // 99: lload 2
      // 9a: lxor
      // 9b: pop2
      // 9c: pop
      // 9d: ldc "+*#"
      // 9f: ldc2_w -4224082185068815761
      // a2: lload 2
      // a3: pop2
      // a4: pop2
      // a5: checkcast java/lang/String
      // a8: aastore
      // a9: ldc2_w -4218095334328282841
      // ac: lload 2
      // ad: invokedynamic X (Ljava/lang/Object;Ljava/lang/Object;JJ)V bsm=org/rusherhack/core/setting/ListSetting.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // b2: istore 4
      // b4: aload 0
      // b5: iload 4
      // b7: ifne f1
      // ba: ldc2_w -4215406710306927683
      // bd: lload 2
      // be: pop2
      // bf: pop2
      // c0: invokestatic org/rusherhack/core/setting/Setting.ϓ ()Z
      // c3: ifeq e7
      // c6: goto d6
      // c9: ldc2_w -4224015664480165664
      // cc: lload 2
      // cd: pop2
      // ce: pop2
      // cf: checkcast net/minecraft/class_151
      // d2: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // d5: athrow
      // d6: bipush 0
      // d7: goto e8
      // da: ldc2_w -4224015664480165664
      // dd: lload 2
      // de: pop2
      // df: pop2
      // e0: checkcast net/minecraft/class_151
      // e3: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // e6: athrow
      // e7: bipush 1
      // e8: ldc2_w -4223919727859345289
      // eb: lload 2
      // ec: pop2
      // ed: pop2
      // ee: invokestatic org/rusherhack/core/setting/Setting.Ǭ (Z)V
      // f1: areturn
   }

   public ListSetting<T> setShouldSerialize(boolean var1) {
      return (ListSetting<T>)super.setShouldSerialize(var1);
   }

   public boolean contains(T var1) {
      long var2 = c ^ 16695571677250L;
      long var10001 = -5429792251570168411L;
      Collection var6 = this.getList();
      long var10002 = -5429984903925519938L;
      return var6.contains(var1);
   }

   public boolean removeAll(T... param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 03: ldc2_w 19660240869477
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w 7818718392630143347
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
      // 18: ldc2_w 7818986148093429122
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/core/setting/ListSetting.getList ()Ljava/util/Collection;
      // 21: aload 0
      // 22: ldc2_w 7826449900198687355
      // 25: lload 2
      // 26: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/setting/ListSetting.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ldc2_w 7826190780563381903
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: checkcast java/util/Collection
      // 34: invokeinterface java/util/Collection.removeAll (Ljava/util/Collection;)Z 2
      // 39: dup
      // 3a: istore 0
      // 3b: iload 4
      // 3d: ifne b8
      // 40: ifeq b7
      // 43: goto 53
      // 46: ldc2_w 7818544738001275136
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: aload 1
      // 54: ldc2_w 7820435504456424223
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 5d: iload 4
      // 5f: ifne 9f
      // 62: goto 72
      // 65: ldc2_w 7818544738001275136
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: ifnull b7
      // 75: goto 85
      // 78: ldc2_w 7818544738001275136
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: checkcast net/minecraft/class_151
      // 81: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 84: athrow
      // 85: aload 1
      // 86: ldc2_w 7820435504456424223
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 8f: goto 9f
      // 92: ldc2_w 7818544738001275136
      // 95: lload 2
      // 96: pop2
      // 97: pop2
      // 98: checkcast net/minecraft/class_151
      // 9b: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9e: athrow
      // 9f: aload 1
      // a0: ldc2_w 7819929338865658969
      // a3: lload 2
      // a4: pop2
      // a5: pop2
      // a6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a9: checkcast org/rusherhack/core/setting/ListSetting$ListHolder
      // ac: ldc2_w 7825249240389028889
      // af: lload 2
      // b0: pop2
      // b1: pop2
      // b2: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // b7: iload 0
      // b8: ireturn
   }

   public abstract JsonElement serializeElement(T var1);

   public ListSetting(String param1, String param2, boolean param3, Collection<T> param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 03: ldc2_w 115164118568866
      // 06: lxor
      // 07: lstore 5
      // 09: aload 0
      // 0a: aload 4
      // 0c: astore 0
      // 0d: astore 4
      // 0f: ldc2_w -337336721311358085
      // 12: lload 5
      // 14: pop2
      // 15: pop2
      // 16: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 19: iload 3
      // 1a: aload 4
      // 1c: dup_x1
      // 1d: dup_x2
      // 1e: aload 1
      // 1f: new org/rusherhack/core/setting/ListSetting$ListHolder
      // 22: aload 2
      // 23: dup_x1
      // 24: dup
      // 25: pop2
      // 26: dup
      // 27: new java/util/concurrent/atomic/AtomicBoolean
      // 2a: dup
      // 2b: bipush 4
      // 2c: bipush 5
      // 2d: ixor
      // 2e: dup
      // 2f: dup
      // 30: pop2
      // 31: invokespecial java/util/concurrent/atomic/AtomicBoolean.<init> (Z)V
      // 34: aload 0
      // 35: invokespecial org/rusherhack/core/setting/ListSetting$ListHolder.<init> (Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/Collection;)V
      // 38: invokespecial org/rusherhack/core/setting/Setting.<init> (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V
      // 3b: putfield org/rusherhack/core/setting/ListSetting.ƶ Z
      // 3e: new org/rusherhack/core/setting/ListSetting$ListHolder
      // 41: aload 4
      // 43: dup
      // 44: pop2
      // 45: dup
      // 46: new java/util/concurrent/atomic/AtomicBoolean
      // 49: dup
      // 4a: bipush 2
      // 4b: bipush 3
      // 4c: ixor
      // 4d: dup
      // 4e: dup
      // 4f: pop2
      // 50: invokespecial java/util/concurrent/atomic/AtomicBoolean.<init> (Z)V
      // 53: aload 0
      // 54: ldc2_w -334434360959247073
      // 57: lload 5
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast java/util/Collection
      // 5e: invokestatic java/util/List.copyOf (Ljava/util/Collection;)Ljava/util/List;
      // 61: invokespecial org/rusherhack/core/setting/ListSetting$ListHolder.<init> (Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/Collection;)V
      // 64: ldc2_w -341907025297354074
      // 67: lload 5
      // 69: pop2
      // 6a: pop2
      // 6b: putfield org/rusherhack/core/setting/Setting.defaultValue Ljava/lang/Object;
      // 6e: istore 7
      // 70: ldc2_w -340129006531975030
      // 73: lload 5
      // 75: pop2
      // 76: pop2
      // 77: invokestatic org/rusherhack/core/setting/Setting.ԉ ()Z
      // 7a: ifeq b0
      // 7d: iload 7
      // 7f: ifeq a5
      // 82: goto 93
      // 85: ldc2_w -340456766341095737
      // 88: lload 5
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: bipush 0
      // 94: goto a6
      // 97: ldc2_w -340456766341095737
      // 9a: lload 5
      // 9c: pop2
      // 9d: pop2
      // 9e: checkcast net/minecraft/class_151
      // a1: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // a4: athrow
      // a5: bipush 1
      // a6: ldc2_w -334206387668048795
      // a9: lload 5
      // ab: pop2
      // ac: pop2
      // ad: invokestatic org/rusherhack/core/setting/BooleanSetting.ͽ (Z)V
      // b0: return
   }

   public boolean addAll(T... param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 03: ldc2_w 75801042608761
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -2981946029301836945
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
      // 18: ldc2_w -2981722252055887970
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/core/setting/ListSetting.getList ()Ljava/util/Collection;
      // 21: aload 0
      // 22: ldc2_w -2989977120498759577
      // 25: lload 2
      // 26: invokedynamic Å (Ljava/lang/Object;JJ)Ljava/util/List; bsm=org/rusherhack/core/setting/ListSetting.f (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[  ]
      // 2b: ldc2_w -2981646454099275218
      // 2e: lload 2
      // 2f: pop2
      // 30: pop2
      // 31: checkcast java/util/Collection
      // 34: invokeinterface java/util/Collection.addAll (Ljava/util/Collection;)Z 2
      // 39: dup
      // 3a: istore 0
      // 3b: iload 4
      // 3d: ifne b8
      // 40: ifeq b7
      // 43: goto 53
      // 46: ldc2_w -2982130541659458788
      // 49: lload 2
      // 4a: pop2
      // 4b: pop2
      // 4c: checkcast net/minecraft/class_151
      // 4f: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 52: athrow
      // 53: aload 1
      // 54: ldc2_w -2982630102696599293
      // 57: lload 2
      // 58: pop2
      // 59: pop2
      // 5a: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 5d: iload 4
      // 5f: ifne 9f
      // 62: goto 72
      // 65: ldc2_w -2982130541659458788
      // 68: lload 2
      // 69: pop2
      // 6a: pop2
      // 6b: checkcast net/minecraft/class_151
      // 6e: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 71: athrow
      // 72: ifnull b7
      // 75: goto 85
      // 78: ldc2_w -2982130541659458788
      // 7b: lload 2
      // 7c: pop2
      // 7d: pop2
      // 7e: checkcast net/minecraft/class_151
      // 81: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 84: athrow
      // 85: aload 1
      // 86: ldc2_w -2982630102696599293
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 8f: goto 9f
      // 92: ldc2_w -2982130541659458788
      // 95: lload 2
      // 96: pop2
      // 97: pop2
      // 98: checkcast net/minecraft/class_151
      // 9b: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 9e: athrow
      // 9f: aload 1
      // a0: ldc2_w -2983162667438074299
      // a3: lload 2
      // a4: pop2
      // a5: pop2
      // a6: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // a9: checkcast org/rusherhack/core/setting/ListSetting$ListHolder
      // ac: ldc2_w -2989110698261137915
      // af: lload 2
      // b0: pop2
      // b1: pop2
      // b2: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // b7: iload 0
      // b8: ireturn
   }

   public ListSetting$ListHolder<T> parseValue(String param1, boolean param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 003: ldc2_w 49878617298368
      // 006: lxor
      // 007: lstore 3
      // 008: ldc2_w 2388198969053291734
      // 00b: lload 3
      // 00c: pop2
      // 00d: pop2
      // 00e: invokestatic org/rusherhack/core/setting/BooleanSetting.ʴ ()Z
      // 011: istore 5
      // 013: aload 0
      // 014: aload 1
      // 015: astore 0
      // 016: astore 1
      // 017: aload 0
      // 018: ldc_w "\u0014"
      // 01b: ldc2_w 2388159317421014570
      // 01e: lload 3
      // 01f: pop2
      // 020: pop2
      // 021: checkcast java/lang/String
      // 024: ldc2_w 2394079549960337248
      // 027: lload 3
      // 028: pop2
      // 029: pop2
      // 02a: checkcast java/lang/String
      // 02d: invokevirtual java/lang/String.startsWith (Ljava/lang/String;)Z
      // 030: iload 5
      // 032: ifne 071
      // 035: ifeq 0bb
      // 038: goto 048
      // 03b: ldc2_w 2388088399056110757
      // 03e: lload 3
      // 03f: pop2
      // 040: pop2
      // 041: checkcast net/minecraft/class_151
      // 044: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 047: athrow
      // 048: aload 0
      // 049: ldc_w "4"
      // 04c: ldc2_w 2387382806127658956
      // 04f: lload 3
      // 050: pop2
      // 051: pop2
      // 052: checkcast java/lang/String
      // 055: ldc2_w 2387449612609613280
      // 058: lload 3
      // 059: pop2
      // 05a: pop2
      // 05b: checkcast java/lang/String
      // 05e: invokevirtual java/lang/String.endsWith (Ljava/lang/String;)Z
      // 061: goto 071
      // 064: ldc2_w 2388088399056110757
      // 067: lload 3
      // 068: pop2
      // 069: pop2
      // 06a: checkcast net/minecraft/class_151
      // 06d: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 070: athrow
      // 071: iload 5
      // 073: ifne 09f
      // 076: ifeq 0bb
      // 079: goto 089
      // 07c: ldc2_w 2388088399056110757
      // 07f: lload 3
      // 080: pop2
      // 081: pop2
      // 082: checkcast net/minecraft/class_151
      // 085: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 088: athrow
      // 089: bipush 3
      // 08a: bipush 5
      // 08b: iand
      // 08c: dup
      // 08d: dup
      // 08e: pop2
      // 08f: goto 09f
      // 092: ldc2_w 2388088399056110757
      // 095: lload 3
      // 096: pop2
      // 097: pop2
      // 098: checkcast net/minecraft/class_151
      // 09b: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09e: athrow
      // 09f: aload 0
      // 0a0: dup_x1
      // 0a1: ldc2_w 2393866831446180355
      // 0a4: lload 3
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: invokevirtual java/lang/String.length ()I
      // 0aa: bipush 3
      // 0ab: bipush 5
      // 0ac: iand
      // 0ad: dup
      // 0ae: dup
      // 0af: pop2
      // 0b0: isub
      // 0b1: ldc2_w 2388744049718814166
      // 0b4: lload 3
      // 0b5: pop2
      // 0b6: pop2
      // 0b7: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 0ba: astore 0
      // 0bb: new java/util/ArrayList
      // 0be: dup
      // 0bf: invokespecial java/util/ArrayList.<init> ()V
      // 0c2: astore 6
      // 0c4: aload 0
      // 0c5: ldc_w "c"
      // 0c8: ldc2_w 2388159317421014570
      // 0cb: lload 3
      // 0cc: pop2
      // 0cd: pop2
      // 0ce: checkcast java/lang/String
      // 0d1: ldc2_w 2387603985448526492
      // 0d4: lload 3
      // 0d5: pop2
      // 0d6: pop2
      // 0d7: checkcast java/lang/String
      // 0da: invokevirtual java/lang/String.split (Ljava/lang/String;)[Ljava/lang/String;
      // 0dd: dup
      // 0de: astore 0
      // 0df: arraylength
      // 0e0: istore 7
      // 0e2: bipush 3
      // 0e3: bipush 4
      // 0e4: iand
      // 0e5: bipush 1
      // 0e6: dup
      // 0e7: pop2
      // 0e8: dup
      // 0e9: istore 8
      // 0eb: iload 7
      // 0ed: if_icmpge 14b
      // 0f0: aload 0
      // 0f1: iload 8
      // 0f3: aaload
      // 0f4: astore 9
      // 0f6: iload 5
      // 0f8: ifne 189
      // 0fb: aload 1
      // 0fc: aload 9
      // 0fe: ldc2_w 2394718894496205587
      // 101: lload 3
      // 102: pop2
      // 103: pop2
      // 104: checkcast java/lang/String
      // 107: invokevirtual org/rusherhack/core/setting/ListSetting.parseElement (Ljava/lang/String;)Ljava/lang/Object;
      // 10a: dup
      // 10b: astore 9
      // 10d: ifnonnull 125
      // 110: iload 5
      // 112: ifeq 143
      // 115: goto 125
      // 118: ldc2_w 2388088399056110757
      // 11b: lload 3
      // 11c: pop2
      // 11d: pop2
      // 11e: checkcast net/minecraft/class_151
      // 121: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 124: athrow
      // 125: aload 6
      // 127: aload 9
      // 129: ldc2_w 2387865726328186051
      // 12c: lload 3
      // 12d: pop2
      // 12e: pop2
      // 12f: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 132: pop
      // 133: goto 143
      // 136: ldc2_w 2388088399056110757
      // 139: lload 3
      // 13a: pop2
      // 13b: pop2
      // 13c: checkcast net/minecraft/class_151
      // 13f: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 142: athrow
      // 143: iinc 8 1
      // 146: iload 8
      // 148: goto 0eb
      // 14b: iload 2
      // 14c: ifeq 189
      // 14f: aload 6
      // 151: ldc2_w 2392097874466358379
      // 154: lload 3
      // 155: pop2
      // 156: pop2
      // 157: invokevirtual java/util/ArrayList.iterator ()Ljava/util/Iterator;
      // 15a: dup
      // 15b: astore 0
      // 15c: ldc2_w 2395198106273033819
      // 15f: lload 3
      // 160: pop2
      // 161: pop2
      // 162: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 167: ifeq 189
      // 16a: aload 0
      // 16b: dup
      // 16c: ldc2_w 2394793411678071122
      // 16f: lload 3
      // 170: pop2
      // 171: pop2
      // 172: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 177: astore 7
      // 179: aload 1
      // 17a: aload 7
      // 17c: ldc2_w 2392033204493287328
      // 17f: lload 3
      // 180: pop2
      // 181: pop2
      // 182: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // 185: pop
      // 186: goto 15c
      // 189: new org/rusherhack/core/setting/ListSetting$ListHolder
      // 18c: dup
      // 18d: aload 1
      // 18e: ldc2_w 2387124344277328380
      // 191: lload 3
      // 192: pop2
      // 193: pop2
      // 194: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 197: checkcast org/rusherhack/core/setting/ListSetting$ListHolder
      // 19a: ldc2_w 2389099873316119513
      // 19d: lload 3
      // 19e: pop2
      // 19f: pop2
      // 1a0: getfield org/rusherhack/core/setting/ListSetting$ListHolder.Գ Ljava/util/concurrent/atomic/AtomicBoolean;
      // 1a3: aload 6
      // 1a5: invokespecial org/rusherhack/core/setting/ListSetting$ListHolder.<init> (Ljava/util/concurrent/atomic/AtomicBoolean;Ljava/util/Collection;)V
      // 1a8: areturn
   }

   public ListSetting(String var1, String var2, T... var3) {
      this(var1, var2, new ArrayList<>(List.of((T[])var3)));
   }

   @Override
   public JsonElement serializeValue() {
      long var1 = c ^ 20588114688956L;
      ListSetting var5 = this;
      JsonObject var6;
      JsonObject var10000 = var6 = new JsonObject();
      short var10001 = 21519;
      long var10002 = 3247513913076426556L ^ var1;
      f<"X">(
         var10000,
         f<"Å">("toggled", 1107199308523530672L, var1),
         f<"Å">(
            f<"X">(f<"Ì">((ListSetting$ListHolder)f<"X">(this, 1107035677135032192L, var1), 1106748929257967013L, var1), 1107129887756721327L, var1),
            1100835155051350426L,
            var1
         ),
         1102697153080836568L,
         var1
      );
      JsonArray var4 = new JsonArray();
      Iterator var8;
      Iterator var10 = var8 = f<"X">(f<"X">(this, 1106650901161993819L, var1), 1099143682500083028L, var1);

      while (f<"X">(var10, 1099243450237222951L, var1)) {
         Object var3 = f<"X">(var8, 1098944347346519854L, var1);
         JsonElement var9;
         JsonElement var11 = var9 = f<"X">(var5, var3, 1100514147222295554L, var1);

         try {
            if (var11 == null) {
               var10 = var8;
               continue;
            }
         } catch (class_151 var7) {
            throw f<"Å">(var7, 1105649495812582105L, var1);
         }

         f<"X">(var4, var9, 1106890955157777950L, var1);
         var10 = var8;
      }

      short var12 = 12184;
      long var10003 = 6583623994106993833L ^ var1;
      f<"X">(var6, f<"Å">("#&<;", 1105719314933878870L, var1), var4, 1106507587262645056L, var1);
      return var6;
   }

   public String[] getElementAttributes(T var1) {
      long var2 = c ^ 66578741265185L;
      Object var5 = var1;

      try {
         if (var5 == null) {
            int var11 = 4 ^ 5;
            String[] var8 = new String[4 ^ 5];
            int var12 = 1;
            var12 = 5 >> 3;
            boolean var14 = true;
            short var10003 = 5866;
            long var15 = 4103439172970896716L ^ var2;
            long var16 = 4017388798200533293L;
            var8[var12] = "Name";
            return var8;
         }
      } catch (class_151 var4) {
         long var10001 = 4018653907277681220L;
         throw a(var4);
      }

      int var10002 = 1;
      String[] var7 = new String[1];
      var10002 = (boolean)1;
      var10002 = 2 & 5;
      boolean var10004 = true;
      long var10005 = 4024554958435429706L;
      var7[var10002] = this.getElementDisplayName((T)var1);
      return var7;
   }

   public boolean remove(T param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 03: ldc2_w 85489223464514
      // 06: lxor
      // 07: lstore 2
      // 08: ldc2_w -4420574598573078700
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
      // 18: ldc2_w -4420913773436949595
      // 1b: lload 2
      // 1c: pop2
      // 1d: pop2
      // 1e: invokevirtual org/rusherhack/core/setting/ListSetting.getList ()Ljava/util/Collection;
      // 21: aload 0
      // 22: ldc2_w -4421323034801717682
      // 25: lload 2
      // 26: pop2
      // 27: pop2
      // 28: invokeinterface java/util/Collection.remove (Ljava/lang/Object;)Z 2
      // 2d: dup
      // 2e: istore 0
      // 2f: iload 4
      // 31: ifne ac
      // 34: ifeq ab
      // 37: goto 47
      // 3a: ldc2_w -4420756774350002393
      // 3d: lload 2
      // 3e: pop2
      // 3f: pop2
      // 40: checkcast net/minecraft/class_151
      // 43: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 46: athrow
      // 47: aload 1
      // 48: ldc2_w -4422367119285553864
      // 4b: lload 2
      // 4c: pop2
      // 4d: pop2
      // 4e: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 51: iload 4
      // 53: ifne 93
      // 56: goto 66
      // 59: ldc2_w -4420756774350002393
      // 5c: lload 2
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: ifnull ab
      // 69: goto 79
      // 6c: ldc2_w -4420756774350002393
      // 6f: lload 2
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: aload 1
      // 7a: ldc2_w -4422367119285553864
      // 7d: lload 2
      // 7e: pop2
      // 7f: pop2
      // 80: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 83: goto 93
      // 86: ldc2_w -4420756774350002393
      // 89: lload 2
      // 8a: pop2
      // 8b: pop2
      // 8c: checkcast net/minecraft/class_151
      // 8f: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 92: athrow
      // 93: aload 1
      // 94: ldc2_w -4421791099138768258
      // 97: lload 2
      // 98: pop2
      // 99: pop2
      // 9a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 9d: checkcast org/rusherhack/core/setting/ListSetting$ListHolder
      // a0: ldc2_w -4413665518722014658
      // a3: lload 2
      // a4: pop2
      // a5: pop2
      // a6: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // ab: iload 0
      // ac: ireturn
   }

   public ListSetting<T> onChange(Consumer<ListSetting$ListHolder<T>> var1) {
      return (ListSetting<T>)super.onChange(var1);
   }

   public ListSetting(String var1, String var2, boolean var3, T... var4) {
      this(var1, var2, var3, new ArrayList<>(List.of((T[])var4)));
   }

   public AbstractCommand createListCommand(AbstractCommand var1) {
      long var2 = c ^ 110476557964267L;
      short var10004 = 20805;
      long var10005 = 6962080966915017255L ^ var2;
      var10005 = 7425020870577816039L;
      String var6 = "list";
      short var8 = 20282;
      long var10006 = 2105961231318275155L ^ var2;
      var10006 = 7426219285146597377L;
      return new ListSetting$5(this, var1, var6, "Lists the elements of the list");
   }

   public void clear() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 03: ldc2_w 101715675448813
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 3533609992077718779
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.ʴ ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: dup
      // 14: ldc2_w 3533868968728549386
      // 17: lload 1
      // 18: pop2
      // 19: pop2
      // 1a: invokevirtual org/rusherhack/core/setting/ListSetting.getList ()Ljava/util/Collection;
      // 1d: ldc2_w 3535917775050746377
      // 20: lload 1
      // 21: pop2
      // 22: pop2
      // 23: invokeinterface java/util/Collection.clear ()V 1
      // 28: ldc2_w 3535195738032178839
      // 2b: lload 1
      // 2c: pop2
      // 2d: pop2
      // 2e: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 31: iload 3
      // 32: ifne 62
      // 35: ifnull 7a
      // 38: goto 48
      // 3b: ldc2_w 3533426167166571656
      // 3e: lload 1
      // 3f: pop2
      // 40: pop2
      // 41: checkcast net/minecraft/class_151
      // 44: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 47: athrow
      // 48: aload 0
      // 49: ldc2_w 3535195738032178839
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: getfield org/rusherhack/core/setting/Setting.consumer Ljava/util/function/Consumer;
      // 52: goto 62
      // 55: ldc2_w 3533426167166571656
      // 58: lload 1
      // 59: pop2
      // 5a: pop2
      // 5b: checkcast net/minecraft/class_151
      // 5e: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 61: athrow
      // 62: aload 0
      // 63: ldc2_w 3534680493014806993
      // 66: lload 1
      // 67: pop2
      // 68: pop2
      // 69: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 6c: checkcast org/rusherhack/core/setting/ListSetting$ListHolder
      // 6f: ldc2_w 3535488273664233873
      // 72: lload 1
      // 73: pop2
      // 74: pop2
      // 75: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 7a: return
   }

   public String getDisplayString() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 03: ldc2_w 110337588754706
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w 5617923101073098756
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.ʴ ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: iload 3
      // 14: ifne 66
      // 17: ldc2_w 5615297022014181735
      // 1a: lload 1
      // 1b: pop2
      // 1c: pop2
      // 1d: getfield org/rusherhack/core/setting/Setting.attachedFeature Lorg/rusherhack/core/feature/IFeature;
      // 20: ifnull 65
      // 23: goto 33
      // 26: ldc2_w 5617810332705941623
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w 5615297022014181735
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: getfield org/rusherhack/core/setting/Setting.attachedFeature Lorg/rusherhack/core/feature/IFeature;
      // 3d: ldc2_w 5616830366011716388
      // 40: lload 1
      // 41: pop2
      // 42: pop2
      // 43: invokeinterface org/rusherhack/core/interfaces/INamed.getDisplayName ()Ljava/lang/String; 1
      // 48: aload 0
      // 49: ldc2_w 5611672917978487050
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: invokevirtual org/rusherhack/core/setting/Setting.getDisplayName ()Ljava/lang/String;
      // 52: invokedynamic makeConcatWithConstants (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001 \u0001" ]
      // 57: areturn
      // 58: ldc2_w 5617810332705941623
      // 5b: lload 1
      // 5c: pop2
      // 5d: pop2
      // 5e: checkcast net/minecraft/class_151
      // 61: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 64: athrow
      // 65: aload 0
      // 66: ldc2_w 5611672917978487050
      // 69: lload 1
      // 6a: pop2
      // 6b: pop2
      // 6c: invokevirtual org/rusherhack/core/setting/Setting.getDisplayName ()Ljava/lang/String;
      // 6f: areturn
   }

   @Override
   public boolean deserializeValue(JsonElement param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 003: ldc2_w 54943218734531
      // 006: lxor
      // 007: lstore 2
      // 008: ldc2_w 2391643741743184154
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
      // 018: instanceof com/google/gson/JsonPrimitive
      // 01b: iload 4
      // 01d: ifeq 099
      // 020: ifeq 085
      // 023: goto 033
      // 026: ldc2_w 2388927718104597670
      // 029: lload 2
      // 02a: pop2
      // 02b: pop2
      // 02c: checkcast net/minecraft/class_151
      // 02f: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 032: athrow
      // 033: aload 0
      // 034: checkcast com/google/gson/JsonPrimitive
      // 037: dup
      // 038: astore 5
      // 03a: ldc2_w 2387056176972403194
      // 03d: lload 2
      // 03e: pop2
      // 03f: pop2
      // 040: invokevirtual com/google/gson/JsonPrimitive.isBoolean ()Z
      // 043: iload 4
      // 045: ifeq 099
      // 048: ifeq 085
      // 04b: goto 05b
      // 04e: ldc2_w 2388927718104597670
      // 051: lload 2
      // 052: pop2
      // 053: pop2
      // 054: checkcast net/minecraft/class_151
      // 057: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 05a: athrow
      // 05b: aload 1
      // 05c: aload 5
      // 05e: ldc2_w 2391548572815402316
      // 061: lload 2
      // 062: pop2
      // 063: pop2
      // 064: invokevirtual com/google/gson/JsonPrimitive.getAsBoolean ()Z
      // 067: ldc2_w 2394618493128043795
      // 06a: lload 2
      // 06b: pop2
      // 06c: pop2
      // 06d: invokevirtual org/rusherhack/core/setting/ListSetting.setToggled (Z)V
      // 070: iload 4
      // 072: ifne 211
      // 075: goto 085
      // 078: ldc2_w 2388927718104597670
      // 07b: lload 2
      // 07c: pop2
      // 07d: pop2
      // 07e: checkcast net/minecraft/class_151
      // 081: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 084: athrow
      // 085: aload 0
      // 086: instanceof com/google/gson/JsonObject
      // 089: goto 099
      // 08c: ldc2_w 2388927718104597670
      // 08f: lload 2
      // 090: pop2
      // 091: pop2
      // 092: checkcast net/minecraft/class_151
      // 095: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 098: athrow
      // 099: iload 4
      // 09b: ifeq 210
      // 09e: ifeq 20c
      // 0a1: goto 0b1
      // 0a4: ldc2_w 2388927718104597670
      // 0a7: lload 2
      // 0a8: pop2
      // 0a9: pop2
      // 0aa: checkcast net/minecraft/class_151
      // 0ad: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0b0: athrow
      // 0b1: aload 0
      // 0b2: checkcast com/google/gson/JsonObject
      // 0b5: dup
      // 0b6: astore 0
      // 0b7: sipush 1414
      // 0ba: ldc2_w 4201937317774481601
      // 0bd: lload 2
      // 0be: lxor
      // 0bf: pop2
      // 0c0: pop
      // 0c1: ldc_w "toggled"
      // 0c4: ldc2_w 2387660582838880207
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: checkcast java/lang/String
      // 0cd: ldc2_w 2392419923044111276
      // 0d0: lload 2
      // 0d1: pop2
      // 0d2: pop2
      // 0d3: checkcast java/lang/String
      // 0d6: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0d9: iload 4
      // 0db: ifeq 15c
      // 0de: ifeq 139
      // 0e1: goto 0f1
      // 0e4: ldc2_w 2388927718104597670
      // 0e7: lload 2
      // 0e8: pop2
      // 0e9: pop2
      // 0ea: checkcast net/minecraft/class_151
      // 0ed: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0f0: athrow
      // 0f1: aload 1
      // 0f2: aload 0
      // 0f3: sipush 3879
      // 0f6: ldc2_w 4505933797451584106
      // 0f9: lload 2
      // 0fa: lxor
      // 0fb: pop2
      // 0fc: pop
      // 0fd: ldc_w "; ((#*+"
      // 100: ldc2_w 2388999735980998185
      // 103: lload 2
      // 104: pop2
      // 105: pop2
      // 106: checkcast java/lang/String
      // 109: ldc2_w 2391574382333368318
      // 10c: lload 2
      // 10d: pop2
      // 10e: pop2
      // 10f: checkcast java/lang/String
      // 112: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 115: ldc2_w 2392476001241402438
      // 118: lload 2
      // 119: pop2
      // 11a: pop2
      // 11b: invokevirtual com/google/gson/JsonElement.getAsBoolean ()Z
      // 11e: dup
      // 11f: pop
      // 120: ldc2_w 2394618493128043795
      // 123: lload 2
      // 124: pop2
      // 125: pop2
      // 126: invokevirtual org/rusherhack/core/setting/ListSetting.setToggled (Z)V
      // 129: goto 139
      // 12c: ldc2_w 2388927718104597670
      // 12f: lload 2
      // 130: pop2
      // 131: pop2
      // 132: checkcast net/minecraft/class_151
      // 135: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 138: athrow
      // 139: aload 0
      // 13a: sipush 7525
      // 13d: ldc2_w 6509063850581409836
      // 140: lload 2
      // 141: lxor
      // 142: pop2
      // 143: pop
      // 144: ldc_w "list"
      // 147: ldc2_w 2387660582838880207
      // 14a: lload 2
      // 14b: pop2
      // 14c: pop2
      // 14d: checkcast java/lang/String
      // 150: ldc2_w 2392419923044111276
      // 153: lload 2
      // 154: pop2
      // 155: pop2
      // 156: checkcast java/lang/String
      // 159: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 15c: iload 4
      // 15e: ifeq 215
      // 161: ifeq 211
      // 164: goto 174
      // 167: ldc2_w 2388927718104597670
      // 16a: lload 2
      // 16b: pop2
      // 16c: pop2
      // 16d: checkcast net/minecraft/class_151
      // 170: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 173: athrow
      // 174: aload 0
      // 175: sipush 27378
      // 178: ldc2_w 4752294721027192765
      // 17b: lload 2
      // 17c: lxor
      // 17d: pop2
      // 17e: pop
      // 17f: ldc_w "#&<;"
      // 182: aload 1
      // 183: ldc2_w 2392340228242430958
      // 186: lload 2
      // 187: pop2
      // 188: pop2
      // 189: invokevirtual org/rusherhack/core/setting/ListSetting.clear ()V
      // 18c: ldc2_w 2388999735980998185
      // 18f: lload 2
      // 190: pop2
      // 191: pop2
      // 192: checkcast java/lang/String
      // 195: invokestatic org/rusherhack/core/command/argument/StringCapture.$ (Ljava/lang/String;)Ljava/lang/String;
      // 198: ldc2_w 2393869653083988393
      // 19b: lload 2
      // 19c: pop2
      // 19d: pop2
      // 19e: checkcast java/lang/String
      // 1a1: invokevirtual com/google/gson/JsonObject.getAsJsonArray (Ljava/lang/String;)Lcom/google/gson/JsonArray;
      // 1a4: dup
      // 1a5: pop
      // 1a6: ldc2_w 2395737620495375460
      // 1a9: lload 2
      // 1aa: pop2
      // 1ab: pop2
      // 1ac: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 1af: dup
      // 1b0: astore 0
      // 1b1: ldc2_w 2395474483899706968
      // 1b4: lload 2
      // 1b5: pop2
      // 1b6: pop2
      // 1b7: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1bc: ifeq 211
      // 1bf: aload 0
      // 1c0: ldc2_w 2395667947856685393
      // 1c3: lload 2
      // 1c4: pop2
      // 1c5: pop2
      // 1c6: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 1cb: checkcast com/google/gson/JsonElement
      // 1ce: astore 5
      // 1d0: aload 1
      // 1d1: aload 5
      // 1d3: iload 4
      // 1d5: ifeq 1fe
      // 1d8: ldc2_w 2393798628357123838
      // 1db: lload 2
      // 1dc: pop2
      // 1dd: pop2
      // 1de: checkcast com/google/gson/JsonElement
      // 1e1: invokevirtual org/rusherhack/core/setting/ListSetting.deserializeElement (Lcom/google/gson/JsonElement;)Ljava/lang/Object;
      // 1e4: dup
      // 1e5: astore 5
      // 1e7: ifnonnull 1fb
      // 1ea: aload 0
      // 1eb: goto 1b1
      // 1ee: ldc2_w 2388927718104597670
      // 1f1: lload 2
      // 1f2: pop2
      // 1f3: pop2
      // 1f4: checkcast net/minecraft/class_151
      // 1f7: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 1fa: athrow
      // 1fb: aload 1
      // 1fc: aload 5
      // 1fe: ldc2_w 2391738109937057699
      // 201: lload 2
      // 202: pop2
      // 203: pop2
      // 204: invokevirtual org/rusherhack/core/setting/ListSetting.add (Ljava/lang/Object;)Z
      // 207: pop
      // 208: aload 0
      // 209: goto 1b1
      // 20c: bipush 0
      // 20d: bipush 1
      // 20e: dup
      // 20f: pop2
      // 210: ireturn
      // 211: bipush 1
      // 212: dup
      // 213: dup
      // 214: pop2
      // 215: ireturn
   }

   public ListSetting<T> setHidden(boolean var1) {
      return (ListSetting<T>)super.setHidden(var1);
   }

   public ListSetting<T> onChange(Runnable var1) {
      return (ListSetting<T>)super.onChange(var1);
   }

   public AbstractCommand createAddCommand(AbstractCommand var1) {
      long var2 = c ^ 120569844760583L;
      short var10004 = 15018;
      long var10005 = 6339236028246782510L ^ var2;
      var10005 = -5412426483561157651L;
      String var6 = ".++";
      short var8 = 12162;
      long var10006 = 6326138780355520270L ^ var2;
      var10006 = -5411372960846065141L;
      return new ListSetting$3(this, var1, var6, "Adds to the list");
   }

   @Override
   public String getDisplayValue() {
      long var1 = c ^ 55292067473417L;
      long var10001 = 6695124099705347125L;
      ListSetting$ListHolder var10000 = (ListSetting$ListHolder)this.getValue();
      var10001 = 6696525789036174864L;
      var10001 = 6698999839422626064L;
      return var10000.Գ.toString();
   }

   @Override
   public void reset(boolean param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 003: ldc2_w 62838858325027
      // 006: lxor
      // 007: lstore 2
      // 008: aload 0
      // 009: iload 1
      // 00a: istore 0
      // 00b: astore 1
      // 00c: ldc2_w 2941091974624473338
      // 00f: lload 2
      // 010: pop2
      // 011: pop2
      // 012: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 015: aload 1
      // 016: dup
      // 017: ldc2_w 2936943621545663089
      // 01a: lload 2
      // 01b: pop2
      // 01c: pop2
      // 01d: invokevirtual org/rusherhack/core/setting/Setting.getDefaultValue ()Ljava/lang/Object;
      // 020: checkcast org/rusherhack/core/setting/ListSetting$ListHolder
      // 023: ldc2_w 2937716771557222970
      // 026: lload 2
      // 027: pop2
      // 028: pop2
      // 029: getfield org/rusherhack/core/setting/ListSetting$ListHolder.Գ Ljava/util/concurrent/atomic/AtomicBoolean;
      // 02c: ldc2_w 2937045538230647600
      // 02f: lload 2
      // 030: pop2
      // 031: pop2
      // 032: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 035: ldc2_w 2944065578998392051
      // 038: lload 2
      // 039: pop2
      // 03a: pop2
      // 03b: invokevirtual org/rusherhack/core/setting/ListSetting.setToggled (Z)V
      // 03e: istore 4
      // 040: aload 1
      // 041: dup
      // 042: ldc2_w 2937673787781890500
      // 045: lload 2
      // 046: pop2
      // 047: pop2
      // 048: invokevirtual org/rusherhack/core/setting/ListSetting.getList ()Ljava/util/Collection;
      // 04b: ldc2_w 2944368852978611143
      // 04e: lload 2
      // 04f: pop2
      // 050: pop2
      // 051: invokeinterface java/util/Collection.clear ()V 1
      // 056: iload 4
      // 058: ifeq 0ae
      // 05b: ldc2_w 2937673787781890500
      // 05e: lload 2
      // 05f: pop2
      // 060: pop2
      // 061: invokevirtual org/rusherhack/core/setting/ListSetting.getList ()Ljava/util/Collection;
      // 064: aload 1
      // 065: ldc2_w 2936943621545663089
      // 068: lload 2
      // 069: pop2
      // 06a: pop2
      // 06b: invokevirtual org/rusherhack/core/setting/Setting.getDefaultValue ()Ljava/lang/Object;
      // 06e: checkcast org/rusherhack/core/setting/ListSetting$ListHolder
      // 071: ldc2_w 2938150649925583841
      // 074: lload 2
      // 075: pop2
      // 076: pop2
      // 077: invokevirtual org/rusherhack/core/setting/ListSetting$ListHolder.list ()Ljava/util/Collection;
      // 07a: ldc2_w 2937874792616815732
      // 07d: lload 2
      // 07e: pop2
      // 07f: pop2
      // 080: checkcast java/util/Collection
      // 083: invokeinterface java/util/Collection.addAll (Ljava/util/Collection;)Z 2
      // 088: pop
      // 089: iload 0
      // 08a: ifeq 101
      // 08d: goto 09d
      // 090: ldc2_w 2938358807898131782
      // 093: lload 2
      // 094: pop2
      // 095: pop2
      // 096: checkcast net/minecraft/class_151
      // 099: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 09c: athrow
      // 09d: aload 1
      // 09e: goto 0ae
      // 0a1: ldc2_w 2938358807898131782
      // 0a4: lload 2
      // 0a5: pop2
      // 0a6: pop2
      // 0a7: checkcast net/minecraft/class_151
      // 0aa: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 0ad: athrow
      // 0ae: ldc2_w 2941458470806127903
      // 0b1: lload 2
      // 0b2: pop2
      // 0b3: pop2
      // 0b4: getfield org/rusherhack/core/setting/Setting.subSettings Ljava/util/List;
      // 0b7: ldc2_w 2937565007247747461
      // 0ba: lload 2
      // 0bb: pop2
      // 0bc: pop2
      // 0bd: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 0c2: dup
      // 0c3: astore 0
      // 0c4: ldc2_w 2944905037098756024
      // 0c7: lload 2
      // 0c8: pop2
      // 0c9: pop2
      // 0ca: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 0cf: ifeq 101
      // 0d2: aload 0
      // 0d3: ldc2_w 2945098592845848753
      // 0d6: lload 2
      // 0d7: pop2
      // 0d8: pop2
      // 0d9: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0de: checkcast org/rusherhack/core/setting/Setting
      // 0e1: bipush 4
      // 0e2: bipush 5
      // 0e3: ixor
      // 0e4: dup
      // 0e5: dup
      // 0e6: pop2
      // 0e7: ldc2_w 2943447121323248372
      // 0ea: lload 2
      // 0eb: pop2
      // 0ec: pop2
      // 0ed: invokevirtual org/rusherhack/core/setting/Setting.reset (Z)V
      // 0f0: aload 0
      // 0f1: goto 0c4
      // 0f4: ldc2_w 2938358807898131782
      // 0f7: lload 2
      // 0f8: pop2
      // 0f9: pop2
      // 0fa: checkcast net/minecraft/class_151
      // 0fd: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 100: athrow
      // 101: return
   }

   public Collection<T> getPossibleElements() {
      return null;
   }

   public abstract String getElementDisplayName(T var1);

   public ListSetting(String var1, String var2, Collection<T> var3) {
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      this(var1, var2, (boolean)var10003, var3);
   }

   public void setToggled(boolean var1) {
      long var2 = c ^ 135415214855946L;
      long var10001 = 7199728050036351798L;
      ListSetting$ListHolder var6 = (ListSetting$ListHolder)this.getValue();
      var10001 = 7200587132710379795L;
      long var10002 = 7199274439381473083L;
      var6.Գ.set(var1);
   }

   public boolean isToggleable() {
      long var1 = c ^ 43487909953693L;
      long var10001 = -836904006195852332L;
      return this.ƶ;
   }

   public abstract T parseElement(String var1);

   @Override
   public Iterator<T> iterator() {
      long var1 = c ^ 103438997621700L;
      long var10001 = -4673661589829265885L;
      Collection var10000 = this.getList();
      var10001 = -4667772169382621908L;
      return var10000.iterator();
   }

   public boolean isToggled() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic org/rusherhack/core/setting/ListSetting.c J
      // 03: ldc2_w 81461780541632
      // 06: lxor
      // 07: lstore 1
      // 08: ldc2_w -4308915006929920999
      // 0b: lload 1
      // 0c: pop2
      // 0d: pop2
      // 0e: invokestatic org/rusherhack/core/setting/BooleanSetting.i ()Z
      // 11: istore 3
      // 12: aload 0
      // 13: ldc2_w -4305487809490617463
      // 16: lload 1
      // 17: pop2
      // 18: pop2
      // 19: getfield org/rusherhack/core/setting/ListSetting.ƶ Z
      // 1c: iload 3
      // 1d: ifeq 8d
      // 20: ifeq 79
      // 23: goto 33
      // 26: ldc2_w -4313226934914817627
      // 29: lload 1
      // 2a: pop2
      // 2b: pop2
      // 2c: checkcast net/minecraft/class_151
      // 2f: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 32: athrow
      // 33: aload 0
      // 34: ldc2_w -4314268423653718788
      // 37: lload 1
      // 38: pop2
      // 39: pop2
      // 3a: invokevirtual org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 3d: checkcast org/rusherhack/core/setting/ListSetting$ListHolder
      // 40: ldc2_w -4312285811949582631
      // 43: lload 1
      // 44: pop2
      // 45: pop2
      // 46: getfield org/rusherhack/core/setting/ListSetting$ListHolder.Գ Ljava/util/concurrent/atomic/AtomicBoolean;
      // 49: ldc2_w -4314157711973689389
      // 4c: lload 1
      // 4d: pop2
      // 4e: pop2
      // 4f: invokevirtual java/util/concurrent/atomic/AtomicBoolean.get ()Z
      // 52: iload 3
      // 53: ifeq 92
      // 56: goto 66
      // 59: ldc2_w -4313226934914817627
      // 5c: lload 1
      // 5d: pop2
      // 5e: pop2
      // 5f: checkcast net/minecraft/class_151
      // 62: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 65: athrow
      // 66: ifeq 8e
      // 69: goto 79
      // 6c: ldc2_w -4313226934914817627
      // 6f: lload 1
      // 70: pop2
      // 71: pop2
      // 72: checkcast net/minecraft/class_151
      // 75: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 78: athrow
      // 79: bipush 1
      // 7a: dup
      // 7b: dup
      // 7c: pop2
      // 7d: goto 8d
      // 80: ldc2_w -4313226934914817627
      // 83: lload 1
      // 84: pop2
      // 85: pop2
      // 86: checkcast net/minecraft/class_151
      // 89: invokestatic org/rusherhack/core/setting/ListSetting.a (Lnet/minecraft/class_151;)Lnet/minecraft/class_151;
      // 8c: athrow
      // 8d: ireturn
      // 8e: bipush 0
      // 8f: bipush 1
      // 90: dup
      // 91: pop2
      // 92: ireturn
   }

   public ListSetting<T> setVisibility(BooleanSupplier var1) {
      return (ListSetting<T>)super.setVisibility(var1);
   }

   public abstract T deserializeElement(JsonElement var1);

   public static void Õ(String[] var0) {
      է = var0;
   }

   public static String[] Ƅ() {
      return է;
   }

   static {
      long var9 = c ^ 129030437946332L;
      a();
      f<"Å">(null, 8584453237158596895L, var9);
      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for (int var1 = 1; var1 < 8; var1++) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[18];
      int var5 = 0;
      String var4 = "p\u007féZ+ã\u000bà\u0019\u0007\u0086D\u0011\u001aò\u0088\u0010âã\u0011s!:\u0097Y¦ Í\u009e,\u008b¿Î(Ös\u0089\u0096Î\u0098øÚã\u0089áRÒGL&'ì\u0096þ\u0097÷\t'¿ô\fk)èa£Ôo\u009bC\u0080Xõ÷\u0010n)9\u009e\u0013\u0095«\u0014x¦ãää¦S\u0086\u0010P\u0018Ë\u0011Î¼Ã¾AA¥ro¶$\u0096\u0010kEiHÁÊÍ|\u009f\u009båf\\Î\u007f¤\u0010KÏ\u008f@kWx\u0097\u009f\u0088àÄ»T7Ä\u0010\u0012\u0096yGö!ù\u009b·\u000e\u001ed»±Fx\u0010\u0014\u007f\fð\u0011ø~W8\u0085ÂQîâÈ\u008d\u0010Çyóñ\u0087\u008bòY\u0085Ö\u0000\u000e\u0083\tð\u0003\u0010\u009eå\u009f\u0094wðíêá\u001fwK\u0010?¶Í8òrØ\u009c\u009bØÞ¼«3\u008fëP§îÀ\u00ad\u0083IÄ½-Öñ()D$\u008b\u001aY\u009ep~\u007f\u008f\u0013rn\u008d!\u0093\u0014¸Vs\u001eV-\u0015U\u0093Õ±èó(ÍN\u0084iû.Ú\u0096r`¸¬v\"eQ\u0096\u0011Ò\u009fÓ\u008a¥TÃ§£oÐu|\u001eÆ@\u0091çAù\u0001t\u0010_¶a\u0084\b\u009dT+çÎËUt¸.\u009a\u0010\u0000Ë\r°\u0091£³+úËåRä\u0085\u001e\u000f\u0018ø¥\t4\u0002>ÆÁäÙ£4J~\u0012\bÒÛø->\u0016\u0006½";
      int var6 = "p\u007féZ+ã\u000bà\u0019\u0007\u0086D\u0011\u001aò\u0088\u0010âã\u0011s!:\u0097Y¦ Í\u009e,\u008b¿Î(Ös\u0089\u0096Î\u0098øÚã\u0089áRÒGL&'ì\u0096þ\u0097÷\t'¿ô\fk)èa£Ôo\u009bC\u0080Xõ÷\u0010n)9\u009e\u0013\u0095«\u0014x¦ãää¦S\u0086\u0010P\u0018Ë\u0011Î¼Ã¾AA¥ro¶$\u0096\u0010kEiHÁÊÍ|\u009f\u009båf\\Î\u007f¤\u0010KÏ\u008f@kWx\u0097\u009f\u0088àÄ»T7Ä\u0010\u0012\u0096yGö!ù\u009b·\u000e\u001ed»±Fx\u0010\u0014\u007f\fð\u0011ø~W8\u0085ÂQîâÈ\u008d\u0010Çyóñ\u0087\u008bòY\u0085Ö\u0000\u000e\u0083\tð\u0003\u0010\u009eå\u009f\u0094wðíêá\u001fwK\u0010?¶Í8òrØ\u009c\u009bØÞ¼«3\u008fëP§îÀ\u00ad\u0083IÄ½-Öñ()D$\u008b\u001aY\u009ep~\u007f\u008f\u0013rn\u008d!\u0093\u0014¸Vs\u001eV-\u0015U\u0093Õ±èó(ÍN\u0084iû.Ú\u0096r`¸¬v\"eQ\u0096\u0011Ò\u009fÓ\u008a¥TÃ§£oÐu|\u001eÆ@\u0091çAù\u0001t\u0010_¶a\u0084\b\u009dT+çÎËUt¸.\u009a\u0010\u0000Ë\r°\u0091£³+úËåRä\u0085\u001e\u000f\u0018ø¥\t4\u0002>ÆÁäÙ£4J~\u0012\bÒÛø->\u0016\u0006½"
         .length();
      char var3 = 16;
      int var12 = -1;

      label27:
      while (true) {
         String var13 = var4.substring(++var12, var12 + var3);
         byte var10001 = -1;

         while (true) {
            byte[] var8 = var0.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var19;
                  if ((var12 += var3) >= var6) {
                     h = var7;
                     i = new String[18];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var19;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "\u000f\u0010dWð\u0094\u008a}é¾¢4^\u009b\u0098\u009f\u0010>1þC\u0085\u0012r{\n,4\u000bY]u¬";
                  var6 = "\u000f\u0010dWð\u0094\u008a}é¾¢4^\u009b\u0098\u009f\u0010>1þC\u0085\u0012r{\n,4\u000bY]u¬".length();
                  var3 = 16;
                  var12 = -1;
            }

            var13 = var4.substring(++var12, var12 + var3);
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31843;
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
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting", var10);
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
         throw new RuntimeException("org/rusherhack/core/setting/ListSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int a(long var0, long var2) {
      var0 ^= var2 << 48 | var2;
      int var4 = (int)(var0 >>> 46);
      if (u[var4] != null) {
         return var4;
      } else {
         Object var5 = t[var4];
         if (!(var5 instanceof String)) {
            return var4;
         } else {
            byte var6 = 0;

            var6 = switch ((int)(var0 >>> 42 & 63L)) {
               case 0 -> 29;
               case 1 -> 32;
               case 2 -> 11;
               case 3 -> 27;
               case 4 -> 21;
               case 5 -> 45;
               case 6 -> 0;
               case 7 -> 41;
               case 8 -> 37;
               case 9 -> 59;
               case 10 -> 6;
               case 11 -> 8;
               case 12 -> 19;
               case 13 -> 17;
               case 14 -> 20;
               case 15 -> 57;
               case 16 -> 46;
               case 17 -> 30;
               case 18 -> 35;
               case 19 -> 58;
               case 20 -> 3;
               case 21 -> 50;
               case 22 -> 36;
               case 23 -> 48;
               case 24 -> 26;
               case 25 -> 53;
               case 26 -> 7;
               case 27 -> 18;
               case 28 -> 15;
               case 29 -> 62;
               case 30 -> 9;
               case 31 -> 60;
               case 32 -> 39;
               case 33 -> 61;
               case 34 -> 16;
               case 35 -> 49;
               case 36 -> 24;
               case 37 -> 43;
               case 38 -> 52;
               case 39 -> 33;
               case 40 -> 40;
               case 41 -> 34;
               case 42 -> 23;
               case 43 -> 63;
               case 44 -> 44;
               case 45 -> 1;
               case 46 -> 51;
               case 47 -> 28;
               case 48 -> 12;
               case 49 -> 2;
               case 50 -> 31;
               case 51 -> 38;
               case 52 -> 55;
               case 53 -> 14;
               case 54 -> 5;
               case 55 -> 42;
               case 56 -> 10;
               case 57 -> 4;
               case 58 -> 13;
               case 59 -> 47;
               case 60 -> 25;
               case 61 -> 22;
               case 62 -> 56;
               default -> 54;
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

            u[var4] = new String(var13);
            return var4;
         }
      }
   }

   private static void a() {
      t[0] = "\r~?{\u001bp\u0013v%4Vj\t|<hG`\tkg{Aj\nv*4tq\br ywj\bs,{[";
      t[1] = "yo&\u0016l\\r`7Y\u0011Dag>\u0010";
      t[2] = "FL\u0014\u000e2,ZV\u0016R(8JU]C/+L\u0010\u0000E4-@P\u0014\u000e\u0013<]J\u001aN'";
      t[3] = "^YNO*CUV_\u0000KM^][Z";
      t[4] = "M a\f=fQ:cP'rA9(A aG|uG;gK<a\f\u0003zQ&UG;gK<a\u0006\u0003zQ&NM#wG ";
      t[5] = "WE-]goK_/\u0001}{[\\d\u0010zh]\u00199\u0016anQY-]YsKC\u0019\u0016anQY-";
      t[6] = "\u0011&b4+zd\u0006i;:5\u0019\u001ez<3|q";
      t[7] = void.class;
      u[7] = "java/lang/Void";
      t[8] = boolean.class;
      u[8] = "java/lang/Boolean";
      t[9] = "<67\u0007@v ,5[Zb0/~J]q6j3F_n2*4\u0007sa 0\"HQw\u0010+=DSm7";
      t[10] = "-5\u0012\u001ap%1/\u0010Fj1!,[Wm\"'i\u0006Qv$+)\u0012\u001a@?-+\u0010Ul\u0003'3\u0001]l7";
      t[11] = "f=4\fX\u0003f=#PT\f|v#NT\u0019{\u0007q\u0017\u0004";
      t[12] = "z\u001eX$0\u001dv\u0016Yoy\u0015j\u001e[$\u001d\u0001v\u001ftx%\u0013`";
      t[13] = "aTb\u0000a\"m\\cK(*qTa\u0000L>mUJBc gU{";
      t[14] = "W>jf\u0019\u0017\\1{)u\u0014R3yfY";
      t[15] = "\rQ\u0010N\u001fr\u0011K\u0012\u0012\u0005f\u0001HY\u0003\u0001n\u0007M\u0003N\fw\u000b\r\u0002\tCp\u000bM\u0013\u000f\u001a)5J\u0019\u0004\u0002p4J\u0012\u0017%f\fG\u001b\u0005\u001fE\u0003P\u0012";
      t[16] = "KFI/'\u0013UNS`@\u0012DU^:f\u0014";
      t[17] = "Z%\u001c&T=V-\u001dm\u001d5J%\u001f&y!V$>jY7Z>";
      t[18] = "\u000f9m\u001f+K\u00111wPFQ\t4~\u001dqW\n6";
      t[19] = "yGO\u00050se]MY*gu^\u0006H-ts\u001bKD/kw[L\u0005#tq@EN,r8f\\Y+hqvI[6sdP";
      t[20] = "sQ\u0005\u0016\u0002/mY\u001fYJ/wS\u0007\u001eC47s\u001c\u0019_/tU\u0001";
      t[21] = "K\u000f\u001f7\u0002ZU\u0007\u0005xm]S\u000f\u0010%";
      t[22] = "5\"$|?t@\u0002/s.;!\f$x*aU";
      t[23] = "a=k\br,\u007f5qG\u00100x(";
      t[24] = "! ?\u0006KVT\u00004\tZ\u0019)\u0018'\u000eSPA";
      t[25] = "9eT}\u0018D5mU6QL)eW}5X5di!\u0016F3~P%\u001a";
      t[26] = "{x\u0019\u0002vggb\u001b^lswaPOk`q$\u0017Bpwfl\u001fOaa:C0Miwp";
      t[27] = "I8F&?5U\"Dz%!E!\u000fk\"2CdGm,4S8D&\u0004\u0006C+U}?%";
      t[28] = "8}6@x\u007fM]=Oi00E.H`yX";
      t[29] = "W|\u0018A8\u000fIt\u0002\u000eW\bO|\u0017l\u007f\tI";
      t[30] = int.class;
      u[30] = "java/lang/Integer";
      t[31] = "5\u0003/\u0001\f@+\u000b5ND@1\u0001-\tM[q 6\u000fNP>\f\n\u0015RE3\u000b<\u0012";
      t[32] = "\"#\u000eEZ\\),\u001f\n&E&,\u0019F\u0018U";
      t[33] = "\bV6B!c]\u0001o\u001bQ{IXk\u0007Q9[\u00003\u000b2l\fYj{3~XZa\u0014>rC\f\n";
      t[34] = "\u0017\u001c\u001d0_\u0011\u001b\u0018DJFB\n}\u001d/\u0001V\u0015\u0014\\4YMv@\u0019)\u0000\u0017\u0019\u000fG-Y/";
      t[35] = "\u0005(\u0016\u0011\t6\u0004:U\u001bkg[5\u0010]\u000eaFS\u0006K\u0005bG5\u000bP\u0006u";
      t[36] = "s1# *ir#`*H?'$7l,/\u0014#:l%Spq;.*lvz's";
      t[37] = "\u001enA (R\u0019m\u0018(SX\u0011='bhTB3\u0018dcH\u001fQ\u001a=oH\u001e8[&7S}";
      t[38] = "\bV\u001a[Q\u0012\u0004J\u0001\n1B\u0013q\u0018\u0001UN\u0001]\u007f[T\u001f\u0011X\u0016\u001aOG\n;";
      t[39] = "v'5Ju7c~vK\u001e8q,GL%4\"\"xJ.(\u007f@z\u0013\"(~);\bz3\u001d";
      t[40] = "c\f\f\u00113!a\r\u000fHT+>:SB2#5qVHe<1A\u000f@:\"XJN\u0014n+5HO\u00177L";
      t[41] = "yGz\u0004\u0000W'\u0019*T;X%JF^Y\u000f5\u001a+\u000fCJ2&{VX\fqI4\b\\UI";
      t[42] = "r7\u0017sy_ybG~DL~w`~?[wb]Y-F~\u000b\u0015ux\u001ach@\"!C\u0013";
      t[43] = "\u0017\b\"V!\u0012\u0016\u001aa\\CGC\u000f\u0001\u000e'UCse\\&\u0017LLcW:J.";
      t[44] = "4\ty`8\u00175\u001b:jZB`\u000eH<4Dp\u0016x\u000f3Ip\u001f\u0004kaH2\u0010;mjTor";
      t[45] = "\u001d\u0007sp\u001fq\u0011\u0003*\n\u0012\"\u0000fsoA6\u001f\u000f2t\u0019-|";
      t[46] = "SdG\u001bI?Xa\u0000\u00105r:>UM\f.Yk\u0002\u0014U^\u0003m\u0003HE=V:Z\u00115";
      t[47] = "}\n@JsW(]\u0019\u0013\u0003Y\"\f\u0007,bH$`E\u0019?\r4\u0003\u0010NfTD]\u0019OzW-\u001c\u0002\u0017a4";
      t[48] = "\u000b'i\u0012/W\u001e~*\u0013DK\r%|P)1Z{~\u0011&\u000e\\pbLD\f\u0005|bM-M\u001e$y.";
      t[49] = "-?\b!8a8fK Sn*43y7\u0007-?\b!8a8fK S:#d\u0003~:{8<\u0018\u001d";
      t[50] = "VFQ,\u0015\u000b\u0003\u0011\bue\u0013\u0012F\u0016i\u001f\t\tCmq[\u000f\u0001M\u0001e^R\u0017,\t+\u0002\u0006\u000e@\u001d._\u0010o\u0015\u0007)\\\u0018\f@Pp\u0005h";
      t[51] = "g<\u001a'x\u0019reY&\u0013\u0014k=\u0014rr\u0019w[R v@ndT+j\u001d\ff\r'j\u001ce'\u0016\u007fq\u007f";
      t[52] = "\\'?\u001e\u001e\u0017Z j\u0015g\fZ4VH\rY\u000f(5\u001dZ\u0000VXg\u0013Y\u0019\n56\t\u001c\u001e6eo\u0012Z]Y*1\u0016\u0003e";
      t[53] = "\u001f\u001fB~1bMR^eNy\fNAk2\u007f\n#Q2/v\u000e\\\u000bk\u007fdp";
      t[54] = "U=u\u001fq<W<vF\u0016>\u0003<\u000eDm-n+-W*:\b>t\u0014+Q";
      t[55] = "m\u0006kZ_7$\u00137\u0011dթV\r6\u0016\u001e0h\u00012O";
      t[56] = "Y;:!/a[:9xHebyud(0\u0001?ckp\f]6z{to\u001b u#H";
      t[57] = "\u0006S\u0003\u001fm7\u001aY\fJ\u0013yj\u0007W\u0019*%\tR\u0000@sUST\u0001\u001cc6\u0006\u0003XE\u0013";
      t[58] = "{$\u0015Q5\\&%UZDʉD)@\t=V-h[Q&5";
      t[59] = "Bl9\u001bz\\C~z\u0011\u0018Ƃ{*!\u0016a\u0005\u0012k:NzfF.'\u0017 \t\tp#N\u0018";
      t[60] = "f<?\fk\u000ed=<U\f\u00180=L[w\b' xJm\u0004;A9\\0Z-\"l\u000bi\u0003]z}\t6\u00040x|\noc";
      t[61] = "\u0016B~t\u000bg_W\"?0fLS>\u0005[e_\u0014)cN<\u001c\u0015B";
      t[62] = "g\u0005\u0012|=ce\u0004\u0011%Ze&\u0015D:7T1\u001dJ87E;\u001dH/<b\\FV7!s0\u001cL7\"\u000eb\u0003\\='b8\u0019\\>Z";
      t[63] = "\u0016d#Cw\n\u0017v`I\u0015Ա/\";NlSFc \u0016w0";
      t[64] = "~Lw!}\"\u007f^4+\u001fb*Lgl\u001f%\"\u000bssvd9Sh\u0010\"!$\n2\u007fm\u007f S\n";
      t[65] = "\u0012]U#uK\u0010\\Vz\u0012^@Z\u0011tLOM]\u0007\u0019+L\u0015\u0019\u001az~\u001bL@j$w\u001aPC\u0003elBK Qs.W\u0012E\u0018fr\u001c)";
      t[66] = "\u001a\rIM\u0016\u0003\u001b\u001f\nGtϢ#KQ@\rZJ\nJ\u0018\u00169";
      t[67] = "RK|\u0006\u001aXT\u0011n\u001b\u007f@RDl\u000b8P;\u001dtZ\u0006]R\\o\u0002\u001d>RK|\u0006\u001aXT\u0011n\u001b\u007f";
      t[68] = "o\f\u0018\u0013\u0013-m\r\u001bJt/9\rjM\u0019%9\u0017[e\u0015;,\u0015NX2)1\u001c'\u0013O%k\u0013\u0018\u0015D96q\u001eCHy$\u0012K\u0014\u0011 T";
      t[69] = "0i:\u0006\u0000B2h9_gCfohF\u0006FouwQ*KfqhZ\u001b/:v;@[Bkl~Gg\u00150q:^X\u0013;mg<";
      t[70] = "o`N.\u0011%ig\u001b%h8hcn:*,byn;\u0012>t\u001f\u001e+Tnu|K|\r7\u0005/F}\u0003lcq\u0018-SW";
      t[71] = "=M\u0002esd?L\u0001<\u0014qoJF2YmkUP9h\t?Z\u0001fdjj\rX?\u00143=U\u0002=+56I__";
      t[72] = "-&RNv\u0000x6S\u001b\nX;\u0012\u000b\u0004v1.:\u0004\u0016fX/lQ\u0007\n^|/\u0016\u0000p\f13\r\u007f";
      t[73] = "-\tGA\u0005i/\bD\u0018b\u007f{\b$\u001c\rkr\u0019\u0014{_a*\r\u001b\u0012\u001ezr\u0016xF[g+L\u0017\t\u0005crt";
      t[74] = "\f\u0016U&giYA\f\u007f\u0017nX\u001a\u0006cw\nQB\u000eqvfEGSg\u0017";
      t[75] = "{x\u00046yu2mX}BӒ@y_5~{&l\u0006v\u007f";
      t[76] = "By\u0006W2\u0003W EVY\u001fD{\u0013\u00154,Mzt\u0000>\u0017\u0015u\u0012\u0015gT\u0014\u001eI\u000ee\u001cJw\b\u0015=\u0007)";
      t[77] = "X0\n\u001d\u0006w\rgSDvo\u001d3LX\rK\u0000&V$O~]cFG\u001a)\u0004:6\u0019\u0013(\u00189_X\bp\u0003Z";
      t[78] = "@K;f]G\u0012\u0006'}\"VH\u000f3]L=D\u00100&I[QIs'\"R\u0013\u000e>eX\u0000^\u0012%\u001a";
      t[79] = "\u001b\"j[xP\u0019#i\u0002\u001fFM%4\b{\\R2\u0018\u0005rXM9)a%\u0006E`7^#\rY=UP}\u0003\\c8\u0001gF[_";
      t[80] = "s\u001f\u0001!Fpq\u001e\u0002x!f%\u001e`zZ|\"\u0003Zz]lH\u0006ZiFm.\u0007\u0000rC\u001ds\u001f\u0001!Fpq\u001e\u0002x!";
      t[81] = "?{\bm,E=z\u000b4Kõ\u0004dI>-CkiE%{(9?TjsGvaP3K";
      t[82] = "\u0017\r2Nd\u0000\u001b\tk4zY-\u0010uU`QvUe\b?N\u0015\u00002Qf>";
      t[83] = "fv?1I~;w\u007f:8͢Y{jiAt0:q1Z\u0017d\u007flh\u0000x+!h18";
      t[84] = "\u001bltL^PAvtO#FHxdL_Q_Lx]h[@rlQO<\u001bltL^PAvtO#\u0001\u001ct8\u000fLNBpa7";
      t[85] = "P0V\u001bPeEi\u0015\u001a;h_:M];>\u00024\u0019\u001fTq\\0@'";
      t[86] = "<\u0015-\u001c\u0000v>\u0014.Egƥ\u0007Uw\u001a\u001exn\u0014lB\u0005";
      t[87] = "7V-gkU6Dnm\t\u0006rQ9=i\u0002bc=?u\u0012t@P7wTgI03s\rg";
      t[88] = "I2.?\n\u0013\u0013k~-t\nNr3QNWF=-nH\\Z`O";
      t[89] = "BY\u0003:B*\u001c\u0007Sjy-\u000eUE8\u0005+\b8Ua\u0018\"\fG\u000f8H0r";
      t[90] = "|(a\nb2~)bS\u0005$*)\u0005Pb\"#9\u0005]\u007f>.1?Bh_z0bIf6;+:R\u0005d:jdWhf;i=0";
      t[91] = "\u001cQ\u0017\u001e-\u0002\t\bT\u001fF\u0005\u000b[\u001fK:\u0003\r6\u000f\u0012'\n\tIUKw\u0018w";
      t[92] = "\"\r\n\u001d\u0016h \f\tDqb\u007f;UN\u0017jtpXL\u001fkb\u0016UW\u001c|\u0019KH\u0018KbtII\u001b\u0012\u0005";
      t[93] = "xz%\u0019\r9\"#u\u000bs&{1\u0002\u001a\u0003:\u0012w!K\n%{6:\u0013\u0011F";
      t[94] = "\u0016#Kqv6\u0014\"H(\u00110W3\u001d7|\u0010I3\u001d1Z<H;\u001d-}[\u0013%\u00050l7I?\u00053\u0011eV/\u000f6}?L/\fK";
      t[95] = "\u0018\r\u000b\u001cO\u007f\u0015\u0016\b\u000b4p\u001e\r\b\nH\u0019O]\u0000MV&IV\u001c\u00104$L\u0005XJ[k\u0012\u0001\u0001r";
      t[96] = "d]\u0001nM\nf\\\u00027*\u000e3L>n\u0011\u0002`B\u0001h\u001a\u001e= \u00031\u0016\u001e<IB*N\u0005_";
      t[97] = "N\u0005fLTuI\u0006?D/wQWz]SqW:j\u0004NxSE0]\u001ej-";
      t[98] = "\u001e\f\r\"xI\u001c\r\u000e{\u001fO_\u001c[drmI\u001dy\u007fzAL\u0017^\u0018!_T\nOt{ET\t2&dU^\f^|~U]q";
      t[99] = "\u0007\u0003U_N_\u0006\u0011\u0016U,\nS\u0004d\u000fW\u001dZ\u0011Y(E\u0000Sx\u0011\u0004\u0010\\N\u001bDSI\u0005>";
      t[100] = "fT<\u001afW<N<\u0019\u001bR4C\u0004\u0005zR#B6ayE1I&\u000etI*\u001fM\\\"Xe\u0017\"\u0013|\\</";
      t[101] = "B[j\u001d\fxNGqLl&OJF[&.ERbI\nI\u001fS3Y\u000f ^HkBl";
      t[102] = "G]\u0017M0QAZBFIL@^~\u001b#\u001f\u0014R\u001dNtFM\"O@w_\u0011O\u001eZ2X-";
      t[103] = "\u001eH|Cc|CI<H\u0012t!E)\u001bkvH\u00042Cp\u0015";
      t[104] = "=^\f-@\u001b?_\u000ft'\rk_svK\u001akE3*BJ\u007f@ZkY\u0012d#\bj\u0018LaN\nk\u001b\u0015\u0006";
      t[105] = "t4'`\u0001%v5$9f#+$q fuv*%b\t:(.|Z";
      t[106] = "'\u0010$iH#!\u0017qb11$\u0014M?[mt\u001f.j\f4-opc\r(.\u00061xU3M";
      t[107] = "\u001b5?]\u001f%J/zZ#'G+HZi/M3lHEH\u00172=X@!V)eC#";
      t[108] = "\u0000R9\u007fQ\u0004\u0001@zu3EDC\u001f#OBXO+53Q\u0005P81I\u0003HL#";
      t[109] = "^\b\u000b3\u007fA\\\t\bj\u0018G\u001f\u0018]uuh\u0004\u000eHB\u007fI\u0000\u001cRe\u0018\u0012\u001e\u0004OttH\u0004\u0004L\t&W\u0014\u000eIe|M\u0014\r4";
      t[110] = "\u000f\u0007zs\u0003\u0019\t\u0000/xz\u0002\t\u0014Kf\u001d\u0013\b\u0002omzR\u000fD*l\u0019\u0007X\u001ds\u001c\u0013\u0000\b\u0018vz\u0015Z\u001a\u0005\u0013!C\bX@|n\u001d\f\u0001x";
   }

   private static Class b(long var0, long var2) {
      Class var5 = null;
      int var4 = a(var0, var2);
      Object var6 = t[var4];
      Object var10000 = var6;

      try {
         if (var10000 instanceof String) {
            var5 = Class.forName(u[var4]);
            t[var4] = var5;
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
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Field)var5;
      } else {
         String var6 = u[var4];
         int var7 = var6.indexOf(8);
         Class var8 = b(Long.parseLong(var6.substring(0, var7), 36), 0L);
         int var9 = var6.indexOf(8, ++var7);
         String var10 = var6.substring(var7, var9);
         Class var11 = b(Long.parseLong(var6.substring(++var9), 36), 0L);
         Class var12 = var8;

         while (true) {
            Field var13 = a(var12, var10, var11);
            if (var13 != null) {
               t[var4] = var13;
               return var13;
            }

            Class[] var14 = var12.getInterfaces();
            if (var14 != null) {
               for (int var15 = 0; var15 < var14.length; var15++) {
                  var13 = b(var14[var15], var10, var11);
                  if (var13 != null) {
                     t[var4] = var13;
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
               var12 = b(213323652958267L, 0L);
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
      Object var5 = t[var4];
      if (!(var5 instanceof String)) {
         return (Method)var5;
      } else {
         String var6 = u[var4];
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
               t[var4] = var26;
               return var26;
            }

            if (var23.getName().equals("java.lang.Object")) {
               break;
            }

            if ((var23 = var23.getSuperclass()) == null) {
               var23 = b(213323652958267L, 0L);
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
                     t[var4] = var19;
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
               var23 = b(213323652958267L, 0L);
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
         if (var8 != 204 && var8 != 'G' && var8 != 'a' && var8 != 210) {
            var11 = d(var4, var6);
            Class var17 = var11.getDeclaringClass();
            String var19 = var11.getName();
            MethodType var20 = MethodType.methodType(var11.getReturnType(), var11.getParameterTypes());
            if (var8 == 'X') {
               var9 = LocalAccess.findVirtual(var0, var17, var19, var20);
            } else if (var8 == 197) {
               var9 = LocalAccess.findStatic(var0, var17, var19, var20);
            } else {
               var9 = LocalAccess.findSpecial(var0, var17, var19, var20, var17);
            }
         } else {
            var10 = c(var4, var6);
            Class var12 = var10.getDeclaringClass();
            String var18 = var10.getName();
            Class var14 = var10.getType();
            if (var8 == 204) {
               var9 = var0.findGetter(var12, var18, var14);
            } else if (var8 == 'G') {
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

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, var3, var1, var2), var2
            )
         );
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("org/rusherhack/core/setting/ListSetting" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }
}
