package org.rusherhack.core.command.dispatch;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.rusherhack.client.impl.Á;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.command.ICommandSource;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.command.exceptions.UnknownCommandException;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.command.processing.CommandProcessingSink$MethodProcessor;
import org.rusherhack.core.command.processing.CommandProcessingSink$ProcessedCommand;
import org.rusherhack.core.command.processing.CommandProcessor;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.setting.Setting;

public final class StringCommandDispatcher implements ICommandDispatcher<String> {
   public final CommandManager commandManager;
   private static String ʤ;
   private static final long a = 11299600312549L;
   private static final Map d = new HashMap(13);

   public String dispatch(ICommandSource var1, String var2) {
      String var5 = Module_A8B988();
      String var13 = var2;
      StringCommandDispatcher var18 = this;
      if (String.isEmpty()) {
         throw new UnknownCommandException(CommandProcessingSink.$("4$\u0001=\bi\u0012&\u001c$\u0010'\u0015"));
      }

      CommandManager.getCommandProcessor();
      String var11 = var13;
      CommandProcessingSink var6 = CommandProcessor.processCommand(var18.commandManager, var11);
      if (!ICommandSource.validate(CommandProcessingSink.getCommandData())) {
         throw new ValidationException(Á.Ӿ("\u001e82w#8g9(#g?&!\"w725:.$4>(9g#(w\"/\"42#\"w3?.$g4(:*6)3"));
      }

      int var10006 = 3 ^ 3;
      boolean var10008 = true;
      CommandProcessingSink$ProcessedCommand var16;
      if (var5 == null && (var16 = CommandProcessingSink.finish((var10006 != 0))) == null) {
         throw new UnknownCommandException("Unknown command: " + var13);
      }

      CommandData var17 = CommandProcessingSink$ProcessedCommand.commandData();
      CommandProcessingSink$ProcessedCommand.methodData();
      Method var14 = CommandData$MethodData.method();
      Map var19 = CommandProcessingSink$ProcessedCommand.parsedArguments();

      Object var10011;
      try {
         Method.getReturnType();
         if (var5 == null) {
            if (Class.isAssignableFrom(String.class)) {
               CommandData.getCommand();
               return (String)Method.invoke(Map.values(), Collection.toArray());
            }

            CommandData.getCommand();
            Method.invoke(Map.values(), Collection.toArray());
         }

         var10011 = null;
      } catch (InvocationTargetException | IllegalAccessException var12) {
         Throwable var15;
         Throwable var10001 = var15 = ReflectiveOperationException.getCause();
         if (var5 == null) {
            if (!(var10001 instanceof CommandException)) {
               throw new DispatchException(
                  CommandProcessingSink.$("\u000f\u0010 \u001d,\u0015i\u0005&Q-\u0018:\u0001(\u0005*\u0019i\u0012&\u001c$\u0010'\u0015"), var12
               );
            }

            var10001 = var15;
         }

         throw (CommandException)var10001;
      }

      if (var5 != null) {
         Setting.Ǭ(!Setting.ResizeableWindowImpl3());
      }

      return (String)var10011;
   }

   public String execute(ICommandSource var1, String var2) {
      long var3 = a ^ 70383601338262L;
      String var5 = Module_A8B988();
      StringCommandDispatcher var9 = this;

      try {
         String var17 = var2;
         return dispatch(var1, var17);
      } catch (UnknownCommandException var24) {
         UnknownCommandException.getMessage();
         return var9.commandManager + " (Type " + CommandManager.getPrefix() + "help for a list of commands)";
      } catch (ValidationException var25) {
         return ValidationException.getMessage();
      } catch (CommandException var26) {
         Object var33 = new StringBuilder();
         this(CommandException.getMessage());
         Object var31 = var33;
         CommandProcessingSink var7;
         if (var5 == null && (var7 = CommandException.getContext()) == null) {
            return StringBuilder.toString();
         }

         String var38 = CommandProcessingSink.getCommandString();
         int var40 = 2 & 5;
         int var10007 = 1;
         int var18 = var40;
         List var8 = CommandUtils.processArguments(var38, (var18 != 0));
         CommandProcessingSink$MethodProcessor var28;
         if (var5 == null && (var28 = CommandProcessingSink.getCurrentEntry()) == null) {
            List.size();
         } else {
            CommandProcessingSink$MethodProcessor.getBaseDepth();
            var10007 = CommandProcessingSink$MethodProcessor.getParsedArguments() + LinkedHashMap.size();
            int var10010 = 3 & 5;
            var10007 += 3 & 5;
         }

         int var10 = var10007;
         StringBuilder.append(CommandProcessingSink.$("{C8\u0007!\u001c%sQ"));
         Object var10009 = 3 & 4;
         boolean var10011 = true;
         List var29 = (List)var10009;
         Object var45 = var29;

         while (true) {
            if (var45 > var10) {
               var10009 = CommandException.shouldPrintSyntax();
               break;
            }

            String var11;
            var45 = var11 = Á.Ӿ("\u001c:.$4>)0g6502:\"93\n");

            label88: {
               try {
                  var45 = var8;
                  var11 = (String)List.get((int)var29);
               } catch (IndexOutOfBoundsException var23) {
                  var33 = var29;
                  break label88;
               }

               var10009 = var29;
               if (var5 != null) {
                  break;
               }
            }

            label84: {
               if (var33 == var10) {
                  var33 = var31;
                  StringBuilder.append(CommandProcessingSink.$("QwOwQ"));
                  StringBuilder.append(var11);
                  StringBuilder.append(Á.Ӿ("w{k{w"));
                  if (var5 == null) {
                     break label84;
                  }
               }

               var33 = var31;
               StringBuilder.append(var11);
               StringBuilder.append(CommandProcessingSink.$("Q"));
            }

            var29++;
         }

         if (var10009 != 0) {
            StringBuilder var47 = StringBuilder.append(Á.Ӿ("M]"));
            StringBuilder.append(CommandProcessingSink.$("\u001c\"\b6\fKiQiQ"));
            CommandData var10014 = CommandProcessingSink.getCommandData();
            boolean var10016 = true;
            int var19;
            int var20 = var19 = 3 & 5;
            var29 = CommandUtils.generateSyntaxList(var10014, (var20 != 0), (var19 != 0));
            int var48 = 3 >> 2;
            var10016 = true;
            int var32 = var48;

            while (var29 < List.size()) {
               String var49 = (String)List.get(var32);
               if (var5 != null) {
                  return var47;
               }

               String var12 = var49;
               if (var5 == null) {
                  if (var32 != 0) {
                     StringBuilder.append(Á.Ӿ("M^N\u0018\u0015mgwgw"));
                  }

                  var32++;
                  StringBuilder.append(var12);
               }
            }
         }

         return StringBuilder.toString();
      } catch (Throwable var27) {
         int var10000 = 15129;
         long var10001 = 5543275378782277839L ^ var3;
         CommandProcessingSink.$(
            "0'Q,\u0003;\u001e;Q&\u0012*\u0004;\u0003,\u0015i\u0006!\u0018%\u0014i\u00141\u0014*\u0004=\u0018'\u0016iSl\u0002kQ*\u001e$\u001c(\u001f-KiT:_i2!\u0014*\u001ai\u0012&\u001f:\u001e%\u0014i\u0017&\u0003i\u001c&\u0003,Q \u001f/\u001e;\u001c(\u0005 \u001e'_"
         );
         int var10003 = 1;
         Object[] var34 = new Object[2];
         var10003 = true;
         var10003 = 3 >> 2;
         int var10005 = 1;
         var34[var10003] = var2;
         var10005 = 3 >> 1;
         ((Object[])(3 >> 1))[var27] = (int)Throwable.getMessage();
         Object[] var21 = var34;
         String var6 = String.format((String)var34, var21);
         CommandManager.getLogger();
         String var37 = Á.Ӿ("\u0002%585w0?.;4#g2?2$\"3>)0g,w*");
         int var10006 = 1;
         Object[] var10004 = new Object[2];
         var10006 = true;
         var10006 = 3 & 4;
         int var10008 = 1;
         var10004[var10006] = var2;
         var10008 = 3 & 5;
         var10004[3 & 5] = var27;
         Object[] var22 = var10004;
         ILog.error(var37, var22);
         return var6;
      }
   }

   public StringCommandDispatcher(CommandManager var1) {
      CommandManager var5 = var1;
      StringCommandDispatcher var6 = this;
      Module_A8B988();
      super();
      var6.commandManager = var5;
   }

   public static void Ĭ(String var0) {
      ʤ = var0;
   }

   public static String Module_A8B988() {
      return ʤ;
   }

   static {
      Ĭ((String)null);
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
