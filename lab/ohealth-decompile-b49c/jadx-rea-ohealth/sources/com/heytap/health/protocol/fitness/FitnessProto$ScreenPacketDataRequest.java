package com.heytap.health.protocol.fitness;

import androidx.room.util.TableInfo;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProto$ScreenPacketDataRequest extends GeneratedMessageLite<FitnessProto$ScreenPacketDataRequest, Builder> implements FitnessProto$ScreenPacketDataRequestOrBuilder {
    private static final FitnessProto$ScreenPacketDataRequest DEFAULT_INSTANCE;
    public static final int INDEX_FIELD_NUMBER = 1;
    private static volatile Parser<FitnessProto$ScreenPacketDataRequest> PARSER = null;
    public static final int REQUEST_ID_FIELD_NUMBER = 2;
    private int index_;
    private String requestId_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$ScreenPacketDataRequest, Builder> implements FitnessProto$ScreenPacketDataRequestOrBuilder {
        public Builder clearIndex() {
            copyOnWrite();
            ((FitnessProto$ScreenPacketDataRequest) this.instance).clearIndex();
            return this;
        }

        public Builder clearRequestId() {
            copyOnWrite();
            ((FitnessProto$ScreenPacketDataRequest) this.instance).clearRequestId();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenPacketDataRequestOrBuilder
        public int getIndex() {
            return ((FitnessProto$ScreenPacketDataRequest) this.instance).getIndex();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenPacketDataRequestOrBuilder
        public String getRequestId() {
            return ((FitnessProto$ScreenPacketDataRequest) this.instance).getRequestId();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenPacketDataRequestOrBuilder
        public ByteString getRequestIdBytes() {
            return ((FitnessProto$ScreenPacketDataRequest) this.instance).getRequestIdBytes();
        }

        public Builder setIndex(int i) {
            copyOnWrite();
            ((FitnessProto$ScreenPacketDataRequest) this.instance).setIndex(i);
            return this;
        }

        public Builder setRequestId(String str) {
            copyOnWrite();
            ((FitnessProto$ScreenPacketDataRequest) this.instance).setRequestId(str);
            return this;
        }

        public Builder setRequestIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$ScreenPacketDataRequest) this.instance).setRequestIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(FitnessProto$ScreenPacketDataRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        FitnessProto$ScreenPacketDataRequest fitnessProto$ScreenPacketDataRequest = new FitnessProto$ScreenPacketDataRequest();
        DEFAULT_INSTANCE = fitnessProto$ScreenPacketDataRequest;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$ScreenPacketDataRequest.class, fitnessProto$ScreenPacketDataRequest);
    }

    private FitnessProto$ScreenPacketDataRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIndex() {
        this.index_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestId() {
        this.requestId_ = getDefaultInstance().getRequestId();
    }

    public static FitnessProto$ScreenPacketDataRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$ScreenPacketDataRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$ScreenPacketDataRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$ScreenPacketDataRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndex(int i) {
        this.index_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestId(String str) {
        str.getClass();
        this.requestId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.requestId_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$ScreenPacketDataRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002Ȉ", new Object[]{TableInfo.Index.DEFAULT_PREFIX, "requestId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$ScreenPacketDataRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$ScreenPacketDataRequest.class) {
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

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenPacketDataRequestOrBuilder
    public int getIndex() {
        return this.index_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenPacketDataRequestOrBuilder
    public String getRequestId() {
        return this.requestId_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$ScreenPacketDataRequestOrBuilder
    public ByteString getRequestIdBytes() {
        return ByteString.copyFromUtf8(this.requestId_);
    }

    public static Builder newBuilder(FitnessProto$ScreenPacketDataRequest fitnessProto$ScreenPacketDataRequest) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$ScreenPacketDataRequest);
    }

    public static FitnessProto$ScreenPacketDataRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$ScreenPacketDataRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$ScreenPacketDataRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$ScreenPacketDataRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$ScreenPacketDataRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$ScreenPacketDataRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$ScreenPacketDataRequest parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$ScreenPacketDataRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$ScreenPacketDataRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$ScreenPacketDataRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$ScreenPacketDataRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
