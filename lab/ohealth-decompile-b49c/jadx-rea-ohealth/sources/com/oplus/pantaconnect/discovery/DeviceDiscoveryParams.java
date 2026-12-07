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
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.ka6;
import com.oplus.pantaconnect.agents.carambola;
import com.oplus.pantaconnect.agents.cherry;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class DeviceDiscoveryParams extends GeneratedMessageV3 implements DeviceDiscoveryParamsOrBuilder {
    public static final int CLIENTID_FIELD_NUMBER = 1;
    public static final int DEVICETYPE_FIELD_NUMBER = 3;
    public static final int DISCOVERYSTRATEGY_FIELD_NUMBER = 2;
    public static final int DURATIONMILLIS_FIELD_NUMBER = 5;
    public static final int SCANMODE_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private volatile Object clientId_;
    private int deviceTypeMemoizedSerializedSize;
    private Internal.IntList deviceType_;
    private int discoveryStrategy_;
    private long durationMillis_;
    private byte memoizedIsInitialized;
    private int scanMode_;
    private static final DeviceDiscoveryParams DEFAULT_INSTANCE = new DeviceDiscoveryParams();
    private static final Parser<DeviceDiscoveryParams> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceDiscoveryParamsOrBuilder {
        private int bitField0_;
        private Object clientId_;
        private Internal.IntList deviceType_;
        private int discoveryStrategy_;
        private long durationMillis_;
        private int scanMode_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(DeviceDiscoveryParams deviceDiscoveryParams) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                deviceDiscoveryParams.clientId_ = this.clientId_;
            }
            if ((i & 2) != 0) {
                deviceDiscoveryParams.discoveryStrategy_ = this.discoveryStrategy_;
            }
            if ((i & 8) != 0) {
                deviceDiscoveryParams.scanMode_ = this.scanMode_;
            }
            if ((i & 16) != 0) {
                deviceDiscoveryParams.durationMillis_ = this.durationMillis_;
            }
        }

        private void buildPartialRepeatedFields(DeviceDiscoveryParams deviceDiscoveryParams) {
            if ((this.bitField0_ & 4) != 0) {
                this.deviceType_.makeImmutable();
                this.bitField0_ &= -5;
            }
            deviceDiscoveryParams.deviceType_ = this.deviceType_;
        }

        private void ensureDeviceTypeIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.deviceType_ = GeneratedMessageV3.mutableCopy(this.deviceType_);
                this.bitField0_ |= 4;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return ka6.e;
        }

        public Builder addAllDeviceType(Iterable<? extends Integer> iterable) {
            ensureDeviceTypeIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.deviceType_);
            onChanged();
            return this;
        }

        public Builder addDeviceType(int i) {
            ensureDeviceTypeIsMutable();
            this.deviceType_.addInt(i);
            onChanged();
            return this;
        }

        public Builder clearClientId() {
            this.clientId_ = DeviceDiscoveryParams.getDefaultInstance().getClientId();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearDeviceType() {
            this.deviceType_ = GeneratedMessageV3.emptyIntList();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearDiscoveryStrategy() {
            this.bitField0_ &= -3;
            this.discoveryStrategy_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDurationMillis() {
            this.bitField0_ &= -17;
            this.durationMillis_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearScanMode() {
            this.bitField0_ &= -9;
            this.scanMode_ = 0;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
        public String getClientId() {
            Object obj = this.clientId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.clientId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
        public ByteString getClientIdBytes() {
            Object obj = this.clientId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.clientId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return ka6.e;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
        public int getDeviceType(int i) {
            return this.deviceType_.getInt(i);
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
        public int getDeviceTypeCount() {
            return this.deviceType_.size();
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
        public List<Integer> getDeviceTypeList() {
            return (this.bitField0_ & 4) != 0 ? Collections.unmodifiableList(this.deviceType_) : this.deviceType_;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
        public InternalDiscoveryStrategy getDiscoveryStrategy() {
            InternalDiscoveryStrategy internalDiscoveryStrategyForNumber = InternalDiscoveryStrategy.forNumber(this.discoveryStrategy_);
            return internalDiscoveryStrategyForNumber == null ? InternalDiscoveryStrategy.UNRECOGNIZED : internalDiscoveryStrategyForNumber;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
        public int getDiscoveryStrategyValue() {
            return this.discoveryStrategy_;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
        public long getDurationMillis() {
            return this.durationMillis_;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
        public InternalScanMode getScanMode() {
            InternalScanMode internalScanModeForNumber = InternalScanMode.forNumber(this.scanMode_);
            return internalScanModeForNumber == null ? InternalScanMode.UNRECOGNIZED : internalScanModeForNumber;
        }

        @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
        public int getScanModeValue() {
            return this.scanMode_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ka6.f.ensureFieldAccessorsInitialized(DeviceDiscoveryParams.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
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

        public Builder setDeviceType(int i, int i2) {
            ensureDeviceTypeIsMutable();
            this.deviceType_.setInt(i, i2);
            onChanged();
            return this;
        }

        public Builder setDiscoveryStrategy(InternalDiscoveryStrategy internalDiscoveryStrategy) {
            internalDiscoveryStrategy.getClass();
            this.bitField0_ |= 2;
            this.discoveryStrategy_ = internalDiscoveryStrategy.getNumber();
            onChanged();
            return this;
        }

        public Builder setDiscoveryStrategyValue(int i) {
            this.discoveryStrategy_ = i;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDurationMillis(long j) {
            this.durationMillis_ = j;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setScanMode(InternalScanMode internalScanMode) {
            internalScanMode.getClass();
            this.bitField0_ |= 8;
            this.scanMode_ = internalScanMode.getNumber();
            onChanged();
            return this;
        }

        public Builder setScanModeValue(int i) {
            this.scanMode_ = i;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.clientId_ = "";
            this.discoveryStrategy_ = 0;
            this.deviceType_ = GeneratedMessageV3.emptyIntList();
            this.scanMode_ = 0;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DeviceDiscoveryParams build() {
            DeviceDiscoveryParams deviceDiscoveryParamsBuildPartial = buildPartial();
            if (deviceDiscoveryParamsBuildPartial.isInitialized()) {
                return deviceDiscoveryParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) deviceDiscoveryParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DeviceDiscoveryParams buildPartial() {
            DeviceDiscoveryParams deviceDiscoveryParams = new DeviceDiscoveryParams(this, null);
            buildPartialRepeatedFields(deviceDiscoveryParams);
            if (this.bitField0_ != 0) {
                buildPartial0(deviceDiscoveryParams);
            }
            onBuilt();
            return deviceDiscoveryParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public DeviceDiscoveryParams getDefaultInstanceForType() {
            return DeviceDiscoveryParams.getDefaultInstance();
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
            this.discoveryStrategy_ = 0;
            this.deviceType_ = GeneratedMessageV3.emptyIntList();
            this.scanMode_ = 0;
            this.durationMillis_ = 0L;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof DeviceDiscoveryParams) {
                return mergeFrom((DeviceDiscoveryParams) message);
            }
            super.mergeFrom(message);
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.clientId_ = "";
            this.discoveryStrategy_ = 0;
            this.deviceType_ = GeneratedMessageV3.emptyIntList();
            this.scanMode_ = 0;
        }

        public Builder mergeFrom(DeviceDiscoveryParams deviceDiscoveryParams) {
            if (deviceDiscoveryParams == DeviceDiscoveryParams.getDefaultInstance()) {
                return this;
            }
            if (!deviceDiscoveryParams.getClientId().isEmpty()) {
                this.clientId_ = deviceDiscoveryParams.clientId_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (deviceDiscoveryParams.discoveryStrategy_ != 0) {
                setDiscoveryStrategyValue(deviceDiscoveryParams.getDiscoveryStrategyValue());
            }
            if (!deviceDiscoveryParams.deviceType_.isEmpty()) {
                if (this.deviceType_.isEmpty()) {
                    this.deviceType_ = deviceDiscoveryParams.deviceType_;
                    this.bitField0_ &= -5;
                } else {
                    ensureDeviceTypeIsMutable();
                    this.deviceType_.addAll(deviceDiscoveryParams.deviceType_);
                }
                onChanged();
            }
            if (deviceDiscoveryParams.scanMode_ != 0) {
                setScanModeValue(deviceDiscoveryParams.getScanModeValue());
            }
            if (deviceDiscoveryParams.getDurationMillis() != 0) {
                setDurationMillis(deviceDiscoveryParams.getDurationMillis());
            }
            mergeUnknownFields(deviceDiscoveryParams.getUnknownFields());
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            extensionRegistryLite.getClass();
            boolean z = false;
            while (!z) {
                try {
                    try {
                        int tag = codedInputStream.readTag();
                        if (tag != 0) {
                            if (tag == 10) {
                                this.clientId_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            } else if (tag == 16) {
                                this.discoveryStrategy_ = codedInputStream.readEnum();
                                this.bitField0_ |= 2;
                            } else if (tag == 24) {
                                int int32 = codedInputStream.readInt32();
                                ensureDeviceTypeIsMutable();
                                this.deviceType_.addInt(int32);
                            } else if (tag == 26) {
                                int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                ensureDeviceTypeIsMutable();
                                while (codedInputStream.getBytesUntilLimit() > 0) {
                                    this.deviceType_.addInt(codedInputStream.readInt32());
                                }
                                codedInputStream.popLimit(iPushLimit);
                            } else if (tag == 32) {
                                this.scanMode_ = codedInputStream.readEnum();
                                this.bitField0_ |= 8;
                            } else if (tag != 40) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.durationMillis_ = codedInputStream.readInt64();
                                this.bitField0_ |= 16;
                            }
                        }
                        z = true;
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

    public class a extends AbstractParser<DeviceDiscoveryParams> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceDiscoveryParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = DeviceDiscoveryParams.newBuilder();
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

    public /* synthetic */ DeviceDiscoveryParams(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static DeviceDiscoveryParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ka6.e;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DeviceDiscoveryParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DeviceDiscoveryParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DeviceDiscoveryParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<DeviceDiscoveryParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeviceDiscoveryParams)) {
            return super.equals(obj);
        }
        DeviceDiscoveryParams deviceDiscoveryParams = (DeviceDiscoveryParams) obj;
        return getClientId().equals(deviceDiscoveryParams.getClientId()) && this.discoveryStrategy_ == deviceDiscoveryParams.discoveryStrategy_ && getDeviceTypeList().equals(deviceDiscoveryParams.getDeviceTypeList()) && this.scanMode_ == deviceDiscoveryParams.scanMode_ && getDurationMillis() == deviceDiscoveryParams.getDurationMillis() && getUnknownFields().equals(deviceDiscoveryParams.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
    public String getClientId() {
        Object obj = this.clientId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.clientId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
    public ByteString getClientIdBytes() {
        Object obj = this.clientId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.clientId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
    public int getDeviceType(int i) {
        return this.deviceType_.getInt(i);
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
    public int getDeviceTypeCount() {
        return this.deviceType_.size();
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
    public List<Integer> getDeviceTypeList() {
        return this.deviceType_;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
    public InternalDiscoveryStrategy getDiscoveryStrategy() {
        InternalDiscoveryStrategy internalDiscoveryStrategyForNumber = InternalDiscoveryStrategy.forNumber(this.discoveryStrategy_);
        return internalDiscoveryStrategyForNumber == null ? InternalDiscoveryStrategy.UNRECOGNIZED : internalDiscoveryStrategyForNumber;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
    public int getDiscoveryStrategyValue() {
        return this.discoveryStrategy_;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
    public long getDurationMillis() {
        return this.durationMillis_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<DeviceDiscoveryParams> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
    public InternalScanMode getScanMode() {
        InternalScanMode internalScanModeForNumber = InternalScanMode.forNumber(this.scanMode_);
        return internalScanModeForNumber == null ? InternalScanMode.UNRECOGNIZED : internalScanModeForNumber;
    }

    @Override // com.oplus.pantaconnect.discovery.DeviceDiscoveryParamsOrBuilder
    public int getScanModeValue() {
        return this.scanMode_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.clientId_) ? GeneratedMessageV3.computeStringSize(1, this.clientId_) : 0;
        if (this.discoveryStrategy_ != InternalDiscoveryStrategy.BLE.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(2, this.discoveryStrategy_);
        }
        int iComputeInt32SizeNoTag = 0;
        for (int i2 = 0; i2 < this.deviceType_.size(); i2++) {
            iComputeInt32SizeNoTag += CodedOutputStream.computeInt32SizeNoTag(this.deviceType_.getInt(i2));
        }
        int iComputeInt64Size = iComputeStringSize + iComputeInt32SizeNoTag;
        if (!getDeviceTypeList().isEmpty()) {
            iComputeInt64Size = iComputeInt64Size + 1 + CodedOutputStream.computeInt32SizeNoTag(iComputeInt32SizeNoTag);
        }
        this.deviceTypeMemoizedSerializedSize = iComputeInt32SizeNoTag;
        if (this.scanMode_ != InternalScanMode.SCAN_MODE_LOW_POWER.getNumber()) {
            iComputeInt64Size += CodedOutputStream.computeEnumSize(4, this.scanMode_);
        }
        long j = this.durationMillis_;
        if (j != 0) {
            iComputeInt64Size += CodedOutputStream.computeInt64Size(5, j);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeInt64Size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((getClientId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53) + this.discoveryStrategy_;
        if (getDeviceTypeCount() > 0) {
            iHashCode = getDeviceTypeList().hashCode() + carambola.carambola(iHashCode, 37, 3, 53);
        }
        int iHashCode2 = getUnknownFields().hashCode() + ((Internal.hashLong(getDurationMillis()) + cherry.carambola(carambola.carambola(iHashCode, 37, 4, 53), this.scanMode_, 37, 5, 53)) * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ka6.f.ensureFieldAccessorsInitialized(DeviceDiscoveryParams.class, Builder.class);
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
        return new DeviceDiscoveryParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        getSerializedSize();
        if (!GeneratedMessageV3.isStringEmpty(this.clientId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.clientId_);
        }
        if (this.discoveryStrategy_ != InternalDiscoveryStrategy.BLE.getNumber()) {
            codedOutputStream.writeEnum(2, this.discoveryStrategy_);
        }
        if (getDeviceTypeList().size() > 0) {
            codedOutputStream.writeUInt32NoTag(26);
            codedOutputStream.writeUInt32NoTag(this.deviceTypeMemoizedSerializedSize);
        }
        for (int i = 0; i < this.deviceType_.size(); i++) {
            codedOutputStream.writeInt32NoTag(this.deviceType_.getInt(i));
        }
        if (this.scanMode_ != InternalScanMode.SCAN_MODE_LOW_POWER.getNumber()) {
            codedOutputStream.writeEnum(4, this.scanMode_);
        }
        long j = this.durationMillis_;
        if (j != 0) {
            codedOutputStream.writeInt64(5, j);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private DeviceDiscoveryParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.clientId_ = "";
        this.discoveryStrategy_ = 0;
        this.deviceTypeMemoizedSerializedSize = -1;
        this.scanMode_ = 0;
        this.durationMillis_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(DeviceDiscoveryParams deviceDiscoveryParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(deviceDiscoveryParams);
    }

    public static DeviceDiscoveryParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DeviceDiscoveryParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceDiscoveryParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DeviceDiscoveryParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public DeviceDiscoveryParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static DeviceDiscoveryParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static DeviceDiscoveryParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static DeviceDiscoveryParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static DeviceDiscoveryParams parseFrom(InputStream inputStream) throws IOException {
        return (DeviceDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private DeviceDiscoveryParams() {
        this.clientId_ = "";
        this.discoveryStrategy_ = 0;
        this.deviceTypeMemoizedSerializedSize = -1;
        this.scanMode_ = 0;
        this.durationMillis_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
        this.clientId_ = "";
        this.discoveryStrategy_ = 0;
        this.deviceType_ = GeneratedMessageV3.emptyIntList();
        this.scanMode_ = 0;
    }

    public static DeviceDiscoveryParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DeviceDiscoveryParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DeviceDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DeviceDiscoveryParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
