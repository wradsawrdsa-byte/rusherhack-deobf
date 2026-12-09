/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.client.impl.ȶ;
import org.rusherhack.client.impl.ʰ;
import org.rusherhack.client.impl.Ω;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.ɓ
 */
public final class ɓ_0
extends ToggleableModule {
    private float ĭ;
    private final NumberSetting<Float> ӟ;
    private final BooleanSetting ѹ;
    private final NumberSetting<Float> ϼ;
    private final EnumSetting<ʰ> ճ;
    private float Ɂ;
    private final NumberSetting<Float> Բ;
    private final EnumSetting<ȶ> Ѩ;
    private static final long a = 127589864812709L;
    private static final Map e = new HashMap(13);
    private static final long f;

    /*
     * Exception decompiling
     */
    @Subscribe(priority=50)
    public void ҧ(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl244 : RETURN - null : trying to set 12 previously set to 15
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

    public ɓ_0() {
        ɓ_0 ɓ_03 = this;
        ɓ_03 = ɓ_03;
        super(Ω.U("gqRvgvK"), ɭ.ȭ("]~{zc?ipe?|pt0|b~jf"), ModuleCategory.MISC);
        ɓ_0 ɓ_04 = this;
        ɓ_02.ճ = new EnumSetting<ʰ>(Ω.U("~Q"), ʰ.JITTER);
        ɓ_0 ɓ_05 = this;
        ɓ_04.Ѩ = new EnumSetting<ȶ>(ɭ.ȭ("Oyksw"), ȶ.DOWN);
        ɓ_0 ɓ_06 = this;
        ((ɓ_0)((Object)new NumberSetting<Float>((String)Ω.U((String)"uoOquoCzB"), Float.valueOf((float)5.0f), Float.valueOf((float)-30.0f), Float.valueOf((float)30.0f)))).Բ = NumberSetting.setVisibility(() -> {
            EnumSetting<ʰ> enumSetting = this.ճ;
            if (Setting.getValue() == ʰ.SPIN) {
                return (2 ^ 3) != 0;
            }
            return false;
        });
        ɓ_0 ɓ_09 = this;
        ɓ_09 = this;
        ɓ_09 = ɓ_09;
        ((ɓ_0)((Object)new NumberSetting<Float>((String)ɭ.ȭ((String)"\\eldp}Fqh"), Float.valueOf((float)180.0f), Float.valueOf((float)0.0f), Float.valueOf((float)360.0f)))).ӟ = NumberSetting.setVisibility(() -> {
            EnumSetting<ʰ> enumSetting = this.ճ;
            if (Setting.getValue() == ʰ.CUSTOM) {
                return (3 & 5) != 0;
            }
            return false;
        });
        ɓ_0 ɓ_012 = this;
        ɓ_012 = this;
        ɓ_012 = ɓ_012;
        ((ɓ_0)((Object)new NumberSetting<Float>((String)Ω.U((String)"ejUkIrvvR|N"), Float.valueOf((float)-90.0f), Float.valueOf((float)0.0f), Float.valueOf((float)90.0f)))).ϼ = NumberSetting.setVisibility(() -> {
            EnumSetting<ȶ> enumSetting = this.Ѩ;
            if (Setting.getValue() == ȶ.CUSTOM) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ɓ_0 ɓ_013 = this;
        boolean bl = 3 >> 1;
        ɓ_0 ɓ_015 = this;
        ɓ_015 = ɓ_015;
        ((ɓ_0)((Object)new BooleanSetting((String)ɭ.ȭ((String)"\"}\"k"), (Boolean)Boolean.valueOf((boolean)bl)))).ѹ = BooleanSetting.setVisibility(() -> {
            EnumSetting<ȶ> enumSetting = this.Ѩ;
            if (Setting.getValue() != ȶ.OFF) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ɓ_0 ɓ_016 = this;
        Setting[] settingArray = new Setting[(int)f];
        settingArray[5 >> 3] = this.ճ;
        settingArray[3 & 5] = this.Ѩ;
        settingArray[2] = this.Բ;
        settingArray[3] = this.ӟ;
        settingArray[4] = this.ϼ;
        settingArray[5] = this.ѹ;
        Module.registerSettings(settingArray);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x3A03A7E6A8F5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -259219396295663668L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static MatchException a(MatchException matchException) {
        return matchException;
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

