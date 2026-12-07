package com.oplus.pantaconnect.devicemgr;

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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.a76;
import com.oplus.pantaconnect.agents.carambola;
import com.oplus.pantaconnect.devicemgr.MetaData;
import com.oplus.pantaconnect.devicemgr.Spec;
import com.oplus.pantaconnect.devicemgr.Status;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class LocalDeviceInfo extends GeneratedMessageV3 implements LocalDeviceInfoOrBuilder {
    public static final int DEVICETYPE_FIELD_NUMBER = 1;
    public static final int METADATA_FIELD_NUMBER = 2;
    public static final int SPEC_FIELD_NUMBER = 3;
    public static final int STATUS_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private volatile Object deviceType_;
    private byte memoizedIsInitialized;
    private MetaData metaData_;
    private Spec spec_;
    private Status status_;
    private static final LocalDeviceInfo DEFAULT_INSTANCE = new LocalDeviceInfo();
    private static final Parser<LocalDeviceInfo> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements LocalDeviceInfoOrBuilder {
        private int bitField0_;
        private Object deviceType_;
        private SingleFieldBuilderV3<MetaData, MetaData.Builder, MetaDataOrBuilder> metaDataBuilder_;
        private MetaData metaData_;
        private SingleFieldBuilderV3<Spec, Spec.Builder, SpecOrBuilder> specBuilder_;
        private Spec spec_;
        private SingleFieldBuilderV3<Status, Status.Builder, StatusOrBuilder> statusBuilder_;
        private Status status_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(LocalDeviceInfo localDeviceInfo) {
            int i = this.bitField0_;
            if ((i & 1) != 0) {
                localDeviceInfo.deviceType_ = this.deviceType_;
            }
            if ((i & 2) != 0) {
                SingleFieldBuilderV3<MetaData, MetaData.Builder, MetaDataOrBuilder> singleFieldBuilderV3 = this.metaDataBuilder_;
                localDeviceInfo.metaData_ = singleFieldBuilderV3 == null ? this.metaData_ : (MetaData) singleFieldBuilderV3.build();
            }
            if ((i & 4) != 0) {
                SingleFieldBuilderV3<Spec, Spec.Builder, SpecOrBuilder> singleFieldBuilderV32 = this.specBuilder_;
                localDeviceInfo.spec_ = singleFieldBuilderV32 == null ? this.spec_ : (Spec) singleFieldBuilderV32.build();
            }
            if ((i & 8) != 0) {
                SingleFieldBuilderV3<Status, Status.Builder, StatusOrBuilder> singleFieldBuilderV33 = this.statusBuilder_;
                localDeviceInfo.status_ = singleFieldBuilderV33 == null ? this.status_ : (Status) singleFieldBuilderV33.build();
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return a76.a;
        }

        private SingleFieldBuilderV3<MetaData, MetaData.Builder, MetaDataOrBuilder> getMetaDataFieldBuilder() {
            if (this.metaDataBuilder_ == null) {
                this.metaDataBuilder_ = new SingleFieldBuilderV3<>(getMetaData(), getParentForChildren(), isClean());
                this.metaData_ = null;
            }
            return this.metaDataBuilder_;
        }

        private SingleFieldBuilderV3<Spec, Spec.Builder, SpecOrBuilder> getSpecFieldBuilder() {
            if (this.specBuilder_ == null) {
                this.specBuilder_ = new SingleFieldBuilderV3<>(getSpec(), getParentForChildren(), isClean());
                this.spec_ = null;
            }
            return this.specBuilder_;
        }

        private SingleFieldBuilderV3<Status, Status.Builder, StatusOrBuilder> getStatusFieldBuilder() {
            if (this.statusBuilder_ == null) {
                this.statusBuilder_ = new SingleFieldBuilderV3<>(getStatus(), getParentForChildren(), isClean());
                this.status_ = null;
            }
            return this.statusBuilder_;
        }

        public Builder clearDeviceType() {
            this.deviceType_ = LocalDeviceInfo.getDefaultInstance().getDeviceType();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearMetaData() {
            this.bitField0_ &= -3;
            this.metaData_ = null;
            SingleFieldBuilderV3<MetaData, MetaData.Builder, MetaDataOrBuilder> singleFieldBuilderV3 = this.metaDataBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.metaDataBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearSpec() {
            this.bitField0_ &= -5;
            this.spec_ = null;
            SingleFieldBuilderV3<Spec, Spec.Builder, SpecOrBuilder> singleFieldBuilderV3 = this.specBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.specBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearStatus() {
            this.bitField0_ &= -9;
            this.status_ = null;
            SingleFieldBuilderV3<Status, Status.Builder, StatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.statusBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return a76.a;
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
        public String getDeviceType() {
            Object obj = this.deviceType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceType_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
        public ByteString getDeviceTypeBytes() {
            Object obj = this.deviceType_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.deviceType_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
        public MetaData getMetaData() {
            SingleFieldBuilderV3<MetaData, MetaData.Builder, MetaDataOrBuilder> singleFieldBuilderV3 = this.metaDataBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (MetaData) singleFieldBuilderV3.getMessage();
            }
            MetaData metaData = this.metaData_;
            return metaData == null ? MetaData.getDefaultInstance() : metaData;
        }

        public MetaData.Builder getMetaDataBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (MetaData.Builder) getMetaDataFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
        public MetaDataOrBuilder getMetaDataOrBuilder() {
            SingleFieldBuilderV3<MetaData, MetaData.Builder, MetaDataOrBuilder> singleFieldBuilderV3 = this.metaDataBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (MetaDataOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            MetaData metaData = this.metaData_;
            return metaData == null ? MetaData.getDefaultInstance() : metaData;
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
        public Spec getSpec() {
            SingleFieldBuilderV3<Spec, Spec.Builder, SpecOrBuilder> singleFieldBuilderV3 = this.specBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (Spec) singleFieldBuilderV3.getMessage();
            }
            Spec spec = this.spec_;
            return spec == null ? Spec.getDefaultInstance() : spec;
        }

        public Spec.Builder getSpecBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (Spec.Builder) getSpecFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
        public SpecOrBuilder getSpecOrBuilder() {
            SingleFieldBuilderV3<Spec, Spec.Builder, SpecOrBuilder> singleFieldBuilderV3 = this.specBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (SpecOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            Spec spec = this.spec_;
            return spec == null ? Spec.getDefaultInstance() : spec;
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
        public Status getStatus() {
            SingleFieldBuilderV3<Status, Status.Builder, StatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (Status) singleFieldBuilderV3.getMessage();
            }
            Status status = this.status_;
            return status == null ? Status.getDefaultInstance() : status;
        }

        public Status.Builder getStatusBuilder() {
            this.bitField0_ |= 8;
            onChanged();
            return (Status.Builder) getStatusFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
        public StatusOrBuilder getStatusOrBuilder() {
            SingleFieldBuilderV3<Status, Status.Builder, StatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (StatusOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            Status status = this.status_;
            return status == null ? Status.getDefaultInstance() : status;
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
        public boolean hasMetaData() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
        public boolean hasSpec() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
        public boolean hasStatus() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return a76.b.ensureFieldAccessorsInitialized(LocalDeviceInfo.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeMetaData(MetaData metaData) {
            MetaData metaData2;
            SingleFieldBuilderV3<MetaData, MetaData.Builder, MetaDataOrBuilder> singleFieldBuilderV3 = this.metaDataBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(metaData);
            } else if ((this.bitField0_ & 2) == 0 || (metaData2 = this.metaData_) == null || metaData2 == MetaData.getDefaultInstance()) {
                this.metaData_ = metaData;
            } else {
                getMetaDataBuilder().mergeFrom(metaData);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder mergeSpec(Spec spec) {
            Spec spec2;
            SingleFieldBuilderV3<Spec, Spec.Builder, SpecOrBuilder> singleFieldBuilderV3 = this.specBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(spec);
            } else if ((this.bitField0_ & 4) == 0 || (spec2 = this.spec_) == null || spec2 == Spec.getDefaultInstance()) {
                this.spec_ = spec;
            } else {
                getSpecBuilder().mergeFrom(spec);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeStatus(Status status) {
            Status status2;
            SingleFieldBuilderV3<Status, Status.Builder, StatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(status);
            } else if ((this.bitField0_ & 8) == 0 || (status2 = this.status_) == null || status2 == Status.getDefaultInstance()) {
                this.status_ = status;
            } else {
                getStatusBuilder().mergeFrom(status);
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setDeviceType(String str) {
            str.getClass();
            this.deviceType_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setDeviceTypeBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.deviceType_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setMetaData(MetaData metaData) {
            SingleFieldBuilderV3<MetaData, MetaData.Builder, MetaDataOrBuilder> singleFieldBuilderV3 = this.metaDataBuilder_;
            if (singleFieldBuilderV3 == null) {
                metaData.getClass();
                this.metaData_ = metaData;
            } else {
                singleFieldBuilderV3.setMessage(metaData);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setSpec(Spec spec) {
            SingleFieldBuilderV3<Spec, Spec.Builder, SpecOrBuilder> singleFieldBuilderV3 = this.specBuilder_;
            if (singleFieldBuilderV3 == null) {
                spec.getClass();
                this.spec_ = spec;
            } else {
                singleFieldBuilderV3.setMessage(spec);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setStatus(Status status) {
            SingleFieldBuilderV3<Status, Status.Builder, StatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
            if (singleFieldBuilderV3 == null) {
                status.getClass();
                this.status_ = status;
            } else {
                singleFieldBuilderV3.setMessage(status);
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.deviceType_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public LocalDeviceInfo build() {
            LocalDeviceInfo localDeviceInfoBuildPartial = buildPartial();
            if (localDeviceInfoBuildPartial.isInitialized()) {
                return localDeviceInfoBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) localDeviceInfoBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public LocalDeviceInfo buildPartial() {
            LocalDeviceInfo localDeviceInfo = new LocalDeviceInfo(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(localDeviceInfo);
            }
            onBuilt();
            return localDeviceInfo;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public LocalDeviceInfo getDefaultInstanceForType() {
            return LocalDeviceInfo.getDefaultInstance();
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
            this.deviceType_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.deviceType_ = "";
            this.metaData_ = null;
            SingleFieldBuilderV3<MetaData, MetaData.Builder, MetaDataOrBuilder> singleFieldBuilderV3 = this.metaDataBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.metaDataBuilder_ = null;
            }
            this.spec_ = null;
            SingleFieldBuilderV3<Spec, Spec.Builder, SpecOrBuilder> singleFieldBuilderV32 = this.specBuilder_;
            if (singleFieldBuilderV32 != null) {
                singleFieldBuilderV32.dispose();
                this.specBuilder_ = null;
            }
            this.status_ = null;
            SingleFieldBuilderV3<Status, Status.Builder, StatusOrBuilder> singleFieldBuilderV33 = this.statusBuilder_;
            if (singleFieldBuilderV33 != null) {
                singleFieldBuilderV33.dispose();
                this.statusBuilder_ = null;
            }
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof LocalDeviceInfo) {
                return mergeFrom((LocalDeviceInfo) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setMetaData(MetaData.Builder builder) {
            SingleFieldBuilderV3<MetaData, MetaData.Builder, MetaDataOrBuilder> singleFieldBuilderV3 = this.metaDataBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.metaData_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setSpec(Spec.Builder builder) {
            SingleFieldBuilderV3<Spec, Spec.Builder, SpecOrBuilder> singleFieldBuilderV3 = this.specBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.spec_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setStatus(Status.Builder builder) {
            SingleFieldBuilderV3<Status, Status.Builder, StatusOrBuilder> singleFieldBuilderV3 = this.statusBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.status_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder mergeFrom(LocalDeviceInfo localDeviceInfo) {
            if (localDeviceInfo == LocalDeviceInfo.getDefaultInstance()) {
                return this;
            }
            if (!localDeviceInfo.getDeviceType().isEmpty()) {
                this.deviceType_ = localDeviceInfo.deviceType_;
                this.bitField0_ |= 1;
                onChanged();
            }
            if (localDeviceInfo.hasMetaData()) {
                mergeMetaData(localDeviceInfo.getMetaData());
            }
            if (localDeviceInfo.hasSpec()) {
                mergeSpec(localDeviceInfo.getSpec());
            }
            if (localDeviceInfo.hasStatus()) {
                mergeStatus(localDeviceInfo.getStatus());
            }
            mergeUnknownFields(localDeviceInfo.getUnknownFields());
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
                                this.deviceType_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                codedInputStream.readMessage(getMetaDataFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 2;
                            } else if (tag == 26) {
                                codedInputStream.readMessage(getSpecFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 4;
                            } else if (tag != 34) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                codedInputStream.readMessage(getStatusFieldBuilder().getBuilder(), extensionRegistryLite);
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

    public class a extends AbstractParser<LocalDeviceInfo> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public LocalDeviceInfo parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = LocalDeviceInfo.newBuilder();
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

    public /* synthetic */ LocalDeviceInfo(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static LocalDeviceInfo getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return a76.a;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static LocalDeviceInfo parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (LocalDeviceInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static LocalDeviceInfo parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<LocalDeviceInfo> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocalDeviceInfo)) {
            return super.equals(obj);
        }
        LocalDeviceInfo localDeviceInfo = (LocalDeviceInfo) obj;
        if (!getDeviceType().equals(localDeviceInfo.getDeviceType()) || hasMetaData() != localDeviceInfo.hasMetaData()) {
            return false;
        }
        if ((hasMetaData() && !getMetaData().equals(localDeviceInfo.getMetaData())) || hasSpec() != localDeviceInfo.hasSpec()) {
            return false;
        }
        if ((!hasSpec() || getSpec().equals(localDeviceInfo.getSpec())) && hasStatus() == localDeviceInfo.hasStatus()) {
            return (!hasStatus() || getStatus().equals(localDeviceInfo.getStatus())) && getUnknownFields().equals(localDeviceInfo.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
    public String getDeviceType() {
        Object obj = this.deviceType_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.deviceType_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
    public ByteString getDeviceTypeBytes() {
        Object obj = this.deviceType_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.deviceType_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
    public MetaData getMetaData() {
        MetaData metaData = this.metaData_;
        return metaData == null ? MetaData.getDefaultInstance() : metaData;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
    public MetaDataOrBuilder getMetaDataOrBuilder() {
        MetaData metaData = this.metaData_;
        return metaData == null ? MetaData.getDefaultInstance() : metaData;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<LocalDeviceInfo> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.deviceType_) ? GeneratedMessageV3.computeStringSize(1, this.deviceType_) : 0;
        if (this.metaData_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, getMetaData());
        }
        if (this.spec_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(3, getSpec());
        }
        if (this.status_ != null) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(4, getStatus());
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
    public Spec getSpec() {
        Spec spec = this.spec_;
        return spec == null ? Spec.getDefaultInstance() : spec;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
    public SpecOrBuilder getSpecOrBuilder() {
        Spec spec = this.spec_;
        return spec == null ? Spec.getDefaultInstance() : spec;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
    public Status getStatus() {
        Status status = this.status_;
        return status == null ? Status.getDefaultInstance() : status;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
    public StatusOrBuilder getStatusOrBuilder() {
        Status status = this.status_;
        return status == null ? Status.getDefaultInstance() : status;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
    public boolean hasMetaData() {
        return this.metaData_ != null;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
    public boolean hasSpec() {
        return this.spec_ != null;
    }

    @Override // com.oplus.pantaconnect.devicemgr.LocalDeviceInfoOrBuilder
    public boolean hasStatus() {
        return this.status_ != null;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getDeviceType().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        if (hasMetaData()) {
            iHashCode = getMetaData().hashCode() + carambola.carambola(iHashCode, 37, 2, 53);
        }
        if (hasSpec()) {
            iHashCode = getSpec().hashCode() + carambola.carambola(iHashCode, 37, 3, 53);
        }
        if (hasStatus()) {
            iHashCode = getStatus().hashCode() + carambola.carambola(iHashCode, 37, 4, 53);
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return a76.b.ensureFieldAccessorsInitialized(LocalDeviceInfo.class, Builder.class);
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
        return new LocalDeviceInfo();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.deviceType_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.deviceType_);
        }
        if (this.metaData_ != null) {
            codedOutputStream.writeMessage(2, getMetaData());
        }
        if (this.spec_ != null) {
            codedOutputStream.writeMessage(3, getSpec());
        }
        if (this.status_ != null) {
            codedOutputStream.writeMessage(4, getStatus());
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private LocalDeviceInfo(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.deviceType_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(LocalDeviceInfo localDeviceInfo) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(localDeviceInfo);
    }

    public static LocalDeviceInfo parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static LocalDeviceInfo parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocalDeviceInfo) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LocalDeviceInfo parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public LocalDeviceInfo getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static LocalDeviceInfo parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private LocalDeviceInfo() {
        this.deviceType_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.deviceType_ = "";
    }

    public static LocalDeviceInfo parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static LocalDeviceInfo parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static LocalDeviceInfo parseFrom(InputStream inputStream) throws IOException {
        return (LocalDeviceInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static LocalDeviceInfo parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocalDeviceInfo) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static LocalDeviceInfo parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (LocalDeviceInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static LocalDeviceInfo parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (LocalDeviceInfo) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
