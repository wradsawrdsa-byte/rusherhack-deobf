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
import org.rusherhack.client.impl.NotificationManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.local.LocalAccess;

public final class LogImpl
implements ILog {
    private final NotificationManagerImpl field49;
    private static final long a = RusherhackImpl47.a(-2146207921469796923L, -583486344114770999L, MethodHandles.lookup().lookupClass()).a(276969242511413L);
    private static final Object[] b = new Object[13];
    private static final String[] d = new String[13];

    @Override
    public void debug(String object) {
        long l = a ^ 0x37B8FC866FEDL;
        LogImpl c_22AD0E = object2;
        Object object2 = object;
        object = c_22AD0E;
        LogImpl.b("\u00a4", (Object)LogImpl.b("J", (Object)object, (long)3190280597018405021L, (long)l), (Object)LogImpl.b("\u00c6", (long)3190344651279679572L, (long)l), (Object)object2, (long)3190494701934298371L, (long)l);
    }

    @Override
    public void warn(String object) {
        long l = a ^ 0x26F3D72DF140L;
        LogImpl c_22AD0E = object2;
        Object object2 = object;
        object = c_22AD0E;
        LogImpl.b("\u00a4", (Object)LogImpl.b("J", (Object)object, (long)-5554286307499182544L, (long)l), (Object)LogImpl.b("\u00c6", (long)-5554142914371895595L, (long)l), (Object)object2, (long)-5554069410837898322L, (long)l);
    }

    @Override
    public void error(String object) {
        long l = a ^ 0x14D0CE96B1CFL;
        LogImpl c_22AD0E = object2;
        Object object2 = object;
        object = c_22AD0E;
        LogImpl.b("\u00a4", (Object)LogImpl.b("J", (Object)object, (long)-980654262351907137L, (long)l), (Object)LogImpl.b("\u00c6", (long)-979611938365964810L, (long)l), (Object)object2, (long)-980437339398497503L, (long)l);
    }

    public LogImpl(NotificationManagerImpl iLog) {
        LogImpl c_22AD0E = iLog2;
        ILog iLog2 = iLog;
        iLog = c_22AD0E;
        ((LogImpl)iLog).field49 = iLog2;
    }

    @Override
    public void info(String object) {
        long l = a ^ 0x712DB11C914FL;
        LogImpl c_22AD0E = object2;
        Object object2 = object;
        object = c_22AD0E;
        LogImpl.b("\u00a4", (Object)LogImpl.b("J", (Object)object, (long)-3250365443826739649L, (long)l), (Object)LogImpl.b("\u00c6", (long)-3250183042453304320L, (long)l), (Object)object2, (long)-3250283286729737311L, (long)l);
    }

    static {
        LogImpl.a();
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 31;
            case 1 -> 41;
            case 2 -> 24;
            case 3 -> 54;
            case 4 -> 5;
            case 5 -> 49;
            case 6 -> 29;
            case 7 -> 55;
            case 8 -> 36;
            case 9 -> 28;
            case 10 -> 27;
            case 11 -> 11;
            case 12 -> 62;
            case 13 -> 53;
            case 14 -> 21;
            case 15 -> 45;
            case 16 -> 57;
            case 17 -> 17;
            case 18 -> 32;
            case 19 -> 2;
            case 20 -> 60;
            case 21 -> 18;
            case 22 -> 12;
            case 23 -> 44;
            case 24 -> 9;
            case 25 -> 0;
            case 26 -> 42;
            case 27 -> 56;
            case 28 -> 59;
            case 29 -> 58;
            case 30 -> 35;
            case 31 -> 37;
            case 32 -> 51;
            case 33 -> 1;
            case 34 -> 14;
            case 35 -> 46;
            case 36 -> 6;
            case 37 -> 43;
            case 38 -> 26;
            case 39 -> 47;
            case 40 -> 52;
            case 41 -> 19;
            case 42 -> 33;
            case 43 -> 23;
            case 44 -> 40;
            case 45 -> 50;
            case 46 -> 22;
            case 47 -> 15;
            case 48 -> 63;
            case 49 -> 61;
            case 50 -> 8;
            case 51 -> 7;
            case 52 -> 3;
            case 53 -> 10;
            case 54 -> 13;
            case 55 -> 38;
            case 56 -> 34;
            case 57 -> 48;
            case 58 -> 30;
            case 59 -> 39;
            case 60 -> 4;
            case 61 -> 16;
            case 62 -> 20;
            default -> 25;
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
        LogImpl.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "8Fo\bn|$\\mTth4_&Ep`2Z|\bud'X&\u0121";
        objectArray[1] = "a\u0013j-V(}\thqL<m\n#`H4k\u000fy-M0~\r#\u02a8";
        objectArray[2] = "(6KV\u0005\u001a4,I\n\u001f\u000e$/\u0002\u001b\u001b\u0006\"*XV\u0016\u001f.j_\u0001\u0004\u001b\")\u000219\u00003-J\u0011\u0014\u000e3-C\u0016:\u000e)%K\u001d\u0005";
        objectArray[3] = "G\u001e\u0002=3H[\u0004\u0000a)\\K\u0007Kp.OMB\u000b|5TN\u0005\u0006r5TG\u0002K].IA\n\fp IA\u0003\u000bG8MM";
        objectArray[4] = "O.z5^2D!kz#*W&b3";
        objectArray[5] = Void.TYPE;
        LogImpl.d[5] = "java/lang/Void";
        objectArray[6] = "&&fFa6-)w\t\u00008&\"sS";
        objectArray[7] = "_I`f$0\u0018R 2\u001fM?xZV\u001f:\u000e_w7/}\u0015\u001f#";
        objectArray[8] = "]k}o)j\u001ap=;\u0012\u0016*J]J\u0012`\f}j>\"'\u0017=>";
        objectArray[9] = "\u000fO\u0006'vuUCDK\u00a2\u0017\n\u0014\u0005);nN\u0013G7";
        objectArray[10] = "w1fgMW(vaj4B#(4\u001b\u000eR3$c+IIspX [\u0007rv)uL\u0000(NcgW\bvwg{\u000e\u0005N";
        objectArray[11] = "\u0015E&T7\u0010R^f\u0000\f\u007fft\u001d\u007fJo/\u00140Cf\u001b\u001fS+\u00032";
        Object[] objectArray2 = objectArray;
        objectArray[12] = "\u0006u(R\u000bYAnh\u00060(zP\u00128\n\u0002Atn\bM\u0019\u0001 ";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = LogImpl.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                LogImpl.b[n] = clazz = Class.forName(d[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = LogImpl.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = LogImpl.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = LogImpl.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = LogImpl.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = LogImpl.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = LogImpl.a(clazz3, string2, clazz2)) != null) {
                    LogImpl.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = LogImpl.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        LogImpl.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = LogImpl.b(452131564844276L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = LogImpl.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = LogImpl.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = LogImpl.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = LogImpl.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = LogImpl.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = LogImpl.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        LogImpl.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = LogImpl.b(452131564844276L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = LogImpl.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        LogImpl.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = LogImpl.b(452131564844276L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'J' || c == 'N' || c == '\u00c6' || c == '\u00ba') {
                field = LogImpl.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = LogImpl.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ca' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = LogImpl.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/LogImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(LogImpl.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

