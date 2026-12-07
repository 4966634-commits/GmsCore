package com.oplus.pantaconnect.agents;

import com.google.protobuf.AbstractMessage;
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
import com.oplus.pantaconnect.agents.ExtensionArgs;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import com.oplus.pantaconnect.agents.WakeupParams;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class AdvertisingParams extends GeneratedMessageV3 implements AdvertisingParamsOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 1;
    public static final int DISCOVERABLEDEVICELEVEL_FIELD_NUMBER = 4;
    public static final int EXTENSION_FIELD_NUMBER = 3;
    public static final int STRATEGY_FIELD_NUMBER = 2;
    public static final int WAKEUP_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private InternalAgentClient client_;
    private int discoverableDeviceLevel_;
    private ExtensionArgs extension_;
    private byte memoizedIsInitialized;
    private int strategy_;
    private WakeupParams wakeup_;
    private static final AdvertisingParams DEFAULT_INSTANCE = new AdvertisingParams();
    private static final Parser<AdvertisingParams> PARSER = new AbstractParser<AdvertisingParams>() { // from class: com.oplus.pantaconnect.agents.AdvertisingParams.1
        @Override // com.google.protobuf.Parser
        public AdvertisingParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = AdvertisingParams.newBuilder();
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
    };

    public static AdvertisingParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return Agents.internal_static_com_oplus_pantaconnect_agents_AdvertisingParams_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static AdvertisingParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (AdvertisingParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static AdvertisingParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<AdvertisingParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdvertisingParams)) {
            return super.equals(obj);
        }
        AdvertisingParams advertisingParams = (AdvertisingParams) obj;
        if (hasClient() != advertisingParams.hasClient()) {
            return false;
        }
        if ((hasClient() && !getClient().equals(advertisingParams.getClient())) || this.strategy_ != advertisingParams.strategy_ || hasExtension() != advertisingParams.hasExtension()) {
            return false;
        }
        if ((!hasExtension() || getExtension().equals(advertisingParams.getExtension())) && this.discoverableDeviceLevel_ == advertisingParams.discoverableDeviceLevel_ && hasWakeup() == advertisingParams.hasWakeup()) {
            return (!hasWakeup() || getWakeup().equals(advertisingParams.getWakeup())) && getUnknownFields().equals(advertisingParams.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public InternalAgentClient getClient() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public InternalAgentClientOrBuilder getClientOrBuilder() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public InternalDiscoverableDeviceLevel getDiscoverableDeviceLevel() {
        InternalDiscoverableDeviceLevel internalDiscoverableDeviceLevelForNumber = InternalDiscoverableDeviceLevel.forNumber(this.discoverableDeviceLevel_);
        return internalDiscoverableDeviceLevelForNumber == null ? InternalDiscoverableDeviceLevel.UNRECOGNIZED : internalDiscoverableDeviceLevelForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public int getDiscoverableDeviceLevelValue() {
        return this.discoverableDeviceLevel_;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public ExtensionArgs getExtension() {
        ExtensionArgs extensionArgs = this.extension_;
        return extensionArgs == null ? ExtensionArgs.getDefaultInstance() : extensionArgs;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public ExtensionArgsOrBuilder getExtensionOrBuilder() {
        ExtensionArgs extensionArgs = this.extension_;
        return extensionArgs == null ? ExtensionArgs.getDefaultInstance() : extensionArgs;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<AdvertisingParams> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeMessageSize = this.client_ != null ? CodedOutputStream.computeMessageSize(1, getClient()) : 0;
        if (this.strategy_ != StrategyType.BLE.getNumber()) {
            iComputeMessageSize += CodedOutputStream.computeEnumSize(2, this.strategy_);
        }
        if (this.extension_ != null) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(3, getExtension());
        }
        if (this.discoverableDeviceLevel_ != InternalDiscoverableDeviceLevel.SAME_ACCOUNT_DEVICE.getNumber()) {
            iComputeMessageSize += CodedOutputStream.computeEnumSize(4, this.discoverableDeviceLevel_);
        }
        if (this.wakeup_ != null) {
            iComputeMessageSize += CodedOutputStream.computeMessageSize(5, getWakeup());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeMessageSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public StrategyType getStrategy() {
        StrategyType strategyTypeForNumber = StrategyType.forNumber(this.strategy_);
        return strategyTypeForNumber == null ? StrategyType.UNRECOGNIZED : strategyTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public int getStrategyValue() {
        return this.strategy_;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public WakeupParams getWakeup() {
        WakeupParams wakeupParams = this.wakeup_;
        return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public WakeupParamsOrBuilder getWakeupOrBuilder() {
        WakeupParams wakeupParams = this.wakeup_;
        return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public boolean hasClient() {
        return this.client_ != null;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public boolean hasExtension() {
        return this.extension_ != null;
    }

    @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
    public boolean hasWakeup() {
        return this.wakeup_ != null;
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
        int iCarambola = carambola.carambola(iHashCode, 37, 2, 53) + this.strategy_;
        if (hasExtension()) {
            iCarambola = carambola.carambola(iCarambola, 37, 3, 53) + getExtension().hashCode();
        }
        int iCarambola2 = carambola.carambola(iCarambola, 37, 4, 53) + this.discoverableDeviceLevel_;
        if (hasWakeup()) {
            iCarambola2 = carambola.carambola(iCarambola2, 37, 5, 53) + getWakeup().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iCarambola2 * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return Agents.internal_static_com_oplus_pantaconnect_agents_AdvertisingParams_fieldAccessorTable.ensureFieldAccessorsInitialized(AdvertisingParams.class, Builder.class);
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
        return new AdvertisingParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.client_ != null) {
            codedOutputStream.writeMessage(1, getClient());
        }
        if (this.strategy_ != StrategyType.BLE.getNumber()) {
            codedOutputStream.writeEnum(2, this.strategy_);
        }
        if (this.extension_ != null) {
            codedOutputStream.writeMessage(3, getExtension());
        }
        if (this.discoverableDeviceLevel_ != InternalDiscoverableDeviceLevel.SAME_ACCOUNT_DEVICE.getNumber()) {
            codedOutputStream.writeEnum(4, this.discoverableDeviceLevel_);
        }
        if (this.wakeup_ != null) {
            codedOutputStream.writeMessage(5, getWakeup());
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AdvertisingParamsOrBuilder {
        private int bitField0_;
        private SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> clientBuilder_;
        private InternalAgentClient client_;
        private int discoverableDeviceLevel_;
        private SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> extensionBuilder_;
        private ExtensionArgs extension_;
        private int strategy_;
        private SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> wakeupBuilder_;
        private WakeupParams wakeup_;

        private void buildPartial0(AdvertisingParams advertisingParams) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
                advertisingParams.client_ = singleFieldBuilderV3 == null ? this.client_ : (InternalAgentClient) singleFieldBuilderV3.build();
            }
            if ((i & 2) != 0) {
                advertisingParams.strategy_ = this.strategy_;
            }
            if ((i & 4) != 0) {
                SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV32 = this.extensionBuilder_;
                advertisingParams.extension_ = singleFieldBuilderV32 == null ? this.extension_ : (ExtensionArgs) singleFieldBuilderV32.build();
            }
            if ((i & 8) != 0) {
                advertisingParams.discoverableDeviceLevel_ = this.discoverableDeviceLevel_;
            }
            if ((i & 16) != 0) {
                SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV33 = this.wakeupBuilder_;
                advertisingParams.wakeup_ = singleFieldBuilderV33 == null ? this.wakeup_ : (WakeupParams) singleFieldBuilderV33.build();
            }
        }

        private SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> getClientFieldBuilder() {
            if (this.clientBuilder_ == null) {
                this.clientBuilder_ = new SingleFieldBuilderV3<>(getClient(), getParentForChildren(), isClean());
                this.client_ = null;
            }
            return this.clientBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Agents.internal_static_com_oplus_pantaconnect_agents_AdvertisingParams_descriptor;
        }

        private SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> getExtensionFieldBuilder() {
            if (this.extensionBuilder_ == null) {
                this.extensionBuilder_ = new SingleFieldBuilderV3<>(getExtension(), getParentForChildren(), isClean());
                this.extension_ = null;
            }
            return this.extensionBuilder_;
        }

        private SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> getWakeupFieldBuilder() {
            if (this.wakeupBuilder_ == null) {
                this.wakeupBuilder_ = new SingleFieldBuilderV3<>(getWakeup(), getParentForChildren(), isClean());
                this.wakeup_ = null;
            }
            return this.wakeupBuilder_;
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

        public Builder clearDiscoverableDeviceLevel() {
            this.bitField0_ &= -9;
            this.discoverableDeviceLevel_ = 0;
            onChanged();
            return this;
        }

        public Builder clearExtension() {
            this.bitField0_ &= -5;
            this.extension_ = null;
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV3 = this.extensionBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.extensionBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearStrategy() {
            this.bitField0_ &= -3;
            this.strategy_ = 0;
            onChanged();
            return this;
        }

        public Builder clearWakeup() {
            this.bitField0_ &= -17;
            this.wakeup_ = null;
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.wakeupBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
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

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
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
            return Agents.internal_static_com_oplus_pantaconnect_agents_AdvertisingParams_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
        public InternalDiscoverableDeviceLevel getDiscoverableDeviceLevel() {
            InternalDiscoverableDeviceLevel internalDiscoverableDeviceLevelForNumber = InternalDiscoverableDeviceLevel.forNumber(this.discoverableDeviceLevel_);
            return internalDiscoverableDeviceLevelForNumber == null ? InternalDiscoverableDeviceLevel.UNRECOGNIZED : internalDiscoverableDeviceLevelForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
        public int getDiscoverableDeviceLevelValue() {
            return this.discoverableDeviceLevel_;
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
        public ExtensionArgs getExtension() {
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV3 = this.extensionBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (ExtensionArgs) singleFieldBuilderV3.getMessage();
            }
            ExtensionArgs extensionArgs = this.extension_;
            return extensionArgs == null ? ExtensionArgs.getDefaultInstance() : extensionArgs;
        }

        public ExtensionArgs.Builder getExtensionBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (ExtensionArgs.Builder) getExtensionFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
        public ExtensionArgsOrBuilder getExtensionOrBuilder() {
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV3 = this.extensionBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (ExtensionArgsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            ExtensionArgs extensionArgs = this.extension_;
            return extensionArgs == null ? ExtensionArgs.getDefaultInstance() : extensionArgs;
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
        public StrategyType getStrategy() {
            StrategyType strategyTypeForNumber = StrategyType.forNumber(this.strategy_);
            return strategyTypeForNumber == null ? StrategyType.UNRECOGNIZED : strategyTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
        public int getStrategyValue() {
            return this.strategy_;
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
        public WakeupParams getWakeup() {
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (WakeupParams) singleFieldBuilderV3.getMessage();
            }
            WakeupParams wakeupParams = this.wakeup_;
            return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
        }

        public WakeupParams.Builder getWakeupBuilder() {
            this.bitField0_ |= 16;
            onChanged();
            return (WakeupParams.Builder) getWakeupFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
        public WakeupParamsOrBuilder getWakeupOrBuilder() {
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (WakeupParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            WakeupParams wakeupParams = this.wakeup_;
            return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
        public boolean hasClient() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
        public boolean hasExtension() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.oplus.pantaconnect.agents.AdvertisingParamsOrBuilder
        public boolean hasWakeup() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Agents.internal_static_com_oplus_pantaconnect_agents_AdvertisingParams_fieldAccessorTable.ensureFieldAccessorsInitialized(AdvertisingParams.class, Builder.class);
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

        public Builder mergeExtension(ExtensionArgs extensionArgs) {
            ExtensionArgs extensionArgs2;
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV3 = this.extensionBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(extensionArgs);
            } else if ((this.bitField0_ & 4) == 0 || (extensionArgs2 = this.extension_) == null || extensionArgs2 == ExtensionArgs.getDefaultInstance()) {
                this.extension_ = extensionArgs;
            } else {
                getExtensionBuilder().mergeFrom(extensionArgs);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeWakeup(WakeupParams wakeupParams) {
            WakeupParams wakeupParams2;
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(wakeupParams);
            } else if ((this.bitField0_ & 16) == 0 || (wakeupParams2 = this.wakeup_) == null || wakeupParams2 == WakeupParams.getDefaultInstance()) {
                this.wakeup_ = wakeupParams;
            } else {
                getWakeupBuilder().mergeFrom(wakeupParams);
            }
            this.bitField0_ |= 16;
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

        public Builder setDiscoverableDeviceLevel(InternalDiscoverableDeviceLevel internalDiscoverableDeviceLevel) {
            internalDiscoverableDeviceLevel.getClass();
            this.bitField0_ |= 8;
            this.discoverableDeviceLevel_ = internalDiscoverableDeviceLevel.getNumber();
            onChanged();
            return this;
        }

        public Builder setDiscoverableDeviceLevelValue(int i) {
            this.discoverableDeviceLevel_ = i;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setExtension(ExtensionArgs extensionArgs) {
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV3 = this.extensionBuilder_;
            if (singleFieldBuilderV3 == null) {
                extensionArgs.getClass();
                this.extension_ = extensionArgs;
            } else {
                singleFieldBuilderV3.setMessage(extensionArgs);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setStrategy(StrategyType strategyType) {
            strategyType.getClass();
            this.bitField0_ |= 2;
            this.strategy_ = strategyType.getNumber();
            onChanged();
            return this;
        }

        public Builder setStrategyValue(int i) {
            this.strategy_ = i;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setWakeup(WakeupParams wakeupParams) {
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 == null) {
                wakeupParams.getClass();
                this.wakeup_ = wakeupParams;
            } else {
                singleFieldBuilderV3.setMessage(wakeupParams);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        private Builder() {
            this.strategy_ = 0;
            this.discoverableDeviceLevel_ = 0;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public AdvertisingParams build() {
            AdvertisingParams advertisingParamsBuildPartial = buildPartial();
            if (advertisingParamsBuildPartial.isInitialized()) {
                return advertisingParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) advertisingParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public AdvertisingParams buildPartial() {
            AdvertisingParams advertisingParams = new AdvertisingParams(this);
            if (this.bitField0_ != 0) {
                buildPartial0(advertisingParams);
            }
            onBuilt();
            return advertisingParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public AdvertisingParams getDefaultInstanceForType() {
            return AdvertisingParams.getDefaultInstance();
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
            this.strategy_ = 0;
            this.extension_ = null;
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV32 = this.extensionBuilder_;
            if (singleFieldBuilderV32 != null) {
                singleFieldBuilderV32.dispose();
                this.extensionBuilder_ = null;
            }
            this.discoverableDeviceLevel_ = 0;
            this.wakeup_ = null;
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV33 = this.wakeupBuilder_;
            if (singleFieldBuilderV33 != null) {
                singleFieldBuilderV33.dispose();
                this.wakeupBuilder_ = null;
            }
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.strategy_ = 0;
            this.discoverableDeviceLevel_ = 0;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof AdvertisingParams) {
                return mergeFrom((AdvertisingParams) message);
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

        public Builder setExtension(ExtensionArgs.Builder builder) {
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV3 = this.extensionBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.extension_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setWakeup(WakeupParams.Builder builder) {
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.wakeup_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder mergeFrom(AdvertisingParams advertisingParams) {
            if (advertisingParams == AdvertisingParams.getDefaultInstance()) {
                return this;
            }
            if (advertisingParams.hasClient()) {
                mergeClient(advertisingParams.getClient());
            }
            if (advertisingParams.strategy_ != 0) {
                setStrategyValue(advertisingParams.getStrategyValue());
            }
            if (advertisingParams.hasExtension()) {
                mergeExtension(advertisingParams.getExtension());
            }
            if (advertisingParams.discoverableDeviceLevel_ != 0) {
                setDiscoverableDeviceLevelValue(advertisingParams.getDiscoverableDeviceLevelValue());
            }
            if (advertisingParams.hasWakeup()) {
                mergeWakeup(advertisingParams.getWakeup());
            }
            mergeUnknownFields(advertisingParams.getUnknownFields());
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
                            } else if (tag == 16) {
                                this.strategy_ = codedInputStream.readEnum();
                                this.bitField0_ |= 2;
                            } else if (tag == 26) {
                                codedInputStream.readMessage(getExtensionFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 4;
                            } else if (tag == 32) {
                                this.discoverableDeviceLevel_ = codedInputStream.readEnum();
                                this.bitField0_ |= 8;
                            } else if (tag != 42) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                codedInputStream.readMessage(getWakeupFieldBuilder().getBuilder(), extensionRegistryLite);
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

    private AdvertisingParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.strategy_ = 0;
        this.discoverableDeviceLevel_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(AdvertisingParams advertisingParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(advertisingParams);
    }

    public static AdvertisingParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static AdvertisingParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AdvertisingParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AdvertisingParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public AdvertisingParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static AdvertisingParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static AdvertisingParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    private AdvertisingParams() {
        this.memoizedIsInitialized = (byte) -1;
        this.strategy_ = 0;
        this.discoverableDeviceLevel_ = 0;
    }

    public static AdvertisingParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static AdvertisingParams parseFrom(InputStream inputStream) throws IOException {
        return (AdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static AdvertisingParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static AdvertisingParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (AdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static AdvertisingParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (AdvertisingParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
