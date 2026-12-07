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
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.LazyStringList;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.aa8;
import com.oplus.pantaconnect.agents.carambola;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes12.dex */
public final class CpDeleteConfig extends GeneratedMessageV3 implements CpDeleteConfigOrBuilder {
    private static final CpDeleteConfig DEFAULT_INSTANCE = new CpDeleteConfig();
    private static final Parser<CpDeleteConfig> PARSER = new a();
    public static final int SELECTION_ARGS_FIELD_NUMBER = 2;
    public static final int SELECTION_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private LazyStringArrayList selectionArgs_;
    private volatile Object selection_;

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CpDeleteConfigOrBuilder {
        private int bitField0_;
        private LazyStringArrayList selectionArgs_;
        private Object selection_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(CpDeleteConfig cpDeleteConfig) {
            int i;
            int i2 = this.bitField0_;
            if ((i2 & 1) != 0) {
                cpDeleteConfig.selection_ = this.selection_;
                i = 1;
            } else {
                i = 0;
            }
            if ((i2 & 2) != 0) {
                this.selectionArgs_.makeImmutable();
                cpDeleteConfig.selectionArgs_ = this.selectionArgs_;
            }
            CpDeleteConfig.access$576(cpDeleteConfig, i);
        }

        private void ensureSelectionArgsIsMutable() {
            if (!this.selectionArgs_.isModifiable()) {
                this.selectionArgs_ = new LazyStringArrayList((LazyStringList) this.selectionArgs_);
            }
            this.bitField0_ |= 2;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.I;
        }

        public Builder addAllSelectionArgs(Iterable<String> iterable) {
            ensureSelectionArgsIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.selectionArgs_);
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder addSelectionArgs(String str) {
            str.getClass();
            ensureSelectionArgsIsMutable();
            this.selectionArgs_.add(str);
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder addSelectionArgsBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureSelectionArgsIsMutable();
            this.selectionArgs_.add(byteString);
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder clearSelection() {
            this.selection_ = CpDeleteConfig.getDefaultInstance().getSelection();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearSelectionArgs() {
            this.selectionArgs_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return aa8.I;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
        public String getSelection() {
            Object obj = this.selection_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.selection_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
        public String getSelectionArgs(int i) {
            return this.selectionArgs_.get(i);
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
        public ByteString getSelectionArgsBytes(int i) {
            return this.selectionArgs_.getByteString(i);
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
        public int getSelectionArgsCount() {
            return this.selectionArgs_.size();
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
        public ByteString getSelectionBytes() {
            Object obj = this.selection_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.selection_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
        public boolean hasSelection() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.J.ensureFieldAccessorsInitialized(CpDeleteConfig.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setSelection(String str) {
            str.getClass();
            this.selection_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setSelectionArgs(int i, String str) {
            str.getClass();
            ensureSelectionArgsIsMutable();
            this.selectionArgs_.set(i, str);
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setSelectionBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.selection_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
        public ProtocolStringList getSelectionArgsList() {
            this.selectionArgs_.makeImmutable();
            return this.selectionArgs_;
        }

        private Builder() {
            this.selection_ = "";
            this.selectionArgs_ = LazyStringArrayList.emptyList();
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CpDeleteConfig build() {
            CpDeleteConfig cpDeleteConfigBuildPartial = buildPartial();
            if (cpDeleteConfigBuildPartial.isInitialized()) {
                return cpDeleteConfigBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) cpDeleteConfigBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CpDeleteConfig buildPartial() {
            CpDeleteConfig cpDeleteConfig = new CpDeleteConfig(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(cpDeleteConfig);
            }
            onBuilt();
            return cpDeleteConfig;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public CpDeleteConfig getDefaultInstanceForType() {
            return CpDeleteConfig.getDefaultInstance();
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
            this.selection_ = "";
            this.selectionArgs_ = LazyStringArrayList.emptyList();
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.selection_ = "";
            this.selectionArgs_ = LazyStringArrayList.emptyList();
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof CpDeleteConfig) {
                return mergeFrom((CpDeleteConfig) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(CpDeleteConfig cpDeleteConfig) {
            if (cpDeleteConfig == CpDeleteConfig.getDefaultInstance()) {
                return this;
            }
            if (cpDeleteConfig.hasSelection()) {
                this.selection_ = cpDeleteConfig.selection_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (!cpDeleteConfig.selectionArgs_.isEmpty()) {
                if (this.selectionArgs_.isEmpty()) {
                    this.selectionArgs_ = cpDeleteConfig.selectionArgs_;
                    this.bitField0_ |= 2;
                } else {
                    ensureSelectionArgsIsMutable();
                    this.selectionArgs_.addAll(cpDeleteConfig.selectionArgs_);
                }
                onChanged();
            }
            mergeUnknownFields(cpDeleteConfig.getUnknownFields());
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
                                this.selection_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            } else if (tag != 18) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                ensureSelectionArgsIsMutable();
                                this.selectionArgs_.add(stringRequireUtf8);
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

    public class a extends AbstractParser<CpDeleteConfig> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CpDeleteConfig parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = CpDeleteConfig.newBuilder();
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

    public /* synthetic */ CpDeleteConfig(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static /* synthetic */ int access$576(CpDeleteConfig cpDeleteConfig, int i) {
        int i2 = i | cpDeleteConfig.bitField0_;
        cpDeleteConfig.bitField0_ = i2;
        return i2;
    }

    public static CpDeleteConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.I;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static CpDeleteConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CpDeleteConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CpDeleteConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<CpDeleteConfig> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CpDeleteConfig)) {
            return super.equals(obj);
        }
        CpDeleteConfig cpDeleteConfig = (CpDeleteConfig) obj;
        if (hasSelection() != cpDeleteConfig.hasSelection()) {
            return false;
        }
        return (!hasSelection() || getSelection().equals(cpDeleteConfig.getSelection())) && getSelectionArgsList().equals(cpDeleteConfig.getSelectionArgsList()) && getUnknownFields().equals(cpDeleteConfig.getUnknownFields());
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<CpDeleteConfig> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
    public String getSelection() {
        Object obj = this.selection_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.selection_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
    public String getSelectionArgs(int i) {
        return this.selectionArgs_.get(i);
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
    public ByteString getSelectionArgsBytes(int i) {
        return this.selectionArgs_.getByteString(i);
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
    public int getSelectionArgsCount() {
        return this.selectionArgs_.size();
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
    public ByteString getSelectionBytes() {
        Object obj = this.selection_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.selection_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = (this.bitField0_ & 1) != 0 ? GeneratedMessageV3.computeStringSize(1, this.selection_) : 0;
        int iComputeStringSizeNoTag = 0;
        for (int i2 = 0; i2 < this.selectionArgs_.size(); i2++) {
            iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.selectionArgs_.getRaw(i2));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + getSelectionArgsList().size() + iComputeStringSize + iComputeStringSizeNoTag;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
    public boolean hasSelection() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasSelection()) {
            iHashCode = carambola.carambola(iHashCode, 37, 1, 53) + getSelection().hashCode();
        }
        if (getSelectionArgsCount() > 0) {
            iHashCode = carambola.carambola(iHashCode, 37, 2, 53) + getSelectionArgsList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.J.ensureFieldAccessorsInitialized(CpDeleteConfig.class, Builder.class);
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
        return new CpDeleteConfig();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.selection_);
        }
        for (int i = 0; i < this.selectionArgs_.size(); i++) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.selectionArgs_.getRaw(i));
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private CpDeleteConfig(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.selection_ = "";
        this.selectionArgs_ = LazyStringArrayList.emptyList();
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(CpDeleteConfig cpDeleteConfig) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(cpDeleteConfig);
    }

    public static CpDeleteConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpDeleteConfigOrBuilder
    public ProtocolStringList getSelectionArgsList() {
        return this.selectionArgs_;
    }

    public static CpDeleteConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpDeleteConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CpDeleteConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public CpDeleteConfig getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static CpDeleteConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static CpDeleteConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    private CpDeleteConfig() {
        this.selection_ = "";
        this.selectionArgs_ = LazyStringArrayList.emptyList();
        this.memoizedIsInitialized = (byte) -1;
        this.selection_ = "";
        this.selectionArgs_ = LazyStringArrayList.emptyList();
    }

    public static CpDeleteConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static CpDeleteConfig parseFrom(InputStream inputStream) throws IOException {
        return (CpDeleteConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static CpDeleteConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpDeleteConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CpDeleteConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CpDeleteConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static CpDeleteConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpDeleteConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
