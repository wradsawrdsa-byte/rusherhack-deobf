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
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.client.impl.RelationManagerImpl;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class friendCommand
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    @CommandExecutor(subCommand={"del", "delete", "rm", "remove"})
    @CommandExecutor$Argument(value={"name"})
    private String field263(PlayerReference object) {
        Object object2;
        RelationManagerImpl c_188B1C;
        long l;
        block4: {
            RelationManagerImpl c_188B1C2;
            block5: {
                l = b ^ 0x7A5D8B536C1FL;
                friendCommand c_F1327D = object3;
                Object object3 = object;
                object = c_F1327D;
                c_188B1C2 = RusherhackImpl49.field381.invoke111();
                object3 = ((PlayerReference)object3).name();
                String string = Rusherhack$130.field273();
                try {
                    try {
                        c_188B1C = c_188B1C2;
                        object2 = object3;
                        if (string == null) break block4;
                        if (c_188B1C.isFriend((String)object2)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw friendCommand.a(class_1512);
                    }
                    long unused0 = 0x35082CD89AD11938L ^ l;
                    Object[] objectArray = new Object[5 >> 2];
                    objectArray[3 >> 2] = object3;
                    return friendCommand.b("\u00d4", "%s is not a friend", (Object)objectArray, (long)9075752489409998119L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw friendCommand.a(class_1513);
                }
            }
            c_188B1C = c_188B1C2;
            object2 = object3;
        }
        c_188B1C.removeFriend((String)object2);
        long unused1 = 0x123FB4BD273440F7L ^ l;
        Object[] objectArray = new Object[5 >> 2];
        objectArray[5 >> 3] = object3;
        return friendCommand.b("\u00d4", BindManagerBase.$("<enc:162be846>"), (Object)objectArray, (long)9075752489409998119L, (long)l);
    }

    @CommandExecutor(subCommand={"clear"})
    private String field381() {
        long l = b ^ 0x535356FBD74L;
        RusherhackImpl49.field381.invoke111().w(PlayerRelation$State.FRIEND);
        long unused0 = 0x7DFD92DD40F337B8L ^ l;
        return "Cleared friends";
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor$Argument(value={"name", "alias"})
    private String string92(PlayerReference object, Optional<String> optional) {
        RelationManagerImpl c_188B1C;
        long l;
        block4: {
            RelationManagerImpl c_188B1C2;
            block5: {
                l = b ^ 0x5DE37377CB83L;
                friendCommand c_F1327D = object2;
                Object object2 = object;
                object = c_F1327D;
                c_188B1C2 = RusherhackImpl49.field381.invoke111();
                String string = Rusherhack$130.field273();
                object2 = ((PlayerReference)object2).name();
                try {
                    try {
                        c_188B1C = c_188B1C2;
                        if (string == null) break block4;
                        if (!c_188B1C.isFriend((String)object2)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw friendCommand.a(class_1512);
                    }
                    long unused0 = 0x4C77EB7FF7C6299AL ^ l;
                    Object[] objectArray = new Object[2 ^ 3];
                    objectArray[3 ^ 3] = object2;
                    return friendCommand.b("\u00d4", "%s is already a friend", (Object)objectArray, (long)-2706756339668694341L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw friendCommand.a(class_1513);
                }
            }
            c_188B1C = c_188B1C2;
        }
        Object object3 = object2;
        c_188B1C.invoke82((String)object3, optional.orElse((String)object3));
        long unused1 = 0xE3925B41CE15BA0L ^ l;
        Object[] objectArray = new Object[3 >> 1];
        objectArray[3 & 4] = object2;
        return friendCommand.b("\u00d4", BindManagerBase.$("<enc:4b0c144e>"), (Object)objectArray, (long)-2706756339668694341L, (long)l);
    }

    public friendCommand() {
        super("friend", "Mark a player as a friend");
        long l = b ^ 0x3E2C6C2CB4D3L;
        long unused0 = 0x4578FB5CCFCACE58L ^ l;
        long unused1 = 0x7B34C4C5B6272E5L ^ l;
    }

    @CommandExecutor(subCommand={"list"})
    private String field350() {
        long l = b ^ 0x3F8F4CB13A1EL;
        friendCommand c_F1327D = iterator;
        Iterator<PlayerRelation> iterator = RusherhackImpl49.field381.invoke111();
        long unused0 = 0x16F2D17084833465L ^ l;
        StringJoiner stringJoiner = new StringJoiner("n[");
        Iterator<PlayerRelation> iterator2 = iterator = ((RelationManagerImpl)((Object)iterator)).getFriends().iterator();
        while (true) {
            if (!iterator2.hasNext()) break;
            PlayerRelation playerRelation = iterator.next();
            iterator2 = iterator;
            stringJoiner.add(playerRelation.username());
        }
        long unused1 = 0x457643E48B689F67L ^ l;
        return "Friends: " + String.valueOf(stringJoiner);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0xC86;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/friendCommand", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            friendCommand.d[n2] = friendCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = friendCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/friendCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (i[n3] != null) {
            return n3;
        }
        Object object = h[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 52;
            case 1 -> 49;
            case 2 -> 12;
            case 3 -> 24;
            case 4 -> 14;
            case 5 -> 26;
            case 6 -> 31;
            case 7 -> 2;
            case 8 -> 16;
            case 9 -> 57;
            case 10 -> 41;
            case 11 -> 0;
            case 12 -> 20;
            case 13 -> 47;
            case 14 -> 61;
            case 15 -> 19;
            case 16 -> 36;
            case 17 -> 4;
            case 18 -> 53;
            case 19 -> 32;
            case 20 -> 21;
            case 21 -> 51;
            case 22 -> 55;
            case 23 -> 15;
            case 24 -> 22;
            case 25 -> 27;
            case 26 -> 42;
            case 27 -> 43;
            case 28 -> 11;
            case 29 -> 23;
            case 30 -> 17;
            case 31 -> 3;
            case 32 -> 29;
            case 33 -> 59;
            case 34 -> 62;
            case 35 -> 63;
            case 36 -> 8;
            case 37 -> 13;
            case 38 -> 48;
            case 39 -> 56;
            case 40 -> 33;
            case 41 -> 1;
            case 42 -> 38;
            case 43 -> 7;
            case 44 -> 6;
            case 45 -> 25;
            case 46 -> 34;
            case 47 -> 9;
            case 48 -> 10;
            case 49 -> 40;
            case 50 -> 28;
            case 51 -> 37;
            case 52 -> 50;
            case 53 -> 5;
            case 54 -> 35;
            case 55 -> 46;
            case 56 -> 60;
            case 57 -> 18;
            case 58 -> 44;
            case 59 -> 45;
            case 60 -> 39;
            case 61 -> 58;
            case 62 -> 30;
            default -> 54;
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
        friendCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "t~mDUShdo\u0018OGxg$\tKO~b~DNKk`$\u01d6";
        objectArray[1] = "vSD\u00191\\}\\UVLDn[\\\u001f";
        objectArray[2] = Boolean.TYPE;
        friendCommand.i[2] = "java/lang/Boolean";
        objectArray[3] = "(2\u001fI_e4(\u001d\u0015Eq$+V\u0004Ay\".\fIL`.n\u001e\u0002Ld22\u001dIN\u007f*-\u0019\tI>&2\u001fI}|&9\u001d\u0015\u007fu!%\n\u0002Cs\"";
        objectArray[4] = "\\\u0007Sp\u0018\u0014@\u001dQ,\u0002\u0000P\u001e\u001a=\u0006\bV\u001b@p\u0003\fC\u0019\u001a\u00e4";
        objectArray[5] = "\u001f|<R/S\u0001t&\u001dNV\u0001t%]`J";
        objectArray[6] = "DH`\u001f6MOGqPWCDLu\n";
        objectArray[7] = "]h\u007fs\u0006\u0005Ar}/\u001c\u0011Qq6>\u0018\u0019Wtls\u001d\u001dBv6\u0566";
        objectArray[8] = "}\u000106s\u0004}\u0001'j\u007f\u000bgJ't\u007f\u001e`;u-/";
        objectArray[9] = Void.TYPE;
        friendCommand.i[9] = "java/lang/Void";
        objectArray[10] = "`\u0003-\u00048{|\u0019/X\"ol\u001adI%|j_(C$j!3#D.Cn\u001f+M/|M\u00109O";
        objectArray[11] = "t\u0017D\u001a R\u00017O\u00151\u001d`9D\u001e5G\u0014";
        objectArray[12] = "BUG\u0006(K^OEZ2_NL\u000eK6WHIT\u0006\u0405";
        objectArray[13] = "=qi$jE!kkxpQ1h itY7mz$y@;-{~q\\!-ahrU1w}$H\\3zkxJU>bzcw^vPzklU";
        objectArray[14] = "\u0019smk\u001ch\u0005io7\u0006|\u0015j$&\u0002t\u0013o~k\u000fm\u001f/\u007f1\u0007q\u0005/e'\u0004x\u0015uyk>q\u0017xo7<x\u001a`~,\u0001s";
        objectArray[15] = "p\u001arvK>n\u0012h9,?\u007f\tec\n9";
        objectArray[16] = "\u00107Zq\t\u007f\u000e?@>kc\t\"";
        objectArray[17] = "7D'\u001bA+)L=T<*/L?\u001d%14K4\b";
        objectArray[18] = "D\rW%|\tO\u0002Fj\u0011\rO\u001er!#\u0010K\u0002B!";
        objectArray[19] = "T$5w27\f4i\u0018) |/hu.72%q{/bV35jHb_*w}(1\r.9\u0018";
        objectArray[20] = "@\u0013\u0002\u0000\u0007k\u0007\u001aL\u0016m=\u0013\u0018Qo\u001d#\u0019\u001a\u0005\u000b\u000bg\b}";
        objectArray[21] = "Xi\u0006 \u0011#N-\u0017GV.Ll\b\u0000FG\u0014~[|\u00147\u0010nT+(7Pr\u0002~L!\u0014ce";
        objectArray[22] = "\u0001M\u001d7O>[R\u001f'#\fjk7\u000boB\u0001M\u001d7O>[R\u001f'";
        objectArray[23] = "\u0016\u000f\u001a.\u0018\bWDW9f\u0017\\\u0019\u00115\u000f\u000fJt\u001b+\u0005\r\u001e\u0010\ro\u0014j";
        objectArray[24] = "eI\t3\nu8]\u001ev0\u0216^T\u0000/Wq:BD>0";
        objectArray[25] = "_\u0015.PdG\u001a\u001epWUD\u001e!/\u00158#X\u0003uUiS\\\u0013z\u0002U\u001f\u000bRpR%\u001b\u001b]'n";
        objectArray[26] = "&OE7>8$I\u0005q]=\u001bO\u0001n3%#J\u0002p6T&\u000e\u001ca,l#\r\u0002d]";
        objectArray[27] = "\f\"0J!hT2l%\u03aa\u0004\u001a+oBb`\fo~%+|\t45A=8\u0018S2@\"4\r11B``j";
        objectArray[28] = "\u0012Wu\u0005\u0012\u0011JG)j\u0017}EA.\u0010\u0004\u0001\u001f^,\u0000hC\u0011_y\r\n@\u0013\u001d-j";
        objectArray[29] = "y\u001a@j{4n\u0002Oo\u0015=}\nL\t)4.A\fy-$!\u00160";
        objectArray[30] = "\u00144q\u0003\u001cYL$-l\u001cX\u0017\"3\u0001(O\u0013(+\u0000fE\n&*U\u0002SN7MR\u0003LB\"/Q\u0001\u000e\u0016E";
        objectArray[31] = "\u00020~u&\u0015X\u007f2>YR<0t/>GX&0>Y\u000eD#ku=\u0018\u00002\f";
        objectArray[32] = "O^\"e#rW\u0004.p\u001bhYYefgn_4vokjK[awdo%";
        objectArray[33] = "Ze\u001dx\n\u0000M}\u0012}d\u000fZ~+v\u0014\u00133<\u0000d\u001a\nSoR`To";
        objectArray[34] = "v\u001a)\u000e+9`^8i|:|\u0007#\u0015\u0012-~\u0001-Pv;:\u0010JY*``\u001c(\u0007o,9b:\u0011q:?\u0006,U`]";
        objectArray[35] = "b\u00006%, b\u0000-8A\u04c2R\u0002#h.f>Z34A";
        objectArray[36] = "%\u001afE\u001dz%\u001a}Xp\u038e\u0015NfP\u0001+)NfK\u001c";
        objectArray[37] = ">&4\u0019Z'j>~[f781\u000eM\u0018:72?M\u000079]d]\\ah$0E\u0016#T";
        Object[] objectArray2 = objectArray;
        objectArray[38] = "xxBa`H h\u001e\u000euIbG\u0004owBrr~dp\u0019t1\u0005|*\u0015a\t";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = friendCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                friendCommand.h[n] = clazz = Class.forName(i[n]);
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
        Field field = friendCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = friendCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = friendCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = friendCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = friendCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = friendCommand.g(clazz3, string2, clazz2)) != null) {
                    friendCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = friendCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        friendCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = friendCommand.n(451854597858385L, 0L);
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
        Method method = friendCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = friendCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = friendCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = i[n];
                int n3 = string2.indexOf(8);
                clazz3 = friendCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = friendCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = friendCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        friendCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = friendCommand.n(451854597858385L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = friendCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        friendCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = friendCommand.n(451854597858385L, 0L);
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
            if (c == '\u00d8' || c == 'P' || c == '\u00ed' || c == '\u00d3') {
                field = friendCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'P' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = friendCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d4' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = friendCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/friendCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(friendCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(friendCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
    static <T> T d(Object... args) { return null; }
}

