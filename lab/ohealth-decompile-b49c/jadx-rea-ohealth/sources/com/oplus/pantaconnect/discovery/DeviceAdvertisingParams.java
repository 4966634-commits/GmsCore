package com.oplus.pantaconnect.discovery;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.LazyStringList;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.ka6;
import com.oplus.pantaconnect.agents.carambola;
import com.oplus.pantaconnect.agents.cherry;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes12.dex */
public final class DeviceAdvertisingParams extends GeneratedMessageV3 implements DeviceAdvertisingParamsOrBuilder {
    public static final int ADVERTISEMODE_FIELD_NUMBER = 10;
    public static final int ADVERTISETYPE_FIELD_NUMBER = 6;
    public static final int CLIENTID_FIELD_NUMBER = 1;
    public static final int CONNECTTYPE_FIELD_NUMBER = 5;
    public static final int DEVICETYPE_FIELD_NUMBER = 4;
    public static final int DISCOVERYSTRATEGY_FIELD_NUMBER = 11;
    public static final int DURATIONMILLIS_FIELD_NUMBER = 2;
    public static final int ISGATTSLOW_FIELD_NUMBER = 8;
    public static final int ISHIDE_FIELD_NUMBER = 7;
    public static final int ISONLYPAIRCONNECT_FIELD_NUMBER = 12;
    public static final int MODELID_FIELD_NUMBER = 3;
    public static final int PID_FIELD_NUMBER = 14;
    public static final int RECONNECTDEVICEID_FIELD_NUMBER = 13;
    public static final int RECONNECTTYPE_FIELD_NUMBER = 9;
    private static final long serialVersionUID = 0;
    private int advertiseMode_;
    private int advertiseType_;
    private volatile Object clientId_;
    private int connectType_;
    private int deviceType_;
    private int discoveryStrategy_;
    private long durationMillis_;
    private boolean isGattSlow_;
    private boolean isHide_;
    private boolean isOnlyPairConnect_;
    private byte memoizedIsInitialized;
    private volatile Object modelId_;
    private volatile Object pid_;
    private LazyStringArrayList reconnectDeviceId_;
    private int reconnectType_;
    private static final DeviceAdvertisingParams DEFAULT_INSTANCE = new DeviceAdvertisingParams();
    private static final Parser<DeviceAdvertisingParams> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceAdvertisingParamsOrBuilder {
        private int advertiseMode_;
        private int advertiseType_;
        private int bitField0_;
        private Object clientId_;
        private int connectType_;
        private int deviceType_;
        private int discoveryStrategy_;
        private long durationMillis_;
        private boolean isGattSlow_;
        private boolean isHide_;
        private boolean isOnlyPairConnect_;
        private Object modelId_;
        private Object pid_;
        private LazyStringArrayList reconnectDeviceId_;
        private int reconnectType_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(DeviceAdvertisingParams deviceAdvertisingParams) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                deviceAdvertisingParams.clientId_ = this.clientId_;
            }
            if ((i & 2) != 0) {
                deviceAdvertisingParams.durationMillis_ = this.durationMillis_;
            }
            if ((i & 4) != 0) {
                deviceAdvertisingParams.modelId_ = this.modelId_;
            }
            if ((i & 8) != 0) {
                deviceAdvertisingParams.deviceType_ = this.deviceType_;
            }
            if ((i & 16) != 0) {
                deviceAdvertisingParams.connectType_ = this.connectType_;
            }
            if ((i & 32) != 0) {
                deviceAdvertisingParams.advertiseType_ = this.advertiseType_;
            }
            if ((i & 64) != 0) {
                deviceAdvertisingParams.isHide_ = this.isHide_;
            }
            if ((i & 128) != 0) {
                deviceAdvertisingParams.isGattSlow_ = this.isGattSlow_;
            }
            if ((i & 256) != 0) {
                deviceAdvertisingParams.reconnectType_ = this.reconnectType_;
            }
            if ((i & 512) != 0) {
                deviceAdvertisingParams.advertiseMode_ = this.advertiseMode_;
            }
            if ((i & 1024) != 0) {
                deviceAdvertisingParams.discoveryStrategy_ = this.discoveryStrategy_;
            }
            if ((i & 2048) != 0) {
                deviceAdvertisingParams.isOnlyPairConnect_ = this.isOnlyPairConnect_;
            }
            if ((i & 4096) != 0) {
                this.reconnectDeviceId_.makeImmutable();
                deviceAdvertisingParams.reconnectDeviceId_ = this.reconnectDeviceId_;
            }
            if ((i & 8192) != 0) {
                deviceAdvertisingParams.pid_ = this.pid_;
            }
        }

        private void ensureReconnectDeviceIdIsMutable() {
            if (!this.reconnectDeviceId_.isModifiable()) {
                this.reconnectDeviceId_ = new LazyStringArrayList((LazyStringList) this.reconnectDeviceId_);
            }
            this.bitField0_ |= 4096;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return ka6.c;
        }

        public Builder addAllReconnectDeviceId(Iterable<String> iterable) {
            ensureReconnectDeviceIdIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.reconnectDeviceId_);
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder addReconnectDeviceId(String str) {
            str.getClass();
            ensureReconnectDeviceIdIsMutable();
            this.reconnectDeviceId_.add(str);
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder addReconnectDeviceIdBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureReconnectDeviceIdIsMutable();
            this.reconnectDeviceId_.add(byteString);
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder clearAdvertiseMode() {
            this.bitField0_ &= -513;
            this.advertiseMode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearAdvertiseType() {
            this.bitField0_ &= -33;
            this.advertiseType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearClientId() {
            this.clientId_ = DeviceAdvertisingParams.getDefaultInstance().getClientId();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearConnectType() {
            this.bitField0_ &= -17;
            this.connectType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDeviceType() {
            this.bitField0_ &= -9;
            this.deviceType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDiscoveryStrategy() {
            this.bitField0_ &= -1025;
            this.discoveryStrategy_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDurationMillis() {
            this.bitField0_ &= -3;
            this.durationMillis_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearIsGattSlow() {
            this.bitField0_ &= -129;
            this.isGattSlow_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsHide() {
            this.bitField0_ &= -65;
            this.isHide_ = false;
            onChanged();
            return this;
        }

        public Builder clearIsOnlyPairConnect() {
            this.bitField0_ &= -2049;
            this.isOnlyPairConnect_ = false;
            onChanged();
            return this;
        }

        public Builder clearModelId() {
            this.modelId_ = DeviceAdvertisingParams.getDefaultInstance().getModelId();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearPid() {
            this.pid_ = DeviceAdvertisingParams.getDefaultInstance().getPid();
            this.bitField0_ &= -8193;
            onChanged();
            return this;
        }

        public Builder clearReconnectDeviceId() {
            this.reconnectDeviceId_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= -4097;
            onChanged();
            return this;
        }

        public Builder clearReconnectType() {
            this.bitField0_ &= -257;
            this.reconnectType_ = 0;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public InternalAdvertiseMode getAdvertiseMode() {
            InternalAdvertiseMode internalAdvertiseModeForNumber = InternalAdvertiseMode.forNumber(this.advertiseMode_);
            return internalAdvertiseModeForNumber == null ? InternalAdvertiseMode.UNRECOGNIZED : internalAdvertiseModeForNumber;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public int getAdvertiseModeValue() {
            return this.advertiseMode_;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public InternalAdvertiseType getAdvertiseType() {
            InternalAdvertiseType internalAdvertiseTypeForNumber = InternalAdvertiseType.forNumber(this.advertiseType_);
            return internalAdvertiseTypeForNumber == null ? InternalAdvertiseType.UNRECOGNIZED : internalAdvertiseTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public int getAdvertiseTypeValue() {
            return this.advertiseType_;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public String getClientId() {
            Object obj = this.clientId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.clientId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public ByteString getClientIdBytes() {
            Object obj = this.clientId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.clientId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public int getConnectType() {
            return this.connectType_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return ka6.c;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public InternalDiscoveryStrategy getDiscoveryStrategy() {
            InternalDiscoveryStrategy internalDiscoveryStrategyForNumber = InternalDiscoveryStrategy.forNumber(this.discoveryStrategy_);
            return internalDiscoveryStrategyForNumber == null ? InternalDiscoveryStrategy.UNRECOGNIZED : internalDiscoveryStrategyForNumber;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public int getDiscoveryStrategyValue() {
            return this.discoveryStrategy_;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public long getDurationMillis() {
            return this.durationMillis_;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public boolean getIsGattSlow() {
            return this.isGattSlow_;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public boolean getIsHide() {
            return this.isHide_;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public boolean getIsOnlyPairConnect() {
            return this.isOnlyPairConnect_;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public String getModelId() {
            Object obj = this.modelId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.modelId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public ByteString getModelIdBytes() {
            Object obj = this.modelId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.modelId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public String getPid() {
            Object obj = this.pid_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.pid_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public ByteString getPidBytes() {
            Object obj = this.pid_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.pid_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public String getReconnectDeviceId(int i) {
            return this.reconnectDeviceId_.get(i);
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public ByteString getReconnectDeviceIdBytes(int i) {
            return this.reconnectDeviceId_.getByteString(i);
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public int getReconnectDeviceIdCount() {
            return this.reconnectDeviceId_.size();
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public InternalReconnectType getReconnectType() {
            InternalReconnectType internalReconnectTypeForNumber = InternalReconnectType.forNumber(this.reconnectType_);
            return internalReconnectTypeForNumber == null ? InternalReconnectType.UNRECOGNIZED : internalReconnectTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public int getReconnectTypeValue() {
            return this.reconnectType_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ka6.d.ensureFieldAccessorsInitialized(DeviceAdvertisingParams.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setAdvertiseMode(InternalAdvertiseMode internalAdvertiseMode) {
            internalAdvertiseMode.getClass();
            this.bitField0_ |= 512;
            this.advertiseMode_ = internalAdvertiseMode.getNumber();
            onChanged();
            return this;
        }

        public Builder setAdvertiseModeValue(int i) {
            this.advertiseMode_ = i;
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setAdvertiseType(InternalAdvertiseType internalAdvertiseType) {
            internalAdvertiseType.getClass();
            this.bitField0_ |= 32;
            this.advertiseType_ = internalAdvertiseType.getNumber();
            onChanged();
            return this;
        }

        public Builder setAdvertiseTypeValue(int i) {
            this.advertiseType_ = i;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setClientId(String str) {
            str.getClass();
            this.clientId_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setClientIdBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.clientId_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setConnectType(int i) {
            this.connectType_ = i;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setDeviceType(int i) {
            this.deviceType_ = i;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setDiscoveryStrategy(InternalDiscoveryStrategy internalDiscoveryStrategy) {
            internalDiscoveryStrategy.getClass();
            this.bitField0_ |= 1024;
            this.discoveryStrategy_ = internalDiscoveryStrategy.getNumber();
            onChanged();
            return this;
        }

        public Builder setDiscoveryStrategyValue(int i) {
            this.discoveryStrategy_ = i;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setDurationMillis(long j) {
            this.durationMillis_ = j;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setIsGattSlow(boolean z) {
            this.isGattSlow_ = z;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setIsHide(boolean z) {
            this.isHide_ = z;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setIsOnlyPairConnect(boolean z) {
            this.isOnlyPairConnect_ = z;
            this.bitField0_ |= 2048;
            onChanged();
            return this;
        }

        public Builder setModelId(String str) {
            str.getClass();
            this.modelId_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setModelIdBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.modelId_ = byteString;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setPid(String str) {
            str.getClass();
            this.pid_ = str;
            this.bitField0_ |= 8192;
            onChanged();
            return this;
        }

        public Builder setPidBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.pid_ = byteString;
            this.bitField0_ |= 8192;
            onChanged();
            return this;
        }

        public Builder setReconnectDeviceId(int i, String str) {
            str.getClass();
            ensureReconnectDeviceIdIsMutable();
            this.reconnectDeviceId_.set(i, str);
            this.bitField0_ |= 4096;
            onChanged();
            return this;
        }

        public Builder setReconnectType(InternalReconnectType internalReconnectType) {
            internalReconnectType.getClass();
            this.bitField0_ |= 256;
            this.reconnectType_ = internalReconnectType.getNumber();
            onChanged();
            return this;
        }

        public Builder setReconnectTypeValue(int i) {
            this.reconnectType_ = i;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
        public ProtocolStringList getReconnectDeviceIdList() {
            this.reconnectDeviceId_.makeImmutable();
            return this.reconnectDeviceId_;
        }

        private Builder() {
            this.clientId_ = "";
            this.modelId_ = "";
            this.advertiseType_ = 0;
            this.reconnectType_ = 0;
            this.advertiseMode_ = 0;
            this.discoveryStrategy_ = 0;
            this.reconnectDeviceId_ = LazyStringArrayList.emptyList();
            this.pid_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DeviceAdvertisingParams build() {
            DeviceAdvertisingParams deviceAdvertisingParamsBuildPartial = buildPartial();
            if (deviceAdvertisingParamsBuildPartial.isInitialized()) {
                return deviceAdvertisingParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) deviceAdvertisingParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DeviceAdvertisingParams buildPartial() {
            DeviceAdvertisingParams deviceAdvertisingParams = new DeviceAdvertisingParams(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(deviceAdvertisingParams);
            }
            onBuilt();
            return deviceAdvertisingParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public DeviceAdvertisingParams getDefaultInstanceForType() {
            return DeviceAdvertisingParams.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.clientId_ = "";
            this.durationMillis_ = 0L;
            this.modelId_ = "";
            this.deviceType_ = 0;
            this.connectType_ = 0;
            this.advertiseType_ = 0;
            this.isHide_ = false;
            this.isGattSlow_ = false;
            this.reconnectType_ = 0;
            this.advertiseMode_ = 0;
            this.discoveryStrategy_ = 0;
            this.isOnlyPairConnect_ = false;
            this.reconnectDeviceId_ = LazyStringArrayList.emptyList();
            this.pid_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof DeviceAdvertisingParams) {
                return mergeFrom((DeviceAdvertisingParams) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DeviceAdvertisingParams deviceAdvertisingParams) {
            if (deviceAdvertisingParams == DeviceAdvertisingParams.getDefaultInstance()) {
                return this;
            }
            if (!deviceAdvertisingParams.getClientId().isEmpty()) {
                this.clientId_ = deviceAdvertisingParams.clientId_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (deviceAdvertisingParams.getDurationMillis() != 0) {
                setDurationMillis(deviceAdvertisingParams.getDurationMillis());
            }
            if (!deviceAdvertisingParams.getModelId().isEmpty()) {
                this.modelId_ = deviceAdvertisingParams.modelId_;
                this.bitField0_ |= 4;
                onChanged();
            }
            if (deviceAdvertisingParams.getDeviceType() != 0) {
                setDeviceType(deviceAdvertisingParams.getDeviceType());
            }
            if (deviceAdvertisingParams.getConnectType() != 0) {
                setConnectType(deviceAdvertisingParams.getConnectType());
            }
            if (deviceAdvertisingParams.advertiseType_ != 0) {
                setAdvertiseTypeValue(deviceAdvertisingParams.getAdvertiseTypeValue());
            }
            if (deviceAdvertisingParams.getIsHide()) {
                setIsHide(deviceAdvertisingParams.getIsHide());
            }
            if (deviceAdvertisingParams.getIsGattSlow()) {
                setIsGattSlow(deviceAdvertisingParams.getIsGattSlow());
            }
            if (deviceAdvertisingParams.reconnectType_ != 0) {
                setReconnectTypeValue(deviceAdvertisingParams.getReconnectTypeValue());
            }
            if (deviceAdvertisingParams.advertiseMode_ != 0) {
                setAdvertiseModeValue(deviceAdvertisingParams.getAdvertiseModeValue());
            }
            if (deviceAdvertisingParams.discoveryStrategy_ != 0) {
                setDiscoveryStrategyValue(deviceAdvertisingParams.getDiscoveryStrategyValue());
            }
            if (deviceAdvertisingParams.getIsOnlyPairConnect()) {
                setIsOnlyPairConnect(deviceAdvertisingParams.getIsOnlyPairConnect());
            }
            if (!deviceAdvertisingParams.reconnectDeviceId_.isEmpty()) {
                if (this.reconnectDeviceId_.isEmpty()) {
                    this.reconnectDeviceId_ = deviceAdvertisingParams.reconnectDeviceId_;
                    this.bitField0_ |= 4096;
                } else {
                    ensureReconnectDeviceIdIsMutable();
                    this.reconnectDeviceId_.addAll(deviceAdvertisingParams.reconnectDeviceId_);
                }
                onChanged();
            }
            if (!deviceAdvertisingParams.getPid().isEmpty()) {
                this.pid_ = deviceAdvertisingParams.pid_;
                this.bitField0_ |= 8192;
                onChanged();
            }
            mergeUnknownFields(deviceAdvertisingParams.getUnknownFields());
            onChanged();
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.clientId_ = "";
            this.modelId_ = "";
            this.advertiseType_ = 0;
            this.reconnectType_ = 0;
            this.advertiseMode_ = 0;
            this.discoveryStrategy_ = 0;
            this.reconnectDeviceId_ = LazyStringArrayList.emptyList();
            this.pid_ = "";
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            extensionRegistryLite.getClass();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        switch (tag) {
                            case 0:
                                z = true;
                            case 10:
                                this.clientId_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            case 16:
                                this.durationMillis_ = codedInputStream.readInt64();
                                this.bitField0_ |= 2;
                            case 26:
                                this.modelId_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 4;
                            case 32:
                                this.deviceType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 8;
                            case 40:
                                this.connectType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 16;
                            case 48:
                                this.advertiseType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 32;
                            case 56:
                                this.isHide_ = codedInputStream.readBool();
                                this.bitField0_ |= 64;
                            case 64:
                                this.isGattSlow_ = codedInputStream.readBool();
                                this.bitField0_ |= 128;
                            case 72:
                                this.reconnectType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 256;
                            case 80:
                                this.advertiseMode_ = codedInputStream.readEnum();
                                this.bitField0_ |= 512;
                            case 88:
                                this.discoveryStrategy_ = codedInputStream.readEnum();
                                this.bitField0_ |= 1024;
                            case 96:
                                this.isOnlyPairConnect_ = codedInputStream.readBool();
                                this.bitField0_ |= 2048;
                            case 106:
                                String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                ensureReconnectDeviceIdIsMutable();
                                this.reconnectDeviceId_.add(stringRequireUtf8);
                            case 114:
                                this.pid_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 8192;
                            default:
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                    z = true;
                                }
                        }
                    } catch (InvalidProtocolBufferException e) {
                        throw e.unwrapIOException();
                    }
                } catch (Throwable th) {
                    onChanged();
                    throw th;
                }
            }
            onChanged();
            return this;
        }
    }

    public class a extends AbstractParser<DeviceAdvertisingParams> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceAdvertisingParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = DeviceAdvertisingParams.newBuilder();
            try {
                builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                return builderNewBuilder.buildPartial();
            } catch (InvalidProtocolBufferException e) {
                throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
            } catch (UninitializedMessageException e2) {
                throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
            } catch (IOException e3) {
                throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
            }
        }
    }

    public /* synthetic */ DeviceAdvertisingParams(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static DeviceAdvertisingParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ka6.c;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DeviceAdvertisingParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DeviceAdvertisingParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DeviceAdvertisingParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<DeviceAdvertisingParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeviceAdvertisingParams)) {
            return super.equals(obj);
        }
        DeviceAdvertisingParams deviceAdvertisingParams = (DeviceAdvertisingParams) obj;
        return getClientId().equals(deviceAdvertisingParams.getClientId()) && getDurationMillis() == deviceAdvertisingParams.getDurationMillis() && getModelId().equals(deviceAdvertisingParams.getModelId()) && getDeviceType() == deviceAdvertisingParams.getDeviceType() && getConnectType() == deviceAdvertisingParams.getConnectType() && this.advertiseType_ == deviceAdvertisingParams.advertiseType_ && getIsHide() == deviceAdvertisingParams.getIsHide() && getIsGattSlow() == deviceAdvertisingParams.getIsGattSlow() && this.reconnectType_ == deviceAdvertisingParams.reconnectType_ && this.advertiseMode_ == deviceAdvertisingParams.advertiseMode_ && this.discoveryStrategy_ == deviceAdvertisingParams.discoveryStrategy_ && getIsOnlyPairConnect() == deviceAdvertisingParams.getIsOnlyPairConnect() && getReconnectDeviceIdList().equals(deviceAdvertisingParams.getReconnectDeviceIdList()) && getPid().equals(deviceAdvertisingParams.getPid()) && getUnknownFields().equals(deviceAdvertisingParams.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public InternalAdvertiseMode getAdvertiseMode() {
        InternalAdvertiseMode internalAdvertiseModeForNumber = InternalAdvertiseMode.forNumber(this.advertiseMode_);
        return internalAdvertiseModeForNumber == null ? InternalAdvertiseMode.UNRECOGNIZED : internalAdvertiseModeForNumber;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public int getAdvertiseModeValue() {
        return this.advertiseMode_;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public InternalAdvertiseType getAdvertiseType() {
        InternalAdvertiseType internalAdvertiseTypeForNumber = InternalAdvertiseType.forNumber(this.advertiseType_);
        return internalAdvertiseTypeForNumber == null ? InternalAdvertiseType.UNRECOGNIZED : internalAdvertiseTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public int getAdvertiseTypeValue() {
        return this.advertiseType_;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public String getClientId() {
        Object obj = this.clientId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.clientId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public ByteString getClientIdBytes() {
        Object obj = this.clientId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.clientId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public int getConnectType() {
        return this.connectType_;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public int getDeviceType() {
        return this.deviceType_;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public InternalDiscoveryStrategy getDiscoveryStrategy() {
        InternalDiscoveryStrategy internalDiscoveryStrategyForNumber = InternalDiscoveryStrategy.forNumber(this.discoveryStrategy_);
        return internalDiscoveryStrategyForNumber == null ? InternalDiscoveryStrategy.UNRECOGNIZED : internalDiscoveryStrategyForNumber;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public int getDiscoveryStrategyValue() {
        return this.discoveryStrategy_;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public long getDurationMillis() {
        return this.durationMillis_;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public boolean getIsGattSlow() {
        return this.isGattSlow_;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public boolean getIsHide() {
        return this.isHide_;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public boolean getIsOnlyPairConnect() {
        return this.isOnlyPairConnect_;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public String getModelId() {
        Object obj = this.modelId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.modelId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public ByteString getModelIdBytes() {
        Object obj = this.modelId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.modelId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<DeviceAdvertisingParams> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public String getPid() {
        Object obj = this.pid_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.pid_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public ByteString getPidBytes() {
        Object obj = this.pid_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.pid_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public String getReconnectDeviceId(int i) {
        return this.reconnectDeviceId_.get(i);
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public ByteString getReconnectDeviceIdBytes(int i) {
        return this.reconnectDeviceId_.getByteString(i);
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public int getReconnectDeviceIdCount() {
        return this.reconnectDeviceId_.size();
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public InternalReconnectType getReconnectType() {
        InternalReconnectType internalReconnectTypeForNumber = InternalReconnectType.forNumber(this.reconnectType_);
        return internalReconnectTypeForNumber == null ? InternalReconnectType.UNRECOGNIZED : internalReconnectTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public int getReconnectTypeValue() {
        return this.reconnectType_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.clientId_) ? GeneratedMessageV3.computeStringSize(1, this.clientId_) : 0;
        long j = this.durationMillis_;
        if (j != 0) {
            iComputeStringSize += CodedOutputStream.computeInt64Size(2, j);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.modelId_)) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.modelId_);
        }
        int i2 = this.deviceType_;
        if (i2 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(4, i2);
        }
        int i3 = this.connectType_;
        if (i3 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(5, i3);
        }
        if (this.advertiseType_ != InternalAdvertiseType.DISCOVERY_MODEL_ID.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(6, this.advertiseType_);
        }
        boolean z = this.isHide_;
        if (z) {
            iComputeStringSize += CodedOutputStream.computeBoolSize(7, z);
        }
        boolean z2 = this.isGattSlow_;
        if (z2) {
            iComputeStringSize += CodedOutputStream.computeBoolSize(8, z2);
        }
        if (this.reconnectType_ != InternalReconnectType.DIALOG_ALL.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(9, this.reconnectType_);
        }
        if (this.advertiseMode_ != InternalAdvertiseMode.LOW_POWER.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(10, this.advertiseMode_);
        }
        if (this.discoveryStrategy_ != InternalDiscoveryStrategy.BLE.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(11, this.discoveryStrategy_);
        }
        boolean z3 = this.isOnlyPairConnect_;
        if (z3) {
            iComputeStringSize += CodedOutputStream.computeBoolSize(12, z3);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i4 = 0; i4 < this.reconnectDeviceId_.size(); i4++) {
            iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.reconnectDeviceId_.getRaw(i4));
        }
        int size = getReconnectDeviceIdList().size() + iComputeStringSize + iComputeStringSizeNoTag;
        if (!GeneratedMessageV3.isStringEmpty(this.pid_)) {
            size += GeneratedMessageV3.computeStringSize(14, this.pid_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashBoolean = Internal.hashBoolean(getIsOnlyPairConnect()) + cherry.carambola(cherry.carambola(cherry.carambola((((Internal.hashBoolean(getIsGattSlow()) + ((((Internal.hashBoolean(getIsHide()) + cherry.carambola((((getConnectType() + ((((getDeviceType() + ((((getModelId().hashCode() + ((((Internal.hashLong(getDurationMillis()) + ((((getClientId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 37) + 6) * 53, this.advertiseType_, 37, 7, 53)) * 37) + 8) * 53)) * 37) + 9) * 53, this.reconnectType_, 37, 10, 53), this.advertiseMode_, 37, 11, 53), this.discoveryStrategy_, 37, 12, 53);
        if (getReconnectDeviceIdCount() > 0) {
            iHashBoolean = getReconnectDeviceIdList().hashCode() + carambola.carambola(iHashBoolean, 37, 13, 53);
        }
        int iHashCode = getUnknownFields().hashCode() + ((getPid().hashCode() + carambola.carambola(iHashBoolean, 37, 14, 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ka6.d.ensureFieldAccessorsInitialized(DeviceAdvertisingParams.class, Builder.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b = this.memoizedIsInitialized;
        if (b == 1) {
            return true;
        }
        if (b == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new DeviceAdvertisingParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.clientId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.clientId_);
        }
        long j = this.durationMillis_;
        if (j != 0) {
            codedOutputStream.writeInt64(2, j);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.modelId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.modelId_);
        }
        int i = this.deviceType_;
        if (i != 0) {
            codedOutputStream.writeInt32(4, i);
        }
        int i2 = this.connectType_;
        if (i2 != 0) {
            codedOutputStream.writeInt32(5, i2);
        }
        if (this.advertiseType_ != InternalAdvertiseType.DISCOVERY_MODEL_ID.getNumber()) {
            codedOutputStream.writeEnum(6, this.advertiseType_);
        }
        boolean z = this.isHide_;
        if (z) {
            codedOutputStream.writeBool(7, z);
        }
        boolean z2 = this.isGattSlow_;
        if (z2) {
            codedOutputStream.writeBool(8, z2);
        }
        if (this.reconnectType_ != InternalReconnectType.DIALOG_ALL.getNumber()) {
            codedOutputStream.writeEnum(9, this.reconnectType_);
        }
        if (this.advertiseMode_ != InternalAdvertiseMode.LOW_POWER.getNumber()) {
            codedOutputStream.writeEnum(10, this.advertiseMode_);
        }
        if (this.discoveryStrategy_ != InternalDiscoveryStrategy.BLE.getNumber()) {
            codedOutputStream.writeEnum(11, this.discoveryStrategy_);
        }
        boolean z3 = this.isOnlyPairConnect_;
        if (z3) {
            codedOutputStream.writeBool(12, z3);
        }
        for (int i3 = 0; i3 < this.reconnectDeviceId_.size(); i3++) {
            GeneratedMessageV3.writeString(codedOutputStream, 13, this.reconnectDeviceId_.getRaw(i3));
        }
        if (!GeneratedMessageV3.isStringEmpty(this.pid_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 14, this.pid_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private DeviceAdvertisingParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.clientId_ = "";
        this.durationMillis_ = 0L;
        this.modelId_ = "";
        this.deviceType_ = 0;
        this.connectType_ = 0;
        this.advertiseType_ = 0;
        this.isHide_ = false;
        this.isGattSlow_ = false;
        this.reconnectType_ = 0;
        this.advertiseMode_ = 0;
        this.discoveryStrategy_ = 0;
        this.isOnlyPairConnect_ = false;
        this.reconnectDeviceId_ = LazyStringArrayList.emptyList();
        this.pid_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(DeviceAdvertisingParams deviceAdvertisingParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(deviceAdvertisingParams);
    }

    public static DeviceAdvertisingParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceAdvertisingParamsOrBuilder
    public ProtocolStringList getReconnectDeviceIdList() {
        return this.reconnectDeviceId_;
    }

    public static DeviceAdvertisingParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceAdvertisingParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DeviceAdvertisingParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public DeviceAdvertisingParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static DeviceAdvertisingParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static DeviceAdvertisingParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static DeviceAdvertisingParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static DeviceAdvertisingParams parseFrom(InputStream inputStream) throws IOException {
        return (DeviceAdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DeviceAdvertisingParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceAdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DeviceAdvertisingParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DeviceAdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DeviceAdvertisingParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceAdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }

    private DeviceAdvertisingParams() {
        this.clientId_ = "";
        this.durationMillis_ = 0L;
        this.modelId_ = "";
        this.deviceType_ = 0;
        this.connectType_ = 0;
        this.advertiseType_ = 0;
        this.isHide_ = false;
        this.isGattSlow_ = false;
        this.reconnectType_ = 0;
        this.advertiseMode_ = 0;
        this.discoveryStrategy_ = 0;
        this.isOnlyPairConnect_ = false;
        this.reconnectDeviceId_ = LazyStringArrayList.emptyList();
        this.pid_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.clientId_ = "";
        this.modelId_ = "";
        this.advertiseType_ = 0;
        this.reconnectType_ = 0;
        this.advertiseMode_ = 0;
        this.discoveryStrategy_ = 0;
        this.reconnectDeviceId_ = LazyStringArrayList.emptyList();
        this.pid_ = "";
    }
}
