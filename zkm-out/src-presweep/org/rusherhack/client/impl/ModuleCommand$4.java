package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import net.minecraft.class_124;
import net.minecraft.class_151;
import net.minecraft.class_243;
import net.minecraft.class_746;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.system.waypoint.Waypoint;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.CommandException;

public final class ModuleCommand$4 extends ModuleCommand {
   private static final long d = 88301044274933L;
   private static final Map o = new HashMap(13);

   @Override
   public boolean isHidden() {
      int var10000 = 2 & 5;
      boolean var10002 = true;
      return (var10000 != 0);
   }

   @CommandExecutor(subCommand = {"remove", "delete", "del", "rm"})
   @CommandExecutor$Argument("name")
   private String C_04E7(String var1) {
      Ɛ.C_02B0();
      C_023F var10001 = C_023F.ѣ;
      String var14 = C_023F.getServerIP();
      C_023F var4 = var10001;
      org.rusherhack.client.RusherhackImpl49.Ǿ();
      Է.getWaypoints();
      String var13 = var1;
      String var12 = var14;
      boolean var15;
      boolean var10004 = var15 = List.removeIf(var2 -> lambda$removeWaypoint$0(var12, var13, (Waypoint)var2));
      if (var4 != null) {
         if (var10004) {
            org.rusherhack.client.RusherhackImpl49.Ǿ();
            Է.Module_03F45A();
         }

         var10004 = var15;
      }

      if (var10004) {
         String var17 = ContextAction.$("{\u0014D\u001e_\u0014MQH\u001dEQ^\u0010P\u0001F\u0018G\u0005ZQ^\u0018]\u0019\t\u0005A\u0014\t\u001fH\u001cLQ\u000bTZS");
         int var21 = 2 ^ 3;
         Object[] var18 = new Object[2 ^ 3];
         int var22 = 1;
         var22 = 5 >> 3;
         boolean var24 = true;
         var18[var22] = var1;
         Object[] var10 = var18;
         return String.format(var17, var10);
      } else {
         String var16 = ItemUtils.$(
            "1Y\u0007Z\u0016\u0016\u001cY\u0006\u0016\u0014_\u001cRRW\u001cORA\u0013O\u0002Y\u001bX\u0006ERA\u001bB\u001a\u0016\u0006^\u0017\u0016\u001cW\u001fSR\u0014WEP"
         );
         int var10007 = 3 & 5;
         Object[] var10005 = new Object[3 & 5];
         int var19 = 1;
         var19 = 3 & 4;
         boolean var10009 = true;
         var10005[var19] = var1;
         Object[] var11 = var10005;
         return String.format(var16, var11);
      }
   }

   @CommandExecutor(subCommand = "add")
   @CommandExecutor$Argument({"name", "x", "z", "dimension", "server"})
   public String ConfigManagerImpl(String var1, double var2, double var4, Optional<Dimension> var6, Optional<String> var7) {
      Optional var22 = var7;
      if (Globals.mc.field_1724 == null) {
         throw new CommandException(ContextAction.$("!E\u0014H\u0002LQZ\u0001L\u0012@\u0017PQ]\u0019LQpQJ\u001eF\u0003M\u0018G\u0010]\u0014"));
      }

      class_746 var10003 = Globals.mc.field_1724;
      double var10004 = class_746.method_23318();
      Optional var14 = var22;
      Optional var15 = var6;
      double var17 = var4;
      double var19 = var10004;
      class_746 var21 = var10003;
      return Module_474312((String)var2, (double)var21, var19, var17, var15, var14);
   }

   @CommandExecutor(subCommand = "toggle")
   @CommandExecutor$Argument("name")
   private String Տ(String var1) {
      long var2 = d ^ 116465805418216L;
      Ɛ.C_02B0();
      C_023F var10001 = C_023F.ѣ;
      String var5 = C_023F.getServerIP();
      C_023F var4 = var10001;
      if (Globals.mc.field_1687 == null) {
         org.rusherhack.client.RusherhackImpl49.Ǿ();
         Է.getWaypoints();
      } else {
         org.rusherhack.client.RusherhackImpl49.Ǿ();
         Է.getWaypointsForServer(var5);
      }

      Iterator var14 = List.iterator();

      label53:
      while (Iterator.hasNext()) {
         Object var10007 = (Waypoint)Iterator.next();

         do {
            var13 = var10007;
            var10007 = Waypoint.getName();
            if (!String.equalsIgnoreCase(var1)) {
               continue label53;
            }
         } while (var4 == null);

         int var10010;
         label45: {
            var10010 = Waypoint.isEnabled();
            if (var4 != null) {
               if (var10010 == 0) {
                  var10010 = 2 ^ 3;
                  int var19 = 2 ^ 3;
                  break label45;
               }

               var10010 = 0;
            }

            boolean var10012 = true;
         }

         Object[] var20;
         Object[] var22;
         Object var23;
         Object var10016;
         label39: {
            Waypoint.setEnabled((var10010 != 0));
            var10010 = 26974;
            org.rusherhack.client.RusherhackImpl49.Ǿ();
            Է.Module_03F45A();
            long var10013 = 485689728430333082L ^ var2;
            ContextAction.$("}\u001eN\u0016E\u0014MQ^\u0010P\u0001F\u0018G\u0005\tS\f\u0002\u000bQ\f\u0002");
            boolean var10015 = true;
            var20 = new Object[2];
            boolean var21 = true;
            var22 = 5 >> 3;
            boolean var10017 = true;
            var10016 = var13;
            var23 = Waypoint.getName();
            if (var4 != null) {
               var22[var13] = var23;
               var22 = var20;
               var10016 = 3 & 5;
               int var10018 = 3 & 5;
               var23 = var13;
               if (Waypoint.isEnabled()) {
                  ItemUtils.$("Y\u001c");
                  break label39;
               }

               String var24 = "\u001eO\u0017";
            }

            var23 = ContextAction.$((String)var23);
         }

         var22[var10016] = var23;
         Object[] var11 = var20;
         return String.format((String)var20, var11);
      }

      String var10005 = ItemUtils.$(
         "1Y\u0007Z\u0016\u0016\u001cY\u0006\u0016\u0014_\u001cRRW\u001cORA\u0013O\u0002Y\u001bX\u0006ERA\u001bB\u001a\u0016\u0006^\u0017\u0016\u001cW\u001fSR\u0014WEP"
      );
      int var10008 = 5 >> 2;
      Object[] var10006 = new Object[5 >> 2];
      int var15 = 1;
      var15 = 3 ^ 3;
      boolean var18 = true;
      var10006[var15] = var1;
      Object[] var12 = var10006;
      return String.format(var10005, var12);
   }

   @CommandExecutor(subCommand = "clear")
   private String ņ() {
      long var1 = d ^ 23229022656032L;
      String[] var3 = Ɛ.C_02B0();
      if (var3 != null) {
         if (Globals.mc.field_1687 != null) {
            String var10 = C_023F.getServerIP();
            int var10001 = 210;
            org.rusherhack.client.RusherhackImpl49.Ǿ();
            Է.getWaypoints();
            List.removeIf(var1x -> lambda$clearWaypoints$1(var10, (Waypoint)var1x));
            org.rusherhack.client.RusherhackImpl49.Ǿ();
            Է.Module_03F45A();
            long var10007 = 6640148073418210776L ^ var1;
            String var10006 = ItemUtils.$(
               "1Z\u0017W\u0000S\u0016\u0016\u0005W\u000bF\u001d_\u001cB\u0001\u0016\u0014Y\u0000\u0016\u0001S\u0000@\u0017DR\u0014WEP"
            );
            int var10009 = 4 ^ 5;
            Object[] var11 = new Object[4 ^ 5];
            int var12 = 1;
            var12 = 3 >> 2;
            boolean var10011 = true;
            var11[var12] = var10;
            Object[] var9 = var11;
            return String.format(var10006, var9);
         }

         org.rusherhack.client.RusherhackImpl49.Ǿ();
         Է.getWaypoints();
         List.clear();
         org.rusherhack.client.RusherhackImpl49.Ǿ();
         Է.Module_03F45A();
      }

      return ContextAction.$("2E\u0014H\u0003L\u0015\t\u0010E\u001d\t\u0006H\bY\u001e@\u001f]\u0002");
   }

   @CommandExecutor(subCommand = "add")
   @CommandExecutor$Argument({"name", "x", "y", "z", "dimension", "server"})
   public String Module_474312(String var1, double var2, double var4, double var6, Optional<Dimension> var8, Optional<String> var9) {
      long var10;
      var10 = d ^ 75333792552668L;
      String[] var12 = Ɛ.C_02B0();
      var18 = var9;
      label29:
      if (var12 != null) {
         if (Optional.isEmpty()) {
            if (var12 == null) {
               break label29;
            }

            if (Globals.mc.field_1687 == null) {
               throw new CommandException(ItemUtils.$("\"Z\u0017W\u0001SRE\u0002S\u0011_\u0014ORB\u001aSRE\u0017D\u0004S\u0000"));
            }
         }

         Optional.orElseGet(C_023F.ѣ::getServerIP);
      }

      String var19 = (String)var18;
      Dimension var21;
      if ((var21 = Optional.orElseGet(Dimension::getLoaded)) == null) {
         throw new CommandException(ContextAction.$("y\u001dL\u0010Z\u0014\t\u0002Y\u0014J\u0018O\b\t\u0005A\u0014\t\u0015@\u001cL\u001fZ\u0018F\u001f"));
      }

      class_243 var20 = new class_243(var2, var4, var6);
      int var10001 = 32351;
      org.rusherhack.client.RusherhackImpl49.Ǿ();
      Է.addWaypoint(new Waypoint(var1, var19, var20, var21));
      long var10004 = 4330737933081920428L ^ var10;
      String var10003 = ItemUtils.$(
         "3R\u0016S\u0016\u0016\u0005W\u000bF\u001d_\u001cBR\u0013\u0001\u0016\u0013BR\u0013\\\u0007\u0014\u001aR\u0013\\\u0007\u0014\u001aR\u0013\\\u0007\u0014"
      );
      int var10006 = 1;
      Object[] var22 = new Object[4];
      var10006 = true;
      var10006 = 5 >> 3;
      int var10008 = 1;
      var22[var10006] = var1;
      var10008 = 2 ^ 3;
      var22[2 ^ 3] = var20.field_1352;
      boolean var26 = true;
      var22[2] = var20.field_1351;
      var26 = true;
      var22[3] = var20.field_1350;
      Object[] var17 = var22;
      return String.format(var10003, var17);
   }

   @CommandExecutor(subCommand = "add")
   @CommandExecutor$Argument("name")
   public String Ƙ(String var1) {
      if (Globals.mc.field_1687 == null) {
         return ItemUtils.$(
            "\"Z\u0017W\u0001SRE\u0002S\u0011_\u0014ORB\u001aSRU\u001dY\u0000R\u001bX\u0013B\u0017E^\u0016\u0016_\u001fS\u001cE\u001bY\u001c\u001aRW\u001cRRE\u0017D\u0004S\u0000"
         );
      }

      String var4 = C_023F.getServerIP();
      class_243 var6 = class_746.method_73189();
      org.rusherhack.client.RusherhackImpl49.Ǿ();
      Է.addWaypoint(new Waypoint(var1, var4, var6, Dimension.getLoaded()));
      return "Added waypoint " + var1 + " at your current position";
   }

   @CommandExecutor(subCommand = "list")
   private String C_0167() {
      Ɛ.C_02B0();
      StringJoiner var4 = new StringJoiner("\n" + class_124.field_1060);
      StringJoiner var10002 = StringJoiner.add("");
      String var5 = C_023F.getServerIP();
      StringJoiner var3 = var10002;
      if (Globals.mc.field_1687 == null) {
         org.rusherhack.client.RusherhackImpl49.Ǿ();
         Է.getWaypoints();
      } else {
         org.rusherhack.client.RusherhackImpl49.Ǿ();
         Է.getWaypointsForServer(var5);
      }

      Iterator var14 = List.iterator();

      do {
         if (!Iterator.hasNext()) {
            break;
         }

         Waypoint var13 = (Waypoint)Iterator.next();
         ContextAction.$("g\u0010D\u0014\u0013Q\f\u0002\u0005Qy\u001eZK\tTZ]\t\"L\u0003_\u0014[K\tTZ]\t5@\u001cL\u001fZ\u0018F\u001f\u0013Q\f\u0002");
         int var10011 = 1;
         Object[] var10009 = new Object[4];
         var10011 = true;
         var10011 = 3 & 4;
         boolean var10013 = true;
         ((Object[])var10011)[var13] = (int)Waypoint.getName();
         var10013 = true;
         String var10012 = ItemUtils.$("\u001eW\u0018CP^\u0016W\u0018CP^\u0016W\u0018CP[");
         int var10015 = 3 & 5;
         Object[] var10014 = new Object[3];
         int var10016 = 1;
         var10016 = 3 & 4;
         boolean var10018 = true;
         ((Object[])var10016)[var13] = (int)Waypoint.getPos().field_1352;
         int var10019 = 3 & 5;
         ((Object[])(3 & 5))[var13] = (int)Waypoint.getPos().field_1351;
         boolean var10020 = true;
         ((Object[])2)[var13] = (Object)Waypoint.getPos().field_1350;
         Object[] var11 = var10014;
         var10014[var10014] = String.format((String)var10014, var11);
         boolean var10017 = true;
         ((Object[])2)[var13] = (Object)Waypoint.getServer();
         var10018 = true;
         ((Object[])var13)[Waypoint.getDimension()] = Dimension.getDisplayName();
         Object var12 = 3;
         StringJoiner.add(String.format(var10012, (Object[])var12));
      } while (var3 != null);

      return StringJoiner.toString();
   }

   public ModuleCommand$4(Module_B2AB97 var1, IModule var2) {
      IModule var3 = var2;
      ModuleCommand$4 var4 = this;
      this(var3);
   }

   private static class_151 e(class_151 var0) {
      return var0;
   }

   private static String d(byte[] var0) {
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
