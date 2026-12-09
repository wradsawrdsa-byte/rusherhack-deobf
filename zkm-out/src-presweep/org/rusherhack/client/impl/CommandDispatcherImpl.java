package org.rusherhack.client.impl;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_2558.class_10609;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.ICommandSource;
import org.rusherhack.core.command.dispatch.ICommandDispatcher;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.command.exceptions.UnknownCommandException;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.command.processing.CommandProcessingSink$MethodProcessor;
import org.rusherhack.core.command.processing.CommandProcessingSink$ProcessedCommand;
import org.rusherhack.core.command.processing.CommandProcessor;
import org.rusherhack.core.logging.ILog;

public final class CommandDispatcherImpl implements ICommandDispatcher {
   private final CommandManager У;
   public static final class_2583 BooleanSetting$2 = class_2583.method_10977(class_124.field_1061);
   private static final long a = 124803449131649L;
   private static final Map d = new HashMap(13);

   @Override
   public Object dispatch(ICommandSource var1, String var2) {
      String var10 = var2;
      String var9 = var10;
      return Ů(var1, var9);
   }

   public class_2561 Ů(ICommandSource var1, String var2) {
      int[] var5 = Ӹ.ś();
      String var14 = var2;
      CommandDispatcherImpl var19 = this;
      if (String.isEmpty()) {
         throw new UnknownCommandException(PlayerMessage.$("\u0004\u00051\u001c8H\"\u0007,\u0005 \u0006%"));
      }

      CommandManager.getCommandProcessor();
      String var12 = var14;
      CommandProcessingSink var6 = CommandProcessor.processCommand(var19.У, var12);
      if (!ICommandSource.validate(CommandProcessingSink.getCommandData())) {
         throw new ValidationException(
            PlayerInput.$(
               ",R\u0000\u001d\u0011RUS\u001aIUU\u0014K\u0010\u001d\u0005X\u0007P\u001cN\u0006T\u001aSUI\u001a\u001d\u0010E\u0010^\u0000I\u0010\u001d\u0001U\u001cNU^\u001aP\u0018\\\u001bY"
            )
         );
      }

      int var10006 = 3 >> 2;
      boolean var10008 = true;
      CommandProcessingSink$ProcessedCommand var16;
      if (var5 == null && (var16 = CommandProcessingSink.finish((var10006 != 0))) == null) {
         throw new UnknownCommandException("Unknown command: " + var14);
      }

      CommandData var17 = CommandProcessingSink$ProcessedCommand.commandData();
      CommandProcessingSink$ProcessedCommand.methodData();
      Method var15 = CommandData$MethodData.method();
      Map var20 = CommandProcessingSink$ProcessedCommand.parsedArguments();

      try {
         Method.getReturnType();
         Method var10012 = Class.isAssignableFrom(String.class);
         if (var5 == null) {
            if (var10012 != false) {
               CommandData.getCommand();
               String var7;
               String var10016 = var7 = (String)Method.invoke(Map.values(), Collection.toArray());
               if (var5 == null) {
                  if (var10016 == null) {
                     return null;
                  }

                  var10016 = var7;
               }

               return class_2561.method_43470(var10016);
            }

            var10012 = var15;
            Method.getReturnType();
            if (var5 != null) {
               return null;
            }

            Class.isAssignableFrom(class_2561.class);
         }

         if (var10012 != false) {
            CommandData.getCommand();
            return (class_2561)Method.invoke(Map.values(), Collection.toArray());
         } else {
            CommandData.getCommand();
            Method.invoke(Map.values(), Collection.toArray());
            return null;
         }
      } catch (InvocationTargetException | IllegalAccessException var13) {
         Throwable var18;
         Throwable var10001 = var18 = ReflectiveOperationException.getCause();
         if (var5 == null) {
            if (!(var10001 instanceof CommandException)) {
               throw new DispatchException(PlayerMessage.$(". \u0001-\r%H5\u0007a\f(\u001b1\t5\u000b)H\"\u0007,\u0005 \u0006%"), var13);
            }

            var10001 = var18;
         }

         throw (CommandException)var10001;
      }
   }

   @Override
   public Object execute(ICommandSource var1, String var2) {
      String var10 = var2;
      String var9 = var10;
      return Rusherhack$284(var1, var9);
   }

   public class_2561 Rusherhack$284(ICommandSource var1, String var2) {
      long var3 = a ^ 104986084726518L;
      int[] var5 = Ӹ.ś();
      CommandDispatcherImpl var6 = this;

      try {
         String var17 = var2;
         return Ů(var1, var17);
      } catch (UnknownCommandException var25) {
         UnknownCommandException.getMessage();
         return class_2561.method_43470(var6.У + " (Type " + CommandManager.getPrefix() + "help for a list of commands)");
      } catch (ValidationException var26) {
         class_2561.method_43470(ValidationException.getMessage());
         return class_5250.method_27696(BooleanSetting$2);
      } catch (CommandException var27) {
         Object var37 = class_2561.method_43473();
         class_2561.method_43470(CommandException.getMessage());
         class_5250 var34 = class_5250.method_10852(class_5250.method_27696(BooleanSetting$2));
         CommandProcessingSink var7;
         if (var5 == null && (var7 = CommandException.getContext()) == null) {
            return var34;
         }

         String var45 = CommandProcessingSink.getCommandString();
         int var10007 = 3 >> 2;
         int var10009 = 1;
         int var18 = var10007;
         List var8 = CommandUtils.processArguments(var45, (var18 != 0));
         CommandProcessingSink$MethodProcessor var29;
         if (var5 == null && (var29 = CommandProcessingSink.getCurrentEntry()) == null) {
            List.size();
         } else {
            CommandProcessingSink$MethodProcessor.getBaseDepth();
            var10009 = CommandProcessingSink$MethodProcessor.getParsedArguments() + LinkedHashMap.size();
            int var10012 = 3 >> 1;
            var10009 += 3 >> 1;
         }

         int var10 = var10009;
         class_5250.method_27693(PlayerInput.$("7\u007ft;m iO\u001d"));
         Object var10011 = 3 & 4;
         boolean var10013 = true;
         List var30 = (List)var10011;
         Object var10010 = var30;

         while (true) {
            if (var10010 > var10) {
               var10011 = CommandException.shouldPrintSyntax();
               break;
            }

            String var11;
            var10010 = var11 = PlayerMessage.$("3,\u00012\u001b(\u0006&H \u001a&\u001d,\r/\u001c\u001c");

            label117: {
               try {
                  var10010 = var8;
                  var11 = (String)List.get((int)var30);
               } catch (IndexOutOfBoundsException var24) {
                  var37 = var30;
                  break label117;
               }

               var10011 = var30;
               if (var5 != null) {
                  break;
               }
            }

            label113: {
               if (var37 == var10) {
                  var37 = var34;
                  class_2561.method_43470(var11);
                  class_5250.method_10852(class_5250.method_27696(BooleanSetting$2));
                  class_5250.method_27693(PlayerInput.$("\u001d"));
                  if (var5 == null) {
                     break label113;
                  }
               }

               var37 = var34;
               class_5250.method_27693(var11);
               class_5250.method_27693(PlayerMessage.$("a"));
            }

            var30++;
         }

         if (var10011 != 0) {
            class_5250.method_27693(PlayerInput.$("\u007f7"));
            class_5250.method_27693(PlayerMessage.$("=\u0012)\u0006-{HaHa"));
            CommandData var10016 = CommandProcessingSink.getCommandData();
            int var10018 = 1;
            var10018 = true;
            int var19;
            int var20;
            int var21 = var20 = var19 = 4 ^ 5;
            var30 = CommandUtils.generateSyntaxList(var10016, (var21 != 0), (var20 != 0), var19);
            StringJoiner var36 = new StringJoiner(PlayerInput.$("7"));
            int var10014 = 32365;
            List.forEach(var36::add);
            long var49 = 5581685235078891008L ^ var3;
            class_2561.method_43470(PlayerMessage.$("\u001a\u000b-\u0001\"\u0003a\u000e.\u001aa\u000e4\u0004-H-\u00012\u001c\u001c"));
            class_5250 var12 = class_5250.method_27696(class_2583.method_10958(new class_10609("rusherhack.chat:" + var36)));
            var10018 = List.size();
            int var10019 = 12;
            boolean var10021 = true;
            if (var5 == null) {
               if (var10018 > 12) {
                  var10018 = 5 >> 2;
                  int var10020 = 5 >> 2;
               } else {
                  var10018 = 0;
                  boolean var53 = true;
               }
            }

            int var32 = var10018;
            var10018 = 3 >> 2;
            int var54 = 1;
            int var33 = var10018;

            while (true) {
               var54 = List.size();
               boolean var10023 = true;
               if (!(var30 < Math.min(var54, 12))) {
                  break;
               }

               String var35 = (String)List.get(var33);
               var54 = var33;
               if (var5 == null) {
                  if (var33 != 0) {
                     class_5250.method_27693(PlayerInput.$("\u007f4|r'\u0007U\u001dU\u001d"));
                  }

                  var54 = var32;
               }

               label92: {
                  label91: {
                     if (var5 == null) {
                        if (var54 == 0) {
                           break label91;
                        }

                        var54 = var33;
                     }

                     var10023 = true;
                     if (var54 == 11) {
                        class_5250.method_10852(var12);
                        if (var5 == null) {
                           break label92;
                        }
                     }
                  }

                  class_5250.method_27693(var35);
               }

               var33++;
            }
         }

         return var34;
      } catch (Throwable var28) {
         int var10000 = 23619;
         long var10001 = 4266263901988725805L ^ var3;
         PlayerMessage.$(
            "\u0000\u0006a\r3\u001a.\u001aa\u0007\"\u000b4\u001a3\r%H6\u0000(\u0004$H$\u0010$\u000b4\u001c(\u0006&HcM2Ja\u000b.\u0005,\t/\f{Hd\u001boH\u0002\u0000$\u000b*H\"\u0007/\u001b.\u0004$H'\u00073H,\u00073\ra\u0001/\u000e.\u001a,\t5\u0001.\u0006o"
         );
         int var10003 = 1;
         Object[] var38 = new Object[2];
         var10003 = true;
         var10003 = 2 & 5;
         int var10005 = 1;
         var38[var10003] = var2;
         var10005 = 5 >> 2;
         ((Object[])(5 >> 2))[var28] = (int)Throwable.getMessage();
         Object[] var22 = var38;
         String var9 = String.format((String)var38, var22);
         CommandManager.getLogger();
         String var41 = PlayerInput.$("0O\u0007R\u0007\u001d\u0002U\u001cQ\u0006IUX\rX\u0016H\u0001T\u001bZUFE@");
         int var10006 = 1;
         Object[] var10004 = new Object[2];
         var10006 = true;
         var10006 = 3 & 4;
         int var10008 = 1;
         var10004[var10006] = var2;
         var10008 = 2 ^ 3;
         var10004[2 ^ 3] = var28;
         Object[] var23 = var10004;
         ILog.error(var41, var23);
         class_2561.method_43470(var9);
         return class_5250.method_27696(BooleanSetting$2);
      }
   }

   public CommandDispatcherImpl(CommandManager var1) {
      CommandManager var2 = var1;
      CommandDispatcherImpl var3 = this;
      super();
      var3.У = var2;
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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
