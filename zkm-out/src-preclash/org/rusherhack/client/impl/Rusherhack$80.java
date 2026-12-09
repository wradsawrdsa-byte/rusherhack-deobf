/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.IdentifierException
 */
package org.rusherhack.client.impl;

import java.security.Key;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.stream.Stream;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.IdentifierException;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.member_015D005F0030;
import org.rusherhack.client.impl.member_0223005F0030;
import org.rusherhack.client.impl.member_04F5005F0030;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.OptionSetting;
import org.rusherhack.core.setting.StringSetting;

public final class Rusherhack$80
extends member_015D005F0030 {
    public final /* synthetic */ member_04F5005F0030 Module_5F6448;
    private String[] member_047F;
    private static final long c = 47960716215433L;
    private static final long g;

    private static /* synthetic */ boolean lambda$getOptions$0(String string, String string2) {
        String string3 = string;
        string = string2;
        string2 = string3;
        String string4 = string;
        String string5 = String.toLowerCase();
        String string6 = string2;
        return String.contains(String.toLowerCase());
    }

    /*
     * Exception decompiling
     */
    private String Rusherhack$88() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40 : ASTORE - null : trying to set 4 previously set to 3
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
    public boolean mouseClicked(double var1, double var3, int var5) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl40 : ILOAD - null : trying to set 7 previously set to 5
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
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Rusherhack$80(member_04F5005F0030 member_04F5005F00300032, PanelBase panelBase, member_015D005F0030 member_015D005F00300032) {
        Rusherhack$80 local_01650032 = local_015D005F00300033;
        member_015D005F0030 local_015D005F00300033 = member_015D005F00300032;
        member_015D005F00300032 = local_01650032;
        ((Rusherhack$80)member_015D005F00300032).Module_5F6448 = member_04F5005F00300032;
        member_015D005F00300032(panelBase, local_015D005F00300033);
        String[] stringArray = new String[3 ^ 3];
        ((Rusherhack$80)member_015D005F00300032).member_047F = stringArray;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void render(RenderContext var1, double var2, double var4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl68 : ILOAD - null : trying to set 24 previously set to 12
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
    public double getHeight(boolean bl) {
        Rusherhack$80 local_01650032;
        boolean bl2 = bl;
        Rusherhack$80 local_01650033 = local_01650032 = this;
        Rusherhack$80 local_01650034 = local_01650033;
        Rusherhack$80 local_01650035 = local_01650033;
        PanelBase<?> panelBase = PanelItemBase.getPanel();
        double d2 = IFontRenderer.getFontHeight() + 1.0;
        return (double)((Rusherhack$80)((Object)PanelBase.getFontRenderer())).member_047F.length * d2 + 3.0;
    }

    public String[] RusherhackImpl25(String string) {
        boolean bl = member_0223005F0030.member_0130();
        Rusherhack$80 local_01650032 = object2;
        Object object2 = member_04F5005F0030.member_0509(local_01650032.Module_5F6448);
        if (object2 instanceof EnumSetting) {
            EnumSetting enumSetting = (EnumSetting)object2;
            return EnumSetting.getOptions(5 >> 2);
        }
        object2 = member_04F5005F0030.method_0511(local_01650032.Module_5F6448);
        if (object2 instanceof StringSetting) {
            StringSetting stringSetting = (StringSetting)object2;
            LinkedHashSet<String> linkedHashSet = StringSetting.getOptions();
            Stream stream = LinkedHashSet.stream();
            String string2 = string;
            Stream<Object> stream2 = Stream.filter(object -> Rusherhack$80.lambda$getOptions$0(string2, (String)object));
            return (String[])Stream.toArray(String[]::new);
        }
        object2 = member_04F5005F0030.member_04C0(local_01650032.Module_5F6448);
        if (object2 instanceof OptionSetting) {
            OptionSetting optionSetting = (OptionSetting)object2;
            ArrayList arrayList = OptionSetting.getOptions();
            Stream stream = ArrayList.stream();
            Stream<Object> stream3 = Stream.filter(object -> object instanceof INamed);
            Stream<Object> stream4 = Stream.filter(var0 -> {
                /*
                 * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                 * 
                 * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl26 : ICONST_1 - null : trying to set 0 previously set to 1
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
                 *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                 *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                 *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                 *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
                 *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
                 *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                 *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                 *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                 *     at org.benf.cfr.reader.Main.main(Main.java:54)
                 */
                throw new IllegalStateException("Decompilation failed");
            });
            Stream<String> stream5 = Stream.map(object -> {
                INamed iNamed = (INamed)object;
                return INamed.getDisplayName();
            });
            String string3 = string;
            Stream<Object> stream6 = Stream.filter(object -> Rusherhack$80.lambda$getOptions$5(string3, (String)object));
            return (String[])Stream.toArray(String[]::new);
        }
        return null;
    }

    private static /* synthetic */ boolean lambda$getOptions$5(String string, String string2) {
        String string3 = string;
        string = string2;
        string2 = string3;
        String string4 = string;
        String string5 = String.toLowerCase();
        String string6 = string2;
        return String.contains(String.toLowerCase());
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = c ^ 0x5AA02D111E26L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 3127865477570609340L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                g = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static IdentifierException keyCodec(IdentifierException AbstractDragonPhaseInstance) {
        return AbstractDragonPhaseInstance;
    }
}

