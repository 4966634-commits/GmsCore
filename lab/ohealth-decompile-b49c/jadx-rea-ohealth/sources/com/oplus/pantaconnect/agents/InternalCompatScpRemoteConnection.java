package com.oplus.pantaconnect.agents;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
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
public final class InternalCompatScpRemoteConnection extends GeneratedMessageV3 implements InternalCompatScpRemoteConnectionOrBuilder {
    public static final int AGENTADDRESS_FIELD_NUMBER = 2;
    public static final int CONNECTIONID_FIELD_NUMBER = 3;
    public static final int DEVICEADDRESS_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private ByteString agentAddress_;
    private long connectionId_;
    private volatile Object deviceAddress_;
    private byte memoizedIsInitialized;
    private static final InternalCompatScpRemoteConnection DEFAULT_INSTANCE = new InternalCompatScpRemoteConnection();
    private static final Parser<InternalCompatScpRemoteConnection> PARSER = new AbstractParser<InternalCompatScpRemoteConnection>() { // from class: com.oplus.pantaconnect.agents.InternalCompatScpRemoteConnection.1
        @Override // com.google.protobuf.Parser
        public InternalCompatScpRemoteConnection parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = InternalCompatScpRemoteConnection.newBuilder();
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

    public static InternalCompatScpRemoteConnection getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpRemoteConnection_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static InternalCompatScpRemoteConnection parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (InternalCompatScpRemoteConnection) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InternalCompatScpRemoteConnection parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<InternalCompatScpRemoteConnection> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InternalCompatScpRemoteConnection)) {
            return super.equals(obj);
        }
        InternalCompatScpRemoteConnection internalCompatScpRemoteConnection = (InternalCompatScpRemoteConnection) obj;
        return getDeviceAddress().equals(internalCompatScpRemoteConnection.getDeviceAddress()) && getAgentAddress().equals(internalCompatScpRemoteConnection.getAgentAddress()) && getConnectionId() == internalCompatScpRemoteConnection.getConnectionId() && getUnknownFields().equals(internalCompatScpRemoteConnection.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpRemoteConnectionOrBuilder
    public ByteString getAgentAddress() {
        return this.agentAddress_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpRemoteConnectionOrBuilder
    public long getConnectionId() {
        return this.connectionId_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpRemoteConnectionOrBuilder
    public String getDeviceAddress() {
        Object obj = this.deviceAddress_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.deviceAddress_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.InternalCompatScpRemoteConnectionOrBuilder
    public ByteString getDeviceAddressBytes() {
        Object obj = this.deviceAddress_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.deviceAddress_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<InternalCompatScpRemoteConnection> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.deviceAddress_) ? GeneratedMessageV3.computeStringSize(1, this.deviceAddress_) : 0;
        if (!this.agentAddress_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeBytesSize(2, this.agentAddress_);
        }
        long j = this.connectionId_;
        if (j != 0) {
            iComputeStringSize += CodedOutputStream.computeInt64Size(3, j);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((Internal.hashLong(getConnectionId()) + ((((getAgentAddress().hashCode() + ((((getDeviceAddress().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpRemoteConnection_fieldAccessorTable.ensureFieldAccessorsInitialized(InternalCompatScpRemoteConnection.class, Builder.class);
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
        return new InternalCompatScpRemoteConnection();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.deviceAddress_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.deviceAddress_);
        }
        if (!this.agentAddress_.isEmpty()) {
            codedOutputStream.writeBytes(2, this.agentAddress_);
        }
        long j = this.connectionId_;
        if (j != 0) {
            codedOutputStream.writeInt64(3, j);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements InternalCompatScpRemoteConnectionOrBuilder {
        private ByteString agentAddress_;
        private int bitField0_;
        private long connectionId_;
        private Object deviceAddress_;

        private void buildPartial0(InternalCompatScpRemoteConnection internalCompatScpRemoteConnection) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                internalCompatScpRemoteConnection.deviceAddress_ = this.deviceAddress_;
            }
            if ((i & 2) != 0) {
                internalCompatScpRemoteConnection.agentAddress_ = this.agentAddress_;
            }
            if ((i & 4) != 0) {
                internalCompatScpRemoteConnection.connectionId_ = this.connectionId_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpRemoteConnection_descriptor;
        }

        public Builder clearAgentAddress() {
            this.bitField0_ &= -3;
            this.agentAddress_ = InternalCompatScpRemoteConnection.getDefaultInstance().getAgentAddress();
            onChanged();
            return this;
        }

        public Builder clearConnectionId() {
            this.bitField0_ &= -5;
            this.connectionId_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearDeviceAddress() {
            this.deviceAddress_ = InternalCompatScpRemoteConnection.getDefaultInstance().getDeviceAddress();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpRemoteConnectionOrBuilder
        public ByteString getAgentAddress() {
            return this.agentAddress_;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpRemoteConnectionOrBuilder
        public long getConnectionId() {
            return this.connectionId_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpRemoteConnection_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpRemoteConnectionOrBuilder
        public String getDeviceAddress() {
            Object obj = this.deviceAddress_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceAddress_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.InternalCompatScpRemoteConnectionOrBuilder
        public ByteString getDeviceAddressBytes() {
            Object obj = this.deviceAddress_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceAddress_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalCompatScpRemoteConnection_fieldAccessorTable.ensureFieldAccessorsInitialized(InternalCompatScpRemoteConnection.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setAgentAddress(ByteString byteString) {
            byteString.getClass();
            this.agentAddress_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setConnectionId(long j) {
            this.connectionId_ = j;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setDeviceAddress(String str) {
            str.getClass();
            this.deviceAddress_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setDeviceAddressBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceAddress_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        private Builder() {
            this.deviceAddress_ = "";
            this.agentAddress_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public InternalCompatScpRemoteConnection build() {
            InternalCompatScpRemoteConnection internalCompatScpRemoteConnectionBuildPartial = buildPartial();
            if (internalCompatScpRemoteConnectionBuildPartial.isInitialized()) {
                return internalCompatScpRemoteConnectionBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) internalCompatScpRemoteConnectionBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public InternalCompatScpRemoteConnection buildPartial() {
            InternalCompatScpRemoteConnection internalCompatScpRemoteConnection = new InternalCompatScpRemoteConnection(this);
            if (this.bitField0_ != 0) {
                buildPartial0(internalCompatScpRemoteConnection);
            }
            onBuilt();
            return internalCompatScpRemoteConnection;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public InternalCompatScpRemoteConnection getDefaultInstanceForType() {
            return InternalCompatScpRemoteConnection.getDefaultInstance();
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
            this.deviceAddress_ = "";
            this.agentAddress_ = ByteString.EMPTY;
            this.connectionId_ = 0L;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.deviceAddress_ = "";
            this.agentAddress_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof InternalCompatScpRemoteConnection) {
                return mergeFrom((InternalCompatScpRemoteConnection) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InternalCompatScpRemoteConnection internalCompatScpRemoteConnection) {
            if (internalCompatScpRemoteConnection == InternalCompatScpRemoteConnection.getDefaultInstance()) {
                return this;
            }
            if (!internalCompatScpRemoteConnection.getDeviceAddress().isEmpty()) {
                this.deviceAddress_ = internalCompatScpRemoteConnection.deviceAddress_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (internalCompatScpRemoteConnection.getAgentAddress() != ByteString.EMPTY) {
                setAgentAddress(internalCompatScpRemoteConnection.getAgentAddress());
            }
            if (internalCompatScpRemoteConnection.getConnectionId() != 0) {
                setConnectionId(internalCompatScpRemoteConnection.getConnectionId());
            }
            mergeUnknownFields(internalCompatScpRemoteConnection.getUnknownFields());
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
                                this.deviceAddress_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                this.agentAddress_ = codedInputStream.readBytes();
                                this.bitField0_ |= 2;
                            } else if (tag != 24) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.connectionId_ = codedInputStream.readInt64();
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

    private InternalCompatScpRemoteConnection(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.deviceAddress_ = "";
        this.agentAddress_ = ByteString.EMPTY;
        this.connectionId_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(InternalCompatScpRemoteConnection internalCompatScpRemoteConnection) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(internalCompatScpRemoteConnection);
    }

    public static InternalCompatScpRemoteConnection parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InternalCompatScpRemoteConnection parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalCompatScpRemoteConnection) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InternalCompatScpRemoteConnection parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public InternalCompatScpRemoteConnection getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static InternalCompatScpRemoteConnection parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static InternalCompatScpRemoteConnection parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static InternalCompatScpRemoteConnection parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    private InternalCompatScpRemoteConnection() {
        this.deviceAddress_ = "";
        ByteString byteString = ByteString.EMPTY;
        this.agentAddress_ = byteString;
        this.connectionId_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
        this.deviceAddress_ = "";
        this.agentAddress_ = byteString;
    }

    public static InternalCompatScpRemoteConnection parseFrom(InputStream inputStream) throws IOException {
        return (InternalCompatScpRemoteConnection) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static InternalCompatScpRemoteConnection parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalCompatScpRemoteConnection) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InternalCompatScpRemoteConnection parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (InternalCompatScpRemoteConnection) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InternalCompatScpRemoteConnection parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalCompatScpRemoteConnection) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
