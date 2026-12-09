/*
 * Decompiled with CFR 0.152.
 */
package org.rusherhack.net.fabricmc.mapping.reader.v2;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.rusherhack.net.fabricmc.mapping.reader.v2.MappingGetter;
import org.rusherhack.net.fabricmc.mapping.reader.v2.MappingParseException;
import org.rusherhack.net.fabricmc.mapping.reader.v2.TinyMetadata;
import org.rusherhack.net.fabricmc.mapping.reader.v2.TinyVisitor;

public final class TinyV2Factory {
    private static final String HEADER_MARKER = "tiny";
    private static final char INDENT = '\t';
    private static final String SPACE_STRING = "\t";
    private static final String ESCAPED_NAMES_PROPERTY = "escaped-names";
    private static final String TO_ESCAPE = "\\\n\r\u0000\t";
    private static final String ESCAPED = "\\nr0t";

    public static void visit(BufferedReader reader, TinyVisitor visitor) throws IOException, MappingParseException {
        String line;
        boolean escapedNames;
        int namespaceCount;
        try {
            TinyMetadata meta = TinyV2Factory.readMetadata(reader);
            namespaceCount = meta.getNamespaces().size();
            escapedNames = meta.getProperties().containsKey(ESCAPED_NAMES_PROPERTY);
            visitor.start(meta);
            line = reader.readLine();
        }
        catch (RuntimeException ex) {
            throw new MappingParseException("Error in the header!", ex);
        }
        int lastIndent = -1;
        TinyState[] stack = new TinyState[4];
        while (line != null) {
            try {
                int currentIndent = TinyV2Factory.countIndent(line);
                if (currentIndent > lastIndent + 1) {
                    throw new IllegalArgumentException("Broken indent! Maximum " + (lastIndent + 1) + ", actual " + currentIndent);
                }
                if (currentIndent <= lastIndent) {
                    visitor.pop(lastIndent - currentIndent + 1);
                }
                lastIndent = currentIndent;
                String[] parts = line.split(SPACE_STRING, -1);
                TinyState currentState = TinyState.get(currentIndent, parts[currentIndent]);
                if (!currentState.checkPartCount(currentIndent, parts.length, namespaceCount)) {
                    throw new IllegalArgumentException("Wrong number of parts for definition of a " + (Object)((Object)currentState) + "!");
                }
                if (!currentState.checkStack(stack, currentIndent)) {
                    throw new IllegalStateException("Invalid stack " + Arrays.toString((Object[])stack) + " for a " + (Object)((Object)currentState) + " at position" + currentIndent + "!");
                }
                stack[currentIndent] = currentState;
                currentState.visit(visitor, parts, currentIndent, escapedNames);
            }
            catch (RuntimeException ex) {
                throw new MappingParseException("Error on line \"" + line + "\"!", ex);
            }
            line = reader.readLine();
        }
        if (lastIndent > -1) {
            visitor.pop(lastIndent + 1);
        }
    }

    public static TinyMetadata readMetadata(BufferedReader reader) throws IOException, IllegalArgumentException {
        String line;
        int minorVersion;
        int majorVersion;
        String firstLine = reader.readLine();
        if (firstLine == null) {
            throw new IllegalArgumentException("Empty reader!");
        }
        String[] parts = firstLine.split(SPACE_STRING, -1);
        if (parts.length < 5 || !parts[0].equals(HEADER_MARKER)) {
            throw new IllegalArgumentException("Unsupported format!");
        }
        try {
            majorVersion = Integer.parseInt(parts[1]);
        }
        catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid major version!", ex);
        }
        try {
            minorVersion = Integer.parseInt(parts[2]);
        }
        catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Invalid minor version!", ex);
        }
        LinkedHashMap<String, String> properties = new LinkedHashMap<String, String>();
        reader.mark(8192);
        while ((line = reader.readLine()) != null) {
            switch (TinyV2Factory.countIndent(line)) {
                case 0: {
                    reader.reset();
                    return TinyV2Factory.makeHeader(majorVersion, minorVersion, parts, properties);
                }
                case 1: {
                    String[] elements = line.split(SPACE_STRING, -1);
                    properties.put(elements[1], elements.length == 2 ? null : elements[2]);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Invalid indent in header! Encountered \"" + line + "\"!");
                }
            }
            reader.mark(8192);
        }
        return TinyV2Factory.makeHeader(majorVersion, minorVersion, parts, properties);
    }

    private static int countIndent(String st) {
        int ret;
        int len = st.length();
        for (ret = 0; ret < len && st.charAt(ret) == '\t'; ++ret) {
        }
        return ret;
    }

    private static TinyHeader makeHeader(int major, int minor, String[] parts, Map<String, String> props) {
        ArrayList<String> list = new ArrayList<String>();
        HashMap<String, Integer> map = new HashMap<String, Integer>();
        for (int i = 3; i < parts.length; ++i) {
            list.add(parts[i]);
            map.put(parts[i], i - 3);
        }
        return new TinyHeader(major, minor, Collections.unmodifiableList(list), Collections.unmodifiableMap(map), Collections.unmodifiableMap(new HashMap<String, String>(props)));
    }

    private static String unescapeOpt(String raw, boolean escapedStrings) {
        return escapedStrings ? TinyV2Factory.unescape(raw) : raw;
    }

    private static String unescape(String str) {
        int pos = str.indexOf(92);
        if (pos < 0) {
            return str;
        }
        StringBuilder ret = new StringBuilder(str.length() - 1);
        int start = 0;
        do {
            ret.append(str, start, pos);
            if (++pos >= str.length()) {
                throw new RuntimeException("incomplete escape sequence at the end");
            }
            int type = ESCAPED.indexOf(str.charAt(pos));
            if (type < 0) {
                throw new RuntimeException("invalid escape character: \\" + str.charAt(pos));
            }
            ret.append(TO_ESCAPE.charAt(type));
        } while ((pos = str.indexOf(92, start = pos + 1)) >= 0);
        ret.append(str, start, str.length());
        return ret.toString();
    }

    private TinyV2Factory() {
    }

    private static final class PartGetter
    implements MappingGetter {
        private final int offset;
        private final String[] parts;
        private final boolean escapedStrings;

        PartGetter(int offset, String[] parts, boolean escapedStrings) {
            this.offset = offset;
            this.parts = parts;
            this.escapedStrings = escapedStrings;
        }

        @Override
        public String get(int namespace) {
            int index = this.offset + namespace;
            while (this.parts[index].isEmpty()) {
                --index;
            }
            return TinyV2Factory.unescapeOpt(this.parts[index], this.escapedStrings);
        }

        @Override
        public String getRaw(int namespace) {
            return TinyV2Factory.unescapeOpt(this.parts[this.offset + namespace], this.escapedStrings);
        }

        @Override
        public String[] getRawNames() {
            if (!this.escapedStrings) {
                return Arrays.copyOfRange(this.parts, this.offset, this.parts.length);
            }
            String[] ret = new String[this.parts.length - this.offset];
            for (int i = 0; i < ret.length; ++i) {
                ret[i] = TinyV2Factory.unescape(this.parts[i + this.offset]);
            }
            return ret;
        }

        @Override
        public String[] getAllNames() {
            String[] ret = this.getRawNames();
            for (int i = 1; i < ret.length; ++i) {
                if (!ret[i].isEmpty()) continue;
                ret[i] = ret[i - 1];
            }
            return ret;
        }
    }

    private static final class TinyHeader
    implements TinyMetadata {
        private final int majorVersion;
        private final int minorVersion;
        private final List<String> namespaces;
        private final Map<String, Integer> mapper;
        private final Map<String, String> properties;

        TinyHeader(int majorVersion, int minorVersion, List<String> namespaces, Map<String, Integer> mapper, Map<String, String> properties) {
            this.majorVersion = majorVersion;
            this.minorVersion = minorVersion;
            this.namespaces = namespaces;
            this.mapper = mapper;
            this.properties = properties;
        }

        @Override
        public int getMajorVersion() {
            return this.majorVersion;
        }

        @Override
        public int getMinorVersion() {
            return this.minorVersion;
        }

        @Override
        public List<String> getNamespaces() {
            return this.namespaces;
        }

        @Override
        public Map<String, String> getProperties() {
            return this.properties;
        }

        @Override
        public int index(String namespace) {
            return this.mapper.getOrDefault(namespace, -1);
        }
    }

    private static enum TinyState {
        CLASS(1){

            @Override
            boolean checkStack(TinyState[] stack, int currentIndent) {
                return currentIndent == 0;
            }

            @Override
            void visit(TinyVisitor visitor, String[] parts, int indent, boolean escapedStrings) {
                visitor.pushClass(this.makeGetter(parts, indent, escapedStrings));
            }
        }
        ,
        FIELD(2){

            @Override
            boolean checkStack(TinyState[] stack, int currentIndent) {
                return currentIndent == 1 && stack[currentIndent - 1] == CLASS;
            }

            @Override
            void visit(TinyVisitor visitor, String[] parts, int indent, boolean escapedStrings) {
                visitor.pushField(this.makeGetter(parts, indent, escapedStrings), TinyV2Factory.unescapeOpt(parts[indent + 1], escapedStrings));
            }
        }
        ,
        METHOD(2){

            @Override
            boolean checkStack(TinyState[] stack, int currentIndent) {
                return currentIndent == 1 && stack[currentIndent - 1] == CLASS;
            }

            @Override
            void visit(TinyVisitor visitor, String[] parts, int indent, boolean escapedStrings) {
                visitor.pushMethod(this.makeGetter(parts, indent, escapedStrings), TinyV2Factory.unescapeOpt(parts[indent + 1], escapedStrings));
            }
        }
        ,
        PARAMETER(2){

            @Override
            boolean checkStack(TinyState[] stack, int currentIndent) {
                return currentIndent == 2 && stack[currentIndent - 1] == METHOD;
            }

            @Override
            void visit(TinyVisitor visitor, String[] parts, int indent, boolean escapedStrings) {
                visitor.pushParameter(this.makeGetter(parts, indent, escapedStrings), Integer.parseInt(parts[indent + 1]));
            }
        }
        ,
        LOCAL_VARIABLE(4){

            @Override
            boolean checkStack(TinyState[] stack, int currentIndent) {
                return currentIndent == 2 && stack[currentIndent - 1] == METHOD;
            }

            @Override
            void visit(TinyVisitor visitor, String[] parts, int indent, boolean escapedStrings) {
                visitor.pushLocalVariable(this.makeGetter(parts, indent, escapedStrings), Integer.parseInt(parts[indent + 1]), Integer.parseInt(parts[indent + 2]), Integer.parseInt(parts[indent + 3]));
            }
        }
        ,
        COMMENT(2, false){

            @Override
            boolean checkStack(TinyState[] stack, int currentIndent) {
                if (currentIndent == 0) {
                    return false;
                }
                switch (stack[currentIndent - 1]) {
                    case CLASS: 
                    case METHOD: 
                    case FIELD: 
                    case PARAMETER: 
                    case LOCAL_VARIABLE: {
                        return true;
                    }
                }
                return false;
            }

            @Override
            void visit(TinyVisitor visitor, String[] parts, int indent, boolean escapedStrings) {
                visitor.pushComment(TinyV2Factory.unescape(parts[indent + 1]));
            }
        };

        final int actualParts;
        final boolean namespaced;

        private TinyState(int actualParts) {
            this(actualParts, true);
        }

        private TinyState(int actualParts, boolean namespaced) {
            this.actualParts = actualParts;
            this.namespaced = namespaced;
        }

        static TinyState get(int indent, String identifier) {
            switch (identifier) {
                case "c": {
                    return indent == 0 ? CLASS : COMMENT;
                }
                case "m": {
                    return METHOD;
                }
                case "f": {
                    return FIELD;
                }
                case "p": {
                    return PARAMETER;
                }
                case "v": {
                    return LOCAL_VARIABLE;
                }
            }
            throw new IllegalArgumentException("Invalid identifier \"" + identifier + "\"!");
        }

        boolean checkPartCount(int indent, int partCount, int namespaceCount) {
            return partCount - indent == (this.namespaced ? namespaceCount + this.actualParts : this.actualParts);
        }

        abstract boolean checkStack(TinyState[] var1, int var2);

        abstract void visit(TinyVisitor var1, String[] var2, int var3, boolean var4);

        MappingGetter makeGetter(String[] parts, int indent, boolean escapedStrings) {
            return new PartGetter(indent + this.actualParts, parts, escapedStrings);
        }
    }
}

