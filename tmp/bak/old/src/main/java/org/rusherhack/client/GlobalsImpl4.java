/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package org.rusherhack.client;

import com.mojang.authlib.GameProfile;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.UUID;
import net.minecraft.class_151;
import net.minecraft.class_1657;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_745;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinAbstractClientPlayer;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

public class GlobalsImpl4
extends class_745
implements Globals {
    private boolean field535;
    private static final long b = RusherhackImpl47.a(-8778644404123022169L, 41545694985271282L, MethodHandles.lookup().lookupClass()).a(186084917848565L);
    private static final Object[] f = new Object[44];
    private static final String[] g = new String[44];

    public GlobalsImpl4(@Nullable class_1657 class_16572, String object) {
        block14: {
            int n;
            class_1657 class_16573;
            Object object2;
            CallSite callSite;
            long l;
            block11: {
                block12: {
                    block15: {
                        l = b ^ 0x2BDD4A27514FL;
                        callSite = GlobalsImpl4.b("\u00ba", (long)-5519165936300941424L, (long)l);
                        GlobalsImpl4 c_39B1C0 = object2;
                        object2 = object;
                        object = c_39B1C0;
                        class_16573 = class_16572;
                        if (callSite == null) break block15;
                        if (class_16573 == null) break block14;
                        class_16573 = class_16572;
                    }
                    try {
                        try {
                            if (callSite == null) break block11;
                            if (GlobalsImpl4.b("\u00fe", (Object)GlobalsImpl4.b("\u00fe", (Object)GlobalsImpl4.b("\u00fe", (Object)class_16573, (long)-5519369235429477197L, (long)l), (long)-5520212340340020972L, (long)l), (Object)object2, (long)-5519601335968119569L, (long)l) != false) {
                            }
                            break block12;
                        }
                        catch (class_151 class_1512) {
                            throw GlobalsImpl4.b("\u00ba", (Object)class_1512, (long)-5518093134098763577L, (long)l);
                        }
                        GlobalsImpl4.b("\u00fe", (Object)((IMixinAbstractClientPlayer)object), (Object)new class_640((GameProfile)GlobalsImpl4.b("\u00fe", (Object)class_16572, (long)-5519503296030854824L, (long)l), 3 >> 2), (long)-5520225777275394701L, (long)l);
                    }
                    catch (class_151 class_1513) {
                        throw GlobalsImpl4.b("\u00ba", (Object)class_1513, (long)-5518093134098763577L, (long)l);
                    }
                }
                class_16573 = class_16572;
            }
            object2 = GlobalsImpl4.b("\u00fe", (Object)class_16573, (long)-5519042759012357537L, (long)l);
            int n2 = n = 2 & 5;
            try {
                while (true) {
                    try {
                        if (n2 >= GlobalsImpl4.b("\u00fe", (Object)object2, (long)-5520130729551971762L, (long)l)) break;
                        int n3 = n++;
                        GlobalsImpl4.b("\u00fe", (Object)GlobalsImpl4.b("\u00fe", (Object)object, (long)-5520010408643827257L, (long)l), (int)n3, (Object)GlobalsImpl4.b("\u00fe", (Object)GlobalsImpl4.b("\u00fe", (Object)object2, (int)n3, (long)-5518668564275153757L, (long)l), (long)-5519006985819498080L, (long)l), (long)-5519711316213885117L, (long)l);
                        if (callSite == null) break block14;
                    }
                    catch (class_151 class_1514) {
                        throw GlobalsImpl4.b("\u00ba", (Object)class_1514, (long)-5518093134098763577L, (long)l);
                    }
                    n2 = n;
                }
            }
            catch (class_151 class_1515) {
                throw GlobalsImpl4.b("\u00ba", (Object)class_1515, (long)-5518093134098763577L, (long)l);
            }
            Object object3 = object;
            class_1657 class_16574 = class_16572;
            Object object4 = object;
            GlobalsImpl4.b("\u00fe", (Object)GlobalsImpl4.b("\u00fe", (Object)object4, (long)-5520010408643827257L, (long)l), (int)GlobalsImpl4.b("\u00fe", (Object)object2, (long)-5519138582701809981L, (long)l), (long)-5519378273108047141L, (long)l);
            GlobalsImpl4.b("\u00fe", (Object)object4, (Object)class_16572, (long)-5518756046367182146L, (long)l);
            GlobalsImpl4.b("\u00fe", (Object)object3, (float)GlobalsImpl4.b("\u00d3", (Object)class_16574, (long)-5518822819527763639L, (long)l), (long)-5518277022666764234L, (long)l);
            GlobalsImpl4.b("\u00fe", (Object)object3, (boolean)GlobalsImpl4.b("\u00fe", (Object)class_16574, (long)-5518931768710877662L, (long)l), (long)-5519551063746095573L, (long)l);
        }
    }

    @Override
    public boolean method_5810() {
        return (3 ^ 3) != 0;
    }

    public boolean invoke17() {
        long l = b ^ 0x7ADD018C8DF3L;
        return (boolean)GlobalsImpl4.b("\u00d3", (Object)this, (long)8059128795159048021L, (long)l);
    }

    public GlobalsImpl4(@NotNull class_1657 class_16572) {
        super(c_39B1C0, c_39B1C0.method_5477().getString());
        GlobalsImpl4 c_39B1C0 = class_16573;
        class_1657 class_16573 = class_16572;
        class_16572 = c_39B1C0;
        class_1657 class_16574 = class_16573;
    }

    public void invoke(boolean bl) {
        long l = b ^ 0x1783BEB73358L;
        boolean bl2 = bl;
        GlobalsImpl4 c_39B1C0 = this;
        GlobalsImpl4.b("X", (Object)c_39B1C0, (boolean)bl2, (long)-3351615258494496258L, (long)l);
    }

    static {
        GlobalsImpl4.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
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
            case 0 -> 49;
            case 1 -> 19;
            case 2 -> 16;
            case 3 -> 27;
            case 4 -> 4;
            case 5 -> 18;
            case 6 -> 51;
            case 7 -> 62;
            case 8 -> 24;
            case 9 -> 63;
            case 10 -> 26;
            case 11 -> 43;
            case 12 -> 22;
            case 13 -> 34;
            case 14 -> 6;
            case 15 -> 33;
            case 16 -> 57;
            case 17 -> 55;
            case 18 -> 2;
            case 19 -> 17;
            case 20 -> 13;
            case 21 -> 58;
            case 22 -> 9;
            case 23 -> 48;
            case 24 -> 41;
            case 25 -> 8;
            case 26 -> 59;
            case 27 -> 3;
            case 28 -> 56;
            case 29 -> 28;
            case 30 -> 38;
            case 31 -> 1;
            case 32 -> 52;
            case 33 -> 47;
            case 34 -> 53;
            case 35 -> 50;
            case 36 -> 12;
            case 37 -> 31;
            case 38 -> 14;
            case 39 -> 54;
            case 40 -> 42;
            case 41 -> 37;
            case 42 -> 39;
            case 43 -> 30;
            case 44 -> 25;
            case 45 -> 45;
            case 46 -> 15;
            case 47 -> 46;
            case 48 -> 23;
            case 49 -> 10;
            case 50 -> 29;
            case 51 -> 61;
            case 52 -> 21;
            case 53 -> 40;
            case 54 -> 11;
            case 55 -> 36;
            case 56 -> 20;
            case 57 -> 0;
            case 58 -> 5;
            case 59 -> 60;
            case 60 -> 35;
            case 61 -> 44;
            case 62 -> 7;
            default -> 32;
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
        GlobalsImpl4.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "\u0017\u0018>ByH\u000b\u0002<\u001ec\\\u001b\u0001w\u000fgT\u001d\u0004-B\u02ad";
        objectArray[1] = Boolean.TYPE;
        GlobalsImpl4.g[1] = "java/lang/Boolean";
        objectArray[2] = Float.TYPE;
        GlobalsImpl4.g[2] = "java/lang/Float";
        objectArray[3] = Void.TYPE;
        GlobalsImpl4.g[3] = "java/lang/Void";
        objectArray[4] = "6\fQZM\u00166\fF\u0006A\u0019,GF\u0018A\f+6\u0014A\u0011";
        objectArray[5] = "LUvO\"_LUa\u0013.PV\u001ea\r.EQo3Wz\u0001";
        objectArray[6] = "I\u00127\u0000a[I\u0012 \\mTSY BmAT(r\u0018:\u0003";
        objectArray[7] = Integer.TYPE;
        GlobalsImpl4.g[7] = "java/lang/Integer";
        objectArray[8] = "M\u0017gv^+M\u0017p*R$W\\p4R1P-\"o\n{";
        objectArray[9] = "\u0004I&&Xg\u0004I1zTh\u001e\u00021dT}\u0019sc:\f9";
        objectArray[10] = "\\\u0014lN9v\\\u0014{\u00125yF_{\f5lA.+Qd";
        objectArray[11] = "BbwTC`Bb`\bOoX)`\u0016Oz_X5I\u0016";
        objectArray[12] = "0_,B3j;P=\rNr(W4D";
        objectArray[13] = "``|l\\@kom#=N`diy";
        objectArray[14] = "h\u0004ZI{ma\nY\u00008c~\u001f_\u000b\u007f`%,V\nsRy\u0004Q\u000ezg";
        objectArray[15] = "5\u0016;6&M5\u0016,j*B/],t*W(,}-}\u0015";
        objectArray[16] = "\\X\u000bH\u001e\u0007@B\t\u0014\u0004\u0013PAB\u0005\u0000\u001bVD\u0018H\u0277";
        objectArray[17] = "u\n";
        objectArray[18] = "D3,\u001fWJX).CM^H*eRIVN/?\u001fDOBo\f]J]J-8";
        objectArray[19] = "x3P\u0006x]d)RZbIt*\u0019KfAr/C\u0006kX~oVKiMd2XZy\u0006r/CA~Q9\bzArAy\u0000U[~Zv\"CkfAr/CxfIn$E";
        objectArray[20] = "\u001a0\u0010fp\u000b\u001a0\u0007:|\u0004\u0000{\u0007$|\u0011\u0007\nR|-";
        objectArray[21] = "CP\f\u000eKzDC\u0017~P*\u0003O\u0013\u0012bzO\u0013K~\f*NU\u0013\u0003S?BUtDP(\u000e\u0011\u0016GM\"\u0018/";
        objectArray[22] = "xb_\u0012,I\u007fqDb;t~b\u0019_c\u0015*d\u001b\u001cRN;#\u001aS3\u001a=!Yb";
        objectArray[23] = "F[|&\n7AHgV\u04b9\nCHa+\rxK_f-";
        objectArray[24] = "T?k\u0017ZgW:|\u001a(r\u0005xe\u001eD@S=8E\u0018\u0017Tjc\u0005M&Syo\u001a(";
        objectArray[25] = "P)B\u0016MKW:N\t(\u001f\u0001;D\rD-Rx\u0019Q\u0012zQ-\u001e\nC\u0010P,N\u000e(";
        objectArray[26] = "FR\n<fVEW\u001d1\u0014C\u0017\u0015\u00045xqGV]o\u0014\u001f\u0016\f\u0019+f\u0017\u0001\u000b\u001fR";
        objectArray[27] = "W\u001eVSQ_\r\u0013ZD:F\u0007\u001eG_VtUS\u0018\u0002:\u001e\u0016\u0013LSFD\u001b\u001f[8";
        objectArray[28] = "K;>%\u001e\u0000L(%U\u0005P\u000b$!97\u0000H}wU^\r\u0007*'.\u000e[H>Fo\u0005R\u0006z$l\u0018X\u0010D";
        objectArray[29] = "P0r<9nS5e1Kp\rfx>\u001c V7%Rrs]q{/-fQq";
        objectArray[30] = "jV\n*\f&mE\u00065ir;D\f1\u0005@k\u0004Wfi*<\u0002\f=\u0003+=R\bVTk'S\u0007*\u000ef+Dl";
        objectArray[31] = "LQi?\u0013[\u0003\u0004=.(K\u0012\u000433\u007f\u001cMYh_\u0017TB\u001318\u0019B\u0014\u0005";
        objectArray[32] = "W\u001du\u0016\u0002\u001a\u0004N:\u000fc\u0018\u001e\r#\u000f\u0018uV\u00161\u0002\u001f\u0017\u0017LsZcL\u000b\u00157\u0012\u0011D\u001c\u00121k";
        objectArray[33] = "`*`*A(g9l5$|18f1HNax:i$$6~f=N%7.bV\u0019e-/m*Ch!8\u0006lAv-zdo\\|;D";
        objectArray[34] = "]\u0017PY-q^\u0012GT_d\fP^P3V^\u0017\u0005\u000b_hZPB\u000fb1\bWX7";
        objectArray[35] = "\u0010.Ru@\u0004\u0017=I\u0005[TP1Mii\u0004\u0012o\u0012\u0005\u0007UI,Sw\u000fBN**?[V]oH<F\\KQ";
        objectArray[36] = "\u0007jA\u0005\u0014D\u0004oV\bfQV-O\f\nc\u0006m\u0010Tf]G8^\u0014YYKiLk";
        objectArray[37] = "\u001c!z&QG\u001b2v94\u0013M3|=X!\u001ev k\nv\u001d%&:_\u001c\u001c$v>4LE mdVOX*{Z";
        objectArray[38] = "&\u0005J\\\u001e~s^CV\"\u0246L\u0004\u000e]\u001a*v\u0011P\u0000\u001eG";
        objectArray[39] = "}t\u0006\u0004\u001br/s\u0004\u0002j|zL[\u0006Ty*2\u0014S\u0000h";
        objectArray[40] = "eJmMYCaF<_&\u0013aJ_@\\\u001djY\u0004\fKCqWk_\u0018\fh6";
        objectArray[41] = "\u0017|%KY/@,:O\"h\u0016?\u0002FKb\u00169\u001bDLt{.eC\u001bq\u00073%IK\u0013A&5S\u001cqB;?E\"";
        objectArray[42] = "v`{XpOqs`(k\u001f6\u007fdDYIs\"?\u0018\u000eN$y\u007fM?I7u`(";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "+lQC\u0002D,\u007f]\\g\u0010z~WX\u000b\"*>\f\u000egH}8WT\rI|hS?";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = GlobalsImpl4.e(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                GlobalsImpl4.f[n] = clazz = Class.forName(g[n]);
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
        Field field = GlobalsImpl4.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = GlobalsImpl4.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = GlobalsImpl4.e(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = GlobalsImpl4.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = GlobalsImpl4.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = GlobalsImpl4.c(clazz3, string2, clazz2)) != null) {
                    GlobalsImpl4.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = GlobalsImpl4.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        GlobalsImpl4.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = GlobalsImpl4.f(981142889281965L, 0L);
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
        Method method = GlobalsImpl4.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = GlobalsImpl4.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = GlobalsImpl4.e(l, l2);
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
                clazz3 = GlobalsImpl4.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = GlobalsImpl4.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = GlobalsImpl4.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        GlobalsImpl4.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = GlobalsImpl4.f(981142889281965L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = GlobalsImpl4.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        GlobalsImpl4.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = GlobalsImpl4.f(981142889281965L, 0L);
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
            if (c == '\u00d3' || c == 'X' || c == 'T' || c == 'l') {
                field = GlobalsImpl4.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d3' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'X' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'T' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = GlobalsImpl4.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00fe' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ba' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = GlobalsImpl4.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/GlobalsImpl4" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(GlobalsImpl4.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

