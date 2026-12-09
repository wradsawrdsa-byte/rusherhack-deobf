package org.rusherhack.core.command.processing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
import java.util.function.Consumer;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.command.CommandData;
import org.rusherhack.core.command.CommandData$MethodData;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.exceptions.BadSyntaxException;
import org.rusherhack.core.command.exceptions.UnknownCommandException;
import org.rusherhack.core.setting.Setting;

public final class CommandProcessingSink implements Consumer<String> {
   public StringBuilder inputBuffer;
   public final StringJoiner commandString;
   public LinkedHashMap<CommandData, HashSet<CommandProcessingSink$MethodProcessor>> candidates;
   public final CommandProcessor commandProcessor;
   public CommandData commandData;
   private CommandProcessingSink$MethodProcessor DataOutputImpl;
   public final CommandManager commandManager;
   public ArrayList<String> arguments;
   private static Setting[] Rusherhack$131;
   private static final Map d = new HashMap(13);

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (2 ^ 5) << 3 ^ 2;
      int var10001 = (2 ^ 5) << 4 ^ 2 ^ 3;
      int var10002 = 4 << 4 ^ 2 << 2 ^ 3 & 5;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (4 ^ 5);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      var10001 = (int)var12;
      int var4 = var10002;

      while (var10001 >= 0) {
         var10001 = (int)var3;
         var10002 = (int)var7;
         var10004 = String.charAt((int)var7);
         var7--;
         ((Object[])var10002)[var9] = (char)(var10004 ^ var4);
         if (var7 < 0) {
            break;
         }

         var10004 = (int)(var7--);
         ((Object[])var10004)[var9] = (char)(String.charAt(var10004) ^ var6);
      }

      return new String(var3);
   }

   public void accept(String var1) {
      Setting[] var4 = C_0573();
      CommandProcessingSink var5 = this;
      Object var10001 = var5.commandString;
      StringJoiner.add(var1);
      if (var4 == null) {
         var10001 = ((CommandProcessingSink)var10001).inputBuffer;
         if (!StringBuilder.isEmpty()) {
            StringBuilder.append(PlayerInput.$("\u001d"));
         }

         StringBuilder.append(var1);
      }

      CommandData var15 = var4 == null && ((CommandProcessingSink)var10001).commandData == null
         ? CommandManager.getCommandData(StringBuilder.toString())
         : CommandData.findSubCommand(StringBuilder.toString());
      CommandData var7 = var5.commandData;
      CommandData var16 = var15;
      if (var4 == null) {
         if (var15 != null) {
            StringBuilder var13 = new StringBuilder();
            var5.inputBuffer = var13;
            if (var4 == null) {
               if (var5.commandData == null) {
                  ArrayList.clear();
               }

               CommandData var14 = var15;
               var5.commandData = var14;
               LinkedHashMap.put(var15, new LinkedHashSet());
            }

            CommandData.getMethods();
            Iterator var6 = List.iterator();

            while (Iterator.hasNext()) {
               CommandData$MethodData var8 = (CommandData$MethodData)Iterator.next();
               HashSet var10008 = (HashSet)LinkedHashMap.get(var15);
               HashSet.add(new CommandProcessingSink$MethodProcessor(var5, var15, var8));
               if (var4 != null) {
                  return;
               }
            }
         }

         var16 = var7;
      }

      if (var16 != null) {
         ArrayList.add(var1);
      }
   }

   public CommandData getCommandData() {
      return this.commandData;
   }

   public String getCommandString() {
      return StringJoiner.toString();
   }

   public CommandProcessingSink$MethodProcessor getCurrentEntry() {
      return this.DataOutputImpl;
   }

   public List<String> getArguments() {
      return this.arguments;
   }

   public CommandProcessingSink$ProcessedCommand finish(boolean var1) {
      Setting[] var4 = C_0573();
      CommandProcessingSink var5 = this;
      if (var5.commandData == null) {
         UnknownCommandException var10001 = new UnknownCommandException();
         this("Unknown command: " + StringBuilder.toString());
         throw var10001;
      }

      CommandProcessingSink$MethodProcessor var9 = null;
      Object var10000 = 2 & 5;
      boolean var10002 = true;
      Object var10 = var10000;
      LinkedHashMap.keySet();
      Iterator var7 = Set.iterator();

      Object var10003;
      label167:
      while (true) {
         if (Iterator.hasNext()) {
            var10003 = var7;
            Object var10004 = Iterator.next();

            label163:
            while (true) {
               CommandData var8 = (CommandData)var10004;
               var10004 = var5.candidates;
               HashSet var10005 = (HashSet)LinkedHashMap.get(var8);
               Iterator var22 = HashSet.iterator();

               while (true) {
                  Object var12;
                  CommandProcessingSink$MethodProcessor var28;
                  label159:
                  while (true) {
                     var28 = Iterator.hasNext();

                     while (true) {
                        if (var28 == 0) {
                           continue label167;
                        }

                        var20 = (CommandProcessingSink$MethodProcessor)Iterator.next();
                        CommandProcessingSink$MethodProcessor var17 = var20;
                        var5.DataOutputImpl = var17;
                        ArrayList.subList((int)var5.arguments, ArrayList.size());
                        int var10011 = 2 & 5;
                        boolean var10013 = true;
                        String[] var29 = new String[var10011];
                        var10013 = true;
                        String[] var6 = List.toArray(var29);
                        Exception var11 = 3 & 5;

                        label173: {
                           try {
                              CommandProcessingSink$MethodProcessor.process(var6);
                           } catch (Exception var19) {
                              var10000 = var19 instanceof BadSyntaxException;
                              if (var4 == null) {
                                 if (var10000 == false) {
                                    break label173;
                                 }

                                 var10000 = var19;
                                 Exception.getMessage();
                                 String.contains(PlayerMessage.$("'\r6"));
                              }

                              if (var4 == null) {
                                 if (var10000 == false) {
                                    break label173;
                                 }

                                 var10000 = 3 & 4;
                                 var10002 = true;
                              }

                              var11 = (Exception)var10000;
                              break label173;
                           }

                           if (var4 != null) {
                              continue label163;
                           }

                           if (var4 != null) {
                              break label167;
                           }
                        }

                        CommandProcessingSink$MethodProcessor.getParsedArguments();
                        LinkedHashMap.size();
                        var10003 = var20;
                        var10004 = CommandProcessingSink$MethodProcessor.getMethodData();
                        List var25 = CommandData$MethodData.arguments();
                        int var10006 = List.size();
                        if (var4 == null) {
                           if (var25 == var10006) {
                              var25 = 3 & 5;
                              int var27 = 3 & 5;
                           } else {
                              var25 = false;
                              boolean var26 = true;
                           }
                        }

                        List var21 = var25;
                        var12 = CommandProcessingSink$MethodProcessor.getParsedArguments() + LinkedHashMap.size();
                        if (var20 == null) {
                           break;
                        }

                        label153: {
                           label175: {
                              label176: {
                                 var28 = var11;
                                 if (var4 == null) {
                                    if (var11 == false) {
                                       var28 = (CommandProcessingSink$MethodProcessor)var1;
                                       if (var4 != null) {
                                          break label176;
                                       }

                                       if (var1 == false) {
                                          var28 = (CommandProcessingSink$MethodProcessor)var12;
                                          break label176;
                                       }
                                    }

                                    var28 = (CommandProcessingSink$MethodProcessor)var12;
                                 }

                                 if (var4 != null) {
                                    break label153;
                                 }

                                 if (var28 >= var10) {
                                    var28 = var20;
                                    break label159;
                                 }
                                 break label175;
                              }

                              if (var4 != null) {
                                 break label153;
                              }

                              if (var28 > var10) {
                                 break;
                              }
                           }

                           var28 = var21;
                        }

                        if (var4 == null) {
                           if (var28 == 0) {
                              continue label159;
                           }
                           break;
                        }
                     }

                     var28 = var20;
                     break;
                  }

                  var9 = var28;
                  var10 = var12;
                  if (var4 != null) {
                     break label163;
                  }
               }
            }
         }

         CommandProcessingSink$MethodProcessor var18 = var9;
         var5.DataOutputImpl = var18;
         var10003 = var9;
         break;
      }

      if (var4 == null) {
         if (var10003 == null) {
            throw new BadSyntaxException(PlayerInput.$("<S\u0003\\\u0019T\u0011\u001d\u0006D\u001bI\u0014E"), var5);
         }

         var10003 = var9;
      }

      if (var4 == null && ((CommandProcessingSink$MethodProcessor)var10003).Õ != null) {
         throw var9.Õ;
      } else {
         return CommandProcessingSink$MethodProcessor.processed();
      }
   }

   public CommandProcessingSink(CommandManager var1, CommandProcessor var2) {
      CommandProcessor var14 = var2;
      CommandProcessingSink var15 = this;
      C_0573();
      super();
      Object var10 = null;
      var15.commandData = (CommandData)var10;
      var15.commandString = new StringJoiner(PlayerMessage.$("a"));
      StringBuilder var11 = new StringBuilder();
      var15.inputBuffer = var11;
      ArrayList var12 = new ArrayList();
      var15.arguments = var12;
      LinkedHashMap var13 = new LinkedHashMap();
      var15.candidates = var13;
      var15.commandManager = var1;
      var15.commandProcessor = var14;
   }

   public static void з(Setting[] var0) {
      Rusherhack$131 = var0;
   }

   public static Setting[] C_0573() {
      return Rusherhack$131;
   }

   static {
      з((Setting[])null);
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
