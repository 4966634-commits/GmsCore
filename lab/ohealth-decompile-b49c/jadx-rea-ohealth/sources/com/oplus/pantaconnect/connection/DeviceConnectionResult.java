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
import com.oplus.aiunit.vision.z66;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class DeviceConnectionResult extends GeneratedMessageV3 implements DeviceConnectionResultOrBuilder {
    public static final int ADDRESS_FIELD_NUMBER = 1;
    public static final int CONNECTIONID_FIELD_NUMBER = 3;
    public static final int IP_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private volatile Object address_;
    private long connectionId_;
    private volatile Object ip_;
    private byte memoizedIsInitialized;
    private static final DeviceConnectionResult DEFAULT_INSTANCE = new DeviceConnectionResult();
    private static final Parser<DeviceConnectionResult> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeviceConnectionResultOrBuilder {
        private Object address_;
        private int bitField0_;
        private long connectionId_;
        private Object ip_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(DeviceConnectionResult deviceConnectionResult) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                deviceConnectionResult.address_ = this.address_;
            }
            if ((i & 2) != 0) {
                deviceConnectionResult.ip_ = this.ip_;
            }
            if ((i & 4) != 0) {
                deviceConnectionResult.connectionId_ = this.connectionId_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return z66.a;
        }

        public Builder clearAddress() {
            this.address_ = DeviceConnectionResult.getDefaultInstance().getAddress();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearConnectionId() {
            this.bitField0_ &= -5;
            this.connectionId_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearIp() {
            this.ip_ = DeviceConnectionResult.getDefaultInstance().getIp();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.connection.DeviceConnectionResultOrBuilder
        public String getAddress() {
            Object obj = this.address_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.address_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.DeviceConnectionResultOrBuilder
        public ByteString getAddressBytes() {
            Object obj = this.address_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.address_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.DeviceConnectionResultOrBuilder
        public long getConnectionId() {
            return this.connectionId_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return z66.a;
        }

        @Override // com.oplus.pantaconnect.connection.DeviceConnectionResultOrBuilder
        public String getIp() {
            Object obj = this.ip_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.ip_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.DeviceConnectionResultOrBuilder
        public ByteString getIpBytes() {
            Object obj = this.ip_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.ip_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return z66.b.ensureFieldAccessorsInitialized(DeviceConnectionResult.class, Builder.class);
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

        public Builder setConnectionId(long j) {
            this.connectionId_ = j;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setIp(String str) {
            str.getClass();
            this.ip_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setIpBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.ip_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.address_ = "";
            this.ip_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DeviceConnectionResult build() {
            DeviceConnectionResult deviceConnectionResultBuildPartial = buildPartial();
            if (deviceConnectionResultBuildPartial.isInitialized()) {
                return deviceConnectionResultBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) deviceConnectionResultBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DeviceConnectionResult buildPartial() {
            DeviceConnectionResult deviceConnectionResult = new DeviceConnectionResult(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(deviceConnectionResult);
            }
            onBuilt();
            return deviceConnectionResult;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public DeviceConnectionResult getDefaultInstanceForType() {
            return DeviceConnectionResult.getDefaultInstance();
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
            this.ip_ = "";
            this.connectionId_ = 0L;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.address_ = "";
            this.ip_ = "";
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof DeviceConnectionResult) {
                return mergeFrom((DeviceConnectionResult) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DeviceConnectionResult deviceConnectionResult) {
            if (deviceConnectionResult == DeviceConnectionResult.getDefaultInstance()) {
                return this;
            }
            if (!deviceConnectionResult.getAddress().isEmpty()) {
                this.address_ = deviceConnectionResult.address_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (!deviceConnectionResult.getIp().isEmpty()) {
                this.ip_ = deviceConnectionResult.ip_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (deviceConnectionResult.getConnectionId() != 0) {
                setConnectionId(deviceConnectionResult.getConnectionId());
            }
            mergeUnknownFields(deviceConnectionResult.getUnknownFields());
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
                            } else if (tag == 18) {
                                this.ip_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 2;
                            } else if (tag != 24) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.connectionId_ = codedInputStream.readInt64();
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

    public class a extends AbstractParser<DeviceConnectionResult> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceConnectionResult parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = DeviceConnectionResult.newBuilder();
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

    public /* synthetic */ DeviceConnectionResult(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static DeviceConnectionResult getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return z66.a;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DeviceConnectionResult parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DeviceConnectionResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DeviceConnectionResult parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<DeviceConnectionResult> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DeviceConnectionResult)) {
            return super.equals(obj);
        }
        DeviceConnectionResult deviceConnectionResult = (DeviceConnectionResult) obj;
        return getAddress().equals(deviceConnectionResult.getAddress()) && getIp().equals(deviceConnectionResult.getIp()) && getConnectionId() == deviceConnectionResult.getConnectionId() && getUnknownFields().equals(deviceConnectionResult.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.connection.DeviceConnectionResultOrBuilder
    public String getAddress() {
        Object obj = this.address_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.address_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.DeviceConnectionResultOrBuilder
    public ByteString getAddressBytes() {
        Object obj = this.address_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.address_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.DeviceConnectionResultOrBuilder
    public long getConnectionId() {
        return this.connectionId_;
    }

    @Override // com.oplus.pantaconnect.connection.DeviceConnectionResultOrBuilder
    public String getIp() {
        Object obj = this.ip_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.ip_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.DeviceConnectionResultOrBuilder
    public ByteString getIpBytes() {
        Object obj = this.ip_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.ip_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<DeviceConnectionResult> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.address_) ? GeneratedMessageV3.computeStringSize(1, this.address_) : 0;
        if (!GeneratedMessageV3.isStringEmpty(this.ip_)) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.ip_);
        }
        long j = this.connectionId_;
        if (j != 0) {
            iComputeStringSize += CodedOutputStream.computeInt64Size(3, j);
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
        int iHashCode = getUnknownFields().hashCode() + ((Internal.hashLong(getConnectionId()) + ((((getIp().hashCode() + ((((getAddress().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return z66.b.ensureFieldAccessorsInitialized(DeviceConnectionResult.class, Builder.class);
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
        return new DeviceConnectionResult();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.address_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.address_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.ip_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.ip_);
        }
        long j = this.connectionId_;
        if (j != 0) {
            codedOutputStream.writeInt64(3, j);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private DeviceConnectionResult(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.address_ = "";
        this.ip_ = "";
        this.connectionId_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(DeviceConnectionResult deviceConnectionResult) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(deviceConnectionResult);
    }

    public static DeviceConnectionResult parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DeviceConnectionResult parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceConnectionResult) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DeviceConnectionResult parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public DeviceConnectionResult getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static DeviceConnectionResult parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static DeviceConnectionResult parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static DeviceConnectionResult parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    private DeviceConnectionResult() {
        this.address_ = "";
        this.ip_ = "";
        this.connectionId_ = 0L;
        this.memoizedIsInitialized = (byte) -1;
        this.address_ = "";
        this.ip_ = "";
    }

    public static DeviceConnectionResult parseFrom(InputStream inputStream) throws IOException {
        return (DeviceConnectionResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DeviceConnectionResult parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceConnectionResult) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DeviceConnectionResult parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DeviceConnectionResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DeviceConnectionResult parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DeviceConnectionResult) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
