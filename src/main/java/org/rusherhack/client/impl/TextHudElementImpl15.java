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
import net.minecraft.class_2772;
import net.minecraft.class_640;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.network.EventPacket;
import org.rusherhack.client.api.events.network.EventPacket$Receive;
import org.rusherhack.client.api.events.world.EventLoadWorld;
import org.rusherhack.client.api.feature.hud.TextHudElement;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.impl.ListHudElementImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.local.LocalAccess;

public final class TextHudElementImpl15
extends TextHudElement {
    private static int string81;
    private static final long e;
    private static final String[] f;
    private static final String[] o;
    private static final Map p;
    private static final Object[] q;
    private static final String[] u;

    public static int field323() {
        int n;
        block13: {
            int n2;
            block14: {
                String[] stringArray;
                block12: {
                    class_640 class_6402;
                    block11: {
                        long l = e ^ 0x4E7C9E20E10AL;
                        class_640 class_6403 = Globals.mc.field_1724.field_3944.method_2871(Globals.mc.field_1724.method_5667());
                        stringArray = ListHudElementImpl.field419();
                        n2 = 3 & 4;
                        try {
                            class_6402 = class_6403;
                            if (stringArray != null) break block11;
                            if (class_6402 == null) break block12;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw TextHudElementImpl15.a(numberFormatException);
                        }
                        class_6402 = class_6403;
                    }
                    n2 = class_6402.method_2959();
                }
                try {
                    try {
                        try {
                            n = n2;
                            if (stringArray != null) break block13;
                            if (n == 0) {
                            }
                            break block14;
                        }
                        catch (NumberFormatException numberFormatException) {
                            throw TextHudElementImpl15.a(numberFormatException);
                        }
                        n = string81;
                        if (stringArray == null) {
                        }
                        break block13;
                    }
                    catch (NumberFormatException numberFormatException) {
                        throw TextHudElementImpl15.a(numberFormatException);
                    }
                    if (n != -1) {
                    }
                    break block14;
                }
                catch (NumberFormatException numberFormatException) {
                    throw TextHudElementImpl15.a(numberFormatException);
                }
                n2 = string81;
            }
            n = n2;
        }
        return n;
    }

    public TextHudElementImpl15() {
        super("S m.");
        long l = e ^ 0x6282AFA9D17L;
        long unused0 = 0x4412E53A1CA48B24L ^ l;
        TextHudElementImpl15 c_D96A1A = this;
        long unused1 = 0x2727123951C43104L ^ l;
        c_D96A1A.setDescription(CommandProcessingSink.$("The latency between your game to the server"));
    }

    @Subscribe
    private void field360(EventLoadWorld object) {
        long l = e ^ 0x66C0125B985FL;
        TextHudElementImpl15 c_D96A1A = object2;
        Object object2 = object;
        object = c_D96A1A;
        string81 = -1;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public String getText() {
        long l = e ^ 0x35790C1C8185L;
        return String.valueOf(TextHudElementImpl15.field323());
    }

    /*
     * Loose catch block
     */
    @Subscribe
    private void invoke57(EventPacket$Receive object) {
        int n;
        block18: {
            int n2;
            block19: {
                int n3;
                int n4;
                Object object2;
                String[] stringArray;
                block23: {
                    block22: {
                        block21: {
                            Object object3;
                            Object object4;
                            long l;
                            block16: {
                                block17: {
                                    l = e ^ 0x7377A5A774ABL;
                                    stringArray = ListHudElementImpl.field419();
                                    TextHudElementImpl15 c_D96A1A = object4;
                                    object4 = object;
                                    object = c_D96A1A;
                                    object3 = object2 = ((EventPacket)object4).getPacket();
                                    if (stringArray != null) break block16;
                                    try {
                                        block20: {
                                            if (!(object3 instanceof class_2772)) break block17;
                                            break block20;
                                            try {} catch (NumberFormatException numberFormatException) {
                                                throw TextHudElementImpl15.a(numberFormatException);
                                            }
                                        }
                                        object3 = object2;
                                        break block16;
                                    }
                                    catch (NumberFormatException numberFormatException) {
                                        throw TextHudElementImpl15.a(numberFormatException);
                                    }
                                }
                                return;
                            }
                            object4 = (class_2772)object3;
                            object2 = ChatUtils.stripFormatting(((class_2772)object4).comp_2283().getString());
                            long unused0 = 0x1B38A6EE417463F1L ^ l;
                            n4 = ((String)object2).lastIndexOf("<enc:4146577c>");
                            long unused1 = 0x5F8984F6AE5E39F4L ^ l;
                            n3 = ((String)object2).lastIndexOf(CommandProcessingSink.$(" ping"));
                            n = n4;
                            n2 = -1;
                            if (stringArray != null) break block18;
                            if (n == n2) break block19;
                            break block21;
                            try {} catch (NumberFormatException numberFormatException) {
                                throw TextHudElementImpl15.a(numberFormatException);
                            }
                        }
                        n = n3;
                        n2 = -1;
                        if (stringArray != null) break block18;
                        break block22;
                        try {} catch (NumberFormatException numberFormatException) {
                            throw TextHudElementImpl15.a(numberFormatException);
                        }
                    }
                    if (n == n2) break block19;
                    break block23;
                    try {} catch (NumberFormatException numberFormatException) {
                        throw TextHudElementImpl15.a(numberFormatException);
                    }
                }
                try {
                    block24: {
                        n = n3;
                        n2 = n4;
                        if (stringArray != null) break block18;
                        break block24;
                        try {} catch (NumberFormatException numberFormatException) {
                            throw TextHudElementImpl15.a(numberFormatException);
                        }
                    }
                    if (n <= n2) break block19;
                }
                catch (NumberFormatException numberFormatException) {
                    throw TextHudElementImpl15.a(numberFormatException);
                }
                String string = ((String)object2).substring(n4 + 2, n3);
                try {
                    string81 = Integer.parseInt(string);
                    return;
                }
                catch (NumberFormatException numberFormatException) {
                    string81 = -1;
                    return;
                }
            }
            n = -1;
            n2 = 1;
        }
        string81 = n;
    }

    private static NumberFormatException a(NumberFormatException numberFormatException) {
        return numberFormatException;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x175B;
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
                throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl15", exception);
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
            TextHudElementImpl15.o[n2] = TextHudElementImpl15.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return o[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = TextHudElementImpl15.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl15" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 9;
            case 1 -> 53;
            case 2 -> 33;
            case 3 -> 19;
            case 4 -> 8;
            case 5 -> 56;
            case 6 -> 47;
            case 7 -> 35;
            case 8 -> 30;
            case 9 -> 17;
            case 10 -> 58;
            case 11 -> 5;
            case 12 -> 55;
            case 13 -> 40;
            case 14 -> 41;
            case 15 -> 45;
            case 16 -> 23;
            case 17 -> 52;
            case 18 -> 21;
            case 19 -> 0;
            case 20 -> 11;
            case 21 -> 43;
            case 22 -> 6;
            case 23 -> 49;
            case 24 -> 18;
            case 25 -> 62;
            case 26 -> 48;
            case 27 -> 57;
            case 28 -> 39;
            case 29 -> 31;
            case 30 -> 2;
            case 31 -> 10;
            case 32 -> 50;
            case 33 -> 13;
            case 34 -> 34;
            case 35 -> 3;
            case 36 -> 22;
            case 37 -> 28;
            case 38 -> 15;
            case 39 -> 63;
            case 40 -> 44;
            case 41 -> 20;
            case 42 -> 36;
            case 43 -> 7;
            case 44 -> 12;
            case 45 -> 24;
            case 46 -> 25;
            case 47 -> 61;
            case 48 -> 16;
            case 49 -> 60;
            case 50 -> 27;
            case 51 -> 54;
            case 52 -> 59;
            case 53 -> 29;
            case 54 -> 14;
            case 55 -> 1;
            case 56 -> 37;
            case 57 -> 38;
            case 58 -> 51;
            case 59 -> 26;
            case 60 -> 32;
            case 61 -> 46;
            case 62 -> 42;
            default -> 4;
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
        TextHudElementImpl15.u[n3] = new String(cArray);
        return n3;
    }

    private static void l() {
        Object[] objectArray = q;
        q[0] = "/f'\u0019@\u000e3|%EZ\u001a#\u007fnT^\u0012%z4\u0019[\u00160xnr";
        objectArray[1] = Integer.TYPE;
        TextHudElementImpl15.u[1] = "java/lang/Integer";
        objectArray[2] = "{\u0001p\b%\u001b{\u0001gT)\u0014aJgJ)\u0001f;6\u0011\u007f@";
        objectArray[3] = "i\n!8]Oi\n6dQ@sA6zQUt0g#\u0006\u0017";
        objectArray[4] = "0ZE\u0000,\u0005,@G\\6\u0011<C\fM2\u0019:FV\u0000?\u00006\u0006GX;\u001e+[\f@;\u0004(GPEp5)MLZ\u000e\u0011<CGZ";
        objectArray[5] = "\n@gqvl\n@p-zc\u0010\u000bp3zv\u0017z!j\"3";
        objectArray[6] = "Dj?X)\u001cOe.\u0017T\u0004\\b'^";
        objectArray[7] = "$\u00068z\u001ac8\u001c:&\u0000w(\u001fq7\u0004\u007f.\u001a+z\u0001{;\u0018q\u048a";
        objectArray[8] = "\u001bR#Q[%nr(^Jj\u0013j;YC#{";
        objectArray[9] = "^VhxS$UYy74&@Ry|\u000f";
        objectArray[10] = "\u00132`h]0\u000f(b4G$\u001f+)%C,\u0019.shN5\u0015nr2F)\u000fnD.N1)4n*\\";
        objectArray[11] = "\u0018dx1\u00155\u0013ki~u,\u001fgk\"}6\u0000ho$~!\u0011`~$R6\u001c";
        objectArray[12] = "1\u0006\u0007+o6-\u001c\u0005wu\"=\u001fNfr1;Z\u0003jp.?\u001a\u0004+m11\u0017\u0005vn*0\u0013NFr.3\u0015\u000eaM11\u0017\u0005vn*0\u00133ls(";
        objectArray[13] = "Ql\u0003^b\u007fMv\u0001\u0002xk]uJ\u0013\u007fx[0\u0011\u0004yfM00\u0019}oL";
        objectArray[14] = "Qh@m}]MrB1gI]q\t cA[tSmnXW4A&n\\KhBmg]Z4o6kmR\u007fJ&a\\";
        objectArray[15] = Void.TYPE;
        TextHudElementImpl15.u[15] = "java/lang/Void";
        objectArray[16] = "A#?!ySA#(}u\\[h(cuI\\\u0019}< ";
        objectArray[17] = "PFrp\u0001PNNh?zpsc";
        objectArray[18] = "7\rx\u0002t47\ro^x;-Fo@x.*7:\u0018)";
        objectArray[19] = "R/\u0010N\u001a!R/\u0007\u0012\u0016.Hd\u0007\f\u0016;O\u0015WQG";
        objectArray[20] = "_c(K$Q_c?\u0017(^E(?\t(KBYkQ\u007f";
        objectArray[21] = "l~\u000ePe\bpd\f\f\u007f\u001c`gG\u001d{\u0014fb\u001dPv\rj\".\u0012x\u001fb`\u001a";
        objectArray[22] = "Hc6tW\tCl';6\u0007Hg#a";
        objectArray[23] = "\u0017?XHZ\u0013_<Z\u00127\u0000I \u001d\u007f\rQ\u001e~e\u0012\\\u0004G*\u0006M\u000f\u0000\u0012E";
        objectArray[24] = "eo\bS=fm$\u000e/\u02fc_mdUUe?0#\u0007\u0016\\";
        objectArray[25] = ",oV+n&yo\u000b6\u0005iyhK4By\u00105\fd\u007f.phK6<\u0017,oV+n&yo\u000b6\u0005";
        objectArray[26] = "Yaa\r\tpM`'\u0015u(^v<\u0013\u0019\u001a\t:cMu&Yz'K\u000b5Qp3t\u001e4\fg$M\u0017#Uf\\";
        objectArray[27] = "\u0018WOmT\u0012\u0015\u0017Lb5A\u0015\nZ>b\u0016K]\u0002RY^\u0006\u001d\u000e2GUJ\u0007";
        objectArray[28] = "ik|Y[Hw`0CkMhfnD\u0007\u007f8$0\u001ckCoju\u001c\u0015Pg`a#";
        objectArray[29] = ".7PYS%' \tX+y(2\u000fSGK\u007f\u007fR\u0005+%\u007fs\u0015\rKx8!V4";
        objectArray[30] = "\u0000FBR\r\u0006_\u0006\u0014Kl\u0011\\@iF\u0017\u0001K]]W\r\rW<\u0019H\f\u0018Z\rLHQ\u00051V\u001cE\u001e\u0005Z\u0005YR\u0017j";
        objectArray[31] = "`ld\u001e0\"e9h\u0005O 6{\u0000\u000b$,6{XY0,fl)\u0013!)j\u0007";
        objectArray[32] = "!\fE)\u0016|?\u0007\t3&r,\u0010S?q'|A\u000bSLwp\u0004KnXv6\u001c";
        objectArray[33] = "Fh!k=?\u0013h|vVj\u0013p=X0b\u0017{\u0006wV2\u0019k3rgg\u00196.\u0019o4Gqxy2s\u00152A";
        objectArray[34] = "B\n\u001dwkn\u0017\n@j\u0000$\u0003\u0003\u0006yz>\u0018\u0006}<:b\u0004P\u001da}0GiD?=%G\t\u0019xof~U\u001eer4O\u0000\u001e8o_";
        objectArray[35] = "$jJ;\u0004\u001e,!LG\u03d8',a\u0017=\\Gq&E~";
        objectArray[36] = "!{X\u001c\u001b[gcQ@x\u039c\u001d9\u0018B\u001a\u0011x{VM\u0018c";
        objectArray[37] = "\\\\\f6.nR]\u0013!Rz\u000bY\u0012)\u0013d\u001e#U'2p\t\u0012\u0000'omb\u001aSy(;\u0002G\u0014+k\u0002";
        objectArray[38] = "\u0005\u0016hg$,C\u0010nv^)FWom\u00105@Hgi\"3\\B\u000e)=2HF?|=oU-2v> Q\u001cgvc=:";
        objectArray[39] = "\n\u000b(?\u007f8\u000e\u001aw1C8\fz\">2b\u0006G/~1m";
        objectArray[40] = "JF\u001e':F\u0015\u0015\u001arUJ\u001dQ*2/D\u0016Bqr6E\u0002F@'6\u0018\u001f-";
        objectArray[41] = "^'AC<eVlG?4\\_,OU 8\u0002(]X]lUxKB91QjF?";
        objectArray[42] = "2\u0018 3^Jm\u001c&;`\u0018\u0002];<\u0012_3\b;a\u000f4>\u00028.\u000b\u0005k\u0002e3`";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "o\u0006VE!&e\u0003V\u001b[d^\u0003_\u001f)#oV_B4Hb\\\\\r0y7\\\u0001\u0010[";
    }

    private static Class T(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = TextHudElementImpl15.S(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                TextHudElementImpl15.q[n] = clazz = Class.forName(u[n]);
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
        Field field = TextHudElementImpl15.w(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = TextHudElementImpl15.x(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field U(long l, long l2) {
        int n = TextHudElementImpl15.S(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = TextHudElementImpl15.T(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = TextHudElementImpl15.T(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = TextHudElementImpl15.w(clazz3, string2, clazz2)) != null) {
                    TextHudElementImpl15.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = TextHudElementImpl15.x(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        TextHudElementImpl15.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = TextHudElementImpl15.T(1602473396028145L, 0L);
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
        Method method = TextHudElementImpl15.w(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = TextHudElementImpl15.x(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method V(long l, long l2) {
        int n = TextHudElementImpl15.S(l, l2);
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
                clazz3 = TextHudElementImpl15.T(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = TextHudElementImpl15.T(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = TextHudElementImpl15.w(clazz, string, clazz2, n2, classArray2)) != null) {
                        TextHudElementImpl15.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = TextHudElementImpl15.T(1602473396028145L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = TextHudElementImpl15.x(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        TextHudElementImpl15.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = TextHudElementImpl15.T(1602473396028145L, 0L);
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
            if (c == 'r' || c == '\u00e6' || c == '\u00ee' || c == '\u00cc') {
                field = TextHudElementImpl15.U(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'r' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = TextHudElementImpl15.V(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'J' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = TextHudElementImpl15.l(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/TextHudElementImpl15" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(TextHudElementImpl15.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(TextHudElementImpl15.class, "l", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

