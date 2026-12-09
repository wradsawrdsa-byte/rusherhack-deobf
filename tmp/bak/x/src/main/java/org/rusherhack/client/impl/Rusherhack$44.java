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
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_10444;
import net.minecraft.class_11659;
import net.minecraft.class_11661;
import net.minecraft.class_11684;
import net.minecraft.class_11697;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2595;
import net.minecraft.class_2745;
import net.minecraft.class_327;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4618;
import net.minecraft.class_776;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl6;
import org.rusherhack.local.LocalAccess;

public class Rusherhack$44 {
    private static class_11684 method19;
    private static final RenderImpl6 field597;
    private List<class_1799> invoke94;
    private static final class_11661 field535;
    public final class_2338 string59;
    private static boolean invoke31;
    private static final long a;
    private static final long f;
    private static final Object[] g;
    private static final String[] h;

    public void field439(class_4587 class_45872) {
        long l = a ^ 0x6C2A17E6219AL;
        Rusherhack$44 c_4784AA = callSite3;
        CallSite callSite = Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)Rusherhack$44.b("\u00e3", (long)299999893285578865L, (long)l), (long)299353265099724979L, (long)l), (long)297468567117865164L, (long)l), (long)301117452378395342L, (long)l);
        double d = 0.0;
        double d2 = 0.0;
        double d3 = 0.5;
        CallSite callSite2 = Rusherhack$44.b("\u00f9", (long)298364433195632511L, (long)l);
        CallSite callSite3 = Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)c_4784AA, (long)301049591023975419L, (long)l), (long)304852765094482542L, (long)l);
        block6: while (true) {
            CallSite callSite4 = callSite3;
            while (Rusherhack$44.b("s", (Object)callSite4, (long)298129130850598290L, (long)l) != false) {
                double d4;
                double d5;
                block10: {
                    double d6;
                    block9: {
                        class_1799 class_17992 = (class_1799)((Object)Rusherhack$44.b("s", (Object)callSite3, (long)297907122232621201L, (long)l));
                        try {
                            if (Rusherhack$44.b("s", (Object)class_17992, (long)299570848170119499L, (long)l) != false) {
                                callSite4 = callSite3;
                                continue;
                            }
                        }
                        catch (class_151 class_1512) {
                            throw Rusherhack$44.b("\u00f9", (Object)class_1512, (long)299892000948662717L, (long)l);
                        }
                        Rusherhack$44 c_4784AA2 = c_4784AA;
                        double d7 = (double)Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)c_4784AA2, (long)301676022632664035L, (long)l), (long)298761042491717495L, (long)l) + d;
                        double d8 = (double)Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)c_4784AA2, (long)301676022632664035L, (long)l), (long)299918323663285462L, (long)l) + 0.8 - d2;
                        double d9 = (double)Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)c_4784AA2, (long)301676022632664035L, (long)l), (long)297603262091034600L, (long)l) + d3;
                        Rusherhack$44.b("\u00f9", (Object)class_45872, (Object)class_17992, (double)(d7 - Rusherhack$44.b("X", (Object)callSite, (long)298549568266425542L, (long)l)), (double)(d8 - Rusherhack$44.b("X", (Object)callSite, (long)305025003708570085L, (long)l)), (double)(d9 - Rusherhack$44.b("X", (Object)callSite, (long)298271916704624182L, (long)l)), (float)0.25f, (int)Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)c_4784AA, (long)301676022632664035L, (long)l), (long)298214236935091328L, (long)l), (long)304449928983440762L, (long)l);
                        d += 0.15;
                        try {
                            double d10 = d - 1.0;
                            d6 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                            if (callSite2 != null) break block9;
                            if (d6 < 0) continue block6;
                        }
                        catch (class_151 class_1513) {
                            throw Rusherhack$44.b("\u00f9", (Object)class_1513, (long)299892000948662717L, (long)l);
                        }
                        d = 0.0;
                        d5 = d2 + 0.15;
                        try {
                            d4 = 1.0;
                            if (callSite2 != null) break block10;
                            double d11 = d5 - d4;
                            d6 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$44.b("\u00f9", (Object)class_1514, (long)299892000948662717L, (long)l);
                        }
                    }
                    if (d6 < 0) continue block6;
                    d2 = 0.0;
                    d5 = d3;
                    d4 = 0.15;
                }
                d3 = d5 + d4;
                if (callSite2 != null) break block6;
                continue block6;
            }
            break;
        }
    }

    public List<class_1799> field365() {
        long l = a ^ 0x4624D44C53E2L;
        Rusherhack$44 c_4784AA = callSite;
        ArrayList<class_1799> arrayList = new ArrayList<class_1799>();
        CallSite callSite = Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)c_4784AA, (long)8526898545887332739L, (long)l), (long)8521698862932090902L, (long)l);
        CallSite callSite2 = Rusherhack$44.b("\u00f9", (long)8528738874784412935L, (long)l);
        while (Rusherhack$44.b("s", (Object)callSite, (long)8528411228515717098L, (long)l) != false) {
            block3: {
                CallSite callSite3;
                class_1799 class_17992 = (class_1799)((Object)Rusherhack$44.b("s", (Object)callSite, (long)8528211298206452457L, (long)l));
                try {
                    callSite3 = Rusherhack$44.b("s", (Object)class_17992, (long)8525419749290828595L, (long)l);
                    if (callSite2 != null) break block3;
                    if (callSite3 != false) continue;
                }
                catch (class_151 class_1512) {
                    throw Rusherhack$44.b("\u00f9", (Object)class_1512, (long)8525670479592997829L, (long)l);
                }
                callSite3 = Rusherhack$44.b("s", arrayList, (Object)class_17992, (long)8527134490040361908L, (long)l);
            }
            if (callSite2 == null) continue;
        }
        return arrayList;
    }

    public boolean string153(Predicate<class_1799> predicate) {
        long l = a ^ 0x7DC4DE388645L;
        Rusherhack$44 c_4784AA = callSite;
        CallSite callSite = Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)c_4784AA, (long)-6633473153112574051L, (long)l), (long)-6637149064425228879L, (long)l);
        CallSite callSite2 = Rusherhack$44.b("\u00f9", (long)-6630687120734150496L, (long)l);
        while (Rusherhack$44.b("s", (Object)callSite, (long)-6630359458409801139L, (long)l) != false) {
            class_1799 class_17992 = (class_1799)((Object)Rusherhack$44.b("s", (Object)callSite, (long)-6630018703605538994L, (long)l));
            Object object = Rusherhack$44.b("s", predicate, (Object)class_17992, (long)-6629505132466426071L, (long)l);
            while (object != false) {
                object = 2 ^ 3;
                if (callSite2 != null) continue;
                return (boolean)object;
            }
        }
        return false;
    }

    public int field427() {
        Object object;
        block4: {
            long l = a ^ 0x2A7E1DD2F620L;
            Rusherhack$44 c_4784AA = callSite;
            int n = 5 >> 3;
            CallSite callSite = Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)c_4784AA, (long)-3199863240855753663L, (long)l), (long)-3206198250919672364L, (long)l);
            CallSite callSite2 = Rusherhack$44.b("\u00f9", (long)-3198041122370203451L, (long)l);
            block2: while (true) {
                CallSite callSite3 = Rusherhack$44.b("s", (Object)callSite, (long)-3199406722863109592L, (long)l);
                while (callSite3 != false) {
                    try {
                        object = Rusherhack$44.b("s", (Object)((class_1799)((Object)Rusherhack$44.b("s", (Object)callSite, (long)-3199765036301078741L, (long)l))), (long)-3201482858442340623L, (long)l);
                        if (callSite2 != null) break block4;
                        if (callSite2 != null) continue;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$44.b("\u00f9", (Object)class_1512, (long)-3201170398939814393L, (long)l);
                    }
                    if (object == 0) continue block2;
                    ++n;
                    if (callSite2 != null) break block2;
                    continue block2;
                }
                break;
            }
            object = n;
        }
        return object;
    }

    public boolean field122() {
        long l = a ^ 0x1BAF7CB0488DL;
        return (boolean)Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)this, (long)7870406742745200981L, (long)l), (long)7869440131985428534L, (long)l);
    }

    public int string120() {
        long l = a ^ 0x55BC12AC30F2L;
        return (int)Rusherhack$44.b("\u00f9", (int)Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00e3", (long)1532623245813855622L, (long)l), (long)1533079764661889471L, (long)l), (float)0.25f, (long)1533653835466040969L, (long)l);
    }

    public static void string47() {
        Object object;
        long l;
        block2: {
            block3: {
                l = a ^ 0x777C90DC12E5L;
                CallSite callSite = Rusherhack$44.b("\u00f9", (long)3988812172355875840L, (long)l);
                try {
                    object = Rusherhack$44.b("\u00e3", (long)3987955740005752208L, (long)l);
                    if (callSite != null) break block2;
                    if (object != false) break block3;
                }
                catch (class_151 class_1512) {
                    throw Rusherhack$44.b("\u00f9", (Object)class_1512, (long)3987503683116761794L, (long)l);
                }
                return;
            }
            Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00f9", (long)3982941879618189843L, (long)l), (long)3986240014437163520L, (long)l);
            Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00e3", (long)3988903135893965739L, (long)l), (long)3988191179777740073L, (long)l);
            Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00e3", (long)3987597749813713678L, (long)l), (long)3983085026219324614L, (long)l), (long)3988432648502571470L, (long)l), (long)3989604065878766703L, (long)l);
            Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00e3", (long)3987597749813713678L, (long)l), (long)3983085026219324614L, (long)l), (long)3988396377941774218L, (long)l), (long)3989604065878766703L, (long)l);
            Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00e3", (long)3987597749813713678L, (long)l), (long)3983085026219324614L, (long)l), (long)3982794287262834896L, (long)l), (long)3982707422066552794L, (long)l);
            object = 3 >> 2;
        }
        Rusherhack$44.b("m", (boolean)object, (long)3987955740005752208L, (long)l);
    }

    private static class_11684 field576() {
        CallSite callSite;
        block4: {
            long l;
            block5: {
                l = a ^ 0x70FB32BF13A2L;
                CallSite callSite2 = Rusherhack$44.b("\u00f9", (long)3899022224444994887L, (long)l);
                try {
                    try {
                        callSite = Rusherhack$44.b("\u00e3", (long)3898972959536422053L, (long)l);
                        if (callSite2 != null) break block4;
                        if (callSite != null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$44.b("\u00f9", (Object)class_1512, (long)3896021591101768581L, (long)l);
                    }
                    Rusherhack$44.b("m", (class_11684)new class_11684((class_11661)((Object)Rusherhack$44.b("\u00e3", (long)3899107664575449836L, (long)l)), (class_776)((Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00e3", (long)3896120007522261577L, (long)l), (long)3897655084699255447L, (long)l)), (class_4597.class_4598)((Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00e3", (long)3896120007522261577L, (long)l), (long)3891608422090143105L, (long)l), (long)3899771872190132361L, (long)l)), (class_11697)((Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00e3", (long)3896120007522261577L, (long)l), (long)3897779935115780839L, (long)l)), (class_4618)((Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00e3", (long)3896120007522261577L, (long)l), (long)3891608422090143105L, (long)l), (long)3891881706833224087L, (long)l)), (class_4597.class_4598)((Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00e3", (long)3896120007522261577L, (long)l), (long)3891608422090143105L, (long)l), (long)3899737775885225677L, (long)l)), (class_327)((Object)Rusherhack$44.b("X", (Object)Rusherhack$44.b("\u00e3", (long)3896120007522261577L, (long)l), (long)3896829520591130184L, (long)l))), (long)3898972959536422053L, (long)l);
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$44.b("\u00f9", (Object)class_1513, (long)3896021591101768581L, (long)l);
                }
            }
            callSite = Rusherhack$44.b("\u00e3", (long)3898972959536422053L, (long)l);
        }
        return callSite;
    }

    public void string19(IRenderer3D iRenderer3D) {
        int n;
        long l = a ^ 0x40EF640E766DL;
        Rusherhack$44 c_4784AA = callSite2;
        CallSite callSite = Rusherhack$44.b("s", (Object)c_4784AA, (long)6039717285523522095L, (long)l);
        int n2 = ((CallSite)callSite).length;
        int n3 = n = 5 >> 3;
        while (n3 < n2) {
            CallSite callSite2 = callSite[n];
            CallSite callSite3 = Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)Rusherhack$44.b("\u00e3", (long)6043545468134850438L, (long)l), (long)6038337022465447150L, (long)l), (Object)callSite2, (long)6042255448467215922L, (long)l), (Object)Rusherhack$44.b("X", (Object)Rusherhack$44.b("\u00e3", (long)6043545468134850438L, (long)l), (long)6038337022465447150L, (long)l), (Object)callSite2, (long)6043745779593231496L, (long)l);
            Rusherhack$44.b("s", (Object)iRenderer3D, (Object)callSite3, (double)((double)Rusherhack$44.b("s", (Object)callSite2, (long)6039966262868172928L, (long)l)), (double)((double)Rusherhack$44.b("s", (Object)callSite2, (long)6043455651114187553L, (long)l)), (double)((double)Rusherhack$44.b("s", (Object)callSite2, (long)6041121857129064479L, (long)l)), (3 & 4) != 0, (boolean)(5 >> 2), (int)Rusherhack$44.b("s", (Object)c_4784AA, (long)6038441492098633653L, (long)l), (long)6042432882915405387L, (long)l);
            n3 = ++n;
        }
    }

    public Rusherhack$44(class_2338 class_23382, List<class_1799> object) {
        long l = a ^ 0x46E1D5087998L;
        Rusherhack$44 c_4784AA = object2;
        Object object2 = object;
        object = c_4784AA;
        object();
        ((Rusherhack$44)object).string59 = class_23382;
        Rusherhack$44.b("z", (Object)object, (List)object2, (long)6642705863514317817L, (long)l);
    }

    public void field383(List<class_1799> object) {
        long l = a ^ 0x6A44281A0476L;
        Rusherhack$44 c_4784AA = object2;
        Object object2 = object;
        object = c_4784AA;
        Rusherhack$44.b("z", (Object)object, (List)object2, (long)2432380769612504599L, (long)l);
    }

    public List<class_1799> invoke48() {
        long l = a ^ 0x3334653424C5L;
        return Rusherhack$44.b("X", (Object)this, (long)104378960222142116L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        a = RusherhackImpl47.a(-8620649797444677589L, -8774496611017852603L, MethodHandles.lookup().lookupClass()).a(254817061019674L);
        long l = a ^ 0x5BF570F085F8L;
        g = new Object[120];
        h = new String[120];
        Rusherhack$44.a();
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray2 = new byte[8];
        byArray2 = byArray2;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 8137406489528564468L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                field535 = new class_11661();
                boolean bl = 3 >> 2;
                field597 = new RenderImpl6((class_11659)((Object)Rusherhack$44.b("\u00e3", (long)-6897752328983913290L, (long)l)), bl, -1, bl);
                Rusherhack$44.b("m", null, (long)-6899017437270111489L, (long)l);
                Rusherhack$44.b("m", (3 & 4) != 0, (long)-6898041196859798899L, (long)l);
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    public boolean field199(class_2338 class_23382) {
        Object object;
        block10: {
            int n;
            long l = a ^ 0x5EE23B3A27D8L;
            Rusherhack$44 c_4784AA = this;
            CallSite callSite = Rusherhack$44.b("s", (Object)c_4784AA, (long)172399928413180826L, (long)l);
            int n2 = ((CallSite)callSite).length;
            CallSite callSite2 = Rusherhack$44.b("\u00f9", (long)172880710785335613L, (long)l);
            object = n = 5 >> 3;
            while (true) {
                block11: {
                    try {
                        try {
                            try {
                                try {
                                    if (object >= n2) break;
                                    object = Rusherhack$44.b("s", (Object)callSite[n], (Object)class_23382, (long)178778862761142680L, (long)l);
                                    if (callSite2 != null) break block10;
                                }
                                catch (class_151 class_1512) {
                                    throw Rusherhack$44.b("\u00f9", (Object)class_1512, (long)174335160867272703L, (long)l);
                                }
                                if (callSite2 != null) continue;
                            }
                            catch (class_151 class_1513) {
                                throw Rusherhack$44.b("\u00f9", (Object)class_1513, (long)174335160867272703L, (long)l);
                            }
                            if (object != 0) {
                            }
                            break block11;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$44.b("\u00f9", (Object)class_1514, (long)174335160867272703L, (long)l);
                        }
                        return (4 ^ 5) != 0;
                    }
                    catch (class_151 class_1515) {
                        throw Rusherhack$44.b("\u00f9", (Object)class_1515, (long)174335160867272703L, (long)l);
                    }
                }
                object = ++n;
            }
            object = 0;
        }
        return (boolean)object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public class_2338[] field571() {
        Object object;
        Rusherhack$44 c_4784AA;
        long l;
        block17: {
            block18: {
                Object object2;
                CallSite callSite;
                Object object3;
                block21: {
                    block20: {
                        CallSite callSite2;
                        Object object4;
                        block19: {
                            Object object5;
                            block15: {
                                l = a ^ 0x55E6D0DA1D49L;
                                c_4784AA = object3;
                                object3 = Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)Rusherhack$44.b("\u00e3", (long)4105850870699988130L, (long)l), (long)4100649017941229514L, (long)l), (Object)Rusherhack$44.b("X", (Object)c_4784AA, (long)4106435627421660976L, (long)l), (long)4104963322585484654L, (long)l);
                                callSite = Rusherhack$44.b("\u00f9", (long)4104812342376709036L, (long)l);
                                try {
                                    try {
                                        try {
                                            if (Rusherhack$44.b("X", (Object)c_4784AA, (long)4106435627421660976L, (long)l) == null) return new class_2338[0];
                                            object5 = object3;
                                            if (callSite != null) break block15;
                                        }
                                        catch (class_151 class_1512) {
                                            throw Rusherhack$44.b("\u00f9", (Object)class_1512, (long)4105690644326550894L, (long)l);
                                        }
                                        if (object5 == null) {
                                            return new class_2338[0];
                                        }
                                    }
                                    catch (class_151 class_1513) {
                                        throw Rusherhack$44.b("\u00f9", (Object)class_1513, (long)4105690644326550894L, (long)l);
                                    }
                                }
                                catch (class_151 class_1514) {
                                    throw Rusherhack$44.b("\u00f9", (Object)class_1514, (long)4105690644326550894L, (long)l);
                                }
                                object5 = object3;
                            }
                            try {
                                object = object5 instanceof class_2595;
                                if (callSite != null) break block17;
                                if (object == 0) break block18;
                            }
                            catch (class_151 class_1515) {
                                throw Rusherhack$44.b("\u00f9", (Object)class_1515, (long)4105690644326550894L, (long)l);
                            }
                            class_2595 unused0 = (class_2595)object3;
                            object4 = object3 = Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)Rusherhack$44.b("\u00e3", (long)4105850870699988130L, (long)l), (long)4100649017941229514L, (long)l), (Object)Rusherhack$44.b("X", (Object)c_4784AA, (long)4106435627421660976L, (long)l), (long)4106845634720103702L, (long)l);
                            try {
                                try {
                                    callSite2 = Rusherhack$44.b("\u00e3", (long)4106165809954558824L, (long)l);
                                    if (callSite != null) break block19;
                                    if (Rusherhack$44.b("s", (Object)object4, (Object)callSite2, (long)4104233530706080734L, (long)l) == false) break block20;
                                }
                                catch (class_151 class_1516) {
                                    throw Rusherhack$44.b("\u00f9", (Object)class_1516, (long)4105690644326550894L, (long)l);
                                }
                                object4 = object3;
                                callSite2 = Rusherhack$44.b("\u00e3", (long)4106165809954558824L, (long)l);
                            }
                            catch (class_151 class_1517) {
                                throw Rusherhack$44.b("\u00f9", (Object)class_1517, (long)4105690644326550894L, (long)l);
                            }
                        }
                        object2 = (class_2745)((Object)Rusherhack$44.b("s", (Object)object4, (Object)callSite2, (long)4103509112003931616L, (long)l));
                        break block21;
                    }
                    object2 = Rusherhack$44.b("\u00e3", (long)4105664038371090598L, (long)l);
                }
                class_2745 class_27452 = object2;
                try {
                    object = Rusherhack$44.b("s", (Object)class_27452, (Object)Rusherhack$44.b("\u00e3", (long)4105664038371090598L, (long)l), (long)4103346211876493969L, (long)l);
                    if (callSite != null) break block17;
                    if (object != 0) break block18;
                }
                catch (class_151 class_1518) {
                    throw Rusherhack$44.b("\u00f9", (Object)class_1518, (long)4105690644326550894L, (long)l);
                }
                object3 = Rusherhack$44.b("\u00f9", (Object)object3, (long)4103991804914110802L, (long)l);
                class_2338[] class_2338Array = new class_2338[2];
                class_2338Array[5 >> 3] = Rusherhack$44.b("X", (Object)c_4784AA, (long)4106435627421660976L, (long)l);
                class_2338Array[4 ^ 5] = Rusherhack$44.b("s", (Object)Rusherhack$44.b("X", (Object)c_4784AA, (long)4106435627421660976L, (long)l), (Object)object3, (long)4106728521877925983L, (long)l);
                return class_2338Array;
            }
            object = 1;
        }
        class_2338[] class_2338Array = new class_2338[object];
        class_2338Array[3 & 4] = Rusherhack$44.b("X", (Object)c_4784AA, (long)4106435627421660976L, (long)l);
        return class_2338Array;
    }

    public static void field146(class_4587 object, class_1799 class_17992, double d, double d2, double d3, float f, int n) {
        Object object2;
        long l;
        block7: {
            class_4587 class_45872;
            block8: {
                CallSite callSite;
                block6: {
                    l = a ^ 0x589F5BDDCF38L;
                    callSite = Rusherhack$44.b("\u00f9", (long)-1547491790842009123L, (long)l);
                    class_45872 = object;
                    try {
                        try {
                            if (Rusherhack$44.b("X", (Object)Rusherhack$44.b("\u00e3", (long)-1545890372930320685L, (long)l), (long)-1542091481836737093L, (long)l) != null && Rusherhack$44.b("s", (Object)class_17992, (long)-1546284244143833111L, (long)l) == false) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Rusherhack$44.b("\u00f9", (Object)class_1512, (long)-1546042425980657889L, (long)l);
                        }
                        return;
                    }
                    catch (class_151 class_1513) {
                        throw Rusherhack$44.b("\u00f9", (Object)class_1513, (long)-1546042425980657889L, (long)l);
                    }
                }
                object = new class_10444();
                try {
                    Rusherhack$44.b("s", (Object)Rusherhack$44.b("s", (Object)Rusherhack$44.b("\u00e3", (long)-1545890372930320685L, (long)l), (long)-1546418388416375065L, (long)l), (Object)object, (Object)class_17992, (Object)Rusherhack$44.b("\u00e3", (long)-1547004031854562624L, (long)l), (Object)Rusherhack$44.b("X", (Object)Rusherhack$44.b("\u00e3", (long)-1545890372930320685L, (long)l), (long)-1542091481836737093L, (long)l), null, (int)n, (long)-1547213781422344281L, (long)l);
                    object2 = Rusherhack$44.b("s", (Object)object, (long)-1547073885566359785L, (long)l);
                    if (callSite != null) break block7;
                    if (object2 == false) break block8;
                }
                catch (class_151 class_1514) {
                    throw Rusherhack$44.b("\u00f9", (Object)class_1514, (long)-1546042425980657889L, (long)l);
                }
                return;
            }
            class_4587 class_45873 = class_45872;
            Rusherhack$44.b("s", (Object)class_45872, (long)-1545107221505148321L, (long)l);
            Rusherhack$44.b("s", (Object)class_45873, (double)d, (double)d2, (double)d3, (long)-1548644384246782832L, (long)l);
            float f2 = f;
            Rusherhack$44.b("s", (Object)class_45873, (float)f, (float)f2, (float)f2, (long)-1542474279533299235L, (long)l);
            Rusherhack$44.b("s", (Object)object, (Object)class_45873, (Object)Rusherhack$44.b("\u00e3", (long)-1548121895080757915L, (long)l), (int)((int)Rusherhack$44.f), (int)Rusherhack$44.b("\u00e3", (long)-1542255717140563732L, (long)l), (int)(3 ^ 3), (long)-1549182588939060570L, (long)l);
            Rusherhack$44.b("s", (Object)class_45872, (long)-1546185292499593343L, (long)l);
            object2 = 2 ^ 3;
        }
        Rusherhack$44.b("m", (boolean)object2, (long)-1547761086466097075L, (long)l);
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (h[n3] != null) {
            return n3;
        }
        Object object = g[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 21;
            case 1 -> 44;
            case 2 -> 19;
            case 3 -> 30;
            case 4 -> 12;
            case 5 -> 55;
            case 6 -> 47;
            case 7 -> 28;
            case 8 -> 26;
            case 9 -> 36;
            case 10 -> 24;
            case 11 -> 63;
            case 12 -> 52;
            case 13 -> 23;
            case 14 -> 41;
            case 15 -> 61;
            case 16 -> 4;
            case 17 -> 40;
            case 18 -> 5;
            case 19 -> 11;
            case 20 -> 45;
            case 21 -> 42;
            case 22 -> 33;
            case 23 -> 18;
            case 24 -> 16;
            case 25 -> 53;
            case 26 -> 6;
            case 27 -> 9;
            case 28 -> 14;
            case 29 -> 35;
            case 30 -> 51;
            case 31 -> 34;
            case 32 -> 57;
            case 33 -> 8;
            case 34 -> 62;
            case 35 -> 10;
            case 36 -> 49;
            case 37 -> 25;
            case 38 -> 59;
            case 39 -> 38;
            case 40 -> 32;
            case 41 -> 3;
            case 42 -> 7;
            case 43 -> 48;
            case 44 -> 46;
            case 45 -> 54;
            case 46 -> 20;
            case 47 -> 2;
            case 48 -> 39;
            case 49 -> 29;
            case 50 -> 22;
            case 51 -> 50;
            case 52 -> 17;
            case 53 -> 60;
            case 54 -> 27;
            case 55 -> 15;
            case 56 -> 43;
            case 57 -> 37;
            case 58 -> 0;
            case 59 -> 31;
            case 60 -> 56;
            case 61 -> 58;
            case 62 -> 1;
            default -> 13;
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
        Rusherhack$44.h[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = g;
        g[0] = "\";\u0016\u0014xo>!\u0014Hb{.\"_Yfs('\u0005\u0014cw=%_\u01df";
        objectArray[1] = "X+BgP=X+U;\\2B`U%\\'E\u0011\u0007x\u000bl\u0002";
        objectArray[2] = "|Q\u0006\u0002Jb|Q\u0011^Fmf\u001a\u0011@FxakA\u001d\u0017";
        objectArray[3] = "\u001d+\u001d6k\\\u001d+\njgS\u0007`\ntgF\u0000\u0011]-?\f";
        objectArray[4] = Void.TYPE;
        Rusherhack$44.h[4] = "java/lang/Void";
        objectArray[5] = "`K\n{t~`K\u001d'xqz\u0000\u001d9xd}qJc(/";
        objectArray[6] = "*'SpwC*'D,{L0lD2{Y7\u001d\u0013k#\u001d`!K?iY\u001bv\u0012g\"";
        objectArray[7] = Boolean.TYPE;
        Rusherhack$44.h[7] = "java/lang/Boolean";
        objectArray[8] = "^~\nkzL^~\u001d7vCD5\u001d)vVCDOt!\u0013\u0001";
        objectArray[9] = "K\u00107IfMK\u0010 \u0015jBQ[ \u000bjWV*rR:";
        objectArray[10] = "-\u0002]\u0019 \u001e1\u0018_E:\n!\u001b\u0014T>\u0002'\u001eN\u00193\u001b+^}[=\t#\u001cI";
        objectArray[11] = "|N\t/3\u0007`T\u000bs)\u0013pW@b-\u001bvR\u001a/(\u001fcP@\u0401";
        objectArray[12] = "aeL\n\u0007\u0019jj]Ez\u0001ymT\f";
        objectArray[13] = "+\u0002,\b?F+\u0002;T3I1I;J3\\68n\u0015j";
        objectArray[14] = "Afgo\u0013`Afp3\u001fo[-p-\u001fz\\\\!rM1";
        objectArray[15] = "<\\`\u000bP\t<\\wW\\\u0006&\u0017wI\\\u0013!f&\u0013\u0005P";
        objectArray[16] = "\u0019\u0002\n`IP\u0019\u0002\u001d<E_\u0003I\u001d\"EJ\u00048L}\u0011\t";
        objectArray[17] = "`\b^x6\u0018`\bI$:\u0017zCI::\u0002}2\u0018ccG";
        objectArray[18] = ":|8-[r:|/qW} 7/oWh'F~4\u0002.";
        objectArray[19] = "v\u001cg\u001cHK}\u0013vS)Ev\u0018r\t";
        objectArray[20] = "9gPjhx9gG6dw#,G(db$]\u0016s3(";
        objectArray[21] = "d3,Wc*o<=\u0018\u000e)c\";D,$b7";
        objectArray[22] = "2tH\u00134q2t_O8~(?_Q8k/N\u000e\u000fa)";
        objectArray[23] = "N\\\u001d\\l9N\\\n\u0000`6T\u0017\n\u001e`#Sf[E4d";
        objectArray[24] = Integer.TYPE;
        Rusherhack$44.h[24] = "java/lang/Integer";
        objectArray[25] = "G@VauKqeVab\u0017}jL*b\t}\u007fK[3V/4\u0003";
        objectArray[26] = "-v<\fe\u000f-v+Pi\u00007=+Ni\u00150Ly\u001b:T";
        objectArray[27] = "\u000b\u0017xGDQ\u000b\u0017o\u001bH^\u0011\\o\u0005HK\u0016->_\u001c";
        objectArray[28] = "\u0018u\u0016\u0016WY\u0004o\u0014JMM\u0014l_[IE\u0012i\u0005\u0016D\\\u001e)\u0003]KH\u0012u_qwI\u0019c\u0014J@^DC";
        objectArray[29] = Double.TYPE;
        Rusherhack$44.h[29] = "java/lang/Double";
        objectArray[30] = "eN8DJ~{F\"\u000b(b|[";
        objectArray[31] = "=\u0000<- \u0017#\b&bG\u00162\u0013+8a\u0010";
        objectArray[32] = "^Hue\n\n^Hb9\u0006\u0005D\u0003b'\u0006\u0010Cr0|^Z";
        objectArray[33] = "tXcb>\u000bjPy-v\u000bpZaj\u007f\u00100igft\u0017}Xaf";
        objectArray[34] = "\u001e();# \u001e(>g//\u0004c>y/:\u0003\u0012l%z}B";
        objectArray[35] = "S[R\u000b\tKS[EW\u0005DI\u0010EI\u0005QNa\u0017\u0015P\u0016\t";
        objectArray[36] = "\u001a\u001cGy\u0002[\u001a\u001cP%\u000eT\u0000WP;\u000eA\u0007&\u000bf^";
        objectArray[37] = "'u6#\u0017\b'u!\u007f\u001b\u0007=>!a\u001b\u0012:Os4IV";
        objectArray[38] = "DjW/lXDj@s`W^!@m`BYP\u001204\u0007\u001c";
        objectArray[39] = ":K\u0018P)S&Q\u001a\f3G6RQ\u001d7O0W\u000bP2K%UQ\f>H1\\\rP\u01a1";
        objectArray[40] = "pbh\nr4pb\u007fV~;j)\u007fH~.mX(\u0011'j";
        objectArray[41] = Float.TYPE;
        Rusherhack$44.h[41] = "java/lang/Float";
        objectArray[42] = "M\u0006&]\u0003%M\u00061\u0001\u000f*WM1\u001f\u000f?P<fE^t";
        objectArray[43] = "R(.|ExR(9 IwHc9>IbO\u0012kc\u001e$\u0005";
        objectArray[44] = "7\u0006xU$\u0002*\u0013 we\u000f2\u0015";
        objectArray[45] = "\u0010{D\u0019.O\faFE4[\u001cb\rT3H\u001a'VC5V\f'`X0U\r\\W^0I";
        objectArray[46] = "<nw\u000eB4<n`RN;&%`LN.!T7\u0011\u0017i";
        objectArray[47] = "F\u001f\u000b*7\u001dF\u001f\u001cv;\u0012\\T\u001ch;\u0007[%M0i";
        objectArray[48] = "o)K)\u001fto)\\u\u0013{ub\\k\u0013nr\u0013\b2E";
        objectArray[49] = "|\n\u0010U=n|\n\u0007\t1afA\u0007\u00171ta0SLf";
        objectArray[50] = "q9J\u0017\t\u001dq9]K\u0005\u0012kr]U\u0005\u0007l\u0003\u000f\bRM(";
        objectArray[51] = "-\u001c\u0016+\u0000\u0014-\u001c\u0001w\f\u001b7W\u0001i\f\u000e0&Q7Z";
        objectArray[52] = ";W`\u0005u)|Ske\u050fM;\u00030\u001ci,}\u0010n\u0003\u000f";
        objectArray[53] = "+\u001cz]\u00185!Kw]'#;X.G\\N.N?[Vr<^~@'ss^z@\u0019\u007f C*#";
        objectArray[54] = ",~Ya|6j4]mA\"xp\u0000f-\u0010/6Q=yG/n\u001c||6tk\u0005}A";
        objectArray[55] = "Rg$?Rp\u0015c/_\u01a3\u0014\u0011$\"9RyS6* (qTa/\"Rf\u001a'*_Kr\r1t2Z~\u001a1M<Nr\u0002a -Be\u0002X.9N}R5?5Y}k#)eSe\b)7\"\u0016\u0014\u0004$5gB(\u0010=4&(/\u0007\"$!D/\u000e)5_";
        objectArray[56] = "\u007f p9a\u0014~u~n\u001f\u001a.g{3s(y !d\"\u007fxwa=a\u0013x~j,\u001f";
        objectArray[57] = "\b6o#d^J$g:\u001eV\u001f6`\"rdHp1}#3\t.:>oP\u00030}{\u001eH\u0016p{4}B\b7>EeWH1q&oI\u000ft\u0000~rI\u001b4l~{B\nJ";
        objectArray[58] = "hy\u0013\u0003v@it\u0017D\u0015\u0015u)\u000eSBA-xV\u0003\u0015\u0014h<RU)\u0000q=\u0013";
        objectArray[59] = "?\u0011\u001b\u0007B\u001ad\u0014\u0002\u0006\u007f\u000eh\u000f\u0007\u001d\u0013<?H_BDk9H\f\u0017\u0001\u00008\u001d\u0002@\u007f";
        objectArray[60] = "S\r\u0003#Wx\u0015G\u0007/jg\u000b\u0012^/=0TO\u0005C[e\u0011\u0016Q2\u000ff\u001a\u0005";
        objectArray[61] = "+fFVm\u007f7zKL\u0012!3gRUn'5\nLNo\u007fuh\u0013F* O";
        objectArray[62] = "\u001d[A\u001bG\u001fZ_J{\u0440{K\u0018PCWG_\u0001Q\u0002=";
        objectArray[63] = "LJx\u0011O%U\u001bn\f26]\u0017p\u0004ea\u0007G-hQ>Z\u0013-\u0005@2M\u0013";
        objectArray[64] = "\u0011>7{'PV:<\u001b\u04904\u0015y`yb\u0005\u0019\u007fb ";
        objectArray[65] = "h}Cn`y=xD;Q\u01cfXw\u0018m#g\"(@?:\u0016";
        objectArray[66] = "5fF\u0000\u0007{aeM\u0013loiv]\u000e\u0000]41\u0007Plc=7CV\u0017ij:Ci\u00072ep\f\u0007\u001dn9l=";
        objectArray[67] = "55UCU\u0004,dC^(\u0017$h]V\u007f@~8\u0003:K\u001f#l\u0000WZ\u00134l";
        objectArray[68] = "J\u0019o/\ni@Nb/5wN\\26YE\u001a\u0018ho\u000e\u0012L\\*i_.XE+(5";
        objectArray[69] = "@5ky~fA |y\u0018jK0rstX\u0018q/%(\u000fA /kdqJ/k{\u0018j\u0019upib}W3u\u0014`3\u0019#iz\"jE!\u0012la}Iv(y\u007f~[Lkl(oA)j\u007fs\u007f&#nl e\u001a7wma\u000f\u001d h}fc\u001d)cl\u0018";
        objectArray[70] = "'3\u0018=d[ejD?\u001f[>bC>H\td6\u0017Rg\t``\\<%P<b";
        objectArray[71] = ",\u0017t:+3'\u00180*W(&\u0007)\";\u001auFw}iMvJ2x4sz\u0019/(W";
        objectArray[72] = "89\u0019[u<\u007f=\u0012;\u04f9Xa{\f\ne3>9MU\u000f";
        objectArray[73] = "fWSavO?J\u0007a\u001aXbR\u00029vj5\u001e^o*=b\u0016\u0010a%EdP\u0012$\u001a\u0000>U_=$\fmH\u000f^";
        objectArray[74] = ";\u001b[Dz>`\u001eBEG*l\u0005G^+\u0018;B\u001f\u0001\u007fO=I\u001aX62gIDHG";
        objectArray[75] = "\u0015sHkD8NvQjy,BmTq\u0015\u001e\u0015*\f.@I\u0013!\tw\b4I!Wgy";
        objectArray[76] = "\u0004\u0007$OA(\u0004\u0017sN'|\u0007\u0007u\u0013KN[D(D'p\u0013J*\u0018U)\u000e\u001e*tM'\u0001\u001f,\u0005Fp\bC\u0015";
        objectArray[77] = "O QrFV\b$Z\u0012\u01ab2K.C/_\fG}^\u007f";
        objectArray[78] = "\u001e\u0012XHs\u000b\u0012\u0014Z\u0011L_N\u0016\u0006M m\u001cPW\u0017p:\u0018\u0006\u001cC2V\u0018\u000f\u0017RL";
        objectArray[79] = "\u0015dI\u0015H2S.M\u0019u-M{\u0014\u0019\"z\u0013)Ku\u0005!\u001cj\u001c\u0014\u0005>\\&";
        objectArray[80] = "_2]Q\brXlOPebTqK4\tuArF\b\u001be\u0000i7\tTe\u0004i\t\u0005\u0007xT\n";
        objectArray[81] = "3LmR\u001b6q^eKa>$LbS\r\fs\n3\f][*Vd]X6;Zs]a8/Vk\r\f)#Ak4\u0002=/Y;Y\u001318Y\u0002\u000f\r! Nn\u000f\u0004*10";
        objectArray[82] = "\u0013pvUtV\u0013o6\u0019\u0018R\u000en&Nt`Z#z\u0010(7\u001dl$QjJ\u0000l\u007f\u0013\u0018";
        objectArray[83] = "\t\u000e\u001a\u00120]\u0005\u0007\u0019\u0015YK\r\u0001\u0004\f!^\r\u0005\u0004\u001c(7\u0018\u0014\u001aO3\u000b\f\r\u001b\u000eYL\u0013R\u0019\u0006:F\r\u0015\\w6K\u000fP\bK\"R\u000e\u0011b";
        objectArray[84] = "9PN\u0015l33\u0007C\u0015S-=\u0015\u0013\f?\u001fiQIUkH?\u0015\u000bS9t+\f\n\u0012S";
        objectArray[85] = "AA\u001bQRIH\u0000\u0017\u001d6\u0015T\u0001\u001c\tMxA\u0017\r\u0015GDS\u0007L\u000e6E\u001c\u0007H\u000e\bIO\u001a\u0018m";
        objectArray[86] = "X5r/|.\u001f1yO\u0538J\u001bl|/w'Qv}5";
        objectArray[87] = "x\u001eaFy\u0000!\u00035F\u0015\u0017|\u001b0\u001ey%(^nD)r|_\"F*\nz\u0019 \u0003\u0015\u001fj\u000e\"\u0016v\u001d~\u0004/y";
        objectArray[88] = "(rt@w\u001bwz1\u001fM\u001f!pu\u007f!\u00124xxC3\u0002uc\t";
        objectArray[89] = "\u0015\fb2\u0002p\u001e\u0003&\"~k\u001f\u001c?*\u0012YL]auB\u000e\b\u001c0+\u0004cJ\u000e82~s\u001c]?5\u001b\u007f\u0014\n:M\u0011r\nX5q\u0005k\u000b\u0019_\"\u0002vJ\nc6\u001bw\u000b`01\u00066\u0018\\$(\u0007wr[37\u0017p\u001e[:<\u0006\u000e";
        objectArray[90] = "`\u0015U\u0004\u001fq:\u0015\u000b\u0014ni1Y\b\u0002\u0002[f\u001fYTU\fgI\u0012\f\u0010`g@\u0019\u001dn";
        objectArray[91] = "8\u0003,;\u000e#$\u001f!!q}'\"')\rm\\Rs*L\u007fb^ 7\u001c\u001c";
        objectArray[92] = "7\u001e\u0006a~o=I\u000baAt7\\[T&x3'Tc9,4\u001b@z8m^";
        objectArray[93] = "f]<\u0000r\u00199Uy_H\u001bkT\u0007R8\u0007\u0002\u0012pDu\u0018<\u001e#Y%{";
        objectArray[94] = "Juk~Ge\rq`\u001e\u01e1\u0001J!;g[`\f2ex";
        objectArray[95] = "\u001c$4=2\u0000\u0005u\" O\u0013\ry<(\u0018DW)`D,\u001b\n}a)=\u0017\u001d}";
        objectArray[96] = "\u0018W\u0007\baQ^\u001d\u0003\u0004\\N@HZ\u0004\u000b\u0019\u001e\u001a\u0004h.BM[Y\u00125\u001c\u0010L";
        objectArray[97] = "/\\zP3\u0001,\u001c#]P\u00017J5d0\u00045NJ]k\b6MtP.\u0013-#)Y6\u0004tN8U!\u0004M@,Y9T Q N9m.E,Vi\u0000?I;VPP|Xw\\n\\/E'?m\\6\u001e)\u0001a\u000f+NJP,\u0015uIvD5\u00144#qS*\u00043OqZ!\u0015M";
        objectArray[98] = "g_\u0013\u0007sL\u007fN\u001b\u000b\u0018{Wk*\u001c`\u0018|LG\u0004q\u0010p";
        objectArray[99] = "M'j\u001eyV\u000f5b\u0007\u0003^Z'e\u001fol\ra4@8;\f7\u007f\u0011}W\f>t\u0000\u0003";
        objectArray[100] = "\\}\u0013Q?;\b~\u0018BT/\u0000m\b_8\u001d]*R\u0000T#T,\u0016\u0007/)\u0003!\u00168=3\\.\u0004Jd.\b.h";
        objectArray[101] = "}6|7?\\waq7\u0000Bys!.lp-7yx;'~1*-9Vuf#q\u0000N-2?v{Dz??I";
        objectArray[102] = "@\u001b0N\bJ]\u001bk\fzRS\u00192Q\u0016`\u0001\\k\u000bD7NU>O\u0007JW\u0004(Rz";
        objectArray[103] = "Z&:[\u0016X\u001d\"1;\u0400<\u0007u=Q\u0013\u0003\u001bi0K";
        objectArray[104] = "Y[{tzmEGvn\u0005;Q[\u0015rn*EF)`~k^7(/~o^\t$|c?=";
        objectArray[105] = "\u001allYP\u001c]hg9\u0388xG?kSUG[#fI*";
        objectArray[106] = "j\u0010Im\u0012t,\u0003\u0017rtp>\u0007\u0010s\u0018Bl@H,N\u0015h\u0017\n}\nyh\u001e\u0001lt";
        objectArray[107] = "im\u00144\u000f3q|\u001c8d1yiw\u001d.^{iUj\u000ebopT+d";
        objectArray[108] = "{\u001b\nT~\u0004=Q\u000eXC\u0010/\u0015SS/\"{T\u000f\rC\u0004\u007fYHZ(N+X\\4";
        objectArray[109] = "(\u0003Y_)F(\u0013\u000e^O\u0019'\u0012\f\b\u0018N~@W\\O\u0018$\u000f\u0011[wN7\u001c\u0018";
        objectArray[110] = "i|hRtR.xc2\u023169z<L1M3-1L";
        objectArray[111] = "\u001cXw])'Z\u0012sQ\u00143HV.Zx\u0001\u001a\u0010q\u0005/VW\u00142Al3O\u0010w@\u0014";
        objectArray[112] = "\u001b\\Cg\u000e\"\f\u0012\u0005bs=\u0013\u001f\u001ab\u001f\u000fARD=seO\u0018GfMi\u001c\u0005\u0017\u0005";
        objectArray[113] = "d&rn]\u0018\"lvb`\f0(+i\f>cip>^i;-2c\u0006\u0000:8%c`";
        objectArray[114] = "\u0011\u001c\rH\npS\u000e\u0005Qpx\u0006\u001c\u0002I\u001cJQZS\u0016A\u001dP\f\u0018G\u000eqP\u0005\u0013Vp";
        objectArray[115] = "\u0015Ck.HcL^?.$t\u0011F:vHFF\u0004`(\u0014\u0011\u001d\u0004gq\u001b \u0007E=~$xE\u0007$._r\u0012\n$\u0011F*\u0019A4/Ko\u0002ZZ";
        objectArray[116] = "W\u000fnI\\ \u0010\u000be)ODPTc[M>UKiN&z\nTuB\\\u007f\u0015^`)";
        objectArray[117] = "\u001b\u0015H\u000fj.\u0012TDC\u000eq\u0016EB_Y&M\u0015\u0018\u0002\u000esJF\u001aW?z\u000bJV";
        objectArray[118] = "\u0004:X5ukUeW+\u0017aP^\u0007=.d\u0006/Aw*h";
        Object[] objectArray2 = objectArray;
        objectArray[119] = "\u0007|E,\"U\r+H,\u001dK\u00039\u00185qyW}Bl!.\u00019\u0000jw\u0012\u0015 \u0001+\u001d";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$44.a(l, l2);
            object = g[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$44.g[n] = clazz = Class.forName(h[n]);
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
        Field field = Rusherhack$44.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$44.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$44.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            String string = h[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$44.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$44.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$44.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$44.g[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$44.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$44.g[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$44.b(1356148343290808L, 0L);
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
        Method method = Rusherhack$44.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$44.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$44.a(l, l2);
        Object object = g[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = h[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$44.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$44.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$44.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$44.g[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$44.b(1356148343290808L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$44.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$44.g[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$44.b(1356148343290808L, 0L);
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
            if (c == 'X' || c == 'z' || c == '\u00e3' || c == 'm') {
                field = Rusherhack$44.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'X' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'z' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e3' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$44.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 's' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$44.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$44" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$44.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

