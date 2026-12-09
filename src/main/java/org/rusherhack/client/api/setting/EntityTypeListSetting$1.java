/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.setting;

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
import net.minecraft.class_1299;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class EntityTypeListSetting$1
extends AbstractCommand {
    public final /* synthetic */ EntityTypeListSetting this$0;
    private static final long a = RusherhackImpl47.a(6444599280215155361L, -661582166042485847L, MethodHandles.lookup().lookupClass()).a(253769847228785L);
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    public EntityTypeListSetting$1(EntityTypeListSetting entityTypeListSetting, AbstractCommand abstractCommand, String string, String object) {
        EntityTypeListSetting$1 entityTypeListSetting$1 = object2;
        Object object2 = object;
        object = entityTypeListSetting$1;
        ((EntityTypeListSetting$1)object).this$0 = entityTypeListSetting;
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"entity type"})
    public String add(class_1299<?> object) {
        long l = a ^ 0xD950777E555L;
        EntityTypeListSetting$1 entityTypeListSetting$1 = object2;
        Object object2 = object;
        object = entityTypeListSetting$1;
        ((EntityTypeListSetting$1)object).this$0.add(object2);
        object2 = ((EntityTypeListSetting$1)object).this$0.getElementDisplayName((class_1299)object2);
        Object[] objectArray = new Object[2];
        objectArray[3 ^ 3] = object2;
        objectArray[5 >> 2] = ((EntityTypeListSetting$1)object).this$0.getDisplayString();
        return EntityTypeListSetting$1.a("\u00c1", Timer.$(b), (Object)objectArray, (long)1881582697681941858L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[15];
        d = new String[15];
        EntityTypeListSetting$1.a();
        long l = a ^ 0x6BAF7963B707L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("2z\u00ec\u00cdo\u0084\u00c2\u009b&\u00c8\u0086\u00b5\u00ffK\u009f\u00a8m\u00c4\u00d2N-\u0090\u00d5\u00ffL\u00dd\u00b7x\u009cQ\t!\u00da\u00fa\u00d9\u009d\u00f5\u00c0\u00f6\u0010".getBytes("ISO-8859-1"));
                b = EntityTypeListSetting$1.b(byArray3).intern();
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
            case 0 -> 47;
            case 1 -> 45;
            case 2 -> 43;
            case 3 -> 51;
            case 4 -> 40;
            case 5 -> 15;
            case 6 -> 4;
            case 7 -> 55;
            case 8 -> 58;
            case 9 -> 3;
            case 10 -> 1;
            case 11 -> 10;
            case 12 -> 9;
            case 13 -> 25;
            case 14 -> 57;
            case 15 -> 44;
            case 16 -> 36;
            case 17 -> 18;
            case 18 -> 60;
            case 19 -> 30;
            case 20 -> 59;
            case 21 -> 34;
            case 22 -> 35;
            case 23 -> 32;
            case 24 -> 49;
            case 25 -> 11;
            case 26 -> 26;
            case 27 -> 38;
            case 28 -> 61;
            case 29 -> 37;
            case 30 -> 12;
            case 31 -> 24;
            case 32 -> 41;
            case 33 -> 54;
            case 34 -> 46;
            case 35 -> 16;
            case 36 -> 21;
            case 37 -> 56;
            case 38 -> 19;
            case 39 -> 8;
            case 40 -> 48;
            case 41 -> 31;
            case 42 -> 23;
            case 43 -> 17;
            case 44 -> 6;
            case 45 -> 13;
            case 46 -> 5;
            case 47 -> 62;
            case 48 -> 28;
            case 49 -> 33;
            case 50 -> 22;
            case 51 -> 52;
            case 52 -> 7;
            case 53 -> 42;
            case 54 -> 2;
            case 55 -> 0;
            case 56 -> 20;
            case 57 -> 63;
            case 58 -> 14;
            case 59 -> 29;
            case 60 -> 27;
            case 61 -> 50;
            case 62 -> 53;
            default -> 39;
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
        EntityTypeListSetting$1.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "?E\u0016\u000e\u0004<#_\u0014R\u001e(3\\_C\u001a 5Y\u0005\u000e\u001799\u0019\u0002E\u0002=9Y\u0016\u000e3'$^\u0005Y\"0 R=I\u0005=\u0003R\u0005T\u001f'7\u0013@";
        objectArray[1] = "y\u00156akze\u000f4=qnu\f\u007f,ufs\t%ax\u007f\u007fI\"*m{\u007f\t6a\\ab\u000e%6Mvf\u0002\u001d&j{E\u0002%;paq";
        objectArray[2] = "Ic*.ugBl;a\b\u007fQk2(";
        objectArray[3] = "D\u001f27\tv1?98\u00189P123\u001cc$";
        objectArray[4] = "\u0019\u001b\u000b[f\u0016\u0005\u0001\t\u0007|\u0002\u0015\u0002B\u0016{\u0011\u0013G\u001f\u0010`\u0017\u001f\u0007\u000b[X\n\u0005\u001d?\u0010`\u0017\u001f\u0007\u000b";
        objectArray[5] = "a2_U\u0010\ta2H\t\u001c\u0006{yH\u0017\u001c\u0013|\b\u001aIDY";
        objectArray[6] = "b@)\u000ec>iO8A\u00020bD<\u001b";
        objectArray[7] = Boolean.TYPE;
        EntityTypeListSetting$1.d[7] = "java/lang/Boolean";
        objectArray[8] = "\u0017C<\u001ei\u000b\u000bY>Bs\u001f\u001bZuSt\f\u001d\u001f.Dr\u0012\u000b\u001f\u000fYv\u001b\n";
        objectArray[9] = "\u0010J a^\b\u0017\u001cv\\\u001a\r\u001b\tfdf\u0010KO1m_\n\u0019\u000e";
        objectArray[10] = "\u0014\u0019\u0006\u0012o\u0016V\u0001D\u001fQ\u0011J\u0012\u001a\u001d-\u007f\u0014\u0019\u0006\u0012o\u0016V\u0001D\u001fQEN\u0010\u000e\u0012<F\u001cR\u0004th\u000eT\u000eA\u001d*\u0016\u0016\u0003\u007f";
        objectArray[11] = "N\u0017\u00021\u007f,D\u001f\u0010;@$\u0019\u001a\"4;3\u0010\u000f\u001f\u000e<1\u0015\u0000\u0001Uy:\r\u0000P<;\"O\rn";
        objectArray[12] = "\u000bm\tp1c\u0011?H\u000bo7\n\u0011Pfe7\u0010 xj{\"\u00125EMi?\u001b\\\u000fm}'\tcN6d<veErfd\u001f']0kZ";
        objectArray[13] = "eb|)\u0016`ojn#)n3\u007f\u0010q@b +rqV96\u0013-&M;!|p.L9_";
        Object[] objectArray2 = objectArray;
        objectArray[14] = "tUn\u0017|sz\u00149\u0003\u0002-JV.\u0010d?#\u00146Ri\u0001s\u001e&\u000f<h1\u0006d\u0002\u0002";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EntityTypeListSetting$1.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                EntityTypeListSetting$1.c[n] = clazz = Class.forName(d[n]);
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
        Field field = EntityTypeListSetting$1.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EntityTypeListSetting$1.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = EntityTypeListSetting$1.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityTypeListSetting$1.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityTypeListSetting$1.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityTypeListSetting$1.a(clazz3, string2, clazz2)) != null) {
                    EntityTypeListSetting$1.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityTypeListSetting$1.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityTypeListSetting$1.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityTypeListSetting$1.b(436244626534114L, 0L);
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
        Method method = EntityTypeListSetting$1.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EntityTypeListSetting$1.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = EntityTypeListSetting$1.a(l, l2);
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
                clazz3 = EntityTypeListSetting$1.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityTypeListSetting$1.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityTypeListSetting$1.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityTypeListSetting$1.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityTypeListSetting$1.b(436244626534114L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityTypeListSetting$1.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityTypeListSetting$1.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityTypeListSetting$1.b(436244626534114L, 0L);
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
            if (c == 'M' || c == 'J' || c == 'N' || c == '\u00e1') {
                field = EntityTypeListSetting$1.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'M' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'J' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'N' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EntityTypeListSetting$1.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = EntityTypeListSetting$1.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/setting/EntityTypeListSetting$1" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EntityTypeListSetting$1.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

