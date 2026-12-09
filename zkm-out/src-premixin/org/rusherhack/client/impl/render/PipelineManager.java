package org.rusherhack.client.impl.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.ShaderType;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.renderer.ShaderManager;
import com.mojang.blaze3d.shaders.UniformType;
import net.minecraft.client.renderer.RenderPipelines;
import com.mojang.blaze3d.shaders.ShaderSource;
import net.minecraft.IdentifierException;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.resources.Identifier;
import net.minecraft.client.Minecraft;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManager;
import com.mojang.blaze3d.preprocessor.GlslPreprocessor;
import org.apache.commons.io.IOUtils;
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.objects.Scrollbar;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.mixin.duck.ExtBufferBuilder;
import org.rusherhack.mixin.duck.ExtRenderPipeline;

public final class PipelineManager implements ShaderSource, Globals {
   private final HashMap<Render$20, String> Game$6 = new HashMap<>();
   public static final RenderPipeline C_0289 = Builder.build();
   public static final RenderPipeline C = Builder.build();
   public static final RenderPipeline TextHudElementImpl7 = Builder.build();
   public static final RenderPipeline ModuleCommand$4 = method_0197(Builder.build());
   public static final PipelineManager INSTANCE = new PipelineManager();
   private static final Snippet RusherhackImpl44 = Builder.buildSnippet();
   private static final Snippet C_03B0 = Builder.buildSnippet();
   public static final RenderPipeline member_01A5 = Builder.build();
   public static final RenderPipeline member_0574 = Builder.build();
   public static final RenderPipeline C_00CC = Builder.build();
   public static final RenderPipeline C_0271 = Builder.build();
   public static final RenderPipeline C_0531 = Builder.build();
   public static final VertexFormat Rusherhack$138 = com.mojang.blaze3d.vertex.VertexFormat.Builder.build();
   public static final RenderPipeline ColorSetting$7 = Builder.build();
   public static final RenderPipeline C_01EA = Builder.build();
   public static final List<RenderPipeline> C_04E7 = new ArrayList<>();
   public static final RenderPipeline Render$6 = method_0197(Builder.build());
   public static final RenderPipeline member_042D = Builder.build();
   public static final RenderPipeline GlobalsImpl5 = Builder.build();
   public static final RenderPipeline Module_AD3BE8 = Builder.build();
   private static final com.mojang.blaze3d.vertex.VertexFormat.Builder EventCancellableImpl16;
   public static final RenderPipeline C_04EF = Builder.build();

   private static RenderPipeline method_0197(RenderPipeline var0) {
      int var10003 = 3 & 5;
      ExtRenderPipeline.rusherhack$setLineSmooth(true & true);
      return var0;
   }

   private void member_053A() {
      String var10001 = "oPsQxGiLmP2Wq@o";
      String var10003 = "N+R*Y<H7L+\u0013,P;N";
      String var10005 = "Gx[yPoAdEx\u001ar@iYt[x";
      String var10007 = "<Y X+N:E>Ya[<]>T'_\u0011N!I X+X";
      String var10009 = "Gx[yPoAdEx\u001azG|Eu\\~joZh[yPy";
      String var10011 = "N+R*Y<H7L+\u0013<S;R*Y*c<Y-H";
      String var10013 = "oPsQxGiLmP2Gr@sQxQBGxVi";
      String var10015 = "N+R*Y<H7L+\u0013:N'] [\"Y";
      String var10031 = Scrollbar.$("<Y X+N:E>YaL/O=H&N!I)T");
      ShaderType var7 = ShaderType.VERTEX;
      C_0466(var10031, var7);
      String var10030 = RusherhackImpl15.method_02E4((String)this);
      ShaderType var8 = ShaderType.VERTEX;
      C_0466(var10030, var8);
      String var10029 = Scrollbar.$("oPsQxGiLmP2ZhAq\\sPyjn]|Ex");
      ShaderType var9 = ShaderType.VERTEX;
      C_0466(var10029, var9);
      String var10028 = RusherhackImpl15.method_02E4((String)this);
      ShaderType var10 = ShaderType.FRAGMENT;
      C_0466(var10028, var10);
      String var10027 = Scrollbar.$("N+R*Y<H7L+\u0013\"U Y=c}X");
      ShaderType var11 = ShaderType.FRAGMENT;
      C_0466(var10027, var11);
      String var10026 = RusherhackImpl15.method_02E4((String)this);
      ShaderType var12 = ShaderType.FRAGMENT;
      C_0466(var10026, var12);
      String var10025 = Scrollbar.$("Gx[yPoAdEx\u001axYq\\mFx");
      ShaderType var13 = ShaderType.VERTEX;
      C_0466(var10025, var13);
      String var10024 = RusherhackImpl15.method_02E4((String)this);
      ShaderType var14 = ShaderType.FRAGMENT;
      C_0466(var10024, var14);
      String var10023 = Scrollbar.$("N+R*Y<H7L+\u0013<Y-H");
      ShaderType var15 = ShaderType.VERTEX;
      C_0466(var10023, var15);
      String var10022 = RusherhackImpl15.method_02E4((String)this);
      ShaderType var16 = ShaderType.FRAGMENT;
      C_0466(var10022, var16);
      String var10021 = Scrollbar.$("Gx[yPoAdEx\u001azG|QtPsABGxVi");
      ShaderType var17 = ShaderType.VERTEX;
      C_0466(var10021, var17);
      String var10020 = RusherhackImpl15.method_02E4((String)this);
      ShaderType var18 = ShaderType.FRAGMENT;
      C_0466(var10020, var18);
      String var10019 = Scrollbar.$("<Y X+N:E>Ya[<]*U+R:c<Y-H");
      ShaderType var19 = ShaderType.VERTEX;
      C_0466(var10019, var19);
      String var10018 = RusherhackImpl15.method_02E4((String)this);
      ShaderType var20 = ShaderType.FRAGMENT;
      C_0466(var10018, var20);
      String var10017 = Scrollbar.$("oPsQxGiLmP2Ao\\|[zYx");
      ShaderType var21 = ShaderType.FRAGMENT;
      C_0466(var10017, var21);
      String var10016 = RusherhackImpl15.method_02E4((String)this);
      ShaderType var22 = ShaderType.VERTEX;
      C_0466(var10016, var22);
   }

   public void compilePipelines() {
      PipelineManager var3 = this;
      Iterator var10 = List.iterator();

      while (Iterator.hasNext()) {
         RenderPipeline var4 = (RenderPipeline)Iterator.next();
         RenderSystem.getDevice();
         PipelineManager var9 = var3;
         GpuDevice.precompilePipeline(var4, var9);
      }
   }

   private void member_0208(Render$20 var1) {
      Minecraft.getResourceManager();
      String var10002 = Scrollbar.$("O&]*Y<O");
      Predicate var9 = var0 -> {
         String[] var3 = Render$20.member_021C();
         label25:
         if (var3 != null || ShaderType.byLocation(var0) == null) {
            Identifier.getPath();
            boolean var10002x = String.endsWith(Scrollbar.$("\u0012)P=P"));
            if (var3 == null) {
               if (var10002x) {
                  break label25;
               }

               var10002x = false;
               boolean var10004 = true;
            }

            return var10002x;
         }

         boolean var4 = true;
         return true;
      };
      Map var13 = ResourceManager.listResources(var10002, var9);
      Identifier var10 = var1.member_04C5;
      GlslPreprocessor var12 = ShaderManager.createPreprocessor(var13, var10);
      GlslPreprocessor var11 = var12;
      Rusherhack$150(var1, var11);
   }

   @Override
   public String get(Identifier var1, ShaderType var2) {
      Render$20.member_021C();
      Set var10002 = HashMap.entrySet();
      Iterator var14 = Set.iterator();
      Set var5 = var10002;

      label26:
      while (Iterator.hasNext()) {
         Entry var7 = (Entry)Iterator.next();
         Object var10005 = Entry.getKey();

         do {
            Render$20 var8;
            var10005 = var8 = (Render$20)var10005;
            if (var5 == null) {
               var10005 = ((Render$20)var10005).member_04C5;
               if (!Identifier.equals(var1)) {
                  continue label26;
               }
            }

            if (((Render$20)var10005).C_04C4 != var2) {
               continue label26;
            }

            var10005 = var7;
         } while (var5 != null);

         return (String)Entry.getValue();
      }

      Minecraft.getShaderManager();
      ShaderType var13 = var2;
      return ShaderManager.getShader(var1, var13);
   }

   static {
      VertexFormat.builder();
      String var10001 = RusherhackImpl15.method_02E4("erFtAtZs");
      VertexFormatElement var15 = VertexFormatElement.POSITION;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10001, var15);
      String var10002 = Scrollbar.$("i\u0018\f");
      VertexFormatElement var16 = VertexFormatElement.UV0;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10002, var16);
      String var10003 = RusherhackImpl15.method_02E4("qtXx[n\\r[n");
      VertexFormatElement var17 = ExtBufferBuilder.DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10003, var17);
      String var10004 = Scrollbar.$("\u0001I:P'R+k'X:T");
      VertexFormatElement var18 = VertexFormatElement.LINE_WIDTH;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10004, var18);
      String var10005 = RusherhackImpl15.method_02E4("[\\qY^ZqZo");
      VertexFormatElement var19 = VertexFormatElement.COLOR;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10005, var19);
      String var10006 = Scrollbar.$("\u0001I:P'R+\u007f!P!N");
      VertexFormatElement var20 = ExtBufferBuilder.OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT;
      EventCancellableImpl16 = com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10006, var20);
      int var10008 = 2 ^ 3;
      Snippet[] var92 = new Snippet[2 ^ 3];
      int var93 = 1;
      var93 = 3 ^ 3;
      boolean var10010 = true;
      var92[var93] = RenderPipelines.MATRICES_PROJECTION_SNIPPET;
      RenderPipeline.builder(var92);
      Builder.withBlend(BlendFunction.TRANSLUCENT);
      var93 = 3 >> 2;
      var10010 = true;
      Builder.withCull((var93 != 0));
      String var21 = RusherhackImpl15.method_02E4("oPsQxGiLmP2ZhAq\\sPyjn]|Ex");
      Builder.withVertexShader(Identifier.fromNamespaceAndPath("rusherhack", var21));
      int var10012 = 4 ^ 5;
      Snippet[] var97 = new Snippet[4 ^ 5];
      int var98 = 1;
      var98 = 3 & 4;
      boolean var10014 = true;
      var97[var98] = C_03B0;
      RenderPipeline.builder(var97);
      VertexFormat var100 = com.mojang.blaze3d.vertex.VertexFormat.Builder.build();
      class_5596 var22 = class_5596.QUADS;
      Builder.withVertexFormat(var100, var22);
      String var23 = Scrollbar.$("N+R*Y<H7L+\u0013<Y-H");
      Builder.withFragmentShader(Identifier.fromNamespaceAndPath("rusherhack", var23));
      String var24 = RusherhackImpl15.method_02E4("EtExYt[xF2GxVi");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var24));
      int var10017 = 5 >> 2;
      Snippet[] var10015 = new Snippet[5 >> 2];
      int var101 = 1;
      var101 = 3 ^ 3;
      boolean var10019 = true;
      var10015[var101] = RenderPipelines.MATRICES_PROJECTION_SNIPPET;
      RenderPipeline.builder(var10015);
      Builder.withBlend(BlendFunction.TRANSLUCENT);
      var101 = 3 ^ 3;
      var10019 = true;
      Builder.withCull((var101 != 0));
      VertexFormat.builder();
      String var105 = Scrollbar.$("\u001eS=U:U!R");
      VertexFormatElement var25 = VertexFormatElement.POSITION;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var105, var25);
      String var10020 = RusherhackImpl15.method_02E4("yrV|Y^ZrGy");
      VertexFormatElement var26 = ExtBufferBuilder.LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10020, var26);
      String var10021 = Scrollbar.$("\tN/X'Y H\u0018Y-H!N");
      VertexFormatElement var27 = ExtBufferBuilder.DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10021, var27);
      String var10022 = RusherhackImpl15.method_02E4("fiToA^ZqZo");
      VertexFormatElement var28 = VertexFormatElement.COLOR;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10022, var28);
      String var10023 = Scrollbar.$("\u000bR*\u007f!P!N");
      VertexFormatElement var29 = ExtBufferBuilder.OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10023, var29);
      VertexFormat var10024 = com.mojang.blaze3d.vertex.VertexFormat.Builder.build();
      class_5596 var30 = class_5596.QUADS;
      Builder.withVertexFormat(var10024, var30);
      String var31 = RusherhackImpl15.method_02E4("Gx[yPoAdEx\u001azG|QtPsABGxVi");
      Builder.withVertexShader(Identifier.fromNamespaceAndPath("rusherhack", var31));
      String var32 = Scrollbar.$("<Y X+N:E>Ya[<]*U+R:c<Y-H");
      Builder.withFragmentShader(Identifier.fromNamespaceAndPath("rusherhack", var32));
      String var33 = RusherhackImpl15.method_02E4("m\\mPq\\sPn\u001azG|QtPsABGxVi");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var33));
      int var10030 = 3 & 5;
      Snippet[] var10028 = new Snippet[3 & 5];
      int var106 = 1;
      var106 = 3 >> 2;
      boolean var10032 = true;
      var10028[var106] = C_03B0;
      RenderPipeline.builder(var10028);
      VertexFormat var108 = com.mojang.blaze3d.vertex.VertexFormat.Builder.build();
      class_5596 var34 = class_5596.QUADS;
      Builder.withVertexFormat(var108, var34);
      String var35 = Scrollbar.$("<Y X+N:E>YaY\"P'L=Y");
      Builder.withFragmentShader(Identifier.fromNamespaceAndPath("rusherhack", var35));
      String var36 = RusherhackImpl15.method_02E4("m\\mPq\\sPn\u001axYq\\mFx");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var36));
      int var10035 = 2 ^ 3;
      Snippet[] var10033 = new Snippet[2 ^ 3];
      int var109 = 1;
      var109 = 3 ^ 3;
      boolean var10037 = true;
      var10033[var109] = C_03B0;
      RenderPipeline.builder(var10033);
      VertexFormat.builder();
      String var111 = Scrollbar.$("\u001eS=U:U!R");
      VertexFormatElement var37 = VertexFormatElement.POSITION;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var111, var37);
      String var10036 = RusherhackImpl15.method_02E4("Hc-");
      VertexFormatElement var38 = VertexFormatElement.UV0;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10036, var38);
      String var112 = Scrollbar.$("\nU#Y O'S O");
      VertexFormatElement var39 = ExtBufferBuilder.DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var112, var39);
      String var10038 = RusherhackImpl15.method_02E4("g|Qt@n");
      VertexFormatElement var40 = ExtBufferBuilder.RADIUS_VERTEX_ATTRIBUTE_ELEMENT;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10038, var40);
      String var10039 = Scrollbar.$("\u0001I:P'R+k'X:T");
      VertexFormatElement var41 = VertexFormatElement.LINE_WIDTH;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10039, var41);
      String var10040 = RusherhackImpl15.method_02E4("[\\qY^ZqZo");
      VertexFormatElement var42 = VertexFormatElement.COLOR;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10040, var42);
      String var10041 = Scrollbar.$("\u0001I:P'R+\u007f!P!N");
      VertexFormatElement var43 = ExtBufferBuilder.OUTLINE_COLOR_VERTEX_ATTRIBUTE_ELEMENT;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10041, var43);
      VertexFormat var10042 = com.mojang.blaze3d.vertex.VertexFormat.Builder.build();
      class_5596 var44 = class_5596.QUADS;
      Builder.withVertexFormat(var10042, var44);
      String var45 = RusherhackImpl15.method_02E4("oPsQxGiLmP2Gr@sQxQBGxVi");
      Builder.withFragmentShader(Identifier.fromNamespaceAndPath("rusherhack", var45));
      String var46 = Scrollbar.$("N+R*Y<H7L+\u0013<S;R*Y*c<Y-H");
      Builder.withVertexShader(Identifier.fromNamespaceAndPath("rusherhack", var46));
      String var47 = RusherhackImpl15.method_02E4("EtExYt[xF2Gr@sQxQBGxVi");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var47));
      int var10048 = 4 ^ 5;
      Snippet[] var10046 = new Snippet[4 ^ 5];
      int var113 = 1;
      var113 = 3 & 4;
      boolean var10050 = true;
      var10046[var113] = RenderPipelines.MATRICES_PROJECTION_SNIPPET;
      RenderPipeline.builder(var10046);
      Builder.withBlend(BlendFunction.TRANSLUCENT);
      var113 = 3 & 4;
      var10050 = true;
      Builder.withCull((var113 != 0));
      VertexFormat.builder();
      String var117 = Scrollbar.$("\u001eS=U:U!R");
      VertexFormatElement var48 = VertexFormatElement.POSITION;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var117, var48);
      String var10051 = RusherhackImpl15.method_02E4("Hc-");
      VertexFormatElement var49 = VertexFormatElement.UV0;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10051, var49);
      String var10052 = Scrollbar.$("\u0002S-]\"\u007f!S<X");
      VertexFormatElement var50 = ExtBufferBuilder.LOCAL_COORD_VERTEX_ATTRIBUTE_ELEMENT;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10052, var50);
      String var10053 = RusherhackImpl15.method_02E4("qtXx[n\\r[n");
      VertexFormatElement var51 = ExtBufferBuilder.DIMENSIONS_VERTEX_ATTRIBUTE_ELEMENT;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10053, var51);
      String var10054 = Scrollbar.$("\u001c]*U;O");
      VertexFormatElement var52 = ExtBufferBuilder.RADIUS_VERTEX_ATTRIBUTE_ELEMENT;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10054, var52);
      String var10055 = RusherhackImpl15.method_02E4("^ZqZo");
      VertexFormatElement var53 = VertexFormatElement.COLOR;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10055, var53);
      VertexFormat var10056 = com.mojang.blaze3d.vertex.VertexFormat.Builder.build();
      class_5596 var54 = class_5596.QUADS;
      Builder.withVertexFormat(var10056, var54);
      String var55 = Scrollbar.$("<Y X+N:E>Ya[<]>T'_\u0011N!I X+X");
      Builder.withVertexShader(Identifier.fromNamespaceAndPath("rusherhack", var55));
      String var56 = RusherhackImpl15.method_02E4("Gx[yPoAdEx\u001azG|Eu\\~joZh[yPy");
      Builder.withFragmentShader(Identifier.fromNamespaceAndPath("rusherhack", var56));
      String var57 = Scrollbar.$("L'L+P'R+Oa[<]>T'_\u0011N!I X+X");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var57));
      int var10062 = 3 & 5;
      Snippet[] var10060 = new Snippet[3 & 5];
      int var118 = 1;
      var118 = 5 >> 3;
      boolean var10064 = true;
      var10060[var118] = C_03B0;
      RenderPipeline.builder(var10060);
      VertexFormat var120 = com.mojang.blaze3d.vertex.VertexFormat.Builder.build();
      class_5596 var58 = class_5596.TRIANGLES;
      Builder.withVertexFormat(var120, var58);
      String var59 = RusherhackImpl15.method_02E4("oPsQxGiLmP2Ao\\|[zYx");
      Builder.withVertexShader(Identifier.fromNamespaceAndPath("rusherhack", var59));
      String var60 = Scrollbar.$("N+R*Y<H7L+\u0013:N'] [\"Y");
      Builder.withFragmentShader(Identifier.fromNamespaceAndPath("rusherhack", var60));
      String var61 = RusherhackImpl15.method_02E4("EtExYt[xF2Ao\\|[zYx");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var61));
      int var10068 = 3 & 5;
      Snippet[] var10066 = new Snippet[3 & 5];
      int var121 = 1;
      var121 = 3 ^ 3;
      boolean var10070 = true;
      var10066[var121] = RenderPipelines.DEBUG_FILLED_SNIPPET;
      RenderPipeline.builder(var10066);
      int var10067 = 5 >> 3;
      boolean var10069 = true;
      Builder.withCull((var10067 != 0));
      class_5596 var62 = class_5596.TRIANGLES;
      Builder.withVertexFormat(DefaultVertexFormat.POSITION_COLOR, var62);
      String var63 = Scrollbar.$("L'L+P'R+OaH<U/R)P+O");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var63));
      int var10072 = 3 >> 1;
      Snippet[] var123 = new Snippet[3 >> 1];
      int var124 = 1;
      var124 = 3 & 4;
      int var10074 = 1;
      var123[var124] = RenderPipelines.DEBUG_FILLED_SNIPPET;
      RenderPipeline.builder(var123);
      String var64 = RusherhackImpl15.method_02E4("EtExYt[xF2QxWhRBStYqPyj\u007fZe");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var64));
      var10074 = 3 & 5;
      Snippet[] var126 = new Snippet[3 & 5];
      int var128 = 1;
      var128 = 3 >> 2;
      boolean var10076 = true;
      var126[var128] = RenderPipelines.DEBUG_FILLED_SNIPPET;
      RenderPipeline.builder(var126);
      Builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
      String var65 = Scrollbar.$(">U>Y\"U Y=\u0013*Y,I)c(U\"P+X\u0011^!D\u0011R!c*Y>H&c:Y=H");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var65));
      int var10077 = 4 ^ 5;
      Snippet[] var10075 = new Snippet[4 ^ 5];
      int var130 = 1;
      var130 = 3 & 4;
      boolean var10079 = true;
      var10075[var130] = RenderPipelines.DEBUG_FILLED_SNIPPET;
      RenderPipeline.builder(var10075);
      String var66 = RusherhackImpl15.method_02E4("m\\mPq\\sPn\u001ayP\u007f@zjl@|Qn");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var66));
      var130 = 3 & 4;
      var10079 = true;
      Builder.withCull((var130 != 0));
      int var10080 = 2 ^ 3;
      Snippet[] var10078 = new Snippet[2 ^ 3];
      int var134 = 1;
      var134 = 3 ^ 3;
      boolean var10082 = true;
      var10078[var134] = RenderPipelines.DEBUG_FILLED_SNIPPET;
      RenderPipeline.builder(var10078);
      String var67 = Scrollbar.$("L'L+P'R+OaX+^;[\u0011M;]*O\u0011R!c*Y>H&c:Y=H");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var67));
      var134 = 3 & 4;
      var10082 = true;
      Builder.withCull((var134 != 0));
      Builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
      int var10084 = 2 ^ 3;
      Snippet[] var138 = new Snippet[2 ^ 3];
      int var139 = 1;
      var139 = 3 ^ 3;
      boolean var10086 = true;
      var138[var139] = RenderPipelines.MATRICES_PROJECTION_SNIPPET;
      RenderPipeline.builder(var138);
      Builder.withBlend(BlendFunction.TRANSLUCENT);
      class_5596 var68 = class_5596.LINES;
      Builder.withVertexFormat(DefaultVertexFormat.POSITION_COLOR_NORMAL_LINE_WIDTH, var68);
      int var10085 = 5 >> 3;
      boolean var10087 = true;
      Builder.withCull((var10085 != 0));
      Builder.withFragmentShader(RusherhackImpl15.method_02E4("~ZoP2ErFtAtZsj~ZqZo"));
      String var69 = Scrollbar.$("N+R*Y<H7L+\u0013\"U Y=c}X");
      Builder.withVertexShader(Identifier.fromNamespaceAndPath("rusherhack", var69));
      int var10090 = 4 ^ 5;
      Snippet[] var10088 = new Snippet[4 ^ 5];
      int var141 = 1;
      var141 = 3 & 4;
      boolean var10092 = true;
      var10088[var141] = RusherhackImpl44;
      RenderPipeline.builder(var10088);
      Builder.withShaderDefine(RusherhackImpl15.method_02E4("gXqHvXqByT{XjJ|YaUjNv\\yT{Z"));
      String var70 = Scrollbar.$(">U>Y\"U Y=\u0013\"U Y=c}X");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var70));
      int var10093 = 3 & 5;
      Snippet[] var10091 = new Snippet[3 & 5];
      int var143 = 1;
      var143 = 2 & 5;
      boolean var10095 = true;
      var10091[var143] = RusherhackImpl44;
      RenderPipeline.builder(var10091);
      Builder.withShaderDefine(RusherhackImpl15.method_02E4("gXqHvXqByT{XjJ|YaUjNv\\yT{Z"));
      String var71 = Scrollbar.$(">U>Y\"U Y=\u0013\"U Y=c}X");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var71));
      Builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
      VertexFormat.builder();
      String var10096 = RusherhackImpl15.method_02E4("erFtAtZs");
      VertexFormatElement var72 = VertexFormatElement.POSITION;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10096, var72);
      String var10097 = Scrollbar.$("i\u0018\f");
      VertexFormatElement var73 = VertexFormatElement.UV0;
      com.mojang.blaze3d.vertex.VertexFormat.Builder.add(var10097, var73);
      int var10098 = 5 >> 3;
      boolean var10100 = true;
      Snippet[] var145 = new Snippet[var10098];
      var10100 = true;
      RenderPipeline.builder(var145);
      int var10099 = 5 >> 3;
      int var10101 = 1;
      Builder.withCull((var10099 != 0));
      Builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
      var10101 = 5 >> 3;
      boolean var10103 = true;
      Builder.withDepthWrite((var10101 != 0));
      class_5596 var74 = class_5596.TRIANGLES;
      Builder.withVertexFormat(Rusherhack$138, var74);
      String var75 = RusherhackImpl15.method_02E4("oPsQxGiLmP2Wq@o");
      Builder.withVertexShader(Identifier.fromNamespaceAndPath("rusherhack", var75));
      String var76 = Scrollbar.$("N+R*Y<H7L+\u0013,P;N");
      Builder.withFragmentShader(Identifier.fromNamespaceAndPath("rusherhack", var76));
      Builder.withSampler(RusherhackImpl15.method_02E4("tX|Rx"));
      String var10106 = Scrollbar.$("\fP;N\u001bR'Z!N#O");
      UniformType var77 = UniformType.UNIFORM_BUFFER;
      Builder.withUniform(var10106, var77);
      String var78 = RusherhackImpl15.method_02E4("EtExYt[xF2Wq@o");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var78));
      int var10108 = 3 & 4;
      boolean var10110 = true;
      Snippet[] var148 = new Snippet[var10108];
      var10110 = true;
      RenderPipeline.builder(var148);
      String var10109 = Scrollbar.$("x7R/Q'_\u001aN/R=Z!N#O");
      UniformType var79 = UniformType.UNIFORM_BUFFER;
      Builder.withUniform(var10109, var79);
      String var150 = RusherhackImpl15.method_02E4("eoZwP~AtZs");
      UniformType var80 = UniformType.UNIFORM_BUFFER;
      Builder.withUniform(var150, var80);
      String var10111 = Scrollbar.$("z![");
      UniformType var81 = UniformType.UNIFORM_BUFFER;
      Builder.withUniform(var10111, var81);
      String var10112 = RusherhackImpl15.method_02E4("ytRuAt[z");
      UniformType var82 = UniformType.UNIFORM_BUFFER;
      Builder.withUniform(var10112, var82);
      Builder.withVertexShader(Scrollbar.$("_!N+\u0013+R:U:E"));
      Builder.withFragmentShader(RusherhackImpl15.method_02E4("~ZoP2PsAtAd"));
      Builder.withSampler(Scrollbar.$("\u001d]#L\"Y<\f"));
      Builder.withSampler(RusherhackImpl15.method_02E4("f|XmYxG,"));
      Builder.withSampler(Scrollbar.$("\u001d]#L\"Y<\u000e"));
      class_5596 var83 = class_5596.QUADS;
      Builder.withVertexFormat(DefaultVertexFormat.NEW_ENTITY, var83);
      String var10119 = RusherhackImpl15.method_02E4("tQeUtBvHaR`I");
      float var84 = 0.1F;
      Builder.withShaderDefine(var10119, var84);
      Builder.withShaderDefine(Scrollbar.$("l\u000bn\u0011z\u000f\u007f\u000bc\u0002u\tt\u001au\u0000{"));
      Builder.withBlend(BlendFunction.TRANSLUCENT);
      int var10122 = 3 >> 2;
      boolean var10124 = true;
      Builder.withCull((var10122 != 0));
      Builder.withDepthBias(-1.0F, -1000000.0F);
      String var85 = RusherhackImpl15.method_02E4("EtExYt[xF2VuTpFBPsAtAdjiG|[nYhVx[iji]oZhRujjTqYn");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var85));
      int var10125 = 2 & 5;
      boolean var10127 = true;
      Snippet[] var151 = new Snippet[var10125];
      var10127 = true;
      RenderPipeline.builder(var151);
      String var10126 = Scrollbar.$("x7R/Q'_\u001aN/R=Z!N#O");
      UniformType var86 = UniformType.UNIFORM_BUFFER;
      Builder.withUniform(var10126, var86);
      String var153 = RusherhackImpl15.method_02E4("eoZwP~AtZs");
      UniformType var87 = UniformType.UNIFORM_BUFFER;
      Builder.withUniform(var153, var87);
      String var10128 = Scrollbar.$("z![");
      UniformType var88 = UniformType.UNIFORM_BUFFER;
      Builder.withUniform(var10128, var88);
      String var10129 = RusherhackImpl15.method_02E4("ZYrW|Yn");
      UniformType var89 = UniformType.UNIFORM_BUFFER;
      Builder.withUniform(var10129, var89);
      Builder.withVertexShader(Scrollbar.$("-S<Ya[\"U H"));
      Builder.withFragmentShader(RusherhackImpl15.method_02E4("VrGx\u001azYt[i"));
      Builder.withSampler(Scrollbar.$("\u001d]#L\"Y<\f"));
      class_5596 var90 = class_5596.QUADS;
      Builder.withVertexFormat(DefaultVertexFormat.POSITION_TEX, var90);
      int var10134 = 5 >> 3;
      boolean var10136 = true;
      Builder.withDepthWrite((var10134 != 0));
      int var10135 = 2 & 5;
      boolean var10137 = true;
      Builder.withCull((var10135 != 0));
      Builder.withDepthBias(-1.0F, -1000000.0F);
      Builder.withBlend(BlendFunction.GLINT);
      String var91 = RusherhackImpl15.method_02E4("EtExYt[xF2VuTpFBPsAtAdjzYt[iji]oZhRujjTqYn");
      Builder.withLocation(Identifier.fromNamespaceAndPath("rusherhack", var91));
   }

   public void C_0466(String var1, ShaderType var2) {
      String var12 = var2 == ShaderType.FRAGMENT ? RusherhackImpl15.method_02E4("\u001b{Fu") : Scrollbar.$("`J=T");
      String var10004 = RusherhackImpl15.method_02E4("\u001ao@n]xGuT~^2FuTyPoF2\u0010n\u0010n");
      int var10007 = 1;
      Object[] var10005 = new Object[2];
      var10007 = true;
      var10007 = 2 & 5;
      int var10009 = 1;
      var10005[var10007] = var1;
      var10009 = 3 & 5;
      var10005[3 & 5] = var12;
      InputStream var10 = Class.getResourceAsStream(String.formatted(var10005));
      String var11 = var10004;
      member_02E0((String)PipelineManager.class, (ShaderType)var11, var10);
   }

   public Render$20 member_02E0(String var1, ShaderType var2, InputStream var3) {
      String var11 = var1;
      PipelineManager var13 = this;
      String var10;
      Render$20 var12 = new Render$20(var10 = var11, Identifier.fromNamespaceAndPath("rusherhack", var10), new Resource(null, PipelineManager::lambda$registerShader$0), var2);
      member_0208(var12);
      return var13;
   }

   public PipelineManager() {
      List.clear();
      member_053A();
      List.add(member_042D);
      List.add(member_01A5);
      List.add(C_0289);
      List.add(C_01EA);
      List.add(C_0531);
      List.add(GlobalsImpl5);
      List.add(C_00CC);
      List.add(member_0574);
      List.add(C_0271);
      List.add(Module_AD3BE8);
      List.add(C_04EF);
      List.add(ModuleCommand$4);
      List.add(Render$6);
      List.add(C);
      List.add(TextHudElementImpl7);
      List.add(ColorSetting$7);
   }

   public Render$20 member_0169(String var1, ShaderType var2, InputStream var3, GlslPreprocessor var4) {
      String var13 = var1;
      PipelineManager var15 = this;
      String var11;
      Render$20 var14 = new Render$20(var11 = var13, Identifier.fromNamespaceAndPath("rusherhack", var11), new Resource(null, PipelineManager::lambda$registerShader$1), var2);
      GlslPreprocessor var12 = var4;
      Rusherhack$150(var14, var12);
      return var15;
   }

   private void Rusherhack$150(Render$20 var1, GlslPreprocessor var2) {
      try {
         BufferedReader var16 = Resource.openAsReader();

         try {
            List var6 = GlslPreprocessor.process(IOUtils.toString(var16));
            List var11 = var6;
            HashMap.put(var1, String.join("", var11));
         } catch (Throwable var14) {
            if (var16 != null) {
               try {
                  Reader.close();
                  throw var16;
               } catch (Throwable var13) {
                  Throwable.addSuppressed(var13);
               }
            }

            throw var14;
         }

         if (var16 != null) {
            Reader.close();
            return;
         }
      } catch (IOException var15) {
         String var10001 = RusherhackImpl15.method_02E4("[TtYxQ=Ar\u0015qZ|Q=N`\u0015n]|QxG=Fr@oVx");
         int var10004 = 1;
         Object[] var10002 = new Object[2];
         var10004 = true;
         var10004 = 3 & 4;
         int var10006 = 1;
         var10002[var10004] = var1.member_0231;
         var10006 = 3 >> 1;
         var10002[3 >> 1] = var15;
         Object[] var12 = var10002;
         ILog.error(var10001, var12);
      }
   }

   public Render$20[] C_0289(String var1) {
      String var2 = var1;
      HashMap.keySet();
      Set.stream();
      Stream.filter(var1x -> lambda$getShaders$2(var2, (Render$20)var1x));
      return Stream.toArray(var0 -> {
         Render$20[] var10000 = new Render$20[var0];
         boolean var10002 = true;
         return var10000;
      });
   }

   private static IdentifierException keyCodec(IdentifierException var0) {
      return var0;
   }

   private static String keyCodec(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for (int var4 = 0; var4 < var2; var4++) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            int var6 = (char)((char)(var5 & 31) << 6);
            var5 = var0[++var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = (char)var6;
         } else if (var4 < var2 - 2) {
            int var12 = (char)((char)(var5 & 15) << '\f');
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            var5 = var0[++var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = (char)var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
