package com.heytap.wearable.watchnetnumber.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.google.protobuf.StringValue;
import com.heytap.wearable.watchnetnumber.proto.WNNProto$MarkerData;
import com.oplus.aiunit.vision.xqo;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class WNNProto$RecognitionNumber extends GeneratedMessageLite<WNNProto$RecognitionNumber, Builder> implements WNNProto$RecognitionNumberOrBuilder {
    public static final int ADDRESS_FIELD_NUMBER = 3;
    private static final WNNProto$RecognitionNumber DEFAULT_INSTANCE;
    public static final int LOGO_FIELD_NUMBER = 2;
    public static final int MARKERDATA_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile Parser<WNNProto$RecognitionNumber> PARSER;
    private StringValue address_;
    private int bitField0_;
    private StringValue logo_;
    private WNNProto$MarkerData markerData_;
    private StringValue name_;

    public static final class Builder extends GeneratedMessageLite.Builder<WNNProto$RecognitionNumber, Builder> implements WNNProto$RecognitionNumberOrBuilder {
        public Builder clearAddress() {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).clearAddress();
            return this;
        }

        public Builder clearLogo() {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).clearLogo();
            return this;
        }

        public Builder clearMarkerData() {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).clearMarkerData();
            return this;
        }

        public Builder clearName() {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).clearName();
            return this;
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
        public StringValue getAddress() {
            return ((WNNProto$RecognitionNumber) this.instance).getAddress();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
        public StringValue getLogo() {
            return ((WNNProto$RecognitionNumber) this.instance).getLogo();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
        public WNNProto$MarkerData getMarkerData() {
            return ((WNNProto$RecognitionNumber) this.instance).getMarkerData();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
        public StringValue getName() {
            return ((WNNProto$RecognitionNumber) this.instance).getName();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
        public boolean hasAddress() {
            return ((WNNProto$RecognitionNumber) this.instance).hasAddress();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
        public boolean hasLogo() {
            return ((WNNProto$RecognitionNumber) this.instance).hasLogo();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
        public boolean hasMarkerData() {
            return ((WNNProto$RecognitionNumber) this.instance).hasMarkerData();
        }

        @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
        public boolean hasName() {
            return ((WNNProto$RecognitionNumber) this.instance).hasName();
        }

        public Builder mergeAddress(StringValue stringValue) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).mergeAddress(stringValue);
            return this;
        }

        public Builder mergeLogo(StringValue stringValue) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).mergeLogo(stringValue);
            return this;
        }

        public Builder mergeMarkerData(WNNProto$MarkerData wNNProto$MarkerData) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).mergeMarkerData(wNNProto$MarkerData);
            return this;
        }

        public Builder mergeName(StringValue stringValue) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).mergeName(stringValue);
            return this;
        }

        public Builder setAddress(StringValue stringValue) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).setAddress(stringValue);
            return this;
        }

        public Builder setLogo(StringValue stringValue) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).setLogo(stringValue);
            return this;
        }

        public Builder setMarkerData(WNNProto$MarkerData wNNProto$MarkerData) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).setMarkerData(wNNProto$MarkerData);
            return this;
        }

        public Builder setName(StringValue stringValue) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).setName(stringValue);
            return this;
        }

        private Builder() {
            super(WNNProto$RecognitionNumber.DEFAULT_INSTANCE);
        }

        public Builder setAddress(StringValue.Builder builder) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).setAddress(builder.build());
            return this;
        }

        public Builder setLogo(StringValue.Builder builder) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).setLogo(builder.build());
            return this;
        }

        public Builder setMarkerData(WNNProto$MarkerData.Builder builder) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).setMarkerData(builder.build());
            return this;
        }

        public Builder setName(StringValue.Builder builder) {
            copyOnWrite();
            ((WNNProto$RecognitionNumber) this.instance).setName(builder.build());
            return this;
        }
    }

    static {
        WNNProto$RecognitionNumber wNNProto$RecognitionNumber = new WNNProto$RecognitionNumber();
        DEFAULT_INSTANCE = wNNProto$RecognitionNumber;
        GeneratedMessageLite.registerDefaultInstance(WNNProto$RecognitionNumber.class, wNNProto$RecognitionNumber);
    }

    private WNNProto$RecognitionNumber() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAddress() {
        this.address_ = null;
        this.bitField0_ &= -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLogo() {
        this.logo_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMarkerData() {
        this.markerData_ = null;
        this.bitField0_ &= -9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = null;
        this.bitField0_ &= -2;
    }

    public static WNNProto$RecognitionNumber getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAddress(StringValue stringValue) {
        stringValue.getClass();
        StringValue stringValue2 = this.address_;
        if (stringValue2 == null || stringValue2 == StringValue.getDefaultInstance()) {
            this.address_ = stringValue;
        } else {
            this.address_ = StringValue.newBuilder(this.address_).mergeFrom(stringValue).buildPartial();
        }
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeLogo(StringValue stringValue) {
        stringValue.getClass();
        StringValue stringValue2 = this.logo_;
        if (stringValue2 == null || stringValue2 == StringValue.getDefaultInstance()) {
            this.logo_ = stringValue;
        } else {
            this.logo_ = StringValue.newBuilder(this.logo_).mergeFrom(stringValue).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMarkerData(WNNProto$MarkerData wNNProto$MarkerData) {
        wNNProto$MarkerData.getClass();
        WNNProto$MarkerData wNNProto$MarkerData2 = this.markerData_;
        if (wNNProto$MarkerData2 == null || wNNProto$MarkerData2 == WNNProto$MarkerData.getDefaultInstance()) {
            this.markerData_ = wNNProto$MarkerData;
        } else {
            this.markerData_ = WNNProto$MarkerData.newBuilder(this.markerData_).mergeFrom((WNNProto$MarkerData.Builder) wNNProto$MarkerData).buildPartial();
        }
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeName(StringValue stringValue) {
        stringValue.getClass();
        StringValue stringValue2 = this.name_;
        if (stringValue2 == null || stringValue2 == StringValue.getDefaultInstance()) {
            this.name_ = stringValue;
        } else {
            this.name_ = StringValue.newBuilder(this.name_).mergeFrom(stringValue).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static WNNProto$RecognitionNumber parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WNNProto$RecognitionNumber parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<WNNProto$RecognitionNumber> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAddress(StringValue stringValue) {
        stringValue.getClass();
        this.address_ = stringValue;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLogo(StringValue stringValue) {
        stringValue.getClass();
        this.logo_ = stringValue;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMarkerData(WNNProto$MarkerData wNNProto$MarkerData) {
        wNNProto$MarkerData.getClass();
        this.markerData_ = wNNProto$MarkerData;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(StringValue stringValue) {
        stringValue.getClass();
        this.name_ = stringValue;
        this.bitField0_ |= 1;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = xqo.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new WNNProto$RecognitionNumber();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"bitField0_", "name_", "logo_", "address_", "markerData_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<WNNProto$RecognitionNumber> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (WNNProto$RecognitionNumber.class) {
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

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
    public StringValue getAddress() {
        StringValue stringValue = this.address_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
    public StringValue getLogo() {
        StringValue stringValue = this.logo_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
    public WNNProto$MarkerData getMarkerData() {
        WNNProto$MarkerData wNNProto$MarkerData = this.markerData_;
        return wNNProto$MarkerData == null ? WNNProto$MarkerData.getDefaultInstance() : wNNProto$MarkerData;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
    public StringValue getName() {
        StringValue stringValue = this.name_;
        return stringValue == null ? StringValue.getDefaultInstance() : stringValue;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
    public boolean hasAddress() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
    public boolean hasLogo() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
    public boolean hasMarkerData() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.heytap.wearable.watchnetnumber.proto.WNNProto$RecognitionNumberOrBuilder
    public boolean hasName() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder(WNNProto$RecognitionNumber wNNProto$RecognitionNumber) {
        return DEFAULT_INSTANCE.createBuilder(wNNProto$RecognitionNumber);
    }

    public static WNNProto$RecognitionNumber parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WNNProto$RecognitionNumber parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static WNNProto$RecognitionNumber parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static WNNProto$RecognitionNumber parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static WNNProto$RecognitionNumber parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static WNNProto$RecognitionNumber parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static WNNProto$RecognitionNumber parseFrom(InputStream inputStream) throws IOException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static WNNProto$RecognitionNumber parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static WNNProto$RecognitionNumber parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static WNNProto$RecognitionNumber parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (WNNProto$RecognitionNumber) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
