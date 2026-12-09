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
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_151;
import net.minecraft.class_1690;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.api.accessors.entity.IMixinLocalPlayer;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ElytraFly;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class EntityControl
extends ToggleableModule {
    public final BooleanSetting field59;
    private final BooleanSetting field345;
    public static EntityControl field351;
    private final BooleanSetting x;
    private static final long a;
    private static final String[] b;
    private static final String[] c;
    private static final Map e;
    private static final Object[] f;
    private static final String[] g;

    public EntityControl() {
        super("EntityControl", "Ride entities without saddles and modify their speed", ModuleCategory.MOVEMENT);
        long l = a ^ 0x292B84F50CE7L;
        EntityControl module_E4C5BA = this;
        long unused0 = 0xDFF4C8F792E6628L ^ l;
        long unused1 = 0x5870B76797598AF9L ^ l;
        EntityControl module_E4C5BA2 = this;
        long unused2 = 0x1E4E428B7674CD75L ^ l;
        this.field59 = new BooleanSetting("Control", 5 >> 2);
        EntityControl module_E4C5BA3 = this;
        long unused3 = 0x168A8F9B9D5AFF47L ^ l;
        module_E4C5BA2.x = new BooleanSetting("HorseJump", 3 >> 1);
        EntityControl module_E4C5BA4 = this;
        long unused4 = 0xE8A3FE0762DCB5BL ^ l;
        module_E4C5BA.field345 = new BooleanSetting("BoatFixYaw", 3 >> 2);
        field351 = module_E4C5BA;
        Setting[] settingArray = new Setting[3];
        settingArray[2 & 5] = this.field59;
        settingArray[2 ^ 3] = this.x;
        settingArray[2] = this.field345;
        module_E4C5BA.registerSettings(settingArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void method35(EventUpdate object) {
        block12: {
            boolean bl;
            Setting[] settingArray;
            block9: {
                block10: {
                    long l = a ^ 0x690F42891499L;
                    settingArray = ElytraFly.field22();
                    EntityControl module_E4C5BA = object2;
                    Object object2 = object;
                    object = module_E4C5BA;
                    try {
                        try {
                            bl = (Boolean)((EntityControl)object).x.getValue();
                            if (settingArray == null) break block9;
                            if (!bl) break block10;
                        }
                        catch (class_151 class_1512) {
                            throw EntityControl.a(class_1512);
                        }
                        ((IMixinLocalPlayer)((Object)Globals.mc.field_1724)).setJumpRidingScale(1.0f);
                    }
                    catch (class_151 class_1513) {
                        throw EntityControl.a(class_1513);
                    }
                }
                bl = (Boolean)((EntityControl)object).field345.getValue();
            }
            if (bl) {
                Object object3;
                block11: {
                    object3 = object2 = Globals.mc.field_1724.method_5854();
                    try {
                        try {
                            if (settingArray == null) break block11;
                            if (!(object3 instanceof class_1690)) break block12;
                        }
                        catch (class_151 class_1514) {
                            throw EntityControl.a(class_1514);
                        }
                        object3 = object2;
                    }
                    catch (class_151 class_1515) {
                        throw EntityControl.a(class_1515);
                    }
                }
                ((class_1690)object3).method_36456(Globals.mc.field_1724.method_36454());
            }
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private static class_151 a(class_151 class_1512) {
        return class_1512;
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

    private static String c(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x5FAF;
        if (c[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])e.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    e.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/EntityControl", exception);
            }
            byte[] byArray = new byte[8];
            byArray[0] = (byte)(l >>> 56);
            for (int i = 1; i < 8; ++i) {
                byArray[i] = (byte)(l << i * 8 >>> 56);
            }
            DESKeySpec dESKeySpec = new DESKeySpec(byArray);
            SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
            ((Cipher)objectArray[0]).init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
            byte[] byArray2 = b[n2].getBytes("ISO-8859-1");
            EntityControl.c[n2] = EntityControl.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return c[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = EntityControl.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/EntityControl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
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
            case 0 -> 2;
            case 1 -> 56;
            case 2 -> 47;
            case 3 -> 43;
            case 4 -> 42;
            case 5 -> 32;
            case 6 -> 6;
            case 7 -> 11;
            case 8 -> 27;
            case 9 -> 7;
            case 10 -> 33;
            case 11 -> 52;
            case 12 -> 46;
            case 13 -> 15;
            case 14 -> 3;
            case 15 -> 36;
            case 16 -> 57;
            case 17 -> 13;
            case 18 -> 1;
            case 19 -> 9;
            case 20 -> 53;
            case 21 -> 30;
            case 22 -> 59;
            case 23 -> 25;
            case 24 -> 31;
            case 25 -> 12;
            case 26 -> 23;
            case 27 -> 18;
            case 28 -> 34;
            case 29 -> 8;
            case 30 -> 10;
            case 31 -> 39;
            case 32 -> 20;
            case 33 -> 51;
            case 34 -> 41;
            case 35 -> 14;
            case 36 -> 21;
            case 37 -> 44;
            case 38 -> 58;
            case 39 -> 28;
            case 40 -> 19;
            case 41 -> 45;
            case 42 -> 62;
            case 43 -> 22;
            case 44 -> 55;
            case 45 -> 4;
            case 46 -> 48;
            case 47 -> 0;
            case 48 -> 50;
            case 49 -> 54;
            case 50 -> 63;
            case 51 -> 26;
            case 52 -> 29;
            case 53 -> 61;
            case 54 -> 37;
            case 55 -> 17;
            case 56 -> 40;
            case 57 -> 49;
            case 58 -> 38;
            case 59 -> 5;
            case 60 -> 16;
            case 61 -> 60;
            case 62 -> 24;
            default -> 35;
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
        EntityControl.g[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = f;
        f[0] = "7cz\f}S+yxPgG;z3A`T=?hVfJ+?MCfT";
        objectArray[1] = "\u001f>R@\u000b\u0005\u00141C\u000fv\u001d\u00076JF";
        objectArray[2] = "D+\u000bFN\u000bX1\t\u001aT\u001fH2B\u000bP\u0017N7\u0018FU\u0013[5B\u038a";
        objectArray[3] = "\u0003>\u001fn\u000fS\u001f$\u001d2\u0015G\u000f'V#\u0012T\tb\u000b%\tR\u0005\"\u001fn?I\u0003 \u001d!\u0013u\t8\f)\u0013A";
        objectArray[4] = ",{Y2#\u00160a[n9\u0002 b\u0010\u007f=\n&gJ20\u0013*'Xy0\u00176{[2<\f'|Ry\u007f.,mKp4 \"}[{>\u0011:";
        objectArray[5] = "y\u001a\u0001Yy\u0012e\u0000\u0003\u0005c\u0006u\u0003H\u0014g\u000es\u0006\u0012Yj\u0017\u007fF\u0013\u0003b\u000beF\t\u0015a\u0002u\u001c\u0015Y[\u000bw\u0011\u0003\u0005B\tf\u001d\u0012";
        objectArray[6] = "]\ts\r\u0018TV\u0006bBtWX\u0004`\rX";
        objectArray[7] = Boolean.TYPE;
        EntityControl.g[7] = "java/lang/Boolean";
        objectArray[8] = "B=]p\u0003\u0010^'_,\u0019\u0004N$\u0014=\u001d\fH!Np\u0010\u0015Da\\;\u0010\u0011X=_p\u001c\nI:V;_(B+O2\u0014";
        objectArray[9] = "\u0013RS&f\u001b:kO<dG \u007f_?/V'lYzrP<jU:f\u001b\u001b{H h[/%";
        objectArray[10] = Void.TYPE;
        EntityControl.g[10] = "java/lang/Void";
        objectArray[11] = "8i)\r\u0004:8i>Q\b5\"\">O\b %Sj\u0017_";
        objectArray[12] = "Pm9\u000bp8Pm.W|7J&.I|\"MW|\u0017$f";
        objectArray[13] = "\u0013d\u0019Qvm\u0013d\u000e\rzb\t/\u000e\u0013zw\u000e^^N+";
        objectArray[14] = "\u0004Q\u0013gAQ\u0018K\u0011;[E\bHZ*\\V\u000e\r\u0007,GP\u0002M\u0013g`A\u001fW\u001d'T";
        objectArray[15] = "A3jHa\u0011J<{\u0007\u0000\u001fA7\u007f]";
        objectArray[16] = Float.TYPE;
        EntityControl.g[16] = "java/lang/Float";
        objectArray[17] = "d\n\f\u0002Vix\u0010\u000e^L}h\u0013EOHun\u0016\u001f\u0002Mq{\u0014E\u015c";
        objectArray[18] = "sw>=n\bZN\"'lT@Z2$'EGI4azC\\O8!n\b{^%;`HO\u0000";
        objectArray[19] = "JNuQL\u0013VTw\rV\u0007FW<\u001cR\u000f@RfQ_\u0016L\u0012s\u001c]\u0003VO}\rMH@Rf\u0016J\u001f\u000bu_\u0016F\u000fKp}\u001c_\nuPs\u0006[\u0014";
        objectArray[20] = "\u0013\bX/\f\u001e\u0013\bOs\u0000\u0011\tCOm\u0000\u0004\u000e2\u001d7XG";
        objectArray[21] = "p9QT\u001d\u0006p9F\b\u0011\tjrF\u0016\u0011\u001cm\u0003\u0014OA";
        objectArray[22] = "'L\u000b2<#;V\tn&7+UB\u007f\"?-P\u00182/&!\u0010+p!4)R\u001f";
        objectArray[23] = "\u000fr}(P0\u0005k>SM\n\u0011&p!\u0018q\u0014kmS\u001f7\u001fiy(\u001az\u0002\u001b";
        objectArray[24] = "%Mz\u001b\u000bl,@b\u001e6\u0398\u001c\u0013}B\u000f8u\u001apZ\n";
        objectArray[25] = ";\fbU\u001062\u0001zP-/\u0002Qe\u0014T1z\u0007~\u0006\\";
        objectArray[26] = ":\f\\,\u0010\u0004{\u0018S#--G-x\u0003`.\\s\u000f9D\u0002=\u001fN-K\r";
        objectArray[27] = "7jyEK\u00117ozO%\u0006j.x\u0018I4:b%C%S{,'D\u001a\u001ae1%\u007f";
        objectArray[28] = "DWU'9}@\u0018\u0001pBh\u007fWVf0=\u0004R\u001b{B:BY\u0019o9?\u000fDk";
        objectArray[29] = "\u0007m=>&%R#,nF9W<)n\u0011n\tkq\u0002voWk#pvjTa";
        objectArray[30] = "8vR(W;l3Ce(k<7f}Ly<KQiQ}jv\u0005~J;Q";
        objectArray[31] = "\u0015p/?}kVl8;E,@m45\u0002<)4)9t+\u0012u$>\u007fR\u0015p/?}kVl8;E";
        objectArray[32] = "~5@\u001f\"Vw8X\u001a\u001f\u03bbGhG^fQ?>\\Ln";
        objectArray[33] = "4jQ\u0003Hs4oR\t&di.P^JV?l\f\u0004\u001a\u0001n(O\\A?{kQ]&";
        objectArray[34] = ")s\u00107\u0006Hjo\u00073>\u001brm\u0012=W\u0017Kc\u0012-Sq(j\u0017aGJig\u0010j>";
        objectArray[35] = "\u0004\u000e2g\u0018<\fK.h(\u009en\u0019/?V1\u0004\u000028HU";
        objectArray[36] = "QZ$yk\rVYkt\u0019\u0015\u0002\n5ce\u0002\u0015>9de\u000e\t\n/\u0018r\r\t\u001b0rk\u0010\u000e\u0005T'zS\n\u0005j%k\u0013\u000be";
        objectArray[37] = "Y\u00166J^9HC(\u0004g+XT\u0006E\u0002(oI(Y\u0001?nC-\\\nP_R;]\u0000nJ\u0011%\\goV\u0014!XYmGT 8";
        objectArray[38] = "l{\u00188\u001dekz\u001c=zdlf\u001e$\u0016V:$B~D\u0001k`\u0001&\u001d?~#\u001f'z>b&\u001b#D<sf\u001aC";
        objectArray[39] = "\u0007\tI\u0001m\t\u000e\u0004Q\u0004P\t>\u0000\u0019\u00011]]\t\u0013_5`P^\u0010Ym\u0003YTN]P";
        objectArray[40] = "\u001bnExdz\u0012c]}Y\u00e0\"3B9 }ZeY+(";
        Object[] objectArray2 = objectArray;
        objectArray[41] = "z\u000e30y\u001bzL5t\u0006\u001d\u007ft83vDt\u0006m}g\u0014";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = EntityControl.C(l, l2);
            object = f[n];
            try {
                if (!(object instanceof String)) break block2;
                EntityControl.f[n] = clazz = Class.forName(g[n]);
            }
            catch (Exception exception) {
                throw new RuntimeException(exception.toString());
            }
        }
        clazz = (Class<?>)object;
        return clazz;
    }

    private static Field o(Class clazz, String string, Class clazz2) {
        for (Field field : clazz.getDeclaredFields()) {
            if (!field.getName().equals(string) || field.getType() != clazz2) continue;
            return field;
        }
        return null;
    }

    private static Field p(Class clazz, String string, Class clazz2) {
        Field field = EntityControl.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = EntityControl.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = EntityControl.C(l, l2);
        Object object = f[n];
        if (object instanceof String) {
            String string = g[n];
            int n2 = string.indexOf(8);
            Class clazz = EntityControl.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = EntityControl.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = EntityControl.o(clazz3, string2, clazz2)) != null) {
                    EntityControl.f[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = EntityControl.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        EntityControl.f[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = EntityControl.D(1102327118559907L, 0L);
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("NoSuchFieldException in ").append(clazz.getName()).append(' ').append(clazz2.getName()).append(' ').append(string2);
            throw new RuntimeException(stringBuffer.toString());
        }
        return (Field)object;
    }

    private static Method o(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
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

    private static Method p(Class clazz, String string, Class clazz2, int n, Class[] classArray) {
        Method method = EntityControl.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = EntityControl.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = EntityControl.C(l, l2);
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
                clazz3 = EntityControl.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = EntityControl.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = EntityControl.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        EntityControl.f[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = EntityControl.D(1102327118559907L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = EntityControl.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        EntityControl.f[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = EntityControl.D(1102327118559907L, 0L);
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

    private static MethodHandle h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, long l, long l2) {
        char c = string.charAt(0);
        MethodHandle methodHandle = null;
        Field field = null;
        Method method = null;
        try {
            if (c == 'I' || c == 'U' || c == 'e' || c == 'J') {
                field = EntityControl.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'I' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'U' ? lookup.findSetter(clazz, string2, clazz2) : (c == 'e' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = EntityControl.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00dc' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00c7' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
            }
            return MethodHandles.dropArguments(methodHandle, methodType.parameterCount() - 2, new Class[]{Long.TYPE, Long.TYPE});
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(exception.getClass().getName()).append(" : ").append(field != null ? field.toString() : (method != null ? method.toString() : " null ")).append(" : ").append(exception.toString());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    private static Object h(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, MethodType methodType, Object[] objectArray) {
        int n = objectArray.length - 2;
        long l = (Long)objectArray[n];
        long l2 = (Long)objectArray[++n];
        MethodHandle methodHandle = EntityControl.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/EntityControl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(EntityControl.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(EntityControl.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T c(Object... args) { return null; }
    static <T> T d(Object... args) { return null; }
    static <T> T h(Object... args) { return null; }
}

