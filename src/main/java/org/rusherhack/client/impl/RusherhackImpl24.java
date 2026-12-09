/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.impl.RusherhackImpl11;
import org.rusherhack.client.impl.Rusherhack$88;
import org.rusherhack.client.impl.GlobalsImpl8;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.local.LocalAccess;

/*
 * Signature claims super is org.rusherhack.client.impl.\u04bf<org.rusherhack.client.impl.Rusherhack$88>, not org.rusherhack.client.impl.RusherhackImpl11 - discarding signature.
 */
public final class RusherhackImpl24
extends RusherhackImpl11 {
    private final List<Rusherhack$88> field176;
    private static int[] string149;
    private static final long b;
    private static final Object[] f;
    private static final String[] n;

    public RusherhackImpl24(int n) {
        super(n);
        Iterator<GlobalsImpl8> iterator;
        long l = b ^ 0x1CE54B3356C0L;
        int n2 = n;
        RusherhackImpl24 c_75C3F6 = this;
        RusherhackImpl24 c_75C3F62 = c_75C3F6;
        c_75C3F62.field176 = new ArrayList<Rusherhack$88>();
        Iterator<GlobalsImpl8> iterator2 = iterator = RusherhackImpl49.field381.invoke130().field127().iterator();
        while (true) {
            if (!iterator2.hasNext()) break;
            GlobalsImpl8 c_93551E = iterator.next();
            iterator2 = iterator;
            c_75C3F6.field176.add(new Rusherhack$88(c_75C3F6, c_93551E));
        }
    }

    public List<Rusherhack$88> field418() {
        long l = b ^ 0x70FEB760242CL;
        return this.field176;
    }

    @Override
    public Color field61() {
        long l = b ^ 0x70E6B376FEFDL;
        return RusherhackImpl49.field381.invoke130().getClickGuiTheme().getPrimaryColor();
    }

    @Override
    public double getScale() {
        long l = b ^ 0x1AD1AD1B7612L;
        return RusherHackAPI.getThemeManager().getClickGuiHandler().getScale();
    }

    public static void string35(int[] nArray) {
        string149 = nArray;
    }

    public static int[] l() {
        return string149;
    }

    static {
        b = RusherhackImpl47.a(3594989022036816467L, -3616192734416058881L, MethodHandles.lookup().lookupClass()).a(180674443028004L);
        long l = b ^ 0x4EB411B78A10L;
        f = new Object[32];
        n = new String[32];
        RusherhackImpl24.c();
        if (RusherhackImpl24.l() == null) {
            RusherhackImpl24.c("x", (Object)new int[3], (long)4469833408174739390L, (long)l);
        }
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (RusherhackImpl24.n[n3] != null) {
            return n3;
        }
        Object object = f[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 45;
            case 1 -> 1;
            case 2 -> 42;
            case 3 -> 4;
            case 4 -> 48;
            case 5 -> 58;
            case 6 -> 55;
            case 7 -> 63;
            case 8 -> 31;
            case 9 -> 16;
            case 10 -> 40;
            case 11 -> 21;
            case 12 -> 43;
            case 13 -> 39;
            case 14 -> 46;
            case 15 -> 52;
            case 16 -> 18;
            case 17 -> 9;
            case 18 -> 51;
            case 19 -> 32;
            case 20 -> 33;
            case 21 -> 30;
            case 22 -> 24;
            case 23 -> 14;
            case 24 -> 41;
            case 25 -> 49;
            case 26 -> 50;
            case 27 -> 36;
            case 28 -> 27;
            case 29 -> 34;
            case 30 -> 22;
            case 31 -> 2;
            case 32 -> 61;
            case 33 -> 20;
            case 34 -> 53;
            case 35 -> 29;
            case 36 -> 7;
            case 37 -> 62;
            case 38 -> 25;
            case 39 -> 11;
            case 40 -> 54;
            case 41 -> 19;
            case 42 -> 60;
            case 43 -> 57;
            case 44 -> 0;
            case 45 -> 56;
            case 46 -> 35;
            case 47 -> 5;
            case 48 -> 37;
            case 49 -> 3;
            case 50 -> 59;
            case 51 -> 44;
            case 52 -> 26;
            case 53 -> 6;
            case 54 -> 47;
            case 55 -> 8;
            case 56 -> 38;
            case 57 -> 17;
            case 58 -> 28;
            case 59 -> 12;
            case 60 -> 13;
            case 61 -> 10;
            case 62 -> 15;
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
        RusherhackImpl24.n[n3] = new String(cArray);
        return n3;
    }

    private static void c() {
        Object[] objectArray = f;
        f[0] = "+P@s]n7JB/Gz'I\t>Cr!LSsFv4N\t\u0435";
        objectArray[1] = "%#acX\u0013;+{,:\u000f<6";
        objectArray[2] = "!Mn\fKc=WlPQw-T'AU\u007f+Q}\f\u0466";
        objectArray[3] = "\u00008HXoF\u001c\"J\u0004uR\f!\u0001\u0015qZ\n$[Xt^\u001f&\u0001\u04d6";
        objectArray[4] = "1ypP\u001e%:va\u001f\u007f+1}eE";
        objectArray[5] = Boolean.TYPE;
        RusherhackImpl24.n[5] = "java/lang/Boolean";
        objectArray[6] = "Hi\u0016\u001a\u000f7Va\fUh6Gz\u0001\u000fN0";
        objectArray[7] = "u<\u0019i%-i&\u001b5?9y%P$;1\u007f \ni6(s`\u000b.y\u001dv+\u0013\"9,R/\u0010#;=h\f\u001f42";
        objectArray[8] = Float.TYPE;
        RusherhackImpl24.n[8] = "java/lang/Float";
        objectArray[9] = "rJf\u000e/lnPdR5x~S/C1pxVu\u000e<it\u0016tIsmu]lEsPIPdM8T|V`G8k";
        objectArray[10] = ". 0E \u001b2:2\u0019:\u000f\"9y\b>\u0007$<#E3\u001e(|\"\u0002|\u001e <2\u0007|> <2\u0007\u001a\u000f/6;\u000e , !2";
        objectArray[11] = "59\u0018T{j)#\u001a\ba~9 Q\u0019ev?%\u000bTho3e-\u000fzw?97\u001bjt\u001b\u001b6";
        objectArray[12] = "S[";
        objectArray[13] = Void.TYPE;
        RusherhackImpl24.n[13] = "java/lang/Void";
        objectArray[14] = "N@";
        objectArray[15] = "/\u001e(a)#3\u0004*=37#\u0007a,7?%\u0002;a:&)B:&u\"(\t\"*u\u001f\u0014\u0004*\">";
        objectArray[16] = "'D^&p\u007f:Q\u0006\u00041r\"W";
        objectArray[17] = "\u0006\u00005Lr+\u0000B\"r\u01a5GV\u0011-\u0011{9\u000fD*\r";
        objectArray[18] = "\u000e\\c}B\u0018R]{q{M^\u001cEd\u0012F^` ?CX\r\u0007ua\u001d\u00183";
        objectArray[19] = "[X\u000eG~%\u0003H^VG\u057cb\u001cV\\'?\u0002T\u000e\u0001-C";
        objectArray[20] = "Gz~\u0018<c\u001e/y\u0004Rt\u0012z\u0014@9'\u001dks\u0019.r\u0001\u0016/\u0018\"eEvfB=\"~";
        objectArray[21] = "\u0018(xP\tk\u0014>d\u0001x\u007f\u001c$\\\u0015\u0019u\u0018\"u$\u001ft\u0016\"\u0004\u0005Dt\u001bg9UAu\u0003X";
        objectArray[22] = "J+f7\u001a\u001a\u0002s;=f\u0015\u001d3M3\u0007\u0011\u0013\u0000{6:\u001a\u001d*kW\u000f\n\fpw,\u0003\u001c\u0010!\u0006";
        objectArray[23] = "k\u001b`\u001dd\u001f9J.Z_\u001a:Tbdd\u0017mGc\u0003=\u00008[\u001e";
        objectArray[24] = "\u001eJN\u0018j\u0007]\u000bQ]R\u0006MLzF3\u0002C\u007fLC\u0012\u0000F\\UO(i\u001f\u000b\u0000E?\u0011ZK\tHR";
        objectArray[25] = "\u0006@\u0016ePh\u0000\u0002\u0001[\u019e\u0004\u0006\u0007\u0000<X{SD\u001cb75U^]'\nvT[U[";
        objectArray[26] = "#C:tCWz\u0016=h-HfB*~QN`/l(SP!L>y\u001d\u0017\u001a";
        objectArray[27] = "\u000f0#7z\u0012]963\u000bM]=\u0001nfG]\u00044hbM];]0q]\ny3s0BOA";
        objectArray[28] = "^9{i\u0001c\fh5.:`\u000b}C}J|b=f`B;\u0002t<\u007f\u0005\u0000";
        objectArray[29] = "H\\U_lW\u0010L\u0005NU\u03f9q\u001b\u0017\u0018.\b\u0017C\u0007H?";
        objectArray[30] = "\u0010KqN`\u001d\u0016\tfpcq\u0010\fg\u0017h\u000eEO{I\u0007";
        Object[] objectArray2 = objectArray;
        objectArray[31] = "AP@p#%\t\b\u001dz_\u012b{\rLz<+\u0005T\u0019} E";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RusherhackImpl24.m(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                RusherhackImpl24.f[n] = clazz = Class.forName(RusherhackImpl24.n[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field g(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field h(Class clazz, String string, Class clazz2) {
        Field field = RusherhackImpl24.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RusherhackImpl24.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = RusherhackImpl24.m(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = RusherhackImpl24.n[n];
            int n2 = string.indexOf(8);
            Class clazz = RusherhackImpl24.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RusherhackImpl24.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RusherhackImpl24.g(clazz3, string2, clazz2)) != null) {
                    RusherhackImpl24.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RusherhackImpl24.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RusherhackImpl24.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RusherhackImpl24.n(338735308090352L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method g(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method h(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = RusherhackImpl24.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RusherhackImpl24.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = RusherhackImpl24.m(l, l2);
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
                String string2 = RusherhackImpl24.n[n];
                int n3 = string2.indexOf(8);
                clazz3 = RusherhackImpl24.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RusherhackImpl24.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RusherhackImpl24.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        RusherhackImpl24.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RusherhackImpl24.n(338735308090352L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RusherhackImpl24.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RusherhackImpl24.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RusherhackImpl24.n(338735308090352L, 0L);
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

    private static MethodHandle d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == '$' || c == '\u00ff' || c == '\u00c2' || c == '\u00db') {
                field = RusherhackImpl24.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '$' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00ff' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00c2' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RusherhackImpl24.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'O' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'x' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = RusherhackImpl24.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite c(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RusherhackImpl24" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RusherhackImpl24.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T c(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T d(Object... args) { return null; }
}

