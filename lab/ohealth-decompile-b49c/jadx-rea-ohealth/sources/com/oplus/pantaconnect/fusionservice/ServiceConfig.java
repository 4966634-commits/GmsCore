package com.oplus.pantaconnect.fusionservice;

import com.google.protobuf.AbstractMessage;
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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.aa8;
import com.oplus.pantaconnect.agents.carambola;
import com.oplus.pantaconnect.fusionservice.IntentParams;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class ServiceConfig extends GeneratedMessageV3 implements ServiceConfigOrBuilder {
    public static final int BIND_FLAGS_FIELD_NUMBER = 3;
    public static final int INTENT_PARAMS_FIELD_NUMBER = 1;
    public static final int LAUNCH_TYPE_FIELD_NUMBER = 2;
    public static final int UNBIND_DELAY_MS_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int bindFlags_;
    private int bitField0_;
    private IntentParams intentParams_;
    private int launchType_;
    private byte memoizedIsInitialized;
    private long unbindDelayMs_;
    private static final ServiceConfig DEFAULT_INSTANCE = new ServiceConfig();
    private static final Parser<ServiceConfig> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ServiceConfigOrBuilder {
        private int bindFlags_;
        private int bitField0_;
        private SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> intentParamsBuilder_;
        private IntentParams intentParams_;
        private int launchType_;
        private long unbindDelayMs_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(ServiceConfig serviceConfig) {
            int i;
            int i2 = this.bitField0_;
            if ((i2 & 1) != 0) {
                SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
                serviceConfig.intentParams_ = singleFieldBuilderV3 == null ? this.intentParams_ : (IntentParams) singleFieldBuilderV3.build();
            }
            if ((i2 & 2) != 0) {
                serviceConfig.launchType_ = this.launchType_;
            }
            if ((i2 & 4) != 0) {
                serviceConfig.bindFlags_ = this.bindFlags_;
                i = 1;
            } else {
                i = 0;
            }
            if ((i2 & 8) != 0) {
                serviceConfig.unbindDelayMs_ = this.unbindDelayMs_;
                i |= 2;
            }
            ServiceConfig.access$776(serviceConfig, i);
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.y;
        }

        private SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> getIntentParamsFieldBuilder() {
            if (this.intentParamsBuilder_ == null) {
                this.intentParamsBuilder_ = new SingleFieldBuilderV3<>(getIntentParams(), getParentForChildren(), isClean());
                this.intentParams_ = null;
            }
            return this.intentParamsBuilder_;
        }

        public Builder clearBindFlags() {
            this.bitField0_ &= -5;
            this.bindFlags_ = 0;
            onChanged();
            return this;
        }

        public Builder clearIntentParams() {
            this.bitField0_ &= -2;
            this.intentParams_ = null;
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.intentParamsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearLaunchType() {
            this.bitField0_ &= -3;
            this.launchType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearUnbindDelayMs() {
            this.bitField0_ &= -9;
            this.unbindDelayMs_ = 0L;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
        public int getBindFlags() {
            return this.bindFlags_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return aa8.y;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
        public IntentParams getIntentParams() {
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (IntentParams) singleFieldBuilderV3.getMessage();
            }
            IntentParams intentParams = this.intentParams_;
            return intentParams == null ? IntentParams.getDefaultInstance() : intentParams;
        }

        public IntentParams.Builder getIntentParamsBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (IntentParams.Builder) getIntentParamsFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
        public IntentParamsOrBuilder getIntentParamsOrBuilder() {
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (IntentParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            IntentParams intentParams = this.intentParams_;
            return intentParams == null ? IntentParams.getDefaultInstance() : intentParams;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
        public ServiceLaunchType getLaunchType() {
            ServiceLaunchType serviceLaunchTypeForNumber = ServiceLaunchType.forNumber(this.launchType_);
            return serviceLaunchTypeForNumber == null ? ServiceLaunchType.UNRECOGNIZED : serviceLaunchTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
        public int getLaunchTypeValue() {
            return this.launchType_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
        public long getUnbindDelayMs() {
            return this.unbindDelayMs_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
        public boolean hasBindFlags() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
        public boolean hasIntentParams() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
        public boolean hasUnbindDelayMs() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.z.ensureFieldAccessorsInitialized(ServiceConfig.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeIntentParams(IntentParams intentParams) {
            IntentParams intentParams2;
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(intentParams);
            } else if ((this.bitField0_ & 1) == 0 || (intentParams2 = this.intentParams_) == null || intentParams2 == IntentParams.getDefaultInstance()) {
                this.intentParams_ = intentParams;
            } else {
                getIntentParamsBuilder().mergeFrom(intentParams);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setBindFlags(int i) {
            this.bindFlags_ = i;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setIntentParams(IntentParams intentParams) {
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 == null) {
                intentParams.getClass();
                this.intentParams_ = intentParams;
            } else {
                singleFieldBuilderV3.setMessage(intentParams);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setLaunchType(ServiceLaunchType serviceLaunchType) {
            serviceLaunchType.getClass();
            this.bitField0_ |= 2;
            this.launchType_ = serviceLaunchType.getNumber();
            onChanged();
            return this;
        }

        public Builder setLaunchTypeValue(int i) {
            this.launchType_ = i;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setUnbindDelayMs(long j) {
            this.unbindDelayMs_ = j;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.launchType_ = 0;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ServiceConfig build() {
            ServiceConfig serviceConfigBuildPartial = buildPartial();
            if (serviceConfigBuildPartial.isInitialized()) {
                return serviceConfigBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) serviceConfigBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ServiceConfig buildPartial() {
            ServiceConfig serviceConfig = new ServiceConfig(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(serviceConfig);
            }
            onBuilt();
            return serviceConfig;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public ServiceConfig getDefaultInstanceForType() {
            return ServiceConfig.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.launchType_ = 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.intentParams_ = null;
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.intentParamsBuilder_ = null;
            }
            this.launchType_ = 0;
            this.bindFlags_ = 0;
            this.unbindDelayMs_ = 0L;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof ServiceConfig) {
                return mergeFrom((ServiceConfig) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setIntentParams(IntentParams.Builder builder) {
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.intentParams_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder mergeFrom(ServiceConfig serviceConfig) {
            if (serviceConfig == ServiceConfig.getDefaultInstance()) {
                return this;
            }
            if (serviceConfig.hasIntentParams()) {
                mergeIntentParams(serviceConfig.getIntentParams());
            }
            if (serviceConfig.launchType_ != 0) {
                setLaunchTypeValue(serviceConfig.getLaunchTypeValue());
            }
            if (serviceConfig.hasBindFlags()) {
                setBindFlags(serviceConfig.getBindFlags());
            }
            if (serviceConfig.hasUnbindDelayMs()) {
                setUnbindDelayMs(serviceConfig.getUnbindDelayMs());
            }
            mergeUnknownFields(serviceConfig.getUnknownFields());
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
                                codedInputStream.readMessage(getIntentParamsFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 1;
                            } else if (tag == 16) {
                                this.launchType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 2;
                            } else if (tag == 24) {
                                this.bindFlags_ = codedInputStream.readInt32();
                                this.bitField0_ |= 4;
                            } else if (tag != 32) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.unbindDelayMs_ = codedInputStream.readInt64();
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

    public class a extends AbstractParser<ServiceConfig> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServiceConfig parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = ServiceConfig.newBuilder();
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

    public /* synthetic */ ServiceConfig(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static /* synthetic */ int access$776(ServiceConfig serviceConfig, int i) {
        int i2 = i | serviceConfig.bitField0_;
        serviceConfig.bitField0_ = i2;
        return i2;
    }

    public static ServiceConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.y;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ServiceConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ServiceConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ServiceConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<ServiceConfig> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ServiceConfig)) {
            return super.equals(obj);
        }
        ServiceConfig serviceConfig = (ServiceConfig) obj;
        if (hasIntentParams() != serviceConfig.hasIntentParams()) {
            return false;
        }
        if ((hasIntentParams() && !getIntentParams().equals(serviceConfig.getIntentParams())) || this.launchType_ != serviceConfig.launchType_ || hasBindFlags() != serviceConfig.hasBindFlags()) {
            return false;
        }
        if ((!hasBindFlags() || getBindFlags() == serviceConfig.getBindFlags()) && hasUnbindDelayMs() == serviceConfig.hasUnbindDelayMs()) {
            return (!hasUnbindDelayMs() || getUnbindDelayMs() == serviceConfig.getUnbindDelayMs()) && getUnknownFields().equals(serviceConfig.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
    public int getBindFlags() {
        return this.bindFlags_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
    public IntentParams getIntentParams() {
        IntentParams intentParams = this.intentParams_;
        return intentParams == null ? IntentParams.getDefaultInstance() : intentParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
    public IntentParamsOrBuilder getIntentParamsOrBuilder() {
        IntentParams intentParams = this.intentParams_;
        return intentParams == null ? IntentParams.getDefaultInstance() : intentParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
    public ServiceLaunchType getLaunchType() {
        ServiceLaunchType serviceLaunchTypeForNumber = ServiceLaunchType.forNumber(this.launchType_);
        return serviceLaunchTypeForNumber == null ? ServiceLaunchType.UNRECOGNIZED : serviceLaunchTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
    public int getLaunchTypeValue() {
        return this.launchType_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<ServiceConfig> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeMessageSize = this.intentParams_ != null ? CodedOutputStream.computeMessageSize(1, getIntentParams()) : 0;
        if (this.launchType_ != ServiceLaunchType.START_SERVICE.getNumber()) {
            iComputeMessageSize += CodedOutputStream.computeEnumSize(2, this.launchType_);
        }
        if ((1 & this.bitField0_) != 0) {
            iComputeMessageSize += CodedOutputStream.computeInt32Size(3, this.bindFlags_);
        }
        if ((this.bitField0_ & 2) != 0) {
            iComputeMessageSize += CodedOutputStream.computeInt64Size(4, this.unbindDelayMs_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeMessageSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
    public long getUnbindDelayMs() {
        return this.unbindDelayMs_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
    public boolean hasBindFlags() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
    public boolean hasIntentParams() {
        return this.intentParams_ != null;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ServiceConfigOrBuilder
    public boolean hasUnbindDelayMs() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasIntentParams()) {
            iHashCode = carambola.carambola(iHashCode, 37, 1, 53) + getIntentParams().hashCode();
        }
        int iCarambola = carambola.carambola(iHashCode, 37, 2, 53) + this.launchType_;
        if (hasBindFlags()) {
            iCarambola = carambola.carambola(iCarambola, 37, 3, 53) + getBindFlags();
        }
        if (hasUnbindDelayMs()) {
            iCarambola = carambola.carambola(iCarambola, 37, 4, 53) + Internal.hashLong(getUnbindDelayMs());
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iCarambola * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.z.ensureFieldAccessorsInitialized(ServiceConfig.class, Builder.class);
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
        return new ServiceConfig();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.intentParams_ != null) {
            codedOutputStream.writeMessage(1, getIntentParams());
        }
        if (this.launchType_ != ServiceLaunchType.START_SERVICE.getNumber()) {
            codedOutputStream.writeEnum(2, this.launchType_);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeInt32(3, this.bindFlags_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeInt64(4, this.unbindDelayMs_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private ServiceConfig(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.launchType_ = 0;
        this.bindFlags_ = 0;
        this.unbindDelayMs_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ServiceConfig serviceConfig) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(serviceConfig);
    }

    public static ServiceConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ServiceConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServiceConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public ServiceConfig getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static ServiceConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ServiceConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static ServiceConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    private ServiceConfig() {
        this.bindFlags_ = 0;
        this.unbindDelayMs_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
        this.launchType_ = 0;
    }

    public static ServiceConfig parseFrom(InputStream inputStream) throws IOException {
        return (ServiceConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ServiceConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ServiceConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ServiceConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ServiceConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ServiceConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
