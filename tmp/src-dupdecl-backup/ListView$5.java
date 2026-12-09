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
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.RusherHackAPI;
import org.rusherhack.client.api.feature.window.Window;
import org.rusherhack.client.api.ui.window.context.ContextAction;
import org.rusherhack.client.api.ui.window.view.ListView;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.ResizeableWindowImpl3;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.PopupWindow$6;
import org.rusherhack.client.impl.ResizeableWindowImpl7;
import org.rusherhack.client.impl.ListItemContent$8;
import org.rusherhack.local.LocalAccess;

public final class ListView$5
extends ListView<ListItemContent$8> {
    public final /* synthetic */ ResizeableWindowImpl7 invoke137;
    private static final long c;
    private static final String[] d;
    private static final String[] f;
    private static final Map h;
    private static final Object[] k;
    private static final String[] l;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     * WARNING - void declaration
     */
    public ListView$5(ResizeableWindowImpl7 iScrollable, String string, Window window, List list) {
        super((String)var2_4, (Window)var3_5, var4_6);
        String string2;
        Object[] objectArray;
        String string3;
        ContextAction contextAction;
        ContextAction contextAction2;
        ListView$5 c_BB05DF;
        boolean bl;
        ListView$5 c_BB05DF2;
        long l;
        block3: {
            block2: {
                ListView$5 iScrollable3;
                l = c ^ 0x2A526F4F4801L;
                Object bl2 = c_BB05DF2;

                c_BB05DF2 = iScrollable3;
                long unused0 = 0x6C409C2854A8155L ^ l;
                ListView$5 c_BB05DF3 = c_BB05DF2;
                c_BB05DF2.invoke137 = bl2;
                c_BB05DF3.addColumn("Qtaujfib");
                bl = var4_6 == bl2.string104 ? 5 >> 2 : false;
                try {
                    ContextAction contextAction3;
                    c_BB05DF = c_BB05DF2;
                    contextAction2 = contextAction3;
                    contextAction = contextAction3;
                    long unused1 = 0x361E89ABC7D02AB2L ^ l;
                    string3 = "New %s";
                    Object[] objectArray2 = new Object[3 >> 1];
                    Object[] objectArray3 = objectArray2;
                    objectArray = objectArray2;
                    int n = 3 ^ 3;
                    if (!bl) break block2;
                    long unused2 = 0x578C96B176D3AFC4L ^ l;
                    string2 = "Bumbjc";
                    break block3;
                }
                catch (class_151 class_1512) {
                    throw ListView$5.a(class_1512);
                }
            }
            long unused3 = 0x3FB186786D91C008L ^ l;
            string2 = PlayerInput.$("Enemy");
        }
        objectArray3[n] = string2;
        contextAction2((String)((Object)ListView$5.e("N", string3, (Object)objectArray, (long)517883790362863512L, (long)l)), () -> {
            long l = c ^ 0x1F077F4697F9L;
            boolean bl2 = bl2;
            ListView$5 c_BB05DF = this;
            RusherHackAPI.getWindowManager().popupWindow(new PopupWindow$6(c_BB05DF.invoke137, bl2));
        });
        c_BB05DF.setContextMenu(List.of(contextAction));
        c_BB05DF2.setDeleteCallback(c_EEE3A1 -> {
            block5: {
                ListItemContent$8 c_EEE3A12;
                block6: {
                    long l = c ^ 0x37DE87657D8AL;
                    boolean bl2 = ResizeableWindowImpl3.invoke15();
                    c_EEE3A12 = c_EEE3A1;
                    boolean bl3 = bl2;
                    try {
                        try {
                            if (bl2) break block5;
                            if (bl3) {
                            }
                            break block6;
                        }
                        catch (class_151 class_1512) {
                            throw ListView$5.a(class_1512);
                        }
                        RusherhackImpl49.field381.invoke111().removeFriend(c_EEE3A12.field313.username());
                        return;
                    }
                    catch (class_151 class_1513) {
                        throw ListView$5.a(class_1513);
                    }
                }
                RusherhackImpl49.field381.invoke111().removeEnemy(c_EEE3A12.field313.username());
            }
        });
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

    private static String a(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x3CED;
        if (f[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])h.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    h.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/ListView$5", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = d[n2].getBytes("ISO-8859-1");
            ListView$5.f[n2] = ListView$5.b(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = ListView$5.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/ListView$5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int m(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (ListView$5.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 10;
            case 1 -> 63;
            case 2 -> 3;
            case 3 -> 56;
            case 4 -> 44;
            case 5 -> 58;
            case 6 -> 45;
            case 7 -> 41;
            case 8 -> 24;
            case 9 -> 27;
            case 10 -> 12;
            case 11 -> 50;
            case 12 -> 15;
            case 13 -> 53;
            case 14 -> 30;
            case 15 -> 5;
            case 16 -> 19;
            case 17 -> 16;
            case 18 -> 32;
            case 19 -> 31;
            case 20 -> 4;
            case 21 -> 60;
            case 22 -> 51;
            case 23 -> 1;
            case 24 -> 38;
            case 25 -> 55;
            case 26 -> 6;
            case 27 -> 62;
            case 28 -> 52;
            case 29 -> 23;
            case 30 -> 39;
            case 31 -> 20;
            case 32 -> 37;
            case 33 -> 7;
            case 34 -> 0;
            case 35 -> 26;
            case 36 -> 22;
            case 37 -> 17;
            case 38 -> 54;
            case 39 -> 21;
            case 40 -> 2;
            case 41 -> 25;
            case 42 -> 13;
            case 43 -> 33;
            case 44 -> 36;
            case 45 -> 9;
            case 46 -> 57;
            case 47 -> 48;
            case 48 -> 42;
            case 49 -> 8;
            case 50 -> 49;
            case 51 -> 11;
            case 52 -> 46;
            case 53 -> 47;
            case 54 -> 14;
            case 55 -> 35;
            case 56 -> 43;
            case 57 -> 18;
            case 58 -> 28;
            case 59 -> 40;
            case 60 -> 61;
            case 61 -> 34;
            case 62 -> 59;
            default -> 29;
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
        ListView$5.l[n3] = new String(cArray);
        return n3;
    }

    private static void d() {
        Object[] objectArray = k;
        k[0] = "\u0002\u001f!(}j\u001e\u0005#tg~\u000e\u0006hecv\b\u00032(no\u0004C3o!h\u0004\u0003\"ix1\u001b\u0004#q!S\u0004\u001e2Pfz\u001a";
        objectArray[1] = "RF\u001ce4KYI\r*ISJN\u0004c";
        objectArray[2] = "\bG\u000f&S2\u0014]\rzI&\u0004^FkM.\u0002[\u001c&@7\u000e\u001b\u001da\u000f0\u000e[\fgVi\u0011\\\r\u007f\u000f\u000b\u000eF\u001c^H\"\u0010\u0011+gM2\n[";
        objectArray[3] = "\u001a\u000e\b\u001cH)\u0006\u0014\n@R=\u0016\u0017AQV5\u0010\u0012\u001b\u001c[,\u001cR\u001aFS0\u0006R\u0000PP9\u0016\b\u001c\u001cj0\u0014\u0005\n@s2\u0005\t\u001b";
        objectArray[4] = "b.\fxG\u0000~4\u000e$]\u0014n7E5Y\u001ch2\u001fx\\\u0018}0E\u0438";
        objectArray[5] = "t\u0016NGuIt\u0016Y\u001byFn]Y\u0005ySi,\u000b\\)";
        objectArray[6] = "(S\u0010?r{6[\np\u0010g1F";
        objectArray[7] = "\\=K\f\u001d\u0014W2ZC|\u001a\\9^\u0019";
        objectArray[8] = "nV/A\u000b*rL-\u001d\u0011>bOf\f\u00156dJ<A\u00102qHf\u028c";
        objectArray[9] = "l\u0015\u0013r-f\u00195\u0018}<)x;\u0013v8s\f";
        objectArray[10] = "#Fj+Z6=Npd\u00126'Dh#\u001b-gds$\u00076$Bn";
        objectArray[11] = Void.TYPE;
        ListView$5.l[11] = "java/lang/Void";
        objectArray[12] = "\u001cB\u0002)u8\u0000X\u0000uo,\u0010[Kdk$\u0016^\u0011)f=\u001a\u001e\u0010n):\u001a^\u0001hpc\u0010_\u000bsb#\u0007\u001e2ni)\u001cG&hi9\u0016^\u0011";
        objectArray[13] = "\u001bQRKf\u000e\u0007KP\u0017|\u001a\u0017H\u001b\u0006x\u0012\u0011MAKu\u000b\u001d\rG\u0000z\u001f\u0011Q\u001b!f\u001a\u0003nZ\u0001q";
        objectArray[14] = "0\u001e4k\u001c.,\u000467\u0006:<\u0007}&\u00022:\u0002'k\u000f+6B <\u001d/:\u0001}\f921\b<2#:1\r4 \u001c";
        objectArray[15] = "\u0007a\u0011Nx\u001d\u001b{\u0013\u0012b\t\u000bxX\u0003f\u0001\r}\u0002Nk\u0018\u0001=\u0010\u0005k\u001c\u001da\u0013N}\u0001\u0006w\u0019\u0017$?\u0001}\u0012\u000f}";
        objectArray[16] = "\u001ao\u000eV7=\u0006u\f\n-)\u0016vG\u001b)!\u0010s\u001dV$8\u001c3;\r6 \u0010o!\u0019&#4M ";
        objectArray[17] = "\u0014\u0014v\u0017|Y\b\u000etKfM\u0018\r?ZbE\u001e\be\u0017o\\\u0012HdMg@\bH~[dI\u0018\u0012b\u0017^@\u001a\u001ftK\\I\u0017\u0007ePaB";
        objectArray[18] = "x\bb\u0013$\u0016d\u0012`O>\u0002t\u0011+^:\nr\u0014q\u0013?\u000eg\u0016+\u0181";
        objectArray[19] = "9+ul?T%1w0%@52<!!H37fl$L&5<\u04bf";
        objectArray[20] = "ZDWTx\u0000F^U\bb\u0014V]\u001e\u0019f\u001cPXDT\u0455";
        objectArray[21] = "\u001cNK9!}\u0000TIe;i\u0010W\u0002t?a\u0016RX9:e\u0003P\u0002\u03c4";
        objectArray[22] = Boolean.TYPE;
        ListView$5.l[22] = "java/lang/Boolean";
        objectArray[23] = "6\u0013kN[0,O&\u001bg3&Ba\u0010\u000e+0/a\u001a\u001a5m\u001fv\u000b\u0019N";
        objectArray[24] = "\u0003h\u000f5NW\\w\u0005S\u001d\u0001\fD\r7\t\b\u0006\u000f\u0010?\t\u0016P?\u0007.\nmYp\u00131\r\u0016]q\b=t";
        objectArray[25] = "\u0005cyO\u0007j\u0004y>Bk8?|(S\u0010$\u000fk9PknS{?\u001e[yBxD";
        objectArray[26] = "k\u001d\u000bU\r=2\u0018\u001fTa(PM\nD\u0013'n\u0007\u0010H\u001cAk\n\u0007G\u0007\u007f!\u0010\u000bHa";
        objectArray[27] = "Wo\\\u001cGn\u000ejH\u001d+\u056el9ZFHjS8N\u0003S";
        objectArray[28] = "{>~+\u0001&~0' n.ux?717tl%0n<*m=-\u0007)-0 OQ'ycz2W+t<B";
        objectArray[29] = "PI \u001c*R[[|\u0010\u0016GVTv\u0005{sAP|\u001dz=A]l\u0000&\rVLo{)LPR)\u0006/@]\r\u0011";
        objectArray[30] = "cplHHdfgkI#c1\u001f1DRjgpj\u0010\u001e:_#cJAo?&tM@\u0004";
        objectArray[31] = "O\u0004\u001a)%PN\u0010_2]\u044brCO*?\u0004\u0012FX->";
        objectArray[32] = "Q9Ay9\t\u0006>\u0014eV\u02e9=3\u0017rnJC)K?;";
        objectArray[33] = "\u0002\u0015\n\bAJ\t\u0007V\u0004}_\u0004\b\\\u0011\u0010h\u000f\u0000^\u001e}_\u0005\u0010@_MH\u0014\u0013;P\fN\nUFV\u0000CUm";
        objectArray[34] = "@\u000b\u001a?eeVP\u00141\u001dhG\u001c;0{kM\u001f!8{nE\r\u001eQt9\u0016\u0004\u000b!q7O\u000fd";
        objectArray[35] = "Y0(W.,N!+,p{Y9<P\u001efO!.\u001c.q^\"U\u0012}'L'4R#\"\\\\/@cg\u0013l8Q`\u001c";
        objectArray[36] = "p(KDq\u0002tn[\u0015\u000e\u04b6\u001d~]\u001aiTruOFeh";
        objectArray[37] = "\u0014\u0004/T\u00151\u0010B?\u0005j\u0393yT|U\u0005$\u0013P:ET";
        objectArray[38] = "Mm\u00128HV\u0012r\u0018^\t\u0001RF\u001a:\u001f\u0010CA\u001e:\u0016\u0006Ga\u0014^M\u000eGlK0\u0010\u000e\u0011ewa\u0003\u0007M2\ng\u000f\n\u0012\n";
        objectArray[39] = "r(N\u0006JX&%\u000b\b-\u0127\u001f9\b\u0007UU&;MW\u00126";
        objectArray[40] = "\u001c\u0001oa\u001b\tJ\u0015qpw\u0017A\u0006Te\u0011\u0010A\ncG\u001a\nQz#m\u0017\u000eG\u001a&z\u0010\u000f,Eni\u0014TQCbdKl";
        Object[] objectArray2 = objectArray;
        objectArray[41] = "\u000bIWG\u0014O\u0006\u001c\t\u0013k\t:VUT\u0010\u0015\nADWk_VQB\u0019[HGR9";
    }

    private static Class n(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = ListView$5.m(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                ListView$5.k[n] = clazz = Class.forName(ListView$5.l[n]);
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
        Field field = ListView$5.g(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = ListView$5.h(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field o(long l, long l2) {
        int n = ListView$5.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = ListView$5.l[n];
            int n2 = string.indexOf(8);
            Class clazz = ListView$5.n(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = ListView$5.n(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = ListView$5.g(clazz3, string2, clazz2)) != null) {
                    ListView$5.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = ListView$5.h(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        ListView$5.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = ListView$5.n(552813493217946L, 0L);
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
        Method method = ListView$5.g(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = ListView$5.h(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method p(long l, long l2) {
        int n = ListView$5.m(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = ListView$5.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = ListView$5.n(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = ListView$5.n(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = ListView$5.g(clazz, string, clazz2, n2, classArray2)) != null) {
                        ListView$5.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = ListView$5.n(552813493217946L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = ListView$5.h(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        ListView$5.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = ListView$5.n(552813493217946L, 0L);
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
            if (c == '\u00c5' || c == '\u00e9' || c == 'h' || c == '\u00f3') {
                field = ListView$5.o(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00c5' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'h' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = ListView$5.p(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'U' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'N' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = ListView$5.d(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/ListView$5" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(ListView$5.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(ListView$5.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T e(Object... args) { return null; }
}

