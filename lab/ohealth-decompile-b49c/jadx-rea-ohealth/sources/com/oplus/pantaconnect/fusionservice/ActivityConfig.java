package com.oplus.pantaconnect.fusionservice;

import com.google.protobuf.AbstractMessage;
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
public final class ActivityConfig extends GeneratedMessageV3 implements ActivityConfigOrBuilder {
    public static final int INTENT_PARAMS_FIELD_NUMBER = 1;
    private static final long serialVersionUID = 0;
    private IntentParams intentParams_;
    private byte memoizedIsInitialized;
    private static final ActivityConfig DEFAULT_INSTANCE = new ActivityConfig();
    private static final Parser<ActivityConfig> PARSER = new a();

    public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ActivityConfigOrBuilder {
        private int bitField0_;
        private SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> intentParamsBuilder_;
        private IntentParams intentParams_;

        public /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, a aVar) {
            this(builderParent);
        }

        private void buildPartial0(ActivityConfig activityConfig) {
            if ((this.bitField0_ & 1) != 0) {
                SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
                activityConfig.intentParams_ = singleFieldBuilderV3 == null ? this.intentParams_ : (IntentParams) singleFieldBuilderV3.build();
            }
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return aa8.u;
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

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder
        public Descriptors.Descriptor getDescriptorForType() {
            return aa8.u;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ActivityConfigOrBuilder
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

        @Override // com.oplus.pantaconnect.fusionservice.ActivityConfigOrBuilder
        public IntentParamsOrBuilder getIntentParamsOrBuilder() {
            SingleFieldBuilderV3<IntentParams, IntentParams.Builder, IntentParamsOrBuilder> singleFieldBuilderV3 = this.intentParamsBuilder_;
            if (singleFieldBuilderV3 != null) {
                return (IntentParamsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
            }
            IntentParams intentParams = this.intentParams_;
            return intentParams == null ? IntentParams.getDefaultInstance() : intentParams;
        }

        @Override // com.oplus.pantaconnect.fusionservice.ActivityConfigOrBuilder
        public boolean hasIntentParams() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder
        public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return aa8.v.ensureFieldAccessorsInitialized(ActivityConfig.class, Builder.class);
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

        public /* synthetic */ Builder(a aVar) {
            this();
        }

        private Builder() {
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ActivityConfig build() {
            ActivityConfig activityConfigBuildPartial = buildPartial();
            if (activityConfigBuildPartial.isInitialized()) {
                return activityConfigBuildPartial;
            }
            throw AbstractMessage.Builder.newUninitializedMessageException((Message) activityConfigBuildPartial);
        }

        @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
        public ActivityConfig buildPartial() {
            ActivityConfig activityConfig = new ActivityConfig(this, null);
            if (this.bitField0_ != 0) {
                buildPartial0(activityConfig);
            }
            onBuilt();
            return activityConfig;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
        public ActivityConfig getDefaultInstanceForType() {
            return ActivityConfig.getDefaultInstance();
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
        public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.setUnknownFields(unknownFieldSet);
        }

        private Builder(GeneratedMessageV3.BuilderParent builderParent) {
            super(builderParent);
        }

        @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public final Builder mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
            return (Builder) super.mergeUnknownFields(unknownFieldSet);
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
            return this;
        }

        @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
        public Builder mergeFrom(Message message) {
            if (message instanceof ActivityConfig) {
                return mergeFrom((ActivityConfig) message);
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

        public Builder mergeFrom(ActivityConfig activityConfig) {
            if (activityConfig == ActivityConfig.getDefaultInstance()) {
                return this;
            }
            if (activityConfig.hasIntentParams()) {
                mergeIntentParams(activityConfig.getIntentParams());
            }
            mergeUnknownFields(activityConfig.getUnknownFields());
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
                            if (tag != 10) {
                                if (!parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            } else {
                                codedInputStream.readMessage(getIntentParamsFieldBuilder().getBuilder(), extensionRegistryLite);
                                this.bitField0_ |= 1;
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

    public class a extends AbstractParser<ActivityConfig> {
        @Override // com.google.protobuf.Parser
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityConfig parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            Builder builderNewBuilder = ActivityConfig.newBuilder();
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

    public /* synthetic */ ActivityConfig(GeneratedMessageV3.Builder builder, a aVar) {
        this(builder);
    }

    public static ActivityConfig getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final Descriptors.Descriptor getDescriptor() {
        return aa8.u;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ActivityConfig parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ActivityConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ActivityConfig parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer);
    }

    public static Parser<ActivityConfig> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractMessage, com.google.protobuf.Message
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActivityConfig)) {
            return super.equals(obj);
        }
        ActivityConfig activityConfig = (ActivityConfig) obj;
        if (hasIntentParams() != activityConfig.hasIntentParams()) {
            return false;
        }
        return (!hasIntentParams() || getIntentParams().equals(activityConfig.getIntentParams())) && getUnknownFields().equals(activityConfig.getUnknownFields());
    }

    @Override // com.oplus.pantaconnect.fusionservice.ActivityConfigOrBuilder
    public IntentParams getIntentParams() {
        IntentParams intentParams = this.intentParams_;
        return intentParams == null ? IntentParams.getDefaultInstance() : intentParams;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ActivityConfigOrBuilder
    public IntentParamsOrBuilder getIntentParamsOrBuilder() {
        IntentParams intentParams = this.intentParams_;
        return intentParams == null ? IntentParams.getDefaultInstance() : intentParams;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Parser<ActivityConfig> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public int getSerializedSize() {
        int i = this.memoizedSize;
        if (i != -1) {
            return i;
        }
        int serializedSize = getUnknownFields().getSerializedSize() + (this.intentParams_ != null ? CodedOutputStream.computeMessageSize(1, getIntentParams()) : 0);
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.oplus.pantaconnect.fusionservice.ActivityConfigOrBuilder
    public boolean hasIntentParams() {
        return this.intentParams_ != null;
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
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
        return aa8.v.ensureFieldAccessorsInitialized(ActivityConfig.class, Builder.class);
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
        return new ActivityConfig();
    }

    @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
    public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
        if (this.intentParams_ != null) {
            codedOutputStream.writeMessage(1, getIntentParams());
        }
        getUnknownFields().writeTo(codedOutputStream);
    }

    private ActivityConfig(GeneratedMessageV3.Builder<?> builder) {
        super(builder);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ActivityConfig activityConfig) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(activityConfig);
    }

    public static ActivityConfig parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
    }

    public static ActivityConfig parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ActivityConfig) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ActivityConfig parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString);
    }

    @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder
    public ActivityConfig getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder toBuilder() {
        a aVar = null;
        return this == DEFAULT_INSTANCE ? new Builder(aVar) : new Builder(aVar).mergeFrom(this);
    }

    private ActivityConfig() {
        this.memoizedIsInitialized = (byte) -1;
    }

    public static ActivityConfig parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(byteString, extensionRegistryLite);
    }

    @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ActivityConfig parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.GeneratedMessageV3
    public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
        return new Builder(builderParent, null);
    }

    public static ActivityConfig parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return PARSER.parseFrom(bArr, extensionRegistryLite);
    }

    public static ActivityConfig parseFrom(InputStream inputStream) throws IOException {
        return (ActivityConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
    }

    public static ActivityConfig parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ActivityConfig) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
    }

    public static ActivityConfig parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (ActivityConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
    }

    public static ActivityConfig parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (ActivityConfig) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
    }
}
