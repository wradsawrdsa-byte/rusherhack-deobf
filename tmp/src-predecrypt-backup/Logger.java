/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.logging;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.logging.output.FileOutput;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class Logger
implements ILogger {
    public final List<ILog> outputs;
    private final String method25;
    private final ILogger invoke83;
    private static String[] field357;
    private static final long b;
    private static final String[] d;
    private static final String[] h;
    private static final Map i;
    private static final Object[] m;
    private static final String[] n;

    @Override
    public ILogger getParent() {
        long l = b ^ 0x7937159770CEL;
        return this.invoke83;
    }

    private static /* synthetic */ void lambda$error$2(String object, ILog object2) {
        long l = b ^ 0x331435996868L;
        String string = object;
        object = object2;
        object2 = string;
        object.error((String)object2);
    }

    @Override
    public void info(String object) {
        Object object2;
        block5: {
            block6: {
                long l = b ^ 0x5E37734EDACL;
                String[] stringArray = Logger.field434();
                Logger logger = object3;
                Object object3 = object;
                object = logger;
                try {
                    try {
                        object2 = object;
                        if (stringArray == null) break block5;
                        if (((Logger)object2).invoke83 != null) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw Logger.b(class_1512);
                    }
                    long unused0 = 0x5DC895BF1D2CA0A4L ^ l;
                    Object[] objectArray = new Object[2];
                    objectArray[3 ^ 3] = ((Logger)object).getName();
                    objectArray[5 >> 2] = object3;
                    ((Logger)object).invoke83.info((String)((Object)Logger.d("\u00de", "[%s] %s", (Object)objectArray, (long)-3251279588854597169L, (long)l)));
                    return;
                }
                catch (class_151 class_1513) {
                    throw Logger.b(class_1513);
                }
            }
            object2 = object;
        }
        ((Logger)object2).outputs.forEach(arg_0 -> Logger.lambda$info$0((String)object3, arg_0));
    }

    public Logger(String string, ILogger iLogger, Path object) {
        long l = b ^ 0x6186F678E75BL;
        Logger logger = object2;
        Object object2 = object;
        Object object3 = object = logger;
        object();
        Object object4 = object;
        ((Logger)object4).outputs = new ArrayList<ILog>();
        ((Logger)object3).method25 = string;
        ((Logger)object3).invoke83 = iLogger;
        if (object2 != null) {
            ((Logger)object).outputs.add(new FileOutput((Path)object2));
        }
    }

    @Deprecated
    public void log(String object) {
        Logger logger = object2;
        Object object2 = object;
        object = logger;
    }

    @Override
    public void debug(String object) {
        Object object2;
        long l;
        block8: {
            block9: {
                l = b ^ 0x43763AAE130EL;
                String[] stringArray = Logger.field434();
                Logger logger = object3;
                Object object3 = object;
                object = logger;
                try {
                    try {
                        object2 = object;
                        if (stringArray == null) break block8;
                        if (((Logger)object2).invoke83 != null) {
                        }
                        break block9;
                    }
                    catch (class_151 class_1512) {
                        throw Logger.b(class_1512);
                    }
                    long unused0 = 0x7C92DD128C4D57A3L ^ l;
                    Object[] objectArray = new Object[2];
                    objectArray[3 & 4] = ((Logger)object).getName();
                    objectArray[2 ^ 3] = object3;
                    ((Logger)object).invoke83.debug((String)((Object)Logger.d("\u00de", "[%s] %s", (Object)objectArray, (long)3189503899799979885L, (long)l)));
                    return;
                }
                catch (class_151 class_1513) {
                    throw Logger.b(class_1513);
                }
            }
            object2 = object;
        }
        try {
            ((Logger)object2).outputs.forEach(arg_0 -> Logger.lambda$debug$3((String)object3, arg_0));
            if (Setting.string140()) {
                Logger.d("\u00de", (Object)new String[5], (long)3189146258587201035L, (long)l);
            }
        }
        catch (class_151 class_1514) {
            throw Logger.b(class_1514);
        }
    }

    @Override
    public void warn(String object) {
        long l = b ^ 0x523D11058DA3L;
        Logger logger = object2;
        Object object2 = object;
        object = logger;
        try {
            if (((Logger)object).invoke83 != null) {
                long unused0 = 0x754B6EF1FC6DEC8AL ^ l;
                Object[] objectArray = new Object[2];
                objectArray[5 >> 3] = ((Logger)object).getName();
                objectArray[5 >> 2] = object2;
                ((Logger)object).invoke83.warn((String)((Object)Logger.d("\u00de", "[%s] %s", (Object)objectArray, (long)-5553371896979482176L, (long)l)));
                return;
            }
        }
        catch (class_151 class_1512) {
            throw Logger.b(class_1512);
        }
        ((Logger)object).outputs.forEach(arg_0 -> Logger.lambda$warn$1((String)object2, arg_0));
    }

    public Logger(String object) {
        Logger logger = object2;
        Object object2 = object;
        object = logger;
    }

    private static /* synthetic */ void lambda$info$0(String object, ILog object2) {
        long l = b ^ 0x143EB972CF4L;
        String string = object;
        object = object2;
        object2 = string;
        object.info((String)object2);
    }

    @Override
    public String getName() {
        long l = b ^ 0x4F7F1EE486DDL;
        return this.method25;
    }

    @Override
    public void error(String object) {
        block11: {
            boolean bl;
            block13: {
                block12: {
                    Object object2;
                    String[] stringArray;
                    block9: {
                        block10: {
                            long l = b ^ 0x601E08BECD2CL;
                            stringArray = Logger.field434();
                            Logger logger = object3;
                            Object object3 = object;
                            object = logger;
                            try {
                                try {
                                    object2 = object;
                                    if (stringArray == null) break block9;
                                    if (((Logger)object2).invoke83 != null) {
                                    }
                                    break block10;
                                }
                                catch (class_151 class_1512) {
                                    throw Logger.b(class_1512);
                                }
                                long unused0 = 0x3D0CB11FAC4928D5L ^ l;
                                Object[] objectArray = new Object[2];
                                objectArray[3 ^ 3] = ((Logger)object).getName();
                                objectArray[3 >> 1] = object3;
                                ((Logger)object).invoke83.error((String)((Object)Logger.d("\u00de", "[%s] %s", (Object)objectArray, (long)-981424569126626993L, (long)l)));
                                return;
                            }
                            catch (class_151 class_1513) {
                                throw Logger.b(class_1513);
                            }
                        }
                        object2 = object;
                    }
                    try {
                        try {
                            ((Logger)object2).outputs.forEach(arg_0 -> Logger.lambda$error$2((String)object3, arg_0));
                            if (stringArray != null) break block11;
                            if (!Setting.string87()) break block12;
                        }
                        catch (class_151 class_1514) {
                            throw Logger.b(class_1514);
                        }
                        bl = false;
                        break block13;
                    }
                    catch (class_151 class_1515) {
                        throw Logger.b(class_1515);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    private static /* synthetic */ void lambda$warn$1(String object, ILog object2) {
        long l = b ^ 0x494F6AAA0D78L;
        String string = object;
        object = object2;
        object2 = string;
        object.warn((String)object2);
    }

    public Logger(String string, ILogger iLogger) {
        super(string, iLogger2, null);
        Logger logger = iLogger2;
        ILogger iLogger2 = iLogger;
        iLogger = logger;
    }

    public Logger(String string, Path object) {
        Logger logger = object2;
        Object object2 = object;
        object = logger;
    }

    private static /* synthetic */ void lambda$debug$3(String object, ILog object2) {
        long l = b ^ 0x42DF89C211EEL;
        String string = object;
        object = object2;
        object2 = string;
        object.debug((String)object2);
    }

    public static void field629(String[] stringArray) {
        field357 = stringArray;
    }

    public static String[] field434() {
        return field357;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x1406;
        if (h[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/core/logging/Logger", exception);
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
            Logger.h[n2] = Logger.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Logger.b(n, l);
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
            throw new RuntimeException("org/rusherhack/core/logging/Logger" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Logger.n[n3] != null) {
            return n3;
        }
        Object object = m[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 38;
            case 2 -> 59;
            case 3 -> 47;
            case 4 -> 56;
            case 5 -> 17;
            case 6 -> 23;
            case 7 -> 27;
            case 8 -> 29;
            case 9 -> 45;
            case 10 -> 12;
            case 11 -> 1;
            case 12 -> 35;
            case 13 -> 6;
            case 14 -> 42;
            case 15 -> 57;
            case 16 -> 9;
            case 17 -> 33;
            case 18 -> 50;
            case 19 -> 49;
            case 20 -> 18;
            case 21 -> 26;
            case 22 -> 22;
            case 23 -> 16;
            case 24 -> 58;
            case 25 -> 0;
            case 26 -> 41;
            case 27 -> 11;
            case 28 -> 46;
            case 29 -> 4;
            case 30 -> 51;
            case 31 -> 31;
            case 32 -> 24;
            case 33 -> 14;
            case 34 -> 15;
            case 35 -> 28;
            case 36 -> 39;
            case 37 -> 3;
            case 38 -> 54;
            case 39 -> 40;
            case 40 -> 63;
            case 41 -> 7;
            case 42 -> 2;
            case 43 -> 21;
            case 44 -> 10;
            case 45 -> 8;
            case 46 -> 53;
            case 47 -> 20;
            case 48 -> 25;
            case 49 -> 30;
            case 50 -> 37;
            case 51 -> 48;
            case 52 -> 43;
            case 53 -> 19;
            case 54 -> 55;
            case 55 -> 36;
            case 56 -> 5;
            case 57 -> 34;
            case 58 -> 61;
            case 59 -> 44;
            case 60 -> 13;
            case 61 -> 60;
            case 62 -> 32;
            default -> 52;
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
        Logger.n[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = m;
        m[0] = "\u0017WS[U3\u000bMQ\u0007O'\u001bN\u001a\u0016H4\u001d\u000bX\u001a@!\u0011KS[k)\u001fBQ\u0007";
        objectArray[1] = "*\u001dob/Y_=dm>\u0016\"%wj7_J";
        objectArray[2] = Void.TYPE;
        Logger.n[2] = "java/lang/Void";
        objectArray[3] = "wdz\u007fj~k~x#pj{}32wy}8q>\u007flqxz\u007fQGwq";
        objectArray[4] = "\u0001\u0016@\u0012;:\n\u0019Q]F\"\u0019\u001eX\u0014";
        objectArray[5] = "Ss\u000f\r\fXOi\rQ\u0016L_jF@\u0011_Y/\u001bF\nYUo\u000f\r-HHu\u0001M\u0019";
        objectArray[6] = Boolean.TYPE;
        Logger.n[6] = "java/lang/Boolean";
        objectArray[7] = "=$TXq?!>V\u0004k+1=\u001d\u0015l87x_\u0019d-;8TXJ\u0006=1T\u0013q";
        objectArray[8] = "XS\u0010\u0005Tq-s\u001b\nE>Pk\b\rLw8";
        objectArray[9] = "\\.<\u000b\u0004|B&&Df`E;";
        objectArray[10] = "\"Zdf\u000b[Wzoi\u001a\u00146tdb\u001eNB";
        objectArray[11] = "X|1HMwDf3\u0014WcTex\u0005SkR`\"H^r^ #\u000f\u0011u^`2\tH,`g8\u0002Puta8\u0012ZlCF7\b[nR|\u0014\u0007Lg";
        objectArray[12] = "v\u007f$_vWhw>\u0010>Wr}&W7L2]=P+Wq{ ";
        objectArray[13] = "S\u0007Uve6S\u0007B*i9ILB4i,N=\u0010m9";
        objectArray[14] = "?\u0015\\=O}#\u000f^aUi3\f\u0015pQa5\tO=\\x9INgTd#ITqWm3\u0013H=md1\u001e^atf \u0012O";
        objectArray[15] = "\u0005\u00140. r\u000e\u001b!aA|\u0005\u0010%;";
        objectArray[16] = "gS8>Q-c\u00102a7\u0551\\\u00146}Rh-\u0012\"9IP";
        objectArray[17] = "(C4(@(~\u0001#0}2t\u0016=KG-y\t!pF(m\u0018Zr\u0004+u\u0015#qFcix";
        objectArray[18] = "\u0006Uxvl,P\u0017onQ:F\u0014qoQmB\u0005gnjlG\u0011v\u0015h.D\t{lkl\f\u0015\u0016";
        objectArray[19] = "Fi\u000e\u000f\u001c>\u001d7Y\u0006pl\u0014f?\u0003\u0001tFp\u000eW\bdB\n\u0003\u0007\b`@{\u0005\u0013L{x";
        objectArray[20] = "_\u000b}'{~\u0012K8m\u0000*n@;=q}UA>)`\u0006T\u0004.'{=U\u0001:6\u0000";
        objectArray[21] = "5fea\u0002\u00031%o>d\u03a5\u000e!k\"\u0001F\u007f'\u007ff\u001a~";
        objectArray[22] = "H\u0011.\u0011](\u001eS9\t`?\u001f@=\u001d`i\fA1\t[h\tU rY*\nM-\u000bZhBQ@";
        objectArray[23] = "!\u0016\u0004\u0011*T \u0015\u0014c\u03e6h\"VC\u0001+T~QH\u000f";
        objectArray[24] = "\u0010\u0013\u001fF.U\u0011\u0010\u000f4\u040ci\u0010U\u001b\bhW\u0016PRF\u0015";
        objectArray[25] = "\u0001\bN=`*\u0000\u000b^O\u0526\u0016\u0001NJs&(\u0007K\u0003=[/F\fT\"\",\u0004DHO";
        objectArray[26] = "\u0015X\u0015s#[\u0014[\u0005\u0001\u007f\u001aW\\\u0015}cg\u0015GYdt\\N\u0019\u000em";
        objectArray[27] = "\u0006'wG?%\u0002d}\u0018Y\u01bc=`y\u0004<`Lfm@'X\u0004%l\u001b4!\u0007g$\u0007Y";
        objectArray[28] = "H\u001aQc#\u0010I\u001fErXE\u0015\u001e_{$+H\u001aQc#\u0010I\u001fErX\u0014\u001dZ_)eB\u001b\u000e]\u0012bU\u0019\u0015A)cP\r\u0004:";
        objectArray[29] = "Bf-e\u001crCe=\u0017H#\u0000\\9rJNFd;f\\uGa/w'";
        objectArray[30] = "`S\f#ZW6\u0011\u001b;gS3\u0012\u0004@]R1\u0019\u0019{\\W%\bby\u001eT=\u0005\u001bz\\\u001c!h";
        objectArray[31] = "Hklvq\u0013\u0003lnw\u0010\u0007xlb'aPCmg3p+B(w=k\u0010C-c,\u0010";
        objectArray[32] = "l\u0002eP`_7\\2Y\f\n5\u001b\u0019\\g\u0004RQ1Jp\u001f=\u0004l\ftdk\u0018,Ra\u001dhZdN\f";
        objectArray[33] = "sM'L,urN7>\u0204IwO1OlrvJ%^";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "j'b\u001b\u0001rk$riPNe5&\u0015S</&\u007f\u0013:\u007f:bc\u0000H5);ei";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Logger.a(l, l2);
            object = m[n];
            try {
                if (!(object instanceof String)) break block2;
                Logger.m[n] = clazz = Class.forName(Logger.n[n]);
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
        Field field = Logger.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Logger.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Logger.a(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            String string = Logger.n[n];
            int n2 = string.indexOf(8);
            Class clazz = Logger.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Logger.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Logger.a(clazz3, string2, clazz2)) != null) {
                    Logger.m[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Logger.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Logger.m[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Logger.b(1114196393780570L, 0L);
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
        Method method = Logger.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Logger.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Logger.a(l, l2);
        Object object = m[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = Logger.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = Logger.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Logger.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Logger.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Logger.m[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Logger.b(1114196393780570L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Logger.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Logger.m[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Logger.b(1114196393780570L, 0L);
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
            if (c == 'P' || c == '\u00c5' || c == '\u00ee' || c == 'u') {
                field = Logger.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'P' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c5' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Logger.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a5' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00de' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Logger.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/logging/Logger" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Logger.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Logger.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
}

