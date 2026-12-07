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
public final class InternalRawConnection extends GeneratedMessageV3 implements InternalRawConnectionOrBuilder {
    public static final int CONNECTIONID_FIELD_NUMBER = 3;
    public static final int CONNECTTYPE_FIELD_NUMBER = 2;
    public static final int DEVICEADDRESS_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int connectType_;
    private long connectionId_;
    private volatile Object deviceAddress_;
    private byte memoizedIsInitialized;
    private static final InternalRawConnection DEFAULT_INSTANCE = new InternalRawConnection();
    private static final Parser<InternalRawConnection> PARSER = new AbstractParser<InternalRawConnection>() { // from class: com.oplus.pantaconnect.agents.InternalRawConnection.1
        @Override // com.google.protobuf.Parser
        public InternalRawConnection parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = InternalRawConnection.newBuilder();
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

    public static InternalRawConnection getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalRawConnection_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static InternalRawConnection parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (InternalRawConnection) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InternalRawConnection parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<InternalRawConnection> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InternalRawConnection)) {
            return super.equals(obj);
        }
        InternalRawConnection internalRawConnection = (InternalRawConnection) obj;
        return getDeviceAddress().equals(internalRawConnection.getDeviceAddress()) && this.connectType_ == internalRawConnection.connectType_ && getConnectionId() == internalRawConnection.getConnectionId() && getUnknownFields().equals(internalRawConnection.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.agents.InternalRawConnectionOrBuilder
    public ConnectType getConnectType() {
        ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectType_);
        return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.InternalRawConnectionOrBuilder
    public int getConnectTypeValue() {
        return this.connectType_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalRawConnectionOrBuilder
    public long getConnectionId() {
        return this.connectionId_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalRawConnectionOrBuilder
    public String getDeviceAddress() {
        Object obj = this.deviceAddress_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.deviceAddress_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.InternalRawConnectionOrBuilder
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
    public Parser<InternalRawConnection> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.deviceAddress_) ? GeneratedMessageV3.computeStringSize(1, this.deviceAddress_) : 0;
        if (this.connectType_ != ConnectType.GATT.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(2, this.connectType_);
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
        int iHashCode = getUnknownFields().hashCode() + ((Internal.hashLong(getConnectionId()) + cherry.carambola((((getDeviceAddress().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53, this.connectType_, 37, 3, 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalRawConnection_fieldAccessorTable.ensureFieldAccessorsInitialized(InternalRawConnection.class, Builder.class);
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
        return new InternalRawConnection();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.deviceAddress_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.deviceAddress_);
        }
        if (this.connectType_ != ConnectType.GATT.getNumber()) {
            codedOutputStream.writeEnum(2, this.connectType_);
        }
        long j = this.connectionId_;
        if (j != 0) {
            codedOutputStream.writeInt64(3, j);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements InternalRawConnectionOrBuilder {
        private int bitField0_;
        private int connectType_;
        private long connectionId_;
        private Object deviceAddress_;

        private void buildPartial0(InternalRawConnection internalRawConnection) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                internalRawConnection.deviceAddress_ = this.deviceAddress_;
            }
            if ((i & 2) != 0) {
                internalRawConnection.connectType_ = this.connectType_;
            }
            if ((i & 4) != 0) {
                internalRawConnection.connectionId_ = this.connectionId_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalRawConnection_descriptor;
        }

        public Builder clearConnectType() {
            this.bitField0_ &= -3;
            this.connectType_ = 0;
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
            this.deviceAddress_ = InternalRawConnection.getDefaultInstance().getDeviceAddress();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.InternalRawConnectionOrBuilder
        public ConnectType getConnectType() {
            ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectType_);
            return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.InternalRawConnectionOrBuilder
        public int getConnectTypeValue() {
            return this.connectType_;
        }

        @Override // com.oplus.pantaconnect.agents.InternalRawConnectionOrBuilder
        public long getConnectionId() {
            return this.connectionId_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalRawConnection_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.InternalRawConnectionOrBuilder
        public String getDeviceAddress() {
            Object obj = this.deviceAddress_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceAddress_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.InternalRawConnectionOrBuilder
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
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalRawConnection_fieldAccessorTable.ensureFieldAccessorsInitialized(InternalRawConnection.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setConnectType(ConnectType connectType) {
            connectType.getClass();
            this.bitField0_ |= 2;
            this.connectType_ = connectType.getNumber();
            onChanged();
            return this;
        }

        public Builder setConnectTypeValue(int i) {
            this.connectType_ = i;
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
            this.connectType_ = 0;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public InternalRawConnection build() {
            InternalRawConnection internalRawConnectionBuildPartial = buildPartial();
            if (internalRawConnectionBuildPartial.isInitialized()) {
                return internalRawConnectionBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) internalRawConnectionBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public InternalRawConnection buildPartial() {
            InternalRawConnection internalRawConnection = new InternalRawConnection(this);
            if (this.bitField0_ != 0) {
                buildPartial0(internalRawConnection);
            }
            onBuilt();
            return internalRawConnection;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public InternalRawConnection getDefaultInstanceForType() {
            return InternalRawConnection.getDefaultInstance();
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
            this.connectType_ = 0;
            this.connectionId_ = 0L;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.deviceAddress_ = "";
            this.connectType_ = 0;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof InternalRawConnection) {
                return mergeFrom((InternalRawConnection) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InternalRawConnection internalRawConnection) {
            if (internalRawConnection == InternalRawConnection.getDefaultInstance()) {
                return this;
            }
            if (!internalRawConnection.getDeviceAddress().isEmpty()) {
                this.deviceAddress_ = internalRawConnection.deviceAddress_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (internalRawConnection.connectType_ != 0) {
                setConnectTypeValue(internalRawConnection.getConnectTypeValue());
            }
            if (internalRawConnection.getConnectionId() != 0) {
                setConnectionId(internalRawConnection.getConnectionId());
            }
            mergeUnknownFields(internalRawConnection.getUnknownFields());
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
                            } else if (tag == 16) {
                                this.connectType_ = codedInputStream.readEnum();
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

    private InternalRawConnection(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.deviceAddress_ = "";
        this.connectType_ = 0;
        this.connectionId_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(InternalRawConnection internalRawConnection) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(internalRawConnection);
    }

    public static InternalRawConnection parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InternalRawConnection parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalRawConnection) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InternalRawConnection parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public InternalRawConnection getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static InternalRawConnection parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static InternalRawConnection parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static InternalRawConnection parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    private InternalRawConnection() {
        this.deviceAddress_ = "";
        this.connectType_ = 0;
        this.connectionId_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
        this.deviceAddress_ = "";
        this.connectType_ = 0;
    }

    public static InternalRawConnection parseFrom(InputStream inputStream) throws IOException {
        return (InternalRawConnection) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static InternalRawConnection parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalRawConnection) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InternalRawConnection parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (InternalRawConnection) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InternalRawConnection parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalRawConnection) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
