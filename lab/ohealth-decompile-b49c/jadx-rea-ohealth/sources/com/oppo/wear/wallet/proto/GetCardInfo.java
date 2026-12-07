package com.oppo.wear.wallet.proto;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.oppo.wear.wallet.proto.OverSeasCardConstant;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* loaded from: classes12.dex */
public final class GetCardInfo {

    public static final class GetCardInfoResponse extends GeneratedMessageLite<GetCardInfoResponse, Builder> implements GetCardInfoResponseOrBuilder {
        public static final int CARDINFO_FIELD_NUMBER = 2;
        private static final GetCardInfoResponse DEFAULT_INSTANCE;
        private static volatile Parser<GetCardInfoResponse> PARSER = null;
        public static final int STATE_FIELD_NUMBER = 1;
        private int bitField0_;
        private Internal.ProtobufList<OverSeasCardConstant.PayCardInfo> cardInfo_ = GeneratedMessageLite.emptyProtobufList();
        private OverSeasCardConstant.State state_;

        public static final class Builder extends GeneratedMessageLite.Builder<GetCardInfoResponse, Builder> implements GetCardInfoResponseOrBuilder {
            public Builder addAllCardInfo(Iterable<? extends OverSeasCardConstant.PayCardInfo> iterable) {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).addAllCardInfo(iterable);
                return this;
            }

            public Builder addCardInfo(OverSeasCardConstant.PayCardInfo payCardInfo) {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).addCardInfo(payCardInfo);
                return this;
            }

            public Builder clearCardInfo() {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).clearCardInfo();
                return this;
            }

            public Builder clearState() {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).clearState();
                return this;
            }

            @Override // com.oppo.wear.wallet.proto.GetCardInfo.GetCardInfoResponseOrBuilder
            public OverSeasCardConstant.PayCardInfo getCardInfo(int i) {
                return ((GetCardInfoResponse) this.instance).getCardInfo(i);
            }

            @Override // com.oppo.wear.wallet.proto.GetCardInfo.GetCardInfoResponseOrBuilder
            public int getCardInfoCount() {
                return ((GetCardInfoResponse) this.instance).getCardInfoCount();
            }

            @Override // com.oppo.wear.wallet.proto.GetCardInfo.GetCardInfoResponseOrBuilder
            public List<OverSeasCardConstant.PayCardInfo> getCardInfoList() {
                return Collections.unmodifiableList(((GetCardInfoResponse) this.instance).getCardInfoList());
            }

            @Override // com.oppo.wear.wallet.proto.GetCardInfo.GetCardInfoResponseOrBuilder
            public OverSeasCardConstant.State getState() {
                return ((GetCardInfoResponse) this.instance).getState();
            }

            @Override // com.oppo.wear.wallet.proto.GetCardInfo.GetCardInfoResponseOrBuilder
            public boolean hasState() {
                return ((GetCardInfoResponse) this.instance).hasState();
            }

            public Builder mergeState(OverSeasCardConstant.State state) {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).mergeState(state);
                return this;
            }

            public Builder removeCardInfo(int i) {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).removeCardInfo(i);
                return this;
            }

            public Builder setCardInfo(int i, OverSeasCardConstant.PayCardInfo payCardInfo) {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).setCardInfo(i, payCardInfo);
                return this;
            }

            public Builder setState(OverSeasCardConstant.State state) {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).setState(state);
                return this;
            }

            private Builder() {
                super(GetCardInfoResponse.DEFAULT_INSTANCE);
            }

            public Builder addCardInfo(int i, OverSeasCardConstant.PayCardInfo payCardInfo) {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).addCardInfo(i, payCardInfo);
                return this;
            }

            public Builder setCardInfo(int i, OverSeasCardConstant.PayCardInfo.Builder builder) {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).setCardInfo(i, builder.build());
                return this;
            }

            public Builder setState(OverSeasCardConstant.State.Builder builder) {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).setState(builder.build());
                return this;
            }

            public Builder addCardInfo(OverSeasCardConstant.PayCardInfo.Builder builder) {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).addCardInfo(builder.build());
                return this;
            }

            public Builder addCardInfo(int i, OverSeasCardConstant.PayCardInfo.Builder builder) {
                copyOnWrite();
                ((GetCardInfoResponse) this.instance).addCardInfo(i, builder.build());
                return this;
            }
        }

        static {
            GetCardInfoResponse getCardInfoResponse = new GetCardInfoResponse();
            DEFAULT_INSTANCE = getCardInfoResponse;
            GeneratedMessageLite.registerDefaultInstance(GetCardInfoResponse.class, getCardInfoResponse);
        }

        private GetCardInfoResponse() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllCardInfo(Iterable<? extends OverSeasCardConstant.PayCardInfo> iterable) {
            ensureCardInfoIsMutable();
            AbstractMessageLite.addAll((Iterable) iterable, (List) this.cardInfo_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addCardInfo(OverSeasCardConstant.PayCardInfo payCardInfo) {
            payCardInfo.getClass();
            ensureCardInfoIsMutable();
            this.cardInfo_.add(payCardInfo);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCardInfo() {
            this.cardInfo_ = GeneratedMessageLite.emptyProtobufList();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearState() {
            this.state_ = null;
            this.bitField0_ &= -2;
        }

        private void ensureCardInfoIsMutable() {
            Internal.ProtobufList<OverSeasCardConstant.PayCardInfo> protobufList = this.cardInfo_;
            if (protobufList.isModifiable()) {
                return;
            }
            this.cardInfo_ = GeneratedMessageLite.mutableCopy(protobufList);
        }

        public static GetCardInfoResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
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

        public static GetCardInfoResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GetCardInfoResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<GetCardInfoResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeCardInfo(int i) {
            ensureCardInfoIsMutable();
            this.cardInfo_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCardInfo(int i, OverSeasCardConstant.PayCardInfo payCardInfo) {
            payCardInfo.getClass();
            ensureCardInfoIsMutable();
            this.cardInfo_.set(i, payCardInfo);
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
                    return new GetCardInfoResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"bitField0_", "state_", "cardInfo_", OverSeasCardConstant.PayCardInfo.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<GetCardInfoResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (GetCardInfoResponse.class) {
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

        @Override // com.oppo.wear.wallet.proto.GetCardInfo.GetCardInfoResponseOrBuilder
        public OverSeasCardConstant.PayCardInfo getCardInfo(int i) {
            return this.cardInfo_.get(i);
        }

        @Override // com.oppo.wear.wallet.proto.GetCardInfo.GetCardInfoResponseOrBuilder
        public int getCardInfoCount() {
            return this.cardInfo_.size();
        }

        @Override // com.oppo.wear.wallet.proto.GetCardInfo.GetCardInfoResponseOrBuilder
        public List<OverSeasCardConstant.PayCardInfo> getCardInfoList() {
            return this.cardInfo_;
        }

        public OverSeasCardConstant.PayCardInfoOrBuilder getCardInfoOrBuilder(int i) {
            return this.cardInfo_.get(i);
        }

        public List<? extends OverSeasCardConstant.PayCardInfoOrBuilder> getCardInfoOrBuilderList() {
            return this.cardInfo_;
        }

        @Override // com.oppo.wear.wallet.proto.GetCardInfo.GetCardInfoResponseOrBuilder
        public OverSeasCardConstant.State getState() {
            OverSeasCardConstant.State state = this.state_;
            return state == null ? OverSeasCardConstant.State.getDefaultInstance() : state;
        }

        @Override // com.oppo.wear.wallet.proto.GetCardInfo.GetCardInfoResponseOrBuilder
        public boolean hasState() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(GetCardInfoResponse getCardInfoResponse) {
            return DEFAULT_INSTANCE.createBuilder(getCardInfoResponse);
        }

        public static GetCardInfoResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GetCardInfoResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static GetCardInfoResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addCardInfo(int i, OverSeasCardConstant.PayCardInfo payCardInfo) {
            payCardInfo.getClass();
            ensureCardInfoIsMutable();
            this.cardInfo_.add(i, payCardInfo);
        }

        public static GetCardInfoResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static GetCardInfoResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static GetCardInfoResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static GetCardInfoResponse parseFrom(InputStream inputStream) throws IOException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static GetCardInfoResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static GetCardInfoResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static GetCardInfoResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (GetCardInfoResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface GetCardInfoResponseOrBuilder extends MessageLiteOrBuilder {
        OverSeasCardConstant.PayCardInfo getCardInfo(int i);

        int getCardInfoCount();

        List<OverSeasCardConstant.PayCardInfo> getCardInfoList();

        OverSeasCardConstant.State getState();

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

    private GetCardInfo() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
