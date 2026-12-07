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
import com.oplus.pantaconnect.fusionservice.DiscoveryFilterParams;
import com.oplus.pantaconnect.fusionservice.FusionWakeupParams;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class FusionDiscoveryParams extends GeneratedMessageV3 implements FusionDiscoveryParamsOrBuilder {
    public static final int ACCEPTSTICKYRESULT_FIELD_NUMBER = 6;
    public static final int CALLBACKTYPE_FIELD_NUMBER = 10;
    public static final int CLIENT_FIELD_NUMBER = 1;
    public static final int DISCOVERYFILTER_FIELD_NUMBER = 11;
    public static final int DISCOVERYSTRATEGY_FIELD_NUMBER = 2;
    public static final int DURATIONMILLIS_FIELD_NUMBER = 4;
    public static final int INTERVAL_FIELD_NUMBER = 5;
    public static final int MINRSSI_FIELD_NUMBER = 12;
    public static final int SCREENOFFDISCOVERABLE_FIELD_NUMBER = 9;
    public static final int STICKYTTL_FIELD_NUMBER = 7;
    public static final int WAKEUP_FIELD_NUMBER = 8;
    private static final long serialVersionUID = 0;
    private boolean acceptStickyResult_;
    private int bitField0_;
    private int callbackType_;
    private InternalAgentClient client_;
    private DiscoveryFilterParams discoveryFilter_;
    private int discoveryStrategy_;
    private long durationMillis_;
    private int interval_;
    private byte memoizedIsInitialized;
    private int minRssi_;
    private boolean screenOffDiscoverable_;
    private long stickyTTL_;
    private FusionWakeupParams wakeup_;
    private static final FusionDiscoveryParams DEFAULT_INSTANCE = new FusionDiscoveryParams();
    private static final Parser<FusionDiscoveryParams> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements FusionDiscoveryParamsOrBuilder {
        private boolean acceptStickyResult_;
        private int bitField0_;
        private int callbackType_;
        private SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> clientBuilder_;
        private InternalAgentClient client_;
        private SingleFieldBuilderV3<DiscoveryFilterParams, DiscoveryFilterParams.Builder, DiscoveryFilterParamsOrBuilder> discoveryFilterBuilder_;
        private DiscoveryFilterParams discoveryFilter_;
        private int discoveryStrategy_;
        private long durationMillis_;
        private int interval_;
        private int minRssi_;
        private boolean screenOffDiscoverable_;
        private long stickyTTL_;
        private SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> wakeupBuilder_;
        private FusionWakeupParams wakeup_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(FusionDiscoveryParams fusionDiscoveryParams) {
            int i;
            int i2 = this.bitField0_;
            if ((i2 & 1) != 0) {
                SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
                fusionDiscoveryParams.client_ = singleFieldBuilderV3 == null ? this.client_ : (InternalAgentClient) singleFieldBuilderV3.build();
            }
            if ((i2 & 2) != 0) {
                fusionDiscoveryParams.discoveryStrategy_ = this.discoveryStrategy_;
            }
            if ((i2 & 4) != 0) {
                fusionDiscoveryParams.durationMillis_ = this.durationMillis_;
            }
            if ((i2 & 8) != 0) {
                fusionDiscoveryParams.interval_ = this.interval_;
            }
            if ((i2 & 16) != 0) {
                fusionDiscoveryParams.acceptStickyResult_ = this.acceptStickyResult_;
            }
            if ((i2 & 32) != 0) {
                fusionDiscoveryParams.stickyTTL_ = this.stickyTTL_;
            }
            if ((i2 & 64) != 0) {
                SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV32 = this.wakeupBuilder_;
                fusionDiscoveryParams.wakeup_ = singleFieldBuilderV32 == null ? this.wakeup_ : (FusionWakeupParams) singleFieldBuilderV32.build();
                i = 1;
            } else {
                i = 0;
            }
            if ((i2 & 128) != 0) {
                fusionDiscoveryParams.screenOffDiscoverable_ = this.screenOffDiscoverable_;
            }
            if ((i2 & 256) != 0) {
                fusionDiscoveryParams.callbackType_ = this.callbackType_;
                i |= 2;
            }
            if ((i2 & 512) != 0) {
                SingleFieldBuilderV3<DiscoveryFilterParams, DiscoveryFilterParams.Builder, DiscoveryFilterParamsOrBuilder> singleFieldBuilderV33 = this.discoveryFilterBuilder_;
                fusionDiscoveryParams.discoveryFilter_ = singleFieldBuilderV33 == null ? this.discoveryFilter_ : (DiscoveryFilterParams) singleFieldBuilderV33.build();
                i |= 4;
            }
            if ((i2 & 1024) != 0) {
                fusionDiscoveryParams.minRssi_ = this.minRssi_;
                i |= 8;
            }
            FusionDiscoveryParams.access$1576(fusionDiscoveryParams, i);
        }

        private SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> getClientFieldBuilder() {
            if (this.clientBuilder_ == null) {
                this.clientBuilder_ = new SingleFieldBuilderV3<>(getClient(), getParentForChildren(), isClean());
                this.client_ = null;
            }
            return this.clientBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.e;
        }

        private SingleFieldBuilderV3<DiscoveryFilterParams, DiscoveryFilterParams.Builder, DiscoveryFilterParamsOrBuilder> getDiscoveryFilterFieldBuilder() {
            if (this.discoveryFilterBuilder_ == null) {
                this.discoveryFilterBuilder_ = new SingleFieldBuilderV3<>(getDiscoveryFilter(), getParentForChildren(), isClean());
                this.discoveryFilter_ = null;
            }
            return this.discoveryFilterBuilder_;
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
                getWakeupFieldBuilder();
                getDiscoveryFilterFieldBuilder();
            }
        }

        public Builder clearAcceptStickyResult() {
            this.bitField0_ &= -17;
            this.acceptStickyResult_ = false;
            onChanged();
            return this;
        }

        public Builder clearCallbackType() {
            this.bitField0_ &= -257;
            this.callbackType_ = 0;
            onChanged();
            return this;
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

        public Builder clearDiscoveryFilter() {
            this.bitField0_ &= -513;
            this.discoveryFilter_ = null;
            SingleFieldBuilderV3<DiscoveryFilterParams, DiscoveryFilterParams.Builder, DiscoveryFilterParamsOrBuilder> singleFieldBuilderV3 = this.discoveryFilterBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.discoveryFilterBuilder_ = null;
            }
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
            this.bitField0_ &= -5;
            this.durationMillis_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearInterval() {
            this.bitField0_ &= -9;
            this.interval_ = 0;
            onChanged();
            return this;
        }

        public Builder clearMinRssi() {
            this.bitField0_ &= -1025;
            this.minRssi_ = 0;
            onChanged();
            return this;
        }

        public Builder clearScreenOffDiscoverable() {
            this.bitField0_ &= -129;
            this.screenOffDiscoverable_ = false;
            onChanged();
            return this;
        }

        public Builder clearStickyTTL() {
            this.bitField0_ &= -33;
            this.stickyTTL_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearWakeup() {
            this.bitField0_ &= -65;
            this.wakeup_ = null;
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.wakeupBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public boolean getAcceptStickyResult() {
            return this.acceptStickyResult_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public ScanCallbackTypeParams getCallbackType() {
            ScanCallbackTypeParams scanCallbackTypeParamsForNumber = ScanCallbackTypeParams.forNumber(this.callbackType_);
            return scanCallbackTypeParamsForNumber == null ? ScanCallbackTypeParams.UNRECOGNIZED : scanCallbackTypeParamsForNumber;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public int getCallbackTypeValue() {
            return this.callbackType_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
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

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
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
            return aa8.e;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public DiscoveryFilterParams getDiscoveryFilter() {
            SingleFieldBuilderV3<DiscoveryFilterParams, DiscoveryFilterParams.Builder, DiscoveryFilterParamsOrBuilder> singleFieldBuilderV3 = this.discoveryFilterBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (DiscoveryFilterParams) singleFieldBuilderV3.getMessage();
            }
            DiscoveryFilterParams discoveryFilterParams = this.discoveryFilter_;
            return discoveryFilterParams == null ? DiscoveryFilterParams.getDefaultInstance() : discoveryFilterParams;
        }

        public DiscoveryFilterParams.Builder getDiscoveryFilterBuilder() {
            this.bitField0_ |= 512;
            onChanged();
            return (DiscoveryFilterParams.Builder) getDiscoveryFilterFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public DiscoveryFilterParamsOrBuilder getDiscoveryFilterOrBuilder() {
            SingleFieldBuilderV3<DiscoveryFilterParams, DiscoveryFilterParams.Builder, DiscoveryFilterParamsOrBuilder> singleFieldBuilderV3 = this.discoveryFilterBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (DiscoveryFilterParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            DiscoveryFilterParams discoveryFilterParams = this.discoveryFilter_;
            return discoveryFilterParams == null ? DiscoveryFilterParams.getDefaultInstance() : discoveryFilterParams;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public StrategyType getDiscoveryStrategy() {
            StrategyType strategyTypeForNumber = StrategyType.forNumber(this.discoveryStrategy_);
            return strategyTypeForNumber == null ? StrategyType.UNRECOGNIZED : strategyTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public int getDiscoveryStrategyValue() {
            return this.discoveryStrategy_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public long getDurationMillis() {
            return this.durationMillis_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public int getInterval() {
            return this.interval_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public int getMinRssi() {
            return this.minRssi_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public boolean getScreenOffDiscoverable() {
            return this.screenOffDiscoverable_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public long getStickyTTL() {
            return this.stickyTTL_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public FusionWakeupParams getWakeup() {
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (FusionWakeupParams) singleFieldBuilderV3.getMessage();
            }
            FusionWakeupParams fusionWakeupParams = this.wakeup_;
            return fusionWakeupParams == null ? FusionWakeupParams.getDefaultInstance() : fusionWakeupParams;
        }

        public FusionWakeupParams.Builder getWakeupBuilder() {
            this.bitField0_ |= 64;
            onChanged();
            return (FusionWakeupParams.Builder) getWakeupFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public FusionWakeupParamsOrBuilder getWakeupOrBuilder() {
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (FusionWakeupParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            FusionWakeupParams fusionWakeupParams = this.wakeup_;
            return fusionWakeupParams == null ? FusionWakeupParams.getDefaultInstance() : fusionWakeupParams;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public boolean hasCallbackType() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public boolean hasClient() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public boolean hasDiscoveryFilter() {
            return (this.bitField0_ & 512) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public boolean hasMinRssi() {
            return (this.bitField0_ & 1024) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
        public boolean hasWakeup() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.f.ensureFieldAccessorsInitialized(FusionDiscoveryParams.class, Builder.class);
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

        public Builder mergeDiscoveryFilter(DiscoveryFilterParams discoveryFilterParams) {
            DiscoveryFilterParams discoveryFilterParams2;
            SingleFieldBuilderV3<DiscoveryFilterParams, DiscoveryFilterParams.Builder, DiscoveryFilterParamsOrBuilder> singleFieldBuilderV3 = this.discoveryFilterBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(discoveryFilterParams);
            } else if ((this.bitField0_ & 512) == 0 || (discoveryFilterParams2 = this.discoveryFilter_) == null || discoveryFilterParams2 == DiscoveryFilterParams.getDefaultInstance()) {
                this.discoveryFilter_ = discoveryFilterParams;
            } else {
                getDiscoveryFilterBuilder().mergeFrom(discoveryFilterParams);
            }
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder mergeWakeup(FusionWakeupParams fusionWakeupParams) {
            FusionWakeupParams fusionWakeupParams2;
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(fusionWakeupParams);
            } else if ((this.bitField0_ & 64) == 0 || (fusionWakeupParams2 = this.wakeup_) == null || fusionWakeupParams2 == FusionWakeupParams.getDefaultInstance()) {
                this.wakeup_ = fusionWakeupParams;
            } else {
                getWakeupBuilder().mergeFrom(fusionWakeupParams);
            }
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setAcceptStickyResult(boolean z) {
            this.acceptStickyResult_ = z;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setCallbackType(ScanCallbackTypeParams scanCallbackTypeParams) {
            scanCallbackTypeParams.getClass();
            this.bitField0_ |= 256;
            this.callbackType_ = scanCallbackTypeParams.getNumber();
            onChanged();
            return this;
        }

        public Builder setCallbackTypeValue(int i) {
            this.callbackType_ = i;
            this.bitField0_ |= 256;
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

        public Builder setDiscoveryFilter(DiscoveryFilterParams discoveryFilterParams) {
            SingleFieldBuilderV3<DiscoveryFilterParams, DiscoveryFilterParams.Builder, DiscoveryFilterParamsOrBuilder> singleFieldBuilderV3 = this.discoveryFilterBuilder_;
            if (singleFieldBuilderV3 == null) {
                discoveryFilterParams.getClass();
                this.discoveryFilter_ = discoveryFilterParams;
            } else {
                singleFieldBuilderV3.setMessage(discoveryFilterParams);
            }
            this.bitField0_ |= 512;
            onChanged();
            return this;
        }

        public Builder setDiscoveryStrategy(StrategyType strategyType) {
            strategyType.getClass();
            this.bitField0_ |= 2;
            this.discoveryStrategy_ = strategyType.getNumber();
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
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setInterval(int i) {
            this.interval_ = i;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setMinRssi(int i) {
            this.minRssi_ = i;
            this.bitField0_ |= 1024;
            onChanged();
            return this;
        }

        public Builder setScreenOffDiscoverable(boolean z) {
            this.screenOffDiscoverable_ = z;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setStickyTTL(long j) {
            this.stickyTTL_ = j;
            this.bitField0_ |= 32;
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
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.discoveryStrategy_ = 0;
            this.callbackType_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public FusionDiscoveryParams build() {
            FusionDiscoveryParams fusionDiscoveryParamsBuildPartial = buildPartial();
            if (fusionDiscoveryParamsBuildPartial.isInitialized()) {
                return fusionDiscoveryParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) fusionDiscoveryParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public FusionDiscoveryParams buildPartial() {
            FusionDiscoveryParams fusionDiscoveryParams = new FusionDiscoveryParams(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(fusionDiscoveryParams);
            }
            onBuilt();
            return fusionDiscoveryParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public FusionDiscoveryParams getDefaultInstanceForType() {
            return FusionDiscoveryParams.getDefaultInstance();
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
            this.discoveryStrategy_ = 0;
            this.durationMillis_ = 0L;
            this.interval_ = 0;
            this.acceptStickyResult_ = false;
            this.stickyTTL_ = 0L;
            this.wakeup_ = null;
            SingleFieldBuilderV3<FusionWakeupParams, FusionWakeupParams.Builder, FusionWakeupParamsOrBuilder> singleFieldBuilderV32 = this.wakeupBuilder_;
            if (singleFieldBuilderV32 != null) {
                singleFieldBuilderV32.dispose();
                this.wakeupBuilder_ = null;
            }
            this.screenOffDiscoverable_ = false;
            this.callbackType_ = 0;
            this.discoveryFilter_ = null;
            SingleFieldBuilderV3<DiscoveryFilterParams, DiscoveryFilterParams.Builder, DiscoveryFilterParamsOrBuilder> singleFieldBuilderV33 = this.discoveryFilterBuilder_;
            if (singleFieldBuilderV33 != null) {
                singleFieldBuilderV33.dispose();
                this.discoveryFilterBuilder_ = null;
            }
            this.minRssi_ = 0;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.discoveryStrategy_ = 0;
            this.callbackType_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof FusionDiscoveryParams) {
                return mergeFrom((FusionDiscoveryParams) message);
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

        public Builder setDiscoveryFilter(DiscoveryFilterParams.Builder builder) {
            SingleFieldBuilderV3<DiscoveryFilterParams, DiscoveryFilterParams.Builder, DiscoveryFilterParamsOrBuilder> singleFieldBuilderV3 = this.discoveryFilterBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.discoveryFilter_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 512;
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
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder mergeFrom(FusionDiscoveryParams fusionDiscoveryParams) {
            if (fusionDiscoveryParams == FusionDiscoveryParams.getDefaultInstance()) {
                return this;
            }
            if (fusionDiscoveryParams.hasClient()) {
                mergeClient(fusionDiscoveryParams.getClient());
            }
            if (fusionDiscoveryParams.discoveryStrategy_ != 0) {
                setDiscoveryStrategyValue(fusionDiscoveryParams.getDiscoveryStrategyValue());
            }
            if (fusionDiscoveryParams.getDurationMillis() != 0) {
                setDurationMillis(fusionDiscoveryParams.getDurationMillis());
            }
            if (fusionDiscoveryParams.getInterval() != 0) {
                setInterval(fusionDiscoveryParams.getInterval());
            }
            if (fusionDiscoveryParams.getAcceptStickyResult()) {
                setAcceptStickyResult(fusionDiscoveryParams.getAcceptStickyResult());
            }
            if (fusionDiscoveryParams.getStickyTTL() != 0) {
                setStickyTTL(fusionDiscoveryParams.getStickyTTL());
            }
            if (fusionDiscoveryParams.hasWakeup()) {
                mergeWakeup(fusionDiscoveryParams.getWakeup());
            }
            if (fusionDiscoveryParams.getScreenOffDiscoverable()) {
                setScreenOffDiscoverable(fusionDiscoveryParams.getScreenOffDiscoverable());
            }
            if (fusionDiscoveryParams.hasCallbackType()) {
                setCallbackType(fusionDiscoveryParams.getCallbackType());
            }
            if (fusionDiscoveryParams.hasDiscoveryFilter()) {
                mergeDiscoveryFilter(fusionDiscoveryParams.getDiscoveryFilter());
            }
            if (fusionDiscoveryParams.hasMinRssi()) {
                setMinRssi(fusionDiscoveryParams.getMinRssi());
            }
            mergeUnknownFields(fusionDiscoveryParams.getUnknownFields());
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
                        switch (tag) {
                            case 0:
                                z = true;
                            case 10:
                                codedInputStream.readMessage(getClientFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 1;
                            case 16:
                                this.discoveryStrategy_ = codedInputStream.readEnum();
                                this.bitField0_ |= 2;
                            case 32:
                                this.durationMillis_ = codedInputStream.readInt64();
                                this.bitField0_ |= 4;
                            case 40:
                                this.interval_ = codedInputStream.readInt32();
                                this.bitField0_ |= 8;
                            case 48:
                                this.acceptStickyResult_ = codedInputStream.readBool();
                                this.bitField0_ |= 16;
                            case 56:
                                this.stickyTTL_ = codedInputStream.readInt64();
                                this.bitField0_ |= 32;
                            case 66:
                                codedInputStream.readMessage(getWakeupFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 64;
                            case 72:
                                this.screenOffDiscoverable_ = codedInputStream.readBool();
                                this.bitField0_ |= 128;
                            case 80:
                                this.callbackType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 256;
                            case 90:
                                codedInputStream.readMessage(getDiscoveryFilterFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 512;
                            case 96:
                                this.minRssi_ = codedInputStream.readInt32();
                                this.bitField0_ |= 1024;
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

    public class a extends AbstractParser<FusionDiscoveryParams> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FusionDiscoveryParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = FusionDiscoveryParams.newBuilder();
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

    public /* synthetic */ FusionDiscoveryParams(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static /* synthetic */ int access$1576(FusionDiscoveryParams fusionDiscoveryParams, int i) {
        int i2 = i | fusionDiscoveryParams.bitField0_;
        fusionDiscoveryParams.bitField0_ = i2;
        return i2;
    }

    public static FusionDiscoveryParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.e;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static FusionDiscoveryParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FusionDiscoveryParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static FusionDiscoveryParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<FusionDiscoveryParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FusionDiscoveryParams)) {
            return super.equals(obj);
        }
        FusionDiscoveryParams fusionDiscoveryParams = (FusionDiscoveryParams) obj;
        if (hasClient() != fusionDiscoveryParams.hasClient()) {
            return false;
        }
        if ((hasClient() && !getClient().equals(fusionDiscoveryParams.getClient())) || this.discoveryStrategy_ != fusionDiscoveryParams.discoveryStrategy_ || getDurationMillis() != fusionDiscoveryParams.getDurationMillis() || getInterval() != fusionDiscoveryParams.getInterval() || getAcceptStickyResult() != fusionDiscoveryParams.getAcceptStickyResult() || getStickyTTL() != fusionDiscoveryParams.getStickyTTL() || hasWakeup() != fusionDiscoveryParams.hasWakeup()) {
            return false;
        }
        if ((hasWakeup() && !getWakeup().equals(fusionDiscoveryParams.getWakeup())) || getScreenOffDiscoverable() != fusionDiscoveryParams.getScreenOffDiscoverable() || hasCallbackType() != fusionDiscoveryParams.hasCallbackType()) {
            return false;
        }
        if ((hasCallbackType() && this.callbackType_ != fusionDiscoveryParams.callbackType_) || hasDiscoveryFilter() != fusionDiscoveryParams.hasDiscoveryFilter()) {
            return false;
        }
        if ((!hasDiscoveryFilter() || getDiscoveryFilter().equals(fusionDiscoveryParams.getDiscoveryFilter())) && hasMinRssi() == fusionDiscoveryParams.hasMinRssi()) {
            return (!hasMinRssi() || getMinRssi() == fusionDiscoveryParams.getMinRssi()) && getUnknownFields().equals(fusionDiscoveryParams.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public boolean getAcceptStickyResult() {
        return this.acceptStickyResult_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public ScanCallbackTypeParams getCallbackType() {
        ScanCallbackTypeParams scanCallbackTypeParamsForNumber = ScanCallbackTypeParams.forNumber(this.callbackType_);
        return scanCallbackTypeParamsForNumber == null ? ScanCallbackTypeParams.UNRECOGNIZED : scanCallbackTypeParamsForNumber;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public int getCallbackTypeValue() {
        return this.callbackType_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public InternalAgentClient getClient() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public InternalAgentClientOrBuilder getClientOrBuilder() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public DiscoveryFilterParams getDiscoveryFilter() {
        DiscoveryFilterParams discoveryFilterParams = this.discoveryFilter_;
        return discoveryFilterParams == null ? DiscoveryFilterParams.getDefaultInstance() : discoveryFilterParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public DiscoveryFilterParamsOrBuilder getDiscoveryFilterOrBuilder() {
        DiscoveryFilterParams discoveryFilterParams = this.discoveryFilter_;
        return discoveryFilterParams == null ? DiscoveryFilterParams.getDefaultInstance() : discoveryFilterParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public StrategyType getDiscoveryStrategy() {
        StrategyType strategyTypeForNumber = StrategyType.forNumber(this.discoveryStrategy_);
        return strategyTypeForNumber == null ? StrategyType.UNRECOGNIZED : strategyTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public int getDiscoveryStrategyValue() {
        return this.discoveryStrategy_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public long getDurationMillis() {
        return this.durationMillis_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public int getInterval() {
        return this.interval_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public int getMinRssi() {
        return this.minRssi_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<FusionDiscoveryParams> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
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
        if (this.discoveryStrategy_ != StrategyType.BLE.getNumber()) {
            iComputeMessageSize += CodedOutputStream.computeEnumSize(2, this.discoveryStrategy_);
        }
        long j = this.durationMillis_;
        if (j != 0) {
            iComputeMessageSize += CodedOutputStream.computeInt64Size(4, j);
        }
        int i2 = this.interval_;
        if (i2 != 0) {
            iComputeMessageSize += CodedOutputStream.computeInt32Size(5, i2);
        }
        boolean z = this.acceptStickyResult_;
        if (z) {
            iComputeMessageSize += CodedOutputStream.computeBoolSize(6, z);
        }
        long j2 = this.stickyTTL_;
        if (j2 != 0) {
            iComputeMessageSize += CodedOutputStream.computeInt64Size(7, j2);
        }
        if ((1 & this.bitField0_) != 0) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(8, getWakeup());
        }
        boolean z2 = this.screenOffDiscoverable_;
        if (z2) {
            iComputeMessageSize += CodedOutputStream.computeBoolSize(9, z2);
        }
        if ((this.bitField0_ & 2) != 0) {
            iComputeMessageSize += CodedOutputStream.computeEnumSize(10, this.callbackType_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(11, getDiscoveryFilter());
        }
        if ((this.bitField0_ & 8) != 0) {
            iComputeMessageSize += CodedOutputStream.computeInt32Size(12, this.minRssi_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeMessageSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public long getStickyTTL() {
        return this.stickyTTL_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public FusionWakeupParams getWakeup() {
        FusionWakeupParams fusionWakeupParams = this.wakeup_;
        return fusionWakeupParams == null ? FusionWakeupParams.getDefaultInstance() : fusionWakeupParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public FusionWakeupParamsOrBuilder getWakeupOrBuilder() {
        FusionWakeupParams fusionWakeupParams = this.wakeup_;
        return fusionWakeupParams == null ? FusionWakeupParams.getDefaultInstance() : fusionWakeupParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public boolean hasCallbackType() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public boolean hasClient() {
        return this.client_ != null;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public boolean hasDiscoveryFilter() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
    public boolean hasMinRssi() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.oplus.pantaconnect.fusionservice.FusionDiscoveryParamsOrBuilder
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
        int iHashLong = Internal.hashLong(getStickyTTL()) + ((((Internal.hashBoolean(getAcceptStickyResult()) + ((((getInterval() + ((((Internal.hashLong(getDurationMillis()) + cherry.carambola(carambola.carambola(iHashCode, 37, 2, 53), this.discoveryStrategy_, 37, 4, 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53);
        if (hasWakeup()) {
            iHashLong = carambola.carambola(iHashLong, 37, 8, 53) + getWakeup().hashCode();
        }
        int iHashBoolean = Internal.hashBoolean(getScreenOffDiscoverable()) + carambola.carambola(iHashLong, 37, 9, 53);
        if (hasCallbackType()) {
            iHashBoolean = this.callbackType_ + carambola.carambola(iHashBoolean, 37, 10, 53);
        }
        if (hasDiscoveryFilter()) {
            iHashBoolean = getDiscoveryFilter().hashCode() + carambola.carambola(iHashBoolean, 37, 11, 53);
        }
        if (hasMinRssi()) {
            iHashBoolean = getMinRssi() + carambola.carambola(iHashBoolean, 37, 12, 53);
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashBoolean * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.f.ensureFieldAccessorsInitialized(FusionDiscoveryParams.class, Builder.class);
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
        return new FusionDiscoveryParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.client_ != null) {
            codedOutputStream.writeMessage(1, getClient());
        }
        if (this.discoveryStrategy_ != StrategyType.BLE.getNumber()) {
            codedOutputStream.writeEnum(2, this.discoveryStrategy_);
        }
        long j = this.durationMillis_;
        if (j != 0) {
            codedOutputStream.writeInt64(4, j);
        }
        int i = this.interval_;
        if (i != 0) {
            codedOutputStream.writeInt32(5, i);
        }
        boolean z = this.acceptStickyResult_;
        if (z) {
            codedOutputStream.writeBool(6, z);
        }
        long j2 = this.stickyTTL_;
        if (j2 != 0) {
            codedOutputStream.writeInt64(7, j2);
        }
        if ((this.bitField0_ & 1) != 0) {
            codedOutputStream.writeMessage(8, getWakeup());
        }
        boolean z2 = this.screenOffDiscoverable_;
        if (z2) {
            codedOutputStream.writeBool(9, z2);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeEnum(10, this.callbackType_);
        }
        if ((this.bitField0_ & 4) != 0) {
            codedOutputStream.writeMessage(11, getDiscoveryFilter());
        }
        if ((this.bitField0_ & 8) != 0) {
            codedOutputStream.writeInt32(12, this.minRssi_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private FusionDiscoveryParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.discoveryStrategy_ = 0;
        this.durationMillis_ = 0L;
        this.interval_ = 0;
        this.acceptStickyResult_ = false;
        this.stickyTTL_ = 0L;
        this.screenOffDiscoverable_ = false;
        this.callbackType_ = 0;
        this.minRssi_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(FusionDiscoveryParams fusionDiscoveryParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(fusionDiscoveryParams);
    }

    public static FusionDiscoveryParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static FusionDiscoveryParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FusionDiscoveryParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static FusionDiscoveryParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public FusionDiscoveryParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static FusionDiscoveryParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static FusionDiscoveryParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static FusionDiscoveryParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static FusionDiscoveryParams parseFrom(InputStream inputStream) throws IOException {
        return (FusionDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static FusionDiscoveryParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FusionDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static FusionDiscoveryParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FusionDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    private FusionDiscoveryParams() {
        this.durationMillis_ = 0L;
        this.interval_ = 0;
        this.acceptStickyResult_ = false;
        this.stickyTTL_ = 0L;
        this.screenOffDiscoverable_ = false;
        this.minRssi_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.discoveryStrategy_ = 0;
        this.callbackType_ = 0;
    }

    public static FusionDiscoveryParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FusionDiscoveryParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
