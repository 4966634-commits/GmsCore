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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class InternalConnectAccessoryResult extends GeneratedMessageV3 implements InternalConnectAccessoryResultOrBuilder {
    private static final InternalConnectAccessoryResult DEFAULT_INSTANCE = new InternalConnectAccessoryResult();
    private static final Parser<InternalConnectAccessoryResult> PARSER = new AbstractParser<InternalConnectAccessoryResult>() { // from class: com.oplus.pantaconnect.agents.InternalConnectAccessoryResult.1
        @Override // com.google.protobuf.Parser
        public InternalConnectAccessoryResult parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = InternalConnectAccessoryResult.newBuilder();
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
    public static final int PROTOCOLDEVICEID_FIELD_NUMBER = 2;
    public static final int RESULTCODE_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private ByteString protocolDeviceId_;
    private int resultCode_;

    public static InternalConnectAccessoryResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalConnectAccessoryResult_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static InternalConnectAccessoryResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (InternalConnectAccessoryResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static InternalConnectAccessoryResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<InternalConnectAccessoryResult> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InternalConnectAccessoryResult)) {
            return super.equals(obj);
        }
        InternalConnectAccessoryResult internalConnectAccessoryResult = (InternalConnectAccessoryResult) obj;
        return getResultCode() == internalConnectAccessoryResult.getResultCode() && getProtocolDeviceId().equals(internalConnectAccessoryResult.getProtocolDeviceId()) && getUnknownFields().equals(internalConnectAccessoryResult.getUnknownFields());
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<InternalConnectAccessoryResult> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.agents.InternalConnectAccessoryResultOrBuilder
    public ByteString getProtocolDeviceId() {
        return this.protocolDeviceId_;
    }

    @Override // com.oplus.pantaconnect.agents.InternalConnectAccessoryResultOrBuilder
    public int getResultCode() {
        return this.resultCode_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int i2 = this.resultCode_;
        int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
        if (!this.protocolDeviceId_.isEmpty()) {
            iComputeInt32Size += CodedOutputStream.computeBytesSize(2, this.protocolDeviceId_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeInt32Size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((getProtocolDeviceId().hashCode() + ((((getResultCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalConnectAccessoryResult_fieldAccessorTable.ensureFieldAccessorsInitialized(InternalConnectAccessoryResult.class, Builder.class);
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
        return new InternalConnectAccessoryResult();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i = this.resultCode_;
        if (i != 0) {
            codedOutputStream.writeInt32(1, i);
        }
        if (!this.protocolDeviceId_.isEmpty()) {
            codedOutputStream.writeBytes(2, this.protocolDeviceId_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements InternalConnectAccessoryResultOrBuilder {
        private int bitField0_;
        private ByteString protocolDeviceId_;
        private int resultCode_;

        private void buildPartial0(InternalConnectAccessoryResult internalConnectAccessoryResult) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                internalConnectAccessoryResult.resultCode_ = this.resultCode_;
            }
            if ((i & 2) != 0) {
                internalConnectAccessoryResult.protocolDeviceId_ = this.protocolDeviceId_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalConnectAccessoryResult_descriptor;
        }

        public Builder clearProtocolDeviceId() {
            this.bitField0_ &= -3;
            this.protocolDeviceId_ = InternalConnectAccessoryResult.getDefaultInstance().getProtocolDeviceId();
            onChanged();
            return this;
        }

        public Builder clearResultCode() {
            this.bitField0_ &= -2;
            this.resultCode_ = 0;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalConnectAccessoryResult_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.InternalConnectAccessoryResultOrBuilder
        public ByteString getProtocolDeviceId() {
            return this.protocolDeviceId_;
        }

        @Override // com.oplus.pantaconnect.agents.InternalConnectAccessoryResultOrBuilder
        public int getResultCode() {
            return this.resultCode_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_InternalConnectAccessoryResult_fieldAccessorTable.ensureFieldAccessorsInitialized(InternalConnectAccessoryResult.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setProtocolDeviceId(ByteString byteString) {
            byteString.getClass();
            this.protocolDeviceId_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setResultCode(int i) {
            this.resultCode_ = i;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        private Builder() {
            this.protocolDeviceId_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public InternalConnectAccessoryResult build() {
            InternalConnectAccessoryResult internalConnectAccessoryResultBuildPartial = buildPartial();
            if (internalConnectAccessoryResultBuildPartial.isInitialized()) {
                return internalConnectAccessoryResultBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) internalConnectAccessoryResultBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public InternalConnectAccessoryResult buildPartial() {
            InternalConnectAccessoryResult internalConnectAccessoryResult = new InternalConnectAccessoryResult(this);
            if (this.bitField0_ != 0) {
                buildPartial0(internalConnectAccessoryResult);
            }
            onBuilt();
            return internalConnectAccessoryResult;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public InternalConnectAccessoryResult getDefaultInstanceForType() {
            return InternalConnectAccessoryResult.getDefaultInstance();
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
            this.protocolDeviceId_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.resultCode_ = 0;
            this.protocolDeviceId_ = ByteString.EMPTY;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof InternalConnectAccessoryResult) {
                return mergeFrom((InternalConnectAccessoryResult) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(InternalConnectAccessoryResult internalConnectAccessoryResult) {
            if (internalConnectAccessoryResult == InternalConnectAccessoryResult.getDefaultInstance()) {
                return this;
            }
            if (internalConnectAccessoryResult.getResultCode() != 0) {
                setResultCode(internalConnectAccessoryResult.getResultCode());
            }
            if (internalConnectAccessoryResult.getProtocolDeviceId() != ByteString.EMPTY) {
                setProtocolDeviceId(internalConnectAccessoryResult.getProtocolDeviceId());
            }
            mergeUnknownFields(internalConnectAccessoryResult.getUnknownFields());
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
                                this.resultCode_ = codedInputStream.readInt32();
                                this.bitField0_ |= 1;
                            } else if (tag != 18) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.protocolDeviceId_ = codedInputStream.readBytes();
                                this.bitField0_ |= 2;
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

    private InternalConnectAccessoryResult(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.resultCode_ = 0;
        this.protocolDeviceId_ = ByteString.EMPTY;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(InternalConnectAccessoryResult internalConnectAccessoryResult) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(internalConnectAccessoryResult);
    }

    public static InternalConnectAccessoryResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static InternalConnectAccessoryResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalConnectAccessoryResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InternalConnectAccessoryResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public InternalConnectAccessoryResult getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static InternalConnectAccessoryResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static InternalConnectAccessoryResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    private InternalConnectAccessoryResult() {
        this.resultCode_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.memoizedIsInitialized = (byte) -1;
        this.protocolDeviceId_ = byteString;
    }

    public static InternalConnectAccessoryResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static InternalConnectAccessoryResult parseFrom(InputStream inputStream) throws IOException {
        return (InternalConnectAccessoryResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static InternalConnectAccessoryResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalConnectAccessoryResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static InternalConnectAccessoryResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (InternalConnectAccessoryResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static InternalConnectAccessoryResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (InternalConnectAccessoryResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
