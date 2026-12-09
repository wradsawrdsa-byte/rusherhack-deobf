/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.objects.ObjectSet
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.ObjectSet;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import net.minecraft.class_151;
import org.rusherhack.client.api.bind.IBindManager;
import org.rusherhack.client.api.bind.key.GLFWConstants;
import org.rusherhack.client.api.bind.key.KeyboardKey;
import org.rusherhack.client.api.bind.key.MouseKey;
import org.rusherhack.client.api.config.JsonConfiguration;
import org.rusherhack.client.api.events.client.input.EventKeyboard;
import org.rusherhack.client.api.events.client.input.EventMouse$Key;
import org.rusherhack.client.api.events.internal.EventKeybindPress;
import org.rusherhack.client.api.ui.window.WindowViewHandlerBase;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.û_0;
import org.rusherhack.client.impl.Ƈ;
import org.rusherhack.client.impl.Ћ;
import org.rusherhack.client.impl.ռ_0;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;

public final class Ā
extends BindManagerBase
implements IBindManager {
    private final JsonConfiguration ћ;
    private final Ƈ k;
    private final JsonConfiguration η;
    private final JsonConfiguration Ӌ;
    private final ռ_0 Ř;
    private final Ћ Ժ;
    private static Setting[] ĺ;
    private static final Map f;

    @Override
    public IKey createKeyboardKey(int n) {
        int n2 = n;
        Ā ā = this;
        return new KeyboardKey(n2);
    }

    private static /* synthetic */ boolean lambda$onKeybindPress$0(EventKeybindPress eventKeybindPress, Object2ObjectMap.Entry object) {
        EventKeybindPress eventKeybindPress2 = eventKeybindPress;
        eventKeybindPress = object;
        Object object2 = object = eventKeybindPress2;
        EventKeybindPress eventKeybindPress3 = eventKeybindPress;
        return EventKeybindPress.doesMatch((IKey)Object2ObjectMap.Entry.getValue());
    }

    @Subscribe
    private void Ņ(EventKeybindPress object) {
        Ā ā = object2;
        Object object2 = object;
        Object object3 = object = ā;
        Object2ObjectMap<IBindable, IKey> object2ObjectMap = BindManagerBase.getBindRegistry();
        ObjectSet objectSet = Object2ObjectMap.object2ObjectEntrySet();
        Stream stream = ObjectSet.stream();
        Stream<Object> stream2 = Stream.filter(arg_0 -> Ā.lambda$wrap$0((EventKeybindPress)object2, arg_0));
        Stream.forEach(entry -> {
            Object2ObjectMap.Entry entry2 = entry;
            IBindable iBindable = (IBindable)Object2ObjectMap.Entry.getKey();
            IBindable.onKeybindEvent();
        });
    }

    /*
     * Exception decompiling
     */
    @Subscribe(stage=Stage.ALL)
    private void ɛ(EventKeyboard var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl67 : GETSTATIC - null : trying to set 4 previously set to 5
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
    public IKey parseKey(String object) {
        Ā ā = object2;
        Object object2 = object;
        object = ā;
        return GLFWConstants.fromLabel((String)object2);
    }

    @Override
    public IKey createMouseKey(int n) {
        int n2 = n;
        Ā ā = this;
        return new MouseKey(n2);
    }

    public Ā() {
        Setting[] settingArray = Ā.і();
        Ā ā = this;
        Ā ā2 = this;
        String string = WindowViewHandlerBase.$("v\rl|");
        this.Ӌ = JsonConfiguration.createConfiguration(ItemUtils.$("_R"), string);
        String string2 = WindowViewHandlerBase.$("t\bzv");
        ā2.η = JsonConfiguration.createConfiguration(ItemUtils.$("_R"), string2);
        String string3 = WindowViewHandlerBase.$("m|");
        ā2.ћ = JsonConfiguration.createConfiguration(ItemUtils.$("_R"), string3);
        Ā ā3 = this;
        ā.Ժ = new Ћ(this);
        Ā ā4 = this;
        ā3.Ř = new ռ_0(this);
        Ā ā5 = this;
        ā.k = new Ƈ(this);
        EventBus.subscribe(this);
        EventBus eventBus = џ_0.Վ;
        џ_0 џ_02 = џ_0.π;
        û_0 û_02 = џ_0.ʬ();
        Ā ā6 = this;
        Ћ ћ = ā6.Ժ;
        û_0.registerConfig(ā6.Ӌ, ћ);
        џ_0 џ_03 = џ_0.π;
        û_0 û_03 = џ_0.ʬ();
        Ā ā7 = this;
        ռ_0 ռ_02 = ā7.Ř;
        û_0.registerConfig(ā7.η, ռ_02);
        џ_0 џ_04 = џ_0.π;
        û_0 û_04 = џ_0.ʬ();
        Ā ā8 = this;
        Ƈ ƈ = ā8.k;
        û_0.registerConfig(ā8.ћ, ƈ);
        if (eventBus == null) {
            Setting.Ǭ(true);
        }
    }

    /*
     * Exception decompiling
     */
    @Subscribe
    private void έ(EventMouse$Key var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : RETURN - null : trying to set 1 previously set to 3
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

    public static void ȉ(Setting[] settingArray) {
        ĺ = settingArray;
    }

    public static Setting[] і() {
        return ĺ;
    }

    static {
        f = new HashMap(13);
        Ā.ȉ(new Setting[2]);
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

    private static /* synthetic */ boolean lambda$wrap$0(EventKeybindPress eventKeybindPress, Object object) {
        return Ā.lambda$onKeybindPress$0(eventKeybindPress, (Object2ObjectMap.Entry)object);
    }
}

