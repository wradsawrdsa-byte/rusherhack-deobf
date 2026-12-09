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
import net.minecraft.class_1799;
import net.minecraft.class_2371;
import net.minecraft.class_3545;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$143;
import org.rusherhack.client.impl.ExtraCraft;
import org.rusherhack.client.field479;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class ModuleCommand$7
extends ModuleCommand {
    private Rusherhack$143 field170;
    public final /* synthetic */ ExtraCraft string91;
    private static final long d = RusherhackImpl47.a(2226496042642287088L, -1220462139870189747L, MethodHandles.lookup().lookupClass()).a(11908431519385L);
    private static final String[] m;
    private static final String[] n;
    private static final Map o;
    private static final Object[] p;
    private static final String[] q;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field351(EventUpdate object) {
        block5: {
            block4: {
                long l = d ^ 0x1B17EEE4D610L;
                int n = RusherhackImpl33.field535();
                ModuleCommand$7 c_C6CFD9 = object2;
                Object object2 = object;
                object = c_C6CFD9;
                try {
                    Object object3;
                    try {
                        object3 = object;
                        if (n == 0) break block4;
                        if (((ModuleCommand$7)object3).field170 == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ModuleCommand$7.e(class_1512);
                    }
                    Globals.mc.method_1507(((ModuleCommand$7)object).field170);
                    object3 = object;
                }
                catch (class_151 class_1513) {
                    throw ModuleCommand$7.e(class_1513);
                }
            }
            ((ModuleCommand$7)object3).field170 = null;
            field479.invoke132.unsubscribe(object);
        }
    }

    public ModuleCommand$7(ExtraCraft module_1091C1, IModule iFeature) {
        super((IModule)iFeature2);
        long l = d ^ 0x486D07788F1EL;
        ModuleCommand$7 c_C6CFD9 = iFeature2;
        IFeature iFeature2 = iFeature;
        iFeature = c_C6CFD9;
        ((ModuleCommand$7)iFeature).string91 = module_1091C1;
        ((ModuleCommand$7)iFeature).field170 = null;
        String[] stringArray = new String[3 >> 1];
        long unused0 = 0xE4BA3343F9FEE78L ^ l;
        stringArray[3 & 4] = Timer.$("8])Q:]");
        iFeature.addAliases(stringArray);
    }

    @CommandExecutor(subCommand={"get"})
    @CommandExecutor$Argument(value={"recipe name"})
    private String field505(String object) {
        Object object2;
        Object object3;
        long l;
        block4: {
            block5: {
                l = d ^ 0x3B087154403EL;
                int n = RusherhackImpl33.field192();
                ModuleCommand$7 c_C6CFD9 = object3;
                object3 = object;
                object = c_C6CFD9;
                object2 = object3 = ((ModuleCommand$7)object).string91.string30.get(object3);
                try {
                    try {
                        if (n != 0) break block4;
                        if (object2 != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw ModuleCommand$7.e(class_1512);
                    }
                    long unused0 = 0x253A0DD18F231F50L ^ l;
                    return "Recipe not found";
                }
                catch (class_151 class_1513) {
                    throw ModuleCommand$7.e(class_1513);
                }
            }
            object2 = object3;
        }
        object3 = ModuleCommand$7.d("\u00d9", (Object)ModuleCommand$7.d("V", object2, (long)3808840690764726924L, (long)l), (int)3, (int)3, (long)3806979118730251646L, (long)l);
        long unused1 = 0x293FC22854EA7637L ^ l;
        Object object4 = object;
        ((ModuleCommand$7)object4).field170 = new Rusherhack$143((class_3545<class_2371<class_1799>, class_1799>)object3);
        field479.invoke132.subscribe(object);
        return Timer.$("Ogeyes eetige");
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        p = new Object[39];
        q = new String[39];
        ModuleCommand$7.h();
        o = new HashMap(13);
        long l = d ^ 0x123BCC4E6735L;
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
        String string = "\u00ff\u0000Ne\u00c4\u009ey\u00bb\u00ecQ\u00e8`\u00cb\u008eB\u00a3(\u00b5\u00eeou\u0092\u00d0V\u001e\u00f4\u00db]{\u00a8\n\u0005\u0015e\u0010\u00e1\u00ce\u00b1\u00e1\u00b6nU\u00d1\u00ba\u0018\u00e4'\u008b<E\u00c9\u00f0\u00e8#\u00d8\u0092\u0011 \u009f\u00f5\u00af\u00a1\u00e7P\u008b-W\u00be\u00b0\u00b2U/\u00fe\t1\u00db\u00ceD0v\u00a5\u001e\u0089c\u0090\u00a6r\u00c3\u00ac\\";
        int n2 = "\u00ff\u0000Ne\u00c4\u009ey\u00bb\u00ecQ\u00e8`\u00cb\u008eB\u00a3(\u00b5\u00eeou\u0092\u00d0V\u001e\u00f4\u00db]{\u00a8\n\u0005\u0015e\u0010\u00e1\u00ce\u00b1\u00e1\u00b6nU\u00d1\u00ba\u0018\u00e4'\u008b<E\u00c9\u00f0\u00e8#\u00d8\u0092\u0011 \u009f\u00f5\u00af\u00a1\u00e7P\u008b-W\u00be\u00b0\u00b2U/\u00fe\t1\u00db\u00ceD0v\u00a5\u001e\u0089c\u0090\u00a6r\u00c3\u00ac\\".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = ModuleCommand$7.d(byArray3).intern();
            if ((n4 += n3) >= n2) {
                m = stringArray;
                ModuleCommand$7.n = new String[3];
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }

    private static String d(byte[] byArray) {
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4DBA;
        if (ModuleCommand$7.n[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])o.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$7", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = m[n2].getBytes("ISO-8859-1");
            ModuleCommand$7.n[n2] = ModuleCommand$7.d(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return ModuleCommand$7.n[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ModuleCommand$7.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (q[n3] != null) {
            return n3;
        }
        Object object = p[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 14;
            case 1 -> 8;
            case 2 -> 10;
            case 3 -> 35;
            case 4 -> 26;
            case 5 -> 56;
            case 6 -> 2;
            case 7 -> 7;
            case 8 -> 63;
            case 9 -> 59;
            case 10 -> 37;
            case 11 -> 41;
            case 12 -> 36;
            case 13 -> 11;
            case 14 -> 23;
            case 15 -> 57;
            case 16 -> 62;
            case 17 -> 15;
            case 18 -> 45;
            case 19 -> 19;
            case 20 -> 32;
            case 21 -> 0;
            case 22 -> 58;
            case 23 -> 6;
            case 24 -> 46;
            case 25 -> 16;
            case 26 -> 34;
            case 27 -> 51;
            case 28 -> 5;
            case 29 -> 24;
            case 30 -> 33;
            case 31 -> 39;
            case 32 -> 17;
            case 33 -> 20;
            case 34 -> 21;
            case 35 -> 12;
            case 36 -> 47;
            case 37 -> 9;
            case 38 -> 22;
            case 39 -> 3;
            case 40 -> 60;
            case 41 -> 55;
            case 42 -> 18;
            case 43 -> 44;
            case 44 -> 50;
            case 45 -> 25;
            case 46 -> 53;
            case 47 -> 49;
            case 48 -> 31;
            case 49 -> 42;
            case 50 -> 48;
            case 51 -> 4;
            case 52 -> 40;
            case 53 -> 54;
            case 54 -> 38;
            case 55 -> 52;
            case 56 -> 43;
            case 57 -> 61;
            case 58 -> 1;
            case 59 -> 29;
            case 60 -> 13;
            case 61 -> 28;
            case 62 -> 30;
            default -> 27;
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
        ModuleCommand$7.q[n3] = new String(cArray);
        return n3;
    }

    private static void h() {
        Object[] objectArray = p;
        p[0] = "\u007feF\t\bnc\u007fDU\u0012zs|\u000fD\u0016ruyU\t\u0013v`{\u000f\u035b";
        objectArray[1] = Integer.TYPE;
        ModuleCommand$7.q[1] = "java/lang/Integer";
        objectArray[2] = "G7sj5\u000b[-q6/\u001fK.:'+\u0017M+`j.\u0013X):\u0112";
        objectArray[3] = ")G=D\u0005`5]?\u0018\u001ft%^t\t\u001b|#[.D\u001ex6Yt\u03cb";
        objectArray[4] = ";\u001cj@\u0015\u0011;\u001c}\u001c\u0019\u001e!W}\u0002\u0019\u000b&&-_H";
        objectArray[5] = "\r\u0019HMM1\r\u0019_\u0011A>\u0017R_\u000fA+\u0010#\bP\u0017";
        objectArray[6] = Void.TYPE;
        ModuleCommand$7.q[6] = "java/lang/Void";
        objectArray[7] = "\b\u0001\u00050{}\u0014\u001b\u0007lai\u0004\u0018L}fz\u0002]\u0007hlf\u0013]'hlf\u00131\u0017m";
        objectArray[8] = "_k%pI@Td4?(N_o0e";
        objectArray[9] = ">\u0003O{Hb>\u0003X'Dm$HX9Dx#9\n`\u0014";
        objectArray[10] = "9p,\u0016|]%j.JfI5ie[bA3l?\u0016oX?,\fTaJ7n8";
        objectArray[11] = "V0|dl\"J*~8v6Z)5)r>\\,od\u0441";
        objectArray[12] = "ba\f&\u000f\u0003~{\u000ez\u0015\u0017nxEk\u0012\u0004h=\bg\u0010\u001bl}\u000f&<\u0014~g\u0019i\u001e\u0002N|\u0006e\u001c\u0018i";
        objectArray[13] = "1l.T\u0011$DL%[\u0000k9T6\\\t\"Q";
        objectArray[14] = "\u0001d\nRW0\u001d~\b\u000eM$\r}C\u001fJ7\u000b8\u0018\bL)\u001d89\u0015H \u001c";
        objectArray[15] = "`E\tb{KkJ\u0018-\u0006SxM\u0011d";
        objectArray[16] = "\u0018zYR\u0003\u0005\u0006rC\u001de\u0011\u0001sbR]";
        objectArray[17] = "\"%l@JY>?n\u001cPM.<%\rTE(9\u007f@QA=;%\u055b";
        objectArray[18] = "\u007f\\~05\u0013cF|l/\u0007sE7}(\u0014u\u0000zq*\u000bq@}0\"\u001esKij.\t~]7Z.\u0015`Om}/#hM|n3\u000f\u007f@";
        objectArray[19] = "*b E\u000fl*b7\u0019\u0003c0)7\u0007\u0003v7Xl\\Z3";
        objectArray[20] = "](%l\u0012&](20\u001e)Gc2.\u001e<@\u0012`zI\u007f";
        objectArray[21] = "T&hG)MT&\u007f\u001b%BNm\u007f\u0005%WI\u001c/\\p\u0011";
        objectArray[22] = "`_i({GoPx\u0015\u04c8w5\u000ea/c\u001c<]\u007fp\u0005";
        objectArray[23] = "O6A8vSNjTd\u0011W\u000ff@bkM\u0018a;4wB\nlEj(T\u0003\f\u0007fcTIe\\s+Fr";
        objectArray[24] = "}NO\\\u001fg<CX\u001a}4!Ax\u0001\u001c46@JeLc\"_\u000fXBawB1Y\u0012/5\u0016X\u0002\u0007g'-";
        objectArray[25] = "8+l\u0005ZK#1oS<\u001a?6\u001e\u0002Z\u001b**`\\\u0005\r#J#YR\r24}\u0006D\u0004R";
        objectArray[26] = "qMDfT\u00016\f\u001f=0\u01c7H\b\u001cn_\u0004rP\u0011hU";
        objectArray[27] = "9Jz=PG~\u000b!f4\u03dd\u0000^qbKO8L#2\u000f";
        objectArray[28] = "\u00137Cg\u0013$\u001f1\u0000c*ix'Ca\u00164\u0000'O8\u0016E\u00112\u0005g[=\u0011>\\g*";
        objectArray[29] = "vT_\u001e: y[N#\u0194\u0010#\u0005W\u0019\"{*VIFD";
        objectArray[30] = "J&\nS*fXtZ\u0017@\u01de!}U^z8\u001ffO],";
        objectArray[31] = "B\u000f\u0014i\f=UZ\u0015g`/I\u0000\fPYu\u0015^tjX P\u001e\u0004hZ+Oe";
        objectArray[32] = ">,H'{.4o\u001a&\u0000{hn\u0010~lI</H&\u0000\"?v\u001e\u007f\u007fu\u007f#M\u0019<qwjKpgd?xp";
        objectArray[33] = "2dk:9k38~f^ii%la%\u007fu?{f^)i0ik w6&`\u000bb{}&*b9n54\u0011";
        objectArray[34] = "\u0002J}7\u0016XE\u000b&lrW;\u000b?9\u0000U@M}gC:\u0005M($\u001dAC\u000fvgr";
        objectArray[35] = "\u0011M*yRC\u0014Ea~#\u0017E}*9\u001bLUM zIM";
        objectArray[36] = "\u0001\u0012t8\u0016\u001fG\u001ehzn\u0566>^+;_GA_w.\u0003";
        objectArray[37] = "y7\u0018r\"_keH6H\u0252\u0012k\u001ei6\u001cbi\u001cb)g+9^7.\f\"j@hH^-~\u001ck#W~`C\r%\u0017qj\u001a|%\fv{&";
        Object[] objectArray2 = objectArray;
        objectArray[38] = ":\u0018c)F\u001e)\u0017}y,\u0002S@|}\u0010_+@p$\u0010.:U:{]V:Yc{,";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ModuleCommand$7.C(l, l2);
            object = p[n];
            try {
                if (!(object instanceof String)) break block2;
                ModuleCommand$7.p[n] = clazz = Class.forName(q[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = ModuleCommand$7.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ModuleCommand$7.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = ModuleCommand$7.C(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            String string = q[n];
            int n2 = string.indexOf(8);
            Class clazz = ModuleCommand$7.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ModuleCommand$7.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ModuleCommand$7.o(clazz3, string2, clazz2)) != null) {
                    ModuleCommand$7.p[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ModuleCommand$7.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ModuleCommand$7.p[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ModuleCommand$7.D(573916274161846L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ModuleCommand$7.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ModuleCommand$7.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = ModuleCommand$7.C(l, l2);
        Object object = p[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = q[n];
                int n3 = string2.indexOf(8);
                clazz3 = ModuleCommand$7.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ModuleCommand$7.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ModuleCommand$7.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        ModuleCommand$7.p[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ModuleCommand$7.D(573916274161846L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ModuleCommand$7.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ModuleCommand$7.p[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ModuleCommand$7.D(573916274161846L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ca' || c == 'o' || c == '\u00f1' || c == '\u00f8') {
                field = ModuleCommand$7.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ca' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ModuleCommand$7.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'V' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ModuleCommand$7.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ModuleCommand$7" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ModuleCommand$7.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ModuleCommand$7.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

