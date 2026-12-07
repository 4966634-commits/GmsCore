package com.oppo.wear.wallet.proto;

import com.google.protobuf.AbstractMessageLite;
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
public final class OperateCard {

    public static final class OperateCardRequest extends GeneratedMessageLite<OperateCardRequest, Builder> implements OperateCardRequestOrBuilder {
        private static final OperateCardRequest DEFAULT_INSTANCE;
        private static volatile Parser<OperateCardRequest> PARSER = null;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int UID_FIELD_NUMBER = 2;
        private String type_ = "";
        private String uid_ = "";

        public static final class Builder extends GeneratedMessageLite.Builder<OperateCardRequest, Builder> implements OperateCardRequestOrBuilder {
            public Builder clearType() {
                copyOnWrite();
                ((OperateCardRequest) this.instance).clearType();
                return this;
            }

            public Builder clearUid() {
                copyOnWrite();
                ((OperateCardRequest) this.instance).clearUid();
                return this;
            }

            @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardRequestOrBuilder
            public String getType() {
                return ((OperateCardRequest) this.instance).getType();
            }

            @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardRequestOrBuilder
            public ByteString getTypeBytes() {
                return ((OperateCardRequest) this.instance).getTypeBytes();
            }

            @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardRequestOrBuilder
            public String getUid() {
                return ((OperateCardRequest) this.instance).getUid();
            }

            @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardRequestOrBuilder
            public ByteString getUidBytes() {
                return ((OperateCardRequest) this.instance).getUidBytes();
            }

            public Builder setType(String str) {
                copyOnWrite();
                ((OperateCardRequest) this.instance).setType(str);
                return this;
            }

            public Builder setTypeBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((OperateCardRequest) this.instance).setTypeBytes(byteString);
                return this;
            }

            public Builder setUid(String str) {
                copyOnWrite();
                ((OperateCardRequest) this.instance).setUid(str);
                return this;
            }

            public Builder setUidBytes(ByteString byteString) throws IllegalArgumentException {
                copyOnWrite();
                ((OperateCardRequest) this.instance).setUidBytes(byteString);
                return this;
            }

            private Builder() {
                super(OperateCardRequest.DEFAULT_INSTANCE);
            }
        }

        static {
            OperateCardRequest operateCardRequest = new OperateCardRequest();
            DEFAULT_INSTANCE = operateCardRequest;
            GeneratedMessageLite.registerDefaultInstance(OperateCardRequest.class, operateCardRequest);
        }

        private OperateCardRequest() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.type_ = getDefaultInstance().getType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearUid() {
            this.uid_ = getDefaultInstance().getUid();
        }

        public static OperateCardRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.createBuilder();
        }

        public static OperateCardRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OperateCardRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OperateCardRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OperateCardRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<OperateCardRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setType(String str) {
            str.getClass();
            this.type_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTypeBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.type_ = byteString.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUid(String str) {
            str.getClass();
            this.uid_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setUidBytes(ByteString byteString) throws IllegalArgumentException {
            AbstractMessageLite.checkByteStringIsUtf8(byteString);
            this.uid_ = byteString.toStringUtf8();
        }

        @Override // com.google.protobuf.GeneratedMessageLite
        public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            Parser defaultInstanceBasedParser;
            int i = a.a[methodToInvoke.ordinal()];
            switch (i) {
                case 1:
                    return new OperateCardRequest();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"type_", "uid_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OperateCardRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OperateCardRequest.class) {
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

        @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardRequestOrBuilder
        public String getType() {
            return this.type_;
        }

        @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardRequestOrBuilder
        public ByteString getTypeBytes() {
            return ByteString.copyFromUtf8(this.type_);
        }

        @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardRequestOrBuilder
        public String getUid() {
            return this.uid_;
        }

        @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardRequestOrBuilder
        public ByteString getUidBytes() {
            return ByteString.copyFromUtf8(this.uid_);
        }

        public static Builder newBuilder(OperateCardRequest operateCardRequest) {
            return DEFAULT_INSTANCE.createBuilder(operateCardRequest);
        }

        public static OperateCardRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OperateCardRequest) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OperateCardRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OperateCardRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OperateCardRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OperateCardRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OperateCardRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OperateCardRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OperateCardRequest parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OperateCardRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OperateCardRequest parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OperateCardRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OperateCardRequest parseFrom(InputStream inputStream) throws IOException {
            return (OperateCardRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OperateCardRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OperateCardRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OperateCardRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OperateCardRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OperateCardRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OperateCardRequest) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface OperateCardRequestOrBuilder extends MessageLiteOrBuilder {
        String getType();

        ByteString getTypeBytes();

        String getUid();

        ByteString getUidBytes();
    }

    public static final class OperateCardResponse extends GeneratedMessageLite<OperateCardResponse, Builder> implements OperateCardResponseOrBuilder {
        public static final int CARDINFO_FIELD_NUMBER = 2;
        private static final OperateCardResponse DEFAULT_INSTANCE;
        private static volatile Parser<OperateCardResponse> PARSER = null;
        public static final int STATE_FIELD_NUMBER = 1;
        private int bitField0_;
        private OverSeasCardConstant.PayCardInfo cardInfo_;
        private OverSeasCardConstant.State state_;

        public static final class Builder extends GeneratedMessageLite.Builder<OperateCardResponse, Builder> implements OperateCardResponseOrBuilder {
            public Builder clearCardInfo() {
                copyOnWrite();
                ((OperateCardResponse) this.instance).clearCardInfo();
                return this;
            }

            public Builder clearState() {
                copyOnWrite();
                ((OperateCardResponse) this.instance).clearState();
                return this;
            }

            @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardResponseOrBuilder
            public OverSeasCardConstant.PayCardInfo getCardInfo() {
                return ((OperateCardResponse) this.instance).getCardInfo();
            }

            @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardResponseOrBuilder
            public OverSeasCardConstant.State getState() {
                return ((OperateCardResponse) this.instance).getState();
            }

            @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardResponseOrBuilder
            public boolean hasCardInfo() {
                return ((OperateCardResponse) this.instance).hasCardInfo();
            }

            @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardResponseOrBuilder
            public boolean hasState() {
                return ((OperateCardResponse) this.instance).hasState();
            }

            public Builder mergeCardInfo(OverSeasCardConstant.PayCardInfo payCardInfo) {
                copyOnWrite();
                ((OperateCardResponse) this.instance).mergeCardInfo(payCardInfo);
                return this;
            }

            public Builder mergeState(OverSeasCardConstant.State state) {
                copyOnWrite();
                ((OperateCardResponse) this.instance).mergeState(state);
                return this;
            }

            public Builder setCardInfo(OverSeasCardConstant.PayCardInfo payCardInfo) {
                copyOnWrite();
                ((OperateCardResponse) this.instance).setCardInfo(payCardInfo);
                return this;
            }

            public Builder setState(OverSeasCardConstant.State state) {
                copyOnWrite();
                ((OperateCardResponse) this.instance).setState(state);
                return this;
            }

            private Builder() {
                super(OperateCardResponse.DEFAULT_INSTANCE);
            }

            public Builder setCardInfo(OverSeasCardConstant.PayCardInfo.Builder builder) {
                copyOnWrite();
                ((OperateCardResponse) this.instance).setCardInfo(builder.build());
                return this;
            }

            public Builder setState(OverSeasCardConstant.State.Builder builder) {
                copyOnWrite();
                ((OperateCardResponse) this.instance).setState(builder.build());
                return this;
            }
        }

        static {
            OperateCardResponse operateCardResponse = new OperateCardResponse();
            DEFAULT_INSTANCE = operateCardResponse;
            GeneratedMessageLite.registerDefaultInstance(OperateCardResponse.class, operateCardResponse);
        }

        private OperateCardResponse() {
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

        public static OperateCardResponse getDefaultInstance() {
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

        public static OperateCardResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (OperateCardResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OperateCardResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (OperateCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
        }

        public static Parser<OperateCardResponse> parser() {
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
                    return new OperateCardResponse();
                case 2:
                    return new Builder();
                case 3:
                    return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "state_", "cardInfo_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Parser<OperateCardResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    synchronized (OperateCardResponse.class) {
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

        @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardResponseOrBuilder
        public OverSeasCardConstant.PayCardInfo getCardInfo() {
            OverSeasCardConstant.PayCardInfo payCardInfo = this.cardInfo_;
            return payCardInfo == null ? OverSeasCardConstant.PayCardInfo.getDefaultInstance() : payCardInfo;
        }

        @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardResponseOrBuilder
        public OverSeasCardConstant.State getState() {
            OverSeasCardConstant.State state = this.state_;
            return state == null ? OverSeasCardConstant.State.getDefaultInstance() : state;
        }

        @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardResponseOrBuilder
        public boolean hasCardInfo() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.oppo.wear.wallet.proto.OperateCard.OperateCardResponseOrBuilder
        public boolean hasState() {
            return (this.bitField0_ & 1) != 0;
        }

        public static Builder newBuilder(OperateCardResponse operateCardResponse) {
            return DEFAULT_INSTANCE.createBuilder(operateCardResponse);
        }

        public static OperateCardResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OperateCardResponse) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OperateCardResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OperateCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
        }

        public static OperateCardResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (OperateCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
        }

        public static OperateCardResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OperateCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
        }

        public static OperateCardResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (OperateCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
        }

        public static OperateCardResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (OperateCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
        }

        public static OperateCardResponse parseFrom(InputStream inputStream) throws IOException {
            return (OperateCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
        }

        public static OperateCardResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OperateCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
        }

        public static OperateCardResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (OperateCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
        }

        public static OperateCardResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (OperateCardResponse) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
        }
    }

    public interface OperateCardResponseOrBuilder extends MessageLiteOrBuilder {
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

    private OperateCard() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }
}
