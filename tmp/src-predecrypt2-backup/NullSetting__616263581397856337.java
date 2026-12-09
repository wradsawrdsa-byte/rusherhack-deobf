/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public class NullSetting
extends Setting<Object> {
    private static int[] invoke57;
    private static final long c;
    private static final String h;
    private static final Object[] l;
    private static final String[] m;

    public NullSetting(String setting) {
        NullSetting nullSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = nullSetting;
        setting((String)((Object)setting2), null);
    }

    public NullSetting setVisibility(BooleanSupplier object) {
        NullSetting nullSetting = object2;
        Object object2 = object;
        object = nullSetting;
        return (NullSetting)super.setVisibility((BooleanSupplier)object2);
    }

    public NullSetting onChange(Consumer<Object> object) {
        NullSetting nullSetting = object2;
        Object object2 = object;
        object = nullSetting;
        return (NullSetting)super.onChange(object2);
    }

    @Override
    public String getDisplayValue() {
        long l = c ^ 0x17AF482096BBL;
        return Timer.$(h);
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        NullSetting nullSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = nullSetting;
        return null;
    }

    @Override
    public boolean deserializeValue(JsonElement object) {
        NullSetting nullSetting = nullSetting2;
        NullSetting nullSetting2 = object;
        object = nullSetting;
        return (3 ^ 3) != 0;
    }

    public NullSetting onChange(Runnable object) {
        NullSetting nullSetting = object2;
        Object object2 = object;
        object = nullSetting;
        return (NullSetting)super.onChange((Runnable)object2);
    }

    public NullSetting setHidden(boolean bl) {
        boolean bl2 = bl;
        NullSetting nullSetting = this;
        return (NullSetting)super.setHidden(bl2);
    }

    @Override
    public JsonElement serializeValue() {
        return null;
    }

    public NullSetting setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        NullSetting nullSetting = this;
        return (NullSetting)super.setShouldSerialize(bl2);
    }

    @Override
    public Object parseValue(String string, boolean bl) {
        boolean bl2 = bl;
        NullSetting nullSetting = this;
        return null;
    }

    @Override
    public void setValue(Object object) {
        NullSetting nullSetting = object2;
        Object object2 = object;
        object = nullSetting;
    }

    public NullSetting setDescription(String object) {
        NullSetting nullSetting = object2;
        Object object2 = object;
        object = nullSetting;
        return (NullSetting)super.setDescription((String)object2);
    }

    public NullSetting(String string, String setting) {
        NullSetting nullSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = nullSetting;
        setting(string, (String)((Object)setting2), null);
    }

    public static void method54(int[] nArray) {
        invoke57 = nArray;
    }

    public static int[] field86() {
        return invoke57;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = RusherhackImpl47.a(-9040738173408042801L, -3153794844083691203L, MethodHandles.lookup().lookupClass()).a(89611082276246L);
        long l = c ^ 0x224B02EE3426L;
        NullSetting.l = new Object[20];
        m = new String[20];
        NullSetting.c();
        if (NullSetting.field86() == null) {
            NullSetting.c("\u00f3", (Object)new int[4], (long)-108778525015156716L, (long)l);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("h<V\u009d(\u00bc(U".getBytes("ISO-8859-1"));
                h = NullSetting.b(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String b(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = NullSetting.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 31;
            case 1 -> 45;
            case 2 -> 54;
            case 3 -> 37;
            case 4 -> 5;
            case 5 -> 38;
            case 6 -> 9;
            case 7 -> 35;
            case 8 -> 60;
            case 9 -> 40;
            case 10 -> 63;
            case 11 -> 20;
            case 12 -> 19;
            case 13 -> 21;
            case 14 -> 52;
            case 15 -> 49;
            case 16 -> 62;
            case 17 -> 58;
            case 18 -> 3;
            case 19 -> 42;
            case 20 -> 30;
            case 21 -> 16;
            case 22 -> 8;
            case 23 -> 14;
            case 24 -> 51;
            case 25 -> 59;
            case 26 -> 43;
            case 27 -> 25;
            case 28 -> 28;
            case 29 -> 0;
            case 30 -> 15;
            case 31 -> 12;
            case 32 -> 33;
            case 33 -> 18;
            case 34 -> 41;
            case 35 -> 36;
            case 36 -> 48;
            case 37 -> 7;
            case 38 -> 53;
            case 39 -> 39;
            case 40 -> 4;
            case 41 -> 46;
            case 42 -> 27;
            case 43 -> 44;
            case 44 -> 50;
            case 45 -> 13;
            case 46 -> 22;
            case 47 -> 61;
            case 48 -> 6;
            case 49 -> 23;
            case 50 -> 57;
            case 51 -> 32;
            case 52 -> 47;
            case 53 -> 17;
            case 54 -> 26;
            case 55 -> 29;
            case 56 -> 55;
            case 57 -> 10;
            case 58 -> 24;
            case 59 -> 11;
            case 60 -> 2;
            case 61 -> 56;
            case 62 -> 1;
            default -> 34;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        NullSetting.m[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = l;
        l[0] = "^#XjtlB9Z6nxR:\u0011'ikT\u007fJ0ouB\u007fk-k|C";
        objectArray[1] = "})uY&~v&d\u0016[fe!m_";
        objectArray[2] = ";Q9l\u0003X'K;0\u0019L7Hp!\u001e_1\r-'\u0005Y=M9l?X8O\r'\u0005Y=M9";
        objectArray[3] = "L\t\u000b\u001d\u0019>G\u0006\u001aRe'H\u0006\u001c\u001e[7";
        objectArray[4] = "`9";
        objectArray[5] = Void.TYPE;
        NullSetting.m[5] = "java/lang/Void";
        objectArray[6] = "\u0002S";
        objectArray[7] = "2VeV\u0006\u000f,^\u007f\u0019N\u000f6Tg^G\u0014vu|XD\u001f9Y@BX\n4^vE";
        objectArray[8] = Boolean.TYPE;
        NullSetting.m[8] = "java/lang/Boolean";
        objectArray[9] = "t\u001bm\u001ae,j\u0013wU-,p\u0019o\u0012$709t\u00158,s\u001fi";
        objectArray[10] = "2t\u0018'qT9{\th\u0010Z2p\r2";
        objectArray[11] = "!\u001eY\u000b'\u007fiXPACiu\u001bk\u0019$o|\u000bk\u00149sq\u0003Q\u000b.\u0012%\u001c_\u0005},x\u001e\b\u0005C+a\u000eB\u001d.c'\u0007\by";
        objectArray[12] = "ff\\\u0016g9. U\\\u0003/2cu\u0005o82y5Yx;#!\u000b\u0004zl#\u001f\f\u001dj&;rD[cl_";
        objectArray[13] = "W\t4X\u0007\u0013\u001fO=\u0012c\u0005\u0003\f\u0003K\u0018\u001f\u0004\u00119K\u001f\u000fnM6[\u0018\u0014\u0007I3\u001b\u0003~W\t4X\u0007\u0013\u001fO=\u0012c";
        objectArray[14] = "&<-Q{Pnz$\u001b\u001f\u0513\u001fy8Iz\f/{)\u0013o=$#<Qd\u0005/!.X\u001f";
        objectArray[15] = "8l\u0007\u0017O\np*\u000e]+\u0000g^\u000e\fM\bl\u0015P\u000e\u0013\u0019zi\u0007\u0001A_\u0001,\u0017\fY\u0003ldQ\u0005\u0013g";
        objectArray[16] = "K\u001fQnF9\u0003YX$\"\u017arZDvGeBXU,RT";
        objectArray[17] = "\u0018$4yg^Pb=3\u0003TG\u0016=be\\L]gs>\bD1$42M!d$bqWL,bk;3";
        objectArray[18] = "\b\u001c3*,\u0018\u000bMiCi`X\u00184;)\u0012\u0007\u001f\"!EY_A+/7\u0006XW1C";
        Object[] objectArray2 = objectArray;
        objectArray[19] = "\u0005\u001e\u0015|\n`MX\u001c6nvQ\u001b0c\u0015fF\u0006\u0004r\u000fjZgE0\tuP\u0015\u001a7\u001fo<^\u0005g\u001ciQ\u0016CnV\r";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NullSetting.i(l, l2);
            object = NullSetting.l[n];
            try {
                if (!(object instanceof String)) break block2;
                NullSetting.l[n] = clazz = Class.forName(m[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field e(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field f(Class clazz, String string, Class clazz2) {
        Field field = NullSetting.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NullSetting.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = NullSetting.i(l, l2);
        Object object = NullSetting.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = NullSetting.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NullSetting.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NullSetting.e(clazz3, string2, clazz2)) != null) {
                    NullSetting.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NullSetting.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NullSetting.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NullSetting.j(711738090993866L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method e(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method f(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = NullSetting.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NullSetting.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = NullSetting.i(l, l2);
        Object object = NullSetting.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = NullSetting.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = NullSetting.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NullSetting.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        NullSetting.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NullSetting.j(711738090993866L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NullSetting.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NullSetting.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NullSetting.j(711738090993866L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'N' || c == 'I' || c == 'K' || c == '\u00f8') {
                field = NullSetting.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'N' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'I' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'K' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NullSetting.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'H' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f3' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = NullSetting.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/NullSetting" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NullSetting.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
}

