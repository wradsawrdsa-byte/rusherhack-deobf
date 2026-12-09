/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.io.File;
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
import net.minecraft.class_1297;
import net.minecraft.class_1492;
import net.minecraft.class_1495;
import net.minecraft.class_1501;
import net.minecraft.class_151;
import net.minecraft.class_2586;
import net.minecraft.class_2587;
import net.minecraft.class_2595;
import net.minecraft.class_2601;
import net.minecraft.class_2611;
import net.minecraft.class_2614;
import net.minecraft.class_2627;
import net.minecraft.class_2631;
import net.minecraft.class_2636;
import net.minecraft.class_2640;
import org.rusherhack.client.api.events.client.EventUpdate;
import org.rusherhack.client.api.events.world.EventChunk$Load;
import org.rusherhack.client.api.feature.module.ModuleCategory;
import org.rusherhack.client.api.feature.module.ToggleableModule;
import org.rusherhack.client.impl.RusherhackImpl47;
import org.rusherhack.core.event.subscribe.Subscribe;
import org.rusherhack.core.setting.BooleanSetting;
import org.rusherhack.core.setting.NumberSetting;
import org.rusherhack.core.setting.Setting;
import org.rusherhack.core.utils.Timer;
import org.rusherhack.local.LocalAccess;

public final class Debug
extends ToggleableModule {
    private final NumberSetting<Integer> string161;
    private final BooleanSetting field93;
    private final NumberSetting<Integer> field90;
    private final Timer field60;
    private static final File method29;
    private final BooleanSetting field505;
    private boolean method57;
    private final NumberSetting<Integer> invoke125;
    private static final File field465;
    private final BooleanSetting field485;
    private final Timer string30;
    private final BooleanSetting field129;
    private final NumberSetting<Integer> field533;
    private final NumberSetting<Integer> field44;
    private final NumberSetting<Integer> z;
    private final NumberSetting<Integer> field637;
    private final BooleanSetting decode7;
    private final BooleanSetting field346;
    private final NumberSetting<Integer> c;
    private final NumberSetting<Integer> field366;
    private final BooleanSetting string98;
    private final BooleanSetting field399;
    private static final long a;
    private static final String[] b;
    private static final String[] e;
    private static final Map f;
    private static final long[] g;
    private static final Integer[] i;
    private static final Map j;
    private static final Object[] k;
    private static final String[] l;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Subscribe
    private void field188(EventUpdate object) {
        block5: {
            Object object2;
            long l;
            block4: {
                l = a ^ 0x32BE5D6E9309L;
                CallSite callSite = Debug.e("r", (long)6997753394743040290L, (long)l);
                Debug module_1D623E = object3;
                Object object3 = object;
                object = module_1D623E;
                try {
                    try {
                        object2 = object;
                        if (callSite == null) break block4;
                        if (Debug.e("i", (Object)object2, (long)6997731049695183143L, (long)l) == false) break block5;
                    }
                    catch (class_151 class_1512) {
                        throw Debug.e("r", (Object)class_1512, (long)6997130995562680529L, (long)l);
                    }
                    Debug.e("\u00c4", (Object)Debug.e("i", (Object)Debug.e("\u00e9", (long)6996762510666479811L, (long)l), (long)6994323502105069067L, (long)l), (Object)Debug.e("\u00e9", (long)6997960197201661828L, (long)l), (float)1.0f, (float)1.0f, (long)6996212949341768140L, (long)l);
                    object2 = object;
                }
                catch (class_151 class_1513) {
                    throw Debug.e("r", (Object)class_1513, (long)6997130995562680529L, (long)l);
                }
            }
            Debug.e("\u00e7", (Object)object2, (2 & 5) != 0, (long)6997731049695183143L, (long)l);
        }
    }

    @Subscribe
    private void invoke110(EventChunk$Load eventChunk$Load) {
        Debug module_1D623E;
        long l;
        block222: {
            Debug module_1D623E2;
            block223: {
                Object object;
                int n;
                block220: {
                    CallSite callSite;
                    block221: {
                        int n2;
                        block218: {
                            block219: {
                                int n3;
                                block216: {
                                    block217: {
                                        int n4;
                                        block214: {
                                            block215: {
                                                int n5;
                                                block212: {
                                                    block213: {
                                                        int n6;
                                                        block210: {
                                                            block211: {
                                                                int n7;
                                                                block208: {
                                                                    block209: {
                                                                        int n8;
                                                                        block206: {
                                                                            block207: {
                                                                                int n9;
                                                                                block204: {
                                                                                    block205: {
                                                                                        block202: {
                                                                                            int n10;
                                                                                            block203: {
                                                                                                block197: {
                                                                                                    Object object2;
                                                                                                    Object object3;
                                                                                                    block177: {
                                                                                                        Object object4;
                                                                                                        block175: {
                                                                                                            block176: {
                                                                                                                l = a ^ 0x692D454179B7L;
                                                                                                                callSite = Debug.e("r", (long)-8384761117525757028L, (long)l);
                                                                                                                module_1D623E2 = class_25864;
                                                                                                                try {
                                                                                                                    object4 = Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8385555225944001928L, (long)l), (double)1000.0, (long)-8383420047500430616L, (long)l);
                                                                                                                    if (callSite == null) break block175;
                                                                                                                    if (object4 != false) break block176;
                                                                                                                }
                                                                                                                catch (class_151 class_1512) {
                                                                                                                    throw Debug.e("r", (Object)class_1512, (long)-8384411668954973585L, (long)l);
                                                                                                                }
                                                                                                                return;
                                                                                                            }
                                                                                                            object4 = false;
                                                                                                        }
                                                                                                        object3 = object4;
                                                                                                        n10 = 3 & 4;
                                                                                                        n9 = 2 & 5;
                                                                                                        n8 = 2 & 5;
                                                                                                        n7 = 2 & 5;
                                                                                                        n6 = 3 >> 2;
                                                                                                        n5 = 3 >> 2;
                                                                                                        n4 = 3 ^ 3;
                                                                                                        n3 = 2 & 5;
                                                                                                        CallSite callSite2 = Debug.e("\u00c4", (Object)Debug.e("r", (2 & 5) != 0, (long)-8381452938815895781L, (long)l), (long)-8383037399702161285L, (long)l);
                                                                                                        block158: while (true) {
                                                                                                            CallSite callSite3 = callSite2;
                                                                                                            while (Debug.e("\u00c4", (Object)callSite3, (long)-8385271654248774677L, (long)l) != false) {
                                                                                                                Object object5;
                                                                                                                block196: {
                                                                                                                    block194: {
                                                                                                                        block195: {
                                                                                                                            block192: {
                                                                                                                                block193: {
                                                                                                                                    block190: {
                                                                                                                                        block191: {
                                                                                                                                            block188: {
                                                                                                                                                block189: {
                                                                                                                                                    block184: {
                                                                                                                                                        block185: {
                                                                                                                                                            block187: {
                                                                                                                                                                CallSite callSite4;
                                                                                                                                                                block186: {
                                                                                                                                                                    block182: {
                                                                                                                                                                        block183: {
                                                                                                                                                                            block180: {
                                                                                                                                                                                block181: {
                                                                                                                                                                                    block178: {
                                                                                                                                                                                        block179: {
                                                                                                                                                                                            class_2586 class_25864 = (class_2586)((Object)Debug.e("\u00c4", (Object)callSite2, (long)-8381313258921946156L, (long)l));
                                                                                                                                                                                            try {
                                                                                                                                                                                                try {
                                                                                                                                                                                                    try {
                                                                                                                                                                                                        try {
                                                                                                                                                                                                            object2 = Debug.e("\u00c4", (Object)((Boolean)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8383743925344354647L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8383166782514874082L, (long)l);
                                                                                                                                                                                                            if (callSite == null) break block177;
                                                                                                                                                                                                            if (callSite == null) break block178;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        catch (class_151 class_1513) {
                                                                                                                                                                                                            throw Debug.e("r", (Object)class_1513, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if (object2 == 0) break block179;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    catch (class_151 class_1514) {
                                                                                                                                                                                                        throw Debug.e("r", (Object)class_1514, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                                    }
                                                                                                                                                                                                    object5 = class_25864 instanceof class_2587;
                                                                                                                                                                                                    if (callSite == null) break block178;
                                                                                                                                                                                                }
                                                                                                                                                                                                catch (class_151 class_1515) {
                                                                                                                                                                                                    throw Debug.e("r", (Object)class_1515, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                                }
                                                                                                                                                                                                if (object5) {
                                                                                                                                                                                                }
                                                                                                                                                                                                break block179;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (class_151 class_1516) {
                                                                                                                                                                                                throw Debug.e("r", (Object)class_1516, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                            }
                                                                                                                                                                                            object3 = 4 ^ 5;
                                                                                                                                                                                        }
                                                                                                                                                                                        object5 = Debug.e("\u00c4", (Object)((Boolean)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8379634906056103970L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8383166782514874082L, (long)l);
                                                                                                                                                                                    }
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            try {
                                                                                                                                                                                                if (callSite == null) break block180;
                                                                                                                                                                                                if (!object5) break block181;
                                                                                                                                                                                            }
                                                                                                                                                                                            catch (class_151 class_1517) {
                                                                                                                                                                                                throw Debug.e("r", (Object)class_1517, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                            }
                                                                                                                                                                                            object5 = class_25864 instanceof class_2640;
                                                                                                                                                                                            if (callSite == null) break block180;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (class_151 class_1518) {
                                                                                                                                                                                            throw Debug.e("r", (Object)class_1518, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                        }
                                                                                                                                                                                        if (!object5) break block181;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (class_151 class_1519) {
                                                                                                                                                                                        throw Debug.e("r", (Object)class_1519, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                    }
                                                                                                                                                                                    int unused0 = 3 & 5;
                                                                                                                                                                                }
                                                                                                                                                                                object5 = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8379236758915705037L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                                                                                                                                            }
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        if (callSite == null) break block182;
                                                                                                                                                                                        if (!object5) break block183;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (class_151 class_15110) {
                                                                                                                                                                                        throw Debug.e("r", (Object)class_15110, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                    }
                                                                                                                                                                                    object5 = class_25864 instanceof class_2627;
                                                                                                                                                                                    if (callSite == null) break block182;
                                                                                                                                                                                }
                                                                                                                                                                                catch (class_151 class_15111) {
                                                                                                                                                                                    throw Debug.e("r", (Object)class_15111, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                }
                                                                                                                                                                                if (!object5) break block183;
                                                                                                                                                                            }
                                                                                                                                                                            catch (class_151 class_15112) {
                                                                                                                                                                                throw Debug.e("r", (Object)class_15112, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                            }
                                                                                                                                                                            ++n9;
                                                                                                                                                                        }
                                                                                                                                                                        object5 = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8382620517527893914L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                                                                                                                                    }
                                                                                                                                                                    try {
                                                                                                                                                                        try {
                                                                                                                                                                            try {
                                                                                                                                                                                try {
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            if (callSite == null) break block184;
                                                                                                                                                                                            if (!object5) break block185;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (class_151 class_15113) {
                                                                                                                                                                                            throw Debug.e("r", (Object)class_15113, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                        }
                                                                                                                                                                                        object5 = class_25864 instanceof class_2595;
                                                                                                                                                                                        if (callSite == null) break block184;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (class_151 class_15114) {
                                                                                                                                                                                        throw Debug.e("r", (Object)class_15114, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                    }
                                                                                                                                                                                    if (!object5) break block185;
                                                                                                                                                                                }
                                                                                                                                                                                catch (class_151 class_15115) {
                                                                                                                                                                                    throw Debug.e("r", (Object)class_15115, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                                }
                                                                                                                                                                                callSite4 = Debug.e("\u00c4", (Object)((Boolean)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8382214636706246185L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8383166782514874082L, (long)l);
                                                                                                                                                                                if (callSite == null) break block186;
                                                                                                                                                                            }
                                                                                                                                                                            catch (class_151 class_15116) {
                                                                                                                                                                                throw Debug.e("r", (Object)class_15116, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                            }
                                                                                                                                                                            if (callSite4 != false) {
                                                                                                                                                                            }
                                                                                                                                                                            break block187;
                                                                                                                                                                        }
                                                                                                                                                                        catch (class_151 class_15117) {
                                                                                                                                                                            throw Debug.e("r", (Object)class_15117, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                        }
                                                                                                                                                                        callSite4 = Debug.e("\u00c4", (Object)Debug.e("\u00c4", (Object)Debug.e("\u00c4", (Object)Debug.e("r", (3 ^ 3) != 0, (long)-8381452938815895781L, (long)l), (long)-8382282548953033827L, (long)l), class_25862 -> class_25862 instanceof class_2636, (long)-8385103134047818198L, (long)l), class_25863 -> {
                                                                                                                                                                            Object object;
                                                                                                                                                                            block5: {
                                                                                                                                                                                Object object2;
                                                                                                                                                                                block6: {
                                                                                                                                                                                    long l = a ^ 0x58DE8E202A34L;
                                                                                                                                                                                    CallSite callSite = Debug.e("r", (long)-2873180272461881313L, (long)l);
                                                                                                                                                                                    class_2586 class_25864 = class_25864;
                                                                                                                                                                                    class_25864 = class_25863;
                                                                                                                                                                                    class_25863 = class_25864;
                                                                                                                                                                                    try {
                                                                                                                                                                                        try {
                                                                                                                                                                                            object = Debug.e("\u00c4", (Object)Debug.e("\u00c4", (Object)class_25864, (long)-2871479865147668984L, (long)l), (Object)Debug.e("\u00c4", (Object)class_25863, (long)-2871479865147668984L, (long)l), (long)-2871678663167056778L, (long)l);
                                                                                                                                                                                            object2 = 10;
                                                                                                                                                                                            if (callSite == null) break block5;
                                                                                                                                                                                            if (object < object2) {
                                                                                                                                                                                            }
                                                                                                                                                                                            break block6;
                                                                                                                                                                                        }
                                                                                                                                                                                        catch (class_151 class_1512) {
                                                                                                                                                                                            throw Debug.e("r", (Object)class_1512, (long)-2871141580705814036L, (long)l);
                                                                                                                                                                                        }
                                                                                                                                                                                        return (2 ^ 3) != 0;
                                                                                                                                                                                    }
                                                                                                                                                                                    catch (class_151 class_1513) {
                                                                                                                                                                                        throw Debug.e("r", (Object)class_1513, (long)-2871141580705814036L, (long)l);
                                                                                                                                                                                    }
                                                                                                                                                                                }
                                                                                                                                                                                object = false;
                                                                                                                                                                                object2 = true;
                                                                                                                                                                            }
                                                                                                                                                                            return (boolean)object;
                                                                                                                                                                        }, (long)-8384449067030073420L, (long)l);
                                                                                                                                                                    }
                                                                                                                                                                    catch (class_151 class_15118) {
                                                                                                                                                                        throw Debug.e("r", (Object)class_15118, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                try {
                                                                                                                                                                    if (callSite4 != false) {
                                                                                                                                                                        callSite3 = callSite2;
                                                                                                                                                                        continue;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                catch (class_151 class_15119) {
                                                                                                                                                                    throw Debug.e("r", (Object)class_15119, (long)-8384411668954973585L, (long)l);
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                            ++n8;
                                                                                                                                                        }
                                                                                                                                                        object5 = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8382351075726642286L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                                                                                                                    }
                                                                                                                                                    try {
                                                                                                                                                        try {
                                                                                                                                                            try {
                                                                                                                                                                if (callSite == null) break block188;
                                                                                                                                                                if (!object5) break block189;
                                                                                                                                                            }
                                                                                                                                                            catch (class_151 class_15120) {
                                                                                                                                                                throw Debug.e("r", (Object)class_15120, (long)-8384411668954973585L, (long)l);
                                                                                                                                                            }
                                                                                                                                                            object5 = class_25864 instanceof class_2611;
                                                                                                                                                            if (callSite == null) break block188;
                                                                                                                                                        }
                                                                                                                                                        catch (class_151 class_15121) {
                                                                                                                                                            throw Debug.e("r", (Object)class_15121, (long)-8384411668954973585L, (long)l);
                                                                                                                                                        }
                                                                                                                                                        if (!object5) break block189;
                                                                                                                                                    }
                                                                                                                                                    catch (class_151 class_15122) {
                                                                                                                                                        throw Debug.e("r", (Object)class_15122, (long)-8384411668954973585L, (long)l);
                                                                                                                                                    }
                                                                                                                                                    ++n7;
                                                                                                                                                }
                                                                                                                                                object5 = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8385059790163667160L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                                                                                                            }
                                                                                                                                            try {
                                                                                                                                                try {
                                                                                                                                                    try {
                                                                                                                                                        if (callSite == null) break block190;
                                                                                                                                                        if (!object5) break block191;
                                                                                                                                                    }
                                                                                                                                                    catch (class_151 class_15123) {
                                                                                                                                                        throw Debug.e("r", (Object)class_15123, (long)-8384411668954973585L, (long)l);
                                                                                                                                                    }
                                                                                                                                                    object5 = class_25864 instanceof class_2631;
                                                                                                                                                    if (callSite == null) break block190;
                                                                                                                                                }
                                                                                                                                                catch (class_151 class_15124) {
                                                                                                                                                    throw Debug.e("r", (Object)class_15124, (long)-8384411668954973585L, (long)l);
                                                                                                                                                }
                                                                                                                                                if (!object5) break block191;
                                                                                                                                            }
                                                                                                                                            catch (class_151 class_15125) {
                                                                                                                                                throw Debug.e("r", (Object)class_15125, (long)-8384411668954973585L, (long)l);
                                                                                                                                            }
                                                                                                                                            ++n6;
                                                                                                                                        }
                                                                                                                                        object5 = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8383270336409692947L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                                                                                                    }
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            try {
                                                                                                                                                if (callSite == null) break block192;
                                                                                                                                                if (!object5) break block193;
                                                                                                                                            }
                                                                                                                                            catch (class_151 class_15126) {
                                                                                                                                                throw Debug.e("r", (Object)class_15126, (long)-8384411668954973585L, (long)l);
                                                                                                                                            }
                                                                                                                                            object5 = class_25864 instanceof class_2636;
                                                                                                                                            if (callSite == null) break block192;
                                                                                                                                        }
                                                                                                                                        catch (class_151 class_15127) {
                                                                                                                                            throw Debug.e("r", (Object)class_15127, (long)-8384411668954973585L, (long)l);
                                                                                                                                        }
                                                                                                                                        if (!object5) break block193;
                                                                                                                                    }
                                                                                                                                    catch (class_151 class_15128) {
                                                                                                                                        throw Debug.e("r", (Object)class_15128, (long)-8384411668954973585L, (long)l);
                                                                                                                                    }
                                                                                                                                    ++n5;
                                                                                                                                }
                                                                                                                                object5 = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8384362382022456292L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        if (callSite == null) break block194;
                                                                                                                                        if (!object5) break block195;
                                                                                                                                    }
                                                                                                                                    catch (class_151 class_15129) {
                                                                                                                                        throw Debug.e("r", (Object)class_15129, (long)-8384411668954973585L, (long)l);
                                                                                                                                    }
                                                                                                                                    object5 = class_25864 instanceof class_2614;
                                                                                                                                    if (callSite == null) break block194;
                                                                                                                                }
                                                                                                                                catch (class_151 class_15130) {
                                                                                                                                    throw Debug.e("r", (Object)class_15130, (long)-8384411668954973585L, (long)l);
                                                                                                                                }
                                                                                                                                if (!object5) break block195;
                                                                                                                            }
                                                                                                                            catch (class_151 class_15131) {
                                                                                                                                throw Debug.e("r", (Object)class_15131, (long)-8384411668954973585L, (long)l);
                                                                                                                            }
                                                                                                                            ++n4;
                                                                                                                        }
                                                                                                                        object5 = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8381239329063607005L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        if (callSite == null) break block196;
                                                                                                                        if (!object5) continue block158;
                                                                                                                    }
                                                                                                                    catch (class_151 class_15132) {
                                                                                                                        throw Debug.e("r", (Object)class_15132, (long)-8384411668954973585L, (long)l);
                                                                                                                    }
                                                                                                                    object5 = class_25864 instanceof class_2601;
                                                                                                                }
                                                                                                                if (!object5) continue block158;
                                                                                                                ++n3;
                                                                                                                if (callSite == null) break block158;
                                                                                                                continue block158;
                                                                                                            }
                                                                                                            break;
                                                                                                        }
                                                                                                        object2 = 0;
                                                                                                    }
                                                                                                    n2 = object2;
                                                                                                    n = 2 & 5;
                                                                                                    CallSite callSite5 = Debug.e("\u00c4", (Object)Debug.e("r", (long)-8381658790200035412L, (long)l), (long)-8383037399702161285L, (long)l);
                                                                                                    block160: while (true) {
                                                                                                        CallSite callSite6 = callSite5;
                                                                                                        while (Debug.e("\u00c4", (Object)callSite6, (long)-8385271654248774677L, (long)l) != false) {
                                                                                                            Object object6;
                                                                                                            block200: {
                                                                                                                class_1297 class_12972;
                                                                                                                block201: {
                                                                                                                    block198: {
                                                                                                                        block199: {
                                                                                                                            class_12972 = (class_1297)((Object)Debug.e("\u00c4", (Object)callSite5, (long)-8381313258921946156L, (long)l));
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        try {
                                                                                                                                            object = class_12972 instanceof class_1495;
                                                                                                                                            if (callSite == null) break block197;
                                                                                                                                            if (callSite == null) break block198;
                                                                                                                                        }
                                                                                                                                        catch (class_151 class_15133) {
                                                                                                                                            throw Debug.e("r", (Object)class_15133, (long)-8384411668954973585L, (long)l);
                                                                                                                                        }
                                                                                                                                        if (object != false) break block199;
                                                                                                                                    }
                                                                                                                                    catch (class_151 class_15134) {
                                                                                                                                        throw Debug.e("r", (Object)class_15134, (long)-8384411668954973585L, (long)l);
                                                                                                                                    }
                                                                                                                                    object6 = class_12972 instanceof class_1501;
                                                                                                                                    if (callSite == null) break block198;
                                                                                                                                }
                                                                                                                                catch (class_151 class_15135) {
                                                                                                                                    throw Debug.e("r", (Object)class_15135, (long)-8384411668954973585L, (long)l);
                                                                                                                                }
                                                                                                                                if (!object6) continue block160;
                                                                                                                            }
                                                                                                                            catch (class_151 class_15136) {
                                                                                                                                throw Debug.e("r", (Object)class_15136, (long)-8384411668954973585L, (long)l);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        object6 = Debug.e("\u00c4", (Object)((Boolean)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8379072834756056826L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8383166782514874082L, (long)l);
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (callSite == null) break block200;
                                                                                                                                    if (!object6) break block201;
                                                                                                                                }
                                                                                                                                catch (class_151 class_15137) {
                                                                                                                                    throw Debug.e("r", (Object)class_15137, (long)-8384411668954973585L, (long)l);
                                                                                                                                }
                                                                                                                                object6 = Debug.e("\u00c4", (Object)((class_1492)class_12972), (long)-8379310454295102574L, (long)l);
                                                                                                                                if (callSite == null) break block200;
                                                                                                                            }
                                                                                                                            catch (class_151 class_15138) {
                                                                                                                                throw Debug.e("r", (Object)class_15138, (long)-8384411668954973585L, (long)l);
                                                                                                                            }
                                                                                                                            if (object6) break block201;
                                                                                                                        }
                                                                                                                        catch (class_151 class_15139) {
                                                                                                                            throw Debug.e("r", (Object)class_15139, (long)-8384411668954973585L, (long)l);
                                                                                                                        }
                                                                                                                        callSite6 = callSite5;
                                                                                                                        continue;
                                                                                                                    }
                                                                                                                    catch (class_151 class_15140) {
                                                                                                                        throw Debug.e("r", (Object)class_15140, (long)-8384411668954973585L, (long)l);
                                                                                                                    }
                                                                                                                }
                                                                                                                object6 = class_12972 instanceof class_1495;
                                                                                                            }
                                                                                                            try {
                                                                                                                if (object6) {
                                                                                                                    ++n2;
                                                                                                                    if (callSite != null) continue block160;
                                                                                                                }
                                                                                                            }
                                                                                                            catch (class_151 class_15141) {
                                                                                                                throw Debug.e("r", (Object)class_15141, (long)-8384411668954973585L, (long)l);
                                                                                                            }
                                                                                                            ++n;
                                                                                                            if (callSite == null) break block160;
                                                                                                            continue block160;
                                                                                                        }
                                                                                                        break;
                                                                                                    }
                                                                                                    object = object3;
                                                                                                }
                                                                                                try {
                                                                                                    try {
                                                                                                        if (callSite == null) break block202;
                                                                                                        if (object == false) break block203;
                                                                                                    }
                                                                                                    catch (class_151 class_15142) {
                                                                                                        throw Debug.e("r", (Object)class_15142, (long)-8384411668954973585L, (long)l);
                                                                                                    }
                                                                                                    Debug.e("\u00c4", (Object)module_1D623E2, (Object)Debug.e("r", (Object)Debug.c("f", (int)24817, (long)(0x1F3DA6B9C6B70BA9L ^ l)), (long)-8379503847597100110L, (long)l), (long)-8379213632800345594L, (long)l);
                                                                                                }
                                                                                                catch (class_151 class_15143) {
                                                                                                    throw Debug.e("r", (Object)class_15143, (long)-8384411668954973585L, (long)l);
                                                                                                }
                                                                                            }
                                                                                            object = n10;
                                                                                        }
                                                                                        try {
                                                                                            try {
                                                                                                if (callSite == null) break block204;
                                                                                                if (object == false) break block205;
                                                                                            }
                                                                                            catch (class_151 class_15144) {
                                                                                                throw Debug.e("r", (Object)class_15144, (long)-8384411668954973585L, (long)l);
                                                                                            }
                                                                                            Debug.e("\u00c4", (Object)module_1D623E2, (Object)Debug.e("r", (Object)Debug.c("f", (int)10127, (long)(0x612BE78FCB194CEDL ^ l)), (long)-8382992298474596793L, (long)l), (long)-8379213632800345594L, (long)l);
                                                                                        }
                                                                                        catch (class_151 class_15145) {
                                                                                            throw Debug.e("r", (Object)class_15145, (long)-8384411668954973585L, (long)l);
                                                                                        }
                                                                                    }
                                                                                    object = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8379236758915705037L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        try {
                                                                                            try {
                                                                                                if (callSite == null) break block206;
                                                                                                if (object <= 0) break block207;
                                                                                            }
                                                                                            catch (class_151 class_15146) {
                                                                                                throw Debug.e("r", (Object)class_15146, (long)-8384411668954973585L, (long)l);
                                                                                            }
                                                                                            object = n9;
                                                                                            if (callSite == null) break block206;
                                                                                        }
                                                                                        catch (class_151 class_15147) {
                                                                                            throw Debug.e("r", (Object)class_15147, (long)-8384411668954973585L, (long)l);
                                                                                        }
                                                                                        if (object >= Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8379236758915705037L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l)) {
                                                                                        }
                                                                                        break block207;
                                                                                    }
                                                                                    catch (class_151 class_15148) {
                                                                                        throw Debug.e("r", (Object)class_15148, (long)-8384411668954973585L, (long)l);
                                                                                    }
                                                                                    Object[] objectArray = new Object[3 & 5];
                                                                                    objectArray[3 ^ 3] = Debug.e("r", (int)n9, (long)-8379517193854003244L, (long)l);
                                                                                    Debug.e("\u00c4", (Object)module_1D623E2, (Object)Debug.e("r", (Object)Debug.e("r", (Object)Debug.c("f", (int)30922, (long)(0x73B03EF7421013B5L ^ l)), (long)-8379503847597100110L, (long)l), (Object)objectArray, (long)-8382177504406672319L, (long)l), (long)-8379213632800345594L, (long)l);
                                                                                }
                                                                                catch (class_151 class_15149) {
                                                                                    throw Debug.e("r", (Object)class_15149, (long)-8384411668954973585L, (long)l);
                                                                                }
                                                                            }
                                                                            object = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8382620517527893914L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                                        }
                                                                        try {
                                                                            try {
                                                                                try {
                                                                                    try {
                                                                                        if (callSite == null) break block208;
                                                                                        if (object <= 0) break block209;
                                                                                    }
                                                                                    catch (class_151 class_15150) {
                                                                                        throw Debug.e("r", (Object)class_15150, (long)-8384411668954973585L, (long)l);
                                                                                    }
                                                                                    object = n8;
                                                                                    if (callSite == null) break block208;
                                                                                }
                                                                                catch (class_151 class_15151) {
                                                                                    throw Debug.e("r", (Object)class_15151, (long)-8384411668954973585L, (long)l);
                                                                                }
                                                                                if (object >= Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8382620517527893914L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l)) {
                                                                                }
                                                                                break block209;
                                                                            }
                                                                            catch (class_151 class_15152) {
                                                                                throw Debug.e("r", (Object)class_15152, (long)-8384411668954973585L, (long)l);
                                                                            }
                                                                            Object[] objectArray = new Object[4 ^ 5];
                                                                            objectArray[3 >> 2] = Debug.e("r", (int)n8, (long)-8379517193854003244L, (long)l);
                                                                            Debug.e("\u00c4", (Object)module_1D623E2, (Object)Debug.e("r", (Object)Debug.e("r", (Object)Debug.c("f", (int)1744, (long)(0x1CF0F15FF5066DB3L ^ l)), (long)-8382992298474596793L, (long)l), (Object)objectArray, (long)-8382177504406672319L, (long)l), (long)-8379213632800345594L, (long)l);
                                                                        }
                                                                        catch (class_151 class_15153) {
                                                                            throw Debug.e("r", (Object)class_15153, (long)-8384411668954973585L, (long)l);
                                                                        }
                                                                    }
                                                                    object = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8382351075726642286L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                                }
                                                                try {
                                                                    try {
                                                                        try {
                                                                            try {
                                                                                if (callSite == null) break block210;
                                                                                if (object <= 0) break block211;
                                                                            }
                                                                            catch (class_151 class_15154) {
                                                                                throw Debug.e("r", (Object)class_15154, (long)-8384411668954973585L, (long)l);
                                                                            }
                                                                            object = n7;
                                                                            if (callSite == null) break block210;
                                                                        }
                                                                        catch (class_151 class_15155) {
                                                                            throw Debug.e("r", (Object)class_15155, (long)-8384411668954973585L, (long)l);
                                                                        }
                                                                        if (object >= Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8382351075726642286L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l)) {
                                                                        }
                                                                        break block211;
                                                                    }
                                                                    catch (class_151 class_15156) {
                                                                        throw Debug.e("r", (Object)class_15156, (long)-8384411668954973585L, (long)l);
                                                                    }
                                                                    Object[] objectArray = new Object[4 ^ 5];
                                                                    objectArray[3 >> 2] = Debug.e("r", (int)n7, (long)-8379517193854003244L, (long)l);
                                                                    Debug.e("\u00c4", (Object)module_1D623E2, (Object)Debug.e("r", (Object)Debug.e("r", (Object)Debug.c("f", (int)13449, (long)(0x2744EC0D6ECA5FE4L ^ l)), (long)-8379503847597100110L, (long)l), (Object)objectArray, (long)-8382177504406672319L, (long)l), (long)-8379213632800345594L, (long)l);
                                                                }
                                                                catch (class_151 class_15157) {
                                                                    throw Debug.e("r", (Object)class_15157, (long)-8384411668954973585L, (long)l);
                                                                }
                                                            }
                                                            object = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8385059790163667160L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                        }
                                                        try {
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (callSite == null) break block212;
                                                                        if (object <= 0) break block213;
                                                                    }
                                                                    catch (class_151 class_15158) {
                                                                        throw Debug.e("r", (Object)class_15158, (long)-8384411668954973585L, (long)l);
                                                                    }
                                                                    object = n6;
                                                                    if (callSite == null) break block212;
                                                                }
                                                                catch (class_151 class_15159) {
                                                                    throw Debug.e("r", (Object)class_15159, (long)-8384411668954973585L, (long)l);
                                                                }
                                                                if (object >= Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8385059790163667160L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l)) {
                                                                }
                                                                break block213;
                                                            }
                                                            catch (class_151 class_15160) {
                                                                throw Debug.e("r", (Object)class_15160, (long)-8384411668954973585L, (long)l);
                                                            }
                                                            Object[] objectArray = new Object[4 ^ 5];
                                                            objectArray[2 & 5] = Debug.e("r", (int)n6, (long)-8379517193854003244L, (long)l);
                                                            Debug.e("\u00c4", (Object)module_1D623E2, (Object)Debug.e("r", (Object)Debug.e("r", (Object)Debug.c("f", (int)31580, (long)(0x33222B9636B6902DL ^ l)), (long)-8382992298474596793L, (long)l), (Object)objectArray, (long)-8382177504406672319L, (long)l), (long)-8379213632800345594L, (long)l);
                                                        }
                                                        catch (class_151 class_15161) {
                                                            throw Debug.e("r", (Object)class_15161, (long)-8384411668954973585L, (long)l);
                                                        }
                                                    }
                                                    object = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8383270336409692947L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                                }
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                if (callSite == null) break block214;
                                                                if (object <= 0) break block215;
                                                            }
                                                            catch (class_151 class_15162) {
                                                                throw Debug.e("r", (Object)class_15162, (long)-8384411668954973585L, (long)l);
                                                            }
                                                            object = n5;
                                                            if (callSite == null) break block214;
                                                        }
                                                        catch (class_151 class_15163) {
                                                            throw Debug.e("r", (Object)class_15163, (long)-8384411668954973585L, (long)l);
                                                        }
                                                        if (object >= Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8383270336409692947L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l)) {
                                                        }
                                                        break block215;
                                                    }
                                                    catch (class_151 class_15164) {
                                                        throw Debug.e("r", (Object)class_15164, (long)-8384411668954973585L, (long)l);
                                                    }
                                                    Object[] objectArray = new Object[4 ^ 5];
                                                    objectArray[3 & 4] = Debug.e("r", (int)n5, (long)-8379517193854003244L, (long)l);
                                                    Debug.e("\u00c4", (Object)module_1D623E2, (Object)Debug.e("r", (Object)Debug.e("r", (Object)Debug.c("f", (int)28451, (long)(0x5600DEBF1FD78458L ^ l)), (long)-8379503847597100110L, (long)l), (Object)objectArray, (long)-8382177504406672319L, (long)l), (long)-8379213632800345594L, (long)l);
                                                }
                                                catch (class_151 class_15165) {
                                                    throw Debug.e("r", (Object)class_15165, (long)-8384411668954973585L, (long)l);
                                                }
                                            }
                                            object = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8384362382022456292L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                        }
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        if (callSite == null) break block216;
                                                        if (object <= 0) break block217;
                                                    }
                                                    catch (class_151 class_15166) {
                                                        throw Debug.e("r", (Object)class_15166, (long)-8384411668954973585L, (long)l);
                                                    }
                                                    object = n4;
                                                    if (callSite == null) break block216;
                                                }
                                                catch (class_151 class_15167) {
                                                    throw Debug.e("r", (Object)class_15167, (long)-8384411668954973585L, (long)l);
                                                }
                                                if (object >= Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8384362382022456292L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l)) {
                                                }
                                                break block217;
                                            }
                                            catch (class_151 class_15168) {
                                                throw Debug.e("r", (Object)class_15168, (long)-8384411668954973585L, (long)l);
                                            }
                                            Object[] objectArray = new Object[5 >> 2];
                                            objectArray[3 & 4] = Debug.e("r", (int)n4, (long)-8379517193854003244L, (long)l);
                                            Debug.e("\u00c4", (Object)module_1D623E2, (Object)Debug.e("r", (Object)Debug.e("r", (Object)Debug.c("f", (int)9672, (long)(0xCF916C7F4694EA7L ^ l)), (long)-8382992298474596793L, (long)l), (Object)objectArray, (long)-8382177504406672319L, (long)l), (long)-8379213632800345594L, (long)l);
                                        }
                                        catch (class_151 class_15169) {
                                            throw Debug.e("r", (Object)class_15169, (long)-8384411668954973585L, (long)l);
                                        }
                                    }
                                    object = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8381239329063607005L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                                }
                                try {
                                    try {
                                        try {
                                            try {
                                                if (callSite == null) break block218;
                                                if (object <= 0) break block219;
                                            }
                                            catch (class_151 class_15170) {
                                                throw Debug.e("r", (Object)class_15170, (long)-8384411668954973585L, (long)l);
                                            }
                                            object = n3;
                                            if (callSite == null) break block218;
                                        }
                                        catch (class_151 class_15171) {
                                            throw Debug.e("r", (Object)class_15171, (long)-8384411668954973585L, (long)l);
                                        }
                                        if (object >= Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8381239329063607005L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l)) {
                                        }
                                        break block219;
                                    }
                                    catch (class_151 class_15172) {
                                        throw Debug.e("r", (Object)class_15172, (long)-8384411668954973585L, (long)l);
                                    }
                                    Object[] objectArray = new Object[4 ^ 5];
                                    objectArray[5 >> 3] = Debug.e("r", (int)n3, (long)-8379517193854003244L, (long)l);
                                    Debug.e("\u00c4", (Object)module_1D623E2, (Object)Debug.e("r", (Object)Debug.e("r", (Object)Debug.c("f", (int)25907, (long)(0x4E09C09EC7500E4EL ^ l)), (long)-8379503847597100110L, (long)l), (Object)objectArray, (long)-8382177504406672319L, (long)l), (long)-8379213632800345594L, (long)l);
                                }
                                catch (class_151 class_15173) {
                                    throw Debug.e("r", (Object)class_15173, (long)-8384411668954973585L, (long)l);
                                }
                            }
                            object = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8383337893007540456L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                        }
                        try {
                            try {
                                try {
                                    try {
                                        if (callSite == null) break block220;
                                        if (object <= 0) break block221;
                                    }
                                    catch (class_151 class_15174) {
                                        throw Debug.e("r", (Object)class_15174, (long)-8384411668954973585L, (long)l);
                                    }
                                    object = n2;
                                    if (callSite == null) break block220;
                                }
                                catch (class_151 class_15175) {
                                    throw Debug.e("r", (Object)class_15175, (long)-8384411668954973585L, (long)l);
                                }
                                if (object >= Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8383337893007540456L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l)) {
                                }
                                break block221;
                            }
                            catch (class_151 class_15176) {
                                throw Debug.e("r", (Object)class_15176, (long)-8384411668954973585L, (long)l);
                            }
                            Object[] objectArray = new Object[3 >> 1];
                            objectArray[3 & 4] = Debug.e("r", (int)n2, (long)-8379517193854003244L, (long)l);
                            Debug.e("\u00c4", (Object)module_1D623E2, (Object)Debug.e("r", (Object)Debug.e("r", (Object)Debug.c("f", (int)24764, (long)(0x44D75F1FB70C0BC2L ^ l)), (long)-8382992298474596793L, (long)l), (Object)objectArray, (long)-8382177504406672319L, (long)l), (long)-8379213632800345594L, (long)l);
                        }
                        catch (class_151 class_15177) {
                            throw Debug.e("r", (Object)class_15177, (long)-8384411668954973585L, (long)l);
                        }
                    }
                    try {
                        module_1D623E = module_1D623E2;
                        if (callSite == null) break block222;
                        object = Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E, (long)-8384230043897686170L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l);
                    }
                    catch (class_151 class_15178) {
                        throw Debug.e("r", (Object)class_15178, (long)-8384411668954973585L, (long)l);
                    }
                }
                try {
                    try {
                        if (object > 0 && n >= Debug.e("\u00c4", (Object)((Integer)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E2, (long)-8384230043897686170L, (long)l), (long)-8379379860673656239L, (long)l))), (long)-8385430433359724429L, (long)l)) {
                        }
                        break block223;
                    }
                    catch (class_151 class_15179) {
                        throw Debug.e("r", (Object)class_15179, (long)-8384411668954973585L, (long)l);
                    }
                    Object[] objectArray = new Object[5 >> 2];
                    objectArray[5 >> 3] = Debug.e("r", (int)n, (long)-8379517193854003244L, (long)l);
                    Debug.e("\u00c4", (Object)module_1D623E2, (Object)Debug.e("r", (Object)Debug.e("r", (Object)Debug.c("f", (int)3857, (long)(0x557FAF25C1526470L ^ l)), (long)-8379503847597100110L, (long)l), (Object)objectArray, (long)-8382177504406672319L, (long)l), (long)-8379213632800345594L, (long)l);
                }
                catch (class_151 class_15180) {
                    throw Debug.e("r", (Object)class_15180, (long)-8384411668954973585L, (long)l);
                }
            }
            module_1D623E = module_1D623E2;
        }
        Debug.e("\u00c4", (Object)Debug.e("i", (Object)module_1D623E, (long)-8385555225944001928L, (long)l), (long)-8384872194911460338L, (long)l);
    }

    public Debug() {
        super("BaseFinder", "AFK module to find bases/stashes with minimal effort", (ModuleCategory)((Object)Debug.e("\u00e9", (long)-6831456103660530527L, (long)l)));
        block5: {
            long l;
            block6: {
                l = a ^ 0x69E5EDE55323L;
                CallSite callSite = Debug.e("r", (long)-6829892484622280440L, (long)l);
                Debug.c("f", (int)25621, (long)(0x2CFA1B223F8A5F6L ^ l));
                Debug.c("f", (int)28136, (long)(0x74447D70153AAC14L ^ l));
                Debug module_1D623E = this;
                this.string30 = new Timer();
                Debug module_1D623E2 = this;
                module_1D623E.field60 = new Timer();
                Debug module_1D623E3 = this;
                this.decode7 = new BooleanSetting((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)9319, (long)(0x7940B04B9FE26580L ^ l)), (long)-6835895318663358170L, (long)l)), (Boolean)((Object)Debug.e("r", (3 & 5) != 0, (long)-6827867678588898530L, (long)l)));
                Debug module_1D623E4 = this;
                this.field129 = new BooleanSetting((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)6647, (long)(0x493F60CD6AAF5804L ^ l)), (long)-6828125384380105517L, (long)l)), (Boolean)((Object)Debug.e("r", (boolean)(3 >> 1), (long)-6827867678588898530L, (long)l)));
                Debug module_1D623E5 = this;
                this.field399 = new BooleanSetting((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)675, (long)(0x74B06FD63E3C435DL ^ l)), (long)-6835895318663358170L, (long)l)), (Boolean)((Object)Debug.e("r", (2 & 5) != 0, (long)-6827867678588898530L, (long)l)));
                Debug module_1D623E6 = this;
                this.field93 = new BooleanSetting((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)2435, (long)(0x7F051BB4CD48C87BL ^ l)), (long)-6828125384380105517L, (long)l)), (Boolean)((Object)Debug.e("r", (boolean)(5 >> 3), (long)-6827867678588898530L, (long)l)));
                Debug module_1D623E7 = this;
                this.string98 = new BooleanSetting((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)6224, (long)(0x698725C3006D9A4L ^ l)), (long)-6835895318663358170L, (long)l)), (Boolean)((Object)Debug.e("r", (boolean)(3 >> 1), (long)-6827867678588898530L, (long)l)));
                Debug module_1D623E8 = this;
                this.field505 = new BooleanSetting((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)10486, (long)(0x5A0911B16B7FE910L ^ l)), (long)-6828125384380105517L, (long)l)), (Boolean)((Object)Debug.e("r", (2 ^ 3) != 0, (long)-6827867678588898530L, (long)l)));
                Debug module_1D623E9 = this;
                this.field485 = new BooleanSetting((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)30667, (long)(0x4C93295F4B0E3600L ^ l)), (long)-6835895318663358170L, (long)l)), (Boolean)((Object)Debug.e("r", (2 & 5) != 0, (long)-6827867678588898530L, (long)l)));
                Debug module_1D623E10 = this;
                this.invoke125 = new NumberSetting<CallSite>((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)22516, (long)(0x351A0E17E4259605L ^ l)), (long)-6828125384380105517L, (long)l)), Debug.e("r", (int)5, (long)-6835908660604306112L, (long)l), Debug.e("r", (int)(3 >> 2), (long)-6835908660604306112L, (long)l), Debug.e("r", (int)100, (long)-6835908660604306112L, (long)l));
                Debug module_1D623E11 = this;
                this.field533 = new NumberSetting<CallSite>((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)22618, (long)(0x7ABDF83E34C899B8L ^ l)), (long)-6835895318663358170L, (long)l)), Debug.e("r", (int)10, (long)-6835908660604306112L, (long)l), Debug.e("r", (int)(2 & 5), (long)-6835908660604306112L, (long)l), Debug.e("r", (int)100, (long)-6835908660604306112L, (long)l));
                Debug module_1D623E12 = this;
                this.field44 = new NumberSetting<CallSite>((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)25542, (long)(0x500C6B501BB5A226L ^ l)), (long)-6828125384380105517L, (long)l)), Debug.e("r", (int)5, (long)-6835908660604306112L, (long)l), Debug.e("r", (int)(3 ^ 3), (long)-6835908660604306112L, (long)l), Debug.e("r", (int)250, (long)-6835908660604306112L, (long)l));
                Debug module_1D623E13 = this;
                this.c = new NumberSetting<CallSite>((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)22016, (long)(0x31CA9D3E15D897C8L ^ l)), (long)-6835895318663358170L, (long)l)), Debug.e("r", (int)(3 & 5), (long)-6835908660604306112L, (long)l), Debug.e("r", (int)(2 & 5), (long)-6835908660604306112L, (long)l), Debug.e("r", (int)100, (long)-6835908660604306112L, (long)l));
                Debug module_1D623E14 = this;
                this.field90 = new NumberSetting<CallSite>((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)3240, (long)(0x7CF1FB3D20B54D44L ^ l)), (long)-6828125384380105517L, (long)l)), Debug.e("r", (int)3, (long)-6835908660604306112L, (long)l), Debug.e("r", (int)(3 & 4), (long)-6835908660604306112L, (long)l), Debug.e("r", (int)10, (long)-6835908660604306112L, (long)l));
                Debug module_1D623E15 = this;
                this.z = new NumberSetting<CallSite>((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)2144, (long)(0x7F8C0D90D5B9498DL ^ l)), (long)-6835895318663358170L, (long)l)), Debug.e("r", (int)3, (long)-6835908660604306112L, (long)l), Debug.e("r", (int)(5 >> 3), (long)-6835908660604306112L, (long)l), Debug.e("r", (int)300, (long)-6835908660604306112L, (long)l));
                Debug module_1D623E16 = this;
                this.field366 = new NumberSetting<CallSite>((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)14507, (long)(0x3E79140C04A5F954L ^ l)), (long)-6828125384380105517L, (long)l)), Debug.e("r", (int)3, (long)-6835908660604306112L, (long)l), Debug.e("r", (int)(3 ^ 3), (long)-6835908660604306112L, (long)l), Debug.e("r", (int)100, (long)-6835908660604306112L, (long)l));
                Debug module_1D623E17 = this;
                this.field637 = new NumberSetting<CallSite>((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)23982, (long)(0x31DBF3CD08AC1C40L ^ l)), (long)-6835895318663358170L, (long)l)), Debug.e("r", (int)2, (long)-6835908660604306112L, (long)l), Debug.e("r", (int)(3 >> 2), (long)-6835908660604306112L, (long)l), Debug.e("r", (int)100, (long)-6835908660604306112L, (long)l));
                Debug module_1D623E18 = this;
                this.string161 = new NumberSetting<CallSite>((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)6257, (long)(0x6E97E4C959F1598CL ^ l)), (long)-6828125384380105517L, (long)l)), Debug.e("r", (int)2, (long)-6835908660604306112L, (long)l), Debug.e("r", (int)(2 & 5), (long)-6835908660604306112L, (long)l), Debug.e("r", (int)100, (long)-6835908660604306112L, (long)l));
                Debug module_1D623E19 = this;
                this.field346 = new BooleanSetting((String)((Object)Debug.e("r", (Object)Debug.c("f", (int)9369, (long)(0x1AB4C284EAF86578L ^ l)), (long)-6835895318663358170L, (long)l)), (Boolean)((Object)Debug.e("r", (2 ^ 3) != 0, (long)-6827867678588898530L, (long)l)));
                Debug.e("\u00e7", (Object)this, (3 & 4) != 0, (long)-6830073821861101299L, (long)l);
                CallSite callSite2 = callSite;
                try {
                    if (callSite2 == null) break block5;
                    if (Debug.e("\u00c4", (Object)Debug.e("\u00e9", (long)-6829093810088122258L, (long)l), (long)-6827672631652264681L, (long)l) != false) break block6;
                }
                catch (Throwable throwable) {
                    throw Debug.e("r", (Object)throwable, (long)-6831794836670492421L, (long)l);
                }
                Debug.e("\u00c4", (Object)Debug.e("\u00e9", (long)-6829093810088122258L, (long)l), (long)-6836049867608513209L, (long)l);
                try {
                    if (callSite2 == null) break block5;
                    if (Debug.e("\u00c4", (Object)Debug.e("\u00e9", (long)-6829207945781812494L, (long)l), (long)-6827672631652264681L, (long)l) == false) {
                        Debug.e("\u00c4", (Object)Debug.e("\u00e9", (long)-6829207945781812494L, (long)l), (long)-6831366501068769620L, (long)l);
                    }
                }
                catch (Throwable throwable) {
                    Debug.e("\u00c4", (Object)Debug.e("\u00e9", (long)-6830778602788149808L, (long)l), (Object)Debug.e("r", (Object)"\\t.&#*+o; o,=*.;*o-.<*)&!+*=o# (n", (long)-6828125384380105517L, (long)l), (long)-6829955974741660059L, (long)l);
                }
            }
            Setting[] settingArray = new Setting[5 >> 2];
            settingArray[3 & 4] = Debug.e("i", (Object)this, (long)-6831950993656671639L, (long)l);
            Debug.e("\u00c4", (Object)Debug.e("i", (Object)this, (long)-6829492547454268997L, (long)l), (Object)settingArray, (long)-6836135819948629484L, (long)l);
            Setting[] settingArray2 = new Setting[15];
            settingArray2[3 ^ 3] = Debug.e("i", (Object)this, (long)-6829492547454268997L, (long)l);
            settingArray2[5 >> 2] = Debug.e("i", (Object)this, (long)-6828322675110543769L, (long)l);
            settingArray2[2] = Debug.e("i", (Object)this, (long)-6831127647110130627L, (long)l);
            settingArray2[3] = Debug.e("i", (Object)this, (long)-6836025823050609334L, (long)l);
            settingArray2[4] = Debug.e("i", (Object)this, (long)-6829597808716186813L, (long)l);
            settingArray2[5] = Debug.e("i", (Object)this, (long)-6835628224344801881L, (long)l);
            settingArray2[6] = Debug.e("i", (Object)this, (long)-6827751954165439758L, (long)l);
            settingArray2[7] = Debug.e("i", (Object)this, (long)-6827482516663363322L, (long)l);
            settingArray2[8] = Debug.e("i", (Object)this, (long)-6830192330880434756L, (long)l);
            settingArray2[9] = Debug.e("i", (Object)this, (long)-6828401777329619335L, (long)l);
            settingArray2[10] = Debug.e("i", (Object)this, (long)-6831747203304561016L, (long)l);
            settingArray2[11] = Debug.e("i", (Object)this, (long)-6828622565519044681L, (long)l);
            settingArray2[12] = Debug.e("i", (Object)this, (long)-6828470429144672884L, (long)l);
            settingArray2[13] = Debug.e("i", (Object)this, (long)-6831613210538918414L, (long)l);
            settingArray2[14] = Debug.e("i", (Object)this, (long)-6835464305805540462L, (long)l);
            Debug.e("\u00c4", (Object)Debug.e("i", (Object)this, (long)-6828867947683503763L, (long)l), (Object)settingArray2, (long)-6836135819948629484L, (long)l);
            Setting[] settingArray3 = new Setting[3 & 5];
            settingArray3[3 & 4] = Debug.e("i", (Object)this, (long)-6828867947683503763L, (long)l);
            Debug.e("\u00c4", (Object)this, (Object)settingArray3, (long)-6830420366167684641L, (long)l);
        }
    }

// [decompilation] body replaced: obfuscated control flow
    static {

    }
    private void invoke120(String object) {
        CallSite callSite;
        Object object2;
        long l;
        block19: {
            Object object3;
            block16: {
                CallSite callSite2;
                block12: {
                    CallSite callSite3;
                    block13: {
                        CallSite callSite4;
                        Object object4;
                        CallSite callSite5;
                        Object object5;
                        block15: {
                            block14: {
                                block17: {
                                    l = a ^ 0x70453180EBA7L;
                                    Debug module_1D623E = object2;
                                    object2 = object;
                                    object = module_1D623E;
                                    Object[] objectArray = new Object[3];
                                    objectArray[2 & 5] = Debug.e("r", (int)((int)Debug.e("\u00c4", (Object)Debug.e("i", (Object)Debug.e("\u00e9", (long)1853016385402552429L, (long)l), (long)1855085923193978533L, (long)l), (long)1854710797450279789L, (long)l)), (long)1848130519004104132L, (long)l);
                                    objectArray[3 & 5] = Debug.e("r", (int)((int)Debug.e("\u00c4", (Object)Debug.e("i", (Object)Debug.e("\u00e9", (long)1853016385402552429L, (long)l), (long)1855085923193978533L, (long)l), (long)1852597279955034877L, (long)l)), (long)1848130519004104132L, (long)l);
                                    objectArray[2] = Debug.e("r", (int)((int)Debug.e("\u00c4", (Object)Debug.e("i", (Object)Debug.e("\u00e9", (long)1853016385402552429L, (long)l), (long)1855085923193978533L, (long)l), (long)1853851279129825185L, (long)l)), (long)1848130519004104132L, (long)l);
                                    callSite = Debug.e("r", (Object)Debug.e("r", (Object)Debug.c("f", (int)23361, (long)(0x19A59CD2CBA2223FL ^ l)), (long)1853716694239249495L, (long)l), (Object)objectArray, (long)1854529289283731025L, (long)l);
                                    callSite3 = Debug.e("r", (long)1851895719797924236L, (long)l);
                                    callSite2 = Debug.e("\u00c4", (Object)((Boolean)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)object, (long)1854600235354566975L, (long)l), (long)1848286751106111553L, (long)l))), (long)1853542762244811534L, (long)l);
                                    if (callSite3 == null) break block12;
                                    if (callSite2 == false) break block13;
                                    break block17;
                                    try {} catch (Throwable throwable) {
                                        throw Debug.e("r", (Object)throwable, (long)1852263032211499135L, (long)l);
                                    }
                                }
                                try {
                                    block18: {
                                        Object object6 = object;
                                        object5 = object2;
                                        callSite5 = Debug.e("\u00e9", (long)1851482437393905712L, (long)l);
                                        object4 = object6;
                                        if (Debug.e("\u00c4", (Object)((Boolean)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)object6, (long)1852124469566515949L, (long)l), (long)1848286751106111553L, (long)l))), (long)1853542762244811534L, (long)l) == false) break block14;
                                        break block18;
                                        try {} catch (Throwable throwable) {
                                            throw Debug.e("r", (Object)throwable, (long)1852263032211499135L, (long)l);
                                        }
                                    }
                                    callSite4 = Debug.e("r", (Object)Debug.c("f", (int)14767, (long)(0x725EEA8480B1C0D9L ^ l)), (long)1848196367587287458L, (long)l);
                                    break block15;
                                }
                                catch (Throwable throwable) {
                                    throw Debug.e("r", (Object)throwable, (long)1852263032211499135L, (long)l);
                                }
                            }
                            callSite4 = callSite;
                        }
                        Debug.e("\u00c4", (Object)object4, (Object)callSite5, (Object)((String)object5 + (String)((Object)callSite4)), (long)1854189310232417035L, (long)l);
                    }
                    try {
                        object3 = object;
                        if (callSite3 == null) break block16;
                        callSite2 = Debug.e("\u00c4", (Object)((Boolean)((Object)Debug.e("\u00c4", (Object)Debug.e("i", (Object)object3, (long)1853500715699259107L, (long)l), (long)1848286751106111553L, (long)l))), (long)1853542762244811534L, (long)l);
                    }
                    catch (Throwable throwable) {
                        throw Debug.e("r", (Object)throwable, (long)1852263032211499135L, (long)l);
                    }
                }
                if (callSite2 == false) break block19;
                object3 = object;
            }
            Debug.e("\u00e7", (Object)object3, (boolean)(3 >> 1), (long)1851733346856728969L, (long)l);
        }
        Object[] objectArray = new Object[3];
        objectArray[3 ^ 3] = Debug.e("\u00c4", (Object)Debug.e("\u00e9", (long)1851278108200820835L, (long)l), (long)1852766893334034959L, (long)l);
        objectArray[4 ^ 5] = Debug.e("\u00c4", (Object)Debug.e("\u00e9", (long)1854643669291670648L, (long)l), (Object)Debug.e("r", (Object)Debug.e("r", (long)1855331419857047774L, (long)l), (long)1854838969954721974L, (long)l), (long)1851075238437988261L, (long)l);
        objectArray[2] = (String)object2 + (String)((Object)callSite);
        object2 = Debug.e("r", (Object)Debug.e("r", (Object)Debug.c("f", (int)7222, (long)(0x52585924B4BBE542L ^ l)), (long)1853716694239249495L, (long)l), (Object)objectArray, (long)1854529289283731025L, (long)l);
        try {
            Debug.e("r", (Object)Debug.e("\u00e9", (long)1854882913011882614L, (long)l), (Object)object2, (boolean)(5 >> 2), (boolean)(3 >> 2), (long)1854220054329242242L, (long)l);
            return;
        }
        catch (Throwable throwable) {
            Object[] objectArray2 = new Object[3 & 5];
            objectArray2[2 & 5] = throwable;
            Debug.e("\u00c4", (Object)Debug.e("\u00c4", (Object)object, (long)1848699179770372752L, (long)l), (Object)Debug.e("r", (Object)Debug.c("f", (int)25813, (long)(0x56FAAFE3D6919DB5L ^ l)), (long)1848196367587287458L, (long)l), (Object)objectArray2, (long)1852009684226082646L, (long)l);
            return;
        }
    }

    private static Throwable a(Throwable throwable) {
        return throwable;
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
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x60C4;
        if (e[n2] == null) {
            Object[] objectArray;
            try {
                Long l2 = Thread.currentThread().threadId();
                objectArray = (Object[])f.get(l2);
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    f.put(l2, objectArray);
                }
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Debug", exception);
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
            Debug.e[n2] = Debug.a(((Cipher)objectArray[0]).doFinal(byArray2));
        }
        return e[n2];
    }

    private static Object c(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        String string2 = Debug.c(n, l);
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
            throw new RuntimeException("org/rusherhack/client/impl/Debug" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int d(int n, long l) {
        int n2 = n ^ (int)(l & 0x7FFFL) ^ 0x47B2;
        if (i[n2] == null) {
            byte[] byArray;
            byte[] byArray2 = new byte[]{(byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l};
            long l2 = g[n2];
            byte[] byArray3 = new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2};
            Long l3 = Thread.currentThread().threadId();
            Object[] objectArray = (Object[])j.get(l3);
            try {
                if (objectArray == null) {
                    objectArray = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
                    j.put(l3, objectArray);
                }
                DESKeySpec dESKeySpec = new DESKeySpec(byArray2);
                SecretKey secretKey = ((SecretKeyFactory)objectArray[1]).generateSecret(dESKeySpec);
                Cipher cipher = (Cipher)objectArray[0];
                cipher.init(2, (Key)secretKey, (IvParameterSpec)objectArray[2]);
                byArray = cipher.doFinal(byArray3);
            }
            catch (Exception exception) {
                throw new RuntimeException("org/rusherhack/client/impl/Debug", exception);
            }
            int n3 = (byArray[4] & 0xFF) << 24 | (byArray[5] & 0xFF) << 16 | (byArray[6] & 0xFF) << 8 | byArray[7] & 0xFF;
            Debug.i[n2] = n3;
        }
        return i[n2];
    }

    private static int d(MethodHandles.Lookup lookup, MutableCallSite mutableCallSite, String string, Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        int n2 = Debug.d(n, l);
        MethodHandle methodHandle = MethodHandles.constant(Integer.TYPE, n2);
        mutableCallSite.setTarget(MethodHandles.dropArguments(methodHandle, 0, new Class[]{Integer.TYPE, Long.TYPE}));
        return n2;
    }

    private static CallSite d(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle1().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Debug" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    private static int C(long l, long l2) {
        int n;
        int n2;
        int n3 = (int)((l ^= l2 << 48 | l2) >>> 46);
        if (Debug.l[n3] != null) {
            return n3;
        }
        Object object = k[n3];
        if (!(object instanceof String)) {
            return n3;
        }
        int n4 = 0;
        n4 = switch ((int)(l >>> 42 & 0x3FL)) {
            case 0 -> 16;
            case 1 -> 40;
            case 2 -> 29;
            case 3 -> 34;
            case 4 -> 61;
            case 5 -> 36;
            case 6 -> 12;
            case 7 -> 20;
            case 8 -> 18;
            case 9 -> 32;
            case 10 -> 58;
            case 11 -> 53;
            case 12 -> 23;
            case 13 -> 3;
            case 14 -> 1;
            case 15 -> 30;
            case 16 -> 0;
            case 17 -> 49;
            case 18 -> 7;
            case 19 -> 35;
            case 20 -> 25;
            case 21 -> 47;
            case 22 -> 46;
            case 23 -> 5;
            case 24 -> 62;
            case 25 -> 28;
            case 26 -> 59;
            case 27 -> 17;
            case 28 -> 52;
            case 29 -> 45;
            case 30 -> 11;
            case 31 -> 31;
            case 32 -> 13;
            case 33 -> 51;
            case 34 -> 48;
            case 35 -> 43;
            case 36 -> 42;
            case 37 -> 24;
            case 38 -> 9;
            case 39 -> 27;
            case 40 -> 55;
            case 41 -> 57;
            case 42 -> 15;
            case 43 -> 56;
            case 44 -> 14;
            case 45 -> 2;
            case 46 -> 6;
            case 47 -> 38;
            case 48 -> 50;
            case 49 -> 21;
            case 50 -> 54;
            case 51 -> 44;
            case 52 -> 26;
            case 53 -> 33;
            case 54 -> 8;
            case 55 -> 41;
            case 56 -> 22;
            case 57 -> 37;
            case 58 -> 10;
            case 59 -> 19;
            case 60 -> 60;
            case 61 -> 4;
            case 62 -> 39;
            default -> 63;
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
        Debug.l[n3] = new String(cArray);
        return n3;
    }

    private static void b() {
        Object[] objectArray = k;
        k[0] = "\u0017{\t\u001fEY\u000ba\u000bC_M\u001bb@R[E\u001dg\u001a\u001f^A\be@\u0189";
        objectArray[1] = "Hy]_*+M6mWh'";
        objectArray[2] = ".jlRQS2pn\u000eKG\"s%\u001fOO$v\u007fRBV(6~\bJJ26d\u001eIC\"lxRsJ an\u000ejH1m\u007f";
        objectArray[3] = "zeP\u0005$\u001bqjAJY\u0003bmH\u0003";
        objectArray[4] = "b7\u0007o|\"~-\u00053f6n.N\"b>h+\u0014oo'dk24}?h7( m<L\u0015)";
        objectArray[5] = "Ze!]JvYkyZ\rtU*\u0007]\u0010p";
        objectArray[6] = "GQ\tH-j[K\u000b\u00147~KH@\u00050mM\r\r\t2rIM\nH>mOV\u0003\u00031k\u0006p\u001a\u00146qO`\u000f\u0016+jZF";
        objectArray[7] = "2 #`=\u0014.:!<'\u0000>9j- \u00138|7+;\u00154<#`\u001c\u0004)&- (";
        objectArray[8] = "aSkRseHjwHq9R~gK:(Uma\u000eg.NkmNseizpT}%]$";
        objectArray[9] = Void.TYPE;
        Debug.l[9] = "java/lang/Void";
        objectArray[10] = Boolean.TYPE;
        Debug.l[10] = "java/lang/Boolean";
        objectArray[11] = "Z9xXK2F#z\u0004Q&V 1\u0015V5Pel\u0013M3\\%xX{(Z'z\u0017W\u0014P?k\u001fW ";
        objectArray[12] = "pp\u000b\u0002T]{\u007f\u001aM3_nt\u001a\u0006\b";
        objectArray[13] = Integer.TYPE;
        Debug.l[13] = "java/lang/Integer";
        objectArray[14] = "+>*}xK7$(!b_''c0eL!b>6~J-\"*}DK).(!Y[08$=m";
        objectArray[15] = "+\b\u000eW\u0007\b7\u0012\f\u000b\u001d\u001c'\u0011G\u001a\u0019\u0014!\u0014\u001dW\u042a";
        objectArray[16] = "j\u0005i|lLv\u001fk vXf\u001c 1qK`Yb=y^l\u0019i|RVb\u0010k ";
        objectArray[17] = "XiHb\u000f?DsJ>\u0015+Tp\u0001/\u0011#Ru[b\u001c:^5I)\u001c>BiJb\u0010%SnC)S\u0007X\u007fZ \u0018";
        objectArray[18] = "Kx5w'HbA)m%\u0014xU9nn\u0005\u007fF?+3\u0003d@3k'HCQ.q)\bw\u000f";
        objectArray[19] = "rZ[_\u0019|n@Y\u0003\u0003h~C\u0012\u0012\u0007`xFH_\u0002dmD\u0012\u01e1";
        objectArray[20] = "N7\t!g2;\u0017\u0002.v}F\u000f\u0011)\u007f4.";
        objectArray[21] = "sWY{V[xXH4:XvZJ{\u0016";
        objectArray[22] = "@\u0003V)\u0011kK\fGfkoX\rW)]kO";
        objectArray[23] = "\u0011Y\u0002\r`7\rC\u0000Qz#\u001d@K@~+\u001bE\u0011\rs2\u0017\u0005\u0003Fs6\u000bY\u0000\r\u007f-\u001a^\tF<\u000f\u0011O\u0010Ow\u0001\u001f_\u0000D}0\u0007";
        objectArray[24] = "7\u000ev''=7\u000ea{+2-Eae+'*418z";
        objectArray[25] = "_l\u0011?&l_l\u0006c*cE'\u0006}*vBVR%}";
        objectArray[26] = "tC2;A\u0006\u007fL#t \btG'.";
        objectArray[27] = "\u0011<<\u000fw/\r&>Sm;\u001d%uBj(\u001b`7Nb=\u0017 <\u000fL\u0016\u0011)<Dw";
        objectArray[28] = "-Z\u001eof<.V\r \u0001&4O\t`<";
        objectArray[29] = "\u0018pV\u0016D_\u0017iTY9B\u001faL\u0012.J\u0006tf\u0018\u0018F\u0013e";
        objectArray[30] = "@^B\u0004Bw^VXK(c^Z";
        objectArray[31] = "~;,\u001fe;b!.C\u007f/r\"eR{'t'?\u001f~#a%e\u020e";
        objectArray[32] = "AN;<{6]T9`a\"MWrqf1K\u00122}}*HU?s}*ARr\\f7GZ5qh7GS2Fp3K";
        objectArray[33] = "\u0012\u001b!E6\u0016\u000e\u0001#\u0019,\u0002\u001e\u0002h\b+\u0011\u0018G*\u0004#\u0004\u0014\u0007!E\r/\u0012\u000e";
        objectArray[34] = "\u0011\u0005\u000bl]\td%\u0000cLF\u0005+\u000bhH\u001cq";
        objectArray[35] = Double.TYPE;
        Debug.l[35] = "java/lang/Double";
        objectArray[36] = "%K\u000f?\u0002\u00159Q\rc\u0018\u0001)RFr\u001f\u0012/\u0017\u001de\u0019\f9\u0017!^%\u0014#U\u001b";
        objectArray[37] = "g\n*\u000bF.\u0012*!\u0004Was$*\u000fS;\u0007";
        objectArray[38] = "d\u0015\u0003*\u0003\u001bx\u000f\u0001v\u0019\u000fh\fJg\u001d\u0007n\t\u0010*\u0010\u001ebI#h\u001e\fj\u000b\u0017";
        objectArray[39] = "4wB6Jg(m@jPs8n\u000b{T{>kQ6Yb2+PlQ~(+rwJ~?PQqTa";
        objectArray[40] = "\bJ\u0002U!\u0017\u0016B\u0018\u001aC\u000b\u0011_";
        objectArray[41] = "0\u0011V%\u0001g0\u0011Ay\rh*ZAg\r}-+\u0013?U<";
        objectArray[42] = "P''v\u001f\u001dN/=9x\u001c_40c^\u001a";
        objectArray[43] = "^\u001c*Y!\u0002B\u0006(\u0005;\u0016R\u0005c\u0014<\u0005T@8\u0003:\u001bB@\u0019\u001e>\u0012C";
        objectArray[44] = "z*10x\\d\"+\u007f%]b.&<xzd9\"0;";
        objectArray[45] = "e\u001aD2IN{\u0012^}\u0001Na\u0018F:\bU!+@6\u0003Rl\u001aF6";
        objectArray[46] = "\u000bxZd~U\u000bxM8rZ\u00113M&rO\u0016B\u001c\u007f+\n";
        objectArray[47] = "\u0005\td>*\u0006\u0005\tsb&\t\u001fBs|&\u001c\u00183\"#tW";
        objectArray[48] = "0)\u0000\u001c!,0)\u0017@-#*b\u0017^-6-\u0013F\u0001tw";
        objectArray[49] = "+\u0000nR=e+\u0000y\u000e1j1Ky\u00101\u007f6:)Ha;";
        objectArray[50] = "\tJ6\u0018\"6\tJ!D.9\u0013\u0001!Z.,\u0014pq\u0002~k";
        objectArray[51] = Float.TYPE;
        Debug.l[51] = "java/lang/Float";
        objectArray[52] = "Y3,\"P\"\\/g-ju\t\"\f2\u0000G\b2+.\fs\u001eN<,\u0015 \u0000r,>Taep06\r,\u0001~7)\u0018\u001c";
        objectArray[53] = "S\u000exb-K\u0019\u0018s\u0003:QO\u0016ix_\r@\u001e,y%NNH}\u0003";
        objectArray[54] = "g-7O+2v:q3\u04d3P:v&\u000f=?a{}^";
        objectArray[55] = "aLHZT:!L\u001bU+!8T[Il1Q\u0001\u0018KP!hQDFF_aLHZT:!L\u001bU+";
        objectArray[56] = "XK\u0018\u0015\u001bd\u0003VDLg-a\u0001\u0018F\u001f9Y\\\u000bB\u0006\u0001[X\u0016S_9\u0006K\u0012Jg";
        objectArray[57] = "8\u00052\u001aNT=\u0019y\u0015t\u0005i\u0004\u0017\u001e\u0010\u0017ix(\u0016\r\u000fm\b2\n\r\u0013\u0004";
        objectArray[58] = "L>\u0015D_\u000eI\u007fDW8\u0017Z2K^T%\tq\u0013\u00028MT'\u0014CB\u000eZqE9";
        objectArray[59] = "R8\u001dAE\u001cC/[=\u0528~Vk\u000eRVC\u0002i\u0000\f";
        objectArray[60] = "3-\\W=M\":\u001a+\u04a0/d$KSl\u001797OJT\u00119>A\u001b0\u001f>!T+";
        objectArray[61] = "{0gB~7}.z\u0003\u0000v'\u000ec\u0019m\n09i\u001crsz/b}";
        objectArray[62] = "9\u0014\u0016\u0001VZ(\u0003P}\u03b98dO\u0007A@W?B\\\u0010";
        objectArray[63] = "\u001d\u00164BrlG\u0012,FLa\u001bP\u0015^#a\u001bVQ[v1\u001cAk[27\r,";
        objectArray[64] = "w\u001fyG=\u0000tIm\u0011Z@cXf\u001768mAw\u0013fJd\u001c{\u0002Z\u0007iJ\"\u0000 Dg\u001csz";
        objectArray[65] = ":x&\nZ\u0018+o`v\u05b9z>+5\u0019IGj);G";
        objectArray[66] = "3)seT&\">5\u0019\u011aD7z`vGycxn(";
        objectArray[67] = "Rk`AE[C|&=\u01129\u000f0q\u0001SVT=*P";
        objectArray[68] = "\u001eXp\u001a>a\nI{\u0005Oj\u0014A/\u0013&f-O/\u0003\"\u0000LE\"A5z\u000fKt\u0010O";
        objectArray[69] = "iw{\u001f\fIhekUhUogoN\u0014Si\niK\u0014\n({\u007fG\u0017D\u0013";
        objectArray[70] = "\u001cHD'HTZJ\u0007\u007f(@ \u000f\u001fvPT\u0018R\frIl\u001aV\u0011c\u0010TGE\u0015z(";
        objectArray[71] = "\u0004|1\u0002HE\b=(J6Z\t~3UZhY=c\t6M\r{>\u000bU\u0007\u001b9+2DNTz:M_VUnS@G\u000f\u001ck,[_\u000e\b\u0002mUOXTfcRPMd";
        objectArray[72] = "\u0002k,\u0013~\u0017\u000e*5[\u0000\b\u000fi.Dl:X.u\u00199m\u0005w$J<\u001f\f*([\u0000";
        objectArray[73] = "R7,se\u0016\u0013u,-\u0006H\u0004{Ws`I\bhD}zGi<lq9YT:rlx'";
        objectArray[74] = "pM)Q[Yd\\\"N*FtWoXmV\u001d\fq\\\u0015BgO\u007f\nD8pM)Q[Yd\\\"N*";
        objectArray[75] = "vn\u001b\u0013:Xgy]o\u049a:r=\b\u0000)\u0007&?\u0006^";
        objectArray[76] = "jUX`:b CS\u0001%k{WOzH$yE\f{2gw\u0013]\u0001";
        objectArray[77] = "{s\u0005h#I!w\u001dl\u001dP}/\fUzWq'\u0001xtWq.\u0006\u0013xI\u007f%\u0012*wJ.5`)~FhqXtmBqI^tdL -Ps{Y\u0010";
        objectArray[78] = "\u0010Mvv{\u0004\u0019Ktt\u0015\u0006\u0012@cfN\u0005\u0012@ydI\u001e&@{f\u0015\t\u0011J~ylC\u0007A\u001f1v\u0014\u0010\u0019'le\u0010\t! h|F\u0012[cf*\u0017h\u001e|b*\u0003\u0012]r4{yVFfl%\u001dXAyy\u0015";
        objectArray[79] = "YV\u000fm.cHAI\u0011\u00a7\u0001]\u0005\u001c~=<\t\u0007\u0012 ";
        objectArray[80] = "u\u0002d\u0001Hlt\u0010tK,js\u0005gPI\u0011r\u0004tA\u0017kk\u0012v\b,";
        objectArray[81] = "Op\u001fYg+^gY%\u046bI\u0012+\u000e\u0019q&I&UH";
        objectArray[82] = "i\t4[yC4\u001a0BA\u00154\u0010<J={i\t4[yC4\u001a0BA\u0002nR2HxF8\u0010:#{\u0018>\u0012a\u001b&\u000b:\u000bY";
        objectArray[83] = "O8cEK\u001a^/%9\u0143x\u0012cr\u0005]\u0017In)T";
        objectArray[84] = "?oBM\u001fK6i@Oqr\u0000L||8j\nTew+s\u000e_+SL]:x[S\u001aS{";
        objectArray[85] = "C\u007f\u0003G_[O>\u001a\u000f!DN}\u0001\u0010Mv\u0019:ZN\u001e!Dc\u000b\u001e\u001dSM>\u0007\u000f!";
        objectArray[86] = "gD\u0004~xFm\u0017]q@\u0012y\u001f[\u001d#E?\u001fBw8A:\u001c>y|F`@\u0004s/\u001fox";
        objectArray[87] = "j8T,\u0001]{/\u0012P\u0429?w+E1\u001aF==N";
        objectArray[88] = "\n\u00126\\4o\u001b\u0005p \u020b\r\u0017\u0001'A/t]\u0017,";
        objectArray[89] = "Y\u0006w>H:\u001b\u000b)921N\u0017\\8N?_\n|%2$^\u0005):O%L\u0015c^";
        objectArray[90] = "sQrC3\u0017\u007f\u001ad\u000fH\u0019r\u0006y]\u001fN,Q!1(\tq[cK$Hh\u0013";
        objectArray[91] = "IM88/eXZ~D\u03d8\u0007\u0014\u0016)x9hO\u001br)";
        objectArray[92] = "Rst\u0018\u000bo\u0010~*\u001fqdEbX\u001c\u0016`KSt\u0004\u0010wIsixNhA!h\u0002\rf\u0017p\u0012\u0002\fe\u0010zo\u0003\u001euZ\u001e";
        objectArray[93] = "|{oK\r?g\u007fjHq3x=SOHix>9TLl{B";
        objectArray[94] = "fok\u000f\u0012$pchA)3wsk1H4cf~AR(cz\u0017";
        objectArray[95] = "qa\u0003:Y\u001c`vEF\u0393~u2\u0010)JC!0\u001ew";
        objectArray[96] = "eedVP4s`k\u0010o\u057e\fl#P\u0006,wa%\u0019U";
        objectArray[97] = "7S\u000e!;!7\u0005\u0000`@?3\u0014\u00005<Q0R_?xk:\u0001\u00060@k7\u0003\u001ddx6$\u0007\u0004\\";
        objectArray[98] = "?7\u001e7\fP. XK\u00902/a\u0000v\u0002\n,7\u0014 ";
        objectArray[99] = "B~\u0011\u0016\u0016x\u0002~B\u0019i|\u0014~!\u0001\r`\u001f\u0002NV\u0006f\f;\u001e\n\u000bpr";
        objectArray[100] = "!N<L\u000bp%O,W1\u0472E[0RR#,_1BI";
        objectArray[101] = "H<})\u0016(\u00128e-(0Niy)T'Y]u.T+EicRC)\\:}nS;\u001d{\u0018lO3D6|bH,Q\u0006";
        objectArray[102] = "k4\u000f<94}8\fr\u0002%~#5or9\u0017g\u0010k=?m$\u001e=lE";
        objectArray[103] = "'\u0017\u0002\u0014J4(\u0014S\u00048L\u0004;*x]o-\u0019\u001fARl|\t";
        objectArray[104] = "\u0013*aP\u0004\f\n<c\u0019?\u0018\u000f5cEEv\u0010ac\u0011\u0002N\u0001n \u0010?\u000b\u0015/g\u0013E\u0012\u0003-.(";
        objectArray[105] = "GFM%m\tVQ\u000bYokC\u0015^6~V\u0017\u0017Ph";
        objectArray[106] = "sK\u000e;q\u001bb\\HG\u057by!B\u001dxb\u0003bLK)";
        objectArray[107] = "zp9}\\:y&-+;xj70<;<`5:p_2g*/@";
        objectArray[108] = "l^\u000fHzDaXF\u001b\u0004R|\\P[\u0004\u0005eKO\u0019<XvOV!:X\u007fA\u0007E4_`T7";
        objectArray[109] = "X=JA,yD2\u0014\u001f\\\u02b846F\b0~IeB\u0019d\u0000";
        objectArray[110] = "/ha\u007fg:v+<>\u001a63+`;\u001aa*<\u007fy\"<98fAcfq:lx'032\u0007\u007f}\".acqz=;Q";
        objectArray[111] = "*,R5`\b<qK;]\u001c:-J)\nKg~\u0014z]\u000029C|>J${V";
        objectArray[112] = "9NnA\u0002((Y(=\u03bfJd\u0015\u007f\u0001\u0014%?\u0018$P";
        objectArray[113] = "\u000b\b0\u007f\u0016\u001b\u0012\u001e26-\b\u0010\u0002\u000bnQ\n\u0016s07QXKK!8\u0012YvL-n\u0012\u001b\f\u000f#8Ca";
        objectArray[114] = "jXpL5\"{O605@iYx\f'/~@qV\\.l@6K39uIl0";
        objectArray[115] = " \u00103X1\u000f1\u0007u$*m$C K\"PpA.\u0015";
        objectArray[116] = "uA\u0013bp\\dVU\u001e\u0596>q\u0012\u0000qc\u0003%\u0010\u000e/";
        objectArray[117] = "*\n\u0012y\u0003Z>[\u000ep9E8G\u000e.Uwl\u0002Vp\u0007 *E\u000f\"\b\u001f*W\b\"9";
        objectArray[118] = "}\u00192\u000b\u001b>qX+Ce!p\u001b0\\\t\u0013'\\k\u0002UDz\u0005:RY6sX6Ce";
        objectArray[119] = "\u007fH\u001f\tR|!\u000eH\u0006o^W.k!on,DKP\u00120j\u0013D";
        objectArray[120] = "Bk!Rg\u001f\b}*3~\u001c_{6^S\u000bM\\+Wxf\rq#\fo\u001cN\u007fu]\u0015";
        objectArray[121] = "Kt\t%\u001aiOu\u0019> oBy/+Z~B\u007f5\u001e :Lh\f~\u0018g_l\u0015F";
        objectArray[122] = "v1\u0011mS\bv#\u0016mbRd3\u0010a\u000e`0~L;_7y+\u0014}\\\fg\"M;b\u00067 \u000bx[Vk-\u001d\u0006";
        objectArray[123] = "[\\\u00072U1JKAN\u0426S\u0006\u0007\u0016rC<]\nM#";
        Object[] objectArray2 = objectArray;
        objectArray[124] = "$@nhFL/K-2/T6.vi@C&Nz\"V\u000f";
    }

    private static Class D(long l, long l2) {
        Object object;
        Class<?> clazz;
        block2: {
            clazz = null;
            int n = Debug.C(l, l2);
            object = k[n];
            try {
                if (!(object instanceof String)) break block2;
                Debug.k[n] = clazz = Class.forName(Debug.l[n]);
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
        Field field = Debug.o(clazz, string, clazz2);
        if (field != null) {
            return field;
        }
        Class<?>[] classArray = clazz.getInterfaces();
        if (classArray != null) {
            for (int i = 0; i < classArray.length; ++i) {
                field = Debug.p(classArray[i], string, clazz2);
                if (field == null) continue;
                return field;
            }
        }
        return null;
    }

    private static Field E(long l, long l2) {
        int n = Debug.C(l, l2);
        Object object = k[n];
        if (object instanceof String) {
            String string = Debug.l[n];
            int n2 = string.indexOf(8);
            Class clazz = Debug.D(Long.parseLong(string.substring(0, n2), 36), 0L);
            int n3 = string.indexOf(8, ++n2);
            String string2 = string.substring(n2, n3);
            Class clazz2 = Debug.D(Long.parseLong(string.substring(++n3), 36), 0L);
            Class clazz3 = clazz;
            while (true) {
                Field field;
                if ((field = Debug.o(clazz3, string2, clazz2)) != null) {
                    Debug.k[n] = field;
                    return field;
                }
                Class<?>[] classArray = clazz3.getInterfaces();
                if (classArray != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        field = Debug.p(classArray[i], string2, clazz2);
                        if (field == null) continue;
                        Debug.k[n] = field;
                        return field;
                    }
                }
                if (clazz3.getName().equals("java.lang.Object")) break;
                if ((clazz3 = clazz3.getSuperclass()) != null) continue;
                clazz3 = Debug.D(1880945217278882L, 0L);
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
        Method method = Debug.o(clazz, string, clazz2, n, classArray);
        if (method != null) {
            return method;
        }
        Class<?>[] classArray2 = clazz.getInterfaces();
        if (classArray2 != null) {
            for (int i = 0; i < classArray2.length; ++i) {
                method = Debug.p(classArray2[i], string, clazz2, n, classArray);
                if (method == null) continue;
                return method;
            }
        }
        return null;
    }

    private static Method F(long l, long l2) {
        int n = Debug.C(l, l2);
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
                String string2 = Debug.l[n];
                int n3 = string2.indexOf(8);
                clazz3 = Debug.D(Long.parseLong(string2.substring(0, n3), 36), 0L);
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
                    clazz2 = Debug.D(Long.parseLong(string2.substring(n6, n7), 36), 0L);
                    if (i < n2) {
                        classArray2[i] = clazz2;
                    }
                    n6 = n7 + 1;
                }
                clazz = clazz3;
                do {
                    if ((classArray = Debug.o(clazz, string, clazz2, n2, classArray2)) != null) {
                        Debug.k[n] = classArray;
                        return classArray;
                    }
                    if (clazz.getName().equals("java.lang.Object")) break block10;
                } while ((clazz = clazz.getSuperclass()) != null);
                clazz = Debug.D(1880945217278882L, 0L);
            }
            clazz = clazz3;
            while (true) {
                if ((classArray = clazz.getInterfaces()) != null) {
                    for (int i = 0; i < classArray.length; ++i) {
                        Method method = Debug.p(classArray[i], string, clazz2, n2, classArray2);
                        if (method == null) continue;
                        Debug.k[n] = method;
                        return method;
                    }
                }
                if (clazz.getName().equals("java.lang.Object")) break;
                if ((clazz = clazz.getSuperclass()) != null) continue;
                clazz = Debug.D(1880945217278882L, 0L);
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
            if (c == 'i' || c == '\u00e7' || c == '\u00e9' || c == '\u00f9') {
                field = Debug.E(l, l2);
                Class<?> clazz = field.getDeclaringClass();
                String string2 = field.getName();
                Class<?> clazz2 = field.getType();
                methodHandle = c == 'i' ? lookup.findGetter(clazz, string2, clazz2) : (c == '\u00e7' ? lookup.findSetter(clazz, string2, clazz2) : (c == '\u00e9' ? lookup.findStaticGetter(clazz, string2, clazz2) : lookup.findStaticSetter(clazz, string2, clazz2)));
            } else {
                method = Debug.F(l, l2);
                Class<?> clazz = method.getDeclaringClass();
                String string3 = method.getName();
                MethodType methodType2 = MethodType.methodType(method.getReturnType(), method.getParameterTypes());
                methodHandle = c == '\u00c4' ? LocalAccess.findVirtual(lookup, clazz, string3, methodType2) : (c == 'r' ? LocalAccess.findStatic(lookup, clazz, string3, methodType2) : LocalAccess.findSpecial(lookup, clazz, string3, methodType2, clazz));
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
        MethodHandle methodHandle = Debug.h(lookup, mutableCallSite, string, methodType, l, l2);
        mutableCallSite.setTarget(MethodHandles.explicitCastArguments(methodHandle, methodType));
        return methodHandle.asSpreader(Object[].class, objectArray.length).invoke(objectArray);
    }

    private static CallSite e(MethodHandles.Lookup lookup, String string, MethodType methodType) {
        MutableCallSite mutableCallSite = new MutableCallSite(methodType);
        try {
            mutableCallSite.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments(zkmHandle2().asCollector(Object[].class, methodType.parameterCount()), 0, lookup, mutableCallSite, string, methodType), methodType));
        }
        catch (Exception exception) {
            throw new RuntimeException("org/rusherhack/client/impl/Debug" + " : " + string + " : " + methodType.toString(), exception);
        }
        return mutableCallSite;
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle0() {
        try {
            return MethodHandles.lookup().findStatic(Debug.class, "c", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;", null));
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
            return MethodHandles.lookup().findStatic(Debug.class, "d", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }

    /*
     * Works around MethodHandle LDC.
     */
    static MethodHandle zkmHandle2() {
        try {
            return MethodHandles.lookup().findStatic(Debug.class, "h", MethodType.fromMethodDescriptorString("(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;", null));
        }
        catch (NoSuchMethodException | IllegalAccessException except) {
            throw new IllegalArgumentException(except);
        }
    }
}

