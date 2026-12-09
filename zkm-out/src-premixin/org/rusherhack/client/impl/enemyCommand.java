package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.notification.type.Notification;

public final class enemyCommand extends Command {
   private static final long elementCodec = 133777192236179L;
   private static final Map g = new HashMap(13);

   @CommandExecutor(subCommand = "list")
   private String C_03B5() {
      member_01BC var6 = org.rusherhack.client.RusherhackImpl49.member_04D6();
      StringJoiner var4 = new StringJoiner(BlockReference.$("{N"));
      member_01BC.getEnemies();
      Iterator var7 = List.iterator();

      while (Iterator.hasNext()) {
         PlayerRelation var5 = (PlayerRelation)Iterator.next();
         StringJoiner.add(PlayerRelation.username());
      }

      return "Enemies: " + var4;
   }

   public enemyCommand() {
      super(BlockReference.$("\u000b9\u000b:\u0017"), Notification.$("n9Q3\u00039\u0003(O9Z=QxB+\u00039MxF6F5Z"));
   }

   @CommandExecutor(subCommand = "add")
   @CommandExecutor$Argument({"name", "alias"})
   private String Module_F870FC(PlayerReference var1, Optional<String> var2) {
      long var3 = elementCodec ^ 122226814578808L;
      Rusherhack$130.member_0256();
      org.rusherhack.client.RusherhackImpl49 var10001 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
      member_01BC var6 = org.rusherhack.client.RusherhackImpl49.member_04D6();
      org.rusherhack.client.RusherhackImpl49 var5 = var10001;
      String var14 = PlayerReference.name();
      if (var5 != null && member_01BC.isEnemy(var14)) {
         String var10003 = BlockReference.$("r\u001dw\u0007$N6\u0002%\u000b6\n.N6\u0000w\u000b9\u000b:\u0017");
         int var10006 = 3 & 5;
         Object[] var16 = new Object[3 & 5];
         int var18 = 1;
         var18 = 2 & 5;
         boolean var10008 = true;
         var16[var18] = var14;
         Object[] var11 = var16;
         return String.format(var10003, var11);
      } else {
         String var12 = Optional.orElse(var14);
         member_01BC.EventCancellableImpl14((String)var2, var12);
         int var10004 = 5069;
         long var10005 = 258532320655508681L ^ var3;
         String var15 = Notification.$("\u0019G<F<\u0003}PxB+\u00039MxF6F5Z");
         int var10007 = 2 ^ 3;
         Object[] var17 = new Object[2 ^ 3];
         int var20 = 1;
         var20 = 5 >> 3;
         boolean var10009 = true;
         var17[var20] = var14;
         Object[] var13 = var17;
         return String.format(var15, var13);
      }
   }

   @CommandExecutor(subCommand = {"del", "delete", "rm", "remove"})
   @CommandExecutor$Argument("name")
   private String method_040F(PlayerReference var1) {
      long var2 = elementCodec ^ 80896740817160L;
      Rusherhack$130.member_0256();
      org.rusherhack.client.RusherhackImpl49 var10001 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
      member_01BC var5 = org.rusherhack.client.RusherhackImpl49.member_04D6();
      org.rusherhack.client.RusherhackImpl49 var4 = var10001;
      String var12 = PlayerReference.name();
      String var10003 = var12;
      if (var4 != null) {
         if (!member_01BC.isEnemy(var12)) {
            var10003 = BlockReference.$("r\u001dw\u0007$N9\u0001#N6\u0000w\u000b9\u000b:\u0017");
            int var20 = 4 ^ 5;
            Object[] var17 = new Object[4 ^ 5];
            int var21 = 1;
            var21 = 3 & 4;
            boolean var23 = true;
            var17[var21] = var12;
            Object[] var10 = var17;
            return String.format(var10003, var10);
         }

         var10003 = var5;
      }

      member_01BC.removeEnemy(var10003);
      int var13 = 12788;
      long var10004 = 1744160351924170625L ^ var2;
      var10003 = Notification.$("\nF5L.F<\u0003}PxB+\u00039MxF6F5Z");
      int var10006 = 3 & 5;
      Object[] var16 = new Object[3 & 5];
      int var18 = 1;
      var18 = 3 >> 2;
      boolean var10008 = true;
      var16[var18] = var12;
      Object[] var11 = var16;
      return String.format(var10003, var11);
   }

   @CommandExecutor(subCommand = "clear")
   private String ArgImpl() {
      org.rusherhack.client.RusherhackImpl49.member_04D6();
      member_01BC.w(PlayerRelation$State.ENEMY);
      return Notification.$("`4F9Q=GxF6F5J=P");
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String elementCodec(byte[] var0) {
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
