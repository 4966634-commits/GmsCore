package com.oplus.pantaconnect.connection;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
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
import com.oplus.aiunit.vision.dsj;
import com.oplus.pantaconnect.connection.SocketQosResult;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class SocketQosObserverResult extends GeneratedMessageV3 implements SocketQosObserverResultOrBuilder {
    public static final int DEVICEID_FIELD_NUMBER = 1;
    public static final int EVENT_FIELD_NUMBER = 3;
    public static final int SOCKETQOSRESULT_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private volatile Object deviceId_;
    private int event_;
    private byte memoizedIsInitialized;
    private SocketQosResult socketQosResult_;
    private static final SocketQosObserverResult DEFAULT_INSTANCE = new SocketQosObserverResult();
    private static final Parser<SocketQosObserverResult> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SocketQosObserverResultOrBuilder {
        private int bitField0_;
        private Object deviceId_;
        private int event_;
        private SingleFieldBuilderV3<SocketQosResult, SocketQosResult.Builder, SocketQosResultOrBuilder> socketQosResultBuilder_;
        private SocketQosResult socketQosResult_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(SocketQosObserverResult socketQosObserverResult) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                socketQosObserverResult.deviceId_ = this.deviceId_;
            }
            if ((i & 2) != 0) {
                SingleFieldBuilderV3<SocketQosResult, SocketQosResult.Builder, SocketQosResultOrBuilder> singleFieldBuilderV3 = this.socketQosResultBuilder_;
                socketQosObserverResult.socketQosResult_ = singleFieldBuilderV3 == null ? this.socketQosResult_ : (SocketQosResult) singleFieldBuilderV3.build();
            }
            if ((i & 4) != 0) {
                socketQosObserverResult.event_ = this.event_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return dsj.e;
        }

        private SingleFieldBuilderV3<SocketQosResult, SocketQosResult.Builder, SocketQosResultOrBuilder> getSocketQosResultFieldBuilder() {
            if (this.socketQosResultBuilder_ == null) {
                this.socketQosResultBuilder_ = new SingleFieldBuilderV3<>(getSocketQosResult(), getParentForChildren(), isClean());
                this.socketQosResult_ = null;
            }
            return this.socketQosResultBuilder_;
        }

        public Builder clearDeviceId() {
            this.deviceId_ = SocketQosObserverResult.getDefaultInstance().getDeviceId();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearEvent() {
            this.bitField0_ &= -5;
            this.event_ = 0;
            onChanged();
            return this;
        }

        public Builder clearSocketQosResult() {
            this.bitField0_ &= -3;
            this.socketQosResult_ = null;
            SingleFieldBuilderV3<SocketQosResult, SocketQosResult.Builder, SocketQosResultOrBuilder> singleFieldBuilderV3 = this.socketQosResultBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.socketQosResultBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return dsj.e;
        }

        @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
        public String getDeviceId() {
            Object obj = this.deviceId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
        public ByteString getDeviceIdBytes() {
            Object obj = this.deviceId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
        public SocketQosObserverEvent getEvent() {
            SocketQosObserverEvent socketQosObserverEventForNumber = SocketQosObserverEvent.forNumber(this.event_);
            return socketQosObserverEventForNumber == null ? SocketQosObserverEvent.UNRECOGNIZED : socketQosObserverEventForNumber;
        }

        @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
        public int getEventValue() {
            return this.event_;
        }

        @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
        public SocketQosResult getSocketQosResult() {
            SingleFieldBuilderV3<SocketQosResult, SocketQosResult.Builder, SocketQosResultOrBuilder> singleFieldBuilderV3 = this.socketQosResultBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (SocketQosResult) singleFieldBuilderV3.getMessage();
            }
            SocketQosResult socketQosResult = this.socketQosResult_;
            return socketQosResult == null ? SocketQosResult.getDefaultInstance() : socketQosResult;
        }

        public SocketQosResult.Builder getSocketQosResultBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (SocketQosResult.Builder) getSocketQosResultFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
        public SocketQosResultOrBuilder getSocketQosResultOrBuilder() {
            SingleFieldBuilderV3<SocketQosResult, SocketQosResult.Builder, SocketQosResultOrBuilder> singleFieldBuilderV3 = this.socketQosResultBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (SocketQosResultOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            SocketQosResult socketQosResult = this.socketQosResult_;
            return socketQosResult == null ? SocketQosResult.getDefaultInstance() : socketQosResult;
        }

        @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
        public boolean hasSocketQosResult() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return dsj.f.ensureFieldAccessorsInitialized(SocketQosObserverResult.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeSocketQosResult(SocketQosResult socketQosResult) {
            SocketQosResult socketQosResult2;
            SingleFieldBuilderV3<SocketQosResult, SocketQosResult.Builder, SocketQosResultOrBuilder> singleFieldBuilderV3 = this.socketQosResultBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(socketQosResult);
            } else if ((this.bitField0_ & 2) == 0 || (socketQosResult2 = this.socketQosResult_) == null || socketQosResult2 == SocketQosResult.getDefaultInstance()) {
                this.socketQosResult_ = socketQosResult;
            } else {
                getSocketQosResultBuilder().mergeFrom(socketQosResult);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDeviceId(String str) {
            str.getClass();
            this.deviceId_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setDeviceIdBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceId_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setEvent(SocketQosObserverEvent socketQosObserverEvent) {
            socketQosObserverEvent.getClass();
            this.bitField0_ |= 4;
            this.event_ = socketQosObserverEvent.getNumber();
            onChanged();
            return this;
        }

        public Builder setEventValue(int i) {
            this.event_ = i;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setSocketQosResult(SocketQosResult socketQosResult) {
            SingleFieldBuilderV3<SocketQosResult, SocketQosResult.Builder, SocketQosResultOrBuilder> singleFieldBuilderV3 = this.socketQosResultBuilder_;
            if (singleFieldBuilderV3 == null) {
                socketQosResult.getClass();
                this.socketQosResult_ = socketQosResult;
            } else {
                singleFieldBuilderV3.setMessage(socketQosResult);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.deviceId_ = "";
            this.event_ = 0;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public SocketQosObserverResult build() {
            SocketQosObserverResult socketQosObserverResultBuildPartial = buildPartial();
            if (socketQosObserverResultBuildPartial.isInitialized()) {
                return socketQosObserverResultBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) socketQosObserverResultBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public SocketQosObserverResult buildPartial() {
            SocketQosObserverResult socketQosObserverResult = new SocketQosObserverResult(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(socketQosObserverResult);
            }
            onBuilt();
            return socketQosObserverResult;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public SocketQosObserverResult getDefaultInstanceForType() {
            return SocketQosObserverResult.getDefaultInstance();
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
            this.deviceId_ = "";
            this.socketQosResult_ = null;
            SingleFieldBuilderV3<SocketQosResult, SocketQosResult.Builder, SocketQosResultOrBuilder> singleFieldBuilderV3 = this.socketQosResultBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.socketQosResultBuilder_ = null;
            }
            this.event_ = 0;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.deviceId_ = "";
            this.event_ = 0;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof SocketQosObserverResult) {
                return mergeFrom((SocketQosObserverResult) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setSocketQosResult(SocketQosResult.Builder builder) {
            SingleFieldBuilderV3<SocketQosResult, SocketQosResult.Builder, SocketQosResultOrBuilder> singleFieldBuilderV3 = this.socketQosResultBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.socketQosResult_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder mergeFrom(SocketQosObserverResult socketQosObserverResult) {
            if (socketQosObserverResult == SocketQosObserverResult.getDefaultInstance()) {
                return this;
            }
            if (!socketQosObserverResult.getDeviceId().isEmpty()) {
                this.deviceId_ = socketQosObserverResult.deviceId_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (socketQosObserverResult.hasSocketQosResult()) {
                mergeSocketQosResult(socketQosObserverResult.getSocketQosResult());
            }
            if (socketQosObserverResult.event_ != 0) {
                setEventValue(socketQosObserverResult.getEventValue());
            }
            mergeUnknownFields(socketQosObserverResult.getUnknownFields());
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
                                this.deviceId_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                codedInputStream.readMessage(getSocketQosResultFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 2;
                            } else if (tag != 24) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.event_ = codedInputStream.readEnum();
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

    public class a extends AbstractParser<SocketQosObserverResult> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SocketQosObserverResult parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = SocketQosObserverResult.newBuilder();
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

    public /* synthetic */ SocketQosObserverResult(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static SocketQosObserverResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return dsj.e;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static SocketQosObserverResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SocketQosObserverResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static SocketQosObserverResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<SocketQosObserverResult> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SocketQosObserverResult)) {
            return super.equals(obj);
        }
        SocketQosObserverResult socketQosObserverResult = (SocketQosObserverResult) obj;
        if (getDeviceId().equals(socketQosObserverResult.getDeviceId()) && hasSocketQosResult() == socketQosObserverResult.hasSocketQosResult()) {
            return (!hasSocketQosResult() || getSocketQosResult().equals(socketQosObserverResult.getSocketQosResult())) && this.event_ == socketQosObserverResult.event_ && getUnknownFields().equals(socketQosObserverResult.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
    public String getDeviceId() {
        Object obj = this.deviceId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.deviceId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
    public ByteString getDeviceIdBytes() {
        Object obj = this.deviceId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.deviceId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
    public SocketQosObserverEvent getEvent() {
        SocketQosObserverEvent socketQosObserverEventForNumber = SocketQosObserverEvent.forNumber(this.event_);
        return socketQosObserverEventForNumber == null ? SocketQosObserverEvent.UNRECOGNIZED : socketQosObserverEventForNumber;
    }

    @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
    public int getEventValue() {
        return this.event_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<SocketQosObserverResult> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.deviceId_) ? GeneratedMessageV3.computeStringSize(1, this.deviceId_) : 0;
        if (this.socketQosResult_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, getSocketQosResult());
        }
        if (this.event_ != SocketQosObserverEvent.EVENT_SOCKET_QOS_UNAVAILABLE.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(3, this.event_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
    public SocketQosResult getSocketQosResult() {
        SocketQosResult socketQosResult = this.socketQosResult_;
        return socketQosResult == null ? SocketQosResult.getDefaultInstance() : socketQosResult;
    }

    @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
    public SocketQosResultOrBuilder getSocketQosResultOrBuilder() {
        SocketQosResult socketQosResult = this.socketQosResult_;
        return socketQosResult == null ? SocketQosResult.getDefaultInstance() : socketQosResult;
    }

    @Override // com.oplus.pantaconnect.connection.SocketQosObserverResultOrBuilder
    public boolean hasSocketQosResult() {
        return this.socketQosResult_ != null;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getDeviceId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        if (hasSocketQosResult()) {
            iHashCode = (((iHashCode * 37) + 2) * 53) + getSocketQosResult().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (((((iHashCode * 37) + 3) * 53) + this.event_) * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return dsj.f.ensureFieldAccessorsInitialized(SocketQosObserverResult.class, Builder.class);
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
        return new SocketQosObserverResult();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.deviceId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.deviceId_);
        }
        if (this.socketQosResult_ != null) {
            codedOutputStream.writeMessage(2, getSocketQosResult());
        }
        if (this.event_ != SocketQosObserverEvent.EVENT_SOCKET_QOS_UNAVAILABLE.getNumber()) {
            codedOutputStream.writeEnum(3, this.event_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private SocketQosObserverResult(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.deviceId_ = "";
        this.event_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(SocketQosObserverResult socketQosObserverResult) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(socketQosObserverResult);
    }

    public static SocketQosObserverResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static SocketQosObserverResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SocketQosObserverResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SocketQosObserverResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public SocketQosObserverResult getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static SocketQosObserverResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static SocketQosObserverResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    private SocketQosObserverResult() {
        this.deviceId_ = "";
        this.event_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.deviceId_ = "";
        this.event_ = 0;
    }

    public static SocketQosObserverResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static SocketQosObserverResult parseFrom(InputStream inputStream) throws IOException {
        return (SocketQosObserverResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static SocketQosObserverResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SocketQosObserverResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static SocketQosObserverResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (SocketQosObserverResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static SocketQosObserverResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (SocketQosObserverResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
