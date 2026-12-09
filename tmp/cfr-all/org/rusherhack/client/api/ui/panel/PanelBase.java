/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.ui.panel;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.JsonSerializable;

public abstract class PanelBase<T extends IPanelItem>
extends ScaledElementBase
implements IRenderable2D,
ITickable,
IClickable,
IScrollable,
ITypeable,
IHideable,
JsonSerializable,
INamed,
IReferenceable {
    private final String ɋ;
    private boolean ȸ;
    public final PanelHandlerBase handler;
    public final List<T> items;
    private String Ɏ;
    private static final Map g = new HashMap(13);

    public void setVisible(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        PanelBase panelBase = this;
        panelBase.ȸ = bl2 = bl3;
    }

    public T addItem(T object) {
        PanelBase panelBase = panelBase2;
        PanelBase<T> panelBase2 = object;
        object = panelBase;
        PanelBase<T> panelBase3 = panelBase2;
        PanelBase<T> panelBase4 = panelBase3;
        List.add(panelBase3);
        return (T)((PanelBase)object).items;
    }

    public List<T> getItemList() {
        return this.items;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean deserialize(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl134 : ICONST_1 - null : trying to set 14 previously set to 17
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
    public IFontRenderer getFontRenderer() {
        PanelHandlerBase panelHandlerBase = this.handler;
        return PanelHandlerBase.getFontRenderer();
    }

    @Override
    public String getReferenceKey() {
        String string = ItemReference.$("AXXFDX\r");
        Object[] objectArray = new Object[2 ^ 3];
        Object[] objectArray2 = objectArray;
        Object[] objectArray3 = objectArray;
        String string2 = ItemReference.$(")");
        PanelBase.getName()[String.replace((CharSequence)((CharSequence)EnchantReference.$((String)"b")), (CharSequence)((CharSequence)string2))] = String.toLowerCase();
        PanelBase panelBase = this;
        return String.format((String)(2 & 5), (Object[])panelBase);
    }

    public void setDisplayName(String object) {
        Object object2;
        PanelBase panelBase = object3;
        Object object3 = object;
        object = panelBase;
        ((PanelBase)object).Ɏ = object2 = object3;
    }

    @Override
    public String getDisplayName() {
        return this.Ɏ;
    }

    public T addItem(IFeature iReferenceable) {
        PanelBase panelBase = iReferenceable2;
        IReferenceable iReferenceable2 = iReferenceable;
        IReferenceable iReferenceable3 = iReferenceable = panelBase;
        IReferenceable iReferenceable4 = iReferenceable3;
        IReferenceable iReferenceable5 = iReferenceable3;
        return (T)PanelBase.addItem((IPanelItem)PanelBase.createFeatureItem((IFeature)iReferenceable2));
    }

    public abstract T createFeatureItem(IFeature var1);

    public void sort() {
    }

    public PanelHandlerBase getPanelHandler() {
        return this.handler;
    }

    public PanelBase(PanelHandlerBase<? extends PanelBase<T>> panelHandlerBase, String object) {
        Object object2;
        PanelBase panelBase = object3;
        Object object3 = object;
        object = panelBase;
        PanelItemBase.ϯ();
        Object object4 = object;
        ((ScaledElementBase)object)();
        int n = 3 & 5;
        ((PanelBase)object).ȸ = n;
        Object object5 = object;
        ((PanelBase)object4).items = new ArrayList<T>();
        ((PanelBase)object4).Ɏ = object2 = object3;
        ((PanelBase)object4).ɋ = object2;
        ((PanelBase)object).handler = panelHandlerBase;
    }

    @Override
    public IRenderer2D getRenderer() {
        PanelHandlerBase panelHandlerBase = this.handler;
        return IRenderable2D.getRenderer();
    }

    @Override
    public JsonElement serialize() {
        PanelBase panelBase = panelBase2;
        PanelBase panelBase2 = new JsonObject();
        int n = PanelItemBase.ʘ();
        PanelBase panelBase3 = panelBase2;
        PanelBase panelBase4 = panelBase3;
        String string = "4X1X ]'";
        PanelBase panelBase5 = panelBase3;
        String string2 = "";
        PanelBase panelBase6 = panelBase2;
        PanelBase panelBase7 = panelBase6;
        String string3 = ":";
        PanelBase panelBase8 = panelBase6;
        String string4 = ItemReference.$("FE");
        String string5 = PanelBase.getName();
        JsonObject.addProperty((String)((String)((Object)panelBase)), (String)string5);
        String string6 = EnchantReference.$(string4);
        Double d2 = ElementBase.getX();
        JsonObject.addProperty((String)((String)((Object)panelBase)), (Number)d2);
        String string7 = ItemReference.$(string6);
        Double d3 = ElementBase.getY();
        JsonObject.addProperty((String)((String)((Object)panelBase)), (Number)d3);
        String string8 = EnchantReference.$(string7);
        Boolean bl = (!PanelBase.isHidden() ? 4 ^ 5 : 0) != 0;
        JsonObject.addProperty((String)((String)((Object)panelBase)), (Boolean)bl);
        return panelBase2;
    }

    @Override
    public String getName() {
        return this.ɋ;
    }

    @Override
    public boolean isHidden() {
        int n = PanelItemBase.ϯ();
        if (!this.ȸ) {
            return (3 & 5) != 0;
        }
        return false;
    }

    private static class_151 b(class_151 class_1512) {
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

