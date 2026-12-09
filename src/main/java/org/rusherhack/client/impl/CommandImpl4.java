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
import net.minecraft.class_2828;
import net.minecraft.class_2833;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.RusherhackImpl25;
import org.rusherhack.client.impl.oeaCommand;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.exceptions.ValidationException;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class CommandImpl4
extends Command {
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final long[] h;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    public CommandImpl4() {
        super(RusherhackImpl25.field83("q6k<w"), "Teleport vertically");
        long l = b ^ 0x35484FCBD451L;
        CommandImpl4 c_556FD2 = this;
        long unused0 = 0x3BDBF9CEA506BAFEL ^ l;
        long unused1 = 0x24B7B56EBE9E1EBAL ^ l;
        String[] stringArray = new String[3];
        long unused2 = 0x6730290307C043B9L ^ l;
        stringArray[5 >> 3] = RusherhackImpl25.field83("#b's<d4k!w");
        long unused3 = 0x15AF2D79CDFE30C4L ^ l;
        stringArray[5 >> 2] = "verticalclip";
        long unused4 = 0x27CC50D093833A89L ^ l;
        stringArray[2] = RusherhackImpl25.field83("#b's<d4k");
        c_556FD2.addAliases(stringArray);
    }

// [decompilation] body replaced: obfuscated control flow
    @CommandExecutor
    @CommandExecutor$Argument(value={"distance"})
    public String field180(double var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    static {
        block16: {
            block15: {
                block14: {
                    block13: {
                        CommandImpl4.b = RusherhackImpl47.a(5297845256121079896L, -514790679518121120L, MethodHandles.lookup().lookupClass()).a(30239960267639L);
                        CommandImpl4.k = new Object[51];
                        CommandImpl4.l = new String[51];
                        CommandImpl4.d();
                        CommandImpl4.g = new HashMap<K, V>(13);
                        var11 = CommandImpl4.b ^ 62734015335163L;
                        var13_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                        v0 = SecretKeyFactory.getInstance("DES");
                        v1 = new byte[8];
                        v2 = v1;
                        v1[0] = (byte)(var11 >>> 56);
                        for (var14_2 = 1; var14_2 < 8; ++var14_2) {
                            v2 = v2;
                            v2[var14_2] = (byte)(var11 << var14_2 * 8 >>> 56);
                        }
                        var13_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                        var20_3 = new String[7];
                        var18_4 = 0;
                        var17_5 = "u\u0005\u008bYSc\u008ft\u00f5\u001d\u0003\rm\u00bc\u0092\u008a\u00b3\u0098\u00a5\u00c1\u00d0\u0000\r\u0003\u001c\u00de\u00ad8O\u00a0\u0019\u00e9\u0088\u00f1\u00c8 Q\u00fb\u0085\u0087\u00dd\tN\u00cdUi\u00c2\u0098\u00f3\u00b5\u0011\u00af\u00c8\u00f4\u00f4\u00f3\u00dc\u00d92.\u009e\u00ae\u00ec\u0084\u0000\u00a7\u00c7\u0080\u008f  7\u0010H.5\u0001\u00e1\u00ac\u00b7G\u00f9?\u00ab5\u00a2\u00de\u00b2\u00c3(\u00b0\u00bf\u00b1\u009b\u0013\u00ca\t\u00b4\u00d2\u0012\u00c0\u00b2\u00a4\u0004\u008b\u00af\u00b6\u0014\u00c8/\u00bd\u00d7 \u0095)\u00f5\u0088\u0001A\u00a0\u008d\u00c9#F\u00e5\u00e7\u00f3\u00d0\u0013P &X\u00adO\u00a0}\u0098\f\u00e9\u00f6G\n\u00ea\fM\u0010\u009fh\u0082\u0086\u00d0\u0010\u0016\u00f7\u0091\u00b5T%\u00ef\u0096.X \u00abd%\u001d\u0090\u007f2\u00e6$G/\u00ee\u00e0R\u00a4tg\u00e54\u009bh\u0003\u00e8\u00bc\"\u0096\u00f2\u0094B8\u0098\u00bf";
                        var19_6 = "u\u0005\u008bYSc\u008ft\u00f5\u001d\u0003\rm\u00bc\u0092\u008a\u00b3\u0098\u00a5\u00c1\u00d0\u0000\r\u0003\u001c\u00de\u00ad8O\u00a0\u0019\u00e9\u0088\u00f1\u00c8 Q\u00fb\u0085\u0087\u00dd\tN\u00cdUi\u00c2\u0098\u00f3\u00b5\u0011\u00af\u00c8\u00f4\u00f4\u00f3\u00dc\u00d92.\u009e\u00ae\u00ec\u0084\u0000\u00a7\u00c7\u0080\u008f  7\u0010H.5\u0001\u00e1\u00ac\u00b7G\u00f9?\u00ab5\u00a2\u00de\u00b2\u00c3(\u00b0\u00bf\u00b1\u009b\u0013\u00ca\t\u00b4\u00d2\u0012\u00c0\u00b2\u00a4\u0004\u008b\u00af\u00b6\u0014\u00c8/\u00bd\u00d7 \u0095)\u00f5\u0088\u0001A\u00a0\u008d\u00c9#F\u00e5\u00e7\u00f3\u00d0\u0013P &X\u00adO\u00a0}\u0098\f\u00e9\u00f6G\n\u00ea\fM\u0010\u009fh\u0082\u0086\u00d0\u0010\u0016\u00f7\u0091\u00b5T%\u00ef\u0096.X \u00abd%\u001d\u0090\u007f2\u00e6$G/\u00ee\u00e0R\u00a4tg\u00e54\u009bh\u0003\u00e8\u00bc\"\u0096\u00f2\u0094B8\u0098\u00bf".length();
                        var16_7 = 72;
                        var15_8 = -1;
lbl23:
                        // 2 sources

                        while (true) {
                            v3 = ++var15_8;
                            v4 = var17_5.substring(v3, v3 + var16_7);
                            v5 = -1;
                            break block13;
                            break;
                        }
lbl28:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = CommandImpl4.b(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                continue;
                            }
                            var17_5 = "\u00dc\u000e4\u009d\u009a\u00e8R\u001f\u00fe\u00f1\u00e1\u00a6\u001b+\u00e0\u00fd\u0014D\u001a\u00e4\u0006m\u00d79\u00d5\u00a6\u0004\u0085\u0014\u0015\u0098\u00ce8\u0007\u00d3\f9\"g\u00a6\u00da\u00f3\u001e\u000bhT\u0094\u00ec\u00d8\u00fd\u00e7G=\u008b,\u008b\u00a9\u0094\u00ca\"\\\u00db\f\u00b2\u00e8\u000eG\u00c7\u0097\u0011]\u00d8c'\u0095\u00a0\u00c91\u001c\u00b8z*\t[P\u0084\u00c9/1";
                            var19_6 = "\u00dc\u000e4\u009d\u009a\u00e8R\u001f\u00fe\u00f1\u00e1\u00a6\u001b+\u00e0\u00fd\u0014D\u001a\u00e4\u0006m\u00d79\u00d5\u00a6\u0004\u0085\u0014\u0015\u0098\u00ce8\u0007\u00d3\f9\"g\u00a6\u00da\u00f3\u001e\u000bhT\u0094\u00ec\u00d8\u00fd\u00e7G=\u008b,\u008b\u00a9\u0094\u00ca\"\\\u00db\f\u00b2\u00e8\u000eG\u00c7\u0097\u0011]\u00d8c'\u0095\u00a0\u00c91\u001c\u00b8z*\t[P\u0084\u00c9/1".length();
                            var16_7 = 32;
                            var15_8 = -1;
lbl37:
                            // 2 sources

                            while (true) {
                                v6 = ++var15_8;
                                v4 = var17_5.substring(v6, v6 + var16_7);
                                v5 = 0;
                                break block13;
                                break;
                            }
                            break;
                        }
lbl42:
                        // 1 sources

                        while (true) {
                            var20_3[var18_4++] = CommandImpl4.b(var21_9).intern();
                            if ((var15_8 += var16_7) < var19_6) {
                                var16_7 = var17_5.charAt(var15_8);
                                continue;
                            }
                            break block14;
                            break;
                        }
                    }
                    var21_9 = var13_1.doFinal(v4.getBytes("ISO-8859-1"));
                    switch (v5) {
                        default: {
                            break;                        }
                        case 0:
lbl54:
                        // 1 sources

                        break;                    }
                }
                CommandImpl4.c = var20_3;
                CommandImpl4.d = new String[7];
                CommandImpl4.j = new HashMap<K, V>(13);
                var0_10 = Cipher.getInstance("DES/CBC/NoPadding");
                v7 = SecretKeyFactory.getInstance("DES");
                v8 = new byte[8];
                v9 = v8;
                v8[0] = (byte)(var11 >>> 56);
                for (var1_11 = 1; var1_11 < 8; ++var1_11) {
                    v9 = v9;
                    v9[var1_11] = (byte)(var11 << var1_11 * 8 >>> 56);
                }
                var0_10.init(2, (Key)v7.generateSecret(new DESKeySpec(v9)), new IvParameterSpec(new byte[8]));
                var6_12 = new long[2];
                var3_13 = 0;
                var4_14 = "h\u00fa\u00bd\u00c1\u00e3\u00d8l\u00f4%8\u0098\u00d6\u00f6\u00932K";
                var5_15 = "h\u00fa\u00bd\u00c1\u00e3\u00d8l\u00f4%8\u0098\u00d6\u00f6\u00932K".length();
                var2_16 = 0;
                while (true) {
                    break block15;
                    break;
                }
lbl76:
                // 1 sources

                while (true) {
                    var6_12[v10] = ((long)var10_19[0] & 255L) << 56 | ((long)var10_19[1] & 255L) << 48 | ((long)var10_19[2] & 255L) << 40 | ((long)var10_19[3] & 255L) << 32 | ((long)var10_19[4] & 255L) << 24 | ((long)var10_19[5] & 255L) << 16 | ((long)var10_19[6] & 255L) << 8 | (long)var10_19[7] & 255L;
                    if (var2_16 < var5_15) continue;
                    break block16;
                    break;
                }
            }
            var7_17 = var4_14.substring(var2_16, var2_16 += 8).getBytes("ISO-8859-1");
            v10 = var3_13++;
            var8_18 = ((long)var7_17[0] & 255L) << 56 | ((long)var7_17[1] & 255L) << 48 | ((long)var7_17[2] & 255L) << 40 | ((long)var7_17[3] & 255L) << 32 | ((long)var7_17[4] & 255L) << 24 | ((long)var7_17[5] & 255L) << 16 | ((long)var7_17[6] & 255L) << 8 | (long)var7_17[7] & 255L;
            var10_19 = var0_10.doFinal(new byte[]{(byte)(var8_18 >>> 56), (byte)(var8_18 >>> 48), (byte)(var8_18 >>> 40), (byte)(var8_18 >>> 32), (byte)(var8_18 >>> 24), (byte)(var8_18 >>> 16), (byte)(var8_18 >>> 8), (byte)var8_18});
            while (true) { break; }
        }
        CommandImpl4.h = var6_12;
        CommandImpl4.i = new Integer[2];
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5C3E;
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
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl4", exception);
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
            CommandImpl4.d[n2] = CommandImpl4.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = CommandImpl4.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5CD0;
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = h[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/CommandImpl4", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            CommandImpl4.i[n2] = n3;
        }
        return i[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = CommandImpl4.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (CommandImpl4.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 51;
            case 1 -> 56;
            case 2 -> 34;
            case 3 -> 18;
            case 4 -> 30;
            case 5 -> 47;
            case 6 -> 38;
            case 7 -> 2;
            case 8 -> 29;
            case 9 -> 54;
            case 10 -> 12;
            case 11 -> 33;
            case 12 -> 41;
            case 13 -> 31;
            case 14 -> 45;
            case 15 -> 13;
            case 16 -> 28;
            case 17 -> 24;
            case 18 -> 57;
            case 19 -> 23;
            case 20 -> 21;
            case 21 -> 3;
            case 22 -> 46;
            case 23 -> 0;
            case 24 -> 14;
            case 25 -> 25;
            case 26 -> 15;
            case 27 -> 48;
            case 28 -> 39;
            case 29 -> 1;
            case 30 -> 32;
            case 31 -> 52;
            case 32 -> 16;
            case 33 -> 60;
            case 34 -> 36;
            case 35 -> 8;
            case 36 -> 17;
            case 37 -> 11;
            case 38 -> 59;
            case 39 -> 20;
            case 40 -> 10;
            case 41 -> 27;
            case 42 -> 44;
            case 43 -> 63;
            case 44 -> 58;
            case 45 -> 7;
            case 46 -> 53;
            case 47 -> 6;
            case 48 -> 43;
            case 49 -> 19;
            case 50 -> 55;
            case 51 -> 37;
            case 52 -> 62;
            case 53 -> 49;
            case 54 -> 40;
            case 55 -> 4;
            case 56 -> 26;
            case 57 -> 42;
            case 58 -> 5;
            case 59 -> 9;
            case 60 -> 35;
            case 61 -> 61;
            case 62 -> 22;
            default -> 50;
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
        CommandImpl4.l[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = k;
        k[0] = "$}/\u001e*o$}8B&`>68\\&u9Gl\u0004q";
        objectArray[1] = "kbS/PokbDs\\`q)Dm\\uvX\u00163\u00041";
        objectArray[2] = "\\\r=L\u001b W\u0002,\u0003q#C\u000e'H";
        objectArray[3] = Double.TYPE;
        CommandImpl4.l[3] = "java/lang/Double";
        objectArray[4] = "\u0015\u0013\u001dVM'\u0015\u0013\n\nA(\u000fX\n\u0014A=\b)[L\u0013";
        objectArray[5] = Boolean.TYPE;
        CommandImpl4.l[5] = "java/lang/Boolean";
        objectArray[6] = "E6i e\rE6~|i\u0002_}~bi\u0017X\f.?8";
        objectArray[7] = Void.TYPE;
        CommandImpl4.l[7] = "java/lang/Void";
        objectArray[8] = "c1\"\bdJh>3G\u0007G}8";
        objectArray[9] = "\u001b 8YGD\u0007::\u0005]P\u00179q\u0014YX\u0011<+YTA\u001d|*\u0003\\]\u0007|0\u0015_T\u0017&,Ye]\u0015+:\u0005xT\u0007!>\u0010P";
        objectArray[10] = "\f6si'*\u00079b&Z2\u0014>ko";
        objectArray[11] = ",iAN\u0007t,iV\u0012\u000b{6\"V\f\u000bn1S\u0003SR";
        objectArray[12] = "\t\t\u0017\u0014\bB\u0015\u0013\u0015H\u0012V\u0005\u0010^Y\u0016^\u0003\u0015\u0004\u0014\u0013Z\u0016\u0017^\u0102";
        objectArray[13] = "rT/c\u000ejrT8?\u0002eh\u001f8!\u0002ponm~W";
        objectArray[14] = "bH}!)EbHj}%Jx\u0003jc%_\u007fr;:}\u001a";
        objectArray[15] = ",#3\u0017h5091Kr! :zZu2&\u007f'\\n4*?3\u0017I%7%=W}";
        objectArray[16] = ":H\u0004\u0018\u0005\u0003&R\u0006D\u001f\u00176QMU\u001b\u001f0T\u0017\u0018\u001e\u001b%VM\u02d2";
        objectArray[17] = "\b\u001epIHP\b\u001eg\u0015D_\u0012Ug\u000bDJ\u0015$5R\u0014";
        objectArray[18] = Float.TYPE;
        CommandImpl4.l[18] = "java/lang/Float";
        objectArray[19] = "\u001f:f\u001bR\u0012\u0003 dGH\u0006\u0013#/VL\u000e\u0015&u\u001bI\n\u0000$/\u0149";
        objectArray[20] = "Mt\u001a\u0014@n8T\u0011\u001bQ!YZ\u001a\u0010U{-";
        objectArray[21] = "/<xl[23&z0A&#%1!E.% klH7)`X.F%!\"l";
        objectArray[22] = "\u001b@\u000bza2\u0007Z\t&{&\u0017YB7|5\u0011\u001c\u000f;~*\u0015\\\bzR%\u0007F\u001e5p37]\u00019r)\u0010";
        objectArray[23] = "$[\u0017JR|Q{\u001cEC3,c\u000fBJzD";
        objectArray[24] = "p##>\u0007U{,2qf[p'6+";
        objectArray[25] = "p<\u007f\u0002\n\u0014q;5i\u0003\u001a5>\"\u00051Jycyi_\u001dyg4V\b\u000f/'E";
        objectArray[26] = "A\u0004bA1\u001b\tCkU\t\u001e\u0012Y'TN\u000e{\u0007:Dn\u0018\u0012L$\u0004t`A\u0004bA1\u001b\tCkU\t";
        objectArray[27] = "X\u0014X-\u0010p\u000f\u0006\u000ema*\f\u0002\bs\r\u0018^EQ$POZFS-\u0003p\u001f\u001b\u0012ta";
        objectArray[28] = "A\u001bBR_v@\u001c\b9]t\u0015\u001d\u0014n\u000e$GGx\u0005\u000bwD\u0018@\u0000W{B";
        objectArray[29] = "\u001cf\u001a\u00014H\u001bn\u0019C\nAAh\u001dU]\u0016\u001f?E93M\u001an\u0015Z2JP";
        objectArray[30] = "i\u000e%&)Z>\u001csfX\u0000=\u0018ux42mT,#X_0\u0019rg1\u0014.Yh\u001fb\u0005-\u0003mv)\u001bm\u0019\u0015%8\u00187\u001c|n&X-d(rbY-\u0018om9\u0007P";
        objectArray[31] = "a\u0014ok\u0015[9\u0015-5{\t6\tP`\u001b\u001d;\n9+\u0005]!rj:\u0006\u0007$\u001b!$F\u001d\\";
        objectArray[32] = "\u001c\u001f\u0015;--\u001a\u001fF5R=\"A\u001a2mq@CA'>\u0011\u001d@Ah2s\u001f\u001bT;R";
        objectArray[33] = "\u0019+*c\u001d3\u001e#)!#:D%-7tm\u001bxv[\u001c3Wv($RlK+";
        objectArray[34] = "Z\u0019\\\u001f:>\r\u000b\n_Kd\u000e\u000f\fA'VYO\\\u001c{\u0001_K\u000e\u001a*9Z\u0017\u0002\u001cK";
        objectArray[35] = "\u001d\b#\\$\"QMtO\u0015\u01d6-I{[*yOK Ny\u0019\u0010\u001b\u007f\u0002heW\u0004$\\\u0015";
        objectArray[36] = "\u0012\u0005\u0001\u001cJv^@V\u000f{\u02c2\"DY\u001bD-@F\u0002\u000e\u0017M";
        objectArray[37] = "N\u001e)~_]\u0011O(2#\u0004\u0012\u000b+%O6BMtr\u001ca\u0016H\"}O\u001f\u0016\t,8#\\\u0012Mw?_\u001b\r\u0016)B";
        objectArray[38] = "!\u001c\u001f\u0002\u0011\u0017v\u000eIB`Mu\nO\\\f\u007f\"M\u0014\u0002_(\"\u0016R\\\u0018Ai\b\u0012F`";
        objectArray[39] = "u\u001c7}#vx\u0000=;\u0019\u0512\u001cZug%r$_)k#\u0013";
        objectArray[40] = "{L\u0019\u0012}\b#M[L\u0013X+KB#)S;M^JbM{W&\u0019sN!RORm\u000e;*";
        objectArray[41] = "^}\u0018yn>Lb\u0013z\u0010o\\t+fqoKu\u0019\u0002\u007fm\u0000~Yb|:@jb?}<\fe\u001exbgR\u0018";
        objectArray[42] = "_,3+j}^|$6Zo5*03(f\u0004;0q'\u0006_28;:7N2z4Z";
        objectArray[43] = "\u0003[f;^\u0003TI0{/YWM6eCk\u0001\u000fj?\u0013<V\f1lHF\u0006P/i/";
        objectArray[44] = "X\u001f)pt\\Y\u0018c\u001bv^\f\u0019\u007fL#\u000e]A\u0013*q]]\u0001/u \\\u0011";
        objectArray[45] = "\u001dk\u0007ol\u001bJyQ/\u001dAI}W1qs\u001e:\fo-$\u001eaJ1eMU\u007f\n+\u001d";
        objectArray[46] = "('Lz\u0017[\u007f5\u001a:f\u0001|1\u001c$\n3*s@~[d}p\u001b-\u0001\u001e-,\u0005(f";
        objectArray[47] = "G.6>3\u0001[!v,\r\u0145+|4*2\fI~o?al\u0014}opm\u000e\u0016&z#\r";
        objectArray[48] = " TZ\u0018n&\"\u000fOK\u000e*x\u0010ZNrD TZ\u0018n&\"\u000fOK\u000e)v\u0014DBo;n\u000e\u0000'1zzU_E3!o\u0006?";
        objectArray[49] = "ww\u001e-5\u0005 eHmD_#aNs(mt&\u0015.}:t}Ss<S?c\u0013iD";
        Object[] objectArray2 = objectArray;
        objectArray[50] = "R\u001b)fi\nEX$$\u0002TTft~a\t\u0001\u0001svbK";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = CommandImpl4.m(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                CommandImpl4.k[n] = clazz = Class.forName(CommandImpl4.l[n]);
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
        Field field = CommandImpl4.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = CommandImpl4.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = CommandImpl4.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = CommandImpl4.l[n];
            int n2 = string.indexOf(8);
            Class clazz = CommandImpl4.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = CommandImpl4.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = CommandImpl4.g(clazz3, string2, clazz2)) != null) {
                    CommandImpl4.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = CommandImpl4.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        CommandImpl4.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = CommandImpl4.n(1725949760447318L, 0L);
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
        Method method = CommandImpl4.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = CommandImpl4.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = CommandImpl4.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = CommandImpl4.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = CommandImpl4.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = CommandImpl4.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = CommandImpl4.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        CommandImpl4.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = CommandImpl4.n(1725949760447318L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = CommandImpl4.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        CommandImpl4.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = CommandImpl4.n(1725949760447318L, 0L);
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
            if (c == '\u00fd' || c == '\u00f1' || c == 'v' || c == '\u00a5') {
                field = CommandImpl4.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fd' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f1' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'v' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = CommandImpl4.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e7' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ce' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = CommandImpl4.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/CommandImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl4.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(CommandImpl4.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(CommandImpl4.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T b(Object... args) { return null; }
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
}

