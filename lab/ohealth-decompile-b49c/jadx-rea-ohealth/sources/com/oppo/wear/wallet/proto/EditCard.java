package com.oppo.wear.wallet.proto;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.oppo.wear.wallet.proto.OverSeasCardConstant;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class EditCard {

    public static final class EditCardResponse extends GeneratedMessageLite<EditCardResponse, Builder> implements EditCardResponseOrBuilder {
        public static final int CARDINFO_FIELD_NUMBER = 2;
        private static final EditCardResponse DEFAULT_INSTANCE;
        private static volatile Parser<EditCardResponse> PARSER = null;
        public static final int STATE_FIELD_NUMBER = 1;
        private int bitField0_;
        private OverSeasCardConstant.PayCardInfo cardInfo_;
        private OverSeasCardConstant.State state_;

        public static final class Builder extends GeneratedMessageLite.Builder<EditCardResponse, Builder> implements EditCardResponseOrBuilder {
            public Builder clearCardInfo() {
                copyOnWrite();
                ((EditCardResponse) this.instance).clearCardInfo();
                return this;
            }

            public Builder clearState() {
                copyOnWrite();
                ((EditCardResponse) this.instance).clearState();
                return this;
            }

            @Override // com.oppo.wear.wallet.proto.EditCard.EditCardResponseOrBuilder
            public OverSeasCardConstant.PayCardInfo getCardInfo() {
                return ((EditCardResponse) this.instance).getCardInfo();
            }

            @Override // com.oppo.wear.wallet.proto.EditCard.EditCardResponseOrBuilder
            public OverSeasCardConstant.State getState() {
                return ((EditCardResponse) this.instance).getState();
            }

            @Override // com.oppo.wear.wallet.proto.EditCard.EditCardResponseOrBuilder
            public boolean hasCardInfo() {
                return ((EditCardResponse) this.instance).hasCardInfo();
            }

            @Override // com.oppo.wear.wallet.proto.EditCard.EditCardResponseOrBuilder
            public boolean hasState() {
                return ((EditCardResponse) this.instance).hasState();
            }

            public Builder mergeCardInfo(OverSeasCardConstant.PayCardInfo payCardInfo) {
                copyOnWrite();
                ((EditCardResponse) this.instance).mergeCardInfo(payCardInfo);
                return this;
            }

            public Builder mergeState(OverSeasCardConstant.State state) {
                copyOnWrite();
                ((EditCardResponse) this.instance).mergeState(state);
                return this;
            }

            public Builder setCardInfo(OverSeasCardConstant.PayCardInfo payCardInfo) {
                copyOnWrite();
                ((EditCardResponse) this.instance).setCardInfo(payCardInfo);
                return this;
            }

            public Builder setState(OverSeasCardConstant.State state) {
                copyOnWrite();
                ((EditCardResponse) this.instance).setState(state);
                return this;
            }

            private Builder() {
                super(EditCardResponse.DEFAULT_INSTANCE);
            }

            public Builder setCardInfo(OverSeasCardConstant.PayCardInfo.Builder builder) {
                copyOnWrite();
                ((EditCardResponse) this.instance).setCardInfo(builder.build());
                return this;
            }

            public Builder setState(OverSeasCardConstant.State.Builder builder) {
                copyOnWrite();
                ((EditCardResponse) this.instance).setState(builder.build());
                return this;
            }
        }

        static {
            EditCardResponse editCardResponse = new EditCardResponse();
            DEFAULT_INSTANCE = editCardResponse;
            GeneratedMessageLite.registerDefaultInstance(EditCardResponse.class, editCardResponse);
        }

        private EditCardResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCardInfo() {
            this.cardInfo_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearState() {
            this.state_ = null;
            this.bitField0_ &= -2;
        }

        public static EditCardResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCardInfo(OverSeasCardConstant.PayCardInfo payCardInfo) {
            payCardInfo.getClass();
            OverSeasCardConstant.PayCardInfo payCardInfo2 = this.cardInfo_;
            if (payCardInfo2 == null || payCardInfo2 == OverSeasCardConstant.PayCardInfo.getDefaultInstance()) {
                this.cardInfo_ = payCardInfo;
            } else {
                this.cardInfo_ = OverSeasCardConstant.PayCardInfo.newBuilder(this.cardInfo_).mergeFrom((OverSeasCardConstant.PayCardInfo.Builder) payCardInfo).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeState(OverSeasCardConstant.State state) {
            state.getClass();
            OverSeasCardConstant.State state2 = this.state_;
            if (state2 == null || state2 == OverSeasCardConstant.State.getDefaultInstance()) {
                this.state_ = state;
            } else {
                this.state_ = OverSeasCardConstant.State.newBuilder(this.state_).mergeFrom((OverSeasCardConstant.State.Builder) state).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static EditCardResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (EditCardResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static EditCardResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (EditCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<EditCardResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCardInfo(OverSeasCardConstant.PayCardInfo payCardInfo) {
            payCardInfo.getClass();
            this.cardInfo_ = payCardInfo;
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setState(OverSeasCardConstant.State state) {
            state.getClass();
            this.state_ = state;
            this.bitField0_ |= 1;
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = a.a[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new EditCardResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "state_", "cardInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<EditCardResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (EditCardResponse.class) {
                        try {
                            defaultInstanceBasedParser = PARSER;
                            if (defaultInstanceBasedParser == null) {
                                defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                                PARSER = defaultInstanceBasedParser;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return defaultInstanceBasedParser;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        @Override // com.oppo.wear.wallet.proto.EditCard.EditCardResponseOrBuilder
        public OverSeasCardConstant.PayCardInfo getCardInfo() {
            OverSeasCardConstant.PayCardInfo payCardInfo = this.cardInfo_;
            return payCardInfo == null ? OverSeasCardConstant.PayCardInfo.getDefaultInstance() : payCardInfo;
        }

        @Override // com.oppo.wear.wallet.proto.EditCard.EditCardResponseOrBuilder
        public OverSeasCardConstant.State getState() {
            OverSeasCardConstant.State state = this.state_;
            return state == null ? OverSeasCardConstant.State.getDefaultInstance() : state;
        }

        @Override // com.oppo.wear.wallet.proto.EditCard.EditCardResponseOrBuilder
        public boolean hasCardInfo() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.oppo.wear.wallet.proto.EditCard.EditCardResponseOrBuilder
        public boolean hasState() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(EditCardResponse editCardResponse) {
            return DEFAULT_INSTANCE.createBuilder(editCardResponse);
        }

        public static EditCardResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (EditCardResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static EditCardResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (EditCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static EditCardResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (EditCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static EditCardResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (EditCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static EditCardResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (EditCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static EditCardResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (EditCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static EditCardResponse parseFrom(InputStream inputStream) throws IOException {
            return (EditCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static EditCardResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (EditCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static EditCardResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (EditCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static EditCardResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (EditCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface EditCardResponseOrBuilder extends MessageLiteOrBuilder {
        OverSeasCardConstant.PayCardInfo getCardInfo();

        OverSeasCardConstant.State getState();

        boolean hasCardInfo();

        boolean hasState();
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private EditCard() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
