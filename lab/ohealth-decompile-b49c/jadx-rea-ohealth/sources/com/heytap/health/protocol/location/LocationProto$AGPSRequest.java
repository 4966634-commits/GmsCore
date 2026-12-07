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
public final class LocationProto$AGPSRequest extends GeneratedMessageLite<LocationProto$AGPSRequest, Builder> implements LocationProto$AGPSRequestOrBuilder {
    public static final int COMBO_FIELD_NUMBER = 3;
    private static final LocationProto$AGPSRequest DEFAULT_INSTANCE;
    public static final int ENDTIME_FIELD_NUMBER = 5;
    public static final int FORMAT_FIELD_NUMBER = 2;
    public static final int MODEL_FIELD_NUMBER = 1;
    private static volatile Parser<LocationProto$AGPSRequest> PARSER = null;
    public static final int STARTTIME_FIELD_NUMBER = 4;
    public static final int TIMEUNIT_FIELD_NUMBER = 6;
    private int combo_;
    private int endTime_;
    private int startTime_;
    private int timeUnit_;
    private String model_ = "";
    private String format_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<LocationProto$AGPSRequest, Builder> implements LocationProto$AGPSRequestOrBuilder {
        public Builder clearCombo() {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).clearCombo();
            return this;
        }

        public Builder clearEndTime() {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).clearEndTime();
            return this;
        }

        public Builder clearFormat() {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).clearFormat();
            return this;
        }

        public Builder clearModel() {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).clearModel();
            return this;
        }

        public Builder clearStartTime() {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).clearStartTime();
            return this;
        }

        public Builder clearTimeUnit() {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).clearTimeUnit();
            return this;
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
        public int getCombo() {
            return ((LocationProto$AGPSRequest) this.instance).getCombo();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
        public int getEndTime() {
            return ((LocationProto$AGPSRequest) this.instance).getEndTime();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
        public String getFormat() {
            return ((LocationProto$AGPSRequest) this.instance).getFormat();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
        public ByteString getFormatBytes() {
            return ((LocationProto$AGPSRequest) this.instance).getFormatBytes();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
        public String getModel() {
            return ((LocationProto$AGPSRequest) this.instance).getModel();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
        public ByteString getModelBytes() {
            return ((LocationProto$AGPSRequest) this.instance).getModelBytes();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
        public int getStartTime() {
            return ((LocationProto$AGPSRequest) this.instance).getStartTime();
        }

        @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
        public int getTimeUnit() {
            return ((LocationProto$AGPSRequest) this.instance).getTimeUnit();
        }

        public Builder setCombo(int i) {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).setCombo(i);
            return this;
        }

        public Builder setEndTime(int i) {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).setEndTime(i);
            return this;
        }

        public Builder setFormat(String str) {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).setFormat(str);
            return this;
        }

        public Builder setFormatBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).setFormatBytes(byteString);
            return this;
        }

        public Builder setModel(String str) {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).setModel(str);
            return this;
        }

        public Builder setModelBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).setModelBytes(byteString);
            return this;
        }

        public Builder setStartTime(int i) {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).setStartTime(i);
            return this;
        }

        public Builder setTimeUnit(int i) {
            copyOnWrite();
            ((LocationProto$AGPSRequest) this.instance).setTimeUnit(i);
            return this;
        }

        private Builder() {
            super(LocationProto$AGPSRequest.DEFAULT_INSTANCE);
        }
    }

    static {
        LocationProto$AGPSRequest locationProto$AGPSRequest = new LocationProto$AGPSRequest();
        DEFAULT_INSTANCE = locationProto$AGPSRequest;
        GeneratedMessageLite.registerDefaultInstance(LocationProto$AGPSRequest.class, locationProto$AGPSRequest);
    }

    private LocationProto$AGPSRequest() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCombo() {
        this.combo_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEndTime() {
        this.endTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFormat() {
        this.format_ = getDefaultInstance().getFormat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearModel() {
        this.model_ = getDefaultInstance().getModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStartTime() {
        this.startTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimeUnit() {
        this.timeUnit_ = 0;
    }

    public static LocationProto$AGPSRequest getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LocationProto$AGPSRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocationProto$AGPSRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LocationProto$AGPSRequest> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCombo(int i) {
        this.combo_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEndTime(int i) {
        this.endTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFormat(String str) {
        str.getClass();
        this.format_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFormatBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.format_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setModel(String str) {
        str.getClass();
        this.model_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setModelBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.model_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStartTime(int i) {
        this.startTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeUnit(int i) {
        this.timeUnit_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = a0b.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LocationProto$AGPSRequest();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u000b\u0004\u000b\u0005\u000b\u0006\u000b", new Object[]{"model_", "format_", "combo_", "startTime_", "endTime_", "timeUnit_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LocationProto$AGPSRequest> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LocationProto$AGPSRequest.class) {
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

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
    public int getCombo() {
        return this.combo_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
    public int getEndTime() {
        return this.endTime_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
    public String getFormat() {
        return this.format_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
    public ByteString getFormatBytes() {
        return ByteString.copyFromUtf8(this.format_);
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
    public String getModel() {
        return this.model_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
    public ByteString getModelBytes() {
        return ByteString.copyFromUtf8(this.model_);
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
    public int getStartTime() {
        return this.startTime_;
    }

    @Override // com.heytap.health.protocol.location.LocationProto$AGPSRequestOrBuilder
    public int getTimeUnit() {
        return this.timeUnit_;
    }

    public static Builder newBuilder(LocationProto$AGPSRequest locationProto$AGPSRequest) {
        return DEFAULT_INSTANCE.createBuilder(locationProto$AGPSRequest);
    }

    public static LocationProto$AGPSRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LocationProto$AGPSRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LocationProto$AGPSRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static LocationProto$AGPSRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LocationProto$AGPSRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LocationProto$AGPSRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LocationProto$AGPSRequest parseFrom(InputStream inputStream) throws IOException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LocationProto$AGPSRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LocationProto$AGPSRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LocationProto$AGPSRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocationProto$AGPSRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
