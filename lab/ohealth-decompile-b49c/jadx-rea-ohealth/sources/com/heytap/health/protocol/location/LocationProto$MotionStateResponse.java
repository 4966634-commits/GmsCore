package com.heytap.health.protocol.location;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.a0b;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class LocationProto$MotionStateResponse extends GeneratedMessageLite<LocationProto$MotionStateResponse, Builder> implements LocationProto$MotionStateResponseOrBuilder {
    private static final LocationProto$MotionStateResponse DEFAULT_INSTANCE;
    private static volatile Parser<LocationProto$MotionStateResponse> PARSER = null;
    public static final int RESPONSE_ID_FIELD_NUMBER = 1;
    public static final int STATE_FIELD_NUMBER = 2;
    private String responseId_ = "";
    private int state_;

    public static final class Builder extends GeneratedMessageLite.Builder<LocationProto$MotionStateResponse, Builder> implements LocationProto$MotionStateResponseOrBuilder {
        public Builder clearResponseId() {
            copyOnWrite();
            ((LocationProto$MotionStateResponse) this.instance).clearResponseId();
            return this;
        }

        public Builder clearState() {
            copyOnWrite();
            ((LocationProto$MotionStateResponse) this.instance).clearState();
            return this;
        }

        @Override // com.heytap.health.protocol.location.LocationProto$MotionStateResponseOrBuilder
        public String getResponseId() {
            return ((LocationProto$MotionStateResponse) this.instance).getResponseId();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$MotionStateResponseOrBuilder
        public ByteString getResponseIdBytes() {
            return ((LocationProto$MotionStateResponse) this.instance).getResponseIdBytes();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$MotionStateResponseOrBuilder
        public int getState() {
            return ((LocationProto$MotionStateResponse) this.instance).getState();
        }

        public Builder setResponseId(String str) {
            copyOnWrite();
            ((LocationProto$MotionStateResponse) this.instance).setResponseId(str);
            return this;
        }

        public Builder setResponseIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LocationProto$MotionStateResponse) this.instance).setResponseIdBytes(byteString);
            return this;
        }

        public Builder setState(int i) {
            copyOnWrite();
            ((LocationProto$MotionStateResponse) this.instance).setState(i);
            return this;
        }

        private Builder() {
            super(LocationProto$MotionStateResponse.DEFAULT_INSTANCE);
        }
    }

    static {
        LocationProto$MotionStateResponse locationProto$MotionStateResponse = new LocationProto$MotionStateResponse();
        DEFAULT_INSTANCE = locationProto$MotionStateResponse;
        GeneratedMessageLite.registerDefaultInstance(LocationProto$MotionStateResponse.class, locationProto$MotionStateResponse);
    }

    private LocationProto$MotionStateResponse() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResponseId() {
        this.responseId_ = getDefaultInstance().getResponseId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearState() {
        this.state_ = 0;
    }

    public static LocationProto$MotionStateResponse getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LocationProto$MotionStateResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocationProto$MotionStateResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LocationProto$MotionStateResponse> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponseId(String str) {
        str.getClass();
        this.responseId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponseIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.responseId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(int i) {
        this.state_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a0b.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LocationProto$MotionStateResponse();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u000b", new Object[]{"responseId_", "state_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LocationProto$MotionStateResponse> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LocationProto$MotionStateResponse.class) {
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

    @Override // com.heytap.health.protocol.location.LocationProto$MotionStateResponseOrBuilder
    public String getResponseId() {
        return this.responseId_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$MotionStateResponseOrBuilder
    public ByteString getResponseIdBytes() {
        return ByteString.copyFromUtf8(this.responseId_);
    }

    @Override // com.heytap.health.protocol.location.LocationProto$MotionStateResponseOrBuilder
    public int getState() {
        return this.state_;
    }

    public static Builder newBuilder(LocationProto$MotionStateResponse locationProto$MotionStateResponse) {
        return DEFAULT_INSTANCE.createBuilder(locationProto$MotionStateResponse);
    }

    public static LocationProto$MotionStateResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LocationProto$MotionStateResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LocationProto$MotionStateResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LocationProto$MotionStateResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LocationProto$MotionStateResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LocationProto$MotionStateResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LocationProto$MotionStateResponse parseFrom(InputStream inputStream) throws IOException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocationProto$MotionStateResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LocationProto$MotionStateResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LocationProto$MotionStateResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$MotionStateResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
