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
import java.util.StringJoiner;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_124;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.api.feature.hud.HudElement;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.CommandManager;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class helpCommand
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    public helpCommand() {
        super("help", "Shows a list of all commands");
        long l = b ^ 0xB8AD473B7D0L;
        long unused0 = 0x65242EC91607773BL ^ l;
        long unused1 = 0x42AC025D2BAC52BBL ^ l;
    }

    @Override
    public boolean isHidden() {
        return (2 ^ 3) != 0;
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"feature"})
    private String field114(IFeature object) {
        Object object2;
        CallSite callSite;
        Object object3;
        long l;
        block14: {
            boolean bl;
            block12: {
                block13: {
                    block10: {
                        block11: {
                            l = b ^ 0x64742FBFE40L;
                            helpCommand c_204676 = object3;
                            object3 = "";
                            callSite = helpCommand.b("\u00b5", (long)4583012115496397425L, (long)l);
                            try {
                                bl = object instanceof AbstractCommand;
                                if (callSite == null) break block10;
                                if (!bl) break block11;
                            }
                            catch (class_151 class_1512) {
                                throw (Throwable)helpCommand.b("\u00b5", (Object)class_1512, (long)4581400681044249218L, (long)l);
                            }
                            long unused0 = 0x629351A3BEE18C48L ^ l;
                            object2 = object3 = EnchantReference.$("Command: ");
                            break block14;
                        }
                        bl = object instanceof IModule;
                    }
                    try {
                        if (callSite == null) break block12;
                        if (!bl) break block13;
                    }
                    catch (class_151 class_1513) {
                        throw (Throwable)helpCommand.b("\u00b5", (Object)class_1513, (long)4581400681044249218L, (long)l);
                    }
                    long unused1 = 0x3283DDB5CED25D1EL ^ l;
                    object2 = object3 = StringUtils.$("Module: ");
                    break block14;
                }
                bl = object instanceof HudElement;
            }
            if (bl) {
                long unused2 = 0x66DCF8BD46799520L ^ l;
                object3 = EnchantReference.$("Hud Element: ");
            }
            object2 = object3;
        }
        object3 = (String)object2 + (String)((Object)helpCommand.b("\u00d9", (Object)object, (long)4581574879137580518L, (long)l));
        long unused3 = 0x7B286DFDBA75001L ^ l;
        Object object4 = (String)object3 + "\\nDescription: " + (String)((Object)helpCommand.b("\u00d9", (Object)object, (long)4582304640603890647L, (long)l));
        if (callSite != null) {
            object3 = object4;
            if (object instanceof AbstractCommand) {
                long unused4 = 0x7861E99017CCA605L ^ l;
                object3 = (String)object3 + "\\nUsage: ";
                boolean bl = (5 >> 2) != 0;
                Object object5 = object = helpCommand.b("\u00d9", (Object)helpCommand.b("\u00b5", (Object)helpCommand.b("\u00d9", (Object)helpCommand.b("\u00d9", (Object)helpCommand.b("t", (long)4582349128053328874L, (long)l), (long)4583217446992584281L, (long)l), (Object)((AbstractCommand)object), (long)4583339937666508484L, (long)l), (boolean)bl, (boolean)bl, (long)4583178967771271764L, (long)l), (long)4581720588328704517L, (long)l);
                while (helpCommand.b("\u00d9", (Object)object5, (long)4581429204764247100L, (long)l) != false) {
                    String string = (String)((Object)helpCommand.b("\u00d9", (Object)object, (long)4581687835106675917L, (long)l));
                    object4 = (String)object3 + "\n" + string;
                    if (callSite != null) {
                        object3 = object4;
                        object5 = object;
                        continue;
                    }
                    break;
                }
            } else {
                object4 = object3;
            }
        }
        return object4;
    }

    @CommandExecutor
    private String J() {
        long l = b ^ 0x5D3C36D59BAAL;
        helpCommand c_204676 = iterator;
        Iterator iterator = RusherhackImpl49.field381.invoke11();
        long unused0 = 0x7124CFD483564A28L ^ l;
        StringJoiner stringJoiner = new StringJoiner(", ");
        int n = 3 ^ 3;
        Iterator iterator2 = iterator = ((CommandManager)((Object)iterator)).getFeatures().iterator();
        while (true) {
            if (!iterator2.hasNext()) break;
            AbstractCommand abstractCommand = (AbstractCommand)iterator.next();
            try {
                if (abstractCommand.isHidden()) {
                    iterator2 = iterator;
                }
            }
            catch (class_151 class_1512) {
                throw helpCommand.a(class_1512);
            }
            ++n;
            stringJoiner.add(String.valueOf(class_124.field_1060) + abstractCommand.getName() + String.valueOf(class_124.field_1070));
            iterator2 = iterator;
        }
        long unused1 = 0x5DD5E7758CDEA4FCL ^ l;
        Object[] objectArray = new Object[2];
        objectArray[3 >> 2] = n;
        objectArray[4 ^ 5] = stringJoiner;
        return helpCommand.b("\u00b5", "Commands {%s}: %s", (Object)objectArray, (long)6520492628588625929L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3257;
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
                throw new RuntimeException("org/rusherhack/client/impl/helpCommand", exception);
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
            helpCommand.d[n2] = helpCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = helpCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/helpCommand" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 61;
            case 1 -> 24;
            case 2 -> 28;
            case 3 -> 12;
            case 4 -> 55;
            case 5 -> 31;
            case 6 -> 3;
            case 7 -> 35;
            case 8 -> 41;
            case 9 -> 34;
            case 10 -> 8;
            case 11 -> 57;
            case 12 -> 10;
            case 13 -> 46;
            case 14 -> 36;
            case 15 -> 26;
            case 16 -> 40;
            case 17 -> 6;
            case 18 -> 18;
            case 19 -> 16;
            case 20 -> 29;
            case 21 -> 48;
            case 22 -> 43;
            case 23 -> 22;
            case 24 -> 1;
            case 25 -> 49;
            case 26 -> 52;
            case 27 -> 9;
            case 28 -> 11;
            case 29 -> 0;
            case 30 -> 25;
            case 31 -> 23;
            case 32 -> 4;
            case 33 -> 39;
            case 34 -> 47;
            case 35 -> 44;
            case 36 -> 54;
            case 37 -> 53;
            case 38 -> 2;
            case 39 -> 38;
            case 40 -> 19;
            case 41 -> 63;
            case 42 -> 30;
            case 43 -> 21;
            case 44 -> 59;
            case 45 -> 20;
            case 46 -> 15;
            case 47 -> 13;
            case 48 -> 32;
            case 49 -> 42;
            case 50 -> 50;
            case 51 -> 37;
            case 52 -> 5;
            case 53 -> 58;
            case 54 -> 7;
            case 55 -> 27;
            case 56 -> 33;
            case 57 -> 14;
            case 58 -> 51;
            case 59 -> 17;
            case 60 -> 56;
            case 61 -> 60;
            case 62 -> 45;
            default -> 62;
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
        helpCommand.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "K%rIoF@*c\u0006\u0012^S-jO";
        objectArray[1] = "lvn`:1gy\u007f/[?lr{u";
        objectArray[2] = "eK_{\u001eXnDN4yZ{ON\u007fB";
        objectArray[3] = Integer.TYPE;
        helpCommand.i[3] = "java/lang/Integer";
        objectArray[4] = "LdZ\u001fvdP~XClp@}\u0013RkcF8^^i|BxY\u001fEsPbOPge`yP\\e\u007fG";
        objectArray[5] = Boolean.TYPE;
        helpCommand.i[5] = "java/lang/Boolean";
        objectArray[6] = "\\\u001b\u0006VUE@\u0001\u0004\nOQP\u0002O\u001bKYV\u0007\u0015V\u0478";
        objectArray[7] = "m)\u0011|T~q3\u0013 Nja0X1Jbg5\u0002|Ofr7X\u04aa";
        objectArray[8] = "\u000be\u0010R@n\u0015m\n\u001d'o\u0004v\u0007G\u0001i";
        objectArray[9] = "Lg\u0005k\u0019\u0000P}\u00077\u0003\u0014@~L&\u0004\u0007F;\u0001*\u0006\u0018B{\u0006k(\u001aNx\u0003+\u000f8B{\u0003\"\u000e\u0007";
        objectArray[10] = "T+n]>\u0015J#t\u0012\\\tM>";
        objectArray[11] = "tW\u0001*\u0002RhM\u0003v\u0018FxNHg\u001cN~K\u0012*\u0019JkIH\u0219";
        objectArray[12] = "o\t=~^:o\t*\"R5uB*<R r3xe\u0002";
        objectArray[13] = "\bgz\u000f1|\bgmS=s\u0012,mM=f\u0015]?\u0013h";
        objectArray[14] = "yG\rAwLe]\u000f\u001dmXu^D\fjKs\u001b\u001f\u001blUe\u001b9\u001bwPxR?\u001blUe";
        objectArray[15] = "h\u001c\u0013du\u0016\u001d<\u0018kdY|2\u0013``\u0003\b";
        objectArray[16] = "\u0014c@pbP\nkZ?\u001fQ\fkXv\u0006J\u0017lSc";
        objectArray[17] = "\u0010J]\u0006\u00108\u001bELI}<\u001bYx\u0002O!\u001fEH\u0002";
        objectArray[18] = "\u001b4?wO\u001f\u0007.=+U\u000b\u0017-v:Q\u0003\u0011(,w\\\u001a\u001dh><\\\u001e\u00014=w^\u0005\u0019+97YD\u00154?wx\u0004\u0017.97I8\u0011 =+X\u0004\u0017#";
        objectArray[19] = "]*BhEVA0@4_BQ3\u000b%XQWvF)ZNS6AhtL_5D(SgS,D";
        objectArray[20] = "da_\u001eG\tx{]B]\u001dhx\u0016SY\u0015n}L\u001e\\\u0011{\u007f\u0016\u008a";
        objectArray[21] = ",U\u0014Y\u000750O\u0016\u0005\u001d! L]\u0014\u001a2&\t\u0010\u0018\u0018-\"I\u0017Y6/.J\u0012\u0019\u0011\u00157N\u001f\u0004";
        objectArray[22] = "I\u0005\u0001>{GU\u001f\u0003baSE\u001cHsf@CY\u000f~}WT\u0011\u0007slA\b>(qdWB";
        objectArray[23] = "4/}\u0010x\u0007(5\u007fLb\u0013864]e\u0000>s|[k\u0006./\u007f\u0010C4><nKx\u0017";
        objectArray[24] = "\u000f\u001cuAaGLJy\u0011\u0010X\\\u000b\u000fMuRX\u0011(fyKXw\u007f\u0017.ZJ\u000f=\u0010/J1\u001b<Z\u007fSZ\u0006(Cb7";
        objectArray[25] = "^\u000bJ\u001d4X\u0017\u0013Yy-A\u0001\bM>=(\u0019\n\u001c\u0015:B\u001b\u0017@yhV\u000f\u0011G\t!N\u001cu";
        objectArray[26] = "D7K\u0018\u0001i\u000fvHL`x\u0014.\u000fH'h}pNC\u0003?\u0002r\u0002\u0019\\\u0006D7K\u0018\u0001i\u000fvHL`";
        objectArray[27] = "\u001c\u0018FM\u0004X^\u001fG]\u007fOJY>I\u001aM'\u001e\u0006J\u001bGWW\u001eY\u007f";
        objectArray[28] = ">Lit\u001cj|Khdgs~16u\u000b\u007fcqlxXxd\r2r\u001bj\u0005";
        objectArray[29] = "\rW&cBE\u0019X;hs\u026a`\r o\u0017S\u0010D8|s";
        objectArray[30] = "\u001f\"[nG\u0017R%Hc&\u00d3#d\rpDWY<V/\u001a'";
        objectArray[31] = "\u001e=1+PNJ>|v>C\u001e>m6WP\u001e\u0003q*BE\u0003\u001ca7B,\u001f p#ZG\u00024i>>\u0017\u0012gj-BI\u0018$xL\u0005ML2a0[G\u000f \u0000s\u0003\u0017I4y.E\u0010MX";
        objectArray[32] = "\u0016-&+\n*T,a0k#F$`Y\u0017:\u00178u3\u0015'KT";
        objectArray[33] = "\u0014cQ\u0005Q\u0012\u0011*VSa\u0017\u0017.~S\u0004\u0015ziFP\u0005\u001f\n ^Ca";
        objectArray[34] = "\u00113'@FeRe+\u00107zB$XF^iR\"{P7*\u0012c,GNwTd(+";
        objectArray[35] = "\u0019KK\u001ci+D\rL\u0018\u00053Z\u001b\nOy5\\vM_? G\u0019\u000f^x;&";
        objectArray[36] = "#MY[Y\u0001rR\u0007\u0018;\t\u001c\u0004UHP_'T\u0006HB`,VVB\u0004[|\u0005VP;";
        objectArray[37] = "sQn\bR>|\u0002=\u0007>:#\u0002h\u0006imzQ4j\u000fj \r`\u0000\u00009s\u0002";
        objectArray[38] = "\u001a@;H1/I[!I_}+\u0006=\u0012;6[O%\u0001_jUW'\u001f/#MDC";
        objectArray[39] = "daw-R\u0002&`063\r0c\u000b2C\u0011Y#,`Y\f%}&#Km";
        objectArray[40] = "x\u0015I>\u0005PwF\u001a1iT(FO0>\u0003q\u0014\u0013\\X\u0004+IG6WWxF";
        objectArray[41] = "Z$Xwq\u0010\u0013<K\u0013x\u0007\u001b?[o\u0016[\u001f0Vtf\u0012\u0007#2zd\u001a\u001f>Vy'\u001e^Z\tm|\u0004\u0006*@uo`";
        objectArray[42] = "\b\u0003b(D\u0004E\u0004q%%\u03fc4Dp>ZU\u0004\tw-W";
        objectArray[43] = "4mRSo%`?\u0013[\rp6,d\u000evt!1P\u001flx=P\u0013\u001dg{< Z\u0005t\u001f";
        objectArray[44] = "x\u001e06P\t(K=4;\t~\u0019_%@\u000fjEd.@\u000emu5$T\u0019y\u001ceqY\u001b\u0012";
        Object[] objectArray2 = objectArray;
        objectArray[45] = "+Nwn/9{Nyk\u001fu@\tky{>0@sj\u001fb>Xqto+&K\u0015";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = helpCommand.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                helpCommand.h[n] = clazz = Class.forName(i[n]);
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
        Field field = helpCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = helpCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = helpCommand.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = helpCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = helpCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = helpCommand.g(clazz3, string2, clazz2)) != null) {
                    helpCommand.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = helpCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        helpCommand.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = helpCommand.n(84329351107181L, 0L);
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
        Method method = helpCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = helpCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = helpCommand.m(l, l2);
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
                clazz3 = helpCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = helpCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = helpCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        helpCommand.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = helpCommand.n(84329351107181L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = helpCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        helpCommand.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = helpCommand.n(84329351107181L, 0L);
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
            if (c == 'U' || c == '\u00dc' || c == 't' || c == '\u00f8') {
                field = helpCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'U' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00dc' ? lookup.findSetter(clazz, string2, clazz2) : (c == 't' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = helpCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d9' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00b5' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = helpCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/helpCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(helpCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(helpCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

