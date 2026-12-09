/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.pathing.goals.GoalStrictDirection
 */
package org.rusherhack.client.impl;

import baritone.api.pathing.goals.GoalStrictDirection;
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
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.RusherhackImpl44;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl9 {
    private static int field120;
    private static int field89;
    private static String[] string12;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static void field259() {
        long l = a ^ 0x5EE187FB1FDBL;
        field120 = 3 >> 2;
        String[] stringArray = RusherhackImpl9.field167();
        try {
            field89 = 5 >> 3;
            if (Setting.string140()) {
                RusherhackImpl9.b("\u00eb", (Object)new String[4], (long)5530869069057195439L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl9.a(class_1512);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-6150861985405035019L, 3665146911261745738L, MethodHandles.lookup().lookupClass()).a(100250986674813L);
        long l = a ^ 0x1DC183372588L;
        e = new Object[46];
        f = new String[46];
        RusherhackImpl9.a();
        d = new HashMap(13);
        RusherhackImpl9.b("\u00eb", null, (long)8544132499533809660L, (long)l);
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
        String string = "\u00ff\u00bfa\u0091A\u009cu\u0098\u00dc\u0084\u00eb\u00e0x(j\u0019\u0010\u0013&F\u00c2\u00d4\u00c9\u00e8\u00efI\u00ac0z\u0017\u00b5T2";
        int n2 = "\u00ff\u00bfa\u0091A\u009cu\u0098\u00dc\u0084\u00eb\u00e0x(j\u0019\u0010\u0013&F\u00c2\u00d4\u00c9\u00e8\u00efI\u00ac0z\u0017\u00b5T2".length();
        int n3 = 16;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = RusherhackImpl9.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
                field120 = 3 ^ 3;
                field89 = 2 & 5;
                break;
            }
            n3 = string.charAt(n4);
        }
    }

    public static void field393() {
        long l = a ^ 0x36C9171AF1A8L;
        RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("\u00eb", (long)-6720448385308257911L, (long)l), (long)-6720097645346884351L, (long)l), (long)-6723759327831651422L, (long)l), null, (long)-6720179159504864838L, (long)l);
    }

    public static void field225(int n, int n2) {
        block45: {
            boolean bl;
            block47: {
                block46: {
                    String[] stringArray;
                    block48: {
                        long l;
                        block43: {
                            int n3;
                            int n4;
                            block44: {
                                block42: {
                                    block37: {
                                        block38: {
                                            block39: {
                                                int n5;
                                                block41: {
                                                    Object object;
                                                    block40: {
                                                        block35: {
                                                            l = a ^ 0x3E1C50ED1EC9L;
                                                            stringArray = RusherhackImpl9.field167();
                                                            int n6 = n;
                                                            n = n2;
                                                            n2 = n6;
                                                            try {
                                                                block36: {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                object = n2;
                                                                                if (stringArray != null) break block35;
                                                                                if (object != 2) break block36;
                                                                            }
                                                                            catch (class_151 class_1512) {
                                                                                throw RusherhackImpl9.a(class_1512);
                                                                            }
                                                                            n4 = n;
                                                                            if (stringArray == null) {
                                                                            }
                                                                            break block37;
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw RusherhackImpl9.a(class_1513);
                                                                        }
                                                                        if (n4 == 3 >> 1) break block38;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw RusherhackImpl9.a(class_1514);
                                                                    }
                                                                }
                                                                object = RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("\u00eb", (long)5610679303364509416L, (long)l), (long)5610467119316540000L, (long)l), (long)5610797577213804793L, (long)l), (long)5607317163107169211L, (long)l);
                                                            }
                                                            catch (class_151 class_1515) {
                                                                throw RusherhackImpl9.a(class_1515);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (stringArray != null) break block39;
                                                                            if (object == 0) break block40;
                                                                        }
                                                                        catch (class_151 class_1516) {
                                                                            throw RusherhackImpl9.a(class_1516);
                                                                        }
                                                                        object = n;
                                                                        n5 = field89;
                                                                        if (stringArray != null) break block41;
                                                                    }
                                                                    catch (class_151 class_1517) {
                                                                        throw RusherhackImpl9.a(class_1517);
                                                                    }
                                                                    if (object != n5) break block40;
                                                                }
                                                                catch (class_151 class_1518) {
                                                                    throw RusherhackImpl9.a(class_1518);
                                                                }
                                                                object = n2;
                                                                n5 = field120;
                                                                if (stringArray != null) break block41;
                                                            }
                                                            catch (class_151 class_1519) {
                                                                throw RusherhackImpl9.a(class_1519);
                                                            }
                                                            if (object != n5) break block40;
                                                        }
                                                        catch (class_151 class_15110) {
                                                            throw RusherhackImpl9.a(class_15110);
                                                        }
                                                        return;
                                                    }
                                                    long unused0 = 0x7EC83C6133343E37L ^ l;
                                                    long unused1 = 0x7DC4E25C40D29813L ^ l;
                                                    object = RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("\u00eb", (long)5610679303364509416L, (long)l), (long)5610467119316540000L, (long)l), (long)5607635061373736374L, (long)l), (Object)("tunnel " + n2 + " " + n + " 100"), (long)5607505641996545904L, (long)l);
                                                    field120 = n2;
                                                    n5 = n;
                                                }
                                                field89 = n5;
                                            }
                                            return;
                                        }
                                        n4 = RusherhackImpl44.string72.method35() ? 1 : 0;
                                    }
                                    try {
                                        if (stringArray != null) break block42;
                                        if (n4 != 0) {
                                        }
                                        break block43;
                                    }
                                    catch (class_151 class_15111) {
                                        throw RusherhackImpl9.a(class_15111);
                                    }
                                    n4 = field89;
                                }
                                try {
                                    try {
                                        n3 = 3 >> 1;
                                        if (stringArray != null) break block44;
                                        if (n4 == n3) {
                                        }
                                        break block43;
                                    }
                                    catch (class_151 class_15112) {
                                        throw RusherhackImpl9.a(class_15112);
                                    }
                                    n4 = field120;
                                    n3 = 2;
                                }
                                catch (class_151 class_15113) {
                                    throw RusherhackImpl9.a(class_15113);
                                }
                            }
                            if (n4 == n3) break block48;
                        }
                        GoalStrictDirection goalStrictDirection = new GoalStrictDirection(Globals.mc.field_1724.method_24515(), Globals.mc.field_1724.method_5735());
                        RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("j", (Object)RusherhackImpl9.b("\u00eb", (long)5610679303364509416L, (long)l), (long)5610467119316540000L, (long)l), (long)5607368936398513347L, (long)l), (Object)goalStrictDirection, (long)5607882868505519456L, (long)l);
                        field120 = 2;
                        field89 = 3 & 5;
                    }
                    try {
                        try {
                            if (stringArray == null) break block45;
                            if (!Setting.string140()) break block46;
                        }
                        catch (class_151 class_15114) {
                            throw RusherhackImpl9.a(class_15114);
                        }
                        bl = false;
                        break block47;
                    }
                    catch (class_151 class_15115) {
                        throw RusherhackImpl9.a(class_15115);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public static void T(String[] stringArray) {
        string12 = stringArray;
    }

    public static String[] field167() {
        return string12;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5E62;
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
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl9", exception);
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
            RusherhackImpl9.c[n2] = RusherhackImpl9.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl9.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl9" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 13;
            case 1 -> 29;
            case 2 -> 4;
            case 3 -> 58;
            case 4 -> 20;
            case 5 -> 40;
            case 6 -> 59;
            case 7 -> 0;
            case 8 -> 31;
            case 9 -> 55;
            case 10 -> 25;
            case 11 -> 36;
            case 12 -> 48;
            case 13 -> 23;
            case 14 -> 60;
            case 15 -> 44;
            case 16 -> 28;
            case 17 -> 63;
            case 18 -> 54;
            case 19 -> 38;
            case 20 -> 43;
            case 21 -> 16;
            case 22 -> 18;
            case 23 -> 32;
            case 24 -> 51;
            case 25 -> 35;
            case 26 -> 62;
            case 27 -> 24;
            case 28 -> 39;
            case 29 -> 37;
            case 30 -> 46;
            case 31 -> 61;
            case 32 -> 2;
            case 33 -> 30;
            case 34 -> 34;
            case 35 -> 1;
            case 36 -> 42;
            case 37 -> 7;
            case 38 -> 21;
            case 39 -> 22;
            case 40 -> 12;
            case 41 -> 8;
            case 42 -> 11;
            case 43 -> 47;
            case 44 -> 14;
            case 45 -> 5;
            case 46 -> 9;
            case 47 -> 56;
            case 48 -> 50;
            case 49 -> 19;
            case 50 -> 26;
            case 51 -> 3;
            case 52 -> 33;
            case 53 -> 10;
            case 54 -> 27;
            case 55 -> 45;
            case 56 -> 15;
            case 57 -> 6;
            case 58 -> 49;
            case 59 -> 17;
            case 60 -> 41;
            case 61 -> 57;
            case 62 -> 52;
            default -> 53;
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
        RusherhackImpl9.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = ";P\u0010\u001aEz'J\u0012F_n7IYWX}1\f\u0004QC{=L\u0010\u001adj V\u001eZP";
        objectArray[1] = Boolean.TYPE;
        RusherhackImpl9.f[1] = "java/lang/Boolean";
        objectArray[2] = "h[5Rxwd_iZ|q$x&IeleT\"z\\Q";
        objectArray[3] = "Oj'\u0014 \u0013Cn{\u001c$\u0015\u0003B\u0017\u001c&\u0015Yd;\u0018\u0004\u000eB}<\u00191\u000e";
        objectArray[4] = "+<C\u0012t=+<TNx21wTPx'6\u0006\u0000\b/";
        objectArray[5] = "\u007fnA\u0017C+\u007fnVKO$e%VUO1bT\u0007\n\u001dz";
        objectArray[6] = "\u0001o_|h\u0013\rk\u0003tl\u0015MGotn\u0015\u0017aCp";
        objectArray[7] = "JMe!APFI9)EV\u0006\\e'VZ[_9\u0001wJA@s-GoZCt-FL";
        objectArray[8] = "@\u0006;%,s\\\u001c9y6gL\u001frh2oJ\u001a(%7k_\u0018r\u01f8";
        objectArray[9] = "\r1PcC\u000e\r1G?O\u0001\u0017zG!O\u0014\u0010\u000b\u0016~\u001bW";
        objectArray[10] = "\u00101T\u000e\u007ff\u00101CRsi\nzCLs|\r\u000b\u0013\u0011\"";
        objectArray[11] = "KJ8L>mGNdD:k\u0007[8J)gZXdl\twZ_%H\rmHG\u001aW%aLX9";
        objectArray[12] = ";ooJ#q7k3B'ww~|W?w7i3D8\u007f5}3d8\u007f5";
        objectArray[13] = Void.TYPE;
        RusherhackImpl9.f[13] = "java/lang/Void";
        objectArray[14] = "Sg\u0000^,\u001eO}\u0002\u00026\n_~I\u00132\u0002Y{\u0013^7\u0006LyI\u016b";
        objectArray[15] = Integer.TYPE;
        RusherhackImpl9.f[15] = "java/lang/Integer";
        objectArray[16] = ".\u0011P\u0013HM\"\u0015\f\u001bLKb\u0013M\u0017QC\"\u0014\f\u0017]L-\u0017G\b\u0012k\u000f\u001fO\u0017]L(=C\u0014]E)\u0002";
        objectArray[17] = "]>^T8e]>I\b4jGuI\u00164\u007f@\u0004\u001bOd";
        objectArray[18] = "Jb\u0000\u0014<\"?B\u000b\u001b-mBZ\u0018\u001c$$*";
        objectArray[19] = "<\u0019&v\u000497\u001679y!$\u0011>p";
        objectArray[20] = "\u0013Rn`\u0010X\u000fHl<\nL\u001fK'-\u000eD\u0019N}`\u0003]\u0015\u000eN\"\rO\u001dLz";
        objectArray[21] = "\u007fx\u001d#\u0007\\cb\u001f\u007f\u001dHsaTn\u0019@ud\u000e#\u001cD`fT\u03c8";
        objectArray[22] = "nU\u0002G~Q\u001bu\tHo\u001efm\u001aOfW\u000e";
        objectArray[23] = "g]\u0004\u0015)PlR\u0015ZH^gY\u0011\u0000";
        objectArray[24] = "\tBf\u001cD5Q\u0019=c\u0575\\\u0001I|\f\n`SJ>\u0006t";
        objectArray[25] = ";`\u001d+x,}z\u0007$F|om.:!mc}\u001b:F)x|\u0007~%)8|\u000e@";
        objectArray[26] = "\u0010H\u00148U|\u0012K\u001fmngF\u000b\u001e1\u0002U\u0011KCoS\u0002\u0017N\u0018?\u0015|Q\bGmn";
        objectArray[27] = "V\u000fW\u0013\u0018\u0001VRC\u000b`\u0017\u0007\u001ed\u001c\u0001\u001c\u0006\u000fT9\u001a\u001f\u0001\u000fU\u001a`E\b^T^\u0005\u0015\r\u0002Aa";
        objectArray[28] = "ln,|=|l.,u\u0003p;h\u0019wbz?n0Gje7h&kn\u001fjy8\u007f{fj$,g\u0003";
        objectArray[29] = "\u0013yvRrn\\xvG\u001b.N9\tRr1#u+_}(\u001c4/I$U\u0012\u007f/Vt0\u0018=,Y\u001b";
        objectArray[30] = "+PfgMBmV6gu\u0292\u0016\u0011ns\u001aB*Cm1\u0010<";
        objectArray[31] = "\u0004;\u001c`L)\u00068\u00175w2Rx\u0016i\u001b\u0000\u0002;M3wiZ`\b\u007f\u00187\u00064\u000f\u000e";
        objectArray[32] = "j\u001edE4J?J\"X\u000f\u001e4\u001d<UXIjJd94O?\u001ecG6L4K";
        objectArray[33] = "DL\\kuM\u000bM\\~\u001c\r\u0019\f#ku\u0012=\u0016\u0000Tu\n\u0014p\\av\u0010\tO\u001de`ItAVe\u007f\u0019\u0011K\u0014fpv";
        objectArray[34] = "ak,S%\u0003o~>\u0013U5Pz1S'T*/m\f>ia.=\b:\fkl>\u0007U";
        objectArray[35] = "O\u0014\rxVGA\u0001\u001f8&\u010b~\u0002\u000f,\u001dA\u0013\u0017\u0007\u007fM";
        objectArray[36] = "9G\u0013{@\u001c9\u001a\u0007c8\nhV!n]\u0000lL\u0006LQ\u0003lE\u0007s8\u000fbI\thH\u000ejZ\u000e\t";
        objectArray[37] = "|f'\u001ci3rs5\\\u00190Mrb^(:q`bZ{Y&$%\u0015ze4$!F\u0019";
        objectArray[38] = "\u0001(ha_NYs3\u001e\u018b'\t#rq\u0011\u001b[ 0{o\u0016\n#nq\n\u001cH a\u001e";
        objectArray[39] = ".U'R1\u0010 @5\u0012A\u01d7\u001fD:R3Ge\u0011f\r*z";
        objectArray[40] = "\u0013z\u001a\u001c^\u0005\u0013'\u000e\u0004&\u0013Bk(\u0013]\u0000Hr,\tO\u0018wm\u0004\u0005K\u0007T\u0017SR\u0016\u001bF,\u001cS\u0016\u000e/";
        objectArray[41] = "\u0019\u001a#:\bNI\u001f\u007f/7J_1t<VUIx&)HDZDt*\nN$";
        objectArray[42] = "H\u00023\u001bryI\n \u001c\u0013dR\b;\u0005od\"\t4\u001cl0NX*\u0007v\t\u001b\f/\u0017m5I\u000fm\u001d\u0013";
        objectArray[43] = "\u0005k\u0007\u0003J5Sk\u0014Y$;\u0003\nBW\u0018\"S0\u0017\u0003^?";
        objectArray[44] = "K;=+Z\u001dE./k*\u0123z-?\u007f\u0011\u001b\u001787,A";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "\u0011\u0011\nE|\u0010\u0019\u0005P\b\u001a\u02a8|\\IUqY\u0002\u001aO\u0005q";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl9.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl9.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RusherhackImpl9.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl9.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl9.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl9.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl9.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl9.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl9.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl9.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl9.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl9.b(1646267166085463L, 0L);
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
        Method method = RusherhackImpl9.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl9.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl9.a(l, l2);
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
                clazz3 = RusherhackImpl9.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl9.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl9.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl9.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl9.b(1646267166085463L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl9.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl9.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl9.b(1646267166085463L, 0L);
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
            if (c == 'l' || c == 'r' || c == 'e' || c == '\u00ef') {
                field = RusherhackImpl9.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'l' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl9.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'j' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00eb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl9.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl9" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl9.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl9.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

