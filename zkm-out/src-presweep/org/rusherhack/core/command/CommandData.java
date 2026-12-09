package org.rusherhack.core.command;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.core.interfaces.INamed;

public final class CommandData implements INamed {
   private final String[] կ;
   private final List<CommandData$MethodData> FeatureManagerImpl;
   private CommandData ϖ;
   private final List<CommandData> Module_7A6F06;
   private final AbstractCommand Module_ADEFEA;
   private final String Module_A8CD24;

   public List<CommandData> getSubCommands() {
      return this.Module_7A6F06;
   }

   @Override
   public String getName() {
      return this.Module_A8CD24;
   }

   public CommandData(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      CommandData var3 = this;
      this(var2, var2.getName().toLowerCase(), var2.getAliases());
   }

   public List<CommandData$MethodData> getMethods() {
      return this.FeatureManagerImpl;
   }

   public void addMethod(Method var1, List<CommandData$ArgumentData> var2) {
      List var3 = var2;
      List.add(new CommandData$MethodData(var1, var3));
      List.sort(Comparator.comparingInt(var0 -> List.size()));
   }

   @Override
   public String[] getAliases() {
      return this.կ;
   }

   public CommandData findSubCommand(String var1) {
      CommandData var6 = this;
      AbstractCommand.Ƶ();
      List var10001 = var6.Module_7A6F06;
      Iterator var5 = List.iterator();
      List var4 = var10001;

      label46:
      while (Iterator.hasNext()) {
         this = (CommandData)Iterator.next();

         do {
            String[] var7;
            int var8 = (var7 = getAliases()).length;
            String var10004 = 3 >> 2;
            boolean var10006 = true;
            String var9 = var10004;

            String var10005;
            while (true) {
               if (!(var10004 < var8)) {
                  var10005 = getName();
                  String.equalsIgnoreCase(var1);
                  break;
               }

               var10004 = var7[var9];
               var10005 = String.equalsIgnoreCase(var1);
               if (var4 != null) {
                  break;
               }

               if (var4 == null) {
                  if (var10005 != false) {
                     return this;
                  }

                  var9++;
               }
            }

            if (var10005 == false) {
               continue label46;
            }
         } while (var4 != null);

         return this;
      }

      return null;
   }

   public void setParent(CommandData var1) {
      CommandData var9 = var1;
      var1 = this;
      CommandData var8 = var9;
      var1.ϖ = var8;
   }

   public AbstractCommand getCommand() {
      return this.Module_ADEFEA;
   }

   public CommandData(AbstractCommand var1, String var2, String... var3) {
      String[] var11 = var3;
      CommandData var12 = this;
      super();
      var12.FeatureManagerImpl = new ArrayList<>();
      Object var10 = null;
      var12.ϖ = (CommandData)var10;
      var12.Module_7A6F06 = new ArrayList<>();
      var12.Module_ADEFEA = var1;
      var12.Module_A8CD24 = var2;
      var12.կ = var11;
   }

   public CommandData getParent() {
      return this.ϖ;
   }

   private static class_151 a(class_151 var0) {
      return var0;
   }
}
