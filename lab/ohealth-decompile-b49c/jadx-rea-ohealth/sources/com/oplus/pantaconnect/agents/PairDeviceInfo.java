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
public final class PairDeviceInfo extends GeneratedMessageV3 implements PairDeviceInfoOrBuilder {
    public static final int ADDRESS_FIELD_NUMBER = 2;
    public static final int CONNECTORTYPE_FIELD_NUMBER = 3;
    public static final int DEVICETYPE_FIELD_NUMBER = 6;
    public static final int ISSENSELESS_FIELD_NUMBER = 5;
    public static final int KSCALIAS_FIELD_NUMBER = 4;
    public static final int REMOTEDEVICEID_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private volatile Object address_;
    private int connectorType_;
    private int deviceType_;
    private boolean isSenseless_;
    private volatile Object kscAlias_;
    private byte memoizedIsInitialized;
    private ByteString remoteDeviceId_;
    private static final PairDeviceInfo DEFAULT_INSTANCE = new PairDeviceInfo();
    private static final Parser<PairDeviceInfo> PARSER = new AbstractParser<PairDeviceInfo>() { // from class: com.oplus.pantaconnect.agents.PairDeviceInfo.1
        @Override // com.google.protobuf.Parser
        public PairDeviceInfo parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = PairDeviceInfo.newBuilder();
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

    public static PairDeviceInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_PairDeviceInfo_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PairDeviceInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PairDeviceInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PairDeviceInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<PairDeviceInfo> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PairDeviceInfo)) {
            return super.equals(obj);
        }
        PairDeviceInfo pairDeviceInfo = (PairDeviceInfo) obj;
        return getRemoteDeviceId().equals(pairDeviceInfo.getRemoteDeviceId()) && getAddress().equals(pairDeviceInfo.getAddress()) && this.connectorType_ == pairDeviceInfo.connectorType_ && getKscAlias().equals(pairDeviceInfo.getKscAlias()) && getIsSenseless() == pairDeviceInfo.getIsSenseless() && getDeviceType() == pairDeviceInfo.getDeviceType() && getUnknownFields().equals(pairDeviceInfo.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
    public String getAddress() {
        Object obj = this.address_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.address_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
    public ByteString getAddressBytes() {
        Object obj = this.address_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.address_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
    public ConnectType getConnectorType() {
        ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectorType_);
        return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
    public int getConnectorTypeValue() {
        return this.connectorType_;
    }

    @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
    public int getDeviceType() {
        return this.deviceType_;
    }

    @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
    public boolean getIsSenseless() {
        return this.isSenseless_;
    }

    @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
    public String getKscAlias() {
        Object obj = this.kscAlias_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.kscAlias_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
    public ByteString getKscAliasBytes() {
        Object obj = this.kscAlias_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.kscAlias_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<PairDeviceInfo> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
    public ByteString getRemoteDeviceId() {
        return this.remoteDeviceId_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeBytesSize = !this.remoteDeviceId_.isEmpty() ? CodedOutputStream.computeBytesSize(1, this.remoteDeviceId_) : 0;
        if (!GeneratedMessageV3.isStringEmpty(this.address_)) {
            iComputeBytesSize += GeneratedMessageV3.computeStringSize(2, this.address_);
        }
        if (this.connectorType_ != ConnectType.GATT.getNumber()) {
            iComputeBytesSize += CodedOutputStream.computeEnumSize(3, this.connectorType_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.kscAlias_)) {
            iComputeBytesSize += GeneratedMessageV3.computeStringSize(4, this.kscAlias_);
        }
        boolean z = this.isSenseless_;
        if (z) {
            iComputeBytesSize += CodedOutputStream.computeBoolSize(5, z);
        }
        int i2 = this.deviceType_;
        if (i2 != 0) {
            iComputeBytesSize += CodedOutputStream.computeInt32Size(6, i2);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeBytesSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getUnknownFields().hashCode() + ((getDeviceType() + ((((Internal.hashBoolean(getIsSenseless()) + ((((getKscAlias().hashCode() + cherry.carambola((((getAddress().hashCode() + ((((getRemoteDeviceId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53, this.connectorType_, 37, 4, 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_PairDeviceInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(PairDeviceInfo.class, Builder.class);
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
        return new PairDeviceInfo();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.remoteDeviceId_.isEmpty()) {
            codedOutputStream.writeBytes(1, this.remoteDeviceId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.address_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.address_);
        }
        if (this.connectorType_ != ConnectType.GATT.getNumber()) {
            codedOutputStream.writeEnum(3, this.connectorType_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.kscAlias_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.kscAlias_);
        }
        boolean z = this.isSenseless_;
        if (z) {
            codedOutputStream.writeBool(5, z);
        }
        int i = this.deviceType_;
        if (i != 0) {
            codedOutputStream.writeInt32(6, i);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements PairDeviceInfoOrBuilder {
        private Object address_;
        private int bitField0_;
        private int connectorType_;
        private int deviceType_;
        private boolean isSenseless_;
        private Object kscAlias_;
        private ByteString remoteDeviceId_;

        private void buildPartial0(PairDeviceInfo pairDeviceInfo) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                pairDeviceInfo.remoteDeviceId_ = this.remoteDeviceId_;
            }
            if ((i & 2) != 0) {
                pairDeviceInfo.address_ = this.address_;
            }
            if ((i & 4) != 0) {
                pairDeviceInfo.connectorType_ = this.connectorType_;
            }
            if ((i & 8) != 0) {
                pairDeviceInfo.kscAlias_ = this.kscAlias_;
            }
            if ((i & 16) != 0) {
                pairDeviceInfo.isSenseless_ = this.isSenseless_;
            }
            if ((i & 32) != 0) {
                pairDeviceInfo.deviceType_ = this.deviceType_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_PairDeviceInfo_descriptor;
        }

        public Builder clearAddress() {
            this.address_ = PairDeviceInfo.getDefaultInstance().getAddress();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearConnectorType() {
            this.bitField0_ &= -5;
            this.connectorType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearDeviceType() {
            this.bitField0_ &= -33;
            this.deviceType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearIsSenseless() {
            this.bitField0_ &= -17;
            this.isSenseless_ = false;
            onChanged();
            return this;
        }

        public Builder clearKscAlias() {
            this.kscAlias_ = PairDeviceInfo.getDefaultInstance().getKscAlias();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearRemoteDeviceId() {
            this.bitField0_ &= -2;
            this.remoteDeviceId_ = PairDeviceInfo.getDefaultInstance().getRemoteDeviceId();
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
        public String getAddress() {
            Object obj = this.address_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.address_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
        public ByteString getAddressBytes() {
            Object obj = this.address_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.address_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
        public ConnectType getConnectorType() {
            ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectorType_);
            return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
        public int getConnectorTypeValue() {
            return this.connectorType_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_PairDeviceInfo_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
        public boolean getIsSenseless() {
            return this.isSenseless_;
        }

        @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
        public String getKscAlias() {
            Object obj = this.kscAlias_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.kscAlias_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
        public ByteString getKscAliasBytes() {
            Object obj = this.kscAlias_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.kscAlias_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.PairDeviceInfoOrBuilder
        public ByteString getRemoteDeviceId() {
            return this.remoteDeviceId_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_PairDeviceInfo_fieldAccessorTable.ensureFieldAccessorsInitialized(PairDeviceInfo.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setAddress(String str) {
            str.getClass();
            this.address_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setAddressBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.address_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setConnectorType(ConnectType connectType) {
            connectType.getClass();
            this.bitField0_ |= 4;
            this.connectorType_ = connectType.getNumber();
            onChanged();
            return this;
        }

        public Builder setConnectorTypeValue(int i) {
            this.connectorType_ = i;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setDeviceType(int i) {
            this.deviceType_ = i;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setIsSenseless(boolean z) {
            this.isSenseless_ = z;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setKscAlias(String str) {
            str.getClass();
            this.kscAlias_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setKscAliasBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.kscAlias_ = byteString;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setRemoteDeviceId(ByteString byteString) {
            byteString.getClass();
            this.remoteDeviceId_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        private Builder() {
            this.remoteDeviceId_ = ByteString.EMPTY;
            this.address_ = "";
            this.connectorType_ = 0;
            this.kscAlias_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public PairDeviceInfo build() {
            PairDeviceInfo pairDeviceInfoBuildPartial = buildPartial();
            if (pairDeviceInfoBuildPartial.isInitialized()) {
                return pairDeviceInfoBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) pairDeviceInfoBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public PairDeviceInfo buildPartial() {
            PairDeviceInfo pairDeviceInfo = new PairDeviceInfo(this);
            if (this.bitField0_ != 0) {
                buildPartial0(pairDeviceInfo);
            }
            onBuilt();
            return pairDeviceInfo;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public PairDeviceInfo getDefaultInstanceForType() {
            return PairDeviceInfo.getDefaultInstance();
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
            this.remoteDeviceId_ = ByteString.EMPTY;
            this.address_ = "";
            this.connectorType_ = 0;
            this.kscAlias_ = "";
            this.isSenseless_ = false;
            this.deviceType_ = 0;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof PairDeviceInfo) {
                return mergeFrom((PairDeviceInfo) message);
            }
            super.mergeFrom(message);
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.remoteDeviceId_ = ByteString.EMPTY;
            this.address_ = "";
            this.connectorType_ = 0;
            this.kscAlias_ = "";
        }

        public Builder mergeFrom(PairDeviceInfo pairDeviceInfo) {
            if (pairDeviceInfo == PairDeviceInfo.getDefaultInstance()) {
                return this;
            }
            if (pairDeviceInfo.getRemoteDeviceId() != ByteString.EMPTY) {
                setRemoteDeviceId(pairDeviceInfo.getRemoteDeviceId());
            }
            if (!pairDeviceInfo.getAddress().isEmpty()) {
                this.address_ = pairDeviceInfo.address_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (pairDeviceInfo.connectorType_ != 0) {
                setConnectorTypeValue(pairDeviceInfo.getConnectorTypeValue());
            }
            if (!pairDeviceInfo.getKscAlias().isEmpty()) {
                this.kscAlias_ = pairDeviceInfo.kscAlias_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (pairDeviceInfo.getIsSenseless()) {
                setIsSenseless(pairDeviceInfo.getIsSenseless());
            }
            if (pairDeviceInfo.getDeviceType() != 0) {
                setDeviceType(pairDeviceInfo.getDeviceType());
            }
            mergeUnknownFields(pairDeviceInfo.getUnknownFields());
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
                                this.remoteDeviceId_ = codedInputStream.readBytes();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                this.address_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 2;
                            } else if (tag == 24) {
                                this.connectorType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 4;
                            } else if (tag == 34) {
                                this.kscAlias_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 8;
                            } else if (tag == 40) {
                                this.isSenseless_ = codedInputStream.readBool();
                                this.bitField0_ |= 16;
                            } else if (tag != 48) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.deviceType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 32;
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

    private PairDeviceInfo(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.remoteDeviceId_ = ByteString.EMPTY;
        this.address_ = "";
        this.connectorType_ = 0;
        this.kscAlias_ = "";
        this.isSenseless_ = false;
        this.deviceType_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PairDeviceInfo pairDeviceInfo) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(pairDeviceInfo);
    }

    public static PairDeviceInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static PairDeviceInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PairDeviceInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static PairDeviceInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public PairDeviceInfo getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static PairDeviceInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PairDeviceInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static PairDeviceInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static PairDeviceInfo parseFrom(InputStream inputStream) throws IOException {
        return (PairDeviceInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static PairDeviceInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PairDeviceInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    private PairDeviceInfo() {
        ByteString byteString = ByteString.EMPTY;
        this.remoteDeviceId_ = byteString;
        this.address_ = "";
        this.connectorType_ = 0;
        this.kscAlias_ = "";
        this.isSenseless_ = false;
        this.deviceType_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.remoteDeviceId_ = byteString;
        this.address_ = "";
        this.connectorType_ = 0;
        this.kscAlias_ = "";
    }

    public static PairDeviceInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (PairDeviceInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static PairDeviceInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (PairDeviceInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
