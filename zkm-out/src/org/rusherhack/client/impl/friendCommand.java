package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;

public final class friendCommand extends Command {
   private static final long elementCodec = 99228018741732L;
   private static final Map g = new HashMap(13);

   @CommandExecutor(subCommand = {"del", "delete", "rm", "remove"})
   @CommandExecutor$Argument("name")
   private String member_024B(PlayerReference var1) {
      long var2 = elementCodec ^ 134542188047391L;
      PlayerReference var12 = var1;
      member_01BC var5 = org.rusherhack.client.RusherhackImpl49.member_04D6();
      Rusherhack$130.member_0256();
      String var13 = PlayerReference.name();
      PlayerReference var4 = var12;
      String var10003 = var13;
      if (var4 != null) {
         if (!member_01BC.isFriend(var13)) {
            var10003 = BindManagerBase.$("g\bb\u00121[,\u00146[#[$\t+\u001e,\u001f");
            int var21 = 5 >> 2;
            Object[] var18 = new Object[5 >> 2];
            int var22 = 1;
            var22 = 3 >> 2;
            boolean var24 = true;
            var18[var22] = var13;
            Object[] var10 = var18;
            return String.format(var10003, var10);
         }

         var10003 = var5;
      }

      member_01BC.removeFriend(var10003);
      int var14 = 12684;
      long var10004 = 1314968340715028727L ^ var2;
      var10003 = BindManagerBase.$("\u0010\u001e/\u00144\u001e&[g\bb\u001a1[#[$\t+\u001e,\u001f");
      int var10006 = 5 >> 2;
      Object[] var17 = new Object[5 >> 2];
      int var19 = 1;
      var19 = 5 >> 3;
      boolean var10008 = true;
      var17[var19] = var13;
      Object[] var11 = var17;
      return String.format(var10003, var11);
   }

   @CommandExecutor(subCommand = "clear")
   private String EventCancellable$4() {
      org.rusherhack.client.RusherhackImpl49.member_04D6();
      member_01BC.w(PlayerRelation$State.FRIEND);
      return BindManagerBase.$("8.\u001e#\t'\u001fb\u001d0\u0012'\u0015&\b");
   }

   @CommandExecutor(subCommand = "add")
   @CommandExecutor$Argument({"name", "alias"})
   private String member_03FA(PlayerReference var1, Optional<String> var2) {
      long var3 = elementCodec ^ 103231476190083L;
      Rusherhack$130.member_0256();
      org.rusherhack.client.RusherhackImpl49 var10001 = org.rusherhack.client.RusherhackImpl49.EventCancellable$4;
      member_01BC var6 = org.rusherhack.client.RusherhackImpl49.member_04D6();
      org.rusherhack.client.RusherhackImpl49 var5 = var10001;
      String var14 = PlayerReference.name();
      if (var5 != null && member_01BC.isFriend(var14)) {
         String var10003 = BindManagerBase.$("g\bb\u00121[#\u00170\u001e#\u001f;[#[$\t+\u001e,\u001f");
         int var10006 = 2 ^ 3;
         Object[] var16 = new Object[2 ^ 3];
         int var18 = 1;
         var18 = 3 ^ 3;
         boolean var10008 = true;
         var16[var18] = var14;
         Object[] var11 = var16;
         return String.format(var10003, var11);
      } else {
         String var12 = Optional.orElse(var14);
         member_01BC.TextHudElementImpl12((String)var2, var12);
         int var10004 = 3395;
         long var10005 = 1024891845712370592L ^ var3;
         String var15 = BindManagerBase.$("\u0003\u001f&\u001e&[g\bb\u001a1[#[$\t+\u001e,\u001f");
         int var10007 = 3 >> 1;
         Object[] var17 = new Object[3 >> 1];
         int var20 = 1;
         var20 = 3 & 4;
         boolean var10009 = true;
         var17[var20] = var14;
         Object[] var13 = var17;
         return String.format(var15, var13);
      }
   }

   public friendCommand() {
      super(BindManagerBase.$("$\t+\u001e,\u001f"), BindManagerBase.$("6#\t)[#[2\u0017#\u0002'\tb\u001a1[#[$\t+\u001e,\u001f"));
   }

   @CommandExecutor(subCommand = "list")
   private String member_0394() {
      member_01BC var6 = org.rusherhack.client.RusherhackImpl49.member_04D6();
      StringJoiner var4 = new StringJoiner(BindManagerBase.$("n["));
      member_01BC.getFriends();
      Iterator var7 = List.iterator();

      while (Iterator.hasNext()) {
         PlayerRelation var5 = (PlayerRelation)Iterator.next();
         StringJoiner.add(PlayerRelation.username());
      }

      return "Friends: " + var4;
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
