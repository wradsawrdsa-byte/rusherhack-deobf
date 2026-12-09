/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.config;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.render.RenderImpl7;
import org.rusherhack.core.interfaces.INamed;
import org.rusherhack.core.logging.ILogger;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.local.LocalAccess;

public abstract class Configuration
implements INamed {
    private final String field577;
    public final ILogger logger;
    public static final Path CONFIG_DIRECTORY;
    public int loadPriority;
    private final File field266;
    private static boolean field501;
    private static final long a;
    private static final String[] e;
    private static final String[] f;
    private static final Map g;
    private static final Object[] t;
    private static final String[] u;

    public int getLoadPriority() {
        long l = a ^ 0x2CDC0FC9700BL;
        return (int)Configuration.f("i", (Object)this, (long)-5871386971425208426L, (long)l);
    }

    public void setLoadPriority(int n) {
        long l = a ^ 0x66154FCB968BL;
        int n2 = n;
        Configuration configuration = this;
        configuration.setValue((int)n2);
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    public File createTempFile() {
        long l = a ^ 0x6ADA1EF9907DL;
        CallSite callSite = Configuration.f("\u00d8", (long)5688956214378401375L, (long)l);
        Configuration configuration = this;
        try {
            Object object = this = Configuration.f("\u00dc", (Object)Configuration.f("\u00d8", (long)5691662637699306978L, (long)l), (Object)Configuration.f("\u00d8", (Object)Configuration.a("e", (int)4200, (long)(0x61311E89B79022F8L ^ l)), (long)5688707120322556721L, (long)l), (long)5691470082124869526L, (long)l);
            Configuration.f("\u00dc", (Object)Configuration.f("\u00dc", (Object)object, (long)5691522478464381094L, (long)l), (long)5692191950837889628L, (long)l);
            CallSite callSite2 = Configuration.f("\u00dc", (Object)Configuration.f("\u00d8", (Object)object, null, (Object)Configuration.f("\u00d8", (Object)Configuration.a("e", (int)16129, (long)(0x239583C579A80D96L ^ l)), (long)5692227881790385786L, (long)l), (Object)new FileAttribute[3 >> 2], (long)5689021968082873344L, (long)l), (long)5691522478464381094L, (long)l);
            Configuration.f("\u00dc", (Object)callSite2, (long)5689170976975319752L, (long)l);
            return callSite2;
        }
        catch (Exception exception) {
            File file;
            block6: {
                boolean bl;
                block8: {
                    block7: {
                        try {
                            try {
                                Object[] objectArray = new Object[3 >> 1];
                                objectArray[3 >> 2] = exception;
                                Configuration.f("i", (Object)configuration, (long)5691979464912381847L, (long)l).warn(Configuration.f("\u00d8", (Object)Configuration.a("e", (int)23322, (long)(0x9DDDDFBB57B6989L ^ l)), (long)5688707120322556721L, (long)l), objectArray);
                                file = null;
                                if (callSite == null) break block6;
                                if (Configuration.f("\u00d8", (long)5691838008041953501L, (long)l) == false) break block7;
                            }
                            catch (Exception exception2) {
                                throw (Throwable)Configuration.f("\u00d8", (Object)exception2, (long)5689044095576291701L, (long)l);
                            }
                            bl = false;
                            break block8;
                        }
                        catch (Exception exception3) {
                            throw (Throwable)Configuration.f("\u00d8", (Object)exception3, (long)5689044095576291701L, (long)l);
                        }
                    }
                    bl = true;
                }
                Configuration.f("\u00d8", (boolean)bl, (long)5688784301247914828L, (long)l);
            }
            return file;
        }
    }

    public Configuration(File object) {
        long l = a ^ 0x5EB3E2A16627L;
        Configuration configuration = object2;
        Object object2 = object;
        object = configuration;
    }

    @Override
    public String getName() {
        long l = a ^ 0x3AA4EF9C43AFL;
        return Configuration.f("i", (Object)this, (long)-7120512035007873103L, (long)l);
    }

    public abstract void write(ISerializable<?> var1);

    public File getFile() {
        long l = a ^ 0x684472C85290L;
        return Configuration.f("i", (Object)this, (long)-8350665474041953247L, (long)l);
    }

    public abstract void read(ISerializable<?> var1);

    public Configuration(String object, File file) {
        long l = a ^ 0x17F37FC1CE4EL;
        Configuration configuration = object2;
        Object object2 = object;
        Object object3 = object = configuration;
        object();
        ((Configuration)object).field577 = object2;
        ((Configuration)object3).field266 = file;
        ((Configuration)object3).logger = RusherHackAPI.createLogger(((Object)"Config/") + (String)object2);
        CallSite callSite = Configuration.f("\u00d8", (long)1207042355257856108L, (long)l);
        try {
            if (Configuration.f("\u00d8", (long)1210911584446056174L, (long)l) == false) {
                Configuration.f("\u00d8", (Object)new String[3], (long)1210743146086997700L, (long)l);
            }
        }
        catch (class_151 class_1512) {
            throw (Throwable)Configuration.f("\u00d8", (Object)class_1512, (long)1207235592000366406L, (long)l);
        }
    }

    public static void string75(boolean bl) {
        field501 = bl;
    }

    public static boolean invoke118() {
        return field501;
    }

    public static boolean invoke20() {
        boolean bl = Configuration.invoke118();
        try {
            if (!bl) {
                return true;
            }
        }
        catch (class_151 class_1512) {
            throw Configuration.a(class_1512);
        }
        return false;
    }

    private static Exception a(Exception exception) {
        return exception;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x7C68;
        if (f[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])g.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    g.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/api/config/Configuration", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = e[n2].getBytes("ISO-8859-1");
            Configuration.f[n2] = Configuration.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return f[n2];
    }

    private static Object a(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Configuration.a(n, l);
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
            throw new RuntimeException("org/rusherhack/client/api/config/Configuration" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (u[n3] != null) {
            return n3;
        }
        Object object = t[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 9;
            case 1 -> 39;
            case 2 -> 0;
            case 3 -> 8;
            case 4 -> 1;
            case 5 -> 3;
            case 6 -> 26;
            case 7 -> 12;
            case 8 -> 44;
            case 9 -> 24;
            case 10 -> 32;
            case 11 -> 21;
            case 12 -> 60;
            case 13 -> 23;
            case 14 -> 52;
            case 15 -> 16;
            case 16 -> 34;
            case 17 -> 37;
            case 18 -> 56;
            case 19 -> 28;
            case 20 -> 50;
            case 21 -> 47;
            case 22 -> 20;
            case 23 -> 30;
            case 24 -> 13;
            case 25 -> 29;
            case 26 -> 62;
            case 27 -> 48;
            case 28 -> 59;
            case 29 -> 54;
            case 30 -> 61;
            case 31 -> 43;
            case 32 -> 63;
            case 33 -> 2;
            case 34 -> 58;
            case 35 -> 49;
            case 36 -> 27;
            case 37 -> 31;
            case 38 -> 35;
            case 39 -> 57;
            case 40 -> 7;
            case 41 -> 53;
            case 42 -> 40;
            case 43 -> 46;
            case 44 -> 18;
            case 45 -> 25;
            case 46 -> 33;
            case 47 -> 51;
            case 48 -> 4;
            case 49 -> 55;
            case 50 -> 19;
            case 51 -> 11;
            case 52 -> 41;
            case 53 -> 36;
            case 54 -> 15;
            case 55 -> 17;
            case 56 -> 14;
            case 57 -> 10;
            case 58 -> 38;
            case 59 -> 42;
            case 60 -> 6;
            case 61 -> 22;
            case 62 -> 5;
            default -> 45;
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
        Configuration.u[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = t;
        t[0] = "V)C7k=J3Akq)Z0\nzu!\\5P7x8PuQp7\rU>I|w<q:J}u-K\u0019Ej|";
        objectArray[1] = "\tZA\rP\u000f|zJ\u0002A@\u0001bY\u0005H\ti";
        objectArray[2] = Void.TYPE;
        Configuration.u[2] = "java/lang/Void";
        objectArray[3] = "*dnpzD6~l,`P&}'=gC 8z;|E,xnp[T1b`0o";
        objectArray[4] = Boolean.TYPE;
        Configuration.u[4] = "java/lang/Boolean";
        objectArray[5] = "tP%\u0011S\u0012hJ'MI\u0006xIl\\M\u000e~L6\u0011@\u0017r\f\u0010JR\u000f~P\n^B\fZr\u000b";
        objectArray[6] = "Y0AL6QR?P\u0003KIA8YJ";
        objectArray[7] = "G-hA.8[7j\u001d4,K4!\f3?Mqc\u0000;*A1hA\u0015\u0001G8h\n.";
        objectArray[8] = "|rH,\u00153\tRC#\u0004|tJP$\r5\u001c";
        objectArray[9] = "jJT\u0017a]vPVK{IfS\u001dZ\u007fA`VG\u0017rXl\u0016PV}Nl_\u001dz|FcQTLaIqQ\\W";
        objectArray[10] = "qNxV%\u001azAi\u0019N\u000exJ~Cb\u0019u";
        objectArray[11] = "A]\u0003\ti2D\u00123\u0001+>";
        objectArray[12] = ":^ *L\u0001&D\"vV\u00156GigR\u001d0B3*W\u0019%@iv[\u001a1I5*\u0253";
        objectArray[13] = "@PiV!>C^1Qf<O\u001fOV{8";
        objectArray[14] = "\u0004+tn\u0006&\u0007%,iA$\u000bdDfD-\u001d";
        objectArray[15] = "lqFMA_\u0019SEC\u0019X^QI\u0002VJCOENBJR\u0013jE[[vIX^^\\BII\u0017";
        objectArray[16] = "\u0017>A#X1\u000b$C\u007fB%\u001b'\bnF-\u001d\"R#C)\b \b\u00cc";
        objectArray[17] = "XG\u0003AS6D]\u0001\u001dI\"T^J\fN1R\u001b\b\u0000F$^[\u0003Ah\u000fXR";
        objectArray[18] = "5uQ\u0004Mv@UZ\u000b\\9![Q\u0000XcU";
        objectArray[19] = Integer.TYPE;
        Configuration.u[19] = "java/lang/Integer";
        objectArray[20] = "\u0002x*n!\u0005\tw;!@\u000b\u0002|?{";
        objectArray[21] = "mB\r(/<<^SV\u051bF`QV-0vdLQhV|d\\E46x;JYV";
        objectArray[22] = "k*\u0015\u0004P\u0015*9\u001bN2\u0257[uJC\b\u000f y\u0012X\brg)U\u0006O\tkqN\u00062";
        objectArray[23] = "H_3\f\u0001UH\rx\u0004mN\u001b\u0003)\u0011\u0016+CQ2U\u001dP\u001c\u0001(Um";
        objectArray[24] = "\u0012Eg\u007fG/I\u0000|?+\u03ce(E =\u0015eS\u001ap'\u0015\u0015";
        objectArray[25] = "\u0000\u001f@gsCEDCi\u001a\u0010V\u00011i|\u0011Z\u0012\"gf\u001f;L\u001ev}A\u000b\r\u0016n{\u007f";
        objectArray[26] = "kNXl#\u001f(Z\u0001l\u001bA2_\u000b}a%h\t\u0018m#B$L\u001ca";
        objectArray[27] = "s\\y\u001c6>6\u0007z\u0012_i2S*\t2F/Q,\u0018%\u0002t^<O\"yx\u0006'O_?qB>M8s4F2u";
        objectArray[28] = "e(`.f\t$ x(XE3\u0002y-59d|c.4Gd.(&X";
        objectArray[29] = "j*(g&\u0003+\"0a\u0018I657df^[r0\u007f\"N ~hd\"3j*(g&\u0003+\"0a\u0018";
        objectArray[30] = "!5b[N&dnaU'uw+\u0000[[z\u001af<J@$*'4RF\u001a";
        objectArray[31] = "\u0016XZT\u001f0UL\u0003T'\u0508(\u001a\u0006W\u001dwS\u0016^L\u001d";
        objectArray[32] = "*\b(yL\u00079K'a5\u00109T\"aX'.\\3ST\u001f.9zyM\u001c}\t;qU\u001aC\u0005+b\u000f\u00068\tsy\u000f{\u007fY4'H\u0000s\u0001/'5\u0012\"\u0007)#W\u0014z\t;\u001d\u0004\u001f;^u-E\u0017#XK";
        objectArray[33] = "\u001eu@7.pOi\u001eI\u0097\n\u0013f\u001b21:\u0017{\u001cwW";
        objectArray[34] = "X,a]\u0012GX~*U~U\u0005xwF\u0013~\u000eQj[\u00029R%fB\u001cYVzp^~";
        objectArray[35] = "gD,eY:$PueaiY\u0005tbZnb\u0003zw\u001d\u0000f^k\"\u000f;`P~ea";
        objectArray[36] = "\u0018\u001b,,(dK\u0010+pG\u04e0r^(l}k\tRpw}\u0016N\u00027):mBZ,)G";
        objectArray[37] = "(\u0015K?F\u0002k\u0001\u0012?~\u0341\u0016PI9@Hm\u000f\u0019#@8,R\u000b;\u001cX(\r\u001d'~";
        objectArray[38] = "\u007fdHC\u001fJ<p\u0011C'\u0014&s\u0018g]\u0011&`\u0015CVp-`\u001d\u0005BN/j\u001b\u0007";
        objectArray[39] = "`\u001eF\u001a5\u001f;[]ZY\u01c1Z\u001e\u0001XgU!AQBg%`\u001cCZ;EdCUFY";
        objectArray[40] = "z\"\\27\u001c96\u00052\u000f\u0261DlP5hJ:l\u0002~`";
        Object[] objectArray2 = objectArray;
        objectArray[41] = "+rgN)Z.=fSOT(w`5sK>7{N\u007f\u0013%7\u0006^0V&paE0B'\r<\f3S#m8S%OA";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Configuration.a(l, l2);
            object = t[n];
            try {
                if (!(object instanceof String)) break block2;
                Configuration.t[n] = clazz = Class.forName(u[n]);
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
        Field field = Configuration.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Configuration.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = Configuration.a(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            String string = u[n];
            int n2 = string.indexOf(8);
            Class clazz = Configuration.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Configuration.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Configuration.a(clazz3, string2, clazz2)) != null) {
                    Configuration.t[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Configuration.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Configuration.t[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Configuration.b(1428582016747626L, 0L);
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
        Method method = Configuration.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Configuration.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = Configuration.a(l, l2);
        Object object = t[n];
        if (object instanceof String) {
            Class<?>[] classArray;
            Class clazz;
            Class clazz2;
            Class[] classArray2;
            int n2;
            String string;
            Class clazz3;
            block10: {
                String string2 = u[n];
                int n3 = string2.indexOf(8);
                clazz3 = Configuration.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Configuration.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Configuration.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        Configuration.t[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Configuration.b(1428582016747626L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Configuration.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Configuration.t[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Configuration.b(1428582016747626L, 0L);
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
            if (c == 'i' || c == '\u00f6' || c == 'r' || c == 'p') {
                field = Configuration.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00f6' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'r' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Configuration.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00d8' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Configuration.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite f(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/config/Configuration" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Configuration.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Configuration.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    private static <T> T a(Object... args) {
        return null;
    }
    // zkm-decryptor-overload
    static <T> T f(Object... args) { return null; }
}

