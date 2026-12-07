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
public final class ConnectionHoldingParams extends GeneratedMessageV3 implements ConnectionHoldingParamsOrBuilder {
    public static final int CONNECTTYPE_FIELD_NUMBER = 2;
    public static final int DEVICEID_FIELD_NUMBER = 1;
    public static final int ISFORCEDHOLDING_FIELD_NUMBER = 3;
    public static final int PID_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int connectType_;
    private volatile Object deviceId_;
    private boolean isForcedHolding_;
    private byte memoizedIsInitialized;
    private int pid_;
    private static final ConnectionHoldingParams DEFAULT_INSTANCE = new ConnectionHoldingParams();
    private static final Parser<ConnectionHoldingParams> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ConnectionHoldingParamsOrBuilder {
        private int bitField0_;
        private int connectType_;
        private Object deviceId_;
        private boolean isForcedHolding_;
        private int pid_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(ConnectionHoldingParams connectionHoldingParams) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                connectionHoldingParams.deviceId_ = this.deviceId_;
            }
            if ((i & 2) != 0) {
                connectionHoldingParams.connectType_ = this.connectType_;
            }
            if ((i & 4) != 0) {
                connectionHoldingParams.isForcedHolding_ = this.isForcedHolding_;
            }
            if ((i & 8) != 0) {
                connectionHoldingParams.pid_ = this.pid_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return wy3.u;
        }

        public Builder clearConnectType() {
            this.bitField0_ &= -3;
            this.connectType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDeviceId() {
            this.deviceId_ = ConnectionHoldingParams.getDefaultInstance().getDeviceId();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearIsForcedHolding() {
            this.bitField0_ &= -5;
            this.isForcedHolding_ = false;
            onChanged();
            return this;
        }

        public Builder clearPid() {
            this.bitField0_ &= -9;
            this.pid_ = 0;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.connection.ConnectionHoldingParamsOrBuilder
        public int getConnectType() {
            return this.connectType_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return wy3.u;
        }

        @Override // com.oplus.pantaconnect.connection.ConnectionHoldingParamsOrBuilder
        public String getDeviceId() {
            Object obj = this.deviceId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.ConnectionHoldingParamsOrBuilder
        public ByteString getDeviceIdBytes() {
            Object obj = this.deviceId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.ConnectionHoldingParamsOrBuilder
        public boolean getIsForcedHolding() {
            return this.isForcedHolding_;
        }

        @Override // com.oplus.pantaconnect.connection.ConnectionHoldingParamsOrBuilder
        public int getPid() {
            return this.pid_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return wy3.v.ensureFieldAccessorsInitialized(ConnectionHoldingParams.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setConnectType(int i) {
            this.connectType_ = i;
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

        public Builder setIsForcedHolding(boolean z) {
            this.isForcedHolding_ = z;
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

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.deviceId_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ConnectionHoldingParams build() {
            ConnectionHoldingParams connectionHoldingParamsBuildPartial = buildPartial();
            if (connectionHoldingParamsBuildPartial.isInitialized()) {
                return connectionHoldingParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) connectionHoldingParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ConnectionHoldingParams buildPartial() {
            ConnectionHoldingParams connectionHoldingParams = new ConnectionHoldingParams(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(connectionHoldingParams);
            }
            onBuilt();
            return connectionHoldingParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public ConnectionHoldingParams getDefaultInstanceForType() {
            return ConnectionHoldingParams.getDefaultInstance();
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
            this.deviceId_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.deviceId_ = "";
            this.connectType_ = 0;
            this.isForcedHolding_ = false;
            this.pid_ = 0;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof ConnectionHoldingParams) {
                return mergeFrom((ConnectionHoldingParams) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(ConnectionHoldingParams connectionHoldingParams) {
            if (connectionHoldingParams == ConnectionHoldingParams.getDefaultInstance()) {
                return this;
            }
            if (!connectionHoldingParams.getDeviceId().isEmpty()) {
                this.deviceId_ = connectionHoldingParams.deviceId_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (connectionHoldingParams.getConnectType() != 0) {
                setConnectType(connectionHoldingParams.getConnectType());
            }
            if (connectionHoldingParams.getIsForcedHolding()) {
                setIsForcedHolding(connectionHoldingParams.getIsForcedHolding());
            }
            if (connectionHoldingParams.getPid() != 0) {
                setPid(connectionHoldingParams.getPid());
            }
            mergeUnknownFields(connectionHoldingParams.getUnknownFields());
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
                            } else if (tag == 16) {
                                this.connectType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 2;
                            } else if (tag == 24) {
                                this.isForcedHolding_ = codedInputStream.readBool();
                                this.bitField0_ |= 4;
                            } else if (tag != 32) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.pid_ = codedInputStream.readInt32();
                                this.bitField0_ |= 8;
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

    public class a extends AbstractParser<ConnectionHoldingParams> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectionHoldingParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = ConnectionHoldingParams.newBuilder();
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

    public /* synthetic */ ConnectionHoldingParams(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static ConnectionHoldingParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return wy3.u;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ConnectionHoldingParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ConnectionHoldingParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ConnectionHoldingParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<ConnectionHoldingParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionHoldingParams)) {
            return super.equals(obj);
        }
        ConnectionHoldingParams connectionHoldingParams = (ConnectionHoldingParams) obj;
        return getDeviceId().equals(connectionHoldingParams.getDeviceId()) && getConnectType() == connectionHoldingParams.getConnectType() && getIsForcedHolding() == connectionHoldingParams.getIsForcedHolding() && getPid() == connectionHoldingParams.getPid() && getUnknownFields().equals(connectionHoldingParams.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.connection.ConnectionHoldingParamsOrBuilder
    public int getConnectType() {
        return this.connectType_;
    }

    @Override // com.oplus.pantaconnect.connection.ConnectionHoldingParamsOrBuilder
    public String getDeviceId() {
        Object obj = this.deviceId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.deviceId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.ConnectionHoldingParamsOrBuilder
    public ByteString getDeviceIdBytes() {
        Object obj = this.deviceId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.deviceId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.ConnectionHoldingParamsOrBuilder
    public boolean getIsForcedHolding() {
        return this.isForcedHolding_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<ConnectionHoldingParams> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.connection.ConnectionHoldingParamsOrBuilder
    public int getPid() {
        return this.pid_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.deviceId_) ? GeneratedMessageV3.computeStringSize(1, this.deviceId_) : 0;
        int i2 = this.connectType_;
        if (i2 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(2, i2);
        }
        boolean z = this.isForcedHolding_;
        if (z) {
            iComputeStringSize += CodedOutputStream.computeBoolSize(3, z);
        }
        int i3 = this.pid_;
        if (i3 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(4, i3);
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
        int iHashCode = getUnknownFields().hashCode() + ((getPid() + ((((Internal.hashBoolean(getIsForcedHolding()) + ((((getConnectType() + ((((getDeviceId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return wy3.v.ensureFieldAccessorsInitialized(ConnectionHoldingParams.class, Builder.class);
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
        return new ConnectionHoldingParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.deviceId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.deviceId_);
        }
        int i = this.connectType_;
        if (i != 0) {
            codedOutputStream.writeInt32(2, i);
        }
        boolean z = this.isForcedHolding_;
        if (z) {
            codedOutputStream.writeBool(3, z);
        }
        int i2 = this.pid_;
        if (i2 != 0) {
            codedOutputStream.writeInt32(4, i2);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private ConnectionHoldingParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.deviceId_ = "";
        this.connectType_ = 0;
        this.isForcedHolding_ = false;
        this.pid_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ConnectionHoldingParams connectionHoldingParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(connectionHoldingParams);
    }

    public static ConnectionHoldingParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ConnectionHoldingParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ConnectionHoldingParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ConnectionHoldingParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public ConnectionHoldingParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static ConnectionHoldingParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ConnectionHoldingParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static ConnectionHoldingParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static ConnectionHoldingParams parseFrom(InputStream inputStream) throws IOException {
        return (ConnectionHoldingParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private ConnectionHoldingParams() {
        this.deviceId_ = "";
        this.connectType_ = 0;
        this.isForcedHolding_ = false;
        this.pid_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.deviceId_ = "";
    }

    public static ConnectionHoldingParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ConnectionHoldingParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ConnectionHoldingParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ConnectionHoldingParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ConnectionHoldingParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ConnectionHoldingParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
