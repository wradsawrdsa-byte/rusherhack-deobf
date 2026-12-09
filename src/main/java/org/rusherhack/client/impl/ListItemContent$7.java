/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.impl.ResizeableWindow$2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class ListItemContent$7
extends ListItemContent {
    public final /* synthetic */ ResizeableWindow$2 field283;
    private final T field413;
    private static final long c = RusherhackImpl47.a(-5877480868415746473L, 2205993424125699804L, MethodHandles.lookup().lookupClass()).a(267064446749992L);
    private static final Object[] d = new Object[16];
    private static final String[] e = new String[16];

    @Override
    public String getAsString(ListView$Column object) {
        long l = c ^ 0x46C140AD6D6DL;
        ListItemContent$7 c_E592AA = object2;
        Object object2 = object;
        object = c_E592AA;
        return ((ListSetting)((ListItemContent$7)object).field283.field204.field613()).getElementDisplayName(((ListItemContent$7)object).field413);
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ListItemContent$7(ResizeableWindow$2 c_1842E9, Object object, ListView windowContent) {
        super(((ListItemContent$7)windowContent).field283, (ListView<?>)windowContent2);
        ListItemContent$7 c_E592AA = windowContent2;
        WindowContent windowContent2 = windowContent;
        windowContent = c_E592AA;
        ((ListItemContent$7)windowContent).field283 = c_1842E9;
        ((ListItemContent$7)windowContent).field413 = object;
    }

    @Override
    public void onDoubleClick() {
        long l = c ^ 0x1DCAE7BB3981L;
        ((ListSetting)this.field283.field204.field613()).add(this.field413);
        this.field283.invoke128 = (3 & 5) != 0;
    }

    static {
        ListItemContent$7.c();
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (e[n3] != null) {
            return n3;
        }
        Object object = d[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 56;
            case 1 -> 45;
            case 2 -> 40;
            case 3 -> 52;
            case 4 -> 17;
            case 5 -> 21;
            case 6 -> 24;
            case 7 -> 62;
            case 8 -> 31;
            case 9 -> 13;
            case 10 -> 3;
            case 11 -> 27;
            case 12 -> 33;
            case 13 -> 48;
            case 14 -> 43;
            case 15 -> 61;
            case 16 -> 2;
            case 17 -> 29;
            case 18 -> 38;
            case 19 -> 34;
            case 20 -> 35;
            case 21 -> 20;
            case 22 -> 42;
            case 23 -> 51;
            case 24 -> 37;
            case 25 -> 28;
            case 26 -> 59;
            case 27 -> 39;
            case 28 -> 9;
            case 29 -> 10;
            case 30 -> 49;
            case 31 -> 26;
            case 32 -> 12;
            case 33 -> 63;
            case 34 -> 23;
            case 35 -> 16;
            case 36 -> 44;
            case 37 -> 36;
            case 38 -> 11;
            case 39 -> 22;
            case 40 -> 1;
            case 41 -> 19;
            case 42 -> 14;
            case 43 -> 8;
            case 44 -> 41;
            case 45 -> 50;
            case 46 -> 15;
            case 47 -> 6;
            case 48 -> 18;
            case 49 -> 5;
            case 50 -> 54;
            case 51 -> 58;
            case 52 -> 46;
            case 53 -> 7;
            case 54 -> 25;
            case 55 -> 4;
            case 56 -> 0;
            case 57 -> 55;
            case 58 -> 53;
            case 59 -> 57;
            case 60 -> 32;
            case 61 -> 30;
            case 62 -> 60;
            default -> 47;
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
        ListItemContent$7.e[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = d;
        d[0] = "\u001fJ\u0019\u0004Zp\u0003P\u001bX@d\u0013SPIDl\u0015V\n\u0004Ah\u0000TP\u04bc";
        objectArray[1] = "\n\u0001\b(\u00185\u0016\u001b\nt\u0002!\u0006\u0018Ae\u0006)\u0000\u001d\u001b(\u0003-\u0015\u001fA\u0225";
        objectArray[2] = "\u000f\u007f\n_^\u007f\u0013e\b\u0003Dk\u0003fC\u0012Cx\u0005#\u001e\u0014X~\tc\n_`c\u0013y>\u0014X~\tc\n";
        objectArray[3] = "$2)\u0014gJ/=8[\u0006D$6<\u0001";
        objectArray[4] = "f:|L\u000fkm5m\u0003rs~2dJ";
        objectArray[5] = "\u0012R}5Mh\u000eH\u007fiW|\u001eK4xSt\u0018Nn5Vp\rL4\u051a";
        objectArray[6] = "cD#jxa\u007f^!6buo]j'efi\u00187!~`eX#jYqxB-*m";
        objectArray[7] = "hg+K6\u000et})\u0017,\u001ad~b\u0006(\u0012b{8K-\u0016wyb\u040a";
        objectArray[8] = Boolean.TYPE;
        ListItemContent$7.e[8] = "java/lang/Boolean";
        objectArray[9] = "_H\\kT\u000e\u0004Q^xj\u053ed\rF\"\u0014\f\u0003Z\u0002z\u0012g";
        objectArray[10] = "o_q\u0011 )a^<r\u0270S7\u00153\u0011\u007f=w\u00160N";
        objectArray[11] = "w\u001e6\u0003+\u007f7\u0011 HYo#\u001d\u0012\u00164e#\u0007#>8{6\u00056\u0003\u001fi+\f_Hdr?Yd\u0010+rvadC4y5\u000fbIeqN";
        objectArray[12] = "_`s\u0005+vQa>f\u03f2\f\u0004-1\u0017-7\\b1^";
        objectArray[13] = "ttguE64wd*$\u01b9Ms|f@h-/ov_";
        objectArray[14] = "\u00047SmuoD4P2\u0014\u051d=3\u001ekx8_1@py";
        Object[] objectArray2 = objectArray;
        objectArray[15] = "Vi\u000fMFW\u0016f\u0019\u00064A\u0003zf\u0006\tZ\u001e.]^FZW\u0016X\u0003QDVtZ]JEo";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListItemContent$7.i(l, l2);
            object = d[n];
            try {
                if (!(object instanceof String)) break block2;
                ListItemContent$7.d[n] = clazz = Class.forName(e[n]);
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
        Field field = ListItemContent$7.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListItemContent$7.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ListItemContent$7.i(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            String string = e[n];
            int n2 = string.indexOf(8);
            Class clazz = ListItemContent$7.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListItemContent$7.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListItemContent$7.e(clazz3, string2, clazz2)) != null) {
                    ListItemContent$7.d[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListItemContent$7.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListItemContent$7.d[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListItemContent$7.j(220042225188828L, 0L);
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
        Method method = ListItemContent$7.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListItemContent$7.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ListItemContent$7.i(l, l2);
        Object object = d[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = e[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListItemContent$7.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListItemContent$7.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListItemContent$7.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListItemContent$7.d[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListItemContent$7.j(220042225188828L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListItemContent$7.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListItemContent$7.d[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListItemContent$7.j(220042225188828L, 0L);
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
            if (c == '\u00c5' || c == '\u00d9' || c == 'P' || c == 'H') {
                field = ListItemContent$7.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListItemContent$7.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'w' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00da' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListItemContent$7.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListItemContent$7.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
}

