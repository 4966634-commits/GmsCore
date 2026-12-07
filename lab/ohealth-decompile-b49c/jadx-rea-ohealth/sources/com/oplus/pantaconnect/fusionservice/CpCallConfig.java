package com.oplus.pantaconnect.fusionservice;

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
import com.oplus.aiunit.vision.aa8;
import com.oplus.pantaconnect.agents.carambola;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class CpCallConfig extends GeneratedMessageV3 implements CpCallConfigOrBuilder {
    public static final int ARG_FIELD_NUMBER = 2;
    public static final int EXTRAS_BUNDLE_BYTES_FIELD_NUMBER = 3;
    public static final int METHOD_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private volatile Object arg_;
    private int bitField0_;
    private ByteString extrasBundleBytes_;
    private byte memoizedIsInitialized;
    private volatile Object method_;
    private static final CpCallConfig DEFAULT_INSTANCE = new CpCallConfig();
    private static final Parser<CpCallConfig> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CpCallConfigOrBuilder {
        private Object arg_;
        private int bitField0_;
        private ByteString extrasBundleBytes_;
        private Object method_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(CpCallConfig cpCallConfig) {
            int i;
            int i2 = this.bitField0_;
            if ((i2 & 1) != 0) {
                cpCallConfig.method_ = this.method_;
            }
            if ((i2 & 2) != 0) {
                cpCallConfig.arg_ = this.arg_;
                i = 1;
            } else {
                i = 0;
            }
            if ((i2 & 4) != 0) {
                cpCallConfig.extrasBundleBytes_ = this.extrasBundleBytes_;
                i |= 2;
            }
            CpCallConfig.access$676(cpCallConfig, i);
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.K;
        }

        public Builder clearArg() {
            this.arg_ = CpCallConfig.getDefaultInstance().getArg();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearExtrasBundleBytes() {
            this.bitField0_ &= -5;
            this.extrasBundleBytes_ = CpCallConfig.getDefaultInstance().getExtrasBundleBytes();
            onChanged();
            return this;
        }

        public Builder clearMethod() {
            this.method_ = CpCallConfig.getDefaultInstance().getMethod();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
        public String getArg() {
            Object obj = this.arg_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.arg_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
        public ByteString getArgBytes() {
            Object obj = this.arg_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.arg_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return aa8.K;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
        public ByteString getExtrasBundleBytes() {
            return this.extrasBundleBytes_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
        public String getMethod() {
            Object obj = this.method_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.method_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
        public ByteString getMethodBytes() {
            Object obj = this.method_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.method_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
        public boolean hasArg() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
        public boolean hasExtrasBundleBytes() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.L.ensureFieldAccessorsInitialized(CpCallConfig.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setArg(String str) {
            str.getClass();
            this.arg_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setArgBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.arg_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setExtrasBundleBytes(ByteString byteString) {
            byteString.getClass();
            this.extrasBundleBytes_ = byteString;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setMethod(String str) {
            str.getClass();
            this.method_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setMethodBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.method_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.method_ = "";
            this.arg_ = "";
            this.extrasBundleBytes_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CpCallConfig build() {
            CpCallConfig cpCallConfigBuildPartial = buildPartial();
            if (cpCallConfigBuildPartial.isInitialized()) {
                return cpCallConfigBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) cpCallConfigBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CpCallConfig buildPartial() {
            CpCallConfig cpCallConfig = new CpCallConfig(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(cpCallConfig);
            }
            onBuilt();
            return cpCallConfig;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public CpCallConfig getDefaultInstanceForType() {
            return CpCallConfig.getDefaultInstance();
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
            this.method_ = "";
            this.arg_ = "";
            this.extrasBundleBytes_ = ByteString.EMPTY;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.method_ = "";
            this.arg_ = "";
            this.extrasBundleBytes_ = ByteString.EMPTY;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof CpCallConfig) {
                return mergeFrom((CpCallConfig) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(CpCallConfig cpCallConfig) {
            if (cpCallConfig == CpCallConfig.getDefaultInstance()) {
                return this;
            }
            if (!cpCallConfig.getMethod().isEmpty()) {
                this.method_ = cpCallConfig.method_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (cpCallConfig.hasArg()) {
                this.arg_ = cpCallConfig.arg_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (cpCallConfig.hasExtrasBundleBytes()) {
                setExtrasBundleBytes(cpCallConfig.getExtrasBundleBytes());
            }
            mergeUnknownFields(cpCallConfig.getUnknownFields());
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
                                this.method_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                this.arg_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 2;
                            } else if (tag != 26) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.extrasBundleBytes_ = codedInputStream.readBytes();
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

    public class a extends AbstractParser<CpCallConfig> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CpCallConfig parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = CpCallConfig.newBuilder();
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

    public /* synthetic */ CpCallConfig(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static /* synthetic */ int access$676(CpCallConfig cpCallConfig, int i) {
        int i2 = i | cpCallConfig.bitField0_;
        cpCallConfig.bitField0_ = i2;
        return i2;
    }

    public static CpCallConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.K;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static CpCallConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CpCallConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CpCallConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<CpCallConfig> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CpCallConfig)) {
            return super.equals(obj);
        }
        CpCallConfig cpCallConfig = (CpCallConfig) obj;
        if (!getMethod().equals(cpCallConfig.getMethod()) || hasArg() != cpCallConfig.hasArg()) {
            return false;
        }
        if ((!hasArg() || getArg().equals(cpCallConfig.getArg())) && hasExtrasBundleBytes() == cpCallConfig.hasExtrasBundleBytes()) {
            return (!hasExtrasBundleBytes() || getExtrasBundleBytes().equals(cpCallConfig.getExtrasBundleBytes())) && getUnknownFields().equals(cpCallConfig.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
    public String getArg() {
        Object obj = this.arg_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.arg_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
    public ByteString getArgBytes() {
        Object obj = this.arg_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.arg_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
    public ByteString getExtrasBundleBytes() {
        return this.extrasBundleBytes_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
    public String getMethod() {
        Object obj = this.method_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.method_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
    public ByteString getMethodBytes() {
        Object obj = this.method_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.method_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<CpCallConfig> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.method_) ? GeneratedMessageV3.computeStringSize(1, this.method_) : 0;
        if ((1 & this.bitField0_) != 0) {
            iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.arg_);
        }
        if ((this.bitField0_ & 2) != 0) {
            iComputeStringSize += CodedOutputStream.computeBytesSize(3, this.extrasBundleBytes_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
    public boolean hasArg() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpCallConfigOrBuilder
    public boolean hasExtrasBundleBytes() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getMethod().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        if (hasArg()) {
            iHashCode = getArg().hashCode() + carambola.carambola(iHashCode, 37, 2, 53);
        }
        if (hasExtrasBundleBytes()) {
            iHashCode = getExtrasBundleBytes().hashCode() + carambola.carambola(iHashCode, 37, 3, 53);
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.L.ensureFieldAccessorsInitialized(CpCallConfig.class, Builder.class);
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
        return new CpCallConfig();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.method_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.method_);
        }
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.arg_);
        }
        if ((this.bitField0_ & 2) != 0) {
            codedOutputStream.writeBytes(3, this.extrasBundleBytes_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private CpCallConfig(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.method_ = "";
        this.arg_ = "";
        this.extrasBundleBytes_ = ByteString.EMPTY;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(CpCallConfig cpCallConfig) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(cpCallConfig);
    }

    public static CpCallConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static CpCallConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpCallConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CpCallConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public CpCallConfig getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static CpCallConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static CpCallConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static CpCallConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    private CpCallConfig() {
        this.method_ = "";
        this.arg_ = "";
        ByteString byteString = ByteString.EMPTY;
        this.extrasBundleBytes_ = byteString;
        this.memoizedIsInitialized = (byte) -1;
        this.method_ = "";
        this.arg_ = "";
        this.extrasBundleBytes_ = byteString;
    }

    public static CpCallConfig parseFrom(InputStream inputStream) throws IOException {
        return (CpCallConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static CpCallConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpCallConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CpCallConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CpCallConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static CpCallConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpCallConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
