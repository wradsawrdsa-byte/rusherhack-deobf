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
import java.net.URI;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2558;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.Rusherhack$130;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class creditsCommand
extends Command {
    private final class_2561[] invoke79;
    private static final long b;
    private static final String[] c;
    private static final String[] d;
    private static final Map g;
    private static final long[] h;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    public creditsCommand() {
        super("credits", "Get a list of contributors and their contributions");
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = b ^ 0x554A92DF5E00L;
                    String string = Rusherhack$130.field273();
                    long unused0 = 0x22A8BE14A1C5841CL ^ l;
                    long unused1 = 0x11AEA1B138846103L ^ l;
                    class_2561[] class_2561Array = new class_2561[9];
                    long unused2 = 0x63B1EB8EE2E1C2F5L ^ l;
                    long unused3 = 0x7EA3565B5E438571L ^ l;
                    class_2561Array[2 & 5] = class_2561.method_43470("John200410 - Founder / CEO / Developer").method_27696(class_2583.field_24360.method_36139((int)65535).method_10958(new class_2558.class_10608(URI.create("credits"))));
                    long unused4 = 0x509A97863EEB012AL ^ l;
                    long unused5 = 0x6BA511A964966D8BL ^ l;
                    class_2561Array[3 & 5] = class_2561.method_43470("historian - Contributor").method_27696(class_2583.field_24360.method_10958(new class_2558.class_10608(URI.create("Get a list of contributors and their contributions"))));
                    long unused6 = 0x6D7E3CBB1185A34EL ^ l;
                    long unused7 = 0x7D7750D74DBD7CC4L ^ l;
                    class_2561Array[2] = class_2561.method_43470("charlie353535 - Background Particles").method_27696(class_2583.field_24360.method_10958(new class_2558.class_10608(URI.create(RusherhackImpl26.field571("/#3'4mhx >3?25i4(:h4/65;.2tbtbtb")))));
                    long unused8 = 0x27BED4107F6899B3L ^ l;
                    long unused9 = 0x5F23BAB0102FC0FCL ^ l;
                    class_2561Array[3] = class_2561.method_43470("jagrosh - DiscordIPC").method_27696(class_2583.field_24360.method_10958(new class_2558.class_10608(URI.create(RusherhackImpl26.field571("<enc:2f930be7>")))));
                    long unused10 = 0x17DCE29A27945819L ^ l;
                    long unused11 = 0x247CC11A53324BE8L ^ l;
                    class_2561Array[4] = class_2561.method_43470("Experience.Monks - Gaussian Blur GLSL shader").method_27696(class_2583.field_24360.method_10958(new class_2558.class_10608(URI.create(RusherhackImpl26.field571("<enc:4f241437>")))));
                    long unused12 = 0x26F74E00A01B2023L ^ l;
                    long unused13 = 0x59D3C9802A787418L ^ l;
                    class_2561Array[5] = class_2561.method_43470("Shadow_Fiend - 3d Line shader").method_27696(class_2583.field_24360.method_10958(new class_2558.class_10608(URI.create(RusherhackImpl26.field571("?3#7$}xh0.#/\"%y$8*x/f3:s96&")))));
                    long unused14 = 0x2DFA23A815887F27L ^ l;
                    long unused15 = 0x4FAD70FBB8CAE403L ^ l;
                    class_2561Array[6] = class_2561.method_43470("etianl - Discovery of NewChunks Palette mode").method_27696(class_2583.field_24360.method_10958(new class_2558.class_10608(URI.create(RusherhackImpl26.field571("?3#7$}xh0.#/\"%y$8*x\"#.6);")))));
                    long unused16 = 0x49BD4AADDFF66B2FL ^ l;
                    long unused17 = 0x345933E5108C8764L ^ l;
                    class_2561Array[7] = class_2561.method_43470("rfresh - Help with NewChunks Palette mode").method_27696(class_2583.field_24360.method_10958(new class_2558.class_10608(URI.create(RusherhackImpl26.field571("?3#7$}xh0.#/\"%y$8*x51524?ux")))));
                    long unused18 = 0x1909998F76A44F04L ^ l;
                    long unused19 = 0x6C619E4A9B4B1ABL ^ l;
                    class_2561Array[8] = class_2561.method_43470("weisJ - JSVG SVG rasterizer").method_27696(class_2583.field_24360.method_10958(new class_2558.class_10608(URI.create(RusherhackImpl26.field571("<enc:7be55279>")))));
                    this.invoke79 = class_2561Array;
                    String[] stringArray = new String[6];
                    long unused20 = 0x250708008F5E4435L ^ l;
                    stringArray[3 >> 2] = "contributors";
                    long unused21 = 0x556E267DDADFB368L ^ l;
                    stringArray[2 ^ 3] = RusherhackImpl26.field571("4(93%.52#.8)$");
                    long unused22 = 0x30C380AC7A84FFFFL ^ l;
                    stringArray[2] = "author";
                    long unused23 = 0x1986DE9B38425CF0L ^ l;
                    stringArray[3] = RusherhackImpl26.field571("62#/85$");
                    long unused24 = 0x56BDD8EE4298CEF8L ^ l;
                    stringArray[4] = "credit";
                    long unused25 = 0x17652286BBC1FAD3L ^ l;
                    stringArray[5] = RusherhackImpl26.field571("$%\"3");
                    this.addAliases(stringArray);
                    String string2 = string;
                    try {
                        try {
                            if (string2 != null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw creditsCommand.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw creditsCommand.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    @CommandExecutor
    public class_2561 field82() {
        Object object;
        long l;
        block4: {
            class_5250 class_52502;
            int n;
            l = b ^ 0x5F9B9135BA6CL;
            creditsCommand c_B90E68 = class_52503;
            long unused0 = 0x7FC279C288714E15L ^ l;
            class_5250 class_52503 = class_2561.method_43470("Credits: ");
            String string = Rusherhack$130.field273();
            class_2561[] class_2561Array = c_B90E68.invoke79;
            int n2 = c_B90E68.invoke79.length;
            int n3 = n = 5 >> 3;
            while (n3 < n2) {
                class_2561 class_25612 = class_2561Array[n];
                try {
                    long unused1 = 0x28ABB1EFA2F4E0CCL ^ l;
                    object = class_52503.method_27693(RusherhackImpl26.field571("]gw"));
                    ++n;
                    class_52502 = class_52503.method_10852(class_25612);
                    if (string != null) {
                        n3 = n;
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw creditsCommand.a(class_1512);
                }
            }
            Object object2 = class_52503;
            object = object2;
            long unused2 = 0x115727B006A9897BL ^ l;
            class_52502 = ((class_5250)object2).method_27693("\\n\\n");
        }
        long unused3 = 0x31DB5E53622FD6BAL ^ l;
        class_52503.method_27693(RusherhackImpl26.field571("<enc:27c243a3>"));
        return object;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2520;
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
                throw new RuntimeException("org/rusherhack/client/impl/creditsCommand", exception);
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
            creditsCommand.d[n2] = creditsCommand.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = creditsCommand.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/creditsCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4F57;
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
                throw new RuntimeException("org/rusherhack/client/impl/creditsCommand", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            creditsCommand.i[n2] = n3;
        }
        return i[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = creditsCommand.b(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/creditsCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (creditsCommand.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 4;
            case 1 -> 41;
            case 2 -> 3;
            case 3 -> 42;
            case 4 -> 37;
            case 5 -> 9;
            case 6 -> 7;
            case 7 -> 22;
            case 8 -> 11;
            case 9 -> 59;
            case 10 -> 5;
            case 11 -> 40;
            case 12 -> 0;
            case 13 -> 15;
            case 14 -> 8;
            case 15 -> 26;
            case 16 -> 25;
            case 17 -> 52;
            case 18 -> 17;
            case 19 -> 53;
            case 20 -> 46;
            case 21 -> 35;
            case 22 -> 47;
            case 23 -> 44;
            case 24 -> 49;
            case 25 -> 14;
            case 26 -> 16;
            case 27 -> 18;
            case 28 -> 6;
            case 29 -> 39;
            case 30 -> 36;
            case 31 -> 24;
            case 32 -> 1;
            case 33 -> 2;
            case 34 -> 43;
            case 35 -> 19;
            case 36 -> 57;
            case 37 -> 34;
            case 38 -> 54;
            case 39 -> 33;
            case 40 -> 48;
            case 41 -> 12;
            case 42 -> 61;
            case 43 -> 63;
            case 44 -> 13;
            case 45 -> 50;
            case 46 -> 45;
            case 47 -> 10;
            case 48 -> 56;
            case 49 -> 21;
            case 50 -> 29;
            case 51 -> 62;
            case 52 -> 28;
            case 53 -> 58;
            case 54 -> 23;
            case 55 -> 27;
            case 56 -> 51;
            case 57 -> 60;
            case 58 -> 30;
            case 59 -> 55;
            case 60 -> 20;
            case 61 -> 32;
            case 62 -> 38;
            default -> 31;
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
        creditsCommand.l[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = k;
        k[0] = "t/PKiZh5R\u0017sNx6\u0019\u0006t]~sD\u0000o[r3PKHJo)^\u000b|";
        objectArray[1] = Boolean.TYPE;
        creditsCommand.l[1] = "java/lang/Boolean";
        objectArray[2] = "Y\"$YLhY\"3\u0005@gCi3\u001b@rD\u0018bB\u00192";
        objectArray[3] = Integer.TYPE;
        creditsCommand.l[3] = "java/lang/Integer";
        objectArray[4] = "aD\f@?\u0013nQTtC4";
        objectArray[5] = "\u0015mI?:6\u001ebXpG.\reQ9";
        objectArray[6] = "mPU+\u0007MqJWw\u001dYaI\u001cf\u0019QgLF+\u001cUrN\u001c\u00bf";
        objectArray[7] = "Zd%x\u0002[F~'$\u0018OV}l5\u001f\\P8!9\u001dCTx&x1LFb07\u0013Zvy/;\u0011@Q";
        objectArray[8] = "@S\u0003i4\u00145s\bf%[Hk\u001ba,\u0012 ";
        objectArray[9] = Void.TYPE;
        creditsCommand.l[9] = "java/lang/Void";
        objectArray[10] = "\u0016_|s9\u0003\u0016_k/5\f\f\u0014k15\u0019\u000be:haR";
        objectArray[11] = "\"P!dx/>J#8b;.Ih)f3(L2dk*$\f3#$-$L\"%}t\u001aK(.e-\u001bK#=B;#F*/x\u0018,Q#";
        objectArray[12] = "j\u0014|A.\u0011j\u0014k\u001d\"\u001ep_k\u0003\"\u000bw.=]vH";
        objectArray[13] = "gc?\u0014dOgc(Hh@}((VhUzYy\u000f?\u0017";
        objectArray[14] = "&K/FDT:Q-\u001a^@*Rf\u000bZH,W<F_L9Uf\u00a9";
        objectArray[15] = "3W/m\u0003&/M-1\u00192?Nf \u001d:9K<m\u0018>,If\u0493";
        objectArray[16] = "W6=D]\bW6*\u0018Q\u0007M}*\u0006Q\u0012J\fx_\u0001";
        objectArray[17] = "\u00076\u001c\u00159|1\u0013\u001c\u0015. =\u001c\u0006^.>=\t\u0001/\u007fgjKI";
        objectArray[18] = "$26O\u000e;/='\u0000o5$6#Z";
        objectArray[19] = "@\\\u000bD[B\u0011V\r+\u053e<\u0017^E\u0016BG\u0015\u0000\u0019T?";
        objectArray[20] = "p% \u0016{{&&$V\u0014g$>#\u000exUr|zR%\u0002ssz\u0017vb8+*R\u0014;.!<\u0006mm-%|i";
        objectArray[21] = "\\=R{\u001ai\u0002nI(qb\u001d9^m\u001c\t\\2VxKt\u001e4Wrq2\u000e1]z\u0011l]*\u000e\u0011";
        objectArray[22] = "y\u0004cjXv2\n3j'.$\u001ajaK\u001csY47\u001cKr\u0000ko\u001d60\u0006je'{+\u000ffy\u001a0%_f\u0006";
        objectArray[23] = "p\u000e<bQ\u0014\"\u000f8p0\u023bLN`mY_1\fflSe";
        objectArray[24] = "\u0010>?\u000bSBM=\"\u001b\"\u0011@,\u0006\u0012C\u0011W-4v\u001f\u001a\\ #\n\u001f\nA OHGAU->\u0015D\u001e\u0011@";
        objectArray[25] = "\u0001!^Py\u0014W\"Z\u0010\u0016\bU:]Hz:\u0001~\f\u0012&m\u0007$D\u0017xTH*E\u0014\u0016T_%B@o\u0002\\!\u0002/";
        objectArray[26] = "_AUn1Z\r\u001c\u0014i]\u03e46K\u001326\u0001KZV*/";
        objectArray[27] = "\u001f\u0002b7=&]\u0019g,E` A8',v]\u0003>&&L\u001b\u001c?/\u007f1Y\u001a>%E";
        objectArray[28] = "CJn\u0014c3\bD>\u0014\u001ck\u001eTg\u001fpYI\u00179I\"\u000eJOd\u0007sw\u001cL`G\u001c>\u0011Ak\u0007!u\u001f\u0011kx";
        objectArray[29] = "\u0017Z\u0019\u0012'\u001e\\TI\u0012XFJD\u0010\u00194t\u001e\u0000@Cb#\u0016]\u0016NcOBD\u0019\u001fX\u0013EQ\u001c\u0001eXK\u0001\u001c~";
        objectArray[30] = "\u0004[\u0013<{OPB\u001cm@FXB\u0015k,t\t\u0005I3x#\u000eX\u0014ez^L^\u0015o@\u0013WW\u0019s}XY\u0007\u0019\f";
        objectArray[31] = "\u0003B,Q\u0016\r\u001a\u0007 Md\u04c4jE4M\r\b\u0017\u00072L\u00072Q\u00183E^O\u0013\u001e2Od";
        objectArray[32] = "j\u0003&+\u0005H8^g,iJ\u0003\b8~\u0014L:\u001c`b\u0015#i\u00062m\u0006\u001a}^.li";
        objectArray[33] = "RO\u001a\u007fE\u000f\u0003E\u001c\u0010\u01c5q\u0005MT-\\\n\u0007\u0013\bo!OYL\u001c}P\u0012Z\u0013X\u0010";
        Object[] objectArray2 = objectArray;
        objectArray[34] = "ilY#h/?o]c\u000781f^0Pll0\u0004d\u0007o7hE3~94l\u0005";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = creditsCommand.m(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                creditsCommand.k[n] = clazz = Class.forName(creditsCommand.l[n]);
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
        Field field = creditsCommand.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = creditsCommand.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = creditsCommand.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = creditsCommand.l[n];
            int n2 = string.indexOf(8);
            Class clazz = creditsCommand.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = creditsCommand.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = creditsCommand.g(clazz3, string2, clazz2)) != null) {
                    creditsCommand.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = creditsCommand.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        creditsCommand.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = creditsCommand.n(1269374500196568L, 0L);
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
        Method method = creditsCommand.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = creditsCommand.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = creditsCommand.m(l, l2);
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
                String string2 = creditsCommand.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = creditsCommand.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = creditsCommand.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = creditsCommand.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        creditsCommand.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = creditsCommand.n(1269374500196568L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = creditsCommand.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        creditsCommand.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = creditsCommand.n(1269374500196568L, 0L);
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
            if (c == 'J' || c == 'h' || c == '\u00d2' || c == '\u00a3') {
                field = creditsCommand.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'J' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = creditsCommand.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'C' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = creditsCommand.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/creditsCommand" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(creditsCommand.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(creditsCommand.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(creditsCommand.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

