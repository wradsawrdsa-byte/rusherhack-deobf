/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 *  net.minecraft.class_437
 */
package org.rusherhack.client.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import net.minecraft.class_151;
import net.minecraft.class_437;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.internal.EventRusherHack$PostInit;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ITheme;
import org.rusherhack.client.api.ui.theme.IThemeManager;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.ē_0;
import org.rusherhack.client.impl.ń_0;
import org.rusherhack.client.impl.Ⱦ;
import org.rusherhack.client.impl.ͺ;
import org.rusherhack.client.impl.Ѩ;
import org.rusherhack.client.impl.Մ;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class Ҡ
implements IThemeManager {
    private ͺ j;
    private ITheme Π;
    private ITheme ϕ;
    private Ѩ ҿ;
    private final Մ ɇ;
    private ń_0 Ҫ;
    private ITheme ԛ;
    private final HashMap<ITheme, JsonConfiguration> ҕ;
    private final List<ē_0> Ì;
    private Ⱦ Ǥ;
    private static int[] Ə;

    public void ǘ(ITheme object) {
        Object object2;
        Ҡ ҡ = object3;
        Object object3 = object;
        object = ҡ;
        ((Ҡ)object).Π = object2 = object3;
    }

    public Set<ITheme> P() {
        HashMap<ITheme, JsonConfiguration> hashMap = this.ҕ;
        return HashMap.keySet();
    }

    /*
     * Exception decompiling
     */
    @Subscribe(priority=10)
    private void Ҟ(EventRusherHack$PostInit var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl12 : INVOKESTATIC - null : trying to set 9 previously set to 3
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
    public ITheme getWindowsTheme() {
        return this.ԛ;
    }

    public void ġ(ITheme object) {
        Object object2;
        Ҡ ҡ = object3;
        Object object3 = object;
        object = ҡ;
        ((Ҡ)object).ԛ = object2 = object3;
    }

    @Override
    public HudHandlerBase getHudHandler() {
        ITheme iTheme = this.Π;
        return ITheme.getHudHandler();
    }

    public Ҡ() {
        int[] nArray = Ҡ.ʟ();
        Ҡ ҡ = this;
        Ҡ ҡ2 = this;
        Ҡ ҡ3 = this;
        ҡ2.ɇ = new Մ();
        Ҡ ҡ4 = this;
        ҡ3.ҕ = new HashMap();
        Մ մ2 = ҡ2.ɇ;
        ҡ2.ϕ = մ2;
        Մ մ3 = ҡ2.ɇ;
        ҡ2.Π = մ3;
        Մ մ4 = ҡ2.ɇ;
        ҡ2.ԛ = մ4;
        Ҡ ҡ5 = this;
        ҡ2.Ì = new ArrayList<ē_0>();
        Object var11_4 = null;
        ҡ.Ǥ = var11_4;
        Object var12_5 = null;
        ҡ.Ҫ = var12_5;
        Object var13_6 = null;
        this.j = var13_6;
        Object var14_7 = null;
        this.ҿ = var14_7;
        Ҡ.registerTheme(this.ɇ);
        Ҡ ҡ6 = this;
        EventBus eventBus = џ_0.Վ;
        EventBus.subscribe(this);
        if (ҡ6 == null) {
            Setting.Ǭ(false);
        }
    }

    @Override
    public class_437 getClickGuiScreen() {
        Ҡ ҡ = this;
        return Ҡ.ċ();
    }

    public Ⱦ ċ() {
        block0: {
            Ⱦ ⱦ;
            int[] nArray = Ҡ.ʟ();
            if (this.Ǥ != null) break block0;
            Ҡ ҡ = this;
            ҡ.Ǥ = ⱦ = new Ⱦ();
        }
        return this.Ǥ;
    }

    public List<ē_0> Ŧ() {
        return this.Ì;
    }

    @Override
    public PanelHandlerBase<?> getClickGuiHandler() {
        ITheme iTheme = this.ϕ;
        return ITheme.getClickGuiHandler();
    }

    public Configuration ը(ITheme object) {
        Ҡ ҡ = object2;
        Object object2 = object;
        object = ҡ;
        HashMap<ITheme, JsonConfiguration> hashMap = ((Ҡ)object).ҕ;
        return (Configuration)HashMap.get(object2);
    }

    public void ϐ(ITheme object) {
        Object object2;
        Ҡ ҡ = object3;
        Object object3 = object;
        object = ҡ;
        ((Ҡ)object).ϕ = object2 = object3;
    }

    @Override
    public ITheme getHudTheme() {
        return this.Π;
    }

    @Override
    public WindowHandlerBase getWindowHandler() {
        ITheme iTheme = this.ԛ;
        return ITheme.getWindowHandler();
    }

    @Override
    public class_437 getHudEditorScreen() {
        Ҡ ҡ = this;
        return Ҡ.Ƒ();
    }

    public void ʧ(ē_0 object) {
        Ҡ ҡ = object2;
        Object object2 = object;
        object = ҡ;
        List<ē_0> list = ((Ҡ)object).Ì;
        boolean bl = List.add(object2);
        RusherHackAPI.getRegistry();
        IRusherHackRegistry.register((IReferenceable)object2);
    }

    public ͺ Ζ() {
        block0: {
            ͺ ͺ2;
            int[] nArray = Ҡ.ʟ();
            if (this.j != null) break block0;
            Ҡ ҡ = this;
            ҡ.j = ͺ2 = new ͺ();
        }
        return this.j;
    }

    public ń_0 Ƒ() {
        block0: {
            ń_0 ń_02;
            int[] nArray = Ҡ.ʟ();
            if (this.Ҫ != null) break block0;
            Ҡ ҡ = this;
            ҡ.Ҫ = ń_02 = new ń_0();
        }
        return this.Ҫ;
    }

    @Override
    public ITheme getDefaultTheme() {
        return this.ɇ;
    }

    @Override
    public ITheme getClickGuiTheme() {
        return this.ϕ;
    }

    @Override
    public class_437 getWindowsScreen() {
        Ҡ ҡ = this;
        return Ҡ.Ζ();
    }

    @Override
    public void registerTheme(ITheme iTheme) {
        Ҡ ҡ = jsonConfiguration;
        int[] nArray = Ҡ.ʟ();
        String string = INamed.getName();
        JsonConfiguration jsonConfiguration = JsonConfiguration.createConfiguration((String)((Object)iTheme), string);
        String string2 = Pair.$("<A-D-Z");
        HashMap<ITheme, JsonConfiguration> hashMap = ҡ.ҕ;
        HashMap.put(iTheme, jsonConfiguration);
    }

    public Ѩ b() {
        return this.ҿ;
    }

    public static void ɠ(int[] nArray) {
        Ə = nArray;
    }

    public static int[] ʟ() {
        return Ə;
    }

    static {
        if (Ҡ.ʟ() == null) {
            Ҡ.ɠ(new int[4]);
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

