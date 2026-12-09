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
import java.util.function.BiFunction;
import net.minecraft.class_151;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.utils.ContainerUtils;
import org.rusherhack.client.api.utils.InventoryUtils;
import org.rusherhack.client.impl.Rusherhack$102;
import org.rusherhack.client.impl.RusherhackImpl33;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.Rusherhack$261;
import org.rusherhack.client.impl.ExtraChest;
import org.rusherhack.core.event.listener.EventListener;
import org.rusherhack.local.LocalAccess;

public final class Rusherhack$144
extends Rusherhack$102 {
    public final /* synthetic */ ExtraChest field37;
    private static final long a = RusherhackImpl47.a(5665982823581735439L, -94865347208959528L, MethodHandles.lookup().lookupClass()).a(116564760474522L);
    private static final Object[] c = new Object[55];
    private static final String[] f = new String[55];

    public Rusherhack$144(ExtraChest eventListener) {
        super((ExtraChest)eventListener2, Rusherhack$261.STEAL, ((ExtraChest)c_D3C10E).field410, ((ExtraChest)c_D3C10E).invoke38, ((ExtraChest)c_D3C10E).method18, ((ExtraChest)c_D3C10E).string82);
        long l = a ^ 0xAFEBE071D46L;
        Rusherhack$144 c_D3C10E = eventListener2;
        EventListener eventListener2 = eventListener;
        eventListener = c_D3C10E;
        ((Rusherhack$144)eventListener).field37 = eventListener2;
        EventListener eventListener3 = eventListener2;
        EventListener eventListener4 = eventListener2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void field539(class_1703 object) {
        block7: {
            long l = a ^ 0x15FB7D06983DL;
            int n = RusherhackImpl33.field535();
            Rusherhack$144 c_D3C10E = object2;
            Object object2 = object;
            object = c_D3C10E;
            try {
                block6: {
                    try {
                        try {
                            if (n == 0) return;
                            if (ContainerUtils.isContainerEmpty((class_1703)object2)) break block6;
                        }
                        catch (class_151 class_1512) {
                            throw Rusherhack$144.a(class_1512);
                        }
                        if (!InventoryUtils.isInventoryFull()) break block7;
                    }
                    catch (class_151 class_1513) {
                        throw Rusherhack$144.a(class_1513);
                    }
                }
                ((Rusherhack$144)object).field37.field339 = Rusherhack$261.OFF;
                return;
            }
            catch (class_151 class_1514) {
                throw Rusherhack$144.a(class_1514);
            }
        }
        ContainerUtils.loopContainer((class_1703)object2, (BiFunction<Integer, class_1799, Boolean>)((Object)((class_1703)((Object)((BiFunction<Integer, class_1799, Boolean>)(arg_0, arg_1) -> ((Rusherhack$144)object).lambda$tick$0((class_1703)object2, arg_0, arg_1))))));
    }

    private /* synthetic */ Boolean lambda$tick$0(class_1703 class_17032, Integer n, class_1799 object) {
        int n2;
        block12: {
            long l;
            block13: {
                int n3;
                block10: {
                    block11: {
                        l = a ^ 0x495B6F7E9AA6L;
                        n3 = RusherhackImpl33.field192();
                        Rusherhack$144 c_D3C10E = object2;
                        Object object2 = object;
                        object = c_D3C10E;
                        try {
                            try {
                                Object object3 = object;
                                n2 = ((Rusherhack$102)object3).field427.ticksPassed((Integer)((Rusherhack$144)object3).field37.string82.getValue());
                                if (n3 != 0) break block10;
                                if (n2 == 0) {
                                }
                                break block11;
                            }
                            catch (class_151 class_1512) {
                                throw Rusherhack$144.a(class_1512);
                            }
                            return (2 ^ 3) != 0;
                        }
                        catch (class_151 class_1513) {
                            throw Rusherhack$144.a(class_1513);
                        }
                    }
                    n2 = Rusherhack$144.b("\u00c6", (Object)object, (Object)object2, (long)-806633571287978935L, (long)l);
                }
                try {
                    try {
                        if (n3 != 0) break block12;
                        if (n2 == 0) {
                        }
                        break block13;
                    }
                    catch (class_151 class_1514) {
                        throw Rusherhack$144.a(class_1514);
                    }
                    return (3 & 4) != 0;
                }
                catch (class_151 class_1515) {
                    throw Rusherhack$144.a(class_1515);
                }
            }
            Globals.mc.field_1761.drawRectangle((int)class_17032.field_7763, (int)n, (int)(3 >> 2), ((Object)class_1713.field_7794), Rusherhack$144.b("\u00eb", (Object)Globals.mc, (long)-810313225123514125L, (long)l));
            n2 = 5 >> 3;
            ((Rusherhack$102)object).field427.reset();
        }
        return n2 != 0;
    }

    static {
        Rusherhack$144.b();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int e(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (f[n3] != null) {
            return n3;
        }
        Object object = c[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 56;
            case 1 -> 29;
            case 2 -> 4;
            case 3 -> 41;
            case 4 -> 43;
            case 5 -> 63;
            case 6 -> 10;
            case 7 -> 31;
            case 8 -> 26;
            case 9 -> 18;
            case 10 -> 58;
            case 11 -> 49;
            case 12 -> 35;
            case 13 -> 53;
            case 14 -> 32;
            case 15 -> 7;
            case 16 -> 2;
            case 17 -> 6;
            case 18 -> 13;
            case 19 -> 51;
            case 20 -> 57;
            case 21 -> 42;
            case 22 -> 45;
            case 23 -> 22;
            case 24 -> 8;
            case 25 -> 0;
            case 26 -> 1;
            case 27 -> 5;
            case 28 -> 16;
            case 29 -> 36;
            case 30 -> 24;
            case 31 -> 47;
            case 32 -> 27;
            case 33 -> 15;
            case 34 -> 20;
            case 35 -> 54;
            case 36 -> 3;
            case 37 -> 25;
            case 38 -> 39;
            case 39 -> 14;
            case 40 -> 19;
            case 41 -> 46;
            case 42 -> 33;
            case 43 -> 17;
            case 44 -> 21;
            case 45 -> 44;
            case 46 -> 40;
            case 47 -> 60;
            case 48 -> 12;
            case 49 -> 34;
            case 50 -> 37;
            case 51 -> 9;
            case 52 -> 52;
            case 53 -> 28;
            case 54 -> 30;
            case 55 -> 11;
            case 56 -> 38;
            case 57 -> 62;
            case 58 -> 23;
            case 59 -> 50;
            case 60 -> 61;
            case 61 -> 48;
            case 62 -> 55;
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
        Rusherhack$144.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = c;
        c[0] = "P[#\"6.LA!~,:\\Bjo(2ZG0\"-6OEj\u0370";
        objectArray[1] = Integer.TYPE;
        Rusherhack$144.f[1] = "java/lang/Integer";
        objectArray[2] = "h;Xl\r\u0007t!Z0\u0017\u0013d\"\u0011!\u0013\u001bb'Kl\u0016\u001fw%\u0011\u04c3";
        objectArray[3] = "N#5\u0000\u001f\"R97\\\u00056B:|M\u0001>D?&\u0000\u0004:Q=|\u0202";
        objectArray[4] = "\u00185/\u007f#B\u0004/-#9V\u0014,f2=^\u0012)<\u007f8Z\u0007+f\u0122";
        objectArray[5] = "[vzc\u0005\u0018[vm?\t\u0017A=m!\t\u0002FL?xY";
        objectArray[6] = "OE-\u0011 HS_/M:\\C\\d\\>TEY>\u00113MI\u0019?K;QS\u0019\tP<IA^$Z hT^&L";
        objectArray[7] = "\u0002sf`in\u0002sq<ea\u00188q\"et\u001fI#y44";
        objectArray[8] = "\u0001\u0019D\"i0\u001f\u0011^m!0\u0005\u001bF*(+E:[\u00052+\b\f[,)";
        objectArray[9] = Void.TYPE;
        Rusherhack$144.f[9] = "java/lang/Void";
        objectArray[10] = "wa\u0004L'_k{\u0006\u0010=K{xM\u00019C}}\u0017L4Zq=\u0016\u0016<Fk=*\f#Ovg\f\u0010,\u007flz\u000f\u0011";
        objectArray[11] = Boolean.TYPE;
        Rusherhack$144.f[11] = "java/lang/Boolean";
        objectArray[12] = "\u000b]^\u000e\u0018H\u0017G\\R\u0002\\\u0007D\u0017C\u0005O\u0001\u0001JE\u001eI\rA^\u000e/S\u0011BjE\u001eI\rA^";
        objectArray[13] = "e\u0004\u0010@#ky\u001e\u0012\u001c9\u007fi\u001dY\r>loX\u0004\u000b%jc\u0018\u0010@\u001fkg\u0014\u0012\u001c\u0002{~\u0002\u001e\u00006";
        objectArray[14] = "\u0018\u001b\u001d\\ O\u0004\u0001\u001f\u0000:[\u0014\u0002T\u0011=H\u0012G\t\u0017&N\u001e\u0007\u001d\\\u001eS\u0004\u001d)\u0017&N\u001e\u0007\u001d";
        objectArray[15] = "<Dqa\\E ^s=FQ0]8,BY6XbaG]#Z8\u009e";
        objectArray[16] = "\n\u001dQ<\fR\u0016\u0007S`\u0016F\u0006\u0004\u0018q\u0011U\u0000ACf\u0017K\u0016Ab{\u0013B\u0017";
        objectArray[17] = "7Aw:;#7A`f7,-\n`x79*{2#os";
        objectArray[18] = "\u0002\u0003//\u001bb\u0002\u00038s\u0017m\u0018H8m\u0017x\u001f9h0F";
        objectArray[19] = "\u0013\u00060\u0005M:\u0013\u0006'YA5\tM'GA \u000e<s\u001f\u0016";
        objectArray[20] = "'zwN\\\u0007;`u\u0012F\u0013+c>\u0003A\u0000-&c\u0005Z\u0006!fwN}\u0017<|y\u000eI";
        objectArray[21] = "l\"\u0011Ts\u0002g-\u0000\u001b\u0012\fl&\u0004A";
        objectArray[22] = "{?R\u000b\u0007Hp0CDkK~2A\u000bG";
        objectArray[23] = "O=5,FLO=\"pJCUv\"nJVR\u0007w1\u001d";
        objectArray[24] = "S[\u000eC4AXT\u001f\fSCM_\u001fGh";
        objectArray[25] = "\u0018\u0010\u0010ZG8\u0018\u0010\u0007\u0006K7\u0002[\u0007\u0018K\"\u0005*UC\u001bb";
        objectArray[26] = "ta;\u001e\u0018;ta,B\u00144n*,\\\u0014!i[~\u0006@e";
        objectArray[27] = "Ij6\u0000!xUp4\\;lEs\u007fM?dCv%\u00002}O6\u0016B<oGt\"";
        objectArray[28] = "Gm\u001bhH\t@g^au\u0437.|\u001fiI\\\u001e+BfI";
        objectArray[29] = "\u0006b\u001c\\\u0011K\u0001hYU,\u0465orNG\u0013\u0006WrMI\u0013{_#LE\u0012\u0002\u001fg\u0016K,";
        objectArray[30] = "\bsr2\tH\f7pup\u03552sy5H@\fp 7\u0013";
        objectArray[31] = "\u0016\\QT0FQ\u001cC\u0005\n\u0015KN^\t]D\u0015\u001d\u0001es\u0017I^Q\u001c;\tG";
        objectArray[32] = "\u001b\u0010\u000eZO}\u0001\u001a_Xp|\u0011\u001eV\u000b'+OI\u000eg\u001cj\u001b\u001cN\r\t\"\u000f\u001c";
        objectArray[33] = "\u0003&fk>\u0011\u0014{~b[\u0015\u00037Fs?\u0007\u0003Kuda\u0007S1#we\u0011n";
        objectArray[34] = "\u001cY\u001c\u0012\u0007}\u0017\u0005\u0001w\u01be\u001e\u0005\u000f\u001a\n\u0005gM\u0011\u0014w";
        objectArray[35] = "\u000ea3+D;Jr+iy9Um!\u001e\u001e;Nc83\u0014'26&>Hg\u000fqf,\u0019]\f788\u0014b\nc6hycNui3\u0006 N43U";
        objectArray[36] = "\u0007\u00160Xx~\u001d\u001caZG\u007f\r\u0018h\t\u0010(SK5e(q\u000fNjZ'h\u000b\u0004";
        objectArray[37] = "S\u0014w\n\u001c&WO4\u001dd=\u0017hm\u0005\t:\u0010Nq\n*!\bM\u000bK^7\u0005\u0017r\u000b\u001am\u000b)";
        objectArray[38] = "E\r36=@F\b,'AHCO\r1%TH3*4\"TNJb*,)";
        objectArray[39] = "\u001f+BN\u001b\u0004\u001bo@\tb\u03d8% \u0019\u0014\u0010W\u001f|\u001e\f\f";
        objectArray[40] = "uxI;I)q<K|0\u024bO+LjN+%#\u0010hB";
        objectArray[41] = "EDsb\u0003JA\u0000q%z\u01e6\u007f\u0017v3\u0004H\u0015\u001f*1\b";
        objectArray[42] = "\u0000\n<^Y5A\u0000=\u0013<\u00de;YzY\u0002tY]>[E";
        objectArray[43] = "UR\u0006Fm6\u0011A\u001e\u0004P1\u0012r\u000b^,9\b_\u0001B\u001d5\u0011E\u001d8l/\u0002\bV\u0005+o\u0010Yl\bj;\u0000\u0007\u0015H.a\u000e9";
        objectArray[44] = ".\"}\t.ny\u007fr\tK$)faIK`8b<S4#8#f5";
        objectArray[45] = "/]\nM@<x\u0000\u0005M%p$\t\u0018\n}e>\u0019\u0016\u001d%u)\u0001\u0006\u001a\\=7\u000f{A\u001fg,\\\u0002\u0001[=\"b";
        objectArray[46] = "q\b'PM9zT:5\u04e9Zh^!HO# @/5";
        objectArray[47] = ")v2^+\u0016h|3\u0013NG\u0012#tX)\u0015\"v'\\2..%t\u0005u\u001e{vp\u001eN";
        objectArray[48] = "!\u001fL{?\\,\u0004\u0018{FG&\u0018\u000b(\u0001WOLL./\u00076\f\bt!9!\u001fL{?\\,\u0004\u0018{F";
        objectArray[49] = "]\n{T\u0016D^Sy\u000f|!;w\u000b(|@W\u0003z\u0006BC\u000e\u0001!";
        objectArray[50] = "\u0018I`$t;\u001c\rbc\r\u03ba\"C%end\\J$j`";
        objectArray[51] = "\\?m\r\u000b3S&iGmi^#nQ\u0001[\tn6\bmu_<s]\u0014=A2\u000eO\u0001oN4w\u0007\u001fa3&bU\u0010gJn|[mlH95\u0006\t~\f>w6\f0\f&s]\u00120Ce\u000e\b\u0011s\u00039qK\u00112Y_";
        objectArray[52] = "V\u000eq\u0014!gDJvV\u0011mW\u0018sCF<\tD+/qxPN'Kc<W\f";
        objectArray[53] = "$v}c\u001a\u0018'/\u007f8paP\bDa@\u001f&,zb\u0019\u001d}";
        Object[] objectArray2 = objectArray;
        objectArray[54] = "\u0004\u001e($@\u0007\u0002\u001a6+9\u0006\r!;*\u0005^YN! T\\";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Rusherhack$144.e(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                Rusherhack$144.c[n] = clazz = Class.forName(f[n]);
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
        Field field = Rusherhack$144.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Rusherhack$144.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = Rusherhack$144.e(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = Rusherhack$144.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Rusherhack$144.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Rusherhack$144.c(clazz3, string2, clazz2)) != null) {
                    Rusherhack$144.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Rusherhack$144.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Rusherhack$144.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Rusherhack$144.f(1509516180126084L, 0L);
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
        Method method = Rusherhack$144.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Rusherhack$144.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = Rusherhack$144.e(l, l2);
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
                String string2 = f[n];
                int n3 = string2.indexOf(8);
                clazz3 = Rusherhack$144.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Rusherhack$144.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Rusherhack$144.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        Rusherhack$144.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Rusherhack$144.f(1509516180126084L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Rusherhack$144.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Rusherhack$144.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Rusherhack$144.f(1509516180126084L, 0L);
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
            if (c == '\u00eb' || c == 'q' || c == '\u00d9' || c == 'L') {
                field = Rusherhack$144.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00eb' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Rusherhack$144.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c6' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'g' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Rusherhack$144.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Rusherhack$144" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Rusherhack$144.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T b(Object... args) {
        return null;
    }
}

