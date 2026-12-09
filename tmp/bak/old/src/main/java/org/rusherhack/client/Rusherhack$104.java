/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.class_151;
import org.rusherhack.client.AutoCloseableImpl;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.logging.ILog;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$104
implements ILog {
    private AtomicBoolean field101;
    private final List<Runnable> field485;
    private static final long a = RusherhackImpl47.a(4695398851529444868L, -4673258496205451741L, MethodHandles.lookup().lookupClass()).a(77566619788298L);
    private static final Object[] b = new Object[38];
    private static final String[] d = new String[38];

    private /* synthetic */ void lambda$error$2(String object) {
        long l = a ^ 0x25CECC8E14A0L;
        Rusherhack$104 c_95E4A6 = object2;
        Object object2 = object;
        object = c_95E4A6;
        ((Rusherhack$104)object).error((String)object2);
    }

    @Override
    public void error(String object) {
        block4: {
            long l;
            block5: {
                l = a ^ 0x172C5E6E69DCL;
                CallSite callSite = Rusherhack$104.b("\u00d0", (long)-981312542495647201L, (long)l);
                Rusherhack$104 c_95E4A6 = object2;
                Object object2 = object;
                object = c_95E4A6;
                try {
                    try {
                        if (callSite == null) break block4;
                        if (Rusherhack$104.b("o", (long)-981226310006898762L, (long)l) == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$104.b("\u00d0", (Object)class_1512, (long)-980216601482515471L, (long)l);
                    }
                    Rusherhack$104.b("\u00d4", (Object)object, (long)-981515560626953576L, (long)l);
                    Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("o", (long)-981226310006898762L, (long)l), (long)-981208390526693907L, (long)l), (Object)object2, (int)Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("o", (long)-977664178823845572L, (long)l), (long)-980755228407725019L, (long)l), (long)-980684421931617655L, (long)l);
                    return;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$104.b("\u00d0", (Object)class_1513, (long)-980216601482515471L, (long)l);
                }
            }
            Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("\u00f0", (Object)object, (long)-981777933215943281L, (long)l), () -> ((Rusherhack$104)object).lambda$error$2((String)object2), (long)-980899259948526369L, (long)l);
        }
    }

    public Rusherhack$104() {
        long l = a ^ 0x5B6AA31778EL;
        Rusherhack$104 c_95E4A6 = this;
        this.field485 = new CopyOnWriteArrayList<Runnable>();
        Rusherhack$104 c_95E4A62 = this;
        c_95E4A6.field101 = new AtomicBoolean();
    }

    private /* synthetic */ void lambda$warn$1(String object) {
        long l = a ^ 0x3A66B90D56BFL;
        Rusherhack$104 c_95E4A6 = object2;
        Object object2 = object;
        object = c_95E4A6;
        ((Rusherhack$104)object).warn((String)object2);
    }

    private /* synthetic */ void lambda$debug$3(String object) {
        long l = a ^ 0x176D7288C09AL;
        Rusherhack$104 c_95E4A6 = object2;
        Object object2 = object;
        object = c_95E4A6;
        ((Rusherhack$104)object).debug((String)object2);
    }

    private void method13() {
        block12: {
            AtomicBoolean atomicBoolean;
            block13: {
                boolean bl;
                block11: {
                    long l = a ^ 0x76DFB1210BA6L;
                    int[] nArray = AutoCloseableImpl.invoke39();
                    try {
                        try {
                            try {
                                bl = this.field485.isEmpty();
                                if (nArray == null) break block11;
                                if (!bl) {
                                }
                                break block12;
                            }
                            catch (class_151 class_1512) {
                                throw Rusherhack$104.b(class_1512);
                            }
                            atomicBoolean = this.field101;
                            if (nArray != null) {
                            }
                            break block13;
                        }
                        catch (class_151 class_1513) {
                            throw Rusherhack$104.b(class_1513);
                        }
                        bl = atomicBoolean.get();
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$104.b(class_1514);
                    }
                }
                try {
                    if (!bl) {
                        Rusherhack$104 c_95E4A6 = this;
                        c_95E4A6.field101.set((4 ^ 5) != 0);
                        c_95E4A6.field485.forEach(Runnable::run);
                        Rusherhack$104 c_95E4A62 = this;
                        c_95E4A62.field485.clear();
                        atomicBoolean = c_95E4A62.field101;
                    }
                    break block12;
                }
                catch (class_151 class_1515) {
                    throw Rusherhack$104.b(class_1515);
                }
            }
            atomicBoolean.set(3 >> 2);
        }
    }

    private /* synthetic */ void lambda$info$0(String object) {
        long l = a ^ 0x7533FF0FF666L;
        Rusherhack$104 c_95E4A6 = object2;
        Object object2 = object;
        object = c_95E4A6;
        ((Rusherhack$104)object).info((String)object2);
    }

    @Override
    public void warn(String object) {
        block4: {
            long l;
            block5: {
                l = a ^ 0x250F47D52953L;
                CallSite callSite = Rusherhack$104.b("\u00d0", (long)-5553326115909395824L, (long)l);
                Rusherhack$104 c_95E4A6 = object2;
                Object object2 = object;
                object = c_95E4A6;
                try {
                    try {
                        if (callSite == null) break block4;
                        if (Rusherhack$104.b("o", (long)-5553279199042715847L, (long)l) == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$104.b("\u00d0", (Object)class_1512, (long)-5554451187613635714L, (long)l);
                    }
                    Rusherhack$104.b("\u00d4", (Object)object, (long)-5553001084199067113L, (long)l);
                    Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("o", (long)-5553279199042715847L, (long)l), (long)-5553714552912392862L, (long)l), (Object)object2, (int)Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("o", (long)-5553485319583343160L, (long)l), (long)-5553894417470995286L, (long)l), (long)-5553823903551655418L, (long)l);
                    return;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$104.b("\u00d0", (Object)class_1513, (long)-5554451187613635714L, (long)l);
                }
            }
            Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("\u00f0", (Object)object, (long)-5553162602334128896L, (long)l), () -> ((Rusherhack$104)object).lambda$warn$1((String)object2), (long)-5554038458103081904L, (long)l);
        }
    }

    @Override
    public void debug(String object) {
        block4: {
            long l;
            block5: {
                l = a ^ 0x34446C7EB7FEL;
                CallSite callSite = Rusherhack$104.b("\u00d0", (long)3189549199821210685L, (long)l);
                Rusherhack$104 c_95E4A6 = object2;
                Object object2 = object;
                object = c_95E4A6;
                try {
                    try {
                        if (callSite == null) break block4;
                        if (Rusherhack$104.b("o", (long)3189631239885005204L, (long)l) == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$104.b("\u00d0", (Object)class_1512, (long)3190713860912936403L, (long)l);
                    }
                    Rusherhack$104.b("\u00d4", (Object)object, (long)3189348587408407738L, (long)l);
                    Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("o", (long)3189631239885005204L, (long)l), (long)3188600500217369551L, (long)l), (Object)object2, (int)Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("o", (long)3192021556016167816L, (long)l), (long)3188983087366560263L, (long)l), (long)3189054169257438379L, (long)l);
                    return;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$104.b("\u00d0", (Object)class_1513, (long)3190713860912936403L, (long)l);
                }
            }
            Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("\u00f0", (Object)object, (long)3189152459319176109L, (long)l), () -> ((Rusherhack$104)object).lambda$debug$3((String)object2), (long)3188836856263592701L, (long)l);
        }
    }

    @Override
    public void info(String object) {
        block4: {
            long l;
            block5: {
                l = a ^ 0x72D121E4495CL;
                CallSite callSite = Rusherhack$104.b("\u00d0", (long)-3251096950662792545L, (long)l);
                Rusherhack$104 c_95E4A6 = object2;
                Object object2 = object;
                object = c_95E4A6;
                try {
                    try {
                        if (callSite == null) break block4;
                        if (Rusherhack$104.b("o", (long)-3251143579261771978L, (long)l) == null) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Rusherhack$104.b("\u00d0", (Object)class_1512, (long)-3249919097340982415L, (long)l);
                    }
                    Rusherhack$104.b("\u00d4", (Object)object, (long)-3251439290302479848L, (long)l);
                    Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("o", (long)-3251143579261771978L, (long)l), (long)-3250919606192427667L, (long)l), (Object)object2, (int)Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("o", (long)-3251349002337836944L, (long)l), (long)-3250528360556878683L, (long)l), (long)-3250599149857697271L, (long)l);
                    return;
                }
                catch (class_151 class_1513) {
                    throw Rusherhack$104.b("\u00d0", (Object)class_1513, (long)-3249919097340982415L, (long)l);
                }
            }
            Rusherhack$104.b("\u00d4", (Object)Rusherhack$104.b("\u00f0", (Object)object, (long)-3251489157539523313L, (long)l), () -> ((Rusherhack$104)object).lambda$info$0((String)object2), (long)-3250683396172991393L, (long)l);
        }
    }

    static {
        Rusherhack$104.a();
    }

    private static class_151 b(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (d[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 41;
            case 1 -> 51;
            case 2 -> 13;
            case 3 -> 15;
            case 4 -> 21;
            case 5 -> 63;
            case 6 -> 31;
            case 7 -> 3;
            case 8 -> 2;
            case 9 -> 53;
            case 10 -> 30;
            case 11 -> 6;
            case 12 -> 1;
            case 13 -> 27;
            case 14 -> 46;
            case 15 -> 58;
            case 16 -> 7;
            case 17 -> 28;
            case 18 -> 22;
            case 19 -> 29;
            case 20 -> 52;
            case 21 -> 19;
            case 22 -> 54;
            case 23 -> 12;
            case 24 -> 24;
            case 25 -> 44;
            case 26 -> 45;
            case 27 -> 62;
            case 28 -> 43;
            case 29 -> 5;
            case 30 -> 36;
            case 31 -> 14;
            case 32 -> 17;
            case 33 -> 39;
            case 34 -> 20;
            case 35 -> 26;
            case 36 -> 37;
            case 37 -> 34;
            case 38 -> 55;
            case 39 -> 23;
            case 40 -> 33;
            case 41 -> 61;
            case 42 -> 48;
            case 43 -> 59;
            case 44 -> 11;
            case 45 -> 35;
            case 46 -> 32;
            case 47 -> 50;
            case 48 -> 42;
            case 49 -> 38;
            case 50 -> 10;
            case 51 -> 4;
            case 52 -> 60;
            case 53 -> 57;
            case 54 -> 25;
            case 55 -> 40;
            case 56 -> 49;
            case 57 -> 0;
            case 58 -> 8;
            case 59 -> 47;
            case 60 -> 18;
            case 61 -> 16;
            case 62 -> 9;
            default -> 56;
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
        Rusherhack$104.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "sQZ-\u0017*oKXq\r>\u007fH\u0013`\t6yMI-\u0095";
        objectArray[1] = "@\u0015#h\u001as@\u001544\u0016|Z^4*\u0016i]/fsF";
        objectArray[2] = "\u0011M\u00105-)\rW\u0012i7=\u001dTYx35\u001bQ\u0003561\u000eSY\u03c8";
        objectArray[3] = "~\u0005M+W/b\u001fOwM;r\u001c\u0004fI3t\u0019^+D*xY_l\u000b-x\u0019NjRtg\u001eOr\u000b\bx\u0014BQ@\"e!C`R";
        objectArray[4] = "ruXO\u0018xl}B\u0000zdk`";
        objectArray[5] = "BWVv,\u0010IXG9M\u001eBSCc";
        objectArray[6] = Boolean.TYPE;
        Rusherhack$104.d[6] = "java/lang/Boolean";
        objectArray[7] = "CSzC#\u0001H\\k\f^\u0019[[bE";
        objectArray[8] = Integer.TYPE;
        Rusherhack$104.d[8] = "java/lang/Integer";
        objectArray[9] = Void.TYPE;
        Rusherhack$104.d[9] = "java/lang/Void";
        objectArray[10] = "\t&\u0018(Z\t\u00143@\n\u001b\u0004\f5";
        objectArray[11] = "\u001eiGA:(\u0002sE\u001d <\u0012p\u000e\f$4\u0014uTA\u0253";
        objectArray[12] = "Np";
        objectArray[13] = "\u0018{Sp\u000bI\u0006sI?FS\u001cyPcWY\u001cn\u000bpQS\u001fsF?dH\u001dwLrgS\u001dv@pK";
        objectArray[14] = "3J-D=S-B7\u000buS7H/L|Hwh4K`S4N)";
        objectArray[15] = "35{\u00014\u0012c0(h`n75{\u00154S`1(\u0007\nW1gkV7\u000054yh";
        objectArray[16] = "_\u0003N3)r\u0001\u000b\u001d0I4\u0003\u001a\"0+.\u0014\u0005G}.2\u0007f\u001cj.(\u0005\u0000\u001d3y n";
        objectArray[17] = "W\u0015C,\u000b\u001bQ\u0015\u0006#y\u01a0nA\u0001sHN\u0011K\u0000/Eu";
        objectArray[18] = "PR\\W_v\u0000W\u000f>\u0128\n\\\b]\u0001\u00017\u0002\u0000\u000e\u0002";
        objectArray[19] = "sW&u\u0015,#Ru\u001cT94\u000eK!\u0011j?\u0002r,T)whuzL7%\u000et#\u001b?N";
        objectArray[20] = "\u0000OG\u0018\fvPJ\u0014q^gW\rEq\u000f0\u0007\u0001@H\u0002uDI*OTmZ\u001bLN\r:Rp";
        objectArray[21] = "{%\rqH_*lLr2G,y5;I\u001f9nNg^K?\u0015\tbST#pDgOG@";
        objectArray[22] = "\u0002>)#yO\b?u.BYTo\u0013/x\nIi*\"=I\u0001\u0003-.:\nRnlt#Q8=uu%[^<,\"-0";
        objectArray[23] = "TrVX6R\u0018=Q^[M\u0007|0s\u0011\"T<\u0012\u00061O\u0015f\u000b][";
        objectArray[24] = "\\\u0012*W.{\u0002\u001ayTN)\u0000\u000bFT,'\u0017\u0014#\u0019);\u0004w";
        objectArray[25] = "\u001a;.Q<\u0010J>}8\u0467l\u001c4{Ix\u001dM}:J";
        objectArray[26] = "tsT L#$v\u0007I\u011a_w*^.\u00199vs\t&r";
        objectArray[27] = "!\u0002lw0~mMkq]J^?\u0010O\nAE9\u0001\u0013c|#\u0014=c/3$\u0012";
        objectArray[28] = "t\u001bk{Bk%R*x8{4f6rDkO\u00171kBy*Z4wQ\u001a";
        objectArray[29] = "~#?v$|2l8pIK\u001a\u0018E]\u0004\f~#?v$|2l8p";
        objectArray[30] = "GW\u007fC}ZAW:L\u000f\u0185~\u0000nYjF\u0010\u0006n\u001ce";
        objectArray[31] = "\u000fwT9A9Ax[. \u0258?.\u000ey\u001efMu\u0003!DY";
        objectArray[32] = "!r\u0018+\u0019am=\u001f-t[[]iOJc#dI?\u0006,$b";
        objectArray[33] = "\u0018\u0014kp\u000ffH\u00118\u0019\\`_L|\u0019\f \u001fZl \u0001e\\\u0012\u0006'W}B@`&\u000e*J+";
        objectArray[34] = "\r{eW\fG\\2$Tv]R&4\\v\bP,:M\u0010\t\t{2&";
        objectArray[35] = "p.v%\u001ff<aq#rL\u0003\u0010J\u007f\u0000**1:3O-,";
        objectArray[36] = "{\u0018D\u0002\u000f**Q\u0005\u0001u5'R1\u001a\u001e;@\u0019\u0005\u0012\u001cb\"WG\b\u0013[~N\u001b\u0014\u001e=\u007f\u0017L\u001cu";
        Object[] objectArray2 = objectArray;
        objectArray[37] = "d\u000f\u007f#K,4\n,J\u001467W\u0012wOj(Z+z\n)`0,,\u001272V-uE?Y";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$104.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$104.b[n] = clazz = Class.forName(d[n]);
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
        Field field = Rusherhack$104.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$104.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Rusherhack$104.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$104.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$104.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$104.a(clazz3, string2, clazz2)) != null) {
                    Rusherhack$104.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$104.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$104.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$104.b(384434562451208L, 0L);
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
        Method method = Rusherhack$104.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$104.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Rusherhack$104.a(l, l2);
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
                String string2 = d[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$104.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$104.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$104.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$104.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$104.b(384434562451208L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$104.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$104.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$104.b(384434562451208L, 0L);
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
            if (c == '\u00f0' || c == 'p' || c == 'o' || c == 'g') {
                field = Rusherhack$104.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00f0' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'p' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'o' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$104.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00d4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d0' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$104.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/Rusherhack$104" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$104.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

