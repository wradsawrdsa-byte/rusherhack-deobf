/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_151
 *  net.minecraft.class_1792
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_1792;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.ItemListSetting;
import org.rusherhack.client.api.utils.registry.ItemRegistry;
import org.rusherhack.client.impl.ʅ;
import org.rusherhack.client.impl.Ͱ;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.utils.MathUtils;

public final class ʧ
extends ItemListSetting {
    private final HashMap<class_1792, Integer> Ł;
    public final /* synthetic */ Ͱ k;
    private static final Map q = new HashMap(13);

    @Override
    public JsonElement serializeElement(class_1792 class_17922) {
        ʧ ʧ2 = this;
        JsonElement jsonElement = super.serializeElement(class_17922);
        ʧ ʧ3 = this = new JsonObject();
        String string = ", # =";
        ʧ ʧ4 = ʧ3;
        ʧ ʧ5 = ʧ3;
        JsonElement jsonElement2 = jsonElement;
        JsonObject.add((String)MathUtils.$("uRyK"), (JsonElement)jsonElement2);
        String string2 = StringCapture.$((String)((Object)ʧ3));
        Integer n = ʧ.ļ(class_17922);
        JsonObject.addProperty((String)((String)((Object)ʧ2)), (Number)n);
        return string2;
    }

    /*
     * Exception decompiling
     */
    @Override
    public class_1792 deserializeElement(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl82 : ALOAD_0 - null : trying to set 3 previously set to 6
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

    public boolean Ș(class_1792 object) {
        ʧ ʧ2 = ʧ3;
        ʧ ʧ3 = object;
        object = ʧ2;
        return super.add(ʧ3);
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        ʧ ʧ2 = iFeature;
        IFeature iFeature = iHideable;
        iHideable = ʧ2;
        return new ʅ((ʧ)iHideable, (AbstractCommand)iFeature, MathUtils.$("GxB"), StringCapture.$("++<o.!o&;*\"o; o;'*o#&<;"));
    }

    @Override
    public String[] getElementAttributes(class_1792 object) {
        ʧ ʧ2 = ʧ3;
        ʧ ʧ3 = object;
        object = ʧ2;
        if (ʧ3 == null) {
            String[] stringArray = new String[2];
            stringArray[3 ^ 3] = MathUtils.$("URyK");
            stringArray[2 ^ 3] = StringCapture.$("\f # =");
            return stringArray;
        }
        Object object2 = object;
        int n = ʧ.ļ((class_1792)ʧ3);
        String[] stringArray = new String[2];
        String[] stringArray2 = stringArray;
        (3 >> 2)[object] = ItemListSetting.getElementDisplayName((class_1792)ʧ3);
        stringArray[3 >> 1] = Integer.toHexString(n);
        return stringArray;
    }

    @Override
    public boolean add(Object object) {
        ʧ ʧ2 = object2;
        Object object2 = object;
        Object object3 = object = ʧ2;
        return ʧ.Ș((class_1792)object2);
    }

    public ʧ(Ͱ ͱ2, String string, String object) {
        ʧ ʧ2 = object2;
        Object object2 = object;
        object = ʧ2;
        ((ʧ)object).k = ͱ2;
        ((ItemListSetting)object)(string, (String)object2, (3 & 5) != 0, ItemRegistry.getItems(StringCapture.$("<':#$*=<")));
        Object object3 = object;
        ((ʧ)object3).Ł = new HashMap();
    }

    @Override
    public void reset(boolean bl) {
        ʧ ʧ2;
        boolean bl2 = bl;
        ʧ ʧ3 = ʧ2 = this;
        super.reset(bl2);
        HashMap<class_1792, Integer> hashMap = ʧ3.Ł;
        HashMap.clear();
    }

    public int ļ(class_1792 object) {
        ʧ ʧ2 = ʧ3;
        ʧ ʧ3 = object;
        object = ʧ2;
        HashMap<class_1792, Integer> hashMap = ((ʧ)object).Ł;
        ʧ ʧ4 = ʧ3;
        Integer n = HashMap.getOrDefault(((ʧ)object).k.Ӻ, ColorSetting.getValueRGB());
        return Integer.intValue();
    }

    @Override
    public void clear() {
        ʧ ʧ2 = this;
        ʧ ʧ3 = ʧ2;
        HashMap<class_1792, Integer> hashMap = ʧ2.Ł;
        HashMap.clear();
        super.clear();
    }

    /*
     * Exception decompiling
     */
    public void ɮ(class_1792 var1, int var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl30 : RETURN - null : trying to set 1 previously set to 2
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

    private static class_151 d(class_151 class_1512) {
        return class_1512;
    }

    private static String d(byte[] byArray) {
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

