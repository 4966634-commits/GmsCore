package com.heytap.health.protocol.device_breeno;

import androidx.camera.video.AudioStats;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.br5;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class DeviceBreenoProto$BreenoLocationInfo extends GeneratedMessageLite<DeviceBreenoProto$BreenoLocationInfo, Builder> implements DeviceBreenoProto$BreenoLocationInfoOrBuilder {
    public static final int ADDRESS_FIELD_NUMBER = 6;
    public static final int CANLOCATION_FIELD_NUMBER = 7;
    public static final int CITY_FIELD_NUMBER = 4;
    private static final DeviceBreenoProto$BreenoLocationInfo DEFAULT_INSTANCE;
    public static final int DISTRICT_FIELD_NUMBER = 5;
    public static final int LATITUDE_FIELD_NUMBER = 1;
    public static final int LONGITUDE_FIELD_NUMBER = 2;
    private static volatile Parser<DeviceBreenoProto$BreenoLocationInfo> PARSER = null;
    public static final int PROVINCE_FIELD_NUMBER = 3;
    private boolean canLocation_;
    private double latitude_;
    private double longitude_;
    private String province_ = "";
    private String city_ = "";
    private String district_ = "";
    private String address_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DeviceBreenoProto$BreenoLocationInfo, Builder> implements DeviceBreenoProto$BreenoLocationInfoOrBuilder {
        public Builder clearAddress() {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).clearAddress();
            return this;
        }

        public Builder clearCanLocation() {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).clearCanLocation();
            return this;
        }

        public Builder clearCity() {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).clearCity();
            return this;
        }

        public Builder clearDistrict() {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).clearDistrict();
            return this;
        }

        public Builder clearLatitude() {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).clearLatitude();
            return this;
        }

        public Builder clearLongitude() {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).clearLongitude();
            return this;
        }

        public Builder clearProvince() {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).clearProvince();
            return this;
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
        public String getAddress() {
            return ((DeviceBreenoProto$BreenoLocationInfo) this.instance).getAddress();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
        public ByteString getAddressBytes() {
            return ((DeviceBreenoProto$BreenoLocationInfo) this.instance).getAddressBytes();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
        public boolean getCanLocation() {
            return ((DeviceBreenoProto$BreenoLocationInfo) this.instance).getCanLocation();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
        public String getCity() {
            return ((DeviceBreenoProto$BreenoLocationInfo) this.instance).getCity();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
        public ByteString getCityBytes() {
            return ((DeviceBreenoProto$BreenoLocationInfo) this.instance).getCityBytes();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
        public String getDistrict() {
            return ((DeviceBreenoProto$BreenoLocationInfo) this.instance).getDistrict();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
        public ByteString getDistrictBytes() {
            return ((DeviceBreenoProto$BreenoLocationInfo) this.instance).getDistrictBytes();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
        public double getLatitude() {
            return ((DeviceBreenoProto$BreenoLocationInfo) this.instance).getLatitude();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
        public double getLongitude() {
            return ((DeviceBreenoProto$BreenoLocationInfo) this.instance).getLongitude();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
        public String getProvince() {
            return ((DeviceBreenoProto$BreenoLocationInfo) this.instance).getProvince();
        }

        @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
        public ByteString getProvinceBytes() {
            return ((DeviceBreenoProto$BreenoLocationInfo) this.instance).getProvinceBytes();
        }

        public Builder setAddress(String str) {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).setAddress(str);
            return this;
        }

        public Builder setAddressBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).setAddressBytes(byteString);
            return this;
        }

        public Builder setCanLocation(boolean z) {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).setCanLocation(z);
            return this;
        }

        public Builder setCity(String str) {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).setCity(str);
            return this;
        }

        public Builder setCityBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).setCityBytes(byteString);
            return this;
        }

        public Builder setDistrict(String str) {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).setDistrict(str);
            return this;
        }

        public Builder setDistrictBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).setDistrictBytes(byteString);
            return this;
        }

        public Builder setLatitude(double d) {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).setLatitude(d);
            return this;
        }

        public Builder setLongitude(double d) {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).setLongitude(d);
            return this;
        }

        public Builder setProvince(String str) {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).setProvince(str);
            return this;
        }

        public Builder setProvinceBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DeviceBreenoProto$BreenoLocationInfo) this.instance).setProvinceBytes(byteString);
            return this;
        }

        private Builder() {
            super(DeviceBreenoProto$BreenoLocationInfo.DEFAULT_INSTANCE);
        }
    }

    static {
        DeviceBreenoProto$BreenoLocationInfo deviceBreenoProto$BreenoLocationInfo = new DeviceBreenoProto$BreenoLocationInfo();
        DEFAULT_INSTANCE = deviceBreenoProto$BreenoLocationInfo;
        GeneratedMessageLite.registerDefaultInstance(DeviceBreenoProto$BreenoLocationInfo.class, deviceBreenoProto$BreenoLocationInfo);
    }

    private DeviceBreenoProto$BreenoLocationInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAddress() {
        this.address_ = getDefaultInstance().getAddress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCanLocation() {
        this.canLocation_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCity() {
        this.city_ = getDefaultInstance().getCity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDistrict() {
        this.district_ = getDefaultInstance().getDistrict();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLatitude() {
        this.latitude_ = AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLongitude() {
        this.longitude_ = AudioStats.AUDIO_AMPLITUDE_NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProvince() {
        this.province_ = getDefaultInstance().getProvince();
    }

    public static DeviceBreenoProto$BreenoLocationInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DeviceBreenoProto$BreenoLocationInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAddress(String str) {
        str.getClass();
        this.address_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAddressBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.address_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCanLocation(boolean z) {
        this.canLocation_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCity(String str) {
        str.getClass();
        this.city_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCityBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.city_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDistrict(String str) {
        str.getClass();
        this.district_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDistrictBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.district_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLatitude(double d) {
        this.latitude_ = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLongitude(double d) {
        this.longitude_ = d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProvince(String str) {
        str.getClass();
        this.province_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProvinceBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.province_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = br5.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new DeviceBreenoProto$BreenoLocationInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0000\u0002\u0000\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007\u0007", new Object[]{"latitude_", "longitude_", "province_", "city_", "district_", "address_", "canLocation_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DeviceBreenoProto$BreenoLocationInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DeviceBreenoProto$BreenoLocationInfo.class) {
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

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
    public String getAddress() {
        return this.address_;
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
    public ByteString getAddressBytes() {
        return ByteString.copyFromUtf8(this.address_);
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
    public boolean getCanLocation() {
        return this.canLocation_;
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
    public String getCity() {
        return this.city_;
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
    public ByteString getCityBytes() {
        return ByteString.copyFromUtf8(this.city_);
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
    public String getDistrict() {
        return this.district_;
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
    public ByteString getDistrictBytes() {
        return ByteString.copyFromUtf8(this.district_);
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
    public double getLatitude() {
        return this.latitude_;
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
    public double getLongitude() {
        return this.longitude_;
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
    public String getProvince() {
        return this.province_;
    }

    @Override // com.heytap.health.protocol.device_breeno.DeviceBreenoProto$BreenoLocationInfoOrBuilder
    public ByteString getProvinceBytes() {
        return ByteString.copyFromUtf8(this.province_);
    }

    public static Builder newBuilder(DeviceBreenoProto$BreenoLocationInfo deviceBreenoProto$BreenoLocationInfo) {
        return DEFAULT_INSTANCE.createBuilder(deviceBreenoProto$BreenoLocationInfo);
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseFrom(InputStream inputStream) throws IOException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DeviceBreenoProto$BreenoLocationInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceBreenoProto$BreenoLocationInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
