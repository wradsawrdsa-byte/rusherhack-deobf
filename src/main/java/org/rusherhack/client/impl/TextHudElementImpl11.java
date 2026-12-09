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
import org.rusherhack.client.Rusherhack$74;
import org.rusherhack.client.api.feature.hud.HudElement$SnapPoint;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.setting.StringSetting;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl11
extends TextHudElement {
    private final StringSetting field381;
    private final BooleanSetting field615;
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

    public TextHudElementImpl11() {
        super("Watermark", (3 ^ 3) != 0);
        long l = e ^ 0x601BE329EA31L;
        long unused0 = 0x3E7A794649BE283AL ^ l;
        TextHudElementImpl11 c_8AC047 = this;
        long unused1 = 0x1685BDC6F6D17091L ^ l;
        long unused2 = 0x7CF7E0CFCF955FB8L ^ l;
        this.field381 = new StringSetting("Text", "rusherhack");
        TextHudElementImpl11 c_8AC0472 = this;
        long unused3 = 0x6DA254AB86CA5F3BL ^ l;
        c_8AC047.field615 = new BooleanSetting("Show Git Hash", 3 >> 1).setVisibility(() -> 3 >> 2);
        TextHudElementImpl11 c_8AC0473 = this;
        long unused4 = 0x552AC1D13C8FF8E1L ^ l;
        this.setDescription("RusherHack's watermark");
        c_8AC0473.setToggled((2 ^ 3) != 0);
        c_8AC0473.setSnapPoint(HudElement$SnapPoint.TOP_LEFT);
        Setting[] settingArray = new Setting[5 >> 2];
        settingArray[3 >> 2] = this.field381;
        TextHudElementImpl11.e("z", (Object)c_8AC0473, (Object)settingArray, (long)-7190579759703631013L, (long)l);
        Setting[] settingArray2 = new Setting[5 >> 2];
        settingArray2[5 >> 3] = this.field615;
        TextHudElementImpl11.e("z", (Object)this, (Object)settingArray2, (long)-7190579759703631013L, (long)l);
    }

    @Override
    public String getText() {
        long l = e ^ 0x5B99FBA4C074L;
        TextHudElementImpl11 c_8AC047 = object;
        Object object = (String)c_8AC047.field381.getValue();
        String string = Rusherhack$74.field61;
        object = ((String)object).replace("d", "");
        return (String)object + " cracked by sub5larp [" + string + "]";
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static String e(byte[] byArray) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4FCA;
        if (o[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])p.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    p.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl11", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = f[n2].getBytes("ISO-8859-1");
            TextHudElementImpl11.o[n2] = TextHudElementImpl11.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl11.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int S(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 24;
            case 1 -> 22;
            case 2 -> 41;
            case 3 -> 50;
            case 4 -> 17;
            case 5 -> 2;
            case 6 -> 55;
            case 7 -> 62;
            case 8 -> 42;
            case 9 -> 57;
            case 10 -> 58;
            case 11 -> 51;
            case 12 -> 19;
            case 13 -> 52;
            case 14 -> 32;
            case 15 -> 3;
            case 16 -> 39;
            case 17 -> 28;
            case 18 -> 6;
            case 19 -> 45;
            case 20 -> 4;
            case 21 -> 27;
            case 22 -> 33;
            case 23 -> 44;
            case 24 -> 21;
            case 25 -> 36;
            case 26 -> 15;
            case 27 -> 20;
            case 28 -> 25;
            case 29 -> 5;
            case 30 -> 46;
            case 31 -> 40;
            case 32 -> 59;
            case 33 -> 61;
            case 34 -> 38;
            case 35 -> 37;
            case 36 -> 23;
            case 37 -> 13;
            case 38 -> 63;
            case 39 -> 29;
            case 40 -> 60;
            case 41 -> 10;
            case 42 -> 1;
            case 43 -> 12;
            case 44 -> 48;
            case 45 -> 9;
            case 46 -> 53;
            case 47 -> 7;
            case 48 -> 54;
            case 49 -> 14;
            case 50 -> 34;
            case 51 -> 8;
            case 52 -> 16;
            case 53 -> 35;
            case 54 -> 43;
            case 55 -> 49;
            case 56 -> 56;
            case 57 -> 18;
            case 58 -> 47;
            case 59 -> 26;
            case 60 -> 11;
            case 61 -> 30;
            case 62 -> 0;
            default -> 31;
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
        TextHudElementImpl11.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = "\u0012l\u0002)k\u000b\u000ev\u0000uq\u001f\u001euKdu\u0017\u0018p\u0011)x\u000e\u00140\u0003bx\n\bl\u0000)q\u000b\u00190-r};\u0011{\bbw\n";
        objectArray[1] = Boolean.TYPE;
        TextHudElementImpl11.u[1] = "java/lang/Boolean";
        objectArray[2] = Void.TYPE;
        TextHudElementImpl11.u[2] = "java/lang/Void";
        objectArray[3] = "\u00190\u0014\u0019Lb\u0012?\u0005V a\u001c=\u0007\u0019\f";
        objectArray[4] = "j\u001d?y\r\u0019v\u0007=%\u0017\rf\u0004v4\u0013\u0005`\u0001,y\u001e\u001clA>2\u001e\u0018p\u001d=y\u0017\u0019aA\u0010\"\u001b)i\n52\u0011\u0018!<66\u000f<j\u00066#";
        objectArray[5] = "\u0017\rOj8\u0016\u001c\u0002^%E\u000e\u000f\u0005Wl";
        objectArray[6] = "B\b\u0000\u001e3\u0000^\u0012\u0002B)\u0014N\u0011IS-\u001cH\u0014\u0013\u001e \u0005DT\u0001U \u0001X\b\u0002\u001e\"\u001a@\u0017\u0006^%[L\b\u0000\u001e\u0003\u0019B\u0019\fb$\u0013H\b\u0002^\"\u0010";
        objectArray[7] = "P\u0011T\u001a\u0011\u000eL\u000bVF\u000b\u001a\\\b\u001dW\u000f\u0012Z\rG\u001a\n\u0016O\u000f\u001d\u042b";
        objectArray[8] = "VI3I}'JS1\u0015g3ZPz\u0004` \\\u0015'\u0002{&PU3I\\&KR:\u0000\\7MO=\th";
        objectArray[9] = "p\u0014>\u000e(Ql\u000e<R2E|\rwC5VzH*E.Pv\b>\u000e\u0018Kp\n<A4wz\u0012-I4C";
        objectArray[10] = "v\u001f\u0011Z\u0006Kh\u0017\u000b\u0015NKr\u001d\u0013RGP2<\bTD[}\u00104NXNp\u0017\u0002I";
        objectArray[11] = "\u0017=\u001b;/}\u000b'\u0019g5i\u001b$Rv2z\u001da\u001ap<|\r=\u0019;\u0014N\u001d.\b`/m; \u0012s4o\r=\u001dw1m";
        objectArray[12] = "\u0015P8^\rw<i$D\u000f+&}4GD:!n2\u0002\u0019<:h>B\rw\u001dy#X\u00037)'";
        objectArray[13] = ">8#Y$\u0010\"\"!\u0005>\u00042!j\u00149\u00174d'\u0018;\b0$ Y7\u00176?)\u00128\u0011\u007f\u00190\u0005?\u000b6\t%\u0007\"\u0010#/";
        objectArray[14] = "T\u0000XJE^H\u001aZ\u0016_JX\u0019\u0011\u0007XY^\\L\u0001C_R\u001cXJdNO\u0006V\nP";
        objectArray[15] = "<>`%}(71qj\u001c&<:u0";
        objectArray[16] = "0(n_\u0015k;'\u007f\u0010xo;;K[Jr?'{[";
        objectArray[17] = "Y\\\u000fd4kEF\r8.\u007fUEF)*wS@\u001cd\u041f";
        objectArray[18] = "\r@.\fy=\u0015\ntY\u0004b\t\r@^`p\tqt\u000e=g\u0001\u001eqFnjd";
        objectArray[19] = "\u0007}\u001a\u0018m^\u0001uC!v\b\u0016YFNb\u0001\u0007i!P0_\f~\u0010E\u007f\u0007j<C\u001f4^\r;\u001cPwe";
        objectArray[20] = "q\u0018\u0007\u0012\u000f\b)PV\u0014>\u0010\"\u0005@\u0014y\u0000K\u0010\u0000CX\u0015z\u0005O\u001b>T2[VHX\fz\nPy";
        objectArray[21] = "p\u0000[-wM%\u0019\u001a3\u0015w\r#0\fXe\u0016{]3)N(\u001d\b*hP";
        objectArray[22] = "1\u000f\u0005;pB7\u0007\\\u0002k\u0014 ;Sy{\u0003=\u000fBcw\u001f\\LO8v\b\"\u0014\\<.ye\u0015\u0000;+\u001ebJOx\u0010";
        objectArray[23] = "z\u001f\nZ \u0011{O\u001eU_RF\u001a\u000b\u00049\u000f8B\u0018\u0000a~}P@X.\u0000%CD\u0000_";
        objectArray[24] = "2\u0005\f\u0005\u00168v\u0014\t\u0007y\u0392\u000fXB\u0017H0a\u001dI\u0019F";
        objectArray[25] = "\u0015]\u001e)hrMN\u001aq\u0019vCT@&ra.FI&h7O^A? \fDAM>\"m\\ITv\u00197_\u0016B>goL\u0012\u001aO";
        objectArray[26] = "Y\u0004;U(\u001c\t\u0003,\u0007P\u0005\n\u001b\u000fV+\u001f\r\u00065V,\u000fgX;G1\u0012\n\u001d/];~Y\u0004;U(\u001c\t\u0003,\u0007P";
        objectArray[27] = "G<tJF2O<iRv*\u001akwP\n=\r_{W\n1\u0011km+F3\u000ez&ONj\u001e4\u0016\u0012\u0014nN?q\u0015K!\r\u0004";
        objectArray[28] = "\u001bFd\tKD\u0014\u0018k\u001dw\u0002*\u001csW\u0011_TD`SI.\u0011V8\u000b\u0006PIE<Sw";
        objectArray[29] = "\u0001\u0003\u0014w1\u0004\u001aD\u001ag\r\u0082kE\u00010k\u0005\u0015\u001d\u001243";
        objectArray[30] = "tMNvV\u001brE\u0017OMMen\u0013&Nx~T\u001336\u001ab\t\u0010-PO{H\u000eO\u000fB'\fN(\b\u001dhOu";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "l1\\q\"t( YsM\u054aQo\u0000{/n3?\u0007l}";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl11.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl11.q[n] = clazz = Class.forName(u[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field w(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field x(Class clazz, String string, Class clazz2) {
        Field field = TextHudElementImpl11.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl11.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl11.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl11.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl11.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl11.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl11.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl11.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl11.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl11.T(1120084299950532L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method w(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method x(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = TextHudElementImpl11.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl11.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl11.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = TextHudElementImpl11.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl11.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl11.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl11.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl11.T(1120084299950532L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl11.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl11.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl11.T(1120084299950532L, 0L);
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

    private static MethodHandle l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'a' || c == 'H' || c == 'h' || c == 'p') {
                field = TextHudElementImpl11.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'a' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'H' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl11.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'z' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object l(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = TextHudElementImpl11.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl11" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl11.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl11.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T e(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
}

