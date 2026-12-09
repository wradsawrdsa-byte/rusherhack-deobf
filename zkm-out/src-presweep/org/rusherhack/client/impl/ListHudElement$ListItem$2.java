package org.rusherhack.client.impl;

import net.minecraft.class_2561;
import org.rusherhack.client.api.feature.hud.ListHudElement;
import org.rusherhack.client.api.feature.hud.ListHudElement$ListItem;
import org.rusherhack.client.api.feature.module.IModule;

public final class ListHudElement$ListItem$2 extends ListHudElement$ListItem {
   public final IModule C_0258;

   @Override
   public boolean shouldRemove() {
      boolean var3 = ListHudElementImpl4.Module_46A647();
      if (!ListHudElementImpl4.æ(this.C_0258)) {
         int var4 = 3 & 5;
         return true & true;
      } else {
         boolean var10003 = true;
         return false;
      }
   }

   public ListHudElement$ListItem$2(ListHudElementImpl4 var1, ListHudElement var2, IModule var3) {
      IModule var4 = var3;
      ListHudElement$ListItem$2 var5 = this;
      this(var5.Ϯ = var1, var2);
      var5.C_0258 = var4;
   }

   private class_2561 S() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: invokestatic org/rusherhack/client/impl/ListHudElementImpl4.AutoEat ()Z
      // 003: istore 3
      // 004: aload 0
      // 005: astore 4
      // 007: aload 4
      // 009: checkcast org/rusherhack/client/impl/ListHudElement$ListItem$2
      // 00c: getfield org/rusherhack/client/impl/ListHudElement$ListItem$2.C_0258 Lorg/rusherhack/client/api/feature/module/IModule;
      // 00f: invokestatic org/rusherhack/client/api/feature/module/IModule.getMetadata ()Ljava/lang/String;
      // 012: dup
      // 013: astore 0
      // 014: iload 3
      // 015: ifne 043
      // 018: invokestatic java/lang/String.isEmpty ()Z
      // 01b: ifne 057
      // 01e: goto 028
      // 021: checkcast java/lang/MatchException
      // 024: invokestatic org/rusherhack/client/impl/ListHudElement$ListItem$2.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 027: athrow
      // 028: aload 4
      // 02a: checkcast org/rusherhack/client/impl/ListHudElement$ListItem$2
      // 02d: getfield org/rusherhack/client/impl/ListHudElement$ListItem$2.Ϯ Lorg/rusherhack/client/impl/ListHudElementImpl4;
      // 030: checkcast org/rusherhack/client/impl/ListHudElementImpl4
      // 033: getfield org/rusherhack/client/impl/ListHudElementImpl4.CommandImpl15 Lorg/rusherhack/core/setting/EnumSetting;
      // 036: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 039: goto 043
      // 03c: checkcast java/lang/MatchException
      // 03f: invokestatic org/rusherhack/client/impl/ListHudElement$ListItem$2.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 042: athrow
      // 043: iload 3
      // 044: ifne 073
      // 047: getstatic org/rusherhack/client/impl/Ĳ.OFF Lorg/rusherhack/client/impl/Ĳ;
      // 04a: if_acmpne 062
      // 04d: goto 057
      // 050: checkcast java/lang/MatchException
      // 053: invokestatic org/rusherhack/client/impl/ListHudElement$ListItem$2.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 056: athrow
      // 057: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 05a: areturn
      // 05b: checkcast java/lang/MatchException
      // 05e: invokestatic org/rusherhack/client/impl/ListHudElement$ListItem$2.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 061: athrow
      // 062: aload 4
      // 064: checkcast org/rusherhack/client/impl/ListHudElement$ListItem$2
      // 067: getfield org/rusherhack/client/impl/ListHudElement$ListItem$2.Ϯ Lorg/rusherhack/client/impl/ListHudElementImpl4;
      // 06a: checkcast org/rusherhack/client/impl/ListHudElementImpl4
      // 06d: getfield org/rusherhack/client/impl/ListHudElementImpl4.C_0167 Lorg/rusherhack/core/setting/EnumSetting;
      // 070: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 073: checkcast org/rusherhack/client/impl/Ǹ
      // 076: invokestatic org/rusherhack/client/impl/Ǹ.ordinal ()I
      // 079: lookupswitch 62 2 1 27 2 55
      // 094: aload 0
      // 095: goto 09f
      // 098: checkcast java/lang/MatchException
      // 09b: invokestatic org/rusherhack/client/impl/ListHudElement$ListItem$2.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 09e: athrow
      // 09f: bipush 0
      // 0a0: ifne 09f
      // 0a3: invokestatic java/lang/String.toLowerCase ()Ljava/lang/String;
      // 0a6: goto 0b8
      // 0a9: checkcast java/lang/MatchException
      // 0ac: invokestatic org/rusherhack/client/impl/ListHudElement$ListItem$2.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 0af: athrow
      // 0b0: aload 0
      // 0b1: invokestatic java/lang/String.toUpperCase ()Ljava/lang/String;
      // 0b4: goto 0b8
      // 0b7: aload 0
      // 0b8: astore 0
      // 0b9: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 0bc: getstatic net/minecraft/class_124.field_1080 Lnet/minecraft/class_124;
      // 0bf: checkcast net/minecraft/class_124
      // 0c2: invokestatic net/minecraft/class_2583.method_10977 (Lnet/minecraft/class_124;)Lnet/minecraft/class_2583;
      // 0c5: astore 5
      // 0c7: getstatic net/minecraft/class_2583.field_24360 Lnet/minecraft/class_2583;
      // 0ca: aload 4
      // 0cc: checkcast org/rusherhack/client/impl/ListHudElement$ListItem$2
      // 0cf: getfield org/rusherhack/client/impl/ListHudElement$ListItem$2.Ϯ Lorg/rusherhack/client/impl/ListHudElementImpl4;
      // 0d2: checkcast org/rusherhack/client/impl/ListHudElementImpl4
      // 0d5: getfield org/rusherhack/client/impl/ListHudElementImpl4.BooleanSetting$4 Lorg/rusherhack/client/api/setting/ColorSetting;
      // 0d8: invokestatic org/rusherhack/client/api/setting/ColorSetting.getValueRGB ()I
      // 0db: invokestatic net/minecraft/class_2583.method_36139 (I)Lnet/minecraft/class_2583;
      // 0de: astore 6
      // 0e0: aload 4
      // 0e2: checkcast org/rusherhack/client/impl/ListHudElement$ListItem$2
      // 0e5: getfield org/rusherhack/client/impl/ListHudElement$ListItem$2.Ϯ Lorg/rusherhack/client/impl/ListHudElementImpl4;
      // 0e8: checkcast org/rusherhack/client/impl/ListHudElementImpl4
      // 0eb: getfield org/rusherhack/client/impl/ListHudElementImpl4.CommandImpl15 Lorg/rusherhack/core/setting/EnumSetting;
      // 0ee: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 0f1: checkcast org/rusherhack/client/impl/Ĳ
      // 0f4: invokestatic org/rusherhack/client/impl/Ĳ.ordinal ()I
      // 0f7: tableswitch 25 0 2 42 148 172
      // 110: new java/lang/MatchException
      // 113: dup
      // 114: aconst_null
      // 115: dup
      // 116: invokespecial java/lang/MatchException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 119: athrow
      // 11a: checkcast java/lang/MatchException
      // 11d: invokestatic org/rusherhack/client/impl/ListHudElement$ListItem$2.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 120: athrow
      // 121: ldc "\u0015"
      // 123: bipush 0
      // 124: ifne 1a0
      // 127: checkcast java/lang/String
      // 12a: invokestatic org/rusherhack/client/impl/render/ModuleCommand$2.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 12d: checkcast java/lang/String
      // 130: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 133: dup
      // 134: astore 7
      // 136: ldc "x"
      // 138: checkcast java/lang/String
      // 13b: invokestatic org/rusherhack/core/notification/type/Notification.$ (Ljava/lang/String;)Ljava/lang/String;
      // 13e: checkcast java/lang/String
      // 141: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 144: aload 5
      // 146: checkcast net/minecraft/class_2583
      // 149: invokestatic net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 14c: checkcast net/minecraft/class_2561
      // 14f: invokestatic net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 152: aload 7
      // 154: aload 0
      // 155: checkcast java/lang/String
      // 158: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 15b: aload 6
      // 15d: checkcast net/minecraft/class_2583
      // 160: invokestatic net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 163: checkcast net/minecraft/class_2561
      // 166: invokestatic net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 169: aload 7
      // 16b: dup_x2
      // 16c: ldc "h"
      // 16e: checkcast java/lang/String
      // 171: invokestatic org/rusherhack/client/impl/render/ModuleCommand$2.Ǥ (Ljava/lang/String;)Ljava/lang/String;
      // 174: checkcast java/lang/String
      // 177: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 17a: aload 5
      // 17c: checkcast net/minecraft/class_2583
      // 17f: invokestatic net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 182: checkcast net/minecraft/class_2561
      // 185: invokestatic net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 188: pop
      // 189: pop2
      // 18a: areturn
      // 18b: aload 0
      // 18c: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ " \u0001" ]
      // 191: checkcast java/lang/String
      // 194: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 197: aload 6
      // 199: checkcast net/minecraft/class_2583
      // 19c: invokestatic net/minecraft/class_5250.method_27696 (Lnet/minecraft/class_2583;)Lnet/minecraft/class_5250;
      // 19f: areturn
      // 1a0: goto 123
      // 1a3: invokestatic net/minecraft/class_2561.method_43473 ()Lnet/minecraft/class_5250;
      // 1a6: areturn
   }

   @Override
   public class_2561 getText() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: astore 3
      // 02: aload 3
      // 03: dup
      // 04: checkcast org/rusherhack/client/impl/ListHudElement$ListItem$2
      // 07: getfield org/rusherhack/client/impl/ListHudElement$ListItem$2.C_0258 Lorg/rusherhack/client/api/feature/module/IModule;
      // 0a: invokestatic org/rusherhack/core/interfaces/INamed.getName ()Ljava/lang/String;
      // 0d: astore 0
      // 0e: checkcast org/rusherhack/client/impl/ListHudElement$ListItem$2
      // 11: getfield org/rusherhack/client/impl/ListHudElement$ListItem$2.Ϯ Lorg/rusherhack/client/impl/ListHudElementImpl4;
      // 14: checkcast org/rusherhack/client/impl/ListHudElementImpl4
      // 17: getfield org/rusherhack/client/impl/ListHudElementImpl4.C_0167 Lorg/rusherhack/core/setting/EnumSetting;
      // 1a: invokestatic org/rusherhack/core/setting/Setting.getValue ()Ljava/lang/Object;
      // 1d: checkcast org/rusherhack/client/impl/Ǹ
      // 20: invokestatic org/rusherhack/client/impl/Ǹ.ordinal ()I
      // 23: lookupswitch 60 2 1 25 2 53
      // 3c: aload 0
      // 3d: goto 47
      // 40: checkcast java/lang/MatchException
      // 43: invokestatic org/rusherhack/client/impl/ListHudElement$ListItem$2.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 46: athrow
      // 47: bipush 0
      // 48: ifne 47
      // 4b: invokestatic java/lang/String.toLowerCase ()Ljava/lang/String;
      // 4e: goto 60
      // 51: checkcast java/lang/MatchException
      // 54: invokestatic org/rusherhack/client/impl/ListHudElement$ListItem$2.a (Ljava/lang/MatchException;)Ljava/lang/MatchException;
      // 57: athrow
      // 58: aload 0
      // 59: invokestatic java/lang/String.toUpperCase ()Ljava/lang/String;
      // 5c: goto 60
      // 5f: aload 0
      // 60: astore 0
      // 61: aload 0
      // 62: checkcast java/lang/String
      // 65: invokestatic net/minecraft/class_2561.method_43470 (Ljava/lang/String;)Lnet/minecraft/class_5250;
      // 68: aload 3
      // 69: invokestatic org/rusherhack/client/impl/ListHudElement$ListItem$2.S ()Lnet/minecraft/class_2561;
      // 6c: checkcast net/minecraft/class_2561
      // 6f: invokestatic net/minecraft/class_5250.method_10852 (Lnet/minecraft/class_2561;)Lnet/minecraft/class_5250;
      // 72: areturn
   }

   private static MatchException a(MatchException var0) {
      return var0;
   }
}
