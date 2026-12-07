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
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.InternalAgentClientOrBuilder;
import com.oplus.pantaconnect.agents.StrategyType;
import com.oplus.pantaconnect.agents.carambola;
import com.oplus.pantaconnect.agents.cherry;
import com.oplus.pantaconnect.fusionservice.FusionWakeupParams;
import com.oplus.pantaconnect.fusionservice.ServiceInfoParams;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class FusionPublishParams extends GeneratedMessageV3 implements FusionPublishParamsOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 1;
    public static final int DISCOVERYSTRATEGY_FIELD_NUMBER = 3;
    public static final int DISTANCE_FIELD_NUMBER = 9;
    public static final int DURATIONMILLIS_FIELD_NUMBER = 4;
    public static final int INCLUDEDEVICENAME_FIELD_NUMBER = 8;
    public static final int INTERVAL_FIELD_NUMBER = 5;
    public static final int SCREENOFFDISCOVERABLE_FIELD_NUMBER = 7;
    public static final int SERVICEINFO_FIELD_NUMBER = 2;
    public static final int WAKEUP_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private InternalAgentClient client_;
    private int discoveryStrategy_;
    private long distance_;
    private long durationMillis_;
    private boolean includeDeviceName_;
    private int interval_;
    private byte memoizedIsInitialized;
    private boolean screenOffDiscoverable_;
    private ServiceInfoParams serviceInfo_;
    private FusionWakeupParams wakeup_;
    private static final FusionPublishParams DEFAULT_INSTANCE = new FusionPublishParams();
    private static final Parser<FusionPublishParams> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements FusionPublishParamsOrBuilder {
        private int bitField0_;
        private SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> clientBuilder_;
        private InternalAgentClient client_;
        private int discoveryStrategy_;
        private long distance_;
        private long durationMillis_;
        private boolean includeDeviceName_;
        private int interval_;
        private boolean screenOffDiscoverable_;
        private SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> serviceInfoBuilder_;
        private ServiceInfoParams serviceInfo_;
        private SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> wakeupBuilder_;
        private FusionWakeupParams wakeup_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(FusionPublishParams fusionPublishParams) {
            int i;
            int i2 = this.bitField0_;
            if ((i2 & 1) != 0) {
                SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
                fusionPublishParams.client_ = singleFieldBuilderV3 == null ? this.client_ : (InternalAgentClient) singleFieldBuilderV3.build();
            }
            if ((i2 & 2) != 0) {
                SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> singleFieldBuilderV32 = this.serviceInfoBuilder_;
                fusionPublishParams.serviceInfo_ = singleFieldBuilderV32 == null ? this.serviceInfo_ : (ServiceInfoParams) singleFieldBuilderV32.build();
            }
            if ((i2 & 4) != 0) {
                fusionPublishParams.discoveryStrategy_ = this.discoveryStrategy_;
            }
            if ((i2 & 8) != 0) {
                fusionPublishParams.durationMillis_ = this.durationMillis_;
            }
            if ((i2 & 16) != 0) {
                fusionPublishParams.interval_ = this.interval_;
            }
            if ((i2 & 32) != 0) {
                SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV33 = this.wakeupBuilder_;
                fusionPublishParams.wakeup_ = singleFieldBuilderV33 == null ? this.wakeup_ : (FusionWakeupParams) singleFieldBuilderV33.build();
                i = 1;
            } else {
                i = 0;
            }
            if ((i2 & 64) != 0) {
                fusionPublishParams.screenOffDiscoverable_ = this.screenOffDiscoverable_;
            }
            if ((i2 & 128) != 0) {
                fusionPublishParams.includeDeviceName_ = this.includeDeviceName_;
            }
            if ((i2 & 256) != 0) {
                fusionPublishParams.distance_ = this.distance_;
            }
            FusionPublishParams.access$1376(fusionPublishParams, i);
        }

        private SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> getClientFieldBuilder() {
            if (this.clientBuilder_ == null) {
                this.clientBuilder_ = new SingleFieldBuilderV3<>(getClient(), getParentForChildren(), isClean());
                this.client_ = null;
            }
            return this.clientBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.c;
        }

        private SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> getServiceInfoFieldBuilder() {
            if (this.serviceInfoBuilder_ == null) {
                this.serviceInfoBuilder_ = new SingleFieldBuilderV3<>(getServiceInfo(), getParentForChildren(), isClean());
                this.serviceInfo_ = null;
            }
            return this.serviceInfoBuilder_;
        }

        private SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> getWakeupFieldBuilder() {
            if (this.wakeupBuilder_ == null) {
                this.wakeupBuilder_ = new SingleFieldBuilderV3<>(getWakeup(), getParentForChildren(), isClean());
                this.wakeup_ = null;
            }
            return this.wakeupBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                getClientFieldBuilder();
                getServiceInfoFieldBuilder();
                getWakeupFieldBuilder();
            }
        }

        public Builder clearClient() {
            this.bitField0_ &= -2;
            this.client_ = null;
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.clientBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearDiscoveryStrategy() {
            this.bitField0_ &= -5;
            this.discoveryStrategy_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDistance() {
            this.bitField0_ &= -257;
            this.distance_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearDurationMillis() {
            this.bitField0_ &= -9;
            this.durationMillis_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearIncludeDeviceName() {
            this.bitField0_ &= -129;
            this.includeDeviceName_ = false;
            onChanged();
            return this;
        }

        public Builder clearInterval() {
            this.bitField0_ &= -17;
            this.interval_ = 0;
            onChanged();
            return this;
        }

        public Builder clearScreenOffDiscoverable() {
            this.bitField0_ &= -65;
            this.screenOffDiscoverable_ = false;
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

        public Builder clearWakeup() {
            this.bitField0_ &= -33;
            this.wakeup_ = null;
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.wakeupBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public InternalAgentClient getClient() {
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (InternalAgentClient) singleFieldBuilderV3.getMessage();
            }
            InternalAgentClient internalAgentClient = this.client_;
            return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
        }

        public InternalAgentClient.Builder getClientBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (InternalAgentClient.Builder) getClientFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public InternalAgentClientOrBuilder getClientOrBuilder() {
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (InternalAgentClientOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            InternalAgentClient internalAgentClient = this.client_;
            return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return aa8.c;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public StrategyType getDiscoveryStrategy() {
            StrategyType strategyTypeForNumber = StrategyType.forNumber(this.discoveryStrategy_);
            return strategyTypeForNumber == null ? StrategyType.UNRECOGNIZED : strategyTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public int getDiscoveryStrategyValue() {
            return this.discoveryStrategy_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public long getDistance() {
            return this.distance_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public long getDurationMillis() {
            return this.durationMillis_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public boolean getIncludeDeviceName() {
            return this.includeDeviceName_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public int getInterval() {
            return this.interval_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public boolean getScreenOffDiscoverable() {
            return this.screenOffDiscoverable_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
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

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public ServiceInfoParamsOrBuilder getServiceInfoOrBuilder() {
            SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> singleFieldBuilderV3 = this.serviceInfoBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (ServiceInfoParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            ServiceInfoParams serviceInfoParams = this.serviceInfo_;
            return serviceInfoParams == null ? ServiceInfoParams.getDefaultInstance() : serviceInfoParams;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public FusionWakeupParams getWakeup() {
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (FusionWakeupParams) singleFieldBuilderV3.getMessage();
            }
            FusionWakeupParams fusionWakeupParams = this.wakeup_;
            return fusionWakeupParams == null ? FusionWakeupParams.getDefaultInstance() : fusionWakeupParams;
        }

        public FusionWakeupParams.Builder getWakeupBuilder() {
            this.bitField0_ |= 32;
            onChanged();
            return (FusionWakeupParams.Builder) getWakeupFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public FusionWakeupParamsOrBuilder getWakeupOrBuilder() {
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (FusionWakeupParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            FusionWakeupParams fusionWakeupParams = this.wakeup_;
            return fusionWakeupParams == null ? FusionWakeupParams.getDefaultInstance() : fusionWakeupParams;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public boolean hasClient() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public boolean hasServiceInfo() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
        public boolean hasWakeup() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.d.ensureFieldAccessorsInitialized(FusionPublishParams.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeClient(InternalAgentClient internalAgentClient) {
            InternalAgentClient internalAgentClient2;
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(internalAgentClient);
            } else if ((this.bitField0_ & 1) == 0 || (internalAgentClient2 = this.client_) == null || internalAgentClient2 == InternalAgentClient.getDefaultInstance()) {
                this.client_ = internalAgentClient;
            } else {
                getClientBuilder().mergeFrom(internalAgentClient);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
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

        public Builder mergeWakeup(FusionWakeupParams fusionWakeupParams) {
            FusionWakeupParams fusionWakeupParams2;
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(fusionWakeupParams);
            } else if ((this.bitField0_ & 32) == 0 || (fusionWakeupParams2 = this.wakeup_) == null || fusionWakeupParams2 == FusionWakeupParams.getDefaultInstance()) {
                this.wakeup_ = fusionWakeupParams;
            } else {
                getWakeupBuilder().mergeFrom(fusionWakeupParams);
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setClient(InternalAgentClient internalAgentClient) {
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 == null) {
                internalAgentClient.getClass();
                this.client_ = internalAgentClient;
            } else {
                singleFieldBuilderV3.setMessage(internalAgentClient);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setDiscoveryStrategy(StrategyType strategyType) {
            strategyType.getClass();
            this.bitField0_ |= 4;
            this.discoveryStrategy_ = strategyType.getNumber();
            onChanged();
            return this;
        }

        public Builder setDiscoveryStrategyValue(int i) {
            this.discoveryStrategy_ = i;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setDistance(long j) {
            this.distance_ = j;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setDurationMillis(long j) {
            this.durationMillis_ = j;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setIncludeDeviceName(boolean z) {
            this.includeDeviceName_ = z;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setInterval(int i) {
            this.interval_ = i;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setScreenOffDiscoverable(boolean z) {
            this.screenOffDiscoverable_ = z;
            this.bitField0_ |= 64;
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

        public Builder setWakeup(FusionWakeupParams fusionWakeupParams) {
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 == null) {
                fusionWakeupParams.getClass();
                this.wakeup_ = fusionWakeupParams;
            } else {
                singleFieldBuilderV3.setMessage(fusionWakeupParams);
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.discoveryStrategy_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public FusionPublishParams build() {
            FusionPublishParams fusionPublishParamsBuildPartial = buildPartial();
            if (fusionPublishParamsBuildPartial.isInitialized()) {
                return fusionPublishParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) fusionPublishParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public FusionPublishParams buildPartial() {
            FusionPublishParams fusionPublishParams = new FusionPublishParams(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(fusionPublishParams);
            }
            onBuilt();
            return fusionPublishParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public FusionPublishParams getDefaultInstanceForType() {
            return FusionPublishParams.getDefaultInstance();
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
            this.client_ = null;
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.clientBuilder_ = null;
            }
            this.serviceInfo_ = null;
            SingleFieldBuilderV3<ServiceInfoParams, ServiceInfoParams.Builder, ServiceInfoParamsOrBuilder> singleFieldBuilderV32 = this.serviceInfoBuilder_;
            if (singleFieldBuilderV32 != null) {
                singleFieldBuilderV32.dispose();
                this.serviceInfoBuilder_ = null;
            }
            this.discoveryStrategy_ = 0;
            this.durationMillis_ = 0L;
            this.interval_ = 0;
            this.wakeup_ = null;
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV33 = this.wakeupBuilder_;
            if (singleFieldBuilderV33 != null) {
                singleFieldBuilderV33.dispose();
                this.wakeupBuilder_ = null;
            }
            this.screenOffDiscoverable_ = false;
            this.includeDeviceName_ = false;
            this.distance_ = 0L;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.discoveryStrategy_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof FusionPublishParams) {
                return mergeFrom((FusionPublishParams) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setClient(InternalAgentClient.Builder builder) {
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.client_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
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

        public Builder setWakeup(FusionWakeupParams.Builder builder) {
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.wakeup_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder mergeFrom(FusionPublishParams fusionPublishParams) {
            if (fusionPublishParams == FusionPublishParams.getDefaultInstance()) {
                return this;
            }
            if (fusionPublishParams.hasClient()) {
                mergeClient(fusionPublishParams.getClient());
            }
            if (fusionPublishParams.hasServiceInfo()) {
                mergeServiceInfo(fusionPublishParams.getServiceInfo());
            }
            if (fusionPublishParams.discoveryStrategy_ != 0) {
                setDiscoveryStrategyValue(fusionPublishParams.getDiscoveryStrategyValue());
            }
            if (fusionPublishParams.getDurationMillis() != 0) {
                setDurationMillis(fusionPublishParams.getDurationMillis());
            }
            if (fusionPublishParams.getInterval() != 0) {
                setInterval(fusionPublishParams.getInterval());
            }
            if (fusionPublishParams.hasWakeup()) {
                mergeWakeup(fusionPublishParams.getWakeup());
            }
            if (fusionPublishParams.getScreenOffDiscoverable()) {
                setScreenOffDiscoverable(fusionPublishParams.getScreenOffDiscoverable());
            }
            if (fusionPublishParams.getIncludeDeviceName()) {
                setIncludeDeviceName(fusionPublishParams.getIncludeDeviceName());
            }
            if (fusionPublishParams.getDistance() != 0) {
                setDistance(fusionPublishParams.getDistance());
            }
            mergeUnknownFields(fusionPublishParams.getUnknownFields());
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
                                codedInputStream.readMessage(getClientFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                codedInputStream.readMessage(getServiceInfoFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 2;
                            } else if (tag == 24) {
                                this.discoveryStrategy_ = codedInputStream.readEnum();
                                this.bitField0_ |= 4;
                            } else if (tag == 32) {
                                this.durationMillis_ = codedInputStream.readInt64();
                                this.bitField0_ |= 8;
                            } else if (tag == 40) {
                                this.interval_ = codedInputStream.readInt32();
                                this.bitField0_ |= 16;
                            } else if (tag == 50) {
                                codedInputStream.readMessage(getWakeupFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 32;
                            } else if (tag == 56) {
                                this.screenOffDiscoverable_ = codedInputStream.readBool();
                                this.bitField0_ |= 64;
                            } else if (tag == 64) {
                                this.includeDeviceName_ = codedInputStream.readBool();
                                this.bitField0_ |= 128;
                            } else if (tag != 72) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.distance_ = codedInputStream.readInt64();
                                this.bitField0_ |= 256;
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

    public class a extends AbstractParser<FusionPublishParams> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FusionPublishParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = FusionPublishParams.newBuilder();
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

    public /* synthetic */ FusionPublishParams(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static /* synthetic */ int access$1376(FusionPublishParams fusionPublishParams, int i) {
        int i2 = i | fusionPublishParams.bitField0_;
        fusionPublishParams.bitField0_ = i2;
        return i2;
    }

    public static FusionPublishParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.c;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static FusionPublishParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FusionPublishParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static FusionPublishParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<FusionPublishParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FusionPublishParams)) {
            return super.equals(obj);
        }
        FusionPublishParams fusionPublishParams = (FusionPublishParams) obj;
        if (hasClient() != fusionPublishParams.hasClient()) {
            return false;
        }
        if ((hasClient() && !getClient().equals(fusionPublishParams.getClient())) || hasServiceInfo() != fusionPublishParams.hasServiceInfo()) {
            return false;
        }
        if ((!hasServiceInfo() || getServiceInfo().equals(fusionPublishParams.getServiceInfo())) && this.discoveryStrategy_ == fusionPublishParams.discoveryStrategy_ && getDurationMillis() == fusionPublishParams.getDurationMillis() && getInterval() == fusionPublishParams.getInterval() && hasWakeup() == fusionPublishParams.hasWakeup()) {
            return (!hasWakeup() || getWakeup().equals(fusionPublishParams.getWakeup())) && getScreenOffDiscoverable() == fusionPublishParams.getScreenOffDiscoverable() && getIncludeDeviceName() == fusionPublishParams.getIncludeDeviceName() && getDistance() == fusionPublishParams.getDistance() && getUnknownFields().equals(fusionPublishParams.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public InternalAgentClient getClient() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public InternalAgentClientOrBuilder getClientOrBuilder() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public StrategyType getDiscoveryStrategy() {
        StrategyType strategyTypeForNumber = StrategyType.forNumber(this.discoveryStrategy_);
        return strategyTypeForNumber == null ? StrategyType.UNRECOGNIZED : strategyTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public int getDiscoveryStrategyValue() {
        return this.discoveryStrategy_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public long getDistance() {
        return this.distance_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public long getDurationMillis() {
        return this.durationMillis_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public boolean getIncludeDeviceName() {
        return this.includeDeviceName_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public int getInterval() {
        return this.interval_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<FusionPublishParams> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public boolean getScreenOffDiscoverable() {
        return this.screenOffDiscoverable_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeMessageSize = this.client_ != null ? CodedOutputStream.computeMessageSize(1, getClient()) : 0;
        if (this.serviceInfo_ != null) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getServiceInfo());
        }
        if (this.discoveryStrategy_ != StrategyType.BLE.getNumber()) {
            iComputeMessageSize += CodedOutputStream.computeEnumSize(3, this.discoveryStrategy_);
        }
        long j = this.durationMillis_;
        if (j != 0) {
            iComputeMessageSize += CodedOutputStream.computeInt64Size(4, j);
        }
        int i2 = this.interval_;
        if (i2 != 0) {
            iComputeMessageSize += CodedOutputStream.computeInt32Size(5, i2);
        }
        if ((1 & this.bitField0_) != 0) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(6, getWakeup());
        }
        boolean z = this.screenOffDiscoverable_;
        if (z) {
            iComputeMessageSize += CodedOutputStream.computeBoolSize(7, z);
        }
        boolean z2 = this.includeDeviceName_;
        if (z2) {
            iComputeMessageSize += CodedOutputStream.computeBoolSize(8, z2);
        }
        long j2 = this.distance_;
        if (j2 != 0) {
            iComputeMessageSize += CodedOutputStream.computeInt64Size(9, j2);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeMessageSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public ServiceInfoParams getServiceInfo() {
        ServiceInfoParams serviceInfoParams = this.serviceInfo_;
        return serviceInfoParams == null ? ServiceInfoParams.getDefaultInstance() : serviceInfoParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public ServiceInfoParamsOrBuilder getServiceInfoOrBuilder() {
        ServiceInfoParams serviceInfoParams = this.serviceInfo_;
        return serviceInfoParams == null ? ServiceInfoParams.getDefaultInstance() : serviceInfoParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public FusionWakeupParams getWakeup() {
        FusionWakeupParams fusionWakeupParams = this.wakeup_;
        return fusionWakeupParams == null ? FusionWakeupParams.getDefaultInstance() : fusionWakeupParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public FusionWakeupParamsOrBuilder getWakeupOrBuilder() {
        FusionWakeupParams fusionWakeupParams = this.wakeup_;
        return fusionWakeupParams == null ? FusionWakeupParams.getDefaultInstance() : fusionWakeupParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public boolean hasClient() {
        return this.client_ != null;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public boolean hasServiceInfo() {
        return this.serviceInfo_ != null;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionPublishParamsOrBuilder
    public boolean hasWakeup() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasClient()) {
            iHashCode = carambola.carambola(iHashCode, 37, 1, 53) + getClient().hashCode();
        }
        if (hasServiceInfo()) {
            iHashCode = carambola.carambola(iHashCode, 37, 2, 53) + getServiceInfo().hashCode();
        }
        int interval = getInterval() + ((((Internal.hashLong(getDurationMillis()) + cherry.carambola(carambola.carambola(iHashCode, 37, 3, 53), this.discoveryStrategy_, 37, 4, 53)) * 37) + 5) * 53);
        if (hasWakeup()) {
            interval = carambola.carambola(interval, 37, 6, 53) + getWakeup().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + ((Internal.hashLong(getDistance()) + ((((Internal.hashBoolean(getIncludeDeviceName()) + ((((Internal.hashBoolean(getScreenOffDiscoverable()) + carambola.carambola(interval, 37, 7, 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.d.ensureFieldAccessorsInitialized(FusionPublishParams.class, Builder.class);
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
        return new FusionPublishParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.client_ != null) {
            codedOutputStream.writeMessage(1, getClient());
        }
        if (this.serviceInfo_ != null) {
            codedOutputStream.writeMessage(2, getServiceInfo());
        }
        if (this.discoveryStrategy_ != StrategyType.BLE.getNumber()) {
            codedOutputStream.writeEnum(3, this.discoveryStrategy_);
        }
        long j = this.durationMillis_;
        if (j != 0) {
            codedOutputStream.writeInt64(4, j);
        }
        int i = this.interval_;
        if (i != 0) {
            codedOutputStream.writeInt32(5, i);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(6, getWakeup());
        }
        boolean z = this.screenOffDiscoverable_;
        if (z) {
            codedOutputStream.writeBool(7, z);
        }
        boolean z2 = this.includeDeviceName_;
        if (z2) {
            codedOutputStream.writeBool(8, z2);
        }
        long j2 = this.distance_;
        if (j2 != 0) {
            codedOutputStream.writeInt64(9, j2);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private FusionPublishParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.discoveryStrategy_ = 0;
        this.durationMillis_ = 0L;
        this.interval_ = 0;
        this.screenOffDiscoverable_ = false;
        this.includeDeviceName_ = false;
        this.distance_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(FusionPublishParams fusionPublishParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(fusionPublishParams);
    }

    public static FusionPublishParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static FusionPublishParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FusionPublishParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static FusionPublishParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public FusionPublishParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static FusionPublishParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static FusionPublishParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static FusionPublishParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static FusionPublishParams parseFrom(InputStream inputStream) throws IOException {
        return (FusionPublishParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static FusionPublishParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FusionPublishParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    private FusionPublishParams() {
        this.durationMillis_ = 0L;
        this.interval_ = 0;
        this.screenOffDiscoverable_ = false;
        this.includeDeviceName_ = false;
        this.distance_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
        this.discoveryStrategy_ = 0;
    }

    public static FusionPublishParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FusionPublishParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static FusionPublishParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FusionPublishParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
