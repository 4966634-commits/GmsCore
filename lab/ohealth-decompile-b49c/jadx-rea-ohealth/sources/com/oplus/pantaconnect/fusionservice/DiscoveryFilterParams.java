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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class DiscoveryFilterParams extends GeneratedMessageV3 implements DiscoveryFilterParamsOrBuilder {
    public static final int FILTERTYPE_FIELD_NUMBER = 1;
    public static final int LESCANFILTERS_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int filterType_;
    private List<ByteString> leScanFilters_;
    private byte memoizedIsInitialized;
    private static final DiscoveryFilterParams DEFAULT_INSTANCE = new DiscoveryFilterParams();
    private static final Parser<DiscoveryFilterParams> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DiscoveryFilterParamsOrBuilder {
        private int bitField0_;
        private int filterType_;
        private List<ByteString> leScanFilters_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(DiscoveryFilterParams discoveryFilterParams) {
            if ((this.bitField0_ & 1) != 0) {
                discoveryFilterParams.filterType_ = this.filterType_;
            }
        }

        private void buildPartialRepeatedFields(DiscoveryFilterParams discoveryFilterParams) {
            if ((this.bitField0_ & 2) != 0) {
                this.leScanFilters_ = Collections.unmodifiableList(this.leScanFilters_);
                this.bitField0_ &= -3;
            }
            discoveryFilterParams.leScanFilters_ = this.leScanFilters_;
        }

        private void ensureLeScanFiltersIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.leScanFilters_ = new ArrayList(this.leScanFilters_);
                this.bitField0_ |= 2;
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.M;
        }

        public Builder addAllLeScanFilters(Iterable<? extends ByteString> iterable) {
            ensureLeScanFiltersIsMutable();
            AbstractMessageLite.Builder.addAll((Iterable) iterable, (List) this.leScanFilters_);
            onChanged();
            return this;
        }

        public Builder addLeScanFilters(ByteString byteString) {
            byteString.getClass();
            ensureLeScanFiltersIsMutable();
            this.leScanFilters_.add(byteString);
            onChanged();
            return this;
        }

        public Builder clearFilterType() {
            this.bitField0_ &= -2;
            this.filterType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearLeScanFilters() {
            this.leScanFilters_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return aa8.M;
        }

        @Override // com.oplus.pantaconnect.fusionservice.DiscoveryFilterParamsOrBuilder
        public int getFilterType() {
            return this.filterType_;
        }

        @Override // com.oplus.pantaconnect.fusionservice.DiscoveryFilterParamsOrBuilder
        public ByteString getLeScanFilters(int i) {
            return this.leScanFilters_.get(i);
        }

        @Override // com.oplus.pantaconnect.fusionservice.DiscoveryFilterParamsOrBuilder
        public int getLeScanFiltersCount() {
            return this.leScanFilters_.size();
        }

        @Override // com.oplus.pantaconnect.fusionservice.DiscoveryFilterParamsOrBuilder
        public List<ByteString> getLeScanFiltersList() {
            return (this.bitField0_ & 2) != 0 ? Collections.unmodifiableList(this.leScanFilters_) : this.leScanFilters_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.N.ensureFieldAccessorsInitialized(DiscoveryFilterParams.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setFilterType(int i) {
            this.filterType_ = i;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setLeScanFilters(int i, ByteString byteString) {
            byteString.getClass();
            ensureLeScanFiltersIsMutable();
            this.leScanFilters_.set(i, byteString);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.leScanFilters_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DiscoveryFilterParams build() {
            DiscoveryFilterParams discoveryFilterParamsBuildPartial = buildPartial();
            if (discoveryFilterParamsBuildPartial.isInitialized()) {
                return discoveryFilterParamsBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) discoveryFilterParamsBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public DiscoveryFilterParams buildPartial() {
            DiscoveryFilterParams discoveryFilterParams = new DiscoveryFilterParams(this, null);
            buildPartialRepeatedFields(discoveryFilterParams);
            if (this.bitField0_ != 0) {
                buildPartial0(discoveryFilterParams);
            }
            onBuilt();
            return discoveryFilterParams;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public DiscoveryFilterParams getDefaultInstanceForType() {
            return DiscoveryFilterParams.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.leScanFilters_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.filterType_ = 0;
            this.leScanFilters_ = Collections.EMPTY_LIST;
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof DiscoveryFilterParams) {
                return mergeFrom((DiscoveryFilterParams) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder mergeFrom(DiscoveryFilterParams discoveryFilterParams) {
            if (discoveryFilterParams == DiscoveryFilterParams.getDefaultInstance()) {
                return this;
            }
            if (discoveryFilterParams.getFilterType() != 0) {
                setFilterType(discoveryFilterParams.getFilterType());
            }
            if (!discoveryFilterParams.leScanFilters_.isEmpty()) {
                if (this.leScanFilters_.isEmpty()) {
                    this.leScanFilters_ = discoveryFilterParams.leScanFilters_;
                    this.bitField0_ &= -3;
                } else {
                    ensureLeScanFiltersIsMutable();
                    this.leScanFilters_.addAll(discoveryFilterParams.leScanFilters_);
                }
                onChanged();
            }
            mergeUnknownFields(discoveryFilterParams.getUnknownFields());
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
                                this.filterType_ = codedInputStream.readInt32();
                                this.bitField0_ |= 1;
                            } else if (tag != 18) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                ByteString bytes = codedInputStream.readBytes();
                                ensureLeScanFiltersIsMutable();
                                this.leScanFilters_.add(bytes);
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

    public class a extends AbstractParser<DiscoveryFilterParams> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DiscoveryFilterParams parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = DiscoveryFilterParams.newBuilder();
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

    public /* synthetic */ DiscoveryFilterParams(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static DiscoveryFilterParams getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.M;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static DiscoveryFilterParams parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (DiscoveryFilterParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static DiscoveryFilterParams parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<DiscoveryFilterParams> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiscoveryFilterParams)) {
            return super.equals(obj);
        }
        DiscoveryFilterParams discoveryFilterParams = (DiscoveryFilterParams) obj;
        return getFilterType() == discoveryFilterParams.getFilterType() && getLeScanFiltersList().equals(discoveryFilterParams.getLeScanFiltersList()) && getUnknownFields().equals(discoveryFilterParams.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.fusionservice.DiscoveryFilterParamsOrBuilder
    public int getFilterType() {
        return this.filterType_;
    }

    @Override // com.oplus.pantaconnect.fusionservice.DiscoveryFilterParamsOrBuilder
    public ByteString getLeScanFilters(int i) {
        return this.leScanFilters_.get(i);
    }

    @Override // com.oplus.pantaconnect.fusionservice.DiscoveryFilterParamsOrBuilder
    public int getLeScanFiltersCount() {
        return this.leScanFilters_.size();
    }

    @Override // com.oplus.pantaconnect.fusionservice.DiscoveryFilterParamsOrBuilder
    public List<ByteString> getLeScanFiltersList() {
        return this.leScanFilters_;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<DiscoveryFilterParams> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int i2 = this.filterType_;
        int iComputeInt32Size = i2 != 0 ? CodedOutputStream.computeInt32Size(1, i2) : 0;
        int iComputeBytesSizeNoTag = 0;
        for (int i3 = 0; i3 < this.leScanFilters_.size(); i3++) {
            iComputeBytesSizeNoTag += CodedOutputStream.computeBytesSizeNoTag(this.leScanFilters_.get(i3));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + getLeScanFiltersList().size() + iComputeInt32Size + iComputeBytesSizeNoTag;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int filterType = getFilterType() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        if (getLeScanFiltersCount() > 0) {
            filterType = getLeScanFiltersList().hashCode() + carambola.carambola(filterType, 37, 2, 53);
        }
        int iHashCode = getUnknownFields().hashCode() + (filterType * 29);
        this.memoizedHashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.N.ensureFieldAccessorsInitialized(DiscoveryFilterParams.class, Builder.class);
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
        return new DiscoveryFilterParams();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        int i = this.filterType_;
        if (i != 0) {
            codedOutputStream.writeInt32(1, i);
        }
        for (int i2 = 0; i2 < this.leScanFilters_.size(); i2++) {
            codedOutputStream.writeBytes(2, this.leScanFilters_.get(i2));
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private DiscoveryFilterParams(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.filterType_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(DiscoveryFilterParams discoveryFilterParams) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(discoveryFilterParams);
    }

    public static DiscoveryFilterParams parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static DiscoveryFilterParams parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DiscoveryFilterParams) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DiscoveryFilterParams parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public DiscoveryFilterParams getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static DiscoveryFilterParams parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private DiscoveryFilterParams() {
        this.filterType_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        this.leScanFilters_ = Collections.EMPTY_LIST;
    }

    public static DiscoveryFilterParams parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static DiscoveryFilterParams parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static DiscoveryFilterParams parseFrom(InputStream inputStream) throws IOException {
        return (DiscoveryFilterParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static DiscoveryFilterParams parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DiscoveryFilterParams) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static DiscoveryFilterParams parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (DiscoveryFilterParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static DiscoveryFilterParams parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (DiscoveryFilterParams) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
