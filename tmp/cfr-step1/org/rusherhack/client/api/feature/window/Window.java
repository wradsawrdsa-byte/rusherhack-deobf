/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  net.minecraft.class_151
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.feature.window;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.feature.command.ToggleableFeatureCommand;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.system.IWindowManager;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.api.ui.window.view.WindowView;
import org.rusherhack.client.api.utils.objects.PlayerMessage;
import org.rusherhack.core.animation.Animation;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;

public abstract class Window
extends ElementBase
implements IFeatureConfigurable,
Globals,
IDraggable,
IScrollable,
ITypeable,
ITickable,
IHideable,
IBindable,
JsonSerializable {
    private final double Ͱ;
    private final double ƺ;
    private double Ɠ;
    private final String Ȕ;
    private final double Є;
    private boolean Ƕ;
    @Nullable
    private IGraphic Ʊ;
    private final double ɮ;
    private boolean ф;
    private String ц;
    private final List<Setting<?>> Ы;
    private String Ե;
    public double width;
    private boolean Ւ;
    private double ʮ;
    public double height;
    private static Setting[] Ϗ;
    private static final Map i;

    private double á(double d2) {
        float f;
        Setting[] settingArray = Window.ʧ();
        Window window = this;
        IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
        WindowHandlerBase windowHandlerBase = IWindowManager.getWindowHandler();
        float f2 = ElementHandlerBase.getScale();
        if (f <= 0.0f) {
            return d2;
        }
        return (float)Math.round(d2 * (double)f2) / f2;
    }

    public Window(String object, double d2, double d3) {
        Window window = object2;
        Object object2 = object;
        object = window;
        ((Window)object)((String)object2, 100.0, 100.0, d2, d3);
    }

    @Override
    public void mouseReleased(double d2, double d3, int n) {
        Window window;
        int n2 = n;
        Window window2 = window = this;
        WindowView windowView = Window.getRootView();
        WindowView.mouseReleased(d2, d3, n2);
    }

    public void setDescription(String object) {
        Object object2;
        Window window = object3;
        Object object3 = object;
        object = window;
        ((Window)object).Ե = object2 = object3;
    }

    @Override
    public boolean isHovered(double d2, double d3) {
        IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
        WindowHandlerBase windowHandlerBase = IWindowManager.getWindowHandler();
        double d4 = d3;
        double d5 = d2;
        return WindowHandlerBase.isElementHovered(this, d5, d4);
    }

    public IRenderer2D getRenderer() {
        IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
        return IWindowManager.getRenderer();
    }

    @Override
    public boolean reset() {
        double d2;
        double d3;
        int n = 2 ^ 3;
        Window window = this;
        Window window2 = window;
        Window window3 = window;
        Window.setHidden(3 >> 2);
        ElementBase.setX(window.Ͱ);
        ElementBase.setY(window.Є);
        window.width = d3 = window.ƺ;
        window.height = d2 = window.ɮ;
        return (boolean)window;
    }

    public void setDisplayName(String object) {
        Object object2;
        Window window = object3;
        Object object3 = object;
        object = window;
        ((Window)object).ц = object2 = object3;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean deserialize(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl162 : INVOKESTATIC - null : trying to set 27 previously set to 24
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

    public IFontRenderer getFontRenderer() {
        IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
        return IWindowManager.getFontRenderer();
    }

    @Override
    public boolean mouseClicked(double d2, double d3, int n) {
        Window window;
        Setting[] settingArray = Window.ʧ();
        int n2 = n;
        Window window2 = window = this;
        WindowView windowView = Window.getRootView();
        if (WindowView.mouseClicked(d2, d3, n2)) {
            return (3 & 5) != 0;
        }
        return false;
    }

    public boolean isFocused() {
        return this.Ƕ;
    }

    @Override
    public void onKeybindEvent() {
        Window window = this;
        Window window2 = window;
        Window.setHidden((3 ^ 3) != 0);
        RusherHackAPI.schedule(() -> {
            IWindowManager iWindowManager = RusherHackAPI.getWindowManager();
            IWindowManager.moveToTop(this);
        });
    }

    @Override
    public boolean charTyped(char c2) {
        Window window;
        char c3 = c2;
        Window window2 = window = this;
        WindowView windowView = Window.getRootView();
        return WindowView.charTyped(c3);
    }

    @Override
    public String getBindReference() {
        String string = Animation.$("{|hx=jsrBGn");
        Object[] objectArray = new Object[2 ^ 3];
        Object[] objectArray2 = objectArray;
        Object[] objectArray3 = objectArray;
        String string2 = Animation.$("B");
        Window.getName()[String.toLowerCase()] = String.replace(PlayerMessage.$("a"), string2);
        Window window = this;
        return String.format((String)(3 ^ 3), (Object[])window);
    }

    public void onClose() {
        Window window = this;
        Window.setHidden((4 ^ 5) != 0);
    }

    /*
     * Exception decompiling
     */
    public void setFocused(boolean var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28 : RETURN - null : trying to set 0 previously set to 2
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

    public abstract WindowView getRootView();

    /*
     * Exception decompiling
     */
    @Override
    public void mouseMoved(double var1, double var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26 : RETURN - null : trying to set 1 previously set to 5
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
    public String getReferenceKey() {
        return "feature.window." + IFeatureConfigurable.super.getReferenceKey();
    }

    @Override
    public List<Setting<?>> getSettings() {
        return this.Ы;
    }

    public Window(String object, double d2, double d3, double d4, double d5) {
        double d6;
        Object object2;
        Object object3;
        Window window = object4;
        Object object4 = object;
        object = window;
        Setting[] settingArray = Window.ʧ();
        Object object5 = object;
        Object object6 = object5;
        double d7 = d5;
        Object object7 = object5;
        Object object8 = object;
        Object object9 = object;
        Object object10 = object;
        Object object11 = object;
        ((ElementBase)object)();
        Object var17_6 = null;
        ((Window)object).Ʊ = var17_6;
        Object object12 = object;
        ((Window)object).Ы = new ArrayList();
        int n = 3 ^ 3;
        ((Window)object11).ф = n;
        int n2 = 3 ^ 3;
        ((Window)object11).Ւ = n2;
        String string = PlayerMessage.$("");
        ((Window)((Object)String.toLowerCase())).Ȕ = String.replace(Animation.$("="), string);
        ((Window)object).ц = object3 = object4;
        ((Window)object10).Ե = object2 = object3;
        String string2 = "";
        ((Window)object10).width = (double)string2;
        ((Window)object).height = d6 = d4;
        ElementBase.setX(d5);
        ElementBase.setY((double)object);
        ((Window)object9).Ͱ = d2;
        ((Window)object9).Є = d3;
        ((Window)object8).ƺ = d2;
        ((Window)object8).ɮ = d3;
        double d8 = d4;
        IBindManager iBindManager = RusherHackAPI.getBindManager();
        IBindManager.register((IBindable)object);
        if (d8 != null) {
            Setting.Ǭ(true);
        }
    }

    /*
     * Exception decompiling
     */
    @Override
    public JsonElement serialize() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl82 : ALOAD - null : trying to set 17 previously set to 12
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

    public AbstractCommand createCommand() {
        return new ToggleableFeatureCommand(this);
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        Window window;
        int n4 = n3;
        Window window2 = window = this;
        WindowView windowView = Window.getRootView();
        return WindowView.keyTyped(n, n2, n4);
    }

    @Override
    public String getDescription() {
        return this.Ե;
    }

    @Override
    public double getHeight() {
        return this.height;
    }

    @Nullable
    public IGraphic getIcon() {
        return this.Ʊ;
    }

    @Override
    public double getWidth() {
        return this.width;
    }

    public void setIcon(IGraphic object) {
        Object object2;
        Window window = object3;
        Object object3 = object;
        object = window;
        ((Window)object).Ʊ = object2 = object3;
    }

    @Override
    public String getName() {
        return this.Ȕ;
    }

    @Override
    public boolean isDragging() {
        return this.Ւ;
    }

    @Override
    public boolean mouseScrolled(double d2, double d3, double d4) {
        int n = 3 >> 2;
        Window window = this;
        WindowView windowView = Window.getRootView();
        WindowView.mouseScrolled(d2, d3, d4);
        return (boolean)windowView;
    }

    public void setHidden(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        Window window = this;
        window.ф = bl2 = bl3;
    }

    @Override
    public void tick() {
        Window window = this;
        WindowView windowView = Window.getRootView();
        WindowView.tick();
    }

    @Override
    public boolean isHidden() {
        return this.ф;
    }

    public boolean renderIcon(double d2, double d3, double d4, double d5) {
        if (this.Ʊ != null) {
            int n = 4 ^ 5;
            Window window = this;
            IRenderer2D iRenderer2D = Window.getRenderer();
            double d6 = d5;
            double d7 = d4;
            double d8 = d3;
            double d9 = d2;
            IRenderer2D.drawGraphicRectangle(this.Ʊ, d9, d8, d7, d6);
            return (boolean)iRenderer2D;
        }
        return false;
    }

    @Override
    public String getDisplayName() {
        return this.ц;
    }

    public void setDragging(boolean bl, double d2, double d3) {
        double d4;
        double d5;
        boolean bl2;
        Window window;
        boolean bl3 = bl;
        Window window2 = window = this;
        window.Ւ = bl2 = bl3;
        window2.ʮ = d5 = d2;
        window2.Ɠ = d4 = d3;
    }

    public static void Ǎ(Setting[] settingArray) {
        Ϗ = settingArray;
    }

    public static Setting[] ʧ() {
        return Ϗ;
    }

    static {
        i = new HashMap(13);
        Window.Ǎ(null);
    }

    private static class_151 c(class_151 class_1512) {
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

