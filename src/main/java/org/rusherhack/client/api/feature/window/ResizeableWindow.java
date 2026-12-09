/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 */
package org.rusherhack.client.api.feature.window;

import com.google.gson.JsonElement;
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
import org.rusherhack.client.RusherhackImpl15;
import org.rusherhack.client.api.feature.window.PinnableWindow;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.impl.RusherhackImpl26;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public abstract class ResizeableWindow
extends PinnableWindow {
    public double maxHeight;
    public double maxWidth;
    private double field224;
    public double minHeight;
    public double minWidth;
    public boolean resizing;
    private double field296;
    private static String field56;
    private static final long b;
    private static final String[] m;
    private static final String[] n;
    private static final Map o;
    private static final Object[] A;
    private static final String[] C;

    public void setMaxHeight(double d) {
        long l = b ^ 0x4C12031D6E1BL;
        this.maxHeight = d;
    }

    @Override
    public boolean deserialize(JsonElement object) {
        boolean bl;
        block3: {
            block4: {
                long l = b ^ 0x2B46CBD52A45L;
                Setting[] settingArray = Window.field322();
                ResizeableWindow resizeableWindow = resizeableWindow2;
                ResizeableWindow resizeableWindow2 = object;
                object = resizeableWindow;
                try {
                    bl = super.deserialize((JsonElement)resizeableWindow2);
                    if (settingArray != null) break block3;
                    if (bl) {
                    }
                    break block4;
                }
                catch (class_151 class_1512) {
                    throw ResizeableWindow.b(class_1512);
                }
                resizeableWindow2 = resizeableWindow2.getAsJsonObject();
                long unused0 = 0x3610B830463E184L ^ l;
                Object object2 = object;
                long unused1 = 0x5FB05F7B55B6F5D9L ^ l;
                ((Window)object2).width = resizeableWindow2.get(RusherhackImpl26.field571(" .33?")).getAsDouble();
                ((Window)object2).height = resizeableWindow2.get(RusherhackImpl15.string74("]x\\z]i")).getAsDouble();
                return (5 >> 2) != 0;
            }
            bl = false;
        }
        return bl;
    }

    public boolean isResizing() {
        long l = b ^ 0x183F18B7EFE9L;
        return this.resizing;
    }

    @Override
    public void mouseReleased(double d, double d2, int n) {
        long l = b ^ 0xDDBDB2E44B0L;
        int n2 = n;
        ResizeableWindow resizeableWindow = this;
        resizeableWindow.resizing = (3 >> 2) != 0;
        super.mouseReleased(d, d2, n2);
    }

    public void setResizing(boolean bl, double d, double d2) {
        ResizeableWindow resizeableWindow;
        long l = b ^ 0x145053BC279L;
        boolean bl2 = bl;
        ResizeableWindow resizeableWindow2 = resizeableWindow = this;
        resizeableWindow.resizing = bl2;
        resizeableWindow2.field296 = d;
        resizeableWindow2.field224 = d2;
    }

    public void setMaxWidth(double d) {
        long l = b ^ 0x380452ACBBDAL;
        this.maxWidth = d;
    }

    public void setMinHeight(double d) {
        long l = b ^ 0x39227316F824L;
        this.minHeight = d;
    }

    public void setMinWidth(double d) {
        long l = b ^ 0x44F192B2E442L;
        this.minWidth = d;
    }

    public ResizeableWindow(String object, double d, double d2) {
        long l = b ^ 0x63163DE8A70BL;
        ResizeableWindow resizeableWindow = object2;
        Object object2 = object;
        Object object3 = object = resizeableWindow;
        Object object4 = object;
        ((ResizeableWindow)object).minWidth = 100.0;
        ((ResizeableWindow)object4).minHeight = 50.0;
        ((ResizeableWindow)object4).maxWidth = -1.0;
        ((ResizeableWindow)object3).maxHeight = -1.0;
        ((ResizeableWindow)object3).resizing = (2 & 5) != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void mouseMoved(double d, double d2) {
        ResizeableWindow resizeableWindow;
        block36: {
            block37: {
                double d3;
                Setting[] settingArray;
                block42: {
                    block43: {
                        block40: {
                            double d4;
                            block41: {
                                block38: {
                                    double d5;
                                    block39: {
                                        long l = b ^ 0x7690388D6721L;
                                        settingArray = Window.field322();
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                resizeableWindow = this;
                                                                if (settingArray != null) break block36;
                                                                if (!resizeableWindow.resizing) break block37;
                                                            }
                                                            catch (class_151 class_1512) {
                                                                throw ResizeableWindow.b(class_1512);
                                                            }
                                                            this.width = d - this.field296;
                                                            this.height = d2 - this.field224;
                                                            double d6 = this.minWidth - 0.0;
                                                            d3 = d6 == 0.0 ? 0 : (d6 > 0.0 ? 1 : -1);
                                                            if (settingArray != null) break block38;
                                                        }
                                                        catch (class_151 class_1513) {
                                                            throw ResizeableWindow.b(class_1513);
                                                        }
                                                        if (d3 <= 0) break block39;
                                                    }
                                                    catch (class_151 class_1514) {
                                                        throw ResizeableWindow.b(class_1514);
                                                    }
                                                    double d7 = this.width - this.minWidth;
                                                    d3 = d7 == 0.0 ? 0 : (d7 < 0.0 ? -1 : 1);
                                                    if (settingArray != null) break block38;
                                                }
                                                catch (class_151 class_1515) {
                                                    throw ResizeableWindow.b(class_1515);
                                                }
                                                if (d3 >= 0) break block39;
                                            }
                                            catch (class_151 class_1516) {
                                                throw ResizeableWindow.b(class_1516);
                                            }
                                            this.width = this.minWidth;
                                        }
                                        catch (class_151 class_1517) {
                                            throw ResizeableWindow.b(class_1517);
                                        }
                                    }
                                    d3 = (d5 = this.minHeight - 0.0) == 0.0 ? 0 : (d5 > 0.0 ? 1 : -1);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (settingArray != null) break block40;
                                                if (d3 <= 0) break block41;
                                            }
                                            catch (class_151 class_1518) {
                                                throw ResizeableWindow.b(class_1518);
                                            }
                                            double d8 = this.height - this.minHeight;
                                            d3 = d8 == 0.0 ? 0 : (d8 < 0.0 ? -1 : 1);
                                            if (settingArray != null) break block40;
                                        }
                                        catch (class_151 class_1519) {
                                            throw ResizeableWindow.b(class_1519);
                                        }
                                        if (d3 >= 0) break block41;
                                    }
                                    catch (class_151 class_15110) {
                                        throw ResizeableWindow.b(class_15110);
                                    }
                                    this.height = this.minHeight;
                                }
                                catch (class_151 class_15111) {
                                    throw ResizeableWindow.b(class_15111);
                                }
                            }
                            d3 = (d4 = this.maxWidth - 0.0) == 0.0 ? 0 : (d4 > 0.0 ? 1 : -1);
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (settingArray != null) break block42;
                                        if (d3 <= 0) break block43;
                                    }
                                    catch (class_151 class_15112) {
                                        throw ResizeableWindow.b(class_15112);
                                    }
                                    double d9 = this.width - this.maxWidth;
                                    d3 = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                                    if (settingArray != null) break block42;
                                }
                                catch (class_151 class_15113) {
                                    throw ResizeableWindow.b(class_15113);
                                }
                                if (d3 <= 0) break block43;
                            }
                            catch (class_151 class_15114) {
                                throw ResizeableWindow.b(class_15114);
                            }
                            this.width = this.maxWidth;
                        }
                        catch (class_151 class_15115) {
                            throw ResizeableWindow.b(class_15115);
                        }
                    }
                    try {
                        resizeableWindow = this;
                        if (settingArray != null) break block36;
                        double d10 = resizeableWindow.maxHeight - 0.0;
                        d3 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                    }
                    catch (class_151 class_15116) {
                        throw ResizeableWindow.b(class_15116);
                    }
                }
                try {
                    try {
                        try {
                            if (d3 <= 0) break block37;
                            resizeableWindow = this;
                            if (settingArray != null) break block36;
                        }
                        catch (class_151 class_15117) {
                            throw ResizeableWindow.b(class_15117);
                        }
                        if (!(resizeableWindow.height > this.maxHeight)) break block37;
                    }
                    catch (class_151 class_15118) {
                        throw ResizeableWindow.b(class_15118);
                    }
                    this.height = this.maxHeight;
                }
                catch (class_151 class_15119) {
                    throw ResizeableWindow.b(class_15119);
                }
            }
            resizeableWindow = this;
        }
        super.mouseMoved(d, d2);
    }

    @Override
    public JsonElement serialize() {
        long l = b ^ 0x4B0D740EE12AL;
        ResizeableWindow resizeableWindow = callSite;
        CallSite callSite = ResizeableWindow.n("F", (Object)super.serialize(), (long)-7743567677466039681L, (long)l);
        long unused0 = 0x77261D4BE3DFA0AAL ^ l;
        CallSite callSite2 = callSite;
        long unused1 = 0x313C0290D91077BEL ^ l;
        ResizeableWindow.n("F", (Object)callSite2, (Object)ResizeableWindow.n("\u00f1", " .33?", (long)-7743776682344771105L, (long)l), (Object)ResizeableWindow.n("\u00f1", (double)ResizeableWindow.n("\u00fa", (Object)resizeableWindow, (long)-7742839498307910567L, (long)l), (long)-7743000155171824192L, (long)l), (long)-7743077959993163215L, (long)l);
        ResizeableWindow.n("F", (Object)callSite2, (Object)ResizeableWindow.n("\u00f1", "]x\\z]i", (long)-7744120192161805995L, (long)l), (Object)ResizeableWindow.n("\u00f1", (double)ResizeableWindow.n("\u00fa", (Object)resizeableWindow, (long)-7744190803691890677L, (long)l), (long)-7743000155171824192L, (long)l), (long)-7743077959993163215L, (long)l);
        return callSite2;
    }

    public ResizeableWindow(String object, double d, double d2, double d3, double d4) {
        long l = b ^ 0x4C9B7F124918L;
        ResizeableWindow resizeableWindow = object2;
        Object object2 = object;
        Object object3 = object = resizeableWindow;
        Object object4 = object;
        ((ResizeableWindow)object).minWidth = 100.0;
        ((ResizeableWindow)object4).minHeight = 50.0;
        ((ResizeableWindow)object4).maxWidth = -1.0;
        ((ResizeableWindow)object3).maxHeight = -1.0;
        ((ResizeableWindow)object3).resizing = (2 & 5) != 0;
    }

    @Override
    public boolean mouseClicked(double d, double d2, int n) {
        int n2 = n;
        ResizeableWindow resizeableWindow = this;
        return super.mouseClicked(d, d2, n2);
    }

    public static void field633(String string) {
        field56 = string;
    }

    public static String field204() {
        return field56;
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static String e(byte[] byArray) {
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3BD8;
        if (ResizeableWindow.n[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])o.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    o.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/feature/window/ResizeableWindow", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = m[n2].getBytes("ISO-8859-1");
            ResizeableWindow.n[n2] = ResizeableWindow.e(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return ResizeableWindow.n[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ResizeableWindow.c(n, l);
        MethodHandle methodHandle = MethodHandles.constant(String.class, string2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return string2;
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/window/ResizeableWindow" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int G(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (C[n3] != null) {
            return n3;
        }
        Object object = A[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 3;
            case 1 -> 19;
            case 2 -> 6;
            case 3 -> 8;
            case 4 -> 32;
            case 5 -> 35;
            case 6 -> 52;
            case 7 -> 61;
            case 8 -> 10;
            case 9 -> 33;
            case 10 -> 27;
            case 11 -> 30;
            case 12 -> 2;
            case 13 -> 14;
            case 14 -> 56;
            case 15 -> 9;
            case 16 -> 1;
            case 17 -> 44;
            case 18 -> 39;
            case 19 -> 38;
            case 20 -> 51;
            case 21 -> 63;
            case 22 -> 49;
            case 23 -> 23;
            case 24 -> 26;
            case 25 -> 29;
            case 26 -> 28;
            case 27 -> 60;
            case 28 -> 16;
            case 29 -> 31;
            case 30 -> 54;
            case 31 -> 48;
            case 32 -> 62;
            case 33 -> 13;
            case 34 -> 5;
            case 35 -> 36;
            case 36 -> 0;
            case 37 -> 12;
            case 38 -> 59;
            case 39 -> 37;
            case 40 -> 21;
            case 41 -> 25;
            case 42 -> 41;
            case 43 -> 22;
            case 44 -> 11;
            case 45 -> 42;
            case 46 -> 57;
            case 47 -> 15;
            case 48 -> 55;
            case 49 -> 46;
            case 50 -> 40;
            case 51 -> 7;
            case 52 -> 58;
            case 53 -> 4;
            case 54 -> 45;
            case 55 -> 17;
            case 56 -> 43;
            case 57 -> 18;
            case 58 -> 24;
            case 59 -> 53;
            case 60 -> 20;
            case 61 -> 34;
            case 62 -> 50;
            default -> 47;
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
        ResizeableWindow.C[n3] = new String(cArray);
        return n3;
    }

    private static void i() {
        Object[] objectArray = A;
        A[0] = "j\u000b[4^\u0019f\u0003Z\u007f\u0017\u0011z\u000bX4s\u0005f\nyxS\u0013j\u0010";
        objectArray[1] = "{F\n\u0002\n%pI\u001bMw=cN\u0012\u0004";
        objectArray[2] = "tP5FQ\u0018\u007f_$\t1\u0001sS&U";
        objectArray[3] = Void.TYPE;
        ResizeableWindow.C[3] = "java/lang/Void";
        objectArray[4] = "\u000e\u000f6q9}\u0005\u0000'>S~\u0011\f,u";
        objectArray[5] = Double.TYPE;
        ResizeableWindow.C[5] = "java/lang/Double";
        objectArray[6] = "2v\u0014y\u0013\u0014.l\u0016%\t\u0000>o]4\r\b8j\u0007y\u0000\u00114*\u00152\u0000\u0015(v\u0016y\u0016\b3`\u001c O64j\u00178\u0016";
        objectArray[7] = "?nROu\u00063fS\u0004<\u000e/nQOX\u001a3oz\rw\u00049oK";
        objectArray[8] = "B\f~!6\\^\u0016|},HN\u00157l(@H\u0010m!-D]\u00127\u00ce";
        objectArray[9] = "\u0015uj\u0003K7\toh_Q#\u0019l#NU+\u001fiy\u0003\u03fd";
        objectArray[10] = "iF&\\H&u\\$\u0000R2e_o\u0011V:cZ5\\[#o\u001a'\u0017['sF$\\M:hP.\u0005\u0014\u0001cG(\b_2dX$%S=b[6";
        objectArray[11] = Boolean.TYPE;
        ResizeableWindow.C[11] = "java/lang/Boolean";
        objectArray[12] = "G!\u001e/>}n\u0018\u00025<!t\f\u00126w0s\u001f\u0014s*6h\u0019\u00183>}O\b\u0005)0={V";
        objectArray[13] = "ZG\u0012|h\u007fZG\u0005 dp@\f\u0005>deG}Wg4";
        objectArray[14] = "8\u001c%1[k3\u00134~:e8\u00180$";
        objectArray[15] = "3\t\u001cvKE2\u0018\u000bj-\u02d1\u000fC\tt\u0012\u001c~\u001e\u0001w\u0012~";
        objectArray[16] = "\\\u00103VM\f\u000f\u0016j5K_]*+RZ^K\u000e 5YI\b\u001ci\\\u001f]\rrh[P\u000fMHmU\u001cK1H;\n\u001aXWB!\rE3";
        objectArray[17] = "`|W(\bu4h\f'ih3i\u0010{.xZ6\u0016(\u0019z+m\u0013}\u000b\u0016`|W(\bu4h\f'i";
        objectArray[18] = "\u0006t\u0019(00D>\u0012uZ#V9\"l\u0016+F/\u000fzZw@{\u001b{+,E.\t\u0017";
        objectArray[19] = "\u001a$8\u0000aw\u001b5/\u001c\u00073G2>\r\u0007w]`2\u0001v,X5 ";
        objectArray[20] = "\u0001pT_D7^r\u0002P61?3\u0002^\n9E~\u001fI\u000e[\u000ed\t\u000fT!Cy\u001e\u000b6";
        objectArray[21] = "\ne5o{$Ugc`\t-UqEnh'Tk\u00058rvD{tcw#V";
        objectArray[22] = "M9\u00031s%\u0012;U>\u0001\u0247spHcq%\u0002+M6c";
        objectArray[23] = "nW<:E\u000f1Uj57\u0018=_m?S\u0002\"H\fk\u0006\u0011oOp)L\u001a2%";
        objectArray[24] = "\u0016\u0019Lfh I\u001b\u001ai\u001a)A\u001b<g{#H\u0017|1arX\u0007\rjd'J";
        objectArray[25] = "DS_\u0002\u0004-\u0006\u0019T_n>\u0014\u001edF,*\u001e\u0004jW\f<\u0012\u001e-P\f3\u001a\r\u0012\u0003\njy";
        objectArray[26] = ":\u00012\u007fp\u001ce\u0003dp\u0002\ni\bcac\u0016ks=om\u000e?\u001aghp\u001c";
        objectArray[27] = "\u000f0>mO\r\\6g\u000eO_\u001eR't\u0019\\Z;a`\u001c2_c.1JN\u001d)%l ";
        objectArray[28] = "@bpN0P\u001f`&ABP\u0013k-X#U\u001aq2OB\u0001Ob\u007fH>C\u0005i\"\"}@\u0011n{K'G\f|@";
        objectArray[29] = "\u000fg`c;9Pe6lI0Xe\u000fn%)Q\u0015ktw%]d0q\"7";
        objectArray[30] = "%q/,?y{az G\u04eb\u0018q?v)%q7+sGfb3+w. v6E";
        objectArray[31] = "tU\u001c\\G,+WJS5%+AsQY<*'\u0017K\u000b0&VLN^\"";
        objectArray[32] = "I.v\"\u0018RH?a>~\t\u00185c/\u0002iN/2?\u0012\u0018\u0015*g-";
        objectArray[33] = "LBT3K/NBKft\u02ffrV\\n\u001a+\u001b\u0010Hkth\b\u0014Ho\u001d.\u001c\u0011&";
        objectArray[34] = "\u0000@g*&j_B1%T\u0570>I-\u007f:>W\u000f9zT<T\ro-26N\n0F";
        Object[] objectArray2 = objectArray;
        objectArray[35] = "hocSOc7m5\\=\u027cV&(\u0001Mc'}-T_";
    }

    private static Class H(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ResizeableWindow.G(l, l2);
            object = A[n];
            try {
                if (!(object instanceof String)) break block2;
                ResizeableWindow.A[n] = clazz = Class.forName(C[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field q(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field r(Class clazz, String string, Class clazz2) {
        Field field = ResizeableWindow.q(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ResizeableWindow.r(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field I(long l, long l2) {
        int n = ResizeableWindow.G(l, l2);
        Object object = A[n];
        if (object instanceof String) {
            String string = C[n];
            int n2 = string.indexOf(8);
            Class clazz = ResizeableWindow.H(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ResizeableWindow.H(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ResizeableWindow.q(clazz3, string2, clazz2)) != null) {
                    ResizeableWindow.A[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ResizeableWindow.r(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ResizeableWindow.A[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ResizeableWindow.H(1023890895226140L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method q(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method r(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = ResizeableWindow.q(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ResizeableWindow.r(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method J(long l, long l2) {
        int n = ResizeableWindow.G(l, l2);
        Object object = A[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = C[n];
                int n3 = string2.indexOf(8);
                clazz3 = ResizeableWindow.H(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ResizeableWindow.H(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ResizeableWindow.q(clazz, string, clazz2, n2, classArray2)) != null) {
                        ResizeableWindow.A[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ResizeableWindow.H(1023890895226140L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ResizeableWindow.r(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ResizeableWindow.A[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ResizeableWindow.H(1023890895226140L, 0L);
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

    private static MethodHandle i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '\u00fa' || c == 'X' || c == '\u00d8' || c == '\u00b5') {
                field = ResizeableWindow.I(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00fa' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d8' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ResizeableWindow.J(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'F' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00f1' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object i(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = ResizeableWindow.i(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite n(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/feature/window/ResizeableWindow" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ResizeableWindow.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ResizeableWindow.class, "i", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T get(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T i(Object... args) { return null; }
    static <T> T n(Object... args) { return null; }
}

