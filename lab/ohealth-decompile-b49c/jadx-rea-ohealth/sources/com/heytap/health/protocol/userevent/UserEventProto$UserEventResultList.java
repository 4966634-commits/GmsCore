package com.heytap.health.protocol.userevent;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.userevent.UserEventProto$UserEventResult;
import com.oplus.aiunit.vision.c6o;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class UserEventProto$UserEventResultList extends GeneratedMessageLite<UserEventProto$UserEventResultList, Builder> implements UserEventProto$UserEventResultListOrBuilder {
    private static final UserEventProto$UserEventResultList DEFAULT_INSTANCE;
    public static final int EVENT_FIELD_NUMBER = 1;
    private static volatile Parser<UserEventProto$UserEventResultList> PARSER;
    private Internal.ProtobufList<UserEventProto$UserEventResult> event_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<UserEventProto$UserEventResultList, Builder> implements UserEventProto$UserEventResultListOrBuilder {
        public Builder addAllEvent(Iterable<? extends UserEventProto$UserEventResult> iterable) {
            copyOnWrite();
            ((UserEventProto$UserEventResultList) this.instance).addAllEvent(iterable);
            return this;
        }

        public Builder addEvent(UserEventProto$UserEventResult userEventProto$UserEventResult) {
            copyOnWrite();
            ((UserEventProto$UserEventResultList) this.instance).addEvent(userEventProto$UserEventResult);
            return this;
        }

        public Builder clearEvent() {
            copyOnWrite();
            ((UserEventProto$UserEventResultList) this.instance).clearEvent();
            return this;
        }

        @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventResultListOrBuilder
        public UserEventProto$UserEventResult getEvent(int i) {
            return ((UserEventProto$UserEventResultList) this.instance).getEvent(i);
        }

        @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventResultListOrBuilder
        public int getEventCount() {
            return ((UserEventProto$UserEventResultList) this.instance).getEventCount();
        }

        @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventResultListOrBuilder
        public List<UserEventProto$UserEventResult> getEventList() {
            return Collections.unmodifiableList(((UserEventProto$UserEventResultList) this.instance).getEventList());
        }

        public Builder removeEvent(int i) {
            copyOnWrite();
            ((UserEventProto$UserEventResultList) this.instance).removeEvent(i);
            return this;
        }

        public Builder setEvent(int i, UserEventProto$UserEventResult userEventProto$UserEventResult) {
            copyOnWrite();
            ((UserEventProto$UserEventResultList) this.instance).setEvent(i, userEventProto$UserEventResult);
            return this;
        }

        private Builder() {
            super(UserEventProto$UserEventResultList.DEFAULT_INSTANCE);
        }

        public Builder addEvent(int i, UserEventProto$UserEventResult userEventProto$UserEventResult) {
            copyOnWrite();
            ((UserEventProto$UserEventResultList) this.instance).addEvent(i, userEventProto$UserEventResult);
            return this;
        }

        public Builder setEvent(int i, UserEventProto$UserEventResult.Builder builder) {
            copyOnWrite();
            ((UserEventProto$UserEventResultList) this.instance).setEvent(i, builder.build());
            return this;
        }

        public Builder addEvent(UserEventProto$UserEventResult.Builder builder) {
            copyOnWrite();
            ((UserEventProto$UserEventResultList) this.instance).addEvent(builder.build());
            return this;
        }

        public Builder addEvent(int i, UserEventProto$UserEventResult.Builder builder) {
            copyOnWrite();
            ((UserEventProto$UserEventResultList) this.instance).addEvent(i, builder.build());
            return this;
        }
    }

    static {
        UserEventProto$UserEventResultList userEventProto$UserEventResultList = new UserEventProto$UserEventResultList();
        DEFAULT_INSTANCE = userEventProto$UserEventResultList;
        GeneratedMessageLite.registerDefaultInstance(UserEventProto$UserEventResultList.class, userEventProto$UserEventResultList);
    }

    private UserEventProto$UserEventResultList() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEvent(Iterable<? extends UserEventProto$UserEventResult> iterable) {
        ensureEventIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.event_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEvent(UserEventProto$UserEventResult userEventProto$UserEventResult) {
        userEventProto$UserEventResult.getClass();
        ensureEventIsMutable();
        this.event_.add(userEventProto$UserEventResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEvent() {
        this.event_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureEventIsMutable() {
        Internal.ProtobufList<UserEventProto$UserEventResult> protobufList = this.event_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.event_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static UserEventProto$UserEventResultList getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static UserEventProto$UserEventResultList parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UserEventProto$UserEventResultList parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<UserEventProto$UserEventResultList> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEvent(int i) {
        ensureEventIsMutable();
        this.event_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEvent(int i, UserEventProto$UserEventResult userEventProto$UserEventResult) {
        userEventProto$UserEventResult.getClass();
        ensureEventIsMutable();
        this.event_.set(i, userEventProto$UserEventResult);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = c6o.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new UserEventProto$UserEventResultList();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"event_", UserEventProto$UserEventResult.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<UserEventProto$UserEventResultList> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (UserEventProto$UserEventResultList.class) {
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

    @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventResultListOrBuilder
    public UserEventProto$UserEventResult getEvent(int i) {
        return this.event_.get(i);
    }

    @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventResultListOrBuilder
    public int getEventCount() {
        return this.event_.size();
    }

    @Override // com.heytap.health.protocol.userevent.UserEventProto$UserEventResultListOrBuilder
    public List<UserEventProto$UserEventResult> getEventList() {
        return this.event_;
    }

    public UserEventProto$UserEventResultOrBuilder getEventOrBuilder(int i) {
        return this.event_.get(i);
    }

    public List<? extends UserEventProto$UserEventResultOrBuilder> getEventOrBuilderList() {
        return this.event_;
    }

    public static Builder newBuilder(UserEventProto$UserEventResultList userEventProto$UserEventResultList) {
        return DEFAULT_INSTANCE.createBuilder(userEventProto$UserEventResultList);
    }

    public static UserEventProto$UserEventResultList parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static UserEventProto$UserEventResultList parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static UserEventProto$UserEventResultList parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEvent(int i, UserEventProto$UserEventResult userEventProto$UserEventResult) {
        userEventProto$UserEventResult.getClass();
        ensureEventIsMutable();
        this.event_.add(i, userEventProto$UserEventResult);
    }

    public static UserEventProto$UserEventResultList parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static UserEventProto$UserEventResultList parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static UserEventProto$UserEventResultList parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static UserEventProto$UserEventResultList parseFrom(InputStream inputStream) throws IOException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static UserEventProto$UserEventResultList parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static UserEventProto$UserEventResultList parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static UserEventProto$UserEventResultList parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (UserEventProto$UserEventResultList) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
