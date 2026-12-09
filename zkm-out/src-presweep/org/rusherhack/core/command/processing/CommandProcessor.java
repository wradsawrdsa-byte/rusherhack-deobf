package org.rusherhack.core.command.processing;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.argument.parser.impl.BooleanArg;
import org.rusherhack.core.command.argument.parser.impl.ColorArg;
import org.rusherhack.core.command.argument.parser.impl.DoubleArg;
import org.rusherhack.core.command.argument.parser.impl.EnumArg;
import org.rusherhack.core.command.argument.parser.impl.IntegerArg;
import org.rusherhack.core.command.argument.parser.impl.StringArg;
import org.rusherhack.core.command.argument.parser.impl.StringCapturerArg;
import org.rusherhack.core.setting.Setting;

public final class CommandProcessor implements ICommandProcessor {
   private final Map<Predicate<Class<?>>, IArg<?>> C_01B2;

   public CommandProcessor() {
      CommandProcessingSink.C_0573();
      Class<String> var10003 = String.class;
      Class<Integer> var10006 = Integer.class;
      super();
      this.C_01B2 = new HashMap<>();
      BooleanArg var8 = new BooleanArg();
      addArgumentParser(Boolean.class, var8);
      Class var10012 = boolean.class;
      BooleanArg var9 = new BooleanArg();
      addArgumentParser(var10012, var9);
      DoubleArg var10 = new DoubleArg();
      addArgumentParser((Class<?>)this, var10);
      Class var10011 = double.class;
      DoubleArg var11 = new DoubleArg();
      addArgumentParser(var10011, var11);
      IntegerArg var12 = new IntegerArg();
      addArgumentParser((Class<?>)this, var12);
      Class var10010 = int.class;
      IntegerArg var13 = new IntegerArg();
      addArgumentParser(var10010, var13);
      StringArg var14 = new StringArg();
      addArgumentParser(Double.class, var14);
      Predicate var10009 = Class::isEnum;
      EnumArg var15 = new EnumArg();
      addArgumentParser(var10009, var15);
      CommandProcessor var3 = this;
      Class<StringCapture> var18 = StringCapture.class;
      ColorArg var16 = new ColorArg();
      addArgumentParser(Color.class, var16);
      StringCapturerArg var17 = new StringCapturerArg();
      addArgumentParser((Class<?>)this, var17);
      if (var3 != null) {
         Setting.Ǭ(false);
      }
   }

   @Override
   public void addArgumentParser(Predicate<Class<?>> var1, IArg<?> var2) {
      IArg var3 = var2;
      Map.put(var1, var3);
   }

   @Override
   public void addArgumentParser(Class<?> var1, IArg<?> var2) {
      IArg var4 = var2;
      Class var3 = var1;
      Map.put(var1x -> lambda$addArgumentParser$0(var3, (Class)var1x), var4);
   }

   public CommandProcessingSink processCommand(CommandManager var1, String var2) {
      String var11 = var2;
      CommandProcessor var14 = this;
      CommandProcessingSink var13 = new CommandProcessingSink(var1, var14);
      int var10 = 3 >> 1;
      CommandUtils.processArguments(var11, (var10 != 0));
      Iterator var12 = List.iterator();

      while (Iterator.hasNext()) {
         String var5 = (String)Iterator.next();
         CommandProcessingSink.accept(var5);
      }

      return var13;
   }

   @Override
   public IArg<?> getArgumentParser(Class<?> var1) {
      CommandProcessingSink.C_0573();
      Set var10002 = Map.entrySet();
      Iterator var7 = Set.iterator();
      Set var4 = var10002;

      label19:
      while (Iterator.hasNext()) {
         Entry var6 = (Entry)Iterator.next();
         Object var10005 = Entry.getKey();

         do {
            var10005 = (Predicate)var10005;
            if (!Predicate.test(var1)) {
               continue label19;
            }
         } while (var4 != null);

         return (IArg<?>)Entry.getValue();
      }

      return null;
   }
}
