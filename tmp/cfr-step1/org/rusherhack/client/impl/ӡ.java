/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.io.File;
import java.nio.file.Path;
import java.security.Key;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventRusherHack$Unload;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.client.impl.û_0;
import org.rusherhack.client.impl.Ě;
import org.rusherhack.client.impl.ɜ;
import org.rusherhack.client.impl.О;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class ӡ
extends Module {
    private final NumberSetting<Integer> ϯ;
    public static final File Ő;
    private final AtomicBoolean ă;
    private final Timer Ի;
    private final BooleanSetting ƪ;
    private static final long a;
    private static final long f;

    @Subscribe
    private void ǥ(EventRusherHack$Unload object) {
        ӡ ӡ2 = object2;
        Object object2 = object;
        object = ӡ2;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = 74679016381354L;
        long l = a ^ 0x7052832B1502L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -1061185262251884071L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                Path path = RusherHackAPI.getConfigPath();
                Path path2 = Path.resolve(ɭ.ȭ("r{esul"));
                Ő = Path.toFile();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.PRE)
    private void ɟ(EventUpdate var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl97 : RETURN - null : trying to set 7 previously set to 12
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

    @Override
    public AbstractCommand createCommand() {
        ӡ ӡ2;
        ӡ ӡ3 = ӡ2 = iFeature;
        Ě ě = new Ě(ӡ3, ӡ3);
        IFeature iFeature = new О(ӡ2, ɭ.ȭ("x|pr~|l"), DispatchException.$("\" f\r*$*J%(\f/\r"));
        Ě ě2 = ě;
        Ě ě3 = ě2;
        AbstractCommand.registerSubCommand((AbstractCommand)iFeature);
        return ě2;
    }

    public ӡ() {
        ӡ ӡ2 = this;
        ӡ ӡ3 = ӡ2;
        super(DispatchException.$("(\f/\r"), ɭ.ȭ("Lukdv~xc?vpb?bjcwumx~st7l0|qvvw?cfckur"), ModuleCategory.CLIENT);
        ӡ ӡ4 = this;
        ӡ2.ƪ = new BooleanSetting(DispatchException.$("20"), 3 >> 1);
        ӡ ӡ5 = this;
        int n = 5 >> 2;
        ((ӡ)((Object)new NumberSetting<Integer>((String)ɭ.ȭ((String)"Yqdzbiqs"), (String)DispatchException.$((String)"(25J$2#(J'250(\r"), Integer.valueOf((int)5), Integer.valueOf((int)n), Integer.valueOf((int)((int)ӡ.f))))).ϯ = NumberSetting.clampMin();
        ӡ ӡ6 = this;
        ӡ4.Ի = new Timer();
        ӡ ӡ7 = this;
        ӡ2.ă = new AtomicBoolean((3 ^ 3) != 0);
        BooleanSetting booleanSetting = ӡ2.ƪ;
        Setting[] settingArray = new Setting[3 & 5];
        settingArray[3 ^ 3] = this.ϯ;
        Setting.addSubSettings(settingArray);
        ӡ ӡ8 = this;
        Setting[] settingArray2 = new Setting[2 ^ 3];
        settingArray2[3 & 4] = this.ƪ;
        Module.registerSettings(settingArray2);
        џ_0 џ_02 = џ_0.π;
        û_0 û_02 = џ_0.ʬ();
        ɜ ɜ2 = û_0.Ȩ();
        ɜ.Ё(this);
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

