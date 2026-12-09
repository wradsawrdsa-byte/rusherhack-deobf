package org.rusherhack.client;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_2561;
import net.minecraft.class_640;
import net.minecraft.class_745;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinAbstractClientPlayer;

public class GlobalsImpl4 extends class_745 implements Globals {
   private boolean Ӆ;

   public GlobalsImpl4(@Nullable class_1657 var1, String var2) {
      int[] var5 = AutoCloseableImpl.Rusherhack$42();
      String var7 = var2;
      GlobalsImpl4 var9 = this;
      this(Globals.mc.field_1687, new GameProfile(UUID.randomUUID(), var7));
      if (var5 == null || var1 != null) {
         if (var5 != null) {
            class_1657.method_5477();
            class_2561.getString();
            if (String.equals(var7)) {
               class_640 var10005 = new class_640();
               GameProfile var10007 = class_1657.method_7334();
               int var10008 = 3 >> 2;
               boolean var10010 = true;
               this(var10007, (var10008 != 0));
               IMixinAbstractClientPlayer.setPlayerInfo(var10005);
            }
         }

         class_1661 var8 = class_1657.method_31548();
         int var10001 = 2 & 5;
         boolean var10003 = true;
         int var6 = var10001;

         do {
            if (!(var8 < class_1661.method_5439())) {
               class_1661 var10009 = method_31548();
               class_1661.method_61496(class_1661.method_67532());
               method_5719((class_1297)var8);
               method_5847(((class_1657)var10009).field_6241);
               method_5660(class_1657.method_5715());
               break;
            }

            method_31548();
            class_1661.method_5447((int)class_1661.method_5438(var6++), class_1799.method_7972());
         } while (var5 != null);
      }
   }

   @Override
   public boolean method_5810() {
      int var10000 = 3 ^ 3;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   public boolean ī() {
      return this.Ӆ;
   }

   public GlobalsImpl4(@NotNull class_1657 var1) {
      class_1657 var2 = var1;
      var1 = this;
      this(var2, var2.method_5477().getString());
   }

   public void Á(boolean var1) {
      boolean var9 = var1;
      GlobalsImpl4 var10 = this;
      boolean var8 = var9;
      var10.Ӆ = var8;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
