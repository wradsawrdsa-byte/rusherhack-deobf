/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.system.IInteractions;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$34
implements IInteractions {
    public static final Rusherhack$34 field424;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    static {
        a = RusherhackImpl47.a(3338087513149718179L, 4061866874608398398L, MethodHandles.lookup().lookupClass()).a(195404198654271L);
        b = new Object[14];
        c = new String[14];
        Rusherhack$34.a();
        field424 = new Rusherhack$34();
    }

    @Override
    @Nullable
    public class_3965 getBlockHitResult(class_2338 class_23382, boolean bl, boolean bl2, double d) {
        long l = a ^ 0x44E2EDD56578L;
        boolean bl3 = bl2;
        Rusherhack$34 c_393BF8 = this;
        return Rusherhack$34.a("\u00d2", (Object)class_23382, (boolean)bl, (boolean)bl3, (double)d, (long)7546581273780886284L, (long)l);
    }

    @Override
    public boolean useBlock(class_2338 class_23382, class_1268 class_12682, boolean bl, boolean bl2) {
        long l = a ^ 0x61C7EE7D7ACL;
        boolean bl3 = bl2;
        Rusherhack$34 c_393BF8 = this;
        return (boolean)Rusherhack$34.a("\u00d2", (Object)class_23382, (Object)((Object)class_12682), (boolean)bl, (boolean)bl3, (long)-2706901500331721239L, (long)l);
    }

    @Override
    @Nullable
    public class_3965 getBlockPlaceHitResult(class_2338 class_23382, boolean bl, boolean bl2, double d) {
        long l = a ^ 0x78E926E9F586L;
        boolean bl3 = bl2;
        Rusherhack$34 c_393BF8 = this;
        return Rusherhack$34.a("\u00d2", (Object)class_23382, (boolean)bl, (boolean)bl3, (double)d, (long)-557190375716088781L, (long)l);
    }

    private Rusherhack$34() {
    }

    @Override
    public boolean placeBlock(class_2338 class_23382, class_1268 class_12682, boolean bl) {
        long l = a ^ 0x730CA1A3E5D8L;
        boolean bl2 = bl;
        Rusherhack$34 c_393BF8 = this;
        return (boolean)Rusherhack$34.a("\u00d2", (Object)class_23382, (Object)((Object)class_12682), (3 & 5) != 0, (boolean)bl2, (long)-1721886811522395422L, (long)l);
    }

    @Override
    public boolean useEntity(class_1297 class_12972, class_1268 object) {
        long l = a ^ 0x583BA69B94C4L;
        Rusherhack$34 c_393BF8 = object2;
        Object object2 = object;
        object = c_393BF8;
        return (boolean)Rusherhack$34.a("\u00d2", (Object)class_12972, (Object)object2, (long)-7420197084953300286L, (long)l);
    }

    @Override
    public boolean useBlock(class_3965 class_39652, class_1268 class_12682, boolean bl) {
        long l = a ^ 0x6EC005A44CD2L;
        boolean bl2 = bl;
        Rusherhack$34 c_393BF8 = this;
        return (boolean)Rusherhack$34.a("\u00d2", (Object)class_39652, (Object)((Object)class_12682), (boolean)bl2, (long)4688530795114227195L, (long)l);
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 48;
            case 1 -> 54;
            case 2 -> 43;
            case 3 -> 2;
            case 4 -> 59;
            case 5 -> 63;
            case 6 -> 46;
            case 7 -> 56;
            case 8 -> 45;
            case 9 -> 11;
            case 10 -> 38;
            case 11 -> 30;
            case 12 -> 29;
            case 13 -> 14;
            case 14 -> 26;
            case 15 -> 52;
            case 16 -> 35;
            case 17 -> 17;
            case 18 -> 24;
            case 19 -> 58;
            case 20 -> 57;
            case 21 -> 37;
            case 22 -> 51;
            case 23 -> 4;
            case 24 -> 23;
            case 25 -> 7;
            case 26 -> 8;
            case 27 -> 31;
            case 28 -> 32;
            case 29 -> 3;
            case 30 -> 60;
            case 31 -> 12;
            case 32 -> 44;
            case 33 -> 34;
            case 34 -> 6;
            case 35 -> 21;
            case 36 -> 40;
            case 37 -> 53;
            case 38 -> 25;
            case 39 -> 55;
            case 40 -> 42;
            case 41 -> 15;
            case 42 -> 16;
            case 43 -> 22;
            case 44 -> 41;
            case 45 -> 62;
            case 46 -> 27;
            case 47 -> 9;
            case 48 -> 61;
            case 49 -> 39;
            case 50 -> 18;
            case 51 -> 47;
            case 52 -> 1;
            case 53 -> 19;
            case 54 -> 33;
            case 55 -> 10;
            case 56 -> 50;
            case 57 -> 5;
            case 58 -> 36;
            case 59 -> 0;
            case 60 -> 28;
            case 61 -> 49;
            case 62 -> 13;
            default -> 20;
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
        Rusherhack$34.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u001c\u000e\rO!a\u0000\u0014\u000f\u0013;u\u0010\u0017D\u0002?}\u0016\u0012\u001eO\u0099";
        objectArray[1] = "\u0014~K#1{\u0014~\\\u007f=t\u000e5\\a=a\tD\r>o*";
        objectArray[2] = "c:\\\u0005d}c:KYhryqKGhg~\u0000\u0019\u0019?,";
        objectArray[3] = Boolean.TYPE;
        Rusherhack$34.c[3] = "java/lang/Boolean";
        objectArray[4] = "\u0010Y^ALf\u0010YI\u001d@i\n\u0012I\u0003@|\rc\u001b]\u00188";
        objectArray[5] = Double.TYPE;
        Rusherhack$34.c[5] = "java/lang/Double";
        objectArray[6] = "e~\u000fRi\u001fe~\u0018\u000ee\u0010\u007f5\u0018\u0010e\u0005xDHE2C";
        objectArray[7] = "r%D\u007f4ty*U0Uzr!Qj";
        objectArray[8] = "\u0006\tS=[SM\u000bHE\u02637\u000f]O!\u0012N\u000b\u001cFx*\r\bUX$L\rD]VE\u0010\t\u0007\u0016K#\u0010E\u000f\u0018*y\u0016U\\^IyCG\td\u0016,SZ\f\u001dV:LY6";
        objectArray[9] = "\u0011C0\u0012bfZA+j\u0440\u0002\u001a\u001fx\u0016jfLI#\u001a\u0013;]Sx\u0010/~L\u0015.j)<\u0010\\(\f)p\u0018RI";
        objectArray[10] = "\b\u0015p\u00007wC\u0017kx\u042b\u0013\u0001Al\u001c~j\u0005\u0000eEF)\u0006I{\u0019 )JAux|-\t\nh\u001e|a\u0001\u0004\tDzqRBjD/c\u0007x5\u0011?~\u0002\u0001u\u0007 }8";
        objectArray[11] = "z\t5\u0012-51\u000b.j\u0134Qs])\u000ed(w\u001c W\\h6\u0019}\u0010`-'_+jfo{\u0016-\ff#s\u0018LPb`8\u0005*P.h6dvTm#+\u0002v\u0018e-J";
        objectArray[12] = "P\u007f\u0000\u0014P3\u001b}\u001bl\u0244WY+\u001c\b\u0019.]j\u0015Q!n\u001coH\u0016\u001d+\r)\u001el\u001biQ`\u0018\n\u001b%YnyV\u001ff\u0012s\u001fVSn\u001c\u0012CR\u0010%\u0001tC\u001e\u0018+`";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "\u0006\u001d[u;\u000eM\u001f@\r\u010cj\n\u0019[`p\u0013J\u000fDcJSJ\r\u0013wv\u0016[KE\rpT\u0007\u0002Ckp\u0018\u000f\f\"7t[D\u0011D78SJp";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$34.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$34.b[n] = clazz = Class.forName(c[n]);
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
        Field field = Rusherhack$34.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$34.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$34.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$34.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$34.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$34.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$34.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$34.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$34.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$34.b(495502289726421L, 0L);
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
        Method method = Rusherhack$34.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$34.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$34.a(l, l2);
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
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$34.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$34.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$34.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$34.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$34.b(495502289726421L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$34.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$34.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$34.b(495502289726421L, 0L);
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
            if (c == '\u00a3' || c == 'C' || c == '\u00dd' || c == 'B') {
                field = Rusherhack$34.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00dd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$34.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$34.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/Rusherhack$34" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$34.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

