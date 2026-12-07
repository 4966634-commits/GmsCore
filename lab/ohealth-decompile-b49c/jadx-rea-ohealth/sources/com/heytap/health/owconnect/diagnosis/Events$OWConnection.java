package com.heytap.health.owconnect.diagnosis;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.owconnect.diagnosis.Events$WConnectEvent;
import com.oplus.aiunit.vision.x07;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class Events$OWConnection extends GeneratedMessageLite<Events$OWConnection, Builder> implements Events$OWConnectionOrBuilder {
    private static final Events$OWConnection DEFAULT_INSTANCE;
    public static final int EVENTS_FIELD_NUMBER = 2;
    public static final int MAC_FIELD_NUMBER = 1;
    private static volatile Parser<Events$OWConnection> PARSER;
    private String mac_ = "";
    private Internal.ProtobufList<Events$WConnectEvent> events_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<Events$OWConnection, Builder> implements Events$OWConnectionOrBuilder {
        public Builder addAllEvents(Iterable<? extends Events$WConnectEvent> iterable) {
            copyOnWrite();
            ((Events$OWConnection) this.instance).addAllEvents(iterable);
            return this;
        }

        public Builder addEvents(Events$WConnectEvent events$WConnectEvent) {
            copyOnWrite();
            ((Events$OWConnection) this.instance).addEvents(events$WConnectEvent);
            return this;
        }

        public Builder clearEvents() {
            copyOnWrite();
            ((Events$OWConnection) this.instance).clearEvents();
            return this;
        }

        public Builder clearMac() {
            copyOnWrite();
            ((Events$OWConnection) this.instance).clearMac();
            return this;
        }

        @Override // com.heytap.health.owconnect.diagnosis.Events$OWConnectionOrBuilder
        public Events$WConnectEvent getEvents(int i) {
            return ((Events$OWConnection) this.instance).getEvents(i);
        }

        @Override // com.heytap.health.owconnect.diagnosis.Events$OWConnectionOrBuilder
        public int getEventsCount() {
            return ((Events$OWConnection) this.instance).getEventsCount();
        }

        @Override // com.heytap.health.owconnect.diagnosis.Events$OWConnectionOrBuilder
        public List<Events$WConnectEvent> getEventsList() {
            return Collections.unmodifiableList(((Events$OWConnection) this.instance).getEventsList());
        }

        @Override // com.heytap.health.owconnect.diagnosis.Events$OWConnectionOrBuilder
        public String getMac() {
            return ((Events$OWConnection) this.instance).getMac();
        }

        @Override // com.heytap.health.owconnect.diagnosis.Events$OWConnectionOrBuilder
        public ByteString getMacBytes() {
            return ((Events$OWConnection) this.instance).getMacBytes();
        }

        public Builder removeEvents(int i) {
            copyOnWrite();
            ((Events$OWConnection) this.instance).removeEvents(i);
            return this;
        }

        public Builder setEvents(int i, Events$WConnectEvent events$WConnectEvent) {
            copyOnWrite();
            ((Events$OWConnection) this.instance).setEvents(i, events$WConnectEvent);
            return this;
        }

        public Builder setMac(String str) {
            copyOnWrite();
            ((Events$OWConnection) this.instance).setMac(str);
            return this;
        }

        public Builder setMacBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((Events$OWConnection) this.instance).setMacBytes(byteString);
            return this;
        }

        private Builder() {
            super(Events$OWConnection.DEFAULT_INSTANCE);
        }

        public Builder addEvents(int i, Events$WConnectEvent events$WConnectEvent) {
            copyOnWrite();
            ((Events$OWConnection) this.instance).addEvents(i, events$WConnectEvent);
            return this;
        }

        public Builder setEvents(int i, Events$WConnectEvent.Builder builder) {
            copyOnWrite();
            ((Events$OWConnection) this.instance).setEvents(i, builder.build());
            return this;
        }

        public Builder addEvents(Events$WConnectEvent.Builder builder) {
            copyOnWrite();
            ((Events$OWConnection) this.instance).addEvents(builder.build());
            return this;
        }

        public Builder addEvents(int i, Events$WConnectEvent.Builder builder) {
            copyOnWrite();
            ((Events$OWConnection) this.instance).addEvents(i, builder.build());
            return this;
        }
    }

    static {
        Events$OWConnection events$OWConnection = new Events$OWConnection();
        DEFAULT_INSTANCE = events$OWConnection;
        GeneratedMessageLite.registerDefaultInstance(Events$OWConnection.class, events$OWConnection);
    }

    private Events$OWConnection() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEvents(Iterable<? extends Events$WConnectEvent> iterable) {
        ensureEventsIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.events_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEvents(Events$WConnectEvent events$WConnectEvent) {
        events$WConnectEvent.getClass();
        ensureEventsIsMutable();
        this.events_.add(events$WConnectEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEvents() {
        this.events_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMac() {
        this.mac_ = getDefaultInstance().getMac();
    }

    private void ensureEventsIsMutable() {
        Internal.ProtobufList<Events$WConnectEvent> protobufList = this.events_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.events_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static Events$OWConnection getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static Events$OWConnection parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Events$OWConnection) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Events$OWConnection parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (Events$OWConnection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<Events$OWConnection> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEvents(int i) {
        ensureEventsIsMutable();
        this.events_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEvents(int i, Events$WConnectEvent events$WConnectEvent) {
        events$WConnectEvent.getClass();
        ensureEventsIsMutable();
        this.events_.set(i, events$WConnectEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMac(String str) {
        str.getClass();
        this.mac_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMacBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.mac_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = x07.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new Events$OWConnection();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"mac_", "events_", Events$WConnectEvent.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<Events$OWConnection> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Events$OWConnection.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.heytap.health.owconnect.diagnosis.Events$OWConnectionOrBuilder
    public Events$WConnectEvent getEvents(int i) {
        return this.events_.get(i);
    }

    @Override // com.heytap.health.owconnect.diagnosis.Events$OWConnectionOrBuilder
    public int getEventsCount() {
        return this.events_.size();
    }

    @Override // com.heytap.health.owconnect.diagnosis.Events$OWConnectionOrBuilder
    public List<Events$WConnectEvent> getEventsList() {
        return this.events_;
    }

    public Events$WConnectEventOrBuilder getEventsOrBuilder(int i) {
        return this.events_.get(i);
    }

    public List<? extends Events$WConnectEventOrBuilder> getEventsOrBuilderList() {
        return this.events_;
    }

    @Override // com.heytap.health.owconnect.diagnosis.Events$OWConnectionOrBuilder
    public String getMac() {
        return this.mac_;
    }

    @Override // com.heytap.health.owconnect.diagnosis.Events$OWConnectionOrBuilder
    public ByteString getMacBytes() {
        return ByteString.copyFromUtf8(this.mac_);
    }

    public static Builder newBuilder(Events$OWConnection events$OWConnection) {
        return DEFAULT_INSTANCE.createBuilder(events$OWConnection);
    }

    public static Events$OWConnection parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Events$OWConnection) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Events$OWConnection parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Events$OWConnection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static Events$OWConnection parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (Events$OWConnection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEvents(int i, Events$WConnectEvent events$WConnectEvent) {
        events$WConnectEvent.getClass();
        ensureEventsIsMutable();
        this.events_.add(i, events$WConnectEvent);
    }

    public static Events$OWConnection parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Events$OWConnection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static Events$OWConnection parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (Events$OWConnection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static Events$OWConnection parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (Events$OWConnection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static Events$OWConnection parseFrom(InputStream inputStream) throws IOException {
        return (Events$OWConnection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static Events$OWConnection parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Events$OWConnection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static Events$OWConnection parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (Events$OWConnection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static Events$OWConnection parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (Events$OWConnection) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
