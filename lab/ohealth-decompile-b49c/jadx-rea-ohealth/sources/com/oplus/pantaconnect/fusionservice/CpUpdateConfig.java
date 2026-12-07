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
public final class CpUpdateConfig extends GeneratedMessageV3 implements CpUpdateConfigOrBuilder {
    private static final CpUpdateConfig DEFAULT_INSTANCE = new CpUpdateConfig();
    private static final Parser<CpUpdateConfig> PARSER = new a();
    public static final int SELECTION_ARGS_FIELD_NUMBER = 3;
    public static final int SELECTION_FIELD_NUMBER = 2;
    public static final int SERIALIZED_CONTENT_VALUES_BYTES_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private LazyStringArrayList selectionArgs_;
    private volatile Object selection_;
    private ByteString serializedContentValuesBytes_;

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CpUpdateConfigOrBuilder {
        private int bitField0_;
        private LazyStringArrayList selectionArgs_;
        private Object selection_;
        private ByteString serializedContentValuesBytes_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(CpUpdateConfig cpUpdateConfig) {
            int i;
            int i2 = this.bitField0_;
            if ((i2 & 1) != 0) {
                cpUpdateConfig.serializedContentValuesBytes_ = this.serializedContentValuesBytes_;
            }
            if ((i2 & 2) != 0) {
                cpUpdateConfig.selection_ = this.selection_;
                i = 1;
            } else {
                i = 0;
            }
            if ((i2 & 4) != 0) {
                this.selectionArgs_.makeImmutable();
                cpUpdateConfig.selectionArgs_ = this.selectionArgs_;
            }
            CpUpdateConfig.access$676(cpUpdateConfig, i);
        }

        private void ensureSelectionArgsIsMutable() {
            if (!this.selectionArgs_.isModifiable()) {
                this.selectionArgs_ = new LazyStringArrayList((LazyStringList) this.selectionArgs_);
            }
            this.bitField0_ |= 4;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.G;
        }

        public Builder addAllSelectionArgs(Iterable<String> iterable) {
            ensureSelectionArgsIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.selectionArgs_);
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder addSelectionArgs(String str) {
            str.getClass();
            ensureSelectionArgsIsMutable();
            this.selectionArgs_.add(str);
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder addSelectionArgsBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureSelectionArgsIsMutable();
            this.selectionArgs_.add(byteString);
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder clearSelection() {
            this.selection_ = CpUpdateConfig.getDefaultInstance().getSelection();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearSelectionArgs() {
            this.selectionArgs_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearSerializedContentValuesBytes() {
            this.bitField0_ &= -2;
            this.serializedContentValuesBytes_ = CpUpdateConfig.getDefaultInstance().getSerializedContentValuesBytes();
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return aa8.G;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
        public String getSelection() {
            Object obj = this.selection_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.selection_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
        public String getSelectionArgs(int i) {
            return this.selectionArgs_.get(i);
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
        public ByteString getSelectionArgsBytes(int i) {
            return this.selectionArgs_.getByteString(i);
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
        public int getSelectionArgsCount() {
            return this.selectionArgs_.size();
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
        public ByteString getSelectionBytes() {
            Object obj = this.selection_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.selection_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
        public ByteString getSerializedContentValuesBytes() {
            return this.serializedContentValuesBytes_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
        public boolean hasSelection() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.H.ensureFieldAccessorsInitialized(CpUpdateConfig.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setSelection(String str) {
            str.getClass();
            this.selection_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setSelectionArgs(int i, String str) {
            str.getClass();
            ensureSelectionArgsIsMutable();
            this.selectionArgs_.set(i, str);
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setSelectionBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.selection_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setSerializedContentValuesBytes(ByteString byteString) {
            byteString.getClass();
            this.serializedContentValuesBytes_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
        public ProtocolStringList getSelectionArgsList() {
            this.selectionArgs_.makeImmutable();
            return this.selectionArgs_;
        }

        private Builder() {
            this.serializedContentValuesBytes_ = ByteString.EMPTY;
            this.selection_ = "";
            this.selectionArgs_ = LazyStringArrayList.emptyList();
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CpUpdateConfig build() {
            CpUpdateConfig cpUpdateConfigBuildPartial = buildPartial();
            if (cpUpdateConfigBuildPartial.isInitialized()) {
                return cpUpdateConfigBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) cpUpdateConfigBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CpUpdateConfig buildPartial() {
            CpUpdateConfig cpUpdateConfig = new CpUpdateConfig(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(cpUpdateConfig);
            }
            onBuilt();
            return cpUpdateConfig;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public CpUpdateConfig getDefaultInstanceForType() {
            return CpUpdateConfig.getDefaultInstance();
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
            this.serializedContentValuesBytes_ = ByteString.EMPTY;
            this.selection_ = "";
            this.selectionArgs_ = LazyStringArrayList.emptyList();
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.serializedContentValuesBytes_ = ByteString.EMPTY;
            this.selection_ = "";
            this.selectionArgs_ = LazyStringArrayList.emptyList();
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof CpUpdateConfig) {
                return mergeFrom((CpUpdateConfig) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(CpUpdateConfig cpUpdateConfig) {
            if (cpUpdateConfig == CpUpdateConfig.getDefaultInstance()) {
                return this;
            }
            if (cpUpdateConfig.getSerializedContentValuesBytes() != ByteString.EMPTY) {
                setSerializedContentValuesBytes(cpUpdateConfig.getSerializedContentValuesBytes());
            }
            if (cpUpdateConfig.hasSelection()) {
                this.selection_ = cpUpdateConfig.selection_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (!cpUpdateConfig.selectionArgs_.isEmpty()) {
                if (this.selectionArgs_.isEmpty()) {
                    this.selectionArgs_ = cpUpdateConfig.selectionArgs_;
                    this.bitField0_ |= 4;
                } else {
                    ensureSelectionArgsIsMutable();
                    this.selectionArgs_.addAll(cpUpdateConfig.selectionArgs_);
                }
                onChanged();
            }
            mergeUnknownFields(cpUpdateConfig.getUnknownFields());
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
                                this.serializedContentValuesBytes_ = codedInputStream.readBytes();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                this.selection_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 2;
                            } else if (tag != 26) {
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

    public class a extends AbstractParser<CpUpdateConfig> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CpUpdateConfig parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = CpUpdateConfig.newBuilder();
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

    public /* synthetic */ CpUpdateConfig(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static /* synthetic */ int access$676(CpUpdateConfig cpUpdateConfig, int i) {
        int i2 = i | cpUpdateConfig.bitField0_;
        cpUpdateConfig.bitField0_ = i2;
        return i2;
    }

    public static CpUpdateConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.G;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static CpUpdateConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CpUpdateConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CpUpdateConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<CpUpdateConfig> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CpUpdateConfig)) {
            return super.equals(obj);
        }
        CpUpdateConfig cpUpdateConfig = (CpUpdateConfig) obj;
        if (getSerializedContentValuesBytes().equals(cpUpdateConfig.getSerializedContentValuesBytes()) && hasSelection() == cpUpdateConfig.hasSelection()) {
            return (!hasSelection() || getSelection().equals(cpUpdateConfig.getSelection())) && getSelectionArgsList().equals(cpUpdateConfig.getSelectionArgsList()) && getUnknownFields().equals(cpUpdateConfig.getUnknownFields());
        }
        return false;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<CpUpdateConfig> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
    public String getSelection() {
        Object obj = this.selection_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.selection_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
    public String getSelectionArgs(int i) {
        return this.selectionArgs_.get(i);
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
    public ByteString getSelectionArgsBytes(int i) {
        return this.selectionArgs_.getByteString(i);
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
    public int getSelectionArgsCount() {
        return this.selectionArgs_.size();
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
    public ByteString getSelectionBytes() {
        Object obj = this.selection_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.selection_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
    public ByteString getSerializedContentValuesBytes() {
        return this.serializedContentValuesBytes_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeBytesSize = !this.serializedContentValuesBytes_.isEmpty() ? CodedOutputStream.computeBytesSize(1, this.serializedContentValuesBytes_) : 0;
        if ((1 & this.bitField0_) != 0) {
            iComputeBytesSize += GeneratedMessageV3.computeStringSize(2, this.selection_);
        }
        int iComputeStringSizeNoTag = 0;
        for (int i2 = 0; i2 < this.selectionArgs_.size(); i2++) {
            iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.selectionArgs_.getRaw(i2));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + getSelectionArgsList().size() + iComputeBytesSize + iComputeStringSizeNoTag;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
    public boolean hasSelection() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getSerializedContentValuesBytes().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        if (hasSelection()) {
            iHashCode = getSelection().hashCode() + carambola.carambola(iHashCode, 37, 2, 53);
        }
        if (getSelectionArgsCount() > 0) {
            iHashCode = getSelectionArgsList().hashCode() + carambola.carambola(iHashCode, 37, 3, 53);
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.H.ensureFieldAccessorsInitialized(CpUpdateConfig.class, Builder.class);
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
        return new CpUpdateConfig();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!this.serializedContentValuesBytes_.isEmpty()) {
            codedOutputStream.writeBytes(1, this.serializedContentValuesBytes_);
        }
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.selection_);
        }
        for (int i = 0; i < this.selectionArgs_.size(); i++) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.selectionArgs_.getRaw(i));
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private CpUpdateConfig(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.serializedContentValuesBytes_ = ByteString.EMPTY;
        this.selection_ = "";
        this.selectionArgs_ = LazyStringArrayList.emptyList();
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(CpUpdateConfig cpUpdateConfig) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(cpUpdateConfig);
    }

    public static CpUpdateConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpUpdateConfigOrBuilder
    public ProtocolStringList getSelectionArgsList() {
        return this.selectionArgs_;
    }

    public static CpUpdateConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpUpdateConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CpUpdateConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public CpUpdateConfig getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static CpUpdateConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static CpUpdateConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static CpUpdateConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    private CpUpdateConfig() {
        ByteString byteString = ByteString.EMPTY;
        this.serializedContentValuesBytes_ = byteString;
        this.selection_ = "";
        this.selectionArgs_ = LazyStringArrayList.emptyList();
        this.memoizedIsInitialized = (byte) -1;
        this.serializedContentValuesBytes_ = byteString;
        this.selection_ = "";
        this.selectionArgs_ = LazyStringArrayList.emptyList();
    }

    public static CpUpdateConfig parseFrom(InputStream inputStream) throws IOException {
        return (CpUpdateConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static CpUpdateConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpUpdateConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CpUpdateConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CpUpdateConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static CpUpdateConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpUpdateConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
