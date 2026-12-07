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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.oplus.aiunit.vision.aa8;
import com.oplus.pantaconnect.agents.carambola;
import com.oplus.pantaconnect.fusionservice.IntentParams;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class BroadcastConfig extends GeneratedMessageV3 implements BroadcastConfigOrBuilder {
    public static final int INTENT_PARAMS_FIELD_NUMBER = 1;
    public static final int RECEIVER_PERMISSION_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private IntentParams intentParams_;
    private byte memoizedIsInitialized;
    private volatile Object receiverPermission_;
    private static final BroadcastConfig DEFAULT_INSTANCE = new BroadcastConfig();
    private static final Parser<BroadcastConfig> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BroadcastConfigOrBuilder {
        private int bitField0_;
        private SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> intentParamsBuilder_;
        private IntentParams intentParams_;
        private Object receiverPermission_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(BroadcastConfig broadcastConfig) {
            int i;
            int i2 = this.bitField0_;
            if ((i2 & 1) != 0) {
                SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
                broadcastConfig.intentParams_ = singleFieldBuilderV3 == null ? this.intentParams_ : (IntentParams) singleFieldBuilderV3.build();
            }
            if ((i2 & 2) != 0) {
                broadcastConfig.receiverPermission_ = this.receiverPermission_;
                i = 1;
            } else {
                i = 0;
            }
            BroadcastConfig.access$576(broadcastConfig, i);
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.w;
        }

        private SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> getIntentParamsFieldBuilder() {
            if (this.intentParamsBuilder_ == null) {
                this.intentParamsBuilder_ = new SingleFieldBuilderV3<>(getIntentParams(), getParentForChildren(), isClean());
                this.intentParams_ = null;
            }
            return this.intentParamsBuilder_;
        }

        public Builder clearIntentParams() {
            this.bitField0_ &= -2;
            this.intentParams_ = null;
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.intentParamsBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearReceiverPermission() {
            this.receiverPermission_ = BroadcastConfig.getDefaultInstance().getReceiverPermission();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return aa8.w;
        }

        @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
        public IntentParams getIntentParams() {
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (IntentParams) singleFieldBuilderV3.getMessage();
            }
            IntentParams intentParams = this.intentParams_;
            return intentParams == null ? IntentParams.getDefaultInstance() : intentParams;
        }

        public IntentParams.Builder getIntentParamsBuilder() {
            this.bitField0_ |= 1;
            onChanged();
            return (IntentParams.Builder) getIntentParamsFieldBuilder().getBuilder();
        }

        @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
        public IntentParamsOrBuilder getIntentParamsOrBuilder() {
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (IntentParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            IntentParams intentParams = this.intentParams_;
            return intentParams == null ? IntentParams.getDefaultInstance() : intentParams;
        }

        @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
        public String getReceiverPermission() {
            Object obj = this.receiverPermission_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.receiverPermission_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
        public ByteString getReceiverPermissionBytes() {
            Object obj = this.receiverPermission_;
            if (!(obj instanceof String)) {
                return (ByteString) obj;
            }
            ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
            this.receiverPermission_ = byteStringCopyFromUtf8;
            return byteStringCopyFromUtf8;
        }

        @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
        public boolean hasIntentParams() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
        public boolean hasReceiverPermission() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.x.ensureFieldAccessorsInitialized(BroadcastConfig.class, Builder.class);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeIntentParams(IntentParams intentParams) {
            IntentParams intentParams2;
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.mergeFrom(intentParams);
            } else if ((this.bitField0_ & 1) == 0 || (intentParams2 = this.intentParams_) == null || intentParams2 == IntentParams.getDefaultInstance()) {
                this.intentParams_ = intentParams;
            } else {
                getIntentParamsBuilder().mergeFrom(intentParams);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setIntentParams(IntentParams intentParams) {
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 == null) {
                intentParams.getClass();
                this.intentParams_ = intentParams;
            } else {
                singleFieldBuilderV3.setMessage(intentParams);
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setReceiverPermission(String str) {
            str.getClass();
            this.receiverPermission_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setReceiverPermissionBytes(ByteString byteString) throws IllegalArgumentException {
            byteString.getClass();
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.receiverPermission_ = byteString;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
            this.receiverPermission_ = "";
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public BroadcastConfig build() {
            BroadcastConfig broadcastConfigBuildPartial = buildPartial();
            if (broadcastConfigBuildPartial.isInitialized()) {
                return broadcastConfigBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) broadcastConfigBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public BroadcastConfig buildPartial() {
            BroadcastConfig broadcastConfig = new BroadcastConfig(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(broadcastConfig);
            }
            onBuilt();
            return broadcastConfig;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public BroadcastConfig getDefaultInstanceForType() {
            return BroadcastConfig.getDefaultInstance();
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
            this.receiverPermission_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public Builder clear() {
            super.clear();
            this.bitField0_ = 0;
            this.intentParams_ = null;
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                singleFieldBuilderV3.dispose();
                this.intentParamsBuilder_ = null;
            }
            this.receiverPermission_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof BroadcastConfig) {
                return mergeFrom((BroadcastConfig) message);
            }
            super.mergeFrom(message);
            return this;
        }

        public Builder setIntentParams(IntentParams.Builder builder) {
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 == null) {
                this.intentParams_ = builder.build();
            } else {
                singleFieldBuilderV3.setMessage(builder.build());
            }
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder mergeFrom(BroadcastConfig broadcastConfig) {
            if (broadcastConfig == BroadcastConfig.getDefaultInstance()) {
                return this;
            }
            if (broadcastConfig.hasIntentParams()) {
                mergeIntentParams(broadcastConfig.getIntentParams());
            }
            if (broadcastConfig.hasReceiverPermission()) {
                this.receiverPermission_ = broadcastConfig.receiverPermission_;
                this.bitField0_ |= 2;
                onChanged();
            }
            mergeUnknownFields(broadcastConfig.getUnknownFields());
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
                                codedInputStream.readMessage(getIntentParamsFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 1;
                            } else if (tag != 18) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                this.receiverPermission_ = codedInputStream.readStringRequireUtf8();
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

    public class a extends AbstractParser<BroadcastConfig> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BroadcastConfig parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = BroadcastConfig.newBuilder();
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

    public /* synthetic */ BroadcastConfig(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static /* synthetic */ int access$576(BroadcastConfig broadcastConfig, int i) {
        int i2 = i | broadcastConfig.bitField0_;
        broadcastConfig.bitField0_ = i2;
        return i2;
    }

    public static BroadcastConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.w;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static BroadcastConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (BroadcastConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static BroadcastConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<BroadcastConfig> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BroadcastConfig)) {
            return super.equals(obj);
        }
        BroadcastConfig broadcastConfig = (BroadcastConfig) obj;
        if (hasIntentParams() != broadcastConfig.hasIntentParams()) {
            return false;
        }
        if ((!hasIntentParams() || getIntentParams().equals(broadcastConfig.getIntentParams())) && hasReceiverPermission() == broadcastConfig.hasReceiverPermission()) {
            return (!hasReceiverPermission() || getReceiverPermission().equals(broadcastConfig.getReceiverPermission())) && getUnknownFields().equals(broadcastConfig.getUnknownFields());
        }
        return false;
    }

    @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
    public IntentParams getIntentParams() {
        IntentParams intentParams = this.intentParams_;
        return intentParams == null ? IntentParams.getDefaultInstance() : intentParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
    public IntentParamsOrBuilder getIntentParamsOrBuilder() {
        IntentParams intentParams = this.intentParams_;
        return intentParams == null ? IntentParams.getDefaultInstance() : intentParams;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<BroadcastConfig> getParserForType() {
        return PARSER;
    }

    @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
    public String getReceiverPermission() {
        Object obj = this.receiverPermission_;
        if (obj instanceof String) {
            return (String) obj;
        }
        String stringUtf8 = ((ByteString) obj).toStringUtf8();
        this.receiverPermission_ = stringUtf8;
        return stringUtf8;
    }

    @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
    public ByteString getReceiverPermissionBytes() {
        Object obj = this.receiverPermission_;
        if (!(obj instanceof String)) {
            return (ByteString) obj;
        }
        ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
        this.receiverPermission_ = byteStringCopyFromUtf8;
        return byteStringCopyFromUtf8;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int iComputeMessageSize = this.intentParams_ != null ? CodedOutputStream.computeMessageSize(1, getIntentParams()) : 0;
        if ((1 & this.bitField0_) != 0) {
            iComputeMessageSize += GeneratedMessageV3.computeStringSize(2, this.receiverPermission_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iComputeMessageSize;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
    public boolean hasIntentParams() {
        return this.intentParams_ != null;
    }

    @Override // com.oplus.pantaconnect.fusionservice.BroadcastConfigOrBuilder
    public boolean hasReceiverPermission() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasIntentParams()) {
            iHashCode = carambola.carambola(iHashCode, 37, 1, 53) + getIntentParams().hashCode();
        }
        if (hasReceiverPermission()) {
            iHashCode = carambola.carambola(iHashCode, 37, 2, 53) + getReceiverPermission().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.x.ensureFieldAccessorsInitialized(BroadcastConfig.class, Builder.class);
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
        return new BroadcastConfig();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.intentParams_ != null) {
            codedOutputStream.writeMessage(1, getIntentParams());
        }
        if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(codedOutputStream, 2, this.receiverPermission_);
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private BroadcastConfig(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.receiverPermission_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(BroadcastConfig broadcastConfig) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(broadcastConfig);
    }

    public static BroadcastConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static BroadcastConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BroadcastConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BroadcastConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public BroadcastConfig getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    public static BroadcastConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private BroadcastConfig() {
        this.receiverPermission_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.receiverPermission_ = "";
    }

    public static BroadcastConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static BroadcastConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static BroadcastConfig parseFrom(InputStream inputStream) throws IOException {
        return (BroadcastConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static BroadcastConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BroadcastConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static BroadcastConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (BroadcastConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static BroadcastConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (BroadcastConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
