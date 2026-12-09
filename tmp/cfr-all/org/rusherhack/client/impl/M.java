/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2680
 *  net.minecraft.class_638
 */
package org.rusherhack.client.impl;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import org.rusherhack.client.api.Globals;
import org.rusherhack.client.impl.Ͱ;

public final class M
extends Enum<M> {
    private static final /* synthetic */ M[] ӛ;
    public static final /* enum */ M BEDROCK = new M();
    public static final /* enum */ M OBSIDIAN = new M();

    public static M B(class_2338 class_23382) {
        block5: {
            boolean bl;
            block8: {
                class_2680 class_26802;
                block7: {
                    class_2248 class_22482;
                    block6: {
                        class_2248 class_22483;
                        block4: {
                            class_2338 class_23383 = class_23382;
                            String string = Ͱ.Շ();
                            class_638 class_6382 = Globals.mc.field_1687;
                            class_2338 class_23384 = class_23383;
                            class_2680 class_26803 = class_638.method_8320((class_2338)class_2338.method_10074());
                            class_2248 class_22484 = class_2680.method_26204();
                            class_638 class_6383 = Globals.mc.field_1687;
                            class_2338 class_23385 = class_23383;
                            class_2680 class_26804 = class_638.method_8320((class_2338)class_2338.method_10069((int)(5 >> 3), (int)(3 & 4), (int)-1));
                            class_2248 class_22485 = class_2680.method_26204();
                            class_638 class_6384 = Globals.mc.field_1687;
                            class_2338 class_23386 = class_23383;
                            class_2680 class_26805 = class_638.method_8320((class_2338)class_2338.method_10069((int)(3 >> 1), (int)(3 ^ 3), (int)(3 ^ 3)));
                            class_22483 = class_2680.method_26204();
                            class_638 class_6385 = Globals.mc.field_1687;
                            class_2338 class_23387 = class_23383;
                            class_22482 = class_2680.method_26204();
                            class_26802 = class_638.method_8320((class_2338)class_2338.method_10069((int)(3 ^ 3), (int)(2 & 5), (int)(5 >> 2)));
                            class_638 class_6386 = Globals.mc.field_1687;
                            class_2338 class_23388 = class_23383;
                            class_2680 class_26806 = class_638.method_8320((class_2338)class_2338.method_10069((int)-1, (int)(3 & 4), (int)(3 & 4)));
                            class_23382 = class_2680.method_26204();
                            bl = class_22484.equals(class_2246.field_9987);
                            if (class_26802 == null) break block4;
                            if (!bl) break block5;
                            bl = class_22485.equals(class_2246.field_9987);
                        }
                        if (class_26802 == null) break block6;
                        if (!bl) break block5;
                        bl = class_22483.equals(class_2246.field_9987);
                    }
                    if (class_26802 == null) break block7;
                    if (!bl) break block5;
                    bl = class_22482.equals(class_2246.field_9987);
                }
                if (class_26802 == null) break block8;
                if (!bl) break block5;
                bl = class_23382.equals(class_2246.field_9987);
            }
            if (bl) {
                return BEDROCK;
            }
        }
        return OBSIDIAN;
    }

    static {
        ӛ = M.ѱ();
    }

    public static M[] values() {
        return (M[])ӛ.clone();
    }

    private M() {
        int n2 = n;
        M m = this;
    }

    private static M[] ѱ() {
        M[] mArray = new M[2];
        mArray[3 & 4] = BEDROCK;
        mArray[4 ^ 5] = OBSIDIAN;
        return mArray;
    }

    public static M valueOf(String string) {
        String string2 = string;
        return Enum.valueOf(M.class, string2);
    }

    private static String a(byte[] byArray) {
        int n = 0;
        int n2 = byArray.length;
        char[] cArray = new char[n2];
        for (int i = 0; i < n2; ++i) {
            char c2;
            int n3 = 0xFF & byArray[i];
            if (n3 < 192) {
                cArray[n++] = (char)n3;
                continue;
            }
            if (n3 < 224) {
                c2 = (char)((char)(n3 & 0x1F) << 6);
                n3 = byArray[++i];
                c2 = (char)(c2 | (char)(n3 & 0x3F));
                cArray[n++] = c2;
                continue;
            }
            if (i >= n2 - 2) continue;
            c2 = (char)((char)(n3 & 0xF) << 12);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F) << 6);
            n3 = byArray[++i];
            c2 = (char)(c2 | (char)(n3 & 0x3F));
            cArray[n++] = c2;
        }
        return new String(cArray, 0, n);
    }
}

