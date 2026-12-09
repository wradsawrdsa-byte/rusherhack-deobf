/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.setting.BindSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.ŝ_0;
import org.rusherhack.client.impl.ȣ_0;
import org.rusherhack.client.impl.Έ;
import org.rusherhack.client.impl.ԁ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.animation.Easing;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.key.NullKey;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;

/*
 * Renamed from org.rusherhack.client.impl.η
 */
public final class η_0
extends ԁ<BindSetting> {
    private boolean å;
    private final Animation Ģ;
    private static final long j = 67210481939146L;
    private static final long m;

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        boolean bl = ȣ_0.İ();
        int n4 = n;
        η_0 η_02 = this;
        if (η_02.å) {
            boolean bl2;
            switch (n4) {
                case 256: 
                case 259: 
                case 261: {
                    while (false) {
                    }
                    BindSetting bindSetting = (BindSetting)((ԁ)η_02).ƀ;
                    Setting.setValue(NullKey.INSTANCE);
                    η_0 η_03 = η_02;
                    break;
                }
                default: {
                    BindSetting bindSetting = (BindSetting)((ԁ)η_02).ƀ;
                    Setting.setValue(new KeyboardKey(n4));
                    η_0 η_03 = η_02;
                }
            }
            η_03.å = bl2 = false;
            return (4 ^ 5) != 0;
        }
        return super.keyTyped(n4, n2, n3);
    }

    @Override
    public String Қ() {
        boolean bl = ȣ_0.Д();
        η_0 η_02 = string;
        if (η_02.å) {
            double d2;
            Animation animation = η_02.Ģ;
            double d3 = Animation.get();
            String string = d2 < 0.25 ? BindManagerBase.$("T") : (d3 < 0.5 ? Έ.p("o") : (d3 < 0.75 ? BindManagerBase.$("'") : Έ.p(">")));
            Object[] objectArray = new Object[3 >> 1];
            objectArray[5 >> 3] = string;
            Object[] objectArray2 = objectArray;
            return String.format(BindManagerBase.$("7+\b6,,b[g\b"), objectArray2);
        }
        return super.Қ();
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void ɻ(EventMouse$Key var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl65 : RETURN - null : trying to set 1 previously set to 4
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
    public boolean ф() {
        return (3 ^ 3) != 0;
    }

    @Override
    public String Ъ() {
        boolean bl = ȣ_0.İ();
        if (this.å) {
            return "";
        }
        BindSetting bindSetting = (BindSetting)((ԁ)this).ƀ;
        return BindSetting.getDisplayValue();
    }

    public η_0(PanelBase<?> panelBase, ŝ_0 ŝ_02, BindSetting ԁ2) {
        Animation animation;
        η_0 ԁ3;
        η_0 η_02 = ԁ3;
        ԁ3 = ԁ2;
        η_0 η_04 = ԁ2 = η_02;
        η_04 = η_04;
        super(panelBase, ŝ_02, ԁ3);
        int n = 3 & 4;
        η_03.å = n;
        η_0 η_05 = ԁ2;
        Animation animation = animation;
        animation = new Animation(Easing.LINEAR, m);
        boolean bl = 2 ^ 3;
        ((η_0)((Object)Animation.setLoop((boolean)bl))).Ģ = Animation.play();
        EventBus eventBus = џ_0.Վ;
        EventBus.subscribe(ԁ2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean mouseClicked(double var1, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl100 : IRETURN - null : trying to set 2 previously set to 3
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
    public void render(RenderContext object, double d2, double d3) {
        η_0 η_02 = object2;
        Object object2 = object;
        Object object3 = object = η_02;
        Object object4 = object3;
        Object object5 = object3;
        Object object6 = object3;
        PanelBase<?> panelBase = PanelItemBase.getPanel();
        PanelBase.getRenderer();
        PanelBase<?> panelBase2 = PanelItemBase.getPanel();
        PanelBase.getFontRenderer();
        super.render((RenderContext)object2, d2, d3);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = j ^ 0x410521B7E311L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 7369715333976588010L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                m = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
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

