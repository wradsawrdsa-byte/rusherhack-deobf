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
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.ListSetting;
import org.rusherhack.local.LocalAccess;

public final class ListSetting$5
extends AbstractCommand {
    public final /* synthetic */ ListSetting this$0;
    private static final long a = RusherhackImpl47.a(4521953120929896286L, 2031086996750806913L, MethodHandles.lookup().lookupClass()).a(101312684669852L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] g;
    private static final String[] h;

    @CommandExecutor
    private String field258() {
        long l = a ^ 0x7FF7E86F18CBL;
        ListSetting$5 listSetting$5 = iterator;
        long unused0 = 0x26F159B4E949B0BEL ^ l;
        StringJoiner stringJoiner = new StringJoiner("i4");
        Iterator iterator = new ArrayList(listSetting$5.this$0.getList());
        ((ArrayList)((Object)iterator)).sort(Comparator.comparing(listSetting$5.this$0::getElementDisplayName));
        long unused1 = 0x5D6E3BF06DC4CA0EL ^ l;
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = listSetting$5.this$0.getDisplayString();
        objectArray[3 >> 1] = ((ArrayList)((Object)iterator)).size();
        StringBuilder stringBuilder = new StringBuilder((String)((Object)ListSetting$5.b("J", "%s {%s}: ", (Object)objectArray, (long)8998656802762011365L, (long)l)));
        Iterator iterator2 = iterator = ((ArrayList)((Object)iterator)).iterator();
        while (true) {
            if (!iterator2.hasNext()) break;
            Iterator iterator3 = iterator;
            iterator2 = iterator3;
            Object e = iterator3.next();
            stringJoiner.add(listSetting$5.this$0.getElementDisplayName(e));
        }
        return stringBuilder.append(stringJoiner).toString();
    }

    public ListSetting$5(ListSetting listSetting, AbstractCommand abstractCommand, String string, String object) {
        ListSetting$5 listSetting$5 = object2;
        Object object2 = object;
        object = listSetting$5;
        ((ListSetting$5)object).this$0 = listSetting;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        g = new Object[36];
        h = new String[36];
        ListSetting$5.a();
        d = new HashMap(13);
        long l = a ^ 0x7340A2027755L;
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
        String string = "\u00036G\u000f\\ \u0080\u0013\u00b9\u001f\u000fpj\u0013\u00cf\u00ce\u0018\u0095\u00b3X\r\u00e6WL@\u0097\u00be{\u00e66\u008d\u008e{\u001b\u00fe\u0012\u0096\u000e3\u00dey";
        int n2 = "\u00036G\u000f\\ \u0080\u0013\u00b9\u001f\u000fpj\u0013\u00cf\u00ce\u0018\u0095\u00b3X\r\u00e6WL@\u0097\u00be{\u00e66\u008d\u008e{\u001b\u00fe\u0012\u0096\u000e3\u00dey".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ListSetting$5.b(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
                break;
            }
            n3 = string.charAt(n4);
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x75B0;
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
                throw new RuntimeException("org/rusherhack/core/setting/ListSetting$5", exception);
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
            ListSetting$5.c[n2] = ListSetting$5.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListSetting$5.a(n, l);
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
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting$5" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 39;
            case 1 -> 17;
            case 2 -> 28;
            case 3 -> 6;
            case 4 -> 32;
            case 5 -> 3;
            case 6 -> 26;
            case 7 -> 49;
            case 8 -> 2;
            case 9 -> 18;
            case 10 -> 7;
            case 11 -> 27;
            case 12 -> 62;
            case 13 -> 4;
            case 14 -> 46;
            case 15 -> 47;
            case 16 -> 53;
            case 17 -> 48;
            case 18 -> 59;
            case 19 -> 41;
            case 20 -> 9;
            case 21 -> 25;
            case 22 -> 36;
            case 23 -> 54;
            case 24 -> 44;
            case 25 -> 29;
            case 26 -> 10;
            case 27 -> 42;
            case 28 -> 55;
            case 29 -> 22;
            case 30 -> 16;
            case 31 -> 5;
            case 32 -> 34;
            case 33 -> 31;
            case 34 -> 0;
            case 35 -> 20;
            case 36 -> 12;
            case 37 -> 33;
            case 38 -> 52;
            case 39 -> 8;
            case 40 -> 21;
            case 41 -> 45;
            case 42 -> 23;
            case 43 -> 13;
            case 44 -> 35;
            case 45 -> 50;
            case 46 -> 24;
            case 47 -> 15;
            case 48 -> 37;
            case 49 -> 51;
            case 50 -> 56;
            case 51 -> 19;
            case 52 -> 57;
            case 53 -> 1;
            case 54 -> 40;
            case 55 -> 38;
            case 56 -> 14;
            case 57 -> 43;
            case 58 -> 58;
            case 59 -> 61;
            case 60 -> 63;
            case 61 -> 60;
            case 62 -> 11;
            default -> 30;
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
        ListSetting$5.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] = "\r{\bQ:c\u0013s\u0012\u001eUd\u0015{\u0007|}e\u0013";
        objectArray[1] = "|e2V9/bm(\u0019^.sv%Cx(";
        objectArray[2] = "\u001a\bJ67M\u0006\u0012Hj-Y\u0016\u0011\u0003{)Q\u0010\u0014Y6$H\u001cT_}+\\\u0010\b\u0003J V\u0011\u001f_[*V\u0001\u001fUl";
        objectArray[3] = "\u0019\u0014\u007fHRf\u0012\u001bn\u0007/~\u0001\u001cgN";
        objectArray[4] = "\u00190r*U\u000f\u0012?ce2\r\u00074c.\t";
        objectArray[5] = Integer.TYPE;
        ListSetting$5.h[5] = "java/lang/Integer";
        objectArray[6] = "hiqxiRcf`7\u0014Jpai~\u0005Kkdc|5";
        objectArray[7] = "\u0001x\u000e}8b\u001db\f!\"v\raG0%e\u000b$\u001a6>c\u0007d\u000e}\u0006~\u001d~:6>c\u0007d\u000e";
        objectArray[8] = "9\u007f1sP\u001e2p <1\u00109{$f";
        objectArray[9] = "./8 tf25:|nr\"6qmia$s,krg(38 Jz2)\fkrg(38*3";
        objectArray[10] = "Kxg^3YUp}\u0011^CMut\\iENw";
        objectArray[11] = Boolean.TYPE;
        ListSetting$5.h[11] = "java/lang/Boolean";
        objectArray[12] = "%T)8c^Pt\"7r\u00111z)<vKE";
        objectArray[13] = "\u001c.zc*s\u0002&`,Gi\u001b?mper\u0019=";
        objectArray[14] = "_\u001e}\u001f\u001bIA\u0016gPSI[\u001c\u007f\u0017ZR\u001b9~\u0010VH\\\u0010e";
        objectArray[15] = "b)\u0003`[z|!\u0019/&{z!\u001bf?`a&\u0010s";
        objectArray[16] = "B=6!SgI2'n>cI.\u0013%\f~M2#%";
        objectArray[17] = Void.TYPE;
        ListSetting$5.h[17] = "java/lang/Void";
        objectArray[18] = "[\u0017\u0001M\\vG\r\u0003\u0011FbW\u000eH\u0000BjQ\u000b\u0012MOs]K\u0013\n\u0000FX\u0000\u000b\u0006@wv\u0004\u0015\u0006";
        objectArray[19] = "0}=\b`xs(ox1|l<j\u00047z\u0001\u007f?\b9?gz|\u001b3\u0000";
        objectArray[20] = "\u001d:\u0010\"} Z<\u0014aCc$~A|'&\u0019/Io}O\u001e/Ky*rO'X#C";
        objectArray[21] = "AT\u0014%AL\u001d\u0001@>,\u0003\u0013ZS7k\u0013z\u0005_>\u0013\u0003\u0019@_k\u0016}AT\u0014%AL\u001d\u0001@>,";
        objectArray[22] = ".w\u001c8>yc)R;\u0005~uOQ;dd}\u0014\u0017*df{)F\"w<\u0012";
        objectArray[23] = "WKnQX\u001eT\u0017<\u0001!\u0013\u0007\u000b\u0013^L\u0019\u0007\u0011\"v@\u0007\u0012\u00137Kg\u0015\u000f\u001a^\u0007Y\u0016\u0003\u001e0T\u001c\u0002\u0001wdQ@\u0018\u0003J5YSBj";
        objectArray[24] = ";z_*D:nxT*<;e~Md\u0004G8#\u0006#E%;\u007fTs";
        objectArray[25] = "LdC\u0006s\rI'P\fL\r\u0018(Ooq\u0013\u001f1Z\u0001\"V\u000b33";
        objectArray[26] = "m1EGo\t.d\u00177$\u0010.g{\f.\u0015ct\u0018I.@f\n";
        objectArray[27] = "\u0004@a$\u0005)\u0007\u001c3t|$T\u0000\u0015.\u000779C:!M B\u0016#(MK";
        objectArray[28] = "7+3OuIzu}LN[s0oP\"260h_'\\eu|]N\u000ehy{\r5C67x6";
        objectArray[29] = "C,\u00144>jFo\u0007>\u0001l\u0013k\"0qpz Z1=p\u0005{^ee\f";
        objectArray[30] = "Y\u000bGs\u001bT\b\u0003T)r\u0007\u0004\u001aC~\u000eiY\u000bGs\u001bT\b\u0003T)rY\u0003\u0010Fn\u0011S\u0001\u000eD\u0017H\u0002\u0002\u0004O*\u0019\n\u0011^&";
        objectArray[31] = "'oZ}kJ\u007f\"\bq\u0014\u0018q7Hfn\u0012p=0>kCs2Qk(\u0015}R\u00012~\u0001ikY\u007f,\r\u0016";
        objectArray[32] = "SY\\xmcP\u0005\u000e(\u0014n\u0003\u0019 roy\n\f\u001dHh{\u000f\u0003\u0003\u0013.j\u000f\u0001\u0005.\u007fb\u001c[l";
        objectArray[33] = "-\u0016tq\u001cmt\u001cvr{4(\u001fNwF1|\u0002 xD8's'xA1#C~rC2D";
        objectArray[34] = "\u000b 9m\u001dKHuk\u001dVT@g\u0007,\u0010YHd>t]\u000bD\u001blqAHP'lcKT:";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "4y}\u000bMHczg\u0007 \u0018_ o\u0014D]bqg\u0007\u001e4eqe\u0011I\t4yvK ";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListSetting$5.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                ListSetting$5.g[n] = clazz = Class.forName(h[n]);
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
        Field field = ListSetting$5.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListSetting$5.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = ListSetting$5.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = ListSetting$5.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListSetting$5.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListSetting$5.a(clazz3, string2, clazz2)) != null) {
                    ListSetting$5.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListSetting$5.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListSetting$5.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListSetting$5.b(579211935220344L, 0L);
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
        Method method = ListSetting$5.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListSetting$5.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = ListSetting$5.a(l, l2);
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
                clazz3 = ListSetting$5.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListSetting$5.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListSetting$5.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListSetting$5.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListSetting$5.b(579211935220344L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListSetting$5.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListSetting$5.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListSetting$5.b(579211935220344L, 0L);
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
            if (c == '\u00e0' || c == '\u00a3' || c == '\u00e4' || c == '\u00df') {
                field = ListSetting$5.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00e0' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a3' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e4' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListSetting$5.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListSetting$5.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/setting/ListSetting$5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListSetting$5.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListSetting$5.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
}

