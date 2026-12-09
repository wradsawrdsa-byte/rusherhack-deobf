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
import java.security.Key;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2248;
import org.rusherhack.client.api.feature.command.arg.BlockReference;
import org.rusherhack.client.impl.BlockListSetting$4;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.local.LocalAccess;

public final class AbstractCommand$5
extends AbstractCommand {
    public final /* synthetic */ BlockListSetting$4 field207;
    private static final long a = RusherhackImpl47.a(4525218743684213585L, -3214596229538358043L, MethodHandles.lookup().lookupClass()).a(30534932011228L);
    private static final String b;
    private static final Object[] c;
    private static final String[] d;

    public AbstractCommand$5(BlockListSetting$4 c_2568C5, AbstractCommand abstractCommand, String string, String object) {
        AbstractCommand$5 c_96815E = object2;
        Object object2 = object;
        object = c_96815E;
        ((AbstractCommand$5)object).field207 = c_2568C5;
    }

    private /* synthetic */ Integer lambda$addBlock$0(class_2248 object) {
        long l = a ^ 0x57BDA36C7F70L;
        AbstractCommand$5 c_96815E = object2;
        Object object2 = object;
        object = c_96815E;
        return ((AbstractCommand$5)object).field207.invoke67.string66((class_2248)object2);
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"block", "color"})
    public String string149(BlockReference object, Optional<Color> optional) {
        int n;
        long l = a ^ 0x6E05B6F20DCL;
        AbstractCommand$5 c_96815E = this;
        BlockReference blockReference = object;
        object = AbstractCommand$5.a("\u00db", (Object)blockReference, (long)-6109016022073277679L, (long)l);
        CallSite callSite = AbstractCommand$5.a("\u00db", (Object)blockReference, (long)-6108768878652419705L, (long)l);
        int n2 = ((CallSite)callSite).length;
        int n3 = n = 3 ^ 3;
        while (n3 < n2) {
            CallSite callSite2 = callSite[n];
            CallSite callSite3 = AbstractCommand$5.a("\u00db", (Object)((Integer)((Object)AbstractCommand$5.a("\u00db", (Object)AbstractCommand$5.a("\u00db", optional, Color::getRGB, (long)-6109107920583926196L, (long)l), () -> c_96815E.lambda$addBlock$0((class_2248)((Object)callSite2)), (long)-6108360790525770165L, (long)l))), (long)-6108024272593316969L, (long)l);
            AbstractCommand$5.a("\u00db", (Object)AbstractCommand$5.a("\u00d8", (Object)c_96815E, (long)-6108454807997923036L, (long)l), (Object)callSite2, (int)callSite3, (long)-6108843359387910516L, (long)l);
            n3 = ++n;
        }
        Object[] objectArray = new Object[2];
        objectArray[2 & 5] = object;
        objectArray[5 >> 2] = AbstractCommand$5.a("\u00d8", (Object)c_96815E, (long)-6108454807997923036L, (long)l).getDisplayString();
        return AbstractCommand$5.a("\u00c2", (Object)AbstractCommand$5.a("\u00c2", b, (long)-6108195533953429659L, (long)l), (Object)objectArray, (long)-6108941325739043728L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = new Object[30];
        d = new String[30];
        AbstractCommand$5.a();
        long l = a ^ 0x28232E1DC739L;
        Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                byte[] byArray3 = cipher.doFinal("\u00f2\u00bb\u00a0\u00b6\u00ae\u00ec\u00d7WX$\u00dbe\u00cc\f(i\u00ce\u00b79*Zf\rh\u00dd8\u00ab\u00b4u\u00ef\u00d2\u00af".getBytes("ISO-8859-1"));
                b = AbstractCommand$5.b(byArray3).intern();
                break;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }

    private static String b(byte[] byArray) {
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

    private static int a(long l, long l2) {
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
            case 0 -> 9;
            case 1 -> 1;
            case 2 -> 50;
            case 3 -> 30;
            case 4 -> 44;
            case 5 -> 40;
            case 6 -> 52;
            case 7 -> 22;
            case 8 -> 63;
            case 9 -> 28;
            case 10 -> 3;
            case 11 -> 59;
            case 12 -> 2;
            case 13 -> 58;
            case 14 -> 53;
            case 15 -> 6;
            case 16 -> 31;
            case 17 -> 17;
            case 18 -> 55;
            case 19 -> 14;
            case 20 -> 48;
            case 21 -> 61;
            case 22 -> 10;
            case 23 -> 27;
            case 24 -> 23;
            case 25 -> 46;
            case 26 -> 20;
            case 27 -> 16;
            case 28 -> 25;
            case 29 -> 43;
            case 30 -> 37;
            case 31 -> 12;
            case 32 -> 49;
            case 33 -> 19;
            case 34 -> 60;
            case 35 -> 13;
            case 36 -> 35;
            case 37 -> 24;
            case 38 -> 36;
            case 39 -> 4;
            case 40 -> 38;
            case 41 -> 42;
            case 42 -> 47;
            case 43 -> 18;
            case 44 -> 11;
            case 45 -> 34;
            case 46 -> 32;
            case 47 -> 45;
            case 48 -> 29;
            case 49 -> 7;
            case 50 -> 54;
            case 51 -> 21;
            case 52 -> 51;
            case 53 -> 0;
            case 54 -> 8;
            case 55 -> 5;
            case 56 -> 15;
            case 57 -> 41;
            case 58 -> 26;
            case 59 -> 62;
            case 60 -> 57;
            case 61 -> 39;
            case 62 -> 33;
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
        AbstractCommand$5.d[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = c;
        c[0] = "m!h|\u0001rq;j \u001bfa8!1\u001fng={|\u001ajr?!\u056c";
        objectArray[1] = "2\u0017\u0010>Z\u0019.\r\u0012b@\r>\u000eYsD\u00058\u000b\u0003>A\u0001-\tY\u016f";
        objectArray[2] = ",&9WC=2.#\u0018\"82. X\f$";
        objectArray[3] = "gq\nU\u0018$yy\u0010\u001aP$cs\b]Y?#C\tDF=du\u000e";
        objectArray[4] = "eXP\u0019AqnWAV \u007fe\\E\f";
        objectArray[5] = "|ZwmGG`@u1]SpC> Y[vFdmTBz\u0006e7\\^`\u0006\u007f!_Wp\\cme^rQu1xW`[q$P";
        objectArray[6] = "Bp09\u000faI\u007f!vryZx(?";
        objectArray[7] = "Z\u00058\u0012P`Q\n)]7bD\u0001)\u0016\f";
        objectArray[8] = Integer.TYPE;
        AbstractCommand$5.d[8] = "java/lang/Integer";
        objectArray[9] = "\u0004\u0003\u001ax\u001e\u000e\u001a\u000b\u00007V\u000e\u0000\u0001\u0018p_\u0015@$\u0019wS\u000f\u0007\r\u0002";
        objectArray[10] = ">`.v.e\"z,*4q2yg;0y4|=v=`8</==d$`,v?\u007f<\u007f(68>0`.v\u001e|>q\"\n9v4`,6?u";
        objectArray[11] = "2\"s2R*G\u0002x=Ce&\fs6G?R";
        objectArray[12] = "\u0013;Y)YC\u000f![uCW\u001f\"\u0010dDD\u0019gMb_B\u0015'Y)g_\u000f=mb_B\u0015'Y";
        objectArray[13] = "SBe\u000bA.SBrWM!I\trIM4Nx#\u0017\u0018\u007f";
        objectArray[14] = Void.TYPE;
        AbstractCommand$5.d[14] = "java/lang/Void";
        objectArray[15] = "\u000ba3:9K=D3:.\u00171K)q.\t1^.\u0000\u007fWd\u0015f";
        objectArray[16] = "Qb2n\u001dgMx02\u0007s]{{#\u0003{[~!n\u0006\u007fN|{\u0330";
        objectArray[17] = "o4=<Hpn.9^\u01d3\u000bh$cnNw(,:9";
        objectArray[18] = "Na<DW>I%cO0<\rV?Y]\u0014\u001ag[\u0018V\"\u0016''\u001cZ*O\u001ba^Rd\u0005j&\u001c\t\"w";
        objectArray[19] = "10faC5!=!:s\u0283[fph\u001an<.v9\u000e\tf5\u007f?\u0010qg:t's";
        objectArray[20] = "\r\u001aW\u001b\u000f,[\u0018H\u0003\u007f?YDX\r8/0\u001dG\u0004\u0019\"H\u001cH\u000f\u0001A\r\u001aW\u001b\u000f,[\u0018H\u0003\u007f";
        objectArray[21] = "h_\bw\u001d(.N\u0013o%dS\u001fOgU:>D\u001awNHo\u001c\u0000gW%4I\u0010|%";
        objectArray[22] = "L \u001e]v\u000f\f(G\n\r\u02e7u&\u001c\u00105CI6\u0011Wn";
        objectArray[23] = "{=,\u0004(m-?3\u001cXa {\u0000\u0016<}+\u0007c\u001d<f%\u007fb\u00127~F";
        objectArray[24] = "+Azy;1,\u0005%r\\1{C\u001d!>5`\u0007toa/w;$e;2u^#!d9\u0012";
        objectArray[25] = "/\u001803S{!\u001bsm1|}\r -Phl\u0017,11,/\u0006;%\\wz\u0016 W";
        objectArray[26] = "C^\r\u001f.A\u0018\u000b\u001d\u0004\\B\u0018\u001b\u0018\u0006 ,C^\r\u001f.A\u0018\u000b\u001d\u0004\\\u0013\u000f]\u0011\u0004-\u001c\u0013Z\u001bo`\u0013\u000f\u0011\u000f\u0002;F\u001f\n}";
        objectArray[27] = "F}&(\u0013p\u001fjuq+!\u001b}WtP6\u0012hjNW4\u0017gt\u0015\u0017q\u0006qixL$\u0016j\u001b";
        objectArray[28] = "_.\u0001\u0007~`\u001f&XP\u0005\u0553fs\u000f\u0006l{\u0001;\tWx\u001c[ \u0000QfdZ/\u000bI\u0005u^,^]n-[2\u000f7";
        Object[] objectArray2 = objectArray;
        objectArray[29] = "R\u0005F\u007f<y\\\u0006\u0005!^x\t\fVx%\u0012\u0004\u0017Z#%y\u0001\f@~^";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = AbstractCommand$5.a(l, l2);
            object = c[n];
            try {
                if (!(object instanceof String)) break block2;
                AbstractCommand$5.c[n] = clazz = Class.forName(d[n]);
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
        Field field = AbstractCommand$5.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = AbstractCommand$5.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = AbstractCommand$5.a(l, l2);
        Object object = c[n];
        if (object instanceof String) {
            String string = d[n];
            int n2 = string.indexOf(8);
            Class clazz = AbstractCommand$5.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = AbstractCommand$5.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = AbstractCommand$5.a(clazz3, string2, clazz2)) != null) {
                    AbstractCommand$5.c[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = AbstractCommand$5.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        AbstractCommand$5.c[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = AbstractCommand$5.b(286438432077854L, 0L);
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
        Method method = AbstractCommand$5.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = AbstractCommand$5.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = AbstractCommand$5.a(l, l2);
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
                clazz3 = AbstractCommand$5.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = AbstractCommand$5.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = AbstractCommand$5.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        AbstractCommand$5.c[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = AbstractCommand$5.b(286438432077854L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = AbstractCommand$5.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        AbstractCommand$5.c[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = AbstractCommand$5.b(286438432077854L, 0L);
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
            if (c == '\u00d8' || c == 'q' || c == '\u00aa' || c == '\u00fa') {
                field = AbstractCommand$5.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00d8' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'q' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00aa' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = AbstractCommand$5.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00db' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c2' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = AbstractCommand$5.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/AbstractCommand$5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(AbstractCommand$5.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
}

