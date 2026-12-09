/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.module.IModule;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.render.RenderContext;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.panel.PanelBase;
import org.rusherhack.client.impl.ScaledElementBaseImpl;
import org.rusherhack.client.impl.ThemeBaseImpl;
import org.rusherhack.client.impl.Rusherhack$93;
import org.rusherhack.client.impl.PanelHandlerBaseImpl;
import org.rusherhack.client.impl.PanelBaseImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.RusherhackImpl55;
import org.rusherhack.client.impl.ClickGUI;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IDraggable;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl32
extends PanelHandlerBaseImpl {
    private final HashMap<ModuleCategory, PanelBaseImpl> string35;
    private ScaledElementBaseImpl string11;
    private PanelBaseImpl e;
    private static final long c;
    private static final long[] j;
    private static final Integer[] k;
    private static final Map l;
    private static final Object[] s;
    private static final String[] t;

    public void field598(PanelBaseImpl c_C07718, RenderContext object, double d, double d2) {
        RusherhackImpl32 c_88FB25 = object2;
        Object object2 = object;
        object = c_88FB25;
        super.renderElement(c_C07718, (RenderContext)object2, d, d2);
    }

    public boolean string28(PanelBaseImpl iDraggable, double d, double d2) {
        long l = c ^ 0x6E073F2BDA9DL;
        RusherhackImpl32 c_88FB25 = iDraggable2;
        IDraggable iDraggable2 = iDraggable;
        iDraggable = c_88FB25;
        try {
            if (iDraggable2 == ((PanelHandlerBaseImpl)iDraggable).field221) {
                return (4 ^ 5) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl32.a(class_1512);
        }
        return false;
    }

    @Override
    public boolean keyTyped(int n, int n2, int n3) {
        boolean bl;
        block3: {
            boolean bl2;
            block4: {
                long l = c ^ 0x4CC92CE65BB7L;
                int n4 = PanelHandlerBaseImpl.field203();
                RusherhackImpl32 c_88FB25 = this;
                bl = bl2 = super.keyTyped(n, n2, n3);
                try {
                    if (n4 == 0) break block3;
                    if (!bl) {
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw RusherhackImpl32.a(class_1512);
                }
                bl2 = c_88FB25.string11.keyTyped(n, n2, n3);
            }
            bl = bl2;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    @Override
    public void initialize() {

    }
    public RusherhackImpl32(ThemeBaseImpl jsonSerializable) {
        super((ThemeBaseImpl)jsonSerializable);
        long l = c ^ 0xC8B3C9FCF29L;
        RusherhackImpl32 c_88FB25 = jsonSerializable2;
        JsonSerializable jsonSerializable2 = jsonSerializable;
        JsonSerializable jsonSerializable3 = jsonSerializable = c_88FB25;
        JsonSerializable jsonSerializable4 = jsonSerializable;
        ((RusherhackImpl32)jsonSerializable4).string35 = new HashMap();
        ((RusherhackImpl32)jsonSerializable3).e = null;
        ((RusherhackImpl32)jsonSerializable3).string11 = null;
    }

    @Override
    public void tick() {
        long l = c ^ 0x487836BD7064L;
        RusherhackImpl32 c_88FB25 = this;
        super.tick();
        c_88FB25.string11.tick();
    }

    @Override
    public void renderElements(RenderContext renderContext, double d, double d2) {
        block24: {
            RusherhackImpl32 c_88FB25;
            Object object;
            CallSite callSite;
            RusherhackImpl32 c_88FB252;
            CallSite callSite2;
            long l;
            block22: {
                block21: {
                    CallSite callSite3;
                    block20: {
                        l = c ^ 0x146270E409C7L;
                        callSite2 = RusherhackImpl32.g("\u00cf", (long)8746761698359326863L, (long)l);
                        c_88FB252 = this;
                        try {
                            try {
                                callSite3 = RusherhackImpl32.g("p", (Object)((Boolean)((Object)RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("\u00e3", (long)8739922895048929163L, (long)l), (long)8745819067844418853L, (long)l))), (long)8742672027020035177L, (long)l);
                                if (callSite2 == false) break block20;
                                if (callSite3 == false) break block21;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl32.g("\u00cf", (Object)class_1512, (long)8743206559317612510L, (long)l);
                            }
                            callSite3 = RusherhackImpl32.g("p", (Object)((Boolean)((Object)RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("\u00e3", (long)8739722770740701660L, (long)l), (long)8745819067844418853L, (long)l))), (long)8742672027020035177L, (long)l);
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl32.g("\u00cf", (Object)class_1513, (long)8743206559317612510L, (long)l);
                        }
                    }
                    if (callSite3 == false) {
                        RusherhackImpl32 c_88FB253 = c_88FB252;
                        CallSite callSite4 = RusherhackImpl32.g("p", (Object)c_88FB253, (long)8742856359299823404L, (long)l);
                        RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("\u00e3", (long)8747929122217597209L, (long)l), (long)8742061880140704009L, (long)l);
                        CallSite callSite5 = callSite = RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("C", (Object)c_88FB253, (long)8744911837071241502L, (long)l), (long)8743780268105673594L, (long)l);
                        while (RusherhackImpl32.g("p", (Object)callSite5, (long)8742206347083585410L, (long)l) != false) {
                            block23: {
                                object = (PanelBaseImpl)((Object)RusherhackImpl32.g("p", (Object)callSite, (long)8741791963551347986L, (long)l));
                                try {
                                    try {
                                        c_88FB25 = c_88FB252;
                                        if (callSite2 == false) break block22;
                                        if (RusherhackImpl32.g("p", (Object)c_88FB25, (Object)object, (long)8747863383614829165L, (long)l) != false) break block23;
                                    }
                                    catch (class_151 class_1514) {
                                        throw RusherhackImpl32.g("\u00cf", (Object)class_1514, (long)8743206559317612510L, (long)l);
                                    }
                                    callSite5 = callSite;
                                    continue;
                                }
                                catch (class_151 class_1515) {
                                    throw RusherhackImpl32.g("\u00cf", (Object)class_1515, (long)8743206559317612510L, (long)l);
                                }
                            }
                            Object object2 = object;
                            float f = (float)RusherhackImpl32.g("p", (Object)object2, (long)8747475133441670218L, (long)l) * callSite4;
                            float f2 = (float)RusherhackImpl32.g("p", (Object)object2, (long)8747024345655345319L, (long)l) * callSite4;
                            float f3 = (float)RusherhackImpl32.g("p", (Object)object2, (long)8741554622290758152L, (long)l) * callSite4;
                            float f4 = (float)RusherhackImpl32.g("p", (Object)object2, (long)8739973358895888416L, (long)l) * callSite4;
                            float f5 = f;
                            RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("\u00e3", (long)8747929122217597209L, (long)l), (float)f5, (float)f2, (float)(f5 + f3), (float)(f2 + f4), (long)8742711855702483080L, (long)l);
                            callSite5 = callSite;
                        }
                        RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("\u00e3", (long)8747929122217597209L, (long)l), (long)8744310990742096205L, (long)l);
                        RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("\u00e3", (long)8747929122217597209L, (long)l), (int)RusherhackImpl32.g("p", (Object)((Integer)((Object)RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("\u00e3", (long)8746866351901984136L, (long)l), (long)8745819067844418853L, (long)l))), (long)8746100656021828186L, (long)l), (long)8742138723577699620L, (long)l);
                    }
                }
                c_88FB25 = c_88FB252;
            }
            CallSite callSite6 = RusherhackImpl32.g("p", (Object)c_88FB25, (long)8745315652388100939L, (long)l);
            callSite = RusherhackImpl32.g("p", (Object)c_88FB25, (long)8746307365380421164L, (long)l);
            RenderContext renderContext2 = renderContext;
            object = RusherhackImpl32.g("p", (Object)renderContext2, (long)8745967281132357879L, (long)l);
            CallSite callSite7 = RusherhackImpl32.g("p", (Object)renderContext2, (long)8744672709333860339L, (long)l);
            RusherhackImpl32.g("\u00ff", (Object)c_88FB25, (PanelBaseImpl)((Object)RusherhackImpl32.g("p", (Object)c_88FB25, (double)d, (double)d2, (long)8747777218770375616L, (long)l)), (long)8742814342229293387L, (long)l);
            CallSite callSite8 = callSite;
            RusherhackImpl32.g("p", (Object)callSite6, (Object)object, (Object)callSite8, (long)8740079299187467734L, (long)l);
            RusherhackImpl32.g("p", (Object)callSite8, (boolean)RusherhackImpl32.g("p", (Object)((Boolean)((Object)RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("C", (Object)RusherhackImpl32.g("\u00e3", (long)8741898618543297522L, (long)l), (long)8744436006478513420L, (long)l), (long)8745819067844418853L, (long)l))), (long)8742672027020035177L, (long)l), (long)8740114348806688692L, (long)l);
            CallSite callSite9 = RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("p", (Object)c_88FB252, (long)8744541891477079295L, (long)l), (long)8743780268105673594L, (long)l);
            block17: while (true) {
                CallSite callSite10 = callSite9;
                while (RusherhackImpl32.g("p", (Object)callSite10, (long)8742206347083585410L, (long)l) != false) {
                    CallSite callSite11;
                    PanelBaseImpl c_C07718;
                    block27: {
                        block25: {
                            block26: {
                                c_C07718 = (PanelBaseImpl)((Object)RusherhackImpl32.g("p", (Object)callSite9, (long)8741791963551347986L, (long)l));
                                try {
                                    try {
                                        try {
                                            if (callSite2 == false) break block24;
                                            callSite11 = RusherhackImpl32.g("p", (Object)c_88FB252, (Object)c_C07718, (long)8747863383614829165L, (long)l);
                                            if (callSite2 == false) break block25;
                                        }
                                        catch (class_151 class_1516) {
                                            throw RusherhackImpl32.g("\u00cf", (Object)class_1516, (long)8743206559317612510L, (long)l);
                                        }
                                        if (callSite11 != false) break block26;
                                    }
                                    catch (class_151 class_1517) {
                                        throw RusherhackImpl32.g("\u00cf", (Object)class_1517, (long)8743206559317612510L, (long)l);
                                    }
                                    callSite10 = callSite9;
                                    continue;
                                }
                                catch (class_151 class_1518) {
                                    throw RusherhackImpl32.g("\u00cf", (Object)class_1518, (long)8743206559317612510L, (long)l);
                                }
                            }
                            RusherhackImpl32.g("p", (Object)c_88FB252, (Object)c_C07718, (Object)renderContext, (double)d, (double)d2, (long)8745386490489794471L, (long)l);
                            callSite11 = RusherhackImpl32.g("p", (Object)((Boolean)((Object)RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("\u00e3", (long)8746654237474427160L, (long)l), (long)8745819067844418853L, (long)l))), (long)8742672027020035177L, (long)l);
                        }
                        try {
                            if (callSite2 == false) break block27;
                            if (callSite11 == false) continue block17;
                        }
                        catch (class_151 class_1519) {
                            throw RusherhackImpl32.g("\u00cf", (Object)class_1519, (long)8743206559317612510L, (long)l);
                        }
                        callSite11 = RusherhackImpl32.g("p", (Object)c_C07718, (long)8745281312859233694L, (long)l);
                    }
                    if (callSite11 == false) continue block17;
                    RusherhackImpl32.g("p", (Object)callSite7, (long)8747619573104927729L, (long)l);
                    RusherhackImpl32.g("p", (Object)callSite7, (float)((float)RusherhackImpl32.g("p", (Object)c_C07718, (long)8747475133441670218L, (long)l)), (float)((float)RusherhackImpl32.g("p", (Object)c_C07718, (long)8747024345655345319L, (long)l)), (long)8747238637157888612L, (long)l);
                    CallSite callSite12 = callSite6;
                    PanelBaseImpl c_C077182 = c_C07718;
                    CallSite callSite13 = callSite6;
                    RusherhackImpl32.g("p", (Object)callSite13, (double)0.0, (double)13.0, (double)RusherhackImpl32.g("p", (Object)c_C07718, (long)8741554622290758152L, (long)l), (double)(RusherhackImpl32.g("p", (Object)c_C07718, (long)8739973358895888416L, (long)l) - 12.0 - 1.0), (long)8742512657181878716L, (long)l);
                    CallSite callSite14 = RusherhackImpl32.g("p", (Object)c_C077182, (long)8742328467140809388L, (long)l);
                    callSite = RusherhackImpl32.g("p", (Object)c_C077182, (long)8747301328500668347L, (long)l);
                    RusherhackImpl32.g("p", (Object)callSite13, (double)0.0, (double)0.0, (double)RusherhackImpl32.g("p", (Object)c_C07718, (long)8741554622290758152L, (long)l), (double)(RusherhackImpl32.g("p", (Object)callSite, (long)8747740854220977983L, (long)l) - RusherhackImpl32.g("p", (Object)c_C07718, (long)8747024345655345319L, (long)l)), (int)callSite14, (long)8743280616144460894L, (long)l);
                    RusherhackImpl32.g("p", (Object)callSite12, (double)0.0, (double)(RusherhackImpl32.g("p", (Object)callSite, (long)8747740854220977983L, (long)l) + RusherhackImpl32.g("p", (Object)callSite, (2 ^ 3) != 0, (long)8746366011467725077L, (long)l) - RusherhackImpl32.g("p", (Object)c_C07718, (long)8747024345655345319L, (long)l)), (double)RusherhackImpl32.g("p", (Object)c_C07718, (long)8741554622290758152L, (long)l), (double)RusherhackImpl32.g("p", (Object)c_C07718, (long)8739973358895888416L, (long)l), (int)callSite14, (long)8743280616144460894L, (long)l);
                    RusherhackImpl32.g("p", (Object)callSite12, (long)8741948860926770898L, (long)l);
                    RusherhackImpl32.g("p", (Object)callSite7, (long)8741742309654429766L, (long)l);
                    if (callSite2 == false) break block17;
                    continue block17;
                }
                break;
            }
            RusherhackImpl32.g("p", (Object)callSite6, (long)8743025971621068634L, (long)l);
        }
    }

    @Override
    public void render(RenderContext renderContext, double d, double d2) {
        block5: {
            CallSite callSite;
            long l;
            block6: {
                RusherhackImpl32 c_88FB25;
                l = c ^ 0x285BA0D3D9D0L;
                RusherhackImpl32 c_88FB252 = c_88FB25 = callSite4;
                super.render(renderContext, d, d2);
                callSite = RusherhackImpl32.g("p", (Object)c_88FB252, (long)-6247998491760112804L, (long)l);
                CallSite callSite2 = RusherhackImpl32.g("p", (Object)c_88FB252, (long)-6235765793333303749L, (long)l);
                CallSite callSite3 = RusherhackImpl32.g("\u00cf", (long)-6235935903504340840L, (long)l);
                CallSite callSite4 = RusherhackImpl32.g("p", (Object)renderContext, (long)-6247498432889327644L, (long)l);
                RusherhackImpl32.g("p", (Object)callSite4, (long)-6236652473036327962L, (long)l);
                RusherhackImpl32.g("p", (Object)callSite4, (float)0.0f, (float)0.0f, (long)-6236549748956208525L, (long)l);
                RusherhackImpl32.g("p", (Object)callSite, (Object)RusherhackImpl32.g("p", (Object)renderContext, (long)-6248508231302080288L, (long)l), (Object)callSite2, (long)-6242618102955657791L, (long)l);
                RusherhackImpl32.g("p", (Object)callSite2, (boolean)RusherhackImpl32.g("p", (Object)((Boolean)((Object)RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("C", (Object)RusherhackImpl32.g("\u00e3", (long)-6249225777867947035L, (long)l), (long)-6247260081755368165L, (long)l), (long)-6248647575486624462L, (long)l))), (long)-6250141023294335874L, (long)l), (long)-6243075913720979549L, (long)l);
                CallSite callSite5 = callSite3;
                try {
                    try {
                        if (callSite5 == false) break block5;
                        RusherhackImpl32 c_88FB253 = c_88FB25;
                        RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("C", (Object)c_88FB253, (long)-6247737075475582357L, (long)l), (Object)renderContext, (double)d, (double)d2, (long)-6247454242962410618L, (long)l);
                        if (RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("C", (Object)c_88FB253, (long)-6247737075475582357L, (long)l), (long)-6247337526569733223L, (long)l) == false) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl32.g("\u00cf", (Object)class_1512, (long)-6250679403898337335L, (long)l);
                    }
                    RusherhackImpl32.g("p", (Object)RusherhackImpl32.g("C", (Object)c_88FB25, (long)-6247737075475582357L, (long)l), (boolean)(5 >> 2), (long)-6250267683540425208L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl32.g("\u00cf", (Object)class_1513, (long)-6250679403898337335L, (long)l);
                }
            }
            RusherhackImpl32.g("p", (Object)callSite, (long)-6250349814441365683L, (long)l);
            RusherhackImpl32.g("p", (Object)callSite4, (long)-6248792409228750767L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void field467() {
        Iterator<ModuleCategory> iterator;
        long l = c ^ 0x69AF53C0BD26L;
        int n = PanelHandlerBaseImpl.string109();
        RusherhackImpl32 c_88FB25 = this;
        Iterator<ModuleCategory> iterator2 = iterator = ModuleCategory.getCategories().iterator();
        while (true) {
            block15: {
                IReferenceable iReferenceable;
                ModuleCategory moduleCategory;
                block14: {
                    boolean bl;
                    block13: {
                        ModuleCategory moduleCategory2;
                        if (!iterator2.hasNext()) {
                            return;
                        }
                        moduleCategory = iterator.next();
                        if (moduleCategory.equals(ModuleCategory.EXTERNAL)) {
                            RusherhackImpl32 c_88FB252 = c_88FB25;
                            c_88FB25.e = this;
                            moduleCategory2 = moduleCategory;
                        } else {
                            moduleCategory2 = moduleCategory;
                        }
                        try {
                            try {
                                try {
                                    bl = moduleCategory2.isDefaultCategory();
                                    if (n != 0) break block13;
                                    if (bl) break block14;
                                }
                                catch (class_151 class_1512) {
                                    throw RusherhackImpl32.a(class_1512);
                                }
                                iReferenceable = moduleCategory;
                                if (n != 0) break block15;
                            }
                            catch (class_151 class_1513) {
                                throw RusherhackImpl32.a(class_1513);
                            }
                            bl = iReferenceable.equals(ModuleCategory.EXTERNAL);
                        }
                        catch (class_151 class_1514) {
                            throw RusherhackImpl32.a(class_1514);
                        }
                    }
                    try {
                        if (!bl) {
                            ((PanelBase)((Object)this)).setVisible(5 >> 3);
                        }
                    }
                    catch (class_151 class_1515) {
                        throw RusherhackImpl32.a(class_1515);
                    }
                }
                iReferenceable = c_88FB25.string35.put(moduleCategory, (PanelBaseImpl)this);
                c_88FB25.addPanel((ElementBase)((Object)this));
                RusherHackAPI.getRegistry().register((IReferenceable)((Object)this));
            }
            iterator2 = iterator;
        }
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        boolean bl;
        block4: {
            RusherhackImpl32 c_88FB25;
            int n2;
            block5: {
                long l = c ^ 0x113F1641A9E2L;
                int n3 = PanelHandlerBaseImpl.field203();
                n2 = n;
                c_88FB25 = this;
                try {
                    try {
                        bl = c_88FB25.string11.mouseClicked(d, d2, n2);
                        if (n3 == 0) break block4;
                        if (!bl) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw RusherhackImpl32.a(class_1512);
                    }
                    super.mouseClicked(-1.0, -1.0, n2);
                    return (2 ^ 3) != 0;
                }
                catch (class_151 class_1513) {
                    throw RusherhackImpl32.a(class_1513);
                }
            }
            bl = super.mouseClicked(d, d2, n2);
        }
        return bl;
    }

    public void field445(ScaledElementBaseImpl iClickable) {
        long l = c ^ 0x1A2D66C3CE28L;
        RusherhackImpl32 c_88FB25 = iClickable2;
        IClickable iClickable2 = iClickable;
        iClickable = c_88FB25;
        ((RusherhackImpl32)iClickable).string11 = iClickable2;
    }

    @Override
    public boolean charTyped(char c) {
        boolean bl;
        block3: {
            boolean bl2;
            block4: {
                long l = RusherhackImpl32.c ^ 0x14F464AF73F5L;
                int n = PanelHandlerBaseImpl.field203();
                RusherhackImpl32 c_88FB25 = this;
                bl = bl2 = super.charTyped(c);
                try {
                    if (n == 0) break block3;
                    if (!bl) {
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw RusherhackImpl32.a(class_1512);
                }
                bl2 = c_88FB25.string11.charTyped(c);
            }
            bl = bl2;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void setDefaultPositions() {
        Object object;
        PanelBaseImpl c_C07718;
        Object object2;
        double d;
        double d2;
        Object object3;
        int n;
        RusherhackImpl32 c_88FB25;
        block14: {
            int n2;
            long l = c ^ 0x202BE22A3399L;
            c_88FB25 = this;
            float f = (float)Globals.mc.method_22683().method_4506() / 1080.0f;
            n = PanelHandlerBaseImpl.string109();
            int n3 = (int)((float)Globals.mc.method_22683().method_4489() / (2.0f * f));
            ModuleCategory[] moduleCategoryArray = new ModuleCategory[8];
            moduleCategoryArray[5 >> 3] = ModuleCategory.CHAT;
            moduleCategoryArray[5 >> 2] = ModuleCategory.COMBAT;
            moduleCategoryArray[2] = ModuleCategory.MISC;
            moduleCategoryArray[3] = ModuleCategory.MOVEMENT;
            moduleCategoryArray[4] = ModuleCategory.PLAYER;
            moduleCategoryArray[5] = ModuleCategory.RENDER;
            moduleCategoryArray[6] = ModuleCategory.WORLD;
            moduleCategoryArray[7] = ModuleCategory.CLIENT;
            object3 = moduleCategoryArray;
            d2 = (float)(moduleCategoryArray.length * 95) * ((Float)ClickGUI.field95.getValue()).floatValue();
            d2 = Math.max(0.0, ((double)n3 - d2) / 2.0);
            d = 50.0;
            object2 = object3;
            int n4 = ((ModuleCategory[])object3).length;
            int n5 = n2 = 2 & 5;
            while (n5 < n4) {
                object3 = object2[n2];
                c_C07718 = c_88FB25.string35.get(object3);
                if (n == 0) {
                    object = c_C07718;
                    PanelBaseImpl c_C077182 = object;
                    PanelBaseImpl c_C077183 = object;
                    c_C077183.setX(d2);
                    c_C077183.setY(d);
                    c_C077182.method18((2 ^ 3) != 0);
                    c_C077182.setVisible(5 >> 2);
                    d2 += 95.0;
                    n5 = ++n2;
                    continue;
                }
                break block14;
            }
            c_C07718 = c_88FB25.string35.get(ModuleCategory.CLIENT);
        }
        object2 = c_C07718;
        double d3 = d2;
        d = ((ElementBase)object2).getY() + ((PanelBaseImpl)object2).getHeight() + 3.0;
        Object object4 = object3 = c_88FB25.string35.entrySet().iterator();
        while (object4.hasNext()) {
            block17: {
                boolean bl;
                block15: {
                    block16: {
                        object = (Map.Entry)object3.next();
                        try {
                            try {
                                bl = ((ModuleCategory)object.getKey()).isDefaultCategory();
                                if (n != 0) break block15;
                                if (!bl) break block16;
                            }
                            catch (class_151 class_1512) {
                                throw RusherhackImpl32.a(class_1512);
                            }
                            object4 = object3;
                            continue;
                        }
                        catch (class_151 class_1513) {
                            throw RusherhackImpl32.a(class_1513);
                        }
                    }
                    object2 = (PanelBaseImpl)object.getValue();
                    try {
                        if (n != 0) break block17;
                        bl = ((ModuleCategory)object.getKey()).equals(ModuleCategory.EXTERNAL);
                    }
                    catch (class_151 class_1514) {
                        throw RusherhackImpl32.a(class_1514);
                    }
                }
                try {
                    if (bl) {
                        ((PanelBaseImpl)object2).method18(3 >> 1);
                    }
                }
                catch (class_151 class_1515) {
                    throw RusherhackImpl32.a(class_1515);
                }
                ((ElementBase)object2).setX(d3);
                ((ElementBase)object2).setY(d);
                d += ((PanelBaseImpl)object2).getHeight() + 3.0;
            }
            object4 = object3;
        }
        try {
            c_88FB25.positionsInitialized = 2 ^ 3;
            if (Setting.string87()) return;
            PanelHandlerBaseImpl.invoke26(++n);
            return;
        }
        catch (class_151 class_1516) {
            throw RusherhackImpl32.a(class_1516);
        }
    }

    @Override
    public boolean consumeMouseClick(double d, double d2, int n) {
        int n2 = n;
        RusherhackImpl32 c_88FB25 = this;
        return super.consumeMouseClick(d, d2, n2);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x266A;
        if (k[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = j[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])RusherhackImpl32.l.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    RusherhackImpl32.l.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl32", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            RusherhackImpl32.k[n2] = n3;
        }
        return k[n2];
    }

    private static int b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = RusherhackImpl32.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl32" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int u(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (t[n3] != null) {
            return n3;
        }
        Object object = s[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 57;
            case 1 -> 3;
            case 2 -> 18;
            case 3 -> 21;
            case 4 -> 4;
            case 5 -> 29;
            case 6 -> 25;
            case 7 -> 37;
            case 8 -> 51;
            case 9 -> 48;
            case 10 -> 60;
            case 11 -> 58;
            case 12 -> 22;
            case 13 -> 27;
            case 14 -> 44;
            case 15 -> 59;
            case 16 -> 39;
            case 17 -> 20;
            case 18 -> 47;
            case 19 -> 40;
            case 20 -> 11;
            case 21 -> 30;
            case 22 -> 8;
            case 23 -> 2;
            case 24 -> 10;
            case 25 -> 28;
            case 26 -> 7;
            case 27 -> 23;
            case 28 -> 32;
            case 29 -> 16;
            case 30 -> 52;
            case 31 -> 54;
            case 32 -> 53;
            case 33 -> 38;
            case 34 -> 9;
            case 35 -> 43;
            case 36 -> 62;
            case 37 -> 50;
            case 38 -> 46;
            case 39 -> 17;
            case 40 -> 33;
            case 41 -> 42;
            case 42 -> 45;
            case 43 -> 14;
            case 44 -> 55;
            case 45 -> 24;
            case 46 -> 26;
            case 47 -> 6;
            case 48 -> 41;
            case 49 -> 0;
            case 50 -> 5;
            case 51 -> 12;
            case 52 -> 31;
            case 53 -> 34;
            case 54 -> 36;
            case 55 -> 19;
            case 56 -> 13;
            case 57 -> 63;
            case 58 -> 1;
            case 59 -> 35;
            case 60 -> 61;
            case 61 -> 49;
            case 62 -> 56;
            default -> 15;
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
        RusherhackImpl32.t[n3] = new String(cArray);
        return n3;
    }

    private static void f() {
        Object[] objectArray = s;
        s[0] = "\u001b\u0012r\u001eJC\u0007\bpBPW\u0017\u000b;ST_\u0011\u000ea\u001eQ[\u0004\f;\u00fe";
        objectArray[1] = "9\u0010\u0005+o\f9\u0010\u0012wc\u0003#[\u0012ic\u0016$*@03";
        objectArray[2] = "\u007f@j';DcZh{!PsY#j%Xu\\y' \\`^#\u0483";
        objectArray[3] = "D\u0007\bEJ\u0002X\u001d\n\u0019P\u0016H\u001eA\bT\u001eN\u001b\u001bEQ\u001a[\u0019A\u009b";
        objectArray[4] = "\u0013o3\u0019\u000b{\u000fu1E\u0011o\u001fvzT\u0015g\u0019s \u0019\u0010c\fqz\u04c5";
        objectArray[5] = Integer.TYPE;
        RusherhackImpl32.t[5] = "java/lang/Integer";
        objectArray[6] = Boolean.TYPE;
        RusherhackImpl32.t[6] = "java/lang/Boolean";
        objectArray[7] = "F\u001a\u001c2e#Z\u0000\u001en\u007f7J\u0003U\u007f{?L\u0006\u000f2v&@F\u000eu9&H\u0006\u001ep9\u0006H\u0006\u001epU7Z\r";
        objectArray[8] = Void.TYPE;
        RusherhackImpl32.t[8] = "java/lang/Void";
        objectArray[9] = "\"-|KA\u001a>7~\u0017[\u000e.45\u0006_\u0006(1oKR\u001f$qh\u001c@\u001b(25,a\u001a>7~\u0017{\u000e.4I\u0000T\u0006>+i\u001c";
        objectArray[10] = "`ba244|xcn. l{(\u007f)3j>or2$}vg\u007f#2!YTy $}uh\u007f# m|c";
        objectArray[11] = "%{;B[n9a9\u001eAz)br\u000fEr/g(BHk#'\u000e\u0019Zs/{\u0014\rJp\u000bY\u0015";
        objectArray[12] = "n\u0004\b\u0010V\u0018p\f\u0012_1\u0019a\u0017\u001f\u0005\u0017\u001f";
        objectArray[13] = "$jrp\t\u0001/ec?h\u000f$nge";
        objectArray[14] = "0!4\u0003&k;.%L[s(),\u0005";
        objectArray[15] = "L{\u000fTIGPa\r\bSS@bF\u0019W[Fg\u001cTZBJ'\u000e\u001fZFV{\rTV]G|\u0004\u001f\u0015\u007fLm\u001d\u0016^qB}\r\u001dT@Z";
        objectArray[16] = "LM\"S\u0006\nPW \u000f\u001c\u001e@Tk\u001e\u0018\u0016FQ1S\u0015\u000fJ\u00110\u0014Z\u000fBQ \u0011Z/BQ \u0011<\u001eM[)\u0018\u0006=BL ";
        objectArray[17] = "P@y[.8LZ{\u00074,\\Y0\u00160$Z\\j[==V\u001ck\u001cr\bSWs\u001029}Sm\u0010";
        objectArray[18] = "\u00155h#'C\u000b=rlE_\f ";
        objectArray[19] = "aXw7vz\u007fPmx\u0010nxQL7(";
        objectArray[20] = "#jO\\l%?pM\u0000v1/s\u0006\u0011q\")6[\u0017j$%vO\\M58lA\u001cy";
        objectArray[21] = "y_>%\u0013jeE<y\t~uFwh\rvsC-%\brfAw\u028a";
        objectArray[22] = "1`=1~N-z?mdZ=yt|`R;|.1mK7<<zmO+`?1aT:g6z\"r\u0013}>j`^";
        objectArray[23] = "w)2UAX|&#\u001a-[r$!U\u0001";
        objectArray[24] = "7}A\u0014Z9+gCH@-;d\bYD%=aR\u0014A!(c\b\u01ba";
        objectArray[25] = "|\u000e\f\b|\u0014`\u0014\u000eTf\u0000p\u0017EEa\u0013vR\u0018Cz\u0015z\u0012\f\bL\u000e|\u0010\u000eG`2v\b\u001fO`\u0006";
        objectArray[26] = "\\9\u0003\u007f03B1\u00190])Z4\u0010}j/Y6";
        objectArray[27] = "\u0011&\u0007w<m\r<\u0005+&y\u001d?N:\"q\u001b:\u0014w\u0411";
        objectArray[28] = "x-'\u001a\u00006d7%F\u001a\"t4nW\u001d1rq&Q\u00137b-%\u001a;\u0005r>4A\u0000&";
        objectArray[29] = "\u0005\u0003\u000eXE[\u0019\u0019\f\u0004_O\t\u001aG\u0015[G\u000f\u001f\u001dXV^\u0003_\u001c\u001f\u0019^\u000b\u001f\f\u001a\u0019g:\u0010\u0007\u0013[g\u001e\u0014\u0004";
        objectArray[30] = " \u0019oH-\u0018<\u0003m\u00147\f,\u0000&\u00053\u0004*\u0005|H>\u001d&Ez\u00031\t*\u0019&/\r\b!\u000fm\u0014>\u000f#\u000e:\"";
        objectArray[31] = "\u000fnA\u001eAA\u0013tCB[U\u0003w\bS_]\u0005rR\u001eRD\t2TU]P\u0005n\byaQ\u000exCBVFRX";
        objectArray[32] = "v\tB\"s<j\u0013@~i(z\u0010\u000bom |\u0015Q\"h$i\u0017\u000b\u00f6";
        objectArray[33] = "HkLe\u0014\u0014Ju\u0005\u0006\u001f\u000fUpSx\u0006IAJ_*\u001d\u0010";
        objectArray[34] = "U\u0006\u0007\f)kU\u0006\u0010P%dOM\u0010N%qH<@\u0011v";
        objectArray[35] = "\\LM7\u0004J@VOk\u001e^PU\u0004z\u001aVVP^7\u0017OZ\u0010X|\u0018[VL\u0004\u007f\u0019QG\u0010c_\u0019QGlOw\u0012ZA[X";
        objectArray[36] = "\u007fuwh\u0014\u000fcou4\u000e\u001bsl>%\n\u0013uidh\u0007\ny)b#\b\u001euu>\u0014\u0003\u0014tbb\u0005\t\u0014dbh2";
        objectArray[37] = Double.TYPE;
        RusherhackImpl32.t[37] = "java/lang/Double";
        objectArray[38] = Float.TYPE;
        RusherhackImpl32.t[38] = "java/lang/Float";
        objectArray[39] = "(FE\u007fxP*X\f\u001csK5]Zbj\r!";
        objectArray[40] = "\u000f$\u0013LAl\u0013>\u0011\u0010[x\u0003=Z\u0001_p\u00058\u0000LZt\u0010:Z\u013f";
        objectArray[41] = "\u000f@6VwA\u0013Z4\nmU\u0003Y\u007f\u001bi]\u0005\\%VlY\u0010^\u007f\u053c";
        objectArray[42] = "I6Lk]\\U,N7GHE/\u0005&C@C*_kFDV(\u00057JGB!Yk\u0242";
        objectArray[43] = "bx?-U\u001c~b=qO\bnav`K\u0000hd,-F\u0019d$-j\t,ao5fI\u001dEk6gK\f\u007fH9pB";
        objectArray[44] = "W?hK\u001aMK%j\u0017\u0000Y[&!\u0006\u0004Q]#{K\tHQc}\u0000\u0006\\]?!,;[Q>|\n\u001aYZ!j";
        objectArray[45] = "is2<Y\fb|#s>\u000eww#8\u0005";
        objectArray[46] = "\t[#g\f&\u0015A!;\u00162\u0005Bj*\u0011!\u0003\u00077,\n'\u000fG#g0&\u000bK!;-6\u0012]-'\u0019";
        objectArray[47] = Character.TYPE;
        RusherhackImpl32.t[47] = "java/lang/Character";
        objectArray[48] = "\u0010}\u000bW V\u0010}\u001c\u000b,Y\n6\u001c\u0015,L\rGNIy\u000e";
        objectArray[49] = ";\u000e\u0004h\tL%\u0006\u001e'jX!K7gSK(";
        objectArray[50] = "h\u00182=@\u001ac\u0017#r#\u0017v\u0011";
        objectArray[51] = "\u007fA$o\u0016\u0010aI> k\u0000a";
        objectArray[52] = "a\u0001*?\u0007 a\u0001=c\u000b/{J=}\u000b:|;m Z";
        objectArray[53] = "\u000fr4\fk\u0013\u0004}%C\u0003\u0013\nr6";
        objectArray[54] = "l\u001eo!R;p\u0004m}H/`\u0007&lL'f\u0002|!A>jBOcO,b\u0000{";
        objectArray[55] = "E1\u001fo{k\u0002iZr\u001a\u05289i\u0000sa8\u0006fX1x";
        objectArray[56] = "\u001cx=E{V[ xX\u001a\u04df` \"Ya\u0005_/z\u001bx";
        objectArray[57] = "\u0012^p7w\u000e\u0005\u0019u0N#<gV\u0001\u0012h\u0012^p7w\u000e\u0005\u0019u0";
        objectArray[58] = "]\u001bg_pL\\\u001bc\u0013\u0017\u001aT\u0005>H\u0017\u0016\\\u0016'\u0013*O\u0002Z8.p\f\u0002\u0018$\u0013l\u000fB\u0001_\u0013r\t\u0006\u0011!S+\u0010Hj";
        objectArray[59] = "\t\u001a}g)tXBabV'^\u0003A77'S\u0003\u0001\"/7IA8%,pQ\u007f";
        objectArray[60] = "6\"VJtUm'FE\u0011\u0109\f O\u0017aTfjEP|k1~M\u0010j\u0015q'T^\u0011";
        objectArray[61] = "P*[X\u0016]L)\u001bAm\u001bZ*,G\u0003\tJ2\u001cq\r\t[1\u001fq\u0011\tK;`\u0016]\u0018\rn\u001d\u001a\u0006\u0003LV]O\u0014_L(\u001d\u0016\r\u00117";
        objectArray[62] = "Chq/\u0007\u0014Ibn~kF\u0018ovN\u001aU\u0015j\fm\u000eGBo7k\u0007\u0015\u001d\u00060\"\u0013\u0017@{<y\bVx";
        objectArray[63] = "fby\u0014(L0ih\u0017\u0013GnnhQ\u0013\u0011oz>PmQ6cp+";
        objectArray[64] = "9xE3dP<!Ll\u0006\u028aEgEloP:cF.x/<~\u00155yP8}W\"\u0006V%.L#yR&l[\\\u007fOuwZ#{L7`%acVze[!:O4\u001e";
        objectArray[65] = "\n\u0012\u0010\u0001 `\bF\u0015\u0012Ro\u0002J\t\u001c;c;D\t\f?\u0005Y\u001d\u0015KjxUF\u000e\nR";
        objectArray[66] = "`\n]H\u0003\f;\u000fMGf]7OdF\u000fV73FMV[%LBN\u0014LZ";
        objectArray[67] = ",/v>.dw*f1K\u0250\u0016,q'v%*});s";
        objectArray[68] = "^Y\u000e%\u0019<_Y\ni~m\\D6i\u001by\u0005SH)B`K(";
        objectArray[69] = "\fk\u001dJSs\u001b,\u0018MjM!^ x0\u0015\fk\u001dJSs\u001b,\u0018M";
        objectArray[70] = "\u000f,^M\u0011@\u0005&A\u001c}\u001aY3\u007f\u0001\u0005\u0014XB\u0018\u000bE\t\u000b(R\u0001\u0002\u00144yXH\rF^3R\u000f\u0010y\u000f9\u001b\u0000B\u0013E3\\\u001d}E\u0004:\u0019H\u0000I_!Xp";
        objectArray[71] = "s*\u007f.\u001f\ty `\u007fs\u04dbHx2kI\b5tip\b0u!{,\bN5xbbs";
        objectArray[72] = "(ih2^5)il~9e6q/\u0019Tb0q6,]dL`)<C7ug*{[\t4a/9\u000703bh!9q5g*}\u0000v6 2CAp3bnzFstzPxB1<':2Hv!\u0018m&@67f-\u007fYxL";
        objectArray[73] = "\u001bb)\u0001mg[&\u007ff4\u001a\u0019g|\u00167\u007fKdf]]#\u001a9h\f8q\u0019##f";
        objectArray[74] = "I\u000bfF69^LcA\u000f\u0012p+GcI\u0016dwcEc \u0019\u0011t\u0002f'";
        objectArray[75] = "W\"\u0005K\bO\u0006*U\u0016i\u02aa80[\f\u0012\b\u0007?\u0003N\u000b";
        objectArray[76] = "\u0007\u00031+Y<\u0004\u000fq&=(\u0000\r^ME*\u0012\u000b1tB)U\u0013\u000fpX*R\nq0\u00013\u001cq";
        objectArray[77] = "`\n\u001b\u001d\u00064wM\u001e\u001a?=d\n<\u000bC?f\u0011\r\u0003R)\t\u001d\u0012\\Gld\u0010\u001b\u0001\u0006R";
        objectArray[78] = "\u001f7p1F/\bpu6\u007f(\r\u0007q \u00164\u00127W'\u0003$\u0019,f?\u007fuF3&v\u0002y\u001d(gN";
        objectArray[79] = "?\\\u0005r&2!\u000f\u001coK\u0385]\u000eJh. \"\u0010\u0019q3";
        objectArray[80] = "\b#y\u0007h`^(h\u0004Sx\u0019>\u0001\t?|U `T>c[B0T/1\u0006#mU0?dsmDbb\u0005.l[l\u0000";
        objectArray[81] = "|\u0003%:E,-[9?:\u007f+\u001a\u0006fVl&f!~Ejx_&}\u0002rF";
        objectArray[82] = "C\\h?W\u0012\u0019_o)l\u0004B\u001aO$\u0010\u0006D\u0012\n+R\u001eWYdqQ\u0019Ab";
        objectArray[83] = "`\fgp3uc^e?Nw|I\u0001k*e|5nn2)sT3o-'\u0011";
        objectArray[84] = "\u0005_\u0015\r\u000bD]^B\u00037\u0548`W\u001e\u0004X\u0014\f\u000f\u001fSV";
        objectArray[85] = "+(\u0007!j-}+\u0015;\u0005%v&\n\\4/gg\u0014=i.xiv";
        objectArray[86] = ";$Z,S\u0002h9O$2\u0476V5Q*L\u001f:kG4C`jkEr\n\u001df0^32";
        objectArray[87] = "Q\u0013{\u00114k^\u001b(C\nyHS\u001aAkzTL;`mq/\u0016$S5zQV}J{\u0001";
        objectArray[88] = "y<\u0012oA4|e\u001b0#\u0577\u0005a\t8Sto+\u0003\u007fNK8?\u000b?X5xf\u0012q#";
        objectArray[89] = "3\u0001\u0015\n\u0012R6X\u001cUp\u04f4OZ\u0010\u001cOV1\u001aI\u0005\u0001-";
        objectArray[90] = "0zTtJza\"Hq5\u0114\n$SqEy`nY6XF";
        objectArray[91] = "M#s%?'\u001b a?P)\u0014&D5 5}a2 jq\u0000mi;+I";
        objectArray[92] = "f\u0014*\u0002R\u001bjT7N+\u0015h\u0007-ZW\u0013njgMZ\t{\u00041NH\u0013\u0014";
        objectArray[93] = "h\u0010\u0019/4w3\u0015\t Q\u0477R\u0012\u0000r!v8X\n5<I";
        objectArray[94] = "kTg\"kY:\f{'\u0014\u001e6Kg\u001f)\u0000(\u000e`aiY1@\u001b";
        objectArray[95] = "TcO\u001d\"\t[k\u001cO\u001c\u0018A:\u000e]{\u0019`<\u0005&d\u001aU!K\u001fc\u0019\u00129u^e\u001cPeLYf[H[\r_c\u0019\u0014b\n\\$\u0001*#\fYf]\u0013$\u000f\u001e~c\u0017>\f\u0019g\u001dWg\u0015W\u001c";
        objectArray[96] = "=I\u0006%-C*\u000e\u0003\"\u0014J9I,3qHT\\Q3hA8_\u0005:x%";
        objectArray[97] = "5^r<\n =D)9q36]~1\nK4^--O&9Wpl";
        objectArray[98] = "[\u0011\n\nes\b\f\u001f\u0002\u0004\u04a46\u0005\bP|/[\b\u0001\r=\u0011";
        objectArray[99] = "=\u0001\u001dg+`}EK\u0000\u011a\u001d=PQ=w$7ZNl";
        objectArray[100] = "$\u000bJ+y+uSV.\u0006\u04dc\u001eR\u0006n</c^]u}\u0017";
        objectArray[101] = "Hp!l\u0004v\u0019(=i{\u0184r)m)Ar\u000f%62\u0000JOp$n\u00004\u000f)= {";
        objectArray[102] = "` tn$' d\"\t\u0524Zaz94kf0\"%1\u0014=)e+xi`).t\tl#$e{0k c}Eqm%!!|vnb9\u001fxlme a85t+[";
        objectArray[103] = "\r\u0014k\u0019\u0001\b\u0017\ba\u001e9\u001b\u0003\u0016X\u0011_\u0018\u0003\u0010o\u00069\u0010\u001fRs\u001b\u0005\u0011\u001fV?|";
        objectArray[104] = "-:O\u0002?+6<\u001b\u0016V708J\u0017:\u0005ax\u001aAVi&|ZO<#,;Gp";
        objectArray[105] = "5\u0006F@[R?\fY\u00117\u000ei\u0015@\u0010|\u000fo\u0003X\u0010[kv\u0011D\u0007\tRq\u0012\u0003\u001f7\u0013w\u0017AC\u000e\u0014tPY}\f\u00106\u0018\u0004\u0017F\u001aq\u0005;A\u0007\u00134PFM\\\buh";
        objectArray[106] = "\u001d\u0016yw+o\u0017\u001cf&G*G\u0013gJz3_G\u007f4:jF\t\u0004";
        objectArray[107] = ")7\u001b\u001cW@>p\u001e\u001bnc\u0007\u0015:&#`\u001cK\u001e\u001f\u0002Yy-\tX\u0007^";
        objectArray[108] = "\u001a\u001a\u0006$,M\u001bK\u0005u\u001dI\u001a])|y[\u001a!Fya\u0017\u0015@\u001bx~\u0019w";
        objectArray[109] = "L%/>\u001ew\u0019'-0l&\u001e\"N/\u0003(\b\"n3lw\u0019no.R-\u000f9vB";
        objectArray[110] = "0\u0002\u0003 ,Pm\u0002H\u007f]B-\u0019\u0001.<F,p\u001f+!UjMFumJW";
        objectArray[111] = "Nx\u0010B\fwY?\u0015E5Tf_7=\\mK{E[K*N|";
        objectArray[112] = "v\u001d+M6.-\u0018;BS\u01c0LMrA/t N&H?\u0010vA5\u0015,,'\u0019)\u0010S";
        objectArray[113] = "b./\u000f,Qo'rN\u0012]u&k\u001en[sK!\tcAf%w\nq[\t";
        objectArray[114] = "BMQ98\u0018Z\u001cQ<]\u0002X\tR+<\u001dY\tr1<\u0006^\u001bW6/\u0017Sr\u000fg%@\u0007\u000f\u0003<>\u0001";
        objectArray[115] = "WP1E@QR\u00039B\"E\u0006Q\u0013\u0005OIj_0\u001f\u0012]U\rl\u0007Y,\t^3\u000b\u0012T\u0006Cj\u001d\"";
        objectArray[116] = "\t\n7A\u0014\u000fINa&\u018dr^T~\u0019\u001f\u0012\b_o\u001a";
        objectArray[117] = "OM?#n\u0007\u0019F. U\nEP=m\u000e\n_,5b(VZC9\"5\u001a#";
        objectArray[118] = "(>@Ep\u001e?yEBI3\u0001\u000bp: \u0004-=\u0015\\7C(:";
        objectArray[119] = "B*U\u0000\u0014,\u0002n\u0003gIQCp\u0018Z[m\u0012(\u0004_";
        objectArray[120] = "Q7|\u000b\ti\t6+\u00055@4:\u007f\u001eN<\u000b5'\\W";
        objectArray[121] = "\rcb&R\u0016\b:ky0\u011aq8g0\u000f\u0012\u000fx>)Ai";
        objectArray[122] = "2}g\u001f\u0019I:g<\u001abM5dK\u0012\u000fG5~z\rbI=&~H\u000fD4{?v";
        objectArray[123] = "\u0010\u0011{W{V\u0011@x\u0006J\u03e6}\u0016:\u001ep\u0005\u0000\u001aa\u00051=";
        objectArray[124] = "n\u0013A\u001c\to3\u0013\nCxjn\u001aVr\u001e,k\u0013\u0000\u001cD/l\u0005;";
        objectArray[125] = "jZ\"\u0018X9<Q3\u001bc6kGZ\u0016\u000f%7Y;K\u000e:9;kK\u001fhdZ6J\u0000f\u0006";
        objectArray[126] = ",9?nk\u0015&3 ?\u0007\u0495\u0017kr+=\u0014jg)0|,";
        objectArray[127] = "F\u0011mkv\u0003L\u001br:\u001a@\u0010\u0019|;`:\u001a\rj8kGG\r!g\u001aB\u0004\u0000jh#E\u0007GrVbC\u0002\u0005.oe@E\u001d\u0010k\u007fCB\u0004n+&Z\f\u007f";
        objectArray[128] = "u\"KGi\u0002/!LQR\u0010iuON6\u0005oq)L2\\zcVH1\u001em\u001cPUb\u0005lcTV \u0012\u0013f\u0015H7\u0010*z\u0015W5l";
        objectArray[129] = "-iI3U;k+T8\u0012\u0001q<M8MmCk\u000bf\u001a:\u0014!O=Xhm:IiL\u0001";
        objectArray[130] = "\u0010b\u0002_kD\u000e1\u001bB\u0006\u0159r?\u0002]bZ\u0010l\u001fHj;";
        objectArray[131] = "&\u001b\u0004\u0001\rhwC\u0018\u0004r\u01e3\u001c\u0005\u0012D\u000e%l\u000e\u0005\u0000\u0016T";
        objectArray[132] = "]HZA=2^D\u001aLY2ZF4'!$H@Z\u001e&'\u000fXd";
        objectArray[133] = "D\u0017sp\u00105\u0004S%\u0017\u0156HEM>*_t\u0014\u0015\"/ 0\u0006W8)\u00197\u0005\u0010 \u0017X1\u0000R|._2GJB+\u00100E\u0010?'K+\u0004(";
        objectArray[134] = "4VY\u007f9lnU^i\u0002z/\u0013[Hk~(\tK\rd<0\u001a\u0000c>?7\f;";
        objectArray[135] = "iV-?\u0003|3\u001f#)V@>\u000bz-\u0015\u001e9\u000b`)i90_t;\u0016=3\u001dcD";
        objectArray[136] = "Yc q]i\u0002f0~8\u024dc\";kBiZ%8,ZW\u001b#=n\u0006n\u001c zv8m\u0006&\u007fk\u0004<^:z\u0014";
        objectArray[137] = "\\j\u007f\u0018\u0005#W};\u0000t\u00a7'x~\u001b\u000em\u001e\u007f}\\\u0016S";
        objectArray[138] = "Y'\u0015D|D\\~\u001c\u001b\u001e\u046c%=\u0013KqYZ8JB.";
        objectArray[139] = "%2 \u001adv=c \u001f\u0001u#@$\u001dkp5aB\u001es*>i-\u001d\u007fj3\r~Dy.`pr\u001fboX";
        objectArray[140] = ";d})z$ b)=\u00138&fx<\u007f\nw' e\u0013f0\"hdy,:eu[";
        objectArray[141] = "rbT\u001b?}d4\u0010\u0011[zi+.Y\"`ze\u0017^!'b[VX$e>bQ[c}\u0000#W^!!9$T\u00199\u001f";
        objectArray[142] = "n:\u0010V\u001d\\?2@\u000b|\u0113\u00017A[\u001d];$N\b\u0013";
        objectArray[143] = "`*\u0019+*\u0011h0B.Q\u0013f# +7\u0017nO\u00120o\u001cn \u0011</\u0011\nr\u001d;n\u0001t2D\" z";
        objectArray[144] = "r\u0005\u0006+U\\l\u001bL*k\u0002j\u001bc\"\u000f\u001eag\u00060S\u00133\rL:\u0014\u000e\f";
        objectArray[145] = "ET>Q}\b\u001a\f2^\u0012\nXZ'[n\f^7mLc\u0016KY;Oq\f$";
        objectArray[146] = " SpaZl#\u0001r.'n<\u0016\u000b~V\u0001`\u00064\"E`=\u0007+,'";
        objectArray[147] = "g&e\u0013h!d*%\u001e\f5`(\u000but7r.eLs456[Hi72/%\b0.|T";
        objectArray[148] = "\u000fN+$\u00055\u0004Yo<t*\u0019X\u00135\u0015*\u0014XSdD=N\u001c.h\u001f&\u000f$+!\u000b?J\u001d,\"L't";
        objectArray[149] = "ygu\u000bq/q}.\u000e\n+~~Z\u0005l8Ior\u000eg>~x\u0014\u0005v\u007fay)\u0019u?x\u0002";
        objectArray[150] = " \".~c\\7e+yZ`\u0004\u0018\u000eL\u0000: \".~c\\7e+y";
        objectArray[151] = "oi&\u0005y\u0003x.#\u0002@.BT\u0007<\u001ceoi&\u0005y\u0003x.#\u0002";
        objectArray[152] = "kZ\u0006BBU,\u0002C_#\u0207\u0017\u0002\u0019^X\u0006(\rA\u001cA";
        objectArray[153] = "|$,\u007fFeyw$x$c,5\u0011\"_y+-\"C\u0018(9sw>\u0014s\"2O~Aa~21>\u0018x0I";
        objectArray[154] = "\u0019g\"\u000b-ACqu\u0012A\u0005Jbs\u000b=\u0012]\r-H<\u001cLm+\u000b#\u0002'0w\t~\u0004Yp.\u00100\u007f";
        objectArray[155] = "VI\bx&%\rL\u0018wC\u01f5lK\u0011%3$\u0006\u0001\u001bb.\u001b";
        objectArray[156] = "V+r\u000f\u000b\u0019\u0016o$h\u047edPq:W@\u001a\u0010(#\u0019;";
        objectArray[157] = "ncjZ\u0018&);/Gy\u041f\u0012$z\f\u00183(7u_\u0016";
        objectArray[158] = "Z.Q\u0013\u001ciMiT\u0014%Pt\by %fO>BUCq\b;E";
        objectArray[159] = "UOe\u0002\u001e\u0005VC%\u000fz\u0005RA\nd\u0002\u0013@Ge]\u0005\u0010\u0007_[";
        objectArray[160] = "\\k.\fHx\u0002}0\u00037{_{\u0007\u001bKy]`6\u00037}Nk3KQj\tn4r";
        objectArray[161] = "\u001cP\u0000}C\u0000\u001aVU9_>@\u00019x\u0004FN\u0015\u0003>F[ER";
        Object[] objectArray2 = objectArray;
        objectArray[162] = "8\u001fQ]Rpn\u0014@^in=\u001aT\u000f\u0012\u00105\u001dJ\u0001\u0006sjEF\u000ei";
    }

    private static Class v(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl32.u(l, l2);
            object = s[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl32.s[n] = clazz = Class.forName(t[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field k(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field l(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl32.k(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl32.l(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field w(long l, long l2) {
        int n = RusherhackImpl32.u(l, l2);
        Object object = s[n];
        if (object instanceof String) {
            String string = t[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl32.v(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl32.v(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl32.k(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl32.s[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl32.l(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl32.s[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl32.v(953007370328311L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method k(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method l(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl32.k(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl32.l(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method x(long l, long l2) {
        int n = RusherhackImpl32.u(l, l2);
        Object object = s[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = t[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl32.v(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl32.v(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl32.k(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl32.s[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl32.v(953007370328311L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl32.l(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl32.s[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl32.v(953007370328311L, 0L);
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

    private static MethodHandle f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'C' || c == '\u00ff' || c == '\u00e3' || c == 'y') {
                field = RusherhackImpl32.w(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'C' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ff' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl32.x(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'p' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cf' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl32.f(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite g(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl32" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl32.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl32.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

