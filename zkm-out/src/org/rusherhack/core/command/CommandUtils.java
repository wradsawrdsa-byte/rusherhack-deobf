package org.rusherhack.core.command;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.IdentifierException;
import org.rusherhack.core.setting.Setting;

public final class CommandUtils {
   private static final Map d = new HashMap(13);

   public static List<String> processArguments(String var0, boolean var1) {
      String var6 = var0;
      AbstractCommand.member_01B5();
      String var11 = String.trim();
      ArrayList var9 = new ArrayList();
      String var4 = var6;
      StringBuilder var10 = new StringBuilder();
      int var12 = 3 & 4;
      int var10003 = 1;
      int var7 = var12;
      var12 = 3 & 4;
      var10003 = true;
      int var8 = var12;

      while (true) {
         if (!(var11 < String.length())) {
            var10003 = StringBuilder.isEmpty();
            break;
         }

         char var5;
         var10003 = var5 = String.charAt(var8);
         if (var4 != null) {
            break;
         }

         label121: {
            label131: {
               int var10004;
               label132: {
                  String var10005;
                  label133: {
                     label134: {
                        label116:
                        if (var4 == null) {
                           boolean var10006 = true;
                           if (var10003 != 34) {
                              var10003 = var5;
                              if (var4 != null) {
                                 break label116;
                              }

                              var10006 = true;
                              if (var5 != 8220) {
                                 var10004 = 8221;
                                 var10006 = true;
                                 var10005 = var4;
                                 if (var4 != null) {
                                    break label133;
                                 }

                                 if (var5 != 8221) {
                                    break label134;
                                 }
                              }
                           }

                           var10003 = var7;
                        }

                        label105: {
                           if (var4 == null) {
                              if (var10003 == 0) {
                                 var10003 = 2 ^ 3;
                                 int var17 = 2 ^ 3;
                                 break label105;
                              }

                              var10003 = 0;
                           }

                           boolean var16 = true;
                        }

                        var7 = var10003;
                        if (var4 != null) {
                           continue;
                        }

                        if (var1) {
                           break label121;
                        }

                        StringBuilder.append(var5);
                        if (var4 == null) {
                           break label121;
                        }
                     }

                     var10004 = var5;
                     if (var4 != null) {
                        break label132;
                     }

                     var10005 = 32;
                     boolean var10007 = true;
                  }

                  if (var10004 != var10005) {
                     break label131;
                  }

                  var10004 = var7;
               }

               if (var4 == null) {
                  if (var10004 != 0) {
                     break label131;
                  }

                  List.add(StringBuilder.toString());
                  int var10008 = 3 ^ 3;
                  boolean var10010 = true;
                  StringBuilder.setLength(var10008);
               }

               if (var4 == null) {
                  break label121;
               }
            }

            StringBuilder.append(var5);
         }

         var8++;
      }

      if (var4 == null && var10003 == 0) {
         List.add(StringBuilder.toString());
      }

      if (Setting.member_0509()) {
         AbstractCommand.member_0224(new String[3]);
      }

      return var9;
   }

   public static List<String> generateSyntaxList(CommandData var0, boolean var1, boolean var2) {
      boolean var12 = var2;
      CommandData var13 = var0;
      boolean var10005 = true;
      int var9 = 99;
      boolean var10 = var12;
      boolean var11 = var1;
      return generateSyntaxList(var13, var11, var10, var9);
   }

   public static List<String> generateSyntaxList(CommandData var0, boolean var1, boolean var2, int var3) {
      int var14 = var3;
      CommandData var15 = var0;
      int var10004 = 5 >> 3;
      boolean var10006 = true;
      int var10 = var10004;
      int var11 = var14;
      boolean var12 = var2;
      boolean var13 = var1;
      return member_00E2(var15, var13, var12, var11, var10);
   }

   private static List<String> member_00E2(CommandData var0, boolean var1, boolean var2, int var3, int var4) {
      String[] var10000 = AbstractCommand.member_01B5();
      ArrayList var8 = new ArrayList();
      String[] var7 = var10000;
      CommandData.getMethods();
      Iterator var22 = List.iterator();

      while (true) {
         Iterator var10004;
         label74: {
            label70: {
               if (Iterator.hasNext()) {
                  CommandData$MethodData var10 = (CommandData$MethodData)Iterator.next();
                  StringBuilder var11 = new StringBuilder();
                  if (var7 != null) {
                     break label74;
                  }

                  var10004 = (Iterator)var2;
                  if (var7 == null) {
                     if (var2 != false) {
                        while (CommandData.getParent() != null) {
                           int var10006 = 5 >> 3;
                           boolean var10008 = true;
                           StringBuilder.insert((int)CommandData.getParent(), CommandData.getName() + " ");
                           CommandData var12 = CommandData.getParent();
                           if (var7 != null) {
                              break label70;
                           }
                        }

                        StringBuilder.append(CommandData.getName());
                     }

                     CommandData$MethodData.arguments();
                     StringBuilder var21 = var11;
                     List.forEach(var1x -> lambda$generateSyntaxList$0(var21, (CommandData$ArgumentData)var1x));
                     break label74;
                  }
               }

               if (var7 == null) {
                  if (var10004 == false) {
                     break;
                  }

                  var10004 = (Iterator)var4;
               }

               if (!(var10004 < var3)) {
                  break;
               }
            }

            CommandData.getSubCommands();
            Iterator var23 = List.iterator();

            while (Iterator.hasNext()) {
               CommandData var24 = (CommandData)Iterator.next();
               boolean var10012 = true;
               int var10011 = 5 >> 2;
               int var10013 = 5 >> 2;
               int var10017 = 4 ^ 5;
               int var17 = var4 + (4 ^ 5);
               int var18 = var3;
               int var19 = var10011;
               int var20 = var10013;
               List.addAll(member_00E2(var24, (var20 != 0), (var19 != 0), var18, var17));
            }

            return var8;
         }

         var10004 = var22;
         List.add(StringBuilder.toString());
      }

      return var8;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = (2 ^ 5) << 4 ^ 4 << (4 ^ 5);
      int var10001 = 4 << 3 ^ 5 >> 2;
      int var10002 = 4 << 4 ^ 3 << 2 ^ 2 ^ 3;
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var12 = var7 = var10004 - (5 >> 2);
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

   static {
      boolean var10000 = false;
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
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
