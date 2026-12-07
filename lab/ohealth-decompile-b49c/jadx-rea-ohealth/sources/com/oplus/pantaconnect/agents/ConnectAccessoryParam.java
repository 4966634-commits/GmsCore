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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.pantaconnect.agents.InternalAgentClient;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class ConnectAccessoryParam extends GeneratedMessageV3 implements ConnectAccessoryParamOrBuilder {
    public static final int ADDRESS_FIELD_NUMBER = 5;
    public static final int CLIENT_FIELD_NUMBER = 2;
    public static final int CONNECTTYPE_FIELD_NUMBER = 3;
    public static final int DEVICETYPE_FIELD_NUMBER = 7;
    public static final int IFACCOUNTEQUAL_FIELD_NUMBER = 9;
    public static final int INSECURETYPE_FIELD_NUMBER = 8;
    public static final int KSCALIAS_FIELD_NUMBER = 6;
    public static final int OPENCONNECTIONMODE_FIELD_NUMBER = 1;
    public static final int PEERPROTOCOLDEVICEID_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private volatile Object address_;
    private InternalAgentClient client_;
    private int connectType_;
    private int deviceType_;
    private boolean ifAccountEqual_;
    private int insecureType_;
    private ByteString kscAlias_;
    private byte memoizedIsInitialized;
    private int openConnectionMode_;
    private volatile Object peerProtocolDeviceId_;
    private static final ConnectAccessoryParam DEFAULT_INSTANCE = new ConnectAccessoryParam();
    private static final Parser<ConnectAccessoryParam> PARSER = new AbstractParser<ConnectAccessoryParam>() { // from class: com.oplus.pantaconnect.agents.ConnectAccessoryParam.1
        @Override // com.google.protobuf.Parser
        public ConnectAccessoryParam parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = ConnectAccessoryParam.newBuilder();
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

    public static ConnectAccessoryParam getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_ConnectAccessoryParam_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ConnectAccessoryParam parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ConnectAccessoryParam) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ConnectAccessoryParam parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<ConnectAccessoryParam> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectAccessoryParam)) {
            return super.equals(obj);
        }
        ConnectAccessoryParam connectAccessoryParam = (ConnectAccessoryParam) obj;
        if (this.openConnectionMode_ == connectAccessoryParam.openConnectionMode_ && hasClient() == connectAccessoryParam.hasClient()) {
            return (!hasClient() || getClient().equals(connectAccessoryParam.getClient())) && this.connectType_ == connectAccessoryParam.connectType_ && getPeerProtocolDeviceId().equals(connectAccessoryParam.getPeerProtocolDeviceId()) && getAddress().equals(connectAccessoryParam.getAddress()) && getKscAlias().equals(connectAccessoryParam.getKscAlias()) && getDeviceType() == connectAccessoryParam.getDeviceType() && getInsecureType() == connectAccessoryParam.getInsecureType() && getIfAccountEqual() == connectAccessoryParam.getIfAccountEqual() && getUnknownFields().equals(connectAccessoryParam.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public String getAddress() {
        Object obj = this.address_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.address_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public ByteString getAddressBytes() {
        Object obj = this.address_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.address_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public InternalAgentClient getClient() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public InternalAgentClientOrBuilder getClientOrBuilder() {
        InternalAgentClient internalAgentClient = this.client_;
        return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public ConnectType getConnectType() {
        ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectType_);
        return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public int getConnectTypeValue() {
        return this.connectType_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public int getDeviceType() {
        return this.deviceType_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public boolean getIfAccountEqual() {
        return this.ifAccountEqual_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public int getInsecureType() {
        return this.insecureType_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public ByteString getKscAlias() {
        return this.kscAlias_;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public OpenConnectionMode getOpenConnectionMode() {
        OpenConnectionMode openConnectionModeForNumber = OpenConnectionMode.forNumber(this.openConnectionMode_);
        return openConnectionModeForNumber == null ? OpenConnectionMode.UNRECOGNIZED : openConnectionModeForNumber;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public int getOpenConnectionModeValue() {
        return this.openConnectionMode_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<ConnectAccessoryParam> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public String getPeerProtocolDeviceId() {
        Object obj = this.peerProtocolDeviceId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.peerProtocolDeviceId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public ByteString getPeerProtocolDeviceIdBytes() {
        Object obj = this.peerProtocolDeviceId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.peerProtocolDeviceId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeEnumSize = this.openConnectionMode_ != OpenConnectionMode.CONNECT_AGENT.getNumber() ? CodedOutputStream.computeEnumSize(1, this.openConnectionMode_) : 0;
        if (this.client_ != null) {
            iComputeEnumSize += CodedOutputStream.computeMessageSize(2, getClient());
        }
        if (this.connectType_ != ConnectType.GATT.getNumber()) {
            iComputeEnumSize += CodedOutputStream.computeEnumSize(3, this.connectType_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.peerProtocolDeviceId_)) {
            iComputeEnumSize += GeneratedMessageV3.computeStringSize(4, this.peerProtocolDeviceId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.address_)) {
            iComputeEnumSize += GeneratedMessageV3.computeStringSize(5, this.address_);
        }
        if (!this.kscAlias_.isEmpty()) {
            iComputeEnumSize += CodedOutputStream.computeBytesSize(6, this.kscAlias_);
        }
        int i2 = this.deviceType_;
        if (i2 != 0) {
            iComputeEnumSize += CodedOutputStream.computeInt32Size(7, i2);
        }
        int i3 = this.insecureType_;
        if (i3 != 0) {
            iComputeEnumSize += CodedOutputStream.computeInt32Size(8, i3);
        }
        boolean z = this.ifAccountEqual_;
        if (z) {
            iComputeEnumSize += CodedOutputStream.computeBoolSize(9, z);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeEnumSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
    public boolean hasClient() {
        return this.client_ != null;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53) + this.openConnectionMode_;
        if (hasClient()) {
            iHashCode = carambola.carambola(iHashCode, 37, 2, 53) + getClient().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + ((Internal.hashBoolean(getIfAccountEqual()) + ((((getInsecureType() + ((((getDeviceType() + ((((getKscAlias().hashCode() + ((((getAddress().hashCode() + ((((getPeerProtocolDeviceId().hashCode() + cherry.carambola(carambola.carambola(iHashCode, 37, 3, 53), this.connectType_, 37, 4, 53)) * 37) + 5) * 53)) * 37) + 6) * 53)) * 37) + 7) * 53)) * 37) + 8) * 53)) * 37) + 9) * 53)) * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return CompatScp.internal_static_com_oplus_pantaconnect_agents_ConnectAccessoryParam_fieldAccessorTable.ensureFieldAccessorsInitialized(ConnectAccessoryParam.class, Builder.class);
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
        return new ConnectAccessoryParam();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.openConnectionMode_ != OpenConnectionMode.CONNECT_AGENT.getNumber()) {
            codedOutputStream.writeEnum(1, this.openConnectionMode_);
        }
        if (this.client_ != null) {
            codedOutputStream.writeMessage(2, getClient());
        }
        if (this.connectType_ != ConnectType.GATT.getNumber()) {
            codedOutputStream.writeEnum(3, this.connectType_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.peerProtocolDeviceId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.peerProtocolDeviceId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.address_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 5, this.address_);
        }
        if (!this.kscAlias_.isEmpty()) {
            codedOutputStream.writeBytes(6, this.kscAlias_);
        }
        int i = this.deviceType_;
        if (i != 0) {
            codedOutputStream.writeInt32(7, i);
        }
        int i2 = this.insecureType_;
        if (i2 != 0) {
            codedOutputStream.writeInt32(8, i2);
        }
        boolean z = this.ifAccountEqual_;
        if (z) {
            codedOutputStream.writeBool(9, z);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ConnectAccessoryParamOrBuilder {
        private Object address_;
        private int bitField0_;
        private SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> clientBuilder_;
        private InternalAgentClient client_;
        private int connectType_;
        private int deviceType_;
        private boolean ifAccountEqual_;
        private int insecureType_;
        private ByteString kscAlias_;
        private int openConnectionMode_;
        private Object peerProtocolDeviceId_;

        private void buildPartial0(ConnectAccessoryParam connectAccessoryParam) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                connectAccessoryParam.openConnectionMode_ = this.openConnectionMode_;
            }
            if ((i & 2) != 0) {
                SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
                connectAccessoryParam.client_ = singleFieldBuilderV3 == null ? this.client_ : (InternalAgentClient) singleFieldBuilderV3.build();
            }
            if ((i & 4) != 0) {
                connectAccessoryParam.connectType_ = this.connectType_;
            }
            if ((i & 8) != 0) {
                connectAccessoryParam.peerProtocolDeviceId_ = this.peerProtocolDeviceId_;
            }
            if ((i & 16) != 0) {
                connectAccessoryParam.address_ = this.address_;
            }
            if ((i & 32) != 0) {
                connectAccessoryParam.kscAlias_ = this.kscAlias_;
            }
            if ((i & 64) != 0) {
                connectAccessoryParam.deviceType_ = this.deviceType_;
            }
            if ((i & 128) != 0) {
                connectAccessoryParam.insecureType_ = this.insecureType_;
            }
            if ((i & 256) != 0) {
                connectAccessoryParam.ifAccountEqual_ = this.ifAccountEqual_;
            }
        }

        private SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> getClientFieldBuilder() {
            if (this.clientBuilder_ == null) {
                this.clientBuilder_ = new SingleFieldBuilderV3<>(getClient(), getParentForChildren(), isClean());
                this.client_ = null;
            }
            return this.clientBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_ConnectAccessoryParam_descriptor;
        }

        public Builder clearAddress() {
            this.address_ = ConnectAccessoryParam.getDefaultInstance().getAddress();
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        public Builder clearClient() {
            this.bitField0_ &= -3;
            this.client_ = null;
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.clientBuilder_ = null;
            }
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
            this.bitField0_ &= -65;
            this.deviceType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearIfAccountEqual() {
            this.bitField0_ &= -257;
            this.ifAccountEqual_ = false;
            onChanged();
            return this;
        }

        public Builder clearInsecureType() {
            this.bitField0_ &= -129;
            this.insecureType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearKscAlias() {
            this.bitField0_ &= -33;
            this.kscAlias_ = ConnectAccessoryParam.getDefaultInstance().getKscAlias();
            onChanged();
            return this;
        }

        public Builder clearOpenConnectionMode() {
            this.bitField0_ &= -2;
            this.openConnectionMode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearPeerProtocolDeviceId() {
            this.peerProtocolDeviceId_ = ConnectAccessoryParam.getDefaultInstance().getPeerProtocolDeviceId();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public String getAddress() {
            Object obj = this.address_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.address_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public ByteString getAddressBytes() {
            Object obj = this.address_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.address_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public InternalAgentClient getClient() {
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (InternalAgentClient) singleFieldBuilderV3.getMessage();
            }
            InternalAgentClient internalAgentClient = this.client_;
            return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
        }

        public InternalAgentClient.Builder getClientBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (InternalAgentClient.Builder) getClientFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public InternalAgentClientOrBuilder getClientOrBuilder() {
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (InternalAgentClientOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            InternalAgentClient internalAgentClient = this.client_;
            return internalAgentClient == null ? InternalAgentClient.getDefaultInstance() : internalAgentClient;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public ConnectType getConnectType() {
            ConnectType connectTypeForNumber = ConnectType.forNumber(this.connectType_);
            return connectTypeForNumber == null ? ConnectType.UNRECOGNIZED : connectTypeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public int getConnectTypeValue() {
            return this.connectType_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_ConnectAccessoryParam_descriptor;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public boolean getIfAccountEqual() {
            return this.ifAccountEqual_;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public int getInsecureType() {
            return this.insecureType_;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public ByteString getKscAlias() {
            return this.kscAlias_;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public OpenConnectionMode getOpenConnectionMode() {
            OpenConnectionMode openConnectionModeForNumber = OpenConnectionMode.forNumber(this.openConnectionMode_);
            return openConnectionModeForNumber == null ? OpenConnectionMode.UNRECOGNIZED : openConnectionModeForNumber;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public int getOpenConnectionModeValue() {
            return this.openConnectionMode_;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public String getPeerProtocolDeviceId() {
            Object obj = this.peerProtocolDeviceId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.peerProtocolDeviceId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public ByteString getPeerProtocolDeviceIdBytes() {
            Object obj = this.peerProtocolDeviceId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.peerProtocolDeviceId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.agents.ConnectAccessoryParamOrBuilder
        public boolean hasClient() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return CompatScp.internal_static_com_oplus_pantaconnect_agents_ConnectAccessoryParam_fieldAccessorTable.ensureFieldAccessorsInitialized(ConnectAccessoryParam.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeClient(InternalAgentClient internalAgentClient) {
            InternalAgentClient internalAgentClient2;
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(internalAgentClient);
            } else if ((this.bitField0_ & 2) == 0 || (internalAgentClient2 = this.client_) == null || internalAgentClient2 == InternalAgentClient.getDefaultInstance()) {
                this.client_ = internalAgentClient;
            } else {
                getClientBuilder().mergeFrom(internalAgentClient);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setAddress(String str) {
            str.getClass();
            this.address_ = str;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setAddressBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.address_ = byteString;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setClient(InternalAgentClient internalAgentClient) {
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 == null) {
                internalAgentClient.getClass();
                this.client_ = internalAgentClient;
            } else {
                singleFieldBuilderV3.setMessage(internalAgentClient);
            }
            this.bitField0_ |= 2;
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
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setIfAccountEqual(boolean z) {
            this.ifAccountEqual_ = z;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setInsecureType(int i) {
            this.insecureType_ = i;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setKscAlias(ByteString byteString) {
            byteString.getClass();
            this.kscAlias_ = byteString;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setOpenConnectionMode(OpenConnectionMode openConnectionMode) {
            openConnectionMode.getClass();
            this.bitField0_ |= 1;
            this.openConnectionMode_ = openConnectionMode.getNumber();
            onChanged();
            return this;
        }

        public Builder setOpenConnectionModeValue(int i) {
            this.openConnectionMode_ = i;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPeerProtocolDeviceId(String str) {
            str.getClass();
            this.peerProtocolDeviceId_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setPeerProtocolDeviceIdBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.peerProtocolDeviceId_ = byteString;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        private Builder() {
            this.openConnectionMode_ = 0;
            this.connectType_ = 0;
            this.peerProtocolDeviceId_ = "";
            this.address_ = "";
            this.kscAlias_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ConnectAccessoryParam build() {
            ConnectAccessoryParam connectAccessoryParamBuildPartial = buildPartial();
            if (connectAccessoryParamBuildPartial.isInitialized()) {
                return connectAccessoryParamBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) connectAccessoryParamBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ConnectAccessoryParam buildPartial() {
            ConnectAccessoryParam connectAccessoryParam = new ConnectAccessoryParam(this);
            if (this.bitField0_ != 0) {
                buildPartial0(connectAccessoryParam);
            }
            onBuilt();
            return connectAccessoryParam;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public ConnectAccessoryParam getDefaultInstanceForType() {
            return ConnectAccessoryParam.getDefaultInstance();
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
            this.openConnectionMode_ = 0;
            this.client_ = null;
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.clientBuilder_ = null;
            }
            this.connectType_ = 0;
            this.peerProtocolDeviceId_ = "";
            this.address_ = "";
            this.kscAlias_ = ByteString.EMPTY;
            this.deviceType_ = 0;
            this.insecureType_ = 0;
            this.ifAccountEqual_ = false;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof ConnectAccessoryParam) {
                return mergeFrom((ConnectAccessoryParam) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setClient(InternalAgentClient.Builder builder) {
            SingleFieldBuilderV3<InternalAgentClient, InternalAgentClient.Builder, InternalAgentClientOrBuilder> singleFieldBuilderV3 = this.clientBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.client_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.openConnectionMode_ = 0;
            this.connectType_ = 0;
            this.peerProtocolDeviceId_ = "";
            this.address_ = "";
            this.kscAlias_ = ByteString.EMPTY;
        }

        public Builder mergeFrom(ConnectAccessoryParam connectAccessoryParam) {
            if (connectAccessoryParam == ConnectAccessoryParam.getDefaultInstance()) {
                return this;
            }
            if (connectAccessoryParam.openConnectionMode_ != 0) {
                setOpenConnectionModeValue(connectAccessoryParam.getOpenConnectionModeValue());
            }
            if (connectAccessoryParam.hasClient()) {
                mergeClient(connectAccessoryParam.getClient());
            }
            if (connectAccessoryParam.connectType_ != 0) {
                setConnectTypeValue(connectAccessoryParam.getConnectTypeValue());
            }
            if (!connectAccessoryParam.getPeerProtocolDeviceId().isEmpty()) {
                this.peerProtocolDeviceId_ = connectAccessoryParam.peerProtocolDeviceId_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (!connectAccessoryParam.getAddress().isEmpty()) {
                this.address_ = connectAccessoryParam.address_;
                this.bitField0_ |= 16;
                onChanged();
            }
            if (connectAccessoryParam.getKscAlias() != ByteString.EMPTY) {
                setKscAlias(connectAccessoryParam.getKscAlias());
            }
            if (connectAccessoryParam.getDeviceType() != 0) {
                setDeviceType(connectAccessoryParam.getDeviceType());
            }
            if (connectAccessoryParam.getInsecureType() != 0) {
                setInsecureType(connectAccessoryParam.getInsecureType());
            }
            if (connectAccessoryParam.getIfAccountEqual()) {
                setIfAccountEqual(connectAccessoryParam.getIfAccountEqual());
            }
            mergeUnknownFields(connectAccessoryParam.getUnknownFields());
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
                                this.openConnectionMode_ = codedInputStream.readEnum();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                codedInputStream.readMessage(getClientFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 2;
                            } else if (tag == 24) {
                                this.connectType_ = codedInputStream.readEnum();
                                this.bitField0_ |= 4;
                            } else if (tag == 34) {
                                this.peerProtocolDeviceId_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 8;
                            } else if (tag == 42) {
                                this.address_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 16;
                            } else if (tag == 50) {
                                this.kscAlias_ = codedInputStream.readBytes();
                                this.bitField0_ |= 32;
                            } else if (tag == 56) {
                                this.deviceType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 64;
                            } else if (tag == 64) {
                                this.insecureType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 128;
                            } else if (tag != 72) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.ifAccountEqual_ = codedInputStream.readBool();
                                this.bitField0_ |= 256;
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

    private ConnectAccessoryParam(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.openConnectionMode_ = 0;
        this.connectType_ = 0;
        this.peerProtocolDeviceId_ = "";
        this.address_ = "";
        this.kscAlias_ = ByteString.EMPTY;
        this.deviceType_ = 0;
        this.insecureType_ = 0;
        this.ifAccountEqual_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ConnectAccessoryParam connectAccessoryParam) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(connectAccessoryParam);
    }

    public static ConnectAccessoryParam parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ConnectAccessoryParam parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ConnectAccessoryParam) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ConnectAccessoryParam parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public ConnectAccessoryParam getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
    }

    public static ConnectAccessoryParam parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ConnectAccessoryParam parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent);
    }

    public static ConnectAccessoryParam parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static ConnectAccessoryParam parseFrom(InputStream inputStream) throws IOException {
        return (ConnectAccessoryParam) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ConnectAccessoryParam parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ConnectAccessoryParam) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ConnectAccessoryParam parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ConnectAccessoryParam) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    private ConnectAccessoryParam() {
        this.openConnectionMode_ = 0;
        this.connectType_ = 0;
        this.peerProtocolDeviceId_ = "";
        this.address_ = "";
        ByteString byteString = ByteString.EMPTY;
        this.kscAlias_ = byteString;
        this.deviceType_ = 0;
        this.insecureType_ = 0;
        this.ifAccountEqual_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.openConnectionMode_ = 0;
        this.connectType_ = 0;
        this.peerProtocolDeviceId_ = "";
        this.address_ = "";
        this.kscAlias_ = byteString;
    }

    public static ConnectAccessoryParam parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ConnectAccessoryParam) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
