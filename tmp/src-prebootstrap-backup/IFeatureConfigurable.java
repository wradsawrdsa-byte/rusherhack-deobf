/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.core.feature;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.Key;
import java.util.Iterator;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.exceptions.DispatchException;
import org.rusherhack.core.feature.IFeature;
import org.rusherhack.core.setting.NullSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Pair;
import org.rusherhack.local.LocalAccess;

public interface IFeatureConfigurable
extends IFeature {
    public static final long bb = RusherhackImpl47.a(-401454252058188402L, -2149578224359498132L, MethodHandles.lookup().lookupClass()).a(104435032912248L);
    public static final String eb = null;
    public static final Object[] rb = null;
    public static final String[] sb = null;

    default public void registerSettings(Setting<?> ... settingArray) {
        int n = 0;
        long l = bb ^ 0x5CE8858915E1L;
        IFeatureConfigurable iFeatureConfigurable = this;
        int n2 = settingArray.length;
        int n3 = n = 2 & 5;
        while (n3 < n2) {
            Setting<?> setting = settingArray[n];
            iFeatureConfigurable.getSettings().add(setting);
            setting.setAttachedFeature(iFeatureConfigurable);
            n3 = ++n;
        }
    }

    public List<Setting<?>> getSettings();

    default public Setting<?> getSetting(String string) {
        long l = bb ^ 0x4C68D4239143L;
        IFeatureConfigurable iFeatureConfigurable = iFeature;
        String[] stringArray = string.replace("P", Pair.$("\u0007")).split(DispatchException.$(eb));
        String string2 = stringArray[5 >> 3];
        Iterator<Setting<?>> iterator = iFeatureConfigurable.getSettings().iterator();
        int[] nArray = NullSetting.field86();
        block8: while (true) {
            boolean bl = iterator.hasNext();
            block9: while (bl) {
                IFeature iFeature = iterator.next();
                String[] stringArray2 = iFeature.getAliases();
                int n = stringArray2.length;
                int n2 = 3 >> 2;
                block10: while (true) {
                    int n3 = 0;
                    int n4 = n3 = n2;
                    while (true) {
                        block14: {
                            block15: {
                                try {
                                    if (n4 >= n) continue block8;
                                    n2 = stringArray2[n3].equalsIgnoreCase(string2) ? 1 : 0;
                                    if (nArray == null) continue block10;
                                }
                                catch (class_151 class_1512) {
                                    throw IFeatureConfigurable.f(class_1512);
                                }
                                if (nArray == null) continue block9;
                                try {
                                    try {
                                        try {
                                            if (nArray == null) continue;
                                            if (n2 != 0) {
                                            }
                                            break block14;
                                        }
                                        catch (class_151 class_1513) {
                                            throw IFeatureConfigurable.f(class_1513);
                                        }
                                        if (stringArray.length > (3 & 5)) {
                                        }
                                        break block15;
                                    }
                                    catch (class_151 class_1514) {
                                        throw IFeatureConfigurable.f(class_1514);
                                    }
                                    return ((Setting)iFeature).getSubSetting(string.substring(string2.length() + (3 & 5)));
                                }
                                catch (class_151 class_1515) {
                                    throw IFeatureConfigurable.f(class_1515);
                                }
                            }
                            return iFeature = null;
                        }
                        n4 = ++n3;
                    }
                }
            }
        }
        return null;
    }

    @Override
    default public boolean reset() {
        boolean bl = false;
        block6: {
            long l = bb ^ 0x54A40C1E860DL;
            int[] nArray = NullSetting.field86();
            IFeatureConfigurable iFeatureConfigurable = this;
            Object object = this = iFeatureConfigurable.getSettings().iterator();
            try {
                while (true) {
                    try {
                        if (!object.hasNext()) break;
                        bl = ((Setting)this.next()).reset();
                        if (nArray == null) break block6;
                    }
                    catch (class_151 class_1512) {
                        throw IFeatureConfigurable.f(class_1512);
                    }
                    object = this;
                }
            }
            catch (class_151 class_1513) {
                throw IFeatureConfigurable.f(class_1513);
            }
            bl = true;
        }
        return bl = null;
    }

    /*
     * Enabled aggressive block sorting
     */
    // [decompilation] static initialiser removed: illegal in interfaces

    private static class_151 f(class_151 class_1512) {
        return class_1512 = null;
    }

    private static String c(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c = '\u0000';
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
            }
            if (n3 < 224) {
                c = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c = (char)(c | (char)(n3 & 0x3F));
                cArray[n++] = c;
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

    private static int u(long l, long l2) {
        int n = 0;
        int n2 = 0;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (sb[n3] != null) {
            return n3 = null;
        }
        Object object = rb[n3];
        if (!(object instanceof String)) {
            return n3 = null;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 59;
            case 1 -> 3;
            case 2 -> 5;
            case 3 -> 51;
            case 4 -> 40;
            case 5 -> 6;
            case 6 -> 12;
            case 7 -> 61;
            case 8 -> 49;
            case 9 -> 20;
            case 10 -> 0;
            case 11 -> 52;
            case 12 -> 34;
            case 13 -> 29;
            case 14 -> 19;
            case 15 -> 26;
            case 16 -> 44;
            case 17 -> 8;
            case 18 -> 36;
            case 19 -> 25;
            case 20 -> 28;
            case 21 -> 50;
            case 22 -> 56;
            case 23 -> 27;
            case 24 -> 9;
            case 25 -> 24;
            case 26 -> 14;
            case 27 -> 54;
            case 28 -> 57;
            case 29 -> 4;
            case 30 -> 62;
            case 31 -> 37;
            case 32 -> 42;
            case 33 -> 30;
            case 34 -> 11;
            case 35 -> 55;
            case 36 -> 43;
            case 37 -> 60;
            case 38 -> 38;
            case 39 -> 48;
            case 40 -> 46;
            case 41 -> 31;
            case 42 -> 7;
            case 43 -> 53;
            case 44 -> 32;
            case 45 -> 17;
            case 46 -> 13;
            case 47 -> 10;
            case 48 -> 1;
            case 49 -> 2;
            case 50 -> 33;
            case 51 -> 21;
            case 52 -> 41;
            case 53 -> 16;
            case 54 -> 18;
            case 55 -> 58;
            case 56 -> 39;
            case 57 -> 45;
            case 58 -> 47;
            case 59 -> 15;
            case 60 -> 35;
            case 61 -> 63;
            case 62 -> 23;
            default -> 22;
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
        IFeatureConfigurable.sb[n3] = new String(cArray);
        return n3 = null;
    }

    private static void f() {
        Object[] objectArray = rb;
        rb[0] = "/ez\u0011\u001a\u001a3\u007fxM\u0000\u000e#|3\\\u0007\u001d%9nZ\u001c\u001b)yz\u0011;\n4ctQ\u000f";
        objectArray[1] = Boolean.TYPE;
        IFeatureConfigurable.sb[1] = "java/lang/Boolean";
        objectArray[2] = "?I\u000e\u00181L!A\u0014WVM0Z\u0019\rpK";
        objectArray[3] = "%>M*a\b.1\\e\u0000\u0006%:X?";
        objectArray[4] = "z?B\u0017\u0017^d7XXuBc*";
        objectArray[5] = "qYi\u0012f\u0002mCkN|\u0016}@ _{\u0005{\u0005hYu\u0003kYk\u0012]1{JzIf\u0012]D`Z}\u0010kYo^x\u0012";
        objectArray[6] = "\u001e\u0005Fg\u0007N\u0002\u001fD;\u001dZ\u0012\u001c\u000f*\u001aI\u0014YR,\u0001O\u0018\u0019Fg;N\u001d\u001br,\u0001O\u0018\u0019F";
        objectArray[7] = "'o";
        objectArray[8] = "\u001e$]\u007f\u000e\n\u001e$J#\u0002\u0005\u0004oJ=\u0002\u0010\u0003\u001e\u0018dR";
        objectArray[9] = "\u000b,\u001d0\u0004>\u00176\u001fl\u001e*\u00075T}\u00199\u0001p\u001c{\u0017?\u0011,\u001f0?\r\u0001?\u000ek\u0004.";
        objectArray[10] = Void.TYPE;
        IFeatureConfigurable.sb[10] = "java/lang/Void";
        objectArray[11] = "{?jWJCg%h\u000bPWw&#\u001aWDqcx\rQZgc]\u0018QD";
        objectArray[12] = "Cy&1\u0014\\Hv7~iD[q>7";
        objectArray[13] = "\nP\"gm\\\u007fp)h|\u0013\u0002h:ouZj";
        objectArray[14] = "J<Z#L4V&X\u007fV F%\u0013nQ3@`^bS,D Y#[9F+MyW.K=\u0013IW2U/InV\u0004]-X}J(J ";
        objectArray[15] = "~B\u000ev\u000b?bX\f*\u0011+r[G;\u00168t\u001e\u00006\r/cV\b;\u001c9?y'9\u0014/u";
        objectArray[16] = "R\u0004\b\fEw'$\u0003\u0003T8Z<\u0010\u0004]q2";
        objectArray[17] = "PXs?\u0002k[Wbpoo[KV;]r_Wf;";
        objectArray[18] = Integer.TYPE;
        IFeatureConfigurable.sb[18] = "java/lang/Integer";
        objectArray[19] = "UK:>(RY\u001crkPFeK<5l\r\u000fA&(ijU\u0004,f7\u0000_\u001e1cP";
        objectArray[20] = "he&u}Sb\u007f;p\u001aB ~(5\u001a\t'uu.p\u0003=hpIp@( &1z\\#eI";
        objectArray[21] = "\u001fW#M +\u0000F!rj!\u0001a9\u000ex'\u001dE)<|%\u0001U?\u001f\u0011r\u001eY=B.,\u0001Y(r/<\u001bK>Bt7\u0013AE";
        objectArray[22] = "q#0b&917$z@m'=M8:k$lwh\u007fuqQ?n*}p,3c0\u0004";
        objectArray[23] = "B\u001aB\u000e?!]\u000b@1a+\\>Y[U+\\\u0019EWaF\u0010\u001aK\ri,\u001a\u0000V\b\u000e$_\u0003\u001b\u0000i;N\u0001$";
        objectArray[24] = "^TJNNcAEHq\u0005iGFPq\rhVR\u0017\f\u0001eL+";
        objectArray[25] = ",,?o3c&6\"jTde.97/Hs57)9Bu(=Sdvso79nlnjP!8ceh--5y\u001c";
        objectArray[26] = "5@C2jEbT\u000fkSXaN\u0001\niDcQ@09\u0001}\u0004}";
        objectArray[27] = ",\u001c\u0003,.\u0018mPOn\u0016\r\u001d]B8*FwWX%/!-\u0012RkqK'\bOn\u0016";
        objectArray[28] = "'dY\u0003\u000eE3kJ\u001cj\u001b#u|\u0002\u000b\u001d5dNf\u0000\r>3Z\u001e\n\u00115v5";
        objectArray[29] = "Ttc\u0012SL^n~\u00174\\\tshG_Kd`1E\u000fH\u0000rl\u0011\b&\u000f6g\u0015ZB\u001dk3\u00124\u0016\u001bd0I^\u001c\u0001y5.";
        objectArray[30] = "+!)|q#k5=d\u0017\u007fm>.ukykSmb)&((:ve\u007f\u0011";
        objectArray[31] = "i/^`3\u007fc5CeTq46^ 4\u001521J5$,6!P>T";
        objectArray[32] = "fd~0Zaez}$:u0iZ1Ff<sn': /ha:\u0007`;|y\\";
        objectArray[33] = "i?MW\u0000J>+\u0001\u000e9Q9:5\u0002IMP3\u001f\u0005@\n-?\u0012\u001f9";
        objectArray[34] = "W\nc6rA\u001bPy4\u0003\u011fkTlvi\t\u0019Y$6z1";
        objectArray[35] = "\u0001\u00010\u0017,v\u0002\u001f3\u0003Lc:NpA&d[\b\"\u0017}\r\u0004Ou\u0011%lB\u001d#JL";
        Object[] objectArray2 = objectArray;
        objectArray[36] = "msE\u0019+\u0007giX\u001cL\u0016 fQY6\f;c*N-\u00164|\u0013J=\f?\f\u001aZ#Q:f\u0010@>T]";
    }

    private static Class v(long l, long l2) {
        Object object = null;
        Class<?> clazz = null;
        block2: {
            clazz = null;
            int n = IFeatureConfigurable.u(l, l2);
            object = rb[n];
            try {
                if (!(object instanceof String)) break block2;
                IFeatureConfigurable.rb[n] = clazz = Class.forName(sb[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz = null;
    }

    private static Field k(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field = null;
        }
        return null;
    }

    private static Field l(Class clazz, String string, Class clazz2) {
        Field field = IFeatureConfigurable.k(clazz, string, clazz2);
        if (field != null) {
            return field = null;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = IFeatureConfigurable.l(classArray[i], string, clazz2);
                if (field == null) continue;
                return field = null;
            }
        }
        return null;
    }

    private static Field w(long l, long l2) {
        int n = IFeatureConfigurable.u(l, l2);
        Object object = rb[n];
        if (object instanceof String) {
            String string = sb[n];
            int n2 = string.indexOf(8);
            Class clazz = IFeatureConfigurable.v(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = IFeatureConfigurable.v(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field = null;
                if ((field = IFeatureConfigurable.k(clazz3, string2, clazz2)) != null) {
                    IFeatureConfigurable.rb[n] = field;
                    return field = null;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = IFeatureConfigurable.l(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        IFeatureConfigurable.rb[n] = field;
                        return field = null;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = IFeatureConfigurable.v(280578842194682L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method k(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        block0: for (Method method : clazz.getDeclaredMethods()) {
            Class<?>[] classArray2 = null;
            if (!method.getName().equals(string) || method.getReturnType() != clazz2 || (classArray2 = method.getParameterTypes()).length != n) continue;
            for (int i = 0; i < n; ++i) {
                if (classArray2[i] != classArray[i]) continue block0;
            }
            return method = null;
        }
        return null;
    }

    private static Method l(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = IFeatureConfigurable.k(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method = null;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = IFeatureConfigurable.l(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method = null;
            }
        }
        return null;
    }

    private static Method x(long l, long l2) {
        int n = IFeatureConfigurable.u(l, l2);
        Object object = rb[n];
        if (object instanceof String) {
            Class<?>[] classArray = null;
            Class clazz = null;
            Class clazz2 = null;
            Class[] classArray2 = null;
            int n2 = 0;
            String string = null;
            Class clazz3 = null;
            block10: {
                String string2 = sb[n];
                int n3 = string2.indexOf(8);
                clazz3 = IFeatureConfigurable.v(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = IFeatureConfigurable.v(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = IFeatureConfigurable.k(clazz, string, clazz2, n2, classArray2)) != null) {
                        IFeatureConfigurable.rb[n] = classArray;
                        return classArray = null;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = IFeatureConfigurable.v(280578842194682L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = IFeatureConfigurable.l(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        IFeatureConfigurable.rb[n] = method;
                        return method = null;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = IFeatureConfigurable.v(280578842194682L, 0L);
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

    private static MethodHandle f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'S' || c == '\u00d3' || c == 'x' || c == 'K') {
                field = IFeatureConfigurable.w(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'S' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00d3' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'x' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = IFeatureConfigurable.x(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f0' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00fb' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object f(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = IFeatureConfigurable.f(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite k(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/core/feature/IFeatureConfigurable" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite = null;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(IFeatureConfigurable.class, "f", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T f(Object... args) { return null; }
    static <T> T k(Object... args) { return null; }
}

