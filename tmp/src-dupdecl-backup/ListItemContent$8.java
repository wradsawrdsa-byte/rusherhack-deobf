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
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.ui.window.content.ListItemContent;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.ListView$Column;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ResizeableWindowImpl7;
import org.rusherhack.local.LocalAccess;

public final class ListItemContent$8
extends ListItemContent {
    private final PlayerRelation field313;
    private static final long c = RusherhackImpl47.a(-786344696473882704L, 5010293637952779146L, MethodHandles.lookup().lookupClass()).a(218437919355024L);
    private static final String[] d;
    private static final String[] e;
    private static final Map f;
    private static final Object[] j;
    private static final String[] k;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public ListItemContent$8(ResizeableWindowImpl7 c_E7E43C, PlayerRelation playerRelation, ListView windowContent) {
        super(c_E7E43C, (ListView<?>)windowContent);
        long l = c ^ 0x4AD57568409CL;
        ListItemContent$8 c_EEE3A1 = windowContent2;
        WindowContent windowContent2 = windowContent;
        WindowContent windowContent3 = windowContent = c_EEE3A1;
        ((ListItemContent$8)windowContent3).field313 = playerRelation;
        long unused0 = 0x56366E783816C128L ^ l;
        windowContent3.contextMenu.add(new ContextAction(RusherhackImpl15.string74("qxYxAx"), () -> {
            long l = c ^ 0x4C1864845EB0L;
            RusherhackImpl49.field381.invoke111().removeFriend(this.field313.username());
        }));
    }

    @Override
    public String getAsString(ListView$Column object) {
        String string;
        block5: {
            long l;
            block6: {
                l = c ^ 0x64E3107D39E4L;
                boolean bl = ResizeableWindowImpl3.field359();
                ListItemContent$8 c_EEE3A1 = object2;
                Object object2 = object;
                object = c_EEE3A1;
                try {
                    try {
                        string = ((ListView$Column)object2).getName();
                        if (!bl) break block5;
                        long unused0 = 0x705FBCAAE9033193L ^ l;
                        if (string.equalsIgnoreCase("0y x+k(o")) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ListItemContent$8.b(class_1512);
                    }
                    return ((ListItemContent$8)object).field313.username();
                }
                catch (class_151 class_1513) {
                    throw ListItemContent$8.b(class_1513);
                }
            }
            long unused1 = 0x43ADA2E59642B215L ^ l;
            string = RusherhackImpl15.string74("[hYq");
        }
        return string;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        j = new Object[28];
        k = new String[28];
        ListItemContent$8.c();
        f = new HashMap(13);
        long l = c ^ 0x3EACC474ED8L;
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
        String[] stringArray = new String[3];
        int n = 0;
        String string = "\u008b\u00fc\u00f8\u0016 fn\u0002\u0003\u00fc}\u00ab\u00c39\u00c3\u00d9\u0018\u00caM)iN\u00b7\u00e9\"\u0095\u0018ISor\u00cf\u0088\u00b0\u00d6\u00f8\u00a4\u00d1a\u00d3'\u0010\u00a6\u0088CNE\u00c8[\u00ccb\t\u00a6\u00ea\u00f4!)o";
        int n2 = "\u008b\u00fc\u00f8\u0016 fn\u0002\u0003\u00fc}\u00ab\u00c39\u00c3\u00d9\u0018\u00caM)iN\u00b7\u00e9\"\u0095\u0018ISor\u00cf\u0088\u00b0\u00d6\u00f8\u00a4\u00d1a\u00d3'\u0010\u00a6\u0088CNE\u00c8[\u00ccb\t\u00a6\u00ea\u00f4!)o".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ListItemContent$8.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                d = stringArray;
                e = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static class_151 b(class_151 class_1512) {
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x205E;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$8", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes("ISO-8859-1");
            ListItemContent$8.e[n2] = ListItemContent$8.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListItemContent$8.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int i(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (k[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 40;
            case 1 -> 18;
            case 2 -> 31;
            case 3 -> 55;
            case 4 -> 37;
            case 5 -> 15;
            case 6 -> 54;
            case 7 -> 4;
            case 8 -> 30;
            case 9 -> 17;
            case 10 -> 32;
            case 11 -> 63;
            case 12 -> 8;
            case 13 -> 25;
            case 14 -> 14;
            case 15 -> 35;
            case 16 -> 57;
            case 17 -> 45;
            case 18 -> 23;
            case 19 -> 42;
            case 20 -> 49;
            case 21 -> 52;
            case 22 -> 39;
            case 23 -> 46;
            case 24 -> 33;
            case 25 -> 27;
            case 26 -> 19;
            case 27 -> 43;
            case 28 -> 59;
            case 29 -> 11;
            case 30 -> 41;
            case 31 -> 13;
            case 32 -> 38;
            case 33 -> 10;
            case 34 -> 3;
            case 35 -> 5;
            case 36 -> 50;
            case 37 -> 34;
            case 38 -> 7;
            case 39 -> 29;
            case 40 -> 9;
            case 41 -> 44;
            case 42 -> 6;
            case 43 -> 61;
            case 44 -> 62;
            case 45 -> 56;
            case 46 -> 28;
            case 47 -> 36;
            case 48 -> 24;
            case 49 -> 53;
            case 50 -> 51;
            case 51 -> 0;
            case 52 -> 47;
            case 53 -> 16;
            case 54 -> 12;
            case 55 -> 22;
            case 56 -> 48;
            case 57 -> 58;
            case 58 -> 60;
            case 59 -> 1;
            case 60 -> 2;
            case 61 -> 20;
            case 62 -> 26;
            default -> 21;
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
        ListItemContent$8.k[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = j;
        j[0] = "GE-\u001dx\f[_/Ab\u0018K\\dPf\u0010MY>\u001dk\tA\u0019?Gc\u0015[\u0019%Q`\u001cKC9\u001dZ\u0015IN/AX\u001cDV>Ze\u0017";
        objectArray[1] = "\u0013vhQ>K\u0018yy\u001eCS\u000b~pW";
        objectArray[2] = "v3}2\u001eTj)\u007fn\u0004@z*4\u007f\u0000H|/n2\rQpohy\u0002E|34N\tO}$h_\u0003Om$bh";
        objectArray[3] = Boolean.TYPE;
        ListItemContent$8.k[3] = "java/lang/Boolean";
        objectArray[4] = "aRqC0W}Hs\u001f*CmK8\u000e.KkNbC+O~L8\u03be";
        objectArray[5] = "W)\u0002\u0007mcK3\u0000[ww[0KJs\u007f]5\u0011\u0007v{H7K\u04d4";
        objectArray[6] = "CD\n\u001d(SCD\u001dA$\\Y\u000f\u001d_$I^~O\u0006t";
        objectArray[7] = "A\u000e\n=W)]\u0014\baM=M\u0017CpI5K\u0012\u0019=\u03e1";
        objectArray[8] = "}8\u001f8\u0010Ia\"\u001dd\n]q!Vu\u000eUw$\f8\u0003L{d\r\u007fLK{$\u001cy\u0015\u0012d#\u001daLp{9\f@\u000bYen;y\u000eI\u007f$";
        objectArray[9] = "a6#\f\t\u001e},!P\u0013\nm/jA\u0017\u0002k*0\f\u0012\u0006~(j\u019e";
        objectArray[10] = Void.TYPE;
        ListItemContent$8.k[10] = "java/lang/Void";
        objectArray[11] = "=\u001d7$ r!\u00075x:f1\u0004~i>n7\u0001$$\u040d";
        objectArray[12] = "6s3Ic;({)\u0006\u0001'/f";
        objectArray[13] = "rb\u001a:C!ym\u000bu\"/rf\u000f/";
        objectArray[14] = "\u001f\u000b\f$(\u001a\u0003\u0011\u000ex2\u000e\u0013\u0012Ei6\u0006\u0015\u0017\u001f$;\u001f\u0019W\u001ect\u0018\u0019\u0017\u000fe-A\u0013\u0016\u0005~?\u0001\u0004W<c4\u000b\u001f\u000e(e4\u001b\u0015\u0017\u001f";
        objectArray[15] = "Rl!8\u007fJW29\u0001~^Zv!hfH75~xa^Ls(x|%";
        objectArray[16] = "\u001dx*M\u0014iM(;Xy4$ cL\u001bc_f5L\u0006\u0018\u001d #W\u0002c[v#Jy";
        objectArray[17] = "\u0001\u0001(\u001dc\u001fH\u001co\u001c]\u000f]\u000eWN4\u000b\r\u00049\u0013<\u0002Nbm\u0010?\u0003J\\8\u001fg\u00041";
        objectArray[18] = "\u0002t<]f3D\"<@\u001d%B0,[f\tT+\"Ep\u0003R6(?$qB/>Db'B2E\u0005r*^6{P}rYM";
        objectArray[19] = "\\!W]s\b\u00007_QI\u03cefkQC,\u001eX>^\u001b+e";
        objectArray[20] = "5\u0019Y\u0014\b8`\u0017\n\u0014ixf\u0018\\\r\u0004Lq\u001cV\u0015\u0005\u00022DB\u0011\u0012yt\u0012B\fi=k\u001aY\b\u0003pq@Cs";
        objectArray[21] = "WsN4\u0001H\u0015j\u0019`s\u02b0ld\u00147JS\u0003aJ/";
        objectArray[22] = "2\u001fi$/Np\u0006>p]C\tQ4z/Cx\u000fn&b)5\nh37XkP4~]";
        objectArray[23] = "\u001fNl'iED\u0012)6\u0017\u04fb \u001707pD\u001aB>dp%";
        objectArray[24] = "]<\u0019=\r\r\u0006`\\,s\u03a5bdFw\u0001\u0013\u0002?\u001a2\u0010";
        objectArray[25] = "DQE^YJ\u0000T\u0015[b\u02ddySAA\u0000J\u0002\u0015\u0017A\u001d1@S\u0001Z\u0019J\u0006\u0005\u0001Gb";
        objectArray[26] = "\u001e\u0005j\rb#\u0005Bh\u0010_,\u0010]i\u001e/;2Vs\u000e_w\u0014DwM&>\t\u0003v";
        Object[] objectArray2 = objectArray;
        objectArray[27] = "\f-\u0013j\u0011\u0004^q@ya\u0000\\7d~\u0004\u00021r\u001bn\u0003\u0014J4Mn\u001eo";
    }

    private static Class j(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListItemContent$8.i(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                ListItemContent$8.j[n] = clazz = Class.forName(k[n]);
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
        Field field = ListItemContent$8.e(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListItemContent$8.f(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field k(long l, long l2) {
        int n = ListItemContent$8.i(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = k[n];
            int n2 = string.indexOf(8);
            Class clazz = ListItemContent$8.j(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListItemContent$8.j(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListItemContent$8.e(clazz3, string2, clazz2)) != null) {
                    ListItemContent$8.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListItemContent$8.f(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListItemContent$8.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListItemContent$8.j(943357931063924L, 0L);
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
        Method method = ListItemContent$8.e(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListItemContent$8.f(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method l(long l, long l2) {
        int n = ListItemContent$8.i(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = k[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListItemContent$8.j(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListItemContent$8.j(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListItemContent$8.e(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListItemContent$8.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListItemContent$8.j(943357931063924L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListItemContent$8.f(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListItemContent$8.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListItemContent$8.j(943357931063924L, 0L);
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
            if (c == 'J' || c == '\u00db' || c == '\u00e2' || c == 't') {
                field = ListItemContent$8.k(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00db' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListItemContent$8.l(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'b' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListItemContent$8.c(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListItemContent$8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListItemContent$8.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListItemContent$8.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

