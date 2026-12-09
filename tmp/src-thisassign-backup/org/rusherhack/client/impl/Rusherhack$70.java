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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_265;
import net.minecraft.class_4076;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.system.IChunkProcessor$Processee;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Search;
import org.rusherhack.client.impl.ESP;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$70
implements IChunkProcessor$Processee {
    private static final long a = RusherhackImpl47.a(5568389906975111635L, 7901507361550740106L, MethodHandles.lookup().lookupClass()).a(186624973740458L);
    private static final long[] b;
    private static final Integer[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    private Rusherhack$70() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private Pair<class_2338, class_2338> string60(class_2338 class_23382) {
        boolean bl;
        class_2338 class_23383;
        class_2338 class_23384;
        block39: {
            String string;
            long l;
            block40: {
                class_2338 class_23385;
                class_2338 class_23386;
                int n;
                int n2;
                class_2338 class_23387;
                class_2338 class_23388;
                block37: {
                    int n3;
                    block38: {
                        int n4;
                        block35: {
                            block36: {
                                block33: {
                                    block34: {
                                        l = a ^ 0x65406A9C96C3L;
                                        string = Search.field608();
                                        Rusherhack$70 c_6B247F = this;
                                        class_2338 class_23389 = class_23382;
                                        if (string != null) {
                                            class_23382 = class_23389;
                                            try {
                                                if (!((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)204478465575825519L, (long)l), (Object)class_23382, (long)199069809707587952L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)204478465575825519L, (long)l), (Object)class_23382, (long)200612492297166740L, (long)l))).method_1110()) {
                                                    return null;
                                                }
                                            }
                                            catch (class_151 class_1512) {
                                                throw Rusherhack$70.a(class_1512);
                                            }
                                            class_23389 = class_23382;
                                        }
                                        class_23388 = class_23389.method_10084();
                                        class_23387 = class_23389.method_10074();
                                        CallSite callSite = Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)204478465575825519L, (long)l), (Object)class_23388, (long)199069809707587952L, (long)l);
                                        n3 = ((class_265)((Object)Rusherhack$70.b("X", (Object)callSite, (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)204478465575825519L, (long)l), (Object)class_23388, (long)200612492297166740L, (long)l))).method_1110();
                                        n2 = ((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)204478465575825519L, (long)l), (Object)class_23387, (long)199069809707587952L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)204478465575825519L, (long)l), (Object)class_23387, (long)200612492297166740L, (long)l))).method_1110();
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        n4 = n3;
                                                        if (string == null) break block33;
                                                        if (n4 != 0) break block34;
                                                    }
                                                    catch (class_151 class_1513) {
                                                        throw Rusherhack$70.a(class_1513);
                                                    }
                                                    n4 = n2;
                                                    if (string == null) break block33;
                                                }
                                                catch (class_151 class_1514) {
                                                    throw Rusherhack$70.a(class_1514);
                                                }
                                                if (n4 != 0) break block34;
                                                return null;
                                            }
                                            catch (class_151 class_1515) {
                                                throw Rusherhack$70.a(class_1515);
                                            }
                                        }
                                        catch (class_151 class_1516) {
                                            throw Rusherhack$70.a(class_1516);
                                        }
                                    }
                                    n4 = n2;
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (string == null) break block35;
                                                if (n4 == 0) break block36;
                                            }
                                            catch (class_151 class_1517) {
                                                throw Rusherhack$70.a(class_1517);
                                            }
                                            n4 = n3;
                                            if (string == null) break block35;
                                        }
                                        catch (class_151 class_1518) {
                                            throw Rusherhack$70.a(class_1518);
                                        }
                                        if (n4 == 0) break block36;
                                    }
                                    catch (class_151 class_1519) {
                                        throw Rusherhack$70.a(class_1519);
                                    }
                                    n4 = 4 ^ 5;
                                    break block35;
                                }
                                catch (class_151 class_15110) {
                                    throw Rusherhack$70.a(class_15110);
                                }
                            }
                            n4 = 0;
                        }
                        int n5 = n4;
                        try {
                            n = n5;
                            if (string == null) break block37;
                            if (n == 0) break block38;
                        }
                        catch (class_151 class_15111) {
                            throw Rusherhack$70.a(class_15111);
                        }
                        class_23384 = class_23388;
                        class_23383 = class_23387;
                        break block40;
                    }
                    n = n3;
                }
                try {
                    class_23386 = n != 0 ? class_23388 : class_23382;
                }
                catch (class_151 class_15112) {
                    throw Rusherhack$70.a(class_15112);
                }
                class_23384 = class_23386;
                try {
                    class_23385 = n2 != 0 ? class_23387 : class_23382;
                }
                catch (class_151 class_15113) {
                    throw Rusherhack$70.a(class_15113);
                }
                class_23383 = class_23385;
            }
            try {
                try {
                    bl = ((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)204478465575825519L, (long)l), (Object)class_23384.method_10084(), (long)199069809707587952L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)204478465575825519L, (long)l), (Object)class_23384.method_10084(), (long)200612492297166740L, (long)l))).method_1110();
                    if (string != null) {
                        if (bl) return null;
                    }
                    break block39;
                }
                catch (class_151 class_15114) {
                    throw Rusherhack$70.a(class_15114);
                }
                bl = ((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)204478465575825519L, (long)l), (Object)class_23383.method_10074(), (long)199069809707587952L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)204478465575825519L, (long)l), (Object)class_23383.method_10074(), (long)200612492297166740L, (long)l))).method_1110();
            }
            catch (class_151 class_15115) {
                throw Rusherhack$70.a(class_15115);
            }
        }
        try {
            if (!bl) return new Pair<class_2338, class_2338>(class_23384, class_23383);
            return null;
        }
        catch (class_151 class_15116) {
            throw Rusherhack$70.a(class_15116);
        }
    }

    private int field416(class_2338 class_23382, class_2338 object) {
        int n;
        block35: {
            int n2;
            block36: {
                String string;
                Object object2;
                long l;
                block33: {
                    block34: {
                        block31: {
                            block32: {
                                block29: {
                                    block30: {
                                        l = a ^ 0x73920ED2782L;
                                        Rusherhack$70 c_6B247F = object2;
                                        object2 = object;
                                        object = c_6B247F;
                                        n2 = 3 & 4;
                                        string = Search.field608();
                                        try {
                                            try {
                                                try {
                                                    n = ((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)class_23382.method_10095(), (long)-5511738992802813903L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)class_23382.method_10095(), (long)-5509637893337813291L, (long)l))).method_1110();
                                                    if (string == null) break block29;
                                                    if (n == 0) {
                                                    }
                                                    break block30;
                                                }
                                                catch (class_151 class_1512) {
                                                    throw Rusherhack$70.a(class_1512);
                                                }
                                                n = ((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)((class_2338)object2).method_10095(), (long)-5511738992802813903L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)((class_2338)object2).method_10095(), (long)-5509637893337813291L, (long)l))).method_1110() ? 1 : 0;
                                                if (string == null) break block29;
                                            }
                                            catch (class_151 class_1513) {
                                                throw Rusherhack$70.a(class_1513);
                                            }
                                            if (n != 0) break block30;
                                        }
                                        catch (class_151 class_1514) {
                                            throw Rusherhack$70.a(class_1514);
                                        }
                                        ++n2;
                                    }
                                    n = ((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)class_23382.method_10078(), (long)-5511738992802813903L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)class_23382.method_10078(), (long)-5509637893337813291L, (long)l))).method_1110() ? 1 : 0;
                                }
                                try {
                                    try {
                                        try {
                                            if (string == null) break block31;
                                            if (n == 0) {
                                            }
                                            break block32;
                                        }
                                        catch (class_151 class_1515) {
                                            throw Rusherhack$70.a(class_1515);
                                        }
                                        n = ((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)((class_2338)object2).method_10078(), (long)-5511738992802813903L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)((class_2338)object2).method_10078(), (long)-5509637893337813291L, (long)l))).method_1110() ? 1 : 0;
                                        if (string == null) break block31;
                                    }
                                    catch (class_151 class_1516) {
                                        throw Rusherhack$70.a(class_1516);
                                    }
                                    if (n != 0) break block32;
                                }
                                catch (class_151 class_1517) {
                                    throw Rusherhack$70.a(class_1517);
                                }
                                ++n2;
                            }
                            n = ((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)class_23382.method_10072(), (long)-5511738992802813903L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)class_23382.method_10072(), (long)-5509637893337813291L, (long)l))).method_1110() ? 1 : 0;
                        }
                        try {
                            try {
                                try {
                                    if (string == null) break block33;
                                    if (n == 0) {
                                    }
                                    break block34;
                                }
                                catch (class_151 class_1518) {
                                    throw Rusherhack$70.a(class_1518);
                                }
                                n = ((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)((class_2338)object2).method_10072(), (long)-5511738992802813903L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)((class_2338)object2).method_10072(), (long)-5509637893337813291L, (long)l))).method_1110() ? 1 : 0;
                                if (string == null) break block33;
                            }
                            catch (class_151 class_1519) {
                                throw Rusherhack$70.a(class_1519);
                            }
                            if (n != 0) break block34;
                        }
                        catch (class_151 class_15110) {
                            throw Rusherhack$70.a(class_15110);
                        }
                        ++n2;
                    }
                    n = ((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)class_23382.method_10067(), (long)-5511738992802813903L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)class_23382.method_10067(), (long)-5509637893337813291L, (long)l))).method_1110() ? 1 : 0;
                }
                try {
                    try {
                        try {
                            if (string == null) break block35;
                            if (n == 0) {
                            }
                            break block36;
                        }
                        catch (class_151 class_15111) {
                            throw Rusherhack$70.a(class_15111);
                        }
                        n = ((class_265)((Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("X", (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)((class_2338)object2).method_10067(), (long)-5511738992802813903L, (long)l), (Object)Rusherhack$70.b("E", (Object)Globals.mc, (long)-5505907359703334610L, (long)l), (Object)((class_2338)object2).method_10067(), (long)-5509637893337813291L, (long)l))).method_1110() ? 1 : 0;
                        if (string == null) break block35;
                    }
                    catch (class_151 class_15112) {
                        throw Rusherhack$70.a(class_15112);
                    }
                    if (n == 0) {
                        // empty if block
                    }
                }
                catch (class_151 class_15113) {
                    throw Rusherhack$70.a(class_15113);
                }
            }
            n = ++n2;
        }
        return n;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void process(class_1923 var1_1, boolean var2_2) {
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

    private static /* synthetic */ boolean lambda$process$0(class_1923 object, class_2338 object2) {
        int n;
        block10: {
            int n2;
            block11: {
                long l = a ^ 0xB110D362089L;
                String string = Search.field608();
                class_1923 class_19232 = object;
                object = object2;
                object2 = class_19232;
                try {
                    try {
                        try {
                            try {
                                n = class_4076.method_18675(((class_2382)object).method_10263());
                                n2 = ((class_1923)object2).field_9181;
                                if (string == null) break block10;
                                if (n == n2) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw Rusherhack$70.a(class_1512);
                            }
                            n = class_4076.method_18675(((class_2382)object).method_10260());
                            n2 = ((class_1923)object2).field_9180;
                            if (string == null) break block10;
                        }
                        catch (class_151 class_1513) {
                            throw Rusherhack$70.a(class_1513);
                        }
                        if (n == n2) {
                        }
                        break block11;
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$70.a(class_1514);
                    }
                    return (3 & 5) != 0;
                }
                catch (class_151 class_1515) {
                    throw Rusherhack$70.a(class_1515);
                }
            }
            n = 0;
            n2 = 1;
        }
        return n != 0;
    }

    private Pair<class_2338, class_2338> field513(class_2338 class_23382) {
        Pair<class_2338, class_2338> pair;
        block22: {
            Rusherhack$70 c_6B247F;
            block23: {
                String string;
                block20: {
                    block21: {
                        block18: {
                            block19: {
                                block16: {
                                    block17: {
                                        long l = a ^ 0x73C1803824BBL;
                                        string = Search.field608();
                                        c_6B247F = this;
                                        pair = this = c_6B247F.string60(class_23382);
                                        try {
                                            try {
                                                if (string == null) break block16;
                                                if (pair == null) break block17;
                                            }
                                            catch (class_151 class_1512) {
                                                throw Rusherhack$70.a(class_1512);
                                            }
                                            return this;
                                        }
                                        catch (class_151 class_1513) {
                                            throw Rusherhack$70.a(class_1513);
                                        }
                                    }
                                    pair = this = c_6B247F.string60(class_23382.method_10084());
                                }
                                try {
                                    try {
                                        if (string == null) break block18;
                                        if (pair == null) break block19;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Rusherhack$70.a(class_1514);
                                    }
                                    return this;
                                }
                                catch (class_151 class_1515) {
                                    throw Rusherhack$70.a(class_1515);
                                }
                            }
                            pair = this = c_6B247F.string60(class_23382.method_10074());
                        }
                        try {
                            try {
                                if (string == null) break block20;
                                if (pair == null) break block21;
                            }
                            catch (class_151 class_1516) {
                                throw Rusherhack$70.a(class_1516);
                            }
                            return this;
                        }
                        catch (class_151 class_1517) {
                            throw Rusherhack$70.a(class_1517);
                        }
                    }
                    pair = this = c_6B247F.string60(class_23382.method_10086(2));
                }
                try {
                    try {
                        if (string == null) break block22;
                        if (pair == null) break block23;
                    }
                    catch (class_151 class_1518) {
                        throw Rusherhack$70.a(class_1518);
                    }
                    return this;
                }
                catch (class_151 class_1519) {
                    throw Rusherhack$70.a(class_1519);
                }
            }
            pair = c_6B247F.string60(class_23382.method_10087(2));
        }
        return pair;
    }

    @Override
    public boolean isActive() {
        boolean bl;
        block15: {
            block14: {
                ESP module_4CD29A;
                String string;
                block13: {
                    long l = a ^ 0x2A311FCB19CL;
                    string = Search.field608();
                    try {
                        module_4CD29A = ESP.field183;
                        if (string == null) break block13;
                        if (module_4CD29A != null) {
                        }
                        break block14;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$70.a(class_1512);
                    }
                    module_4CD29A = ESP.field183;
                }
                try {
                    try {
                        try {
                            try {
                                bl = module_4CD29A.isToggled();
                                if (string == null) break block15;
                                if (bl) {
                                }
                                break block14;
                            }
                            catch (class_151 class_1513) {
                                throw Rusherhack$70.a(class_1513);
                            }
                            bl = (Boolean)ESP.field183.invoke46.getValue();
                            if (string == null) break block15;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$70.a(class_1514);
                        }
                        if (bl) {
                        }
                        break block14;
                    }
                    catch (class_151 class_1515) {
                        throw Rusherhack$70.a(class_1515);
                    }
                    return (5 >> 2) != 0;
                }
                catch (class_151 class_1516) {
                    throw Rusherhack$70.a(class_1516);
                }
            }
            bl = false;
        }
        return bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        e = new Object[111];
        f = new String[111];
        Rusherhack$70.a();
        d = new HashMap(13);
        long l = a ^ 0x4A1B39B5447CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long[] lArray = new long[2];
        int n = 0;
        String string = "\u00c1\u0013\u0001\u00ae\u00c3\u00ae\u00e8\u000b\u0089\b\u00d9~Xl\u00f7K";
        int n2 = "\u00c1\u0013\u0001\u00ae\u00c3\u00ae\u00e8\u000b\u0089\b\u00d9~Xl\u00f7K".length();
        int n3 = 0;
        do {
            byte[] byArray3 = string.substring(n3, n3 += 8).getBytes("ISO-8859-1");
            int n4 = n++;
            long l2 = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
            byte[] byArray4 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
            lArray[n4] = ((long)byArray4[0] & 0xFFL) << 56 | ((long)byArray4[1] & 0xFFL) << 48 | ((long)byArray4[2] & 0xFFL) << 40 | ((long)byArray4[3] & 0xFFL) << 32 | ((long)byArray4[4] & 0xFFL) << 24 | ((long)byArray4[5] & 0xFFL) << 16 | ((long)byArray4[6] & 0xFFL) << 8 | (long)byArray4[7] & 0xFFL;
        } while (n3 < n2);
        b = lArray;
        c = new Integer[2];
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x158B;
        if (c[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = b[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])d.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    d.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$70", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Rusherhack$70.c[n2] = n3;
        }
        return c[n2];
    }

    private static int a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Rusherhack$70.a(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$70" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 53;
            case 1 -> 29;
            case 2 -> 41;
            case 3 -> 24;
            case 4 -> 6;
            case 5 -> 14;
            case 6 -> 17;
            case 7 -> 51;
            case 8 -> 56;
            case 9 -> 7;
            case 10 -> 4;
            case 11 -> 46;
            case 12 -> 32;
            case 13 -> 18;
            case 14 -> 2;
            case 15 -> 39;
            case 16 -> 35;
            case 17 -> 38;
            case 18 -> 27;
            case 19 -> 30;
            case 20 -> 34;
            case 21 -> 19;
            case 22 -> 23;
            case 23 -> 60;
            case 24 -> 28;
            case 25 -> 61;
            case 26 -> 26;
            case 27 -> 16;
            case 28 -> 12;
            case 29 -> 44;
            case 30 -> 36;
            case 31 -> 22;
            case 32 -> 3;
            case 33 -> 45;
            case 34 -> 13;
            case 35 -> 8;
            case 36 -> 15;
            case 37 -> 58;
            case 38 -> 1;
            case 39 -> 5;
            case 40 -> 50;
            case 41 -> 10;
            case 42 -> 9;
            case 43 -> 25;
            case 44 -> 43;
            case 45 -> 11;
            case 46 -> 0;
            case 47 -> 20;
            case 48 -> 59;
            case 49 -> 55;
            case 50 -> 62;
            case 51 -> 49;
            case 52 -> 63;
            case 53 -> 42;
            case 54 -> 48;
            case 55 -> 52;
            case 56 -> 47;
            case 57 -> 40;
            case 58 -> 31;
            case 59 -> 57;
            case 60 -> 21;
            case 61 -> 33;
            case 62 -> 54;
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
        Rusherhack$70.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "n:7B\u0014yr 5\u001e\u000emb#~\u000f\ned&$B\u000faq$~\u04d6";
        objectArray[1] = "F>@&5\u000bF>Wz9\u0004\\uWd9\u0011[\u0004\u0005=i";
        objectArray[2] = "tYa\u0017A\u0016hCcK[\u0002x@(Z\\\u0011~\u0005u\\G\u0017rEa\u0017`\u0006o_oWT";
        objectArray[3] = "b\u001b\tW}\fi\u0014\u0018\u0018\u001c\u0002b\u001f\u001cB";
        objectArray[4] = "4:Bb)l( @>3x8#\u000b/7p>&Qb2t+$\u000b\u033c";
        objectArray[5] = "ViOjOw]f^%2oNaWl";
        objectArray[6] = "B@ihj+IOx'\u0006(GMzh*";
        objectArray[7] = Boolean.TYPE;
        Rusherhack$70.f[7] = "java/lang/Boolean";
        objectArray[8] = "\u001f#h`Rf\u00039j<Hr\u0013:!-Lz\u0015?{`I~\u0000=!\u019f";
        objectArray[9] = "M[hPC>QAj\fY*AB!\u001d^9G\u0007|\u001bE?KGhPs$MEj\u001f_\u0018G]{\u0017_,";
        objectArray[10] = "\u0018$<(\u001f\b\u0004>>t\u0005\u001c\u0014=ue\u0001\u0014\u00128/(\f\r\u001ex=c\f\t\u0002$>(\u0000\u0012\u0013#7cC)\u00181<j\b\u001c\u0015:>K\u0002\u0019\u0002:>";
        objectArray[11] = "l\u000f6\u0012v\u0001l\u000f!Nz\u000evD!Pz\u001bq5t\u000f#";
        objectArray[12] = "% qZT)% f\u0006X&?kf\u0018X38\u001a7G\nx";
        objectArray[13] = "\u00058\u0016B*F\u00058\u0001\u001e&I\u001fs\u0001\u0000&\\\u0018\u0002PZ\u007f\u001f";
        objectArray[14] = "\u0019:w%dw\u0019:`yhx\u0003q`ghm\u0004\u00000:9";
        objectArray[15] = "%F\n%^x%F\u001dyRw?\r\u001dgRb8|L=\u0006";
        objectArray[16] = "amMm<%amZ10*{&Z/0?|W\bzc~";
        objectArray[17] = ")]\u0019&g#5G\u001bz}7%DPky?#A\n&t&/\u00019dz4'C\r";
        objectArray[18] = "\u0014\u0002\u001e3\u001c\u0004\n\n\u0004|s\u0003\f\u0002\u0011\u001e[\u0002\n";
        objectArray[19] = "Y\\He\u0002[EFJ9\u0018OUE\u0001(\u001cGS@[e\u0019CFB\u00019\u0015@RK]e\u0551";
        objectArray[20] = Void.TYPE;
        Rusherhack$70.f[20] = "java/lang/Void";
        objectArray[21] = "5XQxel)BS$\u007fx9A\u00185{p?DBx~t*F\u0018\u040a";
        objectArray[22] = "Ss\nf=3Ss\u001d:1<I8\u001d$1)NIOqbi";
        objectArray[23] = Integer.TYPE;
        Rusherhack$70.f[23] = "java/lang/Integer";
        objectArray[24] = "_u)\u0005\fOCo+Y\u0016[Sl`H\u0012SUi:\u0005\u0540";
        objectArray[25] = "3|<mA:\u0005Y<mVf\tV&&Vx\tC!W\u0007'[\bi";
        objectArray[26] = "H\te{O!H\tr'C.RBr9C;U3#f\u001a";
        objectArray[27] = "\u001d\u0011\u000482S\u0003\u0019\u001ewPO\u0004\u0004";
        objectArray[28] = "\u0012(drSw\f ~=>m\u0014%wp\tk\u0017'";
        objectArray[29] = "w\u00076}$Bw\u0007!!(MmL!?(Xj=pkx\u0013";
        objectArray[30] = "J:?Kr`J:(\u0017~oPq(\t~zW\u0000y]-?";
        objectArray[31] = "w{/5{\u0007is5z3\u0007sy-=:\u001c3J+11\u001b~{-1";
        objectArray[32] = "\u0000\u00164\u0005\u0019\u000b\u001c\f6Y\u0003\u001f\f\u000f}H\u0004\f\nJ N\u001f\n\u0006\n4\u0005.\u0010\u001a\t\u0000N\u001f\n\u0006\n4";
        objectArray[33] = "7Oc``z+Ua<zn;V*-}}=\u0013w+f{1Sc`\\z5_a<Aj,Im u";
        objectArray[34] = "x}2',dsr#hOift";
        objectArray[35] = "5\n4}\u001f15\n#!\u0013>/A#?\u0013+(0rfK";
        objectArray[36] = Double.TYPE;
        Rusherhack$70.f[36] = "java/lang/Double";
        objectArray[37] = "\"{m>aZ>aob{N.b$s|]('\u007fdzC>'Zqz]";
        objectArray[38] = "q-\u001aV2\ro%\u0000\u0019T\u0019h$!Vl";
        objectArray[39] = "{}P\u0002X$euJM?%tnG\u0017\u0019#";
        objectArray[40] = "\u0018n\u001dLXy.K\u001dLO%\"D\u0007\u0007O;\"Q\u0000v\u001eoq\u0014H";
        objectArray[41] = "/\u000eX=~2$\u0001Ir\u001901\nI9\"";
        objectArray[42] = "\u001fQ\u0006{R[\u001fQ\u0011'^T\u0005\u001a\u00119^A\u0002k@f\u0007\u0000";
        objectArray[43] = "_R\u0001e}\"_R\u00169q-E\u0019\u0016'q8BhA{'}";
        objectArray[44] = "\u000b:\u001d`J>\u001e&P./o\f5-*E6\u0003 _u_b^Y\u0010\u007f\u00177P7N,Ag`";
        objectArray[45] = "\n\u001fTs\u000f\u0018\u0018\t\bso\u04cef\u0016S0S\u0003X\u001e\u0017.\u0000j";
        objectArray[46] = "!\u001eYto\u0017qD\u0000c\u0014\u0016i[\u000bmo{*LRjm\tuV\u00067\u0014F\u007f\u001eS9z\u0018,H\u0003\t";
        objectArray[47] = "k[4)b\f7Eo![\u001c?V\u000f-?\u000e?*k.k\u0010+X44?MR";
        objectArray[48] = "\\\\h7V\u0001H\u0006~.8%lqH\u00178\u0011UT\u007f\"E\u0005\u000fBf";
        objectArray[49] = "\u000eRLmC<^\b\u0015z85R\u0016\u0017wT\u0007\u0006RO!\u0005P\u000eRLmC<^\b\u0015z8";
        objectArray[50] = "L=p\u000e:s\u001a:wT[#C5pS\f|\u001bh-?4/\\dtS91Y2";
        objectArray[51] = "\u001eF\u0002(\u001f\u0012HA\u0005r~B\u0011N\u0002u)\u001dI\u0013^\u0019\u0011N\u000e\u001f\u0006u\u001cP\u000bI";
        objectArray[52] = "R\u0012z>\u000bD^N:?iVZCbl>\u0001\u0005\u001e9\u0000VHJD\u007fi\fY\u0004\u0016";
        objectArray[53] = "laj!\u0018hjf1'}\u022f\u0003+mq\u0000mo{7(\u0017\u0016>um{Mx`&;+}vop(r\u0010*`s4J";
        objectArray[54] = "KE\u0018{\u0013rK^B\u001d\u021bCE\u000fC`Q/\u0015U\u001aw*:\u001d\u000b\u0013z\u00148\u0018E\u001e\u001d";
        objectArray[55] = "Lq(i<\u000b\u000bzrj^\u001d\u0017&}d7\u0011.(}t3wM.!8n\u0019\u0013}wh^";
        objectArray[56] = "\fmk:JqXqv{{i\bqff\u0017[\\4>>{m\\4by\u0011o\u000509\u0001";
        objectArray[57] = "\u001d[9T\fmA\u001a=Tk\u022f#\\|O\u0000p\\\bjSR";
        objectArray[58] = "L\u0014p\u001e{l\\\u0014|\u001cAxA\b^\u0017%\u0011O\te\u0018'|Q\u0007g\u0011A,B\\&C/r\u0011\nvs";
        objectArray[59] = "\u0003/X\u0011\u0003M\u00119\u0004\u0011c\u0218o*]\u0012\u0007G\u0005(\u0004\u0016\\?\u0002p\u001d\u0017\n\u0001\n4\u0003Dc";
        objectArray[60] = "\u0000\nr+X\u0016PP+<#\u001f\\N)1O-\b\nqf\u001dz^P7jC\u0016SN2<#K\t\t4-O\u001bSP#V";
        objectArray[61] = "~H4ip{,\u00170w\u001cdp[4rpV&\u001ej-#\u0001rE*)|m\u007f[/\u007f\u001c";
        objectArray[62] = "f#:\u001a,e:b>\u001aK\u02a5X{p\u0005&?%kp\t$";
        objectArray[63] = "J\re}dbJ\u0016?\u001b4S\r\u0001lu79\u001e\r}\u001b%-\u001c\u0011oq6!\r\u007f";
        objectArray[64] = "pjK/\b=dl\u0017ln$y/\u001aq\u0002\u0016/c@'TA)<B'^/wo\u0014wn";
        objectArray[65] = "D\u0017?N\u0015 T\u00173L/'H\u0002?]B\u001cKg<AR7T[5LE!%Z7\u001b\u001emK\u0004dMN]";
        objectArray[66] = "om9:HL?7`-3E3)b _wgm8y\b 17|{SL<)y-3";
        objectArray[67] = "bx\u0018KV?>9\u001cK1\u0554\\$^^V.%x\\\u0002Z";
        objectArray[68] = "u\u001bTq$~)ZPqC\u052eK\u001f\u00011r.%ARg\"";
        objectArray[69] = "S\u001awG\bb\u0003@.Psk\u000f^,]\u001fY[\u001at\u0004L\u000eS\u001awG\bb\u0003@.Ps";
        objectArray[70] = "t^s\u001dy:(\u001fw\u001d\u001e\u04cdJ\u0001w\u000f%jt\u000e;\u000fp";
        objectArray[71] = "3&+)|(c|r>\u0007!obp3k\u0013;&(k7D3&+)|(c|r>\u0007";
        objectArray[72] = "`>\u0015\u001b\u0019M2a\u0011\u0005uRn-\u0015\u0000\u0019`:kO]N7>>MVEY`m\u001b\u0006u";
        objectArray[73] = "E\u0012V;~3P\u000e\u001bu\u001bbB\u001d//\u007f\u000bL\u001c\u0014 }fR\u0012\u0016)\u001b6AIW{uh\u0012\u001f\u0007K";
        objectArray[74] = "&TC\t-=f\u0002N\u0003L86\u0013\u001f\u0002 \nb_AZq]4\r\u0001Y,19\u0013\u0004\u000fL29\u0011C\u0005 ?'\u0014\u0015e";
        objectArray[75] = "F5\u0006|7UV5\n~\rC@#\u001dxlN\\E[{=K^7\u0004ai\u0016'x\u000e)<\u0018I&]\u007fl(";
        objectArray[76] = "&\u001da5\u0016#)\u0005rqx:*\u0003\u000fb\u001a-|\u0018co\u0004(*x`o\u0006o \u0014mq\u00039@";
        objectArray[77] = "\u0015WY;DJH\u001aWo*L\u001fVEdF~K\u0012\u0015:*Q\u0016\u0011\u001boTS\u000f[@\u0003RMI\u0014I}PT\u0003O%{N\u0012LF[yWX\u0017*]g\u0011\u0017\u001eT_~[LrRA8\u0014E\fPXrO)\nN\u001e=FW\bWTf*@\u0012G\u001e2W\u0014\u000eZ_\u0003";
        objectArray[78] = "G\u0010g\u001at\u001c\u0013\fz[E\u0004C\fjF)6\u0017I3\u0019E\\AH;\u0011+\u0002\u0012\u001ek!";
        objectArray[79] = "\u0012L%kpQ[Hr,\u0013]N\n|3\u007fo\u0019H&n+8I\f!d)\u0001_\u0012f2\u0013\t\u001bMa/\u007fYA\u0014vTzXNM-).DS\f\u001c";
        objectArray[80] = "J\u001aJV{'\u0010\u000b\u0004\u0004\u0002+\u0018\u0016[[n\u0019EV\n\u0003\u0002!\u0017\u0014\u0007\\n,\t\u0011Q<m,\u000bV[P`2\u000e\u0000;_m.\t\u0006A\r2*\u0017j";
        objectArray[81] = "\u0003O\u001215{\u0001J\\<R*\u0017ZdZh/JEW(75\u001e\u0018.";
        objectArray[82] = " \u001eAu\"Wa\u0005@wM]$\u0018>p'\u0015:\u001dL/=Agd\u0004 }F \u0016[:)\u001bY^Tz.\\+\u0001N.s%";
        objectArray[83] = "ME\u001c3\u00145XYQ}qwKCK=\u001cDBB,!\u001c\u007fM@A?\u0012}D&\u0011,I<\u0016HO\u007f\u001fl&";
        objectArray[84] = "\u000brA\u001d\u001dq[(\u0018\nfxW6\u001a\u0007\nJ\u0003rB_Z\u001d\u000brA\u001d\u001dq[(\u0018\nf";
        objectArray[85] = "CG0S}\u0019\u0013\u001diD\u0006\u0010\u001f\u0003kIj\"KG1\u0010>u\u001d\u001du\u0012f\u0019\u0010\u0003pD\u0006";
        objectArray[86] = "R{C*]@\u0002!\u001a=&I\u000e?\u00180J{Z{@h\u001c,R{C*]@\u0002!\u001a=&";
        objectArray[87] = "xO2o\u0019ybD$4t`o\u000e$\u000bNl2\u001d!y\u0011vf@X";
        objectArray[88] = "\u00110\u00103XkMq\u00143?\u00fc/o\u0014!\u0004;\u0011`X!Q";
        objectArray[89] = "\u000e\f\u0017\r>\n\\S\u0013\u0013R\u0015\u0000\u001f\u0017\u0016>'TYOIlp\u0016X\u000eK8\u0013\t\b\u001a\u0017R";
        objectArray[90] = "YhLi(6\t2\u0015~S?\u0005,\u0017s?\rQhO$oZYhLi(6\t2\u0015~S";
        objectArray[91] = "\u000f\" \u0019\u0001y\u0004$e\u0016ju\u0012!\u0000\u000e\u000ei\u0019]1\u0005\u0014(\u00141<\u001b\u0011~t";
        objectArray[92] = "ZWyWisOK4\u0019\f0PF$'c)O\b)Kn7J^I";
        objectArray[93] = "C\u0015n\u0017;\u0016Y\u001exLV\tP_B\u001e&\u00159\u0019kKgYWG8\u001d7i";
        objectArray[94] = "[\u0003m^qH[\u001878\u03b3yUI6E3\u0015\u0005\u0013oRHH\\JpC$\u0018\u0006\u0013g8'\u001b\u001aMmT*\u0005\u001f\u001b\r";
        objectArray[95] = "s\u0007(W\n%/F,Wm\u0187M\u0000+\u0015\u0015\"-\\j\u0011\u0015";
        objectArray[96] = "QT\nE>9SQDHYhEA\u007f.cm\u0018^O\\<wL\u00036";
        objectArray[97] = ";\u0004\u0018>jna\u0015Vl\u0013bi\b\t3\u007fP4OSl\u00136<O\u0014/\u007fff\u0016\u0003T\"==K\n=k9j\fi";
        objectArray[98] = "\t\u000eAoYlUOEo>\u02567N\u0001h\u0001cE\u000f\u001ai\u0003";
        objectArray[99] = "0\u0016qf)\u0017%\n<(LN'\u0018;\u007f0H!u;'&K6\n!,0\u0010[";
        objectArray[100] = "m>]!z\u0013m%\u0007G\u04ec\"ct\u0006:8N3._-C[;pV }Y>>[G";
        objectArray[101] = "n\u007f\u001c\rYF~\u007f\u0010\u000fcRcc{Z\t\u000blv\t\u0005\u0013_1\u000fF\u000f[\n?a\u0018\\\rZ\u000f";
        objectArray[102] = "su\u0011~\rJ/4\u0015~j\u04f2MrTe\u0001W2&ByS";
        objectArray[103] = "\u0014-\u001c1@\u0002E)\u0000%y\u0522/|]>\u000bUJ;\u001d3\u000bm";
        objectArray[104] = "C\u0003\u0007sw\u0018\u0013Y^d\f\u0011\u001fG\\i`#K\u0003\u0004>3t\u001dYB2l\u0018\u0010GGd\fEJ\u0000Au`\u0015\u0010YV\u000e";
        objectArray[105] = "[\u0018z\u0006dV\u0018Q4V[\u0007\u001fucX4\u0002\tE\u0004\n4^U\u0019jTg\b\u0005)";
        objectArray[106] = "uV?M7{%\ffZLr)\u0012dW @}_8\rq\u00178_\u007f]2+4\u0011cILx&\u00108P u8\u0015n0";
        objectArray[107] = "N;U\rc\u0007Br\u001cG\u0002\u001eOKLC~EF7@\u001f>D";
        objectArray[108] = "9XI\u001db\u0004-\u0002_\u0004\f\u0014-AL\u0002wynV\u0015\u0005u\u000b1LAX\fD;\u0004\u0014Vb\u001ahRDf";
        objectArray[109] = "\u001eZ8kv*\u001c\u0003<0\u000e%\u0012\u001fahb\u0017NR?\u000f?xD\u001ezco\"\u001d\t\u0001n7y\u001b\u001bkln}@c";
        Object[] objectArray2 = objectArray;
        objectArray[110] = "yE\nC0;)\u001fSTK2%\u0001QY'\u0000qE\u000b\u0000wW'\u001fO\u0002+;*\u0001JTK";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$70.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$70.e[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$70.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$70.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$70.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$70.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$70.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$70.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$70.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$70.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$70.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$70.b(234824203255434L, 0L);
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
        Method method = Rusherhack$70.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$70.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$70.a(l, l2);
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
                clazz3 = Rusherhack$70.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$70.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$70.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$70.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$70.b(234824203255434L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$70.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$70.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$70.b(234824203255434L, 0L);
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
            if (c == 'E' || c == '\u00c4' || c == 'h' || c == 'K') {
                field = Rusherhack$70.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'E' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00c4' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$70.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'X' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'o' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$70.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$70" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$70.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$70.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

