/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.notification;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class NotificationType
/* [decompilation] original superclass was java.lang.Enum */ {
    public static final /* enum */ NotificationType WARNING;
    private static final /* synthetic */ NotificationType[] W;
    private final int string25;
    private final long invoke37;
    public static final /* enum */ NotificationType DEBUG;
    public static final /* enum */ NotificationType INFO;
    public static final /* enum */ NotificationType HINT;
    public static final /* enum */ NotificationType ERROR;
    private static String[] field210;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public long getLifeSpan() {
        long l = a ^ 0x5B734F955B56L;
        return this.invoke37;
    }

    private static /* synthetic */ NotificationType[] string138() {
        long l = a ^ 0xDF037087B08L;
        NotificationType[] notificationTypeArray = new NotificationType[5];
        notificationTypeArray[3 ^ 3] = INFO;
        notificationTypeArray[3 & 5] = WARNING;
        notificationTypeArray[2] = ERROR;
        notificationTypeArray[3] = HINT;
        notificationTypeArray[4] = DEBUG;
        return notificationTypeArray;
    }

    public static NotificationType[] values() {
        long l = a ^ 0x40C64BE8561EL;
        return (NotificationType[])W.clone();
    }

    private NotificationType(int n2, long l) {
        NotificationType notificationType;
        int n3 = n2;
        NotificationType notificationType2 = notificationType = this;
        notificationType2.string25 = n3;
        notificationType2.invoke37 = l;
    }

    public static NotificationType fromTypeID(int n) {
        NotificationType notificationType;
        block10: {
            boolean bl;
            block12: {
                block11: {
                    long l = a ^ 0x80643BC974FL;
                    int n2 = n;
                    NotificationType[] notificationTypeArray = NotificationType.values();
                    int n3 = notificationTypeArray.length;
                    String[] stringArray = NotificationType.string29();
                    int n4 = n = 3 & 4;
                    while (n4 < n3) {
                        block9: {
                            NotificationType notificationType2 = notificationTypeArray[n];
                            try {
                                try {
                                    n4 = notificationType2.getTypeID();
                                    if (stringArray == null) continue;
                                    if (n4 != n2) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw NotificationType.a(class_1512);
                                }
                                return notificationType2;
                            }
                            catch (class_151 class_1513) {
                                throw NotificationType.a(class_1513);
                            }
                        }
                        n4 = ++n;
                    }
                    try {
                        try {
                            notificationType = null;
                            if (stringArray != null) break block10;
                            if (!Setting.string87()) break block11;
                        }
                        catch (class_151 class_1514) {
                            throw NotificationType.a(class_1514);
                        }
                        bl = false;
                        break block12;
                    }
                    catch (class_151 class_1515) {
                        throw NotificationType.a(class_1515);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
        return notificationType;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public int getTypeID() {
        long l = a ^ 0x224300CB8DEDL;
        return this.string25;
    }

    public static NotificationType valueOf(String string) {
        long l = a ^ 0x2D28B8D6F115L;
        return (NotificationType)((Object)NotificationType.a("C", NotificationType.class, (Object)string, (long)4426331397925158625L, (long)l));
    }

    public static void string148(String[] stringArray) {
        field210 = stringArray;
    }

    public static String[] string29() {
        return field210;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String a(byte[] byArray) {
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
            case 0 -> 29;
            case 1 -> 16;
            case 2 -> 23;
            case 3 -> 34;
            case 4 -> 46;
            case 5 -> 45;
            case 6 -> 18;
            case 7 -> 8;
            case 8 -> 49;
            case 9 -> 17;
            case 10 -> 4;
            case 11 -> 47;
            case 12 -> 24;
            case 13 -> 28;
            case 14 -> 26;
            case 15 -> 38;
            case 16 -> 5;
            case 17 -> 30;
            case 18 -> 2;
            case 19 -> 42;
            case 20 -> 61;
            case 21 -> 39;
            case 22 -> 25;
            case 23 -> 22;
            case 24 -> 43;
            case 25 -> 32;
            case 26 -> 9;
            case 27 -> 19;
            case 28 -> 20;
            case 29 -> 56;
            case 30 -> 21;
            case 31 -> 51;
            case 32 -> 55;
            case 33 -> 41;
            case 34 -> 27;
            case 35 -> 12;
            case 36 -> 50;
            case 37 -> 31;
            case 38 -> 54;
            case 39 -> 60;
            case 40 -> 40;
            case 41 -> 10;
            case 42 -> 48;
            case 43 -> 35;
            case 44 -> 11;
            case 45 -> 0;
            case 46 -> 58;
            case 47 -> 57;
            case 48 -> 63;
            case 49 -> 1;
            case 50 -> 37;
            case 51 -> 6;
            case 52 -> 36;
            case 53 -> 7;
            case 54 -> 53;
            case 55 -> 62;
            case 56 -> 13;
            case 57 -> 15;
            case 58 -> 3;
            case 59 -> 59;
            case 60 -> 14;
            case 61 -> 33;
            case 62 -> 52;
            default -> 44;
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
        NotificationType.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u0000=qL\u000b\u0003\u001c's\u0010\u0011\u0017\f$8\u0001\u0016\u0004\nax\r\r\u001f\t&u\u0003\r\u001f\u0000!8,\u0016\u0002\u0006)\u007f\u0001\u0018\u0002\u0006 x6\u0000\u0006\n";
        objectArray[1] = Integer.TYPE;
        NotificationType.c[1] = "java/lang/Integer";
        objectArray[2] = "&ol\rxP\u000fVp\u0017z\f\u0015B`\u00141\u001d\u0012QfQq\u0011\tJe\u0016|\u001f\tJl\u001110\u0012Wj\u0019v\u001d\u001cWj\u0010q*\u0004SfD";
        objectArray[3] = "!5C\u0001BK=/A]X_-,\nL_L+iWJDJ')C\u0001c[:3MAW";
        objectArray[4] = Boolean.TYPE;
        NotificationType.c[4] = "java/lang/Boolean";
        objectArray[5] = "(wg\u0010\u001eU]Wl\u001f\u000f\u001a O\u007f\u0018\u0006SH";
        objectArray[6] = Void.TYPE;
        NotificationType.c[6] = "java/lang/Void";
        objectArray[7] = "\u00139\u0019X\u001d\"\u00139\u000e\u0004\u0011-\tr\u000e\u001a\u00118\u000e\u0003\\CA";
        objectArray[8] = "\u0001M\r\u001d<\u0007(t\u0011\u0007>[2`\u0001\u0004uJ5s\u0007A5F.h\u0004\u00068H.h\r\u0001ug5u\u000b\t2J;u\u000b\u00005}#q\u0007T";
        objectArray[9] = "3F.D\\\u00038I?\u000b7\u0001,J";
        objectArray[10] = "nWsy}%eXb6\u0010%eEv";
        objectArray[11] = ",PY*7\u0019'_HeJ\u00014XA,";
        objectArray[12] = Long.TYPE;
        NotificationType.c[12] = "java/lang/Long";
        objectArray[13] = "XW6s\u0003;-w=|\u0012tPo.{\u001b=8";
        objectArray[14] = "Y<m\u0013y:E&oOc.U%$^g&S ~\u0013j?_`\u007fIb#E`CIn\"c:cQx";
        objectArray[15] = "T^\u0005\u0016\u00122}g\u0019\f\u0010ngs\t\u000f[\u007f``\u000fJ\u001bs{{\f\r\u0016}{{\u0005\n[R`f\u0003\u0002\u001c\u007fnf\u0003\u000b\u001bHvb\u000f_";
        objectArray[16] = "RhW&h~NrUzrj^q\u001ekvbXtD&{{T4E|sgN4_jpn^nC&Jg\\cUzSeMoD";
        objectArray[17] = "3:rr%t85c=Dz3>gg";
        objectArray[18] = "^\u001c\\(h^CUQUOdk)vUmLA\u0013F5p\u0005L";
        objectArray[19] = "p\u0006\u0014}\u001e\u0000mO\u0019\u0000\u0540`.\u0010Ul\u0011YgLUmt\\u\u0014\u0015\u007fI\t~K\r\u0000";
        objectArray[20] = "_G\r{\b|\u0000D\u0017wk6n\u0001\u001dhZfSX\u001fs\u0012\u001aQL\u0011'\u0017'\bN\nok";
        objectArray[21] = "e\u0017by\u0012}x^o\u0004\u048d\u001dc\u001cct\u0000};\u0019-xx";
        objectArray[22] = "4u>@R/bpx\u0010k\u0393\u000e,t\u000bW/pwx\u0013\u0006H";
        objectArray[23] = ".z \u00143'5y!\u0005_aDx6\tn1y!4\u0012&M{5:F#p\"7!\u000e_";
        objectArray[24] = "0\u0015\bi1\u000e-\\\u0005\u00144\u0003#;\tl6/\u0013gA~8\n&\u001d\u001b+#\u0001_";
        objectArray[25] = ",\r\u0012i6-1D\u001f\u0014\u01d5Mr\u001bSx9t;GSy\\";
        objectArray[26] = "\u0019|c\u001e\\x\u00045nczU<S\\cYj\u0006sy\u0003D#\u000b";
        objectArray[27] = "Cf0iu\u0004\u0015cv9L\u0187y?z\"p\u0004\u0007dv:!cEok(3^\u0010d40L";
        objectArray[28] = "7,r\u0003\t\u0016g.pDi\u0013`6i\u0011.\u0003\tm%AQ\u001df6j\u001a\u0011m6 jM\u0015Po\"q\u0005iSw4k\u001c\u0012\u0003u6,|";
        objectArray[29] = "Z}q\u001d`XG4|`\u01fc8\u0005ix\u00001VRe0\u000f";
        objectArray[30] = "\tQTh|G\u0014\u0018Y\u0015\u007f'[\u001a\u0014o|V\u0006L\u0014{\u0016\u001a_\u0013^\u007fgG\t\u0013J\u0015";
        objectArray[31] = "\u0004GY\u000bRq\u0019\u000eTvgX1sh0w\u0011\u0004GY\u000bRq\u0019\u000eT";
        objectArray[32] = "\u000fqZl$\u0019\u00128W\u00110\u0010\u0004~GjN\u0010\u0019rZi.H\u001c<V\u0011";
        objectArray[33] = "`\u0016<\u001bg#}_1fL\u0005A#L\t\u007f3r\u000e,\u00146>";
        objectArray[34] = "I'rm=dTn\u007f\u0010\b\u0004O,s`/d\u0017)=l";
        objectArray[35] = "N%HqOpSlE\feQg\u000b8cW`\\=X~\u001em";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "cW:\u0003T\u0019~\u001e7~\u0164y5O)\u001aG\u0003o\u001a2\u0011";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = NotificationType.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                NotificationType.b[n] = clazz = Class.forName(c[n]);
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
        Field field = NotificationType.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = NotificationType.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = NotificationType.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = NotificationType.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = NotificationType.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = NotificationType.a(clazz3, string2, clazz2)) != null) {
                    NotificationType.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = NotificationType.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        NotificationType.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = NotificationType.b(1231592172264259L, 0L);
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
        Method method = NotificationType.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = NotificationType.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = NotificationType.a(l, l2);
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
                clazz3 = NotificationType.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = NotificationType.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = NotificationType.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        NotificationType.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = NotificationType.b(1231592172264259L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = NotificationType.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        NotificationType.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = NotificationType.b(1231592172264259L, 0L);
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
            if (c == 'H' || c == 'x' || c == '\u00c9' || c == '\u00d6') {
                field = NotificationType.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'H' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = NotificationType.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00da' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = NotificationType.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/notification/NotificationType" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(NotificationType.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

