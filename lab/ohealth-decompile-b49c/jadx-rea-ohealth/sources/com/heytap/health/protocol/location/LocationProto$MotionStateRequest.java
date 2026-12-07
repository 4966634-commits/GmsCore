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
public final class LocationProto$MotionStateRequest extends GeneratedMessageLite<LocationProto$MotionStateRequest, Builder> implements LocationProto$MotionStateRequestOrBuilder {
    private static final LocationProto$MotionStateRequest DEFAULT_INSTANCE;
    public static final int DURATION_FIELD_NUMBER = 2;
    private static volatile Parser<LocationProto$MotionStateRequest> PARSER = null;
    public static final int REQUEST_ID_FIELD_NUMBER = 1;
    private int duration_;
    private String requestId_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<LocationProto$MotionStateRequest, Builder> implements LocationProto$MotionStateRequestOrBuilder {
        public Builder clearDuration() {
            copyOnWrite();
            ((LocationProto$MotionStateRequest) this.instance).clearDuration();
            return this;
        }

        public Builder clearRequestId() {
            copyOnWrite();
            ((LocationProto$MotionStateRequest) this.instance).clearRequestId();
            return this;
        }

        @Override // com.heytap.health.protocol.location.LocationProto$MotionStateRequestOrBuilder
        public int getDuration() {
            return ((LocationProto$MotionStateRequest) this.instance).getDuration();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$MotionStateRequestOrBuilder
        public String getRequestId() {
            return ((LocationProto$MotionStateRequest) this.instance).getRequestId();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$MotionStateRequestOrBuilder
        public ByteString getRequestIdBytes() {
            return ((LocationProto$MotionStateRequest) this.instance).getRequestIdBytes();
        }

        public Builder setDuration(int i) {
            copyOnWrite();
            ((LocationProto$MotionStateRequest) this.instance).setDuration(i);
            return this;
        }

        public Builder setRequestId(String str) {
            copyOnWrite();
            ((LocationProto$MotionStateRequest) this.instance).setRequestId(str);
            return this;
        }

        public Builder setRequestIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LocationProto$MotionStateRequest) this.instance).setRequestIdBytes(byteString);
            return this;
        }

        private Builder() {
            super(LocationProto$MotionStateRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        LocationProto$MotionStateRequest locationProto$MotionStateRequest = new LocationProto$MotionStateRequest();
        DEFAULT_INSTANCE = locationProto$MotionStateRequest;
        GeneratedMessageLite.registerDefaultInstance(LocationProto$MotionStateRequest.class, locationProto$MotionStateRequest);
    }

    private LocationProto$MotionStateRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDuration() {
        this.duration_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestId() {
        this.requestId_ = getDefaultInstance().getRequestId();
    }

    public static LocationProto$MotionStateRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LocationProto$MotionStateRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocationProto$MotionStateRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LocationProto$MotionStateRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDuration(int i) {
        this.duration_ = i;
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
        int i = a0b.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LocationProto$MotionStateRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\u000b", new Object[]{"requestId_", "duration_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LocationProto$MotionStateRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LocationProto$MotionStateRequest.class) {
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

    @Override // com.heytap.health.protocol.location.LocationProto$MotionStateRequestOrBuilder
    public int getDuration() {
        return this.duration_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$MotionStateRequestOrBuilder
    public String getRequestId() {
        return this.requestId_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$MotionStateRequestOrBuilder
    public ByteString getRequestIdBytes() {
        return ByteString.copyFromUtf8(this.requestId_);
    }

    public static Builder newBuilder(LocationProto$MotionStateRequest locationProto$MotionStateRequest) {
        return DEFAULT_INSTANCE.createBuilder(locationProto$MotionStateRequest);
    }

    public static LocationProto$MotionStateRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LocationProto$MotionStateRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LocationProto$MotionStateRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LocationProto$MotionStateRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LocationProto$MotionStateRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LocationProto$MotionStateRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LocationProto$MotionStateRequest parseFrom(InputStream inputStream) throws IOException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocationProto$MotionStateRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LocationProto$MotionStateRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LocationProto$MotionStateRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$MotionStateRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
