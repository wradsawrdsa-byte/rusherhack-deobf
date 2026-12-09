/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.exceptions.AuthenticationException
 */
package org.rusherhack.client.impl;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.utils.WebUtils;
import org.rusherhack.client.api.utils.WebUtils$FormBuilder;
import org.rusherhack.client.impl.V;
import org.rusherhack.client.impl.render.ԡ;
import org.rusherhack.client.impl.ô_0;
import org.rusherhack.client.impl.ĳ_0;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.client.impl.ϕ_0;
import org.rusherhack.client.impl.Њ;
import org.rusherhack.client.impl.Ѽ;

/*
 * Renamed from org.rusherhack.client.impl.k
 */
public final class k_0 {
    private static final URI ř;
    private Ѽ y;
    private static final URI ȧ;
    private static final URI և;
    private String ɝ;
    private String Ռ;
    private static final URI ʭ;
    public static final String Ǻ;
    private String l;
    private static final URI Ғ;
    private GameProfile ԟ;
    private static final URI Ԝ;
    private static final URI һ;
    private static final URI ǉ;
    private static boolean Ã;
    private static final long a;
    private static final Map d;
    private static final long e;
    private static final long[] f;
    private static final Long[] g;
    private static final Map h;

    private void γ() {
        GameProfile gameProfile;
        k_0 k_02 = ĳ_02;
        HttpRequest.Builder builder = WebUtils.newRequestBuilder(ʭ);
        String string = "Bearer " + k_02.l;
        HttpRequest.Builder builder2 = HttpRequest.Builder.header(ż_0.ġ("F s=h'n/f!n:i"), string);
        HttpResponse.BodyHandler<ĳ_0> bodyHandler = WebUtils.ofJson(ĳ_0.class);
        HttpResponse<ĳ_0> httpResponse = WebUtils.sendRequest(HttpRequest.Builder.build(), bodyHandler);
        ĳ_0 ĳ_02 = (ĳ_0)HttpResponse.body();
        k_0 k_03 = k_02;
        k_0 k_04 = k_02;
        Object object = ĳ_02;
        k_02.ԟ = gameProfile = new GameProfile(((ĳ_0)object).Τ, ((ĳ_0)object).ӹ);
        k_0.Ǥ(ĳ_02.ӹ);
    }

    /*
     * Exception decompiling
     */
    public void ն(V var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl62 : RETURN - null : trying to set 1 previously set to 2
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public k_0() {
        String string;
        k_0 k_02 = this;
        k_02.l = string = "";
        Object var8_2 = null;
        k_02.y = var8_2;
    }

    /*
     * Exception decompiling
     */
    public void Ҋ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl231 : IFNONNULL - null : trying to set 3 previously set to 12
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    private V Ќ(String object) {
        k_0 k_02 = this;
        try {
            URI uRI = և;
            WebUtils$FormBuilder webUtils$FormBuilder = WebUtils$FormBuilder.create();
            String string = "29868cb5-1806-403e-b176-d3dcd76f3abb";
            WebUtils$FormBuilder webUtils$FormBuilder2 = WebUtils$FormBuilder.add(ż_0.ġ("d9n0i!X<c"), string);
            String string2 = object;
            String string3 = ԡ.Ǥ("G=S*P+]A7^=[");
            WebUtils$FormBuilder webUtils$FormBuilder3 = WebUtils$FormBuilder.add(ż_0.ġ("2u4i!X!~%b"), string3);
            HttpRequest.Builder builder = WebUtils.newFormPostRequest((URI)((Object)WebUtils$FormBuilder.add(ԡ.Ǥ("G=S*P+]A7^=["), string2)), webUtils$FormBuilder3);
            object = HttpRequest.Builder.build();
            HttpResponse.BodyHandler<ϕ_0> bodyHandler = WebUtils.ofJson(ϕ_0.class);
            HttpResponse<ϕ_0> httpResponse = WebUtils.sendRequest((HttpRequest)object, bodyHandler);
            Object object2 = this = (ϕ_0)HttpResponse.body();
            if (ô_0.ĝ()) {
                Object[] objectArray = new Object[2];
                objectArray[3 & 4] = ((ô_0)this).â;
                objectArray[4 ^ 5] = ((ô_0)this).Ѵ;
                Object[] objectArray2 = objectArray;
                throw new Exception(String.format(ż_0.ġ("u'h''pto'pt"), objectArray2));
            }
            k_0 k_03 = k_02;
            String string4 = ((ϕ_0)this).Ⱥ;
            return k_0.Ԥ("d=" + ((ϕ_0)this).Ղ, string4);
        }
        catch (Throwable throwable) {
            throw new AuthenticationException(ԡ.Ǥ("T1Y=QxA74Z?1[xB1A0,Z3P6"), throwable);
        }
    }

    public String М() {
        return this.ɝ;
    }

    public void ˡ(String object) {
        Object object2;
        k_0 k_02 = object3;
        Object object3 = object;
        object = k_02;
        ((k_0)object).Ռ = object2 = object3;
    }

    /*
     * Exception decompiling
     */
    public void Ò(Ѽ var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : RETURN - null : trying to set 3 previously set to 4
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public String Ư() {
        return this.l;
    }

    public String Ʈ() {
        return this.Ռ;
    }

    /*
     * Unable to fully structure code
     */
    static {
        block11: {
            block10: {
                block12: {
                    k_0.a = 94504727302398L;
                    var25 = k_0.a ^ 139139875349644L;
                    k_0.d = new HashMap<K, V>(13);
                    k_0.ĩ(true);
                    var11_1 = Cipher.getInstance("DES/CBC/NoPadding");
                    v0 = SecretKeyFactory.getInstance("DES");
                    v1 = new byte[8];
                    v2 = v1;
                    v1[0] = (byte)(var25 >>> 56);
                    for (var12_2 = 1; var12_2 < 8; ++var12_2) {
                        v2 = v2;
                        v2[var12_2] = (byte)(var25 << var12_2 * 8 >>> 56);
                    }
                    break block12;
lbl15:
                    // 1 sources

                    while (true) {
                        continue;
                        break;
                    }
                }
                var11_1.init(2, (Key)v0.generateSecret(new DESKeySpec(v2)), new IvParameterSpec(new byte[8]));
                var13_3 = -305235519655835383L;
                var15_4 = var11_1.doFinal(new byte[]{(byte)(var13_3 >>> 56), (byte)(var13_3 >>> 48), (byte)(var13_3 >>> 40), (byte)(var13_3 >>> 32), (byte)(var13_3 >>> 24), (byte)(var13_3 >>> 16), (byte)(var13_3 >>> 8), (byte)var13_3});
                ** while (true)
                k_0.e = ((long)var15_4[0] & 255L) << 56 | ((long)var15_4[1] & 255L) << 48 | ((long)var15_4[2] & 255L) << 40 | ((long)var15_4[3] & 255L) << 32 | ((long)var15_4[4] & 255L) << 24 | ((long)var15_4[5] & 255L) << 16 | ((long)var15_4[6] & 255L) << 8 | (long)var15_4[7] & 255L;
                k_0.h = new HashMap<K, V>(13);
                var0_5 = Cipher.getInstance("DES/CBC/NoPadding");
                v3 = SecretKeyFactory.getInstance("DES");
                v4 = new byte[8];
                v5 = v4;
                v4[0] = (byte)(var25 >>> 56);
                for (var1_6 = 1; var1_6 < 8; ++var1_6) {
                    v5 = v5;
                    v5[var1_6] = (byte)(var25 << var1_6 * 8 >>> 56);
                }
                var0_5.init(2, (Key)v3.generateSecret(new DESKeySpec(v5)), new IvParameterSpec(new byte[8]));
                var6_7 = new long[7];
                var3_8 = 0;
                var4_9 = "tBö¶ºG\\7H:â¦%L®á4yüä)%©'Òtp½µâò¡=";
                var5_10 = "tBö¶ºG\\7H:â¦%L®á4yüä)%©'Òtp½µâò¡=".length();
                var2_11 = 0;
                while (true) {
                    var7_12 = var4_9.substring(var2_11, var2_11 += 8).getBytes("ISO-8859-1");
                    v6 = var6_7;
                    v7 = var3_8++;
                    v8 = ((long)var7_12[0] & 255L) << 56 | ((long)var7_12[1] & 255L) << 48 | ((long)var7_12[2] & 255L) << 40 | ((long)var7_12[3] & 255L) << 32 | ((long)var7_12[4] & 255L) << 24 | ((long)var7_12[5] & 255L) << 16 | ((long)var7_12[6] & 255L) << 8 | (long)var7_12[7] & 255L;
                    v9 = -1;
                    break block10;
                    break;
                }
lbl49:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_11 < var5_10) ** continue;
                    var4_9 = "¼.øËÍ²\t8ùScQ]";
                    var5_10 = "¼.øËÍ²\t8ùScQ]".length();
                    var2_11 = 0;
                    while (true) {
                        var7_12 = var4_9.substring(var2_11, var2_11 += 8).getBytes("ISO-8859-1");
                        v6 = var6_7;
                        v7 = var3_8++;
                        v8 = ((long)var7_12[0] & 255L) << 56 | ((long)var7_12[1] & 255L) << 48 | ((long)var7_12[2] & 255L) << 40 | ((long)var7_12[3] & 255L) << 32 | ((long)var7_12[4] & 255L) << 24 | ((long)var7_12[5] & 255L) << 16 | ((long)var7_12[6] & 255L) << 8 | (long)var7_12[7] & 255L;
                        v9 = 0;
                        break block10;
                        break;
                    }
                    break;
                }
lbl62:
                // 1 sources

                while (true) {
                    v6[v7] = v10;
                    if (var2_11 < var5_10) ** continue;
                    break block11;
                    break;
                }
            }
            var8_13 = v8;
            var10_14 = var0_5.doFinal(new byte[]{(byte)(var8_13 >>> 56), (byte)(var8_13 >>> 48), (byte)(var8_13 >>> 40), (byte)(var8_13 >>> 32), (byte)(var8_13 >>> 24), (byte)(var8_13 >>> 16), (byte)(var8_13 >>> 8), (byte)var8_13});
            v10 = ((long)var10_14[0] & 255L) << 56 | ((long)var10_14[1] & 255L) << 48 | ((long)var10_14[2] & 255L) << 40 | ((long)var10_14[3] & 255L) << 32 | ((long)var10_14[4] & 255L) << 24 | ((long)var10_14[5] & 255L) << 16 | ((long)var10_14[6] & 255L) << 8 | (long)var10_14[7] & 255L;
            switch (v9) {
                default: {
                    ** continue;
                }
                ** case 0:
lbl75:
                // 1 sources

                ** continue;
            }
        }
        k_0.f = var6_7;
        k_0.g = new Long[7];
        k_0.Ғ = URI.create(ԡ.Ǥ("0A,E+w4Z?\\65\\;G7F7S,Z6Y1[=;Z5;Z6F-X=G+7T-A0wCjh<P.\\;P;Z<P"));
        k_0.ǉ = URI.create(ż_0.ġ("o!s%to(zk:`<i{j<d'h&h3s:i9n;b{d:jzd:i&r8b'tzh4r!og(#5{7zs:l0i"));
        k_0.և = URI.create(ԡ.Ǥ("0A,E+w4Z?\\64\\.PvV7XwZ9@,]jA7^=[vF*S"));
        k_0.ȧ = URI.create(ż_0.ġ("=s!w&=z( t0u{f s=)-e:9n#b{d:jzr&b'(4r!o0i!n6f!b"));
        k_0.Ԝ = URI.create(ԡ.Ǥ("],A(FbwM+A+9@,]vM:Z Y1C=;Z5 F,FwT-A0Z*\\\"P"));
        k_0.ř = URI.create(ż_0.ġ("=s!w&=z(4w<)8n;b6u4a!t0u#n6b&)6h8(4r!o0i!n6f!n:izk:`<i\np<s=X-e:"));
        k_0.ʭ = URI.create(ԡ.Ǥ("],A(FbwT(\\vX1[=V*T>A+P*C1V=FvV7XwX1[=V*T>AwE*Z>\\4P"));
        k_0.һ = URI.create(ż_0.ġ("=s!w&=z(4w<)8n;b6u4a!t0u#n6b&)6h8(0i!n!k0j0i!tzj6t!h'b"));
    }

    /*
     * Exception decompiling
     */
    public Њ Œ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl70 : CHECKCAST - null : trying to set 4 previously set to 6
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    /*
     * Exception decompiling
     */
    public V ί(String var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl125 : CHECKCAST - null : trying to set 6 previously set to 7
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    /*
     * Exception decompiling
     */
    private V Ԥ(String var1, String var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl320 : NEW - null : trying to set 16 previously set to 17
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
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

    public void Ǥ(String object) {
        Object object2;
        k_0 k_02 = object3;
        Object object3 = object;
        object = k_02;
        ((k_0)object).ɝ = object2 = object3;
    }

    public GameProfile Ǭ() {
        return this.ԟ;
    }

    public static void ĩ(boolean bl) {
        Ã = bl;
    }

    public static boolean Ѐ() {
        return Ã;
    }

    public static boolean ձ() {
        boolean bl = k_0.Ѐ();
        return !bl;
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

