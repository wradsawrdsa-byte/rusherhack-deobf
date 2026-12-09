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
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.FeatureManagerImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl8
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final Object[] h;
    private static final String[] i;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @CommandExecutor
    private String invoke122() {
        long l = b ^ 0xC1CDE3618FDL;
        CommandImpl8 c_84F525 = this;
        Object object = RusherhackImpl49.field381.invoke26();
        String string = Rusherhack$130.field273();
        long unused0 = 0x426FA792BE4DADE2L ^ l;
        StringJoiner stringJoiner = new StringJoiner(RusherhackImpl26.field571("kw"));
        int n = 3 >> 2;
        Object object2 = object = ((FeatureManagerImpl)object).field530().iterator();
        while (true) {
            class_124 class_1242;
            Object[] objectArray;
            String string2;
            StringJoiner stringJoiner2;
            block30: {
                block31: {
                    boolean bl;
                    block27: {
                        block28: {
                            block29: {
                                boolean bl2;
                                block24: {
                                    block26: {
                                        IFeature iFeature;
                                        block22: {
                                            block23: {
                                                if (!object2.hasNext()) {
                                                    long unused1 = 0x5FC5CE8D2A469416L ^ l;
                                                    Object[] objectArray2 = new Object[2];
                                                    objectArray2[2 & 5] = n;
                                                    objectArray2[2 ^ 3] = stringJoiner;
                                                    return CommandImpl8.b("\u00aa", RusherhackImpl25.field83("<enc:2f6a923d>"), (Object)objectArray2, (long)-7381809118449734029L, (long)l);
                                                }
                                                iFeature = (IModule)object.next();
                                                try {
                                                    try {
                                                        if (string == null) break block22;
                                                        if (iFeature.getCategory() != ModuleCategory.CLIENT) break block23;
                                                    }
                                                    catch (class_151 class_1512) {
                                                        throw CommandImpl8.a(class_1512);
                                                    }
                                                    object2 = object;
                                                    continue;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw CommandImpl8.a(class_1513);
                                                }
                                            }
                                            iFeature = this;
                                        }
                                        try {
                                            block25: {
                                                try {
                                                    try {
                                                        try {
                                                            bl2 = iFeature instanceof ToggleableModule;
                                                            if (string == null) break block24;
                                                            if (!bl2) break block25;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw CommandImpl8.a(class_1514);
                                                        }
                                                        bl2 = ((ToggleableModule)this).isToggled();
                                                        if (string == null) break block24;
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw CommandImpl8.a(class_1515);
                                                    }
                                                    if (!bl2) break block26;
                                                }
                                                catch (class_151 class_1516) {
                                                    throw CommandImpl8.a(class_1516);
                                                }
                                            }
                                            bl2 = true;
                                            break block24;
                                        }
                                        catch (class_151 class_1517) {
                                            throw CommandImpl8.a(class_1517);
                                        }
                                    }
                                    bl2 = false;
                                }
                                boolean bl3 = bl2;
                                try {
                                    try {
                                        try {
                                            stringJoiner2 = stringJoiner;
                                            long unused2 = 0x6C2BE8EE08844355L ^ l;
                                            string2 = "%s%s" + String.valueOf(class_124.field_1070);
                                            Object[] objectArray3 = new Object[2];
                                            Object[] objectArray4 = objectArray3;
                                            objectArray = objectArray3;
                                            int n2 = 3 & 4;
                                            bl = bl3;
                                            if (string == null) break block27;
                                            if (!bl) break block28;
                                        }
                                        catch (class_151 class_1518) {
                                            throw CommandImpl8.a(class_1518);
                                        }
                                        if (!this.isDrawn()) break block29;
                                    }
                                    catch (class_151 class_1519) {
                                        throw CommandImpl8.a(class_1519);
                                    }
                                    class_1242 = class_124.field_1060;
                                    break block30;
                                }
                                catch (class_151 class_15110) {
                                    throw CommandImpl8.a(class_15110);
                                }
                            }
                            class_1242 = class_124.field_1077;
                            break block30;
                        }
                        bl = this.isDrawn();
                    }
                    try {
                        if (!bl) break block31;
                        class_1242 = class_124.field_1061;
                        break block30;
                    }
                    catch (class_151 class_15111) {
                        throw CommandImpl8.a(class_15111);
                    }
                }
                class_1242 = class_124.field_1079;
            }
            objectArray4[n2] = class_1242;
            ++n;
            objectArray[5 >> 2] = this.getName();
            stringJoiner2.add((CharSequence)((Object)CommandImpl8.b("\u00aa", string2, (Object)objectArray, (long)-7381809118449734029L, (long)l)));
            object2 = object;
        }
    }

    public CommandImpl8() {
        super(RusherhackImpl26.field571(":(32;\"$"), RusherhackImpl25.field83("Gets a list of modules"));
        long l = b ^ 0x3A5D2B8BC483L;
        CommandImpl8 c_84F525 = this;
        long unused0 = 0x5DC10ED02F58B1E4L ^ l;
        long unused1 = 0x5BEFDB43FC4E01EDL ^ l;
        String[] stringArray = new String[2];
        long unused2 = 0x4A12CEB469F53250L ^ l;
        stringArray[3 & 4] = RusherhackImpl26.field571("*8#\"+2+>4#");
        long unused3 = 0x6F21952FE5F099FEL ^ l;
        stringArray[3 >> 1] = RusherhackImpl25.field83("8h1r9b");
        c_84F525.addAliases(stringArray);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x150A;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl8", exception);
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
            CommandImpl8.d[n2] = CommandImpl8.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl8.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl8" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 56;
            case 1 -> 24;
            case 2 -> 22;
            case 3 -> 57;
            case 4 -> 44;
            case 5 -> 17;
            case 6 -> 28;
            case 7 -> 43;
            case 8 -> 23;
            case 9 -> 41;
            case 10 -> 8;
            case 11 -> 26;
            case 12 -> 33;
            case 13 -> 15;
            case 14 -> 27;
            case 15 -> 61;
            case 16 -> 1;
            case 17 -> 49;
            case 18 -> 54;
            case 19 -> 9;
            case 20 -> 31;
            case 21 -> 40;
            case 22 -> 18;
            case 23 -> 20;
            case 24 -> 45;
            case 25 -> 37;
            case 26 -> 35;
            case 27 -> 36;
            case 28 -> 6;
            case 29 -> 25;
            case 30 -> 46;
            case 31 -> 47;
            case 32 -> 53;
            case 33 -> 62;
            case 34 -> 14;
            case 35 -> 2;
            case 36 -> 12;
            case 37 -> 60;
            case 38 -> 42;
            case 39 -> 50;
            case 40 -> 58;
            case 41 -> 48;
            case 42 -> 38;
            case 43 -> 55;
            case 44 -> 63;
            case 45 -> 7;
            case 46 -> 39;
            case 47 -> 16;
            case 48 -> 30;
            case 49 -> 5;
            case 50 -> 4;
            case 51 -> 32;
            case 52 -> 34;
            case 53 -> 52;
            case 54 -> 10;
            case 55 -> 21;
            case 56 -> 3;
            case 57 -> 29;
            case 58 -> 59;
            case 59 -> 13;
            case 60 -> 0;
            case 61 -> 11;
            case 62 -> 19;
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
        CommandImpl8.i[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = h;
        h[0] = "(;GU\r-4!E\t\u00179$\"\u000e\u0018\u0010*\"gC\u0014\u00125&'DU>:4=R\u001a\u001c,\u0004&M\u0016\u001e6#";
        objectArray[1] = "eG\u0018\\($\u0010g\u0013S9km\u007f\u0000T0\"\u0005";
        objectArray[2] = Void.TYPE;
        CommandImpl8.i[2] = "java/lang/Void";
        objectArray[3] = "\\\u0019r4\u0003T@\u0003ph\u0019@P\u0000;y\u001dHV\u0005a4\u0018LC\u0007;\u00db";
        objectArray[4] = "dt0-gmo{!b\u001au||(+";
        objectArray[5] = "w\u0013ahi\u000bk\tc4s\u001f{\n(%w\u0017}\u000frhr\u0013h\r(\u013a";
        objectArray[6] = "=\u0006_@S`!\u001c]\u001cIt1\u001f\u0016\rM|7\u001aL@@e;Z^\u000b@a'\u0006]@Lz6\u0001T\u000b\u000fX=\u0010M\u0002DV3\u0000]\tNg+";
        objectArray[7] = "\u000fAe?\u007f\\\u0004Ntp\u001eR\u000fEp*";
        objectArray[8] = "_]IPVsTRX\u001f1qAYXT\n";
        objectArray[9] = Integer.TYPE;
        CommandImpl8.i[9] = "java/lang/Integer";
        objectArray[10] = "f^}R\u000f\u0005f^j\u000e\u0003\n|\u0015j\u0010\u0003\u001f{d8NV";
        objectArray[11] = "i^\u0006Fg\ruD\u0004\u001a}\u0019eGO\u000by\u0011cB\u0015F|\u0015v@O\u00d2";
        objectArray[12] = "\u00039-?{\u001f\u001f#/ca\u000b\u000f dre\u0003\t%>?`\u0007\u001c'd\u046a";
        objectArray[13] = "XR=9\u000e=XR*e\u00022B\u0019*{\u0002'Ehx\"R";
        objectArray[14] = "k\u001fi\u0018\u0011Kw\u0005kD\u000b_g\u0006 U\u000fWa\u0003z\u0018\nSt\u0001 \u02b7";
        objectArray[15] = "Nq\u0006h\t\u0015Py\u001c'k\tWd";
        objectArray[16] = "\u0003\rOid9\u001d\u0005U&\u00038\f\u001eX|%>";
        objectArray[17] = "T\u0010\u0002\u0010:%H\n\u0000L 1X\tK]'\"^L\fP<5I\u0004\u0004]-#\u0015++_%5_";
        objectArray[18] = "sCOHp\foYM\u0014j\u0018\u007fZ\u0006\u0005n\u0010y_\\Hc\tu\u001fN\u0003c\riCMHo\u0016xDD\u0003,0Q^L\u0013n\u001c";
        objectArray[19] = Boolean.TYPE;
        CommandImpl8.i[19] = "java/lang/Boolean";
        objectArray[20] = "\u001avE\u0013\u0013*\u0006lGO\t>\u0016o\f^\r6\u0010jV\u0013\u0000/\u001c*DX\u0000+\u0000vG\u0013\f0\u0011qNXO\u000b\u001acEQ\u0004>\u0017hGp\u000e;\u0000hG";
        objectArray[21] = "P=r8~\u0004L'pdd\u0010\\$;u`\u0018Z!a8\u0453";
        objectArray[22] = "#Q*.q=Vq!!`r7\u007f**d(C";
        objectArray[23] = "=g,LlL#o6\u0003\u0011M%o4J\bV>h?_";
        objectArray[24] = "OO\n[>'D@\u001b\u0014S#D\\/_a>@@\u001f_";
        objectArray[25] = "$OJ\"7A'NJfP\u000fvA\rr\u0017\u001f\u001f\u0018\u0010`:@#\u0019\u000eb*q$OJ\"7A'NJfP";
        objectArray[26] = "\u0014\u0017Enw\u0000L[\u0002n\u001e\u0001@\u0001FqY\u0011)[^$p\u0011\u0017\u0000R{l\u007f\u0014\u0017Enw\u0000L[\u0002n\u001e";
        objectArray[27] = "\u0001&L\u001b,1F:NB\u0015\u020b>`Y\u001b(2\u000ecX\u001blU";
        objectArray[28] = "~\u00100N:{(\u0018sKPxy\u00071pm~k\u001d|Ll`i\rM";
        objectArray[29] = "|#4c\u001b\u0013>:9!t\u04d4F`?#IEvc>#\r\"}1o$\u0013\u0012~0o`t";
        objectArray[30] = "NVfN`BN\u0001i\u0012\u001bF[VmAg@];}Of\u0019M^+G%\u001c'";
        objectArray[31] = "7\u0011wnL7;Rc 6, fhyI+[Ftk\u000e#8HwrNM";
        objectArray[32] = "d\u0012O\u0018B)<IL\u001c|x:\u001b\u0017\u001f+/cILsCrg\u001dML\u001b)d\u0019";
        objectArray[33] = "\b\u0012s1\u001cw^\u001a04vr\u000b\u000eHb\u0006nb\u0019htN|\u0001\u0017km\u000e\u0012";
        objectArray[34] = ",\u001eHz]^rFEw/~T:u\rs5,\u001eHz]^rFEw";
        objectArray[35] = "\u0015s?. &M(<*\u001ewKzg)I \u0012):E!}\u0016|=zy&\u0015x";
        objectArray[36] = "\"p<YN6,d,L..\u0012:bSJ#,1b@WG#7&OJy(75R.";
        objectArray[37] = "\u0019nlF\u0015\u0018\u0005%3*\u0015\n\u0013\u001e1K\u0015\u001d\u0012,U\u0013\u0017]O*>\u0014\u001b\u0001\u001dWlK\u0018\u001e\u0013,,\u0011\u0006^\u007f";
        objectArray[38] = "nUl=uxl\u0011p9\u0019\u04a0\u0007\u0006o3\u007fnb\u00068<#\u0015";
        objectArray[39] = "hn\u0006wlo>n\u001c{Vrn~+r3p\u00039\u0007!kz3:\u0006!/\u001d";
        objectArray[40] = "or vS\u00197)#rmH1{xq:\u001fh($\u001dRBl}\"\"\n\u0019oy";
        objectArray[41] = "L\u0001\r$!\u001eQ\u0000Z2\u001fDZl[6pAL\\<5y^\u0019^_;zGY0";
        objectArray[42] = "XN6d\u0013b\\G44)\u0170c\u0011 d\u0014>S\u0012!dPYX@pcNi[Ap')";
        objectArray[43] = "lkNTo\u0004`(Z\u001a\u0015\u0011m,`Ci\u0013o7Q[\u0015Be \u001aX~\u001c=-\u0017*";
        objectArray[44] = "=\u0011^ \u001b3!\u0000\bc`\u013dP\n^7\u001f3=\b\u001a+\u001b_";
        objectArray[45] = "}T<&pQ%\u000f?\"N\u0000#]d!\u0019Wz\u000f8Mq\n~[>r)Q}_";
        objectArray[46] = "o\u001bXTZ\u0004l\u001aX\u0010=Z3\u000b\u0007\u0000A4o\u001bXTZ\u0004l\u001aX\u0010=Ze\u001b\u000e\u000bS\r?I\u0002i\u0006^nL\u0005Y\u0005_n\bb";
        objectArray[47] = "\u000ehBY1s\u0012y\u0014\u001aJ\u03d7cw\n\u001a3d\u000fk\u001bLp";
        objectArray[48] = "\u0004\u0002\u0012e<\\RAT!RJ\u0007Uo=n@\t\u0000U&i\u0013\u000f9\u0000f/\u001b\u0005FV%i_k";
        Object[] objectArray2 = objectArray;
        objectArray[49] = "`gO\u0015{\u007f8<L\u0011E.>n\u0017\u0012\u0012yg<B~z$chMA\"\u007f`l";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl8.m(l, l2);
            object = h[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl8.h[n] = clazz = Class.forName(i[n]);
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
        Field field = CommandImpl8.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl8.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl8.m(l, l2);
        Object object = h[n];
        if (object instanceof String) {
            String string = i[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl8.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl8.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl8.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl8.h[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl8.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl8.h[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl8.n(558290800767555L, 0L);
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
        Method method = CommandImpl8.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl8.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl8.m(l, l2);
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
                clazz3 = CommandImpl8.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl8.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl8.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl8.h[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl8.n(558290800767555L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl8.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl8.h[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl8.n(558290800767555L, 0L);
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
            if (c == '\u00cd' || c == 'u' || c == '\u00e7' || c == '\u00de') {
                field = CommandImpl8.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cd' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl8.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00a4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00aa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl8.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl8" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl8.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl8.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

