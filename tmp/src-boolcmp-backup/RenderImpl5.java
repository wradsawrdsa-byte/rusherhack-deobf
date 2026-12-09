/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl.render;

import java.awt.Font;
import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.Key;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.NamedImpl;
import org.rusherhack.client.impl.render.NamedImpl2;
import org.rusherhack.local.LocalAccess;

public final class RenderImpl5 {
    private static final HashMap<String, NamedImpl> field371;
    private static boolean decode6;
    private static final HashMap<String, NamedImpl2> field530;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map d;
    private static final Object[] e;
    private static final String[] f;

    public static NamedImpl2 string82(String string) {
        long l = a ^ 0x6A6636FEE4D7L;
        return (NamedImpl2)((Object)RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("L", (long)-4392746014615273974L, (long)l), (Object)RenderImpl5.b("\u00e6", string, (long)-4390077811345948359L, (long)l), (long)-4391968981766097359L, (long)l));
    }

    public static Iterable<NamedImpl2> field66() {
        long l = a ^ 0x55DB9617D19FL;
        return RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("L", (long)-702021150649169086L, (long)l), (long)-694472597398726392L, (long)l);
    }

    /*
     * Loose catch block
     */
    private static /* synthetic */ void lambda$loadFonts$2(Path object) {
        block35: {
            long l = a ^ 0x1F80A6D23D8BL;
            CallSite callSite = RenderImpl5.b("\u00dd", (long)1895242250743183259L, (long)l);
            Path path = object;
            try {
                block41: {
                    CallSite callSite2;
                    NamedImpl c_89BE2A;
                    block39: {
                        block40: {
                            CallSite callSite3;
                            block50: {
                                CallSite callSite4;
                                block36: {
                                    CallSite callSite5;
                                    block37: {
                                        block38: {
                                            CallSite callSite6;
                                            block48: {
                                                block47: {
                                                    block32: {
                                                        CallSite callSite7;
                                                        block33: {
                                                            block34: {
                                                                CallSite callSite8;
                                                                block45: {
                                                                    block44: {
                                                                        block43: {
                                                                            block42: {
                                                                                CallSite callSite9 = RenderImpl5.b("\u00dd", (int)0, (Object)RenderImpl5.b("\u00e6", (Object)path, (long)1896977891051035108L, (long)l), (long)1897414072299870469L, (long)l);
                                                                                CallSite callSite10 = RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("\u00e6", (Object)callSite9, (long)1896788222034228119L, (long)l), (long)1895798409538459749L, (long)l);
                                                                                CallSite callSite11 = callSite9;
                                                                                c_89BE2A = new NamedImpl((Font)((Object)callSite11), path);
                                                                                callSite2 = RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("\u00e6", (Object)callSite11, (long)1894596997026905805L, (long)l), (long)1895798409538459749L, (long)l);
                                                                                RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("L", (long)1894708215111617249L, (long)l), (Object)callSite10, (Object)c_89BE2A, (long)1895722484101720535L, (long)l);
                                                                                object = (NamedImpl2)((Object)RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("L", (long)1897599979275102038L, (long)l), (Object)callSite2, (Object)new NamedImpl2((String)((Object)RenderImpl5.b("\u00e6", (Object)callSite9, (long)1894596997026905805L, (long)l)), null, null, null, null), (long)1897655467174818039L, (long)l));
                                                                                CallSite callSite12 = callSite10;
                                                                                long unused0 = 0x2B8F9935F054CBCCL ^ l;
                                                                                callSite5 = RenderImpl5.b("\u00e6", (Object)callSite12, (Object)RenderImpl5.b("\u00dd", "bold", (long)1894903931500498250L, (long)l), (long)1893901231839236879L, (long)l);
                                                                                long unused1 = 0x69D9C20F643A9C1BL ^ l;
                                                                                callSite7 = RenderImpl5.b("\u00e6", (Object)callSite12, (Object)RenderImpl5.b("\u00dd", "1W9O1@", (long)1893966629672793434L, (long)l), (long)1893901231839236879L, (long)l);
                                                                                callSite4 = callSite5;
                                                                                if (callSite == null) break block32;
                                                                                if (callSite4 == false) break block33;
                                                                                break block42;
                                                                                try {} catch (Exception exception) {
                                                                                    throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                                                                }
                                                                            }
                                                                            callSite4 = callSite7;
                                                                            if (callSite == null) break block32;
                                                                            break block43;
                                                                            try {} catch (Exception exception) {
                                                                                throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                                                            }
                                                                        }
                                                                        if (callSite4 == false) break block33;
                                                                        break block44;
                                                                        try {} catch (Exception exception) {
                                                                            throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                                                        }
                                                                    }
                                                                    callSite8 = RenderImpl5.b("\u00e6", (Object)object, (long)1894315748910031989L, (long)l);
                                                                    if (callSite == null) break block34;
                                                                    break block45;
                                                                    try {} catch (Exception exception) {
                                                                        throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                                                    }
                                                                }
                                                                try {
                                                                    block46: {
                                                                        if (callSite8 != null) break block35;
                                                                        break block46;
                                                                        try {} catch (Exception exception) {
                                                                            throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                                                        }
                                                                    }
                                                                    callSite8 = RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("L", (long)1897599979275102038L, (long)l), (Object)callSite2, (Object)new NamedImpl2((String)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1896515446028252672L, (long)l)), (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1896076340357901249L, (long)l)), (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1895548031916912077L, (long)l)), (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1895348126354009986L, (long)l)), c_89BE2A), (long)1895722484101720535L, (long)l);
                                                                }
                                                                catch (Exception exception) {
                                                                    throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                                                }
                                                            }
                                                            return;
                                                        }
                                                        callSite4 = callSite7;
                                                    }
                                                    if (callSite == null) break block36;
                                                    if (callSite4 == false) break block37;
                                                    break block47;
                                                    try {} catch (Exception exception) {
                                                        throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                                    }
                                                }
                                                callSite6 = RenderImpl5.b("\u00e6", (Object)object, (long)1895548031916912077L, (long)l);
                                                if (callSite == null) break block38;
                                                break block48;
                                                try {} catch (Exception exception) {
                                                    throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                                }
                                            }
                                            try {
                                                block49: {
                                                    if (callSite6 != null) break block35;
                                                    break block49;
                                                    try {} catch (Exception exception) {
                                                        throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                                    }
                                                }
                                                callSite6 = RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("L", (long)1897599979275102038L, (long)l), (Object)callSite2, (Object)new NamedImpl2((String)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1896515446028252672L, (long)l)), (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1896076340357901249L, (long)l)), c_89BE2A, (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1895348126354009986L, (long)l)), (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1894315748910031989L, (long)l))), (long)1895722484101720535L, (long)l);
                                            }
                                            catch (Exception exception) {
                                                throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                            }
                                        }
                                        return;
                                    }
                                    callSite4 = callSite5;
                                }
                                if (callSite4 == false) break block39;
                                callSite3 = RenderImpl5.b("\u00e6", (Object)object, (long)1895348126354009986L, (long)l);
                                if (callSite == null) break block40;
                                break block50;
                                try {} catch (Exception exception) {
                                    throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                }
                            }
                            try {
                                block51: {
                                    if (callSite3 != null) break block35;
                                    break block51;
                                    try {} catch (Exception exception) {
                                        throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                                    }
                                }
                                callSite3 = RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("L", (long)1897599979275102038L, (long)l), (Object)callSite2, (Object)new NamedImpl2((String)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1896515446028252672L, (long)l)), (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1896076340357901249L, (long)l)), (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1895548031916912077L, (long)l)), c_89BE2A, (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1894315748910031989L, (long)l))), (long)1895722484101720535L, (long)l);
                            }
                            catch (Exception exception) {
                                throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                            }
                        }
                        return;
                    }
                    CallSite callSite13 = RenderImpl5.b("\u00e6", (Object)object, (long)1896076340357901249L, (long)l);
                    if (callSite == null) break block41;
                    try {
                        block52: {
                            if (callSite13 != null) break block35;
                            break block52;
                            try {} catch (Exception exception) {
                                throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                            }
                        }
                        callSite13 = RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("L", (long)1897599979275102038L, (long)l), (Object)callSite2, (Object)new NamedImpl2((String)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1896515446028252672L, (long)l)), c_89BE2A, (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1895548031916912077L, (long)l)), (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1895348126354009986L, (long)l)), (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)object, (long)1894315748910031989L, (long)l))), (long)1895722484101720535L, (long)l);
                    }
                    catch (Exception exception) {
                        throw (Throwable)RenderImpl5.b("\u00dd", (Object)exception, (long)1896444249621701908L, (long)l);
                    }
                }
                return;
            }
            catch (Exception exception) {
                long unused2 = 0x23234A730943FC05L ^ l;
                Object[] objectArray = new Object[2];
                objectArray[3 >> 2] = RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("\u00e6", (Object)path, (long)1896977891051035108L, (long)l), (long)1897296569272702892L, (long)l);
                objectArray[4 ^ 5] = exception;
                RenderImpl5.b("L", (long)1894984720272604407L, (long)l).warn(RenderImpl5.b("\u00dd", "Failed to load font: ", (long)1894903931500498250L, (long)l), objectArray);
            }
        }
    }

    private static /* synthetic */ boolean lambda$loadFonts$0(Path path) {
        long l = a ^ 0x172E83D30ECAL;
        return (boolean)RenderImpl5.b("\u00dd", (Object)path, (Object)new LinkOption[5 >> 3], (long)2959677862330215430L, (long)l);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public static NamedImpl method8(String string) {
        long l = a ^ 0x2C71031A9870L;
        return (NamedImpl)((Object)RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("L", (long)-4634088684219093222L, (long)l), (Object)RenderImpl5.b("\u00e6", string, (long)-4633067764519338594L, (long)l), (long)-4635381129046111594L, (long)l));
    }

// [decompilation] body replaced: obfuscated control flow
    public static void string81() {

    }
    private static List<Path> field156() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 3[SWITCH]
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

    public static Iterable<NamedImpl> field205() {
        long l = a ^ 0xB06A7CADCA9L;
        return RenderImpl5.b("\u00e6", (Object)RenderImpl5.b("L", (long)-330645603721221181L, (long)l), (long)-330203102628850626L, (long)l);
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x434D;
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
                throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl5", exception);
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
            RenderImpl5.c[n2] = RenderImpl5.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = RenderImpl5.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl5" + " : " + string + " : " + methodType.toString(), exception);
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
            case 0 -> 25;
            case 1 -> 34;
            case 2 -> 23;
            case 3 -> 37;
            case 4 -> 27;
            case 5 -> 43;
            case 6 -> 16;
            case 7 -> 0;
            case 8 -> 10;
            case 9 -> 30;
            case 10 -> 40;
            case 11 -> 59;
            case 12 -> 13;
            case 13 -> 1;
            case 14 -> 48;
            case 15 -> 44;
            case 16 -> 33;
            case 17 -> 57;
            case 18 -> 58;
            case 19 -> 35;
            case 20 -> 17;
            case 21 -> 41;
            case 22 -> 53;
            case 23 -> 42;
            case 24 -> 38;
            case 25 -> 5;
            case 26 -> 46;
            case 27 -> 31;
            case 28 -> 39;
            case 29 -> 52;
            case 30 -> 62;
            case 31 -> 15;
            case 32 -> 9;
            case 33 -> 20;
            case 34 -> 6;
            case 35 -> 2;
            case 36 -> 54;
            case 37 -> 51;
            case 38 -> 63;
            case 39 -> 24;
            case 40 -> 8;
            case 41 -> 28;
            case 42 -> 26;
            case 43 -> 4;
            case 44 -> 61;
            case 45 -> 50;
            case 46 -> 11;
            case 47 -> 18;
            case 48 -> 55;
            case 49 -> 3;
            case 50 -> 29;
            case 51 -> 21;
            case 52 -> 19;
            case 53 -> 12;
            case 54 -> 32;
            case 55 -> 60;
            case 56 -> 22;
            case 57 -> 49;
            case 58 -> 47;
            case 59 -> 56;
            case 60 -> 7;
            case 61 -> 45;
            case 62 -> 14;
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
        RenderImpl5.f[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = e;
        e[0] = "SbH_.4OxJ\u00034 _{\u0001\u00120(Y~[_5,L|\u0001\u00039/Xu]_\u01f0";
        objectArray[1] = "v\u001c\\\"8ih\u0014Fm^}o\u0015g\"f";
        objectArray[2] = "1L)\u007fl\u001f:C80\u0016\u001b)B(\u007f \u001f>";
        objectArray[3] = "#jH\u0004c,?pJXy8/s\u0001I~+)6CEv>%vH\u0004X\u0015#\u007f";
        objectArray[4] = "$5AL2\u0006/:P\u0003O\u001e<=YJ";
        objectArray[5] = "a\u0011DPip\u00141O_x?u?DT|e\u0001";
        objectArray[6] = Void.TYPE;
        RenderImpl5.f[6] = "java/lang/Void";
        objectArray[7] = "@$$\u0001Y\u0006\\>&]C\u0012L=mLG\u001aJ87\u0001B\u001e_:m]N\u001dK31\u0001\u0231";
        objectArray[8] = "B\u0015zE?775qJ.xJ-bM'1\"";
        objectArray[9] = Boolean.TYPE;
        RenderImpl5.f[9] = "java/lang/Boolean";
        objectArray[10] = "o:4?\u001aDq2.pGEw>#3\u001abq)'?Y";
        objectArray[11] = "\u0014\u001bW[]j\n\u0013M\u0014\u0015j\u0010\u0019US\u001cqP9NT\u0000j\u0013\u001fS";
        objectArray[12] = "Vdm_9:Hlw\u0010^;YwzJx=";
        objectArray[13] = "~yE\u0017ZbuvTX;l~}P\u0002";
        objectArray[14] = "\u001f\b4\u0007!A\u0003\u00126[;U\u0013\u0011}J?]\u0015\u0014'\u0007\u040c";
        objectArray[15] = "\u0006$L07!\u001a>Nl-5\n=\u0005}*&\fxGq\"3\u00008L0\t;\u000e1Nl";
        objectArray[16] = "w.\u007f\u0005J|i&eJ(`n;";
        objectArray[17] = "L}~d& Pg|8<4@d7);'F!w% <Efz+ <La7>-%F!W% <Efz+ <La";
        objectArray[18] = "&,W>\u001cI%\"\u000f9[K)cg6^B?";
        objectArray[19] = "f\";B~fe,cE9dim\u001dB$`";
        objectArray[20] = "\u007f\u000fp\u001cAO\n-s\u0012\u0019HM/\u007fSqGH&L\u0014DGP\fj\t^AJx";
        objectArray[21] = ",\u000b5CP52\u0003/\f\u00185(\t7K\u0011.h:1G\u001a)%\u000b7G";
        objectArray[22] = "B\t+\u0000\t\u00137+(\u000eQ\u0014p)$O3\u001bw.\u000e\u0011\u000b\u001bv+z";
        objectArray[23] = "\u0013o \u0000+U\rg:OFO\u0015b3\u0002qI\u0016`";
        objectArray[24] = "\u0016v,&\u00046cT/(\\1$V#i>>#Q\t7\u0006>\"T}";
        objectArray[25] = "toHbT\u001chuJ>N\bxv\u0001/J\u0000~s[bO\u0004kq\u0001>C\u0007\u007fx]b\u0534";
        objectArray[26] = "4\u0013\u0004y;\u001a(\t\u0006%!\u000e8\nM4%\u0006>\u000f\u0017y \u0002+\rM%,\u0001?\u0004\u0011y\u015a";
        objectArray[27] = "-;g\u0017\u0011K0.?0PD3";
        objectArray[28] = ";2\u0004#z\u0002>}4+8\u000e";
        objectArray[29] = Integer.TYPE;
        RenderImpl5.f[29] = "java/lang/Integer";
        objectArray[30] = "W\tp0b=K\u0013rlx)[\u00109}\u007f:]Utq}%Y\u0015s0u0[\u001egjy'V\b9Zy;H\u001ac}x\r@\u0018rnd!W\u0015";
        objectArray[31] = "xA1\u001c\u001c$sN Sq sR\u0014\u0018C=wN$\u0018";
        objectArray[32] = "$@\u0004;\u0013%Q`\u000f4\u0002j0n\u0004?\u00060D";
        objectArray[33] = "`yNM'\u0016e6qBy\n~KL^l\u001eg";
        objectArray[34] = "P\u001d\u0014\u0006jvL\u0007\u0016Zpb\\\u0004]KwqZA\u0006\\qoLA:gMwV\u0003\u0000";
        objectArray[35] = "\u0017__P\u00004\u001cPN\u001fm4\u001cMZ";
        objectArray[36] = "XXB'\u0014<DB@{\u000e(TA\u000bj\n RDQ'\u000f$GF\u000b{\u0003'SOW'\u0191";
        objectArray[37] = ">C";
        objectArray[38] = "\u001fs\u001e+4.\u0014|\u000fdI;\u0006f\r'";
        objectArray[39] = ",?$hgw,?34kx6t3*km1\u0005as<:!615yAsoh";
        objectArray[40] = "\u001c\u001ak{y8\u001c\u001a|'u7\u0006Q|9u\"\u0001 .`\"";
        objectArray[41] = "\"\u0012(qz,W2#~kc**0yb*B";
        objectArray[42] = "$Cv.\u001bq*Ic\u0012\u04c9\u000b:\u001b.,\u0018r;\u0019o";
        objectArray[43] = "\u0000\u0007ii+k\u0001\u0005(W \u007f\u0000|/\u001b\"|\u0015F1+O#@P>/~/APeW~.\u0017P-fr/\u0017\u000bUfsy\u0017CdjryL;";
        objectArray[44] = "S5\\\u0001B\u0010\bn\u0018\u001d+\u0019R8A\u0016P|\u000f4K\u000eDCQ3G\u001c+";
        objectArray[45] = "\u0016w;NkN\u0018}.r\u038b4Js4\u0010c\u000b\u0014t8\u0002";
        objectArray[46] = "S'K\t\u001e3\b|\u000f\u0015w0\\:q\r\u001221|G\u001aL3\u0000{\bZH_";
        objectArray[47] = "4L`V\u001av,L4Y{$,\u00117@\u0016\u00011\u001a\"<\u0018\";\u0005?P\u0007>=\u000e^^\u001a3;\u00152\u0005Aw'|<\fE%7E$\f\u0011*V";
        objectArray[48] = "ove6:\noyq7_\u001f7cY`4\u0011P)+7n\ni\".ioql~.8n\u00176 kn_";
        objectArray[49] = "\u001dCTj\u0005~MG\u001cjnn\u0016nMv\u0003\u0012\u0013AP\u007f\u0007~H\u001a\u0014cn";
        objectArray[50] = "\u0013 \u000f(?\u0005\u0014oO,SYO<\nL2HIPKc-\u000fEaL,m\u000b)n\u0011x1[\u00160\u0016t#4";
        objectArray[51] = "<|-m5\u001b:(7g[\b+\u001c;x&\r9<\u0018v?\u0004P*5o#\u0002<z1'#i0\u007f$r\"\u0004>~&w[W0-4xd\t7!&\u0017";
        objectArray[52] = "\u0011Bg\u0018\u0004l\u0000\u0015<\b}s\u0011A6\u0010\u0014pkN:\u001b\u0004u\u0007Q&\u001d\u000f\u0014";
        objectArray[53] = "%\u0019\u001f!N\u0002$\u001b^\u001fA\u001f4LY\u001f\u0016\u001cc\u0014\u0012yLB&B#";
        objectArray[54] = "\u001d\u001a+aI$\u0005\u001a\u007fn(r\u0012V[lNa9Cpf('\u000fT.g\u0019 @\u0014*\u000b";
        objectArray[55] = "\u000em\t5c\u0001\u0002w\u001bx\n\u0005\u0018z\u001f v\u0003\u001e\u0017U\"f\\\u001bw\u0014 0\\d";
        objectArray[56] = "Q\u0007Hi3I\bQ\thJ\\\u0002B\u001e\u0005pS\u0015\u0003\u00144w\u001cU\u0007x`1G\u000fIA8rA[8Dbp\u0012Z^\u001e<5Dk";
        objectArray[57] = "\"-y\u001c/L*(gRE_(2E@>W84t@\fK\u001e2e@,UEtoS~\\ts \u0013z0#%dN/J8\u007fdPE";
        objectArray[58] = "!(\u000b^\u00155/\"\u001eb\u001bOz1\u0010\u001a\u0002,,4\b\u001erv>3\u0017\u0012\u0011 ;+\u0013b";
        objectArray[59] = "\u0007\u007fp\u0005MP_>/S(@\n\u007fY]MBg9oJ\u0013CV> \n\u0017/";
        objectArray[60] = "tc$M\u000ei,\"{\u001bk\u01c5\u0014~p\u0013\u0005i\u007fgt\u001fP\u0016";
        objectArray[61] = "O+\u000f^f/Tq\u000f@\f>M'\u000fP\fiNzE\fj3\u0010?\u0013=";
        objectArray[62] = "\u001f+#=*o\u0007t?<M\u056fgic4*c\u0006!dt1";
        objectArray[63] = "rs/\u0004!dsqn:*prO\"\u0006.vv~.\u0007.-\u000e~/Q.e?r.Qu\u001d";
        objectArray[64] = ":\u001fPy\r&=P\u0010}akg+I=\fmK\u0006U/a-p\u0011\u0015.P*?Q\u0011B";
        objectArray[65] = "1\u00176\u0011wka\u0013~\u0011\u001c`3tt\u0019b<1EsV\"8]\u000f,\u0011saf\r(\u0004,\u00071\u00176\u0011wka\u0013~\u0011\u001c";
        objectArray[66] = "\u0017j\u0011\u000f\u0005~Ao\t\u000butB{5\n\reTz\u0015\f\u0018q..\u0013\b\rmMx\u0016\u0010\t\u001d\u0012pTFD{H.\u0011\u0010u";
        objectArray[67] = "\u0012j\f\u001d\bgZ.\u0010\u0003ts\u0006l\u0004\u0006\n\u001cQ`\u0017[\u0018-V/W_t&\u001bnR\fE!T.V`";
        objectArray[68] = "#fN?\u001f\u0005#iZ>z\u0015xnDmzB{3\u000e1\u001c\u0018%vX\u0000";
        objectArray[69] = "u\u001e\u000b \rt-_Tvh\u0234\u0015\u0003_~\u0006t~\u001a[rS\u000b";
        objectArray[70] = "Y\u007f/kA\r\u000fz7o1\u0001\r~\u0015~J\u0015\tm=\u0013\u000b\u001e\u001e9<\"\fQ^=P";
        objectArray[71] = "q\u0016w\\G=p\u00146b[9q*z^H/u\u001bv_Ht\r\u001bw\tH<<\u0017v\t\u0013D<\u0016 \t[u0\u0017 R#";
        objectArray[72] = "\u0004 fZ#i\b:t\u0017Jk\u0000Z;\u001a!g\u0016k7\u001b!<nk6M!t_g7Mz\f\u0004 fZ#i\b:t\u0017J";
        objectArray[73] = "\u000eNy\u0019\u0015xO\u0018t\u0018%\u047b3\f}\u0005Jx\b\u000ey\u0010\u0015\u001e";
        objectArray[74] = "$\rr^\b |L-\bm\u0140D\u0010&\u0000\u0003 /\t\"\fV_";
        objectArray[75] = "to,m!(5mzm^.)t<Uot/o8dcu/4@";
        objectArray[76] = "X\nnJe\u001fE\u0006k\u0011\u0018S<\f!\b#\u0013\r\u000bnH'\u007f\u0006F/MtN\u0001\toI\u0018";
        objectArray[77] = "*U\"yI\u007fvX!?6\u053d\u001bM&=T,dM\"&Q";
        objectArray[78] = "aB\u0019|X@w]F\u007f7LvD\u001bf[~%\u0006K\u0001MF+V\u0002y\\\u0011pF{";
        objectArray[79] = "&h~U(\u0018(bki\u01d5b.vv\u0015&\u0007\"ldXO";
        objectArray[80] = "E-wZz\u000e\u0019 t\u001c\u0005\u0288t=+\u001ah\t\u0018fp^t";
        objectArray[81] = "\u0001-\u00139\u0015e\u000f'\u0006\u0005\u03cb\u001f\u001fuK;\u0016f\u001ew\n";
        objectArray[82] = "\u0002I\u001d5eiCKK5\u001ai[Y7`ju2\u001c\u0011fxf\rB\u0016jj\t";
        objectArray[83] = "F^.\u000e9v@\n4\u0004W{C\u00006t;gR\u001c>\u0018kc\u001a\u001cU\u0018&|W\t1\u001en?\u001bdj\u001b&;O\u001fj\u00142:*";
        objectArray[84] = "\u0012sM[CA\u0012|YZ&TLx@\t\\:@yL\u000eEY]%LY&\u0005Bm\u0003\u0001]\u0005My\u0002d";
        objectArray[85] = "\f?\u0017\u0015H\u001c\nk\r\u001f&\u000f\u001bI\r\u0015K\u0005\u001cb\u0016\u001e&\u0002\u0003}\u0014\u0004JR\u00075\u0014oFW\u0012`\u0015\u0002HV\u0010elQF\u0005\u0002jS\u000fA\t\u0010\u0005";
        objectArray[86] = "8Ll5tja\u001a-4\rmx\t;#\r:r\rg5<==McYh{f\u0017-`08`C\\ej:3B:?4\u007fes";
        objectArray[87] = "{$\u0003Wdgc$WX\u00051thsT`?}e=\u0007u \"x\f\u0000:`&\u0014";
        objectArray[88] = "uV%i2)nZo%T1iJ+9\b)]J39T,rW:=8w)\u0013&T2%hH=.)\u007fhVWh3t\"\u001a12m1t+";
        objectArray[89] = "\u0013\u0001\u0006[%\n\u001f\u001b\u0014\u0016L\u0006\u0015\u0017j\u0016p\u0004\u0012\u0003[\u001aq\u0004I{TG'\r\u0016D\n@+\u001fy";
        objectArray[90] = "g\u007f_QZ&/;CO&2sybVA%s\u007fF]&gn{\u0001@\u0017`!;\u0005,\u001c-`>V\u001d\u001bb ::";
        objectArray[91] = "\u0010%Af-\u0019Hd\u001e0H\u0252p8\u00158&\u0019\u001b!\u00114sf";
        objectArray[92] = "\r+\u000e^r\u0012VpJB\u001b\u0011\u00026;Y`\u0019\u000b7\u000e^C\u0017\u0013*r\tk\u0000T&C\u000e$@PJ";
        objectArray[93] = "\u0019\u0010\ti\r\u001e\u001e_ImaDD\u0006\u000b;\u0000IX`\u00130[M\\\u000bG#]U#^\u00179\u0003@\u001c\u0000\u00105\u0011/";
        objectArray[94] = "OL\u001a-Z-X_\\3 k%\u0007\u0015,\u001b+\u0014\u0000Zl\u001fG\u001fM\u001biLv\u0018\u0002[m ";
        Object[] objectArray2 = objectArray;
        objectArray[95] = "\u0010Ek\u0010Nv\u0011G*.Tf\b\u0004:U*`PBhG@7\u0016B1.";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RenderImpl5.a(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RenderImpl5.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RenderImpl5.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RenderImpl5.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = RenderImpl5.a(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RenderImpl5.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RenderImpl5.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RenderImpl5.a(clazz3, string2, clazz2)) != null) {
                    RenderImpl5.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RenderImpl5.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RenderImpl5.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RenderImpl5.b(926292068013896L, 0L);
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
        Method method = RenderImpl5.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RenderImpl5.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = RenderImpl5.a(l, l2);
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
                clazz3 = RenderImpl5.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RenderImpl5.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RenderImpl5.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        RenderImpl5.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RenderImpl5.b(926292068013896L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RenderImpl5.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RenderImpl5.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RenderImpl5.b(926292068013896L, 0L);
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
            if (c == 'f' || c == '\u00a2' || c == 'L' || c == '\u00ec') {
                field = RenderImpl5.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'f' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00a2' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'L' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RenderImpl5.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00dd' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RenderImpl5.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/render/RenderImpl5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RenderImpl5.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(RenderImpl5.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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

