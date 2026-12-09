/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonObject
 */
package org.rusherhack.client.impl;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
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
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_155;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl31 {
    private String[] string48;
    private String string17;
    private String field147;
    private String[] field599;
    private String field201;
    private String[] field458;
    private String[] field570;
    private String field30;
    private final String invoke26;
    private static int field218;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final long e;
    private static final Object[] f;
    private static final String[] g;

    public void field586(String[] stringArray) {
        long l = a ^ 0x11A8A8C854F0L;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.field570 = stringArray3;
    }

    public String toString() {
        long l = a ^ 0xA78B75EF9CDL;
        RusherhackImpl31 c_86EDD6 = this;
        RusherhackImpl31 c_86EDD62 = this;
        RusherhackImpl31 c_86EDD63 = this;
        CallSite callSite = RusherhackImpl31.b("\u00a2", (Object)this.field570, (long)-5945174378644149545L, (long)l);
        CallSite callSite2 = RusherhackImpl31.b("\u00a2", (Object)this.string48, (long)-5945174378644149545L, (long)l);
        String string = c_86EDD63.field30;
        String string2 = c_86EDD63.field147;
        CallSite callSite3 = RusherhackImpl31.b("\u00a2", (Object)c_86EDD62.field599, (long)-5945174378644149545L, (long)l);
        String string3 = c_86EDD62.string17;
        String string4 = c_86EDD6.field201;
        String string5 = c_86EDD6.invoke26;
        long unused0 = 0x23ECF233DCBC997AL ^ l;
        long unused1 = 0x67E52E4AF4268286L ^ l;
        long unused2 = 0x42F066D48AB3E139L ^ l;
        long unused3 = 0x7BC79D9C7CC7CA9EL ^ l;
        long unused4 = 0x457D95D66EB7F90FL ^ l;
        long unused5 = 0x67434512EA01FCC5L ^ l;
        long unused6 = 0x39A10BCF950CB012L ^ l;
        long unused7 = 0x31004FE2CBF81C4EL ^ l;
        return "CorePluginMetadata[pluginClass=" + string5 + ", name=" + string4 + ", version=" + string3 + ", supportedMinecraftVersions=" + (String)((Object)callSite3) + ", description=" + string2 + ", url=" + string + ", authors=" + (String)((Object)callSite2) + ", mixinConfigs=" + (String)((Object)callSite) + "]";
    }

    public String[] field401() {
        long l = a ^ 0x58C26EE65354L;
        return this.field458;
    }

    public String field143() {
        long l = a ^ 0x498A10C714B5L;
        return this.field201;
    }

    public void decrypt4(String[] stringArray) {
        long l = a ^ 0x70B6CB9030F9L;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.field599 = stringArray3;
    }

    public RusherhackImpl31(String object) {
        long l = a ^ 0x125845114238L;
        RusherhackImpl31 c_86EDD6 = object2;
        Object object2 = object;
        Object object3 = object = c_86EDD6;
        Object object4 = object;
        Object object5 = object;
        object();
        ((RusherhackImpl31)object5).field201 = null;
        ((RusherhackImpl31)object5).string17 = null;
        ((RusherhackImpl31)object4).field147 = null;
        ((RusherhackImpl31)object4).field30 = null;
        ((RusherhackImpl31)object3).string48 = null;
        String[] stringArray = new String[3 >> 1];
        stringArray[3 ^ 3] = class_155.method_16673().comp_4025();
        ((RusherhackImpl31)object3).field599 = stringArray;
        Object object6 = object;
        ((RusherhackImpl31)object).field570 = null;
        ((RusherhackImpl31)object6).field458 = null;
        ((RusherhackImpl31)object6).invoke26 = object2;
    }

    public void K(String[] stringArray) {
        long l = a ^ 0x17E52C10DE71L;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.string48 = stringArray3;
    }

    public void field573(String object) {
        long l = a ^ 0xD1D2E2CBD66L;
        RusherhackImpl31 c_86EDD6 = object2;
        Object object2 = object;
        object = c_86EDD6;
        ((RusherhackImpl31)object).field30 = object2;
    }

    public String[] field161() {
        long l = a ^ 0x2F30A7DC4528L;
        return this.string48;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object object) {
        Object object2;
        Object object3;
        int n;
        long l;
        block39: {
            Object object4;
            block38: {
                block36: {
                    l = a ^ 0x15FA44FEEAA0L;
                    n = RusherhackImpl31.field488();
                    RusherhackImpl31 c_86EDD6 = object3;
                    object3 = object;
                    object = c_86EDD6;
                    try {
                        try {
                            object4 = object3;
                            if (n == 0) break block36;
                            if (object4 == object) {
                                return (2 ^ 3) != 0;
                            }
                        }
                        catch (class_151 class_1512) {
                            throw RusherhackImpl31.a(class_1512);
                        }
                    }
                    catch (class_151 class_1513) {
                        throw RusherhackImpl31.a(class_1513);
                    }
                    object4 = object3;
                }
                try {
                    if (n == 0) break block38;
                    if (object4 == null) return false;
                }
                catch (class_151 class_1514) {
                    throw RusherhackImpl31.a(class_1514);
                }
                object4 = object3;
            }
            try {
                try {
                    object2 = object4.getClass();
                    if (n == 0) break block39;
                    if (object2 != object.getClass()) {
                        return false;
                    }
                }
                catch (class_151 class_1515) {
                    throw RusherhackImpl31.a(class_1515);
                }
            }
            catch (class_151 class_1516) {
                throw RusherhackImpl31.a(class_1516);
            }
            object2 = object3;
        }
        object3 = (RusherhackImpl31)object2;
        try {
            try {
                Object object5;
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        object5 = Objects.equals(((RusherhackImpl31)object).invoke26, ((RusherhackImpl31)object3).invoke26);
                                                        if (n == 0) return object5;
                                                        if (!object5) return false;
                                                    }
                                                    catch (class_151 class_1517) {
                                                        throw RusherhackImpl31.a(class_1517);
                                                    }
                                                    object5 = Objects.equals(((RusherhackImpl31)object).field201, ((RusherhackImpl31)object3).field201);
                                                    if (n == 0) return object5;
                                                }
                                                catch (class_151 class_1518) {
                                                    throw RusherhackImpl31.a(class_1518);
                                                }
                                                if (!object5) return false;
                                            }
                                            catch (class_151 class_1519) {
                                                throw RusherhackImpl31.a(class_1519);
                                            }
                                            object5 = Objects.equals(((RusherhackImpl31)object).string17, ((RusherhackImpl31)object3).string17);
                                            if (n == 0) return object5;
                                        }
                                        catch (class_151 class_15110) {
                                            throw RusherhackImpl31.a(class_15110);
                                        }
                                        if (!object5) return false;
                                    }
                                    catch (class_151 class_15111) {
                                        throw RusherhackImpl31.a(class_15111);
                                    }
                                    object5 = RusherhackImpl31.b("\u00a2", (Object)((RusherhackImpl31)object).field599, (Object)((RusherhackImpl31)object3).field599, (long)-4748761795258897393L, (long)l);
                                    if (n == 0) return object5;
                                }
                                catch (class_151 class_15112) {
                                    throw RusherhackImpl31.a(class_15112);
                                }
                                if (!object5) return false;
                            }
                            catch (class_151 class_15113) {
                                throw RusherhackImpl31.a(class_15113);
                            }
                            object5 = Objects.equals(((RusherhackImpl31)object).field147, ((RusherhackImpl31)object3).field147);
                            if (n == 0) return object5;
                        }
                        catch (class_151 class_15114) {
                            throw RusherhackImpl31.a(class_15114);
                        }
                        if (!object5) return false;
                    }
                    catch (class_151 class_15115) {
                        throw RusherhackImpl31.a(class_15115);
                    }
                    object5 = RusherhackImpl31.b("\u00a2", (Object)((RusherhackImpl31)object).string48, (Object)((RusherhackImpl31)object3).string48, (long)-4748761795258897393L, (long)l);
                    if (n == 0) return object5;
                }
                catch (class_151 class_15116) {
                    throw RusherhackImpl31.a(class_15116);
                }
                if (!object5) return false;
                return 5 >> 2 != 0;
            }
            catch (class_151 class_15117) {
                throw RusherhackImpl31.a(class_15117);
            }
        }
        catch (class_151 class_15118) {
            throw RusherhackImpl31.a(class_15118);
        }
    }

    public String string15() {
        long l = a ^ 0x738BC790EB59L;
        return this.string17;
    }

    public String field296() {
        long l = a ^ 0x192EFADFE73CL;
        return this.invoke26;
    }

    public String[] field564() {
        long l = a ^ 0x974E3BE8FE3L;
        return this.field599;
    }

    public String[] field434() {
        long l = a ^ 0xB8E473686EFL;
        return this.field570;
    }

    public void string59(String object) {
        long l = a ^ 0x2E4CBB63506DL;
        RusherhackImpl31 c_86EDD6 = object2;
        Object object2 = object;
        object = c_86EDD6;
        ((RusherhackImpl31)object).string17 = object2;
    }

    public String field124() {
        long l = a ^ 0xE99AB7B7399L;
        return this.field30;
    }

    public void string32(String object) {
        long l = a ^ 0x78953E74CDF0L;
        RusherhackImpl31 c_86EDD6 = object2;
        Object object2 = object;
        object = c_86EDD6;
        ((RusherhackImpl31)object).field147 = object2;
    }

    public void string85(String object) {
        long l = a ^ 0x5A44FE578EA1L;
        RusherhackImpl31 c_86EDD6 = object2;
        Object object2 = object;
        object = c_86EDD6;
        ((RusherhackImpl31)object).field201 = object2;
    }

    public JsonObject field348() {
        JsonObject jsonObject;
        block52: {
            boolean bl;
            long l;
            block54: {
                block53: {
                    CallSite callSite;
                    JsonObject jsonObject2;
                    block51: {
                        int n;
                        int n2;
                        CallSite callSite2;
                        CallSite callSite3;
                        RusherhackImpl31 c_86EDD6;
                        block47: {
                            CallSite callSite4;
                            block50: {
                                block48: {
                                    block49: {
                                        int n3;
                                        int n4;
                                        Object object;
                                        block46: {
                                            CallSite callSite5;
                                            block44: {
                                                block45: {
                                                    block42: {
                                                        block43: {
                                                            l = a ^ 0x5F0643CD8F5DL;
                                                            c_86EDD6 = object;
                                                            jsonObject2 = new JsonObject();
                                                            callSite = RusherhackImpl31.b("\u00a2", (long)-2599020392557102208L, (long)l);
                                                            try {
                                                                try {
                                                                    long unused0 = 0x6C525A14E4AA7FD2L ^ l;
                                                                    JsonObject jsonObject3 = jsonObject2;
                                                                    long unused1 = 0x471301DE4DB90D1BL ^ l;
                                                                    RusherhackImpl31.b("Y", (Object)jsonObject3, (Object)RusherhackImpl31.b("\u00a2", "<enc:5e9affdc>", (long)-2601067180234449703L, (long)l), (Object)RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602165601110579616L, (long)l), (long)-2601434898168467012L, (long)l);
                                                                    RusherhackImpl31 c_86EDD62 = c_86EDD6;
                                                                    RusherhackImpl31.b("Y", (Object)jsonObject3, (Object)RusherhackImpl31.b("\u00a2", "<enc:30e9f28>", (long)-2601680837617994531L, (long)l), (Object)RusherhackImpl31.b("\u00ff", (Object)c_86EDD62, (long)-2601471795312818755L, (long)l), (long)-2601434898168467012L, (long)l);
                                                                    callSite5 = RusherhackImpl31.b("\u00ff", (Object)c_86EDD62, (long)-2602732076907864229L, (long)l);
                                                                    if (callSite == false) break block42;
                                                                    if (callSite5 == null) break block43;
                                                                }
                                                                catch (class_151 class_1512) {
                                                                    throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_1512, (long)-2602038605367566720L, (long)l);
                                                                }
                                                                long unused2 = 0x5F85D5B159BCBAD4L ^ l;
                                                                RusherhackImpl31.b("Y", (Object)jsonObject2, (Object)RusherhackImpl31.b("\u00a2", "KPoFtZs", (long)-2601067180234449703L, (long)l), (Object)RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602732076907864229L, (long)l), (long)-2601434898168467012L, (long)l);
                                                            }
                                                            catch (class_151 class_1513) {
                                                                throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_1513, (long)-2602038605367566720L, (long)l);
                                                            }
                                                        }
                                                        callSite5 = RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602335498680508536L, (long)l);
                                                    }
                                                    try {
                                                        try {
                                                            if (callSite == false) break block44;
                                                            if (callSite5 == null) break block45;
                                                        }
                                                        catch (class_151 class_1514) {
                                                            throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_1514, (long)-2602038605367566720L, (long)l);
                                                        }
                                                        long unused3 = 0x36322D8BF6AC369FL ^ l;
                                                        RusherhackImpl31.b("Y", (Object)jsonObject2, (Object)RusherhackImpl31.b("\u00a2", "C0t6u<w!n:i", (long)-2601680837617994531L, (long)l), (Object)RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602335498680508536L, (long)l), (long)-2601434898168467012L, (long)l);
                                                    }
                                                    catch (class_151 class_1515) {
                                                        throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_1515, (long)-2602038605367566720L, (long)l);
                                                    }
                                                }
                                                callSite5 = RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602899690366997963L, (long)l);
                                            }
                                            try {
                                                if (callSite5 != null) {
                                                    long unused4 = 0x4225A667E3B362F5L ^ l;
                                                    RusherhackImpl31.b("Y", (Object)jsonObject2, (Object)RusherhackImpl31.b("\u00a2", "HgQ", (long)-2601067180234449703L, (long)l), (Object)RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602899690366997963L, (long)l), (long)-2601434898168467012L, (long)l);
                                                }
                                            }
                                            catch (class_151 class_1516) {
                                                throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_1516, (long)-2602038605367566720L, (long)l);
                                            }
                                            object = new JsonArray();
                                            callSite3 = RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602966213876935548L, (long)l);
                                            int n5 = ((CallSite)callSite3).length;
                                            int n6 = n4 = 5 >> 3;
                                            while (n6 < n5) {
                                                CallSite callSite6 = callSite3[n4];
                                                try {
                                                    ++n4;
                                                    RusherhackImpl31.b("Y", (Object)object, (Object)callSite6, (long)-2601581886065423344L, (long)l);
                                                    if (callSite != false) {
                                                        n6 = n4;
                                                        continue;
                                                    }
                                                    break block46;
                                                }
                                                catch (class_151 class_1517) {
                                                    throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_1517, (long)-2602038605367566720L, (long)l);
                                                }
                                            }
                                            long unused5 = 0x6175D27EAF1E2AE6L ^ l;
                                            RusherhackImpl31.b("Y", (Object)jsonObject2, (Object)RusherhackImpl31.b("\u00a2", "F s=h't", (long)-2601680837617994531L, (long)l), (Object)object, (long)-2602634975160042891L, (long)l);
                                        }
                                        callSite3 = new JsonArray();
                                        callSite2 = RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2601005776604175319L, (long)l);
                                        n4 = ((CallSite)callSite2).length;
                                        n = n2 = 3 >> 2;
                                        while (n < n4) {
                                            object = callSite2[n2];
                                            try {
                                                RusherhackImpl31.b("Y", (Object)callSite3, (Object)object, (long)-2601581886065423344L, (long)l);
                                                n = ++n2;
                                                if (callSite != false) {
                                                    continue;
                                                }
                                                break block47;
                                            }
                                            catch (class_151 class_1518) {
                                                throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_1518, (long)-2602038605367566720L, (long)l);
                                            }
                                        }
                                        try {
                                            try {
                                                try {
                                                    long unused6 = 0x1D9E7102F69F7835L ^ l;
                                                    RusherhackImpl31.b("Y", (Object)jsonObject2, (Object)RusherhackImpl31.b("\u00a2", "xt[xVoT{A0cxGn\\r[n", (long)-2601067180234449703L, (long)l), (Object)callSite3, (long)-2602634975160042891L, (long)l);
                                                    callSite4 = RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602498900936003477L, (long)l);
                                                    if (callSite == false) break block48;
                                                    if (callSite4 == null) break block49;
                                                }
                                                catch (class_151 class_1519) {
                                                    throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_1519, (long)-2602038605367566720L, (long)l);
                                                }
                                                callSite4 = RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602498900936003477L, (long)l);
                                                if (callSite == false) break block48;
                                            }
                                            catch (class_151 class_15110) {
                                                throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_15110, (long)-2602038605367566720L, (long)l);
                                            }
                                            if (((CallSite)callSite4).length <= 0) break block49;
                                        }
                                        catch (class_151 class_15111) {
                                            throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_15111, (long)-2602038605367566720L, (long)l);
                                        }
                                        callSite2 = new JsonArray();
                                        CallSite callSite7 = RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602498900936003477L, (long)l);
                                        n2 = ((CallSite)callSite7).length;
                                        int n7 = n3 = 2 & 5;
                                        while (n7 < n2) {
                                            callSite3 = callSite7[n3];
                                            try {
                                                RusherhackImpl31.b("Y", (Object)callSite2, (Object)callSite3, (long)-2601581886065423344L, (long)l);
                                                n = ++n3;
                                                if (callSite != false) {
                                                    continue;
                                                }
                                                break block47;
                                            }
                                            catch (class_151 class_15112) {
                                                throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_15112, (long)-2602038605367566720L, (long)l);
                                            }
                                        }
                                        long unused7 = 0x164749655325DB9AL ^ l;
                                        RusherhackImpl31.b("Y", (Object)jsonObject2, (Object)RusherhackImpl31.b("\u00a2", "<enc:76a756f>", (long)-2601680837617994531L, (long)l), (Object)callSite2, (long)-2602634975160042891L, (long)l);
                                    }
                                    callSite4 = RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602247851707962882L, (long)l);
                                }
                                try {
                                    try {
                                        if (callSite == false) break block50;
                                        if (callSite4 == null) break block51;
                                    }
                                    catch (class_151 class_15113) {
                                        throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_15113, (long)-2602038605367566720L, (long)l);
                                    }
                                    callSite4 = RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602247851707962882L, (long)l);
                                }
                                catch (class_151 class_15114) {
                                    throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_15114, (long)-2602038605367566720L, (long)l);
                                }
                            }
                            n = ((CallSite)callSite4).length;
                        }
                        if (n > 0) {
                            int n8;
                            callSite2 = new JsonArray();
                            CallSite callSite8 = RusherhackImpl31.b("\u00ff", (Object)c_86EDD6, (long)-2602247851707962882L, (long)l);
                            n2 = ((CallSite)callSite8).length;
                            int n9 = n8 = 3 & 4;
                            while (n9 < n2) {
                                callSite3 = callSite8[n8];
                                try {
                                    ++n8;
                                    RusherhackImpl31.b("Y", (Object)callSite2, (Object)callSite3, (long)-2601581886065423344L, (long)l);
                                    if (callSite != false) {
                                        n9 = n8;
                                        continue;
                                    }
                                    break block51;
                                }
                                catch (class_151 class_15115) {
                                    throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_15115, (long)-2602038605367566720L, (long)l);
                                }
                            }
                            long unused8 = 0x436DD50F617C11F4L ^ l;
                            RusherhackImpl31.b("Y", (Object)jsonObject2, (Object)RusherhackImpl31.b("\u00a2", "\\V~PnF0btQx[xGn", (long)-2601067180234449703L, (long)l), (Object)callSite2, (long)-2602634975160042891L, (long)l);
                        }
                    }
                    try {
                        try {
                            jsonObject = jsonObject2;
                            if (callSite != false) break block52;
                            if (RusherhackImpl31.b("\u00a2", (long)-2602445000397347729L, (long)l) == false) break block53;
                        }
                        catch (class_151 class_15116) {
                            throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_15116, (long)-2602038605367566720L, (long)l);
                        }
                        bl = false;
                        break block54;
                    }
                    catch (class_151 class_15117) {
                        throw (Throwable)RusherhackImpl31.b("\u00a2", (Object)class_15117, (long)-2602038605367566720L, (long)l);
                    }
                }
                bl = true;
            }
            RusherhackImpl31.b("\u00a2", (boolean)bl, (long)-2602557209287526838L, (long)l);
        }
        return jsonObject;
    }

    public int hashCode() {
        CallSite callSite;
        long l = a ^ 0x119515D53E37L;
        int n = RusherhackImpl31.field352();
        try {
            Object[] objectArray = new Object[(int)e];
            objectArray[2 & 5] = this.invoke26;
            objectArray[5 >> 2] = this.field201;
            objectArray[2] = this.string17;
            objectArray[3] = (int)RusherhackImpl31.b("\u00a2", (Object)this.field599, (long)7677116471486150976L, (long)l);
            objectArray[4] = this.field147;
            objectArray[5] = (int)RusherhackImpl31.b("\u00a2", (Object)this.string48, (long)7677116471486150976L, (long)l);
            callSite = RusherhackImpl31.b("\u00a2", (Object)objectArray, (long)7677060464436216932L, (long)l);
            if (!Setting.string87()) {
                RusherhackImpl31.o(++n);
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl31.a(class_1512);
        }
        return (int)callSite;
    }

    public String field541() {
        long l = a ^ 0x6A987F8D2D30L;
        return this.field147;
    }

    public void field261(String[] stringArray) {
        long l = a ^ 0x4E2D86478AC8L;
        String[] stringArray2 = stringArray3;
        String[] stringArray3 = stringArray;
        stringArray = stringArray2;
        stringArray.field458 = stringArray3;
    }

    public static String p(String string) {
        long l = a ^ 0x1650FAECE004L;
        String string2 = string;
        int n = 3 & 5;
        int n2 = string2.length();
        int n3 = n2 - (5 >> 2);
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ 5 << (2 ^ 3);
        int unused0 = 5 << 4 ^ (3 << 2 ^ 3);
        int n5 = n3;
        int n6 = 4 << 4 ^ n << n;
        try {
            while (true) {
                try {
                    if (n5 < 0) break;
                    int n7 = n3--;
                    cArray[n7] = (char)(string2.charAt(n7) ^ n6);
                    if (n3 < 0) break;
                }
                catch (class_151 class_1512) {
                    throw RusherhackImpl31.a(class_1512);
                }
                int n8 = n3--;
                cArray[n8] = (char)(string2.charAt(n8) ^ n4);
                n5 = n3;
            }
        }
        catch (class_151 class_1513) {
            throw RusherhackImpl31.a(class_1513);
        }
        return new String(cArray);
    }

    public static void o(int n) {
        field218 = n;
    }

    public static int field488() {
        return field218;
    }

    public static int field352() {
        int n = RusherhackImpl31.field488();
        try {
            if (n == 0) {
                return 13;
            }
        }
        catch (class_151 class_1512) {
            throw RusherhackImpl31.a(class_1512);
        }
        return 0;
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x17AA;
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
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl31", exception);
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
            RusherhackImpl31.c[n2] = RusherhackImpl31.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl31.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl31" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (g[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 35;
            case 1 -> 12;
            case 2 -> 40;
            case 3 -> 33;
            case 4 -> 58;
            case 5 -> 37;
            case 6 -> 28;
            case 7 -> 39;
            case 8 -> 1;
            case 9 -> 30;
            case 10 -> 27;
            case 11 -> 2;
            case 12 -> 10;
            case 13 -> 51;
            case 14 -> 43;
            case 15 -> 53;
            case 16 -> 5;
            case 17 -> 61;
            case 18 -> 6;
            case 19 -> 7;
            case 20 -> 50;
            case 21 -> 55;
            case 22 -> 22;
            case 23 -> 59;
            case 24 -> 57;
            case 25 -> 54;
            case 26 -> 52;
            case 27 -> 45;
            case 28 -> 18;
            case 29 -> 16;
            case 30 -> 26;
            case 31 -> 48;
            case 32 -> 46;
            case 33 -> 41;
            case 34 -> 38;
            case 35 -> 56;
            case 36 -> 29;
            case 37 -> 0;
            case 38 -> 47;
            case 39 -> 21;
            case 40 -> 44;
            case 41 -> 17;
            case 42 -> 11;
            case 43 -> 63;
            case 44 -> 4;
            case 45 -> 32;
            case 46 -> 49;
            case 47 -> 25;
            case 48 -> 3;
            case 49 -> 60;
            case 50 -> 8;
            case 51 -> 9;
            case 52 -> 62;
            case 53 -> 31;
            case 54 -> 20;
            case 55 -> 14;
            case 56 -> 36;
            case 57 -> 19;
            case 58 -> 15;
            case 59 -> 34;
            case 60 -> 24;
            case 61 -> 42;
            case 62 -> 13;
            default -> 23;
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
        RusherhackImpl31.g[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = f;
        f[0] = "z+J|tgf1H nsv2\u00031j{p7Y|o\u007fe5\u0003\u03da";
        objectArray[1] = Integer.TYPE;
        RusherhackImpl31.g[1] = "java/lang/Integer";
        objectArray[2] = "\u000bJ\n`g\u0011\u0000E\u001b/\u001a\t\u0013B\u0012f";
        objectArray[3] = "\u0000'\"2s?\u001e/8}\u001c8\u0018'- ";
        objectArray[4] = "H~\u0000_hA=^\u000bPy\u000e\\P\u0000[}T(";
        objectArray[5] = ")m\u001fK\u0014'\\M\u0014D\u0005h=C\u001fO\u00012I";
        objectArray[6] = Boolean.TYPE;
        RusherhackImpl31.g[6] = "java/lang/Boolean";
        objectArray[7] = "\u001a=\u0000R_no\u001d\u000b]N!\u0012\u0005\u0018ZGhz";
        objectArray[8] = "G\u0006XuHkY\u000eB:)|G\u0002M`\u0015";
        objectArray[9] = "kO'\u001ds\u0006`@6R\u0012\bkK2\b";
        objectArray[10] = "Z\u0012Yn\u00124Z\u0012N2\u001e;@YN,\u001e.G(\u001cuN";
        objectArray[11] = "\u0015m\u0018BlK`M\u0013M}\u0004\u001dU\u0000JtMu";
        objectArray[12] = "p\u0007\u000fV\u001a\u001a\u0005'\u0004Y\u000bUx?\u0017^\u0002\u001c\u0010";
        objectArray[13] = "?<WQ\u0002\nJ\u001c\\^\u0013E7\u0004OY\u001a\f_";
        objectArray[14] = "$\u001d$#=\u001d$\u001d3\u007f1\u0012>V3a1\u00079'a8e";
        objectArray[15] = "'d\\pGs'dK,K|=/K2Ki:^\u001ej\u0012#";
        objectArray[16] = "\u001b\bY#Y\u0010\u0007\u0012[\u007fC\u0004\u0017\u0011\u0010nD\u0017\u0011TMh_\u0011\u001d\u0014Y#x\u0000\u0000\u000eWcL";
        objectArray[17] = "\u000elFk\u0016\t\u0002dG _\u0001\u001elEk;\u0015\u0002mj7\u0003\u0007\u0014";
        objectArray[18] = Void.TYPE;
        RusherhackImpl31.g[18] = "java/lang/Void";
        objectArray[19] = "GH]%M\u001bK@\\n\u0004\u0013WH^%`\u0007KI\u007fi@\u0011GS";
        objectArray[20] = "A\f^vnTM\u0004_='\\Q\f]vCHM\rv4lVG\rG";
        objectArray[21] = "Uvi\u0000\u00074Ilk\\\u001d Yo M\u0019(_jz\u0000\u001c,Jh \u0152";
        objectArray[22] = "EI)g}\u001fYS+;g\u000bIP`*c\u0003OU:g\u03cb";
        objectArray[23] = "!I\u0011Xa}*F\u0000\u0017\u0006\u007f?M\u0000\\=";
        objectArray[24] = "K\u0007'S\u007f9>',\\nv_)'Wj,+";
        objectArray[25] = ".)J@lf[\tAO}):\u0007JDysN";
        objectArray[26] = Character.TYPE;
        RusherhackImpl31.g[26] = "java/lang/Character";
        objectArray[27] = "\t@M#\u0012>|`F,\u0003q\u001dnM'\u0007+i";
        objectArray[28] = "s)Xu\u0004n':\u001e;fy.\u001e]0\u0007c&ECv\u001f}5$P%];I|Lp\u001a}pz\u001bw\u0000\u0005";
        objectArray[29] = "\t\u0000Ik@\u0002Z\u0016Q\t\u044bkG\u0017EoM\u0010@\u001eW\t";
        objectArray[30] = "FC\u0013O\u000eG@\u0014\u0014Uv\u0015\u001fGSz\n~\u0000H@U\t\u0005\u0007AR3\u0017F\u0006\u0013I\t\u0014\u0015\u001cB)";
        objectArray[31] = "L5\fOIT\u001dk\u0011\u001d-ZJ`\tOjJ#{\u0012KK[X|\u001bY-K\u0012|\u0019F]\u001aLaK\"";
        objectArray[32] = "\u001a\u0004\u0015\u0014\u0017wI\u0012\rv\u0144\u001e\u0012\u0018J\n\u001d'\u0014OM\u0010";
        objectArray[33] = "\u0005E\u000ft;)VS\u0017\u0016\u03d6@KR\u0003p6;L[\u0011\u0016";
        objectArray[34] = "a{\u0006yYag!\u001277yauoqZ*qaVw\r-k\u0019\u0002tEk6(U3Or\rr\u00115Yoqi\u0012pI\u0010";
        objectArray[35] = "v\u000bwv-lcRbuF\u01fa\u001cWeqy&w\u0006zq8\u001ew\u0015a}9bl\u0016$mF";
        objectArray[36] = "\u001dYfHXp\u001dE>U4.IX?*VrY[#KE!\u001b\u001d_UR'F\\$R[5 ";
        objectArray[37] = "#OY|m\u0007pYA\u001e\u01ffn#ZM%\"\b)G\u0003`";
        objectArray[38] = ":qQrOOigI\u0010\u00fb&2m\u000elE\u001f4:\tv";
        objectArray[39] = "aS\u007f[eH5@9\u0015\u0007C2Df/`O6?dX~['^w\u000b<\u001d[@`\ra\\ Gi\u001f\u0007";
        objectArray[40] = "pY5\u0000_IpEm\u001d3\u001a4^e\u0006HwsYb\u0018K\u001aq]4\t3I7Mv\u001a^K3\u001bgb\u000f\u000e/\u001c4\t^\u0011/]\f";
        objectArray[41] = "W\u0001d\u007f?2\u0004\u0017|\u001d\u012f[_\u001d;a5bYJ<{";
        objectArray[42] = "m_S;p\b>IKYkab_S%9\f<KU#\u0002_-KJbo\u00019MLY";
        objectArray[43] = "\fPfL#3\bQlNR=\u0002Ootnn_\u0017\u0017\u001a?l\u0019R.\u001chk\u0003*";
        objectArray[44] = "tGW!^.'QOC\u04dfGtRCx\u0011!~O\r=";
        objectArray[45] = "H\f |**]U5\u007fA\u0383\"P2{~`I\u0001-{?X";
        objectArray[46] = "^+\u000e> R\r=\u0016\\\u01df;V7Q *\u0002P`V:";
        objectArray[47] = "u\u0001c\u0016\\8&\u0017{t\u041bQu\u0014wO\u00137\u007f\t9\n";
        objectArray[48] = "U!\u000eIF\u000b\u0019:I\r6\u000e\t!\u0016\u0017Z<]cHO\rk\r'\u0007\u001fG\u000e\t&\r\u001d6";
        objectArray[49] = "R\u0005Kgw\u0018_\u0010\u0011?\u0017\bT\u0016(az[D\u0002\u0011g-\\^zC&j\u000fG\u0006X%/\u001f8";
        objectArray[50] = "\u001e\u0004L~eVM\u0012T\u001c\u01fb?\u0016\u0018\u0013`o\u0006\u0010O\u0014z";
        objectArray[51] = "{\u001dOQ[G}G[\u001f5_{\u0013~\u001aRNz\u0005Z\u00115\u000fzEZ\u0018\f\t-B@`\f[-\u0003^Y\n\f*\u0019&\u000bKKy\u0000Z\u0010H\u000ei\u007f";
        objectArray[52] = "\u001dmR\u0015/\u0010N{Jw:ySz^\u0011\"\u0002TsLw6\u0007QrH\u000b-\u0004\u0014b7";
        objectArray[53] = "8~\u000f\u0014\u001d\rlmIZ\u007f\u000b{o\u001fO\u0004f`.\u000fS\u0003\u0007s}M\u0015\u007f\u0004>k\u000eW\u001e\u0017m)H+C\u001f`-N@\u0012\u0000`lv";
        objectArray[54] = ":[\u0018K \u0014<\f\u001fQXInPMK8-|PKQ'V{YY7";
        objectArray[55] = "\u0017w91hE\u00004 {X\u0107z5&q$VC3qv>.Caq7 \u0017E6v-X";
        objectArray[56] = "G\u001d[~\u0013b\u0017]\u001asc\u02e9)ZN/\u001f}\u0010\\\u0019(\u0005\u0005\u0010\u000e\u0019i\u001b<\u0016Y\u001esc";
        Object[] objectArray2 = objectArray;
        objectArray[57] = "\u001e\u0010z\u0014\u001fGM\u0006bv\u055c.\u001e\u0005nMPH\u0014\u0018 \b";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl31.a(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl31.f[n] = clazz = Class.forName(g[n]);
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
        Field field = RusherhackImpl31.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl31.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl31.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl31.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl31.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl31.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl31.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl31.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl31.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl31.b(686765478492156L, 0L);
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
        Method method = RusherhackImpl31.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl31.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl31.a(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = g[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl31.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl31.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl31.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl31.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl31.b(686765478492156L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl31.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl31.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl31.b(686765478492156L, 0L);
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
            if (c == '\u00ff' || c == '\u00c5' || c == 'W' || c == '\u00ca') {
                field = RusherhackImpl31.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ff' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c5' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'W' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl31.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'Y' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00a2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl31.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl31" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl31.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl31.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

