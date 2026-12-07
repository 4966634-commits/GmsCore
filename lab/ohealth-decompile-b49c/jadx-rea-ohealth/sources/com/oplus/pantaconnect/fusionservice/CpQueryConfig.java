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
public final class CpQueryConfig extends GeneratedMessageV3 implements CpQueryConfigOrBuilder {
    private static final CpQueryConfig DEFAULT_INSTANCE = new CpQueryConfig();
    private static final Parser<CpQueryConfig> PARSER = new a();
    public static final int PROJECTION_FIELD_NUMBER = 1;
    public static final int SELECTION_ARGS_FIELD_NUMBER = 3;
    public static final int SELECTION_FIELD_NUMBER = 2;
    public static final int SORT_ORDER_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private byte memoizedIsInitialized;
    private LazyStringArrayList projection_;
    private LazyStringArrayList selectionArgs_;
    private volatile Object selection_;
    private volatile Object sortOrder_;

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CpQueryConfigOrBuilder {
        private int bitField0_;
        private LazyStringArrayList projection_;
        private LazyStringArrayList selectionArgs_;
        private Object selection_;
        private Object sortOrder_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(CpQueryConfig cpQueryConfig) {
            int i;
            int i2 = this.bitField0_;
            if ((i2 & 1) != 0) {
                this.projection_.makeImmutable();
                cpQueryConfig.projection_ = this.projection_;
            }
            if ((i2 & 2) != 0) {
                cpQueryConfig.selection_ = this.selection_;
                i = 1;
            } else {
                i = 0;
            }
            if ((i2 & 4) != 0) {
                this.selectionArgs_.makeImmutable();
                cpQueryConfig.selectionArgs_ = this.selectionArgs_;
            }
            if ((i2 & 8) != 0) {
                cpQueryConfig.sortOrder_ = this.sortOrder_;
                i |= 2;
            }
            CpQueryConfig.access$776(cpQueryConfig, i);
        }

        private void ensureProjectionIsMutable() {
            if (!this.projection_.isModifiable()) {
                this.projection_ = new LazyStringArrayList((LazyStringList) this.projection_);
            }
            this.bitField0_ |= 1;
        }

        private void ensureSelectionArgsIsMutable() {
            if (!this.selectionArgs_.isModifiable()) {
                this.selectionArgs_ = new LazyStringArrayList((LazyStringList) this.selectionArgs_);
            }
            this.bitField0_ |= 4;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.C;
        }

        public Builder addAllProjection(Iterable<String> iterable) {
            ensureProjectionIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.projection_);
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder addAllSelectionArgs(Iterable<String> iterable) {
            ensureSelectionArgsIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.selectionArgs_);
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder addProjection(String str) {
            str.getClass();
            ensureProjectionIsMutable();
            this.projection_.add(str);
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder addProjectionBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            ensureProjectionIsMutable();
            this.projection_.add(byteString);
            this.bitField0_ |= 1;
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

        public Builder clearProjection() {
            this.projection_ = LazyStringArrayList.emptyList();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearSelection() {
            this.selection_ = CpQueryConfig.getDefaultInstance().getSelection();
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

        public Builder clearSortOrder() {
            this.sortOrder_ = CpQueryConfig.getDefaultInstance().getSortOrder();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return aa8.C;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public String getProjection(int i) {
            return this.projection_.get(i);
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public ByteString getProjectionBytes(int i) {
            return this.projection_.getByteString(i);
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public int getProjectionCount() {
            return this.projection_.size();
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public String getSelection() {
            Object obj = this.selection_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.selection_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public String getSelectionArgs(int i) {
            return this.selectionArgs_.get(i);
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public ByteString getSelectionArgsBytes(int i) {
            return this.selectionArgs_.getByteString(i);
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public int getSelectionArgsCount() {
            return this.selectionArgs_.size();
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public ByteString getSelectionBytes() {
            Object obj = this.selection_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.selection_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public String getSortOrder() {
            Object obj = this.sortOrder_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.sortOrder_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public ByteString getSortOrderBytes() {
            Object obj = this.sortOrder_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.sortOrder_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public boolean hasSelection() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public boolean hasSortOrder() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.D.ensureFieldAccessorsInitialized(CpQueryConfig.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setProjection(int i, String str) {
            str.getClass();
            ensureProjectionIsMutable();
            this.projection_.set(i, str);
            this.bitField0_ |= 1;
            onChanged();
            return this;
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

        public Builder setSortOrder(String str) {
            str.getClass();
            this.sortOrder_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setSortOrderBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.sortOrder_ = byteString;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public ProtocolStringList getProjectionList() {
            this.projection_.makeImmutable();
            return this.projection_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
        public ProtocolStringList getSelectionArgsList() {
            this.selectionArgs_.makeImmutable();
            return this.selectionArgs_;
        }

        private Builder() {
            this.projection_ = LazyStringArrayList.emptyList();
            this.selection_ = "";
            this.selectionArgs_ = LazyStringArrayList.emptyList();
            this.sortOrder_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CpQueryConfig build() {
            CpQueryConfig cpQueryConfigBuildPartial = buildPartial();
            if (cpQueryConfigBuildPartial.isInitialized()) {
                return cpQueryConfigBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) cpQueryConfigBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public CpQueryConfig buildPartial() {
            CpQueryConfig cpQueryConfig = new CpQueryConfig(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(cpQueryConfig);
            }
            onBuilt();
            return cpQueryConfig;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public CpQueryConfig getDefaultInstanceForType() {
            return CpQueryConfig.getDefaultInstance();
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
            this.projection_ = LazyStringArrayList.emptyList();
            this.selection_ = "";
            this.selectionArgs_ = LazyStringArrayList.emptyList();
            this.sortOrder_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof CpQueryConfig) {
                return mergeFrom((CpQueryConfig) message);
            }
            super.mergeFrom(message);
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.projection_ = LazyStringArrayList.emptyList();
            this.selection_ = "";
            this.selectionArgs_ = LazyStringArrayList.emptyList();
            this.sortOrder_ = "";
        }

        public Builder mergeFrom(CpQueryConfig cpQueryConfig) {
            if (cpQueryConfig == CpQueryConfig.getDefaultInstance()) {
                return this;
            }
            if (!cpQueryConfig.projection_.isEmpty()) {
                if (this.projection_.isEmpty()) {
                    this.projection_ = cpQueryConfig.projection_;
                    this.bitField0_ |= 1;
                } else {
                    ensureProjectionIsMutable();
                    this.projection_.addAll(cpQueryConfig.projection_);
                }
                onChanged();
            }
            if (cpQueryConfig.hasSelection()) {
                this.selection_ = cpQueryConfig.selection_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (!cpQueryConfig.selectionArgs_.isEmpty()) {
                if (this.selectionArgs_.isEmpty()) {
                    this.selectionArgs_ = cpQueryConfig.selectionArgs_;
                    this.bitField0_ |= 4;
                } else {
                    ensureSelectionArgsIsMutable();
                    this.selectionArgs_.addAll(cpQueryConfig.selectionArgs_);
                }
                onChanged();
            }
            if (cpQueryConfig.hasSortOrder()) {
                this.sortOrder_ = cpQueryConfig.sortOrder_;
                this.bitField0_ |= 8;
                onChanged();
            }
            mergeUnknownFields(cpQueryConfig.getUnknownFields());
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
                                String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                ensureProjectionIsMutable();
                                this.projection_.add(stringRequireUtf8);
                            } else if (tag == 18) {
                                this.selection_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 2;
                            } else if (tag == 26) {
                                String stringRequireUtf82 = codedInputStream.readStringRequireUtf8();
                                ensureSelectionArgsIsMutable();
                                this.selectionArgs_.add(stringRequireUtf82);
                            } else if (tag != 34) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.sortOrder_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 8;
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

    public class a extends AbstractParser<CpQueryConfig> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CpQueryConfig parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = CpQueryConfig.newBuilder();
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

    public /* synthetic */ CpQueryConfig(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static /* synthetic */ int access$776(CpQueryConfig cpQueryConfig, int i) {
        int i2 = i | cpQueryConfig.bitField0_;
        cpQueryConfig.bitField0_ = i2;
        return i2;
    }

    public static CpQueryConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.C;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static CpQueryConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (CpQueryConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static CpQueryConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<CpQueryConfig> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CpQueryConfig)) {
            return super.equals(obj);
        }
        CpQueryConfig cpQueryConfig = (CpQueryConfig) obj;
        if (!getProjectionList().equals(cpQueryConfig.getProjectionList()) || hasSelection() != cpQueryConfig.hasSelection()) {
            return false;
        }
        if ((!hasSelection() || getSelection().equals(cpQueryConfig.getSelection())) && getSelectionArgsList().equals(cpQueryConfig.getSelectionArgsList()) && hasSortOrder() == cpQueryConfig.hasSortOrder()) {
            return (!hasSortOrder() || getSortOrder().equals(cpQueryConfig.getSortOrder())) && getUnknownFields().equals(cpQueryConfig.getUnknownFields());
        }
        return false;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<CpQueryConfig> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public String getProjection(int i) {
        return this.projection_.get(i);
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public ByteString getProjectionBytes(int i) {
        return this.projection_.getByteString(i);
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public int getProjectionCount() {
        return this.projection_.size();
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public String getSelection() {
        Object obj = this.selection_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.selection_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public String getSelectionArgs(int i) {
        return this.selectionArgs_.get(i);
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public ByteString getSelectionArgsBytes(int i) {
        return this.selectionArgs_.getByteString(i);
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public int getSelectionArgsCount() {
        return this.selectionArgs_.size();
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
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
        int iComputeStringSizeNoTag = 0;
        for (int i2 = 0; i2 < this.projection_.size(); i2++) {
            iComputeStringSizeNoTag += GeneratedMessageV3.computeStringSizeNoTag(this.projection_.getRaw(i2));
        }
        int size = getProjectionList().size() + iComputeStringSizeNoTag;
        if ((this.bitField0_ & 1) != 0) {
            size += GeneratedMessageV3.computeStringSize(2, this.selection_);
        }
        int iComputeStringSizeNoTag2 = 0;
        for (int i3 = 0; i3 < this.selectionArgs_.size(); i3++) {
            iComputeStringSizeNoTag2 += GeneratedMessageV3.computeStringSizeNoTag(this.selectionArgs_.getRaw(i3));
        }
        int size2 = getSelectionArgsList().size() + size + iComputeStringSizeNoTag2;
        if ((this.bitField0_ & 2) != 0) {
            size2 += GeneratedMessageV3.computeStringSize(4, this.sortOrder_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size2;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public String getSortOrder() {
        Object obj = this.sortOrder_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.sortOrder_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public ByteString getSortOrderBytes() {
        Object obj = this.sortOrder_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.sortOrder_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public boolean hasSelection() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public boolean hasSortOrder() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getProjectionCount() > 0) {
            iHashCode = carambola.carambola(iHashCode, 37, 1, 53) + getProjectionList().hashCode();
        }
        if (hasSelection()) {
            iHashCode = carambola.carambola(iHashCode, 37, 2, 53) + getSelection().hashCode();
        }
        if (getSelectionArgsCount() > 0) {
            iHashCode = carambola.carambola(iHashCode, 37, 3, 53) + getSelectionArgsList().hashCode();
        }
        if (hasSortOrder()) {
            iHashCode = carambola.carambola(iHashCode, 37, 4, 53) + getSortOrder().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.D.ensureFieldAccessorsInitialized(CpQueryConfig.class, Builder.class);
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
        return new CpQueryConfig();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        for (int i = 0; i < this.projection_.size(); i++) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.projection_.getRaw(i));
        }
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.selection_);
        }
        for (int i2 = 0; i2 < this.selectionArgs_.size(); i2++) {
            GeneratedMessageV3.writeString(codedOutputStream, 3, this.selectionArgs_.getRaw(i2));
        }
        if ((this.bitField0_ & 2) != 0) {
            GeneratedMessageV3.writeString(codedOutputStream, 4, this.sortOrder_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private CpQueryConfig(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.projection_ = LazyStringArrayList.emptyList();
        this.selection_ = "";
        this.selectionArgs_ = LazyStringArrayList.emptyList();
        this.sortOrder_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(CpQueryConfig cpQueryConfig) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(cpQueryConfig);
    }

    public static CpQueryConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public ProtocolStringList getProjectionList() {
        return this.projection_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.CpQueryConfigOrBuilder
    public ProtocolStringList getSelectionArgsList() {
        return this.selectionArgs_;
    }

    public static CpQueryConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpQueryConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CpQueryConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public CpQueryConfig getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static CpQueryConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static CpQueryConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static CpQueryConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static CpQueryConfig parseFrom(InputStream inputStream) throws IOException {
        return (CpQueryConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    private CpQueryConfig() {
        this.projection_ = LazyStringArrayList.emptyList();
        this.selection_ = "";
        this.selectionArgs_ = LazyStringArrayList.emptyList();
        this.sortOrder_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.projection_ = LazyStringArrayList.emptyList();
        this.selection_ = "";
        this.selectionArgs_ = LazyStringArrayList.emptyList();
        this.sortOrder_ = "";
    }

    public static CpQueryConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpQueryConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static CpQueryConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (CpQueryConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static CpQueryConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (CpQueryConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
