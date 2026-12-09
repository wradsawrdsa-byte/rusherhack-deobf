package com.jagrosh.discordipc.impl;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.prefs.Preferences;
import net.lenni0451.reflect.Methods;

public class WinRegistry {
   public static final int HKEY_CURRENT_USER = -2147483647;
   public static final int HKEY_LOCAL_MACHINE = -2147483646;
   public static final int REG_SUCCESS = 0;
   private static final int KEY_ALL_ACCESS = 983103;
   private static final int KEY_READ = 131097;
   private static final Preferences userRoot = Preferences.userRoot();
   private static final Preferences systemRoot = Preferences.systemRoot();
   private static final Class<? extends Preferences> userClass = (Class<? extends Preferences>)userRoot.getClass();
   private static final Method regOpenKey;
   private static final Method regCloseKey;
   private static final Method regQueryValueEx;
   private static final Method regEnumValue;
   private static final Method regQueryInfoKey;
   private static final Method regEnumKeyEx;
   private static final Method regCreateKeyEx;
   private static final Method regSetValueEx;
   private static final Method regDeleteKey;
   private static final Method regDeleteValue;
   private static final float javaSpec;

   private WinRegistry() {
   }

   public static String readString(int hkey, String key, String valueName) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      if (hkey == -2147483646) {
         return readString(systemRoot, hkey, key, valueName);
      } else if (hkey == -2147483647) {
         return readString(userRoot, hkey, key, valueName);
      } else {
         throw new IllegalArgumentException("hkey=" + hkey);
      }
   }

   public static String readString(long hkey, String key, String valueName) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      if (hkey == -2147483646L) {
         return readString(systemRoot, hkey, key, valueName);
      } else if (hkey == -2147483647L) {
         return readString(userRoot, hkey, key, valueName);
      } else {
         throw new IllegalArgumentException("hkey=" + hkey);
      }
   }

   public static Map<String, String> readStringValues(int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      if (hkey == -2147483646) {
         return readStringValues(systemRoot, hkey, key);
      } else if (hkey == -2147483647) {
         return readStringValues(userRoot, hkey, key);
      } else {
         throw new IllegalArgumentException("hkey=" + hkey);
      }
   }

   public static List<String> readStringSubKeys(int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      if (hkey == -2147483646) {
         return readStringSubKeys(systemRoot, hkey, key);
      } else if (hkey == -2147483647) {
         return readStringSubKeys(userRoot, hkey, key);
      } else {
         throw new IllegalArgumentException("hkey=" + hkey);
      }
   }

   public static void createKey(int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      int[] ret;
      if (hkey == -2147483646) {
         ret = createKey(systemRoot, hkey, key);
         Methods.invoke(systemRoot, regCloseKey, new Object[]{ret[0]});
      } else {
         if (hkey != -2147483647) {
            throw new IllegalArgumentException("hkey=" + hkey);
         }

         ret = createKey(userRoot, hkey, key);
         Methods.invoke(userRoot, regCloseKey, new Object[]{ret[0]});
      }

      if (ret[1] != 0) {
         throw new IllegalArgumentException("rc=" + ret[1] + "  key=" + key);
      }
   }

   public static void createKey(long hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      long[] ret;
      if (hkey == -2147483646L) {
         ret = createKey(systemRoot, hkey, key);
         Methods.invoke(systemRoot, regCloseKey, new Object[]{ret[0]});
      } else {
         if (hkey != -2147483647L) {
            throw new IllegalArgumentException("hkey=" + hkey);
         }

         ret = createKey(userRoot, hkey, key);
         Methods.invoke(userRoot, regCloseKey, new Object[]{ret[0]});
      }

      if (ret[1] != 0L) {
         throw new IllegalArgumentException("rc=" + ret[1] + "  key=" + key);
      }
   }

   public static void writeStringValue(int hkey, String key, String valueName, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      if (hkey == -2147483646) {
         writeStringValue(systemRoot, hkey, key, valueName, value);
      } else {
         if (hkey != -2147483647) {
            throw new IllegalArgumentException("hkey=" + hkey);
         }

         writeStringValue(userRoot, hkey, key, valueName, value);
      }
   }

   public static void writeStringValue(long hkey, String key, String valueName, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      if (hkey == -2147483646L) {
         writeStringValue(systemRoot, hkey, key, valueName, value);
      } else {
         if (hkey != -2147483647L) {
            throw new IllegalArgumentException("hkey=" + hkey);
         }

         writeStringValue(userRoot, hkey, key, valueName, value);
      }
   }

   public static void deleteKey(int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      int rc = -1;
      if (hkey == -2147483646) {
         rc = deleteKey(systemRoot, hkey, key);
      } else if (hkey == -2147483647) {
         rc = deleteKey(userRoot, hkey, key);
      }

      if (rc != 0) {
         throw new IllegalArgumentException("rc=" + rc + "  key=" + key);
      }
   }

   public static void deleteValue(int hkey, String key, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      int rc = -1;
      if (hkey == -2147483646) {
         rc = deleteValue(systemRoot, hkey, key, value);
      } else if (hkey == -2147483647) {
         rc = deleteValue(userRoot, hkey, key, value);
      }

      if (rc != 0) {
         throw new IllegalArgumentException("rc=" + rc + "  key=" + key + "  value=" + value);
      }
   }

   private static int deleteValue(Preferences root, int hkey, String key, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      int[] handles = (int[])Methods.invoke(root, regOpenKey, new Object[]{hkey, toCstr(key), 983103});
      if (handles[1] != 0) {
         return handles[1];
      } else {
         int rc = (Integer)Methods.invoke(root, regDeleteValue, new Object[]{handles[0], toCstr(value)});
         Methods.invoke(root, regCloseKey, new Object[]{handles[0]});
         return rc;
      }
   }

   private static int deleteKey(Preferences root, int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      return (Integer)Methods.invoke(root, regDeleteKey, new Object[]{hkey, toCstr(key)});
   }

   private static String readString(Preferences root, int hkey, String key, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      int[] handles = (int[])Methods.invoke(root, regOpenKey, new Object[]{hkey, toCstr(key), 131097});
      if (handles[1] != 0) {
         return null;
      } else {
         byte[] valb = (byte[])Methods.invoke(root, regQueryValueEx, new Object[]{handles[0], toCstr(value)});
         Methods.invoke(root, regCloseKey, new Object[]{handles[0]});
         return valb != null ? new String(valb).trim() : null;
      }
   }

   private static String readString(Preferences root, long hkey, String key, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      long[] handles = (long[])Methods.invoke(root, regOpenKey, new Object[]{hkey, toCstr(key), 131097});
      if (handles[1] != 0L) {
         return null;
      } else {
         byte[] valb = (byte[])Methods.invoke(root, regQueryValueEx, new Object[]{handles[0], toCstr(value)});
         Methods.invoke(root, regCloseKey, new Object[]{handles[0]});
         return valb != null ? new String(valb).trim() : null;
      }
   }

   private static Map<String, String> readStringValues(Preferences root, int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      HashMap<String, String> results = new HashMap<>();
      int[] handles = (int[])Methods.invoke(root, regOpenKey, new Object[]{hkey, toCstr(key), 131097});
      if (handles[1] != 0) {
         return null;
      } else {
         int[] info = (int[])Methods.invoke(root, regQueryInfoKey, new Object[]{handles[0]});
         int count = info[0];
         int maxlen = info[3];

         for (int index = 0; index < count; index++) {
            byte[] name = (byte[])Methods.invoke(root, regEnumValue, new Object[]{handles[0], index, maxlen + 1});
            String value = readString(hkey, key, new String(name));
            results.put(new String(name).trim(), value);
         }

         Methods.invoke(root, regCloseKey, new Object[]{handles[0]});
         return results;
      }
   }

   private static List<String> readStringSubKeys(Preferences root, int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      List<String> results = new ArrayList<>();
      int[] handles = (int[])Methods.invoke(root, regOpenKey, new Object[]{hkey, toCstr(key), 131097});
      if (handles[1] != 0) {
         return null;
      } else {
         int[] info = (int[])Methods.invoke(root, regQueryInfoKey, new Object[]{handles[0]});
         int count = info[0];
         int maxlen = info[3];

         for (int index = 0; index < count; index++) {
            byte[] name = (byte[])Methods.invoke(root, regEnumKeyEx, new Object[]{handles[0], index, maxlen + 1});
            results.add(new String(name).trim());
         }

         Methods.invoke(root, regCloseKey, new Object[]{handles[0]});
         return results;
      }
   }

   private static int[] createKey(Preferences root, int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      return (int[])Methods.invoke(root, regCreateKeyEx, new Object[]{hkey, toCstr(key)});
   }

   private static long[] createKey(Preferences root, long hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      return (long[])Methods.invoke(root, regCreateKeyEx, new Object[]{hkey, toCstr(key)});
   }

   private static void writeStringValue(Preferences root, int hkey, String key, String valueName, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      int[] handles = (int[])Methods.invoke(root, regOpenKey, new Object[]{hkey, toCstr(key), 983103});
      Methods.invoke(root, regSetValueEx, new Object[]{handles[0], toCstr(valueName), toCstr(value)});
      Methods.invoke(root, regCloseKey, new Object[]{handles[0]});
   }

   private static void writeStringValue(Preferences root, long hkey, String key, String valueName, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      long[] handles = (long[])Methods.invoke(root, regOpenKey, new Object[]{hkey, toCstr(key), 983103});
      Methods.invoke(root, regSetValueEx, new Object[]{handles[0], toCstr(valueName), toCstr(value)});
      Methods.invoke(root, regCloseKey, new Object[]{handles[0]});
   }

   private static byte[] toCstr(String str) {
      byte[] result = new byte[str.length() + 1];

      for (int i = 0; i < str.length(); i++) {
         result[i] = (byte)str.charAt(i);
      }

      result[str.length()] = 0;
      return result;
   }

   static {
      try {
         javaSpec = Float.parseFloat(System.getProperty("java.specification.version"));
         regOpenKey = Methods.getDeclaredMethod(
            userClass, "WindowsRegOpenKey", new Class[]{javaSpec >= 11.0F ? long.class : int.class, byte[].class, int.class}
         );
         regCloseKey = Methods.getDeclaredMethod(userClass, "WindowsRegCloseKey", new Class[]{javaSpec >= 11.0F ? long.class : int.class});
         regQueryValueEx = Methods.getDeclaredMethod(userClass, "WindowsRegQueryValueEx", new Class[]{javaSpec >= 11.0F ? long.class : int.class, byte[].class});
         regEnumValue = Methods.getDeclaredMethod(
            userClass, "WindowsRegEnumValue", new Class[]{javaSpec >= 11.0F ? long.class : int.class, int.class, int.class}
         );
         regQueryInfoKey = Methods.getDeclaredMethod(userClass, "WindowsRegQueryInfoKey1", new Class[]{javaSpec >= 11.0F ? long.class : int.class});
         regEnumKeyEx = Methods.getDeclaredMethod(
            userClass, "WindowsRegEnumKeyEx", new Class[]{javaSpec >= 11.0F ? long.class : int.class, int.class, int.class}
         );
         regCreateKeyEx = Methods.getDeclaredMethod(userClass, "WindowsRegCreateKeyEx", new Class[]{javaSpec >= 11.0F ? long.class : int.class, byte[].class});
         regSetValueEx = Methods.getDeclaredMethod(
            userClass, "WindowsRegSetValueEx", new Class[]{javaSpec >= 11.0F ? long.class : int.class, byte[].class, byte[].class}
         );
         regDeleteValue = Methods.getDeclaredMethod(userClass, "WindowsRegDeleteValue", new Class[]{javaSpec >= 11.0F ? long.class : int.class, byte[].class});
         regDeleteKey = Methods.getDeclaredMethod(userClass, "WindowsRegDeleteKey", new Class[]{javaSpec >= 11.0F ? long.class : int.class, byte[].class});
      } catch (Exception var1) {
         throw new RuntimeException(var1);
      }
   }
}
