/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 *  net.minecraft.class_151
 */
package org.rusherhack.core.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.security.Key;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.impl.ż_0;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.setting.BooleanSetting$1;
import org.rusherhack.core.setting.Setting;

public class BooleanSetting
extends Setting<Boolean> {
    public static final String[] FALSE_ALIASES;
    public static final String[] TRUE_ALIASES;
    private static boolean ș;
    private static final long c;

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 125999542047839L;
        long l = c ^ 0x551BA9B0AF48L;
        if (BooleanSetting.ʴ()) {
            BooleanSetting.ͽ(true);
        }
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "[YpFþYÍTM¦£ó1";
        int n2 = "[YpFþYÍTM¦£ó1".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        String[] stringArray = new String[(int)lArray[1]];
        stringArray[3 ^ 3] = EnchantReference.$("E0D'");
        stringArray[2 ^ 3] = ż_0.ġ(":i");
        stringArray[2] = EnchantReference.$("T,P ]'");
        stringArray[3] = ż_0.ġ("b;f7k0c");
        stringArray[4] = EnchantReference.$("s");
        stringArray[5] = ż_0.ġ("~0t");
        TRUE_ALIASES = stringArray;
        String[] stringArray2 = new String[(int)lArray[0]];
        stringArray2[3 ^ 3] = EnchantReference.$("$P.B'");
        stringArray2[4 ^ 5] = ż_0.ġ("h3a");
        stringArray2[2] = EnchantReference.$("&X1P ]'");
        stringArray2[3] = ż_0.ġ("1n&f7k0c");
        stringArray2[4] = EnchantReference.$("r");
        stringArray2[5] = ż_0.ġ(";h");
        FALSE_ALIASES = stringArray2;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean deserializeValue(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50 : IRETURN - null : trying to set 4 previously set to 6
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

    public BooleanSetting setHidden(boolean bl) {
        boolean bl2 = bl;
        BooleanSetting booleanSetting = this;
        return (BooleanSetting)super.setHidden(bl2);
    }

    @Override
    public JsonElement serializeValue() {
        JsonPrimitive jsonPrimitive;
        JsonPrimitive jsonPrimitive2 = jsonPrimitive;
        this((Boolean)Setting.getValue());
        return jsonPrimitive;
    }

    public BooleanSetting onChange(Runnable object) {
        BooleanSetting booleanSetting = object2;
        Object object2 = object;
        object = booleanSetting;
        return (BooleanSetting)super.onChange((Runnable)object2);
    }

    @Override
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        BooleanSetting booleanSetting = iFeature;
        IFeature iFeature = iHideable;
        IHideable iHideable2 = iHideable = booleanSetting;
        return new BooleanSetting$1((BooleanSetting)iHideable2, (AbstractCommand)iFeature, (BooleanSetting)iHideable2);
    }

    public BooleanSetting setVisibility(BooleanSupplier object) {
        BooleanSetting booleanSetting = object2;
        Object object2 = object;
        object = booleanSetting;
        return (BooleanSetting)super.setVisibility((BooleanSupplier)object2);
    }

    public BooleanSetting setDescription(String object) {
        BooleanSetting booleanSetting = object2;
        Object object2 = object;
        object = booleanSetting;
        return (BooleanSetting)super.setDescription((String)object2);
    }

    public BooleanSetting setShouldSerialize(boolean bl) {
        boolean bl2 = bl;
        BooleanSetting booleanSetting = this;
        return (BooleanSetting)super.setShouldSerialize(bl2);
    }

    @Override
    public String getDisplayValue() {
        BooleanSetting booleanSetting = this;
        Boolean bl = (Boolean)Setting.getValue();
        return Boolean.toString();
    }

    public BooleanSetting onChange(Consumer<Boolean> object) {
        BooleanSetting booleanSetting = object2;
        Object object2 = object;
        object = booleanSetting;
        return (BooleanSetting)super.onChange(object2);
    }

    public BooleanSetting(String string, String string2, Boolean setting) {
        BooleanSetting booleanSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = booleanSetting;
        setting(string, string2, setting2);
    }

    public BooleanSetting(String string, Boolean setting) {
        BooleanSetting booleanSetting = setting2;
        Setting<Object> setting2 = setting;
        setting = booleanSetting;
        setting(string, setting2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public Boolean parseValue(String var1, boolean var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl68 : ICONST_1 - null : trying to set 1 previously set to 2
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

    public static void ͽ(boolean bl) {
        ș = bl;
    }

    public static boolean ʴ() {
        return ș;
    }

    public static boolean i() {
        boolean bl = BooleanSetting.ʴ();
        return !bl;
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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

