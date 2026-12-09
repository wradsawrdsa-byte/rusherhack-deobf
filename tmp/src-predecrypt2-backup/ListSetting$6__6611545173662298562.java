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
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class ListSetting$6
extends AbstractCommand {
    public final /* synthetic */ ListSetting this$0;
    private static final long a = RusherhackImpl47.a(8906889634570332066L, -1165533924330719896L, MethodHandles.lookup().lookupClass()).a(63668676976839L);
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    @CommandExecutor
    private String field25() {
        long l = a ^ 0x78B5754B9405L;
        this.this$0.getList().clear();
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[2 & 5] = this.this$0.getDisplayString();
        return ListSetting$6.a("\u00d5", Scrollbar.$(b), (Object)objectArray, (long)1004294523918832245L, (long)l);
    }

    public ListSetting$6(ListSetting listSetting, AbstractCommand abstractCommand, String string, String object) {
        ListSetting$6 listSetting$6 = object2;
        Object object2 = object;
        object = listSetting$6;
        ((ListSetting$6)object).this$0 = listSetting;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[14];
        d = new String[14];
        ListSetting$6.a();
        long l = a ^ 0x6EA4C9369E57L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00e4%\u0017b\u00c2A\u00beN\u00b8$\u0011\u00c4\u001c\u00bcP\u00d7".getBytes("ISO-8859-1"));
                b = ListSetting$6.b(byArray3).intern();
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

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 37;
            case 2 -> 36;
            case 3 -> 23;
            case 4 -> 39;
            case 5 -> 59;
            case 6 -> 5;
            case 7 -> 22;
            case 8 -> 61;
            case 9 -> 12;
            case 10 -> 32;
            case 11 -> 63;
            case 12 -> 62;
            case 13 -> 57;
            case 14 -> 42;
            case 15 -> 55;
            case 16 -> 17;
            case 17 -> 40;
            case 18 -> 13;
            case 19 -> 41;
            case 20 -> 26;
            case 21 -> 53;
            case 22 -> 3;
            case 23 -> 46;
            case 24 -> 58;
            case 25 -> 16;
            case 26 -> 8;
            case 27 -> 44;
            case 28 -> 52;
            case 29 -> 10;
            case 30 -> 15;
            case 31 -> 28;
            case 32 -> 31;
            case 33 -> 0;
            case 34 -> 43;
            case 35 -> 47;
            case 36 -> 9;
            case 37 -> 2;
            case 38 -> 60;
            case 39 -> 33;
            case 40 -> 27;
            case 41 -> 34;
            case 42 -> 45;
            case 43 -> 54;
            case 44 -> 14;
            case 45 -> 1;
            case 46 -> 38;
            case 47 -> 21;
            case 48 -> 49;
            case 49 -> 56;
            case 50 -> 18;
            case 51 -> 50;
            case 52 -> 29;
            case 53 -> 25;
            case 54 -> 19;
            case 55 -> 30;
            case 56 -> 35;
            case 57 -> 20;
            case 58 -> 4;
            case 59 -> 6;
            case 60 -> 48;
            case 61 -> 7;
            case 62 -> 11;
            default -> 51;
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
        ListSetting$6.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "|J|SKpbBf\u001c&jzGoQ\u0011lyE";
        objectArray[1] = Void.TYPE;
        ListSetting$6.d[1] = "java/lang/Void";
        objectArray[2] = "Kz`\u0015f\u001fW`bI|\u000bGc)X{\u0018A&t^`\u001eMf`\u0015X\u0003W|T^`\u001eMf`\u001f\"";
        objectArray[3] = "HRm\u0002B_THo^XKDK$O_XB\u000eyID^NNm\u0002|CTTYID^NNm";
        objectArray[4] = "&\u0001}1\"E-\u000el~_]>\te7";
        objectArray[5] = "l\u0000mR\u0002\u007f\u0019 f]\u00130x.mV\u0017j\f";
        objectArray[6] = "t\fL:I8h\u0016NfS,x\u0015\u0005wW$~\u0010_:Z=rP^`R!hPDvQ(x\nX:h.i\u0011GxY,i";
        objectArray[7] = "_B.\u000f\ttTM?@hz_F;\u001a";
        objectArray[8] = "\u001573};\u0013Hv 8V\u0003L+'/n\u007f\u0016,:\u007f8\u0019W'?:";
        objectArray[9] = "eW+J'g$\\.\u000fIn2M\tW2}_V'Gr:.Uv\u000eI";
        objectArray[10] = "l^\f:&\no\u000fE\u0001v\u001ff]\u0007\u0001g\u0007:OG{z\u0015v4";
        objectArray[11] = ")J;r\u007fU{Cdx\u0004\u0003u^gwxm)J;r\u007fU{Cdx\u0004Q/\u0018mw=\u000bsYs\u001e?\u0003+Hy&m\ntB\u0002";
        objectArray[12] = "\u001d\u0002\u0015\u0014\u0011\"\\\t\u0010Q\u007f+J\u0018?\t\u0004<C\r\u00023\u0003>F\u0002\u001chD*\u001e\b\bP\u0016#A\u0002s";
        Object[] objectArray2 = objectArray;
        objectArray[13] = "BSR]\u0001\u0005\u001fQ\u0007FpI~\r\u0000\u001e\u001c\u001eF_\tA\u0016eEXWK\u000b]\u0017Q\bAp";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListSetting$6.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                ListSetting$6.c[n] = clazz = Class.forName(d[n]);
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
        Field field = ListSetting$6.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListSetting$6.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ListSetting$6.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = ListSetting$6.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListSetting$6.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListSetting$6.a(clazz3, string2, clazz2)) != null) {
                    ListSetting$6.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListSetting$6.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListSetting$6.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListSetting$6.b(496108470529097L, 0L);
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
        Method method = ListSetting$6.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListSetting$6.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ListSetting$6.a(l, l2);
        Object object = c[n];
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
                clazz3 = ListSetting$6.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListSetting$6.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListSetting$6.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListSetting$6.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListSetting$6.b(496108470529097L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListSetting$6.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListSetting$6.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListSetting$6.b(496108470529097L, 0L);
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
            if (c == '\u00db' || c == '\u00cf' || c == 'O' || c == '\u00f8') {
                field = ListSetting$6.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00db' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'O' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListSetting$6.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListSetting$6.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting$6" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListSetting$6.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

