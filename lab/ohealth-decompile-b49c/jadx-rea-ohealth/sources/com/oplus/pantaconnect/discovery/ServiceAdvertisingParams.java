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
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.ka6;
import com.oplus.pantaconnect.agents.cherry;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class ServiceAdvertisingParams extends GeneratedMessageV3 implements ServiceAdvertisingParamsOrBuilder {
    public static final int DISCOVERABLEDEVICETYPE_FIELD_NUMBER = 3;
    public static final int DISCOVERABLESERVICEUSERTYPE_FIELD_NUMBER = 4;
    public static final int DISCOVERYSTRATEGY_FIELD_NUMBER = 2;
    public static final int SERVICEDATA_FIELD_NUMBER = 5;
    public static final int SERVICENAME_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int discoverableDeviceType_;
    private int discoverableServiceUserType_;
    private int discoveryStrategy_;
    private byte memoizedIsInitialized;
    private ByteString serviceData_;
    private volatile Object serviceName_;
    private static final ServiceAdvertisingParams DEFAULT_INSTANCE = new ServiceAdvertisingParams();
    private static final Parser<ServiceAdvertisingParams> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ServiceAdvertisingParamsOrBuilder {
        private int bitField0_;
        private int discoverableDeviceType_;
        private int discoverableServiceUserType_;
        private int discoveryStrategy_;
        private ByteString serviceData_;
        private Object serviceName_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(ServiceAdvertisingParams serviceAdvertisingParams) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                serviceAdvertisingParams.serviceName_ = this.serviceName_;
            }
            if ((i & 2) != 0) {
                serviceAdvertisingParams.discoveryStrategy_ = this.discoveryStrategy_;
            }
            if ((i & 4) != 0) {
                serviceAdvertisingParams.discoverableDeviceType_ = this.discoverableDeviceType_;
            }
            if ((i & 8) != 0) {
                serviceAdvertisingParams.discoverableServiceUserType_ = this.discoverableServiceUserType_;
            }
            if ((i & 16) != 0) {
                serviceAdvertisingParams.serviceData_ = this.serviceData_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return ka6.i;
        }

        public Builder clearDiscoverableDeviceType() {
            this.bitField0_ &= -5;
            this.discoverableDeviceType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDiscoverableServiceUserType() {
            this.bitField0_ &= -9;
            this.discoverableServiceUserType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDiscoveryStrategy() {
            this.bitField0_ &= -3;
            this.discoveryStrategy_ = 0;
            onChanged();
            return this;
        }

        public Builder clearServiceData() {
            this.bitField0_ &= -17;
            this.serviceData_ = ServiceAdvertisingParams.getDefaultInstance().getServiceData();
            onChanged();
            return this;
        }

        public Builder clearServiceName() {
            this.serviceName_ = ServiceAdvertisingParams.getDefaultInstance().getServiceName();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return ka6.i;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
        public InternalDiscoverableDeviceType getDiscoverableDeviceType() {
            InternalDiscoverableDeviceType internalDiscoverableDeviceTypeForNumber = InternalDiscoverableDeviceType.forNumber(this.discoverableDeviceType_);
            return internalDiscoverableDeviceTypeForNumber == null ? InternalDiscoverableDeviceType.UNRECOGNIZED : internalDiscoverableDeviceTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
        public int getDiscoverableDeviceTypeValue() {
            return this.discoverableDeviceType_;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
        public InternalDiscoverableServiceUserType getDiscoverableServiceUserType() {
            InternalDiscoverableServiceUserType internalDiscoverableServiceUserTypeForNumber = InternalDiscoverableServiceUserType.forNumber(this.discoverableServiceUserType_);
            return internalDiscoverableServiceUserTypeForNumber == null ? InternalDiscoverableServiceUserType.UNRECOGNIZED : internalDiscoverableServiceUserTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
        public int getDiscoverableServiceUserTypeValue() {
            return this.discoverableServiceUserType_;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
        public InternalDiscoveryStrategy getDiscoveryStrategy() {
            InternalDiscoveryStrategy internalDiscoveryStrategyForNumber = InternalDiscoveryStrategy.forNumber(this.discoveryStrategy_);
            return internalDiscoveryStrategyForNumber == null ? InternalDiscoveryStrategy.UNRECOGNIZED : internalDiscoveryStrategyForNumber;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
        public int getDiscoveryStrategyValue() {
            return this.discoveryStrategy_;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
        public ByteString getServiceData() {
            return this.serviceData_;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
        public String getServiceName() {
            Object obj = this.serviceName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.serviceName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
        public ByteString getServiceNameBytes() {
            Object obj = this.serviceName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.serviceName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return ka6.j.ensureFieldAccessorsInitialized(ServiceAdvertisingParams.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setDiscoverableDeviceType(InternalDiscoverableDeviceType internalDiscoverableDeviceType) {
            internalDiscoverableDeviceType.getClass();
            this.bitField0_ |= 4;
            this.discoverableDeviceType_ = internalDiscoverableDeviceType.getNumber();
            onChanged();
            return this;
        }

        public Builder setDiscoverableDeviceTypeValue(int i) {
            this.discoverableDeviceType_ = i;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setDiscoverableServiceUserType(InternalDiscoverableServiceUserType internalDiscoverableServiceUserType) {
            internalDiscoverableServiceUserType.getClass();
            this.bitField0_ |= 8;
            this.discoverableServiceUserType_ = internalDiscoverableServiceUserType.getNumber();
            onChanged();
            return this;
        }

        public Builder setDiscoverableServiceUserTypeValue(int i) {
            this.discoverableServiceUserType_ = i;
            this.bitField0_ |= 8;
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

        public Builder setServiceData(ByteString byteString) {
            byteString.getClass();
            this.serviceData_ = byteString;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setServiceName(String str) {
            str.getClass();
            this.serviceName_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setServiceNameBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.serviceName_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.serviceName_ = "";
            this.discoveryStrategy_ = 0;
            this.discoverableDeviceType_ = 0;
            this.discoverableServiceUserType_ = 0;
            this.serviceData_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ServiceAdvertisingParams build() {
            ServiceAdvertisingParams serviceAdvertisingParamsBuildPartial = buildPartial();
            if (serviceAdvertisingParamsBuildPartial.isInitialized()) {
                return serviceAdvertisingParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) serviceAdvertisingParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ServiceAdvertisingParams buildPartial() {
            ServiceAdvertisingParams serviceAdvertisingParams = new ServiceAdvertisingParams(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(serviceAdvertisingParams);
            }
            onBuilt();
            return serviceAdvertisingParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public ServiceAdvertisingParams getDefaultInstanceForType() {
            return ServiceAdvertisingParams.getDefaultInstance();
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
            this.serviceName_ = "";
            this.discoveryStrategy_ = 0;
            this.discoverableDeviceType_ = 0;
            this.discoverableServiceUserType_ = 0;
            this.serviceData_ = ByteString.EMPTY;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof ServiceAdvertisingParams) {
                return mergeFrom((ServiceAdvertisingParams) message);
            }
            super.mergeFrom(message);
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.serviceName_ = "";
            this.discoveryStrategy_ = 0;
            this.discoverableDeviceType_ = 0;
            this.discoverableServiceUserType_ = 0;
            this.serviceData_ = ByteString.EMPTY;
        }

        public Builder mergeFrom(ServiceAdvertisingParams serviceAdvertisingParams) {
            if (serviceAdvertisingParams == ServiceAdvertisingParams.getDefaultInstance()) {
                return this;
            }
            if (!serviceAdvertisingParams.getServiceName().isEmpty()) {
                this.serviceName_ = serviceAdvertisingParams.serviceName_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (serviceAdvertisingParams.discoveryStrategy_ != 0) {
                setDiscoveryStrategyValue(serviceAdvertisingParams.getDiscoveryStrategyValue());
            }
            if (serviceAdvertisingParams.discoverableDeviceType_ != 0) {
                setDiscoverableDeviceTypeValue(serviceAdvertisingParams.getDiscoverableDeviceTypeValue());
            }
            if (serviceAdvertisingParams.discoverableServiceUserType_ != 0) {
                setDiscoverableServiceUserTypeValue(serviceAdvertisingParams.getDiscoverableServiceUserTypeValue());
            }
            if (serviceAdvertisingParams.getServiceData() != ByteString.EMPTY) {
                setServiceData(serviceAdvertisingParams.getServiceData());
            }
            mergeUnknownFields(serviceAdvertisingParams.getUnknownFields());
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
                                this.serviceName_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            } else if (tag == 16) {
                                this.discoveryStrategy_ = codedInputStream.readEnum();
                                this.bitField0_ |= 2;
                            } else if (tag == 24) {
                                this.discoverableDeviceType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 4;
                            } else if (tag == 32) {
                                this.discoverableServiceUserType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 8;
                            } else if (tag != 42) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.serviceData_ = codedInputStream.readBytes();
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

    public class a extends AbstractParser<ServiceAdvertisingParams> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServiceAdvertisingParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = ServiceAdvertisingParams.newBuilder();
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

    public /* synthetic */ ServiceAdvertisingParams(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static ServiceAdvertisingParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ka6.i;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ServiceAdvertisingParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ServiceAdvertisingParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ServiceAdvertisingParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<ServiceAdvertisingParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ServiceAdvertisingParams)) {
            return super.equals(obj);
        }
        ServiceAdvertisingParams serviceAdvertisingParams = (ServiceAdvertisingParams) obj;
        return getServiceName().equals(serviceAdvertisingParams.getServiceName()) && this.discoveryStrategy_ == serviceAdvertisingParams.discoveryStrategy_ && this.discoverableDeviceType_ == serviceAdvertisingParams.discoverableDeviceType_ && this.discoverableServiceUserType_ == serviceAdvertisingParams.discoverableServiceUserType_ && getServiceData().equals(serviceAdvertisingParams.getServiceData()) && getUnknownFields().equals(serviceAdvertisingParams.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
    public InternalDiscoverableDeviceType getDiscoverableDeviceType() {
        InternalDiscoverableDeviceType internalDiscoverableDeviceTypeForNumber = InternalDiscoverableDeviceType.forNumber(this.discoverableDeviceType_);
        return internalDiscoverableDeviceTypeForNumber == null ? InternalDiscoverableDeviceType.UNRECOGNIZED : internalDiscoverableDeviceTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
    public int getDiscoverableDeviceTypeValue() {
        return this.discoverableDeviceType_;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
    public InternalDiscoverableServiceUserType getDiscoverableServiceUserType() {
        InternalDiscoverableServiceUserType internalDiscoverableServiceUserTypeForNumber = InternalDiscoverableServiceUserType.forNumber(this.discoverableServiceUserType_);
        return internalDiscoverableServiceUserTypeForNumber == null ? InternalDiscoverableServiceUserType.UNRECOGNIZED : internalDiscoverableServiceUserTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
    public int getDiscoverableServiceUserTypeValue() {
        return this.discoverableServiceUserType_;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
    public InternalDiscoveryStrategy getDiscoveryStrategy() {
        InternalDiscoveryStrategy internalDiscoveryStrategyForNumber = InternalDiscoveryStrategy.forNumber(this.discoveryStrategy_);
        return internalDiscoveryStrategyForNumber == null ? InternalDiscoveryStrategy.UNRECOGNIZED : internalDiscoveryStrategyForNumber;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
    public int getDiscoveryStrategyValue() {
        return this.discoveryStrategy_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<ServiceAdvertisingParams> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.serviceName_) ? GeneratedMessageV3.computeStringSize(1, this.serviceName_) : 0;
        if (this.discoveryStrategy_ != InternalDiscoveryStrategy.BLE.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(2, this.discoveryStrategy_);
        }
        if (this.discoverableDeviceType_ != InternalDiscoverableDeviceType.SAME_ACCOUNT_DEVICE.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(3, this.discoverableDeviceType_);
        }
        if (this.discoverableServiceUserType_ != InternalDiscoverableServiceUserType.PRIVATE.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(4, this.discoverableServiceUserType_);
        }
        if (!this.serviceData_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeBytesSize(5, this.serviceData_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
    public ByteString getServiceData() {
        return this.serviceData_;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
    public String getServiceName() {
        Object obj = this.serviceName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.serviceName_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceAdvertisingParamsOrBuilder
    public ByteString getServiceNameBytes() {
        Object obj = this.serviceName_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.serviceName_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((getServiceData().hashCode() + cherry.carambola(cherry.carambola(cherry.carambola((((getServiceName().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53, this.discoveryStrategy_, 37, 3, 53), this.discoverableDeviceType_, 37, 4, 53), this.discoverableServiceUserType_, 37, 5, 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ka6.j.ensureFieldAccessorsInitialized(ServiceAdvertisingParams.class, Builder.class);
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
        return new ServiceAdvertisingParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.serviceName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.serviceName_);
        }
        if (this.discoveryStrategy_ != InternalDiscoveryStrategy.BLE.getNumber()) {
            codedOutputStream.writeEnum(2, this.discoveryStrategy_);
        }
        if (this.discoverableDeviceType_ != InternalDiscoverableDeviceType.SAME_ACCOUNT_DEVICE.getNumber()) {
            codedOutputStream.writeEnum(3, this.discoverableDeviceType_);
        }
        if (this.discoverableServiceUserType_ != InternalDiscoverableServiceUserType.PRIVATE.getNumber()) {
            codedOutputStream.writeEnum(4, this.discoverableServiceUserType_);
        }
        if (!this.serviceData_.isEmpty()) {
            codedOutputStream.writeBytes(5, this.serviceData_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private ServiceAdvertisingParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.serviceName_ = "";
        this.discoveryStrategy_ = 0;
        this.discoverableDeviceType_ = 0;
        this.discoverableServiceUserType_ = 0;
        this.serviceData_ = ByteString.EMPTY;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ServiceAdvertisingParams serviceAdvertisingParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(serviceAdvertisingParams);
    }

    public static ServiceAdvertisingParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ServiceAdvertisingParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceAdvertisingParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServiceAdvertisingParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public ServiceAdvertisingParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static ServiceAdvertisingParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ServiceAdvertisingParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static ServiceAdvertisingParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static ServiceAdvertisingParams parseFrom(InputStream inputStream) throws IOException {
        return (ServiceAdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private ServiceAdvertisingParams() {
        this.serviceName_ = "";
        this.discoveryStrategy_ = 0;
        this.discoverableDeviceType_ = 0;
        this.discoverableServiceUserType_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.serviceData_ = byteString;
        this.memoizedIsInitialized = (byte) -1;
        this.serviceName_ = "";
        this.discoveryStrategy_ = 0;
        this.discoverableDeviceType_ = 0;
        this.discoverableServiceUserType_ = 0;
        this.serviceData_ = byteString;
    }

    public static ServiceAdvertisingParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceAdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServiceAdvertisingParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ServiceAdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ServiceAdvertisingParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceAdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
