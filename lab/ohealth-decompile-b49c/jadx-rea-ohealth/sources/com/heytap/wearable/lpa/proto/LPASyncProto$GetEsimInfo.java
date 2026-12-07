package com.heytap.wearable.lpa.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.wearable.lpa.proto.LPASyncProto$LPAProfile;
import com.oplus.aiunit.vision.rpa;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class LPASyncProto$GetEsimInfo extends GeneratedMessageLite<LPASyncProto$GetEsimInfo, Builder> implements LPASyncProto$GetEsimInfoOrBuilder {
    private static final LPASyncProto$GetEsimInfo DEFAULT_INSTANCE;
    public static final int DEVICE_BATTERY_FIELD_NUMBER = 9;
    public static final int DEVICE_IMEI_FIELD_NUMBER = 3;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 5;
    public static final int DEVICE_SN_FIELD_NUMBER = 4;
    public static final int DEVICE_TYPE_FIELD_NUMBER = 6;
    public static final int ESIM_EID_FIELD_NUMBER = 2;
    public static final int NETWORK_STATUS_FIELD_NUMBER = 8;
    private static volatile Parser<LPASyncProto$GetEsimInfo> PARSER = null;
    public static final int PROFILE_DATA_FIELD_NUMBER = 7;
    public static final int RESULTCODE_FIELD_NUMBER = 1;
    private int deviceBattery_;
    private int deviceType_;
    private int networkStatus_;
    private int resultCode_;
    private String esimEid_ = "";
    private String deviceImei_ = "";
    private String deviceSn_ = "";
    private String deviceModel_ = "";
    private Internal.ProtobufList<LPASyncProto$LPAProfile> profileData_ = GeneratedMessageLite.emptyProtobufList();

    public static final class Builder extends GeneratedMessageLite.Builder<LPASyncProto$GetEsimInfo, Builder> implements LPASyncProto$GetEsimInfoOrBuilder {
        public Builder addAllProfileData(Iterable<? extends LPASyncProto$LPAProfile> iterable) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).addAllProfileData(iterable);
            return this;
        }

        public Builder addProfileData(LPASyncProto$LPAProfile lPASyncProto$LPAProfile) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).addProfileData(lPASyncProto$LPAProfile);
            return this;
        }

        public Builder clearDeviceBattery() {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).clearDeviceBattery();
            return this;
        }

        public Builder clearDeviceImei() {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).clearDeviceImei();
            return this;
        }

        public Builder clearDeviceModel() {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).clearDeviceModel();
            return this;
        }

        public Builder clearDeviceSn() {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).clearDeviceSn();
            return this;
        }

        public Builder clearDeviceType() {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).clearDeviceType();
            return this;
        }

        public Builder clearEsimEid() {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).clearEsimEid();
            return this;
        }

        public Builder clearNetworkStatus() {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).clearNetworkStatus();
            return this;
        }

        public Builder clearProfileData() {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).clearProfileData();
            return this;
        }

        public Builder clearResultCode() {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).clearResultCode();
            return this;
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public int getDeviceBattery() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getDeviceBattery();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public String getDeviceImei() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getDeviceImei();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public ByteString getDeviceImeiBytes() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getDeviceImeiBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public String getDeviceModel() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getDeviceModel();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public ByteString getDeviceModelBytes() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getDeviceModelBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public String getDeviceSn() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getDeviceSn();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public ByteString getDeviceSnBytes() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getDeviceSnBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public int getDeviceType() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getDeviceType();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public String getEsimEid() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getEsimEid();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public ByteString getEsimEidBytes() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getEsimEidBytes();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public int getNetworkStatus() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getNetworkStatus();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public LPASyncProto$LPAProfile getProfileData(int i) {
            return ((LPASyncProto$GetEsimInfo) this.instance).getProfileData(i);
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public int getProfileDataCount() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getProfileDataCount();
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public List<LPASyncProto$LPAProfile> getProfileDataList() {
            return Collections.unmodifiableList(((LPASyncProto$GetEsimInfo) this.instance).getProfileDataList());
        }

        @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
        public int getResultCode() {
            return ((LPASyncProto$GetEsimInfo) this.instance).getResultCode();
        }

        public Builder removeProfileData(int i) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).removeProfileData(i);
            return this;
        }

        public Builder setDeviceBattery(int i) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setDeviceBattery(i);
            return this;
        }

        public Builder setDeviceImei(String str) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setDeviceImei(str);
            return this;
        }

        public Builder setDeviceImeiBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setDeviceImeiBytes(byteString);
            return this;
        }

        public Builder setDeviceModel(String str) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setDeviceModel(str);
            return this;
        }

        public Builder setDeviceModelBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setDeviceModelBytes(byteString);
            return this;
        }

        public Builder setDeviceSn(String str) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setDeviceSn(str);
            return this;
        }

        public Builder setDeviceSnBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setDeviceSnBytes(byteString);
            return this;
        }

        public Builder setDeviceType(int i) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setDeviceType(i);
            return this;
        }

        public Builder setEsimEid(String str) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setEsimEid(str);
            return this;
        }

        public Builder setEsimEidBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setEsimEidBytes(byteString);
            return this;
        }

        public Builder setNetworkStatus(int i) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setNetworkStatus(i);
            return this;
        }

        public Builder setProfileData(int i, LPASyncProto$LPAProfile lPASyncProto$LPAProfile) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setProfileData(i, lPASyncProto$LPAProfile);
            return this;
        }

        public Builder setResultCode(int i) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setResultCode(i);
            return this;
        }

        private Builder() {
            super(LPASyncProto$GetEsimInfo.DEFAULT_INSTANCE);
        }

        public Builder addProfileData(int i, LPASyncProto$LPAProfile lPASyncProto$LPAProfile) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).addProfileData(i, lPASyncProto$LPAProfile);
            return this;
        }

        public Builder setProfileData(int i, LPASyncProto$LPAProfile.Builder builder) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).setProfileData(i, builder.build());
            return this;
        }

        public Builder addProfileData(LPASyncProto$LPAProfile.Builder builder) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).addProfileData(builder.build());
            return this;
        }

        public Builder addProfileData(int i, LPASyncProto$LPAProfile.Builder builder) {
            copyOnWrite();
            ((LPASyncProto$GetEsimInfo) this.instance).addProfileData(i, builder.build());
            return this;
        }
    }

    static {
        LPASyncProto$GetEsimInfo lPASyncProto$GetEsimInfo = new LPASyncProto$GetEsimInfo();
        DEFAULT_INSTANCE = lPASyncProto$GetEsimInfo;
        GeneratedMessageLite.registerDefaultInstance(LPASyncProto$GetEsimInfo.class, lPASyncProto$GetEsimInfo);
    }

    private LPASyncProto$GetEsimInfo() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllProfileData(Iterable<? extends LPASyncProto$LPAProfile> iterable) {
        ensureProfileDataIsMutable();
        AbstractMessageLite.addAll((Iterable) iterable, (List) this.profileData_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProfileData(LPASyncProto$LPAProfile lPASyncProto$LPAProfile) {
        lPASyncProto$LPAProfile.getClass();
        ensureProfileDataIsMutable();
        this.profileData_.add(lPASyncProto$LPAProfile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceBattery() {
        this.deviceBattery_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceImei() {
        this.deviceImei_ = getDefaultInstance().getDeviceImei();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceModel() {
        this.deviceModel_ = getDefaultInstance().getDeviceModel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceSn() {
        this.deviceSn_ = getDefaultInstance().getDeviceSn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceType() {
        this.deviceType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEsimEid() {
        this.esimEid_ = getDefaultInstance().getEsimEid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNetworkStatus() {
        this.networkStatus_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProfileData() {
        this.profileData_ = GeneratedMessageLite.emptyProtobufList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResultCode() {
        this.resultCode_ = 0;
    }

    private void ensureProfileDataIsMutable() {
        Internal.ProtobufList<LPASyncProto$LPAProfile> protobufList = this.profileData_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.profileData_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static LPASyncProto$GetEsimInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static LPASyncProto$GetEsimInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$GetEsimInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<LPASyncProto$GetEsimInfo> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeProfileData(int i) {
        ensureProfileDataIsMutable();
        this.profileData_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceBattery(int i) {
        this.deviceBattery_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceImei(String str) {
        str.getClass();
        this.deviceImei_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceImeiBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceImei_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceModel(String str) {
        str.getClass();
        this.deviceModel_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceModelBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceModel_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceSn(String str) {
        str.getClass();
        this.deviceSn_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceSnBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceSn_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceType(int i) {
        this.deviceType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEsimEid(String str) {
        str.getClass();
        this.esimEid_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEsimEidBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.esimEid_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNetworkStatus(int i) {
        this.networkStatus_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProfileData(int i, LPASyncProto$LPAProfile lPASyncProto$LPAProfile) {
        lPASyncProto$LPAProfile.getClass();
        ensureProfileDataIsMutable();
        this.profileData_.set(i, lPASyncProto$LPAProfile);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResultCode(int i) {
        this.resultCode_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = rpa.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new LPASyncProto$GetEsimInfo();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006\u0004\u0007\u001b\b\u0004\t\u0004", new Object[]{"resultCode_", "esimEid_", "deviceImei_", "deviceSn_", "deviceModel_", "deviceType_", "profileData_", LPASyncProto$LPAProfile.class, "networkStatus_", "deviceBattery_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<LPASyncProto$GetEsimInfo> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (LPASyncProto$GetEsimInfo.class) {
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

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public int getDeviceBattery() {
        return this.deviceBattery_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public String getDeviceImei() {
        return this.deviceImei_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public ByteString getDeviceImeiBytes() {
        return ByteString.copyFromUtf8(this.deviceImei_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public String getDeviceModel() {
        return this.deviceModel_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public ByteString getDeviceModelBytes() {
        return ByteString.copyFromUtf8(this.deviceModel_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public String getDeviceSn() {
        return this.deviceSn_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public ByteString getDeviceSnBytes() {
        return ByteString.copyFromUtf8(this.deviceSn_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public int getDeviceType() {
        return this.deviceType_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public String getEsimEid() {
        return this.esimEid_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public ByteString getEsimEidBytes() {
        return ByteString.copyFromUtf8(this.esimEid_);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public int getNetworkStatus() {
        return this.networkStatus_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public LPASyncProto$LPAProfile getProfileData(int i) {
        return this.profileData_.get(i);
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public int getProfileDataCount() {
        return this.profileData_.size();
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public List<LPASyncProto$LPAProfile> getProfileDataList() {
        return this.profileData_;
    }

    public LPASyncProto$LPAProfileOrBuilder getProfileDataOrBuilder(int i) {
        return this.profileData_.get(i);
    }

    public List<? extends LPASyncProto$LPAProfileOrBuilder> getProfileDataOrBuilderList() {
        return this.profileData_;
    }

    @Override // com.heytap.wearable.lpa.proto.LPASyncProto$GetEsimInfoOrBuilder
    public int getResultCode() {
        return this.resultCode_;
    }

    public static Builder newBuilder(LPASyncProto$GetEsimInfo lPASyncProto$GetEsimInfo) {
        return DEFAULT_INSTANCE.createBuilder(lPASyncProto$GetEsimInfo);
    }

    public static LPASyncProto$GetEsimInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$GetEsimInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static LPASyncProto$GetEsimInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProfileData(int i, LPASyncProto$LPAProfile lPASyncProto$LPAProfile) {
        lPASyncProto$LPAProfile.getClass();
        ensureProfileDataIsMutable();
        this.profileData_.add(i, lPASyncProto$LPAProfile);
    }

    public static LPASyncProto$GetEsimInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static LPASyncProto$GetEsimInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static LPASyncProto$GetEsimInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static LPASyncProto$GetEsimInfo parseFrom(InputStream inputStream) throws IOException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static LPASyncProto$GetEsimInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static LPASyncProto$GetEsimInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static LPASyncProto$GetEsimInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LPASyncProto$GetEsimInfo) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
