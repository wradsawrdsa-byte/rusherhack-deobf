/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.ui.theme;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.awt.Color;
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
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.setting.ColorSetting;
import org.rusherhack.client.api.ui.ElementHandlerBase;
import org.rusherhack.client.api.ui.hud.HudHandlerBase;
import org.rusherhack.client.api.ui.panel.PanelHandlerBase;
import org.rusherhack.client.api.ui.theme.ThemeBase;
import org.rusherhack.client.api.ui.window.WindowHandlerBase;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.feature.IFeatureConfigurable;
import org.rusherhack.core.serialize.JsonSerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public interface ITheme
extends IFeatureConfigurable,
JsonSerializable {
    public static final long a = 0L;
    public static final String[] d = null;
    public static final String[] e = null;
    public static final Map f = null;
    public static final Object[] q = null;
    public static final String[] r = null;

// [decompilation] body replaced: obfuscated control flow
    @Override
    default public boolean deserialize(JsonElement var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    @Nullable
    default public WindowHandlerBase getWindowHandler() {
        return null = null;
    }

    @Override
    default public JsonElement serialize() {
        JsonObject jsonObject = null;
        block29: {
            Object object = null;
            Object object2 = null;
            long l = 0L;
            block28: {
                CallSite callSite = null;
                block26: {
                    block27: {
                        CallSite callSite2 = null;
                        block30: {
                            block25: {
                                CallSite callSite3 = null;
                                block24: {
                                    CallSite callSite4 = null;
                                    Object object3 = null;
                                    ITheme iTheme = null;
                                    block22: {
                                        ITheme iTheme2 = null;
                                        block23: {
                                            l = a ^ 0x534A9ACF1085L;
                                            callSite = ITheme.e("L", (long)-312386816027722190L, (long)l);
                                            iTheme2 = object3;
                                            jsonObject = new JsonObject();
                                            try {
                                                long unused0 = 0x578D2849E93B7C57L ^ l;
                                                ITheme iTheme3 = iTheme2;
                                                iTheme = iTheme3;
                                                ITheme.e("$", (Object)jsonObject, (Object)ITheme.e("L", "~~}z", (long)-313267456875619047L, (long)l), (Object)ITheme.e("$", (Object)iTheme3, (long)-313086126814533328L, (long)l), (long)-315164164823783467L, (long)l);
                                                if (callSite == null) break block22;
                                                if (ITheme.e("$", (Object)ITheme.e("$", (Object)iTheme, (long)-314764699025797599L, (long)l), (long)-313843236522738808L, (long)l) != false) break block23;
                                            }
                                            catch (class_151 class_1512) {
                                                throw ITheme.e("L", (Object)class_1512, (long)-314278978216299556L, (long)l);
                                            }
                                            object3 = new JsonArray();
                                            CallSite callSite5 = callSite4 = ITheme.e("$", (Object)ITheme.e("$", (Object)iTheme2, (long)-314764699025797599L, (long)l), (long)-313529178022916594L, (long)l);
                                            while (ITheme.e("$", (Object)callSite5, (long)-313319872916468678L, (long)l) != false) {
                                                object2 = (Setting)((Object)ITheme.e("$", (Object)callSite4, (long)-314064982801301516L, (long)l));
                                                try {
                                                    if (callSite != null) {
                                                        callSite5 = callSite4;
                                                        ITheme.e("$", (Object)object3, (Object)ITheme.e("$", (Object)object2, (long)-312172935270328002L, (long)l), (long)-312119158930908475L, (long)l);
                                                    }
                                                    break block23;
                                                }
                                                catch (class_151 class_1513) {
                                                    throw ITheme.e("L", (Object)class_1513, (long)-314278978216299556L, (long)l);
                                                }
                                            }
                                            long unused1 = 0x7BA235DE094D8331L ^ l;
                                            ITheme.e("$", (Object)jsonObject, (Object)ITheme.e("L", "GL@]]GSZ", (long)-311973945259732877L, (long)l), (Object)object3, (long)-313694768766879620L, (long)l);
                                        }
                                        iTheme = iTheme2;
                                    }
                                    object3 = ITheme.e("$", (Object)iTheme, (long)-313016574651948354L, (long)l);
                                    callSite3 = callSite4 = ITheme.e("$", (Object)iTheme, (long)-315093366832393113L, (long)l);
                                    try {
                                        if (callSite == null) break block24;
                                        if (callSite3 == null) break block25;
                                    }
                                    catch (class_151 class_1514) {
                                        throw ITheme.e("L", (Object)class_1514, (long)-314278978216299556L, (long)l);
                                    }
                                    callSite3 = callSite4;
                                }
                                callSite2 = ITheme.e("$", (Object)callSite3, (long)-311874533236179792L, (long)l);
                                break block30;
                            }
                            callSite2 = null;
                        }
                        object2 = callSite2;
                        try {
                            try {
                                try {
                                    try {
                                        object = object3;
                                        if (callSite == null) break block26;
                                        if (object == null) break block27;
                                    }
                                    catch (class_151 class_1515) {
                                        throw ITheme.e("L", (Object)class_1515, (long)-314278978216299556L, (long)l);
                                    }
                                    object = object3;
                                    if (callSite != null) {
                                    }
                                    break block26;
                                }
                                catch (class_151 class_1516) {
                                    throw ITheme.e("L", (Object)class_1516, (long)-314278978216299556L, (long)l);
                                }
                                if (ITheme.e("$", (Object)object, (boolean)(3 >> 2), (long)-313463718476345951L, (long)l) == false) break block27;
                            }
                            catch (class_151 class_1517) {
                                throw ITheme.e("L", (Object)class_1517, (long)-314278978216299556L, (long)l);
                            }
                            long unused2 = 0x17F032026A20D622L ^ l;
                            ITheme.e("$", (Object)jsonObject, (Object)ITheme.e("L", "ssy|{xev", (long)-313267456875619047L, (long)l), (Object)ITheme.e("$", (Object)object3, (long)-314506834844397113L, (long)l), (long)-313694768766879620L, (long)l);
                        }
                        catch (class_151 class_1518) {
                            throw ITheme.e("L", (Object)class_1518, (long)-314278978216299556L, (long)l);
                        }
                    }
                    object = object2;
                }
                try {
                    if (callSite == null) break block28;
                    if (object == null) break block29;
                }
                catch (class_151 class_1519) {
                    throw ITheme.e("L", (Object)class_1519, (long)-314278978216299556L, (long)l);
                }
                object = object2;
            }
            try {
                if (ITheme.e("$", (Object)object, (boolean)(5 >> 3), (long)-313463718476345951L, (long)l) != false) {
                    long unused3 = 0x419F78A0BCB83602L ^ l;
                    ITheme.e("$", (Object)jsonObject, (Object)ITheme.e("L", "\\\\PdUGUNQ[", (long)-311973945259732877L, (long)l), (Object)ITheme.e("$", (Object)object2, (long)-314506834844397113L, (long)l), (long)-313694768766879620L, (long)l);
                }
            }
            catch (class_151 class_15110) {
                throw ITheme.e("L", (Object)class_15110, (long)-314278978216299556L, (long)l);
            }
        }
        return jsonObject = null;
    }

    public ColorSetting getColorSetting();

    @Nullable
    default public PanelHandlerBase<?> getClickGuiHandler() {
        return null = null;
    }

    default public Color getPrimaryColor() {
        long l = a ^ 0xF30F7B3635BL;
        return this.getColorSetting().getValue();
    }

    default public void initialize() {
        block11: {
            JsonSerializable jsonSerializable = null;
            block10: {
                JsonSerializable jsonSerializable2 = null;
                ITheme iTheme = null;
                Setting[] settingArray = null;
                block9: {
                    JsonSerializable jsonSerializable3 = null;
                    block8: {
                        block7: {
                            JsonSerializable jsonSerializable4 = null;
                            block6: {
                                long l = a ^ 0x3FDF6EED4E94L;
                                settingArray = ThemeBase.invoke79();
                                iTheme = jsonSerializable2;
                                jsonSerializable2 = iTheme.getClickGuiHandler();
                                jsonSerializable4 = jsonSerializable2;
                                try {
                                    if (settingArray == null) break block6;
                                    if (jsonSerializable4 == null) break block7;
                                }
                                catch (class_151 class_1512) {
                                    throw ITheme.b(class_1512);
                                }
                                jsonSerializable4 = jsonSerializable2;
                            }
                            ((ElementHandlerBase)jsonSerializable4).initialize();
                        }
                        jsonSerializable2 = iTheme.getHudHandler();
                        jsonSerializable3 = jsonSerializable2;
                        try {
                            if (settingArray == null) break block8;
                            if (jsonSerializable3 == null) break block9;
                        }
                        catch (class_151 class_1513) {
                            throw ITheme.b(class_1513);
                        }
                        jsonSerializable3 = jsonSerializable2;
                    }
                    ((HudHandlerBase)jsonSerializable3).initialize();
                }
                jsonSerializable2 = iTheme.getWindowHandler();
                jsonSerializable = jsonSerializable2;
                try {
                    if (settingArray == null) break block10;
                    if (jsonSerializable == null) break block11;
                }
                catch (class_151 class_1514) {
                    throw ITheme.b(class_1514);
                }
                jsonSerializable = jsonSerializable2;
            }
            ((WindowHandlerBase)jsonSerializable).initialize();
        }
    }

    @Nullable
    default public HudHandlerBase getHudHandler() {
        return null = null;
    }

// [decompilation] body replaced: obfuscated control flow
    // [decompilation] static initialiser removed: illegal in interfaces
    private static class_151 b(class_151 class_1512) {
        return class_1512 = null;
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c = '\u0000';
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x40A6;
        if (e[n2] == null) {
            Object[] objectArray = null;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/ui/theme/ITheme", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes("ISO-8859-1");
            ITheme.e[n2] = ITheme.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ITheme.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2 = null;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/theme/ITheme" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    private static int a(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (r[n3] != null) {
            return n3 = null;
        }
        Object object = q[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 21;
            case 1 -> 61;
            case 2 -> 9;
            case 3 -> 52;
            case 4 -> 3;
            case 5 -> 15;
            case 6 -> 18;
            case 7 -> 42;
            case 8 -> 14;
            case 9 -> 22;
            case 10 -> 59;
            case 11 -> 36;
            case 12 -> 51;
            case 13 -> 63;
            case 14 -> 35;
            case 15 -> 43;
            case 16 -> 38;
            case 17 -> 17;
            case 18 -> 46;
            case 19 -> 41;
            case 20 -> 5;
            case 21 -> 19;
            case 22 -> 50;
            case 23 -> 60;
            case 24 -> 45;
            case 25 -> 8;
            case 26 -> 37;
            case 27 -> 47;
            case 28 -> 48;
            case 29 -> 24;
            case 30 -> 16;
            case 31 -> 2;
            case 32 -> 31;
            case 33 -> 33;
            case 34 -> 6;
            case 35 -> 13;
            case 36 -> 44;
            case 37 -> 30;
            case 38 -> 39;
            case 39 -> 12;
            case 40 -> 56;
            case 41 -> 20;
            case 42 -> 11;
            case 43 -> 25;
            case 44 -> 7;
            case 45 -> 55;
            case 46 -> 32;
            case 47 -> 27;
            case 48 -> 29;
            case 49 -> 54;
            case 50 -> 1;
            case 51 -> 58;
            case 52 -> 62;
            case 53 -> 57;
            case 54 -> 28;
            case 55 -> 40;
            case 56 -> 49;
            case 57 -> 26;
            case 58 -> 34;
            case 59 -> 53;
            case 60 -> 23;
            case 61 -> 10;
            case 62 -> 4;
            default -> 0;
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
        ITheme.r[n3] = new String(cArray);
        return n3 = null;
    }

    private static void a() {
        Object[] objectArray = q;
        q[0] = "a\u007f,\u0003)m}e._3ymfeN7qkc?\u00032u~ae_>vjh9\u0003\u0236";
        objectArray[1] = "V'+\u001bBV](:T?NN/3\u001d";
        objectArray[2] = "\u0017%\u0012\n\u001d4\u000b?\u0010V\u0007 \u001b<[G\u0003(\u001d9\u0001\n\u000e1\u0011y\u0000MA5\u00102\u0018AA\u0015\u00102\u0018A- \u000b2";
        objectArray[3] = "\u001a\u000eN\u007fCm37ReA1)#Bf\n .0D#W&56HcCm\u0012'UyM-&y";
        objectArray[4] = "qM\u0000K(4mW\u0002\u00172 }TI\u000653{\u0011\u0014\u0000.5wQ\u0000K\t$jK\u000e\u000b=";
        objectArray[5] = "\u0010)\\#\tg\u001c!]h@o\u0000)_#${\u001c(ta\u000be\u0016(E";
        objectArray[6] = "\u0010XX\u0010+x\u001cPY[bp\u0000X[\u0010\u0006d\u001cYtL>v\n";
        objectArray[7] = Void.TYPE;
        ITheme.r[7] = "java/lang/Void";
        objectArray[8] = "wW\u0003\u001dp'kM\u0001Aj3{NJPn;}K\u0010\u001dc\"q\u000b\u0011Z,:mAJ{w6PD\nWn7jg\u0005@g";
        objectArray[9] = "CAxN/P_[z\u00125DOX1\u00031LI]kN<UE\u001dj\tsUM]z\fsuM]z\f\u0015DBWs\u0005/gM@z";
        objectArray[10] = "\u0012\u0012%`3\u001b\u000e\b'<)\u000f\u001e\u000bl--\u0007\u0018\u000e6` \u001e\u0014N7:(\u0002\u000eN\u000b 1\u001b\t\"7'-\n\u0018\u0012";
        objectArray[11] = "<up{\u000em\"}j4il3fgnOj";
        objectArray[12] = "-#uyc\u001b&,d6\u0002\u0015-'`l";
        objectArray[13] = "\u0015=NMQW\t'L\u0011KC\u0019$\u0007\u0000OK\u001f!]MBR\u0013a\\\n\rV\u0012*D\u0006\rk.'L\u000eF";
        objectArray[14] = "|=m+!\b`'ow;\u001cp$$f<\u000fvack'\u0018a)kf6\u000e=\u0006Dd>\u0018w";
        objectArray[15] = "h??U%^d7>\u001elVx?<U\bBd>\u001d\u0019(Th$";
        objectArray[16] = "\u000fQS2\rB\u0011YI}o^\u0016D";
        objectArray[17] = Boolean.TYPE;
        ITheme.r[17] = "java/lang/Boolean";
        objectArray[18] = "'\nx1$E;\u0010zm>Q+\u00131|:Y-\u0016k17@!Vjvxu$\u001drz8D\u0000\u0019q{:U::~l3";
        objectArray[19] = "\u0014y;lkF\bc90qR\u0018`r!vA\u001e%:'xG\u000ey9lPu\u001ej(7kV8d2$pT\u000ey= uV";
        objectArray[20] = "0G;2;\u001e0G,n7\u0011*\f,p7\u0004-}~)g";
        objectArray[21] = "R4~Pz)N.|\f`=^-7\u001dd5X(mPi,Thj\u001b|(T(~PK3Q)k-m(I/w\u0019";
        objectArray[22] = "BFQ\u000f7k_S\t-vfGU";
        objectArray[23] = "}\u001d8i}Ja\u0007:5g^q\u0004q$cVw\u0001+inO{A*.!H{\u0001;(x\u0011E\u00061#`HZ\u000e1#cZ`->4j";
        objectArray[24] = ";f&qCi$o,ar>;}Hi\u0016,;\u0001xjM(18|pH3V";
        objectArray[25] = ";\u00135^)]z\u0005*\u001aQ\u03b1\u0002U.\u001a1\u00078\u00055\u0018+d";
        objectArray[26] = "Y \u001ehKG\u0019-L|,\u0002\u000e*\u0010eH\u0018\u0011=q7L@]+\u0013<P\u0016\u001eP";
        objectArray[27] = "W>\u001b\u0010P\u0010N @Bj\u001cQ5\u0012V\u000b\u0019X/\rAjK\\wAW\b@@!\u0002,\u0001M\\*\u0019C\rO\f(\u007f";
        objectArray[28] = "-Jc4fu&V5w\u001dx{V\u0013qFklK<e\u001d.z\u0011k1p('P%\n";
        objectArray[29] = "(%r0Io)<zj'7x5B0Gg*\" ;[1iY\u007ffK;o6.h@8\u0014";
        objectArray[30] = "LSCa0$\u0018_\u0003 \u0000q\u001cQ2al[\u0018K\u001bsmd)D\u0014qd\u001eON\u0015x8|\u0016_\u0010!\u0000";
        objectArray[31] = "Y,\"\u0013vCVz}C\u0011\u0005fzqA \u0012\u000b|,\u0000n)_/&K*DYrg\u0005\u0011";
        objectArray[32] = "O\f8*/LO\u0007>!WQN\u001e\u0000*+BB\u00044GnR\u0018S`*h\u000fY\u001d[}'QG\u0005e=*\u0003Sb";
        objectArray[33] = "g<x8R\u00014+*4j\\51h\u0005ZYfp(:\u0004P2(\u0014";
        objectArray[34] = "kBB\u00104tj[JJZ$+S\bB&\"->MV6xo\u0005\u001eAdtW";
        objectArray[35] = "T\u001f\u0010Xak_\u0003F\u001b\u001af\u0002\u0003`\u001dXr\b\u0019n\fxd\u0004\u0003)\u000fuhP\u001e\u0019\u0004|9\t\u007f";
        objectArray[36] = "16<~E3((g,\u007f2<'$#\u00167;45BB>6##-\u00130= X";
        objectArray[37] = "jIj{\tim\u0012f\"`e{oe3\u001cu\u0000I=+\u0004boE?{\u0006\u0004";
        objectArray[38] = "\ny9cN\u0005\u001c\u007fle(X\u0003!\u007fkA]\u00042n\n\u0015T\t%xeDZ\u0002&\u0003";
        objectArray[39] = "n'\bqnhe.Y(\u000f1k$iwcc6s\u0004q>\"xHR.6f|*Y2`%\u0007u\u0004\"j#h$\n)iX";
        objectArray[40] = "E\u000ff-z\u0001\\\u0011=\u007f@\u001aN\u0018\u007fu,:C\u0005cx$\u0000\\\u0012\u0002z}\u0001J\u0019mv\u007fQH\u007fi, \u0005H\u0010e.p\u0007.";
        objectArray[41] = "U%\u0013E'\u0018R~\u001f\u001cN\u0014C#\u0003\u001c2\u0012ENF\b\"H\u0007u\u0015\u001fpD?";
        objectArray[42] = "\"<\u0003\u0006T8q+Q\nlct:)V\u001c\u007f\u001d*R[\ber&P\u000b\n\u0003";
        objectArray[43] = "\u0003bg5/aR,&1\u0010b_.\u0016itjH\t0rllT=]cw=Cce|~7SR";
        objectArray[44] = "{\u001d\u0000\rY`*SA\tf`'VWL\u0007e.LH[f7*\u0014\u0004M\u0004<6BG6\r1*I\\Y\u00013zK:";
        objectArray[45] = "`nQ\u001bYFinU+\u0210-;cU\u001a\u000e@=>\u0014T5\u0014n4_\u0010X\u00123u\u0011+";
        objectArray[46] = "=\u001dtk&\u0015lS5o\u0019\u0016aQ\u00054x\u0012ob31Y\u0010jA*=cy2N)4!\u001bk_,m\u0019";
        objectArray[47] = "fA@O[^r\u000bBKg\u0001b\u0006\u007f\u001b\u0002\u0003\u000fCUIVUbE\b\b\u0018n";
        objectArray[48] = "8_F.|n3V\u0017w\u001d7=\\\u007fkz&<J[`\u001dg=\u000b\u0016*pa`JX\u0011$2j\u0001\u001c|\"o+O',p24KH}~970";
        objectArray[49] = "\u0005,\u0011\u0016i[\u000e0GU\u0012XE\u000eSOt~T.ECn9UqHLtVYs\u0018N\u0012";
        objectArray[50] = "Oxo66ZDq>oW\u0005Kk\u000e0;Q\u0017,c6f\u0010Y\u00175inT]u>u8\u0017&";
        objectArray[51] = "LF\u001d,rU\u001d\b\\(MV\u0010\ngj!y\u0014\u0010Ks C}KY&0\tG\u001fUfq9";
        objectArray[52] = "H/yo9ZC3/,BW\u001e3\t*\u0000C\u0014)\t+8Q\u0002O|-r\u0003\u001d~}4zYs";
        objectArray[53] = "!WM^gxp\u0019\fZX{}\u001b(\u0004>xw\u00187\f>xt\n\re7-*\u000e\u0011Y!+\u007f\bw";
        objectArray[54] = ".BcZ`1zN#\u001bPju].F9orN?'mf\u007fY)H<htZR";
        objectArray[55] = "Ly{\u0018A)Lr}\u001394MkC\u0018E'Aqw\u000e91K}(\u001cT6\u0010qqu";
        objectArray[56] = "\u000baB\u0000\u001a\\\u0000h\u0013Y{\f\u000bu#\u0006\u0017WS5N\u0000J\u0016\u001d\u000eH\u0002\u001b\b\u0004aD\u0000K\nb";
        objectArray[57] = "kPy[S9:\u001e8_l.7\u001a\"\t\b4(\rC[\fld\u001b!P\u0010:'`";
        objectArray[58] = "\u0006|+I|AFqy]\u001b\u0013Qw)Wz\u0016Xm6@\u001bD\\5zVyO@c9-pB\\h\"B|@\fjD";
        objectArray[59] = "\u0010\u001cx\u001a$E\t\u0002#H\u001e^\u0016\u0016}OzD\t\u0001\u001c\u001d~\u001cE\u0017~\u0016bJ\u0006l";
        objectArray[60] = "<u\u0000fL?m;Abs9\r(U%\u000f77%\u00079\u0016S`*B!\u0017imx^8s";
        Object[] objectArray2 = objectArray;
        objectArray[61] = "\u0005[\u0014v\u0011m\u000eGB5jnEyV/\fIC_IH\u00012^_K'\r0\u000e]-";
    }

    private static Class b(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = ITheme.a(l, l2);
            object = q[n];
            try {
                if (!(object instanceof String)) break block2;
                ITheme.q[n] = clazz = Class.forName(r[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field a(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null = null;
    }

    private static Field b(Class clazz, String string, Class clazz2) {
        Field field = ITheme.a(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ITheme.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null = null;
    }

    private static Field c(long l, long l2) {
        int n = ITheme.a(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            String string = r[n];
            int n2 = string.indexOf(8);
            Class clazz = ITheme.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ITheme.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = ITheme.a(clazz3, string2, clazz2)) != null) {
                    ITheme.q[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ITheme.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ITheme.q[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ITheme.b(869391881858566L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method a(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2 = null;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method = null;
        }
        return null = null;
    }

    private static Method b(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ITheme.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ITheme.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null = null;
    }

    private static Method d(long l, long l2) {
        int n = ITheme.a(l, l2);
        Object object = q[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = r[n];
                int n3 = string2.indexOf(8);
                clazz3 = ITheme.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ITheme.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ITheme.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        ITheme.q[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ITheme.b(869391881858566L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ITheme.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ITheme.q[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ITheme.b(869391881858566L, 0L);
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
            if (c == 'b' || c == '\u00f0' || c == 'T' || c == 't') {
                field = ITheme.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'b' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f0' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ITheme.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '$' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'L' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ITheme.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/ui/theme/ITheme" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ITheme.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ITheme.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

