package org.rusherhack.core.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.impl.Á;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.serialize.JsonSerializable;

public abstract class Setting<T> implements IFeature, IHideable, JsonSerializable {
   public T defaultValue;
   public boolean shouldSerialize;
   public String displayName;
   public Setting<?> parent;
   public boolean hidden;
   public IFeature attachedFeature;
   public BooleanSupplier visibilityTest;
   public boolean shouldHaveCommand;
   public final List<Setting<?>> subSettings;
   public Consumer<T> consumer;
   public T value;
   public String description;
   public final String name;
   private static boolean Ǐ;
   private static final Map g = new HashMap(13);

   public abstract T parseValue(String var1, boolean var2);

   public Consumer<T> getConsumer() {
      return this.consumer;
   }

   public void reset(boolean var1) {
      Setting var3 = this;
      setValue(var3.defaultValue);
      if (var3 != false) {
         Iterator var2 = List.iterator();

         while (Iterator.hasNext()) {
            Setting var10004 = (Setting)Iterator.next();
            int var10007 = 5 >> 2;
            reset((5 >> 2 != 0));
         }
      }
   }

   public Setting(String var1, String var2, T var3) {
      String var24 = var1;
      Setting var25 = this;
      int var10009 = 3 & 4;
      super();
      String var10 = "";
      var25.displayName = var10;
      String var11 = "";
      var25.description = var11;
      boolean var10011 = true;
      int var12 = var10009;
      var25.hidden = (var12 != 0);
      var25.subSettings = new ArrayList<>();
      Object var13 = null;
      var25.parent = (Setting<?>)var13;
      Object var14 = null;
      var25.attachedFeature = (IFeature)var14;
      Object var15 = null;
      var25.consumer = (Consumer<T>)var15;
      BooleanSupplier var16 = () -> {
         int var10002 = 4 ^ 5;
         return true ^ true;
      };
      var25.visibilityTest = var16;
      int var17;
      int var10010 = var17 = 3 >> 1;
      var25.shouldSerialize = (var17 != 0);
      boolean var10012 = true;
      int var18 = var10010;
      var25.shouldHaveCommand = (var18 != 0);
      String var19 = var24;
      var25.displayName = var19;
      String var10007 = String.toLowerCase();
      String var10008 = RusherhackImpl31.p("b");
      String var20 = Á.Ӿ("\b");
      var10007.name = String.replace(var10008, var20);
      String var21 = var24;
      var25.description = var21;
      String var22;
      String var10003 = var22 = var2;
      var25.defaultValue = (T)var22;
      String var23 = var10003;
      ((Setting)var3).value = (T)var23;
   }

   public Setting<T> onChange(Runnable var1) {
      Runnable var2 = var1;
      return onChange(var1x -> lambda$onChange$1(var2, var1x));
   }

   public void setAttachedFeature(IFeature var1) {
      Setting var4 = this;
      IFeature var9 = var1;
      var4.attachedFeature = var9;
      getSubSettings();
      Iterator var10 = List.iterator();

      while (Iterator.hasNext()) {
         Setting var10004 = (Setting)Iterator.next();
         setAttachedFeature(var1);
      }
   }

   @Override
   public boolean reset() {
      int var10003 = 3 >> 1;
      reset((3 >> 1 != 0));
      boolean var1 = true;
      return (boolean)this;
   }

   public Setting<T> setShouldHaveCommand(boolean var1) {
      boolean var9 = var1;
      Setting var10 = this;
      boolean var8 = var9;
      var10.shouldHaveCommand = var8;
      return var10;
   }

   public void setValueObj(Object var1) {
      Object var2 = var1;
      setValue(var2);
   }

   private boolean ColorSetting$9(JsonElement var1) {
      boolean var4 = BooleanSetting.i();
      int var10001 = JsonElement.isJsonArray();
      if (var4) {
         if (!var10001) {
            var10001 = 2 & 5;
            boolean var14 = true;
            return (var10001 != 0);
         }

         boolean var12 = false;
         boolean var10003 = true;
      }

      JsonElement.getAsJsonArray();
      Iterator var10 = JsonArray.iterator();

      Object var10006;
      label79:
      while (Iterator.hasNext()) {
         JsonElement var6 = (JsonElement)Iterator.next();
         if (var4) {
            var10006 = JsonElement.isJsonObject();
            if (!var4) {
               break;
            }

            if (var10006 == 0) {
               var10006 = var10;
               continue;
            }
         }

         JsonObject var5;
         var10006 = var5 = JsonElement.getAsJsonObject();
         Object var10007 = RusherhackImpl31.p("$#''");
         if (var4) {
            if (!JsonObject.has((String)var10007)) {
               continue;
            }

            var10007 = var5;
            Á.Ӿ(")6*2");
         }

         JsonObject.get((String)var10007);
         String var11 = JsonElement.getAsString();
         Iterator var8 = List.iterator();

         while (Iterator.hasNext()) {
            Setting var9 = (Setting)Iterator.next();
            getName();
            Setting var10013 = String.equalsIgnoreCase(var11);

            while (var10013 != false) {
               var10013 = var9;
               int var10014 = deserialize(var6);
               if (var4) {
                  if (var4) {
                     if (!var10014) {
                        continue label79;
                     }

                     var10014 = 4 ^ 5;
                     int var10016 = 4 ^ 5;
                  }

                  if (!var4) {
                     return (boolean)var10006;
                  }
                  continue label79;
               }
            }
         }
      }

      return (boolean)var10006;
   }

   public List<Setting<?>> getSubSettings() {
      return this.subSettings;
   }

   @Override
   public String getDescription() {
      return this.description;
   }

   public void setParent(Setting<?> var1) {
      Setting var9 = var1;
      var1 = this;
      Setting var8 = var9;
      var1.parent = var8;
   }

   public boolean deserialize(JsonElement var1) {
      boolean var4 = BooleanSetting.i();
      Setting var7 = this;
      boolean var10001 = JsonElement.isJsonObject();
      if (var4) {
         if (var10001 && (!var4 || !JsonElement.isJsonNull())) {
            Setting var8;
            label61: {
               JsonObject var6 = JsonElement.getAsJsonObject();
               var8 = JsonObject.has(RusherhackImpl31.p("4+._q'"));
               label60:
               if (var4) {
                  if (var8 != false) {
                     var8 = var7;
                     boolean var10005 = deserializeValue(JsonObject.get(Á.Ӿ("!&;22")));
                     if (!var4) {
                        break label60;
                     }

                     if (var10005) {
                        int var10007 = 4 ^ 5;
                        break label61;
                     }
                  }

                  var8 = false;
               }

               boolean var9 = true;
            }

            Setting var5 = var8;
            Setting var10004 = JsonObject.has(RusherhackImpl31.p("1? \u0019'>6#,-1"));
            if (var4) {
               if (var10004 != false) {
                  boolean var10006 = ColorSetting$9(JsonObject.get(Á.Ӿ("$25\u001423#.9 $")));
                  if (!var4) {
                     return (boolean)var7;
                  }

                  if (var10006) {
                     var5 = 3 >> 1;
                  }
               }

               var10004 = var5;
            }

            return (boolean)var10004;
         }

         var10001 = false;
         boolean var10003 = true;
      }

      return var10001;
   }

   private JsonElement Ǚ() {
      Setting var5 = this;
      BooleanSetting.i();
      JsonArray var4 = new JsonArray();
      List var10001 = var5.subSettings;
      Iterator var7 = List.iterator();
      List var3 = var10001;

      while (true) {
         Iterator var10002 = Iterator.hasNext();

         int var10004;
         do {
            if (var10002 == false) {
               return var4;
            }

            var10002 = var7;
            Setting var6 = (Setting)Iterator.next();
            var10004 = 5 >> 3;
            boolean var10006 = true;
         } while (var3 == false);

         if (shouldSerialize((var10004 != 0))) {
            JsonArray.add(serialize());
            if (var3 == false) {
               return var4;
            }
         }
      }
   }

   public Setting(String var1, T var2) {
      Object var3 = var2;
      var2 = this;
      this(var1, "", (T)var3);
   }

   public String getFullName() {
      boolean var3 = BooleanSetting.i();
      return this.parent != null ? getFullName() + "." + this.name : this.name;
   }

   public AbstractCommand createCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      Setting var3 = this;
      return new Setting$1(var3, var2, var3);
   }

   public JsonElement serialize() {
      Setting var4 = this;
      boolean var10000 = BooleanSetting.i();
      JsonObject var12 = new JsonObject();
      boolean var3 = var10000;
      String var10001 = "4+._q'";
      String var10003 = Á.Ӿ(")6*2");
      String var9 = getName();
      JsonObject.addProperty((String)var4, var9);
      var10003 = RusherhackImpl31.p(var10003);
      Object var10004 = var4;
      if (var3) {
         JsonElement var10 = serializeValue();
         JsonObject.add((String)var4, var10);
         var10004 = ((Setting)var10003).subSettings;
         if (List.isEmpty()) {
            return var12;
         }

         Á.Ӿ("$25\u001423#.9 $");
      }

      JsonElement var11 = Ǚ();
      JsonObject.add((String)var10004, var11);
      return var12;
   }

   public void addSubSettings(Setting<?>... var1) {
      Setting[] var11 = var1;
      Setting var13 = this;
      List.addAll(Arrays.asList(var11));
      Setting[] var12 = var11;
      int var4 = var12.length;
      int var10001 = 3 ^ 3;
      boolean var10003 = true;

      for (int var5 = var10001; var10001 < var4; var10001 = var5) {
         Setting var14 = var12[var5++];
         Setting var10 = var13;
         var14.parent = var10;
      }
   }

   public abstract boolean deserializeValue(JsonElement var1);

   public Setting<T> setVisibility(BooleanSupplier var1) {
      BooleanSupplier var9 = var1;
      Setting var10 = this;
      BooleanSupplier var8 = var9;
      var10.visibilityTest = var8;
      return var10;
   }

   public Setting<T> onChange(Consumer<T> var1) {
      Consumer var9 = var1;
      Setting var10 = this;
      Consumer var8 = var9;
      var10.consumer = var8;
      return var10;
   }

   public T getDefaultValue() {
      return this.defaultValue;
   }

   public Setting<T> setDescription(String var1) {
      String var9 = var1;
      Setting var10 = this;
      String var8 = var9;
      var10.description = var8;
      return var10;
   }

   @Override
   public String getName() {
      return this.name;
   }

   public Setting<?> getSubSetting(String var1) {
      Setting var7 = this;
      BooleanSetting.ʴ();
      String var10002 = RusherhackImpl31.p("x");
      String var13 = Á.Ӿ("y");
      String.replace(var10002, var13);
      String[] var8;
      String[] var10003 = var8 = String.split(RusherhackImpl31.p("\u0016l"));
      int var10004 = 3 >> 2;
      boolean var10006 = true;
      String var6 = var10003[var10004];
      List var15 = var7.subSettings;
      Iterator var14 = List.iterator();
      List var4 = var15;

      while (Iterator.hasNext()) {
         Setting var5 = (Setting)Iterator.next();
         getName();
         int var10007 = String.equalsIgnoreCase(var6);

         while (var10007 != 0) {
            var10007 = var8.length;
            if (var4 == false) {
               int var10008 = 3 >> 1;
               int var10010 = 3 >> 1;
               if (var10007 > var10008) {
                  var10010 = String.length();
                  int var10013 = 3 >> 1;
                  return getSubSetting(String.substring(var10010 + (3 >> 1)));
               }

               return var5;
            }
         }
      }

      return null;
   }

   public Setting<?> getParent() {
      return this.parent;
   }

   @Deprecated
   public Setting<T> setChangeAction(Runnable var1) {
      Runnable var2 = var1;
      return onChange(var2);
   }

   public List<Setting<?>> getAllSubSettings() {
      Setting var4 = this;
      ArrayList var3 = new ArrayList<>(var4.subSettings);
      Iterator var6 = List.iterator();

      while (Iterator.hasNext()) {
         Setting var5 = (Setting)Iterator.next();
         List.addAll(getAllSubSettings());
      }

      return var3;
   }

   @Override
   public String getReferenceKey() {
      Setting var3 = this;
      StringBuilder var4 = new StringBuilder();
      if (var3.attachedFeature != null) {
         StringBuilder.append(IFeature.getReferenceKey());
         StringBuilder.append(RusherhackImpl31.p("l"));
      }

      StringBuilder.append(Á.Ӿ("423#.9 y"));
      StringBuilder.append(getFullName());
      return StringBuilder.toString();
   }

   @Override
   public String getDisplayName() {
      return this.displayName;
   }

   public T getValue() {
      return this.value;
   }

   @Override
   public boolean isHidden() {
      boolean var3 = BooleanSetting.i();
      boolean var10000 = this.hidden;
      if (var3) {
         label27:
         if (!this.hidden) {
            boolean var10001 = BooleanSupplier.getAsBoolean();
            if (var3) {
               if (!var10001) {
                  break label27;
               }

               var10001 = false;
               boolean var10003 = true;
            }

            return var10001;
         }

         var10000 = true;
         boolean var10002 = true;
      }

      return var10000;
   }

   public boolean shouldHaveCommand() {
      return this.shouldHaveCommand;
   }

   public boolean isHiddenByDefault() {
      return this.hidden;
   }

   public Setting<T> setHidden(boolean var1) {
      boolean var9 = var1;
      Setting var10 = this;
      boolean var8 = var9;
      var10.hidden = var8;
      return var10;
   }

   public void setValue(T var1) {
      boolean var4 = BooleanSetting.ʴ();
      Object var10 = var1;
      var1 = this;
      Setting var12 = var1;
      if (!var4) {
         if (var1.value == var10) {
            return;
         }

         var12 = var1;
         Object var9 = var10;
         var1.value = (T)var9;
      }

      if (var4 || var12.consumer != null) {
         Consumer.accept(var10);
      }
   }

   public Setting<T> setShouldSerialize(boolean var1) {
      boolean var9 = var1;
      Setting var10 = this;
      boolean var8 = var9;
      var10.shouldSerialize = var8;
      return var10;
   }

   @Override
   public boolean shouldSerialize(boolean var1) {
      Setting var2 = this;
      return var2.shouldSerialize;
   }

   public void setDisplayName(String var1) {
      String var9 = var1;
      Setting var10 = this;
      String var8 = var9;
      var10.displayName = var8;
   }

   public abstract String getDisplayValue();

   public abstract JsonElement serializeValue();

   public static void Ǭ(boolean var0) {
      Ǐ = var0;
   }

   public static boolean ԉ() {
      return Ǐ;
   }

   public static boolean ResizeableWindowImpl3() {
      boolean var0 = ԉ();
      return !var0;
   }

   static {
      Ǭ(false);
   }

   private static class_151 b(class_151 var0) {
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
