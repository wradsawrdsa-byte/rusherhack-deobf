/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.security.Key;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.ResizeableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.window.content.ComboContent;
import org.rusherhack.client.api.ui.window.content.ComboContent$AnchorSide;
import org.rusherhack.client.api.ui.window.content.WindowContent;
import org.rusherhack.client.api.ui.window.content.component.ButtonComponent;
import org.rusherhack.client.api.ui.window.content.component.TextFieldComponent;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.ui.window.view.SimpleView;
import org.rusherhack.client.api.ui.window.view.SimpleView$Alignment;
import org.rusherhack.client.api.ui.window.view.SimpleView$VerticalAlignment;
import org.rusherhack.client.api.ui.window.view.SplitView;
import org.rusherhack.client.api.ui.window.view.TabbedView;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.TextField;
import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.client.impl.z_0;
import org.rusherhack.client.impl.ʵ;
import org.rusherhack.client.impl.β_0;
import org.rusherhack.client.impl.ѯ_0;
import org.rusherhack.client.impl.Җ;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.setting.ListSetting;

/*
 * Renamed from org.rusherhack.client.impl.ȣ
 */
public final class ȣ_0
extends ResizeableWindow {
    private final List<Җ> ǐ;
    private final z_0 ø;
    private final List<ʵ> ƕ;
    private final β_0 ĩ;
    private static final int Ɔ;
    private final WindowView Ɩ;
    public final /* synthetic */ ѯ_0 ǩ;
    public boolean Ԕ;
    private static final int Ϟ;
    private final TextFieldComponent խ;
    private static boolean Ձ;
    private static final long c;
    private static final Map q;

    @Override
    public void onClose() {
        IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
        IWindowManager.closePopup(this);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void tick() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl36 : INVOKESTATIC - null : trying to set 11 previously set to 7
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

    public ȣ_0(ѯ_0 iClickable) {
        ButtonComponent buttonComponent;
        SimpleView simpleView;
        ȣ_0 ȣ_02 = iScrollable2;
        boolean bl = ȣ_0.İ();
        ȣ_02.ǩ = iClickable;
        super(((ListSetting)ѯ_0.Ԋ(iClickable)).getDisplayString(), (float)Globals.mc.method_22683().method_4486() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0f - 275.0f, (float)Globals.mc.method_22683().method_4502() / RusherHackAPI.getThemeManager().getWindowHandler().getScale() / 2.0f - 200.0f, 550.0, 400.0);
        boolean bl2 = bl;
        int n = 3 >> 1;
        ȣ_02.Ԕ = n;
        ȣ_0 ȣ_03 = ȣ_02;
        ȣ_02.ǐ = Collections.synchronizedList(new ArrayList());
        ȣ_0 ȣ_04 = ȣ_02;
        ȣ_03.ƕ = Collections.synchronizedList(new ArrayList());
        ȣ_0 ȣ_05 = ȣ_02;
        ȣ_0 ȣ_06 = ȣ_02;
        ȣ_02.ĩ = new β_0(ȣ_06, ɭ.ȭ("Olcvrsu?Usuruqdl"), ȣ_06, ȣ_06.ǐ);
        ȣ_0 ȣ_07 = ȣ_02;
        ȣ_0 ȣ_08 = ȣ_02;
        ȣ_02.ø = new z_0(ȣ_08, ɭ.ȭ("Usuruqdl"), ȣ_08, ȣ_08.ƕ);
        ȣ_0 ȣ_09 = ȣ_02;
        TextFieldComponent textFieldComponent = ȣ_02.խ = new TextFieldComponent(ȣ_02, ɭ.ȭ("Czqmsw"), 100.0);
        TextField textField = TextFieldComponent.getTextField();
        TextField.setConsumer(object -> {
            ȣ_0 ȣ_02 = object2;
            Object object2 = object;
            object = ȣ_02;
            int n = 3 >> 1;
            ((ȣ_0)object).Ԕ = n;
        });
        iClickable = new ComboContent(ȣ_02);
        IClickable iClickable2 = iClickable;
        ComboContent.addContent(ȣ_02.խ);
        SimpleView simpleView2 = simpleView = new SimpleView(ȣ_02, new ArrayList());
        SimpleView simpleView3 = simpleView;
        SimpleView.setAlignment(SimpleView$Alignment.CENTER);
        SimpleView.setVerticalAlignment(SimpleView$VerticalAlignment.CENTER);
        ȣ_0 ȣ_010 = ȣ_02;
        IScrollable iScrollable2 = new ButtonComponent(ȣ_010, ɭ.ȭ("!"), () -> {
            β_0 β_02 = this.ĩ;
            Җ җ = (Җ)ListView.getSelectedItem();
            Җ.onDoubleClick();
        });
        IScrollable iScrollable3 = iScrollable2;
        ButtonComponent.setPredicate(iScrollable -> {
            ȣ_0 ȣ_02 = iScrollable2;
            IScrollable iScrollable2 = iScrollable;
            iScrollable = ȣ_02;
            β_0 β_02 = ((ȣ_0)iScrollable).ĩ;
            if (ListView.getSelectedItem() != null) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        ȣ_0 ȣ_011 = ȣ_02;
        ButtonComponent buttonComponent2 = buttonComponent = new ButtonComponent(ȣ_011, ɭ.ȭ("#"), () -> {
            z_0 z_02 = this.ø;
            ʵ ʵ2 = (ʵ)ListView.getSelectedItem();
            ʵ.onDoubleClick();
        });
        ButtonComponent.setPredicate(iScrollable -> {
            ȣ_0 ȣ_02 = iScrollable2;
            IScrollable iScrollable2 = iScrollable;
            iScrollable = ȣ_02;
            z_0 z_02 = ((ȣ_0)iScrollable).ø;
            if (ListView.getSelectedItem() != null) {
                return (4 ^ 5) != 0;
            }
            return false;
        });
        SimpleView simpleView4 = simpleView;
        ButtonComponent buttonComponent3 = buttonComponent;
        SimpleView simpleView5 = simpleView4;
        WindowView.add((WindowContent)iScrollable2);
        WindowView.add(simpleView4);
        iScrollable2 = new SimpleView(ȣ_02, new ArrayList());
        ȣ_0 ȣ_012 = ȣ_02;
        IScrollable iScrollable4 = iScrollable2;
        SplitView splitView = new SplitView(ɭ.ȭ("l`syk"), ȣ_012, ȣ_012.ĩ, simpleView, 20.0, ȣ_02.ø);
        IScrollable iScrollable5 = iScrollable4;
        WindowView.add((WindowContent)iClickable);
        WindowView.add((WindowContent)iScrollable4);
        ComboContent comboContent = new ComboContent(ȣ_02);
        ComboContent comboContent2 = comboContent;
        ȣ_0 ȣ_013 = ȣ_02;
        ȣ_0 ȣ_014 = ȣ_013;
        ComboContent$AnchorSide comboContent$AnchorSide = ComboContent$AnchorSide.LEFT;
        ComboContent.addContent(ȣ_013.ĩ, comboContent$AnchorSide);
        ComboContent$AnchorSide comboContent$AnchorSide2 = ComboContent$AnchorSide.RIGHT;
        ComboContent.addContent(((ȣ_0)((Object)comboContent)).ø, comboContent$AnchorSide2);
        ȣ_0 ȣ_015 = ȣ_02;
        ȣ_02.Ɩ = new TabbedView((Window)ȣ_02, (List<WindowContent>)List.of(iScrollable2));
    }

    @Override
    public WindowView getRootView() {
        return this.Ɩ;
    }

    @Override
    public boolean shouldSerialize(boolean bl) {
        boolean bl2 = bl;
        ȣ_0 ȣ_02 = this;
        return (3 ^ 3) != 0;
    }

    public static void Ĥ(boolean bl) {
        Ձ = bl;
    }

    public static boolean İ() {
        return Ձ;
    }

    public static boolean Д() {
        boolean bl = ȣ_0.İ();
        return !bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 26624032376432L;
        long l = c ^ 0x1DDBED8716E2L;
        q = new HashMap(13);
        ȣ_0.Ĥ(false);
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
        String string = "tâ'°RUz9½N<";
        int n2 = "tâ'°RUz9½N<".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        Ϟ = (int)lArray[0];
        Ɔ = (int)lArray[1];
    }

    private static class_151 e(class_151 class_1512) {
        return class_1512;
    }

    private static String f(byte[] byArray) {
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

