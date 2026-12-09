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
import net.minecraft.class_642;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl3
extends TextHudElement {
    private final BooleanSetting field574;
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String getText() {
        Object object;
        block14: {
            block15: {
                int n;
                Object object2;
                block16: {
                    String string;
                    TextHudElementImpl3 c_17E0DF;
                    String[] stringArray;
                    block17: {
                        long l;
                        block13: {
                            class_642 class_6422;
                            block12: {
                                l = e ^ 0x53B5DDFD092AL;
                                stringArray = ListHudElementImpl.field419();
                                c_17E0DF = object2;
                                try {
                                    try {
                                        class_6422 = Globals.mc.method_1558();
                                        if (stringArray != null) break block12;
                                        if (class_6422 == null) break block13;
                                    }
                                    catch (class_151 class_1512) {
                                        throw TextHudElementImpl3.b(class_1512);
                                    }
                                    class_6422 = Globals.mc.method_1558();
                                }
                                catch (class_151 class_1513) {
                                    throw TextHudElementImpl3.b(class_1513);
                                }
                            }
                            string = class_6422.field_3761;
                            break block17;
                        }
                        long unused0 = 0x24357B5E10B583DEL ^ l;
                        string = "Singleplayer";
                    }
                    object2 = string;
                    try {
                        try {
                            try {
                                try {
                                    object = object2;
                                    if (stringArray != null) break block14;
                                    if (!((String)object).contains("L")) break block15;
                                }
                                catch (class_151 class_1514) {
                                    throw TextHudElementImpl3.b(class_1514);
                                }
                                n = (((Boolean)c_17E0DF.field574.getValue()).booleanValue()) ? 1 : 0;
                                if (stringArray != null) break block16;
                            }
                            catch (class_151 class_1515) {
                                throw TextHudElementImpl3.b(class_1515);
                            }
                            if (n != 0) break block15;
                        }
                        catch (class_151 class_1516) {
                            throw TextHudElementImpl3.b(class_1516);
                        }
                        n = 3 & 4;
                    }
                    catch (class_151 class_1517) {
                        throw TextHudElementImpl3.b(class_1517);
                    }
                }
                Object object3 = object2;
                object2 = ((String)object3).substring(n, ((String)object3).lastIndexOf(Notification.$("\u0019")));
            }
            object = object2;
        }
        return object;
    }

    public TextHudElementImpl3() {
        super("IP");
        long l = e ^ 0x7E553EAEA411L;
        TextHudElementImpl3 c_17E0DF = this;
        long unused0 = 0x6B54DE66DBBFCB04L ^ l;
        long unused1 = 0x7C39BD27CC6FFE3FL ^ l;
        TextHudElementImpl3 c_17E0DF2 = this;
        long unused2 = 0x3474EF1B4D0DEFAAL ^ l;
        c_17E0DF2.field574 = new BooleanSetting(Notification.$("Port"), 3 >> 1);
        c_17E0DF.setDescription(ItemReference.$("The IP address of the server"));
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 ^ 3] = this.field574;
        TextHudElementImpl3.e("\u00ec", (Object)c_17E0DF, (Object)settingArray, (long)1965121472893744191L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
        return class_1512;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7EAE;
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
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl3", exception);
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
            TextHudElementImpl3.o[n2] = TextHudElementImpl3.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl3.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl3" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 37;
            case 1 -> 10;
            case 2 -> 40;
            case 3 -> 36;
            case 4 -> 49;
            case 5 -> 2;
            case 6 -> 57;
            case 7 -> 14;
            case 8 -> 7;
            case 9 -> 22;
            case 10 -> 32;
            case 11 -> 50;
            case 12 -> 44;
            case 13 -> 51;
            case 14 -> 60;
            case 15 -> 4;
            case 16 -> 46;
            case 17 -> 61;
            case 18 -> 52;
            case 19 -> 42;
            case 20 -> 31;
            case 21 -> 18;
            case 22 -> 8;
            case 23 -> 29;
            case 24 -> 41;
            case 25 -> 26;
            case 26 -> 20;
            case 27 -> 15;
            case 28 -> 9;
            case 29 -> 0;
            case 30 -> 1;
            case 31 -> 56;
            case 32 -> 3;
            case 33 -> 38;
            case 34 -> 47;
            case 35 -> 63;
            case 36 -> 59;
            case 37 -> 48;
            case 38 -> 12;
            case 39 -> 53;
            case 40 -> 43;
            case 41 -> 33;
            case 42 -> 25;
            case 43 -> 6;
            case 44 -> 39;
            case 45 -> 27;
            case 46 -> 13;
            case 47 -> 23;
            case 48 -> 24;
            case 49 -> 16;
            case 50 -> 17;
            case 51 -> 5;
            case 52 -> 35;
            case 53 -> 45;
            case 54 -> 55;
            case 55 -> 34;
            case 56 -> 54;
            case 57 -> 21;
            case 58 -> 19;
            case 59 -> 30;
            case 60 -> 62;
            case 61 -> 11;
            case 62 -> 28;
            default -> 58;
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
        TextHudElementImpl3.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = "(k\u000fObV#d\u001e\u0000\u000eU-f\u001cO\"";
        objectArray[1] = Boolean.TYPE;
        TextHudElementImpl3.u[1] = "java/lang/Boolean";
        objectArray[2] = "KN\u0017\u0017\u0005rWT\u0015K\u001ffGW^Z\u001bnAR\u0004\u0017\u0016wM\u0012\u0016\\\u0016sQN\u0015\u0017\u001fr@\u00128L\u0013BHY\u001d\\\u0019s";
        objectArray[3] = "HF\u001a3^hCI\u000b|#pPN\u00025";
        objectArray[4] = Void.TYPE;
        TextHudElementImpl3.u[4] = "java/lang/Void";
        objectArray[5] = "bEw\u0000\u0015\u007f~_u\\\u000fkn\\>M\u000bchYd\u0000\u000eg}[>\u035c";
        objectArray[6] = "\u0016}\u0001l\u0001o\ng\u00030\u001b{\u001adH!\u001ch\u001c!\u0015'\u0007n\u0010a\u0001l1u\u0016c\u0003#\u001dI\u001c{\u0012+\u001d}";
        objectArray[7] = "xNO_\u001aMdTM\u0003\u0000YtW\u0006\u0012\u0004QrR\\_\tH~\u0012N\u0014\tLbNM_\u000bWzQI\u001f\f\u0016vNO_!LrQz\u0014\u000e]eYF\u0012\r";
        objectArray[8] = "7XP\u0019\u0001W+BRE\u001bC;A\u0019T\u001cP=\u0004YX\u0007K>CTV\u0007K7D\u0019C\nR=\u0004yX\u0007K>CTV\u0007K7D";
        objectArray[9] = "_\u00154\u0006'\rC\u000f6Z=\u0019S\f}K:\nUI5M4\fE\u00156\u0006\u001c>U\u0006']'\u001ds\b=N<\u001fE\u00152J9\u001d";
        objectArray[10] = "BKx7v)krd-tuqft.?dvurkbbms~+v)Jbc1xi~<";
        objectArray[11] = "%\u0005\f\"r<%\u0005\u001b~~3?N\u001b`~&8?N8-";
        objectArray[12] = "F\u0011\u001030rZ\u000b\u0012o*fJ\bY~-uLM\u0004x6s@\r\u00103\u0011b]\u0017\u001es%";
        objectArray[13] = "vv>\u00043+}y/KR%vr+\u0011";
        objectArray[14] = "\\y\u0004O<a\\y\u0013\u00130nF2\u0013\r0{ACCPa";
        objectArray[15] = Integer.TYPE;
        TextHudElementImpl3.u[15] = "java/lang/Integer";
        objectArray[16] = "`XlE(vkW}\nErkKIAwooWyA";
        objectArray[17] = "\"qR\\8;>kP\u0000\"/.h\u001b\u0011&'(mA\\##=o\u001b\u04ac";
        objectArray[18] = "\u0015nDW\u007f6`NOXny\u001dV\\_g0u";
        objectArray[19] = "\u0014(WEQ4\b2U\u0019K \u00181\u001e\bO(\u001e4DEB1\u0012tw\u0007L#\u001a6C";
        objectArray[20] = "z\u0000JTUDz\u0000]\bYK`K]\u0016Y^g:\u000fO\t";
        objectArray[21] = "|%rzz0v&juJ5-tjw\u001d`s'7\u001bp`.z3qte|b";
        objectArray[22] = "\u000f< \u001e\u0004p^e=N\u007f\u007fR'\u0013N\u001bmR[|NE!\u0001a}A\u0010n?";
        objectArray[23] = "e 3Ptkw#p 4sof%g$\u001a2$:\u001f%w6 s\u001bJt0`8\u001e;f3#H";
        objectArray[24] = "\u0017s\u0015Q\u000boVwWE`\u007fCj!F\u001boTw\u0015W\u0001cH\u0016W\u0010\u0002g\u0013|S\u0015P\u007f.,\u0016\u0015\u001d=\u0016&QN^\u0004";
        objectArray[25] = "4C\fJ@d5]\tM%chC\rHIQ<\u0002P\u001f%69C\f\u001fN<:[\u0003/";
        objectArray[26] = "1-arC{5(3j~ubm\u007fP\u0018}ffD\u007f~+0t`,\u0014/5&x\u0011\u0017hk.znO dj\u0003";
        objectArray[27] = "\u001f!JG\u0015-\u001b$\u0018_(<XpSXR&Cu(MQ'\u001dcW\u0015\u0019(Y\u001aA]H\u007f\\e\u0019\u0015G;% \u0013FKzO$\u0016\u0014SG";
        objectArray[28] = "\f\u000e4 v\u0007\u001e\rwP\"\u0011\u0005Q\"9.(\u000bQ2=HO]Gp?%KY\u000etP";
        objectArray[29] = "\t'tC^\u001d@0%\u000e9\u056a2}sXI\u001aH/yAZ";
        objectArray[30] = "%\u0005g[Wqw\u001auE:8\u0018^.ZY)rZ+\bA\u0014\"_w[\u0007~&Z%C:";
        objectArray[31] = "3$\"\u0013C\n7!p\u000b~\u000bny<\u0019\u001f\u0006r\u001f*L\u0001\u0006q.*\f\u0006\u000f\t&\u007f\u0002A\u000fd\"{KE`";
        objectArray[32] = "<Q>\u0013hxmA\u007fK\n\u03fcVKdPty?QcQw\u0003";
        objectArray[33] = "\u001db\u0000\u0012\u0015X],\u0001@i\b )K\u001a\n\u0019J-NH\u0012$\u001a(\u0012\u001bTN\u001e-@\u0003i";
        objectArray[34] = "Y@\u0010\u001a.5\u001d\u001fD\u001bM+\nOJ\u00191<\u001d{F\u001e10\u0001OPbr8\u001eGNZ(0\r\u001e+X6o\u001a\u0019\u0013Rq4Y ";
        objectArray[35] = "\rj\u0001\f\u0017I\u000e?L\u0003pJ\n[\u000f\u001a\u0011J\u00049\u000e\u0004\u0014M";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "5J5d\u001b0|]d)| \u000eAdz\u0010uh\u0016?,\u001eJc\u001d;xC,4Fmv|";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl3.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl3.q[n] = clazz = Class.forName(u[n]);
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
        Field field = TextHudElementImpl3.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl3.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl3.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl3.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl3.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl3.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl3.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl3.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl3.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl3.T(942427395019471L, 0L);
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
        Method method = TextHudElementImpl3.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl3.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl3.S(l, l2);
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
                clazz3 = TextHudElementImpl3.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl3.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl3.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl3.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl3.T(942427395019471L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl3.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl3.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl3.T(942427395019471L, 0L);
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
            if (c == '\u00fb' || c == '\u00f4' || c == '\u00fe' || c == '\u00cf') {
                field = TextHudElementImpl3.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f4' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl3.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ec' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextHudElementImpl3.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl3.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl3.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

