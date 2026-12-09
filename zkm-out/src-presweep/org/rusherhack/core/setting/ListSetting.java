package org.rusherhack.core.setting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.class_151;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.INamed;

public abstract class ListSetting<T> extends Setting<ListSetting$ListHolder<T>> implements Iterable<T> {
   private final boolean Module_8131F5;
   private static final Map j = new HashMap(13);

   public AbstractCommand createClearCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      ListSetting var3 = this;
      return new ListSetting$6(var3, var2, WindowViewHandlerBase.$("\nu\fx\u001b"), StringCapture.$("\f#*.=<o;'*o#&<;"));
   }

   public Collection<T> getList() {
      return ((ListSetting$ListHolder)Setting.getValue()).ӊ;
   }

   public ListSetting<T> setDescription(String var1) {
      String var2 = var1;
      ListSetting var3 = this;
      return (ListSetting<T>)var3.setDescription(var2);
   }

   public ListSetting(String var1, T... var2) {
      Object[] var3 = var2;
      ListSetting var4 = this;
      this(var1, "", new ArrayList<>(List.of((T[])var3)));
   }

   @Override
   public AbstractCommand createCommand(AbstractCommand var1) {
      boolean var4 = BooleanSetting.i();
      ListSetting var5 = this;
      Setting$SettingCommand var6;
      if (var5.Module_8131F5) {
         var6 = new ListSetting$1(var5, var1, var5);
      } else {
         var6 = new ListSetting$2(var5, var1, var5);
      }

      IFeature var10001 = var1 = createAddCommand(var6);
      if (var4) {
         if (var10001 != null) {
            AbstractCommand.registerSubCommand(var1);
         }

         var10001 = var5;
         var1 = createRemoveCommand(var6);
      }

      if (var4) {
         if (var10001 != null) {
            AbstractCommand.registerSubCommand(var1);
         }

         var10001 = var5;
         var1 = createListCommand(var6);
      }

      if (var4) {
         if (var10001 != null) {
            AbstractCommand.registerSubCommand(var1);
         }

         var10001 = var5;
         var1 = createClearCommand(var6);
      }

      if (var10001 != null) {
         AbstractCommand.registerSubCommand(var1);
      }

      return var6;
   }

   public boolean add(T var1) {
      boolean var4 = BooleanSetting.i();
      Object var5 = var1;
      var1 = this;
      getList();
      boolean var6;
      boolean var10002 = var6 = Collection.add(var5);
      if (var4) {
         if (var10002 && (!var4 || var1.consumer != null)) {
            Consumer.accept((ListSetting$ListHolder)Setting.getValue());
         }

         var10002 = var6;
      }

      return var10002;
   }

   public AbstractCommand createRemoveCommand(AbstractCommand var1) {
      AbstractCommand var5 = var1;
      ListSetting var7 = this;
      BooleanSetting.i();
      ListSetting$4 var6;
      ListSetting$4 var10001 = var6 = new ListSetting$4(
         var7, var5, StringCapture.$("=*\" 9*"), WindowViewHandlerBase.$(";|\u0004v\u001f|\u001a9\u000fk\u0006tIm\u0001|Iu\u0000j\u001d")
      );
      int var10004 = 1;
      String[] var10002 = new String[3];
      var10004 = true;
      var10004 = 3 & 4;
      int var10006 = 1;
      var10002[var10004] = StringCapture.$("=\"");
      var10006 = 3 & 5;
      var10002[3 & 5] = WindowViewHandlerBase.$("}\fu\fm\f");
      boolean var11 = true;
      var10002[2] = StringCapture.$("+*#");
      AbstractCommand.addAliases(var10002);
      ListSetting$4 var4 = var10001;
      if (var4 == false) {
         Setting.Ǭ(false);
      }

      return var6;
   }

   public ListSetting<T> setShouldSerialize(boolean var1) {
      boolean var2 = var1;
      ListSetting var3 = this;
      return (ListSetting<T>)var3.setShouldSerialize(var2);
   }

   public boolean contains(T var1) {
      Object var2 = var1;
      getList();
      return Collection.contains(var2);
   }

   public boolean removeAll(T... var1) {
      boolean var4 = BooleanSetting.ʴ();
      Object[] var5 = var1;
      ListSetting var7 = this;
      getList();
      boolean var6;
      boolean var10002 = var6 = Collection.removeAll(Arrays.asList(var5));
      if (!var4) {
         if (var10002 && (var4 || var7.consumer != null)) {
            Consumer.accept((ListSetting$ListHolder)Setting.getValue());
         }

         var10002 = var6;
      }

      return var10002;
   }

   public abstract JsonElement serializeElement(T var1);

   public ListSetting(String var1, String var2, boolean var3, Collection<T> var4) {
      Collection var13 = var4;
      ListSetting var14 = this;
      BooleanSetting.i();
      int var10013 = 4 ^ 5;
      this(var1, var2, new ListSetting$ListHolder<>(new AtomicBoolean(true ^ true), var13));
      var14.Module_8131F5 = var3;
      int var10008 = 2 ^ 3;
      ListSetting$ListHolder var12 = new ListSetting$ListHolder(new AtomicBoolean(true ^ true), List.copyOf(var13));
      var14.defaultValue = (T)var12;
   }

   public boolean addAll(T... var1) {
      boolean var4 = BooleanSetting.ʴ();
      Object[] var5 = var1;
      ListSetting var7 = this;
      getList();
      boolean var6;
      boolean var10002 = var6 = Collection.addAll(Arrays.asList(var5));
      if (!var4) {
         if (var10002 && (var4 || var7.consumer != null)) {
            Consumer.accept((ListSetting$ListHolder)Setting.getValue());
         }

         var10002 = var6;
      }

      return var10002;
   }

   public ListSetting$ListHolder<T> parseValue(String var1, boolean var2) {
      boolean var5;
      label63: {
         var5 = BooleanSetting.ʴ();
         String var10 = var1;
         var14 = this;
         String var10001 = String.startsWith(StringCapture.$("\u0014"));
         if (!var5) {
            if (var10001 == false) {
               break label63;
            }

            var10001 = var10;
            String.endsWith(WindowViewHandlerBase.$("4"));
         }

         if (!var5) {
            if (var10001 == false) {
               break label63;
            }

            int var17 = 3 & 5;
            int var10003 = 3 & 5;
         }

         int var10004 = String.length();
         int var10007 = 3 & 5;
         String var11 = String.substring((int)var10, var10004 - (3 & 5));
      }

      ArrayList var6 = new ArrayList();
      String[] var12;
      int var7 = (var12 = String.split(StringCapture.$("c"))).length;
      ListSetting var18 = 3 & 4;
      boolean var10006 = true;
      ListSetting var8 = var18;

      while (true) {
         if (!(var18 < var7)) {
            if (var2) {
               Iterator var13 = ArrayList.iterator();

               while (Iterator.hasNext()) {
                  Object var15 = Iterator.next();
                  add(var15);
               }
            }
            break;
         }

         String var9 = var12[var8];
         if (var5) {
            break;
         }

         var18 = var14;
         Object var16;
         if ((var16 = parseElement(var9)) != null || var5) {
            ArrayList.add(var16);
         }

         var8++;
      }

      ListSetting$ListHolder var10005 = new ListSetting$ListHolder();
      this(((ListSetting$ListHolder)Setting.getValue()).Գ, var6);
      return var10005;
   }

   public ListSetting(String var1, String var2, T... var3) {
      Object[] var4 = var3;
      ListSetting var5 = this;
      this(var1, var2, new ArrayList<>(List.of((T[])var4)));
   }

   @Override
   public JsonElement serializeValue() {
      JsonObject var6 = new JsonObject();
      WindowViewHandlerBase.$("\u001dv\u000e~\u0005|\r");
      AtomicBoolean var10003 = ((ListSetting$ListHolder)Setting.getValue()).Գ;
      Boolean var11 = AtomicBoolean.get();
      JsonObject.addProperty((String)var10003, var11);
      JsonArray var4 = new JsonArray();
      getList();
      Iterator var13 = Collection.iterator();

      while (Iterator.hasNext()) {
         JsonElement var3 = (JsonElement)Iterator.next();
         if ((var3 = serializeElement(var3)) != null) {
            JsonArray.add(var3);
         }
      }

      String var10008 = StringCapture.$("#&<;");
      JsonArray var12 = var4;
      JsonObject.add(var10008, (JsonElement)var12);
      return var6;
   }

   public String[] getElementAttributes(T var1) {
      Object var2 = var1;
      var1 = (int)this;
      if (var2 == null) {
         int var8 = 4 ^ 5;
         String[] var5 = new String[4 ^ 5];
         int var9 = 1;
         var9 = 5 >> 3;
         boolean var11 = true;
         var5[var9] = WindowViewHandlerBase.$("W\bt\f");
         return var5;
      } else {
         int var10002 = 1;
         String[] var4 = new String[1];
         var10002 = true;
         var10002 = 2 & 5;
         boolean var10004 = true;
         ((Object[])var10002)[var3] = (int)getElementDisplayName(var2);
         return var4;
      }
   }

   public boolean remove(T var1) {
      boolean var4 = BooleanSetting.ʴ();
      Object var5 = var1;
      var1 = this;
      getList();
      boolean var6;
      boolean var10002 = var6 = Collection.remove(var5);
      if (!var4) {
         if (var10002 && (var4 || var1.consumer != null)) {
            Consumer.accept((ListSetting$ListHolder)Setting.getValue());
         }

         var10002 = var6;
      }

      return var10002;
   }

   public ListSetting<T> onChange(Consumer<ListSetting$ListHolder<T>> var1) {
      Consumer var2 = var1;
      ListSetting var3 = this;
      return (ListSetting<T>)var3.onChange(var2);
   }

   public ListSetting(String var1, String var2, boolean var3, T... var4) {
      Object[] var5 = var4;
      ListSetting var6 = this;
      this(var1, var2, var3, new ArrayList<>(List.of((T[])var5)));
   }

   public AbstractCommand createListCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      ListSetting var3 = this;
      return new ListSetting$5(var3, var2, WindowViewHandlerBase.$("u\u0000j\u001d"), StringCapture.$("\u0003&<;<o;'*o*#*\"*!;<o )o;'*o#&<;"));
   }

   public void clear() {
      boolean var3 = BooleanSetting.ʴ();
      Collection var10002 = getList();
      Collection.clear();
      if (var3 || ((Setting)var10002).consumer != null) {
         Consumer.accept((ListSetting$ListHolder)Setting.getValue());
      }
   }

   public String getDisplayString() {
      boolean var3 = BooleanSetting.ʴ();
      if (this.attachedFeature != null) {
         INamed.getDisplayName();
         return this + " " + Setting.getDisplayName();
      } else {
         return Setting.getDisplayName();
      }
   }

   @Override
   public boolean deserializeValue(JsonElement var1) {
      label80: {
         boolean var4;
         JsonPrimitive var12;
         var4 = BooleanSetting.i();
         var6 = var1;
         var9 = this;
         var12 = var6 instanceof JsonPrimitive;
         label75:
         if (var4) {
            if (var12 != false) {
               JsonPrimitive var5;
               var12 = var5 = (JsonPrimitive)var6;
               boolean var10001 = JsonPrimitive.isBoolean();
               if (!var4) {
                  break label75;
               }

               if (var10001) {
                  setToggled(JsonPrimitive.getAsBoolean());
                  if (var4) {
                     break label80;
                  }
               }
            }

            var12 = var6 instanceof JsonObject;
         }

         if (!var4) {
            return (boolean)var12;
         }

         if (var12 == false) {
            boolean var14 = true;
            return false;
         }

         JsonObject var7 = (JsonObject)var6;
         JsonObject var13 = JsonObject.has(WindowViewHandlerBase.$("\u001dv\u000e~\u0005|\r"));
         if (var4) {
            if (var13 != false) {
               JsonObject.get(StringCapture.$("; ((#*+"));
               setToggled(JsonElement.getAsBoolean());
            }

            var13 = var7;
            JsonObject.has(WindowViewHandlerBase.$("u\u0000j\u001d"));
         }

         if (!var4) {
            return (boolean)var13;
         }

         if (var13 != false) {
            String var10002 = "#&<;";
            clear();
            JsonObject.getAsJsonArray(StringCapture.$((String)var9));
            Iterator var8 = JsonArray.iterator();

            while (Iterator.hasNext()) {
               JsonElement var10 = (JsonElement)Iterator.next();
               Object var10007 = var10;
               if (var4) {
                  Object var11;
                  if ((var11 = deserializeElement(var10)) == null) {
                     continue;
                  }

                  var10007 = var9;
               }

               add(var10007);
            }
         }
      }

      boolean var10003 = true;
      return true;
   }

   public ListSetting<T> setHidden(boolean var1) {
      boolean var2 = var1;
      ListSetting var3 = this;
      return (ListSetting<T>)var3.setHidden(var2);
   }

   public ListSetting<T> onChange(Runnable var1) {
      Runnable var2 = var1;
      ListSetting var3 = this;
      return (ListSetting<T>)var3.onChange(var2);
   }

   public AbstractCommand createAddCommand(AbstractCommand var1) {
      AbstractCommand var2 = var1;
      ListSetting var3 = this;
      return new ListSetting$3(var3, var2, StringCapture.$(".++"), WindowViewHandlerBase.$("X\r}\u001a9\u001dvIm\u0001|Iu\u0000j\u001d"));
   }

   @Override
   public String getDisplayValue() {
      return AtomicBoolean.toString();
   }

   @Override
   public void reset(boolean var1) {
      boolean var5 = var1;
      BooleanSetting.i();
      AtomicBoolean var10003 = ((ListSetting$ListHolder)Setting.getDefaultValue()).Գ;
      setToggled(AtomicBoolean.get());
      AtomicBoolean var4 = var10003;
      getList();
      Collection.clear();
      if (var4 != false) {
         getList();
         ListSetting$ListHolder var10008 = (ListSetting$ListHolder)Setting.getDefaultValue();
         Collection.addAll(ListSetting$ListHolder.list());
         if (!var5) {
            return;
         }
      }

      Iterator var6 = List.iterator();

      while (Iterator.hasNext()) {
         Setting var7 = (Setting)Iterator.next();
         int var10011 = 4 ^ 5;
         Setting.reset(true ^ true);
      }
   }

   public Collection<T> getPossibleElements() {
      return null;
   }

   public abstract String getElementDisplayName(T var1);

   public ListSetting(String var1, String var2, Collection<T> var3) {
      Collection var4 = var3;
      ListSetting var5 = this;
      int var10003 = 5 >> 3;
      boolean var10005 = true;
      this(var1, var2, (var10003 != 0), var4);
   }

   public void setToggled(boolean var1) {
      boolean var2 = var1;
      AtomicBoolean.set(var2);
   }

   public boolean isToggleable() {
      return this.Module_8131F5;
   }

   public abstract T parseElement(String var1);

   @Override
   public Iterator<T> iterator() {
      getList();
      return Collection.iterator();
   }

   public boolean isToggled() {
      boolean var3 = BooleanSetting.i();
      boolean var10000 = this.Module_8131F5;
      if (var3) {
         label27:
         if (this.Module_8131F5) {
            boolean var10002 = AtomicBoolean.get();
            if (var3) {
               if (var10002) {
                  break label27;
               }

               var10002 = false;
               boolean var10004 = true;
            }

            return var10002;
         }

         var10000 = true;
         boolean var4 = true;
      }

      return var10000;
   }

   public ListSetting<T> setVisibility(BooleanSupplier var1) {
      BooleanSupplier var2 = var1;
      ListSetting var3 = this;
      return (ListSetting<T>)var3.setVisibility(var2);
   }

   public abstract T deserializeElement(JsonElement var1);

   private static class_151 a(class_151 var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
