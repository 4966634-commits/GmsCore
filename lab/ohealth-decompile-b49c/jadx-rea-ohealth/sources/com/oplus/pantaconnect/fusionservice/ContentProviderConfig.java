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
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.aa8;
import com.oplus.pantaconnect.agents.carambola;
import com.oplus.pantaconnect.fusionservice.CpCallConfig;
import com.oplus.pantaconnect.fusionservice.CpDeleteConfig;
import com.oplus.pantaconnect.fusionservice.CpInsertConfig;
import com.oplus.pantaconnect.fusionservice.CpQueryConfig;
import com.oplus.pantaconnect.fusionservice.CpUpdateConfig;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class ContentProviderConfig extends GeneratedMessageV3 implements ContentProviderConfigOrBuilder {
    public static final int CALL_CONFIG_FIELD_NUMBER = 6;
    public static final int DELETE_CONFIG_FIELD_NUMBER = 5;
    public static final int INSERT_CONFIG_FIELD_NUMBER = 3;
    public static final int QUERY_CONFIG_FIELD_NUMBER = 2;
    public static final int UPDATE_CONFIG_FIELD_NUMBER = 4;
    public static final int URI_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private int operationCase_;
    private Object operation_;
    private volatile Object uri_;
    private static final ContentProviderConfig DEFAULT_INSTANCE = new ContentProviderConfig();
    private static final Parser<ContentProviderConfig> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ContentProviderConfigOrBuilder {
        private int bitField0_;
        private SingleFieldBuilderV3<CpCallConfig, CpCallConfig.Builder, CpCallConfigOrBuilder> callConfigBuilder_;
        private SingleFieldBuilderV3<CpDeleteConfig, CpDeleteConfig.Builder, CpDeleteConfigOrBuilder> deleteConfigBuilder_;
        private SingleFieldBuilderV3<CpInsertConfig, CpInsertConfig.Builder, CpInsertConfigOrBuilder> insertConfigBuilder_;
        private int operationCase_;
        private Object operation_;
        private SingleFieldBuilderV3<CpQueryConfig, CpQueryConfig.Builder, CpQueryConfigOrBuilder> queryConfigBuilder_;
        private SingleFieldBuilderV3<CpUpdateConfig, CpUpdateConfig.Builder, CpUpdateConfigOrBuilder> updateConfigBuilder_;
        private Object uri_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(ContentProviderConfig contentProviderConfig) {
            if ((this.bitField0_ & 1) != 0) {
                contentProviderConfig.uri_ = this.uri_;
            }
        }

        private void buildPartialOneofs(ContentProviderConfig contentProviderConfig) {
            SingleFieldBuilderV3<CpCallConfig, CpCallConfig.Builder, CpCallConfigOrBuilder> singleFieldBuilderV3;
            SingleFieldBuilderV3<CpDeleteConfig, CpDeleteConfig.Builder, CpDeleteConfigOrBuilder> singleFieldBuilderV32;
            SingleFieldBuilderV3<CpUpdateConfig, CpUpdateConfig.Builder, CpUpdateConfigOrBuilder> singleFieldBuilderV33;
            SingleFieldBuilderV3<CpInsertConfig, CpInsertConfig.Builder, CpInsertConfigOrBuilder> singleFieldBuilderV34;
            SingleFieldBuilderV3<CpQueryConfig, CpQueryConfig.Builder, CpQueryConfigOrBuilder> singleFieldBuilderV35;
            contentProviderConfig.operationCase_ = this.operationCase_;
            contentProviderConfig.operation_ = this.operation_;
            if (this.operationCase_ == 2 && (singleFieldBuilderV35 = this.queryConfigBuilder_) != null) {
                contentProviderConfig.operation_ = singleFieldBuilderV35.build();
            }
            if (this.operationCase_ == 3 && (singleFieldBuilderV34 = this.insertConfigBuilder_) != null) {
                contentProviderConfig.operation_ = singleFieldBuilderV34.build();
            }
            if (this.operationCase_ == 4 && (singleFieldBuilderV33 = this.updateConfigBuilder_) != null) {
                contentProviderConfig.operation_ = singleFieldBuilderV33.build();
            }
            if (this.operationCase_ == 5 && (singleFieldBuilderV32 = this.deleteConfigBuilder_) != null) {
                contentProviderConfig.operation_ = singleFieldBuilderV32.build();
            }
            if (this.operationCase_ != 6 || (singleFieldBuilderV3 = this.callConfigBuilder_) == null) {
                return;
            }
            contentProviderConfig.operation_ = singleFieldBuilderV3.build();
        }

        private SingleFieldBuilderV3<CpCallConfig, CpCallConfig.Builder, CpCallConfigOrBuilder> getCallConfigFieldBuilder() {
            if (this.callConfigBuilder_ == null) {
                if (this.operationCase_ != 6) {
                    this.operation_ = CpCallConfig.getDefaultInstance();
                }
                this.callConfigBuilder_ = new SingleFieldBuilderV3<>((CpCallConfig) this.operation_, getParentForChildren(), isClean());
                this.operation_ = null;
            }
            this.operationCase_ = 6;
            onChanged();
            return this.callConfigBuilder_;
        }

        private SingleFieldBuilderV3<CpDeleteConfig, CpDeleteConfig.Builder, CpDeleteConfigOrBuilder> getDeleteConfigFieldBuilder() {
            if (this.deleteConfigBuilder_ == null) {
                if (this.operationCase_ != 5) {
                    this.operation_ = CpDeleteConfig.getDefaultInstance();
                }
                this.deleteConfigBuilder_ = new SingleFieldBuilderV3<>((CpDeleteConfig) this.operation_, getParentForChildren(), isClean());
                this.operation_ = null;
            }
            this.operationCase_ = 5;
            onChanged();
            return this.deleteConfigBuilder_;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.A;
        }

        private SingleFieldBuilderV3<CpInsertConfig, CpInsertConfig.Builder, CpInsertConfigOrBuilder> getInsertConfigFieldBuilder() {
            if (this.insertConfigBuilder_ == null) {
                if (this.operationCase_ != 3) {
                    this.operation_ = CpInsertConfig.getDefaultInstance();
                }
                this.insertConfigBuilder_ = new SingleFieldBuilderV3<>((CpInsertConfig) this.operation_, getParentForChildren(), isClean());
                this.operation_ = null;
            }
            this.operationCase_ = 3;
            onChanged();
            return this.insertConfigBuilder_;
        }

        private SingleFieldBuilderV3<CpQueryConfig, CpQueryConfig.Builder, CpQueryConfigOrBuilder> getQueryConfigFieldBuilder() {
            if (this.queryConfigBuilder_ == null) {
                if (this.operationCase_ != 2) {
                    this.operation_ = CpQueryConfig.getDefaultInstance();
                }
                this.queryConfigBuilder_ = new SingleFieldBuilderV3<>((CpQueryConfig) this.operation_, getParentForChildren(), isClean());
                this.operation_ = null;
            }
            this.operationCase_ = 2;
            onChanged();
            return this.queryConfigBuilder_;
        }

        private SingleFieldBuilderV3<CpUpdateConfig, CpUpdateConfig.Builder, CpUpdateConfigOrBuilder> getUpdateConfigFieldBuilder() {
            if (this.updateConfigBuilder_ == null) {
                if (this.operationCase_ != 4) {
                    this.operation_ = CpUpdateConfig.getDefaultInstance();
                }
                this.updateConfigBuilder_ = new SingleFieldBuilderV3<>((CpUpdateConfig) this.operation_, getParentForChildren(), isClean());
                this.operation_ = null;
            }
            this.operationCase_ = 4;
            onChanged();
            return this.updateConfigBuilder_;
        }

        public Builder clearCallConfig() {
            SingleFieldBuilderV3<CpCallConfig, CpCallConfig.Builder, CpCallConfigOrBuilder> singleFieldBuilderV3 = this.callConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.operationCase_ == 6) {
                    this.operationCase_ = 0;
                    this.operation_ = null;
                    onChanged();
                }
                return this;
            }
            if (this.operationCase_ == 6) {
                this.operationCase_ = 0;
                this.operation_ = null;
            }
            singleFieldBuilderV3.clear();
            return this;
        }

        public Builder clearDeleteConfig() {
            SingleFieldBuilderV3<CpDeleteConfig, CpDeleteConfig.Builder, CpDeleteConfigOrBuilder> singleFieldBuilderV3 = this.deleteConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.operationCase_ == 5) {
                    this.operationCase_ = 0;
                    this.operation_ = null;
                    onChanged();
                }
                return this;
            }
            if (this.operationCase_ == 5) {
                this.operationCase_ = 0;
                this.operation_ = null;
            }
            singleFieldBuilderV3.clear();
            return this;
        }

        public Builder clearInsertConfig() {
            SingleFieldBuilderV3<CpInsertConfig, CpInsertConfig.Builder, CpInsertConfigOrBuilder> singleFieldBuilderV3 = this.insertConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.operationCase_ == 3) {
                    this.operationCase_ = 0;
                    this.operation_ = null;
                    onChanged();
                }
                return this;
            }
            if (this.operationCase_ == 3) {
                this.operationCase_ = 0;
                this.operation_ = null;
            }
            singleFieldBuilderV3.clear();
            return this;
        }

        public Builder clearOperation() {
            this.operationCase_ = 0;
            this.operation_ = null;
            onChanged();
            return this;
        }

        public Builder clearQueryConfig() {
            SingleFieldBuilderV3<CpQueryConfig, CpQueryConfig.Builder, CpQueryConfigOrBuilder> singleFieldBuilderV3 = this.queryConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.operationCase_ == 2) {
                    this.operationCase_ = 0;
                    this.operation_ = null;
                    onChanged();
                }
                return this;
            }
            if (this.operationCase_ == 2) {
                this.operationCase_ = 0;
                this.operation_ = null;
            }
            singleFieldBuilderV3.clear();
            return this;
        }

        public Builder clearUpdateConfig() {
            SingleFieldBuilderV3<CpUpdateConfig, CpUpdateConfig.Builder, CpUpdateConfigOrBuilder> singleFieldBuilderV3 = this.updateConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.operationCase_ == 4) {
                    this.operationCase_ = 0;
                    this.operation_ = null;
                    onChanged();
                }
                return this;
            }
            if (this.operationCase_ == 4) {
                this.operationCase_ = 0;
                this.operation_ = null;
            }
            singleFieldBuilderV3.clear();
            return this;
        }

        public Builder clearUri() {
            this.uri_ = ContentProviderConfig.getDefaultInstance().getUri();
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public CpCallConfig getCallConfig() {
            SingleFieldBuilderV3<CpCallConfig, CpCallConfig.Builder, CpCallConfigOrBuilder> singleFieldBuilderV3 = this.callConfigBuilder_;
            return singleFieldBuilderV3 == null ? this.operationCase_ == 6 ? (CpCallConfig) this.operation_ : CpCallConfig.getDefaultInstance() : this.operationCase_ == 6 ? (CpCallConfig) singleFieldBuilderV3.getMessage() : CpCallConfig.getDefaultInstance();
        }

        public CpCallConfig.Builder getCallConfigBuilder() {
            return (CpCallConfig.Builder) getCallConfigFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public CpCallConfigOrBuilder getCallConfigOrBuilder() {
            SingleFieldBuilderV3<CpCallConfig, CpCallConfig.Builder, CpCallConfigOrBuilder> singleFieldBuilderV3;
            int i = this.operationCase_;
            return (i != 6 || (singleFieldBuilderV3 = this.callConfigBuilder_) == null) ? i == 6 ? (CpCallConfig) this.operation_ : CpCallConfig.getDefaultInstance() : (CpCallConfigOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public CpDeleteConfig getDeleteConfig() {
            SingleFieldBuilderV3<CpDeleteConfig, CpDeleteConfig.Builder, CpDeleteConfigOrBuilder> singleFieldBuilderV3 = this.deleteConfigBuilder_;
            return singleFieldBuilderV3 == null ? this.operationCase_ == 5 ? (CpDeleteConfig) this.operation_ : CpDeleteConfig.getDefaultInstance() : this.operationCase_ == 5 ? (CpDeleteConfig) singleFieldBuilderV3.getMessage() : CpDeleteConfig.getDefaultInstance();
        }

        public CpDeleteConfig.Builder getDeleteConfigBuilder() {
            return (CpDeleteConfig.Builder) getDeleteConfigFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public CpDeleteConfigOrBuilder getDeleteConfigOrBuilder() {
            SingleFieldBuilderV3<CpDeleteConfig, CpDeleteConfig.Builder, CpDeleteConfigOrBuilder> singleFieldBuilderV3;
            int i = this.operationCase_;
            return (i != 5 || (singleFieldBuilderV3 = this.deleteConfigBuilder_) == null) ? i == 5 ? (CpDeleteConfig) this.operation_ : CpDeleteConfig.getDefaultInstance() : (CpDeleteConfigOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return aa8.A;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public CpInsertConfig getInsertConfig() {
            SingleFieldBuilderV3<CpInsertConfig, CpInsertConfig.Builder, CpInsertConfigOrBuilder> singleFieldBuilderV3 = this.insertConfigBuilder_;
            return singleFieldBuilderV3 == null ? this.operationCase_ == 3 ? (CpInsertConfig) this.operation_ : CpInsertConfig.getDefaultInstance() : this.operationCase_ == 3 ? (CpInsertConfig) singleFieldBuilderV3.getMessage() : CpInsertConfig.getDefaultInstance();
        }

        public CpInsertConfig.Builder getInsertConfigBuilder() {
            return (CpInsertConfig.Builder) getInsertConfigFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public CpInsertConfigOrBuilder getInsertConfigOrBuilder() {
            SingleFieldBuilderV3<CpInsertConfig, CpInsertConfig.Builder, CpInsertConfigOrBuilder> singleFieldBuilderV3;
            int i = this.operationCase_;
            return (i != 3 || (singleFieldBuilderV3 = this.insertConfigBuilder_) == null) ? i == 3 ? (CpInsertConfig) this.operation_ : CpInsertConfig.getDefaultInstance() : (CpInsertConfigOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public OperationCase getOperationCase() {
            return OperationCase.forNumber(this.operationCase_);
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public CpQueryConfig getQueryConfig() {
            SingleFieldBuilderV3<CpQueryConfig, CpQueryConfig.Builder, CpQueryConfigOrBuilder> singleFieldBuilderV3 = this.queryConfigBuilder_;
            return singleFieldBuilderV3 == null ? this.operationCase_ == 2 ? (CpQueryConfig) this.operation_ : CpQueryConfig.getDefaultInstance() : this.operationCase_ == 2 ? (CpQueryConfig) singleFieldBuilderV3.getMessage() : CpQueryConfig.getDefaultInstance();
        }

        public CpQueryConfig.Builder getQueryConfigBuilder() {
            return (CpQueryConfig.Builder) getQueryConfigFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public CpQueryConfigOrBuilder getQueryConfigOrBuilder() {
            SingleFieldBuilderV3<CpQueryConfig, CpQueryConfig.Builder, CpQueryConfigOrBuilder> singleFieldBuilderV3;
            int i = this.operationCase_;
            return (i != 2 || (singleFieldBuilderV3 = this.queryConfigBuilder_) == null) ? i == 2 ? (CpQueryConfig) this.operation_ : CpQueryConfig.getDefaultInstance() : (CpQueryConfigOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public CpUpdateConfig getUpdateConfig() {
            SingleFieldBuilderV3<CpUpdateConfig, CpUpdateConfig.Builder, CpUpdateConfigOrBuilder> singleFieldBuilderV3 = this.updateConfigBuilder_;
            return singleFieldBuilderV3 == null ? this.operationCase_ == 4 ? (CpUpdateConfig) this.operation_ : CpUpdateConfig.getDefaultInstance() : this.operationCase_ == 4 ? (CpUpdateConfig) singleFieldBuilderV3.getMessage() : CpUpdateConfig.getDefaultInstance();
        }

        public CpUpdateConfig.Builder getUpdateConfigBuilder() {
            return (CpUpdateConfig.Builder) getUpdateConfigFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public CpUpdateConfigOrBuilder getUpdateConfigOrBuilder() {
            SingleFieldBuilderV3<CpUpdateConfig, CpUpdateConfig.Builder, CpUpdateConfigOrBuilder> singleFieldBuilderV3;
            int i = this.operationCase_;
            return (i != 4 || (singleFieldBuilderV3 = this.updateConfigBuilder_) == null) ? i == 4 ? (CpUpdateConfig) this.operation_ : CpUpdateConfig.getDefaultInstance() : (CpUpdateConfigOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public String getUri() {
            Object obj = this.uri_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.uri_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public ByteString getUriBytes() {
            Object obj = this.uri_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.uri_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public boolean hasCallConfig() {
            return this.operationCase_ == 6;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public boolean hasDeleteConfig() {
            return this.operationCase_ == 5;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public boolean hasInsertConfig() {
            return this.operationCase_ == 3;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public boolean hasQueryConfig() {
            return this.operationCase_ == 2;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
        public boolean hasUpdateConfig() {
            return this.operationCase_ == 4;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.B.ensureFieldAccessorsInitialized(ContentProviderConfig.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeCallConfig(CpCallConfig cpCallConfig) {
            SingleFieldBuilderV3<CpCallConfig, CpCallConfig.Builder, CpCallConfigOrBuilder> singleFieldBuilderV3 = this.callConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.operationCase_ != 6 || this.operation_ == CpCallConfig.getDefaultInstance()) {
                    this.operation_ = cpCallConfig;
                } else {
                    this.operation_ = CpCallConfig.newBuilder((CpCallConfig) this.operation_).mergeFrom(cpCallConfig).buildPartial();
                }
                onChanged();
            } else if (this.operationCase_ == 6) {
                singleFieldBuilderV3.mergeFrom(cpCallConfig);
            } else {
                singleFieldBuilderV3.setMessage(cpCallConfig);
            }
            this.operationCase_ = 6;
            return this;
        }

        public Builder mergeDeleteConfig(CpDeleteConfig cpDeleteConfig) {
            SingleFieldBuilderV3<CpDeleteConfig, CpDeleteConfig.Builder, CpDeleteConfigOrBuilder> singleFieldBuilderV3 = this.deleteConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.operationCase_ != 5 || this.operation_ == CpDeleteConfig.getDefaultInstance()) {
                    this.operation_ = cpDeleteConfig;
                } else {
                    this.operation_ = CpDeleteConfig.newBuilder((CpDeleteConfig) this.operation_).mergeFrom(cpDeleteConfig).buildPartial();
                }
                onChanged();
            } else if (this.operationCase_ == 5) {
                singleFieldBuilderV3.mergeFrom(cpDeleteConfig);
            } else {
                singleFieldBuilderV3.setMessage(cpDeleteConfig);
            }
            this.operationCase_ = 5;
            return this;
        }

        public Builder mergeInsertConfig(CpInsertConfig cpInsertConfig) {
            SingleFieldBuilderV3<CpInsertConfig, CpInsertConfig.Builder, CpInsertConfigOrBuilder> singleFieldBuilderV3 = this.insertConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.operationCase_ != 3 || this.operation_ == CpInsertConfig.getDefaultInstance()) {
                    this.operation_ = cpInsertConfig;
                } else {
                    this.operation_ = CpInsertConfig.newBuilder((CpInsertConfig) this.operation_).mergeFrom(cpInsertConfig).buildPartial();
                }
                onChanged();
            } else if (this.operationCase_ == 3) {
                singleFieldBuilderV3.mergeFrom(cpInsertConfig);
            } else {
                singleFieldBuilderV3.setMessage(cpInsertConfig);
            }
            this.operationCase_ = 3;
            return this;
        }

        public Builder mergeQueryConfig(CpQueryConfig cpQueryConfig) {
            SingleFieldBuilderV3<CpQueryConfig, CpQueryConfig.Builder, CpQueryConfigOrBuilder> singleFieldBuilderV3 = this.queryConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.operationCase_ != 2 || this.operation_ == CpQueryConfig.getDefaultInstance()) {
                    this.operation_ = cpQueryConfig;
                } else {
                    this.operation_ = CpQueryConfig.newBuilder((CpQueryConfig) this.operation_).mergeFrom(cpQueryConfig).buildPartial();
                }
                onChanged();
            } else if (this.operationCase_ == 2) {
                singleFieldBuilderV3.mergeFrom(cpQueryConfig);
            } else {
                singleFieldBuilderV3.setMessage(cpQueryConfig);
            }
            this.operationCase_ = 2;
            return this;
        }

        public Builder mergeUpdateConfig(CpUpdateConfig cpUpdateConfig) {
            SingleFieldBuilderV3<CpUpdateConfig, CpUpdateConfig.Builder, CpUpdateConfigOrBuilder> singleFieldBuilderV3 = this.updateConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                if (this.operationCase_ != 4 || this.operation_ == CpUpdateConfig.getDefaultInstance()) {
                    this.operation_ = cpUpdateConfig;
                } else {
                    this.operation_ = CpUpdateConfig.newBuilder((CpUpdateConfig) this.operation_).mergeFrom(cpUpdateConfig).buildPartial();
                }
                onChanged();
            } else if (this.operationCase_ == 4) {
                singleFieldBuilderV3.mergeFrom(cpUpdateConfig);
            } else {
                singleFieldBuilderV3.setMessage(cpUpdateConfig);
            }
            this.operationCase_ = 4;
            return this;
        }

        public Builder setCallConfig(CpCallConfig cpCallConfig) {
            SingleFieldBuilderV3<CpCallConfig, CpCallConfig.Builder, CpCallConfigOrBuilder> singleFieldBuilderV3 = this.callConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                cpCallConfig.getClass();
                this.operation_ = cpCallConfig;
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(cpCallConfig);
            }
            this.operationCase_ = 6;
            return this;
        }

        public Builder setDeleteConfig(CpDeleteConfig cpDeleteConfig) {
            SingleFieldBuilderV3<CpDeleteConfig, CpDeleteConfig.Builder, CpDeleteConfigOrBuilder> singleFieldBuilderV3 = this.deleteConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                cpDeleteConfig.getClass();
                this.operation_ = cpDeleteConfig;
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(cpDeleteConfig);
            }
            this.operationCase_ = 5;
            return this;
        }

        public Builder setInsertConfig(CpInsertConfig cpInsertConfig) {
            SingleFieldBuilderV3<CpInsertConfig, CpInsertConfig.Builder, CpInsertConfigOrBuilder> singleFieldBuilderV3 = this.insertConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                cpInsertConfig.getClass();
                this.operation_ = cpInsertConfig;
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(cpInsertConfig);
            }
            this.operationCase_ = 3;
            return this;
        }

        public Builder setQueryConfig(CpQueryConfig cpQueryConfig) {
            SingleFieldBuilderV3<CpQueryConfig, CpQueryConfig.Builder, CpQueryConfigOrBuilder> singleFieldBuilderV3 = this.queryConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                cpQueryConfig.getClass();
                this.operation_ = cpQueryConfig;
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(cpQueryConfig);
            }
            this.operationCase_ = 2;
            return this;
        }

        public Builder setUpdateConfig(CpUpdateConfig cpUpdateConfig) {
            SingleFieldBuilderV3<CpUpdateConfig, CpUpdateConfig.Builder, CpUpdateConfigOrBuilder> singleFieldBuilderV3 = this.updateConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                cpUpdateConfig.getClass();
                this.operation_ = cpUpdateConfig;
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(cpUpdateConfig);
            }
            this.operationCase_ = 4;
            return this;
        }

        public Builder setUri(String str) {
            str.getClass();
            this.uri_ = str;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setUriBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.uri_ = byteString;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.operationCase_ = 0;
            this.uri_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ContentProviderConfig build() {
            ContentProviderConfig contentProviderConfigBuildPartial = buildPartial();
            if (contentProviderConfigBuildPartial.isInitialized()) {
                return contentProviderConfigBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) contentProviderConfigBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ContentProviderConfig buildPartial() {
            ContentProviderConfig contentProviderConfig = new ContentProviderConfig(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(contentProviderConfig);
            }
            buildPartialOneofs(contentProviderConfig);
            onBuilt();
            return contentProviderConfig;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public ContentProviderConfig getDefaultInstanceForType() {
            return ContentProviderConfig.getDefaultInstance();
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
            this.uri_ = "";
            SingleFieldBuilderV3<CpQueryConfig, CpQueryConfig.Builder, CpQueryConfigOrBuilder> singleFieldBuilderV3 = this.queryConfigBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.clear();
            }
            SingleFieldBuilderV3<CpInsertConfig, CpInsertConfig.Builder, CpInsertConfigOrBuilder> singleFieldBuilderV32 = this.insertConfigBuilder_;
            if (singleFieldBuilderV32 != null) {
                singleFieldBuilderV32.clear();
            }
            SingleFieldBuilderV3<CpUpdateConfig, CpUpdateConfig.Builder, CpUpdateConfigOrBuilder> singleFieldBuilderV33 = this.updateConfigBuilder_;
            if (singleFieldBuilderV33 != null) {
                singleFieldBuilderV33.clear();
            }
            SingleFieldBuilderV3<CpDeleteConfig, CpDeleteConfig.Builder, CpDeleteConfigOrBuilder> singleFieldBuilderV34 = this.deleteConfigBuilder_;
            if (singleFieldBuilderV34 != null) {
                singleFieldBuilderV34.clear();
            }
            SingleFieldBuilderV3<CpCallConfig, CpCallConfig.Builder, CpCallConfigOrBuilder> singleFieldBuilderV35 = this.callConfigBuilder_;
            if (singleFieldBuilderV35 != null) {
                singleFieldBuilderV35.clear();
            }
            this.operationCase_ = 0;
            this.operation_ = null;
            return this;
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
            this.operationCase_ = 0;
            this.uri_ = "";
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof ContentProviderConfig) {
                return mergeFrom((ContentProviderConfig) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setCallConfig(CpCallConfig.Builder builder) {
            SingleFieldBuilderV3<CpCallConfig, CpCallConfig.Builder, CpCallConfigOrBuilder> singleFieldBuilderV3 = this.callConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.operation_ = builder.build();
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.operationCase_ = 6;
            return this;
        }

        public Builder setDeleteConfig(CpDeleteConfig.Builder builder) {
            SingleFieldBuilderV3<CpDeleteConfig, CpDeleteConfig.Builder, CpDeleteConfigOrBuilder> singleFieldBuilderV3 = this.deleteConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.operation_ = builder.build();
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.operationCase_ = 5;
            return this;
        }

        public Builder setInsertConfig(CpInsertConfig.Builder builder) {
            SingleFieldBuilderV3<CpInsertConfig, CpInsertConfig.Builder, CpInsertConfigOrBuilder> singleFieldBuilderV3 = this.insertConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.operation_ = builder.build();
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.operationCase_ = 3;
            return this;
        }

        public Builder setQueryConfig(CpQueryConfig.Builder builder) {
            SingleFieldBuilderV3<CpQueryConfig, CpQueryConfig.Builder, CpQueryConfigOrBuilder> singleFieldBuilderV3 = this.queryConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.operation_ = builder.build();
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.operationCase_ = 2;
            return this;
        }

        public Builder setUpdateConfig(CpUpdateConfig.Builder builder) {
            SingleFieldBuilderV3<CpUpdateConfig, CpUpdateConfig.Builder, CpUpdateConfigOrBuilder> singleFieldBuilderV3 = this.updateConfigBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.operation_ = builder.build();
                onChanged();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.operationCase_ = 4;
            return this;
        }

        public Builder mergeFrom(ContentProviderConfig contentProviderConfig) {
            if (contentProviderConfig == ContentProviderConfig.getDefaultInstance()) {
                return this;
            }
            if (!contentProviderConfig.getUri().isEmpty()) {
                this.uri_ = contentProviderConfig.uri_;
                this.bitField0_ |= 1;
                onChanged();
            }
            int i = b.a[contentProviderConfig.getOperationCase().ordinal()];
            if (i == 1) {
                mergeQueryConfig(contentProviderConfig.getQueryConfig());
            } else if (i == 2) {
                mergeInsertConfig(contentProviderConfig.getInsertConfig());
            } else if (i == 3) {
                mergeUpdateConfig(contentProviderConfig.getUpdateConfig());
            } else if (i == 4) {
                mergeDeleteConfig(contentProviderConfig.getDeleteConfig());
            } else if (i == 5) {
                mergeCallConfig(contentProviderConfig.getCallConfig());
            }
            mergeUnknownFields(contentProviderConfig.getUnknownFields());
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
                                this.uri_ = codedInputStream.readStringRequireUtf8();
                                this.bitField0_ |= 1;
                            } else if (tag == 18) {
                                codedInputStream.readMessage(getQueryConfigFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.operationCase_ = 2;
                            } else if (tag == 26) {
                                codedInputStream.readMessage(getInsertConfigFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.operationCase_ = 3;
                            } else if (tag == 34) {
                                codedInputStream.readMessage(getUpdateConfigFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.operationCase_ = 4;
                            } else if (tag == 42) {
                                codedInputStream.readMessage(getDeleteConfigFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.operationCase_ = 5;
                            } else if (tag != 50) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                codedInputStream.readMessage(getCallConfigFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.operationCase_ = 6;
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

    public enum OperationCase implements Internal.EnumLite, AbstractMessageLite.InternalOneOfEnum {
        QUERY_CONFIG(2),
        INSERT_CONFIG(3),
        UPDATE_CONFIG(4),
        DELETE_CONFIG(5),
        CALL_CONFIG(6),
        OPERATION_NOT_SET(0);

        private final int value;

        OperationCase(int i) {
            this.value = i;
        }

        public static OperationCase forNumber(int i) {
            if (i == 0) {
                return OPERATION_NOT_SET;
            }
            if (i == 2) {
                return QUERY_CONFIG;
            }
            if (i == 3) {
                return INSERT_CONFIG;
            }
            if (i == 4) {
                return UPDATE_CONFIG;
            }
            if (i == 5) {
                return DELETE_CONFIG;
            }
            if (i != 6) {
                return null;
            }
            return CALL_CONFIG;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static OperationCase valueOf(int i) {
            return forNumber(i);
        }
    }

    public class a extends AbstractParser<ContentProviderConfig> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ContentProviderConfig parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = ContentProviderConfig.newBuilder();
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

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[OperationCase.values().length];
            a = iArr;
            try {
                iArr[OperationCase.QUERY_CONFIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[OperationCase.INSERT_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[OperationCase.UPDATE_CONFIG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[OperationCase.DELETE_CONFIG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[OperationCase.CALL_CONFIG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[OperationCase.OPERATION_NOT_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public /* synthetic */ ContentProviderConfig(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static ContentProviderConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.A;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ContentProviderConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ContentProviderConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ContentProviderConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<ContentProviderConfig> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentProviderConfig)) {
            return super.equals(obj);
        }
        ContentProviderConfig contentProviderConfig = (ContentProviderConfig) obj;
        if (!getUri().equals(contentProviderConfig.getUri()) || !getOperationCase().equals(contentProviderConfig.getOperationCase())) {
            return false;
        }
        int i = this.operationCase_;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6 && !getCallConfig().equals(contentProviderConfig.getCallConfig())) {
                            return false;
                        }
                    } else if (!getDeleteConfig().equals(contentProviderConfig.getDeleteConfig())) {
                        return false;
                    }
                } else if (!getUpdateConfig().equals(contentProviderConfig.getUpdateConfig())) {
                    return false;
                }
            } else if (!getInsertConfig().equals(contentProviderConfig.getInsertConfig())) {
                return false;
            }
        } else if (!getQueryConfig().equals(contentProviderConfig.getQueryConfig())) {
            return false;
        }
        return getUnknownFields().equals(contentProviderConfig.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public CpCallConfig getCallConfig() {
        return this.operationCase_ == 6 ? (CpCallConfig) this.operation_ : CpCallConfig.getDefaultInstance();
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public CpCallConfigOrBuilder getCallConfigOrBuilder() {
        return this.operationCase_ == 6 ? (CpCallConfig) this.operation_ : CpCallConfig.getDefaultInstance();
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public CpDeleteConfig getDeleteConfig() {
        return this.operationCase_ == 5 ? (CpDeleteConfig) this.operation_ : CpDeleteConfig.getDefaultInstance();
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public CpDeleteConfigOrBuilder getDeleteConfigOrBuilder() {
        return this.operationCase_ == 5 ? (CpDeleteConfig) this.operation_ : CpDeleteConfig.getDefaultInstance();
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public CpInsertConfig getInsertConfig() {
        return this.operationCase_ == 3 ? (CpInsertConfig) this.operation_ : CpInsertConfig.getDefaultInstance();
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public CpInsertConfigOrBuilder getInsertConfigOrBuilder() {
        return this.operationCase_ == 3 ? (CpInsertConfig) this.operation_ : CpInsertConfig.getDefaultInstance();
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public OperationCase getOperationCase() {
        return OperationCase.forNumber(this.operationCase_);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<ContentProviderConfig> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public CpQueryConfig getQueryConfig() {
        return this.operationCase_ == 2 ? (CpQueryConfig) this.operation_ : CpQueryConfig.getDefaultInstance();
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public CpQueryConfigOrBuilder getQueryConfigOrBuilder() {
        return this.operationCase_ == 2 ? (CpQueryConfig) this.operation_ : CpQueryConfig.getDefaultInstance();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.uri_) ? GeneratedMessageV3.computeStringSize(1, this.uri_) : 0;
        if (this.operationCase_ == 2) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(2, (CpQueryConfig) this.operation_);
        }
        if (this.operationCase_ == 3) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(3, (CpInsertConfig) this.operation_);
        }
        if (this.operationCase_ == 4) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(4, (CpUpdateConfig) this.operation_);
        }
        if (this.operationCase_ == 5) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(5, (CpDeleteConfig) this.operation_);
        }
        if (this.operationCase_ == 6) {
            iComputeStringSize += CodedOutputStream.computeMessageSize(6, (CpCallConfig) this.operation_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeStringSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public CpUpdateConfig getUpdateConfig() {
        return this.operationCase_ == 4 ? (CpUpdateConfig) this.operation_ : CpUpdateConfig.getDefaultInstance();
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public CpUpdateConfigOrBuilder getUpdateConfigOrBuilder() {
        return this.operationCase_ == 4 ? (CpUpdateConfig) this.operation_ : CpUpdateConfig.getDefaultInstance();
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public String getUri() {
        Object obj = this.uri_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.uri_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public ByteString getUriBytes() {
        Object obj = this.uri_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.uri_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public boolean hasCallConfig() {
        return this.operationCase_ == 6;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public boolean hasDeleteConfig() {
        return this.operationCase_ == 5;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public boolean hasInsertConfig() {
        return this.operationCase_ == 3;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public boolean hasQueryConfig() {
        return this.operationCase_ == 2;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ContentProviderConfigOrBuilder
    public boolean hasUpdateConfig() {
        return this.operationCase_ == 4;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int iCarambola;
        int iHashCode;
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode2 = getUri().hashCode() + ((((getDescriptor().hashCode() + 779) * 37) + 1) * 53);
        int i2 = this.operationCase_;
        if (i2 == 2) {
            iCarambola = carambola.carambola(iHashCode2, 37, 2, 53);
            iHashCode = getQueryConfig().hashCode();
        } else if (i2 == 3) {
            iCarambola = carambola.carambola(iHashCode2, 37, 3, 53);
            iHashCode = getInsertConfig().hashCode();
        } else if (i2 == 4) {
            iCarambola = carambola.carambola(iHashCode2, 37, 4, 53);
            iHashCode = getUpdateConfig().hashCode();
        } else {
            if (i2 != 5) {
                if (i2 == 6) {
                    iCarambola = carambola.carambola(iHashCode2, 37, 6, 53);
                    iHashCode = getCallConfig().hashCode();
                }
                int iHashCode3 = getUnknownFields().hashCode() + (iHashCode2 * 29);
                this.memoizedHashCode = iHashCode3;
                return iHashCode3;
            }
            iCarambola = carambola.carambola(iHashCode2, 37, 5, 53);
            iHashCode = getDeleteConfig().hashCode();
        }
        iHashCode2 = iHashCode + iCarambola;
        int iHashCode32 = getUnknownFields().hashCode() + (iHashCode2 * 29);
        this.memoizedHashCode = iHashCode32;
        return iHashCode32;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.B.ensureFieldAccessorsInitialized(ContentProviderConfig.class, Builder.class);
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder
    public final boolean isInitialized() {
        byte b2 = this.memoizedIsInitialized;
        if (b2 == 1) {
            return true;
        }
        if (b2 == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
        return new ContentProviderConfig();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (!GeneratedMessageV3.isStringEmpty(this.uri_)) {
            GeneratedMessageV3.writeString(codedOutputStream, 1, this.uri_);
        }
        if (this.operationCase_ == 2) {
            codedOutputStream.writeMessage(2, (CpQueryConfig) this.operation_);
        }
        if (this.operationCase_ == 3) {
            codedOutputStream.writeMessage(3, (CpInsertConfig) this.operation_);
        }
        if (this.operationCase_ == 4) {
            codedOutputStream.writeMessage(4, (CpUpdateConfig) this.operation_);
        }
        if (this.operationCase_ == 5) {
            codedOutputStream.writeMessage(5, (CpDeleteConfig) this.operation_);
        }
        if (this.operationCase_ == 6) {
            codedOutputStream.writeMessage(6, (CpCallConfig) this.operation_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private ContentProviderConfig(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.operationCase_ = 0;
        this.uri_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ContentProviderConfig contentProviderConfig) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(contentProviderConfig);
    }

    public static ContentProviderConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ContentProviderConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ContentProviderConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ContentProviderConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public ContentProviderConfig getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static ContentProviderConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ContentProviderConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    private ContentProviderConfig() {
        this.operationCase_ = 0;
        this.uri_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.uri_ = "";
    }

    public static ContentProviderConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static ContentProviderConfig parseFrom(InputStream inputStream) throws IOException {
        return (ContentProviderConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ContentProviderConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ContentProviderConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ContentProviderConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ContentProviderConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ContentProviderConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ContentProviderConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
