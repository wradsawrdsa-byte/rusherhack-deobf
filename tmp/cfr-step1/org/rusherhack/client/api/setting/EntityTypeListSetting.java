/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 *  net.minecraft.class_1299
 *  net.minecraft.class_151
 *  net.minecraft.class_2561
 *  net.minecraft.class_5250
 */
package org.rusherhack.client.api.setting;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1299;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import net.minecraft.class_5250;
import org.rusherhack.client.api.render.DrawMode;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.setting.EntityTypeListSetting$1;
import org.rusherhack.client.api.setting.EntityTypeListSetting$2;
import org.rusherhack.client.api.setting.EntityTypeListSetting$3;
import org.rusherhack.client.api.utils.registry.EntityTypeRegistry;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.ListSetting;

public class EntityTypeListSetting
extends ListSetting<class_1299<?>> {
    private static final Map m = new HashMap(13);

    public EntityTypeListSetting(String string, String string2, class_1299<?> ... class_1299Array) {
        class_1299<?>[] class_1299Array2 = class_1299Array3;
        class_1299<?>[] class_1299Array3 = class_1299Array;
        class_1299Array = class_1299Array2;
        super(string, string2, new HashSet(List.of(class_1299Array3)));
    }

    @Override
    public Collection<class_1299<?>> getPossibleElements() {
        Map<String, class_1299<?>> map = EntityTypeRegistry.ENTITY_TYPES;
        return Map.values();
    }

    @Override
    public String[] getElementAttributes(class_1299<?> class_12992) {
        class_1299<?> class_12993 = class_12994;
        class_1299<?> class_12994 = class_12992;
        class_12992 = class_12993;
        if (class_12994 == null) {
            String[] stringArray = new String[3 & 5];
            stringArray[2 & 5] = CommandProcessingSink.$("4' 0Q\b9");
            return stringArray;
        }
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        (3 >> 2)[class_12992] = EntityTypeListSetting.getElementDisplayName(class_12994);
        return stringArray;
    }

    @Override
    public String getElementDisplayName(class_1299<?> class_12992) {
        class_1299<?> class_12993 = class_12994;
        class_1299<?> class_12994 = class_12992;
        class_12992 = class_12993;
        class_1299<?> class_12995 = class_12994;
        class_5250 class_52502 = class_2561.method_43471((String)class_1299.method_5882());
        return class_5250.getString();
    }

    public EntityTypeListSetting(String string, class_1299<?> ... class_1299Array) {
        class_1299<?>[] class_1299Array2 = class_1299Array3;
        class_1299<?>[] class_1299Array3 = class_1299Array;
        class_1299Array = class_1299Array2;
        super(string, "", new HashSet(List.of(class_1299Array3)));
    }

    @Override
    public JsonElement serializeElement(class_1299<?> class_12992) {
        class_1299<?> class_12993 = class_12994;
        class_1299<?> class_12994 = class_12992;
        class_12992 = class_12993;
        return new JsonPrimitive(EntityTypeRegistry.getID(class_12994));
    }

    @Override
    public class_1299<?> parseElement(String object) {
        String string = ColorSetting.ʚ();
        EntityTypeListSetting entityTypeListSetting = class_1299Array;
        class_1299<?>[] class_1299Array = object;
        object = entityTypeListSetting;
        if ((class_1299Array = EntityTypeRegistry.getEntityTypes((String)class_1299Array)).length == 0) {
            return null;
        }
        return class_1299Array[2 & 5];
    }

    /*
     * Exception decompiling
     */
    @Override
    public class_1299<?> deserializeElement(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32 : ACONST_NULL - null : trying to set 0 previously set to 1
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
    public AbstractCommand createCommand(AbstractCommand iHideable) {
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        return super.createCommand((AbstractCommand)iFeature);
    }

    @Override
    public AbstractCommand createRemoveCommand(AbstractCommand iHideable) {
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        iFeature = new EntityTypeListSetting$2((EntityTypeListSetting)iHideable, (AbstractCommand)iFeature, DrawMode.$("vbihrb"), CommandProcessingSink.$("$?:Q(i' 0Q=\b9i;$Q=,Q%:"));
        IFeature iFeature2 = iFeature;
        String[] stringArray = new String[3];
        stringArray[3 ^ 3] = DrawMode.$("vj");
        stringArray[4 ^ 5] = CommandProcessingSink.$("-%=");
        stringArray[2] = DrawMode.$("cak");
        AbstractCommand.addAliases(stringArray);
        return iFeature;
    }

    @Override
    public AbstractCommand createListCommand(AbstractCommand iHideable) {
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        return new EntityTypeListSetting$3((EntityTypeListSetting)iHideable, (AbstractCommand)iFeature, CommandProcessingSink.$("%:"), DrawMode.$("Kmtp'poa'aipnp~$s}wat$nj'poa'hnws"));
    }

    public EntityTypeListSetting(String string, String string2, boolean bl, class_1299<?> ... class_1299Array) {
        class_1299<?>[] class_1299Array2 = class_1299Array3;
        class_1299<?>[] class_1299Array3 = class_1299Array;
        class_1299Array = class_1299Array2;
        super(string, string2, bl, new HashSet(List.of(class_1299Array3)));
    }

    @Override
    public AbstractCommand createAddCommand(AbstractCommand iHideable) {
        EntityTypeListSetting entityTypeListSetting = iFeature;
        IFeature iFeature = iHideable;
        iHideable = entityTypeListSetting;
        return new EntityTypeListSetting$1((EntityTypeListSetting)iHideable, (AbstractCommand)iFeature, DrawMode.$("f`c"), CommandProcessingSink.$("0-:Q(i' 0Q=\b9i&Q=,Q%:"));
    }

    private static class_151 c(class_151 class_1512) {
        return class_1512;
    }

    private static String c(byte[] byArray) {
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

