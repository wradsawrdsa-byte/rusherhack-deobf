/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 */
package org.rusherhack.client.api.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileReader;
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
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.local.LocalAccess;

public class JsonConfiguration
extends Configuration {
    public static final Gson GSON;
    private static int field221;
    private static final long b;
    private static final String[] h;
    private static final String[] i;
    private static final Map j;
    private static final Object[] v;
    private static final String[] w;

    public static JsonConfiguration createConfiguration(String string, String string2) {
        long l = b ^ 0xF9AC1C50380L;
        String string3 = string;
        string = string2;
        string2 = string3;
        return new JsonConfiguration(string2 + "/" + string, new File((File)((Object)JsonConfiguration.g("\u00c0", (Object)JsonConfiguration.g("\u00c0", (Object)JsonConfiguration.g("\u00da", (long)7407417927695376730L, (long)l), (Object)string2, (long)7407677244921551745L, (long)l), (long)7407263997872364606L, (long)l)), string + (String)((Object)".json")));
    }

    public JsonConfiguration(String string, File object) {
        JsonConfiguration jsonConfiguration = object2;
        Object object2 = object;
        object = jsonConfiguration;
    }

    public JsonConfiguration(File object) {
        JsonConfiguration jsonConfiguration = object2;
        Object object2 = object;
        object = jsonConfiguration;
    }

    public static JsonConfiguration createConfiguration(String string) {
        long l = b ^ 0x7F98B16BE949L;
        return new JsonConfiguration(string, new File((File)((Object)JsonConfiguration.g("\u00c0", (Object)JsonConfiguration.g("\u00da", (long)-8357239063794005101L, (long)l), (long)-8357955925871020297L, (long)l)), string + (String)((Object)".json")));
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void read(ISerializable<?> var1_2) {

    }
    static {
        block11: {
            block10: {
                JsonConfiguration.b = RusherhackImpl47.a(-4839729199184191865L, -5324633357554604913L, MethodHandles.lookup().lookupClass()).a(8265873449489L);
                var9 = JsonConfiguration.b ^ 105116822428039L;
                JsonConfiguration.v = new Object[65];
                JsonConfiguration.w = new String[65];
                JsonConfiguration.b();
                JsonConfiguration.j = new HashMap<K, V>(13);
                JsonConfiguration.g("p", (int)0, (long)4381109624465631373L, (long)var9);
                var0_1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
                v0 = SecretKeyFactory.getInstance("DES");
                v1 = new byte[8];
                v2 = v1;
                v1[0] = (byte)(var9 >>> 56);
                for (var1_2 = 1; var1_2 < 8; ++var1_2) {
                    v2 = v2;
                    v2[var1_2] = (byte)(var9 << var1_2 * 8 >>> 56);
                }
                var0_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var7_3 = new String[6];
                var5_4 = 0;
                var4_5 = "\u0089e~l\u0005k\u00a1\u00c2OW=d\u0019\u0010%\u00f6w\u00834\rs\u009a\u00d4\u00e4\u00dd\u00b0\u00b3p\u00e0\u00d7\u0017\u008f\u00c5\rvQe3\u00cfz\u009a4\u0092\u00det\u0095,\u00ae\u00b0\u00d0\u00c1]\u00ae\u00a1\u0013xV`\u00e9\u0095\u00d0\u0016\u000b\u00f1@\u0090\u00b6\u00a1\u00c7&\u00c7\u00f2\u00d58\u00a3\u00c6+\u00bd<\u00ec\u0014\u00f8<\u00dc\u009d\u0089\u0088\u0007cpK\u0007\u00dd\u0018B\u00ad[&}&Lr`z\u0002\u00e5\u00e3\u00d7\u0087A\u00f1\u00b2\u00e7\u000f\u00e3\u00e1\u00be\u00c2\u00df\u00b1\u00d8\b\u00a2:\u000e{\u0088k\u008a\u0010\u00b8\u008b\u00c257\u00af\u00c2g\u0085\u00c5\u00df\u00ddki\u00beT8\u00bf\u00f5>p\u0002\u00ee\u001e.\u00d1\u00dc\u00adt=9\u00e4\u00f3T\u00b1\u00ed,\u00ed\u00d9;:mFmi.\u00b9\u0098^\"\u00b0\u00a0\u00c9\u00f2\u009c$7\u00b3\u001eo`@@\\\u00e3\u00b6\u0084\u00c6=9\u000b\u00da\u0090";
                var6_6 = "\u0089e~l\u0005k\u00a1\u00c2OW=d\u0019\u0010%\u00f6w\u00834\rs\u009a\u00d4\u00e4\u00dd\u00b0\u00b3p\u00e0\u00d7\u0017\u008f\u00c5\rvQe3\u00cfz\u009a4\u0092\u00det\u0095,\u00ae\u00b0\u00d0\u00c1]\u00ae\u00a1\u0013xV`\u00e9\u0095\u00d0\u0016\u000b\u00f1@\u0090\u00b6\u00a1\u00c7&\u00c7\u00f2\u00d58\u00a3\u00c6+\u00bd<\u00ec\u0014\u00f8<\u00dc\u009d\u0089\u0088\u0007cpK\u0007\u00dd\u0018B\u00ad[&}&Lr`z\u0002\u00e5\u00e3\u00d7\u0087A\u00f1\u00b2\u00e7\u000f\u00e3\u00e1\u00be\u00c2\u00df\u00b1\u00d8\b\u00a2:\u000e{\u0088k\u008a\u0010\u00b8\u008b\u00c257\u00af\u00c2g\u0085\u00c5\u00df\u00ddki\u00beT8\u00bf\u00f5>p\u0002\u00ee\u001e.\u00d1\u00dc\u00adt=9\u00e4\u00f3T\u00b1\u00ed,\u00ed\u00d9;:mFmi.\u00b9\u0098^\"\u00b0\u00a0\u00c9\u00f2\u009c$7\u00b3\u001eo`@@\\\u00e3\u00b6\u0084\u00c6=9\u000b\u00da\u0090".length();
                var3_7 = 64;
                var2_8 = -1;
lbl24:
                // 2 sources

                while (true) {
                    v3 = ++var2_8;
                    v4 = var4_5.substring(v3, v3 + var3_7);
                    v5 = -1;
                    break block10;
                    break;
                }
lbl29:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = JsonConfiguration.b(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        continue;
                    }
                    var4_5 = "x\u00ce\u0092\u00b4p^\u0093]\u00cc\u0087\rHL\t\u009dQ@\u0080\u00bc\u0096\u001dg\u007fa\u00d4z`\u00d54\u00f3\u00d5\u00f2\u0084U^\u00caM\u00a1RK\u00d8\u001a\u0001v\u0007\u0098t\u00b1S\u0002#H3Q\u0081X,\u00e0\u009e\u00e0\u009f\u0083\u0091\u00b5\u00f9B\u00ff\u0015B\u0001\u0097R\u008eZ&\u00f2qvS\u00c2^";
                    var6_6 = "x\u00ce\u0092\u00b4p^\u0093]\u00cc\u0087\rHL\t\u009dQ@\u0080\u00bc\u0096\u001dg\u007fa\u00d4z`\u00d54\u00f3\u00d5\u00f2\u0084U^\u00caM\u00a1RK\u00d8\u001a\u0001v\u0007\u0098t\u00b1S\u0002#H3Q\u0081X,\u00e0\u009e\u00e0\u009f\u0083\u0091\u00b5\u00f9B\u00ff\u0015B\u0001\u0097R\u008eZ&\u00f2qvS\u00c2^".length();
                    var3_7 = 16;
                    var2_8 = -1;
lbl38:
                    // 2 sources

                    while (true) {
                        v6 = ++var2_8;
                        v4 = var4_5.substring(v6, v6 + var3_7);
                        v5 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl43:
                // 1 sources

                while (true) {
                    var7_3[var5_4++] = JsonConfiguration.b(var8_9).intern();
                    if ((var2_8 += var3_7) < var6_6) {
                        var3_7 = var4_5.charAt(var2_8);
                        continue;
                    }
                    break block11;
                    break;
                }
            }
            var8_9 = var0_1.doFinal(v4.getBytes("ISO-8859-1"));
            switch (v5) {
                default: {
                    break;                }
                case 0:
lbl55:
                // 1 sources

                break;            }
        }
        JsonConfiguration.h = var7_3;
        JsonConfiguration.i = new String[6];
        JsonConfiguration.GSON = JsonConfiguration.g("\u00c0", (Object)JsonConfiguration.g("\u00c0", (Object)JsonConfiguration.g("\u00c0", (Object)new GsonBuilder(), (long)4380144630871400586L, (long)var9), (long)4380301817132052139L, (long)var9), (long)4380547191412107482L, (long)var9);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void write(ISerializable<?> var1_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: non catch before exception catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2354)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void field271(int n) {
        field221 = n;
    }

    public static int invoke98() {
        return field221;
    }

    public static int string64() {
        int n = JsonConfiguration.invoke98();
        try {
            if (n == 0) {
                return 123;
            }
        }
        catch (class_151 class_1512) {
            throw JsonConfiguration.a(class_1512);
        }
        return 0;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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

    private static String b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2567;
        if (i[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])j.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/config/JsonConfiguration", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = h[n2].getBytes("ISO-8859-1");
            JsonConfiguration.i[n2] = JsonConfiguration.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return i[n2];
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = JsonConfiguration.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/config/JsonConfiguration" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (w[n3] != null) {
            return n3;
        }
        Object object = v[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 21;
            case 1 -> 38;
            case 2 -> 32;
            case 3 -> 57;
            case 4 -> 4;
            case 5 -> 20;
            case 6 -> 40;
            case 7 -> 0;
            case 8 -> 2;
            case 9 -> 43;
            case 10 -> 28;
            case 11 -> 34;
            case 12 -> 13;
            case 13 -> 30;
            case 14 -> 3;
            case 15 -> 52;
            case 16 -> 26;
            case 17 -> 59;
            case 18 -> 46;
            case 19 -> 42;
            case 20 -> 18;
            case 21 -> 55;
            case 22 -> 58;
            case 23 -> 10;
            case 24 -> 6;
            case 25 -> 19;
            case 26 -> 63;
            case 27 -> 14;
            case 28 -> 50;
            case 29 -> 15;
            case 30 -> 62;
            case 31 -> 17;
            case 32 -> 49;
            case 33 -> 9;
            case 34 -> 61;
            case 35 -> 39;
            case 36 -> 53;
            case 37 -> 12;
            case 38 -> 27;
            case 39 -> 8;
            case 40 -> 16;
            case 41 -> 31;
            case 42 -> 1;
            case 43 -> 33;
            case 44 -> 41;
            case 45 -> 22;
            case 46 -> 24;
            case 47 -> 60;
            case 48 -> 47;
            case 49 -> 44;
            case 50 -> 54;
            case 51 -> 35;
            case 52 -> 37;
            case 53 -> 7;
            case 54 -> 51;
            case 55 -> 48;
            case 56 -> 36;
            case 57 -> 56;
            case 58 -> 5;
            case 59 -> 45;
            case 60 -> 29;
            case 61 -> 25;
            case 62 -> 23;
            default -> 11;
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
        JsonConfiguration.w[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = v;
        v[0] = "`vp\u007f!\u0002|lr#;\u0016lo92?\u001ejjc\u007f2\u0007f*t>=\u0011fc9\u0012<\u0019imp$!\u0016{mx?";
        objectArray[1] = "D\u0014\u001bn*\u0001G\u001aCim\u0003K[=np\u0007";
        objectArray[2] = "o\u0013\u000e>Akj\\>6\u0003g";
        objectArray[3] = "G[N.\"\u0014LT_a_\f_SV(";
        objectArray[4] = "\u0006\u0017y^7\u0003\n\u001fx\u0015~\u000b\u0016\u0017z^\u001a\u001f\n\u0016D\u0011\"\u001f\u0000\n";
        objectArray[5] = "*]8b\u000b)&U9)B!:];b\u001f2;W4!B\f:];\u001e\t'-W'";
        objectArray[6] = "A{G\u001680MsF]q8Q{D\u0016\u0015,MzoT:2Gz^";
        objectArray[7] = Void.TYPE;
        JsonConfiguration.w[7] = "java/lang/Void";
        objectArray[8] = ".G\\rje2]^.pq\"^\u0015?ty$[Ory`(\u001bX3vv(R\u0015\u0016k\u007f/vT2~y&@I=ly.[";
        objectArray[9] = "?[qFA\u000e4T`\t;\n'UpF\r\u000e0";
        objectArray[10] = "\f'!/>\u0007\u0000/ dw\u000f\u001c'\"/\u001e\u001b\u0000&";
        objectArray[11] = "f>J|)_cqnxfRi-";
        objectArray[12] = "@M\u0011t\u007f[\\W\u0013(eOLTX9b\\J\u0011\u001a5jIFQ\u0011tDb@X";
        objectArray[13] = "ZA);\u0010\u001d/a\"4\u0001RNo)?\u0005\b:";
        objectArray[14] = "fFm/fJz\\os|^j_$bxVlZ~/uO`\u001a\u007fu}Sz\u001aCuqR\\@cmg";
        objectArray[15] = "7Utr\u0012N+Ov.\bZ;L=?\u000fI=\t\u007f3\u0007\\1Itr)w7@t9\u0012";
        objectArray[16] = Boolean.TYPE;
        JsonConfiguration.w[16] = "java/lang/Boolean";
        objectArray[17] = "S\u0014\fQk{O\u000e\u000e\rqo_\rE\u001cv|YH\u0018\u001akg]\n\u0002\u0005| u5\u000e\rpoP\u000f\u0011\u001e{bY";
        objectArray[18] = "\u000eQL_\u0019n\u0005^]\u0010x`\u000eUYJ";
        objectArray[19] = "/4-\u000b0\u001f3./W*\u000b#-dF.\u0003%(>\u000b#\u001a)h?Ll/,#'@,\u001e\b'$A.\u000f2\u0004+V'";
        objectArray[20] = "\u0000p9AbwuP2Ns8\bH!Izq`";
        objectArray[21] = "D\u0018\n]\u000b.H\u0010\u000b\u0016B&T\u0018\t]+2H\u0019%\u0006\u0005-C\u0012\u0015";
        objectArray[22] = Integer.TYPE;
        JsonConfiguration.w[22] = "java/lang/Integer";
        objectArray[23] = "n,mt'Mm\"5s`Oac]|eFw";
        objectArray[24] = "Uc\u0006\u001aE( A\u0005\u0014\u001d/gC\tUp&~V#\u000bG aAW";
        objectArray[25] = "h*X\u0013?@d\"YXvHx*[\u0013+[y TPvex*[j*F\u007f G";
        objectArray[26] = "X\u001bQ|\u0013\u0005D\u0001S \t\u0011T\u0002\u00181\r\u0019R\u0007B|\b\u001dG\u0005\u0018\u03fb";
        objectArray[27] = "\u0019,^\u0002o\u0015\u001a\"\u0006\u0005(\u0017\u0016c{\u0017 \u0015\u0017,Z\u0007\u0002\u0014\u00034g\u00135\u0012\u001c#";
        objectArray[28] = "U;'\n?LPt\u0006\u0019xQZ(";
        objectArray[29] = "\u0000*+MI!X:}[&iR>?]||R()J&*@\".^BoX\"'0\u001ar[!|\u000bYc]%D";
        objectArray[30] = "u-\u0016\tE(05\u0016\u0000+'*1\u000b\u000e+qrjN\u001bE!.0\u0017c";
        objectArray[31] = "Gy\u001d@8w\u0001~\u0013\u0001\u0001%y\u007f\u0004Fb\"B9\u0012GoLG1H\u0019ow\u0001'I\u0014\u0001";
        objectArray[32] = "(v=\u0011\u0016:jv'\u0014|`zm\u0014\u0004\u001b`M\u007f?\u0013\u0011|\u0017\"iD\f<{x0\u0011G\u0006,i0\u0015\u0012biq0\u001c|";
        objectArray[33] = "O}AJi]H`T\nUR\u0015hE\r.7\u001cb\u001bK$\f\u0016>V\u001aU";
        objectArray[34] = "c\u0004mu2!uDr>\u000f!kGfO6/7\t7uw<r\u0000\u000bvd\u007f<\u000517w:59kuu{l\u0000t+3y\f\u0000`t?x6As16D";
        objectArray[35] = "\u0015 9byQ\u0012=,\"ETA%\u001a6 V,ca?(G\u00177  &;";
        objectArray[36] = "INI H(@K]7%<x\f\u0004,HlCXE3F\u0010B\u000bY!Y+\u0016JF/%";
        objectArray[37] = "Ip\u00176f\u0017\u000bp\r3\fW\u0011V\u0007?j+Jw\u001c=4\u0010\tf\u001a9\fK\r.\r&sP\u000e{\u0001X1\u0017J*\u00046aK\u0010s|";
        objectArray[38] = "\u000b6=6\rrJ%x?14U\u0013gb\\H\u000b$c;\r\"\f9v{1";
        objectArray[39] = "\u0004bThI+BeZ)p\u024c:4ZoMlScC3\u0017\u0010\u0007f\u0001l\b~W:[5p";
        objectArray[40] = ".yht`j5$whZN\u0010S@P\u0011P\tS[\\Ze!y`+7~|f|";
        objectArray[41] = "Za\u0004G\u000e+Vl\u0000Pi!\\*YU\r;C=8W\u0014$S6QWW&LP";
        objectArray[42] = "N12}m.\b6<<TZ+N\u001dGkq\u001bg1{)q\u0001b";
        objectArray[43] = "Xx+^M\u0011Vtg\b.\u00ae4htTB\u0011]:c@Un";
        objectArray[44] = "Z\u0003\u0015>\u0003-\u001c\u0004\u001b\u007f:i\u001eZ\u0000i:}U\u0007\u0007cKqX\u0003\u0010\u0004\u0007*X\u0005\u0004jWv\u0002\\|";
        objectArray[45] = "pk\u001075\u0006wv\u0005w\t\u0000$v\u0018vdl#tJ6xW)(\u0007g\t";
        objectArray[46] = "Miv\u001cYcJtc\\ef\u0019lKH\u001fd\u0012l]@\u0001dt)jDX5\u001e.wQ\u0018\t";
        objectArray[47] = "4\u0012D4\u000eb(QS\u000b\r5+ Jo\u000fXn\u0017N6^2i\n[vb";
        objectArray[48] = "\u0011n;\u0006\u001c\u001fG12\u001fsN[v,\fs\u0019\u001cl&\nHM]s(vBAEk*\u0004BCBaKKO\u001f\u001ft%\u001b\u0013EF\f";
        objectArray[49] = "}?\u0013F\r}vr\u001d\u000fqc}2)M\u001cdl?)M\u0010~l/\u0017Xqua,\u0000K\u0014~,\"I7";
        objectArray[50] = "#[Ok.g?\u0018XT)'-N\\9\u001e0%_n5&0@\u001eY1\u007fa*\u0019D$?]";
        objectArray[51] = "x+\rCy:sf\u0003\n\u0005$x \u000e[a>g7)Oa;nZ\u0002Cg.i?\t\u000eig\u0015";
        objectArray[52] = "\u0007Nck=PQ\u0011jrR\u0001MVtaRV\nL~gi\u0002KSp\u001boP\u000b\u0012ku?\fQK\u0013";
        objectArray[53] = "O^.<sdT]{0\rpKBo \r&\u0013\u0019*5cvOCsM";
        objectArray[54] = "@\u001b(B.I\\X?}&\u0014L\b*\u0007B\u001a]\u000b*\u0012y\u0019\u0012\r,";
        objectArray[55] = "%7k`\u0007'\"*~ ;1{\u0016g![M%%5m\u0007wd6pd;";
        objectArray[56] = "\u0002)~\u0019f9\u001eji&AD'\u001bPi]O \u000f\\mVD;\u0004\u0011\u001fa8Qi+^r}X";
        objectArray[57] = "S>M\u001cu T#X\\I'\u001a&S]2J\u0000!\u0017\u001d8q\n}ZLI";
        objectArray[58] = "\u0006\u001az\f\u0004\u0019\n\u0017~\u001bc\u0004\u0000P+\r\u0002\u0001\tJ4\u001ac\u0003\u0010U$\u0011\n\u0003SW;w\t\u000eR\u00177L\u0003R\u001fFF";
        objectArray[59] = "\u0005\u001f\u001dgI-]I\u0004;y\u0012dJ\\j\u00143_\u001e\u001du\u001aO^M\u0001g\u0005t\n\f\u001eiy";
        objectArray[60] = "d\u00174g`/%\u0004qn\\o0\u0007h3\"x]F271if\u0012s(?\u0015d\u00174g`/%\u0004qn\\";
        objectArray[61] = "dSXjL>\u007f\u000eGvv\tKfqF=\u001eQseN-\u000fGxz\u000f\u0014>k[\u000fb\u000fctG";
        objectArray[62] = "\u001dp \u0015no_p:\u0010\u00045Ok\t\u0000c5}n*\u0007i)\"v2@v?Rm \u00055SBoq\nz,Yl$\u0006\u0004";
        objectArray[63] = "\u0005p\u001f\u0010\u0001\u0001\u000e=\u0011Y}\u000f\u0012l\u0014\u001d\u0010dWe\u0016\u000f\u0017X\u0015e\f\n}";
        Object[] objectArray2 = objectArray;
        objectArray[64] = "\u001401N0\u0006R&0C^TF,VP&EP-vV3Q*~}\u0011=S\u00118k\u00100=\u0017|1\u0013&SG kJ^";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = JsonConfiguration.e(l, l2);
            object = v[n];
            try {
                if (!(object instanceof String)) break block2;
                JsonConfiguration.v[n] = clazz = Class.forName(w[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = JsonConfiguration.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = JsonConfiguration.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = JsonConfiguration.e(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            String string = w[n];
            int n2 = string.indexOf(8);
            Class clazz = JsonConfiguration.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = JsonConfiguration.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = JsonConfiguration.c(clazz3, string2, clazz2)) != null) {
                    JsonConfiguration.v[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = JsonConfiguration.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        JsonConfiguration.v[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = JsonConfiguration.f(1305824833282962L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = JsonConfiguration.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = JsonConfiguration.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = JsonConfiguration.e(l, l2);
        Object object = v[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = w[n];
                int n3 = string2.indexOf(8);
                clazz3 = JsonConfiguration.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = JsonConfiguration.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = JsonConfiguration.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        JsonConfiguration.v[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = JsonConfiguration.f(1305824833282962L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = JsonConfiguration.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        JsonConfiguration.v[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = JsonConfiguration.f(1305824833282962L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00b5' || c == 'M' || c == '\u00da' || c == 'E') {
                field = JsonConfiguration.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00b5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'M' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00da' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = JsonConfiguration.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'p' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = JsonConfiguration.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/config/JsonConfiguration" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(JsonConfiguration.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(JsonConfiguration.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T g(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

