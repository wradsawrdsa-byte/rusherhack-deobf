/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  net.minecraft.class_1299
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.EntityTypeListSetting;
import org.rusherhack.client.api.utils.InputBuilder;
import org.rusherhack.client.impl.Ͱ;
import org.rusherhack.client.impl.Ψ;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.feature.IFeature;

public final class ɡ
extends EntityTypeListSetting {
    private final HashMap<class_1299<?>, Integer> ĺ;
    public final /* synthetic */ Ͱ ȳ;
    private static final Map p = new HashMap(13);

    @Override
    public boolean add(Object object) {
        ɡ ɡ2 = object2;
        Object object2 = object;
        Object object3 = object = ɡ2;
        return ɡ.ɢ((class_1299)object2);
    }

    /*
     * Exception decompiling
     */
    public void Ն(class_1299<?> var1, int var2) {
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

    @Override
    public String[] getElementAttributes(class_1299<?> class_12992) {
        class_1299<?> class_12993 = class_12994;
        class_1299<?> class_12994 = class_12992;
        class_12992 = class_12993;
        if (class_12994 == null) {
            String[] stringArray = new String[2];
            stringArray[5 >> 3] = InputBuilder.$("lZ]]]M\t`PDL");
            stringArray[5 >> 2] = StringCapture.$("\f # =");
            return stringArray;
        }
        class_1299<?> class_12995 = class_12992;
        int n = ɡ.Ŧ(class_12994);
        String[] stringArray = new String[2];
        String[] stringArray2 = stringArray;
        (2 & 5)[class_12992] = EntityTypeListSetting.getElementDisplayName(class_12994);
        stringArray[3 & 5] = Integer.toHexString(n);
        return stringArray;
    }

    public int Ŧ(class_1299<?> class_12992) {
        class_1299<?> class_12993 = class_12994;
        class_1299<?> class_12994 = class_12992;
        class_12992 = class_12993;
        HashMap<class_1299<?>, Integer> hashMap = ((ɡ)class_12992).ĺ;
        class_1299<?> class_12995 = class_12994;
        Integer n = HashMap.getOrDefault(((ɡ)class_12992).ȳ.Ӻ, ColorSetting.getValueRGB());
        return Integer.intValue();
    }

    @Override
    public JsonElement serializeElement(class_1299<?> class_12992) {
        ɡ ɡ2 = this;
        JsonElement jsonElement = super.serializeElement(class_12992);
        ɡ ɡ3 = this = new JsonObject();
        String string = ", # =";
        ɡ ɡ4 = ɡ3;
        ɡ ɡ5 = ɡ3;
        JsonElement jsonElement2 = jsonElement;
        JsonObject.add((String)InputBuilder.$("LZ]]]Mv@PDL"), (JsonElement)jsonElement2);
        String string2 = StringCapture.$((String)((Object)ɡ3));
        Integer n = ɡ.Ŧ(class_12992);
        JsonObject.addProperty((String)((String)((Object)ɡ2)), (Number)n);
        return string2;
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        ɡ ɡ2 = iFeature;
        IFeature iFeature = iHideable;
        iHideable = ɡ2;
        return new Ψ((ɡ)iHideable, (AbstractCommand)iFeature, InputBuilder.$("HPM"), StringCapture.$("++<o.!o*!;&;6o;6?*o; o;'*o#&<;"));
    }

    /*
     * Exception decompiling
     */
    @Override
    public class_1299<?> deserializeElement(JsonElement var1) {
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

    @Override
    public void reset(boolean bl) {
        ɡ ɡ2;
        boolean bl2 = bl;
        ɡ ɡ3 = ɡ2 = this;
        super.reset(bl2);
        HashMap<class_1299<?>, Integer> hashMap = ɡ3.ĺ;
        HashMap.clear();
    }

    public ɡ(Ͱ ͱ2, String string, String object) {
        ɡ ɡ2 = object2;
        Object object2 = object;
        object = ɡ2;
        ((ɡ)object).ȳ = ͱ2;
        ((EntityTypeListSetting)object)(string, (String)object2, (2 ^ 3) != 0, new class_1299[3 ^ 3]);
        Object object3 = object;
        ((ɡ)object3).ĺ = new HashMap();
    }

    public boolean ɢ(class_1299<?> class_12992) {
        class_1299<?> class_12993 = class_12994;
        class_1299<?> class_12994 = class_12992;
        class_12992 = class_12993;
        return super.add(class_12994);
    }

    @Override
    public void clear() {
        ɡ ɡ2 = this;
        ɡ ɡ3 = ɡ2;
        HashMap<class_1299<?>, Integer> hashMap = ɡ2.ĺ;
        HashMap.clear();
        super.clear();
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

