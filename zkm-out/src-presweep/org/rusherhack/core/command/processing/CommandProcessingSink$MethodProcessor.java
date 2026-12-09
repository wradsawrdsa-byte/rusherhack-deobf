package org.rusherhack.core.command.processing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$ArgumentData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.core.command.argument.parser.IArg;
import org.rusherhack.core.command.exceptions.ArgumentException;
import org.rusherhack.core.command.exceptions.BadSyntaxException;
import org.rusherhack.core.command.exceptions.CommandException;
import org.rusherhack.core.command.exceptions.UnknownArgumentTypeException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class CommandProcessingSink$MethodProcessor {
   private final CommandData$MethodData Rusherhack$101;
   public final int Module_0FEF57;
   private final CommandData Ư;
   private final LinkedHashMap<CommandData$ArgumentData, Object> ϰ;
   public CommandException Õ;
   private static final Map d = new HashMap(13);

   public void process(String... var1) {
      Setting[] var4 = CommandProcessingSink.C_0573();
      CommandProcessingSink$MethodProcessor var6 = this;

      try {
         int var10001 = 3 ^ 3;
         LinkedHashMap var10002 = var6.ϰ;
         LinkedHashMap.clear();
         boolean var10004 = true;
         LinkedHashMap var12 = var10002;
         CommandData$MethodData.arguments();
         Iterator var28 = List.iterator();

         int var10006;
         label132:
         while (true) {
            Iterator var35 = Iterator.hasNext();

            while (var35 != false) {
               var35 = var28;
               CommandData$ArgumentData var7 = (CommandData$ArgumentData)Iterator.next();
               var10006 = CommandData$ArgumentData.optional();
               if (var4 != null) {
                  break label132;
               }

               if (var4 == null) {
                  if (var10006 == 0) {
                     var12++;
                  }
                  continue label132;
               }
            }

            var10004 = false;
            var10006 = 1;
            break;
         }

         int var29 = var10006;
         CommandData$MethodData.arguments();
         Iterator var30 = List.iterator();

         while (true) {
            if (!Iterator.hasNext()) {
               if (var29 < var1.length) {
                  String var10011 = RusherhackImpl31.p("\u001e-%b'#$;j#8%?//,>1jjo1fb/::')6/&jg9k");
                  int var42 = 1;
                  Object[] var10012 = new Object[2];
                  var42 = true;
                  var42 = 3 ^ 3;
                  int var45 = 1;
                  var10012[var42] = var1.length + var6.Module_0FEF57;
                  var45 = 5 >> 2;
                  var10012[5 >> 2] = var12 + var6.Module_0FEF57;
                  Object[] var24 = var10012;
                  throw new BadSyntaxException(String.format(var10011, var24), var6.this$0);
               }
               break;
            }

            CommandData$ArgumentData var8 = (CommandData$ArgumentData)Iterator.next();
            Class var9 = CommandData$ArgumentData.type();
            int var10 = CommandData$ArgumentData.optional();
            Object var11 = null;

            try {
               label140: {
                  if (var4 != null) {
                     break;
                  }

                  IArg var5;
                  if (var4 == null && (var5 = CommandProcessor.getArgumentParser(var9)) == null) {
                     UnknownArgumentTypeException var41 = new UnknownArgumentTypeException();
                     String var10015 = Pair.$("|&B&F?GhH:N=D-G<\t<P8Lr\tj\f;\u000b");
                     int var10018 = 3 >> 1;
                     Object[] var10016 = new Object[3 >> 1];
                     int var47 = 1;
                     var47 = 3 ^ 3;
                     boolean var10020 = true;
                     ((Object[])var47)[var9] = (int)Class.getName();
                     Object[] var17 = var10016;
                     this(String.format((String)var10016, var17));
                     throw var41;
                  }

                  label96: {
                     int var10014 = IArg.captureRemaining();
                     if (var4 == null) {
                        if (var10014 == 0) {
                           break label96;
                        }

                        var10014 = var29;
                     }

                     if (var10014 < var1.length) {
                        String var40 = RusherhackImpl31.p("b");
                        int var18 = var1.length;
                        int var19 = var29;
                        CharSequence[] var20 = Arrays.copyOfRange(var1, var19, var18);
                        String var31 = String.join(var40, var20);
                        String var21 = var31;
                        var11 = IArg.parse(var6.this$0, var21);
                        var29 = var1.length;
                        break label140;
                     }
                  }

                  String var32 = var1[var29];
                  String var22 = var32;
                  var11 = IArg.parse(var6.this$0, var22);
                  var29++;
               }
            } catch (ArgumentException | IndexOutOfBoundsException var26) {
               label149: {
                  int var10000;
                  var10000 = var10;
                  label113:
                  if (var4 == null) {
                     if (var10 != 0) {
                        var10000 = var26 instanceof ArgumentException;
                        if (var4 == null) {
                           if (var10000 == 0) {
                              break label149;
                           }

                           var10000 = var29;
                        }

                        if (var4 != null) {
                           break label113;
                        }

                        if (!(var10000 >= var12)) {
                           break label149;
                        }
                     }

                     if (var4 != null) {
                        throw var26;
                     }

                     var10000 = var26 instanceof IndexOutOfBoundsException;
                  }

                  if (var10000 != 0) {
                     String var34 = Pair.$("}'FhO-^hH:N=D-G<Zh\u0001mZd\t-Q8L+]-Mh\f;\u0000");
                     int var10005 = 1;
                     Object[] var10003 = new Object[2];
                     var10005 = true;
                     var10005 = 3 & 4;
                     int var10007 = 1;
                     var10003[var10005] = var1.length + var6.Module_0FEF57;
                     var10007 = 2 ^ 3;
                     var10003[2 ^ 3] = var12 + var6.Module_0FEF57;
                     Object[] var23 = var10003;
                     throw new BadSyntaxException(String.format(var34, var23), var6.this$0);
                  }

                  throw var26;
               }
            }

            LinkedHashMap.put(var8, var10 != 0 ? Optional.ofNullable(var11) : var11);
         }
      } catch (CommandException var27) {
         var6.Õ = var27;
         CommandException.setContext(var6.this$0);
         throw var27;
      }
   }

   public CommandProcessingSink$MethodProcessor(CommandProcessingSink var1, CommandData var2, CommandData$MethodData var3) {
      Setting[] var6 = CommandProcessingSink.C_0573();
      CommandData var12 = var2;
      CommandProcessingSink$MethodProcessor var14 = this;
      int var10001 = 5 >> 3;
      var14.this$0 = var1;
      super();
      var14.ϰ = new LinkedHashMap<>();
      Object var11 = null;
      var14.Õ = (CommandException)var11;
      var14.Ư = var12;
      var14.Rusherhack$101 = var3;
      boolean var10003 = true;
      int var13 = var10001;

      while (true) {
         if (CommandData.getParent() == null) {
            var14.Module_0FEF57 = var13;
            break;
         }

         if (var6 != null) {
            break;
         }

         CommandData.getParent();
         var13++;
      }
   }

   public LinkedHashMap<CommandData$ArgumentData, Object> getParsedArguments() {
      return this.ϰ;
   }

   public CommandProcessingSink$ProcessedCommand processed() {
      return new CommandProcessingSink$ProcessedCommand(this.Ư, this.Rusherhack$101, this.ϰ);
   }

   public int getBaseDepth() {
      return this.Module_0FEF57;
   }

   public CommandException getError() {
      return this.Õ;
   }

   public CommandData$MethodData getMethodData() {
      return this.Rusherhack$101;
   }

   public CommandData getCommandData() {
      return this.Ư;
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
