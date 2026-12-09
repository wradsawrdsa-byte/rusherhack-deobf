/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.buffers.GpuBuffer
 *  com.mojang.blaze3d.buffers.GpuBufferSlice
 *  com.mojang.blaze3d.buffers.Std140SizeCalculator
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.pipeline.RenderPipeline$Builder
 *  com.mojang.blaze3d.pipeline.RenderPipeline$Snippet
 *  com.mojang.blaze3d.platform.DepthTestFunction
 *  com.mojang.blaze3d.vertex.VertexFormat
 *  com.mojang.blaze3d.vertex.VertexFormat$class_5595
 *  com.mojang.blaze3d.vertex.VertexFormat$class_5596
 *  net.minecraft.class_1011
 *  net.minecraft.class_1041
 *  net.minecraft.class_10789
 *  net.minecraft.class_10799
 *  net.minecraft.class_11278
 *  net.minecraft.class_11280
 *  net.minecraft.class_11280$class_11281
 *  net.minecraft.class_11681
 *  net.minecraft.class_11682
 *  net.minecraft.class_11683
 *  net.minecraft.class_11687
 *  net.minecraft.class_11691
 *  net.minecraft.class_11788
 *  net.minecraft.class_11793
 *  net.minecraft.class_12246
 *  net.minecraft.class_12247
 *  net.minecraft.class_12247$class_12248
 *  net.minecraft.class_12247$class_4750
 *  net.minecraft.class_156
 *  net.minecraft.class_1921
 *  net.minecraft.class_290
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_4597$class_4598
 *  net.minecraft.class_4599
 *  net.minecraft.class_4618
 *  net.minecraft.class_6367
 *  org.rusherhack.client.api.Globals
 *  org.rusherhack.client.api.events.client.screen.EventResizeDisplay
 *  org.rusherhack.client.impl.render.PipelineManager
 *  org.rusherhack.client.impl.render.ĩ
 *  org.rusherhack.client.impl.render.ȡ
 *  org.rusherhack.client.impl.render.Ѫ
 *  org.rusherhack.client.impl.render.Ӑ
 *  org.rusherhack.client.џ
 *  org.rusherhack.core.command.processing.CommandProcessingSink
 *  org.rusherhack.core.event.EventBus
 *  org.rusherhack.core.event.subscribe.Subscribe
 *  org.rusherhack.core.logging.ILog
 *  org.rusherhack.core.logging.Logger
 *  org.rusherhack.core.setting.Setting
 *  org.rusherhack.core.utils.Pair
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;
import net.minecraft.class_1011;
import net.minecraft.class_1041;
import net.minecraft.class_10789;
import net.minecraft.class_10799;
import net.minecraft.class_11278;
import net.minecraft.class_11280;
import net.minecraft.class_11681;
import net.minecraft.class_11682;
import net.minecraft.class_11683;
import net.minecraft.class_11687;
import net.minecraft.class_11691;
import net.minecraft.class_11788;
import net.minecraft.class_11793;
import net.minecraft.class_12246;
import net.minecraft.class_12247;
import net.minecraft.class_156;
import net.minecraft.class_1921;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4597;
import net.minecraft.class_4599;
import net.minecraft.class_4618;
import net.minecraft.class_6367;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.events.client.screen.EventResizeDisplay;
import org.rusherhack.client.impl.render.PipelineManager;
import org.rusherhack.client.impl.render.ĩ;
import org.rusherhack.client.impl.render.ȡ;
import org.rusherhack.client.impl.render.Ѫ;
import org.rusherhack.client.impl.render.Ӑ;
import org.rusherhack.client.џ;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.EventBus;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.core.logging.Logger;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;

public final class Į
implements Globals {
    private GpuBuffer н;
    private final class_11691 ь;
    public static final RenderPipeline ң;
    private Ѫ Ӂ;
    private static final class_6367 Ӳ;
    public static final RenderPipeline Y;
    private final class_11683 Ğ;
    private final class_11278 Ħ;
    private final Ӑ ə;
    private static final BiFunction<class_2960, Boolean, class_1921> Ь;
    private final class_11793 ʀ;
    private final class_11682 Ʀ;
    public static final RenderPipeline Ų;
    private static final class_6367 Ҟ;
    private static final class_12246 Ԋ;
    private final class_11681 Ҧ;
    private boolean U;
    public static final BiFunction<class_2960, Boolean, class_1921> ɑ;
    private VertexFormat.class_5595 ê;
    private final Ӑ ʧ;
    private boolean Ȝ;
    private GpuBuffer Ý;
    private static final class_12246 Ū;
    private final class_11687 Ք;
    private static final class_6367 Ȕ;
    public static final RenderPipeline Ǹ;
    private GpuBufferSlice Ɵ;
    private final class_11280<ȡ> ȭ;
    private boolean ʕ;
    private static final Map d;

    private static /* synthetic */ void lambda$draw$6(class_1011 class_10112) {
        class_1011 class_10113 = class_10112;
        try {
            class_1011 class_10114 = class_10113;
            class_1011.method_4325((File)new File(CommandProcessingSink.$((String)"&= ,\\:;,:&g'")));
            return;
        }
        catch (IOException iOException) {
            Logger logger = џ.Ԥ;
            Object[] objectArray = new Object[3 >> 1];
            objectArray[3 & 4] = iOException;
            Object[] objectArray2 = objectArray;
            ILog.error((String)Pair.$((String)"H!E-Mh]'\t;H>LhZ+[-L&Z F<\b"), (Object[])objectArray2);
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public Ѫ Ķ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl36 : INVOKESPECIAL - null : trying to set 4 previously set to 5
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

    private static /* synthetic */ String lambda$draw$5() {
        return CommandProcessingSink.$((String)":,*i><%'i\"!-;Q:iC");
    }

    public GpuBufferSlice ռ(boolean bl, float f, int n, boolean bl2, int n2, boolean bl3, boolean bl4, float f2, float f3) {
        GpuBufferSlice gpuBufferSlice;
        ȡ ȡ2;
        boolean bl5;
        Į į;
        boolean bl6 = bl;
        Į į2 = į = this;
        Į į3 = į2;
        į2.ʕ = bl5 = bl6;
        class_11280<ȡ> class_112802 = į2.ȭ;
        ȡ ȡ3 = ȡ2;
        ȡ ȡ4 = ȡ2;
        class_310 class_3102 = Globals.mc;
        Globals.mc((float)class_310.method_22683(), (float)class_1041.method_4506(), bl6, f, n, bl2, n2, bl3, bl4, f2, f3);
        ((Į)class_310.method_22683()).Ɵ = gpuBufferSlice = class_11280.method_71102((class_11280.class_11281)((class_11280.class_11281)((float)class_1041.method_4489())));
        return gpuBufferSlice;
    }

    public void դ(int n) {
        Į į;
        int n2 = n;
        Į į2 = į = this;
        Į į3 = į2;
        Į į4 = į2;
        Ѫ ѫ = Į.Ķ();
        Ѫ.Ӕ((int)n2);
        class_4618 class_46182 = Į.ț();
        class_4618.method_23286((int)n2);
    }

    /*
     * Exception decompiling
     */
    public void Ѳ() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: non catch before exception catch block
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2354)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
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

    static {
        class_6367 class_63672;
        class_6367 class_63673;
        class_6367 class_63674;
        d = new HashMap(13);
        RenderPipeline.Snippet[] snippetArray = new RenderPipeline.Snippet[4 ^ 5];
        snippetArray[3 >> 2] = class_10799.field_60125;
        RenderPipeline.Builder builder = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray);
        String string = CommandProcessingSink.$((String)";',=\b9f(:!&.");
        RenderPipeline.Builder builder2 = RenderPipeline.Builder.withVertexShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string));
        VertexFormat.class_5596 class_55962 = VertexFormat.class_5596.field_27382;
        RenderPipeline.Builder builder3 = RenderPipeline.Builder.withVertexFormat((VertexFormat)class_290.field_1592, (VertexFormat.class_5596)class_55962);
        String string2 = Pair.$((String)":L&M-[<P8LgF=]$@&L");
        RenderPipeline.Builder builder4 = RenderPipeline.Builder.withFragmentShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string2));
        RenderPipeline.Builder builder5 = RenderPipeline.Builder.withSampler((String)CommandProcessingSink.$((String)"$."));
        class_10789 class_107892 = class_10789.field_60031;
        RenderPipeline.Builder builder6 = RenderPipeline.Builder.withUniform((String)Pair.$((String)"f=]$@&LG!O'[%Z"), (class_10789)class_107892);
        RenderPipeline.Builder builder7 = RenderPipeline.Builder.withCull((2 & 5) != 0);
        RenderPipeline.Builder builder8 = RenderPipeline.Builder.withDepthWrite((2 & 5) != 0);
        RenderPipeline.Builder builder9 = RenderPipeline.Builder.withDepthTestFunction((DepthTestFunction)DepthTestFunction.NO_DEPTH_TEST);
        RenderPipeline.Builder builder10 = RenderPipeline.Builder.withShaderDefine((String)CommandProcessingSink.$((String)"$= ?\f.4% 2\b="));
        String string3 = Pair.$((String)"8@8L$@&L;'\\<E!G-v>L:]!J)E");
        RenderPipeline.Builder builder11 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string3));
        ң = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray2 = new RenderPipeline.Snippet[4 ^ 5];
        snippetArray2[3 >> 2] = class_10799.field_60125;
        RenderPipeline.Builder builder12 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray2);
        String string4 = CommandProcessingSink.$((String)";',=\b9f(:!&.");
        RenderPipeline.Builder builder13 = RenderPipeline.Builder.withVertexShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string4));
        VertexFormat.class_5596 class_55963 = VertexFormat.class_5596.field_27382;
        RenderPipeline.Builder builder14 = RenderPipeline.Builder.withVertexFormat((VertexFormat)class_290.field_1592, (VertexFormat.class_5596)class_55963);
        String string5 = Pair.$((String)":L&M-[<P8LgF=]$@&L");
        RenderPipeline.Builder builder15 = RenderPipeline.Builder.withFragmentShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string5));
        RenderPipeline.Builder builder16 = RenderPipeline.Builder.withSampler((String)CommandProcessingSink.$((String)"$."));
        RenderPipeline.Builder builder17 = RenderPipeline.Builder.withSampler((String)Pair.$((String)"O!E$`%H/L"));
        class_10789 class_107893 = class_10789.field_60031;
        RenderPipeline.Builder builder18 = RenderPipeline.Builder.withUniform((String)CommandProcessingSink.$((String)"><%' &$"), (class_10789)class_107893);
        RenderPipeline.Builder builder19 = RenderPipeline.Builder.withCull((3 ^ 3) != 0);
        RenderPipeline.Builder builder20 = RenderPipeline.Builder.withDepthWrite((3 ^ 3) != 0);
        RenderPipeline.Builder builder21 = RenderPipeline.Builder.withDepthTestFunction((DepthTestFunction)DepthTestFunction.NO_DEPTH_TEST);
        String string6 = Pair.$((String)"Y!Y-E!G-ZgF=]$@&L");
        RenderPipeline.Builder builder22 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string6));
        Ǹ = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray3 = new RenderPipeline.Snippet[2 ^ 3];
        snippetArray3[3 >> 2] = class_10799.field_60125;
        RenderPipeline.Builder builder23 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray3);
        RenderPipeline.Builder builder24 = RenderPipeline.Builder.withVertexShader((String)CommandProcessingSink.$((String)"&,^;',=\b9<%'"));
        RenderPipeline.Builder builder25 = RenderPipeline.Builder.withFragmentShader((String)Pair.$((String)"J'[-:L&M-[<P8LF=]$@&L"));
        RenderPipeline.Builder builder26 = RenderPipeline.Builder.withSampler((String)CommandProcessingSink.$((String)"$%;A"));
        RenderPipeline.Builder builder27 = RenderPipeline.Builder.withDepthWrite((3 & 5) != 0);
        RenderPipeline.Builder builder28 = RenderPipeline.Builder.withDepthTestFunction((DepthTestFunction)DepthTestFunction.LEQUAL_DEPTH_TEST);
        VertexFormat.class_5596 class_55964 = VertexFormat.class_5596.field_27382;
        RenderPipeline.Builder builder29 = RenderPipeline.Builder.withVertexFormat((VertexFormat)class_290.field_1575, (VertexFormat.class_5596)class_55964);
        String string7 = Pair.$((String)"8@8L$@&L;'\\<E!G-v,L8] v+\\$E");
        RenderPipeline.Builder builder30 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string7));
        Ų = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray4 = new RenderPipeline.Snippet[3 & 5];
        snippetArray4[2 & 5] = class_10799.field_60125;
        RenderPipeline.Builder builder31 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray4);
        RenderPipeline.Builder builder32 = RenderPipeline.Builder.withVertexShader((String)CommandProcessingSink.$((String)"&,^;',=\b9<%'"));
        RenderPipeline.Builder builder33 = RenderPipeline.Builder.withFragmentShader((String)Pair.$((String)"J'[-:L&M-[<P8LF=]$@&L"));
        RenderPipeline.Builder builder34 = RenderPipeline.Builder.withSampler((String)CommandProcessingSink.$((String)"$%;A"));
        RenderPipeline.Builder builder35 = RenderPipeline.Builder.withDepthWrite((boolean)(5 >> 2));
        RenderPipeline.Builder builder36 = RenderPipeline.Builder.withDepthTestFunction((DepthTestFunction)DepthTestFunction.LEQUAL_DEPTH_TEST);
        VertexFormat.class_5596 class_55965 = VertexFormat.class_5596.field_27382;
        RenderPipeline.Builder builder37 = RenderPipeline.Builder.withVertexFormat((VertexFormat)class_290.field_1575, (VertexFormat.class_5596)class_55965);
        RenderPipeline.Builder builder38 = RenderPipeline.Builder.withCull((boolean)(3 >> 2));
        String string8 = Pair.$((String)"Y!Y-E!G-ZgF=]$@&LM-Y<AG'v+\\$E");
        RenderPipeline.Builder builder39 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string8));
        Y = RenderPipeline.Builder.build();
        class_6367 class_63675 = class_63674;
        class_6367 class_63676 = class_63674;
        String string9 = CommandProcessingSink.$((String)"<!;(\".&= ,.=;,");
        class_310 class_3102 = Globals.mc;
        class_1041.method_4489()((String)Globals.mc, (int)class_310.method_22683(), class_1041.method_4506(), 3 >> 1);
        Ҟ = class_310.method_22683();
        class_6367 class_63677 = class_63673;
        class_6367 class_63678 = class_63673;
        String string10 = Pair.$((String)":\\;A-[ H+BF=]$@&L])[/L<");
        class_310 class_3103 = Globals.mc;
        class_1041.method_4489()((String)Globals.mc, (int)class_310.method_22683(), class_1041.method_4506(), (2 ^ 3) != 0);
        Ȕ = class_310.method_22683();
        class_6367 class_63679 = class_63672;
        class_6367 class_636710 = class_63672;
        String string11 = CommandProcessingSink.$((String)"<!;(\".&= ,.?:+,.=;,");
        class_310 class_3104 = Globals.mc;
        class_1041.method_4489()((String)Globals.mc, (int)class_310.method_22683(), class_1041.method_4506(), (3 & 5) != 0);
        Ӳ = class_310.method_22683();
        Ū = new class_12246(Pair.$((String)"[=Z L:A)J#v'\\<E!G-v<H:N-]"), () -> Ҟ);
        Ԋ = new class_12246(CommandProcessingSink.$((String)"<!;(\".&= ,.?:+,.=;,"), () -> Ӳ);
        ɑ = class_156.method_34865((object, bl) -> {
            class_2960 class_29602 = object;
            object = bl;
            bl = class_29602;
            String string = Pair.$((String)":\\;A-[ H+BF=]$@&L");
            RenderPipeline renderPipeline = class_10799.field_56843;
            RenderPipeline renderPipeline2 = class_10799.field_56842;
            class_12246 class_122462 = Ū;
            boolean bl2 = Boolean.booleanValue();
            Object object2 = object;
            return Į.Ų((String)((Object)bl), object2, bl2, class_122462, renderPipeline2, renderPipeline);
        });
        Ь = class_156.method_34865((object, bl) -> {
            class_2960 class_29602 = object;
            object = bl;
            bl = class_29602;
            String string = CommandProcessingSink.$((String)";:,!*<%'  %");
            RenderPipeline renderPipeline = Y;
            RenderPipeline renderPipeline2 = Ų;
            class_12246 class_122462 = Ԋ;
            boolean bl2 = Boolean.booleanValue();
            Object object2 = object;
            return Į.Ų((String)((Object)bl), object2, bl2, class_122462, renderPipeline2, renderPipeline);
        });
        List list = PipelineManager.ӧ;
        boolean bl2 = List.add(ң);
        List list2 = PipelineManager.ӧ;
        boolean bl3 = List.add(Ǹ);
        List.add(Ų);
        List.add(Y);
    }

    private static /* synthetic */ String lambda$draw$4() {
        return Pair.$((String)"\\;A-[ H+Bhf=]$@&Lhz H,L:\tH;Zh");
    }

    private void ƺ(class_11788 class_117882, Ӑ object) {
        Į į = į2;
        Į į2 = object;
        Object object2 = object = į;
        Object object3 = object2;
        Object object4 = object2;
        class_11683 class_116832 = ((Į)object2).Ğ;
        class_11788 class_117883 = class_117882;
        class_310 class_3102 = Globals.mc;
        class_4599 class_45992 = class_310.method_22940();
        class_4597.class_4598 class_45982 = class_4599.method_23000();
        class_4597.class_4598 class_45983 = class_4599.method_23001();
        class_4599 class_45993 = class_310.method_22940();
        class_310 class_3103 = Globals.mc;
        class_11683.method_73001((class_11788)((class_11788)į2), (class_4597.class_4598)((class_4597.class_4598)class_3103), (class_4618)((class_4618)class_45993), (class_4597.class_4598)class_45983);
        class_11793 class_117932 = ((Į)class_45982).ʀ;
        class_11788 class_117884 = class_117882;
        class_310 class_3104 = Globals.mc;
        class_4599 class_45994 = class_310.method_22940();
        class_4597.class_4598 class_45984 = class_4599.method_23000();
        class_4597.class_4598 class_45985 = class_4599.method_23001();
        class_4599 class_45995 = class_310.method_22940();
        class_310 class_3105 = Globals.mc;
        class_11793.method_73543((class_11788)((class_11788)į2), (class_4597.class_4598)((class_4597.class_4598)class_3105), (class_4618)((class_4618)class_45995), (class_4597.class_4598)class_45985);
        class_11687 class_116872 = ((Į)class_45984).Ք;
        class_11788 class_117885 = class_117882;
        class_310 class_3106 = Globals.mc;
        Į į3 = į2;
        class_4597.class_4598 class_45986 = class_4599.method_23000();
        class_11687.method_73010((class_11788)((class_11788)class_310.method_22940()), (class_4597.class_4598)class_45986, (class_4618)((class_4618)į3));
    }

    public class_4618 ț() {
        return this.ə;
    }

    @Subscribe
    private static void ϑ(EventResizeDisplay eventResizeDisplay) {
        EventResizeDisplay eventResizeDisplay2 = eventResizeDisplay;
        class_310 class_3102 = Globals.mc;
        eventResizeDisplay = class_310.method_22683();
        class_6367 class_63672 = Ҟ;
        EventResizeDisplay eventResizeDisplay3 = eventResizeDisplay;
        int n = class_1041.method_4489();
        class_6367.method_1234((int)eventResizeDisplay, (int)class_1041.method_4506());
        class_6367 class_63673 = Ȕ;
        EventResizeDisplay eventResizeDisplay4 = eventResizeDisplay;
        int n2 = class_1041.method_4489();
        class_6367.method_1234((int)eventResizeDisplay, (int)class_1041.method_4506());
        class_6367 class_63674 = Ӳ;
        EventResizeDisplay eventResizeDisplay5 = eventResizeDisplay;
        int n3 = class_1041.method_4489();
        class_6367.method_1234((int)eventResizeDisplay, (int)class_1041.method_4506());
    }

    @Subscribe
    private void ã(EventResizeDisplay object) {
        Į į = į2;
        Į į2 = object;
        object = į;
        int n = 2 ^ 3;
        ((Į)object).U = n;
    }

    public Į(boolean bl) {
        block0: {
            class_11280 class_112802;
            GpuBufferSlice gpuBufferSlice;
            boolean bl2 = bl;
            Į į = this;
            String string = ĩ.Ԑ();
            Į į4 = į;
            į4 = į4;
            į4 = į2;
            boolean bl3 = bl2;
            Į į5 = į2;
            int n2 = 3 ^ 3;
            n2 = n2;
            Į į7 = į;
            į7 = į7;
            int n3 = n;
            Į į8 = į6;
            int n4 = 3 & 5;
            Į į10 = į;
            į10 = į10;
            Object v15 = null;
            Į į12 = į9;
            į12 = į;
            į.Ğ = new class_11683();
            Į į13 = į;
            į12.ʀ = new class_11793();
            Į į14 = į;
            į.ь = new class_11691();
            Į į15 = į;
            į.Ք = new class_11687();
            Į į16 = į;
            į.Ʀ = new class_11682();
            Į į17 = į;
            į.Ҧ = new class_11681();
            Į į18 = į;
            į.ə = new Ӑ();
            Į į19 = į;
            į.ʧ = new Ӑ(Ь);
            Į į20 = į;
            String string2 = Pair.$((String)"\\;A-[ H+Bhf=]$@&Lh|\nf");
            Std140SizeCalculator std140SizeCalculator9 = new Std140SizeCalculator();
            std140SizeCalculator9 = Std140SizeCalculator.putVec2();
            std140SizeCalculator9 = Std140SizeCalculator.putInt();
            std140SizeCalculator9 = Std140SizeCalculator.putFloat();
            std140SizeCalculator9 = Std140SizeCalculator.putInt();
            std140SizeCalculator9 = Std140SizeCalculator.putInt();
            std140SizeCalculator9 = Std140SizeCalculator.putInt();
            std140SizeCalculator9 = Std140SizeCalculator.putInt();
            std140SizeCalculator9 = Std140SizeCalculator.putInt();
            super((String)Std140SizeCalculator.putFloat(), Std140SizeCalculator.get(), 3 >> 1);
            std140SizeCalculator8.ȭ = std140SizeCalculator9;
            boolean bl4 = 3 ^ 3;
            ((Į)((Į)std140SizeCalculator7).ȭ).Ɵ = gpuBufferSlice = class_11280.method_71102((class_11280.class_11281)((class_11280.class_11281)new ȡ(0.0f, 0.0f, 3 >> 2, 0.0f, bl4 ? 1 : 0, bl4, 5 >> 3, bl4, 5 >> 3, 0.0f, 0.0f)));
            Std140SizeCalculator std140SizeCalculator10 = std140SizeCalculator6;
            ((Į)std140SizeCalculator5).н = std140SizeCalculator10;
            Std140SizeCalculator std140SizeCalculator11 = std140SizeCalculator4;
            ((Į)std140SizeCalculator3).Ý = std140SizeCalculator11;
            Std140SizeCalculator std140SizeCalculator12 = std140SizeCalculator2;
            ((Į)std140SizeCalculator).ê = std140SizeCalculator12;
            String string3 = string2;
            ((Į)class_112802).U = string3;
            class_11280 class_112803 = class_112802;
            į.Ȝ = class_112803;
            Į į21 = į;
            į.ʕ = į21;
            Į į22 = į;
            null.Ħ = new class_11278(CommandProcessingSink.$((String)"<"), 1000.0f, 11000.0f, (4 ^ 5) != 0);
            EventBus.subscribe((Object)į);
            EventBus eventBus = џ.Վ;
            į.Ȝ = eventBus;
            Object var4_12 = null;
            if (Setting.ϓ()) break block0;
            ĩ.Ǳ((String)"UJywy");
        }
    }

    private static class_1921 Ų(String string, class_2960 class_29602, boolean bl, class_12246 class_122462, RenderPipeline renderPipeline, RenderPipeline object) {
        String string2 = string;
        string = object;
        Object object2 = object = string2;
        class_12247.class_12248 class_122482 = class_12247.method_75927((RenderPipeline)(bl ? renderPipeline : string));
        class_2960 class_29603 = class_29602;
        class_12247.class_12248 class_122483 = class_12247.class_12248.method_75934((String)CommandProcessingSink.$((String)"$%;A"), (class_2960)class_29603);
        class_12247.class_12248 class_122484 = class_12247.class_12248.method_75931((class_12246)class_122462);
        class_12247 class_122472 = class_12247.class_12248.method_75938();
        return class_1921.method_75940((String)((String)class_12247.class_12248.method_75932((class_12247.class_4750)class_12247.class_4750.field_21854)), (class_12247)class_122472);
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
                continue;
            }
            if (i >= n2 - 2) continue;
            c = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c = (char)(c | (char)(n3 & 0x3F));
            cArray[n++] = c;
        }
        return new String(cArray, 0, n);
    }
}

