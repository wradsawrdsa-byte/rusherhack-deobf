/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_151
 */
package org.rusherhack.client.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.class_151;
import org.rusherhack.client.api.feature.command.Command;
import org.rusherhack.client.impl.render.ɭ;
import org.rusherhack.client.impl.Á;
import org.rusherhack.client.impl.Ā;
import org.rusherhack.client.impl.ǻ_0;
import org.rusherhack.client.impl.Ω;
import org.rusherhack.client.џ_0;
import org.rusherhack.core.bind.BindManagerBase;
import org.rusherhack.core.bind.IBindable;
import org.rusherhack.core.bind.key.IKey;
import org.rusherhack.core.command.AbstractCommand;
import org.rusherhack.core.command.annotations.CommandExecutor;
import org.rusherhack.core.command.annotations.CommandExecutor$Argument;
import org.rusherhack.core.command.argument.StringCapture;
import org.rusherhack.core.interfaces.INamed;

public final class Ʉ
extends Command {
    private static final Map g = new HashMap(13);

    @CommandExecutor(subCommand={"delete", "del"})
    @CommandExecutor$Argument(value={"macro"})
    private String Є(ǻ_0 iNamed) {
        Ʉ ʉ = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = ʉ;
        џ_0 џ_02 = џ_0.π;
        Ω ω = џ_0.ѐ();
        Ω.ƛ((ǻ_0)iNamed2);
        INamed iNamed3 = iNamed2;
        return "Removed macro " + ǻ_0.getName();
    }

    @CommandExecutor
    @CommandExecutor$Argument(value={"macro"})
    private void ț(ǻ_0 iNamed) {
        Ʉ ʉ = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = ʉ;
        INamed iNamed3 = iNamed2;
        ǻ_0.onKeybindEvent();
    }

    @CommandExecutor(subCommand={"create"})
    @CommandExecutor$Argument(value={"name", "key"})
    private String Ӆ(String object2, Optional<IKey> optional) {
        Ʉ ʉ = object3;
        Object object3 = object2;
        object2 = ʉ;
        џ_0 џ_02 = џ_0.π;
        Ω ω = џ_0.ѐ();
        ǻ_0 ǻ_02 = Ω.Õ((String)object3);
        if (ǻ_02 != null) {
            String string = "Created macro " + (String)object3;
            Optional<IKey> optional2 = optional;
            ǻ_0 ǻ_03 = ǻ_02;
            Optional.ifPresent(object -> Ʉ.lambda$createMacro$0(ǻ_03, (IKey)object));
            String string2 = string;
            Optional<IKey> optional3 = optional;
            return Optional.map(iKey -> {
                IKey iKey2 = iKey;
                return " and bound to " + IKey.getLabel(5 >> 2);
            }) + Optional.orElse("");
        }
        return "Macro " + (String)object3 + " already exists";
    }

    public Ʉ() {
        Ʉ ʉ = this;
        Ʉ ʉ2 = ʉ;
        super(Á.Ӿ(":&458"), ɭ.ȭ("Rqqqxu?}~sml"));
        String[] stringArray = new String[3 & 5];
        stringArray[2 & 5] = Á.Ӿ("*6$%($");
        AbstractCommand.addAliases(stringArray);
    }

    @CommandExecutor(subCommand={"bind"})
    @CommandExecutor$Argument(value={"macro", "bind"})
    private String ã(ǻ_0 ǻ_02, IKey object) {
        Ʉ ʉ = object2;
        Object object2 = object;
        object = ʉ;
        џ_0 џ_02 = џ_0.π;
        Ā ā = џ_0.ӡ();
        Object object3 = object2;
        BindManagerBase.setBind(ǻ_02, (IKey)object3);
        ǻ_0 ǻ_03 = ǻ_02;
        String string = ǻ_0.getName();
        return "Bound macro " + (String)object2 + " to " + IKey.getLabel(3 >> 1);
    }

    @CommandExecutor(subCommand={"remove", "rm"})
    @CommandExecutor$Argument(value={"macro", "command"})
    private String Ց(ǻ_0 ǻ_02, String object) {
        Ʉ ʉ = object2;
        Object object2 = object;
        object = ʉ;
        ǻ_0 ǻ_03 = ǻ_02;
        List<String> list = ǻ_0.ҿ();
        if (List.remove(object2)) {
            Object object3 = object2;
            return "Removed command " + (String)((Object)ǻ_02) + " from macro " + ǻ_0.getName();
        }
        Object object4 = object2;
        return "Command " + (String)((Object)ǻ_02) + " does not exist in macro " + ǻ_0.getName();
    }

    /*
     * Exception decompiling
     */
    @CommandExecutor(subCommand={"list"})
    @CommandExecutor$Argument(value={"macro"})
    private String Ʈ(Optional<ǻ_0> var1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl45 : ALOAD_0 - null : trying to set 16 previously set to 6
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:207)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.populateStackInfo(Op02WithProcessedDataAndRefs.java:1559)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:434)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static /* synthetic */ void lambda$createMacro$0(ǻ_0 object, IKey object2) {
        ǻ_0 ǻ_02 = object;
        object = object2;
        object2 = ǻ_02;
        џ_0 џ_02 = џ_0.π;
        Ā ā = џ_0.ӡ();
        Object object3 = object;
        BindManagerBase.setBind((IBindable)object2, (IKey)object3);
    }

    @CommandExecutor(subCommand={"add"})
    @CommandExecutor$Argument(value={"macro", "command"})
    private String İ(ǻ_0 iNamed, StringCapture stringCapture) {
        Ʉ ʉ = iNamed2;
        INamed iNamed2 = iNamed;
        iNamed = ʉ;
        INamed iNamed3 = iNamed2;
        StringCapture stringCapture2 = stringCapture;
        StringCapture stringCapture3 = stringCapture2;
        List<String> list = ǻ_0.ҿ();
        StringCapture stringCapture4 = stringCapture2;
        List.add(StringCapture.string());
        String string = StringCapture.string();
        return "Added command \"" + (String)((Object)iNamed2) + "\" to macro " + ǻ_0.getName();
    }

    private static class_151 a(class_151 class_1512) {
        return class_1512;
    }

    private static String b(byte[] byArray) {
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

