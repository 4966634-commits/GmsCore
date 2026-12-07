package com.heytap.health.protocol.dm;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.hq4;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DMProto$TicketInfoRequest extends GeneratedMessageLite<DMProto$TicketInfoRequest, Builder> implements DMProto$TicketInfoRequestOrBuilder {
    private static final DMProto$TicketInfoRequest DEFAULT_INSTANCE;
    private static volatile Parser<DMProto$TicketInfoRequest> PARSER = null;
    public static final int TRACEID_FIELD_NUMBER = 1;
    private String traceId_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$TicketInfoRequest, Builder> implements DMProto$TicketInfoRequestOrBuilder {
        public Builder clearTraceId() {
            copyOnWrite();
            ((DMProto$TicketInfoRequest) this.instance).clearTraceId();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$TicketInfoRequestOrBuilder
        public String getTraceId() {
            return ((DMProto$TicketInfoRequest) this.instance).getTraceId();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$TicketInfoRequestOrBuilder
        public ByteString getTraceIdBytes() {
            return ((DMProto$TicketInfoRequest) this.instance).getTraceIdBytes();
        }

        public Builder setTraceId(String str) {
            copyOnWrite();
            ((DMProto$TicketInfoRequest) this.instance).setTraceId(str);
            return this;
        }

        public Builder setTraceIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$TicketInfoRequest) this.instance).setTraceIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(DMProto$TicketInfoRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$TicketInfoRequest dMProto$TicketInfoRequest = new DMProto$TicketInfoRequest();
        DEFAULT_INSTANCE = dMProto$TicketInfoRequest;
        GeneratedMessageLite.registerDefaultInstance(DMProto$TicketInfoRequest.class, dMProto$TicketInfoRequest);
    }

    private DMProto$TicketInfoRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTraceId() {
        this.traceId_ = getDefaultInstance().getTraceId();
    }

    public static DMProto$TicketInfoRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$TicketInfoRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$TicketInfoRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$TicketInfoRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTraceId(String str) {
        str.getClass();
        this.traceId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTraceIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.traceId_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = hq4.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DMProto$TicketInfoRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"traceId_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$TicketInfoRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$TicketInfoRequest.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$TicketInfoRequestOrBuilder
    public String getTraceId() {
        return this.traceId_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$TicketInfoRequestOrBuilder
    public ByteString getTraceIdBytes() {
        return ByteString.copyFromUtf8(this.traceId_);
    }

    public static Builder newBuilder(DMProto$TicketInfoRequest dMProto$TicketInfoRequest) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$TicketInfoRequest);
    }

    public static DMProto$TicketInfoRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$TicketInfoRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$TicketInfoRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$TicketInfoRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$TicketInfoRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$TicketInfoRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$TicketInfoRequest parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$TicketInfoRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$TicketInfoRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$TicketInfoRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$TicketInfoRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
