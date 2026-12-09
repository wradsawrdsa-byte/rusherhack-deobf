/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.api.utils.objects;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.class_10185;
import net.minecraft.class_151;
import net.minecraft.class_241;
import net.minecraft.class_746;
import org.rusherhack.client.api.utils.objects.PlayerInput;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class PlayerInput$Builder {
    private boolean field97;
    private boolean field26;
    private boolean field543;
    private boolean field52;
    private boolean invoke31;
    private boolean field566;
    private static final long a = RusherhackImpl47.a(618095479034693117L, 6658723261776591670L, MethodHandles.lookup().lookupClass()).a(226545159850909L);
    private static final Object[] b = new Object[42];
    private static final String[] c = new String[42];

    public boolean right() {
        long l = a ^ 0x6374083ABC22L;
        return this.field52;
    }

    public boolean forward() {
        long l = a ^ 0x39D05C15A6D1L;
        return this.invoke31;
    }

    public PlayerInput$Builder forward(boolean bl) {
        long l = a ^ 0x32411765B7CBL;
        boolean bl2 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.invoke31 = bl2;
        return playerInput$Builder;
    }

    public PlayerInput$Builder backwards(boolean bl) {
        long l = a ^ 0x488AEF3112B8L;
        boolean bl2 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.field26 = bl2;
        return playerInput$Builder;
    }

    public boolean jump() {
        long l = a ^ 0x3DD2ADADBDE2L;
        return this.field566;
    }

    public PlayerInput$Builder sneak(boolean bl) {
        long l = a ^ 0x48C7C7BE2219L;
        boolean bl2 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.field543 = bl2;
        return playerInput$Builder;
    }

    public PlayerInput build() {
        long l = a ^ 0x4B7DE327A996L;
        PlayerInput$Builder playerInput$Builder = this;
        PlayerInput$Builder playerInput$Builder2 = this;
        PlayerInput$Builder playerInput$Builder3 = this;
        return new PlayerInput(playerInput$Builder.invoke31, playerInput$Builder.field26, playerInput$Builder2.field97, playerInput$Builder2.field52, playerInput$Builder3.field566, playerInput$Builder3.field543);
    }

    public PlayerInput$Builder right(boolean bl) {
        long l = a ^ 0x629B1300BDF6L;
        boolean bl2 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.field52 = bl2;
        return playerInput$Builder;
    }

    public boolean left() {
        long l = a ^ 0x61B70F5A3447L;
        return this.field97;
    }

    public boolean sneak() {
        long l = a ^ 0x1DAF7A325FD8L;
        return this.field543;
    }

    public PlayerInput$Builder jump(boolean bl) {
        long l = a ^ 0x29B4FA34D9D3L;
        boolean bl2 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.field566 = bl2;
        return playerInput$Builder;
    }

    public PlayerInput$Builder(class_10185 object) {
        block4: {
            boolean bl;
            block6: {
                block5: {
                    long l = a ^ 0x7A72B6A364F3L;
                    PlayerInput$Builder playerInput$Builder = object2;
                    Object object2 = object;
                    object = playerInput$Builder;
                    Object object3 = object;
                    Object object4 = object2;
                    Object object5 = object;
                    Object object6 = object2;
                    Object object7 = object;
                    object();
                    ((PlayerInput$Builder)object).invoke31 = 5 >> 3;
                    ((PlayerInput$Builder)object).field26 = 3 ^ 3;
                    ((PlayerInput$Builder)object).field97 = ((PlayerInput$Builder)object).field26;
                    ((PlayerInput$Builder)object).field52 = 2 & 5;
                    ((PlayerInput$Builder)object7).field566 = ((PlayerInput$Builder)object).field52;
                    ((PlayerInput$Builder)object7).field543 = (3 & 4) != 0;
                    ((PlayerInput$Builder)object).invoke31 = ((class_10185)object6).comp_3159();
                    ((PlayerInput$Builder)object5).field26 = ((class_10185)object6).comp_3160();
                    ((PlayerInput$Builder)object5).field97 = ((class_10185)object2).comp_3161();
                    ((PlayerInput$Builder)object).field52 = ((class_10185)object4).comp_3162();
                    ((PlayerInput$Builder)object3).field566 = ((class_10185)object4).comp_3163();
                    ((PlayerInput$Builder)object3).field543 = ((class_10185)object2).comp_3164();
                    String string = PlayerInput.invoke134();
                    try {
                        try {
                            if (string == null) break block4;
                            if (!Setting.string140()) break block5;
                        }
                        catch (class_151 class_1512) {
                            throw PlayerInput$Builder.a(class_1512);
                        }
                        bl = false;
                        break block6;
                    }
                    catch (class_151 class_1513) {
                        throw PlayerInput$Builder.a(class_1513);
                    }
                }
                bl = true;
            }
            Setting.field206(bl);
        }
    }

    public boolean backwards() {
        long l = a ^ 0x57D1B33D5EDDL;
        return this.field26;
    }

    public void release() {
        long l = a ^ 0x4EFEACEB6CADL;
        this.forward((3 & 4) != 0).backwards((2 & 5) != 0).left((2 & 5) != 0).right((3 ^ 3) != 0).jump((3 & 4) != 0).sneak((3 ^ 3) != 0);
    }

    public PlayerInput$Builder left(boolean bl) {
        long l = a ^ 0x25065FC8B9E6L;
        boolean bl2 = bl;
        PlayerInput$Builder playerInput$Builder = this;
        playerInput$Builder.field97 = bl2;
        return playerInput$Builder;
    }

    public PlayerInput$Builder(class_746 object) {
        long l = a ^ 0x3BE25B2B6E81L;
        PlayerInput$Builder playerInput$Builder = object2;
        Object object2 = object;
        object = playerInput$Builder;
    }

    public PlayerInput$Builder() {
        long l = a ^ 0xCA834E5B56EL;
        PlayerInput$Builder playerInput$Builder = this;
        this.invoke31 = (5 >> 3) != 0;
        this.field26 = (2 & 5) != 0;
        this.field97 = this.field26;
        this.field52 = (3 >> 2) != 0;
        playerInput$Builder.field566 = this.field52;
        playerInput$Builder.field543 = (3 & 4) != 0;
    }

    public float y() {
        boolean bl;
        float f;
        block3: {
            PlayerInput$Builder playerInput$Builder;
            block4: {
                long l = a ^ 0x9FE6210618CL;
                playerInput$Builder = this;
                f = 0.0f;
                String string = PlayerInput.invoke134();
                try {
                    bl = playerInput$Builder.forward();
                    if (string != null) break block3;
                    if (!bl) break block4;
                }
                catch (class_151 class_1512) {
                    throw PlayerInput$Builder.a(class_1512);
                }
                f += 1.0f;
            }
            bl = playerInput$Builder.backwards();
        }
        if (bl) {
            f -= 1.0f;
        }
        return f;
    }

    public class_241 movementVector() {
        long l = a ^ 0x12F002A7B0A1L;
        return new class_241(this.x(), this.y());
    }

    public float x() {
        boolean bl;
        float f;
        block3: {
            PlayerInput$Builder playerInput$Builder;
            block4: {
                long l = a ^ 0x3089DEE4BF41L;
                playerInput$Builder = this;
                f = 0.0f;
                String string = PlayerInput.invoke134();
                try {
                    bl = playerInput$Builder.left();
                    if (string != null) break block3;
                    if (!bl) break block4;
                }
                catch (class_151 class_1512) {
                    throw PlayerInput$Builder.a(class_1512);
                }
                f += 1.0f;
            }
            bl = playerInput$Builder.right();
        }
        if (bl) {
            f -= 1.0f;
        }
        return f;
    }

    static {
        PlayerInput$Builder.a();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static int a(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (c[n3] != null) {
            return n3;
        }
        Object object = b[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 62;
            case 1 -> 50;
            case 2 -> 46;
            case 3 -> 20;
            case 4 -> 23;
            case 5 -> 40;
            case 6 -> 63;
            case 7 -> 52;
            case 8 -> 17;
            case 9 -> 25;
            case 10 -> 45;
            case 11 -> 36;
            case 12 -> 12;
            case 13 -> 11;
            case 14 -> 30;
            case 15 -> 4;
            case 16 -> 54;
            case 17 -> 47;
            case 18 -> 32;
            case 19 -> 38;
            case 20 -> 34;
            case 21 -> 5;
            case 22 -> 59;
            case 23 -> 42;
            case 24 -> 6;
            case 25 -> 44;
            case 26 -> 41;
            case 27 -> 26;
            case 28 -> 31;
            case 29 -> 19;
            case 30 -> 8;
            case 31 -> 18;
            case 32 -> 3;
            case 33 -> 10;
            case 34 -> 49;
            case 35 -> 53;
            case 36 -> 60;
            case 37 -> 16;
            case 38 -> 9;
            case 39 -> 14;
            case 40 -> 33;
            case 41 -> 13;
            case 42 -> 2;
            case 43 -> 61;
            case 44 -> 35;
            case 45 -> 1;
            case 46 -> 43;
            case 47 -> 29;
            case 48 -> 55;
            case 49 -> 57;
            case 50 -> 48;
            case 51 -> 37;
            case 52 -> 24;
            case 53 -> 56;
            case 54 -> 39;
            case 55 -> 7;
            case 56 -> 0;
            case 57 -> 51;
            case 58 -> 15;
            case 59 -> 21;
            case 60 -> 58;
            case 61 -> 28;
            case 62 -> 27;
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
        PlayerInput$Builder.c[n3] = new String(cArray);
        return n3;
    }

    private static void a() {
        Object[] objectArray = b;
        b[0] = "+\u0015c\u0003`Q7\u000fa_zE'\f*N}V!IwHfP-\tc\u0003AA0\u0013mCu";
        objectArray[1] = Boolean.TYPE;
        PlayerInput$Builder.c[1] = "java/lang/Boolean";
        objectArray[2] = "\u0003(x;Z9\u001f2zg@-\u000f11vD%\t4k;I<\u0005tjaA \u001ftpwB)\u000f.l;x \r#zga\"\u001c/k1j9\u00056{pZ";
        objectArray[3] = "e\u0001s%\u0018,e\u0001dy\u0014#\u007fJdg\u00146x;6>D";
        objectArray[4] = "A=STx'A=D\bt([vD\u0016t=\\\u0007\u0016J$v\u001a";
        objectArray[5] = "\u0000s\rX~:\u001ci\u000f\u0004d.\fjD\u0015`&\no\u001eXm?\u0006/\u001f\u0002e#\u001c/\u0005\u0014f*\fu\u0019X\\#\u000ex\u000f\u0004E!\u001ft\u001e";
        objectArray[6] = "t\"\u0017@IO\u007f-\u0006\u000f4Wl*\u000fF";
        objectArray[7] = Void.TYPE;
        PlayerInput$Builder.c[7] = "java/lang/Void";
        objectArray[8] = "\u0003t3B\u001cy\u0003t$\u001e\u0010v\u0019?$\u0000\u0010c\u001eNpXE";
        objectArray[9] = "\u0015H\u00057IX\u0015H\u0012kEW\u000f\u0003\u0012uEB\brF-\u0012";
        objectArray[10] = Float.TYPE;
        PlayerInput$Builder.c[10] = "java/lang/Float";
        objectArray[11] = "24tK\u0014_9;e\u0004uQ20a^";
        objectArray[12] = "\u0013S\u0001\u0004C7JP\u0014\u0005z2*\b\u0010\u001c\u00131D\u000b\u001c\u0010B[\u0010R\u0015\u0010\u00105\u0013^\u0019Az";
        objectArray[13] = "\nGJ\u000b\u00005SD_\n9#RI[\n9#QCD\u001a\u0000=LG;OX(N\u001fW\u0016[=O&";
        objectArray[14] = "njA?l\u00077iT>U\u04b2WqR'*\u0007noO#";
        objectArray[15] = "V\u0013*\\\u001dI\u000f\u0010?]$O\u0006\u00198^M_\u0003\t[[F@\u0010\u001ebE[Do";
        objectArray[16] = "{d ZY\u0005\"g5[`\u000b?`)'\u001a\u000b'z=\u001e\u0004\u0016#\u0005hF\u0011\u0014{i1E\u0004\u0015B";
        objectArray[17] = "3hxmZ\b3dfS\u01d8x+ml,PA5phS\u0001A2ch.]Ehm\t";
        objectArray[18] = "\\\u001f#\u001cf\u0013ZDlB]\t\u0000A$tf[Z\u0015\\Y?\u0007\u0018HeG\"\u0003g";
        objectArray[19] = "!\u0001=\u000eKJ'ZrPpP}_:fK\u0002$\u0006BK\u0012^eV{U\u000fZ\u001a";
        objectArray[20] = ">=<{\u0015hg>)z,j`&2oVh\u0007&/cSh>82g,=f-0?@de81\u0006";
        objectArray[21] = "z:h\u0013hI#9}\u0012QUCdzQ/]3f&\u0007a%";
        objectArray[22] = "\u0012?\u0003yK\u0012\u00123\u001dG\u052cb\n:\u00178A[\u0014'\u0013G";
        objectArray[23] = "#`|\u001f\u00003%;3A;)\u007f>{w\u0000{&a\u0003ZY'g7:DD#\u0018";
        objectArray[24] = ",yB {,j)[)K2s)G,\u001ca.}\u001e}Kg);\u001c{:artB";
        objectArray[25] = ";\nLP}j8\u0014OY\u001d\u054e\u0000U\u000fGmt<\u0016NNx\u0013";
        objectArray[26] = "\tn\u00032bmPm\u00163[\u01320u\u0010*$m\tk\r.";
        objectArray[27] = "\u0014y\u0002t\n'L,K?73K~\u0017#`f\u001b*HO\t`KsC?O0Rz";
        objectArray[28] = "\u000b\u001aJcu\nR\u0019_bL\u0002_\u0015G\u001e6\u0004W\u0004W'(\u0019S{\u0002\u007f=\u001b\u000b\u0017[|(\u001a2";
        objectArray[29] = "\u000f$&5\u0000yV'349d6z4wGmFxh!\t\u0015";
        objectArray[30] = "8\u0012U/&Ma\u0011@.\u001f\u01b6\u0001\tF7`M8\u0017[3";
        objectArray[31] = "4CP\n\u0011{m@E\u000b(}dIB\bAmaY!\rJrrN\u0018\u0013Wv\r\u001b@\u0006U.aBC\u0013T\u0017";
        objectArray[32] = "n\u0003Z:;\u00107\u0000O;\u0002\u00066\rK;\u0002\u00065\u0007T+;\u0018(\u0003+";
        objectArray[33] = "|#\u0014@\nf% \u0001A3\u00f3E8\u0007XLf|&\u001a\\";
        objectArray[34] = " m\u000f5O_yn\u001a4v\u04ce\u0019v\u001c-\t_ h\u0001)";
        objectArray[35] = ")\u0000T-\u0015\u0002p\u0003A,,\u0000w\u001bZ9V\u0002\u0010\u001bG5S\u0002)\u0005Z1,";
        objectArray[36] = "[? \u001ave]doDM\u007f\u0007a'rv-^<__/q\u001fhfA2u`";
        objectArray[37] = "\u0011c,h&t\u00178c6\u001dnM=+\u0000&<\u0014aS-\u007f`U4j3bd*";
        objectArray[38] = "$Ka`x\u0017\"\u0010.>C\rx\u0015f\bx_!K\u001e%!\u0003`\u001c';<\u0007\u001f";
        objectArray[39] = "=vl\u0004`}duy\u0005Yuiyay#sahq@=ne\u0017";
        objectArray[40] = "\"S\u0010l-K{P\u0005m\u0014\u00e6\u001bH\u0003tkK\"V\u001ep";
        Object[] objectArray2 = objectArray;
        objectArray[41] = "Q\u0018ld\u00063\b\u001bye?$\u000e\u0014tz?%\n\u001cbu\u0006;\u0017\u0018\u001d ^.\u0015@qy];\u0014y";
    }

    private static Class b(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = PlayerInput$Builder.a(l, l2);
            object = b[n];
            try {
                if (!(object instanceof String)) break block2;
                PlayerInput$Builder.b[n] = clazz = Class.forName(c[n]);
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
        Field field = PlayerInput$Builder.a(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = PlayerInput$Builder.b(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field c(long l, long l2) {
        int n = PlayerInput$Builder.a(l, l2);
        Object object = b[n];
        if (object instanceof String) {
            String string = c[n];
            int n2 = string.indexOf(8);
            Class clazz = PlayerInput$Builder.b(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = PlayerInput$Builder.b(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = PlayerInput$Builder.a(clazz3, string2, clazz2)) != null) {
                    PlayerInput$Builder.b[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = PlayerInput$Builder.b(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        PlayerInput$Builder.b[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = PlayerInput$Builder.b(779042231482860L, 0L);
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
        Method method = PlayerInput$Builder.a(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = PlayerInput$Builder.b(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method d(long l, long l2) {
        int n = PlayerInput$Builder.a(l, l2);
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
                String string2 = c[n];
                int n3 = string2.indexOf(8);
                clazz3 = PlayerInput$Builder.b(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = PlayerInput$Builder.b(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = PlayerInput$Builder.a(clazz, string, clazz2, n2, classArray2)) != null) {
                        PlayerInput$Builder.b[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = PlayerInput$Builder.b(779042231482860L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = PlayerInput$Builder.b(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        PlayerInput$Builder.b[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = PlayerInput$Builder.b(779042231482860L, 0L);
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
            if (c == '\u00a5' || c == 'u' || c == '\u00d9' || c == '\u00ca') {
                field = PlayerInput$Builder.c(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00a5' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'u' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00d9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = PlayerInput$Builder.d(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00f2' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00e9' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = PlayerInput$Builder.a(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite a(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/api/utils/objects/PlayerInput$Builder" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(PlayerInput$Builder.class, "a", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T a(Object... args) { return null; }
}

