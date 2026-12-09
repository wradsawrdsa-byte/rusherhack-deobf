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
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.api.feature.command.arg.PlayerReference;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.client.impl.RelationManagerImpl;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.notification.type.Notification;
import org.rusherhack.local.LocalAccess;

public final class enemyCommand
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    @CommandExecutor(subCommand={"list"})
    private String string81() {
        long l = b ^ 0x67CFA9B7B14CL;
        enemyCommand c_AE4C69 = iterator;
        Iterator<PlayerRelation> iterator = RusherhackImpl49.field381.invoke111();
        long unused0 = 0xD320B2B539C7DB1L ^ l;
        StringJoiner stringJoiner = new StringJoiner(BlockReference.$("{N"));
        Iterator<PlayerRelation> iterator2 = iterator = ((RelationManagerImpl)((Object)iterator)).getEnemies().iterator();
        while (true) {
            if (!iterator2.hasNext()) break;
            PlayerRelation playerRelation = iterator.next();
            iterator2 = iterator;
            stringJoiner.add(playerRelation.username());
        }
        long unused1 = 0x20AFEC287ABDD4CFL ^ l;
        return "Enemies: " + String.valueOf(stringJoiner);
    }

    public enemyCommand() {
        super("enemy", "Mark a player as an enemy");
        long l = b ^ 0x22E87DBB1FCFL;
        long unused0 = 0x5E159D14ABA4BE7CL ^ l;
        long unused1 = 0x4C239918FB5632E7L ^ l;
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor$Argument(value={"name", "alias"})
    private String invoke100(PlayerReference object, Optional<String> optional) {
        RelationManagerImpl c_188B1C;
        long l;
        block4: {
            RelationManagerImpl c_188B1C2;
            block5: {
                l = b ^ 0x6F2A25DD7078L;
                enemyCommand c_AE4C69 = object2;
                Object object2 = object;
                object = c_AE4C69;
                c_188B1C2 = RusherhackImpl49.field381.invoke111();
                String string = Rusherhack$130.field273();
                object2 = ((PlayerReference)object2).name();
                try {
                    try {
                        c_188B1C = c_188B1C2;
                        if (string == null) break block4;
                        if (!c_188B1C.isEnemy((String)object2)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw enemyCommand.a(class_1512);
                    }
                    long unused0 = 0x154921F6BA4119E1L ^ l;
                    Object[] objectArray = new Object[3 & 5];
                    objectArray[2 & 5] = object2;
                    return enemyCommand.b("\u00c2", "%s is already an enemy", (Object)objectArray, (long)-4259784580820764476L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw enemyCommand.a(class_1513);
                }
            }
            c_188B1C = c_188B1C2;
        }
        Object object3 = object2;
        c_188B1C.string96((String)object3, optional.orElse((String)object3));
        long unused1 = 0x3967DC69FA104C9L ^ l;
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[5 >> 3] = object2;
        return enemyCommand.b("\u00c2", Notification.$("<enc:37cb41fa>"), (Object)objectArray, (long)-4259784580820764476L, (long)l);
    }

    @CommandExecutor(subCommand={"del", "delete", "rm", "remove"})
    @CommandExecutor$Argument(value={"name"})
    private String string97(PlayerReference object) {
        Object object2;
        RelationManagerImpl c_188B1C;
        long l;
        block4: {
            RelationManagerImpl c_188B1C2;
            block5: {
                l = b ^ 0x49933D7FF908L;
                enemyCommand c_AE4C69 = object3;
                Object object3 = object;
                object = c_AE4C69;
                c_188B1C2 = RusherhackImpl49.field381.invoke111();
                String string = Rusherhack$130.field273();
                object3 = ((PlayerReference)object3).name();
                try {
                    try {
                        c_188B1C = c_188B1C2;
                        object2 = object3;
                        if (string == null) break block4;
                        if (c_188B1C.isEnemy((String)object2)) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw enemyCommand.a(class_1512);
                    }
                    long unused0 = 0x4A61A3268E529EDEL ^ l;
                    Object[] objectArray = new Object[4 ^ 5];
                    objectArray[3 & 4] = object3;
                    return enemyCommand.b("\u00c2", "%s is not an enemy", (Object)objectArray, (long)5589550733979513268L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw enemyCommand.a(class_1513);
                }
            }
            c_188B1C = c_188B1C2;
            object2 = object3;
        }
        c_188B1C.removeEnemy((String)object2);
        long unused1 = 0x183480995FC2AF81L ^ l;
        Object[] objectArray = new Object[3 & 5];
        objectArray[3 >> 2] = object3;
        return enemyCommand.b("\u00c2", Notification.$("<enc:17aadd1c>"), (Object)objectArray, (long)5589550733979513268L, (long)l);
    }

    @CommandExecutor(subCommand={"clear"})
    private String string79() {
        long l = b ^ 0x17FFF2F17A2BL;
        RusherhackImpl49.field381.invoke111().w(PlayerRelation$State.ENEMY);
        long unused0 = 0x41199DCB4245AC95L ^ l;
        return Notification.$("`4F9Q=GxF6F5J=P");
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x53E9;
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
                throw new RuntimeException("org/rusherhack/client/impl/enemyCommand", exception);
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
            enemyCommand.d[n2] = enemyCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = enemyCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/enemyCommand" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 11;
            case 1 -> 18;
            case 2 -> 47;
            case 3 -> 16;
            case 4 -> 12;
            case 5 -> 44;
            case 6 -> 30;
            case 7 -> 59;
            case 8 -> 1;
            case 9 -> 63;
            case 10 -> 20;
            case 11 -> 26;
            case 12 -> 39;
            case 13 -> 4;
            case 14 -> 31;
            case 15 -> 51;
            case 16 -> 22;
            case 17 -> 0;
            case 18 -> 24;
            case 19 -> 15;
            case 20 -> 56;
            case 21 -> 32;
            case 22 -> 61;
            case 23 -> 29;
            case 24 -> 48;
            case 25 -> 28;
            case 26 -> 38;
            case 27 -> 55;
            case 28 -> 19;
            case 29 -> 3;
            case 30 -> 8;
            case 31 -> 21;
            case 32 -> 10;
            case 33 -> 13;
            case 34 -> 52;
            case 35 -> 27;
            case 36 -> 62;
            case 37 -> 6;
            case 38 -> 49;
            case 39 -> 35;
            case 40 -> 41;
            case 41 -> 57;
            case 42 -> 14;
            case 43 -> 23;
            case 44 -> 17;
            case 45 -> 36;
            case 46 -> 40;
            case 47 -> 42;
            case 48 -> 58;
            case 49 -> 37;
            case 50 -> 25;
            case 51 -> 2;
            case 52 -> 7;
            case 53 -> 54;
            case 54 -> 53;
            case 55 -> 45;
            case 56 -> 50;
            case 57 -> 34;
            case 58 -> 46;
            case 59 -> 5;
            case 60 -> 60;
            case 61 -> 33;
            case 62 -> 43;
            default -> 9;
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
        enemyCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "\rJ\u0006k\\\u0005\u0011P\u00047F\u0011\u0001SO&B\u0019\u0007V\u0015kG\u001d\u0012TO\u05c0";
        objectArray[1] = "h5U'\u001dTh5B{\u0011[r~Be\u0011Nu\u000f\u0010<A";
        objectArray[2] = "vf)`!?j|+<;+z\u007f`-?#|z:`2:p:(+2>lf+`0%ty/ 7dxf)`\u0003&xm+<\u0001/\u007fq<+=)|";
        objectArray[3] = "l\fk\u0016\u001eNg\u0003zYcVt\u0004s\u0010";
        objectArray[4] = "\u001eis\u000e\u000b\u001f\u0002sqR\u0011\u000b\u0012p:C\u0015\u0003\u0014u`\u000e\u0010\u0007\u0001w:\u009a";
        objectArray[5] = "Kt\u0019u}\u0001Wn\u001b)g\u0015GmP8c\u001dAh\nun\u0004M(\u0018>n\u0000Qt\u001bul\u001bIk\u001f5kZEt\u0019uM\u0018Ke\u0015\tj\u0012At\u001b5l\u0011";
        objectArray[6] = "|M\u001bmR}`W\u00191HipTR Ozv\u0011\u0012,TauV\u001f\"Ta|QR7Yxv\u00112,TauV\u001f\"Ta|Q";
        objectArray[7] = "\u000e9\rtHp\u0012#\u000f(Rd\u0002 D9Vl\u0004%\u001etSh\u0011'D\u01e6";
        objectArray[8] = Void.TYPE;
        enemyCommand.i[8] = "java/lang/Void";
        objectArray[9] = "v\u0000\b]g\r\u0003 \u0003RvBb.\bYr\u0018\u0016";
        objectArray[10] = Boolean.TYPE;
        enemyCommand.i[10] = "java/lang/Boolean";
        objectArray[11] = "ae0\u001bg\u0019}\u007f2G}\rm|yVy\u0005ky#\u001b\u044a";
        objectArray[12] = "\u001e9\u000b}K\u0006\u00001\u00112*\u0003\u00001\u0012r\u0004\u001f";
        objectArray[13] = "\u001f.g\u0005-Z\u0014!vJLT\u001f*r\u0010";
        objectArray[14] = "O4N\u0019\u0011WS.LE\u000bCC-\u0007T\u000fKE(]\u0019\u0002RIh\\C\nNShFU\tGC2Z\u00193NA?LE1GL']^\fL\u0004\u0015]V\u0017G";
        objectArray[15] = "@S\u0003\u000e\u0005X^[\u0019AgDYF";
        objectArray[16] = "T\tUo5WH\u0013W3/CX\u0010\u001c\"+K^\u0015Fo&RRUG5.NHU]#-GX\u000fAo\u0017NZ\u0002W3\u0015GW\u001aF((L";
        objectArray[17] = "4\u0005@'+O*\rZhLN;\u0016W2jH";
        objectArray[18] = "` \u0004#\u0017~~(\u001elj\u007fx(\u001c%sdc/\u00170";
        objectArray[19] = "\u0017|jMl(\u001cs{\u0002\u0001,\u001coOI31\u0018s\u007fI";
        objectArray[20] = ",4B3a\"t8AR4Fj%\u000b !~m)\u0015R$%a4\u0005j#)\u007fF";
        objectArray[21] = ";Mq(HTpC>*u\nkTmEO\u0006i@a*\u000f\u0014yV\u0000";
        objectArray[22] = "\u0007OX\u0018dB\u000b\tO\u0004\u0005@W\f\u007f\u001chJ[\u001dIzlAV\u000b\u000f\u0017tEJ\u00122";
        objectArray[23] = "7h* Oowz:6.~df<<in\r3#k_8|9>.\u001f\u00007h* Oowz:6.";
        objectArray[24] = "p\u0015z^7td\u0011#Z\u0006ka\u00018DoswlxHmg{\u00038Z}q\u001a";
        objectArray[25] = "\u0018t\u0010\fSZ\u0012mD\fc\u0279\"1\u0015\u001a\u0012FMq\u0007\n\u0004'";
        objectArray[26] = "\u0016yV\bmr\u0012}_\u000eU\u00039\fbfU'G0\u0018\u000fi#C9\u001e";
        objectArray[27] = "m-bqyz-1?w\u001bw'\u0000ejv\u0010l/;`#af2~ \u001b!?wp)j+\"20\u0011";
        objectArray[28] = "44-\u0001n\u00148r:\u001d\u000f\u0006\tb\u007f\u00120A5f{\u001b6y4m-\u00021D2i<\u0006\u000f";
        objectArray[29] = "+\u0002g\u0010[<b\u0001r\u00001~\u0010Yu\u0000@3\u007f\u0019g\u0010VR*\tt\u001aP=j\u001bd\f1";
        objectArray[30] = "m\u0005\"jpCw_v\u007f\rEkL2\u0006<A<Mvw6\\y\rN";
        objectArray[31] = "02zh`1(6fq]=%1lz!;#\\}*10$<gpe%Y";
        objectArray[32] = "\u0001\bzE\u0004 \rNmYe\u044b<\rzL\u0014,SMh\\\u0002M\u0006]{V\u0004\"FOk@epZ]q\u0019Xv^Lu'";
        objectArray[33] = "kK\u0013BoR-A\u0003FROW\u0010\u0007I#\u00028P\u0015Y5cm@\u0006S3\f-R\u0016ER";
        objectArray[34] = "0Z`c\u001dC<\u001cw\u007f|T`\u0000m\u007f\u0011ck\bop|\u0014g\u000e{`\u0013Tu\u001em\u0001AHg\u00044<GLv\u0000\n";
        objectArray[35] = "4\u007f13Wx.%e&*x6=\u001b2Zd_y9&\u0016s8%16T\u0018";
        objectArray[36] = "l\u0014\u007fj\u001eI,\u0006o|\u007fH1\u0004qr\u0003&l\u0014\u007fj\u001eI,\u0006o|\u007f\u0018=\u0011p\"\u0000^?\u0014s\u001bEL=\u000fut\u0005^-\u0019\u0014";
        objectArray[37] = "\u00193\u0010b\u0017\u0006\u0015u\u0007~v\n_A\u001cm\u0013\u001a$6\u0010k\u0007\nKv\u0002{\u0011k\u001bh\u0003<\u001d\fG`\u0013~v";
        objectArray[38] = "zQ8\u0019p\u00106Q/G\t\u04a0JW}\u001ck\u001f'[;\u000bw~";
        objectArray[39] = "}\u007f}\u0000[\u000e1\u007fj^\"\u03a8Mt<\u0015M\u0019#8<\u0002\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[40] = "\u0015w\u00065q|\u0005jDi\u000b%\u0012e{5`q\u001ax@>du\u000f\t\u0010'v \u00049\u0000:4|~";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = enemyCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                enemyCommand.h[n] = clazz = Class.forName(i[n]);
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
        Field field = enemyCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = enemyCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = enemyCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = enemyCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = enemyCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = enemyCommand.g(clazz3, string2, clazz2)) != null) {
                    enemyCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = enemyCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        enemyCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = enemyCommand.n(967871494474569L, 0L);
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
        Method method = enemyCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = enemyCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = enemyCommand.m(l, l2);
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
                clazz3 = enemyCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = enemyCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = enemyCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        enemyCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = enemyCommand.n(967871494474569L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = enemyCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        enemyCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = enemyCommand.n(967871494474569L, 0L);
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
            if (c == '\u00f3' || c == '\u00c4' || c == 'r' || c == '\u00dc') {
                field = enemyCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f3' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = enemyCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'T' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = enemyCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/enemyCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(enemyCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(enemyCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

