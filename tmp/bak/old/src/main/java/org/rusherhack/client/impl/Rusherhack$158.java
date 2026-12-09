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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2480;
import net.minecraft.class_4587;
import org.rusherhack.client.api.render.IRenderer3D;
import org.rusherhack.client.impl.Rusherhack$44;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.AutoSorter;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$158
extends Rusherhack$44 {
    private List<class_1799> string107;
    public final /* synthetic */ AutoSorter field151;
    private class_1799 field49;
    private static final long b = RusherhackImpl47.a(942231512932628256L, -6227563171471368705L, MethodHandles.lookup().lookupClass()).a(249213396041612L);
    private static final String[] c;
    private static final String[] d;
    private static final Map e;
    private static final Object[] i;
    private static final String[] j;

    public boolean method53() {
        long l = b ^ 0x1EF0C1476A54L;
        Rusherhack$158 c_ED1992 = callSite;
        CallSite callSite = Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("\u00fe", (Object)c_ED1992, (long)-8677486242991512134L, (long)l), (long)-8676515376748506025L, (long)l);
        CallSite callSite2 = Rusherhack$158.c("d", (long)-8677983596251582151L, (long)l);
        while (Rusherhack$158.c("\u00fe", (Object)callSite, (long)-8678702992224138467L, (long)l) != false) {
            Object object = Rusherhack$158.c("\u00fe", (Object)((class_1799)((Object)Rusherhack$158.c("\u00fe", (Object)callSite, (long)-8679311503951674490L, (long)l))), (long)-8680686658290607447L, (long)l);
            while (object != false) {
                object = 3 >> 2;
                if (callSite2 != null) continue;
                return (boolean)object;
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private boolean string80(List<class_1799> list, List<class_1799> list2) {
        Object object;
        block21: {
            Object object2;
            Object object3;
            Object object5;
            CallSite callSite;
            long l;
            block18: {
                block19: {
                    l = b ^ 0x28C58DA89BCFL;
                    callSite = Rusherhack$158.c("d", (long)8505801958969180322L, (long)l);
                    Rusherhack$158 c_ED1992 = object5;
                    try {
                        try {
                            Object object2 = Rusherhack$158.c("\u00fe", list, (long)8506527752390618202L, (long)l);
                            object2 = Rusherhack$158.c("\u00fe", list2, (long)8506527752390618202L, (long)l);
                            if (callSite != null) break block18;
                            if (object3 != object2) {
                            }
                            break block19;
                        }
                        catch (class_151 class_1512) {
                            throw Rusherhack$158.c("d", (Object)class_1512, (long)8505425490090461778L, (long)l);
                        }
                        return 5 >> 3;
                    }
                    catch (class_151 class_1513) {
                        throw Rusherhack$158.c("d", (Object)class_1513, (long)8505425490090461778L, (long)l);
                    }
                }
                Object object3 = false;
                object3 = false;
            }
            CallSite callSite2 = object2;
            while (object3 < Rusherhack$158.c("\u00fe", list2, (long)8506527752390618202L, (long)l)) {
                block23: {
                    Object object4;
                    Object object6;
                    block20: {
                        block22: {
                            object5 = (class_1799)((Object)Rusherhack$158.c("\u00fe", list2, (int)var8_7, (long)8505078737052584019L, (long)l));
                            object6 = (class_1799)((Object)Rusherhack$158.c("\u00fe", list, (int)var8_7, (long)8505078737052584019L, (long)l));
                            try {
                                try {
                                    try {
                                        object4 = object5;
                                        if (callSite != null) break block20;
                                        object = Rusherhack$158.c("d", (Object)object4, (Object)object6, (long)8507565947869034611L, (long)l);
                                        if (callSite != null) break block21;
                                    }
                                    catch (class_151 class_1514) {
                                        throw Rusherhack$158.c("d", (Object)class_1514, (long)8505425490090461778L, (long)l);
                                    }
                                    if (!object) {
                                    }
                                    break block22;
                                }
                                catch (class_151 class_1515) {
                                    throw Rusherhack$158.c("d", (Object)class_1515, (long)8505425490090461778L, (long)l);
                                }
                                return 3 >> 2;
                            }
                            catch (class_151 class_1516) {
                                throw Rusherhack$158.c("d", (Object)class_1516, (long)8505425490090461778L, (long)l);
                            }
                        }
                        object4 = object5;
                    }
                    object5 = Rusherhack$158.c("\u00fe", (Object)object4, (long)8505872086014572531L, (long)l);
                    object6 = Rusherhack$158.c("\u00fe", (Object)object6, (long)8505872086014572531L, (long)l);
                    try {
                        try {
                            object3 = Rusherhack$158.c("\u00fe", (Object)object5, (Object)object6, (long)8505546536796517975L, (long)l);
                            if (callSite != null) continue;
                            if (object3 == false) {
                            }
                            break block23;
                        }
                        catch (class_151 class_1517) {
                            throw Rusherhack$158.c("d", (Object)class_1517, (long)8505425490090461778L, (long)l);
                        }
                        return (2 & 5) != 0;
                    }
                    catch (class_151 class_1518) {
                        throw Rusherhack$158.c("d", (Object)class_1518, (long)8505425490090461778L, (long)l);
                    }
                }
                object3 = ++var8_7;
            }
            object = true;
        }
        return object;
    }

    @Override
    public void string19(IRenderer3D object) {
        Rusherhack$158 c_ED1992 = object2;
        Object object2 = object;
        object = c_ED1992;
        super.string19((IRenderer3D)object2);
    }

    public void field286() {
        long l;
        block19: {
            block20: {
                Rusherhack$158 c_ED1992;
                block21: {
                    Rusherhack$158 c_ED19922;
                    Rusherhack$158 c_ED19923;
                    CallSite callSite;
                    block17: {
                        block18: {
                            l = b ^ 0x51ACF99D9EF8L;
                            callSite = Rusherhack$158.c("d", (long)8304027181426345365L, (long)l);
                            c_ED19923 = object;
                            try {
                                try {
                                    c_ED19922 = c_ED19923;
                                    if (callSite != null) break block17;
                                    if (Rusherhack$158.c("\u00fe", (Object)((Boolean)((Object)Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("\u00cb", (Object)Rusherhack$158.c("\u00cb", (Object)c_ED19922, (long)8296918535125903384L, (long)l), (long)8302654422351111004L, (long)l), (long)8303349323155359730L, (long)l))), (long)8303050518075427447L, (long)l) == false) break block18;
                                }
                                catch (class_151 class_1512) {
                                    throw Rusherhack$158.c("d", (Object)class_1512, (long)8304125349517594469L, (long)l);
                                }
                                Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("d", (Object)Rusherhack$158.c("\u00cb", (Object)c_ED19923, (long)8296918535125903384L, (long)l), (long)8304597315188113064L, (long)l), (Object)((long)Rusherhack$158.c("d", (long)8296376260229959942L, (long)l) + (String)((Object)Rusherhack$158.a("v", (int)32670, (long)(0x49E5CBE92B244FACL ^ l)))), (long)8303613294385608061L, (long)l);
                            }
                            catch (class_151 class_1513) {
                                throw Rusherhack$158.c("d", (Object)class_1513, (long)8304125349517594469L, (long)l);
                            }
                        }
                        c_ED19922 = c_ED19923;
                        Rusherhack$158 c_ED19924 = c_ED19923;
                        Rusherhack$158.c("\u00cf", (Object)c_ED19924, null, (long)8303272222602590789L, (long)l);
                        Rusherhack$158.c("\u00cf", (Object)c_ED19924, null, (long)8303445195278762411L, (long)l);
                    }
                    if (callSite == null) {
                        Object object = Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("\u00fe", (Object)c_ED19922, (long)8296408944400527421L, (long)l), (long)8303120799417114875L, (long)l);
                        if (Rusherhack$158.c("\u00fe", (Object)object, (long)8296548331040456625L, (long)l) != false) {
                            object = (class_1799)((Object)Rusherhack$158.c("\u00fe", (Object)object, (long)8295819012066326314L, (long)l));
                            Rusherhack$158.c("\u00cf", (Object)c_ED19923, (class_1799)object, (long)8303272222602590789L, (long)l);
                        }
                        try {
                            Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("d", (long)8304354237249243981L, (long)l), (Object)Rusherhack$158.c("d", (Object)Rusherhack$158.a("v", (int)6648, (long)(0x5AEB5C21C927A9CBL ^ l)), (long)8297239648230965964L, (long)l), (long)8296976543199450495L, (long)l);
                            if (callSite != null) break block19;
                            c_ED19922 = c_ED19923;
                        }
                        catch (class_151 class_1514) {
                            throw Rusherhack$158.c("d", (Object)class_1514, (long)8304125349517594469L, (long)l);
                        }
                    }
                    try {
                        try {
                            try {
                                if (Rusherhack$158.c("\u00cb", (Object)c_ED19922, (long)8303272222602590789L, (long)l) == null) break block20;
                                c_ED1992 = c_ED19923;
                                if (callSite != null) break block21;
                            }
                            catch (class_151 class_1515) {
                                throw Rusherhack$158.c("d", (Object)class_1515, (long)8304125349517594469L, (long)l);
                            }
                            if (!(Rusherhack$158.c("d", (Object)Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("\u00cb", (Object)c_ED1992, (long)8303272222602590789L, (long)l), (long)8296727266164814576L, (long)l), (long)8296792009702787968L, (long)l) instanceof class_2480)) break block20;
                        }
                        catch (class_151 class_1516) {
                            throw Rusherhack$158.c("d", (Object)class_1516, (long)8304125349517594469L, (long)l);
                        }
                        c_ED1992 = c_ED19923;
                    }
                    catch (class_151 class_1517) {
                        throw Rusherhack$158.c("d", (Object)class_1517, (long)8304125349517594469L, (long)l);
                    }
                }
                Rusherhack$158.c("\u00cf", (Object)c_ED1992, (List)((Object)Rusherhack$158.c("d", (Object)Rusherhack$158.c("\u00cb", (Object)c_ED1992, (long)8303272222602590789L, (long)l), (long)8304553656018878192L, (long)l)), (long)8303445195278762411L, (long)l);
            }
            Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("d", (long)8304354237249243981L, (long)l), (long)8295726330050037235L, (long)l);
        }
        try {
            if (Rusherhack$158.c("d", (long)8303524735908816260L, (long)l) != false) {
                Rusherhack$158.c("d", "ebXHK", (long)8297671499347360829L, (long)l);
            }
        }
        catch (class_151 class_1518) {
            throw Rusherhack$158.c("d", (Object)class_1518, (long)8304125349517594469L, (long)l);
        }
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Rusherhack$158(AutoSorter module_2EA83D, class_2338 class_23382, List object) {
        long l = b ^ 0x5BC50ADDC0ECL;
        Rusherhack$158 c_ED1992 = object2;
        Object object2 = object;
        Object object3 = object = c_ED1992;
        ((Rusherhack$158)object).field151 = module_2EA83D;
        Rusherhack$158.c("\u00cf", (Object)object3, null, (long)3255869923596444753L, (long)l);
        Rusherhack$158.c("\u00cf", (Object)object3, null, (long)3256042060398174143L, (long)l);
        Rusherhack$158.c("\u00fe", (Object)object3, (long)3257819762179872382L, (long)l);
    }

    /*
     * Exception decompiling
     */
    public boolean string70(class_1799 var1_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[TRYBLOCK]], but top level block is 25[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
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

    @Override
    public int string120() {
        long l = b ^ 0x2A471F6EF895L;
        return (int)Rusherhack$158.c("d", (int)Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("\u00b5", (long)1535829875152038960L, (long)l), (long)1533550029296880375L, (long)l), (float)0.25f, (long)1534667579004765326L, (long)l);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void field439(class_4587 class_45872) {
        CallSite callSite;
        Rusherhack$158 c_ED1992;
        long l;
        block7: {
            l = b ^ 0x13D11A24E9FDL;
            CallSite callSite2 = Rusherhack$158.c("d", (long)304158745311736464L, (long)l);
            c_ED1992 = callSite3;
            try {
                try {
                    callSite = Rusherhack$158.c("\u00cb", (Object)c_ED1992, (long)305792213523172672L, (long)l);
                    if (callSite2 != null) break block7;
                    if (callSite == null) return;
                }
                catch (class_151 class_1512) {
                    throw Rusherhack$158.c("d", (Object)class_1512, (long)304956696787777632L, (long)l);
                }
                callSite = Rusherhack$158.c("\u00cb", (Object)c_ED1992, (long)305792213523172672L, (long)l);
            }
            catch (class_151 class_1513) {
                throw Rusherhack$158.c("d", (Object)class_1513, (long)304956696787777632L, (long)l);
            }
        }
        try {
            if (Rusherhack$158.c("\u00fe", (Object)callSite, (long)297532623108839680L, (long)l) != false) {
                return;
            }
        }
        catch (class_151 class_1514) {
            throw Rusherhack$158.c("d", (Object)class_1514, (long)304956696787777632L, (long)l);
        }
        CallSite callSite3 = Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("\u00cb", (Object)Rusherhack$158.c("\u00b5", (long)297872302935763258L, (long)l), (long)304857951558150478L, (long)l), (long)298471569793520064L, (long)l), (long)299262337191753844L, (long)l);
        Rusherhack$158 c_ED19922 = c_ED1992;
        double d = (double)Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("\u00cb", (Object)c_ED19922, (long)297447166167062721L, (long)l), (long)304447995965020461L, (long)l) + 0.5;
        double d2 = (double)Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("\u00cb", (Object)c_ED19922, (long)297447166167062721L, (long)l), (long)297950203905830372L, (long)l) + 0.8;
        double d3 = (double)Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("\u00cb", (Object)c_ED19922, (long)297447166167062721L, (long)l), (long)298577151813980523L, (long)l) + 0.5;
        Rusherhack$158.c("d", (Object)class_45872, (Object)Rusherhack$158.c("\u00cb", (Object)c_ED1992, (long)305792213523172672L, (long)l), (double)(d - Rusherhack$158.c("\u00cb", (Object)callSite3, (long)304547760506720742L, (long)l)), (double)(d2 - Rusherhack$158.c("\u00cb", (Object)callSite3, (long)306149355043159240L, (long)l)), (double)(d3 - Rusherhack$158.c("\u00cb", (Object)callSite3, (long)299165168393735618L, (long)l)), (float)0.25f, (int)Rusherhack$158.c("\u00fe", (Object)Rusherhack$158.c("\u00cb", (Object)c_ED1992, (long)297447166167062721L, (long)l), (long)298805144193142199L, (long)l), (long)305924618652777020L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        i = new Object[92];
        j = new String[92];
        Rusherhack$158.b();
        e = new HashMap(13);
        long l = b ^ 0x3F4418587FACL;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        String[] stringArray = new String[2];
        int n = 0;
        String string = "\u00e0\u00e2\u00bd\u0080\u0005\u008fO\u00ee\u00c9\u0000\u00ab\u00c8\u001b\u00e7\u00fc\u00d3\u00d5\u00da\u00dd\u00e5e]\u00b6o\u00cf\u00fb!\u00a0\u008c\f@S\u0015h\u0001\u00a0\u00e5\u00fd!\u00fa!\u00b59\u0006\u00aa\u00cc\u00cd\u00bd-\u00dd\u001aO\u00ae\u0088H\u0081}<\u0015+O\u00f3\u0004oM\u00a55\u00dd\u00d9\u000b\u00e5v(\u00e2L\u0081`R\u0091?2:\u00f0(\u00df\u001a\u00c9\u0096\u0096\u00cd\u009d\u0002\u000e& '\u00a5\u009c\u001aJ\u00ef\u0081\u00a2\u0096\u0099eOhi\u00ea5d\t";
        int n2 = "\u00e0\u00e2\u00bd\u0080\u0005\u008fO\u00ee\u00c9\u0000\u00ab\u00c8\u001b\u00e7\u00fc\u00d3\u00d5\u00da\u00dd\u00e5e]\u00b6o\u00cf\u00fb!\u00a0\u008c\f@S\u0015h\u0001\u00a0\u00e5\u00fd!\u00fa!\u00b59\u0006\u00aa\u00cc\u00cd\u00bd-\u00dd\u001aO\u00ae\u0088H\u0081}<\u0015+O\u00f3\u0004oM\u00a55\u00dd\u00d9\u000b\u00e5v(\u00e2L\u0081`R\u0091?2:\u00f0(\u00df\u001a\u00c9\u0096\u0096\u00cd\u009d\u0002\u000e& '\u00a5\u009c\u001aJ\u00ef\u0081\u00a2\u0096\u0099eOhi\u00ea5d\t".length();
        int n3 = 72;
        int n4 = -1;
        while (true) {
            int n5 = ++n4;
            byte[] byArray3 = cipher.doFinal(string.substring(n5, n5 + n3).getBytes("ISO-8859-1"));
            stringArray[n++] = Rusherhack$158.a(byArray3).intern();
            if ((n4 += n3) >= n2) {
                c = stringArray;
                d = new String[2];
                break;
            }
            n3 = string.charAt(n4);
        }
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x4302;
        if (d[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$158", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = c[n2].getBytes("ISO-8859-1");
            Rusherhack$158.d[n2] = Rusherhack$158.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return d[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Rusherhack$158.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$158" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 42;
            case 1 -> 32;
            case 2 -> 36;
            case 3 -> 8;
            case 4 -> 35;
            case 5 -> 37;
            case 6 -> 63;
            case 7 -> 13;
            case 8 -> 61;
            case 9 -> 7;
            case 10 -> 58;
            case 11 -> 17;
            case 12 -> 12;
            case 13 -> 30;
            case 14 -> 40;
            case 15 -> 14;
            case 16 -> 31;
            case 17 -> 57;
            case 18 -> 62;
            case 19 -> 41;
            case 20 -> 9;
            case 21 -> 28;
            case 22 -> 15;
            case 23 -> 46;
            case 24 -> 45;
            case 25 -> 60;
            case 26 -> 19;
            case 27 -> 21;
            case 28 -> 2;
            case 29 -> 23;
            case 30 -> 39;
            case 31 -> 3;
            case 32 -> 49;
            case 33 -> 4;
            case 34 -> 26;
            case 35 -> 22;
            case 36 -> 6;
            case 37 -> 52;
            case 38 -> 51;
            case 39 -> 43;
            case 40 -> 47;
            case 41 -> 53;
            case 42 -> 48;
            case 43 -> 16;
            case 44 -> 29;
            case 45 -> 44;
            case 46 -> 0;
            case 47 -> 24;
            case 48 -> 38;
            case 49 -> 56;
            case 50 -> 5;
            case 51 -> 50;
            case 52 -> 11;
            case 53 -> 34;
            case 54 -> 10;
            case 55 -> 27;
            case 56 -> 1;
            case 57 -> 25;
            case 58 -> 55;
            case 59 -> 33;
            case 60 -> 20;
            case 61 -> 54;
            case 62 -> 18;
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
        Rusherhack$158.j[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = i;
        i[0] = "^4Vd\u00117@<L+v6Q'AqP0";
        objectArray[1] = "\u001dRoqE7\u0016]~>$9\u001dVzd";
        objectArray[2] = "W&A(xwK<Ctbc[?\befk]:R(coH8\b\u01e3";
        objectArray[3] = "P\u0012]wHrN\u001aG8*nI\u0007";
        objectArray[4] = "\u0003bN*%W\u0003bYv)X\u0019)Yh)M\u001eX\u000b3q\u0007";
        objectArray[5] = Boolean.TYPE;
        Rusherhack$158.j[5] = "java/lang/Boolean";
        objectArray[6] = "SU\u0002*)\u001aOO\u0000v3\u000e_LKg7\u0006YI\u0011*2\u0002LKK\u0404";
        objectArray[7] = "@IcYF\u0011KFr\u0016;\tXA{_";
        objectArray[8] = "\u0014\u0017_\u000e\u0018\f\t\u0002\u0007,Y\u0001\u0011\u0004";
        objectArray[9] = Integer.TYPE;
        Rusherhack$158.j[9] = "java/lang/Integer";
        objectArray[10] = "c,=T-.\u007f6?\b7:o5t\u00190)ip/\u000e67\u007fp\u0019\u001534~\u000b.\u00133(";
        objectArray[11] = Float.TYPE;
        Rusherhack$158.j[11] = "java/lang/Float";
        objectArray[12] = "\u0010V\u001dbIS\u0010V\n>E\\\n\u001d\n EI\rl]}\u001c\u000e";
        objectArray[13] = "VLAK<CVLV\u00170LL\u0007V\t0YKv\u0007Qb";
        objectArray[14] = "  sbV%<:q>L1,9:/H9*<`bM=?>:\u0183";
        objectArray[15] = Double.TYPE;
        Rusherhack$158.j[15] = "java/lang/Double";
        objectArray[16] = "Rp1B\u0001wRp&\u001e\rxH;&\u0000\rmOJw__&";
        objectArray[17] = "PNw}\u000f4PN`!\u0003;J\u0005`?\u0003.Mt7fZj";
        objectArray[18] = Void.TYPE;
        Rusherhack$158.j[18] = "java/lang/Void";
        objectArray[19] = "j,o\b#ej,xT/jpgxJ/\u007fw\u0016*\u0013\u007f";
        objectArray[20] = "gG-E\u0017mgG:\u0019\u001bb}\f:\u0007\u001bwz}jZJ";
        objectArray[21] = "b<PgPQb<G;\\^xwG%\\K\u007f\u0006\u0013|\n";
        objectArray[22] = "\u0005\u001a\u0000\u0018\u0018\u0016\u0019\u0000\u0002D\u0002\u0002\t\u0003IU\u0006\n\u000f\u0006\u0013\u0018\u000b\u0013\u0003F Z\u0005\u0001\u000b\u0004\u0014";
        objectArray[23] = "Gt\u0002Qx\u0013[n\u0000\rb\u0007KmK\u001ce\u0014M(\u0016\u001a~\u0012Ah\u0002QY\u0003\\r\f\u0011m";
        objectArray[24] = "^;{\u0013K8B!yOQ,R\"2^V?TgoXM9X'{\u0013|#D$OXM9X'{";
        objectArray[25] = "%M|[^B%Mk\u0007RM?\u0006k\u0019RX8w:G\u0007\u0013";
        objectArray[26] = "!z2\u0010]$!z%LQ+;1%RQ><@w\t\t\u007f";
        objectArray[27] = "\u0002\u0007t!jo\u001e\u001dv}p{\u000e\u001e=lts\b\u001bg!yj\u0004[f{qv\u001e[Z{}w8\u0001zck";
        objectArray[28] = "~iS\u0013\u000b/bsQO\u0011;rp\u001a^\u00153tu@\u0013\u00107aw\u001a\u040d";
        objectArray[29] = "\u0017$xgyT\u000b>z;c@\u001b=1*dS\u001dxl,\u007fU\u00118xgIN\u0017:z(er\u001d\"k eF";
        objectArray[30] = "\u0017P\u0017g\u001b+\u000bJ\u0015;\u0001?\u001bI^*\u0006,\u001d\f\u001c&\u000e9\u0011L\u0017g \u0012\u0017E";
        objectArray[31] = "\u0003~;J\u0018m\bq*\u0005ex\u001ak(F";
        objectArray[32] = Long.TYPE;
        Rusherhack$158.j[32] = "java/lang/Long";
        objectArray[33] = "|WSbD\u0003`MQ>^\u0017pN\u001a/Z\u001fvK@b_\u001bcI\u001a\u03e5";
        objectArray[34] = "@\u0012j\u000f\u001fB@\u0012}S\u0013MZY}M\u0013X](-\u0017K\u001e";
        objectArray[35] = "aSQ8Cgj\\@w/dd^B8\u0003";
        objectArray[36] = "6sh,`~*ijpzj:j!a}y</cmul0oh,[G6fhg`";
        objectArray[37] = "% \u001f1-[% \bm!T?k\bs!A8\u001aZ/r\u0002r";
        objectArray[38] = "yGG_w\u0016yGP\u0003{\u0019c\fP\u001d{\fd}\nB*K";
        objectArray[39] = "\"\u0005\u00077l1._\n-\u000f\u0238\u001e\u0003\u000b&c:\"\u0005\u0006.j";
        objectArray[40] = "uD4N\u0007/\"L`\u0013|\u00bbD\u00074\u0015\u0003<)Ng\u001a\u0018";
        objectArray[41] = "K\u0016J\n\u00100KB]Xn'IUsZ\n5I)\u0014\u000f\b4XLBM\u00109$";
        objectArray[42] = "TK5f\u0004\u0005\u0002\u0015>bn\u01f1n\u001877V\u0014\r\t5aRzULgx\f\u0017\u001c\u001fhcn\u0013\u0001\u00017n\u0001\u0017\t\u00173\u0007\u0007\u0015\u001c\u001c1h\u0003\u001d\n\u0018Xn\u0001\b\u0001\u001a7j\t\u001e\u0005sgb\u0001\u0011\u0010\t*m\u0004\u0005nM37\f\u0006\u0017\u00185:\u0016z\u0005\f4nU\u0013S\u0013?kn";
        objectArray[43] = "\u0000LiO)vWD=\u0012R\u043d1\u000e:\u0013-nUT.Dk";
        objectArray[44] = "MZ\u001b\"\u001bN\u0017NLdrQ\u0016DN]LAGT_$\u0019GJN#";
        objectArray[45] = "\u0011\u001bR\u0016%$N_\u0003IA\u007f\u0011\u0004X\u001a(s(\nX\n,\u0015M\u001eS\u0019/s\u0013\u0011[\u0017A";
        objectArray[46] = "=YH\u0004pXgM\u001fB\u0019]{X\n\u0012e[}5O\u0011 B9\bA\u001au<";
        objectArray[47] = "\u0017\\\u000e\u00100\u0001\\\n\u0015\u0006W\fG\r\u0016\r\u0000[\u001d]Ka>\rT\u000f\u001b\u000e:\u0005B\u000b";
        objectArray[48] = "g^J\u001f%)\"BO\u0011\\\t\u0000nc6\\{'GA\t3>;BO";
        objectArray[49] = "n:{ou>av67\u00194v$+mp7\fv!;{/u#'6aS";
        objectArray[50] = "\u0000\u007fy2\u0015\u0014I,v)w\u001cV<&*\u001b.\u0006pxpHyB!)}\r\u0018Ux;!w";
        objectArray[51] = "2~\u000ee^\t>$\u0003\u007f=\u01bd\u000e'\u0013y\u0000Xwz\u0007o\u0002d";
        objectArray[52] = "u\u0017}A\u0018\u0006uCj\u0013f\u057f\u001a\u0013g\u0017\b\u0010|Mh\u001f\u0006~";
        objectArray[53] = "\u001b|!\f\nRNr6CkJ\u0019\"+2WU\u001bqpK\nA\rsLY\u0014G\u0016w%\u000f\u000bL\u0013L";
        objectArray[54] = "}9e^\u0014I6o~HsD-h}C$\u0013w8#/\u001aE>jp@\u001eM(n";
        objectArray[55] = "H\u001aM`bRA\u001bM3\u0000\nO[V9l8\u001b\u001f\f`;o\u001cL\u0006<|\u0016IJ\u000b&\u0000";
        objectArray[56] = "\u0005|A*TnS\"J.>\u0237?~@sAx[$T$\u0007\u0011";
        objectArray[57] = "\\\u001c\u0002\u0006\u0004R\u0006\bU@mY\u000b\f:G\u0006\u0006\u0004\fC\u0012\u0000\u000b\u001ep\u0003E\u000bJ\u001a\u0015U\u0007\u0013Gf";
        objectArray[58] = "@\u001c]\u0016\u001a+\u001c^F\u001fduL\u001av\t\u0002fH\u0007[\u0003\u001e[]\u000bX\u0015*`F\u0003f\u0012\rqBf\u0006Q[eC\u000bO\u0002T~!\\QV\u001bsE\u0006E\u0001]\u001a";
        objectArray[59] = "\b\u0006\u0012\u0018}q\u0004\\\u001f\u0002\u001e\u01a74_\u0014\u0003f\u007fYSN\u000e|\u001cL\f\u001c\u001d}g\bS\rP\u001e";
        objectArray[60] = "b\u0015V?\u0019?5\u001d\u0002bb$S\u0001\u0010$\u0012w3\n\u0010#\u001fN?\u0014\u0016+[.4\u0014\u0011&b";
        objectArray[61] = "tK)Y\r6\"\u0006g\\3=x\u001bq\u000fdj&I.c]ltJlY\rb|\u0014";
        objectArray[62] = "U0\t\u0000\u0002(Bi\u001b\\x$U,\u000fT\u0003I\u0015m\u0000L\u0004,C/\u0018AxrQ>\b^\u001e,^6\u00060";
        objectArray[63] = ";\u007fY\u000e::2e\u000fFG6.d\u0006\u0010+\u0004}$_KyS%}W\u0017-#}$\u0018\u0015G";
        objectArray[64] = "E\\I.nZ\u0015RAp\u0017\u0005F\u001fDu{7\u0012R\u0018+'`\u001b\u0003Umo\u000fN\u001cZ+\u0017";
        objectArray[65] = "\u000e7\u0003$w\\C7\u0002'\u000fBK2\u001f6wWK6\u001f&~>\u000f0I/sGZ6D5\u000f\u0001T4\u00123uL[1\u0006M1U\u00019\u00054dS\f#y";
        objectArray[66] = "DQ\u001aRNlMP\u001a\u0001,4C\u0010\u0001\u000b@\u0006\u0017T[R\u0014Q\u0010\u0007Q\u000eP(E\u0001\\\u0014,";
        objectArray[67] = "O\u0004\u0003V\u0013Z\u0006W\fMqR\u0019G\\N\u001d`O\u0002\u0001\u0016N7O\u0004\u0003V\u0013Z\u0006W\fMq\fK\u0004CK\u001cE\u0018\u000bX)JJ\u001bURO\u0014E\u0013[<";
        objectArray[68] = "\u0000Z_+s\\\f\u0000R1\u0010\u050b<PB2(\u000e\u0006P\u00065u";
        objectArray[69] = "z$lqVq\"}#s<dq==vPV%|a)\u0003\u0001w>1x\u0007h!!:}<";
        objectArray[70] = "p3\u0005C>.~8P=f~?%<\u0004<u3%YR~m>Y";
        objectArray[71] = "H3<l\u0007hA2<?e5Ku'\u0019\u00029O\u000ey9U7^w,?X-\"";
        objectArray[72] = "\u007fmqT\u001du(e%\tf\u03a4N/\"\b\u0019m*u6__\u0004tyvO\u000f`.m!\tf?3z ^\u0000a<r.0";
        objectArray[73] = "_+)D&BQ |:x\u0016\u001b\u0007}Jd\u007f[<\u007fTv\u0019\u00053wZ\u0018";
        objectArray[74] = "\u00119dF\u00167Zo\u007fPq:Ah|[&m\u001b8 7\u0018;RjqX\u001c3Dn";
        objectArray[75] = "cb\u0010('n*1\u001f3Ef5!O0)Tgl\u0017fEb58B<<;!,VW";
        objectArray[76] = "\rUaL?HZ]5\u0011D\u025d<F!D-\u0002U\u0010>O(9";
        objectArray[77] = "\u0011\u0010\u0003\u001a;tD\u000f\f\\C~L\f\u0012\u0002/L\u001eIKX}\u001b\u0010L\u000e\u0014$x[\u001a\u0015\u0002C";
        objectArray[78] = "YT.Ev|^\u0015'\u001f\u0010h@^dNv\u007faE{NUbY@\u007fX\u0010fDXuAb:P\u0014q#";
        objectArray[79] = "y_1\"\u0019v/\u0001:&s\u03abC]0{\f`'\u0007$,J\t";
        objectArray[80] = "SE0^t\u0016\u0016Y5P\r\u0016\u0003D\u000e~GyPSdSq\u0000\u0005UiI\r";
        objectArray[81] = "\u0018G\"Z[\rOOv\u0007 \u056d)\u0004`QN\u0012OZoY@|";
        objectArray[82] = "\u007fJzvB%!\u001b|n&\u001d\u0019Nf`\u001b|`\u0013rv\u0019@%\f|9\u001a9x\u0018j;&";
        objectArray[83] = "&m`\u0018z#p3k\u001c\u0010\u0263\u001c?0\u0002.>!61\u0002}";
        objectArray[84] = "~T\u0003d\f_nR\u0013{mHsT\u001cs\u0001z/\u0015D/mLsM\u0011\u007f\u0014\u0015gY\u0005\u0014\rQaX\u001df\u001dWqG|";
        objectArray[85] = "\fW:yfcE\u00045b\u0004kZ\u0014eahY\bY;>\u00045J\u0007khbkE\u000fe\u0006";
        objectArray[86] = "/;o>v\u0001x3;c\r\u01f2\u001e\u007f59u\u0013sso4o";
        objectArray[87] = "K\u007fSX <\u0013&\u001cZJ)@f\u0002_&\u001b\u0014'Y\ttL\u0011d\u0006\u0005v5Lp\u0010\u0007J'Rv\u000b\u0003#qM}\u000e8";
        objectArray[88] = "J\u000elx\u0000_G\u001aa6?\u0006Oaqu\u0003Y\u001a\u0004'8M\\";
        objectArray[89] = ",dv3~f >{)\u001d\u056d\u0010=k/ 7i`\u007f9\"\u000b{~y\"&b-ar'\u001d";
        objectArray[90] = ">>G\n\u0003'wmH\u0011a/h}\u0018\u0012\r\u001d:0HIaq:>\u0007\u0017\f8i1\u001cuZu:~\u001a\u0018\u0013&5exN\u001c%ko\u001e\u0010\u0013-e\u0001";
        Object[] objectArray2 = objectArray;
        objectArray[91] = ":3yG#s32y\u0014A+=rb\u001e-\u0019i68G}Nne2\u001b=7;c?\u0001A";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$158.e(l, l2);
            object = i[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$158.i[n] = clazz = Class.forName(j[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field c(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field d(Class clazz, String string, Class clazz2) {
        Field field = Rusherhack$158.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$158.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$158.e(l, l2);
        Object object = i[n];
        if (object instanceof String) {
            String string = j[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$158.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$158.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$158.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$158.i[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$158.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$158.i[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$158.f(114711690018670L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method c(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method d(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = Rusherhack$158.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$158.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$158.e(l, l2);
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
                clazz3 = Rusherhack$158.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$158.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$158.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$158.i[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$158.f(114711690018670L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$158.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$158.i[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$158.f(114711690018670L, 0L);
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

    private static MethodHandle b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00cb' || c == '\u00cf' || c == '\u00b5' || c == 'T') {
                field = Rusherhack$158.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00cb' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00cf' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00b5' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$158.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object b(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = Rusherhack$158.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$158" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$158.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Rusherhack$158.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

