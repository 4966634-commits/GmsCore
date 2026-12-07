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
public final class ServiceDiscoveryParams extends GeneratedMessageV3 implements ServiceDiscoveryParamsOrBuilder {
    public static final int DISCOVERYSTRATEGY_FIELD_NUMBER = 2;
    public static final int SERVICEFILTER_FIELD_NUMBER = 3;
    public static final int SERVICENAME_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int discoveryStrategy_;
    private byte memoizedIsInitialized;
    private int serviceFilter_;
    private volatile Object serviceName_;
    private static final ServiceDiscoveryParams DEFAULT_INSTANCE = new ServiceDiscoveryParams();
    private static final Parser<ServiceDiscoveryParams> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ServiceDiscoveryParamsOrBuilder {
        private int bitField0_;
        private int discoveryStrategy_;
        private int serviceFilter_;
        private Object serviceName_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(ServiceDiscoveryParams serviceDiscoveryParams) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                serviceDiscoveryParams.serviceName_ = this.serviceName_;
            }
            if ((i & 2) != 0) {
                serviceDiscoveryParams.discoveryStrategy_ = this.discoveryStrategy_;
            }
            if ((i & 4) != 0) {
                serviceDiscoveryParams.serviceFilter_ = this.serviceFilter_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return ka6.k;
        }

        public Builder clearDiscoveryStrategy() {
            this.bitField0_ &= -3;
            this.discoveryStrategy_ = 0;
            onChanged();
            return this;
        }

        public Builder clearServiceFilter() {
            this.bitField0_ &= -5;
            this.serviceFilter_ = 0;
            onChanged();
            return this;
        }

        public Builder clearServiceName() {
            this.serviceName_ = ServiceDiscoveryParams.getDefaultInstance().getServiceName();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return ka6.k;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
        public InternalDiscoveryStrategy getDiscoveryStrategy() {
            InternalDiscoveryStrategy internalDiscoveryStrategyForNumber = InternalDiscoveryStrategy.forNumber(this.discoveryStrategy_);
            return internalDiscoveryStrategyForNumber == null ? InternalDiscoveryStrategy.UNRECOGNIZED : internalDiscoveryStrategyForNumber;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
        public int getDiscoveryStrategyValue() {
            return this.discoveryStrategy_;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
        public InternalServiceFilter getServiceFilter() {
            InternalServiceFilter internalServiceFilterForNumber = InternalServiceFilter.forNumber(this.serviceFilter_);
            return internalServiceFilterForNumber == null ? InternalServiceFilter.UNRECOGNIZED : internalServiceFilterForNumber;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
        public int getServiceFilterValue() {
            return this.serviceFilter_;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
        public String getServiceName() {
            Object obj = this.serviceName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.serviceName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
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
            return ka6.l.ensureFieldAccessorsInitialized(ServiceDiscoveryParams.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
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

        public Builder setServiceFilter(InternalServiceFilter internalServiceFilter) {
            internalServiceFilter.getClass();
            this.bitField0_ |= 4;
            this.serviceFilter_ = internalServiceFilter.getNumber();
            onChanged();
            return this;
        }

        public Builder setServiceFilterValue(int i) {
            this.serviceFilter_ = i;
            this.bitField0_ |= 4;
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
            this.serviceFilter_ = 0;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ServiceDiscoveryParams build() {
            ServiceDiscoveryParams serviceDiscoveryParamsBuildPartial = buildPartial();
            if (serviceDiscoveryParamsBuildPartial.isInitialized()) {
                return serviceDiscoveryParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) serviceDiscoveryParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ServiceDiscoveryParams buildPartial() {
            ServiceDiscoveryParams serviceDiscoveryParams = new ServiceDiscoveryParams(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(serviceDiscoveryParams);
            }
            onBuilt();
            return serviceDiscoveryParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public ServiceDiscoveryParams getDefaultInstanceForType() {
            return ServiceDiscoveryParams.getDefaultInstance();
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
            this.serviceFilter_ = 0;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.serviceName_ = "";
            this.discoveryStrategy_ = 0;
            this.serviceFilter_ = 0;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof ServiceDiscoveryParams) {
                return mergeFrom((ServiceDiscoveryParams) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ServiceDiscoveryParams serviceDiscoveryParams) {
            if (serviceDiscoveryParams == ServiceDiscoveryParams.getDefaultInstance()) {
                return this;
            }
            if (!serviceDiscoveryParams.getServiceName().isEmpty()) {
                this.serviceName_ = serviceDiscoveryParams.serviceName_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (serviceDiscoveryParams.discoveryStrategy_ != 0) {
                setDiscoveryStrategyValue(serviceDiscoveryParams.getDiscoveryStrategyValue());
            }
            if (serviceDiscoveryParams.serviceFilter_ != 0) {
                setServiceFilterValue(serviceDiscoveryParams.getServiceFilterValue());
            }
            mergeUnknownFields(serviceDiscoveryParams.getUnknownFields());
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
                            } else if (tag != 24) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.serviceFilter_ = codedInputStream.readEnum();
                                this.bitField0_ |= 4;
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

    public class a extends AbstractParser<ServiceDiscoveryParams> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServiceDiscoveryParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = ServiceDiscoveryParams.newBuilder();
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

    public /* synthetic */ ServiceDiscoveryParams(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static ServiceDiscoveryParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return ka6.k;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ServiceDiscoveryParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ServiceDiscoveryParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ServiceDiscoveryParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<ServiceDiscoveryParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ServiceDiscoveryParams)) {
            return super.equals(obj);
        }
        ServiceDiscoveryParams serviceDiscoveryParams = (ServiceDiscoveryParams) obj;
        return getServiceName().equals(serviceDiscoveryParams.getServiceName()) && this.discoveryStrategy_ == serviceDiscoveryParams.discoveryStrategy_ && this.serviceFilter_ == serviceDiscoveryParams.serviceFilter_ && getUnknownFields().equals(serviceDiscoveryParams.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
    public InternalDiscoveryStrategy getDiscoveryStrategy() {
        InternalDiscoveryStrategy internalDiscoveryStrategyForNumber = InternalDiscoveryStrategy.forNumber(this.discoveryStrategy_);
        return internalDiscoveryStrategyForNumber == null ? InternalDiscoveryStrategy.UNRECOGNIZED : internalDiscoveryStrategyForNumber;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
    public int getDiscoveryStrategyValue() {
        return this.discoveryStrategy_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<ServiceDiscoveryParams> getParserForType() {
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
        if (this.serviceFilter_ != InternalServiceFilter.SAME_SERVICE.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(3, this.serviceFilter_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
    public InternalServiceFilter getServiceFilter() {
        InternalServiceFilter internalServiceFilterForNumber = InternalServiceFilter.forNumber(this.serviceFilter_);
        return internalServiceFilterForNumber == null ? InternalServiceFilter.UNRECOGNIZED : internalServiceFilterForNumber;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
    public int getServiceFilterValue() {
        return this.serviceFilter_;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
    public String getServiceName() {
        Object obj = this.serviceName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.serviceName_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.discovery.ServiceDiscoveryParamsOrBuilder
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
        int iHashCode = getUnknownFields().hashCode() + ((cherry.carambola((((getServiceName().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53, this.discoveryStrategy_, 37, 3, 53) + this.serviceFilter_) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return ka6.l.ensureFieldAccessorsInitialized(ServiceDiscoveryParams.class, Builder.class);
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
        return new ServiceDiscoveryParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.serviceName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.serviceName_);
        }
        if (this.discoveryStrategy_ != InternalDiscoveryStrategy.BLE.getNumber()) {
            codedOutputStream.writeEnum(2, this.discoveryStrategy_);
        }
        if (this.serviceFilter_ != InternalServiceFilter.SAME_SERVICE.getNumber()) {
            codedOutputStream.writeEnum(3, this.serviceFilter_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private ServiceDiscoveryParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.serviceName_ = "";
        this.discoveryStrategy_ = 0;
        this.serviceFilter_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ServiceDiscoveryParams serviceDiscoveryParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(serviceDiscoveryParams);
    }

    public static ServiceDiscoveryParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ServiceDiscoveryParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceDiscoveryParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServiceDiscoveryParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public ServiceDiscoveryParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static ServiceDiscoveryParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ServiceDiscoveryParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static ServiceDiscoveryParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    private ServiceDiscoveryParams() {
        this.serviceName_ = "";
        this.discoveryStrategy_ = 0;
        this.serviceFilter_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.serviceName_ = "";
        this.discoveryStrategy_ = 0;
        this.serviceFilter_ = 0;
    }

    public static ServiceDiscoveryParams parseFrom(InputStream inputStream) throws IOException {
        return (ServiceDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ServiceDiscoveryParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServiceDiscoveryParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ServiceDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ServiceDiscoveryParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
