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
public final class RawConnectParams extends GeneratedMessageV3 implements RawConnectParamsOrBuilder {
    public static final int ADDRESS_FIELD_NUMBER = 1;
    public static final int CONNECTTYPE_FIELD_NUMBER = 3;
    public static final int DEVICETYPE_FIELD_NUMBER = 2;
    public static final int PORT_FIELD_NUMBER = 4;
    public static final int TIMEOUT_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private volatile Object address_;
    private int connectType_;
    private int deviceType_;
    private byte memoizedIsInitialized;
    private int port_;
    private long timeout_;
    private static final RawConnectParams DEFAULT_INSTANCE = new RawConnectParams();
    private static final Parser<RawConnectParams> PARSER = new AbstractParser<RawConnectParams>() { // from class: com.oplus.pantaconnect.agents.RawConnectParams.1
        @Override // com.google.protobuf.Parser
        public RawConnectParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = RawConnectParams.newBuilder();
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

    public static RawConnectParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_RawConnectParams_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static RawConnectParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (RawConnectParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static RawConnectParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<RawConnectParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RawConnectParams)) {
            return super.equals(obj);
        }
        RawConnectParams rawConnectParams = (RawConnectParams) obj;
        return getAddress().equals(rawConnectParams.getAddress()) && getDeviceType() == rawConnectParams.getDeviceType() && this.connectType_ == rawConnectParams.connectType_ && getPort() == rawConnectParams.getPort() && getTimeout() == rawConnectParams.getTimeout() && getUnknownFields().equals(rawConnectParams.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
    public String getAddress() {
        Object obj = this.address_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.address_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
    public ByteString getAddressBytes() {
        Object obj = this.address_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.address_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
    public ConnectType getConnectType() {
        ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectType_);
        return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
    public int getConnectTypeValue() {
        return this.connectType_;
    }

    @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
    public int getDeviceType() {
        return this.deviceType_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<RawConnectParams> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
    public int getPort() {
        return this.port_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.address_) ? GeneratedMessageV3.computeStringSize(1, this.address_) : 0;
        int i2 = this.deviceType_;
        if (i2 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(2, i2);
        }
        if (this.connectType_ != ConnectType.GATT.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(3, this.connectType_);
        }
        int i3 = this.port_;
        if (i3 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(4, i3);
        }
        long j = this.timeout_;
        if (j != 0) {
            iComputeStringSize += CodedOutputStream.computeInt64Size(5, j);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
    public long getTimeout() {
        return this.timeout_;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((Internal.hashLong(getTimeout()) + ((((getPort() + cherry.carambola((((getDeviceType() + ((((getAddress().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53, this.connectType_, 37, 4, 53)) * 37) + 5) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_RawConnectParams_fieldAccessorTable.ensureFieldAccessorsInitialized(RawConnectParams.class, Builder.class);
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
        return new RawConnectParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.address_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.address_);
        }
        int i = this.deviceType_;
        if (i != 0) {
            codedOutputStream.writeInt32(2, i);
        }
        if (this.connectType_ != ConnectType.GATT.getNumber()) {
            codedOutputStream.writeEnum(3, this.connectType_);
        }
        int i2 = this.port_;
        if (i2 != 0) {
            codedOutputStream.writeInt32(4, i2);
        }
        long j = this.timeout_;
        if (j != 0) {
            codedOutputStream.writeInt64(5, j);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RawConnectParamsOrBuilder {
        private Object address_;
        private int bitField0_;
        private int connectType_;
        private int deviceType_;
        private int port_;
        private long timeout_;

        private void buildPartial0(RawConnectParams rawConnectParams) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                rawConnectParams.address_ = this.address_;
            }
            if ((i & 2) != 0) {
                rawConnectParams.deviceType_ = this.deviceType_;
            }
            if ((i & 4) != 0) {
                rawConnectParams.connectType_ = this.connectType_;
            }
            if ((i & 8) != 0) {
                rawConnectParams.port_ = this.port_;
            }
            if ((i & 16) != 0) {
                rawConnectParams.timeout_ = this.timeout_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_RawConnectParams_descriptor;
        }

        public Builder clearAddress() {
            this.address_ = RawConnectParams.getDefaultInstance().getAddress();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearConnectType() {
            this.bitField0_ &= -5;
            this.connectType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDeviceType() {
            this.bitField0_ &= -3;
            this.deviceType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearPort() {
            this.bitField0_ &= -9;
            this.port_ = 0;
            onChanged();
            return this;
        }

        public Builder clearTimeout() {
            this.bitField0_ &= -17;
            this.timeout_ = 0L;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
        public String getAddress() {
            Object obj = this.address_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.address_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
        public ByteString getAddressBytes() {
            Object obj = this.address_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.address_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
        public ConnectType getConnectType() {
            ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectType_);
            return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
        public int getConnectTypeValue() {
            return this.connectType_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_RawConnectParams_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
        public int getPort() {
            return this.port_;
        }

        @Override // com.oplus.pantaconnect.agents.RawConnectParamsOrBuilder
        public long getTimeout() {
            return this.timeout_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_RawConnectParams_fieldAccessorTable.ensureFieldAccessorsInitialized(RawConnectParams.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setAddress(String str) {
            str.getClass();
            this.address_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setAddressBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.address_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setConnectType(ConnectType connectType) {
            connectType.getClass();
            this.bitField0_ |= 4;
            this.connectType_ = connectType.getNumber();
            onChanged();
            return this;
        }

        public Builder setConnectTypeValue(int i) {
            this.connectType_ = i;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setDeviceType(int i) {
            this.deviceType_ = i;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setPort(int i) {
            this.port_ = i;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setTimeout(long j) {
            this.timeout_ = j;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        private Builder() {
            this.address_ = "";
            this.connectType_ = 0;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public RawConnectParams build() {
            RawConnectParams rawConnectParamsBuildPartial = buildPartial();
            if (rawConnectParamsBuildPartial.isInitialized()) {
                return rawConnectParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) rawConnectParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public RawConnectParams buildPartial() {
            RawConnectParams rawConnectParams = new RawConnectParams(this);
            if (this.bitField0_ != 0) {
                buildPartial0(rawConnectParams);
            }
            onBuilt();
            return rawConnectParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public RawConnectParams getDefaultInstanceForType() {
            return RawConnectParams.getDefaultInstance();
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
            this.address_ = "";
            this.deviceType_ = 0;
            this.connectType_ = 0;
            this.port_ = 0;
            this.timeout_ = 0L;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.address_ = "";
            this.connectType_ = 0;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof RawConnectParams) {
                return mergeFrom((RawConnectParams) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(RawConnectParams rawConnectParams) {
            if (rawConnectParams == RawConnectParams.getDefaultInstance()) {
                return this;
            }
            if (!rawConnectParams.getAddress().isEmpty()) {
                this.address_ = rawConnectParams.address_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (rawConnectParams.getDeviceType() != 0) {
                setDeviceType(rawConnectParams.getDeviceType());
            }
            if (rawConnectParams.connectType_ != 0) {
                setConnectTypeValue(rawConnectParams.getConnectTypeValue());
            }
            if (rawConnectParams.getPort() != 0) {
                setPort(rawConnectParams.getPort());
            }
            if (rawConnectParams.getTimeout() != 0) {
                setTimeout(rawConnectParams.getTimeout());
            }
            mergeUnknownFields(rawConnectParams.getUnknownFields());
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
                                this.address_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            } else if (tag == 16) {
                                this.deviceType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 2;
                            } else if (tag == 24) {
                                this.connectType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 4;
                            } else if (tag == 32) {
                                this.port_ = codedInputStream.readInt32();
                                this.bitField0_ |= 8;
                            } else if (tag != 40) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.timeout_ = codedInputStream.readInt64();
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

    private RawConnectParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.address_ = "";
        this.deviceType_ = 0;
        this.connectType_ = 0;
        this.port_ = 0;
        this.timeout_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(RawConnectParams rawConnectParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(rawConnectParams);
    }

    public static RawConnectParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static RawConnectParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RawConnectParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RawConnectParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public RawConnectParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static RawConnectParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static RawConnectParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static RawConnectParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static RawConnectParams parseFrom(InputStream inputStream) throws IOException {
        return (RawConnectParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private RawConnectParams() {
        this.address_ = "";
        this.deviceType_ = 0;
        this.connectType_ = 0;
        this.port_ = 0;
        this.timeout_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
        this.address_ = "";
        this.connectType_ = 0;
    }

    public static RawConnectParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RawConnectParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static RawConnectParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (RawConnectParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static RawConnectParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (RawConnectParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
