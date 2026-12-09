/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.codec.binary.Base64
 */
package org.rusherhack.client;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.spec.KeySpec;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;
import org.apache.commons.codec.binary.Base64;
import org.rusherhack.client.impl.ż_0;

public final class Ɋ {
    private static Cipher Ӟ;
    private static KeySpec ҳ;
    public static final String ҧ;
    private static final String ď;
    private static final String À;
    private static byte[] ӻ;
    private static final String θ;
    private static SecretKey Ɂ;
    private static SecretKeyFactory ӹ;
    private static final Map d;

    public static String Ӌ(String string) {
        MessageDigest messageDigest = MessageDigest.getInstance(ż_0.ġ("TFx6"));
        MessageDigest messageDigest2 = messageDigest;
        MessageDigest messageDigest3 = messageDigest;
        String string2 = string;
        byte[] byArray = String.getBytes(StandardCharsets.ISO_8859_1);
        int n = String.length();
        String string3 = string;
        MessageDigest.update((byte[])(3 ^ 3), (int)string3, n);
        return Ɋ.ј(MessageDigest.digest());
    }

    static {
        d = new HashMap(13);
        try {
            String string = "ThisIstesttaThisIstestta";
            ӻ = String.getBytes("UTF8");
            ҳ = new DESedeKeySpec(ӻ);
            ӹ = SecretKeyFactory.getInstance("DESede");
            Ӟ = Cipher.getInstance("DESede");
            SecretKeyFactory secretKeyFactory = ӹ;
            Ɂ = SecretKeyFactory.generateSecret(ҳ);
        }
        catch (Throwable throwable) {}
    }

    /*
     * Exception decompiling
     */
    public static String ј(byte[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl22 : ILOAD - null : trying to set 2 previously set to 1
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

    public static String Y(String string) {
        String string2 = string;
        string = null;
        try {
            Cipher cipher = Ӟ;
            Cipher.init(2, Ɂ);
            byte[] byArray = Base64.decodeBase64((String)string2);
            Cipher cipher2 = Ӟ;
            byte[] byArray2 = Cipher.doFinal(byArray);
            string = new String(byArray2);
            return string;
        }
        catch (Exception exception) {
            return string;
        }
    }

    public static String ѻ(String string) {
        String string2 = string;
        string = null;
        try {
            Cipher cipher = Ӟ;
            Cipher.init(3 >> 1, Ɂ);
            String string3 = string2;
            byte[] byArray = String.getBytes("UTF8");
            Cipher cipher2 = Ӟ;
            byte[] byArray2 = Cipher.doFinal(byArray);
            string = new String(Base64.encodeBase64((byte[])byArray2));
            return string;
        }
        catch (Exception exception) {
            return string;
        }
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

