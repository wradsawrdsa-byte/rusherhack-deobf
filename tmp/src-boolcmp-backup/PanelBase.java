/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.api.ui.panel;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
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
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.api.render.IRenderable2D;
import org.rusherhack.client.api.render.IRenderer2D;
import org.rusherhack.client.api.render.font.IFontRenderer;
import org.rusherhack.client.api.ui.ElementBase;
import org.rusherhack.client.api.ui.ScaledElementBase;
import org.rusherhack.client.api.ui.panel.IPanelItem;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelItemBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.interfaces.IClickable;
import org.rusherhack.core.interfaces.IHideable;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.interfaces.IReferenceable;
import org.rusherhack.core.interfaces.IScrollable;
import org.rusherhack.core.interfaces.ITickable;
import org.rusherhack.core.interfaces.ITypeable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class PanelBase<T extends IPanelItem>
extends ScaledElementBase
implements IRenderable2D,
ITickable,
IClickable,
IScrollable,
ITypeable,
IHideable,
JsonSerializable,
INamed,
IReferenceable {
    private final String field263;
    private boolean field250;
    public final PanelHandlerBase handler;
    public final List<T> items;
    private String field265;
    private static final long a;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final Object[] q;
    private static final String[] r;

    public void setVisible(boolean bl) {
        long l = a ^ 0xB4FBC8CE7D5L;
        boolean bl2 = bl;
        PanelBase panelBase = this;
        panelBase.field250 = bl2;
    }

    public T addItem(T object) {
        long l = a ^ 0x754E5432F7F0L;
        PanelBase panelBase = panelBase2;
        PanelBase<T> panelBase2 = object;
        object = panelBase;
        PanelBase<T> panelBase3 = panelBase2;
        ((PanelBase)object).items.add(panelBase3);
        return (T)panelBase3;
    }

    public List<T> getItemList() {
        long l = a ^ 0x18D897EA9367L;
        return this.items;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        boolean bl;
        block22: {
            block23: {
                boolean bl2;
                block26: {
                    block27: {
                        int n;
                        long l;
                        block24: {
                            block25: {
                                l = a ^ 0x3924F6AC6F3BL;
                                n = PanelItemBase.invoke64();
                                PanelBase panelBase = panelBase2;
                                PanelBase panelBase2 = object;
                                object = panelBase;
                                try {
                                    bl = panelBase2 instanceof JsonObject;
                                    if (n == 0) break block22;
                                    if (!bl) break block23;
                                }
                                catch (class_151 class_1512) {
                                    throw PanelBase.b(class_1512);
                                }
                                panelBase2 = (JsonObject)panelBase2;
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            long unused0 = 0x430DCAB4A5120210L ^ l;
                                                            bl = "name";
                                                            if (n == 0) break block22;
                                                            if (!bl) break block23;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw PanelBase.b(class_1513);
                                                        }
                                                        long unused1 = 0x13B43579A9707853L ^ l;
                                                        bl = panelBase2.get("_#\\'").getAsString().equalsIgnoreCase(((PanelBase)object).getName());
                                                        if (n == 0) break block22;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw PanelBase.b(class_1514);
                                                    }
                                                    if (bl) {
                                                    }
                                                    break block23;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw PanelBase.b(class_1515);
                                                }
                                                bl2 = panelBase2.has("\u000e");
                                                if (n == 0) break block24;
                                            }
                                            catch (class_151 class_1516) {
                                                throw PanelBase.b(class_1516);
                                            }
                                            if (bl2) {
                                            }
                                            break block25;
                                        }
                                        catch (class_151 class_1517) {
                                            throw PanelBase.b(class_1517);
                                        }
                                        bl2 = panelBase2.has(";");
                                        if (n == 0) break block24;
                                    }
                                    catch (class_151 class_1518) {
                                        throw PanelBase.b(class_1518);
                                    }
                                    if (!bl2) break block25;
                                }
                                catch (class_151 class_1519) {
                                    throw PanelBase.b(class_1519);
                                }
                                PanelBase panelBase3 = panelBase2;
                                double d = panelBase3.get("\u000e").getAsDouble();
                                Object object2 = object;
                                ((ElementBase)object2).setX(d);
                                ((ElementBase)object2).setY(panelBase3.get(";").getAsDouble());
                            }
                            long unused2 = 0x1BE054D7E49F521FL ^ l;
                            bl2 = panelBase2.has("visible");
                        }
                        try {
                            try {
                                if (n == 0) break block26;
                                if (!bl2) break block27;
                            }
                            catch (class_151 class_15110) {
                                throw PanelBase.b(class_15110);
                            }
                            long unused3 = 0x3177CA5BDB4C46BBL ^ l;
                            ((PanelBase)object).setVisible(panelBase2.get("visible").getAsBoolean());
                        }
                        catch (class_151 class_15111) {
                            throw PanelBase.b(class_15111);
                        }
                    }
                    bl2 = true;
                }
                return bl2;
            }
            bl = false;
        }
        return bl;
    }

    @Override
    public IFontRenderer getFontRenderer() {
        long l = a ^ 0x2420244DC7DEL;
        return this.handler.getFontRenderer();
    }

    @Override
    public String getReferenceKey() {
        long l = a ^ 0x15AABF20E689L;
        long unused0 = 0x69CC558BC523D640L ^ l;
        Object[] objectArray = new Object[2 ^ 3];
        objectArray[2 & 5] = this.getName().replace("b", ")").toLowerCase();
        return PanelBase.d("\u00cd", "ui.panel.%s", (Object)objectArray, (long)-8301639972314155662L, (long)l);
    }

    public void setDisplayName(String object) {
        long l = a ^ 0x2F3CEB44F74EL;
        PanelBase panelBase = object2;
        Object object2 = object;
        object = panelBase;
        ((PanelBase)object).field265 = object2;
    }

    @Override
    public String getDisplayName() {
        long l = a ^ 0x1AE924EB9125L;
        return this.field265;
    }

    public T addItem(IFeature iReferenceable) {
        long l = a ^ 0x2C67BEE4296BL;
        PanelBase panelBase = iReferenceable2;
        IReferenceable iReferenceable2 = iReferenceable;
        IReferenceable iReferenceable3 = iReferenceable = panelBase;
        return (T)((PanelBase)iReferenceable3).addItem((IPanelItem)((PanelBase)iReferenceable3).createFeatureItem((IFeature)iReferenceable2));
    }

    public abstract T createFeatureItem(IFeature var1);

    public void sort() {
    }

    public PanelHandlerBase getPanelHandler() {
        long l = a ^ 0x3CAFC38633F7L;
        return this.handler;
    }

    public PanelBase(PanelHandlerBase<? extends PanelBase<T>> panelHandlerBase, String object) {
        long l = a ^ 0x75D7E8ED131FL;
        PanelBase panelBase = object2;
        Object object2 = object;
        object = panelBase;
        Object object3 = object;
        ((PanelBase)object).field250 = 3 & 5;
        Object object4 = object;
        ((PanelBase)object3).items = new ArrayList<T>();
        ((PanelBase)object3).field263 = ((PanelBase)object3).field265 = object2;
        int n = PanelItemBase.field413();
        try {
            ((PanelBase)object).handler = panelHandlerBase;
            if (Setting.string140()) {
                PanelItemBase.field148(++n);
            }
        }
        catch (class_151 class_1512) {
            throw PanelBase.b(class_1512);
        }
    }

    @Override
    public IRenderer2D getRenderer() {
        long l = a ^ 0x1DE8804BD9C0L;
        return this.handler.getRenderer();
    }

    @Override
    public JsonElement serialize() {
        PanelBase panelBase;
        block10: {
            boolean bl;
            long l;
            block12: {
                block11: {
                    Object object;
                    CallSite callSite;
                    PanelBase panelBase2;
                    CallSite callSite2;
                    block8: {
                        block9: {
                            l = a ^ 0x7BA3B2916C83L;
                            PanelBase panelBase3 = panelBase4;
                            PanelBase panelBase4 = new JsonObject();
                            callSite2 = PanelBase.d("\u00cd", (long)488266815507233224L, (long)l);
                            try {
                                try {
                                    long unused0 = 0x46F35B07C22C3D0FL ^ l;
                                    PanelBase panelBase5 = panelBase4;
                                    panelBase2 = panelBase5;
                                    PanelBase panelBase6 = panelBase4;
                                    long unused1 = 0x26FCBF0EEB5FA1DDL ^ l;
                                    PanelBase.d("L", (Object)panelBase6, (Object)PanelBase.d("\u00cd", "name", (long)486884081530880067L, (long)l), (Object)PanelBase.d("L", (Object)panelBase3, (long)487766172886141208L, (long)l), (long)487040922131241534L, (long)l);
                                    PanelBase.d("L", (Object)panelBase6, (Object)PanelBase.d("\u00cd", ":", (long)488028090747752585L, (long)l), (Object)PanelBase.d("\u00cd", (double)PanelBase.d("L", (Object)panelBase3, (long)486559266165174674L, (long)l), (long)488770826597637843L, (long)l), (long)487663093341292178L, (long)l);
                                    PanelBase.d("L", (Object)panelBase5, (Object)PanelBase.d("\u00cd", "\u000f", (long)486884081530880067L, (long)l), (Object)PanelBase.d("\u00cd", (double)PanelBase.d("L", (Object)panelBase3, (long)486812898793501006L, (long)l), (long)488770826597637843L, (long)l), (long)487663093341292178L, (long)l);
                                    callSite = EnchantReference.$("4X1X ]'");
                                    object = PanelBase.d("L", (Object)panelBase3, (long)495308976372309557L, (long)l);
                                    if (callSite2 == false) break block8;
                                    if (object != false) break block9;
                                }
                                catch (class_151 class_1512) {
                                    throw (Throwable)PanelBase.d("\u00cd", (Object)class_1512, (long)487636721512599977L, (long)l);
                                }
                                object = 4 ^ 5;
                                break block8;
                            }
                            catch (class_151 class_1513) {
                                throw (Throwable)PanelBase.d("\u00cd", (Object)class_1513, (long)487636721512599977L, (long)l);
                            }
                        }
                        object = false;
                    }
                    try {
                        try {
                            PanelBase.d("L", (Object)panelBase2, (Object)callSite, (Object)PanelBase.d("\u00cd", (boolean)object, (long)486991384446586579L, (long)l), (long)495343079382622165L, (long)l);
                            panelBase = panelBase4;
                            if (callSite2 != false) break block10;
                            if (PanelBase.d("\u00cd", (long)487573765919360258L, (long)l) == false) break block11;
                        }
                        catch (class_151 class_1514) {
                            throw (Throwable)PanelBase.d("\u00cd", (Object)class_1514, (long)487636721512599977L, (long)l);
                        }
                        bl = false;
                        break block12;
                    }
                    catch (class_151 class_1515) {
                        throw (Throwable)PanelBase.d("\u00cd", (Object)class_1515, (long)487636721512599977L, (long)l);
                    }
                }
                bl = true;
            }
            PanelBase.d("\u00cd", (boolean)bl, (long)488357369526565569L, (long)l);
        }
        return panelBase;
    }

    @Override
    public String getName() {
        long l = a ^ 0x666730F1F765L;
        return this.field263;
    }

    @Override
    public boolean isHidden() {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x6C4437785362L;
                int n = PanelItemBase.field413();
                try {
                    try {
                        bl = this.field250;
                        if (n != 0) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw PanelBase.b(class_1512);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw PanelBase.b(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3AEC;
        if (f[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/ui/panel/PanelBase", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = e[n2].getBytes("ISO-8859-1");
            PanelBase.f[n2] = PanelBase.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = PanelBase.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/ui/panel/PanelBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (r[n3] != null) {
            return n3;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 2;
            case 1 -> 10;
            case 2 -> 28;
            case 3 -> 58;
            case 4 -> 1;
            case 5 -> 16;
            case 6 -> 48;
            case 7 -> 4;
            case 8 -> 34;
            case 9 -> 8;
            case 10 -> 13;
            case 11 -> 31;
            case 12 -> 0;
            case 13 -> 33;
            case 14 -> 21;
            case 15 -> 57;
            case 16 -> 53;
            case 17 -> 15;
            case 18 -> 14;
            case 19 -> 44;
            case 20 -> 5;
            case 21 -> 50;
            case 22 -> 39;
            case 23 -> 59;
            case 24 -> 55;
            case 25 -> 18;
            case 26 -> 63;
            case 27 -> 27;
            case 28 -> 7;
            case 29 -> 9;
            case 30 -> 35;
            case 31 -> 37;
            case 32 -> 61;
            case 33 -> 30;
            case 34 -> 43;
            case 35 -> 52;
            case 36 -> 23;
            case 37 -> 42;
            case 38 -> 29;
            case 39 -> 54;
            case 40 -> 11;
            case 41 -> 22;
            case 42 -> 56;
            case 43 -> 36;
            case 44 -> 32;
            case 45 -> 24;
            case 46 -> 6;
            case 47 -> 12;
            case 48 -> 51;
            case 49 -> 47;
            case 50 -> 40;
            case 51 -> 3;
            case 52 -> 19;
            case 53 -> 17;
            case 54 -> 25;
            case 55 -> 46;
            case 56 -> 60;
            case 57 -> 49;
            case 58 -> 26;
            case 59 -> 62;
            case 60 -> 20;
            case 61 -> 41;
            case 62 -> 45;
            default -> 38;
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
        PanelBase.r[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = q;
        q[0] = "T{e~\u0000aHag\"\u001auXb,3\u001e}^gv~\u0013dR'w9\\dZgg<\\DZgg<0uHl";
        objectArray[1] = "%mB2=Z9w@n'N)t\u000b\u007f#F/qQ2._#1Pua_+q@pa\u007f+q@p\u0007N${Iy=m+l@";
        objectArray[2] = "Jz\u0018w5:V`\u001a+/.FcQ:+&@f\u000bw&?L&\r<)+@zQ?(!Q&6\u001f(!QZ\u001a7#*Wm\r";
        objectArray[3] = "qx:qa\u0004op >\u0003\u0018hm";
        objectArray[4] = "\u0014;a)E`\u001f4pf$n\u0014?t<";
        objectArray[5] = Boolean.TYPE;
        PanelBase.r[5] = "java/lang/Boolean";
        objectArray[6] = "/mY}oL#eX6&D?mZ}BP#lq?mN)l@";
        objectArray[7] = "\u0017=[\\\u001d\n\u0017=L\u0000\u0011\u0005\rvL\u001e\u0011\u0010\n\u0007\u001eGA";
        objectArray[8] = "WXXZ\u0000@KBZ\u0006\u001aT[A\u0011\u0017\u001e\\]DKZ\u0013EQ\u0004J\u001d\\EYDZ\u0018\\eYDZ\u0018;A]G}\u0015\u0001P";
        objectArray[9] = Integer.TYPE;
        PanelBase.r[9] = "java/lang/Integer";
        objectArray[10] = "V,bE)3]#s\nT+N$zC";
        objectArray[11] = "?D\u0006}\u0001\\#^\u0004!\u001bH3]O0\u001c[5\u0018\u00126\u0007]9X\u0006} L$B\b=\u0014";
        objectArray[12] = "N\u0014<}ihB\u001c=6 `^\u0014?}DtB\u0015\u001e1dbN\u000f";
        objectArray[13] = "6;1/W\u0014=4 `7\r18\"<";
        objectArray[14] = Void.TYPE;
        PanelBase.r[14] = "java/lang/Void";
        objectArray[15] = "DHG\u0015W\bOGVZ=\u000b[K]\u0011";
        objectArray[16] = Double.TYPE;
        PanelBase.r[16] = "java/lang/Double";
        objectArray[17] = ",!!c\u0003\u0011'.0,o\u0012),2cC";
        objectArray[18] = "\u0016toX\u0014G\nnm\u0004\u000eS\u001am&\u0015\n[\u001ch|X\u0007B\u0010(}\u001fHw\u0015ce\u0013\bF;g{\u0013";
        objectArray[19] = "p\u001a]6\u0005\"l\u0000_j\u001f6|\u0003\u0014{\u001b>z\u0006N6\u0016'vF\\}\u0016#j\u001a_6\u00148r\u0005[v\u0013y~\u001a]6>#z\u0005h}\u00112m\rT{\u0012";
        objectArray[20] = "bY\u0019\u0014 \u0002~C\u001bH:\u0016n@PY>\u001ehE\n\u00143\u0007d\u0005\u0018_3\u0003xY\u001b\u00141\u0018`F\u001fT6YlY\u0019\u0014\u0017\u0019nC\u001fT&%hM\u001bH7\u0019nN";
        objectArray[21] = "?C\u000b\u0012Z+#Y\tN@?3ZB_D75_\u0018\u0012I.9\u001f\u0019U\u0006.1_\tP\u0006\u0017\u0000P\u0002YD\u0017$T\u0001";
        objectArray[22] = ":X0#\u0010A&B2\u007f\nU6Ayn\rF0\u00041h\u0003@ X2#+r0K#x\u0010Q";
        objectArray[23] = "EtMj\\pYnO6FdIm\u0004'BlOh^jOuC(X!@aOt\u0004\r|`DbO6OgFc\u0018\u0000";
        objectArray[24] = "x&\u0010\u000fa\u0012d<\u0012S{\u0006t?YB\u007f\u000er:\u0003\u000fr\u0017~z\u0005D}\u0003r&YhA\u0002y0\u0012Sv\u0015%\u0010";
        objectArray[25] = "`'*\u0013l\u001ck(;\\\u0001\u0018k4\u000f\u00173\u0005o(?\u0017";
        objectArray[26] = "|&5dV\u0007\t\u0006>kGHh\b5`C\u0012\u001c";
        objectArray[27] = "6Df>4\u001a4\u00151?L\u00194\u0004[5*\u001a4\u0002l\"L\u0019\"\u00121:7\u00149\u0013qX";
        objectArray[28] = "~\u0012YtCO'V\u0004\r\u0013]9ABl\u0016T#^U\rCS<^[c\u000fN0P86\u0004\f&ES4\u001e\u000e),";
        objectArray[29] = "n\u0011\u0015K\u0012_9JVWs\u0011mLSF4\u0001\u0004BLD\u000f_tO\u0017\u0015\u0013on\u0011\u0015K\u0012_9JVWs";
        objectArray[30] = "\u001e\u0010<\u0007_LR\r0\t<MO\u000f\u000b\u000epE_\u0019&\u0018<H@\u001c>ELE\u001bM\"u";
        objectArray[31] = "\tBbH13E_nFR2X]UA\t!O@zURb[[~\\m8UBn:";
        objectArray[32] = "J[\u0018&\u0002|\u0013\u001fE__\u007f\u001b\u0000\u0002_\u00048\r\t\u001ao\u0007a\u0014U";
        objectArray[33] = "h\u001d\ng}|1YW\u001e*y9J\u0017s\u000fn=_\u0016d,B(N\u000e\u001e/x+NZ}+j8\\ks>o/]\fb!:$#";
        objectArray[34] = "\u0018\"\u000e1\u0002vB,\u0017!d$^1\u001d7\u001f\bH*\u0013)\t\u0002N7\u0019S['].\u0012l\u0001)D>th\u001fuC%\u001fj\u0005wLL";
        objectArray[35] = "%\bO1f\u0005|L\u0012H\u021cz&XT*<E|VM:";
        objectArray[36] = "I\u001bp$1\"\u0013\u0015i4Wg\u001b\rn/<pv\u0015iz3m\u0013\u001eh4i\u001d\u0016\u00166\"'x\u001d\u0017xxW\"\u0018\u000fh hx\u0016\u0016xF";
        objectArray[37] = " \n7\u0004B\u0004yNj}\u024e{'Oj\u0019\u0017\u0010%Uh\u0016";
        objectArray[38] = "Y.\u0016]P\u000b]l_\u0015i\u02f2g*\u0018P\u0005\u0001[\u007f\u001d\u0015\u000fb";
        objectArray[39] = "/&^\u0016bUk,\u0016\u000fX\u018a\u0010f\u001fL<\u0007{d\u0005N3ny1\u0014@`\u0003-c\u001a\u000eX";
        objectArray[40] = "6+;gS~9io18a0)TVRx2)4&_#c5\u0004?Tjmmik\u0006d#U";
        objectArray[41] = "\u0007:u|g3^~(\u0005\u0218L\u0004jng=s^dww";
        objectArray[42] = "\n\\f*)4\bKwZ#g\u0004ua<0P\u0015]j76g\u0002;<b|i\u0017@w&43x";
        objectArray[43] = "zln\\\u0019to3(Ws1\u0017h8W\u0011{(26N\u0001\u001d(9,O\u0015\"r75_s";
        objectArray[44] = "\u0003\u0019/57xG\u0013g,\r\u0542<Ynoi*W[tmfC";
        objectArray[45] = "s\u0013\u000fu3H*WR\fe7r\u0015\u001c|4W\u007f\u0013\u0011i\u000f\nw_\u001e7o\u0007qR\u000b\f";
        objectArray[46] = "\t\u0005uZ\u0003\\R\u0002{Zh\\U\rQJ\u000fMT\u001buAh\nW\u001bkVWPY\u0002{0YTG\u00022\u0000\rD\u0002^\tY\u0004E\tYd\rVKGa";
        objectArray[47] = "2C\u001aZ83k\u0007G#k!r;\u0012FiL1\u0013\u0001Absk\u001d\u0018Q\u0004";
        objectArray[48] = "\u0005b;t\u001d!\\&f\rZ3E\u0002;v@4]1Z6Zb]514@`R\\3aQn\u00011g3_ 9";
        objectArray[49] = "\u001f\u0003\flZpFGQ\u0015\u000fcO|\u0011x\u0003\u000fNB\u0001n\u0018h_]Tefb\\Q\u0016k\u0001sC\u0004\u001d\u0015";
        objectArray[50] = "A\u0014e~:\fBM|\"YU\u0017C\u001e(+_\u0017@tj(^B/%ieX\u0012D'sgW{";
        objectArray[51] = "\tCD\\mHP\u0007\u0019%*ZO\u001cLA0EX}\u0019F/EV\u0013U[#K5";
        objectArray[52] = "h)>hg,qsi \u0007mjsz}@}\u0003,|,czh.f.l\u0013h)>hg,qsi \u0007";
        objectArray[53] = " C+@D>{D%@/>|K\u000fPH/}]+[/h~]5L\u00102pD%*\u00109jE1\u0015J7sUWCC' \u001f:\u0017\u0011)n'";
        objectArray[54] = "ty\u0005\u0019Gu.w\u001c\t!6,S\u0018\u0004L0\u0000~\u0004\u0016!u%m\u001d\u001d\u001e/+t\r{";
        objectArray[55] = "W3/\u0006sq\f4!\u0006\u0018w\n+SSvb\u00051l\tx{\u0015Wo\u000ffj\u00049#\u0012jdg";
        objectArray[56] = "->X\u0012\u000f%)|\u0011Z6\u03ab\u0013:V\u001fZ//oSZPL";
        objectArray[57] = "\u00121a\u000bI$\u001ds5]\";\u00143\u000f:H\"\u00163nJEyG/^SN0Iw3\u0007\u001c>\u0007O";
        objectArray[58] = "}\u0010~\u00154\u0005rR*C_\u000e{\u0012\u0010$5\u0003y\u0012qT8X(\u000eA";
        objectArray[59] = "|\bLo\u001d\u0019*UXelG\u0010ZHt\u000e\r/\u0000Fm\u001ek/\u000b\\l\nTu\u0005E|l";
        objectArray[60] = "\u0000\u0013)=M^[\u0014'=&WY\fUhHMR\u0011j2FTBwn,\u001aSY\u001cl6\u0018\\0";
        objectArray[61] = "t/\u001b\b3!82\u0017\u0006P %0,\u0001\u001a(/(\b\u00136Os7Y\u001e9$q-[\u0011P";
        objectArray[62] = "+TPE)U$\u0016\u0004\u0013B^-V?t(S/V_\u0004%\b~Jo";
        objectArray[63] = "krIe#&1|PuEw3fVn9\u0019krIe#&1|PuExhzRb8zo{\n\u0007zw.~U8 y7n3";
        objectArray[64] = ",r<1@g(0uyy\u0180\u0012v2<\u0015m.#7y\u001f\u000e{$<pAc/v2>y";
        objectArray[65] = "gE,=d\u0003>\u0001qD8\u0015=\u0017))\"|)\u001c-4=B+\u000b<";
        objectArray[66] = "@\u001bZ\u0014'+\u0019_\u0007mz/<DW\u0001v2|\u001e@Q\u007f=\u0017\u001cZSpT";
        Object[] objectArray2 = objectArray;
        objectArray[67] = "~&GSf\f%!IS\r\f\".cCj\u001d#8GH\rZ 8Y_2\u0000.!I9f[w:[\u0006\u007f\u0001 r;Pa\u0015~zV\u00043\u001b0B";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PanelBase.a(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                PanelBase.q[n] = clazz = Class.forName(r[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = PanelBase.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PanelBase.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = PanelBase.a(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = r[n];
            int n2 = string.indexOf(8);
            Class clazz = PanelBase.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PanelBase.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PanelBase.a(clazz3, string2, clazz2)) != null) {
                    PanelBase.q[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PanelBase.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PanelBase.q[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PanelBase.b(303455328695821L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = PanelBase.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PanelBase.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = PanelBase.a(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = r[n];
                int n3 = string2.indexOf(8);
                clazz3 = PanelBase.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PanelBase.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PanelBase.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        PanelBase.q[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PanelBase.b(303455328695821L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PanelBase.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PanelBase.q[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PanelBase.b(303455328695821L, 0L);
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

    private static MethodHandle a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00ba' || c == '\u00c6' || c == '\u00fe' || c == 'U') {
                field = PanelBase.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ba' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c6' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PanelBase.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'L' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00cd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = PanelBase.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/panel/PanelBase" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PanelBase.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(PanelBase.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T d(Object... args) {
        return null;
    }
    private static <T> T get(Object... args) {
        return null;
    }
    private static <T> T has(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

