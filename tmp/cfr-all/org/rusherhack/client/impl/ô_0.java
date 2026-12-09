/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package org.rusherhack.client.impl;

import com.google.gson.annotations.SerializedName;
import org.rusherhack.client.impl.k_0;

/*
 * Renamed from org.rusherhack.client.impl.ô
 */
public class ô_0 {
    @SerializedName(value="error")
    public String â;
    @SerializedName(value="error_description")
    public String Ѵ;

    public boolean ĝ() {
        boolean bl = k_0.Ѐ();
        String string = this.â;
        if (!String.isEmpty()) {
            return (4 ^ 5) != 0;
        }
        return false;
    }

    public ô_0() {
        String string;
        String string2;
        ô_0 ô_02 = this;
        ô_02.â = string2 = "";
        ô_02.Ѵ = string = "";
    }
}

