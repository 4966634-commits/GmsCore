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
public final class GetModelIdResUriParams extends GeneratedMessageV3 implements GetModelIdResUriParamsOrBuilder {
    public static final int DEVICETYPE_FIELD_NUMBER = 1;
    public static final int MODELID_FIELD_NUMBER = 2;
    public static final int PACKAGENAME_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private int deviceType_;
    private byte memoizedIsInitialized;
    private volatile Object modelId_;
    private volatile Object packageName_;
    private static final GetModelIdResUriParams DEFAULT_INSTANCE = new GetModelIdResUriParams();
    private static final Parser<GetModelIdResUriParams> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements GetModelIdResUriParamsOrBuilder {
        private int bitField0_;
        private int deviceType_;
        private Object modelId_;
        private Object packageName_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(GetModelIdResUriParams getModelIdResUriParams) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                getModelIdResUriParams.deviceType_ = this.deviceType_;
            }
            if ((i & 2) != 0) {
                getModelIdResUriParams.modelId_ = this.modelId_;
            }
            if ((i & 4) != 0) {
                getModelIdResUriParams.packageName_ = this.packageName_;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return wy3.q;
        }

        public Builder clearDeviceType() {
            this.bitField0_ &= -2;
            this.deviceType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearModelId() {
            this.modelId_ = GetModelIdResUriParams.getDefaultInstance().getModelId();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearPackageName() {
            this.packageName_ = GetModelIdResUriParams.getDefaultInstance().getPackageName();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return wy3.q;
        }

        @Override // com.oplus.pantaconnect.connection.GetModelIdResUriParamsOrBuilder
        public int getDeviceType() {
            return this.deviceType_;
        }

        @Override // com.oplus.pantaconnect.connection.GetModelIdResUriParamsOrBuilder
        public String getModelId() {
            Object obj = this.modelId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.modelId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.GetModelIdResUriParamsOrBuilder
        public ByteString getModelIdBytes() {
            Object obj = this.modelId_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.modelId_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.GetModelIdResUriParamsOrBuilder
        public String getPackageName() {
            Object obj = this.packageName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.packageName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.connection.GetModelIdResUriParamsOrBuilder
        public ByteString getPackageNameBytes() {
            Object obj = this.packageName_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.packageName_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return wy3.r.ensureFieldAccessorsInitialized(GetModelIdResUriParams.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setDeviceType(int i) {
            this.deviceType_ = i;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setModelId(String str) {
            str.getClass();
            this.modelId_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setModelIdBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.modelId_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setPackageName(String str) {
            str.getClass();
            this.packageName_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setPackageNameBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.packageName_ = byteString;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.modelId_ = "";
            this.packageName_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public GetModelIdResUriParams build() {
            GetModelIdResUriParams getModelIdResUriParamsBuildPartial = buildPartial();
            if (getModelIdResUriParamsBuildPartial.isInitialized()) {
                return getModelIdResUriParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) getModelIdResUriParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public GetModelIdResUriParams buildPartial() {
            GetModelIdResUriParams getModelIdResUriParams = new GetModelIdResUriParams(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(getModelIdResUriParams);
            }
            onBuilt();
            return getModelIdResUriParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public GetModelIdResUriParams getDefaultInstanceForType() {
            return GetModelIdResUriParams.getDefaultInstance();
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
            this.deviceType_ = 0;
            this.modelId_ = "";
            this.packageName_ = "";
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.modelId_ = "";
            this.packageName_ = "";
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof GetModelIdResUriParams) {
                return mergeFrom((GetModelIdResUriParams) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(GetModelIdResUriParams getModelIdResUriParams) {
            if (getModelIdResUriParams == GetModelIdResUriParams.getDefaultInstance()) {
                return this;
            }
            if (getModelIdResUriParams.getDeviceType() != 0) {
                setDeviceType(getModelIdResUriParams.getDeviceType());
            }
            if (!getModelIdResUriParams.getModelId().isEmpty()) {
                this.modelId_ = getModelIdResUriParams.modelId_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (!getModelIdResUriParams.getPackageName().isEmpty()) {
                this.packageName_ = getModelIdResUriParams.packageName_;
                this.bitField0_ |= 4;
                onChanged();
            }
            mergeUnknownFields(getModelIdResUriParams.getUnknownFields());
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
                                this.deviceType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                this.modelId_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 2;
                            } else if (tag != 26) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.packageName_ = codedInputStream.readStringRequireUtf8();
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

    public class a extends AbstractParser<GetModelIdResUriParams> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GetModelIdResUriParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = GetModelIdResUriParams.newBuilder();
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

    public /* synthetic */ GetModelIdResUriParams(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static GetModelIdResUriParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return wy3.q;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static GetModelIdResUriParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GetModelIdResUriParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static GetModelIdResUriParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<GetModelIdResUriParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetModelIdResUriParams)) {
            return super.equals(obj);
        }
        GetModelIdResUriParams getModelIdResUriParams = (GetModelIdResUriParams) obj;
        return getDeviceType() == getModelIdResUriParams.getDeviceType() && getModelId().equals(getModelIdResUriParams.getModelId()) && getPackageName().equals(getModelIdResUriParams.getPackageName()) && getUnknownFields().equals(getModelIdResUriParams.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.connection.GetModelIdResUriParamsOrBuilder
    public int getDeviceType() {
        return this.deviceType_;
    }

    @Override // com.oplus.pantaconnect.connection.GetModelIdResUriParamsOrBuilder
    public String getModelId() {
        Object obj = this.modelId_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.modelId_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.GetModelIdResUriParamsOrBuilder
    public ByteString getModelIdBytes() {
        Object obj = this.modelId_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.modelId_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.GetModelIdResUriParamsOrBuilder
    public String getPackageName() {
        Object obj = this.packageName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.packageName_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.connection.GetModelIdResUriParamsOrBuilder
    public ByteString getPackageNameBytes() {
        Object obj = this.packageName_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.packageName_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<GetModelIdResUriParams> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int i2 = this.deviceType_;
        int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
        if (!GeneratedMessageV3.isStringEmpty(this.modelId_)) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(2, this.modelId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.packageName_)) {
            iComputeInt32Size += GeneratedMessageV3.computeStringSize(3, this.packageName_);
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
        int iHashCode = getUnknownFields().hashCode() + ((getPackageName().hashCode() + ((((getModelId().hashCode() + ((((getDeviceType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53)) * 37) + 2) * 53)) * 37) + 3) * 53)) * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return wy3.r.ensureFieldAccessorsInitialized(GetModelIdResUriParams.class, Builder.class);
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
        return new GetModelIdResUriParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i = this.deviceType_;
        if (i != 0) {
            codedOutputStream.writeInt32(1, i);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.modelId_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.modelId_);
        }
        if (!GeneratedMessageV3.isStringEmpty(this.packageName_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.packageName_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private GetModelIdResUriParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.deviceType_ = 0;
        this.modelId_ = "";
        this.packageName_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(GetModelIdResUriParams getModelIdResUriParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(getModelIdResUriParams);
    }

    public static GetModelIdResUriParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static GetModelIdResUriParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GetModelIdResUriParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static GetModelIdResUriParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public GetModelIdResUriParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static GetModelIdResUriParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static GetModelIdResUriParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static GetModelIdResUriParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    private GetModelIdResUriParams() {
        this.deviceType_ = 0;
        this.modelId_ = "";
        this.packageName_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.modelId_ = "";
        this.packageName_ = "";
    }

    public static GetModelIdResUriParams parseFrom(InputStream inputStream) throws IOException {
        return (GetModelIdResUriParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static GetModelIdResUriParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GetModelIdResUriParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static GetModelIdResUriParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (GetModelIdResUriParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static GetModelIdResUriParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GetModelIdResUriParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
