package org.rusherhack.client.impl;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.class_155;
import net.minecraft.class_6489;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.plugin.IPlugin;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;

public final class RusherhackImpl19 {
   private final HashSet<RusherhackImpl31> Module_D18B59;
   private final HashSet<RusherhackImpl31> б;
   private static final File C_0290 = new File(org.rusherhack.client.RusherhackImpl49.ˠ, DrawMode.$("whrcnjt"));
   private final HashSet<RusherhackImpl31> Module_03EAC8;
   public static final boolean Module_E56D34 = String.equals(InputBuilder.$("@[AL"));
   private final HashMap<IPlugin, RusherhackImpl31> H = new HashMap<>();

   public static RusherhackImpl31 Module_940F2C(JsonObject var0) {
      int var3 = RusherhackImpl31.Module_43DA93();
      JsonObject var4 = var0;
      JsonObject.getAsJsonPrimitive(InputBuilder.$("dEAN]G\u0019jXHGZ"));
      String var13 = JsonPrimitive.getAsString();
      RusherhackImpl31 var14 = new RusherhackImpl31(var13);
      JsonObject var10003 = JsonObject.has(DrawMode.$("Jfib"));
      if (var3 != 0) {
         if (var10003 != false) {
            JsonObject.getAsJsonPrimitive(InputBuilder.$("zHYL"));
            RusherhackImpl31.Rusherhack$107(JsonPrimitive.getAsString());
         }

         var10003 = var4;
         JsonObject.has(DrawMode.$("Qauwnki"));
      }

      if (var3 != 0) {
         if (var10003 != false) {
            JsonObject.getAsJsonPrimitive(InputBuilder.$("\u007fQ[G@[G"));
            RusherhackImpl31.BooleanSetting$8(JsonPrimitive.getAsString());
         }

         var10003 = var4;
         JsonObject.has(DrawMode.$("Catgumwpnki"));
      }

      if (var3 != 0) {
         if (var10003 != false) {
            JsonObject.getAsJsonPrimitive(InputBuilder.$("mQZW[]Y@@[G"));
            RusherhackImpl31.Module_646CB5(JsonPrimitive.getAsString());
         }

         var10003 = var4;
         JsonObject.has(DrawMode.$("RVK"));
      }

      if (var3 != 0) {
         if (var10003 != false) {
            JsonObject.getAsJsonPrimitive(InputBuilder.$("|fe"));
            RusherhackImpl31.Ԅ(JsonPrimitive.getAsString());
         }

         var10003 = var4;
         JsonObject.has(DrawMode.$("Fqslhvt"));
      }

      if (var3 != 0) {
         if (var10003 != false) {
            JsonArray var10006 = JsonObject.getAsJsonArray(InputBuilder.$("hA]\\FFZ"));
            Class<String[]> var9 = String[].class;
            RusherhackImpl31.K((String[])Gson.fromJson((JsonElement)var10006, var9));
         }

         var10003 = var4;
         JsonObject.has(DrawMode.$("Injbgueap*Rbvtmhjt"));
      }

      if (var3 != 0) {
         if (var10003 != false) {
            JsonArray var15 = JsonObject.getAsJsonArray(InputBuilder.$("y@ZLW[UO@\u0004bLFZ]FZZ"));
            Class<String[]> var10 = String[].class;
            RusherhackImpl31.Rusherhack$141((String[])Gson.fromJson((JsonElement)var15, var10));
         }

         var10003 = var4;
         JsonObject.has(DrawMode.$("Jm\u007fmi)Dkibnct"));
      }

      if (var3 != 0) {
         if (var10003 != false) {
            JsonArray var16 = JsonObject.getAsJsonArray(InputBuilder.$("d]Q]G\u0019j[GR@SZ"));
            Class<String[]> var11 = String[].class;
            RusherhackImpl31.Rusherhack$119((String[])Gson.fromJson((JsonElement)var16, var11));
         }

         var10003 = var4;
         JsonObject.has(DrawMode.$("Fgdatw*Sn`bjbvt"));
      }

      if (var10003 != false) {
         JsonArray var17 = JsonObject.getAsJsonArray(InputBuilder.$("hWJQZG\u0004c@PLZLFZ"));
         Class<String[]> var12 = String[].class;
         RusherhackImpl31.Module_10B7E8((String[])Gson.fromJson((JsonElement)var17, var12));
      }

      return var14;
   }

   public Collection<RusherhackImpl31> Ř() {
      return this.Module_D18B59;
   }

   public Collection<RusherhackImpl31> Տ() {
      return this.Module_03EAC8;
   }

   public Collection<RusherhackImpl31> ƣ() {
      return this.б;
   }

   public HashMap<IPlugin, RusherhackImpl31> Ņ() {
      return this.H;
   }

   private boolean Rusherhack$35(File var1) {
      File.getName();
      return String.endsWith(DrawMode.$("*meu"));
   }

   @Subscribe
   public void Ո(EventRusherHack$Unload var1) {
      int var4 = RusherhackImpl31.Η();
      HashMap.keySet();
      Iterator var5 = Set.iterator();

      do {
         if (!Iterator.hasNext()) {
            HashMap.clear();
            HashSet.clear();
            break;
         }

         IPlugin var10004 = (IPlugin)Iterator.next();
         IPlugin.onUnload();
      } while (var4 == 0);
   }

   public static RusherhackImpl31 Ы(File param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: aload 0
      // 01: astore 6
      // 03: invokestatic org/rusherhack/client/impl/RusherhackImpl31.Module_43DA93 ()I
      // 06: new java/util/zip/ZipFile
      // 09: dup
      // 0a: aload 6
      // 0c: invokespecial java/util/zip/ZipFile.<init> (Ljava/io/File;)V
      // 0f: astore 7
      // 11: istore 3
      // 12: aload 7
      // 14: ldc_w "F\\GAQ[\\HWB\u0019YX\\S@Z\u0007^Z[G"
      // 17: checkcast java/lang/String
      // 1a: invokestatic org/rusherhack/client/api/utils/InputBuilder.$ (Ljava/lang/String;)Ljava/lang/String;
      // 1d: checkcast java/lang/String
      // 20: invokestatic java/util/zip/ZipFile.getEntry (Ljava/lang/String;)Ljava/util/zip/ZipEntry;
      // 23: dup
      // 24: astore 5
      // 26: ifnonnull 41
      // 29: new java/lang/Exception
      // 2c: dup
      // 2d: ldc_w "Whrcnj'ibpf`fpf$iks$akrjc"
      // 30: checkcast java/lang/String
      // 33: invokestatic org/rusherhack/client/api/render/DrawMode.$ (Ljava/lang/String;)Ljava/lang/String;
      // 36: invokespecial java/lang/Exception.<init> (Ljava/lang/String;)V
      // 39: athrow
      // 3a: checkcast java/lang/Throwable
      // 3d: invokestatic org/rusherhack/client/impl/RusherhackImpl19.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 40: athrow
      // 41: aload 7
      // 43: aload 5
      // 45: checkcast java/util/zip/ZipEntry
      // 48: invokestatic java/util/zip/ZipFile.getInputStream (Ljava/util/zip/ZipEntry;)Ljava/io/InputStream;
      // 4b: astore 0
      // 4c: new com/google/gson/stream/JsonReader
      // 4f: dup
      // 50: new java/io/InputStreamReader
      // 53: dup
      // 54: aload 0
      // 55: invokespecial java/io/InputStreamReader.<init> (Ljava/io/InputStream;)V
      // 58: invokespecial com/google/gson/stream/JsonReader.<init> (Ljava/io/Reader;)V
      // 5b: astore 4
      // 5d: getstatic org/rusherhack/client/api/config/JsonConfiguration.GSON Lcom/google/gson/Gson;
      // 60: aload 4
      // 62: ldc com/google/gson/JsonObject
      // 64: astore 14
      // 66: checkcast com/google/gson/stream/JsonReader
      // 69: aload 14
      // 6b: checkcast java/lang/reflect/Type
      // 6e: invokestatic com/google/gson/Gson.fromJson (Lcom/google/gson/stream/JsonReader;Ljava/lang/reflect/Type;)Ljava/lang/Object;
      // 71: checkcast com/google/gson/JsonObject
      // 74: dup
      // 75: astore 8
      // 77: checkcast com/google/gson/JsonObject
      // 7a: invokestatic org/rusherhack/client/impl/RusherhackImpl19.Module_940F2C (Lcom/google/gson/JsonObject;)Lorg/rusherhack/client/impl/RusherhackImpl31;
      // 7d: astore 9
      // 7f: iload 3
      // 80: ifeq a4
      // 83: aload 0
      // 84: ifnull 9f
      // 87: goto 91
      // 8a: checkcast java/lang/Throwable
      // 8d: invokestatic org/rusherhack/client/impl/RusherhackImpl19.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 90: athrow
      // 91: aload 0
      // 92: invokestatic java/io/InputStream.close ()V
      // 95: goto 9f
      // 98: checkcast java/lang/Throwable
      // 9b: invokestatic org/rusherhack/client/impl/RusherhackImpl19.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // 9e: athrow
      // 9f: aload 7
      // a1: invokestatic java/util/zip/ZipFile.close ()V
      // a4: aload 9
      // a6: areturn
      // a7: astore 4
      // a9: aload 0
      // aa: iload 3
      // ab: ifeq bc
      // ae: ifnull d0
      // b1: goto bb
      // b4: checkcast java/lang/Throwable
      // b7: invokestatic org/rusherhack/client/impl/RusherhackImpl19.a (Ljava/lang/Throwable;)Ljava/lang/Throwable;
      // ba: athrow
      // bb: aload 0
      // bc: invokestatic java/io/InputStream.close ()V
      // bf: aload 4
      // c1: goto d2
      // c4: astore 8
      // c6: aload 4
      // c8: aload 8
      // ca: checkcast java/lang/Throwable
      // cd: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // d0: aload 4
      // d2: athrow
      // d3: astore 5
      // d5: aload 7
      // d7: invokestatic java/util/zip/ZipFile.close ()V
      // da: aload 5
      // dc: iload 3
      // dd: ifne eb
      // e0: astore 0
      // e1: aload 5
      // e3: dup
      // e4: aload 0
      // e5: checkcast java/lang/Throwable
      // e8: invokestatic java/lang/Throwable.addSuppressed (Ljava/lang/Throwable;)V
      // eb: athrow
      // try (33 -> 55): 73 java/lang/Throwable
      // try (82 -> 84): 86 java/lang/Throwable
      // try (9 -> 69): 93 java/lang/Throwable
      // try (73 -> 86): 93 java/lang/Throwable
      // try (86 -> 93): 93 java/lang/Throwable
      // try (94 -> 96): 99 java/lang/Throwable
   }

   static {
      String var10000 = InputBuilder.$("F\\GAQ[\\HWB\u001aLZHVEQyX\\S@ZZ");
      String var15 = DrawMode.$("aekwb");
      System.getProperty(var10000, var15);
   }

   public void C_03B5() {
      int var3 = RusherhackImpl31.Module_43DA93();
      RusherhackImpl19 var4 = this;
      boolean var10001 = File.exists();
      if (var3 != 0) {
         if (!var10001) {
            return;
         }

         var10001 = Module_E56D34;
      }

      if (var10001) {
         HashMap var9 = new HashMap();
         HashMap var11;
         if (var3 == 0 || (var11 = org.rusherhack.client.G.Ђ()) != null) {
            HashMap var21 = var9;
            RusherhackImpl19 var20 = var4;
            HashMap.forEach((var2, var3x) -> var20.lambda$load$0(var21, (org.rusherhack.client.Rusherhack$2)var2, (ClassLoader)var3x));
         }

         File[] var31;
         int var12 = (var31 = File.listFiles()).length;
         String var10003 = 5 >> 3;
         boolean var10005 = true;
         Object var7 = var10003;

         while (true) {
            if (var10003 >= var12) {
               HashMap.forEach((var1, var2) -> {
                  RusherhackImpl31 var15 = var2;
                  RusherhackImpl31.Ž();
                  String var10004x = RusherhackImpl31.ģ();
                  String var10006x;
                  if (RusherhackImpl31.C_0199() == null) {
                     var10006x = "";
                  } else {
                     var10006x = DrawMode.$("('");
                     String[] var12x = RusherhackImpl31.C_0199();
                     Object _unused = " by " + String.join((CharSequence)var15, var12x);
                  }

                  String var5x = var10006x;
                  RusherhackImpl31 var6x = var15;
                  String var7x = var10004x;
                  Logger.info("Loading plugin " + var7x + " " + var6x + var5x);

                  try {
                     IPlugin.onLoad();
                     HashMap.put(var1, var15);
                  } catch (Throwable var14) {
                     HashSet.add(var15);
                     InputBuilder.$("oU@XLP\t@F\u0014E[HP\tDEAN]G\u0014R\u0004T\u0014R\u0005T");
                     int var10005x = 1;
                     Object[] var10003x = new Object[3];
                     var10005x = true;
                     var10005x = 2 & 5;
                     boolean var10007x = true;
                     ((Object[])var10005x)[var15] = (int)RusherhackImpl31.Ž();
                     int var10008x = 3 >> 1;
                     ((Object[])(3 >> 1))[var15] = (int)RusherhackImpl31.ģ();
                     boolean var10009x = true;
                     var10003x[2] = var14;
                     Object[] var13x = var10003x;
                     ILog.error((String)var10003x, var13x);
                  }
               });
               break;
            }

            File var8 = var31[var7];
            if (var3 == 0) {
               break;
            }

            var10003 = var4;
            label211:
            if (Rusherhack$35(var8) || var3 == 0) {
               try {
                  var26 = Ы(var8);
               } catch (Exception var25) {
                  RusherhackImpl31 var5 = new RusherhackImpl31("");
                  RusherhackImpl31.Rusherhack$107(File.getName());
                  var10003 = HashSet.add(var5);
                  HashSet.add(var5);
                  String var10006 = "Failed to load plugin " + File.getName();
                  int var10009 = 2 ^ 3;
                  Object[] var10007 = new Object[2 ^ 3];
                  int var46 = 1;
                  var46 = 3 >> 2;
                  boolean var10011 = true;
                  var10007[var46] = var25;
                  Object[] var18 = var10007;
                  ILog.error(var10006, var18);
                  break label211;
               }

               label203: {
                  label202: {
                     var10005 = (boolean)RusherhackImpl31.Module_812EEF();
                     if (var3 != 0) {
                        if (var10005 == null) {
                           break label202;
                        }

                        var10005 = (boolean)var26;
                        if (var3 == 0) {
                           break label203;
                        }

                        RusherhackImpl31.Ž();
                     }

                     if (var10005 != null) {
                        break label203;
                     }
                  }

                  Logger.error("Failed to load plugin " + File.getName() + ": Missing metadata");
                  if (var3 != 0) {
                     break label211;
                  }
               }

               int var37;
               label189: {
                  label188: {
                     label233: {
                        var37 = (int)RusherhackImpl31.BindSetting$2();
                        if (var3 != 0) {
                           if (var37 == null) {
                              break label233;
                           }

                           var37 = (int)var26;
                           RusherhackImpl31.BindSetting$2();
                        }

                        var37 = ((Object[])var37).length;
                        if (var3 == 0) {
                           break label188;
                        }

                        if (var37 > 0) {
                           var37 = 5 >> 2;
                           int var10008 = 5 >> 2;
                           break label189;
                        }
                     }

                     var37 = 0;
                  }

                  boolean var43 = true;
               }

               int var10;
               int var42;
               label176: {
                  label175: {
                     label234: {
                        var10 = var37;
                        var42 = (int)RusherhackImpl31.Module_76BBAF();
                        if (var3 != 0) {
                           if (var42 == null) {
                              break label234;
                           }

                           var42 = (int)var26;
                           RusherhackImpl31.Module_76BBAF();
                        }

                        var42 = ((Object[])var42).length;
                        if (var3 == 0) {
                           break label175;
                        }

                        if (var42 > 0) {
                           var42 = 2 ^ 3;
                           int var48 = 2 ^ 3;
                           break label176;
                        }
                     }

                     var42 = 0;
                  }

                  boolean var49 = true;
               }

               int var27 = var42;
               if (var3 == 0) {
                  continue;
               }

               label163:
               if (var10 == 0) {
                  if (var3 != 0) {
                     if (var27 != 0 && var3 != 0) {
                        break label163;
                     }

                     HashSet.add(var26);
                     int var50 = 2 & 5;
                     boolean var51 = true;
                  }

                  String[] var28 = RusherhackImpl31.ScaledElementBaseImpl();
                  int var6 = var28.length;
                  String var44 = 3 >> 2;
                  String var10010 = 1;
                  String var13 = var44;

                  while (true) {
                     if (!(var44 < var6)) {
                        break;
                     }

                     var44 = var28[var13];
                     class_155.method_16673();
                     var10010 = String.equalsIgnoreCase(class_6489.comp_4025());
                     if (var3 == 0) {
                        break;
                     }

                     if (var3 != 0) {
                        if (var10010 != 0) {
                           var10010 = 3 >> 1;
                           int var10012 = 3 >> 1;
                           break;
                        }

                        var10010 = ++var13;
                     }
                  }

                  if (var10010 == 0) {
                     HashSet.add(var26);
                     Logger.warn("Plugin " + RusherhackImpl31.Ž() + " does not support this version of Minecraft.");
                     if (var3 != 0) {
                        break label163;
                     }
                  }

                  try {
                     URLClassLoaderImpl var29 = new URLClassLoaderImpl(var8);

                     try {
                        IPlugin var30 = URLClassLoaderImpl.Module_EA4702(var26);
                        HashMap.put(var30, var26);
                     } catch (Throwable var23) {
                        Object var10000;
                        label134: {
                           try {
                              var10000 = var29;
                              URLClassLoaderImpl.close();
                           } catch (Throwable var22) {
                              var10000 = var22;
                              break label134;
                           }

                           if (var3 != 0) {
                              throw var23;
                           }
                        }

                        Object var32 = var10000;
                        Throwable.addSuppressed((Throwable)var32);
                        throw var23;
                     }

                     URLClassLoaderImpl.close();
                  } catch (Exception var24) {
                     HashSet.add(var26);
                     var10003 = "Error loading plugin " + RusherhackImpl31.Ž();
                     var37 = 4 ^ 5;
                     Object[] var10004 = new Object[4 ^ 5];
                     int var39 = 1;
                     var39 = 3 >> 2;
                     boolean var45 = true;
                     var10004[var39] = var24;
                     Object[] var19 = var10004;
                     var10003 = var10003;
                     ILog.error(var10003, var19);
                  }
               }
            }

            var7++;
         }
      }
   }

   public RusherhackImpl19() {
      this.Module_D18B59 = new HashSet<>();
      this.Module_03EAC8 = new HashSet<>();
      this.б = new HashSet<>();
      if (Module_E56D34) {
         EventBus.subscribe(this);
      }
   }

   private static Throwable a(Throwable var0) {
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
