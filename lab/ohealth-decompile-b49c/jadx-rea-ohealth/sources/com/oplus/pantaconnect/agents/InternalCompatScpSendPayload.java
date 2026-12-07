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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class InternalCompatScpSendPayload extends GeneratedMessageV3 implements InternalCompatScpSendPayloadOrBuilder {
    public static final int AGENTADDRESS_FIELD_NUMBER = 3;
    public static final int CONNECTIONID_FIELD_NUMBER = 4;
    public static final int DATA_FIELD_NUMBER = 2;
    public static final int ISHANDSHAKE_FIELD_NUMBER = 5;
    public static final int TYPE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private ByteString agentAddress_;
    private long connectionId_;
    private ByteString data_;
    private boolean isHandShake_;
    private byte memoizedIsInitialized;
    private int type_;
    private static final InternalCompatScpSendPayload DEFAULT_INSTANCE = new InternalCompatScpSendPayload();
    private static final Parser<InternalCompatScpSendPayload> PARSER = new AbstractParser<InternalCompatScpSendPayload>() { // from class: com.oplus.pantaconnect.agents.InternalCompatScpSendPayload.1
        @Override // com.google.protobuf.Parser
        public InternalCompatScpSendPayload parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = InternalCompatScpSendPayload.newBuilder();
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

    public static InternalCompatScpSendPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpSendPayload_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static InternalCompatScpSendPayload parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (InternalCompatScpSendPayload) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InternalCompatScpSendPayload parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<InternalCompatScpSendPayload> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InternalCompatScpSendPayload)) {
            return super.equals(obj);
        }
        InternalCompatScpSendPayload internalCompatScpSendPayload = (InternalCompatScpSendPayload) obj;
        return this.type_ == internalCompatScpSendPayload.type_ && getData().equals(internalCompatScpSendPayload.getData()) && getAgentAddress().equals(internalCompatScpSendPayload.getAgentAddress()) && getConnectionId() == internalCompatScpSendPayload.getConnectionId() && getIsHandShake() == internalCompatScpSendPayload.getIsHandShake() && getUnknownFields().equals(internalCompatScpSendPayload.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
    public ByteString getAgentAddress() {
        return this.agentAddress_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
    public long getConnectionId() {
        return this.connectionId_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
    public ByteString getData() {
        return this.data_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
    public boolean getIsHandShake() {
        return this.isHandShake_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<InternalCompatScpSendPayload> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeEnumSize = this.type_ != InternalPayloadType.BYTES.getNumber() ? CodedOutputStream.computeEnumSize(1, this.type_) : 0;
        if (!this.data_.isEmpty()) {
            iComputeEnumSize += CodedOutputStream.computeBytesSize(2, this.data_);
        }
        if (!this.agentAddress_.isEmpty()) {
            iComputeEnumSize += CodedOutputStream.computeBytesSize(3, this.agentAddress_);
        }
        long j = this.connectionId_;
        if (j != 0) {
            iComputeEnumSize += CodedOutputStream.computeInt64Size(4, j);
        }
        boolean z = this.isHandShake_;
        if (z) {
            iComputeEnumSize += CodedOutputStream.computeBoolSize(5, z);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeEnumSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
    public InternalPayloadType getType() {
        InternalPayloadType internalPayloadTypeForNumber = InternalPayloadType.forNumber(this.type_);
        return internalPayloadTypeForNumber == null ? InternalPayloadType.UNRECOGNIZED : internalPayloadTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((Internal.hashBoolean(getIsHandShake()) + ((((Internal.hashLong(getConnectionId()) + ((((getAgentAddress().hashCode() + ((((getData().hashCode() + cherry.carambola((((getDescriptor().hashCode() + 779) * 37) + 1) * 53, this.type_, 37, 2, 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 37) + 5) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpSendPayload_fieldAccessorTable.ensureFieldAccessorsInitialized(InternalCompatScpSendPayload.class, Builder.class);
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
        return new InternalCompatScpSendPayload();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.type_ != InternalPayloadType.BYTES.getNumber()) {
            codedOutputStream.writeEnum(1, this.type_);
        }
        if (!this.data_.isEmpty()) {
            codedOutputStream.writeBytes(2, this.data_);
        }
        if (!this.agentAddress_.isEmpty()) {
            codedOutputStream.writeBytes(3, this.agentAddress_);
        }
        long j = this.connectionId_;
        if (j != 0) {
            codedOutputStream.writeInt64(4, j);
        }
        boolean z = this.isHandShake_;
        if (z) {
            codedOutputStream.writeBool(5, z);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements InternalCompatScpSendPayloadOrBuilder {
        private ByteString agentAddress_;
        private int bitField0_;
        private long connectionId_;
        private ByteString data_;
        private boolean isHandShake_;
        private int type_;

        private void buildPartial0(InternalCompatScpSendPayload internalCompatScpSendPayload) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                internalCompatScpSendPayload.type_ = this.type_;
            }
            if ((i & 2) != 0) {
                internalCompatScpSendPayload.data_ = this.data_;
            }
            if ((i & 4) != 0) {
                internalCompatScpSendPayload.agentAddress_ = this.agentAddress_;
            }
            if ((i & 8) != 0) {
                internalCompatScpSendPayload.connectionId_ = this.connectionId_;
            }
            if ((i & 16) != 0) {
                internalCompatScpSendPayload.isHandShake_ = this.isHandShake_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpSendPayload_descriptor;
        }

        public Builder clearAgentAddress() {
            this.bitField0_ &= -5;
            this.agentAddress_ = InternalCompatScpSendPayload.getDefaultInstance().getAgentAddress();
            onChanged();
            return this;
        }

        public Builder clearConnectionId() {
            this.bitField0_ &= -9;
            this.connectionId_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearData() {
            this.bitField0_ &= -3;
            this.data_ = InternalCompatScpSendPayload.getDefaultInstance().getData();
            onChanged();
            return this;
        }

        public Builder clearIsHandShake() {
            this.bitField0_ &= -17;
            this.isHandShake_ = false;
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -2;
            this.type_ = 0;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
        public ByteString getAgentAddress() {
            return this.agentAddress_;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
        public long getConnectionId() {
            return this.connectionId_;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpSendPayload_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
        public boolean getIsHandShake() {
            return this.isHandShake_;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
        public InternalPayloadType getType() {
            InternalPayloadType internalPayloadTypeForNumber = InternalPayloadType.forNumber(this.type_);
            return internalPayloadTypeForNumber == null ? InternalPayloadType.UNRECOGNIZED : internalPayloadTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpSendPayloadOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpSendPayload_fieldAccessorTable.ensureFieldAccessorsInitialized(InternalCompatScpSendPayload.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setAgentAddress(ByteString byteString) {
            byteString.getClass();
            this.agentAddress_ = byteString;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setConnectionId(long j) {
            this.connectionId_ = j;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setIsHandShake(boolean z) {
            this.isHandShake_ = z;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setType(InternalPayloadType internalPayloadType) {
            internalPayloadType.getClass();
            this.bitField0_ |= 1;
            this.type_ = internalPayloadType.getNumber();
            onChanged();
            return this;
        }

        public Builder setTypeValue(int i) {
            this.type_ = i;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        private Builder() {
            this.type_ = 0;
            ByteString byteString = ByteString.EMPTY;
            this.data_ = byteString;
            this.agentAddress_ = byteString;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public InternalCompatScpSendPayload build() {
            InternalCompatScpSendPayload internalCompatScpSendPayloadBuildPartial = buildPartial();
            if (internalCompatScpSendPayloadBuildPartial.isInitialized()) {
                return internalCompatScpSendPayloadBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) internalCompatScpSendPayloadBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public InternalCompatScpSendPayload buildPartial() {
            InternalCompatScpSendPayload internalCompatScpSendPayload = new InternalCompatScpSendPayload(this);
            if (this.bitField0_ != 0) {
                buildPartial0(internalCompatScpSendPayload);
            }
            onBuilt();
            return internalCompatScpSendPayload;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public InternalCompatScpSendPayload getDefaultInstanceForType() {
            return InternalCompatScpSendPayload.getDefaultInstance();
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
            this.type_ = 0;
            ByteString byteString = ByteString.EMPTY;
            this.data_ = byteString;
            this.agentAddress_ = byteString;
            this.connectionId_ = 0L;
            this.isHandShake_ = false;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.type_ = 0;
            ByteString byteString = ByteString.EMPTY;
            this.data_ = byteString;
            this.agentAddress_ = byteString;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof InternalCompatScpSendPayload) {
                return mergeFrom((InternalCompatScpSendPayload) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InternalCompatScpSendPayload internalCompatScpSendPayload) {
            if (internalCompatScpSendPayload == InternalCompatScpSendPayload.getDefaultInstance()) {
                return this;
            }
            if (internalCompatScpSendPayload.type_ != 0) {
                setTypeValue(internalCompatScpSendPayload.getTypeValue());
            }
            ByteString data = internalCompatScpSendPayload.getData();
            ByteString byteString = ByteString.EMPTY;
            if (data != byteString) {
                setData(internalCompatScpSendPayload.getData());
            }
            if (internalCompatScpSendPayload.getAgentAddress() != byteString) {
                setAgentAddress(internalCompatScpSendPayload.getAgentAddress());
            }
            if (internalCompatScpSendPayload.getConnectionId() != 0) {
                setConnectionId(internalCompatScpSendPayload.getConnectionId());
            }
            if (internalCompatScpSendPayload.getIsHandShake()) {
                setIsHandShake(internalCompatScpSendPayload.getIsHandShake());
            }
            mergeUnknownFields(internalCompatScpSendPayload.getUnknownFields());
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
                                this.type_ = codedInputStream.readEnum();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                this.data_ = codedInputStream.readBytes();
                                this.bitField0_ |= 2;
                            } else if (tag == 26) {
                                this.agentAddress_ = codedInputStream.readBytes();
                                this.bitField0_ |= 4;
                            } else if (tag == 32) {
                                this.connectionId_ = codedInputStream.readInt64();
                                this.bitField0_ |= 8;
                            } else if (tag != 40) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.isHandShake_ = codedInputStream.readBool();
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

    private InternalCompatScpSendPayload(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.type_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.data_ = byteString;
        this.agentAddress_ = byteString;
        this.connectionId_ = 0L;
        this.isHandShake_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(InternalCompatScpSendPayload internalCompatScpSendPayload) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(internalCompatScpSendPayload);
    }

    public static InternalCompatScpSendPayload parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InternalCompatScpSendPayload parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalCompatScpSendPayload) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InternalCompatScpSendPayload parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public InternalCompatScpSendPayload getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static InternalCompatScpSendPayload parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static InternalCompatScpSendPayload parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static InternalCompatScpSendPayload parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static InternalCompatScpSendPayload parseFrom(InputStream inputStream) throws IOException {
        return (InternalCompatScpSendPayload) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private InternalCompatScpSendPayload() {
        this.type_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.connectionId_ = 0L;
        this.isHandShake_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = 0;
        this.data_ = byteString;
        this.agentAddress_ = byteString;
    }

    public static InternalCompatScpSendPayload parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalCompatScpSendPayload) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InternalCompatScpSendPayload parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (InternalCompatScpSendPayload) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InternalCompatScpSendPayload parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalCompatScpSendPayload) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
