/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  baritone.api.BaritoneAPI
 *  baritone.api.IBaritone
 *  baritone.api.IBaritoneProvider
 *  baritone.api.pathing.goals.GoalBlock
 *  baritone.api.utils.IPlayerContext
 *  baritone.api.utils.RotationUtils
 *  net.minecraft.class_2338
 */
package org.rusherhack.client.impl;

import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.IBaritoneProvider;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.utils.IPlayerContext;
import baritone.api.utils.RotationUtils;
import java.security.Key;
import java.util.Optional;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2338;
import org.rusherhack.client.impl.Ѐ;

public final class ʌ
extends GoalBlock {
    private final IPlayerContext Ɠ;
    private static final long a = 9062426324329L;
    private static final long b;

    public double heuristic(int n, int n2, int n3) {
        int n4 = n3;
        ʌ ʌ2 = this;
        int cfr_ignored_0 = ʌ2.x;
        int cfr_ignored_1 = ʌ2.y;
        int cfr_ignored_2 = ʌ2.z;
        return (double)(ʌ2.y * (int)b) + super.heuristic(n, n2, n4);
    }

    public boolean isInGoal(int n, int n2, int n3) {
        int n4 = n2;
        ʌ ʌ2 = this;
        String string = Ѐ.Ǒ();
        class_2338 class_23382 = ʌ.getGoalPos();
        ʌ ʌ3 = ʌ2;
        IBaritoneProvider iBaritoneProvider = BaritoneAPI.getProvider();
        IBaritone iBaritone = IBaritoneProvider.getPrimaryBaritone();
        class_2338 class_23383 = class_23382;
        Optional optional = RotationUtils.reachable((IPlayerContext)IBaritone.getPlayerContext(), (class_2338)class_23383);
        int n5 = Optional.isPresent();
        if (ʌ3 == null) {
            if (n5 != 0) {
                return 3 >> 1;
            }
            n -= ʌ2.x;
            n = Math.abs(n) + Math.abs(n3 -= ʌ2.z);
            n5 = n4 -= ʌ2.y;
        }
        if (ʌ3 == null) {
            n5 = n5 < 0 ? n4 + (2 ^ 3) : n4;
        }
        n4 = Math.abs(n5);
        int n6 = n;
        int n7 = 3 >> 1;
        if (ʌ3 == null) {
            if (n6 <= n7) {
                if (n4 <= 3) {
                    return (4 ^ 5) != 0;
                }
            }
            n6 = 0;
            n7 = 1;
        }
        return n6;
    }

    public ʌ(class_2338 class_23382, IPlayerContext object) {
        ʌ ʌ2 = ʌ3;
        ʌ ʌ3 = object;
        object = ʌ2;
        super(class_23382);
        object.Ɠ = ʌ3;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x4354B06940CBL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l2 = 5227971322797068072L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l2 >>> 56), (byte)(l2 >>> 48), (byte)(l2 >>> 40), (byte)(l2 >>> 32), (byte)(l2 >>> 24), (byte)(l2 >>> 16), (byte)(l2 >>> 8), (byte)l2});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

