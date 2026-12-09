package org.rusherhack.client.api.utils.objects;

import com.mojang.authlib.GameProfile;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_640;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.system.IServerState;
import org.rusherhack.core.command.CommandUtils;

public class PlayerMessage {
   private final String Є;
   private final String қ;
   private static final Map e = new HashMap(13);

   public PlayerMessage(String var1, String var2) {
      String var3 = var2;
      PlayerMessage var4 = this;
      super();
      var4.қ = var1;
      var4.Є = var3;
   }

   public String getSender() {
      return this.қ;
   }

   public static String $(String var0) {
      String var5 = var0;
      int var10000 = 4 << 4 ^ 3 & 5;
      int var10001 = 2 ^ 5;
      int var10002 = (3 ^ 5) << 4 ^ 4 << (2 ^ 3);
      String var9;
      String var10003 = var9 = var5;
      int var10004 = String.length();
      int var10005 = (int)(new char[var10004]);
      boolean var10007 = true;
      Object var7;
      Object var13 = var7 = var10004 - (3 & 5);
      char[] var3 = (char[])var10005;
      String var6 = var10003;
      Object var10 = var13;
      int var4 = var10001;

      while (var10 >= 0) {
         var10 = var3;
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

   public static PlayerMessage parse(String var0, boolean var1) {
      String var4 = PlayerInput.Օ();
      String var5 = var0;
      if (var4 == null && var5 == null) {
         return new PlayerMessage(null, "");
      }

      String[] var10 = String.split(DrawMode.$("'"));
      String var6 = null;
      int var10001 = 3 ^ 3;
      boolean var10003 = true;
      int var7 = var10001;
      var10001 = 3 >> 2;
      var10003 = true;
      Object var8 = var10001;
      String var24 = 3 ^ 3;
      var10003 = true;
      String var9 = var24;

      String var10005;
      while (true) {
         String var31;
         int var10002 = var10.length;
         var10005 = true;
         label175:
         if (var24 < Math.min(var10002, 5)) {
            var0 = var10[var9];
            var24 = var5;
            String.indexOf(var0);
            String.substring(var0 + String.length());
            String var11 = String.trim();
            var10005 = var6;
            if (var4 != null) {
               break;
            }

            label192: {
               if (var4 == null) {
                  if (var6 != null) {
                     break label192;
                  }

                  var10005 = var0;
               }

               String var10006;
               var10006 = String.startsWith(CommandUtils.$("\u001d"));
               label164:
               if (var4 == null) {
                  if (var10006 != false) {
                     var10006 = var0;
                     int var10007 = String.endsWith(DrawMode.$("9"));
                     if (var4 != null) {
                        break label164;
                     }

                     if (var10007) {
                        var10007 = 2 ^ 3;
                        int var10009 = 2 ^ 3;
                        int var10010 = String.length();
                        int var10013 = 3 & 5;
                        var6 = String.substring((int)var0, var10010 - (3 & 5));
                        var5 = var11;
                        var31 = (String)var8;
                        break label175;
                     }
                  }

                  var10006 = (String)var1;
               }

               if (var10006 == false && Globals.mc.field_1724 != null) {
                  String var28 = CommandUtils.$("\u001b");
                  String var18 = "";
                  String var12 = String.replace(var28, var18);
                  RusherHackAPI.getServerState();
                  IServerState.getOnlinePlayers();
                  Iterator var13 = Collection.iterator();

                  label155:
                  while (Iterator.hasNext()) {
                     class_640 var10011 = (class_640)Iterator.next();
                     class_640.method_2966();
                     GameProfile.name();

                     while (String.equalsIgnoreCase(var12)) {
                        var6 = var12;
                        if (var4 == null) {
                           break label155;
                        }
                     }
                  }
               }
            }

            label193: {
               String var29 = String.contains(DrawMode.$("="));
               if (var4 == null) {
                  if (var29 == false) {
                     break label193;
                  }

                  var29 = var9;
               }

               label133:
               if (var4 == null) {
                  if (var29 > 0) {
                     var29 = var0;
                     boolean var10008 = String.equalsIgnoreCase(CommandUtils.$("V%H>Q(S>\u001b"));
                     if (var4 != null) {
                        break label133;
                     }

                     if (var10008) {
                        int var10012 = 3 >> 1;
                        String var22 = var10[var9 - (3 >> 1)];
                        var7 = 2 ^ 3;
                        var6 = var22;
                        break label193;
                     }
                  }

                  var29 = var0;
                  String.toLowerCase();
                  String.contains(DrawMode.$("plnwwau"));
               }

               label188: {
                  label125:
                  if (var4 == null) {
                     if (var29 != false) {
                        var29 = var0;
                        String var30 = CommandUtils.$("\u001b");
                        String var19 = "";
                        String.replace(var30, var19);
                        boolean var32 = String.equalsIgnoreCase(var6);
                        if (var4 != null) {
                           break label125;
                        }

                        if (!var32) {
                           var7 = 5 >> 2;
                           break label193;
                        }
                     }

                     var29 = var0;
                     if (var4 != null) {
                        break label188;
                     }

                     String.equalsIgnoreCase(DrawMode.$("ph"));
                  }

                  if (var29 == false) {
                     break label193;
                  }

                  var29 = var6;
               }

               if (var29 == null) {
                  var8 = 3 & 5;
               }
            }

            var31 = String.endsWith(CommandUtils.$("\u001b"));
            if (var4 != null) {
               continue;
            }

            if (var31 == 0) {
               var31 = ++var9;
               continue;
            }

            var5 = var11;
            var31 = (String)var8;
         }

         if (var31 == 0) {
            if (var7 != 0) {
               new PlayerMessage$Whisper();
               this(class_310.method_1548(), class_320.method_1676(), var5);
               return var6;
            }

            return new PlayerMessage(var6, var5);
         }

         class_310.method_1548();
         class_320.method_1676();
         break;
      }

      var9 = var10005;
      return new PlayerMessage$Whisper(var9, var6, var5);
   }

   public String getMessage() {
      return this.Є;
   }

   static {
      boolean var10000 = true;
   }

   private static class_151 a(class_151 var0) {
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
