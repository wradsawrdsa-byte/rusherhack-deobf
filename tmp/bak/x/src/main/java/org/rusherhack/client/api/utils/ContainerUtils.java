/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client.api.utils;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Comparator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1723;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_437;
import net.minecraft.class_465;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.ItemUtils;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public final class ContainerUtils
implements Globals {
    private static final long a = RusherhackImpl47.a(-5781477043013246320L, -7421848938334077522L, MethodHandles.lookup().lookupClass()).a(201146341879986L);
    private static final long b;
    private static final Object[] c;
    private static final String[] d;

    private static /* synthetic */ Boolean lambda$isContainerEmpty$2(AtomicBoolean object, Integer n, class_1799 object2) {
        boolean bl;
        block5: {
            block6: {
                long l = a ^ 0x2B955206C4A5L;
                String string = ItemUtils.invoke107();
                AtomicBoolean atomicBoolean = object;
                object = object2;
                object2 = atomicBoolean;
                try {
                    try {
                        bl = ((class_1799)object).method_7960();
                        if (string != null) break block5;
                        if (!bl) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ContainerUtils.a(class_1512);
                    }
                    ((AtomicBoolean)object2).set((3 ^ 3) != 0);
                    return 5 >> 2;
                }
                catch (class_151 class_1513) {
                    throw ContainerUtils.a(class_1513);
                }
            }
            bl = false;
        }
        return bl;
    }

    public static int getMenuSize(class_1703 class_17032) {
        int n;
        block12: {
            block13: {
                class_1703 class_17033;
                String string;
                block10: {
                    block11: {
                        long l = a ^ 0x5E0EAAC4F03L;
                        string = ItemUtils.invoke107();
                        try {
                            try {
                                class_17033 = class_17032;
                                if (string != null) break block10;
                                if (class_17033 == null) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw ContainerUtils.a(class_1512);
                            }
                            return 3 >> 2;
                        }
                        catch (class_151 class_1513) {
                            throw ContainerUtils.a(class_1513);
                        }
                    }
                    class_17033 = class_17032;
                }
                try {
                    try {
                        n = class_17033 instanceof class_1723;
                        if (string != null) break block12;
                        if (n != 0) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw ContainerUtils.a(class_1514);
                    }
                    return class_17032.field_7761.size();
                }
                catch (class_151 class_1515) {
                    throw ContainerUtils.a(class_1515);
                }
            }
            n = class_17032.field_7761.size() - (int)b;
        }
        return n;
    }

    public static void loopContainer(class_1703 class_17032, BiFunction<Integer, class_1799, Boolean> biFunction) {
        int n;
        long l = a ^ 0x217CCCAF50FL;
        String string = ItemUtils.invoke107();
        class_1703 class_17033 = class_17032;
        int n2 = n = 2 & 5;
        while (true) {
            block3: {
                if (n2 >= ContainerUtils.getMenuSize(class_17033)) break;
                class_1799 class_17992 = class_17033.method_7611(n).method_7677();
                try {
                    n2 = biFunction.apply(n, class_17992).booleanValue() ? 1 : 0;
                    if (string != null) continue;
                    if (n2 == 0) break block3;
                }
                catch (class_151 class_1512) {
                    throw ContainerUtils.a(class_1512);
                }
                return;
            }
            n2 = ++n;
        }
    }

    @Nullable
    public static class_1703 getContainerMenu() {
        long l = a ^ 0x451DEA34D56EL;
        return ContainerUtils.getContainerMenuFromScreen(Globals.mc.field_1755);
    }

    public static int findItem(class_1703 object, Predicate<class_1799> predicate, Comparator<class_1799> comparator) {
        long l = a ^ 0x27802BD3405BL;
        class_1703 class_17032 = object;
        AtomicReference atomicReference = new AtomicReference();
        object = new AtomicInteger(-1);
        ContainerUtils.loopContainer(class_17032, (BiFunction<Integer, class_1799, Boolean>)((Object)((class_1703)((Object)((BiFunction<Integer, class_1799, Boolean>)(arg_0, arg_1) -> ContainerUtils.lambda$findItem$1(predicate, comparator, (AtomicInteger)object, atomicReference, arg_0, arg_1))))));
        return ((AtomicInteger)object).get();
    }

    public static boolean isContainerEmpty(class_1703 object) {
        long l = a ^ 0x6DCABDBFCF7AL;
        class_1703 class_17032 = object;
        object = new AtomicBoolean((3 & 5) != 0);
        ContainerUtils.loopContainer(class_17032, (BiFunction<Integer, class_1799, Boolean>)((Object)((class_1703)((Object)((BiFunction<Integer, class_1799, Boolean>)(arg_0, arg_1) -> ContainerUtils.lambda$isContainerEmpty$2((AtomicBoolean)object, arg_0, arg_1))))));
        return ((AtomicBoolean)object).get();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Boolean lambda$findItem$1(Predicate object, Comparator comparator, AtomicInteger atomicInteger, AtomicReference atomicReference, Integer n, class_1799 object2) {
        int n2;
        block14: {
            block15: {
                AtomicInteger atomicInteger2;
                block17: {
                    String string;
                    block16: {
                        long l = a ^ 0x1F2D904F2099L;
                        string = ItemUtils.invoke107();
                        Object object3 = object;
                        object = object2;
                        object2 = object3;
                        try {
                            try {
                                try {
                                    n2 = object2.test(object);
                                    if (string != null) break block14;
                                    if (n2 == 0) break block15;
                                }
                                catch (class_151 class_1512) {
                                    throw ContainerUtils.a(class_1512);
                                }
                                if (comparator != null) break block16;
                            }
                            catch (class_151 class_1513) {
                                throw ContainerUtils.a(class_1513);
                            }
                            atomicInteger.set(n);
                            return (3 & 5) != 0;
                        }
                        catch (class_151 class_1514) {
                            throw ContainerUtils.a(class_1514);
                        }
                    }
                    try {
                        block18: {
                            try {
                                try {
                                    try {
                                        atomicInteger2 = atomicInteger;
                                        if (string != null) break block17;
                                        if (atomicInteger2.get() == -1) break block18;
                                    }
                                    catch (class_151 class_1515) {
                                        throw ContainerUtils.a(class_1515);
                                    }
                                    n2 = comparator.compare(object, (class_1799)atomicReference.get());
                                    if (string != null) break block14;
                                }
                                catch (class_151 class_1516) {
                                    throw ContainerUtils.a(class_1516);
                                }
                                if (n2 <= 0) break block15;
                            }
                            catch (class_151 class_1517) {
                                throw ContainerUtils.a(class_1517);
                            }
                        }
                        atomicReference.set(object);
                        atomicInteger2 = atomicInteger;
                    }
                    catch (class_151 class_1518) {
                        throw ContainerUtils.a(class_1518);
                    }
                }
                atomicInteger2.set(n);
            }
            n2 = 0;
        }
        return n2 != 0;
    }

    public static int findItem(class_1703 object, Predicate<class_1799> object2) {
        long l = a ^ 0x52CACA23EB12L;
        class_1703 class_17032 = object;
        object = object2;
        object2 = class_17032;
        return ContainerUtils.findItem((class_1703)object2, (Predicate<class_1799>)object, (Comparator<class_1799>)((Object)((class_1703)((Object)((Predicate)((Object)((Comparator)null)))))));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Nullable
    public static class_1703 getContainerMenuFromScreen(class_437 class_4372) {
        class_437 class_4373;
        String string;
        block17: {
            class_437 class_4374;
            block15: {
                block16: {
                    long l = a ^ 0x1D0C31411690L;
                    string = ItemUtils.invoke107();
                    class_4374 = class_4372;
                    try {
                        try {
                            try {
                                if (Globals.mc.field_1724 == null) return null;
                                class_4373 = class_4374;
                                if (string != null) break block15;
                            }
                            catch (class_151 class_1512) {
                                throw ContainerUtils.a(class_1512);
                            }
                            if (class_4373 != null) break block16;
                            return null;
                        }
                        catch (class_151 class_1513) {
                            throw ContainerUtils.a(class_1513);
                        }
                    }
                    catch (class_151 class_1514) {
                        throw ContainerUtils.a(class_1514);
                    }
                }
                class_4373 = class_4374;
            }
            try {
                try {
                    if (string != null) break block17;
                    if (!(class_4373 instanceof class_465)) return null;
                }
                catch (class_151 class_1515) {
                    throw ContainerUtils.a(class_1515);
                }
                class_4373 = class_4374;
            }
            catch (class_151 class_1516) {
                throw ContainerUtils.a(class_1516);
            }
        }
        class_4372 = (class_465)class_4373;
        try {
            if (string != null) {
                return null;
            }
        }
        catch (class_151 class_1517) {
            throw ContainerUtils.a(class_1517);
        }
        try {
            if (Globals.mc.field_1724.method_45015()) return ((class_465)class_4372).method_17577();
            return null;
        }
        catch (class_151 class_1518) {
            throw ContainerUtils.a(class_1518);
        }
    }

    private static /* synthetic */ boolean lambda$findItem$0(class_1792 object, class_1799 object2) {
        long l = a ^ 0x6327539086A5L;
        class_1792 class_17922 = object;
        object = object2;
        object2 = class_17922;
        return ((class_1799)object).method_31574((class_1792)object2);
    }

    public static boolean isContainerFull(class_1703 class_17032) {
        boolean bl;
        block5: {
            boolean bl2;
            block6: {
                long l = a ^ 0x5E761645AD01L;
                String string = ItemUtils.invoke107();
                try {
                    try {
                        boolean bl2 = ContainerUtils.findItem(class_17032, (Predicate<class_1799>)((Object)((class_1703)((Object)((Predicate<class_1799>)class_1799::method_7960)))));
                        bl2 = -1 != 0;
                        if (string != null) break block5;
                        if (bl == bl2) {
                        }
                        break block6;
                    }
                    catch (class_151 class_1512) {
                        throw ContainerUtils.a(class_1512);
                    }
                    return (4 ^ 5) != 0;
                }
                catch (class_151 class_1513) {
                    throw ContainerUtils.a(class_1513);
                }
            }
            boolean bl2 = false;
            bl2 = true;
        }
        return bl;
    }

    public static int findItem(class_1703 object, class_1792 object2) {
        long l = a ^ 0x37AD8B9E54B1L;
        class_1703 class_17032 = object;
        object = object2;
        object2 = class_17032;
        return ContainerUtils.findItem((class_1703)object2, arg_0 -> ContainerUtils.lambda$findItem$0((class_1792)object, arg_0), (Comparator<class_1799>)((Object)((class_1703)((Object)((Predicate)((Object)((Comparator)null)))))));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[57];
        d = new String[57];
        ContainerUtils.b();
        long l = a ^ 0xE1E38D928C2L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = -435535020091957359L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 18;
            case 1 -> 36;
            case 2 -> 56;
            case 3 -> 2;
            case 4 -> 33;
            case 5 -> 51;
            case 6 -> 17;
            case 7 -> 49;
            case 8 -> 21;
            case 9 -> 34;
            case 10 -> 62;
            case 11 -> 44;
            case 12 -> 63;
            case 13 -> 25;
            case 14 -> 45;
            case 15 -> 10;
            case 16 -> 50;
            case 17 -> 38;
            case 18 -> 24;
            case 19 -> 43;
            case 20 -> 31;
            case 21 -> 3;
            case 22 -> 55;
            case 23 -> 26;
            case 24 -> 28;
            case 25 -> 4;
            case 26 -> 32;
            case 27 -> 15;
            case 28 -> 59;
            case 29 -> 47;
            case 30 -> 14;
            case 31 -> 6;
            case 32 -> 5;
            case 33 -> 20;
            case 34 -> 37;
            case 35 -> 58;
            case 36 -> 27;
            case 37 -> 52;
            case 38 -> 53;
            case 39 -> 29;
            case 40 -> 12;
            case 41 -> 48;
            case 42 -> 35;
            case 43 -> 23;
            case 44 -> 11;
            case 45 -> 60;
            case 46 -> 39;
            case 47 -> 8;
            case 48 -> 42;
            case 49 -> 1;
            case 50 -> 16;
            case 51 -> 57;
            case 52 -> 30;
            case 53 -> 54;
            case 54 -> 46;
            case 55 -> 41;
            case 56 -> 0;
            case 57 -> 22;
            case 58 -> 61;
            case 59 -> 40;
            case 60 -> 13;
            case 61 -> 19;
            case 62 -> 9;
            default -> 7;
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
        ContainerUtils.d[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "B;L7B\u0013B;[kN\u001cXp[uN\t_\u0001\u000b(\u001f";
        objectArray[1] = "Z\u0003\u00049qwZ\u0003\u0013e}x@H\u0013{}mG9G#*";
        objectArray[2] = "Q\u0005\u007f\f+\u0002M\u001f}P1\u0016]\u001c6A5\u001e[\u0019l\f8\u0007WYmV0\u001bMYQV<\u001ak\u0003qN*";
        objectArray[3] = " fDD{T+iU\u000b\u0006L8n\\B";
        objectArray[4] = "@U\u001e!QN\\O\u001c}KZLLWlORJI\r!BKF\t\f{JW\\\t:`MONN\u0017jQn[N\u0015|";
        objectArray[5] = "jS\u001by)7jS\f%%8p\u0018\f;%-wi^bu";
        objectArray[6] = Boolean.TYPE;
        ContainerUtils.d[6] = "java/lang/Boolean";
        objectArray[7] = "\u0014\\~C@[\u0014\\i\u001fLT\u000e\u0017i\u0001LA\tf>[\u0018";
        objectArray[8] = "89'pqK890,}D\"r02}Q%\u0003bi,\u0011";
        objectArray[9] = "@\u0012A7u2\\\bCko&L\u000b\bzk.J\u000eR7f7FNauh%N\fU";
        objectArray[10] = "9x|Z-R9xk\u0006!]#3k\u0018!H$B:Gw\n";
        objectArray[11] = Integer.TYPE;
        ContainerUtils.d[11] = "java/lang/Integer";
        objectArray[12] = "9*?T\u0001\u00179*(\b\r\u0018#a(\u0016\r\r$\u0010zMUG";
        objectArray[13] = "m\u001drES\u007fm\u001de\u0019_pwVe\u0007_ep'7\\\u0007$";
        objectArray[14] = "YIH\u0010D\u001bYI_LH\u0014C\u0002_RH\u0001Ds\b\r\u001e";
        objectArray[15] = "(x\u0010s't#w\u0001<@v6|\u0001w{";
        objectArray[16] = "'V\u0016W\nG9^\f\u0018BG#T\u0014_K\\cu\tpQ\\.C\tYJ";
        objectArray[17] = "&2\u0003QB\u0000-=\u0012\u001e#\u000e&6\u0016D";
        objectArray[18] = "=B\u0006\u0014\u0017M6M\u0017[{N8O\u0015\u0014W";
        objectArray[19] = "'\u0001Vh\t '\u0001A4\u0005/=JA*\u0005::;\u0013qW|";
        objectArray[20] = "q56grHo=,(?Ru75t.Xu ng(Rv=#(\u001dIt9)e\u001eRt8%g2";
        objectArray[21] = Void.TYPE;
        ContainerUtils.d[21] = "java/lang/Void";
        objectArray[22] = "\u000e~\u0011D\r$\u0010v\u000b\u000bE$\n|\u0013LL?JO\u0015@G8\u0007~\u0013@";
        objectArray[23] = "\u0013Xg^\u000e3\rP}\u0011c)\u0014IpMA2\u0016K";
        objectArray[24] = "uJ\\\u0015q\tkBFZ<\u0013qH_\u0006-\u0019q_\u0004\u0015+\u0013rBIZ\u001e\bpFC\u0017\u0016\u0012kNM\u0011-";
        objectArray[25] = "+b0\u001fyU5j*P4O/`3\f%E/wh\u001f#O,j%P\u0016T.n/\u001d\u0005E'f4\u001b9C$";
        objectArray[26] = "EL\u0013U\bM\u0014\u000e\u0012YfQE\tn\f\u0006EH\u000f\b\u000e]U\u0014u\u0000\t\u0004CQ\u001b\u001f\\\rF(";
        objectArray[27] = "Jb4'\u007fNNr=5\u0006\\\u001dnH4`N+s\u007f4\u0006\u000e\u0002+}2yN\u000fynY6\u000e\u0010tdey\u000f\u001en\r";
        objectArray[28] = "n\u0007+D\u001fjj\u0017\"Vfy5\u0011~{\u001az1w/H_g?\boE\rtT\u0019t\u0003\u0007{5\u0016n\u0003\n\u0017dJr\\\u000f++K|Ff";
        objectArray[29] = "\u0010\u0017u\u0002\\_C\r:\u0016$H\u0010\u00129\u0010cXyFy\u001dB_E\tx\u0013X6\u0010\u0017u\u0002\\_C\r:\u0016$";
        objectArray[30] = ",\u0007\u0011D-J}\f\u000eGMD>\u001b\u0004RMF*\u001fYD'Q<\u0013_#&A:Z\u0007I1W6\\`H!Q\u007f\u0004\n_7]yc";
        objectArray[31] = "b\t\u0011A#\u0002w\u001c\u0000-#\u001aj\u0012\u0006ztD=Jj\u0014s\u000b<\u000b\u0015F!E:";
        objectArray[32] = "!rsH\u0013Rp0rD}Z!7\u000e\u0011\u001dZ,1h\u0013FJpK";
        objectArray[33] = "`@{\u000eI<c\u0011pEq,>\n\u007f~Aj?\u001e{B\u000ek1\u0004\u0012";
        objectArray[34] = "e[r^sCaK{L\nZ8L3kmX#B*FgD_\u00169\u0019zU V4Ki>5O:GjYdD%D\nPfI\"YdO3@' ";
        objectArray[35] = "\u000bW/j\u0007WXM`~\u007f_\u0004J@|\u001bC\u000f6.(\u001fX\u000b\na)\u0011Bb";
        objectArray[36] = "_NKu\u001cl\u0005\bBv!gSUEvHkj[EfL\r\bRN{[k\n\t^'!";
        objectArray[37] = "<\u000bqiAJnY?o<PhIa5Pb9\b9k\u000159Un2FS;\u000e~n<";
        objectArray[38] = "\u0002bvyp<\u000bf4z\u001b>_gk!w\f\t\"6y'[\u0003 s<t$\nfm'\u001bgRtk<}e\td7F";
        objectArray[39] = "~EzMsdzUs_\nv)I\bTle-T%^p\\)S>}p~!n(Igt\"5*\n7{)M:XhkD\b1\nzr;H<Xi\u0019";
        objectArray[40] = "'KgyA*3O|<&v&JngJDt\b1?&#2K1kA*6\t2\u0000";
        objectArray[41] = ",\u001b\u0019Zlx9\u000e\b6l`$\u0000\u000ea;>tYb_;<+\t\u001aOic;";
        objectArray[42] = "0@\u0019\u0015ZQ9M\u001dJ9K=\rtC\u0004P6\u0018H\f\u0005^,q\u001aJ[Y)\u001f\u0005\u001fR\\P";
        objectArray[43] = "\u001cM)u~`L\f{*\u0019{\u0011A\u0019#u|EZs4cpC=wq{i\u0005Sh$rl|";
        objectArray[44] = "\u0013g`/ceC&2p\u0004j\u001ekPyhyJp:n~uL\u0017";
        objectArray[45] = "\u0019\u001e\u00156P\u000fZ\u0002\u001ec6\u04cf V\u001foYYJ\r\u000bs_h";
        objectArray[46] = "O\\\"J$M\u0015\u001a+I\u0019RMD5I^B$\u001c(KyVB\u001es[%,O\\\"J$M\u0015\u001a+I\u0019";
        objectArray[47] = "f&\u0004|\u000bEb6\rnrQ\\mYpOH-8X|\u001e8g2O?\u0002I23Cnr";
        objectArray[48] = "\u000bd;t03Kiig[\"W{fh\fs\t(;\u0004dt_f:og%T-";
        objectArray[49] = "A40ZUjE$9H,y\u001a\"eePz\u001eD4V\u0015g\u0010;t[Gt{*o\u001dM{\u001a%u\u001d@\u0017\u0014|y^\\|F4dI,'F$oM\u0010hG*u$";
        objectArray[50] = "i2Tz^2`?P%=<d\u007f9,\u00003oj\u0005c\u0001=u\u0003";
        objectArray[51] = "v\"PUAd\u007f&\u0012V*f+'M\rFTyj\u0013R*?&4M\u0010L=}$\u0011j";
        objectArray[52] = "NI<kg<\u000eDnx\f&\u001eGe|`\u0014L\u0005<\"\fsN[cr0<OUy\u001b`>\u001aBb\"t:\u0001\u0007\u0005";
        objectArray[53] = "V/)8\u0019\u007fVb42ww\u0007#48\u001bES`i`H\u0012W-m/\u001cm\u0017 ?<w";
        objectArray[54] = "z\u0002\u001d%\u001d+u\u0018\u001d(q6y\u001fXD\u001a&h]C.\r0d[$x\u0011%t\u001eBzJ5(d";
        objectArray[55] = "E`n\u0010\u0011h\u0016npV{o\u0010\u001fiQ\u0000f\u0015f|D\u0011";
        Object[] objectArray2 = objectArray;
        objectArray[56] = "\u0006;MB'\nTsPUW\n\u000efEQ-\fihQDn\u0006\u0003\u007fGHha\u0002oA\u00010\u000b\u0015yM\u0007WQTc[Qk\u001eUmA8";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ContainerUtils.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                ContainerUtils.c[n] = clazz = Class.forName(d[n]);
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
        Field field = ContainerUtils.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ContainerUtils.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = ContainerUtils.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = ContainerUtils.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ContainerUtils.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ContainerUtils.c(clazz3, string2, clazz2)) != null) {
                    ContainerUtils.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ContainerUtils.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ContainerUtils.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ContainerUtils.f(1257670117412251L, 0L);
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
        Method method = ContainerUtils.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ContainerUtils.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = ContainerUtils.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = ContainerUtils.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ContainerUtils.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ContainerUtils.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        ContainerUtils.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ContainerUtils.f(1257670117412251L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ContainerUtils.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ContainerUtils.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ContainerUtils.f(1257670117412251L, 0L);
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
            if (c == 'L' || c == 'X' || c == '$' || c == '\u00f3') {
                field = ContainerUtils.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'L' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == '$' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ContainerUtils.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00e8' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'P' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ContainerUtils.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/ContainerUtils" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ContainerUtils.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

