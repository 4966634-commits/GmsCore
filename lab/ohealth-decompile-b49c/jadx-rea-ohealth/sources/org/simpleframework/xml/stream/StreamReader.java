package org.simpleframework.xml.stream;

import com.oplus.aiunit.vision.d0q;
import com.oplus.aiunit.vision.dr0;
import com.oplus.aiunit.vision.e0q;
import com.oplus.aiunit.vision.mza;
import com.oplus.aiunit.vision.o43;
import com.oplus.aiunit.vision.r4l;
import java.util.Iterator;

/* loaded from: classes6.dex */
class StreamReader implements EventReader {
    private EventNode peek;
    private e0q reader;

    public static class End extends EventToken {
        private End() {
        }

        @Override // org.simpleframework.xml.stream.EventToken, org.simpleframework.xml.stream.EventNode
        public boolean isEnd() {
            return true;
        }
    }

    public static class Entry extends EventAttribute {
        private final dr0 entry;

        public Entry(dr0 dr0Var) {
            this.entry = dr0Var;
        }

        @Override // org.simpleframework.xml.stream.Attribute
        public String getName() {
            return this.entry.getName().getLocalPart();
        }

        @Override // org.simpleframework.xml.stream.EventAttribute, org.simpleframework.xml.stream.Attribute
        public String getPrefix() {
            return this.entry.getName().getPrefix();
        }

        @Override // org.simpleframework.xml.stream.EventAttribute, org.simpleframework.xml.stream.Attribute
        public String getReference() {
            return this.entry.getName().getNamespaceURI();
        }

        @Override // org.simpleframework.xml.stream.EventAttribute, org.simpleframework.xml.stream.Attribute
        public Object getSource() {
            return this.entry;
        }

        @Override // org.simpleframework.xml.stream.Attribute
        public String getValue() {
            return this.entry.getValue();
        }

        @Override // org.simpleframework.xml.stream.EventAttribute, org.simpleframework.xml.stream.Attribute
        public boolean isReserved() {
            return false;
        }
    }

    public static class Start extends EventElement {
        private final r4l element;
        private final mza location;

        public Start(d0q d0qVar) {
            d0qVar.b();
            d0qVar.getLocation();
        }

        public Iterator<dr0> getAttributes() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventElement, org.simpleframework.xml.stream.EventNode
        public int getLine() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventNode
        public String getName() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventNode
        public String getPrefix() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventNode
        public String getReference() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventNode
        public Object getSource() {
            return null;
        }
    }

    public static class Text extends EventToken {
        private final o43 text;

        public Text(d0q d0qVar) {
            d0qVar.a();
        }

        @Override // org.simpleframework.xml.stream.EventToken, org.simpleframework.xml.stream.EventNode
        public Object getSource() {
            return null;
        }

        @Override // org.simpleframework.xml.stream.EventToken, org.simpleframework.xml.stream.EventNode
        public String getValue() {
            throw null;
        }

        @Override // org.simpleframework.xml.stream.EventToken, org.simpleframework.xml.stream.EventNode
        public boolean isText() {
            return true;
        }
    }

    public StreamReader(e0q e0qVar) {
    }

    private Entry attribute(dr0 dr0Var) {
        return new Entry(dr0Var);
    }

    private Start build(Start start) {
        Iterator<dr0> attributes = start.getAttributes();
        while (attributes.hasNext()) {
            Entry entryAttribute = attribute(attributes.next());
            if (!entryAttribute.isReserved()) {
                start.add(entryAttribute);
            }
        }
        return start;
    }

    private End end() {
        return new End();
    }

    private EventNode read() throws Exception {
        throw null;
    }

    private Start start(d0q d0qVar) {
        Start start = new Start(d0qVar);
        return start.isEmpty() ? build(start) : start;
    }

    private Text text(d0q d0qVar) {
        return new Text(d0qVar);
    }

    @Override // org.simpleframework.xml.stream.EventReader
    public EventNode next() throws Exception {
        EventNode eventNode = this.peek;
        if (eventNode == null) {
            return read();
        }
        this.peek = null;
        return eventNode;
    }

    @Override // org.simpleframework.xml.stream.EventReader
    public EventNode peek() throws Exception {
        if (this.peek == null) {
            this.peek = next();
        }
        return this.peek;
    }
}
