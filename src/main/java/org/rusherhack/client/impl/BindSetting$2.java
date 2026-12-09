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
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.impl.RusherhackImpl23;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public final class BindSetting$2
extends BindSetting {
    public final /* synthetic */ ToggleableModule field104;
    private static int field79;
    private static final long b;
    private static final Object[] i;
    private static final String[] j;

    public IKey invoke83() {
        long l = b ^ 0x4174C8770F4CL;
        return (IKey)RusherHackAPI.getBindManager().getBindRegistry().get((Object)this.field104);
    }

    public BindSetting$2(RusherhackImpl23 c_70BF95, String string, String string2, IKey iKey, ToggleableModule jsonSerializable) {
        super(string, string2, iKey);
        BindSetting$2 c_254901 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        jsonSerializable = c_254901;
        ((BindSetting$2)jsonSerializable).field104 = jsonSerializable2;
    }

    public void field634(IKey object) {
        long l = b ^ 0x2D70B5B1CBA2L;
        BindSetting$2 c_254901 = object2;
        Object object2 = object;
        object = c_254901;
        RusherHackAPI.getBindManager().setBind(((BindSetting$2)object).field104, (IKey)((Object)((IBindable)((Object)((IKey)object2)))));
        super.setValue(object2);
    }

    public static void invoke53(int n) {
        field79 = n;
    }

    public static int field219() {
        return field79;
    }

    public static int field329() {
        int n = BindSetting$2.field219();
        try {
            if (n == 0) {
                return 109;
            }
        }
        catch (class_151 class_1512) {
            throw BindSetting$2.c(class_1512);
        }
        return 0;
    }

    static {
        b = RusherhackImpl47.a(-1201975659069632913L, -3759445979555634901L, MethodHandles.lookup().lookupClass()).a(273677590868865L);
        long l = b ^ 0x5CDABB96B089L;
        i = new Object[19];
        j = new String[19];
        BindSetting$2.c();
        if (BindSetting$2.field329() != 0) {
            BindSetting$2.invoke53(126);
        }
    }

    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 21;
            case 2 -> 14;
            case 3 -> 52;
            case 4 -> 46;
            case 5 -> 51;
            case 6 -> 43;
            case 7 -> 12;
            case 8 -> 20;
            case 9 -> 48;
            case 10 -> 53;
            case 11 -> 25;
            case 12 -> 32;
            case 13 -> 31;
            case 14 -> 39;
            case 15 -> 3;
            case 16 -> 57;
            case 17 -> 59;
            case 18 -> 58;
            case 19 -> 44;
            case 20 -> 55;
            case 21 -> 19;
            case 22 -> 7;
            case 23 -> 63;
            case 24 -> 40;
            case 25 -> 37;
            case 26 -> 16;
            case 27 -> 5;
            case 28 -> 27;
            case 29 -> 23;
            case 30 -> 9;
            case 31 -> 61;
            case 32 -> 45;
            case 33 -> 41;
            case 34 -> 11;
            case 35 -> 28;
            case 36 -> 17;
            case 37 -> 60;
            case 38 -> 62;
            case 39 -> 8;
            case 40 -> 33;
            case 41 -> 26;
            case 42 -> 15;
            case 43 -> 2;
            case 44 -> 36;
            case 45 -> 13;
            case 46 -> 38;
            case 47 -> 22;
            case 48 -> 56;
            case 49 -> 35;
            case 50 -> 50;
            case 51 -> 34;
            case 52 -> 18;
            case 53 -> 54;
            case 54 -> 29;
            case 55 -> 47;
            case 56 -> 42;
            case 57 -> 0;
            case 58 -> 1;
            case 59 -> 4;
            case 60 -> 6;
            case 61 -> 24;
            case 62 -> 30;
            default -> 49;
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
        BindSetting$2.j[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = i;
        i[0] = "e\u0010q\u0003M\u0016y\ns_W\u0002i\t8NS\no\fb\u0003V\u000ez\u000e8\u043c";
        objectArray[1] = "(B^h]L4X\\4GX$[\u0017%@K\"\u001e[/A]i[\\?\u0001p\fU@";
        objectArray[2] = Void.TYPE;
        BindSetting$2.j[2] = "java/lang/Void";
        objectArray[3] = Integer.TYPE;
        BindSetting$2.j[3] = "java/lang/Integer";
        objectArray[4] = "Jf\r)\"(V|\u000fu8<F\u007fDd<4@z\u001e)1-L:8r#5@f\"f36dD#";
        objectArray[5] = "\u0007ki\u0016\u0014B\u001bqkJ\u000eV\u000br [\n^\rwz\u0016\u0007G\u00017lQ\bSFPLQ\bS%x`Y\u0001R\u001a";
        objectArray[6] = "TL V-{HV\"\n7oXUi\u001b0|^\u0010%\u00111j\u0015w\u0005\u00111jZ\\+\u001d";
        objectArray[7] = "&damH{:~c1Ro*}( Vg,xrm[~ 8`&[z<dcmWa-cj&\u0014Z&qa/_o+zc\u000eUj<zc";
        objectArray[8] = "j\u0000\u0011VHkn\u001d\u0011GUk-\u0012^PRww\u001dS\rI`i\u0011\\WU,L\u0016UFEv1;]ICaw9^S";
        objectArray[9] = "\u001d}3En^\u0016r\"\n\u000fP\u001dy&P";
        objectArray[10] = "kd.+]y-&*w#m=d\tpEzP$,p\u001au(i(nH\u0016ir:`\\rli-/#/+zs)\u001cd7e2\u0011";
        objectArray[11] = "9RuH$U#D6'\u0533;`\\0V;_eG'\u0019D\u0002\"Ty\u001f{I>K8'";
        objectArray[12] = "\u001bw3w!N]\"lwGSMe\u001f}!Pep3u(QZ\u0019n`*\u0006^v(\".Z ";
        objectArray[13] = " D. \u001er:RmO\u0132\u001c}\u0010r!\u0015%8\u001f{0";
        objectArray[14] = ";/TzK\u0015:/I~vFk4+)\rY`,U/\u001bEbH\u0015l\u0006Ob6\u0013z\u001aM\u0006";
        objectArray[15] = "\u007f\u0006{Pi&e\u00108?\u02b3H%\u001b<^3.u\u0013;[\t";
        objectArray[16] = "%x.\u0000Q\u0017?nmo\u0275y\u007fei\u000e\u000b\u001f/mn\u000b1@>~\"W\u000e\u000b\"aco";
        objectArray[17] = "e\u0004,ILF#F(\u00152F3\u0004\u000b\u0012TE\u0004\u0015.\u0012IU$\tANUV3E}OUK7x";
        Object[] objectArray2 = objectArray;
        objectArray[18] = "\u0001Rboc\u0013\u001bD!\u0000\u03f4}X\\'q|\u0019]G0>\u0003";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = BindSetting$2.i(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                BindSetting$2.i[n] = clazz = Class.forName(j[n]);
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
        Field field = BindSetting$2.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = BindSetting$2.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = BindSetting$2.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = BindSetting$2.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = BindSetting$2.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = BindSetting$2.e(clazz3, string2, clazz2)) != null) {
                    BindSetting$2.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = BindSetting$2.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        BindSetting$2.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = BindSetting$2.j(690988222704585L, 0L);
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
        Method method = BindSetting$2.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = BindSetting$2.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = BindSetting$2.i(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = BindSetting$2.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = BindSetting$2.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = BindSetting$2.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        BindSetting$2.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = BindSetting$2.j(690988222704585L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = BindSetting$2.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        BindSetting$2.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = BindSetting$2.j(690988222704585L, 0L);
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
            if (c == '\u00c5' || c == '\u00e6' || c == 'P' || c == '\u00c9') {
                field = BindSetting$2.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = BindSetting$2.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00da' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = BindSetting$2.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/BindSetting$2" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(BindSetting$2.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
}

