/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import com.jagrosh.discordipc.IPCClient;
import com.jagrosh.discordipc.IPCListener;
import com.jagrosh.discordipc.entities.Packet;
import com.jagrosh.discordipc.entities.User;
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
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$109
implements IPCListener {
    private static final long a = RusherhackImpl47.a(6632420149269764358L, -2949282158423427161L, MethodHandles.lookup().lookupClass()).a(93481116388880L);
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    @Override
    public void onPacketReceived(IPCClient iPCClient, Packet object) {
        Rusherhack$109 c_A1E5D1 = object2;
        Object object2 = object;
        object = c_A1E5D1;
    }

    @Override
    public void onActivityJoin(IPCClient iPCClient, String object) {
        Rusherhack$109 c_A1E5D1 = object2;
        Object object2 = object;
        object = c_A1E5D1;
    }

    @Override
    public void onPacketSent(IPCClient iPCClient, Packet object) {
        Rusherhack$109 c_A1E5D1 = object2;
        Object object2 = object;
        object = c_A1E5D1;
    }

    @Override
    public void onDisconnect(IPCClient iPCClient, Throwable object) {
        long l = a ^ 0x65840A2C4C3AL;
        Rusherhack$109 c_A1E5D1 = object2;
        Object object2 = object;
        object = c_A1E5D1;
        long unused0 = 0x4E147F5D93FFB1FCL ^ l;
        Rusherhack$109.b("\u00dd", (Object)Rusherhack$109.b("\u00dd", (Object)Rusherhack$109.b("T", (long)-1929673868305893680L, (long)l), (long)-1929368554355414260L, (long)l), (Object)Rusherhack$109.b("T", (long)-1928023469439643468L, (long)l), (Object)Rusherhack$109.b("\u00ea", "<enc:62ca9413>", (long)-1929619490417588068L, (long)l), (long)-1929242793237079786L, (long)l);
    }

    @Override
    public void onReady(IPCClient object) {
        long l = a ^ 0x4D6F800228D4L;
        Rusherhack$109 c_A1E5D1 = object2;
        Object object2 = object;
        object = c_A1E5D1;
        Rusherhack$109.b("\u00dd", (Object)object2, (Object)Rusherhack$109.b("\u00dd", (Object)Rusherhack$109.b("T", (long)-9092513324248041622L, (long)l), (long)-9092556997161966889L, (long)l), (long)-9090809643899538879L, (long)l);
        long unused0 = 0x258767A7DBE2578EL ^ l;
        Rusherhack$109.b("\u00dd", (Object)Rusherhack$109.b("\u00dd", (Object)Rusherhack$109.b("T", (long)-9091004869712833986L, (long)l), (long)-9090611032124534814L, (long)l), (Object)Rusherhack$109.b("T", (long)-9091076469507658334L, (long)l), (Object)("Discord Rich Presence established: " + (String)((Object)Rusherhack$109.b("\u00dd", (Object)Rusherhack$109.b("\u00dd", (Object)object2, (long)-9090790823005052141L, (long)l), (long)-9090686124868832057L, (long)l))), (long)-9090556473310609928L, (long)l);
    }

    @Override
    public void onClose(IPCClient iPCClient, JsonObject object) {
        Rusherhack$109 c_A1E5D1 = c_A1E5D12;
        Rusherhack$109 c_A1E5D12 = object;
        object = c_A1E5D1;
    }

    @Override
    public void onActivityJoinRequest(IPCClient iPCClient, String string, User object) {
        Rusherhack$109 c_A1E5D1 = object2;
        Object object2 = object;
        object = c_A1E5D1;
    }

    @Override
    public void onActivitySpectate(IPCClient iPCClient, String object) {
        Rusherhack$109 c_A1E5D1 = object2;
        Object object2 = object;
        object = c_A1E5D1;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[24];
        f = new String[24];
        Rusherhack$109.a();
        d = new HashMap(13);
        long l = a ^ 0x5D94E791E2D3L;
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
        String string = "o\u0082FJ\u00b5\u008ao\u00f4\u00c4T\u0090\u00b2\u00bc#;\u00d2\u0015\u00b1\u00f5\u009a\u00b8\u0088\u00a6`\u00a7\u00fd\u008c\u00f1e4\u007f\u00c4\u009e\u0098\u009e\u001e\u00df\u00ce\u00d1U\u00aad;\u00c4\u0017w\u000b\u00b4(\u00be*\u00fa\u0089\u00c4+\u0014)\u00c8\u0083\u00a4\u00d1\u00fbm\u00b98\u001a\u0015@\u00c1^\u0007'\u00f0\u0014p\u0012\u0089\u00bd*-P\u00eb7\u00fe\u00e9+\u0007\u00963\t\u000b\u00c1\tB\u00b1l\u00f5\u000615K\u0095\u00fa\u00f9\u00b1\u00e2o\u001fxS}\u001f\u00e6\u00c5\u001a}\u00dfjW\u001dK";
        int n2 = "o\u0082FJ\u00b5\u008ao\u00f4\u00c4T\u0090\u00b2\u00bc#;\u00d2\u0015\u00b1\u00f5\u009a\u00b8\u0088\u00a6`\u00a7\u00fd\u008c\u00f1e4\u007f\u00c4\u009e\u0098\u009e\u001e\u00df\u00ce\u00d1U\u00aad;\u00c4\u0017w\u000b\u00b4(\u00be*\u00fa\u0089\u00c4+\u0014)\u00c8\u0083\u00a4\u00d1\u00fbm\u00b98\u001a\u0015@\u00c1^\u0007'\u00f0\u0014p\u0012\u0089\u00bd*-P\u00eb7\u00fe\u00e9+\u0007\u00963\t\u000b\u00c1\tB\u00b1l\u00f5\u000615K\u0095\u00fa\u00f9\u00b1\u00e2o\u001fxS}\u001f\u00e6\u00c5\u001a}\u00dfjW\u001dK".length();
        int n3 = 64;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$109.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                b = stringArray;
                c = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x47C4;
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
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$109", exception);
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
            Rusherhack$109.c[n2] = Rusherhack$109.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$109.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$109" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 28;
            case 1 -> 54;
            case 2 -> 29;
            case 3 -> 42;
            case 4 -> 21;
            case 5 -> 36;
            case 6 -> 46;
            case 7 -> 16;
            case 8 -> 22;
            case 9 -> 48;
            case 10 -> 10;
            case 11 -> 53;
            case 12 -> 18;
            case 13 -> 5;
            case 14 -> 27;
            case 15 -> 52;
            case 16 -> 1;
            case 17 -> 32;
            case 18 -> 15;
            case 19 -> 0;
            case 20 -> 63;
            case 21 -> 7;
            case 22 -> 24;
            case 23 -> 61;
            case 24 -> 50;
            case 25 -> 39;
            case 26 -> 49;
            case 27 -> 43;
            case 28 -> 3;
            case 29 -> 9;
            case 30 -> 8;
            case 31 -> 2;
            case 32 -> 55;
            case 33 -> 13;
            case 34 -> 41;
            case 35 -> 47;
            case 36 -> 30;
            case 37 -> 45;
            case 38 -> 33;
            case 39 -> 12;
            case 40 -> 23;
            case 41 -> 4;
            case 42 -> 38;
            case 43 -> 31;
            case 44 -> 56;
            case 45 -> 11;
            case 46 -> 34;
            case 47 -> 19;
            case 48 -> 26;
            case 49 -> 25;
            case 50 -> 14;
            case 51 -> 6;
            case 52 -> 62;
            case 53 -> 17;
            case 54 -> 59;
            case 55 -> 44;
            case 56 -> 37;
            case 57 -> 20;
            case 58 -> 40;
            case 59 -> 57;
            case 60 -> 60;
            case 61 -> 35;
            case 62 -> 58;
            default -> 51;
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
        Rusherhack$109.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "\u0010. \u001fG1\u00143\"BE~\u0017(>RB\"\u0017(=R\u00035\u001d5$ED5\u0000o\u0018BH\"";
        objectArray[1] = "\u0004\u0016#\u0017\u001d]\u000f\u00192X`E\u001c\u001e;\u0011";
        objectArray[2] = "g\u000ed%[7{\u0014fyA#k\u0017-hE+m\u0012w%\u0476";
        objectArray[3] = "\b\r0]x(\u0014\u00172\u0001b<\u0004\u0014y\u0010f4\u0002\u0011#]c0\u0017\u0013y\u02d8";
        objectArray[4] = "k\u00003\u0004w\fo\u001d1YuCl\u0006-Ir\u001fl\u0006.I3$X,\u001dFt\bf\u001b";
        objectArray[5] = "\u000f$\u0012Pf0\u000b9\u0010\rd\u007f\b\"\f\u001dc#\b\"\u000f\u001d\"4\u0002?\u0016\ne4\u001fe-\u0017o9<9\u001a\ri?\u000f.";
        objectArray[6] = Void.TYPE;
        Rusherhack$109.f[6] = "java/lang/Void";
        objectArray[7] = "\u00060`3E\u0003\u0002-bnGL\u00016~~@\u0010\u00016}~\u0001\u0007\u000b+diF\u0007\u0016q_tL\n5-hnJ\f\u0006:)_Z\u000b\t;ho";
        objectArray[8] = "~gZ\"v\u001fb}X~l\u000br~\u0013oh\u0003t{I\"m\u0007ay\u0013\u0371";
        objectArray[9] = "MSLDR4QIN\u0018H AJ\u0005\tL(GO_DA1K\u000fX\u0013S5GL\u0005#n.VHM\u0003C VHD\u0004m L@L\u000fR";
        objectArray[10] = "\u001dQ\tJ/<\u0001K\u000b\u00165(\u0011H@\u00072;\u0017\r\u0000\u000b) \u0014J\r\u0005) \u001dM@*2=\u001bE\u0007\u0007<=\u001bL\u00000$9\u0017";
        objectArray[11] = "X]V=30DGTa)$TD\u001fp-,RAE=\u0385";
        objectArray[12] = "\u0010\u0003ep\rW\u001b\ft?lY\u0010\u0007pe";
        objectArray[13] = "J\ba%ZoO\u0004=#`C/0\u0016\u0016`1\u0017Z8v\u00014\u001b\u0006>";
        objectArray[14] = "`zd)AWc;y8/\u0007 #d+/V!!nv\u0014\u001dd2nG";
        objectArray[15] = "yGIPyz(HQXB\u0459D\u0005\u0010\f,p~\u0006Q\u0011=";
        objectArray[16] = "$\u001b\t@Qh`HA\u000e){r\nzOSnr\u0010MoRyev\u000fMB${\u001c\\\u000e)";
        objectArray[17] = "/}*\b\ri|>AW\u0004\u007fWk$Ui:z=?T\u000es)e98";
        objectArray[18] = "8[#r\u000evoB*kr\u0559\u0001\u0001>k\u0018ve_,cN\u0007";
        objectArray[19] = "o#|\u001a]m=a,Obn<9yq]wa6/\u0010X{=0\u0015H\t*/3r\u0001Zr)_)\u0016\u0018g/%|A\u0003pQ";
        objectArray[20] = "\u0007+\u0001cq5\u0002']eK\u0015~\u0007v\nt6\b \u000bkq:T&";
        objectArray[21] = "\u0013Ub^\u001cWDLkG`\u03ee*\ffA\u001bZ[[\u007fH\u0002";
        objectArray[22] = "\u0019>%\u007f;x\u001c2mx_\u02f9&zw=!yA3$e'\u0015\u001f(#|3rV{{z_";
        Object[] objectArray2 = objectArray;
        objectArray[23] = "8\n/$#\n|Ygj[\rn\u0001{\f:\u001dc?m; \u001be\fzV`\n`\t&m+Os\t\u0017j<\fq\u0019m?k\u0017fg";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$109.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$109.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$109.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$109.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$109.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$109.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$109.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$109.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$109.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$109.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$109.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$109.b(845214766555095L, 0L);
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
        Method method = Rusherhack$109.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$109.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$109.a(l, l2);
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
                clazz3 = Rusherhack$109.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$109.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$109.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$109.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$109.b(845214766555095L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$109.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$109.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$109.b(845214766555095L, 0L);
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
            if (c == '\u00ce' || c == '\u00ef' || c == 'T' || c == '\u00f6') {
                field = Rusherhack$109.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ce' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ef' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$109.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dd' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ea' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$109.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$109" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$109.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$109.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

