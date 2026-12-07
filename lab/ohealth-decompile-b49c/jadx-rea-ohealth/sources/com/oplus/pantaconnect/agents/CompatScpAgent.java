package com.oplus.pantaconnect.agents;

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
import com.oplus.pantaconnect.agents.WakeupParams;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class CompatScpAgent extends GeneratedMessageV3 implements CompatScpAgentOrBuilder {
    public static final int AGENTADDRESS_FIELD_NUMBER = 1;
    public static final int CONNECTIONID_FIELD_NUMBER = 2;
    public static final int ISSERVER_FIELD_NUMBER = 3;
    public static final int PID_FIELD_NUMBER = 4;
    public static final int WAKEUPPARAMS_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private ByteString agentAddress_;
    private long connectionId_;
    private boolean isServer_;
    private byte memoizedIsInitialized;
    private int pid_;
    private WakeupParams wakeUpParams_;
    private static final CompatScpAgent DEFAULT_INSTANCE = new CompatScpAgent();
    private static final Parser<CompatScpAgent> PARSER = new AbstractParser<CompatScpAgent>() { // from class: com.oplus.pantaconnect.agents.CompatScpAgent.1
        @Override // com.google.protobuf.Parser
        public CompatScpAgent parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = CompatScpAgent.newBuilder();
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

    public static CompatScpAgent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_CompatScpAgent_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static CompatScpAgent parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CompatScpAgent) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CompatScpAgent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<CompatScpAgent> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CompatScpAgent)) {
            return super.equals(obj);
        }
        CompatScpAgent compatScpAgent = (CompatScpAgent) obj;
        if (getAgentAddress().equals(compatScpAgent.getAgentAddress()) && getConnectionId() == compatScpAgent.getConnectionId() && getIsServer() == compatScpAgent.getIsServer() && getPid() == compatScpAgent.getPid() && hasWakeUpParams() == compatScpAgent.hasWakeUpParams()) {
            return (!hasWakeUpParams() || getWakeUpParams().equals(compatScpAgent.getWakeUpParams())) && getUnknownFields().equals(compatScpAgent.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
    public ByteString getAgentAddress() {
        return this.agentAddress_;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
    public long getConnectionId() {
        return this.connectionId_;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
    public boolean getIsServer() {
        return this.isServer_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<CompatScpAgent> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
    public int getPid() {
        return this.pid_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeBytesSize = !this.agentAddress_.isEmpty() ? CodedOutputStream.computeBytesSize(1, this.agentAddress_) : 0;
        long j = this.connectionId_;
        if (j != 0) {
            iComputeBytesSize += CodedOutputStream.computeInt64Size(2, j);
        }
        boolean z = this.isServer_;
        if (z) {
            iComputeBytesSize += CodedOutputStream.computeBoolSize(3, z);
        }
        int i2 = this.pid_;
        if (i2 != 0) {
            iComputeBytesSize += CodedOutputStream.computeInt32Size(4, i2);
        }
        if (this.wakeUpParams_ != null) {
            iComputeBytesSize += CodedOutputStream.computeMessageSize(5, getWakeUpParams());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeBytesSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
    public WakeupParams getWakeUpParams() {
        WakeupParams wakeupParams = this.wakeUpParams_;
        return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
    public WakeupParamsOrBuilder getWakeUpParamsOrBuilder() {
        WakeupParams wakeupParams = this.wakeUpParams_;
        return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
    public boolean hasWakeUpParams() {
        return this.wakeUpParams_ != null;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int pid = getPid() + ((((Internal.hashBoolean(getIsServer()) + ((((Internal.hashLong(getConnectionId()) + ((((getAgentAddress().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53);
        if (hasWakeUpParams()) {
            pid = carambola.carambola(pid, 37, 5, 53) + getWakeUpParams().hashCode();
        }
        int iHashCode = getUnknownFields().hashCode() + (pid * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_CompatScpAgent_fieldAccessorTable.ensureFieldAccessorsInitialized(CompatScpAgent.class, Builder.class);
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
        return new CompatScpAgent();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.agentAddress_.isEmpty()) {
            codedOutputStream.writeBytes(1, this.agentAddress_);
        }
        long j = this.connectionId_;
        if (j != 0) {
            codedOutputStream.writeInt64(2, j);
        }
        boolean z = this.isServer_;
        if (z) {
            codedOutputStream.writeBool(3, z);
        }
        int i = this.pid_;
        if (i != 0) {
            codedOutputStream.writeInt32(4, i);
        }
        if (this.wakeUpParams_ != null) {
            codedOutputStream.writeMessage(5, getWakeUpParams());
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CompatScpAgentOrBuilder {
        private ByteString agentAddress_;
        private int bitField0_;
        private long connectionId_;
        private boolean isServer_;
        private int pid_;
        private SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> wakeUpParamsBuilder_;
        private WakeupParams wakeUpParams_;

        private void buildPartial0(CompatScpAgent compatScpAgent) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                compatScpAgent.agentAddress_ = this.agentAddress_;
            }
            if ((i & 2) != 0) {
                compatScpAgent.connectionId_ = this.connectionId_;
            }
            if ((i & 4) != 0) {
                compatScpAgent.isServer_ = this.isServer_;
            }
            if ((i & 8) != 0) {
                compatScpAgent.pid_ = this.pid_;
            }
            if ((i & 16) != 0) {
                SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeUpParamsBuilder_;
                compatScpAgent.wakeUpParams_ = singleFieldBuilderV3 == null ? this.wakeUpParams_ : (WakeupParams) singleFieldBuilderV3.build();
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_CompatScpAgent_descriptor;
        }

        private SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> getWakeUpParamsFieldBuilder() {
            if (this.wakeUpParamsBuilder_ == null) {
                this.wakeUpParamsBuilder_ = new SingleFieldBuilderV3<>(getWakeUpParams(), getParentForChildren(), isClean());
                this.wakeUpParams_ = null;
            }
            return this.wakeUpParamsBuilder_;
        }

        public Builder clearAgentAddress() {
            this.bitField0_ &= -2;
            this.agentAddress_ = CompatScpAgent.getDefaultInstance().getAgentAddress();
            onChanged();
            return this;
        }

        public Builder clearConnectionId() {
            this.bitField0_ &= -3;
            this.connectionId_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearIsServer() {
            this.bitField0_ &= -5;
            this.isServer_ = false;
            onChanged();
            return this;
        }

        public Builder clearPid() {
            this.bitField0_ &= -9;
            this.pid_ = 0;
            onChanged();
            return this;
        }

        public Builder clearWakeUpParams() {
            this.bitField0_ &= -17;
            this.wakeUpParams_ = null;
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeUpParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.wakeUpParamsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
        public ByteString getAgentAddress() {
            return this.agentAddress_;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
        public long getConnectionId() {
            return this.connectionId_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_CompatScpAgent_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
        public boolean getIsServer() {
            return this.isServer_;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
        public int getPid() {
            return this.pid_;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
        public WakeupParams getWakeUpParams() {
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeUpParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (WakeupParams) singleFieldBuilderV3.getMessage();
            }
            WakeupParams wakeupParams = this.wakeUpParams_;
            return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
        }

        public WakeupParams.Builder getWakeUpParamsBuilder() {
            this.bitField0_ |= 16;
            onChanged();
            return (WakeupParams.Builder) getWakeUpParamsFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
        public WakeupParamsOrBuilder getWakeUpParamsOrBuilder() {
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeUpParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (WakeupParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            WakeupParams wakeupParams = this.wakeUpParams_;
            return wakeupParams == null ? WakeupParams.getDefaultInstance() : wakeupParams;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpAgentOrBuilder
        public boolean hasWakeUpParams() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_CompatScpAgent_fieldAccessorTable.ensureFieldAccessorsInitialized(CompatScpAgent.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeWakeUpParams(WakeupParams wakeupParams) {
            WakeupParams wakeupParams2;
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeUpParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(wakeupParams);
            } else if ((this.bitField0_ & 16) == 0 || (wakeupParams2 = this.wakeUpParams_) == null || wakeupParams2 == WakeupParams.getDefaultInstance()) {
                this.wakeUpParams_ = wakeupParams;
            } else {
                getWakeUpParamsBuilder().mergeFrom(wakeupParams);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setAgentAddress(ByteString byteString) {
            byteString.getClass();
            this.agentAddress_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setConnectionId(long j) {
            this.connectionId_ = j;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setIsServer(boolean z) {
            this.isServer_ = z;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setPid(int i) {
            this.pid_ = i;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setWakeUpParams(WakeupParams wakeupParams) {
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeUpParamsBuilder_;
            if (singleFieldBuilderV3 == null) {
                wakeupParams.getClass();
                this.wakeUpParams_ = wakeupParams;
            } else {
                singleFieldBuilderV3.setMessage(wakeupParams);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        private Builder() {
            this.agentAddress_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CompatScpAgent build() {
            CompatScpAgent compatScpAgentBuildPartial = buildPartial();
            if (compatScpAgentBuildPartial.isInitialized()) {
                return compatScpAgentBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) compatScpAgentBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CompatScpAgent buildPartial() {
            CompatScpAgent compatScpAgent = new CompatScpAgent(this);
            if (this.bitField0_ != 0) {
                buildPartial0(compatScpAgent);
            }
            onBuilt();
            return compatScpAgent;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public CompatScpAgent getDefaultInstanceForType() {
            return CompatScpAgent.getDefaultInstance();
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
            this.agentAddress_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.agentAddress_ = ByteString.EMPTY;
            this.connectionId_ = 0L;
            this.isServer_ = false;
            this.pid_ = 0;
            this.wakeUpParams_ = null;
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeUpParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.wakeUpParamsBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof CompatScpAgent) {
                return mergeFrom((CompatScpAgent) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setWakeUpParams(WakeupParams.Builder builder) {
            SingleFieldBuilderV3<WakeupParams, WakeupParams.Builder, WakeupParamsOrBuilder> singleFieldBuilderV3 = this.wakeUpParamsBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.wakeUpParams_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder mergeFrom(CompatScpAgent compatScpAgent) {
            if (compatScpAgent == CompatScpAgent.getDefaultInstance()) {
                return this;
            }
            if (compatScpAgent.getAgentAddress() != ByteString.EMPTY) {
                setAgentAddress(compatScpAgent.getAgentAddress());
            }
            if (compatScpAgent.getConnectionId() != 0) {
                setConnectionId(compatScpAgent.getConnectionId());
            }
            if (compatScpAgent.getIsServer()) {
                setIsServer(compatScpAgent.getIsServer());
            }
            if (compatScpAgent.getPid() != 0) {
                setPid(compatScpAgent.getPid());
            }
            if (compatScpAgent.hasWakeUpParams()) {
                mergeWakeUpParams(compatScpAgent.getWakeUpParams());
            }
            mergeUnknownFields(compatScpAgent.getUnknownFields());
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
                                this.agentAddress_ = codedInputStream.readBytes();
                                this.bitField0_ |= 1;
                            } else if (tag == 16) {
                                this.connectionId_ = codedInputStream.readInt64();
                                this.bitField0_ |= 2;
                            } else if (tag == 24) {
                                this.isServer_ = codedInputStream.readBool();
                                this.bitField0_ |= 4;
                            } else if (tag == 32) {
                                this.pid_ = codedInputStream.readInt32();
                                this.bitField0_ |= 8;
                            } else if (tag != 42) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                codedInputStream.readMessage(getWakeUpParamsFieldBuilder().getBuilder(), extensionRegistryLite);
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

    private CompatScpAgent(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.agentAddress_ = ByteString.EMPTY;
        this.connectionId_ = 0L;
        this.isServer_ = false;
        this.pid_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(CompatScpAgent compatScpAgent) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(compatScpAgent);
    }

    public static CompatScpAgent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static CompatScpAgent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CompatScpAgent) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CompatScpAgent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public CompatScpAgent getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static CompatScpAgent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static CompatScpAgent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static CompatScpAgent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static CompatScpAgent parseFrom(InputStream inputStream) throws IOException {
        return (CompatScpAgent) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private CompatScpAgent() {
        ByteString byteString = ByteString.EMPTY;
        this.connectionId_ = 0L;
        this.isServer_ = false;
        this.pid_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.agentAddress_ = byteString;
    }

    public static CompatScpAgent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CompatScpAgent) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CompatScpAgent parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CompatScpAgent) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static CompatScpAgent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CompatScpAgent) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
