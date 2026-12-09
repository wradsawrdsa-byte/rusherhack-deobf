/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import net.minecraft.class_151;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl2;
import org.rusherhack.client.impl.render.RenderImpl4;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RenderImpl3 {
    private final HashSet<class_238> field85;
    private final ArrayList<RenderImpl4> field517;
    private final HashSet<RenderImpl2> field307;
    private static String[] Y;
    private static final long a;
    private static final Object[] b;
    private static final String[] c;

    public void method41(RenderImpl3 ... c_1DE792Array) {
        block4: {
            int n;
            long l = a ^ 0x7C45793F4EACL;
            RenderImpl3 c_1DE792 = this;
            int n2 = c_1DE792Array.length;
            String[] stringArray = RenderImpl3.field48();
            int n3 = n = 3 & 4;
            while (n3 < n2) {
                RenderImpl3 c_1DE7922 = c_1DE792Array[n];
                try {
                    ++n;
                    c_1DE792.field85.addAll((Collection<class_238>)c_1DE7922.field85);
                    if (stringArray == null) {
                        n3 = n;
                        continue;
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw RenderImpl3.a(class_1512);
                }
            }
            c_1DE792.field518();
        }
    }

    public void field387() {
        long l = a ^ 0x7F177D47D9L;
        RenderImpl3 c_1DE792 = this;
        c_1DE792.field307.clear();
        c_1DE792.field85.clear();
        c_1DE792.field517.clear();
    }

    private void field261(class_238 class_2384, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        block40: {
            boolean bl7;
            String[] stringArray;
            double d;
            double d2;
            double d3;
            double d4;
            double d5;
            RenderImpl3 c_1DE792;
            block38: {
                block39: {
                    double d6;
                    block36: {
                        block37: {
                            block34: {
                                boolean bl8;
                                block35: {
                                    block32: {
                                        block33: {
                                            block30: {
                                                block31: {
                                                    long l = a ^ 0x221D36718D56L;
                                                    bl8 = bl6;
                                                    c_1DE792 = this;
                                                    class_238 class_2385 = class_2384;
                                                    d5 = class_2385.field_1323;
                                                    d6 = class_2385.field_1322;
                                                    d4 = class_2385.field_1321;
                                                    d3 = class_2385.field_1320;
                                                    d2 = class_2385.field_1325;
                                                    d = class_2385.field_1324;
                                                    stringArray = RenderImpl3.field48();
                                                    try {
                                                        try {
                                                            bl7 = bl3;
                                                            if (stringArray != null) break block30;
                                                            if (bl7) {
                                                            }
                                                            break block31;
                                                        }
                                                        catch (class_151 class_1512) {
                                                            throw RenderImpl3.a(class_1512);
                                                        }
                                                        c_1DE792.field307.add(new RenderImpl2(new class_243(d5, d6, d4), new class_243(d3, d6, d4), new class_243(d5, d2, d4), new class_243(d3, d2, d4), class_2350.field_11043));
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw RenderImpl3.a(class_1513);
                                                    }
                                                }
                                                bl7 = bl4;
                                            }
                                            try {
                                                try {
                                                    if (stringArray != null) break block32;
                                                    if (bl7) {
                                                    }
                                                    break block33;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw RenderImpl3.a(class_1514);
                                                }
                                                c_1DE792.field307.add(new RenderImpl2(new class_243(d5, d6, d), new class_243(d3, d6, d), new class_243(d5, d2, d), new class_243(d3, d2, d), class_2350.field_11035));
                                            }
                                            catch (class_151 class_1515) {
                                                throw RenderImpl3.a(class_1515);
                                            }
                                        }
                                        bl7 = bl5;
                                    }
                                    try {
                                        try {
                                            if (stringArray != null) break block34;
                                            if (bl7) {
                                            }
                                            break block35;
                                        }
                                        catch (class_151 class_1516) {
                                            throw RenderImpl3.a(class_1516);
                                        }
                                        c_1DE792.field307.add(new RenderImpl2(new class_243(d5, d6, d4), new class_243(d5, d6, d), new class_243(d5, d2, d4), new class_243(d5, d2, d), class_2350.field_11039));
                                    }
                                    catch (class_151 class_1517) {
                                        throw RenderImpl3.a(class_1517);
                                    }
                                }
                                bl7 = bl8;
                            }
                            try {
                                try {
                                    if (stringArray != null) break block36;
                                    if (bl7) {
                                    }
                                    break block37;
                                }
                                catch (class_151 class_1518) {
                                    throw RenderImpl3.a(class_1518);
                                }
                                c_1DE792.field307.add(new RenderImpl2(new class_243(d3, d6, d4), new class_243(d3, d6, d), new class_243(d3, d2, d4), new class_243(d3, d2, d), class_2350.field_11034));
                            }
                            catch (class_151 class_1519) {
                                throw RenderImpl3.a(class_1519);
                            }
                        }
                        bl7 = bl2;
                    }
                    try {
                        try {
                            if (stringArray != null) break block38;
                            if (bl7) {
                            }
                            break block39;
                        }
                        catch (class_151 class_15110) {
                            throw RenderImpl3.a(class_15110);
                        }
                        c_1DE792.field307.add(new RenderImpl2(new class_243(d5, d6, d4), new class_243(d3, d6, d4), new class_243(d5, d6, d), new class_243(d3, d6, d), class_2350.field_11033));
                    }
                    catch (class_151 class_15111) {
                        throw RenderImpl3.a(class_15111);
                    }
                }
                bl7 = bl;
            }
            try {
                try {
                    if (stringArray == null && bl7) {
                    }
                    break block40;
                }
                catch (class_151 class_15112) {
                    throw RenderImpl3.a(class_15112);
                }
                bl7 = c_1DE792.field307.add(new RenderImpl2(new class_243(d5, d2, d4), new class_243(d3, d2, d4), new class_243(d5, d2, d), new class_243(d3, d2, d), class_2350.field_11036));
            }
            catch (class_151 class_15113) {
                throw RenderImpl3.a(class_15113);
            }
        }
    }

// [decompilation] body replaced: obfuscated control flow
    private /* synthetic */ void lambda$merge$0(class_238 var1_1) {
        block16: {
            var2_2 = RenderImpl3.a ^ 19308739201147L;
            var5_3 = this;
            var14_4 = 3 ^ 3;
            var6_5 = 3 >> 2;
            var7_6 = 3 & 4;
            var8_7 = 3 >> 2;
            var9_8 = 3 & 4;
            var10_9 = 2 & 5;
            var11_10 = RenderImpl3.a("$", (long)8458855435978882371L, (long)var2_2);
            var12_11 = ((CallSite)var11_10).length;
            var4_12 = RenderImpl3.a("$", (long)8458341161302021525L, (long)var2_2);
            v0 /* !! */  = var13_13 = 2 & 5;
            while (v0 /* !! */  < var12_11) {
                block19: {
                    block17: {
                        block18: {
                            var15_14 = RenderImpl3.a("\u00c3", (Object)var1_1, (double)((double)RenderImpl3.a("\u00c3", (Object)this, (long)8461805588896040776L, (long)var2_2)), (double)((double)RenderImpl3.a("\u00c3", (Object)this, (long)8461656129824490773L, (long)var2_2)), (double)((double)RenderImpl3.a("\u00c3", (Object)this, (long)8461536977781428993L, (long)var2_2)), (long)8461179747623773868L, (long)var2_2);
                            try {
                                try {
                                    v1 = var5_3;
                                    if (var4_12 != null) break block16;
                                    v0 /* !! */  = (int)RenderImpl3.a("\u00c3", (Object)RenderImpl3.a("f", (Object)v1, (long)8462156494994099333L, (long)var2_2), (Object)var15_14, (long)8461457733592631840L, (long)var2_2);
                                    if (var4_12 != null) break block17;
                                }
                                catch (class_151 v2) {
                                    throw (Throwable)RenderImpl3.a("$", (Object)v2, (long)8462009375529447048L, (long)var2_2);
                                }
                                if (v0 /* !! */  == 0) break block18;
                                break block19;
                            }
                            catch (class_151 v3) {
                                throw (Throwable)RenderImpl3.a("$", (Object)v3, (long)8462009375529447048L, (long)var2_2);
                            }
                        }
                        v0 /* !! */  = (int)RenderImpl3.a("\u00c7", (long)8460655869117493043L, (long)var2_2)[RenderImpl3.a("\u00c3", (Object)this, (long)8460279539852976832L, (long)var2_2)];
                    }
                    try {
                        if (var4_12 != null) continue;
                    }
                    catch (class_151 v4) {
                        throw (Throwable)RenderImpl3.a("$", (Object)v4, (long)8462009375529447048L, (long)var2_2);
                    }
                    {
                    }
lbl1000:
                    // 2 sources

                    switch (0) { // [decompilation] switch selector lost
                        case 1: {
                            if (false) {}
                            var14_4 = true;
                            if (var4_12 == null) break;
                        }
                        // 2 sources

                        case 2: {
                            var6_5 = true;
                            if (var4_12 == null) break;
                        }
                        // 2 sources

                        case 3: {
                            var7_6 = true;
                            if (var4_12 == null) break;
                        }
                        // 2 sources

                        case 4: {
                            var8_7 = true;
                            if (var4_12 == null) break;
                        }
                        // 2 sources

                        case 5: {
                            var9_8 = true;
                            break;
                        }
                        // 1 sources

                        case 6: {
                            var10_9 = true;
                        }
                    }
                }
                v0 /* !! */  = ++var13_13;
            }
            v1 = var5_3;
        }
        v5 = var1_1;
        RenderImpl3.a("\u00c3", (Object)var5_3, (Object)v5, (boolean)var14_4, (boolean)var6_5, (boolean)var7_6, (boolean)var8_7, (boolean)var9_8, (boolean)var10_9, (long)8461710089514953122L, (long)var2_2);
        RenderImpl3.a("\u00c3", (Object)v1, (Object)v5, (boolean)var14_4, (boolean)var6_5, (boolean)var7_6, (boolean)var8_7, (boolean)var9_8, (boolean)var10_9, (long)8457990146648240119L, (long)var2_2);
    }

    public Iterable<RenderImpl4> field612() {

        throw new UnsupportedOperationException("decompiled body unavailable (obfuscated control flow)");
    }
    public void field246(class_238 object) {
        long l = a ^ 0x452968FD498EL;
        RenderImpl3 c_1DE792 = object2;
        Object object2 = object;
        object = c_1DE792;
        ((RenderImpl3)object).field85.add((class_238)object2);
    }

    public Iterable<RenderImpl2> field487() {
        long l = a ^ 0x57EDF6D9C9F4L;
        return this.field307;
    }

    public RenderImpl3() {
        RenderImpl3 c_1DE792 = this;
        this.field85 = new HashSet();
        RenderImpl3 c_1DE7922 = this;
        c_1DE792.field307 = new HashSet();
        RenderImpl3 c_1DE7923 = this;
        this.field517 = new ArrayList();
    }

    public void field454(class_238 object) {
        long l = a ^ 0x3407C384376FL;
        RenderImpl3 c_1DE792 = object2;
        Object object2 = object;
        object = c_1DE792;
        ((RenderImpl3)object).field85.remove(object2);
    }

    public void field518() {
        long l = a ^ 0x4796F21675BBL;
        this.field85.forEach(this::lambda$merge$0);
    }

    public static String field201(String string) {
        long l = a ^ 0x491B7FE4E1AAL;
        String string2 = string;
        int n = string2.length();
        int n2 = n - (5 >> 2);
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 4 << (3 & 5);
        int unused0 = 4 << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 3 ^ 5;
        try {
            while (true) {
                try {
                    if (n4 < 0) break;
                    int n6 = n2--;
                    cArray[n6] = (char)(string2.charAt(n6) ^ n5);
                    if (n2 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw RenderImpl3.a(class_1512);
                }
                int n7 = n2--;
                cArray[n7] = (char)(string2.charAt(n7) ^ n3);
                n4 = n2;
            }
        }
        catch (class_151 class_1513) {
            throw RenderImpl3.a(class_1513);
        }
        return new String(cArray);
    }

    public void field394(class_238 class_2384, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        block134: {
            boolean bl7;
            block136: {
                block135: {
                    String[] stringArray;
                    block133: {
                        boolean bl8;
                        double d;
                        double d2;
                        double d3;
                        double d4;
                        RenderImpl3 c_1DE792;
                        block132: {
                            block130: {
                                block131: {
                                    double d5;
                                    block128: {
                                        block129: {
                                            boolean bl9;
                                            block126: {
                                                block127: {
                                                    block124: {
                                                        block125: {
                                                            double d6;
                                                            block122: {
                                                                block123: {
                                                                    block120: {
                                                                        block121: {
                                                                            block118: {
                                                                                block119: {
                                                                                    block116: {
                                                                                        block117: {
                                                                                            block114: {
                                                                                                block115: {
                                                                                                    block112: {
                                                                                                        block113: {
                                                                                                            block110: {
                                                                                                                block111: {
                                                                                                                    long l = a ^ 0x6BBF949EDD0BL;
                                                                                                                    bl9 = bl6;
                                                                                                                    c_1DE792 = this;
                                                                                                                    class_238 class_2385 = class_2384;
                                                                                                                    d4 = class_2385.field_1323;
                                                                                                                    d3 = class_2385.field_1322;
                                                                                                                    d5 = class_2385.field_1321;
                                                                                                                    d2 = class_2385.field_1320;
                                                                                                                    d6 = class_2385.field_1325;
                                                                                                                    d = class_2385.field_1324;
                                                                                                                    stringArray = RenderImpl3.field48();
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    bl8 = bl;
                                                                                                                                    if (stringArray != null) break block110;
                                                                                                                                    if (!bl8) break block111;
                                                                                                                                }
                                                                                                                                catch (class_151 class_1512) {
                                                                                                                                    throw RenderImpl3.a(class_1512);
                                                                                                                                }
                                                                                                                                bl8 = bl3;
                                                                                                                                if (stringArray != null) break block110;
                                                                                                                            }
                                                                                                                            catch (class_151 class_1513) {
                                                                                                                                throw RenderImpl3.a(class_1513);
                                                                                                                            }
                                                                                                                            if (bl8) {
                                                                                                                            }
                                                                                                                            break block111;
                                                                                                                        }
                                                                                                                        catch (class_151 class_1514) {
                                                                                                                            throw RenderImpl3.a(class_1514);
                                                                                                                        }
                                                                                                                        class_2350[] class_2350Array = new class_2350[2];
                                                                                                                        class_2350Array[3 & 4] = class_2350.field_11036;
                                                                                                                        class_2350Array[4 ^ 5] = class_2350.field_11043;
                                                                                                                        c_1DE792.field517.add(new RenderImpl4(new class_243(d4, d6, d5), new class_243(d2, d6, d5), class_2350Array));
                                                                                                                    }
                                                                                                                    catch (class_151 class_1515) {
                                                                                                                        throw RenderImpl3.a(class_1515);
                                                                                                                    }
                                                                                                                }
                                                                                                                bl8 = bl;
                                                                                                            }
                                                                                                            try {
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            if (stringArray != null) break block112;
                                                                                                                            if (!bl8) break block113;
                                                                                                                        }
                                                                                                                        catch (class_151 class_1516) {
                                                                                                                            throw RenderImpl3.a(class_1516);
                                                                                                                        }
                                                                                                                        bl8 = bl4;
                                                                                                                        if (stringArray != null) break block112;
                                                                                                                    }
                                                                                                                    catch (class_151 class_1517) {
                                                                                                                        throw RenderImpl3.a(class_1517);
                                                                                                                    }
                                                                                                                    if (bl8) {
                                                                                                                    }
                                                                                                                    break block113;
                                                                                                                }
                                                                                                                catch (class_151 class_1518) {
                                                                                                                    throw RenderImpl3.a(class_1518);
                                                                                                                }
                                                                                                                class_2350[] class_2350Array = new class_2350[2];
                                                                                                                class_2350Array[2 & 5] = class_2350.field_11036;
                                                                                                                class_2350Array[2 ^ 3] = class_2350.field_11035;
                                                                                                                c_1DE792.field517.add(new RenderImpl4(new class_243(d4, d6, d), new class_243(d2, d6, d), class_2350Array));
                                                                                                            }
                                                                                                            catch (class_151 class_1519) {
                                                                                                                throw RenderImpl3.a(class_1519);
                                                                                                            }
                                                                                                        }
                                                                                                        bl8 = bl;
                                                                                                    }
                                                                                                    try {
                                                                                                        try {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    if (stringArray != null) break block114;
                                                                                                                    if (!bl8) break block115;
                                                                                                                }
                                                                                                                catch (class_151 class_15110) {
                                                                                                                    throw RenderImpl3.a(class_15110);
                                                                                                                }
                                                                                                                bl8 = bl5;
                                                                                                                if (stringArray != null) break block114;
                                                                                                            }
                                                                                                            catch (class_151 class_15111) {
                                                                                                                throw RenderImpl3.a(class_15111);
                                                                                                            }
                                                                                                            if (bl8) {
                                                                                                            }
                                                                                                            break block115;
                                                                                                        }
                                                                                                        catch (class_151 class_15112) {
                                                                                                            throw RenderImpl3.a(class_15112);
                                                                                                        }
                                                                                                        class_2350[] class_2350Array = new class_2350[2];
                                                                                                        class_2350Array[3 ^ 3] = class_2350.field_11036;
                                                                                                        class_2350Array[2 ^ 3] = class_2350.field_11039;
                                                                                                        c_1DE792.field517.add(new RenderImpl4(new class_243(d4, d6, d5), new class_243(d4, d6, d), class_2350Array));
                                                                                                    }
                                                                                                    catch (class_151 class_15113) {
                                                                                                        throw RenderImpl3.a(class_15113);
                                                                                                    }
                                                                                                }
                                                                                                bl8 = bl;
                                                                                            }
                                                                                            try {
                                                                                                try {
                                                                                                    try {
                                                                                                        try {
                                                                                                            if (stringArray != null) break block116;
                                                                                                            if (!bl8) break block117;
                                                                                                        }
                                                                                                        catch (class_151 class_15114) {
                                                                                                            throw RenderImpl3.a(class_15114);
                                                                                                        }
                                                                                                        bl8 = bl9;
                                                                                                        if (stringArray != null) break block116;
                                                                                                    }
                                                                                                    catch (class_151 class_15115) {
                                                                                                        throw RenderImpl3.a(class_15115);
                                                                                                    }
                                                                                                    if (bl8) {
                                                                                                    }
                                                                                                    break block117;
                                                                                                }
                                                                                                catch (class_151 class_15116) {
                                                                                                    throw RenderImpl3.a(class_15116);
                                                                                                }
                                                                                                class_2350[] class_2350Array = new class_2350[2];
                                                                                                class_2350Array[3 ^ 3] = class_2350.field_11036;
                                                                                                class_2350Array[2 ^ 3] = class_2350.field_11034;
                                                                                                c_1DE792.field517.add(new RenderImpl4(new class_243(d2, d6, d5), new class_243(d2, d6, d), class_2350Array));
                                                                                            }
                                                                                            catch (class_151 class_15117) {
                                                                                                throw RenderImpl3.a(class_15117);
                                                                                            }
                                                                                        }
                                                                                        bl8 = bl9;
                                                                                    }
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                try {
                                                                                                    if (stringArray != null) break block118;
                                                                                                    if (!bl8) break block119;
                                                                                                }
                                                                                                catch (class_151 class_15118) {
                                                                                                    throw RenderImpl3.a(class_15118);
                                                                                                }
                                                                                                bl8 = bl3;
                                                                                                if (stringArray != null) break block118;
                                                                                            }
                                                                                            catch (class_151 class_15119) {
                                                                                                throw RenderImpl3.a(class_15119);
                                                                                            }
                                                                                            if (bl8) {
                                                                                            }
                                                                                            break block119;
                                                                                        }
                                                                                        catch (class_151 class_15120) {
                                                                                            throw RenderImpl3.a(class_15120);
                                                                                        }
                                                                                        class_2350[] class_2350Array = new class_2350[2];
                                                                                        class_2350Array[3 ^ 3] = class_2350.field_11034;
                                                                                        class_2350Array[4 ^ 5] = class_2350.field_11043;
                                                                                        c_1DE792.field517.add(new RenderImpl4(new class_243(d2, d3, d5), new class_243(d2, d6, d5), class_2350Array));
                                                                                    }
                                                                                    catch (class_151 class_15121) {
                                                                                        throw RenderImpl3.a(class_15121);
                                                                                    }
                                                                                }
                                                                                bl8 = bl3;
                                                                            }
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            if (stringArray != null) break block120;
                                                                                            if (!bl8) break block121;
                                                                                        }
                                                                                        catch (class_151 class_15122) {
                                                                                            throw RenderImpl3.a(class_15122);
                                                                                        }
                                                                                        bl8 = bl5;
                                                                                        if (stringArray != null) break block120;
                                                                                    }
                                                                                    catch (class_151 class_15123) {
                                                                                        throw RenderImpl3.a(class_15123);
                                                                                    }
                                                                                    if (bl8) {
                                                                                    }
                                                                                    break block121;
                                                                                }
                                                                                catch (class_151 class_15124) {
                                                                                    throw RenderImpl3.a(class_15124);
                                                                                }
                                                                                class_2350[] class_2350Array = new class_2350[2];
                                                                                class_2350Array[3 & 4] = class_2350.field_11043;
                                                                                class_2350Array[5 >> 2] = class_2350.field_11039;
                                                                                c_1DE792.field517.add(new RenderImpl4(new class_243(d4, d3, d5), new class_243(d4, d6, d5), class_2350Array));
                                                                            }
                                                                            catch (class_151 class_15125) {
                                                                                throw RenderImpl3.a(class_15125);
                                                                            }
                                                                        }
                                                                        bl8 = bl5;
                                                                    }
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    if (stringArray != null) break block122;
                                                                                    if (!bl8) break block123;
                                                                                }
                                                                                catch (class_151 class_15126) {
                                                                                    throw RenderImpl3.a(class_15126);
                                                                                }
                                                                                bl8 = bl4;
                                                                                if (stringArray != null) break block122;
                                                                            }
                                                                            catch (class_151 class_15127) {
                                                                                throw RenderImpl3.a(class_15127);
                                                                            }
                                                                            if (bl8) {
                                                                            }
                                                                            break block123;
                                                                        }
                                                                        catch (class_151 class_15128) {
                                                                            throw RenderImpl3.a(class_15128);
                                                                        }
                                                                        class_2350[] class_2350Array = new class_2350[2];
                                                                        class_2350Array[3 & 4] = class_2350.field_11039;
                                                                        class_2350Array[2 ^ 3] = class_2350.field_11035;
                                                                        c_1DE792.field517.add(new RenderImpl4(new class_243(d4, d3, d), new class_243(d4, d6, d), class_2350Array));
                                                                    }
                                                                    catch (class_151 class_15129) {
                                                                        throw RenderImpl3.a(class_15129);
                                                                    }
                                                                }
                                                                bl8 = bl4;
                                                            }
                                                            try {
                                                                try {
                                                                    try {
                                                                        try {
                                                                            if (stringArray != null) break block124;
                                                                            if (!bl8) break block125;
                                                                        }
                                                                        catch (class_151 class_15130) {
                                                                            throw RenderImpl3.a(class_15130);
                                                                        }
                                                                        bl8 = bl9;
                                                                        if (stringArray != null) break block124;
                                                                    }
                                                                    catch (class_151 class_15131) {
                                                                        throw RenderImpl3.a(class_15131);
                                                                    }
                                                                    if (bl8) {
                                                                    }
                                                                    break block125;
                                                                }
                                                                catch (class_151 class_15132) {
                                                                    throw RenderImpl3.a(class_15132);
                                                                }
                                                                class_2350[] class_2350Array = new class_2350[2];
                                                                class_2350Array[3 ^ 3] = class_2350.field_11035;
                                                                class_2350Array[5 >> 2] = class_2350.field_11034;
                                                                c_1DE792.field517.add(new RenderImpl4(new class_243(d2, d3, d), new class_243(d2, d6, d), class_2350Array));
                                                            }
                                                            catch (class_151 class_15133) {
                                                                throw RenderImpl3.a(class_15133);
                                                            }
                                                        }
                                                        bl8 = bl2;
                                                    }
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (stringArray != null) break block126;
                                                                    if (!bl8) break block127;
                                                                }
                                                                catch (class_151 class_15134) {
                                                                    throw RenderImpl3.a(class_15134);
                                                                }
                                                                bl8 = bl5;
                                                                if (stringArray != null) break block126;
                                                            }
                                                            catch (class_151 class_15135) {
                                                                throw RenderImpl3.a(class_15135);
                                                            }
                                                            if (bl8) {
                                                            }
                                                            break block127;
                                                        }
                                                        catch (class_151 class_15136) {
                                                            throw RenderImpl3.a(class_15136);
                                                        }
                                                        class_2350[] class_2350Array = new class_2350[2];
                                                        class_2350Array[2 & 5] = class_2350.field_11033;
                                                        class_2350Array[3 & 5] = class_2350.field_11039;
                                                        c_1DE792.field517.add(new RenderImpl4(new class_243(d4, d3, d5), new class_243(d4, d3, d), class_2350Array));
                                                    }
                                                    catch (class_151 class_15137) {
                                                        throw RenderImpl3.a(class_15137);
                                                    }
                                                }
                                                bl8 = bl2;
                                            }
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            if (stringArray != null) break block128;
                                                            if (!bl8) break block129;
                                                        }
                                                        catch (class_151 class_15138) {
                                                            throw RenderImpl3.a(class_15138);
                                                        }
                                                        bl8 = bl9;
                                                        if (stringArray != null) break block128;
                                                    }
                                                    catch (class_151 class_15139) {
                                                        throw RenderImpl3.a(class_15139);
                                                    }
                                                    if (bl8) {
                                                    }
                                                    break block129;
                                                }
                                                catch (class_151 class_15140) {
                                                    throw RenderImpl3.a(class_15140);
                                                }
                                                class_2350[] class_2350Array = new class_2350[2];
                                                class_2350Array[2 & 5] = class_2350.field_11033;
                                                class_2350Array[3 & 5] = class_2350.field_11034;
                                                c_1DE792.field517.add(new RenderImpl4(new class_243(d2, d3, d5), new class_243(d2, d3, d), class_2350Array));
                                            }
                                            catch (class_151 class_15141) {
                                                throw RenderImpl3.a(class_15141);
                                            }
                                        }
                                        bl8 = bl2;
                                    }
                                    try {
                                        try {
                                            try {
                                                try {
                                                    if (stringArray != null) break block130;
                                                    if (!bl8) break block131;
                                                }
                                                catch (class_151 class_15142) {
                                                    throw RenderImpl3.a(class_15142);
                                                }
                                                bl8 = bl3;
                                                if (stringArray != null) break block130;
                                            }
                                            catch (class_151 class_15143) {
                                                throw RenderImpl3.a(class_15143);
                                            }
                                            if (bl8) {
                                            }
                                            break block131;
                                        }
                                        catch (class_151 class_15144) {
                                            throw RenderImpl3.a(class_15144);
                                        }
                                        class_2350[] class_2350Array = new class_2350[2];
                                        class_2350Array[3 >> 2] = class_2350.field_11033;
                                        class_2350Array[3 & 5] = class_2350.field_11043;
                                        c_1DE792.field517.add(new RenderImpl4(new class_243(d4, d3, d5), new class_243(d2, d3, d5), class_2350Array));
                                    }
                                    catch (class_151 class_15145) {
                                        throw RenderImpl3.a(class_15145);
                                    }
                                }
                                bl8 = bl2;
                            }
                            try {
                                if (stringArray != null) break block132;
                                if (!bl8) break block133;
                            }
                            catch (class_151 class_15146) {
                                throw RenderImpl3.a(class_15146);
                            }
                            bl8 = bl4;
                        }
                        try {
                            try {
                                if (stringArray == null && bl8) {
                                }
                                break block133;
                            }
                            catch (class_151 class_15147) {
                                throw RenderImpl3.a(class_15147);
                            }
                            class_2350[] class_2350Array = new class_2350[2];
                            class_2350Array[3 >> 2] = class_2350.field_11033;
                            class_2350Array[3 >> 1] = class_2350.field_11035;
                            bl8 = c_1DE792.field517.add(new RenderImpl4(new class_243(d4, d3, d), new class_243(d2, d3, d), class_2350Array));
                        }
                        catch (class_151 class_15148) {
                            throw RenderImpl3.a(class_15148);
                        }
                    }
                    try {
                        try {
                            if (stringArray == null) break block134;
                            if (!Setting.string87()) break block135;
                        }
                        catch (class_151 class_15149) {
                            throw RenderImpl3.a(class_15149);
                        }
                        bl7 = false;
                        break block136;
                    }
                    catch (class_151 class_15150) {
                        throw RenderImpl3.a(class_15150);
                    }
                }
                bl7 = true;
            }
            Setting.field206(bl7);
        }
    }

    public static void invoke3(String[] stringArray) {
        Y = stringArray;
    }

    public static String[] field48() {
        return Y;
    }

    static {
        a = RusherhackImpl47.a(-1618621489839370974L, 774556622507381967L, MethodHandles.lookup().lookupClass()).a(152264789660593L);
        long l = a ^ 0x7D005AA31182L;
        b = new Object[61];
        c = new String[61];
        RenderImpl3.a();
        if (RenderImpl3.field48() != null) {
            RenderImpl3.a("$", (Object)new String[3], (long)-1400485249299453945L, (long)l);
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 18;
            case 1 -> 21;
            case 2 -> 1;
            case 3 -> 8;
            case 4 -> 57;
            case 5 -> 0;
            case 6 -> 4;
            case 7 -> 33;
            case 8 -> 30;
            case 9 -> 14;
            case 10 -> 40;
            case 11 -> 19;
            case 12 -> 44;
            case 13 -> 35;
            case 14 -> 3;
            case 15 -> 52;
            case 16 -> 47;
            case 17 -> 15;
            case 18 -> 22;
            case 19 -> 42;
            case 20 -> 54;
            case 21 -> 6;
            case 22 -> 5;
            case 23 -> 11;
            case 24 -> 26;
            case 25 -> 31;
            case 26 -> 29;
            case 27 -> 24;
            case 28 -> 23;
            case 29 -> 46;
            case 30 -> 12;
            case 31 -> 50;
            case 32 -> 36;
            case 33 -> 55;
            case 34 -> 45;
            case 35 -> 17;
            case 36 -> 10;
            case 37 -> 48;
            case 38 -> 53;
            case 39 -> 13;
            case 40 -> 63;
            case 41 -> 16;
            case 42 -> 39;
            case 43 -> 7;
            case 44 -> 28;
            case 45 -> 25;
            case 46 -> 9;
            case 47 -> 27;
            case 48 -> 32;
            case 49 -> 51;
            case 50 -> 20;
            case 51 -> 61;
            case 52 -> 59;
            case 53 -> 62;
            case 54 -> 60;
            case 55 -> 58;
            case 56 -> 49;
            case 57 -> 56;
            case 58 -> 2;
            case 59 -> 38;
            case 60 -> 34;
            case 61 -> 41;
            case 62 -> 43;
            default -> 37;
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
        RenderImpl3.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "\u001bC\f9k6\u0007Y\u000eeq\"\u0017ZEtu*\u0011_\u001f9p.\u0004]Ee|-\u0010T\u00199\u0538";
        objectArray[1] = "\u0018w!2\\B\u0006\u007f;}:V\u0001~\u00046\u0006";
        objectArray[2] = ")5Ag]-7=[(2*15NJ\u001a+7";
        objectArray[3] = Void.TYPE;
        RenderImpl3.c[3] = "java/lang/Void";
        objectArray[4] = "Li\u001a`\u001c6Gf\u000b/}8Lm\u000fu";
        objectArray[5] = Boolean.TYPE;
        RenderImpl3.c[5] = "java/lang/Boolean";
        objectArray[6] = "\u001b~$gL7\u001b~3;@8\u000153%@-\u0006Dbz\u0019";
        objectArray[7] = Double.TYPE;
        RenderImpl3.c[7] = "java/lang/Double";
        objectArray[8] = "N}?:*\u0007N}(f&\bT6(x&\u001dSGy'r^";
        objectArray[9] = "\u0010,\u0015b\u0012e\u0010,\u0002>\u001ej\ng\u0002 \u001e\u007f\r\u0016PyN";
        objectArray[10] = "\b\u0010a\u001e\u0001/\u0014\ncB\u001b;\u0004\t(S\u001c(\u0002LuU\u0007.\u000e\fa\u001e ?\u0013\u0016o^\u0014";
        objectArray[11] = "\u0016):_\u0002\u001cc\t1P\u0013S\u001e\u0011\"W\u001a\u001av";
        objectArray[12] = "\u0002k'\u0010,\u0001\u001cc=_A\u001b\u0004f4\u0012v\u001d\u0007d";
        objectArray[13] = "\u0011[<\u001f|_d{7\u0010m\u0010\u0019c$\u0017dYq";
        objectArray[14] = "Oj</`&Qb&`(&Kh>'!=\u000bH% =&Hn8";
        objectArray[15] = Integer.TYPE;
        RenderImpl3.c[15] = "java/lang/Integer";
        objectArray[16] = "^\u007f\u0005\u001c\u001dKhZ\u0005\u001c\n\u0017dU\u001fW\n\td@\u0018&[V0\u0003P";
        objectArray[17] = "2.\u0011<)\u0006.4\u0013`3\u0012>7Xq7\u001a82\u0002<2\u001e-0X`>\u001d99\u0004<\u0089";
        objectArray[18] = "w\u001c";
        objectArray[19] = "<dPk7>7kA$J&$lHm";
        objectArray[20] = Character.TYPE;
        RenderImpl3.c[20] = "java/lang/Character";
        objectArray[21] = "S#,b\u0014)U:;X\u02ee\u0011I 8%MxPq;";
        objectArray[22] = "XN)\u0007bU^W>=\u03dem\u0007C?ElVVQdS\u0000V\\Oa^1\u0001\u000b\u001db=;\nX\u00168\fl]\n\u0015[\u0006g\u000e\u0001OjQ0\\\u0002,`ZcWX\u001d7\r1T;\u0017<^:\u000e\n@k\f9m\u0000K8\u0007c\\W\u001cj\u0004\u0000W\\R0BxP]S+=";
        objectArray[23] = "bv}d6y3ru3\u000bj<#rt\u000b;?0pqs<>1k\u000e";
        objectArray[24] = "\\n(0`F\rj g]W\n:Na`\u0004\u001a=,>eP\u001dVu=>\u0004\u0005g\"jl\u0007f";
        objectArray[25] = "\u0002O:e5B\u0004V-_\u04f3z[J64(\u0002\\K7/W";
        objectArray[26] = "\u0013-iiBh\u0016>,`}}G0jg\u0006\u0003DkgvC:E6gr}";
        objectArray[27] = "lMQK3\u007fr\u0012P^Wy`COh+\u0012iTV^4hl[\u0005\\W\u007f?H\r[2xk\u001bO!";
        objectArray[28] = "\u000bkK(\u001a\u0010Zy\u0010>vEViK<!\u0012\f>\u0013PK\u0016]jL>\u000fWS=";
        objectArray[29] = "YAJ~Aj_X]D\u00c7R\u000b\u001f[x\u0012?[G@|#";
        objectArray[30] = ">&I7}];5\f>BXb2S8\u0015\u000f:g\feB\u000bz!Tk)\u000eid]";
        objectArray[31] = "wP\u0018\u0015C\u007f3Y\u0003W.\u01f2H\u000b\u0007\u000f\u0014uy\\P]\u0017\u0016rW\u001e\u0007QnuV\u001f\u001c.";
        objectArray[32] = "O$\\$\u0017[J7\u0019-(U\u001f!B DgKe\u001by\u00150\u001b#A8KJ\u001e,\u0012:(";
        objectArray[33] = "}4\u0019}AXde\u001a\u0000\u0011Vb)\u0016a\u001cJ\u0004nB:\u0006Zf1Gn\u00011?2\u001c:\u0019\u0000heN9z";
        objectArray[34] = ",\u001dASx<)\u000e\u0004ZG2|\u0018_W+\u0000(\\\u0006\u000e{Wx\u001a\\O$-}\u0015\u000fMG";
        objectArray[35] = "\"T|0-\u0002sF'&AW\u007fV|$\u0016\u0000%\u0001\"H|\u0004tU{&8Ez\u0002";
        objectArray[36] = "\u0019\u0007 L\u00017\u0000V#1S2\ff}\f\u0000\"\u000b\u0004\"\tT%`]!R\u0000=Q\nv\u0000\u0003^";
        objectArray[37] = "e\u0012u_\u0011$4\u0000.I}z4\u0001q@\u0011HhM '@\"3\u0013rI\u0004c=D\u0011\u001a@u7\u001e\u007f^\u0001{`},\u001a\u0017q:\u0013h[\u0019&YA~C\u0005sb\u0010l\u0018\u0013\u001f";
        objectArray[38] = "$-e8\u0004Nu?>.h\u001by/e,?L#x<@UHr,b.\u0011\t|{";
        objectArray[39] = "~Cq8ngg\u0012rE;i}o~.5\u000e6Pp}1q?\u0012e>U4`\\|:-3a]gE";
        objectArray[40] = "\u0013H\u00073u\u0017\u0016[B:J\u0012O\\\u001d<\u001dE\u0017\tBnJAWO\u001ao!DD\n\u0013";
        objectArray[41] = "IO=\u0014b\u000eOV*.i6\u0014C#A|[Q\u0014?C\u0000\bDA RmM\u0013]\".";
        objectArray[42] = "M2z<\u00156H!?5*3\u0011&`3}dIs?d*`\t5g`Ae\u001apn";
        objectArray[43] = ">m-k*\u001d8t:Q\u0165%$n9,sL=?:";
        objectArray[44] = "\"3\u001a@x{' _IGur6\u0004D+G&r]\u001fw\u0010v4\u0007\\$js;T^G";
        objectArray[45] = "y\u0004.\u007fi!\u007f\u001d9E\u024a\u0019&\t8=g\"w\u001bc+\u000b\"}\u0005f&:u*WeE0~y\\?tg)+_\\~lz \u0005m);(#fg\"h#yW0u: \u001a];&1z+\nlt2\u0019!\u0001?\u007fh(vVm|\u000b#}\u00187:s$|\u0019,E";
        objectArray[46] = "[@R#\u001bP]YE\u0019\u04dah\u0002\u001aFsD\u0010S\u001eN$";
        objectArray[47] = "zs'\u0018,\u001a>z<ZA\u03a8E(8\u0002{\u0010t\u007foPxs";
        objectArray[48] = "B\u0010~\u0011\u0000n\u0013\u0002%\u0007l;\u001f\u0012~\u0005;lEE#iQh\u0014\u0011y\u0007\u0015)\u001aF";
        objectArray[49] = "\u0001(vx5A\u00071aB\u008cySvg~f\u0014\u0003.|zWC\u00054o=/D\u00045tB";
        objectArray[50] = "i{VH&\u001fp*U5t\u001a|STQ\u001dFpkMY%\t.|P5&\u0011s S\u0004qF!#0";
        objectArray[51] = "{(]\u000e\u001c6*:\u0006\u0018pc&*]\u001a'4|}\u0001vM0-)Z\u0018\tq#~";
        objectArray[52] = "Q\u0019\u0017Dp\u0013HH\u001491\u0017M\u001f\u000fTKA\u0015B\rR)\u001e\u0010\u0016\n9p\u001dKB\u0012\b'J\u0019Aq";
        objectArray[53] = "Q\t%a\u0002$HX&\u001cR)E\u00019\u001c\u0003*V\u0003<d\u0004+W\u0018C";
        objectArray[54] = "6H1u?\u001d3[t|\u0000\u0011q].pi\u0012\u000bX1u\u007f\u0015q]>&}v";
        objectArray[55] = "\u0012Ge\u0005IT\f\u0018d\u0010-]\u0013Fn\u0013M9\u0017^b\u0010NC\u0012Q1\u0012-";
        objectArray[56] = "E-u|5r@>0u\nw\u00199os] Al7$\n$\u0001*h a!\u0012oa";
        objectArray[57] = "XX\"+pk]Kg\"On\u0004L8$\u00189\\\u0019guO=\u001c_?w$8\u000f\u001a6";
        objectArray[58] = "e\f7\u001bL^`\u001fr\u0012s[9\u0018-\u0014$\faMrDs\b!\u000b*G\u0018\r2N#";
        objectArray[59] = "b:\f\u000e\u001d 3(W\u0018qu?8\f\u001a&\"eoSvL&4;\u000b\u0018\bg:l";
        Object[] objectArray2 = objectArray;
        objectArray[60] = "[\t#v\boL\u000b%:s\u02471\u001d&}CmU\u0017b6\u000b";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RenderImpl3.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                RenderImpl3.b[n] = clazz = Class.forName(c[n]);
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
        Field field = RenderImpl3.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RenderImpl3.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RenderImpl3.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderImpl3.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderImpl3.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderImpl3.a(clazz3, string2, clazz2)) != null) {
                    RenderImpl3.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderImpl3.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderImpl3.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderImpl3.b(319006033045624L, 0L);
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
        Method method = RenderImpl3.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RenderImpl3.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RenderImpl3.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = RenderImpl3.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderImpl3.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderImpl3.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderImpl3.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderImpl3.b(319006033045624L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderImpl3.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderImpl3.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderImpl3.b(319006033045624L, 0L);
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
            if (c == 'f' || c == 't' || c == '\u00c7' || c == '\u00d2') {
                field = RenderImpl3.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? lookup.findGetter(clazz, string2, clazz2) : (c == 't' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c7' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RenderImpl3.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c3' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '$' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RenderImpl3.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl3" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RenderImpl3.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

