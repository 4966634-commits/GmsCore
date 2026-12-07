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
public final class DMProto$DeviceInfoRequesterData extends GeneratedMessageLite<DMProto$DeviceInfoRequesterData, Builder> implements DMProto$DeviceInfoRequesterDataOrBuilder {
    public static final int BT_VERSION_FIELD_NUMBER = 5;
    public static final int COLOROSVERSION_FIELD_NUMBER = 14;
    private static final DMProto$DeviceInfoRequesterData DEFAULT_INSTANCE;
    public static final int DEVICE_BT_MAC_FIELD_NUMBER = 1;
    public static final int DEVICE_IMEI_FIELD_NUMBER = 6;
    public static final int DEVICE_MODEL_FIELD_NUMBER = 10;
    public static final int DEVICE_NAME_FIELD_NUMBER = 11;
    public static final int DEVICE_NODE_FIELD_NUMBER = 13;
    public static final int DEVICE_OPENSOURCE_VERSION_FIELD_NUMBER = 8;
    public static final int DEVICE_PHONE_NUMBER_FIELD_NUMBER = 4;
    public static final int DEVICE_SN_FIELD_NUMBER = 9;
    public static final int DEVICE_SOFT_VERSION_FIELD_NUMBER = 7;
    public static final int DEVICE_TYPE_FIELD_NUMBER = 2;
    public static final int DEVICE_VERSION_FIELD_NUMBER = 3;
    public static final int LINKAGE_PHONE_FIELD_NUMBER = 12;
    private static volatile Parser<DMProto$DeviceInfoRequesterData> PARSER;
    private int colorOsVersion_;
    private int deviceType_;
    private int linkagePhone_;
    private String deviceBtMac_ = "";
    private String deviceVersion_ = "";
    private String devicePhoneNumber_ = "";
    private String bTVersion_ = "";
    private String deviceImei_ = "";
    private String deviceSoftVersion_ = "";
    private String deviceOpensourceVersion_ = "";
    private String deviceSn_ = "";
    private String deviceModel_ = "";
    private String deviceName_ = "";
    private String deviceNode_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<DMProto$DeviceInfoRequesterData, Builder> implements DMProto$DeviceInfoRequesterDataOrBuilder {
        public Builder clearBTVersion() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearBTVersion();
            return this;
        }

        public Builder clearColorOsVersion() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearColorOsVersion();
            return this;
        }

        public Builder clearDeviceBtMac() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearDeviceBtMac();
            return this;
        }

        public Builder clearDeviceImei() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearDeviceImei();
            return this;
        }

        public Builder clearDeviceModel() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearDeviceModel();
            return this;
        }

        public Builder clearDeviceName() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearDeviceName();
            return this;
        }

        public Builder clearDeviceNode() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearDeviceNode();
            return this;
        }

        public Builder clearDeviceOpensourceVersion() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearDeviceOpensourceVersion();
            return this;
        }

        public Builder clearDevicePhoneNumber() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearDevicePhoneNumber();
            return this;
        }

        public Builder clearDeviceSn() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearDeviceSn();
            return this;
        }

        public Builder clearDeviceSoftVersion() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearDeviceSoftVersion();
            return this;
        }

        public Builder clearDeviceType() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearDeviceType();
            return this;
        }

        public Builder clearDeviceVersion() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearDeviceVersion();
            return this;
        }

        public Builder clearLinkagePhone() {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).clearLinkagePhone();
            return this;
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public String getBTVersion() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getBTVersion();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public ByteString getBTVersionBytes() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getBTVersionBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public int getColorOsVersion() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getColorOsVersion();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public String getDeviceBtMac() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceBtMac();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public ByteString getDeviceBtMacBytes() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceBtMacBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public String getDeviceImei() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceImei();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public ByteString getDeviceImeiBytes() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceImeiBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public String getDeviceModel() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceModel();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public ByteString getDeviceModelBytes() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceModelBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public String getDeviceName() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceName();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public ByteString getDeviceNameBytes() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceNameBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public String getDeviceNode() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceNode();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public ByteString getDeviceNodeBytes() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceNodeBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public String getDeviceOpensourceVersion() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceOpensourceVersion();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public ByteString getDeviceOpensourceVersionBytes() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceOpensourceVersionBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public String getDevicePhoneNumber() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDevicePhoneNumber();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public ByteString getDevicePhoneNumberBytes() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDevicePhoneNumberBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public String getDeviceSn() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceSn();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public ByteString getDeviceSnBytes() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceSnBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public String getDeviceSoftVersion() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceSoftVersion();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public ByteString getDeviceSoftVersionBytes() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceSoftVersionBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public int getDeviceType() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceType();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public String getDeviceVersion() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceVersion();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public ByteString getDeviceVersionBytes() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getDeviceVersionBytes();
        }

        @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
        public int getLinkagePhone() {
            return ((DMProto$DeviceInfoRequesterData) this.instance).getLinkagePhone();
        }

        public Builder setBTVersion(String str) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setBTVersion(str);
            return this;
        }

        public Builder setBTVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setBTVersionBytes(byteString);
            return this;
        }

        public Builder setColorOsVersion(int i) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setColorOsVersion(i);
            return this;
        }

        public Builder setDeviceBtMac(String str) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceBtMac(str);
            return this;
        }

        public Builder setDeviceBtMacBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceBtMacBytes(byteString);
            return this;
        }

        public Builder setDeviceImei(String str) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceImei(str);
            return this;
        }

        public Builder setDeviceImeiBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceImeiBytes(byteString);
            return this;
        }

        public Builder setDeviceModel(String str) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceModel(str);
            return this;
        }

        public Builder setDeviceModelBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceModelBytes(byteString);
            return this;
        }

        public Builder setDeviceName(String str) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceName(str);
            return this;
        }

        public Builder setDeviceNameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceNameBytes(byteString);
            return this;
        }

        public Builder setDeviceNode(String str) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceNode(str);
            return this;
        }

        public Builder setDeviceNodeBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceNodeBytes(byteString);
            return this;
        }

        public Builder setDeviceOpensourceVersion(String str) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceOpensourceVersion(str);
            return this;
        }

        public Builder setDeviceOpensourceVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceOpensourceVersionBytes(byteString);
            return this;
        }

        public Builder setDevicePhoneNumber(String str) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDevicePhoneNumber(str);
            return this;
        }

        public Builder setDevicePhoneNumberBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDevicePhoneNumberBytes(byteString);
            return this;
        }

        public Builder setDeviceSn(String str) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceSn(str);
            return this;
        }

        public Builder setDeviceSnBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceSnBytes(byteString);
            return this;
        }

        public Builder setDeviceSoftVersion(String str) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceSoftVersion(str);
            return this;
        }

        public Builder setDeviceSoftVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceSoftVersionBytes(byteString);
            return this;
        }

        public Builder setDeviceType(int i) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceType(i);
            return this;
        }

        public Builder setDeviceVersion(String str) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceVersion(str);
            return this;
        }

        public Builder setDeviceVersionBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setDeviceVersionBytes(byteString);
            return this;
        }

        public Builder setLinkagePhone(int i) {
            copyOnWrite();
            ((DMProto$DeviceInfoRequesterData) this.instance).setLinkagePhone(i);
            return this;
        }

        private Builder() {
            super(DMProto$DeviceInfoRequesterData.DEFAULT_INSTANCE);
        }
    }

    static {
        DMProto$DeviceInfoRequesterData dMProto$DeviceInfoRequesterData = new DMProto$DeviceInfoRequesterData();
        DEFAULT_INSTANCE = dMProto$DeviceInfoRequesterData;
        GeneratedMessageLite.registerDefaultInstance(DMProto$DeviceInfoRequesterData.class, dMProto$DeviceInfoRequesterData);
    }

    private DMProto$DeviceInfoRequesterData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBTVersion() {
        this.bTVersion_ = getDefaultInstance().getBTVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearColorOsVersion() {
        this.colorOsVersion_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceBtMac() {
        this.deviceBtMac_ = getDefaultInstance().getDeviceBtMac();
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
    public void clearDeviceName() {
        this.deviceName_ = getDefaultInstance().getDeviceName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceNode() {
        this.deviceNode_ = getDefaultInstance().getDeviceNode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceOpensourceVersion() {
        this.deviceOpensourceVersion_ = getDefaultInstance().getDeviceOpensourceVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDevicePhoneNumber() {
        this.devicePhoneNumber_ = getDefaultInstance().getDevicePhoneNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceSn() {
        this.deviceSn_ = getDefaultInstance().getDeviceSn();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceSoftVersion() {
        this.deviceSoftVersion_ = getDefaultInstance().getDeviceSoftVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceType() {
        this.deviceType_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDeviceVersion() {
        this.deviceVersion_ = getDefaultInstance().getDeviceVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLinkagePhone() {
        this.linkagePhone_ = 0;
    }

    public static DMProto$DeviceInfoRequesterData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static DMProto$DeviceInfoRequesterData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$DeviceInfoRequesterData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<DMProto$DeviceInfoRequesterData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBTVersion(String str) {
        str.getClass();
        this.bTVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBTVersionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.bTVersion_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColorOsVersion(int i) {
        this.colorOsVersion_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceBtMac(String str) {
        str.getClass();
        this.deviceBtMac_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceBtMacBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceBtMac_ = byteString.toStringUtf8();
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
    public void setDeviceName(String str) {
        str.getClass();
        this.deviceName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceNameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceName_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceNode(String str) {
        str.getClass();
        this.deviceNode_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceNodeBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceNode_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceOpensourceVersion(String str) {
        str.getClass();
        this.deviceOpensourceVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceOpensourceVersionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceOpensourceVersion_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDevicePhoneNumber(String str) {
        str.getClass();
        this.devicePhoneNumber_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDevicePhoneNumberBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.devicePhoneNumber_ = byteString.toStringUtf8();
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
    public void setDeviceSoftVersion(String str) {
        str.getClass();
        this.deviceSoftVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceSoftVersionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceSoftVersion_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceType(int i) {
        this.deviceType_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceVersion(String str) {
        str.getClass();
        this.deviceVersion_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeviceVersionBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.deviceVersion_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLinkagePhone(int i) {
        this.linkagePhone_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        switch (hq4.a[methodToInvoke.ordinal()]) {
            case 1:
                return new DMProto$DeviceInfoRequesterData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u000e\u0000\u0000\u0001\u000e\u000e\u0000\u0000\u0000\u0001Ȉ\u0002\u000b\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000bȈ\f\u000b\rȈ\u000e\u0004", new Object[]{"deviceBtMac_", "deviceType_", "deviceVersion_", "devicePhoneNumber_", "bTVersion_", "deviceImei_", "deviceSoftVersion_", "deviceOpensourceVersion_", "deviceSn_", "deviceModel_", "deviceName_", "linkagePhone_", "deviceNode_", "colorOsVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<DMProto$DeviceInfoRequesterData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DMProto$DeviceInfoRequesterData.class) {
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

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public String getBTVersion() {
        return this.bTVersion_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public ByteString getBTVersionBytes() {
        return ByteString.copyFromUtf8(this.bTVersion_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public int getColorOsVersion() {
        return this.colorOsVersion_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public String getDeviceBtMac() {
        return this.deviceBtMac_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public ByteString getDeviceBtMacBytes() {
        return ByteString.copyFromUtf8(this.deviceBtMac_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public String getDeviceImei() {
        return this.deviceImei_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public ByteString getDeviceImeiBytes() {
        return ByteString.copyFromUtf8(this.deviceImei_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public String getDeviceModel() {
        return this.deviceModel_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public ByteString getDeviceModelBytes() {
        return ByteString.copyFromUtf8(this.deviceModel_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public String getDeviceName() {
        return this.deviceName_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public ByteString getDeviceNameBytes() {
        return ByteString.copyFromUtf8(this.deviceName_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public String getDeviceNode() {
        return this.deviceNode_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public ByteString getDeviceNodeBytes() {
        return ByteString.copyFromUtf8(this.deviceNode_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public String getDeviceOpensourceVersion() {
        return this.deviceOpensourceVersion_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public ByteString getDeviceOpensourceVersionBytes() {
        return ByteString.copyFromUtf8(this.deviceOpensourceVersion_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public String getDevicePhoneNumber() {
        return this.devicePhoneNumber_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public ByteString getDevicePhoneNumberBytes() {
        return ByteString.copyFromUtf8(this.devicePhoneNumber_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public String getDeviceSn() {
        return this.deviceSn_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public ByteString getDeviceSnBytes() {
        return ByteString.copyFromUtf8(this.deviceSn_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public String getDeviceSoftVersion() {
        return this.deviceSoftVersion_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public ByteString getDeviceSoftVersionBytes() {
        return ByteString.copyFromUtf8(this.deviceSoftVersion_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public int getDeviceType() {
        return this.deviceType_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public String getDeviceVersion() {
        return this.deviceVersion_;
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public ByteString getDeviceVersionBytes() {
        return ByteString.copyFromUtf8(this.deviceVersion_);
    }

    @Override // com.heytap.health.protocol.dm.DMProto$DeviceInfoRequesterDataOrBuilder
    public int getLinkagePhone() {
        return this.linkagePhone_;
    }

    public static Builder newBuilder(DMProto$DeviceInfoRequesterData dMProto$DeviceInfoRequesterData) {
        return DEFAULT_INSTANCE.createBuilder(dMProto$DeviceInfoRequesterData);
    }

    public static DMProto$DeviceInfoRequesterData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$DeviceInfoRequesterData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static DMProto$DeviceInfoRequesterData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static DMProto$DeviceInfoRequesterData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static DMProto$DeviceInfoRequesterData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static DMProto$DeviceInfoRequesterData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static DMProto$DeviceInfoRequesterData parseFrom(InputStream inputStream) throws IOException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static DMProto$DeviceInfoRequesterData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static DMProto$DeviceInfoRequesterData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static DMProto$DeviceInfoRequesterData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DMProto$DeviceInfoRequesterData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}
