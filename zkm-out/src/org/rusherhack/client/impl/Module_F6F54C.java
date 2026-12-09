/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.client.impl;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;

public final class Module_F6F54C
implements Transferable {
    public final /* synthetic */ BufferedImage e;

    @Override
    public Object getTransferData(DataFlavor object) {
        Module_F6F54C local_04480032 = object2;
        Object object2 = object;
        object = local_04480032;
        DataFlavor dataFlavor = DataFlavor.imageFlavor;
        if (DataFlavor.equals((DataFlavor)object2)) {
            return ((Module_F6F54C)object).e;
        }
        throw new UnsupportedFlavorException((DataFlavor)object2);
    }

    @Override
    public DataFlavor[] getTransferDataFlavors() {
        DataFlavor[] dataFlavorArray = new DataFlavor[4 ^ 5];
        dataFlavorArray[3 ^ 3] = DataFlavor.imageFlavor;
        return dataFlavorArray;
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    public Module_F6F54C(BufferedImage object) {
        Module_F6F54C local_04480032 = object2;
        Object object2 = object;
        object = local_04480032;
        ((Module_F6F54C)object).e = object2;
        object();
    }

    @Override
    public boolean isDataFlavorSupported(DataFlavor object) {
        Module_F6F54C local_04480032 = object2;
        Object object2 = object;
        object = local_04480032;
        DataFlavor dataFlavor = DataFlavor.imageFlavor;
        return DataFlavor.equals((DataFlavor)object2);
    }
}

