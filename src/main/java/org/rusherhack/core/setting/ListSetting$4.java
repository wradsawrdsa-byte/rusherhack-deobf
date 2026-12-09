/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl38;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class ListSetting$4
extends AbstractCommand {
    public final /* synthetic */ ListSetting this$0;
    private static final long a = RusherhackImpl47.a(-8792058538691750446L, -4968990333128852856L, MethodHandles.lookup().lookupClass()).a(254595217839954L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] g;
    private static final String[] h;

    @CommandExecutor
    @CommandExecutor$Argument(value={"element"})
    public String remove(T t) {
        ListSetting$4 listSetting$4;
        long l = a ^ 0x3324AB525D70L;
        ListSetting$4 listSetting$42 = listSetting$4 = string;
        String string = listSetting$42.this$0.getElementDisplayName(t);
        try {
            if (listSetting$42.this$0.remove(t)) {
                long unused0 = 0x4C6110391FE4D0A4L ^ l;
                Object[] objectArray = new Object[2];
                objectArray[3 >> 2] = string;
                objectArray[4 ^ 5] = listSetting$4.this$0.getDisplayString();
                return ListSetting$4.b("\u00e0", "F y*b pe164#f*ye`-qe164)}6`", (Object)objectArray, (long)-2969504103688843018L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw ListSetting$4.a(class_1512);
        }
        long unused1 = 0x569C7A1350B31CBEL ^ l;
        Object[] objectArray = new Object[2];
        objectArray[3 ^ 3] = string;
        objectArray[3 >> 1] = listSetting$4.this$0.getDisplayString();
        return ListSetting$4.b("\u00e0", RusherhackImpl38.U("<enc:746fbd08>"), (Object)objectArray, (long)-2969504103688843018L, (long)l);
    }

    public ListSetting$4(ListSetting listSetting, AbstractCommand abstractCommand, String string, String object) {
        ListSetting$4 listSetting$4 = object2;
        Object object2 = object;
        object = listSetting$4;
        ((ListSetting$4)object).this$0 = listSetting;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        g = new Object[17];
        h = new String[17];
        ListSetting$4.a();
        d = new HashMap(13);
        long l = a ^ 0x4F563C375B2CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00d4\u0088)\u00fa\u00d9\u00a1\u0004\u0085\u0016_\u00bd\u00a4\n\u00b4t@\u0085\u00f9\u00ed\u009eW\fN&t\u00e5\u00fcL;\u00df\u0090\u00e6`\u00cd\u00e4\u00d9\u0089)z \u00fd\u00c2T\u00d2\u0091\u0093kb\u0014\u000b\u00c7\u0085\u00d8w`\u00fd0u!\u00fdX\u0006T\u001c\u00acSX\u00d0\u0084\u00bc\u0084<+\u000e\u00a86%u\u00ab\u000bo\\JFR\u000ev\u00d1\u00a71v\u00fc\u00f4e\u00ebJg\u00bc\u00d3Z0\u0098\u00d1lO";
        int n2 = "\u00d4\u0088)\u00fa\u00d9\u00a1\u0004\u0085\u0016_\u00bd\u00a4\n\u00b4t@\u0085\u00f9\u00ed\u009eW\fN&t\u00e5\u00fcL;\u00df\u0090\u00e6`\u00cd\u00e4\u00d9\u0089)z \u00fd\u00c2T\u00d2\u0091\u0093kb\u0014\u000b\u00c7\u0085\u00d8w`\u00fd0u!\u00fdX\u0006T\u001c\u00acSX\u00d0\u0084\u00bc\u0084<+\u000e\u00a86%u\u00ab\u000bo\\JFR\u000ev\u00d1\u00a71v\u00fc\u00f4e\u00ebJg\u00bc\u00d3Z0\u0098\u00d1lO".length();
        int n3 = 56;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ListSetting$4.b(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1D59;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/setting/ListSetting$4", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            ListSetting$4.c[n2] = ListSetting$4.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListSetting$4.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 33;
            case 1 -> 27;
            case 2 -> 6;
            case 3 -> 34;
            case 4 -> 62;
            case 5 -> 10;
            case 6 -> 5;
            case 7 -> 38;
            case 8 -> 42;
            case 9 -> 30;
            case 10 -> 60;
            case 11 -> 3;
            case 12 -> 12;
            case 13 -> 46;
            case 14 -> 2;
            case 15 -> 49;
            case 16 -> 43;
            case 17 -> 57;
            case 18 -> 51;
            case 19 -> 37;
            case 20 -> 39;
            case 21 -> 4;
            case 22 -> 40;
            case 23 -> 23;
            case 24 -> 14;
            case 25 -> 18;
            case 26 -> 15;
            case 27 -> 26;
            case 28 -> 53;
            case 29 -> 1;
            case 30 -> 45;
            case 31 -> 54;
            case 32 -> 24;
            case 33 -> 48;
            case 34 -> 11;
            case 35 -> 21;
            case 36 -> 7;
            case 37 -> 16;
            case 38 -> 50;
            case 39 -> 8;
            case 40 -> 13;
            case 41 -> 52;
            case 42 -> 61;
            case 43 -> 63;
            case 44 -> 20;
            case 45 -> 28;
            case 46 -> 25;
            case 47 -> 55;
            case 48 -> 22;
            case 49 -> 47;
            case 50 -> 59;
            case 51 -> 36;
            case 52 -> 0;
            case 53 -> 31;
            case 54 -> 41;
            case 55 -> 9;
            case 56 -> 19;
            case 57 -> 32;
            case 58 -> 17;
            case 59 -> 58;
            case 60 -> 56;
            case 61 -> 29;
            case 62 -> 35;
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
        ListSetting$4.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] = "mTB\t\u0005aqN@U\u001fuaM\u000bD\u0018fg\bVB\u0003`kHB\t;}qRvB\u0003`kHB\u0003C";
        objectArray[1] = "\u0004o\\K\t;\u0004oK\u0017\u00054\u001e$K\t\u0005!\u0019U\u0019PU";
        objectArray[2] = "\t#O(\u0012\n\u00159Mt\b\u001e\u0005:\u0006e\u000f\r\u0003\u007f[c\u0014\u000b\u000f?O(,\u0016\u0015%{c\u0014\u000b\u000f?O";
        objectArray[3] = "CC3\u001fv\u001bHL\"P\u0017\u0015CG&\n";
        objectArray[4] = "[dp=I\u001bPkar4\u0003Clh;";
        objectArray[5] = "\bjp\u0002@}\u0014pr^Zi\u0004s9O^a\u0002vc\u0002[e\u0017t9\u0385";
        objectArray[6] = Boolean.TYPE;
        ListSetting$4.h[6] = "java/lang/Boolean";
        objectArray[7] = "lp\u007f\u0002\n\u0006\u0019Pt\r\u001bIx^\u007f\u0006\u001f\u0013\f";
        objectArray[8] = "\u0016]De\u000f}\nGF9\u0015i\u001aD\r(\u0011a\u001cAWe\u001cx\u0010\u0001V\"SM\u0015JN.\u0013|;NP.";
        objectArray[9] = "ZeVj\u000f\u0004\u0006$\u0006[\u0003m\u001fiV$\u0001\u0015\r(\u000e[\u0016\u0011Yj\u0007#\u0004P\u0001\u0015";
        objectArray[10] = "\u0019k\u0006\u001f*y@t\u0003\u0010MzMh]\u0004 \u0000\u001aw\u000b\u00131:KfDEM<\u001f\u007fYB&xEsYz";
        objectArray[11] = "v0H\u001aM>//M\u0015*(\"*9\u001bG\"\"0\b3K<72\u001d\u000el.*;tEPv&*N\u0014A9pVONI}\"<\u0006FK6O";
        objectArray[12] = "\u0018=E\u0000\u000f\u007fQ5GKb{DvCS\u001e\u0015\u0018=E\u0000\u000f\u007fQ5GKb(I6X\u0000XhQ6\u001e:Y$@6KP\u0010,B}&";
        objectArray[13] = ".fH\u000fcAwyM\u0000\u0004Wz|8\u000b\u007f@si\u00051xBvf\u001bj?\tt:\u0019\u0000v\u0001vqt";
        objectArray[14] = "a\u001e_\u0019g\r0\u0005\u001b\u0012\u000b,Z]\u0012\u001a1\u001c0\u0014\u001a\u0018zqaW@Cf\u001b(_B\b\u000b";
        objectArray[15] = "}Jl\u001fuk!\u000b<.lb%Az\u0016\u0010;\"\u00063Iib=\u0003<";
        Object[] objectArray2 = objectArray;
        objectArray[16] = "u\b(d9~!V67H#HQgirb\"\u0018ok9\u000fs[50%e:S7{H";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListSetting$4.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                ListSetting$4.g[n] = clazz = Class.forName(h[n]);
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
        Field field = ListSetting$4.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListSetting$4.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ListSetting$4.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = ListSetting$4.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListSetting$4.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListSetting$4.a(clazz3, string2, clazz2)) != null) {
                    ListSetting$4.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListSetting$4.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListSetting$4.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListSetting$4.b(280018683593251L, 0L);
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
        Method method = ListSetting$4.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListSetting$4.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ListSetting$4.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListSetting$4.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListSetting$4.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListSetting$4.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListSetting$4.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListSetting$4.b(280018683593251L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListSetting$4.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListSetting$4.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListSetting$4.b(280018683593251L, 0L);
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
            if (c == '\u00cf' || c == '\u00e4' || c == '\u00fd' || c == 'z') {
                field = ListSetting$4.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cf' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListSetting$4.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListSetting$4.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting$4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListSetting$4.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(ListSetting$4.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

