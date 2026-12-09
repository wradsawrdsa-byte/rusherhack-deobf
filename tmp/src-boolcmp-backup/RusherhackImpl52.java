/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.exceptions.AuthenticationException
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.exceptions.AuthenticationException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.Rusherhack;
import org.rusherhack.client.impl.JsonSerializableImpl;
import org.rusherhack.client.impl.Rusherhack$9;
import org.rusherhack.client.impl.Rusherhack$20;
import org.rusherhack.client.impl.Rusherhack$42;
import org.rusherhack.client.impl.Rusherhack$75;
import org.rusherhack.client.impl.Rusherhack$76;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$152;
import org.rusherhack.client.impl.Rusherhack$159;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl52 {
    private static final URI field117;
    private JsonSerializableImpl y;
    private static final URI string56;
    private static final URI string161;
    private String invoke55;
    private String field611;
    private static final URI field325;
    public static final String method22;
    private String l;
    private static final URI field501;
    private GameProfile string143;
    private static final URI field587;
    private static final URI decrypt10;
    private static final URI field182;
    private static boolean field22;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final long[] f;
    private static final Long[] g;
    private static final Map h;
    private static final Object[] i;
    private static final String[] j;

    private void field373() {
        long l = a ^ 0x81520E61656L;
        RusherhackImpl52 c_E50EBB = c_0D25D9;
        long unused0 = 0x6D338662D88E54E3L ^ l;
        long unused1 = 0x5A87A7634B974B54L ^ l;
        Rusherhack$9 c_0D25D9 = (Rusherhack$9)((Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00eb", (long)5096723594093941357L, (long)l), (long)5091137589819232986L, (long)l), (Object)RusherhackImpl52.c("p", "F s=h'n/f!n:i", (long)5094115399153950749L, (long)l), (Object)("Bearer " + (String)((Object)RusherhackImpl52.c("W", (Object)c_E50EBB, (long)5090056742034055215L, (long)l))), (long)5094323374748527556L, (long)l), (long)5097725195262590587L, (long)l), (Object)RusherhackImpl52.c("p", Rusherhack$9.class, (long)5090399765999731490L, (long)l), (long)5095977079071351828L, (long)l), (long)5096948940630806912L, (long)l));
        RusherhackImpl52 c_E50EBB2 = c_E50EBB;
        RusherhackImpl52 c_E50EBB3 = c_E50EBB;
        Object object = c_0D25D9;
        c_E50EBB2.begin((GameProfile)new GameProfile((UUID)((Object)RusherhackImpl52.c("W", (Object)object, (long)5089990786866722382L, (long)l)), (String)((Object)RusherhackImpl52.c("W", (Object)object, (long)5097107554622536220L, (long)l))));
        RusherhackImpl52.c("\u00d1", (Object)c_E50EBB2, (Object)RusherhackImpl52.c("W", (Object)c_0D25D9, (long)5097107554622536220L, (long)l), (long)5089672411788236966L, (long)l);
    }

    public void string158(Rusherhack$75 object) {
        block5: {
            CallSite callSite;
            long l;
            block4: {
                l = a ^ 0x1332EB8D5210L;
                CallSite callSite2 = RusherhackImpl52.c("p", (long)208011232318022190L, (long)l);
                RusherhackImpl52 c_E50EBB = object2;
                Object object2 = object;
                object = c_E50EBB;
                try {
                    try {
                        Object object3 = object;
                        RusherhackImpl52.c("b", (Object)object3, (String)((Object)RusherhackImpl52.c("W", (Object)object2, (long)208132686872225640L, (long)l)), (long)208740653414147177L, (long)l);
                        RusherhackImpl52.c("\u00d1", (Object)object3, (long)215906747738331691L, (long)l);
                        callSite = RusherhackImpl52.c("W", (Object)object3, (long)215545818669711900L, (long)l);
                        if (callSite2 != false) break block4;
                        if (callSite == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RusherhackImpl52.c("p", (Object)class_1512, (long)207955016629019236L, (long)l);
                    }
                    Object object4 = object;
                    CallSite callSite3 = RusherhackImpl52.c("\u00d1", (Object)object, (long)207626193157720475L, (long)l);
                    RusherhackImpl52.c("b", (Object)RusherhackImpl52.c("W", (Object)object4, (long)215545818669711900L, (long)l), (String)((Object)callSite3), (long)215206865795356402L, (long)l);
                    RusherhackImpl52.c("b", (Object)RusherhackImpl52.c("W", (Object)object4, (long)215545818669711900L, (long)l), (String)((Object)callSite3), (long)208617227407198385L, (long)l);
                    callSite = RusherhackImpl52.c("W", (Object)object, (long)215545818669711900L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RusherhackImpl52.c("p", (Object)class_1513, (long)207955016629019236L, (long)l);
                }
            }
            long unused0 = 0x3F6654583A175158L ^ l;
            RusherhackImpl52.c("b", (Object)callSite, (String)("refresh_token:" + (String)((Object)RusherhackImpl52.c("W", (Object)object2, (long)213067364659309792L, (long)l))), (long)213781738220128982L, (long)l);
        }
    }

    public RusherhackImpl52() {
        long l = a ^ 0x6B077A95A7C7L;
        RusherhackImpl52 c_E50EBB = this;
        RusherhackImpl52.c("b", (Object)c_E50EBB, (String)"", (long)-634197546122210882L, (long)l);
        c_E50EBB.moveCursor(null);
    }

// [decompilation] body replaced: obfuscated control flow
    public void invoke102() {

    }
    private Rusherhack$75 field431(String object) {
        long l = a ^ 0xEC398A02D52L;
        RusherhackImpl52 c_E50EBB = c_017A22;
        try {
            long unused0 = 0x7F44BDBAC14CEE4AL ^ l;
            long unused1 = 0x4D57ECB4E02B9F86L ^ l;
            long unused2 = 0x103BA6B6CF9EB4A5L ^ l;
            long unused3 = 0x47A8FA9745DCDB5FL ^ l;
            long unused4 = 0x4B6D9438A57AAD26L ^ l;
            object = RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00eb", (long)9060512484060310248L, (long)l), (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (long)9059655249475866366L, (long)l), (Object)RusherhackImpl52.c("p", "d9n0i!X<c", (long)9058401456157956889L, (long)l), (Object)"29868cb5-1806-403e-b176-d3dcd76f3abb", (long)9058064769986919074L, (long)l), (Object)RusherhackImpl52.c("p", "<enc:365a9434>", (long)9054165439249619544L, (long)l), (Object)object, (long)9058064769986919074L, (long)l), (Object)RusherhackImpl52.c("p", "2u4i!X!~%b", (long)9058401456157956889L, (long)l), (Object)RusherhackImpl52.c("p", "<enc:66a5a12c>", (long)9054165439249619544L, (long)l), (long)9058064769986919074L, (long)l), (long)9057873850360300561L, (long)l), (long)9059770036065486207L, (long)l);
            Rusherhack c_017A22 = (Rusherhack)((Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)object, (Object)RusherhackImpl52.c("p", Rusherhack.class, (long)9052443381931931686L, (long)l), (long)9060269321910132496L, (long)l), (long)9058998176259533444L, (long)l));
            try {
                if (RusherhackImpl52.c("\u00d1", (Object)c_017A22, (long)9053069000748355264L, (long)l) != false) {
                    long unused5 = 0x52DE140944D26B92L ^ l;
                    Object[] objectArray = new Object[2];
                    objectArray[3 & 4] = RusherhackImpl52.c("W", (Object)c_017A22, (long)9052950024937090829L, (long)l);
                    objectArray[4 ^ 5] = RusherhackImpl52.c("W", (Object)c_017A22, (long)9059409036686686926L, (long)l);
                    throw new Exception((String)((Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("p", "<enc:58507830>", (long)9058401456157956889L, (long)l), (Object)objectArray, (long)9060767709182432014L, (long)l)));
                }
            }
            catch (Throwable throwable) {
                throw (Throwable)RusherhackImpl52.c("p", (Object)throwable, (long)9052464006010477862L, (long)l);
            }
            long unused6 = 0x3CD0ED45EF433CE7L ^ l;
            return RusherhackImpl52.c("\u00d1", (Object)c_E50EBB, (Object)("d=" + (String)((Object)RusherhackImpl52.c("W", (Object)c_017A22, (long)9052715878323025112L, (long)l))), (Object)RusherhackImpl52.c("W", (Object)c_017A22, (long)9058546451080845896L, (long)l), (long)9059311109531388247L, (long)l);
        }
        catch (Throwable throwable) {
            long unused7 = 0x18AE724BC328CB8L ^ l;
            throw new AuthenticationException((String)((Object)RusherhackImpl52.c("p", "<enc:793942d9>", (long)9054165439249619544L, (long)l)), throwable);
        }
    }

    public String field439() {
        long l = a ^ 0x14CE06350619L;
        return RusherhackImpl52.c("W", (Object)this, (long)6266501787543983050L, (long)l);
    }

    public void string73(String object) {
        long l = a ^ 0x6C6B770E6872L;
        RusherhackImpl52 c_E50EBB = object2;
        Object object2 = object;
        object = c_E50EBB;
        RusherhackImpl52.c("b", (Object)object, (String)object2, (long)4073187593231560447L, (long)l);
    }

    public void field33(JsonSerializableImpl object) {
        block5: {
            Object object2;
            Object object3;
            long l;
            block4: {
                l = a ^ 0x78E64B42BC3L;
                CallSite callSite = RusherhackImpl52.c("p", (long)8878517791277992267L, (long)l);
                RusherhackImpl52 c_E50EBB = object4;
                Object object4 = object;
                object = c_E50EBB;
                try {
                    try {
                        object3 = object;
                        object2 = object4;
                        if (callSite == false) break block4;
                        Object object5 = object;
                        object5.moveCursor((JsonSerializableImpl)object4);
                        RusherhackImpl52.c("\u00d1", (Object)object5, (Object)RusherhackImpl52.c("W", (Object)object4, (long)8878350784989458786L, (long)l), (long)8878610875346085171L, (long)l);
                        RusherhackImpl52.c("\u00d1", (Object)object3, (Object)RusherhackImpl52.c("W", (Object)object2, (long)8873381986155819781L, (long)l), (long)8875099842576730741L, (long)l);
                        if (RusherhackImpl52.c("\u00d1", (Object)object2, (long)8875360262799042609L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RusherhackImpl52.c("p", (Object)class_1512, (long)8877115212920495031L, (long)l);
                    }
                    object3 = object;
                    object2 = object4;
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RusherhackImpl52.c("p", (Object)class_1513, (long)8877115212920495031L, (long)l);
                }
            }
            RusherhackImpl52.c("b", (Object)object3, (String)((Object)object2.w()), (long)8878437888624663994L, (long)l);
        }
    }

    public String string40() {
        long l = a ^ 0x6CB20E12EFC7L;
        return RusherhackImpl52.c("W", (Object)this, (long)-4669415857830405698L, (long)l);
    }

    public String method16() {
        long l = a ^ 0x126C50B70013L;
        return RusherhackImpl52.c("W", (Object)this, (long)5829804775098615454L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public Rusherhack$76 string25() {
        Object object;
        block4: {
            long l;
            block5: {
                l = a ^ 0x161C344E8B80L;
                CallSite callSite = RusherhackImpl52.c("p", (long)-2632981295023068920L, (long)l);
                RusherhackImpl52 c_E50EBB = this;
                long unused0 = 0x7F6D8C38BF6B42F3L ^ l;
                long unused1 = 0x25B91DD75C806C2DL ^ l;
                long unused2 = 0x31000DBD23BA356BL ^ l;
                long unused3 = 0x26ED655D1D11E4B5L ^ l;
                object = this = RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00eb", (long)-2634693006678189986L, (long)l), (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (long)-2636782073474602964L, (long)l), (Object)RusherhackImpl52.c("p", "d9n0i!X<c", (long)-2636874082288419381L, (long)l), (Object)"29868cb5-1806-403e-b176-d3dcd76f3abb", (long)-2637230088442979216L, (long)l), (Object)RusherhackImpl52.c("p", "F;Z(P", (long)-2633264784422126454L, (long)l), (Object)RusherhackImpl52.c("p", "<enc:2f65c341>", (long)-2636874082288419381L, (long)l), (long)-2637230088442979216L, (long)l), (long)-2637402281994607933L, (long)l), (long)-2636615657213926483L, (long)l), (Object)RusherhackImpl52.c("p", Rusherhack$76.class, (long)-2633860772999078156L, (long)l), (long)-2635008004470326846L, (long)l);
                try {
                    try {
                        if (callSite == false) break block4;
                        if (RusherhackImpl52.c("\u00d1", (Object)object, (long)-2635029844950977850L, (long)l) == (int)e) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RusherhackImpl52.c("p", (Object)class_1512, (long)-2633822025630794764L, (long)l);
                    }
                    long unused4 = 0x743CBCDFB566117BL ^ l;
                    throw new Exception("Unexpected response from " + (String)((Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00eb", (long)-2634693006678189986L, (long)l), (long)-2635462769344082173L, (long)l)));
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RusherhackImpl52.c("p", (Object)class_1513, (long)-2633822025630794764L, (long)l);
                }
            }
            object = RusherhackImpl52.c("\u00d1", (Object)this, (long)-2636261614039151530L, (long)l);
        }
        return (Rusherhack$76)object;
    }

// [decompilation] body replaced: obfuscated control flow
    public Rusherhack$75 field370(String var1_1) {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    private Rusherhack$75 field591(String var1_1, String var2_2) {
        block47: {
            block46: {
                block35: {
                    block36: {
                        block44: {
                            block45: {
                                block43: {
                                    block41: {
                                        block42: {
                                            block39: {
                                                block40: {
                                                    block37: {
                                                        block38: {
                                                            var3_3 = RusherhackImpl52.a ^ 39119275418593L;
                                                            var6_4 = this;
                                                            var1_1 = (Rusherhack$159)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00eb", (long)-5545871661210469390L, (long)var3_3), (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("\u00eb", (long)-5542950833772116390L, (long)var3_3), (Object)new Rusherhack$152((String)var1_1), (long)-5546134079722551231L, (long)var3_3), (long)-5543983103901784829L, (long)var3_3), (Object)RusherhackImpl52.c("p", "<enc:79b01476>", (long)-5546528779640318550L, (long)var3_3), (Object)RusherhackImpl52.c("p", "<enc:99a8a49>", (long)-5542253109210491669L, (long)var3_3), (long)-5546878247578427789L, (long)var3_3), (long)-5545644663990744116L, (long)var3_3), (Object)RusherhackImpl52.c("p", Rusherhack$159.class, (long)-5542928262348360043L, (long)var3_3), (long)-5544028283387948637L, (long)var3_3), (long)-5545290620597197769L, (long)var3_3);
                                                            var5_5 = RusherhackImpl52.c("p", (long)-5542540266479845015L, (long)var3_3);
                                                            v0 = this = (Rusherhack$159)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00eb", (long)-5545388583830304496L, (long)var3_3), (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("\u00eb", (long)-5542950833772116390L, (long)var3_3), (Object)new Rusherhack$20((String)RusherhackImpl52.c("W", (Object)var1_1, (long)-5545921438725167130L, (long)var3_3)), (long)-5546134079722551231L, (long)var3_3), (long)-5543983103901784829L, (long)var3_3), (Object)RusherhackImpl52.c("p", "<enc:234523e>", (long)-5546528779640318550L, (long)var3_3), (Object)RusherhackImpl52.c("p", "<enc:7d9a5edf>", (long)-5542253109210491669L, (long)var3_3), (long)-5546878247578427789L, (long)var3_3), (long)-5545644663990744116L, (long)var3_3), (Object)RusherhackImpl52.c("p", Rusherhack$159.class, (long)-5542928262348360043L, (long)var3_3), (long)-5544028283387948637L, (long)var3_3), (long)-5545290620597197769L, (long)var3_3);
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (var5_5 == false) break block35;
                                                                            if (RusherhackImpl52.c("W", (Object)v0, (long)-5546631812685537574L, (long)var3_3) == RusherhackImpl52.b("k", (int)32603, (long)(7064231300092064201L ^ var3_3))) break block36;
                                                                        }
                                                                        catch (class_151 v1) {
                                                                            throw (Throwable)RusherhackImpl52.c("p", (Object)v1, (long)-5542808150716951659L, (long)var3_3);
                                                                        }
                                                                        tmp0 = RusherhackImpl52.c("W", (Object)this, (long)-5546631812685537574L, (long)var3_3) - RusherhackImpl52.b("k", (int)30525, (long)(1852736511315900843L ^ var3_3));
                                                                        v2 = tmp0 == 0 ? 0 : (tmp0 < 0 ? -1 : 1);
                                                                        if (var5_5 == false) break block37;
                                                                    }
                                                                    catch (class_151 v3) {
                                                                        throw (Throwable)RusherhackImpl52.c("p", (Object)v3, (long)-5542808150716951659L, (long)var3_3);
                                                                    }
                                                                    if (v2 != false) break block38;
                                                                }
                                                                catch (class_151 v4) {
                                                                    throw (Throwable)RusherhackImpl52.c("p", (Object)v4, (long)-5542808150716951659L, (long)var3_3);
                                                                }
                                                                throw new AuthenticationException((String)RusherhackImpl52.c("p", "<enc:4f0e6be>", (long)-5546528779640318550L, (long)var3_3));
                                                            }
                                                            catch (class_151 v5) {
                                                                throw (Throwable)RusherhackImpl52.c("p", (Object)v5, (long)-5542808150716951659L, (long)var3_3);
                                                            }
                                                        }
                                                        tmp1 = RusherhackImpl52.c("W", (Object)this, (long)-5546631812685537574L, (long)var3_3) - RusherhackImpl52.b("k", (int)1770, (long)(2285454787802400895L ^ var3_3));
                                                        v2 = tmp1 == 0 ? 0 : (tmp1 < 0 ? -1 : 1);
                                                    }
                                                    try {
                                                        try {
                                                            if (var5_5 == false) break block39;
                                                            if (v2 != false) break block40;
                                                        }
                                                        catch (class_151 v6) {
                                                            throw (Throwable)RusherhackImpl52.c("p", (Object)v6, (long)-5542808150716951659L, (long)var3_3);
                                                        }
                                                        throw new AuthenticationException((String)RusherhackImpl52.c("p", "<enc:59e5ecab>", (long)-5542253109210491669L, (long)var3_3));
                                                    }
                                                    catch (class_151 v7) {
                                                        throw (Throwable)RusherhackImpl52.c("p", (Object)v7, (long)-5542808150716951659L, (long)var3_3);
                                                    }
                                                }
                                                tmp2 = RusherhackImpl52.c("W", (Object)this, (long)-5546631812685537574L, (long)var3_3) - RusherhackImpl52.b("k", (int)2574, (long)(5991888683351377050L ^ var3_3));
                                                v2 = tmp2 == 0 ? 0 : (tmp2 < 0 ? -1 : 1);
                                            }
                                            try {
                                                try {
                                                    if (var5_5 == false) break block41;
                                                    if (v2 != false) break block42;
                                                }
                                                catch (class_151 v8) {
                                                    throw (Throwable)RusherhackImpl52.c("p", (Object)v8, (long)-5542808150716951659L, (long)var3_3);
                                                }
                                                throw new AuthenticationException((String)RusherhackImpl52.c("p", "<enc:79e0f00b>", (long)-5546528779640318550L, (long)var3_3));
                                            }
                                            catch (class_151 v9) {
                                                throw (Throwable)RusherhackImpl52.c("p", (Object)v9, (long)-5542808150716951659L, (long)var3_3);
                                            }
                                        }
                                        tmp3 = RusherhackImpl52.c("W", (Object)this, (long)-5546631812685537574L, (long)var3_3) - RusherhackImpl52.b("k", (int)31688, (long)(4280540934944159071L ^ var3_3));
                                        v2 = tmp3 == 0 ? 0 : (tmp3 < 0 ? -1 : 1);
                                    }
                                    try {
                                        try {
                                            if (var5_5 == false) break block43;
                                            if (v2 != false) {
                                            }
;
                                        }
                                        catch (class_151 v10) {
                                            throw (Throwable)RusherhackImpl52.c("p", (Object)v10, (long)-5542808150716951659L, (long)var3_3);
                                        }
                                        tmp4 = RusherhackImpl52.c("W", (Object)this, (long)-5546631812685537574L, (long)var3_3) - RusherhackImpl52.b("k", (int)30880, (long)(6625346561800107568L ^ var3_3));
                                        v2 = tmp4 == 0 ? 0 : (tmp4 < 0 ? -1 : 1);
                                    }
                                    catch (class_151 v11) {
                                        throw (Throwable)RusherhackImpl52.c("p", (Object)v11, (long)-5542808150716951659L, (long)var3_3);
                                    }
                                }
                                try {
                                    try {
                                        if (var5_5 == false) break block44;
                                        if (v2 != false) break block45;
                                    }
                                    catch (class_151 v12) {
                                        throw (Throwable)RusherhackImpl52.c("p", (Object)v12, (long)-5542808150716951659L, (long)var3_3);
                                    }
lbl102:
                                    // 2 sources

                                    throw new AuthenticationException((String)RusherhackImpl52.c("p", "<enc:5623354e>", (long)-5542253109210491669L, (long)var3_3));
                                }
                                catch (class_151 v13) {
                                    throw (Throwable)RusherhackImpl52.c("p", (Object)v13, (long)-5542808150716951659L, (long)var3_3);
                                }
                            }
                            tmp5 = RusherhackImpl52.c("W", (Object)this, (long)-5546631812685537574L, (long)var3_3) - RusherhackImpl52.b("k", (int)19524, (long)(2556293598147363541L ^ var3_3));
                            v2 = tmp5 == 0 ? 0 : (tmp5 < 0 ? -1 : 1);
                        }
                        try {
                            if (v2 == false) {
                                throw new AuthenticationException((String)RusherhackImpl52.c("p", "S=buf6d:r;sun&'4'6o<k1'}r;c0uu6m.uf;cud4i;h!'%u:d0b1' i9b&tus=buf6d:r;sun&'4c1b1'!hufuA4j<k,'7~uf;'4c k!)", (long)-5546528779640318550L, (long)var3_3));
                            }
                        }
                        catch (class_151 v14) {
                            throw (Throwable)RusherhackImpl52.c("p", (Object)v14, (long)-5542808150716951659L, (long)var3_3);
                        }
                        throw new AuthenticationException("XSTS Error: " + (long)RusherhackImpl52.c("W", (Object)this, (long)-5546631812685537574L, (long)var3_3));
                    }
                    v0 = RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00eb", (long)-5545222228031141284L, (long)var3_3), (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("\u00eb", (long)-5542950833772116390L, (long)var3_3), (Object)new Rusherhack$42((String)RusherhackImpl52.c("W", (Object)RusherhackImpl52.c("W", (Object)RusherhackImpl52.c("W", (Object)var1_1, (long)-5542053322096472429L, (long)var3_3), (long)-5543509852304552614L, (long)var3_3)[3 ^ 3], (long)-5541975664414620941L, (long)var3_3), (String)RusherhackImpl52.c("W", (Object)this, (long)-5545921438725167130L, (long)var3_3)), (long)-5546134079722551231L, (long)var3_3), (long)-5543983103901784829L, (long)var3_3), (Object)RusherhackImpl52.c("p", "<enc:5565fc22>", (long)-5542253109210491669L, (long)var3_3), (Object)RusherhackImpl52.c("p", "4w%k<d4s<h;(?t:i", (long)-5546528779640318550L, (long)var3_3), (long)-5546878247578427789L, (long)var3_3), (long)-5545644663990744116L, (long)var3_3), (Object)RusherhackImpl52.c("p", Rusherhack$75.class, (long)-5542928262348360043L, (long)var3_3), (long)-5544028283387948637L, (long)var3_3), (long)-5545290620597197769L, (long)var3_3);
                }
                var1_1 = (Rusherhack$75)v0;
                v15 = this = RusherhackImpl52.c("\u00d1", (Object)((JsonObject)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("\u00d1", (Object)RusherhackImpl52.c("p", (Object)RusherhackImpl52.c("\u00eb", (long)-5543920238212180581L, (long)var3_3), (long)-5543806720423909523L, (long)var3_3), (Object)RusherhackImpl52.c("p", "t-A0Z*\\\"T,\\7[", (long)-5542253109210491669L, (long)var3_3), (Object)("Bearer " + (String)RusherhackImpl52.c("W", (Object)var1_1, (long)-5543263507113044327L, (long)var3_3)), (long)-5546878247578427789L, (long)var3_3), (long)-5545644663990744116L, (long)var3_3), (Object)RusherhackImpl52.c("p", JsonObject.class, (long)-5542928262348360043L, (long)var3_3), (long)-5544028283387948637L, (long)var3_3), (long)-5545290620597197769L, (long)var3_3)), (Object)RusherhackImpl52.c("p", "n!b8t", (long)-5546528779640318550L, (long)var3_3), (long)-5543712662120637296L, (long)var3_3);
                try {
                    if (var5_5 == false) break block46;
                    if (v15 != null) {
                    }
;
                }
                catch (class_151 v16) {
                    throw (Throwable)RusherhackImpl52.c("p", (Object)v16, (long)-5542808150716951659L, (long)var3_3);
                }
                v15 = this;
            }
            try {
                if (RusherhackImpl52.c("\u00d1", (Object)v15, (long)-5546222280374754717L, (long)var3_3) == false) break block47;
lbl157:
                // 2 sources

                throw new AuthenticationException((String)RusherhackImpl52.c("p", "<enc:2313c291>", (long)-5542253109210491669L, (long)var3_3));
            }
            catch (class_151 v17) {
                throw (Throwable)RusherhackImpl52.c("p", (Object)v17, (long)-5542808150716951659L, (long)var3_3);
            }
        }
        v18 = var1_1;
        v18.registerSettings((String)var2_2);
        return v18;
    }

    public void field201(String object) {
        long l = a ^ 0x627B598C2415L;
        RusherhackImpl52 c_E50EBB = object2;
        Object object2 = object;
        object = c_E50EBB;
        RusherhackImpl52.c("b", (Object)object, (String)object2, (long)8429437341983175110L, (long)l);
    }

    public GameProfile field206() {
        long l = a ^ 0x63AD18A68FCAL;
        return RusherhackImpl52.c("W", (Object)this, (long)-2365493924724668983L, (long)l);
    }

    public static void string17(boolean bl) {
        field22 = bl;
    }

    public static boolean string94() {
        return field22;
    }

    public static boolean string157() {
        boolean bl = RusherhackImpl52.string94();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl52.a(class_1512);
        }
        return false;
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x43BF;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])d.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl52", exception);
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
            RusherhackImpl52.c[n2] = RusherhackImpl52.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl52.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl52" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static long b(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3D8B;
        if (g[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = f[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])h.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl52", exception);
            }
            long l4 = ((long)byArray[0] & 0xFFL) << 56 | ((long)byArray[1] & 0xFFL) << 48 | ((long)byArray[2] & 0xFFL) << 40 | ((long)byArray[3] & 0xFFL) << 32 | ((long)byArray[4] & 0xFFL) << 24 | ((long)byArray[5] & 0xFFL) << 16 | ((long)byArray[6] & 0xFFL) << 8 | (long)byArray[7] & 0xFFL;
            RusherhackImpl52.g[n2] = l4;
        }
        return g[n2];
    }

    private static long b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l2 = RusherhackImpl52.b(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Long.TYPE, l2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return l2;
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl52" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (j[n3] != null) {
            return n3;
        }
        Object object = i[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 63;
            case 1 -> 58;
            case 2 -> 32;
            case 3 -> 47;
            case 4 -> 31;
            case 5 -> 60;
            case 6 -> 35;
            case 7 -> 6;
            case 8 -> 20;
            case 9 -> 8;
            case 10 -> 26;
            case 11 -> 0;
            case 12 -> 39;
            case 13 -> 3;
            case 14 -> 49;
            case 15 -> 48;
            case 16 -> 11;
            case 17 -> 59;
            case 18 -> 22;
            case 19 -> 52;
            case 20 -> 2;
            case 21 -> 54;
            case 22 -> 41;
            case 23 -> 44;
            case 24 -> 55;
            case 25 -> 13;
            case 26 -> 17;
            case 27 -> 33;
            case 28 -> 24;
            case 29 -> 7;
            case 30 -> 37;
            case 31 -> 15;
            case 32 -> 50;
            case 33 -> 12;
            case 34 -> 45;
            case 35 -> 16;
            case 36 -> 43;
            case 37 -> 14;
            case 38 -> 27;
            case 39 -> 30;
            case 40 -> 10;
            case 41 -> 53;
            case 42 -> 18;
            case 43 -> 56;
            case 44 -> 21;
            case 45 -> 34;
            case 46 -> 1;
            case 47 -> 42;
            case 48 -> 5;
            case 49 -> 29;
            case 50 -> 9;
            case 51 -> 4;
            case 52 -> 62;
            case 53 -> 38;
            case 54 -> 61;
            case 55 -> 28;
            case 56 -> 23;
            case 57 -> 25;
            case 58 -> 51;
            case 59 -> 46;
            case 60 -> 57;
            case 61 -> 40;
            case 62 -> 19;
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
        RusherhackImpl52.j[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = i;
        i[0] = "\u0010\u0019\u0000\u000e\n\u001a\f\u0003\u0002R\u0010\u000e\u001c\u0000IC\u0017\u001d\u001aE\u000bO\u001f\b\u0016\u0005\u0000\u000e1#\u0010\f";
        objectArray[1] = "\"\u001d;D\nW)\u0012*\u000bwO:\u0015#B";
        objectArray[2] = "|\u001a\u0018\u0013\u0017\u001c\t:\u0013\u001c\u0006Sh4\u0018\u0017\u0002\t\u001c";
        objectArray[3] = Void.TYPE;
        RusherhackImpl52.j[3] = "java/lang/Void";
        objectArray[4] = "\u001f;\u0013O\\i\u0003!\u0011\u0013F}\u0013\"Z\u0002Bu\u0015'\u0000OGq\u0000%Z\n";
        objectArray[5] = "9\u001b*\u0017\u0019\b%\u0001(K\u0003\u001c5\u0002cZ\u0007\u00143\u00079\u0017\u0002\u0010&\u0005cK\u000e\u00132\f?\u0017\u054a";
        objectArray[6] = "~Bj\u0012McbXhNWwr[#_S\u007ft^y\u0012\u0460";
        objectArray[7] = "*\b8`\u0016Y6\u0012:<\fM&\u0011q-\u000b^ T3!\u0003K,\u00148`(C\"\u001d:<";
        objectArray[8] = Boolean.TYPE;
        RusherhackImpl52.j[8] = "java/lang/Boolean";
        objectArray[9] = "t\u001b\u0011I#=h\u0001\u0013\u00159)x\u0002X\u0004=!~\u0007\u0002I8%k\u0005X1";
        objectArray[10] = "\u0002|\u000e;W=\ts\u001ft-9\u001ar\u000f;\u001b=\r";
        objectArray[11] = "s\u000e<Yg=o\u0014>\u0005})\u007f\u0017u\u0014y!y\u0012/Y|%l\u0010u\u010b";
        objectArray[12] = "\u0013M>p\u0018\u001b\u001aC=9[\u0015\u0005V;2\u001c\u0016^G+=\u0010\u0004\u0004K<0\u0006Z1W'6\u0010\u001a\u0004K0?\u0001\u001d\u001fL\u0016&\u0016\u0011\u0000V:1\u001b";
        objectArray[13] = "4uv9T\"(oteN68l?tJ>>ie9O:+k?\u01de";
        objectArray[14] = "1\u0003zsd\u0006-\u0019x/~\u0012=\u001a3>z\u001a;\u001fis\u007f\u001e.\u001d3,";
        objectArray[15] = "@Ku\f\u001aG\\QwP\u0000SLR<A\u0004[JWf\f\u0001__U<\u01f8";
        objectArray[16] = "u\n\u0001\fhai\u0010\u0003Pruy\u0013HAv}\u007f\u0016\u0012\f{dsV\u0013VsxiV1GxAn\u0011\nQ";
        objectArray[17] = "{\u0015+wr\fw\u001d*<;\u0004k\u0015(wR\u0010w\u0014";
        objectArray[18] = "W\u001b\u0010Jp\nX\u000eH~\f-";
        objectArray[19] = "\u0014\u0016FZ\u000e\u001c\u001f\u0019W\u0015c\u001c\u001f\u0004C";
        objectArray[20] = "\u000e\u001dUGx\u001b\u0001\b\rN\"\u0001\u0014RkR\"\u00056\u0019PV9\u001b\u0017\u0019\u0007d9\u0011\u001d4BH2\u0019\u0001\u000e";
        objectArray[21] = "%\u0010-_\u001d\u0015*\u0005uVG\u000f?_\u0013JG\u000b\u001d\u0014(N\\\u0015<\u0014";
        objectArray[22] = ">-Tr9\u001c5\"E=X\u0012>)Ag";
        objectArray[23] = "a|\u0018\u0018V\u001fHE\u0004\u0002TCRQ\u0014\u0001\u001fRVY\u0012\u0004E\u001fS]\u0007\u0006\u001f\u01f8\u0001";
        objectArray[24] = "7XWw\f88M\u000f~V\"-\u0017ibV&\u000f\\PcG%)\u001dccK:9\\S";
        objectArray[25] = "l2c\u0013\u0010?c';\u001aJ%v}]\u0006J!T6d\u0007[\"r";
        objectArray[26] = "bt/A\u001dcn|.\nTkrt,A0\u007fnu\u0003\u001d\bmx";
        objectArray[27] = "w\u0004\u0012#+3{\f\u0013hb;g\u0004\u0011#\u0006/{\u00050o&9w\u001f";
        objectArray[28] = Long.TYPE;
        RusherhackImpl52.j[28] = "java/lang/Long";
        objectArray[29] = "6ql\u0000+\u0005*kn\\1\u0011:h%M5\u0019<m\u007f\u00000\u001d)o%\u0452";
        objectArray[30] = ")5])E\u001e5/_u_\n%,\u0014d[\u0002#)N)^\u00066+\u0014\u00f3";
        objectArray[31] = "z<\r\u001f\u001b\rf&\u000fC\u0001\u0019v%DR\u0005\u0011p \u001e\u001f\b\b|`\u001fE\u0000\u0014f`=T\u000b-a'\u0006BM>z<\u0007s\u001c\u0011y*\u000fC";
        objectArray[32] = "\u0001\u0019-\u0004>+\u001d\u0003/X$?\r\u0000dI 7\u000b\u0005>\u0004%3\u001e\u0007d\u03ff";
        objectArray[33] = ",Fi\b\tnYfb\u0007\u0018!8hi\f\u001c{L";
        objectArray[34] = "\u001dW-\u0004g0\u0014Y.M$>\u000bL(Fc=P\u007f!Go\u000f\fW&Cf:";
        objectArray[35] = "tB<+YWhX>wCCx[ufGK~^/+BOk\\u\u0136";
        objectArray[36] = "Gw,<V\nY\u007f6s-*dR";
        objectArray[37] = Integer.TYPE;
        RusherhackImpl52.j[37] = "java/lang/Integer";
        objectArray[38] = "Nkqz&X\u0003m`k_\u0462\u007f\u007f;i3\u0004\u0006nz;";
        objectArray[39] = "z3F%3\u0004a?\u0017/W\u0415\u0013kT63\u0001v}\u001c>m";
        objectArray[40] = "\u0002^,\u0001\bl\u0004G>\u001fr?\u0013Q+\u0018\u001fT\u0016\u0007)\b\u001e-\u0007F{d\u00196\u0007Y8\\\u001f/\u0015GB";
        objectArray[41] = "j])s!\u0001;\u001ci?\u001f\u018dQ\u001a)ds\r(\u000bh6\u001f[3\u001ab6s\u0006(X,\u000f";
        objectArray[42] = "dUy\u0012$5dPw\u0016\u0015\u01a6_J=\u0002y&&[|P\u00155d^j\u0005l$%\f\u0006";
        objectArray[43] = "z5G\b%2+t\u0007D\u001b\u0516ArG\u001fw>8c\u0006M";
        objectArray[44] = "J\u0005Z\u0017\f6P\u001b_L6\u03e7-\u0007Q\u0011\u00079\u001dD\u0000\u001eN";
        objectArray[45] = "D9$)B]Gsb,{\u01f9'v ,\u0017Z^ga~";
        objectArray[46] = "t#/\u0014n\u0002%boXP\u046aO&d\u0016a\u0010vk)\f`b";
        objectArray[47] = "\u001fp1S\u0007\u0003N1q\u001f9\u0007$71DU\u000f]&p\u0016";
        objectArray[48] = "mD\u0016+Vrj\u0002\br3Q\\= BX.;\u0000X?\b$;F";
        objectArray[49] = "Yu\\WJv\b4\u001c\u001bt\u0412b2\\@\u0018z\u001b#\u001d\u0012t(\u00181\u0004Z\f|\\p\f+";
        objectArray[50] = "\t\u0015\u0006b\"5XTF.\u001c<2\u0012\u0005sao\u0002H\r !U\r\u0015Pc&eW\u001d\u0003#\u001c";
        objectArray[51] = "T-\nF\u001f\u0015Sk\u0014\u001fz\u001ePQ\u0001H\u001cyR.\b\u0011\u0007G\u0007x\u0016_z\u0015@z\u000b_\u0015\u001aT~\u0011/";
        objectArray[52] = "&t\u0012SH\u001cr0S[9\u0510\u0018qU[U\ba`\u0014\t";
        objectArray[53] = "s;9.0m\"zyb\u000e\u0574H>r,?\u007fqs?6>\r";
        objectArray[54] = "R+\u0005(B\"\u0003jEd|\u0163i.N*M0Pc\u00030LBSqA$E.\u000ej\u0003j|";
        objectArray[55] = "y=\u001d\u0013\u00105q2\u0005\u0002l\u0504\u001c)B\u0011\u0000\"e8\u0003C";
        objectArray[56] = "h$/G-H~l'\u0019T\u03ea\u000130F,\u0017se?\u001d/";
        objectArray[57] = "'\u0002wCKivC7\u000fu\u01c8\u001cQ.Q\u0010s$W7C\u000e";
        objectArray[58] = "\u001b\t\u001d^J\\\u000e\u0005G\u0001&\u0129\u007fZU\u0010\u0017NF\u0017\u0018\n\u0016<";
        objectArray[59] = "\np_C\u0003\u000b\u001f|\u0005\u001co\u0081na\\\u0018\u0003\u0007\u0017p\u001dJ";
        objectArray[60] = "M\f:;\u0003\\JJ$bfVJM\u0010?\u001fMJI6\u0018\u001bQC^'(f[E\\/(^]\\N1R\u0006\tXBv+\u001dA\u001eKJ";
        objectArray[61] = "QsGI\b\u001d\u00002\u0007\u00056\u04cej \u001e[S\u0007R&\u0007IM";
        objectArray[62] = "lnHq%\u0018kdHlB\u001d`hdw\u0000\tjrdv8\u001b|\u0014R7)\u001eamCv{rlvLn(Jul\u0010pB";
        objectArray[63] = "_\u000bD\tK4\u000eJ\u0004Eu\u0440dLD\u001e\u00198\u001d]\u0005Lu";
        objectArray[64] = "a\bEE\u0011gp\r\u001b\f+{sYZAPKh\\K<S}eQKROgqA&";
        objectArray[65] = "\u001fm>pb\u001fN,~<\\\u022a$*>g0\u0013];\u007f5";
        objectArray[66] = "DX+R\u001a\u0003C\u001e5\u000b\u007f\tC\u0019\u0019@\u0018\tv\u0001 G%\u0002W\u001b6@\u0003oE\u00045^\u0005WC\u001d'@\u007f\u0010\u0015\r7W\u0006\u0001T_[[F\u0010^Z\"@\u000eVWf";
        objectArray[67] = "\u0018V\b(j\u001a\u001f\u0010\u0016q\u000f\r\u001f\u000e\u0014\u001bb\u000f\u000f\u0005\u0003=\u000f\u0016\n\u0016A\"?\u0007K\u0015\u001dAc\b\u001b\u0019\b.l\u001c\u001f\u0003x/7\u0015\u000bR\u001f>2KBh";
        objectArray[68] = "\r@g21u\\\u0001'~\u000f\u059a6\u0013> jo\u000e\u0015'2t";
        objectArray[69] = "0!\u001cL-Ga`\\\u0000\u0013\u039c\u000b#EOc\u001eg~^\r-'";
        objectArray[70] = "7k\u000f\u0000H\u0005&*]lE\u0007\u00055\u001c\u0010U|u \u001a]VE8m\u0000\\$";
        objectArray[71] = "\u001c#z<{\u000fMb:pE\u04f5'p#. \u0015\u001fv:<>";
        objectArray[72] = "6HRQYs'\t\u0000=[m3\u0016PA5ur\u0018UQLd3J9[\u00045;\u001eEQ\u000bc*sF\u0006^f%\nWG\f\n";
        objectArray[73] = "\u0002\u000f\n\u0000P\u0004X\u0007Y@j[PK\"\u0010\u0011OTX\n}\u0015\u000fV[\u000b\u0004\u0004N\u00047";
        objectArray[74] = ":\u001aQ\u001fb*+[\u0003sp:!\\W4`S+Q]\r604Q\u0005\u001e\u000e,~JV\u001fw=?\u0018:";
        objectArray[75] = ")X/`3\u0015*\u0012ie\n\u0469J\u0017+ef\u00123\u0006j7";
        objectArray[76] = "^A\bM.bO\u0000Z!/b\\\u0013\u0007Z\u0003tG\u001d\u0019L\trZ\u0017c^ypM\u0016\u001aO8\"!G\u0013_si\u0018\n^Er\u001b";
        objectArray[77] = "\r\u0013,\u000f>L\\RlC\u0000\u02896@u\u001deV\u000eFl\u000f{";
        objectArray[78] = "\u001d\ni>y(LK)rG9&Qb})qMR(;,";
        objectArray[79] = "_}~#\u0007\u0007Ys!gl\u0541c\u007fp \u0014W\u0018)s&Q";
        objectArray[80] = "]v$VZU\f7d\u001ad\u0164f%}D\u0001O^#dV\u001f";
        objectArray[81] = "wgQa0\u0013fb\u000f(\n\u001e~3C\u0018d\u0004~!\n{{\u0004&22";
        objectArray[82] = "e\u0000&-Lz>\u001d|,6{8\u001e\u0005>Mo<\r-SI/>\u000e,*Xnlb";
        objectArray[83] = "].EOGEG0@\u0014}\u04c9:+DC\u0011TC:\u0005\u0011";
        objectArray[84] = "\u0002,=Lb2\u0017 g\u0013\u000e\u042ef=>\u0017b>\u001f,\u007fE";
        objectArray[85] = "P\u0016V{r>\u0001W\u00167L\u0572kQVl 2\u0012@\u0017>L!PE\u0001k50\u0011\u0017m96\"\b_\u0015mrc\u0000.";
        objectArray[86] = "~kED\t2/*\u0005\b7\u0546E8\u001cVR(}>\u0005DL";
        objectArray[87] = "wZ2c*\u001d`\u001c0\u00008\u001bcBw\u0000*ZrIay;\u001b %k1j\u0013tYa><\u0002\u0019\u001fo\u007f%XuBt=ka";
        objectArray[88] = "B\u001c\fnKmF\u001aYw${\\\u0013\u000bsI\u0010B\u001c\fnKmF\u001aYw$";
        objectArray[89] = "=\u001bxDF$lZ8\bx\u026b\u0006H!V\u001d>>N8D\u0003";
        objectArray[90] = "7^B2gD,\u0016\u0004;[W*\u0006Y.[]/\u0019\u0004!kLn\u001aXB";
        objectArray[91] = "\fI}s\u0013k\u000f\u0003;v*\u0238oD2c\u001brV\t\u007fy\u001a\u0000";
        objectArray[92] = "Y,<>\u0017\u0003\bm|r)\u01c5bk<)E\u000f\u001bz}{)";
        objectArray[93] = "zle\u0017{@*feQEAv\u001e\"\n#=\u007f,>\u0013}^`,f\u0000EB*75\u0001<SkeY";
        objectArray[94] = ":5x\u000eb*!9)\u0004\u0006\u052fS{)\u0004j:*jhV";
        objectArray[95] = "\u001c\u000bsU}YMJ3\u0019C\u02d0'LsB/U^]2\u0010C\u0003EL8\u0010/^^\u000ev)";
        objectArray[96] = "\u0019O8\u007f\u001b\u001dH\u000ex3%\u056a\"\u0011ezJ\u0018Y\u001ey9F";
        objectArray[97] = "\u000e_N4\u001c_\t\u0019PmyU\t\u001ep:\u0003V<\u0006E!#^\u001d\u001cS&\u00053\u000f\u0003P8\u0003\u000b\t\u001aB&yW\u0006\u000f_2\u0004S\u0000ZF]\u0019\n\u001b\u0011\u0002$\u0002B]\u0018>";
        objectArray[98] = "P\n\r!rZI\u0010Q?\u0018\u0003J%\t;d\u00131U\u001c=)\u0010\b\u0018Q'(b";
        objectArray[99] = "A\u0016h9\u0007\u0015E\u0010= h\u0001I\u0018\u0006'S\u0003I\u0018\u007f6\u0012Q%\u000b=3\u0004\u0004\\\u001a|ah\fG\u001ag7\u0015\bAO~X";
        objectArray[100] = "tl\u0015IPRo`DC4\u0194\u001d?\u0002RNV~&CD^";
        objectArray[101] = "\u0018XJ\u000e9\u0018\u001b\u0012\f\u000b\u0000\f{\u0017N\u000bl\u001f\u0002\u0006\u000fY\u0000";
        objectArray[102] = "znwQU\u0012zhc\u00000\u0101Et7\u0007\\D<evU0W~``\u0000IF?2\f";
        objectArray[103] = "=7;\u007fBx>}}z{\u044e^x?z\u0017\u007f'i~(";
        objectArray[104] = "\u000ejA\u001d8\u0012\u0006eY\fD\u025bk~\u001e\u001f(\u0005\u0012o_M";
        objectArray[105] = "_%g\u001dQ\u001a\u000ed'Qo\u0504d#&\u001d\f\u000b\u001cwb\\\u0004z^\u007f#\u0011V\u0016\u0003da_o";
        objectArray[106] = "!j{\u0004>\tu.:\fO3\u001fo<\f#\u001df~}^";
        Object[] objectArray2 = objectArray;
        objectArray[107] = "ndl}\u0015Bu,*t)[c4\u007f`S;qfxaEB`'*\rV\u0000e1\u007ftGA7]s4VK2$h|\u0010B\u000e";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl52.a(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl52.i[n] = clazz = Class.forName(j[n]);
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
        Field field = RusherhackImpl52.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl52.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl52.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl52.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl52.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl52.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl52.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl52.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl52.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl52.b(1618444232384666L, 0L);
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
        Method method = RusherhackImpl52.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl52.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl52.a(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = j[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl52.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl52.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl52.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl52.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl52.b(1618444232384666L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl52.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl52.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl52.b(1618444232384666L, 0L);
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
            if (c == 'W' || c == 'b' || c == '\u00eb' || c == '\u00d6') {
                field = RusherhackImpl52.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'W' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'b' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00eb' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl52.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d1' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'p' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl52.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl52" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl52.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl52.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)J", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl52.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    private static <T> T c(Object... args) {
        return null;
    }
    private static <T> T w(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

