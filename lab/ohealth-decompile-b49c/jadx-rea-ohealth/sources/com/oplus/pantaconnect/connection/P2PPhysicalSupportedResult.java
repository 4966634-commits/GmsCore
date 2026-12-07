package com.oplus.pantaconnect.connection;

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
import com.oplus.aiunit.vision.wy3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class P2PPhysicalSupportedResult extends GeneratedMessageV3 implements P2PPhysicalSupportedResultOrBuilder {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final P2PPhysicalSupportedResult DEFAULT_INSTANCE = new P2PPhysicalSupportedResult();
    private static final Parser<P2PPhysicalSupportedResult> PARSER = new a();
    public static final int STATE_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int code_;
    private byte memoizedIsInitialized;
    private boolean state_;

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements P2PPhysicalSupportedResultOrBuilder {
        private int bitField0_;
        private int code_;
        private boolean state_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(P2PPhysicalSupportedResult p2PPhysicalSupportedResult) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                p2PPhysicalSupportedResult.code_ = this.code_;
            }
            if ((i & 2) != 0) {
                p2PPhysicalSupportedResult.state_ = this.state_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return wy3.s;
        }

        public Builder clearCode() {
            this.bitField0_ &= -2;
            this.code_ = 0;
            onChanged();
            return this;
        }

        public Builder clearState() {
            this.bitField0_ &= -3;
            this.state_ = false;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.connection.P2PPhysicalSupportedResultOrBuilder
        public int getCode() {
            return this.code_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return wy3.s;
        }

        @Override // com.oplus.pantaconnect.connection.P2PPhysicalSupportedResultOrBuilder
        public boolean getState() {
            return this.state_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return wy3.t.ensureFieldAccessorsInitialized(P2PPhysicalSupportedResult.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setCode(int i) {
            this.code_ = i;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setState(boolean z) {
            this.state_ = z;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public P2PPhysicalSupportedResult build() {
            P2PPhysicalSupportedResult p2PPhysicalSupportedResultBuildPartial = buildPartial();
            if (p2PPhysicalSupportedResultBuildPartial.isInitialized()) {
                return p2PPhysicalSupportedResultBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) p2PPhysicalSupportedResultBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public P2PPhysicalSupportedResult buildPartial() {
            P2PPhysicalSupportedResult p2PPhysicalSupportedResult = new P2PPhysicalSupportedResult(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(p2PPhysicalSupportedResult);
            }
            onBuilt();
            return p2PPhysicalSupportedResult;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public P2PPhysicalSupportedResult getDefaultInstanceForType() {
            return P2PPhysicalSupportedResult.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.code_ = 0;
            this.state_ = false;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof P2PPhysicalSupportedResult) {
                return mergeFrom((P2PPhysicalSupportedResult) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(P2PPhysicalSupportedResult p2PPhysicalSupportedResult) {
            if (p2PPhysicalSupportedResult == P2PPhysicalSupportedResult.getDefaultInstance()) {
                return this;
            }
            if (p2PPhysicalSupportedResult.getCode() != 0) {
                setCode(p2PPhysicalSupportedResult.getCode());
            }
            if (p2PPhysicalSupportedResult.getState()) {
                setState(p2PPhysicalSupportedResult.getState());
            }
            mergeUnknownFields(p2PPhysicalSupportedResult.getUnknownFields());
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
                                this.code_ = codedInputStream.readInt32();
                                this.bitField0_ |= 1;
                            } else if (tag != 16) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.state_ = codedInputStream.readBool();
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

    public class a extends AbstractParser<P2PPhysicalSupportedResult> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public P2PPhysicalSupportedResult parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = P2PPhysicalSupportedResult.newBuilder();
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

    public /* synthetic */ P2PPhysicalSupportedResult(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static P2PPhysicalSupportedResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return wy3.s;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static P2PPhysicalSupportedResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (P2PPhysicalSupportedResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static P2PPhysicalSupportedResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<P2PPhysicalSupportedResult> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof P2PPhysicalSupportedResult)) {
            return super.equals(obj);
        }
        P2PPhysicalSupportedResult p2PPhysicalSupportedResult = (P2PPhysicalSupportedResult) obj;
        return getCode() == p2PPhysicalSupportedResult.getCode() && getState() == p2PPhysicalSupportedResult.getState() && getUnknownFields().equals(p2PPhysicalSupportedResult.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.connection.P2PPhysicalSupportedResultOrBuilder
    public int getCode() {
        return this.code_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<P2PPhysicalSupportedResult> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int i2 = this.code_;
        int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
        boolean z = this.state_;
        if (z) {
            iComputeInt32Size += CodedOutputStream.computeBoolSize(2, z);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeInt32Size;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.connection.P2PPhysicalSupportedResultOrBuilder
    public boolean getState() {
        return this.state_;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((Internal.hashBoolean(getState()) + ((((getCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return wy3.t.ensureFieldAccessorsInitialized(P2PPhysicalSupportedResult.class, Builder.class);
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
        return new P2PPhysicalSupportedResult();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i = this.code_;
        if (i != 0) {
            codedOutputStream.writeInt32(1, i);
        }
        boolean z = this.state_;
        if (z) {
            codedOutputStream.writeBool(2, z);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private P2PPhysicalSupportedResult(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.code_ = 0;
        this.state_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(P2PPhysicalSupportedResult p2PPhysicalSupportedResult) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(p2PPhysicalSupportedResult);
    }

    public static P2PPhysicalSupportedResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static P2PPhysicalSupportedResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (P2PPhysicalSupportedResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static P2PPhysicalSupportedResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public P2PPhysicalSupportedResult getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static P2PPhysicalSupportedResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static P2PPhysicalSupportedResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    private P2PPhysicalSupportedResult() {
        this.code_ = 0;
        this.state_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static P2PPhysicalSupportedResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static P2PPhysicalSupportedResult parseFrom(InputStream inputStream) throws IOException {
        return (P2PPhysicalSupportedResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static P2PPhysicalSupportedResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (P2PPhysicalSupportedResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static P2PPhysicalSupportedResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (P2PPhysicalSupportedResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static P2PPhysicalSupportedResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (P2PPhysicalSupportedResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
