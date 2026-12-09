/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  net.minecraft.class_151
 */
package org.rusherhack.client.api.feature.module;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.arg.EnchantReference;
import org.rusherhack.client.api.feature.module.Module;
import org.rusherhack.client.api.system.IRusherHackRegistry;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;

public final class ModuleCategory
implements INamed,
IReferenceable {
    public static final ModuleCategory MOVEMENT;
    public static final ModuleCategory EXTERNAL;
    public static final ModuleCategory COMBAT;
    private static final List<ModuleCategory> ң;
    public static final ModuleCategory CHAT;
    public static final ModuleCategory MISC;
    public static final ModuleCategory PLAYER;
    public static final ModuleCategory WORLD;
    private String ј;
    public static final ModuleCategory RENDER;
    public static final ModuleCategory CLIENT;
    private final String Ӌ;
    private static final Map d;

    @Deprecated
    public static ModuleCategory[] values() {
        List<ModuleCategory> list = ң;
        return (ModuleCategory[])List.toArray((Object[])new ModuleCategory[3 ^ 3]);
    }

    /*
     * Exception decompiling
     */
    public static ModuleCategory getCategoryByName(String var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl29 : ILOAD - null : trying to set 6 previously set to 5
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
        String string = EnchantReference.$("\\-U7]'!P6T%^0Hl1");
        Object[] objectArray = new Object[3 & 5];
        Object[] objectArray2 = objectArray;
        Object[] objectArray3 = objectArray;
        String string2 = EnchantReference.$("");
        ModuleCategory.getName()[String.replace((CharSequence)((CharSequence)Timer.$((String)"")), (CharSequence)((CharSequence)string2))] = String.toLowerCase();
        ModuleCategory moduleCategory = this;
        return String.format((String)(3 ^ 3), (Object[])moduleCategory);
    }

    public boolean isDefaultCategory() {
        Setting[] settingArray = Module.Ϧ();
        if (this == CHAT || this == COMBAT || this == MISC || this == MOVEMENT || this == PLAYER || this == RENDER || this == WORLD || this == CLIENT) {
            return true;
        }
        return false;
    }

    @Override
    public String getName() {
        return this.Ӌ;
    }

    public ModuleCategory(String object) {
        Object object2;
        ModuleCategory moduleCategory = object3;
        Object object3 = object;
        object = moduleCategory;
        object();
        ((ModuleCategory)object).ј = object2 = object3;
        ((ModuleCategory)object).Ӌ = object2;
    }

    @Override
    public String getDisplayName() {
        return this.ј;
    }

    static {
        d = new HashMap(13);
        ң = new ArrayList<ModuleCategory>();
        CHAT = new ModuleCategory(Timer.$("\tP+L"));
        COMBAT = new ModuleCategory(EnchantReference.$("r-\\ P6"));
        MISC = new ModuleCategory(Timer.$("u#K)]&T+V/W?K"));
        MOVEMENT = new ModuleCategory(EnchantReference.$("|-G'\\'_6"));
        PLAYER = new ModuleCategory(Timer.$("T+A/J"));
        RENDER = new ModuleCategory(EnchantReference.$("c'_&T0"));
        WORLD = new ModuleCategory(Timer.$("o%J&\\"));
        CLIENT = new ModuleCategory(EnchantReference.$("r.X'_6"));
        EXTERNAL = new ModuleCategory(Timer.$("@>]8V+T"));
    }

    public static ModuleCategory register(String string) {
        ModuleCategory moduleCategory = new ModuleCategory(string);
        ModuleCategory.ǘ(moduleCategory);
        return moduleCategory;
    }

    private static void ǘ(ModuleCategory moduleCategory) {
        IRusherHackRegistry iRusherHackRegistry = RusherHackAPI.getRegistry();
        IRusherHackRegistry.register(moduleCategory);
        List<ModuleCategory> list = ң;
        List.add(moduleCategory);
    }

    public static List<ModuleCategory> getCategories() {
        return ImmutableList.copyOf((Collection)ң);
    }

    public void setDisplayName(String object) {
        Object object2;
        ModuleCategory moduleCategory = object3;
        Object object3 = object;
        object = moduleCategory;
        ((ModuleCategory)object).ј = object2 = object3;
    }

    /*
     * Exception decompiling
     */
    public static void initializeCategories() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : RETURN - null : trying to set 1 previously set to 2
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

    public static ModuleCategory getOrRegister(String object) {
        Setting[] settingArray = Module.Ϧ();
        Object object2 = object;
        if ((object = ModuleCategory.getCategoryByName((String)object2)) != null) {
            return object;
        }
        return ModuleCategory.register((String)object2);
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

