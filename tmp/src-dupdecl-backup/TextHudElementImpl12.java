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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.utils.StringUtils;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl12
extends TextHudElement {
    private static final long e = RusherhackImpl47.a(6642580948496053627L, 7173323656898511878L, MethodHandles.lookup().lookupClass()).a(22496229195957L);
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

    @Override
    public String getText() {
        long l = e ^ 0x44D3F2D4D294L;
        return StringUtils.toTitleCase(((String)Globals.mc.field_1687.method_23753(Globals.mc.field_1724.method_24515()).method_40229().map(class_53212 -> {
            long l = e ^ 0xB22E1477087L;
            return class_53212.method_29177().toString();
        }, class_19592 -> {
            long l = e ^ 0x33CBC9D90840L;
            long unused0 = 0x67E0335A4E1E8471L ^ l;
            return "[unregistered " + String.valueOf(class_19592) + "]";
        })).split(RusherhackImpl25.field83("="))[4 ^ 5]);
    }

    public TextHudElementImpl12() {
        super(RusherhackImpl25.field83("E<h8b"));
        long l = e ^ 0x1C8C7DD2D8C7L;
        long unused0 = 0x6EF5BB91C00065BEL ^ l;
        TextHudElementImpl12 c_8B4E42 = this;
        long unused1 = 0x598038151FE4811EL ^ l;
        c_8B4E42.setDescription(BindManagerBase.$("The biome the player is currently in"));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        q = new Object[33];
        u = new String[33];
        TextHudElementImpl12.l();
        p = new HashMap(13);
        long l = e ^ 0x66EE66B9BE78L;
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
        String string = "$0_\u00c073\u00adv\u0017\u0085v\u0094\u0000\u000bJ$@Q\u00ab\u00f40\u00e9\u00d2\u009aJ\u00fb\u00d2'T\u0092\u00ab0\u00e7\u00b5m\u0081r\u008d\u00a4G\u0098\u00d9\u00c8\u00dbhR{ D\u009c\u00e4\u00e5\b'\u0094\u009ff6\u0001\u00ca\u00bdu\u00896\u001b\u00cckH\u00c3\u00b0_y\u00af\u001e\u00acM\u008c\u00f4\u001aO\u00de F\u00e78\u00f9\u00f0\u00ac\u00bd\u0011I\u0013\u00ca'15Hz\u0091\u00db1\u00bd\u00a1D\u00f4\u00da\u00a4\u00ec\u00d5\u00ef{;)\r";
        int n2 = "$0_\u00c073\u00adv\u0017\u0085v\u0094\u0000\u000bJ$@Q\u00ab\u00f40\u00e9\u00d2\u009aJ\u00fb\u00d2'T\u0092\u00ab0\u00e7\u00b5m\u0081r\u008d\u00a4G\u0098\u00d9\u00c8\u00dbhR{ D\u009c\u00e4\u00e5\b'\u0094\u009ff6\u0001\u00ca\u00bdu\u00896\u001b\u00cckH\u00c3\u00b0_y\u00af\u001e\u00acM\u008c\u00f4\u001aO\u00de F\u00e78\u00f9\u00f0\u00ac\u00bd\u0011I\u0013\u00ca'15Hz\u0091\u00db1\u00bd\u00a1D\u00f4\u00da\u00a4\u00ec\u00d5\u00ef{;)\r".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = TextHudElementImpl12.e(byArray3).intern();
            if ((n4 += n3) >= n2) {
                f = stringArray;
                o = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3DEC;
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
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl12", exception);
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
            TextHudElementImpl12.o[n2] = TextHudElementImpl12.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl12.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl12" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 32;
            case 1 -> 7;
            case 2 -> 25;
            case 3 -> 47;
            case 4 -> 22;
            case 5 -> 59;
            case 6 -> 19;
            case 7 -> 58;
            case 8 -> 42;
            case 9 -> 31;
            case 10 -> 44;
            case 11 -> 1;
            case 12 -> 29;
            case 13 -> 45;
            case 14 -> 41;
            case 15 -> 16;
            case 16 -> 14;
            case 17 -> 54;
            case 18 -> 36;
            case 19 -> 37;
            case 20 -> 43;
            case 21 -> 57;
            case 22 -> 38;
            case 23 -> 21;
            case 24 -> 12;
            case 25 -> 28;
            case 26 -> 8;
            case 27 -> 11;
            case 28 -> 20;
            case 29 -> 61;
            case 30 -> 35;
            case 31 -> 4;
            case 32 -> 60;
            case 33 -> 53;
            case 34 -> 5;
            case 35 -> 33;
            case 36 -> 39;
            case 37 -> 63;
            case 38 -> 52;
            case 39 -> 40;
            case 40 -> 51;
            case 41 -> 0;
            case 42 -> 2;
            case 43 -> 18;
            case 44 -> 15;
            case 45 -> 50;
            case 46 -> 34;
            case 47 -> 27;
            case 48 -> 49;
            case 49 -> 24;
            case 50 -> 10;
            case 51 -> 26;
            case 52 -> 13;
            case 53 -> 55;
            case 54 -> 17;
            case 55 -> 48;
            case 56 -> 23;
            case 57 -> 9;
            case 58 -> 30;
            case 59 -> 6;
            case 60 -> 46;
            case 61 -> 62;
            case 62 -> 3;
            default -> 56;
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
        TextHudElementImpl12.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = "G\u0012h[\u000e6G\u0012\u007f\u0007\u00029]Y\u007f\u0019\u0002,Z(.LUo";
        objectArray[1] = "=\u0013>oyc6\u001c/ \u0004{%\u001b&i";
        objectArray[2] = "i{mw7\ri{z+;\u0002s0z5;\u0017tA,jhU";
        objectArray[3] = "\u007flF[eZ\nLMTt\u0015wT^S}\\\u001f";
        objectArray[4] = ",Q|;K`,QkgGo6\u001akyGz1k?!\u0010";
        objectArray[5] = "\u001f\u001f6tO[\u001f\u001f!(CT\u0005T!6CA\u0002%pi\u0011\n";
        objectArray[6] = "C\u0005NR\tCJ\u000bM\u001bJHA\u001eB\u001a\rTE\u0018PR\u0011XI\u0006\r9\rXH\u000fQ";
        objectArray[7] = "F[\u0015\"OeXS\u000fm\u0007eBY\u0017*\u000e~\u0002|\u0016-\u0002dEU\r";
        objectArray[8] = "<&rrA!7)c= /<\"gg";
        objectArray[9] = "sk\u0019S:Ssk\u000e\u000f6\\i \u000e\u00116InQ^Lg";
        objectArray[10] = "\n\u001f$6A\u007f\n\u001f3jMp\u0010T3tMe\u0017%f+\u0014";
        objectArray[11] = "\u0018v\u0018`b[\u0018v\u000f<nT\u0002=\u000f\"nA\u0005LZv7\u0002";
        objectArray[12] = "6C\u001fE\u000f@*Y\u001d\u0019\u0015T:ZV\b\u0012G<\u001f\r\u001f\u0014Y*\u001f+\u001f\u000f\\7V-\u001f\u0014Y*";
        objectArray[13] = "3,\u001ek[\u000e/6\u001c7A\u001a?5W&E\u001290\rk@\u0016,2W\u0139";
        objectArray[14] = "9\u000f9\u0016\u0003h%\u0015;J\u0019|5\u0016p[\u001dt3\u0013*\u0016\u0010m?S\u0019T\u001e\u007f7\u0011-";
        objectArray[15] = "#LOd\u000ea?VM8\u0014u/U\u0006)\u0010})P\\d\u001dd%\u0010N/\u001d`9LMd\u0014a(\u0010`?\u0018Q [E/\u0012`";
        objectArray[16] = Void.TYPE;
        TextHudElementImpl12.u[16] = "java/lang/Void";
        objectArray[17] = "6^\u0002=\u001c:*D\u0000a\u0006.:GKp\u0001=<\u0002\u0007z\u0000+wn\f}\n\u00028B\u0004t\u000b=\u001bM\u0016v";
        objectArray[18] = ")\u000bM\u0010:\u0017fKYp?\n3VJp:N,WH\u0015u\u000e87\f@u\u0015n]H\u00025\u000eW";
        objectArray[19] = "\u001aRO3j\u0003LYR?\u000e\u0000LDI=b2\u001b\u0004\u0014c3e\u001aAB!n^Q\u0006\u0014f\u000e";
        objectArray[20] = "\u001a{9'\u0000\\B\u007f=$r^Oa\u0004sKYD!i!N\u0005\u001b\u00199w\u0010Y\u001etkrL\u0006&$vv\u0013J]}?qJ;";
        objectArray[21] = "rt7\u0002\u0014$=4#b\u0014(h5!%\u0004A1:t\u0003\u001b:hssZj?03,\u001c\u000fpp'L";
        objectArray[22] = "G!t\u001f(nC,*\u0000F:\u0018*/\u0001\u0011mF}wm}>\u001f./\u000b+5\u0002\"";
        objectArray[23] = "r\u001asf#n|GuuGwv\u0007Uq<ga\u001aa`&k}{g <le\u001e(`(\fq\u001dzd?6b@%\u007fG";
        objectArray[24] = "kdd;pYk*g\u0005gB]gdd}J\u0006e\"~{[c*bj\u001b";
        objectArray[25] = ",W\u001e,8Z(Z@3V\u000es\\E2\u0001Y,\u0001\u001e^iYo_C''Q)O";
        objectArray[26] = "kO9quU%G\u007fa\u0017I9\n$x{{nM{\",,o\u000f/dw\u0017$Hy#\u0017\u001cm\u0007'zo]m\u001c:\u001f";
        objectArray[27] = "\"\u001d$}\u001d<-H~\"!rI\b|:A ,G<.! u\r ?Do5\u0019@";
        objectArray[28] = ";\u001fP<\u000f7i\u0018F=b;l:M&\u0006*@\u000fW7b97\u001dL$\u0007vw\t,$^<k\u0018Ik\u001e(\u000b";
        objectArray[29] = "4\u007f,=TLu\u007f7 1Qi:=9]c8~gd\u000048$`7CS` d41";
        objectArray[30] = "\bvBU\u0018YH6HY{\u014993\u0012P\u001b\u001e\\|RD{\u001e\u00056NU\u001eQE\".";
        objectArray[31] = "X%\u0018K<(\t\"\u0003\u0018Y4\u0002ZT\u0015f#\u0007`P\u00188<";
        Object[] objectArray2 = objectArray;
        objectArray[32] = "kF\u000e}j.2Q\u0006n\u0018;?\\\u001fft\th\u0011F>'^?_\u0005?s\"?\u0011\u0006\u0001";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl12.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl12.q[n] = clazz = Class.forName(u[n]);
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
        Field field = TextHudElementImpl12.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl12.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl12.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl12.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl12.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl12.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl12.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl12.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl12.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl12.T(606579916048236L, 0L);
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
        Method method = TextHudElementImpl12.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl12.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl12.S(l, l2);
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
                clazz3 = TextHudElementImpl12.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl12.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl12.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl12.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl12.T(606579916048236L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl12.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl12.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl12.T(606579916048236L, 0L);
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
            if (c == '\u00cd' || c == '\u00ca' || c == 'd' || c == '\u00d4') {
                field = TextHudElementImpl12.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ca' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'd' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl12.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextHudElementImpl12.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl12" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl12.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl12.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
    static <T> T l(Object... args) { return null; }
}

