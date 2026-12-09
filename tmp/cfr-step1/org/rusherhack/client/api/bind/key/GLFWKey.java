/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_11908
 */
package org.rusherhack.client.api.bind.key;

import net.minecraft.class_11908;
import org.rusherhack.core.bind.key.IKey;

public abstract class GLFWKey
implements IKey {
    private final int ʌ;
    private final int ճ;
    private static String[] Ɛ;

    public int getScanCode() {
        return this.ʌ;
    }

    public GLFWKey(int n, int n2) {
        GLFWKey gLFWKey;
        int n3 = n2;
        GLFWKey gLFWKey2 = gLFWKey = this;
        gLFWKey2.ճ = n;
        gLFWKey2.ʌ = n3;
    }

    public int getKeyCode() {
        return this.ճ;
    }

    public GLFWKey(int n) {
        int n2 = n;
        GLFWKey gLFWKey = this;
        gLFWKey(-1, n2);
    }

    public class_11908 toKeyEvent() {
        GLFWKey gLFWKey = this;
        return new class_11908(gLFWKey.ճ, gLFWKey.ʌ, -1);
    }

    public static void K(String[] stringArray) {
        Ɛ = stringArray;
    }

    public static String[] Z() {
        return Ɛ;
    }

    static {
        if (GLFWKey.Z() != null) {
            GLFWKey.K(new String[1]);
        }
    }
}

