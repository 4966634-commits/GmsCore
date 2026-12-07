package com.oplus.pantaconnect.fusionservice;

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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.aa8;
import com.oplus.pantaconnect.agents.StrategyType;
import com.oplus.pantaconnect.agents.carambola;
import com.oplus.pantaconnect.fusionservice.ServiceInfoParams;
import com.oplus.pantaconnect.fusionservice.TerminalInfoParams;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class ServiceNodeParams extends GeneratedMessageV3 implements ServiceNodeParamsOrBuilder {
    public static final int DISCOVERYTYPE_FIELD_NUMBER = 4;
    public static final int SERVICEID_FIELD_NUMBER = 1;
    public static final int SERVICEINFO_FIELD_NUMBER = 2;
    public static final int TERMINALINFO_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int discoveryType_;
    private byte memoizedIsInitialized;
    private volatile Object serviceId_;
    private ServiceInfoParams serviceInfo_;
    private TerminalInfoParams terminalInfo_;
    private static final ServiceNodeParams DEFAULT_INSTANCE = new ServiceNodeParams();
    private static final Parser<ServiceNodeParams> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ServiceNodeParamsOrBuilder {
        private int bitField0_;
        private int discoveryType_;
        private Object serviceId_;
        private SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> serviceInfoBuilder_;
        private ServiceInfoParams serviceInfo_;
        private SingleFieldBuilderV3<TerminalInfoParams, TerminalInfoParams.Builder, TerminalInfoParamsOrBuilder> terminalInfoBuilder_;
        private TerminalInfoParams terminalInfo_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(ServiceNodeParams serviceNodeParams) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                serviceNodeParams.serviceId_ = this.serviceId_;
            }
            if ((i & 2) != 0) {
                SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> singleFieldBuilderV3 = this.serviceInfoBuilder_;
                serviceNodeParams.serviceInfo_ = singleFieldBuilderV3 == null ? this.serviceInfo_ : (ServiceInfoParams) singleFieldBuilderV3.build();
            }
            if ((i & 4) != 0) {
                SingleFieldBuilderV3<TerminalInfoParams, TerminalInfoParams.Builder, TerminalInfoParamsOrBuilder> singleFieldBuilderV32 = this.terminalInfoBuilder_;
                serviceNodeParams.terminalInfo_ = singleFieldBuilderV32 == null ? this.terminalInfo_ : (TerminalInfoParams) singleFieldBuilderV32.build();
            }
            if ((i & 8) != 0) {
                serviceNodeParams.discoveryType_ = this.discoveryType_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.g;
        }

        private SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> getServiceInfoFieldBuilder() {
            if (this.serviceInfoBuilder_ == null) {
                this.serviceInfoBuilder_ = new SingleFieldBuilderV3<>(getServiceInfo(), getParentForChildren(), isClean());
                this.serviceInfo_ = null;
            }
            return this.serviceInfoBuilder_;
        }

        private SingleFieldBuilderV3<TerminalInfoParams, TerminalInfoParams.Builder, TerminalInfoParamsOrBuilder> getTerminalInfoFieldBuilder() {
            if (this.terminalInfoBuilder_ == null) {
                this.terminalInfoBuilder_ = new SingleFieldBuilderV3<>(getTerminalInfo(), getParentForChildren(), isClean());
                this.terminalInfo_ = null;
            }
            return this.terminalInfoBuilder_;
        }

        public Builder clearDiscoveryType() {
            this.bitField0_ &= -9;
            this.discoveryType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearServiceId() {
            this.serviceId_ = ServiceNodeParams.getDefaultInstance().getServiceId();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearServiceInfo() {
            this.bitField0_ &= -3;
            this.serviceInfo_ = null;
            SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> singleFieldBuilderV3 = this.serviceInfoBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.serviceInfoBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearTerminalInfo() {
            this.bitField0_ &= -5;
            this.terminalInfo_ = null;
            SingleFieldBuilderV3<TerminalInfoParams, TerminalInfoParams.Builder, TerminalInfoParamsOrBuilder> singleFieldBuilderV3 = this.terminalInfoBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.terminalInfoBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return aa8.g;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
        public StrategyType getDiscoveryType() {
            StrategyType strategyTypeForNumber = StrategyType.forNumber(this.discoveryType_);
            return strategyTypeForNumber == null ? StrategyType.UNRECOGNIZED : strategyTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
        public int getDiscoveryTypeValue() {
            return this.discoveryType_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
        public String getServiceId() {
            Object obj = this.serviceId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.serviceId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
        public ByteString getServiceIdBytes() {
            Object obj = this.serviceId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.serviceId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
        public ServiceInfoParams getServiceInfo() {
            SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> singleFieldBuilderV3 = this.serviceInfoBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (ServiceInfoParams) singleFieldBuilderV3.getMessage();
            }
            ServiceInfoParams serviceInfoParams = this.serviceInfo_;
            return serviceInfoParams == null ? ServiceInfoParams.getDefaultInstance() : serviceInfoParams;
        }

        public ServiceInfoParams.Builder getServiceInfoBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (ServiceInfoParams.Builder) getServiceInfoFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
        public ServiceInfoParamsOrBuilder getServiceInfoOrBuilder() {
            SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> singleFieldBuilderV3 = this.serviceInfoBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (ServiceInfoParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            ServiceInfoParams serviceInfoParams = this.serviceInfo_;
            return serviceInfoParams == null ? ServiceInfoParams.getDefaultInstance() : serviceInfoParams;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
        public TerminalInfoParams getTerminalInfo() {
            SingleFieldBuilderV3<TerminalInfoParams, TerminalInfoParams.Builder, TerminalInfoParamsOrBuilder> singleFieldBuilderV3 = this.terminalInfoBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (TerminalInfoParams) singleFieldBuilderV3.getMessage();
            }
            TerminalInfoParams terminalInfoParams = this.terminalInfo_;
            return terminalInfoParams == null ? TerminalInfoParams.getDefaultInstance() : terminalInfoParams;
        }

        public TerminalInfoParams.Builder getTerminalInfoBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (TerminalInfoParams.Builder) getTerminalInfoFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
        public TerminalInfoParamsOrBuilder getTerminalInfoOrBuilder() {
            SingleFieldBuilderV3<TerminalInfoParams, TerminalInfoParams.Builder, TerminalInfoParamsOrBuilder> singleFieldBuilderV3 = this.terminalInfoBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (TerminalInfoParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            TerminalInfoParams terminalInfoParams = this.terminalInfo_;
            return terminalInfoParams == null ? TerminalInfoParams.getDefaultInstance() : terminalInfoParams;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
        public boolean hasServiceInfo() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
        public boolean hasTerminalInfo() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.h.ensureFieldAccessorsInitialized(ServiceNodeParams.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeServiceInfo(ServiceInfoParams serviceInfoParams) {
            ServiceInfoParams serviceInfoParams2;
            SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> singleFieldBuilderV3 = this.serviceInfoBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(serviceInfoParams);
            } else if ((this.bitField0_ & 2) == 0 || (serviceInfoParams2 = this.serviceInfo_) == null || serviceInfoParams2 == ServiceInfoParams.getDefaultInstance()) {
                this.serviceInfo_ = serviceInfoParams;
            } else {
                getServiceInfoBuilder().mergeFrom(serviceInfoParams);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder mergeTerminalInfo(TerminalInfoParams terminalInfoParams) {
            TerminalInfoParams terminalInfoParams2;
            SingleFieldBuilderV3<TerminalInfoParams, TerminalInfoParams.Builder, TerminalInfoParamsOrBuilder> singleFieldBuilderV3 = this.terminalInfoBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(terminalInfoParams);
            } else if ((this.bitField0_ & 4) == 0 || (terminalInfoParams2 = this.terminalInfo_) == null || terminalInfoParams2 == TerminalInfoParams.getDefaultInstance()) {
                this.terminalInfo_ = terminalInfoParams;
            } else {
                getTerminalInfoBuilder().mergeFrom(terminalInfoParams);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setDiscoveryType(StrategyType strategyType) {
            strategyType.getClass();
            this.bitField0_ |= 8;
            this.discoveryType_ = strategyType.getNumber();
            onChanged();
            return this;
        }

        public Builder setDiscoveryTypeValue(int i) {
            this.discoveryType_ = i;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setServiceId(String str) {
            str.getClass();
            this.serviceId_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setServiceIdBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.serviceId_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setServiceInfo(ServiceInfoParams serviceInfoParams) {
            SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> singleFieldBuilderV3 = this.serviceInfoBuilder_;
            if (singleFieldBuilderV3 == null) {
                serviceInfoParams.getClass();
                this.serviceInfo_ = serviceInfoParams;
            } else {
                singleFieldBuilderV3.setMessage(serviceInfoParams);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setTerminalInfo(TerminalInfoParams terminalInfoParams) {
            SingleFieldBuilderV3<TerminalInfoParams, TerminalInfoParams.Builder, TerminalInfoParamsOrBuilder> singleFieldBuilderV3 = this.terminalInfoBuilder_;
            if (singleFieldBuilderV3 == null) {
                terminalInfoParams.getClass();
                this.terminalInfo_ = terminalInfoParams;
            } else {
                singleFieldBuilderV3.setMessage(terminalInfoParams);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.serviceId_ = "";
            this.discoveryType_ = 0;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ServiceNodeParams build() {
            ServiceNodeParams serviceNodeParamsBuildPartial = buildPartial();
            if (serviceNodeParamsBuildPartial.isInitialized()) {
                return serviceNodeParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) serviceNodeParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ServiceNodeParams buildPartial() {
            ServiceNodeParams serviceNodeParams = new ServiceNodeParams(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(serviceNodeParams);
            }
            onBuilt();
            return serviceNodeParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public ServiceNodeParams getDefaultInstanceForType() {
            return ServiceNodeParams.getDefaultInstance();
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
            this.serviceId_ = "";
            this.serviceInfo_ = null;
            SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> singleFieldBuilderV3 = this.serviceInfoBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.serviceInfoBuilder_ = null;
            }
            this.terminalInfo_ = null;
            SingleFieldBuilderV3<TerminalInfoParams, TerminalInfoParams.Builder, TerminalInfoParamsOrBuilder> singleFieldBuilderV32 = this.terminalInfoBuilder_;
            if (singleFieldBuilderV32 != null) {
                singleFieldBuilderV32.dispose();
                this.terminalInfoBuilder_ = null;
            }
            this.discoveryType_ = 0;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.serviceId_ = "";
            this.discoveryType_ = 0;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof ServiceNodeParams) {
                return mergeFrom((ServiceNodeParams) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setServiceInfo(ServiceInfoParams.Builder builder) {
            SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> singleFieldBuilderV3 = this.serviceInfoBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.serviceInfo_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setTerminalInfo(TerminalInfoParams.Builder builder) {
            SingleFieldBuilderV3<TerminalInfoParams, TerminalInfoParams.Builder, TerminalInfoParamsOrBuilder> singleFieldBuilderV3 = this.terminalInfoBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.terminalInfo_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeFrom(ServiceNodeParams serviceNodeParams) {
            if (serviceNodeParams == ServiceNodeParams.getDefaultInstance()) {
                return this;
            }
            if (!serviceNodeParams.getServiceId().isEmpty()) {
                this.serviceId_ = serviceNodeParams.serviceId_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (serviceNodeParams.hasServiceInfo()) {
                mergeServiceInfo(serviceNodeParams.getServiceInfo());
            }
            if (serviceNodeParams.hasTerminalInfo()) {
                mergeTerminalInfo(serviceNodeParams.getTerminalInfo());
            }
            if (serviceNodeParams.discoveryType_ != 0) {
                setDiscoveryTypeValue(serviceNodeParams.getDiscoveryTypeValue());
            }
            mergeUnknownFields(serviceNodeParams.getUnknownFields());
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
                                this.serviceId_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                codedInputStream.readMessage(getServiceInfoFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 2;
                            } else if (tag == 26) {
                                codedInputStream.readMessage(getTerminalInfoFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 4;
                            } else if (tag != 32) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.discoveryType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 8;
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

    public class a extends AbstractParser<ServiceNodeParams> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServiceNodeParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = ServiceNodeParams.newBuilder();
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

    public /* synthetic */ ServiceNodeParams(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static ServiceNodeParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.g;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ServiceNodeParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ServiceNodeParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ServiceNodeParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<ServiceNodeParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ServiceNodeParams)) {
            return super.equals(obj);
        }
        ServiceNodeParams serviceNodeParams = (ServiceNodeParams) obj;
        if (!getServiceId().equals(serviceNodeParams.getServiceId()) || hasServiceInfo() != serviceNodeParams.hasServiceInfo()) {
            return false;
        }
        if ((!hasServiceInfo() || getServiceInfo().equals(serviceNodeParams.getServiceInfo())) && hasTerminalInfo() == serviceNodeParams.hasTerminalInfo()) {
            return (!hasTerminalInfo() || getTerminalInfo().equals(serviceNodeParams.getTerminalInfo())) && this.discoveryType_ == serviceNodeParams.discoveryType_ && getUnknownFields().equals(serviceNodeParams.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
    public StrategyType getDiscoveryType() {
        StrategyType strategyTypeForNumber = StrategyType.forNumber(this.discoveryType_);
        return strategyTypeForNumber == null ? StrategyType.UNRECOGNIZED : strategyTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
    public int getDiscoveryTypeValue() {
        return this.discoveryType_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<ServiceNodeParams> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.serviceId_) ? GeneratedMessageV3.computeStringSize(1, this.serviceId_) : 0;
        if (this.serviceInfo_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, getServiceInfo());
        }
        if (this.terminalInfo_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(3, getTerminalInfo());
        }
        if (this.discoveryType_ != StrategyType.BLE.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(4, this.discoveryType_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
    public String getServiceId() {
        Object obj = this.serviceId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.serviceId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
    public ByteString getServiceIdBytes() {
        Object obj = this.serviceId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.serviceId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
    public ServiceInfoParams getServiceInfo() {
        ServiceInfoParams serviceInfoParams = this.serviceInfo_;
        return serviceInfoParams == null ? ServiceInfoParams.getDefaultInstance() : serviceInfoParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
    public ServiceInfoParamsOrBuilder getServiceInfoOrBuilder() {
        ServiceInfoParams serviceInfoParams = this.serviceInfo_;
        return serviceInfoParams == null ? ServiceInfoParams.getDefaultInstance() : serviceInfoParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
    public TerminalInfoParams getTerminalInfo() {
        TerminalInfoParams terminalInfoParams = this.terminalInfo_;
        return terminalInfoParams == null ? TerminalInfoParams.getDefaultInstance() : terminalInfoParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
    public TerminalInfoParamsOrBuilder getTerminalInfoOrBuilder() {
        TerminalInfoParams terminalInfoParams = this.terminalInfo_;
        return terminalInfoParams == null ? TerminalInfoParams.getDefaultInstance() : terminalInfoParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
    public boolean hasServiceInfo() {
        return this.serviceInfo_ != null;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceNodeParamsOrBuilder
    public boolean hasTerminalInfo() {
        return this.terminalInfo_ != null;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getServiceId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        if (hasServiceInfo()) {
            iHashCode = getServiceInfo().hashCode() + carambola.carambola(iHashCode, 37, 2, 53);
        }
        if (hasTerminalInfo()) {
            iHashCode = getTerminalInfo().hashCode() + carambola.carambola(iHashCode, 37, 3, 53);
        }
        int iHashCode2 = getUnknownFields().hashCode() + ((carambola.carambola(iHashCode, 37, 4, 53) + this.discoveryType_) * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.h.ensureFieldAccessorsInitialized(ServiceNodeParams.class, Builder.class);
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
        return new ServiceNodeParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.serviceId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.serviceId_);
        }
        if (this.serviceInfo_ != null) {
            codedOutputStream.writeMessage(2, getServiceInfo());
        }
        if (this.terminalInfo_ != null) {
            codedOutputStream.writeMessage(3, getTerminalInfo());
        }
        if (this.discoveryType_ != StrategyType.BLE.getNumber()) {
            codedOutputStream.writeEnum(4, this.discoveryType_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private ServiceNodeParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.serviceId_ = "";
        this.discoveryType_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ServiceNodeParams serviceNodeParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(serviceNodeParams);
    }

    public static ServiceNodeParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ServiceNodeParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceNodeParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServiceNodeParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public ServiceNodeParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static ServiceNodeParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ServiceNodeParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    private ServiceNodeParams() {
        this.serviceId_ = "";
        this.discoveryType_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.serviceId_ = "";
        this.discoveryType_ = 0;
    }

    public static ServiceNodeParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static ServiceNodeParams parseFrom(InputStream inputStream) throws IOException {
        return (ServiceNodeParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ServiceNodeParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceNodeParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServiceNodeParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ServiceNodeParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ServiceNodeParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceNodeParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
