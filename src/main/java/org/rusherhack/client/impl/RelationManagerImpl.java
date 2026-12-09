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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.class_151;
import org.rusherhack.client.RusherhackImpl49;
import org.rusherhack.client.api.config.Configuration;
import org.rusherhack.client.api.system.IRelationManager;
import org.rusherhack.client.api.utils.objects.PlayerRelation;
import org.rusherhack.client.api.utils.objects.PlayerRelation$State;
import org.rusherhack.client.impl.Rusherhack$15;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.client.impl.ResizeableWindowImpl7;
import org.rusherhack.core.serialize.ISerializable;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.local.LocalAccess;

public final class RelationManagerImpl
implements IRelationManager {
    private final Rusherhack$15 field614;
    private static String method11;
    private static final long b;
    private static final Object[] e;
    private static final String[] f;

    private static /* synthetic */ boolean lambda$removeFriend$0(String object, PlayerRelation object2) {
        long l = b ^ 0x2A0C5E4F029AL;
        String string = object;
        object = object2;
        object2 = string;
        return ((PlayerRelation)object).username().equalsIgnoreCase((String)object2);
    }

    private static /* synthetic */ boolean lambda$clear$2(PlayerRelation$State object, PlayerRelation object2) {
        long l = b ^ 0x319466D4763L;
        PlayerRelation$State playerRelation$State = object;
        object = object2;
        object2 = playerRelation$State;
        try {
            if (((PlayerRelation)object).state() == object2) {
                return (3 >> 1) != 0;
            }
        }
        catch (class_151 class_1512) {
            throw RelationManagerImpl.a(class_1512);
        }
        return false;
    }

    @Override
    public List<PlayerRelation> getFriends() {
        long l = b ^ 0x74F7412230E9L;
        RelationManagerImpl c_188B1C = iterator;
        ArrayList<PlayerRelation> arrayList = new ArrayList<PlayerRelation>();
        Iterator iterator = c_188B1C.field614.field273().iterator();
        String string = RelationManagerImpl.field348();
        block0: while (true) {
            Iterator iterator2 = iterator;
            do {
                if (!iterator2.hasNext()) break block0;
                iterator2 = iterator;
            } while (string != null);
            PlayerRelation playerRelation = (PlayerRelation)iterator2.next();
            if (playerRelation.state() != PlayerRelation$State.FRIEND) continue;
            arrayList.add(playerRelation);
            if (string != null) break;
        }
        return arrayList;
    }

    @Override
    public void removeFriend(String object) {
        long l = b ^ 0x1616DA0BF7FFL;
        RelationManagerImpl c_188B1C = object2;
        Object object2 = object;
        object = c_188B1C;
        ((RelationManagerImpl)object).field614.field273().removeIf(arg_0 -> RelationManagerImpl.lambda$removeFriend$0((String)object2, arg_0));
        ResizeableWindowImpl7.invoke106.field629();
    }

    @Override
    public void removeEnemy(String object) {
        long l = b ^ 0x209038549AFBL;
        RelationManagerImpl c_188B1C = object2;
        Object object2 = object;
        object = c_188B1C;
        ((RelationManagerImpl)object).field614.field273().removeIf(arg_0 -> RelationManagerImpl.lambda$removeEnemy$1((String)object2, arg_0));
        ResizeableWindowImpl7.invoke106.field629();
    }

    public void string96(String object, String string) {
        long l = b ^ 0x13B94C07AA67L;
        RelationManagerImpl c_188B1C = object2;
        Object object2 = object;
        Object object3 = object = c_188B1C;
        ((RelationManagerImpl)object3).removeFriend((String)object2);
        ((RelationManagerImpl)object3).field614.field273().add(new PlayerRelation((String)object2, string, PlayerRelation$State.ENEMY));
        ResizeableWindowImpl7.invoke106.field629();
    }

    @Override
    public List<PlayerRelation> getEnemies() {
        long l = b ^ 0x7B0597DB744FL;
        RelationManagerImpl c_188B1C = iterator;
        ArrayList<PlayerRelation> arrayList = new ArrayList<PlayerRelation>();
        Iterator iterator = c_188B1C.field614.field273().iterator();
        String string = RelationManagerImpl.field348();
        block0: while (true) {
            Iterator iterator2 = iterator;
            do {
                if (!iterator2.hasNext()) break block0;
                iterator2 = iterator;
            } while (string != null);
            PlayerRelation playerRelation = (PlayerRelation)iterator2.next();
            if (playerRelation.state() != PlayerRelation$State.ENEMY) continue;
            arrayList.add(playerRelation);
            if (string != null) break;
        }
        return arrayList;
    }

    @Override
    public boolean isEnemy(String string) {
        block5: {
            Object object;
            long l = b ^ 0x74974AA7C160L;
            RelationManagerImpl c_188B1C = iterator;
            Iterator iterator = c_188B1C.field614.field273().iterator();
            String string2 = RelationManagerImpl.field348();
            block2: while (true) {
                if (!iterator.hasNext()) break block5;
                object = iterator.next();
                do {
                    PlayerRelation playerRelation = (PlayerRelation)object;
                    if (!playerRelation.username().equalsIgnoreCase(string)) continue block2;
                    object = playerRelation.state();
                } while (string2 != null);
                break;
            }
            try {
                if (object == PlayerRelation$State.ENEMY) {
                    return (5 >> 2) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw RelationManagerImpl.a(class_1512);
            }
            return false;
        }
        return false;
    }

    public void invoke82(String object, String string) {
        long l = b ^ 0x7B13461C90DDL;
        RelationManagerImpl c_188B1C = object2;
        Object object2 = object;
        object = c_188B1C;
        String string2 = RelationManagerImpl.field348();
        Object object3 = object;
        ((RelationManagerImpl)object3).removeEnemy((String)object2);
        ((RelationManagerImpl)object3).field614.field273().add(new PlayerRelation((String)object2, string, PlayerRelation$State.FRIEND));
        ResizeableWindowImpl7.invoke106.field629();
        String string3 = string2;
        try {
            if (!Setting.string87()) {
                RelationManagerImpl.field533("maRbl");
            }
        }
        catch (class_151 class_1512) {
            throw RelationManagerImpl.a(class_1512);
        }
    }

    public void w(PlayerRelation$State object) {
        long l = b ^ 0x7DC274241172L;
        RelationManagerImpl c_188B1C = object2;
        Object object2 = object;
        object = c_188B1C;
        ((RelationManagerImpl)object).field614.field273().removeIf(arg_0 -> RelationManagerImpl.lambda$clear$2((PlayerRelation$State)((Object)object2), arg_0));
        ResizeableWindowImpl7.invoke106.field629();
    }

    @Override
    public void addFriend(String object) {
        long l = b ^ 0x7208BC71C356L;
        RelationManagerImpl c_188B1C = object2;
        Object object2 = object;
        object = c_188B1C;
        Object object3 = object2;
        ((RelationManagerImpl)object).invoke82((String)object3, (String)object3);
    }

    @Override
    public void addEnemy(String object) {
        long l = b ^ 0x478FDA8E0EDDL;
        RelationManagerImpl c_188B1C = object2;
        Object object2 = object;
        object = c_188B1C;
        Object object3 = object2;
        ((RelationManagerImpl)object).string96((String)object3, (String)object3);
    }

    public RelationManagerImpl() {
        long l = b ^ 0x4B36FA2D3B34L;
        RelationManagerImpl c_188B1C = this;
        c_188B1C.field614 = new Rusherhack$15();
        RelationManagerImpl c_188B1C2 = this;
        RusherhackImpl49.field381.invoke69().registerConfig(c_188B1C2.field614, (ISerializable<?>)((Object)((Configuration)((Object)((ISerializable)c_188B1C2.field614)))));
    }

    @Override
    public boolean isFriend(String string) {
        block5: {
            Object object;
            long l = b ^ 0x690AAEB4AC00L;
            RelationManagerImpl c_188B1C = iterator;
            Iterator iterator = c_188B1C.field614.field273().iterator();
            String string2 = RelationManagerImpl.field348();
            block2: while (true) {
                if (!iterator.hasNext()) break block5;
                object = iterator.next();
                do {
                    PlayerRelation playerRelation = (PlayerRelation)object;
                    if (!playerRelation.username().equalsIgnoreCase(string)) continue block2;
                    object = playerRelation.state();
                } while (string2 != null);
                break;
            }
            try {
                if (object == PlayerRelation$State.FRIEND) {
                    return (4 ^ 5) != 0;
                }
            }
            catch (class_151 class_1512) {
                throw RelationManagerImpl.a(class_1512);
            }
            return false;
        }
        return false;
    }

    private static /* synthetic */ boolean lambda$removeEnemy$1(String object, PlayerRelation object2) {
        long l = b ^ 0x7D7D9769E833L;
        String string = object;
        object = object2;
        object2 = string;
        return ((PlayerRelation)object).username().equalsIgnoreCase((String)object2);
    }

    public static void field533(String string) {
        method11 = string;
    }

    public static String field348() {
        return method11;
    }

    static {
        b = RusherhackImpl47.a(-3011900504692020353L, -8430792489829501398L, MethodHandles.lookup().lookupClass()).a(165045677110137L);
        long l = b ^ 0x5067E6F19213L;
        e = new Object[44];
        f = new String[44];
        RelationManagerImpl.b();
        if (RelationManagerImpl.field348() != null) {
            RelationManagerImpl.field533("oSBGxc");
        }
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
        Object object = e[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 51;
            case 1 -> 42;
            case 2 -> 21;
            case 3 -> 3;
            case 4 -> 59;
            case 5 -> 35;
            case 6 -> 19;
            case 7 -> 16;
            case 8 -> 61;
            case 9 -> 14;
            case 10 -> 50;
            case 11 -> 9;
            case 12 -> 52;
            case 13 -> 29;
            case 14 -> 54;
            case 15 -> 7;
            case 16 -> 6;
            case 17 -> 22;
            case 18 -> 17;
            case 19 -> 12;
            case 20 -> 39;
            case 21 -> 25;
            case 22 -> 41;
            case 23 -> 28;
            case 24 -> 48;
            case 25 -> 23;
            case 26 -> 45;
            case 27 -> 5;
            case 28 -> 60;
            case 29 -> 62;
            case 30 -> 10;
            case 31 -> 8;
            case 32 -> 13;
            case 33 -> 1;
            case 34 -> 46;
            case 35 -> 34;
            case 36 -> 55;
            case 37 -> 26;
            case 38 -> 24;
            case 39 -> 0;
            case 40 -> 63;
            case 41 -> 27;
            case 42 -> 47;
            case 43 -> 11;
            case 44 -> 15;
            case 45 -> 30;
            case 46 -> 58;
            case 47 -> 20;
            case 48 -> 57;
            case 49 -> 2;
            case 50 -> 44;
            case 51 -> 37;
            case 52 -> 53;
            case 53 -> 33;
            case 54 -> 4;
            case 55 -> 56;
            case 56 -> 32;
            case 57 -> 18;
            case 58 -> 31;
            case 59 -> 43;
            case 60 -> 49;
            case 61 -> 40;
            case 62 -> 38;
            default -> 36;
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
        RelationManagerImpl.f[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = e;
        e[0] = "\u001d>\u007f2b&\u0001$}nx2\u0011'6\u007f|:\u0017\"l2y>\u0002 6\u02ff";
        objectArray[1] = Void.TYPE;
        RelationManagerImpl.f[1] = "java/lang/Void";
        objectArray[2] = "V\u0005\u0002q+\tH\r\u0018>I\u0015O\u0010";
        objectArray[3] = "y\u0006%\u00005}r\t4OTsy\u00020\u0015";
        objectArray[4] = Boolean.TYPE;
        RelationManagerImpl.f[4] = "java/lang/Boolean";
        objectArray[5] = "z8\u0019c\u0012hf\"\u001b?\b|v!P.\ftp$\nc\u0001m|d\u000b9\tqfd\u0011/\nxv>\rc0qt3\u001b?2xy+\n$\u000fs1\u0019\n,\u0014x";
        objectArray[6] = "y!1zf$e;3&|0u8x7x8s=\"z}<f?x\u02d4";
        objectArray[7] = "K.uy>\u0002W4w%$\u0016G7<4 \u001eA2fy%\u001aT0<\u01eb";
        objectArray[8] = "w\u0019nJ;\u001c|\u0016\u007f\u0005F\u0004o\u0011vL";
        objectArray[9] = "a5J7H\u0017}/HkR\u0003m,\u0003zV\u000bk)Y7S\u000f~+\u0003\u03a6";
        objectArray[10] = "*^6\fP\u000f6D4PJ\u001b&G\u007fAN\u0013 B%\f\u047d";
        objectArray[11] = "\u0014$\u0006L\"\\\b>\u0004\u00108H\u0018=O\u0001<@\u001e8\u0015L9D\u000b:O\u0099";
        objectArray[12] = "]\bW09\u001eA\u0012Ul#\nQ\u0011\u001e}'\u0002W\u0014D0*\u001b[TSq%\r[\u001d\u001e]$\u0005T\u0013Wk9\nF\u0013_p";
        objectArray[13] = "_\u0018,8q\tC\u0002.dk\u001dS\u0001eul\u000eUD8sq\u0015Q\u0006\"lfRy9.dj\u001d\\\u00031wa\u0010U";
        objectArray[14] = "nV\u0014Cd\u0004p^\u000e\f,\u0004jT\u0016K%\u001f*g\u0010G.\u0018gV\u0016G";
        objectArray[15] = ".(_\u0004.\u000b22]X4\u001f\"1\u0016I0\u0017$4L\u0004=\u000e(tM^5\u00122tWH6\u001b\".K\u0004\f\u0012 #]X\u000e\u001b-;LC3\u0010";
        objectArray[16] = "o[4\u000e0NqS.AWO`H#\u001bqI";
        objectArray[17] = "\u0011|<'\u0013k\u0011|+{\u001fd\u000b7+e\u001fq\fFy<O";
        objectArray[18] = "*\u000bv<dN6\u0011t`~Z&\u0012?qyI WbwbO,\u0017v<E^1\rx|q";
        objectArray[19] = "2@\u00161\r\u001cf\u0019B1`\u001d NWl\t\u00056#\u00133]\u001b6\u0018Qq\t\u0000[";
        objectArray[20] = ":!@{^\u0005;=L8os[\u0019p\u0003#=:!@{^\u0005;=L8";
        objectArray[21] = "9(\u0017|ty84\u001b?E\fD\u001c/\u0013Ez{,Ts}{g \u0017";
        objectArray[22] = "\u007f`*\u0018z\f=\"~\u0003\u0017Z8$~\u0007lv.?p\u0019z|(\"zc)\u000e|\"zXkL(9\u0017X/\b{>h\u001bs\u0007,Y";
        objectArray[23] = "X(t\u0016/g\u000f*v\n@=_gvsz0R,q\t*e[{\n";
        objectArray[24] = "{?\u0018&vttsGh\r\u02abD=V&|eu\u007fI:m\u000f";
        objectArray[25] = "OcA\u001f]Q\u000ebE]!\u04f6r7@^ZRIu\u0002\nA?\tb\u0003[@B\rkIc";
        objectArray[26] = "$|:-M\u001c|8xw7\u0013aj2!K\u0015g\u0007\"wI\u0017r;uuK\u000b\u001d";
        objectArray[27] = "h\u001b\u000b9\u001a\u0013<B_9w\u0014}\u0011LowTx\u0005\u000e3OUd\tM\u0002";
        objectArray[28] = "K]!\u001blk\n\\%Y\u0010lv]g\fouJFi\u001cr\u0005\u001cIr\u0018`9\u0007Gb\u0005\u0010";
        objectArray[29] = "K\u0001kI+*\u001c\u0003iUDvHESA4j!\u0005-\u0013~q^Fq\u001c)\u0016";
        objectArray[30] = "\u000fmS\fH0NlWN4\u03c429RMO3\t{\u0010\u0019T^";
        objectArray[31] = "<\u001aNDb^5M\r\u007f\u0563,%O\tG\u007fQ!FC\u007f";
        objectArray[32] = "^&x-'\\\u0006b:w]H\n8m60s\t];56B\b!m4dLgf2wgU\u0018%nx02";
        objectArray[33] = "w\u001c0QJS/Xr\u000b0T\"\u000bB\u000e[]u\u001c8^\u000eT\"gy\f\u000f\u0007)\u0018:P\u0000PN";
        objectArray[34] = "\u0015zv\u001b:v\u00008i@E\u03cd~;.\u001d\u007fq\u0001xr\u0012(\u0016";
        objectArray[35] = "\u0012\na#WSS\u000bea+\u03cc/^`bPP\u0014\u001c\"6K=\u0011Yd$F\u0006S\u001b0?+FD\u001aa>VBMPY";
        objectArray[36] = "w\u000b\u0014As\u000b9W_@\u001c\u0229KWTYy\r%\u000f\u0010\u001b#w";
        objectArray[37] = "rg?=\u000bu3f;\u007fwa\"h`?\u001aU5lj'\u001b\u001bq4::\u001a 3vn!w`$w? \nd-=\u0007";
        objectArray[38] = "\u001fDq>!#\u0016\u00132\u0005\u04f5Q\u001fDq>!#\u0016\u00132";
        objectArray[39] = "pznL\u0004\u001d1{j\u000ex\u0475M.o\r\u0003\u001evl-Y\u0018ss)kK\u0015H1k?Px\b&jnQ\u0005\f/ V";
        objectArray[40] = "Dl!1\u00114\u0005m%sm \u0014c~3\u0000\u0017\u001fk|<md@;b V&\u0002oyM\u00161\u0003>x0\u00128I\u0006";
        objectArray[41] = "ofW^v\u0004.gS\u001c\n\u0530R2\u0001Nw\t8m\u0016K3";
        objectArray[42] = ")+P%Yr&g\u000fk\"\u03c1\u0016)Sd]rm&\u001f;\u0013";
        Object[] objectArray2 = objectArray;
        objectArray[43] = "B\u0018@6R3\u0000\u0007\\'8x\u0010\u0007^<Do\u0007#X!Vc\u0012h\u000f,[9\u0016\u000fV$^s}YX,V:\u0010\u0001O+G\u0002\u0006\u0003E\u007fY\u007f\u0002\n\u000fG";
    }

    private static Class f(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = RelationManagerImpl.e(l, l2);
            object = e[n];
            try {
                if (!(object instanceof String)) break block2;
                RelationManagerImpl.e[n] = clazz = Class.forName(f[n]);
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
        Field field = RelationManagerImpl.c(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = RelationManagerImpl.d(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field g(long l, long l2) {
        int n = RelationManagerImpl.e(l, l2);
        Object object = e[n];
        if (object instanceof String) {
            String string = f[n];
            int n2 = string.indexOf(8);
            Class clazz = RelationManagerImpl.f(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = RelationManagerImpl.f(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = RelationManagerImpl.c(clazz3, string2, clazz2)) != null) {
                    RelationManagerImpl.e[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = RelationManagerImpl.d(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        RelationManagerImpl.e[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = RelationManagerImpl.f(238313692286869L, 0L);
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
        Method method = RelationManagerImpl.c(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = RelationManagerImpl.d(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method h(long l, long l2) {
        int n = RelationManagerImpl.e(l, l2);
        Object object = e[n];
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
                clazz3 = RelationManagerImpl.f(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = RelationManagerImpl.f(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = RelationManagerImpl.c(clazz, string, clazz2, n2, classArray2)) != null) {
                        RelationManagerImpl.e[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = RelationManagerImpl.f(238313692286869L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = RelationManagerImpl.d(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        RelationManagerImpl.e[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = RelationManagerImpl.f(238313692286869L, 0L);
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
            if (c == '\u00ea' || c == 'w' || c == '\u00ed' || c == 'H') {
                field = RelationManagerImpl.g(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == '\u00ea' ? lookup.findGetter(clazz, string2, clazz2) : (c == 'w' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00ed' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = RelationManagerImpl.h(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == 'u' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == '\u00ec' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = RelationManagerImpl.b(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite b(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle0().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/RelationManagerImpl" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(RelationManagerImpl.class, "b", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
    // zkm-decryptor-overload
    static <T> T b(Object... args) { return null; }
}

