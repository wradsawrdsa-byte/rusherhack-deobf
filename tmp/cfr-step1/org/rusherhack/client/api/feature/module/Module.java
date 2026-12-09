/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  net.minecraft.class_151
 *  net.minecraft.class_2561
 */
package org.rusherhack.client.api.feature.module;

import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_151;
import net.minecraft.class_2561;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.command.ModuleCommand;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.logging.ILoggable;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.notification.NotificationType;
import org.rusherhack.core.setting.Setting;

public abstract class Module
implements IModule,
EventListener,
ILoggable,
Globals {
    private final String χ;
    private final List<String> Β;
    private boolean Ӡ;
    private boolean Ω;
    private final List<Setting<?>> ԇ;
    public final ILogger logger;
    private boolean h;
    private final ModuleCategory Y;
    private String Հ;
    private String Һ;
    private boolean ӫ;
    private static Setting[] ƭ;
    private static final Map hb;

    @Override
    public boolean isListening() {
        return this.Ω;
    }

    public void setListening(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        Module module = this;
        module.Ω = bl2 = bl3;
    }

    @Override
    public String getName() {
        return this.χ;
    }

    public AbstractCommand createCommand() {
        return new ModuleCommand(this);
    }

    @Override
    public boolean isDrawn() {
        Setting[] settingArray = Module.Ϧ();
        Module module = this;
        if (!Module.isHidden() && this.ӫ) {
            return (3 & 5) != 0;
        }
        return false;
    }

    public Module(String string, String string2, ModuleCategory iReferenceable) {
        String string3;
        String string4;
        Module module = iReferenceable2;
        IReferenceable iReferenceable2 = iReferenceable;
        iReferenceable = module;
        Setting[] settingArray = Module.Ϧ();
        IReferenceable iReferenceable3 = iReferenceable;
        IReferenceable iReferenceable4 = iReferenceable;
        IReferenceable iReferenceable5 = iReferenceable;
        IReferenceable iReferenceable6 = iReferenceable;
        ((Module)iReferenceable6).Β = new ArrayList<String>();
        int n = 5 >> 3;
        ((Module)iReferenceable5).h = n;
        int n2 = 3 >> 1;
        ((Module)iReferenceable5).ӫ = n2;
        int n3 = n2;
        ((Module)iReferenceable4).Ӡ = n3;
        int n4 = 4 ^ 5;
        ((Module)iReferenceable4).Ω = n4;
        IReferenceable iReferenceable7 = iReferenceable;
        ((Module)iReferenceable3).ԇ = new ArrayList();
        ((Module)iReferenceable3).Հ = string4 = string;
        ((Module)iReferenceable3).χ = string4;
        Setting[] settingArray2 = settingArray;
        IReferenceable iReferenceable8 = iReferenceable;
        IReferenceable iReferenceable9 = iReferenceable8;
        IReferenceable iReferenceable10 = iReferenceable;
        ((Module)iReferenceable10).Һ = string3 = string2;
        ((Module)iReferenceable10).Y = iReferenceable2;
        ((Module)iReferenceable8).logger = RusherHackAPI.createLogger(((Module)iReferenceable8).χ);
        String[] stringArray = new String[5 >> 2];
        stringArray[3 & 4] = ((Module)iReferenceable).χ;
        Module.addAliases(stringArray);
    }

    @Override
    public String getReferenceKey() {
        return "feature.module." + IModule.super.getReferenceKey();
    }

    public Module(String string, ModuleCategory iReferenceable) {
        Module module = iReferenceable2;
        IReferenceable iReferenceable2 = iReferenceable;
        iReferenceable = module;
        super(string, "", (ModuleCategory)iReferenceable2);
    }

    @Override
    public void setDrawn(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        Module module = this;
        module.ӫ = bl2 = bl3;
    }

    @Override
    public ModuleCategory getCategory() {
        return this.Y;
    }

    /*
     * Exception decompiling
     */
    public void sendNotification(NotificationType var1, class_2561 var2, int var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28 : RETURN - null : trying to set 1 previously set to 3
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

    /*
     * Exception decompiling
     */
    public void sendNotification(NotificationType var1, class_2561 var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25 : RETURN - null : trying to set 1 previously set to 3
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

    /*
     * Exception decompiling
     */
    @Override
    public void sendNotification(NotificationType var1, String var2, int var3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl28 : RETURN - null : trying to set 1 previously set to 3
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

    public void addAliases(String ... stringArray) {
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        List<String> list = ((Module)stringArray).Β;
        List.addAll((Collection)Arrays.asList((Object[])stringArray3));
    }

    @Override
    public String getDisplayName() {
        return this.Հ;
    }

    /*
     * Exception decompiling
     */
    @Override
    public JsonElement serialize() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl61 : ALOAD - null : trying to set 10 previously set to 5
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

    /*
     * Exception decompiling
     */
    @Override
    public boolean deserialize(JsonElement var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl191 : INVOKESTATIC - null : trying to set 18 previously set to 15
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

    @Deprecated(forRemoval=true)
    public void setNotifications(boolean bl) {
        Module module;
        boolean bl2 = bl;
        Module module2 = module = this;
        Module.setNotify(bl2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void sendNotification(NotificationType var1, String var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl25 : RETURN - null : trying to set 1 previously set to 3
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
    public ILogger getLogger() {
        return this.logger;
    }

    @Override
    public String getDescription() {
        return this.Һ;
    }

    @Override
    public boolean isHidden() {
        return this.h;
    }

    @Override
    public List<Setting<?>> getSettings() {
        return this.ԇ;
    }

    public boolean shouldNotify() {
        return this.Ӡ;
    }

    public void setDescription(String object) {
        Object object2;
        Module module = object3;
        Object object3 = object;
        object = module;
        ((Module)object).Һ = object2 = object3;
    }

    @Override
    public void registerSettings(Setting<?> ... settingArray) {
        Setting<?>[] settingArray2 = settingArray3;
        Setting<?>[] settingArray3 = settingArray;
        settingArray = settingArray2;
        IModule.super.registerSettings(settingArray3);
    }

    public void setHidden(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        Module module = this;
        module.h = bl2 = bl3;
    }

    @Deprecated(forRemoval=true)
    public boolean areNotificationsEnabled() {
        Module module = this;
        return Module.shouldNotify();
    }

    public void setNotify(boolean bl) {
        boolean bl2;
        boolean bl3 = bl;
        Module module = this;
        module.Ӡ = bl2 = bl3;
    }

    @Override
    public String[] getAliases() {
        List<String> list = this.Β;
        return (String[])List.toArray((Object[])new String[3 ^ 3]);
    }

    public void setDisplayName(String object) {
        Object object2;
        Module module = object3;
        Object object3 = object;
        Object object4 = object = module;
        ((Module)object).Հ = object2 = object3;
        String[] stringArray = new String[3 & 5];
        stringArray[3 >> 2] = object3;
        Module.addAliases(stringArray);
    }

    public static void ď(Setting[] settingArray) {
        ƭ = settingArray;
    }

    public static Setting[] Ϧ() {
        return ƭ;
    }

    static {
        hb = new HashMap(13);
        Module.ď(new Setting[1]);
    }

    private static class_151 b(class_151 class_1512) {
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

