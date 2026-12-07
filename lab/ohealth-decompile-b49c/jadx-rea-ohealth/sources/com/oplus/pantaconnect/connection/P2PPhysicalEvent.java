package com.oplus.pantaconnect.connection;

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
import com.oplus.aiunit.vision.wy3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class P2PPhysicalEvent extends GeneratedMessageV3 implements P2PPhysicalEventOrBuilder {
    public static final int DEVICE_FIELD_NUMBER = 2;
    public static final int EVENTTYPE_FIELD_NUMBER = 1;
    public static final int RESULT_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private ByteString device_;
    private int eventType_;
    private byte memoizedIsInitialized;
    private ByteString result_;
    private static final P2PPhysicalEvent DEFAULT_INSTANCE = new P2PPhysicalEvent();
    private static final Parser<P2PPhysicalEvent> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements P2PPhysicalEventOrBuilder {
        private int bitField0_;
        private ByteString device_;
        private int eventType_;
        private ByteString result_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(P2PPhysicalEvent p2PPhysicalEvent) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                p2PPhysicalEvent.eventType_ = this.eventType_;
            }
            if ((i & 2) != 0) {
                p2PPhysicalEvent.device_ = this.device_;
            }
            if ((i & 4) != 0) {
                p2PPhysicalEvent.result_ = this.result_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return wy3.w;
        }

        public Builder clearDevice() {
            this.bitField0_ &= -3;
            this.device_ = P2PPhysicalEvent.getDefaultInstance().getDevice();
            onChanged();
            return this;
        }

        public Builder clearEventType() {
            this.bitField0_ &= -2;
            this.eventType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearResult() {
            this.bitField0_ &= -5;
            this.result_ = P2PPhysicalEvent.getDefaultInstance().getResult();
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return wy3.w;
        }

        @Override // com.oplus.pantaconnect.connection.P2PPhysicalEventOrBuilder
        public ByteString getDevice() {
            return this.device_;
        }

        @Override // com.oplus.pantaconnect.connection.P2PPhysicalEventOrBuilder
        public int getEventType() {
            return this.eventType_;
        }

        @Override // com.oplus.pantaconnect.connection.P2PPhysicalEventOrBuilder
        public ByteString getResult() {
            return this.result_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return wy3.x.ensureFieldAccessorsInitialized(P2PPhysicalEvent.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setDevice(ByteString byteString) {
            byteString.getClass();
            this.device_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setEventType(int i) {
            this.eventType_ = i;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setResult(ByteString byteString) {
            byteString.getClass();
            this.result_ = byteString;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            ByteString byteString = ByteString.EMPTY;
            this.device_ = byteString;
            this.result_ = byteString;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public P2PPhysicalEvent build() {
            P2PPhysicalEvent p2PPhysicalEventBuildPartial = buildPartial();
            if (p2PPhysicalEventBuildPartial.isInitialized()) {
                return p2PPhysicalEventBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) p2PPhysicalEventBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public P2PPhysicalEvent buildPartial() {
            P2PPhysicalEvent p2PPhysicalEvent = new P2PPhysicalEvent(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(p2PPhysicalEvent);
            }
            onBuilt();
            return p2PPhysicalEvent;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public P2PPhysicalEvent getDefaultInstanceForType() {
            return P2PPhysicalEvent.getDefaultInstance();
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
            this.eventType_ = 0;
            ByteString byteString = ByteString.EMPTY;
            this.device_ = byteString;
            this.result_ = byteString;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            ByteString byteString = ByteString.EMPTY;
            this.device_ = byteString;
            this.result_ = byteString;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof P2PPhysicalEvent) {
                return mergeFrom((P2PPhysicalEvent) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(P2PPhysicalEvent p2PPhysicalEvent) {
            if (p2PPhysicalEvent == P2PPhysicalEvent.getDefaultInstance()) {
                return this;
            }
            if (p2PPhysicalEvent.getEventType() != 0) {
                setEventType(p2PPhysicalEvent.getEventType());
            }
            ByteString device = p2PPhysicalEvent.getDevice();
            ByteString byteString = ByteString.EMPTY;
            if (device != byteString) {
                setDevice(p2PPhysicalEvent.getDevice());
            }
            if (p2PPhysicalEvent.getResult() != byteString) {
                setResult(p2PPhysicalEvent.getResult());
            }
            mergeUnknownFields(p2PPhysicalEvent.getUnknownFields());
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
                                this.eventType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                this.device_ = codedInputStream.readBytes();
                                this.bitField0_ |= 2;
                            } else if (tag != 26) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.result_ = codedInputStream.readBytes();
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

    public class a extends AbstractParser<P2PPhysicalEvent> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public P2PPhysicalEvent parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = P2PPhysicalEvent.newBuilder();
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

    public /* synthetic */ P2PPhysicalEvent(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static P2PPhysicalEvent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return wy3.w;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static P2PPhysicalEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (P2PPhysicalEvent) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static P2PPhysicalEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<P2PPhysicalEvent> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof P2PPhysicalEvent)) {
            return super.equals(obj);
        }
        P2PPhysicalEvent p2PPhysicalEvent = (P2PPhysicalEvent) obj;
        return getEventType() == p2PPhysicalEvent.getEventType() && getDevice().equals(p2PPhysicalEvent.getDevice()) && getResult().equals(p2PPhysicalEvent.getResult()) && getUnknownFields().equals(p2PPhysicalEvent.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.connection.P2PPhysicalEventOrBuilder
    public ByteString getDevice() {
        return this.device_;
    }

    @Override // com.oplus.pantaconnect.connection.P2PPhysicalEventOrBuilder
    public int getEventType() {
        return this.eventType_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<P2PPhysicalEvent> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.connection.P2PPhysicalEventOrBuilder
    public ByteString getResult() {
        return this.result_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int i2 = this.eventType_;
        int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
        if (!this.device_.isEmpty()) {
            iComputeInt32Size += CodedOutputStream.computeBytesSize(2, this.device_);
        }
        if (!this.result_.isEmpty()) {
            iComputeInt32Size += CodedOutputStream.computeBytesSize(3, this.result_);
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
        int iHashCode = getUnknownFields().hashCode() + ((getResult().hashCode() + ((((getDevice().hashCode() + ((((getEventType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return wy3.x.ensureFieldAccessorsInitialized(P2PPhysicalEvent.class, Builder.class);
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
        return new P2PPhysicalEvent();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i = this.eventType_;
        if (i != 0) {
            codedOutputStream.writeInt32(1, i);
        }
        if (!this.device_.isEmpty()) {
            codedOutputStream.writeBytes(2, this.device_);
        }
        if (!this.result_.isEmpty()) {
            codedOutputStream.writeBytes(3, this.result_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private P2PPhysicalEvent(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.eventType_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.device_ = byteString;
        this.result_ = byteString;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(P2PPhysicalEvent p2PPhysicalEvent) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(p2PPhysicalEvent);
    }

    public static P2PPhysicalEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static P2PPhysicalEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (P2PPhysicalEvent) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static P2PPhysicalEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public P2PPhysicalEvent getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static P2PPhysicalEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static P2PPhysicalEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static P2PPhysicalEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    private P2PPhysicalEvent() {
        this.eventType_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.memoizedIsInitialized = (byte) -1;
        this.device_ = byteString;
        this.result_ = byteString;
    }

    public static P2PPhysicalEvent parseFrom(InputStream inputStream) throws IOException {
        return (P2PPhysicalEvent) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static P2PPhysicalEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (P2PPhysicalEvent) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static P2PPhysicalEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (P2PPhysicalEvent) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static P2PPhysicalEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (P2PPhysicalEvent) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
