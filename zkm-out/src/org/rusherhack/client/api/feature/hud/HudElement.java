package org.rusherhack.client.api.feature.hud;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.constant.Constable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.system.Fonts;
import org.rusherhack.client.api.system.IHudManager;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandUtils;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILoggable;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.setting.Setting;

public abstract class HudElement extends ScaledElementBase implements IHudElement, IBindable, EventListener, ILoggable, Globals {
   private double field_039B;
   private boolean member_04C0;
   public final ILogger logger;
   public HudElement$SnapPoint snapPoint;
   private final String member_03B4;
   private double C_016D;
   public HudElement$Alignment alignment;
   private final List<Setting<?>> ResizeableHudElementImpl4;
   private String Rusherhack$80;
   private String ResizeableWindowImpl7;
   public boolean dragging;
   private static int[] EventCancellableImpl5;
   private static final Map l = new HashMap(13);

   @Override
   public IFontRenderer getFontRenderer() {
      RusherHackAPI.fonts();
      return Fonts.getHudFontRenderer();
   }

   public void setStartX(double param1) {
      getAlignment();
      switch (Alignment.ordinal()) {
         case 0:
         case 1:
         case 3:
            while (false) {
            }

            setX(var1);
            return;
         case 2:
         case 4:
            setX(this + ScaledElementBase.getScaledWidth());
      }
   }

   public void setStartY(double param1) {
      getAlignment();
      switch (Alignment.ordinal()) {
         case 0:
         case 1:
         case 2:
            while (false) {
            }

            setY(var1);
            return;
         case 3:
         case 4:
            setY(this + ScaledElementBase.getScaledHeight());
      }
   }

   public void setDescription(String var1) {
      String var9 = var1;
      HudElement var10 = this;
      String var8 = var9;
      var10.Rusherhack$80 = var8;
   }

   @Override
   public boolean reset() {
      HudElement var3 = this;
      boolean var4 = var3.reset();
      setStartX(100.0);
      setStartY(100.0);
      return var4;
   }

   public double getStartX() {
      double var3 = getX();
      getAlignment();
      switch (Alignment.ordinal()) {
         case 0:
         case 1:
         case 3:
            while (false) {
            }

            double var5;
            return var5 = var3 + 0.0;
         case 2:
         case 4:
            var3 = this - ScaledElementBase.getScaledWidth();
         default:
            return var3;
      }
   }

   @Override
   public String getName() {
      return this.member_03B4;
   }

   public HudElement(String var1) {
      String var18 = var1;
      HudElement var19 = this;
      int var10008 = 5 >> 3;
      int var10016 = 3 & 4;
      super();
      boolean var10018 = true;
      int var8 = var10016;
      var19.member_04C0 = (var8 != 0);
      String var9 = "";
      var19.Rusherhack$80 = var9;
      var19.ResizeableHudElementImpl4 = new ArrayList<>();
      Object var10 = null;
      var19.snapPoint = (HudElement$SnapPoint)var10;
      HudElement$Alignment var11 = HudElement$Alignment.TOP_LEFT;
      var19.alignment = var11;
      boolean var10010 = true;
      int var12 = var10008;
      var19.dragging = (var12 != 0);
      double var13 = 0.0;
      var19.C_016D = var13;
      double var15 = 0.0;
      var19.field_039B = var15;
      String var17;
      String var10001 = var17 = var18;
      var19.ResizeableWindowImpl7 = var17;
      var19.member_03B4 = var10001;
      var19.logger = RusherHackAPI.createLogger(getName());
      0.25.setX((double)var19);
      0.25.setY((double)var19);
      RusherHackAPI.getBindManager();
      IBindManager.register(var19);
   }

   public static HudElement$Alignment calculateAlignment(HudElement param0) {
      int[] var3 = Rusherhack$67();
      if (var3 == null && var0.snapPoint != null) {
         switch (SnapPoint.ordinal()) {
            case 0:
               while (false) {
               }

               return Alignment.TOP_LEFT;
            case 1:
               return Alignment.TOP_CENTER;
            case 2:
               return Alignment.TOP_RIGHT;
            case 3:
               return Alignment.BOTTOM_LEFT;
            case 4:
               return Alignment.BOTTOM_RIGHT;
            default:
               throw new MatchException(null, null);
         }
      } else {
         ScaledElementBase.getScaledHeight();
         Object var10003 = Minecraft.getWindow();
         double var10004 = Window.getGuiScaledHeight();
         if (var3 == null) {
            if (var10003 > var10004) {
               return var0.alignment;
            }

            var10003 = var0;
            var10004 = getX();
            getStartY();
            double var10007 = var0 + ScaledElementBase.getScaledHeight() / 2.0;
         }

         return calculateAlignment((double)var10003, var10004);
      }
   }

   @Override
   public void setToggled(boolean var1) {
      int[] var4 = Rusherhack$67();
      boolean var11 = var1;
      HudElement var12 = this;
      if (var12.member_04C0 != var11) {
         try {
            if (var11) {
               onEnable();
            } else {
               onDisable();
            }
         } catch (Throwable var10) {
            getLogger();
            BlockReference.$("\u0012\u001c%\u0001%N \u0006>\u00022N#\u00010\t;\u00079\tw\u0006\"\nw\u000b;\u000b:\u000b9\u001aw\u0015g\u0013");
            int var10005 = 1;
            Object[] var10003 = new Object[2];
            var10005 = true;
            var10005 = 2 & 5;
            boolean var10007 = true;
            ((Object[])var10005)[var12] = (int)getName();
            int var10008 = 4 ^ 5;
            var10003[4 ^ 5] = var10;
            Object[] var9 = var10003;
            ILog.error((String)var10003, var9);
         }
      }
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      int[] var8 = Rusherhack$67();
      int var19 = var5;
      HudElement var20 = this;
      if (var19 == 0) {
         int var21 = 2 ^ 3;
         Object var10004 = 2 ^ 3;
         double var13 = var20 - getStartX();
         ((HudElement)var1).C_016D = var13;
         double var15 = var20 - getStartY();
         var20.field_039B = var15;
         boolean var10008 = true;
         double var17 = var3;
         var20.dragging = (boolean)var17;
         Object var18 = var10004;
         var20.snapPoint = (HudElement$SnapPoint)var18;
         var10004 = true;
         return null;
      } else {
         boolean var10002 = true;
         return false;
      }
   }

   @Override
   public void onKeybindEvent() {
      toggle();
   }

   public static HudElement$Alignment calculateAlignment(double param0, double param2) {
      int[] var3 = Rusherhack$67();
      if (var3 == null && var0.snapPoint != null) {
         switch (SnapPoint.ordinal()) {
            case 0:
               while (false) {
               }

               return Alignment.TOP_LEFT;
            case 1:
               return Alignment.TOP_CENTER;
            case 2:
               return Alignment.TOP_RIGHT;
            case 3:
               return Alignment.BOTTOM_LEFT;
            case 4:
               return Alignment.BOTTOM_RIGHT;
            default:
               throw new MatchException(null, null);
         }
      } else {
         ScaledElementBase.getScaledHeight();
         Object var10003 = Minecraft.getWindow();
         double var10004 = Window.getGuiScaledHeight();
         if (var3 == null) {
            if (var10003 > var10004) {
               return var0.alignment;
            }

            var10003 = var0;
            var10004 = getX();
            getStartY();
            double var10007 = var0 + ScaledElementBase.getScaledHeight() / 2.0;
         }

         return calculateAlignment((double)var10003, var10004);
      }
   }

   @Override
   public String getReferenceKey() {
      return "feature.hud_element." + IHudElement.super.getReferenceKey();
   }

   public JsonElement serialize() {
      int[] var3;
      HudElement var4;
      String var20;
      String var21;
      label54: {
         var4 = this;
         int[] var10000 = Rusherhack$67();
         var19 = new JsonObject();
         var3 = var10000;
         String var10001 = ">O,Q";
         String var10003 = "\u0017";
         String var10009 = CommandUtils.$("#@ D");
         String var12 = var4.member_03B4;
         JsonObject.addProperty(var10009, var12);
         String var10008 = BlockReference.$((String)var19);
         Boolean var13 = var4.member_04C0;
         JsonObject.addProperty(var10008, var13);
         var21 = CommandUtils.$("\u001a8\t0\u00022\n");
         Double var14 = var4.getX();
         JsonObject.addProperty(var21, var14);
         var20 = BlockReference.$((String)var19);
         Double var15 = var4.getY();
         JsonObject.addProperty(var20, var15);
         CommandUtils.$("Y");
         var20 = var4.snapPoint;
         var21 = var3;
         if (var3 == null) {
            if (var4.snapPoint == null) {
               var20 = BlockReference.$("9\u001b;\u0002");
               break label54;
            }

            var20 = var4.snapPoint;
         }

         var21 = HudElement$SnapPoint.name();
      }

      Constable var22;
      Object var23;
      label48: {
         Object var16 = var21;
         JsonObject.addProperty(var20, (String)var16);
         CommandUtils.$("@!H*O D#U");
         var22 = var4.alignment;
         var23 = var3;
         if (var3 == null) {
            if (var4.alignment == null) {
               var22 = BlockReference.$("9\u001b;\u0002");
               break label48;
            }

            var22 = var4.alignment;
         }

         var23 = HudElement$Alignment.name();
      }

      Object var17 = var23;
      JsonObject.addProperty((String)var22, (String)var17);
      if (!List.isEmpty()) {
         JsonArray var5 = new JsonArray();
         Iterator var6 = List.iterator();

         label39:
         while (true) {
            Iterator var10011 = Iterator.hasNext();

            int var10013;
            do {
               if (var10011 == false) {
                  break label39;
               }

               var10011 = var6;
               Setting var7 = (Setting)Iterator.next();
               var10013 = 3 & 4;
               boolean var10015 = true;
            } while (var3 != null);

            if (Setting.shouldSerialize((var10013 != 0))) {
               JsonArray.add(Setting.serialize());
               if (var3 != null) {
                  break;
               }
            }
         }

         String var10012 = CommandUtils.$(">D9U$O*R");
         JsonArray var18 = var5;
         JsonObject.add(var10012, (JsonElement)var18);
      }

      return var19;
   }

   public HudElement$SnapPoint getSnapPoint() {
      return this.snapPoint;
   }

   public boolean shouldUpdateAlignment() {
      int var10002 = 3 & 5;
      return true & true;
   }

   @Override
   public boolean isListening() {
      return this.member_04C0;
   }

   public AbstractCommand createCommand() {
      return new ToggleableFeatureCommand(this);
   }

   @Override
   public void onEnable() {
      int var7 = 3 >> 1;
      this.member_04C0 = (var7 != 0);
   }

   @Override
   public ILogger getLogger() {
      return this.logger;
   }

   @Override
   public boolean isDragging() {
      return this.dragging;
   }

   public HudElement$Alignment getAlignment() {
      return this.alignment;
   }

   @Override
   public void setX(double var1) {
      HudElement var5 = this;
      Window var6 = Minecraft.getWindow();
      var1 = var6 / Window.getGuiScaledWidth();
      var5.setX(var1);
   }

   @Override
   public boolean isToggled() {
      return this.member_04C0;
   }

   @Override
   public String getDescription() {
      return this.Rusherhack$80;
   }

   public double getStartY() {
      int[] var4 = Rusherhack$67();
      boolean var11 = var1;
      HudElement var12 = this;
      if (var12.member_04C0 != var11) {
         try {
            if (var11) {
               onEnable();
            } else {
               onDisable();
            }
         } catch (Throwable var10) {
            getLogger();
            BlockReference.$("\u0012\u001c%\u0001%N \u0006>\u00022N#\u00010\t;\u00079\tw\u0006\"\nw\u000b;\u000b:\u000b9\u001aw\u0015g\u0013");
            int var10005 = 1;
            Object[] var10003 = new Object[2];
            var10005 = true;
            var10005 = 2 & 5;
            boolean var10007 = true;
            ((Object[])var10005)[var12] = (int)getName();
            int var10008 = 4 ^ 5;
            var10003[4 ^ 5] = var10;
            Object[] var9 = var10003;
            ILog.error((String)var10003, var9);
         }
      }
   }

   @Override
   public String getDisplayName() {
      return this.ResizeableWindowImpl7;
   }

   public void setSnapPoint(HudElement$SnapPoint var1) {
      HudElement$SnapPoint var9 = var1;
      HudElement var10 = this;
      HudElement$SnapPoint var8 = var9;
      var10.snapPoint = var8;
   }

   @Override
   public String getBindReference() {
      CommandUtils.$("+D,U8S(~%T)D!D D#U\u0012U\"F*M(~hR");
      int var10003 = 5 >> 2;
      Object[] var10001 = new Object[5 >> 2];
      boolean var8 = true;
      var8 = (3 >> 2 != 0);
      boolean var10005 = true;
      ((Object[])this)[getName()] = String.toLowerCase();
      Object var7 = var8;
      return String.format((String)var10001, (Object[])var7);
   }

   public boolean deserialize(JsonElement var1) {
      int[] var4 = Rusherhack$67();
      HudElement var21 = this;
      boolean var10001 = JsonElement.isJsonObject();
      if (var4 == null) {
         if (var10001 && (var4 != null || !JsonElement.isJsonNull())) {
            JsonObject var19 = JsonElement.getAsJsonObject();
            boolean var27 = JsonObject.has(BlockReference.$("9\u000f:\u000b"));
            if (var4 == null) {
               if (var27) {
                  JsonObject.get(CommandUtils.$("#@ D"));
                  JsonElement.getAsString();
                  boolean var10006 = String.equalsIgnoreCase(var21.member_03B4);
                  if (var4 != null) {
                     return (boolean)var19;
                  }

                  if (var10006) {
                     JsonObject var10007 = JsonObject.has(BlockReference.$("\u001a8\t0\u00022\n"));
                     if (var4 == null) {
                        if (var10007 != false) {
                           JsonElement var10009 = JsonObject.get(CommandUtils.$("U\"F*M(E"));
                           boolean var11 = JsonElement.getAsBoolean();
                           ((HudElement)var10009).member_04C0 = var11;
                        }

                        var10007 = var19;
                        JsonObject.has(BlockReference.$("\u0016"));
                     }

                     if (var4 == null) {
                        if (var10007 != false) {
                           JsonObject.get(CommandUtils.$("Y")).setX(JsonElement.getAsDouble());
                        }

                        var10007 = var19;
                        JsonObject.has(BlockReference.$("\u0017"));
                     }

                     label184: {
                        String var10008;
                        label185: {
                           if (var4 == null) {
                              if (var10007 != false) {
                                 JsonObject.get(CommandUtils.$("X")).setY(JsonElement.getAsDouble());
                              }

                              var10007 = var19;
                              var10008 = BlockReference.$("$\u00006\u001e");
                              if (var4 != null) {
                                 break label185;
                              }

                              JsonObject.has(var10008);
                           }

                           if (var10007 == false) {
                              break label184;
                           }

                           var10008 = CommandUtils.$(">O,Q");
                        }

                        JsonObject.get(var10008);
                        String var5 = JsonElement.getAsString();

                        try {
                           HudElement$SnapPoint var12 = HudElement$SnapPoint.valueOf(var5);
                           var21.snapPoint = var12;
                        } catch (IllegalArgumentException var18) {
                           Object var13 = null;
                           var21.snapPoint = (HudElement$SnapPoint)var13;
                        }
                     }

                     label138: {
                        label187: {
                           Object var10010 = BlockReference.$("\u000f;\u00070\u0000:\u000b9\u001a");
                           if (var4 == null) {
                              if (!JsonObject.has((String)var10010)) {
                                 break label187;
                              }

                              var10010 = var19;
                              CommandUtils.$("@!H*O D#U");
                           }

                           JsonObject.get((String)var10010);
                           String var22 = JsonElement.getAsString();

                           try {
                              HudElement$Alignment var14 = HudElement$Alignment.valueOf(var22);
                              var21.alignment = var14;
                              break label138;
                           } catch (IllegalArgumentException var17) {
                              Object var15 = null;
                              var21.alignment = (HudElement$Alignment)var15;
                              if (var4 == null) {
                                 break label138;
                              }
                           }
                        }

                        Object var10002 = getX();
                        HudElement$Alignment var16 = calculateAlignment((double)var21, getY());
                        ((HudElement)var10002).alignment = var16;
                     }

                     var10001 = JsonObject.has(BlockReference.$("$\u000b#\u001a>\u00000\u001d"));
                     if (var4 == null) {
                        if (var10001) {
                           JsonObject.get(CommandUtils.$(">D9U$O*R"));
                           JsonArray var23 = JsonElement.getAsJsonArray();
                           Iterator var6 = JsonArray.iterator();

                           while (Iterator.hasNext()) {
                              JsonElement var20 = (JsonElement)Iterator.next();
                              if (var4 == null) {
                                 boolean var29 = JsonElement.isJsonObject();
                                 if (var4 != null) {
                                    return (boolean)var19;
                                 }

                                 if (!var29) {
                                    continue;
                                 }

                                 JsonElement.getAsJsonObject();
                                 JsonObject.get(BlockReference.$("9\u000f:\u000b"));
                              }

                              String var24 = JsonElement.getAsString();
                              Setting var25;
                              if (var4 != null || (var25 = IFeatureConfigurable.getSetting(var24)) != null) {
                                 Setting.deserialize(var20);
                                 if (var4 != null) {
                                    break;
                                 }
                              }
                           }
                        }

                        var10001 = true;
                        var27 = true;
                     }

                     return var10001;
                  }
               }

               var27 = false;
               boolean var10005 = true;
            }

            return var27;
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   @Override
   public double getX() {
      HudElement var3 = this;
      Minecraft.getWindow();
      int var4 = Window.getGuiScaledWidth();
      return var3.getX() * var4;
   }

   @Override
   public double getY() {
      HudElement var3 = this;
      Minecraft.getWindow();
      int var4 = Window.getGuiScaledHeight();
      return var3.getY() * var4;
   }

   public void correctPosition(HudElement$Alignment var1, HudElement$Alignment var2) {
      int[] var5;
      double var6;
      double var8;
      HudElement$Alignment var10003;
      var5 = Rusherhack$67();
      var14 = var1;
      var6 = ScaledElementBase.getScaledWidth();
      var8 = ScaledElementBase.getScaledHeight();
      var10003 = HudElement$Alignment.equals(HudElement$Alignment.TOP_LEFT);
      label297:
      if (var5 == null) {
         label294:
         if (var10003 == false) {
            var10003 = var14;
            boolean var10004 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_LEFT);
            if (var5 == null) {
               if (var10004) {
                  break label294;
               }

               var10004 = false;
            }

            boolean var10006 = true;
            break label297;
         }

         var10003 = true;
         boolean var10005 = true;
      }

      HudElement$Alignment var10;
      HudElement$Alignment var20;
      var10 = var10003;
      var20 = HudElement$Alignment.equals(HudElement$Alignment.TOP_RIGHT);
      label286:
      if (var5 == null) {
         label283:
         if (var20 == false) {
            var20 = var14;
            boolean var21 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_RIGHT);
            if (var5 == null) {
               if (var21) {
                  break label283;
               }

               var21 = false;
            }

            boolean var10007 = true;
            break label286;
         }

         var20 = true;
         boolean var24 = true;
      }

      HudElement$Alignment var11;
      HudElement$Alignment var23;
      var11 = var20;
      var23 = HudElement$Alignment.equals(HudElement$Alignment.TOP_LEFT);
      label275:
      if (var5 == null) {
         label272:
         if (var23 == false) {
            var23 = var14;
            boolean var25 = HudElement$Alignment.equals(HudElement$Alignment.TOP_RIGHT);
            if (var5 == null) {
               if (var25) {
                  break label272;
               }

               var25 = false;
            }

            boolean var10008 = true;
            break label275;
         }

         var23 = true;
         boolean var29 = true;
      }

      HudElement$Alignment var12;
      HudElement$Alignment var27;
      var12 = var23;
      var27 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_LEFT);
      label264:
      if (var5 == null) {
         label261:
         if (var27 == false) {
            var27 = var14;
            boolean var30 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_RIGHT);
            if (var5 == null) {
               if (var30) {
                  break label261;
               }

               var30 = false;
            }

            boolean var10009 = true;
            break label264;
         }

         var27 = true;
         boolean var34 = true;
      }

      HudElement$Alignment var13;
      boolean var32;
      label253: {
         label324: {
            var13 = var27;
            label250:
            if (var5 == null) {
               if (var11 != false) {
                  var32 = HudElement$Alignment.equals(HudElement$Alignment.TOP_LEFT);
                  if (var5 != null) {
                     break label253;
                  }

                  if (var32) {
                     break label324;
                  }

                  boolean var35 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_LEFT);
                  if (var5 != null) {
                     break label250;
                  }

                  if (var35) {
                     break label324;
                  }
               }

               boolean var28 = false;
            }

            var32 = true;
            boolean var36 = true;
            break label253;
         }

         var32 = true;
         boolean var39 = true;
      }

      boolean var37;
      label236: {
         label325: {
            var15 = var32;
            label233:
            if (var5 == null) {
               if (var10 != false) {
                  var37 = HudElement$Alignment.equals(HudElement$Alignment.TOP_RIGHT);
                  if (var5 != null) {
                     break label236;
                  }

                  if (var37) {
                     break label325;
                  }

                  boolean var40 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_RIGHT);
                  if (var5 != null) {
                     break label233;
                  }

                  if (var40) {
                     break label325;
                  }
               }

               var32 = false;
            }

            var37 = true;
            boolean var41 = true;
            break label236;
         }

         var37 = true;
         boolean var10010 = true;
      }

      boolean var42;
      label219: {
         label326: {
            var16 = var37;
            label216:
            if (var5 == null) {
               if (var13 != false) {
                  var42 = HudElement$Alignment.equals(HudElement$Alignment.TOP_LEFT);
                  if (var5 != null) {
                     break label219;
                  }

                  if (var42) {
                     break label326;
                  }

                  boolean var44 = HudElement$Alignment.equals(HudElement$Alignment.TOP_RIGHT);
                  if (var5 != null) {
                     break label216;
                  }

                  if (var44) {
                     break label326;
                  }
               }

               var37 = false;
            }

            var42 = true;
            boolean var45 = true;
            break label219;
         }

         var42 = true;
         boolean var10011 = true;
      }

      boolean var46;
      label202: {
         label327: {
            var17 = var42;
            label199:
            if (var5 == null) {
               if (var12 != false) {
                  var46 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_LEFT);
                  if (var5 != null) {
                     break label202;
                  }

                  if (var46) {
                     break label327;
                  }

                  boolean var48 = HudElement$Alignment.equals(HudElement$Alignment.BOTTOM_RIGHT);
                  if (var5 != null) {
                     break label199;
                  }

                  if (var48) {
                     break label327;
                  }
               }

               var42 = false;
            }

            var46 = true;
            boolean var49 = true;
            break label202;
         }

         var46 = true;
         boolean var10012 = true;
      }

      boolean var18 = var46;
      var46 = var15;
      if (var5 == null) {
         if (var15) {
            setX(getX() - var6);
         }

         var46 = var16;
      }

      if (var5 == null) {
         if (var46) {
            setX(getX() + var6);
         }

         var46 = var17;
      }

      if (var5 == null) {
         if (var46) {
            setY(getY() - var8);
         }

         var46 = var18;
      }

      if (var46) {
         setY(getY() + var8);
      }
   }

   @Override
   public void onDisable() {
      int var10001 = 3 & 4;
      boolean var10003 = true;
      int var7 = var10001;
      this.member_04C0 = (var7 != 0);
   }

   @Override
   public void mouseReleased(double var1, double var3, int var5) {
      int[] var8 = Rusherhack$67();
      int var14 = var5;
      HudElement var15 = this;
      if (isDragging() && var14 == 0) {
         int var10002 = 3 >> 2;
         boolean var10004 = true;
         int var13 = var10002;
         var15.dragging = (var13 != 0);
      }
   }

   @Override
   public boolean isHovered(double var1, double var3) {
      RusherHackAPI.getThemeManager();
      IThemeManager.getHudHandler();
      double var11 = var3;
      double var13 = var1;
      return HudHandlerBase.isElementHovered(this, var13, var11);
   }

   public void setDisplayName(String var1) {
      String var9 = var1;
      HudElement var10 = this;
      String var8 = var9;
      var10.ResizeableWindowImpl7 = var8;
   }

   @Override
   public void mouseMoved(double var1, double var3) {
      if (isDragging()) {
         setStartX(var1 - this.C_016D);
         setStartY(this - this.field_039B);
      }
   }

   public HudElement(String var1, String var2) {
      String var3 = var2;
      HudElement var4 = this;
      this(var1);
      setDescription(var3);
   }

   @Override
   public void setY(double var1) {
      HudElement var5 = this;
      Window var6 = Minecraft.getWindow();
      var1 = var6 / Window.getGuiScaledHeight();
      var5.setY(var1);
   }

   @Override
   public double getScale() {
      RusherHackAPI.getHudManager();
      return IHudManager.getScale();
   }

   @Override
   public List<Setting<?>> getSettings() {
      return this.ResizeableHudElementImpl4;
   }

   @Override
   public void render(RenderContext var1, double var2, double var4) {
      int[] var8 = Rusherhack$67();
      HudElement var9 = this;
      if (var8 == null && shouldUpdateAlignment()) {
         HudElement$Alignment var19 = calculateAlignment(var9);
         if (var8 == null && !HudElement$Alignment.equals(var19)) {
            HudElement$Alignment var14 = var19;
            correctPosition(var9.alignment, var14);
            HudElement var15 = var9;
            ((HudElement)var19).alignment = var15;
         }
      }

      double var16 = var4;
      double var18 = var2;
      IHudElement.renderContent(var1, var18, var16);
   }

   @Override
   public void toggle() {
      int[] var3 = Rusherhack$67();
      int var10002;
      if (!isToggled()) {
         var10002 = 2 ^ 3;
         int var10004 = 2 ^ 3;
      } else {
         var10002 = 0;
         boolean var4 = true;
      }

      setToggled((var10002 != 0));
   }

   public static void Rusherhack$111(int[] var0) {
      EventCancellableImpl5 = var0;
   }

   public static int[] Rusherhack$67() {
      return EventCancellableImpl5;
   }

   static {
      Rusherhack$111((int[])null);
   }

   private static Throwable keyCodec(Throwable var0) {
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
