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
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.wy3;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class FetchDeviceStatusParams extends GeneratedMessageV3 implements FetchDeviceStatusParamsOrBuilder {
    public static final int DEVICEID_FIELD_NUMBER = 1;
    public static final int FEATUREKEY_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private volatile Object deviceId_;
    private volatile Object featureKey_;
    private byte memoizedIsInitialized;
    private static final FetchDeviceStatusParams DEFAULT_INSTANCE = new FetchDeviceStatusParams();
    private static final Parser<FetchDeviceStatusParams> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements FetchDeviceStatusParamsOrBuilder {
        private int bitField0_;
        private Object deviceId_;
        private Object featureKey_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(FetchDeviceStatusParams fetchDeviceStatusParams) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                fetchDeviceStatusParams.deviceId_ = this.deviceId_;
            }
            if ((i & 2) != 0) {
                fetchDeviceStatusParams.featureKey_ = this.featureKey_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return wy3.A;
        }

        public Builder clearDeviceId() {
            this.deviceId_ = FetchDeviceStatusParams.getDefaultInstance().getDeviceId();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearFeatureKey() {
            this.featureKey_ = FetchDeviceStatusParams.getDefaultInstance().getFeatureKey();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return wy3.A;
        }

        @Override // com.oplus.pantaconnect.connection.FetchDeviceStatusParamsOrBuilder
        public String getDeviceId() {
            Object obj = this.deviceId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.FetchDeviceStatusParamsOrBuilder
        public ByteString getDeviceIdBytes() {
            Object obj = this.deviceId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.FetchDeviceStatusParamsOrBuilder
        public String getFeatureKey() {
            Object obj = this.featureKey_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.featureKey_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.FetchDeviceStatusParamsOrBuilder
        public ByteString getFeatureKeyBytes() {
            Object obj = this.featureKey_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.featureKey_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return wy3.B.ensureFieldAccessorsInitialized(FetchDeviceStatusParams.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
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

        public Builder setFeatureKey(String str) {
            str.getClass();
            this.featureKey_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setFeatureKeyBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.featureKey_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.deviceId_ = "";
            this.featureKey_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public FetchDeviceStatusParams build() {
            FetchDeviceStatusParams fetchDeviceStatusParamsBuildPartial = buildPartial();
            if (fetchDeviceStatusParamsBuildPartial.isInitialized()) {
                return fetchDeviceStatusParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) fetchDeviceStatusParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public FetchDeviceStatusParams buildPartial() {
            FetchDeviceStatusParams fetchDeviceStatusParams = new FetchDeviceStatusParams(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(fetchDeviceStatusParams);
            }
            onBuilt();
            return fetchDeviceStatusParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public FetchDeviceStatusParams getDefaultInstanceForType() {
            return FetchDeviceStatusParams.getDefaultInstance();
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
            this.featureKey_ = "";
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.deviceId_ = "";
            this.featureKey_ = "";
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof FetchDeviceStatusParams) {
                return mergeFrom((FetchDeviceStatusParams) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(FetchDeviceStatusParams fetchDeviceStatusParams) {
            if (fetchDeviceStatusParams == FetchDeviceStatusParams.getDefaultInstance()) {
                return this;
            }
            if (!fetchDeviceStatusParams.getDeviceId().isEmpty()) {
                this.deviceId_ = fetchDeviceStatusParams.deviceId_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (!fetchDeviceStatusParams.getFeatureKey().isEmpty()) {
                this.featureKey_ = fetchDeviceStatusParams.featureKey_;
                this.bitField0_ |= 2;
                onChanged();
            }
            mergeUnknownFields(fetchDeviceStatusParams.getUnknownFields());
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
                            } else if (tag != 18) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.featureKey_ = codedInputStream.readStringRequireUtf8();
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

    public class a extends AbstractParser<FetchDeviceStatusParams> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FetchDeviceStatusParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = FetchDeviceStatusParams.newBuilder();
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

    public /* synthetic */ FetchDeviceStatusParams(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static FetchDeviceStatusParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return wy3.A;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static FetchDeviceStatusParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FetchDeviceStatusParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static FetchDeviceStatusParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<FetchDeviceStatusParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FetchDeviceStatusParams)) {
            return super.equals(obj);
        }
        FetchDeviceStatusParams fetchDeviceStatusParams = (FetchDeviceStatusParams) obj;
        return getDeviceId().equals(fetchDeviceStatusParams.getDeviceId()) && getFeatureKey().equals(fetchDeviceStatusParams.getFeatureKey()) && getUnknownFields().equals(fetchDeviceStatusParams.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.connection.FetchDeviceStatusParamsOrBuilder
    public String getDeviceId() {
        Object obj = this.deviceId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.deviceId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.FetchDeviceStatusParamsOrBuilder
    public ByteString getDeviceIdBytes() {
        Object obj = this.deviceId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.deviceId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.FetchDeviceStatusParamsOrBuilder
    public String getFeatureKey() {
        Object obj = this.featureKey_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.featureKey_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.FetchDeviceStatusParamsOrBuilder
    public ByteString getFeatureKeyBytes() {
        Object obj = this.featureKey_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.featureKey_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<FetchDeviceStatusParams> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.deviceId_) ? GeneratedMessageV3.computeStringSize(1, this.deviceId_) : 0;
        if (!GeneratedMessageV3.isStringEmpty(this.featureKey_)) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.featureKey_);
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
        int iHashCode = getUnknownFields().hashCode() + ((getFeatureKey().hashCode() + ((((getDeviceId().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return wy3.B.ensureFieldAccessorsInitialized(FetchDeviceStatusParams.class, Builder.class);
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
        return new FetchDeviceStatusParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.deviceId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.deviceId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.featureKey_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.featureKey_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private FetchDeviceStatusParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.deviceId_ = "";
        this.featureKey_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(FetchDeviceStatusParams fetchDeviceStatusParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(fetchDeviceStatusParams);
    }

    public static FetchDeviceStatusParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static FetchDeviceStatusParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FetchDeviceStatusParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static FetchDeviceStatusParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public FetchDeviceStatusParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static FetchDeviceStatusParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static FetchDeviceStatusParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    private FetchDeviceStatusParams() {
        this.deviceId_ = "";
        this.featureKey_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.deviceId_ = "";
        this.featureKey_ = "";
    }

    public static FetchDeviceStatusParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static FetchDeviceStatusParams parseFrom(InputStream inputStream) throws IOException {
        return (FetchDeviceStatusParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static FetchDeviceStatusParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FetchDeviceStatusParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static FetchDeviceStatusParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FetchDeviceStatusParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static FetchDeviceStatusParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FetchDeviceStatusParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
