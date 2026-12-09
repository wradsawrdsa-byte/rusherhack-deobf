/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.render.graphic.IGraphic;
import org.rusherhack.client.api.render.graphic.VectorGraphic;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.PanelItemBaseImpl;
import org.rusherhack.client.impl.Rusherhack$13;
import org.rusherhack.client.impl.Rusherhack$30;
import org.rusherhack.client.impl.RusherhackImpl21;
import org.rusherhack.client.impl.Rusherhack$95;
import org.rusherhack.client.impl.Rusherhack$118;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$156;
import org.rusherhack.client.impl.Rusherhack$229;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl18
extends PanelItemBaseImpl {
    private static Color method34;
    private final Rusherhack$118 string3;
    private final Rusherhack$95 field55;
    private final ColorSetting field228;
    private static final IGraphic field466;
    private final Rusherhack$13 string27;
    private static final IGraphic field270;
    private final Rusherhack$30 field280;
    private final Rusherhack$156 field86;
    private final Rusherhack$118 field329;
    private final Rusherhack$13 field374;
    private final Rusherhack$95 field252;
    private final Rusherhack$13 invoke123;
    private Color field313;
    private final Rusherhack$95 invoke46;
    private final Rusherhack$13 field630;
    private final Rusherhack$95 field352;
    private static final IGraphic method14;
    private static final long c;
    private static final String[] g;
    private static final String[] h;
    private static final Map i;
    private static final Object[] j;
    private static final String[] l;

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        Object object;
        block51: {
            RusherhackImpl18 c_5A063F;
            int n2;
            long l;
            block52: {
                CallSite callSite;
                block49: {
                    block50: {
                        block48: {
                            RusherhackImpl18 c_5A063F2;
                            block46: {
                                block47: {
                                    CallSite callSite2;
                                    block45: {
                                        CallSite callSite3;
                                        block43: {
                                            block44: {
                                                block41: {
                                                    block42: {
                                                        block39: {
                                                            block40: {
                                                                block37: {
                                                                    block38: {
                                                                        l = c ^ 0x41D3FAAAA1C9L;
                                                                        callSite = RusherhackImpl18.c("\u00e8", (long)-2777902747921905196L, (long)l);
                                                                        n2 = n;
                                                                        c_5A063F = this;
                                                                        try {
                                                                            try {
                                                                                callSite3 = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2777531139794189702L, (long)l), (double)d, (double)d2, (long)-2779529929912504527L, (long)l);
                                                                                if (callSite == false) break block37;
                                                                                if (callSite3 == false) break block38;
                                                                            }
                                                                            catch (class_151 class_1512) {
                                                                                throw RusherhackImpl18.c("\u00e8", (Object)class_1512, (long)-2779104152540606766L, (long)l);
                                                                            }
                                                                            return (boolean)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2777531139794189702L, (long)l), (double)d, (double)d2, (int)n2, (long)-2777442005986102788L, (long)l);
                                                                        }
                                                                        catch (class_151 class_1513) {
                                                                            throw RusherhackImpl18.c("\u00e8", (Object)class_1513, (long)-2779104152540606766L, (long)l);
                                                                        }
                                                                    }
                                                                    callSite3 = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2780106822473408136L, (long)l), (double)d, (double)d2, (long)-2779529929912504527L, (long)l);
                                                                }
                                                                try {
                                                                    try {
                                                                        if (callSite == false) break block39;
                                                                        if (callSite3 == false) break block40;
                                                                    }
                                                                    catch (class_151 class_1514) {
                                                                        throw RusherhackImpl18.c("\u00e8", (Object)class_1514, (long)-2779104152540606766L, (long)l);
                                                                    }
                                                                    return (boolean)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2780106822473408136L, (long)l), (double)d, (double)d2, (int)n2, (long)-2778092234238929404L, (long)l);
                                                                }
                                                                catch (class_151 class_1515) {
                                                                    throw RusherhackImpl18.c("\u00e8", (Object)class_1515, (long)-2779104152540606766L, (long)l);
                                                                }
                                                            }
                                                            callSite3 = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2779994513323442734L, (long)l), (double)d, (double)d2, (long)-2780789931756871693L, (long)l);
                                                        }
                                                        try {
                                                            try {
                                                                if (callSite == false) break block41;
                                                                if (callSite3 == false) break block42;
                                                            }
                                                            catch (class_151 class_1516) {
                                                                throw RusherhackImpl18.c("\u00e8", (Object)class_1516, (long)-2779104152540606766L, (long)l);
                                                            }
                                                            return (boolean)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2779994513323442734L, (long)l), (double)d, (double)d2, (int)n2, (long)-2777613858366812213L, (long)l);
                                                        }
                                                        catch (class_151 class_1517) {
                                                            throw RusherhackImpl18.c("\u00e8", (Object)class_1517, (long)-2779104152540606766L, (long)l);
                                                        }
                                                    }
                                                    callSite3 = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2776139121931330736L, (long)l), (double)d, (double)d2, (long)-2780789931756871693L, (long)l);
                                                }
                                                try {
                                                    try {
                                                        if (callSite == false) break block43;
                                                        if (callSite3 == false) break block44;
                                                    }
                                                    catch (class_151 class_1518) {
                                                        throw RusherhackImpl18.c("\u00e8", (Object)class_1518, (long)-2779104152540606766L, (long)l);
                                                    }
                                                    return (boolean)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2776139121931330736L, (long)l), (double)d, (double)d2, (int)n2, (long)-2777613858366812213L, (long)l);
                                                }
                                                catch (class_151 class_1519) {
                                                    throw RusherhackImpl18.c("\u00e8", (Object)class_1519, (long)-2779104152540606766L, (long)l);
                                                }
                                            }
                                            try {
                                                callSite2 = RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2776043061481972271L, (long)l);
                                                if (callSite == false) break block45;
                                                callSite3 = RusherhackImpl18.c("\u00e6", (Object)callSite2, (double)d, (double)d2, (long)-2780789931756871693L, (long)l);
                                            }
                                            catch (class_151 class_15110) {
                                                throw RusherhackImpl18.c("\u00e8", (Object)class_15110, (long)-2779104152540606766L, (long)l);
                                            }
                                        }
                                        try {
                                            if (callSite3 != false) {
                                                return (boolean)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2776043061481972271L, (long)l), (double)d, (double)d2, (int)n2, (long)-2777613858366812213L, (long)l);
                                            }
                                        }
                                        catch (class_151 class_15111) {
                                            throw RusherhackImpl18.c("\u00e8", (Object)class_15111, (long)-2779104152540606766L, (long)l);
                                        }
                                        try {
                                            c_5A063F2 = c_5A063F;
                                            if (callSite == false) break block46;
                                            callSite2 = RusherhackImpl18.c("k", (Object)c_5A063F2, (long)-2778160466082172425L, (long)l);
                                        }
                                        catch (class_151 class_15112) {
                                            throw RusherhackImpl18.c("\u00e8", (Object)class_15112, (long)-2779104152540606766L, (long)l);
                                        }
                                    }
                                    try {
                                        try {
                                            try {
                                                if (callSite2 == null) break block47;
                                                object = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2778160466082172425L, (long)l), (double)d, (double)d2, (long)-2780789931756871693L, (long)l);
                                                if (callSite == false) break block48;
                                            }
                                            catch (class_151 class_15113) {
                                                throw RusherhackImpl18.c("\u00e8", (Object)class_15113, (long)-2779104152540606766L, (long)l);
                                            }
                                            if (object == false) break block47;
                                        }
                                        catch (class_151 class_15114) {
                                            throw RusherhackImpl18.c("\u00e8", (Object)class_15114, (long)-2779104152540606766L, (long)l);
                                        }
                                        return (boolean)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2778160466082172425L, (long)l), (double)d, (double)d2, (int)n2, (long)-2777613858366812213L, (long)l);
                                    }
                                    catch (class_151 class_15115) {
                                        throw RusherhackImpl18.c("\u00e8", (Object)class_15115, (long)-2779104152540606766L, (long)l);
                                    }
                                }
                                c_5A063F2 = c_5A063F;
                            }
                            object = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F2, (long)-2780286722114184405L, (long)l), (double)d, (double)d2, (long)-2776686568446952285L, (long)l);
                        }
                        try {
                            try {
                                if (callSite == false) break block49;
                                if (object == false) break block50;
                            }
                            catch (class_151 class_15116) {
                                throw RusherhackImpl18.c("\u00e8", (Object)class_15116, (long)-2779104152540606766L, (long)l);
                            }
                            return (boolean)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2780286722114184405L, (long)l), (double)d, (double)d2, (int)n2, (long)-2777000840404046142L, (long)l);
                        }
                        catch (class_151 class_15117) {
                            throw RusherhackImpl18.c("\u00e8", (Object)class_15117, (long)-2779104152540606766L, (long)l);
                        }
                    }
                    object = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2778838590904478983L, (long)l), (double)d, (double)d2, (long)-2776686568446952285L, (long)l);
                }
                try {
                    try {
                        if (callSite == false) break block51;
                        if (object == false) break block52;
                    }
                    catch (class_151 class_15118) {
                        throw RusherhackImpl18.c("\u00e8", (Object)class_15118, (long)-2779104152540606766L, (long)l);
                    }
                    return (boolean)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2778838590904478983L, (long)l), (double)d, (double)d2, (int)n2, (long)-2777000840404046142L, (long)l);
                }
                catch (class_151 class_15119) {
                    throw RusherhackImpl18.c("\u00e8", (Object)class_15119, (long)-2779104152540606766L, (long)l);
                }
            }
            RusherhackImpl18 c_5A063F3 = c_5A063F;
            double d3 = d;
            RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F3, (long)-2780343101743873375L, (long)l), (double)d, (double)d2, (int)n2, (long)-2777775147986487914L, (long)l);
            RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2775502302272085496L, (long)l), (double)d3, (double)d2, (int)n2, (long)-2777775147986487914L, (long)l);
            RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2777842560147030374L, (long)l), (double)d, (double)d2, (int)n2, (long)-2777775147986487914L, (long)l);
            RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-2778654899937794620L, (long)l), (double)d, (double)d2, (int)n2, (long)-2777775147986487914L, (long)l);
            object = super.mouseClicked(d3, d2, n2);
        }
        return (boolean)object;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        Object object;
        block26: {
            RusherhackImpl18 c_5A063F;
            int n4;
            block27: {
                CallSite callSite;
                long l;
                block24: {
                    block25: {
                        block22: {
                            block23: {
                                block20: {
                                    block21: {
                                        l = c ^ 0x1C25C00D539CL;
                                        callSite = RusherhackImpl18.c("\u00e8", (long)3109654028702677889L, (long)l);
                                        n4 = n3;
                                        c_5A063F = this;
                                        try {
                                            try {
                                                object = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)3116316498562298100L, (long)l), (int)n, (int)n2, (int)n4, (long)3108213184453938256L, (long)l);
                                                if (callSite == false) break block20;
                                                if (object != false) {
                                                }
                                                break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw RusherhackImpl18.c("\u00e8", (Object)class_1512, (long)3115363433108143239L, (long)l);
                                            }
                                            return (4 ^ 5) != 0;
                                        }
                                        catch (class_151 class_1513) {
                                            throw RusherhackImpl18.c("\u00e8", (Object)class_1513, (long)3115363433108143239L, (long)l);
                                        }
                                    }
                                    object = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)3111480099450179677L, (long)l), (int)n, (int)n2, (int)n4, (long)3108213184453938256L, (long)l);
                                }
                                try {
                                    try {
                                        if (callSite == false) break block22;
                                        if (object != false) {
                                        }
                                        break block23;
                                    }
                                    catch (class_151 class_1514) {
                                        throw RusherhackImpl18.c("\u00e8", (Object)class_1514, (long)3115363433108143239L, (long)l);
                                    }
                                    return 5 >> 2;
                                }
                                catch (class_151 class_1515) {
                                    throw RusherhackImpl18.c("\u00e8", (Object)class_1515, (long)3115363433108143239L, (long)l);
                                }
                            }
                            object = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)3109246393082875087L, (long)l), (int)n, (int)n2, (int)n4, (long)3108213184453938256L, (long)l);
                        }
                        try {
                            try {
                                if (callSite == false) break block24;
                                if (object != false) {
                                }
                                break block25;
                            }
                            catch (class_151 class_1516) {
                                throw RusherhackImpl18.c("\u00e8", (Object)class_1516, (long)3115363433108143239L, (long)l);
                            }
                            return (3 & 5) != 0;
                        }
                        catch (class_151 class_1517) {
                            throw RusherhackImpl18.c("\u00e8", (Object)class_1517, (long)3115363433108143239L, (long)l);
                        }
                    }
                    object = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)3108998737258141585L, (long)l), (int)n, (int)n2, (int)n4, (long)3108213184453938256L, (long)l);
                }
                try {
                    try {
                        if (callSite == false) break block26;
                        if (object != false) {
                        }
                        break block27;
                    }
                    catch (class_151 class_1518) {
                        throw RusherhackImpl18.c("\u00e8", (Object)class_1518, (long)3115363433108143239L, (long)l);
                    }
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1519) {
                    throw RusherhackImpl18.c("\u00e8", (Object)class_1519, (long)3115363433108143239L, (long)l);
                }
            }
            object = super.keyTyped(n, n2, n4);
        }
        return (boolean)object;
    }

    @Override
    public double getHeight(boolean bl) {
        long l = c ^ 0x11D4379103F8L;
        boolean bl2 = bl;
        RusherhackImpl18 c_5A063F = this;
        return super.getHeight(bl2) + RusherhackImpl18.c("k", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)8881498760068499445L, (long)l), (long)8881378938783362822L, (long)l) + 1.0;
    }

    private void field344() {
        RusherhackImpl18 c_5A063F;
        RusherhackImpl18 c_5A063F2;
        long l;
        block19: {
            block20: {
                block18: {
                    CallSite callSite;
                    block17: {
                        CallSite callSite2;
                        block16: {
                            RusherhackImpl18 c_5A063F3;
                            block14: {
                                block15: {
                                    l = c ^ 0x5470BE0BB22EL;
                                    callSite2 = RusherhackImpl18.c("\u00e8", (long)-3848891543995180493L, (long)l);
                                    c_5A063F2 = callSite;
                                    try {
                                        try {
                                            try {
                                                c_5A063F3 = c_5A063F2;
                                                if (callSite2 == false) break block14;
                                                if (RusherhackImpl18.c("k", (Object)c_5A063F3, (long)-3851442137596925632L, (long)l) == null) break block15;
                                            }
                                            catch (class_151 class_1512) {
                                                throw RusherhackImpl18.c("\u00e8", (Object)class_1512, (long)-3852346949581660875L, (long)l);
                                            }
                                            callSite = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F2, (long)-3850486896477922945L, (long)l), (long)-3849979950931257268L, (long)l), (Object)RusherhackImpl18.c("k", (Object)c_5A063F2, (long)-3851442137596925632L, (long)l), (long)-3849453907960130452L, (long)l);
                                            if (callSite2 == false) break block16;
                                        }
                                        catch (class_151 class_1513) {
                                            throw RusherhackImpl18.c("\u00e8", (Object)class_1513, (long)-3852346949581660875L, (long)l);
                                        }
                                        if (callSite == false) break block15;
                                    }
                                    catch (class_151 class_1514) {
                                        throw RusherhackImpl18.c("\u00e8", (Object)class_1514, (long)-3852346949581660875L, (long)l);
                                    }
                                    return;
                                }
                                RusherhackImpl18 c_5A063F4 = c_5A063F2;
                                c_5A063F3 = c_5A063F4;
                                RusherhackImpl18.c("\u00d6", (Object)c_5A063F4, (Color)((Object)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F4, (long)-3850486896477922945L, (long)l), (long)-3850912532922197617L, (long)l)), (long)-3851442137596925632L, (long)l);
                            }
                            callSite = RusherhackImpl18.c("k", (Object)RusherhackImpl18.c("k", (Object)c_5A063F3, (long)-3849680996528402019L, (long)l), (long)-3849296893818063117L, (long)l);
                        }
                        try {
                            try {
                                try {
                                    if (callSite2 == false) break block17;
                                    if (callSite != false) break block18;
                                }
                                catch (class_151 class_1515) {
                                    throw RusherhackImpl18.c("\u00e8", (Object)class_1515, (long)-3852346949581660875L, (long)l);
                                }
                                c_5A063F = c_5A063F2;
                                if (callSite2 == false) break block19;
                            }
                            catch (class_151 class_1516) {
                                throw RusherhackImpl18.c("\u00e8", (Object)class_1516, (long)-3852346949581660875L, (long)l);
                            }
                            callSite = RusherhackImpl18.c("k", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-3851696776529300833L, (long)l), (long)-3851824957202304011L, (long)l);
                        }
                        catch (class_151 class_1517) {
                            throw RusherhackImpl18.c("\u00e8", (Object)class_1517, (long)-3852346949581660875L, (long)l);
                        }
                    }
                    if (callSite == false) break block20;
                }
                return;
            }
            c_5A063F = c_5A063F2;
        }
        RusherhackImpl18 c_5A063F5 = c_5A063F2;
        RusherhackImpl18.c("\u00d6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-3851696776529300833L, (long)l), (float)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F5, (long)-3850486896477922945L, (long)l), (long)-3848786169965808860L, (long)l), (long)-3852537260919439753L, (long)l);
        CallSite callSite = RusherhackImpl18.c("\u00e8", (int)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-3850486896477922945L, (long)l), (long)-3846989069900853468L, (long)l), (int)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F2, (long)-3850486896477922945L, (long)l), (long)-3848973150126549476L, (long)l), (int)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F2, (long)-3850486896477922945L, (long)l), (long)-3850985569768722790L, (long)l), null, (long)-3852600546834964105L, (long)l);
        RusherhackImpl18.c("\u00d6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F5, (long)-3849680996528402019L, (long)l), (double)((double)(RusherhackImpl18.c("k", (Object)RusherhackImpl18.c("k", (Object)c_5A063F2, (long)-3849680996528402019L, (long)l), (long)-3850053087222073700L, (long)l) * callSite[4 ^ 5])), (long)-3847147203911746085L, (long)l);
        RusherhackImpl18.c("\u00d6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)-3849680996528402019L, (long)l), (double)((double)(RusherhackImpl18.c("k", (Object)RusherhackImpl18.c("k", (Object)c_5A063F2, (long)-3849680996528402019L, (long)l), (long)-3850053087222073700L, (long)l) * (1.0f - callSite[2]))), (long)-3846501472796327853L, (long)l);
    }

    public RusherhackImpl18(PanelBase<?> panelBase, RusherhackImpl21 c_64E3A0, ColorSetting object) {
        Object object2;
        reference v25;
        Object object3;
        Rusherhack$13 c_12A66E;
        Rusherhack$13 c_12A66E2;
        CallSite callSite;
        long l;
        block11: {
            block10: {
                block9: {
                    Object object4;
                    Object object5;
                    l = c ^ 0x21E7C4D66D4CL;
                    callSite = RusherhackImpl18.c("\u00e8", (long)1579959274178846480L, (long)l);
                    RusherhackImpl18 c_5A063F = object5;
                    object5 = object;
                    Object object6 = object = c_5A063F;
                    RusherhackImpl18.c("\u00d6", (Object)object, null, (long)1580368054675420706L, (long)l);
                    ((RusherhackImpl18)object).field228 = object5;
                    Object object8 = object;
                    object8 = object;
                    ((RusherhackImpl18)object).field280 = new Rusherhack$30((RusherhackImpl18)object8, 3 & 5, (RusherhackImpl18)object8);
                    Object object10 = object;
                    object10 = object;
                    ((RusherhackImpl18)object7).field86 = new Rusherhack$156((RusherhackImpl18)object10, (double)(RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1581143972397944575L, (long)l), (long)1579559067913403474L, (long)l) + 2.0), (RusherhackImpl18)object10);
                    Object object12 = object;
                    object12 = object;
                    ((RusherhackImpl18)object).field352 = new Rusherhack$95((RusherhackImpl18)object12, (double)(RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1580327680999026173L, (long)l), (long)1579559067913403474L, (long)l) + 2.0), (RusherhackImpl18)object12, (Rusherhack$229)((Object)RusherhackImpl18.c("\u00ee", (long)1580107535455427749L, (long)l)));
                    Object object14 = object;
                    object14 = object;
                    ((RusherhackImpl18)object).field55 = new Rusherhack$95((RusherhackImpl18)object14, (double)(RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1580327680999026173L, (long)l), (long)1579559067913403474L, (long)l) + 2.0), (RusherhackImpl18)object14, (Rusherhack$229)((Object)RusherhackImpl18.c("\u00ee", (long)1584993825537187537L, (long)l)));
                    Object object16 = object;
                    object16 = object;
                    ((RusherhackImpl18)object).invoke46 = new Rusherhack$95((RusherhackImpl18)object16, (double)(RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1580327680999026173L, (long)l), (long)1579559067913403474L, (long)l) + 2.0), (RusherhackImpl18)object16, (Rusherhack$229)((Object)RusherhackImpl18.c("\u00ee", (long)1581852071962117005L, (long)l)));
                    Object object18 = object;
                    object18 = object;
                    ((RusherhackImpl18)object).string27 = new Rusherhack$13((RusherhackImpl18)object18, (double)(RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1580228608971960663L, (long)l), (long)1579559067913403474L, (long)l) + 1.0), (RusherhackImpl18)object18, (Rusherhack$95)((Object)RusherhackImpl18.c("k", (Object)object, (long)1580228608971960663L, (long)l)));
                    Object object20 = object;
                    object20 = object;
                    ((RusherhackImpl18)object).invoke123 = new Rusherhack$13((RusherhackImpl18)object20, (double)(RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1580228608971960663L, (long)l), (long)1579559067913403474L, (long)l) + 1.0), (RusherhackImpl18)object20, (Rusherhack$95)((Object)RusherhackImpl18.c("k", (Object)object, (long)1584224840800999381L, (long)l)));
                    Object object22 = object;
                    object22 = object;
                    ((RusherhackImpl18)object).field630 = new Rusherhack$13((RusherhackImpl18)object22, (double)(RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1580228608971960663L, (long)l), (long)1579559067913403474L, (long)l) + 1.0), (RusherhackImpl18)object22, (Rusherhack$95)((Object)RusherhackImpl18.c("k", (Object)object, (long)1584391578696356180L, (long)l)));
                    if (callSite == false) {
                        block8: {
                            try {
                                if (RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object6, (long)1581369330077976093L, (long)l), (long)1580700685841312846L, (long)l) == false) break block8;
                                Object object23 = object;
                                object23 = object;
                                ((RusherhackImpl18)object).field252 = new Rusherhack$95((RusherhackImpl18)object23, (double)(RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1580583811608317476L, (long)l), (long)1579559067913403474L, (long)l) + 2.0), (RusherhackImpl18)object23, (Rusherhack$229)((Object)RusherhackImpl18.c("\u00ee", (long)1580692048367501745L, (long)l)));
                                break block9;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl18.c("\u00e8", (Object)class_1512, (long)1579570822765199959L, (long)l);
                            }
                        }
                        object6 = object;
                    }
                    object4 = object6;
                    ((RusherhackImpl18)object6).field252 = null;
                }
                try {
                    Rusherhack$13 c_12A66E3;
                    Rusherhack$13 c_12A66E = c_12A66E3;
                    c_12A66E = c_12A66E3;
                    object3 = object;
                    if (RusherhackImpl18.c("k", (Object)object3, (long)1582063034981924210L, (long)l) == null) break block10;
                    v25 = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1582063034981924210L, (long)l), (long)1579559067913403474L, (long)l) + 2.0;
                    object2 = object;
                    break block11;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl18.c("\u00e8", (Object)class_1513, (long)1579570822765199959L, (long)l);
                }
            }
            v25 = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1580583811608317476L, (long)l), (long)1579559067913403474L, (long)l) + 2.0;
            object2 = object;
        }
        c_12A66E2((RusherhackImpl18)object3, (double)v25, (RusherhackImpl18)object2, (double)(RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1581143972397944575L, (long)l), (long)1584479647844860834L, (long)l) - 26.0));
        ((RusherhackImpl18)object4).field374 = c_12A66E;
        Object object24 = object;
        long unused0 = 0x2507B52D9C61FE7BL ^ l;
        Object object25 = object;
        ((RusherhackImpl18)object).string3 = new Rusherhack$118((RusherhackImpl18)object, (String)((Object)RusherhackImpl18.c("\u00e8", "\\Io_", (long)1581627351742284835L, (long)l)), (double)(RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1581143972397944575L, (long)l), (long)1584479647844860834L, (long)l) - 25.0), (double)RusherhackImpl18.c("k", (Object)RusherhackImpl18.c("k", (Object)object, (long)1582272149915429185L, (long)l), (long)1582117127649100210L, (long)l), (RusherhackImpl18)object25, (Rusherhack$13)((Object)RusherhackImpl18.c("k", (Object)object, (long)1582272149915429185L, (long)l)), iClickable -> {
            long l = c ^ 0x6A26F0370D9EL;
            RusherhackImpl18 c_5A063F = iClickable2;
            IClickable iClickable2 = iClickable;
            iClickable = c_5A063F;
            RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)RusherhackImpl18.c("\u00ee", (long)8443385918723468014L, (long)l), (long)8447363137120280539L, (long)l), (Object)RusherhackImpl18.c("\u00e6", (Object)iClickable2, (long)8441911333580575887L, (long)l), (long)8447453816765537366L, (long)l);
            RusherhackImpl18.c("v", (Color)((Object)RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)iClickable, (long)8439865307088004815L, (long)l), (long)8440345999446206460L, (long)l)), (long)8440477012112225887L, (long)l);
            return RusherhackImpl18.c("\u00e8", (3 & 5) != 0, (long)8446564089814520764L, (long)l);
        }, (IGraphic)((Object)RusherhackImpl18.c("\u00ee", (long)1584638027088904838L, (long)l)));
        Object object26 = object;
        long unused1 = 0x3D6B0E6F96CACD45L ^ l;
        Object object27 = object;
        ((RusherhackImpl18)object).field329 = new Rusherhack$118((RusherhackImpl18)object, (String)((Object)RusherhackImpl18.c("\u00e8", "h+K>]", (long)1582365419238588501L, (long)l)), (double)(RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)1581143972397944575L, (long)l), (long)1584479647844860834L, (long)l) - 12.0), (double)RusherhackImpl18.c("k", (Object)RusherhackImpl18.c("k", (Object)object, (long)1582272149915429185L, (long)l), (long)1582117127649100210L, (long)l), (RusherhackImpl18)object27, (Rusherhack$13)((Object)RusherhackImpl18.c("k", (Object)object, (long)1582272149915429185L, (long)l)), iClickable -> {
            Object object;
            Object object2;
            long l;
            block14: {
                block12: {
                    Object object3;
                    CallSite callSite;
                    block13: {
                        block11: {
                            l = c ^ 0x4E93C12A42ADL;
                            RusherhackImpl18 c_5A063F = object4;
                            Object object4 = iClickable;
                            iClickable = c_5A063F;
                            object4 = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)RusherhackImpl18.c("\u00ee", (long)4188288791499335133L, (long)l), (long)4181650190267437288L, (long)l), (long)4183936280665236307L, (long)l);
                            callSite = RusherhackImpl18.c("\u00e8", (long)4185787350603295408L, (long)l);
                            object2 = RusherhackImpl18.c("\u00ee", (long)4184334067867711852L, (long)l);
                            try {
                                object3 = object4;
                                if (callSite == false) break block11;
                                if (object3 == null) break block12;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl18.c("\u00e8", (Object)class_1512, (long)4182344592051531190L, (long)l);
                            }
                            object3 = object4;
                        }
                        try {
                            try {
                                if (callSite == false) break block13;
                                if (RusherhackImpl18.c("\u00e6", (Object)object3, (long)4185055963994457661L, (long)l) != false) break block12;
                            }
                            catch (class_151 class_1513) {
                                throw RusherhackImpl18.c("\u00e8", (Object)class_1513, (long)4182344592051531190L, (long)l);
                            }
                            object3 = object4;
                        }
                        catch (class_151 class_1514) {
                            throw RusherhackImpl18.c("\u00e8", (Object)class_1514, (long)4182344592051531190L, (long)l);
                        }
                    }
                    object = object4 = RusherhackImpl18.c("\u00e8", (Object)object3, (long)4182769926931915078L, (long)l);
                    try {
                        if (callSite == false) break block14;
                        if (object == null) break block12;
                    }
                    catch (class_151 class_1515) {
                        throw RusherhackImpl18.c("\u00e8", (Object)class_1515, (long)4182344592051531190L, (long)l);
                    }
                    object2 = object4;
                }
                object = object2;
            }
            try {
                if (object != null) {
                    RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)iClickable, (long)4184768137448843772L, (long)l), (Object)object2, (long)4184865377241631332L, (long)l);
                    return RusherhackImpl18.c("\u00e8", (boolean)(5 >> 2), (long)4182469649275444367L, (long)l);
                }
            }
            catch (class_151 class_1516) {
                throw RusherhackImpl18.c("\u00e8", (Object)class_1516, (long)4182344592051531190L, (long)l);
            }
            return RusherhackImpl18.c("\u00e8", (boolean)false, (long)4182469649275444367L, (long)l);
        }, (IGraphic)((Object)RusherhackImpl18.c("\u00ee", (long)1578934703496796430L, (long)l)));
        if (callSite != false) {
            boolean bl;
            try {
                bl = RusherhackImpl18.c("\u00e8", (long)1579105288791821114L, (long)l) == false;
            }
            catch (class_151 class_1514) {
                throw RusherhackImpl18.c("\u00e8", (Object)class_1514, (long)1579570822765199959L, (long)l);
            }
            RusherhackImpl18.c("\u00e8", (boolean)bl, (long)1578569003512976766L, (long)l);
        }
    }

    @Override
    public boolean charTyped(char c) {
        Object object;
        block26: {
            RusherhackImpl18 c_5A063F;
            char c2;
            block27: {
                CallSite callSite;
                long l;
                block24: {
                    block25: {
                        block22: {
                            block23: {
                                block20: {
                                    block21: {
                                        l = RusherhackImpl18.c ^ 0x441888447BDEL;
                                        callSite = RusherhackImpl18.c("\u00e8", (long)244863302220796867L, (long)l);
                                        c2 = c;
                                        c_5A063F = this;
                                        try {
                                            try {
                                                object = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)251420262174005430L, (long)l), (char)c2, (long)243972922584859518L, (long)l);
                                                if (callSite == false) break block20;
                                                if (object != false) {
                                                }
                                                break block21;
                                            }
                                            catch (class_151 class_1512) {
                                                throw RusherhackImpl18.c("\u00e8", (Object)class_1512, (long)250414546604250309L, (long)l);
                                            }
                                            return 3 >> 1;
                                        }
                                        catch (class_151 class_1513) {
                                            throw RusherhackImpl18.c("\u00e8", (Object)class_1513, (long)250414546604250309L, (long)l);
                                        }
                                    }
                                    object = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)246689276591732767L, (long)l), (char)c2, (long)243972922584859518L, (long)l);
                                }
                                try {
                                    try {
                                        if (callSite == false) break block22;
                                        if (object != false) {
                                        }
                                        break block23;
                                    }
                                    catch (class_151 class_1514) {
                                        throw RusherhackImpl18.c("\u00e8", (Object)class_1514, (long)250414546604250309L, (long)l);
                                    }
                                    return 5 >> 2;
                                }
                                catch (class_151 class_1515) {
                                    throw RusherhackImpl18.c("\u00e8", (Object)class_1515, (long)250414546604250309L, (long)l);
                                }
                            }
                            object = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)244350119918937229L, (long)l), (char)c2, (long)243972922584859518L, (long)l);
                        }
                        try {
                            try {
                                if (callSite == false) break block24;
                                if (object != false) {
                                }
                                break block25;
                            }
                            catch (class_151 class_1516) {
                                throw RusherhackImpl18.c("\u00e8", (Object)class_1516, (long)250414546604250309L, (long)l);
                            }
                            return (4 ^ 5) != 0;
                        }
                        catch (class_151 class_1517) {
                            throw RusherhackImpl18.c("\u00e8", (Object)class_1517, (long)250414546604250309L, (long)l);
                        }
                    }
                    object = RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)245228323198861267L, (long)l), (char)c2, (long)243972922584859518L, (long)l);
                }
                try {
                    try {
                        if (callSite == false) break block26;
                        if (object != false) {
                        }
                        break block27;
                    }
                    catch (class_151 class_1518) {
                        throw RusherhackImpl18.c("\u00e8", (Object)class_1518, (long)250414546604250309L, (long)l);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1519) {
                    throw RusherhackImpl18.c("\u00e8", (Object)class_1519, (long)250414546604250309L, (long)l);
                }
            }
            object = super.charTyped(c2);
        }
        return (boolean)object;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        RusherhackImpl18 c_5A063F;
        int n2;
        long l;
        block4: {
            RusherhackImpl18 c_5A063F2;
            block5: {
                l = c ^ 0x49AE402C49BDL;
                CallSite callSite = RusherhackImpl18.c("\u00e8", (long)3532757620023517600L, (long)l);
                n2 = n;
                c_5A063F2 = this;
                try {
                    try {
                        RusherhackImpl18 c_5A063F3 = c_5A063F2;
                        c_5A063F = c_5A063F3;
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F3, (long)3530877466924919310L, (long)l), (double)d, (double)d2, (int)n2, (long)3534802983319496565L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F3, (long)3539578543876065548L, (long)l), (double)d, (double)d2, (int)n2, (long)3538220721770436309L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F3, (long)3539672925765686694L, (long)l), (double)d, (double)d2, (int)n2, (long)3534475736599420507L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F3, (long)3534521212408509220L, (long)l), (double)d, (double)d2, (int)n2, (long)3534475736599420507L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F3, (long)3534635173744948645L, (long)l), (double)d, (double)d2, (int)n2, (long)3534475736599420507L, (long)l);
                        if (callSite == false) break block4;
                        if (RusherhackImpl18.c("k", (Object)c_5A063F, (long)3532499667200088451L, (long)l) == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl18.c("\u00e8", (Object)class_1512, (long)3538328485964015270L, (long)l);
                    }
                    RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F2, (long)3532499667200088451L, (long)l), (double)d, (double)d2, (int)n2, (long)3534475736599420507L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl18.c("\u00e8", (Object)class_1513, (long)3538328485964015270L, (long)l);
                }
            }
            c_5A063F = c_5A063F2;
        }
        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)3539324440961592021L, (long)l), (double)d, (double)d2, (int)n2, (long)3534269373859074205L, (long)l);
        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)3535157627250920060L, (long)l), (double)d, (double)d2, (int)n2, (long)3534269373859074205L, (long)l);
        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)3532817263964952302L, (long)l), (double)d, (double)d2, (int)n2, (long)3534269373859074205L, (long)l);
        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)3532005640275348912L, (long)l), (double)d, (double)d2, (int)n2, (long)3534269373859074205L, (long)l);
        double d3 = d;
        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)3539380196478088031L, (long)l), (double)d3, (double)d2, (int)n2, (long)3534269373859074205L, (long)l);
        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)c_5A063F, (long)3538595088105683597L, (long)l), (double)d, (double)d2, (int)n2, (long)3534269373859074205L, (long)l);
        super.mouseReleased(d3, d2, n2);
    }

    @Override
    public void render(RenderContext object, double d, double d2) {
        Object object2;
        long l;
        block4: {
            block5: {
                l = c ^ 0x78B74C38D1FBL;
                CallSite callSite = RusherhackImpl18.c("\u00e8", (long)-6250766143290934810L, (long)l);
                RusherhackImpl18 c_5A063F = object3;
                Object object3 = object;
                object = c_5A063F;
                try {
                    try {
                        Object object4 = object;
                        object2 = object4;
                        RusherhackImpl18.c("\u00e6", (Object)object4, (long)-6250907641754934621L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object4, (long)-6249303858352672184L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6250096873120074579L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object4, (long)-6243912165103283894L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6242006835252499663L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object4, (long)-6243888091828826656L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6248465325137181365L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object4, (long)-6247876650866463902L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6248465325137181365L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object4, (long)-6247694519807005213L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6248465325137181365L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object4, (long)-6244234515048615277L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6242064988241063511L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object4, (long)-6248368206103621062L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6242064988241063511L, (long)l);
                        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object4, (long)-6250671323569516888L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6242064988241063511L, (long)l);
                        if (callSite == false) break block4;
                        if (RusherhackImpl18.c("k", (Object)object2, (long)-6249935656912354875L, (long)l) == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl18.c("\u00e8", (Object)class_1512, (long)-6242945539121119520L, (long)l);
                    }
                    RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object, (long)-6249935656912354875L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6248465325137181365L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl18.c("\u00e8", (Object)class_1513, (long)-6242945539121119520L, (long)l);
                }
            }
            Object object5 = object;
            object2 = object5;
            RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object5, (long)-6250427338918636042L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6242064988241063511L, (long)l);
            RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object5, (long)-6244145705729627367L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6247651019740257353L, (long)l);
        }
        RusherhackImpl18.c("\u00e6", (Object)RusherhackImpl18.c("k", (Object)object2, (long)-6242643967491464501L, (long)l), (Object)object3, (double)d, (double)d2, (long)-6247651019740257353L, (long)l);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x6398;
        if (h[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])i.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    i.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl18", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = g[n2].getBytes("ISO-8859-1");
            RusherhackImpl18.h[n2] = RusherhackImpl18.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return h[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl18.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int q(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (RusherhackImpl18.l[n3] != null) {
            return n3;
        }
        Object object = j[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 38;
            case 1 -> 52;
            case 2 -> 44;
            case 3 -> 6;
            case 4 -> 15;
            case 5 -> 42;
            case 6 -> 18;
            case 7 -> 57;
            case 8 -> 1;
            case 9 -> 7;
            case 10 -> 10;
            case 11 -> 19;
            case 12 -> 2;
            case 13 -> 24;
            case 14 -> 39;
            case 15 -> 48;
            case 16 -> 61;
            case 17 -> 60;
            case 18 -> 34;
            case 19 -> 54;
            case 20 -> 5;
            case 21 -> 8;
            case 22 -> 55;
            case 23 -> 47;
            case 24 -> 21;
            case 25 -> 22;
            case 26 -> 43;
            case 27 -> 45;
            case 28 -> 3;
            case 29 -> 63;
            case 30 -> 35;
            case 31 -> 51;
            case 32 -> 46;
            case 33 -> 37;
            case 34 -> 40;
            case 35 -> 32;
            case 36 -> 29;
            case 37 -> 25;
            case 38 -> 28;
            case 39 -> 30;
            case 40 -> 41;
            case 41 -> 16;
            case 42 -> 58;
            case 43 -> 17;
            case 44 -> 56;
            case 45 -> 12;
            case 46 -> 53;
            case 47 -> 4;
            case 48 -> 0;
            case 49 -> 11;
            case 50 -> 59;
            case 51 -> 50;
            case 52 -> 23;
            case 53 -> 13;
            case 54 -> 33;
            case 55 -> 14;
            case 56 -> 27;
            case 57 -> 20;
            case 58 -> 26;
            case 59 -> 49;
            case 60 -> 62;
            case 61 -> 9;
            case 62 -> 31;
            default -> 36;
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
        RusherhackImpl18.l[n3] = new String(cArray);
        return n3;
    }

    private static void f() {
        Object[] objectArray = j;
        j[0] = "\u00123e<J2\u000e)g`P&\u001e*,qT.\u0018/v<Q*\r-,\u055b";
        objectArray[1] = "I.<\u0019(YU4>E2ME7uT6EC2/\u00193AV0u\u01d1";
        objectArray[2] = "~`vhG\u0014bzt4]\u0000ry?%Y\bt|eh\\\fa~?\u016e";
        objectArray[3] = Boolean.TYPE;
        RusherhackImpl18.l[3] = "java/lang/Boolean";
        objectArray[4] = "e\u000eE\u000eYGe\u000eRRUH\u007fERLU]x4\u0000\u0015\u0005";
        objectArray[5] = Character.TYPE;
        RusherhackImpl18.l[5] = "java/lang/Character";
        objectArray[6] = "\u001d\u0015$2pp\u0001\u000f&njd\u0011\fm\u007fnl\u0017\t72cu\u001bI0yvq\u001b\t$2Aj\u001e\b1Ogq\u0006\u000e-{";
        objectArray[7] = "?7\u0004&5;?7\u0013z94%|\u0013d9!\"\rC8a";
        objectArray[8] = "Q+<#v\fZ$-l\u000b\u0014I#$%";
        objectArray[9] = Void.TYPE;
        RusherhackImpl18.l[9] = "java/lang/Void";
        objectArray[10] = "e1EsMxe1R/Aw\u007fzR1Abx\u000b\u0002l\u0010";
        objectArray[11] = "d:[<[\u0010o5Js7\u0013a7H<\u001b";
        objectArray[12] = "%V\u0016\u0014\u0013\u001d8CN6R\u0010 E";
        objectArray[13] = "PN(B.NLT*\u001e4Z\\Wa\u000f0RZR;B=KV\u0012\b\u00003Y^P<";
        objectArray[14] = "-\u0014\u0005eeh1\u000e\u00079\u007f|!\rL(xo'H\u0017?~q1H!${r03\u0016\"{n";
        objectArray[15] = "]\u0002U\u0016A2A\u0018WJ[&Q\u001b\u001c[\\5W^A]G3[\u001eU\u0016`\"F\u0004[VT";
        objectArray[16] = "\u00171\r:]\u0014\u001c>\u001cu<\u001a\u00175\u0018/";
        objectArray[17] = "i\u000f/\r\"Wu\u0015-Q8Ce\u0016f@<Kc\u0013<\r9Ov\u0011f\u053b";
        objectArray[18] = Double.TYPE;
        RusherhackImpl18.l[18] = "java/lang/Double";
        objectArray[19] = Integer.TYPE;
        RusherhackImpl18.l[19] = "java/lang/Integer";
        objectArray[20] = "d}JN*\u0010xgH\u00120\u0004hd\u0003\u00034\fnaYN1\b{c\u0003\u045e";
        objectArray[21] = "H\u007fl\"\u00045Ten~\u001e!Df%o\u001a)Bc\u007f\"\u001f-Wa%\u029b";
        objectArray[22] = "yfyX2Ve|{\u0004(Bu\u007f0\u0015,JszjX)Nfx0\u013f";
        objectArray[23] = "Ek";
        objectArray[24] = "\u000eT";
        objectArray[25] = Float.TYPE;
        RusherhackImpl18.l[25] = "java/lang/Float";
        objectArray[26] = "`z!Y*>|`#\u00050*lch\u00144\"jf2Y1&\u007fdh\u03a9";
        objectArray[27] = "\t\u0018k^6r\u0015\u0002i\u0002,f\u0005\u0001\"\u0013(n\u0003\u0004x^%w\u000fD~\u0015*c\u0003\u0018\"\u00176f\u0016\u0002e\u0013jN!\u0018m\u0000,n\u0005";
        objectArray[28] = "A^\u000bN J]D\t\u0012:^MGB\u0003>VKB\u0018N;R^@B\u03c9";
        objectArray[29] = "9\u0019\"'9a%\u0003 {#u5\u0000kj$f3E0}\"x%E\u0011`&q$";
        objectArray[30] = "?T\u000f|8s#N\r \"g3MF1%t5\b\u0001<>c\"@\t1/u~o+>#e;G\n>/";
        objectArray[31] = "mWy\u007f\u0004\u0017qM{#\u001e\u0003aN02\u0019\u0010g\u000br>\u0011\u0005kKy\u007f:\reB{#";
        objectArray[32] = "M\b_e'*Q\u0012]9=>A\u0011\u0016(96G\u0014Le\u040a";
        objectArray[33] = "O\f@QwOS\u0016B\rm[C\u0015\t\u001ciSE\u0010SQdJIPU\u001ak^E\f\t-`TD\u001bU<jTT\u001b_\u000b";
        objectArray[34] = "\u0010R\u001cMm\u001a\u0012\r\u0018H\u0002\nAO-\\f\u0018A3CIeU@X\u0018^8Z,";
        objectArray[35] = "Y(W\u001c@\f[wS\u0019/\u001c\b5r\u0000R\u001ee%E\bR\u0010Tr]\n\u0011s";
        objectArray[36] = "k$a]\u0012.1e3Xi\u0155Rfo]U+k\"b@\u000fH";
        objectArray[37] = "\u001a\u001evSOXO\u0019`\u000b)^\u001a^\u007f\\bA\u0017C~1\u0017\u001dK\u00159N\u0016H\u0018\u001e\u0004\u0001UACHoZB\u001cL$";
        objectArray[38] = " \u0001\rYYi1\u0007\u0001\u0012bK\f |\u0001\u000f`xW\u0004\u0010\tl3";
        objectArray[39] = "Z\u0003/MA\u0017X\u0019\"\u0010q\u0017L&,\r\u001c\fZ\nK\u0018\u0012\nG\u001b(\f\u0016LLf \u0010\r\u0006J\u00054\u0014K\r7\\)\u0010M\u0015\u000e\u0018$\r\u0017v";
        objectArray[40] = "cLF@Q90\u0019\u001c0\u03b5\u0004c\u0012\u0019\u000e\u001aea\b\u0014S";
        objectArray[41] = "\u0006\"LF\u0018!Uw\u00166\u014d\u001c\u0005f\u0018Q\u0013'\u0019(\u0014\t";
        objectArray[42] = "\u0007n5ea$T;o\u0015\u0285\u0019Z)i%vr\u0001>4*";
        objectArray[43] = "OuX\u001f-F@iXYO\u0001BtR\"qE\u0013?\t]p\u0010@44\u001c0\u000fDiQZ NT\u000e";
        objectArray[44] = "4fw\u0004\u0002\u0002g3-t\u00b3?46!M\u001e\u0001+21L";
        objectArray[45] = "9'RGw8jr\b7\u017e\u0005/mVE3;2-\u0010";
        objectArray[46] = "6S;@9G'U7\u000b\u0002v\u0013f\n0\u0002^:OsBzO<C8";
        objectArray[47] = "\u0018\u0018<^8a\u001aG8[W\u007f_07^7wm\u001d7A(sHyiD4\"G@-I)x$";
        objectArray[48] = "\u000f`d4n\u0006_nsn_\u019cf>olc\u001b_zbq9xX{|`8\u001d\u001ek=p_";
        objectArray[49] = "Lmt?$U\u0016,&:_R\u000eU\u007f\"2I\u0018y\u00187<O\u0005h{#8\t\u000e\u0015s?#C\bvg;eHu/z?cPLkw\"93";
        objectArray[50] = "R_q\u0003\u0013zN\u0011}[c;QFr\t\u0019AZB|\u000b\n~YBg\u0000c*_\\n\u0019\u0000>[\u001aed\b\"@Pc\u0007\u001c&\u0006[\u001eZ\u001c0SG{\u001c\fqC ";
        objectArray[51] = "\u001be6PFL\u0006%p\"\u0003\u001f\u0006xdXy\u0014\u0002vfKF\u0017\u0002mm\"\u0012\u0011\u001cdtA\u0006\u0015Zo\tI\u001a\u000e\u0010ij]\u001eH\u001b\u00147]\b\u001d\u0007qqMI\r`";
        objectArray[52] = "JCkl\u001e\u0003L\u0000ge.Y\u001a\u0001lmBkNA17.\u0002LE=7Q\u0003\u0019\u00166\n\u0010C\u0006\u0012koVSG\u0002\f";
        objectArray[53] = "v<cBH~\"`8D:,(kaDm{v99(\u0007|.`5\u0017\u0001?\"i";
        objectArray[54] = "\u0007T\u0002m\u0003tT\u0001X\u001d\u011eI\bQFd\n7\u0000RSf";
        objectArray[55] = "tVr\n\u001f[h\u0018~Ro\u01df\u001a\u0013\u007f\u000eS\u0003#Wr\u0013\t";
        objectArray[56] = "Xm2\f/A\bc%V\u001e\u03e4139T\"\\\bw4Ix?";
        objectArray[57] = "\u007f\n\u007f\f:1>\u000fyS@s)\u000ba]\u0007c@U~S|ny\u0011sN&\r\u007f\n\u007f\f:1>\u000fyS@";
        objectArray[58] = ";#P:V/`4\r5:\u001eD\u0015Kmz\u001fA_[wV9hn\foTz\u000b3JfG':dRd\u0004Dg\"[wYu0:Y4:$52Eu\u0000;;0E\nZzf-H0Etd-7";
        objectArray[59] = "H\u0005k+y>\u001bP1[\u02b8\u0003HU=be=WQ-c";
        objectArray[60] = "i!G{Q)uoK#!w`#Sq{\u007fc3AgL~\u00075K`Qod!O&Z\u0012l=Tl\\qx9\u0012g!~z2U\u007f\u0010)b0\u0016\u001c\u001fmv1OyY}7!(";
        objectArray[61] = "\u0001hFMBq\u001d&J\u00152\u016eowFHJ-\u000fpNX\n";
        objectArray[62] = "BW<\rDt\u0018\u0016n\b?\u012b{D3\u0012Oo\u0018P7TD\u0012";
        objectArray[63] = "?\u0005\u0004\u0000g-lP^pu\u0010i\u0002R\u0011&m=\u000fZO\u001c+nS^Ja\u007fc[\u0000p";
        objectArray[64] = "m:\"\u0016 \u0001oe&\u0013O\u0011<'\r\u0013\"~14/\u0016(\u001e6<?VO";
        objectArray[65] = "7\u001eb\u0011!0`V/\u0012\u0011.1B3BkT:F=@xk9F&K\u0011??X/Rr+;\u001e$/z7 T\"Ln3f__\u0011n%3C:W~d#$";
        objectArray[66] = "{x|n>'(-&\u001e\u0276\u001a{&# u{y<.}";
        objectArray[67] = "vuP`\u0004K,4\u0002e\u007f\u01b1Of_\u007f\u000fP,r[9\u0004";
        objectArray[68] = "9 Pcge8u\u0003hZ{|Q\f;<y\u0007!\n1fy>e\u0007,<\u001a";
        objectArray[69] = "\u0000\u0011z\u00005GSD p\u03f2z\u0016[~\u0002qD\u000b\u001b8";
        objectArray[70] = "\u000e\u001eXzdmS\u0018Y%\u00060mA\u001b'7!\u0012@Nt<\u001cSD\u0018.;cR\u0011K%\u0006";
        objectArray[71] = "\\F;R\u0015.A\u0006} \u015a\u0010\u0019\f<\u0011\u0017o\u0018Yo\u001a*";
        objectArray[72] = "\u0017\u0010@;\u0017\b\nP\u0006IMQ\u0011\u001a\u0012\u0002LW\u0007\u0002\u0012%(]\u000f\u001d\u000f4KI\u000b[\u0004ICU\u0010\u0011\u0002*WQV\u001a\u007f%UZ\u0011\u0002NrMXRaE+K\n\u000fX\u0001&VPl";
        objectArray[73] = "}O!;Sy.\u001a{K\u0559Dk\u0005%9\u0017zvEc";
        objectArray[74] = "SC\u001fP$pQY\u0012\r\u0014tY[\u0000\u0003_u_M\u0018\u0003x\u0011UE\u0007\u001eirAAA\u0015\u0014z]Z\u000b\u0013wnY\u001c\u0000nxlR[\u0018_/tP\u0018{Tvr\u0002EB\u0010{oX&";
        objectArray[75] = "wkJ\u0012o8 #\u0007\u0011_\u02c7\u001ck\u0015Oc?%/\u0018R9";
        objectArray[76] = "~L\u0000\u001c~S-\u0019Zl\u0387n-\bJ\u0003b\u000bk\u0018\u000b\u0013\u0005";
        objectArray[77] = "[2\u0005v\u0003qG|\t.s/R0\u0011|8.T&\t|\u001fJ^.\u0016a\u000e)J*Pjs!V1\u001al\u00105Rw\u0011\u0011\u001f7Y0\t H/[sj+\u0011)\t.So\u001c4SM";
        objectArray[78] = "T*p\u0010\u0014\u0015\u000ek\"\u0015o\u046cmh~\u0010S\u0010T,s\r\ts";
        objectArray[79] = "\u0004\u0016\tLBq\u0006I\rI-aU\u000b)N@c^w\nIAs[F]QC08";
        objectArray[80] = "I\"u~i'H7;\"Q\u0566,<0,l(\u00143,,*";
        objectArray[81] = "\f\u0003d2d_\u000e\\`7\u000bO]\u001eQ'bDn\u000bo7f \u0000\u001elzgK[\t1u\u000b";
        objectArray[82] = "\u0000RGTel\u001d\u0012\u0001&12\u0012Y$W\"?\u0017#CGd/\u001e\u001e\u0003K&0{\u0019\u001aEf1B]\u0017X<R";
        objectArray[83] = "lq)m;\u001e?$s\u001d\u02ed#16u-,Hj!(\"";
        objectArray[84] = "`HgoA*f\u000bkfqp0\n`n\u001dBdJ>1q+fN14\u000e*3\u001d:\t";
        objectArray[85] = "^v\t/`M\r#S_\u0271pXw\u000fa+\u0014\u000f?Bb";
        objectArray[86] = "\n\u0017hQgSQ\u00005^\u000bUC\u0016f\u0005p8PTs\u0000iY\u0000Z}[\u000b\u0002X\b3\u00022FU\u0015ia";
        objectArray[87] = "\">\u007f\u0016.\u000euv2\u0015\u001e\u000f.y9EU\u000e(o!Erj\"g>Xc\t6cxS\u001e\u0001*x2U}\u0015.>9(r\u0017%y!\u0019%\u000f':B\u0012|\tug{Vq\u0014/\u0004";
        objectArray[88] = "-dy\u0013\u0000p~1#c\u027dM|>-\u001b\u00142~a)\u001e";
        objectArray[89] = "JW\u0012xG)US\u0002y v\\|\u0018?MmJP\u007f*CkWA\u001c>G-\\<\u0014\"\\gZ_\u0000&\u001al'\u0006\u001d\"\u001ct\u001eB\u0010?F\u0017";
        objectArray[90] = "R \u0004Z\u0011\nO`B(MYX\rJPCX)=FDSW\u0018j^F\u00104E,WUM\u0005\u00124U\u0016.XT=FK\u001f\u000fL?\u0005(\u0014VJmX\u0011P[W7;";
        objectArray[91] = "\\\r2\u0012\u0016F\f\u0003%H'CX\u0015\u0005@CEXi1\u0016[YW\ba\u0018U\u00025W$XH_P\u00114\u0019X8";
        objectArray[92] = "C\u000eK\u0015S+\\\u000b\u0018\u0007)\u0010 \t\u0019B\u0018p_\bL\u0011\u0013M\u001e\f\u001aK\u00142\u001fYI@)";
        objectArray[93] = "\u00009 R/B\u001f=0SH\u0019\n/6\u0006\u0003\u0018\f9.\u0006$|\u000611\u001b5\u001f\u00125w\u0010H\u0017\u000e.=\u0016+\u0003\nh6k$\u0001\u0001/.Zs\u0019\u0003lMQ*\u001fQ1t\u0015'\u0002\u000bR";
        objectArray[94] = "\u0006\u00107`h\u001eQXzcX\u04b0mJe< \u001d\rMm,`";
        objectArray[95] = "Sd\bc;5Bb\u0004(\u0000\u0007vT4Za C0B\"p&O{";
        objectArray[96] = "W\u0016\u0000\u0005:.\u0000^M\u0006\n\u0275<G^Gz7_SZ\u0001q";
        objectArray[97] = "\u0017v5c$1D#o\u0013\u00a3\f\u0017(j-om\u00152gp";
        objectArray[98] = "8\u0018\t\u001a\u0016~'\u001c\u0019\u001bq:8\u0015\bN\u000b@3\u0011\u0006L\u0018\u007f0\u0011\u001dGq+6\u000f\u0014^\u0012?2I\u001f#\u001a#)\u0003\u0019@\u000e'o\bd\u001d\u000e1:\u0014\u0001[\u001ep*s";
        objectArray[99] = "\u000e&\bXz\u0005]sR(\u02238\u000exW\u00161Y\fbZK";
        objectArray[100] = "i!y:nY3`+?\u0015\u04dfP2v%eB3&rcn?";
        objectArray[101] = "R\bn\u0012g>Z\u000es\u0002\f$Q\u001am\u000eV,R\n\u007f\u0018a-6\fu\u001f|<U\u0018qYwA]\u0004j\u0013q\"I\u0000,\u0018\f-K\u000bk\u0000=zS\t(c2>G\bq\u0006t.\u0006\u0018\u0016";
        objectArray[102] = "v\u0012{\t\u001e\u007ft\bvT.{|\ndZts\u007f\u001avLCr\u001b\u001c|K^cx\bx\rU\u001ep\u0014cGS}d\u0010%L.rf\u001bbT\u001f%~\u0019!7\u0010aj\u0018xRVq+\b\u001f";
        objectArray[103] = " \u000e\u0016``rs[L\u0010\u0459O/\u000bRii1'\bGk";
        objectArray[104] = ";~\u001aP\u0010ch+@ \u0560^-4\u001eRT`0tX";
        objectArray[105] = "{3%p`+,{hsP\u0389\u0010b{2 2sv\u007ft+";
        objectArray[106] = ".\\[[)I&I\u000bY\u0012^t9^\u001etQm\u0005\nB/W";
        objectArray[107] = "\u000eww\"\u0016\u007f\f(s'yo_jB7\u0015\u0000^kt'\u001a1\tsvdy";
        objectArray[108] = "\u0005C\u0005\u0001<^\u0014E\tJ\u0007i>c9~\u0007G\t_M\u0003\u007fV\u000fS\u0006";
        objectArray[109] = "9A+pG_n\tfsw^5\u0006m#-V6\u0016\u007f5\u001aWR\u0010u2\u0007F1\u0004qt\f;9\u0018j>\nX-\u001c,5wW/\u0017k-F\u00007\u0015(NID#\u0014q+\u000fTb\u0004\u0016";
        Object[] objectArray2 = objectArray;
        objectArray[110] = "\u0000k\u000f$\u000b\u001a\u0002q\u0002y;\u0001\u0000h\u0007wA{\u000bl\tuRD\bl\u0012~;\u0010\u000er\u001bgX\u0004\n4\u0010\u001aP\u0018\u0011~\u0016yD\u001cWuk$D\n\u0002i\u000ebTK\u0012\u000e";
    }

    private static Class r(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl18.q(l, l2);
            object = j[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl18.j[n] = clazz = Class.forName(RusherhackImpl18.l[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field i(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field j(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl18.i(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl18.j(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field s(long l, long l2) {
        int n = RusherhackImpl18.q(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            String string = RusherhackImpl18.l[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl18.r(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl18.r(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl18.i(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl18.j[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl18.j(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl18.j[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl18.r(1139220214742270L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method i(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method j(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl18.i(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl18.j(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method t(long l, long l2) {
        int n = RusherhackImpl18.q(l, l2);
        Object object = j[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = RusherhackImpl18.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl18.r(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl18.r(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl18.i(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl18.j[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl18.r(1139220214742270L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl18.j(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl18.j[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl18.r(1139220214742270L, 0L);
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

    private static MethodHandle e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'k' || c == '\u00d6' || c == '\u00ee' || c == 'v') {
                field = RusherhackImpl18.s(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'k' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ee' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl18.t(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object e(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl18.e(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl18" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl18.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl18.class, "e", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

