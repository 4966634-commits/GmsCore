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
public final class ConnectParams extends GeneratedMessageV3 implements ConnectParamsOrBuilder {
    public static final int CLIENT_FIELD_NUMBER = 3;
    public static final int CONNECTTYPE_FIELD_NUMBER = 4;
    public static final int EXTENSION_FIELD_NUMBER = 8;
    public static final int EXTRAS_FIELD_NUMBER = 7;
    public static final int OPENCONNECTIONMODE_FIELD_NUMBER = 1;
    public static final int PAIRACTION_FIELD_NUMBER = 2;
    public static final int SCHEDULETYPE_FIELD_NUMBER = 5;
    public static final int WAKEUP_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private InternalAgentClient client_;
    private int connectType_;
    private ExtensionArgs extension_;
    private ByteString extras_;
    private byte memoizedIsInitialized;
    private int openConnectionMode_;
    private int pairAction_;
    private int scheduleType_;
    private WakeupParams wakeup_;
    private static final ConnectParams DEFAULT_INSTANCE = new ConnectParams();
    private static final Parser<ConnectParams> PARSER = new AbstractParser<ConnectParams>() { // from class: com.oplus.pantaconnect.agents.ConnectParams.1
        @Override // com.google.protobuf.Parser
        public ConnectParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = ConnectParams.newBuilder();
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

    public static ConnectParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return Agents.internal_static_com_oplus_pantaconnect_agents_ConnectParams_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ConnectParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ConnectParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ConnectParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<ConnectParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectParams)) {
            return super.equals(obj);
        }
        ConnectParams connectParams = (ConnectParams) obj;
        if (this.openConnectionMode_ != connectParams.openConnectionMode_ || this.pairAction_ != connectParams.pairAction_ || hasClient() != connectParams.hasClient()) {
            return false;
        }
        if ((hasClient() && !getClient().equals(connectParams.getClient())) || this.connectType_ != connectParams.connectType_ || this.scheduleType_ != connectParams.scheduleType_ || hasWakeup() != connectParams.hasWakeup()) {
            return false;
        }
        if ((!hasWakeup() || getWakeup().equals(connectParams.getWakeup())) && getExtras().equals(connectParams.getExtras()) && hasExtension() == connectParams.hasExtension()) {
            return (!hasExtension() || getExtension().equals(connectParams.getExtension())) && getUnknownFields().equals(connectParams.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public InternalAgentClient getClient() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public InternalAgentClientOrBuilder getClientOrBuilder() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public ConnectType getConnectType() {
        ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectType_);
        return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public int getConnectTypeValue() {
        return this.connectType_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public ExtensionArgs getExtension() {
        ExtensionArgs extensionArgs = this.extension_;
        return extensionArgs == null ? ExtensionArgs.getDefaultInstance() : extensionArgs;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public ExtensionArgsOrBuilder getExtensionOrBuilder() {
        ExtensionArgs extensionArgs = this.extension_;
        return extensionArgs == null ? ExtensionArgs.getDefaultInstance() : extensionArgs;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public ByteString getExtras() {
        return this.extras_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public OpenConnectionMode getOpenConnectionMode() {
        OpenConnectionMode openConnectionModeForNumber = OpenConnectionMode.forNumber(this.openConnectionMode_);
        return openConnectionModeForNumber == null ? OpenConnectionMode.UNRECOGNIZED : openConnectionModeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public int getOpenConnectionModeValue() {
        return this.openConnectionMode_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public InternalPairAction getPairAction() {
        InternalPairAction internalPairActionForNumber = InternalPairAction.forNumber(this.pairAction_);
        return internalPairActionForNumber == null ? InternalPairAction.UNRECOGNIZED : internalPairActionForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public int getPairActionValue() {
        return this.pairAction_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<ConnectParams> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public ConnectScheduleStrategyType getScheduleType() {
        ConnectScheduleStrategyType connectScheduleStrategyTypeForNumber = ConnectScheduleStrategyType.forNumber(this.scheduleType_);
        return connectScheduleStrategyTypeForNumber == null ? ConnectScheduleStrategyType.UNRECOGNIZED : connectScheduleStrategyTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public int getScheduleTypeValue() {
        return this.scheduleType_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeEnumSize = this.openConnectionMode_ != OpenConnectionMode.CONNECT_AGENT.getNumber() ? CodedOutputStream.computeEnumSize(1, this.openConnectionMode_) : 0;
        if (this.pairAction_ != InternalPairAction.ACCEPT.getNumber()) {
            iComputeEnumSize += CodedOutputStream.computeEnumSize(2, this.pairAction_);
        }
        if (this.client_ != null) {
            iComputeEnumSize += CodedOutputStream.computeMessageSize(3, getClient());
        }
        if (this.connectType_ != ConnectType.GATT.getNumber()) {
            iComputeEnumSize += CodedOutputStream.computeEnumSize(4, this.connectType_);
        }
        if (this.scheduleType_ != ConnectScheduleStrategyType.PREEMPT.getNumber()) {
            iComputeEnumSize += CodedOutputStream.computeEnumSize(5, this.scheduleType_);
        }
        if (this.wakeup_ != null) {
            iComputeEnumSize += CodedOutputStream.computeMessageSize(6, getWakeup());
        }
        if (!this.extras_.isEmpty()) {
            iComputeEnumSize += CodedOutputStream.computeBytesSize(7, this.extras_);
        }
        if (this.extension_ != null) {
            iComputeEnumSize += CodedOutputStream.computeMessageSize(8, getExtension());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeEnumSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public WakeupParams getWakeup() {
        WakeupParams wakeupParams = this.wakeup_;
        return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public WakeupParamsOrBuilder getWakeupOrBuilder() {
        WakeupParams wakeupParams = this.wakeup_;
        return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public boolean hasClient() {
        return this.client_ != null;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public boolean hasExtension() {
        return this.extension_ != null;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
    public boolean hasWakeup() {
        return this.wakeup_ != null;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iCarambola = cherry.carambola((((getDescriptor().hashCode() + 779) * 37) + 1) * 53, this.openConnectionMode_, 37, 2, 53) + this.pairAction_;
        if (hasClient()) {
            iCarambola = carambola.carambola(iCarambola, 37, 3, 53) + getClient().hashCode();
        }
        int iCarambola2 = cherry.carambola(carambola.carambola(iCarambola, 37, 4, 53), this.connectType_, 37, 5, 53) + this.scheduleType_;
        if (hasWakeup()) {
            iCarambola2 = carambola.carambola(iCarambola2, 37, 6, 53) + getWakeup().hashCode();
        }
        int iHashCode = getExtras().hashCode() + carambola.carambola(iCarambola2, 37, 7, 53);
        if (hasExtension()) {
            iHashCode = getExtension().hashCode() + carambola.carambola(iHashCode, 37, 8, 53);
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return Agents.internal_static_com_oplus_pantaconnect_agents_ConnectParams_fieldAccessorTable.ensureFieldAccessorsInitialized(ConnectParams.class, Builder.class);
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
        return new ConnectParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.openConnectionMode_ != OpenConnectionMode.CONNECT_AGENT.getNumber()) {
            codedOutputStream.writeEnum(1, this.openConnectionMode_);
        }
        if (this.pairAction_ != InternalPairAction.ACCEPT.getNumber()) {
            codedOutputStream.writeEnum(2, this.pairAction_);
        }
        if (this.client_ != null) {
            codedOutputStream.writeMessage(3, getClient());
        }
        if (this.connectType_ != ConnectType.GATT.getNumber()) {
            codedOutputStream.writeEnum(4, this.connectType_);
        }
        if (this.scheduleType_ != ConnectScheduleStrategyType.PREEMPT.getNumber()) {
            codedOutputStream.writeEnum(5, this.scheduleType_);
        }
        if (this.wakeup_ != null) {
            codedOutputStream.writeMessage(6, getWakeup());
        }
        if (!this.extras_.isEmpty()) {
            codedOutputStream.writeBytes(7, this.extras_);
        }
        if (this.extension_ != null) {
            codedOutputStream.writeMessage(8, getExtension());
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ConnectParamsOrBuilder {
        private int bitField0_;
        private SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> clientBuilder_;
        private InternalAgentClient client_;
        private int connectType_;
        private SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> extensionBuilder_;
        private ExtensionArgs extension_;
        private ByteString extras_;
        private int openConnectionMode_;
        private int pairAction_;
        private int scheduleType_;
        private SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> wakeupBuilder_;
        private WakeupParams wakeup_;

        private void buildPartial0(ConnectParams connectParams) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                connectParams.openConnectionMode_ = this.openConnectionMode_;
            }
            if ((i & 2) != 0) {
                connectParams.pairAction_ = this.pairAction_;
            }
            if ((i & 4) != 0) {
                SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
                connectParams.client_ = singleFieldBuilderV3 == null ? this.client_ : (InternalAgentClient) singleFieldBuilderV3.build();
            }
            if ((i & 8) != 0) {
                connectParams.connectType_ = this.connectType_;
            }
            if ((i & 16) != 0) {
                connectParams.scheduleType_ = this.scheduleType_;
            }
            if ((i & 32) != 0) {
                SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV32 = this.wakeupBuilder_;
                connectParams.wakeup_ = singleFieldBuilderV32 == null ? this.wakeup_ : (WakeupParams) singleFieldBuilderV32.build();
            }
            if ((i & 64) != 0) {
                connectParams.extras_ = this.extras_;
            }
            if ((i & 128) != 0) {
                SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV33 = this.extensionBuilder_;
                connectParams.extension_ = singleFieldBuilderV33 == null ? this.extension_ : (ExtensionArgs) singleFieldBuilderV33.build();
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
            return Agents.internal_static_com_oplus_pantaconnect_agents_ConnectParams_descriptor;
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
            this.bitField0_ &= -5;
            this.client_ = null;
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.clientBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearConnectType() {
            this.bitField0_ &= -9;
            this.connectType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearExtension() {
            this.bitField0_ &= -129;
            this.extension_ = null;
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV3 = this.extensionBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.extensionBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearExtras() {
            this.bitField0_ &= -65;
            this.extras_ = ConnectParams.getDefaultInstance().getExtras();
            onChanged();
            return this;
        }

        public Builder clearOpenConnectionMode() {
            this.bitField0_ &= -2;
            this.openConnectionMode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearPairAction() {
            this.bitField0_ &= -3;
            this.pairAction_ = 0;
            onChanged();
            return this;
        }

        public Builder clearScheduleType() {
            this.bitField0_ &= -17;
            this.scheduleType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearWakeup() {
            this.bitField0_ &= -33;
            this.wakeup_ = null;
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.wakeupBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public InternalAgentClient getClient() {
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (InternalAgentClient) singleFieldBuilderV3.getMessage();
            }
            InternalAgentClient internalAgentClient = this.client_;
            return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
        }

        public InternalAgentClient.Builder getClientBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (InternalAgentClient.Builder) getClientFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public InternalAgentClientOrBuilder getClientOrBuilder() {
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (InternalAgentClientOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            InternalAgentClient internalAgentClient = this.client_;
            return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public ConnectType getConnectType() {
            ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectType_);
            return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public int getConnectTypeValue() {
            return this.connectType_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return Agents.internal_static_com_oplus_pantaconnect_agents_ConnectParams_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public ExtensionArgs getExtension() {
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV3 = this.extensionBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (ExtensionArgs) singleFieldBuilderV3.getMessage();
            }
            ExtensionArgs extensionArgs = this.extension_;
            return extensionArgs == null ? ExtensionArgs.getDefaultInstance() : extensionArgs;
        }

        public ExtensionArgs.Builder getExtensionBuilder() {
            this.bitField0_ |= 128;
            onChanged();
            return (ExtensionArgs.Builder) getExtensionFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public ExtensionArgsOrBuilder getExtensionOrBuilder() {
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV3 = this.extensionBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (ExtensionArgsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            ExtensionArgs extensionArgs = this.extension_;
            return extensionArgs == null ? ExtensionArgs.getDefaultInstance() : extensionArgs;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public ByteString getExtras() {
            return this.extras_;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public OpenConnectionMode getOpenConnectionMode() {
            OpenConnectionMode openConnectionModeForNumber = OpenConnectionMode.forNumber(this.openConnectionMode_);
            return openConnectionModeForNumber == null ? OpenConnectionMode.UNRECOGNIZED : openConnectionModeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public int getOpenConnectionModeValue() {
            return this.openConnectionMode_;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public InternalPairAction getPairAction() {
            InternalPairAction internalPairActionForNumber = InternalPairAction.forNumber(this.pairAction_);
            return internalPairActionForNumber == null ? InternalPairAction.UNRECOGNIZED : internalPairActionForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public int getPairActionValue() {
            return this.pairAction_;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public ConnectScheduleStrategyType getScheduleType() {
            ConnectScheduleStrategyType connectScheduleStrategyTypeForNumber = ConnectScheduleStrategyType.forNumber(this.scheduleType_);
            return connectScheduleStrategyTypeForNumber == null ? ConnectScheduleStrategyType.UNRECOGNIZED : connectScheduleStrategyTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public int getScheduleTypeValue() {
            return this.scheduleType_;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public WakeupParams getWakeup() {
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (WakeupParams) singleFieldBuilderV3.getMessage();
            }
            WakeupParams wakeupParams = this.wakeup_;
            return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
        }

        public WakeupParams.Builder getWakeupBuilder() {
            this.bitField0_ |= 32;
            onChanged();
            return (WakeupParams.Builder) getWakeupFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public WakeupParamsOrBuilder getWakeupOrBuilder() {
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (WakeupParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            WakeupParams wakeupParams = this.wakeup_;
            return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public boolean hasClient() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public boolean hasExtension() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectParamsOrBuilder
        public boolean hasWakeup() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Agents.internal_static_com_oplus_pantaconnect_agents_ConnectParams_fieldAccessorTable.ensureFieldAccessorsInitialized(ConnectParams.class, Builder.class);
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
            } else if ((this.bitField0_ & 4) == 0 || (internalAgentClient2 = this.client_) == null || internalAgentClient2 == InternalAgentClient.getDefaultInstance()) {
                this.client_ = internalAgentClient;
            } else {
                getClientBuilder().mergeFrom(internalAgentClient);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeExtension(ExtensionArgs extensionArgs) {
            ExtensionArgs extensionArgs2;
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV3 = this.extensionBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(extensionArgs);
            } else if ((this.bitField0_ & 128) == 0 || (extensionArgs2 = this.extension_) == null || extensionArgs2 == ExtensionArgs.getDefaultInstance()) {
                this.extension_ = extensionArgs;
            } else {
                getExtensionBuilder().mergeFrom(extensionArgs);
            }
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder mergeWakeup(WakeupParams wakeupParams) {
            WakeupParams wakeupParams2;
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeupBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(wakeupParams);
            } else if ((this.bitField0_ & 32) == 0 || (wakeupParams2 = this.wakeup_) == null || wakeupParams2 == WakeupParams.getDefaultInstance()) {
                this.wakeup_ = wakeupParams;
            } else {
                getWakeupBuilder().mergeFrom(wakeupParams);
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
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setConnectType(ConnectType connectType) {
            connectType.getClass();
            this.bitField0_ |= 8;
            this.connectType_ = connectType.getNumber();
            onChanged();
            return this;
        }

        public Builder setConnectTypeValue(int i) {
            this.connectType_ = i;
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
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setExtras(ByteString byteString) {
            byteString.getClass();
            this.extras_ = byteString;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setOpenConnectionMode(OpenConnectionMode openConnectionMode) {
            openConnectionMode.getClass();
            this.bitField0_ |= 1;
            this.openConnectionMode_ = openConnectionMode.getNumber();
            onChanged();
            return this;
        }

        public Builder setOpenConnectionModeValue(int i) {
            this.openConnectionMode_ = i;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPairAction(InternalPairAction internalPairAction) {
            internalPairAction.getClass();
            this.bitField0_ |= 2;
            this.pairAction_ = internalPairAction.getNumber();
            onChanged();
            return this;
        }

        public Builder setPairActionValue(int i) {
            this.pairAction_ = i;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setScheduleType(ConnectScheduleStrategyType connectScheduleStrategyType) {
            connectScheduleStrategyType.getClass();
            this.bitField0_ |= 16;
            this.scheduleType_ = connectScheduleStrategyType.getNumber();
            onChanged();
            return this;
        }

        public Builder setScheduleTypeValue(int i) {
            this.scheduleType_ = i;
            this.bitField0_ |= 16;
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
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        private Builder() {
            this.openConnectionMode_ = 0;
            this.pairAction_ = 0;
            this.connectType_ = 0;
            this.scheduleType_ = 0;
            this.extras_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ConnectParams build() {
            ConnectParams connectParamsBuildPartial = buildPartial();
            if (connectParamsBuildPartial.isInitialized()) {
                return connectParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) connectParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ConnectParams buildPartial() {
            ConnectParams connectParams = new ConnectParams(this);
            if (this.bitField0_ != 0) {
                buildPartial0(connectParams);
            }
            onBuilt();
            return connectParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public ConnectParams getDefaultInstanceForType() {
            return ConnectParams.getDefaultInstance();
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
            this.openConnectionMode_ = 0;
            this.pairAction_ = 0;
            this.client_ = null;
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.clientBuilder_ = null;
            }
            this.connectType_ = 0;
            this.scheduleType_ = 0;
            this.wakeup_ = null;
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV32 = this.wakeupBuilder_;
            if (singleFieldBuilderV32 != null) {
                singleFieldBuilderV32.dispose();
                this.wakeupBuilder_ = null;
            }
            this.extras_ = ByteString.EMPTY;
            this.extension_ = null;
            SingleFieldBuilderV3<ExtensionArgs, ExtensionArgs.Builder, ExtensionArgsOrBuilder> singleFieldBuilderV33 = this.extensionBuilder_;
            if (singleFieldBuilderV33 != null) {
                singleFieldBuilderV33.dispose();
                this.extensionBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof ConnectParams) {
                return mergeFrom((ConnectParams) message);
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
            this.bitField0_ |= 4;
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
            this.bitField0_ |= 128;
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
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.openConnectionMode_ = 0;
            this.pairAction_ = 0;
            this.connectType_ = 0;
            this.scheduleType_ = 0;
            this.extras_ = ByteString.EMPTY;
        }

        public Builder mergeFrom(ConnectParams connectParams) {
            if (connectParams == ConnectParams.getDefaultInstance()) {
                return this;
            }
            if (connectParams.openConnectionMode_ != 0) {
                setOpenConnectionModeValue(connectParams.getOpenConnectionModeValue());
            }
            if (connectParams.pairAction_ != 0) {
                setPairActionValue(connectParams.getPairActionValue());
            }
            if (connectParams.hasClient()) {
                mergeClient(connectParams.getClient());
            }
            if (connectParams.connectType_ != 0) {
                setConnectTypeValue(connectParams.getConnectTypeValue());
            }
            if (connectParams.scheduleType_ != 0) {
                setScheduleTypeValue(connectParams.getScheduleTypeValue());
            }
            if (connectParams.hasWakeup()) {
                mergeWakeup(connectParams.getWakeup());
            }
            if (connectParams.getExtras() != ByteString.EMPTY) {
                setExtras(connectParams.getExtras());
            }
            if (connectParams.hasExtension()) {
                mergeExtension(connectParams.getExtension());
            }
            mergeUnknownFields(connectParams.getUnknownFields());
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
                            if (tag == 8) {
                                this.openConnectionMode_ = codedInputStream.readEnum();
                                this.bitField0_ |= 1;
                            } else if (tag == 16) {
                                this.pairAction_ = codedInputStream.readEnum();
                                this.bitField0_ |= 2;
                            } else if (tag == 26) {
                                codedInputStream.readMessage(getClientFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 4;
                            } else if (tag == 32) {
                                this.connectType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 8;
                            } else if (tag == 40) {
                                this.scheduleType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 16;
                            } else if (tag == 50) {
                                codedInputStream.readMessage(getWakeupFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 32;
                            } else if (tag == 58) {
                                this.extras_ = codedInputStream.readBytes();
                                this.bitField0_ |= 64;
                            } else if (tag != 66) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                codedInputStream.readMessage(getExtensionFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 128;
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

    private ConnectParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.openConnectionMode_ = 0;
        this.pairAction_ = 0;
        this.connectType_ = 0;
        this.scheduleType_ = 0;
        this.extras_ = ByteString.EMPTY;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ConnectParams connectParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(connectParams);
    }

    public static ConnectParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ConnectParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ConnectParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ConnectParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public ConnectParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static ConnectParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ConnectParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static ConnectParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static ConnectParams parseFrom(InputStream inputStream) throws IOException {
        return (ConnectParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private ConnectParams() {
        this.openConnectionMode_ = 0;
        this.pairAction_ = 0;
        this.connectType_ = 0;
        this.scheduleType_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.memoizedIsInitialized = (byte) -1;
        this.openConnectionMode_ = 0;
        this.pairAction_ = 0;
        this.connectType_ = 0;
        this.scheduleType_ = 0;
        this.extras_ = byteString;
    }

    public static ConnectParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ConnectParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ConnectParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ConnectParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ConnectParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ConnectParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
