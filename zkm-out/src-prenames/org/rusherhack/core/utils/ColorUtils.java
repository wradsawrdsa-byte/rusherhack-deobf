package org.rusherhack.core.utils;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.bind.BindManagerBase;

public final class ColorUtils {
   public static final HashMap<String[], Color> COLOR_MAP = new HashMap<>();
   private static final Map d = new HashMap(13);

   public static int getRainbowRGB(long var0, float var2, float var3, float var4) {
      float var9 = var4;
      var4 = var2;
      long var7 = System.currentTimeMillis() + var0;
      var4 = Math.max(360.0F / (0.05F * var4), 1.0F);
      return Color.HSBtoRGB((float)(var7 % (int)var4) / var4, var3, var9);
   }

   public static Color transparency(Color var0, int var1) {
      int var2 = var1;
      Color var3 = var0;
      new Color();
      Object var10003 = Color.getRed();
      this(Color.getGreen(), (int)var3, Color.getBlue(), var2);
      return (Color)var10003;
   }

   public static Color getRainbow(long var0, float var2, float var3, float var4) {
      float var5 = var4;
      var4 = var2;
      return new Color(getRainbowRGB(var0, var4, var3, var5));
   }

   public static int getHex(int var0, int var1, int var2, int var3) {
      int var4 = var3;
      var3 = var0;
      boolean var10003 = true;
      int var6 = var4 << 24;
      boolean var10004 = true;
      var6 |= var3 << 16;
      var10004 = true;
      return var6 | var1 << 8 | var2;
   }

   public static int getGradientRGB(Color[] var0, long var1, float var3) {
      Color[] var8 = var0;
      int var10000 = Timer.ƫ();
      int[] var10001 = new int[var8.length];
      int var10003 = 1;
      int[] var7 = var10001;
      int var6 = var10000;
      int[] var17 = (int[])(3 & 4);
      boolean var10002 = true;
      int[] var16 = var17;

      while (true) {
         if (var17 < var8.length) {
            var17 = var7;
            var10001 = var16;
            Color var19 = var8[var16];
            var10003 = Color.getRGB();
            var16++;
            var10001[var19] = var10003;
            if (var6 == 0) {
               continue;
            }
            break;
         }

         float var13 = var3;
         long var14 = var1;
         var17 = (int[])getGradientRGB(var7, var14, var13);
         break;
      }

      return (int)var17;
   }

   public static int transparency(int var0, int var1) {
      int var2 = var1;
      var1 = var0;
      boolean var10003 = true;
      int var4 = var2 << 24;
      boolean var10004 = true;
      int var10001 = var1 >> 16;
      var10004 = true;
      var10001 &= 255;
      var10004 = true;
      var4 |= var10001 << 16;
      var10004 = true;
      var10001 = var1 >> 8;
      var10004 = true;
      var10001 &= 255;
      var10004 = true;
      var4 |= var10001 << 8;
      var10004 = true;
      return var4 | var1 & 0xFF;
   }

   public static int interpolateColor(int var0, int var1, double var2) {
      int var7 = var0;
      float[] var14 = getRGBA(var7);
      Timer.ƫ();
      float[] var15 = getRGBA(var1);
      int var10005 = 2 & 5;
      int var10007 = 1;
      double var10004 = var14[var10005];
      var10007 = 3 ^ 3;
      int var10009 = 1;
      float var10006 = var15[var10007];
      int var10008 = 2 & 5;
      boolean var10010 = true;
      double var8 = var10004 + var2 * (var10006 - var14[var10008]);
      int var33 = 5 >> 2;
      double var10003 = var14[5 >> 2];
      var10008 = 4 ^ 5;
      float var31 = var15[4 ^ 5];
      var10009 = 2 ^ 3;
      double var10 = var10003 + var2 * (var31 - var14[2 ^ 3]);
      boolean var32 = true;
      double var10002 = var14[2];
      boolean var36 = true;
      float var27 = var15[2];
      boolean var39 = true;
      double var12 = var10002 + var2 * (var27 - var14[2]);
      boolean var28 = true;
      double var10001 = var14[3];
      boolean var34 = true;
      float var25 = var15[3];
      var36 = true;
      var2 = var10001 + var2 * (var25 - var14[3]);
      var8 *= 255.0;
      var10 *= 255.0;
      var12 *= 255.0;
      double var17;
      long var10000 = Math.round(var17 = var2 * 255.0);
      boolean var26 = true;
      var10000 <<= 24;
      long var23 = Math.round(var8);
      boolean var29 = true;
      var10000 |= var23 << 16;
      long var24 = Math.round(var10);
      boolean var30 = true;
      return (int)(var10000 | var24 << 8 | Math.round(var12));
   }

   static {
      int var10003 = 3 & 5;
      String[] var10001 = new String[3 & 5];
      int var0 = 1;
      var0 = 3 >> 2;
      int var10005 = 1;
      var10001[var0] = WindowViewHandlerBase.$("\u000bu\bz\u0002");
      HashMap.put(var10001, Color.BLACK);
      int var10004 = 5 >> 2;
      String[] var10002 = new String[5 >> 2];
      int var3 = 1;
      var3 = 3 >> 2;
      int var10006 = 1;
      var10002[var3] = BindManagerBase.$(" \u00177\u001e");
      HashMap.put(var10002, Color.BLUE);
      var10005 = 3 & 5;
      String[] var2 = new String[3 & 5];
      int var7 = 1;
      var7 = 5 >> 3;
      int var10007 = 1;
      var2[var7] = WindowViewHandlerBase.$("z\u0010x\u0007");
      HashMap.put(var2, Color.CYAN);
      var10006 = true;
      String[] var5 = new String[2];
      var10006 = true;
      var10006 = 2 & 5;
      int var10008 = 1;
      var5[var10006] = BindManagerBase.$("&\u001a0\u0010%\t#\u0002");
      var10008 = 3 >> 1;
      var5[3 >> 1] = WindowViewHandlerBase.$("}\bk\u0002~\u001b|\u0010");
      HashMap.put(var5, Color.DARK_GRAY);
      var10007 = true;
      String[] var9 = new String[2];
      var10007 = true;
      var10007 = 3 ^ 3;
      int var10009 = 1;
      var9[var10007] = BindManagerBase.$("%\t#\u0002");
      var10009 = 3 >> 1;
      var9[3 >> 1] = WindowViewHandlerBase.$("~\u001b|\u0010");
      HashMap.put(var9, Color.GRAY);
      var10008 = 3 >> 1;
      String[] var13 = new String[3 >> 1];
      int var20 = 1;
      var20 = 2 & 5;
      int var10010 = 1;
      var13[var20] = BindManagerBase.$("\u001c0\u001e'\u0015");
      HashMap.put(var13, Color.GREEN);
      var10009 = 3 >> 1;
      String[] var17 = new String[3 >> 1];
      int var25 = 1;
      var25 = 3 >> 2;
      int var10011 = 1;
      var17[var25] = WindowViewHandlerBase.$("`\fu\u0005v\u001e");
      HashMap.put(var17, Color.YELLOW);
      var10010 = 3 >> 1;
      String[] var22 = new String[3 >> 1];
      int var29 = 1;
      var29 = 5 >> 3;
      int var10012 = 1;
      var22[var29] = BindManagerBase.$("\u0017+\u001c*\u000f%\t#\u0002");
      HashMap.put(var22, Color.LIGHT_GRAY);
      var10011 = 5 >> 2;
      String[] var27 = new String[5 >> 2];
      int var33 = 1;
      var33 = 3 & 4;
      int var10013 = 1;
      var27[var33] = WindowViewHandlerBase.$("\u0004x\u000e|\u0007m\b");
      HashMap.put(var27, Color.MAGENTA);
      var10012 = 4 ^ 5;
      String[] var31 = new String[4 ^ 5];
      int var37 = 1;
      var37 = 2 & 5;
      int var10014 = 1;
      var31[var37] = BindManagerBase.$("2\u000e0\u000b.\u001e");
      HashMap.put(var31, new Color(8323327));
      var10013 = 5 >> 2;
      String[] var35 = new String[5 >> 2];
      int var41 = 1;
      var41 = 3 ^ 3;
      int var10015 = 1;
      var35[var41] = WindowViewHandlerBase.$("v\u001bx\u0007~\f");
      HashMap.put(var35, Color.ORANGE);
      var10014 = 4 ^ 5;
      String[] var39 = new String[4 ^ 5];
      int var45 = 1;
      var45 = 3 & 4;
      int var10016 = 1;
      var39[var45] = BindManagerBase.$("2\u0012,\u0010");
      HashMap.put(var39, Color.PINK);
      var10015 = 2 ^ 3;
      String[] var43 = new String[2 ^ 3];
      int var49 = 1;
      var49 = 2 & 5;
      boolean var10017 = true;
      var43[var49] = WindowViewHandlerBase.$("\u001b|\r");
      HashMap.put(var43, Color.RED);
      var10016 = 5 >> 2;
      String[] var47 = new String[5 >> 2];
      int var52 = 1;
      var52 = 3 >> 2;
      boolean var10018 = true;
      var47[var52] = BindManagerBase.$("\f*\u00126\u001e");
      HashMap.put(var47, Color.WHITE);
   }

   public static Color parseColor(String var0) {
      String var5 = var0;
      Object var10000 = Timer.ƫ();
      Color var4 = null;
      Set var10002 = HashMap.keySet();
      Iterator var11 = Set.iterator();
      Set var3 = var10002;

      label105:
      while (true) {
         Iterator var10003 = Iterator.hasNext();

         label101:
         while (true) {
            String var10004;
            if (var10003 != false) {
               var10003 = var11;
               String[] var6;
               String[] var7 = var6 = (String[])Iterator.next();
               int var8 = var7.length;
               var10004 = 3 & 4;
               boolean var10006 = true;
               if (var3 == false) {
                  String var9 = var10004;

                  while (true) {
                     if (!(var10004 < var8)) {
                        continue label105;
                     }

                     var10004 = var7[var9];
                     boolean var10005 = String.equalsIgnoreCase(var5);
                     if (var3 != false) {
                        continue label101;
                     }

                     if (var3 == false) {
                        if (var10005) {
                           var4 = (Color)HashMap.get(var6);
                           if (var3 == false) {
                              continue label105;
                           }
                        }

                        var9++;
                     }
                  }
               }
            } else {
               if (var3 != false) {
                  return (Color)var10000;
               }

               if (var4 != null) {
                  break;
               }

               var10004 = 3 >> 1;
            }

            label111: {
               String var13;
               var0 = var10004;
               var13 = String.startsWith(WindowViewHandlerBase.$("J"));
               label75:
               if (var3 == false) {
                  if (var13 != false) {
                     var13 = var5;
                     int var14 = String.length();
                     if (var3 != false) {
                        break label75;
                     }

                     boolean var10009 = true;
                     if (var14 == 7) {
                        var14 = 3 ^ 3;
                        boolean var10008 = true;
                        var0 = var14;
                        if (var3 == false) {
                           break label111;
                        }
                     }
                  }

                  var13 = var5;
                  String.toLowerCase();
                  String.startsWith(BindManagerBase.$("r\u0003"));
               }

               if (var3 == false) {
                  if (var13 == false) {
                     break label111;
                  }

                  var13 = var5;
                  String.length();
               }

               int var16 = 8;
               boolean var19 = true;
               if (var3 == false) {
                  if (var13 != 8) {
                     break label111;
                  }

                  var13 = 3 >> 2;
                  boolean var17 = true;
               }

               var0 = var13;
            }

            try {
               Color var18 = new Color();
               this(Long.intValue(), (boolean)var0);
               return var18;
            } catch (NumberFormatException var10) {
               break;
            }
         }

         return var4;
      }
   }

   public static float[] getRGBA(int var0) {
      int var6 = var0;
      boolean var10003 = true;
      int var10000 = var6 >> 24;
      var10003 = true;
      float var3 = (var10000 & 0xFF) / 255.0F;
      var10003 = true;
      var10000 = var6 >> 16;
      var10003 = true;
      float var4 = (var10000 & 0xFF) / 255.0F;
      var10003 = true;
      var10000 = var6 >> 8;
      var10003 = true;
      float var5 = (var10000 & 0xFF) / 255.0F;
      var10003 = true;
      float var7 = (var6 & 0xFF) / 255.0F;
      int var10002 = 1;
      float[] var10 = new float[4];
      var10002 = true;
      var10002 = 3 & 4;
      int var10004 = 1;
      var10[var10002] = var4;
      var10004 = 5 >> 2;
      var10[5 >> 2] = var5;
      boolean var20 = true;
      var10[2] = var7;
      var20 = true;
      var10[3] = var3;
      return var10;
   }

   public static int transparency(int var0, float var1) {
      float var2 = var1;
      int var3 = var0;
      return transparency(var3, (int)(var2 * 255.0F));
   }

   public static Color transparency(Color var0, float var1) {
      float var2 = var1;
      Color var3 = var0;
      new Color();
      Object var10003 = Color.getRed();
      this(Color.getGreen(), (int)var3, Color.getBlue(), (int)(var2 * 255.0F));
      return (Color)var10003;
   }

   public static int getGradientRGB(int[] var0, long var1, float var3) {
      float var7 = var3;
      int[] var13 = var0;
      var1 = System.currentTimeMillis() + var1;
      float var8 = Math.max(360.0F / (0.05F * var7), 1.0F);
      float var9;
      int var12 = (int)(var9 = (float)(var1 % (int)var8) / var8 * var13.length);
      float var10 = var9 - var12;
      int var2 = var13[var12];
      int var10003 = 3 >> 1;
      int var6 = var13[(var12 + (3 >> 1)) % var13.length];
      return interpolateColor(var2, var6, var10);
   }

   public static int blendColors(int[] var0, float var1) {
      int[] var4 = var0;
      float var8;
      int var6 = (int)(var8 = var1 * var4.length);
      var1 = var8 - var6;
      int var10002 = var4.length;
      int var10005 = 3 & 5;
      int var5 = var4[Math.min(var6, var10002 - (3 & 5))];
      int var10003 = 3 & 5;
      int var7 = var4[(var6 + (3 & 5)) % var4.length];
      return interpolateColor(var5, var7, var1);
   }

   public static int brightness(int var0, float var1) {
      int var4 = var0;
      boolean var10003 = true;
      int var10000 = var4 >> 16;
      var10003 = true;
      var10000 &= 255;
      int var10004 = 1;
      int var10001 = var4 >> 8;
      var10004 = true;
      var10001 &= 255;
      boolean var10005 = true;
      float[] var5;
      float[] var7 = var5 = Color.RGBtoHSB(var10000, var10001, var4 & 0xFF, (float[])null);
      var10001 = 2 & 5;
      var10003 = true;
      float var8 = var7[var10001];
      var10004 = 4 ^ 5;
      float var11 = var5[4 ^ 5];
      var10005 = true;
      return Color.HSBtoRGB(var8, var11, var5[2] * var1);
   }

   public static Color getGradient(Color[] var0, long var1, float var3) {
      Color[] var7 = var0;
      int[] var10000 = new int[var7.length];
      boolean var10002 = true;
      int[] var6 = var10000;
      var10000 = (int[])(5 >> 3);
      var10002 = true;
      int[] var15 = var10000;

      while (var10000 < var7.length) {
         var10000 = var6;
         int[] var10001 = var15;
         Color var18 = var7[var15];
         int var10003 = Color.getRGB();
         var15++;
         var10001[var18] = var10003;
      }

      float var12 = var3;
      long var13 = var1;
      return new Color(getGradientRGB(var6, var13, var12));
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
