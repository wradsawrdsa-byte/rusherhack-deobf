/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_151;
import net.minecraft.class_1542;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2336;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2449;
import net.minecraft.class_2586;
import net.minecraft.class_2636;
import net.minecraft.class_2643;
import net.minecraft.class_265;
import net.minecraft.class_2745;
import net.minecraft.class_2818;
import net.minecraft.class_4587;
import net.minecraft.class_4970;
import org.rusherhack.client.GlobalsImpl5;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.accessors.world.IMixinBaseSpawner;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.render.EventRender;
import org.rusherhack.client.api.events.render.EventRender3D;
import org.rusherhack.client.api.events.world.EventEntity;
import org.rusherhack.client.api.events.world.EventEntity$Add;
import org.rusherhack.client.api.feature.command.arg.ItemReference;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.utils.ChatUtils;
import org.rusherhack.client.api.utils.EntityUtils;
import org.rusherhack.client.api.utils.WorldUtils;
import org.rusherhack.client.api.utils.objects.Dimension;
import org.rusherhack.client.impl.Rusherhack$3;
import org.rusherhack.client.impl.Rusherhack$21;
import org.rusherhack.client.impl.BlockListSetting$4;
import org.rusherhack.client.impl.EntityTypeListSetting$4;
import org.rusherhack.client.impl.Rusherhack$63;
import org.rusherhack.client.impl.Rusherhack$65;
import org.rusherhack.client.impl.Rusherhack$66;
import org.rusherhack.client.impl.Rusherhack$79;
import org.rusherhack.client.impl.Rusherhack$87;
import org.rusherhack.client.impl.Rusherhack$91;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ItemListSetting$4;
import org.rusherhack.client.impl.Rusherhack$299;
import org.rusherhack.client.impl.L;
import org.rusherhack.client.impl.Tracers;
import org.rusherhack.client.impl.field337;
import org.rusherhack.client.impl.field503;
import org.rusherhack.client.field479;
import org.rusherhack.core.command.processing.CommandProcessingSink;
import org.rusherhack.core.event.stage.Stage;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.EnumSetting;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.ColorUtils;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.core.utils.TriConsumer;
import org.rusherhack.local.LocalAccess;

public final class Search
extends ToggleableModule {
    private final BooleanSetting field449;
    private final BooleanSetting field245;
    private final BooleanSetting field318;
    private final BooleanSetting field279;
    private final NumberSetting<Double> string145;
    private final EntityTypeListSetting$4 field201;
    public static Search invoke106;
    private final BooleanSetting m;
    private final BooleanSetting field274;
    private final BooleanSetting field133;
    private final BooleanSetting y;
    private final Rusherhack$65 field411;
    private final NumberSetting<Double> field553;
    private final BooleanSetting field198;
    private final BooleanSetting method15;
    private final ConcurrentHashMap<class_1923, Rusherhack$91> invoke82;
    private final BooleanSetting field621;
    private final BooleanSetting field354;
    private final NullSetting decode3;
    private boolean invoke36;
    private final BooleanSetting string60;
    private final Timer method42;
    private final ColorSetting field569;
    private final ItemListSetting$4 field622;
    private final BlockListSetting$4 string3;
    private final EnumSetting<Rusherhack$299> field552;
    private final BooleanSetting field62;
    private final NumberSetting<Double> invoke22;
    private final NumberSetting<Float> field325;
    private final BooleanSetting field498;
    private static String field57;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final long[] f;
    private static final Integer[] g;
    private static final Map i;
    private static final long j;
    private static final Object[] k;
    private static final String[] l;

    private static /* synthetic */ void lambda$onRender3D$6(float f, IRenderer3D iRenderer3D, class_1297 class_12972, Integer n) {
        long l = a ^ 0x4482BCAD9B62L;
        Object object = class_12972;
        float f2 = f;
        n = ColorUtils.transparency((int)n, (int)((Integer)field503.field307.string53.getValue()));
        object = ((class_243)((Object)Search.e("\u00fa", (Object)object, (float)f2, (long)8389195398991567069L, (long)l))).method_1031(0.0, (double)(Search.e("h", (Object)object, (long)8389443903846976478L, (long)l) / 2.0f), 0.0);
        iRenderer3D.drawLine(field503.string157(), (class_243)object, ((Float)field503.field307.invoke105.getValue()).floatValue(), (int)((class_243)((Object)n)));
    }

    private static /* synthetic */ void lambda$onRender3D$5(IRenderer3D object, class_2338 class_23382, class_265 class_2652, Integer object2) {
        long l = a ^ 0x4C7F3CC034B3L;
        IRenderer3D iRenderer3D = object;
        object = object2;
        object2 = iRenderer3D;
        object = ColorUtils.transparency(((Integer)object).intValue(), (int)((Integer)field503.field307.string53.getValue()));
        object2.drawLine(field503.string157(), class_23382.method_46558(), ((Float)field503.field307.invoke105.getValue()).floatValue(), (int)((class_243)((Object)((Integer)object))));
    }

    /*
     * Exception decompiling
     */
    private void decrypt3(TriConsumer<class_2338, class_265, Integer> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[DOLOOP]], but top level block is 0[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    private /* synthetic */ void lambda$onRender3D$3(IRenderer3D iRenderer3D, class_2338 object, class_265 class_2652, Integer n) {
        long l = a ^ 0x38763CBEFE75L;
        Search module_1796C2 = object2;
        Object object2 = object;
        object = module_1796C2;
        iRenderer3D.drawShape(class_2652, ((class_2382)object2).method_10263(), ((class_2382)object2).method_10264(), ((class_2382)object2).method_10260(), (Boolean)((field337)object).y.getValue(), (Boolean)((field337)object).field354.getValue(), (int)((class_265)((Object)n)));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Search() {
        super("Search", "Search for specific blocks and entities", ModuleCategory.RENDER);
        Object object;
        Object object2;
        Object object3;
        String string;
        Search module_1796C2;
        long l;
        block28: {
            block27: {
                Object object4;
                block26: {
                    block25: {
                        Object object5;
                        block24: {
                            l = a ^ 0x52F303705FE6L;
                            module_1796C2 = object7;
                            String string2 = field337.field608();
                            long unused0 = 0x18144F2AAA106DFDL ^ l;
                            long unused1 = 0x1C781E0C7A3E1B13L ^ l;
                            Search module_1796C22 = module_1796C2;
                            long unused2 = 0x10CEEF36310F4810L ^ l;
                            long unused3 = 0x2349EEF949CC2EAEL ^ l;
                            module_1796C2.string3 = new BlockListSetting$4(module_1796C2, CommandProcessingSink.$("Blocks"), ItemReference.$("Modify Search Blocks"));
                            Search module_1796C23 = module_1796C2;
                            long unused4 = 0x59EC310BE09263AFL ^ l;
                            module_1796C22.invoke22 = new NumberSetting<Double>(CommandProcessingSink.$("Range"), 0.0, 0.0, 500.0).incremental(1.0);
                            Search module_1796C24 = module_1796C2;
                            long unused5 = 0x6B1EFF45272CAAFDL ^ l;
                            module_1796C2.field621 = new BooleanSetting(ItemReference.$("Alert"), 5 >> 3);
                            Search module_1796C25 = module_1796C2;
                            long unused6 = 0x68060A2E3AF26706L ^ l;
                            module_1796C2.field62 = new BooleanSetting(CommandProcessingSink.$("Sound"), (3 & 4) != 0);
                            Search module_1796C26 = module_1796C2;
                            long unused7 = 0x406C57D726846643L ^ l;
                            module_1796C2.method15 = new BooleanSetting(ItemReference.$("IllegalBedrock"), 5 >> 3);
                            Search module_1796C27 = module_1796C2;
                            long unused8 = 0x46D5AEADE62EF408L ^ l;
                            module_1796C2.field498 = new BooleanSetting(CommandProcessingSink.$("ActivatedSpawners"), (3 ^ 3) != 0);
                            Search module_1796C28 = module_1796C2;
                            long unused9 = 0x2E62225226D61CC7L ^ l;
                            module_1796C2.field274 = new BooleanSetting(ItemReference.$("IgnoreNaturalChests"), 3 >> 2);
                            Search module_1796C29 = module_1796C2;
                            long unused10 = 0x264D1F49FAEBA55EL ^ l;
                            module_1796C2.field133 = new BooleanSetting(CommandProcessingSink.$("IgnoreSingleChests"), (2 & 5) != 0);
                            Search module_1796C210 = module_1796C2;
                            long unused11 = 0x787130CC65C54345L ^ l;
                            long unused12 = 0x1FFFD16405C089CBL ^ l;
                            module_1796C2.field201 = new EntityTypeListSetting$4(module_1796C2, ItemReference.$("Entities"), CommandProcessingSink.$("Modify Search Entities"));
                            Search module_1796C211 = module_1796C2;
                            long unused13 = 0x53EAB25E78C268BDL ^ l;
                            module_1796C2.string145 = new NumberSetting<Double>(ItemReference.$("Range"), 0.0, 0.0, 500.0).incremental(1.0);
                            Search module_1796C212 = module_1796C2;
                            long unused14 = 0x21D9B5E7755FA2B5L ^ l;
                            module_1796C2.field198 = new BooleanSetting(CommandProcessingSink.$("Alert"), (2 & 5) != 0);
                            Search module_1796C213 = module_1796C2;
                            long unused15 = 0x5FD47374983A02FDL ^ l;
                            module_1796C2.field318 = new BooleanSetting(ItemReference.$("Sound"), (2 & 5) != 0);
                            Search module_1796C214 = module_1796C2;
                            long unused16 = 0x5DAD68DCB0395412L ^ l;
                            long unused17 = 0x731D2239C8E7AE69L ^ l;
                            module_1796C2.field622 = new ItemListSetting$4(module_1796C2, CommandProcessingSink.$("Items"), ItemReference.$("Modify Search Items"));
                            Search module_1796C215 = module_1796C2;
                            long unused18 = 0x751106C6B2242684L ^ l;
                            module_1796C2.field553 = new NumberSetting<Double>(CommandProcessingSink.$("Range"), 0.0, 0.0, 500.0).incremental(1.0);
                            Search module_1796C216 = module_1796C2;
                            long unused19 = 0x52BF18EFB74AB574L ^ l;
                            module_1796C2.string60 = new BooleanSetting(ItemReference.$("Alert"), (2 & 5) != 0);
                            Search module_1796C217 = module_1796C2;
                            long unused20 = 0x7FFAEA437E4D5F07L ^ l;
                            module_1796C2.field449 = new BooleanSetting(CommandProcessingSink.$("Sound"), (3 & 4) != 0);
                            Search module_1796C218 = module_1796C2;
                            long unused21 = 0x573F3F55CB413D06L ^ l;
                            module_1796C2.decode3 = new NullSetting(ItemReference.$("Render Settings"));
                            Search module_1796C219 = module_1796C2;
                            long unused22 = 0xA19C64B7FE7D474L ^ l;
                            module_1796C2.m = new BooleanSetting(CommandProcessingSink.$("Box"), (4 ^ 5) != 0);
                            Search module_1796C220 = module_1796C2;
                            long unused23 = 0x5CBB2E3B26E92DA7L ^ l;
                            module_1796C2.y = new BooleanSetting(ItemReference.$("Fill"), 5 >> 2);
                            Search module_1796C221 = module_1796C2;
                            long unused24 = 0x4D4570DB4111E1CBL ^ l;
                            module_1796C2.field354 = new BooleanSetting(CommandProcessingSink.$("Outline"), (3 & 4) != 0);
                            Search module_1796C222 = module_1796C2;
                            long unused25 = 0x141754A29999018CL ^ l;
                            module_1796C2.field325 = new NumberSetting<Float>(ItemReference.$("Width"), Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(5.0f)).incremental(0.5);
                            Search module_1796C223 = module_1796C2;
                            long unused26 = 0x3CC26E729A094B99L ^ l;
                            module_1796C2.field279 = new BooleanSetting(CommandProcessingSink.$("Tracer"), (3 & 5) != 0);
                            Search module_1796C224 = module_1796C2;
                            long unused27 = 0x3CF22C890FAEE0E6L ^ l;
                            module_1796C2.field552 = new EnumSetting<L>(ItemReference.$("ColorMode"), L.DYNAMIC);
                            Search module_1796C225 = module_1796C2;
                            long unused28 = 0x523FD1BC621A4036L ^ l;
                            module_1796C2.field569 = new ColorSetting(CommandProcessingSink.$("Color"), ColorUtils.transparency(Color.CYAN, (int)((Color)((Object)50)))).setThemeSync((3 & 5) != 0);
                            Search module_1796C226 = module_1796C2;
                            long unused29 = 0x2E22FF87598A11E6L ^ l;
                            module_1796C2.field245 = new BooleanSetting(ItemReference.$("Debug"), (3 ^ 3) != 0).setHidden((2 ^ 3) != 0);
                            Search module_1796C227 = module_1796C2;
                            module_1796C2.field411 = new Rusherhack$65();
                            Search module_1796C228 = module_1796C2;
                            module_1796C2.method42 = new Timer();
                            Search module_1796C229 = module_1796C2;
                            module_1796C2.invoke82 = new ConcurrentHashMap();
                            ((field337)((Object)module_1796C2)).invoke36 = 3 ^ 3;
                            field337.invoke106 = (field337)((Object)module_1796C2);
                            long unused30 = 0x38BA13FDFA2BDE90L ^ l;
                            Search module_1796C230 = module_1796C2;
                            Search.e("h", (Object)Search.e("h", (Object)field479.field381, (long)-5723370536229607210L, (long)l), (Object)module_1796C230, (Object)CommandProcessingSink.$("blocks"), () -> {
                                long l = a ^ 0x90312A70278L;
                                Search module_1796C2 = arrayList;
                                ArrayList arrayList = new ArrayList();
                                module_1796C2.decrypt3((object2, class_2652, n) -> {
                                    long l = a ^ 0x4E38E1EA3030L;
                                    List list = arrayList;
                                    arrayList = object2;
                                    object2 = list;
                                    object2.add(arrayList);
                                });
                                return arrayList;
                            }, (long)-5698145177921534146L, (long)l);
                            string = string2;
                            Setting[] settingArray = new Setting[7];
                            settingArray[5 >> 3] = ((field337)((Object)module_1796C2)).invoke22;
                            settingArray[2 ^ 3] = ((field337)((Object)module_1796C2)).field621;
                            settingArray[2] = ((field337)((Object)module_1796C2)).field62;
                            settingArray[3] = ((field337)((Object)module_1796C2)).method15;
                            settingArray[4] = ((field337)((Object)module_1796C2)).field498;
                            settingArray[5] = ((field337)((Object)module_1796C2)).field274;
                            settingArray[6] = ((field337)((Object)module_1796C2)).field133;
                            Search.e("h", (Object)((field337)((Object)module_1796C2)).string3, (Object)settingArray, (long)-5714895365013606140L, (long)l);
                            Setting[] settingArray2 = new Setting[3];
                            settingArray2[2 & 5] = ((field337)((Object)module_1796C2)).string145;
                            settingArray2[5 >> 2] = ((field337)((Object)module_1796C2)).field198;
                            settingArray2[2] = ((field337)((Object)module_1796C2)).field318;
                            Search.e("h", (Object)((field337)((Object)module_1796C2)).field201, (Object)settingArray2, (long)-5714895365013606140L, (long)l);
                            Setting[] settingArray3 = new Setting[3];
                            settingArray3[5 >> 3] = ((field337)((Object)module_1796C2)).field553;
                            settingArray3[3 >> 1] = ((field337)((Object)module_1796C2)).string60;
                            settingArray3[2] = ((field337)((Object)module_1796C2)).field449;
                            Search.e("h", (Object)((field337)((Object)module_1796C2)).field622, (Object)settingArray3, (long)-5714895365013606140L, (long)l);
                            Setting[] settingArray4 = new Setting[5 >> 2];
                            settingArray4[2 & 5] = ((field337)((Object)module_1796C2)).field325;
                            Search.e("h", (Object)((field337)((Object)module_1796C2)).field354, (Object)settingArray4, (long)-5714895365013606140L, (long)l);
                            Setting[] settingArray5 = new Setting[2];
                            settingArray5[3 ^ 3] = ((field337)((Object)module_1796C2)).y;
                            settingArray5[3 & 5] = ((field337)((Object)module_1796C2)).field354;
                            Search.e("h", (Object)((field337)((Object)module_1796C2)).m, (Object)settingArray5, (long)-5714895365013606140L, (long)l);
                            Setting[] settingArray6 = new Setting[4];
                            settingArray6[3 & 4] = ((field337)((Object)module_1796C2)).m;
                            settingArray6[3 >> 1] = ((field337)((Object)module_1796C2)).field279;
                            settingArray6[2] = ((field337)((Object)module_1796C2)).field552;
                            settingArray6[3] = ((field337)((Object)module_1796C2)).field569;
                            Search.e("h", (Object)((field337)((Object)module_1796C2)).decode3, (Object)settingArray6, (long)-5714895365013606140L, (long)l);
                            Setting[] settingArray7 = new Setting[5];
                            settingArray7[5 >> 3] = ((field337)((Object)module_1796C2)).string3;
                            settingArray7[3 & 5] = ((field337)((Object)module_1796C2)).field201;
                            settingArray7[2] = ((field337)((Object)module_1796C2)).field622;
                            settingArray7[3] = ((field337)((Object)module_1796C2)).decode3;
                            settingArray7[4] = ((field337)((Object)module_1796C2)).field245;
                            Search.e("h", (Object)module_1796C2, (Object)settingArray7, (long)-5728047819619636546L, (long)l);
                            Search.e("h", (Object)Search.e("h", (Object)field479.field381, (long)-5714853062341791732L, (long)l), (Object)((field337)((Object)module_1796C2)).field411, (long)-5723059690632682134L, (long)l);
                            object5 = object3 = new Rusherhack$21();
                            try {
                                try {
                                    if (string == null) break block24;
                                    if (!((File)((Object)Search.e("h", (Object)object5, (long)-5697918545123432308L, (long)l))).exists()) break block25;
                                }
                                catch (class_151 class_1512) {
                                    throw field337.a(class_1512);
                                }
                                Rusherhack$21 c_1ED2EC = object3;
                                object5 = c_1ED2EC;
                                Search.e("h", (Object)c_1ED2EC, (Object)c_1ED2EC, (long)-5720203985852771522L, (long)l);
                            }
                            catch (class_151 class_1513) {
                                throw field337.a(class_1513);
                            }
                        }
                        Object object6 = object2 = Search.e("h", (Object)object5, (long)-5700730942722559180L, (long)l).iterator();
                        while (object6.hasNext()) {
                            Object object7 = (Rusherhack$87)object2.next();
                            try {
                                if (string != null) {
                                    object6 = object2;
                                    Object object8 = object7;
                                    Search.e("h", (Object)((field337)((Object)module_1796C2)).string3, (Object)Search.e("\u00eb", (Object)object8, (long)-5726414568625806774L, (long)l), (int)Search.e("\u00eb", (Object)object8, (long)-5698440969359926156L, (long)l), (long)-5723478856748201664L, (long)l);
                                    continue;
                                }
                                break block25;
                            }
                            catch (class_151 class_1514) {
                                throw field337.a(class_1514);
                            }
                        }
                        Search.e("h", (Object)Search.e("h", (Object)Search.e("h", (Object)field479.field381, (long)-5727862994887259173L, (long)l), (long)-5719577313420694627L, (long)l), (Object)((field337)((Object)module_1796C2)).string3, (long)-5727086977311323322L, (long)l);
                    }
                    object4 = object2 = new Rusherhack$66();
                    try {
                        try {
                            if (string == null) break block26;
                            if (!((File)((Object)Search.e("h", (Object)object4, (long)-5697918545123432308L, (long)l))).exists()) break block27;
                        }
                        catch (class_151 class_1515) {
                            throw field337.a(class_1515);
                        }
                        Object object9 = object2;
                        object4 = object9;
                        Search.e("h", (Object)object9, (Object)object9, (long)-5720203985852771522L, (long)l);
                    }
                    catch (class_151 class_1516) {
                        throw field337.a(class_1516);
                    }
                }
                Object object10 = object7 = Search.e("h", (Object)object4, (long)-5700730942722559180L, (long)l).iterator();
                while (object10.hasNext()) {
                    object3 = (Rusherhack$63)object7.next();
                    try {
                        if (string != null) {
                            object10 = object7;
                            Object object11 = object3;
                            Search.e("h", (Object)((field337)((Object)module_1796C2)).field201, (Object)Search.e("\u00eb", (Object)object11, (long)-5721050102960933492L, (long)l), (int)Search.e("\u00eb", (Object)object11, (long)-5728160617164063180L, (long)l), (long)-5721616956903988949L, (long)l);
                            continue;
                        }
                        break block27;
                    }
                    catch (class_151 class_1517) {
                        throw field337.a(class_1517);
                    }
                }
                Search.e("h", (Object)Search.e("h", (Object)Search.e("h", (Object)field479.field381, (long)-5727862994887259173L, (long)l), (long)-5719577313420694627L, (long)l), (Object)((field337)((Object)module_1796C2)).field201, (long)-5727086977311323322L, (long)l);
            }
            object = object7 = new Rusherhack$3();
            try {
                try {
                    if (string == null) break block28;
                    if (!((File)((Object)Search.e("h", (Object)object, (long)-5697918545123432308L, (long)l))).exists()) return;
                }
                catch (class_151 class_1518) {
                    throw field337.a(class_1518);
                }
                Object object12 = object7;
                object = object12;
                Search.e("h", (Object)object12, (Object)object12, (long)-5720203985852771522L, (long)l);
            }
            catch (class_151 class_1519) {
                throw field337.a(class_1519);
            }
        }
        Object object13 = object3 = Search.e("h", (Object)object, (long)-5700730942722559180L, (long)l).iterator();
        while (object13.hasNext()) {
            object2 = (Rusherhack$79)object3.next();
            try {
                if (string == null) return;
                object13 = object3;
                Object object14 = object2;
                Search.e("h", (Object)((field337)((Object)module_1796C2)).field622, (Object)Search.e("\u00eb", (Object)object14, (long)-5724730344961824709L, (long)l), (int)Search.e("\u00eb", (Object)object14, (long)-5728136542160778032L, (long)l), (long)-5700601017456164195L, (long)l);
            }
            catch (class_151 class_15110) {
                throw field337.a(class_15110);
            }
        }
        Search.e("h", (Object)Search.e("h", (Object)Search.e("h", (Object)field479.field381, (long)-5727862994887259173L, (long)l), (long)-5719577313420694627L, (long)l), (Object)((field337)((Object)module_1796C2)).field622, (long)-5727086977311323322L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    private boolean field542(class_2338 var1_1, class_2248 var2_2) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    private void string160(BiConsumer<class_1297, Integer> var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: CONTINUE without a while class org.benf.cfr.reader.bytecode.analysis.parse.statement.AssignmentSimple
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getTargetStartBlock(GotoStatement.java:102)
         *     at org.benf.cfr.reader.bytecode.analysis.parse.statement.GotoStatement.getStructuredStatement(GotoStatement.java:116)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.getStructuredStatementPlaceHolder(Op03SimpleStatement.java:550)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:727)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    private /* synthetic */ void lambda$onRender3D$4(IRenderer3D iRenderer3D, float f, class_1297 class_12972, Integer object) {
        long l = a ^ 0x756AB2DE5450L;
        Search module_1796C2 = object2;
        Object object2 = object;
        object = module_1796C2;
        Search.e("h", (Object)iRenderer3D, (Object)class_12972, (float)f, (boolean)((Boolean)((Search)object).y.getValue()), (boolean)((Boolean)((Search)object).field354.getValue()), (int)((Integer)object2), (long)-4946827259753549980L, (long)l);
    }

    @Override
    public void onEnable() {
        long l = a ^ 0x2AF567302C36L;
        this.invoke82.clear();
        ((GlobalsImpl5)((Object)Search.e("h", (Object)field479.field381, (long)-4368285559579212836L, (long)l))).reloadChunks();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int string66(class_2248 object) {
        int n;
        Object object2;
        String string;
        block96: {
            block97: {
                Object object3;
                block94: {
                    class_2248 class_22482;
                    block93: {
                        block91: {
                            block90: {
                                block88: {
                                    long l;
                                    block87: {
                                        block85: {
                                            block84: {
                                                block82: {
                                                    block80: {
                                                        block79: {
                                                            block78: {
                                                                block76: {
                                                                    block77: {
                                                                        l = a ^ 0x3D819ED6D2C3L;
                                                                        string = Search.field608();
                                                                        Search module_1796C2 = object4;
                                                                        Object object4 = object;
                                                                        object = module_1796C2;
                                                                        try {
                                                                            int n2;
                                                                            block75: {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            n2 = object4 instanceof class_2336;
                                                                                            if (string == null) return n2;
                                                                                            if (n2 != 0) break block75;
                                                                                        }
                                                                                        catch (class_151 class_1512) {
                                                                                            throw Search.a(class_1512);
                                                                                        }
                                                                                        object3 = object4;
                                                                                        class_22482 = class_2246.field_10316;
                                                                                        if (string == null) break block76;
                                                                                    }
                                                                                    catch (class_151 class_1513) {
                                                                                        throw Search.a(class_1513);
                                                                                    }
                                                                                    if (object3 != class_22482) break block77;
                                                                                }
                                                                                catch (class_151 class_1514) {
                                                                                    throw Search.a(class_1514);
                                                                                }
                                                                            }
                                                                            n2 = new Color((int)8323327).getRGB();
                                                                            return n2;
                                                                        }
                                                                        catch (class_151 class_1515) {
                                                                            throw Search.a(class_1515);
                                                                        }
                                                                    }
                                                                    object3 = object4;
                                                                    class_22482 = class_2246.field_10327;
                                                                }
                                                                try {
                                                                    try {
                                                                        if (string == null) break block78;
                                                                        if (object3 == class_22482) return Color.CYAN.getRGB();
                                                                    }
                                                                    catch (class_151 class_1516) {
                                                                        throw Search.a(class_1516);
                                                                    }
                                                                    object3 = object4;
                                                                    class_22482 = class_2246.field_10442;
                                                                }
                                                                catch (class_151 class_1517) {
                                                                    throw Search.a(class_1517);
                                                                }
                                                            }
                                                            try {
                                                                try {
                                                                    if (string == null) break block79;
                                                                    if (object3 == class_22482) return Color.CYAN.getRGB();
                                                                }
                                                                catch (class_151 class_1518) {
                                                                    throw Search.a(class_1518);
                                                                }
                                                                object3 = object4;
                                                                class_22482 = class_2246.field_10201;
                                                            }
                                                            catch (class_151 class_1519) {
                                                                throw Search.a(class_1519);
                                                            }
                                                        }
                                                        try {
                                                            try {
                                                                if (string == null) break block80;
                                                                if (object3 == class_22482) {
                                                                    return Color.CYAN.getRGB();
                                                                }
                                                            }
                                                            catch (class_151 class_15110) {
                                                                throw Search.a(class_15110);
                                                            }
                                                        }
                                                        catch (class_151 class_15111) {
                                                            throw Search.a(class_15111);
                                                        }
                                                        object3 = object4;
                                                        class_22482 = class_2246.field_10540;
                                                    }
                                                    try {
                                                        try {
                                                            if (string == null) break block82;
                                                            if (object3 == class_22482) {
                                                                return (int)3151695;
                                                            }
                                                        }
                                                        catch (class_151 class_15112) {
                                                            throw Search.a(class_15112);
                                                        }
                                                    }
                                                    catch (class_151 class_15113) {
                                                        throw Search.a(class_15113);
                                                    }
                                                    object3 = object4;
                                                    class_22482 = class_2246.field_10013;
                                                }
                                                try {
                                                    try {
                                                        if (string == null) break block84;
                                                        if (object3 == class_22482) return Color.GREEN.getRGB();
                                                    }
                                                    catch (class_151 class_15114) {
                                                        throw Search.a(class_15114);
                                                    }
                                                    object3 = object4;
                                                    class_22482 = class_2246.field_10234;
                                                }
                                                catch (class_151 class_15115) {
                                                    throw Search.a(class_15115);
                                                }
                                            }
                                            try {
                                                try {
                                                    if (string == null) break block85;
                                                    if (object3 == class_22482) {
                                                        return Color.GREEN.getRGB();
                                                    }
                                                }
                                                catch (class_151 class_15116) {
                                                    throw Search.a(class_15116);
                                                }
                                            }
                                            catch (class_151 class_15117) {
                                                throw Search.a(class_15117);
                                            }
                                            object3 = object4;
                                            class_22482 = class_2246.field_10418;
                                        }
                                        try {
                                            try {
                                                if (string == null) break block87;
                                                if (object3 == class_22482) return (int)8485743;
                                            }
                                            catch (class_151 class_15118) {
                                                throw Search.a(class_15118);
                                            }
                                            object3 = object4;
                                            class_22482 = class_2246.field_10381;
                                        }
                                        catch (class_151 class_15119) {
                                            throw Search.a(class_15119);
                                        }
                                    }
                                    try {
                                        try {
                                            if (string == null) break block88;
                                            if (object3 == class_22482) {
                                                return (int)8485743;
                                            }
                                        }
                                        catch (class_151 class_15120) {
                                            throw Search.a(class_15120);
                                        }
                                    }
                                    catch (class_151 class_15121) {
                                        throw Search.a(class_15121);
                                    }
                                    object3 = object4;
                                    class_22482 = class_2246.field_10571;
                                }
                                try {
                                    try {
                                        if (string == null) break block90;
                                        if (object3 == class_22482) return Color.YELLOW.getRGB();
                                    }
                                    catch (class_151 class_15122) {
                                        throw Search.a(class_15122);
                                    }
                                    object3 = object4;
                                    class_22482 = class_2246.field_10205;
                                }
                                catch (class_151 class_15123) {
                                    throw Search.a(class_15123);
                                }
                            }
                            try {
                                try {
                                    if (string == null) break block91;
                                    if (object3 == class_22482) {
                                        return Color.YELLOW.getRGB();
                                    }
                                }
                                catch (class_151 class_15124) {
                                    throw Search.a(class_15124);
                                }
                            }
                            catch (class_151 class_15125) {
                                throw Search.a(class_15125);
                            }
                            object3 = object4;
                            class_22482 = class_2246.field_10090;
                        }
                        try {
                            try {
                                try {
                                    if (string == null) break block93;
                                    if (object3 == class_22482) return Color.BLUE.getRGB();
                                }
                                catch (class_151 class_15126) {
                                    throw Search.a(class_15126);
                                }
                                object3 = object4;
                                if (string == null) break block94;
                            }
                            catch (class_151 class_15127) {
                                throw Search.a(class_15127);
                            }
                            class_22482 = class_2246.field_10441;
                        }
                        catch (class_151 class_15128) {
                            throw Search.a(class_15128);
                        }
                    }
                    try {
                        if (object3 == class_22482) {
                            return Color.BLUE.getRGB();
                        }
                    }
                    catch (class_151 class_15129) {
                        throw Search.a(class_15129);
                    }
                    object3 = object4;
                }
                try {
                    int n3;
                    block95: {
                        try {
                            try {
                                try {
                                    n3 = object3 instanceof class_2449;
                                    if (string == null) return n3;
                                    if (n3 != 0) break block95;
                                }
                                catch (class_151 class_15130) {
                                    throw Search.a(class_15130);
                                }
                                object2 = object4;
                                if (string == null) break block96;
                            }
                            catch (class_151 class_15131) {
                                throw Search.a(class_15131);
                            }
                            if (object2 != class_2246.field_10002) break block97;
                        }
                        catch (class_151 class_15132) {
                            throw Search.a(class_15132);
                        }
                    }
                    n3 = Color.RED.getRGB();
                    return n3;
                }
                catch (class_151 class_15133) {
                    throw Search.a(class_15133);
                }
            }
            object2 = object4;
        }
        try {
            try {
                n = ((class_4970)object2).method_26403().field_16011;
                if (string == null) return n;
                if (n > 0) {
                    return ((class_4970)object4).method_26403().field_16011;
                }
            }
            catch (class_151 class_15134) {
                throw Search.a(class_15134);
            }
        }
        catch (class_151 class_15135) {
            throw Search.a(class_15135);
        }
        n = ((Search)object).field569.getValueRGB();
        return n;
    }

    @Subscribe
    private void invoke97(EventEntity$Add object) {
        long l = a ^ 0x9B8902E8ACFL;
        Search module_1796C2 = object2;
        Object object2 = object;
        object = module_1796C2;
        object2 = ((EventEntity)object2).getEntity();
        RusherHackAPI.schedule(() -> ((Search)object).lambda$onEntityAdd$7((class_1297)object2));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field34(EventRender3D object) {
        block40: {
            block45: {
                Object object2;
                float f;
                block43: {
                    boolean bl;
                    String string;
                    block41: {
                        block42: {
                            block39: {
                                class_4587 class_45872;
                                block32: {
                                    block33: {
                                        block38: {
                                            Object object3;
                                            block36: {
                                                boolean bl2;
                                                block34: {
                                                    block35: {
                                                        long l = a ^ 0x38AD9585B7C8L;
                                                        Search module_1796C2 = object4;
                                                        Object object4 = object;
                                                        object = module_1796C2;
                                                        Object object5 = object4;
                                                        object4 = ((EventRender3D)object5).getRenderer();
                                                        class_45872 = ((EventRender3D)object5).getMatrixStack();
                                                        f = ((EventRender)object5).getPartialTicks();
                                                        string = Search.field608();
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        bl = (Boolean)((Search)object).m.getValue();
                                                                        if (string == null) break block32;
                                                                        if (!bl) break block33;
                                                                    }
                                                                    catch (class_151 class_1512) {
                                                                        throw Search.a(class_1512);
                                                                    }
                                                                    Object object6 = object4;
                                                                    object6.begin(class_45872);
                                                                    object6.setLineWidth(((Float)((Search)object).field325.getValue()).floatValue());
                                                                    bl2 = ((Search)object).string3.isToggled();
                                                                    if (string == null) break block34;
                                                                }
                                                                catch (class_151 class_1513) {
                                                                    throw Search.a(class_1513);
                                                                }
                                                                if (!bl2) break block35;
                                                            }
                                                            catch (class_151 class_1514) {
                                                                throw Search.a(class_1514);
                                                            }
                                                            Object object7 = object;
                                                            ((Search)object7).decrypt3((arg_0, arg_1, arg_2) -> ((Search)object7).lambda$onRender3D$3((IRenderer3D)object4, arg_0, arg_1, arg_2));
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw Search.a(class_1515);
                                                        }
                                                    }
                                                    try {
                                                        object3 = object;
                                                        if (string == null) break block36;
                                                        bl2 = ((Search)object3).field201.isToggled();
                                                    }
                                                    catch (class_151 class_1516) {
                                                        throw Search.a(class_1516);
                                                    }
                                                }
                                                try {
                                                    block37: {
                                                        try {
                                                            try {
                                                                if (bl2) break block37;
                                                                object3 = object;
                                                                if (string == null) break block36;
                                                            }
                                                            catch (class_151 class_1517) {
                                                                throw Search.a(class_1517);
                                                            }
                                                            if (!((Search)object3).field622.isToggled()) break block38;
                                                        }
                                                        catch (class_151 class_1518) {
                                                            throw Search.a(class_1518);
                                                        }
                                                    }
                                                    object3 = object;
                                                }
                                                catch (class_151 class_1519) {
                                                    throw Search.a(class_1519);
                                                }
                                            }
                                            ((Search)object3).string160((arg_0, arg_1) -> ((Search)object3).lambda$onRender3D$4((IRenderer3D)object4, f, arg_0, arg_1));
                                        }
                                        object4.end();
                                    }
                                    bl = (Boolean)((Search)object).field279.getValue();
                                }
                                try {
                                    try {
                                        if (string == null) break block39;
                                        if (!bl) break block40;
                                    }
                                    catch (class_151 class_15110) {
                                        throw Search.a(class_15110);
                                    }
                                    RenderSystem.backupProjectionMatrix();
                                    Tracers.field606();
                                    object4.begin(class_45872);
                                    bl = ((Search)object).string3.isToggled();
                                }
                                catch (class_151 class_15111) {
                                    throw Search.a(class_15111);
                                }
                            }
                            try {
                                try {
                                    if (string == null) break block41;
                                    if (!bl) break block42;
                                }
                                catch (class_151 class_15112) {
                                    throw Search.a(class_15112);
                                }
                                ((Search)object).decrypt3((arg_0, arg_1, arg_2) -> Search.lambda$onRender3D$5((IRenderer3D)object4, arg_0, arg_1, arg_2));
                            }
                            catch (class_151 class_15113) {
                                throw Search.a(class_15113);
                            }
                        }
                        try {
                            object2 = object;
                            if (string == null) break block43;
                            bl = ((Search)object2).field201.isToggled();
                        }
                        catch (class_151 class_15114) {
                            throw Search.a(class_15114);
                        }
                    }
                    try {
                        block44: {
                            try {
                                try {
                                    if (bl) break block44;
                                    object2 = object;
                                    if (string == null) break block43;
                                }
                                catch (class_151 class_15115) {
                                    throw Search.a(class_15115);
                                }
                                if (!((Search)object2).field622.isToggled()) break block45;
                            }
                            catch (class_151 class_15116) {
                                throw Search.a(class_15116);
                            }
                        }
                        object2 = object;
                    }
                    catch (class_151 class_15117) {
                        throw Search.a(class_15117);
                    }
                }
                ((Search)object2).string160((arg_0, arg_1) -> Search.lambda$onRender3D$6(f, (IRenderer3D)object4, arg_0, arg_1));
            }
            object4.end();
            RenderSystem.restoreProjectionMatrix();
        }
    }

    @Subscribe(stage=Stage.POST)
    private void field44(EventUpdate object) {
        block25: {
            block24: {
                Object object3;
                boolean bl;
                long l;
                block22: {
                    String string;
                    block23: {
                        List<class_2818> list;
                        block21: {
                            block20: {
                                l = a ^ 0x7C6BD620904EL;
                                string = Search.field608();
                                Search module_1796C2 = list;
                                list = object;
                                object = module_1796C2;
                                try {
                                    try {
                                        if (string == null) break block20;
                                        if (Search.e("\u00eb", (Object)Globals.mc, (long)9166296257397795287L, (long)l) == null) {
                                        }
                                        break block21;
                                    }
                                    catch (class_151 class_1512) {
                                        throw Search.a(class_1512);
                                    }
                                    ((Search)object).invoke82.clear();
                                }
                                catch (class_151 class_1513) {
                                    throw Search.a(class_1513);
                                }
                            }
                            return;
                        }
                        list = WorldUtils.getChunks();
                        try {
                            try {
                                try {
                                    try {
                                        ((Search)object).invoke82.keySet().removeIf(object2 -> {
                                            boolean bl;
                                            block11: {
                                                block12: {
                                                    boolean bl2;
                                                    block9: {
                                                        long l = a ^ 0x21683406BA80L;
                                                        String string = Search.field608();
                                                        List list = list;
                                                        list = object2;
                                                        object2 = list;
                                                        Object object3 = list;
                                                        list = Globals.mc.field_1687.method_8497(((class_1923)object3).field_9181, ((class_1923)object3).field_9180);
                                                        try {
                                                            block10: {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            bl2 = ((class_2818)((Object)list)).method_12223();
                                                                            if (string == null) break block9;
                                                                            if (!bl2) {
                                                                            }
                                                                            break block10;
                                                                        }
                                                                        catch (class_151 class_1512) {
                                                                            throw Search.a(class_1512);
                                                                        }
                                                                        bl = object2.contains(list);
                                                                        if (string == null) break block11;
                                                                    }
                                                                    catch (class_151 class_1513) {
                                                                        throw Search.a(class_1513);
                                                                    }
                                                                    if (bl) break block12;
                                                                }
                                                                catch (class_151 class_1514) {
                                                                    throw Search.a(class_1514);
                                                                }
                                                            }
                                                            bl2 = true;
                                                        }
                                                        catch (class_151 class_1515) {
                                                            throw Search.a(class_1515);
                                                        }
                                                    }
                                                    return bl2;
                                                }
                                                bl = false;
                                            }
                                            return bl;
                                        });
                                        bl = ((Search)object).string3.isToggled();
                                        if (string == null) break block22;
                                        if (bl) {
                                        }
                                        break block23;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Search.a(class_1514);
                                    }
                                    bl = ((Search)object).method42.passed(TimeUnit.SECONDS.toMillis(j));
                                    if (string == null) break block22;
                                }
                                catch (class_151 class_1515) {
                                    throw Search.a(class_1515);
                                }
                                if (bl) {
                                }
                                break block23;
                            }
                            catch (class_151 class_1516) {
                                throw Search.a(class_1516);
                            }
                            ((GlobalsImpl5)((Object)Search.e("h", (Object)field479.field381, (long)9158331473659477924L, (long)l))).reloadChunks();
                            ((Search)object).method42.reset();
                        }
                        catch (class_151 class_1517) {
                            throw Search.a(class_1517);
                        }
                    }
                    try {
                        object3 = object;
                        if (string == null) break block24;
                        bl = ((Search)object3).invoke36;
                    }
                    catch (class_151 class_1518) {
                        throw Search.a(class_1518);
                    }
                }
                try {
                    if (bl) {
                        Search.e("h", (Object)Search.e("\u00eb", (Object)Globals.mc, (long)9168409138638207161L, (long)l), (Object)Search.e("T", (long)9172453327717294512L, (long)l), (float)1.0f, (float)1.0f, (long)9161416362735874414L, (long)l);
                        object3 = object;
                    }
                    break block25;
                }
                catch (class_151 class_1519) {
                    throw Search.a(class_1519);
                }
            }
            ((Search)object3).invoke36 = 3 ^ 3;
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private /* synthetic */ void lambda$onEntityAdd$7(class_1297 var1_2) {
        block81: {
            block96: {
                block92: {
                    block93: {
                        block95: {
                            block94: {
                                block90: {
                                    block91: {
                                        block88: {
                                            block89: {
                                                block86: {
                                                    block87: {
                                                        block84: {
                                                            block85: {
                                                                block82: {
                                                                    block83: {
                                                                        block79: {
                                                                            block80: {
                                                                                block77: {
                                                                                    block78: {
                                                                                        block75: {
                                                                                            block76: {
                                                                                                var2_3 = Search.a ^ 131397054422496L;
                                                                                                var4_4 = Search.field608();
                                                                                                var6_5 = this;
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                v0 = var6_5.field201.isToggled();
                                                                                                                if (var4_4 == null) break block75;
                                                                                                                if (v0 != 0) {
                                                                                                                }
                                                                                                                break block76;
                                                                                                            }
                                                                                                            catch (class_151 v1) {
                                                                                                                throw Search.a(v1);
                                                                                                            }
                                                                                                            v0 = var6_5.field201.contains(var1_2.method_5864());
                                                                                                            if (var4_4 == null) break block75;
                                                                                                        }
                                                                                                        catch (class_151 v2) {
                                                                                                            throw Search.a(v2);
                                                                                                        }
                                                                                                        if (v0 == 0) break block76;
                                                                                                    }
                                                                                                    catch (class_151 v3) {
                                                                                                        throw Search.a(v3);
                                                                                                    }
                                                                                                    v0 = 4 ^ 5;
                                                                                                    break block75;
                                                                                                }
                                                                                                catch (class_151 v4) {
                                                                                                    throw Search.a(v4);
                                                                                                }
                                                                                            }
                                                                                            v0 = 0;
                                                                                        }
                                                                                        var5_6 = v0;
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    v5 = var6_5.field622.isToggled();
                                                                                                    if (var4_4 == null) break block77;
                                                                                                    if (v5 == 0) break block78;
                                                                                                }
                                                                                                catch (class_151 v6) {
                                                                                                    throw Search.a(v6);
                                                                                                }
                                                                                                v5 = var1_2 instanceof class_1542;
                                                                                                if (var4_4 == null) break block77;
                                                                                            }
                                                                                            catch (class_151 v7) {
                                                                                                throw Search.a(v7);
                                                                                            }
                                                                                            if (v5 == 0) break block78;
                                                                                        }
                                                                                        catch (class_151 v8) {
                                                                                            throw Search.a(v8);
                                                                                        }
                                                                                        var7_7 = (class_1542)var1_2;
                                                                                        try {
                                                                                            try {
                                                                                                v5 = var6_5.field622.contains(var7_7.method_6983().method_7909());
                                                                                                if (var4_4 == null) break block77;
                                                                                                if (v5 == 0) break block78;
                                                                                            }
                                                                                            catch (class_151 v9) {
                                                                                                throw Search.a(v9);
                                                                                            }
                                                                                            v5 = 3 >> 1;
                                                                                            break block77;
                                                                                        }
                                                                                        catch (class_151 v10) {
                                                                                            throw Search.a(v10);
                                                                                        }
                                                                                    }
                                                                                    v5 = 0;
                                                                                }
                                                                                var0_1 = v5;
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            v11 = var5_6;
                                                                                            if (var4_4 == null) break block79;
                                                                                            if (v11 != 0) break block80;
                                                                                        }
                                                                                        catch (class_151 v12) {
                                                                                            throw Search.a(v12);
                                                                                        }
                                                                                        v11 = var0_1;
                                                                                        if (var4_4 == null) break block79;
                                                                                    }
                                                                                    catch (class_151 v13) {
                                                                                        throw Search.a(v13);
                                                                                    }
                                                                                    if (v11 == 0) break block81;
                                                                                }
                                                                                catch (class_151 v14) {
                                                                                    throw Search.a(v14);
                                                                                }
                                                                            }
                                                                            v11 = var5_6;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (var4_4 == null) break block82;
                                                                                        if (v11 != 0) {
                                                                                        }
                                                                                        break block83;
                                                                                    }
                                                                                    catch (class_151 v15) {
                                                                                        throw Search.a(v15);
                                                                                    }
                                                                                    v11 = (int)((Boolean)var6_5.field198.getValue()).booleanValue();
                                                                                    if (var4_4 == null) break block82;
                                                                                }
                                                                                catch (class_151 v16) {
                                                                                    throw Search.a(v16);
                                                                                }
                                                                                if (v11 == 0) break block83;
                                                                            }
                                                                            catch (class_151 v17) {
                                                                                throw Search.a(v17);
                                                                            }
                                                                            v11 = 2 ^ 3;
                                                                            break block82;
                                                                        }
                                                                        catch (class_151 v18) {
                                                                            throw Search.a(v18);
                                                                        }
                                                                    }
                                                                    v11 = 0;
                                                                }
                                                                var7_8 = v11;
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                v19 = var5_6;
                                                                                if (var4_4 == null) break block84;
                                                                                if (v19 != 0) {
                                                                                }
                                                                                break block85;
                                                                            }
                                                                            catch (class_151 v20) {
                                                                                throw Search.a(v20);
                                                                            }
                                                                            v19 = (int)((Boolean)var6_5.field318.getValue()).booleanValue();
                                                                            if (var4_4 == null) break block84;
                                                                        }
                                                                        catch (class_151 v21) {
                                                                            throw Search.a(v21);
                                                                        }
                                                                        if (v19 == 0) break block85;
                                                                    }
                                                                    catch (class_151 v22) {
                                                                        throw Search.a(v22);
                                                                    }
                                                                    v19 = 5 >> 2;
                                                                    break block84;
                                                                }
                                                                catch (class_151 v23) {
                                                                    throw Search.a(v23);
                                                                }
                                                            }
                                                            v19 = 0;
                                                        }
                                                        var5_6 = v19;
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        v24 = var0_1;
                                                                        if (var4_4 == null) break block86;
                                                                        if (v24 != 0) {
                                                                        }
                                                                        break block87;
                                                                    }
                                                                    catch (class_151 v25) {
                                                                        throw Search.a(v25);
                                                                    }
                                                                    v24 = (int)((Boolean)var6_5.string60.getValue()).booleanValue();
                                                                    if (var4_4 == null) break block86;
                                                                }
                                                                catch (class_151 v26) {
                                                                    throw Search.a(v26);
                                                                }
                                                                if (v24 == 0) break block87;
                                                            }
                                                            catch (class_151 v27) {
                                                                throw Search.a(v27);
                                                            }
                                                            v24 = 5 >> 2;
                                                            break block86;
                                                        }
                                                        catch (class_151 v28) {
                                                            throw Search.a(v28);
                                                        }
                                                    }
                                                    v24 = 0;
                                                }
                                                var8_9 = v24;
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                v29 = var0_1;
                                                                if (var4_4 == null) break block88;
                                                                if (v29 != 0) {
                                                                }
                                                                break block89;
                                                            }
                                                            catch (class_151 v30) {
                                                                throw Search.a(v30);
                                                            }
                                                            v29 = (int)((Boolean)var6_5.field449.getValue()).booleanValue();
                                                            if (var4_4 == null) break block88;
                                                        }
                                                        catch (class_151 v31) {
                                                            throw Search.a(v31);
                                                        }
                                                        if (v29 == 0) break block89;
                                                    }
                                                    catch (class_151 v32) {
                                                        throw Search.a(v32);
                                                    }
                                                    v29 = 3 & 5;
                                                    break block88;
                                                }
                                                catch (class_151 v33) {
                                                    throw Search.a(v33);
                                                }
                                            }
                                            v29 = 0;
                                        }
                                        var0_1 = v29;
                                        try {
                                            try {
                                                try {
                                                    v34 = var7_8;
                                                    if (var4_4 == null) break block90;
                                                    if (v34 != 0) break block91;
                                                }
                                                catch (class_151 v35) {
                                                    throw Search.a(v35);
                                                }
                                                v36 = var8_9;
                                                if (var4_4 == null) break block92;
                                            }
                                            catch (class_151 v37) {
                                                throw Search.a(v37);
                                            }
                                            if (v36 == 0) break block93;
                                        }
                                        catch (class_151 v38) {
                                            throw Search.a(v38);
                                        }
                                    }
                                    v34 = var8_9;
                                }
                                try {
                                    if (v34 == 0) break block94;
                                    v39 = "item ";
                                    v40 = var1_2;
                                    break block95;
                                }
                                catch (class_151 v41) {
                                    throw Search.a(v41);
                                }
                            }
                            v39 = "entity ";
                            v40 = var1_2;
                        }
                        var9_10 = EntityUtils.getNameForEntity(v40);
                        var10_11 = v39;
                        ChatUtils.print("Search has found " + var10_11 + var9_10);
                    }
                    v36 = var5_6;
                }
                try {
                    if (var4_4 == null) break block96;
                    if (v36 == 0) {
                    }
;
                }
                catch (class_151 v42) {
                    throw Search.a(v42);
                }
                v36 = var0_1;
            }
            try {
                if (v36 == 0) break block81;
lbl377:
                // 2 sources

                var6_5.invoke36 = 3 >> 1;
            }
            catch (class_151 v43) {
                throw Search.a(v43);
            }
        }
    }

    @Override
    public void onDisable() {

    }
    public static void field418(String string) {
        field57 = string;
    }

    public static String field608() {
        return field57;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x102B;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Search", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            Search.c[n2] = Search.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Search.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Search" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x2D67;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])i.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Search", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Search.g[n2] = n3;
        }
        return g[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Search.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Search" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Search.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 12;
            case 1 -> 47;
            case 2 -> 29;
            case 3 -> 62;
            case 4 -> 48;
            case 5 -> 17;
            case 6 -> 0;
            case 7 -> 22;
            case 8 -> 2;
            case 9 -> 21;
            case 10 -> 7;
            case 11 -> 61;
            case 12 -> 43;
            case 13 -> 5;
            case 14 -> 23;
            case 15 -> 33;
            case 16 -> 35;
            case 17 -> 4;
            case 18 -> 46;
            case 19 -> 37;
            case 20 -> 24;
            case 21 -> 58;
            case 22 -> 34;
            case 23 -> 13;
            case 24 -> 31;
            case 25 -> 36;
            case 26 -> 9;
            case 27 -> 11;
            case 28 -> 20;
            case 29 -> 57;
            case 30 -> 8;
            case 31 -> 59;
            case 32 -> 38;
            case 33 -> 30;
            case 34 -> 10;
            case 35 -> 42;
            case 36 -> 27;
            case 37 -> 44;
            case 38 -> 18;
            case 39 -> 25;
            case 40 -> 32;
            case 41 -> 60;
            case 42 -> 39;
            case 43 -> 53;
            case 44 -> 16;
            case 45 -> 63;
            case 46 -> 45;
            case 47 -> 6;
            case 48 -> 41;
            case 49 -> 52;
            case 50 -> 50;
            case 51 -> 15;
            case 52 -> 49;
            case 53 -> 54;
            case 54 -> 14;
            case 55 -> 56;
            case 56 -> 3;
            case 57 -> 40;
            case 58 -> 26;
            case 59 -> 28;
            case 60 -> 19;
            case 61 -> 55;
            case 62 -> 1;
            default -> 51;
        };
        int[] nArray = new int[6];
        int n5 = 0;
        while (n5 < 6) {
            n2 = 7 * (5 - n5);
            n = (int)(l >>> n2 & 0x7FL);
            if ((n -= n4) < 0) {
                n += 128;
            }
            nArray[n5] = n;
            ++n5;
        }
        char[] cArray = ((String)object).toCharArray();
        n2 = 0;
        while (n2 < cArray.length) {
            n = nArray[n2 % nArray.length];
            if (n == 0) break;
            cArray[n2] = (char)(cArray[n2] ^ n);
            ++n2;
        }
        Search.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "c\u001cC&]sc\u001cTzQ|yWTdQi~&\u0005;\u0003\"";
        objectArray[1] = Integer.TYPE;
        Search.l[1] = "java/lang/Integer";
        objectArray[2] = "\\pO9_!@jMeE5Pi\u0006tB&V,[rY ZlO9~1GvAyJ";
        objectArray[3] = "\u000bfO9\u000f\u001b\u0000i^vn\u0015\u000bbZ,";
        objectArray[4] = "ZKOd\n(FQM8\u0010<VR\u0006)\u00144PW\\d\u00110EU\u0006\u033a";
        objectArray[5] = "\u001fls@(\u001c\u0003vq\u001c2\b\u0013u:\r5\u001b\u00150g\u000b.\u001d\u0019ps@\u0018\u0006\u001frq\u000f4:\u0015j`\u00074\u000e";
        objectArray[6] = "6\u0015\u0010v5g=\u001a\u00019Re(\u0011\u0001ri";
        objectArray[7] = "B1@h\u0006WI>Q'jTG<ShF";
        objectArray[8] = Boolean.TYPE;
        Search.l[8] = "java/lang/Boolean";
        objectArray[9] = "^=X1c\fB'Zmy\u0018R$\u0011|}\u0010T!K1p\tXaMz\u007f\u001dT=\u0011VC\u001c_+Zmt\u000b\u0002\u000b";
        objectArray[10] = "d\u0001\u000b]hhd\u0001\u001c\u0001dg~J\u001c\u001fdry;ME0";
        objectArray[11] = Double.TYPE;
        Search.l[11] = "java/lang/Double";
        objectArray[12] = Void.TYPE;
        Search.l[12] = "java/lang/Void";
        objectArray[13] = "p\u00155\u0000W@l\u000f7\\MT|\f|MJGzI'ZLYlI\u0006\\Lvp\t![HPm";
        objectArray[14] = "Xy%rM<Xy2.A3B220A&EC`n\u0019b";
        objectArray[15] = "d\u0007\\zIud\u0007K&Ez~LK8Eoy=\u0019f\u001d%";
        objectArray[16] = "y_K\f\u0018veEIP\u0002buF\u0002A\u0006jsCX\f\u0003nfA\u0002\u0243";
        objectArray[17] = "\u0007\u0006X\t)3\u001b\u001cZU3'\u000b\u001f\u0011D44\rZLB/2\u0001\u001aX\t\u0017/\u001b\u0000lB/2\u0001\u001aX";
        objectArray[18] = "e&!3?~n)0|Bf}.95";
        objectArray[19] = "xD\u001aBE\u0015d^\u0018\u001e_\u0001t]S\u000f[\trX\tBV\u0010~\u0018\b\u0018^\fd\u00188\u0002C\tcO(\u0018^\fd";
        objectArray[20] = "\u0000PW\u001f\re\u0000P@C\u0001j\u001a\u001b@]\u0001\u007f\u001dj\u0012\u0004Q";
        objectArray[21] = "8)`f\u0012$$3b:\b040)+\f825sf\u0001!>ua-\u0001%\")bf\u0003>:6f&\u0004\u007f6)`f)%26U-\u00064%>i+\u0005";
        objectArray[22] = "hBU\rcptXWQydd[\u001c@}lb^F\rxhw\\\u001c\u0284";
        objectArray[23] = "\u0015\u0003!C\u0002|\t\u0019#\u001f\u0018h\u0019\u001ah\u000e\u001c`\u001f\u001f2C\u0011y\u0013_3\u0019\u0019e\t_\u0005\u0005\u0011}/\u0005/\u0001\u0003";
        objectArray[24] = "JB(\u0006eGJB?ZiHP\t?Di]Wxm\u001d<\u001c";
        objectArray[25] = "d_ 5&md_7i*b~\u00147w*wyee,r=";
        objectArray[26] = "\bUe\ts\u0002\u0014OgUi\u0016\u0004L,Dn\u0005\u0002\taHl\u001a\u0006If\tq\u0005\bDgTr\u001e\t@,dn\u001a\nFlCQ\u0005\bDgTr\u001e\t@QNo\u001c";
        objectArray[27] = "3\u0003\u001ckc>3\u0003\u000b7o1)H\u000b)o$.9Yr7e";
        objectArray[28] = Float.TYPE;
        Search.l[28] = "java/lang/Float";
        objectArray[29] = "ZLj;\u0006rFVhg\u001cfVU#v\u0018nPPy;\u042b";
        objectArray[30] = "$\tr<VD8\u0013p`LP(\u0010;qHX.\u0015a<\u011d";
        objectArray[31] = "Z\u0010SD_xD\u0018I\u000b\u0012b^\u0012PW\u0003h^\u0005\u000bf\u001ecS\u0004WW\u0014cD9DV\u0019@Q\u0001";
        objectArray[32] = "\u0003[$\u001dez\u001fA&A\u007fn\u000fBmP{f\tG7\u001d~b\u001cEm\u04a4";
        objectArray[33] = "S\u0005-\u0003c\u0013S\u0005:_o\u001cIN:Ao\tN?k\u0019=";
        objectArray[34] = "\u0007X\"\u0016Ab\u001bB J[v\u000bAk[\\e\r\u00046]Gc\u0001D\"\u0016}b\u0005H J`r\u001c^,VT";
        objectArray[35] = "B,\u000b0&r^6\tl<fN5B};uHp\u0019j=k^p/q8h_\u000b\u0018w8t";
        objectArray[36] = "\u0017dL\f8(\u001ck]CP(\u0012dN";
        objectArray[37] = "\u0006I$\u0003\u007f\u000b\u001aS&_e\u001f\nPmNa\u0017\fU7\u0003l\u000e\u0000\u00156Yd\u0012\u001a\u0015,Og\u001b\nO0\u0003I\u0017\u0004^-^d\u0011\u0007";
        objectArray[38] = "\u0017\u0003|9\u0004`\u0017\u0003ke\bo\rHk{\bz\n9:%]?";
        objectArray[39] = "b~\\;jwb~Kgfxx5Kyfm\u007fD\u001a'3&";
        objectArray[40] = "J\u0011^\r\u0017rJ\u0011IQ\u001b}PZIO\u001bhW+\u0018\u0015I-";
        objectArray[41] = "\tK\u001f\u0018HR\tK\bDD]\u0013\u0000\bZDH\u0014qZ\u000f\u0014\f";
        objectArray[42] = "\u00127\t\u0017*\u000e\u00127\u001eK&\u0001\b|\u001eU&\u0014\u000f\rO\u000f\u007fW";
        objectArray[43] = "\u001a}\u0005[R\f\u001a}\u0012\u0007^\u0003\u00006\u0012\u0019^\u0016\u0007GCB\t\\";
        objectArray[44] = "u^%n+\u0006~Q4!F\u0005rO2}d\bsZ";
        objectArray[45] = ";\u001c`\f<\u0003'\u0006bP&\u00177\u0005)A\"\u001f1\u0000s\f/\u0006=@rV'\u001a'@PM<\u001a0;sK\"\u0005";
        objectArray[46] = "Q\u001e.d\u0012\u0007O\u00164+p\u001bH\u000b";
        objectArray[47] = "\u0012BB'Ob\fJXh(c\u001dQU2\u000ee";
        objectArray[48] = "\u001aE^S \u000f\u001aEI\u000f,\u0000\u0000\u000eI\u0011,\u0015\u0007\u007f\u0019L}";
        objectArray[49] = "j\u0007+U\u0001,j\u0007<\t\r#pL<\u0017\r6w=iHT";
        objectArray[50] = "\nOw\u00074$\nO`[8+\u0010\u0004`E8>\u0017u2\u0010jz";
        objectArray[51] = ";t(\u0017\tS;t?K\u0005\\!??U\u0005I&Ni\nV\u000b";
        objectArray[52] = "\u00044F>5\u0019\u0018.Db/\r\b-\u000fs+\u0005\u000e(U>.\u0001\u001b*\u000f\u016f";
        objectArray[53] = "\fQ\\B-l\fQK\u001e!c\u0016\u001aK\u0000!v\u0011k\u001aYx3";
        objectArray[54] = "\u0014\u0007]\u000e1\u0003\b\u001d_R+\u0017\u0018\u001e\u0014C/\u001f\u001e\u001bN\u000e\"\u0006\u0012[[C \u0013\b\u0006UR0X\f\u001aHL'X28SX*\u00189\u0014IE\u0010\u0006\u001a\u0002TE1";
        objectArray[55] = "o=\u000bt(\u007fo=\u001c($puv\u001c6$er\u0007Mh}'";
        objectArray[56] = "\u001a5}!lR\u001a5j}`]\u0000~jc`H\u0007\u000f;84\u000f";
        objectArray[57] = "Pu,$qx[z=k\u0012uN|";
        objectArray[58] = "hhcd{\u0006hht8w\tr#t&w\u001cuR%}\"Z";
        objectArray[59] = "\u0017Z[=k\\\u000b@YaqH\u001bC\u0012pu@\u001dFH=xY\u0011\u0006{\u007fvK\u0019DO";
        objectArray[60] = "szR,n`szEpboi1Enbzn@\u001447:";
        objectArray[61] = "\u0019c-5E@\u0019c:iIO\u0003(:wIZ\u0004Yk#\u0019\u0011";
        objectArray[62] = "4j\t\u0006{n4j\u001eZwa.!\u001eDwt)PL\u0011$4";
        objectArray[63] = " R\"'pm R5{|b:\u00195e|w=ha=+";
        objectArray[64] = "|WNf\u0001E`ML:\u001bQpN\u0007+\u001fYvK]f\u001a]cI\u0007\u0004";
        objectArray[65] = "dU1(\u0003HxO3t\u0019\\hLxe\u001eOn\t%c\u0005IbI1(4S~J\u0005c\u0005IbI1";
        objectArray[66] = ",e\u0005=O&2m\u001fr\u0007&(g\u00075\u000e=hF\u001a\u001f\u000e=5q\u001e9\u0013";
        objectArray[67] = "g@fc-^lOw,G]xC|g";
        objectArray[68] = "\u0012\u0013#x\u0016g\u000e\t!$\fs\u001e\nj5\b{\u0018\u000f0x\u0005b\u0014O! \u0001|\t\u0012j!\u000b`\u0011\u0005j\u0013\u0012w\u0013\u0015\u00018\u0010{\t\u0018";
        objectArray[69] = "]-a!9\u0000A7c}#\u0014Q4(l'\u001cW1r!*\u0005[qTz8\u001dW-Nn(\u001es\u000fO";
        objectArray[70] = "\u001e|EUB8\u0015sT\u001a>!\u001asRV\u00001";
        objectArray[71] = "5\u0007/UV:(\u0012ww\u001770\u0014";
        objectArray[72] = "/m`c\u001cD\u0006T|y\u001e\u0018\u001c@lzU\t\u001bSj?\b\u000f\u0000Uf\u007f\u001cD'D{e\u0012\u0004\u0013\u001a";
        objectArray[73] = ">/\u0017\u001av\u0011\"5\u0015Fl\u000526^Wh\r43\u0004\u001am\t!1^\u00cf";
        objectArray[74] = "Zf\u0006@\u000ePF|\u0004\u001c\u0014DV\u007fO\r\u0010LPz\u0015@\u0015HExO\u0232";
        objectArray[75] = ".u?+4\u00022o=w.\u0016\"lvf)\u0005$)+`2\u0003(i?+\b\u0002-k\u000b`2\u0003(i?";
        objectArray[76] = "\u0013\u0015''G=\u000f\u000f%{])\u001f\fnjY!\u0019\t4'T8\u0015I#f[.\u0015\u0000nCF'\u0012$/gS!\u001b\u00122hA!\u0013\t";
        objectArray[77] = " &>]:r<<<\u0001 f,?w\u0010'u*z*\u0016:n.80\t-)\u0006\u0007<\u0001!f#=#\u0012*k*";
        objectArray[78] = "&)\\\u001a~\u0007:3^Fd\u0013*0\u0015W`\u001b,5O\u001am\u0002 uHM\u007f\u0006,6\u0015}O\u001a<5Pd~\u001d*>HGc\u0000m\u000bI[o\u0017:(^Q";
        objectArray[79] = "\u0013o,\u001e:T\u000fu.B @\u001fveS$H\u0019s?\u001e!L\fqe\u0203";
        objectArray[80] = "&XQ n\u0019:BS|t\r*A\u0018mp\u0005,DB u\u00019F\u0018\u01a6";
        objectArray[81] = "/QG\u0013a(*\u001ew\u001b#$";
        objectArray[82] = "\u0003@(04\u0015\u001fZ*l.\u0001\u000fYa}*\t\t\\;0/\r\u001c^ar";
        objectArray[83] = "x6\t\u001e<\u0015d,\u000bB&\u0001t/@S\"\tr*\u001a\u001e'\rg(@\u0454";
        objectArray[84] = "m$@`\u0011\"q>B<\u000b6a=\t-\u000f>g8S`\n:r:\t\u0422";
        objectArray[85] = "\u001al\u0016\u001d\u0015|\u0006v\u0014A\u000fh\u0016u_P\u000b`\u0010p\u0005\u001d\u0006y\u001c0\u0002V\u0013}\u001cp\u0016\u001d$f\u0019q\u0003`\u0002}\u0001w\u001fT";
        objectArray[86] = "IxGx_lUbE$ExEa\u000e5ApCdTxLiO$F3LmSxEx@vB\u007fL3\u0003TInU:H";
        objectArray[87] = "}a>=\u0015\u001eTX\"'\u0017BNL2$\\SI_4a\u0001URY8!\u0015\u001euH%;\u001b^A\u0016";
        objectArray[88] = "X&\bC6ED<\n\u001f,QT?A\u000e+BRz\u0006\u00030UE2\u000e\u000e!C\u0019\u001d=\b\"UE1\u0001\u000e!QU8\n";
        objectArray[89] = "7\u0004-e\u00061+\u001e/9\u001c%;\u001dd(\u0018-=\u0018>e\u001541X,.\u00150-\u0004/e\u0019+<\u0003&.Z\t7\u0012?'\u0011\u00079\u0002/,\u001b6!";
        objectArray[90] = "\u0005\u0006b`'v\u0019\u001c`<=b\t\u001f+-9j\u000f\u001aq`4s\u0003Zv7&w\u000f\u0019+\u0007\u0013j\u000f\u0018a\u001c0d\u0003\u0007q<,'+\u0017f+&p\u0005\u0006";
        objectArray[91] = "Z6Q\u0015\u0018|F,SI\u0002hV/\u0018X\u0006`P*B\u0015\u000by\\jUT\u0004o\\#\u0018x\u0005gS-QN\u0018hA-YU";
        objectArray[92] = "\u001cQ\u0003?a\u001a\u0000K\u0001c{\u000e\u0010HJr\u007f\u0006\u0016M\u0010?z\u0002\u0003OJ\u0291";
        objectArray[93] = "Uu\u0001`s\u001fK}\u001b/>\u0005Qw\u0002s/\u000fQ`YB2\u0004\\a\u0005s8\u0004K\\\u0016r5'^dSJ8\u0013lq\u0003W4\u000fH";
        objectArray[94] = "*\u0007F\u000bw|*\u0007QW{s0LQI{f7=\u0001\u0011+\"";
        objectArray[95] = "$>\u00153 l$>\u0002o,c>u\u0002q,v9\u0004R)|1";
        objectArray[96] = "_\u001f\u001bb\u0004rA\u0017\u0001-Ih[\u001d\u0018qXb[\nCWCjP+\u0003j^";
        objectArray[97] = "p\f\u0011*T\u007fl\u0016\u0013vNk|\u0015XgIxzP\u0003pOflP\"mKom";
        objectArray[98] = Long.TYPE;
        Search.l[98] = "java/lang/Long";
        objectArray[99] = "\u0006i$fj<\u0018a>)\"<\u0002k&n+'BX b  \u000fi&b";
        objectArray[100] = "\u0015+,=\u0014\u001d\u0015+;a\u0018\u0012\u000f`;\u007f\u0018\u0007\b\u0011k%KD";
        objectArray[101] = "] >\u0007)qA:<[3eQ9wJ7mW<-\u0007:t[|<_>jF!w[>jV7+\u0007\u001erW<-{>jV7+";
        objectArray[102] = "~#>t\\'w-==\u001f*q-)?\u0002,3?*)E-p?}\bT&y)!\tH;i)>";
        objectArray[103] = "5PYn\nt5PN2\u0006{/\u001bN,\u0006n(j\u0019u_*";
        objectArray[104] = "iY5Fi6uC7\u001as\"e@|\u000bw*cE&Fz3o\u00057\u001e~-rX|\u001a~-bN F^5cE&:~-bN [_";
        objectArray[105] = "R@Tyd@R@C%hOH\u000bC;hZOz\u0013b=\u001c";
        objectArray[106] = ",0W|2\u00000*U (\u0014 )\u001e1,\u001c&,D|)\u00183.\u001e\u04cb";
        objectArray[107] = "<BBQmB\"JX\u001e\u000bV%KyQ3";
        objectArray[108] = "0#B4\u001cb.+X{qx6.Q6F~5,";
        objectArray[109] = "zLg1?rdD}~Bbd";
        objectArray[110] = "<ZVP\u0016c<BFUn\u0238_ZPK\u000ez5T\\P\u001c\u0004";
        objectArray[111] = "C\u0001\u0014|\u0010M\u0016U\u0010 |A\u0016\b2m\u0016s\u0017\u0018\u0015q\u001aG\u0001dPw\u0016\u0012\u0017\u001fQ|\u001bMCdY\u007f\u0011LG\r\u000fbEVz";
        objectArray[112] = "<:^\u0001\fc\u007f`\f\u0016HSI[{-0\u0012N\n\u0004T\u00166|:G\u000eD!8";
        objectArray[113] = "\u0007\u000e&&yyZ\u000e2 ;\u0016@\u000e8$*QPgl`=d\u000e\t8a~i>^5#8(Q\u000357>j>";
        objectArray[114] = "\u0001`%\u001bxj\u0014b\"\u000bI4\u0016}+\r%\u0006A?wRrQBq'\u0011y1\u001f?{\u00119Q";
        objectArray[115] = "\u0018`m\u0005{\u0007\u001a7`\u0002\u001c\u001c\u0013qp\fp.G5*Q\u001c\u001f\u0013p~\fb\u001dD}yk,@\u0004\u007f \u0005xAGr\u0010";
        objectArray[116] = ";r\u0010\u000fw\b`p][\r\u01d6\u0000\u007f\nH3\u0003b)\u001dO3o0!\rU0\u0006f<YO\r";
        objectArray[117] = "\u0005nR%^>\u00078X$OQ\u0245W\r&X/G&\f`\\?V";
        objectArray[118] = "P\u0018i[]!\u0015\u001azX4+H\u0019u\u000bc|\u0011N)Z4?H\u001a`V\u000f*J\u001dp";
        objectArray[119] = ")\u001ah\u0015$&,[z\u0011?\u0016~Dn\u001e5A!\u001c3BYhqN9\u0006+}`B";
        objectArray[120] = "\u000fo>^\u001f|I1\u007fD\rDYg=a\u001f Kg\u001bp<DHk*\u0005\n6]z&?";
        objectArray[121] = "?W(~TZdUe*.\u0165\u0004R7!O\r=\rd*\u0010\u0007";
        objectArray[122] = "\u001e\u000eD%\u0012\u001aD\u0019\t=\u0011d_\u0019\u000e?\u0019\b'@L>\u0006TI\u0014M}\u000bd\u001a\u0012\t8LY[\u0012\u0005.t";
        objectArray[123] = "\u000b9\u001e\u001d9\u0002\tn\u0013\u001a^\u0019\u0000(\u0003\u00142+TlXJ^LT.\u0011C0\u0018Um\u001csnE\u0017&S\u001d:DT+cCg\u0006\u001fd\r\u0017fE\u0012T\u0005\u001e#\u0012\n*\u0007I.\u0015m";
        objectArray[124] = "<p\u0007]\u00012grJ\t{\u0481\u0007uFR\t?l5O\u001e\u0007n";
        objectArray[125] = "`\u0012D~\t}%\u0010W}`wx\u0013X.7 !E\u0005|`cx\u0010Ms[vz\u0017]";
        objectArray[126] = ")\\dc76r^)7M8\u0012\r) $2b\u0005j$$Q\u007f]i4.!w\u001em4M";
        objectArray[127] = "Jvsi;!\u0010)u#\u00055\u0010.stl9) sdh_J+ke=b\u000b+gs\u0005";
        objectArray[128] = "F\tVZZsK\u0012JL36[\u0018P[K#[\u001cPKBJ_\u0010]\u001aO8J\u0001Q M+JKJRX:FqHAXp]\u0003]PTJ";
        objectArray[129] = "pdet\u000e_}m*\u0018\u0001Bodrt3\u0013-9((dI~y{\u007f\u001aK)t|\u0018";
        objectArray[130] = ".;\u001c5q.(e\u0019gz\\ri\u00196l0@9Zf0\\.y\t&`0jh\u001efp\\u{^.fe-o\u0004*\u000b>h?\u001d;2f|e\u0019V;3z`X?m..ze";
        objectArray[131] = "\u0007C~CJgPFj\u0010{v\nXrG\u001a{\u0016>4J\u001a\"Q_m\u0015Agm\u0003lR\u0007%PBl^\u0011\u001d";
        objectArray[132] = "h>\u0018\u0002\u001d13<UVg\u03b2S;\n\u0006\\0)h\n\u0007\u0000g";
        objectArray[133] = "}B%5\u000eS&@hat\u01d1FC7w\b\f{\u00027{\u001e";
        objectArray[134] = "&TKN()e\u000e\u0019Yl\u0019\u03d5dVJ:#c\u0016C[6\u0019a\u0005C\u0011-kt\u0014O+";
        objectArray[135] = "F6D\nG\u0005\u001d4\t^=\u0253}1M]E\rBfXOW";
        objectArray[136] = "/[BM\u007f0e\n[^\u001a13KPTv\u0003n\f\n\n\u001a7>G\\Yj:7\b0\n\"$'OQ\u000f~i&\u00060";
        objectArray[137] = " }_;\u001c!wxKh-:1\\H9B?'l/kO'68\u0012*O+ \u0000";
        objectArray[138] = "[E|q(sUIgcVcRN|x:R_W}r-\u0019\u000fEvukpYX\"oV";
        objectArray[139] = "\u0007\rd\u0003=.\u0004\u00078\\#CD\u0012#\u0018:9S'\"\u0003?.U\u00039\u0003;\u0006W\u0003\"\u0005-C\u000e\u00105\u0000`*X\ra\u001a]";
        objectArray[140] = "\u0013BZ^6D\u001eK\u001529Y\fBM^\u000b\rH\u0018\u0014\t\\J\u0011I\u0010N._\u0000E*";
        objectArray[141] = "\u007f_h7z\u0003zZ2/yf*\n)\u0015o\u001a?\u0006%\u000bz\u000f.\u0004Uit\u0004{\\d1z\u001d+\bU";
        objectArray[142] = "}B\t@7\u0007'\u001d\u000f\n\t\u0007)\u0019\u0010]N\u0017@@\u000fLuA}\u0001\u000f@cy}B\t@7\u0007'\u001d\u000f\n\t";
        objectArray[143] = "~QF_\u0014\u000b*\u0005L_\u0017s!\u0005\u000b\u0004\u0017\u001f\u0013QJXLJDR\u0013\u0005OO%\u000bL^\ns";
        objectArray[144] = "\u001e\u0001Ec\u001dKWCF3\u00049NPER\u0007XL\u0000B \u0012I@:@3\u0012\u0003[HU\"\u001e9";
        objectArray[145] = "g\u0002hr@]uQ}u!\u000f\u007f\rk&@\u0002ck-+@[$\ntt\u001b\u001e\u0018Vu3]\\%\u0017u?Kd";
        objectArray[146] = "Gk\u0005H`5\u0002i\u0016K\t?_j\u0019\u0018^h\u0006=EM\t+_i\fE2>]n\u001c";
        objectArray[147] = "4'mD\tdo% \u0010s\u02ab\u000f d\u0013\u000bl0wq\u0001\u0019";
        objectArray[148] = "6!\u0004S\u00013.f\u0018\u0004fk7v\u0003\u0004\u0003g7a\u0010\rf:hg\u000bY\bni$\u0006i\u00016,'\u001eP\u0019q0py";
        objectArray[149] = "\u0000oWa\u007f8\biG}G*mf\u001e}8`\u0017nC$5\u0006\u00011G`!|\tl\u001emG";
        objectArray[150] = "LDrQ&PJTiQ.<\u000fRt\t;Q4Q\u0011W5\u0002IV|\u001c Z\nP\u0011S'@\t\u0007,\u0012'L\u001f?";
        objectArray[151] = "Z7QE~\u0004\u0019lGHNTI,o\u0010>j$.K\u0012tGV;Z\u001eN";
        objectArray[152] = "\u001f`\t2\u001e\u000f\u001fx\u00197f\u03a0|g\u0004'\u001a\u0010\u001bg\u001c7\u001f";
        objectArray[153] = "!\u0005b>_~z\u0007/j%\u017e\u001a\u0002ki]v%U~{O";
        objectArray[154] = "$NCL\u0004T>X\u0017\u0019dI8TI\u0014\b{o\u0017\u0018C_,'K\u0013LUP6VI\bd";
        objectArray[155] = "[\u0011y\u0004\u0010d[\u001frK\u001fU\u04f6uz\u0002J3\u0007\bcK\u0017$";
        objectArray[156] = "O8fI\u0003\u0004\n:uJj\u000eW9z\u0019=Y\u000eh\"Lj\u001aW:oDQ\u000fU=\u007f";
        objectArray[157] = "KJ/\few\u0010HbX\u001f\u0182pM&[g\u007fO\u001a3Iu";
        objectArray[158] = "K>)4\u000ek\u0010<d`t\u0489p9 c\fcOn5q\u001e";
        objectArray[159] = "H28\u001a`_\u001cf2\u001ac'\u0017fuAcK%24\u001d8\u001dr1m@;\u001b\u0013h2\u001b~'";
        objectArray[160] = "\u001d8A7ML^cW:}\u001c\u000e#wm\u0001\u0012\u001f>Wp}\f\n \u0007jD\u001eY5\u0000\u000b";
        objectArray[161] = "[}\u0003!*\u001b\u0018'Q6n+\u01d9MQ6<\u0011R)\\),\u0014b3\u0001/iW\u0010&\u0010#S";
        objectArray[162] = "gx%:H`3{5,Z\r\u0005H\u0010\u0004dA\u0005\u0005b>\\t4h6=Lb&";
        objectArray[163] = "DolX?O_g%\u0014\u0005\u0017Uk}Oi%\u0001.#\u00159rEyaV8J\u0001n}Y\u0005\u000fJl`An\u001b\t(g(";
        objectArray[164] = "u.\u00165\u0010P6u\u00008 \u0000f5'mG\u0004h\u0004\u000buA\u0013j$\u0016\t\u001d\rw5U4\\\r{#mvI\u00106(Td\u001a\u00051I";
        objectArray[165] = "\t~(&\u0006i\t$!3`p\u001bk;MZr\u0017${,\u0003-LaG";
        objectArray[166] = "\\1-\u0003>!\u00073`WD\u0536g44\u0002{wXq!\u0001)|g=2P {\u000ek/\u0004:F";
        objectArray[167] = "Xxd\u0017\u0018\rX`t\u0012`\u02ce;%`\u0015\u0006\n\u0004nc\u0017\u0007\u000f;";
        objectArray[168] = "k\u0006Lc\u0002\u0005>\u0006DyQj\u04bbcSb\u0003P.\u0011Fs\u000f";
        objectArray[169] = "\u007f#!7!f9}`-3^=+\"\n(3#+\u0005'.5F{<*4f{:<&\"^\u007f#!7!f9}`-3^";
        objectArray[170] = "\u0005+\u0010\u001bJ6@2\u0014\u0014C\rF!A\u001cWqQ6u\u0010Pq]*A\u0006,4[&\u0014\u0010W5P+KD,=S!J@EkNuP}";
        objectArray[171] = "\u0000:\u0000>!k\u00004\u000bq.Z\u01d7^\u001fb,`E,\ns ";
        objectArray[172] = "\u00167\"[\u000f\u0002Jv9J?B\u001ah8ND<I7$XMR\re.DX<";
        objectArray[173] = "\fIs\u0001, \f\u0013z\u0014J?\u001aWZ\u0007:#s\u0011~\u00166gNP~\u001a _";
        objectArray[174] = ".\u001c*j\u000eY-\u001e(hX+u\\\u007f{XWsZ\u0012~TD\u007fFm~\u000eMj ";
        objectArray[175] = "=,LI69':\u0018\u001cV/-'B\u001a\u0001{qs\u0016NV3/p\u0019G*\"2*]";
        objectArray[176] = "\u0013QJn \u0018L^Q7wq`ymAIHFGRe \u0017I\\\u000b2";
        objectArray[177] = "=A*6\u0012\n=_f0.\u0520X\u0017{$JV1AfpPk";
        objectArray[178] = "\u0019\u001b7N#SB\u0019z\u001aY\u0555\"\u001c>\u0019![\u001dK+\u000b3";
        objectArray[179] = "\"R|SC4u\u000f{\rLV\u04cc78WD'*\f-UC7";
        objectArray[180] = "O6\u0018v\"/\u000e=\u0010{B}\u000b9\u0004L\"x\t={(#u\u001f-\u0002g z\u000ePK.8cA>\u001f/{nq`Bm0!\u001f4C.=\u0011Ai\u0001er\u007f\u0015hBhB,\u0013,\u0007/\u007fm\u0013 \u0011\u0017\u007fs\r,C*>s\u0001:{i#zK,\t|2vq`\u0014z&,\u00186\t.<\u0011";
        objectArray[181] = "!\u001b\u000e>>\u0011~\u0014\u0015gixB:8\\n\u0014b\u0015\u001d51\u001byLJ";
        objectArray[182] = "?\u001e\u0007\u001b)Le\tJ\u0003*2|\rM\u0017326\u000f[\u001er[`\u0012\u000f\u0004O";
        objectArray[183] = "d\u0011U\u000bpq.@L\u0018\u0015px\u0001G\u0012yB%F\u001dM\u0015vu\rK\u001fe{|B'\tmdeG\u001a\u0012e-)}";
        objectArray[184] = "Cp:dRb\u001c!>r\u000f_\u0473\u001em{V'\b#e<\u000b4\n\u001eia\u0015#B#(a\u00195z";
        objectArray[185] = "8\u001es~\b[!Sp#qL)K2#6\\@M0u\t_y\u0015$/\r28\u001es~\b[!Sp#q";
        objectArray[186] = "a6uJ:\u0010 =}GZD2?wMZ\u0017-2(\u0010kO#+xDZ\u001e0=r\u00163H-ih+";
        objectArray[187] = "y$?AE}kw*F$-j!@F@%9q!\u001f\u001f~|M}\u001eX8>p<\u001eT.\u0006";
        objectArray[188] = "?`,>\u0002/`7vr\u0013\u0013h;#&\u0010D?bq}D\u0013?a#&\u0016p<`2.\u0007";
        objectArray[189] = "?V\u000b:V\u001ddTFn,\u04d2\u0004QGt\u0012\u0000c\nE9F";
        objectArray[190] = "\u0019A\u0013:\by\u0014C\b?3r\u0018P2lVp;K\u000eHUa\u0014P\u0005\u0005\u0002o\u001a\u0016Da\u000fp\n\u0013ti\b\u007f\nJ\u000eaU&\u0007,";
        objectArray[191] = "\u0018%\u0000\\=}\u0018;LZ\u0001\u0565}%S^o{\u0003'\u0004Sh\u001c";
        objectArray[192] = "\u0019{G5\rMZ Q8=\u001d\n`wi@\u0014\u0004g<vT\rZ}\u0005d\u0007\u0018]\u001c";
        objectArray[193] = "\u0011\u00059uuhJ\u0007t!\u000f\u02aa*^u65h\u0013F2*b";
        objectArray[194] = "~\u0013U2W5~\r\u00194k\u04ca\u001b\u0012W0Q3\"\n\u0010,\u0006";
        objectArray[195] = "\u0000\u0013J\u001a=@[\u0011\u0007NG\u04f1;H\u0006Y}@\u0002PAE*";
        objectArray[196] = "t\u0014~b{/(UesKzuBp`K!~B}'\"wc\u0016g\u001a";
        objectArray[197] = "|9\u000b7ttq\"\u0017!\u001d1a(\r6e$a,\r&lM\"-\u0011/t$}\"\nv#Me \u0000wa?p1\fM$!a#\u0002${.zzUM";
        objectArray[198] = "\u0016WjspsMU''\n\u0385-Pc$r{\u0012\u0007v6`";
        objectArray[199] = "m\u000buF\fl8\u000b}\\_\u0003\u0540n}_\u001dg4\u0010fO\u00008";
        objectArray[200] = "\u001dk}#0\u0001Fi0wJ\u0504&9kxu\u0019Y;1-:";
        objectArray[201] = "8\rL)\u0000,}\u000f_*i& \fPy>qy]\r%i2 \u000fE$R'\"\bU";
        objectArray[202] = "/_\u007f\n\u00001nTw\u0007`ckPc/\u0001i|9z\u0006\u001davGxQ\u0010f\u0011_q\u0016\u000eho]&\u001b\t\u000fsF'\u0013\r6+R}\u0017`qpR&\u0017\u0012da^\u001c[\u000fbu\u0004u\r\u00126o9";
        objectArray[203] = "\u0013yN\fjw\u001ep\u0001`ej\fyY\fW>H#\u0000\\\u0000y\u0011r\u0004\u001crl\u0000~>";
        objectArray[204] = "\n\u0016&NxPU\u0019=\u0017/9x+\u0015j\u0011\u0000_\u0000>Ex_P\u001bg\u0012";
        objectArray[205] = "UHD>-`\u0017\u000b\u001d3B1W3\u001e7.=@wD<>,\u0014J\u0005<2:,";
        objectArray[206] = "3\u001fxM\u000b\u0007o^c\\;Z;UDXG9o_|\nXUiOg\nP9";
        objectArray[207] = "-=5#?R%>>j\u0001\u0520G9.(e\u000e9\">5:n91<i}\u001c, 0S1\u0001*4j:g\u001c~.W";
        objectArray[208] = "\nIH\fd\bKB@\u0001\u0004[RC+]k[P\u0012B\u000bv\u000fJ/";
        objectArray[209] = "\u0012h6b\bHB06<z\rGn-?=\u001d.t19@\u000f\\a 5zOLl` A\u001f\u0014l>R";
        objectArray[210] = "\u0010a\u001eMg8[b\u001cLb\u0007\u0209\fYEi`\u00121\u0006\u0014mvO\f";
        objectArray[211] = "}D<Rw\u001f(\u00108\u000e\u001b\u0015)]\u001fW\u007f\u0007)!{ZzEx@\"\u0005!\u0000D";
        objectArray[212] = "3\\`5\u00100!T7#b2%Ki=\u000e\u0000q\u000e2kZW3M9=\u001fj,Lt+b";
        objectArray[213] = "\u001a\u0015KV'=A\u0017\u0006\u0002]\u0465!\u0010EY<<_JR\u0014$?";
        objectArray[214] = "(Ae\u0013N9(_)\u0015r\u02c0MB=R\rd,B#\u001e\u000b";
        objectArray[215] = "~?oVbE{~}Ryu)ai]s\"v94\u0000\u001f\u000b&k>Em\u001e7g";
        objectArray[216] = "!\u0006%h~~z\u0004h<\u0004h\u001a\u0001,?|v%V9-n";
        objectArray[217] = "\u0014\u0012\f\u0010D>\u001a\u001c\u0018\u000b!6\u0005\u0014\r\u001dvaZIVqP4\u0016\u0007\f\u0015\u001ae\u000f\u0014";
        objectArray[218] = "Z/!a\\\r\b(~g\u001br\u0019\"sf$K\u0003(bcXO]!#2$B\f\"~7M\u0014\u0011vd\n";
        objectArray[219] = "\u0012yia_\u0014\u0000q>w-\u0016\u0004n`iA$P+87\u0013s\nrpbG\u0003\u0007{?\u000e";
        objectArray[220] = "wT|\bwg#Wl\u001ee\n2NG\u0010yn/R\u0002Hb2,E:@yp~W\u0002Hb2,E:@yp~W\u0002";
        objectArray[221] = "p+Qo8.bxDhYvs/T;%puBQ76|i=Qm?i\u000f";
        objectArray[222] = "Z%\u001b5|T\u001f'\b6\u0015^B$\u0007eB\t\u001bq[3\u0015JB'\u00128._@ \u0002";
        objectArray[223] = "~\u0001\u0011\u001aD0#\u0001\u0005\u001c\u0006_+\u000f\u0016\u000f\u001e2\u0019\u0001\u000f\u0018\u0017_wQ\u0011\u0017J1#PR\u001az";
        objectArray[224] = "e|VFkQ:sM\u001f<8\u0013JaiD8e|VFkQ:sM\u001f<";
        objectArray[225] = "PEh(B@Q\u0003l8S1\t\u0012p\rWMjE=nQ\u000e\u0018F?lSXj";
        objectArray[226] = "+[\f=^\u0012-\u0005\toU`w\t\t>C\fE[Ng\u0014Q\u0012\u0002\u0018#J\u0007l\u0000O.M`";
        objectArray[227] = "PQ,\t\u000fm^]7\u001bq}YQ*\u0012\rjNf1\u000e\u001ajOE&\u0004q>U\u0004:\u0004\nl]@!\u0012q7[S/T\u0018aF\u00075i";
        objectArray[228] = "]}/u\u0018M\u0006\u007fb!bOfz&\"\u001aEY-30\b";
        objectArray[229] = "\u0000(\u001bn+<_l\u001af}N\u0576\u0010[~(?\b+N|//9n@t|2K{QxF~V}E\"/(K)_\u001f";
        objectArray[230] = "$\t5\u0000t\u00177\tf\u0005\u000fRE\u000fa\bp\u0018?\u0007<Q}~)X8\u0015i\u0004!\u0005a\u0018\u000f";
        objectArray[231] = "?},\u0018\u000f#?e<\u001dw\u01d8\\ '\u001f\t<be<[\t5\\";
        objectArray[232] = "\u000f=\u0017&p\r\n8M>shZhV\u001ba\u000eYhP,vh\u000bcI lVJhA-\f";
        objectArray[233] = "Jq)wsv\u0011sd#\t\u00dbqtasx|\u0003+%rp*";
        objectArray[234] = "\u0017V\u0011WJTRT\u0002T#^\u000fW\r\u0007t\tV\u0002XS#J\u000fT\u0018Z\u0018_\rS\b";
        objectArray[235] = "\u001bn%*\u0016MN:*;\u0019tM:6\r\n\u001d]1\u0006;\u0016\u001dSW47\u0019N^%!&\u0015t";
        objectArray[236] = "G\u001d_]\u0017i\u0011\u001aP\u0004\u0015\u0018\u0013\u000eP\u001f\u0017c~CS\u0018\u0017 C\u0002S\u0014\u0001\u0018";
        objectArray[237] = "I>@VjA\u001f)GV\u0006J\u0013?T\u0010z#B0XW:B\u001bo\u0003\u0012\u0006\u0019\u001c5\u0006Tg@CnCh<G\u0019k\u0005\te\u0018B.9XiN\u001ciP\u000et\u001a\u0006T";
        objectArray[238] = "MP\t\n~\u000f\u0014\u0013D\u0014cs\u0011\u0003D\u0014c\u001f#W\u0002N>HtSZ\bxKI\u0012Z\u0004ns";
        objectArray[239] = "{'wF2F %:\u0012H\u0204@ ~\u00110N\u007fwk\u0003\"";
        objectArray[240] = "|\u0011pR~D}WtBo5)Fe,<Q'\u0014%Me\u000e|Q\u0019\u0016bTy\u0017xO=\u000f<+";
        objectArray[241] = "Eh-\u0013\u0005\u0001\u001ej`G\u007f\u018f~o$D\u0007\tA81V\u0015";
        objectArray[242] = "M|6{!~\u00102j{a\u001e\u001am7d}IM2b9(\u001e\nm1:ml\u001f|=";
        objectArray[243] = "\bU3\nKrSW~^1\u011d3R:]Iz\f\u0005/O[";
        objectArray[244] = "TuP{\u001f5\u001e$Ihz4HeBb\u0016\u0006\u0015%\u0013:z/Dr\u0018y\b:U~\"{\u001b:\u001fePn\n6% \u001c4\u0004+Yy_y\u001a6%";
        objectArray[245] = "\u0006$G\u001e`x\u001fiDC\u0019\u007f\u001ar\u0012RGx\u001ah\u0016.{nEm\u0016\u0017#z\u001fi{";
        objectArray[246] = "`v\u0003~4\u001d7c\u0011l[Y6s*g7N6ij;9^'7Wz9R1\u000fQ\u007f2Z40\u0006j H[";
        objectArray[247] = "/\u001e$O\u001f0=\u0016sYm29\t-G\u0001\u0000mM|\u0011RW%\u0013'\u001f\r/?\u0005sJm";
        objectArray[248] = "\u001c\u000er'][G\f?s'\u0254'\t{p_S\u0018^nbM";
        objectArray[249] = "\u007fIT\u000eS\u0004rVD\u000bc\u0005#G[S\u000f7s\u000b\u0005\bc\t7@_T\u001d\u0012']\u00004";
        objectArray[250] = "\u0007A;9(RBC(:AX\u001f@'i\u0016\u000fF\u0016s<AL\u001fC24zY\u001dD\"";
        objectArray[251] = "R\u001b\u0000:\b-S\u0003\u0012<\u0015C\u0004\u0007\u001f\u001c\u00049\u0017\u000b\n 1\"\u0000\t\u0018D\u000f<P\u0012\u000e}W(\n\u0016c";
        objectArray[252] = ",{\u0015\u0014V\u000e|*\u0016Y\u001fjz|\u0010i@\u0016tm\u001d$\u0017\u0018z+\\@\u001a\u0007j.l";
        objectArray[253] = "_~c\u001c0\tRw,p?\u0014@~t\u001c\r@\u0004$-HZ\u0007]u)\f(\u0012Ly\u0013";
        objectArray[254] = "/\u0004\u000f\f\u0014[j\u0006\u001c\u000f}Q7\u0005\u0013\\*\u0006nRI\b}E7\u0006\u0006\u0001FP5\u0001\u0016";
        objectArray[255] = "q*\nN6h\u007f$\u001eUS``,\u000bC\u00047>{S/j1x\"\u0015]lo}p\u001e";
        objectArray[256] = "3\u0000\u00172\\ppZE%\u0018@\u04940\u0016l\u0019&oM\u000f%D1\nN\u0015<\u001f<x[\u00040%";
        objectArray[257] = "\t<;'WV^a<yX4\u02dbY{#U\u000eL+n2Y";
        objectArray[258] = "\\&\t`fo\u0019$\u001ac\u000feD'\u00150X2\u001dqKc\u000fqD$\u0000m4dF#\u0010";
        objectArray[259] = "7\"y\u000fm r j\f\u0004*/#e_S}vs>\n\u0004>/ p\u0002?+-'`";
        objectArray[260] = "*\u0016-hQ#q\u0014`<+\u03b5\u0011Of1St/\u0013'*B";
        objectArray[261] = "\u001b5K5Tc@7\u0006a.\u0425 2BbVk\u001feWpD";
        objectArray[262] = "zS6IK+!Q{\u001d1\u0112A\bz\n\u000b+x\u0010=\u0016\\";
        objectArray[263] = "\u001f1o\rK4D3\"Y1\u03ae$a$QN5^iy\bCS\u0014brW\f:B\u007f&M1";
        objectArray[264] = "sGwsy_~XgvI^/Ix.%l\u007f\n%pIY=\u000e`$p\u0001)TdI";
        objectArray[265] = "\"ZA\bE{r\u0002AV7!xDyQS=s8YY\\zbJLHP@";
        objectArray[266] = "X\u001bc+\u0005\u0013\u001b@u&5CK\u0000]vS}&\u0002y|\u000fPT\u0017hp5";
        objectArray[267] = "VW>,\u000b\u000b\u0012\u000540\u001ee\r\u00102-\u0010\u0019\u000b\u0016_(\u001c\n\u0007\n (F\u0003\u0012l";
        objectArray[268] = "h\u001a;\u001e/Ye\u0018 \u001b\u0014\\b\u000b1[lZ`\u001e LY[x\u0016 PJPowmS{\u00074\u0013`Lk\u0002\u0004\u0015#\u001alP=M7@h=b\u001a!OsC`M,H\u0014";
        objectArray[269] = "k,\u001f.\u007f\f.9\u001c|t3;.K|6OR\u007fDpq\u000f3&\u001b+43h!A.rR1~\u001akN\u0003=(D,'U |^\u0011";
        objectArray[270] = "\u0006d\u0004\r\u0010G]fIYj\u04d2=a\u0011L\u000bI\u0005'O\r\u0011[";
        objectArray[271] = "hd\u0003\u0007V\u001f3fNS,\u0228Sc\nPT\u0017l4\u001fBF";
        objectArray[272] = "\u0002\u0006c\u000fNAC\rk\u0002.\u0013F\t\u007f$I\u000f<Qr\u0001\u0014OX\\m\u0011\u0011\u007f^\u001f;\u0016CF\u0006\u000ba\u0012.B^\u001c|V\u0013\u0003^\u0010jn\u0013\u001d@\u001c8SR\u001dL\n\u0000\u0010O\u0014\u0006\u001cr\u0005^\u0018<Po\u0003JBU\u0006rWP\u007f";
        objectArray[273] = "*tA$\u0019b*j\r\"%\u0219OuC&\u001fdvm\u0004:H";
        objectArray[274] = "`\f\u0000Ypo%\u000e\u0013Z\u0019ex\r\u001c\tN2!XA^\u0019qx\u000e\tT\"dz\t\u0019";
        objectArray[275] = "\u001d\u000f9!swX\r*\"\u001a}\u0005\u000e%qM*\\Yz!\u001ai\u0005\r0,!|\u0007\n ";
        objectArray[276] = "-X\u0005\u0012zz%C\u0007\n\u001d%/[\u000b\u0004q\u0017|\u0016[X\u001d ?@U\bp99\u0016\bc";
        objectArray[277] = "'(BL;{$\"\u001e\u0013%\u0016t3\u0015H&nF \u0019I6}b;\u0019M\u001e\u007fb \u001f[[&q7\u001a\u00162plc\u0000+";
        objectArray[278] = "\f\u0013NFK5NP\u0017K$C8p3k~\u0005\f\u0013NFK5NP\u0017K";
        objectArray[279] = "E'\u0000\u0019KA\u001a(\u001b@\u001c(-\u0006>?ew|r\u0016\u0001@A\u0015-\u0019\u001a\u0019\u0016";
        objectArray[280] = "I'T>jaP!\u0002c\u0001iD&Sgm[\u0016k\u000b1\u0001n\u0012fUe|w[;B\u0000";
        objectArray[281] = "^;Lt\u000e6\u001cx\u0015yaKaHqm^;GkA/\u001dbJ";
        objectArray[282] = "/P\u0004h?\\jR\u0017kVV7Q\u00188\u0001\u0001n\u0001@lVB7R\remW5U\u001d";
        objectArray[283] = "+!7^Nyp#z\n4\u01f2\u0010w*\u0002D ,\u007f)\t\r";
        objectArray[284] = "]c@sUN\u0006\u007f\u0000wM\">VwCaxd\"I~P[\byU>TC";
        objectArray[285] = "g\u000ec\":F\"\u0015'\"3x$\u0001w=9\u00043\u0016V=/\u001c2l\"8#Gb\r{gx\u0002^\u0000#>=\u001e$\b~g0xg\u0015c%\u007f\n8\u0000bl;xn\u0003u8\u007f\u00118\u001e!\"B";
        objectArray[286] = "\u0000FW\nLT@_\u0001R^)VQFxCMT<\u0003UL\u0010EMURCIG<";
        objectArray[287] = "4\u0004{\"P>q\u0006h!94,\u0005grncuT?$9 ,\u0006r/\u00025.\u0001b";
        objectArray[288] = "N7J|(FLm\u001f3W\u025f 3\u0014\u007f1\\]*]\"&9^0Dy+KK!HCgVM5\u0012*1K\u0019//";
        objectArray[289] = "g\u007fG4~6g=J(v\u00070bN4}Pg?\u001dj.\u0007g~O zk#oX`j";
        objectArray[290] = "\u000br\tR;\u0005T}\u0012\u000bll]s\u000fj\u001d&2`\u0012[h\u0010@u\u0003WR";
        objectArray[291] = "& n7\u007fa+?~2O`z.aj#R*m:<O4e=;=+9z->\r-z,*l4unv.\u0001";
        objectArray[292] = "\u000b3\r\u0019HyP1@M2\u05510cFEMxJk\u001b\u001c@\u001e";
        objectArray[293] = "8lID\u0004\"8`\u000e@V\\zmT\u0014Y!ek4@^;a6^\u0000\u000fm{d4IZ1e;]\u001fGe\u007f\u0006";
        objectArray[294] = "]\u001d\u0010Xnv\u0000\u0016\u0011Sr\u0011\u023af\u0004Sv,\u0005_\u0016\u0000c+d";
        objectArray[295] = "\u00040SvV\nA2@u?\u0000\u001c1O&h_Ll\u0014JE\u000f\u0013-\u001aqP\r\u0014=";
        objectArray[296] = "t8Qs8\\p8\u0000*:;#eU.2lt>\u0005to;t8Qs8\\p8\u0000*:";
        objectArray[297] = "<\u000fr<f]#\f.:\t\u0018)\u0002v,\t\fh\u0001o6s\u00045XbP9\u000f>\u0007-9o\u0012j\u001d\u0010";
        objectArray[298] = "PC-\u0006\u0014`\u0011H%\u000bt%\u0003Y\n\u0006\u001231D\"\u001b\u0014^\fZu\u001f\u0019gTN/\u001btn\u0001H*Z\u001d8\u001c\u001c0g";
        objectArray[299] = "I\u000b\u000b\b\u0011DMI\rR\u0005&\u0015]f\u0019\u0001C\u0011S\u0000\u0017\u000fW\n";
        objectArray[300] = "XY\bX/\u0015\u0003[E\fU\u055bc\u0002D\u001bo\u0015Z\u001a\u0003\u00078";
        Object[] objectArray2 = objectArray;
        objectArray[301] = "\u0006\"\u0002Ta,\u0004yM\u0001r\u0013Zr\u000e[w\u007fh&K\u0003)-?|\u0012K|yOq\u001b\u0004\u0010";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Search.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                Search.k[n] = clazz = Class.forName(Search.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = Search.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Search.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Search.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = Search.l[n];
            int n2 = string.indexOf(8);
            Class clazz = Search.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Search.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Search.o(clazz3, string2, clazz2)) != null) {
                    Search.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Search.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Search.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Search.D(263789286858387L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method;
        }
        return null;
    }

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Search.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Search.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Search.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = Search.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = Search.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
                int n4 = string2.indexOf(8, ++n3);
                string = string2.substring(n3, n4);
                int n5 = -1;
                int n6 = n4;
                do {
                    ++n5;
                    ++n6;
                } while ((n6 = string2.indexOf(8, n6)) > -1);
                n2 = n5 - 1;
                classArray2 = new Class[n2];
                clazz2 = null;
                n6 = n4 + 1;
                for (int i = 0; i < n5; ++i) {
                    int n7 = string2.indexOf(8, n6);
                    clazz2 = Search.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Search.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Search.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Search.D(263789286858387L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Search.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Search.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Search.D(263789286858387L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchMethodException in ").append(clazz3.getName()).append(' ').append(clazz2.getName()).append(' ').append(string).append('(');
            int n8 = 0;
            while (n8 < n2) {
                stringBuffer.append(classArray2[n8].getName());
                if (++n8 >= n2) continue;
                stringBuffer.append(", ");
            }
            stringBuffer.append(')');
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Method)object;
    }

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00eb' || c == 't' || c == 'T' || c == '\u00f4') {
                field = Search.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 't' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Search.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'h' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fa' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Search.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Search" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Search.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle1() {
        try {
            return MethodHandles.lookup().findStatic(Search.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(Search.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

