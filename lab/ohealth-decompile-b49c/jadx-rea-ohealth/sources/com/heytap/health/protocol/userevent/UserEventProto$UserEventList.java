package com.heytap.health.protocol.userevent;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.userevent.UserEventProto$UserEvent;
import com.oplus.aiunit.vision.c6o;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class UserEventProto$UserEventList extends GeneratedMessageLite<UserEventProto$UserEventList, Builder> implements UserEventProto$UserEventListOrBuilder {
    private static final UserEventProto$UserEventList DEFAULT_INSTANCE;
    public static final int EVENT_FIELD_NUMBER = 1;
    private static volatile Parser<UserEventProto$UserEventList> PARSER;
    private Internal.ProtobufList<UserEventProto$UserEvent> event_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<UserEventProto$UserEventList, Builder> implements UserEventProto$UserEventListOrBuilder {
        public Builder addAllEvent(Iterable<? extends UserEventProto$UserEvent> iterable) {
            copyOnWrite();
            ((UserEventProto$UserEventList) this.instance).addAllEvent(iterable);
            return this;
        }

        public Builder addEvent(UserEventProto$UserEvent userEventProto$UserEvent) {
            copyOnWrite();
            ((UserEventProto$UserEventList) this.instance).addEvent(userEventProto$UserEvent);
            return this;
        }

        public Builder clearEvent() {
            copyOnWrite();
            ((UserEventProto$UserEventList) this.instance).clearEvent();
            return this;
        }

        @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventListOrBuilder
        public UserEventProto$UserEvent getEvent(int i) {
            return ((UserEventProto$UserEventList) this.instance).getEvent(i);
        }

        @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventListOrBuilder
        public int getEventCount() {
            return ((UserEventProto$UserEventList) this.instance).getEventCount();
        }

        @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventListOrBuilder
        public List<UserEventProto$UserEvent> getEventList() {
            return Collections.unmodifiableList(((UserEventProto$UserEventList) this.instance).getEventList());
        }

        public Builder removeEvent(int i) {
            copyOnWrite();
            ((UserEventProto$UserEventList) this.instance).removeEvent(i);
            return this;
        }

        public Builder setEvent(int i, UserEventProto$UserEvent userEventProto$UserEvent) {
            copyOnWrite();
            ((UserEventProto$UserEventList) this.instance).setEvent(i, userEventProto$UserEvent);
            return this;
        }

        private Builder() {
            super(UserEventProto$UserEventList.DEFAULT_INSTANCE);
        }

        public Builder addEvent(int i, UserEventProto$UserEvent userEventProto$UserEvent) {
            copyOnWrite();
            ((UserEventProto$UserEventList) this.instance).addEvent(i, userEventProto$UserEvent);
            return this;
        }

        public Builder setEvent(int i, UserEventProto$UserEvent.Builder builder) {
            copyOnWrite();
            ((UserEventProto$UserEventList) this.instance).setEvent(i, builder.build());
            return this;
        }

        public Builder addEvent(UserEventProto$UserEvent.Builder builder) {
            copyOnWrite();
            ((UserEventProto$UserEventList) this.instance).addEvent(builder.build());
            return this;
        }

        public Builder addEvent(int i, UserEventProto$UserEvent.Builder builder) {
            copyOnWrite();
            ((UserEventProto$UserEventList) this.instance).addEvent(i, builder.build());
            return this;
        }
    }

    static {
        UserEventProto$UserEventList userEventProto$UserEventList = new UserEventProto$UserEventList();
        DEFAULT_INSTANCE = userEventProto$UserEventList;
        GeneratedMessageLite.registerDefaultInstance(UserEventProto$UserEventList.class, userEventProto$UserEventList);
    }

    private UserEventProto$UserEventList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEvent(Iterable<? extends UserEventProto$UserEvent> iterable) {
        ensureEventIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.event_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEvent(UserEventProto$UserEvent userEventProto$UserEvent) {
        userEventProto$UserEvent.getClass();
        ensureEventIsMutable();
        this.event_.add(userEventProto$UserEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEvent() {
        this.event_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureEventIsMutable() {
        Internal.ProtobufList<UserEventProto$UserEvent> protobufList = this.event_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.event_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static UserEventProto$UserEventList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static UserEventProto$UserEventList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UserEventProto$UserEventList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<UserEventProto$UserEventList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEvent(int i) {
        ensureEventIsMutable();
        this.event_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEvent(int i, UserEventProto$UserEvent userEventProto$UserEvent) {
        userEventProto$UserEvent.getClass();
        ensureEventIsMutable();
        this.event_.set(i, userEventProto$UserEvent);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = c6o.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new UserEventProto$UserEventList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"event_", UserEventProto$UserEvent.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<UserEventProto$UserEventList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (UserEventProto$UserEventList.class) {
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

    @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventListOrBuilder
    public UserEventProto$UserEvent getEvent(int i) {
        return this.event_.get(i);
    }

    @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventListOrBuilder
    public int getEventCount() {
        return this.event_.size();
    }

    @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventListOrBuilder
    public List<UserEventProto$UserEvent> getEventList() {
        return this.event_;
    }

    public UserEventProto$UserEventOrBuilder getEventOrBuilder(int i) {
        return this.event_.get(i);
    }

    public List<? extends UserEventProto$UserEventOrBuilder> getEventOrBuilderList() {
        return this.event_;
    }

    public static Builder newBuilder(UserEventProto$UserEventList userEventProto$UserEventList) {
        return DEFAULT_INSTANCE.createBuilder(userEventProto$UserEventList);
    }

    public static UserEventProto$UserEventList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static UserEventProto$UserEventList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static UserEventProto$UserEventList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEvent(int i, UserEventProto$UserEvent userEventProto$UserEvent) {
        userEventProto$UserEvent.getClass();
        ensureEventIsMutable();
        this.event_.add(i, userEventProto$UserEvent);
    }

    public static UserEventProto$UserEventList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static UserEventProto$UserEventList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static UserEventProto$UserEventList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static UserEventProto$UserEventList parseFrom(InputStream inputStream) throws IOException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UserEventProto$UserEventList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static UserEventProto$UserEventList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static UserEventProto$UserEventList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UserEventProto$UserEventList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
