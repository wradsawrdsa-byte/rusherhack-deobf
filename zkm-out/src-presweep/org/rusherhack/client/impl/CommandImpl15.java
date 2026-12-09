package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1263;
import net.minecraft.class_1277;
import net.minecraft.class_151;
import net.minecraft.class_1733;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_2480;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_465;
import net.minecraft.class_495;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;

public final class CommandImpl15 extends Command {
   private class_465<?> C_0258;
   private static final Map g = new HashMap(13);

   @CommandExecutor(subCommand = "shulker")
   private String C_03CE() {
      return Game$5();
   }

   @CommandExecutor(subCommand = {"enderchest", "echest"})
   private String C_027A() {
      String var3 = oeaCommand.ʇ();
      CommandImpl15 var6 = this;
      class_310 var10000 = Globals.mc;
      if (var3 != null) {
         if (Globals.mc.field_1687 == null) {
            throw new ValidationException(
               org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
                  ",w\u00008\u0018m\u0006lUz\u00108\u001cvX\u007f\u0014u\u00108\u0001wUm\u0006}Ul\u001dq\u00068\u0016w\u0018u\u0014v\u00116"
               )
            );
         }

         var10000 = Globals.mc;
      }

      if (var10000.field_1724 == null) {
         throw new ValidationException(
            org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
               ",w\u00008\u0018m\u0006lUz\u00108\u001cvX\u007f\u0014u\u00108\u0001wUm\u0006}Ul\u001dq\u00068\u0016w\u0018u\u0014v\u00116"
            )
         );
      }

      class_2371 var4;
      if ((var4 = Module_1A2A56.Ě()) == null) {
         return ContextAction.$(
            "$G\u0010K\u001dLQ]\u001e\t\u0017@\u001fMQL\u001fM\u0014[QJ\u0019L\u0002]QJ\u0010J\u0019LQO\u001e[Q]\u0019@\u0002\t\u0002L\u0003_\u0014[_\t(F\u0004\t\u0019H\u0007LQ]\u001e\t\u0013LQ\\\u0002@\u001fNQ]\u0019LQl\t]\u0003H%F\u001eE\u0005@\u0001ZQl\u001fM\u0014[2A\u0014Z\u0005\t\u0002L\u0005]\u0018G\u0016\t\u0017F\u0003\t\u0005A\u0018ZQJ\u001eD\u001cH\u001fMQ]\u001e\t\u0006F\u0003BP"
         );
      }

      boolean var10005 = true;
      class_1277 var5 = new class_1277(27);
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var12 = var10001;

      while (var4 < class_2371.size()) {
         class_1263.method_5447((int)var4, (class_1799)class_2371.get(var12++));
      }

      class_1733 var14 = new class_1733();
      boolean var10006 = true;
      // [decompilation] dropped constructor call: -1.this((int)Globals.mc.field_1724, class_746.method_31548(), var5);
      class_1733 var13 = var14;
      String var15 = ">Y\u0014G\u0014MQ]\u0019@\u0002\t\u0002A\u0004E\u001aL\u0003";
      class_495 var17 = new class_495();
      this(Globals.mc.field_1724, class_746.method_31548(), class_2561.method_43470(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("K\u001dm\u0019s\u0010jUZ\u001a`")));
      class_495 var11 = var17;
      ((CommandImpl15)var17).C_0258 = var11;
      EventBus var18 = org.rusherhack.client.RusherhackImpl49.Վ;
      EventBus.subscribe(var6);
      return ContextAction.$((String)var18);
   }

   @Subscribe
   private void C_04A0(EventUpdate var1) {
      String var4 = oeaCommand.ʇ();
      CommandImpl15 var10 = this;
      Object var10000 = var10;
      if (var4 != null) {
         if (var10.C_0258 == null) {
            return;
         }

         var10000 = Globals.mc;
         class_310.method_1507(var10.C_0258);
      }

      Object var9 = null;
      ((CommandImpl15)var10000).C_0258 = (class_465<?>)var9;
      EventBus.unsubscribe(var10);
   }

   public CommandImpl15() {
      super(
         org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("\u0005}\u0010s"),
         ContextAction.$(
            "!L\u0014BQ@\u001f]\u001e\t\u0010\t\u0002A\u0004E\u001aL\u0003\u000e\u0002\t\u0012F\u001f]\u0014G\u0005ZQ^\u0019@\u001dLQP\u001e\\QH\u0003LQA\u001eE\u0015@\u001fNQ@\u0005"
         )
      );
      int var10003 = 1;
      String[] var10001 = new String[2];
      var10003 = true;
      var10003 = 3 >> 2;
      int var10005 = 1;
      var10001[var10003] = org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("k\u001dm\u0019s\u0010j\u0005}\u0010s");
      var10005 = 5 >> 2;
      var10001[5 >> 2] = ContextAction.$("\u0002A\u0004E\u001aL\u0003");
      AbstractCommand.addAliases(var10001);
   }

   @CommandExecutor
   private String Game$5() {
      String var3 = oeaCommand.ʇ();
      CommandImpl15 var6 = this;
      class_310 var10000 = Globals.mc;
      if (var3 != null) {
         if (Globals.mc.field_1687 == null) {
            throw new ValidationException(
               org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
                  ",w\u00008\u0018m\u0006lUz\u00108\u001cvX\u007f\u0014u\u00108\u0001wUm\u0006}Ul\u001dq\u00068\u0016w\u0018u\u0014v\u00116"
               )
            );
         }

         var10000 = Globals.mc;
      }

      if (var3 == null || var10000.field_1724 != null) {
         class_1799 var4 = class_746.method_6047();
         class_1792 var5;
         class_1747 var10002 = (var5 = class_1799.method_7909()) instanceof class_1747;
         if (var3 != null) {
            if (var10002 == false) {
               return ContextAction.$("(F\u0004\t\u0010[\u0014\t\u001fF\u0005\t\u0019F\u001dM\u0018G\u0016\t\u0010\t\u0002A\u0004E\u001aL\u0003\t\u0013F\t");
            }

            var10002 = (class_1747)var5;
            boolean var10003 = class_1747.method_7711() instanceof class_2480;
         }

         if (var10002 != false) {
            List var15 = ItemUtils.getContainerItemsFromStack(var4);
            boolean var10006 = true;
            class_1277 var14 = new class_1277(27);
            int var16 = 5 >> 3;
            boolean var10004 = true;
            int var12 = var16;

            while (var15 < List.size()) {
               class_1263.method_5447((int)var15, (class_1799)List.get(var12++));
            }

            class_1733 var17 = new class_1733();
            boolean var10007 = true;
            // [decompilation] dropped constructor call: -1.this((int)Globals.mc.field_1724, class_746.method_31548(), var14);
            class_1733 var13 = var17;
            String var18 = ">Y\u0014G\u0014MQ]\u0019@\u0002\t\u0002A\u0004E\u001aL\u0003";
            class_495 var20 = new class_495();
            this(Globals.mc.field_1724, class_746.method_31548(), class_2561.method_43470(org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56("K\u001dm\u0019s\u0010jUZ\u001a`")));
            class_495 var11 = var20;
            ((CommandImpl15)var20).C_0258 = var11;
            EventBus var21 = org.rusherhack.client.RusherhackImpl49.Վ;
            EventBus.subscribe(var6);
            return ContextAction.$((String)var21);
         } else {
            return ContextAction.$("(F\u0004\t\u0010[\u0014\t\u001fF\u0005\t\u0019F\u001dM\u0018G\u0016\t\u0010\t\u0002A\u0004E\u001aL\u0003\t\u0013F\t");
         }
      } else {
         throw new ValidationException(
            org.rusherhack.client.impl.render.RenderImpl4.Module_1A2A56(
               ",w\u00008\u0018m\u0006lUz\u00108\u001cvX\u007f\u0014u\u00108\u0001wUm\u0006}Ul\u001dq\u00068\u0016w\u0018u\u0014v\u00116"
            )
         );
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
