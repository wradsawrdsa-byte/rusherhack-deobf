/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2583;
import net.minecraft.class_5224;
import net.minecraft.class_5251;
import org.rusherhack.client.Rusherhack$45;
import org.rusherhack.client.AutoCloseableImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl20
implements class_5224 {
    public final List<Rusherhack$45> field116;
    private final int field262;
    private StringBuilder field500;
    private class_5251 field433;
    private final StringBuilder field573;
    private static final long a = RusherhackImpl47.a(1924440447461220678L, 3813504067882539897L, MethodHandles.lookup().lookupClass()).a(25737611226630L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public RusherhackImpl20(int n) {
        long l = a ^ 0x3AEA7ADB099AL;
        int n2 = n;
        RusherhackImpl20 c_5CF5D0 = this;
        int[] nArray = AutoCloseableImpl.invoke39();
        RusherhackImpl20 c_5CF5D02 = c_5CF5D0;
        RusherhackImpl20 c_5CF5D03 = c_5CF5D0;
        c_5CF5D0.field116 = new ArrayList<Rusherhack$45>();
        c_5CF5D0.field433 = null;
        RusherhackImpl20 c_5CF5D04 = c_5CF5D0;
        c_5CF5D02.field500 = new StringBuilder();
        RusherhackImpl20 c_5CF5D05 = c_5CF5D0;
        c_5CF5D02.field573 = new StringBuilder();
        c_5CF5D02.field262 = n2;
        int[] nArray2 = nArray;
        try {
            if (!Setting.string87()) {
                RusherhackImpl20.b("\u00dd", (Object)new int[1], (long)7870475619895710666L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl20.a(class_1512);
        }
    }

    public String field628() {
        long l = a ^ 0x7A9847283BB6L;
        return this.field573.toString();
    }

    public List<Rusherhack$45> invoke85() {
        RusherhackImpl20 c_5CF5D0;
        block8: {
            block9: {
                int n;
                String string;
                Rusherhack$45 c_4948A1;
                Rusherhack$45 c_4948A12;
                List<Rusherhack$45> list;
                block10: {
                    long l = a ^ 0x18EAB7F6930EL;
                    int[] nArray = AutoCloseableImpl.invoke39();
                    try {
                        try {
                            Rusherhack$45 c_4948A13;
                            try {
                                c_5CF5D0 = this;
                                if (nArray == null) break block8;
                                if (!c_5CF5D0.field500.isEmpty()) {
                                }
                                break block9;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl20.a(class_1512);
                            }
                            list = this.field116;
                            c_4948A12 = c_4948A13;
                            c_4948A1 = c_4948A13;
                            string = this.field500.toString();
                            if (this.field433 == null) {
                            }
                            break block10;
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl20.a(class_1513);
                        }
                        n = this.field262;
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl20.a(class_1514);
                    }
                }
                n = this.field433.method_27716();
                c_4948A12(string, n);
                list.add(c_4948A1);
            }
            c_5CF5D0 = this;
        }
        return c_5CF5D0.field116;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public boolean accept(int var1_1, class_2583 var2_2, int var3_3) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    static {
        e = new Object[36];
        f = new String[36];
        RusherhackImpl20.a();
        d = new HashMap(13);
        long l = a ^ 0x14E12CEBFD03L;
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
        String string = "\u00e9\u000ff\u00e6\u0091%iL\u007f2!\u00b32\u00aa\u00a2\u0089\u0010\u0018\fS\u00a6[\u0083\u0001\u00aezLG\u001b P\u00f0\u00bd";
        int n2 = "\u00e9\u000ff\u00e6\u0091%iL\u007f2!\u00b32\u00aa\u00a2\u0089\u0010\u0018\fS\u00a6[\u0083\u0001\u00aezLG\u001b P\u00f0\u00bd".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = RusherhackImpl20.a(byArray3).intern();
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x37B1;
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
                throw new RuntimeException("org/rusherhack/client/RusherhackImpl20", exception);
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
            RusherhackImpl20.c[n2] = RusherhackImpl20.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl20.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl20" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 18;
            case 1 -> 31;
            case 2 -> 52;
            case 3 -> 34;
            case 4 -> 41;
            case 5 -> 25;
            case 6 -> 3;
            case 7 -> 63;
            case 8 -> 45;
            case 9 -> 15;
            case 10 -> 28;
            case 11 -> 54;
            case 12 -> 59;
            case 13 -> 60;
            case 14 -> 50;
            case 15 -> 23;
            case 16 -> 1;
            case 17 -> 49;
            case 18 -> 40;
            case 19 -> 29;
            case 20 -> 56;
            case 21 -> 58;
            case 22 -> 51;
            case 23 -> 11;
            case 24 -> 46;
            case 25 -> 47;
            case 26 -> 0;
            case 27 -> 55;
            case 28 -> 6;
            case 29 -> 43;
            case 30 -> 62;
            case 31 -> 37;
            case 32 -> 48;
            case 33 -> 24;
            case 34 -> 33;
            case 35 -> 30;
            case 36 -> 20;
            case 37 -> 32;
            case 38 -> 38;
            case 39 -> 35;
            case 40 -> 9;
            case 41 -> 61;
            case 42 -> 14;
            case 43 -> 26;
            case 44 -> 27;
            case 45 -> 39;
            case 46 -> 53;
            case 47 -> 10;
            case 48 -> 19;
            case 49 -> 44;
            case 50 -> 2;
            case 51 -> 12;
            case 52 -> 17;
            case 53 -> 57;
            case 54 -> 42;
            case 55 -> 16;
            case 56 -> 8;
            case 57 -> 7;
            case 58 -> 4;
            case 59 -> 36;
            case 60 -> 5;
            case 61 -> 21;
            case 62 -> 13;
            default -> 22;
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
        RusherhackImpl20.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "LgNRN/P}L\u000eT;@~\u0007\u001fP3F{]R\u022b";
        objectArray[1] = "#&z]l$()k\u0012\u0011<;.b[\u0000= +hY0";
        objectArray[2] = "h;SJ\u0003{t!Q\u0016\u0019od\"\u001a\u0007\u001e|bgG\u0001\u0005zn'SJ\"ks=]\n\u0016";
        objectArray[3] = Boolean.TYPE;
        RusherhackImpl20.f[3] = "java/lang/Boolean";
        objectArray[4] = "N4\u0000\u0018\u0005jR.\u0002D\u001f~B-IU\u001bvD(\u0013\u0018\u026c";
        objectArray[5] = "\u001ak";
        objectArray[6] = Void.TYPE;
        RusherhackImpl20.f[6] = "java/lang/Void";
        objectArray[7] = "rm7@b\u0014rm \u001cn\u001bh& \u0002n\u000eoWv\\:L";
        objectArray[8] = "z\u00152^?{z\u0015%\u00023t`^%\u001c3ag/wEc";
        objectArray[9] = "\u0015D";
        objectArray[10] = "\fW\u0015\u0003\u0013F\u0007X\u0004Ln^\u0014_\r\u0005";
        objectArray[11] = "vuf$D}h}|k&ao`";
        objectArray[12] = "\u0002-Y\u0014\u0006'\t\"H[g)\u0002)L\u0001";
        objectArray[13] = "\u0012\u001cVtF\"\u000e\u0006T(\\6\u001e\u0005\u001f9[%\u0018@D.];\u000e@g?F$\u0014\u0001_";
        objectArray[14] = Integer.TYPE;
        RusherhackImpl20.f[14] = "java/lang/Integer";
        objectArray[15] = "$:(fnO$:?:b@>q?$bU9\u0000n};\u0015";
        objectArray[16] = Character.TYPE;
        RusherhackImpl20.f[16] = "java/lang/Character";
        objectArray[17] = "w\u00003_<Pk\u001a1\u0003&D{\u0019z\u0012\"L}\u001c _/Uq\\!\u0005'Ik\\;\u0013$@{\u0006'_\u001dFj\u001d8\u001d,Dj";
        objectArray[18] = "*K\u0010v2^{\u0018SM\u04d53,MW<kQ.\u001b\u0019v";
        objectArray[19] = ">tM\u0017\u0013y<\"\u0003]*g`\u0017O\u001cK}hL\f^HpcwJ\t\u0013f\u0007";
        objectArray[20] = ">\f_\u0016\u0014;l\u0015GDl9m\u00126D\u0017-?B[\u0004\u0005hq~\f\u0011\u00066j\u0017\f\u0015\u0001a\u0001";
        objectArray[21] = "\u0016G\u0013Ef\u0005J\u0010\u001e\u001f\\\u03ac/\u0010\u0015O:\u001cF\u0010\u0011Hmw";
        objectArray[22] = "E74\u0013\t\u0002\u001bp=\u0000{\u04f3~7!@D\u0018\u001c64A\u0016dBjiF\u001a\tDf'\u0010{";
        objectArray[23] = "Iwu\"\b\u0015\u0018$6\u0019\u0564xOq2hQ\u001aM'|\"";
        objectArray[24] = "@a:;\u001a=\u0000nj={oqa?9\u0010'J'hb\u0006CNfe0\u001fx\b1>&{";
        objectArray[25] = "\u0018b:LZ\t\u001a4t\u0006c\u0002Y\")[\u000fk\u001eb&V\u0007PX5}@cR\u0019$5\u0004\u0001POj\u007f=";
        objectArray[26] = "mZ\u0003wFC<\t@L\u0264.;]\u0001p\u001dQiU\u0003-";
        objectArray[27] = "Lo\u0000T\u00001\u0014(GRo-Ho^Q\u0003\u001f\u001c+\u000f\tTH\u0018x\\ZP(\u0018}W\u0007o";
        objectArray[28] = "@c\u0013rM-\u00110PI\u017d@@/C+U+\u00126[y";
        objectArray[29] = "2N<lJ;2K71u>bY>g\u0019\f5\u001aa9K[f\u001ce<N$4\u0014gau";
        objectArray[30] = "\"q\u0002\u0001\u0006\u0010s\"A:\u047e} $YVY\u001d !R\u000b";
        objectArray[31] = "</P\u001dFZ>y\u001eW\u007fQ}oC\n\u00138ovO\u001c\u0016Vj-\u0010\u0007\u007f\u0001=i_U\u001d\u0003k'\u0015l";
        objectArray[32] = "z\f\u00046^W+_G\rW:x@D6\u000e\u0002,_Vp>\u00077K\u0006=\u0006S(Y@\r";
        objectArray[33] = "\u0004\u001cOa\u0006:Z[Frt\u025d?\u001cZ2K ]\u001dO3\u0019\\";
        objectArray[34] = "h\u000etS\\PjX:\u0019eS*{oZ\u0019CQ\foH\u0003Y8\fkOT2";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "\u000eS\u001c\f]L\u001d_\u0011\u0011g\re\u0005\u0019\b\fE^CNS\u001a!Z\u0002C\u0001\u0003\u001a\u001cU\u0018\u0017g";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl20.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl20.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RusherhackImpl20.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl20.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl20.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl20.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl20.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl20.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl20.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl20.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl20.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl20.b(893834983304961L, 0L);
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
        Method method = RusherhackImpl20.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl20.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl20.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl20.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl20.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl20.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl20.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl20.b(893834983304961L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl20.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl20.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl20.b(893834983304961L, 0L);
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
            if (c == 'G' || c == 'D' || c == 'C' || c == 'N') {
                field = RusherhackImpl20.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'G' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'C' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl20.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl20.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/RusherhackImpl20" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl20.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl20.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

