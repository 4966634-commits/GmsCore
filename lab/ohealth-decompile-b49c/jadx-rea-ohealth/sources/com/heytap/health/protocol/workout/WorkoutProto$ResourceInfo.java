package com.heytap.health.protocol.workout;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.uvp;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class WorkoutProto$ResourceInfo extends GeneratedMessageLite<WorkoutProto$ResourceInfo, Builder> implements WorkoutProto$ResourceInfoOrBuilder {
    private static final WorkoutProto$ResourceInfo DEFAULT_INSTANCE;
    private static volatile Parser<WorkoutProto$ResourceInfo> PARSER = null;
    public static final int URL_FIELD_NUMBER = 1;
    private Internal.ProtobufList<String> url_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<WorkoutProto$ResourceInfo, Builder> implements WorkoutProto$ResourceInfoOrBuilder {
        public Builder addAllUrl(Iterable<String> iterable) {
            copyOnWrite();
            ((WorkoutProto$ResourceInfo) this.instance).addAllUrl(iterable);
            return this;
        }

        public Builder addUrl(String str) {
            copyOnWrite();
            ((WorkoutProto$ResourceInfo) this.instance).addUrl(str);
            return this;
        }

        public Builder addUrlBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((WorkoutProto$ResourceInfo) this.instance).addUrlBytes(byteString);
            return this;
        }

        public Builder clearUrl() {
            copyOnWrite();
            ((WorkoutProto$ResourceInfo) this.instance).clearUrl();
            return this;
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$ResourceInfoOrBuilder
        public String getUrl(int i) {
            return ((WorkoutProto$ResourceInfo) this.instance).getUrl(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$ResourceInfoOrBuilder
        public ByteString getUrlBytes(int i) {
            return ((WorkoutProto$ResourceInfo) this.instance).getUrlBytes(i);
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$ResourceInfoOrBuilder
        public int getUrlCount() {
            return ((WorkoutProto$ResourceInfo) this.instance).getUrlCount();
        }

        @Override // com.heytap.health.protocol.workout.WorkoutProto$ResourceInfoOrBuilder
        public List<String> getUrlList() {
            return Collections.unmodifiableList(((WorkoutProto$ResourceInfo) this.instance).getUrlList());
        }

        public Builder setUrl(int i, String str) {
            copyOnWrite();
            ((WorkoutProto$ResourceInfo) this.instance).setUrl(i, str);
            return this;
        }

        private Builder() {
            super(WorkoutProto$ResourceInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        WorkoutProto$ResourceInfo workoutProto$ResourceInfo = new WorkoutProto$ResourceInfo();
        DEFAULT_INSTANCE = workoutProto$ResourceInfo;
        GeneratedMessageLite.registerDefaultInstance(WorkoutProto$ResourceInfo.class, workoutProto$ResourceInfo);
    }

    private WorkoutProto$ResourceInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllUrl(Iterable<String> iterable) {
        ensureUrlIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.url_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addUrl(String str) {
        str.getClass();
        ensureUrlIsMutable();
        this.url_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addUrlBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        ensureUrlIsMutable();
        this.url_.add(byteString.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUrl() {
        this.url_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void ensureUrlIsMutable() {
        Internal.ProtobufList<String> protobufList = this.url_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.url_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static WorkoutProto$ResourceInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WorkoutProto$ResourceInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$ResourceInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WorkoutProto$ResourceInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUrl(int i, String str) {
        str.getClass();
        ensureUrlIsMutable();
        this.url_.set(i, str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = uvp.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WorkoutProto$ResourceInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001Ț", new Object[]{"url_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WorkoutProto$ResourceInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WorkoutProto$ResourceInfo.class) {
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

    @Override // com.heytap.health.protocol.workout.WorkoutProto$ResourceInfoOrBuilder
    public String getUrl(int i) {
        return this.url_.get(i);
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$ResourceInfoOrBuilder
    public ByteString getUrlBytes(int i) {
        return ByteString.copyFromUtf8(this.url_.get(i));
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$ResourceInfoOrBuilder
    public int getUrlCount() {
        return this.url_.size();
    }

    @Override // com.heytap.health.protocol.workout.WorkoutProto$ResourceInfoOrBuilder
    public List<String> getUrlList() {
        return this.url_;
    }

    public static Builder newBuilder(WorkoutProto$ResourceInfo workoutProto$ResourceInfo) {
        return DEFAULT_INSTANCE.createBuilder(workoutProto$ResourceInfo);
    }

    public static WorkoutProto$ResourceInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$ResourceInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WorkoutProto$ResourceInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WorkoutProto$ResourceInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WorkoutProto$ResourceInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WorkoutProto$ResourceInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WorkoutProto$ResourceInfo parseFrom(InputStream inputStream) throws IOException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WorkoutProto$ResourceInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WorkoutProto$ResourceInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WorkoutProto$ResourceInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WorkoutProto$ResourceInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
