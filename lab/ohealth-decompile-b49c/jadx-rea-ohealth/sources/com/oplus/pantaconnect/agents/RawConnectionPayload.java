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
public final class RawConnectionPayload extends GeneratedMessageV3 implements RawConnectionPayloadOrBuilder {
    public static final int CONNECTIONID_FIELD_NUMBER = 1;
    public static final int DATA_FIELD_NUMBER = 3;
    private static final RawConnectionPayload DEFAULT_INSTANCE = new RawConnectionPayload();
    private static final Parser<RawConnectionPayload> PARSER = new AbstractParser<RawConnectionPayload>() { // from class: com.oplus.pantaconnect.agents.RawConnectionPayload.1
        @Override // com.google.protobuf.Parser
        public RawConnectionPayload parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = RawConnectionPayload.newBuilder();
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
    public static final int TYPE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private long connectionId_;
    private ByteString data_;
    private byte memoizedIsInitialized;
    private int type_;

    public static RawConnectionPayload getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_RawConnectionPayload_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RawConnectionPayload parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RawConnectionPayload) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RawConnectionPayload parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<RawConnectionPayload> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RawConnectionPayload)) {
            return super.equals(obj);
        }
        RawConnectionPayload rawConnectionPayload = (RawConnectionPayload) obj;
        return getConnectionId() == rawConnectionPayload.getConnectionId() && this.type_ == rawConnectionPayload.type_ && getData().equals(rawConnectionPayload.getData()) && getUnknownFields().equals(rawConnectionPayload.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.agents.RawConnectionPayloadOrBuilder
    public long getConnectionId() {
        return this.connectionId_;
    }

    @Override // com.oplus.pantaconnect.agents.RawConnectionPayloadOrBuilder
    public ByteString getData() {
        return this.data_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<RawConnectionPayload> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        long j = this.connectionId_;
        int iComputeInt64Size = j != 0 ? CodedOutputStream.computeInt64Size(1, j) : 0;
        if (this.type_ != InternalPayloadType.BYTES.getNumber()) {
            iComputeInt64Size += CodedOutputStream.computeEnumSize(2, this.type_);
        }
        if (!this.data_.isEmpty()) {
            iComputeInt64Size += CodedOutputStream.computeBytesSize(3, this.data_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeInt64Size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.agents.RawConnectionPayloadOrBuilder
    public InternalPayloadType getType() {
        InternalPayloadType internalPayloadTypeForNumber = InternalPayloadType.forNumber(this.type_);
        return internalPayloadTypeForNumber == null ? InternalPayloadType.UNRECOGNIZED : internalPayloadTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.RawConnectionPayloadOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((getData().hashCode() + cherry.carambola((((Internal.hashLong(getConnectionId()) + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53, this.type_, 37, 3, 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_RawConnectionPayload_fieldAccessorTable.ensureFieldAccessorsInitialized(RawConnectionPayload.class, Builder.class);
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
        return new RawConnectionPayload();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        long j = this.connectionId_;
        if (j != 0) {
            codedOutputStream.writeInt64(1, j);
        }
        if (this.type_ != InternalPayloadType.BYTES.getNumber()) {
            codedOutputStream.writeEnum(2, this.type_);
        }
        if (!this.data_.isEmpty()) {
            codedOutputStream.writeBytes(3, this.data_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RawConnectionPayloadOrBuilder {
        private int bitField0_;
        private long connectionId_;
        private ByteString data_;
        private int type_;

        private void buildPartial0(RawConnectionPayload rawConnectionPayload) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                rawConnectionPayload.connectionId_ = this.connectionId_;
            }
            if ((i & 2) != 0) {
                rawConnectionPayload.type_ = this.type_;
            }
            if ((i & 4) != 0) {
                rawConnectionPayload.data_ = this.data_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_RawConnectionPayload_descriptor;
        }

        public Builder clearConnectionId() {
            this.bitField0_ &= -2;
            this.connectionId_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearData() {
            this.bitField0_ &= -5;
            this.data_ = RawConnectionPayload.getDefaultInstance().getData();
            onChanged();
            return this;
        }

        public Builder clearType() {
            this.bitField0_ &= -3;
            this.type_ = 0;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.RawConnectionPayloadOrBuilder
        public long getConnectionId() {
            return this.connectionId_;
        }

        @Override // com.oplus.pantaconnect.agents.RawConnectionPayloadOrBuilder
        public ByteString getData() {
            return this.data_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_RawConnectionPayload_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.RawConnectionPayloadOrBuilder
        public InternalPayloadType getType() {
            InternalPayloadType internalPayloadTypeForNumber = InternalPayloadType.forNumber(this.type_);
            return internalPayloadTypeForNumber == null ? InternalPayloadType.UNRECOGNIZED : internalPayloadTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.RawConnectionPayloadOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_RawConnectionPayload_fieldAccessorTable.ensureFieldAccessorsInitialized(RawConnectionPayload.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setConnectionId(long j) {
            this.connectionId_ = j;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setType(InternalPayloadType internalPayloadType) {
            internalPayloadType.getClass();
            this.bitField0_ |= 2;
            this.type_ = internalPayloadType.getNumber();
            onChanged();
            return this;
        }

        public Builder setTypeValue(int i) {
            this.type_ = i;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        private Builder() {
            this.type_ = 0;
            this.data_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public RawConnectionPayload build() {
            RawConnectionPayload rawConnectionPayloadBuildPartial = buildPartial();
            if (rawConnectionPayloadBuildPartial.isInitialized()) {
                return rawConnectionPayloadBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) rawConnectionPayloadBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public RawConnectionPayload buildPartial() {
            RawConnectionPayload rawConnectionPayload = new RawConnectionPayload(this);
            if (this.bitField0_ != 0) {
                buildPartial0(rawConnectionPayload);
            }
            onBuilt();
            return rawConnectionPayload;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public RawConnectionPayload getDefaultInstanceForType() {
            return RawConnectionPayload.getDefaultInstance();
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
            this.connectionId_ = 0L;
            this.type_ = 0;
            this.data_ = ByteString.EMPTY;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.type_ = 0;
            this.data_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof RawConnectionPayload) {
                return mergeFrom((RawConnectionPayload) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RawConnectionPayload rawConnectionPayload) {
            if (rawConnectionPayload == RawConnectionPayload.getDefaultInstance()) {
                return this;
            }
            if (rawConnectionPayload.getConnectionId() != 0) {
                setConnectionId(rawConnectionPayload.getConnectionId());
            }
            if (rawConnectionPayload.type_ != 0) {
                setTypeValue(rawConnectionPayload.getTypeValue());
            }
            if (rawConnectionPayload.getData() != ByteString.EMPTY) {
                setData(rawConnectionPayload.getData());
            }
            mergeUnknownFields(rawConnectionPayload.getUnknownFields());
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
                                this.connectionId_ = codedInputStream.readInt64();
                                this.bitField0_ |= 1;
                            } else if (tag == 16) {
                                this.type_ = codedInputStream.readEnum();
                                this.bitField0_ |= 2;
                            } else if (tag != 26) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.data_ = codedInputStream.readBytes();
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

    private RawConnectionPayload(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.connectionId_ = 0L;
        this.type_ = 0;
        this.data_ = ByteString.EMPTY;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(RawConnectionPayload rawConnectionPayload) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(rawConnectionPayload);
    }

    public static RawConnectionPayload parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RawConnectionPayload parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RawConnectionPayload) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RawConnectionPayload parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public RawConnectionPayload getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static RawConnectionPayload parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static RawConnectionPayload parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static RawConnectionPayload parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    private RawConnectionPayload() {
        this.connectionId_ = 0L;
        this.type_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.memoizedIsInitialized = (byte) -1;
        this.type_ = 0;
        this.data_ = byteString;
    }

    public static RawConnectionPayload parseFrom(InputStream inputStream) throws IOException {
        return (RawConnectionPayload) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static RawConnectionPayload parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RawConnectionPayload) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RawConnectionPayload parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (RawConnectionPayload) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RawConnectionPayload parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RawConnectionPayload) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
