/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.minecraft.class_151
 *  net.minecraft.class_155
 *  net.minecraft.class_6489
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import java.security.Key;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_155;
import net.minecraft.class_6489;

public final class Έ {
    private String[] Ǩ;
    private String ĩ;
    private String ƅ;
    private String[] Թ;
    private String Ǥ;
    private String[] н;
    private String[] ӻ;
    private String Î;
    private final String Ū;
    private static int ǿ;
    private static final long a;
    private static final Map d;
    private static final long e;

    public void ԛ(String[] stringArray) {
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        String[] stringArray4 = stringArray3;
        ((Έ)stringArray).ӻ = stringArray4;
    }

    public String toString() {
        Έ έ = this;
        Έ έ2 = this;
        Έ έ3 = this;
        String string = Arrays.toString(this.ӻ);
        String string2 = Arrays.toString(this.Ǩ);
        String string3 = έ3.Î;
        String string4 = έ3.ƅ;
        String string5 = Arrays.toString(έ2.Թ);
        String string6 = έ2.ĩ;
        String string7 = έ.Ǥ;
        String string8 = έ.Ū;
        return "CorePluginMetadata[pluginClass=" + string8 + ", name=" + string7 + ", version=" + string6 + ", supportedMinecraftVersions=" + string5 + ", description=" + string4 + ", url=" + string3 + ", authors=" + string2 + ", mixinConfigs=" + string + "]";
    }

    public String[] ϡ() {
        return this.н;
    }

    public String Ž() {
        return this.Ǥ;
    }

    public void ǽ(String[] stringArray) {
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        String[] stringArray4 = stringArray3;
        ((Έ)stringArray).Թ = stringArray4;
    }

    public Έ(String object) {
        Έ έ = object2;
        Object object2 = object;
        Object object3 = object = έ;
        Object object4 = object;
        Object object5 = object;
        object();
        Object var8_2 = null;
        ((Έ)object5).Ǥ = var8_2;
        Object var9_3 = null;
        ((Έ)object5).ĩ = var9_3;
        Object var10_4 = null;
        ((Έ)object4).ƅ = var10_4;
        Object var11_5 = null;
        ((Έ)object4).Î = var11_5;
        Object var12_6 = null;
        ((Έ)object).Ǩ = var12_6;
        (3 ^ 3)[class_155.method_16673()] = class_6489.comp_4025();
        String[] stringArray = new String[3 >> 1];
        ((Έ)new String[3 >> 1]).Թ = stringArray;
        Object object6 = object;
        Object var14_8 = null;
        ((Έ)object).ӻ = var14_8;
        Object var15_9 = null;
        ((Έ)object6).н = var15_9;
        ((Έ)object6).Ū = object2;
    }

    public void K(String[] stringArray) {
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        String[] stringArray4 = stringArray3;
        ((Έ)stringArray).Ǩ = stringArray4;
    }

    public void Ԅ(String object) {
        Object object2;
        Έ έ = object3;
        Object object3 = object;
        object = έ;
        ((Έ)object).Î = object2 = object3;
    }

    public String[] ƙ() {
        return this.Ǩ;
    }

    public boolean equals(Object object) {
        String[] stringArray;
        String[] stringArray2;
        int n = Έ.ѱ();
        Object object2 = object;
        if (object2 == (object = object2)) {
            return (2 ^ 3) != 0;
        }
        if (object2 == null || object2.getClass() != object.getClass()) {
            return false;
        }
        object2 = (Έ)object2;
        if (Objects.equals(((Έ)object).Ū, ((Έ)object2).Ū) && Objects.equals(((Έ)object).Ǥ, ((Έ)object2).Ǥ) && Objects.equals(((Έ)object).ĩ, ((Έ)object2).ĩ) && Arrays.equals(((Έ)object).Թ, stringArray2 = ((Έ)object2).Թ) && Objects.equals(((Έ)object).ƅ, ((Έ)object2).ƅ) && Arrays.equals(((Έ)object).Ǩ, stringArray = ((Έ)object2).Ǩ)) {
            return 5 >> 2;
        }
        return false;
    }

    public String ģ() {
        return this.ĩ;
    }

    public String ɻ() {
        return this.Ū;
    }

    public String[] Ӳ() {
        return this.Թ;
    }

    public String[] Б() {
        return this.ӻ;
    }

    public void ȷ(String object) {
        Object object2;
        Έ έ = object3;
        Object object3 = object;
        object = έ;
        ((Έ)object).ĩ = object2 = object3;
    }

    public String Ţ() {
        return this.Î;
    }

    public void ƌ(String object) {
        Object object2;
        Έ έ = object3;
        Object object3 = object;
        object = έ;
        ((Έ)object).ƅ = object2 = object3;
    }

    public void ς(String object) {
        Object object2;
        Έ έ = object3;
        Object object3 = object;
        object = έ;
        ((Έ)object).Ǥ = object2 = object3;
    }

    /*
     * Exception decompiling
     */
    public JsonObject Β() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl124 : ILOAD - null : trying to set 7 previously set to 6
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

    public int hashCode() {
        Object[] objectArray = new Object[(int)e];
        objectArray[2 & 5] = this.Ū;
        objectArray[5 >> 2] = this.Ǥ;
        objectArray[2] = this.ĩ;
        objectArray[3] = Arrays.hashCode(this.Թ);
        objectArray[4] = this.ƅ;
        objectArray[5] = Arrays.hashCode(this.Ǩ);
        return Objects.hash(objectArray);
    }

    public String Ӎ() {
        return this.ƅ;
    }

    public void ɉ(String[] stringArray) {
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        String[] stringArray4 = stringArray3;
        ((Έ)stringArray).н = stringArray4;
    }

    /*
     * Exception decompiling
     */
    public static String p(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl53 : IFLT - null : trying to set 4 previously set to 2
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

    public static void o(int n) {
        ǿ = n;
    }

    public static int ѱ() {
        return ǿ;
    }

    public static int Η() {
        int n = Έ.ѱ();
        if (n == 0) {
            return 13;
        }
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 134177314788532L;
        long l = a ^ 0x16D54FB952E0L;
        d = new HashMap(13);
        Έ.o(92);
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 7353216529842639606L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

