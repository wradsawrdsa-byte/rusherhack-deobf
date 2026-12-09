/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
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
import net.minecraft.class_1041;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.impl.BooleanSetting$2;
import org.rusherhack.client.impl.RusherhackImpl31;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$19
extends BooleanSetting$2 {
    private final ColorSetting field59;
    private final ColorSetting field166;
    private static final long a = RusherhackImpl47.a(-4563596001070777278L, -6072395735669899955L, MethodHandles.lookup().lookupClass()).a(254929132570533L);
    private static final String[] h;
    private static final String[] i;
    private static final Map j;
    private static final long k;
    private static final Object[] l;
    private static final String[] m;

    public Rusherhack$19() {
        super("Gradient");
        long l = a ^ 0x712891B1622AL;
        long unused0 = 0x2949A7EBE93B3842L ^ l;
        Rusherhack$19 c_1D9649 = this;
        long unused1 = 0x1394DECB178A668DL ^ l;
        this.field59 = new ColorSetting((String)((Object)Rusherhack$19.c("\u00e9", "Top", (long)5025655870758220374L, (long)l)), (Color)((Object)ColorUtils.transparency(Rusherhack$19.c("p", (long)5025334811072122568L, (long)l), (3 ^ 3))));
        Rusherhack$19 c_1D96492 = this;
        long unused2 = 0x4F0756F343580CB8L ^ l;
        this.field166 = new ColorSetting((String)((Object)"Gradient"), (Color)((Object)ColorUtils.transparency(Rusherhack$19.c("p", (long)5025036996597837565L, (long)l), ((int)k))));
        Setting[] settingArray = new Setting[2];
        settingArray[5 >> 3] = Rusherhack$19.c("x", (Object)this, (long)5021570787633455868L, (long)l);
        settingArray[3 & 5] = Rusherhack$19.c("x", (Object)this, (long)5021628860253606630L, (long)l);
        Rusherhack$19.c("E", (Object)this, (Object)settingArray, (long)5025841899985018849L, (long)l);
    }

    @Override
    public void invoke72(int n, int n2, RenderContext renderContext, IRenderer2D iRenderer2D) {
        long l = a ^ 0x48DCAEB9219EL;
        int n3 = n2;
        Rusherhack$19 c_1D9649 = this;
        class_1041 class_10412 = Globals.mc.method_22683();
        n = class_10412.method_4486();
        n3 = class_10412.method_4502();
        IRenderer2D iRenderer2D2 = iRenderer2D;
        iRenderer2D2.begin(renderContext.graphics());
        iRenderer2D2.drawGradientRectangle(0.0, 0.0, 0.0, n3, n, n3, c_1D9649.field59.getValueRGB(), c_1D9649.field166.getValueRGB());
        iRenderer2D2.end();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        l = new Object[36];
        m = new String[36];
        Rusherhack$19.d();
        j = new HashMap(13);
        long l = a ^ 0x1A16454ED1BBL;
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
        String string = "\u0080\u001f\u00e4\u00ec\u009b\u00ce\u0089\u0081s\u0097\u00ce\u00a8\u008cb\u00fc\u00ca 5\u00e5w\t\u00f7\\\u0092\u0000wv\u00cd\u00day2\u00ba<\u00b1\u00a1\u00c3\u009e\u0019A\u008cTv\u0005\u00f7ej\u00e0h\u00fe\u0010\u0094\u00e4\u0083\u00e7\u0081z\u001d\u00be\u00a9\u00c0\u00ff\u00cc\u0015\u00e8\b\u00ff";
        int n2 = "\u0080\u001f\u00e4\u00ec\u009b\u00ce\u0089\u0081s\u0097\u00ce\u00a8\u008cb\u00fc\u00ca 5\u00e5w\t\u00f7\\\u0092\u0000wv\u00cd\u00day2\u00ba<\u00b1\u00a1\u00c3\u009e\u0019A\u008cTv\u0005\u00f7ej\u00e0h\u00fe\u0010\u0094\u00e4\u0083\u00e7\u0081z\u001d\u00be\u00a9\u00c0\u00ff\u00cc\u0015\u00e8\b\u00ff".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$19.c(byArray3).intern();
            if ((n4 += n3) >= n2) break;
            n3 = string.charAt(n4);
        }
        h = stringArray;
        i = new String[3];
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n6 = 1;
        while (true) {
            if (n6 >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l2 = -400621370366584582L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                k = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                break;
            }
            byArray5 = byArray5;
            byArray5[n6] = (byte)(l << n6 * 8 >>> 56);
            ++n6;
        }
    }

    private static String c(byte[] byArray) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7C2E;
        if (i[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$19", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = h[n2].getBytes("ISO-8859-1");
            Rusherhack$19.i[n2] = Rusherhack$19.c(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$19.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$19" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (m[n3] != null) {
            return n3;
        }
        Object object = Rusherhack$19.l[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 16;
            case 1 -> 57;
            case 2 -> 5;
            case 3 -> 10;
            case 4 -> 7;
            case 5 -> 31;
            case 6 -> 61;
            case 7 -> 53;
            case 8 -> 32;
            case 9 -> 59;
            case 10 -> 14;
            case 11 -> 17;
            case 12 -> 39;
            case 13 -> 26;
            case 14 -> 37;
            case 15 -> 47;
            case 16 -> 34;
            case 17 -> 49;
            case 18 -> 15;
            case 19 -> 20;
            case 20 -> 27;
            case 21 -> 55;
            case 22 -> 40;
            case 23 -> 58;
            case 24 -> 35;
            case 25 -> 9;
            case 26 -> 29;
            case 27 -> 42;
            case 28 -> 25;
            case 29 -> 1;
            case 30 -> 12;
            case 31 -> 52;
            case 32 -> 45;
            case 33 -> 23;
            case 34 -> 41;
            case 35 -> 3;
            case 36 -> 44;
            case 37 -> 4;
            case 38 -> 54;
            case 39 -> 13;
            case 40 -> 56;
            case 41 -> 24;
            case 42 -> 18;
            case 43 -> 19;
            case 44 -> 38;
            case 45 -> 22;
            case 46 -> 50;
            case 47 -> 43;
            case 48 -> 11;
            case 49 -> 33;
            case 50 -> 63;
            case 51 -> 36;
            case 52 -> 62;
            case 53 -> 6;
            case 54 -> 21;
            case 55 -> 0;
            case 56 -> 30;
            case 57 -> 46;
            case 58 -> 51;
            case 59 -> 28;
            case 60 -> 2;
            case 61 -> 8;
            case 62 -> 60;
            default -> 48;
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
        Rusherhack$19.m[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = l;
        l[0] = ">*n~<'\"0l\"&323'3\";46}~/\"8v{5 64*'\u0019\u001c7?<l\"+ c\u001c";
        objectArray[1] = Double.TYPE;
        Rusherhack$19.m[1] = "java/lang/Double";
        objectArray[2] = Integer.TYPE;
        Rusherhack$19.m[2] = "java/lang/Integer";
        objectArray[3] = Void.TYPE;
        Rusherhack$19.m[3] = "java/lang/Void";
        objectArray[4] = "Y$}}4RY$j!8]Coj?8HD\u001e8cm\n";
        objectArray[5] = "V9L\u0019DgJ#NE^sZ \u0005TZ{\\%_\u0019WbPeYRXv\\9\u0005eS|].YtY|M.SC";
        objectArray[6] = "u6\nV8Su6\u001d\n4\\o}\u001d\u00144Ih\fMKg";
        objectArray[7] = "13do`?-)f3z+=*-\"~#;/wos:7op$f>7/doQ%2.q\u0012w>*(m&";
        objectArray[8] = "\u0001l\u0010toW\u0001l\u0007(cX\u001b'\u00076cM\u001cVWk2";
        objectArray[9] = "i`0;[\u0019uz2gA\reyyvE\u0005c|#;@\u0001v~y\u038d";
        objectArray[10] = "&y\u001b\u0005\u0013L:c\u0019Y\tX*`RH\rP,e\b\u0005\u0000I %;G\u000e[(g\u000f";
        objectArray[11] = ".y\u001as}c3lBQ<n+j";
        objectArray[12] = "4\u0007V\u000b\u001fB(\u001dTW\u0005V8\u001e\u001fF\u0001^>\u001bE\u000b\u0004Z+\u0019\u001f\u03ad";
        objectArray[13] = "gGRg_wlHC(\"o\u007fOJa";
        objectArray[14] = "DAT\u001d+0X[VA1$HX\u001dP67N\u001dQZ7!\u0005qZ]=\bJ]RT<7iR@V";
        objectArray[15] = "vGR\u00145\u000bj]PH/\u001fz^\u001bY+\u0017|[A\u0014.\u0013iY\u001b\u047e";
        objectArray[16] = "jH\u00017\u0019cCq\u001d-\u001b?Ye\r.P.^v\u000bk\r(Ep\u0007+\u0019cba\u001a1\u0017#V?";
        objectArray[17] = "\u00058OD\u0005\u0007\u0019\"M\u0018\u001f\u0013\t!\u0006\t\u0018\u0000\u000fd]\u001e\u001e\u001e\u0019dk\u0005\u001b\u001d\u0018\u001f\\\u0003\u001b\u0001";
        objectArray[18] = "\u0010\u000b> \u000eg\u001b\u0004/ooi\u0010\u000f+5";
        objectArray[19] = "\"%V9S\u001b+r\bo2jCW~R\u0002\u001a|uYh\u000bM\"#";
        objectArray[20] = "I-*&=<X>#@?&A9\u0002::0I++<\t1C:$&<8EF1)=fY| &l\\T/#z\"fE r@/5F|<z>:\u0017F1)=fY| &l\\T/#z\"fE r@/5F|<z>:\u0017Ft=,:\u0011(}z,-(\u007f0?5eFvw?\"\\\u0012xv:m7J-& S";
        objectArray[21] = "{y\u001f\u0015U2s-\u001fD/rK&J\u0007Cj;k\u0010\u0017^\nz'\u0005\u0014Oz7}\u0015\t/";
        objectArray[22] = "\u0010\u000b5\u0010OB\u0010Pt\u0014-KFHj\u001aAy\u0017\b:C-\u0017VKlDC\u001e\u0011K{}";
        objectArray[23] = "6sg\u001d3\u0006?$9KRcF\tU;R\f=&b\u0017h\u0005jx4";
        objectArray[24] = "6\u00040C@fo]=\u0016;4pV%\u001fZ0q?a\u0003D p\u00052EF7\n";
        objectArray[25] = "tM&gz!e^/\u0001~,zG'\u0001(=j];;{{hJA;*zo\u0018*c\u007f*u&";
        objectArray[26] = "UD N\r\u001bXQt\u0001tJ\u0005Q\u0013Y\u0010X\u0005w\u0002zt\u001c\u0015R+\t\u001a\u0015RR<0";
        objectArray[27] = "s\u0010\u001b6\u0004\u0016)\u001e\rzgJB]@;\u000b\u00062\u0010\u001a+\u0016fs\\\u000f(\u0007\u0016>\u0006\u001f5g";
        objectArray[28] = "Nf\b4E!\u0018|Z+'\u027c'n\u00018L>Zn\u001a=\\\\\u001d:P<\u00197Eo\u0000&'";
        objectArray[29] = "&\u0006\u001ft`%&]^p\u0002,pE@~n\u001e!\u0004\u0018#\u0002p`FF ly'FQ\u0019";
        objectArray[30] = "\u000b+-\nZA\tp0\u0012?F[3)\u000bSt\fuw\\\u0004#\rpv\u0001]O\r+7\u0005?";
        objectArray[31] = "\u000fPK?'!\u0018\b\u00178\u001c?\u001e\u0000H&d*\u001e\u0004H6mCTR@6}y]\u0005\u001e`\u001cz\u0019\u0016Hdrs^\u0016_],x\n\u0002Og%/TT.";
        objectArray[32] = "\u001ah7Rr'\u0014+*Z\u0016\u01ea$(<Ph?\u001a%)\u0004'";
        objectArray[33] = "Zwi\u0013xcT4t\u001b\u001c\u00f1d7b\u0011b{Z:wE-";
        objectArray[34] = "zv)\u0003}%u3,\u0006\u001c9.N*^x: ,(\u0005e\"";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "w\u0018\u0013 c<f\u000b\u001aF`:zsNx6&(\u0018\u0016-f<\u0016";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$19.m(l, l2);
            object = Rusherhack$19.l[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$19.l[n] = clazz = Class.forName(m[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$19.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$19.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = Rusherhack$19.m(l, l2);
        Object object = Rusherhack$19.l[n];
        if (object instanceof String) {
            String string = m[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$19.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$19.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$19.g(clazz3, string2, clazz2)) != null) {
                    Rusherhack$19.l[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$19.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$19.l[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$19.n(1292986643206671L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$19.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$19.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = Rusherhack$19.m(l, l2);
        Object object = Rusherhack$19.l[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = m[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$19.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$19.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$19.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$19.l[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$19.n(1292986643206671L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$19.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$19.l[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$19.n(1292986643206671L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'x' || c == 'D' || c == 'p' || c == '\u00d3') {
                field = Rusherhack$19.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'x' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'D' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$19.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'E' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$19.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$19" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$19.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$19.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

