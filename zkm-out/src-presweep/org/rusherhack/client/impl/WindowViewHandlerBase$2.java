package org.rusherhack.client.impl;

import java.awt.Color;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.IScissorable;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.window.WindowContentHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.ui.window.view.ListView$ListItemView;
import org.rusherhack.client.api.ui.window.view.ScrollableView;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.utils.ColorUtils;

public final class WindowViewHandlerBase$2 extends WindowViewHandlerBase {
   public double C_01EA(ScrollableView var1, Scrollbar var2, double var3, double var5) {
      ScrollableView var18 = var1;
      Ҋ.ж();
      IRenderer2D var10 = IRenderable2D.getRenderer();
      Color var11 = WindowHandlerBase.getWindowColor(WindowContent.getWindow());
      ScrollableView var9 = var18;
      WindowContent.getX();
      double var12 = var18 + WindowView.getWidth() - 10.0;
      double var14 = WindowContent.getY();
      double var10012 = WindowView.getHeight() - 1.0;
      int var10014 = 5 >> 3;
      boolean var10016 = true;
      var10014 = ColorUtils.transparency(var10014, 0.25F);
      int var10015 = 5 >> 3;
      boolean var10017 = true;
      IRenderer2D.drawOutlinedRectangle(var14, 10.0, (double)var18, var10012, 1.5F, var10014, var10015);
      if (ScrollableView.canScroll()) {
         double var16;
         Object var10018;
         label79: {
            var12++;
            double var10009 = var14 + 1.0;
            WindowView.getHeight();
            var14 = var18 + Scrollbar.getRenderOffset(ScrollableView.getContentHeight(), (double)var18, WindowView.getHeight() - 3.0);
            WindowView.getHeight();
            var16 = Scrollbar.getRenderHeight(ScrollableView.getContentHeight(), (double)var18, WindowView.getHeight() - 3.0);
            var10018 = WindowContent.isHovered(var3, var5);
            label78:
            if (var9 == false) {
               if (var10018 != 0) {
                  double var26;
                  var10018 = (var26 = var3 - var12) == 0.0 ? 0 : (var26 < 0.0 ? -1 : 1);
                  if (var9 != false) {
                     break label78;
                  }

                  if (var10018 >= 0) {
                     double var27;
                     var10018 = (var27 = var3 - (var12 + 8.0)) == 0.0 ? 0 : (var27 < 0.0 ? -1 : 1);
                     if (var9 != false) {
                        break label78;
                     }

                     if (var10018 <= 0) {
                        double var28;
                        var10018 = (var28 = var5 - var14) == 0.0 ? 0 : (var28 < 0.0 ? -1 : 1);
                        if (var9 != false) {
                           break label78;
                        }

                        if (var10018 >= 0) {
                           double var29;
                           var10018 = (var29 = var5 - (var14 + var16)) == 0.0 ? 0 : (var29 < 0.0 ? -1 : 1);
                           if (var9 != false) {
                              break label78;
                           }

                           if (var10018 <= 0) {
                              var10018 = 3 & 5;
                              int var10020 = 3 & 5;
                              break label79;
                           }
                        }
                     }
                  }
               }

               var10018 = 0;
            }

            boolean var24 = true;
         }

         Color var10019;
         label60: {
            Object var20 = var10018;
            var10019 = ScrollableView.isDraggingScrollbarGrip();
            if (var9 == false) {
               if (var10019 != false) {
                  var10019 = var11;
                  Color.darker();
                  Color.getRGB();
                  break label60;
               }

               var10019 = (Color)var20;
            }

            if (var9 == false) {
               Color var25 = var10019;
               var10019 = var11;
               if (var25 != false) {
                  Color.brighter();
                  Color.getRGB();
               } else {
                  Color.getRGB();
               }
            }
         }

         Color var19 = var10019;
         IRenderer2D.drawRectangle(var12, var14, 8.0, var16, (int)var19);
      }

      return 10.0;
   }

   @Override
   public void handleRenderViewContent(WindowView var1, double var2, double var4) {
      int var8 = Ҋ.ж();
      WindowViewHandlerBase$2 var16 = this;
      IRenderer2D var9 = WindowContent.getRenderer();
      IFontRenderer var10 = WindowContent.getFontRenderer();
      Color var11 = WindowHandlerBase.getWindowColor(WindowContent.getWindow());
      Object var12 = WindowContent.getX();
      double var14 = WindowContent.getY();
      boolean var10006 = var1 instanceof ListView;
      if (var8 == 0) {
         if (var10006) {
            ListView var68 = (ListView)var1;
            double var92 = WindowView.getWidth();
            double var96 = WindowView.getHeight();
            int var97 = 2 & 5;
            int var101 = 1;
            IRenderer2D.drawRectangleOutline((double)var68, var92, (double)var68, var96, 1.0F, var97);
            double var73 = var14;
            ListView.getColumns();
            Iterator var75 = List.iterator();

            while (true) {
               if (!Iterator.hasNext()) {
                  break;
               }

               ListView$Column var77 = (ListView$Column)Iterator.next();
               String var78 = ListView$Column.getName();
               double var79 = ListView.getColumnWidth(var77);
               if (var8 != 0) {
                  break;
               }

               label238: {
                  var97 = WindowContent.isHovered(var2, var4);
                  label237:
                  if (var8 == 0) {
                     if (var97 != 0) {
                        double var113;
                        var97 = (var113 = var2 - var73) == 0.0 ? 0 : (var113 < 0.0 ? -1 : 1);
                        if (var8 != 0) {
                           break label237;
                        }

                        if (var97 >= 0) {
                           double var114;
                           var97 = (var114 = var2 - (var73 + var79)) == 0.0 ? 0 : (var114 < 0.0 ? -1 : 1);
                           if (var8 != 0) {
                              break label237;
                           }

                           if (var97 <= 0) {
                              double var115;
                              var97 = (var115 = var4 - var14) == 0.0 ? 0 : (var115 < 0.0 ? -1 : 1);
                              if (var8 != 0) {
                                 break label237;
                              }

                              if (var97 >= 0) {
                                 double var116;
                                 var97 = (var116 = var4 - (var14 + 12.0)) == 0.0 ? 0 : (var116 < 0.0 ? -1 : 1);
                                 if (var8 != 0) {
                                    break label237;
                                 }

                                 if (var97 <= 0) {
                                    var97 = 5 >> 2;
                                    var101 = 5 >> 2;
                                    break label238;
                                 }
                              }
                           }
                        }
                     }

                     var97 = 0;
                  }

                  boolean var103 = true;
               }

               int var80 = var97;
               if (var80 != 0) {
                  ListView$Column var46 = var77;
                  var16.Module_76BBAF.RusherhackImpl12 = var46;
               }

               label218: {
                  INamed var99 = ListView.getSortColumn();
                  if (var8 == 0) {
                     if (var99 == null) {
                        break label218;
                     }

                     var99 = var68;
                     ListView.getSortColumn();
                  }

                  if (var99.equals(var77)) {
                     double var81 = 6.0;
                     double var82 = var73 + var79 - 3.0 - 2.0;
                     double var84 = var14 + 6.0;
                     boolean var85 = ListView.isSortAscending();
                     IRenderer2D.drawOutlinedTriangle(
                        6.0, var85 ? 0.0 : 180.0, (double)0.5F, (double)var11, (float)Color.getRGB(), (int)Color.BLACK, Color.getRGB()
                     );
                  }
               }

               int var110 = 3 & 4;
               boolean var112 = true;
               IRenderer2D.drawOutlinedRectangle(
                  var14, var79, 12.0, (double)0.7F, (float)ColorUtils.transparency(var110, 0.3F), (int)Color.BLACK, Color.getRGB()
               );
               double var106 = var73 + 2.0;
               double var111 = var14 + 2.0;
               boolean var10026 = true;
               int var47 = -1;
               double var49 = var111;
               double var51 = var106;
               IFontRenderer.drawString(var78, var51, var49, var47);
               var73 += var79;
            }

            ListView.getItemView();
            WindowContent.setX((double)var12);
            ListView.getItemView();
            WindowContent.setY(var14 + 12.0);
            ListView.getItemView();
            WindowView.setViewWidth(WindowView.getWidth());
            ListView$ListItemView var10024 = ListView.getItemView();
            WindowView.setViewHeight(WindowView.getHeight() - 12.0);
            var10024.handleRenderViewContent(var68, var2, var4);
            return;
         }

         var10006 = var1 instanceof TabbedView;
      }

      label345: {
         if (var8 == 0) {
            if (var10006) {
               WindowView var74;
               Object var88;
               label325: {
                  var67 = (TabbedView)var1;
                  List var72 = TabbedView.getTabs();
                  if ((var74 = TabbedView.getActiveTabView()) == null) {
                     var88 = List.isEmpty();
                     if (var8 != 0) {
                        break label325;
                     }

                     if (var88 == 0) {
                        int var10011 = 2 & 5;
                        boolean var10013 = true;
                        TabbedView.setActiveTabView((WindowView)List.get(var10011));
                     }
                  }

                  var88 = List.size();
               }

               int var10010 = 2 ^ 3;
               int var10012 = 2 ^ 3;
               if (var8 == 0) {
                  if (var88 == var10010) {
                     var88 = 2 ^ 3;
                     int var90 = 2 ^ 3;
                  } else {
                     var88 = 0;
                     boolean var89 = true;
                  }
               }

               Object var19;
               int var91;
               label313: {
                  var19 = var88;
                  TabbedView.getContent();
                  var91 = List.isEmpty();
                  if (var8 == 0) {
                     if (var91 == 0) {
                        var91 = 3 & 5;
                        int var94 = 3 & 5;
                        break label313;
                     }

                     var91 = 0;
                  }

                  boolean var93 = true;
               }

               Object var21;
               double var23;
               double var25;
               double var27;
               TabbedView var95;
               int var76 = var91;
               var21 = var12;
               var23 = var14;
               var25 = WindowView.getWidth();
               var27 = TabbedView.getTabViewHeight();
               var95 = WindowContent.getWindow() instanceof ResizeableWindow;
               label307:
               if (var8 == 0) {
                  if (var95 != false) {
                     var95 = var67;
                     WindowContent.getWindow();
                     boolean var10016 = Window.getRootView().equals(var67);
                     if (var8 != 0) {
                        break label307;
                     }

                     if (var10016) {
                        if (var8 != 0) {
                           break label307;
                        }

                        if (var76 == 0) {
                           var27 -= 4.0;
                        }
                     }
                  }

                  var95 = (TabbedView)var19;
               }

               label297: {
                  Object var10015;
                  label348: {
                     if (var95 == false) {
                        double var29 = 2.0;
                        var10015 = var10;
                        double var31 = IFontRenderer.getFontHeight() + 4.0;
                        var14++;
                        var21++;
                        var23 += var31 + 1.0;
                        var25 -= 2.0;
                        var27 -= var31 + 1.0;
                        var12++;
                        Iterator var33 = List.iterator();

                        while (Iterator.hasNext()) {
                           WindowView var34 = (WindowView)Iterator.next();
                           String var35 = INamed.getDisplayName();
                           var29 = IFontRenderer.getStringWidth(var35) + 4.0;
                           if (var8 != 0) {
                              break label348;
                           }

                           Object var10021;
                           label280: {
                              var10021 = WindowContent.isHovered(var2, var4);
                              label279:
                              if (var8 == 0) {
                                 if (var10021 != 0) {
                                    double var117;
                                    var10021 = (var117 = var2 - var12) == 0.0 ? 0 : (var117 < 0.0 ? -1 : 1);
                                    if (var8 != 0) {
                                       break label279;
                                    }

                                    if (var10021 >= 0) {
                                       double var118;
                                       var10021 = (var118 = var2 - (var12 + var29)) == 0.0 ? 0 : (var118 < 0.0 ? -1 : 1);
                                       if (var8 != 0) {
                                          break label279;
                                       }

                                       if (var10021 <= 0) {
                                          double var119;
                                          var10021 = (var119 = var4 - (var14 - 1.0)) == 0.0 ? 0 : (var119 < 0.0 ? -1 : 1);
                                          if (var8 != 0) {
                                             break label279;
                                          }

                                          if (var10021 >= 0) {
                                             double var120;
                                             var10021 = (var120 = var4 - (var14 + var31)) == 0.0 ? 0 : (var120 < 0.0 ? -1 : 1);
                                             if (var8 != 0) {
                                                break label279;
                                             }

                                             if (var10021 < 0) {
                                                var10021 = 2 ^ 3;
                                                int var10023 = 2 ^ 3;
                                                break label280;
                                             }
                                          }
                                       }
                                    }
                                 }

                                 var10021 = 0;
                              }

                              boolean var107 = true;
                           }

                           Object var36 = var10021;
                           if (var34 == var74) {
                              var10021 = 3 & 5;
                              int var108 = 3 & 5;
                           } else {
                              var10021 = 0;
                              boolean var109 = true;
                           }

                           Object var37 = var10021;
                           var10021 = (int)var36;
                           if (var8 == 0) {
                              if (var36 != 0) {
                                 WindowView var52 = var34;
                                 var16.Module_76BBAF.C_022E = var52;
                              }

                              var105 = (Color)var37;
                           }

                           label350: {
                              if (var8 == 0) {
                                 if (var105 != 0) {
                                    var105 = var11;
                                    Color.getRGB();
                                    break label350;
                                 }

                                 var105 = (Color)var36;
                              }

                              if (var8 == 0) {
                                 Color var10022 = var105;
                                 var105 = var11;
                                 if (var10022 != false) {
                                    ColorUtils.transparency(Color.getRGB(), 0.35F);
                                    break label350;
                                 }

                                 Color.getRGB();
                              }

                              var105 = ColorUtils.transparency((int)var105, 0.2F);
                           }

                           Color var86 = var105;
                           IRenderer2D.drawRectangle((double)var12, var14, var29, var31, (int)var86);
                           double var38 = var9 + 2.0;
                           double var40 = var14 + 2.0;
                           boolean var10029 = true;
                           int var53 = -1;
                           double var55 = var40;
                           double var57 = var38;
                           IFontRenderer.drawString(var35, var57, var55, var53);
                           var12 += var29 + 2.0;
                        }
                     }

                     if (var8 == 0 && var74 == null) {
                        break label297;
                     }

                     var10015 = var21;
                  }

                  WindowContent.setX((double)var10015);
                  WindowContent.setY(var23);
                  WindowView.setViewWidth(var25);
                  WindowView.setViewHeight((double)var74);
                  IScissorable.scissorBox((double)var21, var23, var25, var27);
                  WindowHandlerBase.getContentHandler();
                  TabbedView var58 = var67;
                  double var60 = var4;
                  double var62 = var2;
                  WindowContentHandlerBase.handleRenderContent(var74, var62, var60, var58);
                  IScissorable.popScissorBox();
               }

               IRenderer2D.drawRectangleOutline(var23, var25, var27, (double)0.7F, (float)var11, Color.getRGB());
               WindowContent.getX();
               Object var10030 = WindowContent.getY();
               IScissorable.scissorBox((double)var67, WindowView.getWidth(), (double)var67, WindowView.getHeight());
               var67.handleRenderViewContent((WindowView)var10030, var2, var4);
               IScissorable.popScissorBox();
               return;
            }

            var87 = var1;
            if (var8 != 0) {
               break label345;
            }

            var10006 = var1 instanceof ScrollableView;
         }

         if (!var10006) {
            var16.handleRenderViewContent(var1, var2, var4);
            return;
         }

         var87 = var1;
      }

      ScrollableView var69 = (ScrollableView)var87;
      Scrollbar var17 = ScrollableView.getScrollbar();
      if (var8 != 0 || ScrollableView.isDraggingScrollbarGrip()) {
         double var10009 = WindowContent.getY() + 1.0;
         WindowView.getHeight();
         double var20 = var69 + Scrollbar.getRenderOffset(ScrollableView.getContentHeight(), (double)var69, WindowView.getHeight() - 3.0);
         ScrollableView.getContentHeight();
         double var22 = (float)(var69 / (WindowView.getHeight() - 3.0));
         double var24 = (var4 - var20 - var69.dragDeltaY) * var22;
         int var10014 = 3 >> 1;
         int var10018 = 5 >> 3;
         boolean var10020 = true;
         Scrollbar.scroll(var24, (var10018 != 0));
         boolean var100 = true;
         double var10017 = 0.0;
         Scrollbar.clamp((boolean)var69, ScrollableView.getContentHeight(), var69 - WindowView.getHeight() + 3.0);
      }

      double var63 = var4;
      double var65 = var2;
      Scrollbar var66 = var17;
      double var18 = C_01EA(var69, var66, var65, var63) + 0.5;
      SimpleView.setViewWidthModifier(-var18);
      double var10025 = WindowContent.getX();
      double var10027 = WindowContent.getY();
      IScissorable.scissorBox((double)var69, WindowView.getWidth() - var18, (double)var69, WindowView.getHeight());
      var10025.handleRenderViewContent(var69, var10027, var4);
      IScissorable.popScissorBox();
   }

   @Override
   public boolean handleViewMouseClicked(WindowView var1, double var2, double var4, int var6) {
      int var9;
      ScrollableView var10001;
      var9 = Ҋ.Rusherhack$13();
      var37 = var1;
      var38 = this;
      var10001 = WindowContent.isHovered(var2, var4);
      label266:
      if (var9 != 0) {
         label264:
         if (var10001 != false) {
            var10001 = var37 instanceof ScrollableView;
            if (var9 != 0) {
               if (var10001 != false) {
                  ScrollableView var10;
                  var10001 = var10 = (ScrollableView)var37;
                  WindowContent.getX();
                  double var13 = var10 + WindowView.getWidth() - 10.0;
                  double var15 = WindowContent.getY();
                  double var17 = WindowView.getHeight();
                  double var19 = ScrollableView.getContentHeight();
                  int var10007 = ScrollableView.canScroll();
                  if (var9 == 0) {
                     break label266;
                  }

                  if (var10007) {
                     double var65;
                     var10007 = (var65 = var2 - var13) == 0.0 ? 0 : (var65 < 0.0 ? -1 : 1);
                     if (var9 == 0) {
                        break label266;
                     }

                     if (var10007 >= 0) {
                        double var66;
                        var10007 = (var66 = var2 - (var13 + 10.0)) == 0.0 ? 0 : (var66 < 0.0 ? -1 : 1);
                        if (var9 == 0) {
                           break label266;
                        }

                        if (var10007 <= 0) {
                           double var67;
                           var10007 = (var67 = var4 - var15) == 0.0 ? 0 : (var67 < 0.0 ? -1 : 1);
                           if (var9 == 0) {
                              break label266;
                           }

                           if (var10007 >= 0) {
                              double var68;
                              var10007 = (var68 = var4 - (var15 + var17)) == 0.0 ? 0 : (var68 < 0.0 ? -1 : 1);
                              if (var9 == 0) {
                                 break label266;
                              }

                              if (var10007 <= 0) {
                                 Scrollbar var21 = ScrollableView.getScrollbar();
                                 var13++;
                                 double var10008 = var15 + 1.0;
                                 var15 = var21 + Scrollbar.getRenderOffset(var17, var19, var17 - 2.0);
                                 var17 = Scrollbar.getRenderHeight(var17, var19, var17 - 2.0);
                                 double var69;
                                 int var10010 = (var69 = var2 - var13) == 0.0 ? 0 : (var69 < 0.0 ? -1 : 1);
                                 if (var9 == 0) {
                                    break label266;
                                 }

                                 if (var10010 >= 0) {
                                    double var70;
                                    var10010 = (var70 = var2 - (var13 + 8.0)) == 0.0 ? 0 : (var70 < 0.0 ? -1 : 1);
                                    if (var9 == 0) {
                                       break label266;
                                    }

                                    if (var10010 <= 0) {
                                       double var71;
                                       var10010 = (var71 = var4 - var15) == 0.0 ? 0 : (var71 < 0.0 ? -1 : 1);
                                       if (var9 == 0) {
                                          break label266;
                                       }

                                       if (var10010 >= 0) {
                                          double var72;
                                          var10010 = (var72 = var4 - (var15 + var17)) == 0.0 ? 0 : (var72 < 0.0 ? -1 : 1);
                                          if (var9 == 0) {
                                             break label266;
                                          }

                                          if (var10010 <= 0) {
                                             int var10013 = 3 >> 1;
                                             ScrollableView.setDraggingGrip((3 >> 1 != 0), var4 - var15);
                                             boolean var64 = true;
                                             return (boolean)var10;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
                  break label264;
               }

               var10001 = var37 instanceof TabbedView;
            }

            if (var9 != 0) {
               label255: {
                  if (var10001 != false) {
                     TabbedView var11 = (TabbedView)var37;
                     var10001 = var38.Module_76BBAF.C_022E;
                     if (var9 == 0) {
                        break label255;
                     }

                     if (var38.Module_76BBAF.C_022E != null) {
                        int var48 = 2 ^ 3;
                        TabbedView.setActiveTabView(var38.Module_76BBAF.C_022E);
                        boolean var10004 = true;
                        return (boolean)var11;
                     }
                  }

                  var10001 = var37;
               }

               var10001 = var10001 instanceof ListView;
            }

            if (var9 == 0) {
               break label266;
            }

            if (var10001 != false) {
               ListView var12 = (ListView)var37;
               if (var38.Module_76BBAF.RusherhackImpl12 != null) {
                  int var49 = 2 ^ 3;
                  ListView.sortByColumn(var38.Module_76BBAF.RusherhackImpl12);
                  boolean var50 = true;
                  return (boolean)var12;
               }
            }
         }

         var10001 = false;
         boolean var10003 = true;
      }

      ScrollableView var39;
      var39 = var10001;
      WindowView var42;
      label218:
      if (var9 != 0
         && var37 instanceof TabbedView var40
         && var9 != 0
         && (var42 = TabbedView.getActiveTabView()) != null
         && var9 != 0
         && WindowContent.isHovered(var2, var4)) {
         Object var26 = var6;
         double var28 = var4;
         double var30 = var2;
         Object var51 = handleViewMouseClicked(var42, var30, var28, (int)var26);
         if (var9 != 0) {
            if (var51 == false) {
               break label218;
            }

            var51 = 4 ^ 5;
            int var10006 = 4 ^ 5;
         }

         var39 = (ScrollableView)var51;
      }

      WindowView.getContent();
      Iterator var41 = List.iterator();

      IClickable var10005;
      while (true) {
         if (Iterator.hasNext()) {
            WindowContent var43 = (WindowContent)Iterator.next();
            var10005 = var38.windowHandler;
            WindowHandlerBase.getContentHandler();
            WindowView var31 = var37;
            Object var32 = var6;
            double var34 = var4;
            double var36 = var2;
            WindowContent var57 = WindowContentHandlerBase.handleMouseClicked(var43, var36, var34, (int)var32, var31);
            if (var9 == 0) {
               break;
            }

            if (var9 != 0) {
               if (var57 != 0) {
                  var39 = 4 ^ 5;
                  if (var9 != 0) {
                     continue;
                  }
               }

               var57 = (WindowContent)var6;
            }

            label272: {
               if (var9 != 0) {
                  int var58 = 3 >> 1;
                  int var63 = 3 >> 1;
                  if (var57 != var58) {
                     continue;
                  }

                  var57 = var43;
                  if (var9 == 0) {
                     break label272;
                  }

                  WindowContent.isHovered(var2, var4);
               }

               if (var57 == 0) {
                  continue;
               }
            }

            if (var9 != 0 && WindowContent.getContextMenu() == null) {
               continue;
            }

            List.addAll(WindowContent.getContextMenu());
            if (var9 != 0) {
               continue;
            }
         }

         var10005 = WindowContent.isHovered(var2, var4);
         break;
      }

      if (var9 != 0) {
         if (var10005 != false) {
            if (var9 == 0) {
               return (boolean)var6;
            }

            int var52 = 4 ^ 5;
            int var59 = 4 ^ 5;
            if (var6 == var52 && (var9 == 0 || WindowContent.getContextMenu() != null)) {
               List.addAll(WindowContent.getContextMenu());
            }
         }

         var10005 = var39;
      }

      return (boolean)var10005;
   }

   public WindowViewHandlerBase$2(Ո var1, Ո var2) {
      Ո var3 = var2;
      WindowViewHandlerBase$2 var4 = this;
      var4.Module_76BBAF = var1;
      this(var3);
   }

   private static class_151 b(class_151 var0) {
      return var0;
   }
}
