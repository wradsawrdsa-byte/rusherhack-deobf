/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.lenni0451.reflect.Methods
 */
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
    private static final Class<? extends Preferences> userClass = userRoot.getClass();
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
            return WinRegistry.readString(systemRoot, hkey, key, valueName);
        }
        if (hkey == -2147483647) {
            return WinRegistry.readString(userRoot, hkey, key, valueName);
        }
        throw new IllegalArgumentException("hkey=" + hkey);
    }

    public static String readString(long hkey, String key, String valueName) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        if (hkey == -2147483646L) {
            return WinRegistry.readString(systemRoot, hkey, key, valueName);
        }
        if (hkey == -2147483647L) {
            return WinRegistry.readString(userRoot, hkey, key, valueName);
        }
        throw new IllegalArgumentException("hkey=" + hkey);
    }

    public static Map<String, String> readStringValues(int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        if (hkey == -2147483646) {
            return WinRegistry.readStringValues(systemRoot, hkey, key);
        }
        if (hkey == -2147483647) {
            return WinRegistry.readStringValues(userRoot, hkey, key);
        }
        throw new IllegalArgumentException("hkey=" + hkey);
    }

    public static List<String> readStringSubKeys(int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        if (hkey == -2147483646) {
            return WinRegistry.readStringSubKeys(systemRoot, hkey, key);
        }
        if (hkey == -2147483647) {
            return WinRegistry.readStringSubKeys(userRoot, hkey, key);
        }
        throw new IllegalArgumentException("hkey=" + hkey);
    }

    public static void createKey(int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        int[] ret;
        if (hkey == -2147483646) {
            ret = WinRegistry.createKey(systemRoot, hkey, key);
            Methods.invoke((Object)systemRoot, (Method)regCloseKey, (Object[])new Object[]{ret[0]});
        } else if (hkey == -2147483647) {
            ret = WinRegistry.createKey(userRoot, hkey, key);
            Methods.invoke((Object)userRoot, (Method)regCloseKey, (Object[])new Object[]{ret[0]});
        } else {
            throw new IllegalArgumentException("hkey=" + hkey);
        }
        if (ret[1] != 0) {
            throw new IllegalArgumentException("rc=" + ret[1] + "  key=" + key);
        }
    }

    public static void createKey(long hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        long[] ret;
        if (hkey == -2147483646L) {
            ret = WinRegistry.createKey(systemRoot, hkey, key);
            Methods.invoke((Object)systemRoot, (Method)regCloseKey, (Object[])new Object[]{ret[0]});
        } else if (hkey == -2147483647L) {
            ret = WinRegistry.createKey(userRoot, hkey, key);
            Methods.invoke((Object)userRoot, (Method)regCloseKey, (Object[])new Object[]{ret[0]});
        } else {
            throw new IllegalArgumentException("hkey=" + hkey);
        }
        if (ret[1] != 0L) {
            throw new IllegalArgumentException("rc=" + ret[1] + "  key=" + key);
        }
    }

    public static void writeStringValue(int hkey, String key, String valueName, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        if (hkey == -2147483646) {
            WinRegistry.writeStringValue(systemRoot, hkey, key, valueName, value);
        } else if (hkey == -2147483647) {
            WinRegistry.writeStringValue(userRoot, hkey, key, valueName, value);
        } else {
            throw new IllegalArgumentException("hkey=" + hkey);
        }
    }

    public static void writeStringValue(long hkey, String key, String valueName, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        if (hkey == -2147483646L) {
            WinRegistry.writeStringValue(systemRoot, hkey, key, valueName, value);
        } else if (hkey == -2147483647L) {
            WinRegistry.writeStringValue(userRoot, hkey, key, valueName, value);
        } else {
            throw new IllegalArgumentException("hkey=" + hkey);
        }
    }

    public static void deleteKey(int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        int rc = -1;
        if (hkey == -2147483646) {
            rc = WinRegistry.deleteKey(systemRoot, hkey, key);
        } else if (hkey == -2147483647) {
            rc = WinRegistry.deleteKey(userRoot, hkey, key);
        }
        if (rc != 0) {
            throw new IllegalArgumentException("rc=" + rc + "  key=" + key);
        }
    }

    public static void deleteValue(int hkey, String key, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        int rc = -1;
        if (hkey == -2147483646) {
            rc = WinRegistry.deleteValue(systemRoot, hkey, key, value);
        } else if (hkey == -2147483647) {
            rc = WinRegistry.deleteValue(userRoot, hkey, key, value);
        }
        if (rc != 0) {
            throw new IllegalArgumentException("rc=" + rc + "  key=" + key + "  value=" + value);
        }
    }

    private static int deleteValue(Preferences root, int hkey, String key, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        int[] handles = (int[])Methods.invoke((Object)root, (Method)regOpenKey, (Object[])new Object[]{hkey, WinRegistry.toCstr(key), 983103});
        if (handles[1] != 0) {
            return handles[1];
        }
        int rc = (Integer)Methods.invoke((Object)root, (Method)regDeleteValue, (Object[])new Object[]{handles[0], WinRegistry.toCstr(value)});
        Methods.invoke((Object)root, (Method)regCloseKey, (Object[])new Object[]{handles[0]});
        return rc;
    }

    private static int deleteKey(Preferences root, int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        return (Integer)Methods.invoke((Object)root, (Method)regDeleteKey, (Object[])new Object[]{hkey, WinRegistry.toCstr(key)});
    }

    private static String readString(Preferences root, int hkey, String key, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        int[] handles = (int[])Methods.invoke((Object)root, (Method)regOpenKey, (Object[])new Object[]{hkey, WinRegistry.toCstr(key), 131097});
        if (handles[1] != 0) {
            return null;
        }
        byte[] valb = (byte[])Methods.invoke((Object)root, (Method)regQueryValueEx, (Object[])new Object[]{handles[0], WinRegistry.toCstr(value)});
        Methods.invoke((Object)root, (Method)regCloseKey, (Object[])new Object[]{handles[0]});
        return valb != null ? new String(valb).trim() : null;
    }

    private static String readString(Preferences root, long hkey, String key, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        long[] handles = (long[])Methods.invoke((Object)root, (Method)regOpenKey, (Object[])new Object[]{hkey, WinRegistry.toCstr(key), 131097});
        if (handles[1] != 0L) {
            return null;
        }
        byte[] valb = (byte[])Methods.invoke((Object)root, (Method)regQueryValueEx, (Object[])new Object[]{handles[0], WinRegistry.toCstr(value)});
        Methods.invoke((Object)root, (Method)regCloseKey, (Object[])new Object[]{handles[0]});
        return valb != null ? new String(valb).trim() : null;
    }

    private static Map<String, String> readStringValues(Preferences root, int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        HashMap<String, String> results = new HashMap<String, String>();
        int[] handles = (int[])Methods.invoke((Object)root, (Method)regOpenKey, (Object[])new Object[]{hkey, WinRegistry.toCstr(key), 131097});
        if (handles[1] != 0) {
            return null;
        }
        int[] info = (int[])Methods.invoke((Object)root, (Method)regQueryInfoKey, (Object[])new Object[]{handles[0]});
        int count = info[0];
        int maxlen = info[3];
        for (int index = 0; index < count; ++index) {
            byte[] name = (byte[])Methods.invoke((Object)root, (Method)regEnumValue, (Object[])new Object[]{handles[0], index, maxlen + 1});
            String value = WinRegistry.readString(hkey, key, new String(name));
            results.put(new String(name).trim(), value);
        }
        Methods.invoke((Object)root, (Method)regCloseKey, (Object[])new Object[]{handles[0]});
        return results;
    }

    private static List<String> readStringSubKeys(Preferences root, int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        ArrayList<String> results = new ArrayList<String>();
        int[] handles = (int[])Methods.invoke((Object)root, (Method)regOpenKey, (Object[])new Object[]{hkey, WinRegistry.toCstr(key), 131097});
        if (handles[1] != 0) {
            return null;
        }
        int[] info = (int[])Methods.invoke((Object)root, (Method)regQueryInfoKey, (Object[])new Object[]{handles[0]});
        int count = info[0];
        int maxlen = info[3];
        for (int index = 0; index < count; ++index) {
            byte[] name = (byte[])Methods.invoke((Object)root, (Method)regEnumKeyEx, (Object[])new Object[]{handles[0], index, maxlen + 1});
            results.add(new String(name).trim());
        }
        Methods.invoke((Object)root, (Method)regCloseKey, (Object[])new Object[]{handles[0]});
        return results;
    }

    private static int[] createKey(Preferences root, int hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        return (int[])Methods.invoke((Object)root, (Method)regCreateKeyEx, (Object[])new Object[]{hkey, WinRegistry.toCstr(key)});
    }

    private static long[] createKey(Preferences root, long hkey, String key) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        return (long[])Methods.invoke((Object)root, (Method)regCreateKeyEx, (Object[])new Object[]{hkey, WinRegistry.toCstr(key)});
    }

    private static void writeStringValue(Preferences root, int hkey, String key, String valueName, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        int[] handles = (int[])Methods.invoke((Object)root, (Method)regOpenKey, (Object[])new Object[]{hkey, WinRegistry.toCstr(key), 983103});
        Methods.invoke((Object)root, (Method)regSetValueEx, (Object[])new Object[]{handles[0], WinRegistry.toCstr(valueName), WinRegistry.toCstr(value)});
        Methods.invoke((Object)root, (Method)regCloseKey, (Object[])new Object[]{handles[0]});
    }

    private static void writeStringValue(Preferences root, long hkey, String key, String valueName, String value) throws IllegalArgumentException, IllegalAccessException, InvocationTargetException {
        long[] handles = (long[])Methods.invoke((Object)root, (Method)regOpenKey, (Object[])new Object[]{hkey, WinRegistry.toCstr(key), 983103});
        Methods.invoke((Object)root, (Method)regSetValueEx, (Object[])new Object[]{handles[0], WinRegistry.toCstr(valueName), WinRegistry.toCstr(value)});
        Methods.invoke((Object)root, (Method)regCloseKey, (Object[])new Object[]{handles[0]});
    }

    private static byte[] toCstr(String str) {
        byte[] result = new byte[str.length() + 1];
        for (int i = 0; i < str.length(); ++i) {
            result[i] = (byte)str.charAt(i);
        }
        result[str.length()] = 0;
        return result;
    }

    static {
        try {
            javaSpec = Float.parseFloat(System.getProperty("java.specification.version"));
            regOpenKey = Methods.getDeclaredMethod(userClass, (String)"WindowsRegOpenKey", (Class[])new Class[]{javaSpec >= 11.0f ? Long.TYPE : Integer.TYPE, byte[].class, Integer.TYPE});
            regCloseKey = Methods.getDeclaredMethod(userClass, (String)"WindowsRegCloseKey", (Class[])new Class[]{javaSpec >= 11.0f ? Long.TYPE : Integer.TYPE});
            regQueryValueEx = Methods.getDeclaredMethod(userClass, (String)"WindowsRegQueryValueEx", (Class[])new Class[]{javaSpec >= 11.0f ? Long.TYPE : Integer.TYPE, byte[].class});
            regEnumValue = Methods.getDeclaredMethod(userClass, (String)"WindowsRegEnumValue", (Class[])new Class[]{javaSpec >= 11.0f ? Long.TYPE : Integer.TYPE, Integer.TYPE, Integer.TYPE});
            regQueryInfoKey = Methods.getDeclaredMethod(userClass, (String)"WindowsRegQueryInfoKey1", (Class[])new Class[]{javaSpec >= 11.0f ? Long.TYPE : Integer.TYPE});
            regEnumKeyEx = Methods.getDeclaredMethod(userClass, (String)"WindowsRegEnumKeyEx", (Class[])new Class[]{javaSpec >= 11.0f ? Long.TYPE : Integer.TYPE, Integer.TYPE, Integer.TYPE});
            regCreateKeyEx = Methods.getDeclaredMethod(userClass, (String)"WindowsRegCreateKeyEx", (Class[])new Class[]{javaSpec >= 11.0f ? Long.TYPE : Integer.TYPE, byte[].class});
            regSetValueEx = Methods.getDeclaredMethod(userClass, (String)"WindowsRegSetValueEx", (Class[])new Class[]{javaSpec >= 11.0f ? Long.TYPE : Integer.TYPE, byte[].class, byte[].class});
            regDeleteValue = Methods.getDeclaredMethod(userClass, (String)"WindowsRegDeleteValue", (Class[])new Class[]{javaSpec >= 11.0f ? Long.TYPE : Integer.TYPE, byte[].class});
            regDeleteKey = Methods.getDeclaredMethod(userClass, (String)"WindowsRegDeleteKey", (Class[])new Class[]{javaSpec >= 11.0f ? Long.TYPE : Integer.TYPE, byte[].class});
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

