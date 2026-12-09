package org.rusherhack.client.impl;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.ChatFormatting;
import net.minecraft.IdentifierException;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.ClickEvent.class_10608;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;

public final class CommandImpl12 extends Command {
   private static final Component member_0423 = MutableComponent.withStyle(ChatFormatting.DARK_GRAY);

   private Component C_0201(RusherhackImpl31 var1, boolean var2) {
      Collection var5;
      boolean var7;
      String var10005;
      label90: {
         var13 = var1;
         Rusherhack$130.member_0256();
         org.rusherhack.client.RusherhackImpl49.Module_8EDE0D();
         Collection var10003 = RusherhackImpl19.method_01A3();
         var7 = Collection.contains(var13);
         var5 = var10003;
         new StringBuilder();
         this(RusherhackImpl31.member_017D());
         if (!var2) {
            var10005 = RusherhackImpl31.member_0123();
            if (var5 == null) {
               break label90;
            }

            if (var10005 != null) {
               StringBuilder.append(ElementBase.$("4"));
               StringBuilder.append(RusherhackImpl31.member_0123());
            }
         }

         var10005 = StringBuilder.toString();
      }

      MutableComponent var6;
      label84: {
         var6 = Component.literal(var10005);
         String var10006 = RusherhackImpl31.GlobalsImpl9();
         if (var5 != null) {
            if (var10006 == null) {
               break label84;
            }

            RusherhackImpl31.GlobalsImpl9();
         }

         if (!String.isBlank()) {
            class_10608 var10010 = new class_10608();
            this(URI.create(RusherhackImpl31.GlobalsImpl9()));
            MutableComponent.c(Style.withClickEvent(var10010));
         }
      }

      MutableComponent var10008 = MutableComponent.withStyle(var7 ? ChatFormatting.RED : ChatFormatting.GREEN);
      if (var5 != null) {
         if (!var2) {
            if (var5 != null && RusherhackImpl31.Rusherhack$152() != null && var5 != null) {
               RusherhackImpl31.Rusherhack$152();
               if (!String.isBlank()) {
                  MutableComponent.f("\n  Description: " + RusherhackImpl31.Rusherhack$152());
               }
            }

            Object var10009 = RusherhackImpl31.C_0199();
            if (var5 != null) {
               if (var10009 == null) {
                  return var6;
               }

               var10009 = var13;
               RusherhackImpl31.C_0199();
            }

            if (((Object[])var10009).length > 0) {
               ItemUtils.$("\u001aR");
               String[] var12 = RusherhackImpl31.C_0199();
               MutableComponent.f("\n  Authors: " + String.join((CharSequence)var13, var12));
            }

            return var6;
         }

         var10008 = var6;
      }

      return var10008;
   }

   public CommandImpl12() {
      super(ItemUtils.$("F\u001eC\u0015_\u001c"), ElementBase.$("Y$z$s 47a6| f-u&\u007fed)a\"}+g"));
      int var10003 = 1;
      String[] var10001 = new String[2];
      var10003 = true;
      var10003 = 5 >> 3;
      int var10005 = 1;
      var10001[var10003] = ItemUtils.$("\u0002Z\u0007Q\u001bX\u0001");
      var10005 = 2 ^ 3;
      var10001[2 ^ 3] = ElementBase.$("5x");
      AbstractCommand.addAliases(var10001);
   }

   @CommandExecutor
   private Component T() {
      Rusherhack$130.member_0256();
      RusherhackImpl19 var10002 = org.rusherhack.client.RusherhackImpl49.Module_8EDE0D();
      Collection var9 = RusherhackImpl19.member_0158();
      RusherhackImpl19 var3 = var10002;
      org.rusherhack.client.RusherhackImpl49.Module_8EDE0D();
      Collection var10 = RusherhackImpl19.member_054F();
      MutableComponent var6 = Component.literal(ItemUtils.$("x"));
      Object var7 = 5 >> 2;
      if (!Collection.isEmpty()) {
         ElementBase.$("\u0006{7qeD)a\"}+ge<`pl.e\u001e");
         int var10008 = 3 & 5;
         Object[] var10006 = new Object[3 & 5];
         int var26 = 1;
         var26 = 3 >> 2;
         boolean var10010 = true;
         ((Object[])var26)[var10] = Collection.size();
         Object[] var15 = var10006;
         Component.literal(String.format((String)var10006, var15));
         MutableComponent var8 = MutableComponent.withStyle(ChatFormatting.BLUE);
         MutableComponent.append(var8);
         Iterator var19 = Collection.iterator();

         while (Iterator.hasNext()) {
            RusherhackImpl31 var5 = (RusherhackImpl31)Iterator.next();
            if (var3 != null) {
               if (var7 == false) {
                  MutableComponent.f(ItemUtils.$("\u001aR"));
               }

               int var16 = 3 & 5;
               MutableComponent.append(C_0201(var5, (var16 != 0)));
               Object var10014 = 2 & 5;
               boolean var10016 = true;
               var7 = var10014;
            }
         }
      }

      ArrayList var25 = new ArrayList();
      Iterator var20 = Collection.iterator();

      Iterator var10007;
      while (true) {
         if (Iterator.hasNext()) {
            var10007 = var20;
            RusherhackImpl31 var22 = (RusherhackImpl31)Iterator.next();
            boolean var10009 = Collection.contains(var22);
            if (var3 == null) {
               break;
            }

            if (var3 != null) {
               if (var10009) {
                  continue;
               }

               ArrayList.add(var22);
            }

            if (var3 != null) {
               continue;
            }
         }

         var10007 = (Iterator)var7;
         break;
      }

      if (var10007 == false) {
         MutableComponent.f(ElementBase.$("\u001e"));
      }

      ItemUtils.$("\"Z\u0007Q\u001bX\u0001\u0016Z\u0013\u0016\u001fH\u0016x");
      int var10011 = 3 & 5;
      Object[] var28 = new Object[3 & 5];
      int var29 = 1;
      var29 = 2 & 5;
      boolean var10013 = true;
      ((Object[])var29)[var25] = ArrayList.size();
      Object[] var17 = var28;
      Component.literal(String.format((String)var28, var17));
      MutableComponent.append(MutableComponent.withStyle(ChatFormatting.AQUA));
      var7 = 5 >> 2;
      Iterator var21 = ArrayList.iterator();

      while (Iterator.hasNext()) {
         RusherhackImpl31 var23 = (RusherhackImpl31)Iterator.next();
         if (var3 != null) {
            if (var7 == 0) {
               MutableComponent.f(ElementBase.$("i4"));
            }

            int var18 = 5 >> 2;
            MutableComponent.append(C_0201(var23, (var18 != 0)));
            int var31 = 3 >> 2;
            boolean var10018 = true;
            var7 = var31;
         }
      }

      return var6;
   }

   static {
      Component.literal(ElementBase.$("4h4"));
   }

   @CommandExecutor
   @CommandExecutor$Argument("plugin")
   private Component Rusherhack$88(String var1) {
      Rusherhack$130.member_0256();
      org.rusherhack.client.RusherhackImpl49.Module_8EDE0D();
      Collection var10003 = RusherhackImpl19.member_0158();
      Iterator var12 = Collection.iterator();
      Collection var4 = var10003;

      label19:
      while (Iterator.hasNext()) {
         Object var10005 = Iterator.next();

         RusherhackImpl31 var6;
         int var11;
         do {
            var10005 = var6 = (RusherhackImpl31)var10005;
            RusherhackImpl31.member_017D();
            if (!String.equalsIgnoreCase(var1)) {
               continue label19;
            }

            int var10009 = 3 >> 2;
            boolean var10011 = true;
            var11 = var10009;
         } while (var4 == null);

         return C_0201(var6, (var11 != 0));
      }

      return Component.literal(ItemUtils.$("\"Z\u0007Q\u001bXRX\u001dBRP\u001dC\u001cR\\"));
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
