/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.pathing.calc.IPath
 *  baritone.api.pathing.goals.GoalBlock
 *  baritone.api.process.IBaritoneProcess
 *  baritone.api.process.ICustomGoalProcess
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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_2338;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.internal.EventBaritoneControl;
import org.rusherhack.client.impl.IRusherhack2;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$154;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RusherhackImpl13
implements IRusherhack2 {
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    @Override
    public void field254(boolean bl) {
        long l = a ^ 0x56CCA4BE1C27L;
        boolean bl2 = bl;
        RusherhackImpl13 c_48EEDA = this;
        RusherhackImpl13.b("A", (Object)RusherhackImpl13.b("\u00df", (Object)RusherhackImpl13.b("j", (long)8301058184377902443L, (long)l), (long)8298973443043153561L, (long)l), (Object)RusherhackImpl13.b("j", (boolean)bl2, (long)8301679561635265027L, (long)l), (long)8302301910217778051L, (long)l);
    }

    @Override
    public void string118(boolean bl) {
        long l = a ^ 0x4A28EA72ABB6L;
        boolean bl2 = bl;
        RusherhackImpl13 c_48EEDA = this;
        RusherhackImpl13.b("A", (Object)RusherhackImpl13.b("\u00df", (Object)RusherhackImpl13.b("j", (long)-4277763699848178950L, (long)l), (long)-4271576923611210976L, (long)l), (Object)RusherhackImpl13.b("j", (boolean)bl2, (long)-4277186578328105582L, (long)l), (long)-4276537841005145070L, (long)l);
    }

    @Override
    public void field160(boolean bl) {
        long l = a ^ 0x4D06B8D0A29L;
        boolean bl2 = bl;
        RusherhackImpl13 c_48EEDA = this;
        RusherhackImpl13.b("A", (Object)RusherhackImpl13.b("\u00df", (Object)RusherhackImpl13.b("j", (long)7295016026268414821L, (long)l), (long)7294931134764504490L, (long)l), (Object)RusherhackImpl13.b("j", (boolean)bl2, (long)7294476314584607757L, (long)l), (long)7294109034454513037L, (long)l);
        RusherhackImpl13.b("A", (Object)RusherhackImpl13.b("\u00df", (Object)RusherhackImpl13.b("j", (long)7295016026268414821L, (long)l), (long)7295389644482286504L, (long)l), (Object)RusherhackImpl13.b("j", (boolean)bl2, (long)7294476314584607757L, (long)l), (long)7294109034454513037L, (long)l);
    }

    @Override
    public void string157(double d, double d2, double d3) {
        long l = a ^ 0x5B62E2D2CEBDL;
        CallSite callSite = RusherhackImpl13.b("j", (long)-6795470444639907655L, (long)l);
        GoalBlock goalBlock = new GoalBlock((int)d, (int)d2, (int)d3);
        RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("j", (long)-6796710765463354415L, (long)l), (long)-6796370049245805919L, (long)l), (long)-6796784556312051106L, (long)l), (Object)goalBlock, (long)-6797508486111442630L, (long)l);
        CallSite callSite2 = callSite;
        try {
            if (RusherhackImpl13.b("j", (long)-6796350995466182530L, (long)l) == false) {
                RusherhackImpl13.b("j", (Object)new Setting[4], (long)-6797220194173084490L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw (Throwable)RusherhackImpl13.b("j", (Object)class_1512, (long)-6797631589125115418L, (long)l);
        }
    }

    public static String field514() {
        CallSite callSite;
        block23: {
            boolean bl;
            long l;
            block25: {
                block24: {
                    CallSite callSite2;
                    CallSite callSite3;
                    CallSite callSite4;
                    StringBuilder stringBuilder;
                    block21: {
                        block22: {
                            Object object;
                            CallSite callSite5;
                            block19: {
                                block20: {
                                    l = a ^ 0xA4A5F73783FL;
                                    stringBuilder = new StringBuilder();
                                    callSite4 = RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("j", (long)1670671329627108691L, (long)l), (long)1669745134129394723L, (long)l), (long)1668795628045685644L, (long)l), (long)1669838028872173877L, (long)l);
                                    callSite3 = RusherhackImpl13.b("j", (long)1671946564629898811L, (long)l);
                                    try {
                                        try {
                                            try {
                                                try {
                                                    callSite5 = RusherhackImpl13.b("\u00ff", (Object)stringBuilder, (Object)RusherhackImpl13.b("j", (Object)RusherhackImpl13.a("x", (int)11742, (long)(0x5CC88E217C3F85AFL ^ l)), (long)1671234948672377485L, (long)l), (long)1671460271096048363L, (long)l);
                                                    object = RusherhackImpl13.b("\u00ff", (Object)callSite4, (long)1668990254197797294L, (long)l);
                                                    if (callSite3 == null) break block19;
                                                    if (object == false) break block20;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw (Throwable)RusherhackImpl13.b("j", (Object)class_1512, (long)1669611969278674788L, (long)l);
                                                }
                                                object = RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("j", (long)1670671329627108691L, (long)l), (long)1669745134129394723L, (long)l), (long)1668795628045685644L, (long)l), (long)1669300413065929093L, (long)l);
                                                if (callSite3 == null) break block19;
                                            }
                                            catch (class_151 class_1513) {
                                                throw (Throwable)RusherhackImpl13.b("j", (Object)class_1513, (long)1669611969278674788L, (long)l);
                                            }
                                            if (object == false) break block20;
                                        }
                                        catch (class_151 class_1514) {
                                            throw (Throwable)RusherhackImpl13.b("j", (Object)class_1514, (long)1669611969278674788L, (long)l);
                                        }
                                        object = 4 ^ 5;
                                        break block19;
                                    }
                                    catch (class_151 class_1515) {
                                        throw (Throwable)RusherhackImpl13.b("j", (Object)class_1515, (long)1669611969278674788L, (long)l);
                                    }
                                }
                                object = false;
                            }
                            try {
                                try {
                                    RusherhackImpl13.b("\u00ff", (Object)callSite5, (boolean)object, (long)1671111989201500544L, (long)l);
                                    callSite2 = RusherhackImpl13.b("\u00ff", (Object)callSite4, (long)1668990254197797294L, (long)l);
                                    if (callSite3 == null) break block21;
                                    if (callSite2 == false) break block22;
                                }
                                catch (class_151 class_1516) {
                                    throw (Throwable)RusherhackImpl13.b("j", (Object)class_1516, (long)1669611969278674788L, (long)l);
                                }
                                RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)stringBuilder, (Object)RusherhackImpl13.b("j", (Object)RusherhackImpl13.a("x", (int)15128, (long)(0x63C721D7D87A9368L ^ l)), (long)1669673070335707336L, (long)l), (long)1671460271096048363L, (long)l), (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)((IPath)RusherhackImpl13.b("\u00ff", (Object)callSite4, (long)1670301322310848982L, (long)l)), (long)1669116699002755533L, (long)l), (long)1671605520230814627L, (long)l), (long)1671460271096048363L, (long)l);
                            }
                            catch (class_151 class_1517) {
                                throw (Throwable)RusherhackImpl13.b("j", (Object)class_1517, (long)1669611969278674788L, (long)l);
                            }
                        }
                        callSite4 = RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("j", (long)1670671329627108691L, (long)l), (long)1669745134129394723L, (long)l), (long)1670131072274655673L, (long)l), (long)1670208978806751407L, (long)l);
                        callSite2 = RusherhackImpl13.b("\u00ff", (Object)callSite4, (long)1668990254197797294L, (long)l);
                    }
                    try {
                        if (callSite2 != false) {
                            RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)stringBuilder, (Object)RusherhackImpl13.b("j", (Object)RusherhackImpl13.a("x", (int)30945, (long)(0x9D7C7E186C0D093L ^ l)), (long)1671234948672377485L, (long)l), (long)1671460271096048363L, (long)l), (Object)RusherhackImpl13.b("\u00ff", (Object)((IBaritoneProcess)RusherhackImpl13.b("\u00ff", (Object)callSite4, (long)1670301322310848982L, (long)l)), (long)1668743220691245314L, (long)l), (long)1671460271096048363L, (long)l);
                        }
                    }
                    catch (class_151 class_1518) {
                        throw (Throwable)RusherhackImpl13.b("j", (Object)class_1518, (long)1669611969278674788L, (long)l);
                    }
                    try {
                        try {
                            callSite = RusherhackImpl13.b("\u00ff", (Object)stringBuilder, (long)1669894161169185934L, (long)l);
                            if (callSite3 != null) break block23;
                            if (RusherhackImpl13.b("j", (long)1670733907765547821L, (long)l) == false) break block24;
                        }
                        catch (class_151 class_1519) {
                            throw (Throwable)RusherhackImpl13.b("j", (Object)class_1519, (long)1669611969278674788L, (long)l);
                        }
                        bl = false;
                        break block25;
                    }
                    catch (class_151 class_15110) {
                        throw (Throwable)RusherhackImpl13.b("j", (Object)class_15110, (long)1669611969278674788L, (long)l);
                    }
                }
                bl = true;
            }
            RusherhackImpl13.b("j", (boolean)bl, (long)1670411358235264776L, (long)l);
        }
        return callSite;
    }

    @Override
    public void invoke76(class_2338 object) {
        long l = a ^ 0x13FC6368B09DL;
        RusherhackImpl13 c_48EEDA = object2;
        Object object2 = object;
        object = c_48EEDA;
        object2 = new GoalBlock((class_2338)object2);
        RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("j", (long)-2338086122220831247L, (long)l), (long)-2337867468952568703L, (long)l), (long)-2338299585370080130L, (long)l), (Object)object2, (long)-2339005837132581094L, (long)l);
    }

    public RusherhackImpl13() {
        long l = a ^ 0x182A105A3764L;
        RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("j", (long)6373852247347116552L, (long)l), (long)6374619022760180600L, (long)l), (long)6374402430350436066L, (long)l), (Object)new Rusherhack$154(), (long)6374260335684839260L, (long)l);
    }

    @Subscribe
    private void field432(EventUpdate object) {
        block5: {
            Object object2;
            long l;
            block4: {
                l = a ^ 0x4008A0917116L;
                RusherhackImpl13 c_48EEDA = object3;
                Object object3 = object;
                object = c_48EEDA;
                object3 = new EventBaritoneControl();
                CallSite callSite = RusherhackImpl13.b("j", (long)2169249340534632210L, (long)l);
                try {
                    try {
                        RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00fe", (long)2163510314810595698L, (long)l), (Object)object3, (long)2162327070649055511L, (long)l);
                        Object object4 = object3;
                        RusherhackImpl13.b("\u00c0", (boolean)RusherhackImpl13.b("\u00ff", (Object)object4, (long)2168890486340097004L, (long)l), (long)2169334862379360323L, (long)l);
                        object2 = RusherhackImpl13.b("\u00ff", (Object)object4, (long)2168890486340097004L, (long)l);
                        if (callSite == null) break block4;
                        if (object2 == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw (Throwable)RusherhackImpl13.b("j", (Object)class_1512, (long)2162551903131176525L, (long)l);
                    }
                    object2 = 3 >> 1;
                }
                catch (class_151 class_1513) {
                    throw (Throwable)RusherhackImpl13.b("j", (Object)class_1513, (long)2162551903131176525L, (long)l);
                }
            }
            RusherhackImpl13.b("\u00c0", (boolean)object2, (long)2169334862379360323L, (long)l);
        }
    }

    @Override
    public void field572(String object) {
        long l = a ^ 0x56A28ECDF877L;
        RusherhackImpl13 c_48EEDA = object2;
        Object object2 = object;
        object = c_48EEDA;
        RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("j", (long)-7536995726314375909L, (long)l), (long)-7537762770209033109L, (long)l), (long)-7531390662059380903L, (long)l), (Object)object2, (long)-7532011856736341134L, (long)l);
    }

    @Override
    public boolean method35() {
        Object object;
        block31: {
            long l;
            block32: {
                CallSite callSite;
                block28: {
                    Object object2;
                    block30: {
                        block29: {
                            Object object3;
                            block26: {
                                block27: {
                                    CallSite callSite2;
                                    block24: {
                                        block25: {
                                            l = a ^ 0x7EF341578904L;
                                            callSite = RusherhackImpl13.b("j", (long)-1871098088046209280L, (long)l);
                                            RusherhackImpl13 c_48EEDA = object4;
                                            try {
                                                try {
                                                    callSite2 = RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("j", (long)-1867834959616637848L, (long)l), (long)-1866930185260186344L, (long)l);
                                                    if (callSite == null) break block24;
                                                    if (RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)callSite2, (long)-1867951022294981961L, (long)l), (long)-1868431613771001666L, (long)l) != false) {
                                                    }
                                                    break block25;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw (Throwable)RusherhackImpl13.b("j", (Object)class_1512, (long)-1868761279662098849L, (long)l);
                                                }
                                                return (2 ^ 3) != 0;
                                            }
                                            catch (class_151 class_1513) {
                                                throw (Throwable)RusherhackImpl13.b("j", (Object)class_1513, (long)-1868761279662098849L, (long)l);
                                            }
                                        }
                                        callSite2 = RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("j", (long)-1867834959616637848L, (long)l), (long)-1866930185260186344L, (long)l);
                                    }
                                    object3 = object4 = RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)callSite2, (long)-1867291914816907134L, (long)l), (long)-1867108670188998252L, (long)l);
                                    try {
                                        try {
                                            if (callSite == null) break block26;
                                            if (RusherhackImpl13.b("\u00ff", (Object)object3, (long)-1870767173297968261L, (long)l) != false) {
                                            }
                                            break block27;
                                        }
                                        catch (class_151 class_1514) {
                                            throw (Throwable)RusherhackImpl13.b("j", (Object)class_1514, (long)-1868761279662098849L, (long)l);
                                        }
                                        return (3 & 4) != 0;
                                    }
                                    catch (class_151 class_1515) {
                                        throw (Throwable)RusherhackImpl13.b("j", (Object)class_1515, (long)-1868761279662098849L, (long)l);
                                    }
                                }
                                object3 = RusherhackImpl13.b("\u00ff", (Object)object4, (long)-1867464927630794515L, (long)l);
                            }
                            Object object4 = (IBaritoneProcess)object3;
                            try {
                                try {
                                    try {
                                        try {
                                            object = object4 instanceof ICustomGoalProcess;
                                            if (callSite == null) break block28;
                                            if (!object) break block29;
                                        }
                                        catch (class_151 class_1516) {
                                            throw (Throwable)RusherhackImpl13.b("j", (Object)class_1516, (long)-1868761279662098849L, (long)l);
                                        }
                                        object2 = (ICustomGoalProcess)object4;
                                        if (callSite == null) break block30;
                                    }
                                    catch (class_151 class_1517) {
                                        throw (Throwable)RusherhackImpl13.b("j", (Object)class_1517, (long)-1868761279662098849L, (long)l);
                                    }
                                    if (RusherhackImpl13.b("\u00ff", (Object)object2, (long)-1868163448714932793L, (long)l) != null) {
                                    }
                                    break block29;
                                }
                                catch (class_151 class_1518) {
                                    throw (Throwable)RusherhackImpl13.b("j", (Object)class_1518, (long)-1868761279662098849L, (long)l);
                                }
                                return (3 >> 2) != 0;
                            }
                            catch (class_151 class_1519) {
                                throw (Throwable)RusherhackImpl13.b("j", (Object)class_1519, (long)-1868761279662098849L, (long)l);
                            }
                        }
                        object2 = object4;
                    }
                    object = RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)RusherhackImpl13.b("\u00ff", (Object)object2, (long)-1867896914125494215L, (long)l), (long)-1867064626542750835L, (long)l), (Object)RusherhackImpl13.b("j", (Object)RusherhackImpl13.a("x", (int)16009, (long)(0x76CF6EAE614867C1L ^ l)), (long)-1868806418518132237L, (long)l), (long)-1871160706478579457L, (long)l);
                }
                try {
                    try {
                        if (callSite == null) break block31;
                        if (object) {
                        }
                        break block32;
                    }
                    catch (class_151 class_15110) {
                        throw (Throwable)RusherhackImpl13.b("j", (Object)class_15110, (long)-1868761279662098849L, (long)l);
                    }
                    return (3 & 4) != 0;
                }
                catch (class_151 class_15111) {
                    throw (Throwable)RusherhackImpl13.b("j", (Object)class_15111, (long)-1868761279662098849L, (long)l);
                }
            }
            object = RusherhackImpl13.b("\u00ff", (Object)object4, (long)-1870353032756957911L, (long)l);
        }
        return object;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3F53;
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
                throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl13", exception);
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
            RusherhackImpl13.c[n2] = RusherhackImpl13.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RusherhackImpl13.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl13" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 31;
            case 1 -> 1;
            case 2 -> 37;
            case 3 -> 39;
            case 4 -> 46;
            case 5 -> 18;
            case 6 -> 34;
            case 7 -> 54;
            case 8 -> 38;
            case 9 -> 50;
            case 10 -> 9;
            case 11 -> 26;
            case 12 -> 19;
            case 13 -> 49;
            case 14 -> 47;
            case 15 -> 17;
            case 16 -> 0;
            case 17 -> 53;
            case 18 -> 15;
            case 19 -> 7;
            case 20 -> 5;
            case 21 -> 29;
            case 22 -> 4;
            case 23 -> 28;
            case 24 -> 8;
            case 25 -> 45;
            case 26 -> 43;
            case 27 -> 56;
            case 28 -> 2;
            case 29 -> 44;
            case 30 -> 63;
            case 31 -> 30;
            case 32 -> 33;
            case 33 -> 16;
            case 34 -> 22;
            case 35 -> 60;
            case 36 -> 62;
            case 37 -> 61;
            case 38 -> 36;
            case 39 -> 25;
            case 40 -> 27;
            case 41 -> 32;
            case 42 -> 58;
            case 43 -> 40;
            case 44 -> 51;
            case 45 -> 23;
            case 46 -> 52;
            case 47 -> 57;
            case 48 -> 11;
            case 49 -> 55;
            case 50 -> 24;
            case 51 -> 14;
            case 52 -> 35;
            case 53 -> 21;
            case 54 -> 42;
            case 55 -> 41;
            case 56 -> 3;
            case 57 -> 20;
            case 58 -> 10;
            case 59 -> 12;
            case 60 -> 13;
            case 61 -> 6;
            case 62 -> 48;
            default -> 59;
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
        RusherhackImpl13.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "+>y*H\u0016':%\"L\u0010g\u001dj1U\r&1n\u0002l0";
        objectArray[1] = "\u0012Qnt\r+\u001eU2|\t-^y^|\u000b-\u0004_rx)6\u001fFuy\u001c6";
        objectArray[2] = "X.y\u00180}T*%\u00104{\u0014\u0006I\u00106{N e\u0014";
        objectArray[3] = "nIz<LfrSx`VrbP3qQad\u0015nwJghUz<mvuOt|Y";
        objectArray[4] = Boolean.TYPE;
        RusherhackImpl13.f[4] = "java/lang/Boolean";
        objectArray[5] = "7T=\u0016'P+N?J=D;Mt[9L=H.\u0016<H(Jt\u0475";
        objectArray[6] = "\u001a\u0019s/\u0011&\u001a\u0019ds\u001d)\u0000Rdm\u001d<\u0007#64M";
        objectArray[7] = "P_\u0002\u000f\u0004)\\[^\u0007\u0000/\u001cN\u0002\t\u0013#AM^/33AJ\u001f\u000b7)SR \u0014\u001f%WM\u0003";
        objectArray[8] = "@XE=0\u000eL\\\u001954\b\fIV ,\bL^\u00193+\u0000NJ\u0019\u0013+\u0000N";
        objectArray[9] = Void.TYPE;
        RusherhackImpl13.f[9] = "java/lang/Void";
        objectArray[10] = ":v?\u001e(Q&l=B2E6ovS6M0j,\u001e3I%hv\u03f5";
        objectArray[11] = "G\t\f\rSFn0\u0010\u0017Q\u001at$\u0000\u0014\u001a\u000bs7\u0006QG\rh1\n\u0011SFO \u0017\u000b]\u0006{~";
        objectArray[12] = "R5`&DV{\f|<F\na\u0018l?\r\u001bf\u000bjzP\u001d}\rf:DVZ\u001c{ J\u0016nB";
        objectArray[13] = "E\u0017D;VuI\u0013\u00183Rs\t%S&VsI\u0011Evq\u007fS\u0002_<E";
        objectArray[14] = "I\u0010L*x!B\u001f]e\u0019/I\u0014Y?";
        objectArray[15] = "37&VX\u0006?3z^\\\u0000\u007f\u00051KX\u0000?1'";
        objectArray[16] = "$\u0003T?j7/\fEp\u00064!\u000eG?*";
        objectArray[17] = "#\bV6J0/\f\n>N6o\u000bA7_)(\u0006Vqw\u000f \u001dL6P8\u0003\fL>H6.\u001b";
        objectArray[18] = "\r\u0012wyH;\u0011\bu%R/\u0001\u000b>4V'\u0007\u000edy[>\u000bNe#S\"\u0011N\u007f5P+\u0001\u0014cyj\"\u0003\u0019u%s \u0012\u0015d";
        objectArray[19] = "7S0\u001b>\u001e<\\!TC\u0006/[(\u001d";
        objectArray[20] = "T\u000fFY-\u001aX\u000b\u001aQ)\u001c\u0018\u001eUD1\u001cX\t\u001aS8\u0019U@}`8\u0001^\u0007ZW\u001a\u001aX\u001aF_58W\u0000UW<\u0007";
        objectArray[21] = "0\u0005W\u001e\u0012v<\u0001\u000b\u0016\u0016p|\u0014W\u0018\u0005|!\u0017\u000b>$x \rQ\u0018\b|\u0002\u0016J\u0014\u0003j!";
        objectArray[22] = "Q\u0016@j\n\fO\u001eZ%k\tO\u001eYeE\u0015";
        objectArray[23] = "x(E\u0010~Js'T_\u0013Ns;`\u0014!Sw'P\u0014";
        objectArray[24] = "@lk\u001f\u0018j\\viC\u0002~Lu\"R\u0005mJ0iG\u000fq[0IG\u000fq[\\yB";
        objectArray[25] = "OW_=(aSM]a2uCN\u0016p5fE\u000b]e?zT\u000bLj*q\u000e`Nv4`";
        objectArray[26] = "#F}\u000f8}?\\\u007fS\"i/_4B&a)Zn\u000f#e<X4\u015b";
        objectArray[27] = "=4\u0019\u0014nl!.\u001bHtx1-PYsk7h\u001bLyw&h\nCl||\u0003\b_rm\u0011'\u0010Yyu>'\u001cVy";
        objectArray[28] = "\t\u0001]-#\u001f\u0015\u001b_q9\u000b\u0005\u0018\u0014`=\u0003\u0003\u001dN-\u040e";
        objectArray[29] = "2(or7d9'~=J|* wt[}1%}vk";
        objectArray[30] = "Y'2T?dU#n\\;b\u00156!I#bU!n^*gXh\tm*\u007fS";
        objectArray[31] = "(h\u001d6\u0015~$lA>\u0011xd|\u001b6\rbdK\n+\u0015t8K\u00030\u0002z\u001af\u001c";
        objectArray[32] = "@\u0001P\u0011f7\\\u001bRM|#L\u0018\u0019\\{0J]BK}.\\]cVy']";
        objectArray[33] = "%y\u0005\u0006^\u0002)}Y\u000eZ\u0004i{\u0018\u0002G\f)|Y\u0002K\u0003&\u007f\u0012\u001d\u0004$\u0004w\u001a\u0002K\u0003#U\u0016\u0001K\n\"j";
        objectArray[34] = "\u000f\u0000#1p2\u0000\t#(Aj\u001f2)4!j\u0002\u0005@s-g\u0007\u000b&vp0\u0004j";
        objectArray[35] = "\u0017M Y\u0006\u0002\u0012R(\u00196\u001a\u0005W>\f[,\u0017H .P,\u0017P.\u00136B\u0018GrWV\t@\u0011~";
        objectArray[36] = "\u001b\u0004\u001a*D?\u0006\u0001\u0015JL5\u0005\"H6_9\u001f\u0016^JJ9\u001aI\u0015;O&\u0012\t%";
        objectArray[37] = "\"=\u001eu?15.\tv\u0007-*9\u0010\u000eg;$(Wm>;-,l0k,|z\u0006?\u007fm+B";
        objectArray[38] = "GCITnY\u0006QI\u000b\u0001N|\u0000D\u000ebV\u0006\u0005BVo'@Z\u001fPp]E\\G]\u0001";
        objectArray[39] = "D,ExA=\u0012>\u0015$9x/<Po\\8J,I`GTC(XzU1S1Wa9";
        objectArray[40] = "c\u0011!!m\u001e!\u0012+#\u0017\u001b3\u0003\rx~\u0004\u0017\u0019.G~\u001c>\u007f\u007fcn\u0005!\u0004\"bf\u001a^A.f&X4N:'q`";
        objectArray[41] = "\u0017zTWSc\u0012e\\\u0017c{\u0005`J\u0002\u000eM\u0017\u007fT \u0005V\u0017e^gRt\u0015*\t\u0007\u0019,C&";
        objectArray[42] = "Hhz`\u0016F\u0017-ves\u001bG.gm\u001a\u0006`<zds\u001b^%ze\u0016\u000bG*a\t";
        objectArray[43] = "c\u0013N{\u000f:\"\u0015Y{nl7\b{{\u0012c;\u0012LX\u0003c3\nBu\u0014\u00031\u001e@k_:>\u0017@rn";
        objectArray[44] = "\u00022\u00015\u0014\u0018[<\u000f&h\u0416<s\u001d9UKQs\u00117\tt\u0002/\u0006gP\u001e\r;G0h";
        objectArray[45] = "+E\u001bOvr=\u0017X\u001bMm>v\u001f\u001c6a#ReJ!`&O\u0003O|7%.";
        objectArray[46] = "jru;hW(q\u007f9\u0012F:`Yb{MW!j|wV,|kth)";
        objectArray[47] = "\u0003@fn \n\u0006Wp.\u001f\u000e\nWF2d\u001dgN0?c\u0013\tQd%ea";
        objectArray[48] = "c\u001dq\r[9uO2Y`(`\n\u000fZ\f?}\u001a3N\u0019}pv";
        objectArray[49] = "^^o\u0000[\u001e\u001dJ~\t`\u019ed\u001cr\f\u0003\u001b\u0002\u0019/[\u0000zZKgQX\u0010U_&\u0006`";
        objectArray[50] = "\"Kx\u0000z{cMo\u0000\u001b-vP^\u0014`>|IZ\u000er&CVr\u0002v9`,(\u0007x|aRj\u0004r~\u001b";
        objectArray[51] = "pp.]\u0014{ag{\tzkqos\u001f\u0006|fXh\u0003\u0011|g{\u0012\nGtue#U\u0002xp\u0000,\b\u0003 $j#\u001cBw\u001c";
        objectArray[52] = "04\n\u0001\u0006#9<H\u000bo\u051cR=\u000b\u0012\u0014b6*\u0018\u0005\u0017";
        objectArray[53] = "\u00168\u000brj]\u000b=\u0004\u0012bW\b\u001dNus[\u0018(N\u0012tPD>\bb`B\u000bE";
        objectArray[54] = "W\u000b\u001f(f0\u0014\u001f\u000e!]\u0555mI\u0002$>5\u000bL_s=T";
        objectArray[55] = "mA\u001f6P\u0016&\u0019I:n\b5C\tjn\u001f0_\u0004kR\u000b%\u001d\t";
        objectArray[56] = "%DiN\u0007\u00161V&5T\u000b v#T^\u000f&_\u0013\\A\u0007 I?X;_;C0T\u0002\u001e=T05";
        objectArray[57] = "*]\u0001i6[%T\u0001p\u0007\r,K:y{\u0002AY\tn9Y?O[-mb";
        objectArray[58] = "\u0012w5V2|\u0015&%OHa\u0016\u0010'^){\u001eK7\\8x\u001d.'E7cq";
        objectArray[59] = "4(>]K?w</Tp\u0380\u000ej#Q\u0013:ho~\u0006\u0010[";
        objectArray[60] = "Y\f\u001aO\u0014DT_X\u0006wPZYX\u00120@3\u0006I\u0013\u0014OU\u0003\u0014D\u0017.Y\f\u001aO\u0014DT_X\u0006w";
        objectArray[61] = "~s\u001a\u000e,R?u\r\u000eM\u0004*h/\u000e1\u000b&r\u0018,*\r;n\u0010\u0003\b\u0002!}\u0018\n7k+dK^#\u0001:s\u001e\nM";
        objectArray[62] = "\u000bP,jV6\u001bI#q:/\u0000l;pW),A'b:?\u001fX9c_/\u0006W\"\u000f";
        objectArray[63] = "q(]S|\u001a`?\b\u0007\u0012\u0015z#\u001d0\u007f\u001bp>\u001d+t;z>\u001d\u0010u\u0014\u001d6\n\u0014,Kc XWxp";
        objectArray[64] = "0\u0013\u0014/\u0000)7B\u00046z!+W\u0017;\u0016H?W\n8\u0016-/N\u0005#z+oA\b'\u001b,>Q\u0011]";
        objectArray[65] = "3.+M\u0001Yn\u007f!Ch\u035bR(-@\u000bE4-p\u0017\b";
        objectArray[66] = "R\u0015r>\u001b?MAh8i-Ptn8\b7X/~:\u00194[Jn#\u0016/7";
        objectArray[67] = "omA\r6;y?\u0002Y\r$zKZKq4\u0001=S_n$g8\u000e\bmE";
        objectArray[68] = ".\u000fHj`0>\u0016Gq\f>%\u0011Dfm39wW71:8\u0006Vlo9BLTco4$I\t4lU";
        objectArray[69] = "\u000b\u000eguQJJ\bpu0\u001c_\u0015A{U\u0016[\u000ffYY\u0015[\u0006gf0\u0015YUjxT\u001cH\u0018u\u001c";
        objectArray[70] = ")$'v\u001b\u0002,;/6+\u001a;>9#F(<(<F\u001a\u0015+tz&QM}x";
        objectArray[71] = "\fT\u007f\u0012+rUZq\u0001W\u02392\u0015c\u001ej!_\u0015o\u00106\u001e";
        objectArray[72] = "65c`am>'e*\u001a7,\u0000`wq;3/d}\u001am;'jp|hfpi\u0011";
        objectArray[73] = "\u001c\u001bA\u0002b\u0010C^M\u0007\u0007@\toO\u0017f_\u001f&\u001f\u0007kB\u0013@\u001aZ<Ar";
        objectArray[74] = "\u001c$m\u000eD\u0014\u00155 \u0011 \u001d\n\":\u0013\\\u001dz#)\u001eE\u001c\u001f30\u0011^pA#=\rA\u0016D~j\u000e ";
        objectArray[75] = "y'\u0003]!q~v\u0013D[ybc\u0000I7\u0010!w\u0001L:v$*VO[s&u\u001fU:twe\u0006/";
        objectArray[76] = "6#SR1,3<[\u0012\u00014$9M\u0007l\u0010/>]\u0018g4;\u000bM\u001ef\u00018%Tb0;4s\u000e\u0002{cb\u007f";
        Object[] objectArray2 = objectArray;
        objectArray[77] = "*eB\u001c#\u0002u$L\u0019DTOu\u0004P!\u0014*e\u001d_:x#a\fE(\u001d3x\u0003^D";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl13.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl13.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RusherhackImpl13.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl13.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RusherhackImpl13.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl13.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl13.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl13.a(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl13.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl13.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl13.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl13.b(1054305727612806L, 0L);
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
        Method method = RusherhackImpl13.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl13.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RusherhackImpl13.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl13.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl13.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl13.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl13.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl13.b(1054305727612806L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl13.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl13.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl13.b(1054305727612806L, 0L);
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
            if (c == '\u00df' || c == 'A' || c == '\u00fe' || c == '\u00c0') {
                field = RusherhackImpl13.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00df' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'A' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00fe' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl13.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00ff' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'j' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RusherhackImpl13.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl13" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl13.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RusherhackImpl13.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

