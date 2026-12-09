/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.BlendFunction
 *  com.mojang.blaze3d.pipeline.RenderPipeline
 *  com.mojang.blaze3d.pipeline.RenderPipeline$Builder
 *  com.mojang.blaze3d.pipeline.RenderPipeline$Snippet
 *  com.mojang.blaze3d.platform.DepthTestFunction
 *  com.mojang.blaze3d.shaders.ShaderType
 *  com.mojang.blaze3d.vertex.VertexFormat
 *  com.mojang.blaze3d.vertex.VertexFormat$Builder
 *  com.mojang.blaze3d.vertex.VertexFormat$class_5596
 *  com.mojang.blaze3d.vertex.VertexFormatElement
 *  net.minecraft.class_10151
 *  net.minecraft.class_10789
 *  net.minecraft.class_10799
 *  net.minecraft.class_12289
 *  net.minecraft.class_151
 *  net.minecraft.class_290
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_3298
 *  net.minecraft.class_3300
 *  net.minecraft.class_5913
 *  net.minecraft.class_7367
 */
package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import java.io.InputStream;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_10151;
import net.minecraft.class_10789;
import net.minecraft.class_10799;
import net.minecraft.class_12289;
import net.minecraft.class_151;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import net.minecraft.class_5913;
import net.minecraft.class_7367;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.client.impl.render.Ο;
import org.rusherhack.client.τ;
import org.rusherhack.mixin.duck.ExtBufferBuilder;
import org.rusherhack.mixin.duck.ExtRenderPipeline;

public final class PipelineManager
implements class_12289,
Globals {
    private final HashMap<Ο, String> Ⱥ;
    public static final RenderPipeline ʉ;
    public static final RenderPipeline C;
    public static final RenderPipeline ů;
    public static final RenderPipeline ɝ;
    public static final PipelineManager INSTANCE;
    private static final RenderPipeline.Snippet υ;
    private static final RenderPipeline.Snippet ΰ;
    public static final RenderPipeline ƥ;
    public static final RenderPipeline մ;
    public static final RenderPipeline Ì;
    public static final RenderPipeline ɱ;
    public static final RenderPipeline Ա;
    public static final VertexFormat Ֆ;
    public static final RenderPipeline ê;
    public static final RenderPipeline Ǫ;
    public static final List<RenderPipeline> ӧ;
    public static final RenderPipeline В;
    public static final RenderPipeline Э;
    public static final RenderPipeline Ĺ;
    public static final RenderPipeline ν;
    private static final VertexFormat.Builder Ɔ;
    public static final RenderPipeline ӯ;

    private static RenderPipeline Ɨ(RenderPipeline renderPipeline) {
        ExtRenderPipeline extRenderPipeline = (ExtRenderPipeline)renderPipeline;
        ExtRenderPipeline.rusherhack$setLineSmooth((3 & 5) != 0);
        return renderPipeline;
    }

    private void Ժ() {
        PipelineManager pipelineManager = this;
        PipelineManager pipelineManager2 = pipelineManager;
        String string = "oPsQxGiLmP2Wq@o";
        PipelineManager pipelineManager3 = pipelineManager;
        String string2 = "N+R*Y<H7L+,P;N";
        PipelineManager pipelineManager4 = this;
        PipelineManager pipelineManager5 = pipelineManager4;
        String string3 = "Gx[yPoAdExr@iYt[x";
        PipelineManager pipelineManager6 = pipelineManager4;
        String string4 = "<Y X+N:E>Ya[<]>T'_N!I X+X";
        PipelineManager pipelineManager7 = this;
        PipelineManager pipelineManager8 = pipelineManager7;
        String string5 = "Gx[yPoAdExzG|Eu\\~joZh[yPy";
        PipelineManager pipelineManager9 = pipelineManager7;
        String string6 = "N+R*Y<H7L+<S;R*Y*c<Y-H";
        PipelineManager pipelineManager10 = this;
        PipelineManager pipelineManager11 = pipelineManager10;
        String string7 = "oPsQxGiLmP2Gr@sQxQBGxVi";
        PipelineManager pipelineManager12 = pipelineManager10;
        String string8 = "N+R*Y<H7L+:N'] [\"Y";
        PipelineManager pipelineManager13 = this;
        PipelineManager pipelineManager14 = this;
        PipelineManager pipelineManager15 = this;
        PipelineManager pipelineManager16 = this;
        ShaderType shaderType = ShaderType.VERTEX;
        PipelineManager.Ѧ(Scrollbar.$("<Y X+N:E>YaL/O=H&N!I)T"), shaderType);
        ShaderType shaderType2 = ShaderType.VERTEX;
        PipelineManager.Ѧ(τ.ˤ((String)((Object)pipelineManager16)), shaderType2);
        ShaderType shaderType3 = ShaderType.VERTEX;
        PipelineManager.Ѧ(Scrollbar.$("oPsQxGiLmP2ZhAq\\sPyjn]|Ex"), shaderType3);
        ShaderType shaderType4 = ShaderType.FRAGMENT;
        PipelineManager.Ѧ(τ.ˤ((String)((Object)pipelineManager16)), shaderType4);
        ShaderType shaderType5 = ShaderType.FRAGMENT;
        PipelineManager.Ѧ(Scrollbar.$("N+R*Y<H7L+\"U Y=c}X"), shaderType5);
        ShaderType shaderType6 = ShaderType.FRAGMENT;
        PipelineManager.Ѧ(τ.ˤ((String)((Object)pipelineManager15)), shaderType6);
        ShaderType shaderType7 = ShaderType.VERTEX;
        PipelineManager.Ѧ(Scrollbar.$("Gx[yPoAdExxYq\\mFx"), shaderType7);
        ShaderType shaderType8 = ShaderType.FRAGMENT;
        PipelineManager.Ѧ(τ.ˤ((String)((Object)pipelineManager15)), shaderType8);
        ShaderType shaderType9 = ShaderType.VERTEX;
        PipelineManager.Ѧ(Scrollbar.$("N+R*Y<H7L+<Y-H"), shaderType9);
        ShaderType shaderType10 = ShaderType.FRAGMENT;
        PipelineManager.Ѧ(τ.ˤ((String)((Object)pipelineManager14)), shaderType10);
        ShaderType shaderType11 = ShaderType.VERTEX;
        PipelineManager.Ѧ(Scrollbar.$("Gx[yPoAdExzG|QtPsABGxVi"), shaderType11);
        ShaderType shaderType12 = ShaderType.FRAGMENT;
        PipelineManager.Ѧ(τ.ˤ((String)((Object)pipelineManager14)), shaderType12);
        ShaderType shaderType13 = ShaderType.VERTEX;
        PipelineManager.Ѧ(Scrollbar.$("<Y X+N:E>Ya[<]*U+R:c<Y-H"), shaderType13);
        ShaderType shaderType14 = ShaderType.FRAGMENT;
        PipelineManager.Ѧ(τ.ˤ((String)((Object)pipelineManager13)), shaderType14);
        ShaderType shaderType15 = ShaderType.FRAGMENT;
        PipelineManager.Ѧ(Scrollbar.$("oPsQxGiLmP2Ao\\|[zYx"), shaderType15);
        ShaderType shaderType16 = ShaderType.VERTEX;
        PipelineManager.Ѧ(τ.ˤ((String)((Object)pipelineManager13)), shaderType16);
    }

    /*
     * Exception decompiling
     */
    public void compilePipelines() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl7 : INVOKESTATIC - null : trying to set 5 previously set to 2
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

    private void Ȉ(Ο ο) {
        PipelineManager pipelineManager = pipelineManager2;
        class_310 class_3102 = Globals.mc;
        class_3300 class_33002 = class_310.method_1478();
        Predicate<class_2960> predicate = var0 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl31 : ICONST_1 - null : trying to set 0 previously set to 2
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
        };
        class_2960 class_29602 = ο.Ӆ;
        PipelineManager pipelineManager2 = class_10151.method_62950((Map)class_3300.method_14488((String)Scrollbar.$("O&]*Y<O"), predicate), (class_2960)class_29602);
        PipelineManager pipelineManager3 = pipelineManager;
        PipelineManager pipelineManager4 = pipelineManager2;
        PipelineManager.ϯ(ο, (class_5913)pipelineManager4);
    }

    private static /* synthetic */ boolean lambda$getShaders$2(String object, Ο object2) {
        String string = object;
        object = object2;
        object2 = string;
        Object object3 = object;
        String string2 = Ο.getName();
        return String.startsWith((String)object2);
    }

    /*
     * Exception decompiling
     */
    public String get(class_2960 var1, ShaderType var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl20 : CHECKCAST - null : trying to set 8 previously set to 6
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

    static {
        ӧ = new ArrayList<RenderPipeline>();
        VertexFormat.Builder builder = VertexFormat.builder();
        VertexFormatElement vertexFormatElement = VertexFormatElement.POSITION;
        VertexFormat.Builder builder2 = VertexFormat.Builder.add((String)τ.ˤ("erFtAtZs"), (VertexFormatElement)vertexFormatElement);
        VertexFormatElement vertexFormatElement2 = VertexFormatElement.UV0;
        VertexFormat.Builder builder3 = VertexFormat.Builder.add((String)Scrollbar.$("i\f"), (VertexFormatElement)vertexFormatElement2);
        VertexFormatElement vertexFormatElement3 = ExtBufferBuilder.DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT;
        VertexFormat.Builder builder4 = VertexFormat.Builder.add((String)τ.ˤ("qtXx[n\\r[n"), (VertexFormatElement)vertexFormatElement3);
        VertexFormatElement vertexFormatElement4 = VertexFormatElement.LINE_WIDTH;
        VertexFormat.Builder builder5 = VertexFormat.Builder.add((String)Scrollbar.$("I:P'R+k'X:T"), (VertexFormatElement)vertexFormatElement4);
        VertexFormatElement vertexFormatElement5 = VertexFormatElement.COLOR;
        VertexFormat.Builder builder6 = VertexFormat.Builder.add((String)τ.ˤ("[\\qY^ZqZo"), (VertexFormatElement)vertexFormatElement5);
        VertexFormatElement vertexFormatElement6 = ExtBufferBuilder.OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT;
        Ɔ = VertexFormat.Builder.add((String)Scrollbar.$("I:P'R+!P!N"), (VertexFormatElement)vertexFormatElement6);
        RenderPipeline.Snippet[] snippetArray = new RenderPipeline.Snippet[2 ^ 3];
        snippetArray[3 ^ 3] = class_10799.field_60125;
        RenderPipeline.Builder builder7 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray);
        RenderPipeline.Builder builder8 = RenderPipeline.Builder.withBlend((BlendFunction)BlendFunction.TRANSLUCENT);
        RenderPipeline.Builder builder9 = RenderPipeline.Builder.withCull((boolean)(3 >> 2));
        String string = τ.ˤ("oPsQxGiLmP2ZhAq\\sPyjn]|Ex");
        RenderPipeline.Builder builder10 = RenderPipeline.Builder.withVertexShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string));
        ΰ = RenderPipeline.Builder.buildSnippet();
        RenderPipeline.Snippet[] snippetArray2 = new RenderPipeline.Snippet[4 ^ 5];
        snippetArray2[3 & 4] = ΰ;
        RenderPipeline.Builder builder11 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray2);
        VertexFormat.Builder builder12 = Ɔ;
        VertexFormat.class_5596 class_55962 = VertexFormat.class_5596.field_27382;
        RenderPipeline.Builder builder13 = RenderPipeline.Builder.withVertexFormat((VertexFormat)VertexFormat.Builder.build(), (VertexFormat.class_5596)class_55962);
        String string2 = Scrollbar.$("N+R*Y<H7L+<Y-H");
        RenderPipeline.Builder builder14 = RenderPipeline.Builder.withFragmentShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string2));
        String string3 = τ.ˤ("EtExYt[xF2GxVi");
        RenderPipeline.Builder builder15 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string3));
        Э = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray3 = new RenderPipeline.Snippet[5 >> 2];
        snippetArray3[3 ^ 3] = class_10799.field_60125;
        RenderPipeline.Builder builder16 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray3);
        RenderPipeline.Builder builder17 = RenderPipeline.Builder.withBlend((BlendFunction)BlendFunction.TRANSLUCENT);
        RenderPipeline.Builder builder18 = RenderPipeline.Builder.withCull((3 ^ 3) != 0);
        VertexFormat.Builder builder19 = VertexFormat.builder();
        VertexFormatElement vertexFormatElement7 = VertexFormatElement.POSITION;
        VertexFormat.Builder builder20 = VertexFormat.Builder.add((String)Scrollbar.$("S=U:U!R"), (VertexFormatElement)vertexFormatElement7);
        VertexFormatElement vertexFormatElement8 = ExtBufferBuilder.LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT;
        VertexFormat.Builder builder21 = VertexFormat.Builder.add((String)τ.ˤ("yrV|Y^ZrGy"), (VertexFormatElement)vertexFormatElement8);
        VertexFormatElement vertexFormatElement9 = ExtBufferBuilder.DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT;
        VertexFormat.Builder builder22 = VertexFormat.Builder.add((String)Scrollbar.$("\tN/X'Y HY-H!N"), (VertexFormatElement)vertexFormatElement9);
        VertexFormatElement vertexFormatElement10 = VertexFormatElement.COLOR;
        VertexFormat.Builder builder23 = VertexFormat.Builder.add((String)τ.ˤ("fiToA^ZqZo"), (VertexFormatElement)vertexFormatElement10);
        VertexFormatElement vertexFormatElement11 = ExtBufferBuilder.OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT;
        VertexFormat.Builder builder24 = VertexFormat.Builder.add((String)Scrollbar.$("R*!P!N"), (VertexFormatElement)vertexFormatElement11);
        VertexFormat.class_5596 class_55963 = VertexFormat.class_5596.field_27382;
        RenderPipeline.Builder builder25 = RenderPipeline.Builder.withVertexFormat((VertexFormat)VertexFormat.Builder.build(), (VertexFormat.class_5596)class_55963);
        String string4 = τ.ˤ("Gx[yPoAdExzG|QtPsABGxVi");
        RenderPipeline.Builder builder26 = RenderPipeline.Builder.withVertexShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string4));
        String string5 = Scrollbar.$("<Y X+N:E>Ya[<]*U+R:c<Y-H");
        RenderPipeline.Builder builder27 = RenderPipeline.Builder.withFragmentShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string5));
        String string6 = τ.ˤ("m\\mPq\\sPnzG|QtPsABGxVi");
        RenderPipeline.Builder builder28 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string6));
        ƥ = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray4 = new RenderPipeline.Snippet[3 & 5];
        snippetArray4[3 >> 2] = ΰ;
        RenderPipeline.Builder builder29 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray4);
        VertexFormat.Builder builder30 = Ɔ;
        VertexFormat.class_5596 class_55964 = VertexFormat.class_5596.field_27382;
        RenderPipeline.Builder builder31 = RenderPipeline.Builder.withVertexFormat((VertexFormat)VertexFormat.Builder.build(), (VertexFormat.class_5596)class_55964);
        String string7 = Scrollbar.$("<Y X+N:E>YaY\"P'L=Y");
        RenderPipeline.Builder builder32 = RenderPipeline.Builder.withFragmentShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string7));
        String string8 = τ.ˤ("m\\mPq\\sPnxYq\\mFx");
        RenderPipeline.Builder builder33 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string8));
        ʉ = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray5 = new RenderPipeline.Snippet[2 ^ 3];
        snippetArray5[3 ^ 3] = ΰ;
        RenderPipeline.Builder builder34 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray5);
        VertexFormat.Builder builder35 = VertexFormat.builder();
        VertexFormatElement vertexFormatElement12 = VertexFormatElement.POSITION;
        VertexFormat.Builder builder36 = VertexFormat.Builder.add((String)Scrollbar.$("S=U:U!R"), (VertexFormatElement)vertexFormatElement12);
        VertexFormatElement vertexFormatElement13 = VertexFormatElement.UV0;
        VertexFormat.Builder builder37 = VertexFormat.Builder.add((String)τ.ˤ("Hc-"), (VertexFormatElement)vertexFormatElement13);
        VertexFormatElement vertexFormatElement14 = ExtBufferBuilder.DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT;
        VertexFormat.Builder builder38 = VertexFormat.Builder.add((String)Scrollbar.$("\nU#Y O'S O"), (VertexFormatElement)vertexFormatElement14);
        VertexFormatElement vertexFormatElement15 = ExtBufferBuilder.RADIUS_VERTEX_ATTRIBUTE_ELEMENT;
        VertexFormat.Builder builder39 = VertexFormat.Builder.add((String)τ.ˤ("g|Qt@n"), (VertexFormatElement)vertexFormatElement15);
        VertexFormatElement vertexFormatElement16 = VertexFormatElement.LINE_WIDTH;
        VertexFormat.Builder builder40 = VertexFormat.Builder.add((String)Scrollbar.$("I:P'R+k'X:T"), (VertexFormatElement)vertexFormatElement16);
        VertexFormatElement vertexFormatElement17 = VertexFormatElement.COLOR;
        VertexFormat.Builder builder41 = VertexFormat.Builder.add((String)τ.ˤ("[\\qY^ZqZo"), (VertexFormatElement)vertexFormatElement17);
        VertexFormatElement vertexFormatElement18 = ExtBufferBuilder.OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT;
        VertexFormat.Builder builder42 = VertexFormat.Builder.add((String)Scrollbar.$("I:P'R+!P!N"), (VertexFormatElement)vertexFormatElement18);
        VertexFormat.class_5596 class_55965 = VertexFormat.class_5596.field_27382;
        RenderPipeline.Builder builder43 = RenderPipeline.Builder.withVertexFormat((VertexFormat)VertexFormat.Builder.build(), (VertexFormat.class_5596)class_55965);
        String string9 = τ.ˤ("oPsQxGiLmP2Gr@sQxQBGxVi");
        RenderPipeline.Builder builder44 = RenderPipeline.Builder.withFragmentShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string9));
        String string10 = Scrollbar.$("N+R*Y<H7L+<S;R*Y*c<Y-H");
        RenderPipeline.Builder builder45 = RenderPipeline.Builder.withVertexShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string10));
        String string11 = τ.ˤ("EtExYt[xF2Gr@sQxQBGxVi");
        RenderPipeline.Builder builder46 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string11));
        Ǫ = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray6 = new RenderPipeline.Snippet[4 ^ 5];
        snippetArray6[3 & 4] = class_10799.field_60125;
        RenderPipeline.Builder builder47 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray6);
        RenderPipeline.Builder builder48 = RenderPipeline.Builder.withBlend((BlendFunction)BlendFunction.TRANSLUCENT);
        RenderPipeline.Builder builder49 = RenderPipeline.Builder.withCull((3 & 4) != 0);
        VertexFormat.Builder builder50 = VertexFormat.builder();
        VertexFormatElement vertexFormatElement19 = VertexFormatElement.POSITION;
        VertexFormat.Builder builder51 = VertexFormat.Builder.add((String)Scrollbar.$("S=U:U!R"), (VertexFormatElement)vertexFormatElement19);
        VertexFormatElement vertexFormatElement20 = VertexFormatElement.UV0;
        VertexFormat.Builder builder52 = VertexFormat.Builder.add((String)τ.ˤ("Hc-"), (VertexFormatElement)vertexFormatElement20);
        VertexFormatElement vertexFormatElement21 = ExtBufferBuilder.LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT;
        VertexFormat.Builder builder53 = VertexFormat.Builder.add((String)Scrollbar.$("S-]\"!S<X"), (VertexFormatElement)vertexFormatElement21);
        VertexFormatElement vertexFormatElement22 = ExtBufferBuilder.DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT;
        VertexFormat.Builder builder54 = VertexFormat.Builder.add((String)τ.ˤ("qtXx[n\\r[n"), (VertexFormatElement)vertexFormatElement22);
        VertexFormatElement vertexFormatElement23 = ExtBufferBuilder.RADIUS_VERTEX_ATTRIBUTE_ELEMENT;
        VertexFormat.Builder builder55 = VertexFormat.Builder.add((String)Scrollbar.$("]*U;O"), (VertexFormatElement)vertexFormatElement23);
        VertexFormatElement vertexFormatElement24 = VertexFormatElement.COLOR;
        VertexFormat.Builder builder56 = VertexFormat.Builder.add((String)τ.ˤ("^ZqZo"), (VertexFormatElement)vertexFormatElement24);
        VertexFormat.class_5596 class_55966 = VertexFormat.class_5596.field_27382;
        RenderPipeline.Builder builder57 = RenderPipeline.Builder.withVertexFormat((VertexFormat)VertexFormat.Builder.build(), (VertexFormat.class_5596)class_55966);
        String string12 = Scrollbar.$("<Y X+N:E>Ya[<]>T'_N!I X+X");
        RenderPipeline.Builder builder58 = RenderPipeline.Builder.withVertexShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string12));
        String string13 = τ.ˤ("Gx[yPoAdExzG|Eu\\~joZh[yPy");
        RenderPipeline.Builder builder59 = RenderPipeline.Builder.withFragmentShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string13));
        String string14 = Scrollbar.$("L'L+P'R+Oa[<]>T'_N!I X+X");
        RenderPipeline.Builder builder60 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string14));
        Ա = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray7 = new RenderPipeline.Snippet[3 & 5];
        snippetArray7[5 >> 3] = ΰ;
        RenderPipeline.Builder builder61 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray7);
        VertexFormat.Builder builder62 = Ɔ;
        VertexFormat.class_5596 class_55967 = VertexFormat.class_5596.field_27379;
        RenderPipeline.Builder builder63 = RenderPipeline.Builder.withVertexFormat((VertexFormat)VertexFormat.Builder.build(), (VertexFormat.class_5596)class_55967);
        String string15 = τ.ˤ("oPsQxGiLmP2Ao\\|[zYx");
        RenderPipeline.Builder builder64 = RenderPipeline.Builder.withVertexShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string15));
        String string16 = Scrollbar.$("N+R*Y<H7L+:N'] [\"Y");
        RenderPipeline.Builder builder65 = RenderPipeline.Builder.withFragmentShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string16));
        String string17 = τ.ˤ("EtExYt[xF2Ao\\|[zYx");
        RenderPipeline.Builder builder66 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string17));
        Ĺ = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray8 = new RenderPipeline.Snippet[3 & 5];
        snippetArray8[3 ^ 3] = class_10799.field_56860;
        RenderPipeline.Builder builder67 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray8);
        RenderPipeline.Builder builder68 = RenderPipeline.Builder.withCull((boolean)(5 >> 3));
        VertexFormat.class_5596 class_55968 = VertexFormat.class_5596.field_27379;
        RenderPipeline.Builder builder69 = RenderPipeline.Builder.withVertexFormat((VertexFormat)class_290.field_1576, (VertexFormat.class_5596)class_55968);
        String string18 = Scrollbar.$("L'L+P'R+OaH<U/R)P+O");
        RenderPipeline.Builder builder70 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string18));
        Ì = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray9 = new RenderPipeline.Snippet[3 >> 1];
        snippetArray9[3 & 4] = class_10799.field_56860;
        RenderPipeline.Builder builder71 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray9);
        String string19 = τ.ˤ("EtExYt[xF2QxWhRBStYqPyjZe");
        RenderPipeline.Builder builder72 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string19));
        մ = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray10 = new RenderPipeline.Snippet[3 & 5];
        snippetArray10[3 >> 2] = class_10799.field_56860;
        RenderPipeline.Builder builder73 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray10);
        RenderPipeline.Builder builder74 = RenderPipeline.Builder.withDepthTestFunction((DepthTestFunction)DepthTestFunction.NO_DEPTH_TEST);
        String string20 = Scrollbar.$(">U>Y\"U Y=*Y,I)c(U\"P+X^!DR!c*Y>H&c:Y=H");
        RenderPipeline.Builder builder75 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string20));
        ɱ = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray11 = new RenderPipeline.Snippet[4 ^ 5];
        snippetArray11[3 & 4] = class_10799.field_56860;
        RenderPipeline.Builder builder76 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray11);
        String string21 = τ.ˤ("m\\mPq\\sPnyP@zjl@|Qn");
        RenderPipeline.Builder builder77 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string21));
        RenderPipeline.Builder builder78 = RenderPipeline.Builder.withCull((3 & 4) != 0);
        ν = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray12 = new RenderPipeline.Snippet[2 ^ 3];
        snippetArray12[3 ^ 3] = class_10799.field_56860;
        RenderPipeline.Builder builder79 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray12);
        String string22 = Scrollbar.$("L'L+P'R+OaX+^;[M;]*OR!c*Y>H&c:Y=H");
        RenderPipeline.Builder builder80 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string22));
        RenderPipeline.Builder builder81 = RenderPipeline.Builder.withCull((3 & 4) != 0);
        RenderPipeline.Builder builder82 = RenderPipeline.Builder.withDepthTestFunction((DepthTestFunction)DepthTestFunction.NO_DEPTH_TEST);
        ӯ = RenderPipeline.Builder.build();
        RenderPipeline.Snippet[] snippetArray13 = new RenderPipeline.Snippet[2 ^ 3];
        snippetArray13[3 ^ 3] = class_10799.field_60125;
        RenderPipeline.Builder builder83 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray13);
        RenderPipeline.Builder builder84 = RenderPipeline.Builder.withBlend((BlendFunction)BlendFunction.TRANSLUCENT);
        VertexFormat.class_5596 class_55969 = VertexFormat.class_5596.field_27377;
        RenderPipeline.Builder builder85 = RenderPipeline.Builder.withVertexFormat((VertexFormat)class_290.field_63455, (VertexFormat.class_5596)class_55969);
        RenderPipeline.Builder builder86 = RenderPipeline.Builder.withCull((boolean)(5 >> 3));
        RenderPipeline.Builder builder87 = RenderPipeline.Builder.withFragmentShader((String)τ.ˤ("~ZoP2ErFtAtZsj~ZqZo"));
        String string23 = Scrollbar.$("N+R*Y<H7L+\"U Y=c}X");
        RenderPipeline.Builder builder88 = RenderPipeline.Builder.withVertexShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string23));
        υ = RenderPipeline.Builder.buildSnippet();
        RenderPipeline.Snippet[] snippetArray14 = new RenderPipeline.Snippet[4 ^ 5];
        snippetArray14[3 & 4] = υ;
        RenderPipeline.Builder builder89 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray14);
        RenderPipeline.Builder builder90 = RenderPipeline.Builder.withShaderDefine((String)τ.ˤ("gXqHvXqByT{XjJ|YaUjNv\\yT{Z"));
        String string24 = Scrollbar.$(">U>Y\"U Y=\"U Y=c}X");
        RenderPipeline.Builder builder91 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string24));
        ɝ = PipelineManager.Ɨ(RenderPipeline.Builder.build());
        RenderPipeline.Snippet[] snippetArray15 = new RenderPipeline.Snippet[3 & 5];
        snippetArray15[2 & 5] = υ;
        RenderPipeline.Builder builder92 = RenderPipeline.builder((RenderPipeline.Snippet[])snippetArray15);
        RenderPipeline.Builder builder93 = RenderPipeline.Builder.withShaderDefine((String)τ.ˤ("gXqHvXqByT{XjJ|YaUjNv\\yT{Z"));
        String string25 = Scrollbar.$(">U>Y\"U Y=\"U Y=c}X");
        RenderPipeline.Builder builder94 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string25));
        RenderPipeline.Builder builder95 = RenderPipeline.Builder.withDepthTestFunction((DepthTestFunction)DepthTestFunction.NO_DEPTH_TEST);
        В = PipelineManager.Ɨ(RenderPipeline.Builder.build());
        VertexFormat.Builder builder96 = VertexFormat.builder();
        VertexFormatElement vertexFormatElement25 = VertexFormatElement.POSITION;
        VertexFormat.Builder builder97 = VertexFormat.Builder.add((String)τ.ˤ("erFtAtZs"), (VertexFormatElement)vertexFormatElement25);
        VertexFormatElement vertexFormatElement26 = VertexFormatElement.UV0;
        VertexFormat.Builder builder98 = VertexFormat.Builder.add((String)Scrollbar.$("i\f"), (VertexFormatElement)vertexFormatElement26);
        Ֆ = VertexFormat.Builder.build();
        RenderPipeline.Builder builder99 = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[5 >> 3]);
        RenderPipeline.Builder builder100 = RenderPipeline.Builder.withCull((boolean)(5 >> 3));
        RenderPipeline.Builder builder101 = RenderPipeline.Builder.withDepthTestFunction((DepthTestFunction)DepthTestFunction.NO_DEPTH_TEST);
        RenderPipeline.Builder builder102 = RenderPipeline.Builder.withDepthWrite((boolean)(5 >> 3));
        VertexFormat.class_5596 class_559610 = VertexFormat.class_5596.field_27379;
        RenderPipeline.Builder builder103 = RenderPipeline.Builder.withVertexFormat((VertexFormat)Ֆ, (VertexFormat.class_5596)class_559610);
        String string26 = τ.ˤ("oPsQxGiLmP2Wq@o");
        RenderPipeline.Builder builder104 = RenderPipeline.Builder.withVertexShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string26));
        String string27 = Scrollbar.$("N+R*Y<H7L+,P;N");
        RenderPipeline.Builder builder105 = RenderPipeline.Builder.withFragmentShader((class_2960)class_2960.method_60655((String)"rusherhack", (String)string27));
        RenderPipeline.Builder builder106 = RenderPipeline.Builder.withSampler((String)τ.ˤ("tX|Rx"));
        class_10789 class_107892 = class_10789.field_60031;
        RenderPipeline.Builder builder107 = RenderPipeline.Builder.withUniform((String)Scrollbar.$("\fP;NR'Z!N#O"), (class_10789)class_107892);
        String string28 = τ.ˤ("EtExYt[xF2Wq@o");
        RenderPipeline.Builder builder108 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string28));
        C = RenderPipeline.Builder.build();
        RenderPipeline.Builder builder109 = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[3 & 4]);
        class_10789 class_107893 = class_10789.field_60031;
        RenderPipeline.Builder builder110 = RenderPipeline.Builder.withUniform((String)Scrollbar.$("x7R/Q'_N/R=Z!N#O"), (class_10789)class_107893);
        class_10789 class_107894 = class_10789.field_60031;
        RenderPipeline.Builder builder111 = RenderPipeline.Builder.withUniform((String)τ.ˤ("eoZwP~AtZs"), (class_10789)class_107894);
        class_10789 class_107895 = class_10789.field_60031;
        RenderPipeline.Builder builder112 = RenderPipeline.Builder.withUniform((String)Scrollbar.$("z!["), (class_10789)class_107895);
        class_10789 class_107896 = class_10789.field_60031;
        RenderPipeline.Builder builder113 = RenderPipeline.Builder.withUniform((String)τ.ˤ("ytRuAt[z"), (class_10789)class_107896);
        RenderPipeline.Builder builder114 = RenderPipeline.Builder.withVertexShader((String)Scrollbar.$("_!N++R:U:E"));
        RenderPipeline.Builder builder115 = RenderPipeline.Builder.withFragmentShader((String)τ.ˤ("~ZoP2PsAtAd"));
        RenderPipeline.Builder builder116 = RenderPipeline.Builder.withSampler((String)Scrollbar.$("]#L\"Y<\f"));
        RenderPipeline.Builder builder117 = RenderPipeline.Builder.withSampler((String)τ.ˤ("f|XmYxG,"));
        RenderPipeline.Builder builder118 = RenderPipeline.Builder.withSampler((String)Scrollbar.$("]#L\"Y<"));
        VertexFormat.class_5596 class_559611 = VertexFormat.class_5596.field_27382;
        RenderPipeline.Builder builder119 = RenderPipeline.Builder.withVertexFormat((VertexFormat)class_290.field_1580, (VertexFormat.class_5596)class_559611);
        float f = 0.1f;
        RenderPipeline.Builder builder120 = RenderPipeline.Builder.withShaderDefine((String)τ.ˤ("tQeUtBvHaR`I"), (float)f);
        RenderPipeline.Builder builder121 = RenderPipeline.Builder.withShaderDefine((String)Scrollbar.$("lnzcu\ttu {"));
        RenderPipeline.Builder builder122 = RenderPipeline.Builder.withBlend((BlendFunction)BlendFunction.TRANSLUCENT);
        RenderPipeline.Builder builder123 = RenderPipeline.Builder.withCull((boolean)(3 >> 2));
        RenderPipeline.Builder builder124 = RenderPipeline.Builder.withDepthBias((float)-1.0f, (float)-1000000.0f);
        String string29 = τ.ˤ("EtExYt[xF2VuTpFBPsAtAdjiG|[nYhVx[iji]oZhRujjTqYn");
        RenderPipeline.Builder builder125 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string29));
        ů = RenderPipeline.Builder.build();
        RenderPipeline.Builder builder126 = RenderPipeline.builder((RenderPipeline.Snippet[])new RenderPipeline.Snippet[2 & 5]);
        class_10789 class_107897 = class_10789.field_60031;
        RenderPipeline.Builder builder127 = RenderPipeline.Builder.withUniform((String)Scrollbar.$("x7R/Q'_N/R=Z!N#O"), (class_10789)class_107897);
        class_10789 class_107898 = class_10789.field_60031;
        RenderPipeline.Builder builder128 = RenderPipeline.Builder.withUniform((String)τ.ˤ("eoZwP~AtZs"), (class_10789)class_107898);
        class_10789 class_107899 = class_10789.field_60031;
        RenderPipeline.Builder builder129 = RenderPipeline.Builder.withUniform((String)Scrollbar.$("z!["), (class_10789)class_107899);
        class_10789 class_1078910 = class_10789.field_60031;
        RenderPipeline.Builder builder130 = RenderPipeline.Builder.withUniform((String)τ.ˤ("ZYrW|Yn"), (class_10789)class_1078910);
        RenderPipeline.Builder builder131 = RenderPipeline.Builder.withVertexShader((String)Scrollbar.$("-S<Ya[\"U H"));
        RenderPipeline.Builder builder132 = RenderPipeline.Builder.withFragmentShader((String)τ.ˤ("VrGxzYt[i"));
        RenderPipeline.Builder builder133 = RenderPipeline.Builder.withSampler((String)Scrollbar.$("]#L\"Y<\f"));
        VertexFormat.class_5596 class_559612 = VertexFormat.class_5596.field_27382;
        RenderPipeline.Builder builder134 = RenderPipeline.Builder.withVertexFormat((VertexFormat)class_290.field_1585, (VertexFormat.class_5596)class_559612);
        RenderPipeline.Builder builder135 = RenderPipeline.Builder.withDepthWrite((boolean)(5 >> 3));
        RenderPipeline.Builder builder136 = RenderPipeline.Builder.withCull((2 & 5) != 0);
        RenderPipeline.Builder builder137 = RenderPipeline.Builder.withDepthBias((float)-1.0f, (float)-1000000.0f);
        RenderPipeline.Builder builder138 = RenderPipeline.Builder.withBlend((BlendFunction)BlendFunction.GLINT);
        String string30 = τ.ˤ("EtExYt[xF2VuTpFBPsAtAdjzYt[iji]oZhRujjTqYn");
        RenderPipeline.Builder builder139 = RenderPipeline.Builder.withLocation((class_2960)class_2960.method_60655((String)"rusherhack", (String)string30));
        ê = RenderPipeline.Builder.build();
        INSTANCE = new PipelineManager();
    }

    public void Ѧ(String string, ShaderType shaderType) {
        PipelineManager pipelineManager = string2;
        String string2 = shaderType == ShaderType.FRAGMENT ? τ.ˤ("{Fu") : Scrollbar.$("`J=T");
        PipelineManager pipelineManager2 = pipelineManager;
        String string3 = string;
        ShaderType shaderType2 = shaderType;
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = string;
        objectArray[3 & 5] = string2;
        InputStream inputStream = Class.getResourceAsStream(String.formatted(objectArray));
        String string4 = τ.ˤ("o@n]xGuT~^2FuTyPoF2nn");
        PipelineManager.ˠ((String)((Object)PipelineManager.class), (ShaderType)string4, inputStream);
    }

    public Ο ˠ(String object, ShaderType shaderType, InputStream inputStream) {
        PipelineManager pipelineManager = object2;
        Object object2 = object;
        object = pipelineManager;
        Object object3 = object2;
        Object object4 = object2 = new Ο((String)object3, class_2960.method_60655((String)"rusherhack", (String)((String)object3)), new class_3298(null, (class_7367)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$registerShader$0(java.io.InputStream ), ()Ljava/io/InputStream;)((InputStream)inputStream)), shaderType);
        Object object5 = object4;
        PipelineManager.Ȉ((Ο)object4);
        return object;
    }

    public PipelineManager() {
        PipelineManager pipelineManager = this;
        this.Ⱥ = new HashMap();
        List<RenderPipeline> list = ӧ;
        List.clear();
        PipelineManager.Ժ();
        List<RenderPipeline> list2 = ӧ;
        boolean bl = List.add(Э);
        List<RenderPipeline> list3 = ӧ;
        boolean bl2 = List.add(ƥ);
        List<RenderPipeline> list4 = ӧ;
        boolean bl3 = List.add(ʉ);
        List<RenderPipeline> list5 = ӧ;
        boolean bl4 = List.add(Ǫ);
        List<RenderPipeline> list6 = ӧ;
        boolean bl5 = List.add(Ա);
        List<RenderPipeline> list7 = ӧ;
        boolean bl6 = List.add(Ĺ);
        List<RenderPipeline> list8 = ӧ;
        boolean bl7 = List.add(Ì);
        List<RenderPipeline> list9 = ӧ;
        boolean bl8 = List.add(մ);
        List.add(ɱ);
        List.add(ν);
        List.add(ӯ);
        List.add(ɝ);
        List.add(В);
        List.add(C);
        List.add(ů);
        List.add(ê);
    }

    public Ο ũ(String object, ShaderType shaderType, InputStream inputStream, class_5913 class_59132) {
        PipelineManager pipelineManager = object2;
        Object object2 = object;
        object = pipelineManager;
        Object object3 = object2;
        Object object4 = object2 = new Ο((String)object3, class_2960.method_60655((String)"rusherhack", (String)((String)object3)), new class_3298(null, (class_7367)LambdaMetafactory.metafactory(null, null, null, ()Ljava/lang/Object;, lambda$registerShader$1(java.io.InputStream ), ()Ljava/io/InputStream;)((InputStream)inputStream)), shaderType);
        Object object5 = object4;
        class_5913 class_59133 = class_59132;
        PipelineManager.ϯ((Ο)object4, class_59133);
        return object;
    }

    /*
     * Exception decompiling
     */
    private void ϯ(Ο var1, class_5913 var2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : ALOAD - null : trying to set 0 previously set to 1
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

    public Ο[] ʉ(String object) {
        PipelineManager pipelineManager = object2;
        Object object2 = object;
        object = pipelineManager;
        HashMap<Ο, String> hashMap = ((PipelineManager)object).Ⱥ;
        Set set = HashMap.keySet();
        Stream stream = Set.stream();
        Stream<Object> stream2 = Stream.filter(arg_0 -> PipelineManager.lambda$wrap$0((String)object2, arg_0));
        return (Ο[])Stream.toArray(Ο[]::new);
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

    private static /* synthetic */ boolean lambda$wrap$0(String string, Object object) {
        return PipelineManager.lambda$getShaders$2(string, (Ο)object);
    }
}

