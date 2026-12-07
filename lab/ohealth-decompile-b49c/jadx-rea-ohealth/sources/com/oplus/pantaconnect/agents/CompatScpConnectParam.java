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
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class CompatScpConnectParam extends GeneratedMessageV3 implements CompatScpConnectParamOrBuilder {
    public static final int ADDRESS_FIELD_NUMBER = 1;
    public static final int AGENTADDRESS_FIELD_NUMBER = 3;
    public static final int CONNECTTYPE_FIELD_NUMBER = 4;
    public static final int DEVICETYPE_FIELD_NUMBER = 2;
    public static final int PORT_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private volatile Object address_;
    private ByteString agentAddress_;
    private int connectType_;
    private int deviceType_;
    private byte memoizedIsInitialized;
    private int port_;
    private static final CompatScpConnectParam DEFAULT_INSTANCE = new CompatScpConnectParam();
    private static final Parser<CompatScpConnectParam> PARSER = new AbstractParser<CompatScpConnectParam>() { // from class: com.oplus.pantaconnect.agents.CompatScpConnectParam.1
        @Override // com.google.protobuf.Parser
        public CompatScpConnectParam parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = CompatScpConnectParam.newBuilder();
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

    public static CompatScpConnectParam getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_CompatScpConnectParam_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static CompatScpConnectParam parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CompatScpConnectParam) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CompatScpConnectParam parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<CompatScpConnectParam> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CompatScpConnectParam)) {
            return super.equals(obj);
        }
        CompatScpConnectParam compatScpConnectParam = (CompatScpConnectParam) obj;
        return getAddress().equals(compatScpConnectParam.getAddress()) && getDeviceType() == compatScpConnectParam.getDeviceType() && getAgentAddress().equals(compatScpConnectParam.getAgentAddress()) && this.connectType_ == compatScpConnectParam.connectType_ && getPort() == compatScpConnectParam.getPort() && getUnknownFields().equals(compatScpConnectParam.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
    public String getAddress() {
        Object obj = this.address_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.address_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
    public ByteString getAddressBytes() {
        Object obj = this.address_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.address_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
    public ByteString getAgentAddress() {
        return this.agentAddress_;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
    public ConnectType getConnectType() {
        ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectType_);
        return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
    public int getConnectTypeValue() {
        return this.connectType_;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
    public int getDeviceType() {
        return this.deviceType_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<CompatScpConnectParam> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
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
        if (!this.agentAddress_.isEmpty()) {
            iComputeStringSize += CodedOutputStream.computeBytesSize(3, this.agentAddress_);
        }
        if (this.connectType_ != ConnectType.GATT.getNumber()) {
            iComputeStringSize += CodedOutputStream.computeEnumSize(4, this.connectType_);
        }
        int i3 = this.port_;
        if (i3 != 0) {
            iComputeStringSize += CodedOutputStream.computeInt32Size(5, i3);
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
        int iHashCode = getUnknownFields().hashCode() + ((getPort() + cherry.carambola((((getAgentAddress().hashCode() + ((((getDeviceType() + ((((getAddress().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 37) + 4) * 53, this.connectType_, 37, 5, 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_CompatScpConnectParam_fieldAccessorTable.ensureFieldAccessorsInitialized(CompatScpConnectParam.class, Builder.class);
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
        return new CompatScpConnectParam();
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
        if (!this.agentAddress_.isEmpty()) {
            codedOutputStream.writeBytes(3, this.agentAddress_);
        }
        if (this.connectType_ != ConnectType.GATT.getNumber()) {
            codedOutputStream.writeEnum(4, this.connectType_);
        }
        int i2 = this.port_;
        if (i2 != 0) {
            codedOutputStream.writeInt32(5, i2);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CompatScpConnectParamOrBuilder {
        private Object address_;
        private ByteString agentAddress_;
        private int bitField0_;
        private int connectType_;
        private int deviceType_;
        private int port_;

        private void buildPartial0(CompatScpConnectParam compatScpConnectParam) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                compatScpConnectParam.address_ = this.address_;
            }
            if ((i & 2) != 0) {
                compatScpConnectParam.deviceType_ = this.deviceType_;
            }
            if ((i & 4) != 0) {
                compatScpConnectParam.agentAddress_ = this.agentAddress_;
            }
            if ((i & 8) != 0) {
                compatScpConnectParam.connectType_ = this.connectType_;
            }
            if ((i & 16) != 0) {
                compatScpConnectParam.port_ = this.port_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_CompatScpConnectParam_descriptor;
        }

        public Builder clearAddress() {
            this.address_ = CompatScpConnectParam.getDefaultInstance().getAddress();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearAgentAddress() {
            this.bitField0_ &= -5;
            this.agentAddress_ = CompatScpConnectParam.getDefaultInstance().getAgentAddress();
            onChanged();
            return this;
        }

        public Builder clearConnectType() {
            this.bitField0_ &= -9;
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
            this.bitField0_ &= -17;
            this.port_ = 0;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
        public String getAddress() {
            Object obj = this.address_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.address_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
        public ByteString getAddressBytes() {
            Object obj = this.address_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.address_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
        public ByteString getAgentAddress() {
            return this.agentAddress_;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
        public ConnectType getConnectType() {
            ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectType_);
            return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
        public int getConnectTypeValue() {
            return this.connectType_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_CompatScpConnectParam_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // com.oplus.pantaconnect.agents.CompatScpConnectParamOrBuilder
        public int getPort() {
            return this.port_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_CompatScpConnectParam_fieldAccessorTable.ensureFieldAccessorsInitialized(CompatScpConnectParam.class, Builder.class);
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

        public Builder setAgentAddress(ByteString byteString) {
            byteString.getClass();
            this.agentAddress_ = byteString;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setConnectType(ConnectType connectType) {
            connectType.getClass();
            this.bitField0_ |= 8;
            this.connectType_ = connectType.getNumber();
            onChanged();
            return this;
        }

        public Builder setConnectTypeValue(int i) {
            this.connectType_ = i;
            this.bitField0_ |= 8;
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
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        private Builder() {
            this.address_ = "";
            this.agentAddress_ = ByteString.EMPTY;
            this.connectType_ = 0;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CompatScpConnectParam build() {
            CompatScpConnectParam compatScpConnectParamBuildPartial = buildPartial();
            if (compatScpConnectParamBuildPartial.isInitialized()) {
                return compatScpConnectParamBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) compatScpConnectParamBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CompatScpConnectParam buildPartial() {
            CompatScpConnectParam compatScpConnectParam = new CompatScpConnectParam(this);
            if (this.bitField0_ != 0) {
                buildPartial0(compatScpConnectParam);
            }
            onBuilt();
            return compatScpConnectParam;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public CompatScpConnectParam getDefaultInstanceForType() {
            return CompatScpConnectParam.getDefaultInstance();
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
            this.agentAddress_ = ByteString.EMPTY;
            this.connectType_ = 0;
            this.port_ = 0;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.address_ = "";
            this.agentAddress_ = ByteString.EMPTY;
            this.connectType_ = 0;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof CompatScpConnectParam) {
                return mergeFrom((CompatScpConnectParam) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(CompatScpConnectParam compatScpConnectParam) {
            if (compatScpConnectParam == CompatScpConnectParam.getDefaultInstance()) {
                return this;
            }
            if (!compatScpConnectParam.getAddress().isEmpty()) {
                this.address_ = compatScpConnectParam.address_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (compatScpConnectParam.getDeviceType() != 0) {
                setDeviceType(compatScpConnectParam.getDeviceType());
            }
            if (compatScpConnectParam.getAgentAddress() != ByteString.EMPTY) {
                setAgentAddress(compatScpConnectParam.getAgentAddress());
            }
            if (compatScpConnectParam.connectType_ != 0) {
                setConnectTypeValue(compatScpConnectParam.getConnectTypeValue());
            }
            if (compatScpConnectParam.getPort() != 0) {
                setPort(compatScpConnectParam.getPort());
            }
            mergeUnknownFields(compatScpConnectParam.getUnknownFields());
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
                            } else if (tag == 26) {
                                this.agentAddress_ = codedInputStream.readBytes();
                                this.bitField0_ |= 4;
                            } else if (tag == 32) {
                                this.connectType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 8;
                            } else if (tag != 40) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.port_ = codedInputStream.readInt32();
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

    private CompatScpConnectParam(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.address_ = "";
        this.deviceType_ = 0;
        this.agentAddress_ = ByteString.EMPTY;
        this.connectType_ = 0;
        this.port_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(CompatScpConnectParam compatScpConnectParam) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(compatScpConnectParam);
    }

    public static CompatScpConnectParam parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static CompatScpConnectParam parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CompatScpConnectParam) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CompatScpConnectParam parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public CompatScpConnectParam getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static CompatScpConnectParam parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static CompatScpConnectParam parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static CompatScpConnectParam parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static CompatScpConnectParam parseFrom(InputStream inputStream) throws IOException {
        return (CompatScpConnectParam) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private CompatScpConnectParam() {
        this.address_ = "";
        this.deviceType_ = 0;
        ByteString byteString = ByteString.EMPTY;
        this.agentAddress_ = byteString;
        this.connectType_ = 0;
        this.port_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.address_ = "";
        this.agentAddress_ = byteString;
        this.connectType_ = 0;
    }

    public static CompatScpConnectParam parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CompatScpConnectParam) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CompatScpConnectParam parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CompatScpConnectParam) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static CompatScpConnectParam parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CompatScpConnectParam) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
