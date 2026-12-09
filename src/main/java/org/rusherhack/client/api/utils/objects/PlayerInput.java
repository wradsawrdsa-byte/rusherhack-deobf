/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.objects;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_10185;
import net.minecraft.class_151;
import net.minecraft.class_241;
import net.minecraft.class_746;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class PlayerInput
/* [decompilation] original superclass was java.lang.Record */ {
    private final boolean field297;
    private final boolean field187;
    private final boolean field470;
    private final boolean field367;
    private final boolean field415;
    private final boolean field217;
    private static String field324;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public boolean right() {
        long l = a ^ 0x6A593CE406B2L;
        return this.field297;
    }

    public float y() {
        boolean bl;
        float f;
        block3: {
            PlayerInput playerInput;
            block4: {
                long l = a ^ 0x12A04598572AL;
                playerInput = this;
                f = 0.0f;
                String string = PlayerInput.invoke134();
                try {
                    bl = playerInput.forward();
                    if (string != null) break block3;
                    if (!bl) break block4;
                }
                catch (class_151 class_1512) {
                    throw PlayerInput.a(class_1512);
                }
                f += 1.0f;
            }
            bl = playerInput.backwards();
        }
        if (bl) {
            f -= 1.0f;
        }
        return f;
    }

    public boolean backwards() {
        long l = a ^ 0x6AEA3B1D4E4DL;
        return this.field217;
    }

    @Override
    public final boolean equals(Object object) {
        PlayerInput playerInput = object2;
        Object object2 = object;
        object = playerInput;
        return (boolean)(Boolean)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("equals", new Object[]{PlayerInput.class, "\u03ac;\u01fc;\u0451;\u027e;\u01d1;\u03f2", "\u03ac", "\u01fc", "\u0451", "\u027e", "\u01d1", "\u03f2"}, object, object2);
    }

    @Override
    public final int hashCode() {
        return (int)(Integer)org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("hashCode", new Object[]{PlayerInput.class, "\u03ac;\u01fc;\u0451;\u027e;\u01d1;\u03f2", "\u03ac", "\u01fc", "\u0451", "\u027e", "\u01d1", "\u03f2"}, this);
    }

    public boolean forward() {
        long l = a ^ 0x6817CDBA6188L;
        return this.field367;
    }

    public static String $(String string) {
        long l = a ^ 0x49B4A1FD90C1L;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (3 >> 1);
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 5;
        int unused0 = 5 << 4 ^ (2 << 2 ^ 3);
        int n4 = n2;
        int n5 = (2 ^ 5) << 3 ^ 5;
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw PlayerInput.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw PlayerInput.a(class_1513);
        }
        return new String(cArray);
    }

    @Override
    public final String toString() {
        return org.rusherhack.core.zkm.ZkmBootstrap.bootstrap("toString", new Object[]{PlayerInput.class, "\u03ac;\u01fc;\u0451;\u027e;\u01d1;\u03f2", "\u03ac", "\u01fc", "\u0451", "\u027e", "\u01d1", "\u03f2"}, this);
    }

    public class_241 horizontalVector() {
        long l = a ^ 0x6D76DB3C61EDL;
        return new class_241(this.x(), this.y());
    }

    public float x() {
        boolean bl;
        float f;
        block3: {
            PlayerInput playerInput;
            block4: {
                long l = a ^ 0x7B72AC472FB9L;
                playerInput = this;
                f = 0.0f;
                String string = PlayerInput.invoke134();
                try {
                    bl = playerInput.left();
                    if (string != null) break block3;
                    if (!bl) break block4;
                }
                catch (class_151 class_1512) {
                    throw PlayerInput.a(class_1512);
                }
                f += 1.0f;
            }
            bl = playerInput.right();
        }
        if (bl) {
            f -= 1.0f;
        }
        return f;
    }

    public PlayerInput(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        PlayerInput playerInput;
        boolean bl7 = bl6;
        PlayerInput playerInput2 = playerInput = this;
        PlayerInput playerInput3 = playerInput;
        PlayerInput playerInput4 = playerInput;
        playerInput4.field367 = bl;
        playerInput4.field217 = bl2;
        playerInput3.field470 = bl3;
        playerInput3.field297 = bl4;
        playerInput2.field187 = bl5;
        playerInput2.field415 = bl7;
    }

    public PlayerInput(class_10185 record) {
        super(((class_10185)record2).comp_3159(), ((class_10185)record2).comp_3160(), ((class_10185)record2).comp_3161(), ((class_10185)record2).comp_3162(), ((class_10185)record2).comp_3163(), ((class_10185)record2).comp_3164());
        PlayerInput playerInput = record2;
        Record record2 = record;
        record = playerInput;
    }

    public boolean left() {
        long l = a ^ 0x3971984968E7L;
        return this.field470;
    }

    public boolean sneaking() {
        long l = a ^ 0x77F7B37EFEEAL;
        return this.field415;
    }

    public boolean jumping() {
        long l = a ^ 0x51A717EC66D1L;
        return this.field187;
    }

    public PlayerInput(class_746 object) {
        long l = a ^ 0x59492B965FC2L;
        PlayerInput playerInput = object2;
        Object object2 = object;
        object = playerInput;
    }

    public boolean hasHorizontalInput() {
        float f;
        block11: {
            block12: {
                float f2;
                block9: {
                    long l = a ^ 0x597911D19BB7L;
                    String string = PlayerInput.invoke134();
                    try {
                        block10: {
                            try {
                                try {
                                    try {
                                        float f3 = this.x() - 0.0f;
                                        f2 = f3 == 0.0f ? 0 : (f3 > 0.0f ? 1 : -1);
                                        if (string != null) break block9;
                                        if (f2 == false) {
                                        }
                                        break block10;
                                    }
                                    catch (class_151 class_1512) {
                                        throw PlayerInput.a(class_1512);
                                    }
                                    float f4 = this.y() - 0.0f;
                                    f = f4 == 0.0f ? 0 : (f4 > 0.0f ? 1 : -1);
                                    if (string != null) break block11;
                                }
                                catch (class_151 class_1513) {
                                    throw PlayerInput.a(class_1513);
                                }
                                if (f == false) break block12;
                            }
                            catch (class_151 class_1514) {
                                throw PlayerInput.a(class_1514);
                            }
                        }
                        f2 = 1.0f;
                    }
                    catch (class_151 class_1515) {
                        throw PlayerInput.a(class_1515);
                    }
                }
                return (boolean)f2;
            }
            f = 0.0f;
        }
        return (boolean)f;
    }

    public static void g(String string) {
        field324 = string;
    }

    public static String invoke134() {
        return field324;
    }

    static {
        a = RusherhackImpl47.a(7173111014994492990L, -1122508497235716706L, MethodHandles.lookup().lookupClass()).a(30280694605635L);
        long l = a ^ 0x37B8AA614150L;
        b = new Object[31];
        c = new String[31];
        PlayerInput.a();
        if (PlayerInput.invoke134() != null) {
            PlayerInput.g("TEySUc");
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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
            case 0 -> 30;
            case 1 -> 32;
            case 2 -> 15;
            case 3 -> 31;
            case 4 -> 40;
            case 5 -> 63;
            case 6 -> 38;
            case 7 -> 50;
            case 8 -> 16;
            case 9 -> 42;
            case 10 -> 53;
            case 11 -> 49;
            case 12 -> 44;
            case 13 -> 2;
            case 14 -> 51;
            case 15 -> 21;
            case 16 -> 25;
            case 17 -> 58;
            case 18 -> 14;
            case 19 -> 41;
            case 20 -> 27;
            case 21 -> 17;
            case 22 -> 52;
            case 23 -> 36;
            case 24 -> 24;
            case 25 -> 23;
            case 26 -> 26;
            case 27 -> 39;
            case 28 -> 11;
            case 29 -> 57;
            case 30 -> 35;
            case 31 -> 10;
            case 32 -> 61;
            case 33 -> 20;
            case 34 -> 54;
            case 35 -> 3;
            case 36 -> 34;
            case 37 -> 19;
            case 38 -> 56;
            case 39 -> 45;
            case 40 -> 37;
            case 41 -> 13;
            case 42 -> 47;
            case 43 -> 5;
            case 44 -> 12;
            case 45 -> 29;
            case 46 -> 22;
            case 47 -> 4;
            case 48 -> 0;
            case 49 -> 8;
            case 50 -> 6;
            case 51 -> 9;
            case 52 -> 62;
            case 53 -> 55;
            case 54 -> 59;
            case 55 -> 28;
            case 56 -> 7;
            case 57 -> 46;
            case 58 -> 1;
            case 59 -> 33;
            case 60 -> 43;
            case 61 -> 48;
            case 62 -> 60;
            default -> 18;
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
        PlayerInput.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "/\u001e7\u0007{0/\u001e [w?5U Ew*2$t\u001d\"";
        objectArray[1] = "\u0004*i\fy\u0006\u0004*~Pu\t\u001ea~Nu\u001c\u0019\u0010,\u0012%W_";
        objectArray[2] = "\u0006yK#]\u0017\u0006y\\\u007fQ\u0018\u001c2\\aQ\r\u001bC\b9\u0006";
        objectArray[3] = "Fo908[Zu;l\"OJvp}&GLs*0+^@3+j#BZ31| KJi-0\u001aBHd;l\u0003@Yh*";
        objectArray[4] = Boolean.TYPE;
        PlayerInput.c[4] = "java/lang/Boolean";
        objectArray[5] = "\u0011s\u001d\\\u0014\u0003\u001a|\f\u0013i\u001b\t{\u0005Z";
        objectArray[6] = "Mh\u000b\r\u0019UMh\u001cQ\u0015ZW#\u001cO\u0015OPRN\u0016E";
        objectArray[7] = Integer.TYPE;
        PlayerInput.c[7] = "java/lang/Integer";
        objectArray[8] = Character.TYPE;
        PlayerInput.c[8] = "java/lang/Character";
        objectArray[9] = Void.TYPE;
        PlayerInput.c[9] = "java/lang/Void";
        objectArray[10] = Float.TYPE;
        PlayerInput.c[10] = "java/lang/Float";
        objectArray[11] = ")GJbW\u0006\"H[-6\b)C_w";
        objectArray[12] = "\u001a@Xq\u0005}^ROtldMNT\u001fWm\u001e\u0019WfVyJR(";
        objectArray[13] = "auexi\u00180je#\u0015\u0018:g'Qisg73hw\u00149o?x\u0015Mgnaf~\u0003?4:\u0018";
        objectArray[14] = "GY\u001e\u001e{g\u0010\u001bXfhy\u0013\u0000\u000b1;$GYZf?t\u0007\u0016\u0006W=\"\u0014\b";
        objectArray[15] = "AQ\u0011?2\u000e\u0005C\u0006:[\u042a{\n\fob\f\u0002\u000b\u0018;)";
        objectArray[16] = "\u001c\u0014r-AkX\u0006e((\u054b&Oy{HjM\u001ef{\u0013\u0016";
        objectArray[17] = "`9W%[3$+@ 2?ZfLsSr$gA-\fN";
        objectArray[18] = ",+\u0001Cx\bh9\u0016F\u0011\u0005\u0016t\u001a\u0015pIhu\u0017K/u";
        objectArray[19] = "d%XS0.gb\r\bJ~<4W_\u001d+l`\b3s-$!NL$ob";
        objectArray[20] = "\nA.Wj=NS9R\u0003\u03ba0\u001a3\u0007:?I\u001b'Sq";
        objectArray[21] = "p9\u0000\u00132,4+\u0017\u0016[\u0188Jb\u001dCb.3c\t\u0017)";
        objectArray[22] = "\u0007^w~TcCL`{=tTUdoTdQE\u0007+P \u0004A~*DtO>";
        objectArray[23] = "\u0019T\u0014Sz)]F\u0003V\u0013=#\b\u0006\u0005q+LL\u001cPkT\u001fV\\_l;[L\tE\u0013";
        objectArray[24] = "z,Ai\u0016k>>Vl\u007fl!#Q{\u007f--r\bx\u0006,9&C\u0007";
        objectArray[25] = "\u001d+H-\u000fPY9_(fC@1G*\u001cA'pU}_R^qA)\u0014-";
        objectArray[26] = "!vGOXVpiG\u0014$Ywk\u0010SD='4\u0011_FZyl\u001dO$";
        objectArray[27] = ".{*\u0013A+ji=\u0016(\u0220\u0014 7C\u0011)m!#\u0017Z";
        objectArray[28] = "\u0001lNUD\u0010E~YP-\u03c9;7S\u0005\u0014\u0012B6GQ_";
        objectArray[29] = "WAO3\\\u0000\u0013SX65\u0012m\u001aDeU\u0001\u0006K[e\u000e}S\u0011@1N\u0002UX\u000e,5";
        Object[] objectArray2 = objectArray;
        objectArray[30] = "S\nL|\u0011\u001b\u0017\u0018[yx\u0192iQQ,A\u0019\u0010PEx\n";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PlayerInput.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                PlayerInput.b[n] = clazz = Class.forName(c[n]);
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
        Field field = PlayerInput.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PlayerInput.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = PlayerInput.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerInput.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerInput.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerInput.a(clazz3, string2, clazz2)) != null) {
                    PlayerInput.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerInput.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerInput.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerInput.b(835205473293466L, 0L);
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
        Method method = PlayerInput.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PlayerInput.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = PlayerInput.a(l, l2);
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
                clazz3 = PlayerInput.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerInput.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerInput.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerInput.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerInput.b(835205473293466L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerInput.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerInput.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerInput.b(835205473293466L, 0L);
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
            if (c == '\u00fb' || c == '\u00d1' || c == 'B' || c == '\u00d0') {
                field = PlayerInput.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'B' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PlayerInput.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'X' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PlayerInput.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerInput" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerInput.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

