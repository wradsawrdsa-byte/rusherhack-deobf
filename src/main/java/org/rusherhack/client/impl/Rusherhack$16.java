/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package org.rusherhack.client.impl;

import com.google.gson.annotations.SerializedName;
import org.rusherhack.client.impl.Rusherhack$136;

public abstract class Rusherhack$16 {
    @SerializedName(value="Properties")
    private final Rusherhack$136 invoke31;
    @SerializedName(value="TokenType")
    private final String invoke93;
    @SerializedName(value="RelyingParty")
    private final String field86;

    private Rusherhack$16(String string, String string2, Rusherhack$136 object) {
        Rusherhack$16 c_14AA26 = object2;
        Object object2 = object;
        Object object3 = object = c_14AA26;
        object();
        ((Rusherhack$16)object).field86 = string;
        ((Rusherhack$16)object3).invoke93 = string2;
        ((Rusherhack$16)object3).invoke31 = object2;
    }
}

